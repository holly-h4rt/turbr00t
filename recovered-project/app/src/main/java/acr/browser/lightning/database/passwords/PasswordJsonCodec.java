package acr.browser.lightning.database.passwords;

import acr.browser.lightning.database.passwords.PasswordTsvCodec;
import i.f30;
import i.vk0;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class PasswordJsonCodec {
    private static final int BUFFER_SIZE = 8192;
    private static final String FIELD_HTTPS_ONLY = "httpsOnly";
    private static final String FIELD_NOTES = "notes";
    private static final String FIELD_PASSWORD = "password";
    private static final String FIELD_TARGET = "target";
    private static final String FIELD_USERNAME = "username";
    public static final String FORMAT = "1dm-password-manager-json-v2";
    private static final String ROOT_CREDENTIALS = "credentials";
    private static final String ROOT_FORMAT = "format";

    private PasswordJsonCodec() {
    }

    public static List<PasswordTsvCodec.Record> decode(String str) {
        requireByteLimit(str);
        try {
            JSONTokener jSONTokener = new JSONTokener(str);
            Object nextValue = jSONTokener.nextValue();
            if (!(nextValue instanceof JSONObject) || jSONTokener.nextClean() != 0) {
                throw new JSONException("Transfer must contain one JSON object");
            }
            JSONObject jSONObject = (JSONObject) nextValue;
            requireExactFields(jSONObject, ROOT_FORMAT, ROOT_CREDENTIALS);
            if (!FORMAT.equals(requireString(jSONObject, ROOT_FORMAT))) {
                throw new JSONException("Unsupported password JSON format");
            }
            Object obj = jSONObject.get(ROOT_CREDENTIALS);
            if (!(obj instanceof JSONArray)) {
                throw new JSONException("Password JSON credentials must be an array");
            }
            JSONArray jSONArray = (JSONArray) obj;
            if (jSONArray.length() > 10000) {
                throw new IOException("Password transfer contains too many records");
            }
            if (jSONArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList(jSONArray.length());
            int i2 = 0;
            while (i2 < jSONArray.length()) {
                Object obj2 = jSONArray.get(i2);
                if (!(obj2 instanceof JSONObject)) {
                    throw new JSONException("Password JSON credential must be an object");
                }
                JSONObject jSONObject2 = (JSONObject) obj2;
                requireExactFields(jSONObject2, FIELD_TARGET, FIELD_USERNAME, FIELD_PASSWORD, FIELD_NOTES, FIELD_HTTPS_ONLY);
                i2++;
                arrayList.add(validateStoredRecord(new PasswordTsvCodec.Record(requireString(jSONObject2, FIELD_TARGET), requireString(jSONObject2, FIELD_USERNAME), requireString(jSONObject2, FIELD_PASSWORD), requireString(jSONObject2, FIELD_NOTES), requireBoolean(jSONObject2, FIELD_HTTPS_ONLY)), i2));
            }
            return arrayList;
        } catch (JSONException e) {
            throw new IOException("Invalid password JSON", e);
        }
    }

    public static String encode(List<PasswordTsvCodec.Record> list) {
        if (list.size() > 10000) {
            vk0.m9708("Password transfer contains too many records");
            return null;
        }
        StringBuilder sb = new StringBuilder(Math.max(128, list.size() << 7));
        sb.append('{');
        sb.append(JSONObject.quote(ROOT_FORMAT));
        sb.append(':');
        sb.append(JSONObject.quote(FORMAT));
        sb.append(',');
        sb.append(JSONObject.quote(ROOT_CREDENTIALS));
        sb.append(":[");
        int i2 = 0;
        while (i2 < list.size()) {
            if (i2 > 0) {
                sb.append(',');
            }
            PasswordTsvCodec.Record record = list.get(i2);
            i2++;
            PasswordTsvCodec.Record validateStoredRecord = validateStoredRecord(record, i2);
            sb.append('{');
            sb.append(JSONObject.quote(FIELD_TARGET));
            sb.append(':');
            sb.append(JSONObject.quote(validateStoredRecord.target));
            sb.append(',');
            sb.append(JSONObject.quote(FIELD_USERNAME));
            sb.append(':');
            sb.append(JSONObject.quote(validateStoredRecord.username));
            sb.append(',');
            sb.append(JSONObject.quote(FIELD_PASSWORD));
            sb.append(':');
            sb.append(JSONObject.quote(validateStoredRecord.password));
            sb.append(',');
            sb.append(JSONObject.quote(FIELD_NOTES));
            sb.append(':');
            sb.append(JSONObject.quote(validateStoredRecord.notes));
            sb.append(',');
            sb.append(JSONObject.quote(FIELD_HTTPS_ONLY));
            sb.append(':');
            sb.append(validateStoredRecord.httpsOnly);
            sb.append('}');
        }
        sb.append("]}");
        String sb2 = sb.toString();
        byte[] bytes = sb2.getBytes(StandardCharsets.UTF_8);
        try {
            if (bytes.length <= PasswordCredentialLimits.MAX_TRANSFER_BYTES) {
                return sb2;
            }
            throw new IOException("Password transfer exceeds the byte limit");
        } finally {
            Arrays.fill(bytes, (byte) 0);
        }
    }

    public static List<PasswordTsvCodec.Record> read(InputStream inputStream) {
        byte[] readBounded = readBounded(inputStream);
        try {
            try {
                CharsetDecoder newDecoder = StandardCharsets.UTF_8.newDecoder();
                CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
                return decode(newDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).decode(ByteBuffer.wrap(readBounded)).toString());
            } catch (CharacterCodingException e) {
                throw new IOException("Password JSON is not valid UTF-8", e);
            }
        } finally {
            Arrays.fill(readBounded, (byte) 0);
        }
    }

    private static byte[] readBounded(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        long j = 0;
        while (true) {
            try {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    return byteArrayOutputStream.toByteArray();
                }
                if (read != 0) {
                    j += read;
                    if (j > PasswordCredentialLimits.MAX_TRANSFER_BYTES) {
                        throw new IOException("Password transfer exceeds the byte limit");
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
            } finally {
                Arrays.fill(bArr, (byte) 0);
            }
        }
    }

    private static boolean requireBoolean(JSONObject jSONObject, String str) {
        Object obj = jSONObject.get(str);
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        throw new JSONException(f30.m5292("Password JSON field is not a boolean: ", str));
    }

    private static void requireByteLimit(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        try {
            if (bytes.length <= PasswordCredentialLimits.MAX_TRANSFER_BYTES) {
            } else {
                throw new IOException("Password transfer exceeds the byte limit");
            }
        } finally {
            Arrays.fill(bytes, (byte) 0);
        }
    }

    private static void requireExactFields(JSONObject jSONObject, String... strArr) {
        if (jSONObject.length() != strArr.length) {
            throw new JSONException("Password JSON contains unexpected fields");
        }
        for (String str : strArr) {
            if (!jSONObject.has(str)) {
                throw new JSONException(f30.m5292("Password JSON is missing field: ", str));
            }
        }
    }

    private static String requireString(JSONObject jSONObject, String str) {
        Object obj = jSONObject.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        throw new JSONException(f30.m5292("Password JSON field is not a string: ", str));
    }

    private static PasswordTsvCodec.Record validateStoredRecord(PasswordTsvCodec.Record record, int i2) {
        String normalizeStoredTarget = PasswordCredentialTarget.normalizeStoredTarget(record.target);
        if (normalizeStoredTarget == null) {
            vk0.m9708(f30.m5276(i2, "Invalid credential target at JSON record "));
            return null;
        }
        try {
            PasswordCredentialLimits.requireValidCredential(normalizeStoredTarget, record.username, record.password, record.notes);
            return new PasswordTsvCodec.Record(normalizeStoredTarget, record.username, record.password, record.notes, record.httpsOnly);
        } catch (IllegalArgumentException e) {
            throw new IOException(f30.m5276(i2, "Invalid credential field at JSON record "), e);
        }
    }

    public static void write(OutputStream outputStream, List<PasswordTsvCodec.Record> list) {
        byte[] bytes = encode(list).getBytes(StandardCharsets.UTF_8);
        try {
            outputStream.write(bytes);
            outputStream.flush();
        } finally {
            Arrays.fill(bytes, (byte) 0);
        }
    }
}
