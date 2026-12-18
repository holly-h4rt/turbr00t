package i;

import acr.browser.lightning.view.RequestedWithHeaderPolicy;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.turbr00t.idm.R;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class a52 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final int[] f2524;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f2525;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean f2526;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final String f2527;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final String f2528;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final String f2529;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final String f2530;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final int[] f2531;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final String f2532;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final boolean f2533;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final boolean f2534;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean f2535;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final String f2536;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final String f2537;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final boolean f2538;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final long f2539;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean f2540;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public u02 f2541;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean f2542;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public volatile int[] f2543;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public volatile int[] f2544;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public volatile int[] f2545;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public volatile int[] f2546;

    public a52(int i2, u02 u02Var, String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        int[] m4985;
        boolean z2;
        boolean equals;
        u02 u02Var2;
        u02 u02Var3;
        this.f2539 = System.currentTimeMillis();
        this.f2541 = u02Var;
        this.f2536 = str3;
        this.f2537 = str3 != null ? str3.toLowerCase(Locale.ROOT) : null;
        this.f2529 = str6;
        this.f2530 = str5 != null ? str5 : "";
        this.f2532 = str2.startsWith("www.") ? str2.substring(4) : str2;
        this.f2527 = str2;
        this.f2528 = str;
        if (TextUtils.isEmpty(str5)) {
            m4985 = e.f4763;
        } else {
            Pattern pattern = e.f4761;
            m4985 = e.m4985(str5.length(), str5.length() - str4.length(), str5);
        }
        this.f2531 = m4985;
        this.f2524 = TextUtils.isEmpty(str5) ? e.f4763 : e.m4992(str5, str4);
        if (str.length() != 0 && str4.length() != 0) {
            equals = str.equals(str4);
        } else if (str.length() != 0 && str5.length() != 0) {
            equals = str.equals(str5);
        } else {
            if (str4.length() == 0 || str2.length() == 0) {
                z2 = false;
                this.f2534 = z2;
                this.f2533 = !z2;
                this.f2538 = z;
                Locale locale = Locale.ROOT;
                String lowerCase = str3.toLowerCase(locale);
                u02Var2 = this.f2541;
                u02Var3 = u02.websocket;
                if (u02Var2 != u02Var3 || lowerCase.startsWith("ws:") || lowerCase.startsWith("wss:")) {
                    this.f2540 = false;
                    this.f2542 = false;
                    this.f2535 = false;
                    this.f2541 = u02Var3;
                }
                if (lowerCase.startsWith("http:")) {
                    this.f2540 = true;
                } else {
                    if (lowerCase.startsWith("https:")) {
                        this.f2542 = true;
                        this.f2540 = false;
                        this.f2535 = false;
                        return;
                    }
                    if (lowerCase.startsWith("data:")) {
                        this.f2540 = false;
                        this.f2542 = false;
                        this.f2535 = false;
                        int indexOf = str3.indexOf(44);
                        if (indexOf != -1) {
                            String substring = str3.substring(0, indexOf);
                            this.f2536 = substring;
                            this.f2537 = substring.toLowerCase(locale);
                            return;
                        }
                        return;
                    }
                    if (lowerCase.startsWith("intent://")) {
                        this.f2542 = false;
                        this.f2540 = false;
                        this.f2535 = true;
                        return;
                    }
                    this.f2540 = false;
                }
                this.f2542 = false;
                this.f2535 = false;
                return;
            }
            equals = str2.equals(str4);
        }
        z2 = !equals;
        this.f2534 = z2;
        this.f2533 = !z2;
        this.f2538 = z;
        Locale locale2 = Locale.ROOT;
        String lowerCase2 = str3.toLowerCase(locale2);
        u02Var2 = this.f2541;
        u02Var3 = u02.websocket;
        if (u02Var2 != u02Var3) {
        }
        this.f2540 = false;
        this.f2542 = false;
        this.f2535 = false;
        this.f2541 = u02Var3;
    }

    public a52(a52 a52Var, u02 u02Var) {
        this.f2541 = u02Var;
        this.f2540 = a52Var.f2540;
        this.f2542 = a52Var.f2542;
        this.f2535 = a52Var.f2535;
        this.f2533 = a52Var.f2533;
        this.f2534 = a52Var.f2534;
        this.f2538 = a52Var.f2538;
        this.f2539 = a52Var.f2539;
        this.f2536 = a52Var.f2536;
        this.f2537 = a52Var.f2537;
        this.f2529 = a52Var.f2529;
        this.f2530 = a52Var.f2530;
        this.f2527 = a52Var.f2527;
        this.f2528 = a52Var.f2528;
        this.f2532 = a52Var.f2532;
        int[] iArr = a52Var.f2531;
        this.f2531 = iArr;
        this.f2524 = a52Var.f2524;
        this.f2525 = a52Var.f2525;
        this.f2526 = a52Var.f2526;
        this.f2546 = a52Var.f2546;
        this.f2544 = a52Var.f2544;
        this.f2543 = a52Var.f2543;
        int[] iArr2 = a52Var.f2545;
        if (iArr2 != null) {
            this.f2545 = (int[]) iArr2.clone();
            this.f2545[iArr.length] = u02Var.f14362;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x017b, code lost:
    
        if (r11.equals("frame") == false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0185, code lost:
    
        if (r11.equals("empty") == false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x018f, code lost:
    
        if (r11.equals("embed") == false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01f3, code lost:
    
        r1 = i.u02.object;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0199, code lost:
    
        if (r11.equals("audio") == false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01af, code lost:
    
        if (r11.equals("text") == false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01b8, code lost:
    
        if (r11.equals("json") == false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01c1, code lost:
    
        if (r11.equals("font") == false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x01ca, code lost:
    
        if (r11.equals("sharedworker") == false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x01d3, code lost:
    
        if (r11.equals("worker") == false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x01dc, code lost:
    
        if (r11.equals("script") == false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x01f1, code lost:
    
        if (r11.equals("object") != false) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x01fd, code lost:
    
        if (r11.equals("serviceworker") == false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0206, code lost:
    
        if (r11.equals("iframe") != false) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0212, code lost:
    
        if (r11.equals("audioworklet") == false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x027c, code lost:
    
        if (r11.startsWith("video/") == false) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x030c, code lost:
    
        if (i.d43.f4068.contains(r1) != false) goto L215;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x011b, code lost:
    
        if (r11.equals("webidentity") == false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0125, code lost:
    
        if (r11.equals("document") != false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0131, code lost:
    
        if (r11.equals("fencedframe") == false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x013b, code lost:
    
        if (r11.equals("paintworklet") == false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0151, code lost:
    
        if (r11.equals("video") == false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0167, code lost:
    
        if (r11.equals("style") == false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0171, code lost:
    
        if (r11.equals("image") == false) goto L145;
     */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static a52 m3332(int i2, String str, String str2, Map map, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, u02 u02Var) {
        String str3;
        String str4;
        String str5;
        String str6;
        int lastIndexOf;
        u02 u02Var2 = u02Var;
        String str7 = "";
        if (TextUtils.isEmpty(str2)) {
            str3 = "";
            str4 = str3;
        } else {
            String host = Uri.parse(str2).getHost();
            str3 = host != null ? host.toLowerCase(Locale.ROOT) : "";
            str4 = TextUtils.isEmpty(str3) ? "" : d43.m4598(str3);
        }
        if (TextUtils.isEmpty(str)) {
            str5 = "";
        } else {
            String host2 = Uri.parse(str).getHost();
            str5 = host2 != null ? host2.toLowerCase(Locale.ROOT) : "";
            if (!TextUtils.isEmpty(str5)) {
                str7 = d43.m4598(str5);
            }
        }
        boolean z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Pattern pattern = e.f4761;
        if (bool8 != null && bool8.booleanValue()) {
            u02Var2 = u02.loadUrl;
        } else if (bool4 != null && bool4.booleanValue()) {
            u02Var2 = u02.popup;
        } else if (bool5 != null && bool5.booleanValue()) {
            u02Var2 = u02.newTab;
        } else if (bool6 != null && bool6.booleanValue()) {
            u02Var2 = u02.download;
        } else if (bool7 == null || !bool7.booleanValue()) {
            if (bool == null || !bool.booleanValue()) {
                if (bool2 == null || !bool2.booleanValue()) {
                    if (bool3 == null || !bool3.booleanValue()) {
                        if (map != null) {
                            String str8 = null;
                            for (Map.Entry entry : map.entrySet()) {
                                if (!RequestedWithHeaderPolicy.HEADER_REQUESTED_WITH.equalsIgnoreCase((String) entry.getKey()) || !RequestedWithHeaderPolicy.HEADER_REQUESTED_WITH_XMLHTTPREQUEST.equalsIgnoreCase((String) entry.getValue())) {
                                    if ("Sec-Fetch-Dest".equalsIgnoreCase((String) entry.getKey())) {
                                        str8 = (String) entry.getValue();
                                    }
                                }
                            }
                            if (str8 != null) {
                                String lowerCase = str8.trim().toLowerCase(Locale.ROOT);
                                lowerCase.getClass();
                                switch (lowerCase.hashCode()) {
                                    case -1725842220:
                                        break;
                                    case -1191214428:
                                        break;
                                    case -1040089485:
                                        break;
                                    case -1023368385:
                                        break;
                                    case -934521548:
                                        if (lowerCase.equals("report")) {
                                            u02Var2 = u02.csp_report;
                                            break;
                                        }
                                        break;
                                    case -907685685:
                                        break;
                                    case -782085250:
                                        break;
                                    case -13934557:
                                        break;
                                    case 3148879:
                                        break;
                                    case 3271912:
                                        break;
                                    case 3556653:
                                        break;
                                    case 3688899:
                                        if (lowerCase.equals("xslt")) {
                                            u02Var2 = u02.xslt;
                                            break;
                                        }
                                        break;
                                    case 93166550:
                                        break;
                                    case 96620249:
                                        break;
                                    case 96634189:
                                        break;
                                    case 97692013:
                                        break;
                                    case 100313435:
                                        break;
                                    case 109780401:
                                        break;
                                    case 110621003:
                                        if (lowerCase.equals("track")) {
                                            u02Var2 = u02.texttrack;
                                            break;
                                        }
                                        break;
                                    case 112202875:
                                        break;
                                    case 130625071:
                                        if (lowerCase.equals("manifest")) {
                                            u02Var2 = u02.manifest;
                                            break;
                                        }
                                        break;
                                    case 483899212:
                                        break;
                                    case 618761978:
                                        break;
                                    case 861720859:
                                        break;
                                    case 1365485586:
                                        break;
                                }
                            }
                        }
                        if (u02Var2 != u02.script && u02Var2 != u02.stylesheet) {
                            if (str2.length() > 5 && str2.substring(0, 5).equalsIgnoreCase("data:")) {
                                z = true;
                            }
                            if (z) {
                                int i3 = 5;
                                while (true) {
                                    if (i3 < str2.length()) {
                                        char charAt = str2.charAt(i3);
                                        if (d43.m4701(charAt) || d43.m4713(charAt) || charAt == '.' || charAt == '/' || charAt == '+' || charAt == '-') {
                                            i3++;
                                        } else if (i3 > 6) {
                                            str6 = str2.substring(5, i3).toLowerCase(Locale.ROOT);
                                            if (!str6.startsWith("image/")) {
                                                if (!str6.startsWith("audio/")) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            str6 = null;
                            String m4536 = d43.m4536(z ? "https://apps2sd.info/test" : str2, null, str6, null);
                            if (!TextUtils.isEmpty(m4536) && (lastIndexOf = m4536.lastIndexOf(46)) != -1) {
                                String lowerCase2 = m4536.substring(lastIndexOf + 1).toLowerCase(Locale.ROOT);
                                if (!TextUtils.isEmpty(lowerCase2)) {
                                    if (!lowerCase2.equals("js") && !lowerCase2.equals("mjs")) {
                                        if (!lowerCase2.equals("css")) {
                                            if (!lowerCase2.equals("ttf") && !lowerCase2.equals("woff") && !lowerCase2.equals("woff2") && !lowerCase2.equals("otf") && !lowerCase2.equals("eot")) {
                                                if (!d43.f4066.contains(lowerCase2)) {
                                                    if (!d43.f4067.contains(lowerCase2)) {
                                                    }
                                                    atomicBoolean.set(true);
                                                    u02Var2 = u02.media;
                                                }
                                                u02Var2 = u02.image;
                                            }
                                            u02Var2 = u02.font;
                                        }
                                        u02Var2 = u02.stylesheet;
                                    }
                                    u02Var2 = u02.script;
                                }
                            }
                            u02Var2 = u02.other;
                        }
                    }
                    u02Var2 = u02.xhr;
                    break;
                }
                u02Var2 = u02.sub_frame;
            }
            u02Var2 = u02.document;
        } else {
            u02Var2 = u02.websocket;
        }
        return new a52(i2, u02Var2, str4, str3, str2, str7, str5, str, atomicBoolean.get());
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final boolean m3333() {
        u02 u02Var = this.f2541;
        return u02Var == u02.sub_frame || u02Var == u02.subFrame;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final a52 m3334(u02 u02Var) {
        if (u02Var == u02.script || u02Var == u02.stylesheet) {
            return new a52(this, u02Var);
        }
        jk.m6316("Expected a script or stylesheet resource type");
        return null;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final String m3335(Context context) {
        int i2;
        int ordinal = this.f2541.ordinal();
        if (ordinal == 0) {
            i2 = R.string.action_webpage;
        } else if (ordinal == 7) {
            i2 = this.f2538 ? R.string.audio : R.string.video;
        } else if (ordinal == 30) {
            i2 = R.string.cosmetic_filter;
        } else if (ordinal == 2) {
            i2 = R.string.font;
        } else if (ordinal == 3) {
            i2 = R.string.image;
        } else if (ordinal == 10) {
            i2 = R.string.js;
        } else if (ordinal != 11) {
            switch (ordinal) {
                case 13:
                    i2 = R.string.iframe;
                    break;
                case 14:
                    i2 = R.string.websocket;
                    break;
                case 15:
                    i2 = R.string.ajax;
                    break;
                default:
                    switch (ordinal) {
                        case 17:
                            i2 = R.string.popup;
                            break;
                        case 18:
                            i2 = R.string.action_new_tab;
                            break;
                        case 19:
                            i2 = R.string.action_download;
                            break;
                        case 20:
                            i2 = R.string.load_url;
                            break;
                        default:
                            i2 = R.string.unknown;
                            break;
                    }
            }
        } else {
            i2 = R.string.css;
        }
        return context.getString(i2);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String m3336() {
        int ordinal = this.f2541.ordinal();
        if (ordinal == 0) {
            return "document";
        }
        if (ordinal == 7) {
            return "media";
        }
        if (ordinal == 2) {
            return "font";
        }
        if (ordinal == 3) {
            return "image";
        }
        if (ordinal == 10) {
            return "script";
        }
        if (ordinal == 11) {
            return "stylesheet";
        }
        switch (ordinal) {
            case 13:
                return "subdocument";
            case 14:
                return "websocket";
            case 15:
                return "xhr";
            default:
                switch (ordinal) {
                    case 17:
                        return "popup";
                    case 18:
                        return "newtab";
                    case 19:
                        return "download";
                    case 20:
                        return "loadurl";
                    default:
                        return "other";
                }
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int[] m3337() {
        int[] iArr = this.f2545;
        if (iArr != null) {
            return iArr;
        }
        gb gbVar = new gb(7, false);
        int[] iArr2 = this.f2531;
        if (iArr2 != null) {
            for (int i2 : iArr2) {
                gbVar.m5505(i2);
            }
        }
        gbVar.m5505(this.f2541.f14362);
        e.m5008(this.f2537, gbVar);
        int[] copyOfRange = Arrays.copyOfRange((int[]) gbVar.f6062, 0, gbVar.f6061);
        this.f2545 = copyOfRange;
        return copyOfRange;
    }
}
