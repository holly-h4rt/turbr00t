package i;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.Torrent;
import com.aspsine.multithreaddownload.TorrentFile;
import com.aspsine.multithreaddownload.util.LongPair;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import idm.internet.download.manager.TorrentDetails;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class wr2 extends xq2 {

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public volatile int f15883;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public volatile int f15884;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public ur2 f15885;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public TorrentDetails f15886;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public ExecutorService f15887;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public DownloadInfo f15888;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final Object f15882 = new Object();

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final lr2 f15889 = new lr2();

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        super.onAttach(context);
        if (!(context instanceof TorrentDetails)) {
            ab2.m3405(context);
        } else {
            this.f15886 = (TorrentDetails) context;
            this.f15888 = m9834().f18019;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        TextView textView;
        ur2 ur2Var;
        final int i2 = 0;
        View inflate = layoutInflater.inflate(R.layout.tab_torrent_files, viewGroup, false);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.list);
        final CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.sequential_download);
        final int i3 = 1;
        checkBox.setOnClickListener(new nr2(this, 1));
        final CheckBox checkBox2 = (CheckBox) inflate.findViewById(R.id.folder_view);
        TextView textView2 = (TextView) inflate.findViewById(R.id.select_files);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.search_icon);
        MaterialEditText materialEditText = (MaterialEditText) inflate.findViewById(R.id.search);
        TextView textView3 = (TextView) inflate.findViewById(R.id.noRecords);
        ImageView imageView2 = (ImageView) inflate.findViewById(R.id.search_close);
        textView3.setTextColor(d43.m4483(getActivity()));
        imageView.setOnClickListener(new c50(this, imageView, textView2, materialEditText, imageView2));
        if (m9834().f18019 != null) {
            checkBox.setChecked(m9834().f18019.getTorrent().isSequential());
            ur2Var = this.f15885;
            if (ur2Var == null) {
                if (m9834().f18019.getTorrent().getFiles() == null) {
                    textView = textView3;
                    ur2Var = new ur2(this, new ArrayList(), materialEditText, textView, this.f15889, 0);
                } else {
                    textView = textView3;
                    boolean isChecked = checkBox2.isChecked();
                    lr2 lr2Var = this.f15889;
                    ur2Var = isChecked ? new ur2(this, m9834().f18019.getTorrent().getFilesListInitialFolderMode(lr2Var), materialEditText, textView, this.f15889, 1) : new ur2(this, m9834().f18019.getTorrent().getFilesList(lr2Var), materialEditText, textView, this.f15889, 2);
                }
                this.f15885 = ur2Var;
            } else {
                textView = textView3;
            }
        } else {
            textView = textView3;
            ur2Var = this.f15885;
            if (ur2Var == null) {
                ur2Var = new ur2(this, new ArrayList(), materialEditText, textView, this.f15889, 3);
                this.f15885 = ur2Var;
            }
        }
        ur2Var.f14843 = materialEditText;
        ur2Var.f14841 = textView;
        getActivity();
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setItemAnimator(null);
        recyclerView.setAdapter(this.f15885);
        final CheckBox checkBox3 = (CheckBox) inflate.findViewById(R.id.select_all);
        checkBox3.setOnClickListener(new View.OnClickListener(this) { // from class: i.sr2

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ wr2 f13595;

            {
                this.f13595 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FragmentActivity activity;
                int i4;
                int i5 = i2;
                wr2 wr2Var = this.f13595;
                CheckBox checkBox4 = checkBox3;
                if (i5 == 0) {
                    if (wr2Var.f15885.m9539(view.getContext(), checkBox4.isChecked())) {
                        return;
                    }
                    checkBox4.setChecked(wr2Var.f15885.f14834);
                    return;
                }
                if (i5 == 1) {
                    wr2Var.f15885.m9540(wr2Var.getActivity(), null, checkBox4.isChecked());
                    return;
                }
                if (wr2Var.m9834().f18019 != null) {
                    if (!wr2Var.m9834().f18019.isTorrentFileSelectionLocked()) {
                        if (wr2Var.m9834().f18019.isInProgressTorrent()) {
                            ur2 ur2Var2 = wr2Var.f15885;
                            if (ur2Var2.f14833) {
                                TorrentFile[] files = ur2Var2.m9538().getTorrent().getFiles();
                                if (files != null) {
                                    for (TorrentFile torrentFile : files) {
                                        if (!torrentFile.isSelected()) {
                                        }
                                    }
                                }
                                activity = wr2Var.getActivity();
                                i4 = R.string.no_file_selected;
                            } else {
                                Iterator it = ur2Var2.m9536().iterator();
                                while (it.hasNext()) {
                                    if (!((TorrentFile) it.next()).isSelected()) {
                                    }
                                }
                                activity = wr2Var.getActivity();
                                i4 = R.string.no_file_selected;
                            }
                        }
                        DownloadInfo downloadInfo = wr2Var.m9834().f18019;
                        boolean isChecked2 = checkBox4.isChecked();
                        downloadInfo.getTorrent().setKeepUserFileSettings(true);
                        new vr2(wr2Var, wr2Var.getActivity(), downloadInfo, isChecked2, wr2Var.requireContext().getApplicationContext(), downloadInfo.getTorrent().getFileSettingsRevision()).execute();
                        return;
                    }
                    activity = wr2Var.getActivity();
                    i4 = R.string.err_pause_torrent;
                    d43.m4315(activity, wr2Var.getString(i4), 1);
                }
            }
        });
        checkBox2.setOnClickListener(new View.OnClickListener(this) { // from class: i.sr2

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ wr2 f13595;

            {
                this.f13595 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FragmentActivity activity;
                int i4;
                int i5 = i3;
                wr2 wr2Var = this.f13595;
                CheckBox checkBox4 = checkBox2;
                if (i5 == 0) {
                    if (wr2Var.f15885.m9539(view.getContext(), checkBox4.isChecked())) {
                        return;
                    }
                    checkBox4.setChecked(wr2Var.f15885.f14834);
                    return;
                }
                if (i5 == 1) {
                    wr2Var.f15885.m9540(wr2Var.getActivity(), null, checkBox4.isChecked());
                    return;
                }
                if (wr2Var.m9834().f18019 != null) {
                    if (!wr2Var.m9834().f18019.isTorrentFileSelectionLocked()) {
                        if (wr2Var.m9834().f18019.isInProgressTorrent()) {
                            ur2 ur2Var2 = wr2Var.f15885;
                            if (ur2Var2.f14833) {
                                TorrentFile[] files = ur2Var2.m9538().getTorrent().getFiles();
                                if (files != null) {
                                    for (TorrentFile torrentFile : files) {
                                        if (!torrentFile.isSelected()) {
                                        }
                                    }
                                }
                                activity = wr2Var.getActivity();
                                i4 = R.string.no_file_selected;
                            } else {
                                Iterator it = ur2Var2.m9536().iterator();
                                while (it.hasNext()) {
                                    if (!((TorrentFile) it.next()).isSelected()) {
                                    }
                                }
                                activity = wr2Var.getActivity();
                                i4 = R.string.no_file_selected;
                            }
                        }
                        DownloadInfo downloadInfo = wr2Var.m9834().f18019;
                        boolean isChecked2 = checkBox4.isChecked();
                        downloadInfo.getTorrent().setKeepUserFileSettings(true);
                        new vr2(wr2Var, wr2Var.getActivity(), downloadInfo, isChecked2, wr2Var.requireContext().getApplicationContext(), downloadInfo.getTorrent().getFileSettingsRevision()).execute();
                        return;
                    }
                    activity = wr2Var.getActivity();
                    i4 = R.string.err_pause_torrent;
                    d43.m4315(activity, wr2Var.getString(i4), 1);
                }
            }
        });
        if (d43.m4567(getActivity()).f11296) {
            checkBox2.setChecked(true);
            this.f15885.m9540(getActivity(), null, checkBox2.isChecked());
        }
        inflate.findViewById(R.id.reset).setOnClickListener(new k4(this, checkBox, checkBox2, 22));
        final int i4 = 2;
        inflate.findViewById(R.id.apply).setOnClickListener(new View.OnClickListener(this) { // from class: i.sr2

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ wr2 f13595;

            {
                this.f13595 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FragmentActivity activity;
                int i42;
                int i5 = i4;
                wr2 wr2Var = this.f13595;
                CheckBox checkBox4 = checkBox;
                if (i5 == 0) {
                    if (wr2Var.f15885.m9539(view.getContext(), checkBox4.isChecked())) {
                        return;
                    }
                    checkBox4.setChecked(wr2Var.f15885.f14834);
                    return;
                }
                if (i5 == 1) {
                    wr2Var.f15885.m9540(wr2Var.getActivity(), null, checkBox4.isChecked());
                    return;
                }
                if (wr2Var.m9834().f18019 != null) {
                    if (!wr2Var.m9834().f18019.isTorrentFileSelectionLocked()) {
                        if (wr2Var.m9834().f18019.isInProgressTorrent()) {
                            ur2 ur2Var2 = wr2Var.f15885;
                            if (ur2Var2.f14833) {
                                TorrentFile[] files = ur2Var2.m9538().getTorrent().getFiles();
                                if (files != null) {
                                    for (TorrentFile torrentFile : files) {
                                        if (!torrentFile.isSelected()) {
                                        }
                                    }
                                }
                                activity = wr2Var.getActivity();
                                i42 = R.string.no_file_selected;
                            } else {
                                Iterator it = ur2Var2.m9536().iterator();
                                while (it.hasNext()) {
                                    if (!((TorrentFile) it.next()).isSelected()) {
                                    }
                                }
                                activity = wr2Var.getActivity();
                                i42 = R.string.no_file_selected;
                            }
                        }
                        DownloadInfo downloadInfo = wr2Var.m9834().f18019;
                        boolean isChecked2 = checkBox4.isChecked();
                        downloadInfo.getTorrent().setKeepUserFileSettings(true);
                        new vr2(wr2Var, wr2Var.getActivity(), downloadInfo, isChecked2, wr2Var.requireContext().getApplicationContext(), downloadInfo.getTorrent().getFileSettingsRevision()).execute();
                        return;
                    }
                    activity = wr2Var.getActivity();
                    i42 = R.string.err_pause_torrent;
                    d43.m4315(activity, wr2Var.getString(i42), 1);
                }
            }
        });
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        try {
            ExecutorService executorService = this.f15887;
            if (executorService != null) {
                executorService.shutdownNow();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        this.f15886 = null;
        super.onDetach();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m9831(DownloadInfo downloadInfo) {
        ur2 ur2Var;
        List<TorrentFile> filesList;
        final boolean z;
        final List<TorrentFile> list;
        final int i2 = this.f15884;
        if (downloadInfo.getTorrent().getFiles() == null || (ur2Var = this.f15885) == null) {
            return;
        }
        try {
            boolean z2 = true;
            if (ur2Var.f14833) {
                if (ur2Var.m9536().size() > 0 && downloadInfo.getTorrent().hasFolderCache()) {
                    List<TorrentFile> m9536 = this.f15885.m9536();
                    for (TorrentFile torrentFile : m9536) {
                        LongPair cachedFileData = downloadInfo.getTorrent().getCachedFileData(this.f15885.f14832, torrentFile.getName());
                        if (cachedFileData != null) {
                            long j = cachedFileData.f1805;
                            if (j > 0) {
                                torrentFile.setDownloaded(j);
                            }
                        }
                    }
                    int i3 = m9834().f18033;
                    boolean z3 = i3 == this.f15883;
                    filesList = m9832(i3, m9536);
                    z = z3;
                    if (filesList == null) {
                        p7.m8078().m8117(new Runnable(this) { // from class: i.tr2

                            /* renamed from: ۦۖۙ, reason: contains not printable characters */
                            public final /* synthetic */ wr2 f14232;

                            {
                                this.f14232 = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                int i4 = r3;
                                wr2 wr2Var = this.f14232;
                                int i5 = i2;
                                if (i4 != 0) {
                                    if (i5 != wr2Var.f15884 || wr2Var.getView() == null) {
                                        return;
                                    }
                                } else if (i5 != wr2Var.f15884 || wr2Var.getView() == null) {
                                    return;
                                }
                                wr2Var.f15885.m9541();
                            }
                        });
                        z = z3;
                    }
                    list = filesList;
                    if (list == null) {
                        final DownloadInfo downloadInfo2 = z != 0 ? m9834().f18019 : null;
                        p7.m8078().m8117(new Runnable() { // from class: i.rr2
                            @Override // java.lang.Runnable
                            public final void run() {
                                wr2 wr2Var = wr2.this;
                                int i4 = i2;
                                boolean z4 = z;
                                DownloadInfo downloadInfo3 = downloadInfo2;
                                List list2 = list;
                                if (i4 != wr2Var.f15884 || wr2Var.getView() == null) {
                                    return;
                                }
                                if (z4 && downloadInfo3.getTorrent().isKeepUserFileSettings()) {
                                    wr2Var.f15885.m9541();
                                    return;
                                }
                                wr2Var.f15885.m9543();
                                wr2Var.f15885.m9542();
                                wr2Var.f15885.addAll(list2);
                                wr2Var.f15885.m9537();
                            }
                        });
                        return;
                    }
                    return;
                }
                filesList = downloadInfo.getTorrent().getFilesListForPath("", this.f15889);
            } else if (ur2Var.m9536().size() == downloadInfo.getTorrent().getFiles().length) {
                List<TorrentFile> m95362 = this.f15885.m9536();
                for (TorrentFile torrentFile2 : m95362) {
                    TorrentFile fileUsingMap = downloadInfo.getTorrent().getFileUsingMap(torrentFile2.getFullpath());
                    if (fileUsingMap != null && fileUsingMap.getDownloaded() > 0) {
                        torrentFile2.setDownloaded(fileUsingMap.getDownloaded());
                    }
                }
                int i4 = m9834().f18033;
                r6 = i4 == this.f15883 ? 1 : 0;
                filesList = m9832(i4, m95362);
                if (filesList == null) {
                    p7 m8078 = p7.m8078();
                    final boolean z4 = z2 ? 1 : 0;
                    m8078.m8117(new Runnable(this) { // from class: i.tr2

                        /* renamed from: ۦۖۙ, reason: contains not printable characters */
                        public final /* synthetic */ wr2 f14232;

                        {
                            this.f14232 = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i42 = z4;
                            wr2 wr2Var = this.f14232;
                            int i5 = i2;
                            if (i42 != 0) {
                                if (i5 != wr2Var.f15884 || wr2Var.getView() == null) {
                                    return;
                                }
                            } else if (i5 != wr2Var.f15884 || wr2Var.getView() == null) {
                                return;
                            }
                            wr2Var.f15885.m9541();
                        }
                    });
                }
            } else {
                filesList = downloadInfo.getTorrent().getFilesList(this.f15889);
            }
            z = r6;
            list = filesList;
            if (list == null) {
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final ArrayList m9832(int i2, List list) {
        try {
            if (i2 != this.f15883 || !m9834().f18019.getTorrent().isKeepUserFileSettings()) {
                this.f15883 = i2;
                lr2 lr2Var = this.f15889;
                boolean z = lr2Var.f9100;
                if (!z) {
                    z = i2 != R.id.default_sort;
                    lr2Var.f9100 = z;
                }
                lr2Var.f9099 = i2;
                if (z) {
                    ArrayList arrayList = new ArrayList(list);
                    Collections.sort(arrayList, this.f15889);
                    if (!arrayList.equals(list)) {
                        return arrayList;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m9833(DownloadInfo downloadInfo) {
        this.f15884++;
        View view = getView();
        if (view == null || this.f15885 == null) {
            return;
        }
        ((CheckBox) view.findViewById(R.id.sequential_download)).setChecked(downloadInfo.getTorrent().isSequential());
        String obj = ((MaterialEditText) view.findViewById(R.id.search)).getText().toString();
        boolean z = this.f15885.f14833;
        Torrent torrent = downloadInfo.getTorrent();
        List<TorrentFile> filesListForPath = z ? torrent.getFilesListForPath(this.f15885.f14832, this.f15889) : torrent.getFilesList(this.f15889);
        this.f15885.m9543();
        this.f15885.addAll(filesListForPath);
        this.f15885.m9544(obj);
    }

    @Override // i.xq2
    /* renamed from: ۦۖۨ */
    public final void mo3829(DownloadInfo downloadInfo) {
        synchronized (this.f15882) {
            if (this.f15885 != null && downloadInfo != null) {
                if (p7.m8078().m8103()) {
                    ExecutorService executorService = this.f15887;
                    if (executorService == null) {
                        executorService = Executors.newSingleThreadExecutor();
                        this.f15887 = executorService;
                    }
                    executorService.execute(new bt1(17, this, downloadInfo));
                } else {
                    m9831(downloadInfo);
                }
            }
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final TorrentDetails m9834() {
        TorrentDetails torrentDetails = this.f15886;
        if (torrentDetails != null) {
            return torrentDetails;
        }
        if (getActivity() instanceof TorrentDetails) {
            return (TorrentDetails) getActivity();
        }
        return null;
    }
}
