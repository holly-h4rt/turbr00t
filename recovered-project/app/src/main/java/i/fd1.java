package i;

import android.content.Context;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import carbon.widget.RadioButton;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import idm.internet.download.manager.MainActivity;
import java.io.OutputStream;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;
import org.json.JSONObject;
import org.jsoup.internal.StringUtil;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class fd1 implements li1, ae0, i52, c12, tr1 {

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static fd1 f5528;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5529;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Object f5530;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Object f5531;

    public fd1(int i2) {
        Object referenceQueue;
        this.f5529 = i2;
        if (i2 == 16) {
            this.f5530 = new ConcurrentHashMap();
            referenceQueue = new ReferenceQueue();
        } else if (i2 != 26) {
            this.f5531 = new ConcurrentHashMap();
            this.f5530 = Executors.newSingleThreadExecutor();
            return;
        } else {
            referenceQueue = Collections.EMPTY_LIST;
            this.f5530 = referenceQueue;
        }
        this.f5531 = referenceQueue;
    }

    public /* synthetic */ fd1(int i2, Object obj, Object obj2) {
        this.f5529 = i2;
        this.f5531 = obj;
        this.f5530 = obj2;
    }

    public /* synthetic */ fd1(int i2, boolean z) {
        this.f5529 = i2;
    }

    public fd1(ViewPager viewPager) {
        this.f5529 = 24;
        this.f5531 = viewPager;
        this.f5530 = new Rect();
    }

    public fd1(fy1 fy1Var) {
        this.f5529 = 8;
        this.f5531 = fy1Var;
    }

    public fd1(jz jzVar) {
        this.f5529 = 14;
        this.f5530 = jzVar;
        this.f5531 = new Object();
    }

    public fd1(my1 my1Var, rr rrVar) {
        this.f5529 = 25;
        my1Var.getClass();
        rrVar.getClass();
        this.f5530 = my1Var;
        this.f5531 = rrVar;
    }

    public fd1(o42 o42Var, o42 o42Var2) {
        this.f5529 = 11;
        this.f5530 = new uz1(o42Var);
        this.f5531 = new uz1(o42Var2);
    }

    public /* synthetic */ fd1(Object obj, Object obj2, boolean z, int i2) {
        this.f5529 = i2;
        this.f5530 = obj;
        this.f5531 = obj2;
    }

    public fd1(ProfileStoreBoundaryInterface profileStoreBoundaryInterface) {
        this.f5529 = 9;
        this.f5531 = new HashMap();
        this.f5530 = profileStoreBoundaryInterface;
    }

    public fd1(JSONObject jSONObject, ArrayList arrayList, ArrayList arrayList2) {
        this.f5529 = 6;
        this.f5530 = jSONObject;
        this.f5531 = arrayList;
    }

    @Override // i.i52
    public long contentLength() {
        return ((a11) this.f5530).contentLength();
    }

    @Override // i.i52
    public List getAdditionalContent() {
        return null;
    }

    @Override // i.i52
    public byte[] getContent() {
        return ((a11) this.f5530).f2489;
    }

    @Override // i.i52
    public bk1 getContentType() {
        return ((a11) this.f5530).f2488;
    }

    @Override // i.tr1
    public ac3 onApplyWindowInsets(View view, ac3 ac3Var) {
        ViewPager viewPager = (ViewPager) this.f5531;
        ac3 m6035 = i63.m6035(view, ac3Var);
        if (m6035.f2670.mo9122()) {
            return m6035;
        }
        Rect rect = (Rect) this.f5530;
        rect.left = m6035.m3446();
        rect.top = m6035.m3444();
        rect.right = m6035.m3448();
        rect.bottom = m6035.m3447();
        int childCount = viewPager.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            ac3 m6038 = i63.m6038(viewPager.getChildAt(i2), m6035);
            rect.left = Math.min(m6038.m3446(), rect.left);
            rect.top = Math.min(m6038.m3444(), rect.top);
            rect.right = Math.min(m6038.m3448(), rect.right);
            rect.bottom = Math.min(m6038.m3447(), rect.bottom);
        }
        return m6035.m3443(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f5529;
        if (i2 == 0) {
            MainActivity mainActivity = ((hd1) this.f5531).f6590;
            int i3 = MainActivity.f17890;
            rz0.m9038(155, mainActivity, "application/x-bittorrent");
            ((mi1) this.f5530).dismiss();
            mi1Var.dismiss();
            return;
        }
        int i4 = 2;
        if (i2 == 2) {
            ((mi1) this.f5530).dismiss();
            pf1 pf1Var = (pf1) this.f5531;
            DownloadInfo downloadInfo = pf1Var.f11678;
            downloadInfo.setWifiOnly(pf1Var.f11673.isChecked()).setRetry(pf1Var.f11674.isChecked()).setProxy(pf1Var.f11675.isChecked()).setAdvanceDownloadMethod(pf1Var.f11682.isChecked());
            downloadInfo.setMoveFile(pf1Var.f11683.m2625());
            downloadInfo.setName(d43.m4354(pf1Var.f11677.getText().toString().trim()));
            downloadInfo.setDir(pf1Var.f11679.getText().toString().trim());
            new vt0(this, pf1Var.f11680, i4).execute();
            return;
        }
        if (i2 != 3) {
            MainActivity mainActivity2 = (MainActivity) this.f5531;
            new ei1(mainActivity2).autoDismiss(false).title(mainActivity2.getString(R.string.set_sdcard_path)).inputType(16).input((CharSequence) mainActivity2.getString(R.string.set_sdcard_path_desc), (CharSequence) d43.m4566(mainActivity2.getApplicationContext()).m7603("external_card_path", ""), false, (hi1) new l50(5)).maxLineCount(8).positiveText(mainActivity2.getString(R.string.action_set)).negativeText(mainActivity2.getString(R.string.action_cancel)).onPositive(new hu0(15, this, (RadioButton) this.f5530)).onNegative(new hb1(13)).show();
            return;
        }
        ((mi1) this.f5530).dismiss();
        pf1 pf1Var2 = (pf1) this.f5531;
        DownloadInfo downloadInfo2 = pf1Var2.f11678;
        downloadInfo2.setWifiOnly(pf1Var2.f11673.isChecked()).setRetry(pf1Var2.f11674.isChecked()).setProxy(pf1Var2.f11675.isChecked()).setAdvanceDownloadMethod(pf1Var2.f11682.isChecked());
        downloadInfo2.setMoveFile(pf1Var2.f11683.m2625());
        downloadInfo2.setName(d43.m4354(pf1Var2.f11677.getText().toString().trim()));
        downloadInfo2.setDir(pf1Var2.f11679.getText().toString().trim());
        new vt0(this, pf1Var2.f11680, 4).execute();
    }

    @Override // i.ae0
    public void onDismiss(ce0 ce0Var) {
    }

    @Override // i.ae0
    public void onIconClick(ce0 ce0Var, int i2, CharSequence charSequence) {
        p7.m8078().m8122(new cb(3, charSequence));
        ce0Var.m3954(i2);
    }

    @Override // i.ae0
    public void onItemClick(ce0 ce0Var, int i2, CharSequence charSequence) {
        ((MainActivity) this.f5531).O.set(true);
        MaterialEditText materialEditText = (MaterialEditText) this.f5530;
        materialEditText.setEnabled(true);
        materialEditText.setTextProgrammatically(charSequence);
        try {
            ce0Var.dismiss();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public String toString() {
        StringBuilder m5294;
        int i2 = this.f5529;
        if (i2 == 8) {
            String str = "[ ";
            if (((eg2) this.f5530) != null) {
                for (int i3 = 0; i3 < 9; i3++) {
                    StringBuilder m10436 = zw1.m10436(str);
                    m10436.append(((eg2) this.f5530).f5040[i3]);
                    m10436.append(" ");
                    str = m10436.toString();
                }
            }
            m5294 = f30.m5294(str, "] ");
            m5294.append((eg2) this.f5530);
        } else {
            if (i2 != 17) {
                return super.toString();
            }
            m5294 = (StringBuilder) this.f5531;
            if (m5294 == null) {
                String str2 = (String) this.f5530;
                return str2 == null ? "" : str2;
            }
        }
        return m5294.toString();
    }

    @Override // i.i52
    public void writeTo(OutputStream outputStream) {
        g4 g4Var;
        long j;
        long j2;
        g4 g4Var2 = (g4) this.f5531;
        a11 a11Var = (a11) this.f5530;
        long j3 = 0;
        long max = Math.max(0L, a11Var.contentLength());
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ArrayList arrayList = new ArrayList();
        byte[] bArr = a11Var.f2489;
        if (bArr != null) {
            arrayList.add(bArr);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            byte[] bArr2 = (byte[]) it.next();
            if (bArr2 != null) {
                long j4 = elapsedRealtime;
                int i2 = 0;
                while (true) {
                    int length = bArr2.length;
                    if (i2 >= length) {
                        break;
                    }
                    int min = Math.min(65536, length - i2);
                    outputStream.write(bArr2, i2, min);
                    long j5 = j3 + min;
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    if (j5 >= max || elapsedRealtime2 - j4 < 100) {
                        g4Var = g4Var2;
                        j = max;
                        j2 = j5;
                    } else {
                        g4Var = g4Var2;
                        long j6 = max;
                        j2 = j5;
                        g4Var.m5473(j2, j6, false);
                        j = j6;
                        j4 = elapsedRealtime2;
                    }
                    i2 += 65536;
                    j3 = j2;
                    max = j;
                    g4Var2 = g4Var;
                }
                elapsedRealtime = j4;
            }
            g4Var2 = g4Var2;
            max = max;
        }
        g4Var2.m5473(j3, max, true);
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public void m5360(sh2 sh2Var, fd1 fd1Var) {
        sh2Var.getClass();
        rr rrVar = (rr) this.f5531;
        ((id2) rrVar.f13004).execute(new z81(this, sh2Var, fd1Var, 16));
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public void m5361(sh2 sh2Var, int i2) {
        sh2Var.getClass();
        rr rrVar = (rr) this.f5531;
        ((id2) rrVar.f13004).execute(new ji2((my1) this.f5530, sh2Var, false, i2));
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public sh2 m5362(xc3 xc3Var) {
        sh2 m6382;
        xc3Var.getClass();
        synchronized (this.f5531) {
            m6382 = ((jz) this.f5530).m6382(xc3Var);
        }
        return m6382;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public void m5363() {
        StringBuilder sb = (StringBuilder) this.f5531;
        if (sb != null) {
            StringUtil.releaseBuilderVoid(sb);
            this.f5531 = null;
        }
        this.f5530 = null;
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public String m5364() {
        StringBuilder sb = (StringBuilder) this.f5531;
        if (sb == null) {
            String str = (String) this.f5530;
            return str == null ? "" : str;
        }
        String releaseBuilder = StringUtil.releaseBuilder(sb);
        this.f5530 = releaseBuilder;
        this.f5531 = null;
        return releaseBuilder;
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public sh2 m5365(xc3 xc3Var) {
        sh2 m6378;
        synchronized (this.f5531) {
            m6378 = ((jz) this.f5530).m6378(xc3Var);
        }
        return m6378;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public void m5366(final Context context, final int i2, final String str, final String str2, final boolean z, final int i3) {
        if (str != null) {
            try {
                if (str.length() > 4 && str.substring(0, 5).equalsIgnoreCase("data:")) {
                    return;
                }
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        }
        ((ConcurrentHashMap) this.f5531).put(Integer.valueOf(i2), str);
        ((ExecutorService) this.f5530).execute(new Runnable() { // from class: i.ml2
            @Override // java.lang.Runnable
            public final void run() {
                mz.m7342(context).m7347(i2, str, str2, z, i3);
            }
        });
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public void m5367(char c) {
        StringBuilder sb = (StringBuilder) this.f5531;
        if (sb != null) {
            sb.append(c);
            return;
        }
        if (((String) this.f5530) == null) {
            this.f5530 = String.valueOf(c);
            return;
        }
        StringBuilder borrowBuilder = StringUtil.borrowBuilder();
        this.f5531 = borrowBuilder;
        borrowBuilder.append((String) this.f5530);
        this.f5530 = null;
        ((StringBuilder) this.f5531).append(c);
    }

    @Override // i.c12
    /* renamed from: ۦۖۢ */
    public void mo3894() {
        ((f03) this.f5531).m5225(0L);
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public int m5368(int i2, List list) {
        int i3;
        int i4;
        int i5;
        int i6;
        fd1 fd1Var = this;
        uz1 uz1Var = (uz1) fd1Var.f5530;
        int i7 = 1;
        int size = list.size() - 1;
        int i8 = 0;
        int i9 = -1;
        while (size >= 0) {
            int i10 = i8 * 3;
            char charAt = uz1Var.charAt(i10 + 1);
            int i11 = 2;
            int charAt2 = uz1Var.charAt(i10 + 2) & 2047;
            String str = (String) list.get(size);
            int i12 = (charAt2 + charAt) - i7;
            while (true) {
                if (charAt > i12) {
                    i3 = size;
                    i4 = i7;
                    i5 = i11;
                    i8 = -1;
                    break;
                }
                int i13 = (charAt + i12) >>> i7;
                char charAt3 = uz1Var.charAt(i13 * 3);
                int length = str.length();
                uz1 uz1Var2 = (uz1) fd1Var.f5531;
                i5 = i11;
                char charAt4 = uz1Var2.charAt(charAt3);
                i4 = i7;
                int min = Math.min((int) charAt4, length);
                int i14 = 0;
                while (true) {
                    if (i14 >= min) {
                        i3 = size;
                        i6 = length - charAt4;
                        break;
                    }
                    char charAt5 = str.charAt(i14);
                    i3 = size;
                    char charAt6 = uz1Var2.charAt(charAt3 + 1 + i14);
                    if (charAt5 != charAt6) {
                        i6 = charAt5 - charAt6;
                        break;
                    }
                    i14++;
                    size = i3;
                }
                if (i6 >= 0) {
                    if (i6 <= 0) {
                        i8 = i13;
                        break;
                    }
                    charAt = i13 + 1;
                } else {
                    i12 = i13 - 1;
                }
                fd1Var = this;
                i11 = i5;
                i7 = i4;
                size = i3;
            }
            if (i8 == -1) {
                break;
            }
            char charAt7 = uz1Var.charAt((i8 * 3) + 2);
            if (((charAt7 >> 11) & 1) != 0) {
                i9 = i3 + 1;
            }
            int i15 = (charAt7 >> 14) & 3;
            int i16 = i15 == i4 ? i5 : i15 == i5 ? 1 : 0;
            if (i16 != 0 && (i2 == 0 || vs1.m9746(i2, i16))) {
                i9 = i3;
            }
            int i17 = (charAt7 >> '\f') & 3;
            int i18 = i17 == 1 ? 2 : i17 == 2 ? 1 : 0;
            if (i3 > 0 && i18 != 0 && (i2 == 0 || vs1.m9746(i2, i18))) {
                i9 = i3 - 1;
            }
            size = i3 - 1;
            fd1Var = this;
            i7 = 1;
        }
        return i9;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public boolean m5369() {
        return (((StringBuilder) this.f5531) == null && ((String) this.f5530) == null) ? false : true;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public void m5370(String str) {
        StringBuilder sb = (StringBuilder) this.f5531;
        if (sb != null) {
            sb.append(str);
            return;
        }
        if (((String) this.f5530) == null) {
            this.f5530 = str;
            return;
        }
        StringBuilder borrowBuilder = StringUtil.borrowBuilder();
        this.f5531 = borrowBuilder;
        borrowBuilder.append((String) this.f5530);
        this.f5530 = null;
        ((StringBuilder) this.f5531).append(str);
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public boolean m5371(xc3 xc3Var) {
        boolean containsKey;
        synchronized (this.f5531) {
            containsKey = ((jz) this.f5530).f8051.containsKey(xc3Var);
        }
        return containsKey;
    }

    @Override // i.c12
    /* renamed from: ۦۖ۫ */
    public void mo3895(int i2, int i3) {
        Calendar calendar = (Calendar) ((Calendar) this.f5530).clone();
        calendar.set(11, i2);
        calendar.set(12, i3);
        calendar.set(13, 0);
        calendar.set(14, 0);
        ((f03) this.f5531).m5225(calendar.getTimeInMillis());
    }
}
