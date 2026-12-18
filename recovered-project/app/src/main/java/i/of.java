package i;

import android.os.Parcel;
import com.aspsine.multithreaddownload.util.Credential;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class of implements uf, ge0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ Credential f10693;

    public /* synthetic */ of(Credential credential) {
        this.f10693 = credential;
    }

    @Override // i.ge0
    /* renamed from: run */
    public void mo7149run() {
        mz m9257 = t80.m9252().m9257();
        String domain = this.f10693.getDomain();
        om2 om2Var = (om2) m9257.f9939;
        om2Var.getClass();
        if (d43.m4749(domain)) {
            return;
        }
        ((cz) om2Var.f10826).getWritableDatabase().execSQL("delete from credentials where lower(domain) = ?", new Object[]{domain});
        d43.m4479(true);
    }

    @Override // i.uf
    /* renamed from: ۦۖۨ */
    public void mo3793(Parcel parcel) {
        Credential credential = this.f10693;
        parcel.writeString(credential.getDomain());
        parcel.writeString(credential.getUsername());
        parcel.writeString(credential.getPassword());
        parcel.writeInt(credential.isUse4SubDomain() ? 1 : 0);
    }
}
