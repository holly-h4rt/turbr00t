package i;

import androidx.work.CoroutineWorker;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class yx extends uk2 implements oq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f17003;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f17004;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ CoroutineWorker f17005;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yx(CoroutineWorker coroutineWorker, bx bxVar, int i2) {
        super(2, bxVar);
        this.f17003 = i2;
        this.f17005 = coroutineWorker;
    }

    @Override // i.mg
    public final bx create(Object obj, bx bxVar) {
        int i2 = this.f17003;
        CoroutineWorker coroutineWorker = this.f17005;
        return i2 != 0 ? new yx(coroutineWorker, bxVar, 1) : new yx(coroutineWorker, bxVar, 0);
    }

    @Override // i.oq0
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f17003;
        zw2 zw2Var = zw2.f17509;
        yx yxVar = (yx) create((tx) obj, (bx) obj2);
        if (i2 != 0) {
            return yxVar.invokeSuspend(zw2Var);
        }
        yxVar.invokeSuspend(zw2Var);
        return zw2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:?, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x001f, code lost:
    
        if (r1 == 1) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0009, code lost:
    
        if (r1 == 1) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0025, code lost:
    
        r3 = "call to 'resume' before 'invoke' with coroutine";
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
    
        i.qk0.m8597(r4);
     */
    @Override // i.mg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String str;
        int i2 = this.f17003;
        int i3 = this.f17004;
        if (i2 != 0) {
            if (i3 == 0) {
                qk0.m8597(obj);
                this.f17004 = 1;
                Object mo2597 = this.f17005.mo2597(this);
                ux uxVar = ux.f14912;
                return mo2597 == uxVar ? uxVar : mo2597;
            }
        } else if (i3 == 0) {
            qk0.m8597(obj);
            this.f17004 = 1;
            str = "Not implemented";
        }
        jk.m6318(str);
        return null;
    }
}
