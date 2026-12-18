package i;

import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.DecorContentParent;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class e8 implements ContentFrameLayout.OnAttachListener {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ n8 f4911;

    public e8(n8 n8Var) {
        this.f4911 = n8Var;
    }

    @Override // androidx.appcompat.widget.ContentFrameLayout.OnAttachListener
    public final void onAttachedFromWindow() {
    }

    @Override // androidx.appcompat.widget.ContentFrameLayout.OnAttachListener
    public final void onDetachedFromWindow() {
        n8 n8Var = this.f4911;
        DecorContentParent decorContentParent = n8Var.f10053;
        if (decorContentParent != null) {
            decorContentParent.dismissPopups();
        }
        if (n8Var.f10056 != null) {
            n8Var.f10058.getDecorView().removeCallbacks(n8Var.f10049);
            if (n8Var.f10056.isShowing()) {
                try {
                    n8Var.f10056.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            n8Var.f10056 = null;
        }
        x73 x73Var = n8Var.f10050;
        if (x73Var != null) {
            x73Var.m9900();
        }
        tk1 tk1Var = n8Var.m7511(0).f9476;
        if (tk1Var != null) {
            tk1Var.close();
        }
    }
}
