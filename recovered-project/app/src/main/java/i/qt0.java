package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qt0 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final long f12505;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final int f12506;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final long f12507;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f12508;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f12509;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String f12510;

    public qt0(int i2, int i3, String str, String str2, long j, long j2) {
        this.f12509 = i3;
        this.f12508 = str;
        this.f12510 = str2;
        this.f12507 = j;
        this.f12505 = j2;
        this.f12506 = i2;
    }

    public qt0(int i2, long j, String str, String str2) {
        this.f12506 = 1;
        this.f12509 = i2;
        this.f12508 = str;
        this.f12510 = str2;
        this.f12507 = 0L;
        this.f12505 = j;
        try {
            this.f12506 = new lx0(str2).f9191.getName().equalsIgnoreCase("hosts-online.txt") ? 3 : 4;
        } catch (Throwable unused) {
            this.f12506 = 4;
        }
    }
}
