package com.google.android.material.carousel;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import i.qk0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class HeroCarouselStrategy extends CarouselStrategy {
    private int keylineCount = 0;
    private static final int[] SMALL_COUNTS = {1};
    private static final int[] MEDIUM_COUNTS = {0, 1};

    @Override // com.google.android.material.carousel.CarouselStrategy
    public KeylineState onFirstChildMeasuredWithMargins(Carousel carousel, View view) {
        int[] iArr;
        int[] iArr2;
        float f;
        int[] iArr3;
        int containerHeight = carousel.getContainerHeight();
        if (carousel.isHorizontal()) {
            containerHeight = carousel.getContainerWidth();
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        float f2 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        float measuredWidth = view.getMeasuredWidth() << 1;
        if (carousel.isHorizontal()) {
            f2 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            measuredWidth = view.getMeasuredHeight() << 1;
        }
        float smallItemSizeMin = getSmallItemSizeMin() + f2;
        float max = Math.max(getSmallItemSizeMax() + f2, smallItemSizeMin);
        float f3 = containerHeight;
        float min = Math.min(measuredWidth + f2, f3);
        float m8562 = qk0.m8562((measuredWidth / 3.0f) + f2, smallItemSizeMin + f2, max + f2);
        float f4 = (min + m8562) / 2.0f;
        int[] iArr4 = f3 < 2.0f * smallItemSizeMin ? new int[]{0} : SMALL_COUNTS;
        int max2 = (int) Math.max(1.0d, Math.floor((f3 - (CarouselStrategyHelper.maxValue(r1) * max)) / min));
        int ceil = (((int) Math.ceil(f3 / min)) - max2) + 1;
        int[] iArr5 = new int[ceil];
        for (int i2 = 0; i2 < ceil; i2++) {
            iArr5[i2] = max2 + i2;
        }
        int i3 = carousel.getCarouselAlignment() == 1 ? 1 : 0;
        if (i3 != 0) {
            int[] doubleCounts = CarouselStrategy.doubleCounts(iArr4);
            int[] iArr6 = MEDIUM_COUNTS;
            iArr2 = CarouselStrategy.doubleCounts(iArr6);
            iArr3 = doubleCounts;
            iArr = iArr6;
            f = f3;
        } else {
            iArr = MEDIUM_COUNTS;
            iArr2 = iArr;
            f = f3;
            iArr3 = iArr4;
        }
        Arrangement findLowestCostArrangement = Arrangement.findLowestCostArrangement(f, m8562, smallItemSizeMin, max, iArr3, f4, iArr2, min, iArr5);
        this.keylineCount = findLowestCostArrangement.getItemCount();
        if (findLowestCostArrangement.getItemCount() > carousel.getItemCount()) {
            findLowestCostArrangement = Arrangement.findLowestCostArrangement(f, m8562, smallItemSizeMin, max, iArr4, f4, iArr, min, iArr5);
            i3 = 0;
        }
        return CarouselStrategyHelper.createKeylineState(view.getContext(), f2, containerHeight, findLowestCostArrangement, i3);
    }

    @Override // com.google.android.material.carousel.CarouselStrategy
    public boolean shouldRefreshKeylineState(Carousel carousel, int i2) {
        if (carousel.getCarouselAlignment() == 1) {
            int i3 = this.keylineCount;
            if (i2 < i3) {
                int itemCount = carousel.getItemCount();
                int i4 = this.keylineCount;
                if (itemCount >= i4) {
                    return true;
                }
                i3 = i4;
            }
            if (i2 >= i3 && carousel.getItemCount() < this.keylineCount) {
                return true;
            }
        }
        return false;
    }
}
