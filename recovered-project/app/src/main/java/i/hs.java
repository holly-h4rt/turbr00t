package i;

import android.app.Activity;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.HostSource;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.ColorSelection;
import idm.internet.download.manager.DomainPartLimitActivity;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.HostsSourceManagement;
import idm.internet.download.manager.MainActivity;
import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hs extends kr0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6831;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Object f6832;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f6833;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hs(int i2, Activity activity, Object obj, Object obj2) {
        super(activity, false, -1);
        this.f6831 = i2;
        this.f6833 = obj;
        this.f6832 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs(ct ctVar, Activity activity) {
        super(activity, false, -1);
        this.f6831 = 2;
        this.f6833 = ctVar;
        this.f6832 = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[SYNTHETIC] */
    @Override // i.xg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object doInBackground() {
        Throwable th;
        SQLiteDatabase sQLiteDatabase;
        int i2 = this.f6831;
        Object obj = this.f6833;
        SQLiteDatabase sQLiteDatabase2 = null;
        if (i2 != 0) {
            boolean z = false;
            if (i2 == 1) {
                DomainPartLimitActivity domainPartLimitActivity = (DomainPartLimitActivity) obj;
                try {
                    lx0 lx0Var = new lx0((String) this.f6832);
                    if (!lx0Var.m7014()) {
                        throw new Exception(domainPartLimitActivity.getString(R.string.file_does_not_exist));
                    }
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(lx0Var.m7012()));
                    try {
                        sQLiteDatabase = mz.m7342(domainPartLimitActivity.getApplicationContext()).m7396();
                        try {
                            sQLiteDatabase.beginTransaction();
                            boolean z2 = false;
                            while (true) {
                                try {
                                    String readLine = bufferedReader.readLine();
                                    if (readLine == null) {
                                        break;
                                    }
                                    try {
                                        String[] split = readLine.split(",", -1);
                                        if (split.length >= 3 && split[0].contains(".")) {
                                            try {
                                                sQLiteDatabase.execSQL("insert into domain_part_limit(domain, part_limit, use_for_subdomain) values(?, ?, ?)", new Object[]{split[0].toLowerCase(Locale.ROOT), Integer.valueOf(d43.m4499(0, split[1])), Integer.valueOf(split[2].equals(HomeTabInfo.ALL_FRAG_POS) ? 1 : 0)});
                                            } catch (Throwable unused) {
                                            }
                                            z2 = true;
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                    z2 = z2;
                                } catch (Throwable th2) {
                                    th = th2;
                                    sQLiteDatabase2 = bufferedReader;
                                    z = true;
                                    d43.m4387(sQLiteDatabase2);
                                    if (z) {
                                        throw th;
                                    }
                                    sQLiteDatabase.endTransaction();
                                    throw th;
                                }
                            }
                            sQLiteDatabase.setTransactionSuccessful();
                            if (!z2) {
                                throw new Exception(domainPartLimitActivity.getString(R.string.no_records_found));
                            }
                            d43.m4387(bufferedReader);
                            sQLiteDatabase.endTransaction();
                        } catch (Throwable th3) {
                            th = th3;
                            sQLiteDatabase2 = sQLiteDatabase;
                            sQLiteDatabase = sQLiteDatabase2;
                            sQLiteDatabase2 = bufferedReader;
                            d43.m4387(sQLiteDatabase2);
                            if (z) {
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    sQLiteDatabase = null;
                }
            } else {
                if (i2 == 2) {
                    ct ctVar = (ct) obj;
                    try {
                        mz m7342 = mz.m7342(((HostsSourceManagement) ((cu0) ctVar.f3842).f3852.f4615.f5779).getApplicationContext());
                        HostSource hostSource = (HostSource) ctVar.f3843;
                        ((cz) ((om2) m7342.f9939).f10826).getWritableDatabase().execSQL("delete from host_sources where _id = ? or host = ?", new Object[]{Integer.valueOf(hostSource.getId()), hostSource.getUrl()});
                        return null;
                    } catch (Throwable th6) {
                        this.f6832 = th6;
                        return null;
                    }
                }
                mi1 mi1Var = (mi1) this.f6832;
                hd1 hd1Var = (hd1) obj;
                try {
                    if (i2 != 3) {
                        HashMap hashMap = new HashMap();
                        ArrayList arrayList = new ArrayList();
                        MainActivity mainActivity = hd1Var.f6590;
                        for (Map.Entry entry : mainActivity.f17892.entrySet()) {
                            if (((DownloadInfo) entry.getValue()).isFinished()) {
                                arrayList.add((DownloadInfo) entry.getValue());
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Context applicationContext = mainActivity.getApplicationContext();
                        a01 a01Var = mainActivity.f17930;
                        if (mi1Var.m7287() != null && mi1Var.m7287().length > 0) {
                            z = true;
                        }
                        Iterator it = DownloadService.m10546(applicationContext, a01Var, arrayList, z).iterator();
                        while (it.hasNext()) {
                            DownloadInfo downloadInfo = (DownloadInfo) it.next();
                            arrayList2.add(downloadInfo.getUUID());
                            if (!TextUtils.isEmpty(downloadInfo.getHash())) {
                                hashMap.put(downloadInfo.getUUID(), downloadInfo.getHash());
                            }
                        }
                        if (hashMap.size() > 0) {
                            DownloadService.m10567(mainActivity.getApplicationContext(), hashMap);
                        }
                        t80.m9252().m9257().m7370(arrayList2);
                        return null;
                    }
                    HashMap hashMap2 = new HashMap();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    MainActivity mainActivity2 = hd1Var.f6590;
                    for (Map.Entry entry2 : mainActivity2.f17892.entrySet()) {
                        if (((DownloadInfo) entry2.getValue()).isInProgressTorrentWithoutQueued() || (((DownloadInfo) entry2.getValue()).isSystemDownload() && !((DownloadInfo) entry2.getValue()).isFinished())) {
                            arrayList3.add((DownloadInfo) entry2.getValue());
                        } else {
                            arrayList4.add((DownloadInfo) entry2.getValue());
                        }
                    }
                    ArrayList arrayList5 = new ArrayList();
                    Iterator it2 = DownloadService.m10546(mainActivity2.getApplicationContext(), mainActivity2.f17930, arrayList4, mi1Var.m7287() != null && mi1Var.m7287().length > 0).iterator();
                    while (it2.hasNext()) {
                        DownloadInfo downloadInfo2 = (DownloadInfo) it2.next();
                        arrayList5.add(downloadInfo2.getUUID());
                        if (!TextUtils.isEmpty(downloadInfo2.getHash())) {
                            hashMap2.put(downloadInfo2.getUUID(), downloadInfo2.getHash());
                        }
                    }
                    if (arrayList3.size() > 0) {
                        Context applicationContext2 = mainActivity2.getApplicationContext();
                        if (mi1Var.m7287() != null && mi1Var.m7287().length > 0) {
                            z = true;
                        }
                        DownloadService.m10562(applicationContext2, arrayList3, z);
                    }
                    if (hashMap2.size() > 0) {
                        DownloadService.m10567(mainActivity2.getApplicationContext(), hashMap2);
                    }
                    t80.m9252().m9257().m7370(arrayList5);
                    if (arrayList3.size() > 0) {
                        SystemClock.sleep(2000L);
                        return null;
                    }
                } catch (Throwable unused3) {
                }
            }
        } else {
            ColorSelection colorSelection = (ColorSelection) obj;
            FileOutputStream m7025 = new lx0((String) this.f6832).m7025(null);
            try {
                StringBuilder sb = new StringBuilder();
                sb.append(colorSelection.f17594 ? "D~" : "L~");
                sb.append(colorSelection.m10503());
                m7025.write(Base64.encode(sb.toString().getBytes(), 2));
                m7025.flush();
                m7025.close();
            } catch (Throwable th7) {
                if (m7025 != null) {
                    try {
                        m7025.close();
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                    }
                }
                throw th7;
            }
        }
        return null;
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r9) {
        Throwable th;
        Context applicationContext;
        MainActivity mainActivity;
        idm.internet.download.manager.d2 d2Var;
        int i2;
        int i3;
        int i4;
        boolean z;
        int i5 = this.f6831;
        if (i5 == 0) {
            super.onPostExecute(r9);
            ColorSelection colorSelection = (ColorSelection) this.f6833;
            if (colorSelection.isFinishing() || colorSelection.isDestroyed()) {
                return;
            }
            try {
                d43.m4236(colorSelection, colorSelection.getString(R.string.share_theme_title, colorSelection.m10501(colorSelection.f17594, false)), colorSelection.getString(R.string.share_theme_message, "\nhttps://play.google.com/store/apps/details?id=idm.internet.download.manager"), (String) this.f6832);
                return;
            } catch (Exception e) {
                th = e;
                applicationContext = colorSelection.getApplicationContext();
            }
        } else {
            if (i5 == 1) {
                super.onPostExecute(r9);
                DomainPartLimitActivity domainPartLimitActivity = (DomainPartLimitActivity) this.f6833;
                d43.m4244(domainPartLimitActivity.getApplicationContext(), domainPartLimitActivity.getString(R.string.success_action), 1);
                new d60(domainPartLimitActivity, (ge0) null).execute();
                return;
            }
            if (i5 != 2) {
                hd1 hd1Var = (hd1) this.f6833;
                try {
                    if (i5 != 3) {
                        mainActivity = hd1Var.f6590;
                        int i6 = MainActivity.f17890;
                        ArrayList arrayList = new ArrayList();
                        try {
                            for (Map.Entry entry : mainActivity.f17892.entrySet()) {
                                if (((DownloadInfo) entry.getValue()).isFinished()) {
                                    arrayList.add((String) entry.getKey());
                                }
                            }
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                mainActivity.f17892.remove((String) it.next());
                            }
                        } catch (Throwable unused) {
                        }
                        mainActivity.m10797(true);
                        idm.internet.download.manager.d2 d2Var2 = mainActivity.f17895;
                        i2 = mainActivity.f17915;
                        i3 = mainActivity.f17914;
                        i4 = mainActivity.f17907;
                        z = false;
                        d2Var = d2Var2;
                    } else {
                        mainActivity = hd1Var.f6590;
                        int i7 = MainActivity.f17890;
                        try {
                            mainActivity.f17892.clear();
                        } catch (Throwable unused2) {
                        }
                        mainActivity.m10797(true);
                        d2Var = mainActivity.f17895;
                        i2 = mainActivity.f17915;
                        i3 = mainActivity.f17914;
                        i4 = mainActivity.f17907;
                        z = true;
                    }
                    d2Var.m10971(i2, i3, i4, mainActivity.f17909, z, false);
                } catch (Exception unused3) {
                }
                rz0.m9058(((hd1) this.f6833).f6590.getApplicationContext());
                super.onPostExecute(r9);
                return;
            }
            super.onPostExecute(r9);
            Throwable th2 = (Throwable) this.f6832;
            ct ctVar = (ct) this.f6833;
            int i8 = ctVar.f3841;
            cu0 cu0Var = (cu0) ctVar.f3842;
            if (th2 == null) {
                d43.m4244(((HostsSourceManagement) cu0Var.f3852.f4615.f5779).getApplicationContext(), ((HostsSourceManagement) cu0Var.f3852.f4615.f5779).getString(R.string.success_action), 1);
                cu0Var.f3852.f4615.f5778.remove(i8);
                ((HostsSourceManagement) cu0Var.f3852.f4615.f5779).f17831.notifyItemRemoved(i8);
                int size = ((HostsSourceManagement) cu0Var.f3852.f4615.f5779).f17831.f5778.size();
                du0 du0Var = cu0Var.f3852;
                if (size == 0) {
                    ((HostsSourceManagement) du0Var.f4615.f5779).f17834.setVisibility(0);
                    return;
                } else {
                    ((HostsSourceManagement) du0Var.f4615.f5779).f17834.setVisibility(8);
                    return;
                }
            }
            applicationContext = ((HostsSourceManagement) cu0Var.f3852.f4615.f5779).getApplicationContext();
            th = (Throwable) this.f6832;
        }
        d43.m4315(applicationContext, th.getMessage(), 1);
    }
}
