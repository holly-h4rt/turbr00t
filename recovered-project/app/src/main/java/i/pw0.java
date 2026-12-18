package i;

import java.io.IOException;
import java.util.ArrayDeque;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class pw0 implements zf2 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public long f11866;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final ArrayDeque f11867;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean f11868;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f11869;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final hw0 f11870;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public long f11871;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final iu2 f11872;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final ow0 f11873;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public vg0 f11874;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final ow0 f11875;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public IOException f11876;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final nw0 f11877;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final mw0 f11878;

    public pw0(int i2, hw0 hw0Var, boolean z, boolean z2, it0 it0Var) {
        hw0Var.getClass();
        this.f11869 = i2;
        this.f11870 = hw0Var;
        this.f11872 = new iu2(i2);
        this.f11866 = hw0Var.f6882.m9479();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f11867 = arrayDeque;
        this.f11877 = new nw0(this, hw0Var.f6890.m9479(), z2);
        this.f11878 = new mw0(this, z);
        this.f11875 = new ow0(this);
        this.f11873 = new ow0(this);
        boolean m8267 = m8267();
        if (it0Var == null) {
            if (m8267) {
                return;
            }
            jk.m6318("remotely-initiated streams should have headers");
            throw null;
        }
        if (m8267) {
            jk.m6318("locally-initiated streams shouldn't have headers yet");
            throw null;
        }
        arrayDeque.add(it0Var);
    }

    @Override // i.zf2
    public final fg2 getSource() {
        return this.f11877;
    }

    @Override // i.zf2
    /* renamed from: ۦۖۜ */
    public final nf2 mo8085() {
        return this.f11878;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m8263(vg0 vg0Var) {
        if (m8265(vg0Var, null)) {
            this.f11870.m5953(this.f11869, vg0Var);
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final vg0 m8264() {
        vg0 vg0Var;
        synchronized (this) {
            vg0Var = this.f11874;
        }
        return vg0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
    
        if (r1.f11878.f9862 == false) goto L10;
     */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m8265(vg0 vg0Var, IOException iOException) {
        String str = ve3.f15212;
        synchronized (this) {
            if (m8264() == null) {
                this.f11874 = vg0Var;
                this.f11876 = iOException;
                notifyAll();
                if (this.f11877.f10400) {
                }
                this.f11870.m5947(this.f11869);
                return true;
            }
            return false;
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m8266(it0 it0Var, boolean z) {
        boolean m8268;
        it0Var.getClass();
        String str = ve3.f15212;
        synchronized (this) {
            if (this.f11868 && it0Var.m6156(":status") == null && it0Var.m6156(":method") == null) {
                this.f11877.getClass();
            } else {
                this.f11868 = true;
                this.f11867.add(it0Var);
            }
            if (z) {
                this.f11877.f10400 = true;
            }
            m8268 = m8268();
            notifyAll();
        }
        if (m8268) {
            return;
        }
        this.f11870.m5947(this.f11869);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final boolean m8267() {
        boolean z = (this.f11869 & 1) == 1;
        this.f11870.getClass();
        return true == z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x001d, code lost:
    
        if (r2.f11868 == false) goto L15;
     */
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m8268() {
        synchronized (this) {
            if (m8264() == null) {
                nw0 nw0Var = this.f11877;
                if (nw0Var.f10400 || nw0Var.f10397) {
                    mw0 mw0Var = this.f11878;
                    if (mw0Var.f9862 || mw0Var.f9865) {
                    }
                }
                return true;
            }
            return false;
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m8269() {
        String str;
        mw0 mw0Var = this.f11878;
        if (mw0Var.f9865) {
            str = "stream closed";
        } else {
            if (!mw0Var.f9862) {
                if (m8264() != null) {
                    IOException iOException = this.f11876;
                    if (iOException != null) {
                        throw iOException;
                    }
                    vg0 m8264 = m8264();
                    m8264.getClass();
                    throw new ti2(m8264);
                }
                return;
            }
            str = "stream finished";
        }
        vk0.m9708(str);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m8270() {
        boolean z;
        boolean m8268;
        String str = ve3.f15212;
        synchronized (this) {
            nw0 nw0Var = this.f11877;
            if (!nw0Var.f10400 && nw0Var.f10397) {
                mw0 mw0Var = this.f11878;
                if (mw0Var.f9862 || mw0Var.f9865) {
                    z = true;
                    m8268 = m8268();
                }
            }
            z = false;
            m8268 = m8268();
        }
        if (z) {
            m8271(vg0.CANCEL, null);
        } else {
            if (m8268) {
                return;
            }
            this.f11870.m5947(this.f11869);
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m8271(vg0 vg0Var, IOException iOException) {
        if (m8265(vg0Var, iOException)) {
            hw0 hw0Var = this.f11870;
            hw0Var.getClass();
            hw0Var.f6885.m8714(this.f11869, vg0Var);
        }
    }
}
