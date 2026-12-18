package acr.browser.lightning.database.passwords;

import acr.browser.lightning.database.passwords.PasswordTsvCodec;
import i.vk0;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class PasswordCsvCodec {
    private static final int MAX_FIELD_CHARACTERS = 10001;
    private static final int MAX_HEADER_COLUMNS = 64;
    private static final byte[] TSV_MARKER = "1dm-password-manager-tsv-".getBytes(StandardCharsets.US_ASCII);
    private static final int UTF8_BOM_LENGTH = 3;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class CsvReader {
        private final char[] buffer = new char[8192];
        private boolean[] kept;
        private int limit;
        private int position;
        private final Reader reader;
        private boolean skipLineFeed;
        private boolean started;

        public CsvReader(Reader reader) {
            this.reader = reader;
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0013, code lost:
        
            if (r0 < r1.length) goto L9;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void addField(List<String> list, StringBuilder sb) {
            int size = list.size();
            boolean[] zArr = this.kept;
            if (zArr == null) {
                if (size >= 64) {
                    vk0.m9708("Password CSV header has too many columns");
                    return;
                }
            }
            list.add(sb.length() == 0 ? "" : sb.toString());
            sb.setLength(0);
        }

        private void append(StringBuilder sb, int i2, char c) {
            if (!isKept(i2) || sb.length() >= PasswordCsvCodec.MAX_FIELD_CHARACTERS) {
                return;
            }
            sb.append(c);
        }

        private boolean isKept(int i2) {
            boolean[] zArr = this.kept;
            return zArr == null || (i2 < zArr.length && zArr[i2]);
        }

        private int read() {
            int i2 = this.position;
            if (i2 == this.limit) {
                Reader reader = this.reader;
                char[] cArr = this.buffer;
                int read = reader.read(cArr, 0, cArr.length);
                this.limit = read;
                this.position = 0;
                if (read <= 0) {
                    this.limit = 0;
                    return -1;
                }
                if (this.started) {
                    i2 = 0;
                } else {
                    int i3 = 1;
                    this.started = true;
                    if (this.buffer[0] == 65279) {
                        this.position = 1;
                    } else {
                        i3 = 0;
                    }
                    if (i3 == read) {
                        return read();
                    }
                    i2 = i3;
                }
            }
            char[] cArr2 = this.buffer;
            this.position = i2 + 1;
            return cArr2[i2];
        }

        public void keepOnly(boolean[] zArr) {
            this.kept = zArr;
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
        
            if (r7 != '\r') goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0066, code lost:
        
            r2 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0067, code lost:
        
            r11.skipLineFeed = r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x006f, code lost:
        
            addField(r0, r1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:?, code lost:
        
            return r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x006d, code lost:
        
            if (r4 != false) goto L36;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public List<String> nextRow() {
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            boolean z5 = false;
            while (true) {
                int read = read();
                if (read == -1) {
                    if (z2) {
                        vk0.m9708("Unclosed quoted field in password CSV");
                    }
                    return null;
                }
                char c = (char) read;
                if (this.skipLineFeed) {
                    this.skipLineFeed = false;
                    if (c == '\n') {
                        continue;
                    }
                }
                if (!z2) {
                    if (z4) {
                        if (c == '\"') {
                            append(sb, arrayList.size(), '\"');
                            z4 = false;
                            z2 = true;
                            z3 = true;
                        } else {
                            z4 = false;
                        }
                    }
                    if (c == ',') {
                        addField(arrayList, sb);
                        z5 = false;
                    } else {
                        if (c == '\n' || c == '\r') {
                            break;
                        }
                        if (c != '\"' || z5) {
                            append(sb, arrayList.size(), c);
                            z5 = true;
                        } else {
                            z2 = true;
                            z5 = true;
                        }
                    }
                    z3 = true;
                } else if (c == '\"') {
                    z2 = false;
                    z3 = true;
                    z4 = true;
                } else {
                    append(sb, arrayList.size(), c);
                    z3 = true;
                }
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class Result {
        public final List<PasswordTsvCodec.Record> records;
        public final int skipped;

        public Result(List<PasswordTsvCodec.Record> list, int i2) {
            Objects.requireNonNull(list);
            this.records = Collections.unmodifiableList(list);
            this.skipped = i2;
        }
    }

    private PasswordCsvCodec() {
    }

    private static String field(List<String> list, int i2) {
        return i2 < list.size() ? list.get(i2) : "";
    }

    private static boolean isBlank(List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (!it.next().trim().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    private static boolean isValidCredential(String str, String str2, String str3, String str4) {
        try {
            PasswordCredentialLimits.requireValidCredential(str, str2, str3, str4);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x0199, code lost:
    
        i.vk0.m9708(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x019d, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Result read(InputStream inputStream) {
        String str;
        String[] split;
        CsvReader csvReader;
        int i2;
        CsvReader csvReader2;
        String[] strArr;
        String str2;
        HashSet hashSet;
        String str3;
        PasswordTsvCodec.BoundedInputStream boundedInputStream = new PasswordTsvCodec.BoundedInputStream(inputStream, PasswordCredentialLimits.MAX_TRANSFER_BYTES);
        CharsetDecoder newDecoder = StandardCharsets.UTF_8.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        CsvReader csvReader3 = new CsvReader(new InputStreamReader(boundedInputStream, newDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction)));
        while (true) {
            List<String> nextRow = csvReader3.nextRow();
            if (nextRow == null) {
                str = "Password CSV is empty";
                break;
            }
            if (!isBlank(nextRow)) {
                int i3 = 0;
                int i4 = -1;
                int i5 = -1;
                int i6 = -1;
                int i7 = -1;
                String str4 = null;
                for (int i8 = 0; i8 < nextRow.size(); i8++) {
                    String lowerCase = nextRow.get(i8).trim().toLowerCase(Locale.ROOT);
                    if (i4 < 0 && (lowerCase.equals("url") || lowerCase.equals("urls") || lowerCase.equals("login_uri"))) {
                        if (lowerCase.equals("login_uri")) {
                            str3 = ",";
                        } else if (lowerCase.equals("urls")) {
                            str3 = "[\r\n]+";
                        } else {
                            str4 = null;
                            i4 = i8;
                        }
                        str4 = str3;
                        i4 = i8;
                    } else if (i5 < 0 && (lowerCase.equals("username") || lowerCase.equals("login_username"))) {
                        i5 = i8;
                    } else if (i6 < 0 && (lowerCase.equals("password") || lowerCase.equals("login_password"))) {
                        i6 = i8;
                    } else if (i7 < 0 && (lowerCase.equals("note") || lowerCase.equals("notes"))) {
                        i7 = i8;
                    }
                }
                if (i4 < 0 || i5 < 0 || i6 < 0) {
                    str = "Unsupported password CSV header";
                } else {
                    int i9 = 1;
                    boolean[] zArr = new boolean[Math.max(Math.max(i4, i5), Math.max(i6, i7)) + 1];
                    zArr[i4] = true;
                    zArr[i5] = true;
                    zArr[i6] = true;
                    if (i7 >= 0) {
                        zArr[i7] = true;
                    }
                    csvReader3.keepOnly(zArr);
                    ArrayList arrayList = new ArrayList();
                    int i10 = 0;
                    loop2: while (true) {
                        List<String> nextRow2 = csvReader3.nextRow();
                        if (nextRow2 == null) {
                            return new Result(arrayList, i10);
                        }
                        if (isBlank(nextRow2)) {
                            csvReader = csvReader3;
                            i2 = i9;
                        } else {
                            String field = field(nextRow2, i5);
                            String field2 = field(nextRow2, i6);
                            String field3 = i7 < 0 ? "" : field(nextRow2, i7);
                            HashSet hashSet2 = new HashSet();
                            String field4 = field(nextRow2, i4);
                            if (str4 == null) {
                                split = new String[i9];
                                split[i3] = field4;
                            } else {
                                split = field4.split(str4);
                            }
                            int length = split.length;
                            while (i3 < length) {
                                int i11 = i9;
                                String normalizeUserInput = PasswordCredentialTarget.normalizeUserInput(split[i3].trim());
                                if (normalizeUserInput != null && isValidCredential(normalizeUserInput, field, field2, field3) && hashSet2.add(normalizeUserInput)) {
                                    csvReader2 = csvReader3;
                                    strArr = split;
                                    if (arrayList.size() >= 10000) {
                                        str = "Password transfer contains too many records";
                                        break loop2;
                                    }
                                    str2 = field3;
                                    hashSet = hashSet2;
                                    arrayList.add(new PasswordTsvCodec.Record(normalizeUserInput, field, field2, str2, !r18.regionMatches(true, 0, "http://", 0, 7)));
                                } else {
                                    csvReader2 = csvReader3;
                                    strArr = split;
                                    str2 = field3;
                                    hashSet = hashSet2;
                                }
                                i3++;
                                hashSet2 = hashSet;
                                field3 = str2;
                                i9 = i11;
                                csvReader3 = csvReader2;
                                split = strArr;
                            }
                            csvReader = csvReader3;
                            i2 = i9;
                            if (hashSet2.isEmpty()) {
                                i10++;
                            }
                        }
                        i9 = i2;
                        csvReader3 = csvReader;
                        i3 = 0;
                    }
                }
            }
        }
    }

    public static Result readPlaintext(InputStream inputStream) {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        return startsWithTsvMarker(bufferedInputStream) ? new Result(PasswordTsvCodec.read(bufferedInputStream), 0) : read(bufferedInputStream);
    }

    private static boolean startsWithTsvMarker(BufferedInputStream bufferedInputStream) {
        int length = TSV_MARKER.length + 3;
        byte[] bArr = new byte[length];
        bufferedInputStream.mark(length);
        int i2 = 0;
        while (i2 < length) {
            int read = bufferedInputStream.read(bArr, i2, length - i2);
            if (read == -1) {
                break;
            }
            i2 += read;
        }
        bufferedInputStream.reset();
        int i3 = (i2 >= 3 && (bArr[0] & 255) == 239 && (bArr[1] & 255) == 187 && (bArr[2] & 255) == 191) ? 3 : 0;
        if (i2 - i3 < TSV_MARKER.length) {
            return false;
        }
        int i4 = 0;
        while (true) {
            byte[] bArr2 = TSV_MARKER;
            if (i4 >= bArr2.length) {
                return true;
            }
            if (bArr[i3 + i4] != bArr2[i4]) {
                return false;
            }
            i4++;
        }
    }
}
