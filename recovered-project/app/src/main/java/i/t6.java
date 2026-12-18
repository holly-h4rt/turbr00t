package i;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class t6 extends Drawable.ConstantState {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Drawable.ConstantState f13831;

    public t6(Drawable.ConstantState constantState) {
        this.f13831 = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.f13831.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return this.f13831.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        u6 u6Var = new u6(null, 0);
        Drawable newDrawable = this.f13831.newDrawable();
        u6Var.f8804 = newDrawable;
        newDrawable.setCallback(u6Var.f14463);
        return u6Var;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        u6 u6Var = new u6(null, 0);
        Drawable newDrawable = this.f13831.newDrawable(resources);
        u6Var.f8804 = newDrawable;
        newDrawable.setCallback(u6Var.f14463);
        return u6Var;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        u6 u6Var = new u6(null, 0);
        Drawable newDrawable = this.f13831.newDrawable(resources, theme);
        u6Var.f8804 = newDrawable;
        newDrawable.setCallback(u6Var.f14463);
        return u6Var;
    }
}
