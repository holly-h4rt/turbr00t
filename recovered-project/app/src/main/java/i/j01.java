package i;

import java.net.Proxy;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class j01 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final String f7480;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final String f7481;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f7482;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f7483;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public Proxy.Type f7484;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int f7485;

    public j01(Proxy.Type type, int i2, String str, int i3, String str2, String str3) {
        Proxy.Type type2 = Proxy.Type.DIRECT;
        this.f7484 = type;
        this.f7483 = str;
        this.f7485 = i3;
        this.f7480 = str2;
        this.f7481 = str3;
        this.f7482 = i2;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean m6181() {
        return (d43.m4749(this.f7483) || this.f7485 <= 0 || this.f7484 == Proxy.Type.DIRECT) ? false : true;
    }
}
