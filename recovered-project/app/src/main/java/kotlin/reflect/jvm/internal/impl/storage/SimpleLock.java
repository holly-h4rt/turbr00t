package kotlin.reflect.jvm.internal.impl.storage;

import i.mq0;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public interface SimpleLock {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final DefaultSimpleLock simpleLock(Runnable runnable, mq0 mq0Var) {
            return (runnable == null || mq0Var == null) ? new DefaultSimpleLock(null, 1, null) : new CancellableSimpleLock(runnable, mq0Var);
        }
    }

    void lock();

    void unlock();
}
