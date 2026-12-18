package i;

import java.util.ArrayList;
import java.util.Iterator;
import me.zhanghai.android.materialprogressbar.R;
import org.jsoup.helper.Validate;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.parser.HtmlTreeBuilder;
import org.jsoup.parser.Parser;
import org.jsoup.parser.Tag;
import org.jsoup.parser.Token$TokenType;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum mv0 extends qv0 {
    public mv0() {
        super("InBody", 5);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final boolean m7324(u0 u0Var, HtmlTreeBuilder htmlTreeBuilder) {
        u0Var.getClass();
        String str = ((pn2) u0Var).f12972;
        ArrayList arrayList = htmlTreeBuilder.f13068;
        if (htmlTreeBuilder.m11132(str) != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Element element = (Element) arrayList.get(size);
                if (element.nameIs(str)) {
                    htmlTreeBuilder.m11138(str);
                    if (!htmlTreeBuilder.m8908(str, Parser.NamespaceHtml)) {
                        htmlTreeBuilder.m11135(this);
                    }
                    htmlTreeBuilder.m11152(str);
                    return true;
                }
                if (!element.tag().m11168(128)) {
                }
            }
            return true;
        }
        htmlTreeBuilder.m11135(this);
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Can't wrap try/catch for region: R(14:65|(2:66|(2:68|(1:70)(1:71))(2:140|141))|72|(12:73|(1:75)(1:139)|(0)(1:(1:135)(2:80|(3:104|(2:106|107)(2:109|(2:133|134)(8:111|(1:113)(1:132)|114|(1:116)(1:131)|117|(3:119|(2:120|(2:122|(1:124)(1:125))(2:127|128))|126)|129|130))|108)(1:84)))|87|(2:90|88)|91|92|93|94|95|(2:97|98)(2:100|101)|99)|86|87|(1:88)|91|92|93|94|95|(0)(0)|99) */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0327, code lost:
    
        r48.f18593.add(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x02f4, code lost:
    
        r16 = r1;
        r48.m11135(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x036a, code lost:
    
        if (r48.m8908(r1, org.jsoup.parser.Parser.NamespaceHtml) == false) goto L269;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x04e5, code lost:
    
        r48.m11152(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x04e2, code lost:
    
        r48.m11135(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x03f4, code lost:
    
        if (r48.m8908(r1, org.jsoup.parser.Parser.NamespaceHtml) == false) goto L269;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x0428, code lost:
    
        if (r48.m8908(r1, org.jsoup.parser.Parser.NamespaceHtml) == false) goto L269;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x04b6, code lost:
    
        if (r48.m8908(r1, org.jsoup.parser.Parser.NamespaceHtml) == false) goto L269;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x04e0, code lost:
    
        if (r48.m8908(r1, org.jsoup.parser.Parser.NamespaceHtml) == false) goto L269;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x08b6, code lost:
    
        if (r12.m11131(5, r4) != false) goto L599;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x0b70, code lost:
    
        r12.m8900(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x0955, code lost:
    
        if (r12.m11159(r13).attr("type").equalsIgnoreCase("hidden") == false) goto L642;
     */
    /* JADX WARN: Code restructure failed: missing block: B:397:0x0a11, code lost:
    
        if (r0 != null) goto L534;
     */
    /* JADX WARN: Code restructure failed: missing block: B:412:0x0a6e, code lost:
    
        if (r12.m8908("ruby", org.jsoup.parser.Parser.NamespaceHtml) == false) goto L557;
     */
    /* JADX WARN: Code restructure failed: missing block: B:413:0x0a8a, code lost:
    
        r12.m11135(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:417:0x0a88, code lost:
    
        if (r12.m8908("ruby", org.jsoup.parser.Parser.NamespaceHtml) == false) goto L557;
     */
    /* JADX WARN: Code restructure failed: missing block: B:428:0x0ad7, code lost:
    
        if (r12.m11131(5, r4) != false) goto L599;
     */
    /* JADX WARN: Code restructure failed: missing block: B:461:0x0b6e, code lost:
    
        if (r12.m11131(5, r4) != false) goto L599;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x029e, code lost:
    
        r48.m11146(r12);
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:28:0x0194. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x005d. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:315:0x088f. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x022d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x039a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0892  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x08fa  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0914  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0920  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0942  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0959  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0967  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x097b  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0982  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x09a4  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x09dd  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0a1b  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0a2e  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0a38  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0a52  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0a71  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x0a8f  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0adb  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x0aeb  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x0b1b  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x0b75  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x0b9e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x0bb0 A[PHI: r12 r13
      0x0bb0: PHI (r12v6 org.jsoup.parser.HtmlTreeBuilder) = 
      (r12v3 org.jsoup.parser.HtmlTreeBuilder)
      (r12v7 org.jsoup.parser.HtmlTreeBuilder)
      (r12v7 org.jsoup.parser.HtmlTreeBuilder)
      (r12v7 org.jsoup.parser.HtmlTreeBuilder)
      (r12v3 org.jsoup.parser.HtmlTreeBuilder)
     binds: [B:315:0x088f, B:477:0x0b9c, B:479:0x0ba8, B:480:0x0baa, B:362:0x0971] A[DONT_GENERATE, DONT_INLINE]
      0x0bb0: PHI (r13v6 i.qn2) = (r13v1 i.qn2), (r13v7 i.qn2), (r13v7 i.qn2), (r13v7 i.qn2), (r13v1 i.qn2) binds: [B:315:0x088f, B:477:0x0b9c, B:479:0x0ba8, B:480:0x0baa, B:362:0x0971] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0bc1  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x0bfe  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0c09  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x0c10  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x0c17 A[PHI: r13
      0x0c17: PHI (r13v5 i.qn2) = (r13v1 i.qn2), (r13v17 i.qn2) binds: [B:315:0x088f, B:401:0x0a29] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:506:0x0c1a A[PHI: r13
      0x0c1a: PHI (r13v4 i.qn2) = (r13v1 i.qn2), (r13v5 i.qn2) binds: [B:315:0x088f, B:505:0x0c17] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:507:0x0c26  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0c48  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x030e A[LOOP:5: B:88:0x0308->B:90:0x030e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0336  */
    @Override // i.qv0
    /* renamed from: ۦۖۢ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo3549(u0 u0Var, HtmlTreeBuilder htmlTreeBuilder) {
        boolean z;
        boolean z2;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Element element;
        String str6;
        String[] strArr;
        qv0 qv0Var;
        String str7;
        qn2 qn2Var;
        Element m11132;
        qv0 qv0Var2;
        char c;
        char c2;
        char c3;
        char c4;
        String str8;
        String str9;
        char c5;
        qv0 qv0Var3;
        String[] strArr2;
        Element element2;
        Element element3;
        Element m8910;
        Iterator<Node> it;
        int lastIndexOf;
        String str10;
        ArrayList arrayList = htmlTreeBuilder.f13068;
        String[] strArr3 = bd3.f3189;
        String[] strArr4 = bd3.f3183;
        String[] strArr5 = bd3.f3184;
        int i2 = hv0.f6863[((Token$TokenType) u0Var.f14322).ordinal()];
        kv0 kv0Var = qv0.f12530;
        int i3 = -1;
        String[] strArr6 = strArr3;
        ArrayList arrayList2 = arrayList;
        switch (i2) {
            case 1:
                z = true;
                htmlTreeBuilder.m11155((mn2) u0Var);
                return z;
            case 2:
                z2 = false;
                htmlTreeBuilder.m11135(this);
                return z2;
            case 3:
                char c6 = 3;
                String[] strArr7 = bd3.f3190;
                qn2 qn2Var2 = (qn2) u0Var;
                String m8851 = qn2Var2.m8851();
                m8851.getClass();
                int hashCode = m8851.hashCode();
                if (hashCode != 97) {
                    if (hashCode != 98) {
                        str4 = "li";
                        switch (hashCode) {
                            case -1644953643:
                                str2 = "button";
                                str3 = "option";
                                str4 = "li";
                                str5 = "img";
                                if (m8851.equals("frameset")) {
                                    str = "a";
                                    c6 = 0;
                                    break;
                                }
                                str = "a";
                                c6 = 65535;
                                break;
                            case -1377687758:
                                str2 = "button";
                                str3 = "option";
                                str4 = "li";
                                str5 = "img";
                                if (m8851.equals(str2)) {
                                    str = "a";
                                    c6 = 1;
                                    break;
                                }
                                str = "a";
                                c6 = 65535;
                                break;
                            case -1191214428:
                                str3 = "option";
                                str4 = "li";
                                str5 = "img";
                                if (m8851.equals("iframe")) {
                                    str = "a";
                                    str2 = "button";
                                    c6 = 2;
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                c6 = 65535;
                                break;
                            case -1134665583:
                                str3 = "option";
                                str4 = "li";
                                str5 = "img";
                                if (m8851.equals("keygen")) {
                                    str = "a";
                                    str2 = "button";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                c6 = 65535;
                                break;
                            case -1010136971:
                                str3 = "option";
                                str4 = "li";
                                str5 = "img";
                                if (m8851.equals(str3)) {
                                    str = "a";
                                    str2 = "button";
                                    c6 = 4;
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                c6 = 65535;
                                break;
                            case -1003243718:
                                str5 = "img";
                                if (m8851.equals("textarea")) {
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    c6 = 5;
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                c6 = 65535;
                                break;
                            case -906021636:
                                str5 = "img";
                                if (m8851.equals("select")) {
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    c6 = 6;
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                c6 = 65535;
                                break;
                            case -891985998:
                                str5 = "img";
                                if (m8851.equals("strike")) {
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    c6 = 7;
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                c6 = 65535;
                                break;
                            case -891980137:
                                str5 = "img";
                                if (m8851.equals("strong")) {
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    c6 = '\b';
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                c6 = 65535;
                                break;
                            case -80773204:
                                str5 = "img";
                                if (m8851.equals("optgroup")) {
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    c6 = '\t';
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                c6 = 65535;
                                break;
                            case 105:
                                str5 = "img";
                                if (m8851.equals("i")) {
                                    c = '\f';
                                    c6 = c;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                c6 = 65535;
                                break;
                            case R.styleable.AppCompatTheme_tooltipFrameBackground /* 115 */:
                                str5 = "img";
                                if (m8851.equals("s")) {
                                    c = '\r';
                                    c6 = c;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                c6 = 65535;
                                break;
                            case R.styleable.AppCompatTheme_windowActionBar /* 117 */:
                                str5 = "img";
                                if (m8851.equals("u")) {
                                    c = 14;
                                    c6 = c;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                c6 = 65535;
                                break;
                            case 3152:
                                str4 = "li";
                                str5 = "img";
                                if (m8851.equals("br")) {
                                    c = 15;
                                    c6 = c;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                c6 = 65535;
                                break;
                            case 3200:
                                str4 = "li";
                                str5 = "img";
                                if (m8851.equals("dd")) {
                                    c = 16;
                                    c6 = c;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                c6 = 65535;
                                break;
                            case 3216:
                                str4 = "li";
                                str5 = "img";
                                if (m8851.equals("dt")) {
                                    c2 = 17;
                                    c = c2;
                                    c6 = c;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                c6 = 65535;
                                break;
                            case 3240:
                                str5 = "img";
                                if (m8851.equals("em")) {
                                    c2 = 18;
                                    c = c2;
                                    c6 = c;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                c6 = 65535;
                                break;
                            case 3338:
                                str5 = "img";
                                if (m8851.equals("hr")) {
                                    c2 = 25;
                                    c = c2;
                                    c6 = c;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                c6 = 65535;
                                break;
                            case 3453:
                                str5 = "img";
                                if (m8851.equals(str4)) {
                                    c2 = 26;
                                    c = c2;
                                    c6 = c;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                c6 = 65535;
                                break;
                            case 3632:
                                str5 = "img";
                                if (m8851.equals("rb")) {
                                    c3 = 27;
                                    c6 = c3;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    str4 = "li";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                str4 = "li";
                                c6 = 65535;
                                break;
                            case 3646:
                                str5 = "img";
                                if (m8851.equals("rp")) {
                                    c3 = 28;
                                    c6 = c3;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    str4 = "li";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                str4 = "li";
                                c6 = 65535;
                                break;
                            case 3650:
                                str5 = "img";
                                if (m8851.equals("rt")) {
                                    c3 = 29;
                                    c6 = c3;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    str4 = "li";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                str4 = "li";
                                c6 = 65535;
                                break;
                            case 3712:
                                str5 = "img";
                                if (m8851.equals("tt")) {
                                    c3 = 30;
                                    c6 = c3;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    str4 = "li";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                str4 = "li";
                                c6 = 65535;
                                break;
                            case 97536:
                                str5 = "img";
                                if (m8851.equals("big")) {
                                    c3 = 31;
                                    c6 = c3;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    str4 = "li";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                str4 = "li";
                                c6 = 65535;
                                break;
                            case 104387:
                                str5 = "img";
                                if (m8851.equals(str5)) {
                                    c3 = ' ';
                                    c6 = c3;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    str4 = "li";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                str4 = "li";
                                c6 = 65535;
                                break;
                            case 111267:
                                if (m8851.equals("pre")) {
                                    c4 = '!';
                                    c6 = c4;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    str4 = "li";
                                    str5 = "img";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                str4 = "li";
                                str5 = "img";
                                c6 = 65535;
                                break;
                            case 113249:
                                if (m8851.equals("rtc")) {
                                    c4 = '\"';
                                    c6 = c4;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    str4 = "li";
                                    str5 = "img";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                str4 = "li";
                                str5 = "img";
                                c6 = 65535;
                                break;
                            case 114276:
                                if (m8851.equals("svg")) {
                                    c4 = '#';
                                    c6 = c4;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    str4 = "li";
                                    str5 = "img";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                str4 = "li";
                                str5 = "img";
                                c6 = 65535;
                                break;
                            case 117511:
                                if (m8851.equals("wbr")) {
                                    c4 = '$';
                                    c6 = c4;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    str4 = "li";
                                    str5 = "img";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                str4 = "li";
                                str5 = "img";
                                c6 = 65535;
                                break;
                            case 118811:
                                if (m8851.equals("xmp")) {
                                    c4 = '%';
                                    c6 = c4;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    str4 = "li";
                                    str5 = "img";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                str4 = "li";
                                str5 = "img";
                                c6 = 65535;
                                break;
                            case 3002509:
                                if (m8851.equals("area")) {
                                    c4 = '&';
                                    c6 = c4;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    str4 = "li";
                                    str5 = "img";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                str4 = "li";
                                str5 = "img";
                                c6 = 65535;
                                break;
                            case 3029410:
                                if (m8851.equals("body")) {
                                    c4 = '\'';
                                    c6 = c4;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    str4 = "li";
                                    str5 = "img";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                str4 = "li";
                                str5 = "img";
                                c6 = 65535;
                                break;
                            case 3059181:
                                if (m8851.equals("code")) {
                                    c4 = '(';
                                    c6 = c4;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    str4 = "li";
                                    str5 = "img";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                str4 = "li";
                                str5 = "img";
                                c6 = 65535;
                                break;
                            case 3148879:
                                if (m8851.equals("font")) {
                                    c4 = ')';
                                    c6 = c4;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    str4 = "li";
                                    str5 = "img";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                str4 = "li";
                                str5 = "img";
                                c6 = 65535;
                                break;
                            case 3148996:
                                if (m8851.equals("form")) {
                                    c4 = '*';
                                    c6 = c4;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    str4 = "li";
                                    str5 = "img";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                str4 = "li";
                                str5 = "img";
                                c6 = 65535;
                                break;
                            case 3213227:
                                if (m8851.equals("html")) {
                                    c4 = '+';
                                    c6 = c4;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    str4 = "li";
                                    str5 = "img";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                str4 = "li";
                                str5 = "img";
                                c6 = 65535;
                                break;
                            case 3344136:
                                if (m8851.equals("math")) {
                                    c4 = ',';
                                    c6 = c4;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    str4 = "li";
                                    str5 = "img";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                str4 = "li";
                                str5 = "img";
                                c6 = 65535;
                                break;
                            case 3386833:
                                if (m8851.equals("nobr")) {
                                    c4 = '-';
                                    c6 = c4;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    str4 = "li";
                                    str5 = "img";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                str4 = "li";
                                str5 = "img";
                                c6 = 65535;
                                break;
                            case 3536714:
                                if (m8851.equals("span")) {
                                    c4 = '.';
                                    c6 = c4;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    str4 = "li";
                                    str5 = "img";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                str4 = "li";
                                str5 = "img";
                                c6 = 65535;
                                break;
                            case 96620249:
                                if (m8851.equals("embed")) {
                                    c4 = '/';
                                    c6 = c4;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    str4 = "li";
                                    str5 = "img";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                str4 = "li";
                                str5 = "img";
                                c6 = 65535;
                                break;
                            case 100313435:
                                if (m8851.equals("image")) {
                                    c4 = '0';
                                    c6 = c4;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    str4 = "li";
                                    str5 = "img";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                str4 = "li";
                                str5 = "img";
                                c6 = 65535;
                                break;
                            case 100358090:
                                if (m8851.equals("input")) {
                                    c4 = '1';
                                    c6 = c4;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    str4 = "li";
                                    str5 = "img";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                str4 = "li";
                                str5 = "img";
                                c6 = 65535;
                                break;
                            case 109548807:
                                if (m8851.equals("small")) {
                                    c4 = '2';
                                    c6 = c4;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    str4 = "li";
                                    str5 = "img";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                str4 = "li";
                                str5 = "img";
                                c6 = 65535;
                                break;
                            case 110115790:
                                if (m8851.equals("table")) {
                                    c4 = '3';
                                    c6 = c4;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    str4 = "li";
                                    str5 = "img";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                str4 = "li";
                                str5 = "img";
                                c6 = 65535;
                                break;
                            case 181975684:
                                if (m8851.equals("listing")) {
                                    c4 = '4';
                                    c6 = c4;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    str4 = "li";
                                    str5 = "img";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                str4 = "li";
                                str5 = "img";
                                c6 = 65535;
                                break;
                            case 1551550924:
                                if (m8851.equals("noscript")) {
                                    c4 = '5';
                                    c6 = c4;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    str4 = "li";
                                    str5 = "img";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                str4 = "li";
                                str5 = "img";
                                c6 = 65535;
                                break;
                            case 1973234167:
                                if (m8851.equals("plaintext")) {
                                    c4 = '6';
                                    c6 = c4;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    str4 = "li";
                                    str5 = "img";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                str4 = "li";
                                str5 = "img";
                                c6 = 65535;
                                break;
                            case 2115613112:
                                if (m8851.equals("noembed")) {
                                    c4 = '7';
                                    c6 = c4;
                                    str = "a";
                                    str2 = "button";
                                    str3 = "option";
                                    str4 = "li";
                                    str5 = "img";
                                    break;
                                }
                                str = "a";
                                str2 = "button";
                                str3 = "option";
                                str4 = "li";
                                str5 = "img";
                                c6 = 65535;
                                break;
                            default:
                                switch (hashCode) {
                                    case 3273:
                                        if (m8851.equals("h1")) {
                                            c4 = 19;
                                            c6 = c4;
                                            str = "a";
                                            str2 = "button";
                                            str3 = "option";
                                            str4 = "li";
                                            str5 = "img";
                                            break;
                                        }
                                        str = "a";
                                        str2 = "button";
                                        str3 = "option";
                                        str4 = "li";
                                        str5 = "img";
                                        c6 = 65535;
                                        break;
                                    case 3274:
                                        if (m8851.equals("h2")) {
                                            c4 = 20;
                                            c6 = c4;
                                            str = "a";
                                            str2 = "button";
                                            str3 = "option";
                                            str4 = "li";
                                            str5 = "img";
                                            break;
                                        }
                                        str = "a";
                                        str2 = "button";
                                        str3 = "option";
                                        str4 = "li";
                                        str5 = "img";
                                        c6 = 65535;
                                        break;
                                    case 3275:
                                        if (m8851.equals("h3")) {
                                            c4 = 21;
                                            c6 = c4;
                                            str = "a";
                                            str2 = "button";
                                            str3 = "option";
                                            str4 = "li";
                                            str5 = "img";
                                            break;
                                        }
                                        str = "a";
                                        str2 = "button";
                                        str3 = "option";
                                        str4 = "li";
                                        str5 = "img";
                                        c6 = 65535;
                                        break;
                                    case 3276:
                                        if (m8851.equals("h4")) {
                                            c4 = 22;
                                            c6 = c4;
                                            str = "a";
                                            str2 = "button";
                                            str3 = "option";
                                            str4 = "li";
                                            str5 = "img";
                                            break;
                                        }
                                        str = "a";
                                        str2 = "button";
                                        str3 = "option";
                                        str4 = "li";
                                        str5 = "img";
                                        c6 = 65535;
                                        break;
                                    case 3277:
                                        if (m8851.equals("h5")) {
                                            c4 = 23;
                                            c6 = c4;
                                            str = "a";
                                            str2 = "button";
                                            str3 = "option";
                                            str4 = "li";
                                            str5 = "img";
                                            break;
                                        }
                                        str = "a";
                                        str2 = "button";
                                        str3 = "option";
                                        str4 = "li";
                                        str5 = "img";
                                        c6 = 65535;
                                        break;
                                    case 3278:
                                        if (m8851.equals("h6")) {
                                            str = "a";
                                            str2 = "button";
                                            str3 = "option";
                                            str4 = "li";
                                            str5 = "img";
                                            c6 = 24;
                                            break;
                                        }
                                        str = "a";
                                        str2 = "button";
                                        str3 = "option";
                                        str4 = "li";
                                        str5 = "img";
                                        c6 = 65535;
                                        break;
                                    default:
                                        str = "a";
                                        str2 = "button";
                                        str3 = "option";
                                        str4 = "li";
                                        str5 = "img";
                                        c6 = 65535;
                                        break;
                                }
                        }
                    } else {
                        str2 = "button";
                        str3 = "option";
                        str4 = "li";
                        str5 = "img";
                        if (m8851.equals("b")) {
                            str = "a";
                            c6 = 11;
                        }
                        str = "a";
                        c6 = 65535;
                    }
                    ov0 ov0Var = qv0.f12546;
                    HtmlTreeBuilder htmlTreeBuilder2 = htmlTreeBuilder;
                    qn2 qn2Var3 = qn2Var2;
                    switch (c6) {
                        case 0:
                            z2 = false;
                            htmlTreeBuilder.m11135(this);
                            if (arrayList2.size() >= 2) {
                                z = true;
                                if ((arrayList2.size() <= 2 || ((Element) arrayList2.get(1)).nameIs("body")) && htmlTreeBuilder.f18594) {
                                    Element element4 = (Element) arrayList2.get(1);
                                    if (element4.parent() != null) {
                                        element4.remove();
                                    }
                                    while (arrayList2.size() > 1) {
                                        arrayList2.remove(arrayList2.size() - 1);
                                    }
                                    htmlTreeBuilder.m11154(qn2Var2);
                                    htmlTreeBuilder.f18590 = qv0.f12536;
                                    return z;
                                }
                            }
                            return z2;
                        case 1:
                            htmlTreeBuilder2 = htmlTreeBuilder;
                            if (htmlTreeBuilder2.m11131(5, str2)) {
                                htmlTreeBuilder2.m11135(this);
                                htmlTreeBuilder2.m8900(str2);
                                htmlTreeBuilder2.mo8899(qn2Var2);
                                break;
                            } else {
                                htmlTreeBuilder2.m11148();
                                htmlTreeBuilder2.m11154(qn2Var2);
                                htmlTreeBuilder2.f18594 = false;
                                break;
                            }
                        case 2:
                        case 5:
                            htmlTreeBuilder2.f18594 = false;
                            qv0.m8698(qn2Var3, htmlTreeBuilder2, htmlTreeBuilder2.m8920(qn2Var3).m11167());
                            break;
                        case 3:
                        case 15:
                        case ' ':
                        case '$':
                        case '&':
                        case '/':
                            htmlTreeBuilder2.m11148();
                            htmlTreeBuilder2.m11159(qn2Var3);
                            htmlTreeBuilder2.f18594 = false;
                            break;
                        case 4:
                        case '\t':
                            if (htmlTreeBuilder2.m8908(str3, Parser.NamespaceHtml)) {
                                htmlTreeBuilder2.m8900(str3);
                            }
                            htmlTreeBuilder2.m11148();
                            htmlTreeBuilder2.m11154(qn2Var3);
                            break;
                        case 6:
                            htmlTreeBuilder2.m11148();
                            htmlTreeBuilder2.m11154(qn2Var3);
                            htmlTreeBuilder2.f18594 = false;
                            if (!qn2Var3.f12973) {
                                qv0 qv0Var4 = htmlTreeBuilder2.f18590;
                                htmlTreeBuilder2.f18590 = (qv0Var4.equals(ov0Var) || qv0Var4.equals(qv0.f12541) || qv0Var4.equals(qv0.f12540) || qv0Var4.equals(qv0.f12544) || qv0Var4.equals(qv0.f12545)) ? qv0.O : qv0.f12542;
                                break;
                            }
                            break;
                        case 7:
                        case '\b':
                        case 11:
                        case '\f':
                        case '\r':
                        case 14:
                        case 18:
                        case 30:
                        case 31:
                        case '(':
                        case ')':
                        case '2':
                            htmlTreeBuilder2.m11148();
                            Element m11154 = htmlTreeBuilder2.m11154(qn2Var3);
                            htmlTreeBuilder2.m11141(m11154);
                            htmlTreeBuilder2.f18593.add(m11154);
                            break;
                        case '\n':
                            htmlTreeBuilder2 = htmlTreeBuilder;
                            qn2Var3 = qn2Var2;
                            for (int size = htmlTreeBuilder2.f18593.size() - 1; size >= 0; size--) {
                                element = (Element) htmlTreeBuilder2.f18593.get(size);
                                if (element == null) {
                                    element = null;
                                    if (element != null) {
                                    }
                                    htmlTreeBuilder2.m11148();
                                    Element m111542 = htmlTreeBuilder2.m11154(qn2Var3);
                                    htmlTreeBuilder2.m11141(m111542);
                                    htmlTreeBuilder2.f18593.add(m111542);
                                } else if (element.nameIs(str)) {
                                    if (element != null) {
                                        htmlTreeBuilder2.m11135(this);
                                        htmlTreeBuilder2.m8900(str);
                                        Element m111322 = htmlTreeBuilder2.m11132(str);
                                        if (m111322 != null) {
                                            htmlTreeBuilder2.m11146(m111322);
                                            htmlTreeBuilder2.m11147(m111322);
                                        }
                                    }
                                    htmlTreeBuilder2.m11148();
                                    Element m1115422 = htmlTreeBuilder2.m11154(qn2Var3);
                                    htmlTreeBuilder2.m11141(m1115422);
                                    htmlTreeBuilder2.f18593.add(m1115422);
                                    break;
                                }
                            }
                            element = null;
                            if (element != null) {
                            }
                            htmlTreeBuilder2.m11148();
                            Element m11154222 = htmlTreeBuilder2.m11154(qn2Var3);
                            htmlTreeBuilder2.m11141(m11154222);
                            htmlTreeBuilder2.f18593.add(m11154222);
                        case 16:
                        case 17:
                            str6 = "p";
                            qn2Var3 = qn2Var2;
                            htmlTreeBuilder2.f18594 = false;
                            int size2 = arrayList2.size();
                            int i4 = size2 - 1;
                            int i5 = i4 >= 24 ? size2 - 25 : 0;
                            while (true) {
                                if (i4 >= i5) {
                                    Element element5 = (Element) arrayList2.get(i4);
                                    if (StringUtil.inSorted(element5.normalName(), bd3.f3182)) {
                                        htmlTreeBuilder2.m8900(element5.normalName());
                                    } else if (!element5.tag().m11168(128) || StringUtil.inSorted(element5.normalName(), strArr7)) {
                                        i4--;
                                    }
                                }
                            }
                            break;
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                            htmlTreeBuilder2 = htmlTreeBuilder;
                            qn2Var3 = qn2Var2;
                            if (htmlTreeBuilder2.m11131(5, "p")) {
                                htmlTreeBuilder2.m8900("p");
                            }
                            if (htmlTreeBuilder2.m8911() && StringUtil.inSorted(htmlTreeBuilder2.m8910().normalName(), strArr6)) {
                                htmlTreeBuilder2.m11135(this);
                                htmlTreeBuilder2.mo8906();
                            }
                            htmlTreeBuilder2.m11154(qn2Var3);
                            break;
                        case 25:
                            qn2Var3 = qn2Var2;
                            if (htmlTreeBuilder2.m11131(5, "p")) {
                                htmlTreeBuilder2.m8900("p");
                            }
                            htmlTreeBuilder2.m11159(qn2Var3);
                            htmlTreeBuilder2.f18594 = false;
                            break;
                        case 26:
                            str6 = "p";
                            qn2Var3 = qn2Var2;
                            htmlTreeBuilder2.f18594 = false;
                            int size3 = arrayList2.size() - 1;
                            while (true) {
                                if (size3 > 0) {
                                    Element element6 = (Element) arrayList2.get(size3);
                                    if (element6.nameIs(str4)) {
                                        htmlTreeBuilder2.m8900(str4);
                                    } else {
                                        if (element6.tag().m11168(128)) {
                                            strArr = strArr7;
                                            if (!StringUtil.inSorted(element6.normalName(), strArr)) {
                                            }
                                        } else {
                                            strArr = strArr7;
                                        }
                                        size3--;
                                        strArr7 = strArr;
                                    }
                                }
                            }
                            break;
                        case 27:
                        case '\"':
                            qv0Var = this;
                            htmlTreeBuilder2 = htmlTreeBuilder;
                            qn2Var3 = qn2Var2;
                            if (htmlTreeBuilder2.m11131(1, "ruby")) {
                                htmlTreeBuilder2.m11139(false);
                                break;
                            }
                            htmlTreeBuilder2.m11154(qn2Var3);
                            break;
                        case 28:
                        case 29:
                            qv0Var = this;
                            htmlTreeBuilder2 = htmlTreeBuilder;
                            qn2Var3 = qn2Var2;
                            if (htmlTreeBuilder2.m11131(1, "ruby")) {
                                htmlTreeBuilder2.m11138("rtc");
                                if (!htmlTreeBuilder2.m8908("rtc", Parser.NamespaceHtml)) {
                                    break;
                                }
                            }
                            htmlTreeBuilder2.m11154(qn2Var3);
                            break;
                        case '!':
                        case '4':
                            if (htmlTreeBuilder2.m11131(5, "p")) {
                                htmlTreeBuilder2.m8900("p");
                            }
                            htmlTreeBuilder2.m11154(qn2Var2);
                            htmlTreeBuilder2.f13075.m11122("\n");
                            htmlTreeBuilder2.f18594 = false;
                            break;
                        case '#':
                            htmlTreeBuilder2.m11148();
                            str7 = Parser.NamespaceSvg;
                            htmlTreeBuilder2.m11157(qn2Var3, str7);
                            break;
                        case '%':
                            qn2Var3 = qn2Var2;
                            if (htmlTreeBuilder2.m11131(5, "p")) {
                                htmlTreeBuilder2.m8900("p");
                            }
                            htmlTreeBuilder2.m11148();
                            htmlTreeBuilder2.f18594 = false;
                            qv0.m8698(qn2Var3, htmlTreeBuilder2, htmlTreeBuilder2.m8920(qn2Var3).m11167());
                            break;
                        case '\'':
                            qn2Var = qn2Var2;
                            htmlTreeBuilder.m11135(this);
                            if (arrayList2.size() >= 2 && ((arrayList2.size() <= 2 || ((Element) arrayList2.get(1)).nameIs("body")) && !htmlTreeBuilder.m11149("template"))) {
                                htmlTreeBuilder.f18594 = false;
                                m11132 = htmlTreeBuilder.m11132("body");
                                break;
                            }
                            z2 = false;
                            return z2;
                        case '*':
                            qv0Var2 = this;
                            htmlTreeBuilder2 = htmlTreeBuilder;
                            if (htmlTreeBuilder2.f18598 == null || htmlTreeBuilder2.m11149("template")) {
                                if (htmlTreeBuilder2.m11131(5, "p")) {
                                    htmlTreeBuilder2.m11138("p");
                                    if (!htmlTreeBuilder2.m8908("p", Parser.NamespaceHtml)) {
                                        htmlTreeBuilder2.m11135(htmlTreeBuilder2.f18590);
                                    }
                                    htmlTreeBuilder2.m11152("p");
                                }
                                z = true;
                                htmlTreeBuilder2.m11158(qn2Var2, true, true);
                                return z;
                            }
                            htmlTreeBuilder2.m11135(qv0Var2);
                            return false;
                        case '+':
                            qn2Var = qn2Var2;
                            htmlTreeBuilder.m11135(this);
                            if (!htmlTreeBuilder.m11149("template")) {
                                if (arrayList2.size() > 0) {
                                    m11132 = (Element) arrayList2.get(0);
                                    qv0.m8700(qn2Var, m11132);
                                    break;
                                }
                            }
                            z2 = false;
                            return z2;
                        case ',':
                            htmlTreeBuilder2.m11148();
                            str7 = Parser.NamespaceMathml;
                            htmlTreeBuilder2.m11157(qn2Var3, str7);
                            break;
                        case '-':
                            htmlTreeBuilder2.m11148();
                            if (htmlTreeBuilder2.m11131(1, "nobr")) {
                                htmlTreeBuilder2.m11135(this);
                                htmlTreeBuilder2.m8900("nobr");
                                htmlTreeBuilder2.m11148();
                            }
                            Element m111542222 = htmlTreeBuilder2.m11154(qn2Var3);
                            htmlTreeBuilder2.m11141(m111542222);
                            htmlTreeBuilder2.f18593.add(m111542222);
                            break;
                        case '.':
                            htmlTreeBuilder2.m11148();
                            htmlTreeBuilder2.m11154(qn2Var3);
                            break;
                        case '0':
                            if (htmlTreeBuilder2.m11132("svg") == null) {
                                qn2Var3.m8845(str5);
                                return htmlTreeBuilder2.mo8899(qn2Var3);
                            }
                            htmlTreeBuilder2.m11154(qn2Var3);
                            break;
                        case '1':
                            htmlTreeBuilder2.m11148();
                            break;
                        case '3':
                            if (htmlTreeBuilder2.f13070.quirksMode() != Document.QuirksMode.quirks && htmlTreeBuilder2.m11131(5, "p")) {
                                htmlTreeBuilder2.m8900("p");
                            }
                            htmlTreeBuilder2.m11154(qn2Var2);
                            htmlTreeBuilder2.f18594 = false;
                            htmlTreeBuilder2.f18590 = ov0Var;
                            break;
                        case '5':
                            htmlTreeBuilder2.m11148();
                            htmlTreeBuilder2.m11134(htmlTreeBuilder2.m11154(qn2Var3));
                            break;
                        case '6':
                            if (htmlTreeBuilder2.m11131(5, "p")) {
                                htmlTreeBuilder2.m8900("p");
                            }
                            htmlTreeBuilder2.m11154(qn2Var2);
                            htmlTreeBuilder2.f13077.m9501(mq2.f9752);
                            break;
                        case '7':
                            qv0.m8698(qn2Var3, htmlTreeBuilder2, htmlTreeBuilder2.m8920(qn2Var3).m11167());
                            break;
                        default:
                            Tag m8920 = htmlTreeBuilder2.m8920(qn2Var3);
                            mq2 m11167 = m8920.m11167();
                            if (m11167 != null) {
                                qv0.m8698(qn2Var3, htmlTreeBuilder2, m11167);
                                break;
                            } else {
                                if (m8920.isKnownTag()) {
                                    if (StringUtil.inSorted(m8851, bd3.f3192)) {
                                        str6 = "p";
                                        break;
                                    } else {
                                        if (StringUtil.inSorted(m8851, bd3.f3191)) {
                                            return kv0Var.mo3549(u0Var, htmlTreeBuilder2);
                                        }
                                        if (StringUtil.inSorted(m8851, strArr4)) {
                                            htmlTreeBuilder2.m11148();
                                            htmlTreeBuilder2.m11154(qn2Var3);
                                            htmlTreeBuilder2.f18593.add(null);
                                            htmlTreeBuilder2.f18594 = false;
                                            break;
                                        } else if (StringUtil.inSorted(m8851, bd3.f3180)) {
                                            htmlTreeBuilder2.m11159(qn2Var3);
                                            break;
                                        } else {
                                            if (StringUtil.inSorted(m8851, bd3.f3181)) {
                                                qv0Var2 = this;
                                                htmlTreeBuilder2.m11135(qv0Var2);
                                                return false;
                                            }
                                            htmlTreeBuilder2.m11148();
                                        }
                                    }
                                }
                                htmlTreeBuilder2.m11154(qn2Var3);
                                break;
                            }
                    }
                } else {
                    str = "a";
                    str2 = "button";
                    str3 = "option";
                    str4 = "li";
                    str5 = "img";
                    if (m8851.equals(str)) {
                        c6 = '\n';
                        ov0 ov0Var2 = qv0.f12546;
                        HtmlTreeBuilder htmlTreeBuilder22 = htmlTreeBuilder;
                        qn2 qn2Var32 = qn2Var2;
                        switch (c6) {
                        }
                    }
                    c6 = 65535;
                    ov0 ov0Var22 = qv0.f12546;
                    HtmlTreeBuilder htmlTreeBuilder222 = htmlTreeBuilder;
                    qn2 qn2Var322 = qn2Var2;
                    switch (c6) {
                    }
                }
                return true;
            case 4:
                pn2 pn2Var = (pn2) u0Var;
                String m88512 = pn2Var.m8851();
                m88512.getClass();
                int hashCode2 = m88512.hashCode();
                switch (hashCode2) {
                    case -1321546630:
                        str8 = "br";
                        str9 = "template";
                        if (m88512.equals(str9)) {
                            c5 = 0;
                            break;
                        }
                        c5 = 65535;
                        break;
                    case R.styleable.AppCompatTheme_toolbarNavigationButtonStyle /* 112 */:
                        str8 = "br";
                        if (m88512.equals("p")) {
                            str9 = "template";
                            c5 = 1;
                            break;
                        }
                        str9 = "template";
                        c5 = 65535;
                        break;
                    case 3152:
                        str8 = "br";
                        if (m88512.equals(str8)) {
                            str9 = "template";
                            c5 = 2;
                            break;
                        }
                        str9 = "template";
                        c5 = 65535;
                        break;
                    case 3200:
                        if (m88512.equals("dd")) {
                            str8 = "br";
                            str9 = "template";
                            c5 = 3;
                            break;
                        }
                        str8 = "br";
                        str9 = "template";
                        c5 = 65535;
                        break;
                    case 3216:
                        if (m88512.equals("dt")) {
                            str8 = "br";
                            str9 = "template";
                            c5 = 4;
                            break;
                        }
                        str8 = "br";
                        str9 = "template";
                        c5 = 65535;
                        break;
                    case 3453:
                        if (m88512.equals("li")) {
                            c5 = 11;
                            str8 = "br";
                            str9 = "template";
                            break;
                        }
                        str8 = "br";
                        str9 = "template";
                        c5 = 65535;
                        break;
                    case 3029410:
                        if (m88512.equals("body")) {
                            c5 = '\f';
                            str8 = "br";
                            str9 = "template";
                            break;
                        }
                        str8 = "br";
                        str9 = "template";
                        c5 = 65535;
                        break;
                    case 3148996:
                        if (m88512.equals("form")) {
                            c5 = '\r';
                            str8 = "br";
                            str9 = "template";
                            break;
                        }
                        str8 = "br";
                        str9 = "template";
                        c5 = 65535;
                        break;
                    case 3213227:
                        if (m88512.equals("html")) {
                            c5 = 14;
                            str8 = "br";
                            str9 = "template";
                            break;
                        }
                        str8 = "br";
                        str9 = "template";
                        c5 = 65535;
                        break;
                    case 3536714:
                        if (m88512.equals("span")) {
                            c5 = 15;
                            str8 = "br";
                            str9 = "template";
                            break;
                        }
                        str8 = "br";
                        str9 = "template";
                        c5 = 65535;
                        break;
                    case 1869063452:
                        if (m88512.equals("sarcasm")) {
                            c5 = 16;
                            str8 = "br";
                            str9 = "template";
                            break;
                        }
                        str8 = "br";
                        str9 = "template";
                        c5 = 65535;
                        break;
                    default:
                        switch (hashCode2) {
                            case 3273:
                                if (m88512.equals("h1")) {
                                    str8 = "br";
                                    str9 = "template";
                                    c5 = 5;
                                    break;
                                }
                                str8 = "br";
                                str9 = "template";
                                c5 = 65535;
                                break;
                            case 3274:
                                if (m88512.equals("h2")) {
                                    str8 = "br";
                                    str9 = "template";
                                    c5 = 6;
                                    break;
                                }
                                str8 = "br";
                                str9 = "template";
                                c5 = 65535;
                                break;
                            case 3275:
                                if (m88512.equals("h3")) {
                                    str8 = "br";
                                    str9 = "template";
                                    c5 = 7;
                                    break;
                                }
                                str8 = "br";
                                str9 = "template";
                                c5 = 65535;
                                break;
                            case 3276:
                                if (m88512.equals("h4")) {
                                    str8 = "br";
                                    str9 = "template";
                                    c5 = '\b';
                                    break;
                                }
                                str8 = "br";
                                str9 = "template";
                                c5 = 65535;
                                break;
                            case 3277:
                                if (m88512.equals("h5")) {
                                    c5 = '\t';
                                    str8 = "br";
                                    str9 = "template";
                                    break;
                                }
                                str8 = "br";
                                str9 = "template";
                                c5 = 65535;
                                break;
                            case 3278:
                                if (m88512.equals("h6")) {
                                    c5 = '\n';
                                    str8 = "br";
                                    str9 = "template";
                                    break;
                                }
                                str8 = "br";
                                str9 = "template";
                                c5 = 65535;
                                break;
                            default:
                                str8 = "br";
                                str9 = "template";
                                c5 = 65535;
                                break;
                        }
                }
                av0 av0Var = qv0.f12535;
                switch (c5) {
                    case 0:
                        kv0Var.mo3549(u0Var, htmlTreeBuilder);
                        return true;
                    case 1:
                        qv0Var3 = this;
                        if (!htmlTreeBuilder.m11131(5, m88512)) {
                            htmlTreeBuilder.m11135(qv0Var3);
                            htmlTreeBuilder.m8901(m88512);
                            return htmlTreeBuilder.mo8899(pn2Var);
                        }
                        htmlTreeBuilder.m11138(m88512);
                        break;
                    case 2:
                        htmlTreeBuilder.m11135(this);
                        htmlTreeBuilder.m8901(str8);
                        return false;
                    case 3:
                    case 4:
                        qv0Var3 = this;
                        if (htmlTreeBuilder.m11131(1, m88512)) {
                            htmlTreeBuilder.m11138(m88512);
                            break;
                        }
                        htmlTreeBuilder.m11135(qv0Var3);
                        return false;
                    case 5:
                    case 6:
                    case 7:
                    case '\b':
                    case '\t':
                    case '\n':
                        qv0Var3 = this;
                        int size4 = arrayList2.size() - 1;
                        while (size4 >= 0) {
                            Element element7 = (Element) arrayList2.get(size4);
                            Tag tag = element7.tag();
                            if (Parser.NamespaceHtml.equals(tag.namespace())) {
                                strArr2 = strArr6;
                                if (StringUtil.inSorted(element7.normalName(), strArr2)) {
                                    htmlTreeBuilder.m11138(m88512);
                                    if (!htmlTreeBuilder.m8908(m88512, Parser.NamespaceHtml)) {
                                        htmlTreeBuilder.m11135(qv0Var3);
                                    }
                                    for (int size5 = arrayList2.size() - 1; size5 >= 0; size5--) {
                                        Element mo8906 = htmlTreeBuilder.mo8906();
                                        if (StringUtil.inSorted(mo8906.normalName(), strArr2) && Parser.NamespaceHtml.equals(mo8906.tag().namespace())) {
                                            return true;
                                        }
                                    }
                                    return true;
                                }
                            } else {
                                strArr2 = strArr6;
                            }
                            if (tag.m11168(1)) {
                                htmlTreeBuilder.m11135(qv0Var3);
                                return false;
                            }
                            size4--;
                            strArr6 = strArr2;
                        }
                        htmlTreeBuilder.m11135(qv0Var3);
                        return false;
                    case 11:
                        qv0Var3 = this;
                        if (htmlTreeBuilder.m11131(3, m88512)) {
                            htmlTreeBuilder.m11138(m88512);
                            break;
                        }
                        htmlTreeBuilder.m11135(qv0Var3);
                        return false;
                    case '\f':
                        qv0Var3 = this;
                        if (htmlTreeBuilder.m11131(1, "body")) {
                            if (htmlTreeBuilder.m11150(strArr5)) {
                                htmlTreeBuilder.m11135(qv0Var3);
                            }
                            htmlTreeBuilder.m8918(htmlTreeBuilder.m11132("body"), false);
                            htmlTreeBuilder.f18590 = av0Var;
                            return true;
                        }
                        htmlTreeBuilder.m11135(qv0Var3);
                        return false;
                    case '\r':
                        qv0Var3 = this;
                        if (htmlTreeBuilder.m11149(str9)) {
                            if (htmlTreeBuilder.m11131(1, m88512)) {
                                htmlTreeBuilder.m11139(false);
                                break;
                            }
                        } else {
                            Element element8 = htmlTreeBuilder.f18598;
                            htmlTreeBuilder.f18598 = null;
                            if (element8 != null && htmlTreeBuilder.m11131(1, m88512)) {
                                htmlTreeBuilder.m11139(false);
                                if (!htmlTreeBuilder.m8908(m88512, Parser.NamespaceHtml)) {
                                    htmlTreeBuilder.m11135(qv0Var3);
                                }
                                htmlTreeBuilder.m11147(element8);
                                return true;
                            }
                        }
                        htmlTreeBuilder.m11135(qv0Var3);
                        return false;
                    case 14:
                        qv0Var3 = this;
                        if (htmlTreeBuilder.m11149("body")) {
                            if (htmlTreeBuilder.m11150(strArr5)) {
                                htmlTreeBuilder.m11135(qv0Var3);
                            }
                            htmlTreeBuilder.f18590 = av0Var;
                            return htmlTreeBuilder.mo8899(u0Var);
                        }
                        htmlTreeBuilder.m11135(qv0Var3);
                        return false;
                    default:
                        if (!StringUtil.inSorted(m88512, bd3.f3177)) {
                            qv0Var3 = this;
                            if (!StringUtil.inSorted(m88512, bd3.f3185)) {
                                if (StringUtil.inSorted(m88512, strArr4)) {
                                    if (!htmlTreeBuilder.m11131(1, "name")) {
                                        if (htmlTreeBuilder.m11131(1, m88512)) {
                                            htmlTreeBuilder.m11139(false);
                                            if (!htmlTreeBuilder.m8908(m88512, Parser.NamespaceHtml)) {
                                                htmlTreeBuilder.m11135(qv0Var3);
                                            }
                                            htmlTreeBuilder.m11152(m88512);
                                            htmlTreeBuilder.m11144();
                                        }
                                    }
                                    return true;
                                }
                                return m7324(u0Var, htmlTreeBuilder);
                            }
                            if (htmlTreeBuilder.m11131(1, m88512)) {
                                htmlTreeBuilder.m11139(false);
                                break;
                            }
                            htmlTreeBuilder.m11135(qv0Var3);
                            return false;
                        }
                        String str11 = pn2Var.f12972;
                        if (htmlTreeBuilder.m8908(str11, Parser.NamespaceHtml)) {
                            if (!htmlTreeBuilder.f18593.contains(htmlTreeBuilder.m8910())) {
                                htmlTreeBuilder.mo8906();
                                return true;
                            }
                        }
                        int i6 = 0;
                        for (int i7 = 8; i6 < i7; i7 = 8) {
                            i6++;
                            for (int size6 = htmlTreeBuilder.f18593.size() - 1; size6 >= 0; size6--) {
                                element2 = (Element) htmlTreeBuilder.f18593.get(size6);
                                if (element2 == null) {
                                    element2 = null;
                                    if (element2 != null) {
                                    }
                                } else if (element2.normalName().equals(str11)) {
                                    if (element2 != null) {
                                        ArrayList arrayList3 = arrayList2;
                                        qv0Var3 = this;
                                        if (arrayList3.contains(element2)) {
                                            int i8 = 1;
                                            if (!htmlTreeBuilder.m11131(1, element2.normalName())) {
                                                htmlTreeBuilder.m11135(qv0Var3);
                                                return false;
                                            }
                                            if (htmlTreeBuilder.m8910() != element2) {
                                                htmlTreeBuilder.m11135(qv0Var3);
                                            }
                                            int lastIndexOf2 = arrayList3.lastIndexOf(element2);
                                            if (lastIndexOf2 != i3) {
                                                while (true) {
                                                    lastIndexOf2 += i8;
                                                    if (lastIndexOf2 < arrayList3.size()) {
                                                        element3 = (Element) arrayList3.get(lastIndexOf2);
                                                        if (!element3.tag().m11168(128)) {
                                                            i8 = 1;
                                                        }
                                                    }
                                                }
                                                if (element3 != null) {
                                                    do {
                                                        m8910 = htmlTreeBuilder.m8910();
                                                        htmlTreeBuilder.mo8906();
                                                    } while (m8910 != element2);
                                                } else {
                                                    Element m11140 = htmlTreeBuilder.m11140(element2);
                                                    if (m11140 == null) {
                                                        htmlTreeBuilder.m11135(qv0Var3);
                                                        return true;
                                                    }
                                                    int i9 = 0;
                                                    while (true) {
                                                        if (i9 >= htmlTreeBuilder.f18593.size()) {
                                                            i9 = -1;
                                                        } else if (element2 != htmlTreeBuilder.f18593.get(i9)) {
                                                            i9++;
                                                        }
                                                    }
                                                    Element element9 = element3;
                                                    Node node = element9;
                                                    int i10 = 0;
                                                    while (true) {
                                                        i10++;
                                                        element9 = !arrayList3.contains(element9) ? element9.parent() : htmlTreeBuilder.m11140(element9);
                                                        if (element9 != null && !element9.nameIs("body")) {
                                                            if (element9 != element2) {
                                                                if (i10 > 3 && htmlTreeBuilder.f18593.contains(element9)) {
                                                                    break;
                                                                } else {
                                                                    if (!htmlTreeBuilder.f18593.contains(element9)) {
                                                                        htmlTreeBuilder.m11147(element9);
                                                                        str10 = str11;
                                                                    } else if (!arrayList3.contains(element9)) {
                                                                        htmlTreeBuilder.m11135(qv0Var3);
                                                                        break;
                                                                    } else {
                                                                        Element m11129 = HtmlTreeBuilder.m11129(element9);
                                                                        ArrayList arrayList4 = htmlTreeBuilder.f18593;
                                                                        int lastIndexOf3 = arrayList4.lastIndexOf(element9);
                                                                        str10 = str11;
                                                                        Validate.isTrue(lastIndexOf3 != -1);
                                                                        arrayList4.set(lastIndexOf3, m11129);
                                                                        int lastIndexOf4 = arrayList3.lastIndexOf(element9);
                                                                        Validate.isTrue(lastIndexOf4 != -1);
                                                                        arrayList3.set(lastIndexOf4, m11129);
                                                                        if (node == element3) {
                                                                            int i11 = 0;
                                                                            while (true) {
                                                                                if (i11 >= htmlTreeBuilder.f18593.size()) {
                                                                                    i11 = -1;
                                                                                } else if (m11129 != htmlTreeBuilder.f18593.get(i11)) {
                                                                                    i11++;
                                                                                }
                                                                            }
                                                                            i9 = i11 + 1;
                                                                        }
                                                                        m11129.appendChild(node);
                                                                        element9 = m11129;
                                                                        node = element9;
                                                                    }
                                                                    str11 = str10;
                                                                }
                                                            }
                                                        }
                                                        m11140.appendChild(node);
                                                        Element m111292 = HtmlTreeBuilder.m11129(element2);
                                                        it = element3.childNodes().iterator();
                                                        while (it.hasNext()) {
                                                            m111292.appendChild(it.next());
                                                        }
                                                        element3.appendChild(m111292);
                                                        htmlTreeBuilder.m11146(element2);
                                                        htmlTreeBuilder.m11141(m111292);
                                                        htmlTreeBuilder.f18593.add(i9, m111292);
                                                        htmlTreeBuilder.m11147(element2);
                                                        lastIndexOf = arrayList3.lastIndexOf(element3);
                                                        if (lastIndexOf != -1) {
                                                            htmlTreeBuilder.m8914("Did not find element on stack to insert after", null);
                                                            arrayList3.add(m111292);
                                                        } else {
                                                            arrayList3.add(lastIndexOf + 1, m111292);
                                                        }
                                                        arrayList2 = arrayList3;
                                                        str11 = r16;
                                                        i3 = -1;
                                                    }
                                                    String str12 = str11;
                                                    m11140.appendChild(node);
                                                    Element m1112922 = HtmlTreeBuilder.m11129(element2);
                                                    it = element3.childNodes().iterator();
                                                    while (it.hasNext()) {
                                                    }
                                                    element3.appendChild(m1112922);
                                                    htmlTreeBuilder.m11146(element2);
                                                    htmlTreeBuilder.m11141(m1112922);
                                                    htmlTreeBuilder.f18593.add(i9, m1112922);
                                                    htmlTreeBuilder.m11147(element2);
                                                    lastIndexOf = arrayList3.lastIndexOf(element3);
                                                    if (lastIndexOf != -1) {
                                                    }
                                                    arrayList2 = arrayList3;
                                                    str11 = str12;
                                                    i3 = -1;
                                                }
                                            }
                                            element3 = null;
                                            if (element3 != null) {
                                            }
                                        } else {
                                            htmlTreeBuilder.m11135(qv0Var3);
                                        }
                                        htmlTreeBuilder.m11146(element2);
                                        return true;
                                    }
                                }
                            }
                            element2 = null;
                            if (element2 != null) {
                            }
                        }
                        return true;
                    case 15:
                    case 16:
                        return m7324(u0Var, htmlTreeBuilder);
                }
            case 5:
                ln2 ln2Var = (ln2) u0Var;
                if (htmlTreeBuilder.f18594 && qv0.m8699(ln2Var)) {
                    htmlTreeBuilder.m11148();
                    htmlTreeBuilder.m11161(ln2Var, false);
                } else {
                    htmlTreeBuilder.m11148();
                    htmlTreeBuilder.m11161(ln2Var, false);
                    htmlTreeBuilder.f18594 = false;
                }
                return true;
            case 6:
                if (htmlTreeBuilder.f18591.size() > 0) {
                    return qv0.f12543.mo3549(u0Var, htmlTreeBuilder);
                }
                if (htmlTreeBuilder.m11150(strArr5)) {
                    qv0Var3 = this;
                    htmlTreeBuilder.m11135(qv0Var3);
                }
                return true;
            default:
                Validate.wtf("Unexpected state: " + ((Token$TokenType) u0Var.f14322));
                return true;
        }
    }
}
