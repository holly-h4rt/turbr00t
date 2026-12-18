package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import i.s53;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class q implements s53 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ r f1507;

    public q(r rVar) {
        this.f1507 = rVar;
    }

    @Override // i.s53
    /* renamed from: ۦۖ۠ */
    public final int mo2521(View view) {
        return this.f1507.getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).bottomMargin;
    }

    @Override // i.s53
    /* renamed from: ۦۖۢ */
    public final View mo2522(int i2) {
        return this.f1507.getChildAt(i2);
    }

    @Override // i.s53
    /* renamed from: ۦۖۨ */
    public final int mo2523() {
        return this.f1507.getPaddingTop();
    }

    @Override // i.s53
    /* renamed from: ۦۖ۫ */
    public final int mo2524(View view) {
        return this.f1507.getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).topMargin;
    }

    @Override // i.s53
    /* renamed from: ۦۖ۬ */
    public final int mo2525() {
        r rVar = this.f1507;
        return rVar.getHeight() - rVar.getPaddingBottom();
    }
}
