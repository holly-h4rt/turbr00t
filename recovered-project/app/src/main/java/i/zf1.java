package i;

import com.aspsine.multithreaddownload.DownloadInfo;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class zf1 implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f17302;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity.a f17303;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f17304;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ boolean f17305;

    public /* synthetic */ zf1(MainActivity.a aVar, boolean z, DownloadInfo downloadInfo, int i2) {
        this.f17302 = i2;
        this.f17303 = aVar;
        this.f17305 = z;
        this.f17304 = downloadInfo;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        xg0 k0Var;
        int i2 = this.f17302;
        DownloadInfo downloadInfo = this.f17304;
        boolean z = this.f17305;
        MainActivity.a aVar = this.f17303;
        if (i2 == 0) {
            k0Var = new idm.internet.download.manager.k0(aVar, (MainActivity) aVar.getActivity(), z, downloadInfo);
        } else {
            if (i2 != 1) {
                try {
                    if (z) {
                        d43.m4297(aVar.getActivity(), downloadInfo);
                    } else {
                        mi1Var.dismiss();
                    }
                    return;
                } catch (Exception e) {
                    d43.m4315(aVar.getActivity(), e.getMessage(), 1);
                    return;
                }
            }
            k0Var = new idm.internet.download.manager.l0(aVar, (MainActivity) aVar.getActivity(), z, downloadInfo);
        }
        k0Var.execute();
    }
}
