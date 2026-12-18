package i;

import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class pg1 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f11685;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ j8 f11686;

    public /* synthetic */ pg1(j8 j8Var, int i2) {
        this.f11685 = i2;
        this.f11686 = j8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f11685;
        j8 j8Var = this.f11686;
        if (i2 != 0) {
            ((MainActivity) j8Var.f7633).f17895.m10970(false);
            return;
        }
        MainActivity mainActivity = (MainActivity) j8Var.f7633;
        try {
            d43.m4403(mainActivity.getApplicationContext());
            mainActivity.runOnUiThread(new pg1(j8Var, 1));
        } catch (Exception unused) {
        }
    }
}
