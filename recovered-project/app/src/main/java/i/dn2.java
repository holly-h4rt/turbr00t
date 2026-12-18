package i;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class dn2 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final cn2 f4547 = new Object();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public long f4548;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public boolean f4549;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public long f4550;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public boolean mo4868() {
        return this.f4549;
    }

    /* renamed from: ۦۖۡ */
    public void mo4015() {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.f4549 && this.f4548 - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    /* renamed from: ۦۖۢ */
    public dn2 mo4016(long j) {
        this.f4549 = true;
        this.f4548 = j;
        return this;
    }

    /* renamed from: ۦۖۦ */
    public dn2 mo4017(long j) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeUnit.getClass();
        if (j >= 0) {
            this.f4550 = timeUnit.toNanos(j);
            return this;
        }
        jk.m6317(f30.m5270(j, "timeout < 0: "));
        return null;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public dn2 mo4869() {
        this.f4550 = 0L;
        return this;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public dn2 mo4870() {
        this.f4549 = false;
        return this;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public long mo4871() {
        if (this.f4549) {
            return this.f4548;
        }
        jk.m6318("No deadline");
        return 0L;
    }
}
