package i;

import android.content.Context;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.rengwuxian.materialedittext.ETextView;
import com.turbr00t.idm.R;
import java.util.LinkedHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qg1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ETextView f12301;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ETextView f12302;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final ETextView f12303;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final ETextView f12304;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public long f12305;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final ETextView f12306;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final ETextView f12307;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final ETextView f12308;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final ETextView f12309;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final ETextView f12310;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final ETextView f12311;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final ETextView f12312;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final ETextView f12313;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ETextView f12314;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f12315;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final ETextView f12316;

    public qg1(String str, ETextView eTextView, ETextView eTextView2, ETextView eTextView3, ETextView eTextView4, ETextView eTextView5, ETextView eTextView6, ETextView eTextView7, ETextView eTextView8, ETextView eTextView9, ETextView eTextView10, ETextView eTextView11, ETextView eTextView12, ETextView eTextView13, ETextView eTextView14) {
        this.f12315 = str;
        this.f12314 = eTextView;
        this.f12316 = eTextView2;
        this.f12309 = eTextView3;
        this.f12307 = eTextView4;
        this.f12308 = eTextView5;
        this.f12312 = eTextView6;
        this.f12313 = eTextView7;
        this.f12310 = eTextView8;
        this.f12311 = eTextView9;
        this.f12303 = eTextView10;
        this.f12304 = eTextView11;
        this.f12301 = eTextView12;
        this.f12302 = eTextView13;
        this.f12306 = eTextView14;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m8547(Context context, DownloadInfo downloadInfo) {
        String string;
        CharSequence averageSpeed;
        if (downloadInfo != null) {
            try {
                if (downloadInfo.isTorrent()) {
                    boolean m4749 = d43.m4749(downloadInfo.getHash());
                    ETextView eTextView = this.f12306;
                    if (m4749) {
                        eTextView.setTextIfChanged("-");
                    } else {
                        eTextView.setTextIfChanged(downloadInfo.getHash());
                    }
                }
                this.f12314.setTextIfChanged(downloadInfo.getName());
                this.f12316.setTextIfChanged(downloadInfo.isSecureUri() ? context.getString(R.string.this_is_secure_url) : downloadInfo.getUri());
                this.f12302.setTextIfChanged(downloadInfo.getResume().toString(context));
                this.f12309.setTextIfChanged(downloadInfo.getDir());
                long length = downloadInfo.getLength();
                ETextView eTextView2 = this.f12307;
                if (length > 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(d43.m4674(downloadInfo.getLength(), false));
                    sb.append(" (");
                    sb.append(context.getString(R.string.n_bytes, downloadInfo.getLength() + ""));
                    sb.append(")");
                    string = sb.toString();
                } else {
                    string = (!downloadInfo.isM3u8() || downloadInfo.getTotalPartsCount() <= 0) ? context.getString(R.string.unknown) : context.getString(R.string.part_x_of_y, Integer.valueOf(downloadInfo.getTotalPartsFinishedUpToDate()), Integer.valueOf(downloadInfo.getTotalPartsCount()));
                }
                eTextView2.setTextIfChanged(string);
                ETextView eTextView3 = this.f12308;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(d43.m4674(downloadInfo.getFinished(), false));
                sb2.append(" (");
                sb2.append(context.getString(R.string.n_bytes, downloadInfo.getFinished() + ""));
                sb2.append(")");
                eTextView3.setTextIfChanged(sb2.toString());
                boolean isDownloadingOrSeeding = downloadInfo.isDownloadingOrSeeding();
                ETextView eTextView4 = this.f12312;
                ETextView eTextView5 = this.f12313;
                if (isDownloadingOrSeeding) {
                    eTextView5.setTextIfChanged(context.getString(R.string.speed));
                    averageSpeed = downloadInfo.getSpeedText();
                } else {
                    eTextView5.setTextIfChanged(context.getString(R.string.average_speed));
                    averageSpeed = downloadInfo.getAverageSpeed("-");
                }
                eTextView4.setTextIfChanged(averageSpeed);
                this.f12303.setTextIfChanged(d43.m4246(downloadInfo.getAddedOn(), false));
                this.f12304.setTextIfChanged(d43.m4252(downloadInfo.getActiveTimeForDisplay() / 1000.0d, false, true));
                this.f12301.setTextIfChanged(context.getString(downloadInfo.isWifiOnly() ? R.string.yes : R.string.no));
                boolean isFinished = downloadInfo.isFinished();
                ETextView eTextView6 = this.f12310;
                ETextView eTextView7 = this.f12311;
                if (isFinished || downloadInfo.isSeeding()) {
                    eTextView7.setTextIfChanged(context.getString(R.string.date_completed));
                    eTextView6.setTextIfChanged(d43.m4246(downloadInfo.getCompletedOn(), false));
                    return;
                }
                eTextView7.setTextIfChanged(context.getString(R.string.date_modified));
                if (downloadInfo.isPaused() || System.currentTimeMillis() - this.f12305 > 15000) {
                    LinkedHashMap linkedHashMap = rz0.O;
                    new a4(eTextView6, downloadInfo).execute();
                    this.f12305 = System.currentTimeMillis();
                }
            } catch (Throwable unused) {
            }
        }
    }
}
