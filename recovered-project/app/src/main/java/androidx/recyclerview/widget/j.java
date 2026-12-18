package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import i.ws1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class j extends ws1 {
    @Override // i.ws1
    /* renamed from: ۦۖۙ */
    public final int mo2503(View view) {
        r rVar = this.f15897;
        Rect rect = this.f15898;
        rVar.getTransformedBoundingBox(view, true, rect);
        return rect.bottom;
    }

    @Override // i.ws1
    /* renamed from: ۦۖۚ */
    public final int mo2504() {
        return this.f15897.getPaddingTop();
    }

    @Override // i.ws1
    /* renamed from: ۦۖۛ */
    public final int mo2505() {
        r rVar = this.f15897;
        return (rVar.getHeight() - rVar.getPaddingTop()) - rVar.getPaddingBottom();
    }

    @Override // i.ws1
    /* renamed from: ۦۖۜ */
    public final void mo2506(int i2) {
        this.f15897.offsetChildrenVertical(i2);
    }

    @Override // i.ws1
    /* renamed from: ۦۖ۟ */
    public final int mo2507(View view) {
        r rVar = this.f15897;
        Rect rect = this.f15898;
        rVar.getTransformedBoundingBox(view, true, rect);
        return rect.top;
    }

    @Override // i.ws1
    /* renamed from: ۦۖ۠ */
    public final int mo2508(View view) {
        return this.f15897.getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).topMargin;
    }

    @Override // i.ws1
    /* renamed from: ۦۖۡ */
    public final int mo2509() {
        return this.f15897.getHeight();
    }

    @Override // i.ws1
    /* renamed from: ۦۖۢ */
    public final int mo2510(View view) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        return this.f15897.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
    }

    @Override // i.ws1
    /* renamed from: ۦۖۤ */
    public final int mo2511() {
        return this.f15897.getHeightMode();
    }

    @Override // i.ws1
    /* renamed from: ۦۖۥ */
    public final int mo2512() {
        return this.f15897.getWidthMode();
    }

    @Override // i.ws1
    /* renamed from: ۦۖۦ */
    public final int mo2513() {
        r rVar = this.f15897;
        return rVar.getHeight() - rVar.getPaddingBottom();
    }

    @Override // i.ws1
    /* renamed from: ۦۖۧ */
    public final int mo2514() {
        return this.f15897.getPaddingBottom();
    }

    @Override // i.ws1
    /* renamed from: ۦۖۨ */
    public final int mo2515(View view) {
        return this.f15897.getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).bottomMargin;
    }

    @Override // i.ws1
    /* renamed from: ۦۖ۬ */
    public final int mo2516(View view) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        return this.f15897.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
    }
}
