package i;

import java.lang.reflect.Method;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class gx2 extends kx2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Method f6381;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f6382;

    public gx2(Method method, Object obj) {
        this.f6381 = method;
        this.f6382 = obj;
    }

    @Override // i.kx2
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Object mo5705(Class cls) {
        String m7577 = nw.m7577(cls);
        if (m7577 == null) {
            return this.f6381.invoke(this.f6382, cls);
        }
        jk.m6315("UnsafeAllocator is used for non-instantiable type: ".concat(m7577));
        return null;
    }
}
