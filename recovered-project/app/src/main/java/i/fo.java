package i;

import android.animation.ValueAnimator;
import android.view.MenuItem;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fo implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f5688;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5689 = 1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f5690;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f5691;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f5692;

    public fo(View view, kb3 kb3Var, bb3 bb3Var, ValueAnimator valueAnimator) {
        this.f5690 = view;
        this.f5692 = kb3Var;
        this.f5691 = bb3Var;
        this.f5688 = valueAnimator;
    }

    public fo(mz mzVar, go goVar, MenuItem menuItem, tk1 tk1Var) {
        this.f5688 = mzVar;
        this.f5690 = goVar;
        this.f5692 = menuItem;
        this.f5691 = tk1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f5689;
        Object obj = this.f5688;
        Object obj2 = this.f5691;
        Object obj3 = this.f5692;
        Object obj4 = this.f5690;
        if (i2 != 0) {
            fb3.m5336((View) obj4, (kb3) obj3, (bb3) obj2);
            ((ValueAnimator) obj).start();
            return;
        }
        ho hoVar = (ho) ((mz) obj).f9939;
        MenuItem menuItem = (MenuItem) obj3;
        go goVar = (go) obj4;
        if (goVar != null) {
            hoVar.f6796 = true;
            goVar.f6259.close(false);
            hoVar.f6796 = false;
        }
        if (menuItem.isEnabled() && menuItem.hasSubMenu()) {
            ((tk1) obj2).performItemAction(menuItem, 4);
        }
    }
}
