package i;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ss extends uk2 implements oq0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f13597;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public /* synthetic */ Object f13598;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ ul0[] f13599;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public ep f13600;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public byte[] f13601;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f13602;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f13603;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ wl0 f13604;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ mc3 f13605;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ nc3 f13606;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ss(ul0[] ul0VarArr, mc3 mc3Var, nc3 nc3Var, wl0 wl0Var, bx bxVar) {
        super(2, bxVar);
        this.f13599 = ul0VarArr;
        this.f13605 = mc3Var;
        this.f13606 = nc3Var;
        this.f13604 = wl0Var;
    }

    @Override // i.mg
    public final bx create(Object obj, bx bxVar) {
        ss ssVar = new ss(this.f13599, this.f13605, this.f13606, this.f13604, bxVar);
        ssVar.f13598 = obj;
        return ssVar;
    }

    @Override // i.oq0
    public final Object invoke(Object obj, Object obj2) {
        return ((ss) create((tx) obj, (bx) obj2)).invokeSuspend(zw2.f17509);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x008f, code lost:
    
        if (r12 == null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0091, code lost:
    
        r13 = r12.f14949;
        r14 = r11[r13];
        r11[r13] = r12.f14948;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0099, code lost:
    
        if (r14 != r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x009b, code lost:
    
        r8 = r8 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x009f, code lost:
    
        if (r9[r13] == r2) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a1, code lost:
    
        r9[r13] = (byte) r2;
        r12 = r10.mo5193();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00aa, code lost:
    
        if ((r12 instanceof i.jp) == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00ac, code lost:
    
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ad, code lost:
    
        r12 = (i.v11) r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00af, code lost:
    
        if (r12 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b2, code lost:
    
        if (r8 != 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b4, code lost:
    
        r12 = new i.kw[r18.f13605.f9558.length];
        i.ja.m6211(r11, r12, 0, 0, 14);
        r18.f13598 = r11;
        r18.f13600 = r10;
        r18.f13601 = r9;
        r18.f13603 = r8;
        r18.f13602 = r2;
        r18.f13597 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d4, code lost:
    
        if (r18.f13606.invoke(r18.f13604, r12, r18) == r3) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0074, code lost:
    
        if (r8 != 0) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x008c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00d4 -> B:11:0x0074). Please report as a decompilation issue!!! */
    @Override // i.mg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int length;
        Object[] objArr;
        byte[] bArr;
        int i2;
        ep epVar;
        Object obj2;
        ne0 ne0Var = uv2.f14890;
        int i3 = this.f13597;
        ux uxVar = ux.f14912;
        if (i3 == 0) {
            qk0.m8597(obj);
            tx txVar = (tx) this.f13598;
            length = this.f13599.length;
            if (length != 0) {
                objArr = new Object[length];
                ja.m6210(objArr, ne0Var, 0, length);
                gl m5033 = e10.m5033(length, null, 6);
                AtomicInteger atomicInteger = new AtomicInteger(length);
                for (int i4 = 0; i4 < length; i4++) {
                    qe3.m8504(txVar, null, null, new rs(this.f13599, i4, atomicInteger, m5033, null), 3);
                }
                bArr = new byte[length];
                i2 = 0;
                epVar = m5033;
            }
            return zw2.f17509;
        }
        if (i3 == 1) {
            i2 = this.f13602;
            length = this.f13603;
            bArr = this.f13601;
            epVar = this.f13600;
            objArr = (Object[]) this.f13598;
            qk0.m8597(obj);
            obj2 = ((kp) obj).f8493;
            if (obj2 instanceof jp) {
                obj2 = null;
            }
            v11 v11Var = (v11) obj2;
        } else {
            if (i3 != 2 && i3 != 3) {
                jk.m6318("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = this.f13602;
            length = this.f13603;
            bArr = this.f13601;
            epVar = this.f13600;
            objArr = (Object[]) this.f13598;
            qk0.m8597(obj);
        }
        i2 = (byte) (i2 + 1);
        this.f13598 = objArr;
        this.f13600 = epVar;
        this.f13601 = bArr;
        this.f13603 = length;
        this.f13602 = i2;
        this.f13597 = 1;
        obj2 = epVar.mo5191(this);
        if (obj2 == uxVar) {
            return uxVar;
        }
        if (obj2 instanceof jp) {
        }
        v11 v11Var2 = (v11) obj2;
    }
}
