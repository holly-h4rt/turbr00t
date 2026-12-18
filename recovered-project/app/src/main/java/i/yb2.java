package i;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class yb2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final bx2 f16689;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final Class f16690;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final bx2 f16691;

    /* JADX WARN: Type inference failed for: r0v3, types: [i.bx2, java.lang.Object] */
    static {
        Class<?> cls;
        Class<?> cls2;
        oz1 oz1Var = oz1.f11418;
        bx2 bx2Var = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f16690 = cls;
        try {
            oz1 oz1Var2 = oz1.f11418;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                bx2Var = (bx2) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        f16689 = bx2Var;
        f16691 = new Object();
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static void m10112(int i2, List list, mz mzVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hr hrVar = (hr) mzVar.f9939;
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                hrVar.m5919(i2, ((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        hrVar.O(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Long) list.get(i5)).getClass();
            Logger logger = hr.f6811;
            i4 += 8;
        }
        hrVar.m5910(i4);
        while (i3 < list.size()) {
            hrVar.m5920(((Long) list.get(i3)).longValue());
            i3++;
        }
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static void m10113(int i2, List list, mz mzVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hr hrVar = (hr) mzVar.f9939;
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                float floatValue = ((Float) list.get(i3)).floatValue();
                hrVar.getClass();
                hrVar.m5896(i2, Float.floatToRawIntBits(floatValue));
                i3++;
            }
            return;
        }
        hrVar.O(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Float) list.get(i5)).getClass();
            Logger logger = hr.f6811;
            i4 += 4;
        }
        hrVar.m5910(i4);
        while (i3 < list.size()) {
            hrVar.m5897(Float.floatToRawIntBits(((Float) list.get(i3)).floatValue()));
            i3++;
        }
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static void m10114(int i2, List list, mz mzVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hr hrVar = (hr) mzVar.f9939;
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                hrVar.m5914(i2, ((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        hrVar.O(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            i4 += hr.m5892(((Integer) list.get(i5)).intValue());
        }
        hrVar.m5910(i4);
        while (i3 < list.size()) {
            hrVar.m5912(((Integer) list.get(i3)).intValue());
            i3++;
        }
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static void m10115(int i2, List list, mz mzVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hr hrVar = (hr) mzVar.f9939;
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                hrVar.m5903(i2, ((Boolean) list.get(i3)).booleanValue());
                i3++;
            }
            return;
        }
        hrVar.O(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Boolean) list.get(i5)).getClass();
            Logger logger = hr.f6811;
            i4++;
        }
        hrVar.m5910(i4);
        while (i3 < list.size()) {
            hrVar.m5898(((Boolean) list.get(i3)).booleanValue() ? (byte) 1 : (byte) 0);
            i3++;
        }
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static void m10116(int i2, List list, mz mzVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hr hrVar = (hr) mzVar.f9939;
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                double doubleValue = ((Double) list.get(i3)).doubleValue();
                hrVar.getClass();
                hrVar.m5919(i2, Double.doubleToRawLongBits(doubleValue));
                i3++;
            }
            return;
        }
        hrVar.O(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Double) list.get(i5)).getClass();
            Logger logger = hr.f6811;
            i4 += 8;
        }
        hrVar.m5910(i4);
        while (i3 < list.size()) {
            hrVar.m5920(Double.doubleToRawLongBits(((Double) list.get(i3)).doubleValue()));
            i3++;
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static void m10117(bx2 bx2Var, Object obj, Object obj2) {
        bx2Var.getClass();
        fr0 fr0Var = (fr0) obj;
        ax2 ax2Var = fr0Var.unknownFields;
        ax2 ax2Var2 = ((fr0) obj2).unknownFields;
        ax2 ax2Var3 = ax2.f2893;
        if (!ax2Var3.equals(ax2Var2)) {
            if (ax2Var3.equals(ax2Var)) {
                int i2 = ax2Var.f2897 + ax2Var2.f2897;
                int[] copyOf = Arrays.copyOf(ax2Var.f2896, i2);
                System.arraycopy(ax2Var2.f2896, 0, copyOf, ax2Var.f2897, ax2Var2.f2897);
                Object[] copyOf2 = Arrays.copyOf(ax2Var.f2898, i2);
                System.arraycopy(ax2Var2.f2898, 0, copyOf2, ax2Var.f2897, ax2Var2.f2897);
                ax2Var = new ax2(i2, copyOf, copyOf2, true);
            } else {
                ax2Var.getClass();
                if (!ax2Var2.equals(ax2Var3)) {
                    if (!ax2Var.f2894) {
                        throw new UnsupportedOperationException();
                    }
                    int i3 = ax2Var.f2897 + ax2Var2.f2897;
                    ax2Var.m3564(i3);
                    System.arraycopy(ax2Var2.f2896, 0, ax2Var.f2896, ax2Var.f2897, ax2Var2.f2897);
                    System.arraycopy(ax2Var2.f2898, 0, ax2Var.f2898, ax2Var.f2897, ax2Var2.f2897);
                    ax2Var.f2897 = i3;
                }
            }
        }
        fr0Var.unknownFields = ax2Var;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static boolean m10118(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static void m10119(int i2, List list, mz mzVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hr hrVar = (hr) mzVar.f9939;
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                hrVar.m5896(i2, ((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        hrVar.O(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Integer) list.get(i5)).getClass();
            Logger logger = hr.f6811;
            i4 += 4;
        }
        hrVar.m5910(i4);
        while (i3 < list.size()) {
            hrVar.m5897(((Integer) list.get(i3)).intValue());
            i3++;
        }
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static void m10120(int i2, List list, mz mzVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hr hrVar = (hr) mzVar.f9939;
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                hrVar.m5914(i2, ((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        hrVar.O(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            i4 += hr.m5892(((Integer) list.get(i5)).intValue());
        }
        hrVar.m5910(i4);
        while (i3 < list.size()) {
            hrVar.m5912(((Integer) list.get(i3)).intValue());
            i3++;
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static int m10121(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += hr.m5892(((Long) list.get(i3)).longValue());
        }
        return i2;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static int m10122(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            int intValue = ((Integer) list.get(i3)).intValue();
            i2 += hr.m5891((intValue >> 31) ^ (intValue << 1));
        }
        return i2;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static int m10123(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += hr.m5892(((Integer) list.get(i3)).intValue());
        }
        return i2;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static int m10124(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += hr.m5892(((Long) list.get(i3)).longValue());
        }
        return i2;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static Object m10125(Object obj, int i2, v21 v21Var, Object obj2, bx2 bx2Var) {
        return obj2;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static int m10126(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            long longValue = ((Long) list.get(i3)).longValue();
            i2 += hr.m5892((longValue >> 63) ^ (longValue << 1));
        }
        return i2;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static int m10127(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += hr.m5891(((Integer) list.get(i3)).intValue());
        }
        return i2;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static int m10128(int i2, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (hr.m5894(i2) + 4) * size;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static int m10129(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += hr.m5892(((Integer) list.get(i3)).intValue());
        }
        return i2;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static int m10130(int i2, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (hr.m5894(i2) + 8) * size;
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static void m10131(int i2, List list, mz mzVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hr hrVar = (hr) mzVar.f9939;
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                int intValue = ((Integer) list.get(i3)).intValue();
                hrVar.m5916(i2, (intValue >> 31) ^ (intValue << 1));
                i3++;
            }
            return;
        }
        hrVar.O(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            int intValue2 = ((Integer) list.get(i5)).intValue();
            i4 += hr.m5891((intValue2 >> 31) ^ (intValue2 << 1));
        }
        hrVar.m5910(i4);
        while (i3 < list.size()) {
            int intValue3 = ((Integer) list.get(i3)).intValue();
            hrVar.m5910((intValue3 >> 31) ^ (intValue3 << 1));
            i3++;
        }
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static void m10132(int i2, List list, mz mzVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hr hrVar = (hr) mzVar.f9939;
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                long longValue = ((Long) list.get(i3)).longValue();
                hrVar.m5911(i2, (longValue >> 63) ^ (longValue << 1));
                i3++;
            }
            return;
        }
        hrVar.O(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            long longValue2 = ((Long) list.get(i5)).longValue();
            i4 += hr.m5892((longValue2 >> 63) ^ (longValue2 << 1));
        }
        hrVar.m5910(i4);
        while (i3 < list.size()) {
            long longValue3 = ((Long) list.get(i3)).longValue();
            hrVar.m5909((longValue3 >> 63) ^ (longValue3 << 1));
            i3++;
        }
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static void m10133(int i2, List list, mz mzVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hr hrVar = (hr) mzVar.f9939;
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                hrVar.m5919(i2, ((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        hrVar.O(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Long) list.get(i5)).getClass();
            Logger logger = hr.f6811;
            i4 += 8;
        }
        hrVar.m5910(i4);
        while (i3 < list.size()) {
            hrVar.m5920(((Long) list.get(i3)).longValue());
            i3++;
        }
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static void m10134(int i2, List list, mz mzVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hr hrVar = (hr) mzVar.f9939;
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                hrVar.m5916(i2, ((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        hrVar.O(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            i4 += hr.m5891(((Integer) list.get(i5)).intValue());
        }
        hrVar.m5910(i4);
        while (i3 < list.size()) {
            hrVar.m5910(((Integer) list.get(i3)).intValue());
            i3++;
        }
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static void m10135(int i2, List list, mz mzVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hr hrVar = (hr) mzVar.f9939;
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                hrVar.m5911(i2, ((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        hrVar.O(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            i4 += hr.m5892(((Long) list.get(i5)).longValue());
        }
        hrVar.m5910(i4);
        while (i3 < list.size()) {
            hrVar.m5909(((Long) list.get(i3)).longValue());
            i3++;
        }
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static void m10136(int i2, List list, mz mzVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hr hrVar = (hr) mzVar.f9939;
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                hrVar.m5911(i2, ((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        hrVar.O(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            i4 += hr.m5892(((Long) list.get(i5)).longValue());
        }
        hrVar.m5910(i4);
        while (i3 < list.size()) {
            hrVar.m5909(((Long) list.get(i3)).longValue());
            i3++;
        }
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static void m10137(int i2, List list, mz mzVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hr hrVar = (hr) mzVar.f9939;
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                hrVar.m5896(i2, ((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        hrVar.O(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Integer) list.get(i5)).getClass();
            Logger logger = hr.f6811;
            i4 += 4;
        }
        hrVar.m5910(i4);
        while (i3 < list.size()) {
            hrVar.m5897(((Integer) list.get(i3)).intValue());
            i3++;
        }
    }
}
