package i;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class tm2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f14195 = AtomicIntegerFieldUpdater.newUpdater(tm2.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public dh0[] f14196;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m9359(int i2, int i3) {
        dh0[] dh0VarArr = this.f14196;
        dh0VarArr.getClass();
        dh0 dh0Var = dh0VarArr[i3];
        dh0Var.getClass();
        dh0 dh0Var2 = dh0VarArr[i2];
        dh0Var2.getClass();
        dh0VarArr[i2] = dh0Var;
        dh0VarArr[i3] = dh0Var2;
        dh0Var.f4455 = i2;
        dh0Var2.f4455 = i3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x005f, code lost:
    
        if (r6.compareTo(r7) >= 0) goto L15;
     */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dh0 m9360(int i2) {
        Object[] objArr = this.f14196;
        objArr.getClass();
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f14195;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i2 < atomicIntegerFieldUpdater.get(this)) {
            m9359(i2, atomicIntegerFieldUpdater.get(this));
            int i3 = (i2 - 1) / 2;
            if (i2 > 0) {
                dh0 dh0Var = objArr[i2];
                dh0Var.getClass();
                Object obj = objArr[i3];
                obj.getClass();
                if (dh0Var.compareTo(obj) < 0) {
                    m9359(i2, i3);
                    m9362(i3);
                }
            }
            while (true) {
                int i4 = i2 << 1;
                int i5 = i4 + 1;
                if (i5 >= atomicIntegerFieldUpdater.get(this)) {
                    break;
                }
                Object[] objArr2 = this.f14196;
                objArr2.getClass();
                int i6 = i4 + 2;
                if (i6 < atomicIntegerFieldUpdater.get(this)) {
                    Comparable comparable = objArr2[i6];
                    comparable.getClass();
                    Object obj2 = objArr2[i5];
                    obj2.getClass();
                }
                i6 = i5;
                Comparable comparable2 = objArr2[i2];
                comparable2.getClass();
                Comparable comparable3 = objArr2[i6];
                comparable3.getClass();
                if (comparable2.compareTo(comparable3) <= 0) {
                    break;
                }
                m9359(i2, i6);
                i2 = i6;
            }
        }
        dh0 dh0Var2 = objArr[atomicIntegerFieldUpdater.get(this)];
        dh0Var2.getClass();
        dh0Var2.m4833(null);
        dh0Var2.f4455 = -1;
        objArr[atomicIntegerFieldUpdater.get(this)] = null;
        return dh0Var2;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m9361(dh0 dh0Var) {
        dh0Var.m4833((eh0) this);
        dh0[] dh0VarArr = this.f14196;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f14195;
        if (dh0VarArr == null) {
            dh0VarArr = new dh0[4];
            this.f14196 = dh0VarArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= dh0VarArr.length) {
            dh0VarArr = (dh0[]) Arrays.copyOf(dh0VarArr, atomicIntegerFieldUpdater.get(this) << 1);
            this.f14196 = dh0VarArr;
        }
        int i2 = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i2 + 1);
        dh0VarArr[i2] = dh0Var;
        dh0Var.f4455 = i2;
        m9362(i2);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m9362(int i2) {
        while (i2 > 0) {
            dh0[] dh0VarArr = this.f14196;
            dh0VarArr.getClass();
            int i3 = (i2 - 1) / 2;
            dh0 dh0Var = dh0VarArr[i3];
            dh0Var.getClass();
            dh0 dh0Var2 = dh0VarArr[i2];
            dh0Var2.getClass();
            if (dh0Var.compareTo(dh0Var2) <= 0) {
                return;
            }
            m9359(i2, i3);
            i2 = i3;
        }
    }
}
