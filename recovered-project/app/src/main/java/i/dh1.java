package i;

import java.io.InvalidObjectException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class dh1 implements Map, Serializable, t61 {

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static final dh1 f4456;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f4457;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f4458;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public int f4459;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public Object[] f4460;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Object[] f4461;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int[] f4462;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int[] f4463;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public fh1 f4464;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public eh1 f4465;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public eh1 f4466;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public boolean f4467;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public int f4468;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public int f4469;

    static {
        dh1 dh1Var = new dh1(0);
        dh1Var.f4467 = true;
        f4456 = dh1Var;
    }

    public dh1() {
        this(8);
    }

    public dh1(int i2) {
        if (i2 < 0) {
            jk.m6316("capacity must be non-negative.");
            throw null;
        }
        Object[] objArr = new Object[i2];
        int[] iArr = new int[i2];
        int highestOneBit = Integer.highestOneBit((i2 < 1 ? 1 : i2) * 3);
        this.f4460 = objArr;
        this.f4461 = null;
        this.f4463 = iArr;
        this.f4462 = new int[highestOneBit];
        this.f4457 = 2;
        this.f4458 = 0;
        this.f4459 = Integer.numberOfLeadingZeros(highestOneBit) + 1;
    }

    private final void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, i.ld2] */
    private final Object writeReplace() {
        if (!this.f4467) {
            throw new NotSerializableException("The map cannot be serialized while it is being built.");
        }
        ?? obj = new Object();
        obj.f8952 = this;
        return obj;
    }

    @Override // java.util.Map
    public final void clear() {
        m4845();
        int i2 = this.f4458 - 1;
        if (i2 >= 0) {
            int i3 = 0;
            while (true) {
                int[] iArr = this.f4463;
                int i4 = iArr[i3];
                if (i4 >= 0) {
                    this.f4462[i4] = 0;
                    iArr[i3] = -1;
                }
                if (i3 == i2) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        qe3.m8527(0, this.f4458, this.f4460);
        Object[] objArr = this.f4461;
        if (objArr != null) {
            qe3.m8527(0, this.f4458, objArr);
        }
        this.f4469 = 0;
        this.f4458 = 0;
        this.f4468++;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [int, boolean] */
    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return (~m4841(obj)) >>> 31;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [int, boolean] */
    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return (~m4842(obj)) >>> 31;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        eh1 eh1Var = this.f4465;
        if (eh1Var != null) {
            return eh1Var;
        }
        eh1 eh1Var2 = new eh1(this, 0);
        this.f4465 = eh1Var2;
        return eh1Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map) {
                Map map = (Map) obj;
                if (this.f4469 != map.size() || !m4836(map.entrySet())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int m4841 = m4841(obj);
        if (m4841 < 0) {
            return null;
        }
        Object[] objArr = this.f4461;
        objArr.getClass();
        return objArr[m4841];
    }

    @Override // java.util.Map
    public final int hashCode() {
        ah1 ah1Var = new ah1(this, 0);
        int i2 = 0;
        while (ah1Var.hasNext()) {
            int i3 = ah1Var.f3719;
            dh1 dh1Var = (dh1) ah1Var.f3721;
            if (i3 >= dh1Var.f4458) {
                jw0.m6360();
                return 0;
            }
            ah1Var.f3719 = i3 + 1;
            ah1Var.f3720 = i3;
            Object obj = dh1Var.f4460[i3];
            int hashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = dh1Var.f4461;
            objArr.getClass();
            Object obj2 = objArr[ah1Var.f3720];
            int hashCode2 = obj2 != null ? obj2.hashCode() : 0;
            ah1Var.m3966();
            i2 += hashCode ^ hashCode2;
        }
        return i2;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f4469 == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        eh1 eh1Var = this.f4466;
        if (eh1Var != null) {
            return eh1Var;
        }
        eh1 eh1Var2 = new eh1(this, 1);
        this.f4466 = eh1Var2;
        return eh1Var2;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        m4845();
        int m4844 = m4844(obj);
        Object[] objArr = this.f4461;
        if (objArr == null) {
            int length = this.f4460.length;
            if (length < 0) {
                jk.m6316("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            this.f4461 = objArr;
        }
        if (m4844 >= 0) {
            objArr[m4844] = obj2;
            return null;
        }
        int i2 = (-m4844) - 1;
        Object obj3 = objArr[i2];
        objArr[i2] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        map.getClass();
        m4845();
        Set<Map.Entry> entrySet = map.entrySet();
        if (entrySet.isEmpty()) {
            return;
        }
        m4837(entrySet.size());
        for (Map.Entry entry : entrySet) {
            int m4844 = m4844(entry.getKey());
            Object[] objArr = this.f4461;
            if (objArr == null) {
                int length = this.f4460.length;
                if (length < 0) {
                    jk.m6316("capacity must be non-negative.");
                    return;
                } else {
                    objArr = new Object[length];
                    this.f4461 = objArr;
                }
            }
            if (m4844 >= 0) {
                objArr[m4844] = entry.getValue();
            } else {
                int i2 = (-m4844) - 1;
                if (!y21.m9980(entry.getValue(), objArr[i2])) {
                    objArr[i2] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        m4845();
        int m4841 = m4841(obj);
        if (m4841 < 0) {
            return null;
        }
        Object[] objArr = this.f4461;
        objArr.getClass();
        Object obj2 = objArr[m4841];
        m4835(m4841);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f4469;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.f4469 * 3) + 2);
        sb.append("{");
        int i2 = 0;
        ah1 ah1Var = new ah1(this, 0);
        while (ah1Var.hasNext()) {
            if (i2 > 0) {
                sb.append(", ");
            }
            int i3 = ah1Var.f3719;
            dh1 dh1Var = (dh1) ah1Var.f3721;
            if (i3 >= dh1Var.f4458) {
                jw0.m6360();
                return null;
            }
            ah1Var.f3719 = i3 + 1;
            ah1Var.f3720 = i3;
            Object obj = dh1Var.f4460[i3];
            if (obj == dh1Var) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = dh1Var.f4461;
            objArr.getClass();
            Object obj2 = objArr[ah1Var.f3720];
            if (obj2 == dh1Var) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            ah1Var.m3966();
            i2++;
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        fh1 fh1Var = this.f4464;
        if (fh1Var != null) {
            return fh1Var;
        }
        fh1 fh1Var2 = new fh1(this);
        this.f4464 = fh1Var2;
        return fh1Var2;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m4835(int i2) {
        int i3;
        int i4;
        int m4839;
        int[] iArr;
        Object[] objArr = this.f4460;
        objArr.getClass();
        objArr[i2] = null;
        Object[] objArr2 = this.f4461;
        if (objArr2 != null) {
            objArr2[i2] = null;
        }
        int i5 = this.f4463[i2];
        loop0: while (true) {
            int i6 = i5;
            int i7 = 0;
            do {
                i6 = i6 == 0 ? this.f4462.length - 1 : i6 - 1;
                int[] iArr2 = this.f4462;
                i3 = iArr2[i6];
                i7++;
                if (i7 > this.f4457) {
                    iArr2[i5] = 0;
                    break loop0;
                } else if (i3 == 0) {
                    iArr2[i5] = 0;
                    break loop0;
                } else {
                    i4 = i3 - 1;
                    m4839 = m4839(this.f4460[i4]) - i6;
                    iArr = this.f4462;
                }
            } while ((m4839 & (iArr.length - 1)) < i7);
            iArr[i5] = i3;
            this.f4463[i4] = i5;
            i5 = i6;
        }
        this.f4463[i2] = -1;
        this.f4469--;
        this.f4468++;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final boolean m4836(Collection collection) {
        boolean m9980;
        collection.getClass();
        for (Object obj : collection) {
            if (obj == null) {
                return false;
            }
            try {
                Map.Entry entry = (Map.Entry) obj;
                int m4841 = m4841(entry.getKey());
                if (m4841 < 0) {
                    m9980 = false;
                } else {
                    Object[] objArr = this.f4461;
                    objArr.getClass();
                    m9980 = y21.m9980(objArr[m4841], entry.getValue());
                }
                if (!m9980) {
                    return false;
                }
            } catch (ClassCastException unused) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m4837(int i2) {
        Object[] objArr = this.f4460;
        int length = objArr.length;
        int i3 = this.f4458;
        int i4 = length - i3;
        int i5 = i3 - this.f4469;
        if (i4 < i2 && i4 + i5 >= i2 && i5 >= length / 4) {
            m4838(true);
            return;
        }
        int i6 = i3 + i2;
        if (i6 < 0) {
            throw new OutOfMemoryError();
        }
        if (i6 > length) {
            int i7 = length + (length >> 1);
            if (i7 - i6 < 0) {
                i7 = i6;
            }
            if (i7 - 2147483639 > 0) {
                i7 = i6 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            this.f4460 = Arrays.copyOf(objArr, i7);
            Object[] objArr2 = this.f4461;
            this.f4461 = objArr2 != null ? Arrays.copyOf(objArr2, i7) : null;
            this.f4463 = Arrays.copyOf(this.f4463, i7);
            int highestOneBit = Integer.highestOneBit((i7 >= 1 ? i7 : 1) * 3);
            if (highestOneBit > this.f4462.length) {
                m4840(highestOneBit);
            }
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m4838(boolean z) {
        int i2;
        Object[] objArr = this.f4461;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i2 = this.f4458;
            if (i3 >= i2) {
                break;
            }
            int[] iArr = this.f4463;
            int i5 = iArr[i3];
            if (i5 >= 0) {
                Object[] objArr2 = this.f4460;
                objArr2[i4] = objArr2[i3];
                if (objArr != null) {
                    objArr[i4] = objArr[i3];
                }
                if (z) {
                    iArr[i4] = i5;
                    this.f4462[i5] = i4 + 1;
                }
                i4++;
            }
            i3++;
        }
        qe3.m8527(i4, i2, this.f4460);
        if (objArr != null) {
            qe3.m8527(i4, this.f4458, objArr);
        }
        this.f4458 = i4;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final int m4839(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.f4459;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0032, code lost:
    
        r3[r0] = r6;
        r5.f4463[r2] = r0;
        r2 = r6;
     */
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m4840(int i2) {
        this.f4468++;
        int i3 = 0;
        if (this.f4458 > this.f4469) {
            m4838(false);
        }
        this.f4462 = new int[i2];
        this.f4459 = Integer.numberOfLeadingZeros(i2) + 1;
        while (i3 < this.f4458) {
            int i4 = i3 + 1;
            int m4839 = m4839(this.f4460[i3]);
            int i5 = this.f4457;
            while (true) {
                int[] iArr = this.f4462;
                if (iArr[m4839] == 0) {
                    break;
                }
                i5--;
                if (i5 < 0) {
                    jk.m6318("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                    return;
                }
                m4839 = m4839 == 0 ? iArr.length - 1 : m4839 - 1;
            }
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final int m4841(Object obj) {
        int m4839 = m4839(obj);
        int i2 = this.f4457;
        while (true) {
            int i3 = this.f4462[m4839];
            if (i3 == 0) {
                return -1;
            }
            int i4 = i3 - 1;
            if (y21.m9980(this.f4460[i4], obj)) {
                return i4;
            }
            i2--;
            if (i2 < 0) {
                return -1;
            }
            m4839 = m4839 == 0 ? this.f4462.length - 1 : m4839 - 1;
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final int m4842(Object obj) {
        int i2 = this.f4458;
        while (true) {
            i2--;
            if (i2 < 0) {
                return -1;
            }
            if (this.f4463[i2] >= 0) {
                Object[] objArr = this.f4461;
                objArr.getClass();
                if (y21.m9980(objArr[i2], obj)) {
                    return i2;
                }
            }
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final dh1 m4843() {
        m4845();
        this.f4467 = true;
        if (this.f4469 > 0) {
            return this;
        }
        dh1 dh1Var = f4456;
        dh1Var.getClass();
        return dh1Var;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int m4844(Object obj) {
        m4845();
        while (true) {
            int m4839 = m4839(obj);
            int i2 = this.f4457 << 1;
            int length = this.f4462.length / 2;
            if (i2 > length) {
                i2 = length;
            }
            int i3 = 0;
            while (true) {
                int[] iArr = this.f4462;
                int i4 = iArr[m4839];
                if (i4 == 0) {
                    int i5 = this.f4458;
                    Object[] objArr = this.f4460;
                    if (i5 < objArr.length) {
                        int i6 = i5 + 1;
                        this.f4458 = i6;
                        objArr[i5] = obj;
                        this.f4463[i5] = m4839;
                        iArr[m4839] = i6;
                        this.f4469++;
                        this.f4468++;
                        if (i3 <= this.f4457) {
                            return i5;
                        }
                        this.f4457 = i3;
                        return i5;
                    }
                    m4837(1);
                } else {
                    if (y21.m9980(this.f4460[i4 - 1], obj)) {
                        return -i4;
                    }
                    i3++;
                    if (i3 > i2) {
                        m4840(this.f4462.length << 1);
                        break;
                    }
                    m4839 = m4839 == 0 ? this.f4462.length - 1 : m4839 - 1;
                }
            }
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m4845() {
        if (this.f4467) {
            throw new UnsupportedOperationException();
        }
    }
}
