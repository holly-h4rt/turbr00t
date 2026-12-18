package org.jsoup.internal;

import i.w4;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class Functions {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final w4 f18471 = new w4(6);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final w4 f18470 = new w4(7);

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final w4 f18472 = new w4(8);

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final w4 f18469 = new w4(9);

    public static <T, K, V> Function<T, IdentityHashMap<K, V>> identityMapFunction() {
        return f18469;
    }

    public static <T, U> Function<T, List<U>> listFunction() {
        return f18471;
    }

    public static <T, K, V> Function<T, Map<K, V>> mapFunction() {
        return f18472;
    }

    public static <T, U> Function<T, Set<U>> setFunction() {
        return f18470;
    }
}
