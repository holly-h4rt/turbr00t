package i;

import java.lang.reflect.Method;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ix2 extends kx2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Method f7455;

    public ix2(Method method) {
        this.f7455 = method;
    }

    @Override // i.kx2
    /* renamed from: ۦۖ۫ */
    public final Object mo5705(Class cls) {
        String m7577 = nw.m7577(cls);
        if (m7577 == null) {
            return this.f7455.invoke(null, cls, Object.class);
        }
        jk.m6315("UnsafeAllocator is used for non-instantiable type: ".concat(m7577));
        return null;
    }
}
