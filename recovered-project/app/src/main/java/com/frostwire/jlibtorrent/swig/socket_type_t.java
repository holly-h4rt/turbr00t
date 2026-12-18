package com.frostwire.jlibtorrent.swig;

import i.ab2;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class socket_type_t {
    public static final socket_type_t http;
    public static final socket_type_t http_ssl;
    public static final socket_type_t i2p;
    public static final socket_type_t socks5;
    public static final socket_type_t socks5_ssl;
    private static int swigNext;
    private static socket_type_t[] swigValues;
    public static final socket_type_t tcp;
    public static final socket_type_t tcp_ssl;
    public static final socket_type_t utp;
    public static final socket_type_t utp_ssl;
    private final String swigName;
    private final int swigValue;

    static {
        socket_type_t socket_type_tVar = new socket_type_t("tcp");
        tcp = socket_type_tVar;
        socket_type_t socket_type_tVar2 = new socket_type_t("socks5");
        socks5 = socket_type_tVar2;
        socket_type_t socket_type_tVar3 = new socket_type_t("http");
        http = socket_type_tVar3;
        socket_type_t socket_type_tVar4 = new socket_type_t("utp");
        utp = socket_type_tVar4;
        socket_type_t socket_type_tVar5 = new socket_type_t("i2p");
        i2p = socket_type_tVar5;
        socket_type_t socket_type_tVar6 = new socket_type_t("tcp_ssl");
        tcp_ssl = socket_type_tVar6;
        socket_type_t socket_type_tVar7 = new socket_type_t("socks5_ssl");
        socks5_ssl = socket_type_tVar7;
        socket_type_t socket_type_tVar8 = new socket_type_t("http_ssl");
        http_ssl = socket_type_tVar8;
        socket_type_t socket_type_tVar9 = new socket_type_t("utp_ssl");
        utp_ssl = socket_type_tVar9;
        swigValues = new socket_type_t[]{socket_type_tVar, socket_type_tVar2, socket_type_tVar3, socket_type_tVar4, socket_type_tVar5, socket_type_tVar6, socket_type_tVar7, socket_type_tVar8, socket_type_tVar9};
        swigNext = 0;
    }

    private socket_type_t(String str) {
        this.swigName = str;
        int i2 = swigNext;
        swigNext = i2 + 1;
        this.swigValue = i2;
    }

    private socket_type_t(String str, int i2) {
        this.swigName = str;
        this.swigValue = i2;
        swigNext = i2 + 1;
    }

    private socket_type_t(String str, socket_type_t socket_type_tVar) {
        this.swigName = str;
        int i2 = socket_type_tVar.swigValue;
        this.swigValue = i2;
        swigNext = i2 + 1;
    }

    public static socket_type_t swigToEnum(int i2) {
        socket_type_t[] socket_type_tVarArr = swigValues;
        if (i2 < socket_type_tVarArr.length && i2 >= 0) {
            socket_type_t socket_type_tVar = socket_type_tVarArr[i2];
            if (socket_type_tVar.swigValue == i2) {
                return socket_type_tVar;
            }
        }
        int i3 = 0;
        while (true) {
            socket_type_t[] socket_type_tVarArr2 = swigValues;
            if (i3 >= socket_type_tVarArr2.length) {
                ab2.AnonymousClass0.m(socket_type_t.class, "No enum ", " with value ", i2);
                return null;
            }
            socket_type_t socket_type_tVar2 = socket_type_tVarArr2[i3];
            if (socket_type_tVar2.swigValue == i2) {
                return socket_type_tVar2;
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
