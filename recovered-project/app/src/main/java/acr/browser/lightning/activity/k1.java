package acr.browser.lightning.activity;

import acr.browser.lightning.activity.WebSiteSettingsActivity;
import i.li1;
import i.m30;
import i.mi1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class k1 implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f127;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ WebSiteSettingsActivity.SettingAdapter.ViewHolder f128;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ int f129;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ WebSiteSettingsActivity.Data f130;

    public /* synthetic */ k1(WebSiteSettingsActivity.SettingAdapter.ViewHolder viewHolder, WebSiteSettingsActivity.Data data, int i2, int i3) {
        this.f127 = i3;
        this.f128 = viewHolder;
        this.f130 = data;
        this.f129 = i2;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f127;
        int i3 = this.f129;
        WebSiteSettingsActivity.Data data = this.f130;
        WebSiteSettingsActivity.SettingAdapter.ViewHolder viewHolder = this.f128;
        if (i2 == 0) {
            viewHolder.lambda$new$11(data, i3, mi1Var, m30Var);
        } else if (i2 != 1) {
            viewHolder.lambda$new$7(data, i3, mi1Var, m30Var);
        } else {
            viewHolder.lambda$new$4(data, i3, mi1Var, m30Var);
        }
    }
}
