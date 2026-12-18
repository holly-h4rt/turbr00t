package com.frostwire.jlibtorrent.swig;

import i.ab2;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class protocol_version {
    public static final protocol_version NUM;
    public static final protocol_version V1;
    public static final protocol_version V2;
    private static int swigNext;
    private static protocol_version[] swigValues;
    private final String swigName;
    private final int swigValue;

    static {
        protocol_version protocol_versionVar = new protocol_version("V1");
        V1 = protocol_versionVar;
        protocol_version protocol_versionVar2 = new protocol_version("V2");
        V2 = protocol_versionVar2;
        protocol_version protocol_versionVar3 = new protocol_version("NUM");
        NUM = protocol_versionVar3;
        swigValues = new protocol_version[]{protocol_versionVar, protocol_versionVar2, protocol_versionVar3};
        swigNext = 0;
    }

    private protocol_version(String str) {
        this.swigName = str;
        int i2 = swigNext;
        swigNext = i2 + 1;
        this.swigValue = i2;
    }

    private protocol_version(String str, int i2) {
        this.swigName = str;
        this.swigValue = i2;
        swigNext = i2 + 1;
    }

    private protocol_version(String str, protocol_version protocol_versionVar) {
        this.swigName = str;
        int i2 = protocol_versionVar.swigValue;
        this.swigValue = i2;
        swigNext = i2 + 1;
    }

    public static protocol_version swigToEnum(int i2) {
        protocol_version[] protocol_versionVarArr = swigValues;
        if (i2 < protocol_versionVarArr.length && i2 >= 0) {
            protocol_version protocol_versionVar = protocol_versionVarArr[i2];
            if (protocol_versionVar.swigValue == i2) {
                return protocol_versionVar;
            }
        }
        int i3 = 0;
        while (true) {
            protocol_version[] protocol_versionVarArr2 = swigValues;
            if (i3 >= protocol_versionVarArr2.length) {
                ab2.AnonymousClass0.m(protocol_version.class, "No enum ", " with value ", i2);
                return null;
            }
            protocol_version protocol_versionVar2 = protocol_versionVarArr2[i3];
            if (protocol_versionVar2.swigValue == i2) {
                return protocol_versionVar2;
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
