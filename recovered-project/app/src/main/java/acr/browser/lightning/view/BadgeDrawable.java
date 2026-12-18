package acr.browser.lightning.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import com.turbr00t.idm.R;
import i.d43;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class BadgeDrawable extends Drawable {
    private Paint mBadgePaint;
    private Paint mBadgePaint1;
    private Paint mTextPaint;
    private boolean mWillDraw;
    private Rect mTxtRect = new Rect();
    private String mCount = "";

    public BadgeDrawable(Context context) {
        float dimension = context.getResources().getDimension(R.dimen.badge_text_size);
        Paint paint = new Paint();
        this.mBadgePaint = paint;
        paint.setColor(d43.m4485(context.getApplicationContext()));
        this.mBadgePaint.setAntiAlias(true);
        Paint paint2 = this.mBadgePaint;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.mBadgePaint1 = paint3;
        paint3.setColor(d43.m4485(context.getApplicationContext()));
        this.mBadgePaint1.setAntiAlias(true);
        this.mBadgePaint1.setStyle(style);
        Paint paint4 = new Paint();
        this.mTextPaint = paint4;
        paint4.setColor(-1);
        this.mTextPaint.setTypeface(Typeface.DEFAULT);
        this.mTextPaint.setTextSize(dimension);
        this.mTextPaint.setAntiAlias(true);
        this.mTextPaint.setTextAlign(Paint.Align.CENTER);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        double d;
        if (this.mWillDraw) {
            Rect bounds = getBounds();
            float f = bounds.right - bounds.left;
            float max = (Math.max(f, bounds.bottom - bounds.top) / 2.0f) / 2.0f;
            float f2 = ((f - max) - 1.0f) + 5.0f;
            float f3 = max - 5.0f;
            int length = this.mCount.length();
            Paint paint = this.mBadgePaint1;
            double d2 = max;
            if (length <= 2) {
                canvas.drawCircle(f2, f3, (int) (7.5d + d2), paint);
                d = 5.5d;
            } else {
                canvas.drawCircle(f2, f3, (int) (8.5d + d2), paint);
                d = 6.5d;
            }
            canvas.drawCircle(f2, f3, (int) (d2 + d), this.mBadgePaint);
            Paint paint2 = this.mTextPaint;
            String str = this.mCount;
            paint2.getTextBounds(str, 0, str.length(), this.mTxtRect);
            Rect rect = this.mTxtRect;
            canvas.drawText(this.mCount.length() > 2 ? "99+" : this.mCount, f2, ((rect.bottom - rect.top) / 2.0f) + f3, this.mTextPaint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i2) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public void setCount(int i2) {
        this.mCount = String.valueOf(i2);
        this.mWillDraw = i2 > 0;
        invalidateSelf();
    }
}
