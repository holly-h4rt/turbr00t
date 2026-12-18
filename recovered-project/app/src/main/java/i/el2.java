package i;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class el2 implements hs1, rh0 {

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static final String f5081 = qb1.m8389("SystemFgDispatcher");

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final LinkedHashMap f5082;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final HashMap f5083;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final HashMap f5084;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final zc3 f5085;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final rr f5086;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public xc3 f5087;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Object f5088 = new Object();

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final em f5089;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public SystemForegroundService f5090;

    public el2(Context context) {
        zc3 m10348 = zc3.m10348(context);
        this.f5085 = m10348;
        this.f5086 = m10348.f17246;
        this.f5087 = null;
        this.f5082 = new LinkedHashMap();
        this.f5084 = new HashMap();
        this.f5083 = new HashMap();
        this.f5089 = new em(m10348.f17248);
        m10348.f17245.m7339(this);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static Intent m5157(Context context, xc3 xc3Var, zn0 zn0Var) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", xc3Var.f16205);
        intent.putExtra("KEY_GENERATION", xc3Var.f16204);
        intent.putExtra("KEY_NOTIFICATION_ID", zn0Var.f17424);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", zn0Var.f17423);
        intent.putExtra("KEY_NOTIFICATION", zn0Var.f17425);
        return intent;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m5158() {
        this.f5090 = null;
        synchronized (this.f5088) {
            Iterator it = this.f5084.values().iterator();
            while (it.hasNext()) {
                ((a51) it.next()).mo3328(null);
            }
        }
        my1 my1Var = this.f5085.f17245;
        synchronized (my1Var.f9920) {
            my1Var.f9925.remove(this);
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m5159(int i2, int i3) {
        qb1.m8390().getClass();
        for (Map.Entry entry : this.f5082.entrySet()) {
            if (((zn0) entry.getValue()).f17423 == i3) {
                xc3 xc3Var = (xc3) entry.getKey();
                zc3 zc3Var = this.f5085;
                rr rrVar = zc3Var.f17246;
                ((id2) rrVar.f13004).execute(new ji2(zc3Var.f17245, new sh2(xc3Var), true, -128));
            }
        }
        SystemForegroundService systemForegroundService = this.f5090;
        if (systemForegroundService != null) {
            systemForegroundService.f1734 = true;
            qb1.m8390().getClass();
            systemForegroundService.stopForeground(true);
            systemForegroundService.stopSelf(i2);
        }
    }

    @Override // i.rh0
    /* renamed from: ۦۖۢ */
    public final void mo2615(xc3 xc3Var, boolean z) {
        Map.Entry entry;
        synchronized (this.f5088) {
            a51 a51Var = ((jd3) this.f5083.remove(xc3Var)) != null ? (a51) this.f5084.remove(xc3Var) : null;
            if (a51Var != null) {
                a51Var.mo3328(null);
            }
        }
        zn0 zn0Var = (zn0) this.f5082.remove(xc3Var);
        if (xc3Var.equals(this.f5087)) {
            if (this.f5082.size() > 0) {
                Iterator it = this.f5082.entrySet().iterator();
                Object next = it.next();
                while (true) {
                    entry = (Map.Entry) next;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                }
                this.f5087 = (xc3) entry.getKey();
                if (this.f5090 != null) {
                    zn0 zn0Var2 = (zn0) entry.getValue();
                    SystemForegroundService systemForegroundService = this.f5090;
                    int i2 = zn0Var2.f17424;
                    int i3 = zn0Var2.f17423;
                    Notification notification = zn0Var2.f17425;
                    systemForegroundService.getClass();
                    if (Build.VERSION.SDK_INT >= 31) {
                        n7.m7467(systemForegroundService, i2, notification, i3);
                    } else {
                        n7.m7466(systemForegroundService, i2, notification, i3);
                    }
                    this.f5090.f1735.cancel(zn0Var2.f17424);
                }
            } else {
                this.f5087 = null;
            }
        }
        SystemForegroundService systemForegroundService2 = this.f5090;
        if (zn0Var == null || systemForegroundService2 == null) {
            return;
        }
        qb1 m8390 = qb1.m8390();
        xc3Var.toString();
        m8390.getClass();
        systemForegroundService2.f1735.cancel(zn0Var.f17424);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m5160(Intent intent) {
        if (this.f5090 == null) {
            jk.m6318("handleNotify was called on the destroyed dispatcher");
            return;
        }
        int i2 = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        xc3 xc3Var = new xc3(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        qb1.m8390().getClass();
        if (notification == null) {
            jk.m6316("Notification passed in the intent was null.");
            return;
        }
        zn0 zn0Var = new zn0(intExtra, notification, intExtra2);
        LinkedHashMap linkedHashMap = this.f5082;
        linkedHashMap.put(xc3Var, zn0Var);
        zn0 zn0Var2 = (zn0) linkedHashMap.get(this.f5087);
        if (zn0Var2 == null) {
            this.f5087 = xc3Var;
        } else {
            this.f5090.f1735.notify(intExtra, notification);
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                i2 |= ((zn0) ((Map.Entry) it.next()).getValue()).f17423;
            }
            zn0Var = new zn0(zn0Var2.f17424, zn0Var2.f17425, i2);
        }
        SystemForegroundService systemForegroundService = this.f5090;
        int i3 = zn0Var.f17424;
        int i4 = zn0Var.f17423;
        Notification notification2 = zn0Var.f17425;
        systemForegroundService.getClass();
        if (Build.VERSION.SDK_INT >= 31) {
            n7.m7467(systemForegroundService, i3, notification2, i4);
        } else {
            n7.m7466(systemForegroundService, i3, notification2, i4);
        }
    }

    @Override // i.hs1
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void mo5161(jd3 jd3Var, kw kwVar) {
        if (kwVar instanceof jw) {
            qb1.m8390().getClass();
            xc3 m6892 = lt2.m6892(jd3Var);
            int i2 = ((jw) kwVar).f8026;
            zc3 zc3Var = this.f5085;
            rr rrVar = zc3Var.f17246;
            ((id2) rrVar.f13004).execute(new ji2(zc3Var.f17245, new sh2(m6892), true, i2));
        }
    }
}
