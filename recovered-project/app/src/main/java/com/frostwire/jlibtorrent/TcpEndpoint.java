package com.frostwire.jlibtorrent;

import com.frostwire.jlibtorrent.swig.address;
import com.frostwire.jlibtorrent.swig.error_code;
import com.frostwire.jlibtorrent.swig.tcp_endpoint;
import i.f30;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class TcpEndpoint implements Cloneable {
    private final tcp_endpoint endp;

    public TcpEndpoint() {
        this(new tcp_endpoint());
    }

    public TcpEndpoint(Address address, int i2) {
        this(new tcp_endpoint(address.swig(), i2));
    }

    public TcpEndpoint(tcp_endpoint tcp_endpointVar) {
        this.endp = tcp_endpointVar;
    }

    public TcpEndpoint(String str, int i2) {
        error_code error_codeVar = new error_code();
        address from_string = address.from_string(str, error_codeVar);
        if (error_codeVar.value() == 0) {
            this.endp = new tcp_endpoint(from_string, i2);
        } else {
            jk.m6316(error_codeVar.message());
            throw null;
        }
    }

    public Address address() {
        return new Address(this.endp.address());
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public TcpEndpoint m2732clone() {
        return new TcpEndpoint(new tcp_endpoint(this.endp));
    }

    public int port() {
        return this.endp.port();
    }

    public tcp_endpoint swig() {
        return this.endp;
    }

    public String toString() {
        address address = this.endp.address();
        String address2 = new Address(address).toString();
        if (!address.is_v4()) {
            address2 = f30.m5288("[", address2, "]");
        }
        return address2 + ":" + this.endp.port();
    }
}
