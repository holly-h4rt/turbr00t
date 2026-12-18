package i;

import android.app.Activity;
import android.app.Application;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.turbr00t.idm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class fc2 implements gc2, ji1, wo1, js2, jx, fx {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static fc2 f5520;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static fc2 f5521;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5522;

    public /* synthetic */ fc2(int i2) {
        this.f5522 = i2;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static fc2 m5348(boolean z) {
        fc2 fc2Var = f5520;
        if (fc2Var != null || !z) {
            return fc2Var;
        }
        fc2 fc2Var2 = new fc2(4);
        f5520 = fc2Var2;
        return fc2Var2;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static mi1 m5349(Activity activity, String str, String str2, x12 x12Var) {
        final int i2 = 0;
        final int[] iArr = {0};
        ei1 title = new ei1(activity).title(R.string.userscript_connect_prompt_title);
        String htmlEncode = TextUtils.htmlEncode(str2);
        final int i3 = 1;
        return title.content(d43.m4451(activity, R.string.userscript_connect_prompt_message, TextUtils.htmlEncode(str), htmlEncode)).positiveText(R.string.userscript_connect_allow_always).neutralText(R.string.userscript_connect_allow_page).negativeText(R.string.userscript_connect_block).onPositive(new li1() { // from class: i.xy2
            @Override // i.li1
            public final void onClick(mi1 mi1Var, m30 m30Var) {
                int i4 = i2;
                int[] iArr2 = iArr;
                if (i4 != 0) {
                    iArr2[0] = 1;
                } else {
                    iArr2[0] = 2;
                }
            }
        }).onNeutral(new li1() { // from class: i.xy2
            @Override // i.li1
            public final void onClick(mi1 mi1Var, m30 m30Var) {
                int i4 = i3;
                int[] iArr2 = iArr;
                if (i4 != 0) {
                    iArr2[0] = 1;
                } else {
                    iArr2[0] = 2;
                }
            }
        }).dismissListener(new f50(2, x12Var, iArr)).show();
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x009a, code lost:
    
        if (r2 != 1) goto L10;
     */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m5350(p72 p72Var, Object obj) {
        int i2;
        jd3 jd3Var = (jd3) obj;
        p72Var.getClass();
        String str = jd3Var.f7716;
        int i3 = 1;
        p72Var.mo6375(1, str);
        p72Var.mo6373(2, uv2.m9591(jd3Var.f7715));
        p72Var.mo6375(3, jd3Var.f7717);
        p72Var.mo6375(4, jd3Var.f7710);
        kz kzVar = kz.f8713;
        p72Var.mo6372(5, uv2.m9592(jd3Var.f7708));
        p72Var.mo6372(6, uv2.m9592(jd3Var.f7709));
        p72Var.mo6373(7, jd3Var.f7713);
        p72Var.mo6373(8, jd3Var.f7714);
        p72Var.mo6373(9, jd3Var.f7711);
        p72Var.mo6373(10, jd3Var.f7704);
        gc gcVar = jd3Var.f7705;
        gcVar.getClass();
        int ordinal = gcVar.ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                i2 = 1;
            }
            jw0.m6365();
            return;
        }
        i2 = 0;
        p72Var.mo6373(11, i2);
        p72Var.mo6373(12, jd3Var.f7702);
        p72Var.mo6373(13, jd3Var.f7703);
        p72Var.mo6373(14, jd3Var.f7707);
        p72Var.mo6373(15, jd3Var.f7706);
        p72Var.mo6373(16, jd3Var.f7699 ? 1L : 0L);
        xs1 xs1Var = jd3Var.f7700;
        xs1Var.getClass();
        int ordinal2 = xs1Var.ordinal();
        if (ordinal2 == 0) {
            i3 = 0;
        }
        p72Var.mo6373(17, i3);
        p72Var.mo6373(18, jd3Var.f7701);
        p72Var.mo6373(19, jd3Var.f7722);
        p72Var.mo6373(20, jd3Var.f7723);
        p72Var.mo6373(21, jd3Var.f7720);
        p72Var.mo6373(22, jd3Var.f7718);
        String str2 = jd3Var.f7719;
        if (str2 == null) {
            p72Var.mo6374(23);
        } else {
            p72Var.mo6375(23, str2);
        }
        Boolean bool = jd3Var.f7721;
        if ((bool != null ? Integer.valueOf(bool.booleanValue() ? 1 : 0) : null) == null) {
            p72Var.mo6374(24);
        } else {
            p72Var.mo6373(24, r1.intValue());
        }
        gw gwVar = jd3Var.f7712;
        p72Var.mo6373(25, uv2.m9576(gwVar.f6359));
        p72Var.mo6372(26, uv2.m9584(gwVar.f6358));
        p72Var.mo6373(27, gwVar.f6360 ? 1L : 0L);
        p72Var.mo6373(28, gwVar.f6354 ? 1L : 0L);
        p72Var.mo6373(29, gwVar.f6352 ? 1L : 0L);
        p72Var.mo6373(30, gwVar.f6353 ? 1L : 0L);
        p72Var.mo6373(31, gwVar.f6356);
        p72Var.mo6373(32, gwVar.f6357);
        p72Var.mo6372(33, uv2.m9595(gwVar.f6355));
        p72Var.mo6375(34, str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0011. Please report as an issue. */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static hn2 m5351(String str) {
        str.getClass();
        int hashCode = str.hashCode();
        if (hashCode != 79201641) {
            if (hashCode != 79923350) {
                switch (hashCode) {
                    case -503070503:
                        if (str.equals("TLSv1.1")) {
                            return hn2.TLS_1_1;
                        }
                        break;
                    case -503070502:
                        if (str.equals("TLSv1.2")) {
                            return hn2.TLS_1_2;
                        }
                        break;
                    case -503070501:
                        if (str.equals("TLSv1.3")) {
                            return hn2.TLS_1_3;
                        }
                        break;
                }
            } else if (str.equals("TLSv1")) {
                return hn2.TLS_1_0;
            }
        } else if (str.equals("SSLv3")) {
            return hn2.SSL_3_0;
        }
        jk.m6316("Unexpected TLS version: ".concat(str));
        return null;
    }

    @Override // i.gc2
    public void onScrollLimit(int i2, int i3, int i4, boolean z) {
    }

    @Override // i.gc2
    public void onScrollProgress(int i2, int i3, int i4, int i5) {
    }

    public String toString() {
        String num;
        Class cls;
        int i2 = this.f5522;
        if (i2 == 16) {
            int hashCode = hashCode();
            y21.m9977(16);
            num = Integer.toString(hashCode, 16);
            num.getClass();
            cls = Application.class;
        } else {
            if (i2 != 17) {
                return super.toString();
            }
            int hashCode2 = hashCode();
            y21.m9977(16);
            num = Integer.toString(hashCode2, 16);
            num.getClass();
            cls = String.class;
        }
        return vs1.m9730("CreationExtras.Key@", num, "<", a42.f2510.getOrCreateKotlinClass(cls).getSimpleName(), ">");
    }

    /* renamed from: ۦۖۡ */
    public boolean mo4980(CharSequence charSequence) {
        return false;
    }

    @Override // i.ji1
    /* renamed from: ۦۖۢ */
    public boolean mo2111(mi1 mi1Var, Integer[] numArr, CharSequence[] charSequenceArr) {
        return false;
    }

    @Override // i.fx
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public void mo5352(tw0 tw0Var, List list) {
        if (list.isEmpty()) {
            return;
        }
        CookieManager cookieManager = CookieManager.getInstance();
        String str = tw0Var.f14281;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            cookieManager.setCookie(str, ((dx) it.next()).toString());
        }
        cookieManager.flush();
    }

    @Override // i.fx
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public List mo5353(tw0 tw0Var) {
        String cookie = CookieManager.getInstance().getCookie(tw0Var.f14281);
        if (TextUtils.isEmpty(cookie)) {
            return Collections.EMPTY_LIST;
        }
        String[] split = cookie.split(";");
        ArrayList arrayList = new ArrayList(split.length);
        for (String str : split) {
            String trim = str.trim();
            if (!TextUtils.isEmpty(trim)) {
                Pattern pattern = dx.f4703;
                dx m8580 = qk0.m8580(tw0Var, trim);
                if (m8580 != null) {
                    arrayList.add(m8580);
                }
            }
        }
        return arrayList;
    }
}
