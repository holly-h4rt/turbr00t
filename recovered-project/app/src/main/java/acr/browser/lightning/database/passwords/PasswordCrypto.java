package acr.browser.lightning.database.passwords;

import acr.browser.lightning.view.Barcode;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import com.google.android.gms.stats.CodePackage;
import i.jk;
import i.jw0;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.ProviderException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class PasswordCrypto {
    private static final String ANDROID_KEYSTORE = "AndroidKeyStore";
    private static final int DATA_KEY_LENGTH_BYTES = 32;
    private static final String DATA_KEY_WRAP_CONTEXT = "idm.password-manager.vault-data-key.v1";
    private static final String FORMAT_VERSION = "1";
    private static final int GCM_IV_LENGTH = 12;
    private static final int GCM_TAG_LENGTH_BITS = 128;
    private static final int GCM_TAG_LENGTH_BYTES = 16;
    private static final String KEY_ALIAS = "idm_password_manager_vault_key_v1";
    private static final String SEPARATOR = ":";
    private static final String TRANSFORMATION = "AES/GCM/NoPadding";

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class ParsedValue {
        final byte[] ciphertext;
        final byte[] iv;

        public ParsedValue(byte[] bArr, byte[] bArr2) {
            this.iv = bArr;
            this.ciphertext = bArr2;
        }

        public void clear() {
            Arrays.fill(this.iv, (byte) 0);
            Arrays.fill(this.ciphertext, (byte) 0);
        }
    }

    private PasswordCrypto() {
    }

    private static byte[] decryptBytesWithKey(SecretKey secretKey, String str, byte[] bArr) {
        if (bArr.length == 0) {
            jk.m6316("Associated data must not be empty");
            return null;
        }
        ParsedValue parse = parse(str);
        try {
            Cipher cipher = Cipher.getInstance(TRANSFORMATION);
            cipher.init(2, secretKey, new GCMParameterSpec(128, parse.iv));
            cipher.updateAAD(bArr);
            return cipher.doFinal(parse.ciphertext);
        } finally {
            parse.clear();
        }
    }

    private static String decryptStringWithKey(SecretKey secretKey, String str, byte[] bArr) {
        byte[] bArr2 = null;
        if (bArr.length == 0) {
            jk.m6316("Associated data must not be empty");
            return null;
        }
        try {
            bArr2 = decryptBytesWithKey(secretKey, str, bArr);
            return new String(bArr2, StandardCharsets.UTF_8);
        } finally {
            if (bArr2 != null) {
                Arrays.fill(bArr2, (byte) 0);
            }
        }
    }

    public static String decryptWithKey(SecretKey secretKey, String str, byte[] bArr) {
        return decryptStringWithKey(secretKey, str, bArr);
    }

    public static synchronized void deleteVaultKeyForReset() {
        synchronized (PasswordCrypto.class) {
            requireSupported();
            try {
                KeyStore keyStore = KeyStore.getInstance(ANDROID_KEYSTORE);
                keyStore.load(null);
                if (keyStore.containsAlias(KEY_ALIAS)) {
                    keyStore.deleteEntry(KEY_ALIAS);
                }
            } catch (IOException | GeneralSecurityException | ProviderException e) {
                throw PasswordManagerStorageException.keyFailure("Unable to delete the password-manager encryption key", e);
            }
        }
    }

    private static String encryptBytesWithKey(SecretKey secretKey, byte[] bArr, byte[] bArr2) {
        if (bArr2.length == 0) {
            jk.m6316("Associated data must not be empty");
            return null;
        }
        try {
            Cipher cipher = Cipher.getInstance(TRANSFORMATION);
            cipher.init(1, secretKey);
            cipher.updateAAD(bArr2);
            byte[] iv = cipher.getIV();
            if (iv == null || iv.length != 12) {
                throw new GeneralSecurityException("Unexpected AES-GCM IV length");
            }
            byte[] doFinal = cipher.doFinal(bArr);
            String str = "1:" + Base64.encodeToString(iv, 2) + SEPARATOR + Base64.encodeToString(doFinal, 2);
            if (doFinal != null) {
                Arrays.fill(doFinal, (byte) 0);
            }
            return str;
        } catch (Throwable th) {
            if (0 != 0) {
                Arrays.fill((byte[]) null, (byte) 0);
            }
            throw th;
        }
    }

    private static String encryptStringWithKey(SecretKey secretKey, String str, byte[] bArr) {
        if (bArr.length == 0) {
            jk.m6316("Associated data must not be empty");
            return null;
        }
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        try {
            return encryptBytesWithKey(secretKey, bytes, bArr);
        } finally {
            Arrays.fill(bytes, (byte) 0);
        }
    }

    public static String encryptWithKey(SecretKey secretKey, String str, byte[] bArr) {
        return encryptStringWithKey(secretKey, str, bArr);
    }

    public static SecretKey generateVaultDataKey() {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(Barcode.QR_CODE);
        SecretKey generateKey = keyGenerator.generateKey();
        byte[] encoded = generateKey.getEncoded();
        if (encoded != null) {
            try {
                if (encoded.length == 32) {
                    Arrays.fill(encoded, (byte) 0);
                    return generateKey;
                }
            } catch (Throwable th) {
                if (encoded != null) {
                    Arrays.fill(encoded, (byte) 0);
                }
                throw th;
            }
        }
        throw new GeneralSecurityException("Unable to generate an exportable AES-256 vault data key");
    }

    private static synchronized SecretKey getExistingKey() {
        SecretKey readKey;
        synchronized (PasswordCrypto.class) {
            KeyStore keyStore = KeyStore.getInstance(ANDROID_KEYSTORE);
            keyStore.load(null);
            if (!keyStore.containsAlias(KEY_ALIAS)) {
                throw PasswordManagerStorageException.keyFailure("Password-manager Keystore key is missing");
            }
            readKey = readKey(keyStore);
        }
        return readKey;
    }

    public static SecretKey getExistingVaultMasterKey() {
        requireSupported();
        try {
            return getExistingKey();
        } catch (PasswordManagerStorageException e) {
            throw e;
        } catch (IOException | GeneralSecurityException | ProviderException e2) {
            throw PasswordManagerStorageException.keyFailure("Unable to access the password-manager encryption key", e2);
        }
    }

    private static synchronized SecretKey getOrCreateKey() {
        SecretKey generateKey;
        synchronized (PasswordCrypto.class) {
            KeyStore keyStore = KeyStore.getInstance(ANDROID_KEYSTORE);
            keyStore.load(null);
            if (keyStore.containsAlias(KEY_ALIAS)) {
                generateKey = readKey(keyStore);
            } else {
                KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", ANDROID_KEYSTORE);
                keyGenerator.init(new KeyGenParameterSpec.Builder(KEY_ALIAS, 3).setBlockModes(CodePackage.GCM).setEncryptionPaddings("NoPadding").setKeySize(Barcode.QR_CODE).build());
                generateKey = keyGenerator.generateKey();
            }
        }
        return generateKey;
    }

    public static SecretKey getOrCreateVaultMasterKeyForEmptyVault() {
        requireSupported();
        try {
            return getOrCreateKey();
        } catch (PasswordManagerStorageException e) {
            throw e;
        } catch (IOException | GeneralSecurityException | ProviderException e2) {
            throw PasswordManagerStorageException.keyFailure("Unable to initialize the password-manager encryption key", e2);
        }
    }

    public static boolean isSupported() {
        return true;
    }

    private static ParsedValue parse(String str) {
        String str2;
        int i2;
        int indexOf = str.indexOf(SEPARATOR);
        int indexOf2 = indexOf < 0 ? -1 : str.indexOf(SEPARATOR, indexOf + 1);
        if (indexOf > 0 && indexOf2 > (i2 = indexOf + 1) && indexOf2 != str.length() - 1) {
            int i3 = indexOf2 + 1;
            if (str.indexOf(SEPARATOR, i3) < 0 && "1".equals(str.substring(0, indexOf))) {
                byte[] decode = Base64.decode(str.substring(i2, indexOf2), 2);
                byte[] decode2 = Base64.decode(str.substring(i3), 2);
                if (decode.length == 12 && decode2.length >= 16) {
                    return new ParsedValue(decode, decode2);
                }
                Arrays.fill(decode, (byte) 0);
                Arrays.fill(decode2, (byte) 0);
                str2 = "Invalid password-manager ciphertext";
                jk.m6316(str2);
                return null;
            }
        }
        str2 = "Unsupported password-manager ciphertext format";
        jk.m6316(str2);
        return null;
    }

    private static SecretKey readKey(KeyStore keyStore) {
        KeyStore.Entry entry = keyStore.getEntry(KEY_ALIAS, null);
        if (!(entry instanceof KeyStore.SecretKeyEntry)) {
            throw PasswordManagerStorageException.keyFailure("Password-manager Keystore entry has an invalid type");
        }
        SecretKey secretKey = ((KeyStore.SecretKeyEntry) entry).getSecretKey();
        if (secretKey == null || !"AES".equalsIgnoreCase(secretKey.getAlgorithm())) {
            throw PasswordManagerStorageException.keyFailure("Password-manager Keystore key is invalid");
        }
        return secretKey;
    }

    private static void requireSupported() {
        if (isSupported()) {
            return;
        }
        jw0.m6367("Password manager requires Android 6.0 or newer");
    }

    public static SecretKey unwrapVaultDataKey(SecretKey secretKey, String str) {
        byte[] bArr;
        byte[] bytes = DATA_KEY_WRAP_CONTEXT.getBytes(StandardCharsets.UTF_8);
        try {
            bArr = decryptBytesWithKey(secretKey, str, bytes);
            try {
                if (bArr.length != 32) {
                    throw new GeneralSecurityException("Wrapped vault data key has an invalid length");
                }
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
                Arrays.fill(bytes, (byte) 0);
                Arrays.fill(bArr, (byte) 0);
                return secretKeySpec;
            } catch (Throwable th) {
                th = th;
                Arrays.fill(bytes, (byte) 0);
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            bArr = null;
        }
    }

    public static String wrapVaultDataKey(SecretKey secretKey, SecretKey secretKey2) {
        byte[] encoded = secretKey2.getEncoded();
        byte[] bytes = DATA_KEY_WRAP_CONTEXT.getBytes(StandardCharsets.UTF_8);
        if (encoded != null) {
            try {
                if (encoded.length == 32) {
                    String encryptBytesWithKey = encryptBytesWithKey(secretKey, encoded, bytes);
                    Arrays.fill(encoded, (byte) 0);
                    Arrays.fill(bytes, (byte) 0);
                    return encryptBytesWithKey;
                }
            } catch (Throwable th) {
                if (encoded != null) {
                    Arrays.fill(encoded, (byte) 0);
                }
                Arrays.fill(bytes, (byte) 0);
                throw th;
            }
        }
        throw new GeneralSecurityException("Vault data key is not an exportable AES-256 key");
    }
}
