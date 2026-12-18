package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import i.n02;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class d extends ViewGroup.MarginLayoutParams {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final Rect f998;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public Object f999;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean f1000;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f1001;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public View f1002;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public View f1003;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f1004;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f1005;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final int f1006;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final int f1007;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f1008;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public int f1009;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public int f1010;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public int f1011;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public int f1012;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public boolean f1013;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public CoordinatorLayout.Behavior f1014;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f1015;

    public d() {
        super(-2, -2);
        this.f1013 = false;
        this.f1015 = 0;
        this.f1008 = 0;
        this.f1006 = -1;
        this.f1007 = -1;
        this.f1011 = 0;
        this.f1012 = 0;
        this.f998 = new Rect();
    }

    public d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1013 = false;
        this.f1015 = 0;
        this.f1008 = 0;
        this.f1006 = -1;
        this.f1007 = -1;
        this.f1011 = 0;
        this.f1012 = 0;
        this.f998 = new Rect();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n02.f9958);
        this.f1015 = obtainStyledAttributes.getInteger(0, 0);
        this.f1007 = obtainStyledAttributes.getResourceId(1, -1);
        this.f1008 = obtainStyledAttributes.getInteger(2, 0);
        this.f1006 = obtainStyledAttributes.getInteger(6, -1);
        this.f1011 = obtainStyledAttributes.getInt(5, 0);
        this.f1012 = obtainStyledAttributes.getInt(4, 0);
        boolean hasValue = obtainStyledAttributes.hasValue(3);
        this.f1013 = hasValue;
        if (hasValue) {
            this.f1014 = CoordinatorLayout.parseBehavior(context, attributeSet, obtainStyledAttributes.getString(3));
        }
        obtainStyledAttributes.recycle();
        CoordinatorLayout.Behavior behavior = this.f1014;
        if (behavior != null) {
            behavior.onAttachedToLayoutParams(this);
        }
    }

    public d(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f1013 = false;
        this.f1015 = 0;
        this.f1008 = 0;
        this.f1006 = -1;
        this.f1007 = -1;
        this.f1011 = 0;
        this.f1012 = 0;
        this.f998 = new Rect();
    }

    public d(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f1013 = false;
        this.f1015 = 0;
        this.f1008 = 0;
        this.f1006 = -1;
        this.f1007 = -1;
        this.f1011 = 0;
        this.f1012 = 0;
        this.f998 = new Rect();
    }

    public d(d dVar) {
        super((ViewGroup.MarginLayoutParams) dVar);
        this.f1013 = false;
        this.f1015 = 0;
        this.f1008 = 0;
        this.f1006 = -1;
        this.f1007 = -1;
        this.f1011 = 0;
        this.f1012 = 0;
        this.f998 = new Rect();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2236(CoordinatorLayout.Behavior behavior) {
        CoordinatorLayout.Behavior behavior2 = this.f1014;
        if (behavior2 != behavior) {
            if (behavior2 != null) {
                behavior2.onDetachedFromLayoutParams();
            }
            this.f1014 = behavior;
            this.f999 = null;
            this.f1013 = true;
            if (behavior != null) {
                behavior.onAttachedToLayoutParams(this);
            }
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean m2237(int i2) {
        if (i2 == 0) {
            return this.f1001;
        }
        if (i2 != 1) {
            return false;
        }
        return this.f1005;
    }
}
