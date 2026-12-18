package com.codetroopers.betterpickers.expirationpicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import com.codetroopers.betterpickers.datepicker.DatePicker;
import com.codetroopers.betterpickers.widget.UnderlinePageIndicatorPicker;
import com.codetroopers.betterpickers.widget.ZeroTopPaddingTextView;
import com.google.android.material.timepicker.TimeModel;
import com.turbr00t.idm.R;
import i.e02;
import i.z00;
import java.util.Calendar;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ExpirationPicker extends LinearLayout implements View.OnClickListener, View.OnLongClickListener {

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public static int f1877 = -1;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public static int f1878 = -1;
    public View O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f1879;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final Button[] f1880;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final Button[] f1881;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f1882;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f1883;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f1884;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int[] f1885;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public int f1886;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public int f1887;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public int f1888;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public int f1889;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public int f1890;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public int f1891;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public int f1892;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public ViewPager f1893;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public ImageButton f1894;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public UnderlinePageIndicatorPicker f1895;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public Button f1896;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public ColorStateList f1897;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public ExpirationView f1898;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final Context f1899;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public Button f1900;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public Button f1901;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();

        /* renamed from: ۦۖۘ, reason: contains not printable characters */
        public int f1902;

        /* renamed from: ۦۖۙ, reason: contains not printable characters */
        public int[] f1903;

        /* renamed from: ۦۖ۟, reason: contains not printable characters */
        public int f1904;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.f1902);
            parcel.writeIntArray(this.f1903);
            parcel.writeInt(this.f1904);
        }
    }

    public ExpirationPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1882 = 4;
        this.f1883 = -1;
        this.f1885 = new int[4];
        this.f1884 = -1;
        this.f1880 = new Button[12];
        this.f1881 = new Button[10];
        this.f1886 = -1;
        this.f1899 = context;
        DateFormat.getDateFormatOrder(context);
        DatePicker.m2676(Locale.getDefault());
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(getLayoutId(), this);
        this.f1897 = context.getResources().getColorStateList(R.color.dialog_text_color_holo_dark);
        this.f1889 = R.drawable.key_background_dark;
        this.f1890 = R.drawable.button_background_dark;
        this.f1887 = context.getResources().getColor(R.color.default_divider_color_dark);
        this.f1888 = context.getResources().getColor(R.color.default_keyboard_indicator_color_dark);
        this.f1892 = R.drawable.ic_backspace_dark;
        this.f1891 = R.drawable.ic_check_dark;
        this.f1879 = Calendar.getInstance().get(1);
    }

    private void setYearKeyRange(int i2) {
        int i3 = 0;
        while (true) {
            Button[] buttonArr = this.f1881;
            if (i3 >= buttonArr.length) {
                return;
            }
            Button button = buttonArr[i3];
            if (button != null) {
                button.setEnabled(i3 <= i2);
            }
            i3++;
        }
    }

    private void setYearMinKeyRange(int i2) {
        int i3 = 0;
        while (true) {
            Button[] buttonArr = this.f1881;
            if (i3 >= buttonArr.length) {
                return;
            }
            Button button = buttonArr[i3];
            if (button != null) {
                button.setEnabled(i3 >= i2);
            }
            i3++;
        }
    }

    public int getLayoutId() {
        return R.layout.expiration_picker_view;
    }

    public int getMonthOfYear() {
        return this.f1883;
    }

    public int getYear() {
        int[] iArr = this.f1885;
        return (iArr[1] * 10) + (iArr[2] * 100) + (iArr[3] * 1000) + iArr[0];
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewPager viewPager;
        int currentItem;
        ViewPager viewPager2;
        int i2;
        int i3;
        int[] iArr;
        boolean z = true;
        view.performHapticFeedback(1);
        if (view == this.f1894) {
            int currentItem2 = this.f1893.getCurrentItem();
            if (currentItem2 != 0) {
                if (currentItem2 == 1) {
                    if (this.f1884 >= 2) {
                        int i4 = 0;
                        while (true) {
                            i3 = this.f1884;
                            iArr = this.f1885;
                            if (i4 >= i3) {
                                break;
                            }
                            int i5 = i4 + 1;
                            iArr[i4] = iArr[i5];
                            i4 = i5;
                        }
                        iArr[i3] = 0;
                        this.f1884 = i3 - 1;
                    } else if (this.f1893.getCurrentItem() > 0) {
                        viewPager = this.f1893;
                        currentItem = viewPager.getCurrentItem() - 1;
                        viewPager.setCurrentItem(currentItem, true);
                    }
                }
            } else if (this.f1883 != -1) {
                this.f1883 = -1;
            }
        } else {
            if (view == this.f1898.getMonth()) {
                viewPager2 = this.f1893;
                i2 = f1878;
            } else if (view == this.f1898.getYear()) {
                viewPager2 = this.f1893;
                i2 = f1877;
            } else if (view.getTag(R.id.date_keyboard).equals("month")) {
                this.f1883 = ((Integer) view.getTag(R.id.date_month_int)).intValue();
                if (this.f1893.getCurrentItem() < 2) {
                    viewPager = this.f1893;
                    currentItem = viewPager.getCurrentItem() + 1;
                    viewPager.setCurrentItem(currentItem, true);
                }
            } else if (view.getTag(R.id.date_keyboard).equals("year")) {
                m2683(((Integer) view.getTag(R.id.numbers_key)).intValue());
            }
            viewPager2.setCurrentItem(i2);
        }
        m2684();
        if (this.f1883 == -1 && this.f1884 == -1) {
            z = false;
        }
        ImageButton imageButton = this.f1894;
        if (imageButton != null) {
            imageButton.setEnabled(z);
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.O = findViewById(R.id.divider);
        int i2 = 0;
        while (true) {
            int[] iArr = this.f1885;
            if (i2 >= iArr.length) {
                break;
            }
            iArr[i2] = 0;
            i2++;
        }
        this.f1895 = (UnderlinePageIndicatorPicker) findViewById(R.id.keyboard_indicator);
        ViewPager viewPager = (ViewPager) findViewById(R.id.keyboard_pager);
        this.f1893 = viewPager;
        viewPager.setOffscreenPageLimit(2);
        this.f1893.setAdapter(new z00(this, (LayoutInflater) this.f1899.getSystemService("layout_inflater"), 1));
        this.f1895.setViewPager(this.f1893);
        this.f1893.setCurrentItem(0);
        ExpirationView expirationView = (ExpirationView) findViewById(R.id.date_text);
        this.f1898 = expirationView;
        expirationView.setTheme(this.f1886);
        this.f1898.setUnderlinePage(this.f1895);
        this.f1898.setOnClick(this);
        ImageButton imageButton = (ImageButton) findViewById(R.id.delete);
        this.f1894 = imageButton;
        imageButton.setOnClickListener(this);
        this.f1894.setOnLongClickListener(this);
        m2683(this.f1879 / 1000);
        m2683((this.f1879 % 1000) / 100);
        ViewPager viewPager2 = this.f1893;
        viewPager2.setCurrentItem(viewPager2.getCurrentItem() - 1, true);
        Button button = this.f1900;
        if (button != null) {
            button.setEnabled(false);
        }
        Button button2 = this.f1901;
        if (button2 != null) {
            button2.setEnabled(false);
        }
        m2682();
        m2684();
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        view.performHapticFeedback(0);
        ImageButton imageButton = this.f1894;
        if (view != imageButton) {
            return false;
        }
        imageButton.setPressed(false);
        for (int i2 = 0; i2 < this.f1882; i2++) {
            this.f1885[i2] = 0;
        }
        this.f1884 = -1;
        this.f1883 = -1;
        this.f1893.setCurrentItem(0, true);
        m2682();
        m2684();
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
        this.f1884 = savedState.f1902;
        int[] iArr = savedState.f1903;
        this.f1885 = iArr;
        if (iArr == null) {
            this.f1885 = new int[this.f1882];
            this.f1884 = -1;
        }
        this.f1883 = savedState.f1904;
        m2684();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View$BaseSavedState, android.os.Parcelable, com.codetroopers.betterpickers.expirationpicker.ExpirationPicker$SavedState] */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ?? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        baseSavedState.f1904 = this.f1883;
        baseSavedState.f1903 = this.f1885;
        baseSavedState.f1902 = this.f1884;
        return baseSavedState;
    }

    public void setMinYear(int i2) {
        this.f1879 = i2;
    }

    public void setSetButton(Button button) {
        this.f1896 = button;
        if (button != null) {
            button.setEnabled(getYear() >= this.f1879 && getMonthOfYear() > 0);
        }
    }

    public void setTheme(int i2) {
        this.f1886 = i2;
        if (i2 != -1) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(i2, e02.f4769);
            this.f1897 = obtainStyledAttributes.getColorStateList(7);
            this.f1889 = obtainStyledAttributes.getResourceId(5, this.f1889);
            this.f1890 = obtainStyledAttributes.getResourceId(0, this.f1890);
            this.f1891 = obtainStyledAttributes.getResourceId(1, this.f1891);
            this.f1887 = obtainStyledAttributes.getColor(9, this.f1887);
            this.f1888 = obtainStyledAttributes.getColor(6, this.f1888);
            this.f1892 = obtainStyledAttributes.getResourceId(2, this.f1892);
        }
        for (Button button : this.f1880) {
            if (button != null) {
                button.setTextColor(this.f1897);
                button.setBackgroundResource(this.f1889);
            }
        }
        for (Button button2 : this.f1881) {
            if (button2 != null) {
                button2.setTextColor(this.f1897);
                button2.setBackgroundResource(this.f1889);
            }
        }
        UnderlinePageIndicatorPicker underlinePageIndicatorPicker = this.f1895;
        if (underlinePageIndicatorPicker != null) {
            underlinePageIndicatorPicker.setSelectedColor(this.f1888);
        }
        View view = this.O;
        if (view != null) {
            view.setBackgroundColor(this.f1887);
        }
        ImageButton imageButton = this.f1894;
        if (imageButton != null) {
            imageButton.setBackgroundResource(this.f1890);
            this.f1894.setImageDrawable(getResources().getDrawable(this.f1892));
        }
        Button button3 = this.f1900;
        if (button3 != null) {
            button3.setTextColor(this.f1897);
            this.f1900.setBackgroundResource(this.f1889);
        }
        Button button4 = this.f1901;
        if (button4 != null) {
            button4.setTextColor(this.f1897);
            this.f1901.setBackgroundResource(this.f1889);
        }
        ExpirationView expirationView = this.f1898;
        if (expirationView != null) {
            expirationView.setTheme(this.f1886);
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2682() {
        int i2 = this.f1883;
        String format = i2 < 0 ? "" : String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(i2));
        ExpirationView expirationView = this.f1898;
        int year = getYear();
        if (expirationView.f1907 != null) {
            boolean equals = format.equals("");
            ZeroTopPaddingTextView zeroTopPaddingTextView = expirationView.f1907;
            if (equals) {
                zeroTopPaddingTextView.setText("--");
                expirationView.f1907.setEnabled(false);
            } else {
                zeroTopPaddingTextView.setText(format);
                expirationView.f1907.setEnabled(true);
            }
            expirationView.f1907.m2705();
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView2 = expirationView.f1908;
        if (zeroTopPaddingTextView2 != null) {
            if (year <= 0) {
                zeroTopPaddingTextView2.setText("----");
                expirationView.f1908.setEnabled(false);
            } else {
                String num = Integer.toString(year);
                while (num.length() < 4) {
                    num = num.concat("-");
                }
                expirationView.f1908.setText(num);
                expirationView.f1908.setEnabled(true);
            }
            expirationView.f1908.m2705();
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2683(int i2) {
        int i3 = this.f1884;
        if (i3 < this.f1882 - 1) {
            while (i3 >= 0) {
                int[] iArr = this.f1885;
                iArr[i3 + 1] = iArr[i3];
                i3--;
            }
            this.f1884++;
            this.f1885[0] = i2;
        }
        if (this.f1893.getCurrentItem() < 2) {
            ViewPager viewPager = this.f1893;
            viewPager.setCurrentItem(viewPager.getCurrentItem() + 1, true);
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m2684() {
        int max;
        m2682();
        Button button = this.f1896;
        if (button != null) {
            button.setEnabled(getYear() >= this.f1879 && getMonthOfYear() > 0);
        }
        boolean z = (this.f1883 == -1 && this.f1884 == -1) ? false : true;
        ImageButton imageButton = this.f1894;
        if (imageButton != null) {
            imageButton.setEnabled(z);
        }
        int i2 = 0;
        while (true) {
            Button[] buttonArr = this.f1880;
            if (i2 >= buttonArr.length) {
                break;
            }
            Button button2 = buttonArr[i2];
            if (button2 != null) {
                button2.setEnabled(true);
            }
            i2++;
        }
        int i3 = this.f1884;
        if (i3 == 1) {
            max = (this.f1879 % 100) / 10;
        } else {
            if (i3 != 2) {
                if (i3 == 3) {
                    setYearKeyRange(-1);
                    return;
                }
                return;
            }
            max = Math.max(0, (this.f1879 % 100) - (this.f1885[0] * 10));
        }
        setYearMinKeyRange(max);
    }
}
