package i;

import acr.browser.lightning.view.Barcode;
import android.R;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import com.dropbox.core.util.IOUtil;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class a1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final a1 f2469;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final a1 f2470;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final a1 f2471;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static final a1 f2472;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static final a1 f2473;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final a1 f2474;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final a1 f2475;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final a1 f2476 = new a1(1, (CharSequence) null);

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final a1 f2477 = new a1(2, (CharSequence) null);

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static final a1 f2478;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static final a1 f2479;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static final a1 f2480;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static final a1 f2481;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final y1 f2482;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int f2483;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Object f2484;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Class f2485;

    static {
        new a1(4, (CharSequence) null);
        new a1(8, (CharSequence) null);
        f2480 = new a1(16, (CharSequence) null);
        f2481 = new a1(32, (CharSequence) null);
        new a1(64, (CharSequence) null);
        new a1(128, (CharSequence) null);
        new a1(Barcode.QR_CODE, r1.class);
        new a1(512, r1.class);
        new a1(Barcode.UPC_E, s1.class);
        new a1(2048, s1.class);
        f2478 = new a1(4096, (CharSequence) null);
        f2479 = new a1(8192, (CharSequence) null);
        new a1(IOUtil.DEFAULT_COPY_BUFFER_SIZE, (CharSequence) null);
        new a1(32768, (CharSequence) null);
        new a1(65536, (CharSequence) null);
        new a1(131072, w1.class);
        f2472 = new a1(262144, (CharSequence) null);
        new a1(524288, (CharSequence) null);
        f2473 = new a1(1048576, (CharSequence) null);
        new a1(2097152, x1.class);
        new a1(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
        f2470 = new a1(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, u1.class);
        f2471 = new a1(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
        new a1(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
        f2475 = new a1(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
        new a1(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
        int i2 = Build.VERSION.SDK_INT;
        new a1(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP, R.id.accessibilityActionPageUp, null, null, null);
        new a1(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN, R.id.accessibilityActionPageDown, null, null, null);
        new a1(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT, R.id.accessibilityActionPageLeft, null, null, null);
        new a1(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT, R.id.accessibilityActionPageRight, null, null, null);
        new a1(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
        f2474 = new a1(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, v1.class);
        new a1(AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, R.id.accessibilityActionMoveWindow, null, null, t1.class);
        new a1(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP, R.id.accessibilityActionShowTooltip, null, null, null);
        new a1(AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP, R.id.accessibilityActionHideTooltip, null, null, null);
        new a1(i2 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
        new a1(i2 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
        new a1(i2 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.ALT, null, null, null);
        new a1(i2 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.CTRL, null, null, null);
        new a1(i2 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.FUNCTION, null, null, null);
        new a1(i2 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.KEYCODE_0, null, null, null);
        f2469 = new a1(i2 >= 34 ? d1.m4167() : null, R.id.KEYCODE_3D_MODE, null, null, null);
    }

    public a1(int i2, CharSequence charSequence) {
        this(null, i2, charSequence, null, null);
    }

    public a1(int i2, Class cls) {
        this(null, i2, null, null, cls);
    }

    public a1(Object obj, int i2, CharSequence charSequence, y1 y1Var, Class cls) {
        this.f2483 = i2;
        this.f2482 = y1Var;
        this.f2484 = obj == null ? new AccessibilityNodeInfo.AccessibilityAction(i2, charSequence) : obj;
        this.f2485 = cls;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a1)) {
            return false;
        }
        Object obj2 = ((a1) obj).f2484;
        Object obj3 = this.f2484;
        if (obj3 == null) {
            if (obj2 != null) {
                return false;
            }
        } else if (!obj3.equals(obj2)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Object obj = this.f2484;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccessibilityActionCompat: ");
        String m5226 = f1.m5226(this.f2483);
        if (m5226.equals("ACTION_UNKNOWN")) {
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction = (AccessibilityNodeInfo.AccessibilityAction) this.f2484;
            if (accessibilityAction.getLabel() != null) {
                m5226 = accessibilityAction.getLabel().toString();
            }
        }
        sb.append(m5226);
        return sb.toString();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int m3315() {
        return ((AccessibilityNodeInfo.AccessibilityAction) this.f2484).getId();
    }
}
