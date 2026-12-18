package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum qz1 {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic"),
    HTTP_3("h3");


    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final bu0 f12619 = new bu0(22, 0);

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final String f12625;

    qz1(String str) {
        this.f12625 = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f12625;
    }
}
