package idm.internet.download.manager;

import acr.browser.lightning.app.IDMContextWrapper;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.net.VpnService;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.system.StructPollfd;
import android.text.TextUtils;
import android.util.LruCache;
import androidx.core.content.ContextCompat;
import com.aspsine.multithreaddownload.CustomDNSInfo;
import com.turbr00t.idm.R;
import i.ak1;
import i.c53;
import i.ct;
import i.d43;
import i.e80;
import i.eq1;
import i.f22;
import i.f30;
import i.h52;
import i.i31;
import i.j8;
import i.jk;
import i.ke;
import i.kq1;
import i.lt2;
import i.ma;
import i.mz;
import i.n42;
import i.p7;
import i.pt0;
import i.qe3;
import i.qr1;
import i.qz1;
import i.rr1;
import i.rz0;
import i.sz0;
import i.tz0;
import i.uv2;
import i.uz0;
import i.v52;
import i.ve3;
import i.vk0;
import i.vz0;
import i.wz0;
import i.x11;
import i.xd;
import i.xz0;
import i.y42;
import i.y52;
import i.yy;
import i.yz0;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.SNIHostName;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class IDMVpnService extends VpnService implements Runnable {

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public static final LruCache f17865;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public static final ak1 f17866;
    public volatile vz0 O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final AtomicBoolean f17867 = new AtomicBoolean(false);

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final AtomicBoolean f17868 = new AtomicBoolean(false);

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final AtomicInteger f17869 = new AtomicInteger(0);

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public volatile Thread f17870;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public volatile ParcelFileDescriptor f17871;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public volatile ParcelFileDescriptor f17872;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public volatile ParcelFileDescriptor f17873;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final Object f17874;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public volatile yy f17875;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final ConcurrentHashMap f17876;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final AtomicInteger f17877;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final tz0 f17878;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public volatile CustomDNSInfo f17879;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final Object f17880;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final ExecutorService f17881;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final j8 f17882;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final AtomicInteger f17883;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public volatile Network f17884;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public volatile Network f17885;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public volatile boolean f17886;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final ThreadPoolExecutor f17887;

    static {
        ak1 ak1Var;
        n42 n42Var = ak1.f2766;
        try {
            ak1Var = qe3.m8513("application/dns-message");
        } catch (IllegalArgumentException unused) {
            ak1Var = null;
        }
        f17866 = ak1Var;
        f17865 = new LruCache(5000);
    }

    public IDMVpnService() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(64, 64, 60L, TimeUnit.SECONDS, new ArrayBlockingQueue(128), new ThreadPoolExecutor.AbortPolicy());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f17887 = threadPoolExecutor;
        this.f17881 = Executors.newSingleThreadExecutor();
        this.f17880 = new Object();
        this.f17882 = new j8(this, 6);
        this.f17883 = new AtomicInteger();
        this.f17876 = new ConcurrentHashMap();
        this.f17877 = new AtomicInteger((int) System.nanoTime());
        this.f17874 = new Object();
        this.f17878 = new tz0(this);
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static boolean m10732(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String trim = str.trim();
        if (trim.startsWith("[") && trim.endsWith("]")) {
            trim = f30.m5277(1, 1, trim);
        }
        return x11.f16020.m9868(trim);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static String m10733(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length << 1);
        for (byte b : bArr) {
            int i2 = b & 255;
            if (i2 < 16) {
                sb.append('0');
            }
            sb.append(Integer.toHexString(i2));
        }
        return sb.toString();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static long m10734(long j, long j2) {
        return (j + j2) & 4294967295L;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static ArrayList m10735(yz0 yz0Var, byte[] bArr) {
        String str;
        byte[] bArr2 = yz0Var.f17043;
        int length = bArr2.length;
        int length2 = bArr.length;
        int i2 = length + length2;
        if (i2 <= 65537) {
            byte[] bArr3 = new byte[i2];
            int i3 = 0;
            System.arraycopy(bArr2, 0, bArr3, 0, length);
            System.arraycopy(bArr, 0, bArr3, yz0Var.f17043.length, length2);
            ArrayList arrayList = new ArrayList();
            while (true) {
                int i4 = i2 - i3;
                if (i4 >= 2) {
                    int i5 = ((bArr3[i3] & 255) << 8) | (bArr3[i3 + 1] & 255);
                    if (i5 <= 0) {
                        str = "Invalid TCP DNS message length";
                        break;
                    }
                    int i6 = i5 + 2;
                    if (i4 < i6) {
                        break;
                    }
                    int i7 = i3 + 2;
                    arrayList.add(Arrays.copyOfRange(bArr3, i7, i5 + i7));
                    i3 += i6;
                } else {
                    break;
                }
            }
            yz0Var.f17043 = Arrays.copyOfRange(bArr3, i3, i2);
            return arrayList;
        }
        str = "TCP DNS query buffer too large";
        vk0.m9708(str);
        return null;
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static InetAddress m10736(String str, Network network) {
        try {
            List m10740 = m10740(str, network);
            if (!m10740.isEmpty()) {
                return (InetAddress) m10740.get(0);
            }
        } catch (UnknownHostException e) {
            e.getMessage();
        }
        return null;
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public static String m10737(i31 i31Var) {
        return i31Var.f7009 + "|" + m10733(i31Var.f7001) + ":" + i31Var.f7010 + "|" + m10733(i31Var.f7002) + ":" + i31Var.f7003;
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static boolean m10738(Network network, Network network2) {
        if (network != network2) {
            return network != null && network.equals(network2);
        }
        return true;
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static void m10739(ResultReceiver resultReceiver, String str) {
        if (resultReceiver != null) {
            Bundle bundle = new Bundle();
            bundle.putString("vpnError", str);
            resultReceiver.send(str == null ? 0 : 1, bundle);
        }
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static List m10740(String str, Network network) {
        String trim;
        int indexOf;
        if (TextUtils.isEmpty(str)) {
            throw new UnknownHostException(String.valueOf(str));
        }
        String trim2 = str.trim();
        if (TextUtils.isEmpty(trim2)) {
            trim = null;
        } else {
            trim = trim2.trim();
            if (trim.startsWith("[") && (indexOf = trim.indexOf(93)) > 0) {
                trim = trim.substring(1, indexOf);
            }
            if (!x11.f16020.m9868(trim)) {
                trim = trim.toLowerCase(Locale.ROOT);
            }
        }
        if (TextUtils.isEmpty(trim)) {
            throw new UnknownHostException(trim2);
        }
        try {
            if (x11.f16020.m9868(trim)) {
                return Collections.singletonList(InetAddress.getByName(trim));
            }
            if (network != null) {
                return Arrays.asList(network.getAllByName(trim));
            }
            throw new UnknownHostException(f30.m5292("No underlying network for ", trim2));
        } catch (UnknownHostException e) {
            UnknownHostException unknownHostException = new UnknownHostException(f30.m5292("Invalid DNS resolver address: ", trim2));
            unknownHostException.initCause(e);
            throw unknownHostException;
        }
    }

    public final void O(String str, CustomDNSInfo customDNSInfo, ResultReceiver resultReceiver) {
        try {
            this.f17881.execute(new xd(this, resultReceiver, str, customDNSInfo != null ? new CustomDNSInfo(customDNSInfo) : null, 16));
        } catch (RejectedExecutionException unused) {
            m10739(resultReceiver, getString(R.string.vpn_service_shutting_down));
        }
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(IDMContextWrapper.wrapWithAppLanguage(context));
    }

    @Override // android.net.VpnService, android.app.Service
    public final IBinder onBind(Intent intent) {
        return (intent == null || !"android.net.VpnService".equals(intent.getAction())) ? this.f17878 : super.onBind(intent);
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        ContextCompat.registerReceiver(this, this.f17882, new IntentFilter(getPackageName() + ".action.VPN_NETWORKS"), 4);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        try {
            unregisterReceiver(this.f17882);
        } catch (IllegalArgumentException unused) {
        }
        this.f17886 = true;
        this.f17867.set(false);
        this.f17869.incrementAndGet();
        this.f17881.execute(new sz0(this, 0));
        this.f17881.shutdown();
        super.onDestroy();
    }

    @Override // android.net.VpnService
    public final void onRevoke() {
        O("com.turbr00t.idm.action.VPN_DISCONNECT", null, null);
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i2, int i3) {
        m10758(this.f17867.get());
        String action = intent != null ? intent.getAction() : "com.turbr00t.idm.action.VPN_CONNECT";
        CustomDNSInfo customDNSInfo = intent != null ? (CustomDNSInfo) intent.getParcelableExtra("extra_custom_dns_info") : null;
        if (customDNSInfo == null) {
            customDNSInfo = d43.m4567(this).m7870();
        }
        O(TextUtils.isEmpty(action) ? "com.turbr00t.idm.action.VPN_CONNECT" : action, customDNSInfo, intent != null ? (ResultReceiver) intent.getParcelableExtra("vpnResult") : null);
        return (customDNSInfo == null || !customDNSInfo.isEnabled() || "com.turbr00t.idm.action.VPN_DISCONNECT".equals(action)) ? 2 : 1;
    }

    @Override // android.app.Service
    public final void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
        O("com.turbr00t.idm.action.VPN_DISCONNECT_ON_EXIT", null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [i.yy, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        Closeable closeable;
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream;
        int i2 = this.f17869.get();
        ParcelFileDescriptor parcelFileDescriptor = this.f17871;
        ParcelFileDescriptor parcelFileDescriptor2 = this.f17873;
        if (parcelFileDescriptor != null) {
            try {
                if (parcelFileDescriptor2 != null) {
                    try {
                        fileInputStream = new FileInputStream(parcelFileDescriptor.getFileDescriptor());
                        try {
                            fileOutputStream = new FileOutputStream(parcelFileDescriptor.getFileDescriptor());
                            try {
                                ?? obj = new Object();
                                obj.f17018 = new Object();
                                obj.f17017 = fileOutputStream;
                                FileChannel channel = fileInputStream.getChannel();
                                StructPollfd structPollfd = new StructPollfd();
                                structPollfd.fd = parcelFileDescriptor.getFileDescriptor();
                                short s = (short) (OsConstants.POLLIN | OsConstants.POLLERR | OsConstants.POLLHUP);
                                structPollfd.events = s;
                                StructPollfd structPollfd2 = new StructPollfd();
                                structPollfd2.fd = parcelFileDescriptor2.getFileDescriptor();
                                structPollfd2.events = s;
                                StructPollfd[] structPollfdArr = {structPollfd, structPollfd2};
                                ByteBuffer allocate = ByteBuffer.allocate(65575);
                                while (this.f17867.get() && this.f17869.get() == i2 && !Thread.currentThread().isInterrupted()) {
                                    try {
                                        Os.poll(structPollfdArr, -1);
                                    } catch (ErrnoException e) {
                                        if (e.errno != OsConstants.EINTR) {
                                            throw new IOException("Unable to wait for a VPN packet", e);
                                        }
                                    }
                                    if (structPollfd2.revents != 0 || !this.f17867.get() || this.f17869.get() != i2) {
                                        break;
                                    }
                                    short s2 = structPollfd.revents;
                                    if (((OsConstants.POLLERR | OsConstants.POLLHUP | OsConstants.POLLNVAL) & s2) != 0) {
                                        throw new IOException("VPN interface closed while waiting for a packet");
                                    }
                                    if ((s2 & OsConstants.POLLIN) != 0) {
                                        allocate.clear();
                                        int read = channel.read(allocate);
                                        if (read < 0) {
                                            break;
                                        } else if (read > 0) {
                                            m10744(allocate.array(), read, obj);
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                                d43.m4387(fileInputStream);
                                d43.m4387(fileOutputStream);
                                if (this.f17869.get() != i2) {
                                    return;
                                }
                            } catch (IOException unused) {
                                if (this.f17867.get()) {
                                    this.f17869.get();
                                }
                                d43.m4387(fileInputStream);
                                d43.m4387(fileOutputStream);
                                if (this.f17869.get() != i2) {
                                    return;
                                }
                                O("com.turbr00t.idm.action.VPN_DISCONNECT", null, null);
                            }
                        } catch (IOException unused2) {
                            fileOutputStream = null;
                        } catch (Throwable th) {
                            th = th;
                            closeable = null;
                            d43.m4387(fileInputStream);
                            d43.m4387(closeable);
                            if (this.f17869.get() == i2) {
                                O("com.turbr00t.idm.action.VPN_DISCONNECT", null, null);
                            }
                            throw th;
                        }
                    } catch (IOException unused3) {
                        fileInputStream = null;
                        fileOutputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = null;
                        closeable = null;
                    }
                    O("com.turbr00t.idm.action.VPN_DISCONNECT", null, null);
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        if (!this.f17867.get() || this.f17869.get() != i2) {
            return;
        }
        O("com.turbr00t.idm.action.VPN_DISCONNECT", null, null);
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final Network m10741() {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService("connectivity");
        vz0 vz0Var = new vz0(this, countDownLatch, 0);
        synchronized (this.f17880) {
            this.O = vz0Var;
        }
        try {
            connectivityManager.requestNetwork(new NetworkRequest.Builder().addCapability(12).addCapability(15).build(), vz0Var);
            if (countDownLatch.await(5L, TimeUnit.SECONDS) && this.f17884 != null) {
                return this.f17884;
            }
            vk0.m9708(getString(R.string.vpn_underlying_network_unavailable));
            return null;
        } catch (RuntimeException e) {
            synchronized (this.f17880) {
                this.O = null;
                throw e;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00da A[Catch: Exception -> 0x015d, TryCatch #0 {Exception -> 0x015d, blocks: (B:3:0x0009, B:5:0x0016, B:7:0x001e, B:9:0x0024, B:10:0x0048, B:12:0x004b, B:14:0x0068, B:16:0x007d, B:18:0x008e, B:21:0x009c, B:25:0x00a5, B:27:0x00af, B:30:0x00da, B:32:0x00e5, B:34:0x00eb, B:36:0x00f3, B:38:0x00fb, B:40:0x00ff, B:42:0x0105, B:44:0x0109, B:46:0x010f, B:49:0x012b, B:50:0x012d, B:64:0x0145, B:66:0x011f, B:68:0x0148, B:69:0x014f, B:70:0x00b4, B:72:0x00be, B:74:0x00c5, B:76:0x00cb, B:79:0x00d3, B:83:0x0153, B:52:0x012e, B:54:0x0134, B:58:0x013a, B:59:0x0142), top: B:2:0x0009, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0152 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0153 A[Catch: Exception -> 0x015d, TRY_LEAVE, TryCatch #0 {Exception -> 0x015d, blocks: (B:3:0x0009, B:5:0x0016, B:7:0x001e, B:9:0x0024, B:10:0x0048, B:12:0x004b, B:14:0x0068, B:16:0x007d, B:18:0x008e, B:21:0x009c, B:25:0x00a5, B:27:0x00af, B:30:0x00da, B:32:0x00e5, B:34:0x00eb, B:36:0x00f3, B:38:0x00fb, B:40:0x00ff, B:42:0x0105, B:44:0x0109, B:46:0x010f, B:49:0x012b, B:50:0x012d, B:64:0x0145, B:66:0x011f, B:68:0x0148, B:69:0x014f, B:70:0x00b4, B:72:0x00be, B:74:0x00c5, B:76:0x00cb, B:79:0x00d3, B:83:0x0153, B:52:0x012e, B:54:0x0134, B:58:0x013a, B:59:0x0142), top: B:2:0x0009, inners: #1 }] */
    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final byte[] m10742(byte[] bArr, int i2, boolean z, ct ctVar) {
        byte[] bArr2;
        byte[] m10756;
        byte[] m10757;
        long j;
        long j2;
        try {
            e80 e80Var = new e80(bArr);
            if ((e80Var.f4917 & 32768) == 0 && !e80Var.f4919.isEmpty() && m10746(ctVar)) {
                StringBuilder sb = new StringBuilder();
                sb.append(ctVar.f3841);
                sb.append("|");
                sb.append(i2);
                sb.append("|");
                byte[] bArr3 = e80Var.f4918;
                StringBuilder sb2 = new StringBuilder((bArr3.length - 2) << 1);
                for (int i3 = 2; i3 < bArr3.length; i3++) {
                    sb2.append(Character.forDigit((bArr3[i3] & 255) >>> 4, 16));
                    sb2.append(Character.forDigit(bArr3[i3] & 15, 16));
                }
                sb.append(sb2.toString());
                String sb3 = sb.toString();
                LruCache lruCache = f17865;
                wz0 wz0Var = (wz0) lruCache.get(sb3);
                if (wz0Var != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime() - wz0Var.f15954;
                    if (elapsedRealtime < wz0Var.f15956 * 1000) {
                        bArr2 = wz0Var.f15955.m5096(elapsedRealtime / 1000, bArr);
                        if (bArr2 == null) {
                            if (wz0Var != null) {
                                lruCache.remove(sb3);
                            }
                            boolean z2 = i2 == 6;
                            if (((CustomDNSInfo) ctVar.f3843).getType() == 2) {
                                m10756 = m10743(bArr, z2, ctVar);
                            } else if (((CustomDNSInfo) ctVar.f3843).getType() == 1) {
                                m10756 = m10759(bArr, z2, ctVar);
                            } else if (z || ((m10757 = m10757(bArr, z2, ctVar)) == null && m10746(ctVar))) {
                                m10756 = m10756(bArr, z2, ctVar);
                            } else {
                                bArr2 = m10757;
                                if (bArr2 != null) {
                                    e80 e80Var2 = new e80(bArr2);
                                    if (!e80Var2.m5097(e80Var)) {
                                        throw new IOException("DNS response does not match query");
                                    }
                                    if (e80Var.m5094(6) == 0 && e80Var.m5094(8) == 0 && e80Var.m5094(10) == 0 && e80Var2.f4912 < 0) {
                                        int i4 = e80Var2.f4917;
                                        if ((i4 & 30735) == 0 && (i4 & 512) == 0 && e80Var2.m5094(6) != 0) {
                                            long j3 = e80Var2.f4916;
                                            if (j3 == Long.MAX_VALUE) {
                                                j2 = 0;
                                                j = 0;
                                            } else {
                                                j = 0;
                                                j2 = Math.min(j3, 600L);
                                            }
                                            synchronized (this.f17880) {
                                                try {
                                                    if (m10746(ctVar)) {
                                                        if (j2 > j) {
                                                            lruCache.put(sb3, new wz0(e80Var2, j2));
                                                        }
                                                    }
                                                } finally {
                                                }
                                            }
                                        }
                                    }
                                    j = 0;
                                    j2 = 0;
                                    synchronized (this.f17880) {
                                    }
                                }
                            }
                            bArr2 = m10756;
                            if (bArr2 != null) {
                            }
                        }
                        return !z ? bArr2 : new e80(bArr2).m5095(e80Var, i2);
                    }
                }
                bArr2 = null;
                if (bArr2 == null) {
                }
                if (!z) {
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
        return null;
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final byte[] m10743(byte[] bArr, boolean z, ct ctVar) {
        try {
            return m10753(new URL(((CustomDNSInfo) ctVar.f3843).getDnsServerInfoForResolution(z, 0).f11818), bArr, (Network) ctVar.f3842, 0);
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void m10744(byte[] bArr, int i2, yy yyVar) {
        ct ctVar;
        IDMVpnService iDMVpnService;
        yy yyVar2;
        byte[] m5091;
        try {
            i31 m9570 = uv2.m9570(i2, bArr);
            if (m9570 == null) {
                return;
            }
            int i3 = m9570.f7008;
            if ((i3 != 6 && i3 != 17) || m9570.f7003 != 53) {
                return;
            }
            byte[] copyOf = Arrays.copyOf(bArr, i2);
            synchronized (this.f17880) {
                ctVar = (!this.f17867.get() || this.f17884 == null) ? null : new ct(this.f17879, this.f17884, this.f17883.get(), 3);
            }
            if (ctVar == null) {
                return;
            }
            if (m9570.f7008 == 6) {
                m10745(copyOf, m9570, yyVar, ctVar);
                return;
            }
            try {
                iDMVpnService = this;
                yyVar2 = yyVar;
                try {
                    this.f17887.submit(new i.l1(iDMVpnService, m9570, ctVar, copyOf, yyVar2, 5));
                } catch (RejectedExecutionException unused) {
                    if (iDMVpnService.m10746(ctVar) && (m5091 = new e80(m9570.f7006).m5091(m9570.f7009)) != null && iDMVpnService.m10746(ctVar)) {
                        yyVar2.m10270(lt2.m6868(copyOf, m9570, m5091));
                    }
                }
            } catch (RejectedExecutionException unused2) {
                iDMVpnService = this;
                yyVar2 = yyVar;
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final void m10745(byte[] bArr, i31 i31Var, yy yyVar, ct ctVar) {
        byte[] bArr2;
        String str;
        yz0 yz0Var;
        ct ctVar2;
        yy yyVar2;
        i31 i31Var2;
        IDMVpnService iDMVpnService;
        ke keVar;
        IDMVpnService iDMVpnService2 = this;
        i31 i31Var3 = i31Var;
        yy yyVar3 = yyVar;
        try {
            long currentTimeMillis = System.currentTimeMillis() - 30000;
            ConcurrentHashMap concurrentHashMap = iDMVpnService2.f17876;
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                if (((yz0) entry.getValue()).f17040 < currentTimeMillis) {
                    concurrentHashMap.remove(entry.getKey(), entry.getValue());
                }
            }
            String m10737 = m10737(i31Var3);
            int i2 = i31Var3.f7005;
            if ((i2 & 4) != 0) {
                iDMVpnService2.f17876.remove(m10737);
                return;
            }
            if ((i2 & 2) != 0) {
                yz0 yz0Var2 = new yz0(iDMVpnService2.f17877.addAndGet(-1640531527) & 4294967295L, m10734(i31Var3.f7007, 1L));
                yz0Var2.f17049 = yz0Var2.f17050;
                yz0Var2.f17046 = i31Var3.f6999;
                yz0Var2.f17047 = Math.min(i31Var3.f7000, i31Var3.f7009 == 6 ? 65515 : 65495);
                iDMVpnService2.f17876.put(m10737, yz0Var2);
                yyVar3.m10270(lt2.m6869(i31Var, yz0Var2.f17050, yz0Var2.f17045, 18, null));
                return;
            }
            yz0 yz0Var3 = (yz0) iDMVpnService2.f17876.get(m10737);
            if (yz0Var3 != null) {
                ArrayList arrayList = new ArrayList();
                synchronized (yz0Var3.f17051) {
                    yz0Var3.f17040 = System.currentTimeMillis();
                    if ((i2 & 16) != 0) {
                        long j = i31Var3.f7004;
                        long j2 = yz0Var3.f17049;
                        if (((j - j2) & 4294967295L) <= ((yz0Var3.f17052 - j2) & 4294967295L)) {
                            yz0Var3.f17049 = j;
                            yz0Var3.f17046 = i31Var3.f6999;
                        }
                    }
                    if (i31Var3.f7006.length > 0) {
                        long j3 = i31Var3.f7007;
                        long j4 = yz0Var3.f17045;
                        if (j3 != j4) {
                            bArr2 = lt2.m6869(i31Var3, yz0Var3.f17052, j4, 16, null);
                            i31Var3 = i31Var;
                        } else {
                            long m10734 = m10734(j3, r2.length);
                            yz0Var3.f17045 = m10734;
                            i31Var3 = i31Var;
                            bArr2 = lt2.m6869(i31Var3, yz0Var3.f17052, m10734, 16, null);
                            arrayList.addAll(m10735(yz0Var3, i31Var3.f7006));
                        }
                    } else {
                        bArr2 = null;
                    }
                    if ((i2 & 1) != 0) {
                        long m107342 = m10734(yz0Var3.f17045, 1L);
                        yz0Var3.f17045 = m107342;
                        yz0Var3.f17048 = true;
                        bArr2 = lt2.m6869(i31Var3, yz0Var3.f17052, m107342, 16, null);
                    }
                    yz0Var3.f17044 += arrayList.size();
                }
                yyVar3.m10270(bArr2);
                synchronized (yz0Var3.f17051) {
                    iDMVpnService2.m10752(m10737, yz0Var3, i31Var3, yyVar3);
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    byte[] bArr3 = (byte[]) it.next();
                    try {
                        ThreadPoolExecutor threadPoolExecutor = iDMVpnService2.f17887;
                        String str2 = m10737;
                        yz0 yz0Var4 = yz0Var3;
                        try {
                            keVar = new ke(this, str2, yz0Var4, bArr, i31Var3, bArr3, yyVar3, ctVar);
                            str = str2;
                            yz0Var = yz0Var4;
                        } catch (RejectedExecutionException unused) {
                            str = str2;
                            yz0Var = yz0Var4;
                            iDMVpnService = this;
                            yyVar2 = yyVar;
                            ctVar2 = ctVar;
                            i31Var2 = i31Var;
                            iDMVpnService.m10748(str, yz0Var, i31Var2, yyVar2, ctVar2);
                            return;
                        }
                        try {
                            threadPoolExecutor.submit(keVar);
                            iDMVpnService2 = this;
                            yyVar3 = yyVar;
                            m10737 = str;
                            yz0Var3 = yz0Var;
                            i31Var3 = i31Var;
                        } catch (RejectedExecutionException unused2) {
                            iDMVpnService = this;
                            i31Var2 = i31Var;
                            yyVar2 = yyVar;
                            ctVar2 = ctVar;
                            iDMVpnService.m10748(str, yz0Var, i31Var2, yyVar2, ctVar2);
                            return;
                        }
                    } catch (RejectedExecutionException unused3) {
                        str = m10737;
                        yz0Var = yz0Var3;
                    }
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final boolean m10746(ct ctVar) {
        return ctVar != null && this.f17867.get() && ctVar.f3841 == this.f17883.get();
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final void m10747() {
        vz0 vz0Var;
        synchronized (this.f17880) {
            vz0Var = this.O;
            this.O = null;
            this.f17884 = null;
            this.f17883.incrementAndGet();
            f17865.evictAll();
            m10751();
        }
        if (vz0Var != null) {
            ((ConnectivityManager) getSystemService("connectivity")).unregisterNetworkCallback(vz0Var);
        }
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final void m10748(String str, yz0 yz0Var, i31 i31Var, yy yyVar, ct ctVar) {
        synchronized (yz0Var.f17051) {
            if (this.f17876.remove(str, yz0Var)) {
                yz0Var.f17044 = 0;
                yz0Var.f17043 = new byte[0];
                yz0Var.f17041.clear();
                yz0Var.f17042 = 0;
                if (m10746(ctVar)) {
                    yyVar.m10270(lt2.m6869(i31Var, yz0Var.f17052, yz0Var.f17045, 20, null));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ed A[Catch: InterruptedException -> 0x00f7, all -> 0x0109, TryCatch #6 {InterruptedException -> 0x00f7, blocks: (B:7:0x003c, B:62:0x0062, B:11:0x006b, B:13:0x0071, B:17:0x0082, B:20:0x007b, B:55:0x0088, B:48:0x0096, B:23:0x00a2, B:29:0x00af, B:31:0x00b5, B:33:0x00bf, B:34:0x00cb, B:40:0x00d2, B:41:0x00d3, B:42:0x00df, B:43:0x00e0, B:44:0x00ec, B:45:0x00ed, B:46:0x00f6, B:53:0x009f, B:60:0x0091), top: B:6:0x003c, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0088 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m10749() {
        boolean z;
        ParcelFileDescriptor parcelFileDescriptor;
        ParcelFileDescriptor parcelFileDescriptor2;
        ParcelFileDescriptor parcelFileDescriptor3;
        Thread thread;
        Network network = this.f17885;
        InterruptedException e = null;
        this.f17885 = null;
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService("connectivity");
        CountDownLatch countDownLatch = new CountDownLatch(1);
        vz0 vz0Var = new vz0(network, countDownLatch, 1);
        boolean z2 = false;
        try {
            try {
                if (network != null) {
                    try {
                        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().removeCapability(15).addTransportType(4).build(), vz0Var);
                        z = true;
                        e = null;
                    } catch (RuntimeException e2) {
                        e = e2;
                    }
                    this.f17869.incrementAndGet();
                    this.f17867.set(false);
                    this.f17868.set(false);
                    this.f17876.clear();
                    parcelFileDescriptor = this.f17871;
                    this.f17871 = null;
                    parcelFileDescriptor2 = this.f17873;
                    this.f17873 = null;
                    parcelFileDescriptor3 = this.f17872;
                    this.f17872 = null;
                    thread = this.f17870;
                    this.f17870 = null;
                    if (parcelFileDescriptor3 != null) {
                        try {
                            parcelFileDescriptor3.close();
                        } catch (IOException e3) {
                            e = e3;
                        }
                    }
                    e = null;
                    if (thread != null && thread != Thread.currentThread()) {
                        thread.interrupt();
                        try {
                            thread.join(1500L);
                        } catch (InterruptedException e4) {
                            e = e4;
                            Thread.currentThread().interrupt();
                        }
                        z2 = thread.isAlive();
                    }
                    if (parcelFileDescriptor != null) {
                        try {
                            parcelFileDescriptor.close();
                        } catch (IOException e5) {
                            if (e == null) {
                                e = e5;
                            } else {
                                e.addSuppressed(e5);
                            }
                        }
                    }
                    if (parcelFileDescriptor2 != null) {
                        try {
                            parcelFileDescriptor2.close();
                        } catch (IOException e6) {
                            if (e == null) {
                                e = e6;
                            } else {
                                e.addSuppressed(e6);
                            }
                        }
                    }
                    m10747();
                    if (e == null) {
                        throw new IllegalStateException(getString(R.string.vpn_stop_interrupted), e);
                    }
                    if (z2) {
                        throw new IllegalStateException(getString(R.string.vpn_reader_stop_failed));
                    }
                    if (e != null) {
                        throw new IllegalStateException(getString(R.string.vpn_interface_close_failed), e);
                    }
                    if (e != null) {
                        throw e;
                    }
                    if (network != null && connectivityManager.getNetworkCapabilities(network) != null && !countDownLatch.await(5L, TimeUnit.SECONDS)) {
                        throw new IllegalStateException(getString(R.string.vpn_routing_disconnect_failed));
                    }
                    if (z) {
                        return;
                    } else {
                        return;
                    }
                }
                e = null;
                this.f17869.incrementAndGet();
                this.f17867.set(false);
                this.f17868.set(false);
                this.f17876.clear();
                parcelFileDescriptor = this.f17871;
                this.f17871 = null;
                parcelFileDescriptor2 = this.f17873;
                this.f17873 = null;
                parcelFileDescriptor3 = this.f17872;
                this.f17872 = null;
                thread = this.f17870;
                this.f17870 = null;
                if (parcelFileDescriptor3 != null) {
                }
                e = null;
                if (thread != null) {
                    thread.interrupt();
                    thread.join(1500L);
                    z2 = thread.isAlive();
                }
                if (parcelFileDescriptor != null) {
                }
                if (parcelFileDescriptor2 != null) {
                }
                m10747();
                if (e == null) {
                }
            } finally {
                if (z) {
                    connectivityManager.unregisterNetworkCallback(vz0Var);
                }
            }
        } catch (InterruptedException e7) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(getString(R.string.vpn_stop_interrupted), e7);
        }
        z = false;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m10750(CustomDNSInfo customDNSInfo, boolean z) {
        if (this.f17871 != null || this.f17868.get()) {
            return;
        }
        this.f17868.set(true);
        try {
            if (!z) {
                try {
                    if (d43.m4597(getApplicationContext())) {
                        throw new Exception(getString(R.string.another_vpn_active));
                    }
                } catch (Exception e) {
                    d43.m4429(e.getMessage(), e.toString());
                    throw e;
                }
            }
            Network m10741 = m10741();
            if (this.f17886) {
                throw new IOException(getString(R.string.vpn_service_shutting_down));
            }
            VpnService.Builder builder = new VpnService.Builder(this);
            builder.setSession(getString(R.string.my_app_name) + " VPN");
            builder.setBlocking(true);
            builder.setUnderlyingNetworks(new Network[]{m10741});
            builder.addAddress("10.0.0.2", 24);
            builder.addAddress("fd00::2", 64);
            builder.addDnsServer("10.0.0.1");
            builder.addDnsServer("fd00::1");
            builder.addRoute("10.0.0.1", 32);
            builder.addRoute("fd00::1", 128);
            builder.allowFamily(OsConstants.AF_INET);
            builder.allowFamily(OsConstants.AF_INET6);
            builder.addAllowedApplication(getPackageName());
            ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService("connectivity");
            HashSet hashSet = new HashSet(Arrays.asList(connectivityManager.getAllNetworks()));
            CountDownLatch countDownLatch = new CountDownLatch(1);
            uz0 uz0Var = new uz0(this, hashSet, countDownLatch);
            connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().removeCapability(15).addTransportType(4).build(), uz0Var);
            try {
                this.f17871 = builder.establish();
                if (this.f17871 == null) {
                    throw new IOException(getString(R.string.vpn_establish_failed));
                }
                if (this.f17886) {
                    throw new IOException(getString(R.string.vpn_service_shutting_down));
                }
                ParcelFileDescriptor[] createPipe = ParcelFileDescriptor.createPipe();
                this.f17873 = createPipe[0];
                this.f17872 = createPipe[1];
                this.f17879 = customDNSInfo;
                this.f17867.set(true);
                this.f17870 = new Thread(this, "IDM-DNS-tunnel");
                this.f17870.start();
                if (!countDownLatch.await(5L, TimeUnit.SECONDS)) {
                    throw new IOException(getString(R.string.vpn_routing_unavailable));
                }
                if (this.f17886) {
                    throw new IOException(getString(R.string.vpn_service_shutting_down));
                }
                p7.m8078().m8117(new sz0(this, 1));
            } finally {
                connectivityManager.unregisterNetworkCallback(uz0Var);
            }
        } finally {
            this.f17868.set(false);
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m10751() {
        yy yyVar;
        synchronized (this.f17874) {
            yyVar = this.f17875;
            this.f17875 = null;
        }
        if (yyVar != null) {
            ((rr1) yyVar.f17017).f13030.m7372();
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m10752(String str, yz0 yz0Var, i31 i31Var, yy yyVar) {
        while (true) {
            ArrayDeque arrayDeque = yz0Var.f17041;
            if (arrayDeque.isEmpty()) {
                i31 i31Var2 = i31Var;
                if (yz0Var.f17048 && yz0Var.f17044 == 0) {
                    yyVar.m10270(lt2.m6869(i31Var2, yz0Var.f17052, yz0Var.f17045, 17, null));
                    yz0Var.f17052 = m10734(yz0Var.f17052, 1L);
                    this.f17876.remove(str, yz0Var);
                    return;
                }
                return;
            }
            int max = (int) Math.max(0L, yz0Var.f17046 - ((yz0Var.f17052 - yz0Var.f17049) & 4294967295L));
            if (max == 0) {
                return;
            }
            byte[] bArr = (byte[]) arrayDeque.peek();
            int length = bArr.length;
            int min = Math.min(length - yz0Var.f17042, Math.min(max, yz0Var.f17047));
            int i2 = yz0Var.f17042;
            byte[] copyOfRange = Arrays.copyOfRange(bArr, i2, i2 + min);
            i31 i31Var3 = i31Var;
            yyVar.m10270(lt2.m6869(i31Var3, yz0Var.f17052, yz0Var.f17045, 24, copyOfRange));
            yz0Var.f17052 = m10734(yz0Var.f17052, min);
            int i3 = yz0Var.f17042 + min;
            yz0Var.f17042 = i3;
            if (i3 == length) {
                arrayDeque.remove();
                yz0Var.f17042 = 0;
            }
            i31Var = i31Var3;
        }
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final byte[] m10753(URL url, byte[] bArr, Network network, int i2) {
        String str;
        rr1 rr1Var;
        rr1 rr1Var2;
        if (i2 <= 5) {
            boolean z = false;
            String lowerCase = d43.m4429(url.getProtocol(), "").toLowerCase(Locale.ROOT);
            if (d43.m4273(lowerCase, "https")) {
                if (TextUtils.isEmpty(url.getHost())) {
                    throw new UnknownHostException(String.valueOf(url));
                }
                h52 create = h52.create(bArr, f17866);
                y42 y42Var = new y42();
                y42Var.m10033(url.toString());
                create.getClass();
                y42Var.m10031("POST", create);
                y42Var.m10032("Accept", "application/dns-message");
                y42Var.m10032("User-Agent", d43.m4573(d43.f4112));
                ma maVar = new ma(y42Var);
                yy yyVar = this.f17875;
                if (yyVar == null || !m10738((Network) yyVar.f17018, network)) {
                    synchronized (this.f17874) {
                        yy yyVar2 = this.f17875;
                        if (yyVar2 != null) {
                            boolean m10738 = m10738((Network) yyVar2.f17018, network);
                            Object obj = yyVar2.f17017;
                            if (m10738) {
                                rr1Var2 = (rr1) obj;
                            } else {
                                rr1Var = (rr1) obj;
                            }
                        } else {
                            rr1Var = null;
                        }
                        rr1 m10754 = m10754(network);
                        this.f17875 = new yy(m10754, network, z);
                        if (rr1Var != null) {
                            rr1Var.f13030.m7372();
                        }
                        rr1Var2 = m10754;
                    }
                } else {
                    rr1Var2 = (rr1) yyVar.f17017;
                }
                v52 m5262 = new f22(rr1Var2, maVar).m5262();
                try {
                    int i3 = m5262.f15012;
                    if (i3 >= 300 && i3 < 400) {
                        String m9610 = v52.m9610(m5262, "Location");
                        if (!TextUtils.isEmpty(m9610)) {
                            byte[] m10753 = m10753(new URL(url, m9610), bArr, network, i2 + 1);
                            m5262.close();
                            return m10753;
                        }
                    } else if (i3 == 200) {
                        y52 y52Var = m5262.f15009;
                        if (y52Var != null) {
                            byte[] m10047 = y52Var.m10047();
                            String m96102 = v52.m9610(m5262, "Age");
                            if (m96102 != null) {
                                try {
                                    long parseLong = Long.parseLong(m96102);
                                    if (parseLong < 0) {
                                        throw new IOException("Invalid DoH Age");
                                    }
                                    m10047 = new e80(m10047).m5096(parseLong, m10047);
                                } catch (NumberFormatException e) {
                                    throw new IOException("Invalid DoH Age", e);
                                }
                            }
                            m5262.close();
                            return m10047;
                        }
                    } else {
                        Objects.toString(m5262.f15011);
                    }
                    m5262.close();
                    return null;
                } catch (Throwable th) {
                    try {
                        m5262.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            str = f30.m5292("Unsupported DoH protocol: ", lowerCase);
        } else {
            str = "Too many DoH redirects";
        }
        vk0.m9708(str);
        return null;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final rr1 m10754(Network network) {
        String str;
        qr1 qr1Var = new qr1();
        mz mzVar = new mz(this, network);
        if (mzVar != qr1Var.f12457) {
            qr1Var.f12475 = null;
        }
        qr1Var.f12457 = mzVar;
        xz0 xz0Var = new xz0(this, network);
        if (xz0Var != qr1Var.f12454) {
            qr1Var.f12475 = null;
        }
        qr1Var.f12454 = xz0Var;
        qz1 qz1Var = qz1.HTTP_2;
        qz1 qz1Var2 = qz1.HTTP_1_1;
        List asList = Arrays.asList(qz1Var, qz1Var2);
        asList.getClass();
        ArrayList arrayList = new ArrayList(asList);
        qz1 qz1Var3 = qz1.H2_PRIOR_KNOWLEDGE;
        if (!arrayList.contains(qz1Var3) && !arrayList.contains(qz1Var2)) {
            str = "protocols must contain h2_prior_knowledge or http/1.1: ";
        } else if (arrayList.contains(qz1Var3) && arrayList.size() > 1) {
            str = "protocols containing h2_prior_knowledge cannot use other protocols: ";
        } else {
            if (!arrayList.contains(qz1.HTTP_1_0)) {
                if (arrayList.contains(null)) {
                    jk.m6316("protocols must not contain null");
                    return null;
                }
                arrayList.remove(qz1.SPDY_3);
                if (!arrayList.equals(qr1Var.f12484)) {
                    qr1Var.f12475 = null;
                }
                List unmodifiableList = Collections.unmodifiableList(arrayList);
                unmodifiableList.getClass();
                qr1Var.f12484 = unmodifiableList;
                qr1Var.m8694(Proxy.NO_PROXY);
                qr1Var.f12466 = false;
                qr1Var.f12467 = false;
                TimeUnit timeUnit = TimeUnit.SECONDS;
                timeUnit.getClass();
                qr1Var.f12482 = ve3.m9670("timeout", 5L, timeUnit);
                qr1Var.f12479 = ve3.m9670("timeout", 5L, timeUnit);
                qr1Var.O = ve3.m9670("timeout", 5L, timeUnit);
                return new rr1(qr1Var);
            }
            str = "protocols must not contain http/1.0: ";
        }
        c53.m3926(arrayList, str);
        return null;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final Socket m10755(Network network) {
        Socket socket = new Socket(Proxy.NO_PROXY);
        try {
            socket.setSoTimeout(5000);
            if (!protect(socket)) {
                throw new IOException("Failed to protect socket from VPN");
            }
            if (network != null) {
                network.bindSocket(socket);
            }
            return socket;
        } catch (IOException e) {
            socket.close();
            throw e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final byte[] m10756(byte[] bArr, boolean z, ct ctVar) {
        Exception e;
        Socket socket;
        ?? r0 = 0;
        try {
            try {
                Network network = (Network) ctVar.f3842;
                socket = m10755(network);
                try {
                    socket.setSoTimeout(5000);
                    pt0 dnsServerInfoForResolution = ((CustomDNSInfo) ctVar.f3843).getDnsServerInfoForResolution(z, 53);
                    String str = dnsServerInfoForResolution.f11818;
                    int i2 = dnsServerInfoForResolution.f11817;
                    InetAddress m10736 = m10736(str, network);
                    if (m10736 == null) {
                        throw new UnknownHostException(str);
                    }
                    socket.connect(new InetSocketAddress(m10736, i2), 5000);
                    OutputStream outputStream = socket.getOutputStream();
                    outputStream.write((bArr.length >> 8) & 255);
                    outputStream.write(bArr.length & 255);
                    outputStream.write(bArr);
                    outputStream.flush();
                    byte[] m4656 = d43.m4656(socket.getInputStream());
                    d43.m4387(socket);
                    return m4656;
                } catch (Exception e2) {
                    e = e2;
                    e.getMessage();
                    d43.m4387(socket);
                    return null;
                }
            } catch (Throwable th) {
                r0 = this;
                th = th;
                d43.m4387(r0);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            socket = null;
        } catch (Throwable th2) {
            th = th2;
            d43.m4387(r0);
            throw th;
        }
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final byte[] m10757(byte[] bArr, boolean z, ct ctVar) {
        Network network = (Network) ctVar.f3842;
        try {
            DatagramSocket datagramSocket = new DatagramSocket();
            if (!protect(datagramSocket)) {
                d43.m4387(datagramSocket);
                throw new IOException("Failed to protect datagram socket from VPN");
            }
            if (network != null) {
                try {
                    network.bindSocket(datagramSocket);
                } catch (IOException e) {
                    datagramSocket.close();
                    throw e;
                }
            }
            try {
                pt0 dnsServerInfoForResolution = ((CustomDNSInfo) ctVar.f3843).getDnsServerInfoForResolution(z, 53);
                datagramSocket.connect(m10736(dnsServerInfoForResolution.f11818, network), dnsServerInfoForResolution.f11817);
                datagramSocket.send(new DatagramPacket(bArr, bArr.length));
                e80 e80Var = new e80(bArr);
                long elapsedRealtime = SystemClock.elapsedRealtime() + 5000;
                byte[] bArr2 = new byte[65535];
                while (m10746(ctVar)) {
                    long elapsedRealtime2 = elapsedRealtime - SystemClock.elapsedRealtime();
                    if (elapsedRealtime2 <= 0) {
                        throw new SocketTimeoutException("DNS response timeout");
                    }
                    datagramSocket.setSoTimeout((int) elapsedRealtime2);
                    DatagramPacket datagramPacket = new DatagramPacket(bArr2, 65535);
                    datagramSocket.receive(datagramPacket);
                    byte[] copyOf = Arrays.copyOf(datagramPacket.getData(), datagramPacket.getLength());
                    if (new e80(copyOf).m5097(e80Var)) {
                        datagramSocket.close();
                        return copyOf;
                    }
                }
                datagramSocket.close();
                return null;
            } finally {
            }
        } catch (IOException e2) {
            e2.getMessage();
            return null;
        }
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final void m10758(boolean z) {
        Context applicationContext = getApplicationContext();
        rz0.m9022(this);
        kq1 kq1Var = new kq1(applicationContext, "idm_plus_download_vpn_notification");
        kq1Var.f8530.icon = R.drawable.ic_action_connect_vpn_dark;
        kq1Var.f8512 = 1;
        kq1Var.f8530.when = System.currentTimeMillis();
        kq1Var.m6570(getString(R.string.vpn_notification_status, getString(z ? R.string.connected : R.string.connecting)));
        kq1Var.m6574(2, true);
        kq1Var.m6572();
        String upperCase = getString(R.string.disconnect).toUpperCase(getResources().getConfiguration().locale);
        Context applicationContext2 = getApplicationContext();
        Intent putExtra = new Intent(getApplicationContext(), (Class<?>) IDMVpnService.class).setAction("com.turbr00t.idm.action.VPN_DISCONNECT").putExtra("extra_custom_dns_info", this.f17879);
        HashMap hashMap = d43.O;
        kq1Var.m6576(new eq1(R.drawable.ic_action_ic_close, upperCase, PendingIntent.getService(applicationContext2, 7, putExtra, 201326592)));
        if (Build.VERSION.SDK_INT >= 31) {
            kq1Var.f8531 = 1;
        }
        startForeground(7, kq1Var.m6578());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v6, types: [javax.net.ssl.SSLSocketFactory] */
    /* JADX WARN: Type inference failed for: r7v0, types: [idm.internet.download.manager.IDMVpnService] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.net.Socket, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v0, types: [boolean] */
    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final byte[] m10759(byte[] bArr, boolean z, ct ctVar) {
        Throwable th;
        Exception e;
        SSLSocket sSLSocket;
        Closeable closeable = null;
        try {
            try {
                pt0 dnsServerInfoForResolution = ((CustomDNSInfo) ctVar.f3843).getDnsServerInfoForResolution(z, 853);
                String str = dnsServerInfoForResolution.f11818;
                String m4429 = d43.m4429(dnsServerInfoForResolution.f11819, m10732(str) ? null : str);
                if (!TextUtils.isEmpty(m4429)) {
                    String trim = m4429.trim();
                    if (!m10732(trim) && d43.m4292(trim)) {
                        int i2 = dnsServerInfoForResolution.f11817;
                        Network network = (Network) ctVar.f3842;
                        InetAddress m10736 = m10736(str, network);
                        if (m10736 == null) {
                            throw new UnknownHostException(str);
                        }
                        this = m10755(network);
                        try {
                            this.connect(new InetSocketAddress(m10736, i2), 5000);
                            sSLSocket = (SSLSocket) ((SSLSocketFactory) SSLSocketFactory.getDefault()).createSocket(this, m4429, i2, true);
                            try {
                                sSLSocket.setSoTimeout(5000);
                                SSLParameters sSLParameters = sSLSocket.getSSLParameters();
                                sSLParameters.setEndpointIdentificationAlgorithm("HTTPS");
                                if (!m10732(m4429)) {
                                    sSLParameters.setServerNames(Collections.singletonList(new SNIHostName(m4429)));
                                }
                                sSLSocket.setSSLParameters(sSLParameters);
                                sSLSocket.startHandshake();
                                OutputStream outputStream = sSLSocket.getOutputStream();
                                outputStream.write((bArr.length >> 8) & 255);
                                outputStream.write(bArr.length & 255);
                                outputStream.write(bArr);
                                outputStream.flush();
                                byte[] m4656 = d43.m4656(sSLSocket.getInputStream());
                                d43.m4387(sSLSocket);
                                d43.m4387(this);
                                return m4656;
                            } catch (Exception e2) {
                                e = e2;
                                e.getMessage();
                                d43.m4387(sSLSocket);
                                d43.m4387(this);
                                return null;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            sSLSocket = null;
                        } catch (Throwable th2) {
                            th = th2;
                            d43.m4387(closeable);
                            d43.m4387(this);
                            throw th;
                        }
                    }
                }
                throw new SSLPeerUnverifiedException("DoT TLS hostname is required for " + str);
            } catch (Throwable th3) {
                th = th3;
                closeable = z;
            }
        } catch (Exception e4) {
            e = e4;
            this = 0;
            sSLSocket = null;
        } catch (Throwable th4) {
            th = th4;
            this = 0;
        }
    }
}
