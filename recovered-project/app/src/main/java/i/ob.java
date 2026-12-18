package i;

import java.net.Authenticator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ob {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final ThreadLocal f10645 = new ThreadLocal();

    /* JADX WARN: Type inference failed for: r0v1, types: [java.net.Authenticator, org.jsoup.helper.a] */
    static {
        ?? authenticator = new Authenticator();
        authenticator.f18442 = 0;
        Authenticator.setDefault(authenticator);
    }
}
