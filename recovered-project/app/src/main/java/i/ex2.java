package i;

import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ex2 implements Spannable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean f5260 = false;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Spannable f5261;

    public ex2(Spannable spannable) {
        this.f5261 = spannable;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i2) {
        return this.f5261.charAt(i2);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.f5261.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.f5261.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f5261.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f5261.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f5261.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i2, int i3, Class cls) {
        return this.f5261.getSpans(i2, i3, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f5261.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i2, int i3, Class cls) {
        return this.f5261.nextSpanTransition(i2, i3, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        m5223();
        this.f5261.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i2, int i3, int i4) {
        m5223();
        this.f5261.setSpan(obj, i2, i3, i4);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i2, int i3) {
        return this.f5261.subSequence(i2, i3);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f5261.toString();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m5223() {
        Spannable spannable = this.f5261;
        if (!this.f5260 && new fc2(11).mo4980(spannable)) {
            this.f5261 = new SpannableString(spannable);
        }
        this.f5260 = true;
    }
}
