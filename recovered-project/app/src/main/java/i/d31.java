package i;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class d31 extends vq0 implements mq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f4040;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d31(int i2, Object obj, Class cls, String str, String str2, int i3, int i4) {
        super(obj, str, i2, str2, i3, cls);
        this.f4040 = i4;
    }

    @Override // i.mq0
    public final Object invoke(Object obj) {
        int i2 = this.f4040;
        zw2 zw2Var = zw2.f17509;
        if (i2 != 0) {
            ((d51) this.receiver).mo4051((Throwable) obj);
        } else {
            ((Set) obj).getClass();
            e31 e31Var = (e31) this.receiver;
            ReentrantLock reentrantLock = e31Var.f4825;
            reentrantLock.lock();
            try {
                List m6836 = lr.m6836(e31Var.f4829.values());
                reentrantLock.unlock();
                Iterator it = m6836.iterator();
                if (it.hasNext()) {
                    ((or1) it.next()).getClass();
                    throw null;
                }
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        return zw2Var;
    }
}
