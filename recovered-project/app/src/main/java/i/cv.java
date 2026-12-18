package i;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class cv implements cd2 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final AtomicReference f3892;

    public cv(cd2 cd2Var) {
        this.f3892 = new AtomicReference(cd2Var);
    }

    @Override // i.cd2
    public final Iterator iterator() {
        cd2 cd2Var = (cd2) this.f3892.getAndSet(null);
        if (cd2Var != null) {
            return cd2Var.iterator();
        }
        jk.m6318("This sequence can be consumed only once.");
        return null;
    }
}
