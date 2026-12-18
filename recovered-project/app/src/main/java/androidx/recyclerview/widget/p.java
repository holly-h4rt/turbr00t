package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import i.s53;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class p implements s53 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ r f1506;

    public p(r rVar) {
        this.f1506 = rVar;
    }

    @Override // i.s53
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final int mo2521(View view) {
        return this.f1506.getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).rightMargin;
    }

    @Override // i.s53
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final View mo2522(int i2) {
        return this.f1506.getChildAt(i2);
    }

    @Override // i.s53
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int mo2523() {
        return this.f1506.getPaddingLeft();
    }

    @Override // i.s53
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int mo2524(View view) {
        return this.f1506.getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).leftMargin;
    }

    @Override // i.s53
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int mo2525() {
        r rVar = this.f1506;
        return rVar.getWidth() - rVar.getPaddingRight();
    }
}
