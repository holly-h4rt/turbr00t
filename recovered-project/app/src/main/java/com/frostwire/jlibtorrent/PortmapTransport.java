package com.frostwire.jlibtorrent;

import com.frostwire.jlibtorrent.swig.portmap_transport;
import i.ab2;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public enum PortmapTransport {
    NAT_PMP(portmap_transport.natpmp.swigValue()),
    UPNP(portmap_transport.upnp.swigValue());

    private final int swigValue;

    PortmapTransport(int i2) {
        this.swigValue = i2;
    }

    public static PortmapTransport fromSwig(int i2) {
        for (PortmapTransport portmapTransport : (PortmapTransport[]) PortmapTransport.class.getEnumConstants()) {
            if (portmapTransport.swig() == i2) {
                return portmapTransport;
            }
        }
        ab2.AnonymousClass0.m(PortmapTransport.class, "No enum ", " with value ", i2);
        return null;
    }

    public int swig() {
        return this.swigValue;
    }
}
