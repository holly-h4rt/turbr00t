package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import com.google.android.material.R;
import com.google.android.material.datepicker.MaterialCalendar;
import com.google.android.material.focus.FocusRingDrawable;
import com.google.android.material.internal.ViewUtils;
import i.f1;
import i.i63;
import i.vt1;
import i.y0;
import java.util.Calendar;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class MaterialCalendarGridView extends GridView {
    private final Calendar dayCompute;
    private final boolean nestedScrollable;
    private MaterialCalendar.OnMonthNavigationListener onMonthNavigationListener;

    public MaterialCalendarGridView(Context context) {
        this(context, null);
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.dayCompute = UtcDates.getUtcCalendar();
        if (MaterialDatePicker.isFullscreen(getContext())) {
            setNextFocusLeftId(R.id.cancel_button);
            setNextFocusRightId(R.id.confirm_button);
        }
        this.nestedScrollable = MaterialDatePicker.isNestedScrollable(getContext());
        i63.m6030(this, new y0() { // from class: com.google.android.material.datepicker.MaterialCalendarGridView.1
            @Override // i.y0
            public void onInitializeAccessibilityNodeInfo(View view, f1 f1Var) {
                super.onInitializeAccessibilityNodeInfo(view, f1Var);
                f1Var.f5306.setCollectionInfo(null);
            }
        });
    }

    private void ensureFocusRingSelector(MonthAdapter monthAdapter) {
        Drawable selector = getSelector();
        if (selector instanceof FocusRingDrawable) {
            return;
        }
        Drawable wrap = FocusRingDrawable.wrap(getContext(), selector);
        if (wrap instanceof FocusRingDrawable) {
            FocusRingDrawable focusRingDrawable = (FocusRingDrawable) wrap;
            CalendarStyle calendarStyle = monthAdapter.calendarStyle;
            if (calendarStyle != null) {
                focusRingDrawable.setFocusRingShapeAppearance(calendarStyle.day.getItemShapeAppearanceModel());
            }
            setDrawSelectorOnTop(true);
            setSelector(focusRingDrawable);
        }
    }

    private void gainFocus(int i2, Rect rect) {
        int findLastValidDayPosition = (i2 == 33 || i2 == 1) ? getAdapter().findLastValidDayPosition() : (i2 == 130 || i2 == 2) ? getAdapter().findFirstValidDayPosition() : -1;
        if (findLastValidDayPosition != -1) {
            setSelection(findLastValidDayPosition);
        } else {
            super.onFocusChanged(true, i2, rect);
        }
    }

    private View getChildAtPosition(int i2) {
        return getChildAt(i2 - getFirstVisiblePosition());
    }

    private boolean handleHorizontalNavigation(int i2, boolean z) {
        MonthAdapter adapter = getAdapter();
        int findNextValidDayPosition = z ? adapter.findNextValidDayPosition(i2) : adapter.findPreviousValidDayPosition(i2);
        if (findNextValidDayPosition != -1) {
            setSelection(findNextValidDayPosition);
            return true;
        }
        MaterialCalendar.OnMonthNavigationListener onMonthNavigationListener = this.onMonthNavigationListener;
        if (z) {
            if (onMonthNavigationListener != null) {
                return onMonthNavigationListener.onMonthNavigationNext();
            }
            return true;
        }
        if (onMonthNavigationListener != null) {
            return onMonthNavigationListener.onMonthNavigationPrevious();
        }
        return true;
    }

    private boolean handleTabNavigation(int i2, KeyEvent keyEvent) {
        int findPreviousValidDayPosition = keyEvent.isShiftPressed() ? getAdapter().findPreviousValidDayPosition(i2) : getAdapter().findNextValidDayPosition(i2);
        if (findPreviousValidDayPosition == -1) {
            return false;
        }
        setSelection(findPreviousValidDayPosition);
        return true;
    }

    private static int horizontalMidPoint(View view) {
        return (view.getWidth() / 2) + view.getLeft();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onAttachedToWindow$0() {
        ensureFocusRingSelector(getAdapter());
    }

    private static boolean skipMonth(Long l, Long l2, Long l3, Long l4) {
        return l == null || l2 == null || l3 == null || l4 == null || l3.longValue() > l2.longValue() || l4.longValue() < l.longValue();
    }

    private boolean trySelectNearestValidDayPosition(int i2) {
        int findNearestValidDayPositionInRow = getAdapter().findNearestValidDayPositionInRow(i2);
        if (findNearestValidDayPositionInRow == -1) {
            return false;
        }
        setSelection(findNearestValidDayPositionInRow);
        return true;
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public ListAdapter getAdapter2() {
        return (MonthAdapter) super.getAdapter();
    }

    public boolean handleVerticalNavigationOnDisabledDay(int i2, int i3) {
        MonthAdapter adapter = getAdapter();
        if (trySelectNearestValidDayPosition(i3)) {
            return true;
        }
        if (19 != i2) {
            if (i2 == 20) {
                int numColumns = getNumColumns();
                while (true) {
                    numColumns += i3;
                    if (numColumns > adapter.lastPositionInMonth()) {
                        break;
                    }
                    if (trySelectNearestValidDayPosition(numColumns)) {
                        return true;
                    }
                    i3 = getNumColumns();
                }
            }
            return false;
        }
        do {
            i3 -= getNumColumns();
            if (i3 < adapter.firstPositionInMonth()) {
                return false;
            }
        } while (!trySelectNearestValidDayPosition(i3));
        return true;
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getAdapter().notifyDataSetChanged();
        post(new Runnable() { // from class: com.google.android.material.datepicker.c
            @Override // java.lang.Runnable
            public final void run() {
                MaterialCalendarGridView.this.lambda$onAttachedToWindow$0();
            }
        });
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int dayToPosition;
        int horizontalMidPoint;
        int dayToPosition2;
        int horizontalMidPoint2;
        int i2;
        int i3;
        int right;
        int right2;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        MonthAdapter adapter = materialCalendarGridView.getAdapter();
        DateSelector<?> dateSelector = adapter.dateSelector;
        CalendarStyle calendarStyle = adapter.calendarStyle;
        int max = Math.max(adapter.firstPositionInMonth(), materialCalendarGridView.getFirstVisiblePosition());
        int min = Math.min(adapter.lastPositionInMonth(), materialCalendarGridView.getLastVisiblePosition());
        Long item = adapter.getItem(max);
        Long item2 = adapter.getItem(min);
        Iterator<vt1> it = dateSelector.getSelectedRanges().iterator();
        while (it.hasNext()) {
            vt1 next = it.next();
            Object obj = next.f15433;
            Object obj2 = next.f15432;
            if (obj != null && obj2 != null) {
                Long l = (Long) obj;
                long longValue = l.longValue();
                Long l2 = (Long) obj2;
                long longValue2 = l2.longValue();
                if (!skipMonth(item, item2, l, l2)) {
                    boolean isLayoutRtl = ViewUtils.isLayoutRtl(materialCalendarGridView);
                    if (longValue < item.longValue()) {
                        if (adapter.isFirstInRow(max)) {
                            right2 = 0;
                        } else {
                            View childAtPosition = materialCalendarGridView.getChildAtPosition(max - 1);
                            right2 = !isLayoutRtl ? childAtPosition.getRight() : childAtPosition.getLeft();
                        }
                        horizontalMidPoint = right2;
                        dayToPosition = max;
                    } else {
                        materialCalendarGridView.dayCompute.setTimeInMillis(longValue);
                        dayToPosition = adapter.dayToPosition(materialCalendarGridView.dayCompute.get(5));
                        horizontalMidPoint = horizontalMidPoint(materialCalendarGridView.getChildAtPosition(dayToPosition));
                    }
                    if (longValue2 > item2.longValue()) {
                        if (adapter.isLastInRow(min)) {
                            right = materialCalendarGridView.getWidth();
                        } else {
                            View childAtPosition2 = materialCalendarGridView.getChildAtPosition(min);
                            right = !isLayoutRtl ? childAtPosition2.getRight() : childAtPosition2.getLeft();
                        }
                        horizontalMidPoint2 = right;
                        dayToPosition2 = min;
                    } else {
                        materialCalendarGridView.dayCompute.setTimeInMillis(longValue2);
                        dayToPosition2 = adapter.dayToPosition(materialCalendarGridView.dayCompute.get(5));
                        horizontalMidPoint2 = horizontalMidPoint(materialCalendarGridView.getChildAtPosition(dayToPosition2));
                    }
                    int itemId = (int) adapter.getItemId(dayToPosition);
                    int itemId2 = (int) adapter.getItemId(dayToPosition2);
                    int i4 = itemId;
                    while (i4 <= itemId2) {
                        int numColumns = materialCalendarGridView.getNumColumns() * i4;
                        MonthAdapter monthAdapter = adapter;
                        int numColumns2 = (materialCalendarGridView.getNumColumns() + numColumns) - 1;
                        View childAtPosition3 = materialCalendarGridView.getChildAtPosition(numColumns);
                        int top = childAtPosition3.getTop() + calendarStyle.day.getTopInset();
                        Iterator<vt1> it2 = it;
                        int bottom = childAtPosition3.getBottom() - calendarStyle.day.getBottomInset();
                        if (isLayoutRtl) {
                            int i5 = dayToPosition2 > numColumns2 ? 0 : horizontalMidPoint2;
                            int width = numColumns > dayToPosition ? getWidth() : horizontalMidPoint;
                            i2 = i5;
                            i3 = width;
                        } else {
                            i2 = numColumns > dayToPosition ? 0 : horizontalMidPoint;
                            i3 = dayToPosition2 > numColumns2 ? getWidth() : horizontalMidPoint2;
                        }
                        canvas.drawRect(i2, top, i3, bottom, calendarStyle.rangeFill);
                        i4++;
                        materialCalendarGridView = this;
                        adapter = monthAdapter;
                        it = it2;
                    }
                }
            }
            materialCalendarGridView = this;
            adapter = adapter;
            it = it;
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onFocusChanged(boolean z, int i2, Rect rect) {
        if (z) {
            gainFocus(i2, rect);
        } else {
            super.onFocusChanged(false, i2, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        int selectedItemPosition = getSelectedItemPosition();
        if (selectedItemPosition == -1) {
            return super.onKeyDown(i2, keyEvent);
        }
        boolean isLayoutRtl = ViewUtils.isLayoutRtl(this);
        if (i2 != 21) {
            if (i2 != 22) {
                if (i2 == 61) {
                    return handleTabNavigation(selectedItemPosition, keyEvent);
                }
                if (!super.onKeyDown(i2, keyEvent)) {
                    return false;
                }
                MonthAdapter adapter = getAdapter();
                int selectedItemPosition2 = getSelectedItemPosition();
                if (selectedItemPosition2 == -1 || adapter.isDayPositionValid(selectedItemPosition2)) {
                    return true;
                }
                return handleVerticalNavigationOnDisabledDay(i2, selectedItemPosition2);
            }
            isLayoutRtl = !isLayoutRtl;
        }
        return handleHorizontalNavigation(selectedItemPosition, isLayoutRtl);
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i2, int i3) {
        if (!this.nestedScrollable) {
            super.onMeasure(i2, i3);
            return;
        }
        super.onMeasure(i2, -2130706433);
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof MonthAdapter)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), MonthAdapter.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter);
    }

    public void setOnMonthNavigationListener(MaterialCalendar.OnMonthNavigationListener onMonthNavigationListener) {
        this.onMonthNavigationListener = onMonthNavigationListener;
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public void setSelection(int i2) {
        super.setSelection(Math.max(i2, getAdapter().findFirstValidDayPosition()));
    }
}
