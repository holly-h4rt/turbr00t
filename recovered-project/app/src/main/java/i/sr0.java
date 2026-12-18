package i;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class sr0 extends ViewGroup implements nr0 {

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final /* synthetic */ int f13587 = 0;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public Matrix f13588;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final rr0 f13589;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public ViewGroup f13590;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public View f13591;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f13592;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final View f13593;

    public sr0(View view) {
        super(view.getContext());
        this.f13589 = new rr0(this);
        this.f13593 = view;
        setWillNotDraw(false);
        setClipChildren(false);
        setLayerType(2, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        View view = this.f13593;
        view.setTag(R.id.ghost_view, this);
        view.getViewTreeObserver().addOnPreDrawListener(this.f13589);
        z83.m10339(view, 4);
        if (view.getParent() != null) {
            ((View) view.getParent()).invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        View view = this.f13593;
        view.getViewTreeObserver().removeOnPreDrawListener(this.f13589);
        z83.m10339(view, 0);
        view.setTag(R.id.ghost_view, null);
        if (view.getParent() != null) {
            ((View) view.getParent()).invalidate();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        qe3.m8485(canvas, true);
        canvas.setMatrix(this.f13588);
        View view = this.f13593;
        z83.m10339(view, 0);
        view.invalidate();
        z83.m10339(view, 4);
        drawChild(canvas, view, getDrawingTime());
        qe3.m8485(canvas, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
    }

    @Override // android.view.View, i.nr0
    public final void setVisibility(int i2) {
        super.setVisibility(i2);
        View view = this.f13593;
        if (((sr0) view.getTag(R.id.ghost_view)) == this) {
            z83.m10339(view, i2 == 0 ? 4 : 0);
        }
    }

    @Override // i.nr0
    /* renamed from: ۦۖ۫ */
    public final void mo7567(ViewGroup viewGroup, View view) {
        this.f13590 = viewGroup;
        this.f13591 = view;
    }
}
