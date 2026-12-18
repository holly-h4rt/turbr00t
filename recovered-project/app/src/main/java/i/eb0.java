package i;

import acr.browser.lightning.view.FileNameView;
import android.os.Handler;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.frostwire.jlibtorrent.TorrentInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import idm.internet.download.manager.Downloader;
import java.util.List;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class eb0 extends aj0 {
    public final /* synthetic */ Downloader O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f4961;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f4962;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ List f4963;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f4964;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f4965;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Handler f4966;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final /* synthetic */ MaterialProgressBar f4967;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final /* synthetic */ TextView f4968;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ TextView f4969;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final /* synthetic */ View f4970;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final /* synthetic */ FileNameView f4971;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final /* synthetic */ View f4972;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ AppCompatButton f4973;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ AppCompatButton f4974;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb0(Downloader downloader, DownloadInfo downloadInfo, Handler handler, mi1 mi1Var, MaterialEditText materialEditText, MaterialEditText materialEditText2, List list, AppCompatButton appCompatButton, AppCompatButton appCompatButton2, TextView textView, MaterialProgressBar materialProgressBar, TextView textView2, FileNameView fileNameView, View view, View view2) {
        super(0);
        this.O = downloader;
        this.f4964 = downloadInfo;
        this.f4966 = handler;
        this.f4965 = mi1Var;
        this.f4961 = materialEditText;
        this.f4962 = materialEditText2;
        this.f4963 = list;
        this.f4973 = appCompatButton;
        this.f4974 = appCompatButton2;
        this.f4969 = textView;
        this.f4967 = materialProgressBar;
        this.f4968 = textView2;
        this.f4971 = fileNameView;
        this.f4972 = view;
        this.f4970 = view2;
    }

    @Override // i.aj0
    /* renamed from: ۦۖ۬ */
    public final void mo3510(String str, String str2, TorrentInfo torrentInfo, String str3, long j, String[] strArr, int i2, String str4) {
        this.f4964.setConnecting(false);
        this.f4966.post(i2 == 1 ? new cb0(this, str, strArr, str2, j, torrentInfo, str3) : new db0(this, str2, str4));
    }
}
