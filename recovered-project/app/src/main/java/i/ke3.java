package i;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.fragment.app.FragmentActivity;
import com.codetroopers.betterpickers.calendardatepicker.TextViewWithCircularIndicator;
import com.google.android.material.timepicker.TimeModel;
import com.turbr00t.idm.R;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ke3 extends ListView implements AdapterView.OnItemClickListener, tm {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public TextViewWithCircularIndicator f8379;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f8380;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public int f8381;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final vm f8382;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final mg1 f8383;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final int f8384;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final int f8385;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public int f8386;

    public ke3(FragmentActivity fragmentActivity, vm vmVar) {
        super(fragmentActivity);
        this.f8382 = vmVar;
        vmVar.f15330.add(this);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        Resources resources = fragmentActivity.getResources();
        this.f8385 = resources.getDimensionPixelOffset(R.dimen.date_picker_view_animator_height);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.year_label_height);
        this.f8384 = dimensionPixelOffset;
        setVerticalFadingEdgeEnabled(true);
        setFadingEdgeLength(dimensionPixelOffset / 3);
        ArrayList arrayList = new ArrayList();
        for (int i2 = vmVar.f15343.f1820; i2 <= vmVar.O.f1820; i2++) {
            arrayList.add(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i2)));
        }
        mg1 mg1Var = new mg1(this, fragmentActivity, arrayList);
        this.f8383 = mg1Var;
        setAdapter((ListAdapter) mg1Var);
        setOnItemClickListener(this);
        setSelector(new StateListDrawable());
        setDividerHeight(0);
        mo2671();
        this.f8386 = R.color.circle_background;
        this.f8381 = R.color.bpBlue;
        this.f8380 = R.color.ampm_text_color;
    }

    public int getFirstPositionOffset() {
        View childAt = getChildAt(0);
        if (childAt != null) {
            return childAt.getTop();
        }
        return 0;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4096) {
            accessibilityEvent.setFromIndex(0);
            accessibilityEvent.setToIndex(0);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
        vm vmVar = this.f8382;
        vmVar.m9722();
        TextViewWithCircularIndicator textViewWithCircularIndicator = (TextViewWithCircularIndicator) view;
        if (textViewWithCircularIndicator != null) {
            TextViewWithCircularIndicator textViewWithCircularIndicator2 = this.f8379;
            if (textViewWithCircularIndicator != textViewWithCircularIndicator2) {
                if (textViewWithCircularIndicator2 != null) {
                    textViewWithCircularIndicator2.f1829 = false;
                    textViewWithCircularIndicator2.requestLayout();
                }
                textViewWithCircularIndicator.f1829 = true;
                textViewWithCircularIndicator.requestLayout();
                this.f8379 = textViewWithCircularIndicator;
            }
            int intValue = Integer.valueOf(textViewWithCircularIndicator.getText().toString()).intValue();
            Calendar calendar = vmVar.f15327;
            int i3 = calendar.get(2);
            int i4 = calendar.get(5);
            int m6271 = ji.m6271(i3, intValue);
            if (i4 > m6271) {
                calendar.set(5, m6271);
            }
            calendar.set(1, intValue);
            Iterator it = vmVar.f15330.iterator();
            while (it.hasNext()) {
                ((tm) it.next()).mo2671();
            }
            vmVar.m9723(0);
            vmVar.m9724(true);
            this.f8383.notifyDataSetChanged();
        }
    }

    public void setTheme(TypedArray typedArray) {
        this.f8386 = typedArray.getColor(7, getResources().getColor(R.color.circle_background));
        this.f8381 = typedArray.getColor(0, getResources().getColor(R.color.bpBlue));
        this.f8380 = typedArray.getColor(8, getResources().getColor(R.color.ampm_text_color));
    }

    @Override // i.tm
    /* renamed from: ۦۖ۫ */
    public final void mo2671() {
        this.f8383.notifyDataSetChanged();
        vm vmVar = this.f8382;
        post(new je3(this, vmVar.m9725().f1820 - vmVar.f15343.f1820, (this.f8385 / 2) - (this.f8384 / 2)));
    }
}
