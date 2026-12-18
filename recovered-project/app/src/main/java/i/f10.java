package i;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class f10 extends BaseAdapter {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final mi1 f5307;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f5308;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final hs0 f5309;

    public f10(mi1 mi1Var, int i2) {
        this.f5307 = mi1Var;
        this.f5308 = i2;
        this.f5309 = mi1Var.f9647.itemsGravity;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        CharSequence[] charSequenceArr = this.f5307.f9647.items;
        if (charSequenceArr != null) {
            return charSequenceArr.length;
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i2) {
        return this.f5307.f9647.items[i2];
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i2) {
        return i2;
    }

    @Override // android.widget.Adapter
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        View childAt;
        CompoundButton compoundButton;
        boolean z;
        mi1 mi1Var = this.f5307;
        if (view == null) {
            view = LayoutInflater.from(mi1Var.getContext()).inflate(this.f5308, viewGroup, false);
        }
        int i3 = mi1Var.f9649;
        ei1 ei1Var = mi1Var.f9647;
        int m9748 = vs1.m9748(i3);
        if (m9748 != 0) {
            if (m9748 == 1) {
                compoundButton = (RadioButton) view.findViewById(R.id.control);
                int i4 = ei1Var.itemLineCount;
                if (i4 > 0) {
                    if (i4 == 1) {
                        compoundButton.setSingleLine();
                    } else {
                        compoundButton.setSingleLine(false);
                        compoundButton.setMaxLines(ei1Var.itemLineCount);
                    }
                    compoundButton.setEllipsize(TextUtils.TruncateAt.END);
                }
                compoundButton.setEnabled(!ei1Var.disableChoices);
                compoundButton.setText(ei1Var.items[i2]);
                mi1.m7276(compoundButton, ei1Var.regularFont);
                z = ei1Var.selectedIndex == i2;
            } else if (m9748 == 2) {
                compoundButton = (CheckBox) view.findViewById(R.id.control);
                int i5 = ei1Var.itemLineCount;
                if (i5 > 0) {
                    if (i5 == 1) {
                        compoundButton.setSingleLine();
                    } else {
                        compoundButton.setSingleLine(false);
                        compoundButton.setMaxLines(ei1Var.itemLineCount);
                    }
                    compoundButton.setEllipsize(TextUtils.TruncateAt.END);
                }
                compoundButton.setEnabled(!ei1Var.disableChoices);
                compoundButton.setText(ei1Var.items[i2]);
                mi1.m7276(compoundButton, ei1Var.regularFont);
                z = mi1Var.f9650.contains(Integer.valueOf(i2));
            }
            compoundButton.setChecked(z);
        } else {
            TextView textView = (TextView) view.findViewById(R.id.title);
            if (textView != null) {
                int i6 = ei1Var.itemLineCount;
                if (i6 > 0) {
                    if (i6 == 1) {
                        textView.setSingleLine();
                    } else {
                        textView.setSingleLine(false);
                        textView.setMaxLines(ei1Var.itemLineCount);
                    }
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                }
                textView.setText(ei1Var.items[i2]);
            }
        }
        view.setTag(i2 + ":" + ((Object) ei1Var.items[i2]));
        ViewGroup viewGroup2 = (ViewGroup) view;
        hs0 hs0Var = this.f5309;
        ((LinearLayout) viewGroup2).setGravity(hs0Var.m5927() | 16);
        if (viewGroup2.getChildCount() == 2) {
            if (hs0Var == hs0.f6837 && mi1Var.f9647.getContext().getResources().getConfiguration().getLayoutDirection() != 1 && (viewGroup2.getChildAt(0) instanceof CompoundButton)) {
                CompoundButton compoundButton2 = (CompoundButton) viewGroup2.getChildAt(0);
                viewGroup2.removeView(compoundButton2);
                TextView textView2 = (TextView) viewGroup2.getChildAt(0);
                viewGroup2.removeView(textView2);
                textView2.setPadding(textView2.getPaddingRight(), textView2.getPaddingTop(), textView2.getPaddingLeft(), textView2.getPaddingBottom());
                viewGroup2.addView(textView2);
                viewGroup2.addView(compoundButton2);
            } else if (hs0Var == hs0.f6834 && mi1Var.f9647.getContext().getResources().getConfiguration().getLayoutDirection() == 1 && (viewGroup2.getChildAt(1) instanceof CompoundButton)) {
                CompoundButton compoundButton3 = (CompoundButton) viewGroup2.getChildAt(1);
                viewGroup2.removeView(compoundButton3);
                TextView textView3 = (TextView) viewGroup2.getChildAt(0);
                viewGroup2.removeView(textView3);
                textView3.setPadding(textView3.getPaddingRight(), textView3.getPaddingTop(), textView3.getPaddingRight(), textView3.getPaddingBottom());
                viewGroup2.addView(compoundButton3);
                viewGroup2.addView(textView3);
            }
        }
        int[] iArr = ei1Var.itemIds;
        if (iArr != null) {
            view.setId(i2 < iArr.length ? iArr[i2] : -1);
        }
        if (viewGroup2.getChildCount() == 2) {
            if (viewGroup2.getChildAt(0) instanceof CompoundButton) {
                childAt = viewGroup2.getChildAt(0);
            } else if (viewGroup2.getChildAt(1) instanceof CompoundButton) {
                childAt = viewGroup2.getChildAt(1);
            }
            childAt.setBackground(null);
        }
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
