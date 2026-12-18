package i;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.util.Resume;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DownloadService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class m90 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ Intent f9485;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ long f9486;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ DownloadService f9487;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ boolean f9488;

    public m90(DownloadService downloadService, Intent intent, long j, boolean z) {
        this.f9487 = downloadService;
        this.f9485 = intent;
        this.f9486 = j;
        this.f9488 = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:304:0x077e, code lost:
    
        if (r11 != null) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:504:0x0f09, code lost:
    
        if (r0 != null) goto L558;
     */
    /* JADX WARN: Code restructure failed: missing block: B:515:0x0cba, code lost:
    
        if (r2 != false) goto L513;
     */
    /* JADX WARN: Code restructure failed: missing block: B:516:0x0dc2, code lost:
    
        idm.internet.download.manager.DownloadService.m10543(r3, r0, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:517:0x0dad, code lost:
    
        r3.m10629(r0, r21.f9485.getBooleanExtra("extra_use_phone_storage", false), r21.f9485.getBooleanExtra("extra_skip_missing_parts", false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:562:0x0dab, code lost:
    
        if (r2 != false) goto L513;
     */
    /* JADX WARN: Code restructure failed: missing block: B:573:0x0dd6, code lost:
    
        if (r4.equals("com.turbr00t.idm:action_resume_force_notification") != false) goto L520;
     */
    /* JADX WARN: Code restructure failed: missing block: B:595:0x0ef7, code lost:
    
        if (r4.equals("com.turbr00t.idm:ACTION_DECRYPT_FILE") != false) goto L553;
     */
    /* JADX WARN: Code restructure failed: missing block: B:597:0x0f05, code lost:
    
        if (r4.equals("com.turbr00t.idm:action_pause_notification") != false) goto L556;
     */
    /* JADX WARN: Code restructure failed: missing block: B:614:0x0b94, code lost:
    
        if (r0 != null) goto L624;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:475:0x0bef. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:633:0x0f32 A[Catch: all -> 0x0f90, TryCatch #18 {all -> 0x0f90, blocks: (B:10:0x0043, B:12:0x004f, B:14:0x005b, B:16:0x0f8a, B:53:0x00df, B:55:0x00eb, B:57:0x00f7, B:631:0x0f26, B:633:0x0f32, B:635:0x0f3e, B:39:0x009f, B:41:0x00ab, B:43:0x00b7, B:647:0x0f66, B:649:0x0f72, B:651:0x0f7e, B:3:0x0006, B:5:0x0021, B:7:0x0025, B:22:0x0069, B:23:0x006e, B:27:0x0078, B:35:0x0083, B:49:0x00c5, B:62:0x0105, B:64:0x0115, B:77:0x0181, B:78:0x0184, B:80:0x0188, B:82:0x0192, B:84:0x01ae, B:86:0x01b8, B:88:0x01c6, B:89:0x01cd, B:104:0x01f6, B:113:0x0216, B:115:0x021e, B:116:0x022e, B:118:0x0237, B:119:0x0437, B:120:0x0240, B:122:0x0249, B:124:0x025f, B:127:0x0274, B:129:0x027a, B:130:0x0294, B:131:0x027f, B:133:0x0285, B:134:0x028a, B:136:0x0290, B:137:0x0299, B:139:0x029f, B:140:0x02b9, B:141:0x02a4, B:143:0x02aa, B:144:0x02af, B:146:0x02b5, B:147:0x02be, B:149:0x02c4, B:150:0x02f9, B:151:0x0314, B:152:0x0349, B:154:0x0351, B:155:0x0363, B:157:0x036b, B:159:0x037e, B:160:0x0399, B:176:0x03cf, B:178:0x03d7, B:179:0x03dc, B:181:0x03e4, B:182:0x03e9, B:184:0x03f1, B:185:0x03f6, B:187:0x03fe, B:188:0x041b, B:190:0x0423, B:191:0x0435, B:192:0x042d, B:194:0x043c, B:196:0x0444, B:197:0x0469, B:199:0x0472, B:200:0x0492, B:202:0x049a, B:205:0x04a8, B:206:0x04c8, B:207:0x0eed, B:208:0x04ac, B:209:0x04d3, B:211:0x04db, B:214:0x04e9, B:215:0x0501, B:216:0x04ed, B:217:0x050c, B:219:0x0514, B:221:0x051e, B:222:0x0543, B:224:0x054b, B:235:0x0590, B:237:0x0598, B:239:0x05a2, B:240:0x05b4, B:241:0x05bb, B:620:0x05c3, B:243:0x05f4, B:245:0x05fc, B:247:0x0608, B:249:0x060e, B:251:0x062e, B:253:0x0636, B:255:0x0640, B:257:0x0648, B:260:0x0656, B:266:0x0688, B:269:0x0699, B:271:0x06a9, B:272:0x06ae, B:274:0x06be, B:277:0x06d1, B:279:0x06fd, B:281:0x0701, B:289:0x0670, B:290:0x0709, B:292:0x0711, B:294:0x0729, B:297:0x0780, B:298:0x078f, B:299:0x0745, B:301:0x074d, B:303:0x0765, B:305:0x079a, B:307:0x07a2, B:309:0x07b8, B:311:0x07be, B:312:0x07cc, B:314:0x07d2, B:316:0x07e2, B:318:0x07ec, B:324:0x07fb, B:325:0x0809, B:327:0x080f, B:329:0x0823, B:331:0x082d, B:337:0x083c, B:339:0x0844, B:341:0x087e, B:343:0x0890, B:344:0x089e, B:346:0x08b8, B:347:0x08c4, B:349:0x08d2, B:351:0x08d8, B:353:0x08e1, B:354:0x08eb, B:356:0x08f1, B:358:0x08ff, B:360:0x0907, B:362:0x090f, B:365:0x0917, B:367:0x091f, B:370:0x0926, B:374:0x0932, B:376:0x09cc, B:378:0x09d4, B:380:0x09ef, B:382:0x0a0a, B:384:0x0a10, B:385:0x0a20, B:410:0x0a84, B:411:0x0a8d, B:413:0x0a93, B:423:0x0aba, B:425:0x0ac0, B:427:0x0aca, B:429:0x0ad0, B:431:0x0ad5, B:433:0x0aef, B:435:0x0afd, B:440:0x0b0b, B:437:0x0b14, B:443:0x0b25, B:451:0x0b2c, B:456:0x0b41, B:457:0x0b44, B:458:0x0b4f, B:468:0x0bbe, B:470:0x0bc8, B:472:0x0bd5, B:473:0x0bda, B:474:0x0be5, B:475:0x0bef, B:477:0x0bf4, B:479:0x0bfc, B:492:0x0c6e, B:493:0x0eda, B:494:0x0ee9, B:495:0x0c79, B:496:0x0c90, B:499:0x0de6, B:500:0x0c9a, B:506:0x0f0d, B:507:0x0f11, B:508:0x0ca4, B:511:0x0cae, B:513:0x0cb4, B:516:0x0dc2, B:517:0x0dad, B:518:0x0ef9, B:519:0x0cbe, B:522:0x0cc8, B:526:0x0cea, B:530:0x0cf6, B:531:0x0d03, B:534:0x0d0d, B:536:0x0d13, B:538:0x0d2c, B:549:0x0d82, B:552:0x0d88, B:553:0x0d8b, B:554:0x0d8c, B:555:0x0d95, B:558:0x0d9f, B:560:0x0da5, B:563:0x0dc7, B:567:0x0dda, B:569:0x0de0, B:571:0x0dfd, B:572:0x0dd0, B:574:0x0e14, B:576:0x0e1c, B:593:0x0ed1, B:594:0x0ef1, B:596:0x0eff, B:622:0x05e5, B:112:0x0e0d, B:629:0x01ab, B:37:0x0086, B:626:0x019a, B:484:0x0c06, B:486:0x0c0c, B:489:0x0c1e, B:490:0x0c45, B:491:0x0c32, B:482:0x0c4e, B:66:0x011c, B:68:0x015e, B:69:0x0165, B:71:0x016b, B:72:0x0172, B:74:0x0178, B:387:0x0a21, B:388:0x0a25, B:390:0x0a2b, B:392:0x0a43, B:396:0x0a49, B:398:0x0a4f, B:402:0x0a57, B:404:0x0a5d, B:405:0x0a6d, B:407:0x0a73, B:409:0x0a83, B:541:0x0d34, B:543:0x0d46, B:545:0x0d5d, B:547:0x0d67, B:548:0x0d6f, B:550:0x0d57, B:581:0x0e26, B:583:0x0e30, B:586:0x0e47, B:587:0x0e65, B:590:0x0e7b, B:591:0x0eae, B:592:0x0e95, B:579:0x0eb2), top: B:2:0x0006, inners: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:639:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ThreadLocal threadLocal;
        AtomicInteger atomicInteger;
        AtomicInteger atomicInteger2;
        ConcurrentHashMap concurrentHashMap;
        yy yyVar;
        ThreadLocal threadLocal2;
        DownloadService downloadService;
        ThreadLocal threadLocal3;
        AtomicInteger atomicInteger3;
        AtomicInteger atomicInteger4;
        ConcurrentHashMap concurrentHashMap2;
        yy yyVar2;
        String stringExtra;
        ConcurrentHashMap concurrentHashMap3;
        ConcurrentHashMap concurrentHashMap4;
        DownloadService downloadService2;
        Intent intent;
        kr2 kr2Var;
        kr2 kr2Var2;
        DownloadService downloadService3;
        kr2 kr2Var3;
        ConcurrentHashMap concurrentHashMap5;
        DownloadService downloadService4;
        int intExtra;
        rq1 rq1Var;
        String str;
        Intent intent2;
        Intent putExtra;
        kr2 kr2Var4;
        kr2 kr2Var5;
        Intent putExtra2;
        String string;
        ConcurrentHashMap concurrentHashMap6;
        AtomicBoolean atomicBoolean;
        AtomicBoolean atomicBoolean2;
        Object obj;
        Object[] objArr;
        ConcurrentHashMap concurrentHashMap7;
        ym ymVar;
        yy yyVar3;
        ConcurrentHashMap concurrentHashMap8;
        String str2;
        String str3;
        DownloadInfo m7707;
        yy yyVar4;
        ConcurrentHashMap concurrentHashMap9;
        AtomicBoolean atomicBoolean3;
        AtomicBoolean atomicBoolean4;
        AtomicBoolean atomicBoolean5;
        ConcurrentHashMap concurrentHashMap10;
        yy yyVar5;
        int m10601;
        kr2 kr2Var6;
        kr2 kr2Var7;
        kr2 kr2Var8;
        yy yyVar6;
        yy yyVar7;
        kr2 kr2Var9;
        AtomicBoolean atomicBoolean6;
        AtomicBoolean atomicBoolean7;
        AtomicBoolean atomicBoolean8;
        DownloadService downloadService5;
        AtomicBoolean atomicBoolean9;
        t80 t80Var;
        DownloadService downloadService6;
        va3 va3Var;
        DownloadService downloadService7;
        va3 va3Var2;
        ThreadLocal threadLocal4;
        AtomicInteger atomicInteger5;
        AtomicInteger atomicInteger6;
        ConcurrentHashMap concurrentHashMap11;
        yy yyVar8;
        ThreadLocal threadLocal5;
        AtomicInteger atomicInteger7;
        AtomicInteger atomicInteger8;
        ConcurrentHashMap concurrentHashMap12;
        yy yyVar9;
        Intent intent3;
        ThreadLocal threadLocal6;
        AtomicInteger atomicInteger9;
        AtomicInteger atomicInteger10;
        ConcurrentHashMap concurrentHashMap13;
        yy yyVar10;
        try {
            try {
                threadLocal2 = this.f9487.f17685;
                threadLocal2.set(DownloadService.m10550(this.f9485, this.f9486));
                if (this.f9487.f17645.get() && (intent3 = this.f9485) != null && "com.turbr00t.idm:action_torrent_apply_change".equals(intent3.getAction())) {
                    threadLocal6 = this.f9487.f17685;
                    threadLocal6.remove();
                    atomicInteger9 = this.f9487.f17658;
                    atomicInteger9.decrementAndGet();
                    atomicInteger10 = this.f9487.f17658;
                    if (atomicInteger10.get() > 0) {
                        return;
                    }
                    concurrentHashMap13 = this.f9487.f17641;
                    if (concurrentHashMap13.size() != 0) {
                        return;
                    }
                    yyVar10 = this.f9487.f17643;
                    if (yyVar10.m10272() != 0) {
                        return;
                    }
                } else {
                    DownloadService downloadService8 = this.f9487;
                    downloadService8.m10619(downloadService8);
                    while (true) {
                        boolean z = d43.f4073.get();
                        downloadService = this.f9487;
                        if (z) {
                            break;
                        }
                        try {
                            synchronized (downloadService) {
                                this.f9487.wait(20L);
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            threadLocal5 = this.f9487.f17685;
                            threadLocal5.remove();
                            atomicInteger7 = this.f9487.f17658;
                            atomicInteger7.decrementAndGet();
                            atomicInteger8 = this.f9487.f17658;
                            if (atomicInteger8.get() > 0) {
                                return;
                            }
                            concurrentHashMap12 = this.f9487.f17641;
                            if (concurrentHashMap12.size() != 0) {
                                return;
                            }
                            yyVar9 = this.f9487.f17643;
                            if (yyVar9.m10272() != 0) {
                                return;
                            }
                        }
                    }
                    boolean z2 = downloadService.f17645.get();
                    DownloadService downloadService9 = this.f9487;
                    if (z2) {
                        threadLocal4 = downloadService9.f17685;
                        threadLocal4.remove();
                        atomicInteger5 = this.f9487.f17658;
                        atomicInteger5.decrementAndGet();
                        atomicInteger6 = this.f9487.f17658;
                        if (atomicInteger6.get() > 0) {
                            return;
                        }
                        concurrentHashMap11 = this.f9487.f17641;
                        if (concurrentHashMap11.size() != 0) {
                            return;
                        }
                        yyVar8 = this.f9487.f17643;
                        if (yyVar8.m10272() != 0) {
                            return;
                        }
                    } else {
                        DownloadService.m10541(downloadService9, this.f9485);
                        if (!this.f9487.f17665.get()) {
                            this.f9487.f17665.set(true);
                            try {
                                DownloadService downloadService10 = this.f9487;
                                d43.m4567(downloadService10.getApplicationContext()).getClass();
                                downloadService10.f17671 = ox0.m7826();
                                DownloadService downloadService11 = this.f9487;
                                d43.m4567(downloadService11.getApplicationContext()).getClass();
                                downloadService11.f17672 = ox0.m7829();
                                DownloadService downloadService12 = this.f9487;
                                d43.m4567(downloadService12.getApplicationContext()).getClass();
                                downloadService12.f17670 = ox0.m7830();
                                if (this.f9487.f17671 != null) {
                                    this.f9487.f17671.process(true);
                                }
                                if (this.f9487.f17672 != null) {
                                    this.f9487.f17672.process(true);
                                }
                                if (this.f9487.f17670 != null) {
                                    this.f9487.f17670.process(true);
                                }
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        }
                        Intent intent4 = this.f9485;
                        if (intent4 != null) {
                            String action = intent4.getAction();
                            if (!d43.m4749(action)) {
                                if (action.equals("com.turbr00t.idm:ACTION_REMOVE_NON_RUNNING_TORRENTS")) {
                                    try {
                                        DownloadService.m10539(this.f9487, (HashMap) this.f9485.getSerializableExtra("extra_uuid_hash_pairs"));
                                    } catch (Throwable th2) {
                                        th2.printStackTrace();
                                    }
                                }
                                if (action.equals("com.turbr00t.idm:action_system_download_complete")) {
                                    long longExtra = this.f9485.getLongExtra("system_download_id", -1L);
                                    if (longExtra >= 0) {
                                        DownloadService.m10507(this.f9487, longExtra);
                                    }
                                } else {
                                    try {
                                        if (action.equals("com.turbr00t.idm:action_delete_file_broad_cast")) {
                                            String stringExtra2 = this.f9485.getStringExtra("extra_file_path");
                                            if (!d43.m4749(stringExtra2)) {
                                                synchronized (this.f9487.f17679) {
                                                    this.f9487.f17679.add(stringExtra2);
                                                }
                                            }
                                        } else {
                                            if (action.equals("com.turbr00t.idm:action_cancel_notification")) {
                                                intExtra = this.f9485.getIntExtra("id", -1);
                                                if (intExtra > 0) {
                                                    rq1Var = new rq1(this.f9487.getApplicationContext());
                                                }
                                                this.f9487.m10643();
                                            } else if (action.equals("com.turbr00t.idm:action_cancel_all_notification")) {
                                                rz0.m9058(this.f9487.getApplicationContext());
                                                this.f9487.m10690(true);
                                            } else {
                                                if (action.equals("com.turbr00t.idm:action_exit_service")) {
                                                    downloadService5 = this.f9487;
                                                    downloadService5.f17656.set(true);
                                                } else if (action.equals("com.turbr00t.idm:action_auto_download")) {
                                                    ArrayList<String> stringArrayListExtra = this.f9485.getStringArrayListExtra("extra_download_uri");
                                                    boolean booleanExtra = this.f9485.getBooleanExtra("secure_uri", false);
                                                    if (stringArrayListExtra.size() == 1) {
                                                        String str4 = stringArrayListExtra.get(0);
                                                        boolean m4754 = d43.m4754(str4);
                                                        if (d43.m4574(str4) == va3.MEGA_FOLDER || m4754) {
                                                            DownloadService downloadService13 = this.f9487;
                                                            downloadService13.O.incrementAndGet();
                                                            new s90(downloadService13, m4754, str4, d43.m4567(downloadService13.getApplicationContext()).f11013, true).execute();
                                                        } else {
                                                            if (d43.m4698(str4)) {
                                                                downloadService7 = this.f9487;
                                                                va3Var2 = va3.TUMBLR;
                                                            } else if (d43.m4675(str4)) {
                                                                downloadService7 = this.f9487;
                                                                va3Var2 = va3.REDDIT;
                                                            } else if (d43.m4205(str4)) {
                                                                downloadService7 = this.f9487;
                                                                va3Var2 = va3.TWITTER;
                                                            } else {
                                                                if (d43.m4684(str4)) {
                                                                    downloadService6 = this.f9487;
                                                                    va3Var = va3.PINTEREST;
                                                                } else if (d43.m4753(str4)) {
                                                                    downloadService6 = this.f9487;
                                                                    va3Var = va3.GOOGLE_APP_IMAGE;
                                                                } else if (d43.m4279(str4)) {
                                                                    downloadService6 = this.f9487;
                                                                    va3Var = va3.TIKTOK;
                                                                } else if (!d43.m4635(str4)) {
                                                                    this.f9487.m10673(stringArrayListExtra, this.f9485.getStringArrayListExtra("extra_title"), this.f9485.getStringExtra("extra_cookies"), this.f9485.getStringExtra("extra_useragent"), this.f9485.getStringExtra("extra_referer"), false, this.f9485.getStringExtra("extra_headers"), booleanExtra, true);
                                                                }
                                                                downloadService6.m10665(str4, va3Var, booleanExtra, true);
                                                            }
                                                            downloadService7.m10666(str4, va3Var2, booleanExtra, true);
                                                        }
                                                    } else {
                                                        this.f9487.m10673(stringArrayListExtra, this.f9485.getStringArrayListExtra("extra_title"), this.f9485.getStringExtra("extra_cookies"), this.f9485.getStringExtra("extra_useragent"), this.f9485.getStringExtra("extra_referer"), false, this.f9485.getStringExtra("extra_headers"), booleanExtra, true);
                                                    }
                                                } else if (action.equals("com.turbr00t.idm:action_main_app_started")) {
                                                    this.f9487.f17666.set(true);
                                                    rz0.m9056(this.f9487.getApplicationContext());
                                                } else {
                                                    if (action.equals("com.turbr00t.idm:action_main_app_stopped")) {
                                                        this.f9487.f17666.set(false);
                                                        HashMap hashMap = (HashMap) this.f9485.getSerializableExtra("items");
                                                        if (hashMap != null) {
                                                            ox0 m4567 = d43.m4567(this.f9487.getApplicationContext());
                                                            Context applicationContext = this.f9487.getApplicationContext();
                                                            m4567.getClass();
                                                            m4567.m7976(applicationContext, new zf(hashMap));
                                                        }
                                                        this.f9487.f17648.f3850 = false;
                                                        synchronized (this.f9487.f17679) {
                                                            Iterator it = this.f9487.f17679.iterator();
                                                            while (it.hasNext()) {
                                                                new lx0((String) it.next()).m7000();
                                                            }
                                                            this.f9487.f17679.clear();
                                                        }
                                                    } else if (action.equals("com.turbr00t.idm:action_refresh_credentials")) {
                                                        d43.m4479(true);
                                                    } else if (action.equals("com.turbr00t.idm:action_refresh_website_limit")) {
                                                        d43.m4685(true);
                                                    } else if (action.equals("com.turbr00t.idm:action_refresh_domain_part_limit")) {
                                                        d43.m4513(true);
                                                    } else if (action.equals("com.turbr00t.idm:action_torrent_enable_ip_filter")) {
                                                        t80Var = this.f9487.f17694;
                                                        t80Var.m9271(this.f9487, d43.m4429(this.f9485.getStringExtra("extra_file_path")));
                                                    } else {
                                                        if (action.equals("com.turbr00t.idm:action_stop_all_notification")) {
                                                            atomicBoolean9 = this.f9487.f17662;
                                                            atomicBoolean9.set(true);
                                                        } else if (!action.equals("com.turbr00t.idm:action_pause_all")) {
                                                            if (action.equals("com.turbr00t.idm:action_resume_all_notification")) {
                                                                new rq1(this.f9487.getApplicationContext()).m8885(1);
                                                                DownloadService downloadService14 = this.f9487;
                                                                downloadService14.m10672(rz0.m8997(downloadService14.getApplicationContext(), -1), this.f9485.getStringArrayListExtra("ids"), false);
                                                            } else {
                                                                DownloadInfo downloadInfo = null;
                                                                downloadInfo = null;
                                                                r11 = null;
                                                                ArrayList arrayList = null;
                                                                String str5 = null;
                                                                String str6 = null;
                                                                ArrayList<DownloadInfo> arrayList2 = null;
                                                                if (action.equals("com.turbr00t.idm:action_start_all")) {
                                                                    atomicBoolean8 = this.f9487.f17646;
                                                                    atomicBoolean8.set(true);
                                                                    DownloadService downloadService15 = this.f9487;
                                                                    downloadService15.m10672(this.f9485.getIntExtra("sort", rz0.m8997(downloadService15.getApplicationContext(), -1)), null, false);
                                                                } else {
                                                                    if (action.equals("com.turbr00t.idm:action_toggle_all")) {
                                                                        boolean m10526 = DownloadService.m10526(this.f9487, this.f9485, this.f9488);
                                                                        DownloadService downloadService16 = this.f9487;
                                                                        if (m10526) {
                                                                            downloadService16.m10647(-1L, true);
                                                                        } else {
                                                                            atomicBoolean7 = downloadService16.f17646;
                                                                            atomicBoolean7.set(true);
                                                                            DownloadService downloadService17 = this.f9487;
                                                                            downloadService17.m10672(this.f9485.getIntExtra("sort", rz0.m8997(downloadService17.getApplicationContext(), -1)), null, false);
                                                                        }
                                                                        downloadService2 = this.f9487;
                                                                        putExtra = new Intent("com.turbr00t.idm:action_tile_update");
                                                                    } else if (action.equals("com.turbr00t.idm:action_toggle_scheduled")) {
                                                                        boolean m105262 = DownloadService.m10526(this.f9487, this.f9485, this.f9488);
                                                                        DownloadService downloadService18 = this.f9487;
                                                                        if (m105262) {
                                                                            downloadService18.m10647(-1L, true);
                                                                        } else {
                                                                            atomicBoolean6 = downloadService18.f17646;
                                                                            atomicBoolean6.set(true);
                                                                            DownloadService.m10533(this.f9487, this.f9485.getIntExtra("sort", -1));
                                                                        }
                                                                        downloadService2 = this.f9487;
                                                                        putExtra = new Intent("com.turbr00t.idm:action_tile_update");
                                                                    } else if (!action.equals("com.turbr00t.idm:action_toggle_smart_download")) {
                                                                        if (action.equals("com.turbr00t.idm:action_remove_queue")) {
                                                                            ArrayList<String> stringArrayListExtra2 = this.f9485.getStringArrayListExtra("extra_download_info_ids");
                                                                            this.f9487.m10608(stringArrayListExtra2);
                                                                            kr2Var8 = this.f9487.f17650;
                                                                            if (kr2Var8 != null) {
                                                                                DownloadService downloadService19 = this.f9487;
                                                                                kr2Var9 = downloadService19.f17650;
                                                                                DownloadService.O(downloadService19, kr2Var9, stringArrayListExtra2);
                                                                            }
                                                                            if (stringArrayListExtra2 == null) {
                                                                                yyVar7 = this.f9487.f17643;
                                                                                yyVar7.m10254();
                                                                            } else {
                                                                                Iterator<String> it2 = stringArrayListExtra2.iterator();
                                                                                while (it2.hasNext()) {
                                                                                    String next = it2.next();
                                                                                    yyVar6 = this.f9487.f17643;
                                                                                    yyVar6.m10255(next);
                                                                                }
                                                                            }
                                                                        } else if (action.equals("com.turbr00t.idm:action_get_state")) {
                                                                            if (this.f9485.hasExtra("app_top")) {
                                                                                ct1 ct1Var = this.f9487.f17648;
                                                                                ct1Var.f3850 = this.f9485.getBooleanExtra("app_top", ct1Var.m4071());
                                                                            }
                                                                            this.f9487.m10652(true, false);
                                                                        } else if (action.equals("run_scheduler")) {
                                                                            try {
                                                                                d43.m4215(this.f9487.getApplicationContext(), d43.m4625(this.f9487.getApplicationContext(), true), true);
                                                                                DownloadService downloadService20 = this.f9487;
                                                                                DownloadService.m10531(downloadService20, d43.m4625(downloadService20.getApplicationContext(), false));
                                                                            } catch (Exception unused2) {
                                                                                DownloadService downloadService21 = this.f9487;
                                                                                DownloadService.m10531(downloadService21, d43.m4625(downloadService21.getApplicationContext(), true));
                                                                            }
                                                                        } else if (action.equals("com.turbr00t.idm:action_overlay_refresh_settings")) {
                                                                            HashMap hashMap2 = (HashMap) this.f9485.getSerializableExtra("items");
                                                                            if (hashMap2 != null && hashMap2.size() > 0) {
                                                                                d43.m4567(this.f9487.getApplicationContext()).m7974(hashMap2);
                                                                                ct1 ct1Var2 = this.f9487.f17648;
                                                                                ct1Var2.getClass();
                                                                                ct1Var2.f3846.post(new at1(ct1Var2, 1));
                                                                            }
                                                                        } else if (!action.equals("com.turbr00t.idm:action_refresh_settings") || !this.f9485.hasExtra("partial_items")) {
                                                                            if (action.equals("com.turbr00t.idm:action_refresh_settings")) {
                                                                                HashMap hashMap3 = (HashMap) this.f9485.getSerializableExtra("items");
                                                                                DownloadService downloadService22 = this.f9487;
                                                                                if (hashMap3 != null) {
                                                                                    ox0 m45672 = d43.m4567(downloadService22.getApplicationContext());
                                                                                    Context applicationContext2 = this.f9487.getApplicationContext();
                                                                                    m45672.getClass();
                                                                                    m45672.m7976(applicationContext2, new zf(hashMap3));
                                                                                } else {
                                                                                    d43.m4561(downloadService22.getApplicationContext(), true);
                                                                                }
                                                                                try {
                                                                                    kr2Var6 = this.f9487.f17650;
                                                                                    if (kr2Var6 != null) {
                                                                                        kr2Var7 = this.f9487.f17650;
                                                                                        kr2Var7.m6611();
                                                                                    }
                                                                                } catch (Throwable unused3) {
                                                                                }
                                                                                ct1 ct1Var3 = this.f9487.f17648;
                                                                                ct1Var3.getClass();
                                                                                try {
                                                                                    ct1Var3.f3846.post(new at1(ct1Var3, 1));
                                                                                } catch (Throwable unused4) {
                                                                                }
                                                                                if (!d43.m4567(this.f9487.getApplicationContext()).m7938()) {
                                                                                    this.f9487.m10598(false);
                                                                                }
                                                                                if (!d43.m4567(this.f9487.getApplicationContext()).m7939()) {
                                                                                    this.f9487.m10596(false);
                                                                                }
                                                                                try {
                                                                                    p7.m8078().m8117(new n1(this, 15));
                                                                                } catch (Throwable unused5) {
                                                                                }
                                                                                concurrentHashMap10 = this.f9487.f17641;
                                                                                int size = concurrentHashMap10.size();
                                                                                yyVar5 = this.f9487.f17643;
                                                                                int m10272 = yyVar5.m10272();
                                                                                int m7899 = d43.m4567(this.f9487.getApplicationContext()).m7899();
                                                                                m10601 = this.f9487.m10601();
                                                                                int i2 = m7899 + m10601;
                                                                                for (int i3 = size; i3 < i2 && i3 < size + m10272; i3++) {
                                                                                    this.f9487.m10643();
                                                                                }
                                                                            } else if (action.equals("com.turbr00t.idm:action_download_list")) {
                                                                                atomicBoolean5 = this.f9487.f17646;
                                                                                atomicBoolean5.set(true);
                                                                                this.f9487.m10654(false, false);
                                                                                Bundle bundleExtra = this.f9485.getBundleExtra("extra_download_info_ids");
                                                                                if (bundleExtra != null) {
                                                                                    arrayList = ((om2) ((mz) t80.m9252().f13863).f9939).m7703(bundleExtra.getIntArray("ids"), false);
                                                                                    bundleExtra.clear();
                                                                                }
                                                                                if (arrayList != null) {
                                                                                    this.f9487.m10670(this.f9485.getIntExtra("sort", -1), arrayList, false);
                                                                                }
                                                                                atomicBoolean4 = this.f9487.f17646;
                                                                                atomicBoolean4.set(true);
                                                                            } else if (action.equals("com.turbr00t.idm:action_force_download_list")) {
                                                                                atomicBoolean3 = this.f9487.f17646;
                                                                                atomicBoolean3.set(true);
                                                                                this.f9487.m10654(false, false);
                                                                                Bundle bundleExtra2 = this.f9485.getBundleExtra("extra_download_info_ids");
                                                                                if (bundleExtra2 != null) {
                                                                                    arrayList = ((om2) ((mz) t80.m9252().f13863).f9939).m7703(bundleExtra2.getIntArray("ids"), true);
                                                                                    bundleExtra2.clear();
                                                                                }
                                                                            } else if (action.equals("com.turbr00t.idm:action_userscript_download_cancel")) {
                                                                                String stringExtra3 = this.f9485.getStringExtra("extra_script_id");
                                                                                String stringExtra4 = this.f9485.getStringExtra("extra_download_id");
                                                                                if (!TextUtils.isEmpty(stringExtra3) && !TextUtils.isEmpty(stringExtra4)) {
                                                                                    yyVar4 = this.f9487.f17643;
                                                                                    Iterator it3 = yyVar4.m10269().iterator();
                                                                                    while (it3.hasNext()) {
                                                                                        DownloadInfo downloadInfo2 = (DownloadInfo) it3.next();
                                                                                        if (stringExtra3.equals(downloadInfo2.getScriptId()) && stringExtra4.equals(downloadInfo2.getScriptDownloadId())) {
                                                                                            DownloadService.m10509(this.f9487, downloadInfo2, true, true, true);
                                                                                            DownloadService.m10545(downloadInfo2, "onerror", "not_succeeded", "Download canceled");
                                                                                        }
                                                                                    }
                                                                                    concurrentHashMap9 = this.f9487.f17641;
                                                                                    Iterator it4 = concurrentHashMap9.values().iterator();
                                                                                    while (it4.hasNext()) {
                                                                                        DownloadInfo mo5748 = ((ym) it4.next()).mo5748();
                                                                                        if (stringExtra3.equals(mo5748.getScriptId()) && stringExtra4.equals(mo5748.getScriptDownloadId())) {
                                                                                            DownloadService.m10509(this.f9487, mo5748, true, true, true);
                                                                                            DownloadService.m10545(mo5748, "onerror", "not_succeeded", "Download canceled");
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else if (action.equals("com.turbr00t.idm:action_userscript_download")) {
                                                                                String stringExtra5 = this.f9485.getStringExtra("extra_script_id");
                                                                                String stringExtra6 = this.f9485.getStringExtra("extra_download_id");
                                                                                String stringExtra7 = this.f9485.getStringExtra("extra_url");
                                                                                String stringExtra8 = this.f9485.getStringExtra("extra_filename");
                                                                                HashMap hashMap4 = (HashMap) this.f9485.getSerializableExtra("extra_headers");
                                                                                if ("overwrite".equalsIgnoreCase(this.f9485.getStringExtra("extra_conflictaction")) && (m7707 = ((om2) ((mz) t80.m9252().f13863).f9939).m7707(null, stringExtra5, stringExtra7)) != null) {
                                                                                    DownloadService.m10509(this.f9487, m7707, true, true, true);
                                                                                    DownloadService.m10545(m7707, "onerror", "not_succeeded", "Existing download overwritten");
                                                                                }
                                                                                DownloadInfo downloadInfo3 = new DownloadInfo(true);
                                                                                downloadInfo3.setUri(stringExtra7).setInitialUrl(stringExtra7);
                                                                                String stringExtra9 = this.f9485.getStringExtra("extra_audio_url");
                                                                                if (!TextUtils.isEmpty(stringExtra9)) {
                                                                                    downloadInfo3.setAudioUri(stringExtra9).setLinkType(3).setSplitFileType(true);
                                                                                }
                                                                                downloadInfo3.setNameOrig(stringExtra8);
                                                                                downloadInfo3.setName(stringExtra8);
                                                                                downloadInfo3.setScriptId(stringExtra5);
                                                                                downloadInfo3.setScriptDownloadId(stringExtra6);
                                                                                if (hashMap4 != null && !hashMap4.isEmpty()) {
                                                                                    downloadInfo3.setAdditionalHeaders(d43.m4459(hashMap4));
                                                                                }
                                                                                if (hashMap4 != null) {
                                                                                    String str7 = null;
                                                                                    str3 = null;
                                                                                    for (String str8 : hashMap4.keySet()) {
                                                                                        if ("cookie".equalsIgnoreCase(str8) || "cookies".equalsIgnoreCase(str8)) {
                                                                                            str7 = (String) hashMap4.get(str8);
                                                                                        } else if ("user-agent".equalsIgnoreCase(str8)) {
                                                                                            str5 = (String) hashMap4.get(str8);
                                                                                        } else if ("referer".equalsIgnoreCase(str8)) {
                                                                                            str3 = (String) hashMap4.get(str8);
                                                                                        }
                                                                                    }
                                                                                    str2 = str5;
                                                                                    str6 = str7;
                                                                                } else {
                                                                                    str2 = null;
                                                                                    str3 = null;
                                                                                }
                                                                                downloadInfo3.setCookies(str6);
                                                                                downloadInfo3.setUserAgent(str2);
                                                                                downloadInfo3.setReferer(str3);
                                                                                downloadInfo3.setDir(d43.m4505(this.f9487.getApplicationContext(), d43.m4567(this.f9487.getApplicationContext()).m7897(), 7, false));
                                                                                downloadInfo3.setWifiOnly(d43.m4561(this.f9487.getApplicationContext(), false).m7937()).setRetry(d43.m4561(this.f9487.getApplicationContext(), false).m7943()).setMaxRetries(d43.m4561(this.f9487.getApplicationContext(), false).m7919()).setProxy(d43.m4561(this.f9487.getApplicationContext(), false).m7973()).setThreadnum(d43.m4561(this.f9487.getApplicationContext(), false).m7903(), true).setDefaultLimits(this.f9487.getApplicationContext());
                                                                                t80.m9252().m9257().m7423(downloadInfo3, false);
                                                                                DownloadService.m10543(this.f9487, downloadInfo3, false);
                                                                            } else if (!action.equals("com.turbr00t.idm:action_delete_list")) {
                                                                                DownloadInfo downloadInfo4 = (DownloadInfo) this.f9485.getParcelableExtra("extra_download_info");
                                                                                if (downloadInfo4 == null) {
                                                                                    try {
                                                                                        stringExtra = this.f9485.getStringExtra("extra_download_info_uuid");
                                                                                    } catch (Throwable unused6) {
                                                                                    }
                                                                                    if (!d43.m4749(stringExtra)) {
                                                                                        boolean equals = action.equals("com.turbr00t.idm:action_torrent_apply_change");
                                                                                        DownloadService downloadService23 = this.f9487;
                                                                                        if (equals) {
                                                                                            concurrentHashMap4 = downloadService23.f17641;
                                                                                            ym ymVar2 = (ym) concurrentHashMap4.get(stringExtra);
                                                                                            if (ymVar2 != null) {
                                                                                                downloadInfo4 = ymVar2.mo5748();
                                                                                            }
                                                                                            downloadInfo4 = ((mz) t80.m9252().f13863).m7385(stringExtra);
                                                                                        } else {
                                                                                            try {
                                                                                                concurrentHashMap3 = downloadService23.f17641;
                                                                                                ym ymVar3 = (ym) concurrentHashMap3.get(stringExtra);
                                                                                                if (ymVar3 != null) {
                                                                                                    downloadInfo4 = ymVar3.mo5748();
                                                                                                }
                                                                                            } catch (Throwable unused7) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    try {
                                                                                        concurrentHashMap6 = this.f9487.f17641;
                                                                                        ym ymVar4 = (ym) concurrentHashMap6.get(downloadInfo4.getUUID());
                                                                                        if (ymVar4 != null) {
                                                                                            downloadInfo = ymVar4.mo5748();
                                                                                        }
                                                                                    } catch (Throwable unused8) {
                                                                                    }
                                                                                    if (downloadInfo != null) {
                                                                                        downloadInfo4 = downloadInfo;
                                                                                    }
                                                                                }
                                                                                if (downloadInfo4 != null && this.f9485.hasExtra("system_download_override")) {
                                                                                    boolean booleanExtra2 = this.f9485.getBooleanExtra("system_download_override", false);
                                                                                    downloadInfo4.setSystemDownload(booleanExtra2);
                                                                                    if (booleanExtra2) {
                                                                                        downloadInfo4.setResume(Resume.NO);
                                                                                    }
                                                                                    t80.m9252().m9257().m7425(downloadInfo4);
                                                                                }
                                                                                switch (action.hashCode()) {
                                                                                    case -2108355403:
                                                                                        if (action.equals("com.turbr00t.idm:action_stop_notification")) {
                                                                                            if (downloadInfo4 != null) {
                                                                                                downloadService4 = this.f9487;
                                                                                                downloadInfo4 = downloadInfo4.setForceStopped(true);
                                                                                                downloadService4.m10648(Long.MIN_VALUE, downloadInfo4, true);
                                                                                                break;
                                                                                            } else {
                                                                                                intExtra = this.f9485.getIntExtra("id", -1);
                                                                                                if (intExtra > 0) {
                                                                                                    rq1Var = new rq1(this.f9487.getApplicationContext());
                                                                                                    break;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case -1358244189:
                                                                                        if (action.equals("com.turbr00t.idm:action_torrent_apply_change") && downloadInfo4 != null && downloadInfo4.getTorrent() != null) {
                                                                                            this.f9487.m10616();
                                                                                            kr2Var3 = this.f9487.f17650;
                                                                                            String hash = downloadInfo4.getHash();
                                                                                            boolean hasExtra = this.f9485.hasExtra("torrent_sequential");
                                                                                            if (kr2Var3 == null || !kr2Var3.f8542.m8088(hash)) {
                                                                                                DownloadService.m10530(this.f9487, this.f9485, downloadInfo4, false);
                                                                                                break;
                                                                                            } else {
                                                                                                try {
                                                                                                    concurrentHashMap5 = this.f9487.f17641;
                                                                                                    ym ymVar5 = (ym) concurrentHashMap5.get(downloadInfo4.getUUID());
                                                                                                    DownloadInfo m7385 = ymVar5 == null ? ((mz) t80.m9252().f13863).m7385(downloadInfo4.getUUID()) : ymVar5.mo5748();
                                                                                                    if (m7385 != null) {
                                                                                                        if (DownloadService.m10528(this.f9487, m7385, this.f9485)) {
                                                                                                            m7385.getTorrent().setIgnoreResumeFile(hasExtra);
                                                                                                            DownloadService.m10543(this.f9487, m7385, false);
                                                                                                            DownloadService.m10530(this.f9487, this.f9485, m7385, true);
                                                                                                        } else {
                                                                                                            DownloadService.m10530(this.f9487, this.f9485, m7385, false);
                                                                                                        }
                                                                                                    }
                                                                                                    kr2Var3.m6603(hash);
                                                                                                    break;
                                                                                                } catch (Throwable th3) {
                                                                                                    kr2Var3.m6603(hash);
                                                                                                    throw th3;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case -916111409:
                                                                                        if (action.equals("com.turbr00t.idm:action_force_download")) {
                                                                                            if (downloadInfo4 != null) {
                                                                                                if (!downloadInfo4.isDecryptStateAny()) {
                                                                                                    if (!downloadInfo4.isMergeStateAny(true, true)) {
                                                                                                        downloadInfo4.setForceDownload(true);
                                                                                                        DownloadService.m10543(this.f9487, downloadInfo4, action.equals("com.turbr00t.idm:action_force_download"));
                                                                                                        break;
                                                                                                    }
                                                                                                    this.f9487.m10629(downloadInfo4, this.f9485.getBooleanExtra("extra_use_phone_storage", false), this.f9485.getBooleanExtra("extra_skip_missing_parts", false));
                                                                                                    break;
                                                                                                }
                                                                                                this.f9487.m10595(downloadInfo4);
                                                                                                break;
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case -737903681:
                                                                                        if (action.equals("com.turbr00t.idm:action_torrent_force_announce")) {
                                                                                            kr2Var4 = this.f9487.f17650;
                                                                                            if (kr2Var4 != null) {
                                                                                                if (downloadInfo4 != null) {
                                                                                                    try {
                                                                                                        if (downloadInfo4.getTorrent() != null) {
                                                                                                            kr2Var5 = this.f9487.f17650;
                                                                                                            boolean m6606 = kr2Var5.m6606(downloadInfo4.getHash());
                                                                                                            DownloadService downloadService24 = this.f9487;
                                                                                                            if (m6606) {
                                                                                                                putExtra2 = new Intent("com.turbr00t.idm:action_torrent_announce_recheck_status").putExtra("success", true);
                                                                                                                string = this.f9487.getString(R.string.success_action);
                                                                                                            } else {
                                                                                                                putExtra2 = new Intent("com.turbr00t.idm:action_torrent_announce_recheck_status").putExtra("success", false);
                                                                                                                string = this.f9487.getString(R.string.torrent_not_running);
                                                                                                            }
                                                                                                            downloadService24.sendBroadcast(putExtra2.putExtra("message", string));
                                                                                                        }
                                                                                                    } catch (Throwable unused9) {
                                                                                                        downloadService2 = this.f9487;
                                                                                                        intent = new Intent("com.turbr00t.idm:action_torrent_announce_recheck_status");
                                                                                                        intent2 = intent.putExtra("success", false);
                                                                                                        str = this.f9487.getString(R.string.some_error_occurred_try_again);
                                                                                                        putExtra = intent2.putExtra("message", str);
                                                                                                        downloadService2.sendBroadcast(putExtra);
                                                                                                        threadLocal3 = this.f9487.f17685;
                                                                                                        threadLocal3.remove();
                                                                                                        atomicInteger3 = this.f9487.f17658;
                                                                                                        atomicInteger3.decrementAndGet();
                                                                                                        atomicInteger4 = this.f9487.f17658;
                                                                                                        if (atomicInteger4.get() > 0) {
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                this.f9487.sendBroadcast(new Intent("com.turbr00t.idm:action_torrent_announce_recheck_status").putExtra("success", false).putExtra("message", this.f9487.getString(R.string.torrent_not_running)));
                                                                                            } else {
                                                                                                downloadService2 = this.f9487;
                                                                                                intent2 = new Intent("com.turbr00t.idm:action_torrent_announce_recheck_status").putExtra("success", false);
                                                                                                str = this.f9487.getString(R.string.torrent_not_running);
                                                                                                putExtra = intent2.putExtra("message", str);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case -444492641:
                                                                                        if (action.equals("com.turbr00t.idm:action_torrent_force_recheck")) {
                                                                                            this.f9487.m10616();
                                                                                            if (downloadInfo4 != null) {
                                                                                                try {
                                                                                                    if (!TextUtils.isEmpty(downloadInfo4.getHash())) {
                                                                                                        this.f9487.m10654(false, false);
                                                                                                        kr2Var = this.f9487.f17650;
                                                                                                        boolean m6617 = kr2Var.m6617(downloadInfo4.getHash());
                                                                                                        DownloadService downloadService25 = this.f9487;
                                                                                                        if (m6617) {
                                                                                                            downloadService25.sendBroadcast(new Intent("com.turbr00t.idm:action_torrent_announce_recheck_status").putExtra("success", false).putExtra("message", this.f9487.getString(R.string.torrent_not_running)));
                                                                                                        } else {
                                                                                                            kr2Var2 = downloadService25.f17650;
                                                                                                            this.f9487.sendBroadcast(kr2Var2.m6620(downloadInfo4, DownloadService.m10508(this.f9487, downloadInfo4.getUUID())) ? new Intent("com.turbr00t.idm:action_torrent_announce_recheck_status").putExtra("success", true).putExtra("message", this.f9487.getString(R.string.success_action)) : new Intent("com.turbr00t.idm:action_torrent_announce_recheck_status").putExtra("success", false).putExtra("message", this.f9487.getString(R.string.torrent_link_invalid)));
                                                                                                        }
                                                                                                    }
                                                                                                } catch (Throwable unused10) {
                                                                                                    downloadService2 = this.f9487;
                                                                                                    intent = new Intent("com.turbr00t.idm:action_torrent_announce_recheck_status");
                                                                                                    intent2 = intent.putExtra("success", false);
                                                                                                    str = this.f9487.getString(R.string.some_error_occurred_try_again);
                                                                                                    putExtra = intent2.putExtra("message", str);
                                                                                                    downloadService2.sendBroadcast(putExtra);
                                                                                                    threadLocal3 = this.f9487.f17685;
                                                                                                    threadLocal3.remove();
                                                                                                    atomicInteger3 = this.f9487.f17658;
                                                                                                    atomicInteger3.decrementAndGet();
                                                                                                    atomicInteger4 = this.f9487.f17658;
                                                                                                    if (atomicInteger4.get() > 0) {
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            this.f9487.sendBroadcast(new Intent("com.turbr00t.idm:action_torrent_announce_recheck_status").putExtra("success", false).putExtra("message", this.f9487.getString(R.string.torrent_link_invalid)));
                                                                                        }
                                                                                        break;
                                                                                    case -368007203:
                                                                                        if (action.equals("com.turbr00t.idm:ACTION_MERGE_FILES")) {
                                                                                            this.f9487.m10629(downloadInfo4, this.f9485.getBooleanExtra("extra_use_phone_storage", false), this.f9485.getBooleanExtra("extra_skip_missing_parts", false));
                                                                                            break;
                                                                                        }
                                                                                        break;
                                                                                    case -141585605:
                                                                                        if (action.equals("com.turbr00t.idm:action_download")) {
                                                                                            if (downloadInfo4 != null) {
                                                                                                if (!downloadInfo4.isDecryptStateAny()) {
                                                                                                    boolean isMergeStateAny = downloadInfo4.isMergeStateAny(true, true);
                                                                                                    downloadService3 = this.f9487;
                                                                                                    break;
                                                                                                }
                                                                                                this.f9487.m10595(downloadInfo4);
                                                                                                break;
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case -85696226:
                                                                                        if (action.equals("com.turbr00t.idm:action_delete")) {
                                                                                            downloadService4 = this.f9487;
                                                                                            if (downloadInfo4 != null) {
                                                                                                DownloadService.m10509(downloadService4, downloadInfo4, this.f9485.getBooleanExtra("extra_delete_file", false), true, true);
                                                                                                break;
                                                                                            }
                                                                                            downloadService4.m10643();
                                                                                            break;
                                                                                        }
                                                                                        break;
                                                                                    case 258243774:
                                                                                        break;
                                                                                    case 388838186:
                                                                                        if (action.equals("com.turbr00t.idm:action_resume_notification")) {
                                                                                            if (downloadInfo4 != null) {
                                                                                                if (!downloadInfo4.isDecryptStateAny()) {
                                                                                                    boolean isMergeStateAny2 = downloadInfo4.isMergeStateAny(true, true);
                                                                                                    downloadService3 = this.f9487;
                                                                                                    break;
                                                                                                }
                                                                                                this.f9487.m10595(downloadInfo4);
                                                                                                break;
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 700944419:
                                                                                        if (action.equals("com.turbr00t.idm:action_pause")) {
                                                                                            downloadService4 = this.f9487;
                                                                                            break;
                                                                                        }
                                                                                        break;
                                                                                    case 1050272321:
                                                                                        break;
                                                                                    case 2054091655:
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                atomicBoolean = this.f9487.f17646;
                                                                                atomicBoolean.set(true);
                                                                                boolean booleanExtra3 = this.f9485.getBooleanExtra("extra_delete_file", false);
                                                                                Bundle bundleExtra3 = this.f9485.getBundleExtra("extra_download_info_ids");
                                                                                if (bundleExtra3 != null) {
                                                                                    arrayList2 = ((om2) ((mz) t80.m9252().f13863).f9939).m7703(bundleExtra3.getIntArray("ids"), false);
                                                                                    bundleExtra3.clear();
                                                                                }
                                                                                if (arrayList2 == null || arrayList2.size() <= 0) {
                                                                                    atomicBoolean2 = this.f9487.f17646;
                                                                                    atomicBoolean2.set(false);
                                                                                } else {
                                                                                    ArrayList arrayList3 = new ArrayList();
                                                                                    ArrayList arrayList4 = new ArrayList();
                                                                                    obj = this.f9487.f17692;
                                                                                    synchronized (obj) {
                                                                                        try {
                                                                                            for (DownloadInfo downloadInfo5 : arrayList2) {
                                                                                                concurrentHashMap8 = this.f9487.f17641;
                                                                                                ym ymVar6 = (ym) concurrentHashMap8.get(downloadInfo5.getUUID());
                                                                                                if ((ymVar6 == null || ymVar6.mo5748() == null) && !downloadInfo5.isTorrent()) {
                                                                                                    arrayList4.add(downloadInfo5.getUUID());
                                                                                                }
                                                                                            }
                                                                                            if (!arrayList4.isEmpty()) {
                                                                                                t80.m9252().m9281(arrayList4);
                                                                                                this.f9487.m10608(arrayList4);
                                                                                                Iterator it5 = arrayList4.iterator();
                                                                                                while (it5.hasNext()) {
                                                                                                    String str9 = (String) it5.next();
                                                                                                    yyVar3 = this.f9487.f17643;
                                                                                                    yyVar3.m10255(str9);
                                                                                                }
                                                                                            }
                                                                                        } finally {
                                                                                        }
                                                                                    }
                                                                                    HashSet hashSet = new HashSet(arrayList4);
                                                                                    for (DownloadInfo downloadInfo6 : arrayList2) {
                                                                                        try {
                                                                                            concurrentHashMap7 = this.f9487.f17641;
                                                                                            ymVar = (ym) concurrentHashMap7.get(downloadInfo6.getUUID());
                                                                                        } catch (Throwable unused11) {
                                                                                        }
                                                                                        if (ymVar != null && ymVar.mo5748() != null) {
                                                                                            try {
                                                                                                downloadInfo6 = ymVar.mo5748();
                                                                                            } catch (Throwable unused12) {
                                                                                            }
                                                                                            objArr = true;
                                                                                            if (objArr == true && !downloadInfo6.isTorrent() && hashSet.contains(downloadInfo6.getUUID())) {
                                                                                                if (downloadInfo6.isSystemDownload()) {
                                                                                                    this.f9487.m10592(downloadInfo6);
                                                                                                }
                                                                                                try {
                                                                                                    DownloadInfo m7722 = ((om2) t80.m9252().m9257().f9939).m7722(downloadInfo6.getHash(), downloadInfo6.getUUID());
                                                                                                    if (m7722 == null || (!m7722.getDir().equals(downloadInfo6.getDir()) && !m7722.getName().equals(downloadInfo6.getName()))) {
                                                                                                        d43.m4405(this.f9487.getApplicationContext(), downloadInfo6, booleanExtra3);
                                                                                                    }
                                                                                                } catch (Exception unused13) {
                                                                                                }
                                                                                                arrayList3.add(downloadInfo6.getUUID());
                                                                                                rz0.m9051(this.f9487.getApplicationContext(), downloadInfo6);
                                                                                            } else {
                                                                                                DownloadService.m10509(this.f9487, downloadInfo6, booleanExtra3, false, false);
                                                                                            }
                                                                                        }
                                                                                        objArr = false;
                                                                                        if (objArr == true) {
                                                                                        }
                                                                                        DownloadService.m10509(this.f9487, downloadInfo6, booleanExtra3, false, false);
                                                                                    }
                                                                                    t80.m9252().m9259(arrayList3);
                                                                                    arrayList3.clear();
                                                                                    arrayList2.clear();
                                                                                    DownloadService.m10532(this.f9487);
                                                                                }
                                                                            }
                                                                        }
                                                                    } else if (this.f9485.hasExtra("extra_data")) {
                                                                        d43.m4567(this.f9487.getApplicationContext()).m7957(this.f9485.getBooleanExtra("extra_data", d43.m4567(this.f9487.getApplicationContext()).m7947()));
                                                                    }
                                                                    downloadService2.sendBroadcast(putExtra);
                                                                }
                                                            }
                                                        }
                                                        downloadService5 = this.f9487;
                                                    }
                                                    this.f9487.m10643();
                                                }
                                                downloadService5.m10647(-1L, true);
                                            }
                                            rq1Var.m8885(intExtra);
                                            this.f9487.m10643();
                                        }
                                    } catch (Throwable unused14) {
                                    }
                                }
                            }
                        }
                        threadLocal3 = this.f9487.f17685;
                        threadLocal3.remove();
                        atomicInteger3 = this.f9487.f17658;
                        atomicInteger3.decrementAndGet();
                        atomicInteger4 = this.f9487.f17658;
                        if (atomicInteger4.get() > 0) {
                            return;
                        }
                        concurrentHashMap2 = this.f9487.f17641;
                        if (concurrentHashMap2.size() != 0) {
                            return;
                        }
                        yyVar2 = this.f9487.f17643;
                        if (yyVar2.m10272() != 0) {
                            return;
                        }
                    }
                }
            } catch (Throwable th4) {
                try {
                    this.f9487.m10615("command_failed", th4);
                } catch (Throwable unused15) {
                }
                try {
                    th4.printStackTrace();
                    threadLocal = this.f9487.f17685;
                    threadLocal.remove();
                    atomicInteger = this.f9487.f17658;
                    atomicInteger.decrementAndGet();
                    atomicInteger2 = this.f9487.f17658;
                    if (atomicInteger2.get() > 0) {
                        return;
                    }
                    concurrentHashMap = this.f9487.f17641;
                    if (concurrentHashMap.size() != 0) {
                        return;
                    }
                    yyVar = this.f9487.f17643;
                    if (yyVar.m10272() != 0) {
                        return;
                    }
                } finally {
                }
            }
            this.f9487.m10693();
        } catch (Throwable th5) {
            th5.printStackTrace();
        }
    }
}
