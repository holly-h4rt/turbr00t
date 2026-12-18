package com.frostwire.jlibtorrent.swig;

import i.ab2;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class metric_type_t {
    public static final metric_type_t counter;
    public static final metric_type_t gauge;
    private static int swigNext;
    private static metric_type_t[] swigValues;
    private final String swigName;
    private final int swigValue;

    static {
        metric_type_t metric_type_tVar = new metric_type_t("counter");
        counter = metric_type_tVar;
        metric_type_t metric_type_tVar2 = new metric_type_t("gauge");
        gauge = metric_type_tVar2;
        swigValues = new metric_type_t[]{metric_type_tVar, metric_type_tVar2};
        swigNext = 0;
    }

    private metric_type_t(String str) {
        this.swigName = str;
        int i2 = swigNext;
        swigNext = i2 + 1;
        this.swigValue = i2;
    }

    private metric_type_t(String str, int i2) {
        this.swigName = str;
        this.swigValue = i2;
        swigNext = i2 + 1;
    }

    private metric_type_t(String str, metric_type_t metric_type_tVar) {
        this.swigName = str;
        int i2 = metric_type_tVar.swigValue;
        this.swigValue = i2;
        swigNext = i2 + 1;
    }

    public static metric_type_t swigToEnum(int i2) {
        metric_type_t[] metric_type_tVarArr = swigValues;
        if (i2 < metric_type_tVarArr.length && i2 >= 0) {
            metric_type_t metric_type_tVar = metric_type_tVarArr[i2];
            if (metric_type_tVar.swigValue == i2) {
                return metric_type_tVar;
            }
        }
        int i3 = 0;
        while (true) {
            metric_type_t[] metric_type_tVarArr2 = swigValues;
            if (i3 >= metric_type_tVarArr2.length) {
                ab2.AnonymousClass0.m(metric_type_t.class, "No enum ", " with value ", i2);
                return null;
            }
            metric_type_t metric_type_tVar2 = metric_type_tVarArr2[i3];
            if (metric_type_tVar2.swigValue == i2) {
                return metric_type_tVar2;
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
