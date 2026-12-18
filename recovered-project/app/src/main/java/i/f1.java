package i;

import acr.browser.lightning.view.Barcode;
import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityNodeInfo;
import com.dropbox.core.util.IOUtil;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class f1 {

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static int f5304;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f5305 = -1;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final AccessibilityNodeInfo f5306;

    public f1(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f5306 = accessibilityNodeInfo;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static String m5226(int i2) {
        if (i2 == 1) {
            return "ACTION_FOCUS";
        }
        if (i2 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i2) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case Barcode.QR_CODE /* 256 */:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case Barcode.UPC_E /* 1024 */:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case IOUtil.DEFAULT_COPY_BUFFER_SIZE /* 16384 */:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case R.id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            case R.id.KEYCODE_3D_MODE:
                return "ACTION_SCROLL_IN_DIRECTION";
            default:
                switch (i2) {
                    case R.id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case R.id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case R.id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case R.id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case R.id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case R.id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case R.id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case R.id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i2) {
                            case R.id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case R.id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case R.id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case R.id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case R.id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case R.id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case R.id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i2) {
                                    case R.id.accessibilityActionImeEnter:
                                        return "ACTION_IME_ENTER";
                                    case R.id.ALT:
                                        return "ACTION_DRAG_START";
                                    case R.id.CTRL:
                                        return "ACTION_DRAG_DROP";
                                    case R.id.FUNCTION:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof f1)) {
            f1 f1Var = (f1) obj;
            AccessibilityNodeInfo accessibilityNodeInfo = f1Var.f5306;
            AccessibilityNodeInfo accessibilityNodeInfo2 = this.f5306;
            if (accessibilityNodeInfo2 != null ? accessibilityNodeInfo2.equals(accessibilityNodeInfo) : accessibilityNodeInfo == null) {
                if (this.f5305 == f1Var.f5305) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f5306;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        AccessibilityNodeInfo accessibilityNodeInfo = this.f5306;
        accessibilityNodeInfo.getBoundsInParent(rect);
        sb.append("; boundsInParent: " + rect);
        m5237(rect);
        sb.append("; boundsInScreen: " + rect);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34) {
            d1.m4162(accessibilityNodeInfo, rect);
        } else {
            Rect rect2 = (Rect) accessibilityNodeInfo.getExtras().getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
            if (rect2 != null) {
                rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
            }
        }
        sb.append("; boundsInWindow: " + rect);
        sb.append("; packageName: ");
        sb.append(accessibilityNodeInfo.getPackageName());
        sb.append("; className: ");
        sb.append(accessibilityNodeInfo.getClassName());
        sb.append("; text: ");
        sb.append(m5240());
        sb.append("; error: ");
        sb.append(accessibilityNodeInfo.getError());
        sb.append("; maxTextLength: ");
        sb.append(accessibilityNodeInfo.getMaxTextLength());
        sb.append("; stateDescription: ");
        sb.append(i2 >= 30 ? b1.m3589(accessibilityNodeInfo) : accessibilityNodeInfo.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY"));
        sb.append("; contentDescription: ");
        sb.append(accessibilityNodeInfo.getContentDescription());
        sb.append("; tooltipText: ");
        sb.append(accessibilityNodeInfo.getTooltipText());
        sb.append("; viewIdResName: ");
        sb.append(accessibilityNodeInfo.getViewIdResourceName());
        sb.append("; uniqueId: ");
        sb.append(i2 >= 33 ? c1.m3885(accessibilityNodeInfo) : accessibilityNodeInfo.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY"));
        sb.append("; checkable: ");
        sb.append(accessibilityNodeInfo.isCheckable());
        sb.append("; checked: ");
        sb.append(accessibilityNodeInfo.isChecked());
        sb.append("; fieldRequired: ");
        sb.append(accessibilityNodeInfo.getExtras().getBoolean("androidx.view.accessibility.AccessibilityNodeInfoCompat.IS_REQUIRED_KEY"));
        sb.append("; focusable: ");
        sb.append(accessibilityNodeInfo.isFocusable());
        sb.append("; focused: ");
        sb.append(accessibilityNodeInfo.isFocused());
        sb.append("; selected: ");
        sb.append(accessibilityNodeInfo.isSelected());
        sb.append("; clickable: ");
        sb.append(accessibilityNodeInfo.isClickable());
        sb.append("; longClickable: ");
        sb.append(accessibilityNodeInfo.isLongClickable());
        sb.append("; contextClickable: ");
        sb.append(accessibilityNodeInfo.isContextClickable());
        sb.append("; enabled: ");
        sb.append(accessibilityNodeInfo.isEnabled());
        sb.append("; password: ");
        sb.append(accessibilityNodeInfo.isPassword());
        sb.append("; scrollable: " + accessibilityNodeInfo.isScrollable());
        sb.append("; containerTitle: ");
        sb.append(i2 >= 34 ? d1.m4160(accessibilityNodeInfo) : accessibilityNodeInfo.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY"));
        sb.append("; granularScrollingSupported: ");
        sb.append(m5236(67108864));
        sb.append("; importantForAccessibility: ");
        sb.append(accessibilityNodeInfo.isImportantForAccessibility());
        sb.append("; visible: ");
        sb.append(accessibilityNodeInfo.isVisibleToUser());
        sb.append("; isTextSelectable: ");
        sb.append(i2 >= 33 ? c1.m3889(accessibilityNodeInfo) : m5236(8388608));
        sb.append("; accessibilityDataSensitive: ");
        sb.append(i2 >= 34 ? d1.m4166(accessibilityNodeInfo) : m5236(64));
        sb.append("; [");
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = accessibilityNodeInfo.getActionList();
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(new a1(actionList.get(i3), 0, null, null, null));
        }
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            a1 a1Var = (a1) arrayList.get(i4);
            int m3315 = a1Var.m3315();
            Object obj = a1Var.f2484;
            String m5226 = m5226(m3315);
            if (m5226.equals("ACTION_UNKNOWN")) {
                AccessibilityNodeInfo.AccessibilityAction accessibilityAction = (AccessibilityNodeInfo.AccessibilityAction) obj;
                if (accessibilityAction.getLabel() != null) {
                    m5226 = accessibilityAction.getLabel().toString();
                }
            }
            sb.append(m5226);
            if (i4 != arrayList.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final void m5227(boolean z) {
        this.f5306.setScreenReaderFocusable(z);
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void m5228(boolean z) {
        this.f5306.setScrollable(z);
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final void m5229(boolean z) {
        this.f5306.setShowingHintText(z);
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void m5230(CharSequence charSequence) {
        this.f5306.setContentDescription(charSequence);
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final void m5231(boolean z) {
        this.f5306.setHeading(z);
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m5232(CharSequence charSequence) {
        this.f5306.setClassName(charSequence);
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m5233(e1 e1Var) {
        this.f5306.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) e1Var.f4775);
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final void m5234(CharSequence charSequence) {
        this.f5306.setPaneTitle(charSequence);
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final void m5235(CharSequence charSequence) {
        this.f5306.setHintText(charSequence);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final boolean m5236(int i2) {
        Bundle extras = this.f5306.getExtras();
        return extras != null && (extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i2) == i2;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m5237(Rect rect) {
        this.f5306.getBoundsInScreen(rect);
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m5238(int i2, boolean z) {
        Bundle extras = this.f5306.getExtras();
        if (extras != null) {
            int i3 = extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i2);
            if (!z) {
                i2 = 0;
            }
            extras.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i2 | i3);
        }
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void m5239(Rect rect) {
        this.f5306.setBoundsInParent(rect);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final CharSequence m5240() {
        boolean isEmpty = m5244("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
        AccessibilityNodeInfo accessibilityNodeInfo = this.f5306;
        if (isEmpty) {
            return accessibilityNodeInfo.getText();
        }
        ArrayList m5244 = m5244("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        ArrayList m52442 = m5244("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        ArrayList m52443 = m5244("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        ArrayList m52444 = m5244("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(accessibilityNodeInfo.getText(), 0, accessibilityNodeInfo.getText().length()));
        for (int i2 = 0; i2 < m5244.size(); i2++) {
            spannableString.setSpan(new w0(((Integer) m52444.get(i2)).intValue(), this, accessibilityNodeInfo.getExtras().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), ((Integer) m5244.get(i2)).intValue(), ((Integer) m52442.get(i2)).intValue(), ((Integer) m52443.get(i2)).intValue());
        }
        return spannableString;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final boolean m5241() {
        return this.f5306.isShowingHintText();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m5242(a1 a1Var) {
        this.f5306.addAction((AccessibilityNodeInfo.AccessibilityAction) a1Var.f2484);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m5243(int i2) {
        this.f5306.addAction(i2);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final ArrayList m5244(String str) {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f5306;
        ArrayList<Integer> integerArrayList = accessibilityNodeInfo.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        accessibilityNodeInfo.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final void m5245(CharSequence charSequence) {
        this.f5306.setText(charSequence);
    }
}
