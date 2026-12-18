package kotlin.reflect.jvm.internal;

import i.a62;
import i.mq0;
import kotlin.Metadata;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a7\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0016\u0010\u0004\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\"\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", "V", "Lkotlin/Function1;", "Ljava/lang/Class;", "compute", "Lkotlin/reflect/jvm/internal/CacheByClass;", "createCache", "(Li/mq0;)Lkotlin/reflect/jvm/internal/CacheByClass;", "", "useClassValue", "Z", "kotlin-reflection"}, k = 2, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CacheByClassKt {
    private static final boolean useClassValue = false;

    static {
        Object a62Var;
        try {
            a62Var = Class.forName("java.lang.ClassValue");
        } catch (Throwable th) {
            a62Var = new a62(th);
        }
        if (!(a62Var instanceof a62)) {
            a62Var = Boolean.TRUE;
        }
        Object obj = Boolean.FALSE;
        if (a62Var instanceof a62) {
            a62Var = obj;
        }
    }

    public static final <V> CacheByClass<V> createCache(mq0 mq0Var) {
        mq0Var.getClass();
        return new ConcurrentHashMapCache(mq0Var);
    }
}
