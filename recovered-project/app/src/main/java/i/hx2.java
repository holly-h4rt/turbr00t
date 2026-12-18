package i;

import java.lang.reflect.Method;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hx2 extends kx2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Method f6911;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ int f6912;

    public hx2(int i2, Method method) {
        this.f6911 = method;
        this.f6912 = i2;
    }

    @Override // i.kx2
    /* renamed from: ۦۖ۫ */
    public final Object mo5705(Class cls) {
        String m7577 = nw.m7577(cls);
        if (m7577 == null) {
            return this.f6911.invoke(null, cls, Integer.valueOf(this.f6912));
        }
        jk.m6315("UnsafeAllocator is used for non-instantiable type: ".concat(m7577));
        return null;
    }
}
