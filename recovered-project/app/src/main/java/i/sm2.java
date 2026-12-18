package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class sm2 implements jx {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ThreadLocal f13542;

    public sm2(ThreadLocal threadLocal) {
        this.f13542 = threadLocal;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof sm2) && y21.m9980(this.f13542, ((sm2) obj).f13542);
        }
        return true;
    }

    public final int hashCode() {
        return this.f13542.hashCode();
    }

    public final String toString() {
        return "ThreadLocalKey(threadLocal=" + this.f13542 + ')';
    }
}
