package i;

import acr.browser.lightning.view.Barcode;
import android.view.View;
import android.view.Window;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class bc3 extends e10 {
    public final Window O;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final ed1 f3165;

    public bc3(Window window, ed1 ed1Var) {
        this.O = window;
        this.f3165 = ed1Var;
    }

    @Override // i.e10
    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void mo3731(int i2) {
        int i3;
        for (int i4 = 1; i4 <= 512; i4 <<= 1) {
            if ((i2 & i4) != 0) {
                if (i4 != 1) {
                    i3 = 2;
                    if (i4 != 2) {
                        if (i4 == 8) {
                            ((qr0) this.f3165.f4996).mo4831();
                        }
                    }
                } else {
                    i3 = 4;
                }
                m3733(i3);
            }
        }
    }

    @Override // i.e10
    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final boolean mo3732() {
        return (this.O.getDecorView().getSystemUiVisibility() & 8192) != 0;
    }

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public final void m3733(int i2) {
        View decorView = this.O.getDecorView();
        decorView.setSystemUiVisibility(i2 | decorView.getSystemUiVisibility());
    }

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public final void m3734(int i2) {
        View decorView = this.O.getDecorView();
        decorView.setSystemUiVisibility((~i2) & decorView.getSystemUiVisibility());
    }

    @Override // i.e10
    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public final void mo3735(int i2) {
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                if (i3 == 1) {
                    m3734(4);
                    this.O.clearFlags(Barcode.UPC_E);
                } else if (i3 == 2) {
                    m3734(2);
                } else if (i3 == 8) {
                    ((qr0) this.f3165.f4996).mo4832();
                }
            }
        }
    }

    @Override // i.e10
    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public final void mo3736(int i2) {
        this.O.getDecorView().setTag(356039078, Integer.valueOf(i2));
        if (i2 == 0) {
            m3734(6144);
            return;
        }
        if (i2 == 1) {
            m3734(4096);
            m3733(2048);
        } else if (i2 == 2) {
            m3734(2048);
            m3733(4096);
        }
    }

    @Override // i.e10
    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public final void mo3737(boolean z) {
        if (!z) {
            m3734(8192);
            return;
        }
        Window window = this.O;
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        m3733(8192);
    }
}
