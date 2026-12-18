package kotlin.reflect.jvm.internal.impl.km;

import i.g10;
import i.y21;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class KmTypeProjection {
    public static final Companion Companion = new Companion(null);
    public static final KmTypeProjection STAR = new KmTypeProjection(null, null);
    private KmType type;
    private KmVariance variance;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g10 g10Var) {
            this();
        }
    }

    public KmTypeProjection(KmVariance kmVariance, KmType kmType) {
        this.variance = kmVariance;
        this.type = kmType;
    }

    public final KmVariance component1() {
        return this.variance;
    }

    public final KmType component2() {
        return this.type;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof KmTypeProjection) {
            KmTypeProjection kmTypeProjection = (KmTypeProjection) obj;
            if (this.variance == kmTypeProjection.variance && y21.m9980(this.type, kmTypeProjection.type)) {
                return true;
            }
        }
        return false;
    }

    public final KmType getType() {
        return this.type;
    }

    public final KmVariance getVariance() {
        return this.variance;
    }

    public int hashCode() {
        KmVariance kmVariance = this.variance;
        int hashCode = (kmVariance == null ? 0 : kmVariance.hashCode()) * 31;
        KmType kmType = this.type;
        return hashCode + (kmType != null ? kmType.hashCode() : 0);
    }

    public String toString() {
        return "KmTypeProjection(variance=" + this.variance + ", type=" + this.type + ')';
    }
}
