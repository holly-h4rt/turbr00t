package i;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class uk1 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, gl1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public rj2 f14739;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public o5 f14740;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public ja1 f14741;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        rj2 rj2Var = this.f14739;
        ja1 ja1Var = this.f14741;
        ia1 ia1Var = ja1Var.f7655;
        if (ia1Var == null) {
            ia1Var = new ia1(ja1Var);
            ja1Var.f7655 = ia1Var;
        }
        rj2Var.performItemAction(ia1Var.getItem(i2), 0);
    }

    @Override // i.gl1
    public final void onCloseMenu(tk1 tk1Var, boolean z) {
        o5 o5Var;
        if ((z || tk1Var == this.f14739) && (o5Var = this.f14740) != null) {
            o5Var.dismiss();
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f14741.onCloseMenu(this.f14739, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        rj2 rj2Var = this.f14739;
        if (i2 == 82 || i2 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f14740.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f14740.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                rj2Var.close(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return rj2Var.performShortcut(i2, keyEvent, 0);
    }

    @Override // i.gl1
    public final boolean onOpenSubMenu(tk1 tk1Var) {
        return false;
    }
}
