package i;

import java.util.concurrent.ConcurrentHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class oz1 {

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final oz1 f11418 = new oz1();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ConcurrentHashMap f11419 = new ConcurrentHashMap();

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final mz f11420 = new mz(1, (byte) 0);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v6, types: [i.rl1] */
    /* JADX WARN: Type inference failed for: r3v8, types: [i.rl1] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xb2 m8018(Class cls) {
        pp1 pp1Var;
        fa1 fa1Var;
        bx2 bx2Var;
        ai0 ai0Var;
        ih1 ih1Var;
        ql1 m8609;
        ql1 ql1Var;
        Class cls2;
        w21.m9768(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f11419;
        xb2 xb2Var = (xb2) concurrentHashMap.get(cls);
        if (xb2Var != null) {
            return xb2Var;
        }
        mz mzVar = this.f11420;
        mzVar.getClass();
        bx2 bx2Var2 = yb2.f16689;
        if (fr0.class.isAssignableFrom(cls) || (cls2 = yb2.f16690) == null || cls2.isAssignableFrom(cls)) {
            o12 mo4062 = ((wg1) mzVar.f9939).mo4062(cls);
            if ((mo4062.f10510 & 2) == 2) {
                if (fr0.class.isAssignableFrom(cls)) {
                    ql1Var = new rl1(yb2.f16691, bi0.f3275, mo4062.f10512);
                } else {
                    bx2 bx2Var3 = yb2.f16689;
                    ai0 ai0Var2 = bi0.f3274;
                    if (ai0Var2 != null) {
                        ql1Var = new rl1(bx2Var3, ai0Var2, mo4062.f10512);
                    }
                    jk.m6318("Protobuf runtime is not correctly loaded.");
                }
                m8609 = ql1Var;
                xb2 xb2Var2 = (xb2) concurrentHashMap.putIfAbsent(cls, m8609);
                return xb2Var2 == null ? xb2Var2 : m8609;
            }
            if (fr0.class.isAssignableFrom(cls)) {
                pp1Var = qp1.f12423;
                fa1Var = ga1.f6037;
                bx2Var = yb2.f16691;
                ai0Var = vs1.m9748(mo4062.m7623()) != 1 ? bi0.f3275 : null;
                ih1Var = jh1.f7816;
            } else {
                pp1Var = qp1.f12424;
                fa1Var = ga1.f6038;
                bx2Var = yb2.f16689;
                if (vs1.m9748(mo4062.m7623()) != 1) {
                    ai0 ai0Var3 = bi0.f3274;
                    ai0Var = ai0Var3 != null ? ai0Var3 : null;
                    jk.m6318("Protobuf runtime is not correctly loaded.");
                }
                ih1Var = jh1.f7817;
            }
            m8609 = ql1.m8609(mo4062, pp1Var, fa1Var, bx2Var, ai0Var, ih1Var);
            xb2 xb2Var22 = (xb2) concurrentHashMap.putIfAbsent(cls, m8609);
            if (xb2Var22 == null) {
            }
        } else {
            jk.m6316("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        return null;
    }
}
