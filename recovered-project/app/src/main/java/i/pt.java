package i;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class pt implements ot, ViewTreeObserver.OnDrawListener, Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final long f11813 = SystemClock.uptimeMillis() + 10000;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Runnable f11814;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ tt f11815;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f11816;

    public pt(tt ttVar) {
        this.f11815 = ttVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        this.f11814 = runnable;
        View decorView = this.f11815.getWindow().getDecorView();
        decorView.getClass();
        if (!this.f11816) {
            decorView.postOnAnimation(new n1(this, 8));
        } else if (y21.m9980(Looper.myLooper(), Looper.getMainLooper())) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z;
        Runnable runnable = this.f11814;
        if (runnable != null) {
            runnable.run();
            this.f11814 = null;
            kq0 fullyDrawnReporter = this.f11815.getFullyDrawnReporter();
            synchronized (fullyDrawnReporter.f8508) {
                z = fullyDrawnReporter.f8507;
            }
            if (!z) {
                return;
            }
        } else if (SystemClock.uptimeMillis() <= this.f11813) {
            return;
        }
        this.f11816 = false;
        this.f11815.getWindow().getDecorView().post(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f11815.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m8246(View view) {
        if (this.f11816) {
            return;
        }
        this.f11816 = true;
        view.getViewTreeObserver().addOnDrawListener(this);
    }
}
