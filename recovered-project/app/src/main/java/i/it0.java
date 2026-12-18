package i;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class it0 implements Iterable, t61 {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final it0 f7416 = new it0(new String[0]);

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final String[] f7417;

    public it0(String[] strArr) {
        strArr.getClass();
        this.f7417 = strArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof it0) {
            if (Arrays.equals(this.f7417, ((it0) obj).f7417)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f7417);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int size = size();
        ut1[] ut1VarArr = new ut1[size];
        for (int i2 = 0; i2 < size; i2++) {
            ut1VarArr[i2] = new ut1(m6155(i2), m6152(i2));
        }
        return new a0(ut1VarArr);
    }

    public final int size() {
        return this.f7417.length / 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            String m6155 = m6155(i2);
            String m6152 = m6152(i2);
            sb.append(m6155);
            sb.append(": ");
            if (te3.m9311(m6155)) {
                m6152 = "██";
            }
            sb.append(m6152);
            sb.append("\n");
        }
        return sb.toString();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final String m6152(int i2) {
        String str = (String) ja.m6230((i2 << 1) + 1, this.f7417);
        if (str != null) {
            return str;
        }
        throw new IndexOutOfBoundsException("value[" + i2 + ']');
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final List m6153(String str) {
        str.getClass();
        int size = size();
        List list = null;
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < size; i2++) {
            if (str.equalsIgnoreCase(m6155(i2))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(m6152(i2));
            }
        }
        if (arrayList != null) {
            list = Collections.unmodifiableList(arrayList);
            list.getClass();
        }
        return list == null ? xf0.f16260 : list;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final TreeMap m6154() {
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        comparator.getClass();
        TreeMap treeMap = new TreeMap(comparator);
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            String m6155 = m6155(i2);
            Locale locale = Locale.US;
            locale.getClass();
            String lowerCase = m6155.toLowerCase(locale);
            lowerCase.getClass();
            List list = (List) treeMap.get(lowerCase);
            if (list == null) {
                list = new ArrayList(2);
                treeMap.put(lowerCase, list);
            }
            list.add(m6152(i2));
        }
        return treeMap;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String m6155(int i2) {
        String str = (String) ja.m6230(i2 << 1, this.f7417);
        if (str != null) {
            return str;
        }
        throw new IndexOutOfBoundsException("name[" + i2 + ']');
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String m6156(String str) {
        String[] strArr = this.f7417;
        strArr.getClass();
        int length = strArr.length - 2;
        int m8507 = qe3.m8507(length, 0, -2);
        if (m8507 <= length) {
            while (!str.equalsIgnoreCase(strArr[length])) {
                if (length != m8507) {
                    length -= 2;
                }
            }
            return strArr[length + 1];
        }
        return null;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final em m6157() {
        em emVar = new em(1, (byte) 0);
        ArrayList arrayList = emVar.f5091;
        arrayList.getClass();
        String[] strArr = this.f7417;
        strArr.getClass();
        List asList = Arrays.asList(strArr);
        asList.getClass();
        arrayList.addAll(asList);
        return emVar;
    }
}
