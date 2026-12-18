package idm.internet.download.manager;

import com.aspsine.multithreaddownload.DownloadInfo;
import i.li1;
import i.m30;
import i.mi1;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class v1 implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f18332;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity.a f18333;

    public v1(MainActivity.a aVar, DownloadInfo downloadInfo) {
        this.f18333 = aVar;
        this.f18332 = downloadInfo;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        new u1(this, this.f18333.getActivity(), mi1Var).execute();
    }
}
