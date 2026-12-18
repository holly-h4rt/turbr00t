package i;

import android.app.Activity;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import java.util.Arrays;
import java.util.HashSet;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class q2 extends ContextCompat {
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m8304(Activity activity, String[] strArr, int i2) {
        HashSet hashSet = new HashSet();
        int i3 = 0;
        while (true) {
            int length = strArr.length;
            if (i3 >= length) {
                int size = hashSet.size();
                String[] strArr2 = size > 0 ? new String[length - size] : strArr;
                if (size > 0) {
                    if (size == length) {
                        return;
                    }
                    int i4 = 0;
                    for (int i5 = 0; i5 < length; i5++) {
                        if (!hashSet.contains(Integer.valueOf(i5))) {
                            strArr2[i4] = strArr[i5];
                            i4++;
                        }
                    }
                }
                if (activity instanceof FragmentActivity) {
                    ((FragmentActivity) activity).validateRequestPermissionsRequestCode(i2);
                }
                activity.requestPermissions(strArr, i2);
                return;
            }
            if (TextUtils.isEmpty(strArr[i3])) {
                jk.m6316(vs1.m9757(new StringBuilder("Permission request for permissions "), Arrays.toString(strArr), " must not contain null or empty values"));
                return;
            }
            if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(strArr[i3], "android.permission.POST_NOTIFICATIONS")) {
                hashSet.add(Integer.valueOf(i3));
            }
            i3++;
        }
    }
}
