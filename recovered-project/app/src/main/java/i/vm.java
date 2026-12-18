package i;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.format.DateUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.codetroopers.betterpickers.calendardatepicker.AccessibleDateAnimator;
import com.codetroopers.betterpickers.calendardatepicker.MonthAdapter$CalendarDay;
import com.codetroopers.betterpickers.calendardatepicker.SimpleDayPickerView;
import com.turbr00t.idm.R;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class vm extends androidx.fragment.app.g implements View.OnClickListener, rm {
    public MonthAdapter$CalendarDay O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public LinearLayout f15324;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public TextView f15325;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public LinearLayout f15326;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Calendar f15327;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public um f15328;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public AccessibleDateAnimator f15329;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final HashSet f15330;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public int f15331;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public int f15332;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public int f15333;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public String f15334;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public String f15335;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public ys0 f15336;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public boolean f15337;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public String f15338;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public String f15339;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public SimpleDayPickerView f15340;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public ke3 f15341;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public TextView f15342;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public MonthAdapter$CalendarDay f15343;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public SparseArray f15344;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public int f15345;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public int f15346;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public TextView f15347;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public TextView f15348;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public String f15349;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public boolean f15350;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public static final MonthAdapter$CalendarDay f15321 = new MonthAdapter$CalendarDay(1900, 0, 1);

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public static final MonthAdapter$CalendarDay f15322 = new MonthAdapter$CalendarDay(2100, 11, 31);

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public static final SimpleDateFormat f15320 = new SimpleDateFormat("yyyy", Locale.getDefault());

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public static final SimpleDateFormat f15323 = new SimpleDateFormat("dd", Locale.getDefault());

    public vm() {
        Calendar calendar = Calendar.getInstance();
        this.f15327 = calendar;
        this.f15330 = new HashSet();
        this.f15345 = -1;
        this.f15346 = calendar.getFirstDayOfWeek();
        this.f15343 = f15321;
        this.O = f15322;
        this.f15337 = true;
        this.f15350 = false;
        this.f15332 = R.style.BetterPickersRadialTimePickerDialog_PrimaryColor;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2;
        m9722();
        if (view.getId() == R.id.date_picker_year) {
            i2 = 1;
        } else if (view.getId() != R.id.date_picker_month_and_day) {
            return;
        } else {
            i2 = 0;
        }
        m9723(i2);
    }

    @Override // androidx.fragment.app.g, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getActivity().getWindow().setSoftInputMode(3);
        if (bundle != null) {
            int i2 = bundle.getInt("year");
            Calendar calendar = this.f15327;
            calendar.set(1, i2);
            calendar.set(2, bundle.getInt("month"));
            calendar.set(5, bundle.getInt("day"));
        }
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [com.codetroopers.betterpickers.calendardatepicker.SimpleDayPickerView, com.codetroopers.betterpickers.calendardatepicker.DayPickerView, android.widget.ListView] */
    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2;
        int i3;
        int i4;
        int i5 = 1;
        if (getShowsDialog()) {
            getDialog().getWindow().requestFeature(1);
        }
        View inflate = layoutInflater.inflate(R.layout.calendar_date_picker_dialog, (ViewGroup) null);
        this.f15324 = (LinearLayout) inflate.findViewById(R.id.day_picker_selected_date_layout);
        this.f15325 = (TextView) inflate.findViewById(R.id.date_picker_header);
        LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R.id.date_picker_month_and_day);
        this.f15326 = linearLayout;
        linearLayout.setOnClickListener(this);
        this.f15347 = (TextView) inflate.findViewById(R.id.date_picker_month);
        this.f15348 = (TextView) inflate.findViewById(R.id.date_picker_day);
        TextView textView = (TextView) inflate.findViewById(R.id.date_picker_year);
        this.f15342 = textView;
        textView.setOnClickListener(this);
        int i6 = 0;
        if (bundle != null) {
            this.f15346 = bundle.getInt("week_start");
            this.f15343 = new MonthAdapter$CalendarDay(bundle.getLong("date_start"));
            this.O = new MonthAdapter$CalendarDay(bundle.getLong("date_end"));
            i2 = bundle.getInt("current_view");
            i4 = bundle.getInt("list_position");
            i3 = bundle.getInt("list_position_offset");
            this.f15332 = bundle.getInt("theme");
            this.f15344 = bundle.getSparseParcelableArray("disabled_days");
        } else {
            i2 = 0;
            i3 = 0;
            i4 = -1;
        }
        FragmentActivity activity = getActivity();
        ?? listView = new ListView(activity);
        listView.f1813 = 1.0f;
        listView.f1816 = new MonthAdapter$CalendarDay();
        listView.f1810 = new MonthAdapter$CalendarDay();
        listView.f1811 = 0;
        listView.f1812 = 0;
        listView.f1817 = new b10(listView);
        listView.m2669();
        listView.setController(this);
        this.f15340 = listView;
        this.f15341 = new ke3(activity, this);
        Resources resources = getResources();
        TypedArray obtainStyledAttributes = getActivity().obtainStyledAttributes(this.f15332, e02.f4770);
        this.f15334 = resources.getString(R.string.day_picker_description);
        this.f15335 = resources.getString(R.string.select_day);
        this.f15338 = resources.getString(R.string.year_picker_description);
        this.f15339 = resources.getString(R.string.select_year);
        this.f15333 = obtainStyledAttributes.getColor(0, getResources().getColor(R.color.bpBlue));
        this.f15331 = obtainStyledAttributes.getColor(8, getResources().getColor(R.color.numbers_text_color));
        AccessibleDateAnimator accessibleDateAnimator = (AccessibleDateAnimator) inflate.findViewById(R.id.animator);
        this.f15329 = accessibleDateAnimator;
        accessibleDateAnimator.addView(this.f15340);
        this.f15329.addView(this.f15341);
        this.f15329.setDateMillis(this.f15327.getTimeInMillis());
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(300L);
        this.f15329.setInAnimation(alphaAnimation);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation2.setDuration(300L);
        this.f15329.setOutAnimation(alphaAnimation2);
        Button button = (Button) inflate.findViewById(R.id.done_button);
        button.setTextColor(this.f15333);
        button.setOnClickListener(new sm(this, i6));
        Button button2 = (Button) inflate.findViewById(R.id.cancel_button);
        button2.setTextColor(this.f15333);
        button2.setOnClickListener(new sm(this, i5));
        Button button3 = (Button) inflate.findViewById(R.id.reset_button);
        if (!this.f15350 || TextUtils.isEmpty(this.f15349)) {
            button3.setVisibility(8);
        } else {
            button3.setVisibility(0);
            button3.setText(this.f15349);
            button3.setTextColor(this.f15333);
            button3.setOnClickListener(new sm(this, 2));
        }
        m9724(false);
        m9723(i2);
        if (i4 != -1) {
            if (i2 == 0) {
                SimpleDayPickerView simpleDayPickerView = this.f15340;
                simpleDayPickerView.clearFocus();
                simpleDayPickerView.post(new b10(simpleDayPickerView, i4));
                simpleDayPickerView.onScrollStateChanged(simpleDayPickerView, 0);
            } else if (i2 == 1) {
                ke3 ke3Var = this.f15341;
                ke3Var.getClass();
                ke3Var.post(new je3(ke3Var, i4, i3));
            }
        }
        this.f15336 = new ys0(activity);
        int color = obtainStyledAttributes.getColor(6, getResources().getColor(R.color.bpWhite));
        int color2 = obtainStyledAttributes.getColor(7, getResources().getColor(R.color.circle_background));
        int color3 = obtainStyledAttributes.getColor(5, getResources().getColor(R.color.bpWhite));
        this.f15340.setTheme(obtainStyledAttributes);
        this.f15341.setTheme(obtainStyledAttributes);
        this.f15324.setBackgroundColor(color);
        this.f15342.setBackgroundColor(color);
        this.f15326.setBackgroundColor(color);
        inflate.setBackgroundColor(color2);
        TextView textView2 = this.f15325;
        if (textView2 != null) {
            textView2.setBackgroundColor(color3);
        }
        this.f15341.setBackgroundColor(color2);
        this.f15340.setBackgroundColor(color2);
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ys0 ys0Var = this.f15336;
        ys0Var.f16965 = null;
        ys0Var.f16964.getContentResolver().unregisterContentObserver(ys0Var.f16963);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f15336.m10217();
    }

    @Override // androidx.fragment.app.g, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        int i2;
        super.onSaveInstanceState(bundle);
        Calendar calendar = this.f15327;
        bundle.putInt("year", calendar.get(1));
        bundle.putInt("month", calendar.get(2));
        bundle.putInt("day", calendar.get(5));
        bundle.putInt("week_start", this.f15346);
        MonthAdapter$CalendarDay monthAdapter$CalendarDay = this.f15343;
        if (monthAdapter$CalendarDay.f1823 == null) {
            Calendar calendar2 = Calendar.getInstance();
            monthAdapter$CalendarDay.f1823 = calendar2;
            calendar2.set(monthAdapter$CalendarDay.f1820, monthAdapter$CalendarDay.f1821, monthAdapter$CalendarDay.f1822, 0, 0, 0);
        }
        bundle.putLong("date_start", monthAdapter$CalendarDay.f1823.getTimeInMillis());
        MonthAdapter$CalendarDay monthAdapter$CalendarDay2 = this.O;
        if (monthAdapter$CalendarDay2.f1823 == null) {
            Calendar calendar3 = Calendar.getInstance();
            monthAdapter$CalendarDay2.f1823 = calendar3;
            calendar3.set(monthAdapter$CalendarDay2.f1820, monthAdapter$CalendarDay2.f1821, monthAdapter$CalendarDay2.f1822, 0, 0, 0);
        }
        bundle.putLong("date_end", monthAdapter$CalendarDay2.f1823.getTimeInMillis());
        bundle.putInt("current_view", this.f15345);
        bundle.putInt("theme", this.f15332);
        int i3 = this.f15345;
        if (i3 == 0) {
            i2 = this.f15340.getMostVisiblePosition();
        } else if (i3 == 1) {
            i2 = this.f15341.getFirstVisiblePosition();
            bundle.putInt("list_position_offset", this.f15341.getFirstPositionOffset());
        } else {
            i2 = -1;
        }
        bundle.putInt("list_position", i2);
        bundle.putSparseParcelableArray("disabled_days", this.f15344);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m9721(int i2, int i3, int i4) {
        Calendar calendar = this.f15327;
        calendar.set(1, i2);
        calendar.set(2, i3);
        calendar.set(5, i4);
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m9722() {
        this.f15336.m10216();
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m9723(int i2) {
        AccessibleDateAnimator accessibleDateAnimator;
        String str;
        long timeInMillis = this.f15327.getTimeInMillis();
        if (i2 == 0) {
            yq1 m6266 = ji.m6266(0.9f, 1.05f, this.f15326);
            if (this.f15337) {
                m6266.f8207 = 500L;
                this.f15337 = false;
            }
            this.f15340.mo2671();
            if (this.f15345 != i2) {
                this.f15326.setSelected(true);
                this.f15342.setSelected(false);
                this.f15348.setTextColor(this.f15333);
                this.f15347.setTextColor(this.f15333);
                this.f15342.setTextColor(this.f15331);
                this.f15329.setDisplayedChild(0);
                this.f15345 = i2;
            }
            m6266.m6477(false);
            String formatDateTime = DateUtils.formatDateTime(getActivity(), timeInMillis, 16);
            this.f15329.setContentDescription(this.f15334 + ": " + formatDateTime);
            accessibleDateAnimator = this.f15329;
            str = this.f15335;
        } else {
            if (i2 != 1) {
                return;
            }
            yq1 m62662 = ji.m6266(0.85f, 1.1f, this.f15342);
            if (this.f15337) {
                m62662.f8207 = 500L;
                this.f15337 = false;
            }
            this.f15341.mo2671();
            if (this.f15345 != i2) {
                this.f15326.setSelected(false);
                this.f15342.setSelected(true);
                this.f15348.setTextColor(this.f15331);
                this.f15347.setTextColor(this.f15331);
                this.f15342.setTextColor(this.f15333);
                this.f15329.setDisplayedChild(1);
                this.f15345 = i2;
            }
            m62662.m6477(false);
            String format = f15320.format(Long.valueOf(timeInMillis));
            this.f15329.setContentDescription(this.f15338 + ": " + ((Object) format));
            accessibleDateAnimator = this.f15329;
            str = this.f15339;
        }
        ji.m6302(accessibleDateAnimator, str);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m9724(boolean z) {
        TextView textView = this.f15325;
        Calendar calendar = this.f15327;
        if (textView != null) {
            textView.setText(calendar.getDisplayName(7, 2, getResources().getConfiguration().locale).toUpperCase(getResources().getConfiguration().locale));
        }
        this.f15347.setText(calendar.getDisplayName(2, 1, getResources().getConfiguration().locale).toUpperCase(getResources().getConfiguration().locale));
        this.f15348.setText(f15323.format(calendar.getTime()));
        this.f15342.setText(f15320.format(calendar.getTime()));
        long timeInMillis = calendar.getTimeInMillis();
        this.f15329.setDateMillis(timeInMillis);
        this.f15326.setContentDescription(DateUtils.formatDateTime(getActivity(), timeInMillis, 24));
        if (z) {
            ji.m6302(this.f15329, DateUtils.formatDateTime(getActivity(), timeInMillis, 20));
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.codetroopers.betterpickers.calendardatepicker.MonthAdapter$CalendarDay, java.lang.Object] */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final MonthAdapter$CalendarDay m9725() {
        ?? obj = new Object();
        Calendar calendar = this.f15327;
        obj.f1820 = calendar.get(1);
        obj.f1821 = calendar.get(2);
        obj.f1822 = calendar.get(5);
        return obj;
    }
}
