package i;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import com.aspsine.multithreaddownload.DownloadInfo;
import idm.internet.download.manager.DownloadService;
import java.util.Collections;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class u80 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f14483 = 1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Context f14484;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ String f14485;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ String f14486;

    public /* synthetic */ u80(Context context, String str, String str2) {
        this.f14484 = context;
        this.f14486 = str;
        this.f14485 = str2;
    }

    public /* synthetic */ u80(String str, String str2, Context context) {
        this.f14486 = str;
        this.f14485 = str2;
        this.f14484 = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f14483;
        String str = this.f14485;
        String str2 = this.f14486;
        Context context = this.f14484;
        if (i2 != 0) {
            try {
                ((cz) ((om2) mz.m7342(context).f9939).f10826).getWritableDatabase().execSQL("insert or ignore into start_page_news_filters(type, value) values(?, ?)", new Object[]{str2, str});
                return;
            } catch (SQLiteException unused) {
                return;
            }
        }
        kr2 kr2Var = DownloadService.f17625;
        try {
            DownloadInfo m7707 = ((om2) ((mz) t80.m9252().f13863).f9939).m7707(null, str2, str);
            t80.m9252().m9281(Collections.singletonList(m7707.getUUID()));
            d43.m4405(context, m7707, true);
            t80.m9252().m9258(m7707.getUUID());
            m7707.setState(107);
            DownloadService.m10575(context, m7707);
            DownloadService.m10545(m7707, "onerror", "not_succeeded", "Download canceled");
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
