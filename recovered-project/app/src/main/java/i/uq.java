package i;

import java.lang.reflect.Method;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class uq {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Method f14807;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f14808;

    public uq(int i2, Method method) {
        this.f14808 = i2;
        this.f14807 = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof uq) {
                uq uqVar = (uq) obj;
                if (this.f14808 != uqVar.f14808 || !this.f14807.getName().equals(uqVar.f14807.getName())) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f14807.getName().hashCode() + (this.f14808 * 31);
    }
}
