package i;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fu {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ArrayList f5776 = new ArrayList();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ReentrantReadWriteLock f5775 = new ReentrantReadWriteLock();

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m5445(eu euVar) {
        Lock readLock = this.f5775.readLock();
        try {
            readLock.lock();
            Iterator it = this.f5776.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (euVar.mo5205()) {
                    break;
                } else {
                    euVar.mo3540(next);
                }
            }
        } finally {
            readLock.unlock();
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m5446() {
        Lock writeLock = this.f5775.writeLock();
        try {
            writeLock.lock();
            this.f5776.clear();
        } finally {
            writeLock.unlock();
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m5447(Object obj) {
        Lock writeLock = this.f5775.writeLock();
        try {
            writeLock.lock();
            this.f5776.add(obj);
        } finally {
            writeLock.unlock();
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int m5448() {
        Lock readLock = this.f5775.readLock();
        try {
            readLock.lock();
            return this.f5776.size();
        } finally {
            readLock.unlock();
        }
    }
}
