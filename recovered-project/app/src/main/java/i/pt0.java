package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class pt0 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int f11817;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f11818;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String f11819;

    public pt0(String str, int i2, String str2) {
        this.f11818 = str;
        this.f11817 = i2;
        this.f11819 = str2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HostInfo{host='");
        sb.append(this.f11818);
        sb.append("', port=");
        sb.append(this.f11817);
        sb.append(", tlsHost='");
        return vs1.m9757(sb, this.f11819, "'}");
    }
}
