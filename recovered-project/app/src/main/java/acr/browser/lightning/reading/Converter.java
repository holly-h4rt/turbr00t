package acr.browser.lightning.reading;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class Converter {
    private static final String ISO = "ISO-8859-1";
    private static final int K2 = 2048;
    private static final String UTF8 = "UTF-8";
    private String encoding;
    private int maxBytes = 500000;
    private String url;

    public Converter() {
    }

    public Converter(String str) {
        this.url = str;
    }

    private static String detectCharset(String str, ByteArrayOutputStream byteArrayOutputStream, BufferedInputStream bufferedInputStream, String str2) {
        int min;
        byte[] bArr = new byte[2048];
        int i2 = 0;
        while (i2 < 2048) {
            int read = bufferedInputStream.read(bArr);
            if (read < 0) {
                break;
            }
            i2 += read;
            byteArrayOutputStream.write(bArr, 0, read);
        }
        String byteArrayOutputStream2 = byteArrayOutputStream.toString(str2);
        int indexOf = byteArrayOutputStream2.indexOf(str);
        int length = str.length();
        if (indexOf > 0) {
            int i3 = indexOf + length;
            char charAt = byteArrayOutputStream2.charAt(i3);
            if (charAt == '\'') {
                indexOf++;
                min = byteArrayOutputStream2.indexOf(39, indexOf + length);
            } else if (charAt == '\"') {
                indexOf++;
                min = byteArrayOutputStream2.indexOf(34, indexOf + length);
            } else {
                int indexOf2 = byteArrayOutputStream2.indexOf(34, i3);
                if (indexOf2 < 0) {
                    indexOf2 = Integer.MAX_VALUE;
                }
                int indexOf3 = byteArrayOutputStream2.indexOf(32, i3);
                int min2 = Math.min(indexOf2, indexOf3 >= 0 ? indexOf3 : Integer.MAX_VALUE);
                int indexOf4 = byteArrayOutputStream2.indexOf(39, i3);
                min = indexOf4 > 0 ? Math.min(min2, indexOf4) : min2;
            }
            int i4 = indexOf + length;
            if (min > i4 && min < i4 + 40) {
                String encodingCleanup = SHelper.encodingCleanup(byteArrayOutputStream2.substring(i4, min));
                try {
                    bufferedInputStream.reset();
                    byteArrayOutputStream.reset();
                    return encodingCleanup;
                } catch (IOException e) {
                    e.toString();
                }
            }
        }
        return null;
    }

    public static String extractEncoding(String str) {
        String str2 = "";
        for (String str3 : str != null ? str.split(";") : new String[0]) {
            String lowerCase = str3.trim().toLowerCase(Locale.ROOT);
            if (lowerCase.startsWith("charset=")) {
                str2 = lowerCase.substring(8);
            }
        }
        return str2.isEmpty() ? ISO : str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v4 */
    private String streamToString(InputStream inputStream, int i2, String str) {
        BufferedInputStream bufferedInputStream;
        String str2;
        this.encoding = str;
        if (str == null || str.isEmpty()) {
            this.encoding = UTF8;
        }
        ?? r7 = 0;
        BufferedInputStream bufferedInputStream2 = null;
        try {
            try {
                bufferedInputStream = new BufferedInputStream(inputStream, 2048);
            } catch (Throwable th) {
                th = th;
                bufferedInputStream = r7;
            }
        } catch (IOException e) {
            e = e;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                bufferedInputStream.mark(4096);
                String detectCharset = detectCharset("charset=", byteArrayOutputStream, bufferedInputStream, this.encoding);
                if (detectCharset != null || (detectCharset = detectCharset("encoding=", byteArrayOutputStream, bufferedInputStream, this.encoding)) != null) {
                    this.encoding = detectCharset;
                }
                if (!Charset.isSupported(this.encoding)) {
                    throw new UnsupportedEncodingException(this.encoding);
                }
            } catch (UnsupportedEncodingException e2) {
                e2.getMessage();
                this.encoding = UTF8;
            }
            byte[] bArr = new byte[2048];
            int i3 = byteArrayOutputStream.size();
            while (i3 < i2) {
                int read = bufferedInputStream.read(bArr);
                if (read < 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, read);
                i3 += read;
            }
            str2 = byteArrayOutputStream.toString(this.encoding);
            try {
                bufferedInputStream.close();
                r7 = i3;
            } catch (Exception e3) {
                e3.printStackTrace();
                r7 = i3;
            }
        } catch (IOException e4) {
            e = e4;
            bufferedInputStream2 = bufferedInputStream;
            e.toString();
            if (bufferedInputStream2 != null) {
                try {
                    bufferedInputStream2.close();
                } catch (Exception e5) {
                    e5.printStackTrace();
                }
            }
            str2 = "";
            r7 = bufferedInputStream2;
            return str2;
        } catch (Throwable th2) {
            th = th2;
            if (bufferedInputStream != null) {
                try {
                    bufferedInputStream.close();
                } catch (Exception e6) {
                    e6.printStackTrace();
                }
            }
            throw th;
        }
        return str2;
    }

    public String getEncoding() {
        String str = this.encoding;
        return str == null ? "" : str.toLowerCase(Locale.ROOT);
    }

    public Converter setMaxBytes(int i2) {
        this.maxBytes = i2;
        return this;
    }

    public String streamToString(InputStream inputStream) {
        return streamToString(inputStream, this.maxBytes, this.encoding);
    }

    public String streamToString(InputStream inputStream, String str) {
        return streamToString(inputStream, this.maxBytes, str);
    }
}
