package i;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.PathInterpolator;
import com.turbr00t.idm.R;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Objects;
import java.util.WeakHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class i63 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static Field f7046;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static WeakHashMap f7047;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static boolean f7048;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final int[] f7045 = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final u53 f7043 = new Object();

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final w53 f7044 = new w53();

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static void m6024(View view, cb3 cb3Var) {
        if (Build.VERSION.SDK_INT >= 30) {
            ib3.m6100(view, cb3Var);
            return;
        }
        PathInterpolator pathInterpolator = fb3.f5487;
        View.OnApplyWindowInsetsListener eb3Var = new eb3(view, cb3Var);
        view.setTag(R.id.tag_window_insets_animation_callback, eb3Var);
        if (view.getTag(R.id.tag_compat_insets_dispatch) == null && view.getTag(R.id.tag_on_apply_window_listener) == null) {
            view.setOnApplyWindowInsetsListener(eb3Var);
        }
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static void m6025(View view, a1 a1Var, String str, y1 y1Var) {
        if (y1Var == null && str == null) {
            m6028(a1Var.m3315(), view);
        } else {
            a1 a1Var2 = new a1(null, a1Var.f2483, str, y1Var, a1Var.f2485);
            View.AccessibilityDelegate m6033 = m6033(view);
            y0 y0Var = m6033 == null ? null : m6033 instanceof x0 ? ((x0) m6033).f15965 : new y0(m6033);
            if (y0Var == null) {
                y0Var = new y0();
            }
            m6030(view, y0Var);
            m6028(a1Var2.m3315(), view);
            m6032(view).add(a1Var2);
        }
        m6034(0, view);
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static void m6026(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i2) {
        e63.m5081(view, context, iArr, attributeSet, typedArray, i2, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
    
        if ((r2 instanceof i.ms1) != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
    
        r1 = (i.ms1) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0039, code lost:
    
        if ((r2 instanceof i.ms1) != false) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static uw m6027(View view, uw uwVar) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Objects.toString(uwVar);
            view.getClass();
            view.getId();
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return g63.m5489(view, uwVar);
        }
        mm2 mm2Var = (mm2) view.getTag(R.id.tag_on_receive_content_listener);
        ms1 ms1Var = f7043;
        if (mm2Var != null) {
            uwVar = mm2.m7303(view, uwVar);
            if (uwVar == null) {
                return null;
            }
        }
        return ms1Var.onReceiveContent(uwVar);
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static void m6028(int i2, View view) {
        ArrayList m6032 = m6032(view);
        for (int i3 = 0; i3 < m6032.size(); i3++) {
            if (((a1) m6032.get(i3)).m3315() == i2) {
                m6032.remove(i3);
                return;
            }
        }
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static void m6029(View view, CharSequence charSequence) {
        new v53(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28, 1).m3967(view, charSequence);
        w53 w53Var = f7044;
        if (charSequence == null) {
            w53Var.f15574.remove(view);
            view.removeOnAttachStateChangeListener(w53Var);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(w53Var);
        } else {
            w53Var.f15574.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(w53Var);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(w53Var);
            }
        }
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static void m6030(View view, y0 y0Var) {
        if (y0Var == null && (m6033(view) instanceof x0)) {
            y0Var = new y0();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(y0Var == null ? null : y0Var.getBridge());
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static CharSequence m6031(View view) {
        return d63.m4763(view);
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static ArrayList m6032(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static View.AccessibilityDelegate m6033(View view) {
        return e63.m5082(view);
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static void m6034(int i2, View view) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z = m6031(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z) {
                AccessibilityEvent obtain = AccessibilityEvent.obtain();
                obtain.setEventType(z ? 32 : 2048);
                obtain.setContentChangeTypes(i2);
                if (z) {
                    obtain.getText().add(m6031(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(obtain);
                return;
            }
            if (i2 != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i2);
                        return;
                    } catch (AbstractMethodError unused) {
                        view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent");
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent obtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(obtain2);
            obtain2.setEventType(32);
            obtain2.setContentChangeTypes(i2);
            obtain2.setSource(view);
            view.onPopulateAccessibilityEvent(obtain2);
            obtain2.getText().add(m6031(view));
            accessibilityManager.sendAccessibilityEvent(obtain2);
        }
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static ac3 m6035(View view, ac3 ac3Var) {
        WindowInsets m3445 = ac3Var.m3445();
        if (m3445 == null) {
            return ac3Var;
        }
        WindowInsets m9884 = x53.m9884(view, m3445);
        return !m9884.equals(m3445) ? ac3.m3442(view, m9884) : ac3Var;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static String[] m6036(View view) {
        return Build.VERSION.SDK_INT >= 31 ? g63.m5490(view) : (String[]) view.getTag(R.id.tag_on_receive_content_mime_types);
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static fc3 m6037(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return f63.m5323(view);
        }
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                break;
            }
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return new fc3(window, view);
                }
            } else {
                context = ((ContextWrapper) context).getBaseContext();
            }
        }
        return null;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static ac3 m6038(View view, ac3 ac3Var) {
        WindowInsets m3445 = ac3Var.m3445();
        if (m3445 == null) {
            return ac3Var;
        }
        WindowInsets m5322 = Build.VERSION.SDK_INT >= 30 ? f63.m5322(view, m3445) : x53.m9885(view, m3445);
        return !m5322.equals(m3445) ? ac3.m3442(view, m5322) : ac3Var;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static x73 m6039(View view) {
        WeakHashMap weakHashMap = f7047;
        if (weakHashMap == null) {
            weakHashMap = new WeakHashMap();
            f7047 = weakHashMap;
        }
        x73 x73Var = (x73) weakHashMap.get(view);
        if (x73Var != null) {
            return x73Var;
        }
        x73 x73Var2 = new x73(view);
        f7047.put(view, x73Var2);
        return x73Var2;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static boolean m6040(View view, KeyEvent keyEvent) {
        return false;
    }
}
