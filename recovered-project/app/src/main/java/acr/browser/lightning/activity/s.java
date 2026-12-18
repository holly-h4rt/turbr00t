package acr.browser.lightning.activity;

import android.content.Context;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import i.d43;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class s implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f190;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f191;

    public /* synthetic */ s(Object obj, int i2) {
        this.f190 = i2;
        this.f191 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f190;
        Object obj = this.f191;
        if (i2 == 0) {
            d43.m4632((Context) obj, true, false);
        } else if (i2 != 1) {
            TranslationBarController.lambda$setSiteMode$12((WebsiteSettingsInfo) obj);
        } else {
            d43.m4461((Context) obj);
        }
    }
}
