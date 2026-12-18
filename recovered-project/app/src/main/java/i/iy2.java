package i;

import com.aspsine.multithreaddownload.StringPair;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class iy2 implements n9 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ lz2 f7459;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f7460;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ dz2 f7461;

    public /* synthetic */ iy2(lz2 lz2Var, dz2 dz2Var, int i2) {
        this.f7460 = i2;
        this.f7459 = lz2Var;
        this.f7461 = dz2Var;
    }

    @Override // i.n9
    /* renamed from: ۦۖ۫ */
    public final void mo1159(Object obj) {
        int i2 = this.f7460;
        lz2 lz2Var = this.f7459;
        dz2 dz2Var = this.f7461;
        if (i2 != 0) {
            lz2Var.m7103(dz2Var);
            return;
        }
        StringPair stringPair = (StringPair) obj;
        synchronized (lz2Var.f9238) {
            synchronized (dz2Var) {
                try {
                    dz2Var.f4751 = false;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (stringPair == null || lz2Var.f9250 || !(lz2Var.f9263 == dz2Var || lz2Var.f9267 == dz2Var)) {
                return;
            }
            dz2Var.m4984(stringPair);
            lz2Var.m7096(dz2Var);
        }
    }
}
