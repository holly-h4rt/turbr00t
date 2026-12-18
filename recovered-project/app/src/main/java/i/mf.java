package i;

import android.os.Parcel;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class mf implements uf, kj0, ix0, rg2, bc {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f9595;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ String f9596;

    public /* synthetic */ mf(String str, int i2) {
        this.f9595 = i2;
        this.f9596 = str;
    }

    @Override // i.bc
    /* renamed from: ۦۖۡ */
    public ma mo3539(f72 f72Var, v52 v52Var) {
        ma maVar = v52Var.f15010;
        maVar.getClass();
        if (((it0) maVar.f9497).m6156("Proxy-Authorization") != null) {
            return null;
        }
        y42 m7198 = maVar.m7198();
        m7198.m10032("Proxy-Authorization", this.f9596);
        return new ma(m7198);
    }

    @Override // i.ix0
    /* renamed from: ۦۖۢ */
    public boolean mo5931(String str) {
        return this.f9596.equalsIgnoreCase(str);
    }

    @Override // i.uf
    /* renamed from: ۦۖۨ */
    public void mo3793(Parcel parcel) {
        parcel.writeString(this.f9596);
    }

    @Override // i.rg2
    /* renamed from: ۦۖ۫ */
    public Iterator mo6761(ct ctVar, CharSequence charSequence) {
        return new pg2(ctVar, charSequence, this.f9596, 1);
    }

    @Override // i.kj0
    /* renamed from: ۦۖ۬ */
    public boolean mo3795(lx0 lx0Var) {
        return lx0Var.f9191.getName().startsWith(this.f9596);
    }
}
