package kotlin.reflect.jvm.internal.impl.storage;

import i.lq0;
import i.mq0;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public interface StorageManager {
    <T> T compute(lq0 lq0Var);

    <K, V> CacheWithNotNullValues<K, V> createCacheWithNotNullValues();

    <K, V> CacheWithNullableValues<K, V> createCacheWithNullableValues();

    <T> NotNullLazyValue<T> createLazyValue(lq0 lq0Var);

    <T> NotNullLazyValue<T> createLazyValueWithPostCompute(lq0 lq0Var, mq0 mq0Var, mq0 mq0Var2);

    <K, V> MemoizedFunctionToNotNull<K, V> createMemoizedFunction(mq0 mq0Var);

    <K, V> MemoizedFunctionToNullable<K, V> createMemoizedFunctionWithNullableValues(mq0 mq0Var);

    <T> NullableLazyValue<T> createNullableLazyValue(lq0 lq0Var);

    <T> NotNullLazyValue<T> createRecursionTolerantLazyValue(lq0 lq0Var, T t);
}
