package i;

import acr.browser.lightning.activity.MediaController;
import acr.browser.lightning.utils.AdBlock;
import android.content.Context;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class k3 implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f8143;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f8144 = 1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ int f8145;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f8146;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ boolean f8147;

    public /* synthetic */ k3(MediaController mediaController, int i2, String str, boolean z) {
        this.f8146 = mediaController;
        this.f8145 = i2;
        this.f8143 = str;
        this.f8147 = z;
    }

    public /* synthetic */ k3(AdBlock.Delegate delegate, Context context, boolean z, int i2) {
        this.f8146 = delegate;
        this.f8143 = context;
        this.f8147 = z;
        this.f8145 = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f8144;
        boolean z = this.f8147;
        Object obj = this.f8143;
        int i3 = this.f8145;
        Object obj2 = this.f8146;
        if (i2 != 0) {
            ((MediaController) obj2).lambda$scheduleOverlayRotationRequestedClear$16(i3, (String) obj, z);
        } else {
            ((AdBlock.Delegate) obj2).lambda$loadEngine$2((Context) obj, z, i3);
        }
    }
}
