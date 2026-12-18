package i;

import android.graphics.Matrix;
import android.support.v4.media.session.PlaybackStateCompat;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.zip.GZIPInputStream;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import me.zhanghai.android.materialprogressbar.R;
import org.jsoup.parser.Parser;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xml.sax.ext.DefaultHandler2;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ha2 extends DefaultHandler2 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f6537;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public p92 f6542 = null;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public u82 f6541 = null;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public boolean f6543 = false;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public boolean f6535 = false;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public ga2 f6536 = null;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public StringBuilder f6539 = null;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public boolean f6540 = false;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public StringBuilder f6538 = null;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static String m5764(String str, String str2) {
        if (str.equals("none")) {
            return null;
        }
        if (str.startsWith("url(") && str.endsWith(")")) {
            return str.substring(4, str.length() - 1).trim();
        }
        throw new SAXException(f30.m5288("Bad ", str2, " attribute. Expected \"none\" or \"url()\" format"));
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static c82 m5765(String str) {
        int i2;
        int m10455;
        if (str.length() == 0) {
            jk.m6314("Invalid length value (empty string)");
            return null;
        }
        int length = str.length();
        int i3 = length - 1;
        char charAt = str.charAt(i3);
        try {
            if (charAt != '%') {
                if (length > 2 && Character.isLetter(charAt)) {
                    i3 = length - 2;
                    if (Character.isLetter(str.charAt(i3))) {
                        try {
                            m10455 = zw1.m10455(str.substring(i3).toLowerCase(Locale.US));
                        } catch (IllegalArgumentException unused) {
                            throw new SAXException("Invalid length unit specifier: ".concat(str));
                        }
                    }
                }
                i2 = 1;
                return new c82(m5768(length, str), i2);
            }
            m10455 = 9;
            return new c82(m5768(length, str), i2);
        } catch (NumberFormatException e) {
            throw new SAXException("Invalid length value: ".concat(str), e);
        }
        int i4 = i3;
        i2 = m10455;
        length = i4;
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static ArrayList m5766(String str) {
        if (str.length() == 0) {
            jk.m6314("Invalid length list (empty string)");
            return null;
        }
        ArrayList arrayList = new ArrayList(1);
        gg0 gg0Var = new gg0(str);
        gg0Var.m5568();
        while (!gg0Var.m5545()) {
            float m5566 = gg0Var.m5566();
            if (Float.isNaN(m5566)) {
                StringBuilder sb = new StringBuilder("Invalid length list value: ");
                String str2 = (String) gg0Var.f6172;
                int i2 = gg0Var.f6173;
                while (!gg0Var.m5545() && !gg0.m5543(str2.charAt(gg0Var.f6173))) {
                    gg0Var.f6173++;
                }
                String substring = str2.substring(i2, gg0Var.f6173);
                gg0Var.f6173 = i2;
                sb.append(substring);
                throw new SAXException(sb.toString());
            }
            int m5570 = gg0Var.m5570();
            if (m5570 == 0) {
                m5570 = 1;
            }
            arrayList.add(new c82(m5566, m5570));
            gg0Var.O();
        }
        return arrayList;
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static int m5767(String str) {
        if ("nonzero".equals(str)) {
            return 1;
        }
        if ("evenodd".equals(str)) {
            return 2;
        }
        throw new SAXException(f30.m5292("Invalid fill-rule property: ", str));
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static float m5768(int i2, String str) {
        float m8391 = new qb1().m8391(0, i2, str);
        if (Float.isNaN(m8391)) {
            throw new SAXException(f30.m5292("Invalid float value: ", str));
        }
        return m8391;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static void m5769(c92 c92Var, Attributes attributes) {
        String str;
        for (int i2 = 0; i2 < attributes.getLength(); i2++) {
            String trim = attributes.getValue(i2).trim();
            int m10444 = zw1.m10444(attributes, i2);
            if (m10444 == 48) {
                m5782(c92Var, trim);
            } else {
                if (m10444 == 80) {
                    gg0 gg0Var = new gg0(trim);
                    gg0Var.m5568();
                    float m5566 = gg0Var.m5566();
                    gg0Var.O();
                    float m55662 = gg0Var.m5566();
                    gg0Var.O();
                    float m55663 = gg0Var.m5566();
                    gg0Var.O();
                    float m55664 = gg0Var.m5566();
                    if (Float.isNaN(m5566) || Float.isNaN(m55662) || Float.isNaN(m55663) || Float.isNaN(m55664)) {
                        str = "Invalid viewBox definition - should have four numbers";
                    } else if (m55663 < 0.0f) {
                        str = "Invalid viewBox. width cannot be negative";
                    } else if (m55664 >= 0.0f) {
                        c92Var.f3613 = new q72(m5566, m55662, m55663, m55664);
                    } else {
                        str = "Invalid viewBox. height cannot be negative";
                    }
                    jk.m6314(str);
                    return;
                }
                continue;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0096  */
    /* JADX WARN: Type inference failed for: r0v28, types: [i.s21, java.lang.Object] */
    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static t72 m5770(String str) {
        s21 s21Var;
        long j;
        int i2;
        long j2;
        long j3;
        if (str.charAt(0) != '#') {
            Locale locale = Locale.US;
            if (!str.toLowerCase(locale).startsWith("rgb(")) {
                Integer num = (Integer) ca2.f3625.get(str.toLowerCase(locale));
                if (num != null) {
                    return new t72(num.intValue());
                }
                throw new SAXException("Invalid colour keyword: ".concat(str));
            }
            gg0 gg0Var = new gg0(str.substring(4));
            gg0Var.m5568();
            float m5566 = gg0Var.m5566();
            if (!Float.isNaN(m5566) && gg0Var.m5548('%')) {
                m5566 = (m5566 * 256.0f) / 100.0f;
            }
            float m5550 = gg0Var.m5550(m5566);
            if (!Float.isNaN(m5550) && gg0Var.m5548('%')) {
                m5550 = (m5550 * 256.0f) / 100.0f;
            }
            float m55502 = gg0Var.m5550(m5550);
            if (!Float.isNaN(m55502) && gg0Var.m5548('%')) {
                m55502 = (m55502 * 256.0f) / 100.0f;
            }
            gg0Var.m5568();
            if (Float.isNaN(m55502) || !gg0Var.m5548(')')) {
                throw new SAXException("Bad rgb() colour value: ".concat(str));
            }
            return new t72((m5781(m5566) << 16) | (m5781(m5550) << 8) | m5781(m55502));
        }
        int length = str.length();
        if (1 < length) {
            long j4 = 0;
            int i3 = 1;
            while (i3 < length) {
                char charAt = str.charAt(i3);
                if (charAt < '0' || charAt > '9') {
                    if (charAt >= 'A' && charAt <= 'F') {
                        j = j4 << 4;
                        i2 = charAt - 'A';
                    } else {
                        if (charAt < 'a' || charAt > 'f') {
                            break;
                        }
                        j = j4 << 4;
                        i2 = charAt - 'a';
                    }
                    j2 = j + i2;
                    j3 = 10;
                } else {
                    j2 = j4 << 4;
                    j3 = charAt - '0';
                }
                j4 = j2 + j3;
                if (j4 > 4294967295L) {
                    break;
                }
                i3++;
            }
            if (i3 != 1) {
                ?? obj = new Object();
                obj.f13284 = j4;
                obj.f13283 = i3;
                s21Var = obj;
                if (s21Var != null) {
                    throw new SAXException("Bad hex colour value: ".concat(str));
                }
                long j5 = s21Var.f13284;
                int i4 = s21Var.f13283;
                if (i4 == 7) {
                    return new t72((int) j5);
                }
                if (i4 != 4) {
                    throw new SAXException("Bad hex colour value: ".concat(str));
                }
                int i5 = (int) j5;
                int i6 = i5 & 3840;
                int i7 = i5 & 240;
                int i8 = i5 & 15;
                return new t72(i8 | (i6 << 12) | (i6 << 16) | (i7 << 8) | (i7 << 4) | (i8 << 4));
            }
        }
        s21Var = null;
        if (s21Var != null) {
        }
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static ArrayList m5771(String str) {
        gg0 gg0Var = new gg0(str);
        ArrayList arrayList = null;
        do {
            String m5565 = gg0Var.m5565();
            if (m5565 == null) {
                m5565 = gg0Var.m5569(',');
            }
            if (m5565 == null) {
                break;
            }
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(m5565);
            gg0Var.O();
        } while (!gg0Var.m5545());
        return arrayList;
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static float m5772(String str) {
        int length = str.length();
        if (length != 0) {
            return m5768(length, str);
        }
        jk.m6314("Invalid float value (empty string)");
        return 0.0f;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static void m5773(w82 w82Var, Attributes attributes) {
        Boolean bool;
        for (int i2 = 0; i2 < attributes.getLength(); i2++) {
            String qName = attributes.getQName(i2);
            if (qName.equals("id") || qName.equals("xml:id")) {
                w82Var.f15609 = attributes.getValue(i2).trim();
                return;
            }
            if (qName.equals("xml:space")) {
                String trim = attributes.getValue(i2).trim();
                if ("default".equals(trim)) {
                    bool = Boolean.FALSE;
                } else {
                    if (!"preserve".equals(trim)) {
                        throw new SAXException(f30.m5292("Invalid value for \"xml:space\" attribute: ", trim));
                    }
                    bool = Boolean.TRUE;
                }
                w82Var.f15607 = bool;
                return;
            }
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static void m5774(x72 x72Var, Attributes attributes) {
        Boolean bool;
        int i2;
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            String trim = attributes.getValue(i3).trim();
            int m10444 = zw1.m10444(attributes, i3);
            if (m10444 == 23) {
                x72Var.f16121 = m5783(trim);
            } else if (m10444 == 24) {
                if ("objectBoundingBox".equals(trim)) {
                    bool = Boolean.FALSE;
                } else {
                    if (!"userSpaceOnUse".equals(trim)) {
                        jk.m6314("Invalid value for attribute gradientUnits");
                        return;
                    }
                    bool = Boolean.TRUE;
                }
                x72Var.f16120 = bool;
            } else if (m10444 != 26) {
                if (m10444 != 60) {
                    continue;
                } else {
                    if (trim != null) {
                        try {
                            if (trim.equals("pad")) {
                                i2 = 1;
                            } else if (trim.equals("reflect")) {
                                i2 = 2;
                            } else if (trim.equals("repeat")) {
                                i2 = 3;
                            } else {
                                jk.m6316("No enum constant com.caverock.androidsvg.SVG.GradientSpread.".concat(trim));
                            }
                            x72Var.f16118 = i2;
                        } catch (IllegalArgumentException unused) {
                            throw new SAXException(f30.m5288("Invalid spreadMethod attribute. \"", trim, "\" is not a valid value."));
                        }
                    } else {
                        jk.m6313("Name is null");
                    }
                    i2 = 0;
                    x72Var.f16118 = i2;
                }
            } else if ("http://www.w3.org/1999/xlink".equals(attributes.getURI(i3))) {
                x72Var.f16119 = trim;
            }
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static void m5775(s82 s82Var, Attributes attributes) {
        for (int i2 = 0; i2 < attributes.getLength(); i2++) {
            String trim = attributes.getValue(i2).trim();
            int m10444 = zw1.m10444(attributes, i2);
            if (m10444 != 73) {
                switch (m10444) {
                    case 52:
                        gg0 gg0Var = new gg0(trim);
                        HashSet hashSet = new HashSet();
                        while (!gg0Var.m5545()) {
                            String m5569 = gg0Var.m5569(' ');
                            hashSet.add(m5569.startsWith("http://www.w3.org/TR/SVG11/feature#") ? m5569.substring(35) : "UNSUPPORTED");
                            gg0Var.m5568();
                        }
                        s82Var.mo9112(hashSet);
                        break;
                    case 53:
                        s82Var.mo9116(trim);
                        break;
                    case 54:
                        gg0 gg0Var2 = new gg0(trim);
                        HashSet hashSet2 = new HashSet();
                        while (!gg0Var2.m5545()) {
                            hashSet2.add(gg0Var2.m5569(' '));
                            gg0Var2.m5568();
                        }
                        s82Var.mo9114(hashSet2);
                        break;
                    case 55:
                        ArrayList m5771 = m5771(trim);
                        s82Var.mo9113(m5771 != null ? new HashSet(m5771) : new HashSet(0));
                        break;
                }
            } else {
                gg0 gg0Var3 = new gg0(trim);
                HashSet hashSet3 = new HashSet();
                while (!gg0Var3.m5545()) {
                    String m55692 = gg0Var3.m5569(' ');
                    int indexOf = m55692.indexOf(45);
                    if (indexOf != -1) {
                        m55692 = m55692.substring(0, indexOf);
                    }
                    hashSet3.add(new Locale(m55692, "", "").getLanguage());
                    gg0Var3.m5568();
                }
                s82Var.mo9115(hashSet3);
            }
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static void m5776(l92 l92Var, Attributes attributes) {
        for (int i2 = 0; i2 < attributes.getLength(); i2++) {
            String trim = attributes.getValue(i2).trim();
            int m10444 = zw1.m10444(attributes, i2);
            if (m10444 == 9) {
                l92Var.f8886 = m5766(trim);
            } else if (m10444 == 10) {
                l92Var.f8884 = m5766(trim);
            } else if (m10444 == 82) {
                l92Var.f8885 = m5766(trim);
            } else if (m10444 == 83) {
                l92Var.f8887 = m5766(trim);
            }
        }
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static void m5777(a82 a82Var, Attributes attributes) {
        for (int i2 = 0; i2 < attributes.getLength(); i2++) {
            if (fa2.m5331(attributes.getLocalName(i2)) == fa2.f5461) {
                a82Var.mo3372(m5783(attributes.getValue(i2)));
            }
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static void m5778(l82 l82Var, Attributes attributes, String str) {
        for (int i2 = 0; i2 < attributes.getLength(); i2++) {
            if (fa2.m5331(attributes.getLocalName(i2)) == fa2.f5459) {
                gg0 gg0Var = new gg0(attributes.getValue(i2));
                ArrayList arrayList = new ArrayList();
                gg0Var.m5568();
                while (!gg0Var.m5545()) {
                    float m5566 = gg0Var.m5566();
                    if (Float.isNaN(m5566)) {
                        throw new SAXException(f30.m5288("Invalid <", str, "> points attribute. Non-coordinate content found in list."));
                    }
                    gg0Var.O();
                    float m55662 = gg0Var.m5566();
                    if (Float.isNaN(m55662)) {
                        throw new SAXException(f30.m5288("Invalid <", str, "> points attribute. There should be an even number of coordinates."));
                    }
                    gg0Var.O();
                    arrayList.add(Float.valueOf(m5566));
                    arrayList.add(Float.valueOf(m55662));
                }
                l82Var.f8868 = new float[arrayList.size()];
                Iterator it = arrayList.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    l82Var.f8868[i3] = ((Float) it.next()).floatValue();
                    i3++;
                }
            }
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static void m5779(w82 w82Var, Attributes attributes) {
        for (int i2 = 0; i2 < attributes.getLength(); i2++) {
            String trim = attributes.getValue(i2).trim();
            if (trim.length() != 0) {
                int m10444 = zw1.m10444(attributes, i2);
                if (m10444 == 0) {
                    bm bmVar = new bm(trim);
                    ArrayList arrayList = null;
                    while (!bmVar.m5545()) {
                        String m3798 = bmVar.m3798();
                        if (m3798 == null) {
                            throw new SAXException("Invalid value for \"class\" attribute: ".concat(trim));
                        }
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(m3798);
                        bmVar.m5568();
                    }
                    w82Var.f15608 = arrayList;
                } else if (m10444 != 72) {
                    q82 q82Var = w82Var.f15605;
                    if (q82Var == null) {
                        q82Var = new q82();
                        w82Var.f15605 = q82Var;
                    }
                    m5785(q82Var, attributes.getLocalName(i2), attributes.getValue(i2).trim());
                } else {
                    gg0 gg0Var = new gg0(trim.replaceAll("/\\*.*?\\*/", ""));
                    while (true) {
                        String m5569 = gg0Var.m5569(':');
                        gg0Var.m5568();
                        if (gg0Var.m5548(':')) {
                            gg0Var.m5568();
                            String m55692 = gg0Var.m5569(';');
                            if (m55692 != null) {
                                gg0Var.m5568();
                                if (gg0Var.m5545() || gg0Var.m5548(';')) {
                                    q82 q82Var2 = w82Var.f15606;
                                    if (q82Var2 == null) {
                                        q82Var2 = new q82();
                                        w82Var.f15606 = q82Var2;
                                    }
                                    m5785(q82Var2, m5569, m55692);
                                    gg0Var.m5568();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static int m5780(String str) {
        if ("italic".equals(str)) {
            return 2;
        }
        if ("normal".equals(str)) {
            return 1;
        }
        return "oblique".equals(str) ? 3 : 0;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static int m5781(float f) {
        if (f < 0.0f) {
            return 0;
        }
        if (f > 255.0f) {
            return 255;
        }
        return Math.round(f);
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static void m5782(a92 a92Var, String str) {
        int i2;
        gg0 gg0Var = new gg0(str);
        gg0Var.m5568();
        String m5569 = gg0Var.m5569(' ');
        if ("defer".equals(m5569)) {
            gg0Var.m5568();
            m5569 = gg0Var.m5569(' ');
        }
        xx1 xx1Var = (xx1) ba2.f3104.get(m5569);
        gg0Var.m5568();
        if (gg0Var.m5545()) {
            i2 = 0;
        } else {
            String m55692 = gg0Var.m5569(' ');
            if (m55692.equals("meet")) {
                i2 = 1;
            } else {
                if (!m55692.equals("slice")) {
                    throw new SAXException("Invalid preserveAspectRatio definition: ".concat(str));
                }
                i2 = 2;
            }
        }
        a92Var.f2606 = new yx1(xx1Var, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0223 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0059  */
    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Matrix m5783(String str) {
        String str2;
        Matrix matrix = new Matrix();
        gg0 gg0Var = new gg0(str);
        gg0Var.m5568();
        while (!gg0Var.m5545()) {
            String str3 = (String) gg0Var.f6172;
            if (!gg0Var.m5545()) {
                int i2 = gg0Var.f6173;
                int charAt = str3.charAt(i2);
                while (true) {
                    if ((charAt < 97 || charAt > 122) && (charAt < 65 || charAt > 90)) {
                        break;
                    }
                    charAt = gg0Var.m5557();
                }
                int i3 = gg0Var.f6173;
                while (gg0.m5543(charAt)) {
                    charAt = gg0Var.m5557();
                }
                if (charAt == 40) {
                    gg0Var.f6173++;
                    str2 = str3.substring(i2, i3);
                    if (str2 != null) {
                        throw new SAXException("Bad transform function encountered in transform list: ".concat(str));
                    }
                    if (str2.equals("matrix")) {
                        gg0Var.m5568();
                        float m5566 = gg0Var.m5566();
                        gg0Var.O();
                        float m55662 = gg0Var.m5566();
                        gg0Var.O();
                        float m55663 = gg0Var.m5566();
                        gg0Var.O();
                        float m55664 = gg0Var.m5566();
                        gg0Var.O();
                        float m55665 = gg0Var.m5566();
                        gg0Var.O();
                        float m55666 = gg0Var.m5566();
                        gg0Var.m5568();
                        if (Float.isNaN(m55666) || !gg0Var.m5548(')')) {
                            throw new SAXException("Invalid transform list: ".concat(str));
                        }
                        Matrix matrix2 = new Matrix();
                        matrix2.setValues(new float[]{m5566, m55663, m55665, m55662, m55664, m55666, 0.0f, 0.0f, 1.0f});
                        matrix.preConcat(matrix2);
                    } else if (str2.equals("translate")) {
                        gg0Var.m5568();
                        float m55667 = gg0Var.m5566();
                        float m5567 = gg0Var.m5567();
                        gg0Var.m5568();
                        if (Float.isNaN(m55667) || !gg0Var.m5548(')')) {
                            throw new SAXException("Invalid transform list: ".concat(str));
                        }
                        if (Float.isNaN(m5567)) {
                            matrix.preTranslate(m55667, 0.0f);
                        } else {
                            matrix.preTranslate(m55667, m5567);
                        }
                    } else if (str2.equals("scale")) {
                        gg0Var.m5568();
                        float m55668 = gg0Var.m5566();
                        float m55672 = gg0Var.m5567();
                        gg0Var.m5568();
                        if (Float.isNaN(m55668) || !gg0Var.m5548(')')) {
                            throw new SAXException("Invalid transform list: ".concat(str));
                        }
                        if (Float.isNaN(m55672)) {
                            matrix.preScale(m55668, m55668);
                        } else {
                            matrix.preScale(m55668, m55672);
                        }
                    } else if (str2.equals("rotate")) {
                        gg0Var.m5568();
                        float m55669 = gg0Var.m5566();
                        float m55673 = gg0Var.m5567();
                        float m55674 = gg0Var.m5567();
                        gg0Var.m5568();
                        if (Float.isNaN(m55669) || !gg0Var.m5548(')')) {
                            throw new SAXException("Invalid transform list: ".concat(str));
                        }
                        if (Float.isNaN(m55673)) {
                            matrix.preRotate(m55669);
                        } else {
                            if (Float.isNaN(m55674)) {
                                throw new SAXException("Invalid transform list: ".concat(str));
                            }
                            matrix.preRotate(m55669, m55673, m55674);
                        }
                    } else if (str2.equals("skewX")) {
                        gg0Var.m5568();
                        float m556610 = gg0Var.m5566();
                        gg0Var.m5568();
                        if (Float.isNaN(m556610) || !gg0Var.m5548(')')) {
                            throw new SAXException("Invalid transform list: ".concat(str));
                        }
                        matrix.preSkew((float) Math.tan(Math.toRadians(m556610)), 0.0f);
                    } else {
                        if (!str2.equals("skewY")) {
                            throw new SAXException(f30.m5288("Invalid transform list fn: ", str2, ")"));
                        }
                        gg0Var.m5568();
                        float m556611 = gg0Var.m5566();
                        gg0Var.m5568();
                        if (Float.isNaN(m556611) || !gg0Var.m5548(')')) {
                            throw new SAXException("Invalid transform list: ".concat(str));
                        }
                        matrix.preSkew(0.0f, (float) Math.tan(Math.toRadians(m556611)));
                    }
                    if (gg0Var.m5545()) {
                        break;
                    }
                    gg0Var.O();
                } else {
                    gg0Var.f6173 = i2;
                }
            }
            str2 = null;
            if (str2 != null) {
            }
        }
        return matrix;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [i.z82, i.h82, java.lang.Object] */
    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static z82 m5784(String str, String str2) {
        boolean startsWith = str.startsWith("url(");
        z82 z82Var = u72.f14479;
        z82 z82Var2 = null;
        if (!startsWith) {
            if (str.equals("none")) {
                return null;
            }
            return !str.equals("currentColor") ? m5770(str) : z82Var;
        }
        int indexOf = str.indexOf(")");
        if (indexOf == -1) {
            throw new SAXException(f30.m5288("Bad ", str2, " attribute. Unterminated url() reference"));
        }
        String trim = str.substring(4, indexOf).trim();
        String trim2 = str.substring(indexOf + 1).trim();
        if (trim2.length() > 0) {
            if (trim2.equals("none")) {
                z82Var = null;
            } else if (!trim2.equals("currentColor")) {
                z82Var = m5770(trim2);
            }
            z82Var2 = z82Var;
        }
        ?? obj = new Object();
        obj.f6514 = trim;
        obj.f6515 = z82Var2;
        return obj;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x0057. Please report as an issue. */
    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static void m5785(q82 q82Var, String str, String str2) {
        long j;
        long j2;
        String str3;
        Boolean bool;
        String m5569;
        c82 m5564;
        if (str2.length() == 0 || str2.equals("inherit")) {
            return;
        }
        int ordinal = fa2.m5331(str).ordinal();
        int i2 = 5;
        p7 p7Var = null;
        r4 = null;
        r4 = null;
        c82[] c82VarArr = null;
        String str4 = null;
        if (ordinal == 1) {
            if (!"auto".equals(str2)) {
                if (!str2.toLowerCase(Locale.US).startsWith("rect(")) {
                    str3 = "Invalid clip attribute shape. Only rect() is supported.";
                    jk.m6314(str3);
                    return;
                }
                gg0 gg0Var = new gg0(str2.substring(5));
                gg0Var.m5568();
                c82 m5786 = m5786(gg0Var);
                gg0Var.O();
                c82 m57862 = m5786(gg0Var);
                gg0Var.O();
                c82 m57863 = m5786(gg0Var);
                gg0Var.O();
                c82 m57864 = m5786(gg0Var);
                gg0Var.m5568();
                if (!gg0Var.m5548(')')) {
                    throw new SAXException("Bad rect() clip definition: ".concat(str2));
                }
                p7Var = new p7(14);
                p7Var.f11547 = m5786;
                p7Var.f11549 = m57862;
                p7Var.f11548 = m57863;
                p7Var.f11545 = m57864;
            }
            q82Var.O = p7Var;
            j = q82Var.f12089;
            j2 = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            q82Var.f12089 = j | j2;
        }
        if (ordinal == 2) {
            q82Var.f12094 = m5764(str2, str);
            j = q82Var.f12089;
            j2 = 268435456;
        } else if (ordinal == 4) {
            q82Var.f12112 = m5767(str2);
            j = q82Var.f12089;
            j2 = 536870912;
        } else if (ordinal == 5) {
            q82Var.f12102 = m5770(str2);
            j = q82Var.f12089;
            j2 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        } else if (ordinal == 8) {
            if (!"ltr".equals(str2)) {
                if (!"rtl".equals(str2)) {
                    throw new SAXException("Invalid direction property: ".concat(str2));
                }
                r3 = 2;
            }
            q82Var.f12113 = r3;
            j = q82Var.f12089;
            j2 = 68719476736L;
        } else if (ordinal == 35) {
            q82Var.f12095 = m5764(str2, str);
            j = q82Var.f12089;
            j2 = 1073741824;
        } else if (ordinal == 40) {
            q82Var.f12104 = Float.valueOf(m5787(str2));
            j = q82Var.f12089;
            j2 = PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        } else if (ordinal == 42) {
            if ("visible".equals(str2) || "auto".equals(str2)) {
                bool = Boolean.TRUE;
            } else {
                if (!"hidden".equals(str2) && !"scroll".equals(str2)) {
                    throw new SAXException("Invalid toverflow property: ".concat(str2));
                }
                bool = Boolean.FALSE;
            }
            q82Var.f12105 = bool;
            j = q82Var.f12089;
            j2 = PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
        } else if (ordinal != 78) {
            u72 u72Var = u72.f14479;
            if (ordinal == 58) {
                if (str2.equals("currentColor")) {
                    q82Var.f12093 = u72Var;
                } else {
                    q82Var.f12093 = m5770(str2);
                }
                j = q82Var.f12089;
                j2 = 2147483648L;
            } else if (ordinal == 59) {
                q82Var.f12122 = Float.valueOf(m5787(str2));
                j = q82Var.f12089;
                j2 = 4294967296L;
            } else if (ordinal == 74) {
                if (!"start".equals(str2)) {
                    if ("middle".equals(str2)) {
                        r3 = 2;
                    } else {
                        if (!"end".equals(str2)) {
                            throw new SAXException("Invalid text-anchor property: ".concat(str2));
                        }
                        r3 = 3;
                    }
                }
                q82Var.f12111 = r3;
                j = q82Var.f12089;
                j2 = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
            } else if (ordinal != 75) {
                switch (ordinal) {
                    case 14:
                        if (str2.indexOf(R.styleable.AppCompatTheme_windowMinWidthMajor) < 0) {
                            if ("|inline|block|list-item|run-in|compact|marker|table|inline-table|table-row-group|table-header-group|table-footer-group|table-row|table-column-group|table-column|table-cell|table-caption|none|".indexOf("|" + str2 + '|') != -1) {
                                q82Var.f12096 = Boolean.valueOf(!str2.equals("none"));
                                j = q82Var.f12089;
                                j2 = 16777216;
                                break;
                            }
                        }
                        throw new SAXException("Invalid value for \"display\" attribute: ".concat(str2));
                    case 15:
                        q82Var.f12090 = m5784(str2, "fill");
                        j = q82Var.f12089;
                        j2 = 1;
                        break;
                    case 16:
                        q82Var.f12117 = m5767(str2);
                        j = q82Var.f12089;
                        j2 = 2;
                        break;
                    case 17:
                        q82Var.f12092 = Float.valueOf(m5787(str2));
                        j = q82Var.f12089;
                        j2 = 4;
                        break;
                    case 18:
                        if ("|caption|icon|menu|message-box|small-caption|status-bar|".indexOf("|" + str2 + '|') == -1) {
                            gg0 gg0Var2 = new gg0(str2);
                            int i3 = 0;
                            Integer num = null;
                            String str5 = null;
                            while (true) {
                                m5569 = gg0Var2.m5569('/');
                                gg0Var2.m5568();
                                if (m5569 == null) {
                                    str3 = "Invalid font style attribute: missing font size and family";
                                } else if (num == null || i3 == 0) {
                                    if (!m5569.equals("normal") && (num != null || (num = (Integer) ea2.f4951.get(m5569)) == null)) {
                                        if (i3 != 0 || (i3 = m5780(m5569)) == 0) {
                                            if (str5 == null && m5569.equals("small-caps")) {
                                                str5 = m5569;
                                            }
                                        }
                                    }
                                }
                            }
                            c82 c82Var = (c82) da2.f4308.get(m5569);
                            if (c82Var == null) {
                                c82Var = m5765(m5569);
                            }
                            if (gg0Var2.m5548('/')) {
                                gg0Var2.m5568();
                                String m55692 = gg0Var2.m5569(' ');
                                if (m55692 == null) {
                                    str3 = "Invalid font style attribute: missing line-height";
                                    jk.m6314(str3);
                                    return;
                                } else {
                                    m5765(m55692);
                                    gg0Var2.m5568();
                                }
                            }
                            if (!gg0Var2.m5545()) {
                                int i4 = gg0Var2.f6173;
                                gg0Var2.f6173 = gg0Var2.f6175;
                                str4 = ((String) gg0Var2.f6172).substring(i4);
                            }
                            q82Var.f12103 = m5771(str4);
                            q82Var.f12107 = c82Var;
                            q82Var.f12108 = Integer.valueOf(num == null ? 400 : num.intValue());
                            q82Var.f12118 = i3 != 0 ? i3 : 1;
                            j = q82Var.f12089;
                            j2 = 122880;
                            break;
                        } else {
                            return;
                        }
                    case 19:
                        q82Var.f12103 = m5771(str2);
                        j = q82Var.f12089;
                        j2 = PlaybackStateCompat.ACTION_PLAY_FROM_URI;
                        break;
                    case 20:
                        c82 c82Var2 = (c82) da2.f4308.get(str2);
                        if (c82Var2 == null) {
                            c82Var2 = m5765(str2);
                        }
                        q82Var.f12107 = c82Var2;
                        j = q82Var.f12089;
                        j2 = PlaybackStateCompat.ACTION_PREPARE;
                        break;
                    case 21:
                        Integer num2 = (Integer) ea2.f4951.get(str2);
                        if (num2 == null) {
                            throw new SAXException("Invalid font-weight property: ".concat(str2));
                        }
                        q82Var.f12108 = num2;
                        j = q82Var.f12089;
                        j2 = PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
                        break;
                    case 22:
                        int m5780 = m5780(str2);
                        if (m5780 == 0) {
                            throw new SAXException("Invalid font-style property: ".concat(str2));
                        }
                        q82Var.f12118 = m5780;
                        j = q82Var.f12089;
                        j2 = PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
                        break;
                    default:
                        switch (ordinal) {
                            case 28:
                                String m5764 = m5764(str2, str);
                                q82Var.f12106 = m5764;
                                q82Var.f12098 = m5764;
                                q82Var.f12099 = m5764;
                                j = q82Var.f12089;
                                j2 = 14680064;
                                break;
                            case 29:
                                q82Var.f12106 = m5764(str2, str);
                                j = q82Var.f12089;
                                j2 = PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE;
                                break;
                            case 30:
                                q82Var.f12098 = m5764(str2, str);
                                j = q82Var.f12089;
                                j2 = 4194304;
                                break;
                            case 31:
                                q82Var.f12099 = m5764(str2, str);
                                j = q82Var.f12089;
                                j2 = 8388608;
                                break;
                            default:
                                switch (ordinal) {
                                    case 62:
                                        if (str2.equals("currentColor")) {
                                            q82Var.f12100 = u72Var;
                                        } else {
                                            q82Var.f12100 = m5770(str2);
                                        }
                                        j = q82Var.f12089;
                                        j2 = 67108864;
                                        break;
                                    case 63:
                                        q82Var.f12101 = Float.valueOf(m5787(str2));
                                        j = q82Var.f12089;
                                        j2 = 134217728;
                                        break;
                                    case 64:
                                        q82Var.f12091 = m5784(str2, "stroke");
                                        j = q82Var.f12089;
                                        j2 = 8;
                                        break;
                                    case 65:
                                        if ("none".equals(str2)) {
                                            q82Var.f12109 = null;
                                        } else {
                                            gg0 gg0Var3 = new gg0(str2);
                                            gg0Var3.m5568();
                                            if (!gg0Var3.m5545() && (m5564 = gg0Var3.m5564()) != null) {
                                                if (m5564.m3934()) {
                                                    throw new SAXException("Invalid stroke-dasharray. Dash segemnts cannot be negative: ".concat(str2));
                                                }
                                                float f = m5564.f3603;
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.add(m5564);
                                                while (!gg0Var3.m5545()) {
                                                    gg0Var3.O();
                                                    c82 m55642 = gg0Var3.m5564();
                                                    if (m55642 == null) {
                                                        throw new SAXException("Invalid stroke-dasharray. Non-Length content found: ".concat(str2));
                                                    }
                                                    if (m55642.m3934()) {
                                                        throw new SAXException("Invalid stroke-dasharray. Dash segemnts cannot be negative: ".concat(str2));
                                                    }
                                                    arrayList.add(m55642);
                                                    f += m55642.f3603;
                                                }
                                                if (f != 0.0f) {
                                                    c82VarArr = (c82[]) arrayList.toArray(new c82[arrayList.size()]);
                                                }
                                            }
                                            q82Var.f12109 = c82VarArr;
                                        }
                                        j = q82Var.f12089;
                                        j2 = 512;
                                        break;
                                    case 66:
                                        q82Var.f12110 = m5765(str2);
                                        j = q82Var.f12089;
                                        j2 = PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
                                        break;
                                    case 67:
                                        if (!"butt".equals(str2)) {
                                            if ("round".equals(str2)) {
                                                r3 = 2;
                                            } else {
                                                if (!"square".equals(str2)) {
                                                    throw new SAXException("Invalid stroke-linecap property: ".concat(str2));
                                                }
                                                r3 = 3;
                                            }
                                        }
                                        q82Var.f12115 = r3;
                                        j = q82Var.f12089;
                                        j2 = 64;
                                        break;
                                    case 68:
                                        if (!"miter".equals(str2)) {
                                            if ("round".equals(str2)) {
                                                r3 = 2;
                                            } else {
                                                if (!"bevel".equals(str2)) {
                                                    throw new SAXException("Invalid stroke-linejoin property: ".concat(str2));
                                                }
                                                r3 = 3;
                                            }
                                        }
                                        q82Var.f12120 = r3;
                                        j = q82Var.f12089;
                                        j2 = 128;
                                        break;
                                    case 69:
                                        q82Var.f12088 = Float.valueOf(m5772(str2));
                                        j = q82Var.f12089;
                                        j2 = 256;
                                        break;
                                    case 70:
                                        q82Var.f12086 = Float.valueOf(m5787(str2));
                                        j = q82Var.f12089;
                                        j2 = 16;
                                        break;
                                    case 71:
                                        q82Var.f12087 = m5765(str2);
                                        j = q82Var.f12089;
                                        j2 = 32;
                                        break;
                                    default:
                                        switch (ordinal) {
                                            case 88:
                                                if (str2.equals("currentColor")) {
                                                    q82Var.f12121 = u72Var;
                                                } else {
                                                    q82Var.f12121 = m5770(str2);
                                                }
                                                j = q82Var.f12089;
                                                j2 = 8589934592L;
                                                break;
                                            case 89:
                                                q82Var.f12116 = Float.valueOf(m5787(str2));
                                                j = q82Var.f12089;
                                                j2 = 17179869184L;
                                                break;
                                            case 90:
                                                if (str2.indexOf(R.styleable.AppCompatTheme_windowMinWidthMajor) < 0) {
                                                    if ("|visible|hidden|collapse|".indexOf("|" + str2 + '|') != -1) {
                                                        q82Var.f12097 = Boolean.valueOf(str2.equals("visible"));
                                                        j = q82Var.f12089;
                                                        j2 = 33554432;
                                                        break;
                                                    }
                                                }
                                                throw new SAXException("Invalid value for \"visibility\" attribute: ".concat(str2));
                                            default:
                                                return;
                                        }
                                }
                        }
                }
            } else {
                if ("none".equals(str2)) {
                    i2 = 1;
                } else if ("underline".equals(str2)) {
                    i2 = 2;
                } else if ("overline".equals(str2)) {
                    i2 = 3;
                } else if ("line-through".equals(str2)) {
                    i2 = 4;
                } else if (!"blink".equals(str2)) {
                    throw new SAXException("Invalid text-decoration property: ".concat(str2));
                }
                q82Var.f12119 = i2;
                j = q82Var.f12089;
                j2 = PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
            }
        } else {
            if (!"none".equals(str2)) {
                if (!"non-scaling-stroke".equals(str2)) {
                    throw new SAXException("Invalid vector-effect property: ".concat(str2));
                }
                r3 = 2;
            }
            q82Var.f12114 = r3;
            j = q82Var.f12089;
            j2 = 34359738368L;
        }
        q82Var.f12089 = j | j2;
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static c82 m5786(gg0 gg0Var) {
        return gg0Var.m5552("auto") ? new c82(0.0f) : gg0Var.m5564();
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static float m5787(String str) {
        float m5772 = m5772(str);
        float f = 0.0f;
        if (m5772 >= 0.0f) {
            f = 1.0f;
            if (m5772 <= 1.0f) {
                return m5772;
            }
        }
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [i.y82, java.lang.Object, i.m92] */
    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void characters(char[] cArr, int i2, int i3) {
        StringBuilder sb;
        if (this.f6543) {
            return;
        }
        if (this.f6535) {
            sb = this.f6539;
            if (sb == null) {
                sb = new StringBuilder(i3);
                this.f6539 = sb;
            }
        } else {
            if (!this.f6540) {
                u82 u82Var = this.f6541;
                if (u82Var instanceof j92) {
                    t82 t82Var = (t82) u82Var;
                    int size = t82Var.f13872.size();
                    y82 y82Var = size == 0 ? null : (y82) t82Var.f13872.get(size - 1);
                    if (y82Var instanceof m92) {
                        m92 m92Var = (m92) y82Var;
                        m92Var.f9489 = m92Var.f9489.concat(new String(cArr, i2, i3));
                        return;
                    }
                    t82 t82Var2 = (t82) this.f6541;
                    String str = new String(cArr, i2, i3);
                    ?? obj = new Object();
                    obj.f9489 = str;
                    t82Var2.mo6206(obj);
                    return;
                }
                return;
            }
            sb = this.f6538;
            if (sb == null) {
                sb = new StringBuilder(i3);
                this.f6538 = sb;
            }
        }
        sb.append(cArr, i2, i3);
    }

    @Override // org.xml.sax.ext.DefaultHandler2, org.xml.sax.ext.LexicalHandler
    public final void comment(char[] cArr, int i2, int i3) {
        if (this.f6543 || !this.f6540) {
            return;
        }
        StringBuilder sb = this.f6538;
        if (sb == null) {
            sb = new StringBuilder(i3);
            this.f6538 = sb;
        }
        sb.append(cArr, i2, i3);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void endDocument() {
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, i.hm] */
    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void endElement(String str, String str2, String str3) {
        StringBuilder sb;
        if (this.f6543) {
            int i2 = this.f6537 - 1;
            this.f6537 = i2;
            if (i2 == 0) {
                this.f6543 = false;
                return;
            }
        }
        if (Parser.NamespaceSvg.equals(str) || "".equals(str)) {
            switch (ga2.m5496(str2).ordinal()) {
                case 0:
                case 3:
                case 4:
                case 7:
                case 8:
                case 10:
                case 11:
                case 12:
                case 14:
                case 17:
                case 19:
                case 20:
                case 22:
                case 23:
                case 24:
                case 25:
                case 28:
                case 29:
                case 30:
                    this.f6541 = ((y82) this.f6541).f16636;
                    return;
                case 1:
                case 2:
                case 6:
                case 9:
                case 13:
                case 15:
                case 16:
                case 18:
                case 27:
                default:
                    return;
                case 5:
                case 26:
                    this.f6535 = false;
                    ga2 ga2Var = this.f6536;
                    if (ga2Var == ga2.f6044 || ga2Var == ga2.f6041) {
                        p92 p92Var = this.f6542;
                        this.f6539.getClass();
                        p92Var.getClass();
                    }
                    sb = this.f6539;
                    break;
                case 21:
                    StringBuilder sb2 = this.f6538;
                    if (sb2 != null) {
                        this.f6540 = false;
                        String sb3 = sb2.toString();
                        ?? obj = new Object();
                        obj.f6725 = false;
                        p92 p92Var2 = this.f6542;
                        bm bmVar = new bm(sb3);
                        bmVar.m5568();
                        p92Var2.f11584.m5170(obj.m5861(bmVar));
                        sb = this.f6538;
                        break;
                    } else {
                        return;
                    }
            }
            sb.setLength(0);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, i.p92] */
    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void startDocument() {
        ?? obj = new Object();
        obj.f11585 = null;
        obj.f11584 = new em(0, (byte) 0);
        obj.f11586 = new HashMap();
        this.f6542 = obj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x04f4, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c8, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:542:0x0873, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:610:0x098f, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:718:0x0b4e, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x0041. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:209:0x0349. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:284:0x047d. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:285:0x0480. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0090. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:353:0x0581. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:471:0x076f. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:520:0x0810. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:600:0x0950. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:707:0x0b21. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0705  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0732 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v20, types: [i.u82] */
    /* JADX WARN: Type inference failed for: r0v35, types: [i.u82] */
    /* JADX WARN: Type inference failed for: r1v103, types: [i.y82, i.w82, i.s82, i.t82, i.a82, i.l92] */
    /* JADX WARN: Type inference failed for: r1v105, types: [i.y82, i.k92, i.w82, i.u82, i.s82, i.t82] */
    /* JADX WARN: Type inference failed for: r1v108, types: [i.y82, i.w82, i.f92, i.s82, i.t82] */
    /* JADX WARN: Type inference failed for: r1v111, types: [i.y82, i.w82, i.u82, i.g92, i.s82, i.t82, i.l92] */
    /* JADX WARN: Type inference failed for: r1v113, types: [i.y82, i.w82, i.s82, i.t82, i.a82, i.n92] */
    /* JADX WARN: Type inference failed for: r1v114, types: [i.u82] */
    /* JADX WARN: Type inference failed for: r1v116 */
    /* JADX WARN: Type inference failed for: r1v117, types: [i.s82, i.c92] */
    /* JADX WARN: Type inference failed for: r1v123 */
    /* JADX WARN: Type inference failed for: r1v124 */
    /* JADX WARN: Type inference failed for: r1v127 */
    /* JADX WARN: Type inference failed for: r1v128 */
    /* JADX WARN: Type inference failed for: r1v129 */
    /* JADX WARN: Type inference failed for: r1v130 */
    /* JADX WARN: Type inference failed for: r1v14, types: [i.y82, i.w82, i.s82, i.t82, i.s72, i.a82] */
    /* JADX WARN: Type inference failed for: r1v16, types: [i.y82, i.w82, i.t82, i.a82] */
    /* JADX WARN: Type inference failed for: r1v2, types: [i.y82, i.w82, i.s82, i.c92, i.r82, i.a92] */
    /* JADX WARN: Type inference failed for: r1v28, types: [i.y82, i.w82, i.s82, i.a82, i.b82, i.a92] */
    /* JADX WARN: Type inference failed for: r1v38, types: [i.x72, i.y82, i.w82, i.x82] */
    /* JADX WARN: Type inference failed for: r1v40, types: [i.y82, i.w82, i.e82, i.s82, i.c92, i.a92] */
    /* JADX WARN: Type inference failed for: r1v42, types: [i.y82, i.w82, i.f82, i.s82, i.t82] */
    /* JADX WARN: Type inference failed for: r1v61, types: [i.y82, i.w82, i.s82, i.c92, i.a92, i.k82] */
    /* JADX WARN: Type inference failed for: r1v68, types: [i.x72, i.y82, i.w82, i.b92] */
    /* JADX WARN: Type inference failed for: r1v84, types: [i.u82] */
    /* JADX WARN: Type inference failed for: r1v97, types: [i.y82, i.w82, i.s82, i.a82] */
    /* JADX WARN: Type inference failed for: r2v10, types: [i.u82] */
    /* JADX WARN: Type inference failed for: r2v13, types: [i.u82] */
    /* JADX WARN: Type inference failed for: r3v131 */
    /* JADX WARN: Type inference failed for: r3v132 */
    /* JADX WARN: Type inference failed for: r3v15, types: [i.y82, i.y72, i.w82, i.s82, i.r72, i.a82] */
    /* JADX WARN: Type inference failed for: r3v27, types: [i.y82, i.y72, i.w82, i.w72, i.s82, i.a82] */
    /* JADX WARN: Type inference failed for: r3v39, types: [i.y82, i.y72, i.w82, i.s82, i.d82, i.a82] */
    /* JADX WARN: Type inference failed for: r3v73, types: [i.y82, i.i82, i.y72, i.w82, i.s82, i.a82] */
    /* JADX WARN: Type inference failed for: r3v80, types: [i.l82] */
    /* JADX WARN: Type inference failed for: r3v93, types: [i.y82] */
    /* JADX WARN: Type inference failed for: r3v94, types: [i.y82, i.y72, i.w82, i.s82, i.a82, i.n82] */
    /* JADX WARN: Type inference failed for: r3v95, types: [i.y82, i.w82] */
    /* JADX WARN: Type inference failed for: r3v96, types: [i.y82, i.u82] */
    /* JADX WARN: Type inference failed for: r3v98, types: [i.y82, i.w82, i.p82] */
    /* JADX WARN: Type inference failed for: r4v25, types: [float[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r7v28, types: [i.gg0, java.lang.Object] */
    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void startElement(String str, String str2, String str3, Attributes attributes) {
        String str4;
        ?? y72Var;
        ?? t82Var;
        Boolean bool;
        Boolean bool2;
        Boolean bool3;
        int i2;
        float m5567;
        float m5550;
        char c;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        char charAt;
        Boolean bool4;
        Boolean bool5;
        String str5;
        ?? w82Var;
        int i3;
        boolean z;
        ?? r1;
        u82 u82Var;
        y82 y82Var;
        if (this.f6543) {
            this.f6537++;
            return;
        }
        if (Parser.NamespaceSvg.equals(str) || "".equals(str)) {
            ga2 m5496 = ga2.m5496(str2);
            int i4 = 77;
            switch (m5496.ordinal()) {
                case 0:
                    ?? a92Var = new a92();
                    a92Var.f16637 = this.f6542;
                    a92Var.f16636 = this.f6541;
                    m5773(a92Var, attributes);
                    m5779(a92Var, attributes);
                    m5775(a92Var, attributes);
                    m5769(a92Var, attributes);
                    for (int i5 = 0; i5 < attributes.getLength(); i5++) {
                        String trim = attributes.getValue(i5).trim();
                        int m10444 = zw1.m10444(attributes, i5);
                        if (m10444 != 25) {
                            if (m10444 != 79) {
                                switch (m10444) {
                                    case 81:
                                        c82 m5765 = m5765(trim);
                                        a92Var.f12791 = m5765;
                                        if (m5765.m3934()) {
                                            str4 = "Invalid <svg> element. width cannot be negative";
                                            jk.m6314(str4);
                                            return;
                                        }
                                        break;
                                    case 82:
                                        a92Var.f12793 = m5765(trim);
                                        break;
                                    case 83:
                                        a92Var.f12790 = m5765(trim);
                                        break;
                                }
                            } else {
                                continue;
                            }
                        } else {
                            c82 m57652 = m5765(trim);
                            a92Var.f12792 = m57652;
                            if (m57652.m3934()) {
                                str4 = "Invalid <svg> element. height cannot be negative";
                                jk.m6314(str4);
                                return;
                            }
                        }
                    }
                    u82 u82Var2 = this.f6541;
                    y82Var = a92Var;
                    u82Var = u82Var2;
                    if (u82Var2 == null) {
                        this.f6542.f11585 = a92Var;
                        r1 = a92Var;
                        this.f6541 = r1;
                        return;
                    }
                    u82Var.mo6206(y82Var);
                    r1 = y82Var;
                    this.f6541 = r1;
                    return;
                case 1:
                case 7:
                    if (this.f6541 != null) {
                        t82Var = new t82();
                        t82Var.f16637 = this.f6542;
                        t82Var.f16636 = this.f6541;
                        m5773(t82Var, attributes);
                        m5779(t82Var, attributes);
                        m5777(t82Var, attributes);
                        m5775(t82Var, attributes);
                        y82Var = t82Var;
                        u82Var = this.f6541;
                        u82Var.mo6206(y82Var);
                        r1 = y82Var;
                        this.f6541 = r1;
                        return;
                    }
                    str4 = "Invalid document. Root element must be <svg>";
                    jk.m6314(str4);
                    return;
                case 2:
                    u82 u82Var3 = this.f6541;
                    if (u82Var3 != null) {
                        y72Var = new y72();
                        y72Var.f16637 = this.f6542;
                        y72Var.f16636 = u82Var3;
                        m5773(y72Var, attributes);
                        m5779(y72Var, attributes);
                        m5777(y72Var, attributes);
                        m5775(y72Var, attributes);
                        for (int i6 = 0; i6 < attributes.getLength(); i6++) {
                            String trim2 = attributes.getValue(i6).trim();
                            int m104442 = zw1.m10444(attributes, i6);
                            if (m104442 == 6) {
                                y72Var.f12782 = m5765(trim2);
                            } else if (m104442 == 7) {
                                y72Var.f12781 = m5765(trim2);
                            } else if (m104442 == 49) {
                                c82 m57653 = m5765(trim2);
                                y72Var.f12780 = m57653;
                                if (m57653.m3934()) {
                                    str4 = "Invalid <circle> element. r cannot be negative";
                                    jk.m6314(str4);
                                    return;
                                }
                            } else {
                                continue;
                            }
                        }
                        this.f6541.mo6206(y72Var);
                        return;
                    }
                    str4 = "Invalid document. Root element must be <svg>";
                    jk.m6314(str4);
                    return;
                case 3:
                    if (this.f6541 != null) {
                        t82Var = new t82();
                        t82Var.f16637 = this.f6542;
                        t82Var.f16636 = this.f6541;
                        m5773(t82Var, attributes);
                        m5779(t82Var, attributes);
                        m5777(t82Var, attributes);
                        m5775(t82Var, attributes);
                        for (int i7 = 0; i7 < attributes.getLength(); i7++) {
                            String trim3 = attributes.getValue(i7).trim();
                            if (zw1.m10444(attributes, i7) == 3) {
                                if ("objectBoundingBox".equals(trim3)) {
                                    bool = Boolean.FALSE;
                                } else {
                                    if (!"userSpaceOnUse".equals(trim3)) {
                                        str4 = "Invalid value for attribute clipPathUnits";
                                        jk.m6314(str4);
                                        return;
                                    }
                                    bool = Boolean.TRUE;
                                }
                                t82Var.f13381 = bool;
                            }
                        }
                        y82Var = t82Var;
                        u82Var = this.f6541;
                        u82Var.mo6206(y82Var);
                        r1 = y82Var;
                        this.f6541 = r1;
                        return;
                    }
                    str4 = "Invalid document. Root element must be <svg>";
                    jk.m6314(str4);
                    return;
                case 4:
                    if (this.f6541 != null) {
                        t82Var = new t82();
                        t82Var.f16637 = this.f6542;
                        t82Var.f16636 = this.f6541;
                        m5773(t82Var, attributes);
                        m5779(t82Var, attributes);
                        m5777(t82Var, attributes);
                        y82Var = t82Var;
                        u82Var = this.f6541;
                        u82Var.mo6206(y82Var);
                        r1 = y82Var;
                        this.f6541 = r1;
                        return;
                    }
                    str4 = "Invalid document. Root element must be <svg>";
                    jk.m6314(str4);
                    return;
                case 5:
                case 26:
                    this.f6535 = true;
                    this.f6536 = m5496;
                    return;
                case 6:
                    u82 u82Var4 = this.f6541;
                    if (u82Var4 != null) {
                        y72Var = new y72();
                        y72Var.f16637 = this.f6542;
                        y72Var.f16636 = u82Var4;
                        m5773(y72Var, attributes);
                        m5779(y72Var, attributes);
                        m5777(y72Var, attributes);
                        m5775(y72Var, attributes);
                        for (int i8 = 0; i8 < attributes.getLength(); i8++) {
                            String trim4 = attributes.getValue(i8).trim();
                            int m104443 = zw1.m10444(attributes, i8);
                            if (m104443 == 6) {
                                y72Var.f15594 = m5765(trim4);
                            } else if (m104443 == 7) {
                                y72Var.f15593 = m5765(trim4);
                            } else if (m104443 == 56) {
                                c82 m57654 = m5765(trim4);
                                y72Var.f15591 = m57654;
                                if (m57654.m3934()) {
                                    str4 = "Invalid <ellipse> element. rx cannot be negative";
                                    jk.m6314(str4);
                                    return;
                                }
                            } else if (m104443 == 57) {
                                c82 m57655 = m5765(trim4);
                                y72Var.f15592 = m57655;
                                if (m57655.m3934()) {
                                    str4 = "Invalid <ellipse> element. ry cannot be negative";
                                    jk.m6314(str4);
                                    return;
                                }
                            } else {
                                continue;
                            }
                        }
                        this.f6541.mo6206(y72Var);
                        return;
                    }
                    str4 = "Invalid document. Root element must be <svg>";
                    jk.m6314(str4);
                    return;
                case 8:
                    if (this.f6541 != null) {
                        t82Var = new a92();
                        t82Var.f16637 = this.f6542;
                        t82Var.f16636 = this.f6541;
                        m5773(t82Var, attributes);
                        m5779(t82Var, attributes);
                        m5777(t82Var, attributes);
                        m5775(t82Var, attributes);
                        for (int i9 = 0; i9 < attributes.getLength(); i9++) {
                            String trim5 = attributes.getValue(i9).trim();
                            int m104444 = zw1.m10444(attributes, i9);
                            if (m104444 == 25) {
                                c82 m57656 = m5765(trim5);
                                t82Var.f3067 = m57656;
                                if (m57656.m3934()) {
                                    str4 = "Invalid <use> element. height cannot be negative";
                                    jk.m6314(str4);
                                    return;
                                }
                            } else if (m104444 != 26) {
                                if (m104444 != 48) {
                                    switch (m104444) {
                                        case 81:
                                            c82 m57657 = m5765(trim5);
                                            t82Var.f3066 = m57657;
                                            if (m57657.m3934()) {
                                                str4 = "Invalid <use> element. width cannot be negative";
                                                jk.m6314(str4);
                                                return;
                                            }
                                            break;
                                        case 82:
                                            t82Var.f3068 = m5765(trim5);
                                            break;
                                        case 83:
                                            t82Var.f3065 = m5765(trim5);
                                            break;
                                    }
                                } else {
                                    m5782(t82Var, trim5);
                                }
                            } else if ("http://www.w3.org/1999/xlink".equals(attributes.getURI(i9))) {
                                t82Var.f3069 = trim5;
                            }
                        }
                        y82Var = t82Var;
                        u82Var = this.f6541;
                        u82Var.mo6206(y82Var);
                        r1 = y82Var;
                        this.f6541 = r1;
                        return;
                    }
                    str4 = "Invalid document. Root element must be <svg>";
                    jk.m6314(str4);
                    return;
                case 9:
                    u82 u82Var5 = this.f6541;
                    if (u82Var5 != null) {
                        y72Var = new y72();
                        y72Var.f16637 = this.f6542;
                        y72Var.f16636 = u82Var5;
                        m5773(y72Var, attributes);
                        m5779(y72Var, attributes);
                        m5777(y72Var, attributes);
                        m5775(y72Var, attributes);
                        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
                            String trim6 = attributes.getValue(i10).trim();
                            switch (zw1.m10444(attributes, i10)) {
                                case 84:
                                    y72Var.f4280 = m5765(trim6);
                                    break;
                                case 85:
                                    y72Var.f4279 = m5765(trim6);
                                    break;
                                case 86:
                                    y72Var.f4277 = m5765(trim6);
                                    break;
                                case 87:
                                    y72Var.f4278 = m5765(trim6);
                                    break;
                            }
                        }
                        this.f6541.mo6206(y72Var);
                        return;
                    }
                    str4 = "Invalid document. Root element must be <svg>";
                    jk.m6314(str4);
                    return;
                case 10:
                    if (this.f6541 != null) {
                        t82Var = new x72();
                        t82Var.f16637 = this.f6542;
                        t82Var.f16636 = this.f6541;
                        m5773(t82Var, attributes);
                        m5779(t82Var, attributes);
                        m5774(t82Var, attributes);
                        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
                            String trim7 = attributes.getValue(i11).trim();
                            switch (zw1.m10444(attributes, i11)) {
                                case 84:
                                    t82Var.f16140 = m5765(trim7);
                                    break;
                                case 85:
                                    t82Var.f16141 = m5765(trim7);
                                    break;
                                case 86:
                                    t82Var.f16143 = m5765(trim7);
                                    break;
                                case 87:
                                    t82Var.f16142 = m5765(trim7);
                                    break;
                            }
                        }
                        y82Var = t82Var;
                        u82Var = this.f6541;
                        u82Var.mo6206(y82Var);
                        r1 = y82Var;
                        this.f6541 = r1;
                        return;
                    }
                    str4 = "Invalid document. Root element must be <svg>";
                    jk.m6314(str4);
                    return;
                case 11:
                    if (this.f6541 != null) {
                        t82Var = new a92();
                        t82Var.f16637 = this.f6542;
                        t82Var.f16636 = this.f6541;
                        m5773(t82Var, attributes);
                        m5779(t82Var, attributes);
                        m5775(t82Var, attributes);
                        m5769(t82Var, attributes);
                        for (int i12 = 0; i12 < attributes.getLength(); i12++) {
                            String trim8 = attributes.getValue(i12).trim();
                            int m104445 = zw1.m10444(attributes, i12);
                            if (m104445 == 41) {
                                t82Var.f4926 = "auto".equals(trim8) ? Float.valueOf(Float.NaN) : Float.valueOf(m5772(trim8));
                            } else if (m104445 == 50) {
                                t82Var.f4921 = m5765(trim8);
                            } else if (m104445 != 51) {
                                switch (m104445) {
                                    case 32:
                                        c82 m57658 = m5765(trim8);
                                        t82Var.f4925 = m57658;
                                        if (m57658.m3934()) {
                                            str4 = "Invalid <marker> element. markerHeight cannot be negative";
                                            jk.m6314(str4);
                                            return;
                                        }
                                        break;
                                    case 33:
                                        if (!"strokeWidth".equals(trim8)) {
                                            if ("userSpaceOnUse".equals(trim8)) {
                                                t82Var.f4924 = true;
                                                break;
                                            } else {
                                                str4 = "Invalid value for attribute markerUnits";
                                                jk.m6314(str4);
                                                return;
                                            }
                                        } else {
                                            t82Var.f4924 = false;
                                            break;
                                        }
                                    case 34:
                                        c82 m57659 = m5765(trim8);
                                        t82Var.f4923 = m57659;
                                        if (m57659.m3934()) {
                                            str4 = "Invalid <marker> element. markerWidth cannot be negative";
                                            jk.m6314(str4);
                                            return;
                                        }
                                        break;
                                }
                            } else {
                                t82Var.f4922 = m5765(trim8);
                            }
                        }
                        y82Var = t82Var;
                        u82Var = this.f6541;
                        u82Var.mo6206(y82Var);
                        r1 = y82Var;
                        this.f6541 = r1;
                        return;
                    }
                    str4 = "Invalid document. Root element must be <svg>";
                    jk.m6314(str4);
                    return;
                case 12:
                    if (this.f6541 != null) {
                        t82Var = new t82();
                        t82Var.f16637 = this.f6542;
                        t82Var.f16636 = this.f6541;
                        m5773(t82Var, attributes);
                        m5779(t82Var, attributes);
                        m5775(t82Var, attributes);
                        for (int i13 = 0; i13 < attributes.getLength(); i13++) {
                            String trim9 = attributes.getValue(i13).trim();
                            int m104446 = zw1.m10444(attributes, i13);
                            if (m104446 == 25) {
                                c82 m576510 = m5765(trim9);
                                t82Var.f5434 = m576510;
                                if (m576510.m3934()) {
                                    str4 = "Invalid <mask> element. height cannot be negative";
                                    jk.m6314(str4);
                                    return;
                                }
                            } else if (m104446 == 36) {
                                if ("objectBoundingBox".equals(trim9)) {
                                    bool2 = Boolean.FALSE;
                                } else {
                                    if (!"userSpaceOnUse".equals(trim9)) {
                                        str4 = "Invalid value for attribute maskContentUnits";
                                        jk.m6314(str4);
                                        return;
                                    }
                                    bool2 = Boolean.TRUE;
                                }
                                t82Var.f5437 = bool2;
                            } else if (m104446 != 37) {
                                switch (m104446) {
                                    case 81:
                                        c82 m576511 = m5765(trim9);
                                        t82Var.f5433 = m576511;
                                        if (m576511.m3934()) {
                                            str4 = "Invalid <mask> element. width cannot be negative";
                                            jk.m6314(str4);
                                            return;
                                        }
                                    case 82:
                                        t82Var.f5436 = m5765(trim9);
                                    case 83:
                                        t82Var.f5432 = m5765(trim9);
                                    default:
                                        continue;
                                }
                            } else {
                                if ("objectBoundingBox".equals(trim9)) {
                                    bool3 = Boolean.FALSE;
                                } else {
                                    if (!"userSpaceOnUse".equals(trim9)) {
                                        str4 = "Invalid value for attribute maskUnits";
                                        jk.m6314(str4);
                                        return;
                                    }
                                    bool3 = Boolean.TRUE;
                                }
                                t82Var.f5435 = bool3;
                            }
                        }
                        y82Var = t82Var;
                        u82Var = this.f6541;
                        u82Var.mo6206(y82Var);
                        r1 = y82Var;
                        this.f6541 = r1;
                        return;
                    }
                    str4 = "Invalid document. Root element must be <svg>";
                    jk.m6314(str4);
                    return;
                case 13:
                    u82 u82Var6 = this.f6541;
                    if (u82Var6 != null) {
                        y72Var = new y72();
                        y72Var.f16637 = this.f6542;
                        y72Var.f16636 = u82Var6;
                        m5773(y72Var, attributes);
                        m5779(y72Var, attributes);
                        m5777(y72Var, attributes);
                        m5775(y72Var, attributes);
                        int i14 = 0;
                        while (i14 < attributes.getLength()) {
                            String trim10 = attributes.getValue(i14).trim();
                            int m104447 = zw1.m10444(attributes, i14);
                            if (m104447 == 13) {
                                gg0 gg0Var = new gg0(trim10);
                                ?? obj = new Object();
                                obj.f6173 = 0;
                                obj.f6175 = 0;
                                obj.f6174 = new byte[8];
                                obj.f6172 = new float[16];
                                if (!gg0Var.m5545()) {
                                    int intValue = gg0Var.m5571().intValue();
                                    int i15 = R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu;
                                    if (intValue == i4 || intValue == 109) {
                                        float f8 = 0.0f;
                                        float f9 = 0.0f;
                                        float f10 = 0.0f;
                                        float f11 = 0.0f;
                                        float f12 = 0.0f;
                                        float f13 = 0.0f;
                                        while (true) {
                                            gg0Var.m5568();
                                            switch (intValue) {
                                                case 65:
                                                case 97:
                                                    float f14 = f8;
                                                    float m5566 = gg0Var.m5566();
                                                    float f15 = f9;
                                                    float m55502 = gg0Var.m5550(m5566);
                                                    float m55503 = gg0Var.m5550(m55502);
                                                    Boolean m5549 = gg0Var.m5549(Float.valueOf(m55503));
                                                    Boolean m55492 = gg0Var.m5549(m5549);
                                                    if (m55492 == null) {
                                                        m5567 = Float.NaN;
                                                        m5550 = Float.NaN;
                                                    } else {
                                                        m5567 = gg0Var.m5567();
                                                        m5550 = gg0Var.m5550(m5567);
                                                    }
                                                    if (!Float.isNaN(m5550) && m5566 >= 0.0f && m55502 >= 0.0f) {
                                                        i2 = i14;
                                                        c = 'a';
                                                        if (intValue == 97) {
                                                            m5567 += f14;
                                                            m5550 += f15;
                                                        }
                                                        boolean booleanValue = m5549.booleanValue();
                                                        boolean booleanValue2 = m55492.booleanValue();
                                                        float f16 = m5567;
                                                        float f17 = m5550;
                                                        obj.mo5555(m5566, m55502, m55503, booleanValue, booleanValue2, f16, f17);
                                                        f8 = f16;
                                                        f10 = f8;
                                                        f11 = f17;
                                                        f9 = f11;
                                                        gg0Var.O();
                                                        if (!gg0Var.m5545()) {
                                                            break;
                                                        } else {
                                                            int i16 = gg0Var.f6173;
                                                            if (i16 != gg0Var.f6175 && (((charAt = ((String) gg0Var.f6172).charAt(i16)) >= c && charAt <= 'z') || (charAt >= 'A' && charAt <= 'Z'))) {
                                                                intValue = gg0Var.m5571().intValue();
                                                            }
                                                            i14 = i2;
                                                            i15 = R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu;
                                                        }
                                                    }
                                                    break;
                                                case 67:
                                                case 99:
                                                    float m55662 = gg0Var.m5566();
                                                    float m55504 = gg0Var.m5550(m55662);
                                                    float m55505 = gg0Var.m5550(m55504);
                                                    float m55506 = gg0Var.m5550(m55505);
                                                    float m55507 = gg0Var.m5550(m55506);
                                                    float m55508 = gg0Var.m5550(m55507);
                                                    if (Float.isNaN(m55508)) {
                                                        break;
                                                    } else {
                                                        if (intValue == 99) {
                                                            m55507 += f8;
                                                            m55508 += f9;
                                                            m55662 += f8;
                                                            m55504 += f9;
                                                            m55505 += f8;
                                                            m55506 += f9;
                                                        }
                                                        f = m55662;
                                                        f2 = m55504;
                                                        f3 = m55505;
                                                        f11 = m55506;
                                                        f4 = m55507;
                                                        f5 = m55508;
                                                        obj.mo5562(f, f2, f3, f11, f4, f5);
                                                        float f18 = f4;
                                                        f6 = f3;
                                                        f7 = f18;
                                                        f9 = f5;
                                                        i2 = i14;
                                                        f8 = f7;
                                                        f10 = f6;
                                                        c = 'a';
                                                        gg0Var.O();
                                                        if (!gg0Var.m5545()) {
                                                        }
                                                    }
                                                    break;
                                                case 72:
                                                case 104:
                                                    float m55663 = gg0Var.m5566();
                                                    if (Float.isNaN(m55663)) {
                                                        break;
                                                    } else {
                                                        if (intValue == 104) {
                                                            m55663 += f8;
                                                        }
                                                        f6 = m55663;
                                                        obj.mo5553(f6, f9);
                                                        f7 = f6;
                                                        i2 = i14;
                                                        f8 = f7;
                                                        f10 = f6;
                                                        c = 'a';
                                                        gg0Var.O();
                                                        if (!gg0Var.m5545()) {
                                                        }
                                                    }
                                                    break;
                                                case 76:
                                                case R.styleable.AppCompatTheme_textAppearanceSearchResultTitle /* 108 */:
                                                    float m55664 = gg0Var.m5566();
                                                    float m55509 = gg0Var.m5550(m55664);
                                                    if (Float.isNaN(m55509)) {
                                                        break;
                                                    } else {
                                                        if (intValue == 108) {
                                                            m55664 += f8;
                                                            m55509 += f9;
                                                        }
                                                        f8 = m55664;
                                                        f11 = m55509;
                                                        obj.mo5553(f8, f11);
                                                        f10 = f8;
                                                        i2 = i14;
                                                        c = 'a';
                                                        f9 = f11;
                                                        gg0Var.O();
                                                        if (!gg0Var.m5545()) {
                                                        }
                                                    }
                                                    break;
                                                case 77:
                                                case R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu /* 109 */:
                                                    float m55665 = gg0Var.m5566();
                                                    float m555010 = gg0Var.m5550(m55665);
                                                    if (Float.isNaN(m555010)) {
                                                        break;
                                                    } else {
                                                        if (intValue == i15 && obj.f6173 != 0) {
                                                            m55665 += f8;
                                                            m555010 += f9;
                                                        }
                                                        f9 = m555010;
                                                        obj.mo5560(m55665, f9);
                                                        intValue = intValue == i15 ? 108 : 76;
                                                        f7 = m55665;
                                                        f6 = f7;
                                                        f12 = f6;
                                                        f11 = f9;
                                                        f13 = f11;
                                                        i2 = i14;
                                                        f8 = f7;
                                                        f10 = f6;
                                                        c = 'a';
                                                        gg0Var.O();
                                                        if (!gg0Var.m5545()) {
                                                        }
                                                    }
                                                    break;
                                                case 81:
                                                case R.styleable.AppCompatTheme_toolbarStyle /* 113 */:
                                                    float m55666 = gg0Var.m5566();
                                                    float m555011 = gg0Var.m5550(m55666);
                                                    float m555012 = gg0Var.m5550(m555011);
                                                    float m555013 = gg0Var.m5550(m555012);
                                                    if (Float.isNaN(m555013)) {
                                                        break;
                                                    } else {
                                                        if (intValue == 113) {
                                                            m555012 += f8;
                                                            m555013 += f9;
                                                            m55666 += f8;
                                                            m555011 += f9;
                                                        }
                                                        float f19 = m555012;
                                                        f11 = m555011;
                                                        f7 = f19;
                                                        f9 = m555013;
                                                        f6 = m55666;
                                                        obj.mo5561(f6, f11, f7, f9);
                                                        i2 = i14;
                                                        f8 = f7;
                                                        f10 = f6;
                                                        c = 'a';
                                                        gg0Var.O();
                                                        if (!gg0Var.m5545()) {
                                                        }
                                                    }
                                                    break;
                                                case 83:
                                                case R.styleable.AppCompatTheme_tooltipFrameBackground /* 115 */:
                                                    float f20 = (f8 * 2.0f) - f10;
                                                    float f21 = (2.0f * f9) - f11;
                                                    f3 = gg0Var.m5566();
                                                    f11 = gg0Var.m5550(f3);
                                                    f4 = gg0Var.m5550(f11);
                                                    float m555014 = gg0Var.m5550(f4);
                                                    if (Float.isNaN(m555014)) {
                                                        break;
                                                    } else {
                                                        if (intValue == 115) {
                                                            f4 += f8;
                                                            m555014 += f9;
                                                            f3 += f8;
                                                            f11 += f9;
                                                        }
                                                        f = f20;
                                                        f2 = f21;
                                                        f5 = m555014;
                                                        obj.mo5562(f, f2, f3, f11, f4, f5);
                                                        float f182 = f4;
                                                        f6 = f3;
                                                        f7 = f182;
                                                        f9 = f5;
                                                        i2 = i14;
                                                        f8 = f7;
                                                        f10 = f6;
                                                        c = 'a';
                                                        gg0Var.O();
                                                        if (!gg0Var.m5545()) {
                                                        }
                                                    }
                                                    break;
                                                case 84:
                                                case R.styleable.AppCompatTheme_viewInflaterClass /* 116 */:
                                                    f6 = (f8 * 2.0f) - f10;
                                                    f11 = (2.0f * f9) - f11;
                                                    f7 = gg0Var.m5566();
                                                    float m555015 = gg0Var.m5550(f7);
                                                    if (Float.isNaN(m555015)) {
                                                        break;
                                                    } else {
                                                        if (intValue == 116) {
                                                            f7 += f8;
                                                            m555015 += f9;
                                                        }
                                                        f9 = m555015;
                                                        obj.mo5561(f6, f11, f7, f9);
                                                        i2 = i14;
                                                        f8 = f7;
                                                        f10 = f6;
                                                        c = 'a';
                                                        gg0Var.O();
                                                        if (!gg0Var.m5545()) {
                                                        }
                                                    }
                                                    break;
                                                case 86:
                                                case R.styleable.AppCompatTheme_windowActionBarOverlay /* 118 */:
                                                    f11 = gg0Var.m5566();
                                                    if (Float.isNaN(f11)) {
                                                        break;
                                                    } else {
                                                        if (intValue == 118) {
                                                            f11 += f9;
                                                        }
                                                        obj.mo5553(f8, f11);
                                                        i2 = i14;
                                                        c = 'a';
                                                        f9 = f11;
                                                        gg0Var.O();
                                                        if (!gg0Var.m5545()) {
                                                        }
                                                    }
                                                    break;
                                                case 90:
                                                case R.styleable.AppCompatTheme_windowFixedWidthMajor /* 122 */:
                                                    obj.close();
                                                    f8 = f12;
                                                    f10 = f8;
                                                    f11 = f13;
                                                    i2 = i14;
                                                    c = 'a';
                                                    f9 = f11;
                                                    gg0Var.O();
                                                    if (!gg0Var.m5545()) {
                                                    }
                                                    break;
                                            }
                                        }
                                    }
                                }
                                i2 = i14;
                                y72Var.f7080 = obj;
                            } else {
                                if (m104447 == 43 && m5772(trim10) < 0.0f) {
                                    str4 = "Invalid <path> element. pathLength cannot be negative";
                                    jk.m6314(str4);
                                    return;
                                }
                                i2 = i14;
                            }
                            i14 = i2 + 1;
                            i4 = 77;
                        }
                        this.f6541.mo6206(y72Var);
                        return;
                    }
                    str4 = "Invalid document. Root element must be <svg>";
                    jk.m6314(str4);
                    return;
                case 14:
                    if (this.f6541 != null) {
                        t82Var = new a92();
                        t82Var.f16637 = this.f6542;
                        t82Var.f16636 = this.f6541;
                        m5773(t82Var, attributes);
                        m5779(t82Var, attributes);
                        m5775(t82Var, attributes);
                        m5769(t82Var, attributes);
                        for (int i17 = 0; i17 < attributes.getLength(); i17++) {
                            String trim11 = attributes.getValue(i17).trim();
                            int m104448 = zw1.m10444(attributes, i17);
                            if (m104448 != 25) {
                                if (m104448 != 26) {
                                    switch (m104448) {
                                        case 44:
                                            if ("objectBoundingBox".equals(trim11)) {
                                                bool4 = Boolean.FALSE;
                                            } else {
                                                if (!"userSpaceOnUse".equals(trim11)) {
                                                    str4 = "Invalid value for attribute patternContentUnits";
                                                    jk.m6314(str4);
                                                    return;
                                                }
                                                bool4 = Boolean.TRUE;
                                            }
                                            t82Var.f8266 = bool4;
                                            break;
                                        case 45:
                                            t82Var.f8267 = m5783(trim11);
                                            break;
                                        case 46:
                                            if ("objectBoundingBox".equals(trim11)) {
                                                bool5 = Boolean.FALSE;
                                            } else {
                                                if (!"userSpaceOnUse".equals(trim11)) {
                                                    str4 = "Invalid value for attribute patternUnits";
                                                    jk.m6314(str4);
                                                    return;
                                                }
                                                bool5 = Boolean.TRUE;
                                            }
                                            t82Var.f8269 = bool5;
                                            break;
                                        default:
                                            switch (m104448) {
                                                case 81:
                                                    c82 m576512 = m5765(trim11);
                                                    t82Var.f8273 = m576512;
                                                    if (m576512.m3934()) {
                                                        str4 = "Invalid <pattern> element. width cannot be negative";
                                                        jk.m6314(str4);
                                                        return;
                                                    }
                                                    break;
                                                case 82:
                                                    t82Var.f8268 = m5765(trim11);
                                                    break;
                                                case 83:
                                                    t82Var.f8272 = m5765(trim11);
                                                    break;
                                            }
                                    }
                                } else if ("http://www.w3.org/1999/xlink".equals(attributes.getURI(i17))) {
                                    t82Var.f8270 = trim11;
                                }
                            } else {
                                c82 m576513 = m5765(trim11);
                                t82Var.f8271 = m576513;
                                if (m576513.m3934()) {
                                    str4 = "Invalid <pattern> element. height cannot be negative";
                                    jk.m6314(str4);
                                    return;
                                }
                            }
                        }
                        y82Var = t82Var;
                        u82Var = this.f6541;
                        u82Var.mo6206(y82Var);
                        r1 = y82Var;
                        this.f6541 = r1;
                        return;
                    }
                    str4 = "Invalid document. Root element must be <svg>";
                    jk.m6314(str4);
                    return;
                case 15:
                    u82 u82Var7 = this.f6541;
                    if (u82Var7 != null) {
                        y72 y72Var2 = new y72();
                        y72Var2.f16637 = this.f6542;
                        y72Var2.f16636 = u82Var7;
                        m5773(y72Var2, attributes);
                        m5779(y72Var2, attributes);
                        m5777(y72Var2, attributes);
                        m5775(y72Var2, attributes);
                        str5 = "polygon";
                        y72Var = y72Var2;
                        m5778(y72Var, attributes, str5);
                        this.f6541.mo6206(y72Var);
                        return;
                    }
                    str4 = "Invalid document. Root element must be <svg>";
                    jk.m6314(str4);
                    return;
                case 16:
                    u82 u82Var8 = this.f6541;
                    if (u82Var8 != null) {
                        y72 y72Var3 = new y72();
                        y72Var3.f16637 = this.f6542;
                        y72Var3.f16636 = u82Var8;
                        m5773(y72Var3, attributes);
                        m5779(y72Var3, attributes);
                        m5777(y72Var3, attributes);
                        m5775(y72Var3, attributes);
                        str5 = "polyline";
                        y72Var = y72Var3;
                        m5778(y72Var, attributes, str5);
                        this.f6541.mo6206(y72Var);
                        return;
                    }
                    str4 = "Invalid document. Root element must be <svg>";
                    jk.m6314(str4);
                    return;
                case 17:
                    if (this.f6541 != null) {
                        t82Var = new x72();
                        t82Var.f16637 = this.f6542;
                        t82Var.f16636 = this.f6541;
                        m5773(t82Var, attributes);
                        m5779(t82Var, attributes);
                        m5774(t82Var, attributes);
                        for (int i18 = 0; i18 < attributes.getLength(); i18++) {
                            String trim12 = attributes.getValue(i18).trim();
                            int m104449 = zw1.m10444(attributes, i18);
                            if (m104449 == 6) {
                                t82Var.f3088 = m5765(trim12);
                            } else if (m104449 == 7) {
                                t82Var.f3089 = m5765(trim12);
                            } else if (m104449 == 11) {
                                t82Var.f3090 = m5765(trim12);
                            } else if (m104449 == 12) {
                                t82Var.f3087 = m5765(trim12);
                            } else if (m104449 == 49) {
                                c82 m576514 = m5765(trim12);
                                t82Var.f3091 = m576514;
                                if (m576514.m3934()) {
                                    str4 = "Invalid <radialGradient> element. r cannot be negative";
                                    jk.m6314(str4);
                                    return;
                                }
                            } else {
                                continue;
                            }
                        }
                        y82Var = t82Var;
                        u82Var = this.f6541;
                        u82Var.mo6206(y82Var);
                        r1 = y82Var;
                        this.f6541 = r1;
                        return;
                    }
                    str4 = "Invalid document. Root element must be <svg>";
                    jk.m6314(str4);
                    return;
                case 18:
                    u82 u82Var9 = this.f6541;
                    if (u82Var9 != null) {
                        y72Var = new y72();
                        y72Var.f16637 = this.f6542;
                        y72Var.f16636 = u82Var9;
                        m5773(y72Var, attributes);
                        m5779(y72Var, attributes);
                        m5777(y72Var, attributes);
                        m5775(y72Var, attributes);
                        for (int i19 = 0; i19 < attributes.getLength(); i19++) {
                            String trim13 = attributes.getValue(i19).trim();
                            int m1044410 = zw1.m10444(attributes, i19);
                            if (m1044410 == 25) {
                                c82 m576515 = m5765(trim13);
                                y72Var.f10108 = m576515;
                                if (m576515.m3934()) {
                                    str4 = "Invalid <rect> element. height cannot be negative";
                                    jk.m6314(str4);
                                    return;
                                }
                            } else if (m1044410 == 56) {
                                c82 m576516 = m5765(trim13);
                                y72Var.f10109 = m576516;
                                if (m576516.m3934()) {
                                    str4 = "Invalid <rect> element. rx cannot be negative";
                                    jk.m6314(str4);
                                    return;
                                }
                            } else if (m1044410 != 57) {
                                switch (m1044410) {
                                    case 81:
                                        c82 m576517 = m5765(trim13);
                                        y72Var.f10107 = m576517;
                                        if (m576517.m3934()) {
                                            str4 = "Invalid <rect> element. width cannot be negative";
                                            jk.m6314(str4);
                                            return;
                                        }
                                    case 82:
                                        y72Var.f10111 = m5765(trim13);
                                    case 83:
                                        y72Var.f10110 = m5765(trim13);
                                    default:
                                        continue;
                                }
                            } else {
                                c82 m576518 = m5765(trim13);
                                y72Var.f10112 = m576518;
                                if (m576518.m3934()) {
                                    str4 = "Invalid <rect> element. ry cannot be negative";
                                    jk.m6314(str4);
                                    return;
                                }
                            }
                        }
                        this.f6541.mo6206(y72Var);
                        return;
                    }
                    str4 = "Invalid document. Root element must be <svg>";
                    jk.m6314(str4);
                    return;
                case 19:
                    u82 u82Var10 = this.f6541;
                    if (u82Var10 != null) {
                        w82Var = new w82();
                        w82Var.f16637 = this.f6542;
                        w82Var.f16636 = u82Var10;
                        m5773(w82Var, attributes);
                        m5779(w82Var, attributes);
                        this.f6541.mo6206(w82Var);
                        this.f6541 = w82Var;
                        return;
                    }
                    str4 = "Invalid document. Root element must be <svg>";
                    jk.m6314(str4);
                    return;
                case 20:
                    u82 u82Var11 = this.f6541;
                    if (u82Var11 != null) {
                        if (u82Var11 instanceof x72) {
                            w82Var = new w82();
                            w82Var.f16637 = this.f6542;
                            w82Var.f16636 = u82Var11;
                            m5773(w82Var, attributes);
                            m5779(w82Var, attributes);
                            for (int i20 = 0; i20 < attributes.getLength(); i20++) {
                                String trim14 = attributes.getValue(i20).trim();
                                if (zw1.m10444(attributes, i20) == 39) {
                                    if (trim14.length() != 0) {
                                        int length = trim14.length();
                                        if (trim14.charAt(trim14.length() - 1) == '%') {
                                            i3 = length - 1;
                                            z = true;
                                        } else {
                                            i3 = length;
                                            z = false;
                                        }
                                        try {
                                            float m5768 = m5768(i3, trim14);
                                            float f22 = 100.0f;
                                            if (z) {
                                                m5768 /= 100.0f;
                                            }
                                            if (m5768 < 0.0f) {
                                                f22 = 0.0f;
                                            } else if (m5768 <= 100.0f) {
                                                f22 = m5768;
                                            }
                                            w82Var.f11567 = Float.valueOf(f22);
                                        } catch (NumberFormatException e) {
                                            throw new SAXException("Invalid offset value in <stop>: ".concat(trim14), e);
                                        }
                                    } else {
                                        str4 = "Invalid offset value in <stop> (empty string)";
                                    }
                                }
                            }
                            this.f6541.mo6206(w82Var);
                            this.f6541 = w82Var;
                            return;
                        }
                        str4 = "Invalid document. <stop> elements are only valid inside <linearGradiant> or <radialGradient> elements.";
                        jk.m6314(str4);
                        return;
                    }
                    str4 = "Invalid document. Root element must be <svg>";
                    jk.m6314(str4);
                    return;
                case 21:
                    if (this.f6541 != null) {
                        String str6 = "all";
                        boolean z2 = true;
                        for (int i21 = 0; i21 < attributes.getLength(); i21++) {
                            String trim15 = attributes.getValue(i21).trim();
                            int m1044411 = zw1.m10444(attributes, i21);
                            if (m1044411 == 38) {
                                str6 = trim15;
                            } else if (m1044411 == 77) {
                                z2 = trim15.equals("text/css");
                            }
                        }
                        if (z2) {
                            bm bmVar = new bm(str6);
                            bmVar.m5568();
                            ArrayList m5859 = hm.m5859(bmVar);
                            if (!bmVar.m5545()) {
                                str4 = "Invalid @media type list";
                                jk.m6314(str4);
                                return;
                            }
                            Iterator it = m5859.iterator();
                            while (it.hasNext()) {
                                cm cmVar = (cm) it.next();
                                if (cmVar == cm.f3782 || cmVar == cm.f3783) {
                                    this.f6540 = true;
                                    return;
                                }
                            }
                        }
                        this.f6543 = true;
                        this.f6537 = 1;
                        return;
                    }
                    str4 = "Invalid document. Root element must be <svg>";
                    jk.m6314(str4);
                    return;
                case 22:
                    if (this.f6541 != null) {
                        t82Var = new t82();
                        t82Var.f16637 = this.f6542;
                        t82Var.f16636 = this.f6541;
                        m5773(t82Var, attributes);
                        m5779(t82Var, attributes);
                        m5777(t82Var, attributes);
                        m5775(t82Var, attributes);
                        y82Var = t82Var;
                        u82Var = this.f6541;
                        u82Var.mo6206(y82Var);
                        r1 = y82Var;
                        this.f6541 = r1;
                        return;
                    }
                    str4 = "Invalid document. Root element must be <svg>";
                    jk.m6314(str4);
                    return;
                case 23:
                    if (this.f6541 != null) {
                        a92 a92Var2 = new a92();
                        a92Var2.f16637 = this.f6542;
                        a92Var2.f16636 = this.f6541;
                        m5773(a92Var2, attributes);
                        m5779(a92Var2, attributes);
                        t82Var = a92Var2;
                        m5775(t82Var, attributes);
                        m5769(t82Var, attributes);
                        y82Var = t82Var;
                        u82Var = this.f6541;
                        u82Var.mo6206(y82Var);
                        r1 = y82Var;
                        this.f6541 = r1;
                        return;
                    }
                    str4 = "Invalid document. Root element must be <svg>";
                    jk.m6314(str4);
                    return;
                case 24:
                    if (this.f6541 != null) {
                        t82Var = new t82();
                        t82Var.f16637 = this.f6542;
                        t82Var.f16636 = this.f6541;
                        m5773(t82Var, attributes);
                        m5779(t82Var, attributes);
                        m5777(t82Var, attributes);
                        m5775(t82Var, attributes);
                        m5776(t82Var, attributes);
                        y82Var = t82Var;
                        u82Var = this.f6541;
                        u82Var.mo6206(y82Var);
                        r1 = y82Var;
                        this.f6541 = r1;
                        return;
                    }
                    str4 = "Invalid document. Root element must be <svg>";
                    jk.m6314(str4);
                    return;
                case 25:
                    if (this.f6541 != null) {
                        ?? t82Var2 = new t82();
                        t82Var2.f16637 = this.f6542;
                        t82Var2.f16636 = this.f6541;
                        m5773(t82Var2, attributes);
                        m5779(t82Var2, attributes);
                        m5775(t82Var2, attributes);
                        for (int i22 = 0; i22 < attributes.getLength(); i22++) {
                            String trim16 = attributes.getValue(i22).trim();
                            int m1044412 = zw1.m10444(attributes, i22);
                            if (m1044412 != 26) {
                                if (m1044412 == 61) {
                                    t82Var2.f8292 = m5765(trim16);
                                }
                            } else if ("http://www.w3.org/1999/xlink".equals(attributes.getURI(i22))) {
                                t82Var2.f8290 = trim16;
                            }
                        }
                        this.f6541.mo6206(t82Var2);
                        this.f6541 = t82Var2;
                        u82 u82Var12 = t82Var2.f16636;
                        t82Var2.f8291 = u82Var12 instanceof h92 ? (h92) u82Var12 : ((i92) u82Var12).mo5327();
                        return;
                    }
                    str4 = "Invalid document. Root element must be <svg>";
                    jk.m6314(str4);
                    return;
                case 27:
                    u82 u82Var13 = this.f6541;
                    if (u82Var13 != null) {
                        if (!(u82Var13 instanceof j92)) {
                            str4 = "Invalid document. <tref> elements are only valid inside <text> or <tspan> elements.";
                            jk.m6314(str4);
                            return;
                        }
                        ?? t82Var3 = new t82();
                        t82Var3.f16637 = this.f6542;
                        t82Var3.f16636 = this.f6541;
                        m5773(t82Var3, attributes);
                        m5779(t82Var3, attributes);
                        m5775(t82Var3, attributes);
                        for (int i23 = 0; i23 < attributes.getLength(); i23++) {
                            String trim17 = attributes.getValue(i23).trim();
                            if (zw1.m10444(attributes, i23) == 26 && "http://www.w3.org/1999/xlink".equals(attributes.getURI(i23))) {
                                t82Var3.f5449 = trim17;
                            }
                        }
                        this.f6541.mo6206(t82Var3);
                        u82 u82Var14 = t82Var3.f16636;
                        t82Var3.f5450 = u82Var14 instanceof h92 ? (h92) u82Var14 : ((i92) u82Var14).mo5327();
                        return;
                    }
                    str4 = "Invalid document. Root element must be <svg>";
                    jk.m6314(str4);
                    return;
                case 28:
                    u82 u82Var15 = this.f6541;
                    if (u82Var15 != null) {
                        if (!(u82Var15 instanceof j92)) {
                            str4 = "Invalid document. <tspan> elements are only valid inside <text> or other <tspan> elements.";
                            jk.m6314(str4);
                            return;
                        }
                        ?? t82Var4 = new t82();
                        t82Var4.f16637 = this.f6542;
                        t82Var4.f16636 = this.f6541;
                        m5773(t82Var4, attributes);
                        m5779(t82Var4, attributes);
                        m5775(t82Var4, attributes);
                        m5776(t82Var4, attributes);
                        this.f6541.mo6206(t82Var4);
                        this.f6541 = t82Var4;
                        u82 u82Var16 = t82Var4.f16636;
                        t82Var4.f6016 = u82Var16 instanceof h92 ? (h92) u82Var16 : ((i92) u82Var16).mo5327();
                        return;
                    }
                    str4 = "Invalid document. Root element must be <svg>";
                    jk.m6314(str4);
                    return;
                case 29:
                    if (this.f6541 != null) {
                        t82Var = new t82();
                        t82Var.f16637 = this.f6542;
                        t82Var.f16636 = this.f6541;
                        m5773(t82Var, attributes);
                        m5779(t82Var, attributes);
                        m5777(t82Var, attributes);
                        m5775(t82Var, attributes);
                        for (int i24 = 0; i24 < attributes.getLength(); i24++) {
                            String trim18 = attributes.getValue(i24).trim();
                            int m1044413 = zw1.m10444(attributes, i24);
                            if (m1044413 == 25) {
                                c82 m576519 = m5765(trim18);
                                t82Var.f10123 = m576519;
                                if (m576519.m3934()) {
                                    str4 = "Invalid <use> element. height cannot be negative";
                                    jk.m6314(str4);
                                    return;
                                }
                            } else if (m1044413 != 26) {
                                switch (m1044413) {
                                    case 81:
                                        c82 m576520 = m5765(trim18);
                                        t82Var.f10122 = m576520;
                                        if (m576520.m3934()) {
                                            str4 = "Invalid <use> element. width cannot be negative";
                                            jk.m6314(str4);
                                            return;
                                        }
                                        break;
                                    case 82:
                                        t82Var.f10124 = m5765(trim18);
                                        break;
                                    case 83:
                                        t82Var.f10121 = m5765(trim18);
                                        break;
                                }
                            } else if ("http://www.w3.org/1999/xlink".equals(attributes.getURI(i24))) {
                                t82Var.f10125 = trim18;
                            }
                        }
                        y82Var = t82Var;
                        u82Var = this.f6541;
                        u82Var.mo6206(y82Var);
                        r1 = y82Var;
                        this.f6541 = r1;
                        return;
                    }
                    str4 = "Invalid document. Root element must be <svg>";
                    jk.m6314(str4);
                    return;
                case 30:
                    if (this.f6541 != null) {
                        a92 a92Var3 = new a92();
                        a92Var3.f16637 = this.f6542;
                        a92Var3.f16636 = this.f6541;
                        m5773(a92Var3, attributes);
                        t82Var = a92Var3;
                        m5775(t82Var, attributes);
                        m5769(t82Var, attributes);
                        y82Var = t82Var;
                        u82Var = this.f6541;
                        u82Var.mo6206(y82Var);
                        r1 = y82Var;
                        this.f6541 = r1;
                        return;
                    }
                    str4 = "Invalid document. Root element must be <svg>";
                    jk.m6314(str4);
                    return;
                default:
                    this.f6543 = true;
                    this.f6537 = 1;
                    return;
            }
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final p92 m5788(InputStream inputStream) {
        if (!inputStream.markSupported()) {
            inputStream = new BufferedInputStream(inputStream);
        }
        try {
            inputStream.mark(3);
            int read = inputStream.read() + (inputStream.read() << 8);
            inputStream.reset();
            if (read == 35615) {
                inputStream = new GZIPInputStream(inputStream);
            }
        } catch (IOException unused) {
        }
        try {
            try {
                try {
                    try {
                        XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
                        xMLReader.setContentHandler(this);
                        xMLReader.setProperty("http://xml.org/sax/properties/lexical-handler", this);
                        xMLReader.parse(new InputSource(inputStream));
                        return this.f6542;
                    } catch (ParserConfigurationException e) {
                        throw new Exception("XML Parser problem", e);
                    }
                } catch (IOException e2) {
                    throw new Exception("File error", e2);
                }
            } catch (SAXException e3) {
                throw new Exception("SVG parse error: " + e3.getMessage(), e3);
            }
        } finally {
            try {
                inputStream.close();
            } catch (IOException unused2) {
            }
        }
    }
}
