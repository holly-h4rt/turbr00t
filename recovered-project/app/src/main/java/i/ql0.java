package i;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import toan.android.floatingactionmenu.FloatingActionsMenu;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ql0 extends ViewGroup.LayoutParams {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public boolean f12366;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final /* synthetic */ FloatingActionsMenu f12367;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final yq1 f12368;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final yq1 f12369;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final yq1 f12370;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final yq1 f12371;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v0, types: [i.yq1, i.k43] */
    /* JADX WARN: Type inference failed for: r1v0, types: [i.yq1, i.k43] */
    /* JADX WARN: Type inference failed for: r2v0, types: [i.yq1, i.k43] */
    /* JADX WARN: Type inference failed for: r7v1, types: [i.yq1, i.k43] */
    public ql0(FloatingActionsMenu floatingActionsMenu, ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        String str;
        this.f12367 = floatingActionsMenu;
        ?? k43Var = new k43();
        this.f12370 = k43Var;
        ?? k43Var2 = new k43();
        this.f12369 = k43Var2;
        ?? k43Var3 = new k43();
        this.f12371 = k43Var3;
        ?? k43Var4 = new k43();
        this.f12368 = k43Var4;
        k43Var.m6467(FloatingActionsMenu.f18693);
        k43Var2.m6467(FloatingActionsMenu.f18692);
        DecelerateInterpolator decelerateInterpolator = FloatingActionsMenu.f18691;
        k43Var3.m6467(decelerateInterpolator);
        k43Var4.m6467(decelerateInterpolator);
        k43Var4.m10177("alpha");
        k43Var4.mo6466(1.0f, 0.0f);
        k43Var2.m10177("alpha");
        k43Var2.mo6466(0.0f, 1.0f);
        int i2 = floatingActionsMenu.f18694;
        if (i2 == 0 || i2 == 1) {
            str = "translationY";
        } else if (i2 != 2 && i2 != 3) {
            return;
        } else {
            str = "translationX";
        }
        k43Var3.m10177(str);
        k43Var.m10177(str);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m8605(View view) {
        FloatingActionsMenu floatingActionsMenu = this.f12367;
        g7 g7Var = floatingActionsMenu.f18708;
        g7 g7Var2 = floatingActionsMenu.f18706;
        yq1 yq1Var = this.f12368;
        yq1Var.m10178(view);
        yq1 yq1Var2 = this.f12371;
        yq1Var2.m10178(view);
        yq1 yq1Var3 = this.f12369;
        yq1Var3.m10178(view);
        yq1 yq1Var4 = this.f12370;
        yq1Var4.m10178(view);
        if (this.f12366) {
            return;
        }
        yq1Var4.m3348(new pl0(view));
        yq1Var2.m3348(new pl0(view));
        g7Var2.m5494(yq1Var);
        g7Var2.m5494(yq1Var2);
        g7Var.m5494(yq1Var3);
        g7Var.m5494(yq1Var4);
        this.f12366 = true;
    }
}
