package i;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ew2 extends bd3 {
    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public static int m5219(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public static FontFamily m5220(xn0[] xn0VarArr, ContentResolver contentResolver) {
        int i2;
        ParcelFileDescriptor openFileDescriptor;
        int length = xn0VarArr.length;
        FontFamily.Builder builder = null;
        while (i2 < length) {
            xn0 xn0Var = xn0VarArr[i2];
            try {
                openFileDescriptor = contentResolver.openFileDescriptor(xn0Var.f16345, "r", null);
            } catch (IOException unused) {
                continue;
            }
            if (openFileDescriptor != null) {
                try {
                    Font build = new Font.Builder(openFileDescriptor).setWeight(xn0Var.f16346).setSlant(xn0Var.f16343 ? 1 : 0).setTtcIndex(xn0Var.f16344).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(build);
                    } else {
                        builder.addFont(build);
                    }
                } catch (Throwable th) {
                    try {
                        openFileDescriptor.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                    break;
                }
            } else {
                i2 = openFileDescriptor == null ? i2 + 1 : 0;
            }
            openFileDescriptor.close();
        }
        if (builder != null) {
            return builder.build();
        }
        return null;
    }

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public static Font m5221(FontFamily fontFamily, int i2) {
        FontStyle fontStyle = new FontStyle((i2 & 1) != 0 ? 700 : 400, (i2 & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int m5219 = m5219(fontStyle, font.getStyle());
        for (int i3 = 1; i3 < fontFamily.getSize(); i3++) {
            Font font2 = fontFamily.getFont(i3);
            int m52192 = m5219(fontStyle, font2.getStyle());
            if (m52192 < m5219) {
                font = font2;
                m5219 = m52192;
            }
        }
        return font;
    }

    @Override // i.bd3
    /* renamed from: ۥۡ۬ۗ */
    public final Typeface mo3555(Context context, xn0[] xn0VarArr, int i2) {
        try {
            FontFamily m5220 = m5220(xn0VarArr, context.getContentResolver());
            if (m5220 != null) {
                return new Typeface.CustomFallbackBuilder(m5220).setStyle(m5221(m5220, i2).getStyle()).build();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @Override // i.bd3
    /* renamed from: ۦۖۖ */
    public final Typeface mo3779(Context context, List list, int i2) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily m5220 = m5220((xn0[]) list.get(0), contentResolver);
            if (m5220 != null) {
                Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(m5220);
                for (int i3 = 1; i3 < list.size(); i3++) {
                    FontFamily m52202 = m5220((xn0[]) list.get(i3), contentResolver);
                    if (m52202 != null) {
                        customFallbackBuilder.addCustomFallback(m52202);
                    }
                }
                return customFallbackBuilder.setStyle(m5221(m5220, i2).getStyle()).build();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @Override // i.bd3
    /* renamed from: ۦۖۗ */
    public final Typeface mo3780(Context context, Resources resources, int i2, String str, int i3) {
        try {
            Font build = new Font.Builder(resources, i2).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(build).build()).setStyle(build.getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // i.bd3
    /* renamed from: ۦۖۜ */
    public final Typeface mo3556(Context context, un0 un0Var, Resources resources, int i2) {
        try {
            FontFamily.Builder builder = null;
            for (vn0 vn0Var : un0Var.f14754) {
                try {
                    Font build = new Font.Builder(resources, vn0Var.f15375).setWeight(vn0Var.f15377).setSlant(vn0Var.f15379 ? 1 : 0).setTtcIndex(vn0Var.f15374).setFontVariationSettings(vn0Var.f15376).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(build);
                    } else {
                        builder.addFont(build);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily build2 = builder.build();
            return new Typeface.CustomFallbackBuilder(build2).setStyle(m5221(build2, i2).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }
}
