package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m;
import androidx.recyclerview.widget.y;
import com.google.android.material.R;
import com.google.android.material.datepicker.MaterialCalendar;
import i.i63;
import i.jk;
import i.u53;
import i.v53;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class MonthsPagerAdapter extends m {
    private static final int POSITION_UNSPECIFIED = 0;
    private final CalendarConstraints calendarConstraints;
    private final DateSelector<?> dateSelector;
    private final DayViewDecorator dayViewDecorator;
    private final int itemHeight;
    private int keyboardFocusDirection = 0;
    private final MaterialCalendar.OnDayClickListener onDayClickListener;
    private final MaterialCalendar.OnMonthNavigationListener onMonthNavigationListener;
    private Month visibleMonth;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class ViewHolder extends y {
        final MaterialCalendarGridView monthGrid;
        final TextView monthTitle;

        public ViewHolder(LinearLayout linearLayout, boolean z) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(R.id.month_title);
            this.monthTitle = textView;
            u53 u53Var = i63.f7043;
            new v53(com.turbr00t.idm.R.id.tag_accessibility_heading, Boolean.class, 0, 28, 3).m3967(textView, Boolean.TRUE);
            this.monthGrid = (MaterialCalendarGridView) linearLayout.findViewById(R.id.month_grid);
            if (z) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    public MonthsPagerAdapter(Context context, DateSelector<?> dateSelector, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator, MaterialCalendar.OnDayClickListener onDayClickListener, MaterialCalendar.OnMonthNavigationListener onMonthNavigationListener) {
        Month start = calendarConstraints.getStart();
        Month end = calendarConstraints.getEnd();
        Month openAt = calendarConstraints.getOpenAt();
        if (start.compareTo(openAt) > 0) {
            jk.m6316("firstPage cannot be after currentPage");
            throw null;
        }
        if (openAt.compareTo(end) > 0) {
            jk.m6316("currentPage cannot be after lastPage");
            throw null;
        }
        this.itemHeight = (MaterialCalendar.getDayHeight(context) * MonthAdapter.MAXIMUM_WEEKS) + (MaterialDatePicker.isFullscreen(context) ? MaterialCalendar.getDayHeight(context) : 0);
        this.calendarConstraints = calendarConstraints;
        this.dateSelector = dateSelector;
        this.dayViewDecorator = dayViewDecorator;
        this.onDayClickListener = onDayClickListener;
        this.onMonthNavigationListener = onMonthNavigationListener;
        this.visibleMonth = openAt;
        setHasStableIds(true);
    }

    private int getInitialDayPositionForDirection(MonthAdapter monthAdapter, int i2) {
        if (i2 == 1) {
            int findLastValidDayPosition = monthAdapter.findLastValidDayPosition();
            return findLastValidDayPosition == -1 ? monthAdapter.lastPositionInMonth() : findLastValidDayPosition;
        }
        int findFirstValidDayPosition = monthAdapter.findFirstValidDayPosition();
        return findFirstValidDayPosition == -1 ? monthAdapter.firstPositionInMonth() : findFirstValidDayPosition;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$setInitialKeyboardFocus$0(MaterialCalendarGridView materialCalendarGridView, int i2) {
        if (!materialCalendarGridView.hasFocus() || i2 == 0) {
            return;
        }
        materialCalendarGridView.setSelection(getInitialDayPositionForDirection(materialCalendarGridView.getAdapter(), i2));
    }

    private void setInitialKeyboardFocus(final MaterialCalendarGridView materialCalendarGridView) {
        final int i2 = this.keyboardFocusDirection;
        this.keyboardFocusDirection = 0;
        materialCalendarGridView.post(new Runnable() { // from class: com.google.android.material.datepicker.d
            @Override // java.lang.Runnable
            public final void run() {
                MonthsPagerAdapter.this.lambda$setInitialKeyboardFocus$0(materialCalendarGridView, i2);
            }
        });
    }

    @Override // androidx.recyclerview.widget.m
    public int getItemCount() {
        return this.calendarConstraints.getMonthSpan();
    }

    @Override // androidx.recyclerview.widget.m
    public long getItemId(int i2) {
        return this.calendarConstraints.getStart().monthsLater(i2).getStableId();
    }

    public Month getPageMonth(int i2) {
        return this.calendarConstraints.getStart().monthsLater(i2);
    }

    public CharSequence getPageTitle(int i2) {
        return getPageMonth(i2).getLongName();
    }

    public int getPosition(Month month) {
        return this.calendarConstraints.getStart().monthsUntil(month);
    }

    @Override // androidx.recyclerview.widget.m
    public void onBindViewHolder(ViewHolder viewHolder, int i2) {
        int i3;
        Month monthsLater = this.calendarConstraints.getStart().monthsLater(i2);
        viewHolder.monthTitle.setText(monthsLater.getLongName());
        final MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) viewHolder.monthGrid.findViewById(R.id.month_grid);
        if (materialCalendarGridView.getAdapter() == null || !monthsLater.equals(materialCalendarGridView.getAdapter().month)) {
            MonthAdapter monthAdapter = new MonthAdapter(monthsLater, this.dateSelector, this.calendarConstraints, this.dayViewDecorator);
            materialCalendarGridView.setNumColumns(monthsLater.daysInWeek);
            materialCalendarGridView.setAdapter((ListAdapter) monthAdapter);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter().updateSelectedStates(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.google.android.material.datepicker.MonthsPagerAdapter.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i4, long j) {
                if (materialCalendarGridView.getAdapter().withinMonth(i4)) {
                    MonthsPagerAdapter.this.onDayClickListener.onDayClick(materialCalendarGridView.getAdapter().getItem(i4).longValue());
                }
            }
        });
        materialCalendarGridView.setOnMonthNavigationListener(this.onMonthNavigationListener);
        boolean isFullscreen = MaterialDatePicker.isFullscreen(viewHolder.itemView.getContext());
        if (isFullscreen || monthsLater.equals(this.visibleMonth)) {
            materialCalendarGridView.setFocusable(true);
            i3 = 131072;
        } else {
            materialCalendarGridView.setFocusable(false);
            i3 = 393216;
        }
        materialCalendarGridView.setDescendantFocusability(i3);
        if (isFullscreen || !monthsLater.equals(this.visibleMonth)) {
            return;
        }
        setInitialKeyboardFocus(materialCalendarGridView);
    }

    @Override // androidx.recyclerview.widget.m
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!MaterialDatePicker.isFullscreen(viewGroup.getContext())) {
            return new ViewHolder(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.LayoutParams(-1, this.itemHeight));
        return new ViewHolder(linearLayout, true);
    }

    public void setKeyboardFocusDirection(int i2) {
        this.keyboardFocusDirection = i2;
    }

    public void setVisibleMonth(Month month) {
        if (month == null || month.equals(this.visibleMonth)) {
            return;
        }
        int position = getPosition(this.visibleMonth);
        this.visibleMonth = month;
        int position2 = getPosition(month);
        notifyItemChanged(position);
        notifyItemChanged(position2);
    }
}
