package i;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.core.content.ContextCompat;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class f2 implements jk2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public PorterDuff.Mode f5311;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f5312;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public CharSequence f5313;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public ColorStateList f5314;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f5315;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f5316;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f5317;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public char f5318;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public char f5319;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public Context f5320;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public CharSequence f5321;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public int f5322;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public Drawable f5323;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public CharSequence f5324;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public CharSequence f5325;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public Intent f5326;

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        return null;
    }

    @Override // i.jk2, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f5322;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f5318;
    }

    @Override // i.jk2, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f5321;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        return this.f5323;
    }

    @Override // i.jk2, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f5314;
    }

    @Override // i.jk2, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f5311;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f5326;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return R.id.home;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // i.jk2, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f5317;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f5319;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f5325;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f5324;
        return charSequence == null ? this.f5325 : charSequence;
    }

    @Override // i.jk2, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f5313;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return this.f5315 & 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f5315 & 2) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f5315 & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.f5315 & 8) == 0;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c) {
        this.f5318 = Character.toLowerCase(c);
        return this;
    }

    @Override // i.jk2, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c, int i2) {
        this.f5318 = Character.toLowerCase(c);
        this.f5322 = KeyEvent.normalizeMetaState(i2);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z) {
        this.f5315 = (z ? 1 : 0) | (this.f5315 & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z) {
        this.f5315 = (z ? 2 : 0) | (this.f5315 & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.f5321 = charSequence;
        return this;
    }

    @Override // i.jk2, android.view.MenuItem
    public final jk2 setContentDescription(CharSequence charSequence) {
        this.f5321 = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z) {
        this.f5315 = (z ? 16 : 0) | (this.f5315 & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i2) {
        this.f5323 = ContextCompat.getDrawable(this.f5320, i2);
        m5255();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f5323 = drawable;
        m5255();
        return this;
    }

    @Override // i.jk2, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f5314 = colorStateList;
        this.f5312 = true;
        m5255();
        return this;
    }

    @Override // i.jk2, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f5311 = mode;
        this.f5316 = true;
        m5255();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f5326 = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c) {
        this.f5319 = c;
        return this;
    }

    @Override // i.jk2, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c, int i2) {
        this.f5319 = c;
        this.f5317 = KeyEvent.normalizeMetaState(i2);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2) {
        this.f5319 = c;
        this.f5318 = Character.toLowerCase(c2);
        return this;
    }

    @Override // i.jk2, android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2, int i2, int i3) {
        this.f5319 = c;
        this.f5317 = KeyEvent.normalizeMetaState(i2);
        this.f5318 = Character.toLowerCase(c2);
        this.f5322 = KeyEvent.normalizeMetaState(i3);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i2) {
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i2) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i2) {
        this.f5325 = this.f5320.getResources().getString(i2);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f5325 = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f5324 = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.f5313 = charSequence;
        return this;
    }

    @Override // i.jk2, android.view.MenuItem
    public final jk2 setTooltipText(CharSequence charSequence) {
        this.f5313 = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z) {
        this.f5315 = (this.f5315 & 8) | (z ? 0 : 8);
        return this;
    }

    @Override // i.jk2
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final m2 mo5253() {
        return null;
    }

    @Override // i.jk2
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final jk2 mo5254(m2 m2Var) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m5255() {
        Drawable drawable = this.f5323;
        if (drawable != null) {
            if (this.f5312 || this.f5316) {
                this.f5323 = drawable;
                Drawable mutate = drawable.mutate();
                this.f5323 = mutate;
                if (this.f5312) {
                    mutate.setTintList(this.f5314);
                }
                if (this.f5316) {
                    this.f5323.setTintMode(this.f5311);
                }
            }
        }
    }
}
