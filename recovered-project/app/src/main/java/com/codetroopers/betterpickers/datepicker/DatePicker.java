package com.codetroopers.betterpickers.datepicker;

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
import com.codetroopers.betterpickers.widget.UnderlinePageIndicatorPicker;
import com.codetroopers.betterpickers.widget.ZeroTopPaddingTextView;
import com.turbr00t.idm.R;
import i.e02;
import i.z00;
import java.text.SimpleDateFormat;
import java.util.GregorianCalendar;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DatePicker extends LinearLayout implements View.OnClickListener, View.OnLongClickListener {

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public static int f1831 = -1;

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public static int f1832 = -1;

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public static int f1833 = -1;
    public ViewPager O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int[] f1834;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f1835;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public int f1836;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f1837;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f1838;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int[] f1839;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f1840;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public int f1841;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public View f1842;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public ColorStateList f1843;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final Context f1844;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final char[] f1845;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public DateView f1846;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final String[] f1847;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public Button f1848;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public boolean f1849;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public Button f1850;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public Button f1851;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final Button[] f1852;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public UnderlinePageIndicatorPicker f1853;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public ImageButton f1854;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public Button f1855;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public ImageButton f1856;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final Button[] f1857;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final Button[] f1858;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public int f1859;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public int f1860;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public int f1861;

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public int f1862;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public int f1863;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public int f1864;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();

        /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
        public int f1865;

        /* renamed from: ۦۖۘ, reason: contains not printable characters */
        public int f1866;

        /* renamed from: ۦۖۙ, reason: contains not printable characters */
        public int f1867;

        /* renamed from: ۦۖۜ, reason: contains not printable characters */
        public int[] f1868;

        /* renamed from: ۦۖ۟, reason: contains not printable characters */
        public int[] f1869;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.f1866);
            parcel.writeInt(this.f1867);
            parcel.writeIntArray(this.f1869);
            parcel.writeIntArray(this.f1868);
            parcel.writeInt(this.f1865);
        }
    }

    public DatePicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1837 = 2;
        this.f1838 = 4;
        this.f1840 = -1;
        this.f1839 = new int[2];
        this.f1834 = new int[4];
        this.f1835 = -1;
        this.f1836 = -1;
        this.f1857 = new Button[12];
        this.f1858 = new Button[10];
        this.f1852 = new Button[10];
        this.f1849 = false;
        this.f1862 = -1;
        this.f1844 = context;
        this.f1845 = DateFormat.getDateFormatOrder(context);
        this.f1847 = m2676(context.getResources().getConfiguration().locale);
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(getLayoutId(), this);
        this.f1843 = context.getResources().getColorStateList(R.color.dialog_text_color_holo_dark);
        this.f1841 = R.drawable.key_background_dark;
        this.f1864 = R.drawable.button_background_dark;
        this.f1863 = context.getResources().getColor(R.color.default_divider_color_dark);
        this.f1860 = context.getResources().getColor(R.color.default_keyboard_indicator_color_dark);
        this.f1859 = R.drawable.ic_backspace_dark;
        this.f1861 = R.drawable.ic_check_dark;
    }

    private void setDateKeyRange(int i2) {
        int i3 = 0;
        while (true) {
            Button[] buttonArr = this.f1858;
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

    private void setDateMinKeyRange(int i2) {
        int i3 = 0;
        while (true) {
            Button[] buttonArr = this.f1858;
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

    private void setYearKeyRange(int i2) {
        int i3 = 0;
        while (true) {
            Button[] buttonArr = this.f1852;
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
            Button[] buttonArr = this.f1852;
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

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static String[] m2676(Locale locale) {
        if (locale == null) {
            locale = Locale.getDefault();
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MMM", locale);
        GregorianCalendar gregorianCalendar = new GregorianCalendar(locale);
        gregorianCalendar.set(1, 0);
        gregorianCalendar.set(5, 1);
        gregorianCalendar.set(11, 0);
        gregorianCalendar.set(12, 0);
        gregorianCalendar.set(13, 0);
        gregorianCalendar.set(14, 0);
        String[] strArr = new String[12];
        for (int i2 = 0; i2 < 12; i2++) {
            gregorianCalendar.set(2, i2);
            strArr[i2] = simpleDateFormat.format(gregorianCalendar.getTime()).toUpperCase(locale);
        }
        return strArr;
    }

    public int getDayOfMonth() {
        int[] iArr = this.f1839;
        return (iArr[1] * 10) + iArr[0];
    }

    public int getLayoutId() {
        return R.layout.date_picker_view;
    }

    public int getMonthOfYear() {
        return this.f1840;
    }

    public int getYear() {
        int[] iArr = this.f1834;
        return (iArr[1] * 10) + (iArr[2] * 100) + (iArr[3] * 1000) + iArr[0];
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0040, code lost:
    
        if (r8.O.getCurrentItem() > 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0065, code lost:
    
        r9 = r8.O;
        r1 = r9.getCurrentItem() - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0063, code lost:
    
        if (r8.O.getCurrentItem() > 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0081, code lost:
    
        if (r8.O.getCurrentItem() < 2) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x016e, code lost:
    
        r9 = r8.O;
        r1 = r9.getCurrentItem() + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00d4, code lost:
    
        if (r8.O.getCurrentItem() < 2) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0120, code lost:
    
        if (getDayOfMonth() < 3) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0128, code lost:
    
        if (r8.O.getCurrentItem() >= 2) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x016c, code lost:
    
        if (r8.O.getCurrentItem() < 2) goto L80;
     */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        ViewPager viewPager;
        int i2;
        ViewPager viewPager2;
        int currentItem;
        int i3;
        int[] iArr;
        int i4;
        int[] iArr2;
        boolean z = true;
        view.performHapticFeedback(1);
        if (view == this.f1854) {
            char c = this.f1845[this.O.getCurrentItem()];
            if (c != 'M') {
                if (c != 'd') {
                    if (c == 'y') {
                        if (this.f1836 >= 0) {
                            int i5 = 0;
                            while (true) {
                                i4 = this.f1836;
                                iArr2 = this.f1834;
                                if (i5 >= i4) {
                                    break;
                                }
                                int i6 = i5 + 1;
                                iArr2[i5] = iArr2[i6];
                                i5 = i6;
                            }
                            iArr2[i4] = 0;
                            this.f1836 = i4 - 1;
                        }
                    }
                } else if (this.f1835 >= 0) {
                    int i7 = 0;
                    while (true) {
                        i3 = this.f1835;
                        iArr = this.f1839;
                        if (i7 >= i3) {
                            break;
                        }
                        int i8 = i7 + 1;
                        iArr[i7] = iArr[i8];
                        i7 = i8;
                    }
                    iArr[i3] = 0;
                    this.f1835 = i3 - 1;
                }
                viewPager2.setCurrentItem(currentItem, true);
            } else if (this.f1840 != -1) {
                this.f1840 = -1;
            }
        } else {
            if (view != this.f1856) {
                if (view == this.f1846.getDate()) {
                    viewPager = this.O;
                    i2 = f1833;
                } else if (view == this.f1846.getMonth()) {
                    viewPager = this.O;
                    i2 = f1832;
                } else if (view == this.f1846.getYear()) {
                    viewPager = this.O;
                    i2 = f1831;
                } else if (view.getTag(R.id.date_keyboard).equals("month")) {
                    this.f1840 = ((Integer) view.getTag(R.id.date_month_int)).intValue();
                } else if (view.getTag(R.id.date_keyboard).equals("date")) {
                    int intValue = ((Integer) view.getTag(R.id.numbers_key)).intValue();
                    int i9 = this.f1835;
                    if (i9 < this.f1837 - 1) {
                        while (i9 >= 0) {
                            int[] iArr3 = this.f1839;
                            iArr3[i9 + 1] = iArr3[i9];
                            i9--;
                        }
                        this.f1835++;
                        this.f1839[0] = intValue;
                    }
                    if (getDayOfMonth() < 4) {
                        if (getMonthOfYear() == 1) {
                        }
                    }
                } else if (view.getTag(R.id.date_keyboard).equals("year")) {
                    int intValue2 = ((Integer) view.getTag(R.id.numbers_key)).intValue();
                    int i10 = this.f1836;
                    if (i10 < this.f1838 - 1) {
                        while (i10 >= 0) {
                            int[] iArr4 = this.f1834;
                            iArr4[i10 + 1] = iArr4[i10];
                            i10--;
                        }
                        this.f1836++;
                        this.f1834[0] = intValue2;
                    }
                    if (getYear() >= 1000) {
                    }
                }
                viewPager.setCurrentItem(i2);
            }
            viewPager2.setCurrentItem(currentItem, true);
        }
        m2677();
        if (this.f1840 == -1 && this.f1835 == -1 && this.f1836 == -1) {
            z = false;
        }
        ImageButton imageButton = this.f1854;
        if (imageButton != null) {
            imageButton.setEnabled(z);
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f1842 = findViewById(R.id.divider);
        int i2 = 0;
        while (true) {
            int[] iArr = this.f1839;
            if (i2 >= iArr.length) {
                break;
            }
            iArr[i2] = 0;
            i2++;
        }
        int i3 = 0;
        while (true) {
            int[] iArr2 = this.f1834;
            if (i3 >= iArr2.length) {
                this.f1853 = (UnderlinePageIndicatorPicker) findViewById(R.id.keyboard_indicator);
                ViewPager viewPager = (ViewPager) findViewById(R.id.keyboard_pager);
                this.O = viewPager;
                viewPager.setOffscreenPageLimit(2);
                this.O.setAdapter(new z00(this, (LayoutInflater) this.f1844.getSystemService("layout_inflater"), 0));
                this.f1853.setViewPager(this.O);
                this.O.setCurrentItem(0);
                DateView dateView = (DateView) findViewById(R.id.date_text);
                this.f1846 = dateView;
                dateView.setTheme(this.f1862);
                this.f1846.setUnderlinePage(this.f1853);
                this.f1846.setOnClick(this);
                ImageButton imageButton = (ImageButton) findViewById(R.id.delete);
                this.f1854 = imageButton;
                imageButton.setOnClickListener(this);
                this.f1854.setOnLongClickListener(this);
                m2680();
                m2678();
                m2677();
                return;
            }
            iArr2[i3] = 0;
            i3++;
        }
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        view.performHapticFeedback(0);
        ImageButton imageButton = this.f1854;
        if (view != imageButton) {
            return false;
        }
        imageButton.setPressed(false);
        for (int i2 = 0; i2 < this.f1837; i2++) {
            this.f1839[i2] = 0;
        }
        for (int i3 = 0; i3 < this.f1838; i3++) {
            this.f1834[i3] = 0;
        }
        this.f1835 = -1;
        this.f1836 = -1;
        this.f1840 = -1;
        this.O.setCurrentItem(0, true);
        m2678();
        m2677();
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
        this.f1835 = savedState.f1866;
        this.f1836 = savedState.f1867;
        int[] iArr = savedState.f1869;
        this.f1839 = iArr;
        int[] iArr2 = savedState.f1868;
        this.f1834 = iArr2;
        if (iArr == null) {
            this.f1839 = new int[this.f1837];
            this.f1835 = -1;
        }
        if (iArr2 == null) {
            this.f1834 = new int[this.f1838];
            this.f1836 = -1;
        }
        this.f1840 = savedState.f1865;
        m2677();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View$BaseSavedState, android.os.Parcelable, com.codetroopers.betterpickers.datepicker.DatePicker$SavedState] */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ?? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        baseSavedState.f1865 = this.f1840;
        baseSavedState.f1869 = this.f1839;
        baseSavedState.f1866 = this.f1835;
        baseSavedState.f1868 = this.f1834;
        baseSavedState.f1867 = this.f1836;
        return baseSavedState;
    }

    public void setSetButton(Button button) {
        this.f1848 = button;
        m2679();
    }

    public void setTheme(int i2) {
        this.f1862 = i2;
        if (i2 != -1) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(i2, e02.f4769);
            this.f1843 = obtainStyledAttributes.getColorStateList(7);
            this.f1841 = obtainStyledAttributes.getResourceId(5, this.f1841);
            this.f1864 = obtainStyledAttributes.getResourceId(0, this.f1864);
            this.f1861 = obtainStyledAttributes.getResourceId(1, this.f1861);
            this.f1863 = obtainStyledAttributes.getColor(9, this.f1863);
            this.f1860 = obtainStyledAttributes.getColor(6, this.f1860);
            this.f1859 = obtainStyledAttributes.getResourceId(2, this.f1859);
        }
        for (Button button : this.f1857) {
            if (button != null) {
                button.setTextColor(this.f1843);
                button.setBackgroundResource(this.f1841);
            }
        }
        for (Button button2 : this.f1858) {
            if (button2 != null) {
                button2.setTextColor(this.f1843);
                button2.setBackgroundResource(this.f1841);
            }
        }
        for (Button button3 : this.f1852) {
            if (button3 != null) {
                button3.setTextColor(this.f1843);
                button3.setBackgroundResource(this.f1841);
            }
        }
        UnderlinePageIndicatorPicker underlinePageIndicatorPicker = this.f1853;
        if (underlinePageIndicatorPicker != null) {
            underlinePageIndicatorPicker.setSelectedColor(this.f1860);
        }
        View view = this.f1842;
        if (view != null) {
            view.setBackgroundColor(this.f1863);
        }
        Button button4 = this.f1850;
        if (button4 != null) {
            button4.setTextColor(this.f1843);
            this.f1850.setBackgroundResource(this.f1841);
        }
        ImageButton imageButton = this.f1856;
        if (imageButton != null) {
            imageButton.setBackgroundResource(this.f1841);
            this.f1856.setImageDrawable(getResources().getDrawable(this.f1861));
        }
        ImageButton imageButton2 = this.f1854;
        if (imageButton2 != null) {
            imageButton2.setBackgroundResource(this.f1864);
            this.f1854.setImageDrawable(getResources().getDrawable(this.f1859));
        }
        Button button5 = this.f1851;
        if (button5 != null) {
            button5.setTextColor(this.f1843);
            this.f1851.setBackgroundResource(this.f1841);
        }
        Button button6 = this.f1855;
        if (button6 != null) {
            button6.setTextColor(this.f1843);
            this.f1855.setBackgroundResource(this.f1841);
        }
        DateView dateView = this.f1846;
        if (dateView != null) {
            dateView.setTheme(this.f1862);
        }
    }

    public void setYearOptional(boolean z) {
        this.f1849 = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00af  */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2677() {
        Button[] buttonArr;
        int year;
        Button button;
        ImageButton imageButton = this.f1856;
        if (imageButton != null) {
            imageButton.setEnabled(getDayOfMonth() > 0);
        }
        m2678();
        m2679();
        boolean z = (this.f1840 == -1 && this.f1835 == -1 && this.f1836 == -1) ? false : true;
        ImageButton imageButton2 = this.f1854;
        if (imageButton2 != null) {
            imageButton2.setEnabled(z);
        }
        int dayOfMonth = getDayOfMonth();
        int i2 = 0;
        while (true) {
            buttonArr = this.f1857;
            if (i2 >= buttonArr.length) {
                break;
            }
            Button button2 = buttonArr[i2];
            if (button2 != null) {
                button2.setEnabled(true);
            }
            i2++;
        }
        if (dayOfMonth > 29 && (button = buttonArr[1]) != null) {
            button.setEnabled(false);
        }
        if (dayOfMonth > 30) {
            Button button3 = buttonArr[3];
            if (button3 != null) {
                button3.setEnabled(false);
            }
            Button button4 = buttonArr[5];
            if (button4 != null) {
                button4.setEnabled(false);
            }
            Button button5 = buttonArr[8];
            if (button5 != null) {
                button5.setEnabled(false);
            }
            Button button6 = buttonArr[10];
            if (button6 != null) {
                button6.setEnabled(false);
            }
        }
        int dayOfMonth2 = getDayOfMonth();
        if (dayOfMonth2 < 4) {
            if (dayOfMonth2 >= 3) {
                int i3 = this.f1840;
                if (i3 != 1) {
                    if (i3 == 3 || i3 == 5 || i3 == 8 || i3 == 10) {
                        setDateKeyRange(0);
                    } else {
                        setDateKeyRange(1);
                    }
                }
            } else if (dayOfMonth2 >= 2 || dayOfMonth2 >= 1) {
                setDateKeyRange(9);
            } else {
                setDateMinKeyRange(1);
            }
            year = getYear();
            if (year < 1000) {
                setYearKeyRange(-1);
                return;
            } else if (year >= 1) {
                setYearKeyRange(9);
                return;
            } else {
                setYearMinKeyRange(1);
                return;
            }
        }
        setDateKeyRange(-1);
        year = getYear();
        if (year < 1000) {
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m2678() {
        int i2 = this.f1840;
        String str = i2 < 0 ? "" : this.f1847[i2];
        DateView dateView = this.f1846;
        int dayOfMonth = getDayOfMonth();
        int year = getYear();
        if (dateView.f1873 != null) {
            boolean equals = str.equals("");
            ZeroTopPaddingTextView zeroTopPaddingTextView = dateView.f1873;
            if (equals) {
                zeroTopPaddingTextView.setText("-");
                dateView.f1873.setTypeface(dateView.f1875);
                dateView.f1873.setEnabled(false);
                dateView.f1873.m2705();
            } else {
                zeroTopPaddingTextView.setText(str);
                dateView.f1873.setTypeface(dateView.f1870);
                dateView.f1873.setEnabled(true);
                dateView.f1873.m2706();
            }
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView2 = dateView.f1874;
        if (zeroTopPaddingTextView2 != null) {
            if (dayOfMonth <= 0) {
                zeroTopPaddingTextView2.setText("-");
                dateView.f1874.setEnabled(false);
            } else {
                zeroTopPaddingTextView2.setText(Integer.toString(dayOfMonth));
                dateView.f1874.setEnabled(true);
            }
            dateView.f1874.m2705();
        }
        ZeroTopPaddingTextView zeroTopPaddingTextView3 = dateView.f1876;
        if (zeroTopPaddingTextView3 != null) {
            if (year <= 0) {
                zeroTopPaddingTextView3.setText("----");
                dateView.f1876.setEnabled(false);
            } else {
                String num = Integer.toString(year);
                while (num.length() < 4) {
                    num = "-".concat(num);
                }
                dateView.f1876.setText(num);
                dateView.f1876.setEnabled(true);
            }
            dateView.f1876.m2705();
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2679() {
        Button button = this.f1848;
        if (button != null) {
            button.setEnabled(getDayOfMonth() > 0 && (this.f1849 || getYear() > 0) && getMonthOfYear() >= 0);
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m2680() {
        Button button = this.f1850;
        if (button != null) {
            button.setEnabled(false);
        }
        ImageButton imageButton = this.f1856;
        if (imageButton != null) {
            imageButton.setEnabled(getDayOfMonth() > 0);
        }
        Button button2 = this.f1851;
        if (button2 != null) {
            button2.setEnabled(false);
        }
        Button button3 = this.f1855;
        if (button3 != null) {
            button3.setEnabled(false);
        }
    }
}
