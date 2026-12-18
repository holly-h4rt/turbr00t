package com.frostwire.jlibtorrent.swig;

import i.ab2;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class storage_mode_t {
    public static final storage_mode_t storage_mode_allocate;
    public static final storage_mode_t storage_mode_sparse;
    private static int swigNext;
    private static storage_mode_t[] swigValues;
    private final String swigName;
    private final int swigValue;

    static {
        storage_mode_t storage_mode_tVar = new storage_mode_t("storage_mode_allocate");
        storage_mode_allocate = storage_mode_tVar;
        storage_mode_t storage_mode_tVar2 = new storage_mode_t("storage_mode_sparse");
        storage_mode_sparse = storage_mode_tVar2;
        swigValues = new storage_mode_t[]{storage_mode_tVar, storage_mode_tVar2};
        swigNext = 0;
    }

    private storage_mode_t(String str) {
        this.swigName = str;
        int i2 = swigNext;
        swigNext = i2 + 1;
        this.swigValue = i2;
    }

    private storage_mode_t(String str, int i2) {
        this.swigName = str;
        this.swigValue = i2;
        swigNext = i2 + 1;
    }

    private storage_mode_t(String str, storage_mode_t storage_mode_tVar) {
        this.swigName = str;
        int i2 = storage_mode_tVar.swigValue;
        this.swigValue = i2;
        swigNext = i2 + 1;
    }

    public static storage_mode_t swigToEnum(int i2) {
        storage_mode_t[] storage_mode_tVarArr = swigValues;
        if (i2 < storage_mode_tVarArr.length && i2 >= 0) {
            storage_mode_t storage_mode_tVar = storage_mode_tVarArr[i2];
            if (storage_mode_tVar.swigValue == i2) {
                return storage_mode_tVar;
            }
        }
        int i3 = 0;
        while (true) {
            storage_mode_t[] storage_mode_tVarArr2 = swigValues;
            if (i3 >= storage_mode_tVarArr2.length) {
                ab2.AnonymousClass0.m(storage_mode_t.class, "No enum ", " with value ", i2);
                return null;
            }
            storage_mode_t storage_mode_tVar2 = storage_mode_tVarArr2[i3];
            if (storage_mode_tVar2.swigValue == i2) {
                return storage_mode_tVar2;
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
