package i;

import android.content.Context;
import android.content.Intent;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import idm.internet.download.manager.Downloader;
import java.util.ArrayList;
import java.util.Collections;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hb0 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6555;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ q80 f6556;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ ib0 f6557;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ long f6558;

    public hb0(ib0 ib0Var, int i2, q80 q80Var, long j) {
        this.f6557 = ib0Var;
        this.f6555 = i2;
        this.f6556 = q80Var;
        this.f6558 = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x01e4 A[Catch: all -> 0x0225, TryCatch #0 {all -> 0x0225, blocks: (B:3:0x0002, B:5:0x000c, B:7:0x0014, B:9:0x001c, B:11:0x0034, B:13:0x004c, B:14:0x0051, B:16:0x0054, B:18:0x0064, B:21:0x00b5, B:24:0x00e2, B:26:0x00ec, B:28:0x00f1, B:29:0x01bc, B:31:0x01e4, B:32:0x01f0, B:36:0x020d, B:38:0x021e, B:41:0x0153, B:42:0x01b5, B:43:0x0183), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01ef  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i2;
        try {
            if (this.f6557.f7166.isShowing()) {
                if (this.f6555 == 117) {
                    if (this.f6557.f7190.f17709) {
                        this.f6557.f7190.f17709 = false;
                        if (d43.m4567(this.f6557.f7190.getApplicationContext()).m7982(true)) {
                            Context applicationContext = this.f6557.f7190.getApplicationContext();
                            ox0 m4567 = d43.m4567(this.f6557.f7190.getApplicationContext());
                            d43.m4535(applicationContext, m4567.f11006 ? m4567.f10999 : 0L);
                        }
                    }
                    if (d43.m4567(this.f6557.f7190.getApplicationContext()).f11015) {
                        this.f6557.f7190.startActivity(new Intent(this.f6557.f7190.getApplicationContext(), (Class<?>) rz0.m8960(this.f6557.f7190.getApplicationContext(), false)).putExtra("reordered", true).addFlags(268566528).putExtra("extra_called_from_within_app", true).putExtra("extra_download_info_list", new ArrayList(Collections.singletonList(this.f6557.f7165.clone(true)))));
                        this.f6557.f7166.dismiss();
                        return;
                    }
                }
                this.f6557.f7183.setEnabled(true);
                this.f6557.f7179.setEnabled(true);
                this.f6557.f7191.setVisibility(8);
                boolean m4272 = d43.m4272(this.f6555, R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu, R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, R.styleable.AppCompatTheme_textColorAlertDialogListItem, R.styleable.AppCompatTheme_windowActionBar, R.styleable.AppCompatTheme_windowFixedHeightMinor, R.styleable.AppCompatTheme_windowFixedWidthMajor, 127, 157);
                ib0 ib0Var = this.f6557;
                if (m4272) {
                    boolean isSecureUri = ib0Var.f7165.isSecureUri();
                    ib0 ib0Var2 = this.f6557;
                    TextView textView = ib0Var2.f7196;
                    Downloader downloader = ib0Var2.f7190;
                    if (!isSecureUri) {
                        String string = downloader.getString(com.turbr00t.idm.R.string.title_error);
                        q80 q80Var = this.f6556;
                        ib0 ib0Var3 = this.f6557;
                        textView.setText(Html.fromHtml(TextUtils.concat(string, ": ", d43.m4519(q80Var.m8371(ib0Var3.f7190, false, this.f6558, ib0Var3.f7165).trim(), ".").trim(), " (", this.f6557.f7190.getString(com.turbr00t.idm.R.string.tap_open_browser), ")").toString()));
                        this.f6557.f7196.setTag("-9999");
                        this.f6557.f7196.setVisibility(0);
                        this.f6557.f7187.setVisibility(8);
                        this.f6557.f7188.setVisibility(8);
                        ib0 ib0Var4 = this.f6557;
                        Downloader downloader2 = ib0Var4.f7190;
                        View view = ib0Var4.f7195;
                        View view2 = ib0Var4.f7189;
                        DownloadInfo downloadInfo = ib0Var4.f7165;
                        ThreadInfo threadInfo = ib0Var4.f7197.size() <= 0 ? (ThreadInfo) this.f6557.f7197.get(0) : null;
                        int i3 = Downloader.f17708;
                        downloader2.m10704(view, view2, downloadInfo, threadInfo);
                        ib0 ib0Var5 = this.f6557;
                        ib0Var5.f7166.m7278(ib0Var5.f7190.getString(com.turbr00t.idm.R.string.connect));
                        i2 = this.f6555;
                        if (i2 != 117 || i2 == 127) {
                            this.f6557.f7166.m7277(null);
                        } else {
                            ib0 ib0Var6 = this.f6557;
                            ib0Var6.f7166.m7277(ib0Var6.f7190.getString(com.turbr00t.idm.R.string.add));
                            return;
                        }
                    }
                    String string2 = downloader.getString(com.turbr00t.idm.R.string.title_error);
                    q80 q80Var2 = this.f6556;
                    ib0 ib0Var7 = this.f6557;
                    textView.setText(Html.fromHtml(TextUtils.concat(string2, ": ", q80Var2.m8371(ib0Var7.f7190, false, this.f6558, ib0Var7.f7165)).toString()));
                } else {
                    TextView textView2 = ib0Var.f7196;
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.f6557.f7190.getString(com.turbr00t.idm.R.string.title_error));
                    sb.append(": ");
                    q80 q80Var3 = this.f6556;
                    ib0 ib0Var8 = this.f6557;
                    sb.append(q80Var3.m8371(ib0Var8.f7190, true, this.f6558, ib0Var8.f7165));
                    textView2.setText(Html.fromHtml(sb.toString()));
                }
                this.f6557.f7196.setTag("");
                this.f6557.f7196.setVisibility(0);
                this.f6557.f7187.setVisibility(8);
                this.f6557.f7188.setVisibility(8);
                ib0 ib0Var42 = this.f6557;
                Downloader downloader22 = ib0Var42.f7190;
                View view3 = ib0Var42.f7195;
                View view22 = ib0Var42.f7189;
                DownloadInfo downloadInfo2 = ib0Var42.f7165;
                if (ib0Var42.f7197.size() <= 0) {
                }
                int i32 = Downloader.f17708;
                downloader22.m10704(view3, view22, downloadInfo2, threadInfo);
                ib0 ib0Var52 = this.f6557;
                ib0Var52.f7166.m7278(ib0Var52.f7190.getString(com.turbr00t.idm.R.string.connect));
                i2 = this.f6555;
                if (i2 != 117) {
                }
                this.f6557.f7166.m7277(null);
            }
        } catch (Throwable unused) {
        }
    }
}
