package i;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Base64;
import com.google.android.flexbox.FlexItem;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class y92 {

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static HashSet f16649;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public List f16650;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public Object f16651;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public Object f16652;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final Object f16653;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public List f16654;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public List f16655;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public List f16656;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public Object f16657;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public boolean f16658;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f16659;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public Object f16660;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public y92() {
        this(ls0.f9117);
        this.f16659 = 1;
    }

    public y92(Canvas canvas, q72 q72Var) {
        this.f16659 = 0;
        this.f16660 = canvas;
        this.f16653 = q72Var;
    }

    public y92(ls0 ls0Var) {
        List m6857;
        this.f16659 = 1;
        this.f16660 = new ThreadLocal();
        this.f16653 = new ConcurrentHashMap();
        ph0 ph0Var = ls0Var.f9136;
        HashMap hashMap = new HashMap(ls0Var.f9135);
        this.f16658 = ls0Var.f9133;
        this.f16657 = ls0Var.f9134;
        boolean z = ls0Var.f9131;
        this.f16654 = ls0.m6856(ls0Var.f9137);
        this.f16655 = ls0.m6856(ls0Var.f9130);
        List m6856 = ls0.m6856(ls0Var.f9132);
        this.f16650 = m6856;
        if (ls0Var == ls0.f9117) {
            this.f16651 = ls0.f9119;
            this.f16652 = ls0.f9116;
            m6857 = ls0.f9118;
        } else {
            nw nwVar = new nw(hashMap, z, m6856);
            this.f16651 = nwVar;
            l51 l51Var = new l51(nwVar);
            this.f16652 = l51Var;
            m6857 = ls0Var.m6857(nwVar, l51Var);
        }
        this.f16656 = m6857;
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static void m10054(x72 x72Var, String str) {
        y82 m8140 = x72Var.f16637.m8140(str);
        if (m8140 != null) {
            if (!(m8140 instanceof x72)) {
                m10056("Gradient href attributes must point to other gradient elements", new Object[0]);
                return;
            }
            if (m8140 == x72Var) {
                m10056("Circular reference in gradient href attribute '%s'", str);
                return;
            }
            x72 x72Var2 = (x72) m8140;
            if (x72Var.f16120 == null) {
                x72Var.f16120 = x72Var2.f16120;
            }
            if (x72Var.f16121 == null) {
                x72Var.f16121 = x72Var2.f16121;
            }
            if (x72Var.f16118 == 0) {
                x72Var.f16118 = x72Var2.f16118;
            }
            if (x72Var.f16122.isEmpty()) {
                x72Var.f16122 = x72Var2.f16122;
            }
            try {
                if (x72Var instanceof x82) {
                    x82 x82Var = (x82) x72Var;
                    x82 x82Var2 = (x82) m8140;
                    if (x82Var.f16140 == null) {
                        x82Var.f16140 = x82Var2.f16140;
                    }
                    if (x82Var.f16141 == null) {
                        x82Var.f16141 = x82Var2.f16141;
                    }
                    if (x82Var.f16143 == null) {
                        x82Var.f16143 = x82Var2.f16143;
                    }
                    if (x82Var.f16142 == null) {
                        x82Var.f16142 = x82Var2.f16142;
                    }
                } else {
                    m10055((b92) x72Var, (b92) m8140);
                }
            } catch (ClassCastException unused) {
            }
            String str2 = x72Var2.f16119;
            if (str2 != null) {
                m10054(x72Var, str2);
            }
        }
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static void m10055(b92 b92Var, b92 b92Var2) {
        if (b92Var.f3088 == null) {
            b92Var.f3088 = b92Var2.f3088;
        }
        if (b92Var.f3089 == null) {
            b92Var.f3089 = b92Var2.f3089;
        }
        if (b92Var.f3091 == null) {
            b92Var.f3091 = b92Var2.f3091;
        }
        if (b92Var.f3090 == null) {
            b92Var.f3090 = b92Var2.f3090;
        }
        if (b92Var.f3087 == null) {
            b92Var.f3087 = b92Var2.f3087;
        }
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static void m10056(String str, Object... objArr) {
        String.format(str, objArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0059, code lost:
    
        if (r7 == 9) goto L25;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x0068. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0070  */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Matrix m10057(q72 q72Var, q72 q72Var2, yx1 yx1Var) {
        xx1 xx1Var;
        float f;
        float f2;
        Matrix matrix = new Matrix();
        if (yx1Var != null && (xx1Var = yx1Var.f17011) != null) {
            float f3 = q72Var.f12078 / q72Var2.f12078;
            float f4 = q72Var.f12077 / q72Var2.f12077;
            float f5 = -q72Var2.f12075;
            float f6 = -q72Var2.f12076;
            if (yx1Var.equals(yx1.f17009)) {
                matrix.preTranslate(q72Var.f12075, q72Var.f12076);
                matrix.preScale(f3, f4);
            } else {
                float max = yx1Var.f17010 == 2 ? Math.max(f3, f4) : Math.min(f3, f4);
                float f7 = q72Var.f12078 / max;
                float f8 = q72Var.f12077 / max;
                int ordinal = xx1Var.ordinal();
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        if (ordinal != 5) {
                            if (ordinal != 6) {
                                if (ordinal != 8) {
                                }
                            }
                        }
                    }
                    f = q72Var2.f12078 - f7;
                    f5 -= f;
                    switch (xx1Var.ordinal()) {
                        case 4:
                        case 5:
                        case 6:
                            f2 = (q72Var2.f12077 - f8) / 2.0f;
                            f6 -= f2;
                            break;
                        case 7:
                        case 8:
                        case 9:
                            f2 = q72Var2.f12077 - f8;
                            f6 -= f2;
                            break;
                    }
                    matrix.preTranslate(q72Var.f12075, q72Var.f12076);
                    matrix.preScale(max, max);
                }
                f = (q72Var2.f12078 - f7) / 2.0f;
                f5 -= f;
                switch (xx1Var.ordinal()) {
                }
                matrix.preTranslate(q72Var.f12075, q72Var.f12076);
                matrix.preScale(max, max);
            }
            matrix.preTranslate(f5, f6);
        }
        return matrix;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static int m10058(float f) {
        int i2 = (int) (f * 256.0f);
        if (i2 < 0) {
            return 0;
        }
        if (i2 > 255) {
            return 255;
        }
        return i2;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static Typeface m10059(String str, Integer num, int i2) {
        Typeface typeface;
        int i3 = 0;
        boolean z = i2 == 2;
        if (num.intValue() > 500) {
            i3 = z ? 3 : 1;
        } else if (z) {
            i3 = 2;
        }
        if (str.equals("serif")) {
            typeface = Typeface.SERIF;
        } else {
            if (!str.equals("sans-serif")) {
                if (str.equals("monospace")) {
                    typeface = Typeface.MONOSPACE;
                } else if (!str.equals("cursive") && !str.equals("fantasy")) {
                    return null;
                }
            }
            typeface = Typeface.SANS_SERIF;
        }
        return Typeface.create(typeface, i3);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m10060(float f, float f2, float f3, float f4, float f5, boolean z, boolean z2, float f6, float f7, j82 j82Var) {
        float f8;
        float f9;
        double d;
        if (f == f6 && f2 == f7) {
            return;
        }
        if (f3 == 0.0f || f4 == 0.0f) {
            j82Var.mo5553(f6, f7);
            return;
        }
        float abs = Math.abs(f3);
        float abs2 = Math.abs(f4);
        double radians = (float) Math.toRadians(f5 % 360.0d);
        double cos = Math.cos(radians);
        double sin = Math.sin(radians);
        double d2 = (f - f6) / 2.0d;
        double d3 = (f2 - f7) / 2.0d;
        double d4 = (sin * d3) + (cos * d2);
        double d5 = (d3 * cos) + ((-sin) * d2);
        double d6 = abs * abs;
        double d7 = abs2 * abs2;
        double d8 = d4 * d4;
        double d9 = d5 * d5;
        double d10 = (d9 / d7) + (d8 / d6);
        if (d10 > 1.0d) {
            float sqrt = ((float) Math.sqrt(d10)) * abs;
            float sqrt2 = ((float) Math.sqrt(d10)) * abs2;
            f8 = sqrt;
            f9 = sqrt2;
            d = sqrt2 * sqrt2;
            d6 = sqrt * sqrt;
        } else {
            f8 = abs;
            f9 = abs2;
            d = d7;
        }
        double d11 = d6;
        double d12 = z == z2 ? -1.0d : 1.0d;
        double d13 = d9 * d11;
        double d14 = (d11 * d) - d13;
        double d15 = d * d8;
        double d16 = (d14 - d15) / (d13 + d15);
        if (d16 < 0.0d) {
            d16 = 0.0d;
        }
        double sqrt3 = Math.sqrt(d16) * d12;
        double d17 = f8;
        double d18 = d17 * d5;
        double d19 = f9;
        double d20 = (d18 / d19) * sqrt3;
        double d21 = sqrt3 * (-((d19 * d4) / d17));
        double d22 = ((cos * d20) - (sin * d21)) + ((f + f6) / 2.0d);
        double d23 = (cos * d21) + (sin * d20) + ((f2 + f7) / 2.0d);
        double d24 = (d4 - d20) / d17;
        double d25 = (d5 - d21) / d19;
        double d26 = ((-d4) - d20) / d17;
        double d27 = ((-d5) - d21) / d19;
        double d28 = (d25 * d25) + (d24 * d24);
        double degrees = Math.toDegrees(Math.acos(d24 / Math.sqrt(d28)) * (d25 < 0.0d ? -1.0d : 1.0d));
        double degrees2 = Math.toDegrees(Math.acos(((d25 * d27) + (d24 * d26)) / Math.sqrt(((d27 * d27) + (d26 * d26)) * d28)) * ((d24 * d27) - (d25 * d26) >= 0.0d ? 1.0d : -1.0d));
        if (z2) {
            if (degrees2 < 0.0d) {
                degrees2 += 360.0d;
            }
        } else if (degrees2 > 0.0d) {
            degrees2 -= 360.0d;
        }
        double d29 = degrees2 % 360.0d;
        int ceil = (int) Math.ceil(Math.abs(d29) / 90.0d);
        double radians2 = Math.toRadians(degrees % 360.0d);
        double radians3 = (float) (Math.toRadians(d29) / ceil);
        double d30 = radians3 / 2.0d;
        double sin2 = (Math.sin(d30) * 1.3333333333333333d) / (Math.cos(d30) + 1.0d);
        int i2 = ceil * 6;
        float[] fArr = new float[i2];
        int i3 = 0;
        int i4 = 0;
        while (i3 < ceil) {
            int i5 = i3;
            int i6 = i4;
            double d31 = radians2 + (i3 * r6);
            double cos2 = Math.cos(d31);
            double sin3 = Math.sin(d31);
            fArr[i6] = (float) (cos2 - (sin2 * sin3));
            fArr[i6 + 1] = (float) ((cos2 * sin2) + sin3);
            double d32 = d31 + radians3;
            double cos3 = Math.cos(d32);
            double d33 = radians3;
            double sin4 = Math.sin(d32);
            fArr[i6 + 2] = (float) ((sin2 * sin4) + cos3);
            fArr[i6 + 3] = (float) (sin4 - (sin2 * cos3));
            fArr[i6 + 4] = (float) cos3;
            i4 = i6 + 6;
            fArr[i6 + 5] = (float) sin4;
            i3 = i5 + 1;
            ceil = ceil;
            radians3 = d33;
        }
        Matrix matrix = new Matrix();
        matrix.postScale(f8, f9);
        matrix.postRotate(f5);
        matrix.postTranslate((float) d22, (float) d23);
        matrix.mapPoints(fArr);
        fArr[i2 - 2] = f6;
        fArr[i2 - 1] = f7;
        for (int i7 = 0; i7 < i2; i7 += 6) {
            j82Var.mo5562(fArr[i7], fArr[i7 + 1], fArr[i7 + 2], fArr[i7 + 3], fArr[i7 + 4], fArr[i7 + 5]);
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static q72 m10061(Path path) {
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        return new q72(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public static boolean m10062(q82 q82Var, long j) {
        return (q82Var.f12089 & j) != 0;
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static void m10063(k82 k82Var, String str) {
        y82 m8140 = k82Var.f16637.m8140(str);
        if (m8140 != null) {
            if (!(m8140 instanceof k82)) {
                m10056("Pattern href attributes must point to other pattern elements", new Object[0]);
                return;
            }
            if (m8140 == k82Var) {
                m10056("Circular reference in pattern href attribute '%s'", str);
                return;
            }
            k82 k82Var2 = (k82) m8140;
            if (k82Var.f8269 == null) {
                k82Var.f8269 = k82Var2.f8269;
            }
            if (k82Var.f8266 == null) {
                k82Var.f8266 = k82Var2.f8266;
            }
            if (k82Var.f8267 == null) {
                k82Var.f8267 = k82Var2.f8267;
            }
            if (k82Var.f8268 == null) {
                k82Var.f8268 = k82Var2.f8268;
            }
            if (k82Var.f8272 == null) {
                k82Var.f8272 = k82Var2.f8272;
            }
            if (k82Var.f8273 == null) {
                k82Var.f8273 = k82Var2.f8273;
            }
            if (k82Var.f8271 == null) {
                k82Var.f8271 = k82Var2.f8271;
            }
            if (k82Var.f13872.isEmpty()) {
                k82Var.f13872 = k82Var2.f13872;
            }
            if (k82Var.f3613 == null) {
                k82Var.f3613 = k82Var2.f3613;
            }
            if (k82Var.f2606 == null) {
                k82Var.f2606 = k82Var2.f2606;
            }
            String str2 = k82Var2.f8270;
            if (str2 != null) {
                m10063(k82Var, str2);
            }
        }
    }

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public static void m10064(w92 w92Var, boolean z, z82 z82Var) {
        t72 t72Var;
        q82 q82Var = w92Var.f15645;
        float floatValue = (z ? q82Var.f12092 : q82Var.f12086).floatValue();
        if (z82Var instanceof t72) {
            t72Var = (t72) z82Var;
        } else if (!(z82Var instanceof u72)) {
            return;
        } else {
            t72Var = w92Var.f15645.f12102;
        }
        (z ? w92Var.f15647 : w92Var.f15642).setColor(t72Var.f13846 | (m10058(floatValue) << 24));
    }

    public Object O(String str, Type type) {
        yv2<?> yv2Var = yv2.get(type);
        if (str == null) {
            return null;
        }
        return m10090(new StringReader(str), yv2Var);
    }

    public String toString() {
        if (this.f16659 != 1) {
            return super.toString();
        }
        return "{serializeNulls:false,factories:" + this.f16656 + ",instanceCreators:" + ((nw) this.f16651) + "}";
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public void m10065(j92 j92Var, StringBuilder sb) {
        Iterator it = j92Var.f13872.iterator();
        boolean z = true;
        while (it.hasNext()) {
            y82 y82Var = (y82) it.next();
            if (y82Var instanceof j92) {
                m10065((j92) y82Var, sb);
            } else if (y82Var instanceof m92) {
                sb.append(m10099(((m92) y82Var).f9489, z, !it.hasNext()));
            }
            z = false;
        }
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public void m10066(Path path) {
        w92 w92Var = (w92) this.f16652;
        int i2 = w92Var.f15645.f12114;
        Canvas canvas = (Canvas) this.f16660;
        if (i2 != 2) {
            canvas.drawPath(path, w92Var.f15642);
            return;
        }
        Matrix matrix = canvas.getMatrix();
        Path path2 = new Path();
        path.transform(matrix, path2);
        ((Canvas) this.f16660).setMatrix(new Matrix());
        Shader shader = ((w92) this.f16652).f15642.getShader();
        Matrix matrix2 = new Matrix();
        if (shader != null) {
            shader.getLocalMatrix(matrix2);
            Matrix matrix3 = new Matrix(matrix2);
            matrix3.postConcat(matrix);
            shader.setLocalMatrix(matrix3);
        }
        ((Canvas) this.f16660).drawPath(path2, ((w92) this.f16652).f15642);
        ((Canvas) this.f16660).setMatrix(matrix);
        if (shader != null) {
            shader.setLocalMatrix(matrix2);
        }
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public void m10067() {
        try {
            Bitmap createBitmap = Bitmap.createBitmap(((Canvas) this.f16660).getWidth(), ((Canvas) this.f16660).getHeight(), Bitmap.Config.ARGB_8888);
            ((Stack) this.f16650).push(createBitmap);
            Canvas canvas = new Canvas(createBitmap);
            canvas.setMatrix(((Canvas) this.f16660).getMatrix());
            this.f16660 = canvas;
        } catch (OutOfMemoryError e) {
            m10056("Not enough memory to create temporary bitmaps for mask processing", new Object[0]);
            throw e;
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public boolean m10068() {
        Boolean bool = ((w92) this.f16652).f15645.f12096;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x01a2  */
    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m10069(v82 v82Var, Path path) {
        float f;
        float f2;
        float f3;
        float f4;
        boolean z;
        boolean z2;
        float floor;
        float m8367;
        float f5;
        z82 z82Var = ((w92) this.f16652).f15645.f12090;
        if (z82Var instanceof h82) {
            y82 m8140 = ((p92) this.f16651).m8140(((h82) z82Var).f6514);
            if (m8140 instanceof k82) {
                k82 k82Var = (k82) m8140;
                Boolean bool = k82Var.f8269;
                boolean z3 = bool != null && bool.booleanValue();
                String str = k82Var.f8270;
                if (str != null) {
                    m10063(k82Var, str);
                }
                c82 c82Var = k82Var.f8268;
                if (z3) {
                    f2 = c82Var != null ? c82Var.m3935(this) : 0.0f;
                    c82 c82Var2 = k82Var.f8272;
                    f3 = c82Var2 != null ? c82Var2.m3933(this) : 0.0f;
                    c82 c82Var3 = k82Var.f8273;
                    f4 = c82Var3 != null ? c82Var3.m3935(this) : 0.0f;
                    c82 c82Var4 = k82Var.f8271;
                    f = c82Var4 != null ? c82Var4.m3933(this) : 0.0f;
                } else {
                    float m3937 = c82Var != null ? c82Var.m3937(this, 1.0f) : 0.0f;
                    c82 c82Var5 = k82Var.f8272;
                    float m39372 = c82Var5 != null ? c82Var5.m3937(this, 1.0f) : 0.0f;
                    c82 c82Var6 = k82Var.f8273;
                    float m39373 = c82Var6 != null ? c82Var6.m3937(this, 1.0f) : 0.0f;
                    c82 c82Var7 = k82Var.f8271;
                    float m39374 = c82Var7 != null ? c82Var7.m3937(this, 1.0f) : 0.0f;
                    q72 q72Var = v82Var.f15062;
                    float f6 = q72Var.f12075;
                    float f7 = q72Var.f12078;
                    float f8 = (m3937 * f7) + f6;
                    float f9 = q72Var.f12076;
                    float f10 = q72Var.f12077;
                    float f11 = m39373 * f7;
                    f = m39374 * f10;
                    f2 = f8;
                    f3 = (m39372 * f10) + f9;
                    f4 = f11;
                }
                if (f4 == 0.0f || f == 0.0f) {
                    return;
                }
                yx1 yx1Var = k82Var.f2606;
                if (yx1Var == null) {
                    yx1Var = yx1.f17008;
                }
                m10097();
                ((Canvas) this.f16660).clipPath(path);
                w92 w92Var = new w92();
                m10093(w92Var, q82.m8372());
                w92Var.f15645.f12105 = Boolean.FALSE;
                m10086(k82Var, w92Var);
                this.f16652 = w92Var;
                q72 q72Var2 = v82Var.f15062;
                Matrix matrix = k82Var.f8267;
                if (matrix != null) {
                    ((Canvas) this.f16660).concat(matrix);
                    Matrix matrix2 = new Matrix();
                    if (k82Var.f8267.invert(matrix2)) {
                        q72 q72Var3 = v82Var.f15062;
                        float f12 = q72Var3.f12075;
                        float f13 = q72Var3.f12076;
                        q72 q72Var4 = v82Var.f15062;
                        z = false;
                        float f14 = q72Var4.f12076;
                        q72 q72Var5 = v82Var.f15062;
                        z2 = true;
                        float[] fArr = {f12, f13, q72Var3.m8368(), f14, q72Var4.m8368(), v82Var.f15062.m8367(), q72Var5.f12075, q72Var5.m8367()};
                        matrix2.mapPoints(fArr);
                        float f15 = fArr[0];
                        float f16 = fArr[1];
                        RectF rectF = new RectF(f15, f16, f15, f16);
                        int i2 = 2;
                        while (true) {
                            f5 = rectF.left;
                            if (i2 > 6) {
                                break;
                            }
                            float f17 = fArr[i2];
                            if (f17 < f5) {
                                rectF.left = f17;
                            }
                            if (f17 > rectF.right) {
                                rectF.right = f17;
                            }
                            float f18 = fArr[i2 + 1];
                            if (f18 < rectF.top) {
                                rectF.top = f18;
                            }
                            if (f18 > rectF.bottom) {
                                rectF.bottom = f18;
                            }
                            i2 += 2;
                        }
                        float f19 = rectF.top;
                        q72Var2 = new q72(f5, f19, rectF.right - f5, rectF.bottom - f19);
                        float floor2 = (((float) Math.floor((q72Var2.f12075 - f2) / f4)) * f4) + f2;
                        float m8368 = q72Var2.m8368();
                        m8367 = q72Var2.m8367();
                        q72 q72Var6 = new q72(0.0f, 0.0f, f4, f);
                        for (floor = (((float) Math.floor((q72Var2.f12076 - f3) / f)) * f) + f3; floor < m8367; floor += f) {
                            for (float f20 = floor2; f20 < m8368; f20 += f4) {
                                q72Var6.f12075 = f20;
                                q72Var6.f12076 = floor;
                                m10097();
                                if (!((w92) this.f16652).f15645.f12105.booleanValue()) {
                                    m10105(q72Var6.f12075, q72Var6.f12076, q72Var6.f12078, q72Var6.f12077);
                                }
                                q72 q72Var7 = k82Var.f3613;
                                if (q72Var7 != null) {
                                    ((Canvas) this.f16660).concat(m10057(q72Var6, q72Var7, yx1Var));
                                } else {
                                    Boolean bool2 = k82Var.f8266;
                                    boolean z4 = (bool2 == null || bool2.booleanValue()) ? z2 : z;
                                    ((Canvas) this.f16660).translate(f20, floor);
                                    if (!z4) {
                                        Canvas canvas = (Canvas) this.f16660;
                                        q72 q72Var8 = v82Var.f15062;
                                        canvas.scale(q72Var8.f12078, q72Var8.f12077);
                                    }
                                }
                                boolean m10108 = m10108();
                                Iterator it = k82Var.f13872.iterator();
                                while (it.hasNext()) {
                                    m10102((y82) it.next());
                                }
                                if (m10108) {
                                    m10076(k82Var);
                                }
                                m10096();
                            }
                        }
                        m10096();
                        return;
                    }
                }
                z = false;
                z2 = true;
                float floor22 = (((float) Math.floor((q72Var2.f12075 - f2) / f4)) * f4) + f2;
                float m83682 = q72Var2.m8368();
                m8367 = q72Var2.m8367();
                q72 q72Var62 = new q72(0.0f, 0.0f, f4, f);
                while (floor < m8367) {
                }
                m10096();
                return;
            }
        }
        ((Canvas) this.f16660).drawPath(path, ((w92) this.f16652).f15647);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c5, code lost:
    
        if (r1 != false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0169, code lost:
    
        m10076(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0167, code lost:
    
        if (r1 != false) goto L79;
     */
    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m10070(j92 j92Var, b23 b23Var) {
        float f;
        float f2;
        float f3;
        v82 v82Var;
        int i2;
        if (m10068()) {
            Iterator it = j92Var.f13872.iterator();
            boolean z = true;
            while (it.hasNext()) {
                y82 y82Var = (y82) it.next();
                if (y82Var instanceof m92) {
                    b23Var.mo3659(m10099(((m92) y82Var).f9489, z, !it.hasNext()));
                } else if (b23Var.mo3657((j92) y82Var)) {
                    if (y82Var instanceof k92) {
                        m10097();
                        k92 k92Var = (k92) y82Var;
                        m10110(k92Var, (w92) this.f16652);
                        if (m10068() && m10109()) {
                            y82 m8140 = k92Var.f16637.m8140(k92Var.f8290);
                            if (m8140 == null) {
                                m10056("TextPath reference '%s' not found", k92Var.f8290);
                            } else {
                                i82 i82Var = (i82) m8140;
                                s92 s92Var = new s92(i82Var.f7080);
                                Matrix matrix = i82Var.f16617;
                                Path path = s92Var.f13404;
                                if (matrix != null) {
                                    path.transform(matrix);
                                }
                                PathMeasure pathMeasure = new PathMeasure(path, false);
                                c82 c82Var = k92Var.f8292;
                                r3 = c82Var != null ? c82Var.m3937(this, pathMeasure.getLength()) : 0.0f;
                                q82 q82Var = ((w92) this.f16652).f15645;
                                int i3 = (q82Var.f12113 == 1 || (i2 = q82Var.f12111) == 2) ? q82Var.f12111 : i2 == 1 ? 3 : 1;
                                if (i3 != 1) {
                                    float m10072 = m10072(k92Var);
                                    if (i3 == 2) {
                                        m10072 /= 2.0f;
                                    }
                                    r3 -= m10072;
                                }
                                m10074(k92Var.f8291);
                                boolean m10108 = m10108();
                                m10070(k92Var, new t92(this, path, r3));
                                v82Var = k92Var;
                            }
                        }
                        m10096();
                    } else {
                        if (y82Var instanceof g92) {
                            m10097();
                            g92 g92Var = (g92) y82Var;
                            m10110(g92Var, (w92) this.f16652);
                            if (m10068()) {
                                boolean z2 = b23Var instanceof u92;
                                if (z2) {
                                    ArrayList arrayList = g92Var.f8885;
                                    float m3935 = (arrayList == null || arrayList.size() == 0) ? ((u92) b23Var).f14527 : ((c82) g92Var.f8885.get(0)).m3935(this);
                                    ArrayList arrayList2 = g92Var.f8887;
                                    f2 = (arrayList2 == null || arrayList2.size() == 0) ? ((u92) b23Var).f14529 : ((c82) g92Var.f8887.get(0)).m3933(this);
                                    ArrayList arrayList3 = g92Var.f8886;
                                    f3 = (arrayList3 == null || arrayList3.size() == 0) ? 0.0f : ((c82) g92Var.f8886.get(0)).m3935(this);
                                    ArrayList arrayList4 = g92Var.f8884;
                                    if (arrayList4 != null && arrayList4.size() != 0) {
                                        r3 = ((c82) g92Var.f8884.get(0)).m3933(this);
                                    }
                                    float f4 = m3935;
                                    f = r3;
                                    r3 = f4;
                                } else {
                                    f = 0.0f;
                                    f2 = 0.0f;
                                    f3 = 0.0f;
                                }
                                m10074(g92Var.f6016);
                                if (z2) {
                                    u92 u92Var = (u92) b23Var;
                                    u92Var.f14527 = r3 + f3;
                                    u92Var.f14529 = f2 + f;
                                }
                                boolean m101082 = m10108();
                                m10070(g92Var, b23Var);
                                v82Var = g92Var;
                            }
                        } else if (y82Var instanceof f92) {
                            m10097();
                            f92 f92Var = (f92) y82Var;
                            m10110(f92Var, (w92) this.f16652);
                            if (m10068()) {
                                m10074(f92Var.f5450);
                                y82 m81402 = y82Var.f16637.m8140(f92Var.f5449);
                                if (m81402 == null || !(m81402 instanceof j92)) {
                                    m10056("Tref reference '%s' not found", f92Var.f5449);
                                } else {
                                    StringBuilder sb = new StringBuilder();
                                    m10065((j92) m81402, sb);
                                    if (sb.length() > 0) {
                                        b23Var.mo3659(sb.toString());
                                    }
                                }
                            }
                        }
                        m10096();
                    }
                }
                z = false;
            }
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public void m10071(v82 v82Var, q72 q72Var) {
        String str = ((w92) this.f16652).f15645.f12094;
        if (str != null) {
            y82 m8140 = v82Var.f16637.m8140(str);
            if (m8140 == null) {
                m10056("ClipPath reference '%s' not found", ((w92) this.f16652).f15645.f12094);
                return;
            }
            s72 s72Var = (s72) m8140;
            if (s72Var.f13872.isEmpty()) {
                ((Canvas) this.f16660).clipRect(0, 0, 0, 0);
                return;
            }
            Boolean bool = s72Var.f13381;
            boolean z = bool == null || bool.booleanValue();
            if (!(v82Var instanceof z72) || z) {
                ((Canvas) this.f16660).save();
                ((Stack) this.f16656).push((w92) this.f16652);
                this.f16652 = (w92) ((w92) this.f16652).clone();
                if (!z) {
                    Matrix matrix = new Matrix();
                    matrix.preTranslate(q72Var.f12075, q72Var.f12076);
                    matrix.preScale(q72Var.f12078, q72Var.f12077);
                    ((Canvas) this.f16660).concat(matrix);
                }
                Matrix matrix2 = s72Var.f17174;
                if (matrix2 != null) {
                    ((Canvas) this.f16660).concat(matrix2);
                }
                this.f16652 = m10091(s72Var);
                m10071(s72Var, s72Var.f15062);
                Path path = new Path();
                Iterator it = s72Var.f13872.iterator();
                while (it.hasNext()) {
                    m10075((y82) it.next(), true, path, new Matrix());
                }
                ((Canvas) this.f16660).clipPath(path);
                ((Canvas) this.f16660).restore();
                this.f16652 = (w92) ((Stack) this.f16656).pop();
            }
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public float m10072(j92 j92Var) {
        x92 x92Var = new x92(this);
        m10070(j92Var, x92Var);
        return x92Var.f16151;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public void m10073(boolean z, q72 q72Var, h82 h82Var) {
        float f;
        w92 w92Var;
        z82 z82Var;
        float f2;
        float m3937;
        float f3;
        float m39372;
        float m39373;
        float m39374;
        float m39375;
        float f4;
        y82 m8140 = ((p92) this.f16651).m8140(h82Var.f6514);
        if (m8140 == null) {
            m10056("%s reference '%s' not found", z ? "Fill" : "Stroke", h82Var.f6514);
            z82Var = h82Var.f6515;
            w92Var = (w92) this.f16652;
            if (z82Var == null) {
                if (z) {
                    w92Var.f15646 = false;
                    return;
                } else {
                    w92Var.f15648 = false;
                    return;
                }
            }
        } else {
            boolean z2 = m8140 instanceof x82;
            t72 t72Var = t72.f13845;
            if (z2) {
                x82 x82Var = (x82) m8140;
                String str = x82Var.f16119;
                if (str != null) {
                    m10054(x82Var, str);
                }
                Boolean bool = x82Var.f16120;
                boolean z3 = bool != null && bool.booleanValue();
                w92 w92Var2 = (w92) this.f16652;
                Paint paint = z ? w92Var2.f15647 : w92Var2.f15642;
                if (z3) {
                    q72 q72Var2 = w92Var2.f15644;
                    if (q72Var2 == null) {
                        q72Var2 = w92Var2.f15643;
                    }
                    c82 c82Var = x82Var.f16140;
                    m39372 = c82Var != null ? c82Var.m3935(this) : 0.0f;
                    f = 0.0f;
                    c82 c82Var2 = x82Var.f16141;
                    m39373 = c82Var2 != null ? c82Var2.m3933(this) : 0.0f;
                    c82 c82Var3 = x82Var.f16143;
                    m39374 = c82Var3 != null ? c82Var3.m3935(this) : q72Var2.f12078;
                    c82 c82Var4 = x82Var.f16142;
                    if (c82Var4 != null) {
                        m39375 = c82Var4.m3933(this);
                        f4 = m39375;
                    }
                    f4 = f;
                } else {
                    f = 0.0f;
                    c82 c82Var5 = x82Var.f16140;
                    m39372 = c82Var5 != null ? c82Var5.m3937(this, 1.0f) : 0.0f;
                    c82 c82Var6 = x82Var.f16141;
                    m39373 = c82Var6 != null ? c82Var6.m3937(this, 1.0f) : 0.0f;
                    c82 c82Var7 = x82Var.f16143;
                    m39374 = c82Var7 != null ? c82Var7.m3937(this, 1.0f) : 1.0f;
                    c82 c82Var8 = x82Var.f16142;
                    if (c82Var8 != null) {
                        m39375 = c82Var8.m3937(this, 1.0f);
                        f4 = m39375;
                    }
                    f4 = f;
                }
                float f5 = m39374;
                float f6 = m39373;
                float f7 = m39372;
                m10097();
                this.f16652 = m10091(x82Var);
                Matrix matrix = new Matrix();
                if (!z3) {
                    matrix.preTranslate(q72Var.f12075, q72Var.f12076);
                    matrix.preScale(q72Var.f12078, q72Var.f12077);
                }
                Matrix matrix2 = x82Var.f16121;
                if (matrix2 != null) {
                    matrix.preConcat(matrix2);
                }
                int size = x82Var.f16122.size();
                if (size == 0) {
                    m10096();
                    w92 w92Var3 = (w92) this.f16652;
                    if (z) {
                        w92Var3.f15646 = false;
                    } else {
                        w92Var3.f15648 = false;
                    }
                } else {
                    int[] iArr = new int[size];
                    float[] fArr = new float[size];
                    Iterator it = x82Var.f16122.iterator();
                    int i2 = 0;
                    float f8 = -1.0f;
                    while (it.hasNext()) {
                        p82 p82Var = (p82) ((y82) it.next());
                        if (i2 == 0 || p82Var.f11567.floatValue() >= f8) {
                            fArr[i2] = p82Var.f11567.floatValue();
                            f8 = p82Var.f11567.floatValue();
                        } else {
                            fArr[i2] = f8;
                        }
                        m10097();
                        m10110(p82Var, (w92) this.f16652);
                        q82 q82Var = ((w92) this.f16652).f15645;
                        t72 t72Var2 = (t72) q82Var.f12100;
                        if (t72Var2 == null) {
                            t72Var2 = t72Var;
                        }
                        iArr[i2] = (m10058(q82Var.f12101.floatValue()) << 24) | t72Var2.f13846;
                        i2++;
                        m10096();
                    }
                    if ((f7 == f5 && f6 == f4) || size == 1) {
                        m10096();
                        paint.setColor(iArr[size - 1]);
                    } else {
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        int i3 = x82Var.f16118;
                        if (i3 != 0) {
                            if (i3 == 2) {
                                tileMode = Shader.TileMode.MIRROR;
                            } else if (i3 == 3) {
                                tileMode = Shader.TileMode.REPEAT;
                            }
                        }
                        m10096();
                        LinearGradient linearGradient = new LinearGradient(f7, f6, f5, f4, iArr, fArr, tileMode);
                        linearGradient.setLocalMatrix(matrix);
                        paint.setShader(linearGradient);
                    }
                }
            } else {
                f = 0.0f;
            }
            if (m8140 instanceof b92) {
                b92 b92Var = (b92) m8140;
                String str2 = b92Var.f16119;
                if (str2 != null) {
                    m10054(b92Var, str2);
                }
                Boolean bool2 = b92Var.f16120;
                boolean z4 = bool2 != null && bool2.booleanValue();
                w92 w92Var4 = (w92) this.f16652;
                Paint paint2 = z ? w92Var4.f15647 : w92Var4.f15642;
                if (z4) {
                    c82 c82Var9 = new c82(50.0f, 9);
                    c82 c82Var10 = b92Var.f3088;
                    float m3935 = c82Var10 != null ? c82Var10.m3935(this) : c82Var9.m3935(this);
                    c82 c82Var11 = b92Var.f3089;
                    float m3933 = c82Var11 != null ? c82Var11.m3933(this) : c82Var9.m3933(this);
                    c82 c82Var12 = b92Var.f3091;
                    m3937 = c82Var12 != null ? c82Var12.m3938(this) : c82Var9.m3938(this);
                    f2 = m3935;
                    f3 = m3933;
                } else {
                    c82 c82Var13 = b92Var.f3088;
                    float m39376 = c82Var13 != null ? c82Var13.m3937(this, 1.0f) : 0.5f;
                    c82 c82Var14 = b92Var.f3089;
                    float m39377 = c82Var14 != null ? c82Var14.m3937(this, 1.0f) : 0.5f;
                    c82 c82Var15 = b92Var.f3091;
                    f2 = m39376;
                    m3937 = c82Var15 != null ? c82Var15.m3937(this, 1.0f) : 0.5f;
                    f3 = m39377;
                }
                m10097();
                this.f16652 = m10091(b92Var);
                Matrix matrix3 = new Matrix();
                if (!z4) {
                    matrix3.preTranslate(q72Var.f12075, q72Var.f12076);
                    matrix3.preScale(q72Var.f12078, q72Var.f12077);
                }
                Matrix matrix4 = b92Var.f16121;
                if (matrix4 != null) {
                    matrix3.preConcat(matrix4);
                }
                int size2 = b92Var.f16122.size();
                if (size2 == 0) {
                    m10096();
                    w92 w92Var5 = (w92) this.f16652;
                    if (z) {
                        w92Var5.f15646 = false;
                    } else {
                        w92Var5.f15648 = false;
                    }
                } else {
                    int[] iArr2 = new int[size2];
                    float[] fArr2 = new float[size2];
                    Iterator it2 = b92Var.f16122.iterator();
                    int i4 = 0;
                    float f9 = -1.0f;
                    while (it2.hasNext()) {
                        p82 p82Var2 = (p82) ((y82) it2.next());
                        if (i4 == 0 || p82Var2.f11567.floatValue() >= f9) {
                            fArr2[i4] = p82Var2.f11567.floatValue();
                            f9 = p82Var2.f11567.floatValue();
                        } else {
                            fArr2[i4] = f9;
                        }
                        m10097();
                        m10110(p82Var2, (w92) this.f16652);
                        q82 q82Var2 = ((w92) this.f16652).f15645;
                        t72 t72Var3 = (t72) q82Var2.f12100;
                        if (t72Var3 == null) {
                            t72Var3 = t72Var;
                        }
                        iArr2[i4] = (m10058(q82Var2.f12101.floatValue()) << 24) | t72Var3.f13846;
                        i4++;
                        m10096();
                    }
                    if (m3937 == f || size2 == 1) {
                        m10096();
                        paint2.setColor(iArr2[size2 - 1]);
                    } else {
                        Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                        int i5 = b92Var.f16118;
                        if (i5 != 0) {
                            if (i5 == 2) {
                                tileMode2 = Shader.TileMode.MIRROR;
                            } else if (i5 == 3) {
                                tileMode2 = Shader.TileMode.REPEAT;
                            }
                        }
                        m10096();
                        RadialGradient radialGradient = new RadialGradient(f2, f3, m3937, iArr2, fArr2, tileMode2);
                        radialGradient.setLocalMatrix(matrix3);
                        paint2.setShader(radialGradient);
                    }
                }
            }
            if (!(m8140 instanceof o82)) {
                return;
            }
            o82 o82Var = (o82) m8140;
            boolean m10062 = m10062(o82Var.f15605, 2147483648L);
            if (z) {
                if (m10062) {
                    w92 w92Var6 = (w92) this.f16652;
                    q82 q82Var3 = w92Var6.f15645;
                    z82 z82Var2 = o82Var.f15605.f12093;
                    q82Var3.f12090 = z82Var2;
                    w92Var6.f15646 = z82Var2 != null;
                }
                if (m10062(o82Var.f15605, 4294967296L)) {
                    ((w92) this.f16652).f15645.f12092 = o82Var.f15605.f12122;
                }
                if (!m10062(o82Var.f15605, 6442450944L)) {
                    return;
                }
                w92Var = (w92) this.f16652;
                z82Var = w92Var.f15645.f12090;
            } else {
                if (m10062) {
                    w92 w92Var7 = (w92) this.f16652;
                    q82 q82Var4 = w92Var7.f15645;
                    z82 z82Var3 = o82Var.f15605.f12093;
                    q82Var4.f12091 = z82Var3;
                    w92Var7.f15648 = z82Var3 != null;
                }
                if (m10062(o82Var.f15605, 4294967296L)) {
                    ((w92) this.f16652).f15645.f12086 = o82Var.f15605.f12122;
                }
                if (!m10062(o82Var.f15605, 6442450944L)) {
                    return;
                }
                w92Var = (w92) this.f16652;
                z82Var = w92Var.f15645.f12091;
            }
        }
        m10064(w92Var, z, z82Var);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public void m10074(v82 v82Var) {
        z82 z82Var = ((w92) this.f16652).f15645.f12090;
        if (z82Var instanceof h82) {
            m10073(true, v82Var.f15062, (h82) z82Var);
        }
        z82 z82Var2 = ((w92) this.f16652).f15645.f12091;
        if (z82Var2 instanceof h82) {
            m10073(false, v82Var.f15062, (h82) z82Var2);
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public void m10075(y82 y82Var, boolean z, Path path, Matrix matrix) {
        Path m10083;
        Path.FillType fillType;
        if (m10068()) {
            ((Canvas) this.f16660).save();
            ((Stack) this.f16656).push((w92) this.f16652);
            w92 w92Var = (w92) ((w92) this.f16652).clone();
            this.f16652 = w92Var;
            if (y82Var instanceof n92) {
                if (z) {
                    n92 n92Var = (n92) y82Var;
                    m10110(n92Var, w92Var);
                    if (m10068() && m10109()) {
                        Matrix matrix2 = n92Var.f17174;
                        if (matrix2 != null) {
                            matrix.preConcat(matrix2);
                        }
                        y82 m8140 = n92Var.f16637.m8140(n92Var.f10125);
                        if (m8140 == null) {
                            m10056("Use reference '%s' not found", n92Var.f10125);
                        } else {
                            m10071(n92Var, n92Var.f15062);
                            m10075(m8140, false, path, matrix);
                        }
                    }
                } else {
                    m10056("<use> elements inside a <clipPath> cannot reference another <use>", new Object[0]);
                }
            } else if (y82Var instanceof i82) {
                i82 i82Var = (i82) y82Var;
                m10110(i82Var, w92Var);
                if (m10068() && m10109()) {
                    Matrix matrix3 = i82Var.f16617;
                    if (matrix3 != null) {
                        matrix.preConcat(matrix3);
                    }
                    s92 s92Var = new s92(i82Var.f7080);
                    q72 q72Var = i82Var.f15062;
                    m10083 = s92Var.f13404;
                    if (q72Var == null) {
                        q72Var = m10061(m10083);
                        i82Var.f15062 = q72Var;
                    }
                    m10071(i82Var, q72Var);
                    fillType = m10081();
                    path.setFillType(fillType);
                    path.addPath(m10083, matrix);
                }
            } else if (y82Var instanceof h92) {
                h92 h92Var = (h92) y82Var;
                m10110(h92Var, w92Var);
                if (m10068()) {
                    Matrix matrix4 = h92Var.f6524;
                    if (matrix4 != null) {
                        matrix.preConcat(matrix4);
                    }
                    ArrayList arrayList = h92Var.f8885;
                    float f = 0.0f;
                    float m3935 = (arrayList == null || arrayList.size() == 0) ? 0.0f : ((c82) h92Var.f8885.get(0)).m3935(this);
                    ArrayList arrayList2 = h92Var.f8887;
                    float m3933 = (arrayList2 == null || arrayList2.size() == 0) ? 0.0f : ((c82) h92Var.f8887.get(0)).m3933(this);
                    ArrayList arrayList3 = h92Var.f8886;
                    float m39352 = (arrayList3 == null || arrayList3.size() == 0) ? 0.0f : ((c82) h92Var.f8886.get(0)).m3935(this);
                    ArrayList arrayList4 = h92Var.f8884;
                    if (arrayList4 != null && arrayList4.size() != 0) {
                        f = ((c82) h92Var.f8884.get(0)).m3933(this);
                    }
                    if (((w92) this.f16652).f15645.f12111 != 1) {
                        float m10072 = m10072(h92Var);
                        if (((w92) this.f16652).f15645.f12111 == 2) {
                            m10072 /= 2.0f;
                        }
                        m3935 -= m10072;
                    }
                    q72 q72Var2 = h92Var.f15062;
                    if (q72Var2 == null) {
                        v92 v92Var = new v92(this, m3935, m3933);
                        m10070(h92Var, v92Var);
                        RectF rectF = (RectF) v92Var.f15082;
                        q72 q72Var3 = new q72(rectF.left, rectF.top, rectF.width(), rectF.height());
                        h92Var.f15062 = q72Var3;
                        q72Var2 = q72Var3;
                    }
                    m10071(h92Var, q72Var2);
                    Path path2 = new Path();
                    m10070(h92Var, new v92(this, m3935 + m39352, m3933 + f, path2));
                    path.setFillType(m10081());
                    path.addPath(path2, matrix);
                }
            } else if (y82Var instanceof y72) {
                y72 y72Var = (y72) y82Var;
                m10110(y72Var, w92Var);
                if (m10068() && m10109()) {
                    Matrix matrix5 = y72Var.f16617;
                    if (matrix5 != null) {
                        matrix.preConcat(matrix5);
                    }
                    if (y72Var instanceof n82) {
                        m10083 = m10077((n82) y72Var);
                    } else if (y72Var instanceof r72) {
                        m10083 = m10079((r72) y72Var);
                    } else if (y72Var instanceof w72) {
                        m10083 = m10082((w72) y72Var);
                    } else if (y72Var instanceof l82) {
                        m10083 = m10083((l82) y72Var);
                    }
                    m10071(y72Var, y72Var.f15062);
                    fillType = m10083.getFillType();
                    path.setFillType(fillType);
                    path.addPath(m10083, matrix);
                }
            } else {
                m10056("Invalid %s element found in clipPath definition", y82Var.getClass().getSimpleName());
            }
            ((Canvas) this.f16660).restore();
            this.f16652 = (w92) ((Stack) this.f16656).pop();
        }
    }

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public void m10076(v82 v82Var) {
        float f;
        float f2;
        w92 w92Var = (w92) this.f16652;
        String str = w92Var.f15645.f12095;
        if (str != null && w92Var.f15650) {
            y82 m8140 = ((p92) this.f16651).m8140(str);
            m10067();
            f82 f82Var = (f82) m8140;
            Boolean bool = f82Var.f5435;
            if (bool == null || !bool.booleanValue()) {
                c82 c82Var = f82Var.f5436;
                if (c82Var != null) {
                    c82Var.m3937(this, 1.0f);
                }
                c82 c82Var2 = f82Var.f5432;
                if (c82Var2 != null) {
                    c82Var2.m3937(this, 1.0f);
                }
                c82 c82Var3 = f82Var.f5433;
                float m3937 = c82Var3 != null ? c82Var3.m3937(this, 1.0f) : 1.2f;
                c82 c82Var4 = f82Var.f5434;
                float m39372 = c82Var4 != null ? c82Var4.m3937(this, 1.0f) : 1.2f;
                q72 q72Var = v82Var.f15062;
                float f3 = q72Var.f12075;
                f = m3937 * q72Var.f12078;
                f2 = m39372 * q72Var.f12077;
            } else {
                c82 c82Var5 = f82Var.f5433;
                f = c82Var5 != null ? c82Var5.m3935(this) : v82Var.f15062.f12078;
                c82 c82Var6 = f82Var.f5434;
                f2 = c82Var6 != null ? c82Var6.m3933(this) : v82Var.f15062.f12077;
                c82 c82Var7 = f82Var.f5436;
                if (c82Var7 != null) {
                    c82Var7.m3935(this);
                } else {
                    float f4 = v82Var.f15062.f12075;
                }
                c82 c82Var8 = f82Var.f5432;
                if (c82Var8 != null) {
                    c82Var8.m3933(this);
                } else {
                    float f5 = v82Var.f15062.f12076;
                }
            }
            if (f != 0.0f && f2 != 0.0f) {
                m10097();
                w92 m10091 = m10091(f82Var);
                this.f16652 = m10091;
                m10091.f15645.f12104 = Float.valueOf(1.0f);
                Boolean bool2 = f82Var.f5437;
                if (bool2 != null && !bool2.booleanValue()) {
                    Canvas canvas = (Canvas) this.f16660;
                    q72 q72Var2 = v82Var.f15062;
                    canvas.translate(q72Var2.f12075, q72Var2.f12076);
                    Canvas canvas2 = (Canvas) this.f16660;
                    q72 q72Var3 = v82Var.f15062;
                    canvas2.scale(q72Var3.f12078, q72Var3.f12077);
                }
                m10103(f82Var, false);
                m10096();
            }
            Bitmap bitmap = (Bitmap) ((Stack) this.f16650).pop();
            Bitmap bitmap2 = (Bitmap) ((Stack) this.f16650).pop();
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int[] iArr = new int[width];
            int[] iArr2 = new int[width];
            int i2 = 0;
            while (i2 < height) {
                int i3 = width;
                int i4 = i2;
                bitmap.getPixels(iArr, 0, i3, 0, i4, i3, 1);
                int[] iArr3 = iArr;
                Bitmap bitmap3 = bitmap2;
                int[] iArr4 = iArr2;
                bitmap3.getPixels(iArr4, 0, i3, 0, i4, i3, 1);
                for (int i5 = 0; i5 < i3; i5++) {
                    int i6 = iArr3[i5];
                    int i7 = i6 & 255;
                    int i8 = (i6 >> 8) & 255;
                    int i9 = (i6 >> 16) & 255;
                    int i10 = (i6 >> 24) & 255;
                    if (i10 == 0) {
                        iArr4[i5] = 0;
                    } else {
                        int i11 = (((i7 * 2362) + ((i8 * 23442) + (i9 * 6963))) * i10) / 8355840;
                        int i12 = iArr4[i5];
                        iArr4[i5] = (i12 & FlexItem.MAX_SIZE) | (((((i12 >> 24) & 255) * i11) / 255) << 24);
                    }
                }
                width = i3;
                bitmap3.setPixels(iArr4, 0, width, 0, i4, width, 1);
                i2 = i4 + 1;
                bitmap2 = bitmap3;
                iArr2 = iArr4;
                iArr = iArr3;
            }
            Bitmap bitmap4 = bitmap2;
            bitmap.recycle();
            Canvas canvas3 = (Canvas) ((Stack) this.f16655).pop();
            this.f16660 = canvas3;
            canvas3.save();
            ((Canvas) this.f16660).setMatrix(new Matrix());
            ((Canvas) this.f16660).drawBitmap(bitmap4, 0.0f, 0.0f, ((w92) this.f16652).f15647);
            bitmap4.recycle();
            ((Canvas) this.f16660).restore();
        }
        m10096();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0042  */
    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Path m10077(n82 n82Var) {
        float m3935;
        float m3933;
        float min;
        float m39352;
        float m39332;
        float f;
        float f2;
        Path path;
        c82 c82Var = n82Var.f10109;
        if (c82Var == null && n82Var.f10112 == null) {
            m3935 = 0.0f;
        } else {
            c82 c82Var2 = n82Var.f10112;
            if (c82Var == null) {
                m3935 = c82Var2.m3933(this);
            } else {
                m3935 = c82Var.m3935(this);
                if (c82Var2 != null) {
                    m3933 = n82Var.f10112.m3933(this);
                    min = Math.min(m3935, n82Var.f10107.m3935(this) / 2.0f);
                    float min2 = Math.min(m3933, n82Var.f10108.m3933(this) / 2.0f);
                    c82 c82Var3 = n82Var.f10111;
                    m39352 = c82Var3 == null ? c82Var3.m3935(this) : 0.0f;
                    c82 c82Var4 = n82Var.f10110;
                    m39332 = c82Var4 == null ? c82Var4.m3933(this) : 0.0f;
                    float m39353 = n82Var.f10107.m3935(this);
                    float m39333 = n82Var.f10108.m3933(this);
                    if (n82Var.f15062 == null) {
                        n82Var.f15062 = new q72(m39352, m39332, m39353, m39333);
                    }
                    f = m39353 + m39352;
                    f2 = m39332 + m39333;
                    path = new Path();
                    if (min != 0.0f || min2 == 0.0f) {
                        path.moveTo(m39352, m39332);
                        path.lineTo(f, m39332);
                        path.lineTo(f, f2);
                        path.lineTo(m39352, f2);
                        path.lineTo(m39352, m39332);
                    } else {
                        float f3 = min * 0.5522848f;
                        float f4 = 0.5522848f * min2;
                        float f5 = m39332 + min2;
                        path.moveTo(m39352, f5);
                        float f6 = f5 - f4;
                        float f7 = m39352 + min;
                        float f8 = f7 - f3;
                        path.cubicTo(m39352, f6, f8, m39332, f7, m39332);
                        float f9 = f - min;
                        path.lineTo(f9, m39332);
                        float f10 = f9 + f3;
                        path.cubicTo(f10, m39332, f, f6, f, f5);
                        float f11 = f2 - min2;
                        path.lineTo(f, f11);
                        float f12 = f11 + f4;
                        path.cubicTo(f, f12, f10, f2, f9, f2);
                        path.lineTo(f7, f2);
                        float f13 = m39352;
                        path.cubicTo(f8, f2, f13, f12, m39352, f11);
                        path.lineTo(f13, f5);
                    }
                    path.close();
                    return path;
                }
            }
        }
        m3933 = m3935;
        min = Math.min(m3935, n82Var.f10107.m3935(this) / 2.0f);
        float min22 = Math.min(m3933, n82Var.f10108.m3933(this) / 2.0f);
        c82 c82Var32 = n82Var.f10111;
        if (c82Var32 == null) {
        }
        c82 c82Var42 = n82Var.f10110;
        if (c82Var42 == null) {
        }
        float m393532 = n82Var.f10107.m3935(this);
        float m393332 = n82Var.f10108.m3933(this);
        if (n82Var.f15062 == null) {
        }
        f = m393532 + m39352;
        f2 = m39332 + m393332;
        path = new Path();
        if (min != 0.0f) {
        }
        path.moveTo(m39352, m39332);
        path.lineTo(f, m39332);
        path.lineTo(f, f2);
        path.lineTo(m39352, f2);
        path.lineTo(m39352, m39332);
        path.close();
        return path;
    }

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public JsonWriter m10078(Writer writer) {
        JsonWriter jsonWriter = new JsonWriter(writer);
        jsonWriter.setFormattingStyle((bo0) this.f16657);
        jsonWriter.setHtmlSafe(this.f16658);
        jsonWriter.setStrictness(yi2.f16771);
        jsonWriter.setSerializeNulls(false);
        return jsonWriter;
    }

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public Path m10079(r72 r72Var) {
        c82 c82Var = r72Var.f12782;
        float m3935 = c82Var != null ? c82Var.m3935(this) : 0.0f;
        c82 c82Var2 = r72Var.f12781;
        float m3933 = c82Var2 != null ? c82Var2.m3933(this) : 0.0f;
        float m3938 = r72Var.f12780.m3938(this);
        float f = m3935 - m3938;
        float f2 = m3933 - m3938;
        float f3 = m3935 + m3938;
        float f4 = m3933 + m3938;
        if (r72Var.f15062 == null) {
            float f5 = 2.0f * m3938;
            r72Var.f15062 = new q72(f, f2, f5, f5);
        }
        float f6 = m3938 * 0.5522848f;
        Path path = new Path();
        path.moveTo(m3935, f2);
        float f7 = m3935 + f6;
        float f8 = m3933 - f6;
        path.cubicTo(f7, f2, f3, f8, f3, m3933);
        float f9 = m3933 + f6;
        path.cubicTo(f3, f9, f7, f4, m3935, f4);
        float f10 = m3935 - f6;
        path.cubicTo(f10, f4, f, f9, f, m3933);
        path.cubicTo(f, f8, f10, f2, m3935, f2);
        path.close();
        return path;
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public ku2 m10080(Class cls) {
        return m10088(yv2.get(cls));
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public Path.FillType m10081() {
        int i2 = ((w92) this.f16652).f15645.f12112;
        return (i2 == 0 || vs1.m9748(i2) != 1) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
    }

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public Path m10082(w72 w72Var) {
        c82 c82Var = w72Var.f15594;
        float m3935 = c82Var != null ? c82Var.m3935(this) : 0.0f;
        c82 c82Var2 = w72Var.f15593;
        float m3933 = c82Var2 != null ? c82Var2.m3933(this) : 0.0f;
        float m39352 = w72Var.f15591.m3935(this);
        float m39332 = w72Var.f15592.m3933(this);
        float f = m3935 - m39352;
        float f2 = m3933 - m39332;
        float f3 = m3935 + m39352;
        float f4 = m3933 + m39332;
        if (w72Var.f15062 == null) {
            w72Var.f15062 = new q72(f, f2, m39352 * 2.0f, 2.0f * m39332);
        }
        float f5 = m39352 * 0.5522848f;
        float f6 = m39332 * 0.5522848f;
        Path path = new Path();
        path.moveTo(m3935, f2);
        float f7 = m3935 + f5;
        float f8 = m3933 - f6;
        path.cubicTo(f7, f2, f3, f8, f3, m3933);
        float f9 = m3933 + f6;
        path.cubicTo(f3, f9, f7, f4, m3935, f4);
        float f10 = m3935 - f5;
        path.cubicTo(f10, f4, f, f9, f, m3933);
        path.cubicTo(f, f8, f10, f2, m3935, f2);
        path.close();
        return path;
    }

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public Path m10083(l82 l82Var) {
        Path path = new Path();
        float[] fArr = l82Var.f8868;
        path.moveTo(fArr[0], fArr[1]);
        int i2 = 2;
        while (true) {
            float[] fArr2 = l82Var.f8868;
            if (i2 >= fArr2.length) {
                break;
            }
            path.lineTo(fArr2[i2], fArr2[i2 + 1]);
            i2 += 2;
        }
        if (l82Var instanceof m82) {
            path.close();
        }
        if (l82Var.f15062 == null) {
            l82Var.f15062 = m10061(path);
        }
        path.setFillType(m10081());
        return path;
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public Object m10084(JsonReader jsonReader, yv2 yv2Var) {
        boolean z;
        yi2 strictness = jsonReader.getStrictness();
        if (jsonReader.getStrictness() == yi2.f16771) {
            jsonReader.setStrictness(yi2.f16770);
        }
        try {
            try {
                try {
                    try {
                        jsonReader.peek();
                        try {
                            ku2 m10088 = m10088(yv2Var);
                            Object mo3551 = m10088.mo3551(jsonReader);
                            Class m9589 = uv2.m9589(yv2Var.getRawType());
                            if (mo3551 == null || m9589.isInstance(mo3551)) {
                                return mo3551;
                            }
                            throw new ClassCastException("Type adapter '" + m10088 + "' returned wrong type; requested " + yv2Var.getRawType() + " but got instance of " + mo3551.getClass() + "\nVerify that the adapter was registered for the correct type.");
                        } catch (EOFException e) {
                            e = e;
                            z = false;
                            if (!z) {
                                throw new RuntimeException(e);
                            }
                            jsonReader.setStrictness(strictness);
                            return null;
                        }
                    } catch (EOFException e2) {
                        e = e2;
                        z = true;
                    }
                } catch (AssertionError e3) {
                    throw new AssertionError("AssertionError (GSON 2.14.0): " + e3.getMessage(), e3);
                }
            } catch (IOException e4) {
                throw new RuntimeException(e4);
            } catch (IllegalStateException e5) {
                throw new RuntimeException(e5);
            }
        } finally {
            jsonReader.setStrictness(strictness);
        }
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public Object m10085(InputStreamReader inputStreamReader, Class cls) {
        return m10090(inputStreamReader, yv2.get(cls));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [i.y82] */
    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public void m10086(w82 w82Var, w92 w92Var) {
        q72 q72Var = (q72) this.f16653;
        ArrayList arrayList = new ArrayList();
        w82 w82Var2 = w82Var;
        while (true) {
            if (w82Var2 instanceof w82) {
                arrayList.add(0, w82Var2);
            }
            Object obj = w82Var2.f16636;
            if (obj == null) {
                break;
            } else {
                w82Var2 = (y82) obj;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m10110((w82) it.next(), w92Var);
        }
        q72 q72Var2 = ((p92) this.f16651).f11585.f3613;
        w92Var.f15644 = q72Var2;
        if (q72Var2 == null) {
            w92Var.f15644 = q72Var;
        }
        w92Var.f15643 = q72Var;
        w92Var.f15650 = ((w92) this.f16652).f15650;
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public Object m10087(Class cls, String str) {
        yv2 yv2Var = yv2.get(cls);
        if (str == null) {
            return null;
        }
        return m10090(new StringReader(str), yv2Var);
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public ku2 m10088(yv2 yv2Var) {
        boolean z;
        ThreadLocal threadLocal = (ThreadLocal) this.f16660;
        Objects.requireNonNull(yv2Var, "type must not be null");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f16653;
        ku2 ku2Var = (ku2) concurrentHashMap.get(yv2Var);
        if (ku2Var != null) {
            return ku2Var;
        }
        Map map = (Map) threadLocal.get();
        if (map == null) {
            map = new HashMap();
            threadLocal.set(map);
            z = true;
        } else {
            ku2 ku2Var2 = (ku2) map.get(yv2Var);
            if (ku2Var2 != null) {
                return ku2Var2;
            }
            z = false;
        }
        try {
            ks0 ks0Var = new ks0();
            map.put(yv2Var, ks0Var);
            Iterator it = this.f16656.iterator();
            ku2 ku2Var3 = null;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ku2Var3 = ((lu2) it.next()).mo4791(this, yv2Var);
                if (ku2Var3 != null) {
                    if (ks0Var.f8567 != null) {
                        throw new AssertionError("Delegate is already set");
                    }
                    ks0Var.f8567 = ku2Var3;
                    map.put(yv2Var, ku2Var3);
                }
            }
            if (ku2Var3 == null) {
                vk0.m9707(yv2Var, "GSON (2.14.0) cannot handle ");
                return null;
            }
            if (z) {
                concurrentHashMap.putAll(map);
            }
            return ku2Var3;
        } finally {
            if (z) {
                threadLocal.remove();
            }
        }
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public Object m10089(InputStreamReader inputStreamReader, Type type) {
        return m10090(inputStreamReader, yv2.get(type));
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public Object m10090(Reader reader, yv2 yv2Var) {
        JsonReader jsonReader = new JsonReader(reader);
        jsonReader.setStrictness(yi2.f16771);
        Object m10084 = m10084(jsonReader, yv2Var);
        if (m10084 != null) {
            try {
                if (jsonReader.peek() != JsonToken.END_DOCUMENT) {
                    throw new RuntimeException("JSON document was not fully consumed.");
                }
            } catch (MalformedJsonException e) {
                throw new RuntimeException(e);
            } catch (IOException e2) {
                throw new RuntimeException(e2);
            }
        }
        return m10084;
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public w92 m10091(w82 w82Var) {
        w92 w92Var = new w92();
        m10093(w92Var, q82.m8372());
        m10086(w82Var, w92Var);
        return w92Var;
    }

    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public void m10092(v82 v82Var) {
        if (v82Var.f16636 == null || v82Var.f15062 == null) {
            return;
        }
        Matrix matrix = new Matrix();
        if (((Matrix) ((Stack) this.f16654).peek()).invert(matrix)) {
            q72 q72Var = v82Var.f15062;
            float f = q72Var.f12075;
            float f2 = q72Var.f12076;
            q72 q72Var2 = v82Var.f15062;
            float f3 = q72Var2.f12076;
            q72 q72Var3 = v82Var.f15062;
            float[] fArr = {f, f2, q72Var.m8368(), f3, q72Var2.m8368(), v82Var.f15062.m8367(), q72Var3.f12075, q72Var3.m8367()};
            matrix.preConcat(((Canvas) this.f16660).getMatrix());
            matrix.mapPoints(fArr);
            float f4 = fArr[0];
            float f5 = fArr[1];
            RectF rectF = new RectF(f4, f5, f4, f5);
            for (int i2 = 2; i2 <= 6; i2 += 2) {
                float f6 = fArr[i2];
                if (f6 < rectF.left) {
                    rectF.left = f6;
                }
                if (f6 > rectF.right) {
                    rectF.right = f6;
                }
                float f7 = fArr[i2 + 1];
                if (f7 < rectF.top) {
                    rectF.top = f7;
                }
                if (f7 > rectF.bottom) {
                    rectF.bottom = f7;
                }
            }
            v82 v82Var2 = (v82) ((Stack) this.f16657).peek();
            q72 q72Var4 = v82Var2.f15062;
            float f8 = rectF.left;
            float f9 = rectF.top;
            float f10 = rectF.right;
            float f11 = rectF.bottom;
            if (q72Var4 == null) {
                v82Var2.f15062 = new q72(f8, f9, f10 - f8, f11 - f9);
                return;
            }
            float f12 = f10 - f8;
            float f13 = f11 - f9;
            if (f8 < q72Var4.f12075) {
                q72Var4.f12075 = f8;
            }
            if (f9 < q72Var4.f12076) {
                q72Var4.f12076 = f9;
            }
            float f14 = f8 + f12;
            if (f14 > q72Var4.m8368()) {
                q72Var4.f12078 = f14 - q72Var4.f12075;
            }
            float f15 = f9 + f13;
            if (f15 > q72Var4.m8367()) {
                q72Var4.f12077 = f15 - q72Var4.f12076;
            }
        }
    }

    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public void m10093(w92 w92Var, q82 q82Var) {
        q82 q82Var2;
        Integer num;
        int intValue;
        Paint paint;
        Paint.Join join;
        Paint paint2;
        Paint.Cap cap;
        if (m10062(q82Var, PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM)) {
            w92Var.f15645.f12102 = q82Var.f12102;
        }
        if (m10062(q82Var, PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH)) {
            w92Var.f15645.f12104 = q82Var.f12104;
        }
        if (m10062(q82Var, 1L)) {
            w92Var.f15645.f12090 = q82Var.f12090;
            w92Var.f15646 = q82Var.f12090 != null;
        }
        if (m10062(q82Var, 4L)) {
            w92Var.f15645.f12092 = q82Var.f12092;
        }
        if (m10062(q82Var, 6149L)) {
            m10064(w92Var, true, w92Var.f15645.f12090);
        }
        if (m10062(q82Var, 2L)) {
            w92Var.f15645.f12117 = q82Var.f12117;
        }
        if (m10062(q82Var, 8L)) {
            w92Var.f15645.f12091 = q82Var.f12091;
            w92Var.f15648 = q82Var.f12091 != null;
        }
        if (m10062(q82Var, 16L)) {
            w92Var.f15645.f12086 = q82Var.f12086;
        }
        if (m10062(q82Var, 6168L)) {
            m10064(w92Var, false, w92Var.f15645.f12091);
        }
        if (m10062(q82Var, 34359738368L)) {
            w92Var.f15645.f12114 = q82Var.f12114;
        }
        if (m10062(q82Var, 32L)) {
            q82 q82Var3 = w92Var.f15645;
            c82 c82Var = q82Var.f12087;
            q82Var3.f12087 = c82Var;
            w92Var.f15642.setStrokeWidth(c82Var.m3938(this));
        }
        if (m10062(q82Var, 64L)) {
            w92Var.f15645.f12115 = q82Var.f12115;
            int m9748 = vs1.m9748(q82Var.f12115);
            if (m9748 == 0) {
                paint2 = w92Var.f15642;
                cap = Paint.Cap.BUTT;
            } else if (m9748 == 1) {
                paint2 = w92Var.f15642;
                cap = Paint.Cap.ROUND;
            } else if (m9748 == 2) {
                paint2 = w92Var.f15642;
                cap = Paint.Cap.SQUARE;
            }
            paint2.setStrokeCap(cap);
        }
        if (m10062(q82Var, 128L)) {
            w92Var.f15645.f12120 = q82Var.f12120;
            int m97482 = vs1.m9748(q82Var.f12120);
            if (m97482 == 0) {
                paint = w92Var.f15642;
                join = Paint.Join.MITER;
            } else if (m97482 == 1) {
                paint = w92Var.f15642;
                join = Paint.Join.ROUND;
            } else if (m97482 == 2) {
                paint = w92Var.f15642;
                join = Paint.Join.BEVEL;
            }
            paint.setStrokeJoin(join);
        }
        if (m10062(q82Var, 256L)) {
            w92Var.f15645.f12088 = q82Var.f12088;
            w92Var.f15642.setStrokeMiter(q82Var.f12088.floatValue());
        }
        if (m10062(q82Var, 512L)) {
            w92Var.f15645.f12109 = q82Var.f12109;
        }
        if (m10062(q82Var, PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID)) {
            w92Var.f15645.f12110 = q82Var.f12110;
        }
        Typeface typeface = null;
        if (m10062(q82Var, 1536L)) {
            c82[] c82VarArr = w92Var.f15645.f12109;
            if (c82VarArr != null) {
                int length = c82VarArr.length;
                int i2 = length % 2 == 0 ? length : length << 1;
                float[] fArr = new float[i2];
                float f = 0.0f;
                for (int i3 = 0; i3 < i2; i3++) {
                    float m3938 = w92Var.f15645.f12109[i3 % length].m3938(this);
                    fArr[i3] = m3938;
                    f += m3938;
                }
                if (f != 0.0f) {
                    float m39382 = w92Var.f15645.f12110.m3938(this);
                    if (m39382 < 0.0f) {
                        m39382 = (m39382 % f) + f;
                    }
                    w92Var.f15642.setPathEffect(new DashPathEffect(fArr, m39382));
                }
            }
            w92Var.f15642.setPathEffect(null);
        }
        if (m10062(q82Var, PlaybackStateCompat.ACTION_PREPARE)) {
            float textSize = ((w92) this.f16652).f15647.getTextSize();
            w92Var.f15645.f12107 = q82Var.f12107;
            w92Var.f15647.setTextSize(q82Var.f12107.m3937(this, textSize));
            w92Var.f15642.setTextSize(q82Var.f12107.m3937(this, textSize));
        }
        if (m10062(q82Var, PlaybackStateCompat.ACTION_PLAY_FROM_URI)) {
            w92Var.f15645.f12103 = q82Var.f12103;
        }
        if (m10062(q82Var, PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID)) {
            if (q82Var.f12108.intValue() == -1 && w92Var.f15645.f12108.intValue() > 100) {
                q82Var2 = w92Var.f15645;
                intValue = q82Var2.f12108.intValue() - 100;
            } else if (q82Var.f12108.intValue() != 1 || w92Var.f15645.f12108.intValue() >= 900) {
                q82Var2 = w92Var.f15645;
                num = q82Var.f12108;
                q82Var2.f12108 = num;
            } else {
                q82Var2 = w92Var.f15645;
                intValue = q82Var2.f12108.intValue() + 100;
            }
            num = Integer.valueOf(intValue);
            q82Var2.f12108 = num;
        }
        if (m10062(q82Var, PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH)) {
            w92Var.f15645.f12118 = q82Var.f12118;
        }
        if (m10062(q82Var, 106496L)) {
            ArrayList<String> arrayList = w92Var.f15645.f12103;
            if (arrayList != null && ((p92) this.f16651) != null) {
                for (String str : arrayList) {
                    q82 q82Var4 = w92Var.f15645;
                    typeface = m10059(str, q82Var4.f12108, q82Var4.f12118);
                    if (typeface != null) {
                        break;
                    }
                }
            }
            if (typeface == null) {
                q82 q82Var5 = w92Var.f15645;
                typeface = m10059("sans-serif", q82Var5.f12108, q82Var5.f12118);
            }
            w92Var.f15647.setTypeface(typeface);
            w92Var.f15642.setTypeface(typeface);
        }
        if (m10062(q82Var, PlaybackStateCompat.ACTION_PREPARE_FROM_URI)) {
            w92Var.f15645.f12119 = q82Var.f12119;
            w92Var.f15647.setStrikeThruText(q82Var.f12119 == 4);
            w92Var.f15647.setUnderlineText(q82Var.f12119 == 2);
            w92Var.f15642.setStrikeThruText(q82Var.f12119 == 4);
            w92Var.f15642.setUnderlineText(q82Var.f12119 == 2);
        }
        if (m10062(q82Var, 68719476736L)) {
            w92Var.f15645.f12113 = q82Var.f12113;
        }
        if (m10062(q82Var, PlaybackStateCompat.ACTION_SET_REPEAT_MODE)) {
            w92Var.f15645.f12111 = q82Var.f12111;
        }
        if (m10062(q82Var, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED)) {
            w92Var.f15645.f12105 = q82Var.f12105;
        }
        if (m10062(q82Var, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE)) {
            w92Var.f15645.f12106 = q82Var.f12106;
        }
        if (m10062(q82Var, 4194304L)) {
            w92Var.f15645.f12098 = q82Var.f12098;
        }
        if (m10062(q82Var, 8388608L)) {
            w92Var.f15645.f12099 = q82Var.f12099;
        }
        if (m10062(q82Var, 16777216L)) {
            w92Var.f15645.f12096 = q82Var.f12096;
        }
        if (m10062(q82Var, 33554432L)) {
            w92Var.f15645.f12097 = q82Var.f12097;
        }
        if (m10062(q82Var, PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED)) {
            w92Var.f15645.O = q82Var.O;
        }
        if (m10062(q82Var, 268435456L)) {
            w92Var.f15645.f12094 = q82Var.f12094;
        }
        if (m10062(q82Var, 536870912L)) {
            w92Var.f15645.f12112 = q82Var.f12112;
        }
        if (m10062(q82Var, 1073741824L)) {
            w92Var.f15645.f12095 = q82Var.f12095;
        }
        if (m10062(q82Var, 67108864L)) {
            w92Var.f15645.f12100 = q82Var.f12100;
        }
        if (m10062(q82Var, 134217728L)) {
            w92Var.f15645.f12101 = q82Var.f12101;
        }
        if (m10062(q82Var, 8589934592L)) {
            w92Var.f15645.f12121 = q82Var.f12121;
        }
        if (m10062(q82Var, 17179869184L)) {
            w92Var.f15645.f12116 = q82Var.f12116;
        }
    }

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public void m10094(Object obj, Class cls, JsonWriter jsonWriter) {
        ku2 m10088 = m10088(yv2.get((Type) cls));
        yi2 strictness = jsonWriter.getStrictness();
        if (jsonWriter.getStrictness() == yi2.f16771) {
            jsonWriter.setStrictness(yi2.f16770);
        }
        boolean isHtmlSafe = jsonWriter.isHtmlSafe();
        boolean serializeNulls = jsonWriter.getSerializeNulls();
        jsonWriter.setHtmlSafe(this.f16658);
        jsonWriter.setSerializeNulls(false);
        try {
            try {
                m10088.mo3552(jsonWriter, obj);
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (AssertionError e2) {
                throw new AssertionError("AssertionError (GSON 2.14.0): " + e2.getMessage(), e2);
            }
        } finally {
            jsonWriter.setStrictness(strictness);
            jsonWriter.setHtmlSafe(isHtmlSafe);
            jsonWriter.setSerializeNulls(serializeNulls);
        }
    }

    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public void m10095(Object obj, StringBuilder sb) {
        if (obj == null) {
            try {
                m10098(m10078(new xi2(sb)));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } else {
            try {
                m10094(obj, obj.getClass(), m10078(new xi2(sb)));
            } catch (IOException e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public void m10096() {
        ((Canvas) this.f16660).restore();
        this.f16652 = (w92) ((Stack) this.f16656).pop();
    }

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public void m10097() {
        ((Canvas) this.f16660).save();
        ((Stack) this.f16656).push((w92) this.f16652);
        this.f16652 = (w92) ((w92) this.f16652).clone();
    }

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public void m10098(JsonWriter jsonWriter) {
        a61 a61Var = a61.f2558;
        yi2 strictness = jsonWriter.getStrictness();
        boolean isHtmlSafe = jsonWriter.isHtmlSafe();
        boolean serializeNulls = jsonWriter.getSerializeNulls();
        jsonWriter.setHtmlSafe(this.f16658);
        jsonWriter.setSerializeNulls(false);
        if (jsonWriter.getStrictness() == yi2.f16771) {
            jsonWriter.setStrictness(yi2.f16770);
        }
        try {
            try {
                s51.f13363.getClass();
                s51.m9105(jsonWriter, a61Var);
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (AssertionError e2) {
                throw new AssertionError("AssertionError (GSON 2.14.0): " + e2.getMessage(), e2);
            }
        } finally {
            jsonWriter.setStrictness(strictness);
            jsonWriter.setHtmlSafe(isHtmlSafe);
            jsonWriter.setSerializeNulls(serializeNulls);
        }
    }

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public String m10099(String str, boolean z, boolean z2) {
        if (((w92) this.f16652).f15649) {
            return str.replaceAll("[\\n\\t]", " ");
        }
        String replaceAll = str.replaceAll("\\n", "").replaceAll("\\t", " ");
        if (z) {
            replaceAll = replaceAll.replaceAll("^\\s+", "");
        }
        if (z2) {
            replaceAll = replaceAll.replaceAll("\\s+$", "");
        }
        return replaceAll.replaceAll("\\s{2,}", " ");
    }

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public String m10100(Object obj) {
        if (obj == null) {
            StringBuilder sb = new StringBuilder();
            try {
                m10098(m10078(new xi2(sb)));
                return sb.toString();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        Class<?> cls = obj.getClass();
        StringBuilder sb2 = new StringBuilder();
        try {
            m10094(obj, cls, m10078(new xi2(sb2)));
            return sb2.toString();
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public void m10101(p92 p92Var, boolean z) {
        this.f16651 = p92Var;
        this.f16658 = z;
        r82 r82Var = p92Var.f11585;
        if (r82Var != null) {
            this.f16652 = new w92();
            this.f16656 = new Stack();
            m10093((w92) this.f16652, q82.m8372());
            w92 w92Var = (w92) this.f16652;
            w92Var.f15643 = (q72) this.f16653;
            w92Var.f15649 = false;
            w92Var.f15650 = this.f16658;
            ((Stack) this.f16656).push((w92) w92Var.clone());
            this.f16655 = new Stack();
            this.f16650 = new Stack();
            this.f16654 = new Stack();
            this.f16657 = new Stack();
            Boolean bool = r82Var.f15607;
            if (bool != null) {
                ((w92) this.f16652).f15649 = bool.booleanValue();
            }
            m10107(r82Var, r82Var.f12791, r82Var.f12792, r82Var.f3613, r82Var.f2606);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:134:0x02b8, code lost:
    
        if (r9 != false) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x02e5, code lost:
    
        if (r9 != false) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x03fb, code lost:
    
        if (r1 != false) goto L417;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x07ef, code lost:
    
        r0.m10076(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x0482, code lost:
    
        if (r2 != false) goto L417;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x04e9, code lost:
    
        if (r1 != false) goto L417;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x0544, code lost:
    
        if (r1 != false) goto L417;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x05ab, code lost:
    
        if (r1 != false) goto L417;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x0640, code lost:
    
        if (r9 != false) goto L417;
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x06a6, code lost:
    
        if (r1 != false) goto L417;
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x070b, code lost:
    
        if (r1 != false) goto L417;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x07ed, code lost:
    
        if (r1 != false) goto L417;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0187, code lost:
    
        if (r6 == false) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x02ea, code lost:
    
        r0.m10092(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x02e7, code lost:
    
        r0.m10076(r10);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [i.y92] */
    /* JADX WARN: Type inference failed for: r0v5, types: [i.y92] */
    /* JADX WARN: Type inference failed for: r0v6, types: [i.y92] */
    /* JADX WARN: Type inference failed for: r10v1, types: [i.j92, i.h92, i.w82, i.v82, i.l92] */
    /* JADX WARN: Type inference failed for: r10v10, types: [i.w82, i.v82, i.b82, i.a92] */
    /* JADX WARN: Type inference failed for: r10v11, types: [i.w82, i.v82, i.t82, i.z72] */
    /* JADX WARN: Type inference failed for: r10v12, types: [i.w82, i.v82, i.d92, i.t82, i.z72] */
    /* JADX WARN: Type inference failed for: r10v13, types: [i.v82] */
    /* JADX WARN: Type inference failed for: r10v14, types: [i.v82] */
    /* JADX WARN: Type inference failed for: r10v15, types: [i.y82, i.w82, i.v82, java.lang.Object, i.n92, i.z72] */
    /* JADX WARN: Type inference failed for: r10v2, types: [i.y72, i.w82, i.v82, i.l82] */
    /* JADX WARN: Type inference failed for: r10v3, types: [i.y72, i.w82, i.v82, i.m82, i.l82] */
    /* JADX WARN: Type inference failed for: r10v4, types: [i.y72, i.w82, i.v82, i.d82] */
    /* JADX WARN: Type inference failed for: r10v5, types: [i.y72, i.w82, i.w72, i.v82] */
    /* JADX WARN: Type inference failed for: r10v6, types: [i.y72, i.w82, i.v82, i.r72] */
    /* JADX WARN: Type inference failed for: r10v7, types: [i.y72, i.w82, i.v82, i.n82] */
    /* JADX WARN: Type inference failed for: r10v8, types: [i.i82, i.y72, i.w82, i.v82] */
    /* JADX WARN: Type inference failed for: r10v9, types: [i.v82] */
    /* JADX WARN: Type inference failed for: r1v21, types: [i.c82] */
    /* JADX WARN: Type inference failed for: r1v52, types: [i.c82] */
    /* JADX WARN: Type inference failed for: r2v4, types: [i.c82] */
    /* JADX WARN: Type inference failed for: r3v11, types: [i.c82] */
    /* JADX WARN: Type inference failed for: r3v20, types: [i.c82] */
    /* JADX WARN: Type inference failed for: r3v35, types: [i.y82] */
    /* JADX WARN: Type inference failed for: r3v47, types: [i.c82] */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r4v17, types: [i.c82] */
    /* JADX WARN: Type inference failed for: r4v4, types: [i.c82] */
    /* JADX WARN: Type inference failed for: r5v14, types: [i.c82] */
    /* JADX WARN: Type inference failed for: r5v32, types: [i.c82] */
    /* JADX WARN: Type inference failed for: r5v7, types: [i.c82] */
    /* JADX WARN: Type inference failed for: r6v6, types: [i.c82] */
    /* JADX WARN: Type inference failed for: r6v9, types: [i.c82] */
    /* JADX WARN: Type inference failed for: r7v31, types: [i.c82] */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r9v26, types: [i.c82] */
    /* JADX WARN: Type inference failed for: r9v58, types: [i.c82] */
    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m10102(y82 y82Var) {
        ?? r0;
        ?? r10;
        int i2;
        c82 c82Var;
        String str;
        Bitmap bitmap;
        int indexOf;
        ?? r102;
        Set mo9117;
        c82 c82Var2;
        Boolean bool;
        if (y82Var instanceof g82) {
            return;
        }
        m10097();
        if ((y82Var instanceof w82) && (bool = ((w82) y82Var).f15607) != null) {
            ((w92) this.f16652).f15649 = bool.booleanValue();
        }
        if (y82Var instanceof r82) {
            r82 r82Var = (r82) y82Var;
            r0 = this;
            r0.m10107(r82Var, r82Var.f12791, r82Var.f12792, r82Var.f3613, r82Var.f2606);
        } else {
            r0 = this;
            if (y82Var instanceof n92) {
                r102 = (n92) y82Var;
                c82 c82Var3 = r102.f10122;
                if ((c82Var3 == null || !c82Var3.m3936()) && ((c82Var2 = r102.f10123) == null || !c82Var2.m3936())) {
                    r0.m10110(r102, (w92) r0.f16652);
                    if (r0.m10068()) {
                        y82 m8140 = r102.f16637.m8140(r102.f10125);
                        if (m8140 == null) {
                            m10056("Use reference '%s' not found", r102.f10125);
                        } else {
                            Matrix matrix = r102.f17174;
                            if (matrix != null) {
                                ((Canvas) r0.f16660).concat(matrix);
                            }
                            Matrix matrix2 = new Matrix();
                            ?? r4 = r102.f10124;
                            float m3935 = r4 != 0 ? r4.m3935(r0) : 0.0f;
                            ?? r5 = r102.f10121;
                            matrix2.preTranslate(m3935, r5 != 0 ? r5.m3933(r0) : 0.0f);
                            ((Canvas) r0.f16660).concat(matrix2);
                            r0.m10071(r102, r102.f15062);
                            boolean m10108 = r0.m10108();
                            ((Stack) r0.f16657).push(r102);
                            ((Stack) r0.f16654).push(((Canvas) r0.f16660).getMatrix());
                            if (m8140 instanceof r82) {
                                r0.m10097();
                                r82 r82Var2 = (r82) m8140;
                                c82 c82Var4 = r102.f10122;
                                if (c82Var4 == null) {
                                    c82Var4 = r82Var2.f12791;
                                }
                                c82 c82Var5 = c82Var4;
                                c82 c82Var6 = r102.f10123;
                                if (c82Var6 == null) {
                                    c82Var6 = r82Var2.f12792;
                                }
                                r0.m10107(r82Var2, c82Var5, c82Var6, r82Var2.f3613, r82Var2.f2606);
                            } else if (m8140 instanceof e92) {
                                c82 c82Var7 = r102.f10122;
                                ?? r3 = c82Var7;
                                if (c82Var7 == null) {
                                    r3 = new c82(100.0f, 9);
                                }
                                c82 c82Var8 = r102.f10123;
                                ?? r7 = c82Var8;
                                if (c82Var8 == null) {
                                    r7 = new c82(100.0f, 9);
                                }
                                r0.m10097();
                                e92 e92Var = (e92) m8140;
                                if (!r3.m3936() && !r7.m3936()) {
                                    yx1 yx1Var = e92Var.f2606;
                                    if (yx1Var == null) {
                                        yx1Var = yx1.f17008;
                                    }
                                    r0.m10110(e92Var, (w92) r0.f16652);
                                    float m39352 = r3.m3935(r0);
                                    float m39353 = r7.m3935(r0);
                                    w92 w92Var = (w92) r0.f16652;
                                    w92Var.f15643 = new q72(0.0f, 0.0f, m39352, m39353);
                                    if (!w92Var.f15645.f12105.booleanValue()) {
                                        q72 q72Var = ((w92) r0.f16652).f15643;
                                        r0.m10105(q72Var.f12075, q72Var.f12076, q72Var.f12078, q72Var.f12077);
                                    }
                                    q72 q72Var2 = e92Var.f3613;
                                    if (q72Var2 != null) {
                                        ((Canvas) r0.f16660).concat(m10057(((w92) r0.f16652).f15643, q72Var2, yx1Var));
                                        ((w92) r0.f16652).f15644 = e92Var.f3613;
                                    }
                                    boolean m101082 = r0.m10108();
                                    r0.m10103(e92Var, true);
                                    if (m101082) {
                                        r0.m10076(e92Var);
                                    }
                                    r0.m10092(e92Var);
                                }
                            } else {
                                r0.m10102(m8140);
                                ((Stack) r0.f16657).pop();
                                ((Stack) r0.f16654).pop();
                            }
                            r0.m10096();
                            ((Stack) r0.f16657).pop();
                            ((Stack) r0.f16654).pop();
                        }
                    }
                }
            } else if (y82Var instanceof d92) {
                r102 = (d92) y82Var;
                r0.m10110(r102, (w92) r0.f16652);
                if (r0.m10068()) {
                    Matrix matrix3 = r102.f17174;
                    if (matrix3 != null) {
                        ((Canvas) r0.f16660).concat(matrix3);
                    }
                    r0.m10071(r102, r102.f15062);
                    boolean m101083 = r0.m10108();
                    String language = Locale.getDefault().getLanguage();
                    ((p92) r0.f16651).getClass();
                    Iterator it = r102.f13872.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        ?? r32 = (y82) it.next();
                        if (r32 instanceof s82) {
                            s82 s82Var = (s82) r32;
                            if (s82Var.mo9118() == null && ((mo9117 = s82Var.mo9117()) == null || (!mo9117.isEmpty() && mo9117.contains(language)))) {
                                Set requiredFeatures = s82Var.getRequiredFeatures();
                                if (requiredFeatures != null) {
                                    if (f16649 == null) {
                                        synchronized (y92.class) {
                                            HashSet hashSet = new HashSet();
                                            f16649 = hashSet;
                                            hashSet.add("Structure");
                                            f16649.add("BasicStructure");
                                            f16649.add("ConditionalProcessing");
                                            f16649.add("Image");
                                            f16649.add("Style");
                                            f16649.add("ViewportAttribute");
                                            f16649.add("Shape");
                                            f16649.add("BasicText");
                                            f16649.add("PaintAttribute");
                                            f16649.add("BasicPaintAttribute");
                                            f16649.add("OpacityAttribute");
                                            f16649.add("BasicGraphicsAttribute");
                                            f16649.add("Marker");
                                            f16649.add("Gradient");
                                            f16649.add("Pattern");
                                            f16649.add("Clip");
                                            f16649.add("BasicClip");
                                            f16649.add("Mask");
                                            f16649.add("View");
                                        }
                                    }
                                    if (!requiredFeatures.isEmpty() && f16649.containsAll(requiredFeatures)) {
                                    }
                                }
                                Set mo9111 = s82Var.mo9111();
                                if (mo9111 == null) {
                                    Set mo9110 = s82Var.mo9110();
                                    if (mo9110 == null) {
                                        r0.m10102(r32);
                                        break;
                                    }
                                    mo9110.isEmpty();
                                } else {
                                    mo9111.isEmpty();
                                }
                            }
                        }
                    }
                }
            } else if (y82Var instanceof z72) {
                r102 = (z72) y82Var;
                r0.m10110(r102, (w92) r0.f16652);
                if (r0.m10068()) {
                    Matrix matrix4 = r102.f17174;
                    if (matrix4 != null) {
                        ((Canvas) r0.f16660).concat(matrix4);
                    }
                    r0.m10071(r102, r102.f15062);
                    boolean m101084 = r0.m10108();
                    r0.m10103(r102, true);
                }
            } else if (y82Var instanceof b82) {
                r10 = (b82) y82Var;
                c82 c82Var9 = r10.f3066;
                if (c82Var9 != null && !c82Var9.m3936() && (c82Var = r10.f3067) != null && !c82Var.m3936() && (str = r10.f3069) != null) {
                    yx1 yx1Var2 = r10.f2606;
                    if (yx1Var2 == null) {
                        yx1Var2 = yx1.f17008;
                    }
                    if (!str.startsWith("data:") || str.length() < 14 || (indexOf = str.indexOf(44)) == -1 || indexOf < 12 || !";base64".equals(str.substring(indexOf - 7, indexOf))) {
                        bitmap = null;
                    } else {
                        byte[] decode = Base64.decode(str.substring(indexOf + 1), 0);
                        bitmap = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                    }
                    if (bitmap == null) {
                        ((p92) r0.f16651).getClass();
                    } else {
                        r0.m10110(r10, (w92) r0.f16652);
                        if (r0.m10068() && r0.m10109()) {
                            Matrix matrix5 = r10.f3070;
                            if (matrix5 != null) {
                                ((Canvas) r0.f16660).concat(matrix5);
                            }
                            ?? r1 = r10.f3068;
                            float m39354 = r1 != 0 ? r1.m3935(r0) : 0.0f;
                            ?? r33 = r10.f3065;
                            float m3933 = r33 != 0 ? r33.m3933(r0) : 0.0f;
                            float m39355 = r10.f3066.m3935(r0);
                            float m39356 = r10.f3067.m3935(r0);
                            w92 w92Var2 = (w92) r0.f16652;
                            w92Var2.f15643 = new q72(m39354, m3933, m39355, m39356);
                            if (!w92Var2.f15645.f12105.booleanValue()) {
                                q72 q72Var3 = ((w92) r0.f16652).f15643;
                                r0.m10105(q72Var3.f12075, q72Var3.f12076, q72Var3.f12078, q72Var3.f12077);
                            }
                            q72 q72Var4 = new q72(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
                            r10.f15062 = q72Var4;
                            ((Canvas) r0.f16660).concat(m10057(((w92) r0.f16652).f15643, q72Var4, yx1Var2));
                            r0.m10092(r10);
                            r0.m10071(r10, r10.f15062);
                            boolean m101085 = r0.m10108();
                            r0.m10111();
                            ((Canvas) r0.f16660).drawBitmap(bitmap, 0.0f, 0.0f, new Paint());
                        }
                    }
                }
            } else if (y82Var instanceof i82) {
                r10 = (i82) y82Var;
                if (r10.f7080 != null) {
                    r0.m10110(r10, (w92) r0.f16652);
                    if (r0.m10068() && r0.m10109()) {
                        w92 w92Var3 = (w92) r0.f16652;
                        if (w92Var3.f15648 || w92Var3.f15646) {
                            Matrix matrix6 = r10.f16617;
                            if (matrix6 != null) {
                                ((Canvas) r0.f16660).concat(matrix6);
                            }
                            Path path = new s92(r10.f7080).f13404;
                            if (r10.f15062 == null) {
                                r10.f15062 = m10061(path);
                            }
                            r0.m10092(r10);
                            r0.m10074(r10);
                            r0.m10071(r10, r10.f15062);
                            boolean m101086 = r0.m10108();
                            w92 w92Var4 = (w92) r0.f16652;
                            if (w92Var4.f15646) {
                                int i3 = w92Var4.f15645.f12117;
                                path.setFillType((i3 == 0 || vs1.m9748(i3) != 1) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                r0.m10069(r10, path);
                            }
                            if (((w92) r0.f16652).f15648) {
                                r0.m10066(path);
                            }
                            r0.m10104(r10);
                        }
                    }
                }
            } else if (y82Var instanceof n82) {
                r10 = (n82) y82Var;
                c82 c82Var10 = r10.f10107;
                if (c82Var10 != null && r10.f10108 != null && !c82Var10.m3936() && !r10.f10108.m3936()) {
                    r0.m10110(r10, (w92) r0.f16652);
                    if (r0.m10068() && r0.m10109()) {
                        Matrix matrix7 = r10.f16617;
                        if (matrix7 != null) {
                            ((Canvas) r0.f16660).concat(matrix7);
                        }
                        Path m10077 = r0.m10077(r10);
                        r0.m10092(r10);
                        r0.m10074(r10);
                        r0.m10071(r10, r10.f15062);
                        boolean m101087 = r0.m10108();
                        if (((w92) r0.f16652).f15646) {
                            r0.m10069(r10, m10077);
                        }
                        if (((w92) r0.f16652).f15648) {
                            r0.m10066(m10077);
                        }
                    }
                }
            } else if (y82Var instanceof r72) {
                r10 = (r72) y82Var;
                c82 c82Var11 = r10.f12780;
                if (c82Var11 != null && !c82Var11.m3936()) {
                    r0.m10110(r10, (w92) r0.f16652);
                    if (r0.m10068() && r0.m10109()) {
                        Matrix matrix8 = r10.f16617;
                        if (matrix8 != null) {
                            ((Canvas) r0.f16660).concat(matrix8);
                        }
                        Path m10079 = r0.m10079(r10);
                        r0.m10092(r10);
                        r0.m10074(r10);
                        r0.m10071(r10, r10.f15062);
                        boolean m101088 = r0.m10108();
                        if (((w92) r0.f16652).f15646) {
                            r0.m10069(r10, m10079);
                        }
                        if (((w92) r0.f16652).f15648) {
                            r0.m10066(m10079);
                        }
                    }
                }
            } else if (y82Var instanceof w72) {
                r10 = (w72) y82Var;
                c82 c82Var12 = r10.f15591;
                if (c82Var12 != null && r10.f15592 != null && !c82Var12.m3936() && !r10.f15592.m3936()) {
                    r0.m10110(r10, (w92) r0.f16652);
                    if (r0.m10068() && r0.m10109()) {
                        Matrix matrix9 = r10.f16617;
                        if (matrix9 != null) {
                            ((Canvas) r0.f16660).concat(matrix9);
                        }
                        Path m10082 = r0.m10082(r10);
                        r0.m10092(r10);
                        r0.m10074(r10);
                        r0.m10071(r10, r10.f15062);
                        boolean m101089 = r0.m10108();
                        if (((w92) r0.f16652).f15646) {
                            r0.m10069(r10, m10082);
                        }
                        if (((w92) r0.f16652).f15648) {
                            r0.m10066(m10082);
                        }
                    }
                }
            } else if (y82Var instanceof d82) {
                r10 = (d82) y82Var;
                r0.m10110(r10, (w92) r0.f16652);
                if (r0.m10068() && r0.m10109() && ((w92) r0.f16652).f15648) {
                    Matrix matrix10 = r10.f16617;
                    if (matrix10 != null) {
                        ((Canvas) r0.f16660).concat(matrix10);
                    }
                    ?? r9 = r10.f4280;
                    float m39357 = r9 == 0 ? 0.0f : r9.m3935(r0);
                    ?? r12 = r10.f4279;
                    float m39332 = r12 == 0 ? 0.0f : r12.m3933(r0);
                    ?? r34 = r10.f4277;
                    float m39358 = r34 == 0 ? 0.0f : r34.m3935(r0);
                    ?? r42 = r10.f4278;
                    r2 = r42 != 0 ? r42.m3933(r0) : 0.0f;
                    if (r10.f15062 == null) {
                        r10.f15062 = new q72(Math.min(m39357, m39332), Math.min(m39332, r2), Math.abs(m39358 - m39357), Math.abs(r2 - m39332));
                    }
                    Path path2 = new Path();
                    path2.moveTo(m39357, m39332);
                    path2.lineTo(m39358, r2);
                    r0.m10092(r10);
                    r0.m10074(r10);
                    r0.m10071(r10, r10.f15062);
                    boolean m1010810 = r0.m10108();
                    r0.m10066(path2);
                    r0.m10104(r10);
                }
            } else if (y82Var instanceof m82) {
                r10 = (m82) y82Var;
                r0.m10110(r10, (w92) r0.f16652);
                if (r0.m10068() && r0.m10109()) {
                    w92 w92Var5 = (w92) r0.f16652;
                    if (w92Var5.f15648 || w92Var5.f15646) {
                        Matrix matrix11 = r10.f16617;
                        if (matrix11 != null) {
                            ((Canvas) r0.f16660).concat(matrix11);
                        }
                        if (r10.f8868.length >= 2) {
                            Path m10083 = r0.m10083(r10);
                            r0.m10092(r10);
                            r0.m10074(r10);
                            r0.m10071(r10, r10.f15062);
                            boolean m1010811 = r0.m10108();
                            if (((w92) r0.f16652).f15646) {
                                r0.m10069(r10, m10083);
                            }
                            if (((w92) r0.f16652).f15648) {
                                r0.m10066(m10083);
                            }
                            r0.m10104(r10);
                        }
                    }
                }
            } else if (y82Var instanceof l82) {
                r10 = (l82) y82Var;
                r0.m10110(r10, (w92) r0.f16652);
                if (r0.m10068() && r0.m10109()) {
                    w92 w92Var6 = (w92) r0.f16652;
                    if (w92Var6.f15648 || w92Var6.f15646) {
                        Matrix matrix12 = r10.f16617;
                        if (matrix12 != null) {
                            ((Canvas) r0.f16660).concat(matrix12);
                        }
                        if (r10.f8868.length >= 2) {
                            Path m100832 = r0.m10083(r10);
                            r0.m10092(r10);
                            r0.m10074(r10);
                            r0.m10071(r10, r10.f15062);
                            boolean m1010812 = r0.m10108();
                            if (((w92) r0.f16652).f15646) {
                                r0.m10069(r10, m100832);
                            }
                            if (((w92) r0.f16652).f15648) {
                                r0.m10066(m100832);
                            }
                            r0.m10104(r10);
                        }
                    }
                }
            } else if (y82Var instanceof h92) {
                r10 = (h92) y82Var;
                r0.m10110(r10, (w92) r0.f16652);
                if (r0.m10068()) {
                    Matrix matrix13 = r10.f6524;
                    if (matrix13 != null) {
                        ((Canvas) r0.f16660).concat(matrix13);
                    }
                    ArrayList arrayList = r10.f8885;
                    float m39359 = (arrayList == null || arrayList.size() == 0) ? 0.0f : ((c82) r10.f8885.get(0)).m3935(r0);
                    ArrayList arrayList2 = r10.f8887;
                    float m39333 = (arrayList2 == null || arrayList2.size() == 0) ? 0.0f : ((c82) r10.f8887.get(0)).m3933(r0);
                    ArrayList arrayList3 = r10.f8886;
                    float m393510 = (arrayList3 == null || arrayList3.size() == 0) ? 0.0f : ((c82) r10.f8886.get(0)).m3935(r0);
                    ArrayList arrayList4 = r10.f8884;
                    if (arrayList4 != null && arrayList4.size() != 0) {
                        r2 = ((c82) r10.f8884.get(0)).m3933(r0);
                    }
                    q82 q82Var = ((w92) r0.f16652).f15645;
                    int i4 = (q82Var.f12113 == 1 || (i2 = q82Var.f12111) == 2) ? q82Var.f12111 : i2 == 1 ? 3 : 1;
                    if (i4 != 1) {
                        float m10072 = r0.m10072(r10);
                        if (i4 == 2) {
                            m10072 /= 2.0f;
                        }
                        m39359 -= m10072;
                    }
                    if (r10.f15062 == null) {
                        v92 v92Var = new v92(r0, m39359, m39333);
                        r0.m10070(r10, v92Var);
                        RectF rectF = (RectF) v92Var.f15082;
                        r10.f15062 = new q72(rectF.left, rectF.top, rectF.width(), ((RectF) v92Var.f15082).height());
                    }
                    r0.m10092(r10);
                    r0.m10074(r10);
                    r0.m10071(r10, r10.f15062);
                    boolean m1010813 = r0.m10108();
                    r0.m10070(r10, new u92(r0, m39359 + m393510, m39333 + r2));
                }
            }
        }
        r0.m10096();
    }

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public void m10103(t82 t82Var, boolean z) {
        if (z) {
            ((Stack) this.f16657).push(t82Var);
            ((Stack) this.f16654).push(((Canvas) this.f16660).getMatrix());
        }
        Iterator it = t82Var.f13872.iterator();
        while (it.hasNext()) {
            m10102((y82) it.next());
        }
        if (z) {
            ((Stack) this.f16657).pop();
            ((Stack) this.f16654).pop();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0093  */
    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m10104(y72 y72Var) {
        e82 e82Var;
        String str;
        e82 e82Var2;
        String str2;
        e82 e82Var3;
        float f;
        float f2;
        ArrayList arrayList;
        int size;
        q82 q82Var = ((w92) this.f16652).f15645;
        String str3 = q82Var.f12106;
        if (str3 == null && q82Var.f12098 == null && q82Var.f12099 == null) {
            return;
        }
        if (str3 != null) {
            y82 m8140 = y72Var.f16637.m8140(str3);
            if (m8140 != null) {
                e82Var = (e82) m8140;
                str = ((w92) this.f16652).f15645.f12098;
                if (str != null) {
                    y82 m81402 = y72Var.f16637.m8140(str);
                    if (m81402 != null) {
                        e82Var2 = (e82) m81402;
                        str2 = ((w92) this.f16652).f15645.f12099;
                        if (str2 != null) {
                            y82 m81403 = y72Var.f16637.m8140(str2);
                            if (m81403 != null) {
                                e82Var3 = (e82) m81403;
                                if (y72Var instanceof i82) {
                                    int i2 = 2;
                                    if (y72Var instanceof d82) {
                                        d82 d82Var = (d82) y72Var;
                                        c82 c82Var = d82Var.f4280;
                                        float m3935 = c82Var != null ? c82Var.m3935(this) : 0.0f;
                                        c82 c82Var2 = d82Var.f4279;
                                        float m3933 = c82Var2 != null ? c82Var2.m3933(this) : 0.0f;
                                        c82 c82Var3 = d82Var.f4277;
                                        float m39352 = c82Var3 != null ? c82Var3.m3935(this) : 0.0f;
                                        c82 c82Var4 = d82Var.f4278;
                                        r10 = c82Var4 != null ? c82Var4.m3933(this) : 0.0f;
                                        arrayList = new ArrayList(2);
                                        float f3 = m39352 - m3935;
                                        float f4 = r10 - m3933;
                                        arrayList.add(new r92(m3935, m3933, f3, f4));
                                        arrayList.add(new r92(m39352, r10, f3, f4));
                                    } else {
                                        l82 l82Var = (l82) y72Var;
                                        int length = l82Var.f8868.length;
                                        if (length < 2) {
                                            arrayList = null;
                                        } else {
                                            ArrayList arrayList2 = new ArrayList();
                                            float[] fArr = l82Var.f8868;
                                            r92 r92Var = new r92(fArr[0], fArr[1], 0.0f, 0.0f);
                                            float f5 = 0.0f;
                                            while (true) {
                                                f = r92Var.f12828;
                                                f2 = r92Var.f12829;
                                                if (i2 >= length) {
                                                    break;
                                                }
                                                float[] fArr2 = l82Var.f8868;
                                                float f6 = fArr2[i2];
                                                float f7 = fArr2[i2 + 1];
                                                r92Var.m8795(f6, f7);
                                                arrayList2.add(r92Var);
                                                r92Var = new r92(f6, f7, f6 - f2, f7 - f);
                                                i2 += 2;
                                                f5 = f7;
                                                r10 = f6;
                                            }
                                            if (l82Var instanceof m82) {
                                                float[] fArr3 = l82Var.f8868;
                                                float f8 = fArr3[0];
                                                if (r10 != f8) {
                                                    float f9 = fArr3[1];
                                                    if (f5 != f9) {
                                                        r92Var.m8795(f8, f9);
                                                        arrayList2.add(r92Var);
                                                        r92 r92Var2 = new r92(f8, f9, f8 - f2, f9 - f);
                                                        r92Var2.m8794((r92) arrayList2.get(0));
                                                        arrayList2.add(r92Var2);
                                                        arrayList2.set(0, r92Var2);
                                                    }
                                                }
                                            } else {
                                                arrayList2.add(r92Var);
                                            }
                                            arrayList = arrayList2;
                                        }
                                    }
                                } else {
                                    arrayList = new q92(this, ((i82) y72Var).f7080).f12140;
                                }
                                if (arrayList != null || (size = arrayList.size()) == 0) {
                                    return;
                                }
                                q82 q82Var2 = ((w92) this.f16652).f15645;
                                q82Var2.f12099 = null;
                                q82Var2.f12098 = null;
                                q82Var2.f12106 = null;
                                if (e82Var != null) {
                                    m10106(e82Var, (r92) arrayList.get(0));
                                }
                                if (e82Var2 != null) {
                                    for (int i3 = 1; i3 < size - 1; i3++) {
                                        m10106(e82Var2, (r92) arrayList.get(i3));
                                    }
                                }
                                if (e82Var3 != null) {
                                    m10106(e82Var3, (r92) arrayList.get(size - 1));
                                    return;
                                }
                                return;
                            }
                            m10056("Marker reference '%s' not found", ((w92) this.f16652).f15645.f12099);
                        }
                        e82Var3 = null;
                        if (y72Var instanceof i82) {
                        }
                        if (arrayList != null) {
                            return;
                        } else {
                            return;
                        }
                    }
                    m10056("Marker reference '%s' not found", ((w92) this.f16652).f15645.f12098);
                }
                e82Var2 = null;
                str2 = ((w92) this.f16652).f15645.f12099;
                if (str2 != null) {
                }
                e82Var3 = null;
                if (y72Var instanceof i82) {
                }
                if (arrayList != null) {
                }
            } else {
                m10056("Marker reference '%s' not found", ((w92) this.f16652).f15645.f12106);
            }
        }
        e82Var = null;
        str = ((w92) this.f16652).f15645.f12098;
        if (str != null) {
        }
        e82Var2 = null;
        str2 = ((w92) this.f16652).f15645.f12099;
        if (str2 != null) {
        }
        e82Var3 = null;
        if (y72Var instanceof i82) {
        }
        if (arrayList != null) {
        }
    }

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public void m10105(float f, float f2, float f3, float f4) {
        float f5 = f3 + f;
        float f6 = f4 + f2;
        p7 p7Var = ((w92) this.f16652).f15645.O;
        if (p7Var != null) {
            f += ((c82) p7Var.f11545).m3935(this);
            f2 += ((c82) ((w92) this.f16652).f15645.O.f11547).m3933(this);
            f5 -= ((c82) ((w92) this.f16652).f15645.O.f11549).m3935(this);
            f6 -= ((c82) ((w92) this.f16652).f15645.O.f11548).m3933(this);
        }
        ((Canvas) this.f16660).clipRect(f, f2, f5, f6);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f7 A[FALL_THROUGH, PHI: r13
      0x00f7: PHI (r13v29 float) = (r13v21 float), (r13v30 float) binds: [B:51:0x00f2, B:52:0x00f6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x003b  */
    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m10106(e82 e82Var, r92 r92Var) {
        float f;
        q72 q72Var;
        boolean m10108;
        float f2;
        float f3;
        m10097();
        Float f4 = e82Var.f4926;
        float f5 = 0.0f;
        if (f4 != null) {
            if (Float.isNaN(f4.floatValue())) {
                float f6 = r92Var.f12830;
                if (f6 != 0.0f || r92Var.f12827 != 0.0f) {
                    f = (float) Math.toDegrees(Math.atan2(r92Var.f12827, f6));
                }
            } else {
                f = e82Var.f4926.floatValue();
            }
            float m3939 = !e82Var.f4924 ? 1.0f : ((w92) this.f16652).f15645.f12087.m3939();
            this.f16652 = m10091(e82Var);
            Matrix matrix = new Matrix();
            matrix.preTranslate(r92Var.f12829, r92Var.f12828);
            matrix.preRotate(f);
            matrix.preScale(m3939, m3939);
            c82 c82Var = e82Var.f4921;
            float m3935 = c82Var == null ? c82Var.m3935(this) : 0.0f;
            c82 c82Var2 = e82Var.f4922;
            float m3933 = c82Var2 == null ? c82Var2.m3933(this) : 0.0f;
            c82 c82Var3 = e82Var.f4923;
            float m39352 = c82Var3 == null ? c82Var3.m3935(this) : 3.0f;
            c82 c82Var4 = e82Var.f4925;
            float m39332 = c82Var4 != null ? c82Var4.m3933(this) : 3.0f;
            q72Var = e82Var.f3613;
            if (q72Var == null) {
                float f7 = m39352 / q72Var.f12078;
                float f8 = m39332 / q72Var.f12077;
                yx1 yx1Var = e82Var.f2606;
                if (yx1Var == null) {
                    yx1Var = yx1.f17008;
                }
                boolean equals = yx1Var.equals(yx1.f17009);
                xx1 xx1Var = yx1Var.f17011;
                if (!equals) {
                    f7 = yx1Var.f17010 == 2 ? Math.max(f7, f8) : Math.min(f7, f8);
                    f8 = f7;
                }
                matrix.preTranslate((-m3935) * f7, (-m3933) * f8);
                ((Canvas) this.f16660).concat(matrix);
                q72 q72Var2 = e82Var.f3613;
                float f9 = q72Var2.f12078 * f7;
                float f10 = q72Var2.f12077 * f8;
                int ordinal = xx1Var.ordinal();
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        if (ordinal != 5) {
                            if (ordinal != 6) {
                                if (ordinal != 8) {
                                    if (ordinal != 9) {
                                        f3 = 0.0f;
                                        float f11 = m39332 - f10;
                                        switch (xx1Var.ordinal()) {
                                            case 4:
                                            case 5:
                                            case 6:
                                                f11 /= 2.0f;
                                            case 7:
                                            case 8:
                                            case 9:
                                                f5 = 0.0f - f11;
                                                break;
                                        }
                                        if (!((w92) this.f16652).f15645.f12105.booleanValue()) {
                                            m10105(f3, f5, m39352, m39332);
                                        }
                                        matrix.reset();
                                        matrix.preScale(f7, f8);
                                        ((Canvas) this.f16660).concat(matrix);
                                    }
                                }
                            }
                        }
                    }
                    f2 = m39352 - f9;
                    f3 = 0.0f - f2;
                    float f112 = m39332 - f10;
                    switch (xx1Var.ordinal()) {
                    }
                    if (!((w92) this.f16652).f15645.f12105.booleanValue()) {
                    }
                    matrix.reset();
                    matrix.preScale(f7, f8);
                    ((Canvas) this.f16660).concat(matrix);
                }
                f2 = (m39352 - f9) / 2.0f;
                f3 = 0.0f - f2;
                float f1122 = m39332 - f10;
                switch (xx1Var.ordinal()) {
                }
                if (!((w92) this.f16652).f15645.f12105.booleanValue()) {
                }
                matrix.reset();
                matrix.preScale(f7, f8);
                ((Canvas) this.f16660).concat(matrix);
            } else {
                matrix.preTranslate(-m3935, -m3933);
                ((Canvas) this.f16660).concat(matrix);
                if (!((w92) this.f16652).f15645.f12105.booleanValue()) {
                    m10105(0.0f, 0.0f, m39352, m39332);
                }
            }
            m10108 = m10108();
            m10103(e82Var, false);
            if (m10108) {
                m10076(e82Var);
            }
            m10096();
        }
        f = 0.0f;
        if (!e82Var.f4924) {
        }
        this.f16652 = m10091(e82Var);
        Matrix matrix2 = new Matrix();
        matrix2.preTranslate(r92Var.f12829, r92Var.f12828);
        matrix2.preRotate(f);
        matrix2.preScale(m3939, m3939);
        c82 c82Var5 = e82Var.f4921;
        if (c82Var5 == null) {
        }
        c82 c82Var22 = e82Var.f4922;
        if (c82Var22 == null) {
        }
        c82 c82Var32 = e82Var.f4923;
        if (c82Var32 == null) {
        }
        c82 c82Var42 = e82Var.f4925;
        if (c82Var42 != null) {
        }
        q72Var = e82Var.f3613;
        if (q72Var == null) {
        }
        m10108 = m10108();
        m10103(e82Var, false);
        if (m10108) {
        }
        m10096();
    }

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public void m10107(r82 r82Var, c82 c82Var, c82 c82Var2, q72 q72Var, yx1 yx1Var) {
        float f;
        if (c82Var == null || !c82Var.m3936()) {
            if (c82Var2 == null || !c82Var2.m3936()) {
                if (yx1Var == null && (yx1Var = r82Var.f2606) == null) {
                    yx1Var = yx1.f17008;
                }
                m10110(r82Var, (w92) this.f16652);
                if (m10068()) {
                    if (r82Var.f16636 != null) {
                        c82 c82Var3 = r82Var.f12793;
                        float m3935 = c82Var3 != null ? c82Var3.m3935(this) : 0.0f;
                        c82 c82Var4 = r82Var.f12790;
                        r1 = m3935;
                        f = c82Var4 != null ? c82Var4.m3933(this) : 0.0f;
                    } else {
                        f = 0.0f;
                    }
                    w92 w92Var = (w92) this.f16652;
                    q72 q72Var2 = w92Var.f15644;
                    if (q72Var2 == null) {
                        q72Var2 = w92Var.f15643;
                    }
                    float m39352 = c82Var != null ? c82Var.m3935(this) : q72Var2.f12078;
                    float m3933 = c82Var2 != null ? c82Var2.m3933(this) : q72Var2.f12077;
                    w92 w92Var2 = (w92) this.f16652;
                    w92Var2.f15643 = new q72(r1, f, m39352, m3933);
                    if (!w92Var2.f15645.f12105.booleanValue()) {
                        q72 q72Var3 = ((w92) this.f16652).f15643;
                        m10105(q72Var3.f12075, q72Var3.f12076, q72Var3.f12078, q72Var3.f12077);
                    }
                    m10071(r82Var, ((w92) this.f16652).f15643);
                    Canvas canvas = (Canvas) this.f16660;
                    if (q72Var != null) {
                        canvas.concat(m10057(((w92) this.f16652).f15643, q72Var, yx1Var));
                        ((w92) this.f16652).f15644 = r82Var.f3613;
                    } else {
                        canvas.translate(r1, f);
                    }
                    boolean m10108 = m10108();
                    m10111();
                    m10103(r82Var, true);
                    if (m10108) {
                        m10076(r82Var);
                    }
                    m10092(r82Var);
                }
            }
        }
    }

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public boolean m10108() {
        q82 q82Var = ((w92) this.f16652).f15645;
        String str = q82Var.f12095;
        if (q82Var.f12104.floatValue() >= 1.0f) {
            w92 w92Var = (w92) this.f16652;
            if (w92Var.f15645.f12095 == null || !w92Var.f15650) {
                return false;
            }
        }
        ((Canvas) this.f16660).saveLayerAlpha(null, m10058(((w92) this.f16652).f15645.f12104.floatValue()), 31);
        ((Stack) this.f16656).push((w92) this.f16652);
        w92 w92Var2 = (w92) ((w92) this.f16652).clone();
        this.f16652 = w92Var2;
        String str2 = w92Var2.f15645.f12095;
        if (str2 != null && w92Var2.f15650) {
            y82 m8140 = ((p92) this.f16651).m8140(str2);
            if (m8140 == null || !(m8140 instanceof f82)) {
                m10056("Mask reference '%s' not found", ((w92) this.f16652).f15645.f12095);
                ((w92) this.f16652).f15645.f12095 = null;
            } else {
                ((Stack) this.f16655).push((Canvas) this.f16660);
                m10067();
            }
        }
        return true;
    }

    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public boolean m10109() {
        Boolean bool = ((w92) this.f16652).f15645.f12097;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public void m10110(w82 w82Var, w92 w92Var) {
        boolean m5858;
        boolean z = w82Var.f16636 == null;
        q82 q82Var = w92Var.f15645;
        Float valueOf = Float.valueOf(1.0f);
        Boolean bool = Boolean.TRUE;
        q82Var.f12096 = bool;
        if (!z) {
            bool = Boolean.FALSE;
        }
        q82Var.f12105 = bool;
        q82Var.O = null;
        q82Var.f12094 = null;
        q82Var.f12104 = valueOf;
        q82Var.f12100 = t72.f13845;
        q82Var.f12101 = valueOf;
        q82Var.f12095 = null;
        q82Var.f12093 = null;
        q82Var.f12122 = valueOf;
        q82Var.f12121 = null;
        q82Var.f12116 = valueOf;
        q82Var.f12114 = 1;
        q82 q82Var2 = w82Var.f15605;
        if (q82Var2 != null) {
            m10093(w92Var, q82Var2);
        }
        ArrayList arrayList = ((p92) this.f16651).f11584.f5091;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = ((p92) this.f16651).f11584.f5091.iterator();
            while (it.hasNext()) {
                dm dmVar = (dm) it.next();
                fm fmVar = dmVar.f4524;
                ArrayList arrayList2 = new ArrayList();
                y82 y82Var = w82Var;
                while (true) {
                    Object obj = y82Var.f16636;
                    if (obj == null) {
                        break;
                    }
                    arrayList2.add(0, obj);
                    y82Var = (y82) obj;
                }
                int size = arrayList2.size() - 1;
                ArrayList arrayList3 = fmVar.f5668;
                int size2 = arrayList3 == null ? 0 : arrayList3.size();
                ArrayList arrayList4 = fmVar.f5668;
                if (size2 == 1) {
                    m5858 = hm.m5857((gm) arrayList4.get(0), arrayList2, size, w82Var);
                } else {
                    m5858 = hm.m5858(fmVar, (arrayList4 == null ? 0 : arrayList4.size()) - 1, arrayList2, size, w82Var);
                }
                if (m5858) {
                    m10093(w92Var, dmVar.f4523);
                }
            }
        }
        q82 q82Var3 = w82Var.f15606;
        if (q82Var3 != null) {
            m10093(w92Var, q82Var3);
        }
    }

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public void m10111() {
        t72 t72Var;
        q82 q82Var = ((w92) this.f16652).f15645;
        z82 z82Var = q82Var.f12121;
        if (z82Var instanceof t72) {
            t72Var = (t72) z82Var;
        } else if (!(z82Var instanceof u72)) {
            return;
        } else {
            t72Var = q82Var.f12102;
        }
        int i2 = t72Var.f13846;
        Float f = q82Var.f12116;
        if (f != null) {
            i2 |= m10058(f.floatValue()) << 24;
        }
        ((Canvas) this.f16660).drawColor(i2);
    }
}
