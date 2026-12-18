package acr.browser.lightning.activity;

import acr.browser.lightning.activity.ManualFilterSourceActivity;
import acr.browser.lightning.activity.PasswordManagerActivity;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class i0 implements View.OnLongClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f87;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ androidx.recyclerview.widget.y f88;

    public /* synthetic */ i0(androidx.recyclerview.widget.y yVar, int i2) {
        this.f87 = i2;
        this.f88 = yVar;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        boolean lambda$new$1;
        boolean lambda$new$12;
        int i2 = this.f87;
        androidx.recyclerview.widget.y yVar = this.f88;
        if (i2 != 0) {
            lambda$new$12 = ((PasswordManagerActivity.PasswordListAdapter.ViewHolder) yVar).lambda$new$1(view);
            return lambda$new$12;
        }
        lambda$new$1 = ((ManualFilterSourceActivity.FilterListAdapter.ViewHolder) yVar).lambda$new$1(view);
        return lambda$new$1;
    }
}
