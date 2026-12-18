package i;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.animation.OvershootInterpolator;
import toan.android.floatingactionmenu.FloatingActionButton;
import toan.android.floatingactionmenu.FloatingActionsMenu;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class nl0 extends FloatingActionButton {

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final /* synthetic */ FloatingActionsMenu f10288;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nl0(FloatingActionsMenu floatingActionsMenu, Context context) {
        super(context, null);
        this.f10288 = floatingActionsMenu;
    }

    @Override // toan.android.floatingactionmenu.FloatingActionButton
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void mo7549(Context context) {
        FloatingActionsMenu floatingActionsMenu = this.f10288;
        this.f18680 = floatingActionsMenu.f18697;
        this.f18681 = floatingActionsMenu.f18698;
        this.f18687 = floatingActionsMenu.f18699;
        super.mo7549(context);
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [android.graphics.drawable.LayerDrawable, java.lang.Object, i.sl0, android.graphics.drawable.Drawable] */
    @Override // toan.android.floatingactionmenu.FloatingActionButton
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Drawable mo7550(Context context) {
        FloatingActionsMenu floatingActionsMenu = this.f10288;
        ?? layerDrawable = new LayerDrawable(new Drawable[]{floatingActionsMenu.f18704});
        floatingActionsMenu.f18711 = layerDrawable;
        OvershootInterpolator overshootInterpolator = new OvershootInterpolator();
        yq1 m10175 = yq1.m10175(layerDrawable, "rotation", 135.0f, 0.0f);
        yq1 m101752 = yq1.m10175(layerDrawable, "rotation", 0.0f, 135.0f);
        m10175.f8208 = overshootInterpolator;
        m101752.f8208 = overshootInterpolator;
        floatingActionsMenu.f18708.m5494(m101752);
        floatingActionsMenu.f18706.m5494(m10175);
        return layerDrawable;
    }
}
