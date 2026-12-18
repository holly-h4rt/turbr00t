package idm.internet.download.manager;

import android.widget.SeekBar;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.turbr00t.idm.R;
import i.d43;
import i.li1;
import i.m30;
import i.mi1;
import i.t80;
import idm.internet.download.manager.MainActivity;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class s implements li1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f18251;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ SeekBar f18252;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ SeekBar f18253;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f18254;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f18255;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f18256;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f18257;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity.a f18258;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ SeekBar f18259;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f18260;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ AtomicInteger f18261;

    public s(MainActivity.a aVar, DownloadInfo downloadInfo, CheckBox checkBox, CheckBox checkBox2, CheckBox checkBox3, CheckBox checkBox4, SeekBar seekBar, SeekBar seekBar2, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger, SeekBar seekBar3) {
        this.f18258 = aVar;
        this.f18254 = downloadInfo;
        this.f18255 = checkBox;
        this.f18257 = checkBox2;
        this.f18256 = checkBox3;
        this.f18251 = checkBox4;
        this.f18252 = seekBar;
        this.f18253 = seekBar2;
        this.f18260 = atomicBoolean;
        this.f18261 = atomicInteger;
        this.f18259 = seekBar3;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        boolean isChecked = this.f18255.isChecked();
        DownloadInfo downloadInfo = this.f18254;
        downloadInfo.setWifiOnly(isChecked).setProxy(this.f18257.isChecked()).setRetry(this.f18256.isChecked()).setMoveFile(this.f18251.m2625());
        downloadInfo.setDownLimit(d43.m4617(this.f18252.getProgress(), false));
        int progress = this.f18253.getProgress() + 1;
        if (this.f18260.get() && this.f18261.get() != progress) {
            downloadInfo.setThreadCountUser(progress);
        }
        if (downloadInfo.isTorrent() && d43.f4106.get()) {
            downloadInfo.setUpLimit(d43.m4617(this.f18259.getProgress(), true));
        }
        t80.m9252().m9257().m7419(downloadInfo);
        MainActivity.a aVar = this.f18258;
        d43.m4244(aVar.getActivity(), aVar.getString(R.string.download_settings_changed), 1);
    }
}
