package i;

import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class lr extends pr {
    /* renamed from: ۦۚۖ */
    public static Object m6815(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    /* renamed from: ۦۚۗ */
    public static Object m6816(int i2, List list) {
        list.getClass();
        if (i2 < 0 || i2 >= list.size()) {
            return null;
        }
        return list.get(i2);
    }

    /* renamed from: ۦۚۘ */
    public static String m6817(Iterable iterable, String str, String str2, String str3, mq0 mq0Var, int i2) {
        if ((i2 & 1) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i2 & 2) != 0 ? "" : str2;
        String str6 = (i2 & 4) != 0 ? "" : str3;
        if ((i2 & 32) != 0) {
            mq0Var = null;
        }
        iterable.getClass();
        StringBuilder sb = new StringBuilder();
        m6819(iterable, sb, str4, str5, str6, "...", mq0Var);
        return sb.toString();
    }

    /* renamed from: ۦۚۙ */
    public static Object m6818(Iterable iterable) {
        Object next;
        iterable.getClass();
        if (iterable instanceof List) {
            return m6846((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    /* renamed from: ۦۚۚ */
    public static final void m6819(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, mq0 mq0Var) {
        iterable.getClass();
        appendable.getClass();
        charSequence.getClass();
        charSequence2.getClass();
        charSequence3.getClass();
        appendable.append(charSequence2);
        int i2 = 0;
        for (Object obj : iterable) {
            i2++;
            if (i2 > 1) {
                appendable.append(charSequence);
            }
            uv2.m9559(appendable, obj, mq0Var);
        }
        appendable.append(charSequence3);
    }

    /* renamed from: ۦۚۛ */
    public static /* synthetic */ void m6820(Collection collection, StringBuilder sb, String str, String str2, String str3, mq0 mq0Var, int i2) {
        if ((i2 & 2) != 0) {
            str = ", ";
        }
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        if ((i2 & 8) != 0) {
            str3 = "";
        }
        if ((i2 & 64) != 0) {
            mq0Var = null;
        }
        m6819(collection, sb, str, str2, str3, "...", mq0Var);
    }

    /* renamed from: ۦۚۜ */
    public static ArrayList m6821(Iterable iterable, mq0 mq0Var) {
        iterable.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (((Boolean) mq0Var.invoke(obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: ۦۚ۟ */
    public static List m6822(List list) {
        list.getClass();
        int size = list.size() - 1;
        if (size < 0) {
            size = 0;
        }
        return m6837(size, list);
    }

    /* renamed from: ۦۚ۠ */
    public static Object m6823(List list) {
        list.getClass();
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    /* renamed from: ۦۚۡ */
    public static Object m6824(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    /* renamed from: ۦۚۢ */
    public static Object m6825(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof List) {
            return m6823((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    /* renamed from: ۦۚۤ */
    public static void m6826(Iterable iterable, Collection collection) {
        collection.getClass();
        iterable.getClass();
        if (iterable instanceof Collection) {
            collection.addAll((Collection) iterable);
            return;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
    }

    /* renamed from: ۦۚۥ */
    public static ia m6827(Iterable iterable) {
        iterable.getClass();
        return new ia(iterable, 1);
    }

    /* renamed from: ۦۚۦ */
    public static final int m6828(o62 o62Var, int i2) {
        if (i2 >= 0 && i2 <= o62Var.size() - 1) {
            return (o62Var.size() - 1) - i2;
        }
        StringBuilder m10439 = zw1.m10439(i2, "Element index ", " must be in range [");
        m10439.append(new p21(0, o62Var.size() - 1, 1));
        m10439.append("].");
        throw new IndexOutOfBoundsException(m10439.toString());
    }

    /* renamed from: ۦۚۧ */
    public static final int m6829(o62 o62Var, int i2) {
        if (i2 >= 0 && i2 <= o62Var.size()) {
            return o62Var.size() - i2;
        }
        StringBuilder m10439 = zw1.m10439(i2, "Position index ", " must be in range [");
        m10439.append(new p21(0, o62Var.size(), 1));
        m10439.append("].");
        throw new IndexOutOfBoundsException(m10439.toString());
    }

    /* renamed from: ۦۚۨ */
    public static List m6830(int i2, List list) {
        list.getClass();
        if (i2 < 0) {
            jk.m6317(f30.m5269(i2, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i2 == 0) {
            return m6836(list);
        }
        int size = list.size() - i2;
        if (size <= 0) {
            return xf0.f16260;
        }
        if (size == 1) {
            return qe3.m8502(m6818(list));
        }
        ArrayList arrayList = new ArrayList(size);
        if (list instanceof RandomAccess) {
            int size2 = list.size();
            while (i2 < size2) {
                arrayList.add(list.get(i2));
                i2++;
            }
        } else {
            ListIterator listIterator = list.listIterator(i2);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    /* renamed from: ۦۚ۫ */
    public static boolean m6831(Iterable iterable, Object obj) {
        int i2;
        iterable.getClass();
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        if (!(iterable instanceof List)) {
            Iterator it = iterable.iterator();
            int i3 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                }
                Object next = it.next();
                if (i3 < 0) {
                    mr.m7317();
                    throw null;
                }
                if (y21.m9980(obj, next)) {
                    i2 = i3;
                    break;
                }
                i3++;
            }
        } else {
            i2 = ((List) iterable).indexOf(obj);
        }
        return i2 >= 0;
    }

    /* renamed from: ۦۛۖ */
    public static List m6832(Iterable iterable, Comparator comparator) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            List m6854 = m6854(iterable);
            pr.m8238(m6854, comparator);
            return m6854;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return m6836(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        array.getClass();
        if (array.length > 1) {
            Arrays.sort(array, comparator);
        }
        List asList = Arrays.asList(array);
        asList.getClass();
        return asList;
    }

    /* renamed from: ۦۛۗ */
    public static Object m6833(List list) {
        list.getClass();
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    /* renamed from: ۦۛۘ */
    public static List m6834(Iterable iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            List m6854 = m6854(iterable);
            pr.m8237(m6854);
            return m6854;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return m6836(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        Comparable[] comparableArr = (Comparable[]) array;
        comparableArr.getClass();
        if (comparableArr.length > 1) {
            Arrays.sort(comparableArr);
        }
        array.getClass();
        List asList = Arrays.asList(array);
        asList.getClass();
        return asList;
    }

    /* renamed from: ۦۛۙ */
    public static int[] m6835(ArrayList arrayList) {
        int[] iArr = new int[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            iArr[i2] = ((Number) it.next()).intValue();
            i2++;
        }
        return iArr;
    }

    /* renamed from: ۦۛۚ */
    public static List m6836(Iterable iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            return mr.m7316(m6854(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return xf0.f16260;
        }
        if (size != 1) {
            return new ArrayList(collection);
        }
        return qe3.m8502(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    /* renamed from: ۦۛۛ */
    public static List m6837(int i2, List list) {
        list.getClass();
        if (i2 < 0) {
            jk.m6317(f30.m5269(i2, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i2 == 0) {
            return xf0.f16260;
        }
        if (i2 >= list.size()) {
            return m6836(list);
        }
        if (i2 == 1) {
            return qe3.m8502(m6825(list));
        }
        ArrayList arrayList = new ArrayList(i2);
        Iterator it = list.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i3++;
            if (i3 == i2) {
                break;
            }
        }
        return mr.m7316(arrayList);
    }

    /* renamed from: ۦۛۜ */
    public static final void m6838(Iterable iterable, AbstractCollection abstractCollection) {
        iterable.getClass();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    /* renamed from: ۦۛ۟ */
    public static Object m6839(AbstractList abstractList) {
        abstractList.getClass();
        if (abstractList.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return abstractList.remove(abstractList.size() - 1);
    }

    /* renamed from: ۦۛ۠ */
    public static void m6840(ArrayList arrayList) {
        arrayList.getClass();
        if (arrayList.isEmpty()) {
            return;
        }
        arrayList.remove(arrayList.size() - 1);
    }

    /* renamed from: ۦۛۡ */
    public static Object m6841(List list) {
        list.getClass();
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        jk.m6316("List has more than one element.");
        return null;
    }

    /* renamed from: ۦۛۢ */
    public static Object m6842(Collection collection) {
        collection.getClass();
        if (collection instanceof List) {
            List list = (List) collection;
            if (list.size() == 1) {
                return list.get(0);
            }
        } else {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                if (!it.hasNext()) {
                    return next;
                }
            }
        }
        return null;
    }

    /* renamed from: ۦۛۤ */
    public static Object m6843(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof List) {
            return m6841((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        jk.m6316("Collection has more than one element.");
        return null;
    }

    /* renamed from: ۦۛۥ */
    public static ArrayList m6844(Iterable iterable, Iterable iterable2) {
        iterable.getClass();
        iterable2.getClass();
        if (iterable instanceof Collection) {
            return m6848(iterable2, (Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        m6826(iterable, arrayList);
        m6826(iterable2, arrayList);
        return arrayList;
    }

    /* renamed from: ۦۛۦ */
    public static ArrayList m6845(Iterable iterable, Object obj) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return m6849((Collection) iterable, obj);
        }
        ArrayList arrayList = new ArrayList();
        m6826(iterable, arrayList);
        arrayList.add(obj);
        return arrayList;
    }

    /* renamed from: ۦۛۧ */
    public static Object m6846(List list) {
        list.getClass();
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(list.size() - 1);
    }

    /* renamed from: ۦۛۨ */
    public static Object m6847(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    /* renamed from: ۦۛ۫ */
    public static ArrayList m6848(Iterable iterable, Collection collection) {
        collection.getClass();
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            m6826(iterable, arrayList);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection2.size() + collection.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    /* renamed from: ۦۛ۬ */
    public static ArrayList m6849(Collection collection, Object obj) {
        collection.getClass();
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    /* renamed from: ۦۜۦ */
    public static Set m6850(Iterable iterable) {
        Iterator it;
        Object next;
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            m6838(iterable, linkedHashSet);
            int size = linkedHashSet.size();
            if (size != 0) {
                if (size != 1) {
                    return linkedHashSet;
                }
                it = linkedHashSet.iterator();
                next = it.next();
            }
            return ag0.f2710;
        }
        Collection collection = (Collection) iterable;
        int size2 = collection.size();
        if (size2 != 0) {
            if (size2 != 1) {
                LinkedHashSet linkedHashSet2 = new LinkedHashSet(kh1.m6547(collection.size()));
                m6838(iterable, linkedHashSet2);
                return linkedHashSet2;
            }
            if (iterable instanceof List) {
                next = ((List) iterable).get(0);
            } else {
                it = collection.iterator();
                next = it.next();
            }
        }
        return ag0.f2710;
        return bd3.m3770(next);
    }

    /* renamed from: ۦۜۧ */
    public static ha m6851(List list) {
        list.getClass();
        return new ha(new ga(list, 1), 1);
    }

    /* renamed from: ۦۜۨ */
    public static Set m6852(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return new LinkedHashSet((Collection) iterable);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m6838(iterable, linkedHashSet);
        return linkedHashSet;
    }

    /* renamed from: ۦۜ۬ */
    public static ArrayList m6853(Iterable iterable, Collection collection) {
        iterable.getClass();
        collection.getClass();
        Iterator it = iterable.iterator();
        Iterator it2 = collection.iterator();
        ArrayList arrayList = new ArrayList(Math.min(nr.m7566(iterable, 10), nr.m7566(collection, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(new ut1(it.next(), it2.next()));
        }
        return arrayList;
    }

    /* renamed from: ۦۥۗۗ */
    public static final List m6854(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return new ArrayList((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        m6838(iterable, arrayList);
        return arrayList;
    }
}
