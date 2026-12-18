package i;

import acr.browser.lightning.activity.MyAppCompatActivity;
import com.turbr00t.idm.R;
import idm.internet.download.manager.AdblockWhitelistActivity;
import java.util.Arrays;
import java.util.HashSet;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class q3 implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f11971;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ AdblockWhitelistActivity f11972;

    public /* synthetic */ q3(AdblockWhitelistActivity adblockWhitelistActivity, int i2) {
        this.f11971 = i2;
        this.f11972 = adblockWhitelistActivity;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        xg0 w3Var;
        int i2 = this.f11971;
        AdblockWhitelistActivity adblockWhitelistActivity = this.f11972;
        if (i2 != 0) {
            int i3 = AdblockWhitelistActivity.f17534;
            String trimmedText = MyAppCompatActivity.getTrimmedText(mi1Var.f9660);
            if (trimmedText.length() <= 0) {
                new ei1(adblockWhitelistActivity).title(adblockWhitelistActivity.getString(R.string.title_error) + "!").content(adblockWhitelistActivity.getString(R.string.invalid_url)).positiveText(adblockWhitelistActivity.getString(R.string.action_ok)).show();
                return;
            }
            w3Var = new t3(adblockWhitelistActivity, mi1Var, new HashSet(Arrays.asList(trimmedText.split("\r?\n"))), mi1Var);
        } else {
            int i4 = AdblockWhitelistActivity.f17534;
            w3Var = new w3(adblockWhitelistActivity, mi1Var, 0);
        }
        w3Var.execute();
    }
}
