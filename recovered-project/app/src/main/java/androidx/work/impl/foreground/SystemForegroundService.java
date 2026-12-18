package androidx.work.impl.foreground;

import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.text.TextUtils;
import i.bd3;
import i.c81;
import i.e81;
import i.el2;
import i.hq;
import i.id2;
import i.jg;
import i.k81;
import i.n81;
import i.qb1;
import i.rr;
import i.t80;
import i.xq0;
import i.zc3;
import java.util.Objects;
import java.util.UUID;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class SystemForegroundService extends Service implements k81 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final /* synthetic */ int f1732 = 0;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final t80 f1733 = new t80(this);

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f1734;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public NotificationManager f1735;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public el2 f1736;

    static {
        qb1.m8389("SystemFgService");
    }

    @Override // i.k81
    public final e81 getLifecycle() {
        return (n81) this.f1733.f13863;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        intent.getClass();
        t80 t80Var = this.f1733;
        t80Var.getClass();
        t80Var.m9264(c81.ON_START);
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        m2616();
        m2617();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        m2618();
        this.f1736.m5158();
    }

    @Override // android.app.Service
    public final void onStart(Intent intent, int i2) {
        t80 t80Var = this.f1733;
        t80Var.getClass();
        t80Var.m9264(c81.ON_START);
        super.onStart(intent, i2);
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i2, int i3) {
        super.onStartCommand(intent, i2, i3);
        boolean z = false;
        if (this.f1734) {
            qb1.m8390().getClass();
            this.f1736.m5158();
            m2617();
            this.f1734 = false;
        }
        if (intent == null) {
            return 3;
        }
        el2 el2Var = this.f1736;
        el2Var.getClass();
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            qb1 m8390 = qb1.m8390();
            Objects.toString(intent);
            m8390.getClass();
            String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
            rr rrVar = el2Var.f5086;
            ((id2) rrVar.f13004).execute(new xq0(el2Var, stringExtra, z, 16));
        } else if (!"ACTION_NOTIFY".equals(action)) {
            if (!"ACTION_CANCEL_WORK".equals(action)) {
                if (!"ACTION_STOP_FOREGROUND".equals(action)) {
                    return 3;
                }
                qb1.m8390().getClass();
                SystemForegroundService systemForegroundService = el2Var.f5090;
                if (systemForegroundService == null) {
                    return 3;
                }
                systemForegroundService.f1734 = true;
                qb1.m8390().getClass();
                systemForegroundService.stopForeground(true);
                systemForegroundService.stopSelf(i3);
                return 3;
            }
            qb1 m83902 = qb1.m8390();
            Objects.toString(intent);
            m83902.getClass();
            String stringExtra2 = intent.getStringExtra("KEY_WORKSPEC_ID");
            if (stringExtra2 == null || TextUtils.isEmpty(stringExtra2)) {
                return 3;
            }
            zc3 zc3Var = el2Var.f5085;
            UUID fromString = UUID.fromString(stringExtra2);
            zc3Var.getClass();
            fromString.getClass();
            hq hqVar = zc3Var.f17251.f6306;
            id2 id2Var = (id2) zc3Var.f17246.f13004;
            id2Var.getClass();
            bd3.m3753(hqVar, "CancelWorkById", id2Var, new jg(2, zc3Var, fromString));
            return 3;
        }
        el2Var.m5160(intent);
        return 3;
    }

    @Override // android.app.Service
    public final void onTimeout(int i2) {
        if (Build.VERSION.SDK_INT < 35) {
            this.f1736.m5159(i2, 2048);
        }
    }

    public final void onTimeout(int i2, int i3) {
        this.f1736.m5159(i2, i3);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2616() {
        t80 t80Var = this.f1733;
        t80Var.getClass();
        t80Var.m9264(c81.ON_CREATE);
        super.onCreate();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2617() {
        this.f1735 = (NotificationManager) getApplicationContext().getSystemService("notification");
        el2 el2Var = new el2(getApplicationContext());
        this.f1736 = el2Var;
        if (el2Var.f5090 != null) {
            qb1.m8390().m8394(el2.f5081, "A callback already exists.");
        } else {
            el2Var.f5090 = this;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m2618() {
        t80 t80Var = this.f1733;
        t80Var.getClass();
        t80Var.m9264(c81.ON_STOP);
        t80Var.m9264(c81.ON_DESTROY);
        super.onDestroy();
    }
}
