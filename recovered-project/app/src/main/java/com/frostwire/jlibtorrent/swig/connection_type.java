package com.frostwire.jlibtorrent.swig;

import i.ab2;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class connection_type {
    public static final connection_type bittorrent;
    public static final connection_type http_seed;
    private static int swigNext;
    private static connection_type[] swigValues;
    public static final connection_type url_seed;
    private final String swigName;
    private final int swigValue;

    static {
        connection_type connection_typeVar = new connection_type("bittorrent");
        bittorrent = connection_typeVar;
        connection_type connection_typeVar2 = new connection_type("url_seed");
        url_seed = connection_typeVar2;
        connection_type connection_typeVar3 = new connection_type("http_seed");
        http_seed = connection_typeVar3;
        swigValues = new connection_type[]{connection_typeVar, connection_typeVar2, connection_typeVar3};
        swigNext = 0;
    }

    private connection_type(String str) {
        this.swigName = str;
        int i2 = swigNext;
        swigNext = i2 + 1;
        this.swigValue = i2;
    }

    private connection_type(String str, int i2) {
        this.swigName = str;
        this.swigValue = i2;
        swigNext = i2 + 1;
    }

    private connection_type(String str, connection_type connection_typeVar) {
        this.swigName = str;
        int i2 = connection_typeVar.swigValue;
        this.swigValue = i2;
        swigNext = i2 + 1;
    }

    public static connection_type swigToEnum(int i2) {
        connection_type[] connection_typeVarArr = swigValues;
        if (i2 < connection_typeVarArr.length && i2 >= 0) {
            connection_type connection_typeVar = connection_typeVarArr[i2];
            if (connection_typeVar.swigValue == i2) {
                return connection_typeVar;
            }
        }
        int i3 = 0;
        while (true) {
            connection_type[] connection_typeVarArr2 = swigValues;
            if (i3 >= connection_typeVarArr2.length) {
                ab2.AnonymousClass0.m(connection_type.class, "No enum ", " with value ", i2);
                return null;
            }
            connection_type connection_typeVar2 = connection_typeVarArr2[i3];
            if (connection_typeVar2.swigValue == i2) {
                return connection_typeVar2;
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
