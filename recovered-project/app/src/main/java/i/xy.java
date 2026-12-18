package i;

import java.util.Objects;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class xy {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f16449;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f16450;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Set f16451;

    public xy(String str, String str2, Set set) {
        this.f16450 = str;
        this.f16449 = str2;
        this.f16451 = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof xy) {
            xy xyVar = (xy) obj;
            if (Objects.equals(this.f16450, xyVar.f16450) && Objects.equals(this.f16449, xyVar.f16449) && Objects.equals(this.f16451, xyVar.f16451)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f16450, this.f16449, this.f16451);
    }
}
