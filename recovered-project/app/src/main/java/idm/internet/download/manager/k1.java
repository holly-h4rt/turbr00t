package idm.internet.download.manager;

import android.text.Html;
import android.widget.SeekBar;
import android.widget.TextView;
import com.turbr00t.idm.R;
import i.d43;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class k1 implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ TextView f18202;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity.a f18203;

    public k1(MainActivity.a aVar, TextView textView) {
        this.f18203 = aVar;
        this.f18202 = textView;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
        String string;
        int max = seekBar.getMax();
        MainActivity.a aVar = this.f18203;
        TextView textView = this.f18202;
        if (i2 == max) {
            string = aVar.getString(R.string.download_speed_limit, "<b>" + aVar.getString(R.string.max) + "</b>");
        } else {
            string = aVar.getString(R.string.download_speed_limit, "<b>" + d43.m4618(aVar.getActivity(), i2, false) + "</b>");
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
