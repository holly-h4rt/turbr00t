package i;

import android.os.Parcel;
import com.aspsine.multithreaddownload.util.DomainPartLimit;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class qf implements uf, ge0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ DomainPartLimit f12293;

    public /* synthetic */ qf(DomainPartLimit domainPartLimit) {
        this.f12293 = domainPartLimit;
    }

    @Override // i.ge0
    /* renamed from: run */
    public void mo7149run() {
        mz m9257 = t80.m9252().m9257();
        String domain = this.f12293.getDomain();
        om2 om2Var = (om2) m9257.f9939;
        om2Var.getClass();
        if (d43.m4749(domain)) {
            return;
        }
        ((cz) om2Var.f10826).getWritableDatabase().execSQL("delete from domain_part_limit where domain = ?", new Object[]{domain});
        d43.m4513(true);
    }

    @Override // i.uf
    /* renamed from: ۦۖۨ */
    public void mo3793(Parcel parcel) {
        DomainPartLimit domainPartLimit = this.f12293;
        parcel.writeString(domainPartLimit.getDomain());
        parcel.writeInt(domainPartLimit.getNumberOfParts());
        parcel.writeInt(domainPartLimit.isUseForSubDomain() ? 1 : 0);
    }
}
