package com.codetroopers.betterpickers.numberpicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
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
import com.google.android.material.timepicker.TimeModel;
import com.turbr00t.idm.R;
import i.e02;
import i.vs1;
import i.zw1;
import java.math.BigDecimal;
import java.math.BigInteger;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class NumberPicker extends LinearLayout implements View.OnClickListener, View.OnLongClickListener {
    public ColorStateList O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public Button f1939;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public Button f1940;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public ImageButton f1941;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f1942;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Button[] f1943;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f1944;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int[] f1945;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public int f1946;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public int f1947;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public int f1948;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public int f1949;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public NumberPickerErrorTextView f1950;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public int f1951;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public TextView f1952;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public View f1953;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public int f1954;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public String f1955;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public Button f1956;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public NumberView f1957;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final Context f1958;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();

        /* renamed from: ۦۖۘ, reason: contains not printable characters */
        public int f1959;

        /* renamed from: ۦۖۙ, reason: contains not printable characters */
        public int[] f1960;

        /* renamed from: ۦۖ۟, reason: contains not printable characters */
        public int f1961;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.f1959);
            int[] iArr = this.f1960;
            if (iArr != null) {
                parcel.writeInt(iArr.length);
                parcel.writeIntArray(this.f1960);
            } else {
                parcel.writeInt(0);
            }
            parcel.writeInt(this.f1961);
        }
    }

    public NumberPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1942 = 20;
        this.f1943 = new Button[10];
        this.f1945 = new int[20];
        this.f1944 = -1;
        this.f1955 = "";
        this.f1947 = -1;
        this.f1958 = context;
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(getLayoutId(), this);
        this.O = context.getResources().getColorStateList(R.color.dialog_text_color_holo_dark);
        this.f1954 = R.drawable.key_background_dark;
        this.f1948 = R.drawable.button_background_dark;
        this.f1946 = R.drawable.ic_backspace_dark;
        this.f1949 = context.getResources().getColor(R.color.default_divider_color_dark);
    }

    private String getEnteredNumberString() {
        String str = "";
        for (int i2 = this.f1944; i2 >= 0; i2--) {
            int i3 = this.f1945[i2];
            if (i3 != -1) {
                if (i3 == 10) {
                    str = vs1.m9737(str, ".");
                } else {
                    StringBuilder m10436 = zw1.m10436(str);
                    m10436.append(this.f1945[i2]);
                    str = m10436.toString();
                }
            }
        }
        return str;
    }

    public double getDecimal() {
        return getEnteredNumber().remainder(BigDecimal.ONE).doubleValue();
    }

    public BigDecimal getEnteredNumber() {
        String str = "0";
        for (int i2 = this.f1944; i2 >= 0; i2--) {
            int i3 = this.f1945[i2];
            if (i3 == -1) {
                break;
            }
            if (i3 == 10) {
                str = str.concat(".");
            } else {
                StringBuilder m10436 = zw1.m10436(str);
                m10436.append(this.f1945[i2]);
                str = m10436.toString();
            }
        }
        if (this.f1951 == 1) {
            str = "-".concat(str);
        }
        return new BigDecimal(str);
    }

    public NumberPickerErrorTextView getErrorView() {
        return this.f1950;
    }

    public boolean getIsNegative() {
        return this.f1951 == 1;
    }

    public int getLayoutId() {
        return R.layout.number_picker_view;
    }

    public BigInteger getNumber() {
        return getEnteredNumber().setScale(0, 3).toBigIntegerExact();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0064  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        int i2;
        int i3;
        int[] iArr;
        ImageButton imageButton;
        view.performHapticFeedback(1);
        NumberPickerErrorTextView numberPickerErrorTextView = this.f1950;
        numberPickerErrorTextView.f1963.removeCallbacks(numberPickerErrorTextView.f1962);
        numberPickerErrorTextView.setVisibility(4);
        Integer num = (Integer) view.getTag(R.id.numbers_key);
        if (num == null) {
            if (view == this.f1941) {
                if (this.f1944 >= 0) {
                    int i4 = 0;
                    while (true) {
                        i3 = this.f1944;
                        iArr = this.f1945;
                        if (i4 >= i3) {
                            break;
                        }
                        int i5 = i4 + 1;
                        iArr[i4] = iArr[i5];
                        i4 = i5;
                    }
                    iArr[i3] = -1;
                    this.f1944 = i3 - 1;
                }
            } else if (view == this.f1939) {
                if (this.f1951 == 0) {
                    this.f1951 = 1;
                } else {
                    this.f1951 = 0;
                }
            } else if (view == this.f1940 && !m2689()) {
                i2 = 10;
            }
            m2688();
            boolean z = this.f1944 != -1;
            imageButton = this.f1941;
            if (imageButton == null) {
                imageButton.setEnabled(z);
                return;
            }
            return;
        }
        i2 = num.intValue();
        m2690(i2);
        m2688();
        if (this.f1944 != -1) {
        }
        imageButton = this.f1941;
        if (imageButton == null) {
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f1953 = findViewById(R.id.divider);
        this.f1950 = (NumberPickerErrorTextView) findViewById(R.id.error);
        int i2 = 0;
        while (true) {
            int[] iArr = this.f1945;
            if (i2 >= iArr.length) {
                break;
            }
            iArr[i2] = -1;
            i2++;
        }
        View findViewById = findViewById(R.id.first);
        View findViewById2 = findViewById(R.id.second);
        View findViewById3 = findViewById(R.id.third);
        View findViewById4 = findViewById(R.id.fourth);
        this.f1957 = (NumberView) findViewById(R.id.number_text);
        ImageButton imageButton = (ImageButton) findViewById(R.id.delete);
        this.f1941 = imageButton;
        imageButton.setOnClickListener(this);
        this.f1941.setOnLongClickListener(this);
        Button button = (Button) findViewById.findViewById(R.id.key_left);
        Button[] buttonArr = this.f1943;
        buttonArr[1] = button;
        buttonArr[2] = (Button) findViewById.findViewById(R.id.key_middle);
        buttonArr[3] = (Button) findViewById.findViewById(R.id.key_right);
        buttonArr[4] = (Button) findViewById2.findViewById(R.id.key_left);
        buttonArr[5] = (Button) findViewById2.findViewById(R.id.key_middle);
        buttonArr[6] = (Button) findViewById2.findViewById(R.id.key_right);
        buttonArr[7] = (Button) findViewById3.findViewById(R.id.key_left);
        buttonArr[8] = (Button) findViewById3.findViewById(R.id.key_middle);
        buttonArr[9] = (Button) findViewById3.findViewById(R.id.key_right);
        this.f1939 = (Button) findViewById4.findViewById(R.id.key_left);
        buttonArr[0] = (Button) findViewById4.findViewById(R.id.key_middle);
        this.f1940 = (Button) findViewById4.findViewById(R.id.key_right);
        this.f1939.setEnabled(true);
        this.f1940.setEnabled(!m2689());
        if (m2689()) {
            this.f1940.setContentDescription(null);
        }
        for (int i3 = 0; i3 < 10; i3++) {
            buttonArr[i3].setOnClickListener(this);
            buttonArr[i3].setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i3)));
            buttonArr[i3].setTag(R.id.numbers_key, new Integer(i3));
        }
        m2687();
        Resources resources = this.f1958.getResources();
        this.f1939.setText(resources.getString(R.string.number_picker_plus_minus));
        this.f1940.setText(resources.getString(R.string.number_picker_seperator));
        this.f1939.setOnClickListener(this);
        this.f1940.setOnClickListener(this);
        TextView textView = (TextView) findViewById(R.id.label);
        this.f1952 = textView;
        this.f1951 = 0;
        if (textView != null) {
            textView.setText(this.f1955);
        }
        m2691();
        m2688();
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        view.performHapticFeedback(0);
        NumberPickerErrorTextView numberPickerErrorTextView = this.f1950;
        numberPickerErrorTextView.f1963.removeCallbacks(numberPickerErrorTextView.f1962);
        numberPickerErrorTextView.setVisibility(4);
        ImageButton imageButton = this.f1941;
        if (view != imageButton) {
            return false;
        }
        imageButton.setPressed(false);
        for (int i2 = 0; i2 < this.f1942; i2++) {
            this.f1945[i2] = -1;
        }
        this.f1944 = -1;
        m2687();
        m2688();
        return true;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f1944 = savedState.f1959;
        int[] iArr = savedState.f1960;
        this.f1945 = iArr;
        if (iArr == null) {
            this.f1945 = new int[this.f1942];
            this.f1944 = -1;
        }
        this.f1951 = savedState.f1961;
        m2688();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View$BaseSavedState, com.codetroopers.betterpickers.numberpicker.NumberPicker$SavedState, android.os.Parcelable] */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ?? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        baseSavedState.f1960 = this.f1945;
        baseSavedState.f1961 = this.f1951;
        baseSavedState.f1959 = this.f1944;
        return baseSavedState;
    }

    public void setDecimalVisibility(int i2) {
        Button button = this.f1940;
        if (button != null) {
            button.setVisibility(i2);
        }
    }

    public void setLabelText(String str) {
        this.f1955 = str;
        TextView textView = this.f1952;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setMax(BigDecimal bigDecimal) {
    }

    public void setMin(BigDecimal bigDecimal) {
    }

    public void setPlusMinusVisibility(int i2) {
        Button button = this.f1939;
        if (button != null) {
            button.setVisibility(i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSetButton(Button button) {
        this.f1956 = button;
        if (button != null) {
            int i2 = this.f1944;
            button.setEnabled(i2 == -1 ? false : (~i2) >>> 31);
        }
    }

    public void setTheme(int i2) {
        this.f1947 = i2;
        if (i2 != -1) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(i2, e02.f4769);
            this.O = obtainStyledAttributes.getColorStateList(7);
            this.f1954 = obtainStyledAttributes.getResourceId(5, this.f1954);
            this.f1948 = obtainStyledAttributes.getResourceId(0, this.f1948);
            this.f1949 = obtainStyledAttributes.getColor(4, this.f1949);
            this.f1946 = obtainStyledAttributes.getResourceId(2, this.f1946);
        }
        m2691();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m2687() {
        String replaceAll = getEnteredNumberString().replaceAll("\\-", "");
        String[] split = replaceAll.split("\\.");
        int length = split.length;
        if (length >= 2) {
            boolean equals = split[0].equals("");
            NumberView numberView = this.f1957;
            if (equals) {
                numberView.m2692("0", split[1], m2689(), this.f1951 == 1);
                return;
            } else {
                numberView.m2692(split[0], split[1], m2689(), this.f1951 == 1);
                return;
            }
        }
        if (length == 1) {
            this.f1957.m2692(split[0], "", m2689(), this.f1951 == 1);
        } else if (replaceAll.equals(".")) {
            this.f1957.m2692("0", "", true, this.f1951 == 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [int, boolean] */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m2688() {
        this.f1940.setEnabled(!m2689());
        m2687();
        Button button = this.f1956;
        if (button != 0) {
            int i2 = this.f1944;
            if (i2 == -1) {
                button.setEnabled(false);
            } else {
                button.setEnabled((~i2) >>> 31);
            }
        }
        boolean z = this.f1944 != -1;
        ImageButton imageButton = this.f1941;
        if (imageButton != null) {
            imageButton.setEnabled(z);
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean m2689() {
        boolean z = false;
        for (int i2 : this.f1945) {
            if (i2 == 10) {
                z = true;
            }
        }
        return z;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2690(int i2) {
        if (this.f1944 < this.f1942 - 1) {
            int[] iArr = this.f1945;
            if (iArr[0] == 0 && iArr[1] == -1 && !m2689() && i2 != 10) {
                this.f1945[0] = i2;
                return;
            }
            for (int i3 = this.f1944; i3 >= 0; i3--) {
                int[] iArr2 = this.f1945;
                iArr2[i3 + 1] = iArr2[i3];
            }
            this.f1944++;
            this.f1945[0] = i2;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m2691() {
        for (Button button : this.f1943) {
            if (button != null) {
                button.setTextColor(this.O);
                button.setBackgroundResource(this.f1954);
            }
        }
        View view = this.f1953;
        if (view != null) {
            view.setBackgroundColor(this.f1949);
        }
        Button button2 = this.f1939;
        if (button2 != null) {
            button2.setTextColor(this.O);
            this.f1939.setBackgroundResource(this.f1954);
        }
        Button button3 = this.f1940;
        if (button3 != null) {
            button3.setTextColor(this.O);
            this.f1940.setBackgroundResource(this.f1954);
        }
        ImageButton imageButton = this.f1941;
        if (imageButton != null) {
            imageButton.setBackgroundResource(this.f1948);
            this.f1941.setImageDrawable(getResources().getDrawable(this.f1946));
        }
        NumberView numberView = this.f1957;
        if (numberView != null) {
            numberView.setTheme(this.f1947);
        }
        TextView textView = this.f1952;
        if (textView != null) {
            textView.setTextColor(this.O);
        }
    }
}
