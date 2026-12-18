package i;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.support.v4.app.INotificationSideChannel;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qq1 implements Handler.Callback, ServiceConnection {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Handler f12426;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Context f12427;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final HashMap f12428 = new HashMap();

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public HashSet f12425 = new HashSet();

    public qq1(Context context) {
        this.f12427 = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        handlerThread.start();
        this.f12426 = new Handler(handlerThread.getLooper(), this);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        HashSet hashSet;
        int i2 = message.what;
        if (i2 == 0) {
            nq1 nq1Var = (nq1) message.obj;
            String string = Settings.Secure.getString(this.f12427.getContentResolver(), "enabled_notification_listeners");
            synchronized (rq1.f12997) {
                if (string != null) {
                    if (!string.equals(rq1.f12995)) {
                        String[] split = string.split(":", -1);
                        HashSet hashSet2 = new HashSet(split.length);
                        for (String str : split) {
                            ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
                            if (unflattenFromString != null) {
                                hashSet2.add(unflattenFromString.getPackageName());
                            }
                        }
                        rq1.f12993 = hashSet2;
                        rq1.f12995 = string;
                    }
                }
                hashSet = rq1.f12993;
            }
            if (!hashSet.equals(this.f12425)) {
                this.f12425 = hashSet;
                List<ResolveInfo> queryIntentServices = this.f12427.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
                HashSet hashSet3 = new HashSet();
                for (ResolveInfo resolveInfo : queryIntentServices) {
                    if (hashSet.contains(resolveInfo.serviceInfo.packageName)) {
                        ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                        ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                        if (resolveInfo.serviceInfo.permission != null) {
                            componentName.toString();
                        } else {
                            hashSet3.add(componentName);
                        }
                    }
                }
                Iterator it = hashSet3.iterator();
                while (it.hasNext()) {
                    ComponentName componentName2 = (ComponentName) it.next();
                    if (!this.f12428.containsKey(componentName2)) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Objects.toString(componentName2);
                        }
                        this.f12428.put(componentName2, new pq1(componentName2));
                    }
                }
                Iterator it2 = this.f12428.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (!hashSet3.contains(entry.getKey())) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Objects.toString(entry.getKey());
                        }
                        pq1 pq1Var = (pq1) entry.getValue();
                        if (pq1Var.f11791) {
                            this.f12427.unbindService(this);
                            pq1Var.f11791 = false;
                        }
                        pq1Var.f11793 = null;
                        it2.remove();
                    }
                }
            }
            for (pq1 pq1Var2 : this.f12428.values()) {
                pq1Var2.f11790.add(nq1Var);
                m8689(pq1Var2);
            }
        } else if (i2 == 1) {
            oq1 oq1Var = (oq1) message.obj;
            ComponentName componentName3 = oq1Var.f10864;
            IBinder iBinder = oq1Var.f10863;
            pq1 pq1Var3 = (pq1) this.f12428.get(componentName3);
            if (pq1Var3 != null) {
                pq1Var3.f11793 = INotificationSideChannel.Stub.asInterface(iBinder);
                pq1Var3.f11789 = 0;
                m8689(pq1Var3);
            }
        } else if (i2 == 2) {
            pq1 pq1Var4 = (pq1) this.f12428.get((ComponentName) message.obj);
            if (pq1Var4 != null) {
                if (pq1Var4.f11791) {
                    this.f12427.unbindService(this);
                    pq1Var4.f11791 = false;
                }
                pq1Var4.f11793 = null;
            }
        } else {
            if (i2 != 3) {
                return false;
            }
            pq1 pq1Var5 = (pq1) this.f12428.get((ComponentName) message.obj);
            if (pq1Var5 != null) {
                m8689(pq1Var5);
            }
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Objects.toString(componentName);
        }
        this.f12426.obtainMessage(1, new oq1(componentName, iBinder)).sendToTarget();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Objects.toString(componentName);
        }
        this.f12426.obtainMessage(2, componentName).sendToTarget();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m8688(pq1 pq1Var) {
        ComponentName componentName = pq1Var.f11792;
        ArrayDeque arrayDeque = pq1Var.f11790;
        Handler handler = this.f12426;
        if (handler.hasMessages(3, componentName)) {
            return;
        }
        int i2 = pq1Var.f11789 + 1;
        pq1Var.f11789 = i2;
        if (i2 <= 6) {
            handler.sendMessageDelayed(handler.obtainMessage(3, componentName), (1 << r3) * 1000);
            return;
        }
        arrayDeque.size();
        Objects.toString(componentName);
        arrayDeque.clear();
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006e, code lost:
    
        if (android.util.Log.isLoggable("NotifManCompat", 3) == false) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m8689(pq1 pq1Var) {
        boolean z;
        ArrayDeque arrayDeque = pq1Var.f11790;
        ComponentName componentName = pq1Var.f11792;
        if (Log.isLoggable("NotifManCompat", 3)) {
            Objects.toString(componentName);
            arrayDeque.size();
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (pq1Var.f11791) {
            z = true;
        } else {
            Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
            Context context = this.f12427;
            boolean bindService = context.bindService(component, this, 33);
            pq1Var.f11791 = bindService;
            if (bindService) {
                pq1Var.f11789 = 0;
            } else {
                Objects.toString(componentName);
                context.unbindService(this);
            }
            z = pq1Var.f11791;
        }
        if (z && pq1Var.f11793 != null) {
            while (true) {
                nq1 nq1Var = (nq1) arrayDeque.peek();
                if (nq1Var == null) {
                    break;
                }
                try {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        nq1Var.toString();
                    }
                    pq1Var.f11793.notify(nq1Var.f10345, nq1Var.f10344, nq1Var.f10346, nq1Var.f10343);
                    arrayDeque.remove();
                } catch (DeadObjectException unused) {
                } catch (RemoteException unused2) {
                    Objects.toString(componentName);
                    if (arrayDeque.isEmpty()) {
                    }
                    m8688(pq1Var);
                }
            }
            if (arrayDeque.isEmpty()) {
                return;
            }
        }
        m8688(pq1Var);
    }
}
