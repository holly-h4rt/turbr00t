package i;

import acr.browser.lightning.activity.MyAppCompatActivity;
import android.text.Html;
import android.widget.SeekBar;
import android.widget.TextView;
import com.turbr00t.idm.R;
import idm.internet.download.manager.TorrentDetails;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class tq2 implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f14226;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ TextView f14227;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ MyAppCompatActivity f14228;

    public tq2(TextView textView, MyAppCompatActivity myAppCompatActivity) {
        this.f14226 = 2;
        this.f14227 = textView;
        this.f14228 = myAppCompatActivity;
    }

    public /* synthetic */ tq2(TorrentDetails torrentDetails, TextView textView, int i2) {
        this.f14226 = i2;
        this.f14228 = torrentDetails;
        this.f14227 = textView;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    private final void m9381(SeekBar seekBar) {
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    private final void m9382(SeekBar seekBar) {
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    private final void m9383(SeekBar seekBar) {
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    private final void m9384(SeekBar seekBar) {
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    private final void m9385(SeekBar seekBar) {
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    private final void m9386(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
        String string;
        int i3 = this.f14226;
        MyAppCompatActivity myAppCompatActivity = this.f14228;
        TextView textView = this.f14227;
        if (i3 == 0) {
            TorrentDetails torrentDetails = (TorrentDetails) myAppCompatActivity;
            if (i2 == seekBar.getMax()) {
                string = torrentDetails.getString(R.string.download_speed_limit, "<b>" + torrentDetails.getString(R.string.max) + "</b>");
            } else {
                string = torrentDetails.getString(R.string.download_speed_limit, "<b>" + d43.m4618(torrentDetails, i2, false) + "</b>");
            }
        } else if (i3 != 1) {
            string = myAppCompatActivity.getString(R.string.no_of_parts, "<b>" + (i2 + 1) + "</b>");
        } else {
            TorrentDetails torrentDetails2 = (TorrentDetails) myAppCompatActivity;
            if (i2 == seekBar.getMax()) {
                string = torrentDetails2.getString(R.string.upload_speed_limit, "<b>" + torrentDetails2.getString(R.string.max) + "</b>");
            } else {
                string = torrentDetails2.getString(R.string.upload_speed_limit, "<b>" + d43.m4618(torrentDetails2, i2, true) + "</b>");
            }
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
