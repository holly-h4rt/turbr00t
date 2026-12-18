package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class id3 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public yc3 f7225;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public String f7226;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof id3) {
            id3 id3Var = (id3) obj;
            if (y21.m9980(this.f7226, id3Var.f7226) && this.f7225 == id3Var.f7225) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f7225.hashCode() + (this.f7226.hashCode() * 31);
    }

    public final String toString() {
        return "IdAndState(id=" + this.f7226 + ", state=" + this.f7225 + ")";
    }
}
