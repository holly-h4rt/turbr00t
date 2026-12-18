package i;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class kt0 extends dw {

    /* renamed from: ۦۙۗ, reason: contains not printable characters */
    public dw[] f8570 = new dw[4];

    /* renamed from: ۦۙۘ, reason: contains not printable characters */
    public int f8571 = 0;

    @Override // i.dw
    /* renamed from: ۦۖۦ */
    public void mo4952(dw dwVar, HashMap hashMap) {
        super.mo4952(dwVar, hashMap);
        kt0 kt0Var = (kt0) dwVar;
        this.f8571 = 0;
        int i2 = kt0Var.f8571;
        for (int i3 = 0; i3 < i2; i3++) {
            m6627((dw) hashMap.get(kt0Var.f8570[i3]));
        }
    }

    /* renamed from: ۦۘۜ */
    public void mo6081() {
    }

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public final void m6627(dw dwVar) {
        if (dwVar == this || dwVar == null) {
            return;
        }
        int i2 = this.f8571 + 1;
        dw[] dwVarArr = this.f8570;
        int length = dwVarArr.length;
        if (i2 > length) {
            dwVarArr = (dw[]) Arrays.copyOf(dwVarArr, length << 1);
            this.f8570 = dwVarArr;
        }
        int i3 = this.f8571;
        dwVarArr[i3] = dwVar;
        this.f8571 = i3 + 1;
    }

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public final void m6628(int i2, wa3 wa3Var, ArrayList arrayList) {
        for (int i3 = 0; i3 < this.f8571; i3++) {
            dw dwVar = this.f8570[i3];
            ArrayList arrayList2 = wa3Var.f15685;
            if (!arrayList2.contains(dwVar)) {
                arrayList2.add(dwVar);
            }
        }
        for (int i4 = 0; i4 < this.f8571; i4++) {
            ji.m6270(this.f8570[i4], i2, arrayList, wa3Var);
        }
    }
}
