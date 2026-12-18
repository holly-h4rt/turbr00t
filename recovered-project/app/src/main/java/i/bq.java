package i;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LightingColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class bq extends Drawable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f3350;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public LightingColorFilter f3351;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public int f3352;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public Canvas f3353;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public float f3354;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public Bitmap f3355;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public Bitmap f3356;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public LightingColorFilter f3357;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f3358;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final Paint f3359 = new Paint(1);

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final Paint f3360;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int f3361;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public Bitmap f3362;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public Bitmap f3363;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final PorterDuffXfermode f3364;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final PorterDuffXfermode f3365;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int f3366;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Context f3367;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int f3368;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final PointF f3369;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public ColorStateList f3370;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public BitmapShader f3371;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public long f3372;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public BitmapShader f3373;

    public bq(Context context, int i2, int i3, int i4, PointF pointF) {
        Paint paint = new Paint(1);
        this.f3360 = paint;
        this.f3364 = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.f3365 = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
        this.f3367 = context;
        this.f3366 = i2;
        this.f3368 = i3;
        this.f3361 = i4;
        this.f3369 = pointF;
        paint.setAlpha(255);
        paint.setColor(-1);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Bitmap bitmap;
        if (this.f3362 == null) {
            Context context = this.f3367;
            Rect bounds = getBounds();
            if (bounds.width() > 0 || bounds.height() > 0) {
                try {
                    p92 m8135 = p92.m8135(context, this.f3366);
                    int width = bounds.width();
                    int height = bounds.height();
                    Bitmap.Config config = Bitmap.Config.ARGB_8888;
                    this.f3362 = Bitmap.createBitmap(width, height, config);
                    Canvas canvas2 = new Canvas(this.f3362);
                    m8135.m8139(this.f3362.getWidth());
                    m8135.m8141(this.f3362.getHeight());
                    m8135.m8138(canvas2);
                    Bitmap bitmap2 = this.f3362;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    this.f3373 = new BitmapShader(bitmap2, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    matrix.postTranslate(bounds.left, bounds.top);
                    this.f3373.setLocalMatrix(matrix);
                    p92 m81352 = p92.m8135(context, this.f3368);
                    this.f3363 = Bitmap.createBitmap(bounds.width(), bounds.height(), config);
                    Canvas canvas3 = new Canvas(this.f3363);
                    m81352.m8139(this.f3363.getWidth());
                    m81352.m8141(this.f3363.getHeight());
                    m81352.m8138(canvas3);
                    p92 m81353 = p92.m8135(context, this.f3361);
                    this.f3355 = Bitmap.createBitmap(bounds.width(), bounds.height(), config);
                    Canvas canvas4 = new Canvas(this.f3355);
                    m81353.m8139(this.f3355.getWidth());
                    m81353.m8141(this.f3355.getHeight());
                    m81353.m8138(canvas4);
                    this.f3371 = new BitmapShader(this.f3355, tileMode, tileMode);
                    Matrix matrix2 = new Matrix();
                    matrix2.postTranslate(bounds.left, bounds.top);
                    this.f3371.setLocalMatrix(matrix2);
                    this.f3356 = Bitmap.createBitmap(bounds.width(), bounds.height(), config);
                    this.f3353 = new Canvas(this.f3356);
                    this.f3354 = (float) ((bounds.width() * 1.4142135623730951d) / 2.0d);
                } catch (aa2 | NullPointerException unused) {
                }
            }
        }
        float currentTimeMillis = (float) (System.currentTimeMillis() - this.f3372);
        Rect bounds2 = getBounds();
        boolean z = this.f3358;
        Paint paint = this.f3359;
        if (currentTimeMillis >= 200.0f) {
            if (z) {
                if (this.f3362 == null) {
                    return;
                }
                paint.setColorFilter(this.f3357);
                paint.setAlpha(this.f3350);
                bitmap = this.f3362;
            } else {
                if (this.f3363 == null) {
                    return;
                }
                paint.setColorFilter(this.f3351);
                paint.setAlpha(this.f3352);
                bitmap = this.f3363;
            }
            canvas.drawBitmap(bitmap, bounds2.left, bounds2.top, paint);
            return;
        }
        PorterDuffXfermode porterDuffXfermode = this.f3365;
        PorterDuffXfermode porterDuffXfermode2 = this.f3364;
        PointF pointF = this.f3369;
        Paint paint2 = this.f3360;
        if (z) {
            if (this.f3362 != null) {
                if (currentTimeMillis < 100.0f) {
                    paint.setColorFilter(this.f3351);
                    paint.setAlpha(this.f3352);
                    canvas.drawBitmap(this.f3363, bounds2.left, bounds2.top, paint);
                    this.f3353.drawColor(-1);
                    paint2.setXfermode(porterDuffXfermode2);
                    this.f3353.drawCircle(this.f3356.getWidth() / 2, this.f3356.getHeight() / 2, (1.0f - (currentTimeMillis / 100.0f)) * this.f3354, paint2);
                    paint2.setXfermode(porterDuffXfermode);
                    this.f3353.drawBitmap(this.f3355, 0.0f, 0.0f, paint2);
                    canvas.drawBitmap(this.f3356, bounds2.left, bounds2.top, paint);
                } else {
                    paint.setShader(null);
                    paint.setColorFilter(this.f3351);
                    paint.setAlpha(this.f3352);
                    canvas.drawBitmap(this.f3363, bounds2.left, bounds2.top, paint);
                    this.f3353.drawColor(-1);
                    paint2.setXfermode(porterDuffXfermode2);
                    float f = (currentTimeMillis - 100.0f) / 100.0f;
                    this.f3353.drawCircle((bounds2.width() * pointF.x) + (this.f3356.getWidth() / 2), (bounds2.height() * pointF.y) + (this.f3356.getHeight() / 2), this.f3354 * f, paint2);
                    paint2.setXfermode(porterDuffXfermode);
                    this.f3353.drawBitmap(this.f3355, 0.0f, 0.0f, paint2);
                    canvas.drawBitmap(this.f3356, bounds2.left, bounds2.top, paint);
                    paint.setShader(this.f3373);
                    paint.setColorFilter(this.f3357);
                    paint.setAlpha(this.f3350);
                    canvas.drawCircle((bounds2.width() * pointF.x) + bounds2.centerX(), (bounds2.height() * pointF.y) + bounds2.centerY(), f * this.f3354, paint);
                }
            }
            invalidateSelf();
        }
        if (this.f3363 != null) {
            if (currentTimeMillis < 100.0f) {
                paint.setShader(null);
                paint.setColorFilter(this.f3351);
                paint.setAlpha(this.f3352);
                canvas.drawBitmap(this.f3363, bounds2.left, bounds2.top, paint);
                this.f3353.drawColor(-1);
                paint2.setXfermode(porterDuffXfermode2);
                float f2 = 1.0f - (currentTimeMillis / 100.0f);
                this.f3353.drawCircle((bounds2.width() * pointF.x) + (this.f3356.getWidth() / 2), (bounds2.height() * pointF.y) + (this.f3356.getHeight() / 2), this.f3354 * f2, paint2);
                paint2.setXfermode(porterDuffXfermode);
                this.f3353.drawBitmap(this.f3355, 0.0f, 0.0f, paint2);
                canvas.drawBitmap(this.f3356, bounds2.left, bounds2.top, paint);
                paint.setShader(this.f3373);
                paint.setColorFilter(this.f3357);
                paint.setAlpha(this.f3350);
                canvas.drawCircle((bounds2.width() * pointF.x) + bounds2.centerX(), (bounds2.height() * pointF.y) + bounds2.centerY(), f2 * this.f3354, paint);
            } else {
                paint.setColorFilter(this.f3351);
                paint.setAlpha(this.f3352);
                canvas.drawBitmap(this.f3363, bounds2.left, bounds2.top, paint);
                this.f3353.drawColor(-1);
                paint2.setXfermode(porterDuffXfermode2);
                this.f3353.drawCircle(this.f3356.getWidth() / 2, this.f3356.getHeight() / 2, ((currentTimeMillis - 100.0f) / 100.0f) * this.f3354, paint2);
                paint2.setXfermode(porterDuffXfermode);
                this.f3353.drawBitmap(this.f3355, 0.0f, 0.0f, paint2);
                canvas.drawBitmap(this.f3356, bounds2.left, bounds2.top, paint);
            }
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return (int) (this.f3367.getResources().getDimension(R.dimen.carbon_1dip) * 24.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        if (iArr != null) {
            boolean z = false;
            for (int i2 : iArr) {
                if (i2 == 16842912) {
                    z = true;
                }
            }
            if (this.f3358 != z) {
                this.f3358 = z;
                this.f3372 = System.currentTimeMillis();
                invalidateSelf();
            }
        }
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.f3359.setAlpha(i2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i2, int i3, int i4, int i5) {
        super.setBounds(i2, i3, i4, i5);
        this.f3355 = null;
        this.f3363 = null;
        this.f3362 = null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(Rect rect) {
        super.setBounds(rect);
        this.f3355 = null;
        this.f3363 = null;
        this.f3362 = null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f3359.setColorFilter(colorFilter);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m3812(ColorStateList colorStateList) {
        this.f3370 = colorStateList;
        int colorForState = colorStateList.getColorForState(new int[]{android.R.attr.state_checked}, colorStateList.getDefaultColor());
        this.f3357 = new LightingColorFilter(0, colorForState);
        this.f3350 = Color.alpha(colorForState);
        invalidateSelf();
        ColorStateList colorStateList2 = this.f3370;
        int colorForState2 = colorStateList2.getColorForState(new int[]{-16842912}, colorStateList2.getDefaultColor());
        this.f3351 = new LightingColorFilter(0, colorForState2);
        this.f3352 = Color.alpha(colorForState2);
        invalidateSelf();
        ColorStateList colorStateList3 = this.f3370;
        new LightingColorFilter(0, colorStateList3.getColorForState(new int[]{-16842910}, colorStateList3.getDefaultColor()));
        invalidateSelf();
    }
}
