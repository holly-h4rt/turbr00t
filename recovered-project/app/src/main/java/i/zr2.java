package i;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.MyTextView;
import idm.internet.download.manager.TorrentDetails;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class zr2 extends xq2 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public MyTextView f17447;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public MyTextView f17448;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public MyTextView f17449;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public TorrentDetails f17450;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public MyTextView f17451;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public MyTextView f17452;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public MyTextView f17453;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public MyTextView f17454;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public MyTextView f17455;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public MyTextView f17456;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public MyTextView f17457;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final Object f17458 = new Object();

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public MyTextView f17459;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public MyTextView f17460;

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof TorrentDetails) {
            this.f17450 = (TorrentDetails) context;
        } else {
            ab2.m3405(context);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.tab_torrent_status, viewGroup, false);
        this.f17451 = (MyTextView) inflate.findViewById(R.id.status);
        this.f17453 = (MyTextView) inflate.findViewById(R.id.speed);
        this.f17452 = (MyTextView) inflate.findViewById(R.id.downloaded);
        this.f17447 = (MyTextView) inflate.findViewById(R.id.uploaded);
        this.f17448 = (MyTextView) inflate.findViewById(R.id.eta);
        this.f17449 = (MyTextView) inflate.findViewById(R.id.leechers);
        this.f17459 = (MyTextView) inflate.findViewById(R.id.seeders);
        this.f17460 = (MyTextView) inflate.findViewById(R.id.share_ratio);
        this.f17456 = (MyTextView) inflate.findViewById(R.id.active_time);
        this.f17454 = (MyTextView) inflate.findViewById(R.id.seeding_time);
        this.f17455 = (MyTextView) inflate.findViewById(R.id.availability);
        this.f17457 = (MyTextView) inflate.findViewById(R.id.pieces);
        TorrentDetails torrentDetails = this.f17450;
        if (torrentDetails == null) {
            torrentDetails = getActivity() instanceof TorrentDetails ? (TorrentDetails) getActivity() : null;
        }
        mo3829(torrentDetails.f18019);
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        this.f17450 = null;
        super.onDetach();
    }

    @Override // i.xq2
    /* renamed from: ۦۖۨ */
    public final void mo3829(DownloadInfo downloadInfo) {
        synchronized (this.f17458) {
            if (downloadInfo != null) {
                this.f17451.setText(downloadInfo.getStatusText(getActivity(), false, true));
                this.f17453.setText(downloadInfo.isDownloadingOrSeeding() ? downloadInfo.getSpeedText() : "");
                this.f17452.setText(downloadInfo.getTorrentDownloadedInfo());
                this.f17447.setText(d43.m4674(downloadInfo.getTorrent().getUploaded(), false));
                this.f17448.setText(d43.m4252(downloadInfo.getTorrent().getEta(), false, false));
                this.f17449.setText(downloadInfo.getTorrent().getConnectedLeechers() + " (" + downloadInfo.getTorrent().getLeechers() + ")");
                this.f17459.setText(downloadInfo.getTorrent().getConnectedSeeders() + " (" + downloadInfo.getTorrent().getSeeders() + ")");
                this.f17460.setText(String.format("%.2f", Double.valueOf(downloadInfo.getTorrent().getShareRatio())));
                this.f17456.setText(d43.m4252((double) downloadInfo.getTorrent().getActiveTime(), false, false));
                this.f17454.setText(d43.m4252((double) downloadInfo.getTorrent().getSeedingTime(), false, false));
                this.f17455.setText(String.format("%.4f", Double.valueOf(downloadInfo.getAvailability())));
                this.f17457.setText(downloadInfo.getTorrent().getPieceInfo());
            }
        }
    }
}
