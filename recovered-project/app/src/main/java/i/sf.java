package i;

import android.os.Parcel;
import com.aspsine.multithreaddownload.util.WebsiteLimit;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class sf implements uf, ge0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ WebsiteLimit f13464;

    public /* synthetic */ sf(WebsiteLimit websiteLimit) {
        this.f13464 = websiteLimit;
    }

    @Override // i.ge0
    /* renamed from: run */
    public void mo7149run() {
        mz m9257 = t80.m9252().m9257();
        String domain = this.f13464.getDomain();
        om2 om2Var = (om2) m9257.f9939;
        om2Var.getClass();
        if (d43.m4749(domain)) {
            return;
        }
        ((cz) om2Var.f10826).getWritableDatabase().execSQL("delete from website_download_limit where lower(domain) = ?", new Object[]{domain});
        d43.m4685(true);
    }

    @Override // i.uf
    /* renamed from: ۦۖۨ */
    public void mo3793(Parcel parcel) {
        WebsiteLimit websiteLimit = this.f13464;
        parcel.writeString(websiteLimit.getDomain());
        parcel.writeInt(websiteLimit.getLimit());
        parcel.writeInt(websiteLimit.isDownloadLink() ? 1 : 0);
        parcel.writeInt(websiteLimit.isRefererLink() ? 1 : 0);
    }
}
