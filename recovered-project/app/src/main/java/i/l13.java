package i;

import android.text.TextUtils;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class l13 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final boolean f8767;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final boolean f8768;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final nx0[] f8769;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final nx0[] f8770;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final nx0[] f8771;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final nx0[] f8772;

    public l13(List list, List list2, List list3, List list4, String str) {
        int length;
        String m8045;
        this.f8771 = new nx0[list4.size()];
        boolean z = false;
        int i2 = 0;
        while (true) {
            nx0[] nx0VarArr = this.f8771;
            if (i2 >= nx0VarArr.length) {
                break;
            }
            nx0VarArr[i2] = b23.m3624((String) list4.get(i2));
            i2++;
        }
        this.f8770 = new nx0[list3.size()];
        int i3 = 0;
        while (true) {
            nx0[] nx0VarArr2 = this.f8770;
            if (i3 >= nx0VarArr2.length) {
                break;
            }
            nx0VarArr2[i3] = b23.m3623((String) list3.get(i3));
            i3++;
        }
        this.f8772 = new nx0[list.size()];
        for (int i4 = 0; i4 < this.f8772.length; i4++) {
            String str2 = (String) list.get(i4);
            nx0[] nx0VarArr3 = this.f8772;
            Pattern pattern = p13.f11462;
            nx0VarArr3[i4] = (TextUtils.isEmpty(str2) || !(str2.matches("^(\\*|https?|http\\*|file|ftp|<all_urls>)(://|$).*") || str2.equals("<all_urls>"))) ? b23.f2958 : b23.m3624(str2);
        }
        this.f8769 = new nx0[list2.size()];
        int i5 = 0;
        while (true) {
            nx0[] nx0VarArr4 = this.f8769;
            length = nx0VarArr4.length;
            if (i5 >= length) {
                break;
            }
            nx0VarArr4[i5] = b23.m3623((String) list2.get(i5));
            i5++;
        }
        this.f8767 = this.f8772.length == 0 && length == 0 && ((m8045 = p13.m8045(str)) == null || !p13.f11465.matcher(m8045).find());
        nx0[] nx0VarArr5 = this.f8770;
        int length2 = nx0VarArr5.length;
        int i6 = 0;
        while (true) {
            if (i6 >= length2) {
                for (nx0 nx0Var : this.f8769) {
                    if (!nx0Var.f10426) {
                    }
                }
            } else if (nx0VarArr5[i6].f10426) {
                break;
            } else {
                i6++;
            }
        }
        z = true;
        this.f8768 = z;
    }
}
