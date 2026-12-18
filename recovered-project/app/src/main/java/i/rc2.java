package i;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class rc2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final int f12868;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final pc2 f12869 = new pc2(new byte[0], 0, 0, false);

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final AtomicReference[] f12870;

    static {
        int highestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() << 1) - 1);
        f12868 = highestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[highestOneBit];
        for (int i2 = 0; i2 < highestOneBit; i2++) {
            atomicReferenceArr[i2] = new AtomicReference();
        }
        f12870 = atomicReferenceArr;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final pc2 m8822() {
        AtomicReference atomicReference = f12870[(int) (Thread.currentThread().getId() & (f12868 - 1))];
        pc2 pc2Var = f12869;
        pc2 pc2Var2 = (pc2) atomicReference.getAndSet(pc2Var);
        if (pc2Var2 == pc2Var) {
            return new pc2();
        }
        if (pc2Var2 == null) {
            atomicReference.set(null);
            return new pc2();
        }
        atomicReference.set(pc2Var2.f11634);
        pc2Var2.f11634 = null;
        pc2Var2.f11639 = 0;
        return pc2Var2;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final void m8823(pc2 pc2Var) {
        pc2Var.getClass();
        if (pc2Var.f11634 != null || pc2Var.f11636 != null) {
            jk.m6316("Failed requirement.");
            return;
        }
        if (pc2Var.f11635) {
            return;
        }
        AtomicReference atomicReference = f12870[(int) (Thread.currentThread().getId() & (f12868 - 1))];
        pc2 pc2Var2 = f12869;
        pc2 pc2Var3 = (pc2) atomicReference.getAndSet(pc2Var2);
        if (pc2Var3 != pc2Var2) {
            int i2 = pc2Var3 != null ? pc2Var3.f11639 : 0;
            if (i2 >= 65536) {
                atomicReference.set(pc2Var3);
                return;
            }
            pc2Var.f11634 = pc2Var3;
            pc2Var.f11637 = 0;
            pc2Var.f11639 = i2 + 8192;
            atomicReference.set(pc2Var);
        }
    }
}
