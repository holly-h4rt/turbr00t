package i;

import android.animation.ValueAnimator;
import android.os.Build;
import android.os.Looper;
import android.view.Choreographer;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class y6 {

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static final ThreadLocal f16569 = new ThreadLocal();

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final yy f16570;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public w6 f16574;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final df2 f16576 = new df2(0);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ArrayList f16575 = new ArrayList();

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final mz f16577 = new mz(this, 4);

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final n1 f16572 = new n1(this, 1);

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public boolean f16571 = false;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public float f16573 = 1.0f;

    public y6(yy yyVar) {
        this.f16570 = yyVar;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean m10048() {
        yy yyVar = this.f16570;
        yyVar.getClass();
        return Thread.currentThread() == ((Looper) yyVar.f17018).getThread();
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [i.v6, android.animation.ValueAnimator$DurationScaleChangeListener] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m10049(sg2 sg2Var) {
        ArrayList arrayList = this.f16575;
        if (arrayList.size() == 0) {
            ((Choreographer) this.f16570.f17017).postFrameCallback(new x6(this.f16572));
            if (Build.VERSION.SDK_INT >= 33) {
                this.f16573 = ValueAnimator.getDurationScale();
                final w6 w6Var = this.f16574;
                if (w6Var == null) {
                    w6Var = new w6(this);
                    this.f16574 = w6Var;
                }
                if (w6Var.f15576 == null) {
                    ?? r4 = new ValueAnimator.DurationScaleChangeListener() { // from class: i.v6
                        @Override // android.animation.ValueAnimator.DurationScaleChangeListener
                        public final void onChanged(float f) {
                            w6.this.f15575.f16573 = f;
                        }
                    };
                    w6Var.f15576 = r4;
                    ValueAnimator.registerDurationScaleChangeListener(r4);
                }
            }
        }
        if (arrayList.contains(sg2Var)) {
            return;
        }
        arrayList.add(sg2Var);
    }
}
