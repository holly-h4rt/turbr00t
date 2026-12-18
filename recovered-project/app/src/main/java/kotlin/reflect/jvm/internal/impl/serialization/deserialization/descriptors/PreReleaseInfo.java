package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import i.g10;
import i.xf0;
import i.y21;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class PreReleaseInfo {
    public static final Companion Companion = new Companion(null);
    private static final PreReleaseInfo DEFAULT_VISIBLE = new PreReleaseInfo(false, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0);
    private final boolean isInvisible;
    private final List<String> poisoningFeatures;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g10 g10Var) {
            this();
        }
    }

    public PreReleaseInfo(boolean z, List<String> list) {
        list.getClass();
        this.isInvisible = z;
        this.poisoningFeatures = list;
    }

    public /* synthetic */ PreReleaseInfo(boolean z, List list, int i2, g10 g10Var) {
        this(z, (i2 & 2) != 0 ? xf0.f16260 : list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PreReleaseInfo) {
            PreReleaseInfo preReleaseInfo = (PreReleaseInfo) obj;
            if (this.isInvisible == preReleaseInfo.isInvisible && y21.m9980(this.poisoningFeatures, preReleaseInfo.poisoningFeatures)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.poisoningFeatures.hashCode() + (Boolean.hashCode(this.isInvisible) * 31);
    }

    public String toString() {
        return "PreReleaseInfo(isInvisible=" + this.isInvisible + ", poisoningFeatures=" + this.poisoningFeatures + ')';
    }
}
