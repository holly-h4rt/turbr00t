package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.google.android.material.R;
import com.google.android.material.timepicker.TimeModel;
import i.vt1;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class MonthAdapter extends BaseAdapter {
    private static final int NO_DAY_NUMBER = -1;
    final CalendarConstraints calendarConstraints;
    CalendarStyle calendarStyle;
    final DateSelector<?> dateSelector;
    final DayViewDecorator dayViewDecorator;
    final Month month;
    private Collection<Long> previouslySelectedDates;
    static final int MAXIMUM_WEEKS = UtcDates.getUtcCalendar().getMaximum(4);
    private static final int MAXIMUM_GRID_CELLS = (UtcDates.getUtcCalendar().getMaximum(7) + UtcDates.getUtcCalendar().getMaximum(5)) - 1;

    public MonthAdapter(Month month, DateSelector<?> dateSelector, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator) {
        this.month = month;
        this.dateSelector = dateSelector;
        this.calendarConstraints = calendarConstraints;
        this.dayViewDecorator = dayViewDecorator;
        this.previouslySelectedDates = dateSelector.getSelectedDays();
    }

    private String getDayContentDescription(Context context, long j) {
        return DateStrings.getDayContentDescription(context, j, isToday(j), isStartOfRange(j), isEndOfRange(j));
    }

    private void initializeStyles(Context context) {
        if (this.calendarStyle == null) {
            this.calendarStyle = new CalendarStyle(context);
        }
    }

    private boolean isSelected(long j) {
        Iterator<Long> it = this.dateSelector.getSelectedDays().iterator();
        while (it.hasNext()) {
            if (UtcDates.canonicalYearMonthDay(j) == UtcDates.canonicalYearMonthDay(it.next().longValue())) {
                return true;
            }
        }
        return false;
    }

    private boolean isToday(long j) {
        return UtcDates.getTodayCalendar().getTimeInMillis() == j;
    }

    private void updateSelectedState(TextView textView, long j, int i2) {
        boolean z;
        CalendarItemStyle calendarItemStyle;
        if (textView != null) {
            Context context = textView.getContext();
            String dayContentDescription = getDayContentDescription(context, j);
            textView.setContentDescription(dayContentDescription);
            boolean isValid = this.calendarConstraints.getDateValidator().isValid(j);
            if (isValid) {
                textView.setEnabled(true);
                z = isSelected(j);
                textView.setSelected(z);
                if (z) {
                    calendarItemStyle = this.calendarStyle.selectedDay;
                } else {
                    boolean isToday = isToday(j);
                    CalendarStyle calendarStyle = this.calendarStyle;
                    calendarItemStyle = isToday ? calendarStyle.todayDay : calendarStyle.day;
                }
            } else {
                z = false;
                textView.setEnabled(false);
                calendarItemStyle = this.calendarStyle.invalidDay;
            }
            boolean z2 = z;
            DayViewDecorator dayViewDecorator = this.dayViewDecorator;
            if (dayViewDecorator == null || i2 == -1) {
                calendarItemStyle.styleItem(textView);
                return;
            }
            Month month = this.month;
            int i3 = month.year;
            int i4 = month.month;
            calendarItemStyle.styleItem(textView, dayViewDecorator.getBackgroundColor(context, i3, i4, i2, isValid, z2), this.dayViewDecorator.getTextColor(context, i3, i4, i2, isValid, z2));
            textView.setCompoundDrawables(this.dayViewDecorator.getCompoundDrawableLeft(context, i3, i4, i2, isValid, z2), this.dayViewDecorator.getCompoundDrawableTop(context, i3, i4, i2, isValid, z2), this.dayViewDecorator.getCompoundDrawableRight(context, i3, i4, i2, isValid, z2), this.dayViewDecorator.getCompoundDrawableBottom(context, i3, i4, i2, isValid, z2));
            textView.setContentDescription(this.dayViewDecorator.getContentDescription(context, i3, i4, i2, isValid, z2, dayContentDescription));
        }
    }

    private void updateSelectedStateForDate(MaterialCalendarGridView materialCalendarGridView, long j) {
        if (Month.create(j).equals(this.month)) {
            int dayOfMonth = this.month.getDayOfMonth(j);
            updateSelectedState((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().dayToPosition(dayOfMonth) - materialCalendarGridView.getFirstVisiblePosition()), j, dayOfMonth);
        }
    }

    public int dayToPosition(int i2) {
        return firstPositionInMonth() + (i2 - 1);
    }

    public int findFirstValidDayPosition() {
        return findNextValidDayPosition(firstPositionInMonth() - 1);
    }

    public int findLastValidDayPosition() {
        return findPreviousValidDayPosition(lastPositionInMonth() + 1);
    }

    public int findNearestValidDayPositionInRow(int i2) {
        if (isDayPositionValid(i2)) {
            return i2;
        }
        long itemId = getItemId(i2);
        for (int i3 = 1; i3 < this.month.daysInWeek; i3++) {
            int i4 = i2 + i3;
            if ((i4 < getCount() && getItemId(i4) == itemId && isDayPositionValid(i4)) || ((i4 = i2 - i3) >= 0 && getItemId(i4) == itemId && isDayPositionValid(i4))) {
                return i4;
            }
        }
        return -1;
    }

    public int findNextValidDayPosition(int i2) {
        do {
            i2++;
            if (i2 > lastPositionInMonth()) {
                return -1;
            }
        } while (!isDayPositionValid(i2));
        return i2;
    }

    public int findPreviousValidDayPosition(int i2) {
        for (int i3 = i2 - 1; i3 >= firstPositionInMonth(); i3--) {
            if (isDayPositionValid(i3)) {
                return i3;
            }
        }
        return -1;
    }

    public int firstPositionInMonth() {
        return this.month.daysFromStartOfWeekToFirstOfMonth(this.calendarConstraints.getFirstDayOfWeek());
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return MAXIMUM_GRID_CELLS;
    }

    @Override // android.widget.Adapter
    public Long getItem(int i2) {
        if (i2 < firstPositionInMonth() || i2 > lastPositionInMonth()) {
            return null;
        }
        return Long.valueOf(this.month.getDay(positionToDay(i2)));
    }

    @Override // android.widget.Adapter
    public long getItemId(int i2) {
        return i2 / this.month.daysInWeek;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0062  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TextView getView(int i2, View view, ViewGroup viewGroup) {
        int i3;
        Long item;
        initializeStyles(viewGroup.getContext());
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day, viewGroup, false);
        }
        int firstPositionInMonth = i2 - firstPositionInMonth();
        if (firstPositionInMonth >= 0) {
            Month month = this.month;
            if (firstPositionInMonth < month.daysInMonth) {
                i3 = firstPositionInMonth + 1;
                textView.setTag(month);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, TimeModel.NUMBER_FORMAT, Integer.valueOf(i3)));
                textView.setVisibility(0);
                textView.setEnabled(true);
                item = getItem(i2);
                if (item != null) {
                    updateSelectedState(textView, item.longValue(), i3);
                }
                return textView;
            }
        }
        textView.setVisibility(8);
        textView.setEnabled(false);
        i3 = -1;
        item = getItem(i2);
        if (item != null) {
        }
        return textView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    public boolean isDayPositionValid(int i2) {
        Long item = getItem(i2);
        return item != null && this.calendarConstraints.getDateValidator().isValid(item.longValue());
    }

    public boolean isEndOfRange(long j) {
        Iterator<vt1> it = this.dateSelector.getSelectedRanges().iterator();
        while (it.hasNext()) {
            Object obj = it.next().f15432;
            if (obj != null && ((Long) obj).longValue() == j) {
                return true;
            }
        }
        return false;
    }

    public boolean isFirstInRow(int i2) {
        return i2 % this.month.daysInWeek == 0;
    }

    public boolean isLastInRow(int i2) {
        return (i2 + 1) % this.month.daysInWeek == 0;
    }

    public boolean isStartOfRange(long j) {
        Iterator<vt1> it = this.dateSelector.getSelectedRanges().iterator();
        while (it.hasNext()) {
            Object obj = it.next().f15433;
            if (obj != null && ((Long) obj).longValue() == j) {
                return true;
            }
        }
        return false;
    }

    public int lastPositionInMonth() {
        return (firstPositionInMonth() + this.month.daysInMonth) - 1;
    }

    public int positionToDay(int i2) {
        return (i2 - firstPositionInMonth()) + 1;
    }

    public void updateSelectedStates(MaterialCalendarGridView materialCalendarGridView) {
        Iterator<Long> it = this.previouslySelectedDates.iterator();
        while (it.hasNext()) {
            updateSelectedStateForDate(materialCalendarGridView, it.next().longValue());
        }
        DateSelector<?> dateSelector = this.dateSelector;
        if (dateSelector != null) {
            Iterator<Long> it2 = dateSelector.getSelectedDays().iterator();
            while (it2.hasNext()) {
                updateSelectedStateForDate(materialCalendarGridView, it2.next().longValue());
            }
            this.previouslySelectedDates = this.dateSelector.getSelectedDays();
        }
    }

    public boolean withinMonth(int i2) {
        return i2 >= firstPositionInMonth() && i2 <= lastPositionInMonth();
    }
}
