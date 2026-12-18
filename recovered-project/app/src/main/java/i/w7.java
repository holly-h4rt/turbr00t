package i;

import android.graphics.Typeface;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class w7 implements ow {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ TextView f15586;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f15587;

    public /* synthetic */ w7(TextView textView, int i2) {
        this.f15587 = i2;
        this.f15586 = textView;
    }

    @Override // i.ow
    public final void accept(Object obj) {
        int i2 = this.f15587;
        TextView textView = this.f15586;
        if (i2 == 0) {
            AppCompatButton.m2116((AppCompatButton) textView, (Typeface) obj);
        } else if (i2 != 1) {
            AppCompatTextView.m2120((AppCompatTextView) textView, (Typeface) obj);
        } else {
            AppCompatEditText.m2118((AppCompatEditText) textView, (Typeface) obj);
        }
    }
}
