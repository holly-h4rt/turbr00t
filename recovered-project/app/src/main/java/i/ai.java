package i;

import acr.browser.lightning.utils.Utils;
import android.content.Context;
import android.webkit.WebResourceResponse;
import java.io.ByteArrayInputStream;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ai {

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public boolean f2729;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public boolean f2730;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public a52 f2731;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public bk0 f2732;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public cp1 f2733;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public cp1 f2734;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final String f2735;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public boolean f2736;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public cp1 f2737;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public boolean f2738;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public cp1 f2739;

    public ai() {
        this.f2738 = false;
        this.f2732 = bk0.NETWORK;
        this.f2730 = false;
    }

    public ai(int i2) {
        this.f2738 = false;
        this.f2732 = bk0.NETWORK;
        this.f2730 = false;
    }

    public ai(int i2, String str, String str2) {
        a52 a52Var;
        this.f2730 = false;
        this.f2735 = str2;
        this.f2738 = true;
        this.f2732 = bk0.COSMETIC;
        try {
            a52Var = a52.m3332(i2, "", str, null, null, null, null, null, null, null, null, null, null);
            a52Var.f2541 = u02.cosmetic;
        } catch (Throwable unused) {
            a52Var = new a52(i2, u02.cosmetic, "", "", str, "", "", "", false);
        }
        this.f2731 = a52Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01f2, code lost:
    
        if (r49.equals("google-analytics_ga.js") != false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0216, code lost:
    
        if (r49.equals("noopjson") != false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x022e, code lost:
    
        if (r49.equals("noop.txt") != false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0238, code lost:
    
        if (r49.equals("noop.css") != false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x024d, code lost:
    
        if (r49.equals("googlesyndication-adsbygoogle") != false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x027a, code lost:
    
        if (r49.equals("3x2-transparent-png") != false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x02eb, code lost:
    
        if (r49.equals("noop-vmap1.0.xml") != false) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0310, code lost:
    
        if (r49.equals("noopmp4-1s") != false) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0327, code lost:
    
        if (r49.equals("google-analytics") != false) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x034a, code lost:
    
        if (r49.equals("googletagservices-gpt") != false) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x035d, code lost:
    
        if (r49.equals("noop-vast4.xml") != false) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0376, code lost:
    
        if (r49.equals("noop-vast3.xml") != false) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x038d, code lost:
    
        if (r49.equals("noop-vast2.xml") != false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x03a2, code lost:
    
        if (r49.equals(r1) != false) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x03b6, code lost:
    
        if (r49.equals("prevent-fab-3.2.0") != false) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x03dc, code lost:
    
        if (r49.equals(r1) != false) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0438, code lost:
    
        if (r49.equals(r1) != false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x046b, code lost:
    
        if (r49.equals(r1) != false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x049e, code lost:
    
        if (r49.equals("blank-text") != false) goto L206;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x04b5, code lost:
    
        if (r49.equals("blank-html") != false) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x04f7, code lost:
    
        if (r49.equals("noeval") != false) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x050c, code lost:
    
        if (r49.equals("blank-js") != false) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x0523, code lost:
    
        if (r49.equals("noopvmap-1.0") != false) goto L227;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x053a, code lost:
    
        if (r49.equals(r1) != false) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x0564, code lost:
    
        if (r49.equals(r1) != false) goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x057b, code lost:
    
        if (r49.equals("set-popads-dummy") != false) goto L239;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x05ad, code lost:
    
        if (r49.equals(r1) != false) goto L245;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x0617, code lost:
    
        if (r49.equals("32x32-transparent-png") != false) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x0642, code lost:
    
        if (r49.equals("2x2-transparent-png") != false) goto L266;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0152, code lost:
    
        if (r49.equals("noop.html") != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x017a, code lost:
    
        if (r49.equals("1x1-transparent-gif") != false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01b7, code lost:
    
        if (r49.equals("noopmp3-0.1s") != false) goto L69;
     */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static WebResourceResponse m3481(String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        WebResourceResponse webResourceResponse;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        String str24;
        String str25;
        String str26;
        String str27;
        String str28;
        try {
            str2 = "noop.css";
        } catch (Throwable unused) {
            str2 = "text/plain";
        }
        try {
            try {
                switch (str.hashCode()) {
                    case -2051408435:
                        str2 = "text/plain";
                        str3 = "2x2.png";
                        str4 = "image/png";
                        str5 = "";
                        break;
                    case -2051378644:
                        str2 = "text/plain";
                        str3 = "2x2.png";
                        str4 = "image/png";
                        str5 = "";
                        if (str.equals("2x2-transparent.png")) {
                            webResourceResponse = new WebResourceResponse(str4, str5, idm.internet.download.manager.adblocker.b.m10898(str3));
                            break;
                        }
                        webResourceResponse = null;
                        break;
                    case -2028761735:
                        str6 = "32x32.png";
                        str2 = "text/plain";
                        str7 = "image/png";
                        str8 = "";
                        break;
                    case -2028731944:
                        str6 = "32x32.png";
                        str2 = "text/plain";
                        str7 = "image/png";
                        str8 = "";
                        if (str.equals("32x32-transparent.png")) {
                            webResourceResponse = new WebResourceResponse(str7, str8, idm.internet.download.manager.adblocker.b.m10898(str6));
                            break;
                        }
                        webResourceResponse = null;
                        break;
                    case -1666326067:
                        str2 = "text/plain";
                        if (str.equals("hd-main.js")) {
                            webResourceResponse = new WebResourceResponse("application/javascript", "utf-8", idm.internet.download.manager.adblocker.b.m10898("hd-main.js"));
                            break;
                        }
                        webResourceResponse = null;
                        break;
                    case -1656524877:
                        str2 = "text/plain";
                        if (str.equals("addthis_widget.js")) {
                            webResourceResponse = new WebResourceResponse("application/javascript", "utf-8", idm.internet.download.manager.adblocker.b.m10898("addthis_widget.js"));
                            break;
                        }
                        webResourceResponse = null;
                        break;
                    case -1559198194:
                        str2 = "text/plain";
                        if (str.equals("outbrain-widget.js")) {
                            webResourceResponse = new WebResourceResponse("application/javascript", "utf-8", idm.internet.download.manager.adblocker.b.m10898("outbrain-widget.js"));
                            break;
                        }
                        webResourceResponse = null;
                        break;
                    case -1488607507:
                        str9 = "noop-0.1s.mp3";
                        str10 = "audio/mp3";
                        str2 = "text/plain";
                        str11 = "";
                        break;
                    case -1374090903:
                        str2 = "text/plain";
                        if (str.equals("noop-0.5s.mp3")) {
                            webResourceResponse = new WebResourceResponse("audio/mp3", "", idm.internet.download.manager.adblocker.b.m10898("noop-0.5s.mp3"));
                            break;
                        }
                        webResourceResponse = null;
                        break;
                    case -1300972123:
                        str12 = "popads-dummy.js";
                        str2 = "text/plain";
                        break;
                    case -1275332818:
                        str13 = "google-ima.js";
                        str2 = "text/plain";
                        break;
                    case -1257624094:
                        str2 = "text/plain";
                        if (str.equals("amazon_ads.js")) {
                            webResourceResponse = new WebResourceResponse("application/javascript", "utf-8", idm.internet.download.manager.adblocker.b.m10898("amazon_ads.js"));
                            break;
                        }
                        webResourceResponse = null;
                        break;
                    case -1198967592:
                        str14 = "popads.js";
                        str2 = "text/plain";
                        break;
                    case -1159813650:
                        str2 = "text/plain";
                        str15 = "text/xml";
                        break;
                    case -1055280030:
                        str2 = "text/plain";
                        break;
                    case -1040124451:
                        str16 = "noeval-silent.js";
                        str2 = "text/plain";
                        break;
                    case -1039832021:
                        str2 = "text/plain";
                        if (str.equals("noopjs")) {
                            webResourceResponse = new WebResourceResponse("application/javascript", "utf-8", idm.internet.download.manager.adblocker.b.m10898("noop.js"));
                            break;
                        }
                        webResourceResponse = null;
                        break;
                    case -893708021:
                        str2 = "text/plain";
                        if (str.equals("monkeybroker.js")) {
                            webResourceResponse = new WebResourceResponse("application/javascript", "utf-8", idm.internet.download.manager.adblocker.b.m10898("monkeybroker.js"));
                            break;
                        }
                        webResourceResponse = null;
                        break;
                    case -717147758:
                        str16 = "noeval-silent.js";
                        str2 = "text/plain";
                        if (str.equals(str16)) {
                            webResourceResponse = new WebResourceResponse("application/javascript", "utf-8", idm.internet.download.manager.adblocker.b.m10898(str16));
                            break;
                        }
                        webResourceResponse = null;
                        break;
                    case -511882108:
                        str2 = "text/plain";
                        str17 = "text/html";
                        break;
                    case -511538682:
                        str2 = "text/plain";
                        break;
                    case -381214934:
                        str2 = "text/plain";
                        if (str.equals("google-ima3")) {
                            str13 = "google-ima.js";
                            webResourceResponse = new WebResourceResponse("application/javascript", "utf-8", idm.internet.download.manager.adblocker.b.m10898(str13));
                            break;
                        }
                        webResourceResponse = null;
                        break;
                    case -280756572:
                        str2 = "text/plain";
                        if (str.equals("prevent-popads-net")) {
                            str14 = "popads.js";
                            webResourceResponse = new WebResourceResponse("application/javascript", "utf-8", idm.internet.download.manager.adblocker.b.m10898(str14));
                            break;
                        }
                        webResourceResponse = null;
                        break;
                    case -274736512:
                        str18 = "1x1.gif";
                        str2 = "text/plain";
                        str19 = "";
                        break;
                    case -110689965:
                        str6 = "32x32.png";
                        str2 = "text/plain";
                        str7 = "image/png";
                        str8 = "";
                        if (str.equals(str6)) {
                            webResourceResponse = new WebResourceResponse(str7, str8, idm.internet.download.manager.adblocker.b.m10898(str6));
                            break;
                        }
                        webResourceResponse = null;
                        break;
                    case -91413091:
                        str12 = "popads-dummy.js";
                        str2 = "text/plain";
                        if (str.equals(str12)) {
                            webResourceResponse = new WebResourceResponse("application/javascript", "utf-8", idm.internet.download.manager.adblocker.b.m10898(str12));
                            break;
                        }
                        webResourceResponse = null;
                        break;
                    case -83846486:
                        str20 = "googletagmanager_gtm.js";
                        str2 = "text/plain";
                        break;
                    case 96634189:
                        if (str.equals("empty")) {
                            str2 = "text/plain";
                            webResourceResponse = new WebResourceResponse(str2, "utf-8", new ByteArrayInputStream(new byte[0]));
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 242710235:
                        if (str.equals("doubleclick_instream_ad_status.js")) {
                            webResourceResponse = new WebResourceResponse("application/javascript", "utf-8", idm.internet.download.manager.adblocker.b.m10898("doubleclick_instream_ad_status.js"));
                            str2 = "text/plain";
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 284800227:
                        if (str.equals("chartbeat.js")) {
                            webResourceResponse = new WebResourceResponse("application/javascript", "utf-8", idm.internet.download.manager.adblocker.b.m10898("chartbeat.js"));
                            str2 = "text/plain";
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 332138929:
                        str21 = "scorecardresearch_beacon.js";
                        break;
                    case 417738569:
                        if (str.equals("click2load.html")) {
                            webResourceResponse = new WebResourceResponse("text/html", "utf-8", idm.internet.download.manager.adblocker.b.m10898("click2load.html"));
                            str2 = "text/plain";
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 487170366:
                        str22 = "nofab.js";
                        break;
                    case 554645190:
                        str23 = "amazon_apstag.js";
                        break;
                    case 590184676:
                        str24 = "text/xml";
                        break;
                    case 591108197:
                        str25 = "text/xml";
                        break;
                    case 592031718:
                        break;
                    case 605825021:
                        break;
                    case 613699495:
                        str3 = "2x2.png";
                        str4 = "image/png";
                        str5 = "";
                        if (str.equals(str3)) {
                            str2 = "text/plain";
                            webResourceResponse = new WebResourceResponse(str4, str5, idm.internet.download.manager.adblocker.b.m10898(str3));
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 652290290:
                        str26 = "google-analytics_analytics.js";
                        break;
                    case 819590304:
                        str27 = "noop-1s.mp4";
                        str28 = "";
                        break;
                    case 978706842:
                        if (str.equals("google-analytics_cx_api.js")) {
                            webResourceResponse = new WebResourceResponse("application/javascript", "utf-8", idm.internet.download.manager.adblocker.b.m10898("google-analytics_cx_api.js"));
                            str2 = "text/plain";
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 1005872011:
                        break;
                    case 1062474773:
                        if (str.equals("nobab.js")) {
                            webResourceResponse = new WebResourceResponse("application/javascript", "utf-8", idm.internet.download.manager.adblocker.b.m10898("nobab.js"));
                            str2 = "text/plain";
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 1118435017:
                        if (str.equals("noop-vmap1.xml")) {
                            str2 = "text/plain";
                            str15 = "text/xml";
                            webResourceResponse = new WebResourceResponse(str15, "utf-8", idm.internet.download.manager.adblocker.b.m10898("noopvmap01.xml"));
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 1176991377:
                        str22 = "nofab.js";
                        if (str.equals(str22)) {
                            webResourceResponse = new WebResourceResponse("application/javascript", "utf-8", idm.internet.download.manager.adblocker.b.m10898(str22));
                            str2 = "text/plain";
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 1214579422:
                        str26 = "google-analytics_analytics.js";
                        if (str.equals(str26)) {
                            webResourceResponse = new WebResourceResponse("application/javascript", "utf-8", idm.internet.download.manager.adblocker.b.m10898(str26));
                            str2 = "text/plain";
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 1221434928:
                        str27 = "noop-1s.mp4";
                        str28 = "";
                        if (str.equals(str27)) {
                            webResourceResponse = new WebResourceResponse("video/mp4", str28, idm.internet.download.manager.adblocker.b.m10898(str27));
                            str2 = "text/plain";
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 1250150356:
                        if (str.equals("scorecardresearch-beacon")) {
                            str21 = "scorecardresearch_beacon.js";
                            webResourceResponse = new WebResourceResponse("application/javascript", "utf-8", idm.internet.download.manager.adblocker.b.m10898(str21));
                            str2 = "text/plain";
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 1391946148:
                        if (str.equals("google-analytics_inpage_linkid.js")) {
                            webResourceResponse = new WebResourceResponse("application/javascript", "utf-8", idm.internet.download.manager.adblocker.b.m10898("google-analytics_inpage_linkid.js"));
                            str2 = "text/plain";
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 1399086990:
                        break;
                    case 1399116781:
                        if (str.equals("3x2-transparent.png")) {
                            webResourceResponse = new WebResourceResponse("image/png", "", idm.internet.download.manager.adblocker.b.m10898("3x2.png"));
                            str2 = "text/plain";
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 1406344531:
                        if (str.equals("ampproject_v0.js")) {
                            webResourceResponse = new WebResourceResponse("application/javascript", "utf-8", idm.internet.download.manager.adblocker.b.m10898("ampproject_v0.js"));
                            str2 = "text/plain";
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 1433034457:
                        break;
                    case 1447008631:
                        break;
                    case 1447025124:
                        break;
                    case 1448811338:
                        break;
                    case 1449096079:
                        if (str.equals("nooptext")) {
                            str2 = "text/plain";
                            webResourceResponse = new WebResourceResponse(str2, "utf-8", idm.internet.download.manager.adblocker.b.m10898("noop.txt"));
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 1501203176:
                        if (str.equals("3x2.png")) {
                            webResourceResponse = new WebResourceResponse("image/png", "", idm.internet.download.manager.adblocker.b.m10898("3x2.png"));
                            str2 = "text/plain";
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 1560008016:
                        break;
                    case 1594063829:
                        if (str.equals("noopvast-2.0")) {
                            str24 = "text/xml";
                            webResourceResponse = new WebResourceResponse(str24, "utf-8", idm.internet.download.manager.adblocker.b.m10898("noopvast02.xml"));
                            str2 = "text/plain";
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 1594064790:
                        if (str.equals("noopvast-3.0")) {
                            str25 = "text/xml";
                            webResourceResponse = new WebResourceResponse(str25, "utf-8", idm.internet.download.manager.adblocker.b.m10898("noopvast03.xml"));
                            str2 = "text/plain";
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 1594065751:
                        if (str.equals("noopvast-4.0")) {
                            webResourceResponse = new WebResourceResponse("text/xml", "utf-8", idm.internet.download.manager.adblocker.b.m10898("noopvast04.xml"));
                            str2 = "text/plain";
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 1603685316:
                        if (str.equals("json-object")) {
                            webResourceResponse = new WebResourceResponse("application/json", "utf-8", new ByteArrayInputStream("{}".getBytes()));
                            str2 = "text/plain";
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 1618543359:
                        break;
                    case 1622981343:
                        if (str.equals("amazon-apstag")) {
                            str23 = "amazon_apstag.js";
                            webResourceResponse = new WebResourceResponse("application/javascript", "utf-8", idm.internet.download.manager.adblocker.b.m10898(str23));
                            str2 = "text/plain";
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 1646050826:
                        if (str.equals("blank-css")) {
                            webResourceResponse = new WebResourceResponse("text/css", "utf-8", idm.internet.download.manager.adblocker.b.m10898("noop.css"));
                            str2 = "text/plain";
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 1646060279:
                        if (str.equals("blank-mp3")) {
                            str9 = "noop-0.1s.mp3";
                            str10 = "audio/mp3";
                            str2 = "text/plain";
                            str11 = "";
                            webResourceResponse = new WebResourceResponse(str10, str11, idm.internet.download.manager.adblocker.b.m10898(str9));
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 1646060280:
                        if (str.equals("blank-mp4")) {
                            str27 = "noop-1s.mp4";
                            str28 = "";
                            webResourceResponse = new WebResourceResponse("video/mp4", str28, idm.internet.download.manager.adblocker.b.m10898(str27));
                            str2 = "text/plain";
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 1734712230:
                        break;
                    case 1734742021:
                        if (str.equals("1x1-transparent.gif")) {
                            str18 = "1x1.gif";
                            str2 = "text/plain";
                            str19 = "";
                            webResourceResponse = new WebResourceResponse("image/gif", str19, idm.internet.download.manager.adblocker.b.m10898(str18));
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 1841568506:
                        if (str.equals("noeval.js")) {
                            webResourceResponse = new WebResourceResponse("application/javascript", "utf-8", idm.internet.download.manager.adblocker.b.m10898("noeval.js"));
                            str2 = "text/plain";
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 1907744439:
                        break;
                    case 1907803124:
                        if (str.equals("noop.json")) {
                            webResourceResponse = new WebResourceResponse("application/json", "utf-8", new ByteArrayInputStream("{}".getBytes()));
                            str2 = "text/plain";
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 1917780272:
                        if (str.equals("googlesyndication_adsbygoogle.js")) {
                            webResourceResponse = new WebResourceResponse("application/javascript", "utf-8", idm.internet.download.manager.adblocker.b.m10898("googlesyndication_adsbygoogle.js"));
                            str2 = "text/plain";
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 1931708111:
                        if (str.equals("json-array-dummy")) {
                            webResourceResponse = new WebResourceResponse("application/json", "utf-8", new ByteArrayInputStream("[{}]".getBytes()));
                            str2 = "text/plain";
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 1932396404:
                        if (str.equals("json-array-empty")) {
                            webResourceResponse = new WebResourceResponse("application/json", "utf-8", new ByteArrayInputStream("[]".getBytes()));
                            str2 = "text/plain";
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 1948028821:
                        if (str.equals("google-analytics-ga")) {
                            webResourceResponse = new WebResourceResponse("application/javascript", "utf-8", idm.internet.download.manager.adblocker.b.m10898("google-analytics_ga.js"));
                            str2 = "text/plain";
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 1959741259:
                        if (str.equals("noopframe")) {
                            str2 = "text/plain";
                            str17 = "text/html";
                            webResourceResponse = new WebResourceResponse(str17, "utf-8", idm.internet.download.manager.adblocker.b.m10898("noop.html"));
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 1962537868:
                        if (str.equals("ligatus_angular-tag.js")) {
                            webResourceResponse = new WebResourceResponse("application/javascript", "utf-8", idm.internet.download.manager.adblocker.b.m10898("ligatus_angular-tag.js"));
                            str2 = "text/plain";
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 2106181516:
                        if (str.equals("googletagservices_gpt.js")) {
                            webResourceResponse = new WebResourceResponse("application/javascript", "utf-8", idm.internet.download.manager.adblocker.b.m10898("googletagservices_gpt.js"));
                            str2 = "text/plain";
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 2123698991:
                        if (str.equals("html-load.js")) {
                            webResourceResponse = new WebResourceResponse("application/javascript", "utf-8", idm.internet.download.manager.adblocker.b.m10898("html-load.js"));
                            str2 = "text/plain";
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 2123717023:
                        if (str.equals("googletagmanager-gtm")) {
                            str20 = "googletagmanager_gtm.js";
                            str2 = "text/plain";
                            webResourceResponse = new WebResourceResponse("application/javascript", "utf-8", idm.internet.download.manager.adblocker.b.m10898(str20));
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 2124887893:
                        if (str.equals("noop.js")) {
                            str2 = "text/plain";
                            webResourceResponse = new WebResourceResponse("application/javascript", "utf-8", idm.internet.download.manager.adblocker.b.m10898("noop.js"));
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    case 2124939105:
                        if (str.equals("noopcss")) {
                            webResourceResponse = new WebResourceResponse("text/css", "utf-8", idm.internet.download.manager.adblocker.b.m10898("noop.css"));
                            str2 = "text/plain";
                            break;
                        }
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                    default:
                        str2 = "text/plain";
                        webResourceResponse = null;
                        break;
                }
                return Utils.getCorsWebResourceResponse(webResourceResponse, true);
            } catch (Throwable unused2) {
                return Utils.getCorsWebResourceResponse(new WebResourceResponse(str2, "utf-8", new ByteArrayInputStream(new byte[0])), false);
            }
        } catch (Throwable unused3) {
            str2 = "text/plain";
            return Utils.getCorsWebResourceResponse(new WebResourceResponse(str2, "utf-8", new ByteArrayInputStream(new byte[0])), false);
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static WebResourceResponse m3482(String str) {
        String substring;
        Object obj = idm.internet.download.manager.adblocker.b.f18059;
        if (str != null) {
            if (str.startsWith("https://localhost/idm-adblocker-war/")) {
                int length = str.length();
                int indexOf = str.indexOf(63, 36);
                if (indexOf >= 0) {
                    length = indexOf;
                }
                int indexOf2 = str.indexOf(35, 36);
                if (indexOf2 >= 0 && indexOf2 < length) {
                    length = indexOf2;
                }
                if (36 != length) {
                    substring = str.substring(36, length);
                    for (int i2 = 0; i2 < substring.length(); i2++) {
                        char charAt = substring.charAt(i2);
                        if ((charAt >= 'a' && charAt <= 'z') || ((charAt >= 'A' && charAt <= 'Z') || ((charAt >= '0' && charAt <= '9') || charAt == '-' || charAt == '_' || charAt == '.'))) {
                        }
                    }
                    if (substring == null && cp1.f3807.contains(substring)) {
                        return m3481(substring);
                    }
                }
            }
        }
        substring = null;
        return substring == null ? null : null;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final boolean m3483() {
        return this.f2733 != null && this.f2734 == null;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final boolean m3484() {
        cp1 cp1Var;
        return (!this.f2738 || (cp1Var = this.f2739) == null || !cp1Var.m4049() || "none".equals(this.f2739.f3818) || this.f2736) ? false : true;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final boolean m3485() {
        return this.f2730 || this.f2737 != null;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m3486(Context context) {
        if (this.f2732 != bk0.COSMETIC) {
            cp1 cp1Var = this.f2739;
            if (cp1Var != null && !zj0.m10373(cp1Var)) {
                try {
                    zj0 m8972 = rz0.m8972(context);
                    if (m8972 != null) {
                        m8972.m10388(this.f2739);
                    }
                } catch (Throwable unused) {
                }
            }
            cp1 cp1Var2 = this.f2737;
            if (cp1Var2 == null || zj0.m10373(cp1Var2)) {
                return;
            }
            try {
                zj0 m89722 = rz0.m8972(context);
                if (m89722 != null) {
                    m89722.m10388(this.f2737);
                }
            } catch (Throwable unused2) {
            }
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String m3487() {
        cp1 cp1Var = this.f2739;
        if (cp1Var != null) {
            return cp1Var.f3814;
        }
        return null;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final WebResourceResponse m3488() {
        cp1 cp1Var = this.f2739;
        return m3481(cp1Var != null ? d43.m4429(cp1Var.f3818) : "empty");
    }
}
