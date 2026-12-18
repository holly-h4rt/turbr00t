package com.codetroopers.betterpickers.hmspicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.codetroopers.betterpickers.widget.ZeroTopPaddingTextView;
import com.google.android.material.timepicker.TimeModel;
import com.turbr00t.idm.R;
import i.e02;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class HmsPicker extends LinearLayout implements View.OnClickListener, View.OnLongClickListener {
    public int O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public ImageButton f1911;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public Button f1912;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public Button f1913;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f1914;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Button[] f1915;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f1916;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int[] f1917;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public int f1918;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public int f1919;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public TextView f1920;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public Button f1921;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public TextView f1922;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public int f1923;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public int f1924;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public View f1925;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public ColorStateList f1926;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public HmsView f1927;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public TextView f1928;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();

        /* renamed from: ۦۖۘ, reason: contains not printable characters */
        public int f1929;

        /* renamed from: ۦۖۙ, reason: contains not printable characters */
        public int[] f1930;

        /* renamed from: ۦۖ۟, reason: contains not printable characters */
        public int f1931;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.f1929);
            parcel.writeIntArray(this.f1930);
            parcel.writeInt(this.f1931);
        }
    }

    public HmsPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1914 = 5;
        this.f1915 = new Button[10];
        this.f1917 = new int[5];
        this.f1916 = -1;
        this.f1919 = -1;
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(getLayoutId(), this);
        this.f1926 = context.getResources().getColorStateList(R.color.dialog_text_color_holo_dark);
        this.f1923 = R.drawable.key_background_dark;
        this.O = R.drawable.button_background_dark;
        this.f1924 = context.getResources().getColor(R.color.default_divider_color_dark);
        this.f1918 = R.drawable.ic_backspace_dark;
    }

    public int getHours() {
        return this.f1917[4];
    }

    public int getLayoutId() {
        return R.layout.hms_picker_view;
    }

    public int getMinutes() {
        int[] iArr = this.f1917;
        return (iArr[3] * 10) + iArr[2];
    }

    public int getSeconds() {
        int[] iArr = this.f1917;
        return (iArr[1] * 10) + iArr[0];
    }

    public int getTime() {
        int[] iArr = this.f1917;
        return (iArr[1] * 10) + (iArr[2] * 60) + (iArr[3] * 600) + (iArr[4] * 3600) + iArr[0];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [int, boolean] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2;
        int[] iArr;
        view.performHapticFeedback(1);
        Integer num = (Integer) view.getTag(R.id.numbers_key);
        if (num != null) {
            int intValue = num.intValue();
            int i3 = this.f1916;
            if (i3 < this.f1914 - 1) {
                while (i3 >= 0) {
                    int[] iArr2 = this.f1917;
                    iArr2[i3 + 1] = iArr2[i3];
                    i3--;
                }
                this.f1916++;
                this.f1917[0] = intValue;
            }
        } else if (view == this.f1911 && this.f1916 >= 0) {
            int i4 = 0;
            while (true) {
                i2 = this.f1916;
                iArr = this.f1917;
                if (i4 >= i2) {
                    break;
                }
                int i5 = i4 + 1;
                iArr[i4] = iArr[i5];
                i4 = i5;
            }
            iArr[i2] = 0;
            this.f1916 = i2 - 1;
        }
        m2685();
        Button button = this.f1921;
        if (button != 0) {
            int i6 = this.f1916;
            if (i6 == -1) {
                button.setEnabled(false);
            } else {
                button.setEnabled((~i6) >>> 31);
            }
        }
        boolean z = this.f1916 != -1;
        ImageButton imageButton = this.f1911;
        if (imageButton != null) {
            imageButton.setEnabled(z);
        }
        boolean z2 = this.f1916 != -1;
        ImageButton imageButton2 = this.f1911;
        if (imageButton2 != null) {
            imageButton2.setEnabled(z2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [int, boolean] */
    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View findViewById = findViewById(R.id.first);
        View findViewById2 = findViewById(R.id.second);
        View findViewById3 = findViewById(R.id.third);
        View findViewById4 = findViewById(R.id.fourth);
        this.f1927 = (HmsView) findViewById(R.id.hms_text);
        ImageButton imageButton = (ImageButton) findViewById(R.id.delete);
        this.f1911 = imageButton;
        imageButton.setOnClickListener(this);
        this.f1911.setOnLongClickListener(this);
        Button button = (Button) findViewById.findViewById(R.id.key_left);
        Button[] buttonArr = this.f1915;
        buttonArr[1] = button;
        buttonArr[2] = (Button) findViewById.findViewById(R.id.key_middle);
        buttonArr[3] = (Button) findViewById.findViewById(R.id.key_right);
        buttonArr[4] = (Button) findViewById2.findViewById(R.id.key_left);
        buttonArr[5] = (Button) findViewById2.findViewById(R.id.key_middle);
        buttonArr[6] = (Button) findViewById2.findViewById(R.id.key_right);
        buttonArr[7] = (Button) findViewById3.findViewById(R.id.key_left);
        buttonArr[8] = (Button) findViewById3.findViewById(R.id.key_middle);
        buttonArr[9] = (Button) findViewById3.findViewById(R.id.key_right);
        this.f1912 = (Button) findViewById4.findViewById(R.id.key_left);
        buttonArr[0] = (Button) findViewById4.findViewById(R.id.key_middle);
        this.f1913 = (Button) findViewById4.findViewById(R.id.key_right);
        setLeftRightEnabled(false);
        for (int i2 = 0; i2 < 10; i2++) {
            buttonArr[i2].setOnClickListener(this);
            buttonArr[i2].setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i2)));
            buttonArr[i2].setTag(R.id.numbers_key, new Integer(i2));
        }
        m2685();
        this.f1928 = (TextView) findViewById(R.id.hours_label);
        this.f1922 = (TextView) findViewById(R.id.minutes_label);
        this.f1920 = (TextView) findViewById(R.id.seconds_label);
        this.f1925 = findViewById(R.id.divider);
        m2686();
        m2685();
        Button button2 = this.f1921;
        if (button2 != 0) {
            int i3 = this.f1916;
            if (i3 == -1) {
                button2.setEnabled(false);
            } else {
                button2.setEnabled((~i3) >>> 31);
            }
        }
        boolean z = this.f1916 != -1;
        ImageButton imageButton2 = this.f1911;
        if (imageButton2 != null) {
            imageButton2.setEnabled(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [int, boolean] */
    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        view.performHapticFeedback(0);
        ImageButton imageButton = this.f1911;
        if (view != imageButton) {
            return false;
        }
        imageButton.setPressed(false);
        for (int i2 = 0; i2 < this.f1914; i2++) {
            this.f1917[i2] = 0;
        }
        this.f1916 = -1;
        m2685();
        m2685();
        Button button = this.f1921;
        if (button != 0) {
            int i3 = this.f1916;
            if (i3 == -1) {
                button.setEnabled(false);
            } else {
                button.setEnabled((~i3) >>> 31);
            }
        }
        boolean z = this.f1916 != -1;
        ImageButton imageButton2 = this.f1911;
        if (imageButton2 != null) {
            imageButton2.setEnabled(z);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [int, boolean] */
    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f1916 = savedState.f1929;
        int[] iArr = savedState.f1930;
        this.f1917 = iArr;
        if (iArr == null) {
            this.f1917 = new int[this.f1914];
            this.f1916 = -1;
        }
        m2685();
        Button button = this.f1921;
        if (button != 0) {
            int i2 = this.f1916;
            if (i2 == -1) {
                button.setEnabled(false);
            } else {
                button.setEnabled((~i2) >>> 31);
            }
        }
        boolean z = this.f1916 != -1;
        ImageButton imageButton = this.f1911;
        if (imageButton != null) {
            imageButton.setEnabled(z);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View$BaseSavedState, android.os.Parcelable, com.codetroopers.betterpickers.hmspicker.HmsPicker$SavedState] */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ?? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        baseSavedState.f1930 = this.f1917;
        baseSavedState.f1929 = this.f1916;
        return baseSavedState;
    }

    public void setLeftRightEnabled(boolean z) {
        this.f1912.setEnabled(z);
        this.f1913.setEnabled(z);
        if (z) {
            return;
        }
        this.f1912.setContentDescription(null);
        this.f1913.setContentDescription(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSetButton(Button button) {
        this.f1921 = button;
        if (button != null) {
            int i2 = this.f1916;
            button.setEnabled(i2 == -1 ? false : (~i2) >>> 31);
        }
    }

    public void setTheme(int i2) {
        this.f1919 = i2;
        if (i2 != -1) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(i2, e02.f4769);
            this.f1926 = obtainStyledAttributes.getColorStateList(7);
            this.f1923 = obtainStyledAttributes.getResourceId(5, this.f1923);
            this.O = obtainStyledAttributes.getResourceId(0, this.O);
            this.f1924 = obtainStyledAttributes.getColor(4, this.f1924);
            this.f1918 = obtainStyledAttributes.getResourceId(2, this.f1918);
        }
        m2686();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2685() {
        HmsView hmsView = this.f1927;
        int[] iArr = this.f1917;
        int i2 = iArr[4];
        int i3 = iArr[3];
        int i4 = iArr[2];
        int i5 = iArr[1];
        int i6 = iArr[0];
        ZeroTopPaddingTextView zeroTopPaddingTextView = hmsView.f1935;
        if (zeroTopPaddingTextView != null) {
            zeroTopPaddingTextView.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i2)));
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView2 = hmsView.f1938;
        if (zeroTopPaddingTextView2 != null) {
            zeroTopPaddingTextView2.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i3)));
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView3 = hmsView.f1936;
        if (zeroTopPaddingTextView3 != null) {
            zeroTopPaddingTextView3.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i4)));
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView4 = hmsView.f1932;
        if (zeroTopPaddingTextView4 != null) {
            zeroTopPaddingTextView4.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i5)));
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView5 = hmsView.f1937;
        if (zeroTopPaddingTextView5 != null) {
            zeroTopPaddingTextView5.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i6)));
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2686() {
        for (Button button : this.f1915) {
            if (button != null) {
                button.setTextColor(this.f1926);
                button.setBackgroundResource(this.f1923);
            }
        }
        View view = this.f1925;
        if (view != null) {
            view.setBackgroundColor(this.f1924);
        }
        TextView textView = this.f1928;
        if (textView != null) {
            textView.setTextColor(this.f1926);
            this.f1928.setBackgroundResource(this.f1923);
        }
        TextView textView2 = this.f1922;
        if (textView2 != null) {
            textView2.setTextColor(this.f1926);
            this.f1922.setBackgroundResource(this.f1923);
        }
        TextView textView3 = this.f1920;
        if (textView3 != null) {
            textView3.setTextColor(this.f1926);
            this.f1920.setBackgroundResource(this.f1923);
        }
        ImageButton imageButton = this.f1911;
        if (imageButton != null) {
            imageButton.setBackgroundResource(this.O);
            this.f1911.setImageDrawable(getResources().getDrawable(this.f1918));
        }
        HmsView hmsView = this.f1927;
        if (hmsView != null) {
            hmsView.setTheme(this.f1919);
        }
    }
}
