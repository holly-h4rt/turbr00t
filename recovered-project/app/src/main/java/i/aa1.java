package i;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class aa1 extends AbstractMap implements Serializable {

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static final i6 f2612 = new i6(9);

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final z91 f2614;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public y91 f2615;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final boolean f2617;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public z91 f2619;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public y91 f2620;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f2618 = 0;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f2613 = 0;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Comparator f2616 = f2612;

    public aa1(boolean z) {
        this.f2617 = z;
        this.f2614 = new z91(z);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is unsupported");
    }

    private Object writeReplace() {
        return new LinkedHashMap(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f2619 = null;
        this.f2618 = 0;
        this.f2613++;
        z91 z91Var = this.f2614;
        z91Var.f17202 = z91Var;
        z91Var.f17207 = z91Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x000b A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:? A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean containsKey(Object obj) {
        z91 m3391;
        if (obj != null) {
            try {
                m3391 = m3391(obj, false);
            } catch (ClassCastException unused) {
            }
            return m3391 == null;
        }
        m3391 = null;
        if (m3391 == null) {
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        y91 y91Var = this.f2615;
        if (y91Var != null) {
            return y91Var;
        }
        y91 y91Var2 = new y91(this, 0);
        this.f2615 = y91Var2;
        return y91Var2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(Object obj) {
        z91 z91Var;
        if (obj != null) {
            try {
                z91Var = m3391(obj, false);
            } catch (ClassCastException unused) {
            }
            if (z91Var == null) {
                return z91Var.f17209;
            }
            return null;
        }
        z91Var = null;
        if (z91Var == null) {
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        y91 y91Var = this.f2620;
        if (y91Var != null) {
            return y91Var;
        }
        y91 y91Var2 = new y91(this, 1);
        this.f2620 = y91Var2;
        return y91Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        String str;
        if (obj == null) {
            str = "key == null";
        } else {
            if (obj2 != null || this.f2617) {
                z91 m3391 = m3391(obj, true);
                Object obj3 = m3391.f17209;
                m3391.f17209 = obj2;
                return obj3;
            }
            str = "value == null";
        }
        jk.m6313(str);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object remove(Object obj) {
        z91 z91Var;
        if (obj != null) {
            try {
                z91Var = m3391(obj, false);
            } catch (ClassCastException unused) {
            }
            if (z91Var != null) {
                return null;
            }
            m3392(z91Var, true);
            return z91Var.f17209;
        }
        z91Var = null;
        if (z91Var != null) {
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f2618;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m3387(z91 z91Var) {
        z91 z91Var2 = z91Var.f17206;
        z91 z91Var3 = z91Var.f17208;
        z91 z91Var4 = z91Var3.f17206;
        z91 z91Var5 = z91Var3.f17208;
        z91Var.f17208 = z91Var4;
        if (z91Var4 != null) {
            z91Var4.f17205 = z91Var;
        }
        m3389(z91Var, z91Var3);
        z91Var3.f17206 = z91Var;
        z91Var.f17205 = z91Var3;
        int max = Math.max(z91Var2 != null ? z91Var2.f17210 : 0, z91Var4 != null ? z91Var4.f17210 : 0) + 1;
        z91Var.f17210 = max;
        z91Var3.f17210 = Math.max(max, z91Var5 != null ? z91Var5.f17210 : 0) + 1;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m3388(z91 z91Var) {
        z91 z91Var2 = z91Var.f17206;
        z91 z91Var3 = z91Var.f17208;
        z91 z91Var4 = z91Var2.f17206;
        z91 z91Var5 = z91Var2.f17208;
        z91Var.f17206 = z91Var5;
        if (z91Var5 != null) {
            z91Var5.f17205 = z91Var;
        }
        m3389(z91Var, z91Var2);
        z91Var2.f17208 = z91Var;
        z91Var.f17205 = z91Var2;
        int max = Math.max(z91Var3 != null ? z91Var3.f17210 : 0, z91Var5 != null ? z91Var5.f17210 : 0) + 1;
        z91Var.f17210 = max;
        z91Var2.f17210 = Math.max(max, z91Var4 != null ? z91Var4.f17210 : 0) + 1;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m3389(z91 z91Var, z91 z91Var2) {
        z91 z91Var3 = z91Var.f17205;
        z91Var.f17205 = null;
        if (z91Var2 != null) {
            z91Var2.f17205 = z91Var3;
        }
        if (z91Var3 == null) {
            this.f2619 = z91Var2;
        } else if (z91Var3.f17206 == z91Var) {
            z91Var3.f17206 = z91Var2;
        } else {
            z91Var3.f17208 = z91Var2;
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m3390(z91 z91Var, boolean z) {
        while (z91Var != null) {
            z91 z91Var2 = z91Var.f17206;
            z91 z91Var3 = z91Var.f17208;
            int i2 = z91Var2 != null ? z91Var2.f17210 : 0;
            int i3 = z91Var3 != null ? z91Var3.f17210 : 0;
            int i4 = i2 - i3;
            if (i4 == -2) {
                z91 z91Var4 = z91Var3.f17206;
                z91 z91Var5 = z91Var3.f17208;
                int i5 = (z91Var4 != null ? z91Var4.f17210 : 0) - (z91Var5 != null ? z91Var5.f17210 : 0);
                if (i5 != -1 && (i5 != 0 || z)) {
                    m3388(z91Var3);
                }
                m3387(z91Var);
                if (z) {
                    return;
                }
            } else if (i4 == 2) {
                z91 z91Var6 = z91Var2.f17206;
                z91 z91Var7 = z91Var2.f17208;
                int i6 = (z91Var6 != null ? z91Var6.f17210 : 0) - (z91Var7 != null ? z91Var7.f17210 : 0);
                if (i6 != 1 && (i6 != 0 || z)) {
                    m3387(z91Var2);
                }
                m3388(z91Var);
                if (z) {
                    return;
                }
            } else if (i4 == 0) {
                z91Var.f17210 = i2 + 1;
                if (z) {
                    return;
                }
            } else {
                z91Var.f17210 = Math.max(i2, i3) + 1;
                if (!z) {
                    return;
                }
            }
            z91Var = z91Var.f17205;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final z91 m3391(Object obj, boolean z) {
        int i2;
        z91 z91Var;
        z91 z91Var2 = this.f2619;
        i6 i6Var = f2612;
        Comparator comparator = this.f2616;
        if (z91Var2 != null) {
            Comparable comparable = comparator == i6Var ? (Comparable) obj : null;
            while (true) {
                Object obj2 = z91Var2.f17203;
                i2 = comparable != null ? comparable.compareTo(obj2) : comparator.compare(obj, obj2);
                if (i2 != 0) {
                    z91 z91Var3 = i2 < 0 ? z91Var2.f17206 : z91Var2.f17208;
                    if (z91Var3 == null) {
                        break;
                    }
                    z91Var2 = z91Var3;
                } else {
                    return z91Var2;
                }
            }
        } else {
            i2 = 0;
        }
        z91 z91Var4 = z91Var2;
        int i3 = i2;
        if (!z) {
            return null;
        }
        z91 z91Var5 = this.f2614;
        if (z91Var4 != null) {
            z91Var = new z91(this.f2617, z91Var4, obj, z91Var5, z91Var5.f17202);
            if (i3 < 0) {
                z91Var4.f17206 = z91Var;
            } else {
                z91Var4.f17208 = z91Var;
            }
            m3390(z91Var4, true);
        } else {
            if (comparator == i6Var && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            z91Var = new z91(this.f2617, z91Var4, obj, z91Var5, z91Var5.f17202);
            this.f2619 = z91Var;
        }
        z91 z91Var6 = z91Var;
        this.f2618++;
        this.f2613++;
        return z91Var6;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m3392(z91 z91Var, boolean z) {
        int i2;
        if (z) {
            z91 z91Var2 = z91Var.f17202;
            z91Var2.f17207 = z91Var.f17207;
            z91Var.f17207.f17202 = z91Var2;
        }
        z91 z91Var3 = z91Var.f17206;
        z91 z91Var4 = z91Var.f17208;
        z91 z91Var5 = z91Var.f17205;
        int i3 = 0;
        if (z91Var3 != null) {
            if (z91Var4 != null) {
                if (z91Var3.f17210 > z91Var4.f17210) {
                    while (true) {
                        z91 z91Var6 = z91Var3.f17208;
                        if (z91Var6 == null) {
                            break;
                        } else {
                            z91Var3 = z91Var6;
                        }
                    }
                } else {
                    while (true) {
                        z91 z91Var7 = z91Var4.f17206;
                        if (z91Var7 == null) {
                            break;
                        } else {
                            z91Var4 = z91Var7;
                        }
                    }
                    z91Var3 = z91Var4;
                }
                m3392(z91Var3, false);
                z91 z91Var8 = z91Var.f17206;
                if (z91Var8 != null) {
                    i2 = z91Var8.f17210;
                    z91Var3.f17206 = z91Var8;
                    z91Var8.f17205 = z91Var3;
                    z91Var.f17206 = null;
                } else {
                    i2 = 0;
                }
                z91 z91Var9 = z91Var.f17208;
                if (z91Var9 != null) {
                    i3 = z91Var9.f17210;
                    z91Var3.f17208 = z91Var9;
                    z91Var9.f17205 = z91Var3;
                    z91Var.f17208 = null;
                }
                z91Var3.f17210 = Math.max(i2, i3) + 1;
                m3389(z91Var, z91Var3);
                return;
            }
            m3389(z91Var, z91Var3);
            z91Var.f17206 = null;
        } else if (z91Var4 != null) {
            m3389(z91Var, z91Var4);
            z91Var.f17208 = null;
        } else {
            m3389(z91Var, null);
        }
        m3390(z91Var5, false);
        this.f2618--;
        this.f2613++;
    }
}
