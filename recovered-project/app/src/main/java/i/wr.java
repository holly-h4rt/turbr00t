package i;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.jaredrummler.android.colorpicker.ColorPanelView;
import com.rengwuxian.materialedittext.ETextView;
import com.turbr00t.idm.R;
import idm.internet.download.manager.MainActivity;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class wr implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f15878;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f15879;

    public /* synthetic */ wr(Object obj, int i2) {
        this.f15878 = i2;
        this.f15879 = obj;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    private final void m9828(SeekBar seekBar) {
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    private final void m9829(SeekBar seekBar) {
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    private final void m9830(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
        vr vrVar;
        int adapterPosition;
        CharSequence string;
        int i3 = this.f15878;
        Object obj = this.f15879;
        if (i3 != 0) {
            lo1 lo1Var = (lo1) obj;
            to1 to1Var = lo1Var.f9072;
            if (!z || (adapterPosition = lo1Var.getAdapterPosition()) < 0) {
                return;
            }
            uo1 uo1Var = (uo1) to1Var.f14205.get(adapterPosition);
            if (uo1Var.f14791) {
                return;
            }
            uo1Var.f14790 = i2;
            ETextView eTextView = lo1Var.f9070;
            MainActivity mainActivity = to1Var.f14208;
            if (mainActivity != null) {
                if ("idm_pref_download_count".equals(uo1Var.f14793)) {
                    string = TextUtils.concat(mainActivity.getString(R.string.number_downloads), " ", String.valueOf(uo1Var.f14790 + 1));
                } else if ("idm_pref_download_part".equals(uo1Var.f14793)) {
                    string = mainActivity.getString(R.string.no_of_parts, String.valueOf(uo1Var.f14790 + 1));
                } else if ("idm_pref_speed_limit".equals(uo1Var.f14793)) {
                    string = mainActivity.getString(R.string.download_speed_limit, d43.m4618(mainActivity, uo1Var.f14790, false));
                } else if ("idm_pref_up_speed_limit".equals(uo1Var.f14793)) {
                    string = mainActivity.getString(R.string.upload_speed_limit, d43.m4618(mainActivity, uo1Var.f14790, true));
                } else if (!"idm_pref_battery_limit".equals(uo1Var.f14793)) {
                    return;
                } else {
                    string = mainActivity.getString(R.string.stop_downloads_battery_level_below_x, uo1Var.f14790 > 0 ? vs1.m9731(new StringBuilder(), uo1Var.f14790, "%") : mainActivity.getString(R.string.off));
                }
                uo1Var.f14802 = string;
                eTextView.setText(string);
                return;
            }
            return;
        }
        bs bsVar = (bs) obj;
        TextView textView = bsVar.f3399;
        Locale locale = Locale.ENGLISH;
        textView.setText(((int) ((i2 * 100.0d) / 255.0d)) + "%");
        int i4 = 255 - i2;
        int i5 = 0;
        while (true) {
            vrVar = bsVar.f3396;
            int[] iArr = vrVar.f15401;
            if (i5 >= iArr.length) {
                break;
            }
            int i6 = iArr[i5];
            bsVar.f3396.f15401[i5] = Color.argb(i4, Color.red(i6), Color.green(i6), Color.blue(i6));
            i5++;
        }
        vrVar.notifyDataSetChanged();
        for (int i7 = 0; i7 < bsVar.f3394.getChildCount(); i7++) {
            FrameLayout frameLayout = (FrameLayout) bsVar.f3394.getChildAt(i7);
            ColorPanelView colorPanelView = (ColorPanelView) frameLayout.findViewById(R.id.cpv_color_panel_view);
            ImageView imageView = (ImageView) frameLayout.findViewById(R.id.cpv_color_image_view);
            if (frameLayout.getTag() == null) {
                frameLayout.setTag(Integer.valueOf(colorPanelView.getBorderColor()));
            }
            int color = colorPanelView.getColor();
            int argb = Color.argb(i4, Color.red(color), Color.green(color), Color.blue(color));
            colorPanelView.setBorderColor(i4 <= 165 ? argb | (-16777216) : ((Integer) frameLayout.getTag()).intValue());
            if (colorPanelView.getTag() != null && ((Boolean) colorPanelView.getTag()).booleanValue()) {
                if (i4 <= 165 || os.m7746(argb) >= 0.65d) {
                    imageView.setColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
                } else {
                    imageView.setColorFilter(-1, PorterDuff.Mode.SRC_IN);
                }
            }
            colorPanelView.setColor(argb);
        }
        bsVar.f3391 = Color.argb(i4, Color.red(bsVar.f3391), Color.green(bsVar.f3391), Color.blue(bsVar.f3391));
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        lo1 lo1Var;
        int adapterPosition;
        if (this.f15878 == 0 || (adapterPosition = (lo1Var = (lo1) this.f15879).getAdapterPosition()) < 0) {
            return;
        }
        to1 to1Var = lo1Var.f9072;
        uo1 uo1Var = (uo1) to1Var.f14205.get(adapterPosition);
        if (d43.m4749(uo1Var.f14793)) {
            return;
        }
        d43.m4566(seekBar.getContext()).m7594(uo1Var.f14790, uo1Var.f14793);
        to1Var.m9370(true);
    }
}
