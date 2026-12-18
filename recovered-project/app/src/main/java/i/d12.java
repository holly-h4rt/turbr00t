package i;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.codetroopers.betterpickers.radialtimepicker.RadialPickerLayout;
import com.google.android.material.timepicker.TimeModel;
import com.turbr00t.idm.R;
import java.text.DateFormatSymbols;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class d12 extends androidx.fragment.app.g implements v02 {
    public boolean O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public TextView f3971;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public TextView f3972;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public TextView f3973;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public c12 f3974;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public ys0 f3975;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public TextView f3976;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Button f3977;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public b12 f3978;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public boolean f3979;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public ArrayList f3980;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public int f3981;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public char f3982;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public int f3983;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public Boolean f3984;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public String f3985;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public String f3986;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public int f3987;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public int f3988;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public RadialPickerLayout f3989;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public String f3990;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public int f3991;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public String f3992;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public String f3993;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public TextView f3994;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public View f3995;

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public String f3996;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public String f3997;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public String f3998;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public String f3999;

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public boolean f4000 = false;

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public String f4001;

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public String f4002;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public int f4003;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public int f4004;

    public d12() {
        Calendar calendar = Calendar.getInstance();
        this.f3983 = calendar.get(12);
        this.f3991 = calendar.get(11);
        this.f3979 = false;
        this.f3981 = R.style.BetterPickersRadialTimePickerDialog_PrimaryColor;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static int m4171(int i2) {
        switch (i2) {
            case 7:
                return 0;
            case 8:
                return 1;
            case 9:
                return 2;
            case 10:
                return 3;
            case 11:
                return 4;
            case 12:
                return 5;
            case 13:
                return 6;
            case 14:
                return 7;
            case 15:
                return 8;
            case 16:
                return 9;
            default:
                return -1;
        }
    }

    @Override // androidx.fragment.app.g, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null || !bundle.containsKey("hour_of_day") || !bundle.containsKey("minute") || !bundle.containsKey("is_24_hour_view")) {
            if (this.f3984 == null) {
                this.f3984 = Boolean.valueOf(DateFormat.is24HourFormat(getContext()));
            }
        } else {
            this.f3991 = bundle.getInt("hour_of_day");
            this.f3983 = bundle.getInt("minute");
            this.f3984 = Boolean.valueOf(bundle.getBoolean("is_24_hour_view"));
            this.f3979 = bundle.getBoolean("in_kb_mode");
            this.f3981 = bundle.getInt("theme");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v38, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r3v84 */
    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z;
        ?? r3;
        int[] iArr;
        String format;
        b12 b12Var;
        b12 b12Var2;
        b12 b12Var3;
        if (getShowsDialog()) {
            getDialog().getWindow().requestFeature(1);
        }
        View inflate = layoutInflater.inflate(R.layout.radial_time_picker_dialog, (ViewGroup) null);
        a12 a12Var = new a12(this);
        inflate.findViewById(R.id.time_picker_dialog).setOnKeyListener(a12Var);
        Resources resources = getResources();
        TypedArray obtainStyledAttributes = getActivity().obtainStyledAttributes(this.f3981, e02.f4770);
        this.f3998 = resources.getString(R.string.hour_picker_description);
        this.f3999 = resources.getString(R.string.select_hours);
        this.f3997 = resources.getString(R.string.minute_picker_description);
        this.f4002 = resources.getString(R.string.select_minutes);
        this.f3987 = obtainStyledAttributes.getColor(0, getResources().getColor(R.color.bpBlue));
        this.f3988 = obtainStyledAttributes.getColor(8, getResources().getColor(R.color.numbers_text_color));
        TextView textView = (TextView) inflate.findViewById(R.id.hours);
        this.f3976 = textView;
        textView.setOnKeyListener(a12Var);
        this.f3971 = (TextView) inflate.findViewById(R.id.hour_space);
        this.f3973 = (TextView) inflate.findViewById(R.id.minutes_space);
        TextView textView2 = (TextView) inflate.findViewById(R.id.minutes);
        this.f3972 = textView2;
        textView2.setOnKeyListener(a12Var);
        TextView textView3 = (TextView) inflate.findViewById(R.id.ampm_label);
        this.f3994 = textView3;
        textView3.setOnKeyListener(a12Var);
        String[] amPmStrings = new DateFormatSymbols(getResources().getConfiguration().locale).getAmPmStrings();
        this.f3992 = amPmStrings[0];
        this.f3993 = amPmStrings[1];
        this.f3975 = new ys0(getActivity());
        RadialPickerLayout radialPickerLayout = (RadialPickerLayout) inflate.findViewById(R.id.time_picker);
        this.f3989 = radialPickerLayout;
        radialPickerLayout.setOnValueSelectedListener(this);
        this.f3989.setOnKeyListener(a12Var);
        RadialPickerLayout radialPickerLayout2 = this.f3989;
        FragmentActivity activity = getActivity();
        ys0 ys0Var = this.f3975;
        int i2 = this.f3991;
        int i3 = this.f3983;
        boolean booleanValue = this.f3984.booleanValue();
        r5 r5Var = radialPickerLayout2.f1992;
        kq kqVar = radialPickerLayout2.f1988;
        if (radialPickerLayout2.f1972) {
            r3 = 1;
        } else {
            radialPickerLayout2.f1976 = ys0Var;
            radialPickerLayout2.f1995 = booleanValue;
            boolean z2 = radialPickerLayout2.f1998.isTouchExplorationEnabled() ? true : radialPickerLayout2.f1995;
            radialPickerLayout2.f1989 = z2;
            if (!kqVar.f8498) {
                Resources resources2 = activity.getResources();
                kqVar.f8500 = z2;
                if (z2) {
                    kqVar.f8496 = Float.parseFloat(resources2.getString(R.string.circle_radius_multiplier_24HourMode));
                } else {
                    kqVar.f8496 = Float.parseFloat(resources2.getString(R.string.circle_radius_multiplier));
                    kqVar.f8497 = Float.parseFloat(resources2.getString(R.string.ampm_circle_radius_multiplier));
                }
                kqVar.f8498 = true;
            }
            kqVar.invalidate();
            if (radialPickerLayout2.f1989) {
                z = booleanValue;
            } else {
                int i4 = i2 < 12 ? 0 : 1;
                Paint paint = r5Var.f12735;
                if (r5Var.f12741) {
                    z = booleanValue;
                } else {
                    Resources resources3 = activity.getResources();
                    z = booleanValue;
                    r5Var.f12738 = resources3.getColor(R.color.bpWhite);
                    r5Var.f12732 = resources3.getColor(R.color.bpBlue);
                    r5Var.f12737 = resources3.getColor(R.color.ampm_text_color);
                    paint.setTypeface(Typeface.create(resources3.getString(R.string.sans_serif), 0));
                    paint.setAntiAlias(true);
                    paint.setTextAlign(Paint.Align.CENTER);
                    r5Var.f12733 = Float.parseFloat(resources3.getString(R.string.circle_radius_multiplier));
                    r5Var.f12734 = Float.parseFloat(resources3.getString(R.string.ampm_circle_radius_multiplier));
                    String[] amPmStrings2 = new DateFormatSymbols().getAmPmStrings();
                    r5Var.f12746 = amPmStrings2[0];
                    r5Var.f12747 = amPmStrings2[1];
                    r5Var.setAmOrPm(i4);
                    r5Var.f12743 = -1;
                    r5Var.f12741 = true;
                }
                r5Var.invalidate();
            }
            Resources resources4 = activity.getResources();
            int[] iArr2 = {12, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11};
            int[] iArr3 = {0, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23};
            int[] iArr4 = {0, 5, 10, 15, 20, 25, 30, 35, 40, 45, 50, 55};
            String[] strArr = new String[12];
            String[] strArr2 = new String[12];
            String[] strArr3 = new String[12];
            int i5 = 0;
            for (int i6 = 12; i5 < i6; i6 = 12) {
                int i7 = i5;
                if (z) {
                    iArr = iArr3;
                    format = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(iArr3[i7]));
                } else {
                    iArr = iArr3;
                    format = String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(iArr2[i7]));
                }
                strArr[i7] = format;
                strArr2[i7] = String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(iArr2[i7]));
                strArr3[i7] = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(iArr4[i7]));
                i5 = i7 + 1;
                iArr3 = iArr;
            }
            radialPickerLayout2.f1993.m9965(resources4, strArr, z ? strArr2 : null, radialPickerLayout2.f1989, true);
            radialPickerLayout2.f1993.invalidate();
            radialPickerLayout2.f1990.m9965(resources4, strArr3, null, radialPickerLayout2.f1989, false);
            radialPickerLayout2.f1990.invalidate();
            radialPickerLayout2.m2695(0, i2);
            radialPickerLayout2.m2695(1, i3);
            radialPickerLayout2.O.m9864(activity, radialPickerLayout2.f1989, z, true, (i2 % 12) * 30, radialPickerLayout2.f1995 && i2 <= 12 && i2 != 0);
            radialPickerLayout2.f1991.m9864(activity, radialPickerLayout2.f1989, false, false, i3 * 6, false);
            r3 = 1;
            radialPickerLayout2.f1972 = true;
        }
        m4175((bundle == null || !bundle.containsKey("current_item_showing")) ? 0 : bundle.getInt("current_item_showing"), false, r3, r3);
        this.f3989.invalidate();
        this.f3976.setOnClickListener(new z02(this, 0));
        this.f3972.setOnClickListener(new z02(this, r3));
        Button button = (Button) inflate.findViewById(R.id.done_button);
        this.f3977 = button;
        String str = this.f3990;
        if (str != null) {
            button.setText(str);
        }
        this.f3977.setTextColor(this.f3987);
        this.f3977.setOnClickListener(new z02(this, 2));
        this.f3977.setOnKeyListener(a12Var);
        Button button2 = (Button) inflate.findViewById(R.id.cancel_button);
        String str2 = this.f3996;
        if (str2 != null) {
            button2.setText(str2);
        }
        button2.setTextColor(this.f3987);
        button2.setOnClickListener(new z02(this, 3));
        Button button3 = (Button) inflate.findViewById(R.id.reset_button);
        if (!this.f4000 || TextUtils.isEmpty(this.f4001)) {
            button3.setVisibility(8);
        } else {
            button3.setVisibility(0);
            button3.setText(this.f4001);
            button3.setTextColor(this.f3987);
            button3.setOnClickListener(new z02(this, 4));
        }
        this.f3995 = inflate.findViewById(R.id.ampm_hitspace);
        boolean booleanValue2 = this.f3984.booleanValue();
        TextView textView4 = this.f3994;
        int i8 = 5;
        if (booleanValue2) {
            textView4.setVisibility(8);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            ((TextView) inflate.findViewById(R.id.separator)).setLayoutParams(layoutParams);
        } else {
            textView4.setVisibility(0);
            m4177(this.f3991 < 12 ? 0 : 1);
            this.f3995.setOnClickListener(new z02(this, i8));
        }
        this.O = true;
        m4176(this.f3991, true);
        m4173(this.f3983);
        this.f3985 = resources.getString(R.string.time_placeholder);
        this.f3986 = resources.getString(R.string.deleted_key);
        this.f3982 = this.f3985.charAt(0);
        this.f4003 = -1;
        this.f4004 = -1;
        this.f3978 = new b12(new int[0]);
        if (this.f3984.booleanValue()) {
            b12Var = new b12(7, 8, 9, 10, 11, 12);
            b12 b12Var4 = new b12(7, 8, 9, 10, 11, 12, 13, 14, 15, 16);
            b12Var.m3595(b12Var4);
            b12 b12Var5 = new b12(7, 8);
            this.f3978.m3595(b12Var5);
            b12 b12Var6 = new b12(7, 8, 9, 10, 11, 12);
            b12Var5.m3595(b12Var6);
            b12Var6.m3595(b12Var);
            b12Var6.m3595(new b12(13, 14, 15, 16));
            b12 b12Var7 = new b12(13, 14, 15, 16);
            b12Var5.m3595(b12Var7);
            b12Var7.m3595(b12Var);
            b12 b12Var8 = new b12(9);
            this.f3978.m3595(b12Var8);
            b12 b12Var9 = new b12(7, 8, 9, 10);
            b12Var8.m3595(b12Var9);
            b12Var9.m3595(b12Var);
            b12 b12Var10 = new b12(11, 12);
            b12Var8.m3595(b12Var10);
            b12Var10.m3595(b12Var4);
            b12Var3 = new b12(10, 11, 12, 13, 14, 15, 16);
            b12Var2 = this.f3978;
        } else {
            b12Var = new b12(m4180(0), m4180(1));
            b12 b12Var11 = new b12(8);
            this.f3978.m3595(b12Var11);
            b12Var11.m3595(b12Var);
            b12 b12Var12 = new b12(7, 8, 9);
            b12Var11.m3595(b12Var12);
            b12Var12.m3595(b12Var);
            b12 b12Var13 = new b12(7, 8, 9, 10, 11, 12);
            b12Var12.m3595(b12Var13);
            b12Var13.m3595(b12Var);
            b12 b12Var14 = new b12(7, 8, 9, 10, 11, 12, 13, 14, 15, 16);
            b12Var13.m3595(b12Var14);
            b12Var14.m3595(b12Var);
            b12 b12Var15 = new b12(13, 14, 15, 16);
            b12Var12.m3595(b12Var15);
            b12Var15.m3595(b12Var);
            b12 b12Var16 = new b12(10, 11, 12);
            b12Var11.m3595(b12Var16);
            b12 b12Var17 = new b12(7, 8, 9, 10, 11, 12, 13, 14, 15, 16);
            b12Var16.m3595(b12Var17);
            b12Var17.m3595(b12Var);
            b12 b12Var18 = new b12(9, 10, 11, 12, 13, 14, 15, 16);
            this.f3978.m3595(b12Var18);
            b12Var18.m3595(b12Var);
            b12Var2 = new b12(7, 8, 9, 10, 11, 12);
            b12Var18.m3595(b12Var2);
            b12Var3 = new b12(7, 8, 9, 10, 11, 12, 13, 14, 15, 16);
        }
        b12Var2.m3595(b12Var3);
        b12Var3.m3595(b12Var);
        if (this.f3979) {
            this.f3980 = bundle.getIntegerArrayList("typed_times");
            m4174(-1);
            this.f3976.invalidate();
        } else if (this.f3980 == null) {
            this.f3980 = new ArrayList();
        }
        this.f3989.setTheme(obtainStyledAttributes);
        int color = obtainStyledAttributes.getColor(6, getResources().getColor(R.color.bpWhite));
        int color2 = obtainStyledAttributes.getColor(7, getResources().getColor(R.color.circle_background));
        obtainStyledAttributes.getColor(5, getResources().getColor(R.color.bpLine_background));
        int color3 = obtainStyledAttributes.getColor(8, getResources().getColor(R.color.numbers_text_color));
        inflate.findViewById(R.id.time_display_background).setBackgroundColor(color);
        inflate.findViewById(R.id.ok_cancel_buttons_layout).setBackgroundColor(color);
        inflate.findViewById(R.id.time_display).setBackgroundColor(color);
        ((TextView) inflate.findViewById(R.id.separator)).setTextColor(color3);
        ((TextView) inflate.findViewById(R.id.ampm_label)).setTextColor(color3);
        this.f3989.setBackgroundColor(color2);
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ys0 ys0Var = this.f3975;
        ys0Var.f16965 = null;
        ys0Var.f16964.getContentResolver().unregisterContentObserver(ys0Var.f16963);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f3975.m10217();
    }

    @Override // androidx.fragment.app.g, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        RadialPickerLayout radialPickerLayout = this.f3989;
        if (radialPickerLayout != null) {
            bundle.putInt("hour_of_day", radialPickerLayout.getHours());
            bundle.putInt("minute", this.f3989.getMinutes());
            bundle.putBoolean("is_24_hour_view", this.f3984.booleanValue());
            bundle.putInt("current_item_showing", this.f3989.getCurrentItemShowing());
            bundle.putBoolean("in_kb_mode", this.f3979);
            if (this.f3979) {
                bundle.putIntegerArrayList("typed_times", this.f3980);
            }
            bundle.putInt("theme", this.f3981);
        }
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final void m4172(boolean z) {
        if (!z && this.f3980.isEmpty()) {
            int hours = this.f3989.getHours();
            int minutes = this.f3989.getMinutes();
            m4176(hours, true);
            m4173(minutes);
            if (!this.f3984.booleanValue()) {
                m4177(hours >= 12 ? 1 : 0);
            }
            m4175(this.f3989.getCurrentItemShowing(), true, true, true);
            this.f3977.setEnabled(true);
            return;
        }
        Boolean bool = Boolean.FALSE;
        Boolean[] boolArr = {bool, bool};
        int[] m4184 = m4184(boolArr);
        String str = boolArr[0].booleanValue() ? TimeModel.ZERO_LEADING_NUMBER_FORMAT : "%2d";
        String str2 = boolArr[1].booleanValue() ? TimeModel.ZERO_LEADING_NUMBER_FORMAT : "%2d";
        int i2 = m4184[0];
        String replace = i2 == -1 ? this.f3985 : String.format(str, Integer.valueOf(i2)).replace(' ', this.f3982);
        int i3 = m4184[1];
        String replace2 = i3 == -1 ? this.f3985 : String.format(str2, Integer.valueOf(i3)).replace(' ', this.f3982);
        this.f3976.setText(replace);
        this.f3971.setText(replace);
        this.f3976.setTextColor(this.f3988);
        this.f3972.setText(replace2);
        this.f3973.setText(replace2);
        this.f3972.setTextColor(this.f3988);
        if (this.f3984.booleanValue()) {
            return;
        }
        m4177(m4184[2]);
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void m4173(int i2) {
        if (i2 == 60) {
            i2 = 0;
        }
        String format = String.format(Locale.getDefault(), TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(i2));
        ji.m6302(this.f3989, format);
        this.f3972.setText(format);
        this.f3973.setText(format);
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final void m4174(int i2) {
        RadialPickerLayout radialPickerLayout = this.f3989;
        if (radialPickerLayout.f1986) {
            return;
        }
        radialPickerLayout.f1981 = false;
        radialPickerLayout.f1983.setVisibility(0);
        if (i2 == -1 || m4185(i2)) {
            this.f3979 = true;
            this.f3977.setEnabled(false);
            m4172(false);
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m4175(int i2, boolean z, boolean z2, boolean z3) {
        TextView textView;
        RadialPickerLayout radialPickerLayout = this.f3989;
        x02 x02Var = radialPickerLayout.f1991;
        y02 y02Var = radialPickerLayout.f1990;
        x02 x02Var2 = radialPickerLayout.O;
        y02 y02Var2 = radialPickerLayout.f1993;
        if (i2 == 0 || i2 == 1) {
            int currentItemShowing = radialPickerLayout.getCurrentItemShowing();
            radialPickerLayout.f1987 = i2;
            if (!z || i2 == currentItemShowing) {
                int i3 = i2 == 0 ? 255 : 0;
                int i4 = i2 != 1 ? 0 : 255;
                float f = i3;
                qk0.m8596(f, y02Var2);
                qk0.m8596(f, x02Var2);
                float f2 = i4;
                qk0.m8596(f2, y02Var);
                qk0.m8596(f2, x02Var);
            } else {
                yq1[] yq1VarArr = new yq1[4];
                if (i2 == 1) {
                    yq1VarArr[0] = y02Var2.getDisappearAnimator();
                    yq1VarArr[1] = x02Var2.getDisappearAnimator();
                    yq1VarArr[2] = y02Var.getReappearAnimator();
                    yq1VarArr[3] = x02Var.getReappearAnimator();
                } else if (i2 == 0) {
                    yq1VarArr[0] = y02Var2.getReappearAnimator();
                    yq1VarArr[1] = x02Var2.getReappearAnimator();
                    yq1VarArr[2] = y02Var.getDisappearAnimator();
                    yq1VarArr[3] = x02Var.getDisappearAnimator();
                }
                g7 g7Var = radialPickerLayout.f1997;
                if (g7Var != null && g7Var.mo3342()) {
                    radialPickerLayout.f1997.mo3344();
                }
                g7 g7Var2 = new g7();
                radialPickerLayout.f1997 = g7Var2;
                g7Var2.f5968 = true;
                yy m5494 = g7Var2.m5494(yq1VarArr[0]);
                for (int i5 = 1; i5 < 4; i5++) {
                    yq1 yq1Var = yq1VarArr[i5];
                    g7 g7Var3 = (g7) m5494.f17018;
                    f7 f7Var = (f7) g7Var3.f5972.get(yq1Var);
                    if (f7Var == null) {
                        f7Var = new f7(yq1Var);
                        g7Var3.f5972.put(yq1Var, f7Var);
                        g7Var3.f5971.add(f7Var);
                    }
                    f7Var.m5325(new d7((f7) m5494.f17017));
                }
                radialPickerLayout.f1997.mo3346();
            }
        }
        RadialPickerLayout radialPickerLayout2 = this.f3989;
        if (i2 == 0) {
            int hours = radialPickerLayout2.getHours();
            if (!this.f3984.booleanValue()) {
                hours %= 12;
            }
            this.f3989.setContentDescription(this.f3998 + ": " + hours);
            if (z3) {
                ji.m6302(this.f3989, this.f3999);
            }
            textView = this.f3976;
        } else {
            int minutes = radialPickerLayout2.getMinutes();
            this.f3989.setContentDescription(this.f3997 + ": " + minutes);
            if (z3) {
                ji.m6302(this.f3989, this.f4002);
            }
            textView = this.f3972;
        }
        int i6 = i2 == 0 ? this.f3987 : this.f3988;
        int i7 = i2 == 1 ? this.f3987 : this.f3988;
        this.f3976.setTextColor(i6);
        this.f3972.setTextColor(i7);
        yq1 m6266 = ji.m6266(0.85f, 1.1f, textView);
        if (z2) {
            m6266.f8207 = 300L;
        }
        m6266.m6477(false);
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m4176(int i2, boolean z) {
        String str;
        if (this.f3984.booleanValue()) {
            str = TimeModel.ZERO_LEADING_NUMBER_FORMAT;
        } else {
            i2 %= 12;
            str = TimeModel.NUMBER_FORMAT;
            if (i2 == 0) {
                i2 = 12;
            }
        }
        String format = String.format(str, Integer.valueOf(i2));
        this.f3976.setText(format);
        this.f3971.setText(format);
        if (z) {
            ji.m6302(this.f3989, format);
        }
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final void m4177(int i2) {
        View view;
        String str;
        TextView textView = this.f3994;
        if (i2 == 0) {
            textView.setText(this.f3992);
            ji.m6302(this.f3989, this.f3992);
            view = this.f3995;
            str = this.f3992;
        } else {
            if (i2 != 1) {
                textView.setText(this.f3985);
                return;
            }
            textView.setText(this.f3993);
            ji.m6302(this.f3989, this.f3993);
            view = this.f3995;
            str = this.f3993;
        }
        view.setContentDescription(str);
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final void m4178() {
        this.f3975.m10216();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m4179(boolean z) {
        this.f3979 = false;
        if (!this.f3980.isEmpty()) {
            int[] m4184 = m4184(null);
            RadialPickerLayout radialPickerLayout = this.f3989;
            int i2 = m4184[0];
            int i3 = m4184[1];
            radialPickerLayout.m2698(0, i2);
            radialPickerLayout.m2698(1, i3);
            if (!this.f3984.booleanValue()) {
                this.f3989.setAmOrPm(m4184[2]);
            }
            this.f3980.clear();
        }
        if (z) {
            m4172(false);
            RadialPickerLayout radialPickerLayout2 = this.f3989;
            boolean z2 = radialPickerLayout2.f1986;
            radialPickerLayout2.f1981 = true;
            radialPickerLayout2.f1983.setVisibility(4);
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final int m4180(int i2) {
        if (this.f4004 == -1 || this.f4003 == -1) {
            KeyCharacterMap load = KeyCharacterMap.load(-1);
            Locale locale = getResources().getConfiguration().locale;
            String lowerCase = this.f3992.toLowerCase(locale);
            String lowerCase2 = this.f3993.toLowerCase(locale);
            int i3 = 0;
            while (true) {
                if (i3 >= Math.min(lowerCase.length(), lowerCase2.length())) {
                    break;
                }
                char charAt = lowerCase.charAt(i3);
                char charAt2 = lowerCase2.charAt(i3);
                if (charAt != charAt2) {
                    KeyEvent[] events = load.getEvents(new char[]{charAt, charAt2});
                    if (events != null && events.length == 4) {
                        this.f4004 = events[0].getKeyCode();
                        this.f4003 = events[2].getKeyCode();
                    }
                } else {
                    i3++;
                }
            }
        }
        if (i2 == 0) {
            return this.f4004;
        }
        if (i2 == 1) {
            return this.f4003;
        }
        return -1;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int m4181() {
        int intValue = ((Integer) this.f3980.remove(r0.size() - 1)).intValue();
        if (!m4182()) {
            this.f3977.setEnabled(false);
        }
        return intValue;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final boolean m4182() {
        int i2;
        if (this.f3984.booleanValue()) {
            int[] m4184 = m4184(null);
            if (m4184[0] >= 0 && (i2 = m4184[1]) >= 0 && i2 < 60) {
                return true;
            }
        } else if (this.f3980.contains(Integer.valueOf(m4180(0))) || this.f3980.contains(Integer.valueOf(m4180(1)))) {
            return true;
        }
        return false;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void m4183(int i2, int i3, boolean z) {
        if (i2 == 0) {
            m4176(i3, false);
            String format = String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i3));
            if (this.O && z) {
                m4175(1, true, true, false);
                format = format + ". " + this.f4002;
            } else {
                this.f3989.setContentDescription(this.f3998 + ": " + i3);
            }
            ji.m6302(this.f3989, format);
            return;
        }
        if (i2 == 1) {
            m4173(i3);
            this.f3989.setContentDescription(this.f3997 + ": " + i3);
            return;
        }
        if (i2 == 2) {
            m4177(i3);
        } else if (i2 == 3) {
            if (!m4182()) {
                this.f3980.clear();
            }
            m4179(true);
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final int[] m4184(Boolean[] boolArr) {
        int i2;
        int i3;
        int i4 = -1;
        if (this.f3984.booleanValue() || !m4182()) {
            i2 = -1;
            i3 = 1;
        } else {
            int intValue = ((Integer) vs1.m9742(1, this.f3980)).intValue();
            i2 = intValue == m4180(0) ? 0 : intValue == m4180(1) ? 1 : -1;
            i3 = 2;
        }
        int i5 = -1;
        for (int i6 = i3; i6 <= this.f3980.size(); i6++) {
            int m4171 = m4171(((Integer) vs1.m9742(i6, this.f3980)).intValue());
            if (i6 == i3) {
                i5 = m4171;
            } else if (i6 == i3 + 1) {
                int i7 = (m4171 * 10) + i5;
                if (boolArr != null && m4171 == 0) {
                    boolArr[1] = Boolean.TRUE;
                }
                i5 = i7;
            } else if (i6 == i3 + 2) {
                i4 = m4171;
            } else if (i6 == i3 + 3) {
                int i8 = (m4171 * 10) + i4;
                if (boolArr != null && m4171 == 0) {
                    boolArr[0] = Boolean.TRUE;
                }
                i4 = i8;
            }
        }
        return new int[]{i4, i5, i2};
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean m4185(int i2) {
        boolean z = false;
        if ((!this.f3984.booleanValue() || this.f3980.size() != 4) && (this.f3984.booleanValue() || !m4182())) {
            this.f3980.add(Integer.valueOf(i2));
            b12 b12Var = this.f3978;
            Iterator it = this.f3980.iterator();
            while (true) {
                if (it.hasNext()) {
                    int intValue = ((Integer) it.next()).intValue();
                    ArrayList arrayList = b12Var.f2951;
                    if (arrayList != null) {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            b12 b12Var2 = (b12) it2.next();
                            int i3 = 0;
                            while (true) {
                                int[] iArr = b12Var2.f2952;
                                if (i3 < iArr.length) {
                                    if (iArr[i3] == intValue) {
                                        b12Var = b12Var2;
                                        break;
                                    }
                                    i3++;
                                }
                            }
                        }
                    }
                    b12Var = null;
                    if (b12Var == null) {
                        m4181();
                        break;
                    }
                } else {
                    ji.m6302(this.f3989, String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(m4171(i2))));
                    z = true;
                    if (m4182()) {
                        if (!this.f3984.booleanValue() && this.f3980.size() <= 3) {
                            ArrayList arrayList2 = this.f3980;
                            arrayList2.add(arrayList2.size() - 1, 7);
                            ArrayList arrayList3 = this.f3980;
                            arrayList3.add(arrayList3.size() - 1, 7);
                        }
                        this.f3977.setEnabled(true);
                    }
                }
            }
        }
        return z;
    }
}
