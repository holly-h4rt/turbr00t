package com.frostwire.jlibtorrent.swig;

import i.ab2;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class portmap_protocol {
    public static final portmap_protocol none;
    private static int swigNext;
    private static portmap_protocol[] swigValues;
    public static final portmap_protocol tcp;
    public static final portmap_protocol udp;
    private final String swigName;
    private final int swigValue;

    static {
        portmap_protocol portmap_protocolVar = new portmap_protocol("none");
        none = portmap_protocolVar;
        portmap_protocol portmap_protocolVar2 = new portmap_protocol("tcp");
        tcp = portmap_protocolVar2;
        portmap_protocol portmap_protocolVar3 = new portmap_protocol("udp");
        udp = portmap_protocolVar3;
        swigValues = new portmap_protocol[]{portmap_protocolVar, portmap_protocolVar2, portmap_protocolVar3};
        swigNext = 0;
    }

    private portmap_protocol(String str) {
        this.swigName = str;
        int i2 = swigNext;
        swigNext = i2 + 1;
        this.swigValue = i2;
    }

    private portmap_protocol(String str, int i2) {
        this.swigName = str;
        this.swigValue = i2;
        swigNext = i2 + 1;
    }

    private portmap_protocol(String str, portmap_protocol portmap_protocolVar) {
        this.swigName = str;
        int i2 = portmap_protocolVar.swigValue;
        this.swigValue = i2;
        swigNext = i2 + 1;
    }

    public static portmap_protocol swigToEnum(int i2) {
        portmap_protocol[] portmap_protocolVarArr = swigValues;
        if (i2 < portmap_protocolVarArr.length && i2 >= 0) {
            portmap_protocol portmap_protocolVar = portmap_protocolVarArr[i2];
            if (portmap_protocolVar.swigValue == i2) {
                return portmap_protocolVar;
            }
        }
        int i3 = 0;
        while (true) {
            portmap_protocol[] portmap_protocolVarArr2 = swigValues;
            if (i3 >= portmap_protocolVarArr2.length) {
                ab2.AnonymousClass0.m(portmap_protocol.class, "No enum ", " with value ", i2);
                return null;
            }
            portmap_protocol portmap_protocolVar2 = portmap_protocolVarArr2[i3];
            if (portmap_protocolVar2.swigValue == i2) {
                return portmap_protocolVar2;
            }
            i3++;
        }
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
