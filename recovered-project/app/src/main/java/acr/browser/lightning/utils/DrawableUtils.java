package acr.browser.lightning.utils;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.LruCache;
import android.util.TypedValue;
import android.view.View;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import com.turbr00t.idm.R;
import i.d43;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DrawableUtils {
    private static final int CACHED_CIRCULAR_TEXT_IMAGE_COUNT = 36;
    private static final int CIRCULAR_TEXT_BACKGROUND_DARK_LIMIT = 72;
    private static final int CIRCULAR_TEXT_BACKGROUND_LIGHT_LIMIT = 224;
    private static final LruCache<String, Bitmap> CIRCULAR_TEXT_IMAGE_CACHE = new LruCache<>(36);

    public static Bitmap getCachedCircularTextImage(String str, int i2, int i3, int i4, int i5) {
        Bitmap circularTextImage;
        if (!isCacheableCircularText(str)) {
            return getCircularTextImage(str, i2, i3, i4, i5);
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        int resolveCircularTextBackgroundColor = resolveCircularTextBackgroundColor(i4);
        String str2 = upperCase + "_" + i2 + "_" + i3 + "_" + resolveCircularTextBackgroundColor + "_" + i5;
        LruCache<String, Bitmap> lruCache = CIRCULAR_TEXT_IMAGE_CACHE;
        synchronized (lruCache) {
            Bitmap bitmap = lruCache.get(str2);
            if (bitmap == null || bitmap.isRecycled()) {
                circularTextImage = getCircularTextImage(upperCase, i2, i3, resolveCircularTextBackgroundColor, i5);
                lruCache.put(str2, circularTextImage);
            } else {
                circularTextImage = bitmap;
            }
        }
        return circularTextImage;
    }

    private static int getCircularTextColorLuminance(int i2) {
        return Math.round((Color.blue(i2) * 0.114f) + (Color.green(i2) * 0.587f) + (Color.red(i2) * 0.299f));
    }

    public static Bitmap getCircularTextImage(String str, int i2, int i3, int i4, int i5) {
        int resolveCircularTextBackgroundColor = resolveCircularTextBackgroundColor(i4);
        Bitmap createBitmap = Bitmap.createBitmap(i2, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(1);
        paint.setColor(resolveCircularTextBackgroundColor);
        float f = i2 / 2.0f;
        canvas.drawCircle(f, f, f, paint);
        paint.setColor(i5);
        paint.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
        paint.setTextSize(i3);
        paint.setTextAlign(Paint.Align.CENTER);
        canvas.drawText(str, canvas.getWidth() / 2, (int) ((canvas.getHeight() / 2) - ((paint.ascent() + paint.descent()) / 2.0f)), paint);
        return createBitmap;
    }

    public static Bitmap getNumberImage(int i2, int i3, int i4, int i5, int i6) {
        return getNumberImage(String.valueOf(i2), i3, i4, i5, i6, Utils.dpToPx(14.0f));
    }

    public static Bitmap getNumberImage(int i2, int i3, int i4, int i5, int i6, int i7) {
        return getNumberImage(i2 + "/" + i3, i4, i5, i6, i7, Utils.dpToPx(13.0f));
    }

    public static Bitmap getNumberImage(String str, int i2, int i3, int i4, int i5, int i6) {
        Paint paint = new Paint();
        paint.setColor(i4);
        paint.setTextSize(i6);
        paint.setAntiAlias(true);
        paint.setTextAlign(Paint.Align.CENTER);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_OVER;
        paint.setXfermode(new PorterDuffXfermode(mode));
        int dpToPx = Utils.dpToPx(2.0f);
        Bitmap createBitmap = Bitmap.createBitmap(Math.max(i2, Utils.dpToPx(6.0f) + ((int) paint.measureText(str)) + dpToPx + i5), i3, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        float f = dpToPx;
        canvas.drawRoundRect(new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight()), f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        float f2 = i5;
        RectF rectF = new RectF(f2, f2, canvas.getWidth() - i5, canvas.getHeight() - i5);
        float f3 = dpToPx - 1;
        canvas.drawRoundRect(rectF, f3, f3, paint);
        paint.setXfermode(new PorterDuffXfermode(mode));
        canvas.drawText(str, canvas.getWidth() / 2, (int) ((canvas.getHeight() / 2) - ((paint.ascent() + paint.descent()) / 2.0f)), paint);
        return createBitmap;
    }

    public static Bitmap getNumberImageIncognito(Context context, int i2, int i3, int i4, int i5, int i6) {
        return getNumberWithImage(context, R.drawable.ic_action_incognito, i2, -1, i3, true, i4, i5, i6, Utils.dpToPx(i2 < 100 ? 14.0f : 12.0f));
    }

    public static Bitmap getNumberImageIncognito(Context context, int i2, int i3, int i4, int i5, int i6, int i7) {
        return getNumberWithImage(context, R.drawable.ic_action_incognito, i2, i3, i4, true, i5, i6, i7, Utils.dpToPx(i2 < 100 ? 14.0f : 12.0f));
    }

    public static Bitmap getNumberWithImage(Context context, int i2, int i3, int i4, int i5, boolean z, int i6, int i7, int i8, int i9) {
        int i10;
        String valueOf;
        Bitmap decodeResource;
        int width;
        int height;
        Paint paint;
        String str;
        Rect rect;
        try {
            valueOf = String.valueOf(i3);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inMutable = true;
            decodeResource = BitmapFactory.decodeResource(context.getResources(), i2, options);
            Canvas canvas = new Canvas(decodeResource);
            width = canvas.getWidth();
            height = canvas.getHeight();
            paint = new Paint();
            paint.setColor(i5);
            paint.setColorFilter(new PorterDuffColorFilter(i5, PorterDuff.Mode.SRC_IN));
            canvas.drawBitmap(decodeResource, 0.0f, 0.0f, z ? paint : getTransparentPaint());
            paint.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
            i10 = i9;
        } catch (Throwable unused) {
            i10 = i9;
        }
        try {
            paint.setTextSize(i10);
            paint.setAntiAlias(true);
            paint.setTextAlign(Paint.Align.LEFT);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
            Rect rect2 = new Rect();
            int i11 = 0;
            paint.getTextBounds(valueOf, 0, valueOf.length(), rect2);
            if (i4 > 0) {
                String valueOf2 = String.valueOf(i4);
                Rect rect3 = new Rect();
                paint.getTextBounds(valueOf2, 0, valueOf2.length(), rect3);
                str = valueOf2;
                rect = rect3;
            } else {
                str = null;
                rect = null;
            }
            if (rect != null) {
                i11 = d43.m4435(i4 > 99 ? 6.0f : i4 > 9 ? 8.0f : 10.0f);
            }
            int width2 = rect == null ? rect2.width() : Math.max(rect2.width(), rect.width()) + i11;
            int height2 = rect == null ? rect2.height() : Math.max(rect2.height(), rect.height());
            Bitmap createBitmap = Bitmap.createBitmap(width2 + width, height + height2, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap);
            canvas2.drawBitmap(decodeResource, 0.0f, height2, (Paint) null);
            if (str != null) {
                paint.setStrokeWidth(d43.m4435(2.0f));
                int m4435 = d43.m4435(5.0f);
                float f = i11 / 2.0f;
                float m44352 = str.startsWith(HomeTabInfo.ALL_FRAG_POS) ? d43.m4435(1.0f) : 0.0f;
                int height3 = rect2.height() + m4435 + d43.m4435(1.0f);
                if (i3 != i4) {
                    canvas2.drawText(valueOf, (((rect.width() - rect2.width()) - m44352) / 2.0f) + width + f, rect2.height(), paint);
                } else {
                    canvas2.drawText(valueOf, (width + f) - m44352, rect2.height(), paint);
                }
                float f2 = width;
                int i12 = i11;
                float f3 = height3;
                canvas2.drawLine(f2, f3, r11 + i12, f3, paint);
                canvas2.drawText(str, (f2 + f) - m44352, rect.height() + height3 + m4435, paint);
            } else {
                canvas2.drawText(valueOf, width - 4, rect2.height() + 4, paint);
            }
            try {
                decodeResource.recycle();
            } catch (Throwable unused2) {
                return createBitmap;
            }
        } catch (Throwable unused3) {
            return getNumberImage(String.valueOf(i3), i6, i7, i5, i8, i10);
        }
    }

    public static Bitmap getRoundedBackgroundNumberImage(String str, int i2, int i3, int i4) {
        Bitmap createBitmap = Bitmap.createBitmap(i2, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setColor(i4);
        float f = i2 / 2;
        canvas.drawRoundRect(new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight()), f, f, paint);
        paint.setColor(-1);
        paint.setTextSize(i3);
        paint.setAntiAlias(true);
        paint.setTextAlign(Paint.Align.CENTER);
        canvas.drawText(str, canvas.getWidth() / 2, (int) ((canvas.getHeight() / 2) - ((paint.ascent() + paint.descent()) / 2.0f)), paint);
        return createBitmap;
    }

    public static Bitmap getRoundedTextImage(String str, int i2, int i3, int i4, int i5) {
        Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setColor(i4);
        paint.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
        paint.setTextSize(Utils.dpToPx(14.0f));
        paint.setAntiAlias(true);
        paint.setTextAlign(Paint.Align.CENTER);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_OVER;
        paint.setXfermode(new PorterDuffXfermode(mode));
        int dpToPx = Utils.dpToPx(2.0f);
        float f = dpToPx;
        canvas.drawRoundRect(new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight()), f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        float f2 = i5;
        RectF rectF = new RectF(f2, f2, canvas.getWidth() - i5, canvas.getHeight() - i5);
        float f3 = dpToPx - 1;
        canvas.drawRoundRect(rectF, f3, f3, paint);
        paint.setXfermode(new PorterDuffXfermode(mode));
        canvas.drawText(String.valueOf(str), canvas.getWidth() / 2, (int) ((canvas.getHeight() / 2) - ((paint.ascent() + paint.descent()) / 2.0f)), paint);
        return createBitmap;
    }

    private static Paint getTransparentPaint() {
        Paint paint = new Paint();
        paint.setColor(0);
        return paint;
    }

    private static boolean isCacheableCircularText(String str) {
        if (str == null || str.length() != 1) {
            return false;
        }
        char upperCase = Character.toUpperCase(str.charAt(0));
        return (upperCase >= 'A' && upperCase <= 'Z') || (upperCase >= '0' && upperCase <= '9');
    }

    public static int mixColor(float f, int i2, int i3) {
        return ((((i2 >> 24) & 255) + ((int) ((((i3 >> 24) & 255) - r0) * f))) << 24) | ((((i2 >> 16) & 255) + ((int) ((((i3 >> 16) & 255) - r1) * f))) << 16) | ((((i2 >> 8) & 255) + ((int) ((((i3 >> 8) & 255) - r2) * f))) << 8) | ((i2 & 255) + ((int) (f * ((i3 & 255) - r7))));
    }

    private static int resolveCircularTextBackgroundColor(int i2) {
        int i3;
        float f;
        int rgb = Color.rgb(Color.red(i2), Color.green(i2), Color.blue(i2));
        int circularTextColorLuminance = getCircularTextColorLuminance(rgb);
        if (circularTextColorLuminance >= CIRCULAR_TEXT_BACKGROUND_LIGHT_LIMIT) {
            i3 = -16777216;
            f = 0.18f;
        } else {
            if (circularTextColorLuminance > 72) {
                return rgb;
            }
            i3 = -1;
            f = 0.26f;
        }
        return Utils.mixTwoColors(i3, rgb, f);
    }

    public static Drawable resolveDrawableAttribute(Context context, int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(new TypedValue().data, new int[]{i2});
        Drawable drawable = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        return drawable;
    }

    public static void setBackground(View view, Drawable drawable) {
        view.setBackground(drawable);
    }
}
