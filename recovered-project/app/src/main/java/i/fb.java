package i;

import acr.browser.lightning.view.JSInterface;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.media.MediaPlayer;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.userscript.activities.UserScriptLogActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class fb implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5463;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ long f5464;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f5465;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f5466;

    public /* synthetic */ fb(Object obj, Object obj2, long j, int i2) {
        this.f5463 = i2;
        this.f5466 = obj;
        this.f5465 = obj2;
        this.f5464 = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0208 A[Catch: all -> 0x021c, TryCatch #5 {all -> 0x021c, blocks: (B:117:0x0200, B:119:0x0208, B:121:0x0212, B:122:0x0215), top: B:116:0x0200 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i2;
        Uri parse;
        Ringtone ringtone;
        da0 da0Var;
        int i3 = this.f5463;
        if (i3 == 0) {
            gb gbVar = (gb) this.f5466;
            q80 q80Var = (q80) this.f5465;
            long j = this.f5464;
            ib ibVar = (ib) gbVar.f6062;
            ibVar.m6088();
            ibVar.m6087(q80Var.m8371(ibVar.f7145, false, j, ibVar.f7146));
            return;
        }
        long j2 = 0;
        if (i3 != 1) {
            if (i3 == 2) {
                DownloadService downloadService = (DownloadService) this.f5466;
                v90 v90Var = (v90) this.f5465;
                long j3 = this.f5464;
                AtomicInteger atomicInteger = downloadService.f17658;
                AtomicBoolean atomicBoolean = downloadService.f17645;
                try {
                } catch (Throwable th) {
                    th = th;
                }
                if (!atomicBoolean.get()) {
                    AtomicBoolean atomicBoolean2 = new AtomicBoolean();
                    downloadService.m10655(v90Var, new fb(downloadService, atomicBoolean2, j3, 3));
                    if (atomicBoolean2.get()) {
                        try {
                            da0Var = new da0(j3, downloadService.f17689.get(), SystemClock.elapsedRealtime() + 60000);
                        } catch (Throwable th2) {
                            th = th2;
                            j3 = j3;
                            try {
                                downloadService.m10615("scheduler_end_failed", th);
                            } catch (Throwable unused) {
                            }
                            da0Var = null;
                            atomicInteger.decrementAndGet();
                            if (da0Var == null) {
                            }
                        }
                        atomicInteger.decrementAndGet();
                        if (da0Var == null || downloadService.f17673.get() != j3 || atomicBoolean.get()) {
                            return;
                        }
                        downloadService.f17678.set(da0Var);
                        return;
                    }
                }
                da0Var = null;
                atomicInteger.decrementAndGet();
                if (da0Var == null) {
                    return;
                } else {
                    return;
                }
            }
            Object obj = this.f5466;
            if (i3 == 3) {
                AtomicBoolean atomicBoolean3 = (AtomicBoolean) this.f5465;
                long j4 = this.f5464;
                kr2 kr2Var = DownloadService.f17625;
                atomicBoolean3.set(((DownloadService) obj).m10647(j4, false));
                return;
            }
            if (i3 == 4) {
                ((JSInterface) obj).lambda$onObjectUrlCreated$39((String) this.f5465, this.f5464);
                return;
            }
            if (i3 == 5) {
                ed1 ed1Var = (ed1) obj;
                yq2 yq2Var = (yq2) this.f5465;
                long j5 = this.f5464;
                if (((kr2) ed1Var.f4996).f8549.m6134(yq2Var.f16933.getHash()) == yq2Var && yq2Var.f16928 == j5 && yq2Var.f16930) {
                    ((kr2) ed1Var.f4996).m6600(yq2Var.f16933, j5);
                    return;
                }
                return;
            }
            d13 d13Var = (d13) this.f5465;
            long j6 = this.f5464;
            int i4 = UserScriptLogActivity.f18282;
            SQLiteDatabase writableDatabase = ((k13) obj).getWritableDatabase();
            ArrayList arrayList = new ArrayList();
            String m4186 = d13.m4186(d13Var, j6, arrayList);
            String str = "userscript_logs";
            if (d13Var.f4007 == null) {
                writableDatabase.delete("userscript_logs", m4186, (String[]) arrayList.toArray(new String[0]));
                return;
            }
            writableDatabase.beginTransaction();
            while (j2 < j6) {
                try {
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    arrayList2.add(String.valueOf(j2));
                    ArrayList arrayList3 = new ArrayList();
                    String str2 = str;
                    Cursor query = writableDatabase.query("userscript_logs", new String[]{"id", "substr(message,1,2000)", "substr(url,1,1000)"}, m4186 + " AND id>?", (String[]) arrayList2.toArray(new String[0]), null, null, "id ASC", "450");
                    int i5 = 0;
                    while (query.moveToNext()) {
                        try {
                            i5++;
                            j2 = query.getLong(0);
                            if (d13.m4187(d13Var, query.getString(1), query.getString(2))) {
                                arrayList3.add(String.valueOf(j2));
                            }
                        } finally {
                        }
                    }
                    query.close();
                    if (!arrayList3.isEmpty()) {
                        writableDatabase.delete(str2, "id IN (" + TextUtils.join(",", Collections.nCopies(arrayList3.size(), "?")) + ")", (String[]) arrayList3.toArray(new String[0]));
                    }
                    if (i5 < 450) {
                        break;
                    } else {
                        str = str2;
                    }
                } finally {
                    writableDatabase.endTransaction();
                }
            }
            writableDatabase.setTransactionSuccessful();
            return;
        }
        Context context = (Context) this.f5466;
        String str3 = (String) this.f5465;
        long j7 = this.f5464;
        AtomicLong atomicLong = DownloadService.f17634;
        try {
            if (!d43.m4749(str3) && (ringtone = RingtoneManager.getRingtone(context, (parse = Uri.parse(str3)))) != null) {
                ringtone.play();
                if (ringtone.isPlaying()) {
                    MediaPlayer mediaPlayer = new MediaPlayer();
                    mediaPlayer.setDataSource(context, parse);
                    mediaPlayer.prepare();
                    i2 = mediaPlayer.getDuration();
                    mediaPlayer.release();
                    long elapsedRealtime = SystemClock.elapsedRealtime() + i2;
                    if (i2 > 0) {
                        AtomicLong atomicLong2 = DownloadService.f17635;
                        if (elapsedRealtime > atomicLong2.get()) {
                            atomicLong2.set(elapsedRealtime);
                        }
                    }
                    d43.m4535(context, j7);
                    return;
                }
            }
            long elapsedRealtime2 = SystemClock.elapsedRealtime() + i2;
            if (i2 > 0) {
            }
            d43.m4535(context, j7);
            return;
        } finally {
            atomicLong.set(0L);
        }
        i2 = -1;
    }
}
