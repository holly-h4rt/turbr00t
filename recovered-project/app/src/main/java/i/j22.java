package i;

import acr.browser.lightning.view.LightningView;
import android.text.TextUtils;
import java.io.IOException;
import java.net.Proxy;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.regex.Pattern;
import kotlin.reflect.KClass;
import org.jsoup.helper.HttpConnection;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class j22 implements xm {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final fx f7526;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final AtomicBoolean f7527 = new AtomicBoolean(false);

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final AtomicBoolean f7528 = new AtomicBoolean(false);

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final rr1 f7529;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final z01 f7530;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final o22 f7531;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final int f7532;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public volatile f22 f7533;

    public j22(rr1 rr1Var, z01 z01Var, Proxy proxy, int i2, o22 o22Var, fx fxVar) {
        this.f7529 = rr1Var;
        this.f7530 = z01Var;
        int i3 = z01Var.f17065;
        this.f7532 = i3 > 0 ? i3 : i2;
        this.f7531 = o22Var;
        this.f7526 = fxVar;
    }

    @Override // i.xm
    public final void cancel() {
        this.f7528.set(true);
        f22 f22Var = this.f7533;
        if (f22Var != null) {
            f22Var.m5268();
        }
    }

    @Override // i.xm
    public final w52 execute() {
        this.f7527.set(true);
        z01 z01Var = this.f7530;
        return m6191(z01Var, z01Var.f17068.toString(), 0);
    }

    @Override // i.xm
    public final boolean isCanceled() {
        f22 f22Var = this.f7533;
        return this.f7528.get() || (f22Var != null && f22Var.O);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c2, code lost:
    
        if (r6 == null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0124, code lost:
    
        if (r4.f9699 != false) goto L63;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c2  */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final w52 m6191(z01 z01Var, String str, int i2) {
        ak1 ak1Var;
        m22 m22Var;
        boolean z;
        int i3;
        ?? r17;
        v52 m5262;
        int i4;
        z01 m6192;
        List<dx> mo5353;
        int i5;
        ak1 ak1Var2;
        Consumer consumer = z01Var.f17066;
        if (consumer != null) {
            consumer.accept(z01Var.f17068);
        }
        o22 o22Var = this.f7531;
        y42 y42Var = new y42();
        URL url = z01Var.f17068;
        i52 i52Var = z01Var.f17063;
        url.getClass();
        String url2 = url.toString();
        url2.getClass();
        sw0 sw0Var = new sw0();
        sw0Var.m9195(null, url2);
        y42Var.f16556 = sw0Var.m9194();
        if (o22Var != null) {
            KClass orCreateKotlinClass = a42.f2510.getOrCreateKotlinClass(o22.class);
            orCreateKotlinClass.getClass();
            y42Var.f16553 = y42Var.f16553.mo3786(orCreateKotlinClass, o22Var);
        }
        for (Map.Entry entry : z01Var.f17069.entrySet()) {
            if (!"CONNECT_TIMEOUT".equalsIgnoreCase((String) entry.getKey()) && !"READ_TIMEOUT".equalsIgnoreCase((String) entry.getKey())) {
                y42Var.m10032((String) entry.getKey(), (String) entry.getValue());
            }
        }
        if (i52Var != null) {
            bk1 contentType = i52Var.getContentType();
            String str2 = contentType == null ? null : ((y01) contentType).f16469;
            if (!TextUtils.isEmpty(str2)) {
                n42 n42Var = ak1.f2766;
                str2.getClass();
                try {
                    ak1Var2 = qe3.m8513(str2);
                } catch (IllegalArgumentException unused) {
                }
                if (!TextUtils.isEmpty(str2) && z01Var.m10281(HttpConnection.CONTENT_TYPE) == null) {
                    str2 = HttpConnection.FORM_URL_ENCODED;
                } else if (!TextUtils.isEmpty(str2)) {
                }
                y42Var.m10032(HttpConnection.CONTENT_TYPE, str2);
            }
            ak1Var2 = null;
            if (!TextUtils.isEmpty(str2)) {
            }
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        String str3 = z01Var.f17067;
        if (i52Var == null) {
            m22Var = null;
        } else {
            bk1 contentType2 = i52Var.getContentType();
            if (contentType2 != null) {
                String str4 = ((y01) contentType2).f16469;
                if (!TextUtils.isEmpty(str4)) {
                    n42 n42Var2 = ak1.f2766;
                    try {
                        ak1Var = qe3.m8513(str4);
                    } catch (IllegalArgumentException unused2) {
                    }
                    m22Var = new m22(ak1Var, i52Var);
                }
            }
            ak1Var = null;
            m22Var = new m22(ak1Var, i52Var);
        }
        y42Var.m10031(str3, m22Var);
        ma maVar = new ma(y42Var);
        int i6 = 0;
        boolean z2 = true;
        try {
            if (this.f7526 != null) {
                mm mmVar = z01Var.f17064;
                if (mmVar != null) {
                    URL url3 = z01Var.f17068;
                    String str5 = (String) mmVar.f9700;
                    if (!lz2.m7083(url3.toString(), (String) mmVar.f9698)) {
                        mmVar.f9699 = true;
                    }
                    if (!"include".equals(str5)) {
                        if (!"omit".equals(str5)) {
                        }
                    }
                }
                z = true;
                if (z || (mo5353 = this.f7526.mo5353((tw0) maVar.f9495)) == null || mo5353.isEmpty()) {
                    i3 = 0;
                    r17 = 1;
                } else {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    String m6156 = ((it0) maVar.f9497).m6156("Cookie");
                    if (!TextUtils.isEmpty(m6156)) {
                        String[] split = m6156.split(";");
                        int length = split.length;
                        int i7 = 0;
                        while (i7 < length) {
                            boolean z3 = z2;
                            String trim = split[i7].trim();
                            int indexOf = trim.indexOf(61);
                            if (indexOf <= 0) {
                                i5 = i6;
                            } else {
                                i5 = i6;
                                String trim2 = trim.substring(i6, indexOf).trim();
                                if (!TextUtils.isEmpty(trim2)) {
                                    String trim3 = trim.substring(indexOf + 1).trim();
                                    if (!linkedHashMap.containsKey(trim2)) {
                                        linkedHashMap.put(trim2, trim3);
                                    }
                                }
                            }
                            i7++;
                            z2 = z3;
                            i6 = i5;
                        }
                    }
                    i3 = i6;
                    boolean z4 = z2;
                    for (dx dxVar : mo5353) {
                        if (!linkedHashMap.containsKey(dxVar.f4715)) {
                            linkedHashMap.put(dxVar.f4715, dxVar.f4714);
                        }
                    }
                    r17 = z4;
                    if (!linkedHashMap.isEmpty()) {
                        StringBuilder sb = new StringBuilder();
                        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                            if (sb.length() > 0) {
                                sb.append("; ");
                            }
                            sb.append((String) entry2.getKey());
                            sb.append('=');
                            sb.append((String) entry2.getValue());
                        }
                        y42 m7198 = maVar.m7198();
                        m7198.m10032("Cookie", sb.toString());
                        maVar = new ma(m7198);
                        r17 = z4;
                    }
                }
                rr1 rr1Var = this.f7529;
                rr1Var.getClass();
                f22 f22Var = new f22(rr1Var, maVar);
                this.f7533 = f22Var;
                if (this.f7528.get()) {
                    f22Var.m5268();
                }
                m5262 = f22Var.m5262();
                if (z) {
                    tw0 tw0Var = (tw0) m5262.f15010.f9495;
                    it0 it0Var = m5262.f15008;
                    Pattern pattern = dx.f4703;
                    List m8583 = qk0.m8583(tw0Var, it0Var);
                    if (!m8583.isEmpty()) {
                        this.f7526.mo5352((tw0) m5262.f15010.f9495, m8583);
                    }
                }
                i4 = m5262.f15012;
                if (i4 != 300 || i4 == 301 || i4 == 302 || i4 == 303 || i4 == 307 || i4 == 308) {
                    m6192 = m6192(z01Var, m5262);
                    if (m6192 != null) {
                        if (this.f7526 == null && z01Var.f17064 == null) {
                            vx2.m9759(m5262.f15008.m6154(), ((tw0) m5262.f15010.f9495).m9396(), m6192);
                        }
                        m5262.close();
                        if (i2 >= 20) {
                            vk0.m9708(f30.m5292("Too many follow-up requests: ", str));
                            return null;
                        }
                        String url4 = z01Var.f17068.toString();
                        CharSequence[] charSequenceArr = new CharSequence[2];
                        charSequenceArr[i3] = str;
                        charSequenceArr[r17] = url4;
                        return m6191(m6192, d43.m4429(charSequenceArr), i2 + 1);
                    }
                }
                return new q22(this, m5262, z01Var, this.f7532, str, i2 <= 0 ? r17 : i3);
            }
            m6192 = m6192(z01Var, m5262);
            if (m6192 != null) {
            }
            return new q22(this, m5262, z01Var, this.f7532, str, i2 <= 0 ? r17 : i3);
        } catch (IOException e) {
            m5262.close();
            throw e;
        }
        z = false;
        if (z) {
        }
        i3 = 0;
        r17 = 1;
        rr1 rr1Var2 = this.f7529;
        rr1Var2.getClass();
        f22 f22Var2 = new f22(rr1Var2, maVar);
        this.f7533 = f22Var2;
        if (this.f7528.get()) {
        }
        m5262 = f22Var2.m5262();
        if (z) {
        }
        i4 = m5262.f15012;
        if (i4 != 300) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b2, code lost:
    
        if (r12 == false) goto L57;
     */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final z01 m6192(z01 z01Var, v52 v52Var) {
        sw0 sw0Var;
        int i2 = v52Var.f15012;
        if ((z01Var.f17061 || z01Var.f17062) && (z01Var.f17064 == null || i2 != 300)) {
            ma maVar = v52Var.f15010;
            String m9610 = v52.m9610(v52Var, "Location");
            if (m9610 != null) {
                tw0 tw0Var = (tw0) maVar.f9495;
                tw0Var.getClass();
                try {
                    sw0Var = new sw0();
                    sw0Var.m9195(tw0Var, m9610);
                } catch (IllegalArgumentException unused) {
                    sw0Var = null;
                }
                tw0 m9194 = sw0Var != null ? sw0Var.m9194() : null;
                if (m9194 != null) {
                    String str = m9194.f14283;
                    if (str.equals(tw0Var.f14283) || this.f7529.f13023) {
                        String str2 = z01Var.f17067;
                        i52 i52Var = z01Var.f17063;
                        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                        treeMap.putAll(z01Var.f17069);
                        if (bd3.m3773(str2)) {
                            boolean z = true;
                            boolean z2 = z01Var.f17064 == null ? !(str2.equals("PROPFIND") || i2 == 307 || i2 == 308) : i2 == 303 || ((i2 == 301 || i2 == 302) && "POST".equals(str2));
                            if (z2 || (z01Var.f17064 == null && !str2.equals("PROPFIND") && i2 != 307 && i2 != 308)) {
                                z = false;
                            }
                            if (z2) {
                                str2 = "GET";
                            }
                            i52Var = null;
                            if (!z) {
                                treeMap.remove("Transfer-Encoding");
                                treeMap.remove("Content-Length");
                                treeMap.remove(HttpConnection.CONTENT_TYPE);
                                if (z01Var.f17064 != null) {
                                    treeMap.remove(HttpConnection.CONTENT_ENCODING);
                                    treeMap.remove("Content-Language");
                                    treeMap.remove("Content-Location");
                                }
                            }
                        }
                        if (!tw0Var.f14279.equals(m9194.f14279) || tw0Var.f14277 != m9194.f14277 || !tw0Var.f14283.equals(str)) {
                            treeMap.remove("Authorization");
                            treeMap.remove("Cookie");
                            treeMap.remove("Cookie2");
                        }
                        if (z01Var.f17064 != null) {
                            List m6153 = v52Var.f15008.m6153("Referrer-Policy");
                            mm mmVar = z01Var.f17064;
                            URL m9396 = m9194.m9396();
                            String join = m6153.isEmpty() ? null : TextUtils.join(",", m6153);
                            if (join != null) {
                                mmVar.getClass();
                                for (String str3 : join.split(",")) {
                                    String lowerCase = str3.trim().toLowerCase(Locale.ROOT);
                                    if (lz2.f9231.contains(lowerCase)) {
                                        mmVar.f9697 = lowerCase;
                                    }
                                }
                            }
                            String m7064 = lz2.m7064((String) mmVar.f9696, m9396.toString(), (String) mmVar.f9697);
                            mmVar.f9696 = m7064;
                            if (m7064 == null) {
                                treeMap.remove(LightningView.HEADER_REFERER);
                            } else {
                                treeMap.put(LightningView.HEADER_REFERER, m7064);
                            }
                        }
                        z42 z42Var = new z42();
                        z42Var.f17139 = m9194.m9396();
                        z42Var.m10310(str2, i52Var);
                        z42Var.f17132 = z01Var.f17061;
                        z42Var.f17133 = z01Var.f17062;
                        z42Var.f17136 = z01Var.f17065;
                        z42Var.f17137 = z01Var.f17066;
                        z42Var.f17135 = z01Var.f17064;
                        for (Map.Entry entry : treeMap.entrySet()) {
                            z42Var.m10306((String) entry.getKey(), (String) entry.getValue());
                        }
                        return z01.m10278(z42Var.m10313());
                    }
                } else if (z01Var.f17064 != null) {
                    vk0.m9708("Invalid redirect location");
                }
            }
        }
        return null;
    }
}
