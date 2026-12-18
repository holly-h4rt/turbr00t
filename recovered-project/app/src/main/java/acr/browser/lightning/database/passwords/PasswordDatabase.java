package acr.browser.lightning.database.passwords;

import acr.browser.lightning.database.passwords.PasswordTsvCodec;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseErrorHandler;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import i.f30;
import i.jk;
import i.jw0;
import i.k1;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.ProviderException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import javax.crypto.SecretKey;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PasswordDatabase extends SQLiteOpenHelper {
    private static final String AAD_CONTEXT = "idm.password-manager.credential.v2";
    private static final String COL_BINDING_ID = "binding_id";
    private static final String COL_CREATED = "created";
    private static final String COL_DOMAIN = "domain";
    private static final String COL_EXPIRES = "expires";
    private static final String COL_HTTPS_ONLY = "https_only";
    private static final String COL_ID = "_id";
    private static final String COL_METADATA_NAME = "name";
    private static final String COL_METADATA_VALUE = "value";
    private static final String COL_MODIFIED = "modified";
    private static final String COL_PAYLOAD = "payload";
    private static final String DATABASE_NAME = "password_manager_vault";
    static final int DATABASE_VERSION = 1;
    private static final int DELETE_BIND_LIMIT = 900;
    static final DatabaseErrorHandler FAIL_CLOSED_CORRUPTION_HANDLER = new Object();
    static final String FIELD_PAYLOAD = "payload";
    static final long GENERATED_RECOVERY_TTL_MS = 86400000;
    static final int MAX_GENERATED_RECOVERIES = 50;
    private static final String METADATA_WRAPPED_DATA_KEY = "wrapped_data_key_v1";
    private static final String PAYLOAD_NOTES = "notes";
    private static final String PAYLOAD_PASSWORD = "password";
    private static final String PAYLOAD_USERNAME = "username";
    private static final String RECOVERY_AAD_CONTEXT = "idm.password-manager.generated-recovery.v1";
    private static final String TABLE_GENERATED_RECOVERIES = "generated_password_recoveries";
    private static final String TABLE_METADATA = "vault_metadata";
    private static final String TABLE_PASSWORDS = "passwords";
    private static volatile PasswordDatabase sInstance;
    private final Context appContext;
    private final Object mutationLock;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class CredentialIdentity {
        final String target;
        final String username;

        public CredentialIdentity(String str, String str2) {
            this.target = str;
            this.username = str2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof CredentialIdentity) {
                CredentialIdentity credentialIdentity = (CredentialIdentity) obj;
                if (this.target.equals(credentialIdentity.target) && this.username.equals(credentialIdentity.username)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(this.target, this.username);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class CredentialPayload {
        final String notes;
        final String password;
        final String username;

        public CredentialPayload(String str, String str2, String str3) {
            this.username = str;
            this.password = str2;
            this.notes = str3;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class RecoveryPayload {
        final String password;
        final String username;

        public RecoveryPayload(String str, String str2) {
            this.username = str;
            this.password = str2;
        }
    }

    private PasswordDatabase(Context context) {
        super(context.getApplicationContext(), DATABASE_NAME, null, 1, FAIL_CLOSED_CORRUPTION_HANDLER);
        this.mutationLock = new Object();
        this.appContext = context.getApplicationContext();
    }

    public static byte[] buildAssociatedData(String str, String str2, String str3, boolean z, long j, long j2) {
        String str4;
        validateBindingId(str);
        String normalizeStoredTarget = PasswordCredentialTarget.normalizeStoredTarget(str2);
        if (normalizeStoredTarget == null) {
            str4 = "Associated-data target must be normalized";
        } else {
            if ("payload".equals(str3)) {
                Charset charset = StandardCharsets.UTF_8;
                byte[][] bArr = {AAD_CONTEXT.getBytes(charset), str.getBytes(charset), normalizeStoredTarget.getBytes(charset), str3.getBytes(charset), new byte[]{z ? (byte) 1 : (byte) 0}, ByteBuffer.allocate(8).putLong(j).array(), ByteBuffer.allocate(8).putLong(j2).array()};
                int i2 = 0;
                for (int i3 = 0; i3 < 7; i3++) {
                    i2 += bArr[i3].length + 4;
                }
                ByteBuffer allocate = ByteBuffer.allocate(i2);
                for (int i4 = 0; i4 < 7; i4++) {
                    byte[] bArr2 = bArr[i4];
                    allocate.putInt(bArr2.length).put(bArr2);
                }
                return allocate.array();
            }
            str4 = "Unknown credential field";
        }
        jk.m6316(str4);
        return null;
    }

    public static byte[] buildRecoveryAssociatedData(String str, String str2, boolean z, long j, long j2) {
        String str3;
        validateBindingId(str);
        String normalizeStoredTarget = PasswordCredentialTarget.normalizeStoredTarget(str2);
        if (normalizeStoredTarget == null) {
            str3 = "Associated-data target must be normalized";
        } else {
            if (j >= 0 && j2 > j) {
                Charset charset = StandardCharsets.UTF_8;
                byte[][] bArr = {RECOVERY_AAD_CONTEXT.getBytes(charset), str.getBytes(charset), normalizeStoredTarget.getBytes(charset), "payload".getBytes(charset), new byte[]{z ? (byte) 1 : (byte) 0}, ByteBuffer.allocate(8).putLong(j).array(), ByteBuffer.allocate(8).putLong(j2).array()};
                int i2 = 0;
                for (int i3 = 0; i3 < 7; i3++) {
                    i2 += bArr[i3].length + 4;
                }
                ByteBuffer allocate = ByteBuffer.allocate(i2);
                for (int i4 = 0; i4 < 7; i4++) {
                    byte[] bArr2 = bArr[i4];
                    allocate.putInt(bArr2.length).put(bArr2);
                }
                return allocate.array();
            }
            str3 = "Recovery timestamps are invalid";
        }
        jk.m6316(str3);
        return null;
    }

    private static void copyPersistedState(PasswordEntry passwordEntry, PasswordEntry passwordEntry2) {
        passwordEntry2.setId(passwordEntry.getId());
        passwordEntry2.setBindingId(passwordEntry.getBindingId());
        passwordEntry2.setDomain(passwordEntry.getDomain());
        passwordEntry2.setUsername(passwordEntry.getUsername());
        passwordEntry2.setDecryptedPassword(passwordEntry.getDecryptedPassword());
        passwordEntry2.setNotes(passwordEntry.getNotes());
        passwordEntry2.setHttpsOnly(passwordEntry.isHttpsOnly());
        passwordEntry2.setCreatedTime(passwordEntry.getCreatedTime());
        passwordEntry2.setModifiedTime(passwordEntry.getModifiedTime());
        passwordEntry2.setEncryptedPayload(passwordEntry.getEncryptedPayload());
    }

    private int countGeneratedRecoveries(SQLiteDatabase sQLiteDatabase) {
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT COUNT(*) FROM generated_password_recoveries", null);
        try {
            if (!rawQuery.moveToFirst() || !rawQuery.isLast()) {
                throw new PasswordManagerStorageException("Unable to count generated-password recoveries");
            }
            long j = rawQuery.getLong(0);
            if (j < 0 || j > 2147483647L) {
                throw new PasswordManagerStorageException("Generated-password recovery count is invalid");
            }
            int i2 = (int) j;
            rawQuery.close();
            return i2;
        } catch (Throwable th) {
            if (rawQuery != null) {
                try {
                    rawQuery.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private static void createMetadataTable(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE vault_metadata (name TEXT PRIMARY KEY NOT NULL, value TEXT NOT NULL)");
    }

    private static CredentialPayload decodeCredentialPayload(String str, String str2) {
        try {
            JSONTokener jSONTokener = new JSONTokener(str2);
            Object nextValue = jSONTokener.nextValue();
            if (!(nextValue instanceof JSONObject) || jSONTokener.nextClean() != 0) {
                throw new JSONException("Credential payload must contain one JSON object");
            }
            JSONObject jSONObject = (JSONObject) nextValue;
            if (jSONObject.length() != 3 || !jSONObject.has(PAYLOAD_USERNAME) || !jSONObject.has(PAYLOAD_PASSWORD) || !jSONObject.has(PAYLOAD_NOTES)) {
                throw new JSONException("Credential payload fields are invalid");
            }
            String requireJsonString = requireJsonString(jSONObject, PAYLOAD_USERNAME);
            String requireJsonString2 = requireJsonString(jSONObject, PAYLOAD_PASSWORD);
            String requireJsonString3 = requireJsonString(jSONObject, PAYLOAD_NOTES);
            PasswordCredentialLimits.requireValidCredential(str, requireJsonString, requireJsonString2, requireJsonString3);
            return new CredentialPayload(requireJsonString, requireJsonString2, requireJsonString3);
        } catch (IllegalArgumentException | JSONException e) {
            throw new PasswordManagerStorageException("Password-manager credential payload is invalid", e);
        }
    }

    private static RecoveryPayload decodeRecoveryPayload(String str, String str2) {
        try {
            JSONTokener jSONTokener = new JSONTokener(str2);
            Object nextValue = jSONTokener.nextValue();
            if (!(nextValue instanceof JSONObject) || jSONTokener.nextClean() != 0) {
                throw new JSONException("Recovery payload must contain one JSON object");
            }
            JSONObject jSONObject = (JSONObject) nextValue;
            if (jSONObject.length() != 2 || !jSONObject.has(PAYLOAD_USERNAME) || !jSONObject.has(PAYLOAD_PASSWORD)) {
                throw new JSONException("Recovery payload fields are invalid");
            }
            String requireJsonString = requireJsonString(jSONObject, PAYLOAD_USERNAME);
            String requireJsonString2 = requireJsonString(jSONObject, PAYLOAD_PASSWORD);
            PasswordCredentialLimits.requireValidCredential(str, requireJsonString, requireJsonString2, "");
            if (requireJsonString2.isEmpty()) {
                throw new IllegalArgumentException("Recovered password is empty");
            }
            return new RecoveryPayload(requireJsonString, requireJsonString2);
        } catch (IllegalArgumentException | JSONException e) {
            throw new PasswordManagerStorageException("Generated-password recovery payload is invalid", e);
        }
    }

    private static String decryptPayload(SecretKey secretKey, String str, byte[] bArr) {
        try {
            return PasswordCrypto.decryptWithKey(secretKey, str, bArr);
        } catch (PasswordManagerStorageException e) {
            throw e;
        } catch (IllegalArgumentException e2) {
            throw new PasswordManagerStorageException("Unable to decrypt password-manager data", e2);
        } catch (GeneralSecurityException | ProviderException e3) {
            throw PasswordManagerStorageException.keyFailure("Unable to authenticate password-manager data with its encryption key", e3);
        }
    }

    private static String encodeCredentialPayload(String str, String str2, String str3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(PAYLOAD_USERNAME, str);
            jSONObject.put(PAYLOAD_PASSWORD, str2);
            jSONObject.put(PAYLOAD_NOTES, str3);
            String jSONObject2 = jSONObject.toString();
            if (jSONObject2 != null) {
                return jSONObject2;
            }
            throw new JSONException("Unable to encode credential payload");
        } catch (JSONException e) {
            throw new PasswordManagerStorageException("Unable to encode password-manager credential payload", e);
        }
    }

    private static String encodeRecoveryPayload(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(PAYLOAD_USERNAME, str);
            jSONObject.put(PAYLOAD_PASSWORD, str2);
            String jSONObject2 = jSONObject.toString();
            if (jSONObject2 != null) {
                return jSONObject2;
            }
            throw new JSONException("Unable to encode recovery payload");
        } catch (JSONException e) {
            throw new PasswordManagerStorageException("Unable to encode generated-password recovery payload", e);
        }
    }

    private static String encryptRecoveryPayload(SecretKey secretKey, String str, String str2, String str3, String str4, boolean z, long j, long j2) {
        byte[] buildRecoveryAssociatedData = buildRecoveryAssociatedData(str, str2, z, j, j2);
        try {
            try {
                return PasswordCrypto.encryptWithKey(secretKey, encodeRecoveryPayload(str3, str4), buildRecoveryAssociatedData);
            } catch (GeneralSecurityException | ProviderException e) {
                throw new PasswordManagerStorageException("Unable to encrypt generated-password recovery", e);
            }
        } finally {
            Arrays.fill(buildRecoveryAssociatedData, (byte) 0);
        }
    }

    private void ensureAuthenticationState(SQLiteDatabase sQLiteDatabase, boolean z) {
        if (PasswordManagerAuth.isStorageInitialized(this.appContext)) {
            return;
        }
        if (hasVaultRows(sQLiteDatabase)) {
            jw0.m6367("Password-manager authentication storage is missing for an existing vault");
        } else if (z) {
            PasswordManagerAuth.initializeStorageForVaultWrite(this.appContext);
        }
    }

    private long findDuplicateRowId(SQLiteDatabase sQLiteDatabase, SecretKey secretKey, String str, String str2, long j) {
        Cursor query = sQLiteDatabase.query(TABLE_PASSWORDS, new String[]{COL_ID, COL_BINDING_ID, COL_DOMAIN, COL_HTTPS_ONLY, "payload", COL_CREATED, COL_MODIFIED}, "domain = ?", new String[]{str}, null, null, null);
        while (query.moveToNext()) {
            try {
                long j2 = query.getLong(requireColumn(query, COL_ID));
                if (j2 != j) {
                    String string = query.getString(requireColumn(query, COL_BINDING_ID));
                    validateBindingId(string);
                    if (!str.equals(PasswordCredentialTarget.normalizeStoredTarget(query.getString(requireColumn(query, COL_DOMAIN))))) {
                        throw new PasswordManagerStorageException("Password-manager credential has an invalid target");
                    }
                    boolean readHttpsOnly = readHttpsOnly(query);
                    String string2 = query.getString(requireColumn(query, "payload"));
                    if (TextUtils.isEmpty(string2)) {
                        throw new PasswordManagerStorageException("Password-manager credential has an empty encrypted payload");
                    }
                    byte[] buildAssociatedData = buildAssociatedData(string, str, "payload", readHttpsOnly, query.getLong(requireColumn(query, COL_CREATED)), query.getLong(requireColumn(query, COL_MODIFIED)));
                    try {
                        String str3 = decodeCredentialPayload(str, decryptPayload(secretKey, string2, buildAssociatedData)).username;
                        Arrays.fill(buildAssociatedData, (byte) 0);
                        if (str2.equals(str3)) {
                            query.close();
                            return j2;
                        }
                    } catch (Throwable th) {
                        Arrays.fill(buildAssociatedData, (byte) 0);
                        throw th;
                    }
                }
            } finally {
            }
        }
        query.close();
        return -1L;
    }

    private PasswordEntry fromCursor(Cursor cursor, SecretKey secretKey) {
        String str;
        long j = cursor.getLong(requireColumn(cursor, COL_ID));
        if (j > 0) {
            String string = cursor.getString(requireColumn(cursor, COL_BINDING_ID));
            validateBindingId(string);
            String normalizeStoredTarget = PasswordCredentialTarget.normalizeStoredTarget(cursor.getString(requireColumn(cursor, COL_DOMAIN)));
            if (normalizeStoredTarget != null) {
                boolean readHttpsOnly = readHttpsOnly(cursor);
                String string2 = cursor.getString(requireColumn(cursor, "payload"));
                if (!TextUtils.isEmpty(string2)) {
                    long j2 = cursor.getLong(requireColumn(cursor, COL_CREATED));
                    long j3 = cursor.getLong(requireColumn(cursor, COL_MODIFIED));
                    byte[] buildAssociatedData = buildAssociatedData(string, normalizeStoredTarget, "payload", readHttpsOnly, j2, j3);
                    try {
                        CredentialPayload decodeCredentialPayload = decodeCredentialPayload(normalizeStoredTarget, decryptPayload(secretKey, string2, buildAssociatedData));
                        Arrays.fill(buildAssociatedData, (byte) 0);
                        PasswordEntry passwordEntry = new PasswordEntry();
                        passwordEntry.setId(j);
                        passwordEntry.setBindingId(string);
                        passwordEntry.setDomain(normalizeStoredTarget);
                        passwordEntry.setUsername(decodeCredentialPayload.username);
                        passwordEntry.setDecryptedPassword(decodeCredentialPayload.password);
                        passwordEntry.setNotes(decodeCredentialPayload.notes);
                        passwordEntry.setHttpsOnly(readHttpsOnly);
                        passwordEntry.setEncryptedPayload(string2);
                        passwordEntry.setCreatedTime(j2);
                        passwordEntry.setModifiedTime(j3);
                        return passwordEntry;
                    } catch (Throwable th) {
                        Arrays.fill(buildAssociatedData, (byte) 0);
                        throw th;
                    }
                }
                str = "Password-manager credential has an empty encrypted payload";
            } else {
                str = "Password-manager credential has an invalid target";
            }
        } else {
            str = "Password-manager credential has an invalid row id";
        }
        jw0.m6367(str);
        return null;
    }

    private GeneratedPasswordRecovery generatedRecoveryFromCursor(Cursor cursor, SecretKey secretKey, long j) {
        return generatedRecoveryFromCursor(cursor, secretKey, j, false);
    }

    private GeneratedPasswordRecovery generatedRecoveryFromCursor(Cursor cursor, SecretKey secretKey, long j, boolean z) {
        String str;
        long j2 = cursor.getLong(requireColumn(cursor, COL_ID));
        if (j2 > 0) {
            String string = cursor.getString(requireColumn(cursor, COL_BINDING_ID));
            validateBindingId(string);
            String normalizeStoredTarget = PasswordCredentialTarget.normalizeStoredTarget(cursor.getString(requireColumn(cursor, COL_DOMAIN)));
            if (normalizeStoredTarget != null) {
                boolean readHttpsOnly = readHttpsOnly(cursor);
                long j3 = cursor.getLong(requireColumn(cursor, COL_CREATED));
                long j4 = cursor.getLong(requireColumn(cursor, COL_EXPIRES));
                if (j3 < 0 || j4 <= j3) {
                    str = "Generated-password recovery has invalid timestamps";
                } else {
                    if (!z && j4 <= j) {
                        throw new PasswordCredentialChangedException();
                    }
                    String string2 = cursor.getString(requireColumn(cursor, "payload"));
                    if (!TextUtils.isEmpty(string2)) {
                        byte[] buildRecoveryAssociatedData = buildRecoveryAssociatedData(string, normalizeStoredTarget, readHttpsOnly, j3, j4);
                        try {
                            RecoveryPayload decodeRecoveryPayload = decodeRecoveryPayload(normalizeStoredTarget, decryptPayload(secretKey, string2, buildRecoveryAssociatedData));
                            Arrays.fill(buildRecoveryAssociatedData, (byte) 0);
                            return new GeneratedPasswordRecovery(j2, string, normalizeStoredTarget, decodeRecoveryPayload.username, decodeRecoveryPayload.password, readHttpsOnly, j3, j4);
                        } catch (Throwable th) {
                            Arrays.fill(buildRecoveryAssociatedData, (byte) 0);
                            throw th;
                        }
                    }
                    str = "Generated-password recovery has an empty encrypted payload";
                }
            } else {
                str = "Generated-password recovery has an invalid target";
            }
        } else {
            str = "Generated-password recovery has an invalid row id";
        }
        jw0.m6367(str);
        return null;
    }

    public static PasswordDatabase getInstance(Context context) {
        if (sInstance == null) {
            synchronized (PasswordDatabase.class) {
                if (sInstance == null) {
                    sInstance = new PasswordDatabase(context);
                }
            }
        }
        return sInstance;
    }

    private boolean hasGeneratedRecoveries(SQLiteDatabase sQLiteDatabase) {
        Cursor query = sQLiteDatabase.query(TABLE_GENERATED_RECOVERIES, new String[]{COL_ID}, null, null, null, null, null, HomeTabInfo.ALL_FRAG_POS);
        try {
            boolean moveToFirst = query.moveToFirst();
            query.close();
            return moveToFirst;
        } catch (Throwable th) {
            if (query == null) {
                throw th;
            }
            try {
                query.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    private boolean hasPasswords(SQLiteDatabase sQLiteDatabase) {
        Cursor query = sQLiteDatabase.query(TABLE_PASSWORDS, new String[]{COL_ID}, null, null, null, null, null, HomeTabInfo.ALL_FRAG_POS);
        try {
            boolean moveToFirst = query.moveToFirst();
            query.close();
            return moveToFirst;
        } catch (Throwable th) {
            if (query == null) {
                throw th;
            }
            try {
                query.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    private boolean hasVaultRows(SQLiteDatabase sQLiteDatabase) {
        return hasPasswords(sQLiteDatabase) || hasGeneratedRecoveries(sQLiteDatabase);
    }

    private int importRecordsAtomicallyInternal(List<PasswordTsvCodec.Record> list) {
        String str;
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ensureAuthenticationState(writableDatabase, true);
        SecretKey requireVaultDataKey = requireVaultDataKey(writableDatabase, true);
        List<PasswordEntry> readAllPasswords = readAllPasswords(writableDatabase, requireVaultDataKey);
        HashMap hashMap = new HashMap();
        for (PasswordEntry passwordEntry : readAllPasswords) {
            String normalizeStoredTarget = PasswordCredentialTarget.normalizeStoredTarget(passwordEntry.getDomain());
            if (normalizeStoredTarget != null) {
                passwordEntry.setDomain(normalizeStoredTarget);
                if (hashMap.put(new CredentialIdentity(normalizeStoredTarget, passwordEntry.getUsername()), passwordEntry) != null) {
                    str = "Database contains duplicate credential identities";
                }
            } else {
                str = "Database contains an invalid credential target";
            }
            jw0.m6367(str);
            return 0;
        }
        long currentTimeMillis = System.currentTimeMillis();
        writableDatabase.beginTransaction();
        try {
            for (PasswordTsvCodec.Record record : list) {
                String normalizeStoredTarget2 = PasswordCredentialTarget.normalizeStoredTarget(record.target);
                if (normalizeStoredTarget2 == null) {
                    throw new IllegalArgumentException("Invalid credential target");
                }
                if (TextUtils.isEmpty(record.username) && TextUtils.isEmpty(record.password)) {
                    throw new IllegalArgumentException("Username and password must not both be empty");
                }
                CredentialIdentity credentialIdentity = new CredentialIdentity(normalizeStoredTarget2, record.username);
                PasswordEntry passwordEntry2 = (PasswordEntry) hashMap.get(credentialIdentity);
                if (passwordEntry2 == null) {
                    PasswordEntry passwordEntry3 = new PasswordEntry();
                    passwordEntry3.setDomain(normalizeStoredTarget2);
                    passwordEntry3.setUsername(record.username);
                    passwordEntry3.setDecryptedPassword(record.password);
                    passwordEntry3.setNotes(record.notes);
                    passwordEntry3.setHttpsOnly(record.httpsOnly);
                    passwordEntry3.setCreatedTime(currentTimeMillis);
                    passwordEntry3.setModifiedTime(currentTimeMillis);
                    insertPassword(writableDatabase, passwordEntry3, requireVaultDataKey);
                    hashMap.put(credentialIdentity, passwordEntry3);
                } else {
                    passwordEntry2.setDomain(normalizeStoredTarget2);
                    passwordEntry2.setUsername(record.username);
                    passwordEntry2.setDecryptedPassword(record.password);
                    passwordEntry2.setNotes(record.notes);
                    passwordEntry2.setHttpsOnly(record.httpsOnly);
                    passwordEntry2.setModifiedTime(currentTimeMillis);
                    updatePassword(writableDatabase, passwordEntry2, requireVaultDataKey);
                }
            }
            writableDatabase.setTransactionSuccessful();
            writableDatabase.endTransaction();
            return list.size();
        } catch (Throwable th) {
            writableDatabase.endTransaction();
            throw th;
        }
    }

    private long insertPassword(SQLiteDatabase sQLiteDatabase, PasswordEntry passwordEntry, SecretKey secretKey) {
        String uuid = UUID.randomUUID().toString();
        ContentValues contentValues = toContentValues(passwordEntry, uuid, secretKey);
        contentValues.put(COL_BINDING_ID, uuid);
        long insertOrThrow = sQLiteDatabase.insertOrThrow(TABLE_PASSWORDS, null, contentValues);
        if (insertOrThrow <= 0) {
            jw0.m6367("Password-manager credential insert returned an invalid row id");
            return 0L;
        }
        passwordEntry.setId(insertOrThrow);
        passwordEntry.setBindingId(uuid);
        return insertOrThrow;
    }

    private void insertWrappedDataKey(SQLiteDatabase sQLiteDatabase, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_METADATA_NAME, METADATA_WRAPPED_DATA_KEY);
        contentValues.put(COL_METADATA_VALUE, str);
        if (sQLiteDatabase.insertOrThrow(TABLE_METADATA, null, contentValues) <= 0) {
            jw0.m6367("Unable to persist the password-manager vault data key");
        }
    }

    public static boolean isValidCredentialDomain(String str) {
        return PasswordCredentialTarget.isValidStoredTarget(str);
    }

    public static /* synthetic */ int lambda$readAllPasswords$1(PasswordEntry passwordEntry, PasswordEntry passwordEntry2) {
        String domain = passwordEntry.getDomain();
        String domain2 = passwordEntry2.getDomain();
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        int compare = comparator.compare(domain, domain2);
        return compare == 0 ? comparator.compare(passwordEntry.getUsername(), passwordEntry2.getUsername()) : compare;
    }

    public static /* synthetic */ void lambda$static$0(SQLiteDatabase sQLiteDatabase) {
        PasswordManagerStorageException passwordManagerStorageException = new PasswordManagerStorageException("Password-manager vault is corrupt and was not modified");
        if (sQLiteDatabase == null) {
            throw passwordManagerStorageException;
        }
        if (!sQLiteDatabase.isOpen()) {
            throw passwordManagerStorageException;
        }
        try {
            sQLiteDatabase.close();
            throw passwordManagerStorageException;
        } catch (RuntimeException e) {
            passwordManagerStorageException.addSuppressed(e);
            throw passwordManagerStorageException;
        }
    }

    private int purgeExpiredGeneratedRecoveries(SQLiteDatabase sQLiteDatabase, SecretKey secretKey, long j) {
        Cursor query = sQLiteDatabase.query(TABLE_GENERATED_RECOVERIES, null, "expires <= ?", new String[]{String.valueOf(j)}, null, null, null);
        while (query.moveToNext()) {
            try {
                PasswordDatabase passwordDatabase = this;
                SecretKey secretKey2 = secretKey;
                long j2 = j;
                passwordDatabase.generatedRecoveryFromCursor(query, secretKey2, j2, true);
                this = passwordDatabase;
                secretKey = secretKey2;
                j = j2;
            } finally {
            }
        }
        query.close();
        return sQLiteDatabase.delete(TABLE_GENERATED_RECOVERIES, "expires <= ?", new String[]{String.valueOf(j)});
    }

    private List<PasswordEntry> readAllPasswords(SQLiteDatabase sQLiteDatabase, SecretKey secretKey) {
        ArrayList arrayList = new ArrayList();
        Cursor query = sQLiteDatabase.query(TABLE_PASSWORDS, null, null, null, null, null, "domain ASC");
        while (query.moveToNext()) {
            try {
                arrayList.add(fromCursor(query, secretKey));
            } catch (Throwable th) {
                if (query == null) {
                    throw th;
                }
                try {
                    query.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        }
        query.close();
        Collections.sort(arrayList, new k1(29));
        return arrayList;
    }

    private String readBindingId(SQLiteDatabase sQLiteDatabase, long j) {
        Cursor query = sQLiteDatabase.query(TABLE_PASSWORDS, new String[]{COL_BINDING_ID}, "_id = ?", new String[]{String.valueOf(j)}, null, null, null);
        try {
            if (!query.moveToFirst() || !query.isLast()) {
                throw new PasswordCredentialChangedException();
            }
            String string = query.getString(0);
            validateBindingId(string);
            query.close();
            return string;
        } catch (Throwable th) {
            if (query == null) {
                throw th;
            }
            try {
                query.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    private GeneratedPasswordRecovery readGeneratedRecovery(SQLiteDatabase sQLiteDatabase, SecretKey secretKey, long j, String str, long j2) {
        Cursor query = sQLiteDatabase.query(TABLE_GENERATED_RECOVERIES, null, "_id = ? AND binding_id = ?", new String[]{String.valueOf(j), str}, null, null, null);
        try {
            if (!query.moveToFirst() || !query.isLast()) {
                throw new PasswordCredentialChangedException();
            }
            GeneratedPasswordRecovery generatedRecoveryFromCursor = generatedRecoveryFromCursor(query, secretKey, j2);
            query.close();
            return generatedRecoveryFromCursor;
        } catch (Throwable th) {
            if (query == null) {
                throw th;
            }
            try {
                query.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    private static boolean readHttpsOnly(Cursor cursor) {
        int requireColumn = requireColumn(cursor, COL_HTTPS_ONLY);
        if (cursor.getType(requireColumn) == 1) {
            long j = cursor.getLong(requireColumn);
            if (j == 0 || j == 1) {
                return j == 1;
            }
        }
        jw0.m6367("Password-manager credential has an invalid HTTPS-only value");
        return false;
    }

    private String readWrappedDataKey(SQLiteDatabase sQLiteDatabase) {
        Cursor query = sQLiteDatabase.query(TABLE_METADATA, new String[]{COL_METADATA_VALUE}, "name = ?", new String[]{METADATA_WRAPPED_DATA_KEY}, null, null, null);
        try {
            if (!query.moveToFirst()) {
                query.close();
                return null;
            }
            if (!query.isLast()) {
                throw new PasswordManagerStorageException("Password-manager vault contains duplicate data keys");
            }
            String string = query.getString(0);
            if (TextUtils.isEmpty(string)) {
                throw new PasswordManagerStorageException("Password-manager vault data key is empty");
            }
            query.close();
            return string;
        } catch (Throwable th) {
            if (query == null) {
                throw th;
            }
            try {
                query.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    private static String requireCanonicalTarget(String str) {
        String normalizeStoredTarget = PasswordCredentialTarget.normalizeStoredTarget(str);
        if (normalizeStoredTarget != null) {
            return normalizeStoredTarget;
        }
        jk.m6316("Invalid credential target");
        return null;
    }

    private static int requireColumn(Cursor cursor, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        jw0.m6367(f30.m5292("Password-manager database is missing column: ", str));
        return 0;
    }

    private int requireGeneratedRecoveryCountWithinLimit(SQLiteDatabase sQLiteDatabase) {
        int countGeneratedRecoveries = countGeneratedRecoveries(sQLiteDatabase);
        if (countGeneratedRecoveries <= 50) {
            return countGeneratedRecoveries;
        }
        jw0.m6367("Generated-password recovery storage exceeds its row limit");
        return 0;
    }

    private static String requireJsonString(JSONObject jSONObject, String str) {
        Object obj = jSONObject.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        throw new JSONException(f30.m5292("Credential payload field is not a string: ", str));
    }

    private static long requireRecoveryExpiry(long j) {
        requireValidRecoveryClock(j);
        try {
            return Math.addExact(j, GENERATED_RECOVERY_TTL_MS);
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException("Generated-password recovery time is out of range", e);
        }
    }

    private static void requireRecoveryRowReference(long j, String str) {
        String str2;
        if (j <= 0) {
            str2 = "Recovery row id must be positive";
        } else {
            if (!TextUtils.isEmpty(str)) {
                try {
                    if (UUID.fromString(str).toString().equals(str)) {
                        return;
                    } else {
                        throw new IllegalArgumentException("Recovery row binding is invalid");
                    }
                } catch (IllegalArgumentException e) {
                    throw new IllegalArgumentException("Recovery row binding is invalid", e);
                }
            }
            str2 = "Recovery row binding is required";
        }
        jk.m6316(str2);
    }

    private static void requireValidRecoveryClock(long j) {
        if (j < 0) {
            jk.m6316("Generated-password recovery time must not be negative");
        }
    }

    private SecretKey requireVaultDataKey(SQLiteDatabase sQLiteDatabase, boolean z) {
        String readWrappedDataKey = readWrappedDataKey(sQLiteDatabase);
        if (readWrappedDataKey != null) {
            return unwrapVaultDataKey(readWrappedDataKey);
        }
        if (hasVaultRows(sQLiteDatabase) || !z) {
            jw0.m6367("Password-manager vault data key is missing");
            return null;
        }
        SecretKey orCreateVaultMasterKeyForEmptyVault = PasswordCrypto.getOrCreateVaultMasterKeyForEmptyVault();
        try {
            SecretKey generateVaultDataKey = PasswordCrypto.generateVaultDataKey();
            insertWrappedDataKey(sQLiteDatabase, PasswordCrypto.wrapVaultDataKey(orCreateVaultMasterKeyForEmptyVault, generateVaultDataKey));
            return generateVaultDataKey;
        } catch (IllegalArgumentException e) {
            throw new PasswordManagerStorageException("Unable to initialize the password-manager vault data key", e);
        } catch (GeneralSecurityException | ProviderException e2) {
            throw PasswordManagerStorageException.keyFailure("Unable to initialize the password-manager vault data key", e2);
        }
    }

    private ContentValues toContentValues(PasswordEntry passwordEntry, String str, SecretKey secretKey) {
        validateBindingId(str);
        String requireCanonicalTarget = requireCanonicalTarget(passwordEntry.getDomain());
        if (!passwordEntry.hasDecryptedPassword()) {
            jk.m6316("Credential password plaintext is unavailable for persistence");
            return null;
        }
        PasswordCredentialLimits.requireValidCredential(requireCanonicalTarget, passwordEntry.getUsername(), passwordEntry.getDecryptedPassword(), passwordEntry.getNotes());
        byte[] buildAssociatedData = buildAssociatedData(str, requireCanonicalTarget, "payload", passwordEntry.isHttpsOnly(), passwordEntry.getCreatedTime(), passwordEntry.getModifiedTime());
        try {
            try {
                String encryptWithKey = PasswordCrypto.encryptWithKey(secretKey, encodeCredentialPayload(passwordEntry.getUsername(), passwordEntry.getDecryptedPassword(), passwordEntry.getNotes()), buildAssociatedData);
                Arrays.fill(buildAssociatedData, (byte) 0);
                passwordEntry.setDomain(requireCanonicalTarget);
                passwordEntry.setEncryptedPayload(encryptWithKey);
                ContentValues contentValues = new ContentValues();
                contentValues.put(COL_DOMAIN, requireCanonicalTarget);
                contentValues.put(COL_HTTPS_ONLY, Integer.valueOf(passwordEntry.isHttpsOnly() ? 1 : 0));
                contentValues.put("payload", encryptWithKey);
                contentValues.put(COL_CREATED, Long.valueOf(passwordEntry.getCreatedTime()));
                contentValues.put(COL_MODIFIED, Long.valueOf(passwordEntry.getModifiedTime()));
                return contentValues;
            } catch (GeneralSecurityException | ProviderException e) {
                throw new PasswordManagerStorageException("Unable to encrypt password-manager data", e);
            }
        } catch (Throwable th) {
            Arrays.fill(buildAssociatedData, (byte) 0);
            throw th;
        }
    }

    private SecretKey unwrapVaultDataKey(String str) {
        try {
            return PasswordCrypto.unwrapVaultDataKey(PasswordCrypto.getExistingVaultMasterKey(), str);
        } catch (IllegalArgumentException e) {
            throw new PasswordManagerStorageException("Password-manager vault data key is invalid", e);
        } catch (GeneralSecurityException | ProviderException e2) {
            throw PasswordManagerStorageException.keyFailure("Unable to unlock the password-manager vault data key", e2);
        }
    }

    private int updatePassword(SQLiteDatabase sQLiteDatabase, PasswordEntry passwordEntry, SecretKey secretKey) {
        String readBindingId = readBindingId(sQLiteDatabase, passwordEntry.getId());
        if (!readBindingId.equals(passwordEntry.getBindingId())) {
            throw new PasswordCredentialChangedException();
        }
        int update = sQLiteDatabase.update(TABLE_PASSWORDS, toContentValues(passwordEntry, readBindingId, secretKey), "_id = ?", new String[]{String.valueOf(passwordEntry.getId())});
        if (update != 1) {
            throw new PasswordCredentialChangedException();
        }
        passwordEntry.setBindingId(readBindingId);
        return update;
    }

    public static void validateBindingId(String str) {
        if (TextUtils.isEmpty(str)) {
            jw0.m6367("Password-manager credential binding is missing");
            return;
        }
        try {
            if (UUID.fromString(str).toString().equals(str)) {
            } else {
                throw new PasswordManagerStorageException("Password-manager credential binding is invalid");
            }
        } catch (IllegalArgumentException e) {
            throw new PasswordManagerStorageException("Password-manager credential binding is invalid", e);
        }
    }

    /* renamed from: ۦۖۢ */
    public static /* synthetic */ int m1433(PasswordEntry passwordEntry, PasswordEntry passwordEntry2) {
        return lambda$readAllPasswords$1(passwordEntry, passwordEntry2);
    }

    public int deleteAllPasswords() {
        int delete;
        try {
            synchronized (this.mutationLock) {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                ensureAuthenticationState(writableDatabase, true);
                delete = writableDatabase.delete(TABLE_PASSWORDS, null, null);
            }
            return delete;
        } catch (SQLException e) {
            throw new PasswordManagerStorageException("Unable to delete password-manager credentials", e);
        }
    }

    public int deletePasswords(List<Long> list) {
        int i2;
        int i3 = 0;
        if (list.isEmpty()) {
            return 0;
        }
        HashSet hashSet = new HashSet(list.size());
        for (Long l : list) {
            if (l == null || l.longValue() <= 0 || !hashSet.add(l)) {
                jk.m6316("Credential row ids must be positive and unique");
                return 0;
            }
        }
        try {
            synchronized (this.mutationLock) {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                ensureAuthenticationState(writableDatabase, true);
                writableDatabase.beginTransaction();
                i2 = 0;
                while (i3 < list.size()) {
                    try {
                        int i4 = i3 + DELETE_BIND_LIMIT;
                        int min = Math.min(i4, list.size());
                        StringBuilder sb = new StringBuilder(COL_ID);
                        sb.append(" IN (");
                        String[] strArr = new String[min - i3];
                        for (int i5 = i3; i5 < min; i5++) {
                            if (i5 > i3) {
                                sb.append(',');
                            }
                            sb.append('?');
                            strArr[i5 - i3] = String.valueOf(list.get(i5));
                        }
                        sb.append(')');
                        i2 += writableDatabase.delete(TABLE_PASSWORDS, sb.toString(), strArr);
                        i3 = i4;
                    } finally {
                        writableDatabase.endTransaction();
                    }
                }
                if (i2 != list.size()) {
                    throw new PasswordCredentialChangedException();
                }
                writableDatabase.setTransactionSuccessful();
            }
            return i2;
        } catch (PasswordManagerStorageException e) {
            throw e;
        } catch (SQLException e2) {
            throw new PasswordManagerStorageException("Unable to delete password-manager credentials", e2);
        }
    }

    public void discardGeneratedPasswordRecovery(long j, String str) {
        discardGeneratedPasswordRecovery(j, str, System.currentTimeMillis());
    }

    public void discardGeneratedPasswordRecovery(long j, String str, long j2) {
        requireRecoveryRowReference(j, str);
        requireValidRecoveryClock(j2);
        try {
            synchronized (this.mutationLock) {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                ensureAuthenticationState(writableDatabase, false);
                writableDatabase.beginTransaction();
                try {
                    if (requireGeneratedRecoveryCountWithinLimit(writableDatabase) == 0) {
                        throw new PasswordCredentialChangedException();
                    }
                    purgeExpiredGeneratedRecoveries(writableDatabase, requireVaultDataKey(writableDatabase, false), j2);
                    if (writableDatabase.delete(TABLE_GENERATED_RECOVERIES, "_id = ? AND binding_id = ?", new String[]{String.valueOf(j), str}) != 1) {
                        throw new PasswordCredentialChangedException();
                    }
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            }
        } catch (PasswordManagerStorageException e) {
            throw e;
        } catch (SQLException e2) {
            throw new PasswordManagerStorageException("Unable to discard generated-password recovery", e2);
        }
    }

    public PasswordEntry findPassword(String str, String str2) {
        PasswordEntry passwordEntry;
        try {
            synchronized (this.mutationLock) {
                SQLiteDatabase readableDatabase = getReadableDatabase();
                ensureAuthenticationState(readableDatabase, false);
                String requireCanonicalTarget = requireCanonicalTarget(str);
                if (hasPasswords(readableDatabase)) {
                    SecretKey requireVaultDataKey = requireVaultDataKey(readableDatabase, false);
                    Cursor query = readableDatabase.query(TABLE_PASSWORDS, null, "domain = ?", new String[]{requireCanonicalTarget}, null, null, null);
                    do {
                        try {
                            if (query.moveToNext()) {
                                passwordEntry = fromCursor(query, requireVaultDataKey);
                            } else {
                                query.close();
                            }
                        } finally {
                        }
                    } while (!str2.equals(passwordEntry.getUsername()));
                    query.close();
                }
                passwordEntry = null;
                break;
            }
            return passwordEntry;
        } catch (PasswordManagerStorageException e) {
            throw e;
        } catch (SQLException e2) {
            throw new PasswordManagerStorageException("Unable to read password-manager credential", e2);
        }
    }

    public List<PasswordEntry> getAllPasswords() {
        List<PasswordEntry> arrayList;
        try {
            synchronized (this.mutationLock) {
                arrayList = new ArrayList<>();
                SQLiteDatabase readableDatabase = getReadableDatabase();
                ensureAuthenticationState(readableDatabase, false);
                if (hasPasswords(readableDatabase)) {
                    arrayList = readAllPasswords(readableDatabase, requireVaultDataKey(readableDatabase, false));
                }
            }
            return arrayList;
        } catch (PasswordManagerStorageException e) {
            throw e;
        } catch (SQLException e2) {
            throw new PasswordManagerStorageException("Unable to read password-manager credentials", e2);
        }
    }

    public List<GeneratedPasswordRecovery> getGeneratedPasswordRecoveries() {
        return getGeneratedPasswordRecoveries(System.currentTimeMillis());
    }

    public List<GeneratedPasswordRecovery> getGeneratedPasswordRecoveries(long j) {
        ArrayList arrayList;
        requireValidRecoveryClock(j);
        try {
            synchronized (this.mutationLock) {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                ensureAuthenticationState(writableDatabase, false);
                arrayList = new ArrayList();
                writableDatabase.beginTransaction();
                try {
                    if (requireGeneratedRecoveryCountWithinLimit(writableDatabase) > 0) {
                        SecretKey requireVaultDataKey = requireVaultDataKey(writableDatabase, false);
                        purgeExpiredGeneratedRecoveries(writableDatabase, requireVaultDataKey, j);
                        Cursor query = writableDatabase.query(TABLE_GENERATED_RECOVERIES, null, null, null, null, null, "created DESC, _id DESC");
                        while (query.moveToNext()) {
                            try {
                                arrayList.add(generatedRecoveryFromCursor(query, requireVaultDataKey, j));
                            } finally {
                            }
                        }
                        query.close();
                    }
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            }
            return arrayList;
        } catch (PasswordManagerStorageException e) {
            throw e;
        } catch (SQLException e2) {
            throw new PasswordManagerStorageException("Unable to read generated-password recoveries", e2);
        }
    }

    public boolean hasPasswords() {
        boolean hasPasswords;
        try {
            synchronized (this.mutationLock) {
                hasPasswords = hasPasswords(getReadableDatabase());
            }
            return hasPasswords;
        } catch (SQLException e) {
            throw new PasswordManagerStorageException("Unable to inspect password-manager credentials", e);
        }
    }

    public int importRecordsAtomically(List<PasswordTsvCodec.Record> list) {
        int i2 = 0;
        if (!list.isEmpty()) {
            if (list.size() <= 10000) {
                try {
                    synchronized (this.mutationLock) {
                        i2 = importRecordsAtomicallyInternal(list);
                    }
                } catch (PasswordManagerStorageException e) {
                    throw e;
                } catch (SQLException e2) {
                    throw new PasswordManagerStorageException("Unable to import password-manager credentials", e2);
                }
            } else {
                jk.m6316("Password transfer contains too many records");
            }
        }
        return i2;
    }

    public long insertPassword(PasswordEntry passwordEntry) {
        long insertPassword;
        try {
            synchronized (this.mutationLock) {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                ensureAuthenticationState(writableDatabase, true);
                String requireCanonicalTarget = requireCanonicalTarget(passwordEntry.getDomain());
                SecretKey requireVaultDataKey = requireVaultDataKey(writableDatabase, true);
                if (findDuplicateRowId(writableDatabase, requireVaultDataKey, requireCanonicalTarget, passwordEntry.getUsername(), -1L) > 0) {
                    throw new PasswordDuplicateCredentialException();
                }
                passwordEntry.setDomain(requireCanonicalTarget);
                insertPassword = insertPassword(writableDatabase, passwordEntry, requireVaultDataKey);
            }
            return insertPassword;
        } catch (PasswordManagerStorageException e) {
            throw e;
        } catch (SQLException e2) {
            throw new PasswordManagerStorageException("Unable to insert password-manager credential", e2);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE passwords (_id INTEGER PRIMARY KEY AUTOINCREMENT, binding_id TEXT NOT NULL UNIQUE, domain TEXT NOT NULL, https_only INTEGER NOT NULL DEFAULT 1 CHECK (https_only IN (0, 1)), payload TEXT NOT NULL, created INTEGER NOT NULL, modified INTEGER NOT NULL)");
        sQLiteDatabase.execSQL("CREATE INDEX idx_passwords_domain ON passwords(domain)");
        sQLiteDatabase.execSQL("CREATE TABLE generated_password_recoveries (_id INTEGER PRIMARY KEY AUTOINCREMENT, binding_id TEXT NOT NULL UNIQUE, domain TEXT NOT NULL, https_only INTEGER NOT NULL CHECK (https_only IN (0, 1)), payload TEXT NOT NULL, created INTEGER NOT NULL, expires INTEGER NOT NULL CHECK (expires > created))");
        sQLiteDatabase.execSQL("CREATE INDEX idx_generated_recoveries_expires ON generated_password_recoveries(expires)");
        createMetadataTable(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
    }

    public void prepareAuthenticationStorageForSetup() {
        try {
            synchronized (this.mutationLock) {
                ensureAuthenticationState(getWritableDatabase(), true);
            }
        } catch (PasswordManagerStorageException e) {
            throw e;
        } catch (SQLException e2) {
            throw new PasswordManagerStorageException("Unable to prepare password-manager authentication storage", e2);
        }
    }

    public long promoteGeneratedPasswordRecovery(long j, String str, PasswordEntry passwordEntry) {
        return promoteGeneratedPasswordRecovery(j, str, passwordEntry, System.currentTimeMillis());
    }

    public long promoteGeneratedPasswordRecovery(long j, String str, PasswordEntry passwordEntry, long j2) {
        long id;
        requireRecoveryRowReference(j, str);
        requireValidRecoveryClock(j2);
        String requireCanonicalTarget = requireCanonicalTarget(passwordEntry.getDomain());
        PasswordEntry copyForUpdate = passwordEntry.copyForUpdate();
        try {
            synchronized (this.mutationLock) {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                ensureAuthenticationState(writableDatabase, true);
                writableDatabase.beginTransaction();
                try {
                    if (requireGeneratedRecoveryCountWithinLimit(writableDatabase) == 0) {
                        throw new PasswordCredentialChangedException();
                    }
                    SecretKey requireVaultDataKey = requireVaultDataKey(writableDatabase, false);
                    purgeExpiredGeneratedRecoveries(writableDatabase, requireVaultDataKey, j2);
                    GeneratedPasswordRecovery readGeneratedRecovery = readGeneratedRecovery(writableDatabase, requireVaultDataKey, j, str, j2);
                    if (!requireCanonicalTarget.equals(readGeneratedRecovery.getTarget())) {
                        throw new IllegalArgumentException("Recovery destination target must match the generated-password target");
                    }
                    copyForUpdate.setDomain(requireCanonicalTarget);
                    if (copyForUpdate.hasDecryptedPassword() && !readGeneratedRecovery.getPassword().equals(copyForUpdate.getDecryptedPassword())) {
                        throw new GeneratedPasswordRecoveryMismatchException();
                    }
                    copyForUpdate.setDecryptedPassword(readGeneratedRecovery.getPassword());
                    PasswordCredentialLimits.requireValidCredential(requireCanonicalTarget, copyForUpdate.getUsername(), copyForUpdate.getDecryptedPassword(), copyForUpdate.getNotes());
                    if (copyForUpdate.getId() <= 0) {
                        if (findDuplicateRowId(writableDatabase, requireVaultDataKey, requireCanonicalTarget, copyForUpdate.getUsername(), -1L) > 0) {
                            throw new PasswordDuplicateCredentialException();
                        }
                        id = insertPassword(writableDatabase, copyForUpdate, requireVaultDataKey);
                    } else {
                        if (TextUtils.isEmpty(copyForUpdate.getBindingId())) {
                            throw new IllegalArgumentException("Credential row binding is required");
                        }
                        if (findDuplicateRowId(writableDatabase, requireVaultDataKey, requireCanonicalTarget, copyForUpdate.getUsername(), copyForUpdate.getId()) > 0) {
                            throw new PasswordDuplicateCredentialException();
                        }
                        updatePassword(writableDatabase, copyForUpdate, requireVaultDataKey);
                        id = copyForUpdate.getId();
                    }
                    if (writableDatabase.delete(TABLE_GENERATED_RECOVERIES, "_id = ? AND binding_id = ?", new String[]{String.valueOf(j), str}) != 1) {
                        throw new PasswordCredentialChangedException();
                    }
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                    copyPersistedState(copyForUpdate, passwordEntry);
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
            return id;
        } catch (PasswordManagerStorageException e) {
            throw e;
        } catch (SQLException e2) {
            throw new PasswordManagerStorageException("Unable to promote generated-password recovery", e2);
        }
    }

    public void resetVaultAfterKeyFailure() {
        try {
            synchronized (this.mutationLock) {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                writableDatabase.beginTransaction();
                try {
                    writableDatabase.delete(TABLE_PASSWORDS, null, null);
                    writableDatabase.delete(TABLE_GENERATED_RECOVERIES, null, null);
                    writableDatabase.delete(TABLE_METADATA, null, null);
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                    PasswordCrypto.deleteVaultKeyForReset();
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
        } catch (PasswordManagerStorageException e) {
            throw e;
        } catch (SQLException e2) {
            throw new PasswordManagerStorageException("Unable to reset password-manager credential storage", e2);
        }
    }

    public GeneratedPasswordRecovery stageGeneratedPasswordRecovery(String str, String str2, String str3, boolean z) {
        return stageGeneratedPasswordRecovery(str, str2, str3, z, System.currentTimeMillis());
    }

    public GeneratedPasswordRecovery stageGeneratedPasswordRecovery(String str, String str2, String str3, boolean z, long j) {
        GeneratedPasswordRecovery generatedPasswordRecovery;
        String requireCanonicalTarget = requireCanonicalTarget(str);
        PasswordCredentialLimits.requireValidCredential(requireCanonicalTarget, str2, str3, "");
        if (str3.isEmpty()) {
            jk.m6316("Generated password must not be empty");
            return null;
        }
        long requireRecoveryExpiry = requireRecoveryExpiry(j);
        try {
            synchronized (this.mutationLock) {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                ensureAuthenticationState(writableDatabase, true);
                writableDatabase.beginTransaction();
                try {
                    requireGeneratedRecoveryCountWithinLimit(writableDatabase);
                    SecretKey requireVaultDataKey = requireVaultDataKey(writableDatabase, true);
                    purgeExpiredGeneratedRecoveries(writableDatabase, requireVaultDataKey, j);
                    if (countGeneratedRecoveries(writableDatabase) >= 50) {
                        throw new GeneratedPasswordRecoveryFullException();
                    }
                    String uuid = UUID.randomUUID().toString();
                    String encryptRecoveryPayload = encryptRecoveryPayload(requireVaultDataKey, uuid, requireCanonicalTarget, str2, str3, z, j, requireRecoveryExpiry);
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(COL_BINDING_ID, uuid);
                    contentValues.put(COL_DOMAIN, requireCanonicalTarget);
                    contentValues.put(COL_HTTPS_ONLY, Integer.valueOf(z ? 1 : 0));
                    contentValues.put("payload", encryptRecoveryPayload);
                    contentValues.put(COL_CREATED, Long.valueOf(j));
                    contentValues.put(COL_EXPIRES, Long.valueOf(requireRecoveryExpiry));
                    long insertOrThrow = writableDatabase.insertOrThrow(TABLE_GENERATED_RECOVERIES, null, contentValues);
                    if (insertOrThrow <= 0) {
                        throw new PasswordManagerStorageException("Generated-password recovery insert returned an invalid row id");
                    }
                    writableDatabase.setTransactionSuccessful();
                    generatedPasswordRecovery = new GeneratedPasswordRecovery(insertOrThrow, uuid, requireCanonicalTarget, str2, str3, z, j, requireRecoveryExpiry);
                } finally {
                    writableDatabase.endTransaction();
                }
            }
            return generatedPasswordRecovery;
        } catch (PasswordManagerStorageException e) {
            throw e;
        } catch (SQLException e2) {
            throw new PasswordManagerStorageException("Unable to stage generated-password recovery", e2);
        }
    }

    public int updatePassword(PasswordEntry passwordEntry) {
        String str;
        int updatePassword;
        if (passwordEntry.getId() <= 0) {
            str = "Credential row id must be positive";
        } else {
            if (!TextUtils.isEmpty(passwordEntry.getBindingId())) {
                try {
                    synchronized (this.mutationLock) {
                        SQLiteDatabase writableDatabase = getWritableDatabase();
                        ensureAuthenticationState(writableDatabase, true);
                        String requireCanonicalTarget = requireCanonicalTarget(passwordEntry.getDomain());
                        SecretKey requireVaultDataKey = requireVaultDataKey(writableDatabase, true);
                        if (findDuplicateRowId(writableDatabase, requireVaultDataKey, requireCanonicalTarget, passwordEntry.getUsername(), passwordEntry.getId()) > 0) {
                            throw new PasswordDuplicateCredentialException();
                        }
                        passwordEntry.setDomain(requireCanonicalTarget);
                        updatePassword = updatePassword(writableDatabase, passwordEntry, requireVaultDataKey);
                    }
                    return updatePassword;
                } catch (PasswordManagerStorageException e) {
                    throw e;
                } catch (SQLException e2) {
                    throw new PasswordManagerStorageException("Unable to update password-manager credential", e2);
                }
            }
            str = "Credential row binding is required";
        }
        jk.m6316(str);
        return 0;
    }
}
