package acr.browser.lightning.utils;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.VpnService;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.ResultReceiver;
import android.text.TextUtils;
import com.turbr00t.idm.R;
import i.d43;
import i.n9;
import i.r93;
import i.rz0;
import i.t01;
import i.tz0;
import i.vw0;
import idm.internet.download.manager.IDMVpnService;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class VpnHelper {
    private static VpnHelper INSTANCE;
    private boolean bound;
    private final ServiceConnection serviceConnection = new ServiceConnection() { // from class: acr.browser.lightning.utils.VpnHelper.1
        public AnonymousClass1() {
        }

        /* JADX WARN: Type inference failed for: r2v4, types: [i.s01, java.lang.Object] */
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            t01 t01Var;
            try {
                VpnHelper vpnHelper = VpnHelper.this;
                int i2 = tz0.f14314;
                if (iBinder == null) {
                    t01Var = null;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("i.t01");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof t01)) {
                        ?? obj = new Object();
                        obj.f13258 = iBinder;
                        t01Var = obj;
                    } else {
                        t01Var = (t01) queryLocalInterface;
                    }
                }
                vpnHelper.vpnServiceInstance = t01Var;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            VpnHelper.this.vpnServiceInstance = null;
        }
    };
    private t01 vpnServiceInstance;

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.utils.VpnHelper$1 */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 implements ServiceConnection {
        public AnonymousClass1() {
        }

        /* JADX WARN: Type inference failed for: r2v4, types: [i.s01, java.lang.Object] */
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            t01 t01Var;
            try {
                VpnHelper vpnHelper = VpnHelper.this;
                int i2 = tz0.f14314;
                if (iBinder == null) {
                    t01Var = null;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("i.t01");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof t01)) {
                        ?? obj = new Object();
                        obj.f13258 = iBinder;
                        t01Var = obj;
                    } else {
                        t01Var = (t01) queryLocalInterface;
                    }
                }
                vpnHelper.vpnServiceInstance = t01Var;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            VpnHelper.this.vpnServiceInstance = null;
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.utils.VpnHelper$2 */
    /* loaded from: classes3.dex */
    public class AnonymousClass2 extends ResultReceiver {
        final /* synthetic */ n9 val$callback;
        final /* synthetic */ boolean val$stopping;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Handler handler, boolean z, n9 n9Var) {
            super(handler);
            r3 = z;
            r4 = n9Var;
        }

        @Override // android.os.ResultReceiver
        public void onReceiveResult(int i2, Bundle bundle) {
            String string = bundle != null ? bundle.getString("vpnError") : null;
            if (i2 != 0 && TextUtils.isEmpty(string)) {
                string = d43.f4112.getString(R.string.unable_to_connect_custom_dns_service);
            }
            if (r3 || i2 != 0) {
                VpnHelper.this.unbindService();
            }
            n9 n9Var = r4;
            if (n9Var != null) {
                n9Var.mo1159(string);
            }
        }
    }

    private VpnHelper() {
        if (this.vpnServiceInstance == null && rz0.m9006(d43.f4112)) {
            bindService(null, null);
        }
    }

    private void bindService(String str, n9 n9Var) {
        Context context = d43.f4112;
        Intent intent = new Intent(context, (Class<?>) IDMVpnService.class);
        try {
            if (!TextUtils.isEmpty(str)) {
                intent.setAction(str).putExtra("extra_custom_dns_info", d43.m4567(context).m7870()).putExtra("vpnResult", operationResult(n9Var, false));
                rz0.m9082(context, intent);
            }
            try {
                if (this.bound) {
                    return;
                }
                this.bound = context.bindService(intent, this.serviceConnection, 0);
            } catch (SecurityException unused) {
            }
        } catch (Exception e) {
            if (n9Var != null) {
                n9Var.mo1159(d43.m4429(e.getMessage(), e.toString()));
            }
        }
    }

    public static VpnHelper getInstance() {
        VpnHelper vpnHelper = INSTANCE;
        if (vpnHelper == null) {
            synchronized (VpnHelper.class) {
                vpnHelper = INSTANCE;
                if (vpnHelper == null) {
                    vpnHelper = new VpnHelper();
                    INSTANCE = vpnHelper;
                }
            }
        }
        return vpnHelper;
    }

    public /* synthetic */ boolean lambda$restartVpn$0(vw0 vw0Var, n9 n9Var, Activity activity, int i2, int i3, Intent intent) {
        if (i2 != 160) {
            return false;
        }
        try {
            vw0Var.setActivityResultListener(null);
            if (i3 == -1) {
                bindService("com.turbr00t.idm.action.VPN_RESTART", n9Var);
            } else if (n9Var != null) {
                n9Var.mo1159(activity.getString(R.string.x_permission_denied, "VPN"));
            }
        } catch (Throwable th) {
            if (n9Var != null) {
                n9Var.mo1159(d43.m4429(th.getMessage(), th.toString()));
            }
        }
        return true;
    }

    public /* synthetic */ boolean lambda$startVpn$1(vw0 vw0Var, n9 n9Var, Activity activity, int i2, int i3, Intent intent) {
        if (i2 != 160) {
            return false;
        }
        try {
            vw0Var.setActivityResultListener(null);
            if (i3 == -1) {
                bindService("com.turbr00t.idm.action.VPN_CONNECT", n9Var);
            } else if (n9Var != null) {
                n9Var.mo1159(activity.getString(R.string.x_permission_denied, "VPN"));
            }
        } catch (Throwable th) {
            if (n9Var != null) {
                n9Var.mo1159(d43.m4429(th.getMessage(), th.toString()));
            }
        }
        return true;
    }

    private ResultReceiver operationResult(n9 n9Var, boolean z) {
        return new ResultReceiver(new Handler(Looper.getMainLooper())) { // from class: acr.browser.lightning.utils.VpnHelper.2
            final /* synthetic */ n9 val$callback;
            final /* synthetic */ boolean val$stopping;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(Handler handler, boolean z2, n9 n9Var2) {
                super(handler);
                r3 = z2;
                r4 = n9Var2;
            }

            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i2, Bundle bundle) {
                String string = bundle != null ? bundle.getString("vpnError") : null;
                if (i2 != 0 && TextUtils.isEmpty(string)) {
                    string = d43.f4112.getString(R.string.unable_to_connect_custom_dns_service);
                }
                if (r3 || i2 != 0) {
                    VpnHelper.this.unbindService();
                }
                n9 n9Var2 = r4;
                if (n9Var2 != null) {
                    n9Var2.mo1159(string);
                }
            }
        };
    }

    public void unbindService() {
        if (this.bound) {
            d43.f4112.unbindService(this.serviceConnection);
            this.bound = false;
        }
        this.vpnServiceInstance = null;
    }

    public boolean isVpnActive(boolean z) {
        t01 t01Var;
        try {
            t01Var = this.vpnServiceInstance;
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (t01Var != null) {
            return t01Var.isRunning();
        }
        if (rz0.m9006(d43.f4112)) {
            if (z) {
                bindService(null, null);
            }
            return d43.m4597(d43.f4112);
        }
        return false;
    }

    public void restartVpn(Activity activity, vw0 vw0Var, n9 n9Var) {
        try {
            t01 t01Var = this.vpnServiceInstance;
            if (t01Var != null) {
                t01Var.mo9092(d43.m4567(d43.f4112).m7870(), operationResult(n9Var, false));
                return;
            }
            Intent prepare = VpnService.prepare(activity);
            if (prepare == null) {
                bindService("com.turbr00t.idm.action.VPN_RESTART", n9Var);
            } else {
                vw0Var.setActivityResultListener(new r93(this, vw0Var, n9Var, activity, 1));
                activity.startActivityForResult(prepare, 160);
            }
        } catch (Throwable th) {
            if (n9Var != null) {
                n9Var.mo1159(d43.m4429(th.getMessage(), th.toString()));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0024, code lost:
    
        if (r10 != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0010, code lost:
    
        if (r10 != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0028, code lost:
    
        r9.mo1159(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0026, code lost:
    
        r0 = "";
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void startVpn(Activity activity, vw0 vw0Var, n9 n9Var, boolean z) {
        String string;
        if (isVpnActive(true)) {
            string = activity.getString(R.string.custom_dns_already_connected);
            if (n9Var == null) {
                if (z) {
                    return;
                }
            }
        }
        if (d43.m4597(activity)) {
            string = activity.getString(R.string.another_vpn_active);
            if (n9Var == null) {
                if (z) {
                    return;
                }
            }
        }
        Intent prepare = VpnService.prepare(activity);
        if (prepare == null) {
            bindService("com.turbr00t.idm.action.VPN_CONNECT", n9Var);
        } else {
            vw0Var.setActivityResultListener(new r93(this, vw0Var, n9Var, activity, 0));
            activity.startActivityForResult(prepare, 160);
        }
    }

    public void stopVpn(Context context, n9 n9Var, boolean z) {
        String m4429;
        boolean m9006 = rz0.m9006(d43.f4112);
        if (isVpnActive(false) || m9006) {
            try {
                t01 t01Var = this.vpnServiceInstance;
                if (t01Var != null) {
                    t01Var.mo9091(operationResult(n9Var, true));
                    return;
                }
                try {
                    rz0.m9082(d43.f4112, new Intent(d43.f4112, (Class<?>) IDMVpnService.class).setAction("com.turbr00t.idm.action.VPN_DISCONNECT").putExtra("vpnResult", operationResult(n9Var, true)));
                    return;
                } catch (Exception e) {
                    if (n9Var == null) {
                        return;
                    } else {
                        m4429 = d43.m4429(e.getMessage(), e.toString());
                    }
                }
            } catch (Throwable th) {
                if (n9Var == null) {
                    return;
                } else {
                    m4429 = d43.m4429(th.getMessage(), th.toString());
                }
            }
        } else if (n9Var == null) {
            return;
        } else {
            m4429 = z ? "" : context.getString(R.string.custom_dns_not_connected);
        }
        n9Var.mo1159(m4429);
    }
}
