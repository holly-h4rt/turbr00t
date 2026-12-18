package i;

import java.io.Serializable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class h11 implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Object[] f6414;

    public h11(Object[] objArr) {
        this.f6414 = objArr;
    }

    public Object readResolve() {
        g11 g11Var = j11.f7510;
        Object[] objArr = this.f6414;
        return objArr.length == 0 ? o42.f10534 : j11.m6184((Object[]) objArr.clone());
    }
}
