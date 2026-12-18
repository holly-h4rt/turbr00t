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
public class wq2 extends xq2 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public MyTextView f15866;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public MyTextView f15867;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public MyTextView f15868;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public TorrentDetails f15869;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public MyTextView f15870;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public MyTextView f15871;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public MyTextView f15872;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public MyTextView f15873;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final Object f15874 = new Object();

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public MyTextView f15875;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public MyTextView f15876;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public MyTextView f15877;

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof TorrentDetails) {
            this.f15869 = (TorrentDetails) context;
        } else {
            ab2.m3405(context);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.tab_torrent_details, viewGroup, false);
        this.f15870 = (MyTextView) inflate.findViewById(R.id.hash);
        this.f15872 = (MyTextView) inflate.findViewById(R.id.name);
        this.f15871 = (MyTextView) inflate.findViewById(R.id.storage_path);
        this.f15866 = (MyTextView) inflate.findViewById(R.id.total_size);
        this.f15867 = (MyTextView) inflate.findViewById(R.id.number_of_files);
        this.f15868 = (MyTextView) inflate.findViewById(R.id.speed_limits);
        this.f15876 = (MyTextView) inflate.findViewById(R.id.date_added);
        this.f15877 = (MyTextView) inflate.findViewById(R.id.date_completed);
        this.f15875 = (MyTextView) inflate.findViewById(R.id.comment);
        this.f15873 = (MyTextView) inflate.findViewById(R.id.torrent_creation_date);
        this.f15875.setOnClickListener(new n2(this, 29));
        mo3829(m9827().f18019);
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        this.f15869 = null;
        super.onDetach();
    }

    @Override // i.xq2
    /* renamed from: ۦۖۨ */
    public final void mo3829(DownloadInfo downloadInfo) {
        if (downloadInfo != null) {
            synchronized (this.f15874) {
                this.f15870.setText(downloadInfo.getHash());
                this.f15872.setText(downloadInfo.getName());
                this.f15871.setText(downloadInfo.getDir());
                this.f15866.setText(d43.m4674(downloadInfo.getLength(), false));
                this.f15867.setText(downloadInfo.getTorrent().getNumberOfFilesText());
                this.f15868.setText(downloadInfo.getSpeedLimits());
                this.f15876.setText(d43.m4246(downloadInfo.getAddedOn(), false));
                if (downloadInfo.isFinished() || downloadInfo.isSeeding()) {
                    this.f15877.setText(d43.m4246(downloadInfo.getCompletedOn(), false));
                }
                this.f15875.setText(downloadInfo.getTorrent().getComment());
                this.f15873.setText(d43.m4246(downloadInfo.getTorrent().getTorrentCreationDate(), false));
            }
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final TorrentDetails m9827() {
        TorrentDetails torrentDetails = this.f15869;
        if (torrentDetails != null) {
            return torrentDetails;
        }
        if (getActivity() instanceof TorrentDetails) {
            return (TorrentDetails) getActivity();
        }
        return null;
    }
}
