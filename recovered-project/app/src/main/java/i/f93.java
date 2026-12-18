package i;

import android.graphics.Matrix;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class f93 extends e93 {
    @Override // i.uv2
    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final float mo5328(View view) {
        return view.getTransitionAlpha();
    }

    @Override // i.e93
    /* renamed from: ۦۘۖ */
    public final void mo5100(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }

    @Override // i.e93
    /* renamed from: ۦۘۘ */
    public final void mo5101(View view, int i2) {
        view.setTransitionVisibility(i2);
    }

    @Override // i.e93
    /* renamed from: ۦۘۙ */
    public final void mo5102(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // i.e93
    /* renamed from: ۦۘ۟ */
    public final void mo5103(View view, int i2, int i3, int i4, int i5) {
        view.setLeftTopRightBottom(i2, i3, i4, i5);
    }

    @Override // i.e93
    /* renamed from: ۦۘۡ */
    public final void mo5104(View view, Matrix matrix) {
        view.setAnimationMatrix(matrix);
    }

    @Override // i.uv2
    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public final void mo5329(View view, float f) {
        view.setTransitionAlpha(f);
    }
}
