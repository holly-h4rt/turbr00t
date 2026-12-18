package i;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.Peer;
import com.turbr00t.idm.R;
import idm.internet.download.manager.MyTextView;
import idm.internet.download.manager.TorrentDetails;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class yr2 extends xq2 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final Object f16950 = new Object();

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public ct0 f16951;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public TorrentDetails f16952;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public RecyclerView f16953;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public MyTextView f16954;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static void m10213(int i2, View view) {
        if (view.getVisibility() != i2) {
            view.setVisibility(i2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == 122) {
            TorrentDetails m10214 = m10214();
            d43.m4567(getActivity()).f11127 = d43.m4566(getActivity()).m7605("idm_pref_display_peerinfo", false);
            if (d43.m4567(getActivity()).f11127) {
                this.f16954.setOnClickListener(null);
                rz0.m9059(getActivity(), null);
                if (m10214 != null) {
                    mo3829(m10214.f18019);
                }
            }
            if (m10214 != null) {
                m10214.O = true;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof TorrentDetails) {
            this.f16952 = (TorrentDetails) context;
        } else {
            ab2.m3405(context);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.tab_torrent_peers, viewGroup, false);
        this.f16953 = (RecyclerView) inflate.findViewById(R.id.list);
        MyTextView myTextView = (MyTextView) inflate.findViewById(R.id.noRecord);
        this.f16954 = myTextView;
        myTextView.setText(getString(R.string.no_peers_connected));
        this.f16954.setTextColor(d43.m4483(getActivity()));
        if (this.f16951 == null) {
            this.f16951 = (d43.m4567(getActivity()).f11127 || m10214().f18019 == null || m10214().f18019.getTorrent().getPeers() == null) ? new ct0(new ArrayList()) : new ct0(m10214().f18019.getTorrent().getPeersList());
        }
        if (d43.m4567(getActivity()).f11127) {
            int size = ((List) this.f16951.f3845).size();
            MyTextView myTextView2 = this.f16954;
            if (size == 0) {
                myTextView2.setVisibility(0);
            } else {
                myTextView2.setVisibility(8);
            }
        } else {
            this.f16954.setText(Html.fromHtml(getString(R.string.enable_peerinfo_settings, "\"<b>" + getString(R.string.torrent_settings) + "</b>\"")));
            this.f16954.setVisibility(0);
        }
        this.f16954.setOnClickListener(new nr2(this, 2));
        RecyclerView recyclerView = this.f16953;
        getActivity();
        recyclerView.setLayoutManager(new LinearLayoutManager());
        this.f16953.setItemAnimator(null);
        this.f16953.setAdapter(this.f16951);
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        this.f16952 = null;
        super.onDetach();
    }

    @Override // i.xq2
    /* renamed from: ۦۖۨ */
    public final void mo3829(DownloadInfo downloadInfo) {
        synchronized (this.f16950) {
            if (this.f16951 != null && downloadInfo != null) {
                boolean z = d43.m4567(getActivity()).f11127;
                MyTextView myTextView = this.f16954;
                if (z) {
                    myTextView.setText(getString(R.string.no_peers_connected));
                    ((List) this.f16951.f3845).clear();
                    if (downloadInfo.getTorrent().getPeers() != null) {
                        ct0 ct0Var = this.f16951;
                        Peer[] peers = downloadInfo.getTorrent().getPeers();
                        if (peers != null) {
                            Collections.addAll((List) ct0Var.f3845, peers);
                        } else {
                            ct0Var.getClass();
                        }
                    }
                    int size = ((List) this.f16951.f3845).size();
                    MyTextView myTextView2 = this.f16954;
                    if (size == 0) {
                        myTextView2.setVisibility(0);
                        m10213(8, this.f16953);
                    } else {
                        m10213(8, myTextView2);
                        m10213(0, this.f16953);
                    }
                    this.f16951.notifyDataSetChanged();
                } else {
                    m10213(0, myTextView);
                    this.f16954.setText(Html.fromHtml(getString(R.string.enable_peerinfo_settings, "\"<b>" + getString(R.string.torrent_settings) + "</b>\"")));
                    m10213(8, this.f16953);
                }
            }
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final TorrentDetails m10214() {
        TorrentDetails torrentDetails = this.f16952;
        if (torrentDetails != null) {
            return torrentDetails;
        }
        if (getActivity() instanceof TorrentDetails) {
            return (TorrentDetails) getActivity();
        }
        return null;
    }
}
