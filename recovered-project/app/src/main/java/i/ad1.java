package i;

import android.content.Intent;
import android.view.View;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import idm.internet.download.manager.FolderPicker;
import idm.internet.download.manager.MainActivity;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ad1 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2671 = 0;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f2672;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f2673;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f2674;

    public /* synthetic */ ad1(MainActivity mainActivity, DownloadInfo downloadInfo, MaterialEditText materialEditText) {
        this.f2672 = mainActivity;
        this.f2673 = downloadInfo;
        this.f2674 = materialEditText;
    }

    public /* synthetic */ ad1(MainActivity mainActivity, MaterialEditText materialEditText, DownloadInfo downloadInfo) {
        this.f2672 = mainActivity;
        this.f2674 = materialEditText;
        this.f2673 = downloadInfo;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Intent putExtra;
        String name;
        Intent putExtra2;
        int i2;
        Intent putExtra3;
        String dir;
        int i3 = this.f2671;
        DownloadInfo downloadInfo = this.f2673;
        MaterialEditText materialEditText = this.f2674;
        MainActivity mainActivity = this.f2672;
        if (i3 != 0) {
            int i4 = MainActivity.f17890;
            if (d43.m4747(materialEditText.getText()) || !new lx0(materialEditText.getText().toString()).m7005()) {
                putExtra3 = new Intent(mainActivity, (Class<?>) FolderPicker.class).putExtra("type", 140);
                dir = downloadInfo.getDir();
            } else {
                putExtra3 = new Intent(mainActivity, (Class<?>) FolderPicker.class).putExtra("type", 140);
                dir = materialEditText.getText().toString();
            }
            putExtra2 = putExtra3.putExtra("path", dir);
            i2 = R.styleable.AppCompatTheme_windowFixedWidthMinor;
        } else {
            int i5 = MainActivity.f17890;
            if (downloadInfo.isAudioVideo()) {
                putExtra = new Intent(mainActivity, (Class<?>) FolderPicker.class).putExtra("type", 140).putExtra("path", materialEditText.getText().toString());
                name = ":av-import-folder";
            } else {
                putExtra = new Intent(mainActivity, (Class<?>) FolderPicker.class).putExtra("type", R.styleable.AppCompatTheme_windowActionModeOverlay);
                name = downloadInfo.getName();
            }
            putExtra2 = putExtra.putExtra("extra_data", name);
            i2 = R.styleable.AppCompatTheme_windowMinWidthMajor;
        }
        mainActivity.startActivityForResult(putExtra2, i2);
    }
}
