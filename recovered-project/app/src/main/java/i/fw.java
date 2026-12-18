package i;

import android.net.Uri;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fw {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean f5784;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Uri f5785;

    public fw(Uri uri, boolean z) {
        this.f5785 = uri;
        this.f5784 = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (fw.class.equals(obj != null ? obj.getClass() : null)) {
                obj.getClass();
                fw fwVar = (fw) obj;
                if (!this.f5785.equals(fwVar.f5785) || this.f5784 != fwVar.f5784) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f5784) + (this.f5785.hashCode() * 31);
    }
}
