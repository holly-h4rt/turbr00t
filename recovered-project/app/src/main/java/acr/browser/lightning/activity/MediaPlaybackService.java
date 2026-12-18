package acr.browser.lightning.activity;

import acr.browser.lightning.app.IDMContextWrapper;
import acr.browser.lightning.view.BookmarksWriter;
import android.R;
import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.media.session.MediaSession;
import android.os.IBinder;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import i.d43;
import i.kq1;
import i.lq1;
import i.t8;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class MediaPlaybackService extends Service {
    private static final String ACTION_MEDIA_CLOSE = "acr.browser.lightning.action.MEDIA_CLOSE";
    private static final String ACTION_MEDIA_NEXT = "acr.browser.lightning.action.MEDIA_NEXT";
    private static final String ACTION_MEDIA_PAUSE = "acr.browser.lightning.action.MEDIA_PAUSE";
    private static final String ACTION_MEDIA_PLAY = "acr.browser.lightning.action.MEDIA_PLAY";
    private static final String ACTION_MEDIA_PREVIOUS = "acr.browser.lightning.action.MEDIA_PREVIOUS";
    public static final String ACTION_START_PAUSED = "acr.browser.lightning.service.START_PAUSED";
    public static final String ACTION_START_PLAYING = "acr.browser.lightning.service.START_PLAYING";
    public static final String ACTION_STOP = "acr.browser.lightning.service.STOP";
    private static final String CHANNEL_ID = "media_playback_channel";
    public static final String EXTRA_LAUNCH_ACTIVITY_CLASS_NAME = "acr.browser.lightning.service.extra.LAUNCH_ACTIVITY_CLASS_NAME";
    static final int NOTIFICATION_ID = 9;
    private static final String TAG = "MediaPlaybackService";

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Intent buildLaunchActivityIntent(String str) {
        Class<?> cls;
        Intent intent;
        if (!TextUtils.isEmpty(str)) {
            try {
                cls = Class.forName(str);
            } catch (Throwable unused) {
            }
            if (Activity.class.isAssignableFrom(cls)) {
                intent = new Intent(this, cls.asSubclass(Activity.class));
                if (intent == null) {
                    try {
                        intent = getPackageManager().getLaunchIntentForPackage(getPackageName());
                    } catch (Throwable unused2) {
                    }
                }
                if (intent == null) {
                    intent = new Intent(this, (Class<?>) MainActivity.class);
                }
                intent.setAction("android.intent.action.MAIN");
                intent.addCategory("android.intent.category.LAUNCHER");
                intent.addFlags(805437440);
                intent.putExtra("reordered", true);
                return intent;
            }
        }
        intent = null;
        if (intent == null) {
        }
        if (intent == null) {
        }
        intent.setAction("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.addFlags(805437440);
        intent.putExtra("reordered", true);
        return intent;
    }

    private Notification buildNotification(String str, String str2, MediaSession.Token token, boolean z, String str3, int i2) {
        Intent buildLaunchActivityIntent = buildLaunchActivityIntent(str3);
        HashMap hashMap = d43.O;
        PendingIntent activity = PendingIntent.getActivity(this, 0, buildLaunchActivityIntent, 201326592);
        PendingIntent broadcast = PendingIntent.getBroadcast(this, 1, new Intent(ACTION_MEDIA_PREVIOUS).setPackage(getPackageName()), 201326592);
        PendingIntent broadcast2 = PendingIntent.getBroadcast(this, 2, new Intent(ACTION_MEDIA_PLAY).setPackage(getPackageName()), 201326592);
        PendingIntent broadcast3 = PendingIntent.getBroadcast(this, 3, new Intent(ACTION_MEDIA_PAUSE).setPackage(getPackageName()), 201326592);
        PendingIntent broadcast4 = PendingIntent.getBroadcast(this, 4, new Intent(ACTION_MEDIA_NEXT).setPackage(getPackageName()), 201326592);
        PendingIntent broadcast5 = PendingIntent.getBroadcast(this, 5, new Intent(ACTION_MEDIA_CLOSE).setPackage(getPackageName()), 201326592);
        kq1 kq1Var = new kq1(this, CHANNEL_ID);
        kq1Var.f8519 = kq1.m6569(str);
        kq1Var.f8520 = kq1.m6569(str2);
        int i3 = t8.f13849[t8.m9240(i2) ? i2 : 0];
        Notification notification = kq1Var.f8530;
        notification.icon = i3;
        kq1Var.f8524 = activity;
        notification.deleteIntent = broadcast5;
        kq1Var.m6574(2, true);
        kq1Var.m6574(8, true);
        kq1Var.f8523 = -1;
        kq1Var.f8517 = "transport";
        kq1Var.f8512 = 1;
        kq1Var.f8515 = false;
        ArrayList arrayList = new ArrayList();
        kq1Var.m6577(R.drawable.ic_media_previous, getString(com.turbr00t.idm.R.string.previous), broadcast);
        arrayList.add(0);
        if (z) {
            kq1Var.m6577(R.drawable.ic_media_pause, getString(com.turbr00t.idm.R.string.pause), broadcast3);
        } else {
            kq1Var.m6577(R.drawable.ic_media_play, getString(com.turbr00t.idm.R.string.play), broadcast2);
        }
        arrayList.add(1);
        kq1Var.m6577(R.drawable.ic_media_next, getString(com.turbr00t.idm.R.string.next), broadcast4);
        arrayList.add(2);
        kq1Var.m6577(R.drawable.ic_menu_close_clear_cancel, getString(com.turbr00t.idm.R.string.close), broadcast5);
        if (arrayList.size() < 3) {
            arrayList.add(3);
        }
        int[] iArr = new int[arrayList.size()];
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            iArr[i4] = ((Integer) arrayList.get(i4)).intValue();
        }
        if (token != null) {
            MediaSessionCompat.Token fromToken = MediaSessionCompat.Token.fromToken(token);
            lq1 lq1Var = new lq1();
            lq1Var.f9094 = fromToken;
            lq1Var.f9093 = iArr;
            kq1Var.m6573(lq1Var);
        } else {
            lq1 lq1Var2 = new lq1();
            lq1Var2.f9093 = iArr;
            kq1Var.m6573(lq1Var2);
        }
        return kq1Var.m6578();
    }

    private void createNotificationChannel() {
        NotificationChannel notificationChannel = new NotificationChannel(CHANNEL_ID, getString(com.turbr00t.idm.R.string.media_playback_channel_name), 2);
        notificationChannel.setDescription(getString(com.turbr00t.idm.R.string.media_playback_channel_description));
        notificationChannel.setShowBadge(false);
        NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
        if (notificationManager != null) {
            notificationManager.createNotificationChannel(notificationChannel);
        }
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(IDMContextWrapper.wrapWithStoredAppLanguage(context));
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        createNotificationChannel();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        try {
            stopForeground(true);
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i2, int i3) {
        String str;
        int i4;
        String str2;
        boolean z;
        MediaSession.Token token;
        if (intent == null || !ACTION_STOP.equals(intent.getAction())) {
            String string = getString(com.turbr00t.idm.R.string.playing_media);
            if (intent != null) {
                string = intent.getStringExtra(BookmarksWriter.TITLE);
                String stringExtra = intent.getStringExtra("url");
                if (string == null || string.isEmpty()) {
                    string = getString(com.turbr00t.idm.R.string.playing_media);
                }
                String str3 = stringExtra != null ? stringExtra : "";
                MediaSession.Token token2 = (MediaSession.Token) intent.getParcelableExtra("media_session_token");
                boolean equals = true ^ ACTION_START_PAUSED.equals(intent.getAction());
                str = intent.getStringExtra(EXTRA_LAUNCH_ACTIVITY_CLASS_NAME);
                i4 = intent.getIntExtra("app_icon", 0);
                str2 = str3;
                z = equals;
                token = token2;
            } else {
                str = null;
                i4 = 0;
                str2 = "";
                z = true;
                token = null;
            }
            try {
                startForeground(9, buildNotification(string, str2, token, z, str, i4), 2);
            } catch (Exception unused) {
                stopSelf(i3);
            }
        } else {
            stopSelfResult(i3);
        }
        return 2;
    }
}
