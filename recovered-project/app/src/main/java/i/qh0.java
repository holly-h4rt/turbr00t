package i;

import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qh0 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final yy f12321;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ReentrantLock f12322;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final hq f12320 = new hq(20);

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final LinkedHashMap f12319 = new LinkedHashMap();

    public qh0(String str, boolean z) {
        ReentrantLock reentrantLock;
        synchronized (f12320) {
            LinkedHashMap linkedHashMap = f12319;
            Object obj = linkedHashMap.get(str);
            if (obj == null) {
                obj = new ReentrantLock();
                linkedHashMap.put(str, obj);
            }
            reentrantLock = (ReentrantLock) obj;
        }
        this.f12322 = reentrantLock;
        this.f12321 = z ? new yy(str, 19) : null;
    }
}
