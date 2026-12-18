package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.utils.Utils;
import android.app.Activity;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.turbr00t.idm.R;
import java.io.ByteArrayOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class cc1 extends kr0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final Serializable f3655;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Object f3656;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3657 = 0;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f3658;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Object f3659;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Serializable f3660;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc1(dc1 dc1Var, Activity activity, String str, byte[] bArr) {
        super(activity);
        this.f3656 = dc1Var;
        this.f3655 = str;
        this.f3659 = bArr;
        this.f3658 = 5000;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc1(fc0 fc0Var, Activity activity) {
        super(activity, true, -1, activity.getString(R.string.working));
        this.f3656 = fc0Var;
        this.f3655 = new AtomicLong(0L);
    }

    /* JADX WARN: Type inference failed for: r1v14, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r1v19, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r1v3, types: [byte[], java.io.Serializable] */
    @Override // i.xg0
    public final Object doInBackground() {
        Object obj;
        int i2;
        int i3 = this.f3657;
        Object obj2 = this.f3656;
        Serializable serializable = this.f3655;
        if (i3 != 0) {
            AtomicReference atomicReference = new AtomicReference();
            this.f3660 = atomicReference;
            fc0 fc0Var = (fc0) obj2;
            boolean z = fc0Var.f5500;
            boolean z2 = fc0Var.f5498;
            String str = fc0Var.f5497;
            Activity activity = (Activity) fc0Var.f5499;
            ArrayList m4530 = z ? d43.m4530(activity, str, z2, atomicReference) : d43.m4571(activity, str, z2, atomicReference);
            this.f3659 = m4530;
            this.f3658 = m4530 != null ? m4530.size() : 0;
            ((nk1) fc0Var.f5495).onFilesLoaded((List) this.f3659);
            this.f3659 = fc0Var.m5344((List) this.f3659, (AtomicLong) serializable);
            return null;
        }
        int i4 = this.f3658;
        dc1 dc1Var = (dc1) obj2;
        vb1 vb1Var = dc1Var.f4345;
        xb1 xb1Var = dc1Var.f4347.f4993;
        ArrayList arrayList = vb1Var.f15139;
        if (arrayList == null || arrayList.size() <= 1) {
            obj = null;
            String str2 = (String) serializable;
            fc1 fc1Var = xb1Var.f16182;
            long j = i4;
            this.f3660 = d43.m4491(str2, fc1Var.f5519, fc1Var.f5512, fc1Var.f5510, new AtomicInteger(xb1Var.f16182.f5505), j, d43.m4458(vb1Var.f15147));
            if (((byte[]) this.f3659) == null && TextUtils.isEmpty(xb1Var.f16182.f5512)) {
                this.f3660 = d43.m4491(str2, xb1Var.f16182.f5519, vb1Var.m9632(true), xb1Var.f16182.f5510, new AtomicInteger(xb1Var.f16182.f5505), j, d43.m4458(vb1Var.f15147));
            }
        } else {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                try {
                    ArrayList arrayList2 = vb1Var.f15139;
                    if (r5 >= arrayList2.size()) {
                        obj = null;
                        break;
                    }
                    String m2646 = ((ThreadInfo) arrayList2.get(r5)).m2646();
                    fc1 fc1Var2 = xb1Var.f16182;
                    int i5 = r5;
                    obj = null;
                    long j2 = i4;
                    byte[] m4491 = d43.m4491(m2646, fc1Var2.f5519, fc1Var2.f5512, fc1Var2.f5510, new AtomicInteger(xb1Var.f16182.f5505), j2, d43.m4458(vb1Var.f15147));
                    if (m4491 == null && TextUtils.isEmpty(xb1Var.f16182.f5512)) {
                        i2 = i5;
                        m4491 = d43.m4491(((ThreadInfo) arrayList2.get(i2)).m2646(), xb1Var.f16182.f5519, vb1Var.m9632(true), xb1Var.f16182.f5510, new AtomicInteger(xb1Var.f16182.f5505), j2, d43.m4458(vb1Var.f15147));
                    } else {
                        i2 = i5;
                    }
                    if (m4491 != null && m4491.length > 0) {
                        byteArrayOutputStream.write(m4491);
                    }
                    if (byteArrayOutputStream.size() > i4) {
                        break;
                    }
                    r5 = i2 + 1;
                } finally {
                    byteArrayOutputStream.close();
                }
            }
            if (byteArrayOutputStream.size() > 0) {
                this.f3660 = byteArrayOutputStream.toByteArray();
            }
        }
        byte[] bArr = (byte[]) this.f3660;
        if (bArr != null && bArr.length > 0) {
            xb1Var.f16182.f5501.put((String) serializable, bArr);
        }
        return obj;
    }

    @Override // i.kr0
    public void onCancelled2() {
        int i2 = this.f3657;
        super.onCancelled2();
        if (i2 == 1) {
            ((nk1) ((fc0) this.f3656).f5495).onFinish(false);
        }
    }

    @Override // i.kr0, i.xg0
    public void onCleanup() {
        if (this.f3657 == 1) {
            try {
                AtomicReference atomicReference = (AtomicReference) this.f3660;
                if (atomicReference != null && atomicReference.get() != null) {
                    ((xm) ((AtomicReference) this.f3660).get()).cancel();
                }
            } catch (Throwable unused) {
            }
        }
        super.onCleanup();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [i.mk1] */
    /* JADX WARN: Type inference failed for: r7v5, types: [i.mk1] */
    @Override // i.kr0, i.xg0
    public void onError(Throwable th) {
        int i2 = this.f3657;
        super.onError(th);
        final int i3 = 1;
        if (i2 == 1) {
            final ed1 ed1Var = (ed1) ((fc0) this.f3656).f5496;
            fc0 fc0Var = (fc0) ed1Var.f4996;
            Activity activity = (Activity) fc0Var.f5499;
            final int i4 = 0;
            if ((th instanceof q80) && ((q80) th).f12082 == 166) {
                if (fc0Var.f5500) {
                    idm.internet.download.manager.a.m10872(activity, d43.m4716(activity), "https://www.googleapis.com/auth/drive.readonly", null, new Runnable() { // from class: i.mk1
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((nk1) ((fc0) ed1Var.f4996).f5495).onFinish(false);
                        }
                    });
                    return;
                } else {
                    rz0.m9045(activity, "https://mega.nz/login/aff=D7g6AhD2zOA", new Runnable() { // from class: i.mk1
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((nk1) ((fc0) ed1Var.f4996).f5495).onFinish(false);
                        }
                    });
                    return;
                }
            }
            if (activity instanceof BrowserActivity) {
                ((BrowserActivity) activity).showFailureToast(activity, th != null ? th.getMessage() : activity.getString(R.string.some_error_occurred));
            } else {
                d43.m4315(activity, th != null ? th.getMessage() : activity.getString(R.string.some_error_occurred), 1);
            }
            ((nk1) fc0Var.f5495).onFinish(false);
        }
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r7) {
        int i2 = this.f3657;
        Object obj = this.f3656;
        if (i2 != 0) {
            super.onPostExecute(r7);
            ((fc0) obj).m5340((List) this.f3659, this.f3658, ((AtomicLong) this.f3655).get(), true);
            return;
        }
        dc1 dc1Var = (dc1) obj;
        ec1 ec1Var = dc1Var.f4347;
        super.onPostExecute(r7);
        byte[] bArr = (byte[]) this.f3660;
        if (bArr != null && bArr.length != 0) {
            Utils.showSubtitlePreView(ec1Var.f4993.f16182.f5518, bArr, new ja0(25, this, dc1Var.f4345));
        } else {
            Activity activity = ec1Var.f4993.f16182.f5518;
            d43.m4315(activity, activity.getString(R.string.some_error_occurred), 1);
        }
    }
}
