package com.frostwire.jlibtorrent;

import com.frostwire.jlibtorrent.swig.address;
import com.frostwire.jlibtorrent.swig.error_code;
import com.frostwire.jlibtorrent.swig.udp_endpoint;
import i.jk;
import i.zw1;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class UdpEndpoint implements Cloneable {
    private final udp_endpoint endp;

    public UdpEndpoint() {
        this(new udp_endpoint());
    }

    public UdpEndpoint(Address address, int i2) {
        this(new udp_endpoint(address.swig(), i2));
    }

    public UdpEndpoint(udp_endpoint udp_endpointVar) {
        this.endp = udp_endpointVar;
    }

    public UdpEndpoint(String str, int i2) {
        error_code error_codeVar = new error_code();
        address from_string = address.from_string(str, error_codeVar);
        if (error_codeVar.value() == 0) {
            this.endp = new udp_endpoint(from_string, i2);
        } else {
            jk.m6316(error_codeVar.message());
            throw null;
        }
    }

    public Address address() {
        return new Address(this.endp.address());
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public UdpEndpoint m2735clone() {
        return new UdpEndpoint(new udp_endpoint(this.endp));
    }

    public int port() {
        return this.endp.port();
    }

    public udp_endpoint swig() {
        return this.endp;
    }

    public String toString() {
        return zw1.m10445("udp://", this.endp.address().to_string(), ":", this.endp.port());
    }
}
