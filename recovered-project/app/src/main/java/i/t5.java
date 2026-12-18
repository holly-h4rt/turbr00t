package i;

import android.net.ssl.SSLSockets;
import java.io.IOException;
import java.util.List;
import java.util.logging.Logger;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class t5 implements ag2 {
    @Override // i.ag2
    public final boolean isSupported() {
        Logger logger = lv1.f9168;
        return true;
    }

    @Override // i.ag2
    /* renamed from: ۦۖۨ */
    public final String mo3473(SSLSocket sSLSocket) {
        try {
            String applicationProtocol = sSLSocket.getApplicationProtocol();
            if (applicationProtocol != null) {
                if (!applicationProtocol.equals("")) {
                    return applicationProtocol;
                }
            }
        } catch (UnsupportedOperationException unused) {
        }
        return null;
    }

    @Override // i.ag2
    /* renamed from: ۦۖ۫ */
    public final boolean mo3474(SSLSocket sSLSocket) {
        return SSLSockets.isSupportedSocket(sSLSocket);
    }

    @Override // i.ag2
    /* renamed from: ۦۖ۬ */
    public final void mo3475(SSLSocket sSLSocket, String str, List list) {
        list.getClass();
        try {
            SSLSockets.setUseSessionTickets(sSLSocket, true);
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            Logger logger = lv1.f9168;
            sSLParameters.setApplicationProtocols((String[]) bu0.m3845(list).toArray(new String[0]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalArgumentException e) {
            throw new IOException("Android internal error", e);
        }
    }
}
