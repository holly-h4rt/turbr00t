package com.dropbox.core.util;

import i.f30;
import i.jk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class LangUtil {
    public static <T> T[] arrayConcat(T[] tArr, T[] tArr2) {
        String str;
        if (tArr == null) {
            str = "'a' can't be null";
        } else {
            if (tArr2 != null) {
                int length = tArr.length;
                int length2 = tArr2.length;
                T[] tArr3 = (T[]) Arrays.copyOf(tArr, length + length2);
                System.arraycopy(tArr2, 0, tArr3, length, length2);
                return tArr3;
            }
            str = "'b' can't be null";
        }
        jk.m6316(str);
        return null;
    }

    public static AssertionError badType(Object obj) {
        return new AssertionError(obj == null ? "bad type: null" : "bad type: ".concat(obj.getClass().getName()));
    }

    public static RuntimeException mkAssert(String str, Throwable th) {
        StringBuilder m5294 = f30.m5294(str, ": ");
        m5294.append(th.getMessage());
        RuntimeException runtimeException = new RuntimeException(m5294.toString());
        runtimeException.initCause(th);
        return runtimeException;
    }

    public static <T> boolean nullableEquals(T t, T t2) {
        if (t == null) {
            return t2 == null;
        }
        if (t2 != null) {
            return t.equals(t2);
        }
        return false;
    }

    public static int nullableHashCode(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode() + 1;
    }

    public static Date truncateMillis(Date date) {
        if (date == null) {
            return date;
        }
        long time = date.getTime();
        return new Date(time - (time % 1000));
    }

    public static List<Date> truncateMillis(List<Date> list) {
        if (list == null) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<Date> it = list.iterator();
        while (it.hasNext()) {
            long time = it.next().getTime();
            arrayList.add(new Date(time - (time % 1000)));
        }
        return arrayList;
    }
}
