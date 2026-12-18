package com.codetroopers.betterpickers.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.DateFormat;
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
import java.text.DateFormatSymbols;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TimePicker extends LinearLayout implements View.OnClickListener, View.OnLongClickListener {
    public View O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public Button f2011;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public Button f2012;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public ImageButton f2013;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f2014;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Button[] f2015;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f2016;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int[] f2017;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public int f2018;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public int f2019;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public int f2020;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public int f2021;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public int f2022;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public String[] f2023;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final String f2024;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public TextView f2025;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final boolean f2026;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public ColorStateList f2027;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public int f2028;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public Button f2029;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public TimerView f2030;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final Context f2031;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();

        /* renamed from: ۦۖۘ, reason: contains not printable characters */
        public int f2032;

        /* renamed from: ۦۖۙ, reason: contains not printable characters */
        public int[] f2033;

        /* renamed from: ۦۖ۟, reason: contains not printable characters */
        public int f2034;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.f2032);
            parcel.writeIntArray(this.f2033);
            parcel.writeInt(this.f2034);
        }
    }

    public TimePicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2014 = 4;
        this.f2015 = new Button[10];
        this.f2017 = new int[4];
        this.f2016 = -1;
        this.f2026 = false;
        this.f2022 = -1;
        this.f2031 = context;
        this.f2026 = DateFormat.is24HourFormat(context);
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(getLayoutId(), this);
        this.f2024 = context.getResources().getString(R.string.time_picker_ampm_label);
        this.f2027 = context.getResources().getColorStateList(R.color.dialog_text_color_holo_dark);
        this.f2020 = R.drawable.key_background_dark;
        this.f2021 = R.drawable.button_background_dark;
        this.f2018 = context.getResources().getColor(R.color.default_divider_color_dark);
        this.f2019 = R.drawable.ic_backspace_dark;
    }

    private int getEnteredTime() {
        int[] iArr = this.f2017;
        return (iArr[1] * 10) + (iArr[2] * 100) + (iArr[3] * 1000) + iArr[0];
    }

    private void setKeyRange(int i2) {
        int i3 = 0;
        while (true) {
            Button[] buttonArr = this.f2015;
            if (i3 >= buttonArr.length) {
                return;
            }
            buttonArr[i3].setEnabled(i3 <= i2);
            i3++;
        }
    }

    public int getHours() {
        int[] iArr = this.f2017;
        int i2 = (iArr[3] * 10) + iArr[2];
        if (i2 == 12) {
            int i3 = this.f2028;
            if (i3 == 1) {
                return 12;
            }
            if (i3 == 2) {
                return 0;
            }
            if (i3 == 3) {
                return i2;
            }
        }
        return i2 + (this.f2028 == 1 ? 12 : 0);
    }

    public int getLayoutId() {
        return R.layout.time_picker_view;
    }

    public int getMinutes() {
        int[] iArr = this.f2017;
        return (iArr[1] * 10) + iArr[0];
    }

    public int getTime() {
        int[] iArr = this.f2017;
        return (iArr[1] * 10) + (iArr[2] * 60) + (iArr[3] * 600) + (iArr[4] * 3600) + iArr[0];
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2;
        int[] iArr;
        view.performHapticFeedback(1);
        Integer num = (Integer) view.getTag(R.id.numbers_key);
        if (num != null) {
            m2703(num.intValue());
        } else {
            ImageButton imageButton = this.f2013;
            boolean z = this.f2026;
            if (view == imageButton) {
                if (!z && this.f2028 != 0) {
                    this.f2028 = 0;
                } else if (this.f2016 >= 0) {
                    int i3 = 0;
                    while (true) {
                        i2 = this.f2016;
                        iArr = this.f2017;
                        if (i3 >= i2) {
                            break;
                        }
                        int i4 = i3 + 1;
                        iArr[i3] = iArr[i4];
                        i3 = i4;
                    }
                    iArr[i2] = 0;
                    this.f2016 = i2 - 1;
                }
            } else if (view == this.f2011) {
                getEnteredTime();
                boolean m2702 = m2702();
                if (!z) {
                    if (m2702) {
                        m2703(0);
                        m2703(0);
                    }
                    this.f2028 = 2;
                } else if (m2702) {
                    m2703(0);
                    m2703(0);
                }
            } else if (view == this.f2012) {
                getEnteredTime();
                boolean m27022 = m2702();
                if (!z) {
                    if (m27022) {
                        m2703(0);
                        m2703(0);
                    }
                    this.f2028 = 1;
                } else if (m27022) {
                    m2703(3);
                    m2703(0);
                }
            }
        }
        m2699();
        boolean z2 = this.f2016 != -1;
        ImageButton imageButton2 = this.f2013;
        if (imageButton2 != null) {
            imageButton2.setEnabled(z2);
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View findViewById = findViewById(R.id.first);
        View findViewById2 = findViewById(R.id.second);
        View findViewById3 = findViewById(R.id.third);
        View findViewById4 = findViewById(R.id.fourth);
        this.f2030 = (TimerView) findViewById(R.id.timer_time_text);
        ImageButton imageButton = (ImageButton) findViewById(R.id.delete);
        this.f2013 = imageButton;
        imageButton.setOnClickListener(this);
        this.f2013.setOnLongClickListener(this);
        Button button = (Button) findViewById.findViewById(R.id.key_left);
        Button[] buttonArr = this.f2015;
        buttonArr[1] = button;
        buttonArr[2] = (Button) findViewById.findViewById(R.id.key_middle);
        buttonArr[3] = (Button) findViewById.findViewById(R.id.key_right);
        buttonArr[4] = (Button) findViewById2.findViewById(R.id.key_left);
        buttonArr[5] = (Button) findViewById2.findViewById(R.id.key_middle);
        buttonArr[6] = (Button) findViewById2.findViewById(R.id.key_right);
        buttonArr[7] = (Button) findViewById3.findViewById(R.id.key_left);
        buttonArr[8] = (Button) findViewById3.findViewById(R.id.key_middle);
        buttonArr[9] = (Button) findViewById3.findViewById(R.id.key_right);
        this.f2011 = (Button) findViewById4.findViewById(R.id.key_left);
        buttonArr[0] = (Button) findViewById4.findViewById(R.id.key_middle);
        this.f2012 = (Button) findViewById4.findViewById(R.id.key_right);
        setLeftRightEnabled(false);
        for (int i2 = 0; i2 < 10; i2++) {
            buttonArr[i2].setOnClickListener(this);
            buttonArr[i2].setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i2)));
            buttonArr[i2].setTag(R.id.numbers_key, new Integer(i2));
        }
        m2700();
        Resources resources = this.f2031.getResources();
        String[] amPmStrings = new DateFormatSymbols().getAmPmStrings();
        this.f2023 = amPmStrings;
        Button button2 = this.f2011;
        if (this.f2026) {
            button2.setText(resources.getString(R.string.time_picker_00_label));
            this.f2012.setText(resources.getString(R.string.time_picker_30_label));
        } else {
            button2.setText(amPmStrings[0]);
            this.f2012.setText(this.f2023[1]);
        }
        this.f2011.setOnClickListener(this);
        this.f2012.setOnClickListener(this);
        this.f2025 = (TextView) findViewById(R.id.ampm_label);
        this.f2028 = 0;
        this.O = findViewById(R.id.divider);
        m2701();
        m2699();
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        view.performHapticFeedback(0);
        ImageButton imageButton = this.f2013;
        if (view != imageButton) {
            return false;
        }
        imageButton.setPressed(false);
        this.f2028 = 0;
        for (int i2 = 0; i2 < this.f2014; i2++) {
            this.f2017[i2] = 0;
        }
        this.f2016 = -1;
        m2700();
        m2699();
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
        this.f2016 = savedState.f2032;
        int[] iArr = savedState.f2033;
        this.f2017 = iArr;
        if (iArr == null) {
            this.f2017 = new int[this.f2014];
            this.f2016 = -1;
        }
        this.f2028 = savedState.f2034;
        m2699();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View$BaseSavedState, android.os.Parcelable, com.codetroopers.betterpickers.timepicker.TimePicker$SavedState] */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ?? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        baseSavedState.f2033 = this.f2017;
        baseSavedState.f2034 = this.f2028;
        baseSavedState.f2032 = this.f2016;
        return baseSavedState;
    }

    public void setLeftRightEnabled(boolean z) {
        this.f2011.setEnabled(z);
        this.f2012.setEnabled(z);
        if (z) {
            return;
        }
        this.f2011.setContentDescription(null);
        this.f2012.setContentDescription(null);
    }

    public void setSetButton(Button button) {
        this.f2029 = button;
        m2704();
    }

    public void setTheme(int i2) {
        this.f2022 = i2;
        if (i2 != -1) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(i2, e02.f4769);
            this.f2027 = obtainStyledAttributes.getColorStateList(7);
            this.f2020 = obtainStyledAttributes.getResourceId(5, this.f2020);
            this.f2021 = obtainStyledAttributes.getResourceId(0, this.f2021);
            this.f2018 = obtainStyledAttributes.getColor(4, this.f2018);
            this.f2019 = obtainStyledAttributes.getResourceId(2, this.f2019);
        }
        m2701();
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x01ea, code lost:
    
        if (r6 >= 236) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x008f, code lost:
    
        if (r1 == 1) goto L206;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x0236, code lost:
    
        if (r6 >= 126) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0099, code lost:
    
        if (r1 == 1) goto L206;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0248  */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2699() {
        boolean z;
        ImageButton imageButton;
        TextView textView;
        String str;
        boolean z2 = this.f2026;
        if (z2) {
            this.f2025.setVisibility(4);
            this.f2028 = 3;
        } else {
            int i2 = this.f2028;
            if (i2 == 0) {
                textView = this.f2025;
                str = this.f2024;
            } else if (i2 == 1) {
                textView = this.f2025;
                str = this.f2023[1];
            } else if (i2 == 2) {
                textView = this.f2025;
                str = this.f2023[0];
            }
            textView.setText(str);
        }
        int enteredTime = getEnteredTime();
        if (z2) {
            boolean m2702 = m2702();
            this.f2011.setEnabled(m2702);
            this.f2012.setEnabled(m2702);
        } else if ((enteredTime <= 12 || enteredTime >= 100) && enteredTime != 0 && this.f2028 == 0) {
            this.f2011.setEnabled(true);
            this.f2012.setEnabled(true);
        } else {
            this.f2011.setEnabled(false);
            this.f2012.setEnabled(false);
        }
        m2700();
        int enteredTime2 = getEnteredTime();
        if (z2) {
            int i3 = this.f2016;
            if (i3 < 3) {
                if (enteredTime2 == 0) {
                    if (i3 != -1 && i3 != 0 && i3 != 2) {
                    }
                    setKeyRange(9);
                } else {
                    if (enteredTime2 != 1) {
                        if (enteredTime2 == 2) {
                            if (i3 != 2 && i3 != 1) {
                                if (i3 == 0) {
                                    setKeyRange(3);
                                }
                            }
                            setKeyRange(9);
                        } else {
                            if (enteredTime2 > 5) {
                                if (enteredTime2 > 9) {
                                    if (enteredTime2 < 10 || enteredTime2 > 15) {
                                        if (enteredTime2 < 16 || enteredTime2 > 19) {
                                            if (enteredTime2 < 20 || enteredTime2 > 25) {
                                                if (enteredTime2 < 26 || enteredTime2 > 29) {
                                                    if (enteredTime2 < 30 || enteredTime2 > 35) {
                                                        if (enteredTime2 < 36 || enteredTime2 > 39) {
                                                            if (enteredTime2 < 40 || enteredTime2 > 45) {
                                                                if (enteredTime2 < 46 || enteredTime2 > 49) {
                                                                    if (enteredTime2 < 50 || enteredTime2 > 55) {
                                                                        if (enteredTime2 < 56 || enteredTime2 > 59) {
                                                                            if ((enteredTime2 < 60 || enteredTime2 > 65) && ((enteredTime2 < 70 || enteredTime2 > 75) && ((enteredTime2 < 80 || enteredTime2 > 85) && ((enteredTime2 < 90 || enteredTime2 > 95) && (enteredTime2 < 100 || enteredTime2 > 105))))) {
                                                                                if (enteredTime2 < 106 || enteredTime2 > 109) {
                                                                                    if (enteredTime2 < 110 || enteredTime2 > 115) {
                                                                                        if (enteredTime2 < 116 || enteredTime2 > 119) {
                                                                                            if (enteredTime2 < 120 || enteredTime2 > 125) {
                                                                                                if (enteredTime2 < 126 || enteredTime2 > 129) {
                                                                                                    if (enteredTime2 < 130 || enteredTime2 > 135) {
                                                                                                        if (enteredTime2 < 136 || enteredTime2 > 139) {
                                                                                                            if (enteredTime2 < 140 || enteredTime2 > 145) {
                                                                                                                if (enteredTime2 < 146 || enteredTime2 > 149) {
                                                                                                                    if (enteredTime2 < 150 || enteredTime2 > 155) {
                                                                                                                        if (enteredTime2 < 156 || enteredTime2 > 159) {
                                                                                                                            if (enteredTime2 < 160 || enteredTime2 > 165) {
                                                                                                                                if (enteredTime2 < 166 || enteredTime2 > 169) {
                                                                                                                                    if (enteredTime2 < 170 || enteredTime2 > 175) {
                                                                                                                                        if (enteredTime2 < 176 || enteredTime2 > 179) {
                                                                                                                                            if (enteredTime2 < 180 || enteredTime2 > 185) {
                                                                                                                                                if (enteredTime2 < 186 || enteredTime2 > 189) {
                                                                                                                                                    if (enteredTime2 < 190 || enteredTime2 > 195) {
                                                                                                                                                        if (enteredTime2 < 196 || enteredTime2 > 199) {
                                                                                                                                                            if (enteredTime2 < 200 || enteredTime2 > 205) {
                                                                                                                                                                if (enteredTime2 < 206 || enteredTime2 > 209) {
                                                                                                                                                                    if (enteredTime2 < 210 || enteredTime2 > 215) {
                                                                                                                                                                        if (enteredTime2 < 216 || enteredTime2 > 219) {
                                                                                                                                                                            if (enteredTime2 < 220 || enteredTime2 > 225) {
                                                                                                                                                                                if (enteredTime2 < 226 || enteredTime2 > 229) {
                                                                                                                                                                                    if (enteredTime2 < 230 || enteredTime2 > 235) {
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                setKeyRange(5);
                            }
                            setKeyRange(9);
                        }
                        m2704();
                        boolean z3 = this.f2016 == -1 ? true : z;
                        imageButton = this.f2013;
                        if (imageButton == null) {
                            imageButton.setEnabled(z3);
                            return;
                        }
                        return;
                    }
                    if (i3 != 0 && i3 != 2) {
                    }
                    setKeyRange(9);
                }
                z = false;
                m2704();
                if (this.f2016 == -1) {
                }
                imageButton = this.f2013;
                if (imageButton == null) {
                }
            }
        } else if (this.f2028 == 0) {
            if (enteredTime2 == 0) {
                setKeyRange(9);
                z = false;
                this.f2015[0].setEnabled(false);
            } else {
                z = false;
                if (enteredTime2 <= 9) {
                    setKeyRange(5);
                } else {
                    if (enteredTime2 > 95 && (enteredTime2 < 100 || enteredTime2 > 105)) {
                        if (enteredTime2 < 106 || enteredTime2 > 109) {
                            if (enteredTime2 < 110 || enteredTime2 > 115) {
                                if (enteredTime2 < 116 || enteredTime2 > 119) {
                                    if (enteredTime2 < 120 || enteredTime2 > 125) {
                                    }
                                }
                            }
                        }
                        setKeyRange(-1);
                    }
                    setKeyRange(9);
                }
            }
            m2704();
            if (this.f2016 == -1) {
            }
            imageButton = this.f2013;
            if (imageButton == null) {
            }
        }
        setKeyRange(-1);
        z = false;
        m2704();
        if (this.f2016 == -1) {
        }
        imageButton = this.f2013;
        if (imageButton == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2700() {
        int i2;
        getEnteredTime();
        int i3 = this.f2016;
        if (i3 > -1) {
            boolean z = this.f2026;
            if (i3 >= 0) {
                int i4 = this.f2017[i3];
                if ((z && i4 >= 3 && i4 <= 9) || (!z && i4 >= 2 && i4 <= 9)) {
                    i2 = -2;
                    if (i3 > 0 && i3 < 3 && i2 != -2) {
                        int[] iArr = this.f2017;
                        int i5 = (iArr[i3] * 10) + iArr[i3 - 1];
                        if ((z && i5 >= 24 && i5 <= 25) || (!z && i5 >= 13 && i5 <= 15)) {
                            i2 = -2;
                        }
                    }
                    if (i3 == 3) {
                        i2 = this.f2017[3];
                    }
                }
            }
            i2 = -1;
            if (i3 > 0) {
                int[] iArr2 = this.f2017;
                int i52 = (iArr2[i3] * 10) + iArr2[i3 - 1];
                if (z) {
                    i2 = -2;
                }
                i2 = -2;
            }
            if (i3 == 3) {
            }
        } else {
            i2 = -1;
        }
        int i6 = i3 < 2 ? -1 : this.f2017[2];
        int i7 = i3 < 1 ? -1 : this.f2017[1];
        int i8 = i3 < 0 ? -1 : this.f2017[0];
        TimerView timerView = this.f2030;
        Typeface typeface = timerView.f2035;
        ZeroTopPaddingTextView zeroTopPaddingTextView = timerView.f2041;
        if (zeroTopPaddingTextView != null) {
            if (i2 == -2) {
                zeroTopPaddingTextView.setVisibility(4);
            } else {
                if (i2 == -1) {
                    zeroTopPaddingTextView.setText("-");
                    timerView.f2041.setTypeface(typeface);
                    timerView.f2041.setEnabled(false);
                    timerView.f2041.m2705();
                } else {
                    zeroTopPaddingTextView.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i2)));
                    timerView.f2041.setTypeface(timerView.f2036);
                    timerView.f2041.setEnabled(true);
                    timerView.f2041.m2706();
                }
                timerView.f2041.setVisibility(0);
            }
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView2 = timerView.f2038;
        if (zeroTopPaddingTextView2 != null) {
            if (i6 == -1) {
                zeroTopPaddingTextView2.setText("-");
                timerView.f2038.setTypeface(typeface);
                timerView.f2038.setEnabled(false);
                timerView.f2038.m2705();
            } else {
                zeroTopPaddingTextView2.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i6)));
                timerView.f2038.setTypeface(timerView.f2036);
                timerView.f2038.setEnabled(true);
                timerView.f2038.m2706();
            }
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView3 = timerView.f2040;
        if (zeroTopPaddingTextView3 != null) {
            if (i7 == -1) {
                zeroTopPaddingTextView3.setText("-");
                timerView.f2040.setEnabled(false);
            } else {
                zeroTopPaddingTextView3.setEnabled(true);
                timerView.f2040.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i7)));
            }
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView4 = timerView.f2039;
        if (zeroTopPaddingTextView4 != null) {
            if (i8 == -1) {
                zeroTopPaddingTextView4.setText("-");
                timerView.f2039.setEnabled(false);
            } else {
                zeroTopPaddingTextView4.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i8)));
                timerView.f2039.setEnabled(true);
            }
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m2701() {
        for (Button button : this.f2015) {
            if (button != null) {
                button.setTextColor(this.f2027);
                button.setBackgroundResource(this.f2020);
            }
        }
        View view = this.O;
        if (view != null) {
            view.setBackgroundColor(this.f2018);
        }
        Button button2 = this.f2011;
        if (button2 != null) {
            button2.setTextColor(this.f2027);
            this.f2011.setBackgroundResource(this.f2020);
        }
        TextView textView = this.f2025;
        if (textView != null) {
            textView.setTextColor(this.f2027);
            this.f2025.setBackgroundResource(this.f2020);
        }
        Button button3 = this.f2012;
        if (button3 != null) {
            button3.setTextColor(this.f2027);
            this.f2012.setBackgroundResource(this.f2020);
        }
        ImageButton imageButton = this.f2013;
        if (imageButton != null) {
            imageButton.setBackgroundResource(this.f2021);
            this.f2013.setImageDrawable(getResources().getDrawable(this.f2019));
        }
        TimerView timerView = this.f2030;
        if (timerView != null) {
            timerView.setTheme(this.f2022);
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean m2702() {
        int i2;
        int enteredTime = getEnteredTime();
        if (this.f2026) {
            if (enteredTime < 0 || enteredTime > 23 || (i2 = this.f2016) <= -1 || i2 >= 2) {
                return false;
            }
        } else if (enteredTime < 1 || enteredTime > 12) {
            return false;
        }
        return true;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2703(int i2) {
        int i3 = this.f2016;
        if (i3 < this.f2014 - 1) {
            while (i3 >= 0) {
                int[] iArr = this.f2017;
                iArr[i3 + 1] = iArr[i3];
                i3--;
            }
            this.f2016++;
            this.f2017[0] = i2;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m2704() {
        Button button = this.f2029;
        if (button != null) {
            boolean z = false;
            if (this.f2016 != -1) {
                if (this.f2026) {
                    int enteredTime = getEnteredTime();
                    Button button2 = this.f2029;
                    if (this.f2016 >= 2 && (enteredTime < 60 || enteredTime > 95)) {
                        z = true;
                    }
                    button2.setEnabled(z);
                    return;
                }
                if (this.f2028 != 0) {
                    z = true;
                }
            }
            button.setEnabled(z);
        }
    }
}
