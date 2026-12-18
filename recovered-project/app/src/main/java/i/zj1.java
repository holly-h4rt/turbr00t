package i;

import acr.browser.lightning.activity.PageResourceListActivity;
import acr.browser.lightning.activity.UrlToAppMappingActivity;
import acr.browser.lightning.fragment.MediaSettingsFragment;
import android.preference.Preference;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.widget.PopupMenu;
import com.rengwuxian.materialedittext.MaterialEditText;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class zj1 implements ki1, PopupMenu.OnMenuItemClickListener, li1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f17350;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f17351;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f17352;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f17353;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f17354;

    public /* synthetic */ zj1(UrlToAppMappingActivity urlToAppMappingActivity, MaterialEditText materialEditText, EditText editText, zx2 zx2Var, int i2) {
        this.f17352 = urlToAppMappingActivity;
        this.f17354 = materialEditText;
        this.f17353 = editText;
        this.f17350 = zx2Var;
        this.f17351 = i2;
    }

    public /* synthetic */ zj1(Object obj, Object obj2, Object obj3, int i2, Comparable comparable) {
        this.f17352 = obj;
        this.f17354 = obj2;
        this.f17353 = obj3;
        this.f17351 = i2;
        this.f17350 = comparable;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        ((UrlToAppMappingActivity) this.f17352).lambda$openMappingDialog$1((MaterialEditText) this.f17354, (EditText) this.f17353, (zx2) this.f17350, this.f17351, mi1Var, m30Var);
    }

    @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        boolean lambda$showMenu$20;
        lambda$showMenu$20 = ((PageResourceListActivity) this.f17352).lambda$showMenu$20((ai) this.f17354, (View) this.f17353, this.f17351, (u02) this.f17350, menuItem);
        return lambda$showMenu$20;
    }

    @Override // i.ki1
    /* renamed from: ۦۖ۬ */
    public boolean mo1157(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        boolean lambda$showOverlayToolbarPositionDialog$2;
        lambda$showOverlayToolbarPositionDialog$2 = ((MediaSettingsFragment) this.f17352).lambda$showOverlayToolbarPositionDialog$2((int[]) this.f17354, (ox0) this.f17353, this.f17351, (Preference) this.f17350, mi1Var, view, i2, charSequence);
        return lambda$showOverlayToolbarPositionDialog$2;
    }
}
