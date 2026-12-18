package i;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class j31 implements k32 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ q31 f7551;

    public j31(q31 q31Var) {
        this.f7551 = q31Var;
    }

    @Override // i.k32
    public final boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        int findPointerIndex;
        q31 q31Var = this.f7551;
        q31Var.f12001.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        k31 k31Var = null;
        if (actionMasked == 0) {
            q31Var.f11987 = motionEvent.getPointerId(0);
            q31Var.f11992 = motionEvent.getX();
            q31Var.f11990 = motionEvent.getY();
            VelocityTracker velocityTracker = q31Var.f12006;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            q31Var.f12006 = VelocityTracker.obtain();
            if (q31Var.f11999 == null) {
                ArrayList arrayList = q31Var.f11988;
                if (!arrayList.isEmpty()) {
                    View m8344 = q31Var.m8344(motionEvent);
                    int size = arrayList.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        k31 k31Var2 = (k31) arrayList.get(size);
                        if (k31Var2.f8155.itemView == m8344) {
                            k31Var = k31Var2;
                            break;
                        }
                        size--;
                    }
                }
                if (k31Var != null) {
                    androidx.recyclerview.widget.y yVar = k31Var.f8155;
                    q31Var.f11992 -= k31Var.f8158;
                    q31Var.f11990 -= k31Var.f8159;
                    q31Var.m8343(yVar, true);
                    if (q31Var.f11998.remove(yVar.itemView)) {
                        q31Var.f11984.clearView(q31Var.f11982, yVar);
                    }
                    q31Var.m8338(yVar, k31Var.f8156);
                    q31Var.m8336(q31Var.f11989, 0, motionEvent);
                }
            }
        } else if (actionMasked == 3 || actionMasked == 1) {
            q31Var.f11987 = -1;
            q31Var.m8338(null, 0);
        } else {
            int i2 = q31Var.f11987;
            if (i2 != -1 && (findPointerIndex = motionEvent.findPointerIndex(i2)) >= 0) {
                q31Var.m8339(actionMasked, findPointerIndex, motionEvent);
            }
        }
        VelocityTracker velocityTracker2 = q31Var.f12006;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        return q31Var.f11999 != null;
    }

    @Override // i.k32
    public final void onRequestDisallowInterceptTouchEvent(boolean z) {
        if (z) {
            this.f7551.m8338(null, 0);
        }
    }

    @Override // i.k32
    public final void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        q31 q31Var = this.f7551;
        zh1 zh1Var = q31Var.f11983;
        q31Var.f12001.onTouchEvent(motionEvent);
        VelocityTracker velocityTracker = q31Var.f12006;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        if (q31Var.f11987 != -1) {
            int actionMasked = motionEvent.getActionMasked();
            int findPointerIndex = motionEvent.findPointerIndex(q31Var.f11987);
            if (findPointerIndex >= 0) {
                q31Var.m8339(actionMasked, findPointerIndex, motionEvent);
            }
            androidx.recyclerview.widget.y yVar = q31Var.f11999;
            if (yVar != null) {
                if (actionMasked != 1) {
                    if (actionMasked == 2) {
                        if (findPointerIndex >= 0) {
                            q31Var.m8336(q31Var.f11989, findPointerIndex, motionEvent);
                            q31Var.m8337(yVar);
                            q31Var.f11982.removeCallbacks(zh1Var);
                            zh1Var.run();
                            q31Var.f11982.invalidate();
                            return;
                        }
                        return;
                    }
                    if (actionMasked != 3) {
                        if (actionMasked == 6) {
                            int actionIndex = motionEvent.getActionIndex();
                            if (motionEvent.getPointerId(actionIndex) == q31Var.f11987) {
                                q31Var.f11987 = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                                q31Var.m8336(q31Var.f11989, actionIndex, motionEvent);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    VelocityTracker velocityTracker2 = q31Var.f12006;
                    if (velocityTracker2 != null) {
                        velocityTracker2.clear();
                    }
                }
                q31Var.m8338(null, 0);
                q31Var.f11987 = -1;
            }
        }
    }
}
