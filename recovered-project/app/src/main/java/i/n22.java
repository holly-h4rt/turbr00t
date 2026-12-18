package i;

import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class n22 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public String f9969;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public String f9970;

    public /* synthetic */ n22(String str, String str2) {
        this.f9970 = str;
        this.f9969 = str2;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static n22 m7457(String str) {
        if (str == null) {
            str = "";
        }
        int indexOf = str.indexOf(R.styleable.AppCompatTheme_windowNoTitle);
        return indexOf <= 0 ? new n22(null, str) : new n22(str.substring(0, indexOf), str.substring(indexOf + 1));
    }
}
