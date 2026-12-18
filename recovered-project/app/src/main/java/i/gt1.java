package i;

import java.util.Collection;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class gt1 implements rq {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Class f6301;

    public gt1(Class cls) {
        cls.getClass();
        this.f6301 = cls;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gt1) {
            if (y21.m9980(this.f6301, ((gt1) obj).f6301)) {
                return true;
            }
        }
        return false;
    }

    @Override // i.rq
    public final Class getJClass() {
        return this.f6301;
    }

    @Override // kotlin.reflect.KDeclarationContainer
    public final Collection getMembers() {
        throw new zx();
    }

    public final int hashCode() {
        return this.f6301.hashCode();
    }

    public final String toString() {
        return this.f6301.toString() + " (Kotlin reflection is not available)";
    }
}
