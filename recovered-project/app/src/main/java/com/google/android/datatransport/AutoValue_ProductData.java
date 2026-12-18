package com.google.android.datatransport;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
final class AutoValue_ProductData extends ProductData {
    private final Integer productId;

    public AutoValue_ProductData(Integer num) {
        this.productId = num;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ProductData) {
            ProductData productData = (ProductData) obj;
            Integer num = this.productId;
            if (num != null) {
                return num.equals(productData.getProductId());
            }
            if (productData.getProductId() == null) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.ProductData
    public Integer getProductId() {
        return this.productId;
    }

    public int hashCode() {
        Integer num = this.productId;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ProductData{productId=" + this.productId + "}";
    }
}
