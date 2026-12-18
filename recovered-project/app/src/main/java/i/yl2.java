package i;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.DynamicLayout;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.core.content.ContextCompat;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class yl2 extends View {

    /* renamed from: ۦۙۚ, reason: contains not printable characters */
    public static final /* synthetic */ int f16828 = 0;
    public final Rect O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final int f16829;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final int f16830;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final int f16831;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean f16832;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f16833;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final int f16834;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f16835;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public boolean f16836;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public StaticLayout f16837;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public final boolean f16838;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final Paint f16839;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final Paint f16840;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final TextPaint f16841;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final Paint f16842;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final CharSequence f16843;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public StaticLayout f16844;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final int f16845;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final int f16846;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final int f16847;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final tl2 f16848;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final TextPaint f16849;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final int f16850;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final ViewManager f16851;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final int f16852;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final int f16853;

    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public float f16854;

    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public int f16855;

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public float f16856;

    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public int f16857;

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public final Path f16858;

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public float f16859;

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public Rect f16860;

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public int f16861;

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public int f16862;

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public int[] f16863;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public DynamicLayout f16864;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public boolean f16865;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public SpannableStringBuilder f16866;

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public Paint f16867;

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public final Rect f16868;

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public TextPaint f16869;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public final boolean f16870;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public final boolean f16871;

    /* renamed from: ۦۙۖ, reason: contains not printable characters */
    public final ValueAnimator[] f16872;

    /* renamed from: ۦۙۙ, reason: contains not printable characters */
    public final xl2 f16873;

    /* renamed from: ۦۙۛ, reason: contains not printable characters */
    public final ed1 f16874;

    /* renamed from: ۦۙۜ, reason: contains not printable characters */
    public final wl2 f16875;

    /* renamed from: ۦۙ۟, reason: contains not printable characters */
    public final ValueAnimator f16876;

    /* renamed from: ۦۙ۠, reason: contains not printable characters */
    public final ValueAnimator f16877;

    /* renamed from: ۦۙۡ, reason: contains not printable characters */
    public final ValueAnimator f16878;

    /* renamed from: ۦۙۢ, reason: contains not printable characters */
    public final ValueAnimator f16879;

    /* renamed from: ۦۙۤ, reason: contains not printable characters */
    public int f16880;

    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public float f16881;

    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    public float f16882;

    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    public int f16883;

    /* renamed from: ۦۙۨ, reason: contains not printable characters */
    public Bitmap f16884;

    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public int f16885;

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public final int f16886;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x021b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yl2(Context context, ViewManager viewManager, ViewGroup viewGroup, tl2 tl2Var, ed1 ed1Var) {
        super(context);
        int m3649;
        Integer valueOf;
        boolean z;
        this.f16832 = false;
        this.f16833 = false;
        int i2 = 1;
        this.f16835 = true;
        this.f16875 = new wl2(this, 0);
        yy yyVar = new yy(false);
        ValueAnimator valueAnimator = (ValueAnimator) yyVar.f17017;
        valueAnimator.setDuration(250L);
        valueAnimator.setStartDelay(250L);
        valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        int i3 = 2;
        valueAnimator.addUpdateListener(new si0(new wl2(this, 2), i2));
        yyVar.f17018 = new wl2(this, 1);
        ValueAnimator m10241 = yyVar.m10241();
        this.f16878 = m10241;
        yy yyVar2 = new yy(false);
        ValueAnimator valueAnimator2 = (ValueAnimator) yyVar2.f17017;
        valueAnimator2.setDuration(1000L);
        valueAnimator2.setRepeatCount(-1);
        valueAnimator2.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimator2.addUpdateListener(new si0(new wl2(this, 3), i2));
        ValueAnimator m102412 = yyVar2.m10241();
        this.f16879 = m102412;
        yy yyVar3 = new yy(true);
        ValueAnimator valueAnimator3 = (ValueAnimator) yyVar3.f17017;
        valueAnimator3.setDuration(250L);
        valueAnimator3.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimator3.addUpdateListener(new si0(new wl2(this, 5), i2));
        yyVar3.f17018 = new wl2(this, 4);
        ValueAnimator m102413 = yyVar3.m10241();
        this.f16876 = m102413;
        yy yyVar4 = new yy(false);
        ValueAnimator valueAnimator4 = (ValueAnimator) yyVar4.f17017;
        valueAnimator4.setDuration(250L);
        valueAnimator4.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimator4.addUpdateListener(new si0(new wl2(this, 7), i2));
        yyVar4.f17018 = new wl2(this, 6);
        ValueAnimator m102414 = yyVar4.m10241();
        this.f16877 = m102414;
        this.f16872 = new ValueAnimator[]{m10241, m102412, m102414, m102413};
        if (tl2Var == null) {
            jk.m6316("Target cannot be null");
            throw null;
        }
        this.f16848 = tl2Var;
        this.f16851 = viewManager;
        this.f16874 = ed1Var;
        this.f16843 = tl2Var.f14173;
        this.f16834 = b23.m3620(context, 20);
        this.f16846 = b23.m3620(context, 40);
        int m3620 = b23.m3620(context, 44);
        this.f16829 = m3620;
        this.f16831 = b23.m3620(context, 40);
        this.f16852 = b23.m3620(context, 8);
        this.f16853 = b23.m3620(context, 360);
        this.f16847 = b23.m3620(context, 20);
        this.f16845 = b23.m3620(getContext(), 10);
        this.f16850 = b23.m3620(context, 88);
        b23.m3620(context, 8);
        int m36202 = b23.m3620(context, 1);
        this.f16830 = (int) (m3620 * 0.1f);
        this.f16858 = new Path();
        this.O = new Rect();
        this.f16868 = new Rect();
        TextPaint textPaint = new TextPaint();
        this.f16849 = textPaint;
        textPaint.setTextSize(b23.m3650(context, 20));
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        textPaint.setAntiAlias(true);
        TextPaint textPaint2 = new TextPaint();
        this.f16841 = textPaint2;
        textPaint2.setTextSize(b23.m3650(context, 18));
        textPaint2.setTypeface(Typeface.create(Typeface.SANS_SERIF, 0));
        textPaint2.setAntiAlias(true);
        textPaint2.setAlpha(137);
        Paint paint = new Paint();
        this.f16842 = paint;
        paint.setAntiAlias(true);
        paint.setAlpha(244);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setAlpha(50);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(m36202);
        paint2.setColor(-16777216);
        Paint paint3 = new Paint();
        this.f16839 = paint3;
        paint3.setAntiAlias(true);
        Paint paint4 = new Paint();
        this.f16840 = paint4;
        paint4.setAntiAlias(true);
        this.f16871 = true;
        this.f16870 = true;
        setLayerType(2, null);
        Resources.Theme theme = context.getTheme();
        boolean z2 = b23.m3649(context, "isLightTheme") == 0;
        this.f16838 = z2;
        int i4 = tl2Var.f14171;
        Integer valueOf2 = i4 != -1 ? Integer.valueOf(ContextCompat.getColor(context, i4)) : null;
        if (valueOf2 != null) {
            m3649 = valueOf2.intValue();
        } else {
            if (theme == null) {
                paint.setColor(-1);
                paint3.setColor(!z2 ? -16777216 : -1);
                paint4.setColor(paint3.getColor());
                this.f16886 = -1;
                int i5 = tl2Var.f14169;
                valueOf = i5 == -1 ? Integer.valueOf(ContextCompat.getColor(context, i5)) : null;
                if (valueOf == null) {
                    textPaint.setColor(valueOf.intValue());
                } else {
                    textPaint.setColor(z2 ? -16777216 : -1);
                }
                int i6 = tl2Var.f14170;
                Integer valueOf3 = i6 == -1 ? Integer.valueOf(ContextCompat.getColor(context, i6)) : null;
                textPaint2.setColor(valueOf3 == null ? valueOf3.intValue() : textPaint.getColor());
                if (context instanceof Activity) {
                    z = false;
                } else {
                    z = (((Activity) context).getWindow().getAttributes().flags & 512) != 0;
                }
                xl2 xl2Var = new xl2(this, tl2Var, viewGroup, context, z);
                this.f16873 = xl2Var;
                getViewTreeObserver().addOnGlobalLayoutListener(xl2Var);
                setFocusableInTouchMode(true);
                setClickable(true);
                setOnClickListener(new c2(this, 5));
                setOnLongClickListener(new tr(this, i3));
            }
            m3649 = b23.m3649(context, "colorPrimary");
        }
        paint.setColor(m3649);
        paint3.setColor(!z2 ? -16777216 : -1);
        paint4.setColor(paint3.getColor());
        this.f16886 = -1;
        int i52 = tl2Var.f14169;
        if (i52 == -1) {
        }
        if (valueOf == null) {
        }
        int i62 = tl2Var.f14170;
        if (i62 == -1) {
        }
        textPaint2.setColor(valueOf3 == null ? valueOf3.intValue() : textPaint.getColor());
        if (context instanceof Activity) {
        }
        xl2 xl2Var2 = new xl2(this, tl2Var, viewGroup, context, z);
        this.f16873 = xl2Var2;
        getViewTreeObserver().addOnGlobalLayoutListener(xl2Var2);
        setFocusableInTouchMode(true);
        setClickable(true);
        setOnClickListener(new c2(this, 5));
        setOnLongClickListener(new tr(this, i3));
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static int m10150(Rect rect, int i2, int i3) {
        return (int) Math.max(m10151(i2, i3, rect.left, rect.top), Math.max(m10151(i2, i3, rect.right, rect.top), Math.max(m10151(i2, i3, rect.left, rect.bottom), m10151(i2, i3, rect.right, rect.bottom))));
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static double m10151(int i2, int i3, int i4, int i5) {
        return Math.sqrt(Math.pow(i5 - i3, 2.0d) + Math.pow(i4 - i2, 2.0d));
    }

    public int[] getOuterCircleCenterPoint() {
        Rect rect = this.O;
        int centerY = rect.centerY();
        int i2 = this.f16883;
        int i3 = this.f16850;
        if (i2 <= 0 ? centerY < i3 || centerY > getHeight() - i3 : centerY < i3 || centerY > i2 - i3) {
            return new int[]{rect.centerX(), rect.centerY()};
        }
        this.f16848.getClass();
        int max = Math.max(rect.width(), rect.height()) / 2;
        int i4 = this.f16834;
        int i5 = max + i4;
        int totalTextHeight = getTotalTextHeight();
        int centerY2 = rect.centerY();
        int i6 = this.f16829;
        boolean z = ((centerY2 - i6) - i4) - totalTextHeight > 0;
        int min = Math.min(this.f16860.left, rect.left - i5);
        int max2 = Math.max(this.f16860.right, rect.right + i5);
        StaticLayout staticLayout = this.f16844;
        int height = staticLayout != null ? staticLayout.getHeight() : 0;
        int centerY3 = rect.centerY();
        return new int[]{(min + max2) / 2, (z ? ((centerY3 - i6) - i4) - totalTextHeight : centerY3 + i6 + i4) + height};
    }

    public Rect getTextBounds() {
        int centerY;
        int totalTextHeight = getTotalTextHeight();
        int totalTextWidth = getTotalTextWidth();
        Rect rect = this.O;
        int centerY2 = rect.centerY();
        int i2 = this.f16829;
        int i3 = this.f16834;
        int i4 = ((centerY2 - i2) - i3) - totalTextHeight;
        if (i4 > this.f16880) {
            Rect rect2 = new Rect();
            getWindowVisibleDisplayFrame(rect2);
            rect2.inset(0, this.f16845);
            centerY = Math.max(i4, rect2.top);
        } else {
            centerY = rect.centerY() + i2 + i3;
        }
        int width = (getWidth() / 2) - rect.centerX();
        int i5 = this.f16847;
        if (width < 0) {
            i5 = -i5;
        }
        int centerX = (rect.centerX() - i5) - totalTextWidth;
        int i6 = this.f16831;
        int max = Math.max(i6, centerX);
        return new Rect(max, centerY, Math.min(getWidth() - i6, totalTextWidth + max), totalTextHeight + centerY);
    }

    public int getTotalTextHeight() {
        int height;
        StaticLayout staticLayout = this.f16844;
        if (staticLayout == null) {
            return 0;
        }
        StaticLayout staticLayout2 = this.f16837;
        int i2 = this.f16852;
        if (staticLayout2 == null) {
            height = staticLayout.getHeight();
        } else {
            height = this.f16837.getHeight() + staticLayout.getHeight();
        }
        return height + i2;
    }

    public int getTotalTextWidth() {
        StaticLayout staticLayout = this.f16844;
        if (staticLayout == null) {
            return 0;
        }
        return this.f16837 == null ? staticLayout.getWidth() : Math.max(staticLayout.getWidth(), this.f16837.getWidth());
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m10152();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        StaticLayout staticLayout;
        if (this.f16832 || this.f16863 == null) {
            return;
        }
        int i2 = this.f16880;
        if (i2 > 0 && this.f16883 > 0) {
            canvas.clipRect(0, i2, getWidth(), this.f16883);
        }
        int i3 = this.f16886;
        if (i3 != -1) {
            canvas.drawColor(i3);
        }
        int i4 = this.f16861;
        Paint paint = this.f16842;
        paint.setAlpha(i4);
        int[] iArr = this.f16863;
        canvas.drawCircle(iArr[0], iArr[1], this.f16859, paint);
        int i5 = this.f16855;
        Paint paint2 = this.f16839;
        paint2.setAlpha(i5);
        int i6 = this.f16857;
        Rect rect = this.O;
        if (i6 > 0) {
            Paint paint3 = this.f16840;
            paint3.setAlpha(i6);
            canvas.drawCircle(rect.centerX(), rect.centerY(), this.f16856, paint3);
        }
        canvas.drawCircle(rect.centerX(), rect.centerY(), this.f16854, paint2);
        int save = canvas.save();
        Rect rect2 = this.f16860;
        canvas.translate(rect2.left, rect2.top);
        this.f16849.setAlpha(this.f16885);
        StaticLayout staticLayout2 = this.f16844;
        if (staticLayout2 != null) {
            staticLayout2.draw(canvas);
        }
        StaticLayout staticLayout3 = this.f16837;
        tl2 tl2Var = this.f16848;
        if (staticLayout3 != null && (staticLayout = this.f16844) != null) {
            canvas.translate(0.0f, staticLayout.getHeight() + this.f16852);
            tl2Var.getClass();
            this.f16841.setAlpha((int) (this.f16885 * 0.54f));
            this.f16837.draw(canvas);
        }
        canvas.restoreToCount(save);
        int save2 = canvas.save();
        if (this.f16884 != null) {
            canvas.translate(rect.centerX() - (this.f16884.getWidth() / 2), rect.centerY() - (this.f16884.getHeight() / 2));
            canvas.drawBitmap(this.f16884, 0.0f, 0.0f, paint2);
        } else if (tl2Var.f14174 != null) {
            canvas.translate(rect.centerX() - (tl2Var.f14174.getBounds().width() / 2), rect.centerY() - (tl2Var.f14174.getBounds().height() / 2));
            tl2Var.f14174.setAlpha(paint2.getAlpha());
            tl2Var.f14174.draw(canvas);
        }
        canvas.restoreToCount(save2);
        if (this.f16836) {
            if (this.f16867 == null) {
                Paint paint4 = new Paint();
                this.f16867 = paint4;
                paint4.setARGB(255, 255, 0, 0);
                this.f16867.setStyle(Paint.Style.STROKE);
                this.f16867.setStrokeWidth(b23.m3620(getContext(), 1));
            }
            if (this.f16869 == null) {
                TextPaint textPaint = new TextPaint();
                this.f16869 = textPaint;
                textPaint.setColor(-65536);
                this.f16869.setTextSize(b23.m3650(getContext(), 16));
            }
            this.f16867.setStyle(Paint.Style.STROKE);
            canvas.drawRect(this.f16860, this.f16867);
            canvas.drawRect(rect, this.f16867);
            int[] iArr2 = this.f16863;
            canvas.drawCircle(iArr2[0], iArr2[1], 10.0f, this.f16867);
            int[] iArr3 = this.f16863;
            canvas.drawCircle(iArr3[0], iArr3[1], this.f16862 - this.f16846, this.f16867);
            canvas.drawCircle(rect.centerX(), rect.centerY(), this.f16829 + this.f16834, this.f16867);
            this.f16867.setStyle(Paint.Style.FILL);
            String str = "Text bounds: " + this.f16860.toShortString() + "\nTarget bounds: " + rect.toShortString() + "\nCenter: " + this.f16863[0] + " " + this.f16863[1] + "\nView size: " + getWidth() + " " + getHeight() + "\nTarget bounds: " + rect.toShortString();
            SpannableStringBuilder spannableStringBuilder = this.f16866;
            if (spannableStringBuilder == null) {
                this.f16866 = new SpannableStringBuilder(str);
            } else {
                spannableStringBuilder.clear();
                this.f16866.append((CharSequence) str);
            }
            if (this.f16864 == null) {
                this.f16864 = new DynamicLayout(str, this.f16869, getWidth(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            int save3 = canvas.save();
            this.f16867.setARGB(220, 0, 0, 0);
            canvas.translate(0.0f, this.f16880);
            canvas.drawRect(0.0f, 0.0f, this.f16864.getWidth(), this.f16864.getHeight(), this.f16867);
            this.f16867.setARGB(255, 255, 0, 0);
            this.f16864.draw(canvas);
            canvas.restoreToCount(save3);
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if (this.f16832 || !this.f16865 || !this.f16870 || i2 != 4) {
            return false;
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i2, KeyEvent keyEvent) {
        if (this.f16832 || !this.f16865 || !this.f16835 || !this.f16870 || i2 != 4 || !keyEvent.isTracking() || keyEvent.isCanceled()) {
            return false;
        }
        this.f16835 = false;
        ed1 ed1Var = this.f16874;
        if (ed1Var != null) {
            ed1Var.m5112(this);
        } else {
            m10153(false);
        }
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.f16881 = motionEvent.getX();
        this.f16882 = motionEvent.getY();
        return super.onTouchEvent(motionEvent);
    }

    public void setDrawDebug(boolean z) {
        if (this.f16836 != z) {
            this.f16836 = z;
            postInvalidate();
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m10152() {
        if (this.f16832) {
            return;
        }
        this.f16833 = false;
        this.f16832 = true;
        for (ValueAnimator valueAnimator : this.f16872) {
            valueAnimator.cancel();
            valueAnimator.removeAllUpdateListeners();
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f16873);
        this.f16865 = false;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m10153(boolean z) {
        this.f16833 = true;
        this.f16879.cancel();
        this.f16878.cancel();
        if (this.f16865 && this.f16863 != null) {
            (z ? this.f16877 : this.f16876).start();
            return;
        }
        m10152();
        ViewManager viewManager = this.f16851;
        if (viewManager != null) {
            try {
                viewManager.removeView(this);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m10154() {
        if (this.f16863 != null) {
            int max = (int) Math.max(0.0f, r0[0] - this.f16859);
            Rect rect = this.f16868;
            rect.left = max;
            rect.top = (int) Math.min(0.0f, this.f16863[1] - this.f16859);
            float width = getWidth();
            float f = this.f16863[0] + this.f16859;
            float f2 = this.f16846;
            rect.right = (int) Math.min(width, f + f2);
            rect.bottom = (int) Math.min(getHeight(), this.f16863[1] + this.f16859 + f2);
        }
    }
}
