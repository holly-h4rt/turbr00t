package i;

import android.view.View;
import android.widget.TextView;
import com.afollestad.materialdialogs.internal.MDRootLayout;
import com.google.android.material.R;
import com.google.android.material.snackbar.Snackbar;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public abstract class he0 {
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static Snackbar m5796(View view, CharSequence charSequence, int i2) {
        if ((view instanceof MDRootLayout) && i2 != -2 && i2 != 0 && i2 != -1) {
            i2 = -1;
        }
        Snackbar actionTextColor = Snackbar.make(view, charSequence, i2).setActionTextColor(-1);
        try {
            ((TextView) actionTextColor.getView().findViewById(R.id.snackbar_text)).setMaxLines(8);
        } catch (Throwable unused) {
        }
        return actionTextColor;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static Snackbar m5797(int i2, View view) {
        return m5796(view, view.getContext().getString(i2), -1);
    }
}
