package i;

import android.view.MenuItem;
import android.view.Window;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class pq2 implements rk1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ qq2 f11794;

    public /* synthetic */ pq2(qq2 qq2Var) {
        this.f11794 = qq2Var;
    }

    @Override // i.rk1
    public boolean onMenuItemSelected(tk1 tk1Var, MenuItem menuItem) {
        return false;
    }

    @Override // i.rk1
    public void onMenuModeChange(tk1 tk1Var) {
        qq2 qq2Var = this.f11794;
        boolean isOverflowMenuShowing = qq2Var.f12435.isOverflowMenuShowing();
        Window.Callback callback = qq2Var.f12434;
        if (isOverflowMenuShowing) {
            callback.onPanelClosed(R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, tk1Var);
        } else if (callback.onPreparePanel(0, null, tk1Var)) {
            callback.onMenuOpened(R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, tk1Var);
        }
    }
}
