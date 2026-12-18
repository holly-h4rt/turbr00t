package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ys {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final Throwable f16955;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final Object f16956;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ln f16957;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Object f16958;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final pq0 f16959;

    public ys(Object obj, ln lnVar, pq0 pq0Var, Object obj2, Throwable th) {
        this.f16958 = obj;
        this.f16957 = lnVar;
        this.f16959 = pq0Var;
        this.f16956 = obj2;
        this.f16955 = th;
    }

    public /* synthetic */ ys(Object obj, ln lnVar, pq0 pq0Var, Throwable th, int i2) {
        this(obj, (i2 & 2) != 0 ? null : lnVar, (i2 & 4) != 0 ? null : pq0Var, (Object) null, (i2 & 16) != 0 ? null : th);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static ys m10215(ys ysVar, ln lnVar, Throwable th, int i2) {
        Object obj = ysVar.f16958;
        if ((i2 & 2) != 0) {
            lnVar = ysVar.f16957;
        }
        ln lnVar2 = lnVar;
        pq0 pq0Var = ysVar.f16959;
        Object obj2 = ysVar.f16956;
        if ((i2 & 16) != 0) {
            th = ysVar.f16955;
        }
        return new ys(obj, lnVar2, pq0Var, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ys) {
            ys ysVar = (ys) obj;
            if (y21.m9980(this.f16958, ysVar.f16958) && y21.m9980(this.f16957, ysVar.f16957) && y21.m9980(this.f16959, ysVar.f16959) && y21.m9980(this.f16956, ysVar.f16956) && y21.m9980(this.f16955, ysVar.f16955)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f16958;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        ln lnVar = this.f16957;
        int hashCode2 = (hashCode + (lnVar == null ? 0 : lnVar.hashCode())) * 31;
        pq0 pq0Var = this.f16959;
        int hashCode3 = (hashCode2 + (pq0Var == null ? 0 : pq0Var.hashCode())) * 31;
        Object obj2 = this.f16956;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f16955;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f16958 + ", cancelHandler=" + this.f16957 + ", onCancellation=" + this.f16959 + ", idempotentResume=" + this.f16956 + ", cancelCause=" + this.f16955 + ')';
    }
}
