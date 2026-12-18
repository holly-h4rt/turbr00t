package i;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import java.lang.ref.WeakReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class za3 extends j2 implements rk1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public yy f17222;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public WeakReference f17223;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ ab3 f17224;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final tk1 f17225;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Context f17226;

    public za3(ab3 ab3Var, Context context, yy yyVar) {
        this.f17224 = ab3Var;
        this.f17226 = context;
        this.f17222 = yyVar;
        tk1 defaultShowAsAction = new tk1(context).setDefaultShowAsAction(1);
        this.f17225 = defaultShowAsAction;
        defaultShowAsAction.setCallback(this);
    }

    @Override // i.rk1
    public final boolean onMenuItemSelected(tk1 tk1Var, MenuItem menuItem) {
        yy yyVar = this.f17222;
        if (yyVar != null) {
            return ((i2) yyVar.f17017).mo5975(this, menuItem);
        }
        return false;
    }

    @Override // i.rk1
    public final void onMenuModeChange(tk1 tk1Var) {
        if (this.f17222 != null) {
            mo6119();
            this.f17224.f2647.showOverflowMenu();
        }
    }

    @Override // i.j2
    /* renamed from: ۦۖۘ */
    public final void mo6110(CharSequence charSequence) {
        this.f17224.f2647.setTitle(charSequence);
    }

    @Override // i.j2
    /* renamed from: ۦۖۙ */
    public final void mo6111(boolean z) {
        this.f7515 = z;
        this.f17224.f2647.setTitleOptional(z);
    }

    @Override // i.j2
    /* renamed from: ۦۖۚ */
    public final void mo6112(CharSequence charSequence) {
        this.f17224.f2647.setSubtitle(charSequence);
    }

    @Override // i.j2
    /* renamed from: ۦۖۛ */
    public final void mo6113(int i2) {
        mo6110(this.f17224.f2654.getResources().getString(i2));
    }

    @Override // i.j2
    /* renamed from: ۦۖ۠ */
    public final CharSequence mo6114() {
        return this.f17224.f2647.getSubtitle();
    }

    @Override // i.j2
    /* renamed from: ۦۖۡ */
    public final CharSequence mo6115() {
        return this.f17224.f2647.getTitle();
    }

    @Override // i.j2
    /* renamed from: ۦۖۢ */
    public final MenuInflater mo6116() {
        return new ik2(this.f17226);
    }

    @Override // i.j2
    /* renamed from: ۦۖۤ */
    public final void mo6117(View view) {
        this.f17224.f2647.setCustomView(view);
        this.f17223 = new WeakReference(view);
    }

    @Override // i.j2
    /* renamed from: ۦۖۥ */
    public final void mo6118(int i2) {
        mo6112(this.f17224.f2654.getResources().getString(i2));
    }

    @Override // i.j2
    /* renamed from: ۦۖۦ */
    public final void mo6119() {
        if (this.f17224.f2649 == this) {
            tk1 tk1Var = this.f17225;
            tk1Var.stopDispatchingItemsChanged();
            try {
                this.f17222.mo5974(this, tk1Var);
            } finally {
                tk1Var.startDispatchingItemsChanged();
            }
        }
    }

    @Override // i.j2
    /* renamed from: ۦۖۧ */
    public final boolean mo6120() {
        return this.f17224.f2647.isTitleOptional();
    }

    @Override // i.j2
    /* renamed from: ۦۖۨ */
    public final View mo6121() {
        WeakReference weakReference = this.f17223;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // i.j2
    /* renamed from: ۦۖ۫ */
    public final void mo6122() {
        ab3 ab3Var = this.f17224;
        if (ab3Var.f2649 == this) {
            if (ab3Var.f2637) {
                ab3Var.f2650 = this;
                ab3Var.f2642 = this.f17222;
            } else {
                this.f17222.mo5976(this);
            }
            this.f17222 = null;
            ab3Var.m3433(false);
            ab3Var.f2647.closeMode();
            ab3Var.f2655.setHideOnContentScrollEnabled(ab3Var.f2658);
            ab3Var.f2649 = null;
        }
    }

    @Override // i.j2
    /* renamed from: ۦۖ۬ */
    public final tk1 mo6123() {
        return this.f17225;
    }
}
