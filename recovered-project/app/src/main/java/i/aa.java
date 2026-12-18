package i;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class aa extends df2 implements Map {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public x9 f2607;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public z9 f2608;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public v9 f2609;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa(df2 df2Var) {
        super(0);
        int i2 = df2Var.f4431;
        m4828(this.f4431 + i2);
        if (this.f4431 != 0) {
            for (int i3 = 0; i3 < i2; i3++) {
                put(df2Var.m4823(i3), df2Var.m4825(i3));
            }
        } else if (i2 > 0) {
            ja.m6213(0, 0, df2Var.f4429, this.f4429, i2);
            ja.m6208(df2Var.f4430, this.f4430, 0, 0, i2 << 1);
            this.f4431 = i2;
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        v9 v9Var = this.f2609;
        if (v9Var != null) {
            return v9Var;
        }
        v9 v9Var2 = new v9(this, 0);
        this.f2609 = v9Var2;
        return v9Var2;
    }

    @Override // java.util.Map
    public final Set keySet() {
        x9 x9Var = this.f2607;
        if (x9Var != null) {
            return x9Var;
        }
        x9 x9Var2 = new x9(this);
        this.f2607 = x9Var2;
        return x9Var2;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        m4828(map.size() + this.f4431);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        z9 z9Var = this.f2608;
        if (z9Var != null) {
            return z9Var;
        }
        z9 z9Var2 = new z9(this);
        this.f2608 = z9Var2;
        return z9Var2;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final boolean m3384(Collection collection) {
        int i2 = this.f4431;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i2 != this.f4431;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final boolean m3385(Collection collection) {
        int i2 = this.f4431;
        for (int i3 = i2 - 1; i3 >= 0; i3--) {
            if (!collection.contains(m4823(i3))) {
                m4826(i3);
            }
        }
        return i2 != this.f4431;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final boolean m3386(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }
}
