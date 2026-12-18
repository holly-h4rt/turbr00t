package com.aspsine.multithreaddownload.util;

import android.content.Context;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum Resume {
    NONE(0),
    YES(1),
    NO(2);

    private final int value;

    Resume(int i2) {
        this.value = i2;
    }

    public int getValue() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i2 = this.value;
        return i2 == 1 ? "Yes" : i2 == 2 ? "No" : "N/A";
    }

    public String toString(Context context) {
        int i2;
        int i3 = this.value;
        if (i3 == 1) {
            i2 = R.string.yes;
        } else {
            if (i3 != 2) {
                return "N/A";
            }
            i2 = R.string.no;
        }
        return context.getString(i2);
    }
}
