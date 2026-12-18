package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class au2 extends uk2 implements oq0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f2857;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f2858;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public int f2859;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public lr1[] f2860;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public bu2 f2861;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f2862;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public ms2 f2863;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ ms2 f2864;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ lr1[] f2865;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ bu2 f2866;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public au2(lr1[] lr1VarArr, bu2 bu2Var, ms2 ms2Var, bx bxVar) {
        super(2, bxVar);
        this.f2865 = lr1VarArr;
        this.f2866 = bu2Var;
        this.f2864 = ms2Var;
    }

    @Override // i.mg
    public final bx create(Object obj, bx bxVar) {
        return new au2(this.f2865, this.f2866, this.f2864, bxVar);
    }

    @Override // i.oq0
    public final Object invoke(Object obj, Object obj2) {
        return ((au2) create((kw1) obj, (bx) obj2)).invokeSuspend(zw2.f17509);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x006c, code lost:
    
        if (i.bu2.m3852(r7, r5, r6, r12) == r10) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0072, code lost:
    
        r6 = r5;
        r5 = r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0079  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0076 -> B:10:0x0077). Please report as a decompilation issue!!! */
    @Override // i.mg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int length;
        ms2 ms2Var;
        int i2;
        lr1[] lr1VarArr;
        bu2 bu2Var;
        int i3;
        int i4 = this.f2859;
        if (i4 == 0) {
            qk0.m8597(obj);
            lr1[] lr1VarArr2 = this.f2865;
            length = lr1VarArr2.length;
            bu2 bu2Var2 = this.f2866;
            ms2Var = this.f2864;
            i2 = 0;
            lr1VarArr = lr1VarArr2;
            bu2Var = bu2Var2;
            i3 = 0;
            if (i3 >= length) {
            }
        } else {
            if (i4 != 1 && i4 != 2) {
                jk.m6318("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            length = this.f2858;
            i3 = this.f2857;
            int i5 = this.f2862;
            ms2 ms2Var2 = this.f2863;
            bu2Var = this.f2861;
            lr1VarArr = this.f2860;
            qk0.m8597(obj);
            ms2 ms2Var3 = ms2Var2;
            i2 = i5;
            ms2Var = ms2Var3;
            i3++;
            if (i3 >= length) {
                int i6 = i2 + 1;
                int ordinal = lr1VarArr[i3].ordinal();
                if (ordinal != 0) {
                    ux uxVar = ux.f14912;
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            jw0.m6365();
                            return null;
                        }
                        this.f2860 = lr1VarArr;
                        this.f2861 = bu2Var;
                        this.f2863 = ms2Var;
                        this.f2862 = i6;
                        this.f2857 = i3;
                        this.f2858 = length;
                        this.f2859 = 2;
                        if (bu2.m3849(bu2Var, ms2Var, i2, this) != uxVar) {
                            ms2Var2 = ms2Var;
                            i5 = i6;
                            ms2 ms2Var32 = ms2Var2;
                            i2 = i5;
                            ms2Var = ms2Var32;
                        }
                        return uxVar;
                    }
                    this.f2860 = lr1VarArr;
                    this.f2861 = bu2Var;
                    this.f2863 = ms2Var;
                    this.f2862 = i6;
                    this.f2857 = i3;
                    this.f2858 = length;
                    this.f2859 = 1;
                    i3++;
                    if (i3 >= length) {
                        return zw2.f17509;
                    }
                } else {
                    i2 = i6;
                    i3++;
                    if (i3 >= length) {
                    }
                }
            }
        }
    }
}
