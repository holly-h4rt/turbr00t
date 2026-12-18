package i;

import java.text.DateFormat;
import java.util.Date;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class dx {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final String f4707;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final boolean f4708;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final String f4709;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final boolean f4710;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final String f4711;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final boolean f4712;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final boolean f4713;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f4714;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f4715;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final long f4716;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static final Pattern f4705 = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static final Pattern f4706 = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final Pattern f4703 = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final Pattern f4704 = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    public dx(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4, String str5) {
        this.f4715 = str;
        this.f4714 = str2;
        this.f4716 = j;
        this.f4709 = str3;
        this.f4707 = str4;
        this.f4708 = z;
        this.f4712 = z2;
        this.f4713 = z3;
        this.f4710 = z4;
        this.f4711 = str5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dx) {
            dx dxVar = (dx) obj;
            if (dxVar.f4715.equals(this.f4715) && dxVar.f4714.equals(this.f4714) && dxVar.f4716 == this.f4716 && dxVar.f4709.equals(this.f4709) && dxVar.f4707.equals(this.f4707) && dxVar.f4708 == this.f4708 && dxVar.f4712 == this.f4712 && dxVar.f4713 == this.f4713 && dxVar.f4710 == this.f4710 && y21.m9980(dxVar.f4711, this.f4711)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (Boolean.hashCode(this.f4710) + ((Boolean.hashCode(this.f4713) + ((Boolean.hashCode(this.f4712) + ((Boolean.hashCode(this.f4708) + vs1.m9747(vs1.m9747((Long.hashCode(this.f4716) + vs1.m9747(vs1.m9747(527, 31, this.f4715), 31, this.f4714)) * 31, 31, this.f4709), 31, this.f4707)) * 31)) * 31)) * 31)) * 31;
        String str = this.f4711;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        String format;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f4715);
        sb.append('=');
        sb.append(this.f4714);
        if (this.f4713) {
            long j = this.f4716;
            if (j == Long.MIN_VALUE) {
                format = "; max-age=0";
            } else {
                sb.append("; expires=");
                format = ((DateFormat) y00.f16467.get()).format(new Date(j));
                format.getClass();
            }
            sb.append(format);
        }
        if (!this.f4710) {
            sb.append("; domain=");
            sb.append(this.f4709);
        }
        sb.append("; path=");
        sb.append(this.f4707);
        if (this.f4708) {
            sb.append("; secure");
        }
        if (this.f4712) {
            sb.append("; httponly");
        }
        String str = this.f4711;
        if (str != null) {
            sb.append("; samesite=");
            sb.append(str);
        }
        return sb.toString();
    }
}
