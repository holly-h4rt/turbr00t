package androidx.media3.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.text.BidiFormatter;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.View;
import i.ak2;
import i.b23;
import i.ct;
import i.dh;
import i.gi;
import i.ne0;
import i.qy;
import i.ry;
import i.wn;
import i.yj2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
final class CanvasSubtitleOutput extends View implements ak2 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public float f1228;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ArrayList f1229;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public List f1230;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public wn f1231;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public float f1232;

    public CanvasSubtitleOutput(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1229 = new ArrayList();
        this.f1230 = Collections.EMPTY_LIST;
        this.f1232 = 0.0533f;
        this.f1231 = wn.f15838;
        this.f1228 = 0.08f;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0588  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x05de  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z;
        float f2;
        int i8;
        float f3;
        int i9;
        TextPaint textPaint;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        Object[] objArr;
        Spanned spanned;
        int[] iArr;
        int[] iArr2;
        List m4065;
        int i16;
        BidiFormatter bidiFormatter;
        int i17;
        int i18;
        CanvasSubtitleOutput canvasSubtitleOutput = this;
        Canvas canvas2 = canvas;
        List list = canvasSubtitleOutput.f1230;
        if (list.isEmpty()) {
            return;
        }
        int height = canvasSubtitleOutput.getHeight();
        int paddingLeft = canvasSubtitleOutput.getPaddingLeft();
        int paddingTop = canvasSubtitleOutput.getPaddingTop();
        int width = canvasSubtitleOutput.getWidth() - canvasSubtitleOutput.getPaddingRight();
        int paddingBottom = height - canvasSubtitleOutput.getPaddingBottom();
        if (paddingBottom <= paddingTop || width <= paddingLeft) {
            return;
        }
        int i19 = paddingBottom - paddingTop;
        float m3630 = b23.m3630(0, canvasSubtitleOutput.f1232, height, i19);
        float f4 = 0.0f;
        if (m3630 > 0.0f) {
            int size = list.size();
            int i20 = 0;
            while (i20 < size) {
                ry ryVar = (ry) list.get(i20);
                float f5 = f4;
                if (ryVar.f13137 != Integer.MIN_VALUE) {
                    qy m8930 = ryVar.m8930();
                    m8930.f12589 = -3.4028235E38f;
                    m8930.f12590 = Integer.MIN_VALUE;
                    m8930.f12593 = null;
                    f = -3.4028235E38f;
                    int i21 = ryVar.f13140;
                    float f6 = ryVar.f13142;
                    if (i21 == 0) {
                        m8930.f12586 = 1.0f - f6;
                        i18 = 0;
                        m8930.f12584 = 0;
                    } else {
                        i18 = 0;
                        m8930.f12586 = (-f6) - 1.0f;
                        m8930.f12584 = 1;
                    }
                    int i22 = ryVar.f13141;
                    if (i22 == 0) {
                        m8930.f12585 = 2;
                    } else if (i22 == 2) {
                        m8930.f12585 = i18;
                    }
                    ryVar = m8930.m8742();
                } else {
                    f = -3.4028235E38f;
                }
                float m36302 = b23.m3630(ryVar.f13139, ryVar.f13136, height, i19);
                yj2 yj2Var = (yj2) canvasSubtitleOutput.f1229.get(i20);
                wn wnVar = canvasSubtitleOutput.f1231;
                List list2 = list;
                float f7 = canvasSubtitleOutput.f1228;
                TextPaint textPaint2 = yj2Var.f16790;
                int i23 = height;
                Bitmap bitmap = ryVar.f13149;
                int i24 = i19;
                float f8 = ryVar.f13144;
                int i25 = size;
                float f9 = ryVar.f13143;
                int i26 = i20;
                int i27 = ryVar.f13146;
                float f10 = ryVar.f13145;
                int i28 = ryVar.f13141;
                float f11 = m3630;
                int i29 = ryVar.f13140;
                float f12 = ryVar.f13142;
                Layout.Alignment alignment = ryVar.f13147;
                CharSequence charSequence = ryVar.f13148;
                boolean z2 = bitmap == null;
                if (z2) {
                    if (!TextUtils.isEmpty(charSequence)) {
                        i2 = i27;
                        i3 = wnVar.f15844;
                    }
                    i4 = paddingBottom;
                    i20 = i26 + 1;
                    canvasSubtitleOutput = this;
                    f4 = f5;
                    list = list2;
                    i19 = i24;
                    size = i25;
                    m3630 = f11;
                    paddingBottom = i4;
                    height = i23;
                } else {
                    i2 = i27;
                    i3 = -16777216;
                }
                CharSequence charSequence2 = yj2Var.f16792;
                if ((charSequence2 == charSequence || (charSequence2 != null && charSequence2.equals(charSequence))) && Objects.equals(yj2Var.f16793, alignment) && yj2Var.f16785 == bitmap && yj2Var.f16786 == f12 && yj2Var.f16783 == i29) {
                    i5 = i28;
                    if (Integer.valueOf(yj2Var.f16784).equals(Integer.valueOf(i5)) && yj2Var.f16788 == f10 && Integer.valueOf(yj2Var.f16787).equals(Integer.valueOf(i2)) && yj2Var.f16780 == f9 && yj2Var.f16781 == f8 && yj2Var.f16782 == wnVar.f15843 && yj2Var.f16813 == wnVar.f15842 && yj2Var.f16814 == i3 && yj2Var.f16806 == wnVar.f15841 && yj2Var.f16808 == wnVar.f15839 && Objects.equals(textPaint2.getTypeface(), wnVar.f15840) && yj2Var.f16807 == f11 && yj2Var.f16811 == m36302 && yj2Var.f16812 == f7 && yj2Var.f16809 == paddingLeft && yj2Var.O == paddingTop && yj2Var.f16810 == width && yj2Var.f16802 == paddingBottom) {
                        yj2Var.m10142(canvas2, z2);
                        i4 = paddingBottom;
                        i20 = i26 + 1;
                        canvasSubtitleOutput = this;
                        f4 = f5;
                        list = list2;
                        i19 = i24;
                        size = i25;
                        m3630 = f11;
                        paddingBottom = i4;
                        height = i23;
                    }
                } else {
                    i5 = i28;
                }
                ct ctVar = dh.f4451;
                if (charSequence != null) {
                    int length = charSequence.length();
                    int i30 = 0;
                    while (i30 < length) {
                        int codePointAt = Character.codePointAt(charSequence, i30);
                        int i31 = length;
                        byte directionality = Character.getDirectionality(codePointAt);
                        int i32 = i30;
                        if (directionality == 1 || directionality == 2 || directionality == 16 || directionality == 17) {
                            BidiFormatter bidiFormatter2 = BidiFormatter.getInstance();
                            if (charSequence instanceof Spanned) {
                                spanned = (Spanned) charSequence;
                                z = z2;
                                i7 = paddingBottom;
                                Object[] spans = spanned.getSpans(0, charSequence.length(), Object.class);
                                int length2 = spans.length;
                                iArr = new int[length2];
                                int[] iArr3 = new int[length2];
                                Arrays.fill(iArr, -1);
                                Arrays.fill(iArr3, -1);
                                objArr = spans;
                                iArr2 = iArr3;
                            } else {
                                i7 = paddingBottom;
                                z = z2;
                                objArr = null;
                                spanned = null;
                                iArr = null;
                                iArr2 = null;
                            }
                            int[] iArr4 = iArr;
                            if (charSequence.toString().contains("\r\n")) {
                                m4065 = dh.f4451.m4065(charSequence);
                                i16 = 2;
                            } else {
                                m4065 = dh.f4452.m4065(charSequence);
                                i16 = 1;
                            }
                            List<String> list3 = m4065;
                            ArrayList arrayList = new ArrayList(list3.size());
                            int i33 = 0;
                            int i34 = 0;
                            for (String str : list3) {
                                int i35 = i16;
                                int i36 = width;
                                String unicodeWrap = bidiFormatter2.unicodeWrap(str, TextDirectionHeuristics.LTR);
                                if (objArr != null) {
                                    spanned.getClass();
                                    iArr4.getClass();
                                    iArr2.getClass();
                                    int length3 = unicodeWrap.length() - str.length();
                                    if (length3 > 0) {
                                        i34++;
                                    }
                                    bidiFormatter = bidiFormatter2;
                                    for (int i37 = 0; i37 < objArr.length; i37 = i17 + 1) {
                                        if (iArr4[i37] >= 0 || spanned.getSpanStart(objArr[i37]) < i33) {
                                            i17 = i37;
                                        } else {
                                            i17 = i37;
                                            if (spanned.getSpanStart(objArr[i37]) < str.length() + i33) {
                                                iArr4[i17] = i34;
                                            }
                                        }
                                        if (iArr2[i17] < 0 && spanned.getSpanEnd(objArr[i17]) - 1 >= i33 && spanned.getSpanEnd(objArr[i17]) - 1 < str.length() + i33) {
                                            iArr2[i17] = i34;
                                        }
                                    }
                                    int length4 = str.length() + i35 + i33;
                                    if (length3 > 0) {
                                        i34++;
                                    }
                                    i33 = length4;
                                } else {
                                    bidiFormatter = bidiFormatter2;
                                }
                                arrayList.add(unicodeWrap);
                                width = i36;
                                i16 = i35;
                                bidiFormatter2 = bidiFormatter;
                            }
                            i6 = width;
                            ne0 ne0Var = dh.f4453;
                            ne0Var.getClass();
                            Iterator it = arrayList.iterator();
                            StringBuilder sb = new StringBuilder();
                            ne0Var.m7540(sb, it);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb.toString());
                            if (objArr != null) {
                                spanned.getClass();
                                iArr4.getClass();
                                iArr2.getClass();
                                int i38 = 0;
                                while (i38 < objArr.length) {
                                    int spanStart = spanned.getSpanStart(objArr[i38]) + iArr4[i38];
                                    int spanEnd = spanned.getSpanEnd(objArr[i38]) + iArr2[i38];
                                    int spanFlags = spanned.getSpanFlags(objArr[i38]);
                                    Object[] objArr2 = objArr;
                                    if (spanStart < 0 || spanStart >= spannableStringBuilder.length() || spanEnd < 0 || spanEnd > spannableStringBuilder.length()) {
                                        gi.m5628("BidiUtils", "Span out of bounds: start=" + spanStart + ",end=" + spanEnd + ",len=" + spannableStringBuilder.length());
                                    } else {
                                        spannableStringBuilder.setSpan(objArr2[i38], spanStart, spanEnd, spanFlags);
                                    }
                                    i38++;
                                    objArr = objArr2;
                                }
                            }
                            charSequence = spannableStringBuilder;
                            yj2Var.f16792 = charSequence;
                            yj2Var.f16793 = alignment;
                            yj2Var.f16785 = bitmap;
                            yj2Var.f16786 = f12;
                            yj2Var.f16783 = i29;
                            yj2Var.f16784 = i5;
                            yj2Var.f16788 = f10;
                            yj2Var.f16787 = i2;
                            yj2Var.f16780 = f9;
                            yj2Var.f16781 = f8;
                            yj2Var.f16782 = wnVar.f15843;
                            yj2Var.f16813 = wnVar.f15842;
                            yj2Var.f16814 = i3;
                            yj2Var.f16806 = wnVar.f15841;
                            yj2Var.f16808 = wnVar.f15839;
                            textPaint2.setTypeface(wnVar.f15840);
                            yj2Var.f16807 = f11;
                            yj2Var.f16811 = m36302;
                            yj2Var.f16812 = f7;
                            yj2Var.f16809 = paddingLeft;
                            yj2Var.O = paddingTop;
                            width = i6;
                            yj2Var.f16810 = width;
                            i4 = i7;
                            yj2Var.f16802 = i4;
                            if (z) {
                                f11 = f11;
                                yj2Var.f16785.getClass();
                                Bitmap bitmap2 = yj2Var.f16785;
                                int i39 = yj2Var.f16810;
                                int i40 = yj2Var.f16809;
                                int i41 = yj2Var.f16802;
                                int i42 = yj2Var.O;
                                float f13 = i39 - i40;
                                float f14 = (yj2Var.f16788 * f13) + i40;
                                float f15 = i41 - i42;
                                float f16 = (yj2Var.f16786 * f15) + i42;
                                int round = Math.round(f13 * yj2Var.f16780);
                                float f17 = yj2Var.f16781;
                                if (f17 == f) {
                                    f17 = round;
                                    f15 = bitmap2.getHeight() / bitmap2.getWidth();
                                }
                                int round2 = Math.round(f15 * f17);
                                int i43 = yj2Var.f16787;
                                if (i43 == 2) {
                                    f2 = round;
                                } else {
                                    if (i43 == 1) {
                                        f2 = round / 2;
                                    }
                                    int round3 = Math.round(f14);
                                    i8 = yj2Var.f16784;
                                    if (i8 != 2) {
                                        f3 = round2;
                                    } else {
                                        if (i8 == 1) {
                                            f3 = round2 / 2;
                                        }
                                        int round4 = Math.round(f16);
                                        yj2Var.f16799 = new Rect(round3, round4, round + round3, round2 + round4);
                                    }
                                    f16 -= f3;
                                    int round42 = Math.round(f16);
                                    yj2Var.f16799 = new Rect(round3, round42, round + round3, round2 + round42);
                                }
                                f14 -= f2;
                                int round32 = Math.round(f14);
                                i8 = yj2Var.f16784;
                                if (i8 != 2) {
                                }
                                f16 -= f3;
                                int round422 = Math.round(f16);
                                yj2Var.f16799 = new Rect(round32, round422, round + round32, round2 + round422);
                            } else {
                                yj2Var.f16792.getClass();
                                CharSequence charSequence3 = yj2Var.f16792;
                                SpannableStringBuilder spannableStringBuilder2 = charSequence3 instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence3 : new SpannableStringBuilder(yj2Var.f16792);
                                int i44 = yj2Var.f16810 - yj2Var.f16809;
                                int i45 = yj2Var.f16802 - yj2Var.O;
                                textPaint2.setTextSize(yj2Var.f16807);
                                int i46 = (int) ((yj2Var.f16807 * 0.125f) + 0.5f);
                                int i47 = i46 << 1;
                                int i48 = i44 - i47;
                                float f18 = yj2Var.f16780;
                                if (f18 != f) {
                                    i48 = (int) (i48 * f18);
                                }
                                int i49 = i48;
                                if (i49 <= 0) {
                                    gi.m5628("SubtitlePainter", "Skipped drawing subtitle cue (insufficient space)");
                                    f11 = f11;
                                } else {
                                    if (yj2Var.f16811 > f5) {
                                        f11 = f11;
                                        i9 = 0;
                                        spannableStringBuilder2.setSpan(new AbsoluteSizeSpan((int) yj2Var.f16811), 0, spannableStringBuilder2.length(), 16711680);
                                    } else {
                                        f11 = f11;
                                        i9 = 0;
                                    }
                                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannableStringBuilder2);
                                    if (yj2Var.f16806 == 1) {
                                        ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) spannableStringBuilder3.getSpans(i9, spannableStringBuilder3.length(), ForegroundColorSpan.class);
                                        int i50 = 0;
                                        for (int length5 = foregroundColorSpanArr.length; i50 < length5; length5 = length5) {
                                            spannableStringBuilder3.removeSpan(foregroundColorSpanArr[i50]);
                                            i50++;
                                        }
                                    }
                                    if (Color.alpha(yj2Var.f16813) > 0) {
                                        int i51 = yj2Var.f16806;
                                        if (i51 == 0 || i51 == 2) {
                                            textPaint = textPaint2;
                                            spannableStringBuilder2.setSpan(new BackgroundColorSpan(yj2Var.f16813), 0, spannableStringBuilder2.length(), 16711680);
                                        } else {
                                            textPaint = textPaint2;
                                            spannableStringBuilder3.setSpan(new BackgroundColorSpan(yj2Var.f16813), 0, spannableStringBuilder3.length(), 16711680);
                                        }
                                    } else {
                                        textPaint = textPaint2;
                                    }
                                    Layout.Alignment alignment2 = yj2Var.f16793;
                                    if (alignment2 == null) {
                                        alignment2 = Layout.Alignment.ALIGN_CENTER;
                                    }
                                    Layout.Alignment alignment3 = alignment2;
                                    SpannableStringBuilder spannableStringBuilder4 = spannableStringBuilder2;
                                    StaticLayout staticLayout = new StaticLayout(spannableStringBuilder4, textPaint, i49, alignment3, yj2Var.f16791, yj2Var.f16789, true);
                                    yj2Var.f16803 = staticLayout;
                                    int height2 = staticLayout.getHeight();
                                    int lineCount = yj2Var.f16803.getLineCount();
                                    int i52 = 0;
                                    int i53 = 0;
                                    while (true) {
                                        i10 = height2;
                                        if (i52 >= lineCount) {
                                            break;
                                        }
                                        i53 = Math.max((int) Math.ceil(yj2Var.f16803.getLineWidth(i52)), i53);
                                        i52++;
                                        height2 = i10;
                                        lineCount = lineCount;
                                    }
                                    int i54 = ((yj2Var.f16780 == f || i53 >= i49) ? i53 : i49) + i47;
                                    float f19 = yj2Var.f16788;
                                    int i55 = yj2Var.f16809;
                                    if (f19 != f) {
                                        int round5 = Math.round(i44 * f19) + i55;
                                        int i56 = yj2Var.f16787;
                                        if (i56 == 1) {
                                            round5 = ((round5 << 1) - i54) / 2;
                                        } else if (i56 == 2) {
                                            round5 -= i54;
                                        }
                                        i11 = Math.max(round5, i55);
                                        i12 = Math.min(i11 + i54, yj2Var.f16810);
                                    } else {
                                        i11 = ((i44 - i54) / 2) + i55;
                                        i12 = i11 + i54;
                                    }
                                    int i57 = i12 - i11;
                                    if (i57 <= 0) {
                                        gi.m5628("SubtitlePainter", "Skipped drawing subtitle cue (invalid horizontal positioning)");
                                    } else {
                                        float f20 = yj2Var.f16786;
                                        if (f20 == f) {
                                            i13 = (yj2Var.f16802 - i10) - ((int) (i45 * yj2Var.f16812));
                                        } else if (yj2Var.f16783 == 0) {
                                            i13 = Math.round(i45 * f20) + yj2Var.O;
                                            int i58 = yj2Var.f16784;
                                            if (i58 != 2) {
                                                if (i58 == 1) {
                                                    i13 = ((i13 << 1) - i10) / 2;
                                                }
                                                i14 = i13 + i10;
                                                i15 = yj2Var.f16802;
                                                if (i14 <= i15) {
                                                    i13 = i15 - i10;
                                                } else {
                                                    int i59 = yj2Var.O;
                                                    if (i13 < i59) {
                                                        i13 = i59;
                                                    }
                                                }
                                            }
                                            i13 -= i10;
                                            i14 = i13 + i10;
                                            i15 = yj2Var.f16802;
                                            if (i14 <= i15) {
                                            }
                                        } else {
                                            int lineBottom = yj2Var.f16803.getLineBottom(0) - yj2Var.f16803.getLineTop(0);
                                            float f21 = yj2Var.f16786;
                                            if (f21 >= f5) {
                                                i13 = Math.round(f21 * lineBottom) + yj2Var.O;
                                                i14 = i13 + i10;
                                                i15 = yj2Var.f16802;
                                                if (i14 <= i15) {
                                                }
                                            } else {
                                                i13 = Math.round((f21 + 1.0f) * lineBottom) + yj2Var.f16802;
                                                i13 -= i10;
                                                i14 = i13 + i10;
                                                i15 = yj2Var.f16802;
                                                if (i14 <= i15) {
                                                }
                                            }
                                        }
                                        yj2Var.f16803 = new StaticLayout(spannableStringBuilder4, textPaint, i57, alignment3, yj2Var.f16791, yj2Var.f16789, true);
                                        yj2Var.f16800 = new StaticLayout(spannableStringBuilder3, textPaint, i57, alignment3, yj2Var.f16791, yj2Var.f16789, true);
                                        yj2Var.f16801 = i11;
                                        yj2Var.f16804 = i13;
                                        yj2Var.f16805 = i46;
                                    }
                                }
                            }
                            canvas2 = canvas;
                            yj2Var.m10142(canvas2, z);
                            i20 = i26 + 1;
                            canvasSubtitleOutput = this;
                            f4 = f5;
                            list = list2;
                            i19 = i24;
                            size = i25;
                            m3630 = f11;
                            paddingBottom = i4;
                            height = i23;
                        } else {
                            i30 = Character.charCount(codePointAt) + i32;
                            length = i31;
                        }
                    }
                }
                i6 = width;
                i7 = paddingBottom;
                z = z2;
                yj2Var.f16792 = charSequence;
                yj2Var.f16793 = alignment;
                yj2Var.f16785 = bitmap;
                yj2Var.f16786 = f12;
                yj2Var.f16783 = i29;
                yj2Var.f16784 = i5;
                yj2Var.f16788 = f10;
                yj2Var.f16787 = i2;
                yj2Var.f16780 = f9;
                yj2Var.f16781 = f8;
                yj2Var.f16782 = wnVar.f15843;
                yj2Var.f16813 = wnVar.f15842;
                yj2Var.f16814 = i3;
                yj2Var.f16806 = wnVar.f15841;
                yj2Var.f16808 = wnVar.f15839;
                textPaint2.setTypeface(wnVar.f15840);
                yj2Var.f16807 = f11;
                yj2Var.f16811 = m36302;
                yj2Var.f16812 = f7;
                yj2Var.f16809 = paddingLeft;
                yj2Var.O = paddingTop;
                width = i6;
                yj2Var.f16810 = width;
                i4 = i7;
                yj2Var.f16802 = i4;
                if (z) {
                }
                canvas2 = canvas;
                yj2Var.m10142(canvas2, z);
                i20 = i26 + 1;
                canvasSubtitleOutput = this;
                f4 = f5;
                list = list2;
                i19 = i24;
                size = i25;
                m3630 = f11;
                paddingBottom = i4;
                height = i23;
            }
        }
    }

    @Override // i.ak2
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void mo2349(List list, wn wnVar, float f, float f2) {
        this.f1230 = list;
        this.f1231 = wnVar;
        this.f1232 = f;
        this.f1228 = f2;
        while (true) {
            ArrayList arrayList = this.f1229;
            if (arrayList.size() >= list.size()) {
                invalidate();
                return;
            }
            arrayList.add(new yj2(getContext()));
        }
    }
}
