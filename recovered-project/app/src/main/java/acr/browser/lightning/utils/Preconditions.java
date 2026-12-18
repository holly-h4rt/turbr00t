package acr.browser.lightning.utils;

import i.jw0;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class Preconditions {
    public static void checkNonNull(Object obj) {
        if (obj == null) {
            jw0.m6363("Object must not be null");
        }
    }
}
