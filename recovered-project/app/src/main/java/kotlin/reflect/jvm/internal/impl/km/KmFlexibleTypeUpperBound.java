package kotlin.reflect.jvm.internal.impl.km;

import i.g10;
import i.y21;
import i.zw1;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class KmFlexibleTypeUpperBound {
    public static final Companion Companion = new Companion(null);
    private KmType type;
    private String typeFlexibilityId;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g10 g10Var) {
            this();
        }
    }

    public KmFlexibleTypeUpperBound(KmType kmType, String str) {
        kmType.getClass();
        this.type = kmType;
        this.typeFlexibilityId = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof KmFlexibleTypeUpperBound) {
            KmFlexibleTypeUpperBound kmFlexibleTypeUpperBound = (KmFlexibleTypeUpperBound) obj;
            if (y21.m9980(this.type, kmFlexibleTypeUpperBound.type) && y21.m9980(this.typeFlexibilityId, kmFlexibleTypeUpperBound.typeFlexibilityId)) {
                return true;
            }
        }
        return false;
    }

    public final KmType getType() {
        return this.type;
    }

    public final String getTypeFlexibilityId() {
        return this.typeFlexibilityId;
    }

    public int hashCode() {
        int hashCode = this.type.hashCode() * 31;
        String str = this.typeFlexibilityId;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("KmFlexibleTypeUpperBound(type=");
        sb.append(this.type);
        sb.append(", typeFlexibilityId=");
        return zw1.m10446(sb, this.typeFlexibilityId, ')');
    }
}
