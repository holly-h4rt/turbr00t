package i;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ij0 {

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final /* synthetic */ int f7289 = 0;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public boolean f7290;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final uf2 f7291 = uf2.m9480();

    static {
        new ij0(0);
    }

    public ij0() {
    }

    public ij0(int i2) {
        m6127();
        m6127();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x001b. Please report as an issue. */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m6126(hr hrVar, kc3 kc3Var, int i2, Object obj) {
        long doubleToRawLongBits;
        int floatToRawIntBits;
        long longValue;
        e0 e0Var;
        int intValue;
        if (kc3Var == kc3.f8339) {
            hrVar.O(i2, 3);
            ((e0) obj).mo5013(hrVar);
            hrVar.O(i2, 4);
            return;
        }
        hrVar.O(i2, kc3Var.f8342);
        switch (kc3Var.ordinal()) {
            case 0:
                doubleToRawLongBits = Double.doubleToRawLongBits(((Double) obj).doubleValue());
                hrVar.m5920(doubleToRawLongBits);
                return;
            case 1:
                floatToRawIntBits = Float.floatToRawIntBits(((Float) obj).floatValue());
                hrVar.m5897(floatToRawIntBits);
                return;
            case 2:
            case 3:
                longValue = ((Long) obj).longValue();
                hrVar.m5909(longValue);
                return;
            case 4:
            case 13:
                hrVar.m5912(((Integer) obj).intValue());
                return;
            case 5:
            case 15:
                doubleToRawLongBits = ((Long) obj).longValue();
                hrVar.m5920(doubleToRawLongBits);
                return;
            case 6:
            case 14:
                floatToRawIntBits = ((Integer) obj).intValue();
                hrVar.m5897(floatToRawIntBits);
                return;
            case 7:
                hrVar.m5898(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                return;
            case 8:
                if (!(obj instanceof yl)) {
                    hrVar.m5915((String) obj);
                    return;
                }
                hrVar.m5895((yl) obj);
                return;
            case 9:
                e0Var = (e0) obj;
                e0Var.mo5013(hrVar);
                return;
            case 10:
                e0Var = (e0) obj;
                hrVar.m5910(((fr0) e0Var).mo5014(null));
                e0Var.mo5013(hrVar);
                return;
            case 11:
                if (!(obj instanceof yl)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    hrVar.m5910(length);
                    hrVar.m5899(bArr, 0, length);
                    return;
                }
                hrVar.m5895((yl) obj);
                return;
            case 12:
                intValue = ((Integer) obj).intValue();
                hrVar.m5910(intValue);
                return;
            case 16:
                int intValue2 = ((Integer) obj).intValue();
                intValue = (intValue2 >> 31) ^ (intValue2 << 1);
                hrVar.m5910(intValue);
                return;
            case 17:
                long longValue2 = ((Long) obj).longValue();
                longValue = (longValue2 >> 63) ^ (longValue2 << 1);
                hrVar.m5909(longValue);
                return;
            default:
                return;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0036, code lost:
    
        i.mw.m7332();
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003a, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        if (r3.getKey() != null) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0028, code lost:
    
        if (r3.getKey() != null) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x003b, code lost:
    
        r3.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x003e, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object clone() {
        Map.Entry m9487;
        ij0 ij0Var = new ij0();
        uf2 uf2Var = this.f7291;
        if (uf2Var.f14638.size() <= 0) {
            Iterator it = uf2Var.m9482().iterator();
            if (!it.hasNext()) {
                return ij0Var;
            }
            m9487 = (Map.Entry) it.next();
        } else {
            m9487 = uf2Var.m9487(0);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ij0) {
            return this.f7291.equals(((ij0) obj).f7291);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7291.hashCode();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m6127() {
        Map.Entry m9487;
        if (this.f7290) {
            return;
        }
        uf2 uf2Var = this.f7291;
        int size = uf2Var.f14638.size();
        for (int i2 = 0; i2 < size; i2++) {
            Map.Entry m94872 = uf2Var.m9487(i2);
            if (m94872.getValue() instanceof fr0) {
                fr0 fr0Var = (fr0) m94872.getValue();
                fr0Var.getClass();
                oz1 oz1Var = oz1.f11418;
                oz1Var.getClass();
                oz1Var.m8018(fr0Var.getClass()).mo8630(fr0Var);
                fr0Var.m5438();
            }
        }
        if (!uf2Var.f14641) {
            if (uf2Var.f14638.size() <= 0) {
                Iterator it = uf2Var.m9482().iterator();
                if (it.hasNext()) {
                    m9487 = (Map.Entry) it.next();
                }
            } else {
                m9487 = uf2Var.m9487(0);
            }
            m9487.getKey().getClass();
            mw.m7332();
            return;
        }
        if (!uf2Var.f14641) {
            uf2Var.f14639 = uf2Var.f14639.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(uf2Var.f14639);
            uf2Var.f14637 = uf2Var.f14637.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(uf2Var.f14637);
            uf2Var.f14641 = true;
        }
        this.f7290 = true;
    }
}
