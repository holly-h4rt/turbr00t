package com.frostwire.jlibtorrent.alerts;

import com.frostwire.jlibtorrent.swig.socket_type_t;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public enum SocketType {
    TCP(socket_type_t.tcp.swigValue()),
    SOCKS5(socket_type_t.socks5.swigValue()),
    HTTP(socket_type_t.http.swigValue()),
    UTP(socket_type_t.utp.swigValue()),
    I2P(socket_type_t.i2p.swigValue()),
    TCP_SSL(socket_type_t.tcp_ssl.swigValue()),
    SOCKS5_SSL(socket_type_t.socks5_ssl.swigValue()),
    HTTP_SSL(socket_type_t.http_ssl.swigValue()),
    UTP_SSL(socket_type_t.utp_ssl.swigValue()),
    UNKNOWN(-1);

    private final int swigValue;

    SocketType(int i2) {
        this.swigValue = i2;
    }

    public static SocketType fromSwig(int i2) {
        for (SocketType socketType : (SocketType[]) SocketType.class.getEnumConstants()) {
            if (socketType.swig() == i2) {
                return socketType;
            }
        }
        return UNKNOWN;
    }

    public int swig() {
        return this.swigValue;
    }
}
