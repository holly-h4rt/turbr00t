package com.google.android.gms.cloudmessaging;

import android.app.BroadcastOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.Constants;
import i.df2;
import i.zw1;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class Rpc {
    private static int zza;
    private static PendingIntent zzb;
    private static final Executor zzc = zzaf.zza;
    private static final Pattern zzk = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");
    private final Context zze;
    private final zzw zzf;
    private final ScheduledExecutorService zzg;
    private Messenger zzi;
    private zzd zzj;
    private final df2 zzd = new df2(0);
    private final Messenger zzh = new Messenger(new zzy(this, Looper.getMainLooper()));

    public Rpc(Context context) {
        this.zze = context;
        this.zzf = new zzw(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new NamedThreadFactory("fcm-rpc-timeout-executor"));
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.zzg = scheduledThreadPoolExecutor;
    }

    public static /* synthetic */ Task zzc(Bundle bundle) {
        if (zzg(bundle)) {
            bundle = null;
        }
        return Tasks.forResult(bundle);
    }

    private static synchronized void zze(Context context, Intent intent) {
        synchronized (Rpc.class) {
            PendingIntent pendingIntent = zzb;
            if (pendingIntent == null) {
                Intent intent2 = new Intent();
                intent2.setPackage("com.google.example.invalidpackage");
                pendingIntent = com.google.android.gms.internal.cloudmessaging.zzr.zza(context, 0, intent2, com.google.android.gms.internal.cloudmessaging.zzr.zza);
                zzb = pendingIntent;
            }
            intent.putExtra("app", pendingIntent);
        }
    }

    private final void zzf(String str, Bundle bundle) {
        df2 df2Var = this.zzd;
        synchronized (df2Var) {
            TaskCompletionSource taskCompletionSource = (TaskCompletionSource) df2Var.remove(str);
            if (taskCompletionSource == null) {
                new StringBuilder(String.valueOf(str).length() + 21);
            } else {
                taskCompletionSource.setResult(bundle);
            }
        }
    }

    private static boolean zzg(Bundle bundle) {
        return bundle != null && bundle.containsKey("google.messenger");
    }

    private static synchronized String zzh() {
        String num;
        synchronized (Rpc.class) {
            int i2 = zza;
            zza = i2 + 1;
            num = Integer.toString(i2);
        }
        return num;
    }

    private final Task zzi(Bundle bundle) {
        final String zzh = zzh();
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        df2 df2Var = this.zzd;
        synchronized (df2Var) {
            df2Var.put(zzh, taskCompletionSource);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        intent.setAction(this.zzf.zza() == 2 ? "com.google.iid.TOKEN_REQUEST" : "com.google.android.c2dm.intent.REGISTER");
        intent.putExtras(bundle);
        zze(this.zze, intent);
        intent.putExtra("kid", zw1.m10438(new StringBuilder(String.valueOf(zzh).length() + 5), "|ID|", zzh, "|"));
        if (Log.isLoggable("Rpc", 3)) {
            "Sending ".concat(String.valueOf(intent.getExtras()));
        }
        intent.putExtra("google.messenger", this.zzh);
        if (this.zzi != null || this.zzj != null) {
            Message obtain = Message.obtain();
            obtain.obj = intent;
            try {
                Messenger messenger = this.zzi;
                if (messenger == null) {
                    messenger = this.zzj.zza;
                }
                messenger.send(obtain);
            } catch (RemoteException unused) {
            }
            final ScheduledFuture<?> schedule = this.zzg.schedule(new Runnable() { // from class: com.google.android.gms.cloudmessaging.zzaa
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    TaskCompletionSource.this.trySetException(new IOException("TIMEOUT"));
                }
            }, 30L, TimeUnit.SECONDS);
            taskCompletionSource.getTask().addOnCompleteListener(zzc, new OnCompleteListener() { // from class: com.google.android.gms.cloudmessaging.zzab
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final /* synthetic */ void onComplete(Task task) {
                    Rpc.this.zzb(zzh, schedule, task);
                }
            });
            return taskCompletionSource.getTask();
        }
        int zza2 = this.zzf.zza();
        Context context = this.zze;
        if (zza2 != 2) {
            context.startService(intent);
        } else if (Build.VERSION.SDK_INT < 34) {
            context.sendBroadcast(intent);
        } else {
            context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
        }
        final ScheduledFuture schedule2 = this.zzg.schedule(new Runnable() { // from class: com.google.android.gms.cloudmessaging.zzaa
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                TaskCompletionSource.this.trySetException(new IOException("TIMEOUT"));
            }
        }, 30L, TimeUnit.SECONDS);
        taskCompletionSource.getTask().addOnCompleteListener(zzc, new OnCompleteListener() { // from class: com.google.android.gms.cloudmessaging.zzab
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final /* synthetic */ void onComplete(Task task) {
                Rpc.this.zzb(zzh, schedule2, task);
            }
        });
        return taskCompletionSource.getTask();
    }

    public Task<CloudMessage> getProxiedNotificationData() {
        return this.zzf.zzb() >= 241100000 ? zzv.zza(this.zze).zzc(5, Bundle.EMPTY).continueWith(zzc, zzac.zza) : Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
    }

    public Task<Void> messageHandled(CloudMessage cloudMessage) {
        if (this.zzf.zzb() < 233700000) {
            return Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        Bundle bundle = new Bundle();
        bundle.putString(Constants.MessagePayloadKeys.MSGID, cloudMessage.getMessageId());
        Integer zza2 = cloudMessage.zza();
        if (zza2 != null) {
            bundle.putInt(Constants.MessagePayloadKeys.PRODUCT_ID, zza2.intValue());
        }
        return zzv.zza(this.zze).zzb(3, bundle);
    }

    public Task<Bundle> send(final Bundle bundle) {
        zzw zzwVar = this.zzf;
        return zzwVar.zzb() < 12000000 ? zzwVar.zza() != 0 ? zzi(bundle).continueWithTask(zzc, new Continuation() { // from class: com.google.android.gms.cloudmessaging.zzz
            @Override // com.google.android.gms.tasks.Continuation
            public final /* synthetic */ Object then(Task task) {
                return Rpc.this.zza(bundle, task);
            }
        }) : Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE")) : zzv.zza(this.zze).zzc(1, bundle).continueWith(zzc, zzae.zza);
    }

    public Task<Void> setRetainProxiedNotifications(boolean z) {
        if (this.zzf.zzb() < 241100000) {
            return Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("proxy_retention", z);
        return zzv.zza(this.zze).zzb(4, bundle);
    }

    public final /* synthetic */ Task zza(Bundle bundle, Task task) {
        return (task.isSuccessful() && zzg((Bundle) task.getResult())) ? zzi(bundle).onSuccessTask(zzc, zzad.zza) : task;
    }

    public final /* synthetic */ void zzb(String str, ScheduledFuture scheduledFuture, Task task) {
        df2 df2Var = this.zzd;
        synchronized (df2Var) {
            df2Var.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    public final void zzd(Message message) {
        String group;
        Bundle extras;
        String str;
        String valueOf;
        String str2;
        if (message != null) {
            Object obj = message.obj;
            if (obj instanceof Intent) {
                Intent intent = (Intent) obj;
                intent.setExtrasClassLoader(new zzc());
                if (intent.hasExtra("google.messenger")) {
                    Parcelable parcelableExtra = intent.getParcelableExtra("google.messenger");
                    if (parcelableExtra instanceof zzd) {
                        this.zzj = (zzd) parcelableExtra;
                    }
                    if (parcelableExtra instanceof Messenger) {
                        this.zzi = (Messenger) parcelableExtra;
                    }
                }
                Intent intent2 = (Intent) message.obj;
                String action = intent2.getAction();
                if (Objects.equals(action, "com.google.android.c2dm.intent.REGISTRATION")) {
                    String stringExtra = intent2.getStringExtra("registration_id");
                    if (stringExtra == null) {
                        stringExtra = intent2.getStringExtra("unregistered");
                    }
                    if (stringExtra != null) {
                        Matcher matcher = zzk.matcher(stringExtra);
                        if (!matcher.matches()) {
                            if (Log.isLoggable("Rpc", 3)) {
                                str = "Unexpected response string: ";
                                str.concat(stringExtra);
                                return;
                            }
                            return;
                        }
                        group = matcher.group(1);
                        String group2 = matcher.group(2);
                        if (group != null) {
                            extras = intent2.getExtras();
                            extras.putString("registration_id", group2);
                            zzf(group, extras);
                            return;
                        }
                        return;
                    }
                    stringExtra = intent2.getStringExtra(Constants.IPC_BUNDLE_KEY_SEND_ERROR);
                    if (stringExtra != null) {
                        if (Log.isLoggable("Rpc", 3)) {
                            "Received InstanceID error ".concat(stringExtra);
                        }
                        if (!stringExtra.startsWith("|")) {
                            df2 df2Var = this.zzd;
                            synchronized (df2Var) {
                                for (int i2 = 0; i2 < df2Var.f4431; i2++) {
                                    zzf((String) df2Var.m4823(i2), intent2.getExtras());
                                }
                            }
                            return;
                        }
                        String[] split = stringExtra.split("\\|");
                        if (split.length <= 2 || !Objects.equals(split[1], "ID")) {
                            str = "Unexpected structured response ";
                            str.concat(stringExtra);
                            return;
                        }
                        group = split[2];
                        String str3 = split[3];
                        if (str3.startsWith(":")) {
                            str3 = str3.substring(1);
                        }
                        extras = intent2.putExtra(Constants.IPC_BUNDLE_KEY_SEND_ERROR, str3).getExtras();
                        zzf(group, extras);
                        return;
                    }
                    valueOf = String.valueOf(intent2.getExtras());
                    str2 = "Unexpected response, no error or registration id ";
                } else {
                    if (!Log.isLoggable("Rpc", 3)) {
                        return;
                    }
                    valueOf = String.valueOf(action);
                    str2 = "Unexpected response action: ";
                }
                str2.concat(valueOf);
            }
        }
    }
}
