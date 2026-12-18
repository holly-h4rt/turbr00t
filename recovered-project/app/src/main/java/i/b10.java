package i;

import android.view.View;
import com.codetroopers.betterpickers.calendardatepicker.DayPickerView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class b10 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2946 = 1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f2947;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ DayPickerView f2948;

    public b10(DayPickerView dayPickerView) {
        this.f2948 = dayPickerView;
    }

    public b10(DayPickerView dayPickerView, int i2) {
        this.f2948 = dayPickerView;
        this.f2947 = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f2946;
        DayPickerView dayPickerView = this.f2948;
        int i3 = this.f2947;
        if (i2 == 0) {
            dayPickerView.setSelection(i3);
            return;
        }
        dayPickerView.f1812 = i3;
        int i4 = dayPickerView.f1811;
        if (i3 == 0 && i4 != 0) {
            if (i4 != 1) {
                dayPickerView.f1811 = i3;
                View childAt = dayPickerView.getChildAt(0);
                int i5 = 0;
                while (childAt != null) {
                    if (childAt.getBottom() > 0) {
                        boolean z = (dayPickerView.getFirstVisiblePosition() == 0 || dayPickerView.getLastVisiblePosition() == dayPickerView.getCount() - 1) ? false : true;
                        int top = childAt.getTop();
                        int bottom = childAt.getBottom();
                        int height = dayPickerView.getHeight() / 2;
                        if (!z || top >= -1) {
                            return;
                        }
                        if (bottom > height) {
                            dayPickerView.smoothScrollBy(top, m31.DEFAULT_SWIPE_ANIMATION_DURATION);
                            return;
                        } else {
                            dayPickerView.smoothScrollBy(bottom, m31.DEFAULT_SWIPE_ANIMATION_DURATION);
                            return;
                        }
                    }
                    i5++;
                    childAt = dayPickerView.getChildAt(i5);
                }
                return;
            }
        }
        dayPickerView.f1811 = i3;
    }
}
