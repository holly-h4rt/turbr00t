package i;

import android.view.View;
import idm.internet.download.manager.SavedPasswords;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class za2 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f17220;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ SavedPasswords f17221;

    public /* synthetic */ za2(SavedPasswords savedPasswords, int i2) {
        this.f17220 = i2;
        this.f17221 = savedPasswords;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f17220;
        SavedPasswords savedPasswords = this.f17221;
        if (i2 != 0) {
            savedPasswords.m10827(null);
        } else {
            try {
                savedPasswords.finish();
            } catch (Exception unused) {
            }
        }
    }
}
