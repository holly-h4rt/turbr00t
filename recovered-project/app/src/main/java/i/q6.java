package i;

import android.graphics.drawable.Drawable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class q6 implements Drawable.Callback {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f12049 = 1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Object f12050;

    public /* synthetic */ q6() {
    }

    public q6(u6 u6Var) {
        this.f12050 = u6Var;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    private final void m8347(Drawable drawable) {
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        if (this.f12049 == 0) {
            ((u6) this.f12050).invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        int i2 = this.f12049;
        Object obj = this.f12050;
        if (i2 == 0) {
            ((u6) obj).scheduleSelf(runnable, j);
            return;
        }
        Drawable.Callback callback = (Drawable.Callback) obj;
        if (callback != null) {
            callback.scheduleDrawable(drawable, runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        int i2 = this.f12049;
        Object obj = this.f12050;
        if (i2 == 0) {
            ((u6) obj).unscheduleSelf(runnable);
            return;
        }
        Drawable.Callback callback = (Drawable.Callback) obj;
        if (callback != null) {
            callback.unscheduleDrawable(drawable, runnable);
        }
    }
}
