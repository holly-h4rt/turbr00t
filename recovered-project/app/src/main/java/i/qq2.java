package i;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.ActionBar$LayoutParams;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ToolbarWidgetWrapper;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qq2 extends b2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public boolean f12429;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public boolean f12430;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public boolean f12431;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final ArrayList f12432 = new ArrayList();

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final zh1 f12433 = new zh1(this, 22);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Window.Callback f12434;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ToolbarWidgetWrapper f12435;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final pq2 f12436;

    public qq2(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        oq2 oq2Var = new oq2(this);
        toolbar.getClass();
        ToolbarWidgetWrapper toolbarWidgetWrapper = new ToolbarWidgetWrapper(toolbar, false);
        this.f12435 = toolbarWidgetWrapper;
        callback.getClass();
        this.f12434 = callback;
        toolbarWidgetWrapper.setWindowCallback(callback);
        toolbar.setOnMenuItemClickListener(oq2Var);
        toolbarWidgetWrapper.setWindowTitle(charSequence);
        this.f12436 = new pq2(this);
    }

    @Override // i.b2
    /* renamed from: ۥۡ۬ۗ */
    public final void mo3412() {
        m8690(0, 2);
    }

    @Override // i.b2
    /* renamed from: ۦۖۖ */
    public final void mo3413() {
        m8690(0, 8);
    }

    @Override // i.b2
    /* renamed from: ۦۖۗ */
    public final void mo3414(int i2) {
        this.f12435.setNavigationContentDescription(i2);
    }

    @Override // i.b2
    /* renamed from: ۦۖۘ */
    public final void mo3415(int i2) {
        ToolbarWidgetWrapper toolbarWidgetWrapper = this.f12435;
        View inflate = LayoutInflater.from(toolbarWidgetWrapper.getContext()).inflate(i2, toolbarWidgetWrapper.getViewGroup(), false);
        ActionBar$LayoutParams actionBar$LayoutParams = new ActionBar$LayoutParams(-2, -2);
        if (inflate != null) {
            inflate.setLayoutParams(actionBar$LayoutParams);
        }
        toolbarWidgetWrapper.setCustomView(inflate);
    }

    @Override // i.b2
    /* renamed from: ۦۖۙ */
    public final void mo3416(boolean z) {
    }

    @Override // i.b2
    /* renamed from: ۦۖۚ */
    public final boolean mo3596(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            mo3597();
        }
        return true;
    }

    @Override // i.b2
    /* renamed from: ۦۖۛ */
    public final boolean mo3597() {
        return this.f12435.showOverflowMenu();
    }

    @Override // i.b2
    /* renamed from: ۦۖۜ */
    public final void mo3417() {
        m8690(16, 16);
    }

    @Override // i.b2
    /* renamed from: ۦۖ۟ */
    public final void mo3418(boolean z) {
        m8690(4, 4);
    }

    @Override // i.b2
    /* renamed from: ۦۖ۠ */
    public final int mo3419() {
        return this.f12435.getDisplayOptions();
    }

    @Override // i.b2
    /* renamed from: ۦۖۡ */
    public final Context mo3420() {
        return this.f12435.getContext();
    }

    @Override // i.b2
    /* renamed from: ۦۖۢ */
    public final View mo3421() {
        return this.f12435.getCustomView();
    }

    @Override // i.b2
    /* renamed from: ۦۖۤ */
    public final void mo3598() {
        this.f12435.getViewGroup().removeCallbacks(this.f12433);
    }

    @Override // i.b2
    /* renamed from: ۦۖۥ */
    public final boolean mo3422(int i2, KeyEvent keyEvent) {
        boolean z = this.f12429;
        ToolbarWidgetWrapper toolbarWidgetWrapper = this.f12435;
        if (!z) {
            toolbarWidgetWrapper.setMenuCallbacks(new rd0(this), new pq2(this));
            this.f12429 = true;
        }
        Menu menu = toolbarWidgetWrapper.getMenu();
        if (menu == null) {
            return false;
        }
        menu.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return menu.performShortcut(i2, keyEvent, 0);
    }

    @Override // i.b2
    /* renamed from: ۦۖۦ */
    public final boolean mo3599() {
        ToolbarWidgetWrapper toolbarWidgetWrapper = this.f12435;
        ViewGroup viewGroup = toolbarWidgetWrapper.getViewGroup();
        zh1 zh1Var = this.f12433;
        viewGroup.removeCallbacks(zh1Var);
        ViewGroup viewGroup2 = toolbarWidgetWrapper.getViewGroup();
        u53 u53Var = i63.f7043;
        viewGroup2.postOnAnimation(zh1Var);
        return true;
    }

    @Override // i.b2
    /* renamed from: ۦۖۧ */
    public final void mo3423() {
    }

    @Override // i.b2
    /* renamed from: ۦۖۨ */
    public final boolean mo3424() {
        ToolbarWidgetWrapper toolbarWidgetWrapper = this.f12435;
        if (!toolbarWidgetWrapper.hasExpandedActionView()) {
            return false;
        }
        toolbarWidgetWrapper.collapseActionView();
        return true;
    }

    @Override // i.b2
    /* renamed from: ۦۖ۫ */
    public final boolean mo3600() {
        return this.f12435.hideOverflowMenu();
    }

    @Override // i.b2
    /* renamed from: ۦۖ۬ */
    public final void mo3425(boolean z) {
        if (z != this.f12430) {
            this.f12430 = z;
            ArrayList arrayList = this.f12432;
            if (arrayList.size() > 0) {
                arrayList.get(0).getClass();
                mw.m7332();
            }
        }
    }

    @Override // i.b2
    /* renamed from: ۦۗۡ */
    public final void mo3427(String str) {
        this.f12435.setTitle(str);
    }

    @Override // i.b2
    /* renamed from: ۦۗۢ */
    public final void mo3428(CharSequence charSequence) {
        this.f12435.setWindowTitle(charSequence);
    }

    @Override // i.b2
    /* renamed from: ۦۗۤ */
    public final void mo3429(boolean z) {
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final void m8690(int i2, int i3) {
        ToolbarWidgetWrapper toolbarWidgetWrapper = this.f12435;
        toolbarWidgetWrapper.setDisplayOptions((i2 & i3) | ((~i3) & toolbarWidgetWrapper.getDisplayOptions()));
    }

    @Override // i.b2
    /* renamed from: ۦۗ۫ */
    public final void mo3434(Drawable drawable) {
        this.f12435.setNavigationIcon(drawable);
    }

    @Override // i.b2
    /* renamed from: ۦۗ۬ */
    public final void mo3435(boolean z) {
    }
}
