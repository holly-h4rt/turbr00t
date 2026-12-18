package acr.browser.lightning.view;

import acr.browser.lightning.view.IDMDownloadListener;
import acr.browser.lightning.view.JSInterface;
import acr.browser.lightning.view.ServiceWorkerDownloadBridge;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.content.ContextCompat;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.Torrent;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.aspsine.multithreaddownload.util.Resume;
import com.dropbox.core.util.IOUtil;
import com.frostwire.jlibtorrent.AnnounceEntry;
import com.frostwire.jlibtorrent.TorrentInfo;
import com.frostwire.jlibtorrent.swig.add_torrent_params;
import com.frostwire.jlibtorrent.swig.error_code;
import com.rengwuxian.materialedittext.EImageView;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import i.a52;
import i.ae0;
import i.ai;
import i.ax0;
import i.ay2;
import i.bb1;
import i.bq;
import i.c01;
import i.ce0;
import i.d43;
import i.ei1;
import i.f30;
import i.gx0;
import i.jw0;
import i.k4;
import i.kr0;
import i.li1;
import i.lx0;
import i.m30;
import i.mi1;
import i.mj;
import i.mz;
import i.n9;
import i.nj;
import i.nk;
import i.oi;
import i.om2;
import i.ou;
import i.ox0;
import i.p7;
import i.re;
import i.rz0;
import i.t80;
import i.vb1;
import i.vw0;
import i.w52;
import i.xd;
import i.xg0;
import i.xh1;
import i.z40;
import i.z41;
import i.z80;
import i.zi2;
import i.zw0;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.FolderPicker;
import idm.internet.download.manager.MediaScannerService;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BooleanSupplier;
import java.util.function.IntConsumer;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;
import org.json.JSONObject;
import org.json.JSONTokener;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class IDMDownloadListener implements DownloadListener {
    private static final int BLOB_METADATA_EXTENSION_MAX_CHARS = 64;
    private static final int BLOB_METADATA_FILENAME_MAX_CHARS = 1024;
    private static final int BLOB_METADATA_MIME_TYPE_MAX_CHARS = 256;
    private static final long BLOB_METADATA_TIMEOUT_MILLIS = 3000;
    private static final String DATA_URI_FILENAME_URL = "https://apps2sd.info/%s";
    private final ou listener = new ou() { // from class: acr.browser.lightning.view.IDMDownloadListener.1
        public AnonymousClass1() {
        }

        @Override // i.ou
        public void fetched(String str, String str2, String str3, vb1 vb1Var, String str4, int i2, int i3, String str5) {
            if (vb1Var != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(vb1Var);
                IDMDownloadListener.this.mWClient.onResponse(IDMDownloadListener.this.mLightningView.getId(), str3, 103, "Connected", str, vb1Var.f15132, str2, vb1Var.f15133, vb1Var.f15138, vb1Var.f15136, true, str3, "", arrayList, str4, false, null, -1, i2, i3, str5, true, null, null);
            }
        }

        @Override // i.ou
        public void resourcesNotFetched(Set<String> set, boolean z) {
            IDMDownloadListener.this.mWClient.onResourcesNotFetched(IDMDownloadListener.this.mLightningView.getId(), set, z);
        }

        @Override // i.ou
        public /* bridge */ /* synthetic */ boolean retainFailedM3u8ForSubstitution() {
            return false;
        }
    };
    private final LightningView mLightningView;
    private final WClient mWClient;

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.IDMDownloadListener$1 */
    /* loaded from: classes.dex */
    public class AnonymousClass1 implements ou {
        public AnonymousClass1() {
        }

        @Override // i.ou
        public void fetched(String str, String str2, String str3, vb1 vb1Var, String str4, int i2, int i3, String str5) {
            if (vb1Var != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(vb1Var);
                IDMDownloadListener.this.mWClient.onResponse(IDMDownloadListener.this.mLightningView.getId(), str3, 103, "Connected", str, vb1Var.f15132, str2, vb1Var.f15133, vb1Var.f15138, vb1Var.f15136, true, str3, "", arrayList, str4, false, null, -1, i2, i3, str5, true, null, null);
            }
        }

        @Override // i.ou
        public void resourcesNotFetched(Set<String> set, boolean z) {
            IDMDownloadListener.this.mWClient.onResourcesNotFetched(IDMDownloadListener.this.mLightningView.getId(), set, z);
        }

        @Override // i.ou
        public /* bridge */ /* synthetic */ boolean retainFailedM3u8ForSubstitution() {
            return false;
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.IDMDownloadListener$10 */
    /* loaded from: classes.dex */
    public class AnonymousClass10 implements li1 {
        final /* synthetic */ CheckBox val$cbAdvanceDownload;
        final /* synthetic */ CheckBox val$cbDisableFileMove;
        final /* synthetic */ DownloadInfo val$downloadInfo;
        final /* synthetic */ boolean val$existing;
        final /* synthetic */ FileNameView val$file_name_layout;
        final /* synthetic */ MaterialEditText val$link;
        final /* synthetic */ MaterialEditText val$location;
        final /* synthetic */ mi1 val$mainDialog;
        final /* synthetic */ CheckBox val$proxy;
        final /* synthetic */ CheckBox val$retry;
        final /* synthetic */ CheckBox val$sequential;
        final /* synthetic */ SeekBar val$speed;
        final /* synthetic */ CheckBox val$systemDownloadManager;
        final /* synthetic */ SeekBar val$threadNum;
        final /* synthetic */ SeekBar val$upSpeed;
        final /* synthetic */ CheckBox val$wifi;

        /* compiled from: RBMods */
        /* renamed from: acr.browser.lightning.view.IDMDownloadListener$10$1 */
        /* loaded from: classes.dex */
        public class AnonymousClass1 extends kr0 {
            private zi2 existingDownload;
            private DownloadInfo existingTorrentDownloadInfo;
            private boolean fileExists;
            private boolean fileExistsInStorage;
            private boolean locationNotExists;
            private boolean locationNotWritable;
            private boolean urlExists;
            final /* synthetic */ mi1 val$dialog;
            final /* synthetic */ String val$linkStr;
            final /* synthetic */ String val$loc;
            final /* synthetic */ DownloadInfo val$mDownloadInfo;

            /* compiled from: RBMods */
            /* renamed from: acr.browser.lightning.view.IDMDownloadListener$10$1$1 */
            /* loaded from: classes.dex */
            public class C00141 extends kr0 {
                final /* synthetic */ DownloadInfo val$downloadInfo;
                final /* synthetic */ mi1 val$mainDialog;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00141(Activity activity, DownloadInfo downloadInfo, mi1 mi1Var) {
                    super(activity);
                    r3 = downloadInfo;
                    r4 = mi1Var;
                }

                @Override // i.xg0
                public Void doInBackground() {
                    boolean z;
                    ArrayList arrayList = new ArrayList();
                    if (AnonymousClass1.this.existingTorrentDownloadInfo.getTorrent().getNewTrackers() != null) {
                        Collections.addAll(arrayList, AnonymousClass1.this.existingTorrentDownloadInfo.getTorrent().getNewTrackers());
                    }
                    String[] newTrackers = r3.isTorrent() ? r3.getTorrent().getNewTrackers() : null;
                    if (newTrackers == null || newTrackers.length == 0) {
                        newTrackers = r3.getTempTrackers();
                    }
                    if (newTrackers != null) {
                        z = false;
                        for (String str : newTrackers) {
                            if (!d43.m4749(str) && !str.equalsIgnoreCase("REMOVE") && !str.equalsIgnoreCase("ADD") && !arrayList.contains(str)) {
                                arrayList.add(str);
                                z = true;
                            }
                        }
                    } else {
                        z = false;
                    }
                    if (z) {
                        AnonymousClass1.this.existingTorrentDownloadInfo.getTorrent().setNewTrackers((String[]) arrayList.toArray(new String[0]));
                    }
                    try {
                        t80.m9252().m9258(r3.getUUID());
                    } catch (Throwable unused) {
                    }
                    t80.m9252().m9257().m7419(AnonymousClass1.this.existingTorrentDownloadInfo);
                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                    IDMDownloadListener.this.sendBroadCast(anonymousClass1.existingTorrentDownloadInfo);
                    return null;
                }

                @Override // i.kr0, i.xg0
                public void onPostExecute(Void r4) {
                    super.onPostExecute(r4);
                    if (!f30.m5275(IDMDownloadListener.this).f11030) {
                        d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.trackers_added_x, AnonymousClass1.this.existingTorrentDownloadInfo.getName()), 1);
                    }
                    r4.dismiss();
                    if (f30.m5275(IDMDownloadListener.this).f11147) {
                        IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                    }
                }
            }

            /* compiled from: RBMods */
            /* renamed from: acr.browser.lightning.view.IDMDownloadListener$10$1$2 */
            /* loaded from: classes.dex */
            public class AnonymousClass2 extends kr0 {
                public AnonymousClass2(Activity activity) {
                    super(activity);
                }

                @Override // i.xg0
                public Void doInBackground() {
                    try {
                        t80.m9252().m9258(AnonymousClass10.this.val$downloadInfo.getUUID());
                    } catch (Throwable unused) {
                    }
                    t80.m9252().m9257().m7419(AnonymousClass10.this.val$downloadInfo);
                    AnonymousClass10 anonymousClass10 = AnonymousClass10.this;
                    IDMDownloadListener.this.sendBroadCast(anonymousClass10.val$downloadInfo);
                    return null;
                }

                @Override // i.kr0, i.xg0
                public void onPostExecute(Void r4) {
                    super.onPostExecute(r4);
                    if (!f30.m5275(IDMDownloadListener.this).f11030) {
                        d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.added_file, AnonymousClass10.this.val$downloadInfo.getName()), 1);
                    }
                    AnonymousClass1.this.val$dialog.dismiss();
                    if (f30.m5275(IDMDownloadListener.this).f11147) {
                        IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                    }
                }
            }

            /* compiled from: RBMods */
            /* renamed from: acr.browser.lightning.view.IDMDownloadListener$10$1$3 */
            /* loaded from: classes.dex */
            public class AnonymousClass3 extends kr0 {
                final /* synthetic */ Dialog val$arg;
                final /* synthetic */ DownloadInfo val$downloadInfo;
                final /* synthetic */ mi1 val$mainDialog;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(Activity activity, DownloadInfo downloadInfo, Dialog dialog, mi1 mi1Var) {
                    super(activity);
                    r3 = downloadInfo;
                    r4 = dialog;
                    r5 = mi1Var;
                }

                @Override // i.xg0
                public Void doInBackground() {
                    DownloadInfo downloadInfo = r3;
                    IDMDownloadListener.this.mLightningView.getAppActivity();
                    downloadInfo.setName(d43.m4506(r3, true));
                    try {
                        t80.m9252().m9258(r3.getUUID());
                    } catch (Throwable unused) {
                    }
                    t80.m9252().m9257().m7419(r3);
                    return null;
                }

                @Override // i.kr0, i.xg0
                public void onPostExecute(Void r4) {
                    super.onPostExecute(r4);
                    IDMDownloadListener.this.sendBroadCast(r3);
                    if (!f30.m5275(IDMDownloadListener.this).f11030) {
                        d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.added_file, r3.getName()), 1);
                    }
                    Dialog dialog = r4;
                    if (dialog != null) {
                        dialog.dismiss();
                    }
                    r5.dismiss();
                    if (f30.m5275(IDMDownloadListener.this).f11147) {
                        IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                    }
                }
            }

            /* compiled from: RBMods */
            /* renamed from: acr.browser.lightning.view.IDMDownloadListener$10$1$4 */
            /* loaded from: classes.dex */
            public class AnonymousClass4 implements li1 {
                final /* synthetic */ n9 val$autoRenameRunnable;
                final /* synthetic */ String[] val$options;

                /* compiled from: RBMods */
                /* renamed from: acr.browser.lightning.view.IDMDownloadListener$10$1$4$1 */
                /* loaded from: classes.dex */
                public class C00151 extends kr0 {
                    final /* synthetic */ mi1 val$dialog;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C00151(Activity activity, mi1 mi1Var) {
                        super(activity);
                        r3 = mi1Var;
                    }

                    @Override // i.xg0
                    public Void doInBackground() {
                        if (r3.m7286() == 2) {
                            t80.m9252().m9257().m7369(AnonymousClass10.this.val$downloadInfo.getDir(), AnonymousClass10.this.val$downloadInfo.getName());
                        }
                        if (r3.m7286() == 2 || d43.m4520(AnonymousClass10.this.val$downloadInfo)) {
                            d43.m4405(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass10.this.val$downloadInfo, true);
                        }
                        try {
                            t80.m9252().m9258(AnonymousClass10.this.val$downloadInfo.getUUID());
                        } catch (Throwable unused) {
                        }
                        t80.m9252().m9257().m7419(AnonymousClass10.this.val$downloadInfo);
                        return null;
                    }

                    @Override // i.kr0, i.xg0
                    public void onPostExecute(Void r4) {
                        super.onPostExecute(r4);
                        AnonymousClass10 anonymousClass10 = AnonymousClass10.this;
                        IDMDownloadListener.this.sendBroadCast(anonymousClass10.val$downloadInfo);
                        if (!f30.m5275(IDMDownloadListener.this).f11030) {
                            d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.added_file, AnonymousClass10.this.val$downloadInfo.getName()), 1);
                        }
                        r3.dismiss();
                        AnonymousClass10.this.val$mainDialog.dismiss();
                        if (f30.m5275(IDMDownloadListener.this).f11147) {
                            IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                        }
                    }
                }

                /* compiled from: RBMods */
                /* renamed from: acr.browser.lightning.view.IDMDownloadListener$10$1$4$2 */
                /* loaded from: classes.dex */
                public class AnonymousClass2 extends kr0 {
                    final /* synthetic */ mi1 val$dialog;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass2(Activity activity, mi1 mi1Var) {
                        super(activity);
                        r3 = mi1Var;
                    }

                    @Override // i.xg0
                    public Void doInBackground() {
                        t80.m9252().m9257().m7447(AnonymousClass1.this.existingDownload.f17336, AnonymousClass10.this.val$downloadInfo, null);
                        return null;
                    }

                    @Override // i.kr0, i.xg0
                    public void onPostExecute(Void r4) {
                        super.onPostExecute(r4);
                        AnonymousClass10 anonymousClass10 = AnonymousClass10.this;
                        IDMDownloadListener.this.sendBroadCast(anonymousClass10.val$downloadInfo);
                        if (!f30.m5275(IDMDownloadListener.this).f11030) {
                            d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.added_file, AnonymousClass10.this.val$downloadInfo.getName()), 1);
                        }
                        r3.dismiss();
                        AnonymousClass10.this.val$mainDialog.dismiss();
                        if (f30.m5275(IDMDownloadListener.this).f11147) {
                            IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                        }
                    }
                }

                public AnonymousClass4(n9 n9Var, String[] strArr) {
                    r2 = n9Var;
                    r3 = strArr;
                }

                @Override // i.li1
                public void onClick(mi1 mi1Var, m30 m30Var) {
                    xg0 c00151;
                    if (mi1Var.m7286() == 0) {
                        r2.mo1159(mi1Var);
                        return;
                    }
                    if (mi1Var.m7286() == 1 || mi1Var.m7286() == 2) {
                        c00151 = new kr0(IDMDownloadListener.this.mLightningView.getAppActivity()) { // from class: acr.browser.lightning.view.IDMDownloadListener.10.1.4.1
                            final /* synthetic */ mi1 val$dialog;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public C00151(Activity activity, mi1 mi1Var2) {
                                super(activity);
                                r3 = mi1Var2;
                            }

                            @Override // i.xg0
                            public Void doInBackground() {
                                if (r3.m7286() == 2) {
                                    t80.m9252().m9257().m7369(AnonymousClass10.this.val$downloadInfo.getDir(), AnonymousClass10.this.val$downloadInfo.getName());
                                }
                                if (r3.m7286() == 2 || d43.m4520(AnonymousClass10.this.val$downloadInfo)) {
                                    d43.m4405(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass10.this.val$downloadInfo, true);
                                }
                                try {
                                    t80.m9252().m9258(AnonymousClass10.this.val$downloadInfo.getUUID());
                                } catch (Throwable unused) {
                                }
                                t80.m9252().m9257().m7419(AnonymousClass10.this.val$downloadInfo);
                                return null;
                            }

                            @Override // i.kr0, i.xg0
                            public void onPostExecute(Void r4) {
                                super.onPostExecute(r4);
                                AnonymousClass10 anonymousClass10 = AnonymousClass10.this;
                                IDMDownloadListener.this.sendBroadCast(anonymousClass10.val$downloadInfo);
                                if (!f30.m5275(IDMDownloadListener.this).f11030) {
                                    d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.added_file, AnonymousClass10.this.val$downloadInfo.getName()), 1);
                                }
                                r3.dismiss();
                                AnonymousClass10.this.val$mainDialog.dismiss();
                                if (f30.m5275(IDMDownloadListener.this).f11147) {
                                    IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                                }
                            }
                        };
                    } else {
                        if (r3.length <= 4 || mi1Var2.m7286() != 3) {
                            mi1Var2.dismiss();
                            AnonymousClass10.this.val$mainDialog.dismiss();
                            if (f30.m5275(IDMDownloadListener.this).f11147) {
                                IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                                return;
                            }
                            return;
                        }
                        c00151 = new kr0(IDMDownloadListener.this.mLightningView.getAppActivity()) { // from class: acr.browser.lightning.view.IDMDownloadListener.10.1.4.2
                            final /* synthetic */ mi1 val$dialog;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass2(Activity activity, mi1 mi1Var2) {
                                super(activity);
                                r3 = mi1Var2;
                            }

                            @Override // i.xg0
                            public Void doInBackground() {
                                t80.m9252().m9257().m7447(AnonymousClass1.this.existingDownload.f17336, AnonymousClass10.this.val$downloadInfo, null);
                                return null;
                            }

                            @Override // i.kr0, i.xg0
                            public void onPostExecute(Void r4) {
                                super.onPostExecute(r4);
                                AnonymousClass10 anonymousClass10 = AnonymousClass10.this;
                                IDMDownloadListener.this.sendBroadCast(anonymousClass10.val$downloadInfo);
                                if (!f30.m5275(IDMDownloadListener.this).f11030) {
                                    d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.added_file, AnonymousClass10.this.val$downloadInfo.getName()), 1);
                                }
                                r3.dismiss();
                                AnonymousClass10.this.val$mainDialog.dismiss();
                                if (f30.m5275(IDMDownloadListener.this).f11147) {
                                    IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                                }
                            }
                        };
                    }
                    c00151.execute();
                }
            }

            /* compiled from: RBMods */
            /* renamed from: acr.browser.lightning.view.IDMDownloadListener$10$1$5 */
            /* loaded from: classes.dex */
            public class AnonymousClass5 extends kr0 {
                final /* synthetic */ mi1 val$dialog12;
                final /* synthetic */ DownloadInfo val$downloadInfo;
                final /* synthetic */ mi1 val$mainDialog;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass5(Activity activity, DownloadInfo downloadInfo, mi1 mi1Var, mi1 mi1Var2) {
                    super(activity);
                    r3 = downloadInfo;
                    r4 = mi1Var;
                    r5 = mi1Var2;
                }

                @Override // i.xg0
                public Void doInBackground() {
                    DownloadInfo downloadInfo = r3;
                    IDMDownloadListener.this.mLightningView.getAppActivity();
                    downloadInfo.setName(d43.m4506(r3, true));
                    try {
                        t80.m9252().m9258(r3.getUUID());
                    } catch (Throwable unused) {
                    }
                    t80.m9252().m9257().m7419(r3);
                    return null;
                }

                @Override // i.kr0, i.xg0
                public void onPostExecute(Void r4) {
                    super.onPostExecute(r4);
                    IDMDownloadListener.this.sendBroadCast(r3);
                    if (!f30.m5275(IDMDownloadListener.this).f11030) {
                        d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.added_file, r3.getName()), 1);
                    }
                    r4.dismiss();
                    r5.dismiss();
                    if (f30.m5275(IDMDownloadListener.this).f11147) {
                        IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                    }
                }
            }

            /* compiled from: RBMods */
            /* renamed from: acr.browser.lightning.view.IDMDownloadListener$10$1$6 */
            /* loaded from: classes.dex */
            public class AnonymousClass6 extends kr0 {
                final /* synthetic */ mi1 val$dialog12;
                final /* synthetic */ DownloadInfo val$downloadInfo;
                final /* synthetic */ mi1 val$mainDialog;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass6(Activity activity, DownloadInfo downloadInfo, mi1 mi1Var, mi1 mi1Var2) {
                    super(activity);
                    r3 = downloadInfo;
                    r4 = mi1Var;
                    r5 = mi1Var2;
                }

                @Override // i.xg0
                public Void doInBackground() {
                    t80.m9252().m9257().m7447(AnonymousClass1.this.existingDownload.f17336, r3, null);
                    return null;
                }

                @Override // i.kr0, i.xg0
                public void onPostExecute(Void r4) {
                    super.onPostExecute(r4);
                    IDMDownloadListener.this.sendBroadCast(r3);
                    if (!f30.m5275(IDMDownloadListener.this).f11030) {
                        d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.added_file, r3.getName()), 1);
                    }
                    r4.dismiss();
                    r5.dismiss();
                    if (f30.m5275(IDMDownloadListener.this).f11147) {
                        IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                    }
                }
            }

            /* compiled from: RBMods */
            /* renamed from: acr.browser.lightning.view.IDMDownloadListener$10$1$7 */
            /* loaded from: classes.dex */
            public class AnonymousClass7 extends kr0 {
                public AnonymousClass7(Activity activity) {
                    super(activity);
                }

                @Override // i.xg0
                public Void doInBackground() {
                    try {
                        t80.m9252().m9258(AnonymousClass10.this.val$downloadInfo.getUUID());
                    } catch (Throwable unused) {
                    }
                    AnonymousClass10 anonymousClass10 = AnonymousClass10.this;
                    DownloadInfo downloadInfo = anonymousClass10.val$downloadInfo;
                    IDMDownloadListener.this.mLightningView.getAppActivity();
                    downloadInfo.setName(d43.m4506(AnonymousClass10.this.val$downloadInfo, false));
                    t80.m9252().m9257().m7419(AnonymousClass10.this.val$downloadInfo);
                    AnonymousClass10 anonymousClass102 = AnonymousClass10.this;
                    IDMDownloadListener.this.sendBroadCast(anonymousClass102.val$downloadInfo);
                    return null;
                }

                @Override // i.kr0, i.xg0
                public void onPostExecute(Void r4) {
                    super.onPostExecute(r4);
                    if (!f30.m5275(IDMDownloadListener.this).f11030) {
                        d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.added_file, AnonymousClass10.this.val$downloadInfo.getName()), 1);
                    }
                    AnonymousClass1.this.val$dialog.dismiss();
                    if (f30.m5275(IDMDownloadListener.this).f11147) {
                        IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Activity activity, boolean z, String str, String str2, mi1 mi1Var, DownloadInfo downloadInfo) {
                super(activity, z, -1);
                this.val$loc = str;
                this.val$linkStr = str2;
                this.val$dialog = mi1Var;
                this.val$mDownloadInfo = downloadInfo;
                this.locationNotExists = false;
                this.locationNotWritable = false;
                this.urlExists = false;
                this.fileExists = false;
                this.fileExistsInStorage = false;
                this.existingDownload = new zi2();
            }

            public /* synthetic */ void lambda$onPostExecute$0(DownloadInfo downloadInfo, mi1 mi1Var) {
                new kr0(IDMDownloadListener.this.mLightningView.getAppActivity()) { // from class: acr.browser.lightning.view.IDMDownloadListener.10.1.1
                    final /* synthetic */ DownloadInfo val$downloadInfo;
                    final /* synthetic */ mi1 val$mainDialog;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C00141(Activity activity, DownloadInfo downloadInfo2, mi1 mi1Var2) {
                        super(activity);
                        r3 = downloadInfo2;
                        r4 = mi1Var2;
                    }

                    @Override // i.xg0
                    public Void doInBackground() {
                        boolean z;
                        ArrayList arrayList = new ArrayList();
                        if (AnonymousClass1.this.existingTorrentDownloadInfo.getTorrent().getNewTrackers() != null) {
                            Collections.addAll(arrayList, AnonymousClass1.this.existingTorrentDownloadInfo.getTorrent().getNewTrackers());
                        }
                        String[] newTrackers = r3.isTorrent() ? r3.getTorrent().getNewTrackers() : null;
                        if (newTrackers == null || newTrackers.length == 0) {
                            newTrackers = r3.getTempTrackers();
                        }
                        if (newTrackers != null) {
                            z = false;
                            for (String str : newTrackers) {
                                if (!d43.m4749(str) && !str.equalsIgnoreCase("REMOVE") && !str.equalsIgnoreCase("ADD") && !arrayList.contains(str)) {
                                    arrayList.add(str);
                                    z = true;
                                }
                            }
                        } else {
                            z = false;
                        }
                        if (z) {
                            AnonymousClass1.this.existingTorrentDownloadInfo.getTorrent().setNewTrackers((String[]) arrayList.toArray(new String[0]));
                        }
                        try {
                            t80.m9252().m9258(r3.getUUID());
                        } catch (Throwable unused) {
                        }
                        t80.m9252().m9257().m7419(AnonymousClass1.this.existingTorrentDownloadInfo);
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        IDMDownloadListener.this.sendBroadCast(anonymousClass1.existingTorrentDownloadInfo);
                        return null;
                    }

                    @Override // i.kr0, i.xg0
                    public void onPostExecute(Void r4) {
                        super.onPostExecute(r4);
                        if (!f30.m5275(IDMDownloadListener.this).f11030) {
                            d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.trackers_added_x, AnonymousClass1.this.existingTorrentDownloadInfo.getName()), 1);
                        }
                        r4.dismiss();
                        if (f30.m5275(IDMDownloadListener.this).f11147) {
                            IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                        }
                    }
                }.execute();
            }

            public void lambda$onPostExecute$2(mi1 mi1Var, mi1 mi1Var2, m30 m30Var) {
                mi1Var.dismiss();
                if (f30.m5275(IDMDownloadListener.this).f11147) {
                    IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                }
            }

            public void lambda$onPostExecute$3() {
                if (f30.m5275(IDMDownloadListener.this).f11147) {
                    IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                }
            }

            public /* synthetic */ void lambda$onPostExecute$4(DownloadInfo downloadInfo, mi1 mi1Var, Dialog dialog) {
                new kr0(IDMDownloadListener.this.mLightningView.getAppActivity()) { // from class: acr.browser.lightning.view.IDMDownloadListener.10.1.3
                    final /* synthetic */ Dialog val$arg;
                    final /* synthetic */ DownloadInfo val$downloadInfo;
                    final /* synthetic */ mi1 val$mainDialog;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass3(Activity activity, DownloadInfo downloadInfo2, Dialog dialog2, mi1 mi1Var2) {
                        super(activity);
                        r3 = downloadInfo2;
                        r4 = dialog2;
                        r5 = mi1Var2;
                    }

                    @Override // i.xg0
                    public Void doInBackground() {
                        DownloadInfo downloadInfo2 = r3;
                        IDMDownloadListener.this.mLightningView.getAppActivity();
                        downloadInfo2.setName(d43.m4506(r3, true));
                        try {
                            t80.m9252().m9258(r3.getUUID());
                        } catch (Throwable unused) {
                        }
                        t80.m9252().m9257().m7419(r3);
                        return null;
                    }

                    @Override // i.kr0, i.xg0
                    public void onPostExecute(Void r4) {
                        super.onPostExecute(r4);
                        IDMDownloadListener.this.sendBroadCast(r3);
                        if (!f30.m5275(IDMDownloadListener.this).f11030) {
                            d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.added_file, r3.getName()), 1);
                        }
                        Dialog dialog2 = r4;
                        if (dialog2 != null) {
                            dialog2.dismiss();
                        }
                        r5.dismiss();
                        if (f30.m5275(IDMDownloadListener.this).f11147) {
                            IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                        }
                    }
                }.execute();
            }

            public static /* synthetic */ boolean lambda$onPostExecute$5(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
                return false;
            }

            public static /* synthetic */ void lambda$onPostExecute$6(FileNameView fileNameView, mi1 mi1Var, m30 m30Var) {
                mi1Var.dismiss();
                fileNameView.requestFocusName();
            }

            public static /* synthetic */ boolean lambda$onPostExecute$7(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
                return false;
            }

            public void lambda$onPostExecute$8(DownloadInfo downloadInfo, mi1 mi1Var, mi1 mi1Var2, m30 m30Var) {
                xg0 anonymousClass6;
                if (mi1Var2.m7286() == 0) {
                    anonymousClass6 = new kr0(IDMDownloadListener.this.mLightningView.getAppActivity()) { // from class: acr.browser.lightning.view.IDMDownloadListener.10.1.5
                        final /* synthetic */ mi1 val$dialog12;
                        final /* synthetic */ DownloadInfo val$downloadInfo;
                        final /* synthetic */ mi1 val$mainDialog;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass5(Activity activity, DownloadInfo downloadInfo2, mi1 mi1Var22, mi1 mi1Var3) {
                            super(activity);
                            r3 = downloadInfo2;
                            r4 = mi1Var22;
                            r5 = mi1Var3;
                        }

                        @Override // i.xg0
                        public Void doInBackground() {
                            DownloadInfo downloadInfo2 = r3;
                            IDMDownloadListener.this.mLightningView.getAppActivity();
                            downloadInfo2.setName(d43.m4506(r3, true));
                            try {
                                t80.m9252().m9258(r3.getUUID());
                            } catch (Throwable unused) {
                            }
                            t80.m9252().m9257().m7419(r3);
                            return null;
                        }

                        @Override // i.kr0, i.xg0
                        public void onPostExecute(Void r4) {
                            super.onPostExecute(r4);
                            IDMDownloadListener.this.sendBroadCast(r3);
                            if (!f30.m5275(IDMDownloadListener.this).f11030) {
                                d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.added_file, r3.getName()), 1);
                            }
                            r4.dismiss();
                            r5.dismiss();
                            if (f30.m5275(IDMDownloadListener.this).f11147) {
                                IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                            }
                        }
                    };
                } else {
                    if (mi1Var22.m7286() != 1) {
                        mi1Var22.dismiss();
                        mi1Var3.dismiss();
                        if (f30.m5275(IDMDownloadListener.this).f11147) {
                            IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                            return;
                        }
                        return;
                    }
                    anonymousClass6 = new kr0(IDMDownloadListener.this.mLightningView.getAppActivity()) { // from class: acr.browser.lightning.view.IDMDownloadListener.10.1.6
                        final /* synthetic */ mi1 val$dialog12;
                        final /* synthetic */ DownloadInfo val$downloadInfo;
                        final /* synthetic */ mi1 val$mainDialog;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass6(Activity activity, DownloadInfo downloadInfo2, mi1 mi1Var22, mi1 mi1Var3) {
                            super(activity);
                            r3 = downloadInfo2;
                            r4 = mi1Var22;
                            r5 = mi1Var3;
                        }

                        @Override // i.xg0
                        public Void doInBackground() {
                            t80.m9252().m9257().m7447(AnonymousClass1.this.existingDownload.f17336, r3, null);
                            return null;
                        }

                        @Override // i.kr0, i.xg0
                        public void onPostExecute(Void r4) {
                            super.onPostExecute(r4);
                            IDMDownloadListener.this.sendBroadCast(r3);
                            if (!f30.m5275(IDMDownloadListener.this).f11030) {
                                d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.added_file, r3.getName()), 1);
                            }
                            r4.dismiss();
                            r5.dismiss();
                            if (f30.m5275(IDMDownloadListener.this).f11147) {
                                IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                            }
                        }
                    };
                }
                anonymousClass6.execute();
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x00cc, code lost:
            
                if (((i.mz) r0.f13863).m7448(acr.browser.lightning.view.IDMDownloadListener.AnonymousClass10.this.val$downloadInfo.getUri()) == false) goto L45;
             */
            @Override // i.xg0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Void doInBackground() {
                lx0 lx0Var = new lx0(this.val$loc);
                lx0Var.m7027();
                boolean z = true;
                if (!lx0Var.m7005()) {
                    this.locationNotWritable = true;
                    return null;
                }
                if (!lx0Var.m7014()) {
                    this.locationNotExists = true;
                    return null;
                }
                if (AnonymousClass10.this.val$downloadInfo.isTorrent() && d43.f4106.get()) {
                    mz m9257 = t80.m9252().m9257();
                    DownloadInfo m7709 = ((om2) m9257.f9939).m7709(AnonymousClass10.this.val$downloadInfo.getTorrent().getHash());
                    this.existingTorrentDownloadInfo = m7709;
                    if (m7709 != null) {
                        m7709.setWifiOnly(AnonymousClass10.this.val$downloadInfo.isWifiOnly());
                        this.existingTorrentDownloadInfo.setRetry(AnonymousClass10.this.val$downloadInfo.isRetry());
                        this.existingTorrentDownloadInfo.setMoveFile(AnonymousClass10.this.val$downloadInfo.isMoveFile());
                        this.existingTorrentDownloadInfo.setProxy(AnonymousClass10.this.val$downloadInfo.isProxy());
                        this.existingTorrentDownloadInfo.setDownLimit(AnonymousClass10.this.val$downloadInfo.getDownLimitReal());
                        this.existingTorrentDownloadInfo.setUpLimit(AnonymousClass10.this.val$downloadInfo.getUpLimitReal());
                        this.existingTorrentDownloadInfo.getTorrent().setSequential(AnonymousClass10.this.val$downloadInfo.getTorrent().isSequential());
                    }
                } else {
                    if (!AnonymousClass10.this.val$existing) {
                        t80 m9252 = t80.m9252();
                    }
                    z = false;
                    this.urlExists = z;
                    DownloadInfo downloadInfo = AnonymousClass10.this.val$downloadInfo;
                    this.fileExists = downloadInfo.fileExists(this.existingDownload, downloadInfo.getLength());
                    this.fileExistsInStorage = d43.m4423(AnonymousClass10.this.val$downloadInfo.getFile());
                }
                return null;
            }

            /* JADX WARN: Removed duplicated region for block: B:48:0x01d4  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x0208  */
            @Override // i.kr0, i.xg0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onPostExecute(Void r19) {
                xg0 anonymousClass7;
                ei1 onPositive;
                CharSequence charSequence;
                char c;
                boolean z;
                String[] strArr;
                ei1 title;
                Activity appActivity;
                int i2;
                super.onPostExecute(r19);
                if (!this.locationNotWritable && !this.locationNotExists) {
                    AnonymousClass10 anonymousClass10 = AnonymousClass10.this;
                    IDMDownloadListener.applySystemDownloadManagerSelection(anonymousClass10.val$downloadInfo, anonymousClass10.val$systemDownloadManager.isChecked());
                }
                if (this.locationNotWritable) {
                    title = new ei1(IDMDownloadListener.this.mLightningView.getAppActivity()).title(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.title_error) + "!");
                    appActivity = IDMDownloadListener.this.mLightningView.getAppActivity();
                    i2 = R.string.write_access_denied_use_other_location;
                } else {
                    if (!this.locationNotExists) {
                        DownloadInfo downloadInfo = this.existingTorrentDownloadInfo;
                        AnonymousClass10 anonymousClass102 = AnonymousClass10.this;
                        if (downloadInfo == null) {
                            if (anonymousClass102.val$downloadInfo.isTorrent() && d43.f4106.get()) {
                                anonymousClass7 = new kr0(IDMDownloadListener.this.mLightningView.getAppActivity()) { // from class: acr.browser.lightning.view.IDMDownloadListener.10.1.2
                                    public AnonymousClass2(Activity activity) {
                                        super(activity);
                                    }

                                    @Override // i.xg0
                                    public Void doInBackground() {
                                        try {
                                            t80.m9252().m9258(AnonymousClass10.this.val$downloadInfo.getUUID());
                                        } catch (Throwable unused) {
                                        }
                                        t80.m9252().m9257().m7419(AnonymousClass10.this.val$downloadInfo);
                                        AnonymousClass10 anonymousClass103 = AnonymousClass10.this;
                                        IDMDownloadListener.this.sendBroadCast(anonymousClass103.val$downloadInfo);
                                        return null;
                                    }

                                    @Override // i.kr0, i.xg0
                                    public void onPostExecute(Void r4) {
                                        super.onPostExecute(r4);
                                        if (!f30.m5275(IDMDownloadListener.this).f11030) {
                                            d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.added_file, AnonymousClass10.this.val$downloadInfo.getName()), 1);
                                        }
                                        AnonymousClass1.this.val$dialog.dismiss();
                                        if (f30.m5275(IDMDownloadListener.this).f11147) {
                                            IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                                        }
                                    }
                                };
                            } else {
                                if (this.urlExists) {
                                    idm.internet.download.manager.a.m10893(this.val$dialog, true, AnonymousClass10.this.val$downloadInfo, null, this.fileExistsInStorage, false, false, false, true, new f(this, 0), true, false);
                                    return;
                                }
                                if (this.fileExists) {
                                    AnonymousClass10 anonymousClass103 = AnonymousClass10.this;
                                    DownloadInfo downloadInfo2 = anonymousClass103.val$downloadInfo;
                                    g gVar = new g(this, downloadInfo2, anonymousClass103.val$mainDialog, 0);
                                    zi2 zi2Var = this.existingDownload;
                                    if (zi2Var != null) {
                                        charSequence = ": ";
                                        c = 1;
                                        if (zi2Var.m10369(this.val$mDownloadInfo, downloadInfo2.getLength())) {
                                            z = true;
                                            if (z && f30.m5275(IDMDownloadListener.this).f11049) {
                                                gVar.mo1159(null);
                                                return;
                                            }
                                            AnonymousClass10 anonymousClass104 = AnonymousClass10.this;
                                            if (z) {
                                                strArr = new String[4];
                                                strArr[0] = f30.m5271(IDMDownloadListener.this, R.string.add_numbered_file);
                                                strArr[c] = f30.m5271(IDMDownloadListener.this, R.string.overwrite_file);
                                                strArr[2] = f30.m5271(IDMDownloadListener.this, R.string.overwrite_file_remove_download);
                                                strArr[3] = f30.m5271(IDMDownloadListener.this, R.string.action_cancel);
                                            } else {
                                                strArr = new String[5];
                                                strArr[0] = f30.m5271(IDMDownloadListener.this, R.string.add_numbered_file);
                                                strArr[c] = f30.m5271(IDMDownloadListener.this, R.string.overwrite_file);
                                                strArr[2] = f30.m5271(IDMDownloadListener.this, R.string.overwrite_file_remove_download);
                                                strArr[3] = f30.m5271(IDMDownloadListener.this, R.string.update_existing_link);
                                                strArr[4] = f30.m5271(IDMDownloadListener.this, R.string.action_cancel);
                                            }
                                            ei1 title2 = new ei1(IDMDownloadListener.this.mLightningView.getAppActivity()).canceledOnTouchOutside(false).title(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.file_exists));
                                            CharSequence[] charSequenceArr = new CharSequence[3];
                                            charSequenceArr[0] = f30.m5271(IDMDownloadListener.this, R.string.file_name);
                                            CharSequence m4327 = d43.m4327(this.existingDownload.f17335);
                                            charSequenceArr[c] = charSequence;
                                            charSequenceArr[2] = m4327;
                                            onPositive = title2.content(TextUtils.concat(charSequenceArr)).items(strArr).itemsCallbackSingleChoice(0, new h(0)).positiveText(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.action_ok)).negativeText(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.action_rename)).onNegative(new i(AnonymousClass10.this.val$file_name_layout, 0)).onPositive(new li1() { // from class: acr.browser.lightning.view.IDMDownloadListener.10.1.4
                                                final /* synthetic */ n9 val$autoRenameRunnable;
                                                final /* synthetic */ String[] val$options;

                                                /* compiled from: RBMods */
                                                /* renamed from: acr.browser.lightning.view.IDMDownloadListener$10$1$4$1 */
                                                /* loaded from: classes.dex */
                                                public class C00151 extends kr0 {
                                                    final /* synthetic */ mi1 val$dialog;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    public C00151(Activity activity, mi1 mi1Var2) {
                                                        super(activity);
                                                        r3 = mi1Var2;
                                                    }

                                                    @Override // i.xg0
                                                    public Void doInBackground() {
                                                        if (r3.m7286() == 2) {
                                                            t80.m9252().m9257().m7369(AnonymousClass10.this.val$downloadInfo.getDir(), AnonymousClass10.this.val$downloadInfo.getName());
                                                        }
                                                        if (r3.m7286() == 2 || d43.m4520(AnonymousClass10.this.val$downloadInfo)) {
                                                            d43.m4405(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass10.this.val$downloadInfo, true);
                                                        }
                                                        try {
                                                            t80.m9252().m9258(AnonymousClass10.this.val$downloadInfo.getUUID());
                                                        } catch (Throwable unused) {
                                                        }
                                                        t80.m9252().m9257().m7419(AnonymousClass10.this.val$downloadInfo);
                                                        return null;
                                                    }

                                                    @Override // i.kr0, i.xg0
                                                    public void onPostExecute(Void r4) {
                                                        super.onPostExecute(r4);
                                                        AnonymousClass10 anonymousClass10 = AnonymousClass10.this;
                                                        IDMDownloadListener.this.sendBroadCast(anonymousClass10.val$downloadInfo);
                                                        if (!f30.m5275(IDMDownloadListener.this).f11030) {
                                                            d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.added_file, AnonymousClass10.this.val$downloadInfo.getName()), 1);
                                                        }
                                                        r3.dismiss();
                                                        AnonymousClass10.this.val$mainDialog.dismiss();
                                                        if (f30.m5275(IDMDownloadListener.this).f11147) {
                                                            IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                                                        }
                                                    }
                                                }

                                                /* compiled from: RBMods */
                                                /* renamed from: acr.browser.lightning.view.IDMDownloadListener$10$1$4$2 */
                                                /* loaded from: classes.dex */
                                                public class AnonymousClass2 extends kr0 {
                                                    final /* synthetic */ mi1 val$dialog;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    public AnonymousClass2(Activity activity, mi1 mi1Var2) {
                                                        super(activity);
                                                        r3 = mi1Var2;
                                                    }

                                                    @Override // i.xg0
                                                    public Void doInBackground() {
                                                        t80.m9252().m9257().m7447(AnonymousClass1.this.existingDownload.f17336, AnonymousClass10.this.val$downloadInfo, null);
                                                        return null;
                                                    }

                                                    @Override // i.kr0, i.xg0
                                                    public void onPostExecute(Void r4) {
                                                        super.onPostExecute(r4);
                                                        AnonymousClass10 anonymousClass10 = AnonymousClass10.this;
                                                        IDMDownloadListener.this.sendBroadCast(anonymousClass10.val$downloadInfo);
                                                        if (!f30.m5275(IDMDownloadListener.this).f11030) {
                                                            d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.added_file, AnonymousClass10.this.val$downloadInfo.getName()), 1);
                                                        }
                                                        r3.dismiss();
                                                        AnonymousClass10.this.val$mainDialog.dismiss();
                                                        if (f30.m5275(IDMDownloadListener.this).f11147) {
                                                            IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                                                        }
                                                    }
                                                }

                                                public AnonymousClass4(n9 gVar2, String[] strArr2) {
                                                    r2 = gVar2;
                                                    r3 = strArr2;
                                                }

                                                @Override // i.li1
                                                public void onClick(mi1 mi1Var2, m30 m30Var) {
                                                    xg0 c00151;
                                                    if (mi1Var2.m7286() == 0) {
                                                        r2.mo1159(mi1Var2);
                                                        return;
                                                    }
                                                    if (mi1Var2.m7286() == 1 || mi1Var2.m7286() == 2) {
                                                        c00151 = new kr0(IDMDownloadListener.this.mLightningView.getAppActivity()) { // from class: acr.browser.lightning.view.IDMDownloadListener.10.1.4.1
                                                            final /* synthetic */ mi1 val$dialog;

                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            public C00151(Activity activity, mi1 mi1Var22) {
                                                                super(activity);
                                                                r3 = mi1Var22;
                                                            }

                                                            @Override // i.xg0
                                                            public Void doInBackground() {
                                                                if (r3.m7286() == 2) {
                                                                    t80.m9252().m9257().m7369(AnonymousClass10.this.val$downloadInfo.getDir(), AnonymousClass10.this.val$downloadInfo.getName());
                                                                }
                                                                if (r3.m7286() == 2 || d43.m4520(AnonymousClass10.this.val$downloadInfo)) {
                                                                    d43.m4405(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass10.this.val$downloadInfo, true);
                                                                }
                                                                try {
                                                                    t80.m9252().m9258(AnonymousClass10.this.val$downloadInfo.getUUID());
                                                                } catch (Throwable unused) {
                                                                }
                                                                t80.m9252().m9257().m7419(AnonymousClass10.this.val$downloadInfo);
                                                                return null;
                                                            }

                                                            @Override // i.kr0, i.xg0
                                                            public void onPostExecute(Void r4) {
                                                                super.onPostExecute(r4);
                                                                AnonymousClass10 anonymousClass105 = AnonymousClass10.this;
                                                                IDMDownloadListener.this.sendBroadCast(anonymousClass105.val$downloadInfo);
                                                                if (!f30.m5275(IDMDownloadListener.this).f11030) {
                                                                    d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.added_file, AnonymousClass10.this.val$downloadInfo.getName()), 1);
                                                                }
                                                                r3.dismiss();
                                                                AnonymousClass10.this.val$mainDialog.dismiss();
                                                                if (f30.m5275(IDMDownloadListener.this).f11147) {
                                                                    IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                                                                }
                                                            }
                                                        };
                                                    } else {
                                                        if (r3.length <= 4 || mi1Var22.m7286() != 3) {
                                                            mi1Var22.dismiss();
                                                            AnonymousClass10.this.val$mainDialog.dismiss();
                                                            if (f30.m5275(IDMDownloadListener.this).f11147) {
                                                                IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        c00151 = new kr0(IDMDownloadListener.this.mLightningView.getAppActivity()) { // from class: acr.browser.lightning.view.IDMDownloadListener.10.1.4.2
                                                            final /* synthetic */ mi1 val$dialog;

                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            public AnonymousClass2(Activity activity, mi1 mi1Var22) {
                                                                super(activity);
                                                                r3 = mi1Var22;
                                                            }

                                                            @Override // i.xg0
                                                            public Void doInBackground() {
                                                                t80.m9252().m9257().m7447(AnonymousClass1.this.existingDownload.f17336, AnonymousClass10.this.val$downloadInfo, null);
                                                                return null;
                                                            }

                                                            @Override // i.kr0, i.xg0
                                                            public void onPostExecute(Void r4) {
                                                                super.onPostExecute(r4);
                                                                AnonymousClass10 anonymousClass105 = AnonymousClass10.this;
                                                                IDMDownloadListener.this.sendBroadCast(anonymousClass105.val$downloadInfo);
                                                                if (!f30.m5275(IDMDownloadListener.this).f11030) {
                                                                    d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.added_file, AnonymousClass10.this.val$downloadInfo.getName()), 1);
                                                                }
                                                                r3.dismiss();
                                                                AnonymousClass10.this.val$mainDialog.dismiss();
                                                                if (f30.m5275(IDMDownloadListener.this).f11147) {
                                                                    IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                                                                }
                                                            }
                                                        };
                                                    }
                                                    c00151.execute();
                                                }
                                            });
                                        }
                                    } else {
                                        charSequence = ": ";
                                        c = 1;
                                    }
                                    z = false;
                                    if (z) {
                                    }
                                    AnonymousClass10 anonymousClass1042 = AnonymousClass10.this;
                                    if (z) {
                                    }
                                    ei1 title22 = new ei1(IDMDownloadListener.this.mLightningView.getAppActivity()).canceledOnTouchOutside(false).title(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.file_exists));
                                    CharSequence[] charSequenceArr2 = new CharSequence[3];
                                    charSequenceArr2[0] = f30.m5271(IDMDownloadListener.this, R.string.file_name);
                                    CharSequence m43272 = d43.m4327(this.existingDownload.f17335);
                                    charSequenceArr2[c] = charSequence;
                                    charSequenceArr2[2] = m43272;
                                    onPositive = title22.content(TextUtils.concat(charSequenceArr2)).items(strArr2).itemsCallbackSingleChoice(0, new h(0)).positiveText(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.action_ok)).negativeText(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.action_rename)).onNegative(new i(AnonymousClass10.this.val$file_name_layout, 0)).onPositive(new li1() { // from class: acr.browser.lightning.view.IDMDownloadListener.10.1.4
                                        final /* synthetic */ n9 val$autoRenameRunnable;
                                        final /* synthetic */ String[] val$options;

                                        /* compiled from: RBMods */
                                        /* renamed from: acr.browser.lightning.view.IDMDownloadListener$10$1$4$1 */
                                        /* loaded from: classes.dex */
                                        public class C00151 extends kr0 {
                                            final /* synthetic */ mi1 val$dialog;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            public C00151(Activity activity, mi1 mi1Var22) {
                                                super(activity);
                                                r3 = mi1Var22;
                                            }

                                            @Override // i.xg0
                                            public Void doInBackground() {
                                                if (r3.m7286() == 2) {
                                                    t80.m9252().m9257().m7369(AnonymousClass10.this.val$downloadInfo.getDir(), AnonymousClass10.this.val$downloadInfo.getName());
                                                }
                                                if (r3.m7286() == 2 || d43.m4520(AnonymousClass10.this.val$downloadInfo)) {
                                                    d43.m4405(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass10.this.val$downloadInfo, true);
                                                }
                                                try {
                                                    t80.m9252().m9258(AnonymousClass10.this.val$downloadInfo.getUUID());
                                                } catch (Throwable unused) {
                                                }
                                                t80.m9252().m9257().m7419(AnonymousClass10.this.val$downloadInfo);
                                                return null;
                                            }

                                            @Override // i.kr0, i.xg0
                                            public void onPostExecute(Void r4) {
                                                super.onPostExecute(r4);
                                                AnonymousClass10 anonymousClass105 = AnonymousClass10.this;
                                                IDMDownloadListener.this.sendBroadCast(anonymousClass105.val$downloadInfo);
                                                if (!f30.m5275(IDMDownloadListener.this).f11030) {
                                                    d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.added_file, AnonymousClass10.this.val$downloadInfo.getName()), 1);
                                                }
                                                r3.dismiss();
                                                AnonymousClass10.this.val$mainDialog.dismiss();
                                                if (f30.m5275(IDMDownloadListener.this).f11147) {
                                                    IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                                                }
                                            }
                                        }

                                        /* compiled from: RBMods */
                                        /* renamed from: acr.browser.lightning.view.IDMDownloadListener$10$1$4$2 */
                                        /* loaded from: classes.dex */
                                        public class AnonymousClass2 extends kr0 {
                                            final /* synthetic */ mi1 val$dialog;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            public AnonymousClass2(Activity activity, mi1 mi1Var22) {
                                                super(activity);
                                                r3 = mi1Var22;
                                            }

                                            @Override // i.xg0
                                            public Void doInBackground() {
                                                t80.m9252().m9257().m7447(AnonymousClass1.this.existingDownload.f17336, AnonymousClass10.this.val$downloadInfo, null);
                                                return null;
                                            }

                                            @Override // i.kr0, i.xg0
                                            public void onPostExecute(Void r4) {
                                                super.onPostExecute(r4);
                                                AnonymousClass10 anonymousClass105 = AnonymousClass10.this;
                                                IDMDownloadListener.this.sendBroadCast(anonymousClass105.val$downloadInfo);
                                                if (!f30.m5275(IDMDownloadListener.this).f11030) {
                                                    d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.added_file, AnonymousClass10.this.val$downloadInfo.getName()), 1);
                                                }
                                                r3.dismiss();
                                                AnonymousClass10.this.val$mainDialog.dismiss();
                                                if (f30.m5275(IDMDownloadListener.this).f11147) {
                                                    IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                                                }
                                            }
                                        }

                                        public AnonymousClass4(n9 gVar2, String[] strArr2) {
                                            r2 = gVar2;
                                            r3 = strArr2;
                                        }

                                        @Override // i.li1
                                        public void onClick(mi1 mi1Var22, m30 m30Var) {
                                            xg0 c00151;
                                            if (mi1Var22.m7286() == 0) {
                                                r2.mo1159(mi1Var22);
                                                return;
                                            }
                                            if (mi1Var22.m7286() == 1 || mi1Var22.m7286() == 2) {
                                                c00151 = new kr0(IDMDownloadListener.this.mLightningView.getAppActivity()) { // from class: acr.browser.lightning.view.IDMDownloadListener.10.1.4.1
                                                    final /* synthetic */ mi1 val$dialog;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    public C00151(Activity activity, mi1 mi1Var222) {
                                                        super(activity);
                                                        r3 = mi1Var222;
                                                    }

                                                    @Override // i.xg0
                                                    public Void doInBackground() {
                                                        if (r3.m7286() == 2) {
                                                            t80.m9252().m9257().m7369(AnonymousClass10.this.val$downloadInfo.getDir(), AnonymousClass10.this.val$downloadInfo.getName());
                                                        }
                                                        if (r3.m7286() == 2 || d43.m4520(AnonymousClass10.this.val$downloadInfo)) {
                                                            d43.m4405(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass10.this.val$downloadInfo, true);
                                                        }
                                                        try {
                                                            t80.m9252().m9258(AnonymousClass10.this.val$downloadInfo.getUUID());
                                                        } catch (Throwable unused) {
                                                        }
                                                        t80.m9252().m9257().m7419(AnonymousClass10.this.val$downloadInfo);
                                                        return null;
                                                    }

                                                    @Override // i.kr0, i.xg0
                                                    public void onPostExecute(Void r4) {
                                                        super.onPostExecute(r4);
                                                        AnonymousClass10 anonymousClass105 = AnonymousClass10.this;
                                                        IDMDownloadListener.this.sendBroadCast(anonymousClass105.val$downloadInfo);
                                                        if (!f30.m5275(IDMDownloadListener.this).f11030) {
                                                            d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.added_file, AnonymousClass10.this.val$downloadInfo.getName()), 1);
                                                        }
                                                        r3.dismiss();
                                                        AnonymousClass10.this.val$mainDialog.dismiss();
                                                        if (f30.m5275(IDMDownloadListener.this).f11147) {
                                                            IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                                                        }
                                                    }
                                                };
                                            } else {
                                                if (r3.length <= 4 || mi1Var222.m7286() != 3) {
                                                    mi1Var222.dismiss();
                                                    AnonymousClass10.this.val$mainDialog.dismiss();
                                                    if (f30.m5275(IDMDownloadListener.this).f11147) {
                                                        IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                c00151 = new kr0(IDMDownloadListener.this.mLightningView.getAppActivity()) { // from class: acr.browser.lightning.view.IDMDownloadListener.10.1.4.2
                                                    final /* synthetic */ mi1 val$dialog;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    public AnonymousClass2(Activity activity, mi1 mi1Var222) {
                                                        super(activity);
                                                        r3 = mi1Var222;
                                                    }

                                                    @Override // i.xg0
                                                    public Void doInBackground() {
                                                        t80.m9252().m9257().m7447(AnonymousClass1.this.existingDownload.f17336, AnonymousClass10.this.val$downloadInfo, null);
                                                        return null;
                                                    }

                                                    @Override // i.kr0, i.xg0
                                                    public void onPostExecute(Void r4) {
                                                        super.onPostExecute(r4);
                                                        AnonymousClass10 anonymousClass105 = AnonymousClass10.this;
                                                        IDMDownloadListener.this.sendBroadCast(anonymousClass105.val$downloadInfo);
                                                        if (!f30.m5275(IDMDownloadListener.this).f11030) {
                                                            d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.added_file, AnonymousClass10.this.val$downloadInfo.getName()), 1);
                                                        }
                                                        r3.dismiss();
                                                        AnonymousClass10.this.val$mainDialog.dismiss();
                                                        if (f30.m5275(IDMDownloadListener.this).f11147) {
                                                            IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                                                        }
                                                    }
                                                };
                                            }
                                            c00151.execute();
                                        }
                                    });
                                } else {
                                    zi2 zi2Var2 = this.existingDownload;
                                    if (zi2Var2 == null || !zi2Var2.m10369(this.val$mDownloadInfo, AnonymousClass10.this.val$downloadInfo.getLength())) {
                                        anonymousClass7 = new kr0(IDMDownloadListener.this.mLightningView.getAppActivity()) { // from class: acr.browser.lightning.view.IDMDownloadListener.10.1.7
                                            public AnonymousClass7(Activity activity) {
                                                super(activity);
                                            }

                                            @Override // i.xg0
                                            public Void doInBackground() {
                                                try {
                                                    t80.m9252().m9258(AnonymousClass10.this.val$downloadInfo.getUUID());
                                                } catch (Throwable unused) {
                                                }
                                                AnonymousClass10 anonymousClass105 = AnonymousClass10.this;
                                                DownloadInfo downloadInfo3 = anonymousClass105.val$downloadInfo;
                                                IDMDownloadListener.this.mLightningView.getAppActivity();
                                                downloadInfo3.setName(d43.m4506(AnonymousClass10.this.val$downloadInfo, false));
                                                t80.m9252().m9257().m7419(AnonymousClass10.this.val$downloadInfo);
                                                AnonymousClass10 anonymousClass1022 = AnonymousClass10.this;
                                                IDMDownloadListener.this.sendBroadCast(anonymousClass1022.val$downloadInfo);
                                                return null;
                                            }

                                            @Override // i.kr0, i.xg0
                                            public void onPostExecute(Void r4) {
                                                super.onPostExecute(r4);
                                                if (!f30.m5275(IDMDownloadListener.this).f11030) {
                                                    d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.added_file, AnonymousClass10.this.val$downloadInfo.getName()), 1);
                                                }
                                                AnonymousClass1.this.val$dialog.dismiss();
                                                if (f30.m5275(IDMDownloadListener.this).f11147) {
                                                    IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                                                }
                                            }
                                        };
                                    } else {
                                        ei1 positiveText = new ei1(IDMDownloadListener.this.mLightningView.getAppActivity()).canceledOnTouchOutside(false).title(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.file_exists)).content(TextUtils.concat(f30.m5271(IDMDownloadListener.this, R.string.file_name), ": ", d43.m4327(this.existingDownload.f17335))).items(f30.m5271(IDMDownloadListener.this, R.string.new_download), f30.m5271(IDMDownloadListener.this, R.string.update_existing_link), f30.m5271(IDMDownloadListener.this, R.string.action_cancel)).itemsCallbackSingleChoice(0, new h(1)).positiveText(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.action_ok));
                                        AnonymousClass10 anonymousClass105 = AnonymousClass10.this;
                                        onPositive = positiveText.onPositive(new j(this, anonymousClass105.val$downloadInfo, anonymousClass105.val$mainDialog, 0));
                                    }
                                }
                            }
                            anonymousClass7.execute();
                            return;
                        }
                        c cVar = new c(this, anonymousClass102.val$downloadInfo, anonymousClass102.val$mainDialog, 0);
                        if (f30.m5275(IDMDownloadListener.this).f11128) {
                            cVar.run();
                            return;
                        }
                        onPositive = new ei1(IDMDownloadListener.this.mLightningView.getAppActivity()).cancelable(false).title(R.string.torrent_exists).content(R.string.q_add_trackers).positiveText(R.string.action_yes).negativeText(R.string.action_no).onPositive(new d(cVar, 0)).onNegative(new e(this, AnonymousClass10.this.val$mainDialog, 0));
                        onPositive.show();
                    }
                    title = new ei1(IDMDownloadListener.this.mLightningView.getAppActivity()).title(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.title_error) + "!");
                    appActivity = IDMDownloadListener.this.mLightningView.getAppActivity();
                    i2 = R.string.err_location_not_found;
                }
                onPositive = title.content(appActivity.getString(i2)).positiveText(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.action_ok));
                onPositive.show();
            }

            @Override // i.xg0
            public void onPreExecute() {
                DownloadInfo downloadInfo;
                super.onPreExecute();
                AnonymousClass10.this.val$downloadInfo.setDir(this.val$loc);
                if (!d43.m4339(this.val$linkStr, AnonymousClass10.this.val$downloadInfo.getUri())) {
                    AnonymousClass10.this.val$downloadInfo.setInitialUrl(this.val$linkStr);
                }
                AnonymousClass10.this.val$downloadInfo.setUri(this.val$linkStr);
                if (AnonymousClass10.this.val$link.isEnabled() && !TextUtils.isEmpty(AnonymousClass10.this.val$downloadInfo.getTempUri())) {
                    boolean m4273 = d43.m4273(AnonymousClass10.this.val$downloadInfo.getUri(), AnonymousClass10.this.val$downloadInfo.getTempUri());
                    AnonymousClass10 anonymousClass10 = AnonymousClass10.this;
                    long j = 0;
                    if (!m4273) {
                        downloadInfo = anonymousClass10.val$downloadInfo;
                    } else if (anonymousClass10.val$downloadInfo.getLength() == 0) {
                        downloadInfo = AnonymousClass10.this.val$downloadInfo;
                        j = downloadInfo.getTempLength();
                    }
                    downloadInfo.setLength(j);
                }
                AnonymousClass10 anonymousClass102 = AnonymousClass10.this;
                anonymousClass102.val$downloadInfo.setName(d43.m4354(anonymousClass102.val$file_name_layout.getFileNameWithExtension()));
                AnonymousClass10 anonymousClass103 = AnonymousClass10.this;
                anonymousClass103.val$downloadInfo.setWifiOnly(anonymousClass103.val$wifi.isChecked());
                AnonymousClass10 anonymousClass104 = AnonymousClass10.this;
                anonymousClass104.val$downloadInfo.setRetry(anonymousClass104.val$retry.isChecked());
                AnonymousClass10 anonymousClass105 = AnonymousClass10.this;
                anonymousClass105.val$downloadInfo.setAdvanceDownloadMethod(anonymousClass105.val$cbAdvanceDownload.isChecked());
                AnonymousClass10 anonymousClass106 = AnonymousClass10.this;
                anonymousClass106.val$downloadInfo.setMoveFile(anonymousClass106.val$cbDisableFileMove.m2625());
                AnonymousClass10 anonymousClass107 = AnonymousClass10.this;
                anonymousClass107.val$downloadInfo.setProxy(anonymousClass107.val$proxy.isChecked());
                AnonymousClass10 anonymousClass108 = AnonymousClass10.this;
                anonymousClass108.val$downloadInfo.setThreadnum(anonymousClass108.val$threadNum.getProgress() + 1, true);
                AnonymousClass10 anonymousClass109 = AnonymousClass10.this;
                anonymousClass109.val$downloadInfo.setDownLimit(d43.m4617(anonymousClass109.val$speed.getProgress(), false));
                if (AnonymousClass10.this.val$downloadInfo.isTorrent() && d43.f4106.get()) {
                    AnonymousClass10 anonymousClass1010 = AnonymousClass10.this;
                    anonymousClass1010.val$downloadInfo.setUpLimit(d43.m4617(anonymousClass1010.val$upSpeed.getProgress(), true));
                    AnonymousClass10.this.val$downloadInfo.getTorrent().setSequential(AnonymousClass10.this.val$sequential.isChecked());
                }
            }
        }

        public AnonymousClass10(MaterialEditText materialEditText, MaterialEditText materialEditText2, DownloadInfo downloadInfo, FileNameView fileNameView, CheckBox checkBox, CheckBox checkBox2, CheckBox checkBox3, CheckBox checkBox4, CheckBox checkBox5, SeekBar seekBar, SeekBar seekBar2, SeekBar seekBar3, CheckBox checkBox6, boolean z, CheckBox checkBox7, mi1 mi1Var) {
            this.val$link = materialEditText;
            this.val$location = materialEditText2;
            this.val$downloadInfo = downloadInfo;
            this.val$file_name_layout = fileNameView;
            this.val$wifi = checkBox;
            this.val$retry = checkBox2;
            this.val$cbAdvanceDownload = checkBox3;
            this.val$cbDisableFileMove = checkBox4;
            this.val$proxy = checkBox5;
            this.val$threadNum = seekBar;
            this.val$speed = seekBar2;
            this.val$upSpeed = seekBar3;
            this.val$sequential = checkBox6;
            this.val$existing = z;
            this.val$systemDownloadManager = checkBox7;
            this.val$mainDialog = mi1Var;
        }

        @Override // i.li1
        public void onClick(mi1 mi1Var, m30 m30Var) {
            AnonymousClass10 anonymousClass10;
            Throwable th;
            String m4649;
            String m46492;
            ei1 title;
            String string;
            try {
                m4649 = d43.m4649(this.val$link);
                m46492 = d43.m4649(this.val$location);
            } catch (Throwable th2) {
                th = th2;
                anonymousClass10 = this;
            }
            try {
                if (TextUtils.isEmpty(m46492)) {
                    title = new ei1(IDMDownloadListener.this.mLightningView.getAppActivity()).title(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.title_error) + "!");
                    string = IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.err_no_download_location);
                } else {
                    lx0 lx0Var = new lx0(m46492);
                    lx0Var.m7027();
                    if (!lx0Var.m7005()) {
                        title = new ei1(IDMDownloadListener.this.mLightningView.getAppActivity()).title(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.title_error) + "!");
                        string = IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.write_access_denied_use_other_location);
                    } else {
                        if (lx0Var.m7014()) {
                            anonymousClass10 = this;
                            try {
                                new AnonymousClass1(IDMDownloadListener.this.mLightningView.getAppActivity(), true, m46492, m4649, mi1Var, IDMDownloadListener.this.mLightningView.getDownloadInfo()).execute();
                                return;
                            } catch (Throwable th3) {
                                th = th3;
                                th = th;
                                new ei1(IDMDownloadListener.this.mLightningView.getAppActivity()).title(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.title_error) + "!").content(th.getMessage()).positiveText(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.action_ok)).show();
                            }
                        }
                        title = new ei1(IDMDownloadListener.this.mLightningView.getAppActivity()).title(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.title_error) + "!");
                        string = IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.err_location_not_found);
                    }
                }
                title.content(string).positiveText(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.action_ok)).show();
            } catch (Throwable th4) {
                th = th4;
                anonymousClass10 = this;
                new ei1(IDMDownloadListener.this.mLightningView.getAppActivity()).title(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.title_error) + "!").content(th.getMessage()).positiveText(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.action_ok)).show();
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.IDMDownloadListener$11 */
    /* loaded from: classes.dex */
    public class AnonymousClass11 implements li1 {
        final /* synthetic */ String val$blobCacheOwner;
        final /* synthetic */ AtomicBoolean val$blobSaveStarted;
        final /* synthetic */ CheckBox val$cbAdvanceDownload;
        final /* synthetic */ CheckBox val$cbDisableFileMove;
        final /* synthetic */ DownloadInfo val$downloadInfo;
        final /* synthetic */ boolean val$existing;
        final /* synthetic */ FileNameView val$file_name_layout;
        final /* synthetic */ boolean val$isBlob;
        final /* synthetic */ boolean val$isInlineUri;
        final /* synthetic */ MaterialEditText val$link;
        final /* synthetic */ MaterialEditText val$location;
        final /* synthetic */ mi1 val$mainDialog;
        final /* synthetic */ CheckBox val$proxy;
        final /* synthetic */ CheckBox val$retry;
        final /* synthetic */ CheckBox val$sequential;
        final /* synthetic */ SeekBar val$speed;
        final /* synthetic */ CheckBox val$systemDownloadManager;
        final /* synthetic */ SeekBar val$threadNum;
        final /* synthetic */ SeekBar val$upSpeed;
        final /* synthetic */ CheckBox val$wifi;
        final /* synthetic */ ServiceWorkerDownloadBridge.Prepared val$workerDownload;

        /* compiled from: RBMods */
        /* renamed from: acr.browser.lightning.view.IDMDownloadListener$11$1 */
        /* loaded from: classes.dex */
        public class AnonymousClass1 extends kr0 {
            private boolean locationNotExists;
            private boolean locationNotWritable;
            final /* synthetic */ mi1 val$dialog;
            final /* synthetic */ String val$linkStr;
            final /* synthetic */ String val$loc;

            /* compiled from: RBMods */
            /* renamed from: acr.browser.lightning.view.IDMDownloadListener$11$1$1 */
            /* loaded from: classes.dex */
            public class C00161 extends kr0 {
                final /* synthetic */ String val$blobCacheOwner;
                final /* synthetic */ DownloadInfo val$downloadInfo;
                final /* synthetic */ boolean val$isBlob;
                final /* synthetic */ ServiceWorkerDownloadBridge.Prepared val$workerDownload;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00161(Activity activity, DownloadInfo downloadInfo, boolean z, String str, ServiceWorkerDownloadBridge.Prepared prepared) {
                    super(activity);
                    r3 = downloadInfo;
                    r4 = z;
                    r5 = str;
                    r6 = prepared;
                }

                @Override // i.xg0
                public Void doInBackground() {
                    t80.m9252().m9257().m7369(r3.getDir(), r3.getName());
                    return null;
                }

                @Override // i.kr0, i.xg0
                public void onError(Throwable th) {
                    super.onError(th);
                    if (r4) {
                        IDMDownloadListener.this.releaseBlobCacheEntry(r3.getUri(), r5, false);
                    }
                    ServiceWorkerDownloadBridge.Prepared prepared = r6;
                    if (prepared != null) {
                        prepared.close();
                    }
                }

                @Override // i.kr0, i.xg0
                public void onPostExecute(Void r4) {
                    super.onPostExecute(r4);
                    IDMDownloadListener.this.saveBlobOrDataUri(r3, true, r5, r6);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Activity activity, boolean z, String str, String str2, mi1 mi1Var) {
                super(activity, z, -1);
                this.val$loc = str;
                this.val$linkStr = str2;
                this.val$dialog = mi1Var;
                this.locationNotExists = false;
                this.locationNotWritable = false;
            }

            public static /* synthetic */ boolean lambda$onPostExecute$0(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
                return false;
            }

            public static /* synthetic */ void lambda$onPostExecute$1(FileNameView fileNameView, mi1 mi1Var, m30 m30Var) {
                mi1Var.dismiss();
                fileNameView.requestFocusName();
            }

            public void lambda$onPostExecute$2(AtomicBoolean atomicBoolean, DownloadInfo downloadInfo, String str, ServiceWorkerDownloadBridge.Prepared prepared, boolean z, mi1 mi1Var, mi1 mi1Var2, m30 m30Var) {
                boolean z2 = true;
                atomicBoolean.set(mi1Var2.m7286() >= 0 && mi1Var2.m7286() <= 2);
                if (mi1Var2.m7286() == 0) {
                    IDMDownloadListener.this.saveBlobOrDataUri(downloadInfo, false, str, prepared);
                } else {
                    if (mi1Var2.m7286() != 1) {
                        if (mi1Var2.m7286() == 2) {
                            new kr0(IDMDownloadListener.this.mLightningView.getAppActivity()) { // from class: acr.browser.lightning.view.IDMDownloadListener.11.1.1
                                final /* synthetic */ String val$blobCacheOwner;
                                final /* synthetic */ DownloadInfo val$downloadInfo;
                                final /* synthetic */ boolean val$isBlob;
                                final /* synthetic */ ServiceWorkerDownloadBridge.Prepared val$workerDownload;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                public C00161(Activity activity, DownloadInfo downloadInfo2, boolean z3, String str2, ServiceWorkerDownloadBridge.Prepared prepared2) {
                                    super(activity);
                                    r3 = downloadInfo2;
                                    r4 = z3;
                                    r5 = str2;
                                    r6 = prepared2;
                                }

                                @Override // i.xg0
                                public Void doInBackground() {
                                    t80.m9252().m9257().m7369(r3.getDir(), r3.getName());
                                    return null;
                                }

                                @Override // i.kr0, i.xg0
                                public void onError(Throwable th) {
                                    super.onError(th);
                                    if (r4) {
                                        IDMDownloadListener.this.releaseBlobCacheEntry(r3.getUri(), r5, false);
                                    }
                                    ServiceWorkerDownloadBridge.Prepared prepared2 = r6;
                                    if (prepared2 != null) {
                                        prepared2.close();
                                    }
                                }

                                @Override // i.kr0, i.xg0
                                public void onPostExecute(Void r4) {
                                    super.onPostExecute(r4);
                                    IDMDownloadListener.this.saveBlobOrDataUri(r3, true, r5, r6);
                                }
                            }.execute();
                        }
                        mi1Var2.dismiss();
                        mi1Var.dismiss();
                        if (z2 || !f30.m5275(IDMDownloadListener.this).f11147) {
                        }
                        IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                        return;
                    }
                    IDMDownloadListener.this.saveBlobOrDataUri(downloadInfo2, true, str2, prepared2);
                }
                z2 = false;
                mi1Var2.dismiss();
                mi1Var.dismiss();
                if (z2) {
                }
            }

            @Override // i.xg0
            public Void doInBackground() {
                lx0 lx0Var = new lx0(this.val$loc);
                lx0Var.m7027();
                if (!lx0Var.m7005()) {
                    this.locationNotWritable = true;
                    return null;
                }
                if (lx0Var.m7014()) {
                    return null;
                }
                this.locationNotExists = true;
                return null;
            }

            @Override // i.kr0, i.xg0
            public void onPostExecute(Void r10) {
                ei1 onPositive;
                ei1 title;
                Activity appActivity;
                int i2;
                super.onPostExecute(r10);
                if (this.locationNotWritable) {
                    title = new ei1(IDMDownloadListener.this.mLightningView.getAppActivity()).title(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.title_error) + "!");
                    appActivity = IDMDownloadListener.this.mLightningView.getAppActivity();
                    i2 = R.string.write_access_denied_use_other_location;
                } else {
                    boolean z = this.locationNotExists;
                    AnonymousClass11 anonymousClass11 = AnonymousClass11.this;
                    if (!z) {
                        boolean fileExists = anonymousClass11.val$downloadInfo.fileExists(new zi2(), 0L);
                        AnonymousClass11 anonymousClass112 = AnonymousClass11.this;
                        if (!fileExists) {
                            anonymousClass112.val$blobSaveStarted.set(true);
                            AnonymousClass11 anonymousClass113 = AnonymousClass11.this;
                            IDMDownloadListener.this.saveBlobOrDataUri(anonymousClass113.val$downloadInfo, true, anonymousClass113.val$blobCacheOwner, anonymousClass113.val$workerDownload);
                            this.val$dialog.dismiss();
                            AnonymousClass11.this.val$mainDialog.dismiss();
                            return;
                        }
                        ei1 onNegative = new ei1(IDMDownloadListener.this.mLightningView.getAppActivity()).title(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.file_exists)).items(f30.m5271(IDMDownloadListener.this, R.string.add_numbered_file), f30.m5271(IDMDownloadListener.this, R.string.overwrite_file), f30.m5271(IDMDownloadListener.this, R.string.overwrite_file_remove_download), f30.m5271(IDMDownloadListener.this, R.string.action_cancel)).itemsCallbackSingleChoice(0, new h(2)).positiveText(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.action_ok)).negativeText(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.action_rename)).onNegative(new i(AnonymousClass11.this.val$file_name_layout, 1));
                        AnonymousClass11 anonymousClass114 = AnonymousClass11.this;
                        final AtomicBoolean atomicBoolean = anonymousClass114.val$blobSaveStarted;
                        final DownloadInfo downloadInfo = anonymousClass114.val$downloadInfo;
                        final String str = anonymousClass114.val$blobCacheOwner;
                        final ServiceWorkerDownloadBridge.Prepared prepared = anonymousClass114.val$workerDownload;
                        final boolean z2 = anonymousClass114.val$isBlob;
                        final mi1 mi1Var = anonymousClass114.val$mainDialog;
                        onPositive = onNegative.onPositive(new li1() { // from class: acr.browser.lightning.view.l
                            @Override // i.li1
                            public final void onClick(mi1 mi1Var2, m30 m30Var) {
                                IDMDownloadListener.AnonymousClass11.AnonymousClass1.this.lambda$onPostExecute$2(atomicBoolean, downloadInfo, str, prepared, z2, mi1Var, mi1Var2, m30Var);
                            }
                        });
                        onPositive.show();
                    }
                    title = new ei1(IDMDownloadListener.this.mLightningView.getAppActivity()).title(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.title_error) + "!");
                    appActivity = IDMDownloadListener.this.mLightningView.getAppActivity();
                    i2 = R.string.err_location_not_found;
                }
                onPositive = title.content(appActivity.getString(i2)).positiveText(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.action_ok));
                onPositive.show();
            }

            @Override // i.xg0
            public void onPreExecute() {
                super.onPreExecute();
                AnonymousClass11.this.val$downloadInfo.setDir(this.val$loc);
                if (!d43.m4339(this.val$linkStr, AnonymousClass11.this.val$downloadInfo.getUri())) {
                    AnonymousClass11.this.val$downloadInfo.setInitialUrl(this.val$linkStr);
                }
                AnonymousClass11.this.val$downloadInfo.setUri(this.val$linkStr);
                AnonymousClass11 anonymousClass11 = AnonymousClass11.this;
                anonymousClass11.val$downloadInfo.setName(d43.m4354(anonymousClass11.val$file_name_layout.getFileNameWithExtension()));
                AnonymousClass11 anonymousClass112 = AnonymousClass11.this;
                anonymousClass112.val$downloadInfo.setMoveFile(anonymousClass112.val$cbDisableFileMove.m2625());
            }
        }

        /* compiled from: RBMods */
        /* renamed from: acr.browser.lightning.view.IDMDownloadListener$11$2 */
        /* loaded from: classes.dex */
        public class AnonymousClass2 extends kr0 {
            private zi2 existingDownload;
            private DownloadInfo existingTorrentDownloadInfo;
            private boolean fileExists;
            private boolean fileExistsInStorage;
            private boolean locationNotExists;
            private boolean locationNotWritable;
            private boolean urlExists;
            final /* synthetic */ CheckBox val$cbAdvanceDownload;
            final /* synthetic */ CheckBox val$cbDisableFileMove;
            final /* synthetic */ mi1 val$dialog;
            final /* synthetic */ DownloadInfo val$downloadInfo;
            final /* synthetic */ boolean val$existing;
            final /* synthetic */ FileNameView val$file_name_layout;
            final /* synthetic */ MaterialEditText val$link;
            final /* synthetic */ String val$linkStr;
            final /* synthetic */ String val$loc;
            final /* synthetic */ DownloadInfo val$mDownloadInfo;
            final /* synthetic */ mi1 val$mainDialog;
            final /* synthetic */ CheckBox val$proxy;
            final /* synthetic */ CheckBox val$retry;
            final /* synthetic */ CheckBox val$sequential;
            final /* synthetic */ SeekBar val$speed;
            final /* synthetic */ CheckBox val$systemDownloadManager;
            final /* synthetic */ SeekBar val$threadNum;
            final /* synthetic */ SeekBar val$upSpeed;
            final /* synthetic */ CheckBox val$wifi;

            /* compiled from: RBMods */
            /* renamed from: acr.browser.lightning.view.IDMDownloadListener$11$2$1 */
            /* loaded from: classes.dex */
            public class AnonymousClass1 extends kr0 {
                final /* synthetic */ DownloadInfo val$downloadInfo;
                final /* synthetic */ mi1 val$mainDialog;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(Activity activity, DownloadInfo downloadInfo, mi1 mi1Var) {
                    super(activity);
                    r3 = downloadInfo;
                    r4 = mi1Var;
                }

                @Override // i.xg0
                public Void doInBackground() {
                    boolean z;
                    ArrayList arrayList = new ArrayList();
                    if (AnonymousClass2.this.existingTorrentDownloadInfo.getTorrent().getNewTrackers() != null) {
                        Collections.addAll(arrayList, AnonymousClass2.this.existingTorrentDownloadInfo.getTorrent().getNewTrackers());
                    }
                    String[] newTrackers = r3.isTorrent() ? r3.getTorrent().getNewTrackers() : null;
                    if (newTrackers == null || newTrackers.length == 0) {
                        newTrackers = r3.getTempTrackers();
                    }
                    if (newTrackers != null) {
                        z = false;
                        for (String str : newTrackers) {
                            if (!d43.m4749(str) && !str.equalsIgnoreCase("REMOVE") && !str.equalsIgnoreCase("ADD") && !arrayList.contains(str)) {
                                arrayList.add(str);
                                z = true;
                            }
                        }
                    } else {
                        z = false;
                    }
                    if (z) {
                        AnonymousClass2.this.existingTorrentDownloadInfo.getTorrent().setNewTrackers((String[]) arrayList.toArray(new String[0]));
                    }
                    try {
                        t80.m9252().m9258(r3.getUUID());
                    } catch (Throwable unused) {
                    }
                    t80.m9252().m9257().m7419(AnonymousClass2.this.existingTorrentDownloadInfo);
                    DownloadService.m10560(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass2.this.existingTorrentDownloadInfo, false);
                    return null;
                }

                @Override // i.kr0, i.xg0
                public void onPostExecute(Void r4) {
                    super.onPostExecute(r4);
                    if (!f30.m5275(IDMDownloadListener.this).f11030) {
                        d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.trackers_added_x, AnonymousClass2.this.existingTorrentDownloadInfo.getName()), 1);
                    }
                    r4.dismiss();
                    if (f30.m5275(IDMDownloadListener.this).f11147) {
                        IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                    }
                }
            }

            /* compiled from: RBMods */
            /* renamed from: acr.browser.lightning.view.IDMDownloadListener$11$2$2 */
            /* loaded from: classes.dex */
            public class C00172 extends kr0 {
                final /* synthetic */ mi1 val$mainDialog;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00172(Activity activity, mi1 mi1Var) {
                    super(activity);
                    r3 = mi1Var;
                }

                @Override // i.xg0
                public Void doInBackground() {
                    DownloadService.m10560(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass2.this.existingTorrentDownloadInfo, true);
                    return null;
                }

                @Override // i.kr0, i.xg0
                public void onPostExecute(Void r4) {
                    super.onPostExecute(r4);
                    if (!f30.m5275(IDMDownloadListener.this).f11030) {
                        d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.downloading_file, AnonymousClass2.this.existingTorrentDownloadInfo.getName()), 1);
                    }
                    r3.dismiss();
                    if (f30.m5275(IDMDownloadListener.this).f11147) {
                        IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                    }
                }
            }

            /* compiled from: RBMods */
            /* renamed from: acr.browser.lightning.view.IDMDownloadListener$11$2$3 */
            /* loaded from: classes.dex */
            public class AnonymousClass3 extends kr0 {
                public AnonymousClass3(Activity activity) {
                    super(activity);
                }

                @Override // i.xg0
                public Void doInBackground() {
                    try {
                        t80.m9252().m9258(AnonymousClass2.this.val$downloadInfo.getUUID());
                    } catch (Throwable unused) {
                    }
                    t80.m9252().m9257().m7419(AnonymousClass2.this.val$downloadInfo);
                    DownloadService.m10560(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass2.this.val$downloadInfo, false);
                    return null;
                }

                @Override // i.kr0, i.xg0
                public void onPostExecute(Void r4) {
                    super.onPostExecute(r4);
                    if (!f30.m5275(IDMDownloadListener.this).f11030) {
                        d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.downloading_file, AnonymousClass2.this.val$downloadInfo.getName()), 1);
                    }
                    AnonymousClass2.this.val$dialog.dismiss();
                    if (f30.m5275(IDMDownloadListener.this).f11147) {
                        IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                    }
                }
            }

            /* compiled from: RBMods */
            /* renamed from: acr.browser.lightning.view.IDMDownloadListener$11$2$4 */
            /* loaded from: classes.dex */
            public class AnonymousClass4 extends kr0 {
                final /* synthetic */ Dialog val$arg;
                final /* synthetic */ DownloadInfo val$downloadInfo;
                final /* synthetic */ mi1 val$mainDialog;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(Activity activity, DownloadInfo downloadInfo, Dialog dialog, mi1 mi1Var) {
                    super(activity);
                    r3 = downloadInfo;
                    r4 = dialog;
                    r5 = mi1Var;
                }

                @Override // i.xg0
                public Void doInBackground() {
                    DownloadInfo downloadInfo = r3;
                    IDMDownloadListener.this.mLightningView.getAppActivity();
                    downloadInfo.setName(d43.m4506(r3, true));
                    try {
                        t80.m9252().m9258(r3.getUUID());
                    } catch (Throwable unused) {
                    }
                    DownloadService.m10560(IDMDownloadListener.this.mLightningView.getAppActivity(), r3, true);
                    return null;
                }

                @Override // i.kr0, i.xg0
                public void onPostExecute(Void r4) {
                    super.onPostExecute(r4);
                    if (!f30.m5275(IDMDownloadListener.this).f11030) {
                        d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.downloading_file, r3.getName()), 1);
                    }
                    Dialog dialog = r4;
                    if (dialog != null) {
                        dialog.dismiss();
                    }
                    r5.dismiss();
                    if (f30.m5275(IDMDownloadListener.this).f11147) {
                        IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                    }
                }
            }

            /* compiled from: RBMods */
            /* renamed from: acr.browser.lightning.view.IDMDownloadListener$11$2$5 */
            /* loaded from: classes.dex */
            public class AnonymousClass5 implements li1 {
                final /* synthetic */ n9 val$autoRenameRunnable;
                final /* synthetic */ String[] val$options;

                /* compiled from: RBMods */
                /* renamed from: acr.browser.lightning.view.IDMDownloadListener$11$2$5$1 */
                /* loaded from: classes.dex */
                public class AnonymousClass1 extends kr0 {
                    final /* synthetic */ mi1 val$dialog;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(Activity activity, mi1 mi1Var) {
                        super(activity);
                        r3 = mi1Var;
                    }

                    @Override // i.xg0
                    public Void doInBackground() {
                        if (r3.m7286() == 2) {
                            t80.m9252().m9257().m7369(AnonymousClass2.this.val$downloadInfo.getDir(), AnonymousClass2.this.val$downloadInfo.getName());
                        }
                        if (r3.m7286() == 2 || d43.m4520(AnonymousClass2.this.val$downloadInfo)) {
                            d43.m4405(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass2.this.val$downloadInfo, true);
                        }
                        try {
                            t80.m9252().m9258(AnonymousClass2.this.val$downloadInfo.getUUID());
                        } catch (Throwable unused) {
                        }
                        DownloadService.m10560(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass2.this.val$downloadInfo, true);
                        return null;
                    }

                    @Override // i.kr0, i.xg0
                    public void onPostExecute(Void r4) {
                        super.onPostExecute(r4);
                        if (!f30.m5275(IDMDownloadListener.this).f11030) {
                            d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.downloading_file, AnonymousClass2.this.val$downloadInfo.getName()), 1);
                        }
                        r3.dismiss();
                        AnonymousClass2.this.val$mainDialog.dismiss();
                        if (f30.m5275(IDMDownloadListener.this).f11147) {
                            IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                        }
                    }
                }

                /* compiled from: RBMods */
                /* renamed from: acr.browser.lightning.view.IDMDownloadListener$11$2$5$2 */
                /* loaded from: classes.dex */
                public class C00182 extends kr0 {
                    final /* synthetic */ mi1 val$dialog;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C00182(Activity activity, mi1 mi1Var) {
                        super(activity);
                        r3 = mi1Var;
                    }

                    @Override // i.xg0
                    public Void doInBackground() {
                        t80.m9252().m9257().m7447(AnonymousClass2.this.existingDownload.f17336, AnonymousClass2.this.val$downloadInfo, null);
                        DownloadService.m10557(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass2.this.existingDownload.f17336, Boolean.valueOf(AnonymousClass2.this.val$downloadInfo.isSystemDownload()));
                        return null;
                    }

                    @Override // i.kr0, i.xg0
                    public void onPostExecute(Void r4) {
                        super.onPostExecute(r4);
                        if (!f30.m5275(IDMDownloadListener.this).f11030) {
                            d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.downloading_file, AnonymousClass2.this.val$downloadInfo.getName()), 1);
                        }
                        r3.dismiss();
                        AnonymousClass2.this.val$mainDialog.dismiss();
                        if (f30.m5275(IDMDownloadListener.this).f11147) {
                            IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                        }
                    }
                }

                public AnonymousClass5(n9 n9Var, String[] strArr) {
                    r2 = n9Var;
                    r3 = strArr;
                }

                @Override // i.li1
                public void onClick(mi1 mi1Var, m30 m30Var) {
                    xg0 anonymousClass1;
                    if (mi1Var.m7286() == 0) {
                        r2.mo1159(mi1Var);
                        return;
                    }
                    if (mi1Var.m7286() == 1 || mi1Var.m7286() == 2) {
                        anonymousClass1 = new kr0(IDMDownloadListener.this.mLightningView.getAppActivity()) { // from class: acr.browser.lightning.view.IDMDownloadListener.11.2.5.1
                            final /* synthetic */ mi1 val$dialog;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass1(Activity activity, mi1 mi1Var2) {
                                super(activity);
                                r3 = mi1Var2;
                            }

                            @Override // i.xg0
                            public Void doInBackground() {
                                if (r3.m7286() == 2) {
                                    t80.m9252().m9257().m7369(AnonymousClass2.this.val$downloadInfo.getDir(), AnonymousClass2.this.val$downloadInfo.getName());
                                }
                                if (r3.m7286() == 2 || d43.m4520(AnonymousClass2.this.val$downloadInfo)) {
                                    d43.m4405(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass2.this.val$downloadInfo, true);
                                }
                                try {
                                    t80.m9252().m9258(AnonymousClass2.this.val$downloadInfo.getUUID());
                                } catch (Throwable unused) {
                                }
                                DownloadService.m10560(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass2.this.val$downloadInfo, true);
                                return null;
                            }

                            @Override // i.kr0, i.xg0
                            public void onPostExecute(Void r4) {
                                super.onPostExecute(r4);
                                if (!f30.m5275(IDMDownloadListener.this).f11030) {
                                    d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.downloading_file, AnonymousClass2.this.val$downloadInfo.getName()), 1);
                                }
                                r3.dismiss();
                                AnonymousClass2.this.val$mainDialog.dismiss();
                                if (f30.m5275(IDMDownloadListener.this).f11147) {
                                    IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                                }
                            }
                        };
                    } else {
                        if (r3.length <= 4 || mi1Var2.m7286() != 3) {
                            mi1Var2.dismiss();
                            AnonymousClass2.this.val$mainDialog.dismiss();
                            if (f30.m5275(IDMDownloadListener.this).f11147) {
                                IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                                return;
                            }
                            return;
                        }
                        anonymousClass1 = new kr0(IDMDownloadListener.this.mLightningView.getAppActivity()) { // from class: acr.browser.lightning.view.IDMDownloadListener.11.2.5.2
                            final /* synthetic */ mi1 val$dialog;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public C00182(Activity activity, mi1 mi1Var2) {
                                super(activity);
                                r3 = mi1Var2;
                            }

                            @Override // i.xg0
                            public Void doInBackground() {
                                t80.m9252().m9257().m7447(AnonymousClass2.this.existingDownload.f17336, AnonymousClass2.this.val$downloadInfo, null);
                                DownloadService.m10557(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass2.this.existingDownload.f17336, Boolean.valueOf(AnonymousClass2.this.val$downloadInfo.isSystemDownload()));
                                return null;
                            }

                            @Override // i.kr0, i.xg0
                            public void onPostExecute(Void r4) {
                                super.onPostExecute(r4);
                                if (!f30.m5275(IDMDownloadListener.this).f11030) {
                                    d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.downloading_file, AnonymousClass2.this.val$downloadInfo.getName()), 1);
                                }
                                r3.dismiss();
                                AnonymousClass2.this.val$mainDialog.dismiss();
                                if (f30.m5275(IDMDownloadListener.this).f11147) {
                                    IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                                }
                            }
                        };
                    }
                    anonymousClass1.execute();
                }
            }

            /* compiled from: RBMods */
            /* renamed from: acr.browser.lightning.view.IDMDownloadListener$11$2$6 */
            /* loaded from: classes.dex */
            public class AnonymousClass6 extends kr0 {
                final /* synthetic */ mi1 val$dialog110;
                final /* synthetic */ DownloadInfo val$downloadInfo;
                final /* synthetic */ mi1 val$mainDialog;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass6(Activity activity, DownloadInfo downloadInfo, mi1 mi1Var, mi1 mi1Var2) {
                    super(activity);
                    r3 = downloadInfo;
                    r4 = mi1Var;
                    r5 = mi1Var2;
                }

                @Override // i.xg0
                public Void doInBackground() {
                    DownloadInfo downloadInfo = r3;
                    IDMDownloadListener.this.mLightningView.getAppActivity();
                    downloadInfo.setName(d43.m4506(r3, true));
                    try {
                        t80.m9252().m9258(r3.getUUID());
                    } catch (Throwable unused) {
                    }
                    DownloadService.m10560(IDMDownloadListener.this.mLightningView.getAppActivity(), r3, true);
                    return null;
                }

                @Override // i.kr0, i.xg0
                public void onPostExecute(Void r4) {
                    super.onPostExecute(r4);
                    if (!f30.m5275(IDMDownloadListener.this).f11030) {
                        d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.downloading_file, r3.getName()), 1);
                    }
                    r4.dismiss();
                    r5.dismiss();
                    if (f30.m5275(IDMDownloadListener.this).f11147) {
                        IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                    }
                }
            }

            /* compiled from: RBMods */
            /* renamed from: acr.browser.lightning.view.IDMDownloadListener$11$2$7 */
            /* loaded from: classes.dex */
            public class AnonymousClass7 extends kr0 {
                final /* synthetic */ mi1 val$dialog110;
                final /* synthetic */ DownloadInfo val$downloadInfo;
                final /* synthetic */ mi1 val$mainDialog;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass7(Activity activity, DownloadInfo downloadInfo, mi1 mi1Var, mi1 mi1Var2) {
                    super(activity);
                    r3 = downloadInfo;
                    r4 = mi1Var;
                    r5 = mi1Var2;
                }

                @Override // i.xg0
                public Void doInBackground() {
                    t80.m9252().m9257().m7447(AnonymousClass2.this.existingDownload.f17336, r3, null);
                    DownloadService.m10557(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass2.this.existingDownload.f17336, Boolean.valueOf(r3.isSystemDownload()));
                    return null;
                }

                @Override // i.kr0, i.xg0
                public void onPostExecute(Void r4) {
                    super.onPostExecute(r4);
                    if (!f30.m5275(IDMDownloadListener.this).f11030) {
                        d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.downloading_file, r3.getName()), 1);
                    }
                    r4.dismiss();
                    r5.dismiss();
                    if (f30.m5275(IDMDownloadListener.this).f11147) {
                        IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                    }
                }
            }

            /* compiled from: RBMods */
            /* renamed from: acr.browser.lightning.view.IDMDownloadListener$11$2$8 */
            /* loaded from: classes.dex */
            public class AnonymousClass8 extends kr0 {
                public AnonymousClass8(Activity activity) {
                    super(activity);
                }

                @Override // i.xg0
                public Void doInBackground() {
                    try {
                        t80.m9252().m9258(AnonymousClass2.this.val$downloadInfo.getUUID());
                    } catch (Throwable unused) {
                    }
                    AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                    DownloadInfo downloadInfo = anonymousClass2.val$downloadInfo;
                    IDMDownloadListener.this.mLightningView.getAppActivity();
                    downloadInfo.setName(d43.m4506(AnonymousClass2.this.val$downloadInfo, false));
                    DownloadService.m10560(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass2.this.val$downloadInfo, true);
                    return null;
                }

                @Override // i.kr0, i.xg0
                public void onPostExecute(Void r4) {
                    super.onPostExecute(r4);
                    if (!f30.m5275(IDMDownloadListener.this).f11030) {
                        d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.downloading_file, AnonymousClass2.this.val$downloadInfo.getName()), 1);
                    }
                    AnonymousClass2.this.val$dialog.dismiss();
                    if (f30.m5275(IDMDownloadListener.this).f11147) {
                        IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(Activity activity, boolean z, DownloadInfo downloadInfo, String str, String str2, MaterialEditText materialEditText, FileNameView fileNameView, CheckBox checkBox, CheckBox checkBox2, CheckBox checkBox3, CheckBox checkBox4, CheckBox checkBox5, SeekBar seekBar, SeekBar seekBar2, SeekBar seekBar3, CheckBox checkBox6, boolean z2, CheckBox checkBox7, mi1 mi1Var, mi1 mi1Var2, DownloadInfo downloadInfo2) {
                super(activity, z, -1);
                this.val$downloadInfo = downloadInfo;
                this.val$loc = str;
                this.val$linkStr = str2;
                this.val$link = materialEditText;
                this.val$file_name_layout = fileNameView;
                this.val$wifi = checkBox;
                this.val$retry = checkBox2;
                this.val$cbAdvanceDownload = checkBox3;
                this.val$cbDisableFileMove = checkBox4;
                this.val$proxy = checkBox5;
                this.val$threadNum = seekBar;
                this.val$speed = seekBar2;
                this.val$upSpeed = seekBar3;
                this.val$sequential = checkBox6;
                this.val$existing = z2;
                this.val$systemDownloadManager = checkBox7;
                this.val$mainDialog = mi1Var;
                this.val$dialog = mi1Var2;
                this.val$mDownloadInfo = downloadInfo2;
                this.locationNotExists = false;
                this.locationNotWritable = false;
                this.urlExists = false;
                this.fileExists = false;
                this.fileExistsInStorage = false;
                this.existingDownload = new zi2();
            }

            public /* synthetic */ void lambda$onPostExecute$0(DownloadInfo downloadInfo, mi1 mi1Var) {
                new kr0(IDMDownloadListener.this.mLightningView.getAppActivity()) { // from class: acr.browser.lightning.view.IDMDownloadListener.11.2.1
                    final /* synthetic */ DownloadInfo val$downloadInfo;
                    final /* synthetic */ mi1 val$mainDialog;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(Activity activity, DownloadInfo downloadInfo2, mi1 mi1Var2) {
                        super(activity);
                        r3 = downloadInfo2;
                        r4 = mi1Var2;
                    }

                    @Override // i.xg0
                    public Void doInBackground() {
                        boolean z;
                        ArrayList arrayList = new ArrayList();
                        if (AnonymousClass2.this.existingTorrentDownloadInfo.getTorrent().getNewTrackers() != null) {
                            Collections.addAll(arrayList, AnonymousClass2.this.existingTorrentDownloadInfo.getTorrent().getNewTrackers());
                        }
                        String[] newTrackers = r3.isTorrent() ? r3.getTorrent().getNewTrackers() : null;
                        if (newTrackers == null || newTrackers.length == 0) {
                            newTrackers = r3.getTempTrackers();
                        }
                        if (newTrackers != null) {
                            z = false;
                            for (String str : newTrackers) {
                                if (!d43.m4749(str) && !str.equalsIgnoreCase("REMOVE") && !str.equalsIgnoreCase("ADD") && !arrayList.contains(str)) {
                                    arrayList.add(str);
                                    z = true;
                                }
                            }
                        } else {
                            z = false;
                        }
                        if (z) {
                            AnonymousClass2.this.existingTorrentDownloadInfo.getTorrent().setNewTrackers((String[]) arrayList.toArray(new String[0]));
                        }
                        try {
                            t80.m9252().m9258(r3.getUUID());
                        } catch (Throwable unused) {
                        }
                        t80.m9252().m9257().m7419(AnonymousClass2.this.existingTorrentDownloadInfo);
                        DownloadService.m10560(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass2.this.existingTorrentDownloadInfo, false);
                        return null;
                    }

                    @Override // i.kr0, i.xg0
                    public void onPostExecute(Void r4) {
                        super.onPostExecute(r4);
                        if (!f30.m5275(IDMDownloadListener.this).f11030) {
                            d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.trackers_added_x, AnonymousClass2.this.existingTorrentDownloadInfo.getName()), 1);
                        }
                        r4.dismiss();
                        if (f30.m5275(IDMDownloadListener.this).f11147) {
                            IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                        }
                    }
                }.execute();
            }

            public /* synthetic */ void lambda$onPostExecute$2(mi1 mi1Var, mi1 mi1Var2, m30 m30Var) {
                new kr0(IDMDownloadListener.this.mLightningView.getAppActivity()) { // from class: acr.browser.lightning.view.IDMDownloadListener.11.2.2
                    final /* synthetic */ mi1 val$mainDialog;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C00172(Activity activity, mi1 mi1Var3) {
                        super(activity);
                        r3 = mi1Var3;
                    }

                    @Override // i.xg0
                    public Void doInBackground() {
                        DownloadService.m10560(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass2.this.existingTorrentDownloadInfo, true);
                        return null;
                    }

                    @Override // i.kr0, i.xg0
                    public void onPostExecute(Void r4) {
                        super.onPostExecute(r4);
                        if (!f30.m5275(IDMDownloadListener.this).f11030) {
                            d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.downloading_file, AnonymousClass2.this.existingTorrentDownloadInfo.getName()), 1);
                        }
                        r3.dismiss();
                        if (f30.m5275(IDMDownloadListener.this).f11147) {
                            IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                        }
                    }
                }.execute();
            }

            public void lambda$onPostExecute$3() {
                if (f30.m5275(IDMDownloadListener.this).f11147) {
                    IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                }
            }

            public /* synthetic */ void lambda$onPostExecute$4(DownloadInfo downloadInfo, mi1 mi1Var, Dialog dialog) {
                new kr0(IDMDownloadListener.this.mLightningView.getAppActivity()) { // from class: acr.browser.lightning.view.IDMDownloadListener.11.2.4
                    final /* synthetic */ Dialog val$arg;
                    final /* synthetic */ DownloadInfo val$downloadInfo;
                    final /* synthetic */ mi1 val$mainDialog;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass4(Activity activity, DownloadInfo downloadInfo2, Dialog dialog2, mi1 mi1Var2) {
                        super(activity);
                        r3 = downloadInfo2;
                        r4 = dialog2;
                        r5 = mi1Var2;
                    }

                    @Override // i.xg0
                    public Void doInBackground() {
                        DownloadInfo downloadInfo2 = r3;
                        IDMDownloadListener.this.mLightningView.getAppActivity();
                        downloadInfo2.setName(d43.m4506(r3, true));
                        try {
                            t80.m9252().m9258(r3.getUUID());
                        } catch (Throwable unused) {
                        }
                        DownloadService.m10560(IDMDownloadListener.this.mLightningView.getAppActivity(), r3, true);
                        return null;
                    }

                    @Override // i.kr0, i.xg0
                    public void onPostExecute(Void r4) {
                        super.onPostExecute(r4);
                        if (!f30.m5275(IDMDownloadListener.this).f11030) {
                            d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.downloading_file, r3.getName()), 1);
                        }
                        Dialog dialog2 = r4;
                        if (dialog2 != null) {
                            dialog2.dismiss();
                        }
                        r5.dismiss();
                        if (f30.m5275(IDMDownloadListener.this).f11147) {
                            IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                        }
                    }
                }.execute();
            }

            public static /* synthetic */ boolean lambda$onPostExecute$5(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
                return false;
            }

            public static /* synthetic */ void lambda$onPostExecute$6(FileNameView fileNameView, mi1 mi1Var, m30 m30Var) {
                mi1Var.dismiss();
                fileNameView.requestFocusName();
            }

            public static /* synthetic */ boolean lambda$onPostExecute$7(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
                return false;
            }

            public void lambda$onPostExecute$8(DownloadInfo downloadInfo, mi1 mi1Var, mi1 mi1Var2, m30 m30Var) {
                xg0 anonymousClass7;
                if (mi1Var2.m7286() == 0) {
                    anonymousClass7 = new kr0(IDMDownloadListener.this.mLightningView.getAppActivity()) { // from class: acr.browser.lightning.view.IDMDownloadListener.11.2.6
                        final /* synthetic */ mi1 val$dialog110;
                        final /* synthetic */ DownloadInfo val$downloadInfo;
                        final /* synthetic */ mi1 val$mainDialog;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass6(Activity activity, DownloadInfo downloadInfo2, mi1 mi1Var22, mi1 mi1Var3) {
                            super(activity);
                            r3 = downloadInfo2;
                            r4 = mi1Var22;
                            r5 = mi1Var3;
                        }

                        @Override // i.xg0
                        public Void doInBackground() {
                            DownloadInfo downloadInfo2 = r3;
                            IDMDownloadListener.this.mLightningView.getAppActivity();
                            downloadInfo2.setName(d43.m4506(r3, true));
                            try {
                                t80.m9252().m9258(r3.getUUID());
                            } catch (Throwable unused) {
                            }
                            DownloadService.m10560(IDMDownloadListener.this.mLightningView.getAppActivity(), r3, true);
                            return null;
                        }

                        @Override // i.kr0, i.xg0
                        public void onPostExecute(Void r4) {
                            super.onPostExecute(r4);
                            if (!f30.m5275(IDMDownloadListener.this).f11030) {
                                d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.downloading_file, r3.getName()), 1);
                            }
                            r4.dismiss();
                            r5.dismiss();
                            if (f30.m5275(IDMDownloadListener.this).f11147) {
                                IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                            }
                        }
                    };
                } else {
                    if (mi1Var22.m7286() != 1) {
                        mi1Var22.dismiss();
                        mi1Var3.dismiss();
                        if (f30.m5275(IDMDownloadListener.this).f11147) {
                            IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                            return;
                        }
                        return;
                    }
                    anonymousClass7 = new kr0(IDMDownloadListener.this.mLightningView.getAppActivity()) { // from class: acr.browser.lightning.view.IDMDownloadListener.11.2.7
                        final /* synthetic */ mi1 val$dialog110;
                        final /* synthetic */ DownloadInfo val$downloadInfo;
                        final /* synthetic */ mi1 val$mainDialog;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass7(Activity activity, DownloadInfo downloadInfo2, mi1 mi1Var22, mi1 mi1Var3) {
                            super(activity);
                            r3 = downloadInfo2;
                            r4 = mi1Var22;
                            r5 = mi1Var3;
                        }

                        @Override // i.xg0
                        public Void doInBackground() {
                            t80.m9252().m9257().m7447(AnonymousClass2.this.existingDownload.f17336, r3, null);
                            DownloadService.m10557(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass2.this.existingDownload.f17336, Boolean.valueOf(r3.isSystemDownload()));
                            return null;
                        }

                        @Override // i.kr0, i.xg0
                        public void onPostExecute(Void r4) {
                            super.onPostExecute(r4);
                            if (!f30.m5275(IDMDownloadListener.this).f11030) {
                                d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.downloading_file, r3.getName()), 1);
                            }
                            r4.dismiss();
                            r5.dismiss();
                            if (f30.m5275(IDMDownloadListener.this).f11147) {
                                IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                            }
                        }
                    };
                }
                anonymousClass7.execute();
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x00b6, code lost:
            
                if (((i.mz) r0.f13863).m7448(r5.val$downloadInfo.getUri()) == false) goto L45;
             */
            @Override // i.xg0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Void doInBackground() {
                lx0 lx0Var = new lx0(this.val$loc);
                lx0Var.m7027();
                boolean z = true;
                if (!lx0Var.m7005()) {
                    this.locationNotWritable = true;
                    return null;
                }
                if (!lx0Var.m7014()) {
                    this.locationNotExists = true;
                    return null;
                }
                if (this.val$downloadInfo.isTorrent() && d43.f4106.get()) {
                    mz m9257 = t80.m9252().m9257();
                    DownloadInfo m7709 = ((om2) m9257.f9939).m7709(this.val$downloadInfo.getTorrent().getHash());
                    this.existingTorrentDownloadInfo = m7709;
                    if (m7709 != null) {
                        m7709.setWifiOnly(this.val$downloadInfo.isWifiOnly());
                        this.existingTorrentDownloadInfo.setRetry(this.val$downloadInfo.isRetry());
                        this.existingTorrentDownloadInfo.setMoveFile(this.val$downloadInfo.isMoveFile());
                        this.existingTorrentDownloadInfo.setProxy(this.val$downloadInfo.isProxy());
                        this.existingTorrentDownloadInfo.setDownLimit(this.val$downloadInfo.getDownLimitReal());
                        this.existingTorrentDownloadInfo.setUpLimit(this.val$downloadInfo.getUpLimitReal());
                        this.existingTorrentDownloadInfo.getTorrent().setSequential(this.val$downloadInfo.getTorrent().isSequential());
                    }
                } else {
                    if (!this.val$existing) {
                        t80 m9252 = t80.m9252();
                    }
                    z = false;
                    this.urlExists = z;
                    DownloadInfo downloadInfo = this.val$downloadInfo;
                    this.fileExists = downloadInfo.fileExists(this.existingDownload, downloadInfo.getLength());
                    this.fileExistsInStorage = d43.m4423(this.val$downloadInfo.getFile());
                }
                return null;
            }

            /* JADX WARN: Removed duplicated region for block: B:48:0x01d1  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x0205  */
            @Override // i.kr0, i.xg0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onPostExecute(Void r20) {
                xg0 anonymousClass8;
                ei1 onPositive;
                char c;
                CharSequence charSequence;
                char c2;
                boolean z;
                String[] strArr;
                ei1 title;
                Activity appActivity;
                int i2;
                super.onPostExecute(r20);
                if (!this.locationNotWritable && !this.locationNotExists) {
                    IDMDownloadListener.applySystemDownloadManagerSelection(this.val$downloadInfo, this.val$systemDownloadManager.isChecked());
                }
                if (this.locationNotWritable) {
                    title = new ei1(IDMDownloadListener.this.mLightningView.getAppActivity()).title(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.title_error) + "!");
                    appActivity = IDMDownloadListener.this.mLightningView.getAppActivity();
                    i2 = R.string.write_access_denied_use_other_location;
                } else {
                    if (!this.locationNotExists) {
                        DownloadInfo downloadInfo = this.existingTorrentDownloadInfo;
                        DownloadInfo downloadInfo2 = this.val$downloadInfo;
                        if (downloadInfo == null) {
                            if (downloadInfo2.isTorrent() && d43.f4106.get()) {
                                anonymousClass8 = new kr0(IDMDownloadListener.this.mLightningView.getAppActivity()) { // from class: acr.browser.lightning.view.IDMDownloadListener.11.2.3
                                    public AnonymousClass3(Activity activity) {
                                        super(activity);
                                    }

                                    @Override // i.xg0
                                    public Void doInBackground() {
                                        try {
                                            t80.m9252().m9258(AnonymousClass2.this.val$downloadInfo.getUUID());
                                        } catch (Throwable unused) {
                                        }
                                        t80.m9252().m9257().m7419(AnonymousClass2.this.val$downloadInfo);
                                        DownloadService.m10560(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass2.this.val$downloadInfo, false);
                                        return null;
                                    }

                                    @Override // i.kr0, i.xg0
                                    public void onPostExecute(Void r4) {
                                        super.onPostExecute(r4);
                                        if (!f30.m5275(IDMDownloadListener.this).f11030) {
                                            d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.downloading_file, AnonymousClass2.this.val$downloadInfo.getName()), 1);
                                        }
                                        AnonymousClass2.this.val$dialog.dismiss();
                                        if (f30.m5275(IDMDownloadListener.this).f11147) {
                                            IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                                        }
                                    }
                                };
                            } else {
                                if (this.urlExists) {
                                    idm.internet.download.manager.a.m10893(this.val$dialog, true, this.val$downloadInfo, null, this.fileExistsInStorage, false, false, true, true, new f(this, 1), true, false);
                                    return;
                                }
                                if (this.fileExists) {
                                    DownloadInfo downloadInfo3 = this.val$downloadInfo;
                                    g gVar = new g(this, downloadInfo3, this.val$mainDialog, 1);
                                    zi2 zi2Var = this.existingDownload;
                                    if (zi2Var != null) {
                                        c2 = 1;
                                        c = 1;
                                        charSequence = ": ";
                                        if (zi2Var.m10369(this.val$mDownloadInfo, downloadInfo3.getLength())) {
                                            z = true;
                                            if (z && f30.m5275(IDMDownloadListener.this).f11049) {
                                                gVar.mo1159(null);
                                                return;
                                            }
                                            AnonymousClass11 anonymousClass11 = AnonymousClass11.this;
                                            if (z) {
                                                strArr = new String[4];
                                                strArr[0] = f30.m5271(IDMDownloadListener.this, R.string.add_numbered_file);
                                                strArr[c2] = f30.m5271(IDMDownloadListener.this, R.string.overwrite_file);
                                                strArr[2] = f30.m5271(IDMDownloadListener.this, R.string.overwrite_file_remove_download);
                                                strArr[3] = f30.m5271(IDMDownloadListener.this, R.string.action_cancel);
                                            } else {
                                                strArr = new String[5];
                                                strArr[0] = f30.m5271(IDMDownloadListener.this, R.string.add_numbered_file);
                                                strArr[c2] = f30.m5271(IDMDownloadListener.this, R.string.overwrite_file);
                                                strArr[2] = f30.m5271(IDMDownloadListener.this, R.string.overwrite_file_remove_download);
                                                strArr[3] = f30.m5271(IDMDownloadListener.this, R.string.update_existing_link);
                                                strArr[4] = f30.m5271(IDMDownloadListener.this, R.string.action_cancel);
                                            }
                                            ei1 title2 = new ei1(IDMDownloadListener.this.mLightningView.getAppActivity()).canceledOnTouchOutside(false).title(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.file_exists));
                                            CharSequence[] charSequenceArr = new CharSequence[3];
                                            charSequenceArr[0] = f30.m5271(IDMDownloadListener.this, R.string.file_name);
                                            CharSequence m4327 = d43.m4327(this.existingDownload.f17335);
                                            charSequenceArr[c] = charSequence;
                                            charSequenceArr[2] = m4327;
                                            onPositive = title2.content(TextUtils.concat(charSequenceArr)).items(strArr).itemsCallbackSingleChoice(0, new h(3)).positiveText(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.action_ok)).negativeText(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.action_rename)).onNegative(new i(this.val$file_name_layout, 2)).onPositive(new li1() { // from class: acr.browser.lightning.view.IDMDownloadListener.11.2.5
                                                final /* synthetic */ n9 val$autoRenameRunnable;
                                                final /* synthetic */ String[] val$options;

                                                /* compiled from: RBMods */
                                                /* renamed from: acr.browser.lightning.view.IDMDownloadListener$11$2$5$1 */
                                                /* loaded from: classes.dex */
                                                public class AnonymousClass1 extends kr0 {
                                                    final /* synthetic */ mi1 val$dialog;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    public AnonymousClass1(Activity activity, mi1 mi1Var2) {
                                                        super(activity);
                                                        r3 = mi1Var2;
                                                    }

                                                    @Override // i.xg0
                                                    public Void doInBackground() {
                                                        if (r3.m7286() == 2) {
                                                            t80.m9252().m9257().m7369(AnonymousClass2.this.val$downloadInfo.getDir(), AnonymousClass2.this.val$downloadInfo.getName());
                                                        }
                                                        if (r3.m7286() == 2 || d43.m4520(AnonymousClass2.this.val$downloadInfo)) {
                                                            d43.m4405(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass2.this.val$downloadInfo, true);
                                                        }
                                                        try {
                                                            t80.m9252().m9258(AnonymousClass2.this.val$downloadInfo.getUUID());
                                                        } catch (Throwable unused) {
                                                        }
                                                        DownloadService.m10560(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass2.this.val$downloadInfo, true);
                                                        return null;
                                                    }

                                                    @Override // i.kr0, i.xg0
                                                    public void onPostExecute(Void r4) {
                                                        super.onPostExecute(r4);
                                                        if (!f30.m5275(IDMDownloadListener.this).f11030) {
                                                            d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.downloading_file, AnonymousClass2.this.val$downloadInfo.getName()), 1);
                                                        }
                                                        r3.dismiss();
                                                        AnonymousClass2.this.val$mainDialog.dismiss();
                                                        if (f30.m5275(IDMDownloadListener.this).f11147) {
                                                            IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                                                        }
                                                    }
                                                }

                                                /* compiled from: RBMods */
                                                /* renamed from: acr.browser.lightning.view.IDMDownloadListener$11$2$5$2 */
                                                /* loaded from: classes.dex */
                                                public class C00182 extends kr0 {
                                                    final /* synthetic */ mi1 val$dialog;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    public C00182(Activity activity, mi1 mi1Var2) {
                                                        super(activity);
                                                        r3 = mi1Var2;
                                                    }

                                                    @Override // i.xg0
                                                    public Void doInBackground() {
                                                        t80.m9252().m9257().m7447(AnonymousClass2.this.existingDownload.f17336, AnonymousClass2.this.val$downloadInfo, null);
                                                        DownloadService.m10557(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass2.this.existingDownload.f17336, Boolean.valueOf(AnonymousClass2.this.val$downloadInfo.isSystemDownload()));
                                                        return null;
                                                    }

                                                    @Override // i.kr0, i.xg0
                                                    public void onPostExecute(Void r4) {
                                                        super.onPostExecute(r4);
                                                        if (!f30.m5275(IDMDownloadListener.this).f11030) {
                                                            d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.downloading_file, AnonymousClass2.this.val$downloadInfo.getName()), 1);
                                                        }
                                                        r3.dismiss();
                                                        AnonymousClass2.this.val$mainDialog.dismiss();
                                                        if (f30.m5275(IDMDownloadListener.this).f11147) {
                                                            IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                                                        }
                                                    }
                                                }

                                                public AnonymousClass5(n9 gVar2, String[] strArr2) {
                                                    r2 = gVar2;
                                                    r3 = strArr2;
                                                }

                                                @Override // i.li1
                                                public void onClick(mi1 mi1Var2, m30 m30Var) {
                                                    xg0 anonymousClass1;
                                                    if (mi1Var2.m7286() == 0) {
                                                        r2.mo1159(mi1Var2);
                                                        return;
                                                    }
                                                    if (mi1Var2.m7286() == 1 || mi1Var2.m7286() == 2) {
                                                        anonymousClass1 = new kr0(IDMDownloadListener.this.mLightningView.getAppActivity()) { // from class: acr.browser.lightning.view.IDMDownloadListener.11.2.5.1
                                                            final /* synthetic */ mi1 val$dialog;

                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            public AnonymousClass1(Activity activity, mi1 mi1Var22) {
                                                                super(activity);
                                                                r3 = mi1Var22;
                                                            }

                                                            @Override // i.xg0
                                                            public Void doInBackground() {
                                                                if (r3.m7286() == 2) {
                                                                    t80.m9252().m9257().m7369(AnonymousClass2.this.val$downloadInfo.getDir(), AnonymousClass2.this.val$downloadInfo.getName());
                                                                }
                                                                if (r3.m7286() == 2 || d43.m4520(AnonymousClass2.this.val$downloadInfo)) {
                                                                    d43.m4405(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass2.this.val$downloadInfo, true);
                                                                }
                                                                try {
                                                                    t80.m9252().m9258(AnonymousClass2.this.val$downloadInfo.getUUID());
                                                                } catch (Throwable unused) {
                                                                }
                                                                DownloadService.m10560(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass2.this.val$downloadInfo, true);
                                                                return null;
                                                            }

                                                            @Override // i.kr0, i.xg0
                                                            public void onPostExecute(Void r4) {
                                                                super.onPostExecute(r4);
                                                                if (!f30.m5275(IDMDownloadListener.this).f11030) {
                                                                    d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.downloading_file, AnonymousClass2.this.val$downloadInfo.getName()), 1);
                                                                }
                                                                r3.dismiss();
                                                                AnonymousClass2.this.val$mainDialog.dismiss();
                                                                if (f30.m5275(IDMDownloadListener.this).f11147) {
                                                                    IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                                                                }
                                                            }
                                                        };
                                                    } else {
                                                        if (r3.length <= 4 || mi1Var22.m7286() != 3) {
                                                            mi1Var22.dismiss();
                                                            AnonymousClass2.this.val$mainDialog.dismiss();
                                                            if (f30.m5275(IDMDownloadListener.this).f11147) {
                                                                IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        anonymousClass1 = new kr0(IDMDownloadListener.this.mLightningView.getAppActivity()) { // from class: acr.browser.lightning.view.IDMDownloadListener.11.2.5.2
                                                            final /* synthetic */ mi1 val$dialog;

                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            public C00182(Activity activity, mi1 mi1Var22) {
                                                                super(activity);
                                                                r3 = mi1Var22;
                                                            }

                                                            @Override // i.xg0
                                                            public Void doInBackground() {
                                                                t80.m9252().m9257().m7447(AnonymousClass2.this.existingDownload.f17336, AnonymousClass2.this.val$downloadInfo, null);
                                                                DownloadService.m10557(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass2.this.existingDownload.f17336, Boolean.valueOf(AnonymousClass2.this.val$downloadInfo.isSystemDownload()));
                                                                return null;
                                                            }

                                                            @Override // i.kr0, i.xg0
                                                            public void onPostExecute(Void r4) {
                                                                super.onPostExecute(r4);
                                                                if (!f30.m5275(IDMDownloadListener.this).f11030) {
                                                                    d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.downloading_file, AnonymousClass2.this.val$downloadInfo.getName()), 1);
                                                                }
                                                                r3.dismiss();
                                                                AnonymousClass2.this.val$mainDialog.dismiss();
                                                                if (f30.m5275(IDMDownloadListener.this).f11147) {
                                                                    IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                                                                }
                                                            }
                                                        };
                                                    }
                                                    anonymousClass1.execute();
                                                }
                                            });
                                        }
                                    } else {
                                        c = 1;
                                        charSequence = ": ";
                                        c2 = 1;
                                    }
                                    z = false;
                                    if (z) {
                                    }
                                    AnonymousClass11 anonymousClass112 = AnonymousClass11.this;
                                    if (z) {
                                    }
                                    ei1 title22 = new ei1(IDMDownloadListener.this.mLightningView.getAppActivity()).canceledOnTouchOutside(false).title(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.file_exists));
                                    CharSequence[] charSequenceArr2 = new CharSequence[3];
                                    charSequenceArr2[0] = f30.m5271(IDMDownloadListener.this, R.string.file_name);
                                    CharSequence m43272 = d43.m4327(this.existingDownload.f17335);
                                    charSequenceArr2[c] = charSequence;
                                    charSequenceArr2[2] = m43272;
                                    onPositive = title22.content(TextUtils.concat(charSequenceArr2)).items(strArr2).itemsCallbackSingleChoice(0, new h(3)).positiveText(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.action_ok)).negativeText(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.action_rename)).onNegative(new i(this.val$file_name_layout, 2)).onPositive(new li1() { // from class: acr.browser.lightning.view.IDMDownloadListener.11.2.5
                                        final /* synthetic */ n9 val$autoRenameRunnable;
                                        final /* synthetic */ String[] val$options;

                                        /* compiled from: RBMods */
                                        /* renamed from: acr.browser.lightning.view.IDMDownloadListener$11$2$5$1 */
                                        /* loaded from: classes.dex */
                                        public class AnonymousClass1 extends kr0 {
                                            final /* synthetic */ mi1 val$dialog;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            public AnonymousClass1(Activity activity, mi1 mi1Var22) {
                                                super(activity);
                                                r3 = mi1Var22;
                                            }

                                            @Override // i.xg0
                                            public Void doInBackground() {
                                                if (r3.m7286() == 2) {
                                                    t80.m9252().m9257().m7369(AnonymousClass2.this.val$downloadInfo.getDir(), AnonymousClass2.this.val$downloadInfo.getName());
                                                }
                                                if (r3.m7286() == 2 || d43.m4520(AnonymousClass2.this.val$downloadInfo)) {
                                                    d43.m4405(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass2.this.val$downloadInfo, true);
                                                }
                                                try {
                                                    t80.m9252().m9258(AnonymousClass2.this.val$downloadInfo.getUUID());
                                                } catch (Throwable unused) {
                                                }
                                                DownloadService.m10560(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass2.this.val$downloadInfo, true);
                                                return null;
                                            }

                                            @Override // i.kr0, i.xg0
                                            public void onPostExecute(Void r4) {
                                                super.onPostExecute(r4);
                                                if (!f30.m5275(IDMDownloadListener.this).f11030) {
                                                    d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.downloading_file, AnonymousClass2.this.val$downloadInfo.getName()), 1);
                                                }
                                                r3.dismiss();
                                                AnonymousClass2.this.val$mainDialog.dismiss();
                                                if (f30.m5275(IDMDownloadListener.this).f11147) {
                                                    IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                                                }
                                            }
                                        }

                                        /* compiled from: RBMods */
                                        /* renamed from: acr.browser.lightning.view.IDMDownloadListener$11$2$5$2 */
                                        /* loaded from: classes.dex */
                                        public class C00182 extends kr0 {
                                            final /* synthetic */ mi1 val$dialog;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            public C00182(Activity activity, mi1 mi1Var22) {
                                                super(activity);
                                                r3 = mi1Var22;
                                            }

                                            @Override // i.xg0
                                            public Void doInBackground() {
                                                t80.m9252().m9257().m7447(AnonymousClass2.this.existingDownload.f17336, AnonymousClass2.this.val$downloadInfo, null);
                                                DownloadService.m10557(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass2.this.existingDownload.f17336, Boolean.valueOf(AnonymousClass2.this.val$downloadInfo.isSystemDownload()));
                                                return null;
                                            }

                                            @Override // i.kr0, i.xg0
                                            public void onPostExecute(Void r4) {
                                                super.onPostExecute(r4);
                                                if (!f30.m5275(IDMDownloadListener.this).f11030) {
                                                    d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.downloading_file, AnonymousClass2.this.val$downloadInfo.getName()), 1);
                                                }
                                                r3.dismiss();
                                                AnonymousClass2.this.val$mainDialog.dismiss();
                                                if (f30.m5275(IDMDownloadListener.this).f11147) {
                                                    IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                                                }
                                            }
                                        }

                                        public AnonymousClass5(n9 gVar2, String[] strArr2) {
                                            r2 = gVar2;
                                            r3 = strArr2;
                                        }

                                        @Override // i.li1
                                        public void onClick(mi1 mi1Var22, m30 m30Var) {
                                            xg0 anonymousClass1;
                                            if (mi1Var22.m7286() == 0) {
                                                r2.mo1159(mi1Var22);
                                                return;
                                            }
                                            if (mi1Var22.m7286() == 1 || mi1Var22.m7286() == 2) {
                                                anonymousClass1 = new kr0(IDMDownloadListener.this.mLightningView.getAppActivity()) { // from class: acr.browser.lightning.view.IDMDownloadListener.11.2.5.1
                                                    final /* synthetic */ mi1 val$dialog;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    public AnonymousClass1(Activity activity, mi1 mi1Var222) {
                                                        super(activity);
                                                        r3 = mi1Var222;
                                                    }

                                                    @Override // i.xg0
                                                    public Void doInBackground() {
                                                        if (r3.m7286() == 2) {
                                                            t80.m9252().m9257().m7369(AnonymousClass2.this.val$downloadInfo.getDir(), AnonymousClass2.this.val$downloadInfo.getName());
                                                        }
                                                        if (r3.m7286() == 2 || d43.m4520(AnonymousClass2.this.val$downloadInfo)) {
                                                            d43.m4405(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass2.this.val$downloadInfo, true);
                                                        }
                                                        try {
                                                            t80.m9252().m9258(AnonymousClass2.this.val$downloadInfo.getUUID());
                                                        } catch (Throwable unused) {
                                                        }
                                                        DownloadService.m10560(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass2.this.val$downloadInfo, true);
                                                        return null;
                                                    }

                                                    @Override // i.kr0, i.xg0
                                                    public void onPostExecute(Void r4) {
                                                        super.onPostExecute(r4);
                                                        if (!f30.m5275(IDMDownloadListener.this).f11030) {
                                                            d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.downloading_file, AnonymousClass2.this.val$downloadInfo.getName()), 1);
                                                        }
                                                        r3.dismiss();
                                                        AnonymousClass2.this.val$mainDialog.dismiss();
                                                        if (f30.m5275(IDMDownloadListener.this).f11147) {
                                                            IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                                                        }
                                                    }
                                                };
                                            } else {
                                                if (r3.length <= 4 || mi1Var222.m7286() != 3) {
                                                    mi1Var222.dismiss();
                                                    AnonymousClass2.this.val$mainDialog.dismiss();
                                                    if (f30.m5275(IDMDownloadListener.this).f11147) {
                                                        IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                anonymousClass1 = new kr0(IDMDownloadListener.this.mLightningView.getAppActivity()) { // from class: acr.browser.lightning.view.IDMDownloadListener.11.2.5.2
                                                    final /* synthetic */ mi1 val$dialog;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    public C00182(Activity activity, mi1 mi1Var222) {
                                                        super(activity);
                                                        r3 = mi1Var222;
                                                    }

                                                    @Override // i.xg0
                                                    public Void doInBackground() {
                                                        t80.m9252().m9257().m7447(AnonymousClass2.this.existingDownload.f17336, AnonymousClass2.this.val$downloadInfo, null);
                                                        DownloadService.m10557(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass2.this.existingDownload.f17336, Boolean.valueOf(AnonymousClass2.this.val$downloadInfo.isSystemDownload()));
                                                        return null;
                                                    }

                                                    @Override // i.kr0, i.xg0
                                                    public void onPostExecute(Void r4) {
                                                        super.onPostExecute(r4);
                                                        if (!f30.m5275(IDMDownloadListener.this).f11030) {
                                                            d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.downloading_file, AnonymousClass2.this.val$downloadInfo.getName()), 1);
                                                        }
                                                        r3.dismiss();
                                                        AnonymousClass2.this.val$mainDialog.dismiss();
                                                        if (f30.m5275(IDMDownloadListener.this).f11147) {
                                                            IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                                                        }
                                                    }
                                                };
                                            }
                                            anonymousClass1.execute();
                                        }
                                    });
                                } else {
                                    zi2 zi2Var2 = this.existingDownload;
                                    if (zi2Var2 == null || !zi2Var2.m10369(this.val$mDownloadInfo, this.val$downloadInfo.getLength())) {
                                        anonymousClass8 = new kr0(IDMDownloadListener.this.mLightningView.getAppActivity()) { // from class: acr.browser.lightning.view.IDMDownloadListener.11.2.8
                                            public AnonymousClass8(Activity activity) {
                                                super(activity);
                                            }

                                            @Override // i.xg0
                                            public Void doInBackground() {
                                                try {
                                                    t80.m9252().m9258(AnonymousClass2.this.val$downloadInfo.getUUID());
                                                } catch (Throwable unused) {
                                                }
                                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                                DownloadInfo downloadInfo4 = anonymousClass2.val$downloadInfo;
                                                IDMDownloadListener.this.mLightningView.getAppActivity();
                                                downloadInfo4.setName(d43.m4506(AnonymousClass2.this.val$downloadInfo, false));
                                                DownloadService.m10560(IDMDownloadListener.this.mLightningView.getAppActivity(), AnonymousClass2.this.val$downloadInfo, true);
                                                return null;
                                            }

                                            @Override // i.kr0, i.xg0
                                            public void onPostExecute(Void r4) {
                                                super.onPostExecute(r4);
                                                if (!f30.m5275(IDMDownloadListener.this).f11030) {
                                                    d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.downloading_file, AnonymousClass2.this.val$downloadInfo.getName()), 1);
                                                }
                                                AnonymousClass2.this.val$dialog.dismiss();
                                                if (f30.m5275(IDMDownloadListener.this).f11147) {
                                                    IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                                                }
                                            }
                                        };
                                    } else {
                                        onPositive = new ei1(IDMDownloadListener.this.mLightningView.getAppActivity()).canceledOnTouchOutside(false).title(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.file_exists)).content(TextUtils.concat(f30.m5271(IDMDownloadListener.this, R.string.file_name), ": ", d43.m4327(this.existingDownload.f17335))).items(f30.m5271(IDMDownloadListener.this, R.string.new_download), f30.m5271(IDMDownloadListener.this, R.string.update_existing_link), f30.m5271(IDMDownloadListener.this, R.string.action_cancel)).itemsCallbackSingleChoice(0, new h(4)).positiveText(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.action_ok)).onPositive(new j(this, this.val$downloadInfo, this.val$mainDialog, 1));
                                    }
                                }
                            }
                            anonymousClass8.execute();
                            return;
                        }
                        c cVar = new c(this, downloadInfo2, this.val$mainDialog, 1);
                        if (f30.m5275(IDMDownloadListener.this).f11128) {
                            cVar.run();
                            return;
                        }
                        onPositive = new ei1(IDMDownloadListener.this.mLightningView.getAppActivity()).cancelable(false).title(R.string.torrent_exists).content(R.string.q_add_trackers).positiveText(R.string.action_yes).negativeText(R.string.action_no).onPositive(new d(cVar, 2)).onNegative(new e(this, this.val$mainDialog, 1));
                        onPositive.show();
                    }
                    title = new ei1(IDMDownloadListener.this.mLightningView.getAppActivity()).title(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.title_error) + "!");
                    appActivity = IDMDownloadListener.this.mLightningView.getAppActivity();
                    i2 = R.string.err_location_not_found;
                }
                onPositive = title.content(appActivity.getString(i2)).positiveText(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.action_ok));
                onPositive.show();
            }

            @Override // i.xg0
            public void onPreExecute() {
                super.onPreExecute();
                this.val$downloadInfo.setDir(this.val$loc);
                if (!d43.m4339(this.val$linkStr, this.val$downloadInfo.getUri())) {
                    this.val$downloadInfo.setInitialUrl(this.val$linkStr);
                }
                this.val$downloadInfo.setUri(this.val$linkStr);
                if (this.val$link.isEnabled() && !TextUtils.isEmpty(this.val$downloadInfo.getTempUri())) {
                    boolean m4273 = d43.m4273(this.val$downloadInfo.getUri(), this.val$downloadInfo.getTempUri());
                    DownloadInfo downloadInfo = this.val$downloadInfo;
                    if (!m4273) {
                        downloadInfo.setLength(0L);
                    } else if (downloadInfo.getLength() == 0) {
                        DownloadInfo downloadInfo2 = this.val$downloadInfo;
                        downloadInfo2.setLength(downloadInfo2.getTempLength());
                    }
                }
                this.val$downloadInfo.setName(d43.m4354(this.val$file_name_layout.getFileNameWithExtension()));
                this.val$downloadInfo.setWifiOnly(this.val$wifi.isChecked());
                this.val$downloadInfo.setRetry(this.val$retry.isChecked());
                this.val$downloadInfo.setAdvanceDownloadMethod(this.val$cbAdvanceDownload.isChecked());
                this.val$downloadInfo.setMoveFile(this.val$cbDisableFileMove.m2625());
                this.val$downloadInfo.setProxy(this.val$proxy.isChecked());
                this.val$downloadInfo.setThreadnum(this.val$threadNum.getProgress() + 1, true);
                this.val$downloadInfo.setDownLimit(d43.m4617(this.val$speed.getProgress(), false));
                if (this.val$downloadInfo.isTorrent() && d43.f4106.get()) {
                    this.val$downloadInfo.setUpLimit(d43.m4617(this.val$upSpeed.getProgress(), true));
                    this.val$downloadInfo.getTorrent().setSequential(this.val$sequential.isChecked());
                }
            }
        }

        /* compiled from: RBMods */
        /* renamed from: acr.browser.lightning.view.IDMDownloadListener$11$3 */
        /* loaded from: classes.dex */
        public class AnonymousClass3 extends DismissListener {
            final /* synthetic */ Runnable val$runnable;

            public AnonymousClass3(Runnable runnable) {
                r2 = runnable;
            }

            @Override // acr.browser.lightning.view.DismissListener
            public void onDialogDismiss(DialogInterface dialogInterface) {
                r2.run();
            }
        }

        public AnonymousClass11(MaterialEditText materialEditText, MaterialEditText materialEditText2, boolean z, DownloadInfo downloadInfo, FileNameView fileNameView, CheckBox checkBox, AtomicBoolean atomicBoolean, String str, ServiceWorkerDownloadBridge.Prepared prepared, boolean z2, mi1 mi1Var, CheckBox checkBox2, CheckBox checkBox3, CheckBox checkBox4, CheckBox checkBox5, SeekBar seekBar, SeekBar seekBar2, SeekBar seekBar3, CheckBox checkBox6, boolean z3, CheckBox checkBox7) {
            this.val$link = materialEditText;
            this.val$location = materialEditText2;
            this.val$isInlineUri = z;
            this.val$downloadInfo = downloadInfo;
            this.val$file_name_layout = fileNameView;
            this.val$cbDisableFileMove = checkBox;
            this.val$blobSaveStarted = atomicBoolean;
            this.val$blobCacheOwner = str;
            this.val$workerDownload = prepared;
            this.val$isBlob = z2;
            this.val$mainDialog = mi1Var;
            this.val$wifi = checkBox2;
            this.val$retry = checkBox3;
            this.val$cbAdvanceDownload = checkBox4;
            this.val$proxy = checkBox5;
            this.val$threadNum = seekBar;
            this.val$speed = seekBar2;
            this.val$upSpeed = seekBar3;
            this.val$sequential = checkBox6;
            this.val$existing = z3;
            this.val$systemDownloadManager = checkBox7;
        }

        public /* synthetic */ void lambda$onClick$0(DownloadInfo downloadInfo, String str, String str2, MaterialEditText materialEditText, FileNameView fileNameView, CheckBox checkBox, CheckBox checkBox2, CheckBox checkBox3, CheckBox checkBox4, CheckBox checkBox5, SeekBar seekBar, SeekBar seekBar2, SeekBar seekBar3, CheckBox checkBox6, boolean z, CheckBox checkBox7, mi1 mi1Var, mi1 mi1Var2) {
            new AnonymousClass2(IDMDownloadListener.this.mLightningView.getAppActivity(), true, downloadInfo, str, str2, materialEditText, fileNameView, checkBox, checkBox2, checkBox3, checkBox4, checkBox5, seekBar, seekBar2, seekBar3, checkBox6, z, checkBox7, mi1Var, mi1Var2, IDMDownloadListener.this.mLightningView.getDownloadInfo()).execute();
        }

        @Override // i.li1
        public void onClick(final mi1 mi1Var, m30 m30Var) {
            ei1 dismissListener;
            final String m4649 = d43.m4649(this.val$link);
            final String m46492 = d43.m4649(this.val$location);
            if (TextUtils.isEmpty(m46492)) {
                dismissListener = new ei1(IDMDownloadListener.this.mLightningView.getAppActivity()).title(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.title_error) + "!").content(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.err_no_download_location)).positiveText(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.action_ok));
            } else {
                if (this.val$isInlineUri) {
                    new AnonymousClass1(IDMDownloadListener.this.mLightningView.getAppActivity(), true, m46492, m4649, mi1Var).execute();
                    return;
                }
                final DownloadInfo downloadInfo = this.val$downloadInfo;
                final MaterialEditText materialEditText = this.val$link;
                final FileNameView fileNameView = this.val$file_name_layout;
                final CheckBox checkBox = this.val$wifi;
                final CheckBox checkBox2 = this.val$retry;
                final CheckBox checkBox3 = this.val$cbAdvanceDownload;
                final CheckBox checkBox4 = this.val$cbDisableFileMove;
                final CheckBox checkBox5 = this.val$proxy;
                final SeekBar seekBar = this.val$threadNum;
                final SeekBar seekBar2 = this.val$speed;
                final SeekBar seekBar3 = this.val$upSpeed;
                final CheckBox checkBox6 = this.val$sequential;
                final boolean z = this.val$existing;
                final CheckBox checkBox7 = this.val$systemDownloadManager;
                final mi1 mi1Var2 = this.val$mainDialog;
                Runnable runnable = new Runnable() { // from class: acr.browser.lightning.view.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        IDMDownloadListener.AnonymousClass11.this.lambda$onClick$0(downloadInfo, m46492, m4649, materialEditText, fileNameView, checkBox, checkBox2, checkBox3, checkBox4, checkBox5, seekBar, seekBar2, seekBar3, checkBox6, z, checkBox7, mi1Var2, mi1Var);
                    }
                };
                if (!checkBox.isChecked() || d43.m4288(IDMDownloadListener.this.mLightningView.getAppActivity())) {
                    runnable.run();
                    return;
                }
                dismissListener = new ei1(IDMDownloadListener.this.mLightningView.getAppActivity()).canceledOnTouchOutside(false).content(Html.fromHtml(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.war_wifi_only_but_not_connected, "<b>" + IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.wifi_only) + "</b>"))).positiveText(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.action_yes)).negativeText(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.action_no)).onPositive(new d(this.val$wifi, 1)).dismissListener(new DismissListener() { // from class: acr.browser.lightning.view.IDMDownloadListener.11.3
                    final /* synthetic */ Runnable val$runnable;

                    public AnonymousClass3(Runnable runnable2) {
                        r2 = runnable2;
                    }

                    @Override // acr.browser.lightning.view.DismissListener
                    public void onDialogDismiss(DialogInterface dialogInterface) {
                        r2.run();
                    }
                });
            }
            dismissListener.show();
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.IDMDownloadListener$12 */
    /* loaded from: classes.dex */
    public class AnonymousClass12 extends bb1 {
        final /* synthetic */ DownloadInfo val$downloadInfo;
        final /* synthetic */ Runnable val$downloadRunnable;
        final /* synthetic */ boolean val$existing;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass12(c01 c01Var, boolean z, DownloadInfo downloadInfo, Runnable runnable) {
            super(c01Var);
            r3 = z;
            r4 = downloadInfo;
            r5 = runnable;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0032 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
        @Override // i.xg0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Boolean doInBackground() {
            boolean z;
            if (!r3) {
                if (((mz) t80.m9252().f13863).m7448(r4.getUri())) {
                    z = true;
                    if (!z) {
                        DownloadInfo downloadInfo = r4;
                        z = downloadInfo.fileExists(new zi2(), downloadInfo.getLength());
                    }
                    if (!z) {
                        return Boolean.FALSE;
                    }
                    try {
                        t80.m9252().m9258(r4.getUUID());
                    } catch (Throwable unused) {
                    }
                    DownloadService.m10560(IDMDownloadListener.this.mLightningView.getAppActivity(), r4, true);
                    return Boolean.TRUE;
                }
            }
            z = false;
            if (!z) {
            }
            if (!z) {
            }
        }

        @Override // i.bb1
        public void onSuccess2(Boolean bool) {
            if (d43.m4706(bool)) {
                d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.downloading_file, r4.getName()), 1);
            } else {
                r5.run();
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.IDMDownloadListener$13 */
    /* loaded from: classes.dex */
    public class AnonymousClass13 extends bb1 {
        private lx0 idmFile;
        final /* synthetic */ DownloadInfo val$downloadInfo;
        final /* synthetic */ boolean val$overWrite;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass13(c01 c01Var, DownloadInfo downloadInfo, boolean z) {
            super(c01Var);
            r3 = downloadInfo;
            r4 = z;
        }

        @Override // i.xg0
        public Void doInBackground() {
            int indexOf = r3.getUri().indexOf(",");
            DownloadInfo downloadInfo = r3;
            byte[] decode = Base64.decode(indexOf != -1 ? downloadInfo.getUri().substring(indexOf + 1) : downloadInfo.getUri(), 0);
            lx0 lx0Var = new lx0(r3.getDir(), r3.getName());
            this.idmFile = lx0Var;
            try {
                if (lx0Var.m7014() && !r4) {
                    this.idmFile = new lx0(this.idmFile.f9191.getParentFile().getAbsolutePath(), d43.m4545(this.idmFile.f9191.getParentFile().getAbsolutePath(), this.idmFile.f9191.getName()));
                }
                if (!this.idmFile.m7041(decode)) {
                    throw new Exception(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.some_error_occurred));
                }
                r3.setDir(this.idmFile.f9191.getParentFile().getAbsolutePath()).setUri("data:" + this.idmFile.f9191.getName()).setName(this.idmFile.f9191.getName()).setResume(Resume.NO).setType(d43.m4533(this.idmFile.f9191.getName(), r3.getContentType())).setCompletedOn(System.currentTimeMillis()).setLength(this.idmFile.m7021(false)).setThreadnum(1, true);
                d43.m4227(r3);
                r3.finished();
                ArrayList arrayList = new ArrayList();
                arrayList.add(new ThreadInfo(r3.getLength(), r3.getLength(), r3.getUUID(), 0));
                try {
                    t80.m9252().m9258(r3.getUUID());
                } catch (Throwable unused) {
                }
                t80.m9252().m9257().m7422(r3, arrayList);
                return null;
            } catch (Throwable th) {
                lx0 lx0Var2 = new lx0(this.idmFile.f9191.getParentFile());
                if (!lx0Var2.m7014()) {
                    throw new Exception(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.dir_not_found));
                }
                if (lx0Var2.m7005()) {
                    throw th;
                }
                throw new Exception(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.permission_denied));
            }
        }

        @Override // i.bb1
        public void onSuccess2(Void r4) {
            rz0.m9082(IDMDownloadListener.this.mLightningView.getAppActivity(), new Intent(IDMDownloadListener.this.mLightningView.getAppActivity(), (Class<?>) MediaScannerService.class).setAction("com.turbr00t.idm:action_media_scanner").putExtra("path", this.idmFile.f9191.getAbsolutePath()));
            if (f30.m5275(IDMDownloadListener.this).f11043 && !f30.m5275(IDMDownloadListener.this).f11031 && !f30.m5275(IDMDownloadListener.this).f11039) {
                rz0.m9060(IDMDownloadListener.this.mLightningView.getAppActivity(), r3);
            }
            if (!f30.m5275(IDMDownloadListener.this).f11030) {
                d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.download_complete, r3.getName()), 1);
            }
            if (f30.m5275(IDMDownloadListener.this).f11147) {
                IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.IDMDownloadListener$2 */
    /* loaded from: classes.dex */
    public class AnonymousClass2 implements li1 {
        final /* synthetic */ DownloadInfo val$downloadInfo;
        final /* synthetic */ DownloadInfo val$mDownloadInfo;

        /* compiled from: RBMods */
        /* renamed from: acr.browser.lightning.view.IDMDownloadListener$2$1 */
        /* loaded from: classes.dex */
        public class AnonymousClass1 extends kr0 {
            public AnonymousClass1(Activity activity) {
                super(activity);
            }

            @Override // i.xg0
            public Void doInBackground() {
                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                r2.setUri(r3.getUri()).setAudioUri(r3.getAudioUri());
                AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                r2.setCookies(r3.getCookies());
                AnonymousClass2 anonymousClass23 = AnonymousClass2.this;
                r2.setAdditionalHeaders(r3.getAdditionalHeaders());
                AnonymousClass2 anonymousClass24 = AnonymousClass2.this;
                r2.setInitialUrl(r3.getInitialUrl());
                t80.m9252().m9257().m7447(r2.getUUID(), r3, null);
                DownloadService.m10557(IDMDownloadListener.this.mLightningView.getAppActivity(), r2.getUUID(), null);
                return null;
            }

            @Override // i.kr0, i.xg0
            public void onPostExecute(Void r4) {
                super.onPostExecute(r4);
                if (!f30.m5275(IDMDownloadListener.this).f11030) {
                    d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.downloading_file, r2.getName()), 1);
                }
                if (f30.m5275(IDMDownloadListener.this).f11147) {
                    IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                }
            }
        }

        public AnonymousClass2(DownloadInfo downloadInfo, DownloadInfo downloadInfo2) {
            r2 = downloadInfo;
            r3 = downloadInfo2;
        }

        @Override // i.li1
        public void onClick(mi1 mi1Var, m30 m30Var) {
            if (mi1Var.m7286() == 0) {
                new kr0(IDMDownloadListener.this.mLightningView.getAppActivity()) { // from class: acr.browser.lightning.view.IDMDownloadListener.2.1
                    public AnonymousClass1(Activity activity) {
                        super(activity);
                    }

                    @Override // i.xg0
                    public Void doInBackground() {
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        r2.setUri(r3.getUri()).setAudioUri(r3.getAudioUri());
                        AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                        r2.setCookies(r3.getCookies());
                        AnonymousClass2 anonymousClass23 = AnonymousClass2.this;
                        r2.setAdditionalHeaders(r3.getAdditionalHeaders());
                        AnonymousClass2 anonymousClass24 = AnonymousClass2.this;
                        r2.setInitialUrl(r3.getInitialUrl());
                        t80.m9252().m9257().m7447(r2.getUUID(), r3, null);
                        DownloadService.m10557(IDMDownloadListener.this.mLightningView.getAppActivity(), r2.getUUID(), null);
                        return null;
                    }

                    @Override // i.kr0, i.xg0
                    public void onPostExecute(Void r4) {
                        super.onPostExecute(r4);
                        if (!f30.m5275(IDMDownloadListener.this).f11030) {
                            d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.downloading_file, r2.getName()), 1);
                        }
                        if (f30.m5275(IDMDownloadListener.this).f11147) {
                            IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                        }
                    }
                }.execute();
            } else if (mi1Var.m7286() == 1) {
                IDMDownloadListener.this.showAddDialog(r3, true, null);
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.IDMDownloadListener$3 */
    /* loaded from: classes.dex */
    public class AnonymousClass3 extends bb1 {
        final /* synthetic */ String val$referer;
        final /* synthetic */ Runnable val$runnable;
        final /* synthetic */ String val$url;
        final /* synthetic */ ServiceWorkerDownloadBridge.Prepared val$workerDownload;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(c01 c01Var, String str, String str2, Runnable runnable, ServiceWorkerDownloadBridge.Prepared prepared) {
            super(c01Var);
            this.val$referer = str;
            this.val$url = str2;
            this.val$runnable = runnable;
            this.val$workerDownload = prepared;
        }

        public static /* synthetic */ void lambda$onSuccess2$0() {
        }

        @Override // i.xg0
        public ai doInBackground() {
            try {
                return IDMDownloadListener.this.mLightningView.mAdBlock.getDownloadResponse(true, IDMDownloadListener.this.mLightningView.getId(), d43.m4429(this.val$referer, this.val$url), this.val$url, IDMDownloadListener.this.mLightningView.mAdBlock.isBlockAd(d43.m4429(this.val$referer, this.val$url)));
            } catch (Throwable unused) {
                return null;
            }
        }

        @Override // i.bb1
        public void onSuccess2(ai aiVar) {
            if (aiVar != null) {
                IDMDownloadListener.this.mLightningView.restoreResourceListFromLastAfterDownloadConfirm(aiVar);
                try {
                    if (aiVar.f2738 && d43.m4567(IDMDownloadListener.this.mLightningView.getAppActivity()).m7946(2)) {
                        IDMDownloadListener.this.mLightningView.getUIController().showSnackView(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.x_is_blocked_by_adblocker, IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.action_download)), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.dismiss), new m(0), false, 3000);
                    }
                } catch (Throwable unused) {
                }
            }
            if (aiVar == null || !aiVar.f2738) {
                this.val$runnable.run();
                return;
            }
            ServiceWorkerDownloadBridge.Prepared prepared = this.val$workerDownload;
            if (prepared != null) {
                prepared.close();
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.IDMDownloadListener$4 */
    /* loaded from: classes.dex */
    public class AnonymousClass4 implements ae0 {
        final /* synthetic */ MaterialEditText val$location;

        public AnonymousClass4(MaterialEditText materialEditText) {
            this.val$location = materialEditText;
        }

        public static /* synthetic */ void lambda$onIconClick$0(CharSequence charSequence) {
            t80.m9252().m9257().m7411(charSequence.toString());
        }

        @Override // i.ae0
        public void onDismiss(ce0 ce0Var) {
        }

        @Override // i.ae0
        public void onIconClick(ce0 ce0Var, int i2, CharSequence charSequence) {
            p7.m8078().m8122(new f(charSequence, 2));
            ce0Var.m3954(i2);
        }

        @Override // i.ae0
        public void onItemClick(ce0 ce0Var, int i2, CharSequence charSequence) {
            this.val$location.setEnabled(true);
            this.val$location.setText(charSequence);
            try {
                ce0Var.dismiss();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.IDMDownloadListener$5 */
    /* loaded from: classes.dex */
    public class AnonymousClass5 implements TextWatcher {
        final /* synthetic */ TextView val$download_location;

        public AnonymousClass5(TextView textView) {
            r2 = textView;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            rz0.m9079(IDMDownloadListener.this.mLightningView.getAppActivity(), r2, editable);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.IDMDownloadListener$6 */
    /* loaded from: classes.dex */
    public class AnonymousClass6 implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ TextView val$threadText;

        public AnonymousClass6(TextView textView) {
            r2 = textView;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
            r2.setText(Html.fromHtml(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.no_of_parts, "<b>" + (i2 + 1) + "</b>")));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.IDMDownloadListener$7 */
    /* loaded from: classes.dex */
    public class AnonymousClass7 implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ TextView val$speedText;

        public AnonymousClass7(TextView textView) {
            r2 = textView;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
            String string;
            int max = seekBar.getMax();
            TextView textView = r2;
            IDMDownloadListener iDMDownloadListener = IDMDownloadListener.this;
            if (i2 == max) {
                string = iDMDownloadListener.mLightningView.getAppActivity().getString(R.string.download_speed_limit, "<b>" + IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.max) + "</b>");
            } else {
                string = iDMDownloadListener.mLightningView.getAppActivity().getString(R.string.download_speed_limit, "<b>" + d43.m4618(IDMDownloadListener.this.mLightningView.getAppActivity(), i2, false) + "</b>");
            }
            textView.setText(Html.fromHtml(string));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.IDMDownloadListener$8 */
    /* loaded from: classes.dex */
    public class AnonymousClass8 implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ TextView val$upSpeedText;

        public AnonymousClass8(TextView textView) {
            r2 = textView;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
            String string;
            int max = seekBar.getMax();
            TextView textView = r2;
            IDMDownloadListener iDMDownloadListener = IDMDownloadListener.this;
            if (i2 == max) {
                string = iDMDownloadListener.mLightningView.getAppActivity().getString(R.string.upload_speed_limit, "<b>" + IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.max) + "</b>");
            } else {
                string = iDMDownloadListener.mLightningView.getAppActivity().getString(R.string.upload_speed_limit, "<b>" + d43.m4618(IDMDownloadListener.this.mLightningView.getAppActivity(), i2, true) + "</b>");
            }
            textView.setText(Html.fromHtml(string));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.IDMDownloadListener$9 */
    /* loaded from: classes.dex */
    public class AnonymousClass9 extends DismissListener {
        final /* synthetic */ String val$blobCacheOwner;
        final /* synthetic */ AtomicBoolean val$blobSaveStarted;
        final /* synthetic */ DownloadInfo val$downloadInfo;
        final /* synthetic */ boolean val$isBlob;
        final /* synthetic */ ServiceWorkerDownloadBridge.Prepared val$workerDownload;

        public AnonymousClass9(boolean z, AtomicBoolean atomicBoolean, DownloadInfo downloadInfo, String str, ServiceWorkerDownloadBridge.Prepared prepared) {
            r2 = z;
            r3 = atomicBoolean;
            r4 = downloadInfo;
            r5 = str;
            r6 = prepared;
        }

        @Override // acr.browser.lightning.view.DismissListener
        public void onDialogDismiss(DialogInterface dialogInterface) {
            if (r2 && !r3.get()) {
                IDMDownloadListener.this.releaseBlobCacheEntry(r4.getUri(), r5, false);
            }
            if (r6 != null && !r3.get()) {
                r6.close();
            }
            if (IDMDownloadListener.this.mLightningView.getAppActivity() instanceof vw0) {
                ((vw0) IDMDownloadListener.this.mLightningView.getAppActivity()).setActivityResultListener(null);
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class BlobDownloadMetadata {
        final String extension;
        final boolean file;
        final String fileName;
        final String mimeType;
        final long size;

        public BlobDownloadMetadata(String str, String str2, String str3, long j, boolean z) {
            this.fileName = str;
            this.extension = str2;
            this.mimeType = str3;
            this.size = j;
            this.file = z;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class Connect extends xg0 {
        private boolean cancelOnFailure;
        private mi1 dialog;
        private ei1 dialogBuilder;
        private DownloadInfo downloadInfo;
        private boolean overlayPlayerRequest;
        private TorrentInfo torrentInfo;
        private AtomicBoolean failed = new AtomicBoolean(false);
        private AtomicBoolean cancel = new AtomicBoolean(false);

        /* compiled from: RBMods */
        /* renamed from: acr.browser.lightning.view.IDMDownloadListener$Connect$1 */
        /* loaded from: classes.dex */
        public class AnonymousClass1 implements li1 {
            final /* synthetic */ IDMDownloadListener val$this$0;

            public AnonymousClass1(IDMDownloadListener iDMDownloadListener) {
                r2 = iDMDownloadListener;
            }

            @Override // i.li1
            public void onClick(mi1 mi1Var, m30 m30Var) {
                Connect.this.cancel.set(true);
                mi1Var.dismiss();
                Connect.this.cancel();
            }
        }

        /* compiled from: RBMods */
        /* renamed from: acr.browser.lightning.view.IDMDownloadListener$Connect$2 */
        /* loaded from: classes.dex */
        public class AnonymousClass2 extends kr0 {
            final /* synthetic */ DownloadInfo val$mDownloadInfo;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(Activity activity, DownloadInfo downloadInfo) {
                super(activity);
                r3 = downloadInfo;
            }

            @Override // i.xg0
            public Void doInBackground() {
                r3.setUri(Connect.this.downloadInfo.getUri()).setAudioUri(Connect.this.downloadInfo.getAudioUri());
                r3.setCookies(Connect.this.downloadInfo.getCookies());
                r3.setAdditionalHeaders(Connect.this.downloadInfo.getAdditionalHeaders());
                r3.setInitialUrl(Connect.this.downloadInfo.getInitialUrl());
                t80.m9252().m9257().m7447(r3.getUUID(), Connect.this.downloadInfo, null);
                DownloadService.m10557(IDMDownloadListener.this.mLightningView.getAppActivity(), r3.getUUID(), null);
                return null;
            }

            @Override // i.kr0, i.xg0
            public void onPostExecute(Void r4) {
                super.onPostExecute(r4);
                if (!f30.m5275(IDMDownloadListener.this).f11030) {
                    d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.downloading_file, r3.getName()), 1);
                }
                if (f30.m5275(IDMDownloadListener.this).f11147) {
                    IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                }
            }
        }

        public Connect(DownloadInfo downloadInfo, boolean z, boolean z2) {
            this.cancelOnFailure = false;
            this.overlayPlayerRequest = false;
            this.downloadInfo = downloadInfo;
            this.cancelOnFailure = z;
            this.overlayPlayerRequest = z2;
            this.dialogBuilder = new ei1(IDMDownloadListener.this.mLightningView.getAppActivity()).autoDismiss(false).cancelable(false).progress(true, 0).title(f30.m5271(IDMDownloadListener.this, TextUtils.isEmpty(downloadInfo.getHash()) ? R.string.connecting : R.string.downloading_metadata)).content(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.please_wait)).negativeText(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.action_cancel)).onNegative(new li1() { // from class: acr.browser.lightning.view.IDMDownloadListener.Connect.1
                final /* synthetic */ IDMDownloadListener val$this$0;

                public AnonymousClass1(IDMDownloadListener iDMDownloadListener) {
                    r2 = iDMDownloadListener;
                }

                @Override // i.li1
                public void onClick(mi1 mi1Var, m30 m30Var) {
                    Connect.this.cancel.set(true);
                    mi1Var.dismiss();
                    Connect.this.cancel();
                }
            });
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:130:0x0276 A[Catch: all -> 0x03ee, TryCatch #6 {all -> 0x03ee, blocks: (B:28:0x0233, B:30:0x0239, B:31:0x023c, B:33:0x0242, B:40:0x0264, B:42:0x026a, B:43:0x026d, B:45:0x0273, B:46:0x027e, B:47:0x0281, B:49:0x0289, B:51:0x0293, B:53:0x02b3, B:125:0x02a5, B:127:0x02ab, B:130:0x0276, B:132:0x027c, B:142:0x017e, B:147:0x01ac, B:150:0x01b4, B:162:0x0217), top: B:141:0x017e }] */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0239 A[Catch: all -> 0x03ee, TryCatch #6 {all -> 0x03ee, blocks: (B:28:0x0233, B:30:0x0239, B:31:0x023c, B:33:0x0242, B:40:0x0264, B:42:0x026a, B:43:0x026d, B:45:0x0273, B:46:0x027e, B:47:0x0281, B:49:0x0289, B:51:0x0293, B:53:0x02b3, B:125:0x02a5, B:127:0x02ab, B:130:0x0276, B:132:0x027c, B:142:0x017e, B:147:0x01ac, B:150:0x01b4, B:162:0x0217), top: B:141:0x017e }] */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0242 A[Catch: all -> 0x03ee, TRY_LEAVE, TryCatch #6 {all -> 0x03ee, blocks: (B:28:0x0233, B:30:0x0239, B:31:0x023c, B:33:0x0242, B:40:0x0264, B:42:0x026a, B:43:0x026d, B:45:0x0273, B:46:0x027e, B:47:0x0281, B:49:0x0289, B:51:0x0293, B:53:0x02b3, B:125:0x02a5, B:127:0x02ab, B:130:0x0276, B:132:0x027c, B:142:0x017e, B:147:0x01ac, B:150:0x01b4, B:162:0x0217), top: B:141:0x017e }] */
        /* JADX WARN: Removed duplicated region for block: B:42:0x026a A[Catch: all -> 0x03ee, TryCatch #6 {all -> 0x03ee, blocks: (B:28:0x0233, B:30:0x0239, B:31:0x023c, B:33:0x0242, B:40:0x0264, B:42:0x026a, B:43:0x026d, B:45:0x0273, B:46:0x027e, B:47:0x0281, B:49:0x0289, B:51:0x0293, B:53:0x02b3, B:125:0x02a5, B:127:0x02ab, B:130:0x0276, B:132:0x027c, B:142:0x017e, B:147:0x01ac, B:150:0x01b4, B:162:0x0217), top: B:141:0x017e }] */
        /* JADX WARN: Removed duplicated region for block: B:45:0x0273 A[Catch: all -> 0x03ee, TryCatch #6 {all -> 0x03ee, blocks: (B:28:0x0233, B:30:0x0239, B:31:0x023c, B:33:0x0242, B:40:0x0264, B:42:0x026a, B:43:0x026d, B:45:0x0273, B:46:0x027e, B:47:0x0281, B:49:0x0289, B:51:0x0293, B:53:0x02b3, B:125:0x02a5, B:127:0x02ab, B:130:0x0276, B:132:0x027c, B:142:0x017e, B:147:0x01ac, B:150:0x01b4, B:162:0x0217), top: B:141:0x017e }] */
        /* JADX WARN: Removed duplicated region for block: B:49:0x0289 A[Catch: all -> 0x03ee, TryCatch #6 {all -> 0x03ee, blocks: (B:28:0x0233, B:30:0x0239, B:31:0x023c, B:33:0x0242, B:40:0x0264, B:42:0x026a, B:43:0x026d, B:45:0x0273, B:46:0x027e, B:47:0x0281, B:49:0x0289, B:51:0x0293, B:53:0x02b3, B:125:0x02a5, B:127:0x02ab, B:130:0x0276, B:132:0x027c, B:142:0x017e, B:147:0x01ac, B:150:0x01b4, B:162:0x0217), top: B:141:0x017e }] */
        /* JADX WARN: Removed duplicated region for block: B:98:0x03e3 A[Catch: all -> 0x03f1, TRY_LEAVE, TryCatch #9 {all -> 0x03f1, blocks: (B:56:0x02cb, B:95:0x0383, B:96:0x03c4, B:98:0x03e3, B:116:0x037d), top: B:55:0x02cb }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private TorrentInfo getFileNameOkHttp(DownloadInfo downloadInfo, AtomicBoolean atomicBoolean) {
            String[] strArr;
            w52 w52Var;
            boolean z;
            w52 w52Var2;
            TorrentInfo torrentInfo;
            String refererAny;
            StringBuilder sb;
            AtomicBoolean atomicBoolean2;
            AtomicInteger atomicInteger;
            Map<String, String> additionalHeadersMap;
            int i2;
            String[] strArr2;
            String[] strArr3;
            String mo8308;
            long m4484;
            String m4471;
            ArrayList m4554;
            String str;
            int i3;
            Resume resume;
            lx0 lx0Var;
            InputStream inputStream;
            FileOutputStream fileOutputStream;
            String[] strArr4 = null;
            String[] strArr5 = null;
            try {
                d43.m4227(downloadInfo);
                String basicAuthorization = downloadInfo.getBasicAuthorization();
                String userAgent = downloadInfo.getUserAgent();
                if (TextUtils.isEmpty(userAgent) && !d43.m4270(downloadInfo.getUri())) {
                    userAgent = d43.m4525(IDMDownloadListener.this.mLightningView.getAppActivity());
                }
                String str2 = userAgent;
                int m7904 = d43.m4567(IDMDownloadListener.this.mLightningView.getAppActivity()).m7904();
                refererAny = downloadInfo.getUseReferer() == 13 ? "" : !TextUtils.isEmpty(downloadInfo.getRefererAny()) ? downloadInfo.getRefererAny() : downloadInfo.getUri();
                sb = new StringBuilder();
                atomicBoolean2 = new AtomicBoolean(false);
                atomicInteger = new AtomicInteger(downloadInfo.getSpecialType());
                additionalHeadersMap = downloadInfo.getAdditionalHeadersMap();
                i2 = 0;
                w52Var2 = d43.m4590(sb, downloadInfo.getUri(), downloadInfo.isProxy(), downloadInfo.getCookies(), basicAuthorization, downloadInfo.getUser(), downloadInfo.getPass(), str2, downloadInfo.getUserAgent(), refererAny, m7904, "bytes=0-", d43.f4076, false, atomicBoolean2, atomicInteger, null, additionalHeadersMap);
                try {
                    downloadInfo.setAdditionalHeaders(w52Var2.getAdditionalHeaders());
                    mo8308 = w52Var2.mo8308(str2);
                    downloadInfo.setSpecialType(atomicInteger.get());
                    m4484 = d43.m4484(w52Var2, w52Var2.mo8313() == 206);
                    if (m4484 > 0) {
                        try {
                            downloadInfo.setLength(m4484);
                        } catch (Throwable unused) {
                            z = true;
                            try {
                                atomicBoolean.set(z);
                                torrentInfo = strArr4;
                                return torrentInfo;
                            } finally {
                                d43.m4387(w52Var2);
                            }
                        }
                    }
                    m4471 = d43.m4471(d43.m4429(sb, w52Var2.mo8325(), w52Var2.mo8315()), w52Var2, downloadInfo.getLength(), downloadInfo.getType());
                    downloadInfo.setName(d43.m4536(d43.m4429(sb, w52Var2.mo8325(), w52Var2.mo8315()), w52Var2.header("Content-Disposition"), m4471, null));
                } catch (Throwable unused2) {
                    strArr2 = null;
                }
            } catch (Throwable unused3) {
                strArr = null;
                w52Var = null;
            }
            try {
            } catch (Throwable unused4) {
                z = true;
                strArr4 = strArr5;
                atomicBoolean.set(z);
                torrentInfo = strArr4;
                return torrentInfo;
            }
            if (w52Var2.mo8313() != 200 && w52Var2.mo8313() != 206) {
                atomicBoolean.set(true);
            } else {
                if (TextUtils.isEmpty(m4471) || !m4471.contains("text/html")) {
                    AtomicBoolean atomicBoolean3 = new AtomicBoolean();
                    try {
                        try {
                            m4554 = d43.m4554(true, true, w52Var2, downloadInfo.getUri(), sb.toString(), m4471, m4484, null, null, null, mo8308, null, refererAny, downloadInfo.getRefererAny(), d43.m4567(IDMDownloadListener.this.mLightningView.getAppActivity()).f11258, atomicBoolean3, this.cancel, IDMDownloadListener.this.listener, atomicInteger, new AtomicReference(), null, additionalHeadersMap, null);
                        } catch (Throwable unused5) {
                            w52Var2 = w52Var2;
                            strArr2 = null;
                            strArr3 = strArr2;
                            strArr = strArr3;
                            w52Var = w52Var2;
                            w52Var2 = w52Var;
                            strArr5 = strArr;
                            z = true;
                            strArr4 = strArr5;
                            atomicBoolean.set(z);
                            torrentInfo = strArr4;
                            return torrentInfo;
                        }
                    } catch (Throwable unused6) {
                    }
                    if (atomicBoolean3.get() && m4554 != null && m4554.size() != 0) {
                        try {
                            Iterator it = m4554.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    i3 = 0;
                                    break;
                                }
                                if (((vb1) it.next()).f15144) {
                                    i3 = 2;
                                    break;
                                }
                            }
                            IDMDownloadListener.this.mWClient.onResponse(IDMDownloadListener.this.mLightningView.getId(), refererAny, 103, "Connected", downloadInfo.getUri(), downloadInfo.getAudioUri(), mo8308, downloadInfo.getName(), m4471, m4484, true, refererAny, "", m4554, downloadInfo.getCookies(), false, null, -1, i3, atomicInteger.get(), null, false, null, null);
                        } catch (Throwable unused7) {
                        }
                        p7.m8078().m8117(new f(this, 3));
                        z = true;
                        try {
                            this.cancel.set(true);
                            d43.m4387(w52Var2);
                            return null;
                        } catch (Throwable unused8) {
                            strArr4 = null;
                            atomicBoolean.set(z);
                            torrentInfo = strArr4;
                            return torrentInfo;
                        }
                    }
                    str = m4471;
                    if (atomicBoolean2.get()) {
                        downloadInfo.setUseReferer(13);
                    }
                    if (sb.length() > 0) {
                        downloadInfo.setUri(sb.toString());
                        try {
                            if (!this.overlayPlayerRequest) {
                                IDMDownloadListener.this.mWClient.onDownloadStart(IDMDownloadListener.this.mLightningView.getId(), sb.toString());
                            }
                        } catch (Throwable unused9) {
                        }
                    }
                    if (!TextUtils.isEmpty(str)) {
                        downloadInfo.setContentType(str);
                    }
                    if (w52Var2.mo8313() == 200) {
                        if (w52Var2.mo8313() == 206) {
                            resume = Resume.YES;
                        }
                        if (d43.f4106.get() || ((TextUtils.isEmpty(downloadInfo.getName()) || !downloadInfo.getName().toLowerCase(Locale.ROOT).endsWith(".torrent")) && (TextUtils.isEmpty(str) || !str.equalsIgnoreCase("application/x-bittorrent")))) {
                            strArr2 = null;
                        } else {
                            Torrent torrent = new Torrent();
                            try {
                                lx0Var = new lx0(File.createTempFile("torrent", null, IDMDownloadListener.this.mLightningView.getAppActivity().getCacheDir()));
                                try {
                                    inputStream = w52Var2.body().mo8306();
                                } catch (Throwable unused10) {
                                    inputStream = null;
                                }
                            } catch (Throwable unused11) {
                                strArr3 = strArr2;
                                strArr = strArr3;
                                w52Var = w52Var2;
                                w52Var2 = w52Var;
                                strArr5 = strArr;
                                z = true;
                                strArr4 = strArr5;
                                atomicBoolean.set(z);
                                torrentInfo = strArr4;
                                return torrentInfo;
                            }
                            try {
                                fileOutputStream = lx0Var.m7025(null);
                                try {
                                    byte[] bArr = new byte[IOUtil.DEFAULT_COPY_BUFFER_SIZE];
                                    while (true) {
                                        int read = inputStream.read(bArr);
                                        if (read == -1) {
                                            break;
                                        }
                                        fileOutputStream.write(bArr, i2, read);
                                        i2 = 0;
                                    }
                                    d43.m4387(inputStream);
                                    d43.m4387(fileOutputStream);
                                    TorrentInfo torrentInfo2 = new TorrentInfo(lx0Var.f9191);
                                    try {
                                        if (torrentInfo2.isValid()) {
                                            torrent.setHash(z41.m10297(torrentInfo2));
                                            downloadInfo.setName(torrentInfo2.name());
                                            downloadInfo.setLength(torrentInfo2.totalSize());
                                            ArrayList arrayList = new ArrayList();
                                            Iterator<AnnounceEntry> it2 = torrentInfo2.trackers().iterator();
                                            while (it2.hasNext()) {
                                                AnnounceEntry next = it2.next();
                                                if (!TextUtils.isEmpty(next.url())) {
                                                    arrayList.add(next.url());
                                                }
                                            }
                                            downloadInfo.setTempTrackers(arrayList.size() > 0 ? (String[]) arrayList.toArray(new String[i2]) : null);
                                            if (!TextUtils.isEmpty(torrent.getTorrentFile())) {
                                                lx0Var.m7040(new File(torrent.getTorrentFile()));
                                            }
                                        }
                                        try {
                                            d43.m4387(inputStream);
                                            d43.m4387(fileOutputStream);
                                            strArr2 = torrentInfo2;
                                        } catch (Throwable unused12) {
                                            strArr3 = torrentInfo2;
                                            strArr = strArr3;
                                            w52Var = w52Var2;
                                            w52Var2 = w52Var;
                                            strArr5 = strArr;
                                            z = true;
                                            strArr4 = strArr5;
                                            atomicBoolean.set(z);
                                            torrentInfo = strArr4;
                                            return torrentInfo;
                                        }
                                    } catch (Throwable unused13) {
                                        strArr2 = torrentInfo2;
                                        d43.m4387(inputStream);
                                        d43.m4387(fileOutputStream);
                                        lx0Var.m7000();
                                        torrent.setSequential(d43.m4567(IDMDownloadListener.this.mLightningView.getAppActivity()).f11080);
                                        downloadInfo.setDir(d43.m4505(IDMDownloadListener.this.mLightningView.getAppActivity(), d43.m4567(IDMDownloadListener.this.mLightningView.getAppActivity()).m7897(), 8, false));
                                        downloadInfo.setTorrent(torrent);
                                        downloadInfo.setType(d43.m4533(downloadInfo.getName(), str));
                                        if (!d43.m4273(downloadInfo.getUri(), w52Var2.mo8317())) {
                                        }
                                        torrentInfo = strArr2;
                                        return torrentInfo;
                                    }
                                } catch (Throwable unused14) {
                                }
                            } catch (Throwable unused15) {
                                fileOutputStream = null;
                                d43.m4387(inputStream);
                                d43.m4387(fileOutputStream);
                                lx0Var.m7000();
                                torrent.setSequential(d43.m4567(IDMDownloadListener.this.mLightningView.getAppActivity()).f11080);
                                downloadInfo.setDir(d43.m4505(IDMDownloadListener.this.mLightningView.getAppActivity(), d43.m4567(IDMDownloadListener.this.mLightningView.getAppActivity()).m7897(), 8, false));
                                downloadInfo.setTorrent(torrent);
                                downloadInfo.setType(d43.m4533(downloadInfo.getName(), str));
                                if (!d43.m4273(downloadInfo.getUri(), w52Var2.mo8317())) {
                                }
                                torrentInfo = strArr2;
                                return torrentInfo;
                            }
                            lx0Var.m7000();
                            torrent.setSequential(d43.m4567(IDMDownloadListener.this.mLightningView.getAppActivity()).f11080);
                            downloadInfo.setDir(d43.m4505(IDMDownloadListener.this.mLightningView.getAppActivity(), d43.m4567(IDMDownloadListener.this.mLightningView.getAppActivity()).m7897(), 8, false));
                            downloadInfo.setTorrent(torrent);
                        }
                        downloadInfo.setType(d43.m4533(downloadInfo.getName(), str));
                        if (!d43.m4273(downloadInfo.getUri(), w52Var2.mo8317())) {
                            downloadInfo.setInitialUrl(w52Var2.mo8317());
                        }
                        torrentInfo = strArr2;
                        return torrentInfo;
                    }
                    resume = Resume.NO;
                    downloadInfo.setResume(resume);
                    if (d43.f4106.get()) {
                    }
                    strArr2 = null;
                    downloadInfo.setType(d43.m4533(downloadInfo.getName(), str));
                    if (!d43.m4273(downloadInfo.getUri(), w52Var2.mo8317())) {
                    }
                    torrentInfo = strArr2;
                    return torrentInfo;
                }
                atomicBoolean.set(true);
            }
            strArr5 = m4471;
            str = strArr5;
            if (atomicBoolean2.get()) {
            }
            if (sb.length() > 0) {
            }
            if (!TextUtils.isEmpty(str)) {
            }
            if (w52Var2.mo8313() == 200) {
            }
            downloadInfo.setResume(resume);
            if (d43.f4106.get()) {
            }
            strArr2 = null;
            downloadInfo.setType(d43.m4533(downloadInfo.getName(), str));
            if (!d43.m4273(downloadInfo.getUri(), w52Var2.mo8317())) {
            }
            torrentInfo = strArr2;
            return torrentInfo;
        }

        public void lambda$getFileNameOkHttp$0() {
            d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.please_check_download_icon_toolbar_for_captured_links), 1);
        }

        public static /* synthetic */ boolean lambda$onPostExecute$1(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
            return false;
        }

        public /* synthetic */ void lambda$onPostExecute$2(DownloadInfo downloadInfo, mi1 mi1Var, m30 m30Var) {
            if (mi1Var.m7286() == 0) {
                new kr0(IDMDownloadListener.this.mLightningView.getAppActivity()) { // from class: acr.browser.lightning.view.IDMDownloadListener.Connect.2
                    final /* synthetic */ DownloadInfo val$mDownloadInfo;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass2(Activity activity, DownloadInfo downloadInfo2) {
                        super(activity);
                        r3 = downloadInfo2;
                    }

                    @Override // i.xg0
                    public Void doInBackground() {
                        r3.setUri(Connect.this.downloadInfo.getUri()).setAudioUri(Connect.this.downloadInfo.getAudioUri());
                        r3.setCookies(Connect.this.downloadInfo.getCookies());
                        r3.setAdditionalHeaders(Connect.this.downloadInfo.getAdditionalHeaders());
                        r3.setInitialUrl(Connect.this.downloadInfo.getInitialUrl());
                        t80.m9252().m9257().m7447(r3.getUUID(), Connect.this.downloadInfo, null);
                        DownloadService.m10557(IDMDownloadListener.this.mLightningView.getAppActivity(), r3.getUUID(), null);
                        return null;
                    }

                    @Override // i.kr0, i.xg0
                    public void onPostExecute(Void r4) {
                        super.onPostExecute(r4);
                        if (!f30.m5275(IDMDownloadListener.this).f11030) {
                            d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.downloading_file, r3.getName()), 1);
                        }
                        if (f30.m5275(IDMDownloadListener.this).f11147) {
                            IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                        }
                    }
                }.execute();
            } else if (mi1Var.m7286() == 1) {
                IDMDownloadListener.this.showAddDialog(this.downloadInfo, true, null);
            }
        }

        @Override // i.xg0
        public Void doInBackground() {
            InputStream inputStream;
            ByteArrayOutputStream byteArrayOutputStream;
            try {
                if (TextUtils.isEmpty(this.downloadInfo.getHash())) {
                    Uri parse = Uri.parse(this.downloadInfo.getUri());
                    if (parse == null || parse.getScheme() == null || !(parse.getScheme().equalsIgnoreCase("file") || parse.getScheme().equalsIgnoreCase("content"))) {
                        this.torrentInfo = getFileNameOkHttp(this.downloadInfo, this.failed);
                    } else {
                        try {
                            inputStream = IDMDownloadListener.this.mLightningView.getAppActivity().getContentResolver().openInputStream(parse);
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    byte[] bArr = new byte[8192];
                                    while (true) {
                                        int read = inputStream.read(bArr);
                                        if (read < 0) {
                                            break;
                                        }
                                        byteArrayOutputStream.write(bArr, 0, read);
                                    }
                                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                                    TorrentInfo torrentInfo = new TorrentInfo(d43.m4336(byteArray));
                                    this.torrentInfo = torrentInfo;
                                    if (torrentInfo.isValid()) {
                                        ArrayList arrayList = new ArrayList();
                                        Iterator<AnnounceEntry> it = this.torrentInfo.trackers().iterator();
                                        while (it.hasNext()) {
                                            AnnounceEntry next = it.next();
                                            if (!TextUtils.isEmpty(next.url())) {
                                                arrayList.add(next.url());
                                            }
                                        }
                                        lx0 lx0Var = new lx0(d43.m4643(IDMDownloadListener.this.mLightningView.getAppActivity(), z41.m10297(this.torrentInfo)));
                                        if (!lx0Var.m7014() && !lx0.m6981(lx0Var.f9191, byteArray)) {
                                            this.torrentInfo = null;
                                        }
                                        if (this.torrentInfo != null) {
                                            Torrent torrent = new Torrent();
                                            torrent.setHash(z41.m10297(this.torrentInfo));
                                            this.downloadInfo.setName(this.torrentInfo.name());
                                            this.downloadInfo.setLength(this.torrentInfo.totalSize());
                                            torrent.setSequential(d43.m4567(IDMDownloadListener.this.mLightningView.getAppActivity()).f11080);
                                            this.downloadInfo.setDir(d43.m4505(IDMDownloadListener.this.mLightningView.getAppActivity(), d43.m4567(IDMDownloadListener.this.mLightningView.getAppActivity()).m7897(), 8, false));
                                            this.downloadInfo.setTorrent(torrent);
                                            this.downloadInfo.setTempTrackers(arrayList.size() > 0 ? (String[]) arrayList.toArray(new String[0]) : null);
                                        }
                                    } else {
                                        this.torrentInfo = null;
                                    }
                                } catch (Throwable unused) {
                                }
                            } catch (Throwable unused2) {
                                byteArrayOutputStream = null;
                            }
                        } catch (Throwable unused3) {
                            inputStream = null;
                            byteArrayOutputStream = null;
                        }
                        d43.m4387(inputStream);
                        d43.m4387(byteArrayOutputStream);
                    }
                } else {
                    TorrentInfo torrentInfo2 = new TorrentInfo(new File(this.downloadInfo.getTorrent().getTorrentFile()));
                    this.torrentInfo = torrentInfo2;
                    if (torrentInfo2.isValid()) {
                        this.downloadInfo.setName(this.torrentInfo.name());
                        this.downloadInfo.setLength(this.torrentInfo.totalSize());
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<AnnounceEntry> it2 = this.torrentInfo.trackers().iterator();
                        while (it2.hasNext()) {
                            AnnounceEntry next2 = it2.next();
                            if (!TextUtils.isEmpty(next2.url())) {
                                arrayList2.add(next2.url());
                            }
                        }
                        this.downloadInfo.setTempTrackers(arrayList2.size() > 0 ? (String[]) arrayList2.toArray(new String[0]) : null);
                        return null;
                    }
                }
            } catch (Exception unused4) {
            }
            return null;
        }

        @Override // i.xg0
        public void onPostExecute(Void r15) {
            CharSequence charSequence;
            try {
                this.dialog.dismiss();
            } catch (Throwable unused) {
            }
            if (this.cancel.get()) {
                return;
            }
            if (this.cancelOnFailure && this.failed.get()) {
                return;
            }
            DownloadInfo downloadInfo = IDMDownloadListener.this.mLightningView.getDownloadInfo();
            if (downloadInfo != null && !downloadInfo.isM3u8() && this.downloadInfo.getLength() > 0) {
                boolean z = true;
                if (TextUtils.isEmpty(this.downloadInfo.getUri()) || TextUtils.isEmpty(this.downloadInfo.getReferer()) || TextUtils.isEmpty(this.downloadInfo.getContentType()) || !((d43.m4430(this.downloadInfo.getReferer(), downloadInfo.getReferer()) || d43.m4430(this.downloadInfo.getReferer(), downloadInfo.getRefererOriginal())) && this.downloadInfo.getLength() == downloadInfo.getLength() && d43.m4431(this.downloadInfo.getContentType(), downloadInfo.getContentType()))) {
                    zi2 zi2Var = new zi2();
                    DownloadInfo downloadInfo2 = this.downloadInfo;
                    if (downloadInfo2.fileExists(zi2Var, downloadInfo2.getLength()) && zi2Var.m10369(downloadInfo, this.downloadInfo.getLength())) {
                        charSequence = TextUtils.concat(f30.m5271(IDMDownloadListener.this, R.string.possible_download_link), ". ", f30.m5271(IDMDownloadListener.this, R.string.file_name), ": ", d43.m4327(zi2Var.f17335));
                    } else {
                        charSequence = null;
                        z = false;
                    }
                } else {
                    charSequence = TextUtils.concat(f30.m5271(IDMDownloadListener.this, R.string.possible_download_link_short), ". ", f30.m5271(IDMDownloadListener.this, R.string.file_name), ": ", d43.m4327(downloadInfo.getName()));
                }
                if (z) {
                    new ei1(IDMDownloadListener.this.mLightningView.getAppActivity()).cancelable(false).title(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.files_detected)).canceledOnTouchOutside(false).content(charSequence).items(f30.m5271(IDMDownloadListener.this, R.string.update_existing_link), f30.m5271(IDMDownloadListener.this, R.string.add_new_download)).itemsCallbackSingleChoice(0, new h(5)).positiveText(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.action_ok)).negativeText(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.close)).onPositive(new e(this, downloadInfo, 2)).show();
                    return;
                }
            }
            IDMDownloadListener.this.showAddDialog(this.downloadInfo, false, this.torrentInfo);
        }

        @Override // i.xg0
        public void onPreExecute() {
            this.dialog = this.dialogBuilder.show();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class SaveBlobTask extends xg0 {
        private final String blobCacheOwner;
        private long blobId;
        private mi1 dialog;
        private ei1 dialogBuilder;
        private DownloadInfo downloadInfo;
        private volatile String error;
        private boolean overWrite;
        private final long progressTotal;
        private final ServiceWorkerDownloadBridge.Prepared workerDownload;
        private boolean workerFileOpened;
        private final Handler progressHandler = new Handler(Looper.getMainLooper());
        private final AtomicLong bytesWritten = new AtomicLong();
        private final AtomicBoolean progressPosted = new AtomicBoolean();
        private final AtomicBoolean progressClosed = new AtomicBoolean();
        private final Runnable progressUpdate = new f(this, 4);

        /* compiled from: RBMods */
        /* renamed from: acr.browser.lightning.view.IDMDownloadListener$SaveBlobTask$1 */
        /* loaded from: classes.dex */
        public class AnonymousClass1 implements JSInterface.IBlobDownloadListener {
            final /* synthetic */ CountDownLatch val$doneSignal;
            final /* synthetic */ CountDownLatch val$startSignal;

            public AnonymousClass1(CountDownLatch countDownLatch, CountDownLatch countDownLatch2) {
                r2 = countDownLatch;
                r3 = countDownLatch2;
            }

            @Override // acr.browser.lightning.view.JSInterface.IBlobDownloadListener
            public void onBytesWritten(int i2) {
                SaveBlobTask.this.onBytesWritten(i2);
            }

            @Override // acr.browser.lightning.view.JSInterface.IBlobDownloadListener
            public void onError(String str) {
                SaveBlobTask.this.error = str;
                r2.countDown();
                r3.countDown();
            }

            @Override // acr.browser.lightning.view.JSInterface.IBlobDownloadListener
            public void onFinished() {
                r2.countDown();
                r3.countDown();
            }

            @Override // acr.browser.lightning.view.JSInterface.IBlobDownloadListener
            public void onStarted() {
                r2.countDown();
            }
        }

        public SaveBlobTask(DownloadInfo downloadInfo, boolean z, String str, ServiceWorkerDownloadBridge.Prepared prepared) {
            this.overWrite = z;
            this.downloadInfo = downloadInfo;
            this.blobCacheOwner = str;
            this.workerDownload = prepared;
            long length = (prepared == null || prepared.getContentLength() < 0) ? downloadInfo.getLength() : prepared.getContentLength();
            this.progressTotal = length;
            this.dialogBuilder = new ei1(IDMDownloadListener.this.mLightningView.getAppActivity()).autoDismiss(true).cancelable(false).progress(length <= 0, 100, false).title(IDMDownloadListener.this.mLightningView.getAppActivity().getString(prepared == null ? R.string.saving_blob_x : R.string.downloading_file, downloadInfo.getName())).content(d43.m4674(0L, false)).positiveText(R.string.action_cancel).onPositive(new e(this, prepared, 3));
        }

        private void cleanup(boolean z) {
            ServiceWorkerDownloadBridge.Prepared prepared = this.workerDownload;
            if (prepared != null) {
                prepared.close();
            } else {
                try {
                    IDMDownloadListener.this.mLightningView.getJsInterface().cancelBlob(this.blobId);
                } catch (Throwable unused) {
                }
                try {
                    IDMDownloadListener.this.mLightningView.getJsInterface().setBlobDownloadListener(this.blobId, null);
                } catch (Throwable unused2) {
                }
            }
            if (z) {
                try {
                    lx0 lx0Var = new lx0(this.downloadInfo.getFile());
                    if (lx0Var.m7014()) {
                        lx0Var.m7000();
                    }
                } catch (Throwable unused3) {
                }
            }
        }

        public /* synthetic */ void lambda$new$0(ServiceWorkerDownloadBridge.Prepared prepared, mi1 mi1Var, m30 m30Var) {
            stopProgress();
            if (prepared != null) {
                prepared.close();
            }
            cancel();
        }

        public void onBytesWritten(int i2) {
            this.bytesWritten.addAndGet(i2);
            if (this.progressClosed.get() || !this.progressPosted.compareAndSet(false, true)) {
                return;
            }
            this.progressHandler.postDelayed(this.progressUpdate, 200L);
        }

        private void stopProgress() {
            this.progressClosed.set(true);
            this.progressHandler.removeCallbacks(this.progressUpdate);
        }

        public void updateProgress() {
            mi1 mi1Var;
            this.progressPosted.set(false);
            if (this.progressClosed.get() || isCancelled() || (mi1Var = this.dialog) == null || !mi1Var.isShowing()) {
                return;
            }
            long j = this.bytesWritten.get();
            String m4674 = d43.m4674(j, false);
            if (this.progressTotal > 0) {
                StringBuilder m5294 = f30.m5294(m4674, " / ");
                m5294.append(d43.m4674(this.progressTotal, false));
                m4674 = m5294.toString();
                this.dialog.m7279((int) Math.min(100.0d, (j / this.progressTotal) * 100.0d));
            }
            this.dialog.m7285(m4674);
        }

        /* JADX WARN: Code restructure failed: missing block: B:111:0x0385, code lost:
        
            if (r0 == null) goto L226;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0106, code lost:
        
            if (r0 != null) goto L225;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x038a, code lost:
        
            return null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0387, code lost:
        
            r0.close();
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x0185, code lost:
        
            if (r0 != null) goto L225;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x034a, code lost:
        
            if (r0 != null) goto L225;
         */
        /* JADX WARN: Code restructure failed: missing block: B:77:0x0260, code lost:
        
            if (r0 != null) goto L225;
         */
        /* JADX WARN: Code restructure failed: missing block: B:91:0x027f, code lost:
        
            if (r0 != null) goto L225;
         */
        /* JADX WARN: Removed duplicated region for block: B:21:0x00e2  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0104  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x010a A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:95:0x00f9  */
        @Override // i.xg0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Void doInBackground() {
            ServiceWorkerDownloadBridge.Prepared prepared;
            String str;
            boolean isEmpty;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            boolean z = false;
            try {
                try {
                    this.downloadInfo.setThreadnum(1, true);
                    if (this.downloadInfo.isMoveFile()) {
                        String m7603 = d43.m4566(IDMDownloadListener.this.mLightningView.getAppActivity()).m7603("idm_pref_move_files_download_finish_path", "");
                        if (!TextUtils.isEmpty(m7603) && !m7603.equals(this.downloadInfo.getDir())) {
                            lx0 lx0Var = new lx0(this.downloadInfo.getDir(), this.downloadInfo.getName());
                            boolean m6966 = lx0.m6966(lx0Var, new lx0(m7603));
                            if (!d43.m4566(IDMDownloadListener.this.mLightningView.getAppActivity()).m7605("idm_pref_move_files_different_storage", true) || !m6966) {
                                lx0 lx0Var2 = new lx0(d43.m4584(this.downloadInfo.getDir(), m7603, d43.m4566(IDMDownloadListener.this.mLightningView.getAppActivity()).m7605("idm_pref_move_file_disable_cataloguing", true)));
                                if (!lx0Var2.f9191.equals(lx0Var.f9191.getParentFile()) && !lx0Var2.f9191.equals(lx0Var.f9191)) {
                                    str = this.downloadInfo.getFile();
                                    this.downloadInfo.setDir(lx0Var2.f9191.getAbsolutePath());
                                    DownloadInfo downloadInfo = this.downloadInfo;
                                    IDMDownloadListener.this.mLightningView.getAppActivity();
                                    downloadInfo.setName(d43.m4506(this.downloadInfo, false));
                                    isEmpty = TextUtils.isEmpty(str);
                                    boolean z2 = this.overWrite;
                                    if (isEmpty) {
                                        if (z2) {
                                            d43.m4406(str);
                                        }
                                    } else if (!z2) {
                                        DownloadInfo downloadInfo2 = this.downloadInfo;
                                        IDMDownloadListener.this.mLightningView.getAppActivity();
                                        downloadInfo2.setName(d43.m4506(this.downloadInfo, true));
                                    }
                                    if (isCancelled()) {
                                        try {
                                            t80.m9252().m9258(this.downloadInfo.getUUID());
                                        } catch (Throwable unused) {
                                        }
                                        t80.m9252().m9257().m7419(this.downloadInfo);
                                        if (this.workerDownload != null) {
                                            lx0 lx0Var3 = new lx0(this.downloadInfo.getFile());
                                            lx0Var3.f9191.getParentFile().mkdirs();
                                            FileOutputStream m7025 = lx0Var3.m7025(null);
                                            try {
                                                if (m7025 == null) {
                                                    throw new IOException("Cannot open download destination");
                                                }
                                                this.workerFileOpened = true;
                                                long writeTo = this.workerDownload.writeTo(m7025, new BooleanSupplier() { // from class: acr.browser.lightning.view.n
                                                    @Override // java.util.function.BooleanSupplier
                                                    public final boolean getAsBoolean() {
                                                        return IDMDownloadListener.SaveBlobTask.this.isCancelled();
                                                    }
                                                }, new IntConsumer() { // from class: acr.browser.lightning.view.o
                                                    @Override // java.util.function.IntConsumer
                                                    public final void accept(int i2) {
                                                        IDMDownloadListener.SaveBlobTask.this.onBytesWritten(i2);
                                                    }
                                                });
                                                m7025.flush();
                                                m7025.getFD().sync();
                                                this.downloadInfo.setLength(writeTo);
                                                m7025.close();
                                                if (isCancelled()) {
                                                    cleanup(true);
                                                    this.downloadInfo.setState(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_textAppearanceSearchResultTitle);
                                                    t80.m9252().m9257().m7419(this.downloadInfo);
                                                    prepared = this.workerDownload;
                                                }
                                            } finally {
                                            }
                                        } else {
                                            this.blobId = IDMDownloadListener.this.mLightningView.getJsInterface().nextBlobId();
                                            CountDownLatch countDownLatch = new CountDownLatch(1);
                                            CountDownLatch countDownLatch2 = new CountDownLatch(1);
                                            IDMDownloadListener.this.mLightningView.getJsInterface().setBlobDownloadListener(this.blobId, new JSInterface.IBlobDownloadListener() { // from class: acr.browser.lightning.view.IDMDownloadListener.SaveBlobTask.1
                                                final /* synthetic */ CountDownLatch val$doneSignal;
                                                final /* synthetic */ CountDownLatch val$startSignal;

                                                public AnonymousClass1(CountDownLatch countDownLatch3, CountDownLatch countDownLatch22) {
                                                    r2 = countDownLatch3;
                                                    r3 = countDownLatch22;
                                                }

                                                @Override // acr.browser.lightning.view.JSInterface.IBlobDownloadListener
                                                public void onBytesWritten(int i2) {
                                                    SaveBlobTask.this.onBytesWritten(i2);
                                                }

                                                @Override // acr.browser.lightning.view.JSInterface.IBlobDownloadListener
                                                public void onError(String str2) {
                                                    SaveBlobTask.this.error = str2;
                                                    r2.countDown();
                                                    r3.countDown();
                                                }

                                                @Override // acr.browser.lightning.view.JSInterface.IBlobDownloadListener
                                                public void onFinished() {
                                                    r2.countDown();
                                                    r3.countDown();
                                                }

                                                @Override // acr.browser.lightning.view.JSInterface.IBlobDownloadListener
                                                public void onStarted() {
                                                    r2.countDown();
                                                }
                                            });
                                            String replace = this.downloadInfo.getFile().replace("\\", "\\\\").replace("'", "\\'");
                                            String replace2 = this.downloadInfo.getUri().replace("\\", "\\\\").replace("'", "\\'");
                                            rz0.m8940(IDMDownloadListener.this.mLightningView.getWebView(), "(function(){var id=" + this.blobId + ",C=131072,J=window.JSInterface,u='" + replace2 + "';function done(){if(window.__idm_blobs)window.__idm_blobs.release(u," + JSONObject.quote(this.blobCacheOwner) + ",true)}function process(b){var o=0;J.saveBlobStart(id,'" + replace + "');function p(){if(o>=b.size){done();J.saveBlobEnd(id);return}var r=new FileReader;r.onload=function(){var d=r.result,i=d.indexOf(',');J.saveBlobChunk(id,i>=0?d.substring(i+1):d);o+=C;p()};r.onerror=function(){done();J.saveBlobError(id,'FileReader error at offset '+o)};r.readAsDataURL(b.slice(o,o+C))}p()}function tryXhr(){var x=new XMLHttpRequest;x.responseType='blob';x.timeout=300000;x.onload=function(){process(x.response)};x.onerror=function(){done();J.saveBlobError(id,'XHR failed for '+u)};x.ontimeout=function(){done();J.saveBlobError(id,'XHR timed out')};x.open('GET',u);x.send()}var cached=window.__idm_blobs&&window.__idm_blobs.get(u);if(cached){process(cached)}else if(typeof fetch==='function'){fetch(u).then(function(r){if(!r.ok)throw new Error('HTTP '+r.status);return r.blob()}).then(function(b){process(b)}).catch(function(e){done();tryXhr()})}else{tryXhr()}})();", null);
                                            if (!countDownLatch3.await(30L, timeUnit) && !isCancelled()) {
                                                this.error = IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.download_error, this.downloadInfo.getName());
                                                cleanup(false);
                                            } else if (isCancelled()) {
                                                cleanup(true);
                                                prepared = this.workerDownload;
                                            } else {
                                                long currentTimeMillis = System.currentTimeMillis() + 3600000;
                                                while (true) {
                                                    if (countDownLatch22.await(1L, timeUnit)) {
                                                        break;
                                                    }
                                                    if (isCancelled()) {
                                                        cleanup(true);
                                                        prepared = this.workerDownload;
                                                    } else if (System.currentTimeMillis() > currentTimeMillis) {
                                                        this.error = IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.blob_download_timed_out);
                                                        cleanup(true);
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        if (TextUtils.isEmpty(this.error)) {
                                            try {
                                                long m7021 = new lx0(this.downloadInfo.getFile()).m7021(false);
                                                if (m7021 > 0) {
                                                    this.downloadInfo.setLength(m7021);
                                                }
                                            } catch (Throwable unused2) {
                                            }
                                            this.downloadInfo.finished();
                                            this.downloadInfo.setCompletedOn(System.currentTimeMillis());
                                            ArrayList arrayList = new ArrayList();
                                            arrayList.add(new ThreadInfo(this.downloadInfo.getLength(), this.downloadInfo.getLength(), this.downloadInfo.getUUID(), 0));
                                            t80.m9252().m9257().m7422(this.downloadInfo, arrayList);
                                            rz0.m9082(IDMDownloadListener.this.mLightningView.getAppActivity(), new Intent(IDMDownloadListener.this.mLightningView.getAppActivity(), (Class<?>) MediaScannerService.class).setAction("com.turbr00t.idm:action_media_scanner").putExtra("path", this.downloadInfo.getFile()));
                                        } else {
                                            this.downloadInfo.setState(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_textAppearanceSearchResultTitle);
                                            t80.m9252().m9257().m7419(this.downloadInfo);
                                        }
                                        prepared = this.workerDownload;
                                    } else {
                                        prepared = this.workerDownload;
                                    }
                                }
                            }
                        }
                    }
                    str = null;
                    isEmpty = TextUtils.isEmpty(str);
                    boolean z22 = this.overWrite;
                    if (isEmpty) {
                    }
                    if (isCancelled()) {
                    }
                } catch (Exception e) {
                    this.error = e.getMessage() != null ? e.getMessage() : e.toString();
                    if (this.workerDownload != null && this.workerFileOpened) {
                        z = true;
                    }
                    cleanup(z);
                    if (this.workerDownload != null) {
                        this.downloadInfo.setState(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_textAppearanceSearchResultTitle);
                        t80.m9252().m9257().m7419(this.downloadInfo);
                    }
                    prepared = this.workerDownload;
                }
            } catch (Throwable th) {
                ServiceWorkerDownloadBridge.Prepared prepared2 = this.workerDownload;
                if (prepared2 != null) {
                    prepared2.close();
                }
                throw th;
            }
        }

        @Override // i.xg0
        public void onCancelled(Void r3, Throwable th) {
            stopProgress();
            if (this.workerDownload == null) {
                IDMDownloadListener.this.releaseBlobCacheEntry(this.downloadInfo.getUri(), this.blobCacheOwner, true);
            }
            try {
                this.dialog.dismiss();
            } catch (Throwable unused) {
            }
        }

        @Override // i.xg0
        public void onPostExecute(Void r5) {
            stopProgress();
            if (this.workerDownload == null) {
                IDMDownloadListener.this.releaseBlobCacheEntry(this.downloadInfo.getUri(), this.blobCacheOwner, true);
            }
            try {
                this.dialog.dismiss();
            } catch (Throwable unused) {
            }
            boolean isEmpty = TextUtils.isEmpty(this.error);
            IDMDownloadListener iDMDownloadListener = IDMDownloadListener.this;
            if (isEmpty) {
                d43.m4244(iDMDownloadListener.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.download_complete, this.downloadInfo.getName()), 1);
            } else {
                d43.m4315(iDMDownloadListener.mLightningView.getAppActivity(), this.error, 1);
            }
            if (f30.m5275(IDMDownloadListener.this).f11147) {
                IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
            }
        }

        @Override // i.xg0
        public void onPreExecute() {
            this.dialog = this.dialogBuilder.show();
            this.progressUpdate.run();
        }
    }

    public IDMDownloadListener(WClient wClient, LightningView lightningView) {
        this.mWClient = wClient;
        this.mLightningView = lightningView;
    }

    public static void applySystemDownloadManagerSelection(DownloadInfo downloadInfo, boolean z) {
        downloadInfo.setSystemDownload(z);
        if (z) {
            downloadInfo.setResume(Resume.NO);
        }
    }

    public static String buildBlobMetadataScript(String str) {
        return "(function(){try{var c=window.__idm_blobs,m=c&&typeof c.getMetadata==='function'?c.getMetadata(" + JSONObject.quote(str) + "):null;if(!m)return null;function s(v,n){return typeof v==='string'?v.substring(0,n):''}var z=typeof m.size==='number'&&m.size>=0&&m.size<=9007199254740991?Math.floor(m.size):-1;return{fileName:s(m.fileName,1024),extension:s(m.extension,64),mimeType:s(m.mimeType,256),size:z,isFile:m.isFile===true};}catch(e){return null;}})()";
    }

    public static void configureSystemDownloadManagerCheckbox(final CheckBox checkBox, DownloadInfo downloadInfo, final int i2, boolean z) {
        checkBox.setOnCheckedChangeListener(null);
        checkBox.setCheckedImmediate(false);
        final ColorStateList colorStateList = ((bq) checkBox.getCompoundDrawables()[0]).f3370;
        final ColorStateList textColors = checkBox.getTextColors();
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: i.fx0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                IDMDownloadListener.lambda$configureSystemDownloadManagerCheckbox$0(CheckBox.this, i2, colorStateList, textColors, compoundButton, z2);
            }
        });
        boolean m10568 = DownloadService.m10568(downloadInfo);
        checkBox.setVisibility(m10568 ? 0 : 8);
        if (m10568 && z) {
            checkBox.setChecked(true);
        }
    }

    private void evaluateBlobMetadata(String str, n9 n9Var) {
        EWebView webView = this.mLightningView.getWebView();
        if (webView != null) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            xd xdVar = new xd(this, atomicBoolean, webView, n9Var, 14);
            webView.postDelayed(xdVar, BLOB_METADATA_TIMEOUT_MILLIS);
            rz0.m8934(webView, buildBlobMetadataScript(str), new gx0(this, atomicBoolean, webView, xdVar, n9Var, 0));
        }
    }

    private static String getDataUriMimeType(String str) {
        int indexOf = str.indexOf(44);
        if (indexOf <= 5) {
            return "";
        }
        String substring = str.substring(5, indexOf);
        int indexOf2 = substring.indexOf(59);
        if (indexOf2 != -1) {
            substring = substring.substring(0, indexOf2);
        }
        return substring.contains("/") ? substring : "";
    }

    private static boolean isSafeBlobExtension(String str) {
        if (TextUtils.isEmpty(str) || !str.startsWith(".") || str.length() == 1 || str.equals("..")) {
            return TextUtils.isEmpty(str);
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt < ' ' || charAt == '/' || charAt == '\\' || charAt == ':' || charAt == '*' || charAt == '?' || charAt == '\"' || charAt == '<' || charAt == '>' || charAt == '|') {
                return false;
            }
        }
        return true;
    }

    public static void lambda$configureSystemDownloadManagerCheckbox$0(CheckBox checkBox, int i2, ColorStateList colorStateList, ColorStateList colorStateList2, CompoundButton compoundButton, boolean z) {
        if (z) {
            checkBox.m2624(i2);
            checkBox.setTextColor(i2);
            return;
        }
        checkBox.getClass();
        try {
            checkBox.f1741 = colorStateList;
            if (colorStateList != null) {
                checkBox.f1739.m3812(colorStateList);
            }
            checkBox.setCheckedImmediate(checkBox.isChecked());
        } catch (Exception unused) {
        }
        checkBox.setTextColor(colorStateList2);
    }

    public /* synthetic */ void lambda$evaluateBlobMetadata$1(AtomicBoolean atomicBoolean, EWebView eWebView, n9 n9Var) {
        if (atomicBoolean.compareAndSet(false, true) && this.mLightningView.getWebView() == eWebView) {
            n9Var.mo1159(null);
        }
    }

    public /* synthetic */ void lambda$evaluateBlobMetadata$2(AtomicBoolean atomicBoolean, EWebView eWebView, Runnable runnable, n9 n9Var, String str) {
        if (atomicBoolean.compareAndSet(false, true)) {
            eWebView.removeCallbacks(runnable);
            if (this.mLightningView.getWebView() == eWebView) {
                n9Var.mo1159(parseBlobMetadataResult(str));
            }
        }
    }

    public /* synthetic */ void lambda$onDownloadStart$3(String str, String str2, String str3, String str4, String str5, long j, Map map, ServiceWorkerDownloadBridge.Prepared prepared) {
        if (prepared == null) {
            onDownloadStart(str, str2, str3, str4, str5, j, false, map);
        } else {
            onDownloadStartResolved(str, str2, str3, str4, str5, j, false, null, map, false, null, prepared);
        }
    }

    public static /* synthetic */ boolean lambda$onDownloadStartResolved$5(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:192:0x00bf, code lost:
    
        if (r9.contains("#") != false) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x019d, code lost:
    
        if (r10.toLowerCase(r15).endsWith(".torrent") == false) goto L313;
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0173  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void lambda$onDownloadStartResolved$6(boolean z, String str, ServiceWorkerDownloadBridge.Prepared prepared, String str2, BlobDownloadMetadata blobDownloadMetadata, long j, String str3, String str4, DownloadInfo downloadInfo, String str5, String str6, Map map, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        String str7;
        AtomicInteger atomicInteger;
        AtomicInteger atomicInteger2;
        String str8;
        DownloadInfo additionalHeaders;
        Connect connect;
        zi2 zi2Var;
        DownloadInfo downloadInfo2;
        CharSequence charSequence;
        boolean z6;
        Locale locale;
        String str9;
        String substring;
        if (!z) {
            try {
                this.mWClient.onDownloadStart(this.mLightningView.getId(), str);
            } catch (Throwable unused) {
            }
        }
        boolean m4238 = d43.m4238("data:", str);
        boolean m42382 = d43.m4238("blob:", str);
        boolean z7 = m4238 || m42382 || prepared != null;
        String resolveBlobMimeType = m42382 ? resolveBlobMimeType(str2, blobDownloadMetadata) : str2;
        long j2 = j;
        if (m42382) {
            j2 = resolveBlobContentLength(j2, blobDownloadMetadata);
        }
        if (TextUtils.isEmpty(resolveBlobMimeType)) {
            if (m4238) {
                resolveBlobMimeType = getDataUriMimeType(str);
            }
            try {
                if (TextUtils.isEmpty(resolveBlobMimeType)) {
                    z3 = m4238;
                    try {
                        if (str.contains("?")) {
                            String substring2 = str.substring(str.lastIndexOf(63));
                            z4 = m42382;
                            try {
                                int indexOf = substring2.indexOf("&mime=");
                                z5 = z7;
                                String str10 = resolveBlobMimeType;
                                try {
                                    if (indexOf != -1) {
                                        substring = substring2.substring(indexOf + 6);
                                        if (substring.contains("&")) {
                                            substring = substring.substring(0, substring.indexOf(38));
                                        }
                                        if (substring.contains("#")) {
                                            substring = substring.substring(0, substring.indexOf(35));
                                        }
                                        resolveBlobMimeType = substring;
                                    } else if (substring2.startsWith("mime=")) {
                                        substring = substring2.substring(5);
                                        if (substring.contains("&")) {
                                            substring = substring.substring(0, substring.indexOf(38));
                                        }
                                    } else {
                                        resolveBlobMimeType = str10;
                                    }
                                    if (!TextUtils.isEmpty(resolveBlobMimeType)) {
                                        try {
                                            resolveBlobMimeType = URLDecoder.decode(resolveBlobMimeType, "UTF-8");
                                        } catch (Exception unused2) {
                                        }
                                    }
                                } catch (Exception unused3) {
                                    resolveBlobMimeType = "";
                                    if (z3) {
                                        resolveBlobMimeType = "text/plain";
                                    }
                                    String m4464 = d43.m4464(resolveBlobMimeType);
                                    if (z4) {
                                    }
                                    if (TextUtils.isEmpty(str7)) {
                                    }
                                    atomicInteger = new AtomicInteger(d43.m4533(str7, resolveBlobMimeType));
                                    if (z5) {
                                    }
                                    atomicInteger2 = atomicInteger;
                                    str8 = resolveBlobMimeType;
                                    additionalHeaders = new DownloadInfo(true).setDir(d43.m4505(this.mLightningView.getAppActivity(), d43.m4567(this.mLightningView.getAppActivity()).m7897(), atomicInteger2.get(), downloadInfo == null && downloadInfo.isHidden())).setName(str7).setUri(str).setReferer(str5).setContentType(m4464).setType(atomicInteger2.get()).setUserAgent(str6).setProxy(d43.m4567(this.mLightningView.getAppActivity()).f11258).setMaxRetries(d43.m4561(this.mLightningView.getAppActivity(), false).f11026).setRetry(d43.m4561(this.mLightningView.getAppActivity(), false).f11024).setWifiOnly(d43.m4561(this.mLightningView.getAppActivity(), false).f11001).setThreadnum(d43.m4561(this.mLightningView.getAppActivity(), false).f11066, true).setDefaultLimits(this.mLightningView.getAppActivity()).setLength(j2).setAdditionalHeaders(d43.m4459(map));
                                    additionalHeaders.setRefererOriginal(additionalHeaders.getReferer());
                                    d43.m4227(additionalHeaders);
                                    if (downloadInfo != null) {
                                        if (TextUtils.isEmpty(str)) {
                                        }
                                        zi2Var = new zi2();
                                        if (additionalHeaders.fileExists(zi2Var, additionalHeaders.getLength())) {
                                        }
                                        charSequence = null;
                                        z6 = false;
                                        if (z6) {
                                        }
                                    }
                                    if (!z5) {
                                    }
                                }
                            } catch (Exception unused4) {
                                z5 = z7;
                                resolveBlobMimeType = "";
                                if (z3) {
                                }
                                String m44642 = d43.m4464(resolveBlobMimeType);
                                if (z4) {
                                }
                                if (TextUtils.isEmpty(str7)) {
                                }
                                atomicInteger = new AtomicInteger(d43.m4533(str7, resolveBlobMimeType));
                                if (z5) {
                                }
                                atomicInteger2 = atomicInteger;
                                str8 = resolveBlobMimeType;
                                additionalHeaders = new DownloadInfo(true).setDir(d43.m4505(this.mLightningView.getAppActivity(), d43.m4567(this.mLightningView.getAppActivity()).m7897(), atomicInteger2.get(), downloadInfo == null && downloadInfo.isHidden())).setName(str7).setUri(str).setReferer(str5).setContentType(m44642).setType(atomicInteger2.get()).setUserAgent(str6).setProxy(d43.m4567(this.mLightningView.getAppActivity()).f11258).setMaxRetries(d43.m4561(this.mLightningView.getAppActivity(), false).f11026).setRetry(d43.m4561(this.mLightningView.getAppActivity(), false).f11024).setWifiOnly(d43.m4561(this.mLightningView.getAppActivity(), false).f11001).setThreadnum(d43.m4561(this.mLightningView.getAppActivity(), false).f11066, true).setDefaultLimits(this.mLightningView.getAppActivity()).setLength(j2).setAdditionalHeaders(d43.m4459(map));
                                additionalHeaders.setRefererOriginal(additionalHeaders.getReferer());
                                d43.m4227(additionalHeaders);
                                if (downloadInfo != null) {
                                }
                                if (!z5) {
                                }
                            }
                        }
                    } catch (Exception unused5) {
                        z4 = m42382;
                        z5 = z7;
                        resolveBlobMimeType = "";
                        if (z3) {
                        }
                        String m446422 = d43.m4464(resolveBlobMimeType);
                        if (z4) {
                        }
                        if (TextUtils.isEmpty(str7)) {
                        }
                        atomicInteger = new AtomicInteger(d43.m4533(str7, resolveBlobMimeType));
                        if (z5) {
                        }
                        atomicInteger2 = atomicInteger;
                        str8 = resolveBlobMimeType;
                        additionalHeaders = new DownloadInfo(true).setDir(d43.m4505(this.mLightningView.getAppActivity(), d43.m4567(this.mLightningView.getAppActivity()).m7897(), atomicInteger2.get(), downloadInfo == null && downloadInfo.isHidden())).setName(str7).setUri(str).setReferer(str5).setContentType(m446422).setType(atomicInteger2.get()).setUserAgent(str6).setProxy(d43.m4567(this.mLightningView.getAppActivity()).f11258).setMaxRetries(d43.m4561(this.mLightningView.getAppActivity(), false).f11026).setRetry(d43.m4561(this.mLightningView.getAppActivity(), false).f11024).setWifiOnly(d43.m4561(this.mLightningView.getAppActivity(), false).f11001).setThreadnum(d43.m4561(this.mLightningView.getAppActivity(), false).f11066, true).setDefaultLimits(this.mLightningView.getAppActivity()).setLength(j2).setAdditionalHeaders(d43.m4459(map));
                        additionalHeaders.setRefererOriginal(additionalHeaders.getReferer());
                        d43.m4227(additionalHeaders);
                        if (downloadInfo != null) {
                        }
                        if (!z5) {
                        }
                    }
                } else {
                    z3 = m4238;
                }
                z4 = m42382;
                z5 = z7;
                resolveBlobMimeType = resolveBlobMimeType;
            } catch (Exception unused6) {
                z3 = m4238;
            }
        } else {
            z3 = m4238;
            z4 = m42382;
            z5 = z7;
        }
        if (z3 && TextUtils.isEmpty(resolveBlobMimeType)) {
            resolveBlobMimeType = "text/plain";
        }
        String m4464222 = d43.m4464(resolveBlobMimeType);
        if (z4) {
            str7 = "";
        } else {
            int indexOf2 = str.indexOf("#");
            if (indexOf2 != -1) {
                String substring3 = str.substring(indexOf2 + 1);
                if (substring3.startsWith("filename=")) {
                    str7 = substring3.substring(9).trim();
                    if (TextUtils.isEmpty(str7) && blobDownloadMetadata != null && (!TextUtils.isEmpty(blobDownloadMetadata.fileName) || TextUtils.isEmpty(str3))) {
                        str7 = resolveBlobMetadataFileName(blobDownloadMetadata, m4464222);
                    }
                }
            }
            str7 = "";
            if (TextUtils.isEmpty(str7)) {
                str7 = resolveBlobMetadataFileName(blobDownloadMetadata, m4464222);
            }
        }
        if (TextUtils.isEmpty(str7)) {
            if (z3) {
                Locale locale2 = Locale.ROOT;
                str9 = f30.m5292("https://apps2sd.info/", UUID.randomUUID().toString());
            } else {
                str9 = str;
            }
            str7 = d43.m4536(str9, str4, m4464222, str3);
        }
        atomicInteger = new AtomicInteger(d43.m4533(str7, resolveBlobMimeType));
        if (z5 && d43.f4106.get()) {
            Locale locale3 = Locale.ROOT;
            str8 = resolveBlobMimeType;
            if (str.toLowerCase(locale3).startsWith("magnet:?")) {
                locale = locale3;
            } else {
                if (TextUtils.isEmpty(str7)) {
                    locale = locale3;
                } else {
                    locale = locale3;
                }
                if (TextUtils.isEmpty(m4464222) || !m4464222.equalsIgnoreCase("application/x-bittorrent")) {
                    atomicInteger2 = atomicInteger;
                }
            }
            atomicInteger.set(8);
            Locale locale4 = locale;
            DownloadInfo additionalHeaders2 = new DownloadInfo(true).setDir(d43.m4505(this.mLightningView.getAppActivity(), d43.m4567(this.mLightningView.getAppActivity()).m7897(), atomicInteger.get(), downloadInfo != null && downloadInfo.isHidden())).setName(str7).setUri(str).setReferer(str.toLowerCase(locale4).startsWith("magnet:?") ? "" : str5).setContentType(m4464222).setType(atomicInteger.get()).setUserAgent(str6).setProxy(d43.m4567(this.mLightningView.getAppActivity()).f11258).setMaxRetries(d43.m4561(this.mLightningView.getAppActivity(), false).f11026).setRetry(d43.m4561(this.mLightningView.getAppActivity(), false).f11024).setWifiOnly(d43.m4561(this.mLightningView.getAppActivity(), false).f11001).setThreadnum(d43.m4561(this.mLightningView.getAppActivity(), false).f11066, true).setDefaultLimits(this.mLightningView.getAppActivity()).setLength(j2).setAdditionalHeaders(d43.m4459(map));
            additionalHeaders2.setRefererOriginal(additionalHeaders2.getReferer());
            d43.m4227(additionalHeaders2);
            if (str.toLowerCase(locale4).startsWith("magnet:?")) {
                error_code error_codeVar = new error_code();
                add_torrent_params parse_magnet_uri = add_torrent_params.parse_magnet_uri(str, error_codeVar);
                if (error_codeVar.value() == 0) {
                    additionalHeaders2.setName(parse_magnet_uri.getName());
                    Torrent torrent = new Torrent();
                    torrent.setHash(z41.m10296(parse_magnet_uri));
                    torrent.setSequential(d43.m4567(this.mLightningView.getAppActivity()).f11080);
                    additionalHeaders2.setDir(d43.m4505(this.mLightningView.getAppActivity(), d43.m4567(this.mLightningView.getAppActivity()).m7897(), 8, false));
                    additionalHeaders2.setTorrent(torrent);
                    ArrayList arrayList = new ArrayList();
                    if (parse_magnet_uri.get_trackers() != null) {
                        for (int i2 = 0; i2 < parse_magnet_uri.get_trackers().size(); i2++) {
                            if (!TextUtils.isEmpty(parse_magnet_uri.get_trackers().get(i2))) {
                                arrayList.add(parse_magnet_uri.get_trackers().get(i2));
                            }
                        }
                    }
                    additionalHeaders2.setTempTrackers(arrayList.size() > 0 ? (String[]) arrayList.toArray(new String[0]) : null);
                }
            }
            connect = new Connect(additionalHeaders2, z2, z);
            connect.execute();
        }
        atomicInteger2 = atomicInteger;
        str8 = resolveBlobMimeType;
        additionalHeaders = new DownloadInfo(true).setDir(d43.m4505(this.mLightningView.getAppActivity(), d43.m4567(this.mLightningView.getAppActivity()).m7897(), atomicInteger2.get(), downloadInfo == null && downloadInfo.isHidden())).setName(str7).setUri(str).setReferer(str5).setContentType(m4464222).setType(atomicInteger2.get()).setUserAgent(str6).setProxy(d43.m4567(this.mLightningView.getAppActivity()).f11258).setMaxRetries(d43.m4561(this.mLightningView.getAppActivity(), false).f11026).setRetry(d43.m4561(this.mLightningView.getAppActivity(), false).f11024).setWifiOnly(d43.m4561(this.mLightningView.getAppActivity(), false).f11001).setThreadnum(d43.m4561(this.mLightningView.getAppActivity(), false).f11066, true).setDefaultLimits(this.mLightningView.getAppActivity()).setLength(j2).setAdditionalHeaders(d43.m4459(map));
        additionalHeaders.setRefererOriginal(additionalHeaders.getReferer());
        d43.m4227(additionalHeaders);
        if (downloadInfo != null && j2 > 0) {
            if (!TextUtils.isEmpty(str) || TextUtils.isEmpty(str5) || TextUtils.isEmpty(m4464222) || !((d43.m4430(str5, downloadInfo.getReferer()) || d43.m4430(str5, downloadInfo.getRefererOriginal())) && j2 == downloadInfo.getLength() && d43.m4431(m4464222, downloadInfo.getContentType()))) {
                zi2Var = new zi2();
                if (additionalHeaders.fileExists(zi2Var, additionalHeaders.getLength())) {
                    downloadInfo2 = downloadInfo;
                } else {
                    downloadInfo2 = downloadInfo;
                    if (zi2Var.m10369(downloadInfo2, additionalHeaders.getLength())) {
                        charSequence = TextUtils.concat(this.mLightningView.getAppActivity().getString(R.string.possible_download_link), ". ", this.mLightningView.getAppActivity().getString(R.string.file_name), ": ", d43.m4327(zi2Var.f17335));
                        z6 = true;
                    }
                }
                charSequence = null;
                z6 = false;
            } else {
                charSequence = TextUtils.concat(this.mLightningView.getAppActivity().getString(R.string.possible_download_link_short), ". ", this.mLightningView.getAppActivity().getString(R.string.file_name), ": ", d43.m4327(downloadInfo.getName()));
                downloadInfo2 = downloadInfo;
                z6 = true;
            }
            if (z6) {
                new ei1(this.mLightningView.getAppActivity()).cancelable(false).title(this.mLightningView.getAppActivity().getString(R.string.files_detected)).content(charSequence).items(this.mLightningView.getAppActivity().getString(R.string.update_existing_link), this.mLightningView.getAppActivity().getString(R.string.add_new_download)).itemsCallbackSingleChoice(0, new jw0(3)).positiveText(this.mLightningView.getAppActivity().getString(R.string.action_ok)).negativeText(this.mLightningView.getAppActivity().getString(R.string.close)).onPositive(new li1() { // from class: acr.browser.lightning.view.IDMDownloadListener.2
                    final /* synthetic */ DownloadInfo val$downloadInfo;
                    final /* synthetic */ DownloadInfo val$mDownloadInfo;

                    /* compiled from: RBMods */
                    /* renamed from: acr.browser.lightning.view.IDMDownloadListener$2$1 */
                    /* loaded from: classes.dex */
                    public class AnonymousClass1 extends kr0 {
                        public AnonymousClass1(Activity activity) {
                            super(activity);
                        }

                        @Override // i.xg0
                        public Void doInBackground() {
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            r2.setUri(r3.getUri()).setAudioUri(r3.getAudioUri());
                            AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                            r2.setCookies(r3.getCookies());
                            AnonymousClass2 anonymousClass23 = AnonymousClass2.this;
                            r2.setAdditionalHeaders(r3.getAdditionalHeaders());
                            AnonymousClass2 anonymousClass24 = AnonymousClass2.this;
                            r2.setInitialUrl(r3.getInitialUrl());
                            t80.m9252().m9257().m7447(r2.getUUID(), r3, null);
                            DownloadService.m10557(IDMDownloadListener.this.mLightningView.getAppActivity(), r2.getUUID(), null);
                            return null;
                        }

                        @Override // i.kr0, i.xg0
                        public void onPostExecute(Void r4) {
                            super.onPostExecute(r4);
                            if (!f30.m5275(IDMDownloadListener.this).f11030) {
                                d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.downloading_file, r2.getName()), 1);
                            }
                            if (f30.m5275(IDMDownloadListener.this).f11147) {
                                IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                            }
                        }
                    }

                    public AnonymousClass2(DownloadInfo downloadInfo22, DownloadInfo additionalHeaders3) {
                        r2 = downloadInfo22;
                        r3 = additionalHeaders3;
                    }

                    @Override // i.li1
                    public void onClick(mi1 mi1Var, m30 m30Var) {
                        if (mi1Var.m7286() == 0) {
                            new kr0(IDMDownloadListener.this.mLightningView.getAppActivity()) { // from class: acr.browser.lightning.view.IDMDownloadListener.2.1
                                public AnonymousClass1(Activity activity) {
                                    super(activity);
                                }

                                @Override // i.xg0
                                public Void doInBackground() {
                                    AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                    r2.setUri(r3.getUri()).setAudioUri(r3.getAudioUri());
                                    AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                                    r2.setCookies(r3.getCookies());
                                    AnonymousClass2 anonymousClass23 = AnonymousClass2.this;
                                    r2.setAdditionalHeaders(r3.getAdditionalHeaders());
                                    AnonymousClass2 anonymousClass24 = AnonymousClass2.this;
                                    r2.setInitialUrl(r3.getInitialUrl());
                                    t80.m9252().m9257().m7447(r2.getUUID(), r3, null);
                                    DownloadService.m10557(IDMDownloadListener.this.mLightningView.getAppActivity(), r2.getUUID(), null);
                                    return null;
                                }

                                @Override // i.kr0, i.xg0
                                public void onPostExecute(Void r4) {
                                    super.onPostExecute(r4);
                                    if (!f30.m5275(IDMDownloadListener.this).f11030) {
                                        d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.downloading_file, r2.getName()), 1);
                                    }
                                    if (f30.m5275(IDMDownloadListener.this).f11147) {
                                        IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                                    }
                                }
                            }.execute();
                        } else if (mi1Var.m7286() == 1) {
                            IDMDownloadListener.this.showAddDialog(r3, true, null);
                        }
                    }
                }).show();
                return;
            }
        }
        if (!z5) {
            additionalHeaders3.setResume(Resume.NO);
            showAddDialog(additionalHeaders3, false, null, prepared);
            return;
        }
        if (!TextUtils.isEmpty(additionalHeaders3.getName()) && additionalHeaders3.getLength() > 0 && !d43.m4266(str8) && !d43.m4202(str8)) {
            String name = additionalHeaders3.getName();
            Locale locale5 = Locale.ROOT;
            if (!name.toLowerCase(locale5).endsWith(".m3u8") && !additionalHeaders3.getName().toLowerCase(locale5).endsWith(".mpd")) {
                if (!additionalHeaders3.getName().contains(".")) {
                    connect = new Connect(additionalHeaders3, z2, z);
                } else {
                    if (!d43.f4064.contains(additionalHeaders3.getName().substring(additionalHeaders3.getName().lastIndexOf(46)))) {
                        showAddDialog(additionalHeaders3, false, null);
                        return;
                    }
                    connect = new Connect(additionalHeaders3, z2, z);
                }
                connect.execute();
            }
        }
        connect = new Connect(additionalHeaders3, z2, z);
        connect.execute();
    }

    public /* synthetic */ void lambda$showAddDialog$10(MaterialEditText materialEditText, View view) {
        try {
            ArrayList m7400 = t80.m9252().m9257().m7400();
            if (m7400.size() > 0) {
                new ce0(this.mLightningView.getAppActivity(), view, m7400, ContextCompat.getDrawable(this.mLightningView.getAppActivity(), d43.m4716(this.mLightningView.getAppActivity()) ? R.drawable.ic_action_close_dark : R.drawable.ic_action_close_light), new AnonymousClass4(materialEditText)).m3956();
            }
        } catch (Throwable unused) {
        }
    }

    public /* synthetic */ void lambda$showAddDialog$11(MaterialEditText materialEditText, StringBuilder sb, View view) {
        if (TextUtils.isEmpty(materialEditText.getText()) || !new lx0(materialEditText.getText().toString()).m7005()) {
            this.mLightningView.getAppActivity().startActivityForResult(new Intent(this.mLightningView.getAppActivity(), (Class<?>) FolderPicker.class).putExtra("type", 140).putExtra("path", sb.toString()), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedWidthMinor);
        } else {
            this.mLightningView.getAppActivity().startActivityForResult(new Intent(this.mLightningView.getAppActivity(), (Class<?>) FolderPicker.class).putExtra("type", 140).putExtra("path", materialEditText.getText().toString()), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedWidthMinor);
        }
    }

    public /* synthetic */ void lambda$showAddDialog$12(StringBuilder sb, DownloadInfo downloadInfo, MaterialEditText materialEditText, CompoundButton compoundButton, boolean z) {
        Activity appActivity;
        String m7888;
        sb.setLength(0);
        ox0 m4567 = d43.m4567(this.mLightningView.getAppActivity());
        if (z) {
            sb.append(m4567.m7900());
            appActivity = this.mLightningView.getAppActivity();
            m7888 = d43.m4567(this.mLightningView.getAppActivity()).m7900();
        } else {
            sb.append(m4567.m7888(true));
            appActivity = this.mLightningView.getAppActivity();
            m7888 = d43.m4567(this.mLightningView.getAppActivity()).m7888(true);
        }
        materialEditText.setText(d43.m4505(appActivity, m7888, downloadInfo.getType(), downloadInfo.isHidden()));
    }

    public /* synthetic */ void lambda$showAddDialog$13(DownloadInfo downloadInfo, StringBuilder sb, MaterialEditText materialEditText, ImageView imageView, ImageView imageView2, CompoundButton compoundButton, boolean z) {
        downloadInfo.setHidden(z);
        materialEditText.setText(d43.m4505(this.mLightningView.getAppActivity(), sb.toString(), downloadInfo.getType(), downloadInfo.isHidden()));
        int i2 = 0;
        if (z) {
            materialEditText.setEnabled(false);
            i2 = 8;
        } else {
            materialEditText.setEnabled(true);
        }
        imageView.setVisibility(i2);
        imageView2.setVisibility(i2);
    }

    public static /* synthetic */ void lambda$showAddDialog$14(LinearLayout linearLayout, CompoundButton compoundButton, boolean z) {
        linearLayout.setVisibility(z ? 0 : 8);
    }

    public void lambda$showAddDialog$15(MaterialEditText materialEditText, View view) {
        String m4649 = d43.m4649(materialEditText);
        if (TextUtils.isEmpty(m4649)) {
            return;
        }
        boolean m4371 = d43.m4371(this.mLightningView.getAppActivity(), m4649, false);
        LightningView lightningView = this.mLightningView;
        if (m4371) {
            d43.m4244(lightningView.getAppActivity(), this.mLightningView.getAppActivity().getString(R.string.download_link_copied), 1);
        } else {
            d43.m4315(lightningView.getAppActivity(), this.mLightningView.getAppActivity().getString(R.string.download_link_not_copied), 1);
        }
    }

    public void lambda$showAddDialog$16(MaterialEditText materialEditText, View view) {
        String m4649 = d43.m4649(materialEditText);
        if (TextUtils.isEmpty(m4649)) {
            return;
        }
        d43.m4235(this.mLightningView.getAppActivity(), m4649, null, false);
    }

    public /* synthetic */ void lambda$showAddDialog$17(DownloadInfo downloadInfo, View view) {
        Activity appActivity = this.mLightningView.getAppActivity();
        String uri = downloadInfo.getUri();
        int type = downloadInfo.getType();
        String contentType = downloadInfo.getContentType();
        String refererAny = downloadInfo.getRefererAny();
        String cookies = downloadInfo.getCookies();
        String userAgent = downloadInfo.getUserAgent();
        Map<String, String> additionalHeadersMap = downloadInfo.getAdditionalHeadersMap();
        String string = this.mLightningView.getAppActivity().getString(R.string.stream_using);
        this.mLightningView.getAppActivity().getString(R.string.err_stream_app_not_found);
        d43.m4515(appActivity, uri, type, contentType, refererAny, cookies, userAgent, additionalHeadersMap, string, downloadInfo.getType() == 3);
    }

    public static void lambda$showAddDialog$18(DownloadInfo downloadInfo, mi1 mi1Var, m30 m30Var) {
        try {
            if (downloadInfo.isTorrent() && d43.f4106.get() && !TextUtils.isEmpty(downloadInfo.getTorrent().getTorrentFile()) && !t80.m9252().m9257().m7424(downloadInfo.getHash(), downloadInfo.getUUID())) {
                new lx0(downloadInfo.getTorrent().getTorrentFile()).m7000();
            }
        } catch (Exception unused) {
        }
        mi1Var.dismiss();
    }

    public /* synthetic */ void lambda$showAddDialog$19(DialogInterface dialogInterface, DownloadInfo downloadInfo, TextView textView, View view) {
        idm.internet.download.manager.a.m10882(this.mLightningView.getAppActivity(), dialogInterface, downloadInfo, textView);
    }

    public /* synthetic */ void lambda$showAddDialog$20(DownloadInfo downloadInfo, View view) {
        idm.internet.download.manager.a.m10890(this.mLightningView.getAppActivity(), downloadInfo, null, null);
    }

    public static /* synthetic */ boolean lambda$showAddDialog$21(MaterialEditText materialEditText, int i2, int i3, Intent intent) {
        if (i2 != 123) {
            return false;
        }
        if (i3 != -1) {
            return true;
        }
        String stringExtra = intent.getStringExtra("result");
        if (TextUtils.isEmpty(stringExtra)) {
            return true;
        }
        materialEditText.setEnabled(true);
        materialEditText.setText(stringExtra);
        materialEditText.setSelection(materialEditText.length());
        t80.m9252().m9257().m7348(stringExtra);
        return true;
    }

    public void lambda$showAddDialog$23(boolean z, DownloadInfo downloadInfo, String str, AppCompatButton appCompatButton, TextView textView, AppCompatButton appCompatButton2, MaterialEditText materialEditText, View view, mi1 mi1Var, DialogInterface dialogInterface) {
        if (z) {
            rz0.m8940(this.mLightningView.getWebView(), "(function(){var c=window.__idm_blobs;if(c)c.retain(" + JSONObject.quote(downloadInfo.getUri()) + "," + JSONObject.quote(str) + ");})();", null);
        }
        appCompatButton.setOnClickListener(new nk(this, dialogInterface, downloadInfo, textView, 5));
        appCompatButton2.setOnClickListener(new ax0(this, downloadInfo, 1));
        if (this.mLightningView.getAppActivity() instanceof vw0) {
            ((vw0) this.mLightningView.getAppActivity()).setActivityResultListener(new oi(materialEditText, 2));
        }
        try {
            view.postDelayed(new re(mi1Var, 4), 10L);
        } catch (Throwable unused) {
        }
    }

    public /* synthetic */ void lambda$showAddDialog$24(mi1 mi1Var, CheckBox checkBox, View view) {
        mi1Var.m7277(checkBox.isChecked() ? null : this.mLightningView.getAppActivity().getString(R.string.add));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r6v51 */
    public void lambda$showAddDialog$25(final boolean z, final DownloadInfo downloadInfo, ServiceWorkerDownloadBridge.Prepared prepared, boolean z2, TorrentInfo torrentInfo, boolean z3) {
        TextView textView;
        int i2;
        CheckBox checkBox;
        CheckBox checkBox2;
        FileNameView fileNameView;
        SeekBar seekBar;
        SeekBar seekBar2;
        SeekBar seekBar3;
        TextView textView2;
        TextView textView3;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        TextView textView4;
        TextView textView5;
        AppCompatButton appCompatButton;
        CheckBox checkBox3;
        CheckBox checkBox4;
        View view;
        MaterialEditText materialEditText;
        AppCompatButton appCompatButton2;
        LinearLayout linearLayout3;
        LinearLayout linearLayout4;
        MaterialProgressBar materialProgressBar;
        MaterialEditText materialEditText2;
        AppCompatButton appCompatButton3;
        AppCompatButton appCompatButton4;
        String string;
        String string2;
        SeekBar seekBar4;
        SeekBar seekBar5;
        ?? r6;
        int i3;
        CheckBox checkBox5;
        CheckBox checkBox6;
        final DownloadInfo downloadInfo2 = downloadInfo;
        String uuid = z ? UUID.randomUUID().toString() : null;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        downloadInfo2.setConnectOk(false);
        View inflate = this.mLightningView.getAppActivity().getLayoutInflater().inflate(R.layout.new_download, (ViewGroup) null, false);
        rz0.m9074(this.mLightningView.getUIController().getLoadingOverlaySubject(), inflate);
        rz0.m9070(inflate);
        TextView textView6 = (TextView) inflate.findViewById(R.id.download_location);
        MaterialEditText materialEditText3 = (MaterialEditText) inflate.findViewById(R.id.link);
        FileNameView fileNameView2 = (FileNameView) inflate.findViewById(R.id.file_name_layout);
        final MaterialEditText materialEditText4 = (MaterialEditText) inflate.findViewById(R.id.location);
        SeekBar seekBar6 = (SeekBar) inflate.findViewById(R.id.sliderThreadNum);
        SeekBar seekBar7 = (SeekBar) inflate.findViewById(R.id.sliderSpeed);
        TextView textView7 = (TextView) inflate.findViewById(R.id.speedText);
        SeekBar seekBar8 = (SeekBar) inflate.findViewById(R.id.sliderUpSpeed);
        TextView textView8 = (TextView) inflate.findViewById(R.id.upSpeedText);
        LinearLayout linearLayout5 = (LinearLayout) inflate.findViewById(R.id.upLimitLL);
        LinearLayout linearLayout6 = (LinearLayout) inflate.findViewById(R.id.threadLL);
        CheckBox checkBox7 = (CheckBox) inflate.findViewById(R.id.cbSequential);
        TextView textView9 = (TextView) inflate.findViewById(R.id.linkText);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.fmDestBrowse);
        ImageView imageView2 = (ImageView) inflate.findViewById(R.id.fmDestRecent);
        MaterialBetterSpinner materialBetterSpinner = (MaterialBetterSpinner) inflate.findViewById(R.id.category);
        TextView textView10 = (TextView) inflate.findViewById(R.id.threadText);
        TextView textView11 = (TextView) inflate.findViewById(R.id.size);
        AppCompatButton appCompatButton5 = (AppCompatButton) inflate.findViewById(R.id.select_torrent_files);
        AppCompatButton appCompatButton6 = (AppCompatButton) inflate.findViewById(R.id.edit_trackers);
        LinearLayout linearLayout7 = (LinearLayout) inflate.findViewById(R.id.advanceSection);
        LinearLayout linearLayout8 = (LinearLayout) inflate.findViewById(R.id.content);
        MaterialProgressBar materialProgressBar2 = (MaterialProgressBar) inflate.findViewById(R.id.progressWheel);
        EImageView eImageView = (EImageView) inflate.findViewById(R.id.edit_link);
        final String str = uuid;
        CheckBox checkBox8 = (CheckBox) inflate.findViewById(R.id.cbAdvanceOption);
        CheckBox checkBox9 = (CheckBox) inflate.findViewById(R.id.cbSystemDownloadManager);
        CheckBox checkBox10 = (CheckBox) inflate.findViewById(R.id.cbWifi);
        CheckBox checkBox11 = (CheckBox) inflate.findViewById(R.id.cbRetry);
        CheckBox checkBox12 = (CheckBox) inflate.findViewById(R.id.cbAdvanceDownload);
        CheckBox checkBox13 = (CheckBox) inflate.findViewById(R.id.cbProxy);
        CheckBox checkBox14 = (CheckBox) inflate.findViewById(R.id.cbHidden);
        View findViewById = inflate.findViewById(R.id.preview_audio_video);
        CheckBox checkBox15 = (CheckBox) inflate.findViewById(R.id.cbDisableFileMove);
        if (TextUtils.isEmpty(d43.m4567(this.mLightningView.getAppActivity()).f11188)) {
            textView = textView6;
            i2 = 1;
        } else {
            i2 = 1;
            checkBox15.setVisibility(0);
            textView = textView6;
            checkBox15.setChecked(!d43.m4567(this.mLightningView.getAppActivity()).m7948(downloadInfo2.isTorrent()));
        }
        if (!TextUtils.isEmpty(downloadInfo2.getUri()) && !downloadInfo2.isTorrent() && d43.m4206(downloadInfo2.getName(), downloadInfo2.getContentType(), false, true, downloadInfo2.getLength())) {
            findViewById.setVisibility(0);
            findViewById.setOnClickListener(new k4(this, downloadInfo2, checkBox13, 10));
        }
        if (downloadInfo2.isHasNoAudio()) {
            TextView textView12 = (TextView) inflate.findViewById(R.id.save_as_label);
            String string3 = this.mLightningView.getAppActivity().getString(R.string.save_as);
            checkBox2 = checkBox15;
            StringBuilder sb = new StringBuilder(" ");
            checkBox = checkBox13;
            sb.append(this.mLightningView.getAppActivity().getString(R.string.video_with_no_audio));
            textView12.setText(d43.m4328(string3, sb.toString(), d43.m4482(this.mLightningView.getAppActivity())));
        } else {
            checkBox = checkBox13;
            checkBox2 = checkBox15;
        }
        inflate.findViewById(R.id.categoryHead).setVisibility(8);
        int m4483 = d43.m4483(this.mLightningView.getAppActivity());
        checkBox10.m2624(m4483);
        checkBox10.setTextColor(m4483);
        configureSystemDownloadManagerCheckbox(checkBox9, downloadInfo2, m4483, false);
        if (prepared != null) {
            checkBox9.setChecked(false);
            checkBox9.setVisibility(8);
        }
        materialEditText3.setEnabled(false);
        if (!z2) {
            eImageView.setVisibility(0);
            int i4 = i2;
            eImageView.setOnClickListener(new mj(materialEditText3, i4));
            eImageView.setOnLongClickListener(new nj(this, materialEditText3, downloadInfo2, i4));
        }
        materialBetterSpinner.setVisibility(8);
        inflate.findViewById(R.id.auth_head).setVisibility(8);
        inflate.findViewById(R.id.auth_body_user).setVisibility(8);
        inflate.findViewById(R.id.auth_body_pass).setVisibility(8);
        inflate.findViewById(R.id.savepassword).setVisibility(8);
        inflate.findViewById(R.id.use4Subdomain).setVisibility(8);
        inflate.findViewById(R.id.auth_body_user_agent).setVisibility(8);
        if (TextUtils.isEmpty(downloadInfo2.getDir())) {
            downloadInfo2.setDir(d43.m4601());
        }
        materialEditText4.setEnabled(!TextUtils.isEmpty(downloadInfo2.getDir()));
        final StringBuilder sb2 = new StringBuilder(d43.m4567(this.mLightningView.getAppActivity()).m7897());
        final int i5 = 0;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: i.cx0

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ IDMDownloadListener f3913;

            {
                this.f3913 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i6 = i5;
                MaterialEditText materialEditText5 = materialEditText4;
                IDMDownloadListener iDMDownloadListener = this.f3913;
                if (i6 == 0) {
                    iDMDownloadListener.lambda$showAddDialog$10(materialEditText5, view2);
                } else if (i6 != 1) {
                    iDMDownloadListener.lambda$showAddDialog$16(materialEditText5, view2);
                } else {
                    iDMDownloadListener.lambda$showAddDialog$15(materialEditText5, view2);
                }
            }
        });
        imageView.setOnClickListener(new k4(this, materialEditText4, sb2, 12));
        materialEditText4.addTextChangedListener(new TextWatcher() { // from class: acr.browser.lightning.view.IDMDownloadListener.5
            final /* synthetic */ TextView val$download_location;

            public AnonymousClass5(TextView textView13) {
                r2 = textView13;
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                rz0.m9079(IDMDownloadListener.this.mLightningView.getAppActivity(), r2, editable);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i22, int i32, int i42) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i22, int i32, int i42) {
            }
        });
        fileNameView2.setFileName(downloadInfo2.getName());
        CheckBox checkBox16 = (CheckBox) inflate.findViewById(R.id.cbSdcard);
        if (d43.m4567(this.mLightningView.getAppActivity()).m7925() && (d43.m4567(this.mLightningView.getAppActivity()).f11084 || d43.m4567(this.mLightningView.getAppActivity()).m7951(downloadInfo2.getDir()))) {
            checkBox16.setVisibility(0);
            checkBox16.setChecked(d43.m4567(this.mLightningView.getAppActivity()).m7951(downloadInfo2.getDir()));
            checkBox16.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: i.dx0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
                    IDMDownloadListener.this.lambda$showAddDialog$12(sb2, downloadInfo2, materialEditText4, compoundButton, z4);
                }
            });
        }
        if (d43.m4567(this.mLightningView.getAppActivity()).f11004) {
            downloadInfo2.setHidden(false);
            checkBox14.setChecked(false);
            checkBox14.setVisibility(8);
            materialEditText2 = materialEditText4;
            fileNameView = fileNameView2;
            seekBar = seekBar6;
            seekBar2 = seekBar7;
            seekBar3 = seekBar8;
            textView2 = textView7;
            textView3 = textView8;
            linearLayout = linearLayout5;
            linearLayout2 = linearLayout6;
            textView4 = textView10;
            textView5 = textView11;
            appCompatButton = appCompatButton6;
            checkBox3 = checkBox10;
            checkBox4 = checkBox9;
            view = inflate;
            materialEditText = materialEditText3;
            appCompatButton2 = appCompatButton5;
            linearLayout3 = linearLayout7;
            linearLayout4 = linearLayout8;
            materialProgressBar = materialProgressBar2;
        } else {
            checkBox14.setChecked(downloadInfo2.isHidden());
            fileNameView = fileNameView2;
            seekBar = seekBar6;
            seekBar2 = seekBar7;
            seekBar3 = seekBar8;
            textView2 = textView7;
            textView3 = textView8;
            linearLayout = linearLayout5;
            linearLayout2 = linearLayout6;
            textView4 = textView10;
            textView5 = textView11;
            appCompatButton = appCompatButton6;
            checkBox3 = checkBox10;
            checkBox4 = checkBox9;
            view = inflate;
            materialEditText = materialEditText3;
            appCompatButton2 = appCompatButton5;
            linearLayout3 = linearLayout7;
            linearLayout4 = linearLayout8;
            materialProgressBar = materialProgressBar2;
            materialEditText2 = materialEditText4;
            downloadInfo2 = downloadInfo;
            checkBox14.setOnCheckedChangeListener(new z40(this, downloadInfo, sb2, materialEditText4, imageView, imageView2, 1));
        }
        if (torrentInfo == null || !torrentInfo.isValid()) {
            appCompatButton3 = appCompatButton2;
            appCompatButton4 = appCompatButton;
            if (downloadInfo2.getLength() > 0) {
                string = d43.m4674(downloadInfo2.getLength(), false) + " (" + this.mLightningView.getAppActivity().getString(R.string.n_bytes, String.valueOf(downloadInfo2.getLength())) + ")";
            } else {
                string = this.mLightningView.getAppActivity().getString(R.string.unknown);
            }
            textView5.setText(string);
        } else {
            appCompatButton2.setVisibility(0);
            appCompatButton.setVisibility(0);
            StringBuilder sb3 = new StringBuilder();
            sb3.append(this.mLightningView.getAppActivity().getString(R.string.files));
            sb3.append(": <b>");
            sb3.append(torrentInfo.numFiles());
            sb3.append("/");
            sb3.append(torrentInfo.numFiles());
            sb3.append("</b><br />");
            sb3.append(this.mLightningView.getAppActivity().getString(R.string.size_1));
            sb3.append(": <b>");
            appCompatButton3 = appCompatButton2;
            appCompatButton4 = appCompatButton;
            sb3.append(d43.m4704(torrentInfo.totalSize(), null, 1, false));
            sb3.append("/");
            sb3.append(d43.m4704(torrentInfo.totalSize(), null, 1, false));
            sb3.append("</b>");
            textView5.setText(Html.fromHtml(sb3.toString()));
            downloadInfo2.getTorrent().setFilesFromTorrentInfo(torrentInfo);
            downloadInfo2.getTorrent().setTrackers(torrentInfo.trackers());
        }
        if (!downloadInfo2.isTorrent() || !d43.f4106.get()) {
            if (downloadInfo2.getResume() == Resume.YES) {
                string2 = this.mLightningView.getAppActivity().getString(R.string.link_resume, "<font color='" + d43.m4481(this.mLightningView.getAppActivity()) + "'>" + this.mLightningView.getAppActivity().getString(R.string.action_yes) + "</font>");
            } else {
                Resume resume = downloadInfo2.getResume();
                Resume resume2 = Resume.NO;
                LightningView lightningView = this.mLightningView;
                if (resume == resume2) {
                    string2 = lightningView.getAppActivity().getString(R.string.link_resume, "<font color='" + d43.m4482(this.mLightningView.getAppActivity()) + "'>" + this.mLightningView.getAppActivity().getString(R.string.action_no) + "</font>");
                } else {
                    string2 = lightningView.getAppActivity().getString(R.string.link_resume, "N/A");
                }
            }
            textView9.setText(Html.fromHtml(string2));
        }
        materialProgressBar.setVisibility(8);
        linearLayout4.setVisibility(0);
        checkBox8.setOnCheckedChangeListener(new xh1(linearLayout3, 5));
        Spanned fromHtml = Html.fromHtml(this.mLightningView.getAppActivity().getString(R.string.no_of_parts, "<b>" + downloadInfo2.getThreadnum() + "</b>"));
        TextView textView13 = textView4;
        textView13.setText(fromHtml);
        try {
            seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: acr.browser.lightning.view.IDMDownloadListener.6
                final /* synthetic */ TextView val$threadText;

                public AnonymousClass6(TextView textView132) {
                    r2 = textView132;
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onProgressChanged(SeekBar seekBar9, int i22, boolean z4) {
                    r2.setText(Html.fromHtml(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.no_of_parts, "<b>" + (i22 + 1) + "</b>")));
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStartTrackingTouch(SeekBar seekBar9) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStopTrackingTouch(SeekBar seekBar9) {
                }
            });
        } catch (Throwable unused) {
        }
        try {
            seekBar4 = seekBar2;
            try {
                seekBar4.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: acr.browser.lightning.view.IDMDownloadListener.7
                    final /* synthetic */ TextView val$speedText;

                    public AnonymousClass7(TextView textView22) {
                        r2 = textView22;
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onProgressChanged(SeekBar seekBar9, int i22, boolean z4) {
                        String string4;
                        int max = seekBar9.getMax();
                        TextView textView14 = r2;
                        IDMDownloadListener iDMDownloadListener = IDMDownloadListener.this;
                        if (i22 == max) {
                            string4 = iDMDownloadListener.mLightningView.getAppActivity().getString(R.string.download_speed_limit, "<b>" + IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.max) + "</b>");
                        } else {
                            string4 = iDMDownloadListener.mLightningView.getAppActivity().getString(R.string.download_speed_limit, "<b>" + d43.m4618(IDMDownloadListener.this.mLightningView.getAppActivity(), i22, false) + "</b>");
                        }
                        textView14.setText(Html.fromHtml(string4));
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStartTrackingTouch(SeekBar seekBar9) {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStopTrackingTouch(SeekBar seekBar9) {
                    }
                });
            } catch (Throwable unused2) {
            }
        } catch (Throwable unused3) {
            seekBar4 = seekBar2;
        }
        try {
            seekBar5 = seekBar3;
            try {
                seekBar5.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: acr.browser.lightning.view.IDMDownloadListener.8
                    final /* synthetic */ TextView val$upSpeedText;

                    public AnonymousClass8(TextView textView32) {
                        r2 = textView32;
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onProgressChanged(SeekBar seekBar9, int i22, boolean z4) {
                        String string4;
                        int max = seekBar9.getMax();
                        TextView textView14 = r2;
                        IDMDownloadListener iDMDownloadListener = IDMDownloadListener.this;
                        if (i22 == max) {
                            string4 = iDMDownloadListener.mLightningView.getAppActivity().getString(R.string.upload_speed_limit, "<b>" + IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.max) + "</b>");
                        } else {
                            string4 = iDMDownloadListener.mLightningView.getAppActivity().getString(R.string.upload_speed_limit, "<b>" + d43.m4618(IDMDownloadListener.this.mLightningView.getAppActivity(), i22, true) + "</b>");
                        }
                        textView14.setText(Html.fromHtml(string4));
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStartTrackingTouch(SeekBar seekBar9) {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStopTrackingTouch(SeekBar seekBar9) {
                    }
                });
            } catch (Throwable unused4) {
            }
        } catch (Throwable unused5) {
            seekBar5 = seekBar3;
        }
        CheckBox checkBox17 = checkBox3;
        checkBox17.setChecked(downloadInfo2.isWifiOnly());
        checkBox11.setChecked(downloadInfo2.isRetry());
        checkBox12.setChecked(downloadInfo2.isAdvanceDownloadMethod());
        CheckBox checkBox18 = checkBox;
        checkBox18.setChecked(downloadInfo2.isProxy());
        checkBox18.m2626(this.mLightningView.getAppActivity(), false);
        if (downloadInfo2.getThreadnum() > seekBar.getMax() + 1 || downloadInfo2.getThreadnum() < 1) {
            downloadInfo2.setThreadnum(seekBar.getProgress() + 1, true);
        }
        seekBar4.setProgress(d43.m4602(downloadInfo2.getDownLimit(), false));
        seekBar.setProgress(downloadInfo2.getThreadnum() - 1);
        materialEditText2.setText(downloadInfo2.getDir());
        downloadInfo2.setTempUri(downloadInfo2.getUri());
        downloadInfo2.setTempLength(downloadInfo2.getLength());
        final MaterialEditText materialEditText5 = materialEditText;
        materialEditText5.setText(downloadInfo2.getUri());
        final View view2 = view;
        final int i6 = 1;
        view2.findViewById(R.id.linkCopy).setOnClickListener(new View.OnClickListener(this) { // from class: i.cx0

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ IDMDownloadListener f3913;

            {
                this.f3913 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view22) {
                int i62 = i6;
                MaterialEditText materialEditText52 = materialEditText5;
                IDMDownloadListener iDMDownloadListener = this.f3913;
                if (i62 == 0) {
                    iDMDownloadListener.lambda$showAddDialog$10(materialEditText52, view22);
                } else if (i62 != 1) {
                    iDMDownloadListener.lambda$showAddDialog$16(materialEditText52, view22);
                } else {
                    iDMDownloadListener.lambda$showAddDialog$15(materialEditText52, view22);
                }
            }
        });
        final int i7 = 2;
        view2.findViewById(R.id.linkShare).setOnClickListener(new View.OnClickListener(this) { // from class: i.cx0

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ IDMDownloadListener f3913;

            {
                this.f3913 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view22) {
                int i62 = i7;
                MaterialEditText materialEditText52 = materialEditText5;
                IDMDownloadListener iDMDownloadListener = this.f3913;
                if (i62 == 0) {
                    iDMDownloadListener.lambda$showAddDialog$10(materialEditText52, view22);
                } else if (i62 != 1) {
                    iDMDownloadListener.lambda$showAddDialog$16(materialEditText52, view22);
                } else {
                    iDMDownloadListener.lambda$showAddDialog$15(materialEditText52, view22);
                }
            }
        });
        if (downloadInfo2.getType() == 3 || downloadInfo2.getType() == 4 || (downloadInfo2.getContentType() != null && (downloadInfo2.getContentType().startsWith("audio/") || downloadInfo2.getContentType().startsWith("video/")))) {
            View findViewById2 = view2.findViewById(R.id.linkStream);
            r6 = 0;
            findViewById2.setVisibility(0);
            findViewById2.setOnClickListener(new ax0(this, downloadInfo2, 0));
        } else {
            r6 = 0;
        }
        if (downloadInfo2.isTorrent() && d43.f4106.get()) {
            seekBar5.setProgress(d43.m4602(downloadInfo2.getUpLimit(), true));
            linearLayout.setVisibility(r6);
            CheckBox checkBox19 = checkBox7;
            checkBox19.setVisibility(r6);
            checkBox19.setChecked(downloadInfo2.getTorrent().isSequential());
            fileNameView.setEnabled(r6);
            i3 = 8;
            checkBox11.setVisibility(8);
            checkBox12.setVisibility(8);
            checkBox5 = checkBox19;
        } else {
            CheckBox checkBox20 = checkBox7;
            FileNameView fileNameView3 = fileNameView;
            linearLayout.setVisibility(8);
            checkBox20.setVisibility(8);
            fileNameView3.setEnabled(true);
            checkBox11.setVisibility(0);
            checkBox12.setVisibility(0);
            i3 = 0;
            fileNameView = fileNameView3;
            checkBox5 = checkBox20;
        }
        LinearLayout linearLayout9 = linearLayout2;
        linearLayout9.setVisibility(i3);
        if (prepared != null) {
            checkBox11.setVisibility(8);
            checkBox12.setVisibility(8);
            linearLayout9.setVisibility(8);
            checkBox17.setVisibility(8);
        }
        CheckBox checkBox21 = checkBox5;
        final MaterialEditText materialEditText6 = materialEditText2;
        ei1 dismissListener = new ei1(this.mLightningView.getAppActivity()).cancelable(false).positiveText(this.mLightningView.getAppActivity().getString(R.string.start)).negativeText(this.mLightningView.getAppActivity().getString(R.string.action_cancel)).neutralText(this.mLightningView.getAppActivity().getString(R.string.add), z || prepared != null).autoDismiss(false).onNegative(new z80(downloadInfo2, 18)).customView(view2, false).dismissListener(new DismissListener() { // from class: acr.browser.lightning.view.IDMDownloadListener.9
            final /* synthetic */ String val$blobCacheOwner;
            final /* synthetic */ AtomicBoolean val$blobSaveStarted;
            final /* synthetic */ DownloadInfo val$downloadInfo;
            final /* synthetic */ boolean val$isBlob;
            final /* synthetic */ ServiceWorkerDownloadBridge.Prepared val$workerDownload;

            public AnonymousClass9(final boolean z4, AtomicBoolean atomicBoolean2, final DownloadInfo downloadInfo22, final String str2, ServiceWorkerDownloadBridge.Prepared prepared2) {
                r2 = z4;
                r3 = atomicBoolean2;
                r4 = downloadInfo22;
                r5 = str2;
                r6 = prepared2;
            }

            @Override // acr.browser.lightning.view.DismissListener
            public void onDialogDismiss(DialogInterface dialogInterface) {
                if (r2 && !r3.get()) {
                    IDMDownloadListener.this.releaseBlobCacheEntry(r4.getUri(), r5, false);
                }
                if (r6 != null && !r3.get()) {
                    r6.close();
                }
                if (IDMDownloadListener.this.mLightningView.getAppActivity() instanceof vw0) {
                    ((vw0) IDMDownloadListener.this.mLightningView.getAppActivity()).setActivityResultListener(null);
                }
            }
        });
        final mi1 build = dismissListener.build();
        final TextView textView14 = textView5;
        final AppCompatButton appCompatButton7 = appCompatButton3;
        final AppCompatButton appCompatButton8 = appCompatButton4;
        build.f9646 = new DialogInterface.OnShowListener() { // from class: i.bx0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                IDMDownloadListener.this.lambda$showAddDialog$23(z4, downloadInfo, str2, appCompatButton7, textView14, appCompatButton8, materialEditText6, view2, build, dialogInterface);
            }
        };
        build.show();
        if (checkBox4.getVisibility() == 0) {
            checkBox6 = checkBox4;
            checkBox6.setOnClickListener(new k4(this, build, checkBox6, 11));
        } else {
            checkBox6 = checkBox4;
        }
        CheckBox checkBox22 = checkBox6;
        SeekBar seekBar9 = seekBar4;
        SeekBar seekBar10 = seekBar;
        CheckBox checkBox23 = checkBox2;
        SeekBar seekBar11 = seekBar5;
        dismissListener.onPositive(new AnonymousClass11(materialEditText5, materialEditText6, z2, downloadInfo, fileNameView, checkBox23, atomicBoolean2, str2, prepared2, z4, build, checkBox17, checkBox11, checkBox12, checkBox18, seekBar10, seekBar9, seekBar11, checkBox21, z3, checkBox22)).onNeutral(new AnonymousClass10(materialEditText5, materialEditText6, downloadInfo, fileNameView, checkBox17, checkBox11, checkBox12, checkBox23, checkBox18, seekBar10, seekBar9, seekBar11, checkBox21, z3, checkBox22, build));
    }

    public /* synthetic */ void lambda$showAddDialog$7(DownloadInfo downloadInfo, CheckBox checkBox, View view) {
        try {
            idm.internet.download.manager.a.m10876(this.mLightningView.getAppActivity(), this.mLightningView.isIncognito(), downloadInfo.getUri(), downloadInfo.getRefererAny(), downloadInfo.getCookies(), downloadInfo.getUserAgent(), null, downloadInfo.getAdditionalHeadersMap(), downloadInfo.getType() == 3, downloadInfo.getType() == 5, null, downloadInfo.isSecureUri(), checkBox.isChecked());
        } catch (Throwable th) {
            new ei1(this.mLightningView.getAppActivity()).title(this.mLightningView.getAppActivity().getString(R.string.title_error) + "!").content(th.getMessage()).positiveText(this.mLightningView.getAppActivity().getString(R.string.action_ok)).show();
        }
    }

    public /* synthetic */ boolean lambda$showAddDialog$9(MaterialEditText materialEditText, DownloadInfo downloadInfo, View view) {
        rz0.m9024(this.mLightningView.getAppActivity(), d43.m4649(materialEditText), downloadInfo.getRefererAny(), downloadInfo.getUserAgent(), downloadInfo.isProxy(), downloadInfo.getNameTitle(), downloadInfo.isSecureUri());
        return true;
    }

    /* renamed from: onDownloadStartResolved */
    public void lambda$onDownloadStart$4(String str, String str2, String str3, String str4, String str5, long j, boolean z, String str6, Map<String, String> map, boolean z2, BlobDownloadMetadata blobDownloadMetadata) {
        onDownloadStartResolved(str, str2, str3, str4, str5, j, z, str6, map, z2, blobDownloadMetadata, null);
    }

    private void onDownloadStartResolved(String str, String str2, final String str3, final String str4, final String str5, final long j, final boolean z, final String str6, final Map<String, String> map, final boolean z2, final BlobDownloadMetadata blobDownloadMetadata, final ServiceWorkerDownloadBridge.Prepared prepared) {
        Runnable runnable;
        IDMDownloadListener iDMDownloadListener = this;
        try {
            final String m4426 = d43.m4426(str);
            final DownloadInfo downloadInfo = prepared == null ? iDMDownloadListener.mLightningView.getDownloadInfo() : null;
            final String str7 = (d43.m4273(str2, "about:blank") || ay2.m3569(str2)) ? null : str2;
            Runnable runnable2 = new Runnable() { // from class: acr.browser.lightning.view.b
                @Override // java.lang.Runnable
                public final void run() {
                    IDMDownloadListener.this.lambda$onDownloadStartResolved$6(z2, m4426, prepared, str5, blobDownloadMetadata, j, str6, str4, downloadInfo, str7, str3, map, z);
                }
            };
            if (downloadInfo != null) {
                try {
                    LightningView lightningView = iDMDownloadListener.mLightningView;
                    ai aiVar = new ai();
                    runnable = runnable2;
                    try {
                        aiVar.f2731 = a52.m3332(lightningView.getId(), d43.m4429(str7, m4426), m4426, null, null, null, null, null, null, Boolean.TRUE, null, null, null);
                        lightningView.restoreResourceListFromLastAfterDownloadConfirm(aiVar);
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    runnable = runnable2;
                }
                runnable.run();
                return;
            }
            try {
                new AnonymousClass3(iDMDownloadListener.mLightningView.getUIController().getLoadingOverlaySubject(), str7, m4426, runnable2, prepared).execute();
            } catch (Throwable th) {
                th = th;
                iDMDownloadListener = iDMDownloadListener;
                if (prepared != null) {
                    prepared.close();
                }
                d43.m4315(iDMDownloadListener.mLightningView.getAppActivity(), th.getMessage(), 1);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static BlobDownloadMetadata parseBlobMetadataResult(String str) {
        long j;
        if (!TextUtils.isEmpty(str) && !"null".equals(str)) {
            try {
                Object nextValue = new JSONTokener(str).nextValue();
                if (nextValue instanceof String) {
                    nextValue = new JSONTokener((String) nextValue).nextValue();
                }
                if (nextValue instanceof JSONObject) {
                    JSONObject jSONObject = (JSONObject) nextValue;
                    String readBlobMetadataString = readBlobMetadataString(jSONObject, "fileName", 1024);
                    String readBlobMetadataString2 = readBlobMetadataString(jSONObject, "extension", 64);
                    String readBlobMetadataString3 = readBlobMetadataString(jSONObject, "mimeType", 256);
                    if (!isSafeBlobExtension(readBlobMetadataString2)) {
                        readBlobMetadataString2 = "";
                    }
                    String str2 = readBlobMetadataString2;
                    Object opt = jSONObject.opt("size");
                    if (opt instanceof Number) {
                        double doubleValue = ((Number) opt).doubleValue();
                        if (doubleValue >= 0.0d && doubleValue <= 9.223372036854776E18d && doubleValue == Math.floor(doubleValue)) {
                            j = (long) doubleValue;
                            if (TextUtils.isEmpty(readBlobMetadataString) || !TextUtils.isEmpty(str2) || !TextUtils.isEmpty(readBlobMetadataString3) || j >= 0) {
                                return new BlobDownloadMetadata(readBlobMetadataString, str2, readBlobMetadataString3, j, jSONObject.optBoolean("isFile", false));
                            }
                        }
                    }
                    j = -1;
                    if (TextUtils.isEmpty(readBlobMetadataString)) {
                    }
                    return new BlobDownloadMetadata(readBlobMetadataString, str2, readBlobMetadataString3, j, jSONObject.optBoolean("isFile", false));
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    private static String readBlobMetadataString(JSONObject jSONObject, String str, int i2) {
        Object opt = jSONObject.opt(str);
        if (!(opt instanceof String)) {
            return "";
        }
        String trim = ((String) opt).trim();
        return trim.length() > i2 ? trim.substring(0, i2) : trim;
    }

    public void releaseBlobCacheEntry(String str, String str2, boolean z) {
        rz0.m8940(this.mLightningView.getWebView(), "(function(){var c=window.__idm_blobs;if(c)c.release(" + JSONObject.quote(str) + "," + JSONObject.quote(str2) + "," + z + ");})();", null);
    }

    public static long resolveBlobContentLength(long j, BlobDownloadMetadata blobDownloadMetadata) {
        if (blobDownloadMetadata == null) {
            return j;
        }
        long j2 = blobDownloadMetadata.size;
        return j2 >= 0 ? j2 : j;
    }

    public static String resolveBlobMetadataFileName(BlobDownloadMetadata blobDownloadMetadata, String str) {
        int lastIndexOf;
        if (blobDownloadMetadata == null) {
            return "";
        }
        String str2 = blobDownloadMetadata.fileName;
        String str3 = blobDownloadMetadata.extension;
        if (TextUtils.isEmpty(str3)) {
            str3 = d43.m4547(str);
        }
        if (TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            str2 = f30.m5292("download", str3);
        } else if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && ((lastIndexOf = str2.lastIndexOf(46)) <= 0 || lastIndexOf == str2.length() - 1)) {
            str2 = d43.m4519(str2, ".") + str3;
        }
        return d43.m4354(str2);
    }

    public static String resolveBlobMimeType(String str, BlobDownloadMetadata blobDownloadMetadata) {
        return (blobDownloadMetadata == null || TextUtils.isEmpty(blobDownloadMetadata.mimeType)) ? str : blobDownloadMetadata.mimeType;
    }

    public void saveBlobOrDataUri(DownloadInfo downloadInfo, boolean z, String str, ServiceWorkerDownloadBridge.Prepared prepared) {
        if (d43.m4238("data:", downloadInfo.getUri())) {
            saveDataUri(downloadInfo, z);
        } else {
            new SaveBlobTask(downloadInfo, z, str, prepared).execute();
        }
    }

    private void saveDataUri(DownloadInfo downloadInfo, boolean z) {
        new bb1(this.mLightningView.getUIController().getLoadingOverlaySubject()) { // from class: acr.browser.lightning.view.IDMDownloadListener.13
            private lx0 idmFile;
            final /* synthetic */ DownloadInfo val$downloadInfo;
            final /* synthetic */ boolean val$overWrite;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass13(c01 c01Var, DownloadInfo downloadInfo2, boolean z2) {
                super(c01Var);
                r3 = downloadInfo2;
                r4 = z2;
            }

            @Override // i.xg0
            public Void doInBackground() {
                int indexOf = r3.getUri().indexOf(",");
                DownloadInfo downloadInfo2 = r3;
                byte[] decode = Base64.decode(indexOf != -1 ? downloadInfo2.getUri().substring(indexOf + 1) : downloadInfo2.getUri(), 0);
                lx0 lx0Var = new lx0(r3.getDir(), r3.getName());
                this.idmFile = lx0Var;
                try {
                    if (lx0Var.m7014() && !r4) {
                        this.idmFile = new lx0(this.idmFile.f9191.getParentFile().getAbsolutePath(), d43.m4545(this.idmFile.f9191.getParentFile().getAbsolutePath(), this.idmFile.f9191.getName()));
                    }
                    if (!this.idmFile.m7041(decode)) {
                        throw new Exception(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.some_error_occurred));
                    }
                    r3.setDir(this.idmFile.f9191.getParentFile().getAbsolutePath()).setUri("data:" + this.idmFile.f9191.getName()).setName(this.idmFile.f9191.getName()).setResume(Resume.NO).setType(d43.m4533(this.idmFile.f9191.getName(), r3.getContentType())).setCompletedOn(System.currentTimeMillis()).setLength(this.idmFile.m7021(false)).setThreadnum(1, true);
                    d43.m4227(r3);
                    r3.finished();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new ThreadInfo(r3.getLength(), r3.getLength(), r3.getUUID(), 0));
                    try {
                        t80.m9252().m9258(r3.getUUID());
                    } catch (Throwable unused) {
                    }
                    t80.m9252().m9257().m7422(r3, arrayList);
                    return null;
                } catch (Throwable th) {
                    lx0 lx0Var2 = new lx0(this.idmFile.f9191.getParentFile());
                    if (!lx0Var2.m7014()) {
                        throw new Exception(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.dir_not_found));
                    }
                    if (lx0Var2.m7005()) {
                        throw th;
                    }
                    throw new Exception(IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.permission_denied));
                }
            }

            @Override // i.bb1
            public void onSuccess2(Void r4) {
                rz0.m9082(IDMDownloadListener.this.mLightningView.getAppActivity(), new Intent(IDMDownloadListener.this.mLightningView.getAppActivity(), (Class<?>) MediaScannerService.class).setAction("com.turbr00t.idm:action_media_scanner").putExtra("path", this.idmFile.f9191.getAbsolutePath()));
                if (f30.m5275(IDMDownloadListener.this).f11043 && !f30.m5275(IDMDownloadListener.this).f11031 && !f30.m5275(IDMDownloadListener.this).f11039) {
                    rz0.m9060(IDMDownloadListener.this.mLightningView.getAppActivity(), r3);
                }
                if (!f30.m5275(IDMDownloadListener.this).f11030) {
                    d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.download_complete, r3.getName()), 1);
                }
                if (f30.m5275(IDMDownloadListener.this).f11147) {
                    IDMDownloadListener.this.mLightningView.getBrowserPresenter().deleteTab(IDMDownloadListener.this.mLightningView);
                }
            }
        }.execute();
    }

    public void sendBroadCast(DownloadInfo downloadInfo) {
        try {
            Intent intent = new Intent();
            intent.setAction("com.turbr00t.idm:action_download_broad_cast");
            intent.putExtra("extra_download_info", downloadInfo.clone(true));
            this.mLightningView.getAppActivity().sendBroadcast(intent);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void showAddDialog(final DownloadInfo downloadInfo, final boolean z, final TorrentInfo torrentInfo, final ServiceWorkerDownloadBridge.Prepared prepared) {
        final boolean m4238 = d43.m4238("blob:", downloadInfo.getUri());
        boolean z2 = true;
        final boolean z3 = m4238 || d43.m4238("data:", downloadInfo.getUri()) || prepared != null;
        Runnable runnable = new Runnable() { // from class: i.ex0
            @Override // java.lang.Runnable
            public final void run() {
                IDMDownloadListener.this.lambda$showAddDialog$25(m4238, downloadInfo, prepared, z3, torrentInfo, z);
            }
        };
        if (!z3) {
            ox0 m4567 = d43.m4567(this.mLightningView.getAppActivity());
            String refererAnyForRefresh = downloadInfo.getRefererAnyForRefresh();
            m4567.getClass();
            WebsiteSettingsInfo m4679 = d43.m4679(refererAnyForRefresh, true);
            if (m4679 != null) {
                if (m4679.getSkipDownloadEditorOnBrowserDownload() != 1) {
                    if (m4679.getSkipDownloadEditorOnBrowserDownload() == 0) {
                        z2 = false;
                    }
                }
                if (z2) {
                    new bb1(this.mLightningView.getUIController().getLoadingOverlaySubject()) { // from class: acr.browser.lightning.view.IDMDownloadListener.12
                        final /* synthetic */ DownloadInfo val$downloadInfo;
                        final /* synthetic */ Runnable val$downloadRunnable;
                        final /* synthetic */ boolean val$existing;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass12(c01 c01Var, final boolean z4, final DownloadInfo downloadInfo2, Runnable runnable2) {
                            super(c01Var);
                            r3 = z4;
                            r4 = downloadInfo2;
                            r5 = runnable2;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:12:0x0032 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
                        /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
                        @Override // i.xg0
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public Boolean doInBackground() {
                            boolean z4;
                            if (!r3) {
                                if (((mz) t80.m9252().f13863).m7448(r4.getUri())) {
                                    z4 = true;
                                    if (!z4) {
                                        DownloadInfo downloadInfo2 = r4;
                                        z4 = downloadInfo2.fileExists(new zi2(), downloadInfo2.getLength());
                                    }
                                    if (!z4) {
                                        return Boolean.FALSE;
                                    }
                                    try {
                                        t80.m9252().m9258(r4.getUUID());
                                    } catch (Throwable unused) {
                                    }
                                    DownloadService.m10560(IDMDownloadListener.this.mLightningView.getAppActivity(), r4, true);
                                    return Boolean.TRUE;
                                }
                            }
                            z4 = false;
                            if (!z4) {
                            }
                            if (!z4) {
                            }
                        }

                        @Override // i.bb1
                        public void onSuccess2(Boolean bool) {
                            if (d43.m4706(bool)) {
                                d43.m4244(IDMDownloadListener.this.mLightningView.getAppActivity(), IDMDownloadListener.this.mLightningView.getAppActivity().getString(R.string.downloading_file, r4.getName()), 1);
                            } else {
                                r5.run();
                            }
                        }
                    }.execute();
                    return;
                }
            }
            z2 = m4567.f10958;
            if (z2) {
            }
        }
        runnable2.run();
    }

    @Override // android.webkit.DownloadListener
    public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        String referer = this.mLightningView.getReferer(str);
        Map<String, String> additionalHeaders = this.mLightningView.getAdditionalHeaders(str);
        ServiceWorkerDownloadBridge serviceWorkerDownloads = this.mLightningView.getServiceWorkerDownloads();
        if (serviceWorkerDownloads == null) {
            onDownloadStart(str, referer, str2, str3, str4, j, false, additionalHeaders);
        } else {
            serviceWorkerDownloads.prepare(str, str4, str3, j, new zw0(this, str, referer, str2, str3, str4, j, additionalHeaders));
        }
    }

    public void onDownloadStart(final String str, final String str2, final String str3, final String str4, final String str5, final long j, final boolean z, final String str6, final Map<String, String> map, final boolean z2) {
        try {
            String m4426 = d43.m4426(str);
            if (d43.m4238("blob:", m4426)) {
                evaluateBlobMetadata(m4426, new n9() { // from class: acr.browser.lightning.view.a
                    @Override // i.n9
                    /* renamed from: ۦۖ۫ */
                    public final void mo1159(Object obj) {
                        IDMDownloadListener.this.lambda$onDownloadStart$4(str, str2, str3, str4, str5, j, z, str6, map, z2, (IDMDownloadListener.BlobDownloadMetadata) obj);
                    }
                });
            } else {
                lambda$onDownloadStart$4(str, str2, str3, str4, str5, j, z, str6, map, z2, null);
            }
        } catch (Throwable th) {
            d43.m4315(this.mLightningView.getAppActivity(), th.getMessage(), 1);
        }
    }

    public void onDownloadStart(String str, String str2, String str3, String str4, String str5, long j, boolean z, Map<String, String> map) {
        onDownloadStart(str, str2, str3, str4, str5, j, z, null, map, false);
    }

    public void onDownloadStartOverlayVideoPlayer(String str, String str2, String str3, String str4) {
        onDownloadStart(str, this.mLightningView.getReferer(str), str3, "", str4, -1L, false, str2, this.mLightningView.getAdditionalHeaders(str), true);
    }

    public void onMagnetDownloadStart(String str, String str2, String str3, String str4, String str5, long j) {
        onDownloadStart(str, str2, str3, str4, str5, j, false, null);
    }

    public void showAddDialog(DownloadInfo downloadInfo, boolean z, TorrentInfo torrentInfo) {
        showAddDialog(downloadInfo, z, torrentInfo, null);
    }
}
