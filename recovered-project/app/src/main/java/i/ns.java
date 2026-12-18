package i;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import com.google.android.flexbox.FlexItem;
import com.turbr00t.idm.R;
import java.lang.reflect.Array;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class ns {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final ThreadLocal f10351 = new ThreadLocal();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0123  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.content.res.Resources] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.lang.Object[], java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v5, types: [android.content.res.TypedArray] */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ColorStateList m7568(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int depth;
        int i2;
        char c;
        int color;
        float f;
        int attributeCount;
        int i3;
        char c2;
        int[] iArr;
        int m8568;
        float f2;
        float f3;
        int i4;
        float cbrt;
        int i5;
        ?? r0 = resources;
        AttributeSet attributeSet2 = attributeSet;
        Resources.Theme theme2 = theme;
        String name = xmlPullParser.getName();
        if (!name.equals("selector")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid color state list tag " + name);
        }
        ?? r4 = 1;
        int depth2 = xmlPullParser.getDepth() + 1;
        int[][] iArr2 = new int[20];
        int[] iArr3 = new int[20];
        int i6 = 0;
        int i7 = 0;
        while (true) {
            int next = xmlPullParser.next();
            if (next == r4 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                int[] iArr4 = o02.f10500;
                ?? obtainAttributes = theme2 == null ? r0.obtainAttributes(attributeSet2, iArr4) : theme2.obtainStyledAttributes(attributeSet2, iArr4, i6, i6);
                int resourceId = obtainAttributes.getResourceId(i6, -1);
                if (resourceId != -1) {
                    ThreadLocal threadLocal = f10351;
                    TypedValue typedValue = (TypedValue) threadLocal.get();
                    if (typedValue == null) {
                        typedValue = new TypedValue();
                        threadLocal.set(typedValue);
                    }
                    r0.getValue(resourceId, typedValue, r4);
                    int i8 = typedValue.type;
                    if (i8 < 28 || i8 > 31) {
                        try {
                            color = m7569(r0, r0.getXml(resourceId), theme2).getDefaultColor();
                        } catch (Exception unused) {
                        }
                        f = !obtainAttributes.hasValue(r4) ? obtainAttributes.getFloat(r4, 1.0f) : obtainAttributes.hasValue(3) ? obtainAttributes.getFloat(3, 1.0f) : 1.0f;
                        c = r4;
                        float f4 = (Build.VERSION.SDK_INT >= 31 || !obtainAttributes.hasValue(2)) ? obtainAttributes.getFloat(4, -1.0f) : obtainAttributes.getFloat(2, -1.0f);
                        obtainAttributes.recycle();
                        attributeCount = attributeSet2.getAttributeCount();
                        int[] iArr5 = new int[attributeCount];
                        i3 = i6;
                        int i9 = i3;
                        while (i3 < attributeCount) {
                            int attributeNameResource = attributeSet2.getAttributeNameResource(i3);
                            if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != R.attr.alpha && attributeNameResource != R.attr.lStar) {
                                int i10 = i9 + 1;
                                if (!attributeSet2.getAttributeBooleanValue(i3, false)) {
                                    attributeNameResource = -attributeNameResource;
                                }
                                iArr5[i9] = attributeNameResource;
                                i9 = i10;
                            }
                            i3++;
                        }
                        int[] trimStateSet = StateSet.trimStateSet(iArr5, i9);
                        float f5 = 100.0f;
                        c2 = (f4 >= 0.0f || f4 > 100.0f) ? (char) 0 : c;
                        if (f == 1.0f || c2 != 0) {
                            int m8563 = qk0.m8563((int) ((Color.alpha(color) * f) + 0.5f), 0, 255);
                            if (c2 == 0) {
                                kn m6562 = kn.m6562(color);
                                float f6 = m6562.f8479;
                                float f7 = m6562.f8478;
                                g93 g93Var = g93.f6017;
                                if (f7 < 1.0d || Math.round(f4) <= 0.0d || Math.round(f4) >= 100.0d) {
                                    iArr = trimStateSet;
                                    i2 = depth2;
                                } else {
                                    float min = f6 < 0.0f ? 0.0f : Math.min(360.0f, f6);
                                    float f8 = 0.0f;
                                    float f9 = f7;
                                    char c3 = c;
                                    kn knVar = null;
                                    while (true) {
                                        if (Math.abs(f8 - f7) >= 0.4f) {
                                            float f10 = 1000.0f;
                                            float f11 = f5;
                                            float f12 = 0.0f;
                                            float f13 = 1000.0f;
                                            kn knVar2 = null;
                                            while (true) {
                                                if (Math.abs(f12 - f11) <= 0.01f) {
                                                    iArr = trimStateSet;
                                                    i2 = depth2;
                                                    f2 = f5;
                                                    break;
                                                }
                                                f2 = f5;
                                                float f14 = ((f11 - f12) / 2.0f) + f12;
                                                iArr = trimStateSet;
                                                int m6564 = kn.m6563(f14, f9, min).m6564(g93.f6017);
                                                float m8585 = qk0.m8585(Color.red(m6564));
                                                float m85852 = qk0.m8585(Color.green(m6564));
                                                float m85853 = qk0.m8585(Color.blue(m6564));
                                                float[] fArr = qk0.f12350[c];
                                                float f15 = ((m85853 * fArr[2]) + ((m85852 * fArr[c]) + (m8585 * fArr[0]))) / f2;
                                                if (f15 <= 0.008856452f) {
                                                    cbrt = f15 * 903.2963f;
                                                    i4 = m6564;
                                                } else {
                                                    i4 = m6564;
                                                    cbrt = (((float) Math.cbrt(f15)) * 116.0f) - 16.0f;
                                                }
                                                float abs = Math.abs(f4 - cbrt);
                                                if (abs < 0.2f) {
                                                    kn m65622 = kn.m6562(i4);
                                                    kn m6563 = kn.m6563(m65622.f8480, m65622.f8478, min);
                                                    float f16 = m65622.f8477 - m6563.f8477;
                                                    float f17 = m65622.f8475 - m6563.f8475;
                                                    float f18 = m65622.f8476 - m6563.f8476;
                                                    i2 = depth2;
                                                    float pow = (float) (Math.pow(Math.sqrt((f18 * f18) + (f17 * f17) + (f16 * f16)), 0.63d) * 1.41d);
                                                    if (pow <= 1.0f) {
                                                        f13 = pow;
                                                        f10 = abs;
                                                        knVar2 = m65622;
                                                    }
                                                } else {
                                                    i2 = depth2;
                                                }
                                                if (f10 == 0.0f && f13 == 0.0f) {
                                                    break;
                                                }
                                                if (cbrt < f4) {
                                                    f12 = f14;
                                                } else {
                                                    f11 = f14;
                                                }
                                                f5 = f2;
                                                trimStateSet = iArr;
                                                depth2 = i2;
                                            }
                                            kn knVar3 = knVar2;
                                            if (c3 == 0) {
                                                if (knVar3 == null) {
                                                    f7 = f9;
                                                    f9 = f8;
                                                } else {
                                                    knVar = knVar3;
                                                }
                                                f3 = ((f7 - f9) / 2.0f) + f9;
                                                f8 = f9;
                                            } else {
                                                if (knVar3 != null) {
                                                    m8568 = knVar3.m6564(g93Var);
                                                    break;
                                                }
                                                f3 = ((f7 - f8) / 2.0f) + f8;
                                                c3 = 0;
                                            }
                                            f9 = f3;
                                            f5 = f2;
                                            trimStateSet = iArr;
                                            depth2 = i2;
                                        } else {
                                            iArr = trimStateSet;
                                            i2 = depth2;
                                            if (knVar != null) {
                                                m8568 = knVar.m6564(g93Var);
                                            }
                                        }
                                    }
                                    color = m8568;
                                }
                                m8568 = qk0.m8568(f4);
                                color = m8568;
                            } else {
                                iArr = trimStateSet;
                                i2 = depth2;
                            }
                            color = (color & FlexItem.MAX_SIZE) | (m8563 << 24);
                        } else {
                            iArr = trimStateSet;
                            i2 = depth2;
                        }
                        i5 = i7 + 1;
                        if (i5 > iArr3.length) {
                            int[] iArr6 = new int[i7 <= 4 ? 8 : i7 << 1];
                            System.arraycopy(iArr3, 0, iArr6, 0, i7);
                            iArr3 = iArr6;
                        }
                        iArr3[i7] = color;
                        if (i5 > iArr2.length) {
                            ?? r1 = (Object[]) Array.newInstance(iArr2.getClass().getComponentType(), i7 > 4 ? i7 << 1 : 8);
                            System.arraycopy(iArr2, 0, r1, 0, i7);
                            iArr2 = r1;
                        }
                        iArr2[i7] = iArr;
                        iArr2 = iArr2;
                        i7 = i5;
                    }
                }
                color = obtainAttributes.getColor(i6, -65281);
                if (!obtainAttributes.hasValue(r4)) {
                }
                c = r4;
                if (Build.VERSION.SDK_INT >= 31) {
                }
                obtainAttributes.recycle();
                attributeCount = attributeSet2.getAttributeCount();
                int[] iArr52 = new int[attributeCount];
                i3 = i6;
                int i92 = i3;
                while (i3 < attributeCount) {
                }
                int[] trimStateSet2 = StateSet.trimStateSet(iArr52, i92);
                float f52 = 100.0f;
                if (f4 >= 0.0f) {
                }
                if (f == 1.0f) {
                }
                int m85632 = qk0.m8563((int) ((Color.alpha(color) * f) + 0.5f), 0, 255);
                if (c2 == 0) {
                }
                color = (color & FlexItem.MAX_SIZE) | (m85632 << 24);
                i5 = i7 + 1;
                if (i5 > iArr3.length) {
                }
                iArr3[i7] = color;
                if (i5 > iArr2.length) {
                }
                iArr2[i7] = iArr;
                iArr2 = iArr2;
                i7 = i5;
            } else {
                i2 = depth2;
                c = r4;
            }
            r0 = resources;
            attributeSet2 = attributeSet;
            theme2 = theme;
            r4 = c;
            depth2 = i2;
            i6 = 0;
        }
        int[] iArr7 = new int[i7];
        int[][] iArr8 = new int[i7];
        System.arraycopy(iArr3, 0, iArr7, 0, i7);
        System.arraycopy(iArr2, 0, iArr8, 0, i7);
        return new ColorStateList(iArr8, iArr7);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static ColorStateList m7569(Resources resources, XmlResourceParser xmlResourceParser, Resources.Theme theme) {
        int next;
        AttributeSet asAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                return m7568(resources, xmlResourceParser, asAttributeSet, theme);
            }
        } while (next != 1);
        throw new XmlPullParserException("No start tag found");
    }
}
