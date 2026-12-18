package i;

import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class of0 extends gi {

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final nf0 f10694;

    public of0(TextView textView) {
        this.f10694 = new nf0(textView);
    }

    @Override // i.gi
    /* renamed from: ۦۗ۠ */
    public final boolean mo5632() {
        return this.f10694.f10235;
    }

    @Override // i.gi
    /* renamed from: ۦۗۧ */
    public final InputFilter[] mo5633(InputFilter[] inputFilterArr) {
        return af0.f2696 != null ? this.f10694.mo5633(inputFilterArr) : inputFilterArr;
    }

    @Override // i.gi
    /* renamed from: ۦۘۜ */
    public final void mo5634(boolean z) {
        boolean z2 = af0.f2696 != null;
        nf0 nf0Var = this.f10694;
        if (z2) {
            nf0Var.mo5634(z);
        } else {
            nf0Var.f10235 = z;
        }
    }

    @Override // i.gi
    /* renamed from: ۦۘۦ */
    public final void mo5635(boolean z) {
        if (af0.f2696 != null) {
            this.f10694.mo5635(z);
        }
    }

    @Override // i.gi
    /* renamed from: ۦۙۤ */
    public final TransformationMethod mo5636(TransformationMethod transformationMethod) {
        return af0.f2696 != null ? this.f10694.mo5636(transformationMethod) : transformationMethod;
    }
}
