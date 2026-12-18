package i;

import android.view.View;
import android.widget.AdapterView;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import idm.internet.download.manager.Downloader;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ab0 implements AdapterView.OnItemClickListener {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ StringBuilder f2624;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f2625;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f2626;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2627;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Integer[] f2628;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ StringBuilder f2629;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ MaterialBetterSpinner f2630;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ v7 f2631;

    public /* synthetic */ ab0(v7 v7Var, Integer[] numArr, MaterialBetterSpinner materialBetterSpinner, StringBuilder sb, StringBuilder sb2, DownloadInfo downloadInfo, MaterialEditText materialEditText, int i2) {
        this.f2627 = i2;
        this.f2631 = v7Var;
        this.f2628 = numArr;
        this.f2630 = materialBetterSpinner;
        this.f2629 = sb;
        this.f2624 = sb2;
        this.f2625 = downloadInfo;
        this.f2626 = materialEditText;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
        int i3 = this.f2627;
        MaterialEditText materialEditText = this.f2626;
        DownloadInfo downloadInfo = this.f2625;
        StringBuilder sb = this.f2624;
        StringBuilder sb2 = this.f2629;
        MaterialBetterSpinner materialBetterSpinner = this.f2630;
        Integer[] numArr = this.f2628;
        v7 v7Var = this.f2631;
        if (i3 != 0) {
            MainActivity mainActivity = (MainActivity) v7Var;
            int i4 = MainActivity.f17890;
            Integer num = numArr[i2];
            int intValue = num.intValue();
            materialBetterSpinner.setTag(num);
            if (mainActivity.O.get() || !sb2.toString().equals(sb.toString())) {
                return;
            }
            downloadInfo.setDir(d43.m4505(mainActivity.getApplicationContext(), sb.toString(), intValue, downloadInfo.isHidden()));
            if (d43.m4273(downloadInfo.getDir(), materialEditText.getText())) {
                return;
            }
        } else {
            Downloader downloader = (Downloader) v7Var;
            int i5 = Downloader.f17708;
            Integer num2 = numArr[i2];
            int intValue2 = num2.intValue();
            materialBetterSpinner.setTag(num2);
            if (downloader.f17713.get() || !sb2.toString().equals(sb.toString())) {
                return;
            }
            downloadInfo.setDir(d43.m4505(downloader.getApplicationContext(), sb.toString(), intValue2, downloadInfo.isHidden()));
            if (d43.m4273(downloadInfo.getDir(), materialEditText.getText())) {
                return;
            }
        }
        materialEditText.setTextProgrammatically(downloadInfo.getDir());
    }
}
