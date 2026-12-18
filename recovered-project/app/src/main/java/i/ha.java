package i;

import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ha implements Iterable, t61 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6526;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Object f6527;

    public /* synthetic */ ha(Object obj, int i2) {
        this.f6526 = i2;
        this.f6527 = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Iterator a0Var;
        int i2 = this.f6526;
        Object obj = this.f6527;
        if (i2 == 0) {
            Object[] objArr = (Object[]) obj;
            objArr.getClass();
            a0Var = new a0(objArr);
        } else {
            if (i2 != 1) {
                return ((cd2) obj).iterator();
            }
            a0Var = new yc0((Iterator) ((lq0) obj).invoke());
        }
        return a0Var;
    }
}
