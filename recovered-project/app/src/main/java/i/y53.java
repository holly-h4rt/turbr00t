package i;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class y53 implements View.OnApplyWindowInsetsListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ View f16566;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public ac3 f16567 = null;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ tr1 f16568;

    public y53(View view, tr1 tr1Var) {
        this.f16566 = view;
        this.f16568 = tr1Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        ac3 onApplyWindowInsets;
        ac3 m3442 = ac3.m3442(view, windowInsets);
        int i2 = Build.VERSION.SDK_INT;
        tr1 tr1Var = this.f16568;
        if (i2 < 30) {
            z53.m10329(windowInsets, this.f16566);
            if (m3442.equals(this.f16567)) {
                onApplyWindowInsets = tr1Var.onApplyWindowInsets(view, m3442);
                return onApplyWindowInsets.m3445();
            }
        }
        this.f16567 = m3442;
        onApplyWindowInsets = tr1Var.onApplyWindowInsets(view, m3442);
        if (i2 < 30) {
            u53 u53Var = i63.f7043;
            x53.m9886(view);
        }
        return onApplyWindowInsets.m3445();
    }
}
