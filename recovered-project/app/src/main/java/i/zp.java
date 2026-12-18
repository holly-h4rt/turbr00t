package i;

import acr.browser.lightning.activity.PasswordManagerActivity;
import android.content.Context;
import android.content.Intent;
import idm.internet.download.manager.CheckAppVersion;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class zp implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f17429;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ int f17430;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Context f17431;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ boolean f17432;

    public /* synthetic */ zp(int i2, int i3, Context context, boolean z) {
        this.f17429 = i3;
        this.f17431 = context;
        this.f17430 = i2;
        this.f17432 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f17429;
        boolean z = this.f17432;
        int i3 = this.f17430;
        Context context = this.f17431;
        if (i2 != 0) {
            ((PasswordManagerActivity) context).lambda$requestAuthentication$4(i3, z);
            return;
        }
        Pattern pattern = CheckAppVersion.f17577;
        try {
            if (!d43.m4566(context).m7594(i3, "ab_rebuild_pid")) {
            }
        } catch (Throwable unused) {
        }
        try {
            Intent intent = new Intent("intent.action.ACTION_ADBLOCK_REBUILD_STATE").setPackage(context.getPackageName());
            if (z) {
                intent.putExtra("ab_rebuild_failed", true);
            }
            context.sendBroadcast(intent);
        } catch (Throwable unused2) {
        }
    }
}
