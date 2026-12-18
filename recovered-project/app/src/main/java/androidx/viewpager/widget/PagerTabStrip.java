package androidx.viewpager.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.google.android.flexbox.FlexItem;
import i.qt1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PagerTabStrip extends PagerTitleStrip {

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public boolean f1647;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public final Rect f1648;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public int f1649;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final int f1650;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final int f1651;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final int f1652;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final int f1653;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final int f1654;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public final Paint f1655;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public int f1656;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public float f1657;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public boolean f1658;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public float f1659;

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public final int f1660;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public final int f1661;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public boolean f1662;

    public PagerTabStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.f1655 = paint;
        this.f1648 = new Rect();
        this.f1649 = 255;
        this.f1647 = false;
        this.f1662 = false;
        int i2 = this.f1675;
        this.f1656 = i2;
        paint.setColor(i2);
        float f = context.getResources().getDisplayMetrics().density;
        this.f1652 = (int) ((3.0f * f) + 0.5f);
        this.f1653 = (int) ((6.0f * f) + 0.5f);
        this.f1650 = (int) (64.0f * f);
        this.f1654 = (int) ((16.0f * f) + 0.5f);
        this.f1661 = (int) ((1.0f * f) + 0.5f);
        this.f1651 = (int) ((f * 32.0f) + 0.5f);
        this.f1660 = ViewConfiguration.get(context).getScaledTouchSlop();
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        setTextSpacing(getTextSpacing());
        setWillNotDraw(false);
        this.f1668.setFocusable(true);
        this.f1668.setOnClickListener(new qt1(this, 0));
        this.f1669.setFocusable(true);
        this.f1669.setOnClickListener(new qt1(this, 1));
        if (getBackground() == null) {
            this.f1647 = true;
        }
    }

    public boolean getDrawFullUnderline() {
        return this.f1647;
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public int getMinHeight() {
        return Math.max(super.getMinHeight(), this.f1651);
    }

    public int getTabIndicatorColor() {
        return this.f1656;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        TextView textView = this.f1670;
        int left = textView.getLeft();
        int i2 = this.f1654;
        int i3 = left - i2;
        int right = textView.getRight() + i2;
        int i4 = height - this.f1652;
        int i5 = (this.f1649 << 24) | (this.f1656 & FlexItem.MAX_SIZE);
        Paint paint = this.f1655;
        paint.setColor(i5);
        float f = height;
        canvas.drawRect(i3, i4, right, f, paint);
        if (this.f1647) {
            paint.setColor((this.f1656 & FlexItem.MAX_SIZE) | (-16777216));
            canvas.drawRect(getPaddingLeft(), height - this.f1661, getWidth() - getPaddingRight(), f, paint);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewPager viewPager;
        int currentItem;
        int action = motionEvent.getAction();
        if (action != 0 && this.f1658) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (action == 0) {
            this.f1659 = x;
            this.f1657 = y;
            this.f1658 = false;
        } else if (action == 1) {
            int left = this.f1670.getLeft();
            int i2 = this.f1654;
            if (x < left - i2) {
                viewPager = this.f1667;
                currentItem = viewPager.getCurrentItem() - 1;
            } else if (x > r5.getRight() + i2) {
                viewPager = this.f1667;
                currentItem = viewPager.getCurrentItem() + 1;
            }
            viewPager.setCurrentItem(currentItem);
        } else if (action == 2) {
            float abs = Math.abs(x - this.f1659);
            float f = this.f1660;
            if (abs > f || Math.abs(y - this.f1657) > f) {
                this.f1658 = true;
            }
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i2) {
        super.setBackgroundColor(i2);
        if (this.f1662) {
            return;
        }
        this.f1647 = (i2 & (-16777216)) == 0;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        if (this.f1662) {
            return;
        }
        this.f1647 = drawable == null;
    }

    @Override // android.view.View
    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        if (this.f1662) {
            return;
        }
        this.f1647 = i2 == 0;
    }

    public void setDrawFullUnderline(boolean z) {
        this.f1647 = z;
        this.f1662 = true;
        invalidate();
    }

    @Override // android.view.View
    public final void setPadding(int i2, int i3, int i4, int i5) {
        int i6 = this.f1653;
        if (i5 < i6) {
            i5 = i6;
        }
        super.setPadding(i2, i3, i4, i5);
    }

    public void setTabIndicatorColor(int i2) {
        this.f1656 = i2;
        this.f1655.setColor(i2);
        invalidate();
    }

    public void setTabIndicatorColorResource(int i2) {
        setTabIndicatorColor(ContextCompat.getColor(getContext(), i2));
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public void setTextSpacing(int i2) {
        int i3 = this.f1650;
        if (i2 < i3) {
            i2 = i3;
        }
        super.setTextSpacing(i2);
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void mo2590(int i2, float f, boolean z) {
        int height = getHeight();
        TextView textView = this.f1670;
        int left = textView.getLeft();
        int i3 = this.f1654;
        int right = textView.getRight() + i3;
        int i4 = height - this.f1652;
        Rect rect = this.f1648;
        rect.set(left - i3, i4, right, height);
        super.mo2590(i2, f, z);
        this.f1649 = (int) (Math.abs(f - 0.5f) * 2.0f * 255.0f);
        rect.union(textView.getLeft() - i3, i4, textView.getRight() + i3, height);
        invalidate(rect);
    }
}
