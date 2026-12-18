package i;

import android.os.SystemClock;
import java.util.concurrent.FutureTask;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class bz2 {

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final long f3501;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean f3502;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public xm f3503;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public boolean f3504;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public FutureTask f3505;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f3507;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String f3508;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int f3506 = lz2.f9228.incrementAndGet();

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final long f3500 = SystemClock.elapsedRealtime() + 15000;

    public bz2(int i2, String str, boolean z, int i3) {
        this.f3507 = i2;
        this.f3508 = str;
        this.f3502 = z;
        this.f3501 = i3 > 0 ? SystemClock.elapsedRealtime() + i3 : Long.MAX_VALUE;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final synchronized void m3872() {
        this.f3503 = null;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final synchronized void m3873() {
        this.f3504 = true;
        lz2.f9214.removeCallbacksAndMessages(this);
        FutureTask futureTask = this.f3505;
        if (futureTask != null) {
            futureTask.cancel(true);
            lz2.f9216.remove(this.f3505);
            this.f3505 = null;
        }
        xm xmVar = this.f3503;
        if (xmVar != null) {
            xmVar.cancel();
            this.f3503 = null;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final synchronized void m3874() {
        this.f3505 = null;
    }
}
