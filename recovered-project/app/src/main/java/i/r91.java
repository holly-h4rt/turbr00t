package i;

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class r91 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static boolean f12810;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final t80 f12811;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public ba f12815;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final fy1 f12819;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public int f12825 = 1000;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public boolean f12824 = false;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f12826 = 0;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f12817 = 32;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int f12818 = 32;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public boolean f12823 = false;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public boolean[] f12820 = new boolean[32];

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public int f12821 = 1;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public int f12813 = 0;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public int f12814 = 32;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public eg2[] f12812 = new eg2[1000];

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f12816 = 0;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public ba[] f12822 = new ba[32];

    /* JADX WARN: Type inference failed for: r2v2, types: [i.ba, i.fy1] */
    public r91() {
        m8777();
        t80 t80Var = new t80(6, false);
        t80Var.f13863 = new tw1();
        t80Var.f13865 = new tw1();
        t80Var.f13864 = new eg2[32];
        this.f12811 = t80Var;
        ?? baVar = new ba(t80Var);
        baVar.f5816 = new eg2[128];
        baVar.f5818 = new eg2[128];
        baVar.f5819 = 0;
        baVar.f5817 = new fd1((fy1) baVar);
        this.f12819 = baVar;
        this.f12815 = new ba(t80Var);
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static int m8774(Object obj) {
        eg2 eg2Var = ((dv) obj).f4623;
        if (eg2Var != null) {
            return (int) (eg2Var.f5030 + 0.5f);
        }
        return 0;
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final void m8775(fy1 fy1Var) {
        int i2 = 0;
        while (true) {
            if (i2 >= this.f12813) {
                break;
            }
            ba baVar = this.f12822[i2];
            int i3 = 1;
            if (baVar.f3095.f5038 != 1) {
                float f = 0.0f;
                if (baVar.f3094 < 0.0f) {
                    boolean z = false;
                    int i4 = 0;
                    while (!z) {
                        i4 += i3;
                        float f2 = Float.MAX_VALUE;
                        int i5 = -1;
                        int i6 = -1;
                        int i7 = 0;
                        int i8 = 0;
                        while (i7 < this.f12813) {
                            ba baVar2 = this.f12822[i7];
                            if (baVar2.f3095.f5038 != i3 && !baVar2.f3092 && baVar2.f3094 < f) {
                                int m9456 = baVar2.f3093.m9456();
                                int i9 = 0;
                                while (i9 < m9456) {
                                    eg2 m9454 = baVar2.f3093.m9454(i9);
                                    float m9461 = baVar2.f3093.m9461(m9454);
                                    if (m9461 > f) {
                                        for (int i10 = 0; i10 < 9; i10++) {
                                            float f3 = m9454.f5032[i10] / m9461;
                                            if ((f3 < f2 && i10 == i8) || i10 > i8) {
                                                i8 = i10;
                                                i6 = m9454.f5034;
                                                i5 = i7;
                                                f2 = f3;
                                            }
                                        }
                                    }
                                    i9++;
                                    f = 0.0f;
                                }
                            }
                            i7++;
                            f = 0.0f;
                            i3 = 1;
                        }
                        if (i5 != -1) {
                            ba baVar3 = this.f12822[i5];
                            baVar3.f3095.f5036 = -1;
                            baVar3.m3714(((eg2[]) this.f12811.f13864)[i6]);
                            eg2 eg2Var = baVar3.f3095;
                            eg2Var.f5036 = i5;
                            eg2Var.m5127(this, baVar3);
                        } else {
                            z = true;
                        }
                        if (i4 > this.f12821 / 2) {
                            z = true;
                        }
                        f = 0.0f;
                        i3 = 1;
                    }
                }
            }
            i2++;
        }
        m8776(fy1Var);
        m8786();
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void m8776(ba baVar) {
        u9 u9Var;
        int i2;
        int i3 = 0;
        for (int i4 = 0; i4 < this.f12821; i4++) {
            this.f12820[i4] = false;
        }
        boolean z = false;
        int i5 = 0;
        while (!z) {
            i5++;
            if (i5 >= (this.f12821 << 1)) {
                return;
            }
            eg2 eg2Var = baVar.f3095;
            if (eg2Var != null) {
                this.f12820[eg2Var.f5034] = true;
            }
            eg2 mo3712 = baVar.mo3712(this.f12820);
            if (mo3712 != null) {
                boolean[] zArr = this.f12820;
                int i6 = mo3712.f5034;
                if (zArr[i6]) {
                    return;
                }
                zArr[i6] = true;
                float f = Float.MAX_VALUE;
                int i7 = i3;
                int i8 = -1;
                while (i7 < this.f12813) {
                    ba baVar2 = this.f12822[i7];
                    if (baVar2.f3095.f5038 != 1 && !baVar2.f3092 && (i2 = (u9Var = baVar2.f3093).f14506) != -1) {
                        int i9 = i3;
                        while (true) {
                            if (i2 != -1 && i9 < u9Var.f14508) {
                                if (u9Var.f14500[i2] == mo3712.f5034) {
                                    float m9461 = baVar2.f3093.m9461(mo3712);
                                    if (m9461 < 0.0f) {
                                        float f2 = (-baVar2.f3094) / m9461;
                                        if (f2 < f) {
                                            i8 = i7;
                                            f = f2;
                                        }
                                    }
                                } else {
                                    i2 = u9Var.f14501[i2];
                                    i9++;
                                }
                            }
                        }
                    }
                    i7++;
                    i3 = 0;
                }
                if (i8 > -1) {
                    ba baVar3 = this.f12822[i8];
                    baVar3.f3095.f5036 = -1;
                    baVar3.m3714(mo3712);
                    eg2 eg2Var2 = baVar3.f3095;
                    eg2Var2.f5036 = i8;
                    eg2Var2.m5127(this, baVar3);
                }
            } else {
                z = true;
            }
            i3 = 0;
        }
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final void m8777() {
        for (int i2 = 0; i2 < this.f12813; i2++) {
            ba baVar = this.f12822[i2];
            if (baVar != null) {
                ((tw1) this.f12811.f13863).m9402(baVar);
            }
            this.f12822[i2] = null;
        }
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final eg2 m8778() {
        if (this.f12821 + 1 >= this.f12818) {
            m8782();
        }
        eg2 m8791 = m8791(3);
        int i2 = this.f12826 + 1;
        this.f12826 = i2;
        this.f12821++;
        m8791.f5034 = i2;
        ((eg2[]) this.f12811.f13864)[i2] = m8791;
        return m8791;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final eg2 m8779(Object obj) {
        if (obj != null) {
            if (this.f12821 + 1 >= this.f12818) {
                m8782();
            }
            if (obj instanceof dv) {
                dv dvVar = (dv) obj;
                eg2 eg2Var = dvVar.f4623;
                if (eg2Var == null) {
                    dvVar.m4924();
                    eg2Var = dvVar.f4623;
                }
                int i2 = eg2Var.f5034;
                t80 t80Var = this.f12811;
                if (i2 != -1 && i2 <= this.f12826 && ((eg2[]) t80Var.f13864)[i2] != null) {
                    return eg2Var;
                }
                if (i2 != -1) {
                    eg2Var.m5131();
                }
                int i3 = this.f12826 + 1;
                this.f12826 = i3;
                this.f12821++;
                eg2Var.f5034 = i3;
                eg2Var.f5038 = 1;
                ((eg2[]) t80Var.f13864)[i3] = eg2Var;
                return eg2Var;
            }
        }
        return null;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final ba m8780() {
        Object obj;
        t80 t80Var = this.f12811;
        tw1 tw1Var = (tw1) t80Var.f13863;
        int i2 = tw1Var.f14285;
        if (i2 > 0) {
            int i3 = i2 - 1;
            Object[] objArr = tw1Var.f14286;
            obj = objArr[i3];
            objArr[i3] = null;
            tw1Var.f14285 = i3;
        } else {
            obj = null;
        }
        ba baVar = (ba) obj;
        if (baVar == null) {
            return new ba(t80Var);
        }
        baVar.f3095 = null;
        baVar.f3093.m9459();
        baVar.f3094 = 0.0f;
        baVar.f3092 = false;
        return baVar;
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final void m8781() {
        fy1 fy1Var = this.f12819;
        if (!fy1Var.mo3710()) {
            if (this.f12823) {
                for (int i2 = 0; i2 < this.f12813; i2++) {
                    if (this.f12822[i2].f3092) {
                    }
                }
            }
            m8775(fy1Var);
            return;
        }
        m8786();
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final void m8782() {
        int i2 = this.f12817 << 1;
        this.f12817 = i2;
        this.f12822 = (ba[]) Arrays.copyOf(this.f12822, i2);
        t80 t80Var = this.f12811;
        t80Var.f13864 = (eg2[]) Arrays.copyOf((eg2[]) t80Var.f13864, this.f12817);
        int i3 = this.f12817;
        this.f12820 = new boolean[i3];
        this.f12818 = i3;
        this.f12814 = i3;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m8783(eg2 eg2Var, eg2 eg2Var2, int i2, int i3) {
        if (i3 == 8 && eg2Var2.f5031 && eg2Var.f5036 == -1) {
            eg2Var.m5128(this, eg2Var2.f5030 + i2);
            return;
        }
        ba m8780 = m8780();
        boolean z = false;
        if (i2 != 0) {
            if (i2 < 0) {
                i2 *= -1;
                z = true;
            }
            m8780.f3094 = i2;
        }
        u9 u9Var = m8780.f3093;
        if (z) {
            u9Var.m9457(eg2Var, 1.0f);
            m8780.f3093.m9457(eg2Var2, -1.0f);
        } else {
            u9Var.m9457(eg2Var, -1.0f);
            m8780.f3093.m9457(eg2Var2, 1.0f);
        }
        if (i3 != 8) {
            m8780.m3717(this, i3);
        }
        m8792(m8780);
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m8784(eg2 eg2Var, eg2 eg2Var2, int i2, int i3) {
        ba m8780 = m8780();
        eg2 m8778 = m8778();
        m8778.f5035 = 0;
        m8780.m3716(eg2Var, eg2Var2, m8778, i2);
        if (i3 != 8) {
            m8780.f3093.m9457(m8787(i3), (int) (m8780.f3093.m9461(m8778) * (-1.0f)));
        }
        m8792(m8780);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m8785(eg2 eg2Var, int i2) {
        ba m8780;
        float f;
        int i3 = eg2Var.f5036;
        if (i3 == -1) {
            eg2Var.m5128(this, i2);
            for (int i4 = 0; i4 < this.f12826 + 1; i4++) {
                eg2 eg2Var2 = ((eg2[]) this.f12811.f13864)[i4];
            }
            return;
        }
        if (i3 != -1) {
            ba baVar = this.f12822[i3];
            if (!baVar.f3092) {
                if (baVar.f3093.m9456() == 0) {
                    baVar.f3092 = true;
                } else {
                    m8780 = m8780();
                    if (i2 < 0) {
                        m8780.f3094 = i2 * (-1);
                        f = 1.0f;
                    } else {
                        m8780.f3094 = i2;
                        f = -1.0f;
                    }
                    m8780.f3093.m9457(eg2Var, f);
                }
            }
            baVar.f3094 = i2;
            return;
        }
        m8780 = m8780();
        m8780.f3095 = eg2Var;
        float f2 = i2;
        eg2Var.f5030 = f2;
        m8780.f3094 = f2;
        m8780.f3092 = true;
        m8792(m8780);
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m8786() {
        for (int i2 = 0; i2 < this.f12813; i2++) {
            ba baVar = this.f12822[i2];
            baVar.f3095.f5030 = baVar.f3094;
        }
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final eg2 m8787(int i2) {
        if (this.f12821 + 1 >= this.f12818) {
            m8782();
        }
        eg2 m8791 = m8791(4);
        float[] fArr = m8791.f5040;
        int i3 = this.f12826 + 1;
        this.f12826 = i3;
        this.f12821++;
        m8791.f5034 = i3;
        m8791.f5035 = i2;
        ((eg2[]) this.f12811.f13864)[i3] = m8791;
        fy1 fy1Var = this.f12819;
        fy1Var.f5817.f5530 = m8791;
        Arrays.fill(fArr, 0.0f);
        fArr[m8791.f5035] = 1.0f;
        fy1Var.m5462(m8791);
        return m8791;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m8788(eg2 eg2Var, eg2 eg2Var2, int i2, int i3) {
        ba m8780 = m8780();
        eg2 m8778 = m8778();
        m8778.f5035 = 0;
        m8780.m3718(eg2Var, eg2Var2, m8778, i2);
        if (i3 != 8) {
            m8780.f3093.m9457(m8787(i3), (int) (m8780.f3093.m9461(m8778) * (-1.0f)));
        }
        m8792(m8780);
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m8789(ba baVar) {
        int i2;
        if (baVar.f3092) {
            baVar.f3095.m5128(this, baVar.f3094);
        } else {
            ba[] baVarArr = this.f12822;
            int i3 = this.f12813;
            baVarArr[i3] = baVar;
            eg2 eg2Var = baVar.f3095;
            eg2Var.f5036 = i3;
            this.f12813 = i3 + 1;
            eg2Var.m5127(this, baVar);
        }
        if (this.f12824) {
            int i4 = 0;
            while (i4 < this.f12813) {
                if (this.f12822[i4] == null) {
                    System.out.println("WTF");
                }
                ba baVar2 = this.f12822[i4];
                if (baVar2 != null && baVar2.f3092) {
                    baVar2.f3095.m5128(this, baVar2.f3094);
                    ((tw1) this.f12811.f13863).m9402(baVar2);
                    this.f12822[i4] = null;
                    int i5 = i4 + 1;
                    int i6 = i5;
                    while (true) {
                        i2 = this.f12813;
                        if (i5 >= i2) {
                            break;
                        }
                        ba[] baVarArr2 = this.f12822;
                        int i7 = i5 - 1;
                        ba baVar3 = baVarArr2[i5];
                        baVarArr2[i7] = baVar3;
                        eg2 eg2Var2 = baVar3.f3095;
                        if (eg2Var2.f5036 == i5) {
                            eg2Var2.f5036 = i7;
                        }
                        i6 = i5;
                        i5++;
                    }
                    if (i6 < i2) {
                        this.f12822[i6] = null;
                    }
                    this.f12813 = i2 - 1;
                    i4--;
                }
                i4++;
            }
            this.f12824 = false;
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m8790(eg2 eg2Var, eg2 eg2Var2, int i2, float f, eg2 eg2Var3, eg2 eg2Var4, int i3, int i4) {
        int i5;
        float f2;
        ba m8780 = m8780();
        if (eg2Var2 == eg2Var3) {
            m8780.f3093.m9457(eg2Var, 1.0f);
            m8780.f3093.m9457(eg2Var4, 1.0f);
            m8780.f3093.m9457(eg2Var2, -2.0f);
        } else {
            u9 u9Var = m8780.f3093;
            if (f == 0.5f) {
                u9Var.m9457(eg2Var, 1.0f);
                m8780.f3093.m9457(eg2Var2, -1.0f);
                m8780.f3093.m9457(eg2Var3, -1.0f);
                m8780.f3093.m9457(eg2Var4, 1.0f);
                if (i2 > 0 || i3 > 0) {
                    i5 = (-i2) + i3;
                    f2 = i5;
                }
            } else if (f <= 0.0f) {
                u9Var.m9457(eg2Var, -1.0f);
                m8780.f3093.m9457(eg2Var2, 1.0f);
                f2 = i2;
            } else if (f >= 1.0f) {
                u9Var.m9457(eg2Var4, -1.0f);
                m8780.f3093.m9457(eg2Var3, 1.0f);
                i5 = -i3;
                f2 = i5;
            } else {
                float f3 = 1.0f - f;
                u9Var.m9457(eg2Var, f3 * 1.0f);
                m8780.f3093.m9457(eg2Var2, f3 * (-1.0f));
                m8780.f3093.m9457(eg2Var3, (-1.0f) * f);
                m8780.f3093.m9457(eg2Var4, 1.0f * f);
                if (i2 > 0 || i3 > 0) {
                    m8780.f3094 = (i3 * f) + ((-i2) * f3);
                }
            }
            m8780.f3094 = f2;
        }
        if (i4 != 8) {
            m8780.m3717(this, i4);
        }
        m8792(m8780);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final eg2 m8791(int i2) {
        tw1 tw1Var = (tw1) this.f12811.f13865;
        int i3 = tw1Var.f14285;
        eg2 eg2Var = null;
        if (i3 > 0) {
            int i4 = i3 - 1;
            ?? r3 = tw1Var.f14286;
            ?? r4 = r3[i4];
            r3[i4] = 0;
            tw1Var.f14285 = i4;
            eg2Var = r4;
        }
        eg2 eg2Var2 = eg2Var;
        if (eg2Var2 == null) {
            eg2Var2 = new eg2(i2);
        } else {
            eg2Var2.m5131();
        }
        eg2Var2.f5038 = i2;
        int i5 = this.f12816;
        int i6 = this.f12825;
        if (i5 >= i6) {
            int i7 = i6 << 1;
            this.f12825 = i7;
            this.f12812 = (eg2[]) Arrays.copyOf(this.f12812, i7);
        }
        eg2[] eg2VarArr = this.f12812;
        int i8 = this.f12816;
        this.f12816 = i8 + 1;
        eg2VarArr[i8] = eg2Var2;
        return eg2Var2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00cc, code lost:
    
        if (r4.f5037 <= 1) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00d7, code lost:
    
        r12 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00d5, code lost:
    
        if (r4.f5037 > 1) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x00ed, code lost:
    
        if (r4.f5037 <= 1) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x00f8, code lost:
    
        r14 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x00f6, code lost:
    
        if (r4.f5037 > 1) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m8792(ba baVar) {
        boolean z;
        boolean z2;
        eg2 eg2Var;
        eg2 m3711;
        if (this.f12813 + 1 >= this.f12814 || this.f12821 + 1 >= this.f12818) {
            m8782();
        }
        if (baVar.f3092) {
            z = false;
        } else {
            ArrayList arrayList = baVar.f3096;
            if (this.f12822.length != 0) {
                boolean z3 = false;
                while (!z3) {
                    int m9456 = baVar.f3093.m9456();
                    for (int i2 = 0; i2 < m9456; i2++) {
                        eg2 m9454 = baVar.f3093.m9454(i2);
                        if (m9454.f5036 != -1 || m9454.f5031) {
                            arrayList.add(m9454);
                        }
                    }
                    int size = arrayList.size();
                    if (size > 0) {
                        for (int i3 = 0; i3 < size; i3++) {
                            eg2 eg2Var2 = (eg2) arrayList.get(i3);
                            if (eg2Var2.f5031) {
                                baVar.m3715(this, eg2Var2, true);
                            } else {
                                baVar.mo3713(this, this.f12822[eg2Var2.f5036], true);
                            }
                        }
                        arrayList.clear();
                    } else {
                        z3 = true;
                    }
                }
                if (baVar.f3095 != null && baVar.f3093.m9456() == 0) {
                    baVar.f3092 = true;
                    this.f12824 = true;
                }
            }
            if (baVar.mo3710()) {
                return;
            }
            float f = baVar.f3094;
            float f2 = 0.0f;
            if (f < 0.0f) {
                baVar.f3094 = f * (-1.0f);
                u9 u9Var = baVar.f3093;
                int i4 = u9Var.f14506;
                for (int i5 = 0; i4 != -1 && i5 < u9Var.f14508; i5++) {
                    float[] fArr = u9Var.f14505;
                    fArr[i4] = fArr[i4] * (-1.0f);
                    i4 = u9Var.f14501[i4];
                }
            }
            int m94562 = baVar.f3093.m9456();
            float f3 = 0.0f;
            float f4 = 0.0f;
            eg2 eg2Var3 = null;
            eg2 eg2Var4 = null;
            int i6 = 0;
            boolean z4 = false;
            boolean z5 = false;
            while (i6 < m94562) {
                float m9455 = baVar.f3093.m9455(i6);
                eg2 m94542 = baVar.f3093.m9454(i6);
                float f5 = f2;
                if (m94542.f5038 == 1) {
                    if (eg2Var3 != null) {
                        if (f3 <= m9455) {
                            if (!z4) {
                                if (m94542.f5037 > 1) {
                                }
                            }
                        }
                        z4 = true;
                    }
                    eg2Var3 = m94542;
                    f3 = m9455;
                } else if (eg2Var3 == null && m9455 < f5) {
                    if (eg2Var4 != null) {
                        if (f4 <= m9455) {
                            if (!z5) {
                                if (m94542.f5037 > 1) {
                                }
                            }
                        }
                        z5 = true;
                    }
                    eg2Var4 = m94542;
                    f4 = m9455;
                }
                i6++;
                f2 = f5;
            }
            float f6 = f2;
            if (eg2Var3 == null) {
                eg2Var3 = eg2Var4;
            }
            if (eg2Var3 == null) {
                z2 = true;
            } else {
                baVar.m3714(eg2Var3);
                z2 = false;
            }
            if (baVar.f3093.m9456() == 0) {
                baVar.f3092 = true;
            }
            if (z2) {
                if (this.f12821 + 1 >= this.f12818) {
                    m8782();
                }
                eg2 m8791 = m8791(3);
                int i7 = this.f12826 + 1;
                this.f12826 = i7;
                this.f12821++;
                m8791.f5034 = i7;
                t80 t80Var = this.f12811;
                ((eg2[]) t80Var.f13864)[i7] = m8791;
                baVar.f3095 = m8791;
                int i8 = this.f12813;
                m8789(baVar);
                if (this.f12813 == i8 + 1) {
                    ba baVar2 = this.f12815;
                    baVar2.f3095 = null;
                    baVar2.f3093.m9459();
                    for (int i9 = 0; i9 < baVar.f3093.m9456(); i9++) {
                        baVar2.f3093.m9460(baVar.f3093.m9454(i9), baVar.f3093.m9455(i9), true);
                    }
                    m8776(this.f12815);
                    if (m8791.f5036 == -1) {
                        if (baVar.f3095 == m8791 && (m3711 = baVar.m3711(null, m8791)) != null) {
                            baVar.m3714(m3711);
                        }
                        if (!baVar.f3092) {
                            baVar.f3095.m5127(this, baVar);
                        }
                        ((tw1) t80Var.f13863).m9402(baVar);
                        this.f12813--;
                    }
                    z = true;
                    eg2Var = baVar.f3095;
                    if (eg2Var != null) {
                        return;
                    }
                    if (eg2Var.f5038 != 1 && baVar.f3094 < f6) {
                        return;
                    }
                }
            }
            z = false;
            eg2Var = baVar.f3095;
            if (eg2Var != null) {
            }
        }
        if (z) {
            return;
        }
        m8789(baVar);
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final void m8793() {
        t80 t80Var;
        int i2 = 0;
        while (true) {
            t80Var = this.f12811;
            eg2[] eg2VarArr = (eg2[]) t80Var.f13864;
            if (i2 >= eg2VarArr.length) {
                break;
            }
            eg2 eg2Var = eg2VarArr[i2];
            if (eg2Var != null) {
                eg2Var.m5131();
            }
            i2++;
        }
        tw1 tw1Var = (tw1) t80Var.f13865;
        eg2[] eg2VarArr2 = this.f12812;
        int i3 = this.f12816;
        tw1Var.getClass();
        int length = eg2VarArr2.length;
        if (i3 > length) {
            i3 = length;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            eg2 eg2Var2 = eg2VarArr2[i4];
            int i5 = tw1Var.f14285;
            Object[] objArr = tw1Var.f14286;
            if (i5 < objArr.length) {
                objArr[i5] = eg2Var2;
                tw1Var.f14285 = i5 + 1;
            }
        }
        this.f12816 = 0;
        Arrays.fill((eg2[]) t80Var.f13864, (Object) null);
        this.f12826 = 0;
        fy1 fy1Var = this.f12819;
        fy1Var.f5819 = 0;
        fy1Var.f3094 = 0.0f;
        this.f12821 = 1;
        for (int i6 = 0; i6 < this.f12813; i6++) {
            ba baVar = this.f12822[i6];
        }
        m8777();
        this.f12813 = 0;
        this.f12815 = new ba(t80Var);
    }
}
