package i;

import android.text.TextUtils;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public interface bk1 {
    static y01 parse(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return new y01(str);
    }
}
