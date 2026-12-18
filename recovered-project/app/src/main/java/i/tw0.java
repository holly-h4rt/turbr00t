package i;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class tw0 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final int f14277;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final List f14278;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final String f14279;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final String f14280;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final String f14281;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f14282;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f14283;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String f14284;

    public tw0(String str, String str2, String str3, String str4, int i2, ArrayList arrayList, ArrayList arrayList2, String str5, String str6) {
        this.f14283 = str;
        this.f14282 = str2;
        this.f14284 = str3;
        this.f14279 = str4;
        this.f14277 = i2;
        this.f14278 = arrayList2;
        this.f14280 = str5;
        this.f14281 = str6;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof tw0) && ((tw0) obj).f14281.equals(this.f14281);
    }

    public final int hashCode() {
        return this.f14281.hashCode();
    }

    public final String toString() {
        return this.f14281;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final String m9392() {
        if (this.f14282.length() == 0) {
            return "";
        }
        int length = this.f14283.length() + 3;
        String str = this.f14281;
        return str.substring(length, te3.m9314(length, str.length(), str, ":@"));
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final boolean m9393() {
        return y21.m9980(this.f14283, "https");
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final String m9394() {
        if (this.f14278 == null) {
            return null;
        }
        String str = this.f14281;
        int m3990 = cj2.m3990(str, '?', 0, 6) + 1;
        return str.substring(m3990, te3.m9315(str, '#', m3990, str.length()));
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final URI m9395() {
        String str;
        sw0 m9397 = m9397();
        ArrayList arrayList = m9397.f13639;
        String str2 = m9397.f13640;
        URI uri = null;
        if (str2 != null) {
            Pattern compile = Pattern.compile("[\"<>^`{|}]");
            compile.getClass();
            str = compile.matcher(str2).replaceAll("");
            str.getClass();
        } else {
            str = null;
        }
        m9397.f13640 = str;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.set(i2, e10.m5034((String) arrayList.get(i2), 0, 0, "[]", 99));
        }
        ArrayList arrayList2 = m9397.f13641;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                String str3 = (String) arrayList2.get(i3);
                arrayList2.set(i3, str3 != null ? e10.m5034(str3, 0, 0, "\\^`{|}", 67) : null);
            }
        }
        String str4 = m9397.f13642;
        m9397.f13642 = str4 != null ? e10.m5034(str4, 0, 0, " \"#<>\\^`{|}", 35) : null;
        String sw0Var = m9397.toString();
        try {
            return new URI(sw0Var);
        } catch (URISyntaxException e) {
            try {
                Pattern compile2 = Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");
                compile2.getClass();
                String replaceAll = compile2.matcher(sw0Var).replaceAll("");
                replaceAll.getClass();
                uri = URI.create(replaceAll);
                uri.getClass();
            } catch (Exception unused) {
                jw0.m6359(e);
            }
            return uri;
        }
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final URL m9396() {
        try {
            return new URL(this.f14281);
        } catch (MalformedURLException e) {
            jw0.m6359(e);
            return null;
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final sw0 m9397() {
        sw0 sw0Var = new sw0();
        String str = this.f14283;
        sw0Var.f13644 = str;
        sw0Var.f13643 = m9392();
        sw0Var.f13645 = m9400();
        sw0Var.f13640 = this.f14279;
        str.getClass();
        int i2 = str.equals("http") ? 80 : str.equals("https") ? 443 : -1;
        int i3 = this.f14277;
        sw0Var.f13638 = i3 != i2 ? i3 : -1;
        ArrayList arrayList = sw0Var.f13639;
        arrayList.clear();
        arrayList.addAll(m9401());
        String m9394 = m9394();
        String str2 = null;
        sw0Var.f13641 = m9394 != null ? sw0.m9191(e10.m5034(m9394, 0, 0, " \"'<>#", 83)) : null;
        if (this.f14280 != null) {
            String str3 = this.f14281;
            str2 = str3.substring(cj2.m3990(str3, '#', 0, 6) + 1);
        }
        sw0Var.f13642 = str2;
        return sw0Var;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final String m9398() {
        sw0 sw0Var;
        try {
            sw0Var = new sw0();
            sw0Var.m9195(this, "/...");
        } catch (IllegalArgumentException unused) {
            sw0Var = null;
        }
        sw0Var.getClass();
        sw0Var.f13643 = e10.m5034("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", R.styleable.AppCompatTheme_windowFixedWidthMinor);
        sw0Var.f13645 = e10.m5034("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", R.styleable.AppCompatTheme_windowFixedWidthMinor);
        return sw0Var.m9194().f14281;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String m9399() {
        int length = this.f14283.length() + 3;
        String str = this.f14281;
        int m3990 = cj2.m3990(str, '/', length, 4);
        return str.substring(m3990, te3.m9314(m3990, str.length(), str, "?#"));
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String m9400() {
        if (this.f14284.length() == 0) {
            return "";
        }
        int length = this.f14283.length() + 3;
        String str = this.f14281;
        return str.substring(cj2.m3990(str, ':', length, 4) + 1, cj2.m3990(str, '@', 0, 6));
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final ArrayList m9401() {
        int length = this.f14283.length() + 3;
        String str = this.f14281;
        int m3990 = cj2.m3990(str, '/', length, 4);
        int m9314 = te3.m9314(m3990, str.length(), str, "?#");
        ArrayList arrayList = new ArrayList();
        while (m3990 < m9314) {
            int i2 = m3990 + 1;
            int m9315 = te3.m9315(str, '/', i2, m9314);
            arrayList.add(str.substring(i2, m9315));
            m3990 = m9315;
        }
        return arrayList;
    }
}
