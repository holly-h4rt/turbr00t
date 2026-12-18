package i;

import android.view.View;
import android.view.ViewGroup;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class pf2 extends ji {

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final /* synthetic */ int f11684;

    public /* synthetic */ pf2(int i2) {
        this.f11684 = i2;
    }

    @Override // i.qf2
    /* renamed from: ۦۖ۫ */
    public final float mo5631(ViewGroup viewGroup, View view) {
        return this.f11684 != 0 ? view.getTranslationY() + viewGroup.getHeight() : view.getTranslationY() - viewGroup.getHeight();
    }
}
