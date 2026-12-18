package i;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.DecorToolbar;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ab3 extends b2 implements ActionBarOverlayLayout.ActionBarVisibilityCallback {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean f2637;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f2638;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f2641;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public yy f2642;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public boolean f2643;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public DecorToolbar f2646;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public ActionBarContextView f2647;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public ActionBarContainer f2648;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public za3 f2649;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public za3 f2650;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final View f2651;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public boolean f2652;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public Context f2653;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public Context f2654;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public ActionBarOverlayLayout f2655;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public boolean f2658;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public z73 f2660;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public boolean f2661;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static final AccelerateInterpolator f2636 = new AccelerateInterpolator();

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public static final DecelerateInterpolator f2635 = new DecelerateInterpolator();

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ArrayList f2640 = new ArrayList();

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f2645 = 0;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f2644 = true;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean f2639 = true;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final ya3 f2656 = new ya3(this, 0);

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final ya3 f2657 = new ya3(this, 1);

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final y93 f2659 = new y93(this, 7);

    public ab3(Activity activity, boolean z) {
        View decorView = activity.getWindow().getDecorView();
        m3430(decorView);
        if (z) {
            return;
        }
        this.f2651 = decorView.findViewById(R.id.content);
    }

    public ab3(Dialog dialog) {
        m3430(dialog.getWindow().getDecorView());
    }

    public final void O(int i2, int i3) {
        int displayOptions = this.f2646.getDisplayOptions();
        if ((i3 & 4) != 0) {
            this.f2652 = true;
        }
        this.f2646.setDisplayOptions((i2 & i3) | ((~i3) & displayOptions));
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    public final void enableContentAnimations(boolean z) {
        this.f2644 = z;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    public final void hideForSystem() {
        if (this.f2637) {
            return;
        }
        this.f2637 = true;
        m3426(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    public final void onContentScrollStarted() {
        z73 z73Var = this.f2660;
        if (z73Var != null) {
            z73Var.m10334();
            this.f2660 = null;
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    public final void onContentScrollStopped() {
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    public final void onWindowVisibilityChanged(int i2) {
        this.f2645 = i2;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    public final void showForSystem() {
        if (this.f2637) {
            this.f2637 = false;
            m3426(true);
        }
    }

    @Override // i.b2
    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final void mo3412() {
        O(0, 2);
    }

    @Override // i.b2
    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void mo3413() {
        O(0, 8);
    }

    @Override // i.b2
    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final void mo3414(int i2) {
        this.f2646.setNavigationContentDescription(i2);
    }

    @Override // i.b2
    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void mo3415(int i2) {
        this.f2646.setCustomView(LayoutInflater.from(mo3420()).inflate(i2, this.f2646.getViewGroup(), false));
    }

    @Override // i.b2
    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final void mo3416(boolean z) {
        if (this.f2652) {
            return;
        }
        mo3418(z);
    }

    @Override // i.b2
    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final void mo3417() {
        O(16, 16);
    }

    @Override // i.b2
    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final void mo3418(boolean z) {
        O(z ? 4 : 0, 4);
    }

    @Override // i.b2
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final int mo3419() {
        return this.f2646.getDisplayOptions();
    }

    @Override // i.b2
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final Context mo3420() {
        if (this.f2653 == null) {
            TypedValue typedValue = new TypedValue();
            this.f2654.getTheme().resolveAttribute(com.turbr00t.idm.R.attr.actionBarWidgetTheme, typedValue, true);
            int i2 = typedValue.resourceId;
            if (i2 != 0) {
                this.f2653 = new ContextThemeWrapper(this.f2654, i2);
            } else {
                this.f2653 = this.f2654;
            }
        }
        return this.f2653;
    }

    @Override // i.b2
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final View mo3421() {
        return this.f2646.getCustomView();
    }

    @Override // i.b2
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final boolean mo3422(int i2, KeyEvent keyEvent) {
        tk1 tk1Var;
        za3 za3Var = this.f2649;
        if (za3Var == null || (tk1Var = za3Var.f17225) == null) {
            return false;
        }
        tk1Var.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return tk1Var.performShortcut(i2, keyEvent, 0);
    }

    @Override // i.b2
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void mo3423() {
        m3431(yr0.m10203(this.f2654).f16945.getResources().getBoolean(com.turbr00t.idm.R.bool.abc_action_bar_embed_tabs));
    }

    @Override // i.b2
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean mo3424() {
        DecorToolbar decorToolbar = this.f2646;
        if (decorToolbar == null || !decorToolbar.hasExpandedActionView()) {
            return false;
        }
        this.f2646.collapseActionView();
        return true;
    }

    @Override // i.b2
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void mo3425(boolean z) {
        if (z != this.f2643) {
            this.f2643 = z;
            ArrayList arrayList = this.f2640;
            if (arrayList.size() > 0) {
                arrayList.get(0).getClass();
                mw.m7332();
            }
        }
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final void m3426(boolean z) {
        boolean z2 = this.f2638 || !this.f2637;
        boolean z3 = this.f2639;
        y93 y93Var = this.f2659;
        View view = this.f2651;
        if (!z2) {
            if (z3) {
                this.f2639 = false;
                z73 z73Var = this.f2660;
                if (z73Var != null) {
                    z73Var.m10334();
                }
                int i2 = this.f2645;
                ya3 ya3Var = this.f2656;
                if (i2 != 0 || (!this.f2661 && !z)) {
                    ya3Var.onAnimationEnd(null);
                    return;
                }
                this.f2648.setAlpha(1.0f);
                this.f2648.setTransitioning(true);
                z73 z73Var2 = new z73();
                float f = -this.f2648.getHeight();
                if (z) {
                    this.f2648.getLocationInWindow(new int[]{0, 0});
                    f -= r12[1];
                }
                x73 m6039 = i63.m6039(this.f2648);
                m6039.m9899(f);
                View view2 = (View) m6039.f16123.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(y93Var != null ? new n20(y93Var, view2) : null);
                }
                boolean z4 = z73Var2.f17175;
                ArrayList arrayList = z73Var2.f17179;
                if (!z4) {
                    arrayList.add(m6039);
                }
                if (this.f2644 && view != null) {
                    x73 m60392 = i63.m6039(view);
                    m60392.m9899(f);
                    if (!z73Var2.f17175) {
                        arrayList.add(m60392);
                    }
                }
                if (!z73Var2.f17175) {
                    z73Var2.f17180 = f2636;
                    z73Var2.f17178 = 250L;
                    z73Var2.f17177 = ya3Var;
                }
                this.f2660 = z73Var2;
                z73Var2.m10333();
                return;
            }
            return;
        }
        if (z3) {
            return;
        }
        this.f2639 = true;
        z73 z73Var3 = this.f2660;
        if (z73Var3 != null) {
            z73Var3.m10334();
        }
        this.f2648.setVisibility(0);
        int i3 = this.f2645;
        ya3 ya3Var2 = this.f2657;
        if (i3 == 0 && (this.f2661 || z)) {
            this.f2648.setTranslationY(0.0f);
            float f2 = -this.f2648.getHeight();
            if (z) {
                this.f2648.getLocationInWindow(new int[]{0, 0});
                f2 -= r12[1];
            }
            this.f2648.setTranslationY(f2);
            z73 z73Var4 = new z73();
            x73 m60393 = i63.m6039(this.f2648);
            m60393.m9899(0.0f);
            View view3 = (View) m60393.f16123.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(y93Var != null ? new n20(y93Var, view3) : null);
            }
            boolean z5 = z73Var4.f17175;
            ArrayList arrayList2 = z73Var4.f17179;
            if (!z5) {
                arrayList2.add(m60393);
            }
            if (this.f2644 && view != null) {
                view.setTranslationY(f2);
                x73 m60394 = i63.m6039(view);
                m60394.m9899(0.0f);
                if (!z73Var4.f17175) {
                    arrayList2.add(m60394);
                }
            }
            if (!z73Var4.f17175) {
                z73Var4.f17180 = f2635;
                z73Var4.f17178 = 250L;
                z73Var4.f17177 = ya3Var2;
            }
            this.f2660 = z73Var4;
            z73Var4.m10333();
        } else {
            this.f2648.setAlpha(1.0f);
            this.f2648.setTranslationY(0.0f);
            if (this.f2644 && view != null) {
                view.setTranslationY(0.0f);
            }
            ya3Var2.onAnimationEnd(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f2655;
        if (actionBarOverlayLayout != null) {
            u53 u53Var = i63.f7043;
            x53.m9886(actionBarOverlayLayout);
        }
    }

    @Override // i.b2
    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final void mo3427(String str) {
        this.f2646.setTitle(str);
    }

    @Override // i.b2
    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final void mo3428(CharSequence charSequence) {
        this.f2646.setWindowTitle(charSequence);
    }

    @Override // i.b2
    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final void mo3429(boolean z) {
        z73 z73Var;
        this.f2661 = z;
        if (z || (z73Var = this.f2660) == null) {
            return;
        }
        z73Var.m10334();
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final void m3430(View view) {
        DecorToolbar wrapper;
        String str;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.turbr00t.idm.R.id.decor_content_parent);
        this.f2655 = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback findViewById = view.findViewById(com.turbr00t.idm.R.id.action_bar);
        if (findViewById instanceof DecorToolbar) {
            wrapper = (DecorToolbar) findViewById;
        } else {
            if (!(findViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(findViewById != null ? findViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) findViewById).getWrapper();
        }
        this.f2646 = wrapper;
        this.f2647 = (ActionBarContextView) view.findViewById(com.turbr00t.idm.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.turbr00t.idm.R.id.action_bar_container);
        this.f2648 = actionBarContainer;
        DecorToolbar decorToolbar = this.f2646;
        if (decorToolbar != null && this.f2647 != null && actionBarContainer != null) {
            this.f2654 = decorToolbar.getContext();
            boolean z = (this.f2646.getDisplayOptions() & 4) != 0;
            if (z) {
                this.f2652 = true;
            }
            Context context = yr0.m10203(this.f2654).f16945;
            mo3435(context.getApplicationInfo().targetSdkVersion < 14 || z);
            m3431(context.getResources().getBoolean(com.turbr00t.idm.R.bool.abc_action_bar_embed_tabs));
            TypedArray obtainStyledAttributes = this.f2654.obtainStyledAttributes(null, t02.f13753, com.turbr00t.idm.R.attr.actionBarStyle, 0);
            if (obtainStyledAttributes.getBoolean(14, false)) {
                if (this.f2655.isInOverlayMode()) {
                    this.f2658 = true;
                    this.f2655.setHideOnContentScrollEnabled(true);
                } else {
                    str = "Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll";
                }
            }
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
            if (dimensionPixelSize != 0) {
                ActionBarContainer actionBarContainer2 = this.f2648;
                u53 u53Var = i63.f7043;
                z53.m10318(actionBarContainer2, dimensionPixelSize);
            }
            obtainStyledAttributes.recycle();
            return;
        }
        str = "ab3 can only be used with a compatible window decor layout";
        jk.m6318(str);
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final void m3431(boolean z) {
        this.f2641 = z;
        if (z) {
            this.f2648.setTabContainer(null);
            this.f2646.setEmbeddedTabView(null);
        } else {
            this.f2646.setEmbeddedTabView(null);
            this.f2648.setTabContainer(null);
        }
        boolean z2 = false;
        boolean z3 = this.f2646.getNavigationMode() == 2;
        this.f2646.setCollapsible(!this.f2641 && z3);
        ActionBarOverlayLayout actionBarOverlayLayout = this.f2655;
        if (!this.f2641 && z3) {
            z2 = true;
        }
        actionBarOverlayLayout.setHasNonEmbeddedTabs(z2);
    }

    @Override // i.b2
    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final j2 mo3432(yy yyVar) {
        za3 za3Var = this.f2649;
        if (za3Var != null) {
            za3Var.mo6122();
        }
        this.f2655.setHideOnContentScrollEnabled(false);
        this.f2647.killMode();
        za3 za3Var2 = new za3(this, this.f2647.getContext(), yyVar);
        tk1 tk1Var = za3Var2.f17225;
        tk1Var.stopDispatchingItemsChanged();
        try {
            if (!((i2) za3Var2.f17222.f17017).mo5973(za3Var2, tk1Var)) {
                return null;
            }
            this.f2649 = za3Var2;
            za3Var2.mo6119();
            this.f2647.initForMode(za3Var2);
            m3433(true);
            return za3Var2;
        } finally {
            tk1Var.startDispatchingItemsChanged();
        }
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final void m3433(boolean z) {
        x73 x73Var;
        x73 x73Var2;
        boolean z2 = this.f2638;
        if (z) {
            if (!z2) {
                this.f2638 = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f2655;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                m3426(false);
            }
        } else if (z2) {
            this.f2638 = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f2655;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            m3426(false);
        }
        boolean isLaidOut = this.f2648.isLaidOut();
        DecorToolbar decorToolbar = this.f2646;
        if (!isLaidOut) {
            if (z) {
                decorToolbar.setVisibility(4);
                this.f2647.setVisibility(0);
                return;
            } else {
                decorToolbar.setVisibility(0);
                this.f2647.setVisibility(8);
                return;
            }
        }
        if (z) {
            x73Var = decorToolbar.setupAnimatorToVisibility(4, 100L);
            x73Var2 = this.f2647.setupAnimatorToVisibility(0, 200L);
        } else {
            x73 x73Var3 = decorToolbar.setupAnimatorToVisibility(0, 200L);
            x73Var = this.f2647.setupAnimatorToVisibility(8, 100L);
            x73Var2 = x73Var3;
        }
        z73 z73Var = new z73();
        ArrayList arrayList = z73Var.f17179;
        arrayList.add(x73Var);
        View view = (View) x73Var.f16123.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) x73Var2.f16123.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(x73Var2);
        z73Var.m10333();
    }

    @Override // i.b2
    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final void mo3434(Drawable drawable) {
        this.f2646.setNavigationIcon(drawable);
    }

    @Override // i.b2
    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final void mo3435(boolean z) {
        this.f2646.setHomeButtonEnabled(z);
    }
}
