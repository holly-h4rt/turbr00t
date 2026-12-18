package i;

import android.content.Context;
import android.net.ConnectivityManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class em {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public ArrayList f5091;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f5092;

    public em(int i2) {
        this.f5092 = 2;
        this.f5091 = new ArrayList(i2);
    }

    public em(int i2, byte b) {
        this.f5092 = i2;
        this.f5091 = i2 != 1 ? null : new ArrayList(20);
    }

    public em(rr rrVar) {
        this.f5092 = 3;
        rrVar.getClass();
        String str = oc3.f10659;
        ov ovVar = (ov) rrVar.f13005;
        ArrayList m7315 = mr.m7315(new wg(ovVar, 0), new wg((xg) rrVar.f13007), new wg((ov) rrVar.f13003, 4));
        Context context = (Context) rrVar.f13004;
        context.getClass();
        Object systemService = context.getSystemService("connectivity");
        systemService.getClass();
        m7315.add(new kp1((ConnectivityManager) systemService));
        this.f5091 = m7315;
    }

    public String toString() {
        if (this.f5092 != 0) {
            return super.toString();
        }
        if (this.f5091 == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = this.f5091.iterator();
        while (it.hasNext()) {
            sb.append(((dm) it.next()).toString());
            sb.append('\n');
        }
        return sb.toString();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public void m5162(Object obj) {
        ArrayList arrayList = this.f5091;
        if (obj != null) {
            if (obj instanceof Object[]) {
                Object[] objArr = (Object[]) obj;
                int length = objArr.length;
                if (length > 0) {
                    arrayList.ensureCapacity(arrayList.size() + length);
                    Collections.addAll(arrayList, objArr);
                    return;
                }
                return;
            }
            if (obj instanceof Collection) {
                arrayList.addAll((Collection) obj);
                return;
            }
            if (obj instanceof Iterable) {
                Iterator it = ((Iterable) obj).iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
            } else if (obj instanceof Iterator) {
                Iterator it2 = (Iterator) obj;
                while (it2.hasNext()) {
                    arrayList.add(it2.next());
                }
            } else {
                throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
            }
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public it0 m5163() {
        return new it0((String[]) this.f5091.toArray(new String[0]));
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public void m5164(String str) {
        String str2;
        int m3990 = cj2.m3990(str, ':', 1, 4);
        if (m3990 != -1) {
            str2 = str.substring(0, m3990);
            str = str.substring(m3990 + 1);
        } else {
            if (str.charAt(0) == ':') {
                str = str.substring(1);
            }
            str2 = "";
        }
        gi.m5587(this, str2, str);
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public ul0 m5165(jd3 jd3Var) {
        jd3Var.getClass();
        ArrayList arrayList = this.f5091;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((fv) next).mo5451(jd3Var)) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList(nr.m7566(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((fv) it2.next()).mo5450(jd3Var.f7712));
        }
        return y21.m10003(new yv((ul0[]) lr.m6836(arrayList3).toArray(new ul0[0]), 5));
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public String m5166(String str) {
        str.getClass();
        ArrayList arrayList = this.f5091;
        int size = arrayList.size() - 2;
        int m8507 = qe3.m8507(size, 0, -2);
        if (m8507 <= size) {
            while (!str.equalsIgnoreCase((String) arrayList.get(size))) {
                if (size != m8507) {
                    size -= 2;
                }
            }
            return (String) arrayList.get(size + 1);
        }
        return null;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public void m5167(String str) {
        str.getClass();
        ArrayList arrayList = this.f5091;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            if (str.equalsIgnoreCase((String) arrayList.get(i2))) {
                arrayList.remove(i2);
                arrayList.remove(i2);
                i2 -= 2;
            }
            i2 += 2;
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public void m5168(String str, String str2) {
        str.getClass();
        str2.getClass();
        gi.m5595(str);
        gi.m5592(str2, str);
        gi.m5587(this, str, str2);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public void m5169(Object obj) {
        this.f5091.add(obj);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public void m5170(em emVar) {
        if (emVar.f5091 != null) {
            if (this.f5091 == null) {
                this.f5091 = new ArrayList(emVar.f5091.size());
            }
            Iterator it = emVar.f5091.iterator();
            while (it.hasNext()) {
                this.f5091.add((dm) it.next());
            }
        }
    }
}
