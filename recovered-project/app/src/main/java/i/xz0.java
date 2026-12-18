package i;

import android.net.Network;
import android.util.LruCache;
import idm.internet.download.manager.IDMVpnService;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.List;
import javax.net.SocketFactory;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class xz0 extends SocketFactory {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ IDMVpnService f16462;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Network f16463;

    public xz0(IDMVpnService iDMVpnService, Network network) {
        this.f16462 = iDMVpnService;
        this.f16463 = network;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m9958(Socket socket, InetAddress inetAddress, int i2) {
        try {
            socket.connect(new InetSocketAddress(inetAddress, i2), 5000);
        } catch (IOException e) {
            socket.close();
            throw e;
        }
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket() {
        LruCache lruCache = IDMVpnService.f17865;
        return this.f16462.m10755(this.f16463);
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i2) {
        Socket createSocket = createSocket();
        m9959(createSocket, str, i2);
        return createSocket;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i2, InetAddress inetAddress, int i3) {
        Socket createSocket = createSocket();
        try {
            createSocket.bind(new InetSocketAddress(inetAddress, i3));
            m9959(createSocket, str, i2);
            return createSocket;
        } catch (IOException e) {
            createSocket.close();
            throw e;
        }
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i2) {
        Socket createSocket = createSocket();
        m9958(createSocket, inetAddress, i2);
        return createSocket;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i2, InetAddress inetAddress2, int i3) {
        Socket createSocket = createSocket();
        try {
            createSocket.bind(new InetSocketAddress(inetAddress2, i3));
            m9958(createSocket, inetAddress, i2);
            return createSocket;
        } catch (IOException e) {
            createSocket.close();
            throw e;
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m9959(Socket socket, String str, int i2) {
        try {
            List m10740 = IDMVpnService.m10740(str, this.f16463);
            if (m10740.isEmpty()) {
                throw new UnknownHostException(str);
            }
            m9958(socket, (InetAddress) m10740.get(0), i2);
        } catch (IOException e) {
            socket.close();
            throw e;
        }
    }
}
