package com.google.android.material.carousel;

import android.graphics.RectF;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
interface Maskable {
    RectF getMaskRectF();

    float getMaskXPercentage();

    void setMaskRectF(RectF rectF);

    void setMaskXPercentage(float f);

    void setOnMaskChangedListener(OnMaskChangedListener onMaskChangedListener);
}
