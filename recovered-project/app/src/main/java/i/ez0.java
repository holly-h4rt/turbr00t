package i;

import acr.browser.lightning.activity.MyAppCompatActivity;
import android.content.Context;
import android.text.Html;
import android.widget.SeekBar;
import android.widget.TextView;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ez0 implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ TextView f5282;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MyAppCompatActivity f5283;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Context f5284;

    public ez0(TextView textView, MyAppCompatActivity myAppCompatActivity, Context context) {
        this.f5282 = textView;
        this.f5283 = myAppCompatActivity;
        this.f5284 = context;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
        String string;
        int max = seekBar.getMax();
        MyAppCompatActivity myAppCompatActivity = this.f5283;
        TextView textView = this.f5282;
        if (i2 == max) {
            string = myAppCompatActivity.getString(R.string.download_speed_limit, "<b>" + myAppCompatActivity.getString(R.string.max) + "</b>");
        } else {
            string = myAppCompatActivity.getString(R.string.download_speed_limit, "<b>" + d43.m4618(this.f5284, i2, false) + "</b>");
        }
        textView.setText(Html.fromHtml(string));
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
    }
}
