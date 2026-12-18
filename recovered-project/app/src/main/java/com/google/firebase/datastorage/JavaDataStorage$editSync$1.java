package com.google.firebase.datastorage;

import i.bx;
import i.hx1;
import i.jk;
import i.mq0;
import i.oq0;
import i.ox1;
import i.pz;
import i.qk0;
import i.sn1;
import i.tx;
import i.uk2;
import i.ux;
import i.y21;
import i.zw2;
import kotlin.Metadata;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Li/tx;", "Li/ox1;", "<anonymous>", "(Li/tx;)Li/ox1;"}, k = 3, mv = {2, 1, 0})
/* loaded from: classes2.dex */
public final class JavaDataStorage$editSync$1 extends uk2 implements oq0 {
    final /* synthetic */ mq0 $transform;
    int label;
    final /* synthetic */ JavaDataStorage this$0;

    /* compiled from: RBMods */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Li/sn1;", "it", "Li/zw2;", "<anonymous>", "(Li/sn1;)V"}, k = 3, mv = {2, 1, 0})
    /* renamed from: com.google.firebase.datastorage.JavaDataStorage$editSync$1$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends uk2 implements oq0 {
        final /* synthetic */ mq0 $transform;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(mq0 mq0Var, bx bxVar) {
            super(2, bxVar);
            this.$transform = mq0Var;
        }

        @Override // i.mg
        public final bx create(Object obj, bx bxVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$transform, bxVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // i.oq0
        public final Object invoke(sn1 sn1Var, bx bxVar) {
            return ((AnonymousClass1) create(sn1Var, bxVar)).invokeSuspend(zw2.f17509);
        }

        @Override // i.mg
        public final Object invokeSuspend(Object obj) {
            if (this.label != 0) {
                jk.m6318("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            qk0.m8597(obj);
            this.$transform.invoke((sn1) this.L$0);
            return zw2.f17509;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaDataStorage$editSync$1(JavaDataStorage javaDataStorage, mq0 mq0Var, bx bxVar) {
        super(2, bxVar);
        this.this$0 = javaDataStorage;
        this.$transform = mq0Var;
    }

    @Override // i.mg
    public final bx create(Object obj, bx bxVar) {
        return new JavaDataStorage$editSync$1(this.this$0, this.$transform, bxVar);
    }

    @Override // i.oq0
    public final Object invoke(tx txVar, bx bxVar) {
        return ((JavaDataStorage$editSync$1) create(txVar, bxVar)).invokeSuspend(zw2.f17509);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0047, code lost:
    
        if (r5 != r1) goto L14;
     */
    @Override // i.mg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ThreadLocal threadLocal;
        ThreadLocal threadLocal2;
        String str;
        ThreadLocal threadLocal3;
        pz pzVar;
        int i2 = this.label;
        Object obj2 = null;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    qk0.m8597(obj);
                    obj2 = (ox1) obj;
                    return obj2;
                }
                str = "call to 'resume' before 'invoke' with coroutine";
                jk.m6318(str);
                return obj2;
            }
            qk0.m8597(obj);
            threadLocal2 = this.this$0.editLock;
            Object obj3 = threadLocal2.get();
            Boolean bool = Boolean.TRUE;
            if (y21.m9980(obj3, bool)) {
                str = "Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ";
                jk.m6318(str);
                return obj2;
            }
            threadLocal3 = this.this$0.editLock;
            threadLocal3.set(bool);
            pzVar = this.this$0.dataStore;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$transform, null);
            this.label = 1;
            obj = pzVar.mo6174(new hx1(anonymousClass1, null, 1), this);
            obj2 = ux.f14912;
        } finally {
            threadLocal = this.this$0.editLock;
            threadLocal.set(Boolean.FALSE);
        }
    }
}
