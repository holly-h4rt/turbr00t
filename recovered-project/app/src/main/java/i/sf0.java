package i;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class sf0 implements TransformationMethod {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final TransformationMethod f13465;

    public sf0(TransformationMethod transformationMethod) {
        this.f13465 = transformationMethod;
    }

    @Override // android.text.method.TransformationMethod
    public final CharSequence getTransformation(CharSequence charSequence, View view) {
        if (view.isInEditMode()) {
            return charSequence;
        }
        TransformationMethod transformationMethod = this.f13465;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, view);
        }
        if (charSequence == null || af0.m3466().m3470() != 1) {
            return charSequence;
        }
        af0 m3466 = af0.m3466();
        m3466.getClass();
        return m3466.m3467(charSequence, 0, charSequence.length());
    }

    @Override // android.text.method.TransformationMethod
    public final void onFocusChanged(View view, CharSequence charSequence, boolean z, int i2, Rect rect) {
        TransformationMethod transformationMethod = this.f13465;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(view, charSequence, z, i2, rect);
        }
    }
}
