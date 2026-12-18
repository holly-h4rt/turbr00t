package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aspsine.multithreaddownload.core.DataUsageInfo;
import i.ev;
import i.jv;
import i.jw0;
import i.kv;
import i.lv;
import i.m02;
import i.mv;
import i.ne0;
import i.nv;
import i.qe3;
import i.vs1;
import i.xz1;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import me.zhanghai.android.materialprogressbar.R;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class e {

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static final SparseIntArray f986;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static final SparseIntArray f987;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static final int[] f988 = {0, 4, 8};

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public String f994;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public String f993 = "";

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public String[] f995 = new String[0];

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f991 = 0;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final HashMap f989 = new HashMap();

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public boolean f990 = true;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final HashMap f992 = new HashMap();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f986 = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        f987 = sparseIntArray2;
        sparseIntArray.append(82, 25);
        sparseIntArray.append(83, 26);
        sparseIntArray.append(85, 29);
        sparseIntArray.append(86, 30);
        sparseIntArray.append(92, 36);
        sparseIntArray.append(91, 35);
        sparseIntArray.append(63, 4);
        sparseIntArray.append(62, 3);
        sparseIntArray.append(58, 1);
        sparseIntArray.append(60, 91);
        sparseIntArray.append(59, 92);
        sparseIntArray.append(101, 6);
        sparseIntArray.append(102, 7);
        sparseIntArray.append(70, 17);
        sparseIntArray.append(71, 18);
        sparseIntArray.append(72, 19);
        sparseIntArray.append(54, 99);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(87, 32);
        sparseIntArray.append(88, 33);
        sparseIntArray.append(69, 10);
        sparseIntArray.append(68, 9);
        sparseIntArray.append(106, 13);
        sparseIntArray.append(R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu, 16);
        sparseIntArray.append(107, 14);
        sparseIntArray.append(104, 11);
        sparseIntArray.append(R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, 15);
        sparseIntArray.append(105, 12);
        sparseIntArray.append(95, 40);
        sparseIntArray.append(80, 39);
        sparseIntArray.append(79, 41);
        sparseIntArray.append(94, 42);
        sparseIntArray.append(78, 20);
        sparseIntArray.append(93, 37);
        sparseIntArray.append(67, 5);
        sparseIntArray.append(81, 87);
        sparseIntArray.append(90, 87);
        sparseIntArray.append(84, 87);
        sparseIntArray.append(61, 87);
        sparseIntArray.append(57, 87);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(96, 95);
        sparseIntArray.append(73, 96);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(97, 54);
        sparseIntArray.append(74, 55);
        sparseIntArray.append(98, 56);
        sparseIntArray.append(75, 57);
        sparseIntArray.append(99, 58);
        sparseIntArray.append(76, 59);
        sparseIntArray.append(64, 61);
        sparseIntArray.append(66, 62);
        sparseIntArray.append(65, 63);
        sparseIntArray.append(28, 64);
        sparseIntArray.append(R.styleable.AppCompatTheme_windowFixedHeightMinor, 65);
        sparseIntArray.append(35, 66);
        sparseIntArray.append(R.styleable.AppCompatTheme_windowFixedWidthMajor, 67);
        sparseIntArray.append(R.styleable.AppCompatTheme_toolbarStyle, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, 68);
        sparseIntArray.append(100, 69);
        sparseIntArray.append(77, 70);
        sparseIntArray.append(R.styleable.AppCompatTheme_textColorSearchUrl, 97);
        sparseIntArray.append(32, 71);
        sparseIntArray.append(30, 72);
        sparseIntArray.append(31, 73);
        sparseIntArray.append(33, 74);
        sparseIntArray.append(29, 75);
        sparseIntArray.append(R.styleable.AppCompatTheme_tooltipForegroundColor, 76);
        sparseIntArray.append(89, 77);
        sparseIntArray.append(R.styleable.AppCompatTheme_windowFixedWidthMinor, 78);
        sparseIntArray.append(56, 80);
        sparseIntArray.append(55, 81);
        sparseIntArray.append(R.styleable.AppCompatTheme_viewInflaterClass, 82);
        sparseIntArray.append(R.styleable.AppCompatTheme_windowFixedHeightMajor, 83);
        sparseIntArray.append(R.styleable.AppCompatTheme_windowActionModeOverlay, 84);
        sparseIntArray.append(R.styleable.AppCompatTheme_windowActionBarOverlay, 85);
        sparseIntArray.append(R.styleable.AppCompatTheme_windowActionBar, 86);
        sparseIntArray2.append(85, 6);
        sparseIntArray2.append(85, 7);
        sparseIntArray2.append(0, 27);
        sparseIntArray2.append(89, 13);
        sparseIntArray2.append(92, 16);
        sparseIntArray2.append(90, 14);
        sparseIntArray2.append(87, 11);
        sparseIntArray2.append(91, 15);
        sparseIntArray2.append(88, 12);
        sparseIntArray2.append(78, 40);
        sparseIntArray2.append(71, 39);
        sparseIntArray2.append(70, 41);
        sparseIntArray2.append(77, 42);
        sparseIntArray2.append(69, 20);
        sparseIntArray2.append(76, 37);
        sparseIntArray2.append(60, 5);
        sparseIntArray2.append(72, 87);
        sparseIntArray2.append(75, 87);
        sparseIntArray2.append(73, 87);
        sparseIntArray2.append(57, 87);
        sparseIntArray2.append(56, 87);
        sparseIntArray2.append(5, 24);
        sparseIntArray2.append(7, 28);
        sparseIntArray2.append(23, 31);
        sparseIntArray2.append(24, 8);
        sparseIntArray2.append(6, 34);
        sparseIntArray2.append(8, 2);
        sparseIntArray2.append(3, 23);
        sparseIntArray2.append(4, 21);
        sparseIntArray2.append(79, 95);
        sparseIntArray2.append(64, 96);
        sparseIntArray2.append(2, 22);
        sparseIntArray2.append(13, 43);
        sparseIntArray2.append(26, 44);
        sparseIntArray2.append(21, 45);
        sparseIntArray2.append(22, 46);
        sparseIntArray2.append(20, 60);
        sparseIntArray2.append(18, 47);
        sparseIntArray2.append(19, 48);
        sparseIntArray2.append(14, 49);
        sparseIntArray2.append(15, 50);
        sparseIntArray2.append(16, 51);
        sparseIntArray2.append(17, 52);
        sparseIntArray2.append(25, 53);
        sparseIntArray2.append(80, 54);
        sparseIntArray2.append(65, 55);
        sparseIntArray2.append(81, 56);
        sparseIntArray2.append(66, 57);
        sparseIntArray2.append(82, 58);
        sparseIntArray2.append(67, 59);
        sparseIntArray2.append(59, 62);
        sparseIntArray2.append(58, 63);
        sparseIntArray2.append(28, 64);
        sparseIntArray2.append(105, 65);
        sparseIntArray2.append(34, 66);
        sparseIntArray2.append(106, 67);
        sparseIntArray2.append(96, 79);
        sparseIntArray2.append(1, 38);
        sparseIntArray2.append(97, 98);
        sparseIntArray2.append(95, 68);
        sparseIntArray2.append(83, 69);
        sparseIntArray2.append(68, 70);
        sparseIntArray2.append(32, 71);
        sparseIntArray2.append(30, 72);
        sparseIntArray2.append(31, 73);
        sparseIntArray2.append(33, 74);
        sparseIntArray2.append(29, 75);
        sparseIntArray2.append(98, 76);
        sparseIntArray2.append(74, 77);
        sparseIntArray2.append(107, 78);
        sparseIntArray2.append(55, 80);
        sparseIntArray2.append(54, 81);
        sparseIntArray2.append(100, 82);
        sparseIntArray2.append(104, 83);
        sparseIntArray2.append(103, 84);
        sparseIntArray2.append(102, 85);
        sparseIntArray2.append(101, 86);
        sparseIntArray2.append(94, 97);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0040  */
    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m2211(Object obj, TypedArray typedArray, int i2, int i3) {
        int i4;
        int i5;
        int dimensionPixelSize;
        int i6;
        if (obj == null) {
            return;
        }
        int i7 = typedArray.peekValue(i2).type;
        boolean z = true;
        int i8 = 0;
        if (i7 == 3) {
            String string = typedArray.getString(i2);
            if (string != null) {
                int indexOf = string.indexOf(61);
                int length = string.length();
                if (indexOf <= 0 || indexOf >= length - 1) {
                    return;
                }
                String substring = string.substring(0, indexOf);
                String substring2 = string.substring(indexOf + 1);
                if (substring2.length() > 0) {
                    String trim = substring.trim();
                    String trim2 = substring2.trim();
                    if ("ratio".equalsIgnoreCase(trim)) {
                        if (obj instanceof ConstraintLayout.LayoutParams) {
                            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) obj;
                            if (i3 == 0) {
                                ((ViewGroup.MarginLayoutParams) layoutParams).width = 0;
                            } else {
                                ((ViewGroup.MarginLayoutParams) layoutParams).height = 0;
                            }
                            m2212(layoutParams, trim2);
                            return;
                        }
                        if (obj instanceof kv) {
                            ((kv) obj).f8652 = trim2;
                            return;
                        } else {
                            if (obj instanceof jv) {
                                ((jv) obj).m6355(5, trim2);
                                return;
                            }
                            return;
                        }
                    }
                    try {
                        if ("weight".equalsIgnoreCase(trim)) {
                            float parseFloat = Float.parseFloat(trim2);
                            if (obj instanceof ConstraintLayout.LayoutParams) {
                                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) obj;
                                if (i3 == 0) {
                                    ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
                                    layoutParams2.f903 = parseFloat;
                                    return;
                                } else {
                                    ((ViewGroup.MarginLayoutParams) layoutParams2).height = 0;
                                    layoutParams2.f904 = parseFloat;
                                    return;
                                }
                            }
                            if (obj instanceof kv) {
                                kv kvVar = (kv) obj;
                                if (i3 == 0) {
                                    kvVar.f8636 = 0;
                                    kvVar.f8659 = parseFloat;
                                    return;
                                } else {
                                    kvVar.f8629 = 0;
                                    kvVar.f8661 = parseFloat;
                                    return;
                                }
                            }
                            if (obj instanceof jv) {
                                jv jvVar = (jv) obj;
                                if (i3 == 0) {
                                    jvVar.m6353(23, 0);
                                    i5 = 39;
                                } else {
                                    jvVar.m6353(21, 0);
                                    i5 = 40;
                                }
                                jvVar.m6354(parseFloat, i5);
                                return;
                            }
                            return;
                        }
                        if ("parent".equalsIgnoreCase(trim)) {
                            float max = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(trim2)));
                            if (obj instanceof ConstraintLayout.LayoutParams) {
                                ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) obj;
                                if (i3 == 0) {
                                    ((ViewGroup.MarginLayoutParams) layoutParams3).width = 0;
                                    layoutParams3.f929 = max;
                                    layoutParams3.f896 = 2;
                                    return;
                                } else {
                                    ((ViewGroup.MarginLayoutParams) layoutParams3).height = 0;
                                    layoutParams3.f927 = max;
                                    layoutParams3.f931 = 2;
                                    return;
                                }
                            }
                            if (obj instanceof kv) {
                                kv kvVar2 = (kv) obj;
                                if (i3 == 0) {
                                    kvVar2.f8636 = 0;
                                    kvVar2.f8683 = max;
                                    kvVar2.f8664 = 2;
                                    return;
                                } else {
                                    kvVar2.f8629 = 0;
                                    kvVar2.f8684 = max;
                                    kvVar2.f8662 = 2;
                                    return;
                                }
                            }
                            if (obj instanceof jv) {
                                jv jvVar2 = (jv) obj;
                                if (i3 == 0) {
                                    jvVar2.m6353(23, 0);
                                    i4 = 54;
                                } else {
                                    jvVar2.m6353(21, 0);
                                    i4 = 55;
                                }
                                jvVar2.m6353(i4, 2);
                                return;
                            }
                            return;
                        }
                        return;
                    } catch (NumberFormatException unused) {
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i7 != 5) {
            dimensionPixelSize = typedArray.getInt(i2, 0);
            if (dimensionPixelSize == -4) {
                i8 = -2;
            } else if (dimensionPixelSize == -3 || (dimensionPixelSize != -2 && dimensionPixelSize != -1)) {
                z = false;
            }
            if (!(obj instanceof ConstraintLayout.LayoutParams)) {
                ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) obj;
                if (i3 == 0) {
                    ((ViewGroup.MarginLayoutParams) layoutParams4).width = i8;
                    layoutParams4.f919 = z;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) layoutParams4).height = i8;
                    layoutParams4.f922 = z;
                    return;
                }
            }
            if (obj instanceof kv) {
                kv kvVar3 = (kv) obj;
                if (i3 == 0) {
                    kvVar3.f8636 = i8;
                    kvVar3.f8674 = z;
                    return;
                } else {
                    kvVar3.f8629 = i8;
                    kvVar3.f8676 = z;
                    return;
                }
            }
            if (obj instanceof jv) {
                jv jvVar3 = (jv) obj;
                if (i3 == 0) {
                    jvVar3.m6353(23, i8);
                    i6 = 80;
                } else {
                    jvVar3.m6353(21, i8);
                    i6 = 81;
                }
                jvVar3.m6352(i6, z);
                return;
            }
            return;
        }
        dimensionPixelSize = typedArray.getDimensionPixelSize(i2, 0);
        z = false;
        i8 = dimensionPixelSize;
        if (!(obj instanceof ConstraintLayout.LayoutParams)) {
        }
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static void m2212(ConstraintLayout.LayoutParams layoutParams, String str) {
        if (str != null) {
            int length = str.length();
            int indexOf = str.indexOf(44);
            int i2 = 0;
            if (indexOf > 0 && indexOf < length - 1) {
                String substring = str.substring(0, indexOf);
                if (!substring.equalsIgnoreCase("W")) {
                    substring.equalsIgnoreCase(DataUsageInfo.HOUR);
                }
                i2 = indexOf + 1;
            }
            int indexOf2 = str.indexOf(58);
            try {
                if (indexOf2 < 0 || indexOf2 >= length - 1) {
                    String substring2 = str.substring(i2);
                    if (substring2.length() > 0) {
                        Float.parseFloat(substring2);
                    }
                } else {
                    String substring3 = str.substring(i2, indexOf2);
                    String substring4 = str.substring(indexOf2 + 1);
                    if (substring3.length() > 0 && substring4.length() > 0) {
                        Float.parseFloat(substring3);
                        Float.parseFloat(substring4);
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        layoutParams.f900 = str;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static int m2213(TypedArray typedArray, int i2, int i3) {
        int resourceId = typedArray.getResourceId(i2, i3);
        return resourceId == -1 ? typedArray.getInt(i2, -1) : resourceId;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:20:0x007a. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:22:0x007e. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:24:0x0083. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x0086. Please report as an issue. */
    /* JADX WARN: Type inference failed for: r3v0, types: [i.jv, java.lang.Object] */
    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static void m2214(d dVar, TypedArray typedArray) {
        int i2;
        int dimensionPixelSize;
        String string;
        int i3;
        int i4;
        float f;
        int i5;
        int i6;
        float dimension;
        int i7;
        int i8;
        boolean z;
        int i9;
        int indexCount = typedArray.getIndexCount();
        ?? obj = new Object();
        obj.f8023 = new int[10];
        obj.f8022 = new int[10];
        obj.f8024 = 0;
        obj.f8017 = new int[10];
        obj.f8015 = new float[10];
        obj.f8016 = 0;
        int i10 = 5;
        obj.f8020 = new int[5];
        obj.f8021 = new String[5];
        obj.f8018 = 0;
        obj.f8019 = new int[4];
        obj.f8013 = new boolean[4];
        obj.f8014 = 0;
        dVar.f982 = obj;
        lv lvVar = dVar.f980;
        lvVar.f9166 = false;
        kv kvVar = dVar.f978;
        kvVar.f8634 = false;
        mv mvVar = dVar.f985;
        mvVar.f9858 = false;
        nv nvVar = dVar.f979;
        nvVar.f10392 = false;
        int i11 = 0;
        while (i11 < indexCount) {
            int index = typedArray.getIndex(i11);
            int i12 = f987.get(index);
            SparseIntArray sparseIntArray = f986;
            int i13 = 2;
            if (i12 != 2) {
                i13 = 31;
                if (i12 != 31) {
                    i13 = 34;
                    if (i12 != 34) {
                        if (i12 != i10) {
                            i13 = 6;
                            if (i12 != 6) {
                                i13 = 7;
                                if (i12 != 7) {
                                    i13 = 8;
                                    if (i12 != 8) {
                                        i13 = 27;
                                        if (i12 != 27) {
                                            i13 = 28;
                                            if (i12 != 28) {
                                                switch (i12) {
                                                    case 11:
                                                        dimensionPixelSize = typedArray.getDimensionPixelSize(index, kvVar.f8665);
                                                        i13 = 11;
                                                        break;
                                                    case 12:
                                                        dimensionPixelSize = typedArray.getDimensionPixelSize(index, kvVar.f8670);
                                                        i13 = 12;
                                                        break;
                                                    case 13:
                                                        dimensionPixelSize = typedArray.getDimensionPixelSize(index, kvVar.f8671);
                                                        i13 = 13;
                                                        break;
                                                    case 14:
                                                        dimensionPixelSize = typedArray.getDimensionPixelSize(index, kvVar.f8667);
                                                        i13 = 14;
                                                        break;
                                                    case 15:
                                                        dimensionPixelSize = typedArray.getDimensionPixelSize(index, kvVar.f8668);
                                                        i13 = 15;
                                                        break;
                                                    case 16:
                                                        dimensionPixelSize = typedArray.getDimensionPixelSize(index, kvVar.f8666);
                                                        i13 = 16;
                                                        break;
                                                    case 17:
                                                        dimensionPixelSize = typedArray.getDimensionPixelOffset(index, kvVar.f8627);
                                                        i13 = 17;
                                                        break;
                                                    case 18:
                                                        dimensionPixelSize = typedArray.getDimensionPixelOffset(index, kvVar.f8628);
                                                        i13 = 18;
                                                        break;
                                                    case 19:
                                                        f = typedArray.getFloat(index, kvVar.f8632);
                                                        i5 = 19;
                                                        obj.m6354(f, i5);
                                                        break;
                                                    case 20:
                                                        f = typedArray.getFloat(index, kvVar.f8647);
                                                        i5 = 20;
                                                        obj.m6354(f, i5);
                                                        break;
                                                    case 21:
                                                        dimensionPixelSize = typedArray.getLayoutDimension(index, kvVar.f8629);
                                                        i13 = 21;
                                                        break;
                                                    case 22:
                                                        dimensionPixelSize = f988[typedArray.getInt(index, mvVar.f9857)];
                                                        i13 = 22;
                                                        break;
                                                    case 23:
                                                        dimensionPixelSize = typedArray.getLayoutDimension(index, kvVar.f8636);
                                                        i13 = 23;
                                                        break;
                                                    case 24:
                                                        dimensionPixelSize = typedArray.getDimensionPixelSize(index, kvVar.f8641);
                                                        i13 = 24;
                                                        break;
                                                    default:
                                                        switch (i12) {
                                                            case 37:
                                                                f = typedArray.getFloat(index, kvVar.f8651);
                                                                i5 = 37;
                                                                obj.m6354(f, i5);
                                                                break;
                                                            case 38:
                                                                dimensionPixelSize = typedArray.getResourceId(index, dVar.f984);
                                                                dVar.f984 = dimensionPixelSize;
                                                                i13 = 38;
                                                                break;
                                                            case 39:
                                                                f = typedArray.getFloat(index, kvVar.f8659);
                                                                i5 = 39;
                                                                obj.m6354(f, i5);
                                                                break;
                                                            case 40:
                                                                f = typedArray.getFloat(index, kvVar.f8661);
                                                                i5 = 40;
                                                                obj.m6354(f, i5);
                                                                break;
                                                            case 41:
                                                                dimensionPixelSize = typedArray.getInt(index, kvVar.f8660);
                                                                i13 = 41;
                                                                break;
                                                            case 42:
                                                                dimensionPixelSize = typedArray.getInt(index, kvVar.f8663);
                                                                i13 = 42;
                                                                break;
                                                            case 43:
                                                                f = typedArray.getFloat(index, mvVar.f9856);
                                                                i5 = 43;
                                                                obj.m6354(f, i5);
                                                                break;
                                                            case 44:
                                                                i6 = 44;
                                                                obj.m6352(44, true);
                                                                dimension = typedArray.getDimension(index, nvVar.f10381);
                                                                obj.m6354(dimension, i6);
                                                                break;
                                                            case 45:
                                                                f = typedArray.getFloat(index, nvVar.f10393);
                                                                i5 = 45;
                                                                obj.m6354(f, i5);
                                                                break;
                                                            case 46:
                                                                f = typedArray.getFloat(index, nvVar.f10386);
                                                                i5 = 46;
                                                                obj.m6354(f, i5);
                                                                break;
                                                            case 47:
                                                                f = typedArray.getFloat(index, nvVar.f10384);
                                                                i5 = 47;
                                                                obj.m6354(f, i5);
                                                                break;
                                                            case 48:
                                                                f = typedArray.getFloat(index, nvVar.f10385);
                                                                i5 = 48;
                                                                obj.m6354(f, i5);
                                                                break;
                                                            case 49:
                                                                f = typedArray.getDimension(index, nvVar.f10389);
                                                                i5 = 49;
                                                                obj.m6354(f, i5);
                                                                break;
                                                            case 50:
                                                                f = typedArray.getDimension(index, nvVar.f10390);
                                                                i5 = 50;
                                                                obj.m6354(f, i5);
                                                                break;
                                                            case 51:
                                                                f = typedArray.getDimension(index, nvVar.f10388);
                                                                i5 = 51;
                                                                obj.m6354(f, i5);
                                                                break;
                                                            case 52:
                                                                f = typedArray.getDimension(index, nvVar.f10382);
                                                                i5 = 52;
                                                                obj.m6354(f, i5);
                                                                break;
                                                            case 53:
                                                                f = typedArray.getDimension(index, nvVar.f10383);
                                                                i5 = 53;
                                                                obj.m6354(f, i5);
                                                                break;
                                                            case 54:
                                                                dimensionPixelSize = typedArray.getInt(index, kvVar.f8664);
                                                                i13 = 54;
                                                                break;
                                                            case 55:
                                                                dimensionPixelSize = typedArray.getInt(index, kvVar.f8662);
                                                                i13 = 55;
                                                                break;
                                                            case 56:
                                                                dimensionPixelSize = typedArray.getDimensionPixelSize(index, kvVar.f8657);
                                                                i13 = 56;
                                                                break;
                                                            case 57:
                                                                dimensionPixelSize = typedArray.getDimensionPixelSize(index, kvVar.f8658);
                                                                i13 = 57;
                                                                break;
                                                            case 58:
                                                                dimensionPixelSize = typedArray.getDimensionPixelSize(index, kvVar.f8655);
                                                                i13 = 58;
                                                                break;
                                                            case 59:
                                                                dimensionPixelSize = typedArray.getDimensionPixelSize(index, kvVar.f8656);
                                                                i13 = 59;
                                                                break;
                                                            case 60:
                                                                f = typedArray.getFloat(index, nvVar.f10391);
                                                                i5 = 60;
                                                                obj.m6354(f, i5);
                                                                break;
                                                            default:
                                                                int i14 = -1;
                                                                switch (i12) {
                                                                    case 62:
                                                                        dimensionPixelSize = typedArray.getDimensionPixelSize(index, kvVar.O);
                                                                        i13 = 62;
                                                                        break;
                                                                    case 63:
                                                                        f = typedArray.getFloat(index, kvVar.f8650);
                                                                        i5 = 63;
                                                                        obj.m6354(f, i5);
                                                                        break;
                                                                    case 64:
                                                                        dimensionPixelSize = m2213(typedArray, index, lvVar.f9165);
                                                                        i13 = 64;
                                                                        break;
                                                                    case 65:
                                                                        i3 = 65;
                                                                        if (typedArray.peekValue(index).type != 3) {
                                                                            string = ne0.f10218[typedArray.getInteger(index, 0)];
                                                                            break;
                                                                        } else {
                                                                            string = typedArray.getString(index);
                                                                            break;
                                                                        }
                                                                    case 66:
                                                                        obj.m6353(66, typedArray.getInt(index, 0));
                                                                        break;
                                                                    case 67:
                                                                        f = typedArray.getFloat(index, lvVar.f9164);
                                                                        i5 = 67;
                                                                        obj.m6354(f, i5);
                                                                        break;
                                                                    case 68:
                                                                        f = typedArray.getFloat(index, mvVar.f9855);
                                                                        i5 = 68;
                                                                        obj.m6354(f, i5);
                                                                        break;
                                                                    case 69:
                                                                        i6 = 69;
                                                                        dimension = typedArray.getFloat(index, 1.0f);
                                                                        obj.m6354(dimension, i6);
                                                                        break;
                                                                    case 70:
                                                                        i6 = 70;
                                                                        dimension = typedArray.getFloat(index, 1.0f);
                                                                        obj.m6354(dimension, i6);
                                                                        break;
                                                                    case 71:
                                                                        break;
                                                                    case 72:
                                                                        i14 = typedArray.getInt(index, kvVar.f8679);
                                                                        i7 = 72;
                                                                        obj.m6353(i7, i14);
                                                                        break;
                                                                    case 73:
                                                                        i14 = typedArray.getDimensionPixelSize(index, kvVar.f8680);
                                                                        i7 = 73;
                                                                        obj.m6353(i7, i14);
                                                                        break;
                                                                    case 74:
                                                                        i8 = 74;
                                                                        obj.m6355(i8, typedArray.getString(index));
                                                                        break;
                                                                    case 75:
                                                                        z = typedArray.getBoolean(index, kvVar.f8677);
                                                                        i9 = 75;
                                                                        obj.m6352(i9, z);
                                                                        break;
                                                                    case 76:
                                                                        i14 = typedArray.getInt(index, lvVar.f9158);
                                                                        i7 = 76;
                                                                        obj.m6353(i7, i14);
                                                                        break;
                                                                    case 77:
                                                                        i8 = 77;
                                                                        obj.m6355(i8, typedArray.getString(index));
                                                                        break;
                                                                    case 78:
                                                                        i14 = typedArray.getInt(index, mvVar.f9859);
                                                                        i7 = 78;
                                                                        obj.m6353(i7, i14);
                                                                        break;
                                                                    case 79:
                                                                        f = typedArray.getFloat(index, lvVar.f9163);
                                                                        i5 = 79;
                                                                        obj.m6354(f, i5);
                                                                        break;
                                                                    case 80:
                                                                        z = typedArray.getBoolean(index, kvVar.f8674);
                                                                        i9 = 80;
                                                                        obj.m6352(i9, z);
                                                                        break;
                                                                    case 81:
                                                                        z = typedArray.getBoolean(index, kvVar.f8676);
                                                                        i9 = 81;
                                                                        obj.m6352(i9, z);
                                                                        break;
                                                                    case 82:
                                                                        i14 = typedArray.getInteger(index, lvVar.f9167);
                                                                        i7 = 82;
                                                                        obj.m6353(i7, i14);
                                                                        break;
                                                                    case 83:
                                                                        i14 = m2213(typedArray, index, nvVar.f10387);
                                                                        i7 = 83;
                                                                        obj.m6353(i7, i14);
                                                                        break;
                                                                    case 84:
                                                                        i14 = typedArray.getInteger(index, lvVar.f9162);
                                                                        i7 = 84;
                                                                        obj.m6353(i7, i14);
                                                                        break;
                                                                    case 85:
                                                                        f = typedArray.getFloat(index, lvVar.f9161);
                                                                        i5 = 85;
                                                                        obj.m6354(f, i5);
                                                                        break;
                                                                    case 86:
                                                                        int i15 = typedArray.peekValue(index).type;
                                                                        if (i15 != 1) {
                                                                            if (i15 == 3) {
                                                                                String string2 = typedArray.getString(index);
                                                                                lvVar.f9156 = string2;
                                                                                obj.m6355(90, string2);
                                                                                if (lvVar.f9156.indexOf("/") > 0) {
                                                                                    int resourceId = typedArray.getResourceId(index, -1);
                                                                                    lvVar.f9155 = resourceId;
                                                                                    obj.m6353(89, resourceId);
                                                                                }
                                                                            } else {
                                                                                i14 = typedArray.getInteger(index, lvVar.f9155);
                                                                            }
                                                                            lvVar.f9157 = i14;
                                                                            i7 = 88;
                                                                            obj.m6353(i7, i14);
                                                                            break;
                                                                        } else {
                                                                            int resourceId2 = typedArray.getResourceId(index, -1);
                                                                            lvVar.f9155 = resourceId2;
                                                                            obj.m6353(89, resourceId2);
                                                                            if (lvVar.f9155 == -1) {
                                                                                break;
                                                                            }
                                                                        }
                                                                        i14 = -2;
                                                                        lvVar.f9157 = i14;
                                                                        i7 = 88;
                                                                        obj.m6353(i7, i14);
                                                                    default:
                                                                        switch (i12) {
                                                                            case 93:
                                                                                dimensionPixelSize = typedArray.getDimensionPixelSize(index, kvVar.f8672);
                                                                                i13 = 93;
                                                                                break;
                                                                            case 94:
                                                                                dimensionPixelSize = typedArray.getDimensionPixelSize(index, kvVar.f8669);
                                                                                i13 = 94;
                                                                                break;
                                                                            case 95:
                                                                                m2211(obj, typedArray, index, 0);
                                                                                break;
                                                                            case 96:
                                                                                m2211(obj, typedArray, index, 1);
                                                                                break;
                                                                            case 97:
                                                                                dimensionPixelSize = typedArray.getInt(index, kvVar.f8675);
                                                                                i13 = 97;
                                                                                break;
                                                                            case 98:
                                                                                if (MotionLayout.f704) {
                                                                                    int resourceId3 = typedArray.getResourceId(index, dVar.f984);
                                                                                    dVar.f984 = resourceId3;
                                                                                    if (resourceId3 != -1) {
                                                                                        break;
                                                                                    }
                                                                                    dVar.f983 = typedArray.getString(index);
                                                                                    break;
                                                                                } else {
                                                                                    if (typedArray.peekValue(index).type != 3) {
                                                                                        dVar.f984 = typedArray.getResourceId(index, dVar.f984);
                                                                                        break;
                                                                                    }
                                                                                    dVar.f983 = typedArray.getString(index);
                                                                                }
                                                                            case 99:
                                                                                z = typedArray.getBoolean(index, kvVar.f8633);
                                                                                i9 = 99;
                                                                                obj.m6352(i9, z);
                                                                                break;
                                                                            default:
                                                                                sparseIntArray.get(index);
                                                                                break;
                                                                        }
                                                                }
                                                        }
                                                }
                                                i11++;
                                                i10 = 5;
                                            } else {
                                                i2 = kvVar.f8644;
                                            }
                                        } else {
                                            dimensionPixelSize = typedArray.getInt(index, kvVar.f8640);
                                        }
                                        obj.m6353(i13, dimensionPixelSize);
                                        i11++;
                                        i10 = 5;
                                    } else {
                                        i2 = kvVar.f8639;
                                    }
                                } else {
                                    i4 = kvVar.f8643;
                                }
                            } else {
                                i4 = kvVar.f8642;
                            }
                            dimensionPixelSize = typedArray.getDimensionPixelOffset(index, i4);
                            obj.m6353(i13, dimensionPixelSize);
                            i11++;
                            i10 = 5;
                        } else {
                            string = typedArray.getString(index);
                            i3 = 5;
                        }
                        obj.m6355(i3, string);
                        i11++;
                        i10 = 5;
                    } else {
                        i2 = kvVar.f8645;
                    }
                } else {
                    i2 = kvVar.f8637;
                }
            } else {
                i2 = kvVar.f8638;
            }
            dimensionPixelSize = typedArray.getDimensionPixelSize(index, i2);
            obj.m6353(i13, dimensionPixelSize);
            i11++;
            i10 = 5;
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static int[] m2215(Barrier barrier, String str) {
        int i2;
        Object designInformation;
        String[] split = str.split(",");
        Context context = barrier.getContext();
        int length = split.length;
        int[] iArr = new int[length];
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            String trim = split[i3].trim();
            try {
                i2 = xz1.class.getField(trim).getInt(null);
            } catch (Exception unused) {
                i2 = 0;
            }
            if (i2 == 0) {
                i2 = context.getResources().getIdentifier(trim, "id", context.getPackageName());
            }
            if (i2 == 0 && barrier.isInEditMode() && (barrier.getParent() instanceof ConstraintLayout) && (designInformation = ((ConstraintLayout) barrier.getParent()).getDesignInformation(0, trim)) != null && (designInformation instanceof Integer)) {
                i2 = ((Integer) designInformation).intValue();
            }
            iArr[i4] = i2;
            i3++;
            i4++;
        }
        return i4 != length ? Arrays.copyOf(iArr, i4) : iArr;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static d m2216(Context context, XmlResourceParser xmlResourceParser) {
        AttributeSet asAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        d dVar = new d();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(asAttributeSet, m02.f9293);
        m2214(dVar, obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        return dVar;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static d m2217(Context context, AttributeSet attributeSet, boolean z) {
        int integer;
        d dVar = new d();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z ? m02.f9293 : m02.f9299);
        if (z) {
            m2214(dVar, obtainStyledAttributes);
        } else {
            int indexCount = obtainStyledAttributes.getIndexCount();
            int i2 = 0;
            while (true) {
                kv kvVar = dVar.f978;
                if (i2 < indexCount) {
                    int index = obtainStyledAttributes.getIndex(i2);
                    mv mvVar = dVar.f985;
                    nv nvVar = dVar.f979;
                    lv lvVar = dVar.f980;
                    if (index != 1 && 23 != index && 24 != index) {
                        lvVar.f9166 = true;
                        kvVar.f8634 = true;
                        mvVar.f9858 = true;
                        nvVar.f10392 = true;
                    }
                    SparseIntArray sparseIntArray = f986;
                    switch (sparseIntArray.get(index)) {
                        case 1:
                            kvVar.f8618 = m2213(obtainStyledAttributes, index, kvVar.f8618);
                            break;
                        case 2:
                            kvVar.f8638 = obtainStyledAttributes.getDimensionPixelSize(index, kvVar.f8638);
                            break;
                        case 3:
                            kvVar.f8625 = m2213(obtainStyledAttributes, index, kvVar.f8625);
                            break;
                        case 4:
                            kvVar.f8626 = m2213(obtainStyledAttributes, index, kvVar.f8626);
                            break;
                        case 5:
                            kvVar.f8652 = obtainStyledAttributes.getString(index);
                            break;
                        case 6:
                            kvVar.f8642 = obtainStyledAttributes.getDimensionPixelOffset(index, kvVar.f8642);
                            break;
                        case 7:
                            kvVar.f8643 = obtainStyledAttributes.getDimensionPixelOffset(index, kvVar.f8643);
                            break;
                        case 8:
                            kvVar.f8639 = obtainStyledAttributes.getDimensionPixelSize(index, kvVar.f8639);
                            break;
                        case 9:
                            kvVar.f8646 = m2213(obtainStyledAttributes, index, kvVar.f8646);
                            break;
                        case 10:
                            kvVar.f8648 = m2213(obtainStyledAttributes, index, kvVar.f8648);
                            break;
                        case 11:
                            kvVar.f8665 = obtainStyledAttributes.getDimensionPixelSize(index, kvVar.f8665);
                            break;
                        case 12:
                            kvVar.f8670 = obtainStyledAttributes.getDimensionPixelSize(index, kvVar.f8670);
                            break;
                        case 13:
                            kvVar.f8671 = obtainStyledAttributes.getDimensionPixelSize(index, kvVar.f8671);
                            break;
                        case 14:
                            kvVar.f8667 = obtainStyledAttributes.getDimensionPixelSize(index, kvVar.f8667);
                            break;
                        case 15:
                            kvVar.f8668 = obtainStyledAttributes.getDimensionPixelSize(index, kvVar.f8668);
                            break;
                        case 16:
                            kvVar.f8666 = obtainStyledAttributes.getDimensionPixelSize(index, kvVar.f8666);
                            break;
                        case 17:
                            kvVar.f8627 = obtainStyledAttributes.getDimensionPixelOffset(index, kvVar.f8627);
                            break;
                        case 18:
                            kvVar.f8628 = obtainStyledAttributes.getDimensionPixelOffset(index, kvVar.f8628);
                            break;
                        case 19:
                            kvVar.f8632 = obtainStyledAttributes.getFloat(index, kvVar.f8632);
                            break;
                        case 20:
                            kvVar.f8647 = obtainStyledAttributes.getFloat(index, kvVar.f8647);
                            break;
                        case 21:
                            kvVar.f8629 = obtainStyledAttributes.getLayoutDimension(index, kvVar.f8629);
                            break;
                        case 22:
                            int i3 = obtainStyledAttributes.getInt(index, mvVar.f9857);
                            mvVar.f9857 = i3;
                            mvVar.f9857 = f988[i3];
                            break;
                        case 23:
                            kvVar.f8636 = obtainStyledAttributes.getLayoutDimension(index, kvVar.f8636);
                            break;
                        case 24:
                            kvVar.f8641 = obtainStyledAttributes.getDimensionPixelSize(index, kvVar.f8641);
                            break;
                        case 25:
                            kvVar.f8630 = m2213(obtainStyledAttributes, index, kvVar.f8630);
                            break;
                        case 26:
                            kvVar.f8631 = m2213(obtainStyledAttributes, index, kvVar.f8631);
                            break;
                        case 27:
                            kvVar.f8640 = obtainStyledAttributes.getInt(index, kvVar.f8640);
                            break;
                        case 28:
                            kvVar.f8644 = obtainStyledAttributes.getDimensionPixelSize(index, kvVar.f8644);
                            break;
                        case 29:
                            kvVar.f8623 = m2213(obtainStyledAttributes, index, kvVar.f8623);
                            break;
                        case 30:
                            kvVar.f8624 = m2213(obtainStyledAttributes, index, kvVar.f8624);
                            break;
                        case 31:
                            kvVar.f8637 = obtainStyledAttributes.getDimensionPixelSize(index, kvVar.f8637);
                            break;
                        case 32:
                            kvVar.f8653 = m2213(obtainStyledAttributes, index, kvVar.f8653);
                            break;
                        case 33:
                            kvVar.f8654 = m2213(obtainStyledAttributes, index, kvVar.f8654);
                            break;
                        case 34:
                            kvVar.f8645 = obtainStyledAttributes.getDimensionPixelSize(index, kvVar.f8645);
                            break;
                        case 35:
                            kvVar.f8622 = m2213(obtainStyledAttributes, index, kvVar.f8622);
                            break;
                        case 36:
                            kvVar.f8621 = m2213(obtainStyledAttributes, index, kvVar.f8621);
                            break;
                        case 37:
                            kvVar.f8651 = obtainStyledAttributes.getFloat(index, kvVar.f8651);
                            break;
                        case 38:
                            dVar.f984 = obtainStyledAttributes.getResourceId(index, dVar.f984);
                            break;
                        case 39:
                            kvVar.f8659 = obtainStyledAttributes.getFloat(index, kvVar.f8659);
                            break;
                        case 40:
                            kvVar.f8661 = obtainStyledAttributes.getFloat(index, kvVar.f8661);
                            break;
                        case 41:
                            kvVar.f8660 = obtainStyledAttributes.getInt(index, kvVar.f8660);
                            break;
                        case 42:
                            kvVar.f8663 = obtainStyledAttributes.getInt(index, kvVar.f8663);
                            break;
                        case 43:
                            mvVar.f9856 = obtainStyledAttributes.getFloat(index, mvVar.f9856);
                            break;
                        case 44:
                            nvVar.f10380 = true;
                            nvVar.f10381 = obtainStyledAttributes.getDimension(index, nvVar.f10381);
                            break;
                        case 45:
                            nvVar.f10393 = obtainStyledAttributes.getFloat(index, nvVar.f10393);
                            break;
                        case 46:
                            nvVar.f10386 = obtainStyledAttributes.getFloat(index, nvVar.f10386);
                            break;
                        case 47:
                            nvVar.f10384 = obtainStyledAttributes.getFloat(index, nvVar.f10384);
                            break;
                        case 48:
                            nvVar.f10385 = obtainStyledAttributes.getFloat(index, nvVar.f10385);
                            break;
                        case 49:
                            nvVar.f10389 = obtainStyledAttributes.getDimension(index, nvVar.f10389);
                            break;
                        case 50:
                            nvVar.f10390 = obtainStyledAttributes.getDimension(index, nvVar.f10390);
                            break;
                        case 51:
                            nvVar.f10388 = obtainStyledAttributes.getDimension(index, nvVar.f10388);
                            break;
                        case 52:
                            nvVar.f10382 = obtainStyledAttributes.getDimension(index, nvVar.f10382);
                            break;
                        case 53:
                            nvVar.f10383 = obtainStyledAttributes.getDimension(index, nvVar.f10383);
                            break;
                        case 54:
                            kvVar.f8664 = obtainStyledAttributes.getInt(index, kvVar.f8664);
                            break;
                        case 55:
                            kvVar.f8662 = obtainStyledAttributes.getInt(index, kvVar.f8662);
                            break;
                        case 56:
                            kvVar.f8657 = obtainStyledAttributes.getDimensionPixelSize(index, kvVar.f8657);
                            break;
                        case 57:
                            kvVar.f8658 = obtainStyledAttributes.getDimensionPixelSize(index, kvVar.f8658);
                            break;
                        case 58:
                            kvVar.f8655 = obtainStyledAttributes.getDimensionPixelSize(index, kvVar.f8655);
                            break;
                        case 59:
                            kvVar.f8656 = obtainStyledAttributes.getDimensionPixelSize(index, kvVar.f8656);
                            break;
                        case 60:
                            nvVar.f10391 = obtainStyledAttributes.getFloat(index, nvVar.f10391);
                            break;
                        case 61:
                            kvVar.f8649 = m2213(obtainStyledAttributes, index, kvVar.f8649);
                            break;
                        case 62:
                            kvVar.O = obtainStyledAttributes.getDimensionPixelSize(index, kvVar.O);
                            break;
                        case 63:
                            kvVar.f8650 = obtainStyledAttributes.getFloat(index, kvVar.f8650);
                            break;
                        case 64:
                            lvVar.f9165 = m2213(obtainStyledAttributes, index, lvVar.f9165);
                            break;
                        case 65:
                            lvVar.f9160 = obtainStyledAttributes.peekValue(index).type == 3 ? obtainStyledAttributes.getString(index) : ne0.f10218[obtainStyledAttributes.getInteger(index, 0)];
                            break;
                        case 66:
                            lvVar.f9159 = obtainStyledAttributes.getInt(index, 0);
                            break;
                        case 67:
                            lvVar.f9164 = obtainStyledAttributes.getFloat(index, lvVar.f9164);
                            break;
                        case 68:
                            mvVar.f9855 = obtainStyledAttributes.getFloat(index, mvVar.f9855);
                            break;
                        case 69:
                            kvVar.f8683 = obtainStyledAttributes.getFloat(index, 1.0f);
                            break;
                        case 70:
                            kvVar.f8684 = obtainStyledAttributes.getFloat(index, 1.0f);
                            break;
                        case 71:
                            break;
                        case 72:
                            kvVar.f8679 = obtainStyledAttributes.getInt(index, kvVar.f8679);
                            break;
                        case 73:
                            kvVar.f8680 = obtainStyledAttributes.getDimensionPixelSize(index, kvVar.f8680);
                            break;
                        case 74:
                            kvVar.f8682 = obtainStyledAttributes.getString(index);
                            break;
                        case 75:
                            kvVar.f8677 = obtainStyledAttributes.getBoolean(index, kvVar.f8677);
                            break;
                        case 76:
                            lvVar.f9158 = obtainStyledAttributes.getInt(index, lvVar.f9158);
                            break;
                        case 77:
                            kvVar.f8673 = obtainStyledAttributes.getString(index);
                            break;
                        case 78:
                            mvVar.f9859 = obtainStyledAttributes.getInt(index, mvVar.f9859);
                            break;
                        case 79:
                            lvVar.f9163 = obtainStyledAttributes.getFloat(index, lvVar.f9163);
                            break;
                        case 80:
                            kvVar.f8674 = obtainStyledAttributes.getBoolean(index, kvVar.f8674);
                            break;
                        case 81:
                            kvVar.f8676 = obtainStyledAttributes.getBoolean(index, kvVar.f8676);
                            break;
                        case 82:
                            lvVar.f9167 = obtainStyledAttributes.getInteger(index, lvVar.f9167);
                            break;
                        case 83:
                            nvVar.f10387 = m2213(obtainStyledAttributes, index, nvVar.f10387);
                            break;
                        case 84:
                            lvVar.f9162 = obtainStyledAttributes.getInteger(index, lvVar.f9162);
                            break;
                        case 85:
                            lvVar.f9161 = obtainStyledAttributes.getFloat(index, lvVar.f9161);
                            break;
                        case 86:
                            int i4 = obtainStyledAttributes.peekValue(index).type;
                            if (i4 == 1) {
                                int resourceId = obtainStyledAttributes.getResourceId(index, -1);
                                lvVar.f9155 = resourceId;
                                if (resourceId == -1) {
                                    break;
                                }
                                integer = -2;
                            } else if (i4 == 3) {
                                String string = obtainStyledAttributes.getString(index);
                                lvVar.f9156 = string;
                                if (string.indexOf("/") <= 0) {
                                    lvVar.f9157 = -1;
                                    break;
                                } else {
                                    lvVar.f9155 = obtainStyledAttributes.getResourceId(index, -1);
                                    integer = -2;
                                }
                            } else {
                                integer = obtainStyledAttributes.getInteger(index, lvVar.f9155);
                            }
                            lvVar.f9157 = integer;
                            break;
                        case 87:
                        case 88:
                        case 89:
                        case 90:
                        default:
                            sparseIntArray.get(index);
                            break;
                        case 91:
                            kvVar.f8619 = m2213(obtainStyledAttributes, index, kvVar.f8619);
                            break;
                        case 92:
                            kvVar.f8620 = m2213(obtainStyledAttributes, index, kvVar.f8620);
                            break;
                        case 93:
                            kvVar.f8672 = obtainStyledAttributes.getDimensionPixelSize(index, kvVar.f8672);
                            break;
                        case 94:
                            kvVar.f8669 = obtainStyledAttributes.getDimensionPixelSize(index, kvVar.f8669);
                            break;
                        case 95:
                            m2211(kvVar, obtainStyledAttributes, index, 0);
                            break;
                        case 96:
                            m2211(kvVar, obtainStyledAttributes, index, 1);
                            break;
                        case 97:
                            kvVar.f8675 = obtainStyledAttributes.getInt(index, kvVar.f8675);
                            break;
                    }
                    i2++;
                } else if (kvVar.f8682 != null) {
                    kvVar.f8681 = null;
                }
            }
        }
        obtainStyledAttributes.recycle();
        return dVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x01a2, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:11:0x001f. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:37:0x0060. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a0 A[Catch: IOException | XmlPullParserException -> 0x01a8, IOException | XmlPullParserException -> 0x01a8, TryCatch #0 {IOException | XmlPullParserException -> 0x01a8, blocks: (B:2:0x0000, B:10:0x0011, B:11:0x001f, B:15:0x0024, B:21:0x002d, B:24:0x0047, B:27:0x0036, B:31:0x003f, B:14:0x01a2, B:14:0x01a2, B:35:0x0055, B:38:0x0065, B:38:0x0065, B:40:0x006d, B:40:0x006d, B:43:0x0077, B:43:0x0077, B:47:0x00a0, B:47:0x00a0, B:50:0x00a7, B:50:0x00a7, B:51:0x00bf, B:51:0x00bf, B:53:0x0080, B:53:0x0080, B:55:0x0088, B:55:0x0088, B:58:0x0096, B:58:0x0096, B:61:0x00c0, B:61:0x00c0, B:63:0x00c8, B:63:0x00c8, B:66:0x00d8, B:66:0x00d8, B:69:0x00e2, B:69:0x00e2, B:72:0x00ed, B:72:0x00ed, B:73:0x0105, B:73:0x0105, B:75:0x0106, B:75:0x0106, B:78:0x0110, B:78:0x0110, B:81:0x011b, B:81:0x011b, B:82:0x0133, B:82:0x0133, B:84:0x0134, B:84:0x0134, B:86:0x013c, B:86:0x013c, B:89:0x0145, B:89:0x0145, B:92:0x014f, B:92:0x014f, B:95:0x0159, B:95:0x0159, B:96:0x0171, B:96:0x0171, B:98:0x0172, B:98:0x0172, B:101:0x017c, B:101:0x017c, B:104:0x0186, B:104:0x0186, B:105:0x019e, B:105:0x019e, B:108:0x019f, B:108:0x019f), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a7 A[SYNTHETIC] */
    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2218(Context context, XmlResourceParser xmlResourceParser) {
        try {
            int eventType = xmlResourceParser.getEventType();
            d dVar = null;
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlResourceParser.getName();
                } else if (eventType == 2) {
                    String name = xmlResourceParser.getName();
                    switch (name.hashCode()) {
                        case -2025855158:
                            if (!name.equals("Layout")) {
                                continue;
                            } else {
                                if (dVar == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                dVar.f978.m6636(context, Xml.asAttributeSet(xmlResourceParser));
                                break;
                            }
                        case -1984451626:
                            if (!name.equals("Motion")) {
                                continue;
                            } else {
                                if (dVar == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                dVar.f980.m6916(context, Xml.asAttributeSet(xmlResourceParser));
                                break;
                            }
                        case -1962203927:
                            if (!name.equals("ConstraintOverride")) {
                                break;
                            } else {
                                dVar = m2217(context, Xml.asAttributeSet(xmlResourceParser), true);
                                break;
                            }
                        case -1269513683:
                            if (!name.equals("PropertySet")) {
                                continue;
                            } else {
                                if (dVar == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                dVar.f985.m7323(context, Xml.asAttributeSet(xmlResourceParser));
                                break;
                            }
                        case -1238332596:
                            if (!name.equals("Transform")) {
                                continue;
                            } else {
                                if (dVar == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                dVar.f979.m7575(context, Xml.asAttributeSet(xmlResourceParser));
                                break;
                            }
                        case -71750448:
                            if (!name.equals("Guideline")) {
                                break;
                            } else {
                                dVar = m2217(context, Xml.asAttributeSet(xmlResourceParser), false);
                                kv kvVar = dVar.f978;
                                kvVar.f8635 = true;
                                kvVar.f8634 = true;
                                break;
                            }
                        case 366511058:
                            if (!name.equals("CustomMethod")) {
                                continue;
                            }
                            if (dVar != null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                            }
                            ev.m5207(context, xmlResourceParser, dVar.f981);
                            break;
                        case 1331510167:
                            if (!name.equals("Barrier")) {
                                break;
                            } else {
                                dVar = m2217(context, Xml.asAttributeSet(xmlResourceParser), false);
                                dVar.f978.f8678 = 1;
                                break;
                            }
                        case 1791837707:
                            if (!name.equals("CustomAttribute")) {
                                continue;
                            } else if (dVar != null) {
                            }
                            break;
                        case 1803088381:
                            if (!name.equals("Constraint")) {
                                break;
                            } else {
                                dVar = m2217(context, Xml.asAttributeSet(xmlResourceParser), false);
                                break;
                            }
                    }
                } else if (eventType == 3) {
                    String lowerCase = xmlResourceParser.getName().toLowerCase(Locale.ROOT);
                    switch (lowerCase.hashCode()) {
                        case -2075718416:
                            if (!lowerCase.equals("guideline")) {
                                break;
                            }
                            this.f992.put(Integer.valueOf(dVar.f984), dVar);
                            dVar = null;
                            break;
                        case -190376483:
                            if (!lowerCase.equals("constraint")) {
                                break;
                            } else {
                                this.f992.put(Integer.valueOf(dVar.f984), dVar);
                                dVar = null;
                                break;
                            }
                        case 426575017:
                            if (!lowerCase.equals("constraintoverride")) {
                                break;
                            } else {
                                this.f992.put(Integer.valueOf(dVar.f984), dVar);
                                dVar = null;
                                break;
                            }
                        case 2146106725:
                            if (!lowerCase.equals("constraintset")) {
                                break;
                            } else {
                                return;
                            }
                    }
                } else {
                    continue;
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m2219(ConstraintLayout constraintLayout) {
        int i2;
        HashMap hashMap;
        int i3;
        int i4;
        ev evVar;
        e eVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap hashMap2 = eVar.f992;
        hashMap2.clear();
        int i5 = 0;
        while (i5 < childCount) {
            View childAt = constraintLayout.getChildAt(i5);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (eVar.f990 && id == -1) {
                jw0.m6363("All children of ConstraintLayout must have ids to use ConstraintSet");
                return;
            }
            if (!hashMap2.containsKey(Integer.valueOf(id))) {
                hashMap2.put(Integer.valueOf(id), new d());
            }
            d dVar = (d) hashMap2.get(Integer.valueOf(id));
            if (dVar == null) {
                i2 = childCount;
                hashMap = hashMap2;
                i3 = i5;
            } else {
                mv mvVar = dVar.f985;
                kv kvVar = dVar.f978;
                nv nvVar = dVar.f979;
                HashMap hashMap3 = new HashMap();
                Class<?> cls = childAt.getClass();
                HashMap hashMap4 = eVar.f989;
                for (String str : hashMap4.keySet()) {
                    int i6 = childCount;
                    ev evVar2 = (ev) hashMap4.get(str);
                    HashMap hashMap5 = hashMap2;
                    try {
                        if (str.equals("BackgroundColor")) {
                            i4 = i5;
                            try {
                                evVar = new ev(evVar2, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor()));
                            } catch (IllegalAccessException | InvocationTargetException unused) {
                                vs1.m9758(" Custom Attribute \"", str, "\" not found on ").append(cls.getName());
                                hashMap2 = hashMap5;
                                childCount = i6;
                                i5 = i4;
                            } catch (NoSuchMethodException unused2) {
                                hashMap2 = hashMap5;
                                childCount = i6;
                                i5 = i4;
                            }
                        } else {
                            i4 = i5;
                            evVar = new ev(evVar2, cls.getMethod("getMap" + str, null).invoke(childAt, null));
                        }
                        hashMap3.put(str, evVar);
                    } catch (IllegalAccessException | InvocationTargetException unused3) {
                        i4 = i5;
                    } catch (NoSuchMethodException unused4) {
                        i4 = i5;
                    }
                    hashMap2 = hashMap5;
                    childCount = i6;
                    i5 = i4;
                }
                i2 = childCount;
                hashMap = hashMap2;
                i3 = i5;
                dVar.f981 = hashMap3;
                dVar.m2210(id, layoutParams);
                mvVar.f9857 = childAt.getVisibility();
                mvVar.f9856 = childAt.getAlpha();
                nvVar.f10391 = childAt.getRotation();
                nvVar.f10393 = childAt.getRotationX();
                nvVar.f10386 = childAt.getRotationY();
                nvVar.f10384 = childAt.getScaleX();
                nvVar.f10385 = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    nvVar.f10389 = pivotX;
                    nvVar.f10390 = pivotY;
                }
                nvVar.f10388 = childAt.getTranslationX();
                nvVar.f10382 = childAt.getTranslationY();
                nvVar.f10383 = childAt.getTranslationZ();
                if (nvVar.f10380) {
                    nvVar.f10381 = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    kvVar.f8677 = barrier.getAllowsGoneWidget();
                    kvVar.f8681 = barrier.getReferencedIds();
                    kvVar.f8679 = barrier.getType();
                    kvVar.f8680 = barrier.getMargin();
                }
            }
            i5 = i3 + 1;
            eVar = this;
            hashMap2 = hashMap;
            childCount = i2;
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final d m2220(int i2) {
        Integer valueOf = Integer.valueOf(i2);
        HashMap hashMap = this.f992;
        if (hashMap.containsKey(valueOf)) {
            return (d) hashMap.get(Integer.valueOf(i2));
        }
        return null;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void m2221(Context context, int i2) {
        XmlResourceParser xml = context.getResources().getXml(i2);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    d m2217 = m2217(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        m2217.f978.f8635 = true;
                    }
                    this.f992.put(Integer.valueOf(m2217.f984), m2217);
                }
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final d m2222(int i2) {
        Integer valueOf = Integer.valueOf(i2);
        HashMap hashMap = this.f992;
        if (!hashMap.containsKey(valueOf)) {
            hashMap.put(Integer.valueOf(i2), new d());
        }
        return (d) hashMap.get(Integer.valueOf(i2));
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2223(ConstraintLayout constraintLayout) {
        m2225(constraintLayout);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2224(MotionLayout motionLayout) {
        d dVar;
        int childCount = motionLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = motionLayout.getChildAt(i2);
            int id = childAt.getId();
            Integer valueOf = Integer.valueOf(id);
            HashMap hashMap = this.f992;
            if (!hashMap.containsKey(valueOf)) {
                qe3.m8515(childAt);
            } else if (this.f990 && id == -1) {
                jw0.m6363("All children of ConstraintLayout must have ids to use ConstraintSet");
                return;
            } else if (hashMap.containsKey(Integer.valueOf(id)) && (dVar = (d) hashMap.get(Integer.valueOf(id))) != null) {
                ev.m5206(childAt, dVar.f981);
            }
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m2225(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        HashMap hashMap = this.f992;
        HashSet hashSet = new HashSet(hashMap.keySet());
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = constraintLayout.getChildAt(i2);
            int id = childAt.getId();
            if (!hashMap.containsKey(Integer.valueOf(id))) {
                qe3.m8515(childAt);
            } else {
                if (this.f990 && id == -1) {
                    jw0.m6363("All children of ConstraintLayout must have ids to use ConstraintSet");
                    return;
                }
                if (id != -1 && hashMap.containsKey(Integer.valueOf(id))) {
                    hashSet.remove(Integer.valueOf(id));
                    d dVar = (d) hashMap.get(Integer.valueOf(id));
                    if (dVar != null) {
                        mv mvVar = dVar.f985;
                        kv kvVar = dVar.f978;
                        nv nvVar = dVar.f979;
                        if (childAt instanceof Barrier) {
                            kvVar.f8678 = 1;
                            Barrier barrier = (Barrier) childAt;
                            barrier.setId(id);
                            barrier.setType(kvVar.f8679);
                            barrier.setMargin(kvVar.f8680);
                            barrier.setAllowsGoneWidget(kvVar.f8677);
                            int[] iArr = kvVar.f8681;
                            if (iArr != null) {
                                barrier.setReferencedIds(iArr);
                            } else {
                                String str = kvVar.f8682;
                                if (str != null) {
                                    int[] m2215 = m2215(barrier, str);
                                    kvVar.f8681 = m2215;
                                    barrier.setReferencedIds(m2215);
                                }
                            }
                        }
                        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
                        layoutParams.m2202();
                        dVar.m2209(layoutParams);
                        ev.m5206(childAt, dVar.f981);
                        childAt.setLayoutParams(layoutParams);
                        if (mvVar.f9859 == 0) {
                            childAt.setVisibility(mvVar.f9857);
                        }
                        childAt.setAlpha(mvVar.f9856);
                        childAt.setRotation(nvVar.f10391);
                        childAt.setRotationX(nvVar.f10393);
                        childAt.setRotationY(nvVar.f10386);
                        childAt.setScaleX(nvVar.f10384);
                        childAt.setScaleY(nvVar.f10385);
                        if (nvVar.f10387 != -1) {
                            if (((View) childAt.getParent()).findViewById(nvVar.f10387) != null) {
                                float bottom = (r5.getBottom() + r5.getTop()) / 2.0f;
                                float right = (r5.getRight() + r5.getLeft()) / 2.0f;
                                if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                    childAt.setPivotX(right - childAt.getLeft());
                                    childAt.setPivotY(bottom - childAt.getTop());
                                }
                            }
                        } else {
                            if (!Float.isNaN(nvVar.f10389)) {
                                childAt.setPivotX(nvVar.f10389);
                            }
                            if (!Float.isNaN(nvVar.f10390)) {
                                childAt.setPivotY(nvVar.f10390);
                            }
                        }
                        childAt.setTranslationX(nvVar.f10388);
                        childAt.setTranslationY(nvVar.f10382);
                        childAt.setTranslationZ(nvVar.f10383);
                        if (nvVar.f10380) {
                            childAt.setElevation(nvVar.f10381);
                        }
                    }
                }
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            d dVar2 = (d) hashMap.get(num);
            if (dVar2 != null) {
                kv kvVar2 = dVar2.f978;
                if (kvVar2.f8678 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    int[] iArr2 = kvVar2.f8681;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = kvVar2.f8682;
                        if (str2 != null) {
                            int[] m22152 = m2215(barrier2, str2);
                            kvVar2.f8681 = m22152;
                            barrier2.setReferencedIds(m22152);
                        }
                    }
                    barrier2.setType(kvVar2.f8679);
                    barrier2.setMargin(kvVar2.f8680);
                    ConstraintLayout.LayoutParams generateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                    barrier2.m2191();
                    dVar2.m2209(generateDefaultLayoutParams);
                    constraintLayout.addView(barrier2, generateDefaultLayoutParams);
                }
                if (kvVar2.f8635) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    ConstraintLayout.LayoutParams generateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                    dVar2.m2209(generateDefaultLayoutParams2);
                    constraintLayout.addView(guideline, generateDefaultLayoutParams2);
                }
            }
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt2 = constraintLayout.getChildAt(i3);
            if (childAt2 instanceof ConstraintHelper) {
                ((ConstraintHelper) childAt2).mo2150(constraintLayout);
            }
        }
    }
}
