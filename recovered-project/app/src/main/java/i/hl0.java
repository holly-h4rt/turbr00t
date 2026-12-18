package i;

import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hl0 extends m71 {

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public float f6719;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public boolean f6720;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public float f6721;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public float f6722;

    @Override // i.m71
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final Object mo5852(float f) {
        return Float.valueOf(m5854(f));
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [i.hl0, i.m71] */
    @Override // i.m71
    /* renamed from: ۦۖۡ, reason: contains not printable characters and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final hl0 mo5855() {
        ArrayList arrayList = (ArrayList) this.f9456;
        int size = arrayList.size();
        l71[] l71VarArr = new l71[size];
        for (int i2 = 0; i2 < size; i2++) {
            l71VarArr[i2] = ((l71) arrayList.get(i2)).clone();
        }
        ?? m71Var = new m71(l71VarArr);
        m71Var.f6720 = true;
        return m71Var;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final float m5854(float f) {
        float f2;
        tv2 tv2Var;
        Float valueOf;
        Float valueOf2;
        float f3;
        Object mo3847;
        ArrayList arrayList = (ArrayList) this.f9456;
        int i2 = this.f9459;
        if (i2 == 2) {
            if (this.f6720) {
                this.f6720 = false;
                this.f6721 = ((l71) arrayList.get(0)).f8852;
                float f4 = ((l71) arrayList.get(1)).f8852;
                this.f6722 = f4;
                this.f6719 = f4 - this.f6721;
            }
            tv2 tv2Var2 = (tv2) this.f9457;
            float f5 = this.f6721;
            if (tv2Var2 == null) {
                return (f * this.f6719) + f5;
            }
            mo3847 = tv2Var2.mo3847(f, Float.valueOf(f5), Float.valueOf(this.f6722));
        } else {
            if (f <= 0.0f) {
                l71 l71Var = (l71) arrayList.get(0);
                l71 l71Var2 = (l71) arrayList.get(1);
                float f6 = l71Var.f8852;
                f3 = l71Var2.f8852;
                float f7 = l71Var.f8850;
                f2 = (f - f7) / (l71Var2.f8850 - f7);
                tv2Var = (tv2) this.f9457;
                if (tv2Var == null) {
                    return f30.m5282(f3, f6, f2, f6);
                }
                valueOf = Float.valueOf(f6);
            } else {
                if (f < 1.0f) {
                    l71 l71Var3 = (l71) arrayList.get(0);
                    int i3 = 1;
                    while (i3 < i2) {
                        l71 l71Var4 = (l71) arrayList.get(i3);
                        float f8 = l71Var4.f8850;
                        if (f < f8) {
                            float f9 = l71Var3.f8850;
                            f2 = (f - f9) / (f8 - f9);
                            float f10 = l71Var3.f8852;
                            float f11 = l71Var4.f8852;
                            tv2Var = (tv2) this.f9457;
                            if (tv2Var == null) {
                                return f30.m5282(f11, f10, f2, f10);
                            }
                            valueOf = Float.valueOf(f10);
                            valueOf2 = Float.valueOf(f11);
                            mo3847 = tv2Var.mo3847(f2, valueOf, valueOf2);
                        } else {
                            i3++;
                            l71Var3 = l71Var4;
                        }
                    }
                    return ((l71) arrayList.get(i2 - 1)).f8852;
                }
                l71 l71Var5 = (l71) arrayList.get(i2 - 2);
                l71 l71Var6 = (l71) arrayList.get(i2 - 1);
                float f12 = l71Var5.f8852;
                f3 = l71Var6.f8852;
                float f13 = l71Var5.f8850;
                f2 = (f - f13) / (l71Var6.f8850 - f13);
                tv2Var = (tv2) this.f9457;
                if (tv2Var == null) {
                    return f30.m5282(f3, f12, f2, f12);
                }
                valueOf = Float.valueOf(f12);
            }
            valueOf2 = Float.valueOf(f3);
            mo3847 = tv2Var.mo3847(f2, valueOf, valueOf2);
        }
        return ((Number) mo3847).floatValue();
    }
}
