package i;

import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class sr implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f13585;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ ur f13586;

    public sr(ur urVar, int i2) {
        this.f13586 = urVar;
        this.f13585 = i2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        vr vrVar = this.f13586.f14813;
        int i2 = vrVar.f15403;
        int i3 = this.f13585;
        if (i2 != i3) {
            vrVar.f15403 = i3;
            vrVar.notifyDataSetChanged();
        }
        xr xrVar = vrVar.f15400;
        int i4 = vrVar.f15401[i3];
        bs bsVar = xrVar.f16370;
        int i5 = bsVar.f3391;
        if (i5 == i4) {
            bsVar.f3389.onColorSelected(bsVar.f3387, i5);
            bsVar.dismiss();
        } else {
            bsVar.f3391 = i4;
            if (bsVar.f3388) {
                bsVar.m3827(i4);
            }
        }
    }
}
