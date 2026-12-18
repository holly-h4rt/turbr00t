package i;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class n5 {
    private final j5 P;
    private final int mTheme;

    public n5(Context context) {
        this(context, o5.m7626(context, 0));
    }

    public n5(Context context, int i2) {
        this.P = new j5(new ContextThemeWrapper(context, o5.m7626(context, i2)));
        this.mTheme = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public o5 create() {
        AlertController$RecycleListView alertController$RecycleListView;
        m5 m5Var;
        ListAdapter listAdapter;
        AdapterView.OnItemClickListener i5Var;
        AdapterView.OnItemSelectedListener onItemSelectedListener;
        o5 o5Var = new o5(this.P.f7578, this.mTheme);
        j5 j5Var = this.P;
        View view = j5Var.f7571;
        ContextThemeWrapper contextThemeWrapper = j5Var.f7578;
        m5 m5Var2 = o5Var.f10548;
        if (view != null) {
            m5Var2.f9379 = view;
        } else {
            CharSequence charSequence = j5Var.f7570;
            if (charSequence != null) {
                m5Var2.f9365 = charSequence;
                TextView textView = m5Var2.f9381;
                if (textView != null) {
                    textView.setText(charSequence);
                }
                m5Var2.f9374.setTitle(charSequence);
            }
            Drawable drawable = j5Var.f7572;
            if (drawable != null) {
                m5Var2.f9388 = drawable;
                m5Var2.O = 0;
                ImageView imageView = m5Var2.f9380;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    m5Var2.f9380.setImageDrawable(drawable);
                }
            }
            int i2 = j5Var.f7579;
            if (i2 != 0) {
                m5Var2.f9388 = null;
                m5Var2.O = i2;
                ImageView imageView2 = m5Var2.f9380;
                if (imageView2 != null) {
                    if (i2 != 0) {
                        imageView2.setVisibility(0);
                        m5Var2.f9380.setImageResource(m5Var2.O);
                    } else {
                        imageView2.setVisibility(8);
                    }
                }
            }
        }
        CharSequence charSequence2 = j5Var.f7575;
        if (charSequence2 != null) {
            m5Var2.f9366 = charSequence2;
            TextView textView2 = m5Var2.f9378;
            if (textView2 != null) {
                textView2.setText(charSequence2);
            }
        }
        CharSequence charSequence3 = j5Var.f7576;
        if (charSequence3 != null || j5Var.f7573 != null) {
            m5Var2.m7159(-1, charSequence3, j5Var.f7574, j5Var.f7573);
        }
        CharSequence charSequence4 = j5Var.f7566;
        if (charSequence4 != null || j5Var.f7567 != null) {
            m5Var2.m7159(-2, charSequence4, j5Var.f7564, j5Var.f7567);
        }
        CharSequence charSequence5 = j5Var.f7565;
        if (charSequence5 != null || j5Var.f7569 != null) {
            m5Var2.m7159(-3, charSequence5, j5Var.f7568, j5Var.f7569);
        }
        if (j5Var.f7597 == null && j5Var.f7581 == null && j5Var.f7591 == null) {
            m5Var = m5Var2;
        } else {
            AlertController$RecycleListView alertController$RecycleListView2 = (AlertController$RecycleListView) j5Var.f7577.inflate(m5Var2.f9377, (ViewGroup) null);
            if (!j5Var.f7583) {
                alertController$RecycleListView = alertController$RecycleListView2;
                m5Var = m5Var2;
                int i3 = j5Var.f7584 ? m5Var.f9397 : m5Var.f9396;
                Cursor cursor = j5Var.f7581;
                int i4 = R.id.text1;
                if (cursor != null) {
                    listAdapter = new SimpleCursorAdapter(contextThemeWrapper, i3, j5Var.f7581, new String[]{j5Var.f7582}, new int[]{R.id.text1});
                } else {
                    ListAdapter listAdapter2 = j5Var.f7591;
                    if (listAdapter2 == null) {
                        listAdapter2 = new l5(contextThemeWrapper, i3, i4, j5Var.f7597);
                    }
                    listAdapter = listAdapter2;
                }
            } else if (j5Var.f7581 == null) {
                listAdapter = new f5(j5Var, contextThemeWrapper, m5Var2.f9375, j5Var.f7597, alertController$RecycleListView2);
                alertController$RecycleListView = alertController$RecycleListView2;
                m5Var = m5Var2;
            } else {
                listAdapter = new g5(j5Var, contextThemeWrapper, j5Var.f7581, alertController$RecycleListView2, m5Var2);
                alertController$RecycleListView = alertController$RecycleListView2;
                m5Var = m5Var2;
            }
            m5Var.f9382 = listAdapter;
            m5Var.f9383 = j5Var.f7587;
            if (j5Var.f7589 != null) {
                i5Var = new h5(j5Var, m5Var);
            } else {
                if (j5Var.f7588 != null) {
                    i5Var = new i5(j5Var, alertController$RecycleListView, m5Var);
                }
                onItemSelectedListener = j5Var.f7598;
                if (onItemSelectedListener != null) {
                    alertController$RecycleListView.setOnItemSelectedListener(onItemSelectedListener);
                }
                if (!j5Var.f7584) {
                    alertController$RecycleListView.setChoiceMode(1);
                } else if (j5Var.f7583) {
                    alertController$RecycleListView.setChoiceMode(2);
                }
                m5Var.f9370 = alertController$RecycleListView;
            }
            alertController$RecycleListView.setOnItemClickListener(i5Var);
            onItemSelectedListener = j5Var.f7598;
            if (onItemSelectedListener != null) {
            }
            if (!j5Var.f7584) {
            }
            m5Var.f9370 = alertController$RecycleListView;
        }
        View view2 = j5Var.f7594;
        if (view2 == null) {
            int i5 = j5Var.f7590;
            if (i5 != 0) {
                m5Var.f9371 = null;
                m5Var.f9368 = i5;
                m5Var.f9360 = false;
            }
        } else if (j5Var.f7585) {
            int i6 = j5Var.f7595;
            int i7 = j5Var.f7592;
            int i8 = j5Var.O;
            int i9 = j5Var.f7593;
            m5Var.f9371 = view2;
            m5Var.f9368 = 0;
            m5Var.f9360 = true;
            m5Var.f9369 = i6;
            m5Var.f9361 = i7;
            m5Var.f9362 = i8;
            m5Var.f9359 = i9;
        } else {
            m5Var.f9371 = view2;
            m5Var.f9368 = 0;
            m5Var.f9360 = false;
        }
        o5Var.setCancelable(this.P.f7561);
        if (this.P.f7561) {
            o5Var.setCanceledOnTouchOutside(true);
        }
        o5Var.setOnCancelListener(this.P.f7562);
        o5Var.setOnDismissListener(this.P.f7563);
        DialogInterface.OnKeyListener onKeyListener = this.P.f7596;
        if (onKeyListener != null) {
            o5Var.setOnKeyListener(onKeyListener);
        }
        return o5Var;
    }

    public Context getContext() {
        return this.P.f7578;
    }

    public n5 setAdapter(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
        j5 j5Var = this.P;
        j5Var.f7591 = listAdapter;
        j5Var.f7589 = onClickListener;
        return this;
    }

    public n5 setCancelable(boolean z) {
        this.P.f7561 = z;
        return this;
    }

    public n5 setCursor(Cursor cursor, DialogInterface.OnClickListener onClickListener, String str) {
        j5 j5Var = this.P;
        j5Var.f7581 = cursor;
        j5Var.f7582 = str;
        j5Var.f7589 = onClickListener;
        return this;
    }

    public n5 setCustomTitle(View view) {
        this.P.f7571 = view;
        return this;
    }

    public n5 setIcon(int i2) {
        this.P.f7579 = i2;
        return this;
    }

    public n5 setIcon(Drawable drawable) {
        this.P.f7572 = drawable;
        return this;
    }

    public n5 setIconAttribute(int i2) {
        TypedValue typedValue = new TypedValue();
        this.P.f7578.getTheme().resolveAttribute(i2, typedValue, true);
        this.P.f7579 = typedValue.resourceId;
        return this;
    }

    public n5 setInverseBackgroundForced(boolean z) {
        this.P.getClass();
        return this;
    }

    public n5 setItems(int i2, DialogInterface.OnClickListener onClickListener) {
        j5 j5Var = this.P;
        j5Var.f7597 = j5Var.f7578.getResources().getTextArray(i2);
        this.P.f7589 = onClickListener;
        return this;
    }

    public n5 setItems(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
        j5 j5Var = this.P;
        j5Var.f7597 = charSequenceArr;
        j5Var.f7589 = onClickListener;
        return this;
    }

    public n5 setMessage(int i2) {
        j5 j5Var = this.P;
        j5Var.f7575 = j5Var.f7578.getText(i2);
        return this;
    }

    public n5 setMessage(CharSequence charSequence) {
        this.P.f7575 = charSequence;
        return this;
    }

    public n5 setMultiChoiceItems(int i2, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        j5 j5Var = this.P;
        j5Var.f7597 = j5Var.f7578.getResources().getTextArray(i2);
        j5 j5Var2 = this.P;
        j5Var2.f7588 = onMultiChoiceClickListener;
        j5Var2.f7586 = zArr;
        j5Var2.f7583 = true;
        return this;
    }

    public n5 setMultiChoiceItems(Cursor cursor, String str, String str2, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        j5 j5Var = this.P;
        j5Var.f7581 = cursor;
        j5Var.f7588 = onMultiChoiceClickListener;
        j5Var.f7580 = str;
        j5Var.f7582 = str2;
        j5Var.f7583 = true;
        return this;
    }

    public n5 setMultiChoiceItems(CharSequence[] charSequenceArr, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        j5 j5Var = this.P;
        j5Var.f7597 = charSequenceArr;
        j5Var.f7588 = onMultiChoiceClickListener;
        j5Var.f7586 = zArr;
        j5Var.f7583 = true;
        return this;
    }

    public n5 setNegativeButton(int i2, DialogInterface.OnClickListener onClickListener) {
        j5 j5Var = this.P;
        j5Var.f7566 = j5Var.f7578.getText(i2);
        this.P.f7564 = onClickListener;
        return this;
    }

    public n5 setNegativeButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        j5 j5Var = this.P;
        j5Var.f7566 = charSequence;
        j5Var.f7564 = onClickListener;
        return this;
    }

    public n5 setNegativeButtonIcon(Drawable drawable) {
        this.P.f7567 = drawable;
        return this;
    }

    public n5 setNeutralButton(int i2, DialogInterface.OnClickListener onClickListener) {
        j5 j5Var = this.P;
        j5Var.f7565 = j5Var.f7578.getText(i2);
        this.P.f7568 = onClickListener;
        return this;
    }

    public n5 setNeutralButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        j5 j5Var = this.P;
        j5Var.f7565 = charSequence;
        j5Var.f7568 = onClickListener;
        return this;
    }

    public n5 setNeutralButtonIcon(Drawable drawable) {
        this.P.f7569 = drawable;
        return this;
    }

    public n5 setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        this.P.f7562 = onCancelListener;
        return this;
    }

    public n5 setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.P.f7563 = onDismissListener;
        return this;
    }

    public n5 setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.P.f7598 = onItemSelectedListener;
        return this;
    }

    public n5 setOnKeyListener(DialogInterface.OnKeyListener onKeyListener) {
        this.P.f7596 = onKeyListener;
        return this;
    }

    public n5 setPositiveButton(int i2, DialogInterface.OnClickListener onClickListener) {
        j5 j5Var = this.P;
        j5Var.f7576 = j5Var.f7578.getText(i2);
        this.P.f7574 = onClickListener;
        return this;
    }

    public n5 setPositiveButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        j5 j5Var = this.P;
        j5Var.f7576 = charSequence;
        j5Var.f7574 = onClickListener;
        return this;
    }

    public n5 setPositiveButtonIcon(Drawable drawable) {
        this.P.f7573 = drawable;
        return this;
    }

    public n5 setRecycleOnMeasureEnabled(boolean z) {
        this.P.getClass();
        return this;
    }

    public n5 setSingleChoiceItems(int i2, int i3, DialogInterface.OnClickListener onClickListener) {
        j5 j5Var = this.P;
        j5Var.f7597 = j5Var.f7578.getResources().getTextArray(i2);
        j5 j5Var2 = this.P;
        j5Var2.f7589 = onClickListener;
        j5Var2.f7587 = i3;
        j5Var2.f7584 = true;
        return this;
    }

    public n5 setSingleChoiceItems(Cursor cursor, int i2, String str, DialogInterface.OnClickListener onClickListener) {
        j5 j5Var = this.P;
        j5Var.f7581 = cursor;
        j5Var.f7589 = onClickListener;
        j5Var.f7587 = i2;
        j5Var.f7582 = str;
        j5Var.f7584 = true;
        return this;
    }

    public n5 setSingleChoiceItems(ListAdapter listAdapter, int i2, DialogInterface.OnClickListener onClickListener) {
        j5 j5Var = this.P;
        j5Var.f7591 = listAdapter;
        j5Var.f7589 = onClickListener;
        j5Var.f7587 = i2;
        j5Var.f7584 = true;
        return this;
    }

    public n5 setSingleChoiceItems(CharSequence[] charSequenceArr, int i2, DialogInterface.OnClickListener onClickListener) {
        j5 j5Var = this.P;
        j5Var.f7597 = charSequenceArr;
        j5Var.f7589 = onClickListener;
        j5Var.f7587 = i2;
        j5Var.f7584 = true;
        return this;
    }

    public n5 setTitle(int i2) {
        j5 j5Var = this.P;
        j5Var.f7570 = j5Var.f7578.getText(i2);
        return this;
    }

    public n5 setTitle(CharSequence charSequence) {
        this.P.f7570 = charSequence;
        return this;
    }

    public n5 setView(int i2) {
        j5 j5Var = this.P;
        j5Var.f7594 = null;
        j5Var.f7590 = i2;
        j5Var.f7585 = false;
        return this;
    }

    public n5 setView(View view) {
        j5 j5Var = this.P;
        j5Var.f7594 = view;
        j5Var.f7590 = 0;
        j5Var.f7585 = false;
        return this;
    }

    public n5 setView(View view, int i2, int i3, int i4, int i5) {
        j5 j5Var = this.P;
        j5Var.f7594 = view;
        j5Var.f7590 = 0;
        j5Var.f7585 = true;
        j5Var.f7595 = i2;
        j5Var.f7592 = i3;
        j5Var.O = i4;
        j5Var.f7593 = i5;
        return this;
    }

    public o5 show() {
        o5 create = create();
        create.show();
        return create;
    }
}
