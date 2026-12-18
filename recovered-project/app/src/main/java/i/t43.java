package i;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class t43 extends Drawable.ConstantState {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Drawable.ConstantState f13811;

    public t43(Drawable.ConstantState constantState) {
        this.f13811 = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.f13811.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.f13811.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        u43 u43Var = new u43();
        u43Var.f8804 = (VectorDrawable) this.f13811.newDrawable();
        return u43Var;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        u43 u43Var = new u43();
        u43Var.f8804 = (VectorDrawable) this.f13811.newDrawable(resources);
        return u43Var;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        u43 u43Var = new u43();
        u43Var.f8804 = (VectorDrawable) this.f13811.newDrawable(resources, theme);
        return u43Var;
    }
}
