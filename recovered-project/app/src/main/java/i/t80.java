package i;

import android.Manifest;
import android.app.Activity;
import android.content.ClipDescription;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.widget.SeekBar;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.work.impl.foreground.SystemForegroundService;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.frostwire.jlibtorrent.AlertListener;
import com.frostwire.jlibtorrent.TorrentHandle;
import com.frostwire.jlibtorrent.TorrentInfo;
import com.frostwire.jlibtorrent.Vectors;
import com.frostwire.jlibtorrent.alerts.Alert;
import com.frostwire.jlibtorrent.alerts.AlertType;
import com.frostwire.jlibtorrent.alerts.MetadataReceivedAlert;
import com.frostwire.jlibtorrent.alerts.TorrentAlert;
import com.frostwire.jlibtorrent.swig.create_torrent;
import com.frostwire.jlibtorrent.swig.entry;
import com.frostwire.jlibtorrent.swig.ip_filter;
import com.frostwire.jlibtorrent.swig.torrent_alert;
import com.frostwire.jlibtorrent.swig.torrent_handle;
import com.turbr00t.idm.R;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.Downloader;
import idm.internet.download.manager.MainActivity;
import idm.internet.download.manager.TorrentDetails;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.security.NoSuchAlgorithmException;
import java.security.Signature;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class t80 implements d2, zf2, sh1, li1, g21, AlertListener {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static t80 f13857;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static volatile t80 f13858;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final Object f13859 = new Object();

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static t80 f13860;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static t80 f13861;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f13862;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Object f13863;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Object f13864;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Object f13865;

    public t80(int i2) {
        Object yn1Var;
        String str;
        this.f13862 = i2;
        if (i2 != 12) {
            if (i2 == 23) {
                this.f13863 = new HashSet(1);
                this.f13865 = new HashSet(1);
                this.f13864 = new ArrayList(1);
                synchronized (this) {
                    for (Field field : Manifest.permission.class.getFields()) {
                        try {
                            str = (String) field.get("");
                        } catch (IllegalAccessException unused) {
                            str = null;
                        }
                        ((HashSet) this.f13865).add(str);
                    }
                }
                return;
            }
            if (i2 != 15) {
                if (i2 != 16) {
                    this.f13864 = Collections.newSetFromMap(new ConcurrentHashMap());
                    this.f13865 = new ConcurrentHashMap();
                    return;
                }
                try {
                    this.f13863 = new IvParameterSpec(d43.m4340("BI-5+N13H864PxQU").getBytes("utf-8"));
                    this.f13865 = new SecretKeySpec(d43.m4340("IkxawnForuytConk").getBytes("utf-8"), "AES");
                    this.f13864 = Cipher.getInstance("AES/CBC/NoPadding");
                    return;
                } catch (UnsupportedEncodingException | NoSuchAlgorithmException | NoSuchPaddingException e) {
                    e.printStackTrace();
                    return;
                }
            }
            yn1Var = new AtomicBoolean(false);
        } else {
            yn1Var = new yn1(6);
        }
        this.f13863 = yn1Var;
    }

    public /* synthetic */ t80(int i2, boolean z) {
        this.f13862 = i2;
    }

    public t80(Context context, int i2) {
        this.f13862 = i2;
        if (i2 != 27) {
            this.f13864 = context.getApplicationContext();
            this.f13865 = new HashSet();
            this.f13863 = new HashMap();
        } else {
            this.f13864 = context;
            this.f13863 = lt2.m6888(context, "preferences");
            this.f13865 = lt2.m6888(context, "internal_preferences");
        }
    }

    public t80(Context context, LocationManager locationManager) {
        this.f13862 = 28;
        this.f13864 = new Object();
        this.f13863 = context;
        this.f13865 = locationManager;
    }

    public t80(Toolbar toolbar) {
        this.f13862 = 2;
        this.f13863 = toolbar;
        this.f13865 = toolbar.getNavigationIcon();
        this.f13864 = toolbar.getNavigationContentDescription();
    }

    public t80(SystemForegroundService systemForegroundService) {
        this.f13862 = 25;
        this.f13863 = new n81(systemForegroundService);
        this.f13865 = new Handler(Looper.getMainLooper());
    }

    public t80(ew ewVar) {
        this.f13862 = 3;
        this.f13863 = new ArrayList();
        this.f13865 = new Object();
        this.f13864 = ewVar;
    }

    public t80(p7 p7Var) {
        this.f13862 = 5;
        this.f13863 = p7Var;
        g20 g20Var = (g20) p7Var.f11548;
        g20Var.getClass();
        this.f13865 = new b22(g20Var);
        f20 f20Var = (f20) p7Var.f11545;
        f20Var.getClass();
        this.f13864 = new a22(f20Var);
    }

    public t80(p7 p7Var, hq hqVar, o10 o10Var, Set set) {
        this.f13862 = 11;
        this.f13863 = hqVar;
        this.f13865 = p7Var;
        this.f13864 = o10Var;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            m9265(str, 0, str.length(), 1, true, new ne0(str, 2));
        }
    }

    public /* synthetic */ t80(Object obj, Object obj2, Object obj3, int i2) {
        this.f13862 = i2;
        this.f13863 = obj;
        this.f13865 = obj2;
        this.f13864 = obj3;
    }

    public /* synthetic */ t80(Object obj, Object obj2, Object obj3, int i2, boolean z) {
        this.f13862 = i2;
        this.f13864 = obj;
        this.f13863 = obj2;
        this.f13865 = obj3;
    }

    public t80(String str) {
        this.f13862 = 22;
        fd1 fd1Var = new fd1(7, false);
        this.f13865 = fd1Var;
        this.f13864 = fd1Var;
        this.f13863 = str;
    }

    public t80(Signature signature) {
        this.f13862 = 13;
        this.f13863 = signature;
        this.f13865 = null;
        this.f13864 = null;
    }

    public t80(Matcher matcher, CharSequence charSequence) {
        this.f13862 = 20;
        charSequence.getClass();
        this.f13863 = matcher;
        this.f13865 = new nh1(this);
    }

    public t80(Cipher cipher) {
        this.f13862 = 13;
        this.f13865 = cipher;
        this.f13863 = null;
        this.f13864 = null;
    }

    public t80(Mac mac) {
        this.f13862 = 13;
        this.f13864 = mac;
        this.f13865 = null;
        this.f13863 = null;
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static boolean m9251(Editable editable, KeyEvent keyEvent, boolean z) {
        gw2[] gw2VarArr;
        if (!KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (selectionStart == -1 || selectionEnd == -1 || selectionStart != selectionEnd || (gw2VarArr = (gw2[]) editable.getSpans(selectionStart, selectionEnd, gw2.class)) == null || (gw2VarArr.length) <= 0) {
            return false;
        }
        for (gw2 gw2Var : gw2VarArr) {
            int spanStart = editable.getSpanStart(gw2Var);
            int spanEnd = editable.getSpanEnd(gw2Var);
            if (z) {
                if (spanStart == selectionStart) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
                if (selectionStart <= spanStart && selectionStart < spanEnd) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            } else {
                if (spanEnd == selectionStart) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
                if (selectionStart <= spanStart) {
                }
            }
        }
        return false;
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static t80 m9252() {
        t80 t80Var = f13857;
        if (t80Var == null) {
            synchronized (t80.class) {
                t80Var = f13857;
                if (t80Var == null) {
                    t80Var = new t80(0);
                    f13857 = t80Var;
                }
            }
        }
        return t80Var;
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static t80 m9253(Context context) {
        if (f13858 == null) {
            synchronized (f13859) {
                if (f13858 == null) {
                    f13858 = new t80(context, 1);
                }
            }
        }
        return f13858;
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static t80 m9254() {
        t80 t80Var = f13860;
        if (t80Var != null) {
            return t80Var;
        }
        t80 t80Var2 = new t80(23);
        f13860 = t80Var2;
        return t80Var2;
    }

    public boolean O(CharSequence charSequence, int i2, int i3, fw2 fw2Var) {
        if ((fw2Var.f5792 & 3) == 0) {
            o10 o10Var = (o10) this.f13864;
            sl1 m5452 = fw2Var.m5452();
            int m3971 = m5452.m3971(8);
            if (m3971 != 0) {
                ((ByteBuffer) m5452.f3721).getShort(m3971 + m5452.f3719);
            }
            o10Var.getClass();
            ThreadLocal threadLocal = o10.f10504;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i2 < i3) {
                sb.append(charSequence.charAt(i2));
                i2++;
            }
            TextPaint textPaint = o10Var.f10505;
            String sb2 = sb.toString();
            int i4 = tt1.f14246;
            boolean hasGlyph = textPaint.hasGlyph(sb2);
            int i5 = fw2Var.f5792 & 4;
            fw2Var.f5792 = hasGlyph ? i5 | 2 : i5 | 1;
        }
        return (fw2Var.f5792 & 3) == 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.frostwire.jlibtorrent.AlertListener
    public void alert(Alert alert) {
        create_torrent create_torrentVar;
        entry generate;
        torrent_handle handle = ((torrent_alert) ((TorrentAlert) alert).swig()).getHandle();
        String str = (String) this.f13863;
        if (str == null || !str.equalsIgnoreCase(z41.m10295(handle))) {
            return;
        }
        if (alert.type().equals(AlertType.METADATA_RECEIVED)) {
            TorrentHandle handle2 = ((MetadataReceivedAlert) alert).handle();
            byte[] bArr = null;
            TorrentInfo torrentInfo = handle2 != null ? handle2.torrentFile() : null;
            if (torrentInfo != null && (generate = (create_torrentVar = new create_torrent(torrentInfo.swig())).generate()) != null) {
                long size = generate.bencode().size();
                if (size > 0 && size <= 10485760) {
                    z41.m10299(create_torrentVar, handle2.swig());
                    entry generate2 = create_torrentVar.generate();
                    if (generate2 != null) {
                        bArr = Vectors.byte_vector2bytes(generate2.bencode());
                    }
                }
            }
            if (bArr != null) {
                ((byte[][]) this.f13865)[0] = bArr;
            }
        }
        ((CountDownLatch) this.f13864).countDown();
    }

    @Override // i.g21
    public ClipDescription getDescription() {
        return (ClipDescription) this.f13865;
    }

    @Override // i.zf2
    public fg2 getSource() {
        return (b22) this.f13865;
    }

    @Override // i.sh1
    public boolean isDisablePopup(View view) {
        return true;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        tb0 tb0Var;
        xg0 qb0Var;
        Downloader downloader;
        xg0 xg0Var;
        int length;
        int i2 = this.f13862;
        Object obj = this.f13864;
        int i3 = 0;
        int i4 = 1;
        if (i2 == 9) {
            tb0Var = (tb0) obj;
            ub0 ub0Var = (ub0) tb0Var.f13947;
            if (mi1Var.m7286() != 0) {
                if (mi1Var.m7286() == 1 || mi1Var.m7286() == 2) {
                    qb0Var = new qb0(this, ub0Var.f14548, mi1Var, i3);
                } else {
                    if (((String[]) this.f13865).length <= 4 || mi1Var.m7286() != 3) {
                        downloader = ub0Var.f14548;
                        idm.internet.download.manager.a.m10855(downloader.getApplicationContext(), tb0Var.f13942, true);
                        mi1Var.dismiss();
                        tb0Var.f13945.dismiss();
                        return;
                    }
                    qb0Var = new qb0(this, ub0Var.f14548, mi1Var, i4);
                }
                xg0Var = qb0Var;
            }
            ((nb0) this.f13863).mo1159(mi1Var);
            return;
        }
        if (i2 == 10) {
            tb0Var = (tb0) obj;
            bc0 bc0Var = (bc0) tb0Var.f13947;
            if (mi1Var.m7286() != 0) {
                if (mi1Var.m7286() == 1 || mi1Var.m7286() == 2) {
                    qb0Var = new yb0(this, bc0Var.f3147, mi1Var, i3);
                } else {
                    if (((String[]) this.f13865).length <= 4 || mi1Var.m7286() != 3) {
                        downloader = bc0Var.f3147;
                        idm.internet.download.manager.a.m10855(downloader.getApplicationContext(), tb0Var.f13942, true);
                        mi1Var.dismiss();
                        tb0Var.f13945.dismiss();
                        return;
                    }
                    qb0Var = new yb0(this, bc0Var.f3147, mi1Var, i4);
                }
                xg0Var = qb0Var;
            }
            ((nb0) this.f13863).mo1159(mi1Var);
            return;
        }
        if (i2 != 18) {
            TorrentDetails torrentDetails = (TorrentDetails) obj;
            torrentDetails.f18019.setDownLimit(d43.m4617(((SeekBar) this.f13863).getProgress(), false));
            torrentDetails.f18019.setUpLimit(d43.m4617(((SeekBar) this.f13865).getProgress(), true));
            Context applicationContext = torrentDetails.getApplicationContext();
            DownloadInfo downloadInfo = torrentDetails.f18019;
            kr2 kr2Var = DownloadService.f17625;
            DownloadService.m10576(downloadInfo.getUUID(), new Intent().putExtra("torrent_down_limit", downloadInfo.getDownLimitReal()).putExtra("torrent_up_limit", downloadInfo.getUpLimitReal()), applicationContext);
            torrentDetails.m10838();
            return;
        }
        MainActivity mainActivity = (MainActivity) obj;
        Integer[] m7287 = mi1Var.m7287();
        if (m7287 == null || (length = m7287.length) == 0) {
            new ei1(mainActivity).title(mainActivity.getString(R.string.title_error)).content(mainActivity.getString(R.string.no_option_selected)).positiveText(mainActivity.getString(R.string.close)).show();
            return;
        }
        mi1Var.dismiss();
        ArrayList arrayList = new ArrayList(length);
        while (i3 < length) {
            arrayList.add((Integer) ((HashMap) this.f13863).get(m7287[i3]));
            i3++;
        }
        xg0Var = new of1(this, mainActivity, arrayList);
        xg0Var.execute();
    }

    @Override // i.sh1
    public boolean showPopup(View view) {
        Activity activity = (Activity) this.f13863;
        idm.internet.download.manager.a.m10888(activity, activity.getString(R.string.select_language), false, (ArrayList) this.f13865, new bi1((MaterialBetterSpinner) this.f13864, 27));
        return true;
    }

    public String toString() {
        if (this.f13862 != 22) {
            return super.toString();
        }
        StringBuilder sb = new StringBuilder(32);
        sb.append((String) this.f13863);
        sb.append('{');
        fd1 fd1Var = (fd1) ((fd1) this.f13865).f5531;
        String str = "";
        while (fd1Var != null) {
            Object obj = fd1Var.f5530;
            sb.append(str);
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                String deepToString = Arrays.deepToString(new Object[]{obj});
                sb.append((CharSequence) deepToString, 1, deepToString.length() - 1);
            }
            fd1Var = (fd1) fd1Var.f5531;
            str = ", ";
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // com.frostwire.jlibtorrent.AlertListener
    public int[] types() {
        return lc1.f8933;
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public void m9255(Bundle bundle) {
        HashSet hashSet = (HashSet) this.f13865;
        String string = ((Context) this.f13864).getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (b21.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    m9256((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public Object m9256(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.f13863;
        if (ji.m6290()) {
            try {
                Trace.beginSection(ji.m6280(cls.getSimpleName()));
            } finally {
                Trace.endSection();
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        if (hashMap.containsKey(cls)) {
            obj = hashMap.get(cls);
        } else {
            hashSet.add(cls);
            try {
                b21 b21Var = (b21) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> dependencies = b21Var.dependencies();
                if (!dependencies.isEmpty()) {
                    for (Class cls2 : dependencies) {
                        if (!hashMap.containsKey(cls2)) {
                            m9256(cls2, hashSet);
                        }
                    }
                }
                obj = b21Var.mo2277((Context) this.f13864);
                hashSet.remove(cls);
                hashMap.put(cls, obj);
            } catch (Throwable th) {
                throw new RuntimeException(th);
            }
        }
        return obj;
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public mz m9257() {
        if (((mz) this.f13863) == null) {
            this.f13863 = mz.m7342(d43.f4112);
        }
        return (mz) this.f13863;
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public void m9258(String str) {
        ((mz) this.f13863).m7375(str);
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public void m9259(ArrayList arrayList) {
        ((mz) this.f13863).m7370(arrayList);
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public boolean m9260(String str, boolean z) {
        qc0 qc0Var;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f13865;
        if (((Set) this.f13864).contains(str)) {
            return false;
        }
        if (!concurrentHashMap.containsKey(str) || (qc0Var = (qc0) concurrentHashMap.get(str)) == null) {
            return true;
        }
        if (qc0Var.m8448() || z) {
            return false;
        }
        jk.m6318("Downloader instance with same tag has not been destroyed!");
        return false;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public void m9261(DownloadService downloadService, rd0 rd0Var, String str, ym ymVar) {
        int i2 = 0;
        if (m9260(str, false)) {
            qc0 qc0Var = new qc0(downloadService, rd0Var, new yy(ymVar), (mz) this.f13863, str, this);
            ((ConcurrentHashMap) this.f13865).put(str, qc0Var);
            qc0Var.m8407(new mc0(qc0Var, i2));
        }
    }

    @Override // i.zf2
    /* renamed from: ۦۖۜ */
    public nf2 mo8085() {
        return (a22) this.f13864;
    }

    @Override // i.d2
    /* renamed from: ۦۖ۠ */
    public Context mo4188() {
        return ((Toolbar) this.f13863).getContext();
    }

    @Override // i.d2
    /* renamed from: ۦۖۡ */
    public void mo4189(Drawable drawable, int i2) {
        ((Toolbar) this.f13863).setNavigationIcon(drawable);
        mo4190(i2);
    }

    @Override // i.g21
    /* renamed from: ۦۖۢ */
    public Uri mo5256() {
        return (Uri) this.f13864;
    }

    @Override // i.d2
    /* renamed from: ۦۖۤ */
    public void mo4190(int i2) {
        Toolbar toolbar = (Toolbar) this.f13863;
        if (i2 == 0) {
            toolbar.setNavigationContentDescription((CharSequence) this.f13864);
        } else {
            toolbar.setNavigationContentDescription(i2);
        }
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public qt2 m9262() {
        return new qt2(this, (Context) this.f13864);
    }

    @Override // i.g21
    /* renamed from: ۦۖۦ */
    public Object mo5257() {
        return null;
    }

    @Override // i.d2
    /* renamed from: ۦۖۧ */
    public Drawable mo4191() {
        return (Drawable) this.f13865;
    }

    @Override // i.g21
    /* renamed from: ۦۖۨ */
    public Uri mo5258() {
        return (Uri) this.f13863;
    }

    @Override // i.d2
    /* renamed from: ۦۖ۫ */
    public boolean mo4192() {
        return true;
    }

    @Override // i.g21
    /* renamed from: ۦۖ۬ */
    public void mo5259() {
    }

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public synchronized void m9263(Activity activity, String[] strArr, fv1 fv1Var) {
        if (activity != null) {
            synchronized (this) {
                if (fv1Var != null) {
                    try {
                        fv1Var.registerPermissions(strArr);
                        ((ArrayList) this.f13864).add(new WeakReference(fv1Var));
                    } finally {
                    }
                }
                ArrayList m9275 = m9275(activity, strArr, fv1Var);
                if (m9275.isEmpty()) {
                    synchronized (this) {
                        try {
                            Iterator it = ((ArrayList) this.f13864).iterator();
                            while (it.hasNext()) {
                                WeakReference weakReference = (WeakReference) it.next();
                                if (weakReference.get() == fv1Var || weakReference.get() == null) {
                                    it.remove();
                                }
                            }
                        } finally {
                        }
                    }
                } else {
                    String[] strArr2 = (String[]) m9275.toArray(new String[m9275.size()]);
                    ((HashSet) this.f13863).addAll(m9275);
                    q2.m8304(activity, strArr2, 1);
                }
            }
        }
    }

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public void m9264(c81 c81Var) {
        od2 od2Var = (od2) this.f13864;
        if (od2Var != null) {
            od2Var.run();
        }
        od2 od2Var2 = new od2((n81) this.f13863, c81Var);
        this.f13864 = od2Var2;
        ((Handler) this.f13865).postAtFrontOfQueue(od2Var2);
    }

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public Object m9265(CharSequence charSequence, int i2, int i3, int i4, boolean z, lf0 lf0Var) {
        int i5;
        char c;
        mf0 mf0Var = new mf0((ul1) ((p7) this.f13865).f11548);
        int i6 = 0;
        boolean z2 = true;
        int codePointAt = Character.codePointAt(charSequence, i2);
        int i7 = i2;
        loop0: while (true) {
            i5 = i7;
            while (i5 < i3 && i6 < i4 && z2) {
                SparseArray sparseArray = ((ul1) mf0Var.f9597).f14745;
                ul1 ul1Var = sparseArray == null ? null : (ul1) sparseArray.get(codePointAt);
                if (mf0Var.f9601 != 2) {
                    if (ul1Var != null) {
                        mf0Var.f9601 = 2;
                        mf0Var.f9597 = ul1Var;
                        mf0Var.f9602 = 1;
                        c = 2;
                    }
                    mf0Var.m7215();
                    c = 1;
                } else {
                    if (ul1Var != null) {
                        mf0Var.f9597 = ul1Var;
                        mf0Var.f9602++;
                    } else {
                        if (codePointAt != 65038) {
                            if (codePointAt != 65039) {
                                ul1 ul1Var2 = (ul1) mf0Var.f9597;
                                if (ul1Var2.f14744 != null) {
                                    if (mf0Var.f9602 == 1) {
                                        if (mf0Var.m7217()) {
                                            ul1Var2 = (ul1) mf0Var.f9597;
                                        }
                                    }
                                    mf0Var.f9598 = ul1Var2;
                                    mf0Var.m7215();
                                    c = 3;
                                }
                            }
                        }
                        mf0Var.m7215();
                        c = 1;
                    }
                    c = 2;
                }
                mf0Var.f9600 = codePointAt;
                if (c == 1) {
                    i5 = Character.charCount(Character.codePointAt(charSequence, i7)) + i7;
                    if (i5 < i3) {
                        codePointAt = Character.codePointAt(charSequence, i5);
                    }
                } else if (c == 2) {
                    i5 += Character.charCount(codePointAt);
                    if (i5 < i3) {
                        codePointAt = Character.codePointAt(charSequence, i5);
                    }
                } else if (c == 3) {
                    if (z || !O(charSequence, i7, i5, ((ul1) mf0Var.f9598).f14744)) {
                        z2 = lf0Var.mo6762(charSequence, i7, i5, ((ul1) mf0Var.f9598).f14744);
                        i6++;
                    }
                }
                i7 = i5;
            }
        }
        if (mf0Var.f9601 == 2 && ((ul1) mf0Var.f9597).f14744 != null && ((mf0Var.f9602 > 1 || mf0Var.m7217()) && i6 < i4 && z2 && (z || !O(charSequence, i7, i5, ((ul1) mf0Var.f9597).f14744)))) {
            lf0Var.mo6762(charSequence, i7, i5, ((ul1) mf0Var.f9597).f14744);
        }
        return lf0Var.mo6763();
    }

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public void m9266() {
        Iterator it = ((ConcurrentHashMap) this.f13865).values().iterator();
        while (it.hasNext()) {
            for (pa0 pa0Var : ((qc0) it.next()).f12192) {
                pa0Var.f11598.set(true);
                d43.m4387(pa0Var.f11603);
            }
        }
    }

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public void m9267() {
        Iterator it = ((ConcurrentHashMap) this.f13865).values().iterator();
        while (it.hasNext()) {
            for (pa0 pa0Var : ((qc0) it.next()).f12192) {
                pa0Var.f11596.set(true);
                d43.m4387(pa0Var.f11603);
            }
        }
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public void m9268(DownloadService downloadService, rd0 rd0Var, boolean z, boolean z2, String str, ym ymVar) {
        if (m9260(str, false)) {
            qc0 qc0Var = new qc0(downloadService, rd0Var, new yy(ymVar), (mz) this.f13863, str, this);
            DownloadInfo downloadInfo = (DownloadInfo) rd0Var.f12875;
            ((ConcurrentHashMap) this.f13865).put(str, qc0Var);
            int originalState = downloadInfo.isMergeStateOriginalAny(true) ? downloadInfo.getOriginalState() : downloadInfo.getState();
            if (qc0Var.f12194.isAudioVideo()) {
                qc0Var.m8456(originalState);
            } else {
                qc0Var.m8407(new nc0(qc0Var, originalState, z, z2));
            }
        }
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public void m9269() {
        Iterator it = ((ConcurrentHashMap) this.f13865).values().iterator();
        while (it.hasNext()) {
            for (pa0 pa0Var : ((qc0) it.next()).f12192) {
                pa0Var.f11595.set(true);
                if (!pa0Var.f11593.isWifiOk(pa0Var.m8151())) {
                    d43.m4387(pa0Var.f11603);
                }
            }
        }
    }

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public synchronized void m9270(String[] strArr, int[] iArr) {
        int i2;
        int length = strArr.length;
        if (iArr.length < length) {
            length = iArr.length;
        }
        Iterator it = ((ArrayList) this.f13864).iterator();
        while (true) {
            i2 = 0;
            if (!it.hasNext()) {
                break;
            }
            fv1 fv1Var = (fv1) ((WeakReference) it.next()).get();
            while (i2 < length) {
                if (fv1Var == null || fv1Var.onResult(strArr[i2], iArr[i2])) {
                    it.remove();
                    break;
                }
                i2++;
            }
        }
        while (i2 < length) {
            ((HashSet) this.f13863).remove(strArr[i2]);
            i2++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009a A[Catch: all -> 0x00b0, TryCatch #0 {all -> 0x00b0, blocks: (B:34:0x004a, B:17:0x004d, B:20:0x0070, B:21:0x0091, B:22:0x0094, B:24:0x009a, B:25:0x00a3, B:30:0x0079, B:32:0x0085), top: B:33:0x004a }] */
    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m9271(h31 h31Var, String str) {
        boolean isEmpty;
        boolean m5711;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.f13863;
        if (str == null) {
            if (atomicBoolean.get()) {
                return;
            }
            if (!d43.m4567(d43.f4112).f11102) {
                this.f13865 = null;
                atomicBoolean.set(true);
                isEmpty = TextUtils.isEmpty((String) this.f13865);
                ip_filter ip_filterVar = (ip_filter) this.f13864;
                if (!isEmpty) {
                    if (ip_filterVar != null) {
                        ip_filterVar.delete();
                        this.f13864 = null;
                    }
                    ((DownloadService) h31Var).m10630((String) this.f13865, true);
                    return;
                }
                if (ip_filterVar != null) {
                    try {
                        ip_filterVar.delete();
                    } catch (Throwable unused) {
                        return;
                    }
                }
                this.f13864 = new ip_filter();
                AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
                String str2 = (String) this.f13865;
                Locale locale = Locale.ROOT;
                boolean endsWith = str2.toLowerCase(locale).endsWith(".dat");
                String str3 = (String) this.f13865;
                if (!endsWith) {
                    if (str3.toLowerCase(locale).endsWith(".p2p")) {
                        m5711 = h01.m5711((String) this.f13865, (ip_filter) this.f13864);
                    }
                    if (!atomicBoolean2.get()) {
                        ((ip_filter) this.f13864).delete();
                        this.f13864 = null;
                    }
                    DownloadService downloadService = (DownloadService) h31Var;
                    downloadService.m10630((String) this.f13865, atomicBoolean2.get());
                    return;
                }
                m5711 = h01.m5709(str3, (ip_filter) this.f13864);
                atomicBoolean2.set(m5711);
                if (!atomicBoolean2.get()) {
                }
                DownloadService downloadService2 = (DownloadService) h31Var;
                downloadService2.m10630((String) this.f13865, atomicBoolean2.get());
                return;
            }
            str = d43.m4567(d43.f4112).f11103;
        }
        this.f13865 = str;
        atomicBoolean.set(true);
        isEmpty = TextUtils.isEmpty((String) this.f13865);
        ip_filter ip_filterVar2 = (ip_filter) this.f13864;
        if (!isEmpty) {
        }
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public List m9272() {
        if (((mh1) this.f13864) == null) {
            this.f13864 = new mh1(this);
        }
        mh1 mh1Var = (mh1) this.f13864;
        mh1Var.getClass();
        return mh1Var;
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public boolean m9273(String str) {
        qc0 qc0Var;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f13865;
        if (((Set) this.f13864).contains(str)) {
            return true;
        }
        try {
            if (concurrentHashMap.containsKey(str) && (qc0Var = (qc0) concurrentHashMap.get(str)) != null) {
                if (qc0Var.m8448()) {
                    return true;
                }
                qc0Var.m8447();
                concurrentHashMap.remove(str, qc0Var);
            }
            return false;
        } catch (Throwable unused) {
            return concurrentHashMap.containsKey(str);
        }
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public boolean m9274(int i2, sg sgVar, dw dwVar) {
        rg rgVar = (rg) this.f13865;
        cw[] cwVarArr = dwVar.f4674;
        int[] iArr = dwVar.f4666;
        rgVar.f12917 = cwVarArr[0];
        rgVar.f12916 = cwVarArr[1];
        rgVar.f12918 = dwVar.m4940();
        rgVar.f12911 = dwVar.m4945();
        rgVar.f12912 = false;
        rgVar.f12913 = i2;
        cw cwVar = rgVar.f12917;
        cw cwVar2 = cw.f3901;
        boolean z = cwVar == cwVar2;
        boolean z2 = rgVar.f12916 == cwVar2;
        boolean z3 = z && dwVar.f4677 > 0.0f;
        boolean z4 = z2 && dwVar.f4677 > 0.0f;
        cw cwVar3 = cw.f3898;
        if (z3 && iArr[0] == 4) {
            rgVar.f12917 = cwVar3;
        }
        if (z4 && iArr[1] == 4) {
            rgVar.f12916 = cwVar3;
        }
        ((androidx.constraintlayout.widget.b) sgVar).m2206(dwVar, rgVar);
        dwVar.m4975(rgVar.f12909);
        dwVar.m4978(rgVar.f12910);
        dwVar.f4656 = rgVar.f12915;
        dwVar.m4958(rgVar.f12914);
        rgVar.f12913 = 0;
        return rgVar.f12912;
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public ArrayList m9275(Activity activity, String[] strArr, fv1 fv1Var) {
        cv1 cv1Var;
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            if (((HashSet) this.f13865).contains(str)) {
                if (ContextCompat.checkSelfPermission(activity, str) != 0) {
                    if (!((HashSet) this.f13863).contains(str)) {
                        arrayList.add(str);
                    }
                } else if (fv1Var != null) {
                    cv1Var = cv1.f3893;
                    fv1Var.onResult(str, cv1Var);
                }
            } else if (fv1Var != null) {
                cv1Var = cv1.f3896;
                fv1Var.onResult(str, cv1Var);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public ArrayList m9276(String str) {
        Throwable th;
        Cursor cursor;
        Cursor cursor2;
        om2 om2Var = (om2) ((mz) this.f13863).f9939;
        om2Var.getClass();
        ?? r0 = 0;
        r0 = 0;
        r0 = 0;
        try {
            if (d43.m4749(str)) {
                r0 = new ArrayList(0);
            } else {
                cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select tag, length from downloads where upper(name) = ? order by torrent_finished desc", new String[]{str.toUpperCase(Locale.ROOT)});
                try {
                    ArrayList arrayList = new ArrayList(cursor.getCount());
                    while (cursor.moveToNext()) {
                        arrayList.add(new zi2(cursor.getString(cursor.getColumnIndex("tag")), cursor.getLong(cursor.getColumnIndex("length"))));
                    }
                    d43.m4385(cursor);
                    r0 = arrayList;
                } catch (Exception unused) {
                    d43.m4385(cursor);
                    return r0;
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = cursor;
                    d43.m4385(cursor2);
                    throw th;
                }
            }
        } catch (Exception unused2) {
            cursor = r0;
        } catch (Throwable th3) {
            th = th3;
            cursor2 = r0;
        }
        return r0;
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public TreeMap m9277(String str) {
        om2 om2Var = (om2) ((mz) this.f13863).f9939;
        om2Var.getClass();
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        Cursor cursor = null;
        try {
        } catch (Exception unused) {
        } catch (Throwable th) {
            d43.m4385(cursor);
            throw th;
        }
        if (!d43.m4749(str)) {
            cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select tag, name, length from downloads where upper(path) = ?", new String[]{str.toUpperCase(Locale.ROOT)});
            while (cursor.moveToNext()) {
                String string = cursor.getString(cursor.getColumnIndex("name"));
                if (!TextUtils.isEmpty(string)) {
                    treeMap.put(string, new zi2(cursor.getString(cursor.getColumnIndex("tag")), cursor.getLong(cursor.getColumnIndex("length"))));
                }
            }
            d43.m4385(cursor);
        }
        return treeMap;
    }

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public void m9278(ew ewVar) {
        ArrayList arrayList = (ArrayList) this.f13863;
        arrayList.clear();
        int size = ewVar.f5226.size();
        for (int i2 = 0; i2 < size; i2++) {
            dw dwVar = (dw) ewVar.f5226.get(i2);
            cw[] cwVarArr = dwVar.f4674;
            cw cwVar = cwVarArr[0];
            cw cwVar2 = cw.f3901;
            if (cwVar == cwVar2 || cwVarArr[1] == cwVar2) {
                arrayList.add(dwVar);
            }
        }
        ewVar.f5245.f3546 = true;
    }

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public void m9279(int i2, String str) {
        mz mzVar = (mz) this.f13863;
        synchronized (mzVar) {
            ((cz) ((om2) mzVar.f9939).f10826).getWritableDatabase().execSQL("update downloads set scheduled = ? where upper(tag) = ?", new Object[]{Integer.valueOf(i2), str.toUpperCase(Locale.ROOT)});
        }
    }

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public void m9280(ew ewVar, int i2, int i3, int i4) {
        int i5 = ewVar.f4669;
        int i6 = ewVar.f4700;
        ewVar.f4669 = 0;
        ewVar.f4700 = 0;
        ewVar.m4975(i3);
        ewVar.m4978(i4);
        if (i5 < 0) {
            ewVar.f4669 = 0;
        } else {
            ewVar.f4669 = i5;
        }
        if (i6 < 0) {
            ewVar.f4700 = 0;
        } else {
            ewVar.f4700 = i6;
        }
        ew ewVar2 = (ew) this.f13864;
        ewVar2.f5241 = i2;
        ewVar2.m5213();
    }

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public void m9281(List list) {
        mz mzVar = (mz) this.f13863;
        synchronized (mzVar) {
            ((om2) mzVar.f9939).m7737(list);
        }
    }
}
