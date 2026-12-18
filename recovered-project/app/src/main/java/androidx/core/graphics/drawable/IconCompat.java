package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.versionedparcelable.CustomVersionedParcelable;
import i.ab2;
import i.b1;
import i.i7;
import i.jk;
import i.jw0;
import i.pe2;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static final PorterDuff.Mode f1028 = PorterDuff.Mode.SRC_IN;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f1029;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int f1030;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public Parcelable f1031;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public String f1032;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public String f1033;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public ColorStateList f1034;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public PorterDuff.Mode f1035;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public Object f1036;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public int f1037;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public byte[] f1038;

    public IconCompat() {
        this.f1037 = -1;
        this.f1038 = null;
        this.f1031 = null;
        this.f1029 = 0;
        this.f1030 = 0;
        this.f1034 = null;
        this.f1035 = f1028;
        this.f1032 = null;
    }

    public IconCompat(int i2) {
        this.f1038 = null;
        this.f1031 = null;
        this.f1029 = 0;
        this.f1030 = 0;
        this.f1034 = null;
        this.f1035 = f1028;
        this.f1032 = null;
        this.f1037 = i2;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static IconCompat m2243(Context context, int i2) {
        context.getClass();
        return m2245(context.getResources(), context.getPackageName(), i2);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static Bitmap m2244(Bitmap bitmap, boolean z) {
        int min = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap createBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(3);
        float f = min;
        float f2 = 0.5f * f;
        float f3 = 0.9166667f * f2;
        if (z) {
            float f4 = 0.010416667f * f;
            paint.setColor(0);
            paint.setShadowLayer(f4, 0.0f, f * 0.020833334f, 1023410176);
            canvas.drawCircle(f2, f2, f3, paint);
            paint.setShadowLayer(f4, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f2, f2, f3, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - min)) / 2.0f, (-(bitmap.getHeight() - min)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f2, f2, f3, paint);
        canvas.setBitmap(null);
        return createBitmap;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static IconCompat m2245(Resources resources, String str, int i2) {
        String str2;
        str.getClass();
        if (i2 != 0) {
            IconCompat iconCompat = new IconCompat(2);
            iconCompat.f1029 = i2;
            if (resources != null) {
                try {
                    iconCompat.f1036 = resources.getResourceName(i2);
                } catch (Resources.NotFoundException unused) {
                    str2 = "Icon resource cannot be found";
                }
            } else {
                iconCompat.f1036 = str;
            }
            iconCompat.f1033 = str;
            return iconCompat;
        }
        str2 = "Drawable resource ID must not be 0";
        jk.m6316(str2);
        return null;
    }

    public final String toString() {
        String str;
        int height;
        if (this.f1037 == -1) {
            return String.valueOf(this.f1036);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f1037) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f1037) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f1036).getWidth());
                sb.append("x");
                height = ((Bitmap) this.f1036).getHeight();
                sb.append(height);
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f1033);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(m2248())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f1029);
                if (this.f1030 != 0) {
                    sb.append(" off=");
                    height = this.f1030;
                    sb.append(height);
                    break;
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f1036);
                break;
        }
        if (this.f1034 != null) {
            sb.append(" tint=");
            sb.append(this.f1034);
        }
        if (this.f1035 != f1028) {
            sb.append(" mode=");
            sb.append(this.f1035);
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final String m2246() {
        int i2 = this.f1037;
        if (i2 == -1) {
            return i7.m6041(this.f1036);
        }
        if (i2 == 2) {
            String str = this.f1033;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.f1036).split(":", -1)[0] : this.f1033;
        }
        jw0.m6364(this, "called getResPackage() on ");
        return null;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final int m2247() {
        int i2 = this.f1037;
        return i2 == -1 ? i7.m6068(this.f1036) : i2;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int m2248() {
        int i2 = this.f1037;
        if (i2 == -1) {
            return i7.m6048(this.f1036);
        }
        if (i2 == 2) {
            return this.f1029;
        }
        jw0.m6364(this, "called getResId() on ");
        return 0;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0003. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Icon m2249(Context context) {
        Icon createWithBitmap;
        Bitmap bitmap;
        ColorStateList colorStateList;
        PorterDuff.Mode mode;
        switch (this.f1037) {
            case -1:
                return (Icon) this.f1036;
            case 0:
            default:
                jk.m6316("Unknown type");
                return null;
            case 1:
                createWithBitmap = Icon.createWithBitmap((Bitmap) this.f1036);
                Icon icon = createWithBitmap;
                colorStateList = this.f1034;
                if (colorStateList != null) {
                    icon.setTintList(colorStateList);
                }
                mode = this.f1035;
                if (mode == f1028) {
                    return icon;
                }
                icon.setTintMode(mode);
                return icon;
            case 2:
                createWithBitmap = Icon.createWithResource(m2246(), this.f1029);
                Icon icon2 = createWithBitmap;
                colorStateList = this.f1034;
                if (colorStateList != null) {
                }
                mode = this.f1035;
                if (mode == f1028) {
                }
                break;
            case 3:
                createWithBitmap = Icon.createWithData((byte[]) this.f1036, this.f1029, this.f1030);
                Icon icon22 = createWithBitmap;
                colorStateList = this.f1034;
                if (colorStateList != null) {
                }
                mode = this.f1035;
                if (mode == f1028) {
                }
                break;
            case 4:
                createWithBitmap = Icon.createWithContentUri((String) this.f1036);
                Icon icon222 = createWithBitmap;
                colorStateList = this.f1034;
                if (colorStateList != null) {
                }
                mode = this.f1035;
                if (mode == f1028) {
                }
                break;
            case 5:
                bitmap = (Bitmap) this.f1036;
                createWithBitmap = pe2.m8200(bitmap);
                Icon icon2222 = createWithBitmap;
                colorStateList = this.f1034;
                if (colorStateList != null) {
                }
                mode = this.f1035;
                if (mode == f1028) {
                }
                break;
            case 6:
                if (Build.VERSION.SDK_INT >= 30) {
                    createWithBitmap = b1.m3594(m2250());
                    Icon icon22222 = createWithBitmap;
                    colorStateList = this.f1034;
                    if (colorStateList != null) {
                    }
                    mode = this.f1035;
                    if (mode == f1028) {
                    }
                } else {
                    if (context == null) {
                        ab2.m3406(m2250(), "Context is required to resolve the file uri of the icon: ");
                        return null;
                    }
                    InputStream m2251 = m2251(context);
                    if (m2251 == null) {
                        jw0.m6357(m2250(), "Cannot load adaptive icon from uri: ");
                        return null;
                    }
                    bitmap = BitmapFactory.decodeStream(m2251);
                    createWithBitmap = pe2.m8200(bitmap);
                    Icon icon222222 = createWithBitmap;
                    colorStateList = this.f1034;
                    if (colorStateList != null) {
                    }
                    mode = this.f1035;
                    if (mode == f1028) {
                    }
                }
                break;
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final Uri m2250() {
        int i2 = this.f1037;
        if (i2 == -1) {
            return i7.m6069(this.f1036);
        }
        if (i2 == 4 || i2 == 6) {
            return Uri.parse((String) this.f1036);
        }
        jw0.m6364(this, "called getUri() on ");
        return null;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final InputStream m2251(Context context) {
        Uri m2250 = m2250();
        String scheme = m2250.getScheme();
        if ("content".equals(scheme) || "file".equals(scheme)) {
            return context.getContentResolver().openInputStream(m2250);
        }
        try {
            return new FileInputStream(new File((String) this.f1036));
        } catch (FileNotFoundException | Exception unused) {
            m2250.toString();
            return null;
        }
    }
}
