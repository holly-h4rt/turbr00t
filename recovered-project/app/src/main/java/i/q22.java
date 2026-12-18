package i;

import android.content.Context;
import android.text.TextUtils;
import com.turbr00t.idm.R;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import org.jsoup.helper.HttpConnection;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class q22 implements w52 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final String f11956;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final boolean f11957;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public int f11958;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final j22 f11959;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final v52 f11960;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final int f11961;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final z01 f11962;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public String f11963;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public boolean f11964 = false;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public String f11965;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public ByteArrayInputStream f11966;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public String f11967;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public String f11968;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public String f11969;

    public q22(j22 j22Var, v52 v52Var, z01 z01Var, int i2, String str, boolean z) {
        this.f11959 = j22Var;
        this.f11960 = v52Var;
        this.f11962 = z01Var;
        this.f11961 = i2;
        this.f11956 = str;
        this.f11957 = z;
        this.f11958 = v52Var.f15012;
        this.f11968 = v52Var.f15013;
    }

    @Override // i.w52
    public final void O(String str) {
        this.f11968 = str;
    }

    @Override // i.w52
    public final w52 body() {
        return this;
    }

    @Override // i.xm
    public final void cancel() {
        this.f11959.cancel();
        try {
            close();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // i.w52, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f11960.close();
        this.f11965 = null;
    }

    @Override // i.xm
    public final w52 execute() {
        return this;
    }

    @Override // i.w52
    public final String getAdditionalHeaders() {
        return this.f11963;
    }

    @Override // i.w52
    public final String getContentEncoding() {
        return v52.m9610(this.f11960, HttpConnection.CONTENT_ENCODING);
    }

    @Override // i.w52
    public final String getContentType() {
        if (!TextUtils.isEmpty(this.f11967)) {
            return this.f11967;
        }
        v52 v52Var = this.f11960;
        y52 y52Var = v52Var.f15009;
        return (y52Var == null || y52Var.mo5455() == null) ? v52.m9610(v52Var, HttpConnection.CONTENT_TYPE) : y52Var.mo5455().f2769;
    }

    @Override // i.w52
    public final String header(String str) {
        return v52.m9610(this.f11960, str);
    }

    @Override // i.w52
    public final w52 headers() {
        return this;
    }

    @Override // i.xm
    public final boolean isCanceled() {
        return this.f11959.isCanceled();
    }

    @Override // i.w52
    public final String message() {
        return this.f11968;
    }

    @Override // i.w52
    public final z01 request() {
        return this.f11962;
    }

    @Override // i.w52
    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final InputStream mo8306() {
        InputStream inflaterInputStream;
        ByteArrayInputStream byteArrayInputStream = this.f11966;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream;
        }
        InputStream m8309 = m8309(this.f11958 >= 400 ? "HTTP error response body" : "HTTP response body");
        String contentEncoding = getContentEncoding();
        if ("gzip".equalsIgnoreCase(contentEncoding)) {
            inflaterInputStream = new GZIPInputStream(m8309);
        } else {
            if (!"deflate".equalsIgnoreCase(contentEncoding)) {
                return m8309;
            }
            inflaterInputStream = new InflaterInputStream(m8309, new Inflater(true));
        }
        return inflaterInputStream;
    }

    @Override // i.w52
    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final boolean mo8307() {
        String m10281 = this.f11962.m10281("Cache-Control");
        if (this.f11958 == 504 && m10281 != null && m10281.toLowerCase(Locale.ROOT).contains("only-if-cached")) {
            v52 v52Var = this.f11960;
            if (v52Var.f15021 == null && v52Var.f15016 == null) {
                return true;
            }
        }
        return false;
    }

    @Override // i.w52
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final String mo8308(String str) {
        return d43.m4429(this.f11962.m10281("User-agent"), str);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final InputStream m8309(String str) {
        String str2;
        ByteArrayInputStream byteArrayInputStream = this.f11966;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream;
        }
        y52 y52Var = this.f11960.f15009;
        if (y52Var != null) {
            kl mo5454 = y52Var.mo5454();
            if (mo5454 != null) {
                return mo5454.inputStream();
            }
            str2 = " source is null";
        } else {
            str2 = " is null";
        }
        vk0.m9708(str.concat(str2));
        return null;
    }

    @Override // i.w52
    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void mo8310() {
        this.f11964 = true;
    }

    @Override // i.w52
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final boolean mo8311() {
        int i2 = this.f11958;
        return i2 >= 400 && i2 < 500;
    }

    @Override // i.w52
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final boolean mo8312(boolean z) {
        int i2 = this.f11958;
        return i2 >= 500 && i2 < 600 && !(z && i2 == 522);
    }

    @Override // i.w52
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final int mo8313() {
        return this.f11958;
    }

    @Override // i.w52
    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public final String mo8314(String str) {
        String m9760 = vx2.m9760(this.f11960.f15008.m6153("Set-Cookie"));
        return (TextUtils.isEmpty(m9760) || TextUtils.isEmpty(str)) ? !TextUtils.isEmpty(m9760) ? m9760 : str : f30.m5296(m9760, "; ", str);
    }

    @Override // i.w52
    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public final String mo8315() {
        return this.f11962.f17068.toString();
    }

    @Override // i.w52
    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final InputStream mo8316() {
        return m8309("HTTP response body");
    }

    @Override // i.w52
    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final String mo8317() {
        return this.f11956;
    }

    @Override // i.w52
    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final void mo8318(Context context) {
        String str = context.getString(R.string.unsupported_response_code) + ": " + this.f11958;
        try {
            String str2 = this.f11968;
            if (!d43.m4749(str2)) {
                str = str + ", " + context.getString(R.string.error_message) + ": " + str2;
            }
        } catch (Throwable unused) {
        }
        q80 q80Var = new q80(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu, str);
        q80Var.f12083 = this.f11958;
        throw q80Var;
    }

    @Override // i.w52
    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final int mo8319() {
        return this.f11961;
    }

    @Override // i.w52
    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final void mo8320(int i2) {
        this.f11958 = i2;
    }

    @Override // i.w52
    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public final void mo8321() {
        this.f11962.f17069.put("User-agent", "null");
    }

    @Override // i.w52
    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public final void mo8322(Context context) {
        String message;
        String contentType = getContentType();
        if (!TextUtils.isEmpty(contentType) && contentType.toLowerCase(Locale.ROOT).contains("text/html")) {
            message = "";
        } else if (TextUtils.isEmpty(this.f11969)) {
            try {
                message = d43.m4682(m8309("HTTP error response body"));
                this.f11969 = message;
            } catch (IOException e) {
                message = e.getMessage();
                this.f11969 = message;
            }
        } else {
            message = this.f11969;
        }
        String m4429 = d43.m4429(message, context.getString(R.string.unsupported_response_code) + ": " + this.f11958);
        try {
            String str = this.f11968;
            if (!d43.m4749(str)) {
                m4429 = m4429 + ", " + context.getString(R.string.error_message) + ": " + str;
            }
        } catch (Throwable unused) {
        }
        q80 q80Var = new q80(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu, m4429);
        q80Var.f12083 = this.f11958;
        throw q80Var;
    }

    @Override // i.w52
    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public final boolean mo8323() {
        return this.f11964;
    }

    @Override // i.w52
    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public final String mo8324(int i2) {
        String str = this.f11965;
        return i2 > 0 ? (str == null || str.length() <= i2) ? this.f11965 : this.f11965.substring(0, i2) : str;
    }

    @Override // i.w52
    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public final String mo8325() {
        return ((tw0) this.f11960.f15010.f9495).f14281;
    }

    @Override // i.w52
    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public final Map mo8326() {
        return this.f11960.f15008.m6154();
    }

    @Override // i.w52
    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public final w52 mo8327(Map map) {
        if (map != null) {
            try {
            } catch (Throwable unused) {
                this.f11963 = null;
            }
            if (map.size() > 0) {
                this.f11963 = d43.f4186.m10100(map);
                return this;
            }
        }
        this.f11963 = null;
        return this;
    }

    @Override // i.w52
    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public final boolean mo8328() {
        return this.f11957;
    }

    @Override // i.w52
    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public final boolean mo8329() {
        int i2 = this.f11958;
        return i2 >= 200 && i2 < 300;
    }

    @Override // i.w52
    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public final void mo8330(ByteArrayInputStream byteArrayInputStream, String str) {
        this.f11966 = byteArrayInputStream;
        this.f11967 = str;
    }

    @Override // i.w52
    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public final void mo8331(String str) {
        this.f11965 = str;
    }

    @Override // i.w52
    /* renamed from: ۦۙ۫, reason: contains not printable characters */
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
