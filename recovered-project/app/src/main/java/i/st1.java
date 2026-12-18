package i;

import android.text.method.SingleLineTransformationMethod;
import android.view.View;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class st1 extends SingleLineTransformationMethod {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public Locale f13615;

    @Override // android.text.method.ReplacementTransformationMethod, android.text.method.TransformationMethod
    public final CharSequence getTransformation(CharSequence charSequence, View view) {
        CharSequence transformation = super.getTransformation(charSequence, view);
        if (transformation != null) {
            return transformation.toString().toUpperCase(this.f13615);
        }
        return null;
    }
}
