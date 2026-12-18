package i;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class df2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int[] f4429;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Object[] f4430;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f4431;

    public df2(int i2) {
        this.f4429 = i2 == 0 ? qe3.f12286 : new int[i2];
        this.f4430 = i2 == 0 ? qe3.f12285 : new Object[i2 << 1];
    }

    public final void clear() {
        int i2 = this.f4431;
        if (i2 > 0) {
            this.f4429 = qe3.f12286;
            this.f4430 = qe3.f12285;
            i2 = 0;
            this.f4431 = 0;
        }
        if (i2 > 0) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [int, boolean] */
    public boolean containsKey(Object obj) {
        return (~m4824(obj)) >>> 31;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [int, boolean] */
    public boolean containsValue(Object obj) {
        return (~m4829(obj)) >>> 31;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof df2) {
                int i2 = this.f4431;
                if (i2 == ((df2) obj).f4431) {
                    df2 df2Var = (df2) obj;
                    for (int i3 = 0; i3 < i2; i3++) {
                        Object m4823 = m4823(i3);
                        Object m4825 = m4825(i3);
                        Object obj2 = df2Var.get(m4823);
                        if (m4825 == null) {
                            if (obj2 == null && df2Var.containsKey(m4823)) {
                            }
                        } else if (m4825.equals(obj2)) {
                        }
                    }
                    return true;
                }
            } else if ((obj instanceof Map) && this.f4431 == ((Map) obj).size()) {
                int i4 = this.f4431;
                for (int i5 = 0; i5 < i4; i5++) {
                    Object m48232 = m4823(i5);
                    Object m48252 = m4825(i5);
                    Object obj3 = ((Map) obj).get(m48232);
                    if (m48252 == null) {
                        if (obj3 == null && ((Map) obj).containsKey(m48232)) {
                        }
                    } else if (m48252.equals(obj3)) {
                    }
                }
                return true;
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public Object get(Object obj) {
        int m4824 = m4824(obj);
        if (m4824 >= 0) {
            return this.f4430[(m4824 << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int m4824 = m4824(obj);
        return m4824 >= 0 ? this.f4430[(m4824 << 1) + 1] : obj2;
    }

    public final int hashCode() {
        int[] iArr = this.f4429;
        Object[] objArr = this.f4430;
        int i2 = this.f4431;
        int i3 = 1;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i2) {
            Object obj = objArr[i3];
            i5 += (obj != null ? obj.hashCode() : 0) ^ iArr[i4];
            i4++;
            i3 += 2;
        }
        return i5;
    }

    public final boolean isEmpty() {
        return this.f4431 <= 0;
    }

    public final Object put(Object obj, Object obj2) {
        int m4822;
        int i2;
        int i3 = this.f4431;
        if (obj != null) {
            i2 = obj.hashCode();
            m4822 = m4830(i2, obj);
        } else {
            m4822 = m4822();
            i2 = 0;
        }
        if (m4822 >= 0) {
            int i4 = (m4822 << 1) + 1;
            Object[] objArr = this.f4430;
            Object obj3 = objArr[i4];
            objArr[i4] = obj2;
            return obj3;
        }
        int i5 = ~m4822;
        int[] iArr = this.f4429;
        if (i3 >= iArr.length) {
            int i6 = 8;
            if (i3 >= 8) {
                i6 = (i3 >> 1) + i3;
            } else if (i3 < 4) {
                i6 = 4;
            }
            this.f4429 = Arrays.copyOf(iArr, i6);
            this.f4430 = Arrays.copyOf(this.f4430, i6 << 1);
            if (i3 != this.f4431) {
                throw new ConcurrentModificationException();
            }
        }
        if (i5 < i3) {
            int[] iArr2 = this.f4429;
            int i7 = i5 + 1;
            ja.m6213(i7, i5, iArr2, iArr2, i3);
            Object[] objArr2 = this.f4430;
            ja.m6208(objArr2, objArr2, i7 << 1, i5 << 1, this.f4431 << 1);
        }
        int i8 = this.f4431;
        if (i3 == i8) {
            int[] iArr3 = this.f4429;
            if (i5 < iArr3.length) {
                iArr3[i5] = i2;
                Object[] objArr3 = this.f4430;
                int i9 = i5 << 1;
                objArr3[i9] = obj;
                objArr3[i9 + 1] = obj2;
                this.f4431 = i8 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object remove(Object obj) {
        int m4824 = m4824(obj);
        if (m4824 >= 0) {
            return m4826(m4824);
        }
        return null;
    }

    public final boolean remove(Object obj, Object obj2) {
        int m4824 = m4824(obj);
        if (m4824 < 0 || !y21.m9980(obj2, m4825(m4824))) {
            return false;
        }
        m4826(m4824);
        return true;
    }

    public final Object replace(Object obj, Object obj2) {
        int m4824 = m4824(obj);
        if (m4824 >= 0) {
            return m4827(m4824, obj2);
        }
        return null;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int m4824 = m4824(obj);
        if (m4824 < 0 || !y21.m9980(obj2, m4825(m4824))) {
            return false;
        }
        m4827(m4824, obj3);
        return true;
    }

    public final int size() {
        return this.f4431;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f4431 * 28);
        sb.append('{');
        int i2 = this.f4431;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object m4823 = m4823(i3);
            if (m4823 != sb) {
                sb.append(m4823);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object m4825 = m4825(i3);
            if (m4825 != sb) {
                sb.append(m4825);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final int m4822() {
        int i2 = this.f4431;
        if (i2 == 0) {
            return -1;
        }
        int m8492 = qe3.m8492(i2, 0, this.f4429);
        if (m8492 < 0 || this.f4430[m8492 << 1] == null) {
            return m8492;
        }
        int i3 = m8492 + 1;
        while (i3 < i2 && this.f4429[i3] == 0) {
            if (this.f4430[i3 << 1] == null) {
                return i3;
            }
            i3++;
        }
        for (int i4 = m8492 - 1; i4 >= 0 && this.f4429[i4] == 0; i4--) {
            if (this.f4430[i4 << 1] == null) {
                return i4;
            }
        }
        return ~i3;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final Object m4823(int i2) {
        if (i2 >= 0 && i2 < this.f4431) {
            return this.f4430[i2 << 1];
        }
        jk.m6316(f30.m5276(i2, "Expected index to be within 0..size()-1, but was "));
        return null;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int m4824(Object obj) {
        return obj == null ? m4822() : m4830(obj.hashCode(), obj);
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final Object m4825(int i2) {
        if (i2 >= 0 && i2 < this.f4431) {
            return this.f4430[(i2 << 1) + 1];
        }
        jk.m6316(f30.m5276(i2, "Expected index to be within 0..size()-1, but was "));
        return null;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final Object m4826(int i2) {
        int i3;
        if (i2 < 0 || i2 >= (i3 = this.f4431)) {
            jk.m6316(f30.m5276(i2, "Expected index to be within 0..size()-1, but was "));
            return null;
        }
        Object[] objArr = this.f4430;
        int i4 = i2 << 1;
        Object obj = objArr[i4 + 1];
        if (i3 <= 1) {
            clear();
        } else {
            int i5 = i3 - 1;
            int[] iArr = this.f4429;
            int length = iArr.length;
            if (length <= 8 || i3 >= length / 3) {
                if (i2 < i5) {
                    int i6 = i2 + 1;
                    ja.m6213(i2, i6, iArr, iArr, i3);
                    Object[] objArr2 = this.f4430;
                    ja.m6208(objArr2, objArr2, i4, i6 << 1, i3 << 1);
                }
                Object[] objArr3 = this.f4430;
                int i7 = i5 << 1;
                objArr3[i7] = null;
                objArr3[i7 + 1] = null;
            } else {
                int i8 = i3 > 8 ? i3 + (i3 >> 1) : 8;
                this.f4429 = Arrays.copyOf(iArr, i8);
                this.f4430 = Arrays.copyOf(this.f4430, i8 << 1);
                if (i3 != this.f4431) {
                    throw new ConcurrentModificationException();
                }
                if (i2 > 0) {
                    ja.m6213(0, 0, iArr, this.f4429, i2);
                    ja.m6208(objArr, this.f4430, 0, 0, i4);
                }
                if (i2 < i5) {
                    int i9 = i2 + 1;
                    ja.m6213(i2, i9, iArr, this.f4429, i3);
                    ja.m6208(objArr, this.f4430, i4, i9 << 1, i3 << 1);
                }
            }
            if (i3 != this.f4431) {
                throw new ConcurrentModificationException();
            }
            this.f4431 = i5;
        }
        return obj;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final Object m4827(int i2, Object obj) {
        if (i2 < 0 || i2 >= this.f4431) {
            jk.m6316(f30.m5276(i2, "Expected index to be within 0..size()-1, but was "));
            return null;
        }
        int i3 = (i2 << 1) + 1;
        Object[] objArr = this.f4430;
        Object obj2 = objArr[i3];
        objArr[i3] = obj;
        return obj2;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m4828(int i2) {
        int i3 = this.f4431;
        int[] iArr = this.f4429;
        if (iArr.length < i2) {
            this.f4429 = Arrays.copyOf(iArr, i2);
            this.f4430 = Arrays.copyOf(this.f4430, i2 << 1);
        }
        if (this.f4431 != i3) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int m4829(Object obj) {
        int i2 = this.f4431 << 1;
        Object[] objArr = this.f4430;
        if (obj == null) {
            for (int i3 = 1; i3 < i2; i3 += 2) {
                if (objArr[i3] == null) {
                    return i3 >> 1;
                }
            }
        } else {
            for (int i4 = 1; i4 < i2; i4 += 2) {
                if (obj.equals(objArr[i4])) {
                    return i4 >> 1;
                }
            }
        }
        return -1;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int m4830(int i2, Object obj) {
        int i3 = this.f4431;
        if (i3 == 0) {
            return -1;
        }
        int m8492 = qe3.m8492(i3, i2, this.f4429);
        if (m8492 < 0 || y21.m9980(obj, this.f4430[m8492 << 1])) {
            return m8492;
        }
        int i4 = m8492 + 1;
        while (i4 < i3 && this.f4429[i4] == i2) {
            if (y21.m9980(obj, this.f4430[i4 << 1])) {
                return i4;
            }
            i4++;
        }
        for (int i5 = m8492 - 1; i5 >= 0 && this.f4429[i5] == i2; i5--) {
            if (y21.m9980(obj, this.f4430[i5 << 1])) {
                return i5;
            }
        }
        return ~i4;
    }
}
