package i;

import acr.browser.lightning.utils.IBadFilter;
import acr.browser.lightning.view.Barcode;
import acr.browser.lightning.view.BookmarksWriter;
import android.app.KeyguardManager;
import android.app.Notification;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Typeface;
import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.fingerprint.FingerprintManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import androidx.core.graphics.drawable.IconCompat;
import androidx.viewpager2.widget.ViewPager2;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.Torrent;
import com.dropbox.core.util.IOUtil;
import com.turbr00t.idm.R;
import idm.internet.download.manager.MainActivity;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.channels.FileLock;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import kotlin.reflect.KClass;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class p7 implements zf2, li1, i2 {

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static p7 f11543;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final Object f11544 = new Object();

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public Object f11545;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f11546;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Object f11547;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Object f11548;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Object f11549;

    public p7(int i2) {
        Object arrayDeque;
        this.f11546 = i2;
        if (i2 == 7) {
            this.f11549 = new ArrayDeque();
            this.f11548 = new ArrayDeque();
            arrayDeque = new ArrayDeque();
        } else {
            if (i2 == 14) {
                return;
            }
            if (i2 != 18) {
                this.f11547 = new Handler(Looper.getMainLooper());
                this.f11549 = new fd1(15);
                this.f11548 = Executors.newCachedThreadPool();
                ls0 ls0Var = new ls0();
                ph0 clone = ls0Var.f9136.clone();
                clone.f11696 = true;
                ls0Var.f9136 = clone;
                this.f11545 = new y92(ls0Var);
                return;
            }
            this.f11547 = new HashMap();
            this.f11549 = new HashSet();
            this.f11548 = new HashSet();
            arrayDeque = new HashMap();
        }
        this.f11545 = arrayDeque;
    }

    public p7(Context context) {
        this.f11546 = 1;
        File file = new File(context.getNoBackupFilesDir(), "download-service-work");
        this.f11547 = file;
        this.f11549 = new File(file, "lock");
        this.f11548 = new File(file, "state");
        this.f11545 = new File(file, "state.bak");
    }

    public p7(Context context, ActionMode.Callback callback) {
        this.f11546 = 16;
        this.f11549 = context;
        this.f11547 = callback;
        this.f11548 = new ArrayList();
        this.f11545 = new df2(0);
    }

    public p7(Context context, String str) {
        this.f11546 = 3;
        this.f11547 = str;
        new WeakHashMap();
        context = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f11549 = context;
        this.f11545 = new t80(context, 27);
        this.f11548 = new yr0(context, 4);
    }

    public p7(Typeface typeface, tl1 tl1Var) {
        int i2;
        int i3;
        int i4;
        int i5;
        this.f11546 = 11;
        this.f11545 = typeface;
        this.f11547 = tl1Var;
        this.f11548 = new ul1(Barcode.UPC_E);
        int m3971 = tl1Var.m3971(6);
        if (m3971 != 0) {
            int i6 = m3971 + tl1Var.f3719;
            i2 = ((ByteBuffer) tl1Var.f3721).getInt(((ByteBuffer) tl1Var.f3721).getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        this.f11549 = new char[i2 << 1];
        int m39712 = tl1Var.m3971(6);
        if (m39712 != 0) {
            int i7 = m39712 + tl1Var.f3719;
            i3 = ((ByteBuffer) tl1Var.f3721).getInt(((ByteBuffer) tl1Var.f3721).getInt(i7) + i7);
        } else {
            i3 = 0;
        }
        for (int i8 = 0; i8 < i3; i8++) {
            fw2 fw2Var = new fw2(this, i8);
            sl1 m5452 = fw2Var.m5452();
            int m39713 = m5452.m3971(4);
            Character.toChars(m39713 != 0 ? ((ByteBuffer) m5452.f3721).getInt(m39713 + m5452.f3719) : 0, (char[]) this.f11549, i8 << 1);
            sl1 m54522 = fw2Var.m5452();
            int m39714 = m54522.m3971(16);
            if (m39714 != 0) {
                int i9 = m39714 + m54522.f3719;
                i4 = ((ByteBuffer) m54522.f3721).getInt(((ByteBuffer) m54522.f3721).getInt(i9) + i9);
            } else {
                i4 = 0;
            }
            lt2.m6872(i4 > 0, "invalid metadata codepoint length");
            ul1 ul1Var = (ul1) this.f11548;
            sl1 m54523 = fw2Var.m5452();
            int m39715 = m54523.m3971(16);
            if (m39715 != 0) {
                int i10 = m39715 + m54523.f3719;
                i5 = ((ByteBuffer) m54523.f3721).getInt(((ByteBuffer) m54523.f3721).getInt(i10) + i10);
            } else {
                i5 = 0;
            }
            ul1Var.m9498(fw2Var, 0, i5 - 1);
        }
    }

    public p7(ViewPager2 viewPager2) {
        this.f11546 = 20;
        this.f11545 = viewPager2;
        this.f11547 = new q73(this, 0);
        this.f11549 = new q73(this, 1);
    }

    public p7(hd1 hd1Var, mg1 mg1Var, mi1 mi1Var, StringBuilder sb) {
        this.f11546 = 10;
        this.f11545 = hd1Var;
        this.f11547 = mg1Var;
        this.f11549 = mi1Var;
        this.f11548 = sb;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [android.content.Context, android.content.res.Resources] */
    /* JADX WARN: Type inference failed for: r9v8 */
    public p7(kq1 kq1Var) {
        ArrayList arrayList;
        int i2;
        ArrayList arrayList2;
        int i3;
        this.f11546 = 13;
        this.f11545 = new Bundle();
        this.f11548 = kq1Var;
        Context context = kq1Var.f8527;
        ArrayList arrayList3 = kq1Var.f8532;
        ArrayList arrayList4 = kq1Var.f8528;
        ArrayList arrayList5 = kq1Var.f8521;
        this.f11547 = context;
        Notification.Builder m8199 = pe2.m8199(context, kq1Var.f8533);
        this.f11549 = m8199;
        Notification notification = kq1Var.f8530;
        ?? r9 = 0;
        m8199.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(kq1Var.f8519).setContentText(kq1Var.f8520).setContentInfo(null).setContentIntent(kq1Var.f8524).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(kq1Var.f8522).setProgress(kq1Var.f8513, kq1Var.f8514, false);
        Notification.Builder builder = (Notification.Builder) this.f11549;
        IconCompat iconCompat = kq1Var.f8525;
        builder.setLargeIcon(iconCompat == null ? null : iconCompat.m2249(context));
        ((Notification.Builder) this.f11549).setSubText(null).setUsesChronometer(false).setPriority(kq1Var.f8523);
        Iterator it = kq1Var.f8526.iterator();
        while (it.hasNext()) {
            eq1 eq1Var = (eq1) it.next();
            IconCompat iconCompat2 = eq1Var.f5187;
            IconCompat iconCompat3 = iconCompat2;
            if (iconCompat2 == null) {
                int i4 = eq1Var.f5183;
                iconCompat3 = iconCompat2;
                if (i4 != 0) {
                    IconCompat m2245 = IconCompat.m2245(r9, "", i4);
                    eq1Var.f5187 = m2245;
                    iconCompat3 = m2245;
                }
            }
            boolean z = eq1Var.f5189;
            Bundle bundle = eq1Var.f5188;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(iconCompat3 != 0 ? iconCompat3.m2249(r9) : r9, eq1Var.f5184, eq1Var.f5186);
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            bundle2.putBoolean("android.support.allowGeneratedReplies", z);
            builder2.setAllowGeneratedReplies(z);
            bundle2.putInt("android.support.action.semanticAction", 0);
            int i5 = Build.VERSION.SDK_INT;
            i7.m6062(builder2);
            n7.m7468(builder2);
            if (i5 >= 31) {
                ip1.m6140(builder2);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", eq1Var.f5185);
            builder2.addExtras(bundle2);
            ((Notification.Builder) this.f11549).addAction(builder2.build());
            r9 = 0;
        }
        Bundle bundle3 = kq1Var.f8510;
        if (bundle3 != null) {
            ((Bundle) this.f11545).putAll(bundle3);
        }
        ((Notification.Builder) this.f11549).setShowWhen(kq1Var.f8515);
        ((Notification.Builder) this.f11549).setLocalOnly(kq1Var.f8518);
        ((Notification.Builder) this.f11549).setGroup(null);
        ((Notification.Builder) this.f11549).setSortKey(null);
        ((Notification.Builder) this.f11549).setGroupSummary(false);
        ((Notification.Builder) this.f11549).setCategory(kq1Var.f8517);
        ((Notification.Builder) this.f11549).setColor(kq1Var.f8511);
        ((Notification.Builder) this.f11549).setVisibility(kq1Var.f8512);
        ((Notification.Builder) this.f11549).setPublicVersion(null);
        ((Notification.Builder) this.f11549).setSound(notification.sound, notification.audioAttributes);
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                ((Notification.Builder) this.f11549).addPerson((String) it2.next());
            }
        }
        if (arrayList5.size() > 0) {
            Bundle bundle4 = kq1Var.m6571().getBundle("android.car.EXTENSIONS");
            bundle4 = bundle4 == null ? new Bundle() : bundle4;
            Bundle bundle5 = new Bundle(bundle4);
            Bundle bundle6 = new Bundle();
            int i6 = 0;
            while (i6 < arrayList5.size()) {
                String num = Integer.toString(i6);
                eq1 eq1Var2 = (eq1) arrayList5.get(i6);
                Bundle bundle7 = new Bundle();
                IconCompat iconCompat4 = eq1Var2.f5187;
                if (iconCompat4 != null || (i3 = eq1Var2.f5183) == 0) {
                    arrayList2 = arrayList4;
                } else {
                    arrayList2 = arrayList4;
                    iconCompat4 = IconCompat.m2245(null, "", i3);
                    eq1Var2.f5187 = iconCompat4;
                }
                Bundle bundle8 = eq1Var2.f5188;
                bundle7.putInt("icon", iconCompat4 != null ? iconCompat4.m2248() : 0);
                bundle7.putCharSequence(BookmarksWriter.TITLE, eq1Var2.f5184);
                bundle7.putParcelable("actionIntent", eq1Var2.f5186);
                Bundle bundle9 = bundle8 != null ? new Bundle(bundle8) : new Bundle();
                bundle9.putBoolean("android.support.allowGeneratedReplies", eq1Var2.f5189);
                bundle7.putBundle("extras", bundle9);
                bundle7.putParcelableArray("remoteInputs", null);
                bundle7.putBoolean("showsUserInterface", eq1Var2.f5185);
                bundle7.putInt("semanticAction", 0);
                bundle6.putBundle(num, bundle7);
                i6++;
                arrayList4 = arrayList2;
            }
            arrayList = arrayList4;
            bundle4.putBundle("invisible_actions", bundle6);
            bundle5.putBundle("invisible_actions", bundle6);
            kq1Var.m6571().putBundle("android.car.EXTENSIONS", bundle4);
            ((Bundle) this.f11545).putBundle("android.car.EXTENSIONS", bundle5);
        } else {
            arrayList = arrayList4;
        }
        ((Notification.Builder) this.f11549).setExtras(kq1Var.f8510);
        ((Notification.Builder) this.f11549).setRemoteInputHistory(null);
        int i7 = Build.VERSION.SDK_INT;
        pe2.m8190((Notification.Builder) this.f11549);
        pe2.m8203((Notification.Builder) this.f11549);
        pe2.m8201((Notification.Builder) this.f11549);
        pe2.m8202((Notification.Builder) this.f11549, kq1Var.f8534);
        pe2.m8182((Notification.Builder) this.f11549);
        if (!TextUtils.isEmpty(kq1Var.f8533)) {
            ((Notification.Builder) this.f11549).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        Iterator it3 = arrayList.iterator();
        if (it3.hasNext()) {
            it3.next().getClass();
            mw.m7332();
            throw null;
        }
        n7.m7473((Notification.Builder) this.f11549, kq1Var.f8529);
        n7.m7474((Notification.Builder) this.f11549);
        if (i7 < 31 || (i2 = kq1Var.f8531) == 0) {
            return;
        }
        ip1.m6137((Notification.Builder) this.f11549, i2);
    }

    public p7(l00 l00Var, List list) {
        this.f11546 = 5;
        this.f11545 = l00Var;
        this.f11547 = new co1();
        this.f11549 = ji.m6279();
        this.f11548 = lr.m6836(list);
    }

    public p7(m62 m62Var, ArrayList arrayList, HashSet hashSet, IBadFilter iBadFilter) {
        this.f11546 = 12;
        this.f11547 = m62Var;
        this.f11549 = arrayList;
        this.f11548 = hashSet;
        this.f11545 = iBadFilter;
    }

    public p7(mz mzVar, fd1 fd1Var) {
        this.f11546 = 17;
        mzVar.getClass();
        this.f11547 = mzVar;
        this.f11549 = fd1Var;
        this.f11548 = new Object();
        this.f11545 = new LinkedHashMap();
    }

    public p7(tx txVar, i00 i00Var, xb xbVar) {
        this.f11546 = 15;
        this.f11547 = txVar;
        this.f11549 = xbVar;
        this.f11548 = e10.m5033(Integer.MAX_VALUE, null, 6);
        this.f11545 = new mz(6, (byte) 0);
        a51 a51Var = (a51) txVar.mo5326().mo5993(p12.f11460);
        if (a51Var != null) {
            a51Var.mo3327(new cf2(i00Var, this));
        }
    }

    public p7(y63 y63Var, w63 w63Var, jy jyVar) {
        this.f11546 = 19;
        y63Var.getClass();
        w63Var.getClass();
        jyVar.getClass();
        this.f11547 = y63Var;
        this.f11549 = w63Var;
        this.f11548 = jyVar;
        this.f11545 = new fc2(2);
    }

    public p7(yr0 yr0Var) {
        this.f11546 = 2;
        Context context = yr0Var.f16945;
        this.f11545 = null;
        this.f11547 = yr0Var;
        int i2 = Build.VERSION.SDK_INT;
        this.f11549 = ph.m8209(context);
        this.f11548 = i2 <= 29 ? new tk0(context) : null;
    }

    public p7(Closeable closeable) {
        this.f11546 = 9;
        this.f11547 = closeable;
    }

    public p7(String str) {
        String m5277;
        String str2;
        this.f11546 = 8;
        if (str.charAt(0) != '/') {
            int indexOf = str.indexOf(47);
            if (indexOf <= 0) {
                jk.m6316("Invalid cosmetic domain matcher");
                throw null;
            }
            this.f11548 = str.substring(0, indexOf);
            this.f11545 = str.substring(indexOf);
            this.f11547 = null;
            this.f11549 = null;
            return;
        }
        int indexOf2 = str.indexOf("\\/");
        if (indexOf2 != -1) {
            m5277 = str.substring(1, indexOf2).concat("$");
            str2 = "^".concat(str.substring(indexOf2, str.length() - 1));
        } else {
            m5277 = f30.m5277(1, 1, str);
            str2 = null;
        }
        this.f11547 = Pattern.compile(m5277);
        this.f11549 = str2 != null ? Pattern.compile(str2) : null;
        this.f11548 = null;
        this.f11545 = null;
    }

    public p7(Socket socket) {
        this.f11546 = 6;
        this.f11547 = socket;
        this.f11549 = new AtomicInteger();
        this.f11548 = new g20(this);
        this.f11545 = new f20(this);
    }

    public p7(ArrayList arrayList, xw0 xw0Var, IBadFilter iBadFilter) {
        this.f11546 = 12;
        ArrayList arrayList2 = new ArrayList();
        this.f11549 = arrayList2;
        this.f11545 = iBadFilter;
        if (xw0Var.isCancelled()) {
            arrayList2.clear();
            this.f11547 = new m62(new ArrayList(0), new ArrayList(0), xw0Var);
        } else {
            this.f11547 = new m62(arrayList, arrayList2, xw0Var);
        }
        this.f11548 = new HashSet(arrayList2.size());
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            cp1 cp1Var = (cp1) it.next();
            if (xw0Var.isCancelled()) {
                return;
            } else {
                ((HashSet) this.f11548).add(Integer.valueOf(cp1.m4033(cp1Var.f3823 & (-262145), cp1Var.f3824, cp1Var.f3817, cp1Var.f3815, cp1Var.f3820, cp1Var.f3821, cp1Var.f3818, cp1Var.f3812)));
            }
        }
    }

    public p7(AtomicBoolean atomicBoolean, jg1 jg1Var) {
        this.f11546 = 4;
        this.f11548 = new ArrayList();
        this.f11545 = new ArrayList();
        this.f11547 = atomicBoolean;
        this.f11549 = jg1Var;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static p7 m8075(gb gbVar, IBadFilter iBadFilter) {
        ArrayList arrayList;
        HashSet hashSet;
        int m5514 = gbVar.m5514();
        m62 m7175 = (m5514 & 1) == 1 ? m62.m7175(gbVar, new ao1(3)) : new m62(new ArrayList(0), new ArrayList(0), new ao1(4));
        if ((m5514 & 2) == 2) {
            int m5510 = gbVar.m5510();
            arrayList = new ArrayList(m5510);
            for (int i2 = 0; i2 < m5510; i2++) {
                arrayList.add(cp1.m4030(gbVar));
            }
        } else {
            arrayList = new ArrayList(0);
        }
        if ((m5514 & 4) == 4) {
            int[] m5513 = gbVar.m5513();
            hashSet = new HashSet(m5513.length);
            for (int i3 : m5513) {
                hashSet.add(Integer.valueOf(i3));
            }
        } else {
            hashSet = new HashSet(0);
        }
        return new p7(m7175, arrayList, hashSet, iBadFilter);
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public static String m8076(String str) {
        return str == null ? "" : str.toUpperCase(Locale.ROOT);
    }

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public static void m8077(p7 p7Var, c22 c22Var, f22 f22Var, c22 c22Var2, int i2) {
        s70 s70Var;
        if ((i2 & 1) != 0) {
            c22Var = null;
        }
        if ((i2 & 2) != 0) {
            f22Var = null;
        }
        if ((i2 & 4) != 0) {
            c22Var2 = null;
        }
        p7Var.getClass();
        String str = ve3.f15212;
        boolean isShutdown = ((ThreadPoolExecutor) p7Var.m8081()).isShutdown();
        synchronized (p7Var) {
            if (f22Var != null) {
                if (!((ArrayDeque) p7Var.f11545).remove(f22Var)) {
                    throw new IllegalStateException("Call wasn't in-flight!");
                }
            }
            if (c22Var2 != null) {
                c22Var2.f3533.decrementAndGet();
                if (!((ArrayDeque) p7Var.f11548).remove(c22Var2)) {
                    throw new IllegalStateException("Call wasn't in-flight!");
                }
            }
            if (c22Var != null) {
                ((ArrayDeque) p7Var.f11549).add(c22Var);
                c22 m8082 = p7Var.m8082(((tw0) c22Var.f3534.f5335.f9495).f14279);
                if (m8082 != null) {
                    c22Var.f3533 = m8082.f3533;
                }
            }
            if ((f22Var != null || c22Var2 != null) && (isShutdown || ((ArrayDeque) p7Var.f11548).isEmpty())) {
                ((ArrayDeque) p7Var.f11545).isEmpty();
            }
            if (isShutdown) {
                List m6836 = lr.m6836((ArrayDeque) p7Var.f11549);
                ((ArrayDeque) p7Var.f11549).clear();
                s70Var = new s70(m6836);
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayDeque) p7Var.f11549).iterator();
                it.getClass();
                while (it.hasNext()) {
                    c22 c22Var3 = (c22) it.next();
                    if (((ArrayDeque) p7Var.f11548).size() >= 64) {
                        break;
                    }
                    if (c22Var3.f3533.get() < 5) {
                        it.remove();
                        c22Var3.f3533.incrementAndGet();
                        arrayList.add(c22Var3);
                        ((ArrayDeque) p7Var.f11548).add(c22Var3);
                    }
                }
                s70Var = new s70(arrayList);
            }
        }
        int size = s70Var.f13380.size();
        for (int i3 = 0; i3 < size; i3++) {
            c22 c22Var4 = (c22) s70Var.f13380.get(i3);
            if (c22Var4 != c22Var) {
                f22 f22Var2 = c22Var4.f3534;
            }
            if (isShutdown) {
                c22Var4.getClass();
                InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                interruptedIOException.initCause(null);
                f22 f22Var3 = c22Var4.f3534;
                f22Var3.m5265(interruptedIOException);
                c22Var4.f3532.onFailure(f22Var3, interruptedIOException);
            } else {
                ExecutorService m8081 = p7Var.m8081();
                c22Var4.getClass();
                f22 f22Var4 = c22Var4.f3534;
                f22Var4.f5334.f13028.getClass();
                try {
                    try {
                        ((ThreadPoolExecutor) m8081).execute(c22Var4);
                    } catch (RejectedExecutionException e) {
                        InterruptedIOException interruptedIOException2 = new InterruptedIOException("executor rejected");
                        interruptedIOException2.initCause(e);
                        f22 f22Var5 = c22Var4.f3534;
                        f22Var5.m5265(interruptedIOException2);
                        c22Var4.f3532.onFailure(f22Var5, interruptedIOException2);
                        p7 p7Var2 = f22Var4.f5334.f13028;
                        p7Var2.getClass();
                        m8077(p7Var2, null, null, c22Var4, 3);
                    }
                } catch (Throwable th) {
                    p7 p7Var3 = f22Var4.f5334.f13028;
                    p7Var3.getClass();
                    m8077(p7Var3, null, null, c22Var4, 3);
                    throw th;
                }
            }
        }
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static p7 m8078() {
        p7 p7Var = f11543;
        if (p7Var == null) {
            synchronized (p7.class) {
                p7Var = f11543;
                if (p7Var == null) {
                    p7Var = new p7(0);
                    f11543 = p7Var;
                }
            }
        }
        return p7Var;
    }

    public boolean O(cp1 cp1Var) {
        IBadFilter iBadFilter;
        return ((HashSet) this.f11548).contains(Integer.valueOf(cp1Var.m4042())) || ((iBadFilter = (IBadFilter) this.f11545) != null && iBadFilter.isBadFilter(cp1Var.m4042()));
    }

    @Override // i.zf2
    public fg2 getSource() {
        return (g20) this.f11548;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        StringBuilder sb = (StringBuilder) this.f11548;
        MainActivity mainActivity = ((hd1) this.f11545).f6590;
        mg1 mg1Var = (mg1) this.f11547;
        LinkedList linkedList = new LinkedList();
        for (int i2 = 0; i2 < mg1Var.getCount(); i2++) {
            lg1 lg1Var = (lg1) mg1Var.getItem(i2);
            if (lg1Var.f8975 && lg1Var.f8972) {
                linkedList.add(lg1Var);
            }
        }
        if (linkedList.size() == 0) {
            new ei1(mainActivity).title(mainActivity.getString(R.string.title_error) + "!").content(mainActivity.getString(R.string.select_files_to_download)).positiveText(mainActivity.getString(R.string.action_ok)).show();
            return;
        }
        ((mi1) this.f11549).dismiss();
        mi1Var.dismiss();
        if (linkedList.size() == 1) {
            lg1 lg1Var2 = (lg1) linkedList.get(0);
            String str = sb.toString() + "/" + lg1Var2.f8974;
            DownloadInfo downloadInfo = new DownloadInfo(true);
            downloadInfo.setUri(str);
            Torrent torrent = new Torrent();
            torrent.setHash(lg1Var2.f8973);
            torrent.setSequential(d43.m4567(mainActivity.getApplicationContext()).f11080);
            downloadInfo.setDefaultLimits(mainActivity.getApplicationContext());
            downloadInfo.setWifiOnly(d43.m4561(mainActivity.getApplicationContext(), false).f11001);
            downloadInfo.setProxy(d43.m4561(mainActivity.getApplicationContext(), false).m7973());
            downloadInfo.setDir(d43.m4505(mainActivity.getApplicationContext(), d43.m4567(mainActivity.getApplicationContext()).m7897(), 8, false));
            downloadInfo.setTorrent(torrent);
            mainActivity.m10799(downloadInfo, new AtomicBoolean(true), null, null);
        } else {
            ArrayList arrayList = new ArrayList();
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                arrayList.add(new p11(sb.toString() + "/" + ((lg1) it.next()).f8974, null, true));
            }
            new og1(mainActivity, true, 0, new HashSet(), arrayList, false, true, null, true).execute();
        }
        linkedList.clear();
    }

    public String toString() {
        if (this.f11546 != 6) {
            return super.toString();
        }
        String socket = ((Socket) this.f11547).toString();
        socket.getClass();
        return socket;
    }

    @Override // i.i2
    /* renamed from: ۥۡ۬ۗ */
    public boolean mo5973(j2 j2Var, Menu menu) {
        ActionMode.Callback callback = (ActionMode.Callback) this.f11547;
        fk2 m8107 = m8107(j2Var);
        df2 df2Var = (df2) this.f11545;
        Menu menu2 = (Menu) df2Var.get(menu);
        if (menu2 == null) {
            menu2 = new ll1((Context) this.f11549, (tk1) menu);
            df2Var.put(menu, menu2);
        }
        return callback.onCreateActionMode(m8107, menu2);
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public Object m8079(InputStreamReader inputStreamReader, Type type) {
        return ((y92) this.f11545).m10089(inputStreamReader, type);
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public Object m8080(String str, Type type) {
        return ((y92) this.f11545).O(str, type);
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public synchronized ExecutorService m8081() {
        ThreadPoolExecutor threadPoolExecutor;
        if (((ThreadPoolExecutor) this.f11547) == null) {
            this.f11547 = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new ue3(ve3.f15212 + " Dispatcher", false));
        }
        threadPoolExecutor = (ThreadPoolExecutor) this.f11547;
        threadPoolExecutor.getClass();
        return threadPoolExecutor;
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public c22 m8082(String str) {
        Iterator it = ((ArrayDeque) this.f11548).iterator();
        it.getClass();
        while (it.hasNext()) {
            c22 c22Var = (c22) it.next();
            if (y21.m9980(((tw0) c22Var.f3534.f5335.f9495).f14279, str)) {
                return c22Var;
            }
        }
        Iterator it2 = ((ArrayDeque) this.f11549).iterator();
        it2.getClass();
        while (it2.hasNext()) {
            c22 c22Var2 = (c22) it2.next();
            if (y21.m9980(((tw0) c22Var2.f3534.f5335.f9495).f14279, str)) {
                return c22Var2;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
    
        if (r7 == r2) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:?, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0063, code lost:
    
        if (r7 == r2) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m8083(cx cxVar) {
        qz qzVar;
        int i2;
        l00 l00Var = (l00) this.f11545;
        if (cxVar instanceof qz) {
            qzVar = (qz) cxVar;
            int i3 = qzVar.f12608;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                qzVar.f12608 = i3 - Integer.MIN_VALUE;
                Object obj = qzVar.f12607;
                i2 = qzVar.f12608;
                if (i2 != 0) {
                    qk0.m8597(obj);
                    List list = (List) this.f11548;
                    ux uxVar = ux.f14912;
                    if (list == null || list.isEmpty()) {
                        qzVar.f12606 = this;
                        qzVar.f12608 = 1;
                        obj = l00.m6650(l00Var, false, qzVar);
                    } else {
                        mf2 m6656 = l00Var.m6656();
                        tz tzVar = new tz(l00Var, this, null);
                        qzVar.f12606 = this;
                        qzVar.f12608 = 2;
                        obj = m6656.m7218(tzVar, qzVar);
                    }
                } else {
                    if (i2 != 1 && i2 != 2) {
                        jk.m6318("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = qzVar.f12606;
                    qk0.m8597(obj);
                }
                ((l00) this.f11545).f8729.m7147((lz) obj);
                return zw2.f17509;
            }
        }
        qzVar = new qz(this, cxVar);
        Object obj2 = qzVar.f12607;
        i2 = qzVar.f12608;
        if (i2 != 0) {
        }
        ((l00) this.f11545).f8729.m7147((lz) obj2);
        return zw2.f17509;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public synchronized void m8084(String str) {
        String m8076 = m8076(str);
        cs2 cs2Var = (cs2) ((HashMap) this.f11547).get(m8076);
        if (cs2Var != null) {
            int i2 = cs2Var.f3838 - 1;
            cs2Var.f3838 = i2;
            if (i2 <= 0) {
                cs2Var.f3838 = 0;
                if (cs2Var.f3837 == 0) {
                    ((HashMap) this.f11547).remove(m8076);
                }
                notifyAll();
            }
        }
    }

    @Override // i.zf2
    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public nf2 mo8085() {
        return (f20) this.f11545;
    }

    @Override // i.i2
    /* renamed from: ۦۖ۟ */
    public boolean mo5974(j2 j2Var, Menu menu) {
        ActionMode.Callback callback = (ActionMode.Callback) this.f11547;
        fk2 m8107 = m8107(j2Var);
        df2 df2Var = (df2) this.f11545;
        Menu menu2 = (Menu) df2Var.get(menu);
        if (menu2 == null) {
            menu2 = new ll1((Context) this.f11549, (tk1) menu);
            df2Var.put(menu, menu2);
        }
        return callback.onPrepareActionMode(m8107, menu2);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int m8086(int i2) {
        BiometricPrompt.CryptoObject m5624;
        Object invoke;
        BiometricManager biometricManager;
        yr0 yr0Var = (yr0) this.f11547;
        Boolean bool = (Boolean) this.f11545;
        if (bool == null) {
            if (Build.VERSION.SDK_INT >= 35 && (biometricManager = (BiometricManager) this.f11549) != null) {
                try {
                    qh.m8548(biometricManager, 65536);
                    bool = Boolean.TRUE;
                    this.f11545 = bool;
                } catch (SecurityException unused) {
                }
            }
            bool = Boolean.FALSE;
            this.f11545 = bool;
        }
        if (!bool.booleanValue() && i2 == 65536) {
            return 20;
        }
        int i3 = Build.VERSION.SDK_INT;
        int i4 = 0;
        if (i3 >= 30) {
            BiometricManager biometricManager2 = (BiometricManager) this.f11549;
            if (biometricManager2 != null) {
                int m8548 = qh.m8548(biometricManager2, i2);
                if (m8548 != 7) {
                    if (m8548 != 21) {
                        return m8548;
                    }
                }
                return i4;
            }
            return r2;
        }
        if (!qk0.m8588(i2)) {
            return -2;
        }
        if (i2 != 0) {
            Context context = yr0Var.f16945;
            if (((KeyguardManager) context.getSystemService(KeyguardManager.class)) != null) {
                if (!qk0.m8567(i2)) {
                    if (i3 != 29) {
                        return m8087();
                    }
                    if ((i2 & 255) == 255) {
                        BiometricManager biometricManager3 = (BiometricManager) this.f11549;
                        if (biometricManager3 != null) {
                            return ph.m8210(biometricManager3);
                        }
                    } else {
                        Method m8211 = ph.m8211();
                        if (m8211 != null && (m5624 = gi.m5624(gi.m5575())) != null) {
                            if (i3 == 29) {
                                try {
                                    invoke = m8211.invoke((BiometricManager) this.f11549, m5624);
                                } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused2) {
                                }
                            } else {
                                invoke = null;
                            }
                            if (invoke instanceof Integer) {
                                return ((Integer) invoke).intValue();
                            }
                        }
                        BiometricManager biometricManager4 = (BiometricManager) this.f11549;
                        r2 = biometricManager4 != null ? ph.m8210(biometricManager4) : 1;
                        String str = Build.MODEL;
                        if (Build.VERSION.SDK_INT < 30 && str != null) {
                            String[] stringArray = context.getResources().getStringArray(R.array.assume_strong_biometrics_models);
                            for (String str2 : stringArray) {
                                if (str.equals(str2)) {
                                    break;
                                }
                            }
                        }
                        if (r2 == 0) {
                            KeyguardManager keyguardManager = (KeyguardManager) yr0Var.f16945.getSystemService(KeyguardManager.class);
                            if (!(keyguardManager == null ? false : keyguardManager.isDeviceSecure())) {
                                i4 = this.m8087();
                            } else if (this.m8087() != 0) {
                                i4 = -1;
                            }
                        }
                    }
                    return r2;
                }
                KeyguardManager keyguardManager2 = (KeyguardManager) context.getSystemService(KeyguardManager.class);
                if (!(keyguardManager2 == null ? false : keyguardManager2.isDeviceSecure())) {
                    return 11;
                }
                return i4;
            }
        }
        return 12;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int m8087() {
        tk0 tk0Var = (tk0) this.f11548;
        if (tk0Var == null) {
            return 1;
        }
        Context context = tk0Var.f14139;
        FingerprintManager m9163 = sk0.m9163(context);
        if (m9163 == null || !sk0.m9162(m9163)) {
            return 12;
        }
        FingerprintManager m91632 = sk0.m9163(context);
        return (m91632 == null || !sk0.m9165(m91632)) ? 11 : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public synchronized boolean m8088(String str) {
        String m8076 = m8076(str);
        if (((HashSet) this.f11549).contains(m8076)) {
            ((HashSet) this.f11548).add(m8076);
            return false;
        }
        cs2 cs2Var = (cs2) ((HashMap) this.f11547).get(m8076);
        cs2 cs2Var2 = cs2Var;
        if (cs2Var == null) {
            Object obj = new Object();
            ((HashMap) this.f11547).put(m8076, obj);
            cs2Var2 = obj;
        }
        cs2Var2.f3838++;
        cs2Var2.f3839++;
        return true;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public void m8089() {
        try {
            m62 m62Var = (m62) this.f11547;
            if (m62Var != null) {
                m62Var.m7180();
            }
            ArrayList arrayList = (ArrayList) this.f11549;
            if (arrayList != null) {
                arrayList.clear();
            }
            HashSet hashSet = (HashSet) this.f11548;
            if (hashSet != null) {
                hashSet.clear();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public void m8090(sh2 sh2Var) {
        Runnable runnable;
        sh2Var.getClass();
        synchronized (this.f11548) {
            runnable = (Runnable) ((LinkedHashMap) this.f11545).remove(sh2Var);
        }
        if (runnable != null) {
            ((Handler) ((mz) this.f11547).f9939).removeCallbacks(runnable);
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public void m8091(lx0 lx0Var, lx0 lx0Var2, boolean z, AtomicBoolean atomicBoolean) {
        StringBuilder sb;
        m8110();
        File file = lx0Var.f9191;
        String m6995 = lx0.m6995(file);
        File file2 = lx0Var2.f9191;
        if (m6995.equals(lx0.m6995(file2))) {
            return;
        }
        if (lx0Var.m7023()) {
            if (!lx0Var2.m7014()) {
                m8110();
                if (!lx0Var2.m7027()) {
                    sb = new StringBuilder("Unable to create ");
                    vk0.m9708(f30.m5293(file2, sb));
                    return;
                }
                ((ArrayList) this.f11545).add(file2);
            }
            if (!lx0Var2.m7023()) {
                sb = new StringBuilder("Not a folder: ");
                vk0.m9708(f30.m5293(file2, sb));
                return;
            }
            if (z) {
                long m7020 = lx0Var.m7020();
                HashMap hashMap = d43.O;
                try {
                    if (lx0Var2.m7014()) {
                        file2.setLastModified(m7020);
                    }
                } catch (Throwable unused) {
                }
            }
            Iterator it = lx0Var.m7032(atomicBoolean).iterator();
            while (it.hasNext()) {
                lx0 lx0Var3 = (lx0) it.next();
                m8091(lx0Var3, new lx0(file2, lx0Var3.f9191.getName()), z, atomicBoolean);
            }
            return;
        }
        FileInputStream m7012 = lx0Var.m7012();
        try {
            if (m7012 == null) {
                throw new FileNotFoundException(file.getAbsolutePath());
            }
            m8110();
            boolean m7024 = lx0Var2.m7024();
            if (!m7024 && lx0Var2.m7014()) {
                throw new IOException("Not a file, so not replaced: " + file2.getAbsolutePath());
            }
            m8110();
            if (m7024 && !lx0Var2.m6999()) {
                throw new IOException("Unable to replace " + file2.getAbsolutePath());
            }
            m8110();
            FileOutputStream m7025 = lx0Var2.m7025(null);
            try {
                if (m7025 == null) {
                    throw new FileNotFoundException(file2.getAbsolutePath());
                }
                ((ArrayList) this.f11548).add(lx0Var2);
                byte[] bArr = new byte[IOUtil.DEFAULT_COPY_BUFFER_SIZE];
                while (true) {
                    int read = m7012.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    m8110();
                    m7025.write(bArr, 0, read);
                    long j = read;
                    kg1 kg1Var = ((jg1) this.f11549).f7802;
                    kg1Var.f8426 += j;
                    long currentTimeMillis = System.currentTimeMillis();
                    if (currentTimeMillis - kg1Var.f8424 > 500) {
                        kg1Var.f8424 = currentTimeMillis;
                        kg1Var.f8419.m7279((int) (kg1Var.f8426 / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID));
                    }
                }
                m7025.flush();
                if (z) {
                    m7025.getFD().sync();
                }
                m7025.close();
                m7012.close();
                if (z) {
                    long m70202 = lx0Var.m7020();
                    HashMap hashMap2 = d43.O;
                    try {
                        if (lx0Var2.m7014()) {
                            file2.setLastModified(m70202);
                        }
                    } catch (Throwable unused2) {
                    }
                }
            } finally {
            }
        } catch (Throwable th) {
            if (m7012 != null) {
                try {
                    m7012.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public void m8092(Context context, int i2, String str, String str2, boolean z) {
        ((fd1) this.f11549).m5366(context, i2, str, str2, z, 0);
    }

    @Override // i.i2
    /* renamed from: ۦۖ۫ */
    public boolean mo5975(j2 j2Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.f11547).onActionItemClicked(m8107(j2Var), new cl1((Context) this.f11549, (jk2) menuItem));
    }

    @Override // i.i2
    /* renamed from: ۦۖ۬ */
    public void mo5976(j2 j2Var) {
        ((ActionMode.Callback) this.f11547).onDestroyActionMode(m8107(j2Var));
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x005f, code lost:
    
        if (r9.mo4019(r0) != r3) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0071 A[Catch: all -> 0x008f, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x008f, blocks: (B:26:0x0061, B:30:0x0071), top: B:25:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Type inference failed for: r8v11, types: [i.zn1] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v7, types: [i.zn1] */
    /* JADX WARN: Type inference failed for: r8v8, types: [i.zn1] */
    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m8093(cx cxVar) {
        k72 k72Var;
        int i2;
        co1 co1Var;
        p7 p7Var;
        ?? r8;
        try {
            if (cxVar instanceof k72) {
                k72Var = (k72) cxVar;
                int i3 = k72Var.f8253;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    k72Var.f8253 = i3 - Integer.MIN_VALUE;
                    Object obj = k72Var.f8257;
                    i2 = k72Var.f8253;
                    zw2 zw2Var = zw2.f17509;
                    ux uxVar = ux.f14912;
                    if (i2 != 0) {
                        qk0.m8597(obj);
                        if (!(((xs) this.f11549).m6000() instanceof t11)) {
                            return zw2Var;
                        }
                        co1Var = (co1) this.f11547;
                        k72Var.f8254 = this;
                        k72Var.f8255 = co1Var;
                        k72Var.f8253 = 1;
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                jk.m6318("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            r8 = k72Var.f8255;
                            p7Var = k72Var.f8254;
                            try {
                                qk0.m8597(obj);
                                r8 = r8;
                                ((xs) p7Var.f11549).m5996(zw2Var);
                                r8.mo4021(null);
                                return zw2Var;
                            } catch (Throwable th) {
                                co1Var = r8;
                                th = th;
                                co1Var.mo4021(null);
                                throw th;
                            }
                        }
                        ?? r82 = k72Var.f8255;
                        p7 p7Var2 = k72Var.f8254;
                        qk0.m8597(obj);
                        co1Var = r82;
                        this = p7Var2;
                    }
                    if (((xs) this.f11549).m6000() instanceof t11) {
                        co1Var.mo4021(null);
                        return zw2Var;
                    }
                    k72Var.f8254 = this;
                    k72Var.f8255 = co1Var;
                    k72Var.f8253 = 2;
                    if (this.m8083(k72Var) != uxVar) {
                        p7Var = this;
                        r8 = co1Var;
                        ((xs) p7Var.f11549).m5996(zw2Var);
                        r8.mo4021(null);
                        return zw2Var;
                    }
                    return uxVar;
                }
            }
            if (((xs) this.f11549).m6000() instanceof t11) {
            }
        } catch (Throwable th2) {
            th = th2;
            co1Var.mo4021(null);
            throw th;
        }
        k72Var = new k72(this, cxVar);
        Object obj2 = k72Var.f8257;
        i2 = k72Var.f8253;
        zw2 zw2Var2 = zw2.f17509;
        ux uxVar2 = ux.f14912;
        if (i2 != 0) {
        }
    }

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public boolean m8094(String str, String str2, Object obj) {
        String valueOf = obj == null ? null : String.valueOf(obj);
        qt2 m9262 = ((t80) this.f11545).m9262();
        m9262.f12514 = 2;
        m9262.f12517 = (String) this.f11547;
        m9262.f12515 = str;
        return ((yr0) this.f11548).m10211(m9262.m8697(), valueOf, str2);
    }

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public synchronized void m8095(String str, boolean z) {
        String m8076 = m8076(str);
        HashMap hashMap = (HashMap) this.f11545;
        hashMap.put(m8076, Boolean.valueOf(z || Boolean.TRUE.equals(hashMap.get(m8076))));
    }

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public cp1 m8096(a52 a52Var) {
        AtomicReference atomicReference = new AtomicReference();
        ((m62) this.f11547).m7177(a52Var.m3337(), new ma1(this, a52Var, atomicReference, 6));
        return (cp1) atomicReference.get();
    }

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public ArrayList m8097(a52 a52Var) {
        ArrayList arrayList = new ArrayList();
        ((m62) this.f11547).m7177(a52Var.m3337(), new ma1(this, a52Var, arrayList, 5));
        return arrayList;
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public fq m8098() {
        File file = (File) this.f11548;
        File file2 = (File) this.f11545;
        if (file2.exists() && ((file.exists() && !file.delete()) || !file2.renameTo(file))) {
            return null;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(new FileInputStream(file)));
            try {
                if (dataInputStream.readInt() == 1) {
                    long readLong = dataInputStream.readLong();
                    int readInt = dataInputStream.readInt();
                    if (readLong != 0 && readInt >= 0 && readInt <= 1024) {
                        ArrayList arrayList = new ArrayList(readInt);
                        for (int i2 = 0; i2 < readInt; i2++) {
                            String readUTF = dataInputStream.readUTF();
                            long readLong2 = dataInputStream.readLong();
                            if (!readUTF.isEmpty()) {
                                arrayList.add(new qa0(readUTF, readLong2));
                            }
                        }
                        fq fqVar = dataInputStream.read() == -1 ? new fq(readLong, arrayList) : null;
                        dataInputStream.close();
                        return fqVar;
                    }
                }
                dataInputStream.close();
                return null;
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public void m8099(final a52 a52Var, final ai aiVar, final boolean z) {
        final int i2 = u02.other.f14362;
        final int i3 = u02.script.f14362;
        ((m62) this.f11547).m7176(a52Var.m3337(), a52Var.f2531.length, i3, new l62() { // from class: i.ep1
            @Override // i.l62
            /* renamed from: ۦۖ۫ */
            public final int mo4872(b01 b01Var, int i4) {
                cp1 cp1Var = (cp1) b01Var;
                int m4045 = cp1Var.m4045(a52Var, i4);
                int i5 = i2;
                if (m4045 == 0 || p7.this.O(cp1Var)) {
                    return i5 | i3;
                }
                int i6 = m4045 & i5;
                boolean z2 = z;
                ai aiVar2 = aiVar;
                if (i6 != 0) {
                    if (z2) {
                        aiVar2.f2737 = cp1Var;
                    } else {
                        aiVar2.f2739 = cp1Var;
                    }
                    return 0;
                }
                if (z2) {
                    aiVar2.f2734 = cp1Var;
                    return i5;
                }
                aiVar2.f2733 = cp1Var;
                return i5;
            }
        });
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public synchronized ExecutorService m8100() {
        ExecutorService executorService = (ExecutorService) this.f11548;
        if (executorService == null || executorService.isShutdown() || ((ExecutorService) this.f11548).isTerminated()) {
            this.f11548 = Executors.newCachedThreadPool();
        }
        return (ExecutorService) this.f11548;
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public y92 m8101() {
        return (y92) this.f11545;
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public boolean m8102(String str) {
        String str2 = (String) this.f11549;
        if (str2 == null) {
            this.f11549 = str;
            return false;
        }
        if (!str.equals(str2)) {
            String str3 = (String) this.f11548;
            if (str3 == null) {
                this.f11548 = str;
                return false;
            }
            if (!str.equals(str3)) {
                if (((HashSet) this.f11545) == null) {
                    HashSet hashSet = new HashSet(16);
                    this.f11545 = hashSet;
                    hashSet.add((String) this.f11549);
                    ((HashSet) this.f11545).add((String) this.f11548);
                }
                return !((HashSet) this.f11545).add(str);
            }
        }
        return true;
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public boolean m8103() {
        return ((Handler) this.f11547).getLooper().getThread() == Thread.currentThread();
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public int m8104() {
        qt2 m9262 = ((t80) this.f11545).m9262();
        m9262.f12516 = true;
        m9262.f12514 = 2;
        m9262.f12517 = (String) this.f11547;
        m9262.f12515 = "version";
        ArrayList m10212 = ((yr0) this.f11548).m10212(m9262.m8697());
        if (m10212.size() != 0) {
            return Integer.valueOf(((ot2) m10212.get(0)).f10876).intValue();
        }
        return 0;
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public t63 m8105(KClass kClass, String str) {
        t63 t63Var;
        t63 mo3436;
        kClass.getClass();
        synchronized (((fc2) this.f11545)) {
            t63Var = (t63) ((y63) this.f11547).f16612.get(str);
            if (kClass.isInstance(t63Var)) {
                w63 w63Var = (w63) this.f11549;
                if (w63Var instanceof pb2) {
                    pb2 pb2Var = (pb2) w63Var;
                    t63Var.getClass();
                    e81 e81Var = pb2Var.f11626;
                    if (e81Var != null) {
                        lb2 lb2Var = pb2Var.f11625;
                        lb2Var.getClass();
                        lt2.m6870(t63Var, lb2Var, e81Var);
                    }
                }
                t63Var.getClass();
            } else {
                on1 on1Var = new on1((jy) this.f11548);
                on1Var.f8038.put(ji.f7818, str);
                w63 w63Var2 = (w63) this.f11549;
                w63Var2.getClass();
                try {
                    try {
                        mo3436 = w63Var2.mo5518(kClass, on1Var);
                    } catch (AbstractMethodError unused) {
                        mo3436 = w63Var2.mo3436(gi.m5602(kClass));
                    }
                } catch (AbstractMethodError unused2) {
                    mo3436 = w63Var2.mo8165(gi.m5602(kClass), on1Var);
                }
                t63Var = mo3436;
                y63 y63Var = (y63) this.f11547;
                y63Var.getClass();
                t63Var.getClass();
                t63 t63Var2 = (t63) y63Var.f16612.put(str, t63Var);
                if (t63Var2 != null) {
                    t63Var2.m9237();
                }
            }
        }
        return t63Var;
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public ot2 m8106(String str) {
        ArrayList arrayList;
        qt2 m9262 = ((t80) this.f11545).m9262();
        m9262.f12514 = 2;
        m9262.f12517 = (String) this.f11547;
        m9262.f12515 = str;
        Uri m8697 = m9262.m8697();
        yr0 yr0Var = (yr0) this.f11548;
        yr0Var.getClass();
        try {
            arrayList = yr0Var.m10212(m8697);
        } catch (nt2 unused) {
            arrayList = new ArrayList();
        }
        int size = arrayList.size();
        if (size > 1) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Objects.toString((ot2) arrayList.get(i2));
            }
        }
        if (size > 0) {
            return (ot2) arrayList.get(0);
        }
        return null;
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public fk2 m8107(j2 j2Var) {
        ArrayList arrayList = (ArrayList) this.f11548;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            fk2 fk2Var = (fk2) arrayList.get(i2);
            if (fk2Var != null && fk2Var.f5657 == j2Var) {
                return fk2Var;
            }
        }
        fk2 fk2Var2 = new fk2((Context) this.f11549, j2Var);
        arrayList.add(fk2Var2);
        return fk2Var2;
    }

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public void m8108() {
        int itemCount;
        a1 a1Var;
        q73 q73Var = (q73) this.f11549;
        q73 q73Var2 = (q73) this.f11547;
        ViewPager2 viewPager2 = (ViewPager2) this.f11545;
        int i2 = android.R.id.accessibilityActionPageLeft;
        i63.m6028(android.R.id.accessibilityActionPageLeft, viewPager2);
        i63.m6034(0, viewPager2);
        int i3 = android.R.id.accessibilityActionPageRight;
        i63.m6028(android.R.id.accessibilityActionPageRight, viewPager2);
        i63.m6034(0, viewPager2);
        i63.m6028(android.R.id.accessibilityActionPageUp, viewPager2);
        i63.m6034(0, viewPager2);
        i63.m6028(android.R.id.accessibilityActionPageDown, viewPager2);
        i63.m6034(0, viewPager2);
        if (viewPager2.getAdapter() == null || (itemCount = viewPager2.getAdapter().getItemCount()) == 0 || !viewPager2.f1696) {
            return;
        }
        if (viewPager2.getOrientation() == 0) {
            if (viewPager2.f1690.getLayoutDirection() != 1) {
                i3 = 16908360;
                i2 = 16908361;
            }
            if (viewPager2.f1693 < itemCount - 1) {
                i63.m6025(viewPager2, new a1(i2, (CharSequence) null), null, q73Var2);
            }
            if (viewPager2.f1693 <= 0) {
                return;
            } else {
                a1Var = new a1(i3, (CharSequence) null);
            }
        } else {
            if (viewPager2.f1693 < itemCount - 1) {
                i63.m6025(viewPager2, new a1(android.R.id.accessibilityActionPageDown, (CharSequence) null), null, q73Var2);
            }
            if (viewPager2.f1693 <= 0) {
                return;
            } else {
                a1Var = new a1(android.R.id.accessibilityActionPageUp, (CharSequence) null);
            }
        }
        i63.m6025(viewPager2, a1Var, null, q73Var);
    }

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public synchronized Boolean m8109(String str) {
        return (Boolean) ((HashMap) this.f11545).remove(m8076(str));
    }

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public void m8110() {
        if (((AtomicBoolean) this.f11547).get()) {
            throw new Exception();
        }
    }

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public boolean m8111(int i2) {
        qt2 m9262 = ((t80) this.f11545).m9262();
        m9262.f12516 = true;
        m9262.f12514 = 2;
        m9262.f12517 = (String) this.f11547;
        m9262.f12515 = "version";
        return ((yr0) this.f11548).m10211(m9262.m8697(), String.valueOf(i2), null);
    }

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public fq m8112(ra0 ra0Var) {
        fq m8098;
        synchronized (f11544) {
            if (!((File) this.f11547).isDirectory() && !((File) this.f11547).mkdirs() && !((File) this.f11547).isDirectory()) {
                throw new IOException("Stop state directory unavailable");
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile((File) this.f11549, "rw");
            try {
                FileLock lock = randomAccessFile.getChannel().lock();
                try {
                    m8098 = m8098();
                    boolean z = true;
                    boolean z2 = m8098 == null;
                    if (m8098 == null) {
                        m8098 = new fq(mz.m7343(), Collections.EMPTY_LIST);
                    }
                    fq mo6678 = ra0Var == null ? null : ra0Var.mo6678(m8098);
                    if (mo6678 != null) {
                        m8098 = mo6678;
                    } else {
                        z = z2;
                    }
                    if (z) {
                        m8119(m8098);
                    }
                    if (lock != null) {
                        lock.close();
                    }
                    randomAccessFile.close();
                } finally {
                }
            } finally {
            }
        }
        return m8098;
    }

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public void m8113(sh2 sh2Var) {
        sh2Var.getClass();
        bt1 bt1Var = new bt1(14, this, sh2Var);
        synchronized (this.f11548) {
        }
        ((Handler) ((mz) this.f11547).f9939).postDelayed(bt1Var, 5400000L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01f5, code lost:
    
        if (((i.d43.m4729() && !r8.get() && r4.m7023()) ? r4.m7001() : r4.m7000()) == false) goto L75;
     */
    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m8114(DownloadInfo downloadInfo, lx0 lx0Var, boolean z, hb1 hb1Var) {
        boolean z2;
        Cursor cursor;
        Throwable th;
        StringBuilder sb;
        ArrayList arrayList = (ArrayList) this.f11545;
        ArrayList arrayList2 = (ArrayList) this.f11548;
        lx0 lx0Var2 = new lx0(downloadInfo.getDir(), downloadInfo.getName());
        File file = lx0Var.f9191;
        lx0 lx0Var3 = new lx0(file, downloadInfo.getName());
        File file2 = lx0Var2.f9191;
        String m6995 = lx0.m6995(file2);
        File file3 = lx0Var3.f9191;
        if (!m6995.equals(lx0.m6995(file3))) {
            if (lx0Var2.m7023()) {
                File file4 = new File(lx0.m6995(file2));
                for (File file5 = new File(lx0.m6995(file3)); file5 != null; file5 = file5.getParentFile()) {
                    if (file5.equals(file4)) {
                        sb = new StringBuilder("A folder cannot go inside itself: ");
                        break;
                    }
                }
            }
            String m69952 = lx0.m6995(file3);
            String uuid = downloadInfo.getUUID();
            om2 om2Var = (om2) t80.m9252().m9257().f9939;
            om2Var.getClass();
            ArrayList arrayList3 = new ArrayList();
            try {
                Cursor rawQuery = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select path, name from downloads where upper(tag) <> ? and (state <> ? or is_torrent = 1)", new String[]{uuid == null ? "" : uuid.toUpperCase(Locale.ROOT), String.valueOf(105)});
                while (rawQuery.moveToNext()) {
                    try {
                        String string = rawQuery.getString(0);
                        String string2 = rawQuery.getString(1);
                        if (!d43.m4749(string) && !d43.m4749(string2)) {
                            arrayList3.add(new String[]{string, string2});
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = rawQuery;
                        d43.m4385(cursor);
                        throw th;
                    }
                }
                d43.m4385(rawQuery);
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    String[] strArr = (String[]) it.next();
                    String m69953 = lx0.m6995(new lx0(strArr[0], strArr[1]).f9191);
                    Locale locale = Locale.ROOT;
                    String upperCase = m69953.toUpperCase(locale);
                    String upperCase2 = m69952.toUpperCase(locale);
                    if (!upperCase.equals(upperCase2)) {
                        StringBuilder m10436 = zw1.m10436(upperCase2);
                        String str = File.separator;
                        m10436.append(str);
                        if (!upperCase.startsWith(m10436.toString())) {
                            if (!upperCase2.startsWith(upperCase + str)) {
                            }
                        }
                    }
                    sb = new StringBuilder("Another download is using ");
                    vk0.m9708(f30.m5293(file3, sb));
                }
                m8110();
                boolean z3 = z && lx0.m6966(lx0Var2, lx0Var3);
                m8110();
                if (z3 && lx0Var2.m7037(file3.getAbsolutePath())) {
                    try {
                        z2 = true;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    if (t80.m9252().m9257().m7450(downloadInfo.getUUID(), file.getAbsolutePath(), downloadInfo.getName()) != 1) {
                        th = null;
                        IOException iOException = lx0Var3.m7037(file2.getAbsolutePath()) ? new IOException(f30.m5293(file2, new StringBuilder("Unable to record the move of "))) : new IOException("Moved to " + file3.getAbsolutePath() + " but not recorded, and moving it back failed");
                        if (th != null) {
                            iOException.initCause(th);
                        }
                        throw iOException;
                    }
                    return z2;
                }
                arrayList2.clear();
                arrayList.clear();
                AtomicBoolean atomicBoolean = new AtomicBoolean(true);
                try {
                    m8091(lx0Var2, lx0Var3, z, atomicBoolean);
                    m8110();
                    if (z) {
                        if (t80.m9252().m9257().m7450(downloadInfo.getUUID(), file.getAbsolutePath(), downloadInfo.getName()) != 1) {
                            throw new IOException("Unable to record the move of " + file2.getAbsolutePath());
                        }
                    }
                } catch (Throwable th4) {
                    for (int size = arrayList2.size() - 1; size >= 0; size--) {
                        ((lx0) arrayList2.get(size)).m6999();
                    }
                    for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                        ((File) arrayList.get(size2)).delete();
                    }
                    arrayList2.clear();
                    arrayList.clear();
                    throw th4;
                }
            } catch (Throwable th5) {
                th = th5;
                cursor = null;
            }
        }
        z2 = true;
        return z2;
    }

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public Object m8115(f62 f62Var, long j, Object obj) {
        if (m8103()) {
            return f62Var.run();
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        AtomicReference atomicReference = new AtomicReference();
        m8117(new o7(atomicReference, f62Var, countDownLatch, 1));
        countDownLatch.await();
        if (j > 0) {
            try {
                SystemClock.sleep(j);
            } catch (Throwable unused) {
            }
        }
        Object obj2 = atomicReference.get();
        if (obj2 != null) {
            obj = obj2;
        }
        return obj;
    }

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public void m8116(Runnable runnable, Runnable runnable2) {
        m8122(new o7(this, runnable, runnable2, 0));
    }

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public void m8117(Runnable runnable) {
        if (m8103()) {
            runnable.run();
        } else {
            ((Handler) this.f11547).post(runnable);
        }
    }

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public void m8118(Runnable runnable, long j) {
        ((Handler) this.f11547).postDelayed(runnable, j);
    }

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public void m8119(fq fqVar) {
        String str;
        File file = (File) this.f11545;
        File file2 = (File) this.f11548;
        if (!file2.exists() || file2.renameTo(file)) {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(fileOutputStream));
                dataOutputStream.writeInt(1);
                long j = fqVar.f5708;
                List<qa0> list = (List) fqVar.f5709;
                dataOutputStream.writeLong(j);
                dataOutputStream.writeInt(list.size());
                for (qa0 qa0Var : list) {
                    dataOutputStream.writeUTF(qa0Var.f12147);
                    dataOutputStream.writeLong(qa0Var.f12146);
                }
                dataOutputStream.flush();
                fileOutputStream.getFD().sync();
                fileOutputStream.close();
                if (!file.exists() || file.delete()) {
                    return;
                } else {
                    str = "Stop state backup not removed";
                }
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } else {
            str = "Stop state backup failed";
        }
        vk0.m9708(str);
    }

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public void m8120(f62 f62Var) {
    }

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public void m8121(Runnable runnable) {
        m8100().execute(runnable);
    }

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public void m8122(Runnable runnable) {
        if (m8103()) {
            m8100().execute(runnable);
        } else {
            runnable.run();
        }
    }
}
