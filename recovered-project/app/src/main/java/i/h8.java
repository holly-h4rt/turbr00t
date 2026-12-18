package i;

import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class h8 implements Window.Callback {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean f6503;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ n8 f6504;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Window.Callback f6505;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public pq2 f6506;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f6507;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f6508;

    public h8(n8 n8Var, Window.Callback callback) {
        this.f6504 = n8Var;
        if (callback != null) {
            this.f6505 = callback;
        } else {
            jk.m6316("Window callback may not be null");
            throw null;
        }
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.f6505.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z = this.f6507;
        Window.Callback callback = this.f6505;
        return z ? callback.dispatchKeyEvent(keyEvent) : this.f6504.m7508(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        if (this.f6505.dispatchKeyShortcutEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        n8 n8Var = this.f6504;
        n8Var.m7504();
        b2 b2Var = n8Var.f10060;
        if (b2Var != null && b2Var.mo3422(keyCode, keyEvent)) {
            return true;
        }
        m8 m8Var = n8Var.f10072;
        if (m8Var != null && n8Var.m7507(m8Var, keyEvent.getKeyCode(), keyEvent)) {
            m8 m8Var2 = n8Var.f10072;
            if (m8Var2 == null) {
                return true;
            }
            m8Var2.f9467 = true;
            return true;
        }
        if (n8Var.f10072 == null) {
            m8 m7511 = n8Var.m7511(0);
            n8Var.m7500(m7511, keyEvent);
            boolean m7507 = n8Var.m7507(m7511, keyEvent.getKeyCode(), keyEvent);
            m7511.f9466 = false;
            if (m7507) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.f6505.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.f6505.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.f6505.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.f6505.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.f6505.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.f6505.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.f6508) {
            this.f6505.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i2, Menu menu) {
        if (i2 != 0 || (menu instanceof tk1)) {
            return this.f6505.onCreatePanelMenu(i2, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i2) {
        pq2 pq2Var = this.f6506;
        if (pq2Var != null) {
            View view = i2 == 0 ? new View(pq2Var.f11794.f12435.getContext()) : null;
            if (view != null) {
                return view;
            }
        }
        return this.f6505.onCreatePanelView(i2);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.f6505.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i2, MenuItem menuItem) {
        return this.f6505.onMenuItemSelected(i2, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i2, Menu menu) {
        m5739(i2, menu);
        if (i2 == 108) {
            n8 n8Var = this.f6504;
            n8Var.m7504();
            b2 b2Var = n8Var.f10060;
            if (b2Var != null) {
                b2Var.mo3425(true);
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i2, Menu menu) {
        if (this.f6503) {
            this.f6505.onPanelClosed(i2, menu);
            return;
        }
        m5741(i2, menu);
        n8 n8Var = this.f6504;
        if (i2 == 108) {
            n8Var.m7504();
            b2 b2Var = n8Var.f10060;
            if (b2Var != null) {
                b2Var.mo3425(false);
                return;
            }
            return;
        }
        if (i2 == 0) {
            m8 m7511 = n8Var.m7511(i2);
            if (m7511.f9464) {
                n8Var.m7515(m7511, false);
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        pe2.m8195(this.f6505, z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i2, View view, Menu menu) {
        tk1 tk1Var = menu instanceof tk1 ? (tk1) menu : null;
        if (i2 == 0 && tk1Var == null) {
            return false;
        }
        if (tk1Var != null) {
            tk1Var.setOverrideVisibleItems(true);
        }
        pq2 pq2Var = this.f6506;
        if (pq2Var != null) {
            qq2 qq2Var = pq2Var.f11794;
            if (i2 == 0 && !qq2Var.f12431) {
                qq2Var.f12435.setMenuPrepared();
                qq2Var.f12431 = true;
            }
        }
        boolean onPreparePanel = this.f6505.onPreparePanel(i2, view, menu);
        if (tk1Var != null) {
            tk1Var.setOverrideVisibleItems(false);
        }
        return onPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i2) {
        tk1 tk1Var = this.f6504.m7511(0).f9476;
        if (tk1Var != null) {
            m5738(list, tk1Var, i2);
        } else {
            m5738(list, menu, i2);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.f6505.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return this.f6505.onSearchRequested(searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.f6505.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        this.f6505.onWindowFocusChanged(z);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i2) {
        if (i2 != 0) {
            return this.f6505.onWindowStartingActionMode(callback, i2);
        }
        n8 n8Var = this.f6504;
        p7 p7Var = new p7(n8Var.f10057, callback);
        j2 mo3698 = n8Var.mo3698(p7Var);
        if (mo3698 != null) {
            return p7Var.m8107(mo3698);
        }
        return null;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m5738(List list, Menu menu, int i2) {
        this.f6505.onProvideKeyboardShortcuts(list, menu, i2);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean m5739(int i2, Menu menu) {
        return this.f6505.onMenuOpened(i2, menu);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m5740(Window.Callback callback) {
        try {
            this.f6508 = true;
            callback.onContentChanged();
        } finally {
            this.f6508 = false;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m5741(int i2, Menu menu) {
        this.f6505.onPanelClosed(i2, menu);
    }
}
