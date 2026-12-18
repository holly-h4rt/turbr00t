package i;

import java.util.concurrent.CancellationException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class cf2 extends p71 implements mq0 {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ i00 f3699;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ p7 f3700;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cf2(i00 i00Var, p7 p7Var) {
        super(1);
        this.f3699 = i00Var;
        this.f3700 = p7Var;
    }

    @Override // i.mq0
    public final Object invoke(Object obj) {
        zw2 zw2Var;
        zw2 zw2Var2;
        Throwable th = (Throwable) obj;
        this.f3699.invoke(th);
        gl glVar = (gl) this.f3700.f11548;
        glVar.m5651(false, th);
        do {
            Object mo5193 = glVar.mo5193();
            zw2Var = null;
            if (mo5193 instanceof jp) {
                mo5193 = null;
            }
            zw2Var2 = zw2.f17509;
            if (mo5193 != null) {
                ((nl1) mo5193).f10290.m5996(new at(false, th == null ? new CancellationException("DataStore scope was cancelled before updateData could complete") : th));
                zw2Var = zw2Var2;
            }
        } while (zw2Var != null);
        return zw2Var2;
    }
}
