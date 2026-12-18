package i;

import acr.browser.lightning.utils.AdBlock;
import acr.browser.lightning.view.SnackView;
import android.content.ContentValues;
import android.content.Context;
import android.os.SystemClock;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.HostSource;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.sidesheet.SideSheetBehavior;
import idm.internet.download.manager.HostsSourceManagement;
import idm.internet.download.manager.userscript.activities.UserScriptLogActivity;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class h3 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6429;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ int f6430;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f6431;

    public /* synthetic */ h3(int i2, int i3, Object obj) {
        this.f6429 = i3;
        this.f6431 = obj;
        this.f6430 = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x03eb A[Catch: all -> 0x045e, TryCatch #10 {all -> 0x045e, blocks: (B:57:0x03e2, B:62:0x03eb, B:64:0x03f0, B:66:0x0403, B:68:0x040a, B:70:0x0424, B:71:0x0452, B:74:0x0439, B:76:0x044c, B:78:0x03f5, B:80:0x03f9, B:83:0x03ff), top: B:56:0x03e2 }] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Exception] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        boolean z2;
        long j;
        DownloadInfo m7385;
        boolean z3 = false;
        switch (this.f6429) {
            case 0:
                ((AdBlock.Delegate) this.f6431).lambda$refreshManualFilters$4(this.f6430);
                return;
            case 1:
                qc0 qc0Var = (qc0) this.f6431;
                int i2 = this.f6430;
                qc0Var.f12184 = false;
                qc0Var.f12212.set(true);
                try {
                    synchronized (qc0Var.f12205) {
                        qc0Var.f12205.notifyAll();
                    }
                } catch (Exception unused) {
                }
                lx0 avTempFile = qc0Var.f12194.getAvTempFile(2);
                lx0 avTempFile2 = qc0Var.f12194.getAvTempFile(1);
                AtomicLong atomicLong = new AtomicLong(System.currentTimeMillis());
                int i3 = 156;
                if (i2 > 0) {
                    try {
                        yy yyVar = qc0Var.f12179;
                        ((na0) yyVar.f17017).f10153 = 101;
                        yyVar.m10256();
                    } catch (Throwable th) {
                        th = th;
                        try {
                            if (!qc0Var.m8419()) {
                            }
                            z = false;
                            qc0Var.f12225 = z;
                            return;
                        } catch (Throwable th2) {
                            qc0Var.f12225 = false;
                            throw th2;
                        }
                    }
                }
                try {
                    LinkedList<ThreadInfo> m7402 = qc0Var.f12197.m7402(qc0Var.f12194.getUUID());
                    HashMap hashMap = new HashMap(m7402.size());
                    for (ThreadInfo threadInfo : m7402) {
                        try {
                            z2 = z3;
                        } catch (Throwable th3) {
                            th = th3;
                            z2 = z3;
                            z3 = z2;
                            if (!qc0Var.m8419()) {
                                th.printStackTrace();
                                if (z3) {
                                    qc0Var.f12190 = R.styleable.AppCompatTheme_textAppearanceSearchResultTitle;
                                } else {
                                    if (qc0Var.f12190 != 153 && qc0Var.f12190 != 156) {
                                        i3 = 155;
                                    }
                                    qc0Var.f12190 = i3;
                                }
                                boolean z4 = !z3 && d43.m4724(th);
                                qc0Var.f12197.m7419(qc0Var.f12194.setState(qc0Var.f12190).setFlag(2, z4));
                                qc0Var.m8446(false);
                                z = false;
                                qc0Var.f12179.m10266(z3 ? new q80(qc0Var.f12190, qc0Var.m8430().getString(com.turbr00t.idm.R.string.av_downloaded_data_missing)) : z4 ? new q80(qc0Var.f12190, qc0Var.m8430().getString(com.turbr00t.idm.R.string.file_too_large_for_location), th) : new Exception(th), qc0Var.f12190, 0);
                                qc0Var.f12185 = null;
                                qc0Var.f12225 = z;
                                return;
                            }
                            z = false;
                            qc0Var.f12225 = z;
                            return;
                        }
                        try {
                            hashMap.put(Integer.valueOf(threadInfo.f1790), Long.valueOf(threadInfo.f1788));
                            z3 = z2 ? 1 : 0;
                        } catch (Throwable th4) {
                            th = th4;
                            z3 = z2;
                            if (!qc0Var.m8419()) {
                            }
                            z = false;
                            qc0Var.f12225 = z;
                            return;
                        }
                    }
                    z2 = z3;
                    synchronized (qc0Var.f12204) {
                        qc0Var.f12206 = true;
                    }
                    qc0Var.f12197.m7430(qc0Var.f12194.getUUID(), hashMap);
                    if (qc0Var.f12194.getAddedOn() <= 0) {
                        qc0Var.f12194.setAddedOn(System.currentTimeMillis());
                    }
                    lx0 lx0Var = new lx0(qc0Var.f12194.getDir(), qc0Var.f12194.getName());
                    lx0 m8411 = (i2 == 153 || i2 == 156) ? qc0Var.m8411() : null;
                    if (m8411 != null) {
                        j = 0;
                    } else if (avTempFile.m7014() && avTempFile2.m7014()) {
                        qc0Var.m8405();
                        DownloadInfo downloadInfo = qc0Var.f12194;
                        qc0Var.f12190 = 152;
                        downloadInfo.setState(152);
                        qc0Var.f12197.m7419(qc0Var.f12194);
                        qc0Var.m8466(0.0f, qc0Var.f12190);
                        if (!d43.m4740(z2)) {
                            throw new Exception("FFmpeg not found");
                        }
                        boolean m7006 = lx0Var.m7006();
                        CharSequence[] charSequenceArr = new CharSequence[2];
                        charSequenceArr[z2 ? 1 : 0] = qc0Var.f12194.getFileExtension();
                        charSequenceArr[1] = ".mp4";
                        String m4429 = d43.m4429(charSequenceArr);
                        if (m7006) {
                            j = 0;
                        } else {
                            String m4669 = d43.m4669(qc0Var.m8430());
                            StringBuilder sb = new StringBuilder();
                            j = 0;
                            sb.append(qc0Var.f12194.getUUID());
                            sb.append("_ofile");
                            sb.append(m4429);
                            lx0Var = new lx0(m4669, sb.toString());
                        }
                        while (true) {
                            AtomicBoolean atomicBoolean = d43.f4080;
                            boolean compareAndSet = atomicBoolean.compareAndSet(z2, true);
                            kb kbVar = qc0Var.f12217;
                            if (compareAndSet) {
                                try {
                                    lx0 m6495 = kbVar.m6495(avTempFile, avTempFile2, lx0Var, m7006);
                                    d43.m4449();
                                    atomicBoolean.set(false);
                                    if (m6495 == null) {
                                        if (!qc0Var.f12217.f8319) {
                                            throw new Exception(qc0Var.m8430().getString(com.turbr00t.idm.R.string.av_merge_failed));
                                        }
                                        throw new Exception();
                                    }
                                    String m4542 = d43.m4542(m6495.f9191.getName(), false);
                                    String m4428 = m4542 == null ? "" : d43.m4428(0, 4, m4542);
                                    if (!m4542.equalsIgnoreCase(qc0Var.f12194.getFileExtension()) || !m4428.equals(qc0Var.f12194.getContentType())) {
                                        String name = qc0Var.f12194.getName();
                                        if (!m4542.equalsIgnoreCase(qc0Var.f12194.getFileExtension())) {
                                            DownloadInfo downloadInfo2 = qc0Var.f12194;
                                            downloadInfo2.setName(m7006 ? m6495.f9191.getName() : d43.m4545(downloadInfo2.getDir(), qc0Var.f12194.getNameWithNewExtension(m4542)));
                                        }
                                        qc0Var.f12194.setContentType(m4428);
                                        qc0Var.f12197.m7419(qc0Var.f12194);
                                        d43.m4220(qc0Var.f12194.getDir(), name, true);
                                        qc0Var.f12179.m10258(qc0Var.f12194.getType(), qc0Var.f12194.getDir(), qc0Var.f12194.getName());
                                    }
                                    qc0Var.m8466(100.0f, qc0Var.f12190);
                                    if (!m7006) {
                                        m8411 = m6495;
                                    }
                                } catch (Throwable th5) {
                                    d43.m4449();
                                    d43.f4080.set(false);
                                    throw th5;
                                }
                            } else {
                                if (kbVar.f8319) {
                                    throw new Exception();
                                }
                                SystemClock.sleep(20L);
                                z2 = false;
                            }
                        }
                    } else {
                        j = 0;
                        Iterator it = m7402.iterator();
                        long j2 = 0;
                        while (it.hasNext()) {
                            j2 += ((ThreadInfo) it.next()).f1788;
                        }
                        if (qc0Var.f12194.getCompletedOn() <= 0 && ((i2 == 153 || i2 == 156) && (m7385 = qc0Var.f12197.m7385(qc0Var.f12194.getUUID())) != null && m7385.isFinished() && m7385.getCompletedOn() > 0)) {
                            qc0Var.f12194.setCompletedOn(m7385.getCompletedOn());
                        }
                        if (!qc0.m8399(qc0Var.f12194.getCompletedOn(), lx0Var, j2)) {
                            try {
                                throw new FileNotFoundException((!avTempFile.m7014() ? avTempFile.f9191 : avTempFile2.f9191).getName());
                            } catch (Throwable th6) {
                                th = th6;
                                z3 = true;
                                if (!qc0Var.m8419()) {
                                }
                                z = false;
                                qc0Var.f12225 = z;
                                return;
                            }
                        }
                    }
                    if (m8411 != null) {
                        qc0Var.m8405();
                        qc0Var.m8442(m8411, new lx0(qc0Var.f12194.getDir(), qc0Var.f12194.getName()), atomicLong);
                    }
                } catch (Throwable th7) {
                    th = th7;
                    z3 = false;
                }
                if (qc0Var.f12217.f8319) {
                    throw new Exception();
                }
                if (qc0Var.f12194.getCompletedOn() <= j) {
                    long currentTimeMillis = System.currentTimeMillis();
                    mz mzVar = qc0Var.f12197;
                    String uuid = qc0Var.f12194.getUUID();
                    String dir = qc0Var.f12194.getDir();
                    String name2 = qc0Var.f12194.getName();
                    synchronized (mzVar) {
                        try {
                            ((om2) mzVar.f9939).m7721(uuid, dir, name2, currentTimeMillis, null);
                        } finally {
                        }
                    }
                    qc0Var.f12194.setCompletedOn(currentTimeMillis);
                }
                d43.m4408(avTempFile);
                d43.m4408(avTempFile2);
                qc0Var.m8441();
                qc0Var.m8464();
                z = false;
                qc0Var.f12225 = z;
                return;
            case 2:
                je0.m6245((je0) this.f6431, this.f6430);
                return;
            case 3:
                fu0 fu0Var = (fu0) this.f6431;
                mz.m7342(((HostsSourceManagement) fu0Var.f5779).getApplicationContext()).m7452((HostSource) fu0Var.f5778.get(this.f6430));
                return;
            case 4:
                ((MaterialButton) this.f6431).lambda$setIconSize$1(this.f6430);
                return;
            case 5:
                yh1 yh1Var = (yh1) this.f6431;
                int i4 = this.f6430;
                mi1 mi1Var = (mi1) yh1Var.f16758;
                mi1Var.f9642.requestFocus();
                mi1Var.f9642.smoothScrollToPositionFromTop(i4, 0);
                mi1Var.f9642.setSelection(i4);
                return;
            case 6:
                ((s52) this.f6431).onFontRetrievalFailed(this.f6430);
                return;
            case 7:
                SideSheetBehavior.m3068((SideSheetBehavior) this.f6431, this.f6430);
                return;
            case 8:
                ((SnackView) this.f6431).lambda$show$1(this.f6430);
                return;
            case 9:
                Context context = (Context) this.f6431;
                int i5 = this.f6430;
                om2 om2Var = (om2) mz.m7342(context).f9939;
                om2Var.getClass();
                try {
                    ((cz) om2Var.f10826).getWritableDatabase().execSQL("delete from browser_tab_urls where tab_id = ?", new Object[]{Integer.valueOf(i5)});
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            default:
                k13 k13Var = (k13) this.f6431;
                int i6 = this.f6430;
                int i7 = UserScriptLogActivity.f18282;
                k13Var.getClass();
                if (i6 <= 0) {
                    jk.m6316("Log storage limit must be positive");
                    return;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("max_size_mb", Integer.valueOf(i6));
                if (k13Var.getWritableDatabase().update("userscript_log_maintenance", contentValues, "id=1", null) != 1) {
                    jk.m6318("Missing log maintenance settings");
                    return;
                }
                return;
        }
    }
}
