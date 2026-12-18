package i;

import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.Torrent;
import com.frostwire.jlibtorrent.TorrentInfo;
import idm.internet.download.manager.DownloadService;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class i90 extends aj0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ v90 f7096;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ DownloadService f7097;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ boolean f7098;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f7099;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ boolean f7100;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i90(DownloadService downloadService, boolean z, boolean z2, DownloadInfo downloadInfo, v90 v90Var) {
        super(0);
        this.f7097 = downloadService;
        this.f7098 = z;
        this.f7100 = z2;
        this.f7099 = downloadInfo;
        this.f7096 = v90Var;
    }

    @Override // i.aj0
    /* renamed from: ۦۖ۬ */
    public final void mo3510(String str, String str2, TorrentInfo torrentInfo, String str3, long j, String[] strArr, int i2, String str4) {
        p7 m8078;
        g90 g90Var;
        boolean z = this.f7100;
        boolean z2 = this.f7098;
        if (i2 == 1) {
            int i3 = 0;
            if (!d43.m4749(str2) && t80.m9252().m9257().m7418(str2)) {
                p7.m8078().m8117(new f90(this, z2, z, i3));
                return;
            }
            DownloadInfo downloadInfo = this.f7099;
            downloadInfo.setUri(str);
            downloadInfo.setName(str3);
            downloadInfo.setLength(j);
            downloadInfo.getTorrent().setHash(str2);
            downloadInfo.setType(8);
            Torrent torrent = downloadInfo.getTorrent();
            DownloadService downloadService = this.f7097;
            torrent.setSequential(d43.m4567(downloadService.getApplicationContext()).f11080);
            downloadInfo.setDir(d43.m4505(downloadService.getApplicationContext(), d43.m4567(downloadService.getApplicationContext()).m7897(), 8, false));
            t80.m9252().m9257().m7414(downloadInfo, z2);
            if (d43.m4567(downloadService.getApplicationContext()).f11013) {
                z4 z4Var = new z4(26, this, downloadInfo);
                kr2 kr2Var = DownloadService.f17625;
                downloadService.m10655(this.f7096, z4Var);
            } else {
                kr2 kr2Var2 = DownloadService.f17625;
                downloadService.m10657(downloadInfo);
            }
            m8078 = p7.m8078();
            g90Var = new g90(this, z2, z, downloadInfo, 0);
        } else {
            m8078 = p7.m8078();
            g90Var = new g90(this, z2, z, str4, 1);
        }
        m8078.m8117(g90Var);
    }
}
