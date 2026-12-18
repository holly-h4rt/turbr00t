package i;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class ot1 extends androidx.recyclerview.widget.h {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ yf2 f10873;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f10874;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ot1(yf2 yf2Var, Context context, int i2) {
        super(context);
        this.f10874 = i2;
        this.f10873 = yf2Var;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    private final void m7757(View view, r32 r32Var, androidx.recyclerview.widget.v vVar) {
        yf2 yf2Var = this.f10873;
        RecyclerView recyclerView = yf2Var.mRecyclerView;
        if (recyclerView != null) {
            int[] calculateDistanceToFinalSnap = yf2Var.calculateDistanceToFinalSnap(recyclerView.getLayoutManager(), view);
            int i2 = calculateDistanceToFinalSnap[0];
            int i3 = calculateDistanceToFinalSnap[1];
            int calculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i2), Math.abs(i3)));
            if (calculateTimeForDeceleration > 0) {
                vVar.m2545(i2, i3, this.mDecelerateInterpolator, calculateTimeForDeceleration);
            }
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    private final void m7758(View view, r32 r32Var, androidx.recyclerview.widget.v vVar) {
        pt1 pt1Var = (pt1) this.f10873;
        int[] calculateDistanceToFinalSnap = pt1Var.calculateDistanceToFinalSnap(pt1Var.mRecyclerView.getLayoutManager(), view);
        int i2 = calculateDistanceToFinalSnap[0];
        int i3 = calculateDistanceToFinalSnap[1];
        int calculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i2), Math.abs(i3)));
        if (calculateTimeForDeceleration > 0) {
            vVar.m2545(i2, i3, this.mDecelerateInterpolator, calculateTimeForDeceleration);
        }
    }

    @Override // androidx.recyclerview.widget.h
    public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }

    @Override // androidx.recyclerview.widget.h
    public int calculateTimeForScrolling(int i2) {
        return this.f10874 != 0 ? super.calculateTimeForScrolling(i2) : Math.min(100, super.calculateTimeForScrolling(i2));
    }

    @Override // androidx.recyclerview.widget.h, androidx.recyclerview.widget.w
    public final void onTargetFound(View view, r32 r32Var, androidx.recyclerview.widget.v vVar) {
        if (this.f10874 != 0) {
            m7757(view, r32Var, vVar);
        } else {
            m7758(view, r32Var, vVar);
        }
    }
}
