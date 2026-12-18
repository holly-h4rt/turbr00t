package i;

import java.util.concurrent.locks.ReentrantLock;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class na extends Thread {
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        ReentrantLock reentrantLock;
        oa m8022;
        while (true) {
            try {
                reentrantLock = oa.f10633;
                reentrantLock.lock();
                try {
                    m8022 = p12.m8022();
                } finally {
                    reentrantLock.unlock();
                }
            } catch (InterruptedException unused) {
            }
            if (m8022 == oa.f10632) {
                oa.f10632 = null;
                return;
            } else {
                reentrantLock.unlock();
                if (m8022 != null) {
                    m8022.mo3787();
                }
            }
        }
    }
}
