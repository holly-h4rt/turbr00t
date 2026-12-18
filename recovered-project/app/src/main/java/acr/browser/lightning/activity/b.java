package acr.browser.lightning.activity;

import acr.browser.lightning.activity.AdblockerSourceManagementActivity;
import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.HideElementFilterSourceActivity;
import android.widget.CompoundButton;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f10;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f11;

    public /* synthetic */ b(Object obj, int i2) {
        this.f11 = i2;
        this.f10 = obj;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        int i2 = this.f11;
        Object obj = this.f10;
        if (i2 == 0) {
            AdblockerSourceManagementActivity.AdblockerSourceListAdapter.ViewHolder.m67((AdblockerSourceManagementActivity.AdblockerSourceListAdapter.ViewHolder) obj, compoundButton, z);
        } else if (i2 != 1) {
            HideElementFilterSourceActivity.FilterListAdapter.ViewHolder.m569((HideElementFilterSourceActivity.FilterListAdapter.ViewHolder) obj, compoundButton, z);
        } else {
            BrowserActivity.AnonymousClass25.m333((BrowserActivity.AnonymousClass25) obj, compoundButton, z);
        }
    }
}
