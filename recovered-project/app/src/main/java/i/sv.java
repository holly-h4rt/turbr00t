package i;

import androidx.work.impl.workers.ConstraintTrackingWorker;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class sv extends cx {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public /* synthetic */ Object f13626;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ ConstraintTrackingWorker f13627;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f13628;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sv(ConstraintTrackingWorker constraintTrackingWorker, cx cxVar) {
        super(cxVar);
        this.f13627 = constraintTrackingWorker;
    }

    @Override // i.mg
    public final Object invokeSuspend(Object obj) {
        this.f13626 = obj;
        this.f13628 |= Integer.MIN_VALUE;
        return ConstraintTrackingWorker.m2619(this.f13627, null, null, null, this);
    }
}
