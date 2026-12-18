package i;

import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ck0 implements Iterator, t61 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ cd2 f3753;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3754;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Iterator f3755;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Object f3756;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f3757;

    public ck0(dk0 dk0Var) {
        this.f3754 = 0;
        this.f3753 = dk0Var;
        this.f3755 = dk0Var.f4509.iterator();
        this.f3757 = -1;
    }

    public ck0(el0 el0Var) {
        this.f3754 = 1;
        this.f3753 = el0Var;
        this.f3755 = el0Var.f5078.iterator();
    }

    public ck0(v20 v20Var) {
        this.f3754 = 2;
        this.f3753 = v20Var;
        this.f3755 = ((cd2) v20Var.f14959).iterator();
        this.f3757 = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i2 = this.f3754;
        int i3 = this.f3757;
        if (i2 == 0) {
            if (i3 == -1) {
                m4006();
            }
            if (this.f3757 != 1) {
                return false;
            }
        } else if (i2 != 1) {
            if (i3 == -1) {
                m4005();
            }
            if (this.f3757 != 1) {
                return false;
            }
        } else if (i3 != 1) {
            if (i3 != 2) {
                return m4007();
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0038, code lost:
    
        r0 = r5.f3756;
        r5.f3756 = null;
        r5.f3757 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:?, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0036, code lost:
    
        if (r5.f3757 != 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0012, code lost:
    
        if (r5.f3757 != 0) goto L21;
     */
    @Override // java.util.Iterator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object next() {
        int i2 = this.f3754;
        int i3 = this.f3757;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i3 == -1) {
                    m4005();
                }
            } else if (i3 != 2 && (i3 != 0 || m4007())) {
                this.f3757 = 0;
                Iterator it = (Iterator) this.f3756;
                it.getClass();
                return it.next();
            }
            jw0.m6360();
            return null;
        }
        if (i3 == -1) {
            m4006();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i2 = this.f3754;
        if (i2 == 0) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
        if (i2 == 1) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public void m4005() {
        Iterator it = this.f3755;
        if (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) ((mq0) ((v20) this.f3753).f14961).invoke(next)).booleanValue()) {
                this.f3757 = 1;
                this.f3756 = next;
                return;
            }
        }
        this.f3757 = 0;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public void m4006() {
        int i2;
        dk0 dk0Var = (dk0) this.f3753;
        while (true) {
            Iterator it = this.f3755;
            if (!it.hasNext()) {
                i2 = 0;
                break;
            }
            Object next = it.next();
            if (((Boolean) dk0Var.f4510.invoke(next)).booleanValue() == dk0Var.f4508) {
                this.f3756 = next;
                i2 = 1;
                break;
            }
        }
        this.f3757 = i2;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public boolean m4007() {
        Iterator it;
        Iterator it2 = (Iterator) this.f3756;
        if (it2 == null || !it2.hasNext()) {
            do {
                Iterator it3 = this.f3755;
                if (!it3.hasNext()) {
                    this.f3757 = 2;
                    this.f3756 = null;
                    return false;
                }
                Object next = it3.next();
                el0 el0Var = (el0) this.f3753;
                it = (Iterator) el0Var.f5079.invoke(el0Var.f5077.invoke(next));
            } while (!it.hasNext());
            this.f3756 = it;
        }
        this.f3757 = 1;
        return true;
    }
}
