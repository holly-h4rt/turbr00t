package i;

import android.app.Activity;
import com.turbr00t.idm.R;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class jr0 extends xg0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final mi1 f7955;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Activity f7956;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final AtomicReference f7957;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final boolean f7958;

    public jr0(Activity activity) {
        String string = activity.getString(R.string.working);
        this.f7958 = true;
        this.f7957 = new AtomicReference();
        this.f7956 = activity;
        ei1 content = new ei1(activity).autoDismiss(false).cancelable(false).progress(true, 0, false).title(string).content(activity.getString(R.string.please_wait));
        content.positiveText(activity.getString(R.string.action_cancel));
        content.onPositive(new z80(this, 16));
        this.f7955 = content.show();
    }

    @Override // i.xg0
    public final void onCancelled(Object obj, Throwable th) {
        try {
            xm xmVar = (xm) this.f7957.get();
            if (xmVar != null) {
                xmVar.cancel();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        onCancelled2();
        try {
            this.f7955.dismiss();
        } catch (Throwable unused) {
        }
    }

    public void onCancelled2() {
    }

    @Override // i.xg0
    public final void onCleanup() {
        cancel();
        try {
            this.f7955.dismiss();
        } catch (Throwable unused) {
        }
    }

    @Override // i.xg0
    public final void onError(Throwable th) {
        onError2(th);
    }

    public void onError2(Throwable th) {
        if (this.f7958) {
            d43.m4243(this.f7956, th);
        }
    }

    @Override // i.xg0
    public final void onPostExecute(Object obj) {
        try {
            onSuccess2(obj);
        } catch (Throwable th) {
            onError2(th);
        }
    }

    @Override // i.xg0
    public final void onPreExecute() {
    }

    public abstract void onSuccess2(Object obj);
}
