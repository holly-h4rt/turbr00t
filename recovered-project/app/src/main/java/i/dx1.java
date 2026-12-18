package i;

import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class dx1 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int f4721;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final TextDirectionHeuristic f4722;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final TextPaint f4723;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int f4724;

    public dx1(PrecomputedText.Params params) {
        this.f4723 = params.getTextPaint();
        this.f4722 = params.getTextDirection();
        this.f4724 = params.getBreakStrategy();
        this.f4721 = params.getHyphenationFrequency();
    }

    public dx1(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i2, int i3) {
        new PrecomputedText.Params.Builder(textPaint).setBreakStrategy(i2).setHyphenationFrequency(i3).setTextDirection(textDirectionHeuristic).build();
        this.f4723 = textPaint;
        this.f4722 = textDirectionHeuristic;
        this.f4724 = i2;
        this.f4721 = i3;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof dx1) {
                dx1 dx1Var = (dx1) obj;
                int i2 = dx1Var.f4724;
                TextPaint textPaint = dx1Var.f4723;
                if (this.f4724 == i2 && this.f4721 == dx1Var.f4721) {
                    TextPaint textPaint2 = this.f4723;
                    if (textPaint2.getTextSize() != textPaint.getTextSize() || textPaint2.getTextScaleX() != textPaint.getTextScaleX() || textPaint2.getTextSkewX() != textPaint.getTextSkewX() || textPaint2.getLetterSpacing() != textPaint.getLetterSpacing() || !TextUtils.equals(textPaint2.getFontFeatureSettings(), textPaint.getFontFeatureSettings()) || textPaint2.getFlags() != textPaint.getFlags() || !textPaint2.getTextLocales().equals(textPaint.getTextLocales()) || (textPaint2.getTypeface() != null ? !textPaint2.getTypeface().equals(textPaint.getTypeface()) : textPaint.getTypeface() != null) || this.f4722 != dx1Var.f4722) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        TextPaint textPaint = this.f4723;
        return Objects.hash(Float.valueOf(textPaint.getTextSize()), Float.valueOf(textPaint.getTextScaleX()), Float.valueOf(textPaint.getTextSkewX()), Float.valueOf(textPaint.getLetterSpacing()), Integer.valueOf(textPaint.getFlags()), textPaint.getTextLocales(), textPaint.getTypeface(), Boolean.valueOf(textPaint.isElegantTextHeight()), this.f4722, Integer.valueOf(this.f4724), Integer.valueOf(this.f4721));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        StringBuilder sb2 = new StringBuilder("textSize=");
        TextPaint textPaint = this.f4723;
        sb2.append(textPaint.getTextSize());
        sb.append(sb2.toString());
        sb.append(", textScaleX=" + textPaint.getTextScaleX());
        sb.append(", textSkewX=" + textPaint.getTextSkewX());
        sb.append(", letterSpacing=" + textPaint.getLetterSpacing());
        sb.append(", elegantTextHeight=" + textPaint.isElegantTextHeight());
        sb.append(", textLocale=" + textPaint.getTextLocales());
        sb.append(", typeface=" + textPaint.getTypeface());
        sb.append(", variationSettings=" + textPaint.getFontVariationSettings());
        sb.append(", textDir=" + this.f4722);
        sb.append(", breakStrategy=" + this.f4724);
        sb.append(", hyphenationFrequency=" + this.f4721);
        sb.append("}");
        return sb.toString();
    }
}
