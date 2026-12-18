package i;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.Tracker;
import com.turbr00t.idm.R;
import idm.internet.download.manager.TorrentDetails;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class bs2 extends xq2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public ct0 f3407;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public TorrentDetails f3408;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Object f3409 = new Object();

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof TorrentDetails) {
            this.f3408 = (TorrentDetails) context;
        } else {
            ab2.m3405(context);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        View inflate = layoutInflater.inflate(R.layout.tab_torrent_trackers, viewGroup, false);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.list);
        if (m3830().f18019 != null) {
            i3 = 2;
            i2 = d43.m4567(getActivity()).f11114 ? m3830().f18019.isConnectingOrPausingOrCancelingOrQueuedOrDownloading() ? 0 : 1 : 2;
            i4 = d43.m4567(getActivity()).f11112 ? m3830().f18019.isConnectingOrPausingOrCancelingOrQueuedOrDownloading() ? 0 : 1 : 2;
            if (d43.m4567(getActivity()).f11113) {
                i3 = m3830().f18019.isConnectingOrPausingOrCancelingOrQueuedOrDownloading() ? 0 : 1;
            }
        } else {
            i2 = 0;
            i3 = 0;
            i4 = 0;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Tracker(getString(R.string.dht), i2, "", true));
        arrayList.add(new Tracker(getString(R.string.lsd), i4, "", true));
        arrayList.add(new Tracker(getString(R.string.pex), i3, "", true));
        if (m3830().f18019 != null) {
            if (m3830().f18019.getTorrent().getNewTrackers() != null) {
                String[] newTrackers = m3830().f18019.getTorrent().getNewTrackers();
                int length = newTrackers.length;
                while (true) {
                    if (i5 >= length) {
                        break;
                    }
                    String str = newTrackers[i5];
                    if (!TextUtils.isEmpty(str)) {
                        if (str.equalsIgnoreCase("REMOVE")) {
                            arrayList.clear();
                            break;
                        }
                        arrayList.add(new Tracker(str, 3, null));
                    }
                    i5++;
                }
            } else {
                Tracker[] trackersWithDefaultTrackersIfRequiredCached = m3830().f18019.getTorrent().getTrackersWithDefaultTrackersIfRequiredCached(getActivity().getApplicationContext());
                if (trackersWithDefaultTrackersIfRequiredCached != null) {
                    Collections.addAll(arrayList, trackersWithDefaultTrackersIfRequiredCached);
                }
            }
        }
        if (this.f3407 == null) {
            ct0 ct0Var = new ct0();
            ct0Var.f3845 = arrayList;
            this.f3407 = ct0Var;
        }
        getActivity();
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setItemAnimator(null);
        recyclerView.setAdapter(this.f3407);
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        this.f3408 = null;
        super.onDetach();
    }

    @Override // i.xq2
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void mo3829(DownloadInfo downloadInfo) {
        synchronized (this.f3409) {
            if (this.f3407 != null && downloadInfo != null) {
                int i2 = 0;
                int i3 = d43.m4567(getActivity()).f11114 ? downloadInfo.isConnectingOrPausingOrCancelingOrQueuedOrDownloading() ? 0 : 1 : 2;
                int i4 = d43.m4567(getActivity()).f11112 ? downloadInfo.isConnectingOrPausingOrCancelingOrQueuedOrDownloading() ? 0 : 1 : 2;
                int i5 = d43.m4567(getActivity()).f11113 ? downloadInfo.isConnectingOrPausingOrCancelingOrQueuedOrDownloading() ? 0 : 1 : 2;
                ((ArrayList) this.f3407.f3845).clear();
                ArrayList arrayList = new ArrayList();
                arrayList.add(new Tracker(getString(R.string.dht), i3, "", true));
                arrayList.add(new Tracker(getString(R.string.lsd), i4, "", true));
                arrayList.add(new Tracker(getString(R.string.pex), i5, "", true));
                if (downloadInfo.getTorrent().getNewTrackers() != null) {
                    String[] newTrackers = downloadInfo.getTorrent().getNewTrackers();
                    int length = newTrackers.length;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        }
                        String str = newTrackers[i2];
                        if (!TextUtils.isEmpty(str)) {
                            if (str.equalsIgnoreCase("REMOVE")) {
                                arrayList.clear();
                                break;
                            }
                            arrayList.add(new Tracker(str, 3, null));
                        }
                        i2++;
                    }
                } else {
                    Tracker[] trackersWithDefaultTrackersIfRequiredCached = downloadInfo.getTorrent().getTrackersWithDefaultTrackersIfRequiredCached(getActivity().getApplicationContext());
                    if (trackersWithDefaultTrackersIfRequiredCached != null) {
                        Collections.addAll(arrayList, trackersWithDefaultTrackersIfRequiredCached);
                    }
                }
                ((ArrayList) this.f3407.f3845).addAll(arrayList);
                this.f3407.notifyDataSetChanged();
            }
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final TorrentDetails m3830() {
        TorrentDetails torrentDetails = this.f3408;
        if (torrentDetails != null) {
            return torrentDetails;
        }
        if (getActivity() instanceof TorrentDetails) {
            return (TorrentDetails) getActivity();
        }
        return null;
    }
}
