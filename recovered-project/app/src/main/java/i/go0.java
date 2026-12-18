package i;

import androidx.fragment.app.Fragment;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class go0 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6262;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Fragment f6263;

    public /* synthetic */ go0(int i2, Fragment fragment) {
        this.f6262 = i2;
        this.f6263 = fragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f6262;
        Fragment fragment = this.f6263;
        if (i2 != 0) {
            fragment.callStartTransitionListener(false);
        } else {
            fragment.startPostponedEnterTransition();
        }
    }
}
