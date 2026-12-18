package i;

import androidx.work.impl.workers.ConstraintTrackingWorker;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vv extends cx {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public sa1 f15444;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public /* synthetic */ Object f15445;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f15446;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ ConstraintTrackingWorker f15447;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vv(ConstraintTrackingWorker constraintTrackingWorker, cx cxVar) {
        super(cxVar);
        this.f15447 = constraintTrackingWorker;
    }

    @Override // i.mg
    public final Object invokeSuspend(Object obj) {
        this.f15445 = obj;
        this.f15446 |= Integer.MIN_VALUE;
        return ConstraintTrackingWorker.m2620(this.f15447, this);
    }
}
