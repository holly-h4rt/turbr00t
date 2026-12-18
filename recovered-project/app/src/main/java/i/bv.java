package i;

import java.util.List;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class bv implements ag2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final boolean f3437;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final zu f3438 = new Object();

    /* JADX WARN: Type inference failed for: r0v0, types: [i.zu, java.lang.Object] */
    static {
        boolean z = false;
        try {
            Class.forName("org.conscrypt.Conscrypt$Version", false, av.class.getClassLoader());
            if (Conscrypt.isAvailable()) {
                if (av.m3548()) {
                    z = true;
                }
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        f3437 = z;
    }

    @Override // i.ag2
    public final boolean isSupported() {
        return f3437;
    }

    @Override // i.ag2
    /* renamed from: ۦۖۨ */
    public final String mo3473(SSLSocket sSLSocket) {
        if (mo3474(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // i.ag2
    /* renamed from: ۦۖ۫ */
    public final boolean mo3474(SSLSocket sSLSocket) {
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // i.ag2
    /* renamed from: ۦۖ۬ */
    public final void mo3475(SSLSocket sSLSocket, String str, List list) {
        list.getClass();
        if (mo3474(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            Logger logger = lv1.f9168;
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) bu0.m3845(list).toArray(new String[0]));
        }
    }
}
