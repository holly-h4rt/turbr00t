package com.google.firebase.datastorage;

import i.bx;
import i.hx1;
import i.jk;
import i.mx1;
import i.oq0;
import i.pz;
import i.qk0;
import i.sn1;
import i.tx;
import i.uk2;
import i.ux;
import i.zw2;
import kotlin.Metadata;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Li/tx;", "Li/ox1;", "<anonymous>", "(Li/tx;)Li/ox1;"}, k = 3, mv = {2, 1, 0})
/* loaded from: classes2.dex */
public final class JavaDataStorage$putSync$1 extends uk2 implements oq0 {
    final /* synthetic */ mx1 $key;
    final /* synthetic */ T $value;
    int label;
    final /* synthetic */ JavaDataStorage this$0;

    /* compiled from: RBMods */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Li/sn1;", "it", "Li/zw2;", "<anonymous>", "(Li/sn1;)V"}, k = 3, mv = {2, 1, 0})
    /* renamed from: com.google.firebase.datastorage.JavaDataStorage$putSync$1$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends uk2 implements oq0 {
        final /* synthetic */ mx1 $key;
        final /* synthetic */ T $value;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(mx1 mx1Var, T t, bx bxVar) {
            super(2, bxVar);
            this.$key = mx1Var;
            this.$value = t;
        }

        @Override // i.mg
        public final bx create(Object obj, bx bxVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$key, this.$value, bxVar);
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
            ((sn1) this.L$0).m9186(this.$key, this.$value);
            return zw2.f17509;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaDataStorage$putSync$1(JavaDataStorage javaDataStorage, mx1 mx1Var, T t, bx bxVar) {
        super(2, bxVar);
        this.this$0 = javaDataStorage;
        this.$key = mx1Var;
        this.$value = t;
    }

    @Override // i.mg
    public final bx create(Object obj, bx bxVar) {
        return new JavaDataStorage$putSync$1(this.this$0, this.$key, this.$value, bxVar);
    }

    @Override // i.oq0
    public final Object invoke(tx txVar, bx bxVar) {
        return ((JavaDataStorage$putSync$1) create(txVar, bxVar)).invokeSuspend(zw2.f17509);
    }

    @Override // i.mg
    public final Object invokeSuspend(Object obj) {
        pz pzVar;
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                qk0.m8597(obj);
                return obj;
            }
            jk.m6318("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        qk0.m8597(obj);
        pzVar = this.this$0.dataStore;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$key, this.$value, null);
        this.label = 1;
        Object mo6174 = pzVar.mo6174(new hx1(anonymousClass1, null, 1), this);
        ux uxVar = ux.f14912;
        return mo6174 == uxVar ? uxVar : mo6174;
    }
}
