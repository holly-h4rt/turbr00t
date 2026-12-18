package i;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class zk1 implements jk2 {
    public MenuItem.OnActionExpandListener O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public CharSequence f17359;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public CharSequence f17360;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final tk1 f17363;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public Drawable f17365;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public MenuItem.OnMenuItemClickListener f17366;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public rj2 f17367;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public CharSequence f17368;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public CharSequence f17369;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int f17370;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public char f17372;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public Intent f17373;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public char f17374;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int f17375;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f17376;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int f17377;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public ContextMenu.ContextMenuInfo f17378;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public m2 f17382;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public int f17384;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public View f17385;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public int f17371 = 4096;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public int f17364 = 4096;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f17362 = 0;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public ColorStateList f17361 = null;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public PorterDuff.Mode f17386 = null;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public boolean f17387 = false;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public boolean f17381 = false;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public boolean f17379 = false;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public int f17380 = 16;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public boolean f17383 = false;

    public zk1(tk1 tk1Var, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6) {
        this.f17363 = tk1Var;
        this.f17376 = i3;
        this.f17375 = i2;
        this.f17377 = i4;
        this.f17370 = i5;
        this.f17368 = charSequence;
        this.f17384 = i6;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static void m10416(int i2, int i3, String str, StringBuilder sb) {
        if ((i2 & i3) == i3) {
            sb.append(str);
        }
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f17384 & 8) != 0) {
            if (this.f17385 == null) {
                return true;
            }
            MenuItem.OnActionExpandListener onActionExpandListener = this.O;
            if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
                return this.f17363.collapseItemActionView(this);
            }
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        MenuItem.OnActionExpandListener onActionExpandListener;
        if (m10417() && ((onActionExpandListener = this.O) == null || onActionExpandListener.onMenuItemActionExpand(this))) {
            return this.f17363.expandItemActionView(this);
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.f17385;
        if (view != null) {
            return view;
        }
        m2 m2Var = this.f17382;
        if (m2Var == null) {
            return null;
        }
        View onCreateActionView = m2Var.onCreateActionView(this);
        this.f17385 = onCreateActionView;
        return onCreateActionView;
    }

    @Override // i.jk2, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f17364;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f17372;
    }

    @Override // i.jk2, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f17359;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f17375;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f17365;
        if (drawable == null) {
            if (this.f17362 == 0) {
                return null;
            }
            drawable = qe3.m8512(this.f17363.getContext(), this.f17362);
            this.f17362 = 0;
            this.f17365 = drawable;
        }
        return m10419(drawable);
    }

    @Override // i.jk2, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f17361;
    }

    @Override // i.jk2, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f17386;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f17373;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f17376;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f17378;
    }

    @Override // i.jk2, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f17371;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f17374;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f17377;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f17367;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f17368;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f17369;
        return charSequence == null ? this.f17368 : charSequence;
    }

    @Override // i.jk2, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f17360;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f17367 != null;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.f17383;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f17380 & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f17380 & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f17380 & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        m2 m2Var = this.f17382;
        if (m2Var == null || !m2Var.overridesItemVisibility()) {
            if ((this.f17380 & 8) != 0) {
                return false;
            }
        } else if ((this.f17380 & 8) != 0 || !this.f17382.isVisible()) {
            return false;
        }
        return true;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i2) {
        int i3;
        tk1 tk1Var = this.f17363;
        Context context = tk1Var.getContext();
        View inflate = LayoutInflater.from(context).inflate(i2, (ViewGroup) new LinearLayout(context), false);
        this.f17385 = inflate;
        this.f17382 = null;
        if (inflate != null && inflate.getId() == -1 && (i3 = this.f17376) > 0) {
            inflate.setId(i3);
        }
        tk1Var.onItemActionRequestChanged(this);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i2;
        this.f17385 = view;
        this.f17382 = null;
        if (view != null && view.getId() == -1 && (i2 = this.f17376) > 0) {
            view.setId(i2);
        }
        this.f17363.onItemActionRequestChanged(this);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c) {
        if (this.f17372 != c) {
            this.f17372 = Character.toLowerCase(c);
            this.f17363.onItemsChanged(false);
        }
        return this;
    }

    @Override // i.jk2, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c, int i2) {
        if (this.f17372 != c || this.f17364 != i2) {
            this.f17372 = Character.toLowerCase(c);
            this.f17364 = KeyEvent.normalizeMetaState(i2);
            this.f17363.onItemsChanged(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z) {
        int i2 = this.f17380;
        int i3 = (z ? 1 : 0) | (i2 & (-2));
        this.f17380 = i3;
        if (i2 != i3) {
            this.f17363.onItemsChanged(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z) {
        int i2 = this.f17380;
        int i3 = i2 & 4;
        tk1 tk1Var = this.f17363;
        if (i3 != 0) {
            tk1Var.setExclusiveItemChecked(this);
        } else {
            int i4 = (z ? 2 : 0) | (i2 & (-3));
            this.f17380 = i4;
            if (i2 != i4) {
                tk1Var.onItemsChanged(false);
            }
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // i.jk2, android.view.MenuItem
    public final jk2 setContentDescription(CharSequence charSequence) {
        this.f17359 = charSequence;
        this.f17363.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z) {
        int i2 = this.f17380;
        this.f17380 = z ? i2 | 16 : i2 & (-17);
        this.f17363.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i2) {
        this.f17365 = null;
        this.f17362 = i2;
        this.f17379 = true;
        this.f17363.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f17362 = 0;
        this.f17365 = drawable;
        this.f17379 = true;
        this.f17363.onItemsChanged(false);
        return this;
    }

    @Override // i.jk2, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f17361 = colorStateList;
        this.f17387 = true;
        this.f17379 = true;
        this.f17363.onItemsChanged(false);
        return this;
    }

    @Override // i.jk2, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f17386 = mode;
        this.f17381 = true;
        this.f17379 = true;
        this.f17363.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f17373 = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c) {
        if (this.f17374 != c) {
            this.f17374 = c;
            this.f17363.onItemsChanged(false);
        }
        return this;
    }

    @Override // i.jk2, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c, int i2) {
        if (this.f17374 != c || this.f17371 != i2) {
            this.f17374 = c;
            this.f17371 = KeyEvent.normalizeMetaState(i2);
            this.f17363.onItemsChanged(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.O = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f17366 = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2) {
        this.f17374 = c;
        this.f17372 = Character.toLowerCase(c2);
        this.f17363.onItemsChanged(false);
        return this;
    }

    @Override // i.jk2, android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2, int i2, int i3) {
        this.f17374 = c;
        this.f17371 = KeyEvent.normalizeMetaState(i2);
        this.f17372 = Character.toLowerCase(c2);
        this.f17364 = KeyEvent.normalizeMetaState(i3);
        this.f17363.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i2) {
        int i3 = i2 & 3;
        if (i3 != 0 && i3 != 1 && i3 != 2) {
            jk.m6316("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        } else {
            this.f17384 = i2;
            this.f17363.onItemActionRequestChanged(this);
        }
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i2) {
        setShowAsAction(i2);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i2) {
        setTitle(this.f17363.getContext().getString(i2));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f17368 = charSequence;
        this.f17363.onItemsChanged(false);
        rj2 rj2Var = this.f17367;
        if (rj2Var != null) {
            rj2Var.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f17369 = charSequence;
        this.f17363.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // i.jk2, android.view.MenuItem
    public final jk2 setTooltipText(CharSequence charSequence) {
        this.f17360 = charSequence;
        this.f17363.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z) {
        int i2 = this.f17380;
        int i3 = (z ? 0 : 8) | (i2 & (-9));
        this.f17380 = i3;
        if (i2 != i3) {
            this.f17363.onItemVisibleChanged(this);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f17368;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final boolean m10417() {
        m2 m2Var;
        if ((this.f17384 & 8) == 0) {
            return false;
        }
        View view = this.f17385;
        if (view == null && (m2Var = this.f17382) != null) {
            view = m2Var.onCreateActionView(this);
            this.f17385 = view;
        }
        return view != null;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m10418(boolean z) {
        this.f17380 = (z ? 4 : 0) | (this.f17380 & (-5));
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final Drawable m10419(Drawable drawable) {
        if (drawable != null && this.f17379 && (this.f17387 || this.f17381)) {
            drawable = drawable.mutate();
            if (this.f17387) {
                drawable.setTintList(this.f17361);
            }
            if (this.f17381) {
                drawable.setTintMode(this.f17386);
            }
            this.f17379 = false;
        }
        return drawable;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m10420(boolean z) {
        int i2 = this.f17380;
        this.f17380 = z ? i2 | 32 : i2 & (-33);
    }

    @Override // i.jk2
    /* renamed from: ۦۖۨ */
    public final m2 mo5253() {
        return this.f17382;
    }

    @Override // i.jk2
    /* renamed from: ۦۖ۫ */
    public final jk2 mo5254(m2 m2Var) {
        m2 m2Var2 = this.f17382;
        if (m2Var2 != null) {
            m2Var2.reset();
        }
        this.f17385 = null;
        this.f17382 = m2Var;
        this.f17363.onItemsChanged(true);
        m2 m2Var3 = this.f17382;
        if (m2Var3 != null) {
            m2Var3.setVisibilityListener(new ed1(this, 6));
        }
        return this;
    }
}
