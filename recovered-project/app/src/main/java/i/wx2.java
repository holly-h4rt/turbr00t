package i;

import android.net.Uri;
import android.text.TextUtils;
import java.util.HashSet;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class wx2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public boolean f15933 = true;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final HashSet f15934 = new HashSet();

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public String f15935;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int f15936;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f15937;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String f15938;

    public wx2(int i2, int i3, String str, String str2) {
        this.f15937 = i2;
        this.f15936 = i3;
        this.f15938 = str;
        this.f15935 = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && wx2.class == obj.getClass()) {
            wx2 wx2Var = (wx2) obj;
            String str = this.f15938;
            if (str != null && str.equals(wx2Var.f15938)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f15938;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        String str = this.f15938;
        return str == null ? "" : str;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m9861(int i2, int i3, int i4, String str) {
        if (i4 <= 1) {
            Uri parse = Uri.parse(str);
            if (TextUtils.isEmpty(parse.getQuery()) && TextUtils.isEmpty(d43.m4251(parse.getPath(), "/")) && ok1.m7673(str) == null) {
                return;
            }
        }
        this.f15934.add(new wx2(i2, i3, str, null));
    }
}
