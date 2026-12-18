package i;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class mr extends qe3 {
    /* renamed from: ۦۙۖ, reason: contains not printable characters */
    public static ArrayList m7315(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new s9(objArr, true));
    }

    /* renamed from: ۦۙۙ, reason: contains not printable characters */
    public static final List m7316(List list) {
        int size = list.size();
        return size != 0 ? size == 1 ? qe3.m8502(list.get(0)) : list : xf0.f16260;
    }

    /* renamed from: ۦۙۚ, reason: contains not printable characters */
    public static void m7317() {
        throw new ArithmeticException("Index overflow has happened.");
    }

    /* renamed from: ۦۙ۟, reason: contains not printable characters */
    public static List m7318(Object... objArr) {
        objArr.getClass();
        if (objArr.length <= 0) {
            return xf0.f16260;
        }
        List asList = Arrays.asList(objArr);
        asList.getClass();
        return asList;
    }

    /* renamed from: ۦۙ۠, reason: contains not printable characters */
    public static List m7319(Object obj) {
        return obj != null ? qe3.m8502(obj) : xf0.f16260;
    }

    /* renamed from: ۦۙۢ, reason: contains not printable characters */
    public static int m7320(List list) {
        list.getClass();
        return list.size() - 1;
    }
}
