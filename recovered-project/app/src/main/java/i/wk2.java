package i;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class wk2 extends Animation {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f15806;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ SwipeRefreshLayout f15807;

    public /* synthetic */ wk2(SwipeRefreshLayout swipeRefreshLayout, int i2) {
        this.f15806 = i2;
        this.f15807 = swipeRefreshLayout;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        int i2 = this.f15806;
        SwipeRefreshLayout swipeRefreshLayout = this.f15807;
        if (i2 == 0) {
            swipeRefreshLayout.setAnimationProgress(f);
            return;
        }
        if (i2 == 1) {
            swipeRefreshLayout.setAnimationProgress(1.0f - f);
            return;
        }
        if (i2 != 2) {
            swipeRefreshLayout.m2556(f);
            return;
        }
        int abs = swipeRefreshLayout.f1570 - Math.abs(swipeRefreshLayout.f1577);
        swipeRefreshLayout.setTargetOffsetTopAndBottom((swipeRefreshLayout.f1576 + ((int) ((abs - r0) * f))) - swipeRefreshLayout.f1572.getTop());
        pq pqVar = swipeRefreshLayout.f1569;
        float f2 = 1.0f - f;
        oq oqVar = pqVar.f11785;
        if (f2 != oqVar.f10849) {
            oqVar.f10849 = f2;
        }
        pqVar.invalidateSelf();
    }
}
