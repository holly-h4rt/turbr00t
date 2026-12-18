package i;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.xml.parsers.SAXParserFactory;
import me.zhanghai.android.materialprogressbar.R;
import org.xml.sax.Attributes;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hu2 implements zj2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final Pattern f6855 = Pattern.compile("^\\s*(\\d{1,})\\s*:\\s*(\\d{2})\\s*:\\s*(\\d{2})(?:\\s*(?:[.]\\s*(\\d+)|:\\s*(\\d+)(?:[.]\\d+)?))?\\s*$");

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final Pattern f6856 = Pattern.compile("^\\s*([+-]?\\d+(?:\\.\\d+)?)\\s*(ms|h|m|s|f|t)\\s*$");

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static String m5932(Attributes attributes, String str) {
        String value = attributes.getValue(str);
        if (value != null) {
            return value;
        }
        String value2 = attributes.getValue("", str);
        if (value2 != null) {
            return value2;
        }
        for (int i2 = 0; i2 < attributes.getLength(); i2++) {
            String localName = attributes.getLocalName(i2);
            String qName = attributes.getQName(i2);
            if (str.equals(localName) || str.equals(qName) || qName.endsWith(":".concat(str))) {
                return attributes.getValue(i2);
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0114, code lost:
    
        if (r0.equals("f") == false) goto L58;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:52:0x0117. Please report as an issue. */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long m5933(String str, double d, double d2) {
        double d3;
        String trim = str.trim();
        Matcher matcher = f6855.matcher(trim);
        boolean z = false;
        if (matcher.matches()) {
            long m8526 = qe3.m8526(-1L, matcher.group(1));
            long m85262 = qe3.m8526(-1L, matcher.group(2));
            long m85263 = qe3.m8526(-1L, matcher.group(3));
            long j = 0;
            if (m8526 < 0 || m85262 < 0 || m85263 < 0 || m85262 > 59 || m85263 > 59) {
                return -1L;
            }
            String group = matcher.group(4);
            if (group != null) {
                String trim2 = group.trim();
                if (trim2.length() > 3) {
                    trim2 = trim2.substring(0, 3);
                }
                while (trim2.length() < 3) {
                    trim2 = trim2.concat("0");
                }
                long m85264 = qe3.m8526(-1L, trim2);
                if (m85264 < 0) {
                    return -1L;
                }
                j = m85264;
            } else if (matcher.group(5) != null) {
                long m85265 = qe3.m8526(-1L, matcher.group(5));
                if (m85265 < 0) {
                    return -1L;
                }
                j = Math.min(999L, (long) ((m85265 * 1000.0d) / d));
            }
            return (m85263 * 1000) + (m85262 * 60000) + (m8526 * 3600000) + j;
        }
        Matcher matcher2 = f6856.matcher(trim);
        if (!matcher2.matches()) {
            return -1L;
        }
        double m8531 = qe3.m8531(matcher2.group(1), Double.NaN);
        if (Double.isNaN(m8531) || m8531 < 0.0d) {
            return -1L;
        }
        String trim3 = matcher2.group(2).trim();
        trim3.getClass();
        switch (trim3.hashCode()) {
            case 102:
                break;
            case 104:
                if (trim3.equals("h")) {
                    z = true;
                    break;
                }
                z = -1;
                break;
            case R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu /* 109 */:
                if (trim3.equals("m")) {
                    z = 2;
                    break;
                }
                z = -1;
                break;
            case R.styleable.AppCompatTheme_tooltipFrameBackground /* 115 */:
                if (trim3.equals("s")) {
                    z = 3;
                    break;
                }
                z = -1;
                break;
            case R.styleable.AppCompatTheme_viewInflaterClass /* 116 */:
                if (trim3.equals("t")) {
                    z = 4;
                    break;
                }
                z = -1;
                break;
            case 3494:
                if (trim3.equals("ms")) {
                    z = 5;
                    break;
                }
                z = -1;
                break;
            default:
                z = -1;
                break;
        }
        switch (z) {
            case false:
                m8531 = (m8531 * 1000.0d) / d;
                return (long) m8531;
            case true:
                d3 = 3600000.0d;
                m8531 *= d3;
                return (long) m8531;
            case true:
                d3 = 60000.0d;
                m8531 *= d3;
                return (long) m8531;
            case true:
                m8531 *= 1000.0d;
                return (long) m8531;
            case true:
                m8531 = (m8531 * 1000.0d) / d2;
                return (long) m8531;
            case true:
                return (long) m8531;
            default:
                return -1L;
        }
    }

    @Override // i.zj2
    /* renamed from: ۦۖۚ */
    public final List mo3977(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        try {
            SAXParserFactory newInstance = SAXParserFactory.newInstance();
            newInstance.setNamespaceAware(true);
            try {
                newInstance.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", true);
            } catch (Exception unused) {
            }
            try {
                newInstance.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            } catch (Exception unused2) {
            }
            try {
                newInstance.setFeature("http://xml.org/sax/features/external-general-entities", false);
            } catch (Exception unused3) {
            }
            try {
                newInstance.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            } catch (Exception unused4) {
            }
            try {
                newInstance.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
            } catch (Exception unused5) {
            }
            try {
                newInstance.setXIncludeAware(false);
            } catch (UnsupportedOperationException unused6) {
            }
            newInstance.newSAXParser().parse(new ByteArrayInputStream(bArr), new gu2(arrayList));
        } catch (Exception unused7) {
        }
        return arrayList;
    }
}
