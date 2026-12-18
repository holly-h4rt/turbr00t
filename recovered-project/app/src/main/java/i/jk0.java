package i;

import androidx.biometric.internal.ui.FingerprintDialogActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class jk0 extends p71 implements lq0 {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ int f7857;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ FingerprintDialogActivity f7858;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jk0(FingerprintDialogActivity fingerprintDialogActivity, int i2) {
        super(0);
        this.f7857 = i2;
        this.f7858 = fingerprintDialogActivity;
    }

    @Override // i.lq0
    public final Object invoke() {
        int i2 = this.f7857;
        FingerprintDialogActivity fingerprintDialogActivity = this.f7858;
        return (i2 == 0 || (i2 != 1 && i2 == 2)) ? fingerprintDialogActivity.getViewModelStore() : fingerprintDialogActivity.getDefaultViewModelCreationExtras();
    }
}
