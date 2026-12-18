package idm.internet.download.manager;

import com.aspsine.multithreaddownload.DownloadInfo;
import i.li1;
import i.m30;
import i.mi1;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class y1 implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f18361;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ b2 f18362;

    public y1(b2 b2Var, DownloadInfo downloadInfo) {
        this.f18362 = b2Var;
        this.f18361 = downloadInfo;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        new x1(this, this.f18362.f18083.f18153.getActivity()).execute();
    }
}
