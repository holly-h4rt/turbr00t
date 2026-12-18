package i;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fk2 extends ActionMode {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final j2 f5657;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Context f5658;

    public fk2(Context context, j2 j2Var) {
        this.f5658 = context;
        this.f5657 = j2Var;
    }

    @Override // android.view.ActionMode
    public final void finish() {
        this.f5657.mo6122();
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return this.f5657.mo6121();
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return new ll1(this.f5658, this.f5657.mo6123());
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return this.f5657.mo6116();
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return this.f5657.mo6114();
    }

    @Override // android.view.ActionMode
    public final Object getTag() {
        return this.f5657.f7514;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return this.f5657.mo6115();
    }

    @Override // android.view.ActionMode
    public final boolean getTitleOptionalHint() {
        return this.f5657.f7515;
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
        this.f5657.mo6119();
    }

    @Override // android.view.ActionMode
    public final boolean isTitleOptional() {
        return this.f5657.mo6120();
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
        this.f5657.mo6117(view);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int i2) {
        this.f5657.mo6118(i2);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
        this.f5657.mo6112(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTag(Object obj) {
        this.f5657.f7514 = obj;
    }

    @Override // android.view.ActionMode
    public final void setTitle(int i2) {
        this.f5657.mo6113(i2);
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
        this.f5657.mo6110(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTitleOptionalHint(boolean z) {
        this.f5657.mo6111(z);
    }
}
