package i;

import com.dropbox.core.util.StringUtil;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class ig {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final hg f7247;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final hg f7248;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final hg f7249;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final hg f7250;

    static {
        hg hgVar = new hg("MIME", StringUtil.Base64Digits, true, '=', 76);
        f7249 = hgVar;
        f7248 = new hg(hgVar, "MIME-NO-LINEFEEDS", true, '=', hgVar.f6631, Integer.MAX_VALUE);
        f7250 = new hg(hgVar, "PEM", true, '=', hgVar.f6631, 64);
        StringBuilder sb = new StringBuilder(StringUtil.Base64Digits);
        sb.setCharAt(sb.indexOf("+"), '-');
        sb.setCharAt(sb.indexOf("/"), '_');
        f7247 = new hg("MODIFIED-FOR-URL", sb.toString(), false, (char) 0, Integer.MAX_VALUE);
    }
}
