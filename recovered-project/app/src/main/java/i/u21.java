package i;

import java.util.concurrent.ConcurrentHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class u21 extends ConcurrentHashMap {
    private static final long serialVersionUID = 1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final u21 f14394 = new u21();

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Object f14395;

    public u21() {
        super(180, 0.8f, 4);
        this.f14395 = new Object();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String m9443(String str) {
        String str2 = (String) get(str);
        if (str2 != null) {
            return str2;
        }
        if (size() >= 180) {
            synchronized (this.f14395) {
                if (size() >= 180) {
                    clear();
                }
            }
        }
        String intern = str.intern();
        put(intern, intern);
        return intern;
    }
}
