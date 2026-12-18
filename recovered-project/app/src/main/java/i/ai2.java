package i;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ai2 extends v0 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final AtomicReference f2742 = new AtomicReference(null);

    @Override // i.v0
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final bx[] mo3501(u0 u0Var) {
        this.f2742.set(null);
        return gi.f6195;
    }

    @Override // i.v0
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean mo3502(u0 u0Var) {
        AtomicReference atomicReference = this.f2742;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(uv2.f14891);
        return true;
    }
}
