package com.google.firebase.datastorage;

import i.bx;
import i.jk;
import i.mx1;
import i.oq0;
import i.ox1;
import i.pz;
import i.qk0;
import i.sn1;
import i.tx;
import i.uk2;
import i.ul0;
import i.ux;
import i.y21;
import i.zw2;
import kotlin.Metadata;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Li/tx;", "", "<anonymous>", "(Li/tx;)Z"}, k = 3, mv = {2, 1, 0})
/* loaded from: classes3.dex */
public final class JavaDataStorage$contains$1 extends uk2 implements oq0 {
    final /* synthetic */ mx1 $key;
    int label;
    final /* synthetic */ JavaDataStorage this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaDataStorage$contains$1(JavaDataStorage javaDataStorage, mx1 mx1Var, bx bxVar) {
        super(2, bxVar);
        this.this$0 = javaDataStorage;
        this.$key = mx1Var;
    }

    @Override // i.mg
    public final bx create(Object obj, bx bxVar) {
        return new JavaDataStorage$contains$1(this.this$0, this.$key, bxVar);
    }

    @Override // i.oq0
    public final Object invoke(tx txVar, bx bxVar) {
        return ((JavaDataStorage$contains$1) create(txVar, bxVar)).invokeSuspend(zw2.f17509);
    }

    @Override // i.mg
    public final Object invokeSuspend(Object obj) {
        pz pzVar;
        boolean z;
        int i2 = this.label;
        if (i2 == 0) {
            qk0.m8597(obj);
            pzVar = this.this$0.dataStore;
            ul0 data = pzVar.getData();
            this.label = 1;
            obj = y21.m9993(data, this);
            ux uxVar = ux.f14912;
            if (obj == uxVar) {
                return uxVar;
            }
        } else {
            if (i2 != 1) {
                jk.m6318("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            qk0.m8597(obj);
        }
        ox1 ox1Var = (ox1) obj;
        if (ox1Var != null) {
            mx1 mx1Var = this.$key;
            mx1Var.getClass();
            z = ((sn1) ox1Var).f13552.containsKey(mx1Var);
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
