package i;

import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ia implements cd2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f7117;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f7118;

    public /* synthetic */ ia(Object obj, int i2) {
        this.f7118 = i2;
        this.f7117 = obj;
    }

    @Override // i.cd2
    public final Iterator iterator() {
        int i2 = this.f7118;
        Object obj = this.f7117;
        return i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? new s91((String) obj) : new fd2(obj) : (Iterator) obj : ((Iterable) obj).iterator() : new a0((Object[]) obj);
    }
}
