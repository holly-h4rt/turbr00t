package com.google.android.datatransport.runtime.dagger.internal;

import i.jk;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class Preconditions {
    private Preconditions() {
    }

    public static <T> void checkBuilderRequirement(T t, Class<T> cls) {
        if (t != null) {
            return;
        }
        throw new IllegalStateException(cls.getCanonicalName() + " must be set");
    }

    public static <T> T checkNotNull(T t) {
        t.getClass();
        return t;
    }

    public static <T> T checkNotNull(T t, String str) {
        if (t != null) {
            return t;
        }
        jk.m6313(str);
        return null;
    }

    public static <T> T checkNotNull(T t, String str, Object obj) {
        String str2;
        if (t != null) {
            return t;
        }
        if (!str.contains("%s")) {
            str2 = "errorMessageTemplate has no format specifiers";
        } else {
            if (str.indexOf("%s") == str.lastIndexOf("%s")) {
                if (obj instanceof Class) {
                    obj = ((Class) obj).getCanonicalName();
                }
                jk.m6313(str.replace("%s", String.valueOf(obj)));
                return null;
            }
            str2 = "errorMessageTemplate has more than one format specifier";
        }
        jk.m6316(str2);
        return null;
    }

    public static <T> T checkNotNullFromComponent(T t) {
        if (t != null) {
            return t;
        }
        jk.m6313("Cannot return null from a non-@Nullable component method");
        return null;
    }

    public static <T> T checkNotNullFromProvides(T t) {
        if (t != null) {
            return t;
        }
        jk.m6313("Cannot return null from a non-@Nullable @Provides method");
        return null;
    }
}
