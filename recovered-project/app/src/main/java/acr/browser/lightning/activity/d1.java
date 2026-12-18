package acr.browser.lightning.activity;

import acr.browser.lightning.activity.WebSiteSettingsActivity;
import acr.browser.lightning.view.LightningView;
import android.widget.EditText;
import i.kt2;
import i.li1;
import i.m01;
import i.m30;
import i.mi1;
import i.n01;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class d1 implements m01, li1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f36;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f37;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f38;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f39;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f40;

    public /* synthetic */ d1(TranslationBarController translationBarController, boolean[] zArr, LightningView lightningView, int i2, String str) {
        this.f38 = translationBarController;
        this.f40 = zArr;
        this.f39 = lightningView;
        this.f37 = i2;
        this.f36 = str;
    }

    public /* synthetic */ d1(WebSiteSettingsActivity.SettingAdapter.ViewHolder viewHolder, EditText editText, EditText editText2, WebSiteSettingsActivity.Data data, int i2) {
        this.f38 = viewHolder;
        this.f40 = editText;
        this.f39 = editText2;
        this.f36 = data;
        this.f37 = i2;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        ((WebSiteSettingsActivity.SettingAdapter.ViewHolder) this.f38).lambda$new$10((EditText) this.f40, (EditText) this.f39, (WebSiteSettingsActivity.Data) this.f36, this.f37, mi1Var, m30Var);
    }

    @Override // i.m01
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public void mo1158(int i2, int i3, n01 n01Var) {
        ((TranslationBarController) this.f38).lambda$chooseLanguage$8((boolean[]) this.f40, (LightningView) this.f39, this.f37, (String) this.f36, i2, i3, (kt2) n01Var);
    }
}
