package i;

import android.text.TextUtils;
import com.aspsine.multithreaddownload.StringPair;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class kc1 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final Pattern f8334 = Pattern.compile("(([\\d|.]+)Y)?(([\\d|.]+)M)?(([\\d|.]+)W)?(([\\d|.]+)D)?(T)?");

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final Pattern f8333 = Pattern.compile("(([\\d|.]+)H)?(([\\d|.]+)M)?(([\\d|.]+)S)?");

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static int m6518(String str) {
        if (!str.startsWith("video")) {
            if (str.contains("audio")) {
                return 1;
            }
            if (str.contains("text")) {
                return 3;
            }
        }
        return 2;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static long m6519(String str) {
        if (!TextUtils.isEmpty(str)) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            boolean startsWith = upperCase.startsWith("P");
            Pattern pattern = f8333;
            if (startsWith) {
                upperCase = upperCase.substring(1);
                Matcher matcher = f8334.matcher(upperCase);
                if (matcher.find()) {
                    double m4497 = (d43.m4497(matcher.group(8)) * 86400.0d) + (d43.m4497(matcher.group(6)) * 604800.0d) + (d43.m4497(matcher.group(4)) * 2592000.0d) + (d43.m4497(matcher.group(2)) * 3.1536E7d);
                    int end = matcher.end();
                    if (upperCase.length() > end) {
                        Matcher matcher2 = pattern.matcher(upperCase.substring(end));
                        if (matcher2.find()) {
                            m4497 += d43.m4497(matcher2.group(6)) + (d43.m4497(matcher2.group(4)) * 60.0d) + (d43.m4497(matcher2.group(2)) * 3600.0d);
                        }
                    }
                    return (long) m4497;
                }
            }
            if (upperCase.startsWith("T")) {
                upperCase = upperCase.substring(1);
            }
            Matcher matcher3 = pattern.matcher(upperCase);
            if (matcher3.find()) {
                return (long) (d43.m4497(matcher3.group(6)) + (d43.m4497(matcher3.group(4)) * 60.0d) + (d43.m4497(matcher3.group(2)) * 3600.0d));
            }
        }
        return 0L;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static ArrayList m6520(Element element, String str) {
        NodeList childNodes = element.getChildNodes();
        if (childNodes.getLength() == 0) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(childNodes.getLength());
        for (int i2 = 0; i2 < childNodes.getLength(); i2++) {
            Node item = childNodes.item(i2);
            if (item instanceof Element) {
                Element element2 = (Element) item;
                if (element2.getTagName().equalsIgnoreCase(str)) {
                    arrayList.add(element2);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(30:26|27|28|(12:29|30|31|32|33|34|35|36|37|38|39|40)|(31:42|43|44|45|(5:49|(2:67|68)(2:53|(2:65|66)(2:57|(2:63|64)(1:61)))|62|46|47)|69|70|(1:72)(2:691|(1:693)(2:694|(1:696)))|73|74|75|76|(1:78)(1:686)|79|80|81|82|(3:668|669|(15:671|(2:673|674)(4:676|677|678|679)|675|85|86|(4:88|89|90|(8:92|(1:94)(1:659)|95|(1:97)(1:658)|98|(1:100)(1:657)|101|(3:106|(1:108)(1:110)|109))(1:660))(1:663)|111|112|(4:114|115|116|(7:118|(1:120)(2:292|(10:294|(1:296)(1:317)|297|(1:299)(1:316)|300|(2:302|(3:304|(1:306)(1:308)|307)(2:309|(3:311|(1:313)(1:315)|314)))|122|(5:125|(5:127|(1:129)(1:137)|130|(1:132)(1:136)|133)(1:138)|134|135|123)|139|140))|121|122|(1:123)|139|140)(4:318|144|145|146))(5:324|325|326|327|(10:329|330|331|(1:333)(11:507|(7:509|510|(1:512)(1:533)|513|(1:515)(1:532)|516|(2:518|(3:520|(1:522)(1:524)|523)(2:525|(3:527|(1:529)(1:531)|530))))|335|(2:337|338)(1:506)|(2:377|(14:379|380|381|382|383|384|(6:(3:(2:409|410)(1:499)|411|(1:413))(1:500)|414|(1:498)|421|(1:425)(0)|427)(1:388)|389|390|(1:392)(1:(4:403|394|(2:396|397)|398)(1:402))|393|394|(0)|398)(3:504|505|427))(3:342|(6:344|(4:347|(2:349|350)(1:352)|351|345)|353|354|(1:356)|357)(3:360|(9:363|(1:365)|366|(1:368)(1:375)|369|(2:371|372)|373|374|361)|376)|358)|359|142|(45:147|148|(1:152)|153|(42:155|156|(2:158|(1:160)(1:277))(2:278|(2:280|(1:282)(1:283))(2:284|(1:286)))|161|(1:163)|164|(2:166|(35:168|169|(33:171|(1:173)|175|176|(2:262|263)(1:178)|179|(4:182|(2:184|185)(1:187)|186|180)|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|(11:218|219|220|221|222|223|224|225|226|227|228)(1:209)|210|211|212|214|146)(2:267|(1:269)(32:270|(2:272|273)(1:274)|176|(0)(0)|179|(1:180)|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|(0)(0)|210|211|212|214|146))|174|175|176|(0)(0)|179|(1:180)|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|(0)(0)|210|211|212|214|146))(1:276)|275|169|(0)(0)|174|175|176|(0)(0)|179|(1:180)|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|(0)(0)|210|211|212|214|146)(1:288)|287|161|(0)|164|(0)(0)|275|169|(0)(0)|174|175|176|(0)(0)|179|(1:180)|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|(0)(0)|210|211|212|214|146)|144|145|146)|334|335|(0)(0)|(1:340)|377|(0)(0))(4:538|539|540|(2:542|543)(7:(10:545|546|547|(1:549)(2:615|(10:617|618|(1:620)(1:641)|621|(1:623)(1:640)|624|(2:626|(3:628|(1:630)(1:632)|631)(2:633|(3:635|(1:637)(1:639)|638)))|551|(2:553|554)(1:614)|(2:591|(7:593|594|(1:596)|597|598|(5:602|(1:604)(1:610)|605|(1:607)|608)(0)|427)(3:613|505|427))(2:558|(6:560|(4:563|(2:565|566)(1:568)|567|561)|569|570|(1:572)|573)(3:574|(9:577|(1:579)|580|(1:582)(1:589)|583|(2:585|586)|587|588|575)|590))))|550|551|(0)(0)|(1:556)|591|(0)(0))(2:644|(9:646|647|648|(1:650)|142|(0)|144|145|146))|609|142|(0)|144|145|146)))|141|142|(0)|144|145|146))|84|85|86|(0)(0)|111|112|(0)(0)|141|142|(0)|144|145|146)(1:704)|697|73|74|75|76|(0)(0)|79|80|81|82|(0)|84|85|86|(0)(0)|111|112|(0)(0)|141|142|(0)|144|145|146|24) */
    /* JADX WARN: Can't wrap try/catch for region: R(42:(4:147|148|(1:152)|153)|(42:155|156|(2:158|(1:160)(1:277))(2:278|(2:280|(1:282)(1:283))(2:284|(1:286)))|161|(1:163)|164|(2:166|(35:168|169|(33:171|(1:173)|175|176|(2:262|263)(1:178)|179|(4:182|(2:184|185)(1:187)|186|180)|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|(11:218|219|220|221|222|223|224|225|226|227|228)(1:209)|210|211|212|214|146)(2:267|(1:269)(32:270|(2:272|273)(1:274)|176|(0)(0)|179|(1:180)|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|(0)(0)|210|211|212|214|146))|174|175|176|(0)(0)|179|(1:180)|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|(0)(0)|210|211|212|214|146))(1:276)|275|169|(0)(0)|174|175|176|(0)(0)|179|(1:180)|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|(0)(0)|210|211|212|214|146)(1:288)|287|161|(0)|164|(0)(0)|275|169|(0)(0)|174|175|176|(0)(0)|179|(1:180)|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|(0)(0)|210|211|212|214|146) */
    /* JADX WARN: Can't wrap try/catch for region: R(45:147|148|(1:152)|153|(42:155|156|(2:158|(1:160)(1:277))(2:278|(2:280|(1:282)(1:283))(2:284|(1:286)))|161|(1:163)|164|(2:166|(35:168|169|(33:171|(1:173)|175|176|(2:262|263)(1:178)|179|(4:182|(2:184|185)(1:187)|186|180)|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|(11:218|219|220|221|222|223|224|225|226|227|228)(1:209)|210|211|212|214|146)(2:267|(1:269)(32:270|(2:272|273)(1:274)|176|(0)(0)|179|(1:180)|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|(0)(0)|210|211|212|214|146))|174|175|176|(0)(0)|179|(1:180)|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|(0)(0)|210|211|212|214|146))(1:276)|275|169|(0)(0)|174|175|176|(0)(0)|179|(1:180)|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|(0)(0)|210|211|212|214|146)(1:288)|287|161|(0)|164|(0)(0)|275|169|(0)(0)|174|175|176|(0)(0)|179|(1:180)|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|(0)(0)|210|211|212|214|146) */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x0ec4, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x0ec7, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x0ec8, code lost:
    
        r52 = r8;
        r57 = r57;
        r2 = r21;
        r7 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x0ed2, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x0ed3, code lost:
    
        r52 = r8;
        r57 = r57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x0edd, code lost:
    
        r2 = r21;
        r7 = r26;
        r15 = r39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x0ed8, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x0ed9, code lost:
    
        r52 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x0edc, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x0ee5, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x0ee6, code lost:
    
        r2 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x0eee, code lost:
    
        r7 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x0ee9, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x0eea, code lost:
    
        r2 = r21;
        r13 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:684:0x0f68, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:685:0x0f69, code lost:
    
        r57 = r3;
        r52 = r4;
        r9 = r10;
        r48 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:688:0x0f84, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:689:0x0f85, code lost:
    
        r57 = r3;
        r52 = r4;
     */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x04b7 A[Catch: all -> 0x07eb, TryCatch #10 {all -> 0x07eb, blocks: (B:116:0x0391, B:118:0x03a3, B:123:0x04b1, B:125:0x04b7, B:127:0x04e1, B:129:0x04e8, B:130:0x04f6, B:132:0x04fa, B:133:0x0507, B:134:0x052e, B:138:0x051b, B:292:0x03f1, B:294:0x03fb, B:296:0x040d, B:297:0x041e, B:299:0x0422, B:300:0x0431, B:302:0x0437, B:304:0x0441, B:307:0x0459, B:309:0x0476, B:311:0x0480, B:314:0x0498, B:333:0x05b4, B:334:0x068b, B:338:0x069c, B:340:0x06aa, B:342:0x06b0, B:344:0x06b8, B:345:0x06c3, B:347:0x06c9, B:349:0x06d1, B:351:0x06d3, B:354:0x06e4, B:356:0x071c, B:361:0x075a, B:363:0x0760, B:365:0x076e, B:366:0x0779, B:368:0x077f, B:369:0x078e, B:371:0x079d, B:510:0x05e7, B:512:0x05f8, B:513:0x0605, B:515:0x0609, B:516:0x0616, B:518:0x061c, B:520:0x0626, B:523:0x063e, B:525:0x065b, B:527:0x0665, B:530:0x067d), top: B:115:0x0391 }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0ce5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0d7b A[Catch: all -> 0x0f0d, TryCatch #24 {all -> 0x0f0d, blocks: (B:142:0x0cdf, B:148:0x0ce5, B:150:0x0cfe, B:152:0x0d0c, B:153:0x0d1b, B:155:0x0d27, B:158:0x0d33, B:161:0x0d75, B:163:0x0d7b, B:164:0x0d8d, B:166:0x0d9a, B:169:0x0da5, B:171:0x0daa, B:174:0x0dd2, B:175:0x0dd6, B:269:0x0dbe, B:270:0x0ddc, B:278:0x0d3f, B:280:0x0d47, B:284:0x0d53, B:286:0x0d5b, B:648:0x0cb5, B:650:0x0cbb), top: B:147:0x0ce5 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0d9a A[Catch: all -> 0x0f0d, TryCatch #24 {all -> 0x0f0d, blocks: (B:142:0x0cdf, B:148:0x0ce5, B:150:0x0cfe, B:152:0x0d0c, B:153:0x0d1b, B:155:0x0d27, B:158:0x0d33, B:161:0x0d75, B:163:0x0d7b, B:164:0x0d8d, B:166:0x0d9a, B:169:0x0da5, B:171:0x0daa, B:174:0x0dd2, B:175:0x0dd6, B:269:0x0dbe, B:270:0x0ddc, B:278:0x0d3f, B:280:0x0d47, B:284:0x0d53, B:286:0x0d5b, B:648:0x0cb5, B:650:0x0cbb), top: B:147:0x0ce5 }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0daa A[Catch: all -> 0x0f0d, TryCatch #24 {all -> 0x0f0d, blocks: (B:142:0x0cdf, B:148:0x0ce5, B:150:0x0cfe, B:152:0x0d0c, B:153:0x0d1b, B:155:0x0d27, B:158:0x0d33, B:161:0x0d75, B:163:0x0d7b, B:164:0x0d8d, B:166:0x0d9a, B:169:0x0da5, B:171:0x0daa, B:174:0x0dd2, B:175:0x0dd6, B:269:0x0dbe, B:270:0x0ddc, B:278:0x0d3f, B:280:0x0d47, B:284:0x0d53, B:286:0x0d5b, B:648:0x0cb5, B:650:0x0cbb), top: B:147:0x0ce5 }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0e01  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0e0c A[Catch: all -> 0x0ef1, TryCatch #13 {all -> 0x0ef1, blocks: (B:176:0x0df1, B:263:0x0df7, B:179:0x0e02, B:180:0x0e06, B:182:0x0e0c, B:184:0x0e17, B:189:0x0e23, B:273:0x0de4, B:274:0x0dec), top: B:262:0x0df7 }] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0eb5  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0e85 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0df7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0dbb  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0da3  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x069b  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x07fa  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x08d6 A[Catch: all -> 0x0f0f, TRY_LEAVE, TryCatch #25 {all -> 0x0f0f, blocks: (B:390:0x0867, B:392:0x087a, B:393:0x088b, B:394:0x0892, B:396:0x08d6, B:400:0x0881, B:402:0x0887, B:410:0x081f, B:413:0x0835, B:416:0x0849, B:419:0x0851, B:598:0x0be8, B:602:0x0bf8, B:604:0x0c0b, B:605:0x0c16, B:607:0x0c59, B:644:0x0ca1, B:646:0x0caf), top: B:389:0x0867 }] */
    /* JADX WARN: Removed duplicated region for block: B:504:0x0c92 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:506:0x06a7  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x0a78  */
    /* JADX WARN: Removed duplicated region for block: B:593:0x0bd4  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x0c92 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:614:0x0a84  */
    /* JADX WARN: Removed duplicated region for block: B:663:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:668:0x0257 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:686:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x022b A[Catch: all -> 0x0f84, TryCatch #17 {all -> 0x0f84, blocks: (B:76:0x0212, B:78:0x022b, B:79:0x023c), top: B:75:0x0212 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02b2  */
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList m6521(String str, String str2, String str3, ou ouVar) {
        ArrayList arrayList;
        String str4;
        HashMap hashMap;
        String str5;
        ArrayList arrayList2;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        Element element;
        long j;
        boolean z;
        int i2;
        NodeList nodeList;
        String str16;
        String str17;
        HashMap hashMap2;
        String str18;
        String str19;
        Element element2;
        String str20;
        String str21;
        ArrayList arrayList3;
        Element element3;
        String attribute;
        String attribute2;
        String str22;
        StringPair m6525;
        String str23;
        String m4464;
        ArrayList m6520;
        String str24;
        String str25;
        String str26;
        String str27;
        String str28;
        vb1 vb1Var;
        double d;
        int m6518;
        int i3;
        String attribute3;
        String attribute4;
        String str29;
        String attribute5;
        ArrayList arrayList4;
        ArrayList m65202;
        String str30;
        CharSequence charSequence;
        String str31;
        ArrayList arrayList5;
        vb1 vb1Var2;
        StringPair stringPair;
        ArrayList m65203;
        CharSequence charSequence2;
        String str32;
        ArrayList m65204;
        long j2;
        CharSequence charSequence3;
        String str33;
        String str34;
        String str35;
        String str36;
        String str37;
        StringPair stringPair2;
        long j3;
        ArrayList m65205;
        Element element4;
        StringPair m65252;
        String m6523;
        String m65232;
        ThreadInfo threadInfo;
        ArrayList m65206;
        long j4;
        long j5;
        int i4;
        String attribute6;
        int ceil;
        int i5;
        String m4536;
        String lowerCase;
        String str38;
        String str39;
        int i6;
        int i7;
        boolean z2;
        String m4429;
        ArrayList arrayList6;
        Iterator it;
        Element element5;
        ArrayList m65207;
        long j6;
        long j7;
        int i8;
        ThreadInfo threadInfo2;
        long j8;
        String str40 = str;
        String str41 = "height";
        String str42 = "width";
        String str43 = "bandwidth";
        String str44 = "SegmentTemplate";
        String str45 = "contentType";
        String str46 = "mimeType";
        String str47 = "duration";
        try {
            Document parse = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new InputSource(new StringReader(str2)));
            parse.setDocumentURI(str40);
            NodeList elementsByTagName = parse.getElementsByTagName("MPD");
            if (elementsByTagName.getLength() == 0) {
                return null;
            }
            Element element6 = (Element) elementsByTagName.item(0);
            StringPair m65253 = m6525(element6, new StringPair(str40, str40));
            String attribute7 = element6.getAttribute("mediaPresentationDuration");
            long m6519 = m6519(attribute7);
            ArrayList arrayList7 = new ArrayList();
            HashMap hashMap3 = new HashMap();
            NodeList elementsByTagName2 = element6.getElementsByTagName("Period");
            int i9 = 0;
            while (true) {
                int i10 = 1;
                String str48 = ".mp4";
                ArrayList arrayList8 = arrayList7;
                if (i9 >= elementsByTagName2.getLength()) {
                    str4 = "video/mp4";
                    hashMap = hashMap3;
                    str5 = ".mp4";
                    arrayList2 = arrayList8;
                    break;
                }
                Element element7 = (Element) elementsByTagName2.item(i9);
                NodeList nodeList2 = elementsByTagName2;
                StringPair m65254 = m6525(element7, m65253);
                String attribute8 = element7.getAttribute(str47);
                long m65192 = m6519(attribute8);
                str4 = "video/mp4";
                HashMap hashMap4 = hashMap3;
                long j9 = m65192 <= 0 ? m6519 : m65192;
                int i11 = i9;
                NodeList elementsByTagName3 = element7.getElementsByTagName("AdaptationSet");
                String str49 = attribute8;
                int i12 = 0;
                boolean z3 = false;
                while (true) {
                    if (i12 >= elementsByTagName3.getLength()) {
                        str7 = str41;
                        str8 = str42;
                        str9 = str44;
                        str10 = str45;
                        str11 = str46;
                        str12 = str47;
                        str13 = attribute7;
                        str5 = str48;
                        arrayList2 = arrayList8;
                        hashMap = hashMap4;
                        str14 = str43;
                        break;
                    }
                    Element element8 = (Element) elementsByTagName3.item(i12);
                    int i13 = i12;
                    boolean z4 = element8.getElementsByTagName("ContentProtection").getLength() > 0 ? i10 == true ? 1 : 0 : false;
                    NodeList nodeList3 = elementsByTagName3;
                    ArrayList m65208 = m6520(element8, str44);
                    if (m65208.size() > 0) {
                        str15 = attribute7;
                        element = (Element) m65208.get(0);
                    } else {
                        str15 = attribute7;
                        element = null;
                    }
                    StringPair m65255 = m6525(element8, m65254);
                    NodeList elementsByTagName4 = element8.getElementsByTagName("Representation");
                    String str50 = str48;
                    String attribute9 = element8.getAttribute("lang");
                    String attribute10 = element8.getAttribute(str46);
                    String attribute11 = element8.getAttribute(str45);
                    Element element9 = element;
                    CharSequence[] charSequenceArr = new CharSequence[2];
                    charSequenceArr[0] = attribute10;
                    charSequenceArr[i10 == true ? 1 : 0] = attribute11;
                    String m44642 = d43.m4464(d43.m4429(charSequenceArr));
                    int i14 = 0;
                    while (i14 < elementsByTagName4.getLength()) {
                        try {
                            element3 = (Element) elementsByTagName4.item(i14);
                            i2 = i14;
                        } catch (Throwable th) {
                            th = th;
                            str7 = str41;
                            str8 = str42;
                            str9 = str44;
                            str10 = str45;
                            str11 = str46;
                            str12 = str47;
                            j = j9;
                            z = z4;
                            i2 = i14;
                        }
                        try {
                            attribute = element3.getAttribute("id");
                            nodeList = elementsByTagName4;
                            try {
                                attribute2 = element3.getAttribute(str43);
                                str22 = str43;
                                try {
                                    m6525 = m6525(element3, m65255);
                                    String attribute12 = element3.getAttribute(str46);
                                    String attribute13 = element3.getAttribute(str45);
                                    str23 = m44642;
                                    try {
                                        CharSequence[] charSequenceArr2 = new CharSequence[2];
                                        charSequenceArr2[0] = attribute12;
                                        charSequenceArr2[i10] = attribute13;
                                        m4464 = d43.m4464(d43.m4429(charSequenceArr2));
                                        m6520 = m6520(element3, "ContentComponent");
                                        str24 = str47;
                                        str9 = str44;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        str7 = str41;
                                        str8 = str42;
                                        str9 = str44;
                                        str10 = str45;
                                        str11 = str46;
                                        str12 = str47;
                                        j = j9;
                                        z = z4;
                                        str16 = attribute9;
                                        arrayList3 = arrayList8;
                                        str17 = str49;
                                        hashMap2 = hashMap4;
                                        str18 = str15;
                                        str19 = str50;
                                        element2 = element9;
                                        str21 = str22;
                                        str20 = str23;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    str20 = m44642;
                                    str7 = str41;
                                    str8 = str42;
                                    str9 = str44;
                                    str10 = str45;
                                    str11 = str46;
                                    str12 = str47;
                                    j = j9;
                                    z = z4;
                                    str16 = attribute9;
                                    arrayList3 = arrayList8;
                                    str17 = str49;
                                    hashMap2 = hashMap4;
                                    str18 = str15;
                                    str19 = str50;
                                    element2 = element9;
                                    str21 = str22;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                str20 = m44642;
                                str7 = str41;
                                str8 = str42;
                                str9 = str44;
                                str10 = str45;
                                str11 = str46;
                                str12 = str47;
                                j = j9;
                                z = z4;
                                str16 = attribute9;
                                arrayList3 = arrayList8;
                                str17 = str49;
                                hashMap2 = hashMap4;
                                str18 = str15;
                                str19 = str50;
                                element2 = element9;
                                str21 = str43;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            str7 = str41;
                            str8 = str42;
                            str9 = str44;
                            str10 = str45;
                            str11 = str46;
                            str12 = str47;
                            j = j9;
                            z = z4;
                            nodeList = elementsByTagName4;
                            str16 = attribute9;
                            str17 = str49;
                            hashMap2 = hashMap4;
                            str18 = str15;
                            str19 = str50;
                            element2 = element9;
                            str20 = m44642;
                            str21 = str43;
                            arrayList3 = arrayList8;
                            th.printStackTrace();
                            arrayList8 = arrayList3;
                            str50 = str19;
                            hashMap4 = hashMap2;
                            str15 = str18;
                            element9 = element2;
                            str49 = str17;
                            m44642 = str20;
                            str43 = str21;
                            elementsByTagName4 = nodeList;
                            str45 = str10;
                            z4 = z;
                            str46 = str11;
                            j9 = j;
                            str42 = str8;
                            str41 = str7;
                            i10 = 1;
                            i14 = i2 + 1;
                            attribute9 = str16;
                            str47 = str12;
                            str44 = str9;
                        }
                        if (m6520.size() > 0) {
                            str26 = attribute2;
                            try {
                                str25 = attribute;
                                HashSet hashSet = new HashSet(m6520.size());
                                str27 = attribute9;
                                int i15 = 0;
                                while (i15 < m6520.size()) {
                                    try {
                                        Element element10 = (Element) m6520.get(i15);
                                        ArrayList arrayList9 = m6520;
                                        String m44643 = d43.m4464(element10.getAttribute(str46));
                                        String m44644 = d43.m4464(element10.getAttribute(str45));
                                        if (m44643.contains("video") || m44644.contains("video")) {
                                            hashSet.add("video");
                                        } else if (m44643.contains("audio") || m44644.contains("audio")) {
                                            hashSet.add("audio");
                                        } else if (m44643.contains("text") || m44644.contains("text")) {
                                            hashSet.add("text");
                                        }
                                        i15++;
                                        m6520 = arrayList9;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        str7 = str41;
                                        str8 = str42;
                                        str10 = str45;
                                        str11 = str46;
                                        j = j9;
                                        arrayList3 = arrayList8;
                                        str17 = str49;
                                        hashMap2 = hashMap4;
                                        str18 = str15;
                                        str19 = str50;
                                        str21 = str22;
                                        str20 = str23;
                                        str12 = str24;
                                        str16 = str27;
                                        z = z4;
                                        element2 = element9;
                                        th.printStackTrace();
                                        arrayList8 = arrayList3;
                                        str50 = str19;
                                        hashMap4 = hashMap2;
                                        str15 = str18;
                                        element9 = element2;
                                        str49 = str17;
                                        m44642 = str20;
                                        str43 = str21;
                                        elementsByTagName4 = nodeList;
                                        str45 = str10;
                                        z4 = z;
                                        str46 = str11;
                                        j9 = j;
                                        str42 = str8;
                                        str41 = str7;
                                        i10 = 1;
                                        i14 = i2 + 1;
                                        attribute9 = str16;
                                        str47 = str12;
                                        str44 = str9;
                                    }
                                }
                                if (hashSet.contains("video")) {
                                    str28 = "video";
                                } else if (hashSet.contains("audio")) {
                                    str28 = "audio";
                                } else if (hashSet.contains("text")) {
                                    str28 = "text";
                                }
                                vb1Var = new vb1(str40);
                                vb1Var.m9655(z4);
                                vb1Var.m9649();
                                d = j9;
                                vb1Var.m9647(d);
                                str10 = str45;
                                str11 = str46;
                                CharSequence[] charSequenceArr3 = new CharSequence[3];
                                charSequenceArr3[0] = m4464;
                                charSequenceArr3[i10] = str28;
                                charSequenceArr3[2] = str23;
                                m6518 = m6518(d43.m4429(charSequenceArr3));
                                vb1Var.m9650(m6518);
                                if (m6518 == 3) {
                                    i3 = m6518;
                                    vb1Var.f15136 = (d43.m4502(str26) * j9) / 8;
                                } else {
                                    i3 = m6518;
                                }
                                attribute3 = element3.getAttribute(str42);
                                attribute4 = element3.getAttribute(str41);
                                j = j9;
                                str29 = str27;
                                vb1Var.m9648(str29);
                                attribute5 = element3.getAttribute("FBQualityLabel");
                            } catch (Throwable th7) {
                                th = th7;
                                str27 = attribute9;
                            }
                            if (!TextUtils.isEmpty(attribute3)) {
                                try {
                                } catch (Throwable th8) {
                                    th = th8;
                                    z = z4;
                                    str7 = str41;
                                    str8 = str42;
                                    str16 = str29;
                                    arrayList3 = arrayList8;
                                    str17 = str49;
                                    hashMap2 = hashMap4;
                                    str18 = str15;
                                    str19 = str50;
                                    element2 = element9;
                                    str21 = str22;
                                    str20 = str23;
                                    str12 = str24;
                                    th.printStackTrace();
                                    arrayList8 = arrayList3;
                                    str50 = str19;
                                    hashMap4 = hashMap2;
                                    str15 = str18;
                                    element9 = element2;
                                    str49 = str17;
                                    m44642 = str20;
                                    str43 = str21;
                                    elementsByTagName4 = nodeList;
                                    str45 = str10;
                                    z4 = z;
                                    str46 = str11;
                                    j9 = j;
                                    str42 = str8;
                                    str41 = str7;
                                    i10 = 1;
                                    i14 = i2 + 1;
                                    attribute9 = str16;
                                    str47 = str12;
                                    str44 = str9;
                                }
                                if (!TextUtils.isEmpty(attribute4)) {
                                    if (TextUtils.isEmpty(attribute5)) {
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(attribute4);
                                        z = z4;
                                        try {
                                            sb.append("x");
                                            sb.append(attribute3);
                                            vb1Var.f15150 = sb.toString();
                                        } catch (Throwable th9) {
                                            th = th9;
                                            str7 = str41;
                                            str8 = str42;
                                            str16 = str29;
                                            arrayList3 = arrayList8;
                                            str17 = str49;
                                            hashMap2 = hashMap4;
                                            str18 = str15;
                                            str19 = str50;
                                            element2 = element9;
                                            str21 = str22;
                                            str20 = str23;
                                            str12 = str24;
                                            th.printStackTrace();
                                            arrayList8 = arrayList3;
                                            str50 = str19;
                                            hashMap4 = hashMap2;
                                            str15 = str18;
                                            element9 = element2;
                                            str49 = str17;
                                            m44642 = str20;
                                            str43 = str21;
                                            elementsByTagName4 = nodeList;
                                            str45 = str10;
                                            z4 = z;
                                            str46 = str11;
                                            j9 = j;
                                            str42 = str8;
                                            str41 = str7;
                                            i10 = 1;
                                            i14 = i2 + 1;
                                            attribute9 = str16;
                                            str47 = str12;
                                            str44 = str9;
                                        }
                                    } else {
                                        vb1Var.f15150 = attribute5;
                                        z = z4;
                                    }
                                    d43.m4499(0, attribute3);
                                    d43.m4499(0, attribute4);
                                    arrayList4 = new ArrayList();
                                    m65202 = m6520(element3, "SegmentBase");
                                    str7 = str41;
                                    if (m65202.size() > 0) {
                                        str8 = str42;
                                        try {
                                            Element element11 = (Element) m65202.get(0);
                                            arrayList5 = m65202;
                                            stringPair = m6525(element11, m6525);
                                            ArrayList m65209 = m6520(element11, "Initialization");
                                            if (m65209.size() > 0) {
                                                str31 = attribute3;
                                                Element element12 = (Element) m65209.get(0);
                                                String[] split = element12.getAttribute("range").split("-");
                                                vb1Var2 = vb1Var;
                                                if (split.length > 0) {
                                                    str30 = str28;
                                                    charSequence = "video";
                                                    j8 = d43.m4247(split[0], 0L);
                                                } else {
                                                    str30 = str28;
                                                    charSequence = "video";
                                                    j8 = 0;
                                                }
                                                int i16 = i10;
                                                long m4247 = split.length > i16 ? d43.m4247(split[i16], 0L) : 0L;
                                                String attribute14 = element12.getAttribute("sourceURL");
                                                String m4537 = TextUtils.isEmpty(attribute14) ? null : d43.m4537(stringPair.getKey(), attribute14);
                                                if (!element11.hasAttribute("FBFirstSegmentRange") && m4537 != null && !m4537.equals(stringPair.getKey())) {
                                                    ThreadInfo threadInfo3 = new ThreadInfo(arrayList4.size(), "", j8, m4247, 0L);
                                                    threadInfo3.m2642(m4247 > 0);
                                                    threadInfo3.m2660(m4537, e10.m5035(stringPair.getVal(), attribute14));
                                                    threadInfo3.m2664();
                                                    arrayList4.add(threadInfo3);
                                                }
                                            } else {
                                                str30 = str28;
                                                charSequence = "video";
                                                str31 = attribute3;
                                                vb1Var2 = vb1Var;
                                            }
                                        } catch (Throwable th10) {
                                            th = th10;
                                            arrayList3 = arrayList8;
                                            str17 = str49;
                                            hashMap2 = hashMap4;
                                            str18 = str15;
                                            str19 = str50;
                                            element2 = element9;
                                            str21 = str22;
                                            str20 = str23;
                                            str12 = str24;
                                            str16 = str29;
                                            th.printStackTrace();
                                            arrayList8 = arrayList3;
                                            str50 = str19;
                                            hashMap4 = hashMap2;
                                            str15 = str18;
                                            element9 = element2;
                                            str49 = str17;
                                            m44642 = str20;
                                            str43 = str21;
                                            elementsByTagName4 = nodeList;
                                            str45 = str10;
                                            z4 = z;
                                            str46 = str11;
                                            j9 = j;
                                            str42 = str8;
                                            str41 = str7;
                                            i10 = 1;
                                            i14 = i2 + 1;
                                            attribute9 = str16;
                                            str47 = str12;
                                            str44 = str9;
                                        }
                                    } else {
                                        str8 = str42;
                                        str30 = str28;
                                        charSequence = "video";
                                        str31 = attribute3;
                                        arrayList5 = m65202;
                                        vb1Var2 = vb1Var;
                                        stringPair = null;
                                    }
                                    m65203 = m6520(element3, "SegmentList");
                                    if (m65203.size() > 0) {
                                        try {
                                            element5 = (Element) m65203.get(0);
                                            m65207 = m6520(element5, "SegmentURL");
                                        } catch (Throwable th11) {
                                            th = th11;
                                            str40 = str;
                                            arrayList3 = arrayList8;
                                            str17 = str49;
                                            hashMap2 = hashMap4;
                                            str18 = str15;
                                            str19 = str50;
                                            element2 = element9;
                                            str21 = str22;
                                            str20 = str23;
                                            str12 = str24;
                                            str16 = str29;
                                            th.printStackTrace();
                                            arrayList8 = arrayList3;
                                            str50 = str19;
                                            hashMap4 = hashMap2;
                                            str15 = str18;
                                            element9 = element2;
                                            str49 = str17;
                                            m44642 = str20;
                                            str43 = str21;
                                            elementsByTagName4 = nodeList;
                                            str45 = str10;
                                            z4 = z;
                                            str46 = str11;
                                            j9 = j;
                                            str42 = str8;
                                            str41 = str7;
                                            i10 = 1;
                                            i14 = i2 + 1;
                                            attribute9 = str16;
                                            str47 = str12;
                                            str44 = str9;
                                        }
                                        if (m65207.size() > 0) {
                                            StringPair m65256 = m6525(element5, m6525);
                                            String str51 = str25;
                                            String str52 = str26;
                                            String m65233 = m6523(m6523(element5.getAttribute("initialization"), "RepresentationID", str51), "Bandwidth", str52);
                                            if (TextUtils.isEmpty(m65233)) {
                                                ArrayList m652010 = m6520(element5, "Initialization");
                                                if (m652010.size() > 0) {
                                                    Element element13 = (Element) m652010.get(0);
                                                    String[] split2 = element13.getAttribute("range").split("-");
                                                    if (split2.length > 0) {
                                                        charSequence2 = "text";
                                                        j6 = d43.m4247(split2[0], 0L);
                                                    } else {
                                                        charSequence2 = "text";
                                                        j6 = 0;
                                                    }
                                                    if (split2.length > 1) {
                                                        str32 = str52;
                                                        j7 = d43.m4247(split2[1], 0L);
                                                    } else {
                                                        str32 = str52;
                                                        j7 = 0;
                                                    }
                                                    if (!element5.hasAttribute("FBFirstSegmentRange")) {
                                                        String attribute15 = element13.getAttribute("sourceURL");
                                                        if (!TextUtils.isEmpty(attribute15)) {
                                                            ThreadInfo threadInfo4 = new ThreadInfo(arrayList4.size(), "", j6, j7, 0L);
                                                            threadInfo4.m2642(j7 > 0);
                                                            threadInfo4.m2660(d43.m4537(m65256.getKey(), attribute15), e10.m5035(m65256.getVal(), attribute15));
                                                            threadInfo4.m2664();
                                                            arrayList4.add(threadInfo4);
                                                        } else if (!TextUtils.isEmpty(m65256.getKey())) {
                                                            ThreadInfo threadInfo5 = new ThreadInfo(arrayList4.size(), "", j6, j7, 0L);
                                                            threadInfo5.m2642(j7 > 0);
                                                            threadInfo5.m2660(m65256.getKey(), m65256.getVal());
                                                            threadInfo5.m2664();
                                                            arrayList4.add(threadInfo5);
                                                        }
                                                    }
                                                    for (i8 = 0; i8 < m65207.size(); i8++) {
                                                        Element element14 = (Element) m65207.get(i8);
                                                        String m45372 = d43.m4537(m65256.getKey(), element14.getAttribute("media"));
                                                        String m5035 = e10.m5035(m65256.getVal(), element14.getAttribute("media"));
                                                        String attribute16 = element14.getAttribute("mediaRange");
                                                        if (TextUtils.isEmpty(attribute16)) {
                                                            threadInfo2 = new ThreadInfo(arrayList4.size(), "", 0L, 0L, 0L);
                                                        } else {
                                                            String[] split3 = attribute16.split("-");
                                                            threadInfo2 = new ThreadInfo(arrayList4.size(), "", split3.length > 0 ? d43.m4247(split3[0], 0L) : 0L, split3.length > 1 ? d43.m4247(split3[1], 0L) : 0L, 0L);
                                                            threadInfo2.m2642(true);
                                                        }
                                                        threadInfo2.m2660(m45372, m5035);
                                                        arrayList4.add(threadInfo2);
                                                    }
                                                    str37 = str51;
                                                    charSequence3 = "audio";
                                                    element2 = element9;
                                                }
                                            } else {
                                                ThreadInfo threadInfo6 = new ThreadInfo(arrayList4.size(), "", 0L, 0L, 0L);
                                                threadInfo6.m2660(d43.m4537(m65256.getKey(), m65233), e10.m5035(m65256.getVal(), m65233));
                                                threadInfo6.m2664();
                                                arrayList4.add(threadInfo6);
                                            }
                                            charSequence2 = "text";
                                            str32 = str52;
                                            while (i8 < m65207.size()) {
                                            }
                                            str37 = str51;
                                            charSequence3 = "audio";
                                            element2 = element9;
                                        } else {
                                            str40 = str;
                                            element2 = element9;
                                            str12 = str24;
                                            arrayList3 = arrayList8;
                                            str17 = str49;
                                            hashMap2 = hashMap4;
                                            str18 = str15;
                                            str19 = str50;
                                            str21 = str22;
                                            str20 = str23;
                                            str16 = str29;
                                            arrayList8 = arrayList3;
                                            str50 = str19;
                                            hashMap4 = hashMap2;
                                            str15 = str18;
                                            element9 = element2;
                                            str49 = str17;
                                            m44642 = str20;
                                            str43 = str21;
                                            elementsByTagName4 = nodeList;
                                            str45 = str10;
                                            z4 = z;
                                            str46 = str11;
                                            j9 = j;
                                            str42 = str8;
                                            str41 = str7;
                                            i10 = 1;
                                            i14 = i2 + 1;
                                            attribute9 = str16;
                                            str47 = str12;
                                            str44 = str9;
                                        }
                                    } else {
                                        String str53 = str26;
                                        charSequence2 = "text";
                                        str32 = str53;
                                        String str54 = str25;
                                        try {
                                            m65204 = m6520(element3, str9);
                                            str9 = str9;
                                            charSequence3 = "audio";
                                            str33 = "d";
                                            str34 = "Time";
                                            str35 = "t";
                                            str36 = "r";
                                        } catch (Throwable th12) {
                                            th = th12;
                                            str9 = str9;
                                            arrayList3 = arrayList8;
                                            str17 = str49;
                                            hashMap2 = hashMap4;
                                            str18 = str15;
                                            str19 = str50;
                                            element2 = element9;
                                            str21 = str22;
                                            str20 = str23;
                                            str12 = str24;
                                            str16 = str29;
                                            str40 = str;
                                            th.printStackTrace();
                                            arrayList8 = arrayList3;
                                            str50 = str19;
                                            hashMap4 = hashMap2;
                                            str15 = str18;
                                            element9 = element2;
                                            str49 = str17;
                                            m44642 = str20;
                                            str43 = str21;
                                            elementsByTagName4 = nodeList;
                                            str45 = str10;
                                            z4 = z;
                                            str46 = str11;
                                            j9 = j;
                                            str42 = str8;
                                            str41 = str7;
                                            i10 = 1;
                                            i14 = i2 + 1;
                                            attribute9 = str16;
                                            str47 = str12;
                                            str44 = str9;
                                        }
                                        if (m65204.size() > 0) {
                                            try {
                                                element4 = (Element) m65204.get(0);
                                                m65252 = m6525(element4, m6525);
                                                m6523 = m6523(m6523(element4.getAttribute("media"), "RepresentationID", str54), "Bandwidth", str32);
                                                m65232 = m6523(m6523(element4.getAttribute("initialization"), "RepresentationID", str54), "Bandwidth", str32);
                                            } catch (Throwable th13) {
                                                th = th13;
                                                element2 = element9;
                                                str12 = str24;
                                                str40 = str;
                                                arrayList3 = arrayList8;
                                                str17 = str49;
                                                hashMap2 = hashMap4;
                                                str18 = str15;
                                                str19 = str50;
                                                str21 = str22;
                                                str20 = str23;
                                                str16 = str29;
                                                th.printStackTrace();
                                                arrayList8 = arrayList3;
                                                str50 = str19;
                                                hashMap4 = hashMap2;
                                                str15 = str18;
                                                element9 = element2;
                                                str49 = str17;
                                                m44642 = str20;
                                                str43 = str21;
                                                elementsByTagName4 = nodeList;
                                                str45 = str10;
                                                z4 = z;
                                                str46 = str11;
                                                j9 = j;
                                                str42 = str8;
                                                str41 = str7;
                                                i10 = 1;
                                                i14 = i2 + 1;
                                                attribute9 = str16;
                                                str47 = str12;
                                                str44 = str9;
                                            }
                                            if (TextUtils.isEmpty(m65232)) {
                                                ArrayList m652011 = m6520(element4, "Initialization");
                                                if (m652011.size() > 0) {
                                                    Element element15 = (Element) m652011.get(0);
                                                    String[] split4 = element15.getAttribute("range").split("-");
                                                    long m42472 = split4.length > 0 ? d43.m4247(split4[0], 0L) : 0L;
                                                    long m42473 = split4.length > 1 ? d43.m4247(split4[1], 0L) : 0L;
                                                    if (!element4.hasAttribute("FBFirstSegmentRange")) {
                                                        String attribute17 = element15.getAttribute("sourceURL");
                                                        if (!TextUtils.isEmpty(attribute17)) {
                                                            ThreadInfo threadInfo7 = new ThreadInfo(arrayList4.size(), "", m42472, m42473, 0L);
                                                            threadInfo7.m2642(m42473 > 0);
                                                            threadInfo7.m2660(d43.m4537(m65252.getKey(), attribute17), e10.m5035(m65252.getVal(), attribute17));
                                                            threadInfo7.m2664();
                                                            arrayList4.add(threadInfo7);
                                                        } else if (!TextUtils.isEmpty(m65252.getKey())) {
                                                            threadInfo = new ThreadInfo(arrayList4.size(), "", m42472, m42473, 0L);
                                                            threadInfo.m2642(m42473 > 0);
                                                            threadInfo.m2660(m65252.getKey(), m65252.getVal());
                                                        }
                                                    }
                                                }
                                                ArrayList m652012 = m6520(element4, "SegmentTimeline");
                                                m65206 = m652012.size() <= 0 ? m6520((Element) m652012.get(0), "S") : null;
                                                if (m65206 == null && m65206.size() > 0) {
                                                    if (element4.hasAttribute("startNumber")) {
                                                        int m4499 = d43.m4499(0, element4.getAttribute("startNumber"));
                                                        int i17 = 0;
                                                        int i18 = 0;
                                                        while (i17 < m65206.size()) {
                                                            Element element16 = (Element) m65206.get(i17);
                                                            if (i17 != 0) {
                                                                i18++;
                                                            }
                                                            String str55 = str36;
                                                            i18 += d43.m4499(0, element16.getAttribute(str55));
                                                            i17++;
                                                            str36 = str55;
                                                        }
                                                        long j10 = m4499;
                                                        String m45373 = d43.m4537(m65252.getKey(), m6524(j10, m6523, "Number"));
                                                        String m50352 = e10.m5035(m65252.getVal(), m6524(j10, m6523, "Number"));
                                                        ThreadInfo threadInfo8 = new ThreadInfo(arrayList4.size(), "", 0L, 0L, 0L);
                                                        threadInfo8.m2660(m45373, m50352);
                                                        arrayList4.add(threadInfo8);
                                                        int i19 = m4499;
                                                        for (int i20 = 0; i20 < i18; i20++) {
                                                            i19++;
                                                            long j11 = i19;
                                                            String m45374 = d43.m4537(m65252.getKey(), m6524(j11, m6523, "Number"));
                                                            String m50353 = e10.m5035(m65252.getVal(), m6524(j11, m6523, "Number"));
                                                            ThreadInfo threadInfo9 = new ThreadInfo(arrayList4.size(), "", 0L, 0L, 0L);
                                                            threadInfo9.m2660(m45374, m50353);
                                                            arrayList4.add(threadInfo9);
                                                        }
                                                    } else {
                                                        int i21 = 0;
                                                        long j12 = 0;
                                                        while (i21 < m65206.size()) {
                                                            Element element17 = (Element) m65206.get(i21);
                                                            String str56 = str35;
                                                            if (element17.hasAttribute(str56)) {
                                                                j12 = d43.m4247(element17.getAttribute(str56), 0L);
                                                            }
                                                            int m44992 = element17.hasAttribute(str36) ? d43.m4499(0, element17.getAttribute(str36)) + 1 : 1;
                                                            String str57 = str33;
                                                            long m42474 = d43.m4247(element17.getAttribute(str57), 0L);
                                                            int i22 = 0;
                                                            while (i22 < m44992) {
                                                                ArrayList arrayList10 = m65206;
                                                                String str58 = str34;
                                                                String m45375 = d43.m4537(m65252.getKey(), m6524(j12, m6523, str58));
                                                                int i23 = i22;
                                                                String m50354 = e10.m5035(m65252.getVal(), m6524(j12, m6523, str58));
                                                                ThreadInfo threadInfo10 = new ThreadInfo(arrayList4.size(), "", 0L, 0L, 0L);
                                                                threadInfo10.m2660(m45375, m50354);
                                                                arrayList4.add(threadInfo10);
                                                                j12 += m42474;
                                                                i22 = i23 + 1;
                                                                str34 = str58;
                                                                m65206 = arrayList10;
                                                            }
                                                            i21++;
                                                            str35 = str56;
                                                            str33 = str57;
                                                        }
                                                    }
                                                    element2 = element9;
                                                    str12 = str24;
                                                } else {
                                                    if (j > 0) {
                                                        str12 = str24;
                                                        str40 = str;
                                                        str14 = str22;
                                                        z3 = true;
                                                        break;
                                                    }
                                                    long m42475 = d43.m4247(element4.getAttribute("timescale"), 0L);
                                                    str12 = str24;
                                                    try {
                                                        long m42476 = d43.m4247(element4.getAttribute(str12), 0L);
                                                        if (m42475 <= 0 || m42476 <= 0) {
                                                            if (element9 != null) {
                                                                if (m42475 <= 0) {
                                                                    element2 = element9;
                                                                    j4 = m42476;
                                                                    j5 = 0;
                                                                    m42475 = d43.m4247(element2.getAttribute("timescale"), 0L);
                                                                } else {
                                                                    j4 = m42476;
                                                                    j5 = 0;
                                                                    element2 = element9;
                                                                }
                                                                if (j4 <= j5) {
                                                                    j4 = d43.m4247(element2.getAttribute(str12), j5);
                                                                }
                                                            } else {
                                                                j4 = m42476;
                                                                j5 = 0;
                                                                element2 = element9;
                                                            }
                                                            if (m42475 > j5 || element4.hasAttribute("timescale") || (element2 != null && element2.hasAttribute("timescale"))) {
                                                                j2 = m42475;
                                                            }
                                                            if (j2 > 0 && j4 > 0) {
                                                                m42476 = j4;
                                                                m42475 = j2;
                                                            }
                                                            str40 = str;
                                                            str14 = str22;
                                                            z3 = true;
                                                            break;
                                                        }
                                                        element2 = element9;
                                                        try {
                                                            double d2 = m42475;
                                                            double m4497 = d43.m4497(element4.getAttribute("eptDelta")) / d2;
                                                            if (element4.hasAttribute("startNumber")) {
                                                                attribute6 = element4.getAttribute("startNumber");
                                                            } else if (element2 == null || !element2.hasAttribute("startNumber")) {
                                                                i4 = 1;
                                                                ceil = ((int) Math.ceil(((d - m4497) * d2) / m42476)) - 1;
                                                                long j13 = i4;
                                                                String m45376 = d43.m4537(m65252.getKey(), m6524(j13, m6523, "Number"));
                                                                String m50355 = e10.m5035(m65252.getVal(), m6524(j13, m6523, "Number"));
                                                                ThreadInfo threadInfo11 = new ThreadInfo(arrayList4.size(), "", 0L, 0L, 0L);
                                                                threadInfo11.m2660(m45376, m50355);
                                                                arrayList4.add(threadInfo11);
                                                                int i24 = i4;
                                                                for (i5 = 0; i5 < ceil; i5++) {
                                                                    i24++;
                                                                    long j14 = i24;
                                                                    String m45377 = d43.m4537(m65252.getKey(), m6524(j14, m6523, "Number"));
                                                                    String m50356 = e10.m5035(m65252.getVal(), m6524(j14, m6523, "Number"));
                                                                    ThreadInfo threadInfo12 = new ThreadInfo(arrayList4.size(), "", 0L, 0L, 0L);
                                                                    threadInfo12.m2660(m45377, m50356);
                                                                    arrayList4.add(threadInfo12);
                                                                }
                                                            } else {
                                                                attribute6 = element2.getAttribute("startNumber");
                                                            }
                                                            i4 = d43.m4499(0, attribute6);
                                                            ceil = ((int) Math.ceil(((d - m4497) * d2) / m42476)) - 1;
                                                            long j132 = i4;
                                                            String m453762 = d43.m4537(m65252.getKey(), m6524(j132, m6523, "Number"));
                                                            String m503552 = e10.m5035(m65252.getVal(), m6524(j132, m6523, "Number"));
                                                            ThreadInfo threadInfo112 = new ThreadInfo(arrayList4.size(), "", 0L, 0L, 0L);
                                                            threadInfo112.m2660(m453762, m503552);
                                                            arrayList4.add(threadInfo112);
                                                            int i242 = i4;
                                                            while (i5 < ceil) {
                                                            }
                                                        } catch (Throwable th14) {
                                                            th = th14;
                                                            str40 = str;
                                                            arrayList3 = arrayList8;
                                                            str17 = str49;
                                                            hashMap2 = hashMap4;
                                                            str18 = str15;
                                                            str19 = str50;
                                                            str21 = str22;
                                                            str20 = str23;
                                                            str16 = str29;
                                                            th.printStackTrace();
                                                            arrayList8 = arrayList3;
                                                            str50 = str19;
                                                            hashMap4 = hashMap2;
                                                            str15 = str18;
                                                            element9 = element2;
                                                            str49 = str17;
                                                            m44642 = str20;
                                                            str43 = str21;
                                                            elementsByTagName4 = nodeList;
                                                            str45 = str10;
                                                            z4 = z;
                                                            str46 = str11;
                                                            j9 = j;
                                                            str42 = str8;
                                                            str41 = str7;
                                                            i10 = 1;
                                                            i14 = i2 + 1;
                                                            attribute9 = str16;
                                                            str47 = str12;
                                                            str44 = str9;
                                                        }
                                                    } catch (Throwable th15) {
                                                        th = th15;
                                                        element2 = element9;
                                                    }
                                                }
                                                str40 = str;
                                                str37 = str54;
                                                if (arrayList4.size() > 0) {
                                                    try {
                                                        m4536 = d43.m4536(((ThreadInfo) arrayList4.get(0)).m2646(), null, null, str3);
                                                        if (arrayList4.size() > 1 && m4536.toLowerCase(Locale.ROOT).startsWith("init.")) {
                                                            m4536 = d43.m4536(((ThreadInfo) arrayList4.get(1)).m2646(), null, null, str3);
                                                        }
                                                        lowerCase = m4536.toLowerCase(Locale.ROOT);
                                                    } catch (Throwable th16) {
                                                        th = th16;
                                                        arrayList3 = arrayList8;
                                                        str17 = str49;
                                                        hashMap2 = hashMap4;
                                                        str18 = str15;
                                                        str19 = str50;
                                                        str21 = str22;
                                                        str20 = str23;
                                                        str16 = str29;
                                                        th.printStackTrace();
                                                        arrayList8 = arrayList3;
                                                        str50 = str19;
                                                        hashMap4 = hashMap2;
                                                        str15 = str18;
                                                        element9 = element2;
                                                        str49 = str17;
                                                        m44642 = str20;
                                                        str43 = str21;
                                                        elementsByTagName4 = nodeList;
                                                        str45 = str10;
                                                        z4 = z;
                                                        str46 = str11;
                                                        j9 = j;
                                                        str42 = str8;
                                                        str41 = str7;
                                                        i10 = 1;
                                                        i14 = i2 + 1;
                                                        attribute9 = str16;
                                                        str47 = str12;
                                                        str44 = str9;
                                                    }
                                                    if (TextUtils.isEmpty(str30)) {
                                                        str38 = str30;
                                                    } else {
                                                        str38 = str30;
                                                        if (str38.contains(charSequence)) {
                                                            str39 = lowerCase.endsWith(".ts") ? "video/mp2t" : str4;
                                                        } else if (str38.contains(charSequence3)) {
                                                            str39 = lowerCase.endsWith(".ts") ? "audio/mp2t" : "audio/mp4";
                                                        } else if (str38.contains(charSequence2)) {
                                                            str39 = d43.m4429(d43.m4473(9, m4536), "text/vtt");
                                                        }
                                                        if (TextUtils.isEmpty(str39)) {
                                                            str39 = d43.m4429(m4464, str39, str23);
                                                        }
                                                        vb1 vb1Var3 = vb1Var2;
                                                        vb1Var3.m9659(str39);
                                                        vb1Var3.m9646(str39);
                                                        i6 = i3;
                                                        if (i6 == 3) {
                                                            i7 = 1;
                                                            if (d43.m4740(true)) {
                                                                z2 = true;
                                                                vb1Var3.m9653(z2);
                                                                if (i6 == i7) {
                                                                    vb1Var3.m9651(d43.m4740(false));
                                                                    if (vb1Var3.m9634()) {
                                                                        m4429 = ".aac";
                                                                    }
                                                                    vb1Var3.m9657(m4536);
                                                                    str19 = str50;
                                                                    vb1Var3.m9650(i6);
                                                                    if (i6 == 1) {
                                                                        try {
                                                                            arrayList6 = new ArrayList(arrayList4.size());
                                                                        } catch (Throwable th17) {
                                                                            th = th17;
                                                                            arrayList3 = arrayList8;
                                                                            str17 = str49;
                                                                            hashMap2 = hashMap4;
                                                                            str18 = str15;
                                                                            str21 = str22;
                                                                            str20 = str23;
                                                                            str16 = str29;
                                                                            th.printStackTrace();
                                                                            arrayList8 = arrayList3;
                                                                            str50 = str19;
                                                                            hashMap4 = hashMap2;
                                                                            str15 = str18;
                                                                            element9 = element2;
                                                                            str49 = str17;
                                                                            m44642 = str20;
                                                                            str43 = str21;
                                                                            elementsByTagName4 = nodeList;
                                                                            str45 = str10;
                                                                            z4 = z;
                                                                            str46 = str11;
                                                                            j9 = j;
                                                                            str42 = str8;
                                                                            str41 = str7;
                                                                            i10 = 1;
                                                                            i14 = i2 + 1;
                                                                            attribute9 = str16;
                                                                            str47 = str12;
                                                                            str44 = str9;
                                                                        }
                                                                    } else {
                                                                        arrayList6 = null;
                                                                    }
                                                                    it = arrayList4.iterator();
                                                                    while (it.hasNext()) {
                                                                        ThreadInfo threadInfo13 = (ThreadInfo) it.next();
                                                                        vb1Var3.m9644(threadInfo13);
                                                                        if (arrayList6 != null) {
                                                                            ThreadInfo m2657 = threadInfo13.m2657();
                                                                            m2657.m2661(1);
                                                                            arrayList6.add(m2657);
                                                                        }
                                                                    }
                                                                    HashMap hashMap5 = new HashMap(11);
                                                                    hashMap5.put("v", HomeTabInfo.DOWNLOADING_FRAG_POS);
                                                                    str18 = str15;
                                                                    hashMap5.put("mdur", str18);
                                                                    str17 = str49;
                                                                    hashMap5.put("pdur", str17);
                                                                    hashMap5.put("repid", str37);
                                                                    str20 = str23;
                                                                    hashMap5.put("actype", str20);
                                                                    hashMap5.put("rctype", m4464);
                                                                    hashMap5.put("cctype", str38);
                                                                    String str59 = str8;
                                                                    hashMap5.put(str59, str31);
                                                                    hashMap5.put(str7, attribute4);
                                                                    str21 = str22;
                                                                    hashMap5.put(str21, str32);
                                                                    hashMap5.put("tcount", String.valueOf(arrayList4.size()));
                                                                    vb1Var3.f15142 = d43.m4565().m10100(hashMap5);
                                                                    if (arrayList6 != null) {
                                                                        try {
                                                                            str8 = str59;
                                                                            str7 = str7;
                                                                            try {
                                                                                str16 = str29;
                                                                                try {
                                                                                    hashMap2 = hashMap4;
                                                                                    try {
                                                                                        hashMap2.put(arrayList6, new du2(str16, vb1Var3.m9639(), Long.valueOf(vb1Var3.f15136)));
                                                                                    } catch (Throwable th18) {
                                                                                        th = th18;
                                                                                        arrayList3 = arrayList8;
                                                                                        th.printStackTrace();
                                                                                        arrayList8 = arrayList3;
                                                                                        str50 = str19;
                                                                                        hashMap4 = hashMap2;
                                                                                        str15 = str18;
                                                                                        element9 = element2;
                                                                                        str49 = str17;
                                                                                        m44642 = str20;
                                                                                        str43 = str21;
                                                                                        elementsByTagName4 = nodeList;
                                                                                        str45 = str10;
                                                                                        z4 = z;
                                                                                        str46 = str11;
                                                                                        j9 = j;
                                                                                        str42 = str8;
                                                                                        str41 = str7;
                                                                                        i10 = 1;
                                                                                        i14 = i2 + 1;
                                                                                        attribute9 = str16;
                                                                                        str47 = str12;
                                                                                        str44 = str9;
                                                                                    }
                                                                                } catch (Throwable th19) {
                                                                                    th = th19;
                                                                                    hashMap2 = hashMap4;
                                                                                }
                                                                            } catch (Throwable th20) {
                                                                                th = th20;
                                                                                hashMap2 = hashMap4;
                                                                                str16 = str29;
                                                                                arrayList3 = arrayList8;
                                                                                th.printStackTrace();
                                                                                arrayList8 = arrayList3;
                                                                                str50 = str19;
                                                                                hashMap4 = hashMap2;
                                                                                str15 = str18;
                                                                                element9 = element2;
                                                                                str49 = str17;
                                                                                m44642 = str20;
                                                                                str43 = str21;
                                                                                elementsByTagName4 = nodeList;
                                                                                str45 = str10;
                                                                                z4 = z;
                                                                                str46 = str11;
                                                                                j9 = j;
                                                                                str42 = str8;
                                                                                str41 = str7;
                                                                                i10 = 1;
                                                                                i14 = i2 + 1;
                                                                                attribute9 = str16;
                                                                                str47 = str12;
                                                                                str44 = str9;
                                                                            }
                                                                        } catch (Throwable th21) {
                                                                            th = th21;
                                                                            str8 = str59;
                                                                            str7 = str7;
                                                                        }
                                                                    } else {
                                                                        str8 = str59;
                                                                        str7 = str7;
                                                                        hashMap2 = hashMap4;
                                                                        str16 = str29;
                                                                    }
                                                                    arrayList3 = arrayList8;
                                                                    arrayList3.add(vb1Var3);
                                                                    arrayList8 = arrayList3;
                                                                    str50 = str19;
                                                                    hashMap4 = hashMap2;
                                                                    str15 = str18;
                                                                    element9 = element2;
                                                                    str49 = str17;
                                                                    m44642 = str20;
                                                                    str43 = str21;
                                                                    elementsByTagName4 = nodeList;
                                                                    str45 = str10;
                                                                    z4 = z;
                                                                    str46 = str11;
                                                                    j9 = j;
                                                                    str42 = str8;
                                                                    str41 = str7;
                                                                    i10 = 1;
                                                                    i14 = i2 + 1;
                                                                    attribute9 = str16;
                                                                    str47 = str12;
                                                                    str44 = str9;
                                                                } else if (i6 == 3) {
                                                                    m4429 = d43.m4429(d43.m4547(str39), ".srt");
                                                                } else {
                                                                    if (vb1Var3.m9635()) {
                                                                        str19 = str50;
                                                                        vb1Var3.m9657(d43.m4587(m4536, str19));
                                                                    } else {
                                                                        str19 = str50;
                                                                        vb1Var3.m9657(m4536);
                                                                    }
                                                                    vb1Var3.m9650(i6);
                                                                    if (i6 == 1) {
                                                                    }
                                                                    it = arrayList4.iterator();
                                                                    while (it.hasNext()) {
                                                                    }
                                                                    HashMap hashMap52 = new HashMap(11);
                                                                    hashMap52.put("v", HomeTabInfo.DOWNLOADING_FRAG_POS);
                                                                    str18 = str15;
                                                                    hashMap52.put("mdur", str18);
                                                                    str17 = str49;
                                                                    hashMap52.put("pdur", str17);
                                                                    hashMap52.put("repid", str37);
                                                                    str20 = str23;
                                                                    hashMap52.put("actype", str20);
                                                                    hashMap52.put("rctype", m4464);
                                                                    hashMap52.put("cctype", str38);
                                                                    String str592 = str8;
                                                                    hashMap52.put(str592, str31);
                                                                    hashMap52.put(str7, attribute4);
                                                                    str21 = str22;
                                                                    hashMap52.put(str21, str32);
                                                                    hashMap52.put("tcount", String.valueOf(arrayList4.size()));
                                                                    vb1Var3.f15142 = d43.m4565().m10100(hashMap52);
                                                                    if (arrayList6 != null) {
                                                                    }
                                                                    arrayList3 = arrayList8;
                                                                    arrayList3.add(vb1Var3);
                                                                    arrayList8 = arrayList3;
                                                                    str50 = str19;
                                                                    hashMap4 = hashMap2;
                                                                    str15 = str18;
                                                                    element9 = element2;
                                                                    str49 = str17;
                                                                    m44642 = str20;
                                                                    str43 = str21;
                                                                    elementsByTagName4 = nodeList;
                                                                    str45 = str10;
                                                                    z4 = z;
                                                                    str46 = str11;
                                                                    j9 = j;
                                                                    str42 = str8;
                                                                    str41 = str7;
                                                                    i10 = 1;
                                                                    i14 = i2 + 1;
                                                                    attribute9 = str16;
                                                                    str47 = str12;
                                                                    str44 = str9;
                                                                }
                                                                m4536 = d43.m4587(m4536, m4429);
                                                                vb1Var3.m9657(m4536);
                                                                str19 = str50;
                                                                vb1Var3.m9650(i6);
                                                                if (i6 == 1) {
                                                                }
                                                                it = arrayList4.iterator();
                                                                while (it.hasNext()) {
                                                                }
                                                                HashMap hashMap522 = new HashMap(11);
                                                                hashMap522.put("v", HomeTabInfo.DOWNLOADING_FRAG_POS);
                                                                str18 = str15;
                                                                hashMap522.put("mdur", str18);
                                                                str17 = str49;
                                                                hashMap522.put("pdur", str17);
                                                                hashMap522.put("repid", str37);
                                                                str20 = str23;
                                                                hashMap522.put("actype", str20);
                                                                hashMap522.put("rctype", m4464);
                                                                hashMap522.put("cctype", str38);
                                                                String str5922 = str8;
                                                                hashMap522.put(str5922, str31);
                                                                hashMap522.put(str7, attribute4);
                                                                str21 = str22;
                                                                hashMap522.put(str21, str32);
                                                                hashMap522.put("tcount", String.valueOf(arrayList4.size()));
                                                                vb1Var3.f15142 = d43.m4565().m10100(hashMap522);
                                                                if (arrayList6 != null) {
                                                                }
                                                                arrayList3 = arrayList8;
                                                                arrayList3.add(vb1Var3);
                                                                arrayList8 = arrayList3;
                                                                str50 = str19;
                                                                hashMap4 = hashMap2;
                                                                str15 = str18;
                                                                element9 = element2;
                                                                str49 = str17;
                                                                m44642 = str20;
                                                                str43 = str21;
                                                                elementsByTagName4 = nodeList;
                                                                str45 = str10;
                                                                z4 = z;
                                                                str46 = str11;
                                                                j9 = j;
                                                                str42 = str8;
                                                                str41 = str7;
                                                                i10 = 1;
                                                                i14 = i2 + 1;
                                                                attribute9 = str16;
                                                                str47 = str12;
                                                                str44 = str9;
                                                            }
                                                        } else {
                                                            i7 = 1;
                                                        }
                                                        z2 = false;
                                                        vb1Var3.m9653(z2);
                                                        if (i6 == i7) {
                                                        }
                                                        m4536 = d43.m4587(m4536, m4429);
                                                        vb1Var3.m9657(m4536);
                                                        str19 = str50;
                                                        vb1Var3.m9650(i6);
                                                        if (i6 == 1) {
                                                        }
                                                        it = arrayList4.iterator();
                                                        while (it.hasNext()) {
                                                        }
                                                        HashMap hashMap5222 = new HashMap(11);
                                                        hashMap5222.put("v", HomeTabInfo.DOWNLOADING_FRAG_POS);
                                                        str18 = str15;
                                                        hashMap5222.put("mdur", str18);
                                                        str17 = str49;
                                                        hashMap5222.put("pdur", str17);
                                                        hashMap5222.put("repid", str37);
                                                        str20 = str23;
                                                        hashMap5222.put("actype", str20);
                                                        hashMap5222.put("rctype", m4464);
                                                        hashMap5222.put("cctype", str38);
                                                        String str59222 = str8;
                                                        hashMap5222.put(str59222, str31);
                                                        hashMap5222.put(str7, attribute4);
                                                        str21 = str22;
                                                        hashMap5222.put(str21, str32);
                                                        hashMap5222.put("tcount", String.valueOf(arrayList4.size()));
                                                        vb1Var3.f15142 = d43.m4565().m10100(hashMap5222);
                                                        if (arrayList6 != null) {
                                                        }
                                                        arrayList3 = arrayList8;
                                                        arrayList3.add(vb1Var3);
                                                        arrayList8 = arrayList3;
                                                        str50 = str19;
                                                        hashMap4 = hashMap2;
                                                        str15 = str18;
                                                        element9 = element2;
                                                        str49 = str17;
                                                        m44642 = str20;
                                                        str43 = str21;
                                                        elementsByTagName4 = nodeList;
                                                        str45 = str10;
                                                        z4 = z;
                                                        str46 = str11;
                                                        j9 = j;
                                                        str42 = str8;
                                                        str41 = str7;
                                                        i10 = 1;
                                                        i14 = i2 + 1;
                                                        attribute9 = str16;
                                                        str47 = str12;
                                                        str44 = str9;
                                                    }
                                                    str39 = null;
                                                    if (TextUtils.isEmpty(str39)) {
                                                    }
                                                    vb1 vb1Var32 = vb1Var2;
                                                    vb1Var32.m9659(str39);
                                                    vb1Var32.m9646(str39);
                                                    i6 = i3;
                                                    if (i6 == 3) {
                                                    }
                                                    z2 = false;
                                                    vb1Var32.m9653(z2);
                                                    if (i6 == i7) {
                                                    }
                                                    m4536 = d43.m4587(m4536, m4429);
                                                    vb1Var32.m9657(m4536);
                                                    str19 = str50;
                                                    vb1Var32.m9650(i6);
                                                    if (i6 == 1) {
                                                    }
                                                    it = arrayList4.iterator();
                                                    while (it.hasNext()) {
                                                    }
                                                    HashMap hashMap52222 = new HashMap(11);
                                                    hashMap52222.put("v", HomeTabInfo.DOWNLOADING_FRAG_POS);
                                                    str18 = str15;
                                                    hashMap52222.put("mdur", str18);
                                                    str17 = str49;
                                                    hashMap52222.put("pdur", str17);
                                                    hashMap52222.put("repid", str37);
                                                    str20 = str23;
                                                    hashMap52222.put("actype", str20);
                                                    hashMap52222.put("rctype", m4464);
                                                    hashMap52222.put("cctype", str38);
                                                    String str592222 = str8;
                                                    hashMap52222.put(str592222, str31);
                                                    hashMap52222.put(str7, attribute4);
                                                    str21 = str22;
                                                    hashMap52222.put(str21, str32);
                                                    hashMap52222.put("tcount", String.valueOf(arrayList4.size()));
                                                    vb1Var32.f15142 = d43.m4565().m10100(hashMap52222);
                                                    if (arrayList6 != null) {
                                                    }
                                                    arrayList3 = arrayList8;
                                                    arrayList3.add(vb1Var32);
                                                    arrayList8 = arrayList3;
                                                    str50 = str19;
                                                    hashMap4 = hashMap2;
                                                    str15 = str18;
                                                    element9 = element2;
                                                    str49 = str17;
                                                    m44642 = str20;
                                                    str43 = str21;
                                                    elementsByTagName4 = nodeList;
                                                    str45 = str10;
                                                    z4 = z;
                                                    str46 = str11;
                                                    j9 = j;
                                                    str42 = str8;
                                                    str41 = str7;
                                                    i10 = 1;
                                                    i14 = i2 + 1;
                                                    attribute9 = str16;
                                                    str47 = str12;
                                                    str44 = str9;
                                                }
                                                arrayList3 = arrayList8;
                                                str17 = str49;
                                                hashMap2 = hashMap4;
                                                str18 = str15;
                                                str19 = str50;
                                                str21 = str22;
                                                str20 = str23;
                                                str16 = str29;
                                                arrayList8 = arrayList3;
                                                str50 = str19;
                                                hashMap4 = hashMap2;
                                                str15 = str18;
                                                element9 = element2;
                                                str49 = str17;
                                                m44642 = str20;
                                                str43 = str21;
                                                elementsByTagName4 = nodeList;
                                                str45 = str10;
                                                z4 = z;
                                                str46 = str11;
                                                j9 = j;
                                                str42 = str8;
                                                str41 = str7;
                                                i10 = 1;
                                                i14 = i2 + 1;
                                                attribute9 = str16;
                                                str47 = str12;
                                                str44 = str9;
                                            } else {
                                                threadInfo = new ThreadInfo(arrayList4.size(), "", 0L, 0L, 0L);
                                                threadInfo.m2660(d43.m4537(m65252.getKey(), m65232), e10.m5035(m65252.getVal(), m65232));
                                            }
                                            threadInfo.m2664();
                                            arrayList4.add(threadInfo);
                                            ArrayList m6520122 = m6520(element4, "SegmentTimeline");
                                            if (m6520122.size() <= 0) {
                                            }
                                            if (m65206 == null) {
                                            }
                                            if (j > 0) {
                                            }
                                        } else {
                                            element2 = element9;
                                            String str60 = str34;
                                            try {
                                            } catch (Throwable th22) {
                                                th = th22;
                                                str40 = str;
                                                arrayList3 = arrayList8;
                                                str17 = str49;
                                                hashMap2 = hashMap4;
                                                str18 = str15;
                                                str19 = str50;
                                                str21 = str22;
                                                str20 = str23;
                                                str12 = str24;
                                                str16 = str29;
                                                th.printStackTrace();
                                                arrayList8 = arrayList3;
                                                str50 = str19;
                                                hashMap4 = hashMap2;
                                                str15 = str18;
                                                element9 = element2;
                                                str49 = str17;
                                                m44642 = str20;
                                                str43 = str21;
                                                elementsByTagName4 = nodeList;
                                                str45 = str10;
                                                z4 = z;
                                                str46 = str11;
                                                j9 = j;
                                                str42 = str8;
                                                str41 = str7;
                                                i10 = 1;
                                                i14 = i2 + 1;
                                                attribute9 = str16;
                                                str47 = str12;
                                                str44 = str9;
                                            }
                                            if (arrayList5.size() > 0) {
                                                ThreadInfo threadInfo14 = new ThreadInfo(arrayList4.size(), "", 0L, 0L, 0L);
                                                threadInfo14.m2660(stringPair.getKey(), stringPair.getVal());
                                                arrayList4.add(threadInfo14);
                                                str37 = str54;
                                            } else {
                                                if (element2 != null) {
                                                    try {
                                                        StringPair m65257 = m6525(element2, m65255);
                                                        String m65234 = m6523(m6523(element2.getAttribute("media"), "RepresentationID", str54), "Bandwidth", str32);
                                                        String m65235 = m6523(m6523(element2.getAttribute("initialization"), "RepresentationID", str54), "Bandwidth", str32);
                                                        if (TextUtils.isEmpty(m65235)) {
                                                            ArrayList m652013 = m6520(element2, "Initialization");
                                                            if (m652013.size() > 0) {
                                                                Element element18 = (Element) m652013.get(0);
                                                                String[] split5 = element18.getAttribute("range").split("-");
                                                                if (split5.length > 0) {
                                                                    stringPair2 = m65257;
                                                                    str37 = str54;
                                                                    j3 = d43.m4247(split5[0], 0L);
                                                                } else {
                                                                    stringPair2 = m65257;
                                                                    str37 = str54;
                                                                    j3 = 0;
                                                                }
                                                                long m42477 = split5.length > 1 ? d43.m4247(split5[1], 0L) : 0L;
                                                                if (!element2.hasAttribute("FBFirstSegmentRange")) {
                                                                    String attribute18 = element18.getAttribute("sourceURL");
                                                                    if (!TextUtils.isEmpty(attribute18)) {
                                                                        ThreadInfo threadInfo15 = new ThreadInfo(arrayList4.size(), "", j3, m42477, 0L);
                                                                        threadInfo15.m2642(m42477 > 0);
                                                                        threadInfo15.m2660(d43.m4537(stringPair2.getKey(), attribute18), e10.m5035(stringPair2.getVal(), attribute18));
                                                                        threadInfo15.m2664();
                                                                        arrayList4.add(threadInfo15);
                                                                    } else if (!TextUtils.isEmpty(stringPair2.getKey())) {
                                                                        ThreadInfo threadInfo16 = new ThreadInfo(arrayList4.size(), "", j3, m42477, 0L);
                                                                        threadInfo16.m2642(m42477 > 0);
                                                                        threadInfo16.m2660(stringPair2.getKey(), stringPair2.getVal());
                                                                        threadInfo16.m2664();
                                                                        arrayList4.add(threadInfo16);
                                                                    }
                                                                }
                                                                ArrayList m652014 = m6520(element2, "SegmentTimeline");
                                                                m65205 = m652014.size() <= 0 ? m6520((Element) m652014.get(0), "S") : null;
                                                                if (m65205 != null || m65205.size() <= 0) {
                                                                    if (j > 0) {
                                                                        str12 = str24;
                                                                        str40 = str;
                                                                        str14 = str22;
                                                                        z3 = true;
                                                                        break;
                                                                    }
                                                                    str12 = str24;
                                                                    long m42478 = element2.hasAttribute("timescale") ? d43.m4247(element2.getAttribute("timescale"), 0L) : 1L;
                                                                    long m42479 = d43.m4247(element2.getAttribute(str12), 0L);
                                                                    if (m42478 > 0 && m42479 > 0) {
                                                                        double d3 = m42478;
                                                                        double m44972 = d43.m4497(element2.getAttribute("eptDelta")) / d3;
                                                                        int m44993 = element2.hasAttribute("startNumber") ? d43.m4499(0, element2.getAttribute("startNumber")) : 1;
                                                                        int ceil2 = ((int) Math.ceil(((d - m44972) * d3) / m42479)) - 1;
                                                                        long j15 = m44993;
                                                                        String m45378 = d43.m4537(stringPair2.getKey(), m6524(j15, m65234, "Number"));
                                                                        String m50357 = e10.m5035(stringPair2.getVal(), m6524(j15, m65234, "Number"));
                                                                        ThreadInfo threadInfo17 = new ThreadInfo(arrayList4.size(), "", 0L, 0L, 0L);
                                                                        threadInfo17.m2660(m45378, m50357);
                                                                        arrayList4.add(threadInfo17);
                                                                        for (int i25 = 0; i25 < ceil2; i25++) {
                                                                            m44993++;
                                                                            long j16 = m44993;
                                                                            String m45379 = d43.m4537(stringPair2.getKey(), m6524(j16, m65234, "Number"));
                                                                            String m50358 = e10.m5035(stringPair2.getVal(), m6524(j16, m65234, "Number"));
                                                                            ThreadInfo threadInfo18 = new ThreadInfo(arrayList4.size(), "", 0L, 0L, 0L);
                                                                            threadInfo18.m2660(m45379, m50358);
                                                                            arrayList4.add(threadInfo18);
                                                                        }
                                                                    }
                                                                    str40 = str;
                                                                    str14 = str22;
                                                                    z3 = true;
                                                                    break;
                                                                }
                                                                if (element2.hasAttribute("startNumber")) {
                                                                    int m44994 = d43.m4499(0, element2.getAttribute("startNumber"));
                                                                    int i26 = 0;
                                                                    int i27 = 0;
                                                                    while (i26 < m65205.size()) {
                                                                        Element element19 = (Element) m65205.get(i26);
                                                                        if (i26 != 0) {
                                                                            i27++;
                                                                        }
                                                                        String str61 = str36;
                                                                        i27 += d43.m4499(0, element19.getAttribute(str61));
                                                                        i26++;
                                                                        str36 = str61;
                                                                    }
                                                                    long j17 = m44994;
                                                                    String m453710 = d43.m4537(stringPair2.getKey(), m6524(j17, m65234, "Number"));
                                                                    String m50359 = e10.m5035(stringPair2.getVal(), m6524(j17, m65234, "Number"));
                                                                    ThreadInfo threadInfo19 = new ThreadInfo(arrayList4.size(), "", 0L, 0L, 0L);
                                                                    threadInfo19.m2660(m453710, m50359);
                                                                    arrayList4.add(threadInfo19);
                                                                    for (int i28 = 0; i28 < i27; i28++) {
                                                                        m44994++;
                                                                        long j18 = m44994;
                                                                        String m453711 = d43.m4537(stringPair2.getKey(), m6524(j18, m65234, "Number"));
                                                                        String m503510 = e10.m5035(stringPair2.getVal(), m6524(j18, m65234, "Number"));
                                                                        ThreadInfo threadInfo20 = new ThreadInfo(arrayList4.size(), "", 0L, 0L, 0L);
                                                                        threadInfo20.m2660(m453711, m503510);
                                                                        arrayList4.add(threadInfo20);
                                                                    }
                                                                } else {
                                                                    int i29 = 0;
                                                                    long j19 = 0;
                                                                    while (i29 < m65205.size()) {
                                                                        Element element20 = (Element) m65205.get(i29);
                                                                        String str62 = str35;
                                                                        if (element20.hasAttribute(str62)) {
                                                                            j19 = d43.m4247(element20.getAttribute(str62), 0L);
                                                                        }
                                                                        int m44995 = element20.hasAttribute(str36) ? d43.m4499(0, element20.getAttribute(str36)) + 1 : 1;
                                                                        String str63 = str33;
                                                                        long m424710 = d43.m4247(element20.getAttribute(str63), 0L);
                                                                        long j20 = j19;
                                                                        int i30 = 0;
                                                                        while (i30 < m44995) {
                                                                            int i31 = i29;
                                                                            String str64 = str60;
                                                                            String m453712 = d43.m4537(stringPair2.getKey(), m6524(j20, m65234, str64));
                                                                            int i32 = i30;
                                                                            String m503511 = e10.m5035(stringPair2.getVal(), m6524(j20, m65234, str64));
                                                                            ThreadInfo threadInfo21 = new ThreadInfo(arrayList4.size(), "", 0L, 0L, 0L);
                                                                            threadInfo21.m2660(m453712, m503511);
                                                                            arrayList4.add(threadInfo21);
                                                                            j20 += m424710;
                                                                            i30 = i32 + 1;
                                                                            str60 = str64;
                                                                            i29 = i31;
                                                                        }
                                                                        i29++;
                                                                        j19 = j20;
                                                                        str35 = str62;
                                                                        str33 = str63;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            ThreadInfo threadInfo22 = new ThreadInfo(arrayList4.size(), "", 0L, 0L, 0L);
                                                            threadInfo22.m2660(d43.m4537(m65257.getKey(), m65235), e10.m5035(m65257.getVal(), m65235));
                                                            threadInfo22.m2664();
                                                            arrayList4.add(threadInfo22);
                                                        }
                                                        stringPair2 = m65257;
                                                        str37 = str54;
                                                        ArrayList m6520142 = m6520(element2, "SegmentTimeline");
                                                        if (m6520142.size() <= 0) {
                                                        }
                                                        if (m65205 != null) {
                                                        }
                                                        if (j > 0) {
                                                        }
                                                    } catch (Throwable th23) {
                                                        th = th23;
                                                        str12 = str24;
                                                        str40 = str;
                                                        arrayList3 = arrayList8;
                                                        str17 = str49;
                                                        hashMap2 = hashMap4;
                                                        str18 = str15;
                                                        str19 = str50;
                                                        str21 = str22;
                                                        str20 = str23;
                                                        str16 = str29;
                                                        th.printStackTrace();
                                                        arrayList8 = arrayList3;
                                                        str50 = str19;
                                                        hashMap4 = hashMap2;
                                                        str15 = str18;
                                                        element9 = element2;
                                                        str49 = str17;
                                                        m44642 = str20;
                                                        str43 = str21;
                                                        elementsByTagName4 = nodeList;
                                                        str45 = str10;
                                                        z4 = z;
                                                        str46 = str11;
                                                        j9 = j;
                                                        str42 = str8;
                                                        str41 = str7;
                                                        i10 = 1;
                                                        i14 = i2 + 1;
                                                        attribute9 = str16;
                                                        str47 = str12;
                                                        str44 = str9;
                                                    }
                                                } else {
                                                    str37 = str54;
                                                    str12 = str24;
                                                    if (m6525.getKey().length() > 0) {
                                                        str40 = str;
                                                        if (!str40.equals(m6525.getKey())) {
                                                            ThreadInfo threadInfo23 = new ThreadInfo(arrayList4.size(), "", 0L, 0L, 0L);
                                                            threadInfo23.m2660(m6525.getKey(), m6525.getVal());
                                                            arrayList4.add(threadInfo23);
                                                        }
                                                        if (arrayList4.size() > 0) {
                                                        }
                                                        arrayList3 = arrayList8;
                                                        str17 = str49;
                                                        hashMap2 = hashMap4;
                                                        str18 = str15;
                                                        str19 = str50;
                                                        str21 = str22;
                                                        str20 = str23;
                                                        str16 = str29;
                                                        arrayList8 = arrayList3;
                                                        str50 = str19;
                                                        hashMap4 = hashMap2;
                                                        str15 = str18;
                                                        element9 = element2;
                                                        str49 = str17;
                                                        m44642 = str20;
                                                        str43 = str21;
                                                        elementsByTagName4 = nodeList;
                                                        str45 = str10;
                                                        z4 = z;
                                                        str46 = str11;
                                                        j9 = j;
                                                        str42 = str8;
                                                        str41 = str7;
                                                        i10 = 1;
                                                        i14 = i2 + 1;
                                                        attribute9 = str16;
                                                        str47 = str12;
                                                        str44 = str9;
                                                    }
                                                }
                                                str40 = str;
                                                if (arrayList4.size() > 0) {
                                                }
                                                arrayList3 = arrayList8;
                                                str17 = str49;
                                                hashMap2 = hashMap4;
                                                str18 = str15;
                                                str19 = str50;
                                                str21 = str22;
                                                str20 = str23;
                                                str16 = str29;
                                                arrayList8 = arrayList3;
                                                str50 = str19;
                                                hashMap4 = hashMap2;
                                                str15 = str18;
                                                element9 = element2;
                                                str49 = str17;
                                                m44642 = str20;
                                                str43 = str21;
                                                elementsByTagName4 = nodeList;
                                                str45 = str10;
                                                z4 = z;
                                                str46 = str11;
                                                j9 = j;
                                                str42 = str8;
                                                str41 = str7;
                                                i10 = 1;
                                                i14 = i2 + 1;
                                                attribute9 = str16;
                                                str47 = str12;
                                                str44 = str9;
                                            }
                                        }
                                    }
                                    str40 = str;
                                    str12 = str24;
                                    if (arrayList4.size() > 0) {
                                    }
                                    arrayList3 = arrayList8;
                                    str17 = str49;
                                    hashMap2 = hashMap4;
                                    str18 = str15;
                                    str19 = str50;
                                    str21 = str22;
                                    str20 = str23;
                                    str16 = str29;
                                    arrayList8 = arrayList3;
                                    str50 = str19;
                                    hashMap4 = hashMap2;
                                    str15 = str18;
                                    element9 = element2;
                                    str49 = str17;
                                    m44642 = str20;
                                    str43 = str21;
                                    elementsByTagName4 = nodeList;
                                    str45 = str10;
                                    z4 = z;
                                    str46 = str11;
                                    j9 = j;
                                    str42 = str8;
                                    str41 = str7;
                                    i10 = 1;
                                    i14 = i2 + 1;
                                    attribute9 = str16;
                                    str47 = str12;
                                    str44 = str9;
                                }
                            }
                            z = z4;
                            arrayList4 = new ArrayList();
                            m65202 = m6520(element3, "SegmentBase");
                            str7 = str41;
                            if (m65202.size() > 0) {
                            }
                            m65203 = m6520(element3, "SegmentList");
                            if (m65203.size() > 0) {
                            }
                            str40 = str;
                            str12 = str24;
                            if (arrayList4.size() > 0) {
                            }
                            arrayList3 = arrayList8;
                            str17 = str49;
                            hashMap2 = hashMap4;
                            str18 = str15;
                            str19 = str50;
                            str21 = str22;
                            str20 = str23;
                            str16 = str29;
                            arrayList8 = arrayList3;
                            str50 = str19;
                            hashMap4 = hashMap2;
                            str15 = str18;
                            element9 = element2;
                            str49 = str17;
                            m44642 = str20;
                            str43 = str21;
                            elementsByTagName4 = nodeList;
                            str45 = str10;
                            z4 = z;
                            str46 = str11;
                            j9 = j;
                            str42 = str8;
                            str41 = str7;
                            i10 = 1;
                            i14 = i2 + 1;
                            attribute9 = str16;
                            str47 = str12;
                            str44 = str9;
                        } else {
                            str25 = attribute;
                            str26 = attribute2;
                            str27 = attribute9;
                        }
                        str28 = "";
                        vb1Var = new vb1(str40);
                        vb1Var.m9655(z4);
                        vb1Var.m9649();
                        d = j9;
                        vb1Var.m9647(d);
                        str10 = str45;
                        str11 = str46;
                        CharSequence[] charSequenceArr32 = new CharSequence[3];
                        charSequenceArr32[0] = m4464;
                        charSequenceArr32[i10] = str28;
                        charSequenceArr32[2] = str23;
                        m6518 = m6518(d43.m4429(charSequenceArr32));
                        vb1Var.m9650(m6518);
                        if (m6518 == 3) {
                        }
                        attribute3 = element3.getAttribute(str42);
                        attribute4 = element3.getAttribute(str41);
                        j = j9;
                        str29 = str27;
                        vb1Var.m9648(str29);
                        attribute5 = element3.getAttribute("FBQualityLabel");
                        if (!TextUtils.isEmpty(attribute3)) {
                        }
                        z = z4;
                        arrayList4 = new ArrayList();
                        m65202 = m6520(element3, "SegmentBase");
                        str7 = str41;
                        if (m65202.size() > 0) {
                        }
                        m65203 = m6520(element3, "SegmentList");
                        if (m65203.size() > 0) {
                        }
                        str40 = str;
                        str12 = str24;
                        if (arrayList4.size() > 0) {
                        }
                        arrayList3 = arrayList8;
                        str17 = str49;
                        hashMap2 = hashMap4;
                        str18 = str15;
                        str19 = str50;
                        str21 = str22;
                        str20 = str23;
                        str16 = str29;
                        arrayList8 = arrayList3;
                        str50 = str19;
                        hashMap4 = hashMap2;
                        str15 = str18;
                        element9 = element2;
                        str49 = str17;
                        m44642 = str20;
                        str43 = str21;
                        elementsByTagName4 = nodeList;
                        str45 = str10;
                        z4 = z;
                        str46 = str11;
                        j9 = j;
                        str42 = str8;
                        str41 = str7;
                        i10 = 1;
                        i14 = i2 + 1;
                        attribute9 = str16;
                        str47 = str12;
                        str44 = str9;
                    }
                    str7 = str41;
                    str8 = str42;
                    str14 = str43;
                    str9 = str44;
                    str10 = str45;
                    str11 = str46;
                    str12 = str47;
                    j = j9;
                    arrayList2 = arrayList8;
                    String str65 = str49;
                    hashMap = hashMap4;
                    str13 = str15;
                    str5 = str50;
                    if (z3) {
                        break;
                    }
                    i12 = i13 + 1;
                    arrayList8 = arrayList2;
                    str47 = str12;
                    hashMap4 = hashMap;
                    str49 = str65;
                    str43 = str14;
                    elementsByTagName3 = nodeList3;
                    str45 = str10;
                    str44 = str9;
                    str46 = str11;
                    str41 = str7;
                    i10 = 1;
                    str48 = str5;
                    attribute7 = str13;
                    j9 = j;
                    str42 = str8;
                }
                if (z3) {
                    break;
                }
                i9 = i11 + 1;
                str47 = str12;
                hashMap3 = hashMap;
                attribute7 = str13;
                str43 = str14;
                elementsByTagName2 = nodeList2;
                str45 = str10;
                str44 = str9;
                str46 = str11;
                str42 = str8;
                str41 = str7;
                arrayList7 = arrayList2;
            }
            if (hashMap.size() > 0) {
                int size = (arrayList2.size() - hashMap.size()) * hashMap.size();
                ArrayList arrayList11 = size > 0 ? new ArrayList(size) : new ArrayList();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    vb1 vb1Var4 = (vb1) it2.next();
                    if (vb1Var4.m9630(false) == 2) {
                        if (!d43.m4740(false) || vb1Var4.f15145) {
                            str6 = str4;
                        } else {
                            for (Map.Entry entry : hashMap.entrySet()) {
                                vb1 m9643 = vb1Var4.m9643();
                                m9643.f15135 = true;
                                m9643.m9653(true);
                                m9643.m9652(true);
                                m9643.O(false);
                                String str66 = str4;
                                m9643.m9659(str66);
                                m9643.f15124 = vb1Var4.f15136;
                                m9643.f15123 = ((Long) ((du2) entry.getValue()).f4619).longValue();
                                m9643.f15136 = vb1Var4.f15136 + ((Long) ((du2) entry.getValue()).f4619).longValue();
                                m9643.m9648(hashMap.size() > 1 ? (String) ((du2) entry.getValue()).f4618 : null);
                                if (!TextUtils.isEmpty(m9643.m9637())) {
                                    m9643.m9657(d43.m4587(m9643.m9637(), str5));
                                }
                                Iterator it3 = m9643.m9633().iterator();
                                while (it3.hasNext()) {
                                    ((ThreadInfo) it3.next()).m2661(2);
                                }
                                Iterator it4 = ((List) entry.getKey()).iterator();
                                while (it4.hasNext()) {
                                    ThreadInfo m26572 = ((ThreadInfo) it4.next()).m2657();
                                    m26572.m2643(m9643.m9633().size());
                                    m9643.m9644(m26572);
                                }
                                m9643.m9650(2);
                                m9643.f15142 = m9643.m9639() + "`~>" + ((String) ((du2) entry.getValue()).f4617);
                                arrayList11.add(m9643);
                                str4 = str66;
                            }
                            str6 = str4;
                            vb1Var4.m9648(null);
                        }
                        vb1Var4.O(true);
                        arrayList11.add(vb1Var4);
                    } else {
                        str6 = str4;
                        if (vb1Var4.m9630(false) == 1 && hashMap.size() <= 1) {
                            arrayList = null;
                            try {
                                vb1Var4.m9648(null);
                            } catch (Throwable th24) {
                                th = th24;
                                th.printStackTrace();
                                return arrayList;
                            }
                        }
                        arrayList11.add(vb1Var4);
                    }
                    str4 = str6;
                }
                arrayList = null;
                arrayList2.clear();
                arrayList2.addAll(arrayList11);
                arrayList11.clear();
            } else {
                arrayList = null;
            }
            return m6522(str40, arrayList2, ouVar);
        } catch (Throwable th25) {
            th = th25;
            arrayList = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x006d, code lost:
    
        if (r8.f15145 == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x00aa, code lost:
    
        r2.add(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x006f, code lost:
    
        if (r15 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0071, code lost:
    
        r9 = r8.f15139.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007b, code lost:
    
        if (r9.hasNext() == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007d, code lost:
    
        r11 = (com.aspsine.multithreaddownload.db.ThreadInfo) r9.next();
        r3.add(r11.m2646());
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0092, code lost:
    
        if (android.text.TextUtils.isEmpty(r11.m2647()) != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0094, code lost:
    
        r3.add(i.e10.m5035(r8.m9632(true), r11.m2647()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a6, code lost:
    
        if (r8.f15127 == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a8, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x005a, code lost:
    
        if (r1 == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x004c, code lost:
    
        if (r1 != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x005c, code lost:
    
        r10 = "?";
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x005d, code lost:
    
        r9.append(r10);
        r7 = r7 + 1;
        r9.append(r7);
        r8.f15131 = r9.toString();
     */
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList m6522(String str, ArrayList arrayList, ou ouVar) {
        StringBuilder sb;
        Collections.sort(arrayList, new i6(4));
        boolean contains = str.contains("?");
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        boolean z = false;
        int i2 = 0;
        while (it.hasNext()) {
            vb1 vb1Var = (vb1) it.next();
            String str2 = "&";
            if (TextUtils.isEmpty(str)) {
                str = ((ThreadInfo) vb1Var.f15139.get(0)).m2646();
                contains = str.contains("?");
                sb = zw1.m10436(str);
            } else {
                vb1Var.getClass();
                sb = new StringBuilder();
                sb.append(str);
            }
        }
        if (ouVar != null) {
            ouVar.resourcesNotFetched(hashSet, z);
        }
        hashSet.clear();
        arrayList.clear();
        return arrayList2;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static String m6523(String str, String str2, String str3) {
        HashMap hashMap = d43.O;
        try {
            if (!TextUtils.isEmpty(str3)) {
                Long.parseLong(str3);
                return m6524(d43.m4247(str3, 0L), str, str2);
            }
        } catch (Throwable unused) {
        }
        return str.replace("$" + str2 + "$", str3);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static String m6524(long j, String str, String str2) {
        try {
            Matcher matcher = Pattern.compile("\\$" + str2 + "(%\\d+d)\\$", 2).matcher(str);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (matcher.find()) {
                linkedHashMap.put(matcher.group(0), matcher.group(1));
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                str = str.replaceFirst(Pattern.quote((String) entry.getKey()), String.format(Locale.ROOT, (String) entry.getValue(), Long.valueOf(j)));
            }
        } catch (Throwable unused) {
        }
        return str.replace(f30.m5288("$", str2, "$"), String.valueOf(j));
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static StringPair m6525(Element element, StringPair... stringPairArr) {
        StringPair stringPair;
        ArrayList m6520 = m6520(element, "BaseURL");
        int length = stringPairArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                stringPair = new StringPair("", "");
                break;
            }
            stringPair = stringPairArr[i2];
            if (stringPair != null) {
                break;
            }
            i2++;
        }
        if (m6520.size() <= 0) {
            return stringPair;
        }
        for (int i3 = 0; i3 < m6520.size(); i3++) {
            String trim = ((Node) m6520.get(i3)).getTextContent().trim();
            if (!TextUtils.isEmpty(trim)) {
                return new StringPair(d43.m4537(stringPair.getKey(), trim), e10.m5035(stringPair.getVal(), trim));
            }
        }
        return stringPair;
    }
}
