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
import java.util.Arrays;
import kotlin.Metadata;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Li/tx;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
/* loaded from: classes3.dex */
public final class JavaDataStorage$getSync$1 extends uk2 implements oq0 {
    final /* synthetic */ T $defaultValue;
    final /* synthetic */ mx1 $key;
    int label;
    final /* synthetic */ JavaDataStorage this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaDataStorage$getSync$1(JavaDataStorage javaDataStorage, mx1 mx1Var, T t, bx bxVar) {
        super(2, bxVar);
        this.this$0 = javaDataStorage;
        this.$key = mx1Var;
        this.$defaultValue = t;
    }

    @Override // i.mg
    public final bx create(Object obj, bx bxVar) {
        return new JavaDataStorage$getSync$1(this.this$0, this.$key, this.$defaultValue, bxVar);
    }

    @Override // i.oq0
    public final Object invoke(tx txVar, bx bxVar) {
        return ((JavaDataStorage$getSync$1) create(txVar, bxVar)).invokeSuspend(zw2.f17509);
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
        if (ox1Var != null) {
            mx1 mx1Var = this.$key;
            mx1Var.getClass();
            Object obj2 = ((sn1) ox1Var).f13552.get(mx1Var);
            if (obj2 instanceof byte[]) {
                byte[] bArr = (byte[]) obj2;
                obj2 = Arrays.copyOf(bArr, bArr.length);
            }
            if (obj2 != null) {
                return obj2;
            }
        }
        return this.$defaultValue;
    }
}
