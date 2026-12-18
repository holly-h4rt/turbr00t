package acr.browser.lightning.activity;

import acr.browser.lightning.activity.MyAppCompatActivity;
import acr.browser.lightning.view.LightningView;
import android.view.MenuItem;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.PopupMenu;
import i.l72;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class s0 implements l72, PopupMenu.OnMenuItemClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f192;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f193;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f194;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f195;

    public /* synthetic */ s0(Object obj, Object obj2, Object obj3, int i2) {
        this.f192 = i2;
        this.f193 = obj;
        this.f195 = obj2;
        this.f194 = obj3;
    }

    @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        boolean lambda$onMoreClicked$1;
        lambda$onMoreClicked$1 = ((TranslationBarController) this.f193).lambda$onMoreClicked$1((LightningView) this.f195, (String) this.f194, menuItem);
        return lambda$onMoreClicked$1;
    }

    @Override // i.l72
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public void mo1160(l72 l72Var) {
        int i2 = this.f192;
        Object obj = this.f194;
        Object obj2 = this.f195;
        AtomicInteger atomicInteger = (AtomicInteger) this.f193;
        if (i2 != 0) {
            MyAppCompatActivity.PopupMenuFix.lambda$onCreateView$5(atomicInteger, (ViewGroup) obj2, (t) obj, l72Var);
        } else {
            MyAppCompatActivity.PopupMenuFix.lambda$onCreateView$2(atomicInteger, (ActionMenuItemView) obj2, (v) obj, l72Var);
        }
    }
}
