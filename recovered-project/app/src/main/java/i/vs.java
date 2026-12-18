package i;

import java.io.Serializable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vs implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final kx[] f15419;

    public vs(kx[] kxVarArr) {
        this.f15419 = kxVarArr;
    }

    private final Object readResolve() {
        kx[] kxVarArr = this.f15419;
        kx kxVar = vf0.f15229;
        for (kx kxVar2 : kxVarArr) {
            kxVar = kxVar.mo5989(kxVar2);
        }
        return kxVar;
    }
}
