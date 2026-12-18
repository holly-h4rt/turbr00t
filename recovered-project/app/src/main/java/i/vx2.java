package i;

import android.content.Context;
import android.text.TextUtils;
import com.turbr00t.idm.R;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpCookie;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import org.jsoup.helper.HttpConnection;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vx2 implements w52 {
    public ByteArrayInputStream O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f15468;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public String f15469;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public String f15470;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public volatile HttpURLConnection f15471;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public z01 f15472;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final int f15473;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Proxy f15474;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public String f15479;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public String f15481;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public String f15482;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final AtomicBoolean f15483 = new AtomicBoolean(false);

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final AtomicBoolean f15477 = new AtomicBoolean(false);

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public boolean f15475 = false;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public int f15476 = 0;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public String f15480 = "";

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final AtomicBoolean f15478 = new AtomicBoolean(false);

    public vx2(z01 z01Var, int i2, Proxy proxy) {
        z01 m10278 = z01.m10278(z01Var);
        this.f15472 = m10278;
        int i3 = m10278.f17065;
        this.f15473 = i3 > 0 ? i3 : i2;
        this.f15474 = proxy;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static void m9759(Map map, URL url, z01 z01Var) {
        tw0 tw0Var;
        url.getClass();
        String url2 = url.toString();
        url2.getClass();
        tw0 tw0Var2 = null;
        try {
            sw0 sw0Var = new sw0();
            sw0Var.m9195(null, url2);
            tw0Var = sw0Var.m9194();
        } catch (IllegalArgumentException unused) {
            tw0Var = null;
        }
        URL url3 = z01Var.f17068;
        url3.getClass();
        String url4 = url3.toString();
        url4.getClass();
        try {
            sw0 sw0Var2 = new sw0();
            sw0Var2.m9195(null, url4);
            tw0Var2 = sw0Var2.m9194();
        } catch (IllegalArgumentException unused2) {
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            if ("Set-Cookie".equalsIgnoreCase((String) entry.getKey()) && entry.getValue() != null) {
                for (String str : (List) entry.getValue()) {
                    Pattern pattern = dx.f4703;
                    dx m8580 = qk0.m8580(tw0Var, str);
                    if (m8580 != null && m8580.f4716 > System.currentTimeMillis()) {
                        String str2 = m8580.f4709;
                        tw0Var2.getClass();
                        boolean z = m8580.f4710;
                        String str3 = tw0Var2.f14279;
                        if (z ? y21.m9980(str3, str2) : qk0.m8558(str3, str2)) {
                            String str4 = m8580.f4707;
                            String m9399 = tw0Var2.m9399();
                            if (m9399.equals(str4) || (jj2.m6307(m9399, str4, false) && (jj2.m6306(str4, "/", false) || m9399.charAt(str4.length()) == '/'))) {
                                if (!m8580.f4708 || tw0Var2.m9393()) {
                                    if (sb.length() > 0) {
                                        sb.append("; ");
                                    }
                                    sb.append(m8580.f4715);
                                    sb.append('=');
                                    sb.append(m8580.f4714);
                                }
                            }
                        }
                    }
                }
            }
        }
        if (sb.length() > 0) {
            String m10281 = z01Var.m10281("Cookie");
            if (!TextUtils.isEmpty(m10281)) {
                sb.append("; ");
                sb.append(m10281);
            }
            z01Var.f17069.put("Cookie", sb.toString());
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static String m9760(List list) {
        if (list == null || list.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!TextUtils.isEmpty(str)) {
                try {
                    for (HttpCookie httpCookie : HttpCookie.parse(str)) {
                        if (sb.length() > 0) {
                            sb.append("; ");
                        }
                        sb.append(httpCookie.toString());
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return sb.toString();
    }

    @Override // i.w52
    public final void O(String str) {
        this.f15469 = str;
    }

    @Override // i.w52
    public final w52 body() {
        return this;
    }

    @Override // i.xm
    public final void cancel() {
        this.f15477.set(true);
        try {
            close();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // i.w52, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f15482 = null;
        try {
            if (this.f15471 != null) {
                this.f15478.set(true);
                this.f15471.disconnect();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x01d8, code lost:
    
        i.vk0.m9708("Canceled");
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01dc, code lost:
    
        return null;
     */
    @Override // i.xm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final w52 execute() {
        HttpURLConnection httpURLConnection;
        int i2;
        z01 m9761;
        this.f15482 = null;
        if (TextUtils.isEmpty(this.f15480)) {
            this.f15480 = this.f15472.f17068.toString();
        }
        this.f15483.set(true);
        int i3 = this.f15473;
        String m10279 = this.f15472.m10279("CONNECT_TIMEOUT");
        String m102792 = this.f15472.m10279("READ_TIMEOUT");
        int m4499 = !TextUtils.isEmpty(m10279) ? d43.m4499(i3, m10279) : i3;
        if (!TextUtils.isEmpty(m102792)) {
            i3 = d43.m4499(i3, m102792);
        }
        while (true) {
            if (this.f15477.get()) {
                break;
            }
            z01 z01Var = this.f15472;
            Consumer consumer = z01Var.f17066;
            if (consumer != null) {
                consumer.accept(z01Var.f17068);
            }
            Proxy proxy = this.f15474;
            z01 z01Var2 = this.f15472;
            httpURLConnection = (HttpURLConnection) (proxy == null ? z01Var2.f17068.openConnection() : z01Var2.f17068.openConnection(proxy));
            this.f15471 = httpURLConnection;
            if (this.f15477.get()) {
                httpURLConnection.disconnect();
                break;
            }
            try {
                httpURLConnection.setInstanceFollowRedirects(false);
                httpURLConnection.setConnectTimeout(m4499);
                httpURLConnection.setReadTimeout(i3);
                httpURLConnection.setRequestMethod(this.f15472.f17067);
                httpURLConnection.setDoInput(true);
                for (Map.Entry entry : this.f15472.f17069.entrySet()) {
                    if (this.f15472.f17063 == null || (!"Content-Length".equalsIgnoreCase((String) entry.getKey()) && !"Transfer-Encoding".equalsIgnoreCase((String) entry.getKey()))) {
                        httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                i52 i52Var = this.f15472.f17063;
                if (i52Var != null) {
                    if (i52Var.getContentType() != null && !TextUtils.isEmpty(((y01) this.f15472.f17063.getContentType()).f16469)) {
                        httpURLConnection.setRequestProperty(HttpConnection.CONTENT_TYPE, ((y01) this.f15472.f17063.getContentType()).f16469);
                    }
                    httpURLConnection.setDoOutput(true);
                    i52 i52Var2 = this.f15472.f17063;
                    if (!(i52Var2 instanceof a11)) {
                        long contentLength = i52Var2.contentLength();
                        if (contentLength >= 0) {
                            httpURLConnection.setFixedLengthStreamingMode(contentLength);
                        } else {
                            httpURLConnection.setChunkedStreamingMode(0);
                        }
                    }
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    try {
                        this.f15472.f17063.writeTo(outputStream);
                        if (outputStream != null) {
                            outputStream.close();
                        }
                    } catch (Throwable th) {
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                }
                this.f15468 = httpURLConnection.getResponseCode();
                if (this.f15477.get()) {
                    httpURLConnection.disconnect();
                    throw new IOException("Canceled");
                }
                z01 z01Var3 = this.f15472;
                if ((!z01Var3.f17061 && !z01Var3.f17062) || ((i2 = this.f15468) != 300 && i2 != 301 && i2 != 302 && i2 != 303 && i2 != 307 && i2 != 308)) {
                    break;
                }
                String header = header("Location");
                if (d43.m4749(header) || (m9761 = m9761(header)) == null) {
                    break;
                }
                if (this.f15476 >= 20) {
                    close();
                    throw new IOException("Too many follow-up requests: " + this.f15480);
                }
                m9759(this.f15471.getHeaderFields(), this.f15472.f17068, m9761);
                close();
                this.f15472 = z01.m10278(m9761);
                this.f15476++;
            } catch (IOException | RuntimeException e) {
                httpURLConnection.disconnect();
                throw e;
            }
        }
        this.f15469 = httpURLConnection.getResponseMessage();
        return this;
    }

    @Override // i.w52
    public final String getAdditionalHeaders() {
        return this.f15481;
    }

    @Override // i.w52
    public final String getContentEncoding() {
        return this.f15471.getContentEncoding();
    }

    @Override // i.w52
    public final String getContentType() {
        return !TextUtils.isEmpty(this.f15479) ? this.f15479 : this.f15471.getContentType();
    }

    @Override // i.w52
    public final String header(String str) {
        try {
            return this.f15471.getHeaderField(str);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Override // i.w52
    public final w52 headers() {
        return this;
    }

    @Override // i.xm
    public final boolean isCanceled() {
        return this.f15477.get();
    }

    @Override // i.w52
    public final String message() {
        return this.f15469;
    }

    @Override // i.w52
    public final z01 request() {
        return this.f15472;
    }

    @Override // i.w52
    /* renamed from: ۥۡ۬ۗ */
    public final InputStream mo8306() {
        InputStream inputStream;
        InputStream inflaterInputStream;
        ByteArrayInputStream byteArrayInputStream = this.O;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream;
        }
        int i2 = this.f15468;
        HttpURLConnection httpURLConnection = this.f15471;
        if (i2 >= 400) {
            inputStream = httpURLConnection.getErrorStream();
            if (inputStream == null) {
                inputStream = new ByteArrayInputStream(new byte[0]);
            }
        } else {
            inputStream = httpURLConnection.getInputStream();
        }
        String contentEncoding = this.f15471.getContentEncoding();
        if ("gzip".equalsIgnoreCase(contentEncoding)) {
            inflaterInputStream = new GZIPInputStream(inputStream);
        } else {
            if (!"deflate".equalsIgnoreCase(contentEncoding)) {
                return inputStream;
            }
            inflaterInputStream = new InflaterInputStream(inputStream, new Inflater(true));
        }
        return inflaterInputStream;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b9, code lost:
    
        if (r0.getProtocol().equalsIgnoreCase(r1.getProtocol()) != false) goto L42;
     */
    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final z01 m9761(String str) {
        int i2;
        int i3;
        i52 i52Var = null;
        try {
            URL url = new URL(this.f15472.f17068, str.trim());
            if (!"http".equalsIgnoreCase(url.getProtocol()) && !"https".equalsIgnoreCase(url.getProtocol())) {
                return null;
            }
            z01 z01Var = this.f15472;
            String str2 = z01Var.f17067;
            i52 i52Var2 = z01Var.f17063;
            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
            treeMap.putAll(this.f15472.f17069);
            if (bd3.m3773(str2)) {
                boolean z = str2.equals("PROPFIND") || (i3 = this.f15468) == 307 || i3 == 308;
                if (!str2.equals("PROPFIND") && (i2 = this.f15468) != 307 && i2 != 308) {
                    str2 = "GET";
                } else if (z) {
                    i52Var = i52Var2;
                }
                if (!z) {
                    treeMap.remove("Transfer-Encoding");
                    treeMap.remove("Content-Length");
                    treeMap.remove(HttpConnection.CONTENT_TYPE);
                }
                i52Var2 = i52Var;
            }
            URL url2 = this.f15472.f17068;
            if (url2.getHost().equalsIgnoreCase(url.getHost())) {
                if ((url2.getPort() != -1 ? url2.getPort() : url2.getDefaultPort()) == (url.getPort() != -1 ? url.getPort() : url.getDefaultPort())) {
                }
            }
            treeMap.remove("Authorization");
            treeMap.remove("Cookie");
            treeMap.remove("Cookie2");
            z42 z42Var = new z42();
            z42Var.f17139 = url;
            z42Var.m10310(str2, i52Var2);
            z01 z01Var2 = this.f15472;
            z42Var.f17132 = z01Var2.f17061;
            z42Var.f17133 = z01Var2.f17062;
            z42Var.f17136 = z01Var2.f17065;
            z42Var.f17137 = z01Var2.f17066;
            for (Map.Entry entry : treeMap.entrySet()) {
                z42Var.m10306((String) entry.getKey(), (String) entry.getValue());
            }
            return z42Var.m10313();
        } catch (MalformedURLException unused) {
            return null;
        }
    }

    @Override // i.w52
    /* renamed from: ۦۖۡ */
    public final String mo8308(String str) {
        return d43.m4429(this.f15472.m10281("User-agent"), str);
    }

    @Override // i.w52
    /* renamed from: ۦۖۤ */
    public final void mo8310() {
        this.f15475 = true;
    }

    @Override // i.w52
    /* renamed from: ۦۖۥ */
    public final boolean mo8311() {
        int i2 = this.f15468;
        return i2 >= 400 && i2 < 500;
    }

    @Override // i.w52
    /* renamed from: ۦۖۦ */
    public final boolean mo8312(boolean z) {
        int i2 = this.f15468;
        return i2 >= 500 && i2 < 600 && !(z && i2 == 522);
    }

    @Override // i.w52
    /* renamed from: ۦۖۧ */
    public final int mo8313() {
        return this.f15468;
    }

    @Override // i.w52
    /* renamed from: ۦۗۗ */
    public final String mo8314(String str) {
        if (this.f15471 == null) {
            return str;
        }
        for (Map.Entry<String, List<String>> entry : this.f15471.getHeaderFields().entrySet()) {
            if (d43.m4339(entry.getKey(), "Set-Cookie")) {
                String m9760 = m9760(entry.getValue());
                return (TextUtils.isEmpty(m9760) || TextUtils.isEmpty(str)) ? !TextUtils.isEmpty(m9760) ? m9760 : str : f30.m5296(m9760, "; ", str);
            }
        }
        return str;
    }

    @Override // i.w52
    /* renamed from: ۦۗۘ */
    public final String mo8315() {
        URL url;
        z01 z01Var = this.f15472;
        return (z01Var == null || (url = z01Var.f17068) == null) ? "" : url.toString();
    }

    @Override // i.w52
    /* renamed from: ۦۗۚ */
    public final InputStream mo8316() {
        ByteArrayInputStream byteArrayInputStream = this.O;
        return byteArrayInputStream == null ? this.f15471.getInputStream() : byteArrayInputStream;
    }

    @Override // i.w52
    /* renamed from: ۦۗۛ */
    public final String mo8317() {
        return this.f15480;
    }

    @Override // i.w52
    /* renamed from: ۦۗ۟ */
    public final void mo8318(Context context) {
        String str = context.getString(R.string.unsupported_response_code) + ": " + this.f15468;
        try {
            String str2 = this.f15469;
            if (!d43.m4749(str2)) {
                str = str + ", " + context.getString(R.string.error_message) + ": " + str2;
            }
        } catch (Throwable unused) {
        }
        q80 q80Var = new q80(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu, str);
        q80Var.f12083 = this.f15468;
        throw q80Var;
    }

    @Override // i.w52
    /* renamed from: ۦۗۡ */
    public final int mo8319() {
        return this.f15473;
    }

    @Override // i.w52
    /* renamed from: ۦۗ۬ */
    public final void mo8320(int i2) {
        this.f15468 = i2;
    }

    @Override // i.w52
    /* renamed from: ۦۘۖ */
    public final void mo8321() {
        this.f15472.f17069.put("User-agent", "null");
    }

    @Override // i.w52
    /* renamed from: ۦۘۘ */
    public final void mo8322(Context context) {
        String str;
        if (!TextUtils.isEmpty(this.f15471.getContentType()) && this.f15471.getContentType().toLowerCase(Locale.ROOT).contains("text/html")) {
            str = "";
        } else if (TextUtils.isEmpty(this.f15470)) {
            str = d43.m4682(this.f15471.getErrorStream());
            this.f15470 = str;
        } else {
            str = this.f15470;
        }
        String m4429 = d43.m4429(str, context.getString(R.string.unsupported_response_code) + ": " + this.f15468);
        try {
            String str2 = this.f15469;
            if (!d43.m4749(str2)) {
                m4429 = m4429 + ", " + context.getString(R.string.error_message) + ": " + str2;
            }
        } catch (Throwable unused) {
        }
        q80 q80Var = new q80(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu, m4429);
        q80Var.f12083 = this.f15468;
        throw q80Var;
    }

    @Override // i.w52
    /* renamed from: ۦۘۚ */
    public final boolean mo8323() {
        return this.f15475;
    }

    @Override // i.w52
    /* renamed from: ۦۘۛ */
    public final String mo8324(int i2) {
        String str = this.f15482;
        return i2 > 0 ? (str == null || str.length() <= i2) ? this.f15482 : this.f15482.substring(0, i2) : str;
    }

    @Override // i.w52
    /* renamed from: ۦۘۜ */
    public final String mo8325() {
        return this.f15471 == null ? "" : this.f15471.getURL().toString();
    }

    @Override // i.w52
    /* renamed from: ۦۘ۠ */
    public final Map mo8326() {
        return this.f15471.getHeaderFields();
    }

    @Override // i.w52
    /* renamed from: ۦۘۢ */
    public final w52 mo8327(Map map) {
        if (map != null) {
            try {
            } catch (Throwable unused) {
                this.f15481 = null;
            }
            if (map.size() > 0) {
                this.f15481 = d43.f4186.m10100(map);
                return this;
            }
        }
        this.f15481 = null;
        return this;
    }

    @Override // i.w52
    /* renamed from: ۦۘۦ */
    public final boolean mo8329() {
        int i2 = this.f15468;
        return i2 >= 200 && i2 < 300;
    }

    @Override // i.w52
    /* renamed from: ۦۘۨ */
    public final void mo8330(ByteArrayInputStream byteArrayInputStream, String str) {
        this.O = byteArrayInputStream;
        this.f15479 = str;
    }

    @Override // i.w52
    /* renamed from: ۦۘ۫ */
    public final void mo8331(String str) {
        this.f15482 = str;
    }

    @Override // i.w52
    /* renamed from: ۦۙ۫ */
    public final byte[] mo8332() {
        InputStream mo8306 = mo8306();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8096];
        while (true) {
            int read = mo8306.read(bArr, 0, 8096);
            if (read == -1) {
                byteArrayOutputStream.flush();
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }
}
