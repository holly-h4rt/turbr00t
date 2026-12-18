package i;

import android.content.Context;
import com.aspsine.multithreaddownload.DownloadInfo;
import idm.internet.download.manager.DownloadService;
import java.util.ArrayList;
import java.util.TreeMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ha0 implements ym {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final long f6528;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final yq2 f6529;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ DownloadService f6530;

    public ha0(DownloadService downloadService, yq2 yq2Var, long j) {
        this.f6530 = downloadService;
        this.f6529 = yq2Var;
        this.f6528 = j;
    }

    @Override // i.ym
    public final boolean isDataUsageExceededLimitInCurrentSession() {
        DownloadService downloadService = this.f6530;
        return downloadService.m10634(downloadService.m10607());
    }

    @Override // i.ym
    public final boolean isLowBattery(Context context) {
        return this.f6530.m10632(context);
    }

    @Override // i.ym
    public final void onConnectTorrent(String str) {
    }

    @Override // i.ym
    public final void onConnecting() {
    }

    @Override // i.ym
    public final void onCreateFile(long j, long j2) {
    }

    @Override // i.ym
    public final void onStarted() {
    }

    @Override // i.ym
    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final void mo5742(int i2, String str, String str2) {
    }

    @Override // i.ym
    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void mo5743(long j, long j2, TreeMap treeMap, int i2, int i3, int i4, long j3, long j4) {
    }

    @Override // i.ym
    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final void mo5744(long j, long j2, long j3) {
    }

    @Override // i.ym
    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void mo5745() {
    }

    @Override // i.ym
    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final void mo5746() {
    }

    @Override // i.ym
    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final yq2 mo5747() {
        return this.f6529;
    }

    @Override // i.ym
    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final DownloadInfo mo5748() {
        yq2 yq2Var = this.f6529;
        if (yq2Var == null) {
            return null;
        }
        return yq2Var.f16933;
    }

    @Override // i.ym
    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final void mo5749(float f, int i2) {
    }

    @Override // i.ym
    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final void mo5750(q80 q80Var) {
    }

    @Override // i.ym
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void mo5751() {
    }

    @Override // i.ym
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void mo5752(float f) {
    }

    @Override // i.ym
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void mo5753(boolean z, boolean z2, boolean z3) {
    }

    @Override // i.ym
    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void mo5754(int i2, boolean z) {
        DownloadInfo downloadInfo;
        try {
            yq2 yq2Var = this.f6529;
            if (yq2Var == null || (downloadInfo = yq2Var.f16933) == null) {
                return;
            }
            downloadInfo.setThreadnum(i2, false).setAcceptRanges(z).setResume(z).setUseDBResume(true);
        } catch (Exception unused) {
        }
    }

    @Override // i.ym
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void mo5755(String str, String str2) {
    }

    @Override // i.ym
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void mo5756(float f) {
    }

    @Override // i.ym
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void mo5757(String str, String str2, long j, boolean z, String str3, String str4, int i2, String str5, String str6, int i3, int i4, String str7, String str8, DownloadInfo downloadInfo) {
    }

    @Override // i.ym
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void mo5758() {
    }

    @Override // i.ym
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void mo5759(float f) {
    }

    @Override // i.ym
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void mo5760(ArrayList arrayList, boolean z) {
    }

    @Override // i.ym
    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final void mo5761(q80 q80Var, int i2, int i3) {
    }

    @Override // i.ym
    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final boolean mo5762() {
        return false;
    }

    @Override // i.ym
    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final void mo5763(int i2, long j, long j2, long j3) {
    }
}
