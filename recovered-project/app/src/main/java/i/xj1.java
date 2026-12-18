package i;

import android.text.TextUtils;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class xj1 implements uj1 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f16301;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public String f16302;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f16303;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof xj1) {
            xj1 xj1Var = (xj1) obj;
            if (TextUtils.equals(this.f16302, xj1Var.f16302) && this.f16301 == xj1Var.f16301 && this.f16303 == xj1Var.f16303) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f16302, Integer.valueOf(this.f16301), Integer.valueOf(this.f16303));
    }
}
