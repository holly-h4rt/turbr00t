package com.google.android.gms.common.internal.safeparcel;

import android.os.Parcelable;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public interface SafeParcelable extends Parcelable {
    public static final String NULL = "SAFE_PARCELABLE_NULL_STRING";

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public @interface Class {
        String creator();

        boolean creatorIsFinal() default true;

        boolean doNotParcelTypeDefaultValues() default false;

        boolean validate() default false;
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public @interface Constructor {
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public @interface Field {
        String defaultValue() default "SAFE_PARCELABLE_NULL_STRING";

        String defaultValueUnchecked() default "SAFE_PARCELABLE_NULL_STRING";

        String getter() default "SAFE_PARCELABLE_NULL_STRING";

        int id();

        String type() default "SAFE_PARCELABLE_NULL_STRING";
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public @interface Indicator {
        String getter() default "SAFE_PARCELABLE_NULL_STRING";
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public @interface Param {
        int id();
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public @interface RemovedParam {
        String defaultValue() default "SAFE_PARCELABLE_NULL_STRING";

        String defaultValueUnchecked() default "SAFE_PARCELABLE_NULL_STRING";

        int id();
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public @interface Reserved {
        int[] value();
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public @interface VersionField {
        String getter() default "SAFE_PARCELABLE_NULL_STRING";

        int id();

        String type() default "SAFE_PARCELABLE_NULL_STRING";
    }
}
