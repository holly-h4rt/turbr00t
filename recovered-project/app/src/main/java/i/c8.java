package i;

import android.view.ViewGroup;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class c8 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3597;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ n8 f3598;

    public /* synthetic */ c8(n8 n8Var, int i2) {
        this.f3597 = i2;
        this.f3598 = n8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        int i2 = this.f3597;
        n8 n8Var = this.f3598;
        if (i2 == 0) {
            if ((n8Var.f10093 & 1) != 0) {
                n8Var.m7509(0);
            }
            if ((n8Var.f10093 & 4096) != 0) {
                n8Var.m7509(R.styleable.AppCompatTheme_textAppearanceSearchResultTitle);
            }
            n8Var.f10092 = false;
            n8Var.f10093 = 0;
            return;
        }
        n8Var.f10056.showAtLocation(n8Var.f10055, 55, 0, 0);
        x73 x73Var = n8Var.f10050;
        if (x73Var != null) {
            x73Var.m9900();
        }
        if (!n8Var.f10048 || (viewGroup = n8Var.f10081) == null || !viewGroup.isLaidOut()) {
            n8Var.f10055.setAlpha(1.0f);
            n8Var.f10055.setVisibility(0);
            return;
        }
        n8Var.f10055.setAlpha(0.0f);
        x73 m6039 = i63.m6039(n8Var.f10055);
        m6039.m9901(1.0f);
        n8Var.f10050 = m6039;
        m6039.m9895(new f8(this, 0));
    }
}
