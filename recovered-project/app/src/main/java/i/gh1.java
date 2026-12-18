package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class gh1 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final t80 f6189;

    public gh1(kc3 kc3Var, kc3 kc3Var2, wx1 wx1Var) {
        this.f6189 = new t80(kc3Var, kc3Var2, wx1Var, 19);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x00b3. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x001b. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b6  */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m5573(t80 t80Var, Object obj, Object obj2) {
        Object obj3;
        Object obj4;
        long longValue;
        int i2;
        int mo5014;
        int intValue;
        kc3 kc3Var;
        Object obj5;
        Object obj6;
        long longValue2;
        int mo50142;
        int intValue2;
        kc3 kc3Var2 = (kc3) t80Var.f13863;
        int i3 = ij0.f7289;
        int i4 = 1;
        int m5894 = hr.m5894(1);
        hc3 hc3Var = kc3.f8339;
        if (kc3Var2 == hc3Var) {
            m5894 <<= 1;
        }
        switch (kc3Var2.ordinal()) {
            case 0:
                obj3 = (Double) obj;
                obj3.getClass();
                i2 = 8;
                int i5 = i2 + m5894;
                kc3Var = (kc3) t80Var.f13865;
                int m58942 = hr.m5894(2);
                if (kc3Var == hc3Var) {
                    m58942 <<= 1;
                }
                switch (kc3Var.ordinal()) {
                    case 0:
                        obj5 = (Double) obj2;
                        obj5.getClass();
                        i4 = 8;
                        return i4 + m58942 + i5;
                    case 1:
                        obj6 = (Float) obj2;
                        obj6.getClass();
                        i4 = 4;
                        return i4 + m58942 + i5;
                    case 2:
                    case 3:
                        longValue2 = ((Long) obj2).longValue();
                        i4 = hr.m5892(longValue2);
                        return i4 + m58942 + i5;
                    case 4:
                    case 13:
                        longValue2 = ((Integer) obj2).intValue();
                        i4 = hr.m5892(longValue2);
                        return i4 + m58942 + i5;
                    case 5:
                    case 15:
                        obj5 = (Long) obj2;
                        obj5.getClass();
                        i4 = 8;
                        return i4 + m58942 + i5;
                    case 6:
                    case 14:
                        obj6 = (Integer) obj2;
                        obj6.getClass();
                        i4 = 4;
                        return i4 + m58942 + i5;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return i4 + m58942 + i5;
                    case 8:
                        if (!(obj2 instanceof yl)) {
                            i4 = hr.m5893((String) obj2);
                            return i4 + m58942 + i5;
                        }
                        mo50142 = ((yl) obj2).size();
                        i4 = hr.m5891(mo50142) + mo50142;
                        return i4 + m58942 + i5;
                    case 9:
                        i4 = ((fr0) ((e0) obj2)).mo5014(null);
                        return i4 + m58942 + i5;
                    case 10:
                        mo50142 = ((fr0) ((e0) obj2)).mo5014(null);
                        i4 = hr.m5891(mo50142) + mo50142;
                        return i4 + m58942 + i5;
                    case 11:
                        if (!(obj2 instanceof yl)) {
                            mo50142 = ((byte[]) obj2).length;
                            i4 = hr.m5891(mo50142) + mo50142;
                            return i4 + m58942 + i5;
                        }
                        mo50142 = ((yl) obj2).size();
                        i4 = hr.m5891(mo50142) + mo50142;
                        return i4 + m58942 + i5;
                    case 12:
                        intValue2 = ((Integer) obj2).intValue();
                        i4 = hr.m5891(intValue2);
                        return i4 + m58942 + i5;
                    case 16:
                        int intValue3 = ((Integer) obj2).intValue();
                        intValue2 = (intValue3 >> 31) ^ (intValue3 << 1);
                        i4 = hr.m5891(intValue2);
                        return i4 + m58942 + i5;
                    case 17:
                        long longValue3 = ((Long) obj2).longValue();
                        i4 = hr.m5892((longValue3 >> 63) ^ (longValue3 << 1));
                        return i4 + m58942 + i5;
                    default:
                        jw0.m6363("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 1:
                obj4 = (Float) obj;
                obj4.getClass();
                i2 = 4;
                int i52 = i2 + m5894;
                kc3Var = (kc3) t80Var.f13865;
                int m589422 = hr.m5894(2);
                if (kc3Var == hc3Var) {
                }
                switch (kc3Var.ordinal()) {
                }
            case 2:
            case 3:
                longValue = ((Long) obj).longValue();
                i2 = hr.m5892(longValue);
                int i522 = i2 + m5894;
                kc3Var = (kc3) t80Var.f13865;
                int m5894222 = hr.m5894(2);
                if (kc3Var == hc3Var) {
                }
                switch (kc3Var.ordinal()) {
                }
            case 4:
            case 13:
                longValue = ((Integer) obj).intValue();
                i2 = hr.m5892(longValue);
                int i5222 = i2 + m5894;
                kc3Var = (kc3) t80Var.f13865;
                int m58942222 = hr.m5894(2);
                if (kc3Var == hc3Var) {
                }
                switch (kc3Var.ordinal()) {
                }
            case 5:
            case 15:
                obj3 = (Long) obj;
                obj3.getClass();
                i2 = 8;
                int i52222 = i2 + m5894;
                kc3Var = (kc3) t80Var.f13865;
                int m589422222 = hr.m5894(2);
                if (kc3Var == hc3Var) {
                }
                switch (kc3Var.ordinal()) {
                }
            case 6:
            case 14:
                obj4 = (Integer) obj;
                obj4.getClass();
                i2 = 4;
                int i522222 = i2 + m5894;
                kc3Var = (kc3) t80Var.f13865;
                int m5894222222 = hr.m5894(2);
                if (kc3Var == hc3Var) {
                }
                switch (kc3Var.ordinal()) {
                }
            case 7:
                ((Boolean) obj).getClass();
                i2 = 1;
                int i5222222 = i2 + m5894;
                kc3Var = (kc3) t80Var.f13865;
                int m58942222222 = hr.m5894(2);
                if (kc3Var == hc3Var) {
                }
                switch (kc3Var.ordinal()) {
                }
            case 8:
                if (!(obj instanceof yl)) {
                    i2 = hr.m5893((String) obj);
                    int i52222222 = i2 + m5894;
                    kc3Var = (kc3) t80Var.f13865;
                    int m589422222222 = hr.m5894(2);
                    if (kc3Var == hc3Var) {
                    }
                    switch (kc3Var.ordinal()) {
                    }
                }
                mo5014 = ((yl) obj).size();
                i2 = mo5014 + hr.m5891(mo5014);
                int i522222222 = i2 + m5894;
                kc3Var = (kc3) t80Var.f13865;
                int m5894222222222 = hr.m5894(2);
                if (kc3Var == hc3Var) {
                }
                switch (kc3Var.ordinal()) {
                }
            case 9:
                i2 = ((fr0) ((e0) obj)).mo5014(null);
                int i5222222222 = i2 + m5894;
                kc3Var = (kc3) t80Var.f13865;
                int m58942222222222 = hr.m5894(2);
                if (kc3Var == hc3Var) {
                }
                switch (kc3Var.ordinal()) {
                }
            case 10:
                mo5014 = ((fr0) ((e0) obj)).mo5014(null);
                i2 = mo5014 + hr.m5891(mo5014);
                int i52222222222 = i2 + m5894;
                kc3Var = (kc3) t80Var.f13865;
                int m589422222222222 = hr.m5894(2);
                if (kc3Var == hc3Var) {
                }
                switch (kc3Var.ordinal()) {
                }
            case 11:
                if (!(obj instanceof yl)) {
                    mo5014 = ((byte[]) obj).length;
                    i2 = mo5014 + hr.m5891(mo5014);
                    int i522222222222 = i2 + m5894;
                    kc3Var = (kc3) t80Var.f13865;
                    int m5894222222222222 = hr.m5894(2);
                    if (kc3Var == hc3Var) {
                    }
                    switch (kc3Var.ordinal()) {
                    }
                }
                mo5014 = ((yl) obj).size();
                i2 = mo5014 + hr.m5891(mo5014);
                int i5222222222222 = i2 + m5894;
                kc3Var = (kc3) t80Var.f13865;
                int m58942222222222222 = hr.m5894(2);
                if (kc3Var == hc3Var) {
                }
                switch (kc3Var.ordinal()) {
                }
            case 12:
                intValue = ((Integer) obj).intValue();
                i2 = hr.m5891(intValue);
                int i52222222222222 = i2 + m5894;
                kc3Var = (kc3) t80Var.f13865;
                int m589422222222222222 = hr.m5894(2);
                if (kc3Var == hc3Var) {
                }
                switch (kc3Var.ordinal()) {
                }
            case 16:
                int intValue4 = ((Integer) obj).intValue();
                intValue = (intValue4 >> 31) ^ (intValue4 << 1);
                i2 = hr.m5891(intValue);
                int i522222222222222 = i2 + m5894;
                kc3Var = (kc3) t80Var.f13865;
                int m5894222222222222222 = hr.m5894(2);
                if (kc3Var == hc3Var) {
                }
                switch (kc3Var.ordinal()) {
                }
            case 17:
                long longValue4 = ((Long) obj).longValue();
                longValue = (longValue4 >> 63) ^ (longValue4 << 1);
                i2 = hr.m5892(longValue);
                int i5222222222222222 = i2 + m5894;
                kc3Var = (kc3) t80Var.f13865;
                int m58942222222222222222 = hr.m5894(2);
                if (kc3Var == hc3Var) {
                }
                switch (kc3Var.ordinal()) {
                }
        }
    }
}
