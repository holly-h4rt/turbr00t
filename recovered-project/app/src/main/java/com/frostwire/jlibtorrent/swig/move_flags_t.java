package com.frostwire.jlibtorrent.swig;

import i.ab2;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class move_flags_t {
    public static final move_flags_t always_replace_files;
    public static final move_flags_t dont_replace;
    public static final move_flags_t fail_if_exist;
    public static final move_flags_t reset_save_path;
    public static final move_flags_t reset_save_path_unchecked;
    private static int swigNext;
    private static move_flags_t[] swigValues;
    private final String swigName;
    private final int swigValue;

    static {
        move_flags_t move_flags_tVar = new move_flags_t("always_replace_files");
        always_replace_files = move_flags_tVar;
        move_flags_t move_flags_tVar2 = new move_flags_t("fail_if_exist");
        fail_if_exist = move_flags_tVar2;
        move_flags_t move_flags_tVar3 = new move_flags_t("dont_replace");
        dont_replace = move_flags_tVar3;
        move_flags_t move_flags_tVar4 = new move_flags_t("reset_save_path");
        reset_save_path = move_flags_tVar4;
        move_flags_t move_flags_tVar5 = new move_flags_t("reset_save_path_unchecked");
        reset_save_path_unchecked = move_flags_tVar5;
        swigValues = new move_flags_t[]{move_flags_tVar, move_flags_tVar2, move_flags_tVar3, move_flags_tVar4, move_flags_tVar5};
        swigNext = 0;
    }

    private move_flags_t(String str) {
        this.swigName = str;
        int i2 = swigNext;
        swigNext = i2 + 1;
        this.swigValue = i2;
    }

    private move_flags_t(String str, int i2) {
        this.swigName = str;
        this.swigValue = i2;
        swigNext = i2 + 1;
    }

    private move_flags_t(String str, move_flags_t move_flags_tVar) {
        this.swigName = str;
        int i2 = move_flags_tVar.swigValue;
        this.swigValue = i2;
        swigNext = i2 + 1;
    }

    public static move_flags_t swigToEnum(int i2) {
        move_flags_t[] move_flags_tVarArr = swigValues;
        if (i2 < move_flags_tVarArr.length && i2 >= 0) {
            move_flags_t move_flags_tVar = move_flags_tVarArr[i2];
            if (move_flags_tVar.swigValue == i2) {
                return move_flags_tVar;
            }
        }
        int i3 = 0;
        while (true) {
            move_flags_t[] move_flags_tVarArr2 = swigValues;
            if (i3 >= move_flags_tVarArr2.length) {
                ab2.AnonymousClass0.m(move_flags_t.class, "No enum ", " with value ", i2);
                return null;
            }
            move_flags_t move_flags_tVar2 = move_flags_tVarArr2[i3];
            if (move_flags_tVar2.swigValue == i2) {
                return move_flags_tVar2;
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
