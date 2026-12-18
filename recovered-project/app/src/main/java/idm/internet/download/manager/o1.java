package idm.internet.download.manager;

import android.net.Uri;
import android.provider.Settings;
import android.widget.TextView;
import com.aspsine.multithreaddownload.StringPair;
import com.aspsine.multithreaddownload.util.Scheduler;
import com.turbr00t.idm.R;
import i.b71;
import i.d43;
import i.xg0;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class o1 extends xg0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ Scheduler f18226;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ TextView f18227;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ MainActivity.a f18228;

    public o1(MainActivity.a aVar, Scheduler scheduler, TextView textView) {
        this.f18228 = aVar;
        this.f18226 = scheduler;
        this.f18227 = textView;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        boolean m4749;
        MainActivity.a aVar;
        Uri uri;
        Scheduler scheduler = this.f18226;
        StringPair stringPair = null;
        try {
            m4749 = d43.m4749(scheduler.getRingtone());
            aVar = this.f18228;
        } catch (Throwable unused) {
        }
        if (!m4749 || scheduler.isValid()) {
            return new StringPair(b71.m3685(aVar.getActivity(), scheduler.getRingtone(), d43.m4749(scheduler.getRingtone()) ? aVar.getString(R.string.pref_ringtone_silent) : d43.m4586(scheduler.getRingtone())), scheduler.getRingtone());
        }
        try {
            uri = Settings.System.DEFAULT_NOTIFICATION_URI;
        } catch (Throwable unused2) {
            uri = null;
        }
        if (uri != null) {
            String uri2 = uri.toString();
            stringPair = new StringPair(b71.m3685(aVar.getActivity(), uri2, d43.m4586(uri2)), uri2);
        }
        return stringPair;
    }

    @Override // i.xg0
    public final void onPostExecute(Object obj) {
        StringPair stringPair = (StringPair) obj;
        if (stringPair != null) {
            String key = stringPair.getKey();
            TextView textView = this.f18227;
            textView.setText(key);
            textView.setTag(stringPair.getVal());
        }
    }
}
