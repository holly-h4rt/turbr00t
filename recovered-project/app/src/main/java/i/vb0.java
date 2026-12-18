package i;

import carbon.widget.CheckBox;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class vb0 implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f15120;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f15121;

    public /* synthetic */ vb0(CheckBox checkBox, int i2) {
        this.f15120 = i2;
        this.f15121 = checkBox;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f15120;
        CheckBox checkBox = this.f15121;
        if (i2 == 0 || i2 == 1 || i2 == 2 || (i2 != 3 && (i2 == 4 || i2 != 5))) {
            checkBox.setChecked(false);
        } else {
            checkBox.setChecked(true);
        }
    }
}
