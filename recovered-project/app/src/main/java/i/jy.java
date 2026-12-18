package i;

import java.util.LinkedHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class jy {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final LinkedHashMap f8038 = new LinkedHashMap();

    public final boolean equals(Object obj) {
        if (obj instanceof jy) {
            if (y21.m9980(this.f8038, ((jy) obj).f8038)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f8038.hashCode();
    }

    public final String toString() {
        return "CreationExtras(extras=" + this.f8038 + ")";
    }
}
