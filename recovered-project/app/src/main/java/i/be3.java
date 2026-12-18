package i;

import java.util.concurrent.CancellationException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class be3 extends uk2 implements oq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3238;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f3239;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ de3 f3240;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ be3(de3 de3Var, bx bxVar, int i2) {
        super(2, bxVar);
        this.f3238 = i2;
        this.f3240 = de3Var;
    }

    @Override // i.mg
    public final bx create(Object obj, bx bxVar) {
        int i2 = this.f3238;
        de3 de3Var = this.f3240;
        return i2 != 0 ? new be3(de3Var, bxVar, 1) : new be3(de3Var, bxVar, 0);
    }

    @Override // i.oq0
    public final Object invoke(Object obj, Object obj2) {
        return ((be3) create((tx) obj, (bx) obj2)).invokeSuspend(zw2.f17509);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0025, code lost:
    
        if (r7 != r1) goto L12;
     */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object, i.w32] */
    @Override // i.mg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object zd3Var;
        int i2 = this.f3238;
        ux uxVar = ux.f14912;
        de3 de3Var = this.f3240;
        int i3 = this.f3239;
        bx bxVar = null;
        if (i2 == 0) {
            if (i3 != 0) {
                if (i3 == 1) {
                    qk0.m8597(obj);
                    return obj;
                }
                jk.m6318("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            qk0.m8597(obj);
            this.f3239 = 1;
            Object m4815 = de3.m4815(de3Var, this);
            if (m4815 != uxVar) {
                return m4815;
            }
            return uxVar;
        }
        int i4 = 0;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    qk0.m8597(obj);
                }
                jk.m6318("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            qk0.m8597(obj);
            c51 c51Var = de3Var.f4399;
            be3 be3Var = new be3(de3Var, bxVar, i4);
            this.f3239 = 1;
            obj = qe3.m8536(c51Var, be3Var, this);
            zd3Var = (ae3) obj;
        } catch (rd3 e) {
            zd3Var = new yd3(e.f12893);
        } catch (CancellationException unused) {
            zd3Var = new Object();
        } catch (Throwable th) {
            qb1.m8390().m8393(fe3.f5581, "Unexpected error in WorkerWrapper", th);
            zd3Var = new zd3(false);
        }
        ?? obj2 = new Object();
        de3Var.f4410.m3364(new z81(zd3Var, (Object) obj2, de3Var, 18));
        return Boolean.valueOf(obj2.f15545);
    }
}
