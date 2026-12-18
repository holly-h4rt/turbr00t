package idm.internet.download.manager;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import com.turbr00t.idm.R;
import i.fg;
import java.util.Timer;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class BannerView extends RelativeLayout {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public Timer f17569;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public long f17570;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean f17571;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public ImageView f17572;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public LinearLayout f17573;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public MyTextView f17574;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public RatingBar f17575;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final Handler f17576;

    public BannerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17570 = -1L;
        this.f17571 = false;
        this.f17576 = new Handler(Looper.getMainLooper());
    }

    public BannerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f17570 = -1L;
        this.f17571 = false;
        this.f17576 = new Handler(Looper.getMainLooper());
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        MyTextView myTextView;
        super.onFinishInflate();
        if (this.f17571) {
            return;
        }
        try {
            if (this.f17572 == null) {
                this.f17572 = (ImageView) findViewById(R.id.icon);
            }
            if (this.f17574 == null) {
                this.f17574 = (MyTextView) findViewById(R.id.title);
            }
            if (this.f17573 == null) {
                this.f17573 = (LinearLayout) findViewById(R.id.install);
            }
            RatingBar ratingBar = this.f17575;
            if (ratingBar == null) {
                ratingBar = (RatingBar) findViewById(R.id.rating);
                this.f17575 = ratingBar;
            }
            if (this.f17572 == null || (myTextView = this.f17574) == null || this.f17573 == null || ratingBar == null) {
                return;
            }
            myTextView.setText(Html.fromHtml("1DM+: Fastest download manager (<b>$1.99</b>)"));
            this.f17571 = true;
            Timer timer = this.f17569;
            if (timer != null) {
                timer.cancel();
            }
            Timer timer2 = new Timer();
            this.f17569 = timer2;
            timer2.schedule(new fg(this, 0), 0L, 250L);
        } catch (Exception unused) {
        }
    }
}
