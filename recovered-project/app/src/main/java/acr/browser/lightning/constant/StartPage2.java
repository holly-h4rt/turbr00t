package acr.browser.lightning.constant;

import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.utils.Utils;
import acr.browser.lightning.view.LightningView;
import android.app.Application;
import android.text.TextUtils;
import com.turbr00t.idm.R;
import i.d43;
import i.d5;
import i.ox0;
import i.vs1;
import i.xg0;
import java.io.Closeable;
import java.io.File;
import java.io.FileWriter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class StartPage2 extends xg0 {
    private static final String END = "\" + encodeURIComponent(document.getElementById(\"search_input\").value);document.getElementById(\"search_input\").value = \"\";}return false;}</script></body></html>";
    public static final String FILENAME = "homepage.html";
    private static final String HEAD_1 = "<!DOCTYPE html><html xmlns=\"http://www.w3.org/1999/xhtml\"><head><meta content=\"en-us\" http-equiv=\"Content-Language\" /><meta content=\"text/html; charset=utf-8\" http-equiv=\"Content-Type\" /><meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no\"><title>";
    private static final String HEAD_2 = "</title></head><style>body{background:#ffffff;text-align:center;margin:0px;}#search_input{height:40px; width:100%%;outline:none;border:none;font-size: 16px;background-color:transparent;}span { display: block; overflow: hidden; padding-left:15px;vertical-align:middle;}.search_bar{display:table;vertical-align:middle;width:90%%;height:40px;max-width:500px;margin:0 auto;background-color:#efefef;box-shadow:0 3px 6px rgba(0,0,0,0.25);font-family: Arial;color: #444;-moz-border-radius: 20px;-webkit-border-radius: 20px;border-radius: 20px;}#search_submit{outline:none;height:41px;float:right;color:#404040;font-size:16px;font-weight:bold;border:none; padding-right:15px;background-color:transparent;}.outer { display: table; position: absolute; height: 80%%; width: 100%%;}.middle { display: table-cell; vertical-align: middle;}.inner { margin-left: auto; margin-right: auto; margin-bottom:10%%; width: 100%%;}img.smaller{width:50%%;max-width:300px;}.box { vertical-align:middle;position:relative; display: block; margin: 10px;padding-left:10px;padding-right:10px;padding-top:5px;padding-bottom:5px; background-color:#fff;box-shadow: 0px 3px rgba( 0, 0, 0, 0.1 );font-family: Arial;color: #444;font-size: 12px;-moz-border-radius: 20px;-webkit-border-radius: 20px;border-radius: 20px;} .btn_first {-webkit-tap-highlight-color:transparent; border: none;border-radius: 20px;padding: 10px 24px 10px 5px;cursor: pointer;color: white;font-size: 18px;background-color: #43A047;box-shadow: 0 0 4px #999;outline: none;text-decoration: none;background-position: center;transition: background 0.8s;} .btn_first .first {height: 20px;width: 20px;margin: 0px 10px 0px 10px;background-size: cover;display: inline-block;vertical-align: text-bottom;background-image: url('%s');} .btn_first:hover {background: #43A047 radial-gradient(circle, transparent 1%%, #66BB6A 1%%) center/15000%%;} .btn_first:active {background-color: #43A047;background-size: 100%%;transition: background 0s;} .btn_second {-webkit-tap-highlight-color:transparent; border: none;border-radius: 20px;padding: 10px 24px 10px 5px;cursor: pointer;color: white;font-size: 18px;background-color: #2196f3;box-shadow: 0 0 4px #999;outline: none;text-decoration: none;background-position: center;transition: background 0.8s;} .btn_second .second {height: 20px;width: 20px;margin: 0px 10px 0px 10px;background-size: cover;display: inline-block;vertical-align: text-bottom;background-image: url('%s');} .btn_second:hover {background: #2196f3 radial-gradient(circle, transparent 1%%, #47a7f5 1%%) center/15000%%;} .btn_second:active {background-color: #2196f3;background-size: 100%%;transition: background 0s;}@media (max-height:500px){.outer{height:100%%;}.inner{margin-bottom:34vh;}.inner br{display:none;}img.smaller{display:block;margin:0 auto 4vh;max-height:30vh;object-fit:contain;}}@media (max-height:140px){.inner{margin-bottom:0;}img.smaller{display:none;}}@media (max-height:50px){.search_bar,#search_input,#search_submit{height:80vh;}}</style><body> <div class=\"outer\"><div class=\"middle\"><div class=\"inner\"><img class=\"smaller\" src=\"";
    private static final String MIDDLE_1 = "\" ></br></br><form onsubmit=\"return search(event)\" class=\"search_bar\" autocomplete=\"off\"><input type=\"submit\" id=\"search_submit\" value=\"";
    private static final String MIDDLE_2 = "\" ><span><input class=\"search\" type=\"text\" value=\"\" id=\"search_input\" ></span></form></br></br>";
    private static final String MIDDLE_3 = "<a class='btn_second' href='";
    private static final String MIDDLE_3_1 = "<a class='btn_first' href='";
    private static final String MIDDLE_4 = "'><i class='second'></i>";
    private static final String MIDDLE_4_1 = "'><i class='first'></i>";
    private static final String MIDDLE_5 = "</a>";
    private static final String MIDDLE_6 = "</div></div></div><script type=\"text/javascript\">function search(e){ e.preventDefault(); if(document.getElementById(\"search_input\").value != \"\"){window.location.href = \"";
    private final String gameText;
    private final Application mApp;
    private final boolean mIncognito;
    private final boolean mReload;
    private String mStartpageUrl;
    private final WeakReference<LightningView> mTabReference;
    private final String mTitle;
    private final String quizText;
    private final String searchHint;

    public StartPage2(LightningView lightningView, Application application, boolean z) {
        BrowserApp.getAppComponent().inject(this);
        this.mTitle = lightningView.getAppActivity().getString(R.string.home);
        this.mApp = application;
        this.mReload = z;
        this.mIncognito = lightningView.isIncognito();
        this.mTabReference = new WeakReference<>(lightningView);
        this.searchHint = lightningView.getAppActivity().getString(R.string.search_hint);
        this.quizText = lightningView.getAppActivity().getString(R.string.play_quiz);
        this.gameText = lightningView.getAppActivity().getString(R.string.play_games);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:1|(4:3|4|5|(30:9|(1:11)(1:181)|12|(2:15|13)|16|17|(3:19|(2:21|(26:24|25|(1:27)(1:178)|28|(7:166|167|(1:169)(1:176)|170|171|172|173)|30|31|(3:33|(1:35)(2:37|(1:39)(1:40))|36)|41|(4:43|44|45|(26:49|(1:51)(1:161)|52|(2:55|53)|56|57|(3:59|(5:61|62|63|64|(22:67|68|(1:70)(1:154)|71|(8:135|136|137|(2:149|150)(1:139)|140|141|142|143)|73|74|75|(3:77|(1:79)(2:81|(1:83)(1:84))|80)|85|(2:87|88)(1:132)|90|(10:92|(1:94)|96|97|98|99|100|101|102|103)(8:(1:118)|97|98|99|100|101|102|103)|95|96|97|98|99|100|101|102|103)(1:66))|158)(1:160)|159|(0)|73|74|75|(0)|85|(0)(0)|90|(0)(0)|95|96|97|98|99|100|101|102|103))|163|156|(0)|85|(0)(0)|90|(0)(0)|95|96|97|98|99|100|101|102|103)(1:23))|179)|180|(0)|30|31|(0)|41|(0)|163|156|(0)|85|(0)(0)|90|(0)(0)|95|96|97|98|99|100|101|102|103))|183|31|(0)|41|(0)|163|156|(0)|85|(0)(0)|90|(0)(0)|95|96|97|98|99|100|101|102|103|(1:(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(26:49|(1:51)(1:161)|52|(2:55|53)|56|57|(3:59|(5:61|62|63|64|(22:67|68|(1:70)(1:154)|71|(8:135|136|137|(2:149|150)(1:139)|140|141|142|143)|73|74|75|(3:77|(1:79)(2:81|(1:83)(1:84))|80)|85|(2:87|88)(1:132)|90|(10:92|(1:94)|96|97|98|99|100|101|102|103)(8:(1:118)|97|98|99|100|101|102|103)|95|96|97|98|99|100|101|102|103)(1:66))|158)(1:160)|159|(0)|73|74|75|(0)|85|(0)(0)|90|(0)(0)|95|96|97|98|99|100|101|102|103) */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0309, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0310, code lost:
    
        r0.printStackTrace();
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x030e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x030f, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x030b, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x030c, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02b3  */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r3v61 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String getHomepage() {
        d5 d5Var;
        Application application;
        boolean z;
        d5 d5Var2;
        int m7910;
        String str;
        ?? r3;
        String str2;
        String str3;
        String str4;
        String replaceFirst;
        String[][] strArr;
        char c;
        char c2;
        String str5;
        char c3;
        d5 d5Var3;
        String str6;
        String valueOf;
        String replaceFirst2;
        String[][] strArr2;
        String str7;
        Application application2 = this.mApp;
        char c4 = 2;
        boolean z2 = false;
        try {
            if (d43.m4283(application2)) {
                ox0 m4567 = d43.m4567(application2);
                m4567.getClass();
                try {
                    strArr2 = m4567.f11051;
                } catch (Throwable unused) {
                }
                if (strArr2 != null && strArr2.length != 0) {
                    List<String> arrayList = TextUtils.isEmpty(m4567.f11054) ? new ArrayList(0) : Arrays.asList(m4567.f11054.split("`"));
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    for (String str8 : arrayList) {
                        linkedHashSet.remove(str8);
                        linkedHashSet.add(str8);
                    }
                    String[][] strArr3 = m4567.f11051;
                    if (strArr3.length > 1) {
                        for (String[] strArr4 : strArr3) {
                            str7 = String.valueOf(strArr4[0].toLowerCase(Locale.ROOT).hashCode());
                            if (!linkedHashSet.contains(str7)) {
                                d5Var = new d5(strArr4[0], strArr4[1], m4567.m7896(strArr4[2], strArr4.length > 3 ? strArr4[3] : null));
                                if (d5Var == null) {
                                    try {
                                        linkedHashSet.clear();
                                        String[] strArr5 = m4567.f11051[0];
                                        d5 d5Var4 = new d5(strArr5[0], strArr5[1], m4567.m7896(strArr5[2], strArr5.length > 3 ? strArr5[3] : null));
                                        try {
                                            str7 = String.valueOf(strArr5[0].toLowerCase(Locale.ROOT).hashCode());
                                            d5Var = d5Var4;
                                        } catch (Throwable unused2) {
                                            d5Var = d5Var4;
                                        }
                                    } catch (Throwable unused3) {
                                    }
                                }
                                linkedHashSet.add(str7);
                                m4567.f11054 = TextUtils.join("`", linkedHashSet);
                                d43.m4566(d43.f4112).m7590("faurlshs", m4567.f11054);
                                if (d5Var != null) {
                                    boolean m4238 = d43.m4238("https://", d5Var.f4222);
                                    String str9 = d5Var.f4222;
                                    if (m4238) {
                                        replaceFirst2 = str9.replaceFirst("(?i)https", "firsts");
                                    } else if (d43.m4238("http://", str9)) {
                                        replaceFirst2 = d5Var.f4222.replaceFirst("(?i)http", "first");
                                    } else {
                                        d5Var = null;
                                    }
                                    d5Var.f4222 = replaceFirst2;
                                }
                                application = this.mApp;
                                if (d43.m4283(application)) {
                                    ox0 m45672 = d43.m4567(application);
                                    m45672.getClass();
                                    try {
                                        strArr = m45672.f10977;
                                    } catch (Throwable unused4) {
                                    }
                                    if (strArr != null && strArr.length != 0) {
                                        List<String> arrayList2 = TextUtils.isEmpty(m45672.f10976) ? new ArrayList(0) : Arrays.asList(m45672.f10976.split("`"));
                                        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                                        for (String str10 : arrayList2) {
                                            linkedHashSet2.remove(str10);
                                            linkedHashSet2.add(str10);
                                        }
                                        String[][] strArr6 = m45672.f10977;
                                        if (strArr6.length > 1) {
                                            int length = strArr6.length;
                                            c = 1;
                                            int i2 = 0;
                                            while (i2 < length) {
                                                c2 = c4;
                                                String[] strArr7 = strArr6[i2];
                                                z = z2;
                                                try {
                                                    valueOf = String.valueOf(strArr7[z == true ? 1 : 0].toLowerCase(Locale.ROOT).hashCode());
                                                } catch (Throwable unused5) {
                                                }
                                                if (!linkedHashSet2.contains(valueOf)) {
                                                    str5 = valueOf;
                                                    d5Var2 = new d5(strArr7[z == true ? 1 : 0], strArr7[1], m45672.m7896(strArr7[c2], strArr7.length > 3 ? strArr7[3] : null));
                                                    c3 = c;
                                                    z = z;
                                                    if (d5Var2 == null) {
                                                        try {
                                                            linkedHashSet2.clear();
                                                            String[] strArr8 = m45672.f10977[z];
                                                            String str11 = strArr8[z];
                                                            String str12 = strArr8[c3];
                                                            String str13 = strArr8[c2];
                                                            d5Var3 = d5Var2;
                                                            if (strArr8.length > 3) {
                                                                try {
                                                                    str6 = strArr8[3];
                                                                } catch (Throwable unused6) {
                                                                    d5Var2 = d5Var3;
                                                                    if (d5Var2 != null) {
                                                                    }
                                                                    StringBuilder sb = new StringBuilder(HEAD_1);
                                                                    sb.append(this.mTitle);
                                                                    Locale locale = Locale.ROOT;
                                                                    sb.append(vs1.m9730("</title></head><style>body{background:#ffffff;text-align:center;margin:0px;}#search_input{height:40px; width:100%;outline:none;border:none;font-size: 16px;background-color:transparent;}span { display: block; overflow: hidden; padding-left:15px;vertical-align:middle;}.search_bar{display:table;vertical-align:middle;width:90%;height:40px;max-width:500px;margin:0 auto;background-color:#efefef;box-shadow:0 3px 6px rgba(0,0,0,0.25);font-family: Arial;color: #444;-moz-border-radius: 20px;-webkit-border-radius: 20px;border-radius: 20px;}#search_submit{outline:none;height:41px;float:right;color:#404040;font-size:16px;font-weight:bold;border:none; padding-right:15px;background-color:transparent;}.outer { display: table; position: absolute; height: 80%; width: 100%;}.middle { display: table-cell; vertical-align: middle;}.inner { margin-left: auto; margin-right: auto; margin-bottom:10%; width: 100%;}img.smaller{width:50%;max-width:300px;}.box { vertical-align:middle;position:relative; display: block; margin: 10px;padding-left:10px;padding-right:10px;padding-top:5px;padding-bottom:5px; background-color:#fff;box-shadow: 0px 3px rgba( 0, 0, 0, 0.1 );font-family: Arial;color: #444;font-size: 12px;-moz-border-radius: 20px;-webkit-border-radius: 20px;border-radius: 20px;} .btn_first {-webkit-tap-highlight-color:transparent; border: none;border-radius: 20px;padding: 10px 24px 10px 5px;cursor: pointer;color: white;font-size: 18px;background-color: #43A047;box-shadow: 0 0 4px #999;outline: none;text-decoration: none;background-position: center;transition: background 0.8s;} .btn_first .first {height: 20px;width: 20px;margin: 0px 10px 0px 10px;background-size: cover;display: inline-block;vertical-align: text-bottom;background-image: url('", getIconCss(d5Var), "');} .btn_first:hover {background: #43A047 radial-gradient(circle, transparent 1%, #66BB6A 1%) center/15000%;} .btn_first:active {background-color: #43A047;background-size: 100%;transition: background 0s;} .btn_second {-webkit-tap-highlight-color:transparent; border: none;border-radius: 20px;padding: 10px 24px 10px 5px;cursor: pointer;color: white;font-size: 18px;background-color: #2196f3;box-shadow: 0 0 4px #999;outline: none;text-decoration: none;background-position: center;transition: background 0.8s;} .btn_second .second {height: 20px;width: 20px;margin: 0px 10px 0px 10px;background-size: cover;display: inline-block;vertical-align: text-bottom;background-image: url('", getIconCss(d5Var2), "');} .btn_second:hover {background: #2196f3 radial-gradient(circle, transparent 1%, #47a7f5 1%) center/15000%;} .btn_second:active {background-color: #2196f3;background-size: 100%;transition: background 0s;}@media (max-height:500px){.outer{height:100%;}.inner{margin-bottom:34vh;}.inner br{display:none;}img.smaller{display:block;margin:0 auto 4vh;max-height:30vh;object-fit:contain;}}@media (max-height:140px){.inner{margin-bottom:0;}img.smaller{display:none;}}@media (max-height:50px){.search_bar,#search_input,#search_submit{height:80vh;}}</style><body> <div class=\"outer\"><div class=\"middle\"><div class=\"inner\"><img class=\"smaller\" src=\""));
                                                                    m7910 = d43.m4567(this.mApp).m7910(this.mIncognito);
                                                                    if (m7910 == 0) {
                                                                    }
                                                                    sb.append(str);
                                                                    sb.append(MIDDLE_1);
                                                                    sb.append(this.searchHint);
                                                                    sb.append(MIDDLE_2);
                                                                    if (d5Var != null) {
                                                                    }
                                                                    sb.append(str3);
                                                                    sb.append(d5Var2.f4222);
                                                                    sb.append(MIDDLE_4);
                                                                    str2 = getTitle(d5Var2);
                                                                    sb.append(str2);
                                                                    sb.append(MIDDLE_5);
                                                                    vs1.m9756(sb, MIDDLE_6, r3, END);
                                                                    File createStartPageFile = StartPageHelper.createStartPageFile(this.mApp, this.mIncognito);
                                                                    FileWriter fileWriter = new FileWriter(createStartPageFile, z);
                                                                    fileWriter.write(sb.toString());
                                                                    r3 = fileWriter;
                                                                    Utils.close((Closeable) r3);
                                                                    return "file://" + createStartPageFile;
                                                                }
                                                            } else {
                                                                str6 = null;
                                                            }
                                                            d5 d5Var5 = new d5(str11, str12, m45672.m7896(str13, str6));
                                                            try {
                                                                str5 = String.valueOf(strArr8[z].toLowerCase(Locale.ROOT).hashCode());
                                                                d5Var2 = d5Var5;
                                                            } catch (Throwable unused7) {
                                                                d5Var2 = d5Var5;
                                                            }
                                                        } catch (Throwable unused8) {
                                                            d5Var3 = d5Var2;
                                                        }
                                                    }
                                                    linkedHashSet2.add(str5);
                                                    m45672.f10976 = TextUtils.join("`", linkedHashSet2);
                                                    d43.m4566(d43.f4112).m7590("saurlshs", m45672.f10976);
                                                    if (d5Var2 != null) {
                                                        boolean m42382 = d43.m4238("https://", d5Var2.f4222);
                                                        String str14 = d5Var2.f4222;
                                                        if (m42382) {
                                                            replaceFirst = str14.replaceFirst("(?i)https", "seconds");
                                                        } else if (d43.m4238("http://", str14)) {
                                                            replaceFirst = d5Var2.f4222.replaceFirst("(?i)http", "second");
                                                        } else {
                                                            d5Var2 = null;
                                                        }
                                                        d5Var2.f4222 = replaceFirst;
                                                    }
                                                    StringBuilder sb2 = new StringBuilder(HEAD_1);
                                                    sb2.append(this.mTitle);
                                                    Locale locale2 = Locale.ROOT;
                                                    sb2.append(vs1.m9730("</title></head><style>body{background:#ffffff;text-align:center;margin:0px;}#search_input{height:40px; width:100%;outline:none;border:none;font-size: 16px;background-color:transparent;}span { display: block; overflow: hidden; padding-left:15px;vertical-align:middle;}.search_bar{display:table;vertical-align:middle;width:90%;height:40px;max-width:500px;margin:0 auto;background-color:#efefef;box-shadow:0 3px 6px rgba(0,0,0,0.25);font-family: Arial;color: #444;-moz-border-radius: 20px;-webkit-border-radius: 20px;border-radius: 20px;}#search_submit{outline:none;height:41px;float:right;color:#404040;font-size:16px;font-weight:bold;border:none; padding-right:15px;background-color:transparent;}.outer { display: table; position: absolute; height: 80%; width: 100%;}.middle { display: table-cell; vertical-align: middle;}.inner { margin-left: auto; margin-right: auto; margin-bottom:10%; width: 100%;}img.smaller{width:50%;max-width:300px;}.box { vertical-align:middle;position:relative; display: block; margin: 10px;padding-left:10px;padding-right:10px;padding-top:5px;padding-bottom:5px; background-color:#fff;box-shadow: 0px 3px rgba( 0, 0, 0, 0.1 );font-family: Arial;color: #444;font-size: 12px;-moz-border-radius: 20px;-webkit-border-radius: 20px;border-radius: 20px;} .btn_first {-webkit-tap-highlight-color:transparent; border: none;border-radius: 20px;padding: 10px 24px 10px 5px;cursor: pointer;color: white;font-size: 18px;background-color: #43A047;box-shadow: 0 0 4px #999;outline: none;text-decoration: none;background-position: center;transition: background 0.8s;} .btn_first .first {height: 20px;width: 20px;margin: 0px 10px 0px 10px;background-size: cover;display: inline-block;vertical-align: text-bottom;background-image: url('", getIconCss(d5Var), "');} .btn_first:hover {background: #43A047 radial-gradient(circle, transparent 1%, #66BB6A 1%) center/15000%;} .btn_first:active {background-color: #43A047;background-size: 100%;transition: background 0s;} .btn_second {-webkit-tap-highlight-color:transparent; border: none;border-radius: 20px;padding: 10px 24px 10px 5px;cursor: pointer;color: white;font-size: 18px;background-color: #2196f3;box-shadow: 0 0 4px #999;outline: none;text-decoration: none;background-position: center;transition: background 0.8s;} .btn_second .second {height: 20px;width: 20px;margin: 0px 10px 0px 10px;background-size: cover;display: inline-block;vertical-align: text-bottom;background-image: url('", getIconCss(d5Var2), "');} .btn_second:hover {background: #2196f3 radial-gradient(circle, transparent 1%, #47a7f5 1%) center/15000%;} .btn_second:active {background-color: #2196f3;background-size: 100%;transition: background 0s;}@media (max-height:500px){.outer{height:100%;}.inner{margin-bottom:34vh;}.inner br{display:none;}img.smaller{display:block;margin:0 auto 4vh;max-height:30vh;object-fit:contain;}}@media (max-height:140px){.inner{margin-bottom:0;}img.smaller{display:none;}}@media (max-height:50px){.search_bar,#search_input,#search_submit{height:80vh;}}</style><body> <div class=\"outer\"><div class=\"middle\"><div class=\"inner\"><img class=\"smaller\" src=\""));
                                                    m7910 = d43.m4567(this.mApp).m7910(this.mIncognito);
                                                    if (m7910 == 0) {
                                                        str = "file:///android_asset/startpage.png";
                                                        switch (m7910) {
                                                            case 3:
                                                                str = "file:///android_asset/bing.png";
                                                                r3 = "https://www.bing.com/search?q=";
                                                                break;
                                                            case 4:
                                                                str = "file:///android_asset/yahoo.png";
                                                                r3 = "https://search.yahoo.com/search?ei=UTF-8&p=";
                                                                break;
                                                            case 5:
                                                                r3 = "https://startpage.com/do/search?language=english&query=";
                                                                break;
                                                            case 6:
                                                                r3 = "https://startpage.com/do/m/mobilesearch?language=english&query=";
                                                                break;
                                                            case 7:
                                                                str4 = "https://duckduckgo.com/?t=ddg_android&q=";
                                                                str = "file:///android_asset/duckduckgo.png";
                                                                r3 = str4;
                                                                break;
                                                            case 8:
                                                                str4 = "https://duckduckgo.com/lite/?t=ddg_android&q=";
                                                                str = "file:///android_asset/duckduckgo.png";
                                                                r3 = str4;
                                                                break;
                                                            case 9:
                                                                str = "file:///android_asset/baidu.png";
                                                                r3 = "https://www.baidu.com/s?wd=";
                                                                break;
                                                            case 10:
                                                                str = "file:///android_asset/yandex_ru.png";
                                                                r3 = "https://yandex.ru/yandsearch?lr=21411&text=";
                                                                break;
                                                            case 11:
                                                                str = "file:///android_asset/yahoo_jp.png";
                                                                r3 = "https://search.yahoo.co.jp/search?ei=UTF-8&p=";
                                                                break;
                                                            case 12:
                                                                str = "file:///android_asset/aol.png";
                                                                r3 = "https://search.aol.com/aol/search?q=";
                                                                break;
                                                            case 13:
                                                                str = "file:///android_asset/brave.png";
                                                                r3 = "https://search.brave.com/search?source=web&q=";
                                                                break;
                                                            case 14:
                                                                str = "file:///android_asset/yandex.png";
                                                                r3 = "https://yandex.com/search/?text=";
                                                                break;
                                                            default:
                                                                str = "file:///android_asset/google.png";
                                                                r3 = "https://www.google.com/search?client=ddg_android&ie=UTF-8&oe=UTF-8&q=";
                                                                break;
                                                        }
                                                    } else {
                                                        str = "file:///android_asset/lightning.png";
                                                        r3 = d43.m4567(this.mApp).m7913(this.mIncognito);
                                                    }
                                                    sb2.append(str);
                                                    sb2.append(MIDDLE_1);
                                                    sb2.append(this.searchHint);
                                                    sb2.append(MIDDLE_2);
                                                    if (d5Var != null) {
                                                        str3 = d5Var2 != null ? MIDDLE_3 : "</a><div style='margin-top:30px;'></div><a class='btn_second' href='";
                                                        vs1.m9756(sb2, MIDDLE_6, r3, END);
                                                        File createStartPageFile2 = StartPageHelper.createStartPageFile(this.mApp, this.mIncognito);
                                                        FileWriter fileWriter2 = new FileWriter(createStartPageFile2, z);
                                                        fileWriter2.write(sb2.toString());
                                                        r3 = fileWriter2;
                                                        Utils.close((Closeable) r3);
                                                        return "file://" + createStartPageFile2;
                                                    }
                                                    sb2.append(MIDDLE_3_1);
                                                    sb2.append(d5Var.f4222);
                                                    sb2.append(MIDDLE_4_1);
                                                    str2 = getTitle(d5Var);
                                                    if (d5Var2 != null) {
                                                        sb2.append(str2);
                                                    }
                                                    sb2.append(str2);
                                                    sb2.append(MIDDLE_5);
                                                    vs1.m9756(sb2, MIDDLE_6, r3, END);
                                                    File createStartPageFile22 = StartPageHelper.createStartPageFile(this.mApp, this.mIncognito);
                                                    FileWriter fileWriter22 = new FileWriter(createStartPageFile22, z);
                                                    fileWriter22.write(sb2.toString());
                                                    r3 = fileWriter22;
                                                    Utils.close((Closeable) r3);
                                                    return "file://" + createStartPageFile22;
                                                    sb2.append(str3);
                                                    sb2.append(d5Var2.f4222);
                                                    sb2.append(MIDDLE_4);
                                                    str2 = getTitle(d5Var2);
                                                    sb2.append(str2);
                                                    sb2.append(MIDDLE_5);
                                                    vs1.m9756(sb2, MIDDLE_6, r3, END);
                                                    File createStartPageFile222 = StartPageHelper.createStartPageFile(this.mApp, this.mIncognito);
                                                    FileWriter fileWriter222 = new FileWriter(createStartPageFile222, z);
                                                    fileWriter222.write(sb2.toString());
                                                    r3 = fileWriter222;
                                                    Utils.close((Closeable) r3);
                                                    return "file://" + createStartPageFile222;
                                                }
                                                i2++;
                                                c4 = c2;
                                                z2 = z == true ? 1 : 0;
                                            }
                                        } else {
                                            c = 1;
                                        }
                                        c2 = c4;
                                        z = z2;
                                        str5 = "";
                                        d5Var2 = null;
                                        c3 = c;
                                        if (d5Var2 == null) {
                                        }
                                        linkedHashSet2.add(str5);
                                        m45672.f10976 = TextUtils.join("`", linkedHashSet2);
                                        d43.m4566(d43.f4112).m7590("saurlshs", m45672.f10976);
                                        if (d5Var2 != null) {
                                        }
                                        StringBuilder sb22 = new StringBuilder(HEAD_1);
                                        sb22.append(this.mTitle);
                                        Locale locale22 = Locale.ROOT;
                                        sb22.append(vs1.m9730("</title></head><style>body{background:#ffffff;text-align:center;margin:0px;}#search_input{height:40px; width:100%;outline:none;border:none;font-size: 16px;background-color:transparent;}span { display: block; overflow: hidden; padding-left:15px;vertical-align:middle;}.search_bar{display:table;vertical-align:middle;width:90%;height:40px;max-width:500px;margin:0 auto;background-color:#efefef;box-shadow:0 3px 6px rgba(0,0,0,0.25);font-family: Arial;color: #444;-moz-border-radius: 20px;-webkit-border-radius: 20px;border-radius: 20px;}#search_submit{outline:none;height:41px;float:right;color:#404040;font-size:16px;font-weight:bold;border:none; padding-right:15px;background-color:transparent;}.outer { display: table; position: absolute; height: 80%; width: 100%;}.middle { display: table-cell; vertical-align: middle;}.inner { margin-left: auto; margin-right: auto; margin-bottom:10%; width: 100%;}img.smaller{width:50%;max-width:300px;}.box { vertical-align:middle;position:relative; display: block; margin: 10px;padding-left:10px;padding-right:10px;padding-top:5px;padding-bottom:5px; background-color:#fff;box-shadow: 0px 3px rgba( 0, 0, 0, 0.1 );font-family: Arial;color: #444;font-size: 12px;-moz-border-radius: 20px;-webkit-border-radius: 20px;border-radius: 20px;} .btn_first {-webkit-tap-highlight-color:transparent; border: none;border-radius: 20px;padding: 10px 24px 10px 5px;cursor: pointer;color: white;font-size: 18px;background-color: #43A047;box-shadow: 0 0 4px #999;outline: none;text-decoration: none;background-position: center;transition: background 0.8s;} .btn_first .first {height: 20px;width: 20px;margin: 0px 10px 0px 10px;background-size: cover;display: inline-block;vertical-align: text-bottom;background-image: url('", getIconCss(d5Var), "');} .btn_first:hover {background: #43A047 radial-gradient(circle, transparent 1%, #66BB6A 1%) center/15000%;} .btn_first:active {background-color: #43A047;background-size: 100%;transition: background 0s;} .btn_second {-webkit-tap-highlight-color:transparent; border: none;border-radius: 20px;padding: 10px 24px 10px 5px;cursor: pointer;color: white;font-size: 18px;background-color: #2196f3;box-shadow: 0 0 4px #999;outline: none;text-decoration: none;background-position: center;transition: background 0.8s;} .btn_second .second {height: 20px;width: 20px;margin: 0px 10px 0px 10px;background-size: cover;display: inline-block;vertical-align: text-bottom;background-image: url('", getIconCss(d5Var2), "');} .btn_second:hover {background: #2196f3 radial-gradient(circle, transparent 1%, #47a7f5 1%) center/15000%;} .btn_second:active {background-color: #2196f3;background-size: 100%;transition: background 0s;}@media (max-height:500px){.outer{height:100%;}.inner{margin-bottom:34vh;}.inner br{display:none;}img.smaller{display:block;margin:0 auto 4vh;max-height:30vh;object-fit:contain;}}@media (max-height:140px){.inner{margin-bottom:0;}img.smaller{display:none;}}@media (max-height:50px){.search_bar,#search_input,#search_submit{height:80vh;}}</style><body> <div class=\"outer\"><div class=\"middle\"><div class=\"inner\"><img class=\"smaller\" src=\""));
                                        m7910 = d43.m4567(this.mApp).m7910(this.mIncognito);
                                        if (m7910 == 0) {
                                        }
                                        sb22.append(str);
                                        sb22.append(MIDDLE_1);
                                        sb22.append(this.searchHint);
                                        sb22.append(MIDDLE_2);
                                        if (d5Var != null) {
                                        }
                                        sb22.append(str3);
                                        sb22.append(d5Var2.f4222);
                                        sb22.append(MIDDLE_4);
                                        str2 = getTitle(d5Var2);
                                        sb22.append(str2);
                                        sb22.append(MIDDLE_5);
                                        vs1.m9756(sb22, MIDDLE_6, r3, END);
                                        File createStartPageFile2222 = StartPageHelper.createStartPageFile(this.mApp, this.mIncognito);
                                        FileWriter fileWriter2222 = new FileWriter(createStartPageFile2222, z);
                                        fileWriter2222.write(sb22.toString());
                                        r3 = fileWriter2222;
                                        Utils.close((Closeable) r3);
                                        return "file://" + createStartPageFile2222;
                                    }
                                }
                                z = z2;
                                d5Var2 = null;
                                if (d5Var2 != null) {
                                }
                                StringBuilder sb222 = new StringBuilder(HEAD_1);
                                sb222.append(this.mTitle);
                                Locale locale222 = Locale.ROOT;
                                sb222.append(vs1.m9730("</title></head><style>body{background:#ffffff;text-align:center;margin:0px;}#search_input{height:40px; width:100%;outline:none;border:none;font-size: 16px;background-color:transparent;}span { display: block; overflow: hidden; padding-left:15px;vertical-align:middle;}.search_bar{display:table;vertical-align:middle;width:90%;height:40px;max-width:500px;margin:0 auto;background-color:#efefef;box-shadow:0 3px 6px rgba(0,0,0,0.25);font-family: Arial;color: #444;-moz-border-radius: 20px;-webkit-border-radius: 20px;border-radius: 20px;}#search_submit{outline:none;height:41px;float:right;color:#404040;font-size:16px;font-weight:bold;border:none; padding-right:15px;background-color:transparent;}.outer { display: table; position: absolute; height: 80%; width: 100%;}.middle { display: table-cell; vertical-align: middle;}.inner { margin-left: auto; margin-right: auto; margin-bottom:10%; width: 100%;}img.smaller{width:50%;max-width:300px;}.box { vertical-align:middle;position:relative; display: block; margin: 10px;padding-left:10px;padding-right:10px;padding-top:5px;padding-bottom:5px; background-color:#fff;box-shadow: 0px 3px rgba( 0, 0, 0, 0.1 );font-family: Arial;color: #444;font-size: 12px;-moz-border-radius: 20px;-webkit-border-radius: 20px;border-radius: 20px;} .btn_first {-webkit-tap-highlight-color:transparent; border: none;border-radius: 20px;padding: 10px 24px 10px 5px;cursor: pointer;color: white;font-size: 18px;background-color: #43A047;box-shadow: 0 0 4px #999;outline: none;text-decoration: none;background-position: center;transition: background 0.8s;} .btn_first .first {height: 20px;width: 20px;margin: 0px 10px 0px 10px;background-size: cover;display: inline-block;vertical-align: text-bottom;background-image: url('", getIconCss(d5Var), "');} .btn_first:hover {background: #43A047 radial-gradient(circle, transparent 1%, #66BB6A 1%) center/15000%;} .btn_first:active {background-color: #43A047;background-size: 100%;transition: background 0s;} .btn_second {-webkit-tap-highlight-color:transparent; border: none;border-radius: 20px;padding: 10px 24px 10px 5px;cursor: pointer;color: white;font-size: 18px;background-color: #2196f3;box-shadow: 0 0 4px #999;outline: none;text-decoration: none;background-position: center;transition: background 0.8s;} .btn_second .second {height: 20px;width: 20px;margin: 0px 10px 0px 10px;background-size: cover;display: inline-block;vertical-align: text-bottom;background-image: url('", getIconCss(d5Var2), "');} .btn_second:hover {background: #2196f3 radial-gradient(circle, transparent 1%, #47a7f5 1%) center/15000%;} .btn_second:active {background-color: #2196f3;background-size: 100%;transition: background 0s;}@media (max-height:500px){.outer{height:100%;}.inner{margin-bottom:34vh;}.inner br{display:none;}img.smaller{display:block;margin:0 auto 4vh;max-height:30vh;object-fit:contain;}}@media (max-height:140px){.inner{margin-bottom:0;}img.smaller{display:none;}}@media (max-height:50px){.search_bar,#search_input,#search_submit{height:80vh;}}</style><body> <div class=\"outer\"><div class=\"middle\"><div class=\"inner\"><img class=\"smaller\" src=\""));
                                m7910 = d43.m4567(this.mApp).m7910(this.mIncognito);
                                if (m7910 == 0) {
                                }
                                sb222.append(str);
                                sb222.append(MIDDLE_1);
                                sb222.append(this.searchHint);
                                sb222.append(MIDDLE_2);
                                if (d5Var != null) {
                                }
                                sb222.append(str3);
                                sb222.append(d5Var2.f4222);
                                sb222.append(MIDDLE_4);
                                str2 = getTitle(d5Var2);
                                sb222.append(str2);
                                sb222.append(MIDDLE_5);
                                vs1.m9756(sb222, MIDDLE_6, r3, END);
                                File createStartPageFile22222 = StartPageHelper.createStartPageFile(this.mApp, this.mIncognito);
                                FileWriter fileWriter22222 = new FileWriter(createStartPageFile22222, z);
                                fileWriter22222.write(sb222.toString());
                                r3 = fileWriter22222;
                                Utils.close((Closeable) r3);
                                return "file://" + createStartPageFile22222;
                            }
                        }
                    }
                    str7 = "";
                    d5Var = null;
                    if (d5Var == null) {
                    }
                    linkedHashSet.add(str7);
                    m4567.f11054 = TextUtils.join("`", linkedHashSet);
                    d43.m4566(d43.f4112).m7590("faurlshs", m4567.f11054);
                    if (d5Var != null) {
                    }
                    application = this.mApp;
                    if (d43.m4283(application)) {
                    }
                    z = z2;
                    d5Var2 = null;
                    if (d5Var2 != null) {
                    }
                    StringBuilder sb2222 = new StringBuilder(HEAD_1);
                    sb2222.append(this.mTitle);
                    Locale locale2222 = Locale.ROOT;
                    sb2222.append(vs1.m9730("</title></head><style>body{background:#ffffff;text-align:center;margin:0px;}#search_input{height:40px; width:100%;outline:none;border:none;font-size: 16px;background-color:transparent;}span { display: block; overflow: hidden; padding-left:15px;vertical-align:middle;}.search_bar{display:table;vertical-align:middle;width:90%;height:40px;max-width:500px;margin:0 auto;background-color:#efefef;box-shadow:0 3px 6px rgba(0,0,0,0.25);font-family: Arial;color: #444;-moz-border-radius: 20px;-webkit-border-radius: 20px;border-radius: 20px;}#search_submit{outline:none;height:41px;float:right;color:#404040;font-size:16px;font-weight:bold;border:none; padding-right:15px;background-color:transparent;}.outer { display: table; position: absolute; height: 80%; width: 100%;}.middle { display: table-cell; vertical-align: middle;}.inner { margin-left: auto; margin-right: auto; margin-bottom:10%; width: 100%;}img.smaller{width:50%;max-width:300px;}.box { vertical-align:middle;position:relative; display: block; margin: 10px;padding-left:10px;padding-right:10px;padding-top:5px;padding-bottom:5px; background-color:#fff;box-shadow: 0px 3px rgba( 0, 0, 0, 0.1 );font-family: Arial;color: #444;font-size: 12px;-moz-border-radius: 20px;-webkit-border-radius: 20px;border-radius: 20px;} .btn_first {-webkit-tap-highlight-color:transparent; border: none;border-radius: 20px;padding: 10px 24px 10px 5px;cursor: pointer;color: white;font-size: 18px;background-color: #43A047;box-shadow: 0 0 4px #999;outline: none;text-decoration: none;background-position: center;transition: background 0.8s;} .btn_first .first {height: 20px;width: 20px;margin: 0px 10px 0px 10px;background-size: cover;display: inline-block;vertical-align: text-bottom;background-image: url('", getIconCss(d5Var), "');} .btn_first:hover {background: #43A047 radial-gradient(circle, transparent 1%, #66BB6A 1%) center/15000%;} .btn_first:active {background-color: #43A047;background-size: 100%;transition: background 0s;} .btn_second {-webkit-tap-highlight-color:transparent; border: none;border-radius: 20px;padding: 10px 24px 10px 5px;cursor: pointer;color: white;font-size: 18px;background-color: #2196f3;box-shadow: 0 0 4px #999;outline: none;text-decoration: none;background-position: center;transition: background 0.8s;} .btn_second .second {height: 20px;width: 20px;margin: 0px 10px 0px 10px;background-size: cover;display: inline-block;vertical-align: text-bottom;background-image: url('", getIconCss(d5Var2), "');} .btn_second:hover {background: #2196f3 radial-gradient(circle, transparent 1%, #47a7f5 1%) center/15000%;} .btn_second:active {background-color: #2196f3;background-size: 100%;transition: background 0s;}@media (max-height:500px){.outer{height:100%;}.inner{margin-bottom:34vh;}.inner br{display:none;}img.smaller{display:block;margin:0 auto 4vh;max-height:30vh;object-fit:contain;}}@media (max-height:140px){.inner{margin-bottom:0;}img.smaller{display:none;}}@media (max-height:50px){.search_bar,#search_input,#search_submit{height:80vh;}}</style><body> <div class=\"outer\"><div class=\"middle\"><div class=\"inner\"><img class=\"smaller\" src=\""));
                    m7910 = d43.m4567(this.mApp).m7910(this.mIncognito);
                    if (m7910 == 0) {
                    }
                    sb2222.append(str);
                    sb2222.append(MIDDLE_1);
                    sb2222.append(this.searchHint);
                    sb2222.append(MIDDLE_2);
                    if (d5Var != null) {
                    }
                    sb2222.append(str3);
                    sb2222.append(d5Var2.f4222);
                    sb2222.append(MIDDLE_4);
                    str2 = getTitle(d5Var2);
                    sb2222.append(str2);
                    sb2222.append(MIDDLE_5);
                    vs1.m9756(sb2222, MIDDLE_6, r3, END);
                    File createStartPageFile222222 = StartPageHelper.createStartPageFile(this.mApp, this.mIncognito);
                    FileWriter fileWriter222222 = new FileWriter(createStartPageFile222222, z);
                    fileWriter222222.write(sb2222.toString());
                    r3 = fileWriter222222;
                    Utils.close((Closeable) r3);
                    return "file://" + createStartPageFile222222;
                }
            }
            FileWriter fileWriter2222222 = new FileWriter(createStartPageFile222222, z);
            fileWriter2222222.write(sb2222.toString());
            r3 = fileWriter2222222;
            Utils.close((Closeable) r3);
            return "file://" + createStartPageFile222222;
        } catch (Throwable th) {
            th = th;
            Utils.close((Closeable) r3);
            throw th;
        }
        d5Var = null;
        if (d5Var != null) {
        }
        application = this.mApp;
        if (d43.m4283(application)) {
        }
        z = z2;
        d5Var2 = null;
        if (d5Var2 != null) {
        }
        StringBuilder sb22222 = new StringBuilder(HEAD_1);
        sb22222.append(this.mTitle);
        Locale locale22222 = Locale.ROOT;
        sb22222.append(vs1.m9730("</title></head><style>body{background:#ffffff;text-align:center;margin:0px;}#search_input{height:40px; width:100%;outline:none;border:none;font-size: 16px;background-color:transparent;}span { display: block; overflow: hidden; padding-left:15px;vertical-align:middle;}.search_bar{display:table;vertical-align:middle;width:90%;height:40px;max-width:500px;margin:0 auto;background-color:#efefef;box-shadow:0 3px 6px rgba(0,0,0,0.25);font-family: Arial;color: #444;-moz-border-radius: 20px;-webkit-border-radius: 20px;border-radius: 20px;}#search_submit{outline:none;height:41px;float:right;color:#404040;font-size:16px;font-weight:bold;border:none; padding-right:15px;background-color:transparent;}.outer { display: table; position: absolute; height: 80%; width: 100%;}.middle { display: table-cell; vertical-align: middle;}.inner { margin-left: auto; margin-right: auto; margin-bottom:10%; width: 100%;}img.smaller{width:50%;max-width:300px;}.box { vertical-align:middle;position:relative; display: block; margin: 10px;padding-left:10px;padding-right:10px;padding-top:5px;padding-bottom:5px; background-color:#fff;box-shadow: 0px 3px rgba( 0, 0, 0, 0.1 );font-family: Arial;color: #444;font-size: 12px;-moz-border-radius: 20px;-webkit-border-radius: 20px;border-radius: 20px;} .btn_first {-webkit-tap-highlight-color:transparent; border: none;border-radius: 20px;padding: 10px 24px 10px 5px;cursor: pointer;color: white;font-size: 18px;background-color: #43A047;box-shadow: 0 0 4px #999;outline: none;text-decoration: none;background-position: center;transition: background 0.8s;} .btn_first .first {height: 20px;width: 20px;margin: 0px 10px 0px 10px;background-size: cover;display: inline-block;vertical-align: text-bottom;background-image: url('", getIconCss(d5Var), "');} .btn_first:hover {background: #43A047 radial-gradient(circle, transparent 1%, #66BB6A 1%) center/15000%;} .btn_first:active {background-color: #43A047;background-size: 100%;transition: background 0s;} .btn_second {-webkit-tap-highlight-color:transparent; border: none;border-radius: 20px;padding: 10px 24px 10px 5px;cursor: pointer;color: white;font-size: 18px;background-color: #2196f3;box-shadow: 0 0 4px #999;outline: none;text-decoration: none;background-position: center;transition: background 0.8s;} .btn_second .second {height: 20px;width: 20px;margin: 0px 10px 0px 10px;background-size: cover;display: inline-block;vertical-align: text-bottom;background-image: url('", getIconCss(d5Var2), "');} .btn_second:hover {background: #2196f3 radial-gradient(circle, transparent 1%, #47a7f5 1%) center/15000%;} .btn_second:active {background-color: #2196f3;background-size: 100%;transition: background 0s;}@media (max-height:500px){.outer{height:100%;}.inner{margin-bottom:34vh;}.inner br{display:none;}img.smaller{display:block;margin:0 auto 4vh;max-height:30vh;object-fit:contain;}}@media (max-height:140px){.inner{margin-bottom:0;}img.smaller{display:none;}}@media (max-height:50px){.search_bar,#search_input,#search_submit{height:80vh;}}</style><body> <div class=\"outer\"><div class=\"middle\"><div class=\"inner\"><img class=\"smaller\" src=\""));
        m7910 = d43.m4567(this.mApp).m7910(this.mIncognito);
        if (m7910 == 0) {
        }
        sb22222.append(str);
        sb22222.append(MIDDLE_1);
        sb22222.append(this.searchHint);
        sb22222.append(MIDDLE_2);
        if (d5Var != null) {
        }
        sb22222.append(str3);
        sb22222.append(d5Var2.f4222);
        sb22222.append(MIDDLE_4);
        str2 = getTitle(d5Var2);
        sb22222.append(str2);
        sb22222.append(MIDDLE_5);
        vs1.m9756(sb22222, MIDDLE_6, r3, END);
        File createStartPageFile2222222 = StartPageHelper.createStartPageFile(this.mApp, this.mIncognito);
    }

    private static String getIconCss(d5 d5Var) {
        if (d5Var != null) {
            String str = d5Var.f4223;
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAYAAAAfFcSJAAAAAXNSR0IArs4c6QAAAAtJREFUGFdjYAACAAAFAAGq1chRAAAAAElFTkSuQmCC";
    }

    private String getTitle(d5 d5Var) {
        String str = d5Var.f4221;
        return "quiz".equalsIgnoreCase(str) ? this.quizText : "game".equalsIgnoreCase(str) ? this.gameText : str;
    }

    @Override // i.xg0
    public Void doInBackground() {
        this.mStartpageUrl = getHomepage();
        return null;
    }

    @Override // i.xg0
    public void onPostExecute(Void r2) {
        LightningView lightningView = this.mTabReference.get();
        if (lightningView != null) {
            if (this.mReload) {
                lightningView.reload();
            } else {
                lightningView.loadUrl(this.mStartpageUrl);
            }
        }
    }
}
