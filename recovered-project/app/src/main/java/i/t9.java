package i;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class t9 extends f0 {

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final Object[] f13875 = new Object[0];

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f13876;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Object[] f13877 = f13875;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f13878;

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        int i3;
        int i4 = this.f13878;
        if (i2 < 0 || i2 > i4) {
            l50.m6673(vs1.m9735(i2, i4, "index: ", ", size: "));
            return;
        }
        if (i2 == i4) {
            addLast(obj);
            return;
        }
        if (i2 == 0) {
            addFirst(obj);
            return;
        }
        m9285();
        m9284(this.f13878 + 1);
        int m9287 = m9287(this.f13876 + i2);
        int i5 = this.f13878;
        if (i2 < ((i5 + 1) >> 1)) {
            if (m9287 == 0) {
                Object[] objArr = this.f13877;
                objArr.getClass();
                i3 = objArr.length - 1;
            } else {
                i3 = m9287 - 1;
            }
            int i6 = this.f13876;
            if (i6 == 0) {
                Object[] objArr2 = this.f13877;
                objArr2.getClass();
                i6 = objArr2.length;
            }
            int i7 = i6 - 1;
            int i8 = this.f13876;
            Object[] objArr3 = this.f13877;
            if (i3 >= i8) {
                objArr3[i7] = objArr3[i8];
                ja.m6208(objArr3, objArr3, i8, i8 + 1, i3 + 1);
            } else {
                ja.m6208(objArr3, objArr3, i8 - 1, i8, objArr3.length);
                Object[] objArr4 = this.f13877;
                objArr4[objArr4.length - 1] = objArr4[0];
                ja.m6208(objArr4, objArr4, 0, 1, i3 + 1);
            }
            this.f13877[i3] = obj;
            this.f13876 = i7;
        } else {
            int m92872 = m9287(i5 + this.f13876);
            Object[] objArr5 = this.f13877;
            if (m9287 < m92872) {
                ja.m6208(objArr5, objArr5, m9287 + 1, m9287, m92872);
            } else {
                ja.m6208(objArr5, objArr5, 1, 0, m92872);
                Object[] objArr6 = this.f13877;
                int length = objArr6.length - 1;
                objArr6[0] = objArr6[length];
                ja.m6208(objArr6, objArr6, m9287 + 1, m9287, length);
            }
            this.f13877[m9287] = obj;
        }
        this.f13878++;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        int length;
        int length2;
        collection.getClass();
        int i3 = this.f13878;
        if (i2 < 0 || i2 > i3) {
            l50.m6673(vs1.m9735(i2, i3, "index: ", ", size: "));
            return false;
        }
        if (collection.isEmpty()) {
            return false;
        }
        if (i2 == this.f13878) {
            return addAll(collection);
        }
        m9285();
        m9284(collection.size() + this.f13878);
        int m9287 = m9287(this.f13878 + this.f13876);
        int m92872 = m9287(this.f13876 + i2);
        int size = collection.size();
        if (i2 < ((this.f13878 + 1) >> 1)) {
            int i4 = this.f13876;
            int i5 = i4 - size;
            Object[] objArr = this.f13877;
            if (m92872 < i4) {
                ja.m6208(objArr, objArr, i5, i4, objArr.length);
                Object[] objArr2 = this.f13877;
                int length3 = objArr2.length - size;
                if (size >= m92872) {
                    ja.m6208(objArr2, objArr2, length3, 0, m92872);
                } else {
                    ja.m6208(objArr2, objArr2, length3, 0, size);
                    Object[] objArr3 = this.f13877;
                    ja.m6208(objArr3, objArr3, 0, size, m92872);
                }
            } else if (i5 >= 0 || (length2 = length - (i5 = i5 + (length = objArr.length))) >= m92872 - i4) {
                ja.m6208(objArr, objArr, i5, i4, m92872);
            } else {
                ja.m6208(objArr, objArr, i5, i4, i4 + length2);
                Object[] objArr4 = this.f13877;
                ja.m6208(objArr4, objArr4, 0, this.f13876 + length2, m92872);
            }
            this.f13876 = i5;
            m9288(m9283(m92872 - size), collection);
        } else {
            int i6 = m92872 + size;
            Object[] objArr5 = this.f13877;
            if (m92872 < m9287) {
                int i7 = size + m9287;
                int length4 = objArr5.length;
                if (i7 > length4) {
                    if (i6 >= length4) {
                        i6 -= length4;
                    } else {
                        int i8 = m9287 - (i7 - length4);
                        ja.m6208(objArr5, objArr5, 0, i8, m9287);
                        Object[] objArr6 = this.f13877;
                        ja.m6208(objArr6, objArr6, i6, m92872, i8);
                    }
                }
                ja.m6208(objArr5, objArr5, i6, m92872, m9287);
            } else {
                ja.m6208(objArr5, objArr5, size, 0, m9287);
                Object[] objArr7 = this.f13877;
                int length5 = objArr7.length;
                if (i6 >= length5) {
                    ja.m6208(objArr7, objArr7, i6 - length5, m92872, length5);
                } else {
                    ja.m6208(objArr7, objArr7, 0, length5 - size, length5);
                    Object[] objArr8 = this.f13877;
                    ja.m6208(objArr8, objArr8, i6, m92872, objArr8.length - size);
                }
            }
            m9288(m92872, collection);
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        m9285();
        m9284(collection.size() + mo3951());
        m9288(m9287(mo3951() + this.f13876), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        m9285();
        m9284(this.f13878 + 1);
        int i2 = this.f13876;
        if (i2 == 0) {
            Object[] objArr = this.f13877;
            objArr.getClass();
            i2 = objArr.length;
        }
        int i3 = i2 - 1;
        this.f13876 = i3;
        this.f13877[i3] = obj;
        this.f13878++;
    }

    public final void addLast(Object obj) {
        m9285();
        m9284(mo3951() + 1);
        this.f13877[m9287(mo3951() + this.f13876)] = obj;
        this.f13878 = mo3951() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            m9285();
            m9286(this.f13876, m9287(mo3951() + this.f13876));
        }
        this.f13876 = 0;
        this.f13878 = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        int mo3951 = mo3951();
        if (i2 >= 0 && i2 < mo3951) {
            return this.f13877[m9287(this.f13876 + i2)];
        }
        l50.m6673(vs1.m9735(i2, mo3951, "index: ", ", size: "));
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int m9287 = m9287(mo3951() + this.f13876);
        int i2 = this.f13876;
        if (i2 < m9287) {
            while (i2 < m9287) {
                if (y21.m9980(obj, this.f13877[i2])) {
                    return i2 - this.f13876;
                }
                i2++;
            }
            return -1;
        }
        if (!isEmpty() && (i2 = this.f13876) >= m9287) {
            int length = this.f13877.length;
            while (true) {
                if (i2 >= length) {
                    for (int i3 = 0; i3 < m9287; i3++) {
                        if (y21.m9980(obj, this.f13877[i3])) {
                            i2 = i3 + this.f13877.length;
                        }
                    }
                } else {
                    if (y21.m9980(obj, this.f13877[i2])) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return mo3951() == 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int m9287 = m9287(this.f13878 + this.f13876);
        int i2 = this.f13876;
        if (i2 < m9287) {
            length = m9287 - 1;
            if (i2 > length) {
                return -1;
            }
            while (!y21.m9980(obj, this.f13877[length])) {
                if (length == i2) {
                    return -1;
                }
                length--;
            }
        } else {
            if (isEmpty() || this.f13876 < m9287) {
                return -1;
            }
            int i3 = m9287 - 1;
            while (true) {
                Object[] objArr = this.f13877;
                if (-1 >= i3) {
                    objArr.getClass();
                    length = objArr.length - 1;
                    int i4 = this.f13876;
                    if (i4 > length) {
                        return -1;
                    }
                    while (!y21.m9980(obj, this.f13877[length])) {
                        if (length == i4) {
                            return -1;
                        }
                        length--;
                    }
                } else {
                    if (y21.m9980(obj, objArr[i3])) {
                        length = i3 + this.f13877.length;
                        break;
                    }
                    i3--;
                }
            }
        }
        return length - this.f13876;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        mo3950(indexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int m9287;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.f13877.length != 0) {
            int m92872 = m9287(mo3951() + this.f13876);
            int i2 = this.f13876;
            if (i2 < m92872) {
                m9287 = i2;
                while (true) {
                    objArr = this.f13877;
                    if (i2 >= m92872) {
                        break;
                    }
                    Object obj = objArr[i2];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.f13877[m9287] = obj;
                        m9287++;
                    }
                    i2++;
                }
                ja.m6210(objArr, null, m9287, m92872);
            } else {
                int length = this.f13877.length;
                boolean z2 = false;
                int i3 = i2;
                while (i2 < length) {
                    Object[] objArr2 = this.f13877;
                    Object obj2 = objArr2[i2];
                    objArr2[i2] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.f13877[i3] = obj2;
                        i3++;
                    }
                    i2++;
                }
                m9287 = m9287(i3);
                for (int i4 = 0; i4 < m92872; i4++) {
                    Object[] objArr3 = this.f13877;
                    Object obj3 = objArr3[i4];
                    objArr3[i4] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.f13877[m9287] = obj3;
                        m9287 = m9282(m9287);
                    }
                }
                z = z2;
            }
            if (z) {
                m9285();
                this.f13878 = m9283(m9287 - this.f13876);
            }
        }
        return z;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        m9285();
        Object[] objArr = this.f13877;
        int i2 = this.f13876;
        Object obj = objArr[i2];
        objArr[i2] = null;
        this.f13876 = m9282(i2);
        this.f13878 = mo3951() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        m9285();
        int m9287 = m9287((size() - 1) + this.f13876);
        Object[] objArr = this.f13877;
        Object obj = objArr[m9287];
        objArr[m9287] = null;
        this.f13878 = mo3951() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i2, int i3) {
        uv2.m9563(i2, i3, this.f13878);
        int i4 = i3 - i2;
        if (i4 != 0) {
            if (i4 == this.f13878) {
                clear();
                return;
            }
            if (i4 == 1) {
                mo3950(i2);
                return;
            }
            m9285();
            int i5 = this.f13878 - i3;
            int i6 = this.f13876;
            if (i2 < i5) {
                int m9287 = m9287((i2 - 1) + i6);
                int m92872 = m9287(this.f13876 + (i3 - 1));
                while (i2 > 0) {
                    int i7 = m9287 + 1;
                    int min = Math.min(i2, Math.min(i7, m92872 + 1));
                    Object[] objArr = this.f13877;
                    int i8 = m92872 - min;
                    int i9 = m9287 - min;
                    ja.m6208(objArr, objArr, i8 + 1, i9 + 1, i7);
                    m9287 = m9283(i9);
                    m92872 = m9283(i8);
                    i2 -= min;
                }
                int m92873 = m9287(this.f13876 + i4);
                m9286(this.f13876, m92873);
                this.f13876 = m92873;
            } else {
                int m92874 = m9287(i6 + i3);
                int m92875 = m9287(this.f13876 + i2);
                int i10 = this.f13878;
                while (true) {
                    i10 -= i3;
                    if (i10 <= 0) {
                        break;
                    }
                    int length = this.f13877.length;
                    i3 = Math.min(i10, Math.min(length - m92874, length - m92875));
                    Object[] objArr2 = this.f13877;
                    int i11 = m92874 + i3;
                    ja.m6208(objArr2, objArr2, m92875, m92874, i11);
                    m92874 = m9287(i11);
                    m92875 = m9287(m92875 + i3);
                }
                int m92876 = m9287(this.f13878 + this.f13876);
                m9286(m9283(m92876 - i4), m92876);
            }
            this.f13878 -= i4;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int m9287;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.f13877.length != 0) {
            int m92872 = m9287(mo3951() + this.f13876);
            int i2 = this.f13876;
            if (i2 < m92872) {
                m9287 = i2;
                while (true) {
                    objArr = this.f13877;
                    if (i2 >= m92872) {
                        break;
                    }
                    Object obj = objArr[i2];
                    if (collection.contains(obj)) {
                        this.f13877[m9287] = obj;
                        m9287++;
                    } else {
                        z = true;
                    }
                    i2++;
                }
                ja.m6210(objArr, null, m9287, m92872);
            } else {
                int length = this.f13877.length;
                boolean z2 = false;
                int i3 = i2;
                while (i2 < length) {
                    Object[] objArr2 = this.f13877;
                    Object obj2 = objArr2[i2];
                    objArr2[i2] = null;
                    if (collection.contains(obj2)) {
                        this.f13877[i3] = obj2;
                        i3++;
                    } else {
                        z2 = true;
                    }
                    i2++;
                }
                m9287 = m9287(i3);
                for (int i4 = 0; i4 < m92872; i4++) {
                    Object[] objArr3 = this.f13877;
                    Object obj3 = objArr3[i4];
                    objArr3[i4] = null;
                    if (collection.contains(obj3)) {
                        this.f13877[m9287] = obj3;
                        m9287 = m9282(m9287);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                m9285();
                this.f13878 = m9283(m9287 - this.f13876);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        int mo3951 = mo3951();
        if (i2 < 0 || i2 >= mo3951) {
            l50.m6673(vs1.m9735(i2, mo3951, "index: ", ", size: "));
            return null;
        }
        int m9287 = m9287(this.f13876 + i2);
        Object[] objArr = this.f13877;
        Object obj2 = objArr[m9287];
        objArr[m9287] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[mo3951()]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        int i2 = this.f13878;
        if (length < i2) {
            Object newInstance = Array.newInstance(objArr.getClass().getComponentType(), i2);
            newInstance.getClass();
            objArr = (Object[]) newInstance;
        }
        int m9287 = m9287(this.f13878 + this.f13876);
        int i3 = this.f13876;
        if (i3 < m9287) {
            ja.m6211(this.f13877, objArr, i3, m9287, 2);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f13877;
            ja.m6208(objArr2, objArr, 0, this.f13876, objArr2.length);
            Object[] objArr3 = this.f13877;
            ja.m6208(objArr3, objArr, objArr3.length - this.f13876, 0, m9287);
        }
        int i4 = this.f13878;
        if (i4 < objArr.length) {
            objArr[i4] = null;
        }
        return objArr;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final int m9282(int i2) {
        this.f13877.getClass();
        if (i2 == r0.length - 1) {
            return 0;
        }
        return i2 + 1;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final int m9283(int i2) {
        return i2 < 0 ? i2 + this.f13877.length : i2;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m9284(int i2) {
        if (i2 < 0) {
            jk.m6318("Deque is too big.");
            return;
        }
        Object[] objArr = this.f13877;
        int length = objArr.length;
        if (i2 > length) {
            if (objArr == f13875) {
                if (i2 < 10) {
                    i2 = 10;
                }
                this.f13877 = new Object[i2];
                return;
            }
            int i3 = (length >> 1) + length;
            if (i3 - i2 < 0) {
                i3 = i2;
            }
            if (i3 - 2147483639 > 0) {
                i3 = i2 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            Object[] objArr2 = new Object[i3];
            ja.m6208(objArr, objArr2, 0, this.f13876, length);
            Object[] objArr3 = this.f13877;
            int length2 = objArr3.length;
            int i4 = this.f13876;
            ja.m6208(objArr3, objArr2, length2 - i4, 0, i4);
            this.f13876 = 0;
            this.f13877 = objArr2;
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m9285() {
        ((AbstractList) this).modCount++;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m9286(int i2, int i3) {
        Object[] objArr = this.f13877;
        if (i2 < i3) {
            ja.m6210(objArr, null, i2, i3);
        } else {
            ja.m6210(objArr, null, i2, objArr.length);
            ja.m6210(this.f13877, null, 0, i3);
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final int m9287(int i2) {
        int length = this.f13877.length;
        return i2 >= length ? i2 - length : i2;
    }

    @Override // i.f0
    /* renamed from: ۦۖۨ */
    public final Object mo3950(int i2) {
        int i3 = this.f13878;
        if (i2 < 0 || i2 >= i3) {
            l50.m6673(vs1.m9735(i2, i3, "index: ", ", size: "));
            return null;
        }
        if (i2 == mo3951() - 1) {
            return removeLast();
        }
        if (i2 == 0) {
            return removeFirst();
        }
        m9285();
        int m9287 = m9287(this.f13876 + i2);
        Object[] objArr = this.f13877;
        Object obj = objArr[m9287];
        int i4 = this.f13878 >> 1;
        int i5 = this.f13876;
        if (i2 < i4) {
            if (m9287 >= i5) {
                ja.m6208(objArr, objArr, i5 + 1, i5, m9287);
            } else {
                ja.m6208(objArr, objArr, 1, 0, m9287);
                Object[] objArr2 = this.f13877;
                int length = objArr2.length - 1;
                objArr2[0] = objArr2[length];
                int i6 = this.f13876;
                ja.m6208(objArr2, objArr2, i6 + 1, i6, length);
            }
            Object[] objArr3 = this.f13877;
            int i7 = this.f13876;
            objArr3[i7] = null;
            this.f13876 = m9282(i7);
        } else {
            int m92872 = m9287((mo3951() - 1) + i5);
            Object[] objArr4 = this.f13877;
            int i8 = m9287 + 1;
            if (m9287 <= m92872) {
                ja.m6208(objArr4, objArr4, m9287, i8, m92872 + 1);
            } else {
                ja.m6208(objArr4, objArr4, m9287, i8, objArr4.length);
                Object[] objArr5 = this.f13877;
                objArr5[objArr5.length - 1] = objArr5[0];
                ja.m6208(objArr5, objArr5, 0, 1, m92872 + 1);
            }
            this.f13877[m92872] = null;
        }
        this.f13878--;
        return obj;
    }

    @Override // i.f0
    /* renamed from: ۦۖ۫ */
    public final int mo3951() {
        return this.f13878;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m9288(int i2, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f13877.length;
        while (i2 < length && it.hasNext()) {
            this.f13877[i2] = it.next();
            i2++;
        }
        int i3 = this.f13876;
        for (int i4 = 0; i4 < i3 && it.hasNext(); i4++) {
            this.f13877[i4] = it.next();
        }
        this.f13878 = collection.size() + this.f13878;
    }
}
