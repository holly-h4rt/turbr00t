package i;

import java.util.ArrayList;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ut2 implements wl0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ z32 f14853;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ wl0 f14854;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ int[] f14855;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ String[] f14856;

    public ut2(z32 z32Var, wl0 wl0Var, String[] strArr, int[] iArr) {
        this.f14853 = z32Var;
        this.f14854 = wl0Var;
        this.f14856 = strArr;
        this.f14855 = iArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // i.wl0
    /* renamed from: ۦۖ۫, reason: contains not printable characters and merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo3371(int[] iArr, bx bxVar) {
        tt2 tt2Var;
        int i2;
        String str;
        if (bxVar instanceof tt2) {
            tt2Var = (tt2) bxVar;
            int i3 = tt2Var.f14247;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                tt2Var.f14247 = i3 - Integer.MIN_VALUE;
                Object obj = tt2Var.f14251;
                i2 = tt2Var.f14247;
                if (i2 == 0) {
                    if (i2 != 1 && i2 != 2) {
                        str = "call to 'resume' before 'invoke' with coroutine";
                        jk.m6318(str);
                        return null;
                    }
                    iArr = tt2Var.f14249;
                    this = tt2Var.f14248;
                    qk0.m8597(obj);
                    this.f14853.f17119 = iArr;
                    return zw2.f17509;
                }
                qk0.m8597(obj);
                z32 z32Var = this.f14853;
                Object obj2 = z32Var.f17119;
                String[] strArr = this.f14856;
                wl0 wl0Var = this.f14854;
                ux uxVar = ux.f14912;
                if (obj2 == null) {
                    Set m6219 = ja.m6219(strArr);
                    tt2Var.f14248 = this;
                    tt2Var.f14249 = iArr;
                    tt2Var.f14247 = 1;
                    if (wl0Var.mo3371(m6219, tt2Var) == uxVar) {
                        return uxVar;
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    int length = strArr.length;
                    int i4 = 0;
                    int i5 = 0;
                    while (i4 < length) {
                        String str2 = strArr[i4];
                        int i6 = i5 + 1;
                        Object obj3 = z32Var.f17119;
                        if (obj3 == null) {
                            str = "Required value was null.";
                            jk.m6318(str);
                            return null;
                        }
                        int i7 = this.f14855[i5];
                        if (((int[]) obj3)[i7] != iArr[i7]) {
                            arrayList.add(str2);
                        }
                        i4++;
                        i5 = i6;
                    }
                    if (!arrayList.isEmpty()) {
                        Set m6850 = lr.m6850(arrayList);
                        tt2Var.f14248 = this;
                        tt2Var.f14249 = iArr;
                        tt2Var.f14247 = 2;
                        if (wl0Var.mo3371(m6850, tt2Var) == uxVar) {
                            return uxVar;
                        }
                    }
                }
                this.f14853.f17119 = iArr;
                return zw2.f17509;
            }
        }
        tt2Var = new tt2(this, bxVar);
        Object obj4 = tt2Var.f14251;
        i2 = tt2Var.f14247;
        if (i2 == 0) {
        }
    }
}
