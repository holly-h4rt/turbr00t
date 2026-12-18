package i;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class oa extends dn2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final long f10629;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static final Condition f10630;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static final long f10631;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static oa f10632;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static final ReentrantLock f10633;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static final gb f10634;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f10635;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int f10636 = -1;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public long f10637;

    /* JADX WARN: Type inference failed for: r0v0, types: [i.gb, java.lang.Object] */
    static {
        ?? obj = new Object();
        obj.f6062 = new oa[8];
        f10634 = obj;
        ReentrantLock reentrantLock = new ReentrantLock();
        f10633 = reentrantLock;
        Condition newCondition = reentrantLock.newCondition();
        newCondition.getClass();
        f10630 = newCondition;
        f10631 = 60000L;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        f10629 = 60000000000L;
    }

    /* renamed from: ۦۖۚ */
    public void mo3787() {
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final boolean m7645() {
        ReentrantLock reentrantLock = f10633;
        reentrantLock.lock();
        try {
            int i2 = this.f10635;
            boolean z = false;
            this.f10635 = 0;
            if (i2 == 1) {
                f10634.m5501(this);
            } else if (i2 == 2) {
                z = true;
            }
            return z;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* renamed from: ۦۖۥ */
    public IOException mo3788(IOException iOException) {
        throw null;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m7646() {
        long j = this.f4550;
        boolean z = this.f4549;
        if (j != 0 || z) {
            ReentrantLock reentrantLock = f10633;
            reentrantLock.lock();
            try {
                if (this.f10635 != 0) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                this.f10635 = 1;
                p12.m8023(this);
            } finally {
                reentrantLock.unlock();
            }
        }
    }
}
