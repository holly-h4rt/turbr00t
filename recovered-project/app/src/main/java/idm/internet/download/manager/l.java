package idm.internet.download.manager;

import android.app.Activity;
import android.net.Uri;
import i.ce;
import i.d43;
import i.kr0;
import i.lx0;
import idm.internet.download.manager.IDMSettingsActivity;
import java.io.File;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class l extends kr0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public String f18204;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ String f18205;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ IDMSettingsActivity.TorrentPreferenceFragment f18206;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ ce f18207;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(IDMSettingsActivity.TorrentPreferenceFragment torrentPreferenceFragment, Activity activity, String str, ce ceVar) {
        super(activity);
        this.f18206 = torrentPreferenceFragment;
        this.f18205 = str;
        this.f18207 = ceVar;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        IDMSettingsActivity.TorrentPreferenceFragment torrentPreferenceFragment = this.f18206;
        Activity activity = torrentPreferenceFragment.getActivity();
        String str = this.f18205;
        String m6954 = lx0.m6954(activity, Uri.parse(str), true);
        String absolutePath = new File(torrentPreferenceFragment.getActivity().getFilesDir(), "ip_filter_file." + d43.m4429(d43.m4542(new File(m6954).getName(), true), "dat")).getAbsolutePath();
        this.f18204 = absolutePath;
        d43.m4376(str, absolutePath);
        return null;
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r1) {
        super.onPostExecute(r1);
        this.f18207.mo1159(this.f18204);
    }
}
