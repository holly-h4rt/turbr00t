package i;

import java.util.List;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hi implements ag2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final boolean f6658;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final fi f6659 = new Object();

    /* JADX WARN: Type inference failed for: r0v0, types: [i.fi, java.lang.Object] */
    static {
        boolean z = false;
        try {
            Class.forName("org.bouncycastle.jsse.provider.BouncyCastleJsseProvider", false, gi.class.getClassLoader());
            z = true;
        } catch (ClassNotFoundException unused) {
        }
        f6658 = z;
    }

    @Override // i.ag2
    public final boolean isSupported() {
        return f6658;
    }

    @Override // i.ag2
    /* renamed from: ۦۖۨ */
    public final String mo3473(SSLSocket sSLSocket) {
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null || applicationProtocol.equals("")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // i.ag2
    /* renamed from: ۦۖ۫ */
    public final boolean mo3474(SSLSocket sSLSocket) {
        return false;
    }

    @Override // i.ag2
    /* renamed from: ۦۖ۬ */
    public final void mo3475(SSLSocket sSLSocket, String str, List list) {
        list.getClass();
        if (mo3474(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            Logger logger = lv1.f9168;
            parameters.setApplicationProtocols((String[]) bu0.m3845(list).toArray(new String[0]));
            bCSSLSocket.setParameters(parameters);
        }
    }
}
