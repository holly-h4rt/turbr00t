package com.google.firebase.datastorage;

import i.bx;
import i.jk;
import i.oq0;
import i.ox1;
import i.pz;
import i.qk0;
import i.tx;
import i.uk2;
import i.ul0;
import i.ux;
import i.y21;
import i.yf0;
import i.zw2;
import kotlin.Metadata;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Li/tx;", "", "Li/mx1;", "", "<anonymous>", "(Li/tx;)Ljava/util/Map;"}, k = 3, mv = {2, 1, 0})
/* loaded from: classes3.dex */
public final class JavaDataStorage$getAllSync$1 extends uk2 implements oq0 {
    int label;
    final /* synthetic */ JavaDataStorage this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaDataStorage$getAllSync$1(JavaDataStorage javaDataStorage, bx bxVar) {
        super(2, bxVar);
        this.this$0 = javaDataStorage;
    }

    @Override // i.mg
    public final bx create(Object obj, bx bxVar) {
        return new JavaDataStorage$getAllSync$1(this.this$0, bxVar);
    }

    @Override // i.oq0
    public final Object invoke(tx txVar, bx bxVar) {
        return ((JavaDataStorage$getAllSync$1) create(txVar, bxVar)).invokeSuspend(zw2.f17509);
    }

    @Override // i.mg
    public final Object invokeSuspend(Object obj) {
        pz pzVar;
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
        return ox1Var != null ? ox1Var.mo7983() : yf0.f16742;
    }
}
