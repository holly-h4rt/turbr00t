package i;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class u43 extends l43 {

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static final PorterDuff.Mode f14434 = PorterDuff.Mode.SRC_IN;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean f14435;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f14436;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final float[] f14437;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public s43 f14438;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public ColorFilter f14439;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public PorterDuffColorFilter f14440;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final Matrix f14441;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final Rect f14442;

    /* JADX WARN: Type inference failed for: r0v5, types: [android.graphics.drawable.Drawable$ConstantState, i.s43] */
    public u43() {
        this.f14436 = true;
        this.f14437 = new float[9];
        this.f14441 = new Matrix();
        this.f14442 = new Rect();
        ?? constantState = new Drawable.ConstantState();
        constantState.f13349 = null;
        constantState.f13342 = f14434;
        constantState.f13347 = new r43();
        this.f14438 = constantState;
    }

    public u43(s43 s43Var) {
        this.f14436 = true;
        this.f14437 = new float[9];
        this.f14441 = new Matrix();
        this.f14442 = new Rect();
        this.f14438 = s43Var;
        this.f14440 = m9446(s43Var.f13349, s43Var.f13342);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f8804;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.f8804;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.f14442;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f14439;
        if (colorFilter == null) {
            colorFilter = this.f14440;
        }
        Matrix matrix = this.f14441;
        canvas.getMatrix(matrix);
        float[] fArr = this.f14437;
        matrix.getValues(fArr);
        float abs = Math.abs(fArr[0]);
        float abs2 = Math.abs(fArr[4]);
        float abs3 = Math.abs(fArr[1]);
        float abs4 = Math.abs(fArr[3]);
        if (abs3 != 0.0f || abs4 != 0.0f) {
            abs = 1.0f;
            abs2 = 1.0f;
        }
        int width = (int) (rect.width() * abs);
        int min = Math.min(2048, width);
        int min2 = Math.min(2048, (int) (rect.height() * abs2));
        if (min <= 0 || min2 <= 0) {
            return;
        }
        int save = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && getLayoutDirection() == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        s43 s43Var = this.f14438;
        Bitmap bitmap = s43Var.f13341;
        if (bitmap == null || min != bitmap.getWidth() || min2 != s43Var.f13341.getHeight()) {
            s43Var.f13341 = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
            s43Var.f13338 = true;
        }
        boolean z = this.f14436;
        s43 s43Var2 = this.f14438;
        if (!z) {
            s43Var2.f13341.eraseColor(0);
            Canvas canvas2 = new Canvas(s43Var2.f13341);
            r43 r43Var = s43Var2.f13347;
            r43Var.m8761(r43Var.f12727, r43.f12716, canvas2, min, min2);
        } else if (s43Var2.f13338 || s43Var2.f13345 != s43Var2.f13349 || s43Var2.f13346 != s43Var2.f13342 || s43Var2.f13344 != s43Var2.f13340 || s43Var2.f13343 != s43Var2.f13347.getRootAlpha()) {
            s43 s43Var3 = this.f14438;
            s43Var3.f13341.eraseColor(0);
            Canvas canvas3 = new Canvas(s43Var3.f13341);
            r43 r43Var2 = s43Var3.f13347;
            r43Var2.m8761(r43Var2.f12727, r43.f12716, canvas3, min, min2);
            s43 s43Var4 = this.f14438;
            s43Var4.f13345 = s43Var4.f13349;
            s43Var4.f13346 = s43Var4.f13342;
            s43Var4.f13343 = s43Var4.f13347.getRootAlpha();
            s43Var4.f13344 = s43Var4.f13340;
            s43Var4.f13338 = false;
        }
        s43 s43Var5 = this.f14438;
        if (s43Var5.f13347.getRootAlpha() < 255 || colorFilter != null) {
            if (s43Var5.f13339 == null) {
                Paint paint2 = new Paint();
                s43Var5.f13339 = paint2;
                paint2.setFilterBitmap(true);
            }
            s43Var5.f13339.setAlpha(s43Var5.f13347.getRootAlpha());
            s43Var5.f13339.setColorFilter(colorFilter);
            paint = s43Var5.f13339;
        } else {
            paint = null;
        }
        canvas.drawBitmap(s43Var5.f13341, (Rect) null, rect, paint);
        canvas.restoreToCount(save);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f8804;
        return drawable != null ? drawable.getAlpha() : this.f14438.f13347.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f8804;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return this.f14438.getChangingConfigurations() | super.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f8804;
        return drawable != null ? drawable.getColorFilter() : this.f14439;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f8804 != null) {
            return new t43(this.f8804.getConstantState());
        }
        this.f14438.f13348 = getChangingConfigurations();
        return this.f14438;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f8804;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f14438.f13347.f12725;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f8804;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f14438.f13347.f12728;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f8804;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = this.f8804;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:195:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cd  */
    /* JADX WARN: Type inference failed for: r11v28, types: [i.q43, i.n43, java.lang.Object] */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        ColorStateList colorStateList;
        int i2;
        int i3;
        int i4;
        Drawable drawable = this.f8804;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        s43 s43Var = this.f14438;
        s43Var.f13347 = new r43();
        TypedArray m9577 = uv2.m9577(resources, theme, attributeSet, ji.f7835);
        s43 s43Var2 = this.f14438;
        r43 r43Var = s43Var2.f13347;
        int m9579 = uv2.m9579(m9577, xmlPullParser, "tintMode", 6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (m9579 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (m9579 != 5) {
            if (m9579 != 9) {
                switch (m9579) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        s43Var2.f13342 = mode;
        int i5 = 1;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "tint") != null) {
            TypedValue typedValue = new TypedValue();
            m9577.getValue(1, typedValue);
            int i6 = typedValue.type;
            if (i6 == 2) {
                ab2.m3399(typedValue, "Failed to resolve attribute at index 1: ");
                return;
            }
            if (i6 < 28 || i6 > 31) {
                Resources resources2 = m9577.getResources();
                int resourceId = m9577.getResourceId(1, 0);
                ThreadLocal threadLocal = ns.f10351;
                try {
                    colorStateList = ns.m7569(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception unused) {
                }
            } else {
                colorStateList = ColorStateList.valueOf(typedValue.data);
            }
            if (colorStateList != null) {
                s43Var2.f13349 = colorStateList;
            }
            boolean z = s43Var2.f13340;
            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
                z = m9577.getBoolean(5, z);
            }
            s43Var2.f13340 = z;
            float f = r43Var.f12726;
            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
                f = m9577.getFloat(7, f);
            }
            r43Var.f12726 = f;
            float f2 = r43Var.f12719;
            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
                f2 = m9577.getFloat(8, f2);
            }
            r43Var.f12719 = f2;
            if (r43Var.f12726 > 0.0f) {
                throw new XmlPullParserException(m9577.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
            }
            if (f2 <= 0.0f) {
                throw new XmlPullParserException(m9577.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
            }
            r43Var.f12728 = m9577.getDimension(3, r43Var.f12728);
            float dimension = m9577.getDimension(2, r43Var.f12725);
            r43Var.f12725 = dimension;
            if (r43Var.f12728 <= 0.0f) {
                throw new XmlPullParserException(m9577.getPositionDescription() + "<vector> tag requires width > 0");
            }
            if (dimension <= 0.0f) {
                throw new XmlPullParserException(m9577.getPositionDescription() + "<vector> tag requires height > 0");
            }
            float alpha = r43Var.getAlpha();
            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                alpha = m9577.getFloat(4, alpha);
            }
            r43Var.setAlpha(alpha);
            String string = m9577.getString(0);
            if (string != null) {
                r43Var.f12717 = string;
                r43Var.f12721.put(string, r43Var);
            }
            m9577.recycle();
            s43Var.f13348 = getChangingConfigurations();
            s43Var.f13338 = true;
            s43 s43Var3 = this.f14438;
            r43 r43Var2 = s43Var3.f13347;
            ArrayDeque arrayDeque = new ArrayDeque();
            o43 o43Var = r43Var2.f12727;
            aa aaVar = r43Var2.f12721;
            arrayDeque.push(o43Var);
            int eventType = xmlPullParser.getEventType();
            int depth = xmlPullParser.getDepth() + 1;
            boolean z2 = true;
            while (eventType != i5 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    o43 o43Var2 = (o43) arrayDeque.peek();
                    if (o43Var2 != null) {
                        ArrayList arrayList = o43Var2.f10545;
                        if ("path".equals(name)) {
                            ?? q43Var = new q43();
                            q43Var.f9997 = 0.0f;
                            q43Var.f10002 = 1.0f;
                            q43Var.f10003 = 1.0f;
                            i2 = depth;
                            q43Var.f10000 = 0.0f;
                            q43Var.f10001 = 1.0f;
                            q43Var.f9995 = 0.0f;
                            Paint.Cap cap = Paint.Cap.BUTT;
                            q43Var.f9996 = cap;
                            Paint.Join join = Paint.Join.MITER;
                            q43Var.f9993 = join;
                            q43Var.f9994 = 4.0f;
                            TypedArray m95772 = uv2.m9577(resources, theme, attributeSet, ji.f7836);
                            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                String string2 = m95772.getString(0);
                                if (string2 != null) {
                                    q43Var.f12021 = string2;
                                }
                                String string3 = m95772.getString(2);
                                if (string3 != null) {
                                    q43Var.f12022 = gi.m5580(string3);
                                }
                                q43Var.f9998 = uv2.m9578(m95772, xmlPullParser, theme, "fillColor", 1);
                                float f3 = q43Var.f10003;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                    f3 = m95772.getFloat(12, f3);
                                }
                                q43Var.f10003 = f3;
                                int i7 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? m95772.getInt(8, -1) : -1;
                                q43Var.f9996 = i7 != 0 ? i7 != 1 ? i7 != 2 ? q43Var.f9996 : Paint.Cap.SQUARE : Paint.Cap.ROUND : cap;
                                int i8 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? m95772.getInt(9, -1) : -1;
                                q43Var.f9993 = i8 != 0 ? i8 != 1 ? i8 != 2 ? q43Var.f9993 : Paint.Join.BEVEL : Paint.Join.ROUND : join;
                                float f4 = q43Var.f9994;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                    f4 = m95772.getFloat(10, f4);
                                }
                                q43Var.f9994 = f4;
                                q43Var.f9999 = uv2.m9578(m95772, xmlPullParser, theme, "strokeColor", 3);
                                float f5 = q43Var.f10002;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                    f5 = m95772.getFloat(11, f5);
                                }
                                q43Var.f10002 = f5;
                                float f6 = q43Var.f9997;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                    f6 = m95772.getFloat(4, f6);
                                }
                                q43Var.f9997 = f6;
                                float f7 = q43Var.f10001;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                    f7 = m95772.getFloat(6, f7);
                                }
                                q43Var.f10001 = f7;
                                float f8 = q43Var.f9995;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                    f8 = m95772.getFloat(7, f8);
                                }
                                q43Var.f9995 = f8;
                                float f9 = q43Var.f10000;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                    f9 = m95772.getFloat(5, f9);
                                }
                                q43Var.f10000 = f9;
                                int i9 = q43Var.f12023;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                    i9 = m95772.getInt(13, i9);
                                }
                                q43Var.f12023 = i9;
                            }
                            m95772.recycle();
                            arrayList.add(q43Var);
                            if (q43Var.getPathName() != null) {
                                aaVar.put(q43Var.getPathName(), q43Var);
                            }
                            s43Var3.f13348 = s43Var3.f13348;
                            i4 = 1;
                            z2 = false;
                        } else {
                            i2 = depth;
                            if ("clip-path".equals(name)) {
                                q43 q43Var2 = new q43();
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                    TypedArray m95773 = uv2.m9577(resources, theme, attributeSet, ji.f7829);
                                    String string4 = m95773.getString(0);
                                    if (string4 != null) {
                                        q43Var2.f12021 = string4;
                                    }
                                    String string5 = m95773.getString(1);
                                    if (string5 != null) {
                                        q43Var2.f12022 = gi.m5580(string5);
                                    }
                                    q43Var2.f12023 = !uv2.m9581(xmlPullParser, "fillType") ? 0 : m95773.getInt(2, 0);
                                    m95773.recycle();
                                }
                                arrayList.add(q43Var2);
                                if (q43Var2.getPathName() != null) {
                                    aaVar.put(q43Var2.getPathName(), q43Var2);
                                }
                                s43Var3.f13348 = s43Var3.f13348;
                            } else if ("group".equals(name)) {
                                o43 o43Var3 = new o43();
                                TypedArray m95774 = uv2.m9577(resources, theme, attributeSet, ji.f7834);
                                float f10 = o43Var3.f10547;
                                if (uv2.m9581(xmlPullParser, "rotation")) {
                                    f10 = m95774.getFloat(5, f10);
                                }
                                o43Var3.f10547 = f10;
                                i4 = 1;
                                o43Var3.f10540 = m95774.getFloat(1, o43Var3.f10540);
                                o43Var3.f10538 = m95774.getFloat(2, o43Var3.f10538);
                                float f11 = o43Var3.f10539;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                    f11 = m95774.getFloat(3, f11);
                                }
                                o43Var3.f10539 = f11;
                                float f12 = o43Var3.f10543;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                    f12 = m95774.getFloat(4, f12);
                                }
                                o43Var3.f10543 = f12;
                                float f13 = o43Var3.f10544;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                    f13 = m95774.getFloat(6, f13);
                                }
                                o43Var3.f10544 = f13;
                                float f14 = o43Var3.f10541;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                    f14 = m95774.getFloat(7, f14);
                                }
                                o43Var3.f10541 = f14;
                                String string6 = m95774.getString(0);
                                if (string6 != null) {
                                    o43Var3.f10537 = string6;
                                }
                                o43Var3.m7625();
                                m95774.recycle();
                                arrayList.add(o43Var3);
                                arrayDeque.push(o43Var3);
                                if (o43Var3.getGroupName() != null) {
                                    aaVar.put(o43Var3.getGroupName(), o43Var3);
                                }
                                s43Var3.f13348 = s43Var3.f13348;
                            }
                        }
                        i3 = i4;
                    } else {
                        i2 = depth;
                    }
                    i4 = 1;
                    i3 = i4;
                } else {
                    i2 = depth;
                    i3 = 1;
                    if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                        arrayDeque.pop();
                    }
                }
                eventType = xmlPullParser.next();
                i5 = i3;
                depth = i2;
            }
            if (z2) {
                throw new XmlPullParserException("no path defined");
            }
            this.f14440 = m9446(s43Var.f13349, s43Var.f13342);
            return;
        }
        colorStateList = null;
        if (colorStateList != null) {
        }
        boolean z3 = s43Var2.f13340;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
        }
        s43Var2.f13340 = z3;
        float f15 = r43Var.f12726;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
        }
        r43Var.f12726 = f15;
        float f22 = r43Var.f12719;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
        }
        r43Var.f12719 = f22;
        if (r43Var.f12726 > 0.0f) {
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.f8804;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f8804;
        return drawable != null ? drawable.isAutoMirrored() : this.f14438.f13340;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        Drawable drawable = this.f8804;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (!super.isStateful()) {
            s43 s43Var = this.f14438;
            if (s43Var != null) {
                r43 r43Var = s43Var.f13347;
                Boolean bool = r43Var.f12718;
                if (bool == null) {
                    bool = Boolean.valueOf(r43Var.f12727.mo7463());
                    r43Var.f12718 = bool;
                }
                if (bool.booleanValue() || ((colorStateList = this.f14438.f13349) != null && colorStateList.isStateful())) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.graphics.drawable.Drawable$ConstantState, i.s43] */
    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f8804;
        if (drawable != null) {
            drawable.mutate();
        } else if (!this.f14435 && super.mutate() == this) {
            s43 s43Var = this.f14438;
            ?? constantState = new Drawable.ConstantState();
            constantState.f13349 = null;
            constantState.f13342 = f14434;
            if (s43Var != null) {
                constantState.f13348 = s43Var.f13348;
                r43 r43Var = new r43(s43Var.f13347);
                constantState.f13347 = r43Var;
                if (s43Var.f13347.f12722 != null) {
                    r43Var.f12722 = new Paint(s43Var.f13347.f12722);
                }
                if (s43Var.f13347.f12724 != null) {
                    constantState.f13347.f12724 = new Paint(s43Var.f13347.f12724);
                }
                constantState.f13349 = s43Var.f13349;
                constantState.f13342 = s43Var.f13342;
                constantState.f13340 = s43Var.f13340;
            }
            this.f14438 = constantState;
            this.f14435 = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f8804;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = this.f8804;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        s43 s43Var = this.f14438;
        ColorStateList colorStateList = s43Var.f13349;
        if (colorStateList == null || (mode = s43Var.f13342) == null) {
            z = false;
        } else {
            this.f14440 = m9446(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        r43 r43Var = s43Var.f13347;
        Boolean bool = r43Var.f12718;
        if (bool == null) {
            bool = Boolean.valueOf(r43Var.f12727.mo7463());
            r43Var.f12718 = bool;
        }
        if (bool.booleanValue()) {
            boolean mo7462 = s43Var.f13347.f12727.mo7462(iArr);
            s43Var.f13338 |= mo7462;
            if (mo7462) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.f8804;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        Drawable drawable = this.f8804;
        if (drawable != null) {
            drawable.setAlpha(i2);
        } else if (this.f14438.f13347.getRootAlpha() != i2) {
            this.f14438.f13347.setRootAlpha(i2);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = this.f8804;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.f14438.f13340 = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f8804;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f14439 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i2) {
        Drawable drawable = this.f8804;
        if (drawable != null) {
            drawable.setTint(i2);
        } else {
            setTintList(ColorStateList.valueOf(i2));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f8804;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        s43 s43Var = this.f14438;
        if (s43Var.f13349 != colorStateList) {
            s43Var.f13349 = colorStateList;
            this.f14440 = m9446(colorStateList, s43Var.f13342);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f8804;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        s43 s43Var = this.f14438;
        if (s43Var.f13342 != mode) {
            s43Var.f13342 = mode;
            this.f14440 = m9446(s43Var.f13349, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f8804;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f8804;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final PorterDuffColorFilter m9446(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }
}
