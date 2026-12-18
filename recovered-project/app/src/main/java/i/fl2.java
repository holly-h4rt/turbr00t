package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fl2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int f5664;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f5665;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int f5666;

    public fl2(String str, int i2, int i3) {
        str.getClass();
        this.f5665 = str;
        this.f5664 = i2;
        this.f5666 = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof fl2) {
            fl2 fl2Var = (fl2) obj;
            if (y21.m9980(this.f5665, fl2Var.f5665) && this.f5664 == fl2Var.f5664 && this.f5666 == fl2Var.f5666) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f5666) + ((Integer.hashCode(this.f5664) + (this.f5665.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SystemIdInfo(workSpecId=");
        sb.append(this.f5665);
        sb.append(", generation=");
        sb.append(this.f5664);
        sb.append(", systemId=");
        return vs1.m9731(sb, this.f5666, ")");
    }
}
