package i;

import acr.browser.lightning.activity.MyAppCompatActivity;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.rengwuxian.materialedittext.MarginRelativeLayout;
import com.rengwuxian.materialedittext.NonCustomColorImageView;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class r implements c01 {
    private static final int SHEET_DRAG_HANDLE_HEIGHT_DP = 4;
    private static final int SHEET_DRAG_HANDLE_TOP_MARGIN_DP = 5;
    private static final int SHEET_DRAG_HANDLE_WIDTH_DP = 50;
    private static final int SHEET_HEADER_DARK_SHADOW = 872415231;
    private static final int SHEET_HEADER_LIGHT_SHADOW = 855638016;
    private static final int SHEET_HEADER_MAX_ADJACENT_RGB_DISTANCE_SQUARED = 2304;
    private static final double SHEET_HEADER_MIN_ADJACENT_SURFACE_CONTRAST = 1.2d;
    private static final int SHEET_HEADER_SHADOW_ALPHA_THRESHOLD = 25;
    private static final int SHEET_HEADER_SHADOW_HEIGHT_DP = 1;
    private static final int SHEET_TWO_LINE_TITLE_MARGIN_DP = 3;
    private BottomSheetDialog activeDialog;
    private p activeSheetConfig;
    private q activeSheetContext;
    private View activeSheetView;
    private boolean dismissRequested;
    private boolean dispatchingDismiss;
    private DialogInterface.OnDismissListener onDismissListener;
    private final AtomicBoolean disableBackPress = new AtomicBoolean(false);
    private boolean cancelable = true;

    /* JADX WARN: Type inference failed for: r0v0, types: [i.n, java.lang.Object] */
    public static n builder() {
        return new Object();
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static int m8745(Context context, int i2, int i3) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i2, typedValue, true)) {
            return i3;
        }
        int i4 = typedValue.resourceId;
        return i4 != 0 ? ContextCompat.getColor(context, i4) : typedValue.data;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static void m8747(q qVar, View view) {
        if (qVar.f11922.f11425 && (view instanceof MarginRelativeLayout)) {
            Activity activity = qVar.f11924;
            TypedValue typedValue = new TypedValue();
            ((MarginRelativeLayout) view).setMarginTop(activity.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true) ? TypedValue.complexToDimensionPixelSize(typedValue.data, activity.getResources().getDisplayMetrics()) : d43.m4435(56.0f));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static q m8749(Activity activity, LayoutInflater layoutInflater, p pVar) {
        Context context = layoutInflater.getContext();
        Context context2 = layoutInflater.getContext();
        boolean m4716 = d43.m4716(activity);
        boolean z = activity instanceof ww0;
        if (z) {
            m4716 = ((ww0) activity).isBottomSheetDarkTheme(m4716);
        }
        boolean z2 = m4716;
        ox0 m4567 = d43.m4567(context2);
        int m8745 = m8745(context2, com.turbr00t.idm.R.attr.colorPrimary, ContextCompat.getColor(context2, z2 ? com.turbr00t.idm.R.color.snackview_bg_color : com.turbr00t.idm.R.color.primary));
        int i2 = d43.m4712(m8745, false) ? -1 : -16777216;
        int i3 = com.turbr00t.idm.R.color.black;
        int m87452 = m8745(context2, R.attr.textColorPrimary, ContextCompat.getColor(context2, z2 ? com.turbr00t.idm.R.color.white : com.turbr00t.idm.R.color.black));
        if (z2) {
            i3 = com.turbr00t.idm.R.color.white;
        }
        int m87453 = m8745(context2, R.attr.textColorHint, ContextCompat.getColor(context2, i3));
        int m87454 = m8745(context2, com.turbr00t.idm.R.attr.colorAccent, ContextCompat.getColor(context2, com.turbr00t.idm.R.color.accent));
        int color = ContextCompat.getColor(context2, z2 ? com.turbr00t.idm.R.color.background_dark : com.turbr00t.idm.R.color.background);
        int color2 = ContextCompat.getColor(context2, z2 ? com.turbr00t.idm.R.color.divider_dark : com.turbr00t.idm.R.color.divider);
        int intValue = m4567.m7872(Integer.valueOf(m8745)).intValue();
        int intValue2 = m4567.m7873(Integer.valueOf(i2)).intValue();
        Integer m7838 = m4567.m7838(Integer.valueOf(color));
        int intValue3 = m7838.intValue();
        Integer m7864 = m4567.m7864(m7838);
        int intValue4 = m7864.intValue();
        int intValue5 = m4567.m7860(m7864).intValue();
        Integer m7879 = m4567.m7879(Integer.valueOf(m87452));
        int intValue6 = m7879.intValue();
        int intValue7 = m4567.m7877(Integer.valueOf(m87453)).intValue();
        Integer m7856 = m4567.m7856(m7879);
        int intValue8 = m7856.intValue();
        int intValue9 = m4567.m7854(m7879).intValue();
        int intValue10 = m4567.m7861(m7856).intValue();
        int intValue11 = m4567.m7844(Integer.valueOf(m87454)).intValue();
        int intValue12 = m4567.m7862(Integer.valueOf(color2)).intValue();
        if (z) {
            ww0 ww0Var = (ww0) activity;
            intValue = ww0Var.getBottomSheetToolbarColor(intValue);
            intValue2 = ww0Var.getBottomSheetToolbarTextColor(intValue2);
            intValue3 = ww0Var.getBottomSheetBackgroundColor(intValue3);
            ww0Var.getBottomSheetDialogBackgroundColor(intValue4);
            ww0Var.getBottomSheetPopupBackgroundColor(intValue5);
            intValue6 = ww0Var.getBottomSheetTextColor(intValue6);
            ww0Var.getBottomSheetDisabledTextColor(intValue7);
            intValue8 = ww0Var.getBottomSheetIconColor(intValue8);
            ww0Var.getBottomSheetPopupTextColor(intValue9);
            ww0Var.getBottomSheetPopupIconColor(intValue10);
            ww0Var.getBottomSheetAccentColor(intValue11);
            intValue12 = ww0Var.getBottomSheetDividerColor(intValue12);
        }
        return new q(activity, context, layoutInflater, pVar, new m(z2, intValue, intValue2, intValue3, intValue6, intValue8, intValue12));
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static boolean m8750(int i2, int i3) {
        if (os.m7748(i2 | (-16777216), (-16777216) | i3) < SHEET_HEADER_MIN_ADJACENT_SURFACE_CONTRAST) {
            int red = Color.red(i2) - Color.red(i3);
            int green = Color.green(i2) - Color.green(i3);
            int blue = Color.blue(i2) - Color.blue(i3);
            if ((blue * blue) + (green * green) + (red * red) <= SHEET_HEADER_MAX_ADJACENT_RGB_DISTANCE_SQUARED) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static void m8751(BottomSheetDialog bottomSheetDialog, p pVar, boolean z) {
        FrameLayout frameLayout = (FrameLayout) bottomSheetDialog.findViewById(com.turbr00t.idm.R.id.design_bottom_sheet);
        if (frameLayout != null) {
            pVar.getClass();
            int i2 = 0;
            frameLayout.setBackgroundColor(0);
            BottomSheetBehavior from = BottomSheetBehavior.from(frameLayout);
            from.setGestureInsetBottomIgnored(true);
            if (pVar.f11427) {
                frameLayout.post(new j(frameLayout, from, z, i2));
            } else if (z) {
                from.setState(3);
            }
            from.setDraggable(pVar.f11428);
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static /* synthetic */ void m8752(r rVar, l lVar, DialogInterface dialogInterface) {
        if (!lVar.isShowing()) {
            rVar.dismissRequested = true;
        }
        rVar.onCancel(dialogInterface);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m8753(r rVar, l lVar, p pVar) {
        m8751(lVar, pVar, pVar.f11426);
        q qVar = rVar.activeSheetContext;
        if (qVar != null) {
            rVar.onSheetShown(qVar, lVar);
        }
    }

    public final void applySelectableBackground(View view, boolean z) {
        view.setBackgroundResource(resolveThemeResource(z ? R.attr.selectableItemBackgroundBorderless : R.attr.selectableItemBackground));
    }

    public final void applySheetBackground(View... viewArr) {
        if (viewArr != null) {
            int i2 = getSheetColors().f9275;
            for (View view : viewArr) {
                if (view != null) {
                    view.setBackgroundColor(i2);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v6, types: [androidx.appcompat.widget.AppCompatImageView, android.view.View, com.rengwuxian.materialedittext.EImageView] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object, i.p] */
    public final void applyStandardSheetChrome(View view, View view2, TextView textView, View[] viewArr, View view3, View view4, View... viewArr2) {
        String str;
        NonCustomColorImageView nonCustomColorImageView;
        m sheetColors = getSheetColors();
        p pVar = this.activeSheetConfig;
        p pVar2 = pVar;
        if (pVar == null) {
            ?? obj = new Object();
            obj.f11427 = true;
            obj.f11423 = 25;
            configureSheet(obj);
            this.activeSheetConfig = obj;
            pVar2 = obj;
        }
        int i2 = sheetColors.f9277;
        int i3 = sheetColors.f9279;
        int i4 = pVar2.f11423;
        int i5 = sheetColors.f9276;
        int i6 = sheetColors.f9275;
        if (m8750(i2, i6)) {
            int i7 = sheetColors.f9277;
            if (Color.alpha(i5) <= 25 || m8750(i5, i7) || m8750(i5, i6)) {
                i5 = d43.m4712(i6, false) ? SHEET_HEADER_DARK_SHADOW : SHEET_HEADER_LIGHT_SHADOW;
            }
        } else {
            i5 = 0;
        }
        HashMap hashMap = d43.O;
        view.setBackground(new o(i2, TypedValue.applyDimension(1, i4, Resources.getSystem().getDisplayMetrics()), i5, d43.m4435(1.0f)));
        boolean z = pVar2.f11428;
        if (view instanceof LinearLayout) {
            LinearLayout linearLayout = (LinearLayout) view;
            if (linearLayout.getOrientation() == 1) {
                View findViewById = linearLayout.findViewById(com.turbr00t.idm.R.id.top_bar);
                if (findViewById == null) {
                    Context context = view.getContext();
                    ?? appCompatImageView = new AppCompatImageView(context);
                    appCompatImageView.m3234(context, null, 0);
                    appCompatImageView.setId(com.turbr00t.idm.R.id.top_bar);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(d43.m4435(50.0f), d43.m4435(4.0f));
                    layoutParams.gravity = 1;
                    layoutParams.topMargin = d43.m4435(5.0f);
                    linearLayout.addView((View) appCompatImageView, 0, layoutParams);
                    nonCustomColorImageView = appCompatImageView;
                } else {
                    if (!(findViewById instanceof NonCustomColorImageView)) {
                        str = "Bottom-sheet drag handle must use NonCustomColorImageView";
                        jk.m6318(str);
                        return;
                    }
                    nonCustomColorImageView = (NonCustomColorImageView) findViewById;
                }
                nonCustomColorImageView.setImageResource(com.turbr00t.idm.R.drawable.ic_top_bar_dark);
                nonCustomColorImageView.setColorFilter(i3, PorterDuff.Mode.SRC_IN);
                nonCustomColorImageView.setVisibility(z ? 0 : 8);
                if (!pVar2.f11428 && textView != null && (view2 instanceof LinearLayout)) {
                    LinearLayout linearLayout2 = (LinearLayout) view2;
                    if (linearLayout2.getOrientation() == 0 && (textView.getParent() instanceof LinearLayout)) {
                        LinearLayout linearLayout3 = (LinearLayout) textView.getParent();
                        if (linearLayout3.getOrientation() == 1 && linearLayout3.getParent() == linearLayout2 && linearLayout2.indexOfChild(linearLayout3) == 0) {
                            int i8 = 0;
                            while (true) {
                                if (i8 >= linearLayout3.getChildCount()) {
                                    break;
                                }
                                View childAt = linearLayout3.getChildAt(i8);
                                if (childAt == textView || !(childAt instanceof TextView) || childAt.getVisibility() == 8) {
                                    i8++;
                                } else {
                                    ViewGroup.LayoutParams layoutParams2 = linearLayout3.getLayoutParams();
                                    if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                                        int m4435 = d43.m4435(3.0f);
                                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                                        marginLayoutParams.setMarginStart(m4435);
                                        marginLayoutParams.topMargin = m4435;
                                        marginLayoutParams.bottomMargin = m4435;
                                        linearLayout3.setLayoutParams(marginLayoutParams);
                                    } else {
                                        str = "Two-line bottom-sheet title block must support margins";
                                    }
                                }
                            }
                        }
                    }
                }
                if (view2 != null) {
                    view2.setBackgroundColor(0);
                }
                if (textView != null) {
                    textView.setTextColor(i3);
                }
                if (viewArr != null) {
                    for (View view5 : viewArr) {
                        if (view5 instanceof ImageView) {
                            ((ImageView) view5).setColorFilter(i3, PorterDuff.Mode.SRC_IN);
                        } else if (view5 instanceof TextView) {
                            ((TextView) view5).setTextColor(i3);
                        }
                    }
                }
                applySheetBackground(view3, view4);
                applySheetBackground(viewArr2);
                return;
            }
        }
        jk.m6316("Standard bottom-sheet header must be a vertical LinearLayout");
    }

    @Override // i.c01
    public void close() {
        dismiss();
    }

    public void configureSheet(p pVar) {
    }

    public final Drawable createTopRoundedDrawable(int i2, int i3) {
        float f = i3;
        HashMap hashMap = d43.O;
        return new o(i2, TypedValue.applyDimension(1, f, Resources.getSystem().getDisplayMetrics()), 0, d43.m4435(1.0f));
    }

    public void dismiss() {
        BottomSheetDialog bottomSheetDialog = this.activeDialog;
        if (bottomSheetDialog != null) {
            this.dismissRequested = true;
            bottomSheetDialog.dismiss();
        }
    }

    public void dismissAllowingStateLoss() {
        dismiss();
    }

    public void dismissNow() {
        dismiss();
    }

    @Override // i.c01
    public final Activity getActivity2() {
        q qVar = this.activeSheetContext;
        if (qVar != null) {
            return qVar.f11924;
        }
        return null;
    }

    @Override // i.c01
    public View getAnchorView() {
        return getSheetView();
    }

    @Override // i.c01
    public final View getDecorView() {
        Dialog dialog = getDialog();
        if (dialog == null || dialog.getWindow() == null) {
            return null;
        }
        return dialog.getWindow().getDecorView();
    }

    public Dialog getDialog() {
        return this.activeDialog;
    }

    @Override // i.c01
    public View getElevatedAnchorView() {
        return null;
    }

    @Override // i.c01
    public final Fragment getFragment() {
        return null;
    }

    public final Activity getSheetActivity() {
        Activity activity2 = getActivity2();
        if (activity2 != null) {
            return activity2;
        }
        jk.m6318("Bottom sheet activity is not available");
        return null;
    }

    public final Activity getSheetActivityOrNull() {
        return getActivity2();
    }

    public final m getSheetColors() {
        return m8755().f11921;
    }

    public final q getSheetContext() {
        return m8755();
    }

    public final q getSheetContextOrNull() {
        return this.activeSheetContext;
    }

    public final LayoutInflater getSheetLayoutInflater() {
        return m8755().f11925;
    }

    public final View getSheetView() {
        return this.activeSheetView;
    }

    public final String getString(int i2) {
        return m8755().f11923.getString(i2);
    }

    public final String getString(int i2, Object... objArr) {
        return m8755().f11923.getString(i2, objArr);
    }

    public final CharSequence getText(int i2) {
        return m8755().f11923.getText(i2);
    }

    public int getTheme() {
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001b, code lost:
    
        r1 = true;
     */
    @Override // i.c01
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean isActivityDestroyed() {
        boolean z;
        Activity sheetActivityOrNull;
        try {
            sheetActivityOrNull = getSheetActivityOrNull();
        } catch (Throwable th) {
            th.printStackTrace();
            z = true;
        }
        if (sheetActivityOrNull != null) {
            z = sheetActivityOrNull instanceof MyAppCompatActivity ? ((MyAppCompatActivity) sheetActivityOrNull).isActivityDestroyed() : sheetActivityOrNull.isDestroyed();
            return z;
        }
        z = true;
        return z;
    }

    public boolean isCancelable() {
        return this.cancelable;
    }

    @Override // i.c01, i.o01
    public boolean isDarkTheme() {
        q sheetContextOrNull = getSheetContextOrNull();
        return sheetContextOrNull != null ? sheetContextOrNull.f11921.f9278 : d43.m4716(d43.f4112);
    }

    public final boolean isDisableBackPress() {
        return this.disableBackPress.get();
    }

    public final boolean isSheetDarkTheme() {
        return getSheetColors().f9278;
    }

    public void onCancel(DialogInterface dialogInterface) {
    }

    public abstract View onCreateSheetView(q qVar, LayoutInflater layoutInflater, ViewGroup viewGroup);

    public void onDismiss(DialogInterface dialogInterface) {
        DialogInterface.OnDismissListener onDismissListener = this.onDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    public boolean onSheetBackPressed(q qVar) {
        return false;
    }

    public void onSheetSetupFailed(q qVar, View view, Throwable th) {
        if (view != null) {
            onSheetViewDestroyed(qVar, view);
        }
    }

    public void onSheetShown(q qVar, BottomSheetDialog bottomSheetDialog) {
    }

    public abstract void onSheetViewCreated(q qVar, View view);

    public void onSheetViewDestroyed(q qVar, View view) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, i.p] */
    public final void refreshSheetPeekHeight(boolean z) {
        Dialog dialog = getDialog();
        if (dialog instanceof BottomSheetDialog) {
            BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialog;
            p pVar = this.activeSheetConfig;
            p pVar2 = pVar;
            if (pVar == null) {
                ?? obj = new Object();
                obj.f11427 = true;
                obj.f11423 = 25;
                configureSheet(obj);
                this.activeSheetConfig = obj;
                pVar2 = obj;
            }
            m8751(bottomSheetDialog, pVar2, z);
        }
    }

    public final int resolveThemeResource(int i2) {
        TypedValue typedValue = new TypedValue();
        m8755().f11923.getTheme().resolveAttribute(i2, typedValue, true);
        return typedValue.resourceId;
    }

    public void setCancelable(boolean z) {
        this.cancelable = z;
        BottomSheetDialog bottomSheetDialog = this.activeDialog;
        if (bottomSheetDialog != null) {
            bottomSheetDialog.setCancelable(z);
        }
    }

    @Override // i.c01
    public final void setDisableBackPress(boolean z) {
        this.disableBackPress.set(z);
    }

    public r setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.onDismissListener = onDismissListener;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, i.p] */
    public final void show(Activity activity) {
        Window window;
        if (this.activeDialog == null) {
            boolean z = false;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            this.dismissRequested = false;
            try {
                ?? obj = new Object();
                obj.f11427 = true;
                obj.f11423 = 25;
                configureSheet(obj);
                LayoutInflater from = LayoutInflater.from(activity);
                q m8749 = m8749(activity, from, obj);
                final l lVar = new l(this, activity, getTheme());
                lVar.setOnShowListener(new k(this, lVar, obj, objArr2 == true ? 1 : 0));
                lVar.setOwnerActivity(activity);
                lVar.setCancelable(this.cancelable);
                lVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: i.h
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        r.m8752(r.this, lVar, dialogInterface);
                    }
                });
                if (obj.f11424 != 0 && (window = lVar.getWindow()) != null) {
                    window.setSoftInputMode(obj.f11424);
                }
                this.activeSheetConfig = obj;
                this.activeSheetContext = m8749;
                this.activeDialog = lVar;
                View onCreateSheetView = onCreateSheetView(m8749, from, null);
                this.activeSheetView = onCreateSheetView;
                m8747(m8749, onCreateSheetView);
                if (!this.dismissRequested) {
                    lVar.setContentView(onCreateSheetView);
                    lVar.setOnDismissListener(new i(this, objArr == true ? 1 : 0));
                    onSheetViewCreated(m8749, onCreateSheetView);
                    if (!this.dismissRequested) {
                        lVar.show();
                        return;
                    }
                }
                m8756(lVar);
            } catch (Error | RuntimeException e) {
                try {
                    q qVar = this.activeSheetContext;
                    View view = this.activeSheetView;
                    if (qVar != null) {
                        onSheetSetupFailed(qVar, view, e);
                    }
                } finally {
                    try {
                        throw e;
                    } finally {
                    }
                }
                throw e;
            }
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final q m8755() {
        q qVar = this.activeSheetContext;
        if (qVar != null) {
            return qVar;
        }
        jk.m6318("Bottom sheet context is not available");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void m8756(DialogInterface dialogInterface) {
        if (this.dispatchingDismiss) {
            return;
        }
        this.dispatchingDismiss = true;
        try {
            try {
                q qVar = this.activeSheetContext;
                View view = this.activeSheetView;
                if (qVar != null && view != null) {
                    onSheetViewDestroyed(qVar, view);
                }
            } finally {
                onDismiss(dialogInterface);
            }
        } finally {
            this.dispatchingDismiss = false;
            this.activeSheetView = null;
            this.activeSheetContext = null;
            this.activeSheetConfig = null;
            this.activeDialog = null;
            this.dismissRequested = false;
        }
    }
}
