package i;

import android.content.Context;
import com.aspsine.multithreaddownload.DownloadInfo;
import java.util.ArrayList;
import java.util.TreeMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public interface ym {
    boolean isDataUsageExceededLimitInCurrentSession();

    boolean isLowBattery(Context context);

    void onConnectTorrent(String str);

    void onConnecting();

    void onCreateFile(long j, long j2);

    void onStarted();

    /* renamed from: ۥۡ۬ۗ */
    void mo5742(int i2, String str, String str2);

    /* renamed from: ۦۖۖ */
    void mo5743(long j, long j2, TreeMap treeMap, int i2, int i3, int i4, long j3, long j4);

    /* renamed from: ۦۖۗ */
    void mo5744(long j, long j2, long j3);

    /* renamed from: ۦۖۘ */
    void mo5745();

    /* renamed from: ۦۖۙ */
    void mo5746();

    /* renamed from: ۦۖۚ */
    yq2 mo5747();

    /* renamed from: ۦۖۛ */
    DownloadInfo mo5748();

    /* renamed from: ۦۖۜ */
    void mo5749(float f, int i2);

    /* renamed from: ۦۖ۟ */
    void mo5750(q80 q80Var);

    /* renamed from: ۦۖ۠ */
    void mo5751();

    /* renamed from: ۦۖۡ */
    void mo5752(float f);

    /* renamed from: ۦۖۢ */
    void mo5753(boolean z, boolean z2, boolean z3);

    /* renamed from: ۦۖۤ */
    void mo5754(int i2, boolean z);

    /* renamed from: ۦۖۥ */
    void mo5755(String str, String str2);

    /* renamed from: ۦۖۦ */
    void mo5756(float f);

    /* renamed from: ۦۖۧ */
    void mo5757(String str, String str2, long j, boolean z, String str3, String str4, int i2, String str5, String str6, int i3, int i4, String str7, String str8, DownloadInfo downloadInfo);

    /* renamed from: ۦۖۨ */
    void mo5758();

    /* renamed from: ۦۖ۫ */
    void mo5759(float f);

    /* renamed from: ۦۖ۬ */
    void mo5760(ArrayList arrayList, boolean z);

    /* renamed from: ۦۗۤ */
    void mo5761(q80 q80Var, int i2, int i3);

    /* renamed from: ۦۗ۫ */
    boolean mo5762();

    /* renamed from: ۦۗ۬ */
    void mo5763(int i2, long j, long j2, long j3);
}
