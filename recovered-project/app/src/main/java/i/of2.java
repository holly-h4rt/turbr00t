package i;

import android.view.View;
import android.view.ViewGroup;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class of2 extends gi {

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final /* synthetic */ int f10703;

    public /* synthetic */ of2(int i2) {
        this.f10703 = i2;
    }

    @Override // i.qf2
    /* renamed from: ۦۖۨ */
    public final float mo6303(ViewGroup viewGroup, View view) {
        int i2 = this.f10703;
        return (i2 == 0 || (i2 == 1 ? viewGroup.getLayoutDirection() != 1 : i2 != 2 && viewGroup.getLayoutDirection() == 1)) ? view.getTranslationX() - viewGroup.getWidth() : view.getTranslationX() + viewGroup.getWidth();
    }
}
