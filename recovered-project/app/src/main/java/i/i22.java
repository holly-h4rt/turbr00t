package i;

import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class i22 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final ma f6977;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final int f6978;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final kh0 f6979;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public int f6980;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final int f6981;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final int f6982;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ArrayList f6983;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final f22 f6984;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int f6985;

    public i22(f22 f22Var, ArrayList arrayList, int i2, kh0 kh0Var, ma maVar, int i3, int i4, int i5) {
        this.f6984 = f22Var;
        this.f6983 = arrayList;
        this.f6985 = i2;
        this.f6979 = kh0Var;
        this.f6977 = maVar;
        this.f6978 = i3;
        this.f6981 = i4;
        this.f6982 = i5;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static i22 m5979(i22 i22Var, int i2, kh0 kh0Var, ma maVar, int i3, int i4, int i5, int i6) {
        if ((i6 & 1) != 0) {
            i2 = i22Var.f6985;
        }
        int i7 = i2;
        if ((i6 & 2) != 0) {
            kh0Var = i22Var.f6979;
        }
        kh0 kh0Var2 = kh0Var;
        if ((i6 & 4) != 0) {
            maVar = i22Var.f6977;
        }
        ma maVar2 = maVar;
        if ((i6 & 8) != 0) {
            i3 = i22Var.f6978;
        }
        int i8 = i3;
        if ((i6 & 16) != 0) {
            i4 = i22Var.f6981;
        }
        int i9 = i4;
        int i10 = (i6 & 32) != 0 ? i22Var.f6982 : i5;
        maVar2.getClass();
        return new i22(i22Var.f6984, i22Var.f6983, i7, kh0Var2, maVar2, i8, i9, i10);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final v52 m5980(ma maVar) {
        ma maVar2;
        maVar.getClass();
        ArrayList arrayList = this.f6983;
        int size = arrayList.size();
        int i2 = this.f6985;
        if (i2 >= size) {
            jk.m6318("Check failed.");
            return null;
        }
        this.f6980++;
        kh0 kh0Var = this.f6979;
        if (kh0Var != null) {
            s22 mo5113 = ((nh0) kh0Var.f8430).mo5113();
            maVar2 = maVar;
            tw0 tw0Var = (tw0) maVar2.f9495;
            mo5113.getClass();
            tw0Var.getClass();
            tw0 tw0Var2 = mo5113.f13294.f16060;
            if (tw0Var.f14277 != tw0Var2.f14277 || !y21.m9980(tw0Var.f14279, tw0Var2.f14279)) {
                l50.m6676(arrayList.get(i2 - 1), "network interceptor ", " must retain the same host and port");
                return null;
            }
            if (this.f6980 != 1) {
                l50.m6676(arrayList.get(i2 - 1), "network interceptor ", " must call proceed() exactly once");
                return null;
            }
        } else {
            maVar2 = maVar;
        }
        int i3 = i2 + 1;
        i22 m5979 = m5979(this, i3, null, maVar2, 0, 0, 0, 58);
        t21 t21Var = (t21) arrayList.get(i2);
        v52 mo6551 = t21Var.mo6551(m5979);
        if (mo6551 == null) {
            throw new NullPointerException("interceptor " + t21Var + " returned null");
        }
        if (kh0Var == null || i3 >= arrayList.size() || m5979.f6980 == 1) {
            return mo6551;
        }
        l50.m6676(t21Var, "network interceptor ", " must call proceed() exactly once");
        return null;
    }
}
