package i;

import acr.browser.lightning.activity.PageResourceListActivity;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.PopupMenu;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class it1 implements li1, PopupMenu.OnMenuItemClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ PageResourceListActivity f7418;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ ai f7419;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ int f7420;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ View f7421;

    public /* synthetic */ it1(PageResourceListActivity pageResourceListActivity, View view, int i2, ai aiVar) {
        this.f7418 = pageResourceListActivity;
        this.f7421 = view;
        this.f7420 = i2;
        this.f7419 = aiVar;
    }

    public /* synthetic */ it1(PageResourceListActivity pageResourceListActivity, ai aiVar, View view, int i2) {
        this.f7418 = pageResourceListActivity;
        this.f7419 = aiVar;
        this.f7421 = view;
        this.f7420 = i2;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        this.f7418.lambda$showInfo$11(this.f7421, this.f7420, this.f7419, mi1Var, m30Var);
    }

    @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        boolean lambda$showCosmeticMenu$13;
        lambda$showCosmeticMenu$13 = this.f7418.lambda$showCosmeticMenu$13(this.f7419, this.f7421, this.f7420, menuItem);
        return lambda$showCosmeticMenu$13;
    }
}
