package i;

import android.animation.AnimatorSet;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class s6 extends Drawable.ConstantState {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public aa f13364;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public AnimatorSet f13365;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public u43 f13366;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public ArrayList f13367;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        throw new IllegalStateException("No constant state support for SDK < 24.");
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        throw new IllegalStateException("No constant state support for SDK < 24.");
    }
}
