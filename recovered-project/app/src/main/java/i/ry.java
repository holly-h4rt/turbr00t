package i;

import android.graphics.Bitmap;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ry {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final float f13136;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f13137;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final int f13138;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final int f13139;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final int f13140;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final int f13141;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final float f13142;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final float f13143;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final float f13144;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final float f13145;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final int f13146;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Layout.Alignment f13147;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final CharSequence f13148;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Bitmap f13149;

    static {
        new ry("", null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -16777216, Integer.MIN_VALUE);
        vs1.m9751(0, 17, 1, 2, 3);
        vs1.m9751(18, 4, 5, 6, 7);
        vs1.m9751(8, 9, 10, 11, 12);
        vs1.m9751(13, 14, 15, 16, 19);
    }

    public ry(CharSequence charSequence, Layout.Alignment alignment, Bitmap bitmap, float f, int i2, int i3, float f2, int i4, int i5, float f3, float f4, float f5, int i6, int i7) {
        if (charSequence == null) {
            bitmap.getClass();
        } else {
            y21.m9975(bitmap == null);
        }
        this.f13148 = charSequence instanceof Spanned ? SpannedString.valueOf(charSequence) : charSequence != null ? charSequence.toString() : null;
        this.f13147 = alignment;
        this.f13149 = bitmap;
        this.f13142 = f;
        this.f13140 = i2;
        this.f13141 = i3;
        this.f13145 = f2;
        this.f13146 = i4;
        this.f13143 = f4;
        this.f13144 = f5;
        this.f13138 = i6;
        this.f13139 = i5;
        this.f13136 = f3;
        this.f13137 = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ry.class == obj.getClass()) {
            ry ryVar = (ry) obj;
            if (TextUtils.equals(this.f13148, ryVar.f13148) && this.f13147 == ryVar.f13147) {
                Bitmap bitmap = ryVar.f13149;
                Bitmap bitmap2 = this.f13149;
                if (bitmap2 != null ? !(bitmap == null || !bitmap2.sameAs(bitmap)) : bitmap == null) {
                    if (this.f13142 == ryVar.f13142 && this.f13140 == ryVar.f13140 && this.f13141 == ryVar.f13141 && this.f13145 == ryVar.f13145 && this.f13146 == ryVar.f13146 && this.f13143 == ryVar.f13143 && this.f13144 == ryVar.f13144 && this.f13138 == ryVar.f13138 && this.f13139 == ryVar.f13139 && this.f13136 == ryVar.f13136 && this.f13137 == ryVar.f13137) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f13148, this.f13147, null, this.f13149, Float.valueOf(this.f13142), Integer.valueOf(this.f13140), Integer.valueOf(this.f13141), Float.valueOf(this.f13145), Integer.valueOf(this.f13146), Float.valueOf(this.f13143), Float.valueOf(this.f13144), Boolean.FALSE, Integer.valueOf(this.f13138), Integer.valueOf(this.f13139), Float.valueOf(this.f13136), Integer.valueOf(this.f13137), Float.valueOf(0.0f), 0);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, i.qy] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final qy m8930() {
        ?? obj = new Object();
        obj.f12592 = this.f13148;
        obj.f12591 = this.f13149;
        obj.f12593 = this.f13147;
        obj.f12586 = this.f13142;
        obj.f12584 = this.f13140;
        obj.f12585 = this.f13141;
        obj.f12589 = this.f13145;
        obj.f12590 = this.f13146;
        obj.f12587 = this.f13139;
        obj.f12588 = this.f13136;
        obj.f12582 = this.f13143;
        obj.f12583 = this.f13144;
        obj.f12580 = this.f13138;
        obj.f12581 = this.f13137;
        return obj;
    }
}
