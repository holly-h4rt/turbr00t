package i;

import acr.browser.lightning.view.FileNameView;
import android.text.Html;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.frostwire.jlibtorrent.TorrentInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import idm.internet.download.manager.MainActivity;
import java.util.List;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class sd1 extends aj0 {
    public final /* synthetic */ CheckBox O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f13433;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f13434;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ List f13435;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f13436;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ boolean f13437;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ mi1 f13438;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final /* synthetic */ MaterialProgressBar f13439;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final /* synthetic */ TextView f13440;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ TextView f13441;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final /* synthetic */ View f13442;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f13443;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final /* synthetic */ FileNameView f13444;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final /* synthetic */ View f13445;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ AppCompatButton f13446;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ AppCompatButton f13447;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd1(MainActivity mainActivity, DownloadInfo downloadInfo, mi1 mi1Var, boolean z, MaterialEditText materialEditText, MaterialEditText materialEditText2, List list, AppCompatButton appCompatButton, AppCompatButton appCompatButton2, TextView textView, MaterialProgressBar materialProgressBar, TextView textView2, FileNameView fileNameView, View view, View view2, CheckBox checkBox) {
        super(0);
        this.f13443 = mainActivity;
        this.f13436 = downloadInfo;
        this.f13438 = mi1Var;
        this.f13437 = z;
        this.f13433 = materialEditText;
        this.f13434 = materialEditText2;
        this.f13435 = list;
        this.f13446 = appCompatButton;
        this.f13447 = appCompatButton2;
        this.f13441 = textView;
        this.f13439 = materialProgressBar;
        this.f13440 = textView2;
        this.f13444 = fileNameView;
        this.f13445 = view;
        this.f13442 = view2;
        this.O = checkBox;
    }

    @Override // i.aj0
    /* renamed from: ۦۖ۬ */
    public final void mo3510(final String str, final String str2, final TorrentInfo torrentInfo, final String str3, final long j, final String[] strArr, int i2, final String str4) {
        this.f13436.setConnecting(false);
        final View view = this.f13442;
        final TextView textView = this.f13440;
        final List list = this.f13435;
        final MaterialEditText materialEditText = this.f13434;
        final MaterialEditText materialEditText2 = this.f13433;
        MainActivity mainActivity = this.f13443;
        final mi1 mi1Var = this.f13438;
        final DownloadInfo downloadInfo = this.f13436;
        if (i2 != 1) {
            final MaterialProgressBar materialProgressBar = this.f13439;
            final AppCompatButton appCompatButton = this.f13446;
            final AppCompatButton appCompatButton2 = this.f13447;
            final View view2 = this.f13445;
            final CheckBox checkBox = this.O;
            mainActivity.runOnUiThread(new Runnable() { // from class: i.rd1
                @Override // java.lang.Runnable
                public final void run() {
                    mi1 mi1Var2 = mi1Var;
                    MaterialEditText materialEditText3 = materialEditText2;
                    MaterialEditText materialEditText4 = materialEditText;
                    DownloadInfo downloadInfo2 = downloadInfo;
                    String str5 = str2;
                    MaterialProgressBar materialProgressBar2 = materialProgressBar;
                    TextView textView2 = textView;
                    String str6 = str4;
                    AppCompatButton appCompatButton3 = appCompatButton;
                    AppCompatButton appCompatButton4 = appCompatButton2;
                    View view3 = view2;
                    View view4 = view;
                    List list2 = list;
                    CheckBox checkBox2 = checkBox;
                    MainActivity mainActivity2 = sd1.this.f13443;
                    try {
                        if (mi1Var2.isShowing()) {
                            materialEditText3.setEnabled(true);
                            materialEditText4.setEnabled(true);
                            if (d43.m4749(downloadInfo2.getTorrent().getHash())) {
                                downloadInfo2.getTorrent().setHash(str5);
                            }
                            materialProgressBar2.setVisibility(8);
                            textView2.setText(mainActivity2.getString(R.string.title_error) + ": " + str6);
                            textView2.setTag("");
                            appCompatButton3.setVisibility(8);
                            appCompatButton4.setVisibility(8);
                            textView2.setVisibility(0);
                            ThreadInfo threadInfo = list2.size() > 0 ? (ThreadInfo) list2.get(0) : null;
                            int i3 = MainActivity.f17890;
                            mainActivity2.m10795(view3, view4, downloadInfo2, threadInfo);
                            mi1Var2.m7278(mainActivity2.getString(checkBox2.isChecked() ? R.string.start : R.string.connect));
                            mi1Var2.m7277(checkBox2.isChecked() ? null : mainActivity2.getString(R.string.add));
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
            return;
        }
        final boolean z = this.f13437;
        final AppCompatButton appCompatButton3 = this.f13446;
        final AppCompatButton appCompatButton4 = this.f13447;
        final TextView textView2 = this.f13441;
        final MaterialProgressBar materialProgressBar2 = this.f13439;
        final FileNameView fileNameView = this.f13444;
        final View view3 = this.f13445;
        final CheckBox checkBox2 = this.O;
        mainActivity.runOnUiThread(new Runnable() { // from class: i.qd1
            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb;
                String string;
                mi1 mi1Var2 = mi1Var;
                DownloadInfo downloadInfo2 = downloadInfo;
                boolean z2 = z;
                MaterialEditText materialEditText3 = materialEditText2;
                MaterialEditText materialEditText4 = materialEditText;
                String str5 = str;
                String[] strArr2 = strArr;
                String str6 = str2;
                List list2 = list;
                MaterialProgressBar materialProgressBar3 = materialProgressBar2;
                TextView textView3 = textView;
                FileNameView fileNameView2 = fileNameView;
                String str7 = str3;
                View view4 = view3;
                View view5 = view;
                CheckBox checkBox3 = checkBox2;
                MainActivity mainActivity2 = sd1.this.f13443;
                try {
                    if (mi1Var2.isShowing()) {
                        downloadInfo2.resetDynamicData(true, z2);
                        materialEditText3.setEnabled(true);
                        materialEditText4.setEnabled(true);
                        downloadInfo2.setUri(str5);
                        materialEditText3.setTextProgrammatically(str5);
                        downloadInfo2.setTempTrackers(strArr2);
                        if (d43.m4749(downloadInfo2.getTorrent().getHash())) {
                            downloadInfo2.getTorrent().setHash(str6);
                        }
                        downloadInfo2.setConnectOk(true);
                        downloadInfo2.setAcceptRanges(true);
                        long j2 = j;
                        if (j2 > 0) {
                            downloadInfo2.setLength(j2);
                        }
                        downloadInfo2.setResume(true);
                        list2.clear();
                        TorrentInfo torrentInfo2 = torrentInfo;
                        AppCompatButton appCompatButton5 = appCompatButton3;
                        AppCompatButton appCompatButton6 = appCompatButton4;
                        TextView textView4 = textView2;
                        if (torrentInfo2 == null || !torrentInfo2.isValid()) {
                            appCompatButton5.setVisibility(8);
                            appCompatButton6.setVisibility(8);
                            if (downloadInfo2.getLength() > 0) {
                                sb = new StringBuilder();
                                sb.append(mainActivity2.getString(R.string.size_1));
                                sb.append(": ");
                                sb.append(d43.m4674(downloadInfo2.getLength(), false));
                                sb.append(" (");
                                sb.append(mainActivity2.getString(R.string.n_bytes, downloadInfo2.getLength() + ""));
                                string = ")";
                            } else {
                                sb = new StringBuilder();
                                sb.append(mainActivity2.getString(R.string.size_1));
                                sb.append(": ");
                                string = mainActivity2.getString(R.string.unknown);
                            }
                            sb.append(string);
                            textView4.setText(sb.toString());
                        } else {
                            appCompatButton5.setVisibility(0);
                            appCompatButton6.setVisibility(0);
                            textView4.setText(Html.fromHtml(mainActivity2.getString(R.string.files) + ": <b>" + torrentInfo2.numFiles() + "/" + torrentInfo2.numFiles() + "</b><br />" + mainActivity2.getString(R.string.size_1) + ": <b>" + d43.m4673(torrentInfo2.totalSize(), null, 1, false, false) + "/" + d43.m4673(torrentInfo2.totalSize(), null, 1, false, false) + "</b>"));
                            downloadInfo2.getTorrent().setFilesFromTorrentInfo(torrentInfo2);
                            downloadInfo2.getTorrent().setTrackers(torrentInfo2.trackers());
                        }
                        materialProgressBar3.setVisibility(8);
                        textView3.setText("");
                        textView3.setTag("");
                        textView3.setVisibility(8);
                        fileNameView2.setEnabled(false);
                        fileNameView2.setFileName(str7);
                        ThreadInfo threadInfo = list2.size() > 0 ? (ThreadInfo) list2.get(0) : null;
                        int i3 = MainActivity.f17890;
                        mainActivity2.m10795(view4, view5, downloadInfo2, threadInfo);
                        mi1Var2.m7278(mainActivity2.getString(R.string.start));
                        mi1Var2.m7277(checkBox3.isChecked() ? null : mainActivity2.getString(R.string.add));
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }
}
