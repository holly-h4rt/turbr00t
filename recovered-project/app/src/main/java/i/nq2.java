package i;

import androidx.appcompat.widget.Toolbar;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class nq2 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f10347;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Toolbar f10348;

    public /* synthetic */ nq2(Toolbar toolbar, int i2) {
        this.f10347 = i2;
        this.f10348 = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f10347;
        Toolbar toolbar = this.f10348;
        if (i2 != 0) {
            toolbar.invalidateMenu();
        } else {
            toolbar.collapseActionView();
        }
    }
}
