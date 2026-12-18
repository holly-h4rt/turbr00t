package i;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ih2 extends j2 implements rk1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public yy f7264;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public WeakReference f7265;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean f7266;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public ActionBarContextView f7267;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Context f7268;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public tk1 f7269;

    @Override // i.rk1
    public final boolean onMenuItemSelected(tk1 tk1Var, MenuItem menuItem) {
        return ((i2) this.f7264.f17017).mo5975(this, menuItem);
    }

    @Override // i.rk1
    public final void onMenuModeChange(tk1 tk1Var) {
        mo6119();
        this.f7267.showOverflowMenu();
    }

    @Override // i.j2
    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void mo6110(CharSequence charSequence) {
        this.f7267.setTitle(charSequence);
    }

    @Override // i.j2
    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final void mo6111(boolean z) {
        this.f7515 = z;
        this.f7267.setTitleOptional(z);
    }

    @Override // i.j2
    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void mo6112(CharSequence charSequence) {
        this.f7267.setSubtitle(charSequence);
    }

    @Override // i.j2
    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void mo6113(int i2) {
        mo6110(this.f7268.getString(i2));
    }

    @Override // i.j2
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final CharSequence mo6114() {
        return this.f7267.getSubtitle();
    }

    @Override // i.j2
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final CharSequence mo6115() {
        return this.f7267.getTitle();
    }

    @Override // i.j2
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final MenuInflater mo6116() {
        return new ik2(this.f7267.getContext());
    }

    @Override // i.j2
    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void mo6117(View view) {
        this.f7267.setCustomView(view);
        this.f7265 = view != null ? new WeakReference(view) : null;
    }

    @Override // i.j2
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void mo6118(int i2) {
        mo6112(this.f7268.getString(i2));
    }

    @Override // i.j2
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void mo6119() {
        this.f7264.mo5974(this, this.f7269);
    }

    @Override // i.j2
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final boolean mo6120() {
        return this.f7267.isTitleOptional();
    }

    @Override // i.j2
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final View mo6121() {
        WeakReference weakReference = this.f7265;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // i.j2
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void mo6122() {
        if (this.f7266) {
            return;
        }
        this.f7266 = true;
        this.f7264.mo5976(this);
    }

    @Override // i.j2
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final tk1 mo6123() {
        return this.f7269;
    }
}
