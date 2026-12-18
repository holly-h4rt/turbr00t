package i;

import acr.browser.lightning.activity.BrowserActivity;
import android.text.TextUtils;
import android.widget.ImageView;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class gf implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f6158;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Object f6159;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6160 = 0;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ String f6161;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ int f6162;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ int f6163;

    public /* synthetic */ gf(int i2, int i3, kf kfVar, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.f6158 = arrayList;
        this.f6163 = i2;
        this.f6161 = str;
        this.f6159 = arrayList2;
        this.f6162 = i3;
    }

    public /* synthetic */ gf(BrowserActivity browserActivity, ImageView imageView, String str, int i2, int i3) {
        this.f6158 = browserActivity;
        this.f6159 = imageView;
        this.f6161 = str;
        this.f6163 = i2;
        this.f6162 = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ud udVar;
        Comparator comparingLong;
        int i2 = this.f6160;
        int i3 = this.f6162;
        int i4 = this.f6163;
        String str = this.f6161;
        Object obj = this.f6159;
        Object obj2 = this.f6158;
        if (i2 != 0) {
            ((BrowserActivity) obj2).lambda$updateDownloadCount$169((ImageView) obj, str, i4, i3);
            return;
        }
        ArrayList arrayList = (ArrayList) obj;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US);
        Iterator it = ((ArrayList) obj2).iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            mc mcVar = (mc) it.next();
            if (i4 == 1 ? mcVar.f9546 : i4 == 2 ? !mcVar.f9546 : true) {
                if (!TextUtils.isEmpty(str)) {
                    String format = mcVar.f9547 > 0 ? simpleDateFormat.format(new Date(mcVar.f9547)) : "";
                    String m4704 = d43.m4704(mcVar.f9550, null, 1, false);
                    StringBuilder sb = new StringBuilder();
                    sb.append(d43.m4429(mcVar.f9549, ""));
                    sb.append("\n");
                    zw1.m10434(sb, d43.m4429(mcVar.f9548, ""), "\n", format, "\n");
                    sb.append(m4704);
                    z = sb.toString().toLowerCase(Locale.ROOT).contains(str);
                }
                if (z) {
                    arrayList.add(mcVar);
                }
            }
        }
        if (i3 != 1) {
            int i5 = 4;
            if (i3 != 2) {
                int i6 = 5;
                if (i3 == 3) {
                    comparingLong = new k1(i6);
                } else if (i3 == 4) {
                    comparingLong = new k1(6);
                } else if (i3 != 5) {
                    comparingLong = new k1(7);
                } else {
                    udVar = new ud(1);
                }
            } else {
                comparingLong = new k1(i5);
            }
            Collections.sort(arrayList, comparingLong);
        }
        udVar = new ud(0);
        comparingLong = Comparator.comparingLong(udVar);
        Collections.sort(arrayList, comparingLong);
    }
}
