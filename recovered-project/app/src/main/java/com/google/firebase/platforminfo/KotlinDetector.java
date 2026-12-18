package com.google.firebase.platforminfo;

import i.o71;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class KotlinDetector {
    private KotlinDetector() {
    }

    public static String detectVersion() {
        try {
            return o71.f10597.toString();
        } catch (NoClassDefFoundError unused) {
            return null;
        }
    }
}
