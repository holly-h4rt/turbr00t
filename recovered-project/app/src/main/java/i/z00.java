package i;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import com.codetroopers.betterpickers.datepicker.DatePicker;
import com.codetroopers.betterpickers.expirationpicker.ExpirationPicker;
import com.google.android.material.timepicker.TimeModel;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class z00 extends PagerAdapter {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final LayoutInflater f17057;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f17058;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ LinearLayout f17059;

    public /* synthetic */ z00(LinearLayout linearLayout, LayoutInflater layoutInflater, int i2) {
        this.f17058 = i2;
        this.f17059 = linearLayout;
        this.f17057 = layoutInflater;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup viewGroup, int i2, Object obj) {
        viewGroup.removeView((View) obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.f17058 != 0 ? 2 : 3;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup viewGroup, int i2) {
        View view;
        int i3 = this.f17058;
        LinearLayout linearLayout = this.f17059;
        LayoutInflater layoutInflater = this.f17057;
        if (i3 != 0) {
            ExpirationPicker expirationPicker = (ExpirationPicker) linearLayout;
            Button[] buttonArr = expirationPicker.f1881;
            Button[] buttonArr2 = expirationPicker.f1880;
            Context context = expirationPicker.f1899;
            context.getResources();
            if (i2 == 0) {
                ExpirationPicker.f1878 = i2;
                view = layoutInflater.inflate(R.layout.keyboard_text, (ViewGroup) null);
                View findViewById = view.findViewById(R.id.first);
                View findViewById2 = view.findViewById(R.id.second);
                View findViewById3 = view.findViewById(R.id.third);
                View findViewById4 = view.findViewById(R.id.fourth);
                buttonArr2[0] = (Button) findViewById.findViewById(R.id.key_left);
                buttonArr2[1] = (Button) findViewById.findViewById(R.id.key_middle);
                buttonArr2[2] = (Button) findViewById.findViewById(R.id.key_right);
                buttonArr2[3] = (Button) findViewById2.findViewById(R.id.key_left);
                buttonArr2[4] = (Button) findViewById2.findViewById(R.id.key_middle);
                buttonArr2[5] = (Button) findViewById2.findViewById(R.id.key_right);
                buttonArr2[6] = (Button) findViewById3.findViewById(R.id.key_left);
                buttonArr2[7] = (Button) findViewById3.findViewById(R.id.key_middle);
                buttonArr2[8] = (Button) findViewById3.findViewById(R.id.key_right);
                buttonArr2[9] = (Button) findViewById4.findViewById(R.id.key_left);
                buttonArr2[10] = (Button) findViewById4.findViewById(R.id.key_middle);
                buttonArr2[11] = (Button) findViewById4.findViewById(R.id.key_right);
                int i4 = 0;
                for (int i5 = 12; i4 < i5; i5 = 12) {
                    buttonArr2[i4].setOnClickListener(expirationPicker);
                    int i6 = i4 + 1;
                    buttonArr2[i4].setText(String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(i6)));
                    buttonArr2[i4].setTextColor(expirationPicker.f1897);
                    buttonArr2[i4].setBackgroundResource(expirationPicker.f1889);
                    buttonArr2[i4].setTag(R.id.date_keyboard, "month");
                    buttonArr2[i4].setTag(R.id.date_month_int, Integer.valueOf(i6));
                    i4 = i6;
                }
            } else if (i2 == 1) {
                ExpirationPicker.f1877 = i2;
                view = layoutInflater.inflate(R.layout.keyboard, (ViewGroup) null);
                View findViewById5 = view.findViewById(R.id.first);
                View findViewById6 = view.findViewById(R.id.second);
                View findViewById7 = view.findViewById(R.id.third);
                View findViewById8 = view.findViewById(R.id.fourth);
                buttonArr[1] = (Button) findViewById5.findViewById(R.id.key_left);
                buttonArr[2] = (Button) findViewById5.findViewById(R.id.key_middle);
                buttonArr[3] = (Button) findViewById5.findViewById(R.id.key_right);
                buttonArr[4] = (Button) findViewById6.findViewById(R.id.key_left);
                buttonArr[5] = (Button) findViewById6.findViewById(R.id.key_middle);
                buttonArr[6] = (Button) findViewById6.findViewById(R.id.key_right);
                buttonArr[7] = (Button) findViewById7.findViewById(R.id.key_left);
                buttonArr[8] = (Button) findViewById7.findViewById(R.id.key_middle);
                buttonArr[9] = (Button) findViewById7.findViewById(R.id.key_right);
                Button button = (Button) findViewById8.findViewById(R.id.key_left);
                expirationPicker.f1900 = button;
                button.setTextColor(expirationPicker.f1897);
                expirationPicker.f1900.setBackgroundResource(expirationPicker.f1889);
                buttonArr[0] = (Button) findViewById8.findViewById(R.id.key_middle);
                Button button2 = (Button) findViewById8.findViewById(R.id.key_right);
                expirationPicker.f1901 = button2;
                button2.setTextColor(expirationPicker.f1897);
                expirationPicker.f1901.setBackgroundResource(expirationPicker.f1889);
                int i7 = 0;
                for (int i8 = 10; i7 < i8; i8 = 10) {
                    buttonArr[i7].setOnClickListener(expirationPicker);
                    buttonArr[i7].setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i7)));
                    buttonArr[i7].setTextColor(expirationPicker.f1897);
                    buttonArr[i7].setBackgroundResource(expirationPicker.f1889);
                    buttonArr[i7].setTag(R.id.date_keyboard, "year");
                    buttonArr[i7].setTag(R.id.numbers_key, Integer.valueOf(i7));
                    i7++;
                }
            } else {
                view = new View(context);
            }
            Button button3 = expirationPicker.f1900;
            if (button3 != null) {
                button3.setEnabled(false);
            }
            Button button4 = expirationPicker.f1901;
            if (button4 != null) {
                button4.setEnabled(false);
            }
            expirationPicker.m2682();
            expirationPicker.m2684();
        } else {
            DatePicker datePicker = (DatePicker) linearLayout;
            Button[] buttonArr3 = datePicker.f1852;
            Button[] buttonArr4 = datePicker.f1858;
            Button[] buttonArr5 = datePicker.f1857;
            Context context2 = datePicker.f1844;
            Resources resources = context2.getResources();
            char c = datePicker.f1845[i2];
            if (c == 'M') {
                DatePicker.f1832 = i2;
                view = layoutInflater.inflate(R.layout.keyboard_text_with_header, (ViewGroup) null);
                View findViewById9 = view.findViewById(R.id.first);
                View findViewById10 = view.findViewById(R.id.second);
                View findViewById11 = view.findViewById(R.id.third);
                View findViewById12 = view.findViewById(R.id.fourth);
                ((TextView) view.findViewById(R.id.header)).setText(R.string.month_c);
                buttonArr5[0] = (Button) findViewById9.findViewById(R.id.key_left);
                buttonArr5[1] = (Button) findViewById9.findViewById(R.id.key_middle);
                buttonArr5[2] = (Button) findViewById9.findViewById(R.id.key_right);
                buttonArr5[3] = (Button) findViewById10.findViewById(R.id.key_left);
                buttonArr5[4] = (Button) findViewById10.findViewById(R.id.key_middle);
                buttonArr5[5] = (Button) findViewById10.findViewById(R.id.key_right);
                buttonArr5[6] = (Button) findViewById11.findViewById(R.id.key_left);
                buttonArr5[7] = (Button) findViewById11.findViewById(R.id.key_middle);
                buttonArr5[8] = (Button) findViewById11.findViewById(R.id.key_right);
                buttonArr5[9] = (Button) findViewById12.findViewById(R.id.key_left);
                buttonArr5[10] = (Button) findViewById12.findViewById(R.id.key_middle);
                buttonArr5[11] = (Button) findViewById12.findViewById(R.id.key_right);
                for (int i9 = 0; i9 < 12; i9++) {
                    buttonArr5[i9].setOnClickListener(datePicker);
                    buttonArr5[i9].setText(datePicker.f1847[i9]);
                    buttonArr5[i9].setTextColor(datePicker.f1843);
                    buttonArr5[i9].setBackgroundResource(datePicker.f1841);
                    buttonArr5[i9].setTag(R.id.date_keyboard, "month");
                    buttonArr5[i9].setTag(R.id.date_month_int, Integer.valueOf(i9));
                }
            } else if (c == 'd') {
                DatePicker.f1833 = i2;
                view = layoutInflater.inflate(R.layout.keyboard_right_drawable_with_header, (ViewGroup) null);
                View findViewById13 = view.findViewById(R.id.first);
                View findViewById14 = view.findViewById(R.id.second);
                View findViewById15 = view.findViewById(R.id.third);
                View findViewById16 = view.findViewById(R.id.fourth);
                ((TextView) view.findViewById(R.id.header)).setText(R.string.day_c);
                buttonArr4[1] = (Button) findViewById13.findViewById(R.id.key_left);
                buttonArr4[2] = (Button) findViewById13.findViewById(R.id.key_middle);
                buttonArr4[3] = (Button) findViewById13.findViewById(R.id.key_right);
                buttonArr4[4] = (Button) findViewById14.findViewById(R.id.key_left);
                buttonArr4[5] = (Button) findViewById14.findViewById(R.id.key_middle);
                buttonArr4[6] = (Button) findViewById14.findViewById(R.id.key_right);
                buttonArr4[7] = (Button) findViewById15.findViewById(R.id.key_left);
                buttonArr4[8] = (Button) findViewById15.findViewById(R.id.key_middle);
                buttonArr4[9] = (Button) findViewById15.findViewById(R.id.key_right);
                Button button5 = (Button) findViewById16.findViewById(R.id.key_left);
                datePicker.f1850 = button5;
                button5.setTextColor(datePicker.f1843);
                datePicker.f1850.setBackgroundResource(datePicker.f1841);
                buttonArr4[0] = (Button) findViewById16.findViewById(R.id.key_middle);
                datePicker.f1856 = (ImageButton) findViewById16.findViewById(R.id.key_right);
                int i10 = 0;
                for (int i11 = 10; i10 < i11; i11 = 10) {
                    buttonArr4[i10].setOnClickListener(datePicker);
                    buttonArr4[i10].setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i10)));
                    buttonArr4[i10].setTextColor(datePicker.f1843);
                    buttonArr4[i10].setBackgroundResource(datePicker.f1841);
                    buttonArr4[i10].setTag(R.id.date_keyboard, "date");
                    buttonArr4[i10].setTag(R.id.numbers_key, Integer.valueOf(i10));
                    i10++;
                }
                datePicker.f1856.setImageDrawable(resources.getDrawable(datePicker.f1861));
                datePicker.f1856.setBackgroundResource(datePicker.f1841);
                datePicker.f1856.setOnClickListener(datePicker);
            } else if (c == 'y') {
                DatePicker.f1831 = i2;
                view = layoutInflater.inflate(R.layout.keyboard_with_header, (ViewGroup) null);
                View findViewById17 = view.findViewById(R.id.first);
                View findViewById18 = view.findViewById(R.id.second);
                View findViewById19 = view.findViewById(R.id.third);
                View findViewById20 = view.findViewById(R.id.fourth);
                ((TextView) view.findViewById(R.id.header)).setText(R.string.year_c);
                buttonArr3[1] = (Button) findViewById17.findViewById(R.id.key_left);
                buttonArr3[2] = (Button) findViewById17.findViewById(R.id.key_middle);
                buttonArr3[3] = (Button) findViewById17.findViewById(R.id.key_right);
                buttonArr3[4] = (Button) findViewById18.findViewById(R.id.key_left);
                buttonArr3[5] = (Button) findViewById18.findViewById(R.id.key_middle);
                buttonArr3[6] = (Button) findViewById18.findViewById(R.id.key_right);
                buttonArr3[7] = (Button) findViewById19.findViewById(R.id.key_left);
                buttonArr3[8] = (Button) findViewById19.findViewById(R.id.key_middle);
                buttonArr3[9] = (Button) findViewById19.findViewById(R.id.key_right);
                Button button6 = (Button) findViewById20.findViewById(R.id.key_left);
                datePicker.f1851 = button6;
                button6.setTextColor(datePicker.f1843);
                datePicker.f1851.setBackgroundResource(datePicker.f1841);
                buttonArr3[0] = (Button) findViewById20.findViewById(R.id.key_middle);
                Button button7 = (Button) findViewById20.findViewById(R.id.key_right);
                datePicker.f1855 = button7;
                button7.setTextColor(datePicker.f1843);
                datePicker.f1855.setBackgroundResource(datePicker.f1841);
                for (int i12 = 0; i12 < 10; i12++) {
                    buttonArr3[i12].setOnClickListener(datePicker);
                    buttonArr3[i12].setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i12)));
                    buttonArr3[i12].setTextColor(datePicker.f1843);
                    buttonArr3[i12].setBackgroundResource(datePicker.f1841);
                    buttonArr3[i12].setTag(R.id.date_keyboard, "year");
                    buttonArr3[i12].setTag(R.id.numbers_key, Integer.valueOf(i12));
                }
            } else {
                view = new View(context2);
            }
            datePicker.m2680();
            datePicker.m2678();
            datePicker.m2677();
        }
        viewGroup.addView(view, 0);
        return view;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object obj) {
        if (this.f17058 != 0) {
            if (view != obj) {
                return false;
            }
        } else if (view != obj) {
            return false;
        }
        return true;
    }
}
