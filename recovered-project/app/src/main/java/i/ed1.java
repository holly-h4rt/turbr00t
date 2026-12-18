package i;

import android.os.Build;
import android.util.Patterns;
import android.view.View;
import android.view.WindowInsetsController;
import androidx.core.widget.NestedScrollView;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.util.PosixCalls;
import com.frostwire.jlibtorrent.AlertListener;
import com.frostwire.jlibtorrent.ErrorCode;
import com.frostwire.jlibtorrent.Sha1Hash;
import com.frostwire.jlibtorrent.Sha256Hash;
import com.frostwire.jlibtorrent.TorrentFlags;
import com.frostwire.jlibtorrent.TorrentHandle;
import com.frostwire.jlibtorrent.TorrentStatus;
import com.frostwire.jlibtorrent.Vectors;
import com.frostwire.jlibtorrent.alerts.Alert;
import com.frostwire.jlibtorrent.alerts.AlertType;
import com.frostwire.jlibtorrent.alerts.FileErrorAlert;
import com.frostwire.jlibtorrent.alerts.MetadataReceivedAlert;
import com.frostwire.jlibtorrent.alerts.SaveResumeDataAlert;
import com.frostwire.jlibtorrent.alerts.StateUpdateAlert;
import com.frostwire.jlibtorrent.alerts.TorrentAlert;
import com.frostwire.jlibtorrent.swig.create_torrent;
import com.frostwire.jlibtorrent.swig.entry;
import com.frostwire.jlibtorrent.swig.status_flags_t;
import com.frostwire.jlibtorrent.swig.torrent_flags_t;
import idm.internet.download.manager.SavedPasswords;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ed1 implements li1, p80, ae0, l2, y60, sy1, bc2, nh0, o72, AlertListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f4995;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Object f4996;

    public ed1(int i2) {
        this.f4995 = i2;
        if (i2 == 14) {
            this.f4996 = new LinkedHashSet();
            return;
        }
        String[] strArr = {"^(\\d{1,3})\\.(\\d{1,3})\\.(\\d{1,3})\\.(\\d{1,3})$"};
        this.f4996 = new Pattern[1];
        for (int i3 = 0; i3 < 1; i3++) {
            String str = strArr[i3];
            if (str == null || str.length() == 0) {
                jk.m6316(f30.m5269(i3, "Regular expression[", "] is missing"));
                throw null;
            }
            ((Pattern[]) this.f4996)[i3] = Pattern.compile(strArr[i3], 0);
        }
    }

    public /* synthetic */ ed1(int i2, boolean z) {
        this.f4995 = i2;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [i.qr0, i.dg2] */
    public ed1(View view) {
        qr0 qr0Var;
        this.f4995 = 19;
        if (Build.VERSION.SDK_INT >= 30) {
            ?? qr0Var2 = new qr0(view);
            qr0Var2.f4449 = view;
            qr0Var = qr0Var2;
        } else {
            qr0Var = new qr0(view);
        }
        this.f4996 = qr0Var;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [i.qr0, i.dg2, java.lang.Object] */
    public ed1(WindowInsetsController windowInsetsController) {
        this.f4995 = 19;
        ?? qr0Var = new qr0(null);
        qr0Var.f4450 = windowInsetsController;
        this.f4996 = qr0Var;
    }

    public ed1(k81 k81Var) {
        this.f4995 = 29;
        this.f4996 = new WeakReference(k81Var);
    }

    public ed1(nk2 nk2Var) {
        this.f4995 = 22;
        nk2Var.getClass();
        this.f4996 = nk2Var;
    }

    public ed1(ue3 ue3Var) {
        this.f4995 = 25;
        this.f4996 = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), ue3Var);
    }

    public /* synthetic */ ed1(Object obj, int i2) {
        this.f4995 = i2;
        this.f4996 = obj;
    }

    public ed1(String str) {
        this.f4995 = 20;
        this.f4996 = Patterns.WEB_URL.matcher(str != null ? str.replace("(", "@______@_____@").replace(")", "@_____@____@").replace("[", "@_@_@").replace("]", "@__@__@").replace("{", "@___@___@").replace("}", "@____@___@").replace("<", "@_______@______@").replace(">", "@________@_______@").replace("|", "@_________@________@") : "");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:72:0x00e1. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.frostwire.jlibtorrent.AlertListener
    public void alert(Alert alert) {
        int[] iArr;
        int i2;
        yq2 yq2Var;
        TorrentHandle m10293;
        kr2 kr2Var;
        byte[] bArr;
        ed1 ed1Var;
        boolean contains;
        Boolean bool;
        try {
            iArr = cr2.f3832;
            i2 = iArr[alert.type().ordinal()];
            bool = null;
            bool = null;
            bool = null;
            bool = null;
            bArr = null;
            bArr = null;
            bArr = null;
        } catch (Throwable unused) {
        }
        if (i2 == 1) {
            TorrentHandle handle = ((TorrentAlert) alert).handle();
            String m10295 = handle != null ? z41.m10295(handle.swig()) : "";
            if (d43.m4749(m10295)) {
                return;
            }
            yq2Var = (yq2) ((kr2) this.f4996).f8549.m6134(m10295);
            m10293 = z41.m10293((kr2) this.f4996, m10295);
            if (yq2Var == null || m10293 == null) {
                return;
            }
            if (yq2Var.f16940 == null) {
                yq2Var.f16940 = m10293;
            }
            try {
                if (m10293.status(a43.f2511).isFinished()) {
                    if (yq2Var.m10193(null, null)) {
                        yq2Var.m10183(true);
                        return;
                    }
                    kr2Var = (kr2) this.f4996;
                    yq2 yq2Var2 = yq2Var;
                    kr2Var.m6607(yq2Var2, m10293, yq2Var2.f16933, yq2Var2.f16928);
                    return;
                }
                if (yq2Var.f16933.getTorrent().isNewTorrent()) {
                    yq2Var.f16933.getTorrent().setNewTorrent(false);
                    if (yq2Var.f16933.getTorrent().getNewTrackers() == null && d43.m4567(((kr2) this.f4996).f8555).m7902() != null) {
                        yq2Var.m10196(d43.m4567(((kr2) this.f4996).f8555).m7902());
                    }
                }
                if (yq2Var.f16933.getTorrent().getNewTrackers() != null) {
                    yq2Var.m10184();
                    if (((kr2) this.f4996).f8556 != null) {
                        ((kr2) this.f4996).f8556.m10645(yq2Var);
                    }
                }
                yq2Var.m10186(yq2Var.f16933.getDownLimitScheduler());
                yq2Var.m10201(yq2Var.f16933.getUpLimit());
                boolean isSequential = yq2Var.f16933.getTorrent().isSequential();
                boolean z = d43.m4567(((kr2) this.f4996).f8555).f11113;
                d43.O(m10293, new torrent_flags_t[]{TorrentFlags.AUTO_MANAGED, isSequential ? null : TorrentFlags.SEQUENTIAL_DOWNLOAD, z ? TorrentFlags.DISABLE_PEX : null}, new torrent_flags_t[]{isSequential ? TorrentFlags.SEQUENTIAL_DOWNLOAD : null, z ? null : TorrentFlags.DISABLE_PEX});
                m10293.resume();
                yq2Var.m10199(false);
                if (((kr2) this.f4996).f8556 != null) {
                    ((kr2) this.f4996).f8556.m10622(yq2Var, yq2Var.f16928);
                }
                if (yq2Var.f16927) {
                    yq2Var.f16927 = false;
                    yq2Var.m10197(false);
                    return;
                }
                return;
            } finally {
            }
        }
        if (i2 == 2) {
            try {
                MetadataReceivedAlert metadataReceivedAlert = (MetadataReceivedAlert) alert;
                TorrentHandle handle2 = metadataReceivedAlert.handle();
                String m102952 = handle2 == null ? "" : z41.m10295(handle2.swig());
                if (d43.m4749(m102952)) {
                    return;
                }
                String m4643 = d43.m4643(((kr2) this.f4996).f8555, m102952);
                if (!d43.m4749(m4643)) {
                    lx0 lx0Var = new lx0(m4643);
                    if (!lx0Var.m7014()) {
                        File file = lx0Var.f9191;
                        if (metadataReceivedAlert.handle() != null && metadataReceivedAlert.handle().torrentFile() != null) {
                            TorrentHandle handle3 = metadataReceivedAlert.handle();
                            create_torrent create_torrentVar = new create_torrent(handle3.torrentFile().swig());
                            z41.m10299(create_torrentVar, handle3.swig());
                            entry generate = create_torrentVar.generate();
                            if (generate != null) {
                                bArr = Vectors.byte_vector2bytes(generate.bencode());
                            }
                        }
                        lx0.m6981(file, bArr);
                    }
                }
                if (((kr2) this.f4996).f8556 != null) {
                    ((kr2) this.f4996).f8556.getClass();
                    return;
                }
                return;
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        }
        if (alert.type() == AlertType.STATE_UPDATE) {
            m5111((StateUpdateAlert) alert);
            return;
        }
        if (alert instanceof TorrentAlert) {
            TorrentHandle handle4 = ((TorrentAlert) alert).handle();
            String m102953 = handle4 != null ? z41.m10295(handle4.swig()) : "";
            if (d43.m4749(m102953)) {
                return;
            }
            yq2Var = (yq2) ((kr2) this.f4996).f8549.m6134(m102953);
            TorrentHandle m102932 = (yq2Var == null || yq2Var.f16940 == null) ? z41.m10293((kr2) this.f4996, m102953) : null;
            if (yq2Var == null) {
                if (m102932 != null) {
                    try {
                        try {
                            if (!d43.m4346(m102932.status(a43.f2511))) {
                                ((kr2) this.f4996).remove(m102932);
                            }
                            m102932.swig().delete();
                            return;
                        } finally {
                        }
                    } catch (Throwable th2) {
                        m102932.swig().delete();
                        throw th2;
                    }
                }
                return;
            }
            TorrentHandle torrentHandle = yq2Var.f16940;
            if (torrentHandle == null && m102932 != null) {
                yq2Var.f16940 = m102932;
                torrentHandle = m102932;
            }
            if (torrentHandle == null) {
                if (m102932 != null) {
                    try {
                        if (d43.m4346(m102932.status(a43.f2511))) {
                            return;
                        }
                        ((kr2) this.f4996).remove(m102932);
                        return;
                    } finally {
                    }
                }
                return;
            }
            if (alert.type() == AlertType.SESSION_STATS) {
                yq2Var.m10199(((kr2) this.f4996).m6621(yq2Var));
                if (((kr2) this.f4996).f8556 == null) {
                    return;
                } else {
                    ed1Var = this;
                }
            } else {
                switch (iArr[alert.type().ordinal()]) {
                    case 3:
                        ed1Var = this;
                        yq2Var.m10199(((kr2) ed1Var.f4996).m6621(yq2Var));
                        if (((kr2) ed1Var.f4996).f8556 == null) {
                            return;
                        }
                        break;
                    case 4:
                        yq2Var.m10199(true);
                        yq2Var.m10183(true);
                        if (d43.m4567(((kr2) this.f4996).f8555).f11075) {
                            yq2Var.f16936 = true;
                            if (((kr2) this.f4996).f8556 != null) {
                                ((kr2) this.f4996).f8556.m10646(yq2Var, yq2Var.f16928);
                                return;
                            }
                            return;
                        }
                        return;
                    case 5:
                        if (kr2.m6595(((TorrentAlert) alert).handle(), yq2Var.f16940)) {
                            kr2.m6581(yq2Var);
                        } else {
                            PosixCalls.m2665("");
                        }
                        if (kr2.m6595(((TorrentAlert) alert).handle(), yq2Var.f16940)) {
                            p7 p7Var = ((kr2) this.f4996).f8542;
                            String hash = yq2Var.f16933.getHash();
                            synchronized (p7Var) {
                                try {
                                    contains = ((HashSet) p7Var.f11549).contains(p7.m8076(hash));
                                } finally {
                                }
                            }
                            if (contains) {
                                return;
                            }
                            ((kr2) this.f4996).f8542.m8095(yq2Var.f16933.getHash(), yq2Var.f16935);
                            ((kr2) this.f4996).m6598(yq2Var, true);
                            return;
                        }
                        return;
                    case 6:
                        kr2.m6588(((TorrentAlert) alert).handle());
                        if (yq2Var.f16930) {
                            ((kr2) this.f4996).m6625(new fb(this, yq2Var, yq2Var.f16928, 5), yq2Var.f16933.getHash());
                            return;
                        }
                        TorrentHandle torrentHandle2 = yq2Var.f16940;
                        status_flags_t status_flags_tVar = a43.f2511;
                        TorrentStatus status = torrentHandle2.status(status_flags_tVar);
                        try {
                            Object[] objArr = status.errorCode().value() != 0;
                            boolean isFinished = status.isFinished();
                            boolean hasMetadata = status.hasMetadata();
                            d43.m4462(status);
                            if (yq2Var.f16929 || !objArr == true) {
                                if (hasMetadata) {
                                    yq2Var.m10199(true);
                                    return;
                                }
                                if (yq2Var.f16933.isPausedOrPausing()) {
                                    ((kr2) this.f4996).f8549.m6132(yq2Var, yq2Var.f16933.getHash());
                                    ((kr2) this.f4996).f8549.m6132(yq2Var, yq2Var.f16933.getUUID());
                                    if (((kr2) this.f4996).f8556 == null) {
                                        return;
                                    }
                                    ((kr2) this.f4996).f8556.m10624(yq2Var, yq2Var.f16928, false);
                                    return;
                                }
                                return;
                            }
                            if (isFinished && !yq2Var.m10193(null, null)) {
                                kr2Var = (kr2) this.f4996;
                                m10293 = yq2Var.f16940;
                                yq2 yq2Var22 = yq2Var;
                                kr2Var.m6607(yq2Var22, m10293, yq2Var22.f16933, yq2Var22.f16928);
                                return;
                            }
                            String hash2 = yq2Var.f16933.getHash();
                            if (((kr2) this.f4996).m6621(yq2Var) || !((kr2) this.f4996).f8542.m8088(hash2)) {
                                return;
                            }
                            try {
                                TorrentStatus status2 = yq2Var.f16940.status(status_flags_tVar);
                                try {
                                    ErrorCode errorCode = status2.errorCode();
                                    d43.m4462(status2);
                                    if (errorCode.value() != 0 && ((kr2) this.f4996).f8549.m6134(hash2) == yq2Var && !yq2Var.f16929 && !yq2Var.f16930) {
                                        bool = ((kr2) this.f4996).m6597(yq2Var, kr2.m6594(errorCode), errorCode.message());
                                    }
                                    if (bool == null || ((kr2) this.f4996).f8556 == null) {
                                        return;
                                    }
                                    ((kr2) this.f4996).f8556.m10626(yq2Var, yq2Var.f16928, bool.booleanValue());
                                    return;
                                } finally {
                                }
                            } finally {
                                ((kr2) this.f4996).f8542.m8084(hash2);
                            }
                        } finally {
                        }
                    case 7:
                        kr2.m6589((kr2) this.f4996, yq2Var, (FileErrorAlert) alert);
                        return;
                    case 8:
                        if (((kr2) this.f4996).f8556 != null) {
                            ((kr2) this.f4996).f8556.m10697(yq2Var, yq2Var.f16928);
                            return;
                        }
                        return;
                    case 9:
                        yq2Var.m10183(false);
                        return;
                    case 10:
                        if (((kr2) this.f4996).f8542.m8088(yq2Var.f16933.getHash())) {
                            try {
                                yq2Var.m10187((SaveResumeDataAlert) alert);
                                ((kr2) this.f4996).f8542.m8084(yq2Var.f16933.getHash());
                            } catch (Throwable th3) {
                                ((kr2) this.f4996).f8542.m8084(yq2Var.f16933.getHash());
                                throw th3;
                            }
                        }
                        ((kr2) this.f4996).f8541.remove(yq2Var.f16933.getHash());
                        if (kr2.m6585((kr2) this.f4996, yq2Var, yq2Var.f16940)) {
                            ((kr2) this.f4996).m6598(yq2Var, false);
                            return;
                        }
                        if (yq2Var.m10194() && yq2Var.f16933.isPausedOrPausing()) {
                            synchronized (((kr2) this.f4996).f8541) {
                                try {
                                    if (((kr2) this.f4996).f8549.m6132(yq2Var, yq2Var.f16933.getHash())) {
                                        ((kr2) this.f4996).f8541.remove(yq2Var.f16933.getHash());
                                    }
                                } finally {
                                }
                            }
                            ((kr2) this.f4996).f8549.m6132(yq2Var, yq2Var.f16933.getUUID());
                            if (((kr2) this.f4996).f8556 == null) {
                                return;
                            }
                            ((kr2) this.f4996).f8556.m10624(yq2Var, yq2Var.f16928, false);
                            return;
                        }
                        return;
                    default:
                        return;
                }
            }
            ((kr2) ed1Var.f4996).f8556.m10644(yq2Var);
        }
    }

    @Override // i.nh0
    public g22 find() {
        h72 m9094;
        IOException iOException = null;
        while (!((s22) this.f4996).f13287.O) {
            try {
                m9094 = ((s22) this.f4996).m9094();
            } catch (IOException e) {
                if (iOException == null) {
                    iOException = e;
                } else {
                    uv2.m9561(iOException, e);
                }
                if (!((s22) this.f4996).m9095(null)) {
                    throw iOException;
                }
            }
            if (!m9094.mo5734()) {
                g72 mo5730 = m9094.mo5730();
                if (mo5730.f5986 == null && mo5730.f5988 == null) {
                    mo5730 = m9094.mo5731();
                }
                h72 h72Var = mo5730.f5986;
                Throwable th = mo5730.f5988;
                if (th != null) {
                    throw th;
                }
                if (h72Var != null) {
                    ((s22) this.f4996).f13289.addFirst(h72Var);
                }
            }
            return m9094.mo5732();
        }
        vk0.m9708("Canceled");
        return null;
    }

    @Override // i.p80
    public void onCancel() {
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        xg0 ee1Var;
        SavedPasswords savedPasswords;
        int i2 = this.f4995;
        if (i2 == 0) {
            ((mi1) this.f4996).dismiss();
            mi1Var.dismiss();
            return;
        }
        int i3 = 0;
        int i4 = 1;
        if (i2 != 2) {
            if (i2 == 15) {
                savedPasswords = (SavedPasswords) this.f4996;
                try {
                    new d60(savedPasswords, new ab2(i3)).execute();
                    return;
                } catch (Exception e) {
                    e = e;
                }
            } else if (i2 != 16) {
                ee1Var = new d9(this, mi1Var, mi1Var, 3);
            } else {
                cb2 cb2Var = ((bb2) this.f4996).f3117;
                try {
                    new d60((SavedPasswords) cb2Var.f3640.f9625, new of(cb2Var.f3639)).execute();
                    return;
                } catch (Exception e2) {
                    e = e2;
                    savedPasswords = (SavedPasswords) cb2Var.f3640.f9625;
                }
            }
            d43.m4315(savedPasswords.getApplicationContext(), e.getMessage(), 1);
            return;
        }
        fe1 fe1Var = (fe1) this.f4996;
        ge1 ge1Var = (ge1) fe1Var.f5568;
        if (mi1Var.m7286() == 0) {
            ee1Var = new ee1(this, ge1Var.f6144, mi1Var, i3);
        } else {
            if (mi1Var.m7286() != 1) {
                mi1Var.dismiss();
                fe1Var.f5572.dismiss();
                return;
            }
            ee1Var = new ee1(this, ge1Var.f6144, mi1Var, i4);
        }
        ee1Var.execute();
    }

    @Override // i.p80
    public void onDismiss() {
    }

    @Override // i.ae0
    public void onDismiss(ce0 ce0Var) {
    }

    @Override // i.p80
    public void onFinish(boolean z) {
        if (z) {
            new ng1(((xd1) this.f4996).f16240, false, 0).execute();
        }
    }

    @Override // i.ae0
    public void onIconClick(ce0 ce0Var, int i2, CharSequence charSequence) {
        p7.m8078().m8122(new cb(4, charSequence));
        ce0Var.m3954(i2);
    }

    @Override // i.ae0
    public void onItemClick(ce0 ce0Var, int i2, CharSequence charSequence) {
        jk1 jk1Var = (jk1) this.f4996;
        jk1Var.f7865.setEnabled(true);
        jk1Var.f7865.setText(charSequence);
        try {
            ce0Var.dismiss();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // i.p80
    public void showAddDialog(DownloadInfo downloadInfo, List list, String str, boolean z) {
        ((xd1) this.f4996).f16240.m10798(downloadInfo, list, new AtomicBoolean(false), false, null, str, false, true, z);
    }

    public String toString() {
        if (this.f4995 != 12) {
            return super.toString();
        }
        Pattern[] patternArr = (Pattern[]) this.f4996;
        StringBuffer stringBuffer = new StringBuffer("RegexValidator{");
        for (int i2 = 0; i2 < patternArr.length; i2++) {
            if (i2 > 0) {
                stringBuffer.append(",");
            }
            stringBuffer.append(patternArr[i2].pattern());
        }
        stringBuffer.append("}");
        return stringBuffer.toString();
    }

    @Override // com.frostwire.jlibtorrent.AlertListener
    public int[] types() {
        return kr2.f8537;
    }

    @Override // i.o72
    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public n72 mo5108(String str) {
        str.getClass();
        return new kk2(((nk2) this.f4996).mo5686());
    }

    @Override // i.y60
    /* renamed from: ۦۖ۠ */
    public void mo2517() {
        ((NestedScrollView) this.f4996).f1053.abortAnimation();
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public String m5109() {
        return d43.m4429(((Matcher) this.f4996).group(1)).replace("@______@_____@", "(").replace("@_____@____@", ")").replace("@_@_@", "[").replace("@__@__@", "]").replace("@___@___@", "{").replace("@____@___@", "}").replace("@_______@______@", "<").replace("@________@_______@", ">").replace("@_________@________@", "|");
    }

    @Override // i.y60
    /* renamed from: ۦۖۢ */
    public float mo2518() {
        return -((NestedScrollView) this.f4996).getVerticalScrollFactorCompat();
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public void m5110(yl2 yl2Var) {
        yl2Var.m10153(true);
        ((vl2) this.f4996).m9720();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0015 A[SYNTHETIC] */
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m5111(StateUpdateAlert stateUpdateAlert) {
        String str;
        TorrentStatus status;
        List<TorrentStatus> status2 = stateUpdateAlert != null ? stateUpdateAlert.status() : null;
        if (status2 == null || status2.isEmpty()) {
            return;
        }
        for (TorrentStatus torrentStatus : status2) {
            if (torrentStatus != null) {
                Sha1Hash infoHashV1 = torrentStatus.infoHashV1();
                if (infoHashV1 == null || infoHashV1.isAllZeros()) {
                    Sha256Hash infoHashV2 = torrentStatus.infoHashV2();
                    if (infoHashV2 != null && !infoHashV2.isAllZeros()) {
                        str = infoHashV2.toHex();
                    }
                } else {
                    str = infoHashV1.toHex();
                }
                if (!d43.m4749(str)) {
                    yq2 yq2Var = (yq2) ((kr2) this.f4996).f8549.m6134(str);
                    TorrentHandle m10293 = (yq2Var == null || yq2Var.f16940 == null) ? z41.m10293((kr2) this.f4996, str) : null;
                    if (yq2Var != null) {
                        TorrentHandle torrentHandle = yq2Var.f16940;
                        if (torrentHandle == null && m10293 != null) {
                            yq2Var.f16940 = m10293;
                            torrentHandle = m10293;
                        }
                        if (torrentHandle != null) {
                            yq2Var.m10199(((kr2) this.f4996).m6621(yq2Var));
                            if (((kr2) this.f4996).f8556 != null) {
                                ((kr2) this.f4996).f8556.m10644(yq2Var);
                            }
                        } else if (m10293 != null) {
                            status = m10293.status(a43.f2511);
                            try {
                                if (!d43.m4346(status)) {
                                    ((kr2) this.f4996).remove(m10293);
                                }
                            } finally {
                                d43.m4462(status);
                            }
                        } else {
                            continue;
                        }
                    } else if (m10293 != null) {
                        try {
                            status = m10293.status(a43.f2511);
                            try {
                                boolean m4346 = d43.m4346(status);
                                d43.m4462(status);
                                if (!m4346) {
                                    ((kr2) this.f4996).remove(m10293);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        } finally {
                            m10293.swig().delete();
                        }
                    } else {
                        continue;
                    }
                }
            }
            str = "";
            if (!d43.m4749(str)) {
            }
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public void m5112(yl2 yl2Var) {
        yl2Var.m10153(false);
        vl2 vl2Var = (vl2) this.f4996;
        if (vl2Var.f15314) {
            vl2Var.m9720();
        }
    }

    @Override // i.sy1
    /* renamed from: ۦۖۨ */
    public void mo3848(int i2, Object obj) {
        if (i2 == 6 || i2 == 7 || i2 == 8) {
        }
        ((ProfileInstallReceiver) this.f4996).setResultCode(i2);
    }

    @Override // i.nh0
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public s22 mo5113() {
        return (s22) this.f4996;
    }

    @Override // i.y60
    /* renamed from: ۦۖ۬ */
    public boolean mo2520(float f) {
        if (f == 0.0f) {
            return false;
        }
        mo2517();
        ((NestedScrollView) this.f4996).m2264((int) f);
        return true;
    }
}
