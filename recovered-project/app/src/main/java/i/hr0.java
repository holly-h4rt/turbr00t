package i;

import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hr0 implements Iterator, t61 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6818;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f6819;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ cd2 f6820;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Object f6821;

    public hr0(v20 v20Var) {
        this.f6818 = 1;
        this.f6820 = v20Var;
        this.f6821 = new ck0((el0) v20Var.f14959);
    }

    public hr0(v20 v20Var, byte b) {
        this.f6818 = 0;
        this.f6820 = v20Var;
        this.f6819 = -2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f6818 != 0) {
            return ((Iterator) this.f6821).hasNext();
        }
        if (this.f6819 < 0) {
            m5921();
        }
        return this.f6819 == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f6818 != 0) {
            oq0 oq0Var = (oq0) ((v20) this.f6820).f14961;
            int i2 = this.f6819;
            this.f6819 = i2 + 1;
            if (i2 >= 0) {
                return oq0Var.invoke(Integer.valueOf(i2), ((Iterator) this.f6821).next());
            }
            mr.m7317();
            throw null;
        }
        if (this.f6819 < 0) {
            m5921();
        }
        if (this.f6819 == 0) {
            jw0.m6360();
            return null;
        }
        Object obj = this.f6821;
        obj.getClass();
        this.f6819 = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.f6818 == 0) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public void m5921() {
        Object invoke;
        int i2 = this.f6819;
        v20 v20Var = (v20) this.f6820;
        if (i2 == -2) {
            invoke = ((lq0) v20Var.f14959).invoke();
        } else {
            mq0 mq0Var = (mq0) v20Var.f14961;
            Object obj = this.f6821;
            obj.getClass();
            invoke = mq0Var.invoke(obj);
        }
        this.f6821 = invoke;
        this.f6819 = invoke == null ? 0 : 1;
    }
}
