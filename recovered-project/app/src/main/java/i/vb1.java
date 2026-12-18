package i;

import android.text.TextUtils;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vb1 {
    public boolean O;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public String f15131;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public int f15141;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public String f15142;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public boolean f15144;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public String f15147;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public String f15149;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public String f15150;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public ArrayList f15139 = new ArrayList();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public String f15138 = "";

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public String f15140 = "";

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public String f15133 = "";

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public String f15132 = "";

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public boolean f15137 = false;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public boolean f15134 = false;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public boolean f15135 = false;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public boolean f15127 = false;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public boolean f15128 = true;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean f15125 = false;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f15126 = false;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f15130 = false;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f15129 = false;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public double f15122 = 0.0d;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public long f15123 = 0;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public long f15124 = 0;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public String f15143 = "";

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public boolean f15148 = false;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public boolean f15145 = false;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public boolean f15146 = false;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public long f15136 = 0;

    public vb1(String str) {
        this.f15131 = str;
    }

    public final void O(boolean z) {
        this.f15127 = z;
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final boolean m9627() {
        return this.f15129 || this.f15130;
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final boolean m9628() {
        return this.f15134 || this.f15125;
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final boolean m9629() {
        return this.f15127;
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int m9630(boolean z) {
        int i2 = this.f15141;
        if (i2 != 0 && !z) {
            return i2;
        }
        String str = this.f15138;
        int i3 = 2;
        if (str == null) {
            return 2;
        }
        int m4533 = d43.m4533(this.f15133, str);
        if (m4533 == 9) {
            this.f15141 = 3;
            return 3;
        }
        if (m4533 == 3) {
            i3 = 1;
        } else if (m4533 != 4) {
            return 2;
        }
        this.f15141 = i3;
        return i3;
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final String m9631() {
        ArrayList arrayList = this.f15139;
        return (arrayList == null || arrayList.size() <= 0 || this.f15141 != 3) ? m9632(true) : ((ThreadInfo) arrayList.get(0)).m2646();
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final String m9632(boolean z) {
        if (z && this.f15135 && !TextUtils.isEmpty(this.f15131)) {
            int i2 = -1;
            int length = this.f15131.length() - 1;
            int i3 = -1;
            while (true) {
                if (length < 0) {
                    i2 = i3;
                    break;
                }
                char charAt = this.f15131.charAt(length);
                if (Character.isDigit(charAt)) {
                    i3 = length;
                    length--;
                } else if (charAt == '&' || charAt == '?') {
                    i2 = length;
                }
            }
            if (i2 > 0) {
                return this.f15131.substring(0, i2);
            }
        }
        return this.f15131;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final ArrayList m9633() {
        return this.f15139;
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final boolean m9634() {
        return this.f15129;
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final boolean m9635() {
        return this.f15129 || this.f15126;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final String m9636() {
        return this.f15138;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final String m9637() {
        return this.f15133;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final String m9638() {
        if (this.f15135 && !TextUtils.isEmpty(this.f15132)) {
            int i2 = -1;
            int length = this.f15132.length() - 1;
            int i3 = -1;
            while (true) {
                if (length < 0) {
                    i2 = i3;
                    break;
                }
                char charAt = this.f15132.charAt(length);
                if (Character.isDigit(charAt)) {
                    i3 = length;
                    length--;
                } else if (charAt == '&' || charAt == '?') {
                    i2 = length;
                }
            }
            if (i2 > 0) {
                return this.f15132.substring(0, i2);
            }
        }
        return this.f15132;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final String m9639() {
        return this.f15142;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final long m9640() {
        if (this.f15135) {
            long j = this.f15124 + this.f15123;
            if (j > this.f15136) {
                return j;
            }
        }
        long j2 = this.f15136;
        return j2 <= 0 ? m9645(false) : j2;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final String m9641() {
        if (!TextUtils.isEmpty(this.f15143)) {
            return this.f15143;
        }
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(this.f15150)) {
            sb.append(this.f15150);
            sb.append("-");
        }
        if (!TextUtils.isEmpty(this.f15149)) {
            sb.append(this.f15149);
            sb.append("-");
        }
        sb.append(this.f15133);
        String sb2 = sb.toString();
        this.f15143 = sb2;
        return sb2;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final int m9642() {
        int m9630 = m9630(false);
        if (m9630 == 3) {
            return 9;
        }
        return m9630 != 1 ? 4 : 3;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, i.vb1] */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final vb1 m9643() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.f15139;
        if (arrayList2 == null) {
            arrayList = null;
        } else {
            ArrayList arrayList3 = new ArrayList(arrayList2.size());
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((ThreadInfo) it.next()).m2657());
            }
            arrayList = arrayList3;
        }
        String str = this.f15138;
        String str2 = this.f15140;
        String str3 = this.f15133;
        String str4 = this.f15131;
        long j = this.f15136;
        boolean z = this.f15137;
        boolean z2 = this.f15134;
        int i2 = this.f15141;
        boolean z3 = this.f15135;
        boolean z4 = this.f15127;
        boolean z5 = this.f15125;
        boolean z6 = this.f15126;
        boolean z7 = this.f15130;
        double d = this.f15122;
        long j2 = this.f15123;
        long j3 = this.f15124;
        boolean z8 = this.f15129;
        String str5 = this.f15132;
        String str6 = this.f15149;
        String str7 = this.f15150;
        boolean z9 = this.f15144;
        String str8 = this.f15142;
        String str9 = this.f15147;
        boolean z10 = this.f15148;
        boolean z11 = this.f15145;
        boolean z12 = this.f15146;
        ?? obj = new Object();
        obj.f15128 = true;
        obj.f15139 = arrayList;
        obj.f15138 = str;
        obj.f15140 = str2;
        obj.f15133 = str3;
        obj.f15143 = "";
        obj.f15131 = str4;
        obj.f15136 = j;
        obj.f15137 = z;
        obj.f15134 = z2;
        obj.f15141 = i2;
        obj.f15135 = z3;
        obj.f15127 = z4;
        obj.f15125 = z5;
        obj.f15126 = z6;
        obj.f15130 = z7;
        obj.f15122 = d;
        obj.f15123 = j2;
        obj.f15124 = j3;
        obj.f15129 = z8;
        obj.f15132 = str5;
        obj.f15149 = str6;
        obj.f15150 = str7;
        obj.f15144 = z9;
        obj.f15142 = str8;
        obj.f15147 = str9;
        obj.f15148 = z10;
        obj.f15145 = z11;
        obj.f15146 = z12;
        obj.O = this.O;
        return obj;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m9644(ThreadInfo threadInfo) {
        if (threadInfo != null) {
            this.f15139.add(threadInfo);
            this.f15136 += threadInfo.f1788;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final long m9645(boolean z) {
        double size;
        int i2;
        ArrayList arrayList = this.f15139;
        if (!z && this.f15135) {
            long j = this.f15123;
            if (j > 0) {
                long j2 = this.f15124;
                if (j2 > 0) {
                    return j + j2;
                }
            }
        }
        if (arrayList == null || arrayList.size() <= 0) {
            return 0L;
        }
        ThreadInfo threadInfo = (ThreadInfo) arrayList.get(0);
        if (threadInfo.f1800 <= 0 && arrayList.size() > 1) {
            threadInfo = (ThreadInfo) arrayList.get(1);
        }
        long j3 = threadInfo.f1800;
        double d = threadInfo.f1801;
        if (d > 0.0d) {
            double d2 = this.f15122;
            if (d2 > 0.0d && j3 > 0) {
                size = ((j3 * d2) * 1.1d) / d;
                return (long) size;
            }
        }
        if (j3 <= 10240 && ((i2 = this.f15141) == 0 || i2 != 3)) {
            return 0L;
        }
        size = arrayList.size() * j3 * 1.1d;
        return (long) size;
    }

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final void m9646(String str) {
        this.f15140 = str;
    }

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final void m9647(double d) {
        this.f15122 = d;
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final void m9648(String str) {
        this.f15149 = str;
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final void m9649() {
        this.f15144 = true;
    }

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final void m9650(int i2) {
        this.f15141 = i2;
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final void m9651(boolean z) {
        this.f15129 = z;
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final void m9652(boolean z) {
        this.f15130 = z;
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final void m9653(boolean z) {
        this.f15126 = z;
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final void m9654(boolean z) {
        this.f15128 = z;
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final void m9655(boolean z) {
        this.f15145 = z;
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final void m9656(String str, boolean z) {
        if (!d43.m4749(str) && !z) {
            this.f15133 = str;
            int lastIndexOf = str.lastIndexOf(46);
            if (lastIndexOf != -1 && !d43.m4397(this.f15133.substring(lastIndexOf + 1).toLowerCase(Locale.ROOT).trim())) {
                str = this.f15133.substring(0, lastIndexOf).concat(".ts");
            }
            this.f15143 = "";
        }
        this.f15133 = str;
        this.f15143 = "";
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final void m9657(String str) {
        this.f15133 = str;
        this.f15143 = "";
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final boolean m9658() {
        return this.O;
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final void m9659(String str) {
        if (!d43.m4749(str) && str.equalsIgnoreCase("application/octet-stream-ts")) {
            str = "video/mp2t";
        }
        this.f15138 = str;
        this.f15141 = 0;
    }
}
