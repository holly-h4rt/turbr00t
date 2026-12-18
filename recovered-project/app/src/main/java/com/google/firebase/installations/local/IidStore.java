package com.google.firebase.installations.local;

import android.util.Base64;
import com.google.android.gms.stats.CodePackage;
import com.google.firebase.FirebaseApp;
import com.google.firebase.datastorage.JavaDataStorage;
import com.google.firebase.messaging.FirebaseMessaging;
import i.ab2;
import i.mx1;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import me.zhanghai.android.materialprogressbar.R;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class IidStore {
    private static final String IID_SHARED_PREFS_NAME = "com.google.android.gms.appid";
    private static final String JSON_ENCODED_PREFIX = "{";
    private static final String JSON_TOKEN_KEY = "token";
    private static final String STORE_KEY_SEPARATOR = "|";
    private static final String STORE_KEY_TOKEN_PREFIX = "|T|";
    private final String defaultSenderId;
    private final JavaDataStorage iidDataStore;
    private static final mx1 STORE_KEY_PUB = new mx1("|S||P|");
    private static final mx1 STORE_KEY_ID = new mx1("|S|id");
    private static final String[] ALLOWABLE_SCOPES = {"*", FirebaseMessaging.INSTANCE_ID_SCOPE, CodePackage.GCM, ""};

    public IidStore(FirebaseApp firebaseApp) {
        this.iidDataStore = new JavaDataStorage(firebaseApp.getApplicationContext(), IID_SHARED_PREFS_NAME);
        this.defaultSenderId = getDefaultSenderId(firebaseApp);
    }

    public IidStore(JavaDataStorage javaDataStorage, String str) {
        this.iidDataStore = javaDataStorage;
        this.defaultSenderId = str;
    }

    private mx1 createTokenKey(String str, String str2) {
        return new mx1(ab2.AnonymousClass0.m(STORE_KEY_TOKEN_PREFIX, str, STORE_KEY_SEPARATOR, str2));
    }

    private static String getDefaultSenderId(FirebaseApp firebaseApp) {
        String gcmSenderId = firebaseApp.getOptions().getGcmSenderId();
        if (gcmSenderId != null) {
            return gcmSenderId;
        }
        String applicationId = firebaseApp.getOptions().getApplicationId();
        if (!applicationId.startsWith("1:") && !applicationId.startsWith("2:")) {
            return applicationId;
        }
        String[] split = applicationId.split(":");
        if (split.length == 4) {
            String str = split[1];
            if (!str.isEmpty()) {
                return str;
            }
        }
        return null;
    }

    private static String getIdFromPublicKey(PublicKey publicKey) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA1").digest(publicKey.getEncoded());
            digest[0] = (byte) (((digest[0] & 15) + R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) & 255);
            return Base64.encodeToString(digest, 0, 8, 11);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    private String parseIidTokenFromJson(String str) {
        try {
            return new JSONObject(str).getString(JSON_TOKEN_KEY);
        } catch (JSONException unused) {
            return null;
        }
    }

    private PublicKey parseKey(String str) {
        try {
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 8)));
        } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e) {
            e.toString();
            return null;
        }
    }

    private String readInstanceIdFromLocalStorage() {
        return (String) this.iidDataStore.getSync(STORE_KEY_ID, null);
    }

    private String readPublicKeyFromLocalStorageAndCalculateInstanceId() {
        PublicKey parseKey;
        String str = (String) this.iidDataStore.getSync(STORE_KEY_PUB, null);
        if (str == null || (parseKey = parseKey(str)) == null) {
            return null;
        }
        return getIdFromPublicKey(parseKey);
    }

    public String readIid() {
        String readInstanceIdFromLocalStorage = readInstanceIdFromLocalStorage();
        return readInstanceIdFromLocalStorage == null ? readPublicKeyFromLocalStorageAndCalculateInstanceId() : readInstanceIdFromLocalStorage;
    }

    public String readToken() {
        for (String str : ALLOWABLE_SCOPES) {
            String str2 = (String) this.iidDataStore.getSync(createTokenKey(this.defaultSenderId, str), null);
            if (str2 != null && !str2.isEmpty()) {
                return str2.startsWith(JSON_ENCODED_PREFIX) ? parseIidTokenFromJson(str2) : str2;
            }
        }
        return null;
    }
}
