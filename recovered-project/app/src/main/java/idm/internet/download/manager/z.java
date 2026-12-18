package idm.internet.download.manager;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import i.ei1;
import i.kr0;
import i.li1;
import i.mz;
import i.t80;
import idm.internet.download.manager.MainActivity;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class z extends kr0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity.a f18363;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final long[] f18364;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final long[] f18365;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f18366;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final boolean[] f18367;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(MainActivity.a aVar, FragmentActivity fragmentActivity, DownloadInfo downloadInfo) {
        super(fragmentActivity);
        this.f18363 = aVar;
        this.f18366 = downloadInfo;
        this.f18364 = new long[3];
        this.f18365 = new long[3];
        this.f18367 = new boolean[3];
    }

    @Override // i.xg0
    public final Object doInBackground() {
        long[] jArr;
        long[] jArr2;
        mz m9257 = t80.m9252().m9257();
        DownloadInfo downloadInfo = this.f18366;
        Iterator it = m9257.m7402(downloadInfo.getUUID()).iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            jArr = this.f18365;
            jArr2 = this.f18364;
            char c = 1;
            if (!hasNext) {
                break;
            }
            ThreadInfo threadInfo = (ThreadInfo) it.next();
            if (threadInfo.f1796 != 1) {
                c = 2;
            }
            jArr2[c] = jArr2[c] + threadInfo.f1788;
            jArr[c] = jArr[c] + threadInfo.f1787;
        }
        int[] iArr = {2, 1};
        for (int i2 = 0; i2 < 2; i2++) {
            int i3 = iArr[i2];
            long j = jArr2[i3];
            this.f18367[i3] = j > 0 && jArr[i3] >= j && downloadInfo.getAvTempFile(i3).m7014();
        }
        return null;
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r13) {
        int i2;
        super.onPostExecute(r13);
        MainActivity.a aVar = this.f18363;
        if (aVar.getActivity() != null) {
            View inflate = aVar.getActivity().getLayoutInflater().inflate(R.layout.dialog_av_links, (ViewGroup) null, false);
            final MaterialEditText materialEditText = (MaterialEditText) inflate.findViewById(R.id.video_link);
            final MaterialEditText materialEditText2 = (MaterialEditText) inflate.findViewById(R.id.audio_link);
            final DownloadInfo downloadInfo = this.f18366;
            if (!downloadInfo.isSecureUri()) {
                materialEditText.setText(downloadInfo.getUri());
                materialEditText2.setText(downloadInfo.getAudioUri());
            }
            int[] iArr = {2, 1};
            for (int i3 = 0; i3 < 2; i3++) {
                int i4 = iArr[i3];
                MaterialEditText materialEditText3 = i4 == 1 ? materialEditText2 : materialEditText;
                if (this.f18367[i4]) {
                    materialEditText3.setEnabled(false);
                    i2 = R.string.av_already_downloaded;
                } else if (downloadInfo.isSecureUri()) {
                    i2 = R.string.this_is_secure_url;
                }
                materialEditText3.setHelperText(aVar.getString(i2));
            }
            final int i5 = 0;
            ei1 onPositive = new ei1(aVar.getActivity()).title(aVar.getString(R.string.refresh_link) + "!").customView(inflate, true).positiveText(aVar.getString(R.string.start)).neutralText(aVar.getString(R.string.update)).negativeText(aVar.getString(R.string.action_cancel)).onPositive(new li1(this) { // from class: i.gg1

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ idm.internet.download.manager.z f6178;

                {
                    this.f6178 = this;
                }

                @Override // i.li1
                public final void onClick(mi1 mi1Var, m30 m30Var) {
                    int i6 = i5;
                    MaterialEditText materialEditText4 = materialEditText2;
                    MaterialEditText materialEditText5 = materialEditText;
                    MainActivity.a.m10804(this.f6178.f18363, downloadInfo, materialEditText5, materialEditText4, i6 == 0);
                }
            });
            final int i6 = 1;
            onPositive.onNeutral(new li1(this) { // from class: i.gg1

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ idm.internet.download.manager.z f6178;

                {
                    this.f6178 = this;
                }

                @Override // i.li1
                public final void onClick(mi1 mi1Var, m30 m30Var) {
                    int i62 = i6;
                    MaterialEditText materialEditText4 = materialEditText2;
                    MaterialEditText materialEditText5 = materialEditText;
                    MainActivity.a.m10804(this.f6178.f18363, downloadInfo, materialEditText5, materialEditText4, i62 == 0);
                }
            }).dismissListener(new n(this)).show();
        }
    }
}
