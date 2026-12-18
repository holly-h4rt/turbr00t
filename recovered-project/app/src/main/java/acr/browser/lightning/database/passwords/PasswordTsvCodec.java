package acr.browser.lightning.database.passwords;

import i.f30;
import i.jw0;
import i.vk0;
import java.io.FilterInputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PushbackReader;
import java.io.Writer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class PasswordTsvCodec {
    private static final int COLUMN_COUNT = 5;
    public static final String HEADER = "1dm-password-manager-tsv-v2:target\tusername\tpassword\tnotes\thttps_only";

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class BoundedInputStream extends FilterInputStream {
        private long bytesRead;
        private final long maximumBytes;

        public BoundedInputStream(InputStream inputStream, long j) {
            super(inputStream);
            this.maximumBytes = j;
        }

        private void recordBytes(int i2) {
            long j = this.bytesRead + i2;
            this.bytesRead = j;
            if (j > this.maximumBytes) {
                vk0.m9708("Password transfer exceeds the byte limit");
            }
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() {
            int read = super.read();
            if (read != -1) {
                recordBytes(1);
            }
            return read;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i2, int i3) {
            int read = super.read(bArr, i2, i3);
            if (read > 0) {
                recordBytes(read);
            }
            return read;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class BoundedOutputStream extends FilterOutputStream {
        private long bytesWritten;
        private final long maximumBytes;

        public BoundedOutputStream(OutputStream outputStream, long j) {
            super(outputStream);
            this.maximumBytes = j;
        }

        private void requireCapacity(int i2) {
            if (i2 > this.maximumBytes - this.bytesWritten) {
                vk0.m9708("Password transfer exceeds the byte limit");
            }
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(int i2) {
            requireCapacity(1);
            ((FilterOutputStream) this).out.write(i2);
            this.bytesWritten++;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i2, int i3) {
            if ((i2 | i3) < 0 || i3 > bArr.length - i2) {
                throw new IndexOutOfBoundsException();
            }
            requireCapacity(i3);
            ((FilterOutputStream) this).out.write(bArr, i2, i3);
            this.bytesWritten += i3;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class ParsedRows {
        final boolean quotedHeader;
        final List<List<String>> rows;

        public ParsedRows(List<List<String>> list, boolean z) {
            this.rows = list;
            this.quotedHeader = z;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class Record {
        public final boolean httpsOnly;
        public final String notes;
        public final String password;
        public final String target;
        public final String username;

        public Record(String str, String str2, String str3, String str4) {
            this(str, str2, str3, str4, true);
        }

        public Record(String str, String str2, String str3, String str4, boolean z) {
            Objects.requireNonNull(str);
            this.target = str;
            Objects.requireNonNull(str2);
            this.username = str2;
            Objects.requireNonNull(str3);
            this.password = str3;
            Objects.requireNonNull(str4);
            this.notes = str4;
            this.httpsOnly = z;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Record) {
                Record record = (Record) obj;
                if (this.target.equals(record.target) && this.username.equals(record.username) && this.password.equals(record.password) && this.notes.equals(record.notes) && this.httpsOnly == record.httpsOnly) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(this.target, this.username, this.password, this.notes, Boolean.valueOf(this.httpsOnly));
        }
    }

    private PasswordTsvCodec() {
    }

    private static void addField(List<String> list, StringBuilder sb, int i2) {
        maximumFieldLength(list.size());
        list.add(sb.toString());
    }

    private static void addRow(List<List<String>> list, List<String> list2) {
        if (list.size() < 10001) {
            list.add(list2);
        } else {
            vk0.m9708("Password transfer contains too many records");
        }
    }

    private static void appendCharacter(StringBuilder sb, char c, int i2, int i3) {
        if (sb.length() < maximumFieldLength(i2)) {
            sb.append(c);
        } else {
            vk0.m9708(f30.m5276(i3, "TSV field exceeds its limit at row "));
        }
    }

    private static boolean decodeHttpsOnly(String str, int i2) {
        String decodeInterchangeField = decodeInterchangeField(str, i2);
        if ("true".equals(decodeInterchangeField)) {
            return true;
        }
        if (!"false".equals(decodeInterchangeField)) {
            vk0.m9708(f30.m5276(i2, "Invalid HTTPS-only value at TSV row "));
        }
        return false;
    }

    private static String decodeInterchangeField(String str, int i2) {
        if (str.length() != 0 && str.charAt(0) == '\'') {
            return str.substring(1);
        }
        vk0.m9708(f30.m5276(i2, "Unencoded password TSV field at row "));
        return null;
    }

    private static String encodeInterchangeField(String str) {
        return f30.m5292("'", str);
    }

    private static boolean isHeader(List<String> list) {
        return list.size() == 5 && "1dm-password-manager-tsv-v2:target".equals(list.get(0)) && "username".equals(list.get(1)) && "password".equals(list.get(2)) && "notes".equals(list.get(3)) && "https_only".equals(list.get(4));
    }

    private static int maximumFieldLength(int i2) {
        if (i2 == 0) {
            return 513;
        }
        if (i2 == 1 || i2 == 2) {
            return 501;
        }
        if (i2 == 3) {
            return 10001;
        }
        if (i2 == 4) {
            return 10;
        }
        vk0.m9708("Password TSV has too many columns");
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x0152, code lost:
    
        if (r3.length() > 0) goto L69;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static ParsedRows parseRows(PushbackReader pushbackReader) {
        int size;
        String str;
        boolean z;
        int i2;
        int i3;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(5);
        StringBuilder sb = new StringBuilder();
        int i4 = 1;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        boolean z2 = true;
        while (true) {
            int read = pushbackReader.read();
            if (read != -1) {
                char c = (char) read;
                if (z2) {
                    if (c == 65279) {
                        z2 = false;
                        i2 = i4;
                        i4 = i2;
                        i8 = i8;
                    } else {
                        z2 = false;
                    }
                }
                if (i5 != 0) {
                    if (c == '\"') {
                        int read2 = pushbackReader.read();
                        if (read2 == 34) {
                            appendCharacter(sb, '\"', arrayList2.size(), arrayList.size() + i4);
                        } else {
                            if (read2 != -1) {
                                pushbackReader.unread(read2);
                            }
                            i5 = 0;
                            i7 = i4;
                        }
                    } else {
                        appendCharacter(sb, c, arrayList2.size(), arrayList.size() + i4);
                    }
                    i6 = i4;
                    i2 = i6;
                } else {
                    i2 = i4;
                    if (i7 == 0) {
                        if (c != '\"') {
                            if (c == '\t') {
                                addField(arrayList2, sb, arrayList.size() + 1);
                                sb.setLength(0);
                            } else {
                                if (c == '\n') {
                                    addField(arrayList2, sb, arrayList.size() + 1);
                                    int i10 = i8;
                                    if (arrayList.isEmpty()) {
                                        i10 = i9;
                                    }
                                    addRow(arrayList, arrayList2);
                                    arrayList2 = new ArrayList(5);
                                    i3 = i10;
                                } else if (c == '\r') {
                                    requireLf(pushbackReader);
                                    addField(arrayList2, sb, arrayList.size() + 1);
                                    int i11 = i8;
                                    if (arrayList.isEmpty()) {
                                        i11 = i9;
                                    }
                                    addRow(arrayList, arrayList2);
                                    arrayList2 = new ArrayList(5);
                                    i3 = i11;
                                } else {
                                    appendCharacter(sb, c, arrayList2.size(), arrayList.size() + 1);
                                }
                                sb.setLength(0);
                                i6 = 0;
                                i8 = i3;
                            }
                            i6 = i2;
                        } else {
                            if (sb.length() != 0) {
                                size = arrayList.size() + 1;
                                str = "Quote inside an unquoted field at TSV row ";
                                break;
                            }
                            i5 = i2;
                            i6 = i5;
                            i8 = i8;
                        }
                        i9 = i6;
                    } else if (c == '\t') {
                        addField(arrayList2, sb, arrayList.size() + 1);
                        sb.setLength(0);
                        i7 = 0;
                    } else {
                        if (c != '\n') {
                            if (c != '\r') {
                                size = arrayList.size() + 1;
                                str = "Unexpected character after closing quote at TSV row ";
                                break;
                            }
                            requireLf(pushbackReader);
                            addField(arrayList2, sb, arrayList.size() + 1);
                            int i12 = i8;
                            if (arrayList.isEmpty()) {
                                i12 = i9;
                            }
                            addRow(arrayList, arrayList2);
                            arrayList2 = new ArrayList(5);
                            i8 = i12;
                        } else {
                            addField(arrayList2, sb, arrayList.size() + 1);
                            int i13 = i8;
                            if (arrayList.isEmpty()) {
                                i13 = i9;
                            }
                            addRow(arrayList, arrayList2);
                            arrayList2 = new ArrayList(5);
                            i8 = i13;
                        }
                        sb.setLength(0);
                        i6 = 0;
                        i7 = 0;
                        i9 = 0;
                    }
                }
                i4 = i2;
                i8 = i8;
            } else {
                if (i5 == 0) {
                    if (i6 == 0 && i7 == 0 && arrayList2.isEmpty()) {
                        z = i8;
                    }
                    addField(arrayList2, sb, arrayList.size() + 1);
                    int i14 = i8;
                    if (arrayList.isEmpty()) {
                        i14 = i9;
                    }
                    addRow(arrayList, arrayList2);
                    z = i14;
                    return new ParsedRows(arrayList, z);
                }
                size = arrayList.size() + 1;
                str = "Unclosed quoted field at TSV row ";
            }
        }
        jw0.m6368(size, str);
        return null;
    }

    public static List<Record> read(InputStream inputStream) {
        BoundedInputStream boundedInputStream = new BoundedInputStream(inputStream, PasswordCredentialLimits.MAX_TRANSFER_BYTES);
        CharsetDecoder newDecoder = StandardCharsets.UTF_8.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        ParsedRows parseRows = parseRows(new PushbackReader(new InputStreamReader(boundedInputStream, newDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction)), 1));
        List<List<String>> list = parseRows.rows;
        if (list.isEmpty() || parseRows.quotedHeader || !isHeader(list.get(0))) {
            vk0.m9708("Unsupported password TSV header");
            return null;
        }
        if (list.size() == 1) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(list.size() - 1);
        int i2 = 1;
        while (i2 < list.size()) {
            List<String> list2 = list.get(i2);
            if (list2.size() != 5) {
                jw0.m6368(i2 + 1, "Wrong column count at TSV row ");
                return null;
            }
            i2++;
            arrayList.add(validateAndNormalize(new Record(decodeInterchangeField(list2.get(0), i2), decodeInterchangeField(list2.get(1), i2), decodeInterchangeField(list2.get(2), i2), decodeInterchangeField(list2.get(3), i2), decodeHttpsOnly(list2.get(4), i2)), i2));
        }
        return arrayList;
    }

    private static void requireLf(PushbackReader pushbackReader) {
        if (pushbackReader.read() != 10) {
            vk0.m9708("Bare CR outside a quoted TSV field");
        }
    }

    private static Record validateAndNormalize(Record record, int i2) {
        String str;
        boolean isValidStoredTarget = PasswordCredentialTarget.isValidStoredTarget(record.target);
        String str2 = record.target;
        if (!isValidStoredTarget) {
            str2 = PasswordCredentialTarget.normalizeUserInput(str2);
        }
        if (str2 == null) {
            str = "Invalid credential target at TSV row ";
        } else {
            if (record.username.length() != 0 || record.password.length() != 0) {
                try {
                    PasswordCredentialLimits.requireValidCredential(str2, record.username, record.password, record.notes);
                    return new Record(str2, record.username, record.password, record.notes, record.httpsOnly);
                } catch (IllegalArgumentException e) {
                    throw new IOException(f30.m5276(i2, "Invalid credential field at TSV row "), e);
                }
            }
            str = "Username and password are both empty at TSV row ";
        }
        vk0.m9708(f30.m5276(i2, str));
        return null;
    }

    public static void write(OutputStream outputStream, List<Record> list) {
        if (list.size() > 10000) {
            vk0.m9708("Password transfer contains too many records");
            return;
        }
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new BoundedOutputStream(outputStream, PasswordCredentialLimits.MAX_TRANSFER_BYTES), StandardCharsets.UTF_8);
        outputStreamWriter.write(HEADER);
        outputStreamWriter.write(10);
        Iterator<Record> it = list.iterator();
        int i2 = 2;
        while (it.hasNext()) {
            Record validateAndNormalize = validateAndNormalize(it.next(), i2);
            writeField(outputStreamWriter, encodeInterchangeField(validateAndNormalize.target));
            outputStreamWriter.write(9);
            writeField(outputStreamWriter, encodeInterchangeField(validateAndNormalize.username));
            outputStreamWriter.write(9);
            writeField(outputStreamWriter, encodeInterchangeField(validateAndNormalize.password));
            outputStreamWriter.write(9);
            writeField(outputStreamWriter, encodeInterchangeField(validateAndNormalize.notes));
            outputStreamWriter.write(9);
            writeField(outputStreamWriter, encodeInterchangeField(validateAndNormalize.httpsOnly ? "true" : "false"));
            outputStreamWriter.write(10);
            i2++;
        }
        outputStreamWriter.flush();
    }

    private static void writeField(Writer writer, String str) {
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt == '\t' || charAt == '\"' || charAt == '\r' || charAt == '\n') {
                writer.write(34);
                for (int i3 = 0; i3 < str.length(); i3++) {
                    char charAt2 = str.charAt(i3);
                    if (charAt2 == '\"') {
                        writer.write(34);
                    }
                    writer.write(charAt2);
                }
                writer.write(34);
                return;
            }
        }
        writer.write(str);
    }
}
