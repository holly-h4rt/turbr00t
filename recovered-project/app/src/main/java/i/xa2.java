package i;

import java.util.Objects;
import org.jsoup.helper.Validate;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class xa2 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f16161;

    public xa2(String str) {
        Validate.notNull(str);
        this.f16161 = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f16161, ((xa2) obj).f16161);
    }

    public final int hashCode() {
        return this.f16161.hashCode();
    }

    public final String toString() {
        return this.f16161;
    }
}
