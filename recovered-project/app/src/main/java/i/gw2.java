package i;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ReplacementSpan;
import java.nio.ByteBuffer;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class gw2 extends ReplacementSpan {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public TextPaint f6367;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final fw2 f6369;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Paint.FontMetricsInt f6368 = new Paint.FontMetricsInt();

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public short f6371 = -1;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public float f6370 = 1.0f;

    public gw2(fw2 fw2Var) {
        lt2.m6865(fw2Var, "rasterizer cannot be null");
        this.f6369 = fw2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0033, code lost:
    
        if ((r12 instanceof android.text.TextPaint) != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x003e, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x003a, code lost:
    
        r0 = (android.text.TextPaint) r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0038, code lost:
    
        if ((r12 instanceof android.text.TextPaint) != false) goto L21;
     */
    @Override // android.text.style.ReplacementSpan
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void draw(Canvas canvas, CharSequence charSequence, int i2, int i3, float f, int i4, int i5, int i6, Paint paint) {
        TextPaint textPaint;
        float f2;
        Paint paint2;
        if (charSequence instanceof Spanned) {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i2, i3, CharacterStyle.class);
            int length = characterStyleArr.length;
            if (length != 0) {
                if (length != 1 || characterStyleArr[0] != this) {
                    textPaint = this.f6367;
                    if (textPaint == null) {
                        textPaint = new TextPaint();
                        this.f6367 = textPaint;
                    }
                    textPaint.set(paint);
                    for (CharacterStyle characterStyle : characterStyleArr) {
                        characterStyle.updateDrawState(textPaint);
                    }
                }
            }
        }
        if (textPaint == null || textPaint.bgColor == 0) {
            f2 = f;
            paint2 = textPaint;
        } else {
            float f3 = i4;
            float f4 = i6;
            int color = textPaint.getColor();
            Paint.Style style = textPaint.getStyle();
            textPaint.setColor(textPaint.bgColor);
            textPaint.setStyle(Paint.Style.FILL);
            f2 = f;
            paint2 = textPaint;
            canvas.drawRect(f2, f3, f + this.f6371, f4, paint2);
            paint2.setStyle(style);
            paint2.setColor(color);
        }
        af0.m3466().getClass();
        float f5 = i5;
        if (paint2 == null) {
            paint2 = paint;
        }
        fw2 fw2Var = this.f6369;
        p7 p7Var = fw2Var.f5790;
        Typeface typeface = (Typeface) p7Var.f11545;
        Typeface typeface2 = paint2.getTypeface();
        paint2.setTypeface(typeface);
        canvas.drawText((char[]) p7Var.f11549, fw2Var.f5791 << 1, 2, f2, f5, paint2);
        paint2.setTypeface(typeface2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i2, int i3, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.f6368;
        paint.getFontMetricsInt(fontMetricsInt2);
        float abs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        fw2 fw2Var = this.f6369;
        this.f6370 = abs / (fw2Var.m5452().m3971(14) != 0 ? ((ByteBuffer) r8.f3721).getShort(r1 + r8.f3719) : (short) 0);
        sl1 m5452 = fw2Var.m5452();
        int m3971 = m5452.m3971(14);
        if (m3971 != 0) {
            ((ByteBuffer) m5452.f3721).getShort(m3971 + m5452.f3719);
        }
        short s = (short) ((fw2Var.m5452().m3971(12) != 0 ? ((ByteBuffer) r5.f3721).getShort(r7 + r5.f3719) : (short) 0) * this.f6370);
        this.f6371 = s;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s;
    }
}
