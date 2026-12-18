package com.google.android.datatransport;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public abstract class ProductData {
    public static ProductData withProductId(Integer num) {
        return new AutoValue_ProductData(num);
    }

    public abstract Integer getProductId();
}
