package i;

import java.net.URL;
import java.util.TreeMap;
import java.util.function.Consumer;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class z42 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public i52 f17134;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public mm f17135;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public Consumer f17137;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public URL f17139;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public boolean f17132 = false;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public boolean f17133 = true;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public int f17136 = 0;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public String f17138 = "GET";

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final TreeMap f17140 = new TreeMap(String.CASE_INSENSITIVE_ORDER);

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void m10301(String str) {
        String str2;
        String substring;
        String str3;
        if (str == null) {
            jk.m6313("url == null");
            return;
        }
        if (str.regionMatches(true, 0, "ws:", 0, 3)) {
            substring = str.substring(3);
            str3 = "http:";
        } else if (!str.regionMatches(true, 0, "wss:", 0, 4)) {
            str2 = str;
            this.f17139 = new URL(str2);
        } else {
            substring = str.substring(4);
            str3 = "https:";
        }
        str2 = str3.concat(substring);
        this.f17139 = new URL(str2);
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final void m10302(URL url) {
        if (url != null) {
            this.f17139 = url;
        } else {
            jk.m6313("url == null");
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m10303(i52 i52Var) {
        m10310("PUT", i52Var);
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m10304(int i2) {
        this.f17136 = i2;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m10305() {
        m10310("HEAD", null);
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m10306(String str, String str2) {
        this.f17140.put(str, str2);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m10307(boolean z) {
        this.f17133 = z;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m10308(i52 i52Var) {
        m10310("PATCH", i52Var);
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void m10309(i52 i52Var) {
        m10310("POST", i52Var);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m10310(String str, i52 i52Var) {
        String str2;
        String str3;
        if (str == null) {
            jk.m6313("method == null");
            return;
        }
        if (str.length() != 0) {
            if (i52Var != null) {
                if (!bd3.m3773(str)) {
                    str3 = " must not have a request body.";
                    str2 = f30.m5288("method ", str, str3);
                }
                this.f17138 = str;
                this.f17134 = i52Var;
                return;
            }
            if (bd3.m3776(str)) {
                str3 = " must have a request body.";
                str2 = f30.m5288("method ", str, str3);
            }
            this.f17138 = str;
            this.f17134 = i52Var;
            return;
        }
        str2 = "method.length() == 0";
        jk.m6316(str2);
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m10311(mm mmVar) {
        this.f17135 = mmVar;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m10312(i52 i52Var) {
        m10310("DELETE", i52Var);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final z01 m10313() {
        if (this.f17139 != null) {
            return new z01(this);
        }
        jk.m6318("url == null");
        return null;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m10314(boolean z) {
        this.f17132 = z;
    }
}
