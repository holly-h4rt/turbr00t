package i;

import android.os.Handler;
import android.view.View;
import android.widget.TextView;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.Downloader;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class db0 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f4314 = 1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Object f4315;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Object f4316;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Object f4317;

    public /* synthetic */ db0() {
    }

    public db0(eb0 eb0Var, String str, String str2) {
        this.f4316 = eb0Var;
        this.f4315 = str;
        this.f4317 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = null;
        if (this.f4314 != 0) {
            try {
                obj = ((pn0) this.f4315).call();
            } catch (Exception unused) {
            }
            ((Handler) this.f4316).post(new xq0(13, (qn0) this.f4317, obj));
            return;
        }
        eb0 eb0Var = (eb0) this.f4316;
        List list = eb0Var.f4963;
        mi1 mi1Var = eb0Var.f4965;
        TextView textView = eb0Var.f4968;
        DownloadInfo downloadInfo = eb0Var.f4964;
        Downloader downloader = eb0Var.O;
        try {
            if (mi1Var.isShowing()) {
                eb0Var.f4961.setEnabled(true);
                eb0Var.f4962.setEnabled(true);
                if (d43.m4749(downloadInfo.getTorrent().getHash())) {
                    downloadInfo.getTorrent().setHash((String) this.f4315);
                }
                eb0Var.f4967.setVisibility(8);
                textView.setText(downloader.getString(R.string.title_error) + ": " + ((String) this.f4317));
                textView.setTag("");
                eb0Var.f4973.setVisibility(8);
                eb0Var.f4974.setVisibility(8);
                textView.setVisibility(0);
                View view = eb0Var.f4972;
                View view2 = eb0Var.f4970;
                ThreadInfo threadInfo = list.size() > 0 ? (ThreadInfo) list.get(0) : null;
                int i2 = Downloader.f17708;
                downloader.m10704(view, view2, downloadInfo, threadInfo);
                mi1Var.m7278(downloader.getString(R.string.connect));
                mi1Var.m7277(downloader.getString(R.string.add));
            }
        } catch (Throwable unused2) {
        }
    }
}
