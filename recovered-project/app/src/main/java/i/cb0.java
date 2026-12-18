package i;

import acr.browser.lightning.view.FileNameView;
import android.text.Html;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.frostwire.jlibtorrent.TorrentInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import idm.internet.download.manager.Downloader;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class cb0 implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ TorrentInfo f3628;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ String f3629;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ eb0 f3630;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ String f3631;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ String[] f3632;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ long f3633;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ String f3634;

    public cb0(eb0 eb0Var, String str, String[] strArr, String str2, long j, TorrentInfo torrentInfo, String str3) {
        this.f3630 = eb0Var;
        this.f3631 = str;
        this.f3632 = strArr;
        this.f3634 = str2;
        this.f3633 = j;
        this.f3628 = torrentInfo;
        this.f3629 = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb;
        String string;
        String str = this.f3631;
        eb0 eb0Var = this.f3630;
        FileNameView fileNameView = eb0Var.f4971;
        TextView textView = eb0Var.f4969;
        AppCompatButton appCompatButton = eb0Var.f4974;
        AppCompatButton appCompatButton2 = eb0Var.f4973;
        MaterialEditText materialEditText = eb0Var.f4961;
        mi1 mi1Var = eb0Var.f4965;
        TextView textView2 = eb0Var.f4968;
        List list = eb0Var.f4963;
        Downloader downloader = eb0Var.O;
        DownloadInfo downloadInfo = eb0Var.f4964;
        try {
            if (mi1Var.isShowing()) {
                downloadInfo.resetDynamicData(true, false);
                materialEditText.setEnabled(true);
                eb0Var.f4962.setEnabled(true);
                downloadInfo.setUri(str);
                materialEditText.setTextProgrammatically(str);
                downloadInfo.setTempTrackers(this.f3632);
                if (d43.m4749(downloadInfo.getTorrent().getHash())) {
                    downloadInfo.getTorrent().setHash(this.f3634);
                }
                downloadInfo.setConnectOk(true);
                downloadInfo.setAcceptRanges(true);
                long j = this.f3633;
                if (j > 0) {
                    downloadInfo.setLength(j);
                }
                downloadInfo.setResume(true);
                list.clear();
                TorrentInfo torrentInfo = this.f3628;
                if (torrentInfo == null || !torrentInfo.isValid()) {
                    appCompatButton2.setVisibility(8);
                    appCompatButton.setVisibility(8);
                    if (downloadInfo.getLength() > 0) {
                        sb = new StringBuilder();
                        sb.append(downloader.getString(R.string.size_1));
                        sb.append(": ");
                        sb.append(d43.m4674(downloadInfo.getLength(), false));
                        sb.append(" (");
                        sb.append(downloader.getString(R.string.n_bytes, downloadInfo.getLength() + ""));
                        string = ")";
                    } else {
                        sb = new StringBuilder();
                        sb.append(downloader.getString(R.string.size_1));
                        sb.append(": ");
                        string = downloader.getString(R.string.unknown);
                    }
                    sb.append(string);
                    textView.setText(sb.toString());
                } else {
                    appCompatButton2.setVisibility(0);
                    appCompatButton.setVisibility(0);
                    textView.setText(Html.fromHtml(downloader.getString(R.string.files) + ": <b>" + torrentInfo.numFiles() + "/" + torrentInfo.numFiles() + "</b><br />" + downloader.getString(R.string.size_1) + ": <b>" + d43.m4673(torrentInfo.totalSize(), null, 1, false, false) + "/" + d43.m4673(torrentInfo.totalSize(), null, 1, false, false) + "</b>"));
                    downloadInfo.getTorrent().setFilesFromTorrentInfo(torrentInfo);
                    downloadInfo.getTorrent().setTrackers(torrentInfo.trackers());
                }
                eb0Var.f4967.setVisibility(8);
                textView2.setText("");
                textView2.setTag("");
                textView2.setVisibility(8);
                fileNameView.setEnabled(false);
                fileNameView.setFileName(this.f3629);
                View view = eb0Var.f4972;
                View view2 = eb0Var.f4970;
                ThreadInfo threadInfo = list.size() > 0 ? (ThreadInfo) list.get(0) : null;
                int i2 = Downloader.f17708;
                downloader.m10704(view, view2, downloadInfo, threadInfo);
                mi1Var.m7278(downloader.getString(R.string.start));
                mi1Var.m7277(downloader.getString(R.string.add));
            }
        } catch (Throwable unused) {
        }
    }
}
