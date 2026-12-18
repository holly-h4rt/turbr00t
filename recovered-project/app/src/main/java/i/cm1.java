package i;

import android.graphics.Rect;
import android.os.Bundle;
import android.text.format.DateFormat;
import android.view.accessibility.AccessibilityEvent;
import com.turbr00t.idm.R;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class cm1 extends wh0 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Calendar f3787;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Rect f3788;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ hf2 f3789;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cm1(hf2 hf2Var, hf2 hf2Var2) {
        super(hf2Var2);
        this.f3789 = hf2Var;
        this.f3788 = new Rect();
        this.f3787 = Calendar.getInstance();
    }

    @Override // i.wh0
    public final int getVirtualViewAt(float f, float f2) {
        int m5172 = this.f3789.m5172(f, f2);
        if (m5172 < 0) {
            return Integer.MIN_VALUE;
        }
        return m5172;
    }

    @Override // i.wh0
    public final void getVisibleVirtualViews(List list) {
        for (int i2 = 1; i2 <= this.f3789.f5112; i2++) {
            ((ArrayList) list).add(Integer.valueOf(i2));
        }
    }

    @Override // i.wh0
    public final boolean onPerformActionForVirtualView(int i2, int i3, Bundle bundle) {
        if (i3 != 16) {
            return false;
        }
        this.f3789.m5171(i2);
        return true;
    }

    @Override // i.wh0
    public final void onPopulateEventForVirtualView(int i2, AccessibilityEvent accessibilityEvent) {
        accessibilityEvent.setContentDescription(m4013(i2));
    }

    @Override // i.wh0
    public final void onPopulateNodeForVirtualView(int i2, f1 f1Var) {
        int i3 = em1.f5100;
        hf2 hf2Var = this.f3789;
        int i4 = hf2Var.f5123;
        int i5 = hf2Var.f5122;
        int i6 = hf2Var.f5111;
        int i7 = i5 / i6;
        int m5173 = hf2Var.m5173() + (i2 - 1);
        int i8 = m5173 / i6;
        int i9 = (m5173 % i6) * i7;
        int i10 = (i8 * i4) + i3;
        Rect rect = this.f3788;
        rect.set(i9, i10, i7 + i9, i4 + i10);
        f1Var.m5230(m4013(i2));
        f1Var.m5239(rect);
        f1Var.m5243(16);
        if (i2 == hf2Var.O) {
            f1Var.f5306.setSelected(true);
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final CharSequence m4013(int i2) {
        hf2 hf2Var = this.f3789;
        int i3 = hf2Var.f5118;
        int i4 = hf2Var.f5117;
        Calendar calendar = this.f3787;
        calendar.set(i3, i4, i2);
        CharSequence format = DateFormat.format("dd MMMM yyyy", calendar.getTimeInMillis());
        return i2 == hf2Var.O ? hf2Var.getContext().getString(R.string.item_is_selected, format) : format;
    }
}
