package i;

import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.jaredrummler.android.colorpicker.ColorPanelView;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class zr implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ ColorPanelView f17442;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ bs f17443;

    public zr(bs bsVar, ColorPanelView colorPanelView) {
        this.f17443 = bsVar;
        this.f17442 = colorPanelView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z = view.getTag() instanceof Boolean;
        bs bsVar = this.f17443;
        if (z && ((Boolean) view.getTag()).booleanValue()) {
            bsVar.f3389.onColorSelected(bsVar.f3387, bsVar.f3391);
            bsVar.dismiss();
            return;
        }
        bsVar.f3391 = this.f17442.getColor();
        vr vrVar = bsVar.f3396;
        vrVar.f15403 = -1;
        vrVar.notifyDataSetChanged();
        for (int i2 = 0; i2 < bsVar.f3394.getChildCount(); i2++) {
            FrameLayout frameLayout = (FrameLayout) bsVar.f3394.getChildAt(i2);
            ColorPanelView colorPanelView = (ColorPanelView) frameLayout.findViewById(R.id.cpv_color_panel_view);
            ImageView imageView = (ImageView) frameLayout.findViewById(R.id.cpv_color_image_view);
            imageView.setImageResource(colorPanelView == view ? R.drawable.cpv_preset_checked : 0);
            if ((colorPanelView != view || os.m7746(colorPanelView.getColor()) < 0.65d) && Color.alpha(colorPanelView.getColor()) > 165) {
                imageView.setColorFilter((ColorFilter) null);
            } else {
                imageView.setColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
            }
            colorPanelView.setTag(Boolean.valueOf(colorPanelView == view));
        }
    }
}
