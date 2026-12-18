package i;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.jaredrummler.android.colorpicker.ColorPanelView;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ur {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ vr f14813;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int f14814;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ColorPanelView f14815;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final View f14816;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final ImageView f14817;

    public ur(vr vrVar, Context context) {
        this.f14813 = vrVar;
        View inflate = View.inflate(context, vrVar.f15402 == 0 ? R.layout.cpv_color_item_square : R.layout.cpv_color_item_circle, null);
        this.f14816 = inflate;
        ColorPanelView colorPanelView = (ColorPanelView) inflate.findViewById(R.id.cpv_color_panel_view);
        this.f14815 = colorPanelView;
        this.f14817 = (ImageView) inflate.findViewById(R.id.cpv_color_image_view);
        this.f14814 = colorPanelView.getBorderColor();
        inflate.setTag(this);
    }
}
