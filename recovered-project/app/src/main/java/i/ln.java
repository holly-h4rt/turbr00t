package i;

import java.util.concurrent.ScheduledFuture;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ln implements cq1 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Object f9053;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f9054;

    public /* synthetic */ ln(Object obj, int i2) {
        this.f9054 = i2;
        this.f9053 = obj;
    }

    public final String toString() {
        StringBuilder sb;
        Object obj;
        int i2 = this.f9054;
        Object obj2 = this.f9053;
        if (i2 == 0) {
            sb = new StringBuilder("CancelFutureOnCancel[");
            obj = (ScheduledFuture) obj2;
        } else {
            if (i2 == 1) {
                return "CancelHandler.UserSupplied[" + ((mq0) obj2).getClass().getSimpleName() + '@' + e10.m5020(this) + ']';
            }
            sb = new StringBuilder("DisposeOnCancel[");
            obj = (x70) obj2;
        }
        sb.append(obj);
        sb.append(']');
        return sb.toString();
    }
}
