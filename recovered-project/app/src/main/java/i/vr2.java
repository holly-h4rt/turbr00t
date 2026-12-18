package i;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.TorrentFile;
import com.frostwire.jlibtorrent.Priority;
import idm.internet.download.manager.DownloadService;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vr2 extends kr0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ long f15413;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ wr2 f15414;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public String f15415;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f15416;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Context f15417;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ boolean f15418;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vr2(wr2 wr2Var, FragmentActivity fragmentActivity, DownloadInfo downloadInfo, boolean z, Context context, long j) {
        super(fragmentActivity);
        this.f15414 = wr2Var;
        this.f15416 = downloadInfo;
        this.f15418 = z;
        this.f15417 = context;
        this.f15413 = j;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        TorrentFile torrentFile;
        DownloadInfo downloadInfo = this.f15416;
        downloadInfo.getTorrent().setSequential(this.f15418);
        wr2 wr2Var = this.f15414;
        ur2 ur2Var = wr2Var.f15885;
        if (ur2Var.f14833) {
            Collection<TorrentFile> filesForFolderView = downloadInfo.getTorrent().getFilesForFolderView(wr2Var.f15889);
            Map<String, TorrentFile> fileMap = downloadInfo.getTorrent().getFileMap();
            for (TorrentFile torrentFile2 : filesForFolderView) {
                try {
                    TorrentFile torrentFile3 = fileMap.get(torrentFile2.getFullpath());
                    if (torrentFile3 != null) {
                        torrentFile3.setPriority(torrentFile2.isSelected() ? torrentFile2.getPriority() == Priority.IGNORE ? Priority.NORMAL : torrentFile2.getPriority() : Priority.IGNORE);
                    }
                } catch (Throwable unused) {
                }
            }
            fileMap.clear();
        } else {
            List<TorrentFile> m9536 = ur2Var.m9536();
            Map<String, TorrentFile> fileMap2 = downloadInfo.getTorrent().getFileMap();
            for (TorrentFile torrentFile4 : m9536) {
                try {
                    if (torrentFile4.getIndex() >= 0 && (torrentFile = fileMap2.get(torrentFile4.getFullpath())) != null) {
                        torrentFile.setPriority(torrentFile4.isSelected() ? torrentFile4.getPriority() == Priority.IGNORE ? Priority.NORMAL : torrentFile4.getPriority() : Priority.IGNORE);
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        this.f15415 = downloadInfo.getTorrent().getFilePrioritiesText();
        return null;
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r5) {
        super.onPostExecute(r5);
        String uuid = this.f15416.getUUID();
        String str = this.f15415;
        kr2 kr2Var = DownloadService.f17625;
        DownloadService.m10576(uuid, new Intent().putExtra("torrent_file_priorities", str).putExtra("torrent_sequential", this.f15418).putExtra("torrent_edit", this.f15413), this.f15417);
    }
}
