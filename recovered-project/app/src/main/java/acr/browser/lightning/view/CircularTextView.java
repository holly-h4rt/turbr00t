package acr.browser.lightning.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class CircularTextView extends AppCompatTextView {
    final Paint circlePaint;
    int solidColor;
    int strokeColor;
    final Paint strokePaint;
    private float strokeWidth;

    public CircularTextView(Context context) {
        super(context);
        this.circlePaint = new Paint();
        this.strokePaint = new Paint();
        init();
    }

    public CircularTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.circlePaint = new Paint();
        this.strokePaint = new Paint();
        init();
    }

    public CircularTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.circlePaint = new Paint();
        this.strokePaint = new Paint();
        init();
    }

    private void init() {
        this.circlePaint.setColor(this.solidColor);
        this.circlePaint.setFlags(1);
        this.strokePaint.setColor(this.strokeColor);
        this.strokePaint.setFlags(1);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int max = Math.max(getHeight(), getWidth());
        setHeight(max);
        setWidth(max);
        float f = max / 2;
        canvas.drawCircle(f, f, f, this.strokePaint);
        canvas.drawCircle(f, f, f - this.strokeWidth, this.circlePaint);
        super.draw(canvas);
    }

    public void setSolidColor(int i2) {
        this.solidColor = i2;
        this.circlePaint.setColor(i2);
    }

    public void setSolidColor(String str) {
        int parseColor = Color.parseColor(str);
        this.solidColor = parseColor;
        this.circlePaint.setColor(parseColor);
    }

    public void setStrokeColor(int i2) {
        this.strokeColor = i2;
        this.strokePaint.setColor(i2);
    }

    public void setStrokeColor(String str) {
        int parseColor = Color.parseColor(str);
        this.strokeColor = parseColor;
        this.strokePaint.setColor(parseColor);
    }

    public void setStrokeWidth(int i2) {
        this.strokeWidth = i2 * getContext().getResources().getDisplayMetrics().density;
    }
}
