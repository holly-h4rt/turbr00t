package i;

import java.util.ArrayList;
import java.util.Collections;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class gu2 extends DefaultHandler {

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public long f6325;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public long f6327;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public boolean f6328;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ArrayList f6330;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final StringBuilder f6331 = new StringBuilder();

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public double f6326 = 30.0d;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public double f6324 = 1.0d;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final long f6329 = 2147483647L;

    public gu2(ArrayList arrayList) {
        this.f6330 = arrayList;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void characters(char[] cArr, int i2, int i3) {
        if (this.f6328) {
            this.f6331.append(cArr, i2, i3);
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void endElement(String str, String str2, String str3) {
        if ("p".equalsIgnoreCase(str2.isEmpty() ? str3 : str2) && this.f6328) {
            this.f6328 = false;
            String trim = this.f6331.toString().trim();
            if (trim.isEmpty()) {
                return;
            }
            long j = this.f6327;
            long j2 = this.f6325;
            if (j > j2) {
                this.f6330.add(new cj0(j2, j, Collections.singletonList(new ry(zj2.m10391(trim), null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -16777216, Integer.MIN_VALUE))));
            }
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void startElement(String str, String str2, String str3, Attributes attributes) {
        if (str2.isEmpty()) {
            str2 = str3;
        }
        if ("tt".equalsIgnoreCase(str2)) {
            double m8531 = qe3.m8531(hu2.m5932(attributes, "frameRate"), Double.NaN);
            if (!Double.isFinite(m8531) || m8531 <= 0.0d) {
                m8531 = 30.0d;
            }
            String m5932 = hu2.m5932(attributes, "frameRateMultiplier");
            if (m5932 != null) {
                String[] split = m5932.trim().split("\\s+");
                if (split.length == 2) {
                    double m85312 = qe3.m8531(split[0], Double.NaN);
                    double m85313 = qe3.m8531(split[1], Double.NaN);
                    if (Double.isFinite(m85312) && Double.isFinite(m85313) && m85312 > 0.0d && m85313 > 0.0d) {
                        m8531 *= m85312 / m85313;
                    }
                }
            }
            this.f6326 = m8531;
            String m59322 = hu2.m5932(attributes, "tickRate");
            double d = this.f6324;
            double m85314 = qe3.m8531(m59322, Double.NaN);
            if (Double.isFinite(m85314) && m85314 > 0.0d) {
                d = m85314;
            }
            this.f6324 = d;
            return;
        }
        boolean equalsIgnoreCase = "p".equalsIgnoreCase(str2);
        StringBuilder sb = this.f6331;
        if (!equalsIgnoreCase) {
            if (this.f6328 && "br".equalsIgnoreCase(str2)) {
                sb.append('\n');
                return;
            }
            return;
        }
        this.f6328 = true;
        sb.setLength(0);
        String m59323 = hu2.m5932(attributes, "begin");
        String m59324 = hu2.m5932(attributes, "end");
        String m59325 = hu2.m5932(attributes, "dur");
        this.f6325 = m59323 != null ? Math.max(0L, hu2.m5933(m59323, this.f6326, this.f6324)) : 0L;
        this.f6327 = -1L;
        if (m59324 != null) {
            this.f6327 = hu2.m5933(m59324, this.f6326, this.f6324);
        } else if (m59325 != null) {
            long m5933 = hu2.m5933(m59325, this.f6326, this.f6324);
            if (m5933 > 0) {
                this.f6327 = this.f6325 + m5933;
            }
        }
        long j = this.f6327;
        long j2 = this.f6325;
        if (j <= j2) {
            long j3 = this.f6329;
            if (j3 <= j2 || j3 >= 2305843009213693951L) {
                j3 = 2147483647L;
            }
            this.f6327 = j3;
        }
    }
}
