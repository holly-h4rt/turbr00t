package i;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class n31 extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean f9976 = true;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ q31 f9977;

    public n31(q31 q31Var) {
        this.f9977 = q31Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        View m8344;
        androidx.recyclerview.widget.y childViewHolder;
        q31 q31Var = this.f9977;
        m31 m31Var = q31Var.f11984;
        if (!this.f9976 || (m8344 = q31Var.m8344(motionEvent)) == null || (childViewHolder = q31Var.f11982.getChildViewHolder(m8344)) == null || !m31Var.hasDragFlag(q31Var.f11982, childViewHolder)) {
            return;
        }
        int pointerId = motionEvent.getPointerId(0);
        int i2 = q31Var.f11987;
        if (pointerId == i2) {
            int findPointerIndex = motionEvent.findPointerIndex(i2);
            float x = motionEvent.getX(findPointerIndex);
            float y = motionEvent.getY(findPointerIndex);
            q31Var.f11992 = x;
            q31Var.f11990 = y;
            q31Var.f11993 = 0.0f;
            q31Var.f11996 = 0.0f;
            if (m31Var.isLongPressDragEnabled()) {
                q31Var.m8338(childViewHolder, 2);
            }
        }
    }
}
