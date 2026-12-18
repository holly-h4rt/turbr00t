package i;

import android.text.Html;
import android.widget.SeekBar;
import android.widget.TextView;
import com.turbr00t.idm.R;
import idm.internet.download.manager.Downloader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class kc0 implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f8330;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ TextView f8331;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Downloader f8332;

    public /* synthetic */ kc0(Downloader downloader, TextView textView, int i2) {
        this.f8330 = i2;
        this.f8332 = downloader;
        this.f8331 = textView;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    private final void m6512(SeekBar seekBar) {
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    private final void m6513(SeekBar seekBar) {
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    private final void m6514(SeekBar seekBar) {
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    private final void m6515(SeekBar seekBar) {
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    private final void m6516(SeekBar seekBar) {
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    private final void m6517(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
        String string;
        int i3 = this.f8330;
        TextView textView = this.f8331;
        Downloader downloader = this.f8332;
        if (i3 != 0) {
            int max = seekBar.getMax();
            if (i3 != 1) {
                if (i2 == max) {
                    string = downloader.getString(R.string.upload_speed_limit, "<b>" + downloader.getString(R.string.max) + "</b>");
                } else {
                    string = downloader.getString(R.string.upload_speed_limit, "<b>" + d43.m4618(downloader, i2, true) + "</b>");
                }
            } else if (i2 == max) {
                string = downloader.getString(R.string.download_speed_limit, "<b>" + downloader.getString(R.string.max) + "</b>");
            } else {
                string = downloader.getString(R.string.download_speed_limit, "<b>" + d43.m4618(downloader, i2, false) + "</b>");
            }
        } else {
            string = downloader.getString(R.string.no_of_parts, "<b>" + (i2 + 1) + "</b>");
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
