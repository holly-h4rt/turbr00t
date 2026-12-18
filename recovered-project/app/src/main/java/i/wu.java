package i;

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class wu {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public boolean f15907;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public String[] f15908;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean f15909 = true;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public String[] f15910;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m9839(iq... iqVarArr) {
        String str;
        boolean z = this.f15909;
        if (z) {
            ArrayList arrayList = new ArrayList(iqVarArr.length);
            for (iq iqVar : iqVarArr) {
                arrayList.add(iqVar.f7398);
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
            if (z) {
                int length = strArr2.length;
                if (length != 0) {
                    this.f15908 = (String[]) Arrays.copyOf(strArr2, length);
                    return;
                } else {
                    str = "At least one cipher suite is required";
                    jk.m6316(str);
                }
            }
        }
        str = "no cipher suites for cleartext connections";
        jk.m6316(str);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final xu m9840() {
        return new xu(this.f15909, this.f15907, this.f15908, this.f15910);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m9841(hn2... hn2VarArr) {
        String str;
        boolean z = this.f15909;
        if (z) {
            ArrayList arrayList = new ArrayList(hn2VarArr.length);
            for (hn2 hn2Var : hn2VarArr) {
                arrayList.add(hn2Var.f6771);
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
            if (z) {
                int length = strArr2.length;
                if (length != 0) {
                    this.f15910 = (String[]) Arrays.copyOf(strArr2, length);
                    return;
                } else {
                    str = "At least one TLS version is required";
                    jk.m6316(str);
                }
            }
        }
        str = "no TLS versions for cleartext connections";
        jk.m6316(str);
    }
}
