package i;

import acr.browser.lightning.view.LightningView;
import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import com.turbr00t.idm.R;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.lang.ref.WeakReference;
import java.net.ProtocolException;
import java.net.URL;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class pa0 implements Runnable {
    public volatile String O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final String f11592;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final DownloadInfo f11593;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final int f11594;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final WeakReference f11597;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public Future f11599;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public int f11600;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public volatile Throwable f11601;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public xm f11602;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public InputStream f11603;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public volatile q61 f11607;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public boolean f11608;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public boolean f11610;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final ThreadInfo f11611;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final qc0 f11612;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public static final Pattern f11591 = Pattern.compile("^\\d+$");

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public static final Pattern f11589 = Pattern.compile("^bytes=(\\d+)-(\\d*)$", 2);

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public static final Pattern f11590 = Pattern.compile("^bytes\\s+(\\d+)-(\\d+)/(\\d+|\\*)$", 2);

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final AtomicBoolean f11595 = new AtomicBoolean(false);

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final AtomicBoolean f11596 = new AtomicBoolean(false);

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final AtomicBoolean f11598 = new AtomicBoolean(false);

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final AtomicInteger f11606 = new AtomicInteger(0);

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final AtomicInteger f11604 = new AtomicInteger(0);

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public int f11605 = 0;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public int f11609 = 4;

    public pa0(Context context, DownloadInfo downloadInfo, int i2, ThreadInfo threadInfo, qc0 qc0Var, String str) {
        this.f11597 = new WeakReference(context);
        this.f11593 = downloadInfo;
        this.f11594 = i2;
        this.f11611 = threadInfo;
        this.f11612 = qc0Var;
        this.f11592 = str;
        long j = threadInfo.f1788;
        if (j <= 0) {
            this.f11600 = 0;
        } else {
            long j2 = threadInfo.f1787;
            this.f11600 = j2 >= j ? 100 : (int) ((j2 * 100) / j);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SimplifyVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r9v11 int, still in use, count: 1, list:
          (r9v11 int) from 0x00c0: ARITH (r9v11 int) >>> (31 int) A[Catch: ArithmeticException | NumberFormatException -> 0x00ca, WRAPPED]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:80)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyIf(SimplifyVisitor.java:280)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyInsn(SimplifyVisitor.java:138)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyBlock(SimplifyVisitor.java:86)
        	at jadx.core.dex.visitors.SimplifyVisitor.visit(SimplifyVisitor.java:71)
        */
    /* JADX WARN: Type inference failed for: r12v2, types: [i.oa0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v12, types: [int, boolean] */
    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static i.oa0 m8142(int r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, long r13, long r15, long r17) {
        /*
            r0 = 206(0xce, float:2.89E-43)
            if (r9 != r0) goto Lca
            if (r10 == 0) goto Lca
            if (r11 == 0) goto Lca
            r0 = 0
            int r9 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r9 < 0) goto Lca
            int r9 = (r15 > r13 ? 1 : (r15 == r13 ? 0 : -1))
            if (r9 < 0) goto Lca
            java.util.regex.Pattern r9 = i.pa0.f11589
            java.lang.String r10 = r10.trim()
            java.util.regex.Matcher r9 = r9.matcher(r10)
            java.util.regex.Pattern r10 = i.pa0.f11590
            java.lang.String r11 = r11.trim()
            java.util.regex.Matcher r10 = r10.matcher(r11)
            boolean r11 = r9.matches()
            if (r11 == 0) goto Lca
            boolean r11 = r10.matches()
            if (r11 == 0) goto Lca
            r11 = 1
            java.lang.String r2 = r9.group(r11)     // Catch: java.lang.Throwable -> Lca
            long r2 = java.lang.Long.parseLong(r2)     // Catch: java.lang.Throwable -> Lca
            int r4 = (r2 > r13 ? 1 : (r2 == r13 ? 0 : -1))
            if (r4 != 0) goto Lca
            r4 = 2
            java.lang.String r9 = r9.group(r4)     // Catch: java.lang.Throwable -> Lca
            boolean r5 = r9.isEmpty()     // Catch: java.lang.Throwable -> Lca
            if (r5 != 0) goto L58
            long r5 = java.lang.Long.parseLong(r9)     // Catch: java.lang.Throwable -> Lca
            int r9 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r9 < 0) goto Lca
            int r9 = (r5 > r15 ? 1 : (r5 == r15 ? 0 : -1))
            if (r9 <= 0) goto L59
            goto Lca
        L58:
            r5 = r15
        L59:
            java.lang.String r9 = r10.group(r11)     // Catch: java.lang.Throwable -> Lca
            long r2 = java.lang.Long.parseLong(r9)     // Catch: java.lang.Throwable -> Lca
            java.lang.String r9 = r10.group(r4)     // Catch: java.lang.Throwable -> Lca
            long r7 = java.lang.Long.parseLong(r9)     // Catch: java.lang.Throwable -> Lca
            int r9 = (r2 > r13 ? 1 : (r2 == r13 ? 0 : -1))
            if (r9 != 0) goto Lca
            int r9 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r9 < 0) goto Lca
            int r9 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r9 > 0) goto Lca
            int r9 = (r7 > r15 ? 1 : (r7 == r15 ? 0 : -1))
            if (r9 > 0) goto Lca
            r11 = 3
            java.lang.String r10 = r10.group(r11)     // Catch: java.lang.Throwable -> Lca
            java.lang.String r11 = "*"
            boolean r11 = r11.equals(r10)     // Catch: java.lang.Throwable -> Lca
            if (r11 != 0) goto L96
            long r10 = java.lang.Long.parseLong(r10)     // Catch: java.lang.Throwable -> Lca
            int r13 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r13 <= 0) goto Lca
            int r13 = (r17 > r0 ? 1 : (r17 == r0 ? 0 : -1))
            if (r13 <= 0) goto L96
            int r10 = (r10 > r17 ? 1 : (r10 == r17 ? 0 : -1))
            if (r10 != 0) goto Lca
        L96:
            long r10 = java.lang.Math.subtractExact(r7, r2)     // Catch: java.lang.Throwable -> Lca
            r13 = 1
            long r10 = java.lang.Math.addExact(r10, r13)     // Catch: java.lang.Throwable -> Lca
            int r13 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r13 <= 0) goto Lca
            if (r12 == 0) goto Lbe
            java.lang.String r12 = r12.trim()     // Catch: java.lang.Throwable -> Lca
            java.util.regex.Pattern r13 = i.pa0.f11591     // Catch: java.lang.Throwable -> Lca
            java.util.regex.Matcher r13 = r13.matcher(r12)     // Catch: java.lang.Throwable -> Lca
            boolean r13 = r13.matches()     // Catch: java.lang.Throwable -> Lca
            if (r13 == 0) goto Lca
            long r12 = java.lang.Long.parseLong(r12)     // Catch: java.lang.Throwable -> Lca
            int r12 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r12 != 0) goto Lca
        Lbe:
            i.oa0 r12 = new i.oa0     // Catch: java.lang.Throwable -> Lca
            int r9 = r9 >>> 31
            r12.<init>()     // Catch: java.lang.Throwable -> Lca
            r12.f10638 = r10     // Catch: java.lang.Throwable -> Lca
            r12.f10639 = r9     // Catch: java.lang.Throwable -> Lca
            goto Lcb
        Lca:
            r12 = 0
        Lcb:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: i.pa0.m8142(int, java.lang.String, java.lang.String, java.lang.String, long, long, long):i.oa0");
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static boolean m8143(Throwable th) {
        int i2 = 0;
        while (th != null && i2 < 10) {
            if (th instanceof ErrnoException) {
                int i3 = ((ErrnoException) th).errno;
                return i3 == OsConstants.EINVAL || i3 == OsConstants.ENOSYS || i3 == OsConstants.EOPNOTSUPP || i3 == OsConstants.EBADF;
            }
            i2++;
            th = th.getCause();
        }
        return false;
    }

    public abstract boolean O();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Boolean m8148;
        int mo5403;
        int i2;
        if (this.f11604.get() == 107 || this.f11604.get() == 106 || this.f11604.get() == 100) {
            if (this.f11606.get() == 104) {
                this.f11606.set(0);
                return;
            }
            return;
        }
        try {
            Future future = this.f11599;
            if (future != null && future.isCancelled()) {
                if (this.f11606.get() == 104) {
                    this.f11606.set(0);
                    return;
                }
                return;
            }
        } catch (Throwable unused) {
        }
        this.f11606.set(104);
        mo5401(this.f11593, this.f11611);
        try {
            try {
                m8153();
                try {
                    mo5403 = mo5403() / 50;
                } catch (Throwable unused2) {
                }
                if (mo5403 > 0) {
                    i2 = 0;
                    while (i2 < mo5403) {
                        m8153();
                        try {
                            synchronized (this) {
                                wait(50L);
                            }
                        } catch (Throwable unused3) {
                            continue;
                        }
                    }
                }
                if (mo5402()) {
                    while (!this.f11612.m8465(mo5405())) {
                        m8153();
                        try {
                        } catch (Throwable unused4) {
                            continue;
                        }
                        synchronized (this) {
                            wait(50L);
                        }
                    }
                }
                m8153();
                this.f11605 = 0;
                this.f11609 = 4;
                while (true) {
                    boolean z = false;
                    while (true) {
                        m8148 = m8148(z);
                        if (m8148 != null) {
                            break;
                        } else {
                            z = this.f11610;
                        }
                    }
                    if (!m8148.booleanValue()) {
                        break;
                    } else {
                        m8153();
                    }
                }
                synchronized (this.f11612) {
                    try {
                        this.f11606.set(105);
                        if ((this instanceof if2) && this.f11593.getLength() <= 0) {
                            ThreadInfo threadInfo = this.f11611;
                            long j = threadInfo.f1787;
                            threadInfo.f1792 = j - 1;
                            threadInfo.f1788 = j;
                            try {
                                mo5409(this.f11593, threadInfo);
                            } catch (Throwable unused5) {
                            }
                        } else if (mo5402()) {
                            ThreadInfo threadInfo2 = this.f11611;
                            if (threadInfo2.f1788 <= 0) {
                                long j2 = threadInfo2.f1787;
                                if (j2 > 0) {
                                    mo5412(j2);
                                    ThreadInfo threadInfo3 = this.f11611;
                                    threadInfo3.f1788 = j2;
                                    threadInfo3.f1789 = this.f11612.m8425(threadInfo3.f1790);
                                    ThreadInfo threadInfo4 = this.f11611;
                                    if (threadInfo4.f1793 <= 0 && threadInfo4.f1792 <= 0) {
                                        threadInfo4.f1793 = 0L;
                                        threadInfo4.f1792 = j2 - 1;
                                    }
                                    t80.m9252().m9257().m7443(this.f11593, this.f11611);
                                }
                            }
                        }
                        if (mo5402()) {
                            this.f11593.incrementFinishedParts();
                        }
                        synchronized (this.f11612) {
                            try {
                                this.f11612.m8439();
                            } finally {
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } finally {
                this.f11602 = null;
                this.f11599 = null;
            }
        } catch (q80 e) {
            e = e;
            if (this.f11604.get() == 107) {
                e = new q80(107, m8151().getString(R.string.download_canceled));
            } else if (this.f11604.get() == 106 || this.f11604.get() == 100) {
                e = new q80(106, m8151().getString(R.string.download_paused));
            }
            m8147(e);
        }
        return;
        i2++;
    }

    /* renamed from: ۥۡ۬ۗ */
    public abstract void mo5401(DownloadInfo downloadInfo, ThreadInfo threadInfo);

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final boolean m8144() {
        return this.f11593.isAudioVideo() && this.f11611.f1796 == 1;
    }

    /* renamed from: ۦۖۗ */
    public abstract boolean mo5402();

    /* renamed from: ۦۖۘ */
    public abstract int mo5403();

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final long m8145() {
        DownloadInfo downloadInfo = this.f11593;
        return downloadInfo.isAudioVideo() ? downloadInfo.getAvTypeLength(this.f11611.f1796) : downloadInfo.getLength();
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final w52 m8146(URL url, String str, String str2, String str3, String str4, int i2, boolean z, boolean z2) {
        z42 z42Var = new z42();
        z42Var.m10302(url);
        if (!d43.m4749(str)) {
            z42Var.m10306("Cookie", str);
        }
        if (!d43.m4749(str2)) {
            z42Var.m10306("Authorization", str2);
        }
        d43.m4308(url, z42Var, str4);
        z42Var.m10306("Accept", "*/*");
        if (!d43.m4749(str3)) {
            z42Var.m10306(LightningView.HEADER_REFERER, str3);
            z42Var.m10306("Origin", d43.m4615(str3));
        }
        if (i2 == 1) {
            z42Var.m10306("fs", HomeTabInfo.ALL_FRAG_POS);
        }
        DownloadInfo downloadInfo = this.f11593;
        Map<String, String> additionalHeadersMap = downloadInfo.getAdditionalHeadersMap();
        if (downloadInfo.isAudioVideo() && !d43.m4273(d43.m4508(url.toString()), d43.m4508(downloadInfo.getUri()))) {
            additionalHeadersMap = d43.m4523(additionalHeadersMap);
        }
        d43.m4342(z42Var, additionalHeadersMap);
        boolean equalsIgnoreCase = "null".equalsIgnoreCase(str4);
        TreeMap treeMap = z42Var.f17140;
        if (equalsIgnoreCase) {
        }
        z42Var.m10306("Cache-Control", "no-cache, no-store, must-revalidate");
        z42Var.m10306("Pragma", "no-cache");
        for (Map.Entry entry : mo5408(this.f11611, z).entrySet()) {
            z42Var.m10306((String) entry.getKey(), entry.getValue() == null ? "" : (String) entry.getValue());
        }
        if (z2) {
        }
        xm mo8060 = d43.m4589(downloadInfo.isProxy()).mo8060(z42Var.m10313());
        this.f11602 = mo8060;
        try {
            return mo8060.execute();
        } catch (IOException e) {
            this.m8153();
            throw e;
        }
    }

    /* renamed from: ۦۖۛ */
    public abstract int mo5404();

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final void m8147(q80 q80Var) {
        int i2 = q80Var.f12082;
        if (i2 == 106) {
            this.f11606.set(106);
            synchronized (this.f11612) {
                this.f11612.m8437();
            }
            return;
        }
        if (i2 == 107) {
            this.f11606.set(107);
            synchronized (this.f11612) {
                this.f11612.m8444();
            }
            return;
        }
        if (!this.f11593.isAudioVideo()) {
            this.f11606.set(q80Var.f12082);
        }
        synchronized (this.f11612) {
            if (this.f11593.isAudioVideo()) {
                this.f11606.set(q80Var.f12082);
            }
            this.f11612.m8440(q80Var, this.f11606.get(), this);
        }
    }

    /* renamed from: ۦۖ۟ */
    public abstract int mo5405();

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final java.lang.Boolean m8148(boolean r39) {
        /*
            Method dump skipped, instructions count: 4624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i.pa0.m8148(boolean):java.lang.Boolean");
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final oa0 m8149(w52 w52Var) {
        if (!mo5402() && (this instanceof fn1)) {
            ThreadInfo threadInfo = this.f11611;
            if (threadInfo.f1788 > 0) {
                try {
                    return m8142(w52Var.mo8313(), w52Var.request().m10281("Range"), w52Var.header("Content-Range"), w52Var.header("Content-Length"), Math.addExact(threadInfo.f1793, threadInfo.f1787), threadInfo.f1792, m8145());
                } catch (ArithmeticException unused) {
                }
            }
        }
        return null;
    }

    /* renamed from: ۦۖۢ */
    public abstract pa0 mo5406();

    /* renamed from: ۦۖۤ */
    public abstract long mo5407();

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final w52 m8150(URL url, String str, String str2, String str3, String str4, int i2, boolean z) {
        return m8146(url, str, str2, str3, str4, i2, z, false);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final Context m8151() {
        WeakReference weakReference = this.f11597;
        return weakReference.get() == null ? d43.f4112 : (Context) weakReference.get();
    }

    /* renamed from: ۦۖۧ */
    public abstract HashMap mo5408(ThreadInfo threadInfo, boolean z);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m8152() {
        AtomicBoolean atomicBoolean = this.f11596;
        if (atomicBoolean.get()) {
            atomicBoolean.set(false);
            throw new q80(148, m8151().getString(R.string.download_stopped_battery_level_below_x, Integer.valueOf(d43.m4567(m8151()).f11160)));
        }
        AtomicBoolean atomicBoolean2 = this.f11598;
        if (atomicBoolean2.get()) {
            atomicBoolean2.set(false);
            throw new q80(162, m8151().getString(R.string.data_usage_exceeded_current_session_disable_limit_reset_session_or_increase_limit));
        }
        AtomicBoolean atomicBoolean3 = this.f11595;
        if (atomicBoolean3.get()) {
            atomicBoolean3.set(false);
            if (!this.f11593.isWifiOk(m8151())) {
                throw new q80(128, m8151().getString(R.string.wifi_not_connected));
            }
        }
    }

    /* renamed from: ۦۖ۫ */
    public abstract void mo5409(DownloadInfo downloadInfo, ThreadInfo threadInfo);

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m8153() {
        AtomicInteger atomicInteger = this.f11604;
        if (atomicInteger.get() == 107) {
            throw new q80(107, m8151().getString(R.string.download_canceled));
        }
        if (atomicInteger.get() == 106 || atomicInteger.get() == 100) {
            m8161();
            throw new q80(106, m8151().getString(R.string.download_paused));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00cd, code lost:
    
        if (r12 <= 0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0278, code lost:
    
        if (r0.f1788 > 0) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x02a4, code lost:
    
        if (r26.f11611.f1787 == r6) goto L142;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x026c A[Catch: all -> 0x02b9, TryCatch #11 {all -> 0x02b9, blocks: (B:36:0x0238, B:39:0x0262, B:41:0x026c, B:43:0x0272, B:46:0x0291, B:48:0x029a, B:50:0x029e, B:63:0x027a, B:66:0x0282, B:68:0x028a, B:71:0x0242, B:73:0x024a), top: B:35:0x0238 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x029a A[Catch: all -> 0x02b9, TryCatch #11 {all -> 0x02b9, blocks: (B:36:0x0238, B:39:0x0262, B:41:0x026c, B:43:0x0272, B:46:0x0291, B:48:0x029a, B:50:0x029e, B:63:0x027a, B:66:0x0282, B:68:0x028a, B:71:0x0242, B:73:0x024a), top: B:35:0x0238 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0242 A[Catch: all -> 0x02b9, TryCatch #11 {all -> 0x02b9, blocks: (B:36:0x0238, B:39:0x0262, B:41:0x026c, B:43:0x0272, B:46:0x0291, B:48:0x029a, B:50:0x029e, B:63:0x027a, B:66:0x0282, B:68:0x028a, B:71:0x0242, B:73:0x024a), top: B:35:0x0238 }] */
    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m8154(w52 w52Var, ByteArrayOutputStream byteArrayOutputStream, InputStream inputStream, int i2, boolean z, oa0 oa0Var) {
        long addExact;
        Throwable th;
        q61 q61Var;
        DownloadInfo downloadInfo;
        int m7443;
        long j;
        boolean z2;
        String dir;
        String name;
        q61 m8433;
        String str;
        boolean z3;
        long j2;
        if (oa0Var != null) {
            try {
                addExact = Math.addExact(this.f11611.f1787, oa0Var.f10638);
            } catch (ArithmeticException e) {
                throw new q80(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, new IOException("Invalid length returned from server", e));
            }
        } else {
            addExact = -1;
        }
        long j3 = addExact;
        try {
            if (mo5402()) {
                this.f11611.O = w52Var.getContentEncoding();
            }
            if ((!mo5402() || !this.f11611.f1798) && i2 != 206) {
                ThreadInfo threadInfo = this.f11611;
                long j4 = threadInfo.f1787;
                threadInfo.f1787 = 0L;
                qc0 qc0Var = this.f11612;
                int i3 = threadInfo.f1790;
                synchronized (qc0Var.f12204) {
                    try {
                        qc0Var.m8409(i3);
                        mz m9257 = t80.m9252().m9257();
                        ThreadInfo threadInfo2 = this.f11611;
                        downloadInfo = this.f11593;
                        m7443 = m9257.m7443(downloadInfo, threadInfo2);
                    } finally {
                    }
                }
                if (m7443 < 0 && j4 > 0) {
                    this.f11611.f1787 = j4;
                    throw new q80(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, new IOException("Part restart not saved"));
                }
                if (j4 > 0) {
                    DownloadInfo downloadInfo2 = this.f11593;
                    downloadInfo2.setFinished(downloadInfo2.getFinished() - j4);
                }
                if (this.f11593.isM3u8()) {
                    d43.m4616(this.f11593, this.f11611).m7000();
                }
            }
            long j5 = (this.f11593.isM3u8() ? 0L : this.f11611.f1793) + this.f11611.f1787;
            if (!this.f11593.isM3u8()) {
                ThreadInfo threadInfo3 = this.f11611;
                if (!d43.m4749(threadInfo3.f1802)) {
                    j = threadInfo3.f1789;
                }
            }
            j = 0;
            long j6 = j5 + j;
            try {
                try {
                    boolean isM3u8 = this.f11593.isM3u8();
                    DownloadInfo downloadInfo3 = this.f11593;
                    z2 = true;
                    if (isM3u8) {
                        String m4607 = d43.m4607(downloadInfo3, this.f11611);
                        qc0 qc0Var2 = this.f11612;
                        StringBuilder sb = new StringBuilder();
                        sb.append(this.f11593.getDir());
                        sb.append(this.f11593.isOldPartsType() ? "" : "/.tmp");
                        m8433 = qc0Var2.m8433(j6, sb.toString(), m4607);
                        if (j6 == 0) {
                            try {
                                ThreadInfo threadInfo4 = this.f11611;
                                if (threadInfo4.f1787 <= 0 && threadInfo4.f1788 > PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE && d43.m4567(m8151()).f11094 && !d43.m4271(m8151(), this.f11593.getDir()) && m8433.m8354() <= 0) {
                                    try {
                                        long j7 = this.f11611.f1788 / PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                                        byte[] bArr = new byte[1];
                                        long j8 = 0;
                                        j2 = j6;
                                        int i4 = 0;
                                        while (i4 < j7) {
                                            try {
                                                m8153();
                                                long j9 = j8 + PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                                                m8433.m8355(j8 + 262143);
                                                m8433.m8353(1, bArr);
                                                i4++;
                                                j8 = j9;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                d43.m4387(m8433);
                                                StringBuilder sb2 = new StringBuilder();
                                                sb2.append(this.f11593.getDir());
                                                sb2.append(this.f11593.isOldPartsType() ? "" : "/.tmp");
                                                d43.m4407(sb2.toString(), m4607);
                                                if (!(th instanceof q80) || (th.f12082 != 107 && th.f12082 != 106)) {
                                                    qc0 qc0Var3 = this.f11612;
                                                    StringBuilder sb3 = new StringBuilder();
                                                    sb3.append(this.f11593.getDir());
                                                    sb3.append(this.f11593.isOldPartsType() ? "" : "/.tmp");
                                                    m8433 = qc0Var3.m8433(j2, sb3.toString(), m4607);
                                                }
                                                q61Var = m8433;
                                                if (!this.f11593.isM3u8()) {
                                                }
                                                this.O = str;
                                                this.f11607 = q61Var;
                                                if (mo5402()) {
                                                }
                                                if (!mo5402()) {
                                                }
                                                z3 = false;
                                                m8156(byteArrayOutputStream, inputStream, z3, q61Var, j3);
                                                if (oa0Var != null) {
                                                }
                                                z2 = false;
                                                m8155();
                                                this.f11607 = null;
                                                try {
                                                    b23.m3625(inputStream);
                                                    b23.m3625(q61Var);
                                                } catch (Exception e2) {
                                                    e2.printStackTrace();
                                                }
                                                return z2;
                                            }
                                        }
                                        m8433.m8355(this.f11611.f1788 - 1);
                                        m8433.m8353(1, bArr);
                                        m8433.m8355(0L);
                                        m8153();
                                    } catch (Throwable th3) {
                                        th = th3;
                                        j2 = j6;
                                    }
                                }
                            } catch (q80 e3) {
                                throw e3;
                            } catch (Exception e4) {
                                e = e4;
                                if (d43.m4658(e)) {
                                    throw new q80(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowActionBarOverlay, e);
                                }
                                if (!d43.m4749(e.getMessage())) {
                                    String message = e.getMessage();
                                    Locale locale = Locale.ROOT;
                                    if (message.toLowerCase(locale).contains("permission denied")) {
                                        throw new q80(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowActionModeOverlay, e);
                                    }
                                    if (e.getMessage().toLowerCase(locale).contains("read-only file system") || e.getMessage().toLowerCase(locale).contains("read only file system") || e.getMessage().toLowerCase(locale).contains("readonly file system")) {
                                        throw new q80(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedWidthMinor, e);
                                    }
                                    if (e instanceof FileNotFoundException) {
                                        throw new q80(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedHeightMajor, e);
                                    }
                                }
                                throw new q80(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, e);
                            }
                        }
                    } else {
                        boolean isAudioVideo = downloadInfo3.isAudioVideo();
                        qc0 qc0Var4 = this.f11612;
                        if (isAudioVideo) {
                            dir = this.f11593.getDir() + "/.tmp";
                            name = this.f11593.getAvTempFile(this.f11611.f1796).f9191.getName();
                        } else {
                            dir = this.f11593.getDir();
                            name = this.f11593.getName();
                        }
                        m8433 = qc0Var4.m8433(j6, dir, name);
                    }
                    q61Var = m8433;
                } catch (Throwable th4) {
                    th = th4;
                    q61Var = downloadInfo;
                }
                try {
                    if (!this.f11593.isM3u8()) {
                        str = null;
                    } else if (this.f11593.isAudioVideo()) {
                        str = "av" + this.f11611.f1796;
                    } else {
                        str = "file";
                    }
                    this.O = str;
                    this.f11607 = q61Var;
                    if (mo5402()) {
                        ThreadInfo threadInfo5 = this.f11611;
                        if (threadInfo5.f1798) {
                        }
                    }
                    if (!mo5402() || (!z && (w52Var.mo8313() != 206 || this.f11594 <= 1))) {
                        z3 = false;
                        m8156(byteArrayOutputStream, inputStream, z3, q61Var, j3);
                        if (oa0Var != null && oa0Var.f10639) {
                        }
                        z2 = false;
                        m8155();
                        this.f11607 = null;
                        b23.m3625(inputStream);
                        b23.m3625(q61Var);
                        return z2;
                    }
                    z3 = true;
                    m8156(byteArrayOutputStream, inputStream, z3, q61Var, j3);
                    if (oa0Var != null) {
                    }
                    z2 = false;
                    m8155();
                    this.f11607 = null;
                    b23.m3625(inputStream);
                    b23.m3625(q61Var);
                    return z2;
                } catch (Throwable th5) {
                    th = th5;
                    m8155();
                    this.f11607 = null;
                    try {
                        b23.m3625(inputStream);
                        b23.m3625(q61Var);
                        throw th;
                    } catch (Exception e5) {
                        e5.printStackTrace();
                        throw th;
                    }
                }
            } catch (q80 e6) {
                throw e6;
            } catch (Exception e7) {
                e = e7;
            }
        } catch (Throwable th6) {
            th = th6;
            q61Var = null;
            m8155();
            this.f11607 = null;
            b23.m3625(inputStream);
            b23.m3625(q61Var);
            throw th;
        }
    }

    /* renamed from: ۦۗۚ */
    public abstract void mo5410(DownloadInfo downloadInfo, ThreadInfo threadInfo);

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final boolean m8155() {
        q61 q61Var = this.f11607;
        if (q61Var != null && this.f11608) {
            this.f11608 = false;
            try {
                RandomAccessFile randomAccessFile = (RandomAccessFile) q61Var.f12052;
                (randomAccessFile != null ? randomAccessFile.getFD() : ((ec) ((q61) q61Var.f12053).f12053).getFD()).sync();
            } catch (Throwable th) {
                if (!m8143(th)) {
                    this.f11601 = th;
                }
            }
        }
        return this.f11601 == null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x00f0, code lost:
    
        if (r3 == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x012f, code lost:
    
        throw new java.io.IOException("Invalid length returned from server");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00ab A[Catch: Exception -> 0x01e3, all -> 0x0264, TryCatch #6 {all -> 0x0264, blocks: (B:9:0x0099, B:10:0x009b, B:12:0x00a1, B:14:0x00ab, B:15:0x00ad, B:21:0x00c7, B:97:0x00d2, B:101:0x00df, B:103:0x00e5, B:106:0x00f2, B:108:0x00fa, B:111:0x00ec, B:116:0x0105, B:43:0x017a, B:45:0x0180, B:48:0x018f, B:49:0x0192, B:51:0x0193, B:117:0x010a, B:118:0x0111, B:27:0x0119, B:29:0x0121, B:32:0x0128, B:33:0x012f, B:37:0x0132, B:40:0x0140, B:42:0x0144, B:55:0x019e, B:58:0x01b9, B:67:0x01e7, B:69:0x01eb, B:70:0x01f1, B:72:0x01f5, B:75:0x01fd, B:77:0x0207, B:79:0x0219, B:81:0x0223, B:82:0x024d, B:83:0x024e, B:85:0x0254, B:86:0x025b, B:87:0x025c, B:88:0x0263, B:131:0x00c3), top: B:8:0x0099 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0180 A[Catch: all -> 0x0264, TryCatch #6 {all -> 0x0264, blocks: (B:9:0x0099, B:10:0x009b, B:12:0x00a1, B:14:0x00ab, B:15:0x00ad, B:21:0x00c7, B:97:0x00d2, B:101:0x00df, B:103:0x00e5, B:106:0x00f2, B:108:0x00fa, B:111:0x00ec, B:116:0x0105, B:43:0x017a, B:45:0x0180, B:48:0x018f, B:49:0x0192, B:51:0x0193, B:117:0x010a, B:118:0x0111, B:27:0x0119, B:29:0x0121, B:32:0x0128, B:33:0x012f, B:37:0x0132, B:40:0x0140, B:42:0x0144, B:55:0x019e, B:58:0x01b9, B:67:0x01e7, B:69:0x01eb, B:70:0x01f1, B:72:0x01f5, B:75:0x01fd, B:77:0x0207, B:79:0x0219, B:81:0x0223, B:82:0x024d, B:83:0x024e, B:85:0x0254, B:86:0x025b, B:87:0x025c, B:88:0x0263, B:131:0x00c3), top: B:8:0x0099 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0193 A[Catch: all -> 0x0264, TRY_LEAVE, TryCatch #6 {all -> 0x0264, blocks: (B:9:0x0099, B:10:0x009b, B:12:0x00a1, B:14:0x00ab, B:15:0x00ad, B:21:0x00c7, B:97:0x00d2, B:101:0x00df, B:103:0x00e5, B:106:0x00f2, B:108:0x00fa, B:111:0x00ec, B:116:0x0105, B:43:0x017a, B:45:0x0180, B:48:0x018f, B:49:0x0192, B:51:0x0193, B:117:0x010a, B:118:0x0111, B:27:0x0119, B:29:0x0121, B:32:0x0128, B:33:0x012f, B:37:0x0132, B:40:0x0140, B:42:0x0144, B:55:0x019e, B:58:0x01b9, B:67:0x01e7, B:69:0x01eb, B:70:0x01f1, B:72:0x01f5, B:75:0x01fd, B:77:0x0207, B:79:0x0219, B:81:0x0223, B:82:0x024d, B:83:0x024e, B:85:0x0254, B:86:0x025b, B:87:0x025c, B:88:0x0263, B:131:0x00c3), top: B:8:0x0099 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m8156(ByteArrayOutputStream byteArrayOutputStream, InputStream inputStream, boolean z, q61 q61Var, long j) {
        long j2;
        boolean z2;
        int i2;
        byte[] bArr;
        int i3;
        int read;
        long j3;
        boolean z3;
        long j4;
        qc0 qc0Var;
        ThreadInfo threadInfo;
        ?? r4 = 1;
        int i4 = 0;
        boolean z4 = this.f11611.f1787 > 0;
        this.f11608 = true;
        try {
            if (byteArrayOutputStream != null) {
                try {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    int length = byteArray.length;
                    if (length > 0) {
                        if (j >= 0) {
                            long j5 = this.f11611.f1787;
                            if (j5 > j || length > j - j5) {
                                throw new IOException("Invalid length returned from server");
                            }
                        }
                        q61Var.m8353(length, byteArray);
                        long j6 = length;
                        this.f11611.f1787 += j6;
                        this.f11593.addFinished(j6);
                        m8157(false);
                        qc0 qc0Var2 = this.f11612;
                        ThreadInfo threadInfo2 = this.f11611;
                        j2 = 0;
                        qc0Var2.m8438(threadInfo2.f1790, threadInfo2.f1787, threadInfo2.f1788, this.f11593.getFinished(), this.f11593.getLength(), j6);
                        z2 = true;
                        this.f11603 = inputStream;
                        i2 = 8192;
                        bArr = new byte[8192];
                        while (true) {
                            m8152();
                            m8153();
                            try {
                                if (this.f11612.f12194.shouldLimitSpeed()) {
                                    i3 = i2;
                                } else {
                                    synchronized (this.f11612) {
                                        try {
                                            i3 = this.f11612.m8432();
                                            if (i3 <= 0) {
                                                try {
                                                    this.f11612.wait(1L);
                                                } catch (Exception unused) {
                                                }
                                            }
                                        } finally {
                                        }
                                    }
                                    r4 = 1;
                                    i4 = 0;
                                    i2 = 8192;
                                }
                                read = inputStream.read(bArr, i4, i3);
                                if (read != -1) {
                                    int i5 = (j < j2 || this.f11611.f1787 == j) ? i4 : r4;
                                    if (j < j2) {
                                        if (!mo5402()) {
                                            if (this.f11594 <= r4) {
                                            }
                                            ThreadInfo threadInfo3 = this.f11611;
                                            j3 = threadInfo3.f1788;
                                            if (j3 > j2) {
                                                i4 = r4;
                                            }
                                        } else if (this.f11611.f1798) {
                                            ThreadInfo threadInfo32 = this.f11611;
                                            j3 = threadInfo32.f1788;
                                            if (j3 > j2 && threadInfo32.f1787 < j3) {
                                                i4 = r4;
                                            }
                                        }
                                    }
                                    if (i5 != 0 || i4 != 0) {
                                        throw new IOException("Unexpected EOF");
                                    }
                                    m8157(r4);
                                } else {
                                    if (read > 0) {
                                        z2 = r4;
                                    }
                                    if (j >= j2) {
                                        long j7 = this.f11611.f1787;
                                        if (j7 > j || read > j - j7) {
                                            break;
                                        }
                                    }
                                    if (z) {
                                        ThreadInfo threadInfo4 = this.f11611;
                                        long j8 = threadInfo4.f1787;
                                        long j9 = read + j8;
                                        long j10 = threadInfo4.f1788;
                                        if (j9 > j10) {
                                            int i6 = (int) (j10 - j8);
                                            if (i6 > 0) {
                                                q61Var.m8353(i6, bArr);
                                                long j11 = i6;
                                                this.f11611.f1787 += j11;
                                                this.f11593.addFinished(j11);
                                                m8157(r4);
                                                qc0 qc0Var3 = this.f11612;
                                                ThreadInfo threadInfo5 = this.f11611;
                                                qc0Var3.m8438(threadInfo5.f1790, threadInfo5.f1787, threadInfo5.f1788, this.f11593.getFinished(), this.f11593.getLength(), j11);
                                            }
                                        }
                                    }
                                    try {
                                        q61Var.m8353(read, bArr);
                                        j4 = read;
                                        this.f11611.f1787 += j4;
                                        this.f11593.addFinished(j4);
                                        m8157(false);
                                        qc0Var = this.f11612;
                                        threadInfo = this.f11611;
                                        z3 = z2;
                                    } catch (Exception e) {
                                        e = e;
                                        z3 = z2;
                                    }
                                    try {
                                        qc0Var.m8438(threadInfo.f1790, threadInfo.f1787, threadInfo.f1788, this.f11593.getFinished(), this.f11593.getLength(), j4);
                                        z2 = z3;
                                        r4 = 1;
                                        i4 = 0;
                                        i2 = 8192;
                                    } catch (Exception e2) {
                                        e = e2;
                                        z2 = z3;
                                        try {
                                            m8161();
                                        } catch (Throwable unused2) {
                                        }
                                        if (!(e instanceof q80)) {
                                            m8152();
                                            m8153();
                                        }
                                        if (!(e instanceof ProtocolException) || mo5402() || z2 || TextUtils.isEmpty(e.getMessage()) || !e.getMessage().toLowerCase(Locale.ROOT).contains("end of stream") || !d43.m4660(m8151())) {
                                            if (!d43.m4658(e)) {
                                                throw new q80(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, e);
                                            }
                                            throw new q80(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowActionBarOverlay, e);
                                        }
                                        throw new q80(161, m8151().getString(R.string.server_error) + ": " + e.getMessage());
                                    }
                                }
                            } catch (Exception e3) {
                                e = e3;
                            }
                        }
                        if (m8155()) {
                            Throwable th = this.f11601;
                            throw new q80(d43.m4658(th) ? me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowActionBarOverlay : me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, th);
                        }
                        mo5410(this.f11593, this.f11611);
                        return;
                    }
                } catch (Throwable th2) {
                    try {
                        if (m8155()) {
                            mo5410(this.f11593, this.f11611);
                        }
                    } catch (Throwable unused3) {
                    }
                    if (!d43.m4658(th2)) {
                        throw new q80(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, th2);
                    }
                    throw new q80(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowActionBarOverlay, th2);
                }
            }
            bArr = new byte[8192];
            while (true) {
                m8152();
                m8153();
                if (this.f11612.f12194.shouldLimitSpeed()) {
                }
                read = inputStream.read(bArr, i4, i3);
                if (read != -1) {
                }
                r4 = 1;
                i4 = 0;
                i2 = 8192;
            }
            if (m8155()) {
            }
        } finally {
            this.f11603 = null;
        }
        j2 = 0;
        z2 = false;
        this.f11603 = inputStream;
        i2 = 8192;
    }

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final void m8157(boolean z) {
        int i2;
        if (mo5402()) {
            DownloadInfo downloadInfo = this.f11593;
            if (z) {
                int i3 = this.f11600;
                if (i3 >= 100) {
                    return;
                } else {
                    i2 = 100 - i3;
                }
            } else {
                ThreadInfo threadInfo = this.f11611;
                long j = threadInfo.f1788;
                if (j <= 0) {
                    return;
                }
                long j2 = threadInfo.f1787;
                r1 = j2 < j ? (int) ((j2 * 100) / j) : 100;
                int i4 = this.f11600;
                if (r1 == i4) {
                    return;
                } else {
                    i2 = r1 - i4;
                }
            }
            downloadInfo.incrementM3u8PartsStatusAndGet(i2);
            this.f11600 = r1;
        }
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final void m8158() {
        this.f11604.set(106);
        xm xmVar = this.f11602;
        if (xmVar != null) {
            try {
                xmVar.cancel();
            } catch (Throwable unused) {
            }
            this.f11602 = null;
        }
        Future future = this.f11599;
        if (future != null) {
            try {
                future.cancel(true);
            } catch (Throwable unused2) {
            }
            this.f11599 = null;
        }
        d43.m4387(this.f11603);
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final void m8159(boolean z) {
        this.f11610 = z;
    }

    /* renamed from: ۦۗۥ */
    public abstract pa0 mo5411(int i2);

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final boolean m8160(HashSet hashSet) {
        q61 q61Var = this.f11607;
        String str = this.O;
        if (q61Var != null && (str == null || !hashSet.contains(str))) {
            try {
                RandomAccessFile randomAccessFile = (RandomAccessFile) q61Var.f12052;
                (randomAccessFile != null ? randomAccessFile.getFD() : ((ec) ((q61) q61Var.f12053).f12053).getFD()).sync();
                if (str != null) {
                    hashSet.add(str);
                }
            } catch (Throwable th) {
                if (this.f11607 == q61Var && !m8143(th)) {
                    this.f11601 = th;
                }
            }
        }
        return this.f11601 == null;
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final void m8161() {
        boolean m8155 = m8155();
        if (this.f11604.get() == 106) {
            qc0 qc0Var = this.f11612;
            ThreadInfo threadInfo = this.f11611;
            int i2 = threadInfo.f1790;
            long j = threadInfo.f1787;
            synchronized (qc0Var.f12204) {
                if (!qc0Var.f12206) {
                    qc0Var.m8409(i2);
                    HashMap hashMap = qc0Var.f12207;
                    if (m8155) {
                        hashMap.put(Integer.valueOf(i2), Long.valueOf(j));
                    } else {
                        hashMap.remove(Integer.valueOf(i2));
                    }
                    return;
                }
            }
        }
        if (m8155) {
            mo5410(this.f11593, this.f11611);
        }
    }

    /* renamed from: ۦۗۨ */
    public abstract pa0 mo5412(long j);

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final boolean m8162(w52 w52Var, boolean z) {
        if (!d43.m4567(m8151()).f11246) {
            long m4484 = d43.m4484(w52Var, false);
            ThreadInfo threadInfo = this.f11611;
            long j = threadInfo.f1792;
            long j2 = threadInfo.f1793;
            long j3 = threadInfo.f1787;
            if (((j + 1) - j2) - j3 != m4484 && (j - j2) - j3 != m4484) {
                String m10281 = w52Var.request().m10281("Range");
                if (!TextUtils.isEmpty(m10281) && (!m10281.equals("bytes=0-") || z)) {
                    String replace = m10281.replace("bytes=", "");
                    Locale locale = Locale.ROOT;
                    String trim = replace.toLowerCase(locale).trim();
                    String header = w52Var.header("Content-Range");
                    if (TextUtils.isEmpty(header)) {
                        return false;
                    }
                    int lastIndexOf = header.lastIndexOf(47);
                    if (lastIndexOf != -1) {
                        header = header.substring(0, lastIndexOf);
                    }
                    String lowerCase = header.toLowerCase(locale);
                    if (!lowerCase.contains(" " + trim)) {
                        if (!lowerCase.contains(" " + (threadInfo.f1793 + threadInfo.f1787) + "-" + (threadInfo.f1792 + 1))) {
                            if (threadInfo.f1792 + 1 != m8145()) {
                                return false;
                            }
                            if (!lowerCase.contains(" " + (threadInfo.f1793 + threadInfo.f1787) + "-" + (threadInfo.f1792 - 1))) {
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
}
