package androidx.media3.ui;

import android.content.Context;
import android.text.Html;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.SparseArray;
import android.webkit.WebView;
import android.widget.FrameLayout;
import i.ak2;
import i.b23;
import i.f30;
import i.jg2;
import i.kg2;
import i.lg2;
import i.ma3;
import i.na3;
import i.ne0;
import i.q23;
import i.ry;
import i.vs1;
import i.wn;
import i.y21;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class WebViewSubtitleOutput extends FrameLayout implements ak2 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public float f1395;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public float f1396;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final CanvasSubtitleOutput f1397;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ma3 f1398;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public wn f1399;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public List f1400;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [i.ma3, android.view.View, android.webkit.WebView] */
    public WebViewSubtitleOutput(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1400 = Collections.EMPTY_LIST;
        this.f1399 = wn.f15838;
        this.f1395 = 0.0533f;
        this.f1396 = 0.08f;
        CanvasSubtitleOutput canvasSubtitleOutput = new CanvasSubtitleOutput(context, attributeSet);
        this.f1397 = canvasSubtitleOutput;
        ?? webView = new WebView(context, attributeSet);
        this.f1398 = webView;
        webView.setBackgroundColor(0);
        webView.getSettings().setAllowContentAccess(false);
        addView(canvasSubtitleOutput);
        addView(webView);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (!z || this.f1400.isEmpty()) {
            return;
        }
        m2390();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String m2389(float f, int i2) {
        float m3630 = b23.m3630(i2, f, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        if (m3630 == -3.4028235E38f) {
            return "unset";
        }
        Object[] objArr = {Float.valueOf(m3630 / getContext().getResources().getDisplayMetrics().density)};
        int i3 = q23.f11970;
        return String.format(Locale.US, "%.2fpx", objArr);
    }

    @Override // i.ak2
    /* renamed from: ۦۖ۫ */
    public final void mo2349(List list, wn wnVar, float f, float f2) {
        this.f1399 = wnVar;
        this.f1395 = f;
        this.f1396 = f2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            ry ryVar = (ry) list.get(i2);
            if (ryVar.f13149 != null) {
                arrayList.add(ryVar);
            } else {
                arrayList2.add(ryVar);
            }
        }
        if (!this.f1400.isEmpty() || !arrayList2.isEmpty()) {
            this.f1400 = arrayList2;
            m2390();
        }
        this.f1397.mo2349(arrayList, wnVar, f, f2);
        invalidate();
    }

    /* JADX WARN: Code restructure failed: missing block: B:180:0x01c4, code lost:
    
        if (r9 != 0) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x01cb, code lost:
    
        r26 = r4;
        r24 = "top";
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x01c9, code lost:
    
        r4 = "right";
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x01c7, code lost:
    
        if (r9 == 0) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x03ad, code lost:
    
        if (((android.text.style.TypefaceSpan) r10).getFamily() != null) goto L167;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0414 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01fd  */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2390() {
        String format;
        float f;
        int i2;
        Locale locale;
        String format2;
        String str;
        int i3;
        Locale locale2;
        Layout.Alignment alignment;
        String str2;
        String str3;
        Object obj;
        String str4;
        CharSequence charSequence;
        int i4;
        String str5;
        String str6;
        ne0 ne0Var;
        String str7;
        Object[] objArr;
        String str8;
        String str9;
        String family;
        String str10;
        String str11;
        String format3;
        String m10006;
        String str12;
        StringBuilder sb = new StringBuilder();
        String m100062 = y21.m10006(this.f1399.f15843);
        int i5 = 0;
        String m2389 = m2389(this.f1395, 0);
        float f2 = 1.2f;
        Float valueOf = Float.valueOf(1.2f);
        wn wnVar = this.f1399;
        int i6 = wnVar.f15841;
        int i7 = wnVar.f15839;
        int i8 = 2;
        int i9 = 1;
        if (i6 != 1) {
            if (i6 == 2) {
                m10006 = y21.m10006(i7);
                int i10 = q23.f11970;
                Locale locale3 = Locale.US;
                str12 = "0.1em 0.12em 0.15em ";
            } else if (i6 == 3) {
                m10006 = y21.m10006(i7);
                int i11 = q23.f11970;
                Locale locale4 = Locale.US;
                str12 = "0.06em 0.08em 0.15em ";
            } else if (i6 != 4) {
                format = "unset";
            } else {
                m10006 = y21.m10006(i7);
                int i12 = q23.f11970;
                Locale locale5 = Locale.US;
                str12 = "-0.05em -0.05em 0.15em ";
            }
            format = str12.concat(m10006);
        } else {
            Object[] objArr2 = {y21.m10006(i7)};
            int i13 = q23.f11970;
            format = String.format(Locale.US, "1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", objArr2);
        }
        Object[] objArr3 = {m100062, m2389, valueOf, format};
        int i14 = q23.f11970;
        sb.append(String.format(Locale.US, "<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;'>", objArr3));
        HashMap hashMap = new HashMap();
        String m100063 = y21.m10006(this.f1399.f15842);
        String str13 = "background-color:";
        StringBuilder sb2 = new StringBuilder("background-color:");
        sb2.append(m100063);
        String str14 = ";";
        sb2.append(";");
        hashMap.put(".default_bg,.default_bg *", sb2.toString());
        int i15 = 0;
        while (i15 < this.f1400.size()) {
            ry ryVar = (ry) this.f1400.get(i15);
            float f3 = ryVar.f13145;
            int i16 = ryVar.f13137;
            float f4 = f3 != -3.4028235E38f ? f3 * 100.0f : 50.0f;
            int i17 = ryVar.f13146;
            int i18 = -100;
            if (i17 == i9) {
                f = f2;
                i2 = -50;
            } else if (i17 != i8) {
                i2 = i5;
                f = f2;
            } else {
                f = f2;
                i2 = -100;
            }
            float f5 = ryVar.f13142;
            if (f5 == -3.4028235E38f) {
                Object[] objArr4 = {Float.valueOf((1.0f - this.f1396) * 100.0f)};
                locale = Locale.US;
                format2 = String.format(locale, "%.2f%%", objArr4);
            } else if (ryVar.f13140 != i9) {
                Object[] objArr5 = {Float.valueOf(f5 * 100.0f)};
                locale = Locale.US;
                format2 = String.format(locale, "%.2f%%", objArr5);
                int i19 = ryVar.f13141;
                i18 = i16 == i9 ? -(i19 != i9 ? i19 != i8 ? 0 : -100 : -50) : i19 != i9 ? i19 != i8 ? 0 : -100 : -50;
            } else {
                if (f5 >= 0.0f) {
                    Object[] objArr6 = {Float.valueOf(f5 * f)};
                    locale2 = Locale.US;
                    format3 = String.format(locale2, "%.2fem", objArr6);
                    i3 = 0;
                } else {
                    Object[] objArr7 = {Float.valueOf(((-f5) - 1.0f) * f)};
                    locale2 = Locale.US;
                    format3 = String.format(locale2, "%.2fem", objArr7);
                    i3 = i9;
                }
                str = format3;
                i18 = 0;
                float f6 = ryVar.f13143;
                String format4 = f6 == -3.4028235E38f ? String.format(locale2, "%.2f%%", Float.valueOf(f6 * 100.0f)) : "fit-content";
                alignment = ryVar.f13147;
                if (alignment != null) {
                    int i20 = na3.f10165[alignment.ordinal()];
                    if (i20 == i9) {
                        str2 = "start";
                    } else if (i20 == i8) {
                        str2 = "end";
                    }
                    String str15 = str2;
                    String str16 = i16 != i9 ? i16 != i8 ? "horizontal-tb" : "vertical-lr" : "vertical-rl";
                    String m23892 = m2389(ryVar.f13136, ryVar.f13139);
                    String m100064 = y21.m10006(this.f1399.f15844);
                    String str17 = "left";
                    if (i16 != i9) {
                        if (i16 != i8) {
                            obj = "left";
                            str3 = i3 != 0 ? "bottom" : "top";
                        }
                    }
                    if (i16 != i8 || i16 == i9) {
                        str4 = "height";
                        int i21 = i18;
                        i18 = i2;
                        i2 = i21;
                    } else {
                        str4 = "width";
                    }
                    String str18 = str4;
                    charSequence = ryVar.f13148;
                    float f7 = getContext().getResources().getDisplayMetrics().density;
                    Pattern pattern = lg2.f8976;
                    if (charSequence == null) {
                        ne0Var = new ne0("", 5);
                    } else if (charSequence instanceof Spanned) {
                        Spanned spanned = (Spanned) charSequence;
                        HashSet hashSet = new HashSet();
                        BackgroundColorSpan[] backgroundColorSpanArr = (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class);
                        int length = backgroundColorSpanArr.length;
                        int i22 = 0;
                        while (i22 < length) {
                            hashSet.add(Integer.valueOf(backgroundColorSpanArr[i22].getBackgroundColor()));
                            i22++;
                            f7 = f7;
                        }
                        float f8 = f7;
                        HashMap hashMap2 = new HashMap();
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            String m5276 = f30.m5276(intValue, "bg_");
                            int i23 = i15;
                            Iterator it2 = it;
                            String m9730 = vs1.m9730(".", m5276, ",.", m5276, " *");
                            String m100065 = y21.m10006(intValue);
                            int i24 = q23.f11970;
                            Locale locale6 = Locale.US;
                            hashMap2.put(m9730, str13 + m100065 + str14);
                            it = it2;
                            i15 = i23;
                        }
                        i4 = i15;
                        SparseArray sparseArray = new SparseArray();
                        Object[] spans = spanned.getSpans(0, spanned.length(), Object.class);
                        int length2 = spans.length;
                        int i25 = 0;
                        while (i25 < length2) {
                            Object obj2 = spans[i25];
                            boolean z = obj2 instanceof StrikethroughSpan;
                            String str19 = null;
                            if (z) {
                                str7 = str14;
                                str8 = str13;
                                str9 = "<span style='text-decoration:line-through;'>";
                                objArr = spans;
                            } else {
                                str7 = str14;
                                if (obj2 instanceof ForegroundColorSpan) {
                                    family = y21.m10006(((ForegroundColorSpan) obj2).getForegroundColor());
                                    int i26 = q23.f11970;
                                    Locale locale7 = Locale.US;
                                    str11 = ";'>";
                                    objArr = spans;
                                    str10 = "<span style='color:";
                                    str8 = str13;
                                } else if (obj2 instanceof BackgroundColorSpan) {
                                    int backgroundColor = ((BackgroundColorSpan) obj2).getBackgroundColor();
                                    int i27 = q23.f11970;
                                    Locale locale8 = Locale.US;
                                    objArr = spans;
                                    str8 = str13;
                                    str9 = f30.m5269(backgroundColor, "<span class='bg_", "'>");
                                } else {
                                    objArr = spans;
                                    str8 = str13;
                                    if (obj2 instanceof AbsoluteSizeSpan) {
                                        AbsoluteSizeSpan absoluteSizeSpan = (AbsoluteSizeSpan) obj2;
                                        boolean dip = absoluteSizeSpan.getDip();
                                        float size = absoluteSizeSpan.getSize();
                                        if (!dip) {
                                            size /= f8;
                                        }
                                        Object[] objArr8 = {Float.valueOf(size)};
                                        int i28 = q23.f11970;
                                        str9 = String.format(Locale.US, "<span style='font-size:%.2fpx;'>", objArr8);
                                    } else if (obj2 instanceof RelativeSizeSpan) {
                                        Object[] objArr9 = {Float.valueOf(((RelativeSizeSpan) obj2).getSizeChange() * 100.0f)};
                                        int i29 = q23.f11970;
                                        str9 = String.format(Locale.US, "<span style='font-size:%.2f%%;'>", objArr9);
                                    } else {
                                        if (obj2 instanceof TypefaceSpan) {
                                            family = ((TypefaceSpan) obj2).getFamily();
                                            if (family != null) {
                                                int i30 = q23.f11970;
                                                Locale locale9 = Locale.US;
                                                str10 = "<span style='font-family:\"";
                                                str11 = "\";'>";
                                            }
                                        } else if (obj2 instanceof StyleSpan) {
                                            int style = ((StyleSpan) obj2).getStyle();
                                            if (style == 1) {
                                                str9 = "<b>";
                                            } else if (style == 2) {
                                                str9 = "<i>";
                                            } else if (style == 3) {
                                                str9 = "<b><i>";
                                            }
                                        } else if (obj2 instanceof UnderlineSpan) {
                                            str9 = "<u>";
                                        }
                                        str9 = null;
                                    }
                                }
                                str9 = f30.m5288(str10, family, str11);
                            }
                            if (!z && !(obj2 instanceof ForegroundColorSpan) && !(obj2 instanceof BackgroundColorSpan) && !(obj2 instanceof AbsoluteSizeSpan) && !(obj2 instanceof RelativeSizeSpan)) {
                                if (!(obj2 instanceof TypefaceSpan)) {
                                    if (obj2 instanceof StyleSpan) {
                                        int style2 = ((StyleSpan) obj2).getStyle();
                                        if (style2 == 1) {
                                            str19 = "</b>";
                                        } else if (style2 == 2) {
                                            str19 = "</i>";
                                        } else if (style2 == 3) {
                                            str19 = "</i></b>";
                                        }
                                    } else if (obj2 instanceof UnderlineSpan) {
                                        str19 = "</u>";
                                    }
                                }
                                String str20 = str19;
                                int spanStart = spanned.getSpanStart(obj2);
                                int spanEnd = spanned.getSpanEnd(obj2);
                                if (str9 == null) {
                                    str20.getClass();
                                    jg2 jg2Var = new jg2(spanStart, spanEnd, str9, str20);
                                    kg2 kg2Var = (kg2) sparseArray.get(spanStart);
                                    if (kg2Var == null) {
                                        kg2Var = new kg2();
                                        sparseArray.put(spanStart, kg2Var);
                                    }
                                    kg2Var.f8428.add(jg2Var);
                                    kg2 kg2Var2 = (kg2) sparseArray.get(spanEnd);
                                    if (kg2Var2 == null) {
                                        kg2Var2 = new kg2();
                                        sparseArray.put(spanEnd, kg2Var2);
                                    }
                                    kg2Var2.f8427.add(jg2Var);
                                }
                                i25++;
                                spans = objArr;
                                str14 = str7;
                                str13 = str8;
                            }
                            str19 = "</span>";
                            String str202 = str19;
                            int spanStart2 = spanned.getSpanStart(obj2);
                            int spanEnd2 = spanned.getSpanEnd(obj2);
                            if (str9 == null) {
                            }
                            i25++;
                            spans = objArr;
                            str14 = str7;
                            str13 = str8;
                        }
                        str5 = str14;
                        str6 = str13;
                        StringBuilder sb3 = new StringBuilder(spanned.length());
                        int i31 = 0;
                        int i32 = 0;
                        while (i32 < sparseArray.size()) {
                            int keyAt = sparseArray.keyAt(i32);
                            sb3.append(lg2.f8976.matcher(Html.escapeHtml(spanned.subSequence(i31, keyAt))).replaceAll("<br>"));
                            kg2 kg2Var3 = (kg2) sparseArray.get(keyAt);
                            ArrayList arrayList = kg2Var3.f8427;
                            ArrayList arrayList2 = kg2Var3.f8428;
                            Collections.sort(arrayList, jg2.f7804);
                            Iterator it3 = kg2Var3.f8427.iterator();
                            while (it3.hasNext()) {
                                sb3.append(((jg2) it3.next()).f7805);
                            }
                            Collections.sort(arrayList2, jg2.f7803);
                            Iterator it4 = arrayList2.iterator();
                            while (it4.hasNext()) {
                                sb3.append(((jg2) it4.next()).f7808);
                            }
                            i32++;
                            i31 = keyAt;
                        }
                        sb3.append(lg2.f8976.matcher(Html.escapeHtml(spanned.subSequence(i31, spanned.length()))).replaceAll("<br>"));
                        ne0Var = new ne0(sb3.toString(), 5);
                        String str21 = ne0Var.f10221;
                        for (String str22 : hashMap.keySet()) {
                            String str23 = (String) hashMap.put(str22, (String) hashMap.get(str22));
                            y21.m9970(str23 == null || str23.equals(hashMap.get(str22)));
                        }
                        sb.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", Integer.valueOf(i4), obj, Float.valueOf(f4), str3, str, str18, format4, str15, str16, m23892, m100064, Integer.valueOf(i2), Integer.valueOf(i18), ""));
                        sb.append("<span class='default_bg'>");
                        sb.append(str21);
                        sb.append("</span></div>");
                        i15 = i4 + 1;
                        f2 = f;
                        str14 = str5;
                        str13 = str6;
                        i5 = 0;
                        i8 = 2;
                        i9 = 1;
                    } else {
                        ne0Var = new ne0(lg2.f8976.matcher(Html.escapeHtml(charSequence)).replaceAll("<br>"), 5);
                    }
                    str5 = str14;
                    i4 = i15;
                    str6 = str13;
                    String str212 = ne0Var.f10221;
                    while (r4.hasNext()) {
                    }
                    sb.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", Integer.valueOf(i4), obj, Float.valueOf(f4), str3, str, str18, format4, str15, str16, m23892, m100064, Integer.valueOf(i2), Integer.valueOf(i18), ""));
                    sb.append("<span class='default_bg'>");
                    sb.append(str212);
                    sb.append("</span></div>");
                    i15 = i4 + 1;
                    f2 = f;
                    str14 = str5;
                    str13 = str6;
                    i5 = 0;
                    i8 = 2;
                    i9 = 1;
                }
                str2 = "center";
                String str152 = str2;
                String str162 = i16 != i9 ? i16 != i8 ? "horizontal-tb" : "vertical-lr" : "vertical-rl";
                String m238922 = m2389(ryVar.f13136, ryVar.f13139);
                String m1000642 = y21.m10006(this.f1399.f15844);
                String str172 = "left";
                if (i16 != i9) {
                }
                if (i16 != i8) {
                }
                str4 = "height";
                int i212 = i18;
                i18 = i2;
                i2 = i212;
                String str182 = str4;
                charSequence = ryVar.f13148;
                float f72 = getContext().getResources().getDisplayMetrics().density;
                Pattern pattern2 = lg2.f8976;
                if (charSequence == null) {
                }
                str5 = str14;
                i4 = i15;
                str6 = str13;
                String str2122 = ne0Var.f10221;
                while (r4.hasNext()) {
                }
                sb.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", Integer.valueOf(i4), obj, Float.valueOf(f4), str3, str, str182, format4, str152, str162, m238922, m1000642, Integer.valueOf(i2), Integer.valueOf(i18), ""));
                sb.append("<span class='default_bg'>");
                sb.append(str2122);
                sb.append("</span></div>");
                i15 = i4 + 1;
                f2 = f;
                str14 = str5;
                str13 = str6;
                i5 = 0;
                i8 = 2;
                i9 = 1;
            }
            str = format2;
            locale2 = locale;
            i3 = 0;
            float f62 = ryVar.f13143;
            String format42 = f62 == -3.4028235E38f ? String.format(locale2, "%.2f%%", Float.valueOf(f62 * 100.0f)) : "fit-content";
            alignment = ryVar.f13147;
            if (alignment != null) {
            }
            str2 = "center";
            String str1522 = str2;
            String str1622 = i16 != i9 ? i16 != i8 ? "horizontal-tb" : "vertical-lr" : "vertical-rl";
            String m2389222 = m2389(ryVar.f13136, ryVar.f13139);
            String m10006422 = y21.m10006(this.f1399.f15844);
            String str1722 = "left";
            if (i16 != i9) {
            }
            if (i16 != i8) {
            }
            str4 = "height";
            int i2122 = i18;
            i18 = i2;
            i2 = i2122;
            String str1822 = str4;
            charSequence = ryVar.f13148;
            float f722 = getContext().getResources().getDisplayMetrics().density;
            Pattern pattern22 = lg2.f8976;
            if (charSequence == null) {
            }
            str5 = str14;
            i4 = i15;
            str6 = str13;
            String str21222 = ne0Var.f10221;
            while (r4.hasNext()) {
            }
            sb.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", Integer.valueOf(i4), obj, Float.valueOf(f4), str3, str, str1822, format42, str1522, str1622, m2389222, m10006422, Integer.valueOf(i2), Integer.valueOf(i18), ""));
            sb.append("<span class='default_bg'>");
            sb.append(str21222);
            sb.append("</span></div>");
            i15 = i4 + 1;
            f2 = f;
            str14 = str5;
            str13 = str6;
            i5 = 0;
            i8 = 2;
            i9 = 1;
        }
        sb.append("</div></body></html>");
        StringBuilder sb4 = new StringBuilder();
        sb4.append("<html><head><style>");
        for (String str24 : hashMap.keySet()) {
            sb4.append(str24);
            sb4.append("{");
            sb4.append((String) hashMap.get(str24));
            sb4.append("}");
        }
        sb4.append("</style></head>");
        sb.insert(0, (CharSequence) sb4);
        this.f1398.loadData(Base64.encodeToString(sb.toString().getBytes(StandardCharsets.UTF_8), 1), "text/html", "base64");
    }
}
