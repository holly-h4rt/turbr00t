package kotlin.reflect.full;

import i.bx;
import i.cx;
import kotlin.Metadata;

/* compiled from: RBMods */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class KCallables$callSuspendBy$1<R> extends cx {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public KCallables$callSuspendBy$1(bx bxVar) {
        super(bxVar);
    }

    @Override // i.mg
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return KCallables.callSuspendBy(null, null, this);
    }
}
