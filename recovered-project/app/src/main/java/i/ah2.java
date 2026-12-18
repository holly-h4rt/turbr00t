package i;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class ah2 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final List f2725;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final zg2 f2726;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final boolean f2727;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final zg2 f2728;

    static {
        boolean z;
        List list;
        try {
            Class.forName("java.sql.Date");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        f2727 = z;
        if (z) {
            f2726 = new zg2(0, Date.class);
            f2728 = new zg2(1, Timestamp.class);
            list = Collections.unmodifiableList(Arrays.asList(wg2.f15752, vg2.f15252, yg2.f16752));
        } else {
            f2726 = null;
            f2728 = null;
            list = Collections.EMPTY_LIST;
        }
        f2725 = list;
    }
}
