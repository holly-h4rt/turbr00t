package i;

import android.os.Build;
import java.util.HashSet;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class m7 {

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final HashSet f9452 = new HashSet();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f9453;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f9454;

    public m7(String str, String str2) {
        this.f9454 = str;
        this.f9453 = str2;
        f9452.add(this);
    }

    /* renamed from: ۦۖۨ */
    public boolean mo5105() {
        HashSet hashSet = k7.f8228;
        String str = this.f9453;
        if (!hashSet.contains(str)) {
            String str2 = Build.TYPE;
            if ("eng".equals(str2) || "userdebug".equals(str2)) {
                if (!hashSet.contains(str + ":dev")) {
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: ۦۖ۫ */
    public abstract boolean mo5106();
}
