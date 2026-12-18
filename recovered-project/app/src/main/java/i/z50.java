package i;

import acr.browser.lightning.view.DismissListener;
import android.app.Activity;
import android.content.DialogInterface;
import android.text.Html;
import android.view.View;
import android.webkit.WebView;
import android.widget.TextView;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.TorrentFile;
import com.frostwire.jlibtorrent.Priority;
import com.turbr00t.idm.R;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class z50 extends DismissListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f17150;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f17151;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f17152;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ View f17153;

    public /* synthetic */ z50(Object obj, View view, Object obj2, int i2) {
        this.f17150 = i2;
        this.f17151 = obj;
        this.f17153 = view;
        this.f17152 = obj2;
    }

    @Override // acr.browser.lightning.view.DismissListener
    public final void onDialogDismiss(DialogInterface dialogInterface) {
        int i2 = this.f17150;
        View view = this.f17153;
        Object obj = this.f17151;
        Object obj2 = this.f17152;
        if (i2 == 0) {
            WebView webView = (WebView) view;
            try {
                xm xmVar = (xm) ((AtomicReference) obj).getAndSet(null);
                if (xmVar != null) {
                    xmVar.cancel();
                }
            } catch (Throwable unused) {
            }
            try {
                webView.stopLoading();
                webView.onPause();
                webView.clearHistory();
                webView.setVisibility(8);
                webView.removeAllViews();
                webView.destroyDrawingCache();
                webView.destroy();
            } catch (Throwable unused2) {
            }
            Runnable runnable = (Runnable) obj2;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        Activity activity = (Activity) obj2;
        DownloadInfo downloadInfo = (DownloadInfo) obj;
        long j = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < downloadInfo.getTorrent().getFiles().length; i4++) {
            TorrentFile torrentFile = downloadInfo.getTorrent().getFiles()[i4];
            if (torrentFile.getPriority() != Priority.IGNORE) {
                i3++;
                j = torrentFile.getSize() + j;
            }
        }
        downloadInfo.getTorrent().resetFolderView();
        ((TextView) view).setText(Html.fromHtml(activity.getString(R.string.files) + ": <b>" + i3 + "/" + downloadInfo.getTorrent().getFiles().length + "</b><br />" + activity.getString(R.string.size_1) + ": <b>" + d43.m4673(j, null, 1, false, false) + "/" + d43.m4673(downloadInfo.getLength(), null, 1, false, false) + "</b>"));
    }
}
