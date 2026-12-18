package i;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.widget.NestedScrollView;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class o5 extends p8 implements DialogInterface {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final m5 f10548;

    public o5(ContextThemeWrapper contextThemeWrapper, int i2) {
        super(contextThemeWrapper, m7626(contextThemeWrapper, i2));
        this.f10548 = new m5(getContext(), this, getWindow());
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static int m7626(Context context, int i2) {
        if (((i2 >>> 24) & 255) >= 1) {
            return i2;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // i.p8, i.ut, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i2;
        View view;
        int i3;
        ListAdapter listAdapter;
        View findViewById;
        Button button;
        super.onCreate(bundle);
        m5 m5Var = this.f10548;
        m5Var.f9372.setContentView(m5Var.f9376);
        Context context = m5Var.f9373;
        Window window = m5Var.f9374;
        View findViewById2 = window.findViewById(R.id.parentPanel);
        View findViewById3 = findViewById2.findViewById(R.id.topPanel);
        View findViewById4 = findViewById2.findViewById(R.id.contentPanel);
        View findViewById5 = findViewById2.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) findViewById2.findViewById(R.id.customPanel);
        View view2 = m5Var.f9371;
        if (view2 == null) {
            view2 = m5Var.f9368 != 0 ? LayoutInflater.from(context).inflate(m5Var.f9368, viewGroup, false) : null;
        }
        boolean z = view2 != null;
        if (!z || !m5.m7158(view2)) {
            window.setFlags(131072, 131072);
        }
        if (z) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(R.id.custom);
            frameLayout.addView(view2, new ViewGroup.LayoutParams(-1, -1));
            if (m5Var.f9360) {
                frameLayout.setPadding(m5Var.f9369, m5Var.f9361, m5Var.f9362, m5Var.f9359);
            }
            if (m5Var.f9370 != null) {
                ((LinearLayout.LayoutParams) ((LinearLayoutCompat.LayoutParams) viewGroup.getLayoutParams())).weight = 0.0f;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View findViewById6 = viewGroup.findViewById(R.id.topPanel);
        View findViewById7 = viewGroup.findViewById(R.id.contentPanel);
        View findViewById8 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup m7157 = m5.m7157(findViewById6, findViewById3);
        ViewGroup m71572 = m5.m7157(findViewById7, findViewById4);
        ViewGroup m71573 = m5.m7157(findViewById8, findViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(R.id.scrollView);
        m5Var.f9387 = nestedScrollView;
        nestedScrollView.setFocusable(false);
        m5Var.f9387.setNestedScrollingEnabled(false);
        TextView textView = (TextView) m71572.findViewById(android.R.id.message);
        m5Var.f9378 = textView;
        if (textView != null) {
            CharSequence charSequence = m5Var.f9366;
            if (charSequence != null) {
                textView.setText(charSequence);
            } else {
                textView.setVisibility(8);
                m5Var.f9387.removeView(m5Var.f9378);
                if (m5Var.f9370 != null) {
                    ViewGroup viewGroup2 = (ViewGroup) m5Var.f9387.getParent();
                    int indexOfChild = viewGroup2.indexOfChild(m5Var.f9387);
                    viewGroup2.removeViewAt(indexOfChild);
                    viewGroup2.addView(m5Var.f9370, indexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    m71572.setVisibility(8);
                }
            }
        }
        int i4 = m5Var.f9367;
        Button button2 = (Button) m71573.findViewById(android.R.id.button1);
        m5Var.f9364 = button2;
        c2 c2Var = m5Var.f9393;
        button2.setOnClickListener(c2Var);
        if (TextUtils.isEmpty(m5Var.f9363) && m5Var.f9357 == null) {
            m5Var.f9364.setVisibility(8);
            i2 = 0;
        } else {
            m5Var.f9364.setText(m5Var.f9363);
            Drawable drawable = m5Var.f9357;
            if (drawable != null) {
                drawable.setBounds(0, 0, i4, i4);
                m5Var.f9364.setCompoundDrawables(m5Var.f9357, null, null, null);
            }
            m5Var.f9364.setVisibility(0);
            i2 = 1;
        }
        Button button3 = (Button) m71573.findViewById(android.R.id.button2);
        m5Var.f9358 = button3;
        button3.setOnClickListener(c2Var);
        if (TextUtils.isEmpty(m5Var.f9391) && m5Var.f9386 == null) {
            m5Var.f9358.setVisibility(8);
        } else {
            m5Var.f9358.setText(m5Var.f9391);
            Drawable drawable2 = m5Var.f9386;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, i4, i4);
                m5Var.f9358.setCompoundDrawables(m5Var.f9386, null, null, null);
            }
            m5Var.f9358.setVisibility(0);
            i2 |= 2;
        }
        Button button4 = (Button) m71573.findViewById(android.R.id.button3);
        m5Var.f9384 = button4;
        button4.setOnClickListener(c2Var);
        if (TextUtils.isEmpty(m5Var.f9385) && m5Var.f9390 == null) {
            m5Var.f9384.setVisibility(8);
            view = null;
        } else {
            m5Var.f9384.setText(m5Var.f9385);
            Drawable drawable3 = m5Var.f9390;
            if (drawable3 != null) {
                drawable3.setBounds(0, 0, i4, i4);
                view = null;
                m5Var.f9384.setCompoundDrawables(m5Var.f9390, null, null, null);
            } else {
                view = null;
            }
            m5Var.f9384.setVisibility(0);
            i2 |= 4;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (i2 == 1) {
                button = m5Var.f9364;
            } else if (i2 == 2) {
                button = m5Var.f9358;
            } else if (i2 == 4) {
                button = m5Var.f9384;
            }
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
            layoutParams.gravity = 1;
            layoutParams.weight = 0.5f;
            button.setLayoutParams(layoutParams);
        }
        if (i2 == 0) {
            m71573.setVisibility(8);
        }
        if (m5Var.f9379 != null) {
            m7157.addView(m5Var.f9379, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(R.id.title_template).setVisibility(8);
        } else {
            m5Var.f9380 = (ImageView) window.findViewById(android.R.id.icon);
            if (TextUtils.isEmpty(m5Var.f9365) || !m5Var.f9394) {
                window.findViewById(R.id.title_template).setVisibility(8);
                m5Var.f9380.setVisibility(8);
                m7157.setVisibility(8);
            } else {
                TextView textView2 = (TextView) window.findViewById(R.id.alertTitle);
                m5Var.f9381 = textView2;
                textView2.setText(m5Var.f9365);
                int i5 = m5Var.O;
                if (i5 != 0) {
                    m5Var.f9380.setImageResource(i5);
                } else {
                    Drawable drawable4 = m5Var.f9388;
                    if (drawable4 != null) {
                        m5Var.f9380.setImageDrawable(drawable4);
                    } else {
                        m5Var.f9381.setPadding(m5Var.f9380.getPaddingLeft(), m5Var.f9380.getPaddingTop(), m5Var.f9380.getPaddingRight(), m5Var.f9380.getPaddingBottom());
                        m5Var.f9380.setVisibility(8);
                    }
                }
            }
        }
        boolean z2 = viewGroup.getVisibility() != 8;
        int i6 = (m7157 == null || m7157.getVisibility() == 8) ? 0 : 1;
        boolean z3 = m71573.getVisibility() != 8;
        if (!z3 && (findViewById = m71572.findViewById(R.id.textSpacerNoButtons)) != null) {
            findViewById.setVisibility(0);
        }
        if (i6 != 0) {
            NestedScrollView nestedScrollView2 = m5Var.f9387;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View findViewById9 = (m5Var.f9366 == null && m5Var.f9370 == null) ? view : m7157.findViewById(R.id.titleDividerNoCustom);
            i3 = 0;
            if (findViewById9 != null) {
                findViewById9.setVisibility(0);
            }
        } else {
            i3 = 0;
            View findViewById10 = m71572.findViewById(R.id.textSpacerNoTitle);
            if (findViewById10 != null) {
                findViewById10.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = m5Var.f9370;
        if (alertController$RecycleListView != null && (!z3 || i6 == 0)) {
            alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i6 != 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.f587, alertController$RecycleListView.getPaddingRight(), z3 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.f588);
        }
        if (!z2) {
            View view3 = m5Var.f9370;
            if (view3 == null) {
                view3 = m5Var.f9387;
            }
            if (view3 != null) {
                int i7 = z3 ? 2 : i3;
                View findViewById11 = window.findViewById(R.id.scrollIndicatorUp);
                View findViewById12 = window.findViewById(R.id.scrollIndicatorDown);
                u53 u53Var = i63.f7043;
                a63.m3340(view3, i6 | i7, 3);
                if (findViewById11 != null) {
                    m71572.removeView(findViewById11);
                }
                if (findViewById12 != null) {
                    m71572.removeView(findViewById12);
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView2 = m5Var.f9370;
        if (alertController$RecycleListView2 == null || (listAdapter = m5Var.f9382) == null) {
            return;
        }
        alertController$RecycleListView2.setAdapter(listAdapter);
        int i8 = m5Var.f9383;
        if (i8 > -1) {
            alertController$RecycleListView2.setItemChecked(i8, true);
            alertController$RecycleListView2.setSelection(i8);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f10548.f9387;
        if (nestedScrollView == null || !nestedScrollView.m2266(keyEvent)) {
            return super.onKeyDown(i2, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i2, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f10548.f9387;
        if (nestedScrollView == null || !nestedScrollView.m2266(keyEvent)) {
            return super.onKeyUp(i2, keyEvent);
        }
        return true;
    }

    @Override // i.p8, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        m5 m5Var = this.f10548;
        m5Var.f9365 = charSequence;
        TextView textView = m5Var.f9381;
        if (textView != null) {
            textView.setText(charSequence);
        }
        m5Var.f9374.setTitle(charSequence);
    }
}
