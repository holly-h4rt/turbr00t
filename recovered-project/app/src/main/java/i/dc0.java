package i;

import acr.browser.lightning.activity.MyAppCompatActivity;
import acr.browser.lightning.view.FileNameView;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import idm.internet.download.manager.FolderPicker;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class dc0 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f4341;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ TextView f4342;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f4343;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ KeyEvent.Callback f4344;

    public /* synthetic */ dc0(TextView textView, KeyEvent.Callback callback, Object obj, int i2) {
        this.f4341 = i2;
        this.f4342 = textView;
        this.f4344 = callback;
        this.f4343 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Intent putExtra;
        String str;
        int i2 = this.f4341;
        Object obj = this.f4343;
        TextView textView = this.f4342;
        KeyEvent.Callback callback = this.f4344;
        if (i2 == 0) {
            DownloadInfo downloadInfo = (DownloadInfo) obj;
            ((FileNameView) callback).setFileName(((CheckBox) textView).isChecked() ? downloadInfo.getNameTitle() : downloadInfo.getNameOrig());
            return;
        }
        MyAppCompatActivity myAppCompatActivity = (MyAppCompatActivity) callback;
        MaterialEditText materialEditText = (MaterialEditText) textView;
        if (d43.m4747(materialEditText.getText()) || !new lx0(materialEditText.getText().toString()).m7005()) {
            putExtra = new Intent(myAppCompatActivity, (Class<?>) FolderPicker.class).putExtra("type", 140);
            str = (String) obj;
        } else {
            putExtra = new Intent(myAppCompatActivity, (Class<?>) FolderPicker.class).putExtra("type", 140);
            str = materialEditText.getText().toString();
        }
        myAppCompatActivity.startActivityForResult(putExtra.putExtra("path", str), R.styleable.AppCompatTheme_windowFixedWidthMinor);
    }
}
