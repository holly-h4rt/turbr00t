package com.google.android.gms.cloudmessaging;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.firebase.messaging.Constants;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class zzp implements ServiceConnection {
    int zza;
    final Messenger zzb;
    zzq zzc;
    final Queue zzd;
    final SparseArray zze;
    final /* synthetic */ zzv zzf;

    public /* synthetic */ zzp(zzv zzvVar, byte[] bArr) {
        Objects.requireNonNull(zzvVar);
        this.zzf = zzvVar;
        this.zza = 0;
        this.zzb = new Messenger(new com.google.android.gms.internal.cloudmessaging.zzv(Looper.getMainLooper(), new Handler.Callback() { // from class: com.google.android.gms.cloudmessaging.zzo
            @Override // android.os.Handler.Callback
            public final /* synthetic */ boolean handleMessage(Message message) {
                int i2 = message.arg1;
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    new StringBuilder(String.valueOf(i2).length() + 30);
                }
                zzp zzpVar = zzp.this;
                synchronized (zzpVar) {
                    SparseArray sparseArray = zzpVar.zze;
                    zzs zzsVar = (zzs) sparseArray.get(i2);
                    if (zzsVar == null) {
                        new StringBuilder(String.valueOf(i2).length() + 39);
                        return true;
                    }
                    sparseArray.remove(i2);
                    zzpVar.zze();
                    Bundle data = message.getData();
                    if (data.getBoolean("unsupported", false)) {
                        zzsVar.zzd(new zzt(4, "Not supported by GmsCore", null));
                        return true;
                    }
                    zzsVar.zzb(data);
                    return true;
                }
            }
        }));
        this.zzd = new ArrayDeque();
        this.zze = new SparseArray();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        zzv zzvVar = this.zzf;
        zzvVar.zze().execute(new Runnable() { // from class: com.google.android.gms.cloudmessaging.zzk
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                String message;
                IBinder iBinder2 = iBinder;
                zzp zzpVar = zzp.this;
                synchronized (zzpVar) {
                    if (iBinder2 == null) {
                        message = "Null service connection";
                    } else {
                        try {
                            zzpVar.zzc = new zzq(iBinder2);
                            zzpVar.zza = 2;
                            zzpVar.zzb();
                        } catch (RemoteException e) {
                            message = e.getMessage();
                        }
                    }
                    zzpVar.zzc(0, message);
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        zzv zzvVar = this.zzf;
        zzvVar.zze().execute(new Runnable() { // from class: com.google.android.gms.cloudmessaging.zzm
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzp.this.zzc(2, "Service disconnected");
            }
        });
    }

    public final synchronized boolean zza(zzs zzsVar) {
        int i2 = this.zza;
        if (i2 == 0) {
            this.zzd.add(zzsVar);
            Preconditions.checkState(this.zza == 0);
            this.zza = 1;
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            try {
                ConnectionTracker connectionTracker = ConnectionTracker.getInstance();
                zzv zzvVar = this.zzf;
                if (connectionTracker.bindService(zzvVar.zzd(), intent, this, 1)) {
                    zzvVar.zze().schedule(new Runnable() { // from class: com.google.android.gms.cloudmessaging.zzj
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            zzp.this.zzf();
                        }
                    }, 30L, TimeUnit.SECONDS);
                } else {
                    zzc(0, "Unable to bind to service");
                }
            } catch (SecurityException e) {
                zzd(0, "Unable to bind to service", e);
            }
        } else if (i2 == 1) {
            this.zzd.add(zzsVar);
        } else {
            if (i2 != 2) {
                return false;
            }
            this.zzd.add(zzsVar);
            zzb();
        }
        return true;
    }

    public final void zzb() {
        this.zzf.zze().execute(new Runnable() { // from class: com.google.android.gms.cloudmessaging.zzl
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                final zzs zzsVar;
                int i2;
                while (true) {
                    final zzp zzpVar = zzp.this;
                    synchronized (zzpVar) {
                        if (zzpVar.zza != 2) {
                            break;
                        }
                        Queue queue = zzpVar.zzd;
                        if (queue.isEmpty()) {
                            zzpVar.zze();
                            break;
                        }
                        zzsVar = (zzs) queue.poll();
                        SparseArray sparseArray = zzpVar.zze;
                        i2 = zzsVar.zza;
                        sparseArray.put(i2, zzsVar);
                        zzpVar.zzf.zze().schedule(new Runnable() { // from class: com.google.android.gms.cloudmessaging.zzn
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                zzp.this.zzg(zzsVar.zza);
                            }
                        }, 30L, TimeUnit.SECONDS);
                    }
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        "Sending ".concat(String.valueOf(zzsVar));
                    }
                    zzv zzvVar = zzpVar.zzf;
                    Messenger messenger = zzpVar.zzb;
                    int i3 = zzsVar.zzc;
                    Message obtain = Message.obtain();
                    obtain.what = i3;
                    obtain.arg1 = i2;
                    obtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", zzsVar.zza());
                    bundle.putString("pkg", zzvVar.zzd().getPackageName());
                    bundle.putBundle(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, zzsVar.zzd);
                    obtain.setData(bundle);
                    try {
                        zzpVar.zzc.zza(obtain);
                    } catch (RemoteException e) {
                        zzpVar.zzc(2, e.getMessage());
                    }
                }
            }
        });
    }

    public final synchronized void zzc(int i2, String str) {
        zzd(i2, str, null);
    }

    public final synchronized void zzd(int i2, String str, Throwable th) {
        SparseArray sparseArray;
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            "Disconnected: ".concat(String.valueOf(str));
        }
        int i3 = this.zza;
        if (i3 == 0) {
            throw new IllegalStateException();
        }
        if (i3 == 1 || i3 == 2) {
            this.zza = 4;
            ConnectionTracker.getInstance().unbindService(this.zzf.zzd(), this);
            zzt zztVar = new zzt(i2, str, th);
            Queue queue = this.zzd;
            Iterator it = queue.iterator();
            while (it.hasNext()) {
                ((zzs) it.next()).zzd(zztVar);
            }
            queue.clear();
            int i4 = 0;
            while (true) {
                sparseArray = this.zze;
                if (i4 >= sparseArray.size()) {
                    break;
                }
                ((zzs) sparseArray.valueAt(i4)).zzd(zztVar);
                i4++;
            }
            sparseArray.clear();
        } else if (i3 == 3) {
            this.zza = 4;
        }
    }

    public final synchronized void zze() {
        if (this.zza == 2 && this.zzd.isEmpty() && this.zze.size() == 0) {
            this.zza = 3;
            ConnectionTracker.getInstance().unbindService(this.zzf.zzd(), this);
        }
    }

    public final synchronized void zzf() {
        if (this.zza == 1) {
            zzc(1, "Timed out while binding");
        }
    }

    public final synchronized void zzg(int i2) {
        SparseArray sparseArray = this.zze;
        zzs zzsVar = (zzs) sparseArray.get(i2);
        if (zzsVar != null) {
            new StringBuilder(String.valueOf(i2).length() + 20);
            sparseArray.remove(i2);
            zzsVar.zzd(new zzt(3, "Timed out waiting for response", null));
            zze();
        }
    }
}
