package acr.browser.lightning.activity;

import acr.browser.lightning.activity.AdblockerSourceManagementActivity;
import acr.browser.lightning.activity.PasswordManagerActivity;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f18;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f19;

    public /* synthetic */ c(Object obj, int i2) {
        this.f18 = i2;
        this.f19 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f18;
        Object obj = this.f19;
        if (i2 == 0) {
            AdblockerSourceManagementActivity.AdblockerSourceListAdapter.ViewHolder.m66((AdblockerSourceManagementActivity.AdblockerSourceListAdapter.ViewHolder) obj, view);
        } else if (i2 != 1) {
            PasswordManagerActivity.CredentialGroupBottomSheet.m834((PasswordManagerActivity.CredentialGroupBottomSheet) obj, view);
        } else {
            AdblockerSourceManagementActivity.AdblockerSourceListAdapter.ViewHolder.m68((AdblockerSourceManagementActivity.AdblockerSourceListAdapter.ViewHolder) obj, view);
        }
    }
}
