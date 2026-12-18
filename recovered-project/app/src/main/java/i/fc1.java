package i;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.rengwuxian.materialedittext.ETextView;
import com.turbr00t.idm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fc1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final HashMap f5501 = new HashMap();

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public View f5502;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final boolean f5503;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f5504;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f5505;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final int f5506;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final String f5507;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public p80 f5508;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final xb1 f5509;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final boolean f5510;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final boolean f5511;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final String f5512;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final boolean f5513;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final int f5514;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final boolean f5515;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final boolean f5516;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f5517;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public Activity f5518;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String f5519;

    public fc1(Activity activity, ArrayList arrayList, String str, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i2, int i3, String str4, int i4, int i5, boolean z6, p80 p80Var) {
        this.f5518 = activity;
        Collections.sort(arrayList, new i6(4));
        if (!d43.m4567(activity).f11166) {
            m5345(arrayList, false);
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size() + 1);
        arrayList2.add(new vb1(""));
        arrayList2.addAll(arrayList);
        this.f5503 = z6;
        this.f5509 = new xb1(this, arrayList2, activity);
        this.f5517 = str;
        this.f5519 = str2;
        this.f5512 = str3;
        this.f5510 = z;
        this.f5511 = z2;
        this.f5515 = z3;
        this.f5516 = z4;
        this.f5513 = z5;
        this.f5514 = i2;
        this.f5506 = i3;
        this.f5507 = str4;
        this.f5504 = i4;
        this.f5505 = i5;
        this.f5508 = p80Var;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static boolean m5345(ArrayList arrayList, boolean z) {
        String str;
        Iterator it = arrayList.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            vb1 vb1Var = (vb1) it.next();
            if (!vb1Var.f15135 && !vb1Var.f15129 && vb1Var.m9627() && vb1Var.m9635() != z) {
                String str2 = ".ts";
                if (vb1Var.m9630(false) == 1) {
                    if (z) {
                        str2 = ".aac";
                        str = "audio/aac";
                    } else {
                        str = "audio/mp2t";
                    }
                } else if (vb1Var.m9630(false) == 2) {
                    if (z) {
                        str2 = ".mp4";
                        str = "video/mp4";
                    } else {
                        str = "video/mp2t";
                    }
                }
                vb1Var.m9659(str);
                vb1Var.m9657(d43.m4587(vb1Var.f15133, str2));
                vb1Var.f15126 = z;
                z2 = true;
            }
        }
        return z2;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m5346() {
        View inflate = this.f5518.getLayoutInflater().inflate(R.layout.download_option, (ViewGroup) null);
        ETextView eTextView = (ETextView) inflate.findViewById(R.id.title);
        Activity activity = this.f5518;
        eTextView.setTextColor(ContextCompat.getColor(activity, d43.m4716(activity) ? R.color.white : R.color.black));
        inflate.findViewById(R.id.download_settings).setVisibility(8);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.download_list);
        recyclerView.setFocusable(false);
        recyclerView.setItemAnimator(null);
        recyclerView.setLayoutManager(new LinearLayoutManager());
        xb1 xb1Var = this.f5509;
        recyclerView.setAdapter(xb1Var);
        mi1 build = new ei1(this.f5518).autoDismiss(false).disableAnimation(true).canceledOnTouchOutside(false).customView(inflate, false).positiveText(this.f5518.getString(R.string.close)).onPositive(new wb1(this)).cancelListener(new gk0(this, 2)).dismissListener(new k60(this, 5)).build();
        new q31(new yb1(this, build)).m8345(recyclerView);
        xb1Var.f16181 = new wb1(this);
        build.show();
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m5347(vb1 vb1Var) {
        String str;
        if (this.f5508 != null) {
            String m9641 = vb1Var.m9641();
            ArrayList arrayList = vb1Var.f15139;
            String str2 = this.f5517;
            if (!TextUtils.isEmpty(str2)) {
                int lastIndexOf = m9641.lastIndexOf(46);
                if (lastIndexOf != -1) {
                    String substring = m9641.substring(lastIndexOf);
                    if (!str2.endsWith(substring)) {
                        m9641 = str2.concat(substring);
                    }
                }
                m9641 = str2;
            }
            DownloadInfo stream = new DownloadInfo(true).setUri(vb1Var.m9632(true)).setAudioUri(vb1Var.m9638()).setName(m9641).setLength(vb1Var.f15136).setStream(vb1Var.f15137);
            int m9642 = vb1Var.m9642();
            boolean z = d43.m4567(this.f5518).f11093;
            boolean z2 = this.f5516;
            if (z || !d43.m4567(this.f5518).f11053) {
                str = null;
            } else {
                Activity activity = this.f5518;
                str = d43.m4505(activity, d43.m4567(activity).m7888(true), m9642, z2);
            }
            if (TextUtils.isEmpty(str)) {
                Activity activity2 = this.f5518;
                str = d43.m4505(activity2, d43.m4567(activity2).m7897(), m9642, z2);
            }
            DownloadInfo totalPartsCount = stream.setDir(str).setType(vb1Var.m9642()).setContentType(vb1Var.f15138).setReferer(this.f5512).setWifiOnly(this.f5511).setRetry(this.f5515).setHidden(z2).setAdvanceDownloadMethod(this.f5513).setUseReferer(this.f5506).setProxy(this.f5510).setCookies(this.f5507).setThreadnum(this.f5514, true).setSecureUri(this.f5503).setMaxRetries(d43.m4561(this.f5518, false).f11026).setDefaultLimits(this.f5518).setNameOrig(vb1Var.m9641()).setNameTitle(str2).setHasNoAudio(vb1Var.f15127).setLinkType(this.f5504).setSpecialType(this.f5505).setConversionNeeded(vb1Var.m9635()).setRuntime(vb1Var.f15122).setM3u8(true).setIdentifier(vb1Var.f15142).setAdditionalHeaders(vb1Var.f15147).setM3u8DecryptionKeyRequired(vb1Var.f15148).setM3u8EncryptedStream(vb1Var.m9628()).setSplitFileType(vb1Var.f15135).setTotalPartsCount(arrayList != null ? arrayList.size() : 0);
            totalPartsCount.setResume(true);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((ThreadInfo) it.next()).m2644(totalPartsCount.getUUID());
            }
            this.f5508.showAddDialog(totalPartsCount, arrayList, str2, false);
        }
    }
}
