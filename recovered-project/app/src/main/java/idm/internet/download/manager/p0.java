package idm.internet.download.manager;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import com.arthenica.ffmpegkit.FFmpegKitConfig;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.turbr00t.idm.R;
import i.d43;
import i.f30;
import i.kb;
import i.kr0;
import i.lx0;
import i.mz;
import i.om2;
import i.rz0;
import i.t80;
import i.vk0;
import idm.internet.download.manager.MainActivity;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class p0 extends kr0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f18231;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f18232;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ kb f18233;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean f18234;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f18235;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Context f18236;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f18237;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity.a f18238;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ boolean f18239;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ boolean f18240;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(MainActivity.a aVar, FragmentActivity fragmentActivity, String str, DownloadInfo downloadInfo, Context context, DownloadInfo downloadInfo2, DownloadInfo downloadInfo3, kb kbVar, boolean z, boolean z2) {
        super(fragmentActivity, true, -1, str);
        this.f18238 = aVar;
        this.f18237 = downloadInfo;
        this.f18236 = context;
        this.f18231 = downloadInfo2;
        this.f18232 = downloadInfo3;
        this.f18233 = kbVar;
        this.f18239 = z;
        this.f18240 = z2;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        DownloadInfo downloadInfo = this.f18237;
        try {
            m10976();
            t80 m9252 = t80.m9252();
            ((Set) m9252.f13864).remove(downloadInfo.getUUID());
            return null;
        } catch (Throwable th) {
            t80 m92522 = t80.m9252();
            ((Set) m92522.f13864).remove(downloadInfo.getUUID());
            throw th;
        }
    }

    @Override // i.kr0
    public final void onCancelled2() {
        kb kbVar = this.f18233;
        kbVar.f8319 = true;
        i.t0 t0Var = kbVar.f8318;
        if (t0Var != null) {
            FFmpegKitConfig.nativeFFmpegCancel(t0Var.f13708);
        }
        super.onCancelled2();
    }

    @Override // i.kr0, i.xg0
    public final void onCleanup() {
        super.onCleanup();
        if (this.f18235 && isCancelled()) {
            m10975();
        } else if (this.f18234) {
            Intent intent = new Intent("com.turbr00t.idm:ACTION_DOWNLOAD_ROW_INSERTED");
            Context context = this.f18236;
            context.sendBroadcast(intent.setPackage(context.getPackageName()));
        }
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r1) {
        super.onPostExecute(r1);
        if (this.f18233.f8319) {
            return;
        }
        m10975();
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m10975() {
        Object[] objArr = {this.f18237.getName()};
        Context context = this.f18236;
        d43.m4244(context, context.getString(R.string.av_merged_into_x, objArr), 1);
        MainActivity.a aVar = this.f18238;
        if (aVar.isAdded() && this.f18240 && (aVar.getActivity() instanceof MainActivity)) {
            MainActivity.m10762((MainActivity) aVar.getActivity(), Arrays.asList(this.f18231, this.f18232));
        }
        context.sendBroadcast(new Intent("com.turbr00t.idm:ACTION_DOWNLOAD_ROW_INSERTED").setPackage(context.getPackageName()));
        if (aVar.isAdded()) {
            aVar.m10806(false, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x010c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m10976() {
        boolean z;
        String m4669;
        boolean compareAndSet;
        StringBuilder sb;
        ((Set) t80.m9252().f13864).add(this.f18237.getUUID());
        if (!d43.m4740(false)) {
            throw new Exception(this.f18236.getString(R.string.av_row_merge_failed));
        }
        lx0 lx0Var = new lx0(this.f18231.getDir(), this.f18231.getName());
        lx0 lx0Var2 = new lx0(this.f18232.getDir(), this.f18232.getName());
        if (!lx0Var.m7014() || !lx0Var2.m7014()) {
            throw new FileNotFoundException(this.f18236.getString(R.string.av_err_file_missing));
        }
        this.f18237.setDir(this.f18231.getDir()).setName(this.f18231.getName());
        DownloadInfo downloadInfo = this.f18237;
        downloadInfo.setName(d43.m4506(downloadInfo, false));
        if (new lx0(this.f18237.getDir(), this.f18237.getName()).m7006()) {
            if (new lx0(this.f18237.getDir() + "/.tmp").m7027()) {
                z = true;
                if (z) {
                    m4669 = d43.m4669(this.f18236);
                } else {
                    m4669 = this.f18237.getDir() + "/.tmp";
                }
                lx0 lx0Var3 = new lx0(m4669, this.f18237.getUUID() + "_ofile" + d43.m4429(this.f18237.getFileExtension(), ".mp4"));
                while (true) {
                    AtomicBoolean atomicBoolean = d43.f4080;
                    compareAndSet = atomicBoolean.compareAndSet(false, true);
                    kb kbVar = this.f18233;
                    if (!compareAndSet) {
                        try {
                            lx0 m6495 = kbVar.m6495(lx0Var, lx0Var2, lx0Var3, false);
                            d43.m4449();
                            atomicBoolean.set(false);
                            if (m6495 == null) {
                                if (!this.f18233.f8319) {
                                    throw new Exception(this.f18236.getString(R.string.av_row_merge_failed));
                                }
                                return;
                            }
                            String m4542 = d43.m4542(m6495.f9191.getName(), false);
                            if (!m4542.equalsIgnoreCase(this.f18237.getFileExtension())) {
                                DownloadInfo downloadInfo2 = this.f18237;
                                downloadInfo2.setName(d43.m4545(downloadInfo2.getDir(), this.f18237.getNameWithNewExtension(m4542)));
                            }
                            lx0 lx0Var4 = new lx0(this.f18237.getDir(), this.f18237.getName());
                            this.f18237.setUri(this.f18231.getUri()).setAudioUri(this.f18232.getUri());
                            this.f18237.setInitialUrl(this.f18231.getUri());
                            this.f18237.setReferer(d43.m4429(this.f18231.getRefererAny(), this.f18232.getRefererAny()));
                            this.f18237.setUserAgent(this.f18231.getUserAgent()).setCookies(this.f18231.getCookies()).setAdditionalHeaders(this.f18231.getAdditionalHeaders());
                            this.f18237.setLinkType(3).setSplitFileType(true).setType(4).setContentType(d43.m4428(0, 4, m4542));
                            this.f18237.setMoveFile(false);
                            this.f18237.setAddedOn(System.currentTimeMillis());
                            long m7021 = m6495.m7021(false);
                            if (m6495.m7014() && m7021 > 0) {
                                boolean z2 = (z && m6495.m7037(lx0Var4.f9191.getAbsolutePath())) ? false : true;
                                if (z2) {
                                    this.f18237.setLength(m7021).setFinished(0L).setCompletedOn(0L).setState(153);
                                    if (t80.m9252().m9257().m7415(this.f18237, new ArrayList(), false)) {
                                        this.f18234 = true;
                                        try {
                                            FileInputStream m7012 = m6495.m7012();
                                            try {
                                                FileOutputStream m7025 = lx0Var4.m7025(null);
                                                try {
                                                    if (m7012 == null || m7025 == null) {
                                                        throw new IOException(this.f18236.getString(R.string.av_row_merge_failed) + ": " + lx0Var4.f9191.getAbsolutePath());
                                                    }
                                                    byte[] bArr = new byte[8192];
                                                    while (true) {
                                                        int read = m7012.read(bArr);
                                                        if (read == -1) {
                                                            break;
                                                        } else {
                                                            m7025.write(bArr, 0, read);
                                                        }
                                                    }
                                                    m7025.flush();
                                                    m7025.close();
                                                    m7012.close();
                                                } finally {
                                                }
                                            } finally {
                                            }
                                        } finally {
                                            lx0Var4.m7000();
                                        }
                                    } else {
                                        m6495.m7000();
                                        sb = new StringBuilder();
                                        sb.append(this.f18236.getString(R.string.av_row_merge_failed));
                                        sb.append(": ");
                                        m6495 = lx0Var4;
                                    }
                                }
                                if (isCancelled() || this.f18233.f8319) {
                                    if (z2) {
                                        t80.m9252().m9257().m7375(this.f18237.getUUID());
                                        if (t80.m9252().m9257().m7385(this.f18237.getUUID()) == null) {
                                            m6495.m7000();
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                long m70212 = lx0Var4.m7021(false);
                                this.f18237.setLength(m70212).setFinished(m70212).setState(105);
                                this.f18237.setCompletedOn(System.currentTimeMillis());
                                if (z2) {
                                    mz m9257 = t80.m9252().m9257();
                                    String uuid = this.f18237.getUUID();
                                    String dir = this.f18237.getDir();
                                    String name = this.f18237.getName();
                                    long completedOn = this.f18237.getCompletedOn();
                                    synchronized (m9257) {
                                        ((om2) m9257.f9939).m7721(uuid, dir, name, completedOn, Long.valueOf(m70212));
                                    }
                                } else if (!t80.m9252().m9257().m7415(this.f18237, new ArrayList(), false)) {
                                    sb = new StringBuilder();
                                    sb.append(this.f18236.getString(R.string.av_row_merge_failed));
                                    sb.append(": ");
                                    m6495 = lx0Var4;
                                }
                                this.f18234 = false;
                                this.f18235 = true;
                                if (z2) {
                                    m6495.m7000();
                                }
                                if (this.f18239) {
                                    d43.m4405(this.f18236, this.f18231, true);
                                    d43.m4405(this.f18236, this.f18232, true);
                                }
                                if (this.f18240) {
                                    t80.m9252().m9257().m7370(Arrays.asList(this.f18231.getUUID(), this.f18232.getUUID()));
                                    rz0.m9051(this.f18236, this.f18231);
                                    rz0.m9051(this.f18236, this.f18232);
                                    return;
                                }
                                return;
                            }
                            sb = new StringBuilder();
                            sb.append(this.f18236.getString(R.string.av_row_merge_failed));
                            sb.append(": ");
                            vk0.m9708(f30.m5293(m6495.f9191, sb));
                            return;
                        } catch (Throwable th) {
                            d43.m4449();
                            d43.f4080.set(false);
                            throw th;
                        }
                    }
                    if (kbVar.f8319) {
                        return;
                    } else {
                        SystemClock.sleep(20L);
                    }
                }
            }
        }
        z = false;
        if (z) {
        }
        lx0 lx0Var32 = new lx0(m4669, this.f18237.getUUID() + "_ofile" + d43.m4429(this.f18237.getFileExtension(), ".mp4"));
        while (true) {
            AtomicBoolean atomicBoolean2 = d43.f4080;
            compareAndSet = atomicBoolean2.compareAndSet(false, true);
            kb kbVar2 = this.f18233;
            if (!compareAndSet) {
            }
            SystemClock.sleep(20L);
        }
    }
}
