package i;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class bg2 extends oa {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Socket f3257;

    public bg2(Socket socket) {
        this.f3257 = socket;
    }

    @Override // i.oa
    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void mo3787() {
        Socket socket = this.f3257;
        try {
            socket.close();
        } catch (AssertionError e) {
            if (!se3.m9155(e)) {
                throw e;
            }
            Logger logger = se3.f13463;
            Level level = Level.WARNING;
            Objects.toString(socket);
            logger.getClass();
        } catch (Exception unused) {
            Logger logger2 = se3.f13463;
            Level level2 = Level.WARNING;
            Objects.toString(socket);
            logger2.getClass();
        }
    }

    @Override // i.oa
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final IOException mo3788(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }
}
