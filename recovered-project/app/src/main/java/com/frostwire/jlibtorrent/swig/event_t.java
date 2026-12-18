package com.frostwire.jlibtorrent.swig;

import i.ab2;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class event_t {
    public static final event_t completed;
    public static final event_t none;
    public static final event_t paused;
    public static final event_t started;
    public static final event_t stopped;
    private static int swigNext;
    private static event_t[] swigValues;
    private final String swigName;
    private final int swigValue;

    static {
        event_t event_tVar = new event_t("none");
        none = event_tVar;
        event_t event_tVar2 = new event_t("completed");
        completed = event_tVar2;
        event_t event_tVar3 = new event_t("started");
        started = event_tVar3;
        event_t event_tVar4 = new event_t("stopped");
        stopped = event_tVar4;
        event_t event_tVar5 = new event_t("paused");
        paused = event_tVar5;
        swigValues = new event_t[]{event_tVar, event_tVar2, event_tVar3, event_tVar4, event_tVar5};
        swigNext = 0;
    }

    private event_t(String str) {
        this.swigName = str;
        int i2 = swigNext;
        swigNext = i2 + 1;
        this.swigValue = i2;
    }

    private event_t(String str, int i2) {
        this.swigName = str;
        this.swigValue = i2;
        swigNext = i2 + 1;
    }

    private event_t(String str, event_t event_tVar) {
        this.swigName = str;
        int i2 = event_tVar.swigValue;
        this.swigValue = i2;
        swigNext = i2 + 1;
    }

    public static event_t swigToEnum(int i2) {
        event_t[] event_tVarArr = swigValues;
        if (i2 < event_tVarArr.length && i2 >= 0) {
            event_t event_tVar = event_tVarArr[i2];
            if (event_tVar.swigValue == i2) {
                return event_tVar;
            }
        }
        int i3 = 0;
        while (true) {
            event_t[] event_tVarArr2 = swigValues;
            if (i3 >= event_tVarArr2.length) {
                ab2.AnonymousClass0.m(event_t.class, "No enum ", " with value ", i2);
                return null;
            }
            event_t event_tVar2 = event_tVarArr2[i3];
            if (event_tVar2.swigValue == i2) {
                return event_tVar2;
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
