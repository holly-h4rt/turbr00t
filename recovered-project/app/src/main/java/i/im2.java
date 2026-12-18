package i;

import idm.internet.download.manager.TempFilesDeletionService;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class im2 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7339;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ TempFilesDeletionService f7340;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ String f7341;

    public /* synthetic */ im2(TempFilesDeletionService tempFilesDeletionService, String str, int i2) {
        this.f7339 = i2;
        this.f7340 = tempFilesDeletionService;
        this.f7341 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f7341;
        TempFilesDeletionService tempFilesDeletionService = this.f7340;
        int i2 = TempFilesDeletionService.f18010;
        tempFilesDeletionService.m10832(str);
    }
}
