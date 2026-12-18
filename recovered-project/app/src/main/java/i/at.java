package i;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class at {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f2841 = AtomicIntegerFieldUpdater.newUpdater(at.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Throwable f2842;

    public at(boolean z, Throwable th) {
        this.f2842 = th;
        this._handled$volatile = z ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.f2842 + ']';
    }
}
