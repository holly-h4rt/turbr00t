package i;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class dc3 extends e10 {
    public final WindowInsetsController O;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final Window f4360;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final ed1 f4361;

    public dc3(Window window, ed1 ed1Var) {
        this(window.getInsetsController(), ed1Var);
        this.f4360 = window;
    }

    public dc3(WindowInsetsController windowInsetsController, ed1 ed1Var) {
        this.O = windowInsetsController;
        this.f4361 = ed1Var;
    }

    @Override // i.e10
    /* renamed from: ۦۖۖ */
    public final void mo3731(int i2) {
        if ((i2 & 8) != 0) {
            ((qr0) this.f4361.f4996).mo4831();
        }
        this.O.hide(i2 & (-9));
    }

    @Override // i.e10
    /* renamed from: ۦۗ۫ */
    public boolean mo3732() {
        this.O.setSystemBarsAppearance(0, 0);
        return (this.O.getSystemBarsAppearance() & 8) != 0;
    }

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public final void m4811(int i2) {
        View decorView = this.f4360.getDecorView();
        decorView.setSystemUiVisibility(i2 | decorView.getSystemUiVisibility());
    }

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public final void m4812(int i2) {
        View decorView = this.f4360.getDecorView();
        decorView.setSystemUiVisibility((~i2) & decorView.getSystemUiVisibility());
    }

    @Override // i.e10
    /* renamed from: ۦۘۢ */
    public final void mo3735(int i2) {
        if ((i2 & 8) != 0) {
            ((qr0) this.f4361.f4996).mo4832();
        }
        this.O.show(i2 & (-9));
    }

    @Override // i.e10
    /* renamed from: ۦۘۤ */
    public void mo3736(int i2) {
        Window window = this.f4360;
        if (window == null) {
            this.O.setSystemBarsBehavior(i2);
            return;
        }
        window.getDecorView().setTag(356039078, Integer.valueOf(i2));
        if (i2 == 0) {
            m4812(6144);
            return;
        }
        if (i2 == 1) {
            m4812(4096);
            m4811(2048);
        } else if (i2 == 2) {
            m4812(2048);
            m4811(4096);
        }
    }

    @Override // i.e10
    /* renamed from: ۦۘ۫ */
    public final void mo3737(boolean z) {
        Window window = this.f4360;
        if (z) {
            if (window != null) {
                m4811(8192);
            }
            this.O.setSystemBarsAppearance(8, 8);
        } else {
            if (window != null) {
                m4812(8192);
            }
            this.O.setSystemBarsAppearance(0, 8);
        }
    }

    @Override // i.e10
    /* renamed from: ۦۘ۬ */
    public final void mo3953(boolean z) {
        Window window = this.f4360;
        if (z) {
            if (window != null) {
                m4811(16);
            }
            this.O.setSystemBarsAppearance(16, 16);
        } else {
            if (window != null) {
                m4812(16);
            }
            this.O.setSystemBarsAppearance(0, 16);
        }
    }
}
