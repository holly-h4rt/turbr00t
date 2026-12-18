package i;

import android.text.Html;
import android.widget.SeekBar;
import android.widget.TextView;
import com.turbr00t.idm.R;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class pd1 implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f11651;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ TextView f11652;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f11653;

    public /* synthetic */ pd1(MainActivity mainActivity, TextView textView, int i2) {
        this.f11651 = i2;
        this.f11653 = mainActivity;
        this.f11652 = textView;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    private final void m8172(SeekBar seekBar) {
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    private final void m8173(SeekBar seekBar) {
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    private final void m8174(SeekBar seekBar) {
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    private final void m8175(SeekBar seekBar) {
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    private final void m8176(SeekBar seekBar) {
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    private final void m8177(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
        String string;
        int i3 = this.f11651;
        TextView textView = this.f11652;
        MainActivity mainActivity = this.f11653;
        if (i3 != 0) {
            int max = seekBar.getMax();
            if (i3 != 1) {
                if (i2 == max) {
                    string = mainActivity.getString(R.string.upload_speed_limit, "<b>" + mainActivity.getString(R.string.max) + "</b>");
                } else {
                    string = mainActivity.getString(R.string.upload_speed_limit, "<b>" + d43.m4618(mainActivity, i2, true) + "</b>");
                }
            } else if (i2 == max) {
                string = mainActivity.getString(R.string.download_speed_limit, "<b>" + mainActivity.getString(R.string.max) + "</b>");
            } else {
                string = mainActivity.getString(R.string.download_speed_limit, "<b>" + d43.m4618(mainActivity, i2, false) + "</b>");
            }
        } else {
            string = mainActivity.getString(R.string.no_of_parts, "<b>" + (i2 + 1) + "</b>");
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
