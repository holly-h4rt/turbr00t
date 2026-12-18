package acr.browser.lightning.database.passwords;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.provider.Settings;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import i.f30;
import i.jk;
import i.jw0;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.MessageDigest;
import java.security.ProviderException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Map;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.SecretKey;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class PasswordManagerAuth {
    private static final String ANDROID_KEYSTORE = "AndroidKeyStore";
    static final long AUTH_SESSION_TIMEOUT_MS = 300000;
    private static final long BOOT_EPOCH_TOLERANCE_MS = 1000;
    private static final String KEY_BIOMETRIC_ENABLED = "biometric_enabled";
    static final String KEY_FAILED_ATTEMPTS = "failed_attempts";
    static final String KEY_LOCKOUT_BOOT_COUNT = "lockout_boot_count";
    static final String KEY_LOCKOUT_BOOT_EPOCH = "lockout_boot_epoch";
    static final String KEY_LOCKOUT_UNTIL = "lockout_until";
    static final String KEY_LOCKOUT_WALL_UNTIL = "lockout_wall_until";
    private static final String KEY_LOCK_ON_PAUSE = "lock_on_pause";
    static final String KEY_PIN_SALT = "pin_salt";
    static final String KEY_PIN_STATE = "pin_state";
    static final String KEY_PIN_VERIFIER = "pin_verifier";
    static final String KEY_PIN_VERIFIER_ALGORITHM = "pin_verifier_algorithm";
    static final String KEY_PIN_VERIFIER_VERSION = "pin_verifier_version";
    static final String KEY_STORAGE_VERSION = "storage_version";
    private static final long LOCKOUT_DURATION_MS = 30000;
    private static final String MAC_ALGORITHM = "HmacSHA256";
    private static final int MAX_FAILED_ATTEMPTS = 5;
    private static final int MAX_PIN_LENGTH = 16;
    public static final int MIN_PIN_LENGTH = 6;
    private static final int PIN_SALT_BYTES = 32;
    static final int PIN_STATE_CONFIGURED = 1;
    static final int PIN_STATE_UNCONFIGURED = 0;
    static final String PIN_VERIFIER_ALGORITHM = "ANDROID-KEYSTORE-HMAC-SHA256";
    private static final int PIN_VERIFIER_BYTES = 32;
    static final String PIN_VERIFIER_KEY_ALIAS = "idm_password_manager_pin_verifier_key_v1";
    static final int PIN_VERIFIER_VERSION = 1;
    static final String PREFS_NAME = "pw_mgr_auth_v1";
    static final int STORAGE_VERSION = 1;
    private static volatile long sLastAuthTime;
    private static volatile SharedPreferences sPrefs;
    private static final byte[] PIN_VERIFIER_CONTEXT = "idm.password-manager.pin-verifier.v1".getBytes(StandardCharsets.UTF_8);
    private static final Object AUTH_STATE_LOCK = new Object();

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class PinChangeAuthorization {
        private final boolean biometricEnabled;
        private final String salt;
        private final String verifier;

        public PinChangeAuthorization(String str, String str2, boolean z) {
            this.verifier = str;
            this.salt = str2;
            this.biometricEnabled = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean matches(PinRecord pinRecord, boolean z) {
            return pinRecord != null && this.verifier.equals(pinRecord.verifier) && this.salt.equals(pinRecord.salt) && this.biometricEnabled == z;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class PinRecord {
        final String salt;
        final String verifier;

        public PinRecord(String str, String str2) {
            this.verifier = str;
            this.salt = str2;
        }
    }

    private PasswordManagerAuth() {
    }

    private static long absoluteDifference(long j, long j2) {
        long j3 = j - j2;
        if (j3 == Long.MIN_VALUE) {
            return Long.MAX_VALUE;
        }
        return Math.abs(j3);
    }

    public static void changePinAndBiometric(Context context, String str, boolean z, PinChangeAuthorization pinChangeAuthorization) {
        validatePin(str);
        synchronized (AUTH_STATE_LOCK) {
            SharedPreferences requireInitializedStorage = requireInitializedStorage(context);
            if (!pinChangeAuthorization.matches(readPinRecord(requireInitializedStorage), getBoolean(requireInitializedStorage, KEY_BIOMETRIC_ENABLED, true))) {
                throw new PasswordAuthenticationChangedException();
            }
            writePinLocked(requireInitializedStorage, str, z);
        }
    }

    private static SharedPreferences.Editor clearLockout(SharedPreferences.Editor editor) {
        return editor.remove(KEY_LOCKOUT_UNTIL).remove(KEY_LOCKOUT_WALL_UNTIL).remove(KEY_LOCKOUT_BOOT_EPOCH).remove(KEY_LOCKOUT_BOOT_COUNT);
    }

    private static void commit(SharedPreferences.Editor editor) {
        try {
            if (editor.commit()) {
            } else {
                throw new PasswordManagerStorageException("Unable to persist password-manager authentication state");
            }
        } catch (PasswordManagerStorageException e) {
            throw e;
        } catch (RuntimeException e2) {
            throw new PasswordManagerStorageException("Unable to persist password-manager authentication state", e2);
        }
    }

    public static byte[] computePinVerifier(SecretKey secretKey, String str, byte[] bArr) {
        if (bArr.length != 32) {
            jk.m6316("PIN verifier salt must be 32 bytes");
            return null;
        }
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        try {
            Mac mac = Mac.getInstance(MAC_ALGORITHM);
            mac.init(secretKey);
            mac.update(PIN_VERIFIER_CONTEXT);
            mac.update((byte) 0);
            mac.update(bArr);
            mac.update((byte) 0);
            return mac.doFinal(bytes);
        } finally {
            Arrays.fill(bytes, (byte) 0);
        }
    }

    private static boolean contains(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.contains(str);
        } catch (RuntimeException e) {
            throw new PasswordManagerStorageException(f30.m5292("Unable to inspect password-manager authentication setting: ", str), e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v7 */
    private static String createPinVerifier(String str, String str2, boolean z) {
        byte[] decode;
        byte[] bArr = null;
        try {
            try {
                decode = Base64.decode(str2, 2);
            } catch (Throwable th) {
                th = th;
            }
            try {
                try {
                    if (decode.length != 32) {
                        throw new IllegalArgumentException("Invalid password-manager PIN salt");
                    }
                    byte[] computePinVerifier = computePinVerifier(z ? getOrCreateVerifierKey() : getExistingVerifierKey(), str, decode);
                    String encodeToString = Base64.encodeToString(computePinVerifier, 2);
                    Arrays.fill(decode, (byte) 0);
                    if (computePinVerifier != null) {
                        Arrays.fill(computePinVerifier, (byte) 0);
                    }
                    return encodeToString;
                } catch (IOException | GeneralSecurityException | ProviderException e) {
                    e = e;
                    throw PasswordManagerStorageException.keyFailure("Unable to use the password-manager PIN verifier key", e);
                }
            } catch (PasswordManagerStorageException e2) {
                throw e2;
            } catch (IllegalArgumentException e3) {
                e = e3;
                throw new PasswordManagerStorageException("Unable to compute password-manager PIN verifier", e);
            } catch (Throwable th2) {
                th = th2;
                bArr = decode;
                str2 = 0;
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                if (str2 != 0) {
                    Arrays.fill(str2, (byte) 0);
                }
                throw th;
            }
        } catch (PasswordManagerStorageException e4) {
            throw e4;
        } catch (IOException | GeneralSecurityException | ProviderException e5) {
            e = e5;
        } catch (IllegalArgumentException e6) {
            e = e6;
        } catch (Throwable th3) {
            th = th3;
            str2 = 0;
        }
    }

    private static byte[] decodePinVerifier(String str) {
        byte[] decode = Base64.decode(str, 2);
        if (decode.length == 32) {
            return decode;
        }
        Arrays.fill(decode, (byte) 0);
        jw0.m6367("Password-manager PIN verifier is invalid");
        return null;
    }

    private static synchronized void deleteVerifierKeyForReset() {
        synchronized (PasswordManagerAuth.class) {
            try {
                KeyStore keyStore = KeyStore.getInstance(ANDROID_KEYSTORE);
                keyStore.load(null);
                if (keyStore.containsAlias(PIN_VERIFIER_KEY_ALIAS)) {
                    keyStore.deleteEntry(PIN_VERIFIER_KEY_ALIAS);
                }
            } catch (IOException | GeneralSecurityException | ProviderException e) {
                throw PasswordManagerStorageException.keyFailure("Unable to delete the password-manager PIN verifier key", e);
            }
        }
    }

    private static String generateSalt() {
        byte[] bArr = new byte[32];
        new SecureRandom().nextBytes(bArr);
        try {
            return Base64.encodeToString(bArr, 2);
        } finally {
            Arrays.fill(bArr, (byte) 0);
        }
    }

    public static long getAuthenticationRemainingMs(Context context) {
        if (!isPinSetUp(context)) {
            return 300000L;
        }
        if (sLastAuthTime != 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime() - sLastAuthTime;
            if (elapsedRealtime >= 0 && elapsedRealtime < 300000) {
                return 300000 - elapsedRealtime;
            }
        }
        return 0L;
    }

    private static boolean getBoolean(SharedPreferences sharedPreferences, String str, boolean z) {
        try {
            return sharedPreferences.getBoolean(str, z);
        } catch (ClassCastException | SecurityException e) {
            throw new PasswordManagerStorageException(f30.m5292("Invalid password-manager authentication setting: ", str), e);
        }
    }

    private static Integer getBootCount(Context context) {
        try {
            return Integer.valueOf(Settings.Global.getInt(context.getContentResolver(), "boot_count"));
        } catch (Settings.SettingNotFoundException | SecurityException unused) {
            return null;
        }
    }

    private static synchronized SecretKey getExistingVerifierKey() {
        SecretKey readVerifierKey;
        synchronized (PasswordManagerAuth.class) {
            KeyStore keyStore = KeyStore.getInstance(ANDROID_KEYSTORE);
            keyStore.load(null);
            if (!keyStore.containsAlias(PIN_VERIFIER_KEY_ALIAS)) {
                throw PasswordManagerStorageException.keyFailure("Password-manager PIN verifier key is missing");
            }
            readVerifierKey = readVerifierKey(keyStore);
        }
        return readVerifierKey;
    }

    private static int getInt(SharedPreferences sharedPreferences, String str, int i2) {
        try {
            return sharedPreferences.getInt(str, i2);
        } catch (ClassCastException | SecurityException e) {
            throw new PasswordManagerStorageException(f30.m5292("Invalid password-manager authentication setting: ", str), e);
        }
    }

    private static long getLong(SharedPreferences sharedPreferences, String str, long j) {
        try {
            return sharedPreferences.getLong(str, j);
        } catch (ClassCastException | SecurityException e) {
            throw new PasswordManagerStorageException(f30.m5292("Invalid password-manager authentication setting: ", str), e);
        }
    }

    private static synchronized SecretKey getOrCreateVerifierKey() {
        SecretKey generateKey;
        synchronized (PasswordManagerAuth.class) {
            KeyStore keyStore = KeyStore.getInstance(ANDROID_KEYSTORE);
            keyStore.load(null);
            if (keyStore.containsAlias(PIN_VERIFIER_KEY_ALIAS)) {
                generateKey = readVerifierKey(keyStore);
            } else {
                KeyGenerator keyGenerator = KeyGenerator.getInstance(MAC_ALGORITHM, ANDROID_KEYSTORE);
                keyGenerator.init(new KeyGenParameterSpec.Builder(PIN_VERIFIER_KEY_ALIAS, 4).build());
                generateKey = keyGenerator.generateKey();
            }
        }
        return generateKey;
    }

    private static SharedPreferences getPrefs(Context context) {
        if (sPrefs == null) {
            synchronized (PasswordManagerAuth.class) {
                if (sPrefs == null) {
                    try {
                        sPrefs = context.getApplicationContext().getSharedPreferences(PREFS_NAME, 0);
                    } catch (PasswordManagerStorageException e) {
                        throw e;
                    } catch (RuntimeException e2) {
                        throw new PasswordManagerStorageException("Unable to open password-manager authentication storage", e2);
                    }
                }
            }
        }
        return sPrefs;
    }

    public static long getRemainingLockoutMs(Context context) {
        long remainingLockoutMsLocked;
        synchronized (AUTH_STATE_LOCK) {
            SharedPreferences prefs = getPrefs(context);
            remainingLockoutMsLocked = !isStorageInitialized(prefs) ? 0L : getRemainingLockoutMsLocked(context, prefs);
        }
        return remainingLockoutMsLocked;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
    
        if (getInt(r19, acr.browser.lightning.database.passwords.PasswordManagerAuth.KEY_LOCKOUT_BOOT_COUNT, -1) == r15.intValue()) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0071, code lost:
    
        if (r1 > acr.browser.lightning.database.passwords.PasswordManagerAuth.LOCKOUT_DURATION_MS) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0075, code lost:
    
        if (r1 > 0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0079, code lost:
    
        if (r3 > r13) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007b, code lost:
    
        commit(clearLockout(r19.edit()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:?, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006d, code lost:
    
        if (absoluteDifference(r13 - r11, r5) <= acr.browser.lightning.database.passwords.PasswordManagerAuth.BOOT_EPOCH_TOLERANCE_MS) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static long getRemainingLockoutMsLocked(Context context, SharedPreferences sharedPreferences) {
        String str;
        boolean contains = contains(sharedPreferences, KEY_LOCKOUT_UNTIL);
        boolean contains2 = contains(sharedPreferences, KEY_LOCKOUT_WALL_UNTIL);
        boolean contains3 = contains(sharedPreferences, KEY_LOCKOUT_BOOT_EPOCH);
        boolean contains4 = contains(sharedPreferences, KEY_LOCKOUT_BOOT_COUNT);
        if (!contains && !contains2 && !contains3 && !contains4) {
            return 0L;
        }
        if (contains && contains2 && contains3) {
            long j = getLong(sharedPreferences, KEY_LOCKOUT_UNTIL, 0L);
            long j2 = getLong(sharedPreferences, KEY_LOCKOUT_WALL_UNTIL, 0L);
            long j3 = getLong(sharedPreferences, KEY_LOCKOUT_BOOT_EPOCH, 0L);
            if (j <= 0 || j2 <= 0 || j3 <= 0) {
                str = "Password-manager lockout state is invalid";
            } else {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long currentTimeMillis = System.currentTimeMillis();
                long j4 = j - elapsedRealtime;
                Integer bootCount = getBootCount(context);
                if (bootCount != null) {
                    if (contains4) {
                    }
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    putNewLockout(context, edit);
                    commit(edit);
                    return LOCKOUT_DURATION_MS;
                }
                if (contains4) {
                    str = "Password-manager lockout boot identity is invalid";
                }
            }
        } else {
            str = "Password-manager lockout state is incomplete";
        }
        jw0.m6367(str);
        return 0L;
    }

    public static void initializeStorageForVaultWrite(Context context) {
        synchronized (AUTH_STATE_LOCK) {
            SharedPreferences prefs = getPrefs(context);
            if (!isStorageInitialized(prefs)) {
                commit(prefs.edit().putInt(KEY_STORAGE_VERSION, 1).putInt(KEY_PIN_STATE, 0));
            }
        }
    }

    public static boolean isAuthenticationValid(Context context) {
        if (!isPinSetUp(context)) {
            return true;
        }
        if (sLastAuthTime != 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime() - sLastAuthTime;
            if (elapsedRealtime >= 0 && elapsedRealtime < 300000) {
                return true;
            }
        }
        return false;
    }

    public static boolean isBiometricEnabled(Context context) {
        SharedPreferences prefs = getPrefs(context);
        return !isStorageInitialized(prefs) || getBoolean(prefs, KEY_BIOMETRIC_ENABLED, true);
    }

    public static boolean isLockOnPauseEnabled(Context context) {
        SharedPreferences prefs = getPrefs(context);
        return !isStorageInitialized(prefs) || getBoolean(prefs, KEY_LOCK_ON_PAUSE, true);
    }

    public static boolean isPinSetUp(Context context) {
        SharedPreferences prefs = getPrefs(context);
        return isStorageInitialized(prefs) && readPinRecord(prefs) != null;
    }

    public static boolean isStorageInitialized(Context context) {
        return isStorageInitialized(getPrefs(context));
    }

    private static boolean isStorageInitialized(SharedPreferences sharedPreferences) {
        String str;
        try {
            Map<String, ?> all = sharedPreferences.getAll();
            if (all.containsKey(KEY_STORAGE_VERSION)) {
                Object obj = all.get(KEY_STORAGE_VERSION);
                if ((obj instanceof Integer) && ((Integer) obj).intValue() == 1) {
                    readPinRecord(all);
                    return true;
                }
                str = "Unsupported password-manager authentication storage version";
            } else {
                if (all.isEmpty()) {
                    return false;
                }
                str = "Password-manager authentication storage has no version";
            }
            jw0.m6367(str);
            return false;
        } catch (RuntimeException e) {
            throw new PasswordManagerStorageException("Unable to read password-manager authentication storage", e);
        }
    }

    private static boolean isValidPin(String str) {
        if (str.length() < 6 || str.length() > 16) {
            return false;
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt < '0' || charAt > '9') {
                return false;
            }
        }
        return true;
    }

    public static void lockNow() {
        sLastAuthTime = 0L;
    }

    public static void markAuthenticated() {
        sLastAuthTime = SystemClock.elapsedRealtime();
    }

    private static void putNewLockout(Context context, SharedPreferences.Editor editor) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long currentTimeMillis = System.currentTimeMillis();
        editor.putLong(KEY_LOCKOUT_UNTIL, elapsedRealtime + LOCKOUT_DURATION_MS).putLong(KEY_LOCKOUT_WALL_UNTIL, LOCKOUT_DURATION_MS + currentTimeMillis).putLong(KEY_LOCKOUT_BOOT_EPOCH, currentTimeMillis - elapsedRealtime);
        Integer bootCount = getBootCount(context);
        if (bootCount == null) {
            editor.remove(KEY_LOCKOUT_BOOT_COUNT);
        } else {
            editor.putInt(KEY_LOCKOUT_BOOT_COUNT, bootCount.intValue());
        }
    }

    private static PinRecord readPinRecord(SharedPreferences sharedPreferences) {
        try {
            return readPinRecord(sharedPreferences.getAll());
        } catch (RuntimeException e) {
            throw new PasswordManagerStorageException("Unable to read password-manager PIN verifier", e);
        }
    }

    private static PinRecord readPinRecord(Map<String, ?> map) {
        String str;
        Object obj = map.get(KEY_PIN_STATE);
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            if (intValue == 0 || intValue == 1) {
                boolean containsKey = map.containsKey(KEY_PIN_VERIFIER);
                boolean containsKey2 = map.containsKey(KEY_PIN_SALT);
                boolean containsKey3 = map.containsKey(KEY_PIN_VERIFIER_VERSION);
                boolean containsKey4 = map.containsKey(KEY_PIN_VERIFIER_ALGORITHM);
                boolean z = containsKey || containsKey2 || containsKey3 || containsKey4;
                if (intValue == 0) {
                    if (!z) {
                        return null;
                    }
                    str = "Unconfigured password-manager storage contains a PIN verifier";
                } else if (containsKey && containsKey2 && containsKey3 && containsKey4) {
                    Object obj2 = map.get(KEY_PIN_VERIFIER);
                    Object obj3 = map.get(KEY_PIN_SALT);
                    Object obj4 = map.get(KEY_PIN_VERIFIER_VERSION);
                    Object obj5 = map.get(KEY_PIN_VERIFIER_ALGORITHM);
                    if ((obj2 instanceof String) && (obj3 instanceof String) && (obj4 instanceof Integer) && (obj5 instanceof String)) {
                        String str2 = (String) obj2;
                        String str3 = (String) obj3;
                        if (((Integer) obj4).intValue() == 1 && PIN_VERIFIER_ALGORITHM.equals(obj5)) {
                            validateBase64Field(str2, 32, "verifier");
                            validateBase64Field(str3, 32, "salt");
                            return new PinRecord(str2, str3);
                        }
                        str = "Unsupported password-manager PIN verifier parameters";
                    } else {
                        str = "Password-manager PIN verifier has invalid field types";
                    }
                } else {
                    str = "Password-manager PIN verifier is incomplete";
                }
            } else {
                str = "Unsupported password-manager PIN state";
            }
        } else {
            str = "Password-manager PIN state is missing or invalid";
        }
        jw0.m6367(str);
        return null;
    }

    private static SecretKey readVerifierKey(KeyStore keyStore) {
        KeyStore.Entry entry = keyStore.getEntry(PIN_VERIFIER_KEY_ALIAS, null);
        if (!(entry instanceof KeyStore.SecretKeyEntry)) {
            throw PasswordManagerStorageException.keyFailure("Password-manager PIN verifier Keystore entry has an invalid type");
        }
        SecretKey secretKey = ((KeyStore.SecretKeyEntry) entry).getSecretKey();
        if (secretKey == null || !MAC_ALGORITHM.equalsIgnoreCase(secretKey.getAlgorithm())) {
            throw PasswordManagerStorageException.keyFailure("Password-manager PIN verifier Keystore key is invalid");
        }
        return secretKey;
    }

    public static void removePin(Context context) {
        synchronized (AUTH_STATE_LOCK) {
            SharedPreferences prefs = getPrefs(context);
            if (isStorageInitialized(prefs)) {
                commit(prefs.edit().putInt(KEY_PIN_STATE, 0).remove(KEY_PIN_VERIFIER).remove(KEY_PIN_SALT).remove(KEY_PIN_VERIFIER_VERSION).remove(KEY_PIN_VERIFIER_ALGORITHM).remove(KEY_FAILED_ATTEMPTS).remove(KEY_LOCKOUT_UNTIL).remove(KEY_LOCKOUT_WALL_UNTIL).remove(KEY_LOCKOUT_BOOT_EPOCH).remove(KEY_LOCKOUT_BOOT_COUNT));
            }
            sLastAuthTime = 0L;
        }
    }

    private static SharedPreferences requireInitializedStorage(Context context) {
        SharedPreferences prefs = getPrefs(context);
        if (isStorageInitialized(prefs)) {
            return prefs;
        }
        jw0.m6367("Password-manager authentication storage is not initialized");
        return null;
    }

    public static void resetAfterKeyFailure(Context context) {
        synchronized (AUTH_STATE_LOCK) {
            SharedPreferences prefs = getPrefs(context);
            deleteVerifierKeyForReset();
            commit(prefs.edit().clear());
            sLastAuthTime = 0L;
            sPrefs = null;
        }
    }

    public static void setBiometricEnabled(Context context, boolean z) {
        synchronized (AUTH_STATE_LOCK) {
            commit(requireInitializedStorage(context).edit().putBoolean(KEY_BIOMETRIC_ENABLED, z));
        }
    }

    public static void setInitialPinAndBiometric(Context context, String str, boolean z) {
        validatePin(str);
        synchronized (AUTH_STATE_LOCK) {
            SharedPreferences prefs = getPrefs(context);
            if (isStorageInitialized(prefs) && readPinRecord(prefs) != null) {
                throw new PasswordAuthenticationChangedException();
            }
            writePinLocked(prefs, str, z);
        }
    }

    public static void setLockOnPauseEnabled(Context context, boolean z) {
        commit(requireInitializedStorage(context).edit().putBoolean(KEY_LOCK_ON_PAUSE, z));
    }

    public static void setPin(Context context, String str) {
        setInitialPinAndBiometric(context, str, !isStorageInitialized(context) || isBiometricEnabled(context));
    }

    private static void validateBase64Field(String str, int i2, String str2) {
        byte[] bArr = null;
        try {
            try {
                bArr = Base64.decode(str, 2);
                if (bArr.length == i2 && str.equals(Base64.encodeToString(bArr, 2))) {
                    Arrays.fill(bArr, (byte) 0);
                    return;
                }
                throw new PasswordManagerStorageException("Password-manager PIN " + str2 + " is invalid");
            } catch (IllegalArgumentException e) {
                throw new PasswordManagerStorageException("Password-manager PIN " + str2 + " is invalid", e);
            }
        } catch (Throwable th) {
            if (bArr != null) {
                Arrays.fill(bArr, (byte) 0);
            }
            throw th;
        }
    }

    private static void validatePin(String str) {
        if (isValidPin(str)) {
            return;
        }
        jk.m6316("PIN must contain 6 to 16 ASCII digits");
    }

    public static boolean verifyPin(Context context, String str) {
        boolean z;
        synchronized (AUTH_STATE_LOCK) {
            z = verifyPinLocked(context, requireInitializedStorage(context), str) != null;
        }
        return z;
    }

    public static PinChangeAuthorization verifyPinForChange(Context context, String str) {
        synchronized (AUTH_STATE_LOCK) {
            SharedPreferences requireInitializedStorage = requireInitializedStorage(context);
            PinRecord verifyPinLocked = verifyPinLocked(context, requireInitializedStorage, str);
            if (verifyPinLocked == null) {
                return null;
            }
            return new PinChangeAuthorization(verifyPinLocked.verifier, verifyPinLocked.salt, getBoolean(requireInitializedStorage, KEY_BIOMETRIC_ENABLED, true));
        }
    }

    private static PinRecord verifyPinLocked(Context context, SharedPreferences sharedPreferences, String str) {
        byte[] bArr;
        boolean isEqual;
        PinRecord readPinRecord = readPinRecord(sharedPreferences);
        byte[] bArr2 = null;
        if (readPinRecord != null) {
            int i2 = getInt(sharedPreferences, KEY_FAILED_ATTEMPTS, 0);
            if (i2 < 0 || i2 >= 5) {
                jw0.m6367("Invalid Password Manager failed-attempt state");
            } else if (getRemainingLockoutMsLocked(context, sharedPreferences) <= 0) {
                if (isValidPin(str)) {
                    try {
                        byte[] decode = Base64.decode(readPinRecord.verifier, 2);
                        try {
                            byte[] decodePinVerifier = decodePinVerifier(createPinVerifier(str, readPinRecord.salt, false));
                            try {
                                isEqual = MessageDigest.isEqual(decode, decodePinVerifier);
                                if (decode != null) {
                                    Arrays.fill(decode, (byte) 0);
                                }
                                if (decodePinVerifier != null) {
                                    Arrays.fill(decodePinVerifier, (byte) 0);
                                }
                            } catch (Throwable th) {
                                th = th;
                                bArr2 = decodePinVerifier;
                                bArr = bArr2;
                                bArr2 = decode;
                                if (bArr2 != null) {
                                    Arrays.fill(bArr2, (byte) 0);
                                }
                                if (bArr != null) {
                                    Arrays.fill(bArr, (byte) 0);
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bArr = null;
                    }
                } else {
                    isEqual = false;
                }
                if (isEqual) {
                    commit(clearLockout(sharedPreferences.edit()).remove(KEY_FAILED_ATTEMPTS));
                    return readPinRecord;
                }
                int i3 = i2 + 1;
                SharedPreferences.Editor putInt = sharedPreferences.edit().putInt(KEY_FAILED_ATTEMPTS, i3);
                if (i3 >= 5) {
                    putNewLockout(context, putInt);
                    putInt.putInt(KEY_FAILED_ATTEMPTS, 0);
                }
                commit(putInt);
            }
        }
        return null;
    }

    private static void writePinLocked(SharedPreferences sharedPreferences, String str, boolean z) {
        String generateSalt = generateSalt();
        commit(sharedPreferences.edit().putInt(KEY_STORAGE_VERSION, 1).putInt(KEY_PIN_STATE, 1).putString(KEY_PIN_VERIFIER, createPinVerifier(str, generateSalt, true)).putString(KEY_PIN_SALT, generateSalt).putInt(KEY_PIN_VERIFIER_VERSION, 1).putString(KEY_PIN_VERIFIER_ALGORITHM, PIN_VERIFIER_ALGORITHM).putBoolean(KEY_BIOMETRIC_ENABLED, z).remove(KEY_FAILED_ATTEMPTS).remove(KEY_LOCKOUT_UNTIL).remove(KEY_LOCKOUT_WALL_UNTIL).remove(KEY_LOCKOUT_BOOT_EPOCH).remove(KEY_LOCKOUT_BOOT_COUNT));
    }
}
