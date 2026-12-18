package i;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.turbr00t.idm.R;
import java.lang.ref.WeakReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class m5 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public Message f9356;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public Drawable f9357;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public Button f9358;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f9359;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public int f9361;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public int f9362;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public CharSequence f9363;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Button f9364;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public CharSequence f9365;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public CharSequence f9366;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int f9367;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public int f9368;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public int f9369;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public AlertController$RecycleListView f9370;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public View f9371;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final o5 f9372;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Context f9373;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Window f9374;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final int f9375;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public final int f9376;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public final int f9377;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public TextView f9378;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public View f9379;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public ImageView f9380;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public TextView f9381;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public ListAdapter f9382;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public Button f9384;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public CharSequence f9385;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public Drawable f9386;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public NestedScrollView f9387;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public Drawable f9388;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public Message f9389;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public Drawable f9390;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public CharSequence f9391;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public Message f9392;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public final boolean f9394;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public final k5 f9395;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public final int f9396;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public final int f9397;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f9360 = false;
    public int O = 0;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public int f9383 = -1;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public final c2 f9393 = new c2(this, 1);

    public m5(Context context, o5 o5Var, Window window) {
        this.f9373 = context;
        this.f9372 = o5Var;
        this.f9374 = window;
        k5 k5Var = new k5();
        k5Var.f8211 = new WeakReference(o5Var);
        this.f9395 = k5Var;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, t02.f13746, R.attr.alertDialogStyle, 0);
        this.f9376 = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.getResourceId(2, 0);
        this.f9377 = obtainStyledAttributes.getResourceId(4, 0);
        this.f9375 = obtainStyledAttributes.getResourceId(5, 0);
        this.f9397 = obtainStyledAttributes.getResourceId(7, 0);
        this.f9396 = obtainStyledAttributes.getResourceId(3, 0);
        this.f9394 = obtainStyledAttributes.getBoolean(6, true);
        this.f9367 = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        obtainStyledAttributes.recycle();
        o5Var.supportRequestWindowFeature(1);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static ViewGroup m7157(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static boolean m7158(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            while (childCount > 0) {
                childCount--;
                if (m7158(viewGroup.getChildAt(childCount))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m7159(int i2, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Drawable drawable) {
        Message obtainMessage = onClickListener != null ? this.f9395.obtainMessage(i2, onClickListener) : null;
        if (i2 == -3) {
            this.f9385 = charSequence;
            this.f9389 = obtainMessage;
            this.f9390 = drawable;
        } else if (i2 == -2) {
            this.f9391 = charSequence;
            this.f9392 = obtainMessage;
            this.f9386 = drawable;
        } else {
            if (i2 != -1) {
                jk.m6316("Button does not exist");
                return;
            }
            this.f9363 = charSequence;
            this.f9356 = obtainMessage;
            this.f9357 = drawable;
        }
    }
}
