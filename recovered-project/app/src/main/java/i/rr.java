package i;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import idm.internet.download.manager.MainActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import kotlin.reflect.KClass;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class rr implements s71 {

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final i6 f13002 = new i6(2);

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public Object f13003;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Object f13004;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Object f13005;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Object f13006;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Object f13007;

    public rr(Context context, rr rrVar) {
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        xg xgVar = new xg(applicationContext, rrVar, 0);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        xg xgVar2 = new xg(applicationContext2, rrVar, 1);
        Context applicationContext3 = context.getApplicationContext();
        applicationContext3.getClass();
        xg xgVar3 = new xg(applicationContext3, rrVar, 2);
        this.f13004 = context;
        this.f13005 = xgVar;
        this.f13007 = xgVar2;
        this.f13006 = null;
        this.f13003 = xgVar3;
    }

    public rr(SQLiteDatabase sQLiteDatabase) {
        this.f13004 = sQLiteDatabase;
    }

    public rr(em2 em2Var) {
        em2Var.getClass();
        this.f13004 = em2Var;
        this.f13006 = ew0.f5248;
        this.f13003 = xl0.f16326;
    }

    public rr(MainActivity mainActivity) {
        this.f13003 = mainActivity;
        this.f13004 = new AtomicBoolean(false);
        this.f13005 = new Handler(Looper.getMainLooper());
        this.f13007 = new AtomicLong(System.currentTimeMillis());
        this.f13006 = new zh1(this, 14);
    }

    public rr(String str, String str2, String str3) {
        int[] iArr;
        int[] iArr2;
        int indexOf;
        int indexOf2;
        this.f13007 = str;
        if (cy.m4126(str)) {
            iArr2 = e.f4763;
            this.f13004 = iArr2;
            this.f13005 = iArr2;
            iArr = iArr2;
        } else {
            Pattern pattern = e.f4761;
            int[] m4985 = e.m4985(str.length(), str.length() - str2.length(), str);
            this.f13004 = m4985;
            int[] m4992 = e.m4992(str, str2);
            this.f13005 = m4992;
            iArr = m4992;
            iArr2 = m4985;
        }
        int length = iArr2.length;
        int[] iArr3 = new int[iArr.length + length];
        this.f13003 = iArr3;
        System.arraycopy(iArr2, 0, iArr3, 0, length);
        int[] iArr4 = (int[]) this.f13005;
        System.arraycopy(iArr4, 0, iArr3, length, iArr4.length);
        this.f13006 = (str3 == null || (indexOf = str3.indexOf("://")) == -1 || (indexOf2 = str3.indexOf(47, indexOf + 3)) == -1) ? "" : str3.substring(indexOf2);
    }

    public rr(Map map) {
        map.getClass();
        this.f13004 = new LinkedHashMap(map);
        this.f13005 = new LinkedHashMap();
        this.f13007 = new LinkedHashMap();
        this.f13006 = new LinkedHashMap();
        this.f13003 = new gt(this, 3);
    }

    public rr(Executor executor) {
        this.f13006 = new Handler(Looper.getMainLooper());
        this.f13003 = new mh(this, 4);
        id2 id2Var = new id2(executor);
        this.f13004 = id2Var;
        nx m3764 = bd3.m3764(id2Var);
        this.f13005 = m3764;
        bd3.m3764(new id2(executor));
        this.f13007 = qe3.m8500(m3764);
    }

    public rr(KClass kClass, lq0 lq0Var, lq0 lq0Var2, lq0 lq0Var3) {
        kClass.getClass();
        this.f13004 = kClass;
        this.f13005 = lq0Var;
        this.f13007 = lq0Var2;
        this.f13006 = lq0Var3;
    }

    public rr(int[] iArr, int i2, wt1[] wt1VarArr) {
        qr qrVar;
        this.f13003 = new float[3];
        this.f13006 = wt1VarArr;
        int[] iArr2 = new int[32768];
        this.f13005 = iArr2;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            int i4 = iArr[i3];
            int m8887 = m8887(Color.blue(i4), 8, 5) | (m8887(Color.red(i4), 8, 5) << 10) | (m8887(Color.green(i4), 8, 5) << 5);
            iArr[i3] = m8887;
            iArr2[m8887] = iArr2[m8887] + 1;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < 32768; i6++) {
            if (iArr2[i6] > 0) {
                int rgb = Color.rgb(m8887((i6 >> 10) & 31, 5, 8), m8887((i6 >> 5) & 31, 5, 8), m8887(i6 & 31, 5, 8));
                float[] fArr = (float[]) this.f13003;
                ThreadLocal threadLocal = os.f10867;
                os.m7753(Color.red(rgb), Color.green(rgb), Color.blue(rgb), fArr);
                if (m8892(fArr)) {
                    iArr2[i6] = 0;
                }
            }
            if (iArr2[i6] > 0) {
                i5++;
            }
        }
        int[] iArr3 = new int[i5];
        this.f13004 = iArr3;
        int i7 = 0;
        for (int i8 = 0; i8 < 32768; i8++) {
            if (iArr2[i8] > 0) {
                iArr3[i7] = i8;
                i7++;
            }
        }
        if (i5 <= i2) {
            this.f13007 = new ArrayList();
            for (int i9 = 0; i9 < i5; i9++) {
                int i10 = iArr3[i9];
                ((ArrayList) this.f13007).add(new zt1(Color.rgb(m8887((i10 >> 10) & 31, 5, 8), m8887((i10 >> 5) & 31, 5, 8), m8887(i10 & 31, 5, 8)), iArr2[i10]));
            }
            return;
        }
        PriorityQueue priorityQueue = new PriorityQueue(i2, f13002);
        priorityQueue.offer(new qr(this, 0, ((int[]) this.f13004).length - 1));
        while (priorityQueue.size() < i2 && (qrVar = (qr) priorityQueue.poll()) != null) {
            int i11 = qrVar.f12444;
            int i12 = qrVar.f12445;
            int i13 = (i11 + 1) - i12;
            if (i13 <= 1) {
                break;
            }
            rr rrVar = qrVar.f12441;
            if (i13 <= 1) {
                jk.m6318("Can not split a box with only 1 color");
                throw null;
            }
            int i14 = qrVar.f12437 - qrVar.f12439;
            int i15 = qrVar.f12442 - qrVar.f12438;
            int i16 = qrVar.f12440 - qrVar.f12443;
            int i17 = (i14 < i15 || i14 < i16) ? (i15 < i14 || i15 < i16) ? -1 : -2 : -3;
            int[] iArr4 = (int[]) rrVar.f13004;
            int[] iArr5 = (int[]) rrVar.f13005;
            m8888(iArr4, i17, i12, i11);
            Arrays.sort(iArr4, i12, qrVar.f12444 + 1);
            m8888(iArr4, i17, i12, qrVar.f12444);
            int i18 = qrVar.f12446 / 2;
            int i19 = 0;
            int i20 = i12;
            while (true) {
                int i21 = qrVar.f12444;
                if (i20 > i21) {
                    break;
                }
                i19 += iArr5[iArr4[i20]];
                if (i19 >= i18) {
                    i12 = Math.min(i21 - 1, i20);
                    break;
                }
                i20++;
            }
            qr qrVar2 = new qr(rrVar, i12 + 1, qrVar.f12444);
            qrVar.f12444 = i12;
            qrVar.m8692();
            priorityQueue.offer(qrVar2);
            priorityQueue.offer(qrVar);
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            qr qrVar3 = (qr) it.next();
            rr rrVar2 = qrVar3.f12441;
            int[] iArr6 = (int[]) rrVar2.f13004;
            int[] iArr7 = (int[]) rrVar2.f13005;
            int i22 = 0;
            int i23 = 0;
            int i24 = 0;
            int i25 = 0;
            for (int i26 = qrVar3.f12445; i26 <= qrVar3.f12444; i26++) {
                int i27 = iArr6[i26];
                int i28 = iArr7[i27];
                i23 += i28;
                i22 = (((i27 >> 10) & 31) * i28) + i22;
                i24 = (((i27 >> 5) & 31) * i28) + i24;
                i25 += i28 * (i27 & 31);
            }
            float f = i23;
            zt1 zt1Var = new zt1(Color.rgb(m8887(Math.round(i22 / f), 5, 8), m8887(Math.round(i24 / f), 5, 8), m8887(Math.round(i25 / f), 5, 8)), i23);
            if (!m8892(zt1Var.m10424())) {
                arrayList.add(zt1Var);
            }
        }
        this.f13007 = arrayList;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static int m8887(int i2, int i3, int i4) {
        return (i4 > i3 ? i2 << (i4 - i3) : i2 >> (i3 - i4)) & ((1 << i4) - 1);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static void m8888(int[] iArr, int i2, int i3, int i4) {
        if (i2 == -2) {
            while (i3 <= i4) {
                int i5 = iArr[i3];
                iArr[i3] = (i5 & 31) | (((i5 >> 5) & 31) << 10) | (((i5 >> 10) & 31) << 5);
                i3++;
            }
            return;
        }
        if (i2 == -1) {
            while (i3 <= i4) {
                int i6 = iArr[i3];
                iArr[i3] = ((i6 >> 10) & 31) | ((i6 & 31) << 10) | (((i6 >> 5) & 31) << 5);
                i3++;
            }
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m8889(SQLiteStatement sQLiteStatement, int i2, int i3, boolean z, long j) {
        sQLiteStatement.bindLong(1, i2);
        sQLiteStatement.bindLong(2, i3);
        sQLiteStatement.bindLong(3, z ? 1L : 0L);
        sQLiteStatement.bindLong(4, j);
    }

    @Override // i.s71
    public Object getValue() {
        t63 t63Var = (t63) this.f13003;
        if (t63Var != null) {
            return t63Var;
        }
        y63 y63Var = (y63) ((lq0) this.f13005).invoke();
        w63 w63Var = (w63) ((lq0) this.f13007).invoke();
        jy jyVar = (jy) ((lq0) this.f13006).invoke();
        y63Var.getClass();
        w63Var.getClass();
        jyVar.getClass();
        p7 p7Var = new p7(y63Var, w63Var, jyVar);
        KClass kClass = (KClass) this.f13004;
        kClass.getClass();
        String qualifiedName = kClass.getQualifiedName();
        if (qualifiedName == null) {
            jk.m6316("Local and anonymous classes can not be ViewModels");
            return null;
        }
        t63 m8105 = p7Var.m8105(kClass, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(qualifiedName));
        this.f13003 = m8105;
        return m8105;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public void m8890() {
        AtomicLong atomicLong = (AtomicLong) this.f13007;
        zh1 zh1Var = (zh1) this.f13006;
        Handler handler = (Handler) this.f13005;
        if (((AtomicBoolean) this.f13004).get()) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis() - atomicLong.get();
        if (currentTimeMillis >= 500) {
            atomicLong.set(System.currentTimeMillis());
            handler.post(zh1Var);
        } else {
            handler.removeCallbacks(zh1Var);
            handler.postDelayed(zh1Var, 500 - currentTimeMillis);
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public void m8891(Object obj, String str) {
        ne0 ne0Var = uv2.f14893;
        str.getClass();
        ((LinkedHashMap) this.f13004).put(str, obj);
        zh2 zh2Var = (zh2) ((LinkedHashMap) this.f13007).get(str);
        if (zh2Var != null) {
            zh2Var.m10366(null, obj == null ? ne0Var : obj);
        }
        zh2 zh2Var2 = (zh2) ((LinkedHashMap) this.f13006).get(str);
        if (zh2Var2 != null) {
            if (obj == null) {
                obj = ne0Var;
            }
            zh2Var2.m10366(null, obj);
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public boolean m8892(float[] fArr) {
        wt1[] wt1VarArr = (wt1[]) this.f13006;
        if (wt1VarArr == null || (wt1VarArr.length) <= 0) {
            return false;
        }
        for (wt1 wt1Var : wt1VarArr) {
            wt1Var.getClass();
            float f = fArr[2];
            if (f < 0.95f && f > 0.05f) {
                float f2 = fArr[0];
                if (f2 < 10.0f || f2 > 37.0f || fArr[1] > 0.82f) {
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public long m8893(String str, int i2, int i3, boolean z, long j, long j2, long j3) {
        int i4;
        int i5;
        int i6;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) this.f13004;
        if (((SQLiteStatement) this.f13005) == null) {
            this.f13005 = sQLiteDatabase.compileStatement("UPDATE downloads SET state = ? WHERE tag = ?");
        }
        ((SQLiteStatement) this.f13005).bindLong(1, i2 == 2 ? 170L : i2 == 1 ? 144L : 116L);
        ((SQLiteStatement) this.f13005).bindString(2, str);
        if (((SQLiteStatement) this.f13005).executeUpdateDelete() != 1) {
            return 0L;
        }
        if (j2 != 0) {
            if (((SQLiteStatement) this.f13007) == null) {
                this.f13007 = sQLiteDatabase.compileStatement("UPDATE download_service_work SET operation = ?1, flags = ?2 | (flags & ?7), queued = ?3, scheduler_until = ?4 WHERE tag = ?5 AND token = ?6");
            }
            i4 = 7;
            i5 = 6;
            i6 = 5;
            m8889((SQLiteStatement) this.f13007, i2, i3, z, j);
            ((SQLiteStatement) this.f13007).bindString(5, str);
            ((SQLiteStatement) this.f13007).bindLong(6, j2);
            ((SQLiteStatement) this.f13007).bindLong(7, i2 == 0 ? 4L : 0L);
            if (((SQLiteStatement) this.f13007).executeUpdateDelete() == 1) {
                return j2;
            }
        } else {
            i4 = 7;
            i5 = 6;
            i6 = 5;
        }
        long m7343 = mz.m7343();
        long currentTimeMillis = System.currentTimeMillis();
        if (((SQLiteStatement) this.f13006) == null) {
            this.f13006 = sQLiteDatabase.compileStatement("UPDATE download_service_work SET operation = ?, flags = ?, queued = ?, scheduler_until = ?, token = ?, generation = ?, accepted_at = ? WHERE tag = ?");
        }
        m8889((SQLiteStatement) this.f13006, i2, i3, z, j);
        ((SQLiteStatement) this.f13006).bindLong(i6, m7343);
        ((SQLiteStatement) this.f13006).bindLong(i5, j3);
        ((SQLiteStatement) this.f13006).bindLong(i4, currentTimeMillis);
        ((SQLiteStatement) this.f13006).bindString(8, str);
        if (((SQLiteStatement) this.f13006).executeUpdateDelete() == 0) {
            if (((SQLiteStatement) this.f13003) == null) {
                this.f13003 = sQLiteDatabase.compileStatement("INSERT INTO download_service_work (operation, flags, queued, scheduler_until, token, generation, accepted_at, tag) VALUES (?, ?, ?, ?, ?, ?, ?, ?)");
            }
            m8889((SQLiteStatement) this.f13003, i2, i3, z, j);
            ((SQLiteStatement) this.f13003).bindLong(i6, m7343);
            ((SQLiteStatement) this.f13003).bindLong(i5, j3);
            ((SQLiteStatement) this.f13003).bindLong(i4, currentTimeMillis);
            ((SQLiteStatement) this.f13003).bindString(8, str);
            ((SQLiteStatement) this.f13003).executeInsert();
        }
        return m7343;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public void m8894() {
        SQLiteStatement[] sQLiteStatementArr = {(SQLiteStatement) this.f13005, (SQLiteStatement) this.f13007, (SQLiteStatement) this.f13006, (SQLiteStatement) this.f13003};
        for (int i2 = 0; i2 < 4; i2++) {
            SQLiteStatement sQLiteStatement = sQLiteStatementArr[i2];
            if (sQLiteStatement != null) {
                sQLiteStatement.close();
            }
        }
    }
}
