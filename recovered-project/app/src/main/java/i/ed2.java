package i;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class ed2 extends uv2 {
    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public static cd2 m5114(Object obj, mq0 mq0Var) {
        mq0Var.getClass();
        return obj == null ? zf0.f17301 : new v20(new ga(obj, 11), mq0Var);
    }

    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public static String m5115(cd2 cd2Var, String str) {
        cd2Var.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i2 = 0;
        for (Object obj : cd2Var) {
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) str);
            }
            uv2.m9559(sb, obj, null);
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public static final el0 m5116(cd2 cd2Var) {
        lx lxVar = new lx(5);
        if (!(cd2Var instanceof os2)) {
            return new el0(cd2Var, new lx(6), lxVar);
        }
        os2 os2Var = (os2) cd2Var;
        return new el0(os2Var.f10871, os2Var.f10870, lxVar);
    }

    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public static cd2 m5117(lq0 lq0Var) {
        return new cv(new v20(lq0Var, new s(lq0Var, 5)));
    }

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public static el0 m5118(cd2 cd2Var, mq0 mq0Var) {
        mq0Var.getClass();
        return new el0(cd2Var, mq0Var, hd2.f6591);
    }

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public static cd2 m5119(cd2 cd2Var, int i2) {
        cd2Var.getClass();
        if (i2 >= 0) {
            return i2 != 0 ? cd2Var instanceof ad0 ? ((ad0) cd2Var).mo3449(i2) : new zc0(cd2Var, i2) : cd2Var;
        }
        jk.m6317(f30.m5269(i2, "Requested element count ", " is less than zero."));
        return null;
    }

    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public static Object m5120(cd2 cd2Var) {
        Object next;
        Iterator it = cd2Var.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public static List m5121(cd2 cd2Var) {
        Iterator it = cd2Var.iterator();
        if (!it.hasNext()) {
            return xf0.f16260;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return qe3.m8502(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
