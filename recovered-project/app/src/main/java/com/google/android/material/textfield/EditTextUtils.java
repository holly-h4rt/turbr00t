package com.google.android.material.textfield;

import android.widget.EditText;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
class EditTextUtils {
    private EditTextUtils() {
    }

    public static boolean isEditable(EditText editText) {
        return editText.getInputType() != 0;
    }
}
