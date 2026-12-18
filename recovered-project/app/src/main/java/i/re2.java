package i;

import acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class re2 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f12898;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ ShortcutMenuStripSettingsActivity f12899;

    public /* synthetic */ re2(ShortcutMenuStripSettingsActivity shortcutMenuStripSettingsActivity, int i2) {
        this.f12898 = i2;
        this.f12899 = shortcutMenuStripSettingsActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f12898;
        ShortcutMenuStripSettingsActivity shortcutMenuStripSettingsActivity = this.f12899;
        if (i2 != 0) {
            ShortcutMenuStripSettingsActivity.m870(shortcutMenuStripSettingsActivity, view);
        } else {
            ShortcutMenuStripSettingsActivity.m871(shortcutMenuStripSettingsActivity, view);
        }
    }
}
