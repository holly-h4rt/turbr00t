package i;

import acr.browser.lightning.view.Barcode;
import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.Base64;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.aspsine.multithreaddownload.util.Credential;
import com.aspsine.multithreaddownload.util.Resume;
import com.frostwire.jlibtorrent.swig.add_torrent_params;
import com.frostwire.jlibtorrent.swig.error_code;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.lang.ref.WeakReference;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class pu implements Runnable {
    public final long O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final String f11823;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f11824;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final int f11825;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final WeakReference f11826;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public String f11827;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final String f11828;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final DownloadInfo f11829;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public int f11830;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public final String f11831;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public String f11832;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final lu f11833;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public volatile long f11834;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final boolean f11835;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final boolean f11836;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public volatile int f11837;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public volatile long f11838;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final String f11839;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final String f11840;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final String f11841;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final String f11842;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final boolean f11843;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final String f11844;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final Map f11845;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final int f11846;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final String f11847;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public final AtomicReference f11848;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public final AtomicBoolean f11850;

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public final mz f11851;

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public final int f11852;

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public boolean f11853;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public volatile boolean f11854;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public boolean f11855 = false;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public boolean f11849 = true;

    public pu(Context context, int i2, int i3, int i4, String str, lu luVar, String str2, String str3, String str4, boolean z, Map map) {
        String str5;
        String str6;
        Credential m4478;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f11850 = atomicBoolean;
        this.f11848 = new AtomicReference();
        this.f11853 = false;
        this.f11851 = new mz(this, 11);
        this.f11826 = new WeakReference(context);
        this.f11829 = null;
        this.f11827 = str;
        this.f11825 = i2;
        this.f11846 = i3;
        this.f11852 = i4 == 0 ? 1 : i4;
        this.f11824 = 1;
        this.f11842 = "";
        if (d43.m4749(str) || (m4478 = d43.m4478(str)) == null) {
            str5 = "";
            str6 = str5;
        } else {
            str6 = m4478.getUsername();
            str5 = m4478.getPassword();
        }
        this.f11847 = str6;
        this.f11841 = str5;
        this.O = 0L;
        this.f11840 = str2;
        this.f11839 = d43.m4270(str) ? "" : (!d43.m4725(context) || d43.m4750(str, str3, str4)) ? str2 : d43.m4525(context);
        this.f11844 = null;
        this.f11833 = luVar;
        this.f11843 = true;
        this.f11835 = z;
        this.f11828 = str3;
        this.f11823 = str4;
        this.f11836 = false;
        this.f11831 = null;
        atomicBoolean.set(false);
        this.f11845 = map != null ? map : null;
    }

    public pu(Context context, DownloadInfo downloadInfo, String str, String str2, long j, String str3, String str4, lu luVar, String str5, String str6, boolean z, boolean z2, String str7, String str8, boolean z3, String str9, int i2, Map map) {
        Credential m4478;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f11850 = atomicBoolean;
        this.f11848 = new AtomicReference();
        this.f11853 = false;
        this.f11851 = new mz(this, 11);
        this.f11826 = new WeakReference(context);
        this.f11829 = downloadInfo;
        this.f11852 = 1;
        this.f11824 = i2;
        this.f11825 = 0;
        this.f11846 = 0;
        this.f11827 = str;
        this.f11842 = str2;
        if (!d43.m4749(str) && ((d43.m4749(str3) || d43.m4749(str4)) && (m4478 = d43.m4478(str)) != null)) {
            str3 = m4478.getUsername();
            str4 = m4478.getPassword();
        }
        this.f11847 = str3;
        this.f11841 = str4;
        this.O = j;
        this.f11840 = str5;
        this.f11839 = str5;
        this.f11844 = str6;
        this.f11833 = luVar;
        this.f11843 = z;
        this.f11835 = z2;
        this.f11828 = str7;
        this.f11823 = str8;
        this.f11836 = z3;
        this.f11831 = str9;
        atomicBoolean.set(false);
        this.f11845 = map == null ? downloadInfo != null ? downloadInfo.getAdditionalHeadersMap() : null : map;
    }

    public final boolean isCanceled() {
        return this.f11837 == 107;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            try {
                this.f11838 = System.currentTimeMillis();
                this.f11837 = 102;
                try {
                    this.f11833.onConnecting();
                } catch (Throwable unused) {
                }
                m8253();
            } catch (q80 e) {
                try {
                    if (this.f11852 == 3) {
                        this.f11833.onResponse(null, this.f11825, this.f11846, R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu, e.getMessage(), this.f11827, null, this.f11839, "", "", 0L, false, this.f11828, this.f11823, null, null, false, this.f11832, this.f11830, 0, 0, "", false, d43.m4459(this.f11845), null);
                    } else {
                        int i2 = e.f12082;
                        if (i2 == 106) {
                            this.f11837 = 106;
                            this.f11833.onConnectPaused();
                        } else if (i2 != 107) {
                            this.f11837 = i2;
                            this.f11833.onConnectFailed(e, this.f11837, this.f11834);
                        } else {
                            this.f11837 = 107;
                            this.f11833.onConnectCanceled();
                        }
                    }
                } catch (Throwable unused2) {
                }
            }
        } finally {
            this.f11848.set(null);
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final Context m8251() {
        WeakReference weakReference = this.f11826;
        return weakReference.get() == null ? d43.f4112 : (Context) weakReference.get();
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final boolean m8252() {
        return this.f11837 == 106;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(82:4|(3:752|753|(7:759|760|761|762|(1:764)(1:767)|765|766))|6|7|8|9|(10:10|11|(3:733|734|(3:736|(1:742)(1:740)|741))|13|14|15|(4:712|713|(1:715)(2:717|(1:719)(1:720))|716)(1:17)|18|19|(6:695|696|697|698|699|700)(12:21|22|23|(4:666|667|(2:669|(2:671|(3:673|674|675)(3:678|679|680))(3:681|682|683))|684)|27|28|29|30|31|32|33|34))|(4:36|37|38|(21:40|41|42|44|45|(1:47)|48|(1:50)|51|(36:331|332|(1:334)(1:579)|335|336|338|339|340|341|342|(2:559|560)(1:344)|345|346|(3:486|487|(33:489|490|491|492|(3:532|533|(28:535|(1:537)(3:538|(1:540)|541)|496|497|498|499|(2:501|(2:503|(21:505|350|351|352|353|354|355|356|357|358|359|360|(3:381|382|(16:384|385|386|387|388|(4:435|436|(3:439|(2:441|442)(1:443)|437)|444)|390|(2:432|433)|392|(3:394|395|369)|396|(4:398|(1:400)(1:430)|401|(5:403|(2:425|426)(2:405|(3:407|408|409))|410|368|369))|431|410|368|369))|362|363|364|365|366|367|368|369))(2:506|(2:515|(2:517|(21:519|350|351|352|353|354|355|356|357|358|359|360|(0)|362|363|364|365|366|367|368|369))(2:520|(2:522|(21:524|350|351|352|353|354|355|356|357|358|359|360|(0)|362|363|364|365|366|367|368|369))))(2:512|(21:514|350|351|352|353|354|355|356|357|358|359|360|(0)|362|363|364|365|366|367|368|369))))|349|350|351|352|353|354|355|356|357|358|359|360|(0)|362|363|364|365|366|367|368|369))|494|495|496|497|498|499|(0)|349|350|351|352|353|354|355|356|357|358|359|360|(0)|362|363|364|365|366|367|368|369))|348|349|350|351|352|353|354|355|356|357|358|359|360|(0)|362|363|364|365|366|367|368|369)(3:56|57|58)|59|(4:63|64|65|(1:67))|70|71|(4:79|(2:80|(2:82|(2:85|86)(1:84))(2:91|92))|87|(1:89))|93|94|95|96|97|98))|595|596|597|598|(2:600|(2:602|(3:604|605|606)(3:642|643|644))(3:645|646|647))|648|609|610|611|612|613|614|615|616|617|618|619|620|41|42|44|45|(0)|48|(0)|51|(2:53|54)|331|332|(0)(0)|335|336|338|339|340|341|342|(0)(0)|345|346|(0)|348|349|350|351|352|353|354|355|356|357|358|359|360|(0)|362|363|364|365|366|367|368|369|59|(5:61|63|64|65|(0))|70|71|(6:73|77|79|(3:80|(0)(0)|84)|87|(0))|93|94|95|96|97|98) */
    /* JADX WARN: Can't wrap try/catch for region: R(91:4|(3:752|753|(7:759|760|761|762|(1:764)(1:767)|765|766))|6|7|8|9|10|11|(3:733|734|(3:736|(1:742)(1:740)|741))|13|14|15|(4:712|713|(1:715)(2:717|(1:719)(1:720))|716)(1:17)|18|19|(6:695|696|697|698|699|700)(12:21|22|23|(4:666|667|(2:669|(2:671|(3:673|674|675)(3:678|679|680))(3:681|682|683))|684)|27|28|29|30|31|32|33|34)|(4:36|37|38|(21:40|41|42|44|45|(1:47)|48|(1:50)|51|(36:331|332|(1:334)(1:579)|335|336|338|339|340|341|342|(2:559|560)(1:344)|345|346|(3:486|487|(33:489|490|491|492|(3:532|533|(28:535|(1:537)(3:538|(1:540)|541)|496|497|498|499|(2:501|(2:503|(21:505|350|351|352|353|354|355|356|357|358|359|360|(3:381|382|(16:384|385|386|387|388|(4:435|436|(3:439|(2:441|442)(1:443)|437)|444)|390|(2:432|433)|392|(3:394|395|369)|396|(4:398|(1:400)(1:430)|401|(5:403|(2:425|426)(2:405|(3:407|408|409))|410|368|369))|431|410|368|369))|362|363|364|365|366|367|368|369))(2:506|(2:515|(2:517|(21:519|350|351|352|353|354|355|356|357|358|359|360|(0)|362|363|364|365|366|367|368|369))(2:520|(2:522|(21:524|350|351|352|353|354|355|356|357|358|359|360|(0)|362|363|364|365|366|367|368|369))))(2:512|(21:514|350|351|352|353|354|355|356|357|358|359|360|(0)|362|363|364|365|366|367|368|369))))|349|350|351|352|353|354|355|356|357|358|359|360|(0)|362|363|364|365|366|367|368|369))|494|495|496|497|498|499|(0)|349|350|351|352|353|354|355|356|357|358|359|360|(0)|362|363|364|365|366|367|368|369))|348|349|350|351|352|353|354|355|356|357|358|359|360|(0)|362|363|364|365|366|367|368|369)(3:56|57|58)|59|(4:63|64|65|(1:67))|70|71|(4:79|(2:80|(2:82|(2:85|86)(1:84))(2:91|92))|87|(1:89))|93|94|95|96|97|98))|595|596|597|598|(2:600|(2:602|(3:604|605|606)(3:642|643|644))(3:645|646|647))|648|609|610|611|612|613|614|615|616|617|618|619|620|41|42|44|45|(0)|48|(0)|51|(2:53|54)|331|332|(0)(0)|335|336|338|339|340|341|342|(0)(0)|345|346|(0)|348|349|350|351|352|353|354|355|356|357|358|359|360|(0)|362|363|364|365|366|367|368|369|59|(5:61|63|64|65|(0))|70|71|(6:73|77|79|(3:80|(0)(0)|84)|87|(0))|93|94|95|96|97|98) */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0ae0, code lost:
    
        r0 = r12.mo8313() + " - " + r0.getMessage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0b0c, code lost:
    
        r2 = r12.mo8324(-1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0b19, code lost:
    
        r2 = i.d43.m4621(r12, false, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0b3b, code lost:
    
        r5 = r12.mo8316();
        r7 = new java.io.ByteArrayOutputStream();
        r11 = 64;
        r10 = new byte[64];
        r13 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0b49, code lost:
    
        r15 = r5.read(r10, r13, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0b4e, code lost:
    
        if (r15 == (-1)) goto L1385;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0b50, code lost:
    
        r7.write(r10, r13, r15);
        r13 = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0b59, code lost:
    
        if (r7.size() > 16) goto L1384;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0b5f, code lost:
    
        r11 = 64;
        r13 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0b5b, code lost:
    
        r7.reset();
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0b69, code lost:
    
        if (r7.size() == r13) goto L589;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0b79, code lost:
    
        r16 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0b7c, code lost:
    
        r78.f11833.onPotentialM3u8AesKey(r78.f11846, r78.f11827, r78.f11828, r78.f11823, android.util.Base64.encodeToString(r7.toByteArray(), 2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0baf, code lost:
    
        r21 = r12.getAdditionalHeaders();
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0bcf, code lost:
    
        r39 = r12.mo8317();
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0bb4, code lost:
    
        r21 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0b63, code lost:
    
        r13 = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0b11, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0afb, code lost:
    
        r0 = r0.getMessage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x0760, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x0761, code lost:
    
        r6 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x0771, code lost:
    
        r38 = r4;
        r40 = 103;
        r3 = r48;
        r9 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x075e, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:375:0x0766, code lost:
    
        r6 = r3;
        r38 = r4;
        r3 = r48;
        r9 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:377:0x076e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x076f, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x0763, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x0764, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:434:0x05c8, code lost:
    
        if (r6.size() == 0) goto L267;
     */
    /* JADX WARN: Code restructure failed: missing block: B:467:0x077c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:468:0x077a, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:470:0x0784, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:471:0x0785, code lost:
    
        r28 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:472:0x077e, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:473:0x077f, code lost:
    
        r28 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:475:0x079d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:476:0x079e, code lost:
    
        r8 = r3;
        r28 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:477:0x078a, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:478:0x078b, code lost:
    
        r8 = r3;
        r28 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:480:0x07a9, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:481:0x07aa, code lost:
    
        r28 = r10;
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:483:0x07a3, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:484:0x07a4, code lost:
    
        r28 = r10;
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:566:0x07b3, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:567:0x07c7, code lost:
    
        r48 = r8;
        r28 = r10;
        r3 = "";
        r4 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:568:0x07b1, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:569:0x07b8, code lost:
    
        r48 = r8;
        r28 = r10;
        r3 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:571:0x07c4, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:572:0x07c5, code lost:
    
        r73 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:573:0x07b5, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:574:0x07b6, code lost:
    
        r73 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:575:0x07e3, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:576:0x07e4, code lost:
    
        r73 = r3;
        r28 = r10;
        r3 = "";
        r4 = r3;
        r6 = null;
        r40 = 102;
        r36 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:577:0x07d6, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:578:0x07d7, code lost:
    
        r73 = r3;
        r28 = r10;
        r3 = "";
        r41 = 102;
        r36 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:581:0x07fa, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:582:0x07fb, code lost:
    
        r28 = r10;
        r46 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:584:0x07f3, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:585:0x07f4, code lost:
    
        r28 = r10;
        r46 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:586:0x0808, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:587:0x0809, code lost:
    
        r28 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:588:0x0845, code lost:
    
        r46 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:589:0x0801, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:590:0x0802, code lost:
    
        r28 = r10;
        r46 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:622:0x0814, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:623:0x0815, code lost:
    
        r28 = r10;
        r11 = r46;
        r61 = r61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:624:0x0844, code lost:
    
        r12 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:625:0x080c, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:626:0x080d, code lost:
    
        r28 = r10;
        r11 = r46;
        r61 = r61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:627:0x0838, code lost:
    
        r12 = r4;
        r46 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:630:0x0820, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:631:0x0821, code lost:
    
        r28 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:632:0x0842, code lost:
    
        r11 = r46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:633:0x081c, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:634:0x081d, code lost:
    
        r28 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:635:0x0836, code lost:
    
        r11 = r46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:637:0x082a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:638:0x082b, code lost:
    
        r28 = r10;
        r61 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:639:0x0824, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:640:0x0825, code lost:
    
        r28 = r10;
        r61 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:649:0x083c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:650:0x083d, code lost:
    
        r28 = r10;
        r61 = r11;
        r4 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:651:0x0830, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:652:0x0831, code lost:
    
        r28 = r10;
        r61 = r11;
        r4 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:857:0x0f91, code lost:
    
        if (new com.frostwire.jlibtorrent.TorrentInfo(r0.m7038()).isValid() != false) goto L746;
     */
    /* JADX WARN: Code restructure failed: missing block: B:869:0x0fba, code lost:
    
        if (r0.value() == 0) goto L746;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1059:0x18b1 A[Catch: all -> 0x1906, TryCatch #138 {all -> 0x1906, blocks: (B:1109:0x16b9, B:1111:0x16bd, B:1113:0x16c5, B:1114:0x16c9, B:1115:0x16e5, B:1116:0x16e6, B:1118:0x16ec, B:1120:0x16f2, B:1121:0x1704, B:1122:0x1705, B:1123:0x1717, B:901:0x175e, B:903:0x1762, B:905:0x176a, B:906:0x176e, B:907:0x1784, B:908:0x1785, B:910:0x178b, B:912:0x1791, B:913:0x179e, B:914:0x179f, B:915:0x17ac, B:882:0x17ff, B:884:0x1803, B:886:0x180b, B:887:0x180f, B:888:0x1825, B:889:0x1826, B:891:0x182c, B:893:0x1832, B:894:0x183f, B:897:0x1840, B:898:0x184d, B:1089:0x1853, B:1091:0x1857, B:1093:0x185f, B:1094:0x1863, B:1095:0x187f, B:1096:0x1880, B:1098:0x1886, B:1100:0x188c, B:1101:0x1899, B:1102:0x189a, B:1103:0x18a7, B:1057:0x18ad, B:1059:0x18b1, B:1061:0x18b9, B:1062:0x18bd, B:1063:0x18d9, B:1064:0x18da, B:1066:0x18e0, B:1068:0x18ea, B:1069:0x18f7, B:1070:0x18f8, B:1071:0x1905), top: B:871:0x0fc8 }] */
    /* JADX WARN: Removed duplicated region for block: B:1064:0x18da A[Catch: all -> 0x1906, TryCatch #138 {all -> 0x1906, blocks: (B:1109:0x16b9, B:1111:0x16bd, B:1113:0x16c5, B:1114:0x16c9, B:1115:0x16e5, B:1116:0x16e6, B:1118:0x16ec, B:1120:0x16f2, B:1121:0x1704, B:1122:0x1705, B:1123:0x1717, B:901:0x175e, B:903:0x1762, B:905:0x176a, B:906:0x176e, B:907:0x1784, B:908:0x1785, B:910:0x178b, B:912:0x1791, B:913:0x179e, B:914:0x179f, B:915:0x17ac, B:882:0x17ff, B:884:0x1803, B:886:0x180b, B:887:0x180f, B:888:0x1825, B:889:0x1826, B:891:0x182c, B:893:0x1832, B:894:0x183f, B:897:0x1840, B:898:0x184d, B:1089:0x1853, B:1091:0x1857, B:1093:0x185f, B:1094:0x1863, B:1095:0x187f, B:1096:0x1880, B:1098:0x1886, B:1100:0x188c, B:1101:0x1899, B:1102:0x189a, B:1103:0x18a7, B:1057:0x18ad, B:1059:0x18b1, B:1061:0x18b9, B:1062:0x18bd, B:1063:0x18d9, B:1064:0x18da, B:1066:0x18e0, B:1068:0x18ea, B:1069:0x18f7, B:1070:0x18f8, B:1071:0x1905), top: B:871:0x0fc8 }] */
    /* JADX WARN: Removed duplicated region for block: B:1076:0x17b3 A[Catch: all -> 0x17f2, TryCatch #123 {all -> 0x17f2, blocks: (B:1034:0x171b, B:1036:0x171f, B:1038:0x1725, B:1040:0x172b, B:1042:0x1731, B:1044:0x1737, B:1045:0x1744, B:1048:0x1745, B:1049:0x1752, B:1050:0x1753, B:1074:0x17af, B:1076:0x17b3, B:1078:0x17b9, B:1080:0x17c3, B:1081:0x17d0, B:1082:0x17d1, B:1083:0x17de, B:1084:0x17df, B:1085:0x17f1), top: B:871:0x0fc8 }] */
    /* JADX WARN: Removed duplicated region for block: B:1084:0x17df A[Catch: all -> 0x17f2, TryCatch #123 {all -> 0x17f2, blocks: (B:1034:0x171b, B:1036:0x171f, B:1038:0x1725, B:1040:0x172b, B:1042:0x1731, B:1044:0x1737, B:1045:0x1744, B:1048:0x1745, B:1049:0x1752, B:1050:0x1753, B:1074:0x17af, B:1076:0x17b3, B:1078:0x17b9, B:1080:0x17c3, B:1081:0x17d0, B:1082:0x17d1, B:1083:0x17de, B:1084:0x17df, B:1085:0x17f1), top: B:871:0x0fc8 }] */
    /* JADX WARN: Removed duplicated region for block: B:1091:0x1857 A[Catch: all -> 0x1906, TryCatch #138 {all -> 0x1906, blocks: (B:1109:0x16b9, B:1111:0x16bd, B:1113:0x16c5, B:1114:0x16c9, B:1115:0x16e5, B:1116:0x16e6, B:1118:0x16ec, B:1120:0x16f2, B:1121:0x1704, B:1122:0x1705, B:1123:0x1717, B:901:0x175e, B:903:0x1762, B:905:0x176a, B:906:0x176e, B:907:0x1784, B:908:0x1785, B:910:0x178b, B:912:0x1791, B:913:0x179e, B:914:0x179f, B:915:0x17ac, B:882:0x17ff, B:884:0x1803, B:886:0x180b, B:887:0x180f, B:888:0x1825, B:889:0x1826, B:891:0x182c, B:893:0x1832, B:894:0x183f, B:897:0x1840, B:898:0x184d, B:1089:0x1853, B:1091:0x1857, B:1093:0x185f, B:1094:0x1863, B:1095:0x187f, B:1096:0x1880, B:1098:0x1886, B:1100:0x188c, B:1101:0x1899, B:1102:0x189a, B:1103:0x18a7, B:1057:0x18ad, B:1059:0x18b1, B:1061:0x18b9, B:1062:0x18bd, B:1063:0x18d9, B:1064:0x18da, B:1066:0x18e0, B:1068:0x18ea, B:1069:0x18f7, B:1070:0x18f8, B:1071:0x1905), top: B:871:0x0fc8 }] */
    /* JADX WARN: Removed duplicated region for block: B:1096:0x1880 A[Catch: all -> 0x1906, TryCatch #138 {all -> 0x1906, blocks: (B:1109:0x16b9, B:1111:0x16bd, B:1113:0x16c5, B:1114:0x16c9, B:1115:0x16e5, B:1116:0x16e6, B:1118:0x16ec, B:1120:0x16f2, B:1121:0x1704, B:1122:0x1705, B:1123:0x1717, B:901:0x175e, B:903:0x1762, B:905:0x176a, B:906:0x176e, B:907:0x1784, B:908:0x1785, B:910:0x178b, B:912:0x1791, B:913:0x179e, B:914:0x179f, B:915:0x17ac, B:882:0x17ff, B:884:0x1803, B:886:0x180b, B:887:0x180f, B:888:0x1825, B:889:0x1826, B:891:0x182c, B:893:0x1832, B:894:0x183f, B:897:0x1840, B:898:0x184d, B:1089:0x1853, B:1091:0x1857, B:1093:0x185f, B:1094:0x1863, B:1095:0x187f, B:1096:0x1880, B:1098:0x1886, B:1100:0x188c, B:1101:0x1899, B:1102:0x189a, B:1103:0x18a7, B:1057:0x18ad, B:1059:0x18b1, B:1061:0x18b9, B:1062:0x18bd, B:1063:0x18d9, B:1064:0x18da, B:1066:0x18e0, B:1068:0x18ea, B:1069:0x18f7, B:1070:0x18f8, B:1071:0x1905), top: B:871:0x0fc8 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0ae0 A[Catch: all -> 0x0c18, TryCatch #147 {all -> 0x0c18, blocks: (B:107:0x0ada, B:109:0x0ae0, B:167:0x0afb), top: B:106:0x0ada }] */
    /* JADX WARN: Removed duplicated region for block: B:1111:0x16bd A[Catch: all -> 0x1906, TryCatch #138 {all -> 0x1906, blocks: (B:1109:0x16b9, B:1111:0x16bd, B:1113:0x16c5, B:1114:0x16c9, B:1115:0x16e5, B:1116:0x16e6, B:1118:0x16ec, B:1120:0x16f2, B:1121:0x1704, B:1122:0x1705, B:1123:0x1717, B:901:0x175e, B:903:0x1762, B:905:0x176a, B:906:0x176e, B:907:0x1784, B:908:0x1785, B:910:0x178b, B:912:0x1791, B:913:0x179e, B:914:0x179f, B:915:0x17ac, B:882:0x17ff, B:884:0x1803, B:886:0x180b, B:887:0x180f, B:888:0x1825, B:889:0x1826, B:891:0x182c, B:893:0x1832, B:894:0x183f, B:897:0x1840, B:898:0x184d, B:1089:0x1853, B:1091:0x1857, B:1093:0x185f, B:1094:0x1863, B:1095:0x187f, B:1096:0x1880, B:1098:0x1886, B:1100:0x188c, B:1101:0x1899, B:1102:0x189a, B:1103:0x18a7, B:1057:0x18ad, B:1059:0x18b1, B:1061:0x18b9, B:1062:0x18bd, B:1063:0x18d9, B:1064:0x18da, B:1066:0x18e0, B:1068:0x18ea, B:1069:0x18f7, B:1070:0x18f8, B:1071:0x1905), top: B:871:0x0fc8 }] */
    /* JADX WARN: Removed duplicated region for block: B:1116:0x16e6 A[Catch: all -> 0x1906, TryCatch #138 {all -> 0x1906, blocks: (B:1109:0x16b9, B:1111:0x16bd, B:1113:0x16c5, B:1114:0x16c9, B:1115:0x16e5, B:1116:0x16e6, B:1118:0x16ec, B:1120:0x16f2, B:1121:0x1704, B:1122:0x1705, B:1123:0x1717, B:901:0x175e, B:903:0x1762, B:905:0x176a, B:906:0x176e, B:907:0x1784, B:908:0x1785, B:910:0x178b, B:912:0x1791, B:913:0x179e, B:914:0x179f, B:915:0x17ac, B:882:0x17ff, B:884:0x1803, B:886:0x180b, B:887:0x180f, B:888:0x1825, B:889:0x1826, B:891:0x182c, B:893:0x1832, B:894:0x183f, B:897:0x1840, B:898:0x184d, B:1089:0x1853, B:1091:0x1857, B:1093:0x185f, B:1094:0x1863, B:1095:0x187f, B:1096:0x1880, B:1098:0x1886, B:1100:0x188c, B:1101:0x1899, B:1102:0x189a, B:1103:0x18a7, B:1057:0x18ad, B:1059:0x18b1, B:1061:0x18b9, B:1062:0x18bd, B:1063:0x18d9, B:1064:0x18da, B:1066:0x18e0, B:1068:0x18ea, B:1069:0x18f7, B:1070:0x18f8, B:1071:0x1905), top: B:871:0x0fc8 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0b03  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0b0b  */
    /* JADX WARN: Removed duplicated region for block: B:1189:0x135c A[Catch: all -> 0x162b, q80 -> 0x162f, IOException -> 0x1633, SocketTimeoutException -> 0x1636, ConnectException -> 0x1639, UnknownHostException -> 0x163c, ProtocolException -> 0x163f, TRY_ENTER, TryCatch #84 {q80 -> 0x162f, ConnectException -> 0x1639, ProtocolException -> 0x163f, SocketTimeoutException -> 0x1636, UnknownHostException -> 0x163c, IOException -> 0x1633, all -> 0x162b, blocks: (B:1189:0x135c, B:1191:0x1362, B:1196:0x1371, B:1198:0x137c, B:1201:0x1394, B:1203:0x13b4, B:1205:0x13ba, B:1236:0x138f, B:1239:0x143b, B:1241:0x143f, B:1243:0x1447, B:1245:0x144f, B:1247:0x1469), top: B:1187:0x135a }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0b19 A[Catch: all -> 0x0b21, TRY_LEAVE, TryCatch #0 {all -> 0x0b21, blocks: (B:119:0x0b13, B:121:0x0b19), top: B:118:0x0b13 }] */
    /* JADX WARN: Removed duplicated region for block: B:1238:0x1434  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0b27 A[Catch: all -> 0x0b8e, TryCatch #63 {all -> 0x0b8e, blocks: (B:124:0x0b21, B:126:0x0b27, B:128:0x0b2f, B:132:0x0b3b, B:133:0x0b49, B:135:0x0b50, B:139:0x0b5b, B:140:0x0b65, B:142:0x0b6b), top: B:123:0x0b21 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0b50 A[Catch: all -> 0x0b8e, TryCatch #63 {all -> 0x0b8e, blocks: (B:124:0x0b21, B:126:0x0b27, B:128:0x0b2f, B:132:0x0b3b, B:133:0x0b49, B:135:0x0b50, B:139:0x0b5b, B:140:0x0b65, B:142:0x0b6b), top: B:123:0x0b21 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0b6b A[Catch: all -> 0x0b8e, TRY_LEAVE, TryCatch #63 {all -> 0x0b8e, blocks: (B:124:0x0b21, B:126:0x0b27, B:128:0x0b2f, B:132:0x0b3b, B:133:0x0b49, B:135:0x0b50, B:139:0x0b5b, B:140:0x0b65, B:142:0x0b6b), top: B:123:0x0b21 }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0baf A[Catch: all -> 0x18e9, TryCatch #117 {all -> 0x18e9, blocks: (B:760:0x005d, B:762:0x0068, B:764:0x006c, B:765:0x0097, B:767:0x0084, B:94:0x0716, B:97:0x0c00, B:290:0x0a50, B:292:0x0a6e, B:293:0x0a75, B:295:0x0a8e, B:147:0x0b93, B:149:0x0baf, B:150:0x0bb6, B:152:0x0bcf, B:796:0x0da7, B:798:0x0dce, B:799:0x0ddd, B:858:0x0fbc), top: B:2:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0bcf A[Catch: all -> 0x18e9, TryCatch #117 {all -> 0x18e9, blocks: (B:760:0x005d, B:762:0x0068, B:764:0x006c, B:765:0x0097, B:767:0x0084, B:94:0x0716, B:97:0x0c00, B:290:0x0a50, B:292:0x0a6e, B:293:0x0a75, B:295:0x0a8e, B:147:0x0b93, B:149:0x0baf, B:150:0x0bb6, B:152:0x0bcf, B:796:0x0da7, B:798:0x0dce, B:799:0x0ddd, B:858:0x0fbc), top: B:2:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0bb4  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0b63 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0b11  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0afb A[Catch: all -> 0x0c18, TRY_LEAVE, TryCatch #147 {all -> 0x0c18, blocks: (B:107:0x0ada, B:109:0x0ae0, B:167:0x0afb), top: B:106:0x0ada }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0c31  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0c39  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0c47 A[Catch: all -> 0x0c4c, TRY_LEAVE, TryCatch #30 {all -> 0x0c4c, blocks: (B:181:0x0c41, B:183:0x0c47), top: B:180:0x0c41 }] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0c57 A[Catch: all -> 0x0cb7, TryCatch #94 {all -> 0x0cb7, blocks: (B:187:0x0c51, B:189:0x0c57, B:191:0x0c5f, B:195:0x0c6b, B:197:0x0c79, B:199:0x0c80, B:202:0x0c8b, B:203:0x0c93, B:205:0x0c99), top: B:186:0x0c51 }] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0c80 A[Catch: all -> 0x0cb7, TryCatch #94 {all -> 0x0cb7, blocks: (B:187:0x0c51, B:189:0x0c57, B:191:0x0c5f, B:195:0x0c6b, B:197:0x0c79, B:199:0x0c80, B:202:0x0c8b, B:203:0x0c93, B:205:0x0c99), top: B:186:0x0c51 }] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0c99 A[Catch: all -> 0x0cb7, TRY_LEAVE, TryCatch #94 {all -> 0x0cb7, blocks: (B:187:0x0c51, B:189:0x0c57, B:191:0x0c5f, B:195:0x0c6b, B:197:0x0c79, B:199:0x0c80, B:202:0x0c8b, B:203:0x0c93, B:205:0x0c99), top: B:186:0x0c51 }] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0c91 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0cd4 A[Catch: all -> 0x0d15, TryCatch #145 {all -> 0x0d15, blocks: (B:212:0x0cba, B:214:0x0cd4, B:215:0x0cdb, B:217:0x0cf2, B:218:0x0cf6), top: B:211:0x0cba }] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0cf2 A[Catch: all -> 0x0d15, TryCatch #145 {all -> 0x0d15, blocks: (B:212:0x0cba, B:214:0x0cd4, B:215:0x0cdb, B:217:0x0cf2, B:218:0x0cf6), top: B:211:0x0cba }] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0cd9  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0c3f  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x08d9 A[Catch: all -> 0x0ab7, TryCatch #95 {all -> 0x0ab7, blocks: (B:235:0x08d5, B:237:0x08d9, B:239:0x08df, B:241:0x08e9, B:243:0x08ed, B:244:0x095a, B:247:0x0973, B:324:0x0910, B:326:0x0914, B:327:0x094f, B:328:0x0932), top: B:234:0x08d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0971  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x09c0  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x09c8  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x09d6 A[Catch: all -> 0x09de, TRY_LEAVE, TryCatch #114 {all -> 0x09de, blocks: (B:262:0x09d0, B:264:0x09d6), top: B:261:0x09d0 }] */
    /* JADX WARN: Removed duplicated region for block: B:269:0x09e4 A[Catch: all -> 0x0a4b, TryCatch #29 {all -> 0x0a4b, blocks: (B:267:0x09de, B:269:0x09e4, B:271:0x09ec, B:275:0x09f8), top: B:266:0x09de }] */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0a0f A[Catch: all -> 0x0a4d, TryCatch #32 {all -> 0x0a4d, blocks: (B:278:0x0a08, B:280:0x0a0f, B:284:0x0a1a, B:285:0x0a24, B:287:0x0a2a), top: B:277:0x0a08 }] */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0a2a A[Catch: all -> 0x0a4d, TRY_LEAVE, TryCatch #32 {all -> 0x0a4d, blocks: (B:278:0x0a08, B:280:0x0a0f, B:284:0x0a1a, B:285:0x0a24, B:287:0x0a2a), top: B:277:0x0a08 }] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0a6e A[Catch: all -> 0x18e9, TryCatch #117 {all -> 0x18e9, blocks: (B:760:0x005d, B:762:0x0068, B:764:0x006c, B:765:0x0097, B:767:0x0084, B:94:0x0716, B:97:0x0c00, B:290:0x0a50, B:292:0x0a6e, B:293:0x0a75, B:295:0x0a8e, B:147:0x0b93, B:149:0x0baf, B:150:0x0bb6, B:152:0x0bcf, B:796:0x0da7, B:798:0x0dce, B:799:0x0ddd, B:858:0x0fbc), top: B:2:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0a8e A[Catch: all -> 0x18e9, TRY_LEAVE, TryCatch #117 {all -> 0x18e9, blocks: (B:760:0x005d, B:762:0x0068, B:764:0x006c, B:765:0x0097, B:767:0x0084, B:94:0x0716, B:97:0x0c00, B:290:0x0a50, B:292:0x0a6e, B:293:0x0a75, B:295:0x0a8e, B:147:0x0b93, B:149:0x0baf, B:150:0x0bb6, B:152:0x0bcf, B:796:0x0da7, B:798:0x0dce, B:799:0x0ddd, B:858:0x0fbc), top: B:2:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0a73  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0a22 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:306:0x09ce  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x095e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0545 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02d3 A[Catch: all -> 0x07f3, q80 -> 0x07fa, TryCatch #135 {q80 -> 0x07fa, all -> 0x07f3, blocks: (B:45:0x02cd, B:47:0x02d3, B:48:0x02d9, B:50:0x02df, B:51:0x02e3, B:53:0x02eb, B:331:0x0328), top: B:44:0x02cd }] */
    /* JADX WARN: Removed duplicated region for block: B:486:0x0372 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:501:0x03f7 A[Catch: all -> 0x04b7, q80 -> 0x04b9, TryCatch #104 {q80 -> 0x04b9, all -> 0x04b7, blocks: (B:499:0x03e9, B:501:0x03f7, B:503:0x03ff, B:506:0x0423, B:508:0x042b, B:510:0x0433, B:512:0x043b, B:515:0x045f, B:517:0x0465, B:520:0x0488, B:522:0x0494), top: B:498:0x03e9 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02df A[Catch: all -> 0x07f3, q80 -> 0x07fa, TryCatch #135 {q80 -> 0x07fa, all -> 0x07f3, blocks: (B:45:0x02cd, B:47:0x02d3, B:48:0x02d9, B:50:0x02df, B:51:0x02e3, B:53:0x02eb, B:331:0x0328), top: B:44:0x02cd }] */
    /* JADX WARN: Removed duplicated region for block: B:559:0x0356 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:579:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x06a4 A[Catch: all -> 0x06a9, TRY_LEAVE, TryCatch #82 {all -> 0x06a9, blocks: (B:65:0x069a, B:67:0x06a4), top: B:64:0x069a }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x06d8 A[Catch: all -> 0x0713, TryCatch #144 {all -> 0x0713, blocks: (B:71:0x06a9, B:73:0x06af, B:75:0x06b7, B:79:0x06c3, B:80:0x06d1, B:82:0x06d8, B:86:0x06e3, B:87:0x06ed, B:89:0x06f3), top: B:70:0x06a9 }] */
    /* JADX WARN: Removed duplicated region for block: B:884:0x1803 A[Catch: all -> 0x1906, TryCatch #138 {all -> 0x1906, blocks: (B:1109:0x16b9, B:1111:0x16bd, B:1113:0x16c5, B:1114:0x16c9, B:1115:0x16e5, B:1116:0x16e6, B:1118:0x16ec, B:1120:0x16f2, B:1121:0x1704, B:1122:0x1705, B:1123:0x1717, B:901:0x175e, B:903:0x1762, B:905:0x176a, B:906:0x176e, B:907:0x1784, B:908:0x1785, B:910:0x178b, B:912:0x1791, B:913:0x179e, B:914:0x179f, B:915:0x17ac, B:882:0x17ff, B:884:0x1803, B:886:0x180b, B:887:0x180f, B:888:0x1825, B:889:0x1826, B:891:0x182c, B:893:0x1832, B:894:0x183f, B:897:0x1840, B:898:0x184d, B:1089:0x1853, B:1091:0x1857, B:1093:0x185f, B:1094:0x1863, B:1095:0x187f, B:1096:0x1880, B:1098:0x1886, B:1100:0x188c, B:1101:0x1899, B:1102:0x189a, B:1103:0x18a7, B:1057:0x18ad, B:1059:0x18b1, B:1061:0x18b9, B:1062:0x18bd, B:1063:0x18d9, B:1064:0x18da, B:1066:0x18e0, B:1068:0x18ea, B:1069:0x18f7, B:1070:0x18f8, B:1071:0x1905), top: B:871:0x0fc8 }] */
    /* JADX WARN: Removed duplicated region for block: B:889:0x1826 A[Catch: all -> 0x1906, TryCatch #138 {all -> 0x1906, blocks: (B:1109:0x16b9, B:1111:0x16bd, B:1113:0x16c5, B:1114:0x16c9, B:1115:0x16e5, B:1116:0x16e6, B:1118:0x16ec, B:1120:0x16f2, B:1121:0x1704, B:1122:0x1705, B:1123:0x1717, B:901:0x175e, B:903:0x1762, B:905:0x176a, B:906:0x176e, B:907:0x1784, B:908:0x1785, B:910:0x178b, B:912:0x1791, B:913:0x179e, B:914:0x179f, B:915:0x17ac, B:882:0x17ff, B:884:0x1803, B:886:0x180b, B:887:0x180f, B:888:0x1825, B:889:0x1826, B:891:0x182c, B:893:0x1832, B:894:0x183f, B:897:0x1840, B:898:0x184d, B:1089:0x1853, B:1091:0x1857, B:1093:0x185f, B:1094:0x1863, B:1095:0x187f, B:1096:0x1880, B:1098:0x1886, B:1100:0x188c, B:1101:0x1899, B:1102:0x189a, B:1103:0x18a7, B:1057:0x18ad, B:1059:0x18b1, B:1061:0x18b9, B:1062:0x18bd, B:1063:0x18d9, B:1064:0x18da, B:1066:0x18e0, B:1068:0x18ea, B:1069:0x18f7, B:1070:0x18f8, B:1071:0x1905), top: B:871:0x0fc8 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x06f3 A[Catch: all -> 0x0713, TRY_LEAVE, TryCatch #144 {all -> 0x0713, blocks: (B:71:0x06a9, B:73:0x06af, B:75:0x06b7, B:79:0x06c3, B:80:0x06d1, B:82:0x06d8, B:86:0x06e3, B:87:0x06ed, B:89:0x06f3), top: B:70:0x06a9 }] */
    /* JADX WARN: Removed duplicated region for block: B:903:0x1762 A[Catch: all -> 0x1906, TryCatch #138 {all -> 0x1906, blocks: (B:1109:0x16b9, B:1111:0x16bd, B:1113:0x16c5, B:1114:0x16c9, B:1115:0x16e5, B:1116:0x16e6, B:1118:0x16ec, B:1120:0x16f2, B:1121:0x1704, B:1122:0x1705, B:1123:0x1717, B:901:0x175e, B:903:0x1762, B:905:0x176a, B:906:0x176e, B:907:0x1784, B:908:0x1785, B:910:0x178b, B:912:0x1791, B:913:0x179e, B:914:0x179f, B:915:0x17ac, B:882:0x17ff, B:884:0x1803, B:886:0x180b, B:887:0x180f, B:888:0x1825, B:889:0x1826, B:891:0x182c, B:893:0x1832, B:894:0x183f, B:897:0x1840, B:898:0x184d, B:1089:0x1853, B:1091:0x1857, B:1093:0x185f, B:1094:0x1863, B:1095:0x187f, B:1096:0x1880, B:1098:0x1886, B:1100:0x188c, B:1101:0x1899, B:1102:0x189a, B:1103:0x18a7, B:1057:0x18ad, B:1059:0x18b1, B:1061:0x18b9, B:1062:0x18bd, B:1063:0x18d9, B:1064:0x18da, B:1066:0x18e0, B:1068:0x18ea, B:1069:0x18f7, B:1070:0x18f8, B:1071:0x1905), top: B:871:0x0fc8 }] */
    /* JADX WARN: Removed duplicated region for block: B:908:0x1785 A[Catch: all -> 0x1906, TryCatch #138 {all -> 0x1906, blocks: (B:1109:0x16b9, B:1111:0x16bd, B:1113:0x16c5, B:1114:0x16c9, B:1115:0x16e5, B:1116:0x16e6, B:1118:0x16ec, B:1120:0x16f2, B:1121:0x1704, B:1122:0x1705, B:1123:0x1717, B:901:0x175e, B:903:0x1762, B:905:0x176a, B:906:0x176e, B:907:0x1784, B:908:0x1785, B:910:0x178b, B:912:0x1791, B:913:0x179e, B:914:0x179f, B:915:0x17ac, B:882:0x17ff, B:884:0x1803, B:886:0x180b, B:887:0x180f, B:888:0x1825, B:889:0x1826, B:891:0x182c, B:893:0x1832, B:894:0x183f, B:897:0x1840, B:898:0x184d, B:1089:0x1853, B:1091:0x1857, B:1093:0x185f, B:1094:0x1863, B:1095:0x187f, B:1096:0x1880, B:1098:0x1886, B:1100:0x188c, B:1101:0x1899, B:1102:0x189a, B:1103:0x18a7, B:1057:0x18ad, B:1059:0x18b1, B:1061:0x18b9, B:1062:0x18bd, B:1063:0x18d9, B:1064:0x18da, B:1066:0x18e0, B:1068:0x18ea, B:1069:0x18f7, B:1070:0x18f8, B:1071:0x1905), top: B:871:0x0fc8 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x06eb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:961:0x1495 A[Catch: all -> 0x160f, q80 -> 0x1613, IOException -> 0x1618, SocketTimeoutException -> 0x161c, ConnectException -> 0x161f, UnknownHostException -> 0x1623, ProtocolException -> 0x1627, TryCatch #82 {q80 -> 0x1613, ConnectException -> 0x161f, ProtocolException -> 0x1627, SocketTimeoutException -> 0x161c, UnknownHostException -> 0x1623, IOException -> 0x1618, all -> 0x160f, blocks: (B:959:0x148b, B:961:0x1495, B:962:0x1499, B:964:0x149f, B:965:0x14a5, B:967:0x14ad, B:970:0x14c1, B:972:0x14d2, B:974:0x14d6, B:976:0x14dc, B:978:0x14e6, B:981:0x14f5, B:983:0x1505, B:984:0x1519, B:986:0x1521, B:990:0x1539, B:991:0x1549, B:992:0x1530, B:994:0x154a, B:996:0x1559, B:998:0x1561, B:1000:0x1565, B:1002:0x1569, B:1005:0x1571, B:1006:0x157e, B:1007:0x157f, B:1009:0x1587, B:1011:0x158f, B:1013:0x1597, B:1015:0x159f, B:1017:0x15a7, B:1019:0x15ad, B:1020:0x15b4, B:1021:0x15b5, B:1022:0x15c2, B:1023:0x15c3, B:1024:0x15d5, B:1025:0x15d6, B:1026:0x15e8, B:1027:0x15e9, B:1028:0x15fb, B:1029:0x15fc, B:1030:0x160e), top: B:958:0x148b }] */
    /* JADX WARN: Removed duplicated region for block: B:964:0x149f A[Catch: all -> 0x160f, q80 -> 0x1613, IOException -> 0x1618, SocketTimeoutException -> 0x161c, ConnectException -> 0x161f, UnknownHostException -> 0x1623, ProtocolException -> 0x1627, TryCatch #82 {q80 -> 0x1613, ConnectException -> 0x161f, ProtocolException -> 0x1627, SocketTimeoutException -> 0x161c, UnknownHostException -> 0x1623, IOException -> 0x1618, all -> 0x160f, blocks: (B:959:0x148b, B:961:0x1495, B:962:0x1499, B:964:0x149f, B:965:0x14a5, B:967:0x14ad, B:970:0x14c1, B:972:0x14d2, B:974:0x14d6, B:976:0x14dc, B:978:0x14e6, B:981:0x14f5, B:983:0x1505, B:984:0x1519, B:986:0x1521, B:990:0x1539, B:991:0x1549, B:992:0x1530, B:994:0x154a, B:996:0x1559, B:998:0x1561, B:1000:0x1565, B:1002:0x1569, B:1005:0x1571, B:1006:0x157e, B:1007:0x157f, B:1009:0x1587, B:1011:0x158f, B:1013:0x1597, B:1015:0x159f, B:1017:0x15a7, B:1019:0x15ad, B:1020:0x15b4, B:1021:0x15b5, B:1022:0x15c2, B:1023:0x15c3, B:1024:0x15d5, B:1025:0x15d6, B:1026:0x15e8, B:1027:0x15e9, B:1028:0x15fb, B:1029:0x15fc, B:1030:0x160e), top: B:958:0x148b }] */
    /* JADX WARN: Removed duplicated region for block: B:967:0x14ad A[Catch: all -> 0x160f, q80 -> 0x1613, IOException -> 0x1618, SocketTimeoutException -> 0x161c, ConnectException -> 0x161f, UnknownHostException -> 0x1623, ProtocolException -> 0x1627, TryCatch #82 {q80 -> 0x1613, ConnectException -> 0x161f, ProtocolException -> 0x1627, SocketTimeoutException -> 0x161c, UnknownHostException -> 0x1623, IOException -> 0x1618, all -> 0x160f, blocks: (B:959:0x148b, B:961:0x1495, B:962:0x1499, B:964:0x149f, B:965:0x14a5, B:967:0x14ad, B:970:0x14c1, B:972:0x14d2, B:974:0x14d6, B:976:0x14dc, B:978:0x14e6, B:981:0x14f5, B:983:0x1505, B:984:0x1519, B:986:0x1521, B:990:0x1539, B:991:0x1549, B:992:0x1530, B:994:0x154a, B:996:0x1559, B:998:0x1561, B:1000:0x1565, B:1002:0x1569, B:1005:0x1571, B:1006:0x157e, B:1007:0x157f, B:1009:0x1587, B:1011:0x158f, B:1013:0x1597, B:1015:0x159f, B:1017:0x15a7, B:1019:0x15ad, B:1020:0x15b4, B:1021:0x15b5, B:1022:0x15c2, B:1023:0x15c3, B:1024:0x15d5, B:1025:0x15d6, B:1026:0x15e8, B:1027:0x15e9, B:1028:0x15fb, B:1029:0x15fc, B:1030:0x160e), top: B:958:0x148b }] */
    /* JADX WARN: Removed duplicated region for block: B:970:0x14c1 A[Catch: all -> 0x160f, q80 -> 0x1613, IOException -> 0x1618, SocketTimeoutException -> 0x161c, ConnectException -> 0x161f, UnknownHostException -> 0x1623, ProtocolException -> 0x1627, TryCatch #82 {q80 -> 0x1613, ConnectException -> 0x161f, ProtocolException -> 0x1627, SocketTimeoutException -> 0x161c, UnknownHostException -> 0x1623, IOException -> 0x1618, all -> 0x160f, blocks: (B:959:0x148b, B:961:0x1495, B:962:0x1499, B:964:0x149f, B:965:0x14a5, B:967:0x14ad, B:970:0x14c1, B:972:0x14d2, B:974:0x14d6, B:976:0x14dc, B:978:0x14e6, B:981:0x14f5, B:983:0x1505, B:984:0x1519, B:986:0x1521, B:990:0x1539, B:991:0x1549, B:992:0x1530, B:994:0x154a, B:996:0x1559, B:998:0x1561, B:1000:0x1565, B:1002:0x1569, B:1005:0x1571, B:1006:0x157e, B:1007:0x157f, B:1009:0x1587, B:1011:0x158f, B:1013:0x1597, B:1015:0x159f, B:1017:0x15a7, B:1019:0x15ad, B:1020:0x15b4, B:1021:0x15b5, B:1022:0x15c2, B:1023:0x15c3, B:1024:0x15d5, B:1025:0x15d6, B:1026:0x15e8, B:1027:0x15e9, B:1028:0x15fb, B:1029:0x15fc, B:1030:0x160e), top: B:958:0x148b }] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m8253() {
        int i2;
        int i3;
        w52 w52Var;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        String str;
        w52 w52Var2;
        StringBuilder sb;
        boolean z;
        String str2;
        va3 va3Var;
        boolean z2;
        boolean z3;
        StringBuilder sb2;
        String str3;
        w52 w52Var3;
        String sb3;
        String str4;
        String str5;
        int i18;
        StringBuilder sb4;
        w52 m4707;
        DownloadInfo downloadInfo;
        va3 va3Var2;
        StringBuilder sb5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        int i19;
        AtomicInteger atomicInteger;
        StringBuilder sb6;
        String str12;
        String str13;
        w52 w52Var4;
        String str14;
        String str15;
        boolean z4;
        int i20;
        String str16;
        ArrayList arrayList;
        long j;
        q80 q80Var;
        int i21;
        String string;
        int i22;
        String str17;
        String str18;
        String m4429;
        int i23;
        long j2;
        int i24;
        ArrayList arrayList2;
        int i25;
        String str19;
        int i26;
        String str20;
        String str21;
        String str22;
        String str23;
        lu luVar;
        String str24;
        int i27;
        String str25;
        String mo8317;
        InputStream mo8316;
        ByteArrayOutputStream byteArrayOutputStream;
        int i28;
        byte[] bArr;
        int i29;
        int read;
        int i30;
        Context m8251;
        Context m82512;
        String str26;
        j01 j01Var;
        int i31;
        long j3;
        String str27;
        String str28;
        InputStream mo83162;
        ByteArrayOutputStream byteArrayOutputStream2;
        byte[] bArr2;
        int read2;
        int i32;
        String str29;
        String str30;
        String str31;
        String str32;
        String str33;
        String str34;
        int i33;
        int i34;
        String sb7;
        String str35;
        int i35;
        String str36;
        int i36;
        ArrayList arrayList3;
        lu luVar2;
        long j4;
        String str37;
        long j5;
        String str38;
        String str39;
        String str40;
        String str41;
        AtomicInteger atomicInteger2;
        int i37;
        StringBuilder sb8;
        AtomicBoolean atomicBoolean;
        int i38;
        String str42;
        AtomicBoolean atomicBoolean2;
        StringBuilder sb9;
        long j6;
        DownloadInfo downloadInfo2;
        int type;
        String m4471;
        String str43;
        StringBuilder sb10;
        String upperCase;
        String str44;
        String str45;
        String str46;
        String str47;
        String str48;
        vb1 m4560;
        String str49;
        char c;
        String str50;
        String str51;
        long j7;
        InputStream mo83163;
        ByteArrayOutputStream byteArrayOutputStream3;
        int i39;
        byte[] bArr3;
        int i40;
        int read3;
        int i41;
        this.f11855 = false;
        this.f11850.set(false);
        this.f11834 = 0L;
        int m7904 = d43.m4567(m8251()).m7904();
        int i42 = this.f11852;
        String str52 = "";
        w52 w52Var5 = null;
        r39 = null;
        r39 = null;
        String str53 = null;
        String str54 = null;
        w52Var5 = null;
        w52Var5 = null;
        w52Var5 = null;
        Closeable closeable = null;
        try {
            if (i42 != 1) {
                String str55 = "Connected";
                int i43 = R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu;
                int i44 = 103;
                if (i42 == 3) {
                    try {
                        Uri parse = Uri.parse(this.f11827);
                        if (parse != null && parse.getScheme() != null && parse.getScheme().equalsIgnoreCase("magnet")) {
                            error_code error_codeVar = new error_code();
                            add_torrent_params parse_magnet_uri = add_torrent_params.parse_magnet_uri(this.f11827, error_codeVar);
                            int value = error_codeVar.value();
                            lu luVar3 = this.f11833;
                            int i45 = this.f11825;
                            int i46 = this.f11846;
                            if (value != 0) {
                                str55 = error_codeVar.message();
                                String str56 = this.f11827;
                                str6 = this.f11839;
                                String name = parse_magnet_uri.getName();
                                str7 = this.f11828;
                                String str57 = this.f11823;
                                str8 = this.f11832;
                                str9 = str57;
                                str10 = name;
                                str11 = str56;
                                i19 = 109;
                            } else {
                                String str58 = this.f11827;
                                str6 = this.f11839;
                                String name2 = parse_magnet_uri.getName();
                                str7 = this.f11828;
                                String str59 = this.f11823;
                                str8 = this.f11832;
                                str9 = str59;
                                str10 = name2;
                                str11 = str58;
                                i19 = 103;
                            }
                            luVar3.onResponse(null, i45, i46, i19, str55, str11, null, str6, str10, "application/x-bittorrent", 0L, true, str7, str9, null, null, false, str8, this.f11830, 0, 0, null, false, null, null);
                            return;
                        }
                    } catch (Throwable unused) {
                    }
                }
                String str60 = this.f11844;
                AtomicInteger atomicInteger3 = new AtomicInteger(0);
                StringBuilder sb11 = new StringBuilder();
                String str61 = this.f11839;
                try {
                    str60 = d43.m4480(this.f11827);
                } catch (Throwable unused2) {
                }
                String str62 = str60;
                int i47 = 102;
                try {
                    String m4455 = d43.m4455(this.f11847, this.f11841);
                    if (d43.m4749(str61)) {
                        try {
                            if (!d43.m4270(this.f11827)) {
                                str61 = (!d43.m4725(m8251()) || d43.m4750(this.f11827, this.f11828, this.f11823)) ? d43.m4573(m8251()) : d43.m4525(m8251());
                            }
                        } catch (q80 e) {
                            e = e;
                            atomicInteger = atomicInteger3;
                            sb6 = sb11;
                            str12 = str62;
                            str16 = "";
                            str15 = str16;
                            arrayList = null;
                            w52Var4 = null;
                            str14 = str61;
                            i43 = 102;
                            j = 0;
                            i20 = 0;
                            z4 = false;
                            try {
                                i43 = e.m8370();
                                if (w52Var4 == null) {
                                }
                                if (this.f11853) {
                                }
                                str30 = null;
                                try {
                                    if (TextUtils.isEmpty(str30)) {
                                    }
                                } catch (Throwable unused3) {
                                }
                                String str63 = str30;
                                d43.m4387(w52Var4);
                                lu luVar4 = this.f11833;
                                int i48 = this.f11825;
                                int i49 = this.f11846;
                                str31 = this.f11827;
                                str32 = this.f11828;
                                str33 = this.f11823;
                                str34 = this.f11832;
                                i33 = i49;
                                int i50 = this.f11830;
                                i34 = atomicInteger.get();
                                sb7 = sb6.toString();
                                if (w52Var4 == null) {
                                }
                                m4429 = d43.m4429(str35, d43.m4459(this.f11845));
                                if (w52Var4 != null) {
                                }
                                long j8 = j;
                                i35 = i50;
                                str36 = str16;
                                i36 = i48;
                                arrayList3 = arrayList;
                                luVar2 = luVar4;
                                j4 = j8;
                                str37 = str54;
                                str53 = str63;
                                str19 = str36;
                                i23 = i35;
                                j2 = j4;
                                luVar = luVar2;
                                arrayList2 = arrayList3;
                                i24 = i36;
                                str20 = str31;
                                str21 = str32;
                                mo8317 = str37;
                                str22 = str33;
                                str24 = str34;
                                i25 = i33;
                                i27 = i34;
                                str25 = sb7;
                                str23 = str53;
                                i26 = i43;
                                luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                return;
                            } catch (Throwable th) {
                                th = th;
                                i44 = i43;
                                i22 = i44;
                                i21 = i22;
                                long j9 = j;
                                ArrayList arrayList4 = arrayList;
                                int i51 = i20;
                                String str64 = str14;
                                String str65 = str52;
                                boolean z5 = z4;
                                String str66 = str15;
                                if (this.f11853) {
                                }
                                str28 = null;
                                try {
                                    if (TextUtils.isEmpty(str28)) {
                                    }
                                } catch (Throwable unused4) {
                                }
                                d43.m4387(w52Var4);
                                try {
                                    this.f11833.onResponse(str28, this.f11825, this.f11846, i21, str66, this.f11827, null, str64, str65, str16, j9, z5, this.f11828, this.f11823, arrayList4, str12, false, this.f11832, this.f11830, i51, atomicInteger.get(), sb6.toString(), false, d43.m4429(w52Var4 != null ? w52Var4.getAdditionalHeaders() : null, d43.m4459(this.f11845)), w52Var4 != null ? w52Var4.mo8317() : null);
                                    throw th;
                                } catch (Throwable unused5) {
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            atomicInteger = atomicInteger3;
                            sb6 = sb11;
                            str12 = str62;
                            String str67 = str61;
                            w52Var4 = null;
                            str16 = "";
                            str15 = str16;
                            arrayList = null;
                            str14 = str67;
                            i44 = 102;
                            j = 0;
                            i20 = 0;
                            z4 = false;
                            try {
                                if (this.f11835) {
                                }
                                q80Var = null;
                                if (th instanceof SocketTimeoutException) {
                                }
                                if (this.f11853) {
                                }
                                str17 = null;
                                try {
                                    if (TextUtils.isEmpty(str17)) {
                                    }
                                } catch (Throwable unused6) {
                                }
                                str18 = str17;
                                d43.m4387(w52Var4);
                                lu luVar5 = this.f11833;
                                int i52 = this.f11825;
                                int i53 = this.f11846;
                                String str68 = this.f11827;
                                String str69 = this.f11828;
                                String str70 = this.f11823;
                                String str71 = this.f11832;
                                int i54 = this.f11830;
                                int i55 = atomicInteger.get();
                                String sb12 = sb6.toString();
                                m4429 = d43.m4429(w52Var4 != null ? w52Var4.getAdditionalHeaders() : null, d43.m4459(this.f11845));
                                i23 = i54;
                                j2 = j;
                                i24 = i52;
                                arrayList2 = arrayList;
                                i25 = i53;
                                str19 = str16;
                                i26 = i22;
                                str20 = str68;
                                str21 = str69;
                                str22 = str70;
                                str23 = str18;
                                luVar = luVar5;
                                str24 = str71;
                                i27 = i55;
                                str25 = sb12;
                                mo8317 = w52Var4 != null ? w52Var4.mo8317() : null;
                                luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                return;
                            } catch (Throwable th3) {
                                th = th3;
                                i22 = i44;
                                i21 = i22;
                                long j92 = j;
                                ArrayList arrayList42 = arrayList;
                                int i512 = i20;
                                String str642 = str14;
                                String str652 = str52;
                                boolean z52 = z4;
                                String str662 = str15;
                                if (this.f11853) {
                                }
                                str28 = null;
                                if (TextUtils.isEmpty(str28)) {
                                }
                                d43.m4387(w52Var4);
                                this.f11833.onResponse(str28, this.f11825, this.f11846, i21, str662, this.f11827, null, str642, str652, str16, j92, z52, this.f11828, this.f11823, arrayList42, str12, false, this.f11832, this.f11830, i512, atomicInteger.get(), sb6.toString(), false, d43.m4429(w52Var4 != null ? w52Var4.getAdditionalHeaders() : null, d43.m4459(this.f11845)), w52Var4 != null ? w52Var4.mo8317() : null);
                                throw th;
                            }
                        }
                    }
                    str13 = str61;
                    try {
                        if (this.f11824 != 13) {
                            try {
                                str40 = !d43.m4749(this.f11828) ? this.f11828 : !d43.m4749(this.f11823) ? this.f11823 : this.f11827;
                            } catch (q80 e2) {
                                e = e2;
                                str61 = str13;
                                atomicInteger = atomicInteger3;
                                sb6 = sb11;
                                str12 = str62;
                                str16 = "";
                                str15 = str16;
                                arrayList = null;
                                w52Var4 = null;
                                str14 = str61;
                                i43 = 102;
                                j = 0;
                                i20 = 0;
                                z4 = false;
                                i43 = e.m8370();
                                if (w52Var4 == null) {
                                }
                                if (this.f11853) {
                                }
                                str30 = null;
                                if (TextUtils.isEmpty(str30)) {
                                }
                                String str632 = str30;
                                d43.m4387(w52Var4);
                                lu luVar42 = this.f11833;
                                int i482 = this.f11825;
                                int i492 = this.f11846;
                                str31 = this.f11827;
                                str32 = this.f11828;
                                str33 = this.f11823;
                                str34 = this.f11832;
                                i33 = i492;
                                int i502 = this.f11830;
                                i34 = atomicInteger.get();
                                sb7 = sb6.toString();
                                if (w52Var4 == null) {
                                }
                                m4429 = d43.m4429(str35, d43.m4459(this.f11845));
                                if (w52Var4 != null) {
                                }
                                long j82 = j;
                                i35 = i502;
                                str36 = str16;
                                i36 = i482;
                                arrayList3 = arrayList;
                                luVar2 = luVar42;
                                j4 = j82;
                                str37 = str54;
                                str53 = str632;
                                str19 = str36;
                                i23 = i35;
                                j2 = j4;
                                luVar = luVar2;
                                arrayList2 = arrayList3;
                                i24 = i36;
                                str20 = str31;
                                str21 = str32;
                                mo8317 = str37;
                                str22 = str33;
                                str24 = str34;
                                i25 = i33;
                                i27 = i34;
                                str25 = sb7;
                                str23 = str53;
                                i26 = i43;
                                luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                return;
                            } catch (Throwable th4) {
                                th = th4;
                                str61 = str13;
                                atomicInteger = atomicInteger3;
                                sb6 = sb11;
                                str12 = str62;
                                String str672 = str61;
                                w52Var4 = null;
                                str16 = "";
                                str15 = str16;
                                arrayList = null;
                                str14 = str672;
                                i44 = 102;
                                j = 0;
                                i20 = 0;
                                z4 = false;
                                if (this.f11835) {
                                }
                                q80Var = null;
                                if (th instanceof SocketTimeoutException) {
                                }
                                if (this.f11853) {
                                }
                                str17 = null;
                                if (TextUtils.isEmpty(str17)) {
                                }
                                str18 = str17;
                                d43.m4387(w52Var4);
                                lu luVar52 = this.f11833;
                                int i522 = this.f11825;
                                int i532 = this.f11846;
                                String str682 = this.f11827;
                                String str692 = this.f11828;
                                String str702 = this.f11823;
                                String str712 = this.f11832;
                                int i542 = this.f11830;
                                int i552 = atomicInteger.get();
                                String sb122 = sb6.toString();
                                m4429 = d43.m4429(w52Var4 != null ? w52Var4.getAdditionalHeaders() : null, d43.m4459(this.f11845));
                                i23 = i542;
                                j2 = j;
                                i24 = i522;
                                arrayList2 = arrayList;
                                i25 = i532;
                                str19 = str16;
                                i26 = i22;
                                str20 = str682;
                                str21 = str692;
                                str22 = str702;
                                str23 = str18;
                                luVar = luVar52;
                                str24 = str712;
                                i27 = i552;
                                str25 = sb122;
                                mo8317 = w52Var4 != null ? w52Var4.mo8317() : null;
                                luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                return;
                            }
                        } else {
                            str40 = "";
                        }
                        StringBuilder sb13 = new StringBuilder();
                        AtomicBoolean atomicBoolean3 = new AtomicBoolean(false);
                        if (this.f11852 == 3) {
                            try {
                                String str72 = str40;
                                try {
                                    str12 = str62;
                                    str41 = m4455;
                                    str40 = str72;
                                    atomicInteger2 = atomicInteger3;
                                    i37 = 800;
                                    sb8 = sb13;
                                    atomicBoolean = atomicBoolean3;
                                    w52Var4 = d43.m4612(this.f11827, this.f11835, str62, m4455, str13, str72, this.f11848, this.f11845);
                                    i38 = 128;
                                } catch (q80 e3) {
                                    e = e3;
                                    str12 = str62;
                                    atomicInteger = atomicInteger3;
                                    sb6 = sb11;
                                    str61 = str13;
                                    str16 = "";
                                    str15 = str16;
                                    arrayList = null;
                                    w52Var4 = null;
                                    str14 = str61;
                                    i43 = 102;
                                    j = 0;
                                    i20 = 0;
                                    z4 = false;
                                    i43 = e.m8370();
                                    if (w52Var4 == null) {
                                    }
                                    if (this.f11853) {
                                    }
                                    str30 = null;
                                    if (TextUtils.isEmpty(str30)) {
                                    }
                                    String str6322 = str30;
                                    d43.m4387(w52Var4);
                                    lu luVar422 = this.f11833;
                                    int i4822 = this.f11825;
                                    int i4922 = this.f11846;
                                    str31 = this.f11827;
                                    str32 = this.f11828;
                                    str33 = this.f11823;
                                    str34 = this.f11832;
                                    i33 = i4922;
                                    int i5022 = this.f11830;
                                    i34 = atomicInteger.get();
                                    sb7 = sb6.toString();
                                    if (w52Var4 == null) {
                                    }
                                    m4429 = d43.m4429(str35, d43.m4459(this.f11845));
                                    if (w52Var4 != null) {
                                    }
                                    long j822 = j;
                                    i35 = i5022;
                                    str36 = str16;
                                    i36 = i4822;
                                    arrayList3 = arrayList;
                                    luVar2 = luVar422;
                                    j4 = j822;
                                    str37 = str54;
                                    str53 = str6322;
                                    str19 = str36;
                                    i23 = i35;
                                    j2 = j4;
                                    luVar = luVar2;
                                    arrayList2 = arrayList3;
                                    i24 = i36;
                                    str20 = str31;
                                    str21 = str32;
                                    mo8317 = str37;
                                    str22 = str33;
                                    str24 = str34;
                                    i25 = i33;
                                    i27 = i34;
                                    str25 = sb7;
                                    str23 = str53;
                                    i26 = i43;
                                    luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                    return;
                                } catch (Throwable th5) {
                                    th = th5;
                                    str12 = str62;
                                    atomicInteger = atomicInteger3;
                                    sb6 = sb11;
                                    str61 = str13;
                                    String str6722 = str61;
                                    w52Var4 = null;
                                    str16 = "";
                                    str15 = str16;
                                    arrayList = null;
                                    str14 = str6722;
                                    i44 = 102;
                                    j = 0;
                                    i20 = 0;
                                    z4 = false;
                                    if (this.f11835) {
                                    }
                                    q80Var = null;
                                    if (th instanceof SocketTimeoutException) {
                                    }
                                    if (this.f11853) {
                                    }
                                    str17 = null;
                                    if (TextUtils.isEmpty(str17)) {
                                    }
                                    str18 = str17;
                                    d43.m4387(w52Var4);
                                    lu luVar522 = this.f11833;
                                    int i5222 = this.f11825;
                                    int i5322 = this.f11846;
                                    String str6822 = this.f11827;
                                    String str6922 = this.f11828;
                                    String str7022 = this.f11823;
                                    String str7122 = this.f11832;
                                    int i5422 = this.f11830;
                                    int i5522 = atomicInteger.get();
                                    String sb1222 = sb6.toString();
                                    m4429 = d43.m4429(w52Var4 != null ? w52Var4.getAdditionalHeaders() : null, d43.m4459(this.f11845));
                                    i23 = i5422;
                                    j2 = j;
                                    i24 = i5222;
                                    arrayList2 = arrayList;
                                    i25 = i5322;
                                    str19 = str16;
                                    i26 = i22;
                                    str20 = str6822;
                                    str21 = str6922;
                                    str22 = str7022;
                                    str23 = str18;
                                    luVar = luVar522;
                                    str24 = str7122;
                                    i27 = i5522;
                                    str25 = sb1222;
                                    mo8317 = w52Var4 != null ? w52Var4.mo8317() : null;
                                    luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                    return;
                                }
                            } catch (q80 e4) {
                                e = e4;
                                str12 = str62;
                            } catch (Throwable th6) {
                                th = th6;
                                str12 = str62;
                            }
                        } else {
                            str41 = m4455;
                            str12 = str62;
                            try {
                                String m4508 = d43.m4508(this.f11827);
                                if ("mediadelivery.net".equals(m4508) || m4508.endsWith(".mediadelivery.net")) {
                                    try {
                                        int m4595 = d43.m4595(500, 800);
                                        for (int i56 = 0; i56 < m4595; i56++) {
                                            if (isCanceled()) {
                                                throw new q80(107, m8251().getString(com.turbr00t.idm.R.string.connection_canceled));
                                            }
                                            if (m8252()) {
                                                throw new q80(106, m8251().getString(com.turbr00t.idm.R.string.connection_paused));
                                            }
                                            try {
                                                Thread.sleep(10L);
                                            } catch (Throwable unused7) {
                                            }
                                        }
                                    } catch (q80 e5) {
                                        e = e5;
                                        atomicInteger = atomicInteger3;
                                        sb6 = sb11;
                                        str61 = str13;
                                        str16 = "";
                                        str15 = str16;
                                        arrayList = null;
                                        w52Var4 = null;
                                        str14 = str61;
                                        i43 = 102;
                                        j = 0;
                                        i20 = 0;
                                        z4 = false;
                                        i43 = e.m8370();
                                        if (w52Var4 == null) {
                                        }
                                        if (this.f11853) {
                                        }
                                        str30 = null;
                                        if (TextUtils.isEmpty(str30)) {
                                        }
                                        String str63222 = str30;
                                        d43.m4387(w52Var4);
                                        lu luVar4222 = this.f11833;
                                        int i48222 = this.f11825;
                                        int i49222 = this.f11846;
                                        str31 = this.f11827;
                                        str32 = this.f11828;
                                        str33 = this.f11823;
                                        str34 = this.f11832;
                                        i33 = i49222;
                                        int i50222 = this.f11830;
                                        i34 = atomicInteger.get();
                                        sb7 = sb6.toString();
                                        if (w52Var4 == null) {
                                        }
                                        m4429 = d43.m4429(str35, d43.m4459(this.f11845));
                                        if (w52Var4 != null) {
                                        }
                                        long j8222 = j;
                                        i35 = i50222;
                                        str36 = str16;
                                        i36 = i48222;
                                        arrayList3 = arrayList;
                                        luVar2 = luVar4222;
                                        j4 = j8222;
                                        str37 = str54;
                                        str53 = str63222;
                                        str19 = str36;
                                        i23 = i35;
                                        j2 = j4;
                                        luVar = luVar2;
                                        arrayList2 = arrayList3;
                                        i24 = i36;
                                        str20 = str31;
                                        str21 = str32;
                                        mo8317 = str37;
                                        str22 = str33;
                                        str24 = str34;
                                        i25 = i33;
                                        i27 = i34;
                                        str25 = sb7;
                                        str23 = str53;
                                        i26 = i43;
                                        luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                        return;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        atomicInteger = atomicInteger3;
                                        sb6 = sb11;
                                        str61 = str13;
                                        String str67222 = str61;
                                        w52Var4 = null;
                                        str16 = "";
                                        str15 = str16;
                                        arrayList = null;
                                        str14 = str67222;
                                        i44 = 102;
                                        j = 0;
                                        i20 = 0;
                                        z4 = false;
                                        if (this.f11835) {
                                        }
                                        q80Var = null;
                                        if (th instanceof SocketTimeoutException) {
                                        }
                                        if (this.f11853) {
                                        }
                                        str17 = null;
                                        if (TextUtils.isEmpty(str17)) {
                                        }
                                        str18 = str17;
                                        d43.m4387(w52Var4);
                                        lu luVar5222 = this.f11833;
                                        int i52222 = this.f11825;
                                        int i53222 = this.f11846;
                                        String str68222 = this.f11827;
                                        String str69222 = this.f11828;
                                        String str70222 = this.f11823;
                                        String str71222 = this.f11832;
                                        int i54222 = this.f11830;
                                        int i55222 = atomicInteger.get();
                                        String sb12222 = sb6.toString();
                                        m4429 = d43.m4429(w52Var4 != null ? w52Var4.getAdditionalHeaders() : null, d43.m4459(this.f11845));
                                        i23 = i54222;
                                        j2 = j;
                                        i24 = i52222;
                                        arrayList2 = arrayList;
                                        i25 = i53222;
                                        str19 = str16;
                                        i26 = i22;
                                        str20 = str68222;
                                        str21 = str69222;
                                        str22 = str70222;
                                        str23 = str18;
                                        luVar = luVar5222;
                                        str24 = str71222;
                                        i27 = i55222;
                                        str25 = sb12222;
                                        mo8317 = w52Var4 != null ? w52Var4.mo8317() : null;
                                        luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                        return;
                                    }
                                }
                                atomicInteger = atomicInteger3;
                                try {
                                    i38 = 128;
                                    i37 = 800;
                                    try {
                                        w52Var4 = d43.m4590(sb13, this.f11827, this.f11835, str12, str41, this.f11847, this.f11841, str13, this.f11840, str40, m7904, "bytes=0-", d43.f4076, true, atomicBoolean3, atomicInteger, this.f11848, this.f11845);
                                        sb8 = sb13;
                                        atomicBoolean = atomicBoolean3;
                                        atomicInteger2 = atomicInteger;
                                    } catch (q80 e6) {
                                        e = e6;
                                        sb6 = sb11;
                                        str61 = str13;
                                        atomicInteger = atomicInteger;
                                        str13 = str61;
                                        w52Var4 = null;
                                        str14 = str13;
                                        i43 = 102;
                                        str39 = "";
                                        str38 = str39;
                                        arrayList = null;
                                        j5 = 0;
                                        z4 = false;
                                        str16 = str39;
                                        str15 = "";
                                        i20 = 0;
                                        str52 = str38;
                                        j = j5;
                                        i43 = e.m8370();
                                        if (w52Var4 == null) {
                                        }
                                        if (this.f11853) {
                                        }
                                        str30 = null;
                                        if (TextUtils.isEmpty(str30)) {
                                        }
                                        String str632222 = str30;
                                        d43.m4387(w52Var4);
                                        lu luVar42222 = this.f11833;
                                        int i482222 = this.f11825;
                                        int i492222 = this.f11846;
                                        str31 = this.f11827;
                                        str32 = this.f11828;
                                        str33 = this.f11823;
                                        str34 = this.f11832;
                                        i33 = i492222;
                                        int i502222 = this.f11830;
                                        i34 = atomicInteger.get();
                                        sb7 = sb6.toString();
                                        if (w52Var4 == null) {
                                        }
                                        m4429 = d43.m4429(str35, d43.m4459(this.f11845));
                                        if (w52Var4 != null) {
                                        }
                                        long j82222 = j;
                                        i35 = i502222;
                                        str36 = str16;
                                        i36 = i482222;
                                        arrayList3 = arrayList;
                                        luVar2 = luVar42222;
                                        j4 = j82222;
                                        str37 = str54;
                                        str53 = str632222;
                                        str19 = str36;
                                        i23 = i35;
                                        j2 = j4;
                                        luVar = luVar2;
                                        arrayList2 = arrayList3;
                                        i24 = i36;
                                        str20 = str31;
                                        str21 = str32;
                                        mo8317 = str37;
                                        str22 = str33;
                                        str24 = str34;
                                        i25 = i33;
                                        i27 = i34;
                                        str25 = sb7;
                                        str23 = str53;
                                        i26 = i43;
                                        luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                        return;
                                    } catch (Throwable th8) {
                                        th = th8;
                                        sb6 = sb11;
                                        str61 = str13;
                                        atomicInteger = atomicInteger;
                                        str13 = str61;
                                        w52Var4 = null;
                                        str27 = "";
                                        str14 = str13;
                                        i44 = i47;
                                        j3 = 0;
                                        z4 = false;
                                        str16 = str27;
                                        j = j3;
                                        str15 = "";
                                        arrayList = null;
                                        i20 = 0;
                                        if (this.f11835) {
                                        }
                                        q80Var = null;
                                        if (th instanceof SocketTimeoutException) {
                                        }
                                        if (this.f11853) {
                                        }
                                        str17 = null;
                                        if (TextUtils.isEmpty(str17)) {
                                        }
                                        str18 = str17;
                                        d43.m4387(w52Var4);
                                        lu luVar52222 = this.f11833;
                                        int i522222 = this.f11825;
                                        int i532222 = this.f11846;
                                        String str682222 = this.f11827;
                                        String str692222 = this.f11828;
                                        String str702222 = this.f11823;
                                        String str712222 = this.f11832;
                                        int i542222 = this.f11830;
                                        int i552222 = atomicInteger.get();
                                        String sb122222 = sb6.toString();
                                        m4429 = d43.m4429(w52Var4 != null ? w52Var4.getAdditionalHeaders() : null, d43.m4459(this.f11845));
                                        i23 = i542222;
                                        j2 = j;
                                        i24 = i522222;
                                        arrayList2 = arrayList;
                                        i25 = i532222;
                                        str19 = str16;
                                        i26 = i22;
                                        str20 = str682222;
                                        str21 = str692222;
                                        str22 = str702222;
                                        str23 = str18;
                                        luVar = luVar52222;
                                        str24 = str712222;
                                        i27 = i552222;
                                        str25 = sb122222;
                                        mo8317 = w52Var4 != null ? w52Var4.mo8317() : null;
                                        luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                        return;
                                    }
                                } catch (q80 e7) {
                                    e = e7;
                                    sb6 = sb11;
                                    str61 = str13;
                                    str13 = str61;
                                    w52Var4 = null;
                                    str14 = str13;
                                    i43 = 102;
                                    str39 = "";
                                    str38 = str39;
                                    arrayList = null;
                                    j5 = 0;
                                    z4 = false;
                                    str16 = str39;
                                    str15 = "";
                                    i20 = 0;
                                    str52 = str38;
                                    j = j5;
                                    i43 = e.m8370();
                                    if (w52Var4 == null) {
                                    }
                                    if (this.f11853) {
                                    }
                                    str30 = null;
                                    if (TextUtils.isEmpty(str30)) {
                                    }
                                    String str6322222 = str30;
                                    d43.m4387(w52Var4);
                                    lu luVar422222 = this.f11833;
                                    int i4822222 = this.f11825;
                                    int i4922222 = this.f11846;
                                    str31 = this.f11827;
                                    str32 = this.f11828;
                                    str33 = this.f11823;
                                    str34 = this.f11832;
                                    i33 = i4922222;
                                    int i5022222 = this.f11830;
                                    i34 = atomicInteger.get();
                                    sb7 = sb6.toString();
                                    if (w52Var4 == null) {
                                    }
                                    m4429 = d43.m4429(str35, d43.m4459(this.f11845));
                                    if (w52Var4 != null) {
                                    }
                                    long j822222 = j;
                                    i35 = i5022222;
                                    str36 = str16;
                                    i36 = i4822222;
                                    arrayList3 = arrayList;
                                    luVar2 = luVar422222;
                                    j4 = j822222;
                                    str37 = str54;
                                    str53 = str6322222;
                                    str19 = str36;
                                    i23 = i35;
                                    j2 = j4;
                                    luVar = luVar2;
                                    arrayList2 = arrayList3;
                                    i24 = i36;
                                    str20 = str31;
                                    str21 = str32;
                                    mo8317 = str37;
                                    str22 = str33;
                                    str24 = str34;
                                    i25 = i33;
                                    i27 = i34;
                                    str25 = sb7;
                                    str23 = str53;
                                    i26 = i43;
                                    luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                    return;
                                } catch (Throwable th9) {
                                    th = th9;
                                    sb6 = sb11;
                                    str61 = str13;
                                    str13 = str61;
                                    w52Var4 = null;
                                    str27 = "";
                                    str14 = str13;
                                    i44 = i47;
                                    j3 = 0;
                                    z4 = false;
                                    str16 = str27;
                                    j = j3;
                                    str15 = "";
                                    arrayList = null;
                                    i20 = 0;
                                    if (this.f11835) {
                                    }
                                    q80Var = null;
                                    if (th instanceof SocketTimeoutException) {
                                    }
                                    if (this.f11853) {
                                    }
                                    str17 = null;
                                    if (TextUtils.isEmpty(str17)) {
                                    }
                                    str18 = str17;
                                    d43.m4387(w52Var4);
                                    lu luVar522222 = this.f11833;
                                    int i5222222 = this.f11825;
                                    int i5322222 = this.f11846;
                                    String str6822222 = this.f11827;
                                    String str6922222 = this.f11828;
                                    String str7022222 = this.f11823;
                                    String str7122222 = this.f11832;
                                    int i5422222 = this.f11830;
                                    int i5522222 = atomicInteger.get();
                                    String sb1222222 = sb6.toString();
                                    m4429 = d43.m4429(w52Var4 != null ? w52Var4.getAdditionalHeaders() : null, d43.m4459(this.f11845));
                                    i23 = i5422222;
                                    j2 = j;
                                    i24 = i5222222;
                                    arrayList2 = arrayList;
                                    i25 = i5322222;
                                    str19 = str16;
                                    i26 = i22;
                                    str20 = str6822222;
                                    str21 = str6922222;
                                    str22 = str7022222;
                                    str23 = str18;
                                    luVar = luVar522222;
                                    str24 = str7122222;
                                    i27 = i5522222;
                                    str25 = sb1222222;
                                    mo8317 = w52Var4 != null ? w52Var4.mo8317() : null;
                                    luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                    return;
                                }
                            } catch (q80 e8) {
                                e = e8;
                                atomicInteger = atomicInteger3;
                            } catch (Throwable th10) {
                                th = th10;
                                atomicInteger = atomicInteger3;
                            }
                        }
                    } catch (q80 e9) {
                        e = e9;
                        atomicInteger = atomicInteger3;
                        sb6 = sb11;
                        str61 = str13;
                        str12 = str62;
                        str13 = str61;
                        w52Var4 = null;
                        str14 = str13;
                        i43 = 102;
                        str39 = "";
                        str38 = str39;
                        arrayList = null;
                        j5 = 0;
                        z4 = false;
                        str16 = str39;
                        str15 = "";
                        i20 = 0;
                        str52 = str38;
                        j = j5;
                        i43 = e.m8370();
                        if (w52Var4 == null) {
                        }
                        if (this.f11853) {
                        }
                        str30 = null;
                        if (TextUtils.isEmpty(str30)) {
                        }
                        String str63222222 = str30;
                        d43.m4387(w52Var4);
                        lu luVar4222222 = this.f11833;
                        int i48222222 = this.f11825;
                        int i49222222 = this.f11846;
                        str31 = this.f11827;
                        str32 = this.f11828;
                        str33 = this.f11823;
                        str34 = this.f11832;
                        i33 = i49222222;
                        int i50222222 = this.f11830;
                        i34 = atomicInteger.get();
                        sb7 = sb6.toString();
                        if (w52Var4 == null) {
                        }
                        m4429 = d43.m4429(str35, d43.m4459(this.f11845));
                        if (w52Var4 != null) {
                        }
                        long j8222222 = j;
                        i35 = i50222222;
                        str36 = str16;
                        i36 = i48222222;
                        arrayList3 = arrayList;
                        luVar2 = luVar4222222;
                        j4 = j8222222;
                        str37 = str54;
                        str53 = str63222222;
                        str19 = str36;
                        i23 = i35;
                        j2 = j4;
                        luVar = luVar2;
                        arrayList2 = arrayList3;
                        i24 = i36;
                        str20 = str31;
                        str21 = str32;
                        mo8317 = str37;
                        str22 = str33;
                        str24 = str34;
                        i25 = i33;
                        i27 = i34;
                        str25 = sb7;
                        str23 = str53;
                        i26 = i43;
                        luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                        return;
                    } catch (Throwable th11) {
                        th = th11;
                        atomicInteger = atomicInteger3;
                        sb6 = sb11;
                        str61 = str13;
                        str12 = str62;
                        str13 = str61;
                        w52Var4 = null;
                        str27 = "";
                        str14 = str13;
                        i44 = i47;
                        j3 = 0;
                        z4 = false;
                        str16 = str27;
                        j = j3;
                        str15 = "";
                        arrayList = null;
                        i20 = 0;
                        if (this.f11835) {
                        }
                        q80Var = null;
                        if (th instanceof SocketTimeoutException) {
                        }
                        if (this.f11853) {
                        }
                        str17 = null;
                        if (TextUtils.isEmpty(str17)) {
                        }
                        str18 = str17;
                        d43.m4387(w52Var4);
                        lu luVar5222222 = this.f11833;
                        int i52222222 = this.f11825;
                        int i53222222 = this.f11846;
                        String str68222222 = this.f11827;
                        String str69222222 = this.f11828;
                        String str70222222 = this.f11823;
                        String str71222222 = this.f11832;
                        int i54222222 = this.f11830;
                        int i55222222 = atomicInteger.get();
                        String sb12222222 = sb6.toString();
                        m4429 = d43.m4429(w52Var4 != null ? w52Var4.getAdditionalHeaders() : null, d43.m4459(this.f11845));
                        i23 = i54222222;
                        j2 = j;
                        i24 = i52222222;
                        arrayList2 = arrayList;
                        i25 = i53222222;
                        str19 = str16;
                        i26 = i22;
                        str20 = str68222222;
                        str21 = str69222222;
                        str22 = str70222222;
                        str23 = str18;
                        luVar = luVar5222222;
                        str24 = str71222222;
                        i27 = i55222222;
                        str25 = sb12222222;
                        mo8317 = w52Var4 != null ? w52Var4.mo8317() : null;
                        luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                        return;
                    }
                } catch (q80 e10) {
                    e = e10;
                    atomicInteger = atomicInteger3;
                    sb6 = sb11;
                } catch (Throwable th12) {
                    th = th12;
                    atomicInteger = atomicInteger3;
                    sb6 = sb11;
                }
                if (w52Var4 != null) {
                    try {
                    } catch (q80 e11) {
                        e = e11;
                        sb6 = sb11;
                        atomicInteger = atomicInteger2;
                        str14 = str13;
                        i43 = 102;
                        str39 = "";
                        str38 = str39;
                        arrayList = null;
                        j5 = 0;
                        z4 = false;
                        str16 = str39;
                        str15 = "";
                        i20 = 0;
                        str52 = str38;
                        j = j5;
                        i43 = e.m8370();
                        if (w52Var4 == null) {
                        }
                        if (this.f11853) {
                        }
                        str30 = null;
                        if (TextUtils.isEmpty(str30)) {
                        }
                        String str632222222 = str30;
                        d43.m4387(w52Var4);
                        lu luVar42222222 = this.f11833;
                        int i482222222 = this.f11825;
                        int i492222222 = this.f11846;
                        str31 = this.f11827;
                        str32 = this.f11828;
                        str33 = this.f11823;
                        str34 = this.f11832;
                        i33 = i492222222;
                        int i502222222 = this.f11830;
                        i34 = atomicInteger.get();
                        sb7 = sb6.toString();
                        if (w52Var4 == null) {
                        }
                        m4429 = d43.m4429(str35, d43.m4459(this.f11845));
                        if (w52Var4 != null) {
                        }
                        long j82222222 = j;
                        i35 = i502222222;
                        str36 = str16;
                        i36 = i482222222;
                        arrayList3 = arrayList;
                        luVar2 = luVar42222222;
                        j4 = j82222222;
                        str37 = str54;
                        str53 = str632222222;
                        str19 = str36;
                        i23 = i35;
                        j2 = j4;
                        luVar = luVar2;
                        arrayList2 = arrayList3;
                        i24 = i36;
                        str20 = str31;
                        str21 = str32;
                        mo8317 = str37;
                        str22 = str33;
                        str24 = str34;
                        i25 = i33;
                        i27 = i34;
                        str25 = sb7;
                        str23 = str53;
                        i26 = i43;
                        luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                        return;
                    } catch (Throwable th13) {
                        th = th13;
                        sb6 = sb11;
                        atomicInteger = atomicInteger2;
                        str27 = "";
                        str14 = str13;
                        i44 = i47;
                        j3 = 0;
                        z4 = false;
                        str16 = str27;
                        j = j3;
                        str15 = "";
                        arrayList = null;
                        i20 = 0;
                        if (this.f11835) {
                        }
                        q80Var = null;
                        if (th instanceof SocketTimeoutException) {
                        }
                        if (this.f11853) {
                        }
                        str17 = null;
                        if (TextUtils.isEmpty(str17)) {
                        }
                        str18 = str17;
                        d43.m4387(w52Var4);
                        lu luVar52222222 = this.f11833;
                        int i522222222 = this.f11825;
                        int i532222222 = this.f11846;
                        String str682222222 = this.f11827;
                        String str692222222 = this.f11828;
                        String str702222222 = this.f11823;
                        String str712222222 = this.f11832;
                        int i542222222 = this.f11830;
                        int i552222222 = atomicInteger.get();
                        String sb122222222 = sb6.toString();
                        m4429 = d43.m4429(w52Var4 != null ? w52Var4.getAdditionalHeaders() : null, d43.m4459(this.f11845));
                        i23 = i542222222;
                        j2 = j;
                        i24 = i522222222;
                        arrayList2 = arrayList;
                        i25 = i532222222;
                        str19 = str16;
                        i26 = i22;
                        str20 = str682222222;
                        str21 = str692222222;
                        str22 = str702222222;
                        str23 = str18;
                        luVar = luVar52222222;
                        str24 = str712222222;
                        i27 = i552222222;
                        str25 = sb122222222;
                        mo8317 = w52Var4 != null ? w52Var4.mo8317() : null;
                        luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                        return;
                    }
                    if (!w52Var4.mo8312(true)) {
                        atomicBoolean2 = atomicBoolean;
                        atomicInteger = atomicInteger2;
                        sb9 = sb8;
                        str42 = str13;
                        str14 = w52Var4.mo8308(str42);
                        if (sb9.length() > 0) {
                            this.f11827 = sb9.toString();
                        }
                        if (atomicBoolean2.get()) {
                            this.f11824 = 13;
                        }
                        if (w52Var4.mo8313() != 200 || w52Var4.mo8313() == 206) {
                            boolean z6 = w52Var4.mo8313() != 206;
                            long m4484 = d43.m4484(w52Var4, z6);
                            z4 = z6;
                            String m44292 = d43.m4429(sb9, w52Var4.mo8325(), w52Var4.mo8315());
                            downloadInfo2 = this.f11829;
                            if (downloadInfo2 == null) {
                                try {
                                    type = downloadInfo2.getType();
                                } catch (q80 e12) {
                                    e = e12;
                                    str39 = "";
                                    j6 = m4484;
                                    sb6 = sb11;
                                    str38 = "";
                                    arrayList = null;
                                    j5 = j6;
                                    i43 = 102;
                                    str16 = str39;
                                    str15 = "";
                                    i20 = 0;
                                    str52 = str38;
                                    j = j5;
                                    i43 = e.m8370();
                                    if (w52Var4 == null) {
                                    }
                                    if (this.f11853) {
                                    }
                                    str30 = null;
                                    if (TextUtils.isEmpty(str30)) {
                                    }
                                    String str6322222222 = str30;
                                    d43.m4387(w52Var4);
                                    lu luVar422222222 = this.f11833;
                                    int i4822222222 = this.f11825;
                                    int i4922222222 = this.f11846;
                                    str31 = this.f11827;
                                    str32 = this.f11828;
                                    str33 = this.f11823;
                                    str34 = this.f11832;
                                    i33 = i4922222222;
                                    int i5022222222 = this.f11830;
                                    i34 = atomicInteger.get();
                                    sb7 = sb6.toString();
                                    if (w52Var4 == null) {
                                    }
                                    m4429 = d43.m4429(str35, d43.m4459(this.f11845));
                                    if (w52Var4 != null) {
                                    }
                                    long j822222222 = j;
                                    i35 = i5022222222;
                                    str36 = str16;
                                    i36 = i4822222222;
                                    arrayList3 = arrayList;
                                    luVar2 = luVar422222222;
                                    j4 = j822222222;
                                    str37 = str54;
                                    str53 = str6322222222;
                                    str19 = str36;
                                    i23 = i35;
                                    j2 = j4;
                                    luVar = luVar2;
                                    arrayList2 = arrayList3;
                                    i24 = i36;
                                    str20 = str31;
                                    str21 = str32;
                                    mo8317 = str37;
                                    str22 = str33;
                                    str24 = str34;
                                    i25 = i33;
                                    i27 = i34;
                                    str25 = sb7;
                                    str23 = str53;
                                    i26 = i43;
                                    luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                    return;
                                } catch (Throwable th14) {
                                    th = th14;
                                    str27 = "";
                                    j6 = m4484;
                                    sb6 = sb11;
                                    j3 = j6;
                                    i44 = 102;
                                    str16 = str27;
                                    j = j3;
                                    str15 = "";
                                    arrayList = null;
                                    i20 = 0;
                                    if (this.f11835) {
                                    }
                                    q80Var = null;
                                    if (th instanceof SocketTimeoutException) {
                                    }
                                    if (this.f11853) {
                                    }
                                    str17 = null;
                                    if (TextUtils.isEmpty(str17)) {
                                    }
                                    str18 = str17;
                                    d43.m4387(w52Var4);
                                    lu luVar522222222 = this.f11833;
                                    int i5222222222 = this.f11825;
                                    int i5322222222 = this.f11846;
                                    String str6822222222 = this.f11827;
                                    String str6922222222 = this.f11828;
                                    String str7022222222 = this.f11823;
                                    String str7122222222 = this.f11832;
                                    int i5422222222 = this.f11830;
                                    int i5522222222 = atomicInteger.get();
                                    String sb1222222222 = sb6.toString();
                                    m4429 = d43.m4429(w52Var4 != null ? w52Var4.getAdditionalHeaders() : null, d43.m4459(this.f11845));
                                    i23 = i5422222222;
                                    j2 = j;
                                    i24 = i5222222222;
                                    arrayList2 = arrayList;
                                    i25 = i5322222222;
                                    str19 = str16;
                                    i26 = i22;
                                    str20 = str6822222222;
                                    str21 = str6922222222;
                                    str22 = str7022222222;
                                    str23 = str18;
                                    luVar = luVar522222222;
                                    str24 = str7122222222;
                                    i27 = i5522222222;
                                    str25 = sb1222222222;
                                    mo8317 = w52Var4 != null ? w52Var4.mo8317() : null;
                                    luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                    return;
                                }
                            } else {
                                type = 0;
                            }
                            m4471 = d43.m4471(m44292, w52Var4, m4484, type);
                            String str73 = "text/vtt";
                            if (m4471 != null) {
                                try {
                                    if (m4471.contains("text/html")) {
                                        str43 = m4471;
                                        try {
                                            sb10 = sb9;
                                        } catch (q80 e13) {
                                            e = e13;
                                            j6 = m4484;
                                            str39 = str43;
                                            sb6 = sb11;
                                            str38 = "";
                                            arrayList = null;
                                            j5 = j6;
                                            i43 = 102;
                                            str16 = str39;
                                            str15 = "";
                                            i20 = 0;
                                            str52 = str38;
                                            j = j5;
                                            i43 = e.m8370();
                                            if (w52Var4 == null) {
                                            }
                                            if (this.f11853) {
                                            }
                                            str30 = null;
                                            if (TextUtils.isEmpty(str30)) {
                                            }
                                            String str63222222222 = str30;
                                            d43.m4387(w52Var4);
                                            lu luVar4222222222 = this.f11833;
                                            int i48222222222 = this.f11825;
                                            int i49222222222 = this.f11846;
                                            str31 = this.f11827;
                                            str32 = this.f11828;
                                            str33 = this.f11823;
                                            str34 = this.f11832;
                                            i33 = i49222222222;
                                            int i50222222222 = this.f11830;
                                            i34 = atomicInteger.get();
                                            sb7 = sb6.toString();
                                            if (w52Var4 == null) {
                                            }
                                            m4429 = d43.m4429(str35, d43.m4459(this.f11845));
                                            if (w52Var4 != null) {
                                            }
                                            long j8222222222 = j;
                                            i35 = i50222222222;
                                            str36 = str16;
                                            i36 = i48222222222;
                                            arrayList3 = arrayList;
                                            luVar2 = luVar4222222222;
                                            j4 = j8222222222;
                                            str37 = str54;
                                            str53 = str63222222222;
                                            str19 = str36;
                                            i23 = i35;
                                            j2 = j4;
                                            luVar = luVar2;
                                            arrayList2 = arrayList3;
                                            i24 = i36;
                                            str20 = str31;
                                            str21 = str32;
                                            mo8317 = str37;
                                            str22 = str33;
                                            str24 = str34;
                                            i25 = i33;
                                            i27 = i34;
                                            str25 = sb7;
                                            str23 = str53;
                                            i26 = i43;
                                            luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                            return;
                                        } catch (Throwable th15) {
                                            th = th15;
                                            j6 = m4484;
                                            str27 = str43;
                                            sb6 = sb11;
                                            j3 = j6;
                                            i44 = 102;
                                            str16 = str27;
                                            j = j3;
                                            str15 = "";
                                            arrayList = null;
                                            i20 = 0;
                                            if (this.f11835) {
                                            }
                                            q80Var = null;
                                            if (th instanceof SocketTimeoutException) {
                                            }
                                            if (this.f11853) {
                                            }
                                            str17 = null;
                                            if (TextUtils.isEmpty(str17)) {
                                            }
                                            str18 = str17;
                                            d43.m4387(w52Var4);
                                            lu luVar5222222222 = this.f11833;
                                            int i52222222222 = this.f11825;
                                            int i53222222222 = this.f11846;
                                            String str68222222222 = this.f11827;
                                            String str69222222222 = this.f11828;
                                            String str70222222222 = this.f11823;
                                            String str71222222222 = this.f11832;
                                            int i54222222222 = this.f11830;
                                            int i55222222222 = atomicInteger.get();
                                            String sb12222222222 = sb6.toString();
                                            m4429 = d43.m4429(w52Var4 != null ? w52Var4.getAdditionalHeaders() : null, d43.m4459(this.f11845));
                                            i23 = i54222222222;
                                            j2 = j;
                                            i24 = i52222222222;
                                            arrayList2 = arrayList;
                                            i25 = i53222222222;
                                            str19 = str16;
                                            i26 = i22;
                                            str20 = str68222222222;
                                            str21 = str69222222222;
                                            str22 = str70222222222;
                                            str23 = str18;
                                            luVar = luVar5222222222;
                                            str24 = str71222222222;
                                            i27 = i55222222222;
                                            str25 = sb12222222222;
                                            mo8317 = w52Var4 != null ? w52Var4.mo8317() : null;
                                            luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                            return;
                                        }
                                        try {
                                            if (this.f11852 == 3) {
                                                try {
                                                    if (this.f11853) {
                                                        String m4621 = d43.m4621(w52Var4, false, false);
                                                        w52Var4.mo8331(m4621);
                                                        if (TextUtils.isEmpty(m4621)) {
                                                            str15 = "Connected";
                                                            upperCase = "";
                                                        } else {
                                                            str15 = "Connected";
                                                            if (m4621.length() >= 256) {
                                                                m4621 = m4621.substring(0, Barcode.QR_CODE);
                                                            }
                                                            upperCase = m4621.trim().toUpperCase(Locale.ROOT);
                                                        }
                                                        str44 = "application/x-ass";
                                                        j6 = m4484;
                                                        if (!d43.m4382(upperCase.replaceAll("< +", "<"), "<!DOCTYPE html>", "<html", "<head", "<body")) {
                                                            if (upperCase.contains("#EXTM3U")) {
                                                                d43.m4387(w52Var4);
                                                                xm mo8060 = d43.m4589(this.f11835).mo8060(w52Var4.request());
                                                                this.f11848.set(mo8060);
                                                                w52Var4 = mo8060.execute();
                                                                if (w52Var4.mo8329()) {
                                                                    str45 = "application/x-mpegurl";
                                                                    str38 = d43.m4536(d43.m4429(sb10, w52Var4.mo8325(), w52Var4.mo8315()), w52Var4.header("Content-Disposition"), str45, this.f11831);
                                                                    AtomicBoolean atomicBoolean4 = new AtomicBoolean();
                                                                    String str74 = str45;
                                                                    sb6 = sb11;
                                                                    m4560 = d43.m4560(true, w52Var4, this.f11827, str12, str41, this.f11847, this.f11841, str14, this.f11840, str40, m7904, d43.f4076, atomicBoolean2, this.f11835, atomicBoolean4, this.f11850, this.f11851, sb6, this.f11848, this.f11845);
                                                                    w52 w52Var6 = w52Var4;
                                                                    if (m4560 == null) {
                                                                        try {
                                                                            if (!atomicBoolean4.get()) {
                                                                                try {
                                                                                    arrayList = d43.m4554(true, true, w52Var6, this.f11827, sb10.toString(), str74, j6, str41, this.f11847, this.f11841, str14, this.f11840, str40, d43.m4429(this.f11828, this.f11823), this.f11835, atomicBoolean4, this.f11850, this.f11851, atomicInteger, this.f11848, this.f11831, this.f11845, null);
                                                                                    w52Var4 = w52Var6;
                                                                                    str46 = str74;
                                                                                    if (arrayList != null) {
                                                                                        try {
                                                                                            Iterator it = arrayList.iterator();
                                                                                            while (it.hasNext()) {
                                                                                                if (((vb1) it.next()).f15144) {
                                                                                                    i20 = 2;
                                                                                                    break;
                                                                                                }
                                                                                            }
                                                                                        } catch (q80 e14) {
                                                                                            e = e14;
                                                                                            str39 = str46;
                                                                                            j5 = j6;
                                                                                            i43 = 102;
                                                                                            str16 = str39;
                                                                                            str15 = "";
                                                                                            i20 = 0;
                                                                                            str52 = str38;
                                                                                            j = j5;
                                                                                            i43 = e.m8370();
                                                                                            if (w52Var4 == null) {
                                                                                            }
                                                                                            if (this.f11853) {
                                                                                            }
                                                                                            str30 = null;
                                                                                            if (TextUtils.isEmpty(str30)) {
                                                                                            }
                                                                                            String str632222222222 = str30;
                                                                                            d43.m4387(w52Var4);
                                                                                            lu luVar42222222222 = this.f11833;
                                                                                            int i482222222222 = this.f11825;
                                                                                            int i492222222222 = this.f11846;
                                                                                            str31 = this.f11827;
                                                                                            str32 = this.f11828;
                                                                                            str33 = this.f11823;
                                                                                            str34 = this.f11832;
                                                                                            i33 = i492222222222;
                                                                                            int i502222222222 = this.f11830;
                                                                                            i34 = atomicInteger.get();
                                                                                            sb7 = sb6.toString();
                                                                                            if (w52Var4 == null) {
                                                                                            }
                                                                                            m4429 = d43.m4429(str35, d43.m4459(this.f11845));
                                                                                            if (w52Var4 != null) {
                                                                                            }
                                                                                            long j82222222222 = j;
                                                                                            i35 = i502222222222;
                                                                                            str36 = str16;
                                                                                            i36 = i482222222222;
                                                                                            arrayList3 = arrayList;
                                                                                            luVar2 = luVar42222222222;
                                                                                            j4 = j82222222222;
                                                                                            str37 = str54;
                                                                                            str53 = str632222222222;
                                                                                            str19 = str36;
                                                                                            i23 = i35;
                                                                                            j2 = j4;
                                                                                            luVar = luVar2;
                                                                                            arrayList2 = arrayList3;
                                                                                            i24 = i36;
                                                                                            str20 = str31;
                                                                                            str21 = str32;
                                                                                            mo8317 = str37;
                                                                                            str22 = str33;
                                                                                            str24 = str34;
                                                                                            i25 = i33;
                                                                                            i27 = i34;
                                                                                            str25 = sb7;
                                                                                            str23 = str53;
                                                                                            i26 = i43;
                                                                                            luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                                                                            return;
                                                                                        } catch (Throwable th16) {
                                                                                            th = th16;
                                                                                            str48 = str46;
                                                                                            i44 = 102;
                                                                                            i20 = 0;
                                                                                            str16 = str48;
                                                                                            str15 = "";
                                                                                            str52 = str38;
                                                                                            j = j6;
                                                                                            if (this.f11835) {
                                                                                            }
                                                                                            q80Var = null;
                                                                                            if (th instanceof SocketTimeoutException) {
                                                                                            }
                                                                                            if (this.f11853) {
                                                                                            }
                                                                                            str17 = null;
                                                                                            if (TextUtils.isEmpty(str17)) {
                                                                                            }
                                                                                            str18 = str17;
                                                                                            d43.m4387(w52Var4);
                                                                                            lu luVar52222222222 = this.f11833;
                                                                                            int i522222222222 = this.f11825;
                                                                                            int i532222222222 = this.f11846;
                                                                                            String str682222222222 = this.f11827;
                                                                                            String str692222222222 = this.f11828;
                                                                                            String str702222222222 = this.f11823;
                                                                                            String str712222222222 = this.f11832;
                                                                                            int i542222222222 = this.f11830;
                                                                                            int i552222222222 = atomicInteger.get();
                                                                                            String sb122222222222 = sb6.toString();
                                                                                            m4429 = d43.m4429(w52Var4 != null ? w52Var4.getAdditionalHeaders() : null, d43.m4459(this.f11845));
                                                                                            i23 = i542222222222;
                                                                                            j2 = j;
                                                                                            i24 = i522222222222;
                                                                                            arrayList2 = arrayList;
                                                                                            i25 = i532222222222;
                                                                                            str19 = str16;
                                                                                            i26 = i22;
                                                                                            str20 = str682222222222;
                                                                                            str21 = str692222222222;
                                                                                            str22 = str702222222222;
                                                                                            str23 = str18;
                                                                                            luVar = luVar52222222222;
                                                                                            str24 = str712222222222;
                                                                                            i27 = i552222222222;
                                                                                            str25 = sb122222222222;
                                                                                            mo8317 = w52Var4 != null ? w52Var4.mo8317() : null;
                                                                                            luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                                                                            return;
                                                                                        }
                                                                                    }
                                                                                    i20 = 0;
                                                                                    if (arrayList != null) {
                                                                                        try {
                                                                                        } catch (q80 e15) {
                                                                                            e = e15;
                                                                                            str44 = str46;
                                                                                            str73 = str44;
                                                                                            str16 = str73;
                                                                                            str15 = "";
                                                                                            i43 = 102;
                                                                                            str52 = str38;
                                                                                            j = j6;
                                                                                            i43 = e.m8370();
                                                                                            if (w52Var4 == null) {
                                                                                            }
                                                                                            if (this.f11853) {
                                                                                            }
                                                                                            str30 = null;
                                                                                            if (TextUtils.isEmpty(str30)) {
                                                                                            }
                                                                                            String str6322222222222 = str30;
                                                                                            d43.m4387(w52Var4);
                                                                                            lu luVar422222222222 = this.f11833;
                                                                                            int i4822222222222 = this.f11825;
                                                                                            int i4922222222222 = this.f11846;
                                                                                            str31 = this.f11827;
                                                                                            str32 = this.f11828;
                                                                                            str33 = this.f11823;
                                                                                            str34 = this.f11832;
                                                                                            i33 = i4922222222222;
                                                                                            int i5022222222222 = this.f11830;
                                                                                            i34 = atomicInteger.get();
                                                                                            sb7 = sb6.toString();
                                                                                            if (w52Var4 == null) {
                                                                                            }
                                                                                            m4429 = d43.m4429(str35, d43.m4459(this.f11845));
                                                                                            if (w52Var4 != null) {
                                                                                            }
                                                                                            long j822222222222 = j;
                                                                                            i35 = i5022222222222;
                                                                                            str36 = str16;
                                                                                            i36 = i4822222222222;
                                                                                            arrayList3 = arrayList;
                                                                                            luVar2 = luVar422222222222;
                                                                                            j4 = j822222222222;
                                                                                            str37 = str54;
                                                                                            str53 = str6322222222222;
                                                                                            str19 = str36;
                                                                                            i23 = i35;
                                                                                            j2 = j4;
                                                                                            luVar = luVar2;
                                                                                            arrayList2 = arrayList3;
                                                                                            i24 = i36;
                                                                                            str20 = str31;
                                                                                            str21 = str32;
                                                                                            mo8317 = str37;
                                                                                            str22 = str33;
                                                                                            str24 = str34;
                                                                                            i25 = i33;
                                                                                            i27 = i34;
                                                                                            str25 = sb7;
                                                                                            str23 = str53;
                                                                                            i26 = i43;
                                                                                            luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                                                                            return;
                                                                                        } catch (Throwable th17) {
                                                                                            th = th17;
                                                                                            str44 = str46;
                                                                                            str73 = str44;
                                                                                            str48 = str73;
                                                                                            i44 = 102;
                                                                                            str16 = str48;
                                                                                            str15 = "";
                                                                                            str52 = str38;
                                                                                            j = j6;
                                                                                            if (this.f11835) {
                                                                                            }
                                                                                            q80Var = null;
                                                                                            if (th instanceof SocketTimeoutException) {
                                                                                            }
                                                                                            if (this.f11853) {
                                                                                            }
                                                                                            str17 = null;
                                                                                            if (TextUtils.isEmpty(str17)) {
                                                                                            }
                                                                                            str18 = str17;
                                                                                            d43.m4387(w52Var4);
                                                                                            lu luVar522222222222 = this.f11833;
                                                                                            int i5222222222222 = this.f11825;
                                                                                            int i5322222222222 = this.f11846;
                                                                                            String str6822222222222 = this.f11827;
                                                                                            String str6922222222222 = this.f11828;
                                                                                            String str7022222222222 = this.f11823;
                                                                                            String str7122222222222 = this.f11832;
                                                                                            int i5422222222222 = this.f11830;
                                                                                            int i5522222222222 = atomicInteger.get();
                                                                                            String sb1222222222222 = sb6.toString();
                                                                                            m4429 = d43.m4429(w52Var4 != null ? w52Var4.getAdditionalHeaders() : null, d43.m4459(this.f11845));
                                                                                            i23 = i5422222222222;
                                                                                            j2 = j;
                                                                                            i24 = i5222222222222;
                                                                                            arrayList2 = arrayList;
                                                                                            i25 = i5322222222222;
                                                                                            str19 = str16;
                                                                                            i26 = i22;
                                                                                            str20 = str6822222222222;
                                                                                            str21 = str6922222222222;
                                                                                            str22 = str7022222222222;
                                                                                            str23 = str18;
                                                                                            luVar = luVar522222222222;
                                                                                            str24 = str7122222222222;
                                                                                            i27 = i5522222222222;
                                                                                            str25 = sb1222222222222;
                                                                                            mo8317 = w52Var4 != null ? w52Var4.mo8317() : null;
                                                                                            luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                                                                            return;
                                                                                        }
                                                                                    }
                                                                                    if (atomicBoolean4.get()) {
                                                                                        str50 = "M3u8 connect failed";
                                                                                        str49 = str46;
                                                                                        str52 = str38;
                                                                                        str51 = str49;
                                                                                        string = str50;
                                                                                        j7 = j6;
                                                                                    }
                                                                                    if (str46.contains("text/plain")) {
                                                                                        String mo8324 = w52Var4.mo8324(i38);
                                                                                        if (TextUtils.isEmpty(mo8324)) {
                                                                                            c = 0;
                                                                                            mo8324 = d43.m4624(w52Var4, 128L, false);
                                                                                        } else {
                                                                                            c = 0;
                                                                                        }
                                                                                        CharSequence[] charSequenceArr = new CharSequence[1];
                                                                                        charSequenceArr[c] = mo8324;
                                                                                        String m44293 = d43.m4429(charSequenceArr);
                                                                                        Locale locale = Locale.ROOT;
                                                                                        String upperCase2 = m44293.toUpperCase(locale);
                                                                                        if (!TextUtils.isEmpty(upperCase2)) {
                                                                                            if (upperCase2.contains("WEBVTT")) {
                                                                                                try {
                                                                                                    str38 = d43.m4587(str38, ".vtt");
                                                                                                } catch (q80 e16) {
                                                                                                    e = e16;
                                                                                                    str16 = str73;
                                                                                                    str15 = "";
                                                                                                    i43 = 102;
                                                                                                    str52 = str38;
                                                                                                    j = j6;
                                                                                                    i43 = e.m8370();
                                                                                                    if (w52Var4 == null) {
                                                                                                    }
                                                                                                    if (this.f11853) {
                                                                                                    }
                                                                                                    str30 = null;
                                                                                                    if (TextUtils.isEmpty(str30)) {
                                                                                                    }
                                                                                                    String str63222222222222 = str30;
                                                                                                    d43.m4387(w52Var4);
                                                                                                    lu luVar4222222222222 = this.f11833;
                                                                                                    int i48222222222222 = this.f11825;
                                                                                                    int i49222222222222 = this.f11846;
                                                                                                    str31 = this.f11827;
                                                                                                    str32 = this.f11828;
                                                                                                    str33 = this.f11823;
                                                                                                    str34 = this.f11832;
                                                                                                    i33 = i49222222222222;
                                                                                                    int i50222222222222 = this.f11830;
                                                                                                    i34 = atomicInteger.get();
                                                                                                    sb7 = sb6.toString();
                                                                                                    if (w52Var4 == null) {
                                                                                                    }
                                                                                                    m4429 = d43.m4429(str35, d43.m4459(this.f11845));
                                                                                                    if (w52Var4 != null) {
                                                                                                    }
                                                                                                    long j8222222222222 = j;
                                                                                                    i35 = i50222222222222;
                                                                                                    str36 = str16;
                                                                                                    i36 = i48222222222222;
                                                                                                    arrayList3 = arrayList;
                                                                                                    luVar2 = luVar4222222222222;
                                                                                                    j4 = j8222222222222;
                                                                                                    str37 = str54;
                                                                                                    str53 = str63222222222222;
                                                                                                    str19 = str36;
                                                                                                    i23 = i35;
                                                                                                    j2 = j4;
                                                                                                    luVar = luVar2;
                                                                                                    arrayList2 = arrayList3;
                                                                                                    i24 = i36;
                                                                                                    str20 = str31;
                                                                                                    str21 = str32;
                                                                                                    mo8317 = str37;
                                                                                                    str22 = str33;
                                                                                                    str24 = str34;
                                                                                                    i25 = i33;
                                                                                                    i27 = i34;
                                                                                                    str25 = sb7;
                                                                                                    str23 = str53;
                                                                                                    i26 = i43;
                                                                                                    luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                                                                                    return;
                                                                                                } catch (Throwable th18) {
                                                                                                    th = th18;
                                                                                                    str48 = str73;
                                                                                                    i44 = 102;
                                                                                                    str16 = str48;
                                                                                                    str15 = "";
                                                                                                    str52 = str38;
                                                                                                    j = j6;
                                                                                                    if (this.f11835) {
                                                                                                    }
                                                                                                    q80Var = null;
                                                                                                    if (th instanceof SocketTimeoutException) {
                                                                                                    }
                                                                                                    if (this.f11853) {
                                                                                                        if (w52Var4 == null) {
                                                                                                        }
                                                                                                        try {
                                                                                                            if (TextUtils.isEmpty(str17)) {
                                                                                                            }
                                                                                                        } catch (Throwable unused8) {
                                                                                                        }
                                                                                                        if (TextUtils.isEmpty(str17)) {
                                                                                                        }
                                                                                                        str18 = str17;
                                                                                                        d43.m4387(w52Var4);
                                                                                                        lu luVar5222222222222 = this.f11833;
                                                                                                        int i52222222222222 = this.f11825;
                                                                                                        int i53222222222222 = this.f11846;
                                                                                                        String str68222222222222 = this.f11827;
                                                                                                        String str69222222222222 = this.f11828;
                                                                                                        String str70222222222222 = this.f11823;
                                                                                                        String str71222222222222 = this.f11832;
                                                                                                        int i54222222222222 = this.f11830;
                                                                                                        int i55222222222222 = atomicInteger.get();
                                                                                                        String sb12222222222222 = sb6.toString();
                                                                                                        m4429 = d43.m4429(w52Var4 != null ? w52Var4.getAdditionalHeaders() : null, d43.m4459(this.f11845));
                                                                                                        i23 = i54222222222222;
                                                                                                        j2 = j;
                                                                                                        i24 = i52222222222222;
                                                                                                        arrayList2 = arrayList;
                                                                                                        i25 = i53222222222222;
                                                                                                        str19 = str16;
                                                                                                        i26 = i22;
                                                                                                        str20 = str68222222222222;
                                                                                                        str21 = str69222222222222;
                                                                                                        str22 = str70222222222222;
                                                                                                        str23 = str18;
                                                                                                        luVar = luVar5222222222222;
                                                                                                        str24 = str71222222222222;
                                                                                                        i27 = i55222222222222;
                                                                                                        str25 = sb12222222222222;
                                                                                                        mo8317 = w52Var4 != null ? w52Var4.mo8317() : null;
                                                                                                        luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                                                                                        return;
                                                                                                    }
                                                                                                    str17 = null;
                                                                                                    if (TextUtils.isEmpty(str17)) {
                                                                                                    }
                                                                                                    str18 = str17;
                                                                                                    d43.m4387(w52Var4);
                                                                                                    lu luVar52222222222222 = this.f11833;
                                                                                                    int i522222222222222 = this.f11825;
                                                                                                    int i532222222222222 = this.f11846;
                                                                                                    String str682222222222222 = this.f11827;
                                                                                                    String str692222222222222 = this.f11828;
                                                                                                    String str702222222222222 = this.f11823;
                                                                                                    String str712222222222222 = this.f11832;
                                                                                                    int i542222222222222 = this.f11830;
                                                                                                    int i552222222222222 = atomicInteger.get();
                                                                                                    String sb122222222222222 = sb6.toString();
                                                                                                    m4429 = d43.m4429(w52Var4 != null ? w52Var4.getAdditionalHeaders() : null, d43.m4459(this.f11845));
                                                                                                    i23 = i542222222222222;
                                                                                                    j2 = j;
                                                                                                    i24 = i522222222222222;
                                                                                                    arrayList2 = arrayList;
                                                                                                    i25 = i532222222222222;
                                                                                                    str19 = str16;
                                                                                                    i26 = i22;
                                                                                                    str20 = str682222222222222;
                                                                                                    str21 = str692222222222222;
                                                                                                    str22 = str702222222222222;
                                                                                                    str23 = str18;
                                                                                                    luVar = luVar52222222222222;
                                                                                                    str24 = str712222222222222;
                                                                                                    i27 = i552222222222222;
                                                                                                    str25 = sb122222222222222;
                                                                                                    mo8317 = w52Var4 != null ? w52Var4.mo8317() : null;
                                                                                                    luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                                                                                    return;
                                                                                                }
                                                                                            } else if (upperCase2.contains("[Script Info]".toUpperCase(locale))) {
                                                                                                try {
                                                                                                    str38 = d43.m4587(str38, ".ass");
                                                                                                    str73 = str44;
                                                                                                } catch (q80 e17) {
                                                                                                    e = e17;
                                                                                                    str73 = str44;
                                                                                                    str16 = str73;
                                                                                                    str15 = "";
                                                                                                    i43 = 102;
                                                                                                    str52 = str38;
                                                                                                    j = j6;
                                                                                                    i43 = e.m8370();
                                                                                                    if (w52Var4 == null) {
                                                                                                    }
                                                                                                    if (this.f11853) {
                                                                                                        if (w52Var4 == null) {
                                                                                                        }
                                                                                                        try {
                                                                                                            if (TextUtils.isEmpty(str30)) {
                                                                                                            }
                                                                                                        } catch (Throwable unused9) {
                                                                                                        }
                                                                                                        if (TextUtils.isEmpty(str30)) {
                                                                                                        }
                                                                                                        String str632222222222222 = str30;
                                                                                                        d43.m4387(w52Var4);
                                                                                                        lu luVar42222222222222 = this.f11833;
                                                                                                        int i482222222222222 = this.f11825;
                                                                                                        int i492222222222222 = this.f11846;
                                                                                                        str31 = this.f11827;
                                                                                                        str32 = this.f11828;
                                                                                                        str33 = this.f11823;
                                                                                                        str34 = this.f11832;
                                                                                                        i33 = i492222222222222;
                                                                                                        int i502222222222222 = this.f11830;
                                                                                                        i34 = atomicInteger.get();
                                                                                                        sb7 = sb6.toString();
                                                                                                        if (w52Var4 == null) {
                                                                                                        }
                                                                                                        m4429 = d43.m4429(str35, d43.m4459(this.f11845));
                                                                                                        if (w52Var4 != null) {
                                                                                                        }
                                                                                                        long j82222222222222 = j;
                                                                                                        i35 = i502222222222222;
                                                                                                        str36 = str16;
                                                                                                        i36 = i482222222222222;
                                                                                                        arrayList3 = arrayList;
                                                                                                        luVar2 = luVar42222222222222;
                                                                                                        j4 = j82222222222222;
                                                                                                        str37 = str54;
                                                                                                        str53 = str632222222222222;
                                                                                                        str19 = str36;
                                                                                                        i23 = i35;
                                                                                                        j2 = j4;
                                                                                                        luVar = luVar2;
                                                                                                        arrayList2 = arrayList3;
                                                                                                        i24 = i36;
                                                                                                        str20 = str31;
                                                                                                        str21 = str32;
                                                                                                        mo8317 = str37;
                                                                                                        str22 = str33;
                                                                                                        str24 = str34;
                                                                                                        i25 = i33;
                                                                                                        i27 = i34;
                                                                                                        str25 = sb7;
                                                                                                        str23 = str53;
                                                                                                        i26 = i43;
                                                                                                        luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                                                                                        return;
                                                                                                    }
                                                                                                    str30 = null;
                                                                                                    if (TextUtils.isEmpty(str30)) {
                                                                                                    }
                                                                                                    String str6322222222222222 = str30;
                                                                                                    d43.m4387(w52Var4);
                                                                                                    lu luVar422222222222222 = this.f11833;
                                                                                                    int i4822222222222222 = this.f11825;
                                                                                                    int i4922222222222222 = this.f11846;
                                                                                                    str31 = this.f11827;
                                                                                                    str32 = this.f11828;
                                                                                                    str33 = this.f11823;
                                                                                                    str34 = this.f11832;
                                                                                                    i33 = i4922222222222222;
                                                                                                    int i5022222222222222 = this.f11830;
                                                                                                    i34 = atomicInteger.get();
                                                                                                    sb7 = sb6.toString();
                                                                                                    if (w52Var4 == null) {
                                                                                                    }
                                                                                                    m4429 = d43.m4429(str35, d43.m4459(this.f11845));
                                                                                                    if (w52Var4 != null) {
                                                                                                    }
                                                                                                    long j822222222222222 = j;
                                                                                                    i35 = i5022222222222222;
                                                                                                    str36 = str16;
                                                                                                    i36 = i4822222222222222;
                                                                                                    arrayList3 = arrayList;
                                                                                                    luVar2 = luVar422222222222222;
                                                                                                    j4 = j822222222222222;
                                                                                                    str37 = str54;
                                                                                                    str53 = str6322222222222222;
                                                                                                    str19 = str36;
                                                                                                    i23 = i35;
                                                                                                    j2 = j4;
                                                                                                    luVar = luVar2;
                                                                                                    arrayList2 = arrayList3;
                                                                                                    i24 = i36;
                                                                                                    str20 = str31;
                                                                                                    str21 = str32;
                                                                                                    mo8317 = str37;
                                                                                                    str22 = str33;
                                                                                                    str24 = str34;
                                                                                                    i25 = i33;
                                                                                                    i27 = i34;
                                                                                                    str25 = sb7;
                                                                                                    str23 = str53;
                                                                                                    i26 = i43;
                                                                                                    luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                                                                                    return;
                                                                                                } catch (Throwable th19) {
                                                                                                    th = th19;
                                                                                                    str73 = str44;
                                                                                                    str48 = str73;
                                                                                                    i44 = 102;
                                                                                                    str16 = str48;
                                                                                                    str15 = "";
                                                                                                    str52 = str38;
                                                                                                    j = j6;
                                                                                                    if (this.f11835 || d43.m4596() == null || !d43.m4596().m6181()) {
                                                                                                        q80Var = null;
                                                                                                    } else if (th instanceof ProtocolException) {
                                                                                                        q80Var = d43.m4548(m8251(), d43.m4596(), th, m8251().getString(com.turbr00t.idm.R.string.protocol_error), m8251().getString(com.turbr00t.idm.R.string.protocol_error_proxy));
                                                                                                    } else {
                                                                                                        if (th instanceof UnknownHostException) {
                                                                                                            m8251 = m8251();
                                                                                                            j01 m4596 = d43.m4596();
                                                                                                            String string2 = m8251().getString(com.turbr00t.idm.R.string.unable_resolve_host);
                                                                                                            m82512 = m8251();
                                                                                                            str26 = string2;
                                                                                                            j01Var = m4596;
                                                                                                            i31 = com.turbr00t.idm.R.string.unable_resolve_host_proxy;
                                                                                                        } else {
                                                                                                            m8251 = m8251();
                                                                                                            j01 m45962 = d43.m4596();
                                                                                                            String string3 = m8251().getString(com.turbr00t.idm.R.string.unable_connect_host);
                                                                                                            m82512 = m8251();
                                                                                                            str26 = string3;
                                                                                                            j01Var = m45962;
                                                                                                            i31 = com.turbr00t.idm.R.string.unable_connect_host_proxy;
                                                                                                        }
                                                                                                        q80Var = d43.m4548(m8251, j01Var, th, str26, m82512.getString(i31));
                                                                                                    }
                                                                                                    if (th instanceof SocketTimeoutException) {
                                                                                                        i22 = q80Var != null ? q80Var.m8370() : 109;
                                                                                                        try {
                                                                                                            if (q80Var != null) {
                                                                                                                string = q80Var.m8369();
                                                                                                            } else if (w52Var4 != null) {
                                                                                                                string = w52Var4.mo8313() + " - " + th.getMessage();
                                                                                                            } else if (th instanceof FileNotFoundException) {
                                                                                                                string = "404 - " + th.getMessage();
                                                                                                            } else {
                                                                                                                string = th.getMessage();
                                                                                                            }
                                                                                                        } catch (Throwable th20) {
                                                                                                            th = th20;
                                                                                                            i21 = i22;
                                                                                                            long j922 = j;
                                                                                                            ArrayList arrayList422 = arrayList;
                                                                                                            int i5122 = i20;
                                                                                                            String str6422 = str14;
                                                                                                            String str6522 = str52;
                                                                                                            boolean z522 = z4;
                                                                                                            String str6622 = str15;
                                                                                                            if (this.f11853) {
                                                                                                                if (w52Var4 == null) {
                                                                                                                }
                                                                                                                if (TextUtils.isEmpty(str29)) {
                                                                                                                }
                                                                                                                str28 = str29;
                                                                                                                if (TextUtils.isEmpty(str28)) {
                                                                                                                }
                                                                                                                d43.m4387(w52Var4);
                                                                                                                this.f11833.onResponse(str28, this.f11825, this.f11846, i21, str6622, this.f11827, null, str6422, str6522, str16, j922, z522, this.f11828, this.f11823, arrayList422, str12, false, this.f11832, this.f11830, i5122, atomicInteger.get(), sb6.toString(), false, d43.m4429(w52Var4 != null ? w52Var4.getAdditionalHeaders() : null, d43.m4459(this.f11845)), w52Var4 != null ? w52Var4.mo8317() : null);
                                                                                                                throw th;
                                                                                                            }
                                                                                                            str28 = null;
                                                                                                            if (TextUtils.isEmpty(str28)) {
                                                                                                            }
                                                                                                            d43.m4387(w52Var4);
                                                                                                            this.f11833.onResponse(str28, this.f11825, this.f11846, i21, str6622, this.f11827, null, str6422, str6522, str16, j922, z522, this.f11828, this.f11823, arrayList422, str12, false, this.f11832, this.f11830, i5122, atomicInteger.get(), sb6.toString(), false, d43.m4429(w52Var4 != null ? w52Var4.getAdditionalHeaders() : null, d43.m4459(this.f11845)), w52Var4 != null ? w52Var4.mo8317() : null);
                                                                                                            throw th;
                                                                                                        }
                                                                                                    } else {
                                                                                                        try {
                                                                                                            string = m8251().getString(com.turbr00t.idm.R.string.connection_timeout);
                                                                                                            i22 = 174;
                                                                                                        } catch (Throwable th21) {
                                                                                                            th = th21;
                                                                                                            i21 = 174;
                                                                                                            long j9222 = j;
                                                                                                            ArrayList arrayList4222 = arrayList;
                                                                                                            int i51222 = i20;
                                                                                                            String str64222 = str14;
                                                                                                            String str65222 = str52;
                                                                                                            boolean z5222 = z4;
                                                                                                            String str66222 = str15;
                                                                                                            if (this.f11853 && str16.contains("text/html")) {
                                                                                                                if (w52Var4 == null) {
                                                                                                                    try {
                                                                                                                        str29 = w52Var4.mo8324(-1);
                                                                                                                    } catch (Throwable unused10) {
                                                                                                                        str28 = null;
                                                                                                                        if (TextUtils.isEmpty(str28) && ((w52Var4.mo8313() == 200 || w52Var4.mo8313() == 206) && j9222 == 16)) {
                                                                                                                            mo83162 = w52Var4.mo8316();
                                                                                                                            byteArrayOutputStream2 = new ByteArrayOutputStream();
                                                                                                                            bArr2 = new byte[64];
                                                                                                                            while (true) {
                                                                                                                                read2 = mo83162.read(bArr2, 0, 64);
                                                                                                                                if (read2 != -1) {
                                                                                                                                    i32 = 16;
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                byteArrayOutputStream2.write(bArr2, 0, read2);
                                                                                                                                i32 = 16;
                                                                                                                                if (byteArrayOutputStream2.size() > 16) {
                                                                                                                                    byteArrayOutputStream2.reset();
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                            }
                                                                                                                            if (byteArrayOutputStream2.size() == i32) {
                                                                                                                                this.f11833.onPotentialM3u8AesKey(this.f11846, this.f11827, this.f11828, this.f11823, Base64.encodeToString(byteArrayOutputStream2.toByteArray(), 2));
                                                                                                                            }
                                                                                                                        }
                                                                                                                        d43.m4387(w52Var4);
                                                                                                                        this.f11833.onResponse(str28, this.f11825, this.f11846, i21, str66222, this.f11827, null, str64222, str65222, str16, j9222, z5222, this.f11828, this.f11823, arrayList4222, str12, false, this.f11832, this.f11830, i51222, atomicInteger.get(), sb6.toString(), false, d43.m4429(w52Var4 != null ? w52Var4.getAdditionalHeaders() : null, d43.m4459(this.f11845)), w52Var4 != null ? w52Var4.mo8317() : null);
                                                                                                                        throw th;
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    str29 = null;
                                                                                                                }
                                                                                                                try {
                                                                                                                    if (TextUtils.isEmpty(str29)) {
                                                                                                                        str29 = d43.m4621(w52Var4, false, false);
                                                                                                                    }
                                                                                                                } catch (Throwable unused11) {
                                                                                                                }
                                                                                                                str28 = str29;
                                                                                                                if (TextUtils.isEmpty(str28)) {
                                                                                                                    mo83162 = w52Var4.mo8316();
                                                                                                                    byteArrayOutputStream2 = new ByteArrayOutputStream();
                                                                                                                    bArr2 = new byte[64];
                                                                                                                    while (true) {
                                                                                                                        read2 = mo83162.read(bArr2, 0, 64);
                                                                                                                        if (read2 != -1) {
                                                                                                                        }
                                                                                                                    }
                                                                                                                    if (byteArrayOutputStream2.size() == i32) {
                                                                                                                    }
                                                                                                                }
                                                                                                                d43.m4387(w52Var4);
                                                                                                                this.f11833.onResponse(str28, this.f11825, this.f11846, i21, str66222, this.f11827, null, str64222, str65222, str16, j9222, z5222, this.f11828, this.f11823, arrayList4222, str12, false, this.f11832, this.f11830, i51222, atomicInteger.get(), sb6.toString(), false, d43.m4429(w52Var4 != null ? w52Var4.getAdditionalHeaders() : null, d43.m4459(this.f11845)), w52Var4 != null ? w52Var4.mo8317() : null);
                                                                                                                throw th;
                                                                                                            }
                                                                                                            str28 = null;
                                                                                                            if (TextUtils.isEmpty(str28)) {
                                                                                                            }
                                                                                                            d43.m4387(w52Var4);
                                                                                                            this.f11833.onResponse(str28, this.f11825, this.f11846, i21, str66222, this.f11827, null, str64222, str65222, str16, j9222, z5222, this.f11828, this.f11823, arrayList4222, str12, false, this.f11832, this.f11830, i51222, atomicInteger.get(), sb6.toString(), false, d43.m4429(w52Var4 != null ? w52Var4.getAdditionalHeaders() : null, d43.m4459(this.f11845)), w52Var4 != null ? w52Var4.mo8317() : null);
                                                                                                            throw th;
                                                                                                        }
                                                                                                    }
                                                                                                    if (this.f11853 && str16.contains("text/html")) {
                                                                                                        if (w52Var4 == null) {
                                                                                                            try {
                                                                                                                str17 = w52Var4.mo8324(-1);
                                                                                                            } catch (Throwable unused12) {
                                                                                                                str17 = null;
                                                                                                                if (TextUtils.isEmpty(str17) && ((w52Var4.mo8313() == 200 || w52Var4.mo8313() == 206) && j == 16)) {
                                                                                                                    mo8316 = w52Var4.mo8316();
                                                                                                                    byteArrayOutputStream = new ByteArrayOutputStream();
                                                                                                                    i28 = 64;
                                                                                                                    bArr = new byte[64];
                                                                                                                    str18 = str17;
                                                                                                                    i29 = 0;
                                                                                                                    while (true) {
                                                                                                                        try {
                                                                                                                            read = mo8316.read(bArr, i29, i28);
                                                                                                                            if (read != -1) {
                                                                                                                                i30 = 16;
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            byteArrayOutputStream.write(bArr, i29, read);
                                                                                                                            i30 = 16;
                                                                                                                            if (byteArrayOutputStream.size() > 16) {
                                                                                                                                byteArrayOutputStream.reset();
                                                                                                                                break;
                                                                                                                            } else {
                                                                                                                                i28 = 64;
                                                                                                                                i29 = 0;
                                                                                                                            }
                                                                                                                        } catch (Throwable unused13) {
                                                                                                                        }
                                                                                                                    }
                                                                                                                    if (byteArrayOutputStream.size() == i30) {
                                                                                                                        this.f11833.onPotentialM3u8AesKey(this.f11846, this.f11827, this.f11828, this.f11823, Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2));
                                                                                                                    }
                                                                                                                    d43.m4387(w52Var4);
                                                                                                                    lu luVar522222222222222 = this.f11833;
                                                                                                                    int i5222222222222222 = this.f11825;
                                                                                                                    int i5322222222222222 = this.f11846;
                                                                                                                    String str6822222222222222 = this.f11827;
                                                                                                                    String str6922222222222222 = this.f11828;
                                                                                                                    String str7022222222222222 = this.f11823;
                                                                                                                    String str7122222222222222 = this.f11832;
                                                                                                                    int i5422222222222222 = this.f11830;
                                                                                                                    int i5522222222222222 = atomicInteger.get();
                                                                                                                    String sb1222222222222222 = sb6.toString();
                                                                                                                    m4429 = d43.m4429(w52Var4 != null ? w52Var4.getAdditionalHeaders() : null, d43.m4459(this.f11845));
                                                                                                                    i23 = i5422222222222222;
                                                                                                                    j2 = j;
                                                                                                                    i24 = i5222222222222222;
                                                                                                                    arrayList2 = arrayList;
                                                                                                                    i25 = i5322222222222222;
                                                                                                                    str19 = str16;
                                                                                                                    i26 = i22;
                                                                                                                    str20 = str6822222222222222;
                                                                                                                    str21 = str6922222222222222;
                                                                                                                    str22 = str7022222222222222;
                                                                                                                    str23 = str18;
                                                                                                                    luVar = luVar522222222222222;
                                                                                                                    str24 = str7122222222222222;
                                                                                                                    i27 = i5522222222222222;
                                                                                                                    str25 = sb1222222222222222;
                                                                                                                    mo8317 = w52Var4 != null ? w52Var4.mo8317() : null;
                                                                                                                    luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                                                                                                    return;
                                                                                                                }
                                                                                                                str18 = str17;
                                                                                                                d43.m4387(w52Var4);
                                                                                                                lu luVar5222222222222222 = this.f11833;
                                                                                                                int i52222222222222222 = this.f11825;
                                                                                                                int i53222222222222222 = this.f11846;
                                                                                                                String str68222222222222222 = this.f11827;
                                                                                                                String str69222222222222222 = this.f11828;
                                                                                                                String str70222222222222222 = this.f11823;
                                                                                                                String str71222222222222222 = this.f11832;
                                                                                                                int i54222222222222222 = this.f11830;
                                                                                                                int i55222222222222222 = atomicInteger.get();
                                                                                                                String sb12222222222222222 = sb6.toString();
                                                                                                                m4429 = d43.m4429(w52Var4 != null ? w52Var4.getAdditionalHeaders() : null, d43.m4459(this.f11845));
                                                                                                                i23 = i54222222222222222;
                                                                                                                j2 = j;
                                                                                                                i24 = i52222222222222222;
                                                                                                                arrayList2 = arrayList;
                                                                                                                i25 = i53222222222222222;
                                                                                                                str19 = str16;
                                                                                                                i26 = i22;
                                                                                                                str20 = str68222222222222222;
                                                                                                                str21 = str69222222222222222;
                                                                                                                str22 = str70222222222222222;
                                                                                                                str23 = str18;
                                                                                                                luVar = luVar5222222222222222;
                                                                                                                str24 = str71222222222222222;
                                                                                                                i27 = i55222222222222222;
                                                                                                                str25 = sb12222222222222222;
                                                                                                                mo8317 = w52Var4 != null ? w52Var4.mo8317() : null;
                                                                                                                luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                                                                                                return;
                                                                                                            }
                                                                                                        } else {
                                                                                                            str17 = null;
                                                                                                        }
                                                                                                        if (TextUtils.isEmpty(str17)) {
                                                                                                            str17 = d43.m4621(w52Var4, false, false);
                                                                                                        }
                                                                                                        if (TextUtils.isEmpty(str17)) {
                                                                                                            mo8316 = w52Var4.mo8316();
                                                                                                            byteArrayOutputStream = new ByteArrayOutputStream();
                                                                                                            i28 = 64;
                                                                                                            bArr = new byte[64];
                                                                                                            str18 = str17;
                                                                                                            i29 = 0;
                                                                                                            while (true) {
                                                                                                                read = mo8316.read(bArr, i29, i28);
                                                                                                                if (read != -1) {
                                                                                                                }
                                                                                                                i28 = 64;
                                                                                                                i29 = 0;
                                                                                                            }
                                                                                                            if (byteArrayOutputStream.size() == i30) {
                                                                                                            }
                                                                                                            d43.m4387(w52Var4);
                                                                                                            lu luVar52222222222222222 = this.f11833;
                                                                                                            int i522222222222222222 = this.f11825;
                                                                                                            int i532222222222222222 = this.f11846;
                                                                                                            String str682222222222222222 = this.f11827;
                                                                                                            String str692222222222222222 = this.f11828;
                                                                                                            String str702222222222222222 = this.f11823;
                                                                                                            String str712222222222222222 = this.f11832;
                                                                                                            int i542222222222222222 = this.f11830;
                                                                                                            int i552222222222222222 = atomicInteger.get();
                                                                                                            String sb122222222222222222 = sb6.toString();
                                                                                                            m4429 = d43.m4429(w52Var4 != null ? w52Var4.getAdditionalHeaders() : null, d43.m4459(this.f11845));
                                                                                                            i23 = i542222222222222222;
                                                                                                            j2 = j;
                                                                                                            i24 = i522222222222222222;
                                                                                                            arrayList2 = arrayList;
                                                                                                            i25 = i532222222222222222;
                                                                                                            str19 = str16;
                                                                                                            i26 = i22;
                                                                                                            str20 = str682222222222222222;
                                                                                                            str21 = str692222222222222222;
                                                                                                            str22 = str702222222222222222;
                                                                                                            str23 = str18;
                                                                                                            luVar = luVar52222222222222222;
                                                                                                            str24 = str712222222222222222;
                                                                                                            i27 = i552222222222222222;
                                                                                                            str25 = sb122222222222222222;
                                                                                                            mo8317 = w52Var4 != null ? w52Var4.mo8317() : null;
                                                                                                            luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                                                                                            return;
                                                                                                        }
                                                                                                        str18 = str17;
                                                                                                        d43.m4387(w52Var4);
                                                                                                        lu luVar522222222222222222 = this.f11833;
                                                                                                        int i5222222222222222222 = this.f11825;
                                                                                                        int i5322222222222222222 = this.f11846;
                                                                                                        String str6822222222222222222 = this.f11827;
                                                                                                        String str6922222222222222222 = this.f11828;
                                                                                                        String str7022222222222222222 = this.f11823;
                                                                                                        String str7122222222222222222 = this.f11832;
                                                                                                        int i5422222222222222222 = this.f11830;
                                                                                                        int i5522222222222222222 = atomicInteger.get();
                                                                                                        String sb1222222222222222222 = sb6.toString();
                                                                                                        m4429 = d43.m4429(w52Var4 != null ? w52Var4.getAdditionalHeaders() : null, d43.m4459(this.f11845));
                                                                                                        i23 = i5422222222222222222;
                                                                                                        j2 = j;
                                                                                                        i24 = i5222222222222222222;
                                                                                                        arrayList2 = arrayList;
                                                                                                        i25 = i5322222222222222222;
                                                                                                        str19 = str16;
                                                                                                        i26 = i22;
                                                                                                        str20 = str6822222222222222222;
                                                                                                        str21 = str6922222222222222222;
                                                                                                        str22 = str7022222222222222222;
                                                                                                        str23 = str18;
                                                                                                        luVar = luVar522222222222222222;
                                                                                                        str24 = str7122222222222222222;
                                                                                                        i27 = i5522222222222222222;
                                                                                                        str25 = sb1222222222222222222;
                                                                                                        mo8317 = w52Var4 != null ? w52Var4.mo8317() : null;
                                                                                                        luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                                                                                        return;
                                                                                                    }
                                                                                                    str17 = null;
                                                                                                    if (TextUtils.isEmpty(str17)) {
                                                                                                    }
                                                                                                    str18 = str17;
                                                                                                    d43.m4387(w52Var4);
                                                                                                    lu luVar5222222222222222222 = this.f11833;
                                                                                                    int i52222222222222222222 = this.f11825;
                                                                                                    int i53222222222222222222 = this.f11846;
                                                                                                    String str68222222222222222222 = this.f11827;
                                                                                                    String str69222222222222222222 = this.f11828;
                                                                                                    String str70222222222222222222 = this.f11823;
                                                                                                    String str71222222222222222222 = this.f11832;
                                                                                                    int i54222222222222222222 = this.f11830;
                                                                                                    int i55222222222222222222 = atomicInteger.get();
                                                                                                    String sb12222222222222222222 = sb6.toString();
                                                                                                    m4429 = d43.m4429(w52Var4 != null ? w52Var4.getAdditionalHeaders() : null, d43.m4459(this.f11845));
                                                                                                    i23 = i54222222222222222222;
                                                                                                    j2 = j;
                                                                                                    i24 = i52222222222222222222;
                                                                                                    arrayList2 = arrayList;
                                                                                                    i25 = i53222222222222222222;
                                                                                                    str19 = str16;
                                                                                                    i26 = i22;
                                                                                                    str20 = str68222222222222222222;
                                                                                                    str21 = str69222222222222222222;
                                                                                                    str22 = str70222222222222222222;
                                                                                                    str23 = str18;
                                                                                                    luVar = luVar5222222222222222222;
                                                                                                    str24 = str71222222222222222222;
                                                                                                    i27 = i55222222222222222222;
                                                                                                    str25 = sb12222222222222222222;
                                                                                                    mo8317 = w52Var4 != null ? w52Var4.mo8317() : null;
                                                                                                    luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                                                                                    return;
                                                                                                }
                                                                                            }
                                                                                            str49 = str73;
                                                                                            i43 = 103;
                                                                                            str50 = str15;
                                                                                            str52 = str38;
                                                                                            str51 = str49;
                                                                                            string = str50;
                                                                                            j7 = j6;
                                                                                        }
                                                                                    }
                                                                                    str73 = str46;
                                                                                    str49 = str73;
                                                                                    i43 = 103;
                                                                                    str50 = str15;
                                                                                    str52 = str38;
                                                                                    str51 = str49;
                                                                                    string = str50;
                                                                                    j7 = j6;
                                                                                } catch (q80 e18) {
                                                                                    e = e18;
                                                                                    w52Var4 = w52Var6;
                                                                                    str47 = str74;
                                                                                    str14 = str14;
                                                                                    str39 = str47;
                                                                                    arrayList = null;
                                                                                    j5 = j6;
                                                                                    i43 = 102;
                                                                                    str16 = str39;
                                                                                    str15 = "";
                                                                                    i20 = 0;
                                                                                    str52 = str38;
                                                                                    j = j5;
                                                                                    i43 = e.m8370();
                                                                                    if (w52Var4 == null) {
                                                                                    }
                                                                                    if (this.f11853) {
                                                                                    }
                                                                                    str30 = null;
                                                                                    if (TextUtils.isEmpty(str30)) {
                                                                                    }
                                                                                    String str63222222222222222 = str30;
                                                                                    d43.m4387(w52Var4);
                                                                                    lu luVar4222222222222222 = this.f11833;
                                                                                    int i48222222222222222 = this.f11825;
                                                                                    int i49222222222222222 = this.f11846;
                                                                                    str31 = this.f11827;
                                                                                    str32 = this.f11828;
                                                                                    str33 = this.f11823;
                                                                                    str34 = this.f11832;
                                                                                    i33 = i49222222222222222;
                                                                                    int i50222222222222222 = this.f11830;
                                                                                    i34 = atomicInteger.get();
                                                                                    sb7 = sb6.toString();
                                                                                    if (w52Var4 == null) {
                                                                                    }
                                                                                    m4429 = d43.m4429(str35, d43.m4459(this.f11845));
                                                                                    if (w52Var4 != null) {
                                                                                    }
                                                                                    long j8222222222222222 = j;
                                                                                    i35 = i50222222222222222;
                                                                                    str36 = str16;
                                                                                    i36 = i48222222222222222;
                                                                                    arrayList3 = arrayList;
                                                                                    luVar2 = luVar4222222222222222;
                                                                                    j4 = j8222222222222222;
                                                                                    str37 = str54;
                                                                                    str53 = str63222222222222222;
                                                                                    str19 = str36;
                                                                                    i23 = i35;
                                                                                    j2 = j4;
                                                                                    luVar = luVar2;
                                                                                    arrayList2 = arrayList3;
                                                                                    i24 = i36;
                                                                                    str20 = str31;
                                                                                    str21 = str32;
                                                                                    mo8317 = str37;
                                                                                    str22 = str33;
                                                                                    str24 = str34;
                                                                                    i25 = i33;
                                                                                    i27 = i34;
                                                                                    str25 = sb7;
                                                                                    str23 = str53;
                                                                                    i26 = i43;
                                                                                    luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                                                                    return;
                                                                                } catch (Throwable th22) {
                                                                                    th = th22;
                                                                                    w52Var4 = w52Var6;
                                                                                    str46 = str74;
                                                                                    str14 = str14;
                                                                                    arrayList = null;
                                                                                    str48 = str46;
                                                                                    i44 = 102;
                                                                                    i20 = 0;
                                                                                    str16 = str48;
                                                                                    str15 = "";
                                                                                    str52 = str38;
                                                                                    j = j6;
                                                                                    if (this.f11835) {
                                                                                    }
                                                                                    q80Var = null;
                                                                                    if (th instanceof SocketTimeoutException) {
                                                                                    }
                                                                                    if (this.f11853) {
                                                                                    }
                                                                                    str17 = null;
                                                                                    if (TextUtils.isEmpty(str17)) {
                                                                                    }
                                                                                    str18 = str17;
                                                                                    d43.m4387(w52Var4);
                                                                                    lu luVar52222222222222222222 = this.f11833;
                                                                                    int i522222222222222222222 = this.f11825;
                                                                                    int i532222222222222222222 = this.f11846;
                                                                                    String str682222222222222222222 = this.f11827;
                                                                                    String str692222222222222222222 = this.f11828;
                                                                                    String str702222222222222222222 = this.f11823;
                                                                                    String str712222222222222222222 = this.f11832;
                                                                                    int i542222222222222222222 = this.f11830;
                                                                                    int i552222222222222222222 = atomicInteger.get();
                                                                                    String sb122222222222222222222 = sb6.toString();
                                                                                    m4429 = d43.m4429(w52Var4 != null ? w52Var4.getAdditionalHeaders() : null, d43.m4459(this.f11845));
                                                                                    i23 = i542222222222222222222;
                                                                                    j2 = j;
                                                                                    i24 = i522222222222222222222;
                                                                                    arrayList2 = arrayList;
                                                                                    i25 = i532222222222222222222;
                                                                                    str19 = str16;
                                                                                    i26 = i22;
                                                                                    str20 = str682222222222222222222;
                                                                                    str21 = str692222222222222222222;
                                                                                    str22 = str702222222222222222222;
                                                                                    str23 = str18;
                                                                                    luVar = luVar52222222222222222222;
                                                                                    str24 = str712222222222222222222;
                                                                                    i27 = i552222222222222222222;
                                                                                    str25 = sb122222222222222222222;
                                                                                    mo8317 = w52Var4 != null ? w52Var4.mo8317() : null;
                                                                                    luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                                                                    return;
                                                                                }
                                                                            }
                                                                        } catch (q80 e19) {
                                                                            e = e19;
                                                                            w52Var4 = w52Var6;
                                                                            str47 = str74;
                                                                            str39 = str47;
                                                                            arrayList = null;
                                                                            j5 = j6;
                                                                            i43 = 102;
                                                                            str16 = str39;
                                                                            str15 = "";
                                                                            i20 = 0;
                                                                            str52 = str38;
                                                                            j = j5;
                                                                            i43 = e.m8370();
                                                                            if (w52Var4 == null) {
                                                                            }
                                                                            if (this.f11853) {
                                                                            }
                                                                            str30 = null;
                                                                            if (TextUtils.isEmpty(str30)) {
                                                                            }
                                                                            String str632222222222222222 = str30;
                                                                            d43.m4387(w52Var4);
                                                                            lu luVar42222222222222222 = this.f11833;
                                                                            int i482222222222222222 = this.f11825;
                                                                            int i492222222222222222 = this.f11846;
                                                                            str31 = this.f11827;
                                                                            str32 = this.f11828;
                                                                            str33 = this.f11823;
                                                                            str34 = this.f11832;
                                                                            i33 = i492222222222222222;
                                                                            int i502222222222222222 = this.f11830;
                                                                            i34 = atomicInteger.get();
                                                                            sb7 = sb6.toString();
                                                                            if (w52Var4 == null) {
                                                                            }
                                                                            m4429 = d43.m4429(str35, d43.m4459(this.f11845));
                                                                            if (w52Var4 != null) {
                                                                            }
                                                                            long j82222222222222222 = j;
                                                                            i35 = i502222222222222222;
                                                                            str36 = str16;
                                                                            i36 = i482222222222222222;
                                                                            arrayList3 = arrayList;
                                                                            luVar2 = luVar42222222222222222;
                                                                            j4 = j82222222222222222;
                                                                            str37 = str54;
                                                                            str53 = str632222222222222222;
                                                                            str19 = str36;
                                                                            i23 = i35;
                                                                            j2 = j4;
                                                                            luVar = luVar2;
                                                                            arrayList2 = arrayList3;
                                                                            i24 = i36;
                                                                            str20 = str31;
                                                                            str21 = str32;
                                                                            mo8317 = str37;
                                                                            str22 = str33;
                                                                            str24 = str34;
                                                                            i25 = i33;
                                                                            i27 = i34;
                                                                            str25 = sb7;
                                                                            str23 = str53;
                                                                            i26 = i43;
                                                                            luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                                                            return;
                                                                        } catch (Throwable th23) {
                                                                            th = th23;
                                                                            w52Var4 = w52Var6;
                                                                            str46 = str74;
                                                                            arrayList = null;
                                                                            str48 = str46;
                                                                            i44 = 102;
                                                                            i20 = 0;
                                                                            str16 = str48;
                                                                            str15 = "";
                                                                            str52 = str38;
                                                                            j = j6;
                                                                            if (this.f11835) {
                                                                            }
                                                                            q80Var = null;
                                                                            if (th instanceof SocketTimeoutException) {
                                                                            }
                                                                            if (this.f11853) {
                                                                            }
                                                                            str17 = null;
                                                                            if (TextUtils.isEmpty(str17)) {
                                                                            }
                                                                            str18 = str17;
                                                                            d43.m4387(w52Var4);
                                                                            lu luVar522222222222222222222 = this.f11833;
                                                                            int i5222222222222222222222 = this.f11825;
                                                                            int i5322222222222222222222 = this.f11846;
                                                                            String str6822222222222222222222 = this.f11827;
                                                                            String str6922222222222222222222 = this.f11828;
                                                                            String str7022222222222222222222 = this.f11823;
                                                                            String str7122222222222222222222 = this.f11832;
                                                                            int i5422222222222222222222 = this.f11830;
                                                                            int i5522222222222222222222 = atomicInteger.get();
                                                                            String sb1222222222222222222222 = sb6.toString();
                                                                            m4429 = d43.m4429(w52Var4 != null ? w52Var4.getAdditionalHeaders() : null, d43.m4459(this.f11845));
                                                                            i23 = i5422222222222222222222;
                                                                            j2 = j;
                                                                            i24 = i5222222222222222222222;
                                                                            arrayList2 = arrayList;
                                                                            i25 = i5322222222222222222222;
                                                                            str19 = str16;
                                                                            i26 = i22;
                                                                            str20 = str6822222222222222222222;
                                                                            str21 = str6922222222222222222222;
                                                                            str22 = str7022222222222222222222;
                                                                            str23 = str18;
                                                                            luVar = luVar522222222222222222222;
                                                                            str24 = str7122222222222222222222;
                                                                            i27 = i5522222222222222222222;
                                                                            str25 = sb1222222222222222222222;
                                                                            mo8317 = w52Var4 != null ? w52Var4.mo8317() : null;
                                                                            luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                                                            return;
                                                                        }
                                                                    }
                                                                    w52Var4 = w52Var6;
                                                                    str16 = str74;
                                                                    ArrayList arrayList5 = new ArrayList(1);
                                                                    arrayList5.add(m4560);
                                                                    arrayList = arrayList5;
                                                                    str49 = str16;
                                                                    i20 = 1;
                                                                    i43 = 103;
                                                                    str50 = str15;
                                                                    str52 = str38;
                                                                    str51 = str49;
                                                                    string = str50;
                                                                    j7 = j6;
                                                                }
                                                            } else if (upperCase.startsWith("<?XML") && (upperCase.contains("MEDIAPRESENTATIONDURATION") || upperCase.contains("<ADAPTATIONSET"))) {
                                                                d43.m4387(w52Var4);
                                                                xm mo80602 = d43.m4589(this.f11835).mo8060(w52Var4.request());
                                                                this.f11848.set(mo80602);
                                                                w52Var4 = mo80602.execute();
                                                                if (w52Var4.mo8329()) {
                                                                    str45 = "application/dash+xml";
                                                                    str38 = d43.m4536(d43.m4429(sb10, w52Var4.mo8325(), w52Var4.mo8315()), w52Var4.header("Content-Disposition"), str45, this.f11831);
                                                                    AtomicBoolean atomicBoolean42 = new AtomicBoolean();
                                                                    String str742 = str45;
                                                                    sb6 = sb11;
                                                                    m4560 = d43.m4560(true, w52Var4, this.f11827, str12, str41, this.f11847, this.f11841, str14, this.f11840, str40, m7904, d43.f4076, atomicBoolean2, this.f11835, atomicBoolean42, this.f11850, this.f11851, sb6, this.f11848, this.f11845);
                                                                    w52 w52Var62 = w52Var4;
                                                                    if (m4560 == null) {
                                                                    }
                                                                    w52Var4 = w52Var62;
                                                                    str16 = str742;
                                                                    ArrayList arrayList52 = new ArrayList(1);
                                                                    arrayList52.add(m4560);
                                                                    arrayList = arrayList52;
                                                                    str49 = str16;
                                                                    i20 = 1;
                                                                    i43 = 103;
                                                                    str50 = str15;
                                                                    str52 = str38;
                                                                    str51 = str49;
                                                                    string = str50;
                                                                    j7 = j6;
                                                                }
                                                            } else if (upperCase.startsWith("WEBVTT")) {
                                                                d43.m4387(w52Var4);
                                                                xm mo80603 = d43.m4589(this.f11835).mo8060(w52Var4.request());
                                                                this.f11848.set(mo80603);
                                                                w52Var4 = mo80603.execute();
                                                                if (w52Var4.mo8329()) {
                                                                    str45 = "text/vtt";
                                                                    str38 = d43.m4536(d43.m4429(sb10, w52Var4.mo8325(), w52Var4.mo8315()), w52Var4.header("Content-Disposition"), str45, this.f11831);
                                                                    AtomicBoolean atomicBoolean422 = new AtomicBoolean();
                                                                    String str7422 = str45;
                                                                    sb6 = sb11;
                                                                    m4560 = d43.m4560(true, w52Var4, this.f11827, str12, str41, this.f11847, this.f11841, str14, this.f11840, str40, m7904, d43.f4076, atomicBoolean2, this.f11835, atomicBoolean422, this.f11850, this.f11851, sb6, this.f11848, this.f11845);
                                                                    w52 w52Var622 = w52Var4;
                                                                    if (m4560 == null) {
                                                                    }
                                                                    w52Var4 = w52Var622;
                                                                    str16 = str7422;
                                                                    ArrayList arrayList522 = new ArrayList(1);
                                                                    arrayList522.add(m4560);
                                                                    arrayList = arrayList522;
                                                                    str49 = str16;
                                                                    i20 = 1;
                                                                    i43 = 103;
                                                                    str50 = str15;
                                                                    str52 = str38;
                                                                    str51 = str49;
                                                                    string = str50;
                                                                    j7 = j6;
                                                                }
                                                            } else if (upperCase.startsWith("[Script Info]".toUpperCase(Locale.ROOT))) {
                                                                d43.m4387(w52Var4);
                                                                xm mo80604 = d43.m4589(this.f11835).mo8060(w52Var4.request());
                                                                this.f11848.set(mo80604);
                                                                w52Var4 = mo80604.execute();
                                                                if (w52Var4.mo8329()) {
                                                                    str45 = str44;
                                                                    str38 = d43.m4536(d43.m4429(sb10, w52Var4.mo8325(), w52Var4.mo8315()), w52Var4.header("Content-Disposition"), str45, this.f11831);
                                                                    AtomicBoolean atomicBoolean4222 = new AtomicBoolean();
                                                                    String str74222 = str45;
                                                                    sb6 = sb11;
                                                                    m4560 = d43.m4560(true, w52Var4, this.f11827, str12, str41, this.f11847, this.f11841, str14, this.f11840, str40, m7904, d43.f4076, atomicBoolean2, this.f11835, atomicBoolean4222, this.f11850, this.f11851, sb6, this.f11848, this.f11845);
                                                                    w52 w52Var6222 = w52Var4;
                                                                    if (m4560 == null) {
                                                                    }
                                                                    w52Var4 = w52Var6222;
                                                                    str16 = str74222;
                                                                    ArrayList arrayList5222 = new ArrayList(1);
                                                                    arrayList5222.add(m4560);
                                                                    arrayList = arrayList5222;
                                                                    str49 = str16;
                                                                    i20 = 1;
                                                                    i43 = 103;
                                                                    str50 = str15;
                                                                    str52 = str38;
                                                                    str51 = str49;
                                                                    string = str50;
                                                                    j7 = j6;
                                                                }
                                                            }
                                                        }
                                                        str45 = str43;
                                                        str38 = d43.m4536(d43.m4429(sb10, w52Var4.mo8325(), w52Var4.mo8315()), w52Var4.header("Content-Disposition"), str45, this.f11831);
                                                        AtomicBoolean atomicBoolean42222 = new AtomicBoolean();
                                                        String str742222 = str45;
                                                        sb6 = sb11;
                                                        m4560 = d43.m4560(true, w52Var4, this.f11827, str12, str41, this.f11847, this.f11841, str14, this.f11840, str40, m7904, d43.f4076, atomicBoolean2, this.f11835, atomicBoolean42222, this.f11850, this.f11851, sb6, this.f11848, this.f11845);
                                                        w52 w52Var62222 = w52Var4;
                                                        if (m4560 == null) {
                                                        }
                                                        w52Var4 = w52Var62222;
                                                        str16 = str742222;
                                                        ArrayList arrayList52222 = new ArrayList(1);
                                                        arrayList52222.add(m4560);
                                                        arrayList = arrayList52222;
                                                        str49 = str16;
                                                        i20 = 1;
                                                        i43 = 103;
                                                        str50 = str15;
                                                        str52 = str38;
                                                        str51 = str49;
                                                        string = str50;
                                                        j7 = j6;
                                                    }
                                                } catch (q80 e20) {
                                                    e = e20;
                                                    str39 = str43;
                                                    j6 = m4484;
                                                    sb6 = sb11;
                                                    str38 = "";
                                                    arrayList = null;
                                                    j5 = j6;
                                                    i43 = 102;
                                                    str16 = str39;
                                                    str15 = "";
                                                    i20 = 0;
                                                    str52 = str38;
                                                    j = j5;
                                                    i43 = e.m8370();
                                                    if (w52Var4 == null) {
                                                    }
                                                    if (this.f11853) {
                                                    }
                                                    str30 = null;
                                                    if (TextUtils.isEmpty(str30)) {
                                                    }
                                                    String str6322222222222222222 = str30;
                                                    d43.m4387(w52Var4);
                                                    lu luVar422222222222222222 = this.f11833;
                                                    int i4822222222222222222 = this.f11825;
                                                    int i4922222222222222222 = this.f11846;
                                                    str31 = this.f11827;
                                                    str32 = this.f11828;
                                                    str33 = this.f11823;
                                                    str34 = this.f11832;
                                                    i33 = i4922222222222222222;
                                                    int i5022222222222222222 = this.f11830;
                                                    i34 = atomicInteger.get();
                                                    sb7 = sb6.toString();
                                                    if (w52Var4 == null) {
                                                    }
                                                    m4429 = d43.m4429(str35, d43.m4459(this.f11845));
                                                    if (w52Var4 != null) {
                                                    }
                                                    long j822222222222222222 = j;
                                                    i35 = i5022222222222222222;
                                                    str36 = str16;
                                                    i36 = i4822222222222222222;
                                                    arrayList3 = arrayList;
                                                    luVar2 = luVar422222222222222222;
                                                    j4 = j822222222222222222;
                                                    str37 = str54;
                                                    str53 = str6322222222222222222;
                                                    str19 = str36;
                                                    i23 = i35;
                                                    j2 = j4;
                                                    luVar = luVar2;
                                                    arrayList2 = arrayList3;
                                                    i24 = i36;
                                                    str20 = str31;
                                                    str21 = str32;
                                                    mo8317 = str37;
                                                    str22 = str33;
                                                    str24 = str34;
                                                    i25 = i33;
                                                    i27 = i34;
                                                    str25 = sb7;
                                                    str23 = str53;
                                                    i26 = i43;
                                                    luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                                    return;
                                                } catch (Throwable th24) {
                                                    th = th24;
                                                    str27 = str43;
                                                    j6 = m4484;
                                                    sb6 = sb11;
                                                    j3 = j6;
                                                    i44 = 102;
                                                    str16 = str27;
                                                    j = j3;
                                                    str15 = "";
                                                    arrayList = null;
                                                    i20 = 0;
                                                    if (this.f11835) {
                                                    }
                                                    q80Var = null;
                                                    if (th instanceof SocketTimeoutException) {
                                                    }
                                                    if (this.f11853) {
                                                    }
                                                    str17 = null;
                                                    if (TextUtils.isEmpty(str17)) {
                                                    }
                                                    str18 = str17;
                                                    d43.m4387(w52Var4);
                                                    lu luVar5222222222222222222222 = this.f11833;
                                                    int i52222222222222222222222 = this.f11825;
                                                    int i53222222222222222222222 = this.f11846;
                                                    String str68222222222222222222222 = this.f11827;
                                                    String str69222222222222222222222 = this.f11828;
                                                    String str70222222222222222222222 = this.f11823;
                                                    String str71222222222222222222222 = this.f11832;
                                                    int i54222222222222222222222 = this.f11830;
                                                    int i55222222222222222222222 = atomicInteger.get();
                                                    String sb12222222222222222222222 = sb6.toString();
                                                    m4429 = d43.m4429(w52Var4 != null ? w52Var4.getAdditionalHeaders() : null, d43.m4459(this.f11845));
                                                    i23 = i54222222222222222222222;
                                                    j2 = j;
                                                    i24 = i52222222222222222222222;
                                                    arrayList2 = arrayList;
                                                    i25 = i53222222222222222222222;
                                                    str19 = str16;
                                                    i26 = i22;
                                                    str20 = str68222222222222222222222;
                                                    str21 = str69222222222222222222222;
                                                    str22 = str70222222222222222222222;
                                                    str23 = str18;
                                                    luVar = luVar5222222222222222222222;
                                                    str24 = str71222222222222222222222;
                                                    i27 = i55222222222222222222222;
                                                    str25 = sb12222222222222222222222;
                                                    mo8317 = w52Var4 != null ? w52Var4.mo8317() : null;
                                                    luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                                    return;
                                                }
                                            }
                                            if (!d43.m4382(upperCase.replaceAll("< +", "<"), "<!DOCTYPE html>", "<html", "<head", "<body")) {
                                            }
                                            str45 = str43;
                                            str38 = d43.m4536(d43.m4429(sb10, w52Var4.mo8325(), w52Var4.mo8315()), w52Var4.header("Content-Disposition"), str45, this.f11831);
                                            AtomicBoolean atomicBoolean422222 = new AtomicBoolean();
                                            String str7422222 = str45;
                                            sb6 = sb11;
                                            m4560 = d43.m4560(true, w52Var4, this.f11827, str12, str41, this.f11847, this.f11841, str14, this.f11840, str40, m7904, d43.f4076, atomicBoolean2, this.f11835, atomicBoolean422222, this.f11850, this.f11851, sb6, this.f11848, this.f11845);
                                            w52 w52Var622222 = w52Var4;
                                            if (m4560 == null) {
                                            }
                                            w52Var4 = w52Var622222;
                                            str16 = str7422222;
                                            ArrayList arrayList522222 = new ArrayList(1);
                                            arrayList522222.add(m4560);
                                            arrayList = arrayList522222;
                                            str49 = str16;
                                            i20 = 1;
                                            i43 = 103;
                                            str50 = str15;
                                            str52 = str38;
                                            str51 = str49;
                                            string = str50;
                                            j7 = j6;
                                        } catch (q80 e21) {
                                            e = e21;
                                            str39 = str43;
                                            sb6 = sb11;
                                            str38 = "";
                                            arrayList = null;
                                            j5 = j6;
                                            i43 = 102;
                                            str16 = str39;
                                            str15 = "";
                                            i20 = 0;
                                            str52 = str38;
                                            j = j5;
                                            i43 = e.m8370();
                                            if (w52Var4 == null) {
                                            }
                                            if (this.f11853) {
                                            }
                                            str30 = null;
                                            if (TextUtils.isEmpty(str30)) {
                                            }
                                            String str63222222222222222222 = str30;
                                            d43.m4387(w52Var4);
                                            lu luVar4222222222222222222 = this.f11833;
                                            int i48222222222222222222 = this.f11825;
                                            int i49222222222222222222 = this.f11846;
                                            str31 = this.f11827;
                                            str32 = this.f11828;
                                            str33 = this.f11823;
                                            str34 = this.f11832;
                                            i33 = i49222222222222222222;
                                            int i50222222222222222222 = this.f11830;
                                            i34 = atomicInteger.get();
                                            sb7 = sb6.toString();
                                            if (w52Var4 == null) {
                                            }
                                            m4429 = d43.m4429(str35, d43.m4459(this.f11845));
                                            if (w52Var4 != null) {
                                            }
                                            long j8222222222222222222 = j;
                                            i35 = i50222222222222222222;
                                            str36 = str16;
                                            i36 = i48222222222222222222;
                                            arrayList3 = arrayList;
                                            luVar2 = luVar4222222222222222222;
                                            j4 = j8222222222222222222;
                                            str37 = str54;
                                            str53 = str63222222222222222222;
                                            str19 = str36;
                                            i23 = i35;
                                            j2 = j4;
                                            luVar = luVar2;
                                            arrayList2 = arrayList3;
                                            i24 = i36;
                                            str20 = str31;
                                            str21 = str32;
                                            mo8317 = str37;
                                            str22 = str33;
                                            str24 = str34;
                                            i25 = i33;
                                            i27 = i34;
                                            str25 = sb7;
                                            str23 = str53;
                                            i26 = i43;
                                            luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                            return;
                                        } catch (Throwable th25) {
                                            th = th25;
                                            str27 = str43;
                                            sb6 = sb11;
                                            j3 = j6;
                                            i44 = 102;
                                            str16 = str27;
                                            j = j3;
                                            str15 = "";
                                            arrayList = null;
                                            i20 = 0;
                                            if (this.f11835) {
                                            }
                                            q80Var = null;
                                            if (th instanceof SocketTimeoutException) {
                                            }
                                            if (this.f11853) {
                                            }
                                            str17 = null;
                                            if (TextUtils.isEmpty(str17)) {
                                            }
                                            str18 = str17;
                                            d43.m4387(w52Var4);
                                            lu luVar52222222222222222222222 = this.f11833;
                                            int i522222222222222222222222 = this.f11825;
                                            int i532222222222222222222222 = this.f11846;
                                            String str682222222222222222222222 = this.f11827;
                                            String str692222222222222222222222 = this.f11828;
                                            String str702222222222222222222222 = this.f11823;
                                            String str712222222222222222222222 = this.f11832;
                                            int i542222222222222222222222 = this.f11830;
                                            int i552222222222222222222222 = atomicInteger.get();
                                            String sb122222222222222222222222 = sb6.toString();
                                            m4429 = d43.m4429(w52Var4 != null ? w52Var4.getAdditionalHeaders() : null, d43.m4459(this.f11845));
                                            i23 = i542222222222222222222222;
                                            j2 = j;
                                            i24 = i522222222222222222222222;
                                            arrayList2 = arrayList;
                                            i25 = i532222222222222222222222;
                                            str19 = str16;
                                            i26 = i22;
                                            str20 = str682222222222222222222222;
                                            str21 = str692222222222222222222222;
                                            str22 = str702222222222222222222222;
                                            str23 = str18;
                                            luVar = luVar52222222222222222222222;
                                            str24 = str712222222222222222222222;
                                            i27 = i552222222222222222222222;
                                            str25 = sb122222222222222222222222;
                                            mo8317 = w52Var4 != null ? w52Var4.mo8317() : null;
                                            luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                            return;
                                        }
                                        str15 = "Connected";
                                        upperCase = d43.m4429(d43.m4624(w52Var4, 256L, true)).toUpperCase(Locale.ROOT);
                                        str44 = "application/x-ass";
                                        j6 = m4484;
                                    }
                                } catch (q80 e22) {
                                    e = e22;
                                    str43 = m4471;
                                } catch (Throwable th26) {
                                    th = th26;
                                    str43 = m4471;
                                }
                            }
                            str43 = m4471;
                            sb10 = sb9;
                            str15 = "Connected";
                            str44 = "application/x-ass";
                            j6 = m4484;
                            str45 = str43;
                            str38 = d43.m4536(d43.m4429(sb10, w52Var4.mo8325(), w52Var4.mo8315()), w52Var4.header("Content-Disposition"), str45, this.f11831);
                            AtomicBoolean atomicBoolean4222222 = new AtomicBoolean();
                            String str74222222 = str45;
                            sb6 = sb11;
                            m4560 = d43.m4560(true, w52Var4, this.f11827, str12, str41, this.f11847, this.f11841, str14, this.f11840, str40, m7904, d43.f4076, atomicBoolean2, this.f11835, atomicBoolean4222222, this.f11850, this.f11851, sb6, this.f11848, this.f11845);
                            w52 w52Var6222222 = w52Var4;
                            if (m4560 == null) {
                            }
                            w52Var4 = w52Var6222222;
                            str16 = str74222222;
                            ArrayList arrayList5222222 = new ArrayList(1);
                            arrayList5222222.add(m4560);
                            arrayList = arrayList5222222;
                            str49 = str16;
                            i20 = 1;
                            i43 = 103;
                            str50 = str15;
                            str52 = str38;
                            str51 = str49;
                            string = str50;
                            j7 = j6;
                        } else {
                            try {
                                string = w52Var4.mo8313() + " - " + w52Var4.message();
                                sb6 = sb11;
                                str51 = "";
                                arrayList = null;
                                j7 = 0;
                                i20 = 0;
                                z4 = false;
                            } catch (q80 e23) {
                                e = e23;
                                sb6 = sb11;
                                str39 = "";
                                str38 = str39;
                                arrayList = null;
                                j5 = 0;
                                z4 = false;
                                str16 = str39;
                                str15 = "";
                                i20 = 0;
                                str52 = str38;
                                j = j5;
                                i43 = e.m8370();
                                if (w52Var4 == null) {
                                }
                                if (this.f11853) {
                                }
                                str30 = null;
                                if (TextUtils.isEmpty(str30)) {
                                }
                                String str632222222222222222222 = str30;
                                d43.m4387(w52Var4);
                                lu luVar42222222222222222222 = this.f11833;
                                int i482222222222222222222 = this.f11825;
                                int i492222222222222222222 = this.f11846;
                                str31 = this.f11827;
                                str32 = this.f11828;
                                str33 = this.f11823;
                                str34 = this.f11832;
                                i33 = i492222222222222222222;
                                int i502222222222222222222 = this.f11830;
                                i34 = atomicInteger.get();
                                sb7 = sb6.toString();
                                if (w52Var4 == null) {
                                }
                                m4429 = d43.m4429(str35, d43.m4459(this.f11845));
                                if (w52Var4 != null) {
                                }
                                long j82222222222222222222 = j;
                                i35 = i502222222222222222222;
                                str36 = str16;
                                i36 = i482222222222222222222;
                                arrayList3 = arrayList;
                                luVar2 = luVar42222222222222222222;
                                j4 = j82222222222222222222;
                                str37 = str54;
                                str53 = str632222222222222222222;
                                str19 = str36;
                                i23 = i35;
                                j2 = j4;
                                luVar = luVar2;
                                arrayList2 = arrayList3;
                                i24 = i36;
                                str20 = str31;
                                str21 = str32;
                                mo8317 = str37;
                                str22 = str33;
                                str24 = str34;
                                i25 = i33;
                                i27 = i34;
                                str25 = sb7;
                                str23 = str53;
                                i26 = i43;
                                luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                return;
                            } catch (Throwable th27) {
                                th = th27;
                                sb6 = sb11;
                                str13 = str14;
                                i47 = 109;
                                str27 = "";
                                str14 = str13;
                                i44 = i47;
                                j3 = 0;
                                z4 = false;
                                str16 = str27;
                                j = j3;
                                str15 = "";
                                arrayList = null;
                                i20 = 0;
                                if (this.f11835) {
                                }
                                q80Var = null;
                                if (th instanceof SocketTimeoutException) {
                                }
                                if (this.f11853) {
                                }
                                str17 = null;
                                if (TextUtils.isEmpty(str17)) {
                                }
                                str18 = str17;
                                d43.m4387(w52Var4);
                                lu luVar522222222222222222222222 = this.f11833;
                                int i5222222222222222222222222 = this.f11825;
                                int i5322222222222222222222222 = this.f11846;
                                String str6822222222222222222222222 = this.f11827;
                                String str6922222222222222222222222 = this.f11828;
                                String str7022222222222222222222222 = this.f11823;
                                String str7122222222222222222222222 = this.f11832;
                                int i5422222222222222222222222 = this.f11830;
                                int i5522222222222222222222222 = atomicInteger.get();
                                String sb1222222222222222222222222 = sb6.toString();
                                m4429 = d43.m4429(w52Var4 != null ? w52Var4.getAdditionalHeaders() : null, d43.m4459(this.f11845));
                                i23 = i5422222222222222222222222;
                                j2 = j;
                                i24 = i5222222222222222222222222;
                                arrayList2 = arrayList;
                                i25 = i5322222222222222222222222;
                                str19 = str16;
                                i26 = i22;
                                str20 = str6822222222222222222222222;
                                str21 = str6922222222222222222222222;
                                str22 = str7022222222222222222222222;
                                str23 = str18;
                                luVar = luVar522222222222222222222222;
                                str24 = str7122222222222222222222222;
                                i27 = i5522222222222222222222222;
                                str25 = sb1222222222222222222222222;
                                mo8317 = w52Var4 != null ? w52Var4.mo8317() : null;
                                luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                                return;
                            }
                        }
                        if (this.f11853 && str51.contains("text/html")) {
                            try {
                                str53 = w52Var4.mo8324(-1);
                                if (TextUtils.isEmpty(str53)) {
                                    str53 = d43.m4621(w52Var4, false, false);
                                }
                            } catch (Throwable unused14) {
                            }
                        }
                        if (TextUtils.isEmpty(str53) && ((w52Var4.mo8313() == 200 || w52Var4.mo8313() == 206) && j7 == 16)) {
                            mo83163 = w52Var4.mo8316();
                            byteArrayOutputStream3 = new ByteArrayOutputStream();
                            i39 = 64;
                            bArr3 = new byte[64];
                            i40 = 0;
                            while (true) {
                                read3 = mo83163.read(bArr3, i40, i39);
                                if (read3 != -1) {
                                    i41 = 16;
                                    break;
                                }
                                byteArrayOutputStream3.write(bArr3, i40, read3);
                                i41 = 16;
                                if (byteArrayOutputStream3.size() > 16) {
                                    byteArrayOutputStream3.reset();
                                    break;
                                } else {
                                    i39 = 64;
                                    i40 = 0;
                                }
                            }
                            if (byteArrayOutputStream3.size() == i41) {
                                this.f11833.onPotentialM3u8AesKey(this.f11846, this.f11827, this.f11828, this.f11823, Base64.encodeToString(byteArrayOutputStream3.toByteArray(), 2));
                            }
                        }
                        d43.m4387(w52Var4);
                        lu luVar6 = this.f11833;
                        int i57 = this.f11825;
                        int i58 = this.f11846;
                        str31 = this.f11827;
                        str32 = this.f11828;
                        str33 = this.f11823;
                        str34 = this.f11832;
                        String str75 = str51;
                        int i59 = this.f11830;
                        int i60 = atomicInteger.get();
                        String sb14 = sb6.toString();
                        m4429 = d43.m4429(w52Var4.getAdditionalHeaders(), d43.m4459(this.f11845));
                        str37 = w52Var4.mo8317();
                        sb7 = sb14;
                        i34 = i60;
                        i33 = i58;
                        i36 = i57;
                        arrayList3 = arrayList;
                        luVar2 = luVar6;
                        j4 = j7;
                        i35 = i59;
                        str36 = str75;
                        str19 = str36;
                        i23 = i35;
                        j2 = j4;
                        luVar = luVar2;
                        arrayList2 = arrayList3;
                        i24 = i36;
                        str20 = str31;
                        str21 = str32;
                        mo8317 = str37;
                        str22 = str33;
                        str24 = str34;
                        i25 = i33;
                        i27 = i34;
                        str25 = sb7;
                        str23 = str53;
                        i26 = i43;
                        luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                        return;
                    }
                }
                int m45952 = d43.m4595(500, i37);
                for (int i61 = 0; i61 < m45952; i61++) {
                    if (isCanceled()) {
                        throw new q80(107, m8251().getString(com.turbr00t.idm.R.string.connection_canceled));
                    }
                    if (m8252()) {
                        throw new q80(106, m8251().getString(com.turbr00t.idm.R.string.connection_paused));
                    }
                    try {
                        Thread.sleep(10L);
                    } catch (Throwable unused15) {
                    }
                }
                sb8.setLength(0);
                atomicInteger2.set(0);
                atomicBoolean.set(false);
                w52 w52Var7 = w52Var4;
                atomicInteger = atomicInteger2;
                StringBuilder sb15 = sb8;
                atomicBoolean2 = atomicBoolean;
                w52 m4590 = d43.m4590(sb15, this.f11827, this.f11835, str12, str41, this.f11847, this.f11841, str13, this.f11840, str40, m7904, "bytes=0-", d43.f4076, true, atomicBoolean2, atomicInteger, this.f11848, this.f11845);
                sb9 = sb15;
                str42 = str13;
                w52Var4 = m4590;
                str14 = w52Var4.mo8308(str42);
                if (sb9.length() > 0) {
                }
                if (atomicBoolean2.get()) {
                }
                if (w52Var4.mo8313() != 200) {
                }
                if (w52Var4.mo8313() != 206) {
                }
                long m44842 = d43.m4484(w52Var4, z6);
                z4 = z6;
                String m442922 = d43.m4429(sb9, w52Var4.mo8325(), w52Var4.mo8315());
                downloadInfo2 = this.f11829;
                if (downloadInfo2 == null) {
                }
                m4471 = d43.m4471(m442922, w52Var4, m44842, type);
                String str732 = "text/vtt";
                if (m4471 != null) {
                }
                str43 = m4471;
                sb10 = sb9;
                str15 = "Connected";
                str44 = "application/x-ass";
                j6 = m44842;
                str45 = str43;
                str38 = d43.m4536(d43.m4429(sb10, w52Var4.mo8325(), w52Var4.mo8315()), w52Var4.header("Content-Disposition"), str45, this.f11831);
                AtomicBoolean atomicBoolean42222222 = new AtomicBoolean();
                String str742222222 = str45;
                sb6 = sb11;
                m4560 = d43.m4560(true, w52Var4, this.f11827, str12, str41, this.f11847, this.f11841, str14, this.f11840, str40, m7904, d43.f4076, atomicBoolean2, this.f11835, atomicBoolean42222222, this.f11850, this.f11851, sb6, this.f11848, this.f11845);
                w52 w52Var62222222 = w52Var4;
                if (m4560 == null) {
                }
                w52Var4 = w52Var62222222;
                str16 = str742222222;
                ArrayList arrayList52222222 = new ArrayList(1);
                arrayList52222222.add(m4560);
                arrayList = arrayList52222222;
                str49 = str16;
                i20 = 1;
                i43 = 103;
                str50 = str15;
                str52 = str38;
                str51 = str49;
                string = str50;
                j7 = j6;
                if (this.f11853) {
                    str53 = w52Var4.mo8324(-1);
                    if (TextUtils.isEmpty(str53)) {
                    }
                }
                if (TextUtils.isEmpty(str53)) {
                    mo83163 = w52Var4.mo8316();
                    byteArrayOutputStream3 = new ByteArrayOutputStream();
                    i39 = 64;
                    bArr3 = new byte[64];
                    i40 = 0;
                    while (true) {
                        read3 = mo83163.read(bArr3, i40, i39);
                        if (read3 != -1) {
                        }
                        i39 = 64;
                        i40 = 0;
                    }
                    if (byteArrayOutputStream3.size() == i41) {
                    }
                }
                d43.m4387(w52Var4);
                lu luVar62 = this.f11833;
                int i572 = this.f11825;
                int i582 = this.f11846;
                str31 = this.f11827;
                str32 = this.f11828;
                str33 = this.f11823;
                str34 = this.f11832;
                String str752 = str51;
                int i592 = this.f11830;
                int i602 = atomicInteger.get();
                String sb142 = sb6.toString();
                m4429 = d43.m4429(w52Var4.getAdditionalHeaders(), d43.m4459(this.f11845));
                str37 = w52Var4.mo8317();
                sb7 = sb142;
                i34 = i602;
                i33 = i582;
                i36 = i572;
                arrayList3 = arrayList;
                luVar2 = luVar62;
                j4 = j7;
                i35 = i592;
                str36 = str752;
                str19 = str36;
                i23 = i35;
                j2 = j4;
                luVar = luVar2;
                arrayList2 = arrayList3;
                i24 = i36;
                str20 = str31;
                str21 = str32;
                mo8317 = str37;
                str22 = str33;
                str24 = str34;
                i25 = i33;
                i27 = i34;
                str25 = sb7;
                str23 = str53;
                i26 = i43;
                luVar.onResponse(str23, i24, i25, i26, string, str20, null, str14, str52, str19, j2, z4, str21, str22, arrayList2, str12, false, str24, i23, i20, i27, str25, false, m4429, mo8317);
                return;
            }
            int i62 = 106;
            int i63 = 107;
            try {
                if (!d43.m4749(this.f11842)) {
                    new lx0(this.f11842).m7027();
                }
            } catch (Throwable unused16) {
            }
            if (!this.f11843) {
                if (this.f11833.isLowBattery(m8251())) {
                    throw new q80(148, m8251().getString(com.turbr00t.idm.R.string.download_stopped_battery_level_below_x, Integer.valueOf(d43.m4567(m8251()).f11160)));
                }
                if (this.f11833.isDataUsageExceededLimitInCurrentSession()) {
                    throw new q80(162, m8251().getString(com.turbr00t.idm.R.string.data_usage_exceeded_current_session_disable_limit_reset_session_or_increase_limit));
                }
                if (this.f11836) {
                    if (!d43.m4288(m8251())) {
                        throw new q80(128, m8251().getString(com.turbr00t.idm.R.string.wifi_not_connected));
                    }
                } else if (!d43.m4660(m8251())) {
                    throw new q80(129, m8251().getString(com.turbr00t.idm.R.string.no_network_connection));
                }
                DownloadInfo downloadInfo3 = this.f11829;
                if (downloadInfo3 != null && downloadInfo3.isMpd() && !TextUtils.isEmpty(this.f11829.getName()) && t80.m9252().m9257().m7421(this.f11829.getUUID())) {
                    if (t80.m9252().m9257().m7417(this.f11829.getDir(), this.f11829.getName(), this.f11829.getUUID(), this.f11829.hasFlag(1))) {
                        DownloadInfo downloadInfo4 = this.f11829;
                        m8251();
                        downloadInfo4.setName(d43.m4506(this.f11829, false));
                    }
                    this.f11833.onConnected(this.f11829.getUri(), this.f11829.getAudioUri(), this.f11829.getUserAgent(), System.currentTimeMillis() - this.f11838, this.f11829.getLength(), this.f11829.isAcceptRanges(), this.f11829.getName(), this.f11829.getType(), this.f11829.getContentType(), this.f11829.getContentEncoding(), null, true, null, this.f11829.getUseReferer(), this.f11829.getCookies(), this.f11829.getLinkType(), this.f11829.getSpecialType(), null, this.f11829.isConversionNeeded(), this.f11829.getRuntime(), false, this.f11829.isM3u8EncryptedStream(), this.f11829.isSplitFileType(), this.f11829.getTotalPartsCount(), this.f11829.getIdentifier(), this.f11829.getAdditionalHeaders(), this.f11829.isM3u8DecryptionKeyRequired(), this.f11829.getInitialUrl(), null);
                    return;
                }
                DownloadInfo downloadInfo5 = this.f11829;
                if (downloadInfo5 != null && downloadInfo5.isM3u8() && this.f11829.isM3u8DecryptionKeyRequired() && !t80.m9252().m9257().m7420(this.f11829.getUUID())) {
                    throw new q80(163, m8251().getString(com.turbr00t.idm.R.string.decryption_key_required_16_byte_base64_format));
                }
            }
            if (!this.f11843 && !d43.m4749(this.f11842)) {
                m72 m72Var = new m72() { // from class: i.mu
                    @Override // i.m72
                    public final void run() {
                        pu puVar = pu.this;
                        lx0 lx0Var = new lx0(puVar.f11842);
                        if (!lx0Var.m7014()) {
                            lx0Var.m7027();
                        }
                        if (!lx0Var.m7014()) {
                            throw new q80(R.styleable.AppCompatTheme_windowFixedHeightMajor, puVar.m8251().getString(com.turbr00t.idm.R.string.err_location_not_found));
                        }
                        if (!lx0Var.m7005()) {
                            throw new q80(R.styleable.AppCompatTheme_windowActionModeOverlay, puVar.m8251().getString(com.turbr00t.idm.R.string.write_permission_denied));
                        }
                    }
                };
                try {
                    m72Var.run();
                } catch (Throwable unused17) {
                    try {
                        SystemClock.sleep(1000L);
                        m72Var.run();
                    } catch (q80 e24) {
                        throw e24;
                    }
                }
            }
            if (d43.m4365() && !this.f11843 && this.f11829 != null && !TextUtils.isEmpty(this.f11827)) {
                lx0 lx0Var = (this.f11827.startsWith("content:") || this.f11827.startsWith("file:") || this.f11827.startsWith("/")) ? new lx0(this.f11827) : null;
                if (lx0Var == null || !lx0Var.m7014() || !lx0Var.m7024()) {
                    Uri parse2 = Uri.parse(this.f11827);
                    if (parse2 != null && parse2.getScheme() != null && parse2.getScheme().equalsIgnoreCase("magnet")) {
                        error_code error_codeVar2 = new error_code();
                        add_torrent_params.parse_magnet_uri(this.f11827, error_codeVar2);
                    }
                }
                this.f11833.onConnectTorrent(this.f11829.getUUID());
                return;
            }
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    DownloadInfo downloadInfo6 = this.f11829;
                                    if (downloadInfo6 != null) {
                                        try {
                                            if (downloadInfo6.isAudioVideo()) {
                                                m8259(m7904);
                                                HashMap hashMap = d43.O;
                                                return;
                                            }
                                        } catch (ConnectException e25) {
                                            e = e25;
                                            i12 = com.turbr00t.idm.R.string.connection_paused;
                                            i13 = com.turbr00t.idm.R.string.connection_canceled;
                                            i14 = com.turbr00t.idm.R.string.unable_connect_host;
                                            w52Var = null;
                                            i15 = com.turbr00t.idm.R.string.unable_connect_host_proxy;
                                            if (!this.f11855) {
                                                throw d43.m4548(m8251(), this.f11835 ? d43.m4596() : null, e, m8251().getString(i14), m8251().getString(i15));
                                            }
                                            if (isCanceled()) {
                                                throw new q80(i63, m8251().getString(i13));
                                            }
                                            if (m8252()) {
                                                throw new q80(i62, m8251().getString(i12));
                                            }
                                            d43.m4387(w52Var);
                                            return;
                                        } catch (IOException e26) {
                                            e = e26;
                                            i8 = com.turbr00t.idm.R.string.connection_paused;
                                            i9 = com.turbr00t.idm.R.string.connection_canceled;
                                            i10 = com.turbr00t.idm.R.string.unable_connect_host;
                                            w52Var = null;
                                            i11 = com.turbr00t.idm.R.string.unable_connect_host_proxy;
                                            if (!this.f11855) {
                                                throw d43.m4548(m8251(), this.f11835 ? d43.m4596() : null, e, m8251().getString(i10), m8251().getString(i11));
                                            }
                                            if (isCanceled()) {
                                                throw new q80(i63, m8251().getString(i9));
                                            }
                                            if (m8252()) {
                                                throw new q80(i62, m8251().getString(i8));
                                            }
                                            d43.m4387(w52Var);
                                            return;
                                        }
                                    }
                                    try {
                                        DownloadInfo downloadInfo7 = this.f11829;
                                        String cookies = downloadInfo7 != null ? downloadInfo7.getCookies() : this.f11844;
                                        if (d43.m4749(cookies)) {
                                            try {
                                                cookies = d43.m4480(this.f11827);
                                            } catch (Throwable unused18) {
                                            }
                                        }
                                        String str76 = cookies;
                                        String m44552 = d43.m4455(this.f11847, this.f11841);
                                        boolean m4750 = d43.m4750(this.f11827, this.f11828, this.f11823);
                                        va3 m4574 = m4750 ? va3.NONE : d43.m4574(this.f11827);
                                        String str77 = this.f11839;
                                        va3 va3Var3 = va3.NONE;
                                        if (m4574 != va3Var3) {
                                            str77 = d43.m4525(m8251());
                                        } else if (d43.m4749(str77)) {
                                            try {
                                                if (!d43.m4270(this.f11827)) {
                                                    str77 = (!d43.m4725(m8251()) || m4750) ? d43.m4573(m8251()) : d43.m4525(m8251());
                                                }
                                            } catch (SocketTimeoutException unused19) {
                                                i17 = com.turbr00t.idm.R.string.connection_canceled;
                                                i16 = com.turbr00t.idm.R.string.connection_paused;
                                                i62 = 106;
                                                i63 = 107;
                                                if (!this.f11855) {
                                                    throw new q80(174, m8251().getString(com.turbr00t.idm.R.string.connection_timeout));
                                                }
                                                if (isCanceled()) {
                                                    throw new q80(i63, m8251().getString(i17));
                                                }
                                                if (m8252()) {
                                                    throw new q80(i62, m8251().getString(i16));
                                                }
                                                d43.m4387(w52Var5);
                                                return;
                                            }
                                        }
                                        String str78 = str77;
                                        if (m4574 != va3Var3) {
                                            str52 = "https://mega.nz/";
                                        } else if (this.f11824 != 13) {
                                            str52 = !d43.m4749(this.f11828) ? this.f11828 : !d43.m4749(this.f11823) ? this.f11823 : this.f11827;
                                        }
                                        String str79 = str52;
                                        StringBuilder sb16 = new StringBuilder();
                                        AtomicBoolean atomicBoolean5 = new AtomicBoolean(false);
                                        DownloadInfo downloadInfo8 = this.f11829;
                                        AtomicInteger atomicInteger4 = new AtomicInteger(downloadInfo8 != null ? downloadInfo8.getSpecialType() : 0);
                                        String str80 = this.f11827;
                                        boolean z7 = this.f11835;
                                        String str81 = this.f11847;
                                        String str82 = this.f11841;
                                        String str83 = this.f11840;
                                        int i64 = d43.f4076;
                                        AtomicReference atomicReference = this.f11848;
                                        Map map = this.f11845;
                                        w52Var = d43.m4590(sb16, str80, z7, str76, m44552, str81, str82, str78, str83, str79, m7904, "bytes=0-", i64, true, atomicBoolean5, atomicInteger4, atomicReference, map);
                                        AtomicInteger atomicInteger5 = atomicInteger4;
                                        try {
                                            DownloadInfo downloadInfo9 = this.f11829;
                                            String additionalFields = downloadInfo9 != null ? downloadInfo9.getAdditionalFields() : null;
                                            String m44294 = d43.m4429(sb16, w52Var.mo8325(), w52Var.mo8315());
                                            long m44843 = d43.m4484(w52Var, w52Var.mo8313() == 206);
                                            DownloadInfo downloadInfo10 = this.f11829;
                                            String m44712 = d43.m4471(m44294, w52Var, m44843, downloadInfo10 != null ? downloadInfo10.getType() : 0);
                                            try {
                                                try {
                                                    if (m4574 != va3Var3) {
                                                        if (!w52Var.mo8329() || m44712.contains("text/html")) {
                                                            if (m4574 != va3.MEGA_FOLDER) {
                                                                ck1 m4579 = d43.m4579(m8251(), m4574 == va3.MEGA ? d43.m4429(this.f11828, this.f11823) : this.f11827, this.f11835, this.f11848);
                                                                if (m4579 != null) {
                                                                    sb16.setLength(0);
                                                                    this.f11827 = m4579.m4008();
                                                                    sb2 = new StringBuilder(m4579.f3767);
                                                                    str5 = d43.m4354(m4579.m4011());
                                                                    va3Var2 = m4574;
                                                                    String m4459 = d43.m4459(d43.m4576("key", "iv", m4579.m4009(), m4579.m4012()));
                                                                    DownloadInfo downloadInfo11 = this.f11829;
                                                                    if (downloadInfo11 != null) {
                                                                        downloadInfo11.setUri(this.f11827);
                                                                        this.f11829.setReferer(m4579.f3767);
                                                                        boolean isEmpty = TextUtils.isEmpty(this.f11829.getName());
                                                                        DownloadInfo downloadInfo12 = this.f11829;
                                                                        if (isEmpty) {
                                                                            downloadInfo12.setName(str5);
                                                                        } else {
                                                                            if (!downloadInfo12.getName().contains(".")) {
                                                                                String m4542 = d43.m4542(str5, false);
                                                                                if (!TextUtils.isEmpty(m4542)) {
                                                                                    this.f11829.setName(this.f11829.getName() + m4542);
                                                                                }
                                                                            }
                                                                            this.f11829.setAdditionalFields(m4459);
                                                                            mz.m7342(m8251()).m7425(this.f11829);
                                                                        }
                                                                        DownloadInfo downloadInfo13 = this.f11829;
                                                                        m8251();
                                                                        downloadInfo13.setName(d43.m4506(this.f11829, false));
                                                                        this.f11829.setAdditionalFields(m4459);
                                                                        mz.m7342(m8251()).m7425(this.f11829);
                                                                    }
                                                                    additionalFields = m4459;
                                                                    w52 m45902 = d43.m4590(sb16, this.f11827, this.f11835, str76, m44552, this.f11847, this.f11841, str78, this.f11840, str79, m7904, "bytes=0-", i64, true, atomicBoolean5, atomicInteger5, this.f11848, this.f11845);
                                                                    sb5 = sb16;
                                                                    atomicInteger5 = atomicInteger5;
                                                                    if (m45902 != null && m45902.mo8329()) {
                                                                        d43.m4387(w52Var);
                                                                        String m44295 = d43.m4429(sb5, m45902.mo8325(), m45902.mo8315());
                                                                        long m44844 = d43.m4484(m45902, m45902.mo8313() == 206);
                                                                        DownloadInfo downloadInfo14 = this.f11829;
                                                                        m44712 = d43.m4471(m44295, m45902, m44844, downloadInfo14 != null ? downloadInfo14.getType() : 0);
                                                                        w52Var = m45902;
                                                                    }
                                                                } else {
                                                                    va3Var2 = m4574;
                                                                    sb5 = sb16;
                                                                    sb2 = null;
                                                                    str5 = null;
                                                                }
                                                                sb = sb5;
                                                                z = m4750;
                                                                str2 = str78;
                                                                va3Var = va3Var2;
                                                                w52Var3 = w52Var;
                                                                sb3 = str79;
                                                                str4 = additionalFields;
                                                                z3 = true;
                                                                z2 = false;
                                                                str3 = m44712;
                                                                String mo8308 = w52Var3.mo8308(str2);
                                                                if (atomicBoolean5.get()) {
                                                                    this.f11824 = 13;
                                                                }
                                                                if (sb.length() > 0) {
                                                                    this.f11827 = sb.toString();
                                                                }
                                                                if (w52Var3.mo8313() != 200) {
                                                                    m8255(sb, w52Var3, str3, false, m44552, this.f11847, this.f11841, mo8308, sb3, m7904, i64, atomicBoolean5, str76, sb2, atomicInteger5, str5, str4);
                                                                } else {
                                                                    boolean z8 = z;
                                                                    String str84 = str5;
                                                                    if (w52Var3.mo8313() != 206) {
                                                                        if (w52Var3.mo8313() == 509) {
                                                                            throw new q80(168, m8251().getString(com.turbr00t.idm.R.string.bandwidth_transfer_quota_exceeded_upgrade_or_login_new_try_again, va3Var == va3Var3 ? z8 ? "Google" : d43.m4508(this.f11827) : "Mega"));
                                                                        }
                                                                        va3 va3Var4 = va3Var;
                                                                        if (w52Var3.mo8313() >= 400 && w52Var3.mo8313() < 600 && (va3Var4 == va3.MEGA_FILE || (((downloadInfo = this.f11829) == null || !downloadInfo.isM3u8()) && z8))) {
                                                                            throw new q80(127, m8251().getString(com.turbr00t.idm.R.string.download_link_expired));
                                                                        }
                                                                        if (w52Var3.mo8313() == 401) {
                                                                            throw new q80(R.styleable.AppCompatTheme_textColorAlertDialogListItem, m8251().getString(com.turbr00t.idm.R.string.invalid_login_credentials_missing_browser_cookies));
                                                                        }
                                                                        if (w52Var3.mo8313() == 404) {
                                                                            throw new q80(R.styleable.AppCompatTheme_windowFixedHeightMinor, m8251().getString(com.turbr00t.idm.R.string.file_not_found_server));
                                                                        }
                                                                        if (w52Var3.mo8313() == 403) {
                                                                            throw new q80(R.styleable.AppCompatTheme_windowFixedWidthMajor, m8251().getString(com.turbr00t.idm.R.string.access_forbidden_server));
                                                                        }
                                                                        if (w52Var3.mo8313() == 407) {
                                                                            throw new q80(R.styleable.AppCompatTheme_windowMinWidthMinor, m8251().getString(com.turbr00t.idm.R.string.proxy_requires_auth));
                                                                        }
                                                                        if (w52Var3.mo8313() == 410 || w52Var3.mo8313() == 400) {
                                                                            throw new q80(127, m8251().getString(com.turbr00t.idm.R.string.download_link_expired));
                                                                        }
                                                                        w52Var3.mo8318(m8251());
                                                                        throw null;
                                                                    }
                                                                    DownloadInfo downloadInfo15 = this.f11829;
                                                                    if (downloadInfo15 == null || !downloadInfo15.isUseDBResume() || this.f11829.getResume() == Resume.NONE) {
                                                                        m8255(sb, w52Var3, str3, true, m44552, this.f11847, this.f11841, mo8308, sb3, m7904, i64, atomicBoolean5, str76, sb2, atomicInteger5, str84, str4);
                                                                    } else {
                                                                        m8255(sb, w52Var3, str3, this.f11829.getResume() == Resume.YES ? z3 : z2, m44552, this.f11847, this.f11841, mo8308, sb3, m7904, i64, atomicBoolean5, str76, sb2, atomicInteger5, str84, str4);
                                                                    }
                                                                }
                                                                d43.m4387(w52Var3);
                                                                return;
                                                            }
                                                            d43.m4350(m8251(), this.f11827, this.f11835, this.f11848);
                                                        }
                                                        va3Var = m4574;
                                                        z = m4750;
                                                        sb = sb16;
                                                        str2 = str78;
                                                        sb2 = null;
                                                    } else {
                                                        va3 va3Var5 = m4574;
                                                        try {
                                                            if (this.f11829 == null || ((w52Var.mo8329() && !m44712.contains("text/html")) || TextUtils.isEmpty(this.f11829.getInitialUrl()) || d43.m4204(this.f11829.getInitialUrl(), this.f11827))) {
                                                                str = str79;
                                                            } else {
                                                                w52 m45903 = d43.m4590(new StringBuilder(), this.f11829.getInitialUrl(), this.f11835, str76, m44552, this.f11847, this.f11841, str78, this.f11840, str79, m7904, "bytes=0-", i64, true, atomicBoolean5, atomicInteger5, this.f11848, this.f11845);
                                                                str = str79;
                                                                atomicInteger5 = atomicInteger5;
                                                                if (m45903.mo8329()) {
                                                                    d43.m4387(w52Var);
                                                                    sb16.setLength(0);
                                                                    String initialUrl = this.f11829.getInitialUrl();
                                                                    this.f11827 = initialUrl;
                                                                    this.f11829.setUri(initialUrl);
                                                                    mz.m7342(m8251()).m7449(this.f11829.getUUID(), this.f11827);
                                                                    String str85 = this.f11827;
                                                                    long m44845 = d43.m4484(m45903, m45903.mo8313() == 206);
                                                                    DownloadInfo downloadInfo16 = this.f11829;
                                                                    m44712 = d43.m4471(str85, m45903, m44845, downloadInfo16 != null ? downloadInfo16.getType() : 0);
                                                                    w52Var2 = m45903;
                                                                    String str86 = m44712;
                                                                    if (m4750) {
                                                                        sb = sb16;
                                                                        z = m4750;
                                                                        str2 = str78;
                                                                        va3Var = va3Var5;
                                                                        if (this.f11843 && TextUtils.isEmpty(this.f11828) && TextUtils.isEmpty(this.f11823)) {
                                                                            z2 = false;
                                                                            z3 = true;
                                                                            if (!d43.m4273(w52Var2.mo8317(), sb, w52Var2.mo8325())) {
                                                                                sb2 = new StringBuilder(w52Var2.mo8317());
                                                                                str3 = str86;
                                                                                w52Var3 = w52Var2;
                                                                                sb3 = sb2.toString();
                                                                                str4 = additionalFields;
                                                                                str5 = null;
                                                                                String mo83082 = w52Var3.mo8308(str2);
                                                                                if (atomicBoolean5.get()) {
                                                                                }
                                                                                if (sb.length() > 0) {
                                                                                }
                                                                                if (w52Var3.mo8313() != 200) {
                                                                                }
                                                                                d43.m4387(w52Var3);
                                                                                return;
                                                                            }
                                                                            sb3 = str;
                                                                            str3 = str86;
                                                                            w52Var3 = w52Var2;
                                                                            str4 = additionalFields;
                                                                            sb2 = null;
                                                                            str5 = null;
                                                                            String mo830822 = w52Var3.mo8308(str2);
                                                                            if (atomicBoolean5.get()) {
                                                                            }
                                                                            if (sb.length() > 0) {
                                                                            }
                                                                            if (w52Var3.mo8313() != 200) {
                                                                            }
                                                                            d43.m4387(w52Var3);
                                                                            return;
                                                                        }
                                                                    } else if (!w52Var2.mo8329() || str86.contains("text/html")) {
                                                                        StringBuilder sb17 = new StringBuilder();
                                                                        if (TextUtils.isEmpty(str)) {
                                                                            i18 = 1;
                                                                        } else {
                                                                            i18 = 1;
                                                                            if (!d43.m4273(str, this.f11827)) {
                                                                                sb4 = null;
                                                                                int i65 = i18;
                                                                                sb = sb16;
                                                                                StringBuilder sb18 = sb4;
                                                                                z = m4750;
                                                                                str2 = str78;
                                                                                va3Var = va3Var5;
                                                                                m4707 = d43.m4707(false, this, sb, sb18, sb17, this.f11835, str2, this.f11848, this.f11828, this.f11827, this.f11823);
                                                                                if (m4707 == null && m4707.mo8329()) {
                                                                                    d43.m4387(w52Var2);
                                                                                    try {
                                                                                        String mo8325 = m4707.mo8325();
                                                                                        String mo8315 = m4707.mo8315();
                                                                                        CharSequence[] charSequenceArr2 = new CharSequence[3];
                                                                                        charSequenceArr2[0] = sb;
                                                                                        charSequenceArr2[i65] = mo8325;
                                                                                        charSequenceArr2[2] = mo8315;
                                                                                        String m44296 = d43.m4429(charSequenceArr2);
                                                                                        long m44846 = d43.m4484(m4707, m4707.mo8313() == 206 ? i65 : 0);
                                                                                        DownloadInfo downloadInfo17 = this.f11829;
                                                                                        m44712 = d43.m4471(m44296, m4707, m44846, downloadInfo17 != null ? downloadInfo17.getType() : 0);
                                                                                        str76 = sb17.toString();
                                                                                        if (sb18 != null) {
                                                                                            str79 = sb18.toString();
                                                                                            this.f11824 = i65;
                                                                                            w52Var = m4707;
                                                                                        } else {
                                                                                            w52Var = m4707;
                                                                                            str79 = str;
                                                                                        }
                                                                                    } catch (q80 e27) {
                                                                                        e = e27;
                                                                                        w52Var5 = m4707;
                                                                                        i7 = com.turbr00t.idm.R.string.connection_canceled;
                                                                                        i6 = com.turbr00t.idm.R.string.connection_paused;
                                                                                        i62 = 106;
                                                                                        i63 = 107;
                                                                                        if (this.f11855 || e.m8370() == i63 || e.m8370() == i62) {
                                                                                            throw e;
                                                                                        }
                                                                                        if (isCanceled()) {
                                                                                            throw new q80(i63, m8251().getString(i7));
                                                                                        }
                                                                                        if (m8252()) {
                                                                                            throw new q80(i62, m8251().getString(i6));
                                                                                        }
                                                                                        d43.m4387(w52Var5);
                                                                                        return;
                                                                                    } catch (ConnectException e28) {
                                                                                        e = e28;
                                                                                        w52Var = m4707;
                                                                                        i13 = com.turbr00t.idm.R.string.connection_canceled;
                                                                                        i12 = com.turbr00t.idm.R.string.connection_paused;
                                                                                        i15 = com.turbr00t.idm.R.string.unable_connect_host_proxy;
                                                                                        i62 = 106;
                                                                                        i14 = com.turbr00t.idm.R.string.unable_connect_host;
                                                                                        i63 = 107;
                                                                                        if (!this.f11855) {
                                                                                        }
                                                                                    } catch (ProtocolException e29) {
                                                                                        e = e29;
                                                                                        w52Var = m4707;
                                                                                        i5 = com.turbr00t.idm.R.string.connection_canceled;
                                                                                        i4 = com.turbr00t.idm.R.string.connection_paused;
                                                                                        i62 = 106;
                                                                                        i63 = 107;
                                                                                        if (this.f11855) {
                                                                                            throw d43.m4548(m8251(), this.f11835 ? d43.m4596() : null, e, m8251().getString(com.turbr00t.idm.R.string.protocol_error), m8251().getString(com.turbr00t.idm.R.string.protocol_error_proxy));
                                                                                        }
                                                                                        if (isCanceled()) {
                                                                                            throw new q80(i63, m8251().getString(i5));
                                                                                        }
                                                                                        if (m8252()) {
                                                                                            throw new q80(i62, m8251().getString(i4));
                                                                                        }
                                                                                        d43.m4387(w52Var);
                                                                                        return;
                                                                                    } catch (SocketTimeoutException unused20) {
                                                                                        w52Var5 = m4707;
                                                                                        i17 = com.turbr00t.idm.R.string.connection_canceled;
                                                                                        i16 = com.turbr00t.idm.R.string.connection_paused;
                                                                                        i62 = 106;
                                                                                        i63 = 107;
                                                                                        if (!this.f11855) {
                                                                                        }
                                                                                    } catch (UnknownHostException e30) {
                                                                                        e = e30;
                                                                                        w52Var = m4707;
                                                                                        i3 = com.turbr00t.idm.R.string.connection_canceled;
                                                                                        i2 = com.turbr00t.idm.R.string.connection_paused;
                                                                                        i62 = 106;
                                                                                        i63 = 107;
                                                                                        if (this.f11855) {
                                                                                            throw d43.m4548(m8251(), this.f11835 ? d43.m4596() : null, e, m8251().getString(com.turbr00t.idm.R.string.unable_resolve_host), m8251().getString(com.turbr00t.idm.R.string.unable_resolve_host_proxy));
                                                                                        }
                                                                                        if (isCanceled()) {
                                                                                            throw new q80(i63, m8251().getString(i3));
                                                                                        }
                                                                                        if (m8252()) {
                                                                                            throw new q80(i62, m8251().getString(i2));
                                                                                        }
                                                                                        d43.m4387(w52Var);
                                                                                        return;
                                                                                    } catch (IOException e31) {
                                                                                        e = e31;
                                                                                        w52Var = m4707;
                                                                                        i9 = com.turbr00t.idm.R.string.connection_canceled;
                                                                                        i8 = com.turbr00t.idm.R.string.connection_paused;
                                                                                        i11 = com.turbr00t.idm.R.string.unable_connect_host_proxy;
                                                                                        i62 = 106;
                                                                                        i10 = com.turbr00t.idm.R.string.unable_connect_host;
                                                                                        i63 = 107;
                                                                                        if (!this.f11855) {
                                                                                        }
                                                                                    } catch (Throwable th28) {
                                                                                        th = th28;
                                                                                        w52Var = m4707;
                                                                                        if (this.f11855) {
                                                                                            throw d43.m4548(m8251(), this.f11835 ? d43.m4596() : null, th, m8251().getString(com.turbr00t.idm.R.string.unable_connect_host), m8251().getString(com.turbr00t.idm.R.string.unable_connect_host_proxy));
                                                                                        }
                                                                                        if (isCanceled()) {
                                                                                            throw new q80(107, m8251().getString(com.turbr00t.idm.R.string.connection_canceled));
                                                                                        }
                                                                                        if (m8252()) {
                                                                                            throw new q80(106, m8251().getString(com.turbr00t.idm.R.string.connection_paused));
                                                                                        }
                                                                                        d43.m4387(w52Var);
                                                                                        return;
                                                                                    }
                                                                                } else {
                                                                                    str79 = str;
                                                                                    m44712 = str86;
                                                                                    w52Var = w52Var2;
                                                                                }
                                                                                sb2 = sb18;
                                                                            }
                                                                        }
                                                                        sb4 = new StringBuilder();
                                                                        int i652 = i18;
                                                                        sb = sb16;
                                                                        StringBuilder sb182 = sb4;
                                                                        z = m4750;
                                                                        str2 = str78;
                                                                        va3Var = va3Var5;
                                                                        m4707 = d43.m4707(false, this, sb, sb182, sb17, this.f11835, str2, this.f11848, this.f11828, this.f11827, this.f11823);
                                                                        if (m4707 == null) {
                                                                        }
                                                                        str79 = str;
                                                                        m44712 = str86;
                                                                        w52Var = w52Var2;
                                                                        sb2 = sb182;
                                                                    } else {
                                                                        sb = sb16;
                                                                        z = m4750;
                                                                        str2 = str78;
                                                                        va3Var = va3Var5;
                                                                    }
                                                                    z3 = true;
                                                                    z2 = false;
                                                                    sb3 = str;
                                                                    str3 = str86;
                                                                    w52Var3 = w52Var2;
                                                                    str4 = additionalFields;
                                                                    sb2 = null;
                                                                    str5 = null;
                                                                    String mo8308222 = w52Var3.mo8308(str2);
                                                                    if (atomicBoolean5.get()) {
                                                                    }
                                                                    if (sb.length() > 0) {
                                                                    }
                                                                    if (w52Var3.mo8313() != 200) {
                                                                    }
                                                                    d43.m4387(w52Var3);
                                                                    return;
                                                                }
                                                                d43.m4387(m45903);
                                                            }
                                                            if (m4750) {
                                                            }
                                                            z3 = true;
                                                            z2 = false;
                                                            sb3 = str;
                                                            str3 = str86;
                                                            w52Var3 = w52Var2;
                                                            str4 = additionalFields;
                                                            sb2 = null;
                                                            str5 = null;
                                                            String mo83082222 = w52Var3.mo8308(str2);
                                                            if (atomicBoolean5.get()) {
                                                            }
                                                            if (sb.length() > 0) {
                                                            }
                                                            if (w52Var3.mo8313() != 200) {
                                                            }
                                                            d43.m4387(w52Var3);
                                                            return;
                                                        } catch (q80 e32) {
                                                            e = e32;
                                                            w52Var5 = w52Var2;
                                                        } catch (ConnectException e33) {
                                                            e = e33;
                                                            w52Var = w52Var2;
                                                        } catch (ProtocolException e34) {
                                                            e = e34;
                                                            w52Var = w52Var2;
                                                        } catch (SocketTimeoutException unused21) {
                                                            w52Var5 = w52Var2;
                                                        } catch (UnknownHostException e35) {
                                                            e = e35;
                                                            w52Var = w52Var2;
                                                        } catch (IOException e36) {
                                                            e = e36;
                                                            w52Var = w52Var2;
                                                        } catch (Throwable th29) {
                                                            th = th29;
                                                            w52Var = w52Var2;
                                                        }
                                                        w52Var2 = w52Var;
                                                        String str862 = m44712;
                                                    }
                                                    String mo830822222 = w52Var3.mo8308(str2);
                                                    if (atomicBoolean5.get()) {
                                                    }
                                                    if (sb.length() > 0) {
                                                    }
                                                    if (w52Var3.mo8313() != 200) {
                                                    }
                                                    d43.m4387(w52Var3);
                                                    return;
                                                } catch (q80 e37) {
                                                    e = e37;
                                                    w52Var5 = w52Var3;
                                                    i7 = com.turbr00t.idm.R.string.connection_canceled;
                                                    i6 = com.turbr00t.idm.R.string.connection_paused;
                                                    i62 = 106;
                                                    i63 = 107;
                                                    if (this.f11855) {
                                                    }
                                                    throw e;
                                                } catch (ConnectException e38) {
                                                    e = e38;
                                                    w52Var = w52Var3;
                                                    i13 = com.turbr00t.idm.R.string.connection_canceled;
                                                    i12 = com.turbr00t.idm.R.string.connection_paused;
                                                    i15 = com.turbr00t.idm.R.string.unable_connect_host_proxy;
                                                    i62 = 106;
                                                    i14 = com.turbr00t.idm.R.string.unable_connect_host;
                                                    i63 = 107;
                                                    if (!this.f11855) {
                                                    }
                                                } catch (ProtocolException e39) {
                                                    e = e39;
                                                    w52Var = w52Var3;
                                                    i5 = com.turbr00t.idm.R.string.connection_canceled;
                                                    i4 = com.turbr00t.idm.R.string.connection_paused;
                                                    i62 = 106;
                                                    i63 = 107;
                                                    if (this.f11855) {
                                                    }
                                                } catch (SocketTimeoutException unused22) {
                                                    w52Var5 = w52Var3;
                                                    i17 = com.turbr00t.idm.R.string.connection_canceled;
                                                    i16 = com.turbr00t.idm.R.string.connection_paused;
                                                    i62 = 106;
                                                    i63 = 107;
                                                    if (!this.f11855) {
                                                    }
                                                } catch (UnknownHostException e40) {
                                                    e = e40;
                                                    w52Var = w52Var3;
                                                    i3 = com.turbr00t.idm.R.string.connection_canceled;
                                                    i2 = com.turbr00t.idm.R.string.connection_paused;
                                                    i62 = 106;
                                                    i63 = 107;
                                                    if (this.f11855) {
                                                    }
                                                } catch (IOException e41) {
                                                    e = e41;
                                                    w52Var = w52Var3;
                                                    i9 = com.turbr00t.idm.R.string.connection_canceled;
                                                    i8 = com.turbr00t.idm.R.string.connection_paused;
                                                    i11 = com.turbr00t.idm.R.string.unable_connect_host_proxy;
                                                    i62 = 106;
                                                    i10 = com.turbr00t.idm.R.string.unable_connect_host;
                                                    i63 = 107;
                                                    if (!this.f11855) {
                                                    }
                                                } catch (Throwable th30) {
                                                    th = th30;
                                                    w52Var = w52Var3;
                                                    if (this.f11855) {
                                                    }
                                                }
                                                str5 = null;
                                                w52Var3 = w52Var;
                                                sb3 = str79;
                                                str4 = additionalFields;
                                                z3 = true;
                                                z2 = false;
                                                str3 = m44712;
                                            } catch (q80 e42) {
                                                e = e42;
                                                w52Var5 = map;
                                            } catch (ConnectException e43) {
                                                e = e43;
                                                w52Var = map;
                                            } catch (ProtocolException e44) {
                                                e = e44;
                                                w52Var = map;
                                            } catch (SocketTimeoutException unused23) {
                                                w52Var5 = map;
                                            } catch (UnknownHostException e45) {
                                                e = e45;
                                                w52Var = map;
                                            } catch (IOException e46) {
                                                e = e46;
                                                w52Var = map;
                                            } catch (Throwable th31) {
                                                th = th31;
                                                w52Var = map;
                                            }
                                        } catch (q80 e47) {
                                            e = e47;
                                            w52Var5 = w52Var;
                                        } catch (ConnectException e48) {
                                            e = e48;
                                        } catch (ProtocolException e49) {
                                            e = e49;
                                        } catch (SocketTimeoutException unused24) {
                                            w52Var5 = w52Var;
                                        } catch (UnknownHostException e50) {
                                            e = e50;
                                        } catch (IOException e51) {
                                            e = e51;
                                        } catch (Throwable th32) {
                                            th = th32;
                                        }
                                    } catch (q80 e52) {
                                        e = e52;
                                    } catch (ConnectException e53) {
                                        e = e53;
                                        w52Var = null;
                                    } catch (ProtocolException e54) {
                                        e = e54;
                                        w52Var = null;
                                    } catch (UnknownHostException e55) {
                                        e = e55;
                                        w52Var = null;
                                    } catch (IOException e56) {
                                        e = e56;
                                        w52Var = null;
                                    }
                                } catch (Throwable th33) {
                                    th = th33;
                                    w52Var = null;
                                }
                            } catch (SocketTimeoutException unused25) {
                                i16 = com.turbr00t.idm.R.string.connection_paused;
                                i17 = com.turbr00t.idm.R.string.connection_canceled;
                            }
                        } catch (Throwable th34) {
                            th = th34;
                            d43.m4387(closeable);
                            throw th;
                        }
                    } catch (Throwable th35) {
                        th = th35;
                        closeable = com.turbr00t.idm.R.string.connection_paused;
                        d43.m4387(closeable);
                        throw th;
                    }
                } catch (ConnectException e57) {
                    e = e57;
                    i12 = com.turbr00t.idm.R.string.connection_paused;
                    i13 = com.turbr00t.idm.R.string.connection_canceled;
                    i14 = com.turbr00t.idm.R.string.unable_connect_host;
                    i15 = com.turbr00t.idm.R.string.unable_connect_host_proxy;
                    w52Var = null;
                } catch (IOException e58) {
                    e = e58;
                    i8 = com.turbr00t.idm.R.string.connection_paused;
                    i9 = com.turbr00t.idm.R.string.connection_canceled;
                    i10 = com.turbr00t.idm.R.string.unable_connect_host;
                    i11 = com.turbr00t.idm.R.string.unable_connect_host_proxy;
                    w52Var = null;
                }
            } catch (q80 e59) {
                e = e59;
                i6 = com.turbr00t.idm.R.string.connection_paused;
                i7 = com.turbr00t.idm.R.string.connection_canceled;
            } catch (ProtocolException e60) {
                e = e60;
                i4 = com.turbr00t.idm.R.string.connection_paused;
                i5 = com.turbr00t.idm.R.string.connection_canceled;
                w52Var = null;
            } catch (UnknownHostException e61) {
                e = e61;
                i2 = com.turbr00t.idm.R.string.connection_paused;
                i3 = com.turbr00t.idm.R.string.connection_canceled;
                w52Var = null;
            }
        } catch (Throwable unused26) {
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m8254(boolean z) {
        synchronized (this.f11833) {
            if (!this.f11854) {
                t80.m9252().m9257().m7423(this.f11829, z);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:449:0x0677, code lost:
    
        if (i.t80.m9252().m9257().m7417(r53.f11829.getDir(), r53.f11829.getName(), r53.f11829.getUUID(), r53.f11829.hasFlag(1)) != false) goto L244;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0afa  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0b36  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0b99  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0bc5  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0bca  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0b9c  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0b5d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0a94 A[Catch: all -> 0x0a97, TRY_LEAVE, TryCatch #11 {all -> 0x0a97, blocks: (B:381:0x0a8f, B:367:0x0a94), top: B:380:0x0a8f }] */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0aab  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0ab6  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0abe  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0aad  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0a8f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v5, types: [i.lu] */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v6 */
    /* JADX WARN: Type inference failed for: r21v7 */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r25v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r36v0 */
    /* JADX WARN: Type inference failed for: r36v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r36v4 */
    /* JADX WARN: Type inference failed for: r37v0 */
    /* JADX WARN: Type inference failed for: r37v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r37v4 */
    /* JADX WARN: Type inference failed for: r3v37, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v56 */
    /* JADX WARN: Type inference failed for: r50v10 */
    /* JADX WARN: Type inference failed for: r50v4 */
    /* JADX WARN: Type inference failed for: r50v5 */
    /* JADX WARN: Type inference failed for: r50v7 */
    /* JADX WARN: Type inference failed for: r50v8 */
    /* JADX WARN: Type inference failed for: r56v10 */
    /* JADX WARN: Type inference failed for: r56v12 */
    /* JADX WARN: Type inference failed for: r56v23 */
    /* JADX WARN: Type inference failed for: r56v24 */
    /* JADX WARN: Type inference failed for: r56v3 */
    /* JADX WARN: Type inference failed for: r56v8 */
    /* JADX WARN: Type inference failed for: r69v1 */
    /* JADX WARN: Type inference failed for: r69v2 */
    /* JADX WARN: Type inference failed for: r69v4 */
    /* JADX WARN: Type inference failed for: r69v5 */
    /* JADX WARN: Type inference failed for: r9v11, types: [boolean] */
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m8255(StringBuilder sb, w52 w52Var, String str, boolean z, String str2, String str3, String str4, String str5, String str6, int i2, int i3, AtomicBoolean atomicBoolean, String str7, StringBuilder sb2, AtomicInteger atomicInteger, String str8, String str9) {
        ?? r18;
        ?? r69;
        w52 w52Var2;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z2;
        boolean z3;
        w52 w52Var3;
        StringBuilder sb3;
        String str10;
        String str11;
        ?? r36;
        ?? r37;
        ?? r25;
        int i8;
        ArrayList arrayList;
        ?? r56;
        w52 w52Var4;
        boolean z4;
        DownloadInfo downloadInfo;
        String str12;
        String str13;
        boolean z5;
        long j;
        DownloadInfo downloadInfo2;
        long j2;
        q61 q61Var;
        long j3;
        RandomAccessFile randomAccessFile;
        String str14;
        long j4;
        long j5;
        String str15;
        String str16;
        Context m8251;
        String m4601;
        boolean z6;
        Context m82512;
        String m46012;
        DownloadInfo downloadInfo3;
        String m4506;
        int i9;
        String str17;
        int i10;
        String str18;
        ?? r21;
        boolean z7;
        int i11;
        int i12;
        ArrayList arrayList2;
        String str19;
        int i13;
        int i14;
        String str20;
        String str21;
        String str22;
        int i15;
        int i16;
        int i17;
        ?? r4;
        String str23;
        int i18;
        int i19;
        DownloadInfo m7385;
        w52 execute;
        w52 w52Var5;
        String str24 = str;
        boolean z8 = z;
        this.f11834 = d43.m4484(w52Var, z8);
        String header = w52Var.header("Content-Disposition");
        try {
            if (!this.f11843 && this.f11852 == 1 && this.f11829 != null && d43.f4106.get()) {
                String m4536 = d43.m4536(d43.m4429(sb, w52Var.mo8325(), w52Var.mo8315()), header, str24, this.f11831);
                if ((!d43.m4749(m4536) && m4536.toLowerCase(Locale.ROOT).endsWith(".torrent")) || (!d43.m4749(str24) && str24.equalsIgnoreCase("application/x-bittorrent"))) {
                    this.f11833.onConnectTorrent(this.f11829.getUUID());
                    return;
                }
            }
            String contentEncoding = w52Var.getContentEncoding();
            if (this.f11843 && w52Var.mo8313() == 206 && TextUtils.isEmpty(header) && !d43.m4266(str24) && !d43.m4202(str24) && !str24.contains("text/html")) {
                try {
                    z01 m10280 = w52Var.request().m10280(w52Var.mo8317());
                    m10280.m10279("Range");
                    xm mo8060 = d43.m4589(this.f11835).mo8060(m10280);
                    this.f11848.set(mo8060);
                    try {
                        w52Var5 = mo8060.execute();
                        try {
                            if (w52Var5.mo8329()) {
                                header = w52Var5.header("Content-Disposition");
                            }
                            d43.m4387(w52Var5);
                        } catch (Throwable th) {
                            th = th;
                            d43.m4387(w52Var5);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        w52Var5 = null;
                    }
                } catch (Throwable unused) {
                }
            }
            String m45362 = TextUtils.isEmpty(str8) ? d43.m4536(d43.m4429(sb, w52Var.mo8325(), w52Var.mo8315()), header, str24, this.f11831) : str8;
            String str25 = "text/vtt";
            if (d43.m4749(str24) || !str24.contains("text/html")) {
                r18 = 1;
                r69 = 0;
                w52Var2 = w52Var;
            } else {
                String m4429 = d43.m4429(d43.m4624(w52Var, 256L, true));
                Locale locale = Locale.ROOT;
                String upperCase = m4429.toUpperCase(locale);
                boolean z9 = false;
                boolean z10 = true;
                if (d43.m4382(upperCase.replaceAll("< +", "<"), "<!DOCTYPE html>", "<html", "<head", "<body")) {
                    throw new q80(R.styleable.AppCompatTheme_windowActionBar, m8251().getString(com.turbr00t.idm.R.string.url_returned_webpage));
                }
                if (upperCase.contains("#EXTM3U")) {
                    d43.m4387(w52Var);
                    xm mo80602 = d43.m4589(this.f11835).mo8060(w52Var.request());
                    this.f11848.set(mo80602);
                    execute = mo80602.execute();
                    if (execute.mo8329()) {
                        str24 = "application/x-mpegurl";
                    }
                } else if (upperCase.startsWith("<?XML") && (upperCase.contains("MEDIAPRESENTATIONDURATION") || upperCase.contains("<ADAPTATIONSET"))) {
                    d43.m4387(w52Var);
                    xm mo80603 = d43.m4589(this.f11835).mo8060(w52Var.request());
                    this.f11848.set(mo80603);
                    execute = mo80603.execute();
                    if (execute.mo8329()) {
                        str24 = "application/dash+xml";
                    }
                } else if (upperCase.startsWith("WEBVTT")) {
                    d43.m4387(w52Var);
                    xm mo80604 = d43.m4589(this.f11835).mo8060(w52Var.request());
                    this.f11848.set(mo80604);
                    execute = mo80604.execute();
                    if (execute.mo8329()) {
                        str24 = "text/vtt";
                    }
                } else if (upperCase.startsWith("[Script Info]".toUpperCase(locale))) {
                    d43.m4387(w52Var);
                    xm mo80605 = d43.m4589(this.f11835).mo8060(w52Var.request());
                    this.f11848.set(mo80605);
                    execute = mo80605.execute();
                    if (execute.mo8329()) {
                        str24 = "application/x-ass";
                    }
                } else {
                    if (upperCase.length() < 1024 || upperCase.contains("HTML")) {
                        throw new q80(R.styleable.AppCompatTheme_windowActionBar, m8251().getString(com.turbr00t.idm.R.string.url_returned_webpage));
                    }
                    DownloadInfo downloadInfo4 = this.f11829;
                    String m4473 = d43.m4473(downloadInfo4 != null ? downloadInfo4.getType() : 0, m45362);
                    if (m4473.contains("text/html")) {
                        throw new q80(R.styleable.AppCompatTheme_windowActionBar, m8251().getString(com.turbr00t.idm.R.string.url_returned_webpage));
                    }
                    d43.m4387(w52Var);
                    xm mo80606 = d43.m4589(this.f11835).mo8060(w52Var.request());
                    this.f11848.set(mo80606);
                    w52Var2 = mo80606.execute();
                    str24 = m4473;
                    r18 = z10;
                    r69 = z9;
                }
                w52Var2 = execute;
                r18 = z10;
                r69 = z9;
            }
            DownloadInfo downloadInfo5 = this.f11829;
            if (downloadInfo5 == null || d43.m4749(downloadInfo5.getUUID()) || (m7385 = t80.m9252().m9257().m7385(this.f11829.getUUID())) == null || !t80.m9252().m9257().m7421(this.f11829.getUUID())) {
                i4 = r69;
                i5 = i4;
                i6 = i5;
                i7 = i6;
                z2 = r18;
            } else {
                boolean isM3u8EncryptedStream = m7385.isM3u8EncryptedStream();
                boolean isSplitFileType = m7385.isSplitFileType();
                int totalPartsCount = m7385.getTotalPartsCount();
                this.f11834 = m7385.getLength();
                boolean isAcceptRanges = m7385.isAcceptRanges();
                if (!TextUtils.isEmpty(m7385.getName())) {
                    m45362 = m7385.getName();
                }
                String contentType = m7385.getContentType();
                i7 = totalPartsCount;
                z8 = isAcceptRanges;
                i6 = r18;
                i5 = isSplitFileType ? 1 : 0;
                str24 = contentType;
                i4 = isM3u8EncryptedStream ? 1 : 0;
                z2 = r69;
            }
            DownloadInfo downloadInfo6 = this.f11829;
            boolean z11 = (downloadInfo6 == null || !downloadInfo6.isConversionNeeded()) ? r69 : r18;
            DownloadInfo downloadInfo7 = this.f11829;
            double runtime = downloadInfo7 != null ? downloadInfo7.getRuntime() : 0.0d;
            String str26 = m45362;
            DownloadInfo downloadInfo8 = this.f11829;
            String identifier = downloadInfo8 != null ? downloadInfo8.getIdentifier() : null;
            Map map = this.f11845;
            int i20 = i4;
            String m10100 = map != null ? d43.f4186.m10100(map) : null;
            DownloadInfo downloadInfo9 = this.f11829;
            boolean z12 = (downloadInfo9 == null || !downloadInfo9.isM3u8DecryptionKeyRequired()) ? r69 : r18;
            String str27 = m10100;
            DownloadInfo downloadInfo10 = this.f11829;
            int linkType = downloadInfo10 != null ? downloadInfo10.getLinkType() : r69;
            StringBuilder sb4 = new StringBuilder();
            int i21 = linkType;
            String str28 = ".vtt";
            if (z2) {
                AtomicBoolean atomicBoolean2 = new AtomicBoolean();
                z3 = z12;
                vb1 m4560 = d43.m4560(false, w52Var2, this.f11827, str7, str2, this.f11847, this.f11841, str5, this.f11840, str6, i2, i3, atomicBoolean, this.f11835, atomicBoolean2, this.f11850, this.f11851, sb4, this.f11848, this.f11845);
                sb3 = sb4;
                if (m4560 != null) {
                    this.f11834 = m4560.f15136;
                    str18 = m4560.m9641();
                    String str29 = m4560.f15138;
                    arrayList2 = m4560.f15139;
                    boolean m9628 = m4560.m9628();
                    ?? r9 = m4560.f15135;
                    ArrayList arrayList3 = m4560.f15139;
                    str17 = str29;
                    r21 = r18;
                    boolean z13 = r21;
                    i11 = arrayList3 != null ? arrayList3.size() : r69;
                    i9 = m9628 ? 1 : 0;
                    z7 = z13;
                    i12 = r9;
                    i10 = z13;
                } else {
                    if (atomicBoolean2.get()) {
                        throw new q80(R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu, m8251().getString(com.turbr00t.idm.R.string.connect_error));
                    }
                    i9 = i20;
                    str17 = str24;
                    i10 = i21;
                    str18 = str26;
                    r21 = i6;
                    z7 = z8;
                    i11 = i7;
                    i12 = i5;
                    arrayList2 = null;
                }
                String str30 = this.f11827;
                String sb5 = sb.toString();
                int i22 = i9;
                String str31 = str18;
                long j6 = this.f11834;
                String str32 = this.f11840;
                String str33 = this.f11828;
                String str34 = this.f11823;
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[r69] = str33;
                charSequenceArr[r18] = str34;
                String m44292 = d43.m4429(charSequenceArr);
                boolean z14 = this.f11835;
                AtomicBoolean atomicBoolean3 = this.f11850;
                AtomicReference atomicReference = this.f11848;
                String str35 = this.f11831;
                Map map2 = this.f11845;
                DownloadInfo downloadInfo11 = this.f11829;
                w52 w52Var6 = w52Var2;
                ArrayList m4554 = d43.m4554(false, false, w52Var6, str30, sb5, str17, j6, str2, str3, str4, str5, str32, str6, m44292, z14, atomicBoolean2, atomicBoolean3, null, atomicInteger, atomicReference, str35, map2, downloadInfo11 != null ? downloadInfo11.getAudioUri() : null);
                w52Var3 = w52Var6;
                if (m4554 != null && m4554.size() > 0) {
                    Iterator it = m4554.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((vb1) it.next()).f15144) {
                                i10 = 2;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (this.f11849 && this.f11852 == (i19 = r18) && this.f11843 && m4554.size() > i19) {
                        m8257();
                        this.f11837 = 103;
                        this.f11833.onM3u8Connected(m4554, System.currentTimeMillis() - this.f11838, this.f11824, str7, i10, atomicInteger.get());
                        return;
                    }
                    vb1 m4538 = d43.m4538(m4554);
                    this.f11834 = m4538.f15136;
                    if (this.f11829 == null) {
                        z11 = m4538.m9635();
                    }
                    runtime = m4538.f15122;
                    String str36 = m4538.f15142;
                    String str37 = m4538.f15147;
                    boolean z15 = m4538.f15148;
                    String m9641 = m4538.m9641();
                    String str38 = m4538.f15138;
                    str22 = str36;
                    ArrayList arrayList4 = m4538.f15139;
                    boolean m96282 = m4538.m9628();
                    arrayList = arrayList4;
                    ?? r3 = m4538.f15135;
                    ArrayList arrayList5 = m4538.f15139;
                    i7 = arrayList5 != null ? arrayList5.size() : r69;
                    str21 = str38;
                    str20 = str37;
                    z3 = z15;
                    i13 = m96282 ? 1 : 0;
                    r21 = 1;
                    i14 = r3;
                    str19 = m9641;
                    z7 = true;
                    i15 = i10;
                } else {
                    if (atomicBoolean2.get()) {
                        throw new q80(R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu, m8251().getString(com.turbr00t.idm.R.string.connect_error));
                    }
                    str19 = str31;
                    i13 = i22;
                    arrayList = arrayList2;
                    i14 = i12;
                    str20 = str27;
                    str21 = str17;
                    str22 = identifier;
                    i7 = i11;
                    i15 = i10;
                }
                if (str21.contains("text/plain")) {
                    String mo8324 = w52Var3.mo8324(128);
                    if (TextUtils.isEmpty(mo8324)) {
                        str23 = "application/x-ass";
                        i18 = i14;
                        boolean z16 = r69;
                        mo8324 = d43.m4624(w52Var3, 128L, z16);
                        r4 = z16;
                    } else {
                        r4 = r69;
                        str23 = "application/x-ass";
                        i18 = i14;
                    }
                    CharSequence[] charSequenceArr2 = new CharSequence[1];
                    charSequenceArr2[r4] = mo8324;
                    String m44293 = d43.m4429(charSequenceArr2);
                    Locale locale2 = Locale.ROOT;
                    String upperCase2 = m44293.toUpperCase(locale2);
                    i16 = i18;
                    if (!TextUtils.isEmpty(upperCase2)) {
                        if (upperCase2.contains("WEBVTT")) {
                            str10 = d43.m4587(str19, ".vtt");
                        } else {
                            i16 = i18;
                            if (upperCase2.contains("[Script Info]".toUpperCase(locale2))) {
                                str10 = d43.m4587(str19, ".ass");
                                str25 = str23;
                            }
                        }
                        str24 = str25;
                        i17 = i18;
                        r36 = i13;
                        r37 = i17;
                        z8 = z7;
                        str11 = str22;
                        r25 = r21;
                        i8 = i15;
                        str27 = str20;
                        r56 = i17;
                    }
                } else {
                    i16 = i14;
                }
                String str39 = str19;
                str24 = str21;
                str10 = str39;
                i17 = i16;
                r36 = i13;
                r37 = i17;
                z8 = z7;
                str11 = str22;
                r25 = r21;
                i8 = i15;
                str27 = str20;
                r56 = i17;
            } else {
                z3 = z12;
                w52Var3 = w52Var2;
                sb3 = sb4;
                str10 = str26;
                str11 = identifier;
                r36 = i20;
                r37 = i5;
                r25 = i6;
                i8 = i21;
                arrayList = null;
                r56 = identifier;
            }
            int i23 = i7;
            boolean z17 = z11;
            double d = runtime;
            boolean z18 = z3;
            DownloadInfo downloadInfo12 = this.f11829;
            if (downloadInfo12 == null || (!d43.m4749(downloadInfo12.getName()) && this.f11829.getFinished() > 0)) {
                w52Var4 = w52Var3;
            } else {
                boolean isEmpty = TextUtils.isEmpty(this.f11829.getName());
                DownloadInfo downloadInfo13 = this.f11829;
                if (isEmpty) {
                    if (downloadInfo13.isM3u8()) {
                        boolean m4442 = d43.m4442(str10, ".mpd");
                        if (d43.m4442(str10, ".m3u8") || m4442) {
                            if (!this.f11829.isSplitFileType()) {
                                if (this.f11829.isConversionNeeded()) {
                                    if (this.f11829.getType() != 9) {
                                        if (this.f11829.getType() == 3) {
                                            str28 = ".aac";
                                        }
                                    }
                                    str10 = d43.m4587(str10, str28);
                                } else if (!m4442) {
                                    str28 = ".ts";
                                    str10 = d43.m4587(str10, str28);
                                }
                            }
                            str28 = ".mp4";
                            str10 = d43.m4587(str10, str28);
                        }
                    }
                    this.f11829.setName(str10);
                    downloadInfo3 = this.f11829;
                    m8251();
                    m4506 = d43.m4506(this.f11829, false);
                    w52Var4 = w52Var3;
                } else {
                    w52Var4 = w52Var3;
                    if (!downloadInfo13.getName().contains(".") && str10.contains(".")) {
                        this.f11829.setName(this.f11829.getName() + str10.substring(str10.lastIndexOf(46)));
                    }
                    downloadInfo3 = this.f11829;
                    m8251();
                    m4506 = d43.m4506(this.f11829, false);
                }
                downloadInfo3.setName(m4506);
                str10 = this.f11829.getName();
            }
            int m4533 = d43.m4533(str10, str24);
            m8257();
            if (!this.f11843 && this.f11852 == 1 && this.f11829 != null) {
                m8251();
                lx0 m4534 = d43.m4534(this.f11829);
                if (this.f11829.getFinished() <= 0) {
                    if (m4534 == null || this.f11834 != m4534.m7021(false)) {
                        z4 = this.f11834 > 0;
                        d43.m4405(m8251(), this.f11829, true);
                        downloadInfo = this.f11829;
                        if (downloadInfo != null) {
                            if (downloadInfo.getLength() <= 0) {
                                this.f11829.setLength(this.f11834);
                            }
                            if (d43.m4749(this.f11829.getContentType())) {
                                this.f11829.setContentType(str24);
                            }
                            if (d43.m4749(this.f11829.getDir()) || this.f11829.getType() <= 0) {
                                if (this.f11829.getType() <= 0) {
                                    this.f11829.setType(m4533);
                                }
                                if (d43.m4494(m8251(), this.f11829.getDir(), this.f11829.isHidden())) {
                                    DownloadInfo downloadInfo14 = this.f11829;
                                    d43.m4220(downloadInfo14.getDir(), downloadInfo14.getName(), true);
                                    boolean m4749 = d43.m4749(d43.m4567(m8251()).m7897());
                                    DownloadInfo downloadInfo15 = this.f11829;
                                    if (m4749) {
                                        m8251 = m8251();
                                        m4601 = d43.m4601();
                                    } else {
                                        m8251 = m8251();
                                        m4601 = d43.m4567(m8251()).m7897();
                                    }
                                    downloadInfo15.setDir(d43.m4505(m8251, m4601, this.f11829.getType(), this.f11829.isHidden()));
                                    DownloadInfo downloadInfo16 = this.f11829;
                                    m8251();
                                    z6 = false;
                                    downloadInfo16.setName(d43.m4506(this.f11829, false));
                                    str10 = this.f11829.getName();
                                    this.f11829.setAcceptRanges(z8);
                                    m8254(z6);
                                }
                            } else if (this.f11829.getType() == 7 && !t80.m9252().m9257().m7421(this.f11829.getUUID())) {
                                if ((TextUtils.isEmpty(this.f11829.getName()) || !this.f11829.getName().contains(".")) && str10.contains(".")) {
                                    boolean isEmpty2 = TextUtils.isEmpty(this.f11829.getName());
                                    DownloadInfo downloadInfo17 = this.f11829;
                                    if (!isEmpty2) {
                                        str10 = this.f11829.getName() + str10.substring(str10.lastIndexOf(46));
                                    }
                                    downloadInfo17.setName(str10);
                                    DownloadInfo downloadInfo18 = this.f11829;
                                    m8251();
                                    downloadInfo18.setName(d43.m4506(this.f11829, false));
                                    str10 = this.f11829.getName();
                                }
                                this.f11829.setType(m4533);
                                if (d43.m4494(m8251(), this.f11829.getDir(), this.f11829.isHidden())) {
                                    if (d43.m4749(d43.m4567(m8251()).m7897())) {
                                        m82512 = m8251();
                                        m46012 = d43.m4601();
                                    } else {
                                        m82512 = m8251();
                                        m46012 = d43.m4567(m8251()).m7897();
                                    }
                                    String m4505 = d43.m4505(m82512, m46012, this.f11829.getType(), this.f11829.isHidden());
                                    if (!d43.m4273(m4505, this.f11829.getDir())) {
                                        DownloadInfo downloadInfo19 = this.f11829;
                                        d43.m4220(downloadInfo19.getDir(), downloadInfo19.getName(), true);
                                        this.f11829.setDir(m4505);
                                        DownloadInfo downloadInfo20 = this.f11829;
                                        m8251();
                                        downloadInfo20.setName(d43.m4506(this.f11829, false));
                                        str10 = this.f11829.getName();
                                    }
                                }
                            }
                            z6 = false;
                            this.f11829.setAcceptRanges(z8);
                            m8254(z6);
                        }
                        if (this.f11852 == 1 || this.f11843 || this.f11829 == null || !d43.m4567(m8251()).m7922()) {
                            str12 = str10;
                            str13 = str24;
                            z5 = z8;
                            j = 0;
                        } else {
                            if (r25 == 0 && z4) {
                                this.f11837 = 131;
                                try {
                                    m8254(true);
                                } catch (Throwable unused2) {
                                }
                                try {
                                    this.f11833.onCreateFile(this.f11834, 0L);
                                } catch (Throwable unused3) {
                                }
                                long currentTimeMillis = System.currentTimeMillis();
                                try {
                                    try {
                                        q61 m7018 = new lx0(this.f11829.getDir(), this.f11829.getName()).m7018(m8251());
                                        q61Var = m7018.m8348();
                                        try {
                                            if (q61Var != null) {
                                                try {
                                                    long j7 = this.f11834 / PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                                                    byte[] bArr = new byte[1];
                                                    long j8 = currentTimeMillis;
                                                    j2 = 0;
                                                    long j9 = 0;
                                                    int i24 = 0;
                                                    while (i24 < j7) {
                                                        if (isCanceled()) {
                                                            throw new q80(107, m8251().getString(com.turbr00t.idm.R.string.connection_canceled));
                                                        }
                                                        if (m8252()) {
                                                            throw new q80(106, m8251().getString(com.turbr00t.idm.R.string.connection_paused));
                                                        }
                                                        long j10 = j9 + PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                                                        ((FileChannel) q61Var.f12052).position(j9 + 262143);
                                                        q61Var.write(ByteBuffer.wrap(bArr));
                                                        long currentTimeMillis2 = System.currentTimeMillis();
                                                        if (currentTimeMillis2 - j8 >= 500) {
                                                            try {
                                                                str15 = str10;
                                                                str16 = str24;
                                                                try {
                                                                    this.f11833.onCreateFile(this.f11834, j10);
                                                                } catch (Throwable unused4) {
                                                                }
                                                            } catch (Throwable unused5) {
                                                                str15 = str10;
                                                                str16 = str24;
                                                            }
                                                            j8 = currentTimeMillis2;
                                                        } else {
                                                            str15 = str10;
                                                            str16 = str24;
                                                        }
                                                        i24++;
                                                        str10 = str15;
                                                        j9 = j10;
                                                        str24 = str16;
                                                    }
                                                    str12 = str10;
                                                    str13 = str24;
                                                    ((FileChannel) q61Var.f12052).position(this.f11834 - 1);
                                                    q61Var.write(ByteBuffer.wrap(bArr));
                                                    q61Var.close();
                                                    try {
                                                        this.f11833.onCreateFile(this.f11834, this.f11834);
                                                    } catch (Throwable unused6) {
                                                    }
                                                    z5 = z8;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    r56 = 0;
                                                    randomAccessFile = null;
                                                    j3 = r56;
                                                    th.printStackTrace();
                                                    if (q61Var != null) {
                                                        try {
                                                            q61Var.m8350();
                                                        } catch (Throwable unused7) {
                                                            d43.m4405(m8251(), this.f11829, true);
                                                            str14 = this.f11842;
                                                            j4 = this.f11834;
                                                            j5 = this.O;
                                                            if (!d43.m4670(j4 - (j5 > j3 ? j5 : j3), str14)) {
                                                                throw new q80(R.styleable.AppCompatTheme_windowActionBarOverlay, th);
                                                            }
                                                            throw new q80(132, th);
                                                        }
                                                    }
                                                    if (randomAccessFile != null) {
                                                        randomAccessFile.close();
                                                    }
                                                    d43.m4405(m8251(), this.f11829, true);
                                                    str14 = this.f11842;
                                                    j4 = this.f11834;
                                                    j5 = this.O;
                                                    if (!d43.m4670(j4 - (j5 > j3 ? j5 : j3), str14)) {
                                                    }
                                                }
                                            } else {
                                                str12 = str10;
                                                str13 = str24;
                                                j2 = 0;
                                                boolean m4271 = d43.m4271(m8251(), this.f11829.getDir());
                                                RandomAccessFile randomAccessFile2 = (RandomAccessFile) m7018.f12052;
                                                try {
                                                    long j11 = this.f11834;
                                                    if (m4271) {
                                                        randomAccessFile2.setLength(j11);
                                                        randomAccessFile2.close();
                                                        z5 = z8;
                                                    } else {
                                                        long j12 = j11 / PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                                                        byte[] bArr2 = new byte[1];
                                                        long j13 = currentTimeMillis;
                                                        long j14 = 0;
                                                        z5 = z8;
                                                        int i25 = 0;
                                                        while (i25 < j12) {
                                                            if (isCanceled()) {
                                                                throw new q80(107, m8251().getString(com.turbr00t.idm.R.string.connection_canceled));
                                                            }
                                                            if (m8252()) {
                                                                throw new q80(106, m8251().getString(com.turbr00t.idm.R.string.connection_paused));
                                                            }
                                                            long j15 = j14 + PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                                                            randomAccessFile2.seek(j14 + 262143);
                                                            randomAccessFile2.write(bArr2);
                                                            long currentTimeMillis3 = System.currentTimeMillis();
                                                            if (currentTimeMillis3 - j13 >= 500) {
                                                                try {
                                                                    this.f11833.onCreateFile(this.f11834, j15);
                                                                } catch (Throwable unused8) {
                                                                }
                                                                j13 = currentTimeMillis3;
                                                            }
                                                            i25++;
                                                            j14 = j15;
                                                        }
                                                        randomAccessFile2.seek(this.f11834 - 1);
                                                        randomAccessFile2.write(bArr2);
                                                        randomAccessFile2.close();
                                                    }
                                                    try {
                                                        this.f11833.onCreateFile(this.f11834, this.f11834);
                                                    } catch (Throwable unused9) {
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    randomAccessFile = randomAccessFile2;
                                                    j3 = j2;
                                                    th.printStackTrace();
                                                    if (q61Var != null) {
                                                    }
                                                    if (randomAccessFile != null) {
                                                    }
                                                    d43.m4405(m8251(), this.f11829, true);
                                                    str14 = this.f11842;
                                                    j4 = this.f11834;
                                                    j5 = this.O;
                                                    if (!d43.m4670(j4 - (j5 > j3 ? j5 : j3), str14)) {
                                                    }
                                                }
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        r56 = 0;
                                        q61Var = null;
                                    }
                                } catch (q80 e) {
                                    throw e;
                                }
                            } else {
                                str12 = str10;
                                str13 = str24;
                                z5 = z8;
                                j2 = 0;
                            }
                            m8257();
                            j = j2;
                        }
                        this.f11837 = 103;
                        long currentTimeMillis4 = System.currentTimeMillis() - this.f11838;
                        if (!this.f11843 && this.f11852 == 1) {
                            if (!this.f11833.isLowBattery(m8251())) {
                                throw new q80(148, m8251().getString(com.turbr00t.idm.R.string.download_stopped_battery_level_below_x, Integer.valueOf(d43.m4567(m8251()).f11160)));
                            }
                            if (this.f11833.isDataUsageExceededLimitInCurrentSession()) {
                                throw new q80(162, m8251().getString(com.turbr00t.idm.R.string.data_usage_exceeded_current_session_disable_limit_reset_session_or_increase_limit));
                            }
                            if (this.f11836 && !d43.m4288(m8251())) {
                                throw new q80(128, m8251().getString(com.turbr00t.idm.R.string.wifi_not_connected));
                            }
                        }
                        if (!z5) {
                            try {
                                try {
                                    if (!this.f11843 && this.f11852 == 1 && (downloadInfo2 = this.f11829) != null && downloadInfo2.getFinished() <= j) {
                                        d43.m4387(w52Var4);
                                        for (int i26 = 0; i26 < 222; i26++) {
                                            m8257();
                                            Thread.sleep(10L);
                                        }
                                    }
                                } catch (Throwable unused10) {
                                }
                            } catch (q80 e2) {
                                throw e2;
                            }
                        }
                        ?? r11 = this.f11833;
                        String str40 = this.f11827;
                        long j16 = this.f11834;
                        boolean z19 = r25 == 0 || z5;
                        String sb6 = sb2 != null ? null : sb2.toString();
                        int i27 = this.f11824;
                        int i28 = atomicInteger.get();
                        String sb7 = sb3.toString();
                        boolean mo8323 = w52Var4.mo8323();
                        String m44294 = d43.m4429(w52Var4.getAdditionalHeaders(), str27);
                        DownloadInfo downloadInfo21 = this.f11829;
                        r11.onConnected(str40, null, str5, currentTimeMillis4, j16, z19, str12, m4533, str13, contentEncoding, arrayList, r25, sb6, i27, str7, i8, i28, sb7, z17, d, mo8323, r36, r37, i23, str11, m44294, z18, downloadInfo21 == null ? downloadInfo21.getInitialUrl() : w52Var4.mo8317(), str9);
                    }
                } else if (!this.f11829.isM3u8() && (m4534 == null || m4534.m7021(false) <= 0)) {
                    throw new q80(172, m8251().getString(com.turbr00t.idm.R.string.file_deleted_resuming_will_corrupt));
                }
            }
            z4 = false;
            downloadInfo = this.f11829;
            if (downloadInfo != null) {
            }
            if (this.f11852 == 1) {
            }
            str12 = str10;
            str13 = str24;
            z5 = z8;
            j = 0;
            this.f11837 = 103;
            long currentTimeMillis42 = System.currentTimeMillis() - this.f11838;
            if (!this.f11843) {
                if (!this.f11833.isLowBattery(m8251())) {
                }
            }
            if (!z5) {
            }
            ?? r112 = this.f11833;
            String str402 = this.f11827;
            long j162 = this.f11834;
            if (r25 == 0) {
            }
            if (sb2 != null) {
            }
            int i272 = this.f11824;
            int i282 = atomicInteger.get();
            String sb72 = sb3.toString();
            boolean mo83232 = w52Var4.mo8323();
            String m442942 = d43.m4429(w52Var4.getAdditionalHeaders(), str27);
            DownloadInfo downloadInfo212 = this.f11829;
            r112.onConnected(str402, null, str5, currentTimeMillis42, j162, z19, str12, m4533, str13, contentEncoding, arrayList, r25, sb6, i272, str7, i8, i282, sb72, z17, d, mo83232, r36, r37, i23, str11, m442942, z18, downloadInfo212 == null ? downloadInfo212.getInitialUrl() : w52Var4.mo8317(), str9);
        } catch (Throwable unused11) {
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m8256(LinkedList linkedList, int i2) {
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ThreadInfo threadInfo = (ThreadInfo) it.next();
            if ((threadInfo.f1796 != 1 ? 2 : 1) == i2) {
                threadInfo.f1787 = 0L;
            }
        }
        synchronized (this.f11833) {
            if (!this.f11854) {
                t80.m9252().m9257().m7412(this.f11829.getUUID(), linkedList);
            }
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m8257() {
        if (isCanceled()) {
            throw new q80(107, m8251().getString(com.turbr00t.idm.R.string.connection_canceled));
        }
        if (m8252()) {
            throw new q80(106, m8251().getString(com.turbr00t.idm.R.string.connection_paused));
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m8258() {
        this.f11854 = true;
        this.f11850.set(true);
        this.f11837 = 107;
        this.f11855 = true;
        try {
            xm xmVar = (xm) this.f11848.get();
            if (xmVar != null) {
                xmVar.cancel();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(20:39|(1:41)(1:160)|42|(6:(2:44|(1:(3:52|53|54)(1:51)))(1:159)|76|77|(1:79)|80|(4:88|(1:90)(1:130)|91|(2:93|(2:124|125)(2:97|(8:99|100|(2:102|(2:104|(1:110))(3:111|112|113))|114|(1:116)(1:119)|117|118|54)(3:120|121|122)))(3:127|128|129))(3:84|85|86))|(1:56)(1:158)|57|(1:59)(1:157)|60|(2:153|154)|62|(1:64)(1:152)|65|66|67|(1:69)(1:146)|70|71|(1:73)|74|75) */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0334, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0335, code lost:
    
        r11 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0330, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0331, code lost:
    
        r11 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x047f, code lost:
    
        if (i.t80.m9252().m9257().m7417(r45.f11829.getDir(), r45.f11829.getName(), r45.f11829.getUUID(), r45.f11829.hasFlag(1)) != false) goto L173;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [i.nu] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r15v23 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r23v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r24v1 */
    /* JADX WARN: Type inference failed for: r24v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r24v3 */
    /* JADX WARN: Type inference failed for: r4v50, types: [java.lang.Object, i.nu] */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m8259(int i2) {
        long[] jArr;
        Throwable th;
        boolean z;
        LinkedList linkedList;
        boolean z2;
        int i3;
        String str;
        String str2;
        int i4;
        boolean z3;
        String str3;
        String str4;
        StringBuilder sb;
        AtomicBoolean atomicBoolean;
        ?? r11;
        ?? r24;
        String str5;
        ?? r23;
        w52 m4590;
        String str6;
        int i5;
        String str7 = this.f11827;
        String audioUri = this.f11829.getAudioUri();
        if (d43.m4749(str7) || d43.m4749(audioUri)) {
            throw new q80(R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu, m8251().getString(com.turbr00t.idm.R.string.av_links_missing));
        }
        long[] jArr2 = new long[3];
        long[] jArr3 = new long[3];
        int i6 = 2;
        int i7 = 1;
        if (this.f11843) {
            jArr = jArr2;
            th = null;
            z = true;
            linkedList = null;
        } else {
            linkedList = t80.m9252().m9257().m7402(this.f11829.getUUID());
            if (linkedList.isEmpty()) {
                jArr = jArr2;
                th = null;
                z = true;
            } else {
                for (Iterator it = linkedList.iterator(); it.hasNext(); it = it) {
                    ThreadInfo threadInfo = (ThreadInfo) it.next();
                    char c = threadInfo.f1796 == 1 ? (char) 1 : (char) 2;
                    jArr2[c] = jArr2[c] + threadInfo.f1788;
                    jArr3[c] = jArr3[c] + threadInfo.f1787;
                    jArr2 = jArr2;
                }
                jArr = jArr2;
                th = null;
                z = false;
            }
        }
        String str8 = this.f11839;
        if (d43.m4749(str8) && !d43.m4270(str7)) {
            str8 = d43.m4725(m8251()) ? d43.m4525(m8251()) : d43.m4573(m8251());
        }
        boolean z4 = !z && jArr3[2] >= jArr[2] && jArr3[1] >= jArr[1] && qc0.m8399(this.f11829.getCompletedOn(), new lx0(this.f11829.getDir(), this.f11829.getName()), jArr[2] + jArr[1]);
        int[] iArr = {2, 1};
        String str9 = str8;
        ?? r13 = th;
        int i8 = 0;
        while (i8 < i6) {
            int i9 = iArr[i8];
            StringBuilder sb2 = new StringBuilder();
            int i10 = i6;
            sb2.append(m8251().getString(i9 == i7 ? com.turbr00t.idm.R.string.av_audio_link : com.turbr00t.idm.R.string.av_video_link));
            sb2.append(": ");
            String sb3 = sb2.toString();
            try {
                if (z) {
                    z2 = z;
                } else {
                    z2 = z;
                    this.f11829.setAvTypeLength(i9, jArr[i9]);
                    long j = jArr[i9];
                    if (j > 0 && jArr3[i9] >= j) {
                        if (z4 || this.f11829.getAvTempFile(i9).m7014()) {
                            str2 = str7;
                            str3 = audioUri;
                            i5 = i8;
                            i4 = i7;
                            i8 = i5 + 1;
                            z = z2;
                            str7 = str2;
                            i7 = i4;
                            audioUri = str3;
                            i6 = 2;
                            r13 = r13;
                        } else {
                            m8256(linkedList, i9);
                            jArr3[i9] = 0;
                        }
                    }
                }
                if (atomicBoolean.get()) {
                    this.f11824 = 13;
                }
                if (m4590.mo8313() != 200 && m4590.mo8313() != 206) {
                    m4590.mo8318(m8251());
                    throw th;
                }
                ?? obj = new Object();
                ?? r9 = m4590.mo8313() == 206 ? i4 : 0;
                obj.f10367 = r9;
                obj.f10368 = d43.m4484(m4590, r9);
                String mo8325 = m4590.mo8325();
                String mo8315 = m4590.mo8315();
                i5 = i8;
                CharSequence[] charSequenceArr = new CharSequence[3];
                charSequenceArr[0] = sb;
                charSequenceArr[i4] = mo8325;
                charSequenceArr[i10] = mo8315;
                String m4429 = d43.m4429(charSequenceArr);
                String m4471 = d43.m4471(m4429, m4590, obj.f10368, i3);
                obj.f10369 = m4471;
                if (m4471.contains("text/html")) {
                    throw new q80(R.styleable.AppCompatTheme_windowActionBar, m8251().getString(com.turbr00t.idm.R.string.url_returned_webpage));
                }
                if (d43.m4266(obj.f10369) || d43.m4202(obj.f10369)) {
                    throw new q80(R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu, m8251().getString(com.turbr00t.idm.R.string.av_link_not_media_file));
                }
                if (obj.f10368 <= 0) {
                    throw new q80(R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu, m8251().getString(com.turbr00t.idm.R.string.av_link_size_unknown));
                }
                obj.f10366 = d43.m4536(m4429, m4590.header("Content-Disposition"), obj.f10369, this.f11831);
                obj.f10365 = m4590.mo8308(str6);
                d43.m4387(m4590);
                if (!z2) {
                    if (obj.f10368 != jArr[i9]) {
                        StringBuilder m10436 = zw1.m10436(sb3);
                        m10436.append(m8251().getString(com.turbr00t.idm.R.string.wrong_filesize_from_server));
                        throw new q80(R.styleable.AppCompatTheme_tooltipForegroundColor, m10436.toString());
                    }
                    if (obj.f10367 && jArr3[i9] > 0 && !this.f11829.getAvTempFile(i9).m7014()) {
                        m8256(linkedList, i9);
                        jArr3[i9] = 0;
                    }
                }
                this.f11829.setAvTypeLength(i9, obj.f10368).setAvTypeAcceptRanges(i9, obj.f10367);
                if (i9 == i10) {
                    str9 = obj.f10365;
                    r13 = obj;
                } else {
                    str9 = str6;
                    r13 = r13;
                }
                m8257();
                i8 = i5 + 1;
                z = z2;
                str7 = str2;
                i7 = i4;
                audioUri = str3;
                i6 = 2;
                r13 = r13;
            } catch (q80 e) {
                e = e;
                r11 = m4590;
                try {
                    int i11 = e.f12082;
                    if (i11 == 107 || i11 == 106) {
                        throw e;
                    }
                    int i12 = e.f12082;
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(sb3);
                    String str10 = e.f12081;
                    String message = e.getMessage();
                    CharSequence[] charSequenceArr2 = new CharSequence[2];
                    charSequenceArr2[0] = str10;
                    charSequenceArr2[i4] = message;
                    sb4.append(d43.m4429(charSequenceArr2));
                    q80 q80Var = new q80(i12, sb4.toString(), e);
                    q80Var.f12083 = e.f12083;
                    throw q80Var;
                } catch (Throwable th2) {
                    th = th2;
                    d43.m4387(r11);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                r11 = m4590;
                d43.m4387(r11);
                throw th;
            }
            if (i9 == i7) {
                str = audioUri;
                i3 = 3;
            } else {
                i3 = 4;
                str = str7;
            }
            String str11 = this.f11841;
            String str12 = this.f11847;
            String m4508 = d43.m4508(str);
            String m45082 = d43.m4508(str7);
            str2 = str7;
            CharSequence[] charSequenceArr3 = new CharSequence[i7];
            charSequenceArr3[0] = m45082;
            boolean m4273 = d43.m4273(m4508, charSequenceArr3);
            ?? cookies = m4273 ? this.f11829.getCookies() : th;
            if (d43.m4749(cookies)) {
                try {
                    cookies = d43.m4480(str);
                } catch (Throwable unused) {
                }
            }
            String str13 = cookies;
            i4 = i7;
            if (this.f11824 != 13) {
                String str14 = this.f11828;
                String str15 = this.f11823;
                z3 = m4273;
                str3 = audioUri;
                CharSequence[] charSequenceArr4 = new CharSequence[3];
                charSequenceArr4[0] = str14;
                charSequenceArr4[i4] = str15;
                charSequenceArr4[i10] = str;
                str4 = d43.m4429(charSequenceArr4);
            } else {
                z3 = m4273;
                str3 = audioUri;
                str4 = "";
            }
            String str16 = str4;
            sb = new StringBuilder();
            atomicBoolean = new AtomicBoolean(false);
            boolean z5 = this.f11835;
            if (z3) {
                str5 = str11;
                r23 = d43.m4455(str12, str11);
                r24 = str12;
            } else {
                Throwable th4 = th;
                r24 = th4;
                str5 = r24;
                r23 = th4;
            }
            String str17 = this.f11840;
            int i13 = d43.f4076;
            AtomicInteger atomicInteger = new AtomicInteger(0);
            AtomicReference atomicReference = this.f11848;
            Map map = this.f11845;
            if (!z3) {
                map = d43.m4523(map);
            }
            m4590 = d43.m4590(sb, str, z5, str13, r23, r24, str5, str9, str17, str16, i2, "bytes=0-", i13, true, atomicBoolean, atomicInteger, atomicReference, map);
            str6 = str9;
        }
        String str18 = str7;
        String str19 = audioUri;
        boolean z6 = z;
        int i14 = i7;
        String str20 = str9;
        long avTypeLength = this.f11829.getAvTypeLength(i14) + this.f11829.getAvTypeLength(2);
        boolean z7 = this.f11829.isAvTypeAcceptRanges(2) && this.f11829.isAvTypeAcceptRanges(i14);
        String cookies2 = this.f11829.getCookies();
        if (d43.m4749(cookies2)) {
            try {
                cookies2 = d43.m4480(str18);
            } catch (Throwable unused2) {
            }
        }
        String str21 = cookies2;
        String name = this.f11829.getName();
        String contentType = this.f11829.getContentType();
        int type = this.f11829.getType();
        if (!this.f11843) {
            if (z6 && r13 != 0) {
                String m44292 = d43.m4429(this.f11829.getName(), r13.f10366);
                String m44293 = d43.m4429(d43.m4542(r13.f10366, true), "mp4");
                int lastIndexOf = m44292.lastIndexOf(46);
                if (lastIndexOf != -1) {
                    String lowerCase = m44292.substring(lastIndexOf + 1).trim().toLowerCase(Locale.ROOT);
                    if (d43.m4397(lowerCase) || d43.m4735(lowerCase)) {
                        m44292 = m44292.substring(0, lastIndexOf);
                    }
                }
                String str22 = d43.m4519(m44292.trim(), ".") + "." + m44293;
                if (!str22.equals(this.f11829.getName())) {
                    this.f11829.setName(str22);
                }
                DownloadInfo downloadInfo = this.f11829;
                m8251();
                downloadInfo.setName(d43.m4506(this.f11829, false));
                if (d43.m4749(this.f11829.getContentType())) {
                    this.f11829.setContentType(r13.f10369);
                }
                if (this.f11829.getType() <= 0 || this.f11829.getType() == 7) {
                    DownloadInfo downloadInfo2 = this.f11829;
                    downloadInfo2.setType(d43.m4533(downloadInfo2.getName(), r13.f10369));
                    if (d43.m4494(m8251(), this.f11829.getDir(), this.f11829.isHidden())) {
                        String m4505 = d43.m4505(m8251(), d43.m4429(d43.m4567(m8251()).m7897(), d43.m4601()), this.f11829.getType(), this.f11829.isHidden());
                        if (!d43.m4273(m4505, this.f11829.getDir())) {
                            DownloadInfo downloadInfo3 = this.f11829;
                            d43.m4220(downloadInfo3.getDir(), downloadInfo3.getName(), true);
                            this.f11829.setDir(m4505);
                            DownloadInfo downloadInfo4 = this.f11829;
                            m8251();
                            downloadInfo4.setName(d43.m4506(this.f11829, false));
                        }
                    }
                }
                this.f11829.getAvTempFile(2).m7000();
                this.f11829.getAvTempFile(1).m7000();
            }
            this.f11829.setLength(avTypeLength);
            this.f11829.setAcceptRanges(z7);
            m8254(false);
            name = this.f11829.getName();
            contentType = this.f11829.getContentType();
            type = this.f11829.getType();
            if (this.f11833.isLowBattery(m8251())) {
                throw new q80(148, m8251().getString(com.turbr00t.idm.R.string.download_stopped_battery_level_below_x, Integer.valueOf(d43.m4567(m8251()).f11160)));
            }
            if (this.f11833.isDataUsageExceededLimitInCurrentSession()) {
                throw new q80(162, m8251().getString(com.turbr00t.idm.R.string.data_usage_exceeded_current_session_disable_limit_reset_session_or_increase_limit));
            }
        } else if (r13 != 0) {
            name = r13.f10366;
            contentType = r13.f10369;
            type = d43.m4533(name, contentType);
        }
        m8257();
        this.f11837 = 103;
        this.f11833.onConnected(str18, str19, str20, System.currentTimeMillis() - this.f11838, avTypeLength, z7, name, type, contentType, null, null, false, null, this.f11824, str21, 3, 0, null, false, 0.0d, false, false, true, 0, null, this.f11829.getAdditionalHeaders(), false, this.f11829.getInitialUrl(), null);
    }
}
