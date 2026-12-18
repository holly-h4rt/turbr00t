package i;

import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class by2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f3494;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f3495;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String f3496;

    public by2(String str, String str2, String str3) {
        this.f3495 = str;
        this.f3494 = str2;
        this.f3496 = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof by2) {
                by2 by2Var = (by2) obj;
                if (!this.f3495.equals(by2Var.f3495) || !this.f3494.equals(by2Var.f3494) || !this.f3496.equals(by2Var.f3496)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.f3495, this.f3494, this.f3496);
    }

    public final String toString() {
        return this.f3495 + "," + this.f3494 + "," + this.f3496;
    }
}
