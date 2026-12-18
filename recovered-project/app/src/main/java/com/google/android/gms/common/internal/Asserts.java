package com.google.android.gms.common.internal;

import android.os.Looper;
import i.jk;
import i.zw1;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class Asserts {
    private Asserts() {
        throw new AssertionError("Uninstantiable");
    }

    public static void checkMainThread(String str) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            String valueOf = String.valueOf(Thread.currentThread());
            String valueOf2 = String.valueOf(Looper.getMainLooper().getThread());
            StringBuilder sb = new StringBuilder(valueOf2.length() + valueOf.length() + 56 + 1);
            zw1.m10434(sb, "checkMainThread: current thread ", valueOf, " IS NOT the main thread ", valueOf2);
            sb.append("!");
            jk.m6318(str);
        }
    }

    public static void checkNotMainThread(String str) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            String valueOf = String.valueOf(Thread.currentThread());
            String valueOf2 = String.valueOf(Looper.getMainLooper().getThread());
            StringBuilder sb = new StringBuilder(valueOf2.length() + valueOf.length() + 55 + 1);
            zw1.m10434(sb, "checkNotMainThread: current thread ", valueOf, " IS the main thread ", valueOf2);
            sb.append("!");
            jk.m6318(str);
        }
    }

    public static void checkNotNull(Object obj) {
        if (obj == null) {
            jk.m6316("null reference");
        }
    }

    public static void checkNotNull(Object obj, Object obj2) {
        if (obj == null) {
            throw new IllegalArgumentException(String.valueOf(obj2));
        }
    }

    public static void checkNull(Object obj) {
        if (obj != null) {
            jk.m6316("non-null reference");
        }
    }

    public static void checkNull(Object obj, Object obj2) {
        if (obj != null) {
            throw new IllegalArgumentException(String.valueOf(obj2));
        }
    }

    public static void checkState(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    public static void checkState(boolean z, Object obj) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }
}
