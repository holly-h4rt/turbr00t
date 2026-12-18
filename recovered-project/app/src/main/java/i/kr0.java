package i;

import android.app.Activity;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class kr0 extends xg0 {
    private final mi1 dialog;
    private boolean enableErrorToast;
    private final Activity mActivity;

    public kr0(Activity activity) {
        this(activity, false, -1);
    }

    public kr0(Activity activity, boolean z, int i2) {
        this(activity, z, i2, activity.getString(R.string.working));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r6v2, types: [int, boolean] */
    public kr0(Activity activity, boolean z, int i2, CharSequence charSequence) {
        this.enableErrorToast = true;
        this.mActivity = activity;
        ei1 content = new ei1(activity).autoDismiss(false).cancelable(false).progress(i2 >>> 31, Math.max(i2, 0), (~i2) >>> 31).title(charSequence).content(activity.getString(R.string.please_wait));
        if (z) {
            content.positiveText(activity.getString(R.string.action_cancel));
            content.onPositive(new z80(this, 15));
        }
        this.dialog = content.show();
    }

    /* renamed from: ۦۖۨ */
    public static /* synthetic */ void m6579(kr0 kr0Var, CharSequence charSequence) {
        kr0Var.dialog.setTitle(charSequence);
    }

    public mi1 getDialog() {
        return this.dialog;
    }

    @Override // i.xg0
    public final void onCancelled(Void r1, Throwable th) {
    }

    public void onCancelled2() {
        try {
            this.dialog.dismiss();
        } catch (Throwable unused) {
        }
    }

    @Override // i.xg0
    public void onCleanup() {
        try {
            this.dialog.dismiss();
        } catch (Throwable unused) {
        }
    }

    @Override // i.xg0
    public void onError(Throwable th) {
        if (this.enableErrorToast) {
            Activity activity = this.mActivity;
            d43.m4315(activity, th != null ? th.getMessage() : activity.getString(R.string.some_error_occurred), 1);
        }
        try {
            this.dialog.dismiss();
        } catch (Throwable unused) {
        }
    }

    @Override // i.xg0
    public void onPostExecute(Void r1) {
        try {
            this.dialog.dismiss();
        } catch (Throwable unused) {
        }
    }

    public void setDialogTitle(CharSequence charSequence) {
        if (this.dialog != null) {
            this.mActivity.runOnUiThread(new ja0(4, this, charSequence));
        }
    }

    public kr0 setEnableErrorToast(boolean z) {
        this.enableErrorToast = z;
        return this;
    }
}
