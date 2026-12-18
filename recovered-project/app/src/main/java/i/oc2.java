package i;

import android.content.Context;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class oc2 implements gi1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final DownloadInfo f10657;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final CharSequence f10658;

    public oc2(DownloadInfo downloadInfo, String str) {
        this.f10657 = downloadInfo;
        this.f10658 = str;
    }

    @Override // i.gi1
    public final CharSequence getText(Context context) {
        return TextUtils.concat(this.f10658, "\n", context.getString(R.string.date_added), ": ", d43.m4246(this.f10657.getAddedOn(), false));
    }
}
