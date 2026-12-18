package i;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class x62 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final List f16109;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final ru f16110;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final we0 f16111;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public bq0 f16112;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public boolean f16113;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public boolean f16114;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final x00 f16115;

    public x62(x00 x00Var, lx lxVar) {
        this.f16115 = x00Var;
        this.f16111 = new we0(-1, "", "");
        List list = x00Var.f15973;
        xf0 xf0Var = xf0.f16260;
        this.f16109 = list == null ? xf0Var : list;
        lr.m6849(list == null ? xf0Var : list, new xq(new s(this, 4)));
        Context context = x00Var.f15981;
        jz jzVar = x00Var.f15975;
        Executor executor = x00Var.f15979;
        Executor executor2 = x00Var.f15976;
        List list2 = x00Var.f15967;
        List list3 = x00Var.f15968;
        context.getClass();
        jzVar.getClass();
        executor.getClass();
        executor2.getClass();
        list2.getClass();
        list3.getClass();
        throw new dq1(0);
    }

    public x62(x00 x00Var, we0 we0Var) {
        int i2;
        uu uuVar;
        z62 z62Var = x00Var.f15978;
        mk2 mk2Var = x00Var.f15982;
        String str = x00Var.f15980;
        this.f16115 = x00Var;
        this.f16111 = we0Var;
        List list = x00Var.f15973;
        this.f16109 = list == null ? xf0.f16260 : list;
        o72 o72Var = x00Var.f15971;
        if (o72Var != null) {
            yy yyVar = new yy(this, o72Var);
            if (str == null) {
                uuVar = new uu(yyVar);
            } else {
                int ordinal = z62Var.ordinal();
                if (ordinal == 1) {
                    i2 = 1;
                } else {
                    if (ordinal != 2) {
                        ao1.m3537(z62Var, "Can't get max number of reader for journal mode '");
                        throw null;
                    }
                    i2 = 4;
                }
                int ordinal2 = z62Var.ordinal();
                if (ordinal2 != 1 && ordinal2 != 2) {
                    ao1.m3537(z62Var, "Can't get max number of writers for journal mode '");
                    throw null;
                }
                uuVar = new uu(yyVar, str, i2);
            }
            this.f16110 = uuVar;
        } else {
            if (mk2Var == null) {
                jk.m6316("SQLiteManager was constructed with both null driver and open helper factory!");
                throw null;
            }
            Context context = x00Var.f15981;
            context.getClass();
            this.f16110 = new lk2(new ed1(mk2Var.mo5882(new kh0(context, str, new gb(this, we0Var.f15736), false, false))));
        }
        boolean z = z62Var == z62.f17165;
        nk2 m9894 = m9894();
        if (m9894 != null) {
            m9894.setWriteAheadLoggingEnabled(z);
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m9888(n72 n72Var) {
        p72 mo6558 = n72Var.mo6558("PRAGMA busy_timeout");
        try {
            mo6558.mo6376();
            long j = mo6558.getLong(0);
            y21.m9972(mo6558, null);
            if (j < 3000) {
                uv2.m9558(n72Var, "PRAGMA busy_timeout = 3000");
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                y21.m9972(mo6558, th);
                throw th2;
            }
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final void m9889(x62 x62Var, n72 n72Var) {
        Object a62Var;
        we0 we0Var = x62Var.f16111;
        x00 x00Var = x62Var.f16115;
        z62 z62Var = x00Var.f15978;
        z62 z62Var2 = z62.f17165;
        uv2.m9558(n72Var, z62Var == z62Var2 ? "PRAGMA journal_mode = WAL" : "PRAGMA journal_mode = TRUNCATE");
        uv2.m9558(n72Var, x00Var.f15978 == z62Var2 ? "PRAGMA synchronous = NORMAL" : "PRAGMA synchronous = FULL");
        m9888(n72Var);
        p72 mo6558 = n72Var.mo6558("PRAGMA user_version");
        try {
            mo6558.mo6376();
            int i2 = (int) mo6558.getLong(0);
            y21.m9972(mo6558, null);
            int i3 = we0Var.f15736;
            if (i2 != i3) {
                uv2.m9558(n72Var, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    if (i2 == 0) {
                        x62Var.m9892(n72Var);
                    } else {
                        x62Var.m9890(n72Var, i2, i3);
                    }
                    uv2.m9558(n72Var, "PRAGMA user_version = " + i3);
                    a62Var = zw2.f17509;
                } catch (Throwable th) {
                    a62Var = new a62(th);
                }
                if (!(a62Var instanceof a62)) {
                    uv2.m9558(n72Var, "END TRANSACTION");
                }
                Throwable m3675 = b62.m3675(a62Var);
                if (m3675 != null) {
                    uv2.m9558(n72Var, "ROLLBACK TRANSACTION");
                    throw m3675;
                }
            }
            x62Var.m9891(n72Var);
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x008d A[EDGE_INSN: B:113:0x008d->B:97:0x008d BREAK  A[LOOP:4: B:76:0x001e->B:98:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x004e  */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m9890(n72 n72Var, int i2, int i3) {
        Iterable iterable;
        ut1 ut1Var;
        boolean z;
        n72Var.getClass();
        x00 x00Var = this.f16115;
        jz jzVar = x00Var.f15975;
        jzVar.getClass();
        if (i2 == i3) {
            iterable = xf0.f16260;
        } else {
            boolean z2 = i3 > i2;
            ArrayList arrayList = new ArrayList();
            int i4 = i2;
            do {
                if (z2) {
                    if (i4 >= i3) {
                        iterable = arrayList;
                        break;
                    }
                    TreeMap treeMap = (TreeMap) jzVar.f8051.get(Integer.valueOf(i4));
                    if (z2) {
                        if (treeMap != null) {
                            ut1Var = new ut1(treeMap, treeMap.keySet());
                            if (ut1Var != null) {
                            }
                        }
                        ut1Var = null;
                        if (ut1Var != null) {
                        }
                    } else {
                        if (treeMap != null) {
                            ut1Var = new ut1(treeMap, treeMap.descendingKeySet());
                            if (ut1Var != null) {
                                break;
                            }
                            Map map = (Map) ut1Var.f14851;
                            Iterator it = ((Iterable) ut1Var.f14852).iterator();
                            while (it.hasNext()) {
                                int intValue = ((Number) it.next()).intValue();
                                if (!z2) {
                                    if (i3 <= intValue && intValue < i4) {
                                        Object obj = map.get(Integer.valueOf(intValue));
                                        obj.getClass();
                                        arrayList.add(obj);
                                        z = true;
                                        i4 = intValue;
                                        break;
                                        break;
                                    }
                                } else if (i4 + 1 <= intValue && intValue <= i3) {
                                    Object obj2 = map.get(Integer.valueOf(intValue));
                                    obj2.getClass();
                                    arrayList.add(obj2);
                                    z = true;
                                    i4 = intValue;
                                    break;
                                }
                            }
                            z = false;
                        }
                        ut1Var = null;
                        if (ut1Var != null) {
                        }
                    }
                } else {
                    if (i4 <= i3) {
                        iterable = arrayList;
                        break;
                    }
                    TreeMap treeMap2 = (TreeMap) jzVar.f8051.get(Integer.valueOf(i4));
                    if (z2) {
                    }
                }
            } while (z);
            iterable = null;
        }
        we0 we0Var = this.f16111;
        if (iterable != null) {
            we0Var.mo9301(n72Var);
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                ((yl1) it2.next()).mo8824(n72Var);
            }
            rd0 mo9303 = we0Var.mo9303(n72Var);
            if (!mo9303.f12874) {
                ao1.m3525((String) mo9303.f12875, "Migration didn't properly handle: ");
                return;
            } else {
                we0Var.mo9300(n72Var);
                m9893(n72Var);
                return;
            }
        }
        if (gi.m5590(x00Var, i2, i3)) {
            throw new IllegalStateException(("A migration from " + i2 + " to " + i3 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* functions.").toString());
        }
        if (x00Var.f15972) {
            p72 mo6558 = n72Var.mo6558("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
            try {
                da1 m8490 = qe3.m8490();
                while (mo6558.mo6376()) {
                    String text = mo6558.getText(0);
                    if (!jj2.m6307(text, "sqlite_", false) && !text.equals("android_metadata")) {
                        m8490.add(new ut1(text, Boolean.valueOf(y21.m9980(mo6558.getText(1), "view"))));
                    }
                }
                da1 m8497 = qe3.m8497(m8490);
                y21.m9972(mo6558, null);
                ListIterator listIterator = m8497.listIterator(0);
                while (true) {
                    ba1 ba1Var = (ba1) listIterator;
                    if (!ba1Var.hasNext()) {
                        break;
                    }
                    ut1 ut1Var2 = (ut1) ba1Var.next();
                    String str = (String) ut1Var2.f14851;
                    StringBuilder sb = ((Boolean) ut1Var2.f14852).booleanValue() ? new StringBuilder("DROP VIEW IF EXISTS ") : new StringBuilder("DROP TABLE IF EXISTS ");
                    sb.append(str);
                    uv2.m9558(n72Var, sb.toString());
                }
            } finally {
            }
        } else {
            we0Var.mo9304(n72Var);
        }
        Iterator it3 = this.f16109.iterator();
        while (it3.hasNext()) {
            ((xq) it3.next()).getClass();
            if (n72Var instanceof kk2) {
                ((kk2) n72Var).f8454.getClass();
            }
        }
        we0Var.mo9305(n72Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x007c  */
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m9891(n72 n72Var) {
        boolean z;
        Object a62Var;
        rd0 mo9303;
        n72Var.getClass();
        p72 mo6558 = n72Var.mo6558("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'room_master_table'");
        try {
            if (mo6558.mo6376()) {
                if (mo6558.getLong(0) != 0) {
                    z = true;
                    y21.m9972(mo6558, null);
                    we0 we0Var = this.f16111;
                    if (z) {
                        uv2.m9558(n72Var, "BEGIN EXCLUSIVE TRANSACTION");
                        try {
                            mo9303 = we0Var.mo9303(n72Var);
                        } catch (Throwable th) {
                            a62Var = new a62(th);
                        }
                        if (!mo9303.f12874) {
                            throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + ((String) mo9303.f12875)).toString());
                        }
                        we0Var.mo9300(n72Var);
                        m9893(n72Var);
                        a62Var = zw2.f17509;
                        if (!(a62Var instanceof a62)) {
                            uv2.m9558(n72Var, "END TRANSACTION");
                        }
                        Throwable m3675 = b62.m3675(a62Var);
                        if (m3675 != null) {
                            uv2.m9558(n72Var, "ROLLBACK TRANSACTION");
                            throw m3675;
                        }
                    } else {
                        mo6558 = n72Var.mo6558("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1");
                        try {
                            String text = mo6558.mo6376() ? mo6558.getText(0) : null;
                            y21.m9972(mo6558, null);
                            if (!((String) we0Var.f15735).equals(text) && !((String) we0Var.f15737).equals(text)) {
                                throw new IllegalStateException(("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + ((String) we0Var.f15735) + ", found: " + text).toString());
                            }
                        } finally {
                        }
                    }
                    we0Var.mo9302(n72Var);
                    for (xq xqVar : this.f16109) {
                        xqVar.getClass();
                        if (n72Var instanceof kk2) {
                            bq0 bq0Var = ((kk2) n72Var).f8454;
                            int i2 = xqVar.f16363;
                            bq0Var.getClass();
                            if (i2 != 0) {
                                ((s) xqVar.f16362).invoke(bq0Var);
                            } else {
                                bq0Var.m3817();
                                try {
                                    ((fc2) xqVar.f16362).getClass();
                                    bq0Var.m3813("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < " + (System.currentTimeMillis() - 86400000) + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
                                    bq0Var.m3819();
                                } finally {
                                    bq0Var.m3815();
                                }
                            }
                        }
                    }
                    this.f16114 = true;
                }
            }
            z = false;
            y21.m9972(mo6558, null);
            we0 we0Var2 = this.f16111;
            if (z) {
            }
            we0Var2.mo9302(n72Var);
            while (r0.hasNext()) {
            }
            this.f16114 = true;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m9892(n72 n72Var) {
        n72Var.getClass();
        p72 mo6558 = n72Var.mo6558("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (mo6558.mo6376()) {
                if (mo6558.getLong(0) == 0) {
                    z = true;
                }
            }
            y21.m9972(mo6558, null);
            we0 we0Var = this.f16111;
            we0Var.mo9305(n72Var);
            if (!z) {
                rd0 mo9303 = we0Var.mo9303(n72Var);
                if (!mo9303.f12874) {
                    ao1.m3525((String) mo9303.f12875, "Pre-packaged database has an invalid schema: ");
                    return;
                }
            }
            m9893(n72Var);
            we0Var.mo9306(n72Var);
            Iterator it = this.f16109.iterator();
            while (it.hasNext()) {
                ((xq) it.next()).getClass();
                if (n72Var instanceof kk2) {
                    ((kk2) n72Var).f8454.getClass();
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                y21.m9972(mo6558, th);
                throw th2;
            }
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m9893(n72 n72Var) {
        uv2.m9558(n72Var, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        uv2.m9558(n72Var, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + ((String) this.f16111.f15735) + "')");
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final nk2 m9894() {
        ru ruVar = this.f16110;
        lk2 lk2Var = ruVar instanceof lk2 ? (lk2) ruVar : null;
        if (lk2Var != null) {
            return (nk2) lk2Var.f9024.f4996;
        }
        return null;
    }
}
