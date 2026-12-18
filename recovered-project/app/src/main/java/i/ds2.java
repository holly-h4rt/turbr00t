package i;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import java.util.ArrayList;
import toan.android.floatingactionmenu.FloatingActionsMenu;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ds2 extends TouchDelegate {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final Rect f4596 = new Rect();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public TouchDelegate f4597;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ArrayList f4598;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public boolean f4599;

    public ds2(FloatingActionsMenu floatingActionsMenu) {
        super(f4596, floatingActionsMenu);
        this.f4598 = new ArrayList();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0013, code lost:
    
        if (r0 != 3) goto L21;
     */
    @Override // android.view.TouchDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f4599) {
            return false;
        }
        int action = motionEvent.getAction();
        TouchDelegate touchDelegate = null;
        if (action == 0) {
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.f4598;
                if (i2 >= arrayList.size()) {
                    break;
                }
                TouchDelegate touchDelegate2 = (TouchDelegate) arrayList.get(i2);
                if (touchDelegate2.onTouchEvent(motionEvent)) {
                    this.f4597 = touchDelegate2;
                    break;
                }
                i2++;
            }
        } else {
            if (action != 1) {
                if (action == 2) {
                    touchDelegate = this.f4597;
                }
            }
            TouchDelegate touchDelegate3 = this.f4597;
            this.f4597 = null;
            touchDelegate = touchDelegate3;
        }
        if (touchDelegate == null || !touchDelegate.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }
}
