package kotlin.reflect.jvm.internal.impl.descriptors;

import i.a42;
import i.dz1;
import i.g10;
import i.lq0;
import i.mq0;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ScopesHolderForClass<T extends MemberScope> {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {a42.f2510.property1(new dz1(ScopesHolderForClass.class, "scopeForOwnerModule", "getScopeForOwnerModule()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0))};
    public static final Companion Companion = new Companion(null);
    private final ClassDescriptor classDescriptor;
    private final KotlinTypeRefiner kotlinTypeRefinerForOwnerModule;
    private final mq0 scopeFactory;
    private final NotNullLazyValue scopeForOwnerModule$delegate;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g10 g10Var) {
            this();
        }

        public final <T extends MemberScope> ScopesHolderForClass<T> create(ClassDescriptor classDescriptor, StorageManager storageManager, KotlinTypeRefiner kotlinTypeRefiner, mq0 mq0Var) {
            classDescriptor.getClass();
            storageManager.getClass();
            kotlinTypeRefiner.getClass();
            mq0Var.getClass();
            return new ScopesHolderForClass<>(classDescriptor, storageManager, mq0Var, kotlinTypeRefiner, null);
        }
    }

    private ScopesHolderForClass(ClassDescriptor classDescriptor, StorageManager storageManager, mq0 mq0Var, KotlinTypeRefiner kotlinTypeRefiner) {
        this.classDescriptor = classDescriptor;
        this.scopeFactory = mq0Var;
        this.kotlinTypeRefinerForOwnerModule = kotlinTypeRefiner;
        this.scopeForOwnerModule$delegate = storageManager.createLazyValue(new lq0(this) { // from class: kotlin.reflect.jvm.internal.impl.descriptors.ScopesHolderForClass$$Lambda$0
            private final ScopesHolderForClass arg$0;

            {
                this.arg$0 = this;
            }

            @Override // i.lq0
            public Object invoke() {
                MemberScope scopeForOwnerModule_delegate$lambda$0;
                scopeForOwnerModule_delegate$lambda$0 = ScopesHolderForClass.scopeForOwnerModule_delegate$lambda$0(this.arg$0);
                return scopeForOwnerModule_delegate$lambda$0;
            }
        });
    }

    public /* synthetic */ ScopesHolderForClass(ClassDescriptor classDescriptor, StorageManager storageManager, mq0 mq0Var, KotlinTypeRefiner kotlinTypeRefiner, g10 g10Var) {
        this(classDescriptor, storageManager, mq0Var, kotlinTypeRefiner);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MemberScope getScope$lambda$0(ScopesHolderForClass scopesHolderForClass, KotlinTypeRefiner kotlinTypeRefiner) {
        return (MemberScope) scopesHolderForClass.scopeFactory.invoke(kotlinTypeRefiner);
    }

    private final T getScopeForOwnerModule() {
        return (T) StorageKt.getValue(this.scopeForOwnerModule$delegate, this, (KProperty<?>) $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MemberScope scopeForOwnerModule_delegate$lambda$0(ScopesHolderForClass scopesHolderForClass) {
        return (MemberScope) scopesHolderForClass.scopeFactory.invoke(scopesHolderForClass.kotlinTypeRefinerForOwnerModule);
    }

    public final T getScope(final KotlinTypeRefiner kotlinTypeRefiner) {
        kotlinTypeRefiner.getClass();
        if (kotlinTypeRefiner.isRefinementNeededForModule(DescriptorUtilsKt.getModule(this.classDescriptor))) {
            TypeConstructor typeConstructor = this.classDescriptor.getTypeConstructor();
            typeConstructor.getClass();
            if (kotlinTypeRefiner.isRefinementNeededForTypeConstructor(typeConstructor)) {
                return (T) kotlinTypeRefiner.getOrPutScopeForClass(this.classDescriptor, new lq0(this, kotlinTypeRefiner) { // from class: kotlin.reflect.jvm.internal.impl.descriptors.ScopesHolderForClass$$Lambda$1
                    private final ScopesHolderForClass arg$0;
                    private final KotlinTypeRefiner arg$1;

                    {
                        this.arg$0 = this;
                        this.arg$1 = kotlinTypeRefiner;
                    }

                    @Override // i.lq0
                    public Object invoke() {
                        MemberScope scope$lambda$0;
                        scope$lambda$0 = ScopesHolderForClass.getScope$lambda$0(this.arg$0, this.arg$1);
                        return scope$lambda$0;
                    }
                });
            }
        }
        return getScopeForOwnerModule();
    }
}
