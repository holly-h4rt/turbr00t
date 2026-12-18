package i;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.format.DateUtils;
import android.text.format.Time;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import com.codetroopers.betterpickers.calendardatepicker.MonthAdapter$CalendarDay;
import com.google.android.material.timepicker.TimeModel;
import com.turbr00t.idm.R;
import java.security.InvalidParameterException;
import java.util.Calendar;
import java.util.Formatter;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class em1 extends View {

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public static int f5096;

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public static int f5097;

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public static int f5098;

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public static int f5099;

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public static int f5100;
    public int O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public Paint f5101;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public Paint f5102;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public Paint f5103;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final String f5104;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final String f5105;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Paint f5106;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Paint f5107;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final cm1 f5108;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public final Calendar f5109;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public final Calendar f5110;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final int f5111;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public int f5112;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public int f5113;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public int f5114;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public int f5115;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public int f5116;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public int f5117;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public int f5118;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final StringBuilder f5119;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public boolean f5120;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public SparseArray f5121;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public int f5122;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public int f5123;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public Paint f5124;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final Formatter f5125;

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public int f5126;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public int f5127;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public final boolean f5128;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public final int f5129;

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public int f5130;

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public int f5131;

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public int f5132;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public dm1 f5133;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public int f5134;

    public em1(Context context) {
        super(context);
        this.f5123 = 32;
        this.f5120 = false;
        this.O = -1;
        this.f5113 = -1;
        this.f5114 = 1;
        this.f5111 = 7;
        this.f5112 = 7;
        this.f5115 = -1;
        this.f5116 = -1;
        this.f5134 = 6;
        this.f5126 = 0;
        Resources resources = context.getResources();
        this.f5110 = Calendar.getInstance();
        this.f5109 = Calendar.getInstance();
        this.f5104 = resources.getString(R.string.day_of_week_label_typeface);
        this.f5105 = resources.getString(R.string.sans_serif);
        this.f5129 = resources.getColor(R.color.date_picker_text_normal);
        this.f5127 = resources.getColor(R.color.date_picker_text_disabled);
        this.f5132 = resources.getColor(R.color.bpBlue);
        this.f5130 = resources.getColor(R.color.bpDarker_red);
        resources.getColor(R.color.date_picker_text_normal);
        this.f5131 = resources.getColor(R.color.circle_background);
        StringBuilder sb = new StringBuilder(50);
        this.f5119 = sb;
        this.f5125 = new Formatter(sb, getResources().getConfiguration().locale);
        f5096 = resources.getDimensionPixelSize(R.dimen.day_number_size);
        f5097 = resources.getDimensionPixelSize(R.dimen.month_label_size);
        f5099 = resources.getDimensionPixelSize(R.dimen.month_day_label_text_size);
        f5100 = resources.getDimensionPixelOffset(R.dimen.month_list_item_header_height);
        f5098 = resources.getDimensionPixelSize(R.dimen.day_number_select_circle_radius);
        this.f5123 = (resources.getDimensionPixelOffset(R.dimen.date_picker_view_animator_height) - f5100) / 6;
        hf2 hf2Var = (hf2) this;
        cm1 cm1Var = new cm1(hf2Var, hf2Var);
        this.f5108 = cm1Var;
        i63.m6030(this, cm1Var);
        setImportantForAccessibility(1);
        this.f5128 = true;
        m5174();
    }

    private String getMonthAndYearString() {
        this.f5119.setLength(0);
        long timeInMillis = this.f5109.getTimeInMillis();
        String formatter = DateUtils.formatDateRange(getContext(), this.f5125, timeInMillis, timeInMillis, 52, Time.getCurrentTimezone()).toString();
        return formatter.substring(0, 1).toUpperCase(getResources().getConfiguration().locale) + formatter.substring(1).toLowerCase(getResources().getConfiguration().locale);
    }

    public MonthAdapter$CalendarDay getAccessibilityFocus() {
        int focusedVirtualView = this.f5108.getFocusedVirtualView();
        if (focusedVirtualView >= 0) {
            return new MonthAdapter$CalendarDay(this.f5118, this.f5117, focusedVirtualView);
        }
        return null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Paint paint;
        int i7;
        int i8;
        canvas.drawText(getMonthAndYearString(), this.f5122 / 2, (f5097 / 3) + ((f5100 - f5099) / 2), this.f5106);
        int i9 = f5100 - (f5099 / 2);
        int i10 = this.f5122;
        int i11 = this.f5111;
        int i12 = i11 << 1;
        int i13 = i10 / i12;
        int i14 = 0;
        while (true) {
            i2 = 1;
            if (i14 >= i11) {
                break;
            }
            int i15 = (this.f5114 + i14) % i11;
            Calendar calendar = this.f5110;
            calendar.set(7, i15);
            canvas.drawText(calendar.getDisplayName(7, 1, getResources().getConfiguration().locale).toUpperCase(getResources().getConfiguration().locale), ((i14 << 1) + 1) * i13, i9, this.f5124);
            i14++;
        }
        int i16 = (((this.f5123 + f5096) / 2) - 1) + f5100;
        int i17 = this.f5122 / i12;
        int i18 = i16;
        int m5173 = m5173();
        int i19 = 1;
        while (i19 <= this.f5112) {
            int i20 = ((m5173 << 1) + i2) * i17;
            int i21 = this.f5123;
            int i22 = i20 - i17;
            int i23 = i20 + i17;
            int i24 = i18 - (((f5096 + i21) / 2) - i2);
            int i25 = i21 + i24;
            int i26 = (this.f5117 * 100) + (this.f5118 * 10000) + i19;
            SparseArray sparseArray = this.f5121;
            if (sparseArray != null) {
                int i27 = this.f5116;
                i3 = ((i27 < 0 || i19 <= i27) && ((i8 = this.f5115) < 0 || i19 >= i8) && sparseArray.indexOfKey(i26) < 0) ? i2 : 0;
            } else {
                i3 = i2;
            }
            int i28 = this.f5118;
            int i29 = this.f5117;
            hf2 hf2Var = (hf2) this;
            int i30 = i3;
            if (hf2Var.O == i19) {
                i4 = i17;
                i5 = m5173;
                i6 = i29;
                canvas.drawCircle(i20, i18 - (f5096 / 3), f5098, hf2Var.f5102);
            } else {
                i4 = i17;
                i5 = m5173;
                i6 = i29;
            }
            int i31 = (i6 * 100) + (i28 * 10000) + i19;
            SparseArray sparseArray2 = hf2Var.f5121;
            if (sparseArray2 != null && sparseArray2.indexOfKey(i31) > 0) {
                canvas.drawRect(i22, i24, i23, i25, hf2Var.f5103);
            }
            if (hf2Var.f5120 && hf2Var.f5113 == i19) {
                paint = hf2Var.f5107;
                i7 = hf2Var.f5132;
            } else {
                paint = hf2Var.f5107;
                i7 = i30 != 0 ? hf2Var.f5129 : hf2Var.f5127;
            }
            paint.setColor(i7);
            canvas.drawText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i19)), i20, i18, hf2Var.f5107);
            m5173 = i5 + 1;
            if (m5173 == i11) {
                i18 += this.f5123;
                m5173 = 0;
            }
            i19++;
            i17 = i4;
            i2 = 1;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        setMeasuredDimension(View.MeasureSpec.getSize(i2), (this.f5123 * this.f5134) + f5100);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        this.f5122 = i2;
        this.f5108.invalidateRoot();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int m5172;
        if (motionEvent.getAction() == 1 && (m5172 = m5172(motionEvent.getX(), motionEvent.getY())) >= 0) {
            m5171(m5172);
        }
        return true;
    }

    @Override // android.view.View
    public void setAccessibilityDelegate(View.AccessibilityDelegate accessibilityDelegate) {
        if (this.f5128) {
            return;
        }
        super.setAccessibilityDelegate(accessibilityDelegate);
    }

    public void setDisabledDays(SparseArray<MonthAdapter$CalendarDay> sparseArray) {
        this.f5121 = sparseArray;
    }

    public void setMonthParams(HashMap<String, Integer> hashMap) {
        if (!hashMap.containsKey("month") && !hashMap.containsKey("year")) {
            throw new InvalidParameterException("You must specify month and year for this view");
        }
        setTag(hashMap);
        if (hashMap.containsKey("height")) {
            int intValue = hashMap.get("height").intValue();
            this.f5123 = intValue;
            if (intValue < 10) {
                this.f5123 = 10;
            }
        }
        if (hashMap.containsKey("selected_day")) {
            this.O = hashMap.get("selected_day").intValue();
        }
        if (hashMap.containsKey("range_min")) {
            this.f5115 = hashMap.get("range_min").intValue();
        }
        if (hashMap.containsKey("range_max")) {
            this.f5116 = hashMap.get("range_max").intValue();
        }
        this.f5117 = hashMap.get("month").intValue();
        this.f5118 = hashMap.get("year").intValue();
        Time time = new Time(Time.getCurrentTimezone());
        time.setToNow();
        this.f5120 = false;
        this.f5113 = -1;
        int i2 = this.f5117;
        Calendar calendar = this.f5109;
        calendar.set(2, i2);
        calendar.set(1, this.f5118);
        calendar.set(5, 1);
        this.f5126 = calendar.get(7);
        this.f5114 = hashMap.containsKey("week_start") ? hashMap.get("week_start").intValue() : calendar.getFirstDayOfWeek();
        this.f5112 = ji.m6271(this.f5117, this.f5118);
        int i3 = 0;
        while (i3 < this.f5112) {
            i3++;
            if (this.f5118 == time.year && this.f5117 == time.month && i3 == time.monthDay) {
                this.f5120 = true;
                this.f5113 = i3;
            }
        }
        int m5173 = m5173() + this.f5112;
        int i4 = this.f5111;
        this.f5134 = (m5173 / i4) + (m5173 % i4 > 0 ? 1 : 0);
        this.f5108.invalidateRoot();
    }

    public void setOnDayClickListener(dm1 dm1Var) {
        this.f5133 = dm1Var;
    }

    public void setTheme(TypedArray typedArray) {
        this.f5131 = typedArray.getColor(7, getResources().getColor(R.color.circle_background));
        this.f5132 = typedArray.getColor(0, getResources().getColor(R.color.bpBlue));
        this.f5130 = typedArray.getColor(1, getResources().getColor(R.color.bpDarker_red));
        this.f5127 = typedArray.getColor(2, getResources().getColor(R.color.ampm_text_color));
        typedArray.getColor(8, getResources().getColor(R.color.ampm_text_color));
        m5174();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0038, code lost:
    
        if (r4.indexOfKey(((r2.f1821 * 100) + (r5 * 10000)) + r2.f1822) < 0) goto L12;
     */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m5171(int i2) {
        dm1 dm1Var = this.f5133;
        if (dm1Var != null) {
            MonthAdapter$CalendarDay monthAdapter$CalendarDay = new MonthAdapter$CalendarDay(this.f5118, this.f5117, i2);
            gf2 gf2Var = (gf2) dm1Var;
            vm vmVar = (vm) gf2Var.f6165;
            if (monthAdapter$CalendarDay.compareTo(vmVar.f15343) >= 0 && monthAdapter$CalendarDay.compareTo(vmVar.O) <= 0) {
                SparseArray sparseArray = vmVar.f15344;
                if (sparseArray != null) {
                    int i3 = monthAdapter$CalendarDay.f1820;
                }
                vmVar.m9722();
                int i4 = monthAdapter$CalendarDay.f1820;
                int i5 = monthAdapter$CalendarDay.f1821;
                int i6 = monthAdapter$CalendarDay.f1822;
                Calendar calendar = vmVar.f15327;
                calendar.set(1, i4);
                calendar.set(2, i5);
                calendar.set(5, i6);
                Iterator it = vmVar.f15330.iterator();
                while (it.hasNext()) {
                    ((tm) it.next()).mo2671();
                }
                vmVar.m9724(true);
                gf2Var.f6167 = monthAdapter$CalendarDay;
                gf2Var.notifyDataSetChanged();
            }
        }
        this.f5108.sendEventForVirtualView(i2, 1);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int m5172(float f, float f2) {
        if (f >= 0.0f) {
            float f3 = this.f5122;
            if (f <= f3) {
                int i2 = ((int) (f2 - f5100)) / this.f5123;
                int i3 = this.f5111;
                int m5173 = (i2 * i3) + (((int) (((f - 0.0f) * i3) / f3)) - m5173()) + 1;
                if (m5173 >= 1 && m5173 <= this.f5112) {
                    return m5173;
                }
            }
        }
        return -1;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int m5173() {
        int i2 = this.f5126;
        int i3 = this.f5114;
        if (i2 < i3) {
            i2 += this.f5111;
        }
        return i2 - i3;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m5174() {
        Paint paint = new Paint();
        this.f5106 = paint;
        paint.setFakeBoldText(true);
        this.f5106.setAntiAlias(true);
        this.f5106.setTextSize(f5097);
        this.f5106.setTypeface(Typeface.create(this.f5105, 1));
        Paint paint2 = this.f5106;
        int i2 = this.f5129;
        paint2.setColor(i2);
        Paint paint3 = this.f5106;
        Paint.Align align = Paint.Align.CENTER;
        paint3.setTextAlign(align);
        Paint paint4 = this.f5106;
        Paint.Style style = Paint.Style.FILL;
        paint4.setStyle(style);
        Paint paint5 = new Paint();
        this.f5101 = paint5;
        paint5.setFakeBoldText(true);
        this.f5101.setAntiAlias(true);
        this.f5101.setColor(this.f5131);
        this.f5101.setTextAlign(align);
        this.f5101.setStyle(style);
        Paint paint6 = new Paint();
        this.f5102 = paint6;
        paint6.setFakeBoldText(true);
        this.f5102.setAntiAlias(true);
        this.f5102.setColor(this.f5132);
        this.f5102.setTextAlign(align);
        this.f5102.setStyle(style);
        this.f5102.setAlpha(60);
        Paint paint7 = new Paint();
        this.f5103 = paint7;
        paint7.setFakeBoldText(true);
        this.f5103.setAntiAlias(true);
        this.f5103.setColor(this.f5130);
        this.f5103.setTextAlign(align);
        this.f5103.setStyle(style);
        this.f5103.setAlpha(60);
        Paint paint8 = new Paint();
        this.f5124 = paint8;
        paint8.setAntiAlias(true);
        this.f5124.setTextSize(f5099);
        this.f5124.setColor(i2);
        this.f5124.setTypeface(Typeface.create(this.f5104, 0));
        this.f5124.setStyle(style);
        this.f5124.setTextAlign(align);
        this.f5124.setFakeBoldText(true);
        Paint paint9 = new Paint();
        this.f5107 = paint9;
        paint9.setAntiAlias(true);
        this.f5107.setTextSize(f5096);
        this.f5107.setStyle(style);
        this.f5107.setTextAlign(align);
        this.f5107.setFakeBoldText(false);
    }
}
