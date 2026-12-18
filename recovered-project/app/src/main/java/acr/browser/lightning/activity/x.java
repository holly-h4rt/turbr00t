package acr.browser.lightning.activity;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.HideElementFilterSourceActivity;
import acr.browser.lightning.activity.ManualFilterSourceActivity;
import android.view.View;
import i.hi1;
import i.ki1;
import i.li1;
import i.m30;
import i.mi1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class x implements ki1, li1, hi1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f218;

    public /* synthetic */ x(int i2) {
        this.f218 = i2;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f218;
        if (i2 == 4) {
            mi1Var.dismiss();
        } else if (i2 != 7) {
            mi1Var.dismiss();
        } else {
            mi1Var.dismiss();
        }
    }

    @Override // i.hi1
    public void onInput(mi1 mi1Var, CharSequence charSequence) {
        if (this.f218 != 6) {
            ManualFilterSourceActivity.FilterListAdapter.ViewHolder.lambda$new$2(mi1Var, charSequence);
        } else {
            HideElementFilterSourceActivity.FilterListAdapter.ViewHolder.lambda$editRecord$4(mi1Var, charSequence);
        }
    }

    @Override // i.ki1
    /* renamed from: ۦۖ۬ */
    public boolean mo1157(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        boolean lambda$onPostExecute$2;
        boolean lambda$onPostExecute$4;
        boolean lambda$onPostExecute$22;
        boolean lambda$onPostExecute$42;
        boolean lambda$onMenuItemClick$0;
        int i3 = this.f218;
        if (i3 == 0) {
            lambda$onPostExecute$2 = BrowserActivity.AnonymousClass63.AnonymousClass1.lambda$onPostExecute$2(mi1Var, view, i2, charSequence);
            return lambda$onPostExecute$2;
        }
        if (i3 == 1) {
            lambda$onPostExecute$4 = BrowserActivity.AnonymousClass63.AnonymousClass1.lambda$onPostExecute$4(mi1Var, view, i2, charSequence);
            return lambda$onPostExecute$4;
        }
        if (i3 == 2) {
            lambda$onPostExecute$22 = BrowserActivity.AnonymousClass64.AnonymousClass1.lambda$onPostExecute$2(mi1Var, view, i2, charSequence);
            return lambda$onPostExecute$22;
        }
        if (i3 != 3) {
            lambda$onMenuItemClick$0 = BrowserActivity.LinkAdapter.ViewHolder.AnonymousClass2.lambda$onMenuItemClick$0(mi1Var, view, i2, charSequence);
            return lambda$onMenuItemClick$0;
        }
        lambda$onPostExecute$42 = BrowserActivity.AnonymousClass64.AnonymousClass1.lambda$onPostExecute$4(mi1Var, view, i2, charSequence);
        return lambda$onPostExecute$42;
    }
}
