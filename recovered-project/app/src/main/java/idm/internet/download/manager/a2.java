package idm.internet.download.manager;

import com.aspsine.multithreaddownload.DownloadInfo;
import i.li1;
import i.m30;
import i.mi1;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class a2 implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f18051;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ b2 f18052;

    public a2(b2 b2Var, DownloadInfo downloadInfo) {
        this.f18052 = b2Var;
        this.f18051 = downloadInfo;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        new z1(this, this.f18052.f18083.f18153.getActivity()).execute();
    }
}
