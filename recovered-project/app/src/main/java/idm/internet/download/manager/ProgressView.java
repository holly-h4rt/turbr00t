package idm.internet.download.manager;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.turbr00t.idm.R;
import i.d43;
import i.j02;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ProgressView extends LinearLayout {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final int f17974;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public Paint f17975;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public float f17976;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ArrayList f17977;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f17978;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f17979;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f17980;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public boolean f17981;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public Paint f17982;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public Integer f17983;

    public ProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17977 = new ArrayList();
        this.f17980 = 0;
        this.f17979 = 0;
        this.f17974 = R.color.transparent;
        this.f17976 = 0.2f;
        this.f17983 = null;
        this.f17981 = false;
        m10825(context, attributeSet);
    }

    public ProgressView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f17977 = new ArrayList();
        this.f17980 = 0;
        this.f17979 = 0;
        this.f17974 = R.color.transparent;
        this.f17976 = 0.2f;
        this.f17983 = null;
        this.f17981 = false;
        m10825(context, attributeSet);
    }

    private int get3DpInPx() {
        Integer num = this.f17983;
        if (num == null) {
            num = Integer.valueOf(d43.m4435(3.0f));
            this.f17983 = num;
        }
        return num.intValue();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        float height;
        float f;
        Canvas canvas2;
        float m10826;
        int i2;
        this.f17975.setStyle(Paint.Style.FILL);
        this.f17975.setAntiAlias(true);
        this.f17975.setColor(this.f17980);
        float width = getWidth();
        float f2 = 0.0f;
        if (!this.f17981 || (i2 = d43.m4567(getContext()).f11140) <= 0) {
            height = getHeight();
        } else if (d43.m4567(getContext()).f11197) {
            height = getHeight() - get3DpInPx();
            float f3 = i2;
            if (f3 < height) {
                f2 = height - f3;
            }
        } else {
            int i3 = i2 + get3DpInPx();
            height = i3 < getHeight() ? i3 : getHeight();
            if (i3 < getHeight()) {
                f2 = get3DpInPx();
            }
        }
        float f4 = height;
        float f5 = f2;
        int i4 = this.f17978;
        if (i4 <= 1) {
            canvas.drawRect(0.0f, f5, width * this.f17976, f4, this.f17975);
            return;
        }
        Canvas canvas3 = canvas;
        float f6 = width / i4;
        int i5 = 0;
        while (i5 < this.f17978) {
            if (i5 == 0) {
                f = i5 * f6;
                Canvas canvas4 = canvas3;
                m10826 = (m10826(i5) * f6) + f;
                canvas2 = canvas4;
            } else {
                if (m10826(i5 - 1) == 1.0f) {
                    f = i5 * f6;
                } else {
                    float f7 = i5 * f6;
                    float f8 = f7 + 1.0f;
                    float f9 = f4;
                    canvas3.drawRect(f7, 0.0f, f8, f9, this.f17982);
                    f4 = f9;
                    f = f8;
                }
                canvas2 = canvas3;
                m10826 = (m10826(i5) * f6) + f;
            }
            canvas2.drawRect(f, f5, m10826, f4, this.f17975);
            i5++;
            canvas3 = canvas2;
        }
    }

    public void setListPercentThreadDownload(Map<Integer, Float> map) {
        Float valueOf = Float.valueOf(0.0f);
        ArrayList arrayList = this.f17977;
        arrayList.clear();
        int i2 = 0;
        try {
            if (map == null) {
                while (i2 < this.f17978) {
                    arrayList.add(valueOf);
                    i2++;
                }
            } else {
                while (i2 < this.f17978) {
                    if (map.containsKey(Integer.valueOf(i2))) {
                        arrayList.add(map.get(Integer.valueOf(i2)));
                    } else {
                        arrayList.add(valueOf);
                    }
                    i2++;
                }
            }
        } catch (NullPointerException unused) {
            if (map == null) {
                arrayList.clear();
                for (int i3 = 0; i3 < this.f17978; i3++) {
                    arrayList.add(valueOf);
                }
            }
        }
    }

    public void setNumPart(int i2) {
        this.f17978 = i2;
    }

    public void setProgressColor(int i2) {
        this.f17980 = i2;
        invalidate();
        requestLayout();
    }

    public void setProgressPercent(float f) {
        this.f17976 = f;
        invalidate();
        requestLayout();
    }

    public void setRespectGlobalCustomProgressHeightSettings(boolean z) {
        this.f17981 = z;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m10825(Context context, AttributeSet attributeSet) {
        try {
            setWillNotDraw(false);
            this.f17978 = 1;
            this.f17975 = new Paint();
            Paint paint = new Paint();
            this.f17982 = paint;
            paint.setStyle(Paint.Style.FILL);
            this.f17982.setAntiAlias(true);
            this.f17982.setColor(context.getResources().getColor(this.f17974));
            if (attributeSet != null) {
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j02.f7489, 0, 0);
                try {
                    int integer = obtainStyledAttributes.getInteger(0, 0);
                    this.f17980 = integer;
                    this.f17979 = integer;
                    this.f17976 = obtainStyledAttributes.getFloat(1, 0.2f);
                    obtainStyledAttributes.recycle();
                } catch (Throwable th) {
                    obtainStyledAttributes.recycle();
                    throw th;
                }
            }
            Integer m7853 = d43.m4567(context).m7853(null);
            if (m7853 != null) {
                setBackgroundColor(m7853.intValue());
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final float m10826(int i2) {
        Float f;
        if (i2 >= 0) {
            ArrayList arrayList = this.f17977;
            if (i2 < arrayList.size() && (f = (Float) arrayList.get(i2)) != null) {
                return f.floatValue();
            }
        }
        return 0.0f;
    }
}
