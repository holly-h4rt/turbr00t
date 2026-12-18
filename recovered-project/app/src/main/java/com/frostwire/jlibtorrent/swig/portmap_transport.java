package com.frostwire.jlibtorrent.swig;

import i.ab2;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class portmap_transport {
    public static final portmap_transport natpmp;
    private static int swigNext;
    private static portmap_transport[] swigValues;
    public static final portmap_transport upnp;
    private final String swigName;
    private final int swigValue;

    static {
        portmap_transport portmap_transportVar = new portmap_transport("natpmp");
        natpmp = portmap_transportVar;
        portmap_transport portmap_transportVar2 = new portmap_transport("upnp");
        upnp = portmap_transportVar2;
        swigValues = new portmap_transport[]{portmap_transportVar, portmap_transportVar2};
        swigNext = 0;
    }

    private portmap_transport(String str) {
        this.swigName = str;
        int i2 = swigNext;
        swigNext = i2 + 1;
        this.swigValue = i2;
    }

    private portmap_transport(String str, int i2) {
        this.swigName = str;
        this.swigValue = i2;
        swigNext = i2 + 1;
    }

    private portmap_transport(String str, portmap_transport portmap_transportVar) {
        this.swigName = str;
        int i2 = portmap_transportVar.swigValue;
        this.swigValue = i2;
        swigNext = i2 + 1;
    }

    public static portmap_transport swigToEnum(int i2) {
        portmap_transport[] portmap_transportVarArr = swigValues;
        if (i2 < portmap_transportVarArr.length && i2 >= 0) {
            portmap_transport portmap_transportVar = portmap_transportVarArr[i2];
            if (portmap_transportVar.swigValue == i2) {
                return portmap_transportVar;
            }
        }
        int i3 = 0;
        while (true) {
            portmap_transport[] portmap_transportVarArr2 = swigValues;
            if (i3 >= portmap_transportVarArr2.length) {
                ab2.AnonymousClass0.m(portmap_transport.class, "No enum ", " with value ", i2);
                return null;
            }
            portmap_transport portmap_transportVar2 = portmap_transportVarArr2[i3];
            if (portmap_transportVar2.swigValue == i2) {
                return portmap_transportVar2;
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
