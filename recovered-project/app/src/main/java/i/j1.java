package i;

import acr.browser.lightning.fragment.AccessibilitySettingsFragment;
import android.content.Context;
import android.view.View;
import com.google.android.material.internal.ViewUtils;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class j1 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7505;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ boolean f7506;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f7507;

    public /* synthetic */ j1(int i2, Object obj, boolean z) {
        this.f7505 = i2;
        this.f7507 = obj;
        this.f7506 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f7505;
        boolean z = this.f7506;
        Object obj = this.f7507;
        if (i2 == 0) {
            AccessibilitySettingsFragment.m1541((Context) obj, z);
            return;
        }
        if (i2 == 1) {
            int i3 = MainActivity.f17890;
            ((MainActivity) obj).m10777(z);
        } else {
            if (i2 != 2) {
                ViewUtils.showKeyboard((View) obj, z);
                return;
            }
            w13 w13Var = (w13) obj;
            for (int i4 = 0; i4 < w13Var.getItemCount(); i4++) {
                ((x13) w13Var.getItem(i4)).f16027 = z;
            }
            w13Var.notifyDataSetChanged();
        }
    }
}
