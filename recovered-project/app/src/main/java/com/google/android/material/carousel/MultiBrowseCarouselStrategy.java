package com.google.android.material.carousel;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import i.qk0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class MultiBrowseCarouselStrategy extends CarouselStrategy {
    private int keylineCount = 0;
    private static final int[] SMALL_COUNTS = {1};
    private static final int[] MEDIUM_COUNTS = {1, 0};

    public boolean ensureArrangementFitsItemCount(Arrangement arrangement, int i2) {
        int itemCount = arrangement.getItemCount() - i2;
        boolean z = itemCount > 0 && (arrangement.smallCount > 0 || arrangement.mediumCount > 1);
        while (itemCount > 0) {
            int i3 = arrangement.smallCount;
            if (i3 > 0) {
                arrangement.smallCount = i3 - 1;
            } else {
                int i4 = arrangement.mediumCount;
                if (i4 > 1) {
                    arrangement.mediumCount = i4 - 1;
                }
            }
            itemCount--;
        }
        return z;
    }

    @Override // com.google.android.material.carousel.CarouselStrategy
    public KeylineState onFirstChildMeasuredWithMargins(Carousel carousel, View view) {
        boolean z;
        int containerHeight = carousel.getContainerHeight();
        if (carousel.isHorizontal()) {
            containerHeight = carousel.getContainerWidth();
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        float f = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        float measuredHeight = view.getMeasuredHeight();
        if (carousel.isHorizontal()) {
            f = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            measuredHeight = view.getMeasuredWidth();
        }
        float smallItemSizeMin = getSmallItemSizeMin() + f;
        float max = Math.max(getSmallItemSizeMax() + f, smallItemSizeMin);
        float f2 = containerHeight;
        float min = Math.min(measuredHeight + f, f2);
        float m8562 = qk0.m8562((measuredHeight / 3.0f) + f, smallItemSizeMin + f, max + f);
        float f3 = (min + m8562) / 2.0f;
        int[] iArr = SMALL_COUNTS;
        float f4 = 2.0f * smallItemSizeMin;
        if (f2 <= f4) {
            iArr = new int[]{0};
        }
        int[] iArr2 = MEDIUM_COUNTS;
        if (carousel.getCarouselAlignment() == 1) {
            iArr = CarouselStrategy.doubleCounts(iArr);
            iArr2 = CarouselStrategy.doubleCounts(iArr2);
        }
        int[] iArr3 = iArr2;
        int[] iArr4 = iArr;
        float f5 = f;
        int max2 = (int) Math.max(1.0d, Math.floor(((f2 - (CarouselStrategyHelper.maxValue(iArr3) * f3)) - (CarouselStrategyHelper.maxValue(iArr4) * max)) / min));
        int ceil = (int) Math.ceil(f2 / min);
        int i2 = (ceil - max2) + 1;
        int[] iArr5 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            iArr5[i3] = ceil - i3;
        }
        Arrangement findLowestCostArrangement = Arrangement.findLowestCostArrangement(f2, m8562, smallItemSizeMin, max, iArr4, f3, iArr3, min, iArr5);
        this.keylineCount = findLowestCostArrangement.getItemCount();
        boolean ensureArrangementFitsItemCount = ensureArrangementFitsItemCount(findLowestCostArrangement, carousel.getItemCount());
        int i4 = findLowestCostArrangement.mediumCount;
        if (i4 == 0 && findLowestCostArrangement.smallCount == 0 && f2 > f4) {
            findLowestCostArrangement.smallCount = 1;
            z = true;
        } else {
            z = ensureArrangementFitsItemCount;
        }
        if (z) {
            findLowestCostArrangement = Arrangement.findLowestCostArrangement(f2, m8562, smallItemSizeMin, max, new int[]{findLowestCostArrangement.smallCount}, f3, new int[]{i4}, min, new int[]{findLowestCostArrangement.largeCount});
        }
        return CarouselStrategyHelper.createKeylineState(view.getContext(), f5, containerHeight, findLowestCostArrangement, carousel.getCarouselAlignment());
    }

    @Override // com.google.android.material.carousel.CarouselStrategy
    public boolean shouldRefreshKeylineState(Carousel carousel, int i2) {
        int i3 = this.keylineCount;
        if (i2 < i3) {
            int itemCount = carousel.getItemCount();
            int i4 = this.keylineCount;
            if (itemCount < i4) {
                i3 = i4;
            }
        }
        return i2 >= i3 && carousel.getItemCount() < this.keylineCount;
    }
}
