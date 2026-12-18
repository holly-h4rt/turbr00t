package i;

import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import idm.internet.download.manager.Downloader;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class va0 implements DialogInterface.OnShowListener {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ AppCompatButton f15090;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ View f15091;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f15092;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f15093;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ AppCompatButton f15094;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ TextView f15095;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f15096;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ v7 f15097;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ View f15098;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ mi1 f15099;

    public /* synthetic */ va0(v7 v7Var, AppCompatButton appCompatButton, DownloadInfo downloadInfo, TextView textView, AppCompatButton appCompatButton2, View view, MaterialEditText materialEditText, View view2, mi1 mi1Var, int i2) {
        this.f15093 = i2;
        this.f15097 = v7Var;
        this.f15094 = appCompatButton;
        this.f15096 = downloadInfo;
        this.f15095 = textView;
        this.f15090 = appCompatButton2;
        this.f15091 = view;
        this.f15092 = materialEditText;
        this.f15098 = view2;
        this.f15099 = mi1Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        re reVar;
        int i2 = this.f15093;
        mi1 mi1Var = this.f15099;
        View view = this.f15098;
        MaterialEditText materialEditText = this.f15092;
        View view2 = this.f15091;
        AppCompatButton appCompatButton = this.f15090;
        AppCompatButton appCompatButton2 = this.f15094;
        v7 v7Var = this.f15097;
        try {
            if (i2 != 0) {
                MainActivity mainActivity = (MainActivity) v7Var;
                int i3 = MainActivity.f17890;
                DownloadInfo downloadInfo = this.f15096;
                appCompatButton2.setOnClickListener(new nk(mainActivity, dialogInterface, downloadInfo, this.f15095, 7));
                appCompatButton.setOnClickListener(new pc1(mainActivity, downloadInfo, 0));
                view2.setOnClickListener(new k4(mainActivity, materialEditText, dialogInterface, 15));
                reVar = new re(mi1Var, 6);
            } else {
                Downloader downloader = (Downloader) v7Var;
                int i4 = Downloader.f17708;
                DownloadInfo downloadInfo2 = this.f15096;
                appCompatButton2.setOnClickListener(new nk(downloader, dialogInterface, downloadInfo2, this.f15095, 2));
                appCompatButton.setOnClickListener(new xa0(downloader, downloadInfo2, 0));
                view2.setOnClickListener(new k4(downloader, materialEditText, dialogInterface, 7));
                reVar = new re(mi1Var, 3);
            }
            view.postDelayed(reVar, 10L);
        } catch (Throwable unused) {
        }
    }
}
