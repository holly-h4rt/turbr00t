package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class y42 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public h52 f16554;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public tw0 f16556;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public y21 f16553 = bg0.f3250;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public String f16555 = "GET";

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public em f16557 = new em(1, (byte) 0);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m10031(String str, h52 h52Var) {
        String str2;
        str.getClass();
        if (str.length() <= 0) {
            jk.m6316("method.isEmpty() == true");
            return;
        }
        if (h52Var != null) {
            if (!uv2.m9596(str)) {
                str2 = " must not have a request body.";
                jk.m6317(f30.m5288("method ", str, str2));
                return;
            }
            this.f16555 = str;
            this.f16554 = h52Var;
        }
        if (str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("QUERY") || str.equals("REPORT")) {
            str2 = " must have a request body.";
            jk.m6317(f30.m5288("method ", str, str2));
            return;
        }
        this.f16555 = str;
        this.f16554 = h52Var;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m10032(String str, String str2) {
        str.getClass();
        str2.getClass();
        em emVar = this.f16557;
        emVar.getClass();
        gi.m5595(str);
        gi.m5592(str2, str);
        emVar.m5167(str);
        gi.m5587(emVar, str, str2);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m10033(String str) {
        String substring;
        String str2;
        str.getClass();
        if (!jj2.m6307(str, "ws:", true)) {
            if (jj2.m6307(str, "wss:", true)) {
                substring = str.substring(4);
                str2 = "https:";
            }
            sw0 sw0Var = new sw0();
            sw0Var.m9195(null, str);
            this.f16556 = sw0Var.m9194();
        }
        substring = str.substring(3);
        str2 = "http:";
        str = str2.concat(substring);
        sw0 sw0Var2 = new sw0();
        sw0Var2.m9195(null, str);
        this.f16556 = sw0Var2.m9194();
    }
}
