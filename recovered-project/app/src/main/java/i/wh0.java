package i;

import acr.browser.lightning.view.Barcode;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class wh0 extends y0 {
    private static final String DEFAULT_CLASS_NAME = "android.view.View";
    public static final int HOST_ID = -1;
    public static final int INVALID_ID = Integer.MIN_VALUE;
    private final View mHost;
    private final AccessibilityManager mManager;
    private vh0 mNodeProvider;
    private static final Rect INVALID_BOUNDS = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    private static final um0 NODE_ADAPTER = new hq(21);
    private static final vm0 SPARSE_VALUES_ADAPTER = new hq(22);
    private final Rect mTempScreenRect = new Rect();
    private final Rect mTempParentRect = new Rect();
    private final Rect mTempVisibleRect = new Rect();
    private final int[] mTempGlobalRect = new int[2];
    int mAccessibilityFocusedVirtualViewId = Integer.MIN_VALUE;
    int mKeyboardFocusedVirtualViewId = Integer.MIN_VALUE;
    private int mHoveredVirtualViewId = Integer.MIN_VALUE;

    public wh0(View view) {
        if (view == null) {
            jk.m6316("View may not be null");
            throw null;
        }
        this.mHost = view;
        this.mManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    public final boolean clearKeyboardFocusForVirtualView(int i2) {
        if (this.mKeyboardFocusedVirtualViewId != i2) {
            return false;
        }
        this.mKeyboardFocusedVirtualViewId = Integer.MIN_VALUE;
        onVirtualViewKeyboardFocusChanged(i2, false);
        sendEventForVirtualView(i2, 8);
        return true;
    }

    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i2;
        if (this.mManager.isEnabled() && this.mManager.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action == 7 || action == 9) {
                int virtualViewAt = getVirtualViewAt(motionEvent.getX(), motionEvent.getY());
                int i3 = this.mHoveredVirtualViewId;
                if (i3 != virtualViewAt) {
                    this.mHoveredVirtualViewId = virtualViewAt;
                    sendEventForVirtualView(virtualViewAt, 128);
                    sendEventForVirtualView(i3, Barcode.QR_CODE);
                }
                if (virtualViewAt != Integer.MIN_VALUE) {
                    return true;
                }
            } else if (action == 10 && (i2 = this.mHoveredVirtualViewId) != Integer.MIN_VALUE) {
                if (i2 == Integer.MIN_VALUE) {
                    return true;
                }
                this.mHoveredVirtualViewId = Integer.MIN_VALUE;
                sendEventForVirtualView(Integer.MIN_VALUE, 128);
                sendEventForVirtualView(i2, Barcode.QR_CODE);
                return true;
            }
        }
        return false;
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i2 = 0;
        if (keyEvent.getAction() == 1) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 61) {
            if (keyEvent.hasNoModifiers()) {
                return m9804(2, null);
            }
            if (keyEvent.hasModifiers(1)) {
                return m9804(1, null);
            }
            return false;
        }
        int i3 = 66;
        if (keyCode != 66) {
            switch (keyCode) {
                case 19:
                case 20:
                case 21:
                case 22:
                    if (!keyEvent.hasNoModifiers()) {
                        return false;
                    }
                    if (keyCode == 19) {
                        i3 = 33;
                    } else if (keyCode == 21) {
                        i3 = 17;
                    } else if (keyCode != 22) {
                        i3 = 130;
                    }
                    int repeatCount = keyEvent.getRepeatCount() + 1;
                    boolean z = false;
                    while (i2 < repeatCount && m9804(i3, null)) {
                        i2++;
                        z = true;
                    }
                    return z;
                case 23:
                    break;
                default:
                    return false;
            }
        }
        if (!keyEvent.hasNoModifiers() || keyEvent.getRepeatCount() != 0) {
            return false;
        }
        int i4 = this.mKeyboardFocusedVirtualViewId;
        if (i4 != Integer.MIN_VALUE) {
            onPerformActionForVirtualView(i4, 16, null);
        }
        return true;
    }

    public final int getAccessibilityFocusedVirtualViewId() {
        return this.mAccessibilityFocusedVirtualViewId;
    }

    @Override // i.y0
    public i1 getAccessibilityNodeProvider(View view) {
        vh0 vh0Var = this.mNodeProvider;
        if (vh0Var != null) {
            return vh0Var;
        }
        vh0 vh0Var2 = new vh0(this);
        this.mNodeProvider = vh0Var2;
        return vh0Var2;
    }

    public int getFocusedVirtualView() {
        return getAccessibilityFocusedVirtualViewId();
    }

    public final int getKeyboardFocusedVirtualViewId() {
        return this.mKeyboardFocusedVirtualViewId;
    }

    public abstract int getVirtualViewAt(float f, float f2);

    public abstract void getVisibleVirtualViews(List list);

    public final void invalidateRoot() {
        invalidateVirtualView(-1, 1);
    }

    public final void invalidateVirtualView(int i2) {
        invalidateVirtualView(i2, 0);
    }

    public final void invalidateVirtualView(int i2, int i3) {
        ViewParent parent;
        if (i2 == Integer.MIN_VALUE || !this.mManager.isEnabled() || (parent = this.mHost.getParent()) == null) {
            return;
        }
        AccessibilityEvent m9803 = m9803(i2, 2048);
        m9803.setContentChangeTypes(i3);
        parent.requestSendAccessibilityEvent(this.mHost, m9803);
    }

    public f1 obtainAccessibilityNodeInfo(int i2) {
        if (i2 != -1) {
            return m9802(i2);
        }
        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(this.mHost);
        f1 f1Var = new f1(obtain);
        View view = this.mHost;
        u53 u53Var = i63.f7043;
        view.onInitializeAccessibilityNodeInfo(obtain);
        ArrayList arrayList = new ArrayList();
        getVisibleVirtualViews(arrayList);
        if (obtain.getChildCount() > 0 && arrayList.size() > 0) {
            jw0.m6363("Views cannot have both real and virtual children");
            return null;
        }
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            f1Var.f5306.addChild(this.mHost, ((Integer) arrayList.get(i3)).intValue());
        }
        return f1Var;
    }

    public final void onFocusChanged(boolean z, int i2, Rect rect) {
        int i3 = this.mKeyboardFocusedVirtualViewId;
        if (i3 != Integer.MIN_VALUE) {
            clearKeyboardFocusForVirtualView(i3);
        }
        if (z) {
            m9804(i2, rect);
        }
    }

    @Override // i.y0
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        onPopulateEventForHost(accessibilityEvent);
    }

    @Override // i.y0
    public void onInitializeAccessibilityNodeInfo(View view, f1 f1Var) {
        super.onInitializeAccessibilityNodeInfo(view, f1Var);
        onPopulateNodeForHost(f1Var);
    }

    public abstract boolean onPerformActionForVirtualView(int i2, int i3, Bundle bundle);

    public void onPopulateEventForHost(AccessibilityEvent accessibilityEvent) {
    }

    public void onPopulateEventForVirtualView(int i2, AccessibilityEvent accessibilityEvent) {
    }

    public void onPopulateNodeForHost(f1 f1Var) {
    }

    public abstract void onPopulateNodeForVirtualView(int i2, f1 f1Var);

    public void onVirtualViewKeyboardFocusChanged(int i2, boolean z) {
    }

    public boolean performAction(int i2, int i3, Bundle bundle) {
        int i4;
        if (i2 == -1) {
            return this.mHost.performAccessibilityAction(i3, bundle);
        }
        if (i3 == 1) {
            return requestKeyboardFocusForVirtualView(i2);
        }
        if (i3 == 2) {
            return clearKeyboardFocusForVirtualView(i2);
        }
        if (i3 != 64) {
            if (i3 != 128) {
                return onPerformActionForVirtualView(i2, i3, bundle);
            }
            if (this.mAccessibilityFocusedVirtualViewId == i2) {
                this.mAccessibilityFocusedVirtualViewId = Integer.MIN_VALUE;
                this.mHost.invalidate();
                sendEventForVirtualView(i2, 65536);
                return true;
            }
        } else if (this.mManager.isEnabled() && this.mManager.isTouchExplorationEnabled() && (i4 = this.mAccessibilityFocusedVirtualViewId) != i2) {
            if (i4 != Integer.MIN_VALUE) {
                this.mAccessibilityFocusedVirtualViewId = Integer.MIN_VALUE;
                this.mHost.invalidate();
                sendEventForVirtualView(i4, 65536);
            }
            this.mAccessibilityFocusedVirtualViewId = i2;
            this.mHost.invalidate();
            sendEventForVirtualView(i2, 32768);
            return true;
        }
        return false;
    }

    public final boolean requestKeyboardFocusForVirtualView(int i2) {
        int i3;
        if ((!this.mHost.isFocused() && !this.mHost.requestFocus()) || (i3 = this.mKeyboardFocusedVirtualViewId) == i2) {
            return false;
        }
        if (i3 != Integer.MIN_VALUE) {
            clearKeyboardFocusForVirtualView(i3);
        }
        if (i2 == Integer.MIN_VALUE) {
            return false;
        }
        this.mKeyboardFocusedVirtualViewId = i2;
        onVirtualViewKeyboardFocusChanged(i2, true);
        sendEventForVirtualView(i2, 8);
        return true;
    }

    public final boolean sendEventForVirtualView(int i2, int i3) {
        ViewParent parent;
        if (i2 == Integer.MIN_VALUE || !this.mManager.isEnabled() || (parent = this.mHost.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.mHost, m9803(i2, i3));
    }

    public final void setBoundsInScreenFromBoundsInParent(f1 f1Var, Rect rect) {
        f1Var.m5239(rect);
        Rect rect2 = new Rect();
        rect2.set(rect);
        this.mHost.getLocationOnScreen(this.mTempGlobalRect);
        rect2.offset(this.mTempGlobalRect[0] - this.mHost.getScrollX(), this.mTempGlobalRect[1] - this.mHost.getScrollY());
        f1Var.f5306.setBoundsInScreen(rect2);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final f1 m9802(int i2) {
        String str;
        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain();
        f1 f1Var = new f1(obtain);
        obtain.setEnabled(true);
        obtain.setFocusable(true);
        f1Var.m5232(DEFAULT_CLASS_NAME);
        Rect rect = INVALID_BOUNDS;
        f1Var.m5239(rect);
        obtain.setBoundsInScreen(rect);
        obtain.setParent(this.mHost);
        onPopulateNodeForVirtualView(i2, f1Var);
        if (f1Var.m5240() == null && obtain.getContentDescription() == null) {
            str = "Callbacks must add text or a content description in populateNodeForVirtualViewId()";
        } else {
            obtain.getBoundsInParent(this.mTempParentRect);
            f1Var.m5237(this.mTempScreenRect);
            if (this.mTempParentRect.equals(rect) && this.mTempScreenRect.equals(rect)) {
                str = "Callbacks must set parent bounds or screen bounds in populateNodeForVirtualViewId()";
            } else {
                int actions = obtain.getActions();
                if ((actions & 64) != 0) {
                    str = "Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()";
                } else {
                    if ((actions & 128) == 0) {
                        obtain.setPackageName(this.mHost.getContext().getPackageName());
                        View view = this.mHost;
                        f1Var.f5305 = i2;
                        obtain.setSource(view, i2);
                        if (this.mAccessibilityFocusedVirtualViewId == i2) {
                            obtain.setAccessibilityFocused(true);
                            f1Var.m5243(128);
                        } else {
                            obtain.setAccessibilityFocused(false);
                            f1Var.m5243(64);
                        }
                        boolean z = this.mKeyboardFocusedVirtualViewId == i2;
                        if (z) {
                            f1Var.m5243(2);
                        } else if (obtain.isFocusable()) {
                            f1Var.m5243(1);
                        }
                        obtain.setFocused(z);
                        this.mHost.getLocationOnScreen(this.mTempGlobalRect);
                        if (this.mTempScreenRect.equals(rect)) {
                            setBoundsInScreenFromBoundsInParent(f1Var, this.mTempParentRect);
                            f1Var.m5237(this.mTempScreenRect);
                        }
                        if (!this.mHost.getLocalVisibleRect(this.mTempVisibleRect)) {
                            return f1Var;
                        }
                        this.mTempVisibleRect.offset(this.mTempGlobalRect[0] - this.mHost.getScrollX(), this.mTempGlobalRect[1] - this.mHost.getScrollY());
                        if (!this.mTempScreenRect.intersect(this.mTempVisibleRect)) {
                            return f1Var;
                        }
                        obtain.setBoundsInScreen(this.mTempScreenRect);
                        Rect rect2 = this.mTempScreenRect;
                        if (rect2 == null || rect2.isEmpty() || this.mHost.getWindowVisibility() != 0) {
                            return f1Var;
                        }
                        Object parent = this.mHost.getParent();
                        while (parent instanceof View) {
                            View view2 = (View) parent;
                            if (view2.getAlpha() <= 0.0f || view2.getVisibility() != 0) {
                                return f1Var;
                            }
                            parent = view2.getParent();
                        }
                        if (parent == null) {
                            return f1Var;
                        }
                        f1Var.f5306.setVisibleToUser(true);
                        return f1Var;
                    }
                    str = "Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()";
                }
            }
        }
        jw0.m6363(str);
        return null;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final AccessibilityEvent m9803(int i2, int i3) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i3);
        if (i2 == -1) {
            this.mHost.onInitializeAccessibilityEvent(obtain);
            return obtain;
        }
        f1 obtainAccessibilityNodeInfo = obtainAccessibilityNodeInfo(i2);
        obtain.getText().add(obtainAccessibilityNodeInfo.m5240());
        AccessibilityNodeInfo accessibilityNodeInfo = obtainAccessibilityNodeInfo.f5306;
        obtain.setContentDescription(accessibilityNodeInfo.getContentDescription());
        obtain.setScrollable(accessibilityNodeInfo.isScrollable());
        obtain.setPassword(accessibilityNodeInfo.isPassword());
        obtain.setEnabled(accessibilityNodeInfo.isEnabled());
        obtain.setChecked(accessibilityNodeInfo.isChecked());
        onPopulateEventForVirtualView(i2, obtain);
        if (obtain.getText().isEmpty() && obtain.getContentDescription() == null) {
            jw0.m6363("Callbacks must add text or a content description in populateEventForVirtualViewId()");
            return null;
        }
        obtain.setClassName(accessibilityNodeInfo.getClassName());
        obtain.setSource(this.mHost, i2);
        obtain.setPackageName(this.mHost.getContext().getPackageName());
        return obtain;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x01a2  */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m9804(int i2, Rect rect) {
        Object obj;
        f1 f1Var;
        String str;
        f1 f1Var2;
        ArrayList arrayList = new ArrayList();
        getVisibleVirtualViews(arrayList);
        mg2 mg2Var = new mg2();
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            mg2Var.m7268(((Integer) arrayList.get(i4)).intValue(), m9802(((Integer) arrayList.get(i4)).intValue()));
        }
        int i5 = this.mKeyboardFocusedVirtualViewId;
        int i6 = Integer.MIN_VALUE;
        f1 f1Var3 = i5 == Integer.MIN_VALUE ? null : (f1) mg2Var.m7271(i5);
        int i7 = -1;
        if (i2 == 1 || i2 == 2) {
            boolean z = this.mHost.getLayoutDirection() == 1;
            vm0 vm0Var = SPARSE_VALUES_ADAPTER;
            um0 um0Var = NODE_ADAPTER;
            ((hq) vm0Var).getClass();
            int i8 = mg2Var.f9628;
            ArrayList arrayList2 = new ArrayList(i8);
            for (int i9 = 0; i9 < i8; i9++) {
                arrayList2.add((f1) mg2Var.m7267(i9));
            }
            Collections.sort(arrayList2, new wm0(z, um0Var));
            if (i2 == 1) {
                int size = arrayList2.size();
                if (f1Var3 != null) {
                    size = arrayList2.indexOf(f1Var3);
                }
                int i10 = size - 1;
                if (i10 >= 0) {
                    obj = arrayList2.get(i10);
                    f1Var = (f1) obj;
                }
                obj = null;
                f1Var = (f1) obj;
            } else {
                if (i2 != 2) {
                    str = "direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.";
                    jk.m6316(str);
                    return false;
                }
                int size2 = arrayList2.size();
                int lastIndexOf = (f1Var3 == null ? -1 : arrayList2.lastIndexOf(f1Var3)) + 1;
                if (lastIndexOf < size2) {
                    obj = arrayList2.get(lastIndexOf);
                    f1Var = (f1) obj;
                }
                obj = null;
                f1Var = (f1) obj;
            }
            f1Var2 = f1Var;
            if (f1Var2 != null) {
                int i11 = mg2Var.f9628;
                while (true) {
                    if (i3 >= i11) {
                        break;
                    }
                    if (mg2Var.f9627[i3] == f1Var2) {
                        i7 = i3;
                        break;
                    }
                    i3++;
                }
                i6 = mg2Var.f9626[i7];
            }
            return requestKeyboardFocusForVirtualView(i6);
        }
        if (i2 == 17 || i2 == 33 || i2 == 66 || i2 == 130) {
            Rect rect2 = new Rect();
            int i12 = this.mKeyboardFocusedVirtualViewId;
            if (i12 != Integer.MIN_VALUE) {
                obtainAccessibilityNodeInfo(i12).m5237(rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                View view = this.mHost;
                int width = view.getWidth();
                int height = view.getHeight();
                if (i2 == 17) {
                    rect2.set(width, 0, width, height);
                } else if (i2 == 33) {
                    rect2.set(0, height, width, height);
                } else if (i2 != 66) {
                    if (i2 == 130) {
                        rect2.set(0, -1, width, -1);
                    }
                    str = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.";
                } else {
                    rect2.set(-1, 0, -1, height);
                }
            }
            vm0 vm0Var2 = SPARSE_VALUES_ADAPTER;
            um0 um0Var2 = NODE_ADAPTER;
            Rect rect3 = new Rect(rect2);
            if (i2 == 17) {
                rect3.offset(rect2.width() + 1, 0);
            } else if (i2 == 33) {
                rect3.offset(0, rect2.height() + 1);
            } else if (i2 != 66) {
                if (i2 == 130) {
                    rect3.offset(0, -(rect2.height() + 1));
                }
                str = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.";
            } else {
                rect3.offset(-(rect2.width() + 1), 0);
            }
            ((hq) vm0Var2).getClass();
            int i13 = mg2Var.f9628;
            Rect rect4 = new Rect();
            f1Var = null;
            for (int i14 = 0; i14 < i13; i14++) {
                f1 f1Var4 = (f1) mg2Var.m7267(i14);
                if (f1Var4 != f1Var3) {
                    ((hq) um0Var2).getClass();
                    f1Var4.m5237(rect4);
                    if (bd3.m3756(i2, rect2, rect4)) {
                        if (bd3.m3756(i2, rect2, rect3) && !bd3.m3745(i2, rect2, rect4, rect3)) {
                            if (!bd3.m3745(i2, rect2, rect3, rect4)) {
                                int m3754 = bd3.m3754(i2, rect2, rect4);
                                int m3752 = bd3.m3752(i2, rect2, rect4);
                                int i15 = (m3752 * m3752) + (m3754 * 13 * m3754);
                                int m37542 = bd3.m3754(i2, rect2, rect3);
                                int m37522 = bd3.m3752(i2, rect2, rect3);
                                if (i15 >= (m37522 * m37522) + (m37542 * 13 * m37542)) {
                                }
                            }
                        }
                        rect3.set(rect4);
                        f1Var = f1Var4;
                    }
                }
            }
            f1Var2 = f1Var;
            if (f1Var2 != null) {
            }
            return requestKeyboardFocusForVirtualView(i6);
        }
        str = "direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.";
        jk.m6316(str);
        return false;
    }
}
