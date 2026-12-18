package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import i.g10;
import i.lq0;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class LazyScopeAdapter extends AbstractScopeAdapter {
    private final NotNullLazyValue<MemberScope> lazyScope;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LazyScopeAdapter(lq0 lq0Var) {
        this(null, lq0Var, 1, 0 == true ? 1 : 0);
        lq0Var.getClass();
    }

    public LazyScopeAdapter(StorageManager storageManager, final lq0 lq0Var) {
        storageManager.getClass();
        lq0Var.getClass();
        this.lazyScope = storageManager.createLazyValue(new lq0(lq0Var) { // from class: kotlin.reflect.jvm.internal.impl.resolve.scopes.LazyScopeAdapter$$Lambda$0
            private final lq0 arg$0;

            {
                this.arg$0 = lq0Var;
            }

            @Override // i.lq0
            public Object invoke() {
                MemberScope lazyScope$lambda$0;
                lazyScope$lambda$0 = LazyScopeAdapter.lazyScope$lambda$0(this.arg$0);
                return lazyScope$lambda$0;
            }
        });
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ LazyScopeAdapter(StorageManager storageManager, lq0 lq0Var, int i2, g10 g10Var) {
        this(storageManager, lq0Var);
        if ((i2 & 1) != 0) {
            storageManager = LockBasedStorageManager.NO_LOCKS;
            storageManager.getClass();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MemberScope lazyScope$lambda$0(lq0 lq0Var) {
        MemberScope memberScope = (MemberScope) lq0Var.invoke();
        return memberScope instanceof AbstractScopeAdapter ? ((AbstractScopeAdapter) memberScope).getActualScope() : memberScope;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractScopeAdapter
    public MemberScope getWorkerScope() {
        return (MemberScope) this.lazyScope.invoke();
    }
}
