package com.frostwire.jlibtorrent;

import com.frostwire.jlibtorrent.swig.portmap_protocol;
import i.ab2;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public enum PortmapProtocol {
    NONE(portmap_protocol.none.swigValue()),
    TCP(portmap_protocol.tcp.swigValue()),
    UDP(portmap_protocol.udp.swigValue());

    private final int swigValue;

    PortmapProtocol(int i2) {
        this.swigValue = i2;
    }

    public static PortmapProtocol fromSwig(int i2) {
        for (PortmapProtocol portmapProtocol : (PortmapProtocol[]) PortmapProtocol.class.getEnumConstants()) {
            if (portmapProtocol.swig() == i2) {
                return portmapProtocol;
            }
        }
        ab2.AnonymousClass0.m(PortmapProtocol.class, "No enum ", " with value ", i2);
        return null;
    }

    public int swig() {
        return this.swigValue;
    }
}
