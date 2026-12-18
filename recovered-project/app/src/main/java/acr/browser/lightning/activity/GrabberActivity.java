package acr.browser.lightning.activity;

import acr.browser.lightning.activity.GrabberActivity;
import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.utils.CapturedUrl;
import acr.browser.lightning.utils.DataHolder;
import acr.browser.lightning.utils.RemoteFile;
import acr.browser.lightning.view.DismissListener;
import acr.browser.lightning.view.JSInterface;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.Html;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.PopupMenu;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.StringPair;
import com.aspsine.multithreaddownload.core.GrabberFilterInfo;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import com.google.firebase.messaging.Constants;
import com.rengwuxian.materialedittext.EButton;
import com.rengwuxian.materialedittext.EImageView;
import com.rengwuxian.materialedittext.EMaterialProgressBar;
import com.rengwuxian.materialedittext.ETextView;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import i.a5;
import i.ae0;
import i.as0;
import i.bs0;
import i.c4;
import i.c62;
import i.ce0;
import i.ck1;
import i.d43;
import i.e10;
import i.ei1;
import i.es0;
import i.he0;
import i.hi1;
import i.i6;
import i.ia0;
import i.ja0;
import i.k4;
import i.kr0;
import i.li1;
import i.lu;
import i.lx0;
import i.m30;
import i.mi1;
import i.mz;
import i.ok1;
import i.ox0;
import i.p7;
import i.pu;
import i.q80;
import i.r60;
import i.rh1;
import i.rz0;
import i.s80;
import i.t30;
import i.t80;
import i.t91;
import i.u91;
import i.ur0;
import i.va3;
import i.vb1;
import i.vk;
import i.vk0;
import i.vs1;
import i.w52;
import i.wx2;
import i.xg0;
import i.xm;
import i.y92;
import i.zr0;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.FolderPicker;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.parser.Parser;
import org.jsoup.select.Elements;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GrabberActivity extends MyAppCompatActivity implements lu {
    private static final String ANCHOR_HTML = "<!DOCTYPE html><html><body><a href='%s'>Sample</a></body></html>";
    private static final int DEFAULT_GRABBER_LEVEL = 1;
    private static boolean open;
    private LinkAdapter adapter;
    private EButton btnGrab;
    private CheckBox cbAll;
    private CheckBox cbAudio;
    private CheckBox cbCompressed;
    private CheckBox cbCustom;
    private CheckBox cbDocument;
    private CheckBox cbFullFileName;
    private CheckBox cbImage;
    private CheckBox cbProgram;
    private CheckBox cbSubtitle;
    private CheckBox cbTorrent;
    private CheckBox cbVideo;
    private ETextView custom_files;
    private GrabberFilterInfo grabberFilterInfo;
    private GrabberTask grabberTask;
    private ETextView grabber_level;
    private ViewGroup headerView;
    private EMaterialProgressBar loading;
    private ExecutorService mExecutorService;
    private MaterialEditText mLocation;
    private String mUserAgent;
    private ETextView noRecords;
    private ETextView progress_text;
    private CharSequence proxyError;
    private String searchText;
    private ETextView total_selected;
    private ETextView total_size;
    private ETextView url;
    private final Map<Integer, wx2> capturedUrlList = new LinkedHashMap();
    private boolean useProxy = false;
    private final ExecutorService driveExecutor = Executors.newSingleThreadExecutor(new ia0(1));
    private final ExecutorService megaExecutor = Executors.newSingleThreadExecutor(new ia0(2));
    private final ConcurrentHashMap<Integer, ProviderRequest> providerRequests = new ConcurrentHashMap<>();
    private final AtomicInteger normalCallbacks = new AtomicInteger();
    private final Object requestLock = new Object();
    private u91 sortId = u91.SIZE_DESC;
    private final ConcurrentHashMap<Integer, pu> mQueue = new ConcurrentHashMap<>();
    private final CapturedUrl mCapturedUrl = new CapturedUrl(true, null);
    private Handler mMainHandler = new Handler(Looper.getMainLooper());
    private AtomicInteger tabId = new AtomicInteger(0);
    private final AtomicBoolean dirty = new AtomicBoolean(false);
    private final Set<String> typeSelection = new LinkedHashSet(11);
    private final Set<String> customTypes = new LinkedHashSet();
    private final AtomicInteger requestCount = new AtomicInteger(0);
    private final AtomicInteger responseCount = new AtomicInteger(0);
    private int grabLevel = 1;
    private boolean grabSubDomainOnly = true;
    private final AtomicBoolean canceled = new AtomicBoolean(false);

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.GrabberActivity$1 */
    /* loaded from: classes.dex */
    public class AnonymousClass1 extends LinkAdapter {
        public AnonymousClass1(List list, boolean z) {
            super(list, z);
        }

        @Override // acr.browser.lightning.activity.GrabberActivity.LinkAdapter
        public View getHeaderView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            GrabberActivity.this.setupHeaderView(layoutInflater, viewGroup);
            GrabberActivity.this.adapter.setSelectedCount();
            return GrabberActivity.this.headerView;
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.GrabberActivity$10 */
    /* loaded from: classes.dex */
    public class AnonymousClass10 implements SearchView.OnQueryTextListener {
        public AnonymousClass10() {
        }

        @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextChange(String str) {
            GrabberActivity grabberActivity = GrabberActivity.this;
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            grabberActivity.searchText = str;
            GrabberActivity.this.refreshList();
            return true;
        }

        @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextSubmit(String str) {
            GrabberActivity grabberActivity = GrabberActivity.this;
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            grabberActivity.searchText = str;
            GrabberActivity.this.refreshList();
            return true;
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.GrabberActivity$11 */
    /* loaded from: classes.dex */
    public class AnonymousClass11 extends kr0 {
        private c62 resultState;
        final /* synthetic */ Intent val$data;
        final /* synthetic */ String val$result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass11(Activity activity, Intent intent, String str) {
            super(activity);
            r3 = intent;
            r4 = str;
        }

        @Override // i.xg0
        public Void doInBackground() {
            BufferedOutputStream bufferedOutputStream;
            c62 c62Var;
            BufferedOutputStream bufferedOutputStream2 = null;
            try {
                int m4499 = d43.m4499(0, r3.getStringExtra("extra_data"));
                StringBuilder sb = new StringBuilder();
                sb.append(r4);
                sb.append("/1DM_Grabber_export_");
                sb.append(m4499 == 2 ? "processed-" : "download-");
                sb.append(d43.f4175.format(new Date()));
                sb.append(".txt");
                lx0 lx0Var = new lx0(sb.toString());
                File file = lx0Var.f9191;
                bufferedOutputStream = new BufferedOutputStream(lx0Var.m7025(null));
                try {
                    try {
                        byte[] bytes = "\n".getBytes();
                        if (m4499 != 0) {
                            GrabberActivity grabberActivity = GrabberActivity.this;
                            if (m4499 != 3) {
                                List<RemoteFile> selectedItems = m4499 == 2 ? grabberActivity.adapter.getSelectedItems() : grabberActivity.adapter.getRealValues();
                                if (selectedItems.size() > 0) {
                                    Iterator<RemoteFile> it = selectedItems.iterator();
                                    int i2 = 0;
                                    while (it.hasNext()) {
                                        String url = it.next().getUrl(false);
                                        if (!TextUtils.isEmpty(url)) {
                                            if (i2 > 0) {
                                                bufferedOutputStream.write(bytes);
                                            }
                                            bufferedOutputStream.write(url.getBytes());
                                            i2++;
                                        }
                                    }
                                    bufferedOutputStream.flush();
                                    if (i2 > 0) {
                                        c62Var = new c62(false, GrabberActivity.this.getString(R.string.download_exported, i2 + "", "\"" + file.getAbsolutePath() + "\""));
                                    } else {
                                        d43.m4387(bufferedOutputStream);
                                        d43.m4408(lx0Var);
                                        c62Var = new c62(true, GrabberActivity.this.getString(R.string.no_download_link_export));
                                    }
                                } else {
                                    c62Var = new c62(true, GrabberActivity.this.getString(R.string.no_download_link_export));
                                }
                            } else if (grabberActivity.mCapturedUrl.getProcessedLinkCountForGrabber() > 0) {
                                int i3 = 0;
                                for (String str : GrabberActivity.this.mCapturedUrl.getProcessedLinksForGrabber()) {
                                    if (!TextUtils.isEmpty(str)) {
                                        if (i3 > 0) {
                                            bufferedOutputStream.write(bytes);
                                        }
                                        bufferedOutputStream.write(str.getBytes());
                                        i3++;
                                    }
                                }
                                bufferedOutputStream.flush();
                                if (i3 > 0) {
                                    c62Var = new c62(false, GrabberActivity.this.getString(R.string.x_links_exported_at_y, i3 + "", "\"" + file.getAbsolutePath() + "\""));
                                } else {
                                    d43.m4387(bufferedOutputStream);
                                    d43.m4408(lx0Var);
                                    c62Var = new c62(true, GrabberActivity.this.getString(R.string.no_link_found));
                                }
                            } else {
                                c62Var = new c62(true, GrabberActivity.this.getString(R.string.no_link_found));
                            }
                        } else if (GrabberActivity.this.capturedUrlList.size() > 0) {
                            Iterator it2 = GrabberActivity.this.capturedUrlList.values().iterator();
                            int i4 = 0;
                            while (it2.hasNext()) {
                                String str2 = ((wx2) it2.next()).f15938;
                                if (!TextUtils.isEmpty(str2)) {
                                    if (i4 > 0) {
                                        bufferedOutputStream.write(bytes);
                                    }
                                    bufferedOutputStream.write(str2.getBytes());
                                    i4++;
                                }
                            }
                            bufferedOutputStream.flush();
                            if (i4 > 0) {
                                c62Var = new c62(false, GrabberActivity.this.getString(R.string.x_links_exported_at_y, i4 + "", "\"" + file.getAbsolutePath() + "\""));
                            } else {
                                d43.m4387(bufferedOutputStream);
                                d43.m4408(lx0Var);
                                c62Var = new c62(true, GrabberActivity.this.getString(R.string.no_link_found));
                            }
                        } else {
                            c62Var = new c62(true, GrabberActivity.this.getString(R.string.no_link_found));
                        }
                        this.resultState = c62Var;
                    } catch (Exception e) {
                        e = e;
                        this.resultState = new c62(true, e.getMessage());
                        d43.m4387(bufferedOutputStream);
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedOutputStream2 = bufferedOutputStream;
                    d43.m4387(bufferedOutputStream2);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                bufferedOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                d43.m4387(bufferedOutputStream2);
                throw th;
            }
            d43.m4387(bufferedOutputStream);
            return null;
        }

        @Override // i.kr0, i.xg0
        public void onPostExecute(Void r3) {
            super.onPostExecute(r3);
            c62 c62Var = this.resultState;
            if (c62Var != null) {
                boolean z = c62Var.f3580;
                GrabberActivity grabberActivity = GrabberActivity.this;
                if (z) {
                    d43.m4315(grabberActivity.getApplicationContext(), this.resultState.f3579, 1);
                } else {
                    d43.m4244(grabberActivity.getApplicationContext(), this.resultState.f3579, 1);
                }
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.GrabberActivity$2 */
    /* loaded from: classes.dex */
    public class AnonymousClass2 implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ TextView val$threadText;

        public AnonymousClass2(TextView textView) {
            r2 = textView;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
            r2.setText(Html.fromHtml(GrabberActivity.this.getString(R.string.no_of_parts, "<b>" + (i2 + 1) + "</b>")));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.GrabberActivity$3 */
    /* loaded from: classes.dex */
    public class AnonymousClass3 implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ TextView val$speedText;

        public AnonymousClass3(TextView textView) {
            r2 = textView;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
            String string;
            int max = seekBar.getMax();
            TextView textView = r2;
            GrabberActivity grabberActivity = GrabberActivity.this;
            if (i2 == max) {
                string = grabberActivity.getString(R.string.download_speed_limit, "<b>" + GrabberActivity.this.getString(R.string.max) + "</b>");
            } else {
                string = grabberActivity.getString(R.string.download_speed_limit, "<b>" + d43.m4618(GrabberActivity.this, i2, false) + "</b>");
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
    /* renamed from: acr.browser.lightning.activity.GrabberActivity$4 */
    /* loaded from: classes.dex */
    public class AnonymousClass4 implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ TextView val$upSpeedText;

        public AnonymousClass4(TextView textView) {
            r2 = textView;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
            String string;
            int max = seekBar.getMax();
            TextView textView = r2;
            GrabberActivity grabberActivity = GrabberActivity.this;
            if (i2 == max) {
                string = grabberActivity.getString(R.string.upload_speed_limit, "<b>" + GrabberActivity.this.getString(R.string.max) + "</b>");
            } else {
                string = grabberActivity.getString(R.string.upload_speed_limit, "<b>" + d43.m4618(GrabberActivity.this, i2, true) + "</b>");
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
    /* renamed from: acr.browser.lightning.activity.GrabberActivity$5 */
    /* loaded from: classes.dex */
    public class AnonymousClass5 implements TextWatcher {
        final /* synthetic */ TextView val$download_location;

        public AnonymousClass5(TextView textView) {
            r2 = textView;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            rz0.m9079(GrabberActivity.this, r2, editable);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.GrabberActivity$6 */
    /* loaded from: classes.dex */
    public class AnonymousClass6 implements ae0 {
        final /* synthetic */ MaterialEditText val$location;

        public AnonymousClass6(MaterialEditText materialEditText) {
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
            p7.m8078().m8122(new n(2, charSequence));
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
    /* renamed from: acr.browser.lightning.activity.GrabberActivity$7 */
    /* loaded from: classes.dex */
    public class AnonymousClass7 extends DismissListener {
        public AnonymousClass7() {
        }

        @Override // acr.browser.lightning.view.DismissListener
        public void onDialogDismiss(DialogInterface dialogInterface) {
            GrabberActivity.this.mLocation = null;
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.GrabberActivity$8 */
    /* loaded from: classes.dex */
    public class AnonymousClass8 implements li1 {
        final /* synthetic */ CheckBox val$cbAdvanceDownload;
        final /* synthetic */ CheckBox val$cbDisableFileMove;
        final /* synthetic */ CheckBox val$cbProxy;
        final /* synthetic */ CheckBox val$cbRetry;
        final /* synthetic */ CheckBox val$cbSkipDuplicateFile;
        final /* synthetic */ CheckBox val$cbSkipDuplicateUrl;
        final /* synthetic */ CheckBox val$cbWifi;
        final /* synthetic */ boolean val$download;
        final /* synthetic */ StringBuilder val$downloadLocation;
        final /* synthetic */ List val$links;
        final /* synthetic */ MaterialEditText val$location;
        final /* synthetic */ SeekBar val$sliderSpeed;
        final /* synthetic */ SeekBar val$sliderUpSpeed;
        final /* synthetic */ SeekBar val$threadNum;

        /* compiled from: RBMods */
        /* renamed from: acr.browser.lightning.activity.GrabberActivity$8$1 */
        /* loaded from: classes.dex */
        public class AnonymousClass1 extends kr0 {
            int count = 0;

            public AnonymousClass1(Activity activity) {
                super(activity);
                this.count = 0;
            }

            @Override // i.xg0
            public Void doInBackground() {
                boolean z;
                ArrayList arrayList = new ArrayList();
                String m9734 = vs1.m9734(r2);
                if (m9734.length() == 0) {
                    m9734 = d43.m4567(GrabberActivity.this.getApplicationContext()).m7897();
                }
                boolean z2 = true;
                boolean z3 = !d43.m4273(m9734, r3) && d43.m4567(GrabberActivity.this.getApplicationContext()).f11004;
                boolean m2625 = r4.m2625();
                Comparator comparator = String.CASE_INSENSITIVE_ORDER;
                TreeSet treeSet = new TreeSet(comparator);
                if (r5.isChecked()) {
                    treeSet.addAll(t80.m9252().m9257().m7379());
                }
                long currentTimeMillis = System.currentTimeMillis();
                for (RemoteFile remoteFile : r6) {
                    String url = remoteFile.getUrl(z2);
                    if (treeSet.contains(url)) {
                        z = m2625;
                    } else {
                        z = m2625;
                        arrayList.add(new s80(new DownloadInfo(z2).setUri(url).setAudioUri(remoteFile.getAudioUri(z2)).setName(remoteFile.getFileName()).setLength(remoteFile.getFileType() != 8 ? remoteFile.getLength() : 0L).setStream(remoteFile.isStream()).setDir(z3 ? m9734 : d43.m4505(GrabberActivity.this.getApplicationContext(), m9734, remoteFile.getFileType(), false)).setType(remoteFile.getFileType()).setDefaultLimits(GrabberActivity.this.getApplicationContext()).setContentType(remoteFile.getContentType()).setReferer(remoteFile.getReferer1()).setRefererOriginal(remoteFile.getReferer2()).setDownLimit(d43.m4617(r7.getProgress(), false)).setUpLimit(d43.m4617(r8.getProgress(), true)).setThreadnum(r9.getProgress() + 1, true).setWifiOnly(r10.isChecked()).setRetry(r11.isChecked()).setAdvanceDownloadMethod(r12.isChecked()).setProxy(r13.isChecked()).setMoveFile(z).setUserAgent(remoteFile.getUserAgent()).setMaxRetries(d43.m4561(GrabberActivity.this.getApplicationContext(), false).f11026).setUseReferer(1).setAddedOn(currentTimeMillis).setLinkType(remoteFile.getLinkType()).setSpecialType(remoteFile.getSpecialType()).setConversionNeeded(remoteFile.isConversionNeeded()).setRuntime(remoteFile.getRuntime()).setM3u8(remoteFile.isM3u8()).setIdentifier(remoteFile.getIdentifier()).setAdditionalHeaders(remoteFile.getAdditionalHeaders()).setInitialUrl(remoteFile.getInitialUrl()).setM3u8DecryptionKeyRequired(remoteFile.isM3u8DecryptionKeyRequired()).setM3u8EncryptedStream(remoteFile.isEncryptedStream()).setSplitFileType(remoteFile.isHasSplitAudioVideo()).setTotalPartsCount(remoteFile.getPartCount()).setCookies(remoteFile.getCookies()).setResume(remoteFile.isResume()), remoteFile.isLazyEncryptionResolution() ? null : remoteFile.getThreadInfos()));
                        currentTimeMillis++;
                    }
                    m2625 = z;
                    z2 = true;
                }
                TreeMap treeMap = new TreeMap(comparator);
                ArrayList<s80> arrayList2 = r14.isChecked() ? new ArrayList(arrayList.size()) : arrayList;
                try {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        s80 s80Var = (s80) it.next();
                        Set set = (Set) treeMap.get(s80Var.f13383.getDir());
                        if (set == null) {
                            set = mz.m7342(GrabberActivity.this.getApplicationContext()).m7380(s80Var.f13383.getDir(), null);
                            set.addAll(new lx0(s80Var.f13383.getDir()).m7028());
                            treeMap.put(s80Var.f13383.getDir(), set);
                        }
                        if (r14.isChecked()) {
                            if (!set.contains(Integer.valueOf(d43.m4421(s80Var.f13383.getName())))) {
                                arrayList2.add(s80Var);
                            }
                        }
                        DownloadInfo downloadInfo = s80Var.f13383;
                        GrabberActivity.this.getApplicationContext();
                        downloadInfo.setName(d43.m4507(s80Var.f13383, false, set));
                        set.add(Integer.valueOf(d43.m4421(s80Var.f13383.getName())));
                    }
                    treeMap.clear();
                    ArrayList arrayList3 = new ArrayList();
                    for (s80 s80Var2 : arrayList2) {
                        if (t80.m9252().m9257().m7415(s80Var2.f13383, s80Var2.f13385, false)) {
                            this.count++;
                            if (r15) {
                                arrayList3.add(s80Var2.f13383);
                            }
                        }
                    }
                    arrayList.clear();
                    r6.clear();
                    if (!r15 || arrayList3.size() <= 0) {
                        return null;
                    }
                    DownloadService.m10554(GrabberActivity.this.getApplicationContext(), arrayList3, false, R.id.date_asc);
                    arrayList3.clear();
                    return null;
                } catch (Throwable th) {
                    treeMap.clear();
                    throw th;
                }
            }

            @Override // i.kr0, i.xg0
            public void onPostExecute(Void r4) {
                super.onPostExecute(r4);
                AnonymousClass8 anonymousClass8 = AnonymousClass8.this;
                boolean z = r15;
                Context applicationContext = GrabberActivity.this.getApplicationContext();
                AnonymousClass8 anonymousClass82 = AnonymousClass8.this;
                d43.m4244(applicationContext, z ? GrabberActivity.this.getString(R.string.n_links_downloaded, Integer.valueOf(this.count)) : GrabberActivity.this.getString(R.string.n_links_added, Integer.valueOf(this.count)), 1);
                GrabberActivity.this.setResult(-1);
            }
        }

        public AnonymousClass8(MaterialEditText materialEditText, StringBuilder sb, CheckBox checkBox, CheckBox checkBox2, List list, SeekBar seekBar, SeekBar seekBar2, SeekBar seekBar3, CheckBox checkBox3, CheckBox checkBox4, CheckBox checkBox5, CheckBox checkBox6, CheckBox checkBox7, boolean z) {
            r2 = materialEditText;
            r3 = sb;
            r4 = checkBox;
            r5 = checkBox2;
            r6 = list;
            r7 = seekBar;
            r8 = seekBar2;
            r9 = seekBar3;
            r10 = checkBox3;
            r11 = checkBox4;
            r12 = checkBox5;
            r13 = checkBox6;
            r14 = checkBox7;
            r15 = z;
        }

        @Override // i.li1
        public void onClick(mi1 mi1Var, m30 m30Var) {
            new kr0(GrabberActivity.this) { // from class: acr.browser.lightning.activity.GrabberActivity.8.1
                int count = 0;

                public AnonymousClass1(Activity activity) {
                    super(activity);
                    this.count = 0;
                }

                @Override // i.xg0
                public Void doInBackground() {
                    boolean z;
                    ArrayList arrayList = new ArrayList();
                    String m9734 = vs1.m9734(r2);
                    if (m9734.length() == 0) {
                        m9734 = d43.m4567(GrabberActivity.this.getApplicationContext()).m7897();
                    }
                    boolean z2 = true;
                    boolean z3 = !d43.m4273(m9734, r3) && d43.m4567(GrabberActivity.this.getApplicationContext()).f11004;
                    boolean m2625 = r4.m2625();
                    Comparator comparator = String.CASE_INSENSITIVE_ORDER;
                    TreeSet treeSet = new TreeSet(comparator);
                    if (r5.isChecked()) {
                        treeSet.addAll(t80.m9252().m9257().m7379());
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    for (RemoteFile remoteFile : r6) {
                        String url = remoteFile.getUrl(z2);
                        if (treeSet.contains(url)) {
                            z = m2625;
                        } else {
                            z = m2625;
                            arrayList.add(new s80(new DownloadInfo(z2).setUri(url).setAudioUri(remoteFile.getAudioUri(z2)).setName(remoteFile.getFileName()).setLength(remoteFile.getFileType() != 8 ? remoteFile.getLength() : 0L).setStream(remoteFile.isStream()).setDir(z3 ? m9734 : d43.m4505(GrabberActivity.this.getApplicationContext(), m9734, remoteFile.getFileType(), false)).setType(remoteFile.getFileType()).setDefaultLimits(GrabberActivity.this.getApplicationContext()).setContentType(remoteFile.getContentType()).setReferer(remoteFile.getReferer1()).setRefererOriginal(remoteFile.getReferer2()).setDownLimit(d43.m4617(r7.getProgress(), false)).setUpLimit(d43.m4617(r8.getProgress(), true)).setThreadnum(r9.getProgress() + 1, true).setWifiOnly(r10.isChecked()).setRetry(r11.isChecked()).setAdvanceDownloadMethod(r12.isChecked()).setProxy(r13.isChecked()).setMoveFile(z).setUserAgent(remoteFile.getUserAgent()).setMaxRetries(d43.m4561(GrabberActivity.this.getApplicationContext(), false).f11026).setUseReferer(1).setAddedOn(currentTimeMillis).setLinkType(remoteFile.getLinkType()).setSpecialType(remoteFile.getSpecialType()).setConversionNeeded(remoteFile.isConversionNeeded()).setRuntime(remoteFile.getRuntime()).setM3u8(remoteFile.isM3u8()).setIdentifier(remoteFile.getIdentifier()).setAdditionalHeaders(remoteFile.getAdditionalHeaders()).setInitialUrl(remoteFile.getInitialUrl()).setM3u8DecryptionKeyRequired(remoteFile.isM3u8DecryptionKeyRequired()).setM3u8EncryptedStream(remoteFile.isEncryptedStream()).setSplitFileType(remoteFile.isHasSplitAudioVideo()).setTotalPartsCount(remoteFile.getPartCount()).setCookies(remoteFile.getCookies()).setResume(remoteFile.isResume()), remoteFile.isLazyEncryptionResolution() ? null : remoteFile.getThreadInfos()));
                            currentTimeMillis++;
                        }
                        m2625 = z;
                        z2 = true;
                    }
                    TreeMap treeMap = new TreeMap(comparator);
                    ArrayList<s80> arrayList2 = r14.isChecked() ? new ArrayList(arrayList.size()) : arrayList;
                    try {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            s80 s80Var = (s80) it.next();
                            Set set = (Set) treeMap.get(s80Var.f13383.getDir());
                            if (set == null) {
                                set = mz.m7342(GrabberActivity.this.getApplicationContext()).m7380(s80Var.f13383.getDir(), null);
                                set.addAll(new lx0(s80Var.f13383.getDir()).m7028());
                                treeMap.put(s80Var.f13383.getDir(), set);
                            }
                            if (r14.isChecked()) {
                                if (!set.contains(Integer.valueOf(d43.m4421(s80Var.f13383.getName())))) {
                                    arrayList2.add(s80Var);
                                }
                            }
                            DownloadInfo downloadInfo = s80Var.f13383;
                            GrabberActivity.this.getApplicationContext();
                            downloadInfo.setName(d43.m4507(s80Var.f13383, false, set));
                            set.add(Integer.valueOf(d43.m4421(s80Var.f13383.getName())));
                        }
                        treeMap.clear();
                        ArrayList arrayList3 = new ArrayList();
                        for (s80 s80Var2 : arrayList2) {
                            if (t80.m9252().m9257().m7415(s80Var2.f13383, s80Var2.f13385, false)) {
                                this.count++;
                                if (r15) {
                                    arrayList3.add(s80Var2.f13383);
                                }
                            }
                        }
                        arrayList.clear();
                        r6.clear();
                        if (!r15 || arrayList3.size() <= 0) {
                            return null;
                        }
                        DownloadService.m10554(GrabberActivity.this.getApplicationContext(), arrayList3, false, R.id.date_asc);
                        arrayList3.clear();
                        return null;
                    } catch (Throwable th) {
                        treeMap.clear();
                        throw th;
                    }
                }

                @Override // i.kr0, i.xg0
                public void onPostExecute(Void r4) {
                    super.onPostExecute(r4);
                    AnonymousClass8 anonymousClass8 = AnonymousClass8.this;
                    boolean z = r15;
                    Context applicationContext = GrabberActivity.this.getApplicationContext();
                    AnonymousClass8 anonymousClass82 = AnonymousClass8.this;
                    d43.m4244(applicationContext, z ? GrabberActivity.this.getString(R.string.n_links_downloaded, Integer.valueOf(this.count)) : GrabberActivity.this.getString(R.string.n_links_added, Integer.valueOf(this.count)), 1);
                    GrabberActivity.this.setResult(-1);
                }
            }.execute();
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.GrabberActivity$9 */
    /* loaded from: classes.dex */
    public class AnonymousClass9 implements MenuItem.OnActionExpandListener {
        public AnonymousClass9() {
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            GrabberActivity.this.searchText = "";
            GrabberActivity.this.refreshList();
            return true;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            GrabberActivity.this.searchText = "";
            GrabberActivity.this.refreshList();
            return true;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class GrabberTask extends xg0 {
        private final WeakReference<GrabberActivity> activityWeakReference;
        private final AtomicReference<xm> callAtomicReference = new AtomicReference<>();
        private volatile boolean discovering;

        public GrabberTask(GrabberActivity grabberActivity) {
            this.activityWeakReference = new WeakReference<>(grabberActivity);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:24:0x01ca  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x01da A[Catch: all -> 0x03ab, TryCatch #0 {all -> 0x03ab, blocks: (B:3:0x0004, B:4:0x0024, B:6:0x002a, B:8:0x0036, B:10:0x0044, B:12:0x0054, B:13:0x007c, B:15:0x008a, B:17:0x009e, B:20:0x00ba, B:21:0x01ba, B:22:0x01bc, B:26:0x01da, B:27:0x0201, B:29:0x0207, B:86:0x01cc, B:87:0x00ce, B:89:0x012f, B:94:0x016b, B:96:0x0179, B:98:0x017f, B:100:0x0185, B:103:0x018b, B:107:0x0198), top: B:2:0x0004 }] */
        /* JADX WARN: Removed duplicated region for block: B:75:0x0363 A[Catch: all -> 0x03ad, TryCatch #1 {all -> 0x03ad, blocks: (B:73:0x032e, B:75:0x0363, B:76:0x036b, B:78:0x0371, B:80:0x039f), top: B:72:0x032e }] */
        /* JADX WARN: Removed duplicated region for block: B:86:0x01cc A[Catch: all -> 0x03ab, TryCatch #0 {all -> 0x03ab, blocks: (B:3:0x0004, B:4:0x0024, B:6:0x002a, B:8:0x0036, B:10:0x0044, B:12:0x0054, B:13:0x007c, B:15:0x008a, B:17:0x009e, B:20:0x00ba, B:21:0x01ba, B:22:0x01bc, B:26:0x01da, B:27:0x0201, B:29:0x0207, B:86:0x01cc, B:87:0x00ce, B:89:0x012f, B:94:0x016b, B:96:0x0179, B:98:0x017f, B:100:0x0185, B:103:0x018b, B:107:0x0198), top: B:2:0x0004 }] */
        /* JADX WARN: Type inference failed for: r14v0 */
        /* JADX WARN: Type inference failed for: r14v1, types: [java.util.Map] */
        /* JADX WARN: Type inference failed for: r14v15 */
        /* JADX WARN: Type inference failed for: r16v0 */
        /* JADX WARN: Type inference failed for: r16v1, types: [java.lang.Void] */
        /* JADX WARN: Type inference failed for: r16v10 */
        /* JADX WARN: Type inference failed for: r16v2 */
        /* JADX WARN: Type inference failed for: r16v3 */
        /* JADX WARN: Type inference failed for: r16v4 */
        /* JADX WARN: Type inference failed for: r16v6 */
        /* JADX WARN: Type inference failed for: r16v8 */
        /* JADX WARN: Type inference failed for: r16v9 */
        /* JADX WARN: Type inference failed for: r4v0 */
        /* JADX WARN: Type inference failed for: r4v1 */
        /* JADX WARN: Type inference failed for: r4v2 */
        /* JADX WARN: Type inference failed for: r4v3 */
        /* JADX WARN: Type inference failed for: r4v5 */
        /* JADX WARN: Type inference failed for: r4v53, types: [org.jsoup.nodes.Node, org.jsoup.nodes.Element] */
        /* JADX WARN: Type inference failed for: r4v54 */
        /* JADX WARN: Type inference failed for: r4v58 */
        /* JADX WARN: Type inference failed for: r4v59 */
        @Override // i.xg0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Void doInBackground() {
            ?? r16;
            ?? r14;
            Document document;
            wx2 wx2Var;
            String str;
            String replace;
            boolean z = false;
            String str2 = null;
            try {
                this.activityWeakReference.get().saveTypeSelectionAndFilterInfo();
                ?? r4 = 0;
                loop0: for (Map.Entry entry : this.activityWeakReference.get().capturedUrlList.entrySet()) {
                    if (isCancelled()) {
                        break;
                    }
                    if (!d43.m4689(((wx2) entry.getValue()).f15938)) {
                        if (GrabberActivity.getProviderLinkType(((wx2) entry.getValue()).f15938) != va3.NONE) {
                            wx2 wx2Var2 = (wx2) entry.getValue();
                            wx2Var2.f15934.add(new wx2(wx2Var2.f15937, 1, wx2Var2.f15938, str2));
                            this.activityWeakReference.get().processUrls(d43.m4508(wx2Var2.f15938), wx2Var2);
                        } else {
                            try {
                                if (((wx2) entry.getValue()).f15934.size() == 0) {
                                    if (!this.activityWeakReference.get().btnGrab.f2285.get()) {
                                        break;
                                    }
                                    boolean isEmpty = TextUtils.isEmpty(((wx2) entry.getValue()).f15935);
                                    int i2 = me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowMinWidthMinor;
                                    if (isEmpty) {
                                        AtomicInteger atomicInteger = new AtomicInteger(z ? 1 : 0);
                                        StringBuilder sb = new StringBuilder();
                                        this.activityWeakReference.get().requestCount.incrementAndGet();
                                        this.activityWeakReference.get().updateProgress();
                                        String m4666 = d43.m4666(((wx2) entry.getValue()).f15938, null, null, this.activityWeakReference.get().useProxy, 100000, this.activityWeakReference.get().mUserAgent, null, atomicInteger, sb, this.callAtomicReference, true, null);
                                        if (!TextUtils.isEmpty(m4666)) {
                                            ((wx2) entry.getValue()).f15935 = m4666.replace("\\/", "/");
                                            this.activityWeakReference.get().responseCount.incrementAndGet();
                                            this.activityWeakReference.get().updateProgress();
                                            if (!this.activityWeakReference.get().btnGrab.f2285.get()) {
                                                break;
                                            }
                                            r4 = !TextUtils.isEmpty(((wx2) entry.getValue()).f15935) ? str2 : Jsoup.parse(((wx2) entry.getValue()).f15935);
                                            if (r4 != 0) {
                                                r4.setBaseUri(((wx2) entry.getValue()).f15938);
                                                Elements select = r4.select("iframe");
                                                select.addAll(r4.select("frame"));
                                                HashMap hashMap = new HashMap(select.size());
                                                Iterator it = select.iterator();
                                                while (it.hasNext()) {
                                                    r16 = str2;
                                                    try {
                                                        String attr = ((Element) it.next()).attr("src");
                                                        if (!d43.m4749(attr)) {
                                                            String m5035 = e10.m5035(((wx2) entry.getValue()).f15938, attr);
                                                            if (!d43.m4689(m5035) && !hashMap.containsKey(m5035)) {
                                                                if (!this.activityWeakReference.get().btnGrab.f2285.get()) {
                                                                    break loop0;
                                                                }
                                                                AtomicInteger atomicInteger2 = new AtomicInteger(z ? 1 : 0);
                                                                StringBuilder sb2 = new StringBuilder();
                                                                this.activityWeakReference.get().requestCount.incrementAndGet();
                                                                this.activityWeakReference.get().updateProgress();
                                                                String m46662 = d43.m4666(m5035, null, null, this.activityWeakReference.get().useProxy, 100000, this.activityWeakReference.get().mUserAgent, null, atomicInteger2, sb2, this.callAtomicReference, true, null);
                                                                if (!TextUtils.isEmpty(m46662)) {
                                                                    replace = m46662.replace("\\/", "/");
                                                                } else {
                                                                    if (this.activityWeakReference.get().useProxy && (atomicInteger2.get() == 124 || atomicInteger2.get() == i2 || atomicInteger2.get() == 126)) {
                                                                        this.activityWeakReference.get().proxyError = sb2;
                                                                        break loop0;
                                                                    }
                                                                    Locale locale = Locale.ROOT;
                                                                    replace = "<!DOCTYPE html><html><body><a href='" + attr + "'>Sample</a></body></html>";
                                                                }
                                                                hashMap.put(m5035, replace);
                                                                this.activityWeakReference.get().responseCount.incrementAndGet();
                                                                this.activityWeakReference.get().updateProgress();
                                                                if (!this.activityWeakReference.get().btnGrab.f2285.get()) {
                                                                    break loop0;
                                                                }
                                                            }
                                                        } else {
                                                            continue;
                                                        }
                                                    } catch (Throwable unused) {
                                                    }
                                                    str2 = r16;
                                                    z = false;
                                                    i2 = me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowMinWidthMinor;
                                                }
                                                r16 = str2;
                                                document = r4;
                                                r14 = hashMap;
                                                Document document2 = document;
                                                String m4508 = d43.m4508(((wx2) entry.getValue()).f15938);
                                                this.activityWeakReference.get().processDocument(m4508, (wx2) entry.getValue(), 1, ((wx2) entry.getValue()).f15938, ((wx2) entry.getValue()).f15935, document2);
                                                if (r14 != null) {
                                                    for (Map.Entry entry2 : r14.entrySet()) {
                                                        this.activityWeakReference.get().processDocument(m4508, (wx2) entry.getValue(), 1, (String) entry2.getKey(), (String) entry2.getValue(), null);
                                                    }
                                                    r14.clear();
                                                }
                                                r4 = document2;
                                                str2 = r16;
                                                z = false;
                                                r4 = r4;
                                            }
                                        } else {
                                            if (this.activityWeakReference.get().useProxy && (atomicInteger.get() == 124 || atomicInteger.get() == 125 || atomicInteger.get() == 126)) {
                                                this.activityWeakReference.get().proxyError = sb;
                                                break;
                                            }
                                            wx2Var = (wx2) entry.getValue();
                                            Locale locale2 = Locale.ROOT;
                                            str = "<!DOCTYPE html><html><body><a href='" + ((wx2) entry.getValue()).f15938 + "'>Sample</a></body></html>";
                                        }
                                    } else {
                                        wx2Var = (wx2) entry.getValue();
                                        str = ((wx2) entry.getValue()).f15935.replace("\\/", "/");
                                    }
                                    wx2Var.f15935 = str;
                                    if (!TextUtils.isEmpty(((wx2) entry.getValue()).f15935)) {
                                    }
                                    if (r4 != 0) {
                                    }
                                }
                                String m45082 = d43.m4508(((wx2) entry.getValue()).f15938);
                                this.activityWeakReference.get().processDocument(m45082, (wx2) entry.getValue(), 1, ((wx2) entry.getValue()).f15938, ((wx2) entry.getValue()).f15935, document2);
                                if (r14 != null) {
                                }
                                r4 = document2;
                                str2 = r16;
                                z = false;
                                r4 = r4;
                            } catch (Throwable unused2) {
                            }
                            String str3 = str2;
                            r14 = str3;
                            document = r4;
                            r16 = str3;
                            Document document22 = document;
                        }
                    }
                    r16 = str2;
                    str2 = r16;
                    z = false;
                    r4 = r4;
                }
            } catch (Throwable unused3) {
            }
            r16 = str2;
            z = false;
            this.discovering = z;
            return r16;
        }

        @Override // i.xg0
        public void onCancelled(Void r1, Throwable th) {
            super.onCancelled((Object) r1, th);
            d43.m4364(this.callAtomicReference);
            if (this.activityWeakReference.get() != null) {
                this.activityWeakReference.get().finishGrabIfIdle();
            }
        }

        @Override // i.xg0
        public void onError(Throwable th) {
            d43.m4315(this.activityWeakReference.get(), th.getMessage(), 1);
        }

        @Override // i.xg0
        public void onPostExecute(Void r1) {
            if (this.activityWeakReference.get() != null) {
                this.activityWeakReference.get().finishGrabIfIdle();
            }
        }

        @Override // i.xg0
        public void onPreExecute() {
            if (this.activityWeakReference.get() != null) {
                this.discovering = true;
                this.activityWeakReference.get().requestCount.set(0);
                this.activityWeakReference.get().responseCount.set(0);
                this.activityWeakReference.get().btnGrab.setFlipped(true);
                this.activityWeakReference.get().btnGrab.setText(R.string.stop);
                this.activityWeakReference.get();
                MyAppCompatActivity.setVisibility(this.activityWeakReference.get().loading, 0);
                this.activityWeakReference.get();
                MyAppCompatActivity.setVisibility(this.activityWeakReference.get().progress_text, 0);
                this.activityWeakReference.get().toggleOptions(true, true, true);
                this.activityWeakReference.get().refreshList();
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public abstract class LinkAdapter extends androidx.recyclerview.widget.m {
        private static final int VIEW_HOLDER_HEADER = 1;
        private static final int VIEW_HOLDER_ITEM_FULLNAME = 2;
        private boolean approxSize;
        private int disableColor;
        private boolean fullFileName;
        private long totalFileSize = 0;
        private List<RemoteFile> values;

        /* compiled from: RBMods */
        /* loaded from: classes.dex */
        public class FullNameViewHolder extends ViewHolder {
            public FullNameViewHolder(View view) {
                super(view);
            }
        }

        /* compiled from: RBMods */
        /* loaded from: classes.dex */
        public class HeaderHolder extends androidx.recyclerview.widget.y {
            public HeaderHolder(View view) {
                super(view);
            }
        }

        /* compiled from: RBMods */
        /* loaded from: classes.dex */
        public class ViewHolder extends androidx.recyclerview.widget.y {
            public ImageView icon;
            public TextView link;
            public TextView name;
            public TextView no_audio;
            public EImageView preview;
            public CheckBox select;
            public TextView size;

            public ViewHolder(View view) {
                super(view);
                this.name = (TextView) view.findViewById(R.id.name);
                this.size = (TextView) view.findViewById(R.id.size);
                TextView textView = (TextView) view.findViewById(R.id.no_audio);
                this.no_audio = textView;
                textView.setTextColor(Color.parseColor(d43.m4482(GrabberActivity.this)));
                this.link = (TextView) view.findViewById(R.id.link);
                this.icon = (ImageView) view.findViewById(R.id.icon);
                this.select = (CheckBox) view.findViewById(R.id.select);
                this.preview = (EImageView) view.findViewById(R.id.preview);
                final int i2 = 1;
                this.name.setSelected(true);
                final int i3 = 0;
                this.itemView.setOnClickListener(new View.OnClickListener(this) { // from class: i.fs0

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ GrabberActivity.LinkAdapter.ViewHolder f5735;

                    {
                        this.f5735 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i4 = i3;
                        GrabberActivity.LinkAdapter.ViewHolder viewHolder = this.f5735;
                        if (i4 != 0) {
                            viewHolder.lambda$new$4(view2);
                        } else {
                            viewHolder.lambda$new$0(view2);
                        }
                    }
                });
                this.itemView.setOnLongClickListener(new c4(this, 5));
                this.preview.setOnClickListener(new View.OnClickListener(this) { // from class: i.fs0

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ GrabberActivity.LinkAdapter.ViewHolder f5735;

                    {
                        this.f5735 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i4 = i2;
                        GrabberActivity.LinkAdapter.ViewHolder viewHolder = this.f5735;
                        if (i4 != 0) {
                            viewHolder.lambda$new$4(view2);
                        } else {
                            viewHolder.lambda$new$0(view2);
                        }
                    }
                });
            }

            public /* synthetic */ void lambda$new$0(View view) {
                try {
                    int adapterPosition = getAdapterPosition();
                    if (adapterPosition < 0 || adapterPosition >= LinkAdapter.this.values.size()) {
                        LinkAdapter.this.notifyDataSetChanged();
                    } else {
                        ((RemoteFile) LinkAdapter.this.values.get(adapterPosition)).setSelected(!r0.isSelected());
                        LinkAdapter.this.setSelectedCount();
                        LinkAdapter.this.notifyItemChanged(adapterPosition);
                    }
                } catch (Throwable unused) {
                }
            }

            public boolean lambda$new$1(RemoteFile remoteFile, MenuItem menuItem) {
                if (menuItem.getItemId() == 1) {
                    boolean m4371 = d43.m4371(GrabberActivity.this.getApplicationContext(), remoteFile.getUrl(true), false);
                    LinkAdapter linkAdapter = LinkAdapter.this;
                    if (m4371) {
                        d43.m4244(GrabberActivity.this.getApplicationContext(), GrabberActivity.this.getString(R.string.download_link_copied), 1);
                    } else {
                        d43.m4315(GrabberActivity.this.getApplicationContext(), GrabberActivity.this.getString(R.string.download_link_not_copied), 1);
                    }
                }
                return true;
            }

            public /* synthetic */ boolean lambda$new$2(View view) {
                int adapterPosition = getAdapterPosition();
                if (adapterPosition < 0 || adapterPosition >= LinkAdapter.this.values.size()) {
                    LinkAdapter.this.notifyDataSetChanged();
                } else {
                    RemoteFile remoteFile = (RemoteFile) LinkAdapter.this.values.get(adapterPosition);
                    PopupMenu popupMenu = new PopupMenu(GrabberActivity.this, view);
                    popupMenu.getMenu().add(1, 1, 1, GrabberActivity.this.getString(R.string.copy_link_clipboard));
                    popupMenu.setOnMenuItemClickListener(new es0(this, remoteFile, 1));
                    popupMenu.show();
                }
                return true;
            }

            public /* synthetic */ boolean lambda$new$3(RemoteFile remoteFile, MenuItem menuItem) {
                GrabberActivity grabberActivity;
                String m4429;
                String cookies;
                String userAgent;
                Map<String, String> map;
                boolean z;
                String str;
                String str2;
                int i2;
                String str3;
                if (menuItem.getItemId() != R.id.action_stream) {
                    if (menuItem.getItemId() == R.id.action_stream_audio) {
                        grabberActivity = GrabberActivity.this;
                        String audioUri = remoteFile.getAudioUri(true);
                        int fileType = remoteFile.getFileType();
                        String contentType = remoteFile.getContentType();
                        m4429 = d43.m4429(remoteFile.getReferer1(), remoteFile.getReferer2());
                        cookies = remoteFile.getCookies();
                        userAgent = remoteFile.getUserAgent();
                        Map<String, String> additionalHeadersMap = remoteFile.getAdditionalHeadersMap();
                        String string = GrabberActivity.this.getString(R.string.stream_using);
                        GrabberActivity.this.getString(R.string.err_stream_app_not_found);
                        map = additionalHeadersMap;
                        z = true;
                        str = string;
                        str2 = audioUri;
                        i2 = fileType;
                        str3 = contentType;
                    }
                    return false;
                }
                grabberActivity = GrabberActivity.this;
                String urlForPreviewAndStreaming = remoteFile.getUrlForPreviewAndStreaming();
                i2 = remoteFile.getFileType();
                str3 = remoteFile.getContentType();
                m4429 = d43.m4429(remoteFile.getReferer1(), remoteFile.getReferer2());
                String cookies2 = remoteFile.getCookies();
                String userAgent2 = remoteFile.getUserAgent();
                Map<String, String> additionalHeadersMap2 = remoteFile.getAdditionalHeadersMap();
                String string2 = GrabberActivity.this.getString(R.string.stream_using);
                GrabberActivity.this.getString(R.string.err_stream_app_not_found);
                z = false;
                str = string2;
                userAgent = userAgent2;
                map = additionalHeadersMap2;
                str2 = urlForPreviewAndStreaming;
                cookies = cookies2;
                d43.m4515(grabberActivity, str2, i2, str3, m4429, cookies, userAgent, map, str, z);
                return false;
            }

            public /* synthetic */ void lambda$new$4(View view) {
                int adapterPosition = getAdapterPosition();
                if (adapterPosition < 0 || adapterPosition >= LinkAdapter.this.values.size()) {
                    LinkAdapter.this.notifyDataSetChanged();
                    return;
                }
                RemoteFile remoteFile = (RemoteFile) LinkAdapter.this.values.get(adapterPosition);
                if (remoteFile.getType() == RemoteFile.Type.IMAGE) {
                    idm.internet.download.manager.a.m10876(GrabberActivity.this, false, remoteFile.getUrl(true), d43.m4429(remoteFile.getReferer1(), remoteFile.getReferer2()), remoteFile.getCookies(), remoteFile.getUserAgent(), remoteFile.getResolution(), remoteFile.getAdditionalHeadersMap(), false, true, null, false, GrabberActivity.this.useProxy);
                    return;
                }
                if (!remoteFile.isHasSplitAudioVideo() || remoteFile.isMpd()) {
                    if (remoteFile.getType() == RemoteFile.Type.VIDEO || remoteFile.getType() == RemoteFile.Type.AUDIO) {
                        GrabberActivity grabberActivity = GrabberActivity.this;
                        String url = remoteFile.getUrl(true);
                        int fileType = remoteFile.getFileType();
                        String contentType = remoteFile.getContentType();
                        String m4429 = d43.m4429(remoteFile.getReferer1(), remoteFile.getReferer2());
                        String cookies = remoteFile.getCookies();
                        String userAgent = remoteFile.getUserAgent();
                        Map<String, String> additionalHeadersMap = remoteFile.getAdditionalHeadersMap();
                        String string = GrabberActivity.this.getString(R.string.stream_using);
                        GrabberActivity.this.getString(R.string.err_stream_app_not_found);
                        d43.m4515(grabberActivity, url, fileType, contentType, m4429, cookies, userAgent, additionalHeadersMap, string, remoteFile.getType() == RemoteFile.Type.AUDIO);
                        return;
                    }
                    return;
                }
                PopupMenu popupMenu = new PopupMenu(GrabberActivity.this, view);
                GrabberActivity.this.getMenuInflater().inflate(R.menu.captured_download_row, popupMenu.getMenu());
                popupMenu.getMenu().findItem(R.id.action_preview).setVisible(false);
                popupMenu.getMenu().findItem(R.id.action_preview_audio).setVisible(false);
                popupMenu.getMenu().findItem(R.id.action_download).setVisible(false);
                popupMenu.getMenu().findItem(R.id.action_delete).setVisible(false);
                popupMenu.getMenu().findItem(R.id.action_copy_link).setVisible(false);
                popupMenu.getMenu().findItem(R.id.action_share_link).setVisible(false);
                popupMenu.getMenu().findItem(R.id.action_show_link).setVisible(false);
                MenuItem findItem = popupMenu.getMenu().findItem(R.id.action_stream);
                MenuItem findItem2 = popupMenu.getMenu().findItem(R.id.action_stream_audio);
                findItem.setVisible(true);
                findItem2.setVisible(true);
                findItem.setTitle(TextUtils.concat(GrabberActivity.this.getString(R.string.action_stream), " ", GrabberActivity.this.getString(R.string.video)));
                findItem2.setTitle(TextUtils.concat(GrabberActivity.this.getString(R.string.action_stream), " ", GrabberActivity.this.getString(R.string.audio)));
                popupMenu.setOnMenuItemClickListener(new es0(this, remoteFile, 0));
                popupMenu.show();
            }
        }

        public LinkAdapter(List<RemoteFile> list, boolean z) {
            int color;
            this.disableColor = 0;
            this.values = list;
            this.fullFileName = z;
            if (d43.m4567(GrabberActivity.this).m7923()) {
                color = d43.m4259(d43.m4567(GrabberActivity.this).m7877(null), d43.m4567(GrabberActivity.this).m7838(null), d43.m4567(GrabberActivity.this).f11018);
            } else {
                color = ContextCompat.getColor(GrabberActivity.this, R.color.cccccc);
            }
            this.disableColor = color;
        }

        public int getSelectedItemCount() {
            int i2 = 0;
            for (int i3 = 1; i3 < getItemCount(); i3++) {
                if (getItem(i3).isSelected()) {
                    i2++;
                }
            }
            return i2;
        }

        private long getSelectedItemSize() {
            long j = 0;
            for (int i2 = 1; i2 < getItemCount(); i2++) {
                RemoteFile item = getItem(i2);
                if (item.isSelected()) {
                    j = item.getLengthOrApproxLength() + j;
                }
            }
            return j;
        }

        public void add(RemoteFile remoteFile) {
            MyAppCompatActivity.setVisibility(GrabberActivity.this.noRecords, 8);
            this.values.add(remoteFile);
            this.totalFileSize = remoteFile.getLengthOrApproxLength() + this.totalFileSize;
            if (remoteFile.isM3u8() || remoteFile.getLength() <= 0) {
                this.approxSize = true;
            }
            setSelectedCount();
            notifyItemInserted(this.values.size() - 1);
        }

        public void addAll(Collection<RemoteFile> collection) {
            int itemCount = getItemCount();
            this.values.addAll(collection);
            for (RemoteFile remoteFile : collection) {
                this.totalFileSize = remoteFile.getLengthOrApproxLength() + this.totalFileSize;
                if (remoteFile.isM3u8() || remoteFile.getLength() <= 0) {
                    this.approxSize = true;
                }
            }
            setSelectedCount();
            notifyItemRangeInserted(itemCount, collection.size());
        }

        public int getExistingIndex(RemoteFile remoteFile) {
            for (int i2 = 1; i2 < this.values.size(); i2++) {
                if (d43.m4273(this.values.get(i2).getUrl(false), remoteFile.getUrl(false))) {
                    return i2;
                }
            }
            return -1;
        }

        public abstract View getHeaderView(LayoutInflater layoutInflater, ViewGroup viewGroup);

        public RemoteFile getItem(int i2) {
            return this.values.get(i2);
        }

        @Override // androidx.recyclerview.widget.m
        public int getItemCount() {
            return this.values.size();
        }

        public int getItemCountReal() {
            return this.values.size() - 1;
        }

        @Override // androidx.recyclerview.widget.m
        public int getItemViewType(int i2) {
            if (i2 == 0) {
                return 1;
            }
            if (this.fullFileName) {
                return 2;
            }
            return super.getItemViewType(i2);
        }

        public List<RemoteFile> getRealValues() {
            List<RemoteFile> list = this.values;
            return list.subList(1, list.size());
        }

        public List<RemoteFile> getSelectedItems() {
            ArrayList arrayList = new ArrayList();
            for (int itemCount = getItemCount() - 1; itemCount > 0; itemCount--) {
                if (getItem(itemCount).isSelected()) {
                    arrayList.add(getItem(itemCount));
                }
            }
            return arrayList;
        }

        public boolean hasLinksForExport(boolean z) {
            if (!z) {
                for (int itemCount = getItemCount() - 1; itemCount > 0; itemCount--) {
                    if (!getItem(itemCount).isSelected()) {
                    }
                }
                return false;
            }
            if (getItemCountReal() <= 0) {
                return false;
            }
            return true;
        }

        @Override // androidx.recyclerview.widget.m
        public void onBindViewHolder(androidx.recyclerview.widget.y yVar, int i2) {
            CharSequence concat;
            if (yVar instanceof ViewHolder) {
                ViewHolder viewHolder = (ViewHolder) yVar;
                RemoteFile remoteFile = this.values.get(i2);
                viewHolder.name.setText(remoteFile.getFileName());
                viewHolder.icon.setImageDrawable(GrabberActivity.this.getResources().getDrawable(rz0.m9005(remoteFile.getFileType(), GrabberActivity.this.isDarkTheme(), false, false)));
                if (remoteFile.getType() == RemoteFile.Type.SUBTITLE) {
                    MyAppCompatActivity.setVisibility(viewHolder.no_audio, 8);
                } else {
                    if (remoteFile.isHasNoAudio()) {
                        MyAppCompatActivity.setText(viewHolder.no_audio, remoteFile.isM3u8() ? R.string.no_audio : R.string.no_audio_use_preview);
                    } else {
                        boolean isHasSplitAudioVideo = remoteFile.isHasSplitAudioVideo();
                        TextView textView = viewHolder.no_audio;
                        if (isHasSplitAudioVideo) {
                            MyAppCompatActivity.setText(textView, R.string.experimental);
                        } else {
                            MyAppCompatActivity.setVisibility(textView, 8);
                        }
                    }
                    MyAppCompatActivity.setVisibility(viewHolder.no_audio, 0);
                }
                int partCount = remoteFile.getPartCount();
                if (remoteFile.getLength() <= 0) {
                    long approxLengthFromThreadInfo = remoteFile.getApproxLengthFromThreadInfo();
                    TextView textView2 = viewHolder.size;
                    if (approxLengthFromThreadInfo > 0) {
                        concat = TextUtils.concat("~", d43.m4673(approxLengthFromThreadInfo, null, 1, false, false), "\n", GrabberActivity.this.getString(R.string.n_parts, Integer.valueOf(partCount)));
                    } else {
                        GrabberActivity grabberActivity = GrabberActivity.this;
                        concat = partCount > 0 ? TextUtils.concat(grabberActivity.getString(R.string.unknown), "\n", GrabberActivity.this.getString(R.string.n_parts, Integer.valueOf(partCount))) : grabberActivity.getString(R.string.unknown);
                    }
                    textView2.setText(concat);
                } else {
                    viewHolder.size.setText(partCount > 0 ? TextUtils.concat("~", d43.m4673(remoteFile.getLength(), null, 1, false, false), "\n", GrabberActivity.this.getString(R.string.n_parts, Integer.valueOf(partCount))) : d43.m4673(remoteFile.getLength(), null, 1, false, false));
                }
                viewHolder.select.setChecked(remoteFile.isSelected());
                viewHolder.link.setText(remoteFile.getUrl(true));
                if (remoteFile.getType() == RemoteFile.Type.VIDEO || remoteFile.getType() == RemoteFile.Type.AUDIO || remoteFile.getType() == RemoteFile.Type.IMAGE) {
                    viewHolder.preview.m3236(true, this.disableColor);
                    viewHolder.preview.setClickable(true);
                    viewHolder.preview.setFocusable(true);
                } else {
                    viewHolder.preview.m3236(false, this.disableColor);
                    viewHolder.preview.setClickable(false);
                    viewHolder.preview.setFocusable(false);
                }
            }
        }

        @Override // androidx.recyclerview.widget.m
        public androidx.recyclerview.widget.y onCreateViewHolder(ViewGroup viewGroup, int i2) {
            LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
            return i2 == 1 ? new HeaderHolder(getHeaderView(from, viewGroup)) : i2 == 2 ? new FullNameViewHolder(from.inflate(R.layout.grabber_link_row_full_name, viewGroup, false)) : new ViewHolder(from.inflate(R.layout.grabber_link_row, viewGroup, false));
        }

        public void replace(Collection<RemoteFile> collection) {
            RemoteFile remove = this.values.remove(0);
            this.values.clear();
            this.values.add(remove);
            this.totalFileSize = 0L;
            this.approxSize = false;
            if (collection != null) {
                this.values.addAll(collection);
                for (RemoteFile remoteFile : collection) {
                    this.totalFileSize = remoteFile.getLengthOrApproxLength() + this.totalFileSize;
                    if (remoteFile.isM3u8() || remoteFile.getLength() <= 0) {
                        this.approxSize = true;
                    }
                }
            }
            setSelectedCount();
            MyAppCompatActivity.setVisibility(GrabberActivity.this.noRecords, getItemCountReal() != 0 ? 8 : 0);
            notifyDataSetChanged();
        }

        public void selectAll(boolean z) {
            for (int i2 = 1; i2 < getItemCount(); i2++) {
                getItem(i2).setSelected(z);
            }
            setSelectedCount();
            MyAppCompatActivity.setVisibility(GrabberActivity.this.noRecords, getItemCountReal() == 0 ? 0 : 8);
            notifyDataSetChanged();
        }

        public void setFullFileName(boolean z) {
            if (this.fullFileName != z) {
                this.fullFileName = z;
                notifyDataSetChanged();
            }
        }

        public void setSelectedCount() {
            ETextView eTextView;
            CharSequence concat;
            if (GrabberActivity.this.total_selected != null) {
                GrabberActivity.this.total_selected.setText(GrabberActivity.this.getString(R.string.total_selected, Integer.valueOf(getSelectedItemCount()), Integer.valueOf(getItemCountReal())));
            }
            if (GrabberActivity.this.total_size != null) {
                boolean z = this.approxSize;
                GrabberActivity grabberActivity = GrabberActivity.this;
                if (z) {
                    eTextView = grabberActivity.total_size;
                    concat = TextUtils.concat(GrabberActivity.this.getString(R.string.total_size), "(", GrabberActivity.this.getString(R.string.approx), "): ", d43.m4674(getSelectedItemSize(), false), "/", d43.m4674(this.totalFileSize, false));
                } else {
                    eTextView = grabberActivity.total_size;
                    concat = TextUtils.concat(GrabberActivity.this.getString(R.string.total_size), ": ", d43.m4674(getSelectedItemSize(), false), "/", d43.m4674(this.totalFileSize, false));
                }
                eTextView.setText(concat);
            }
        }

        public void sortList() {
            List<RemoteFile> subList;
            Comparator t91Var;
            if (this.values.size() > 1) {
                u91 u91Var = GrabberActivity.this.sortId;
                u91 u91Var2 = u91.DEFAULT;
                List<RemoteFile> list = this.values;
                try {
                    if (u91Var == u91Var2) {
                        subList = list.subList(1, list.size());
                        t91Var = new i6(5);
                    } else {
                        subList = list.subList(1, list.size());
                        t91Var = new t91(GrabberActivity.this.sortId);
                    }
                    Collections.sort(subList, t91Var);
                } catch (Throwable unused) {
                }
            }
            MyAppCompatActivity.setVisibility(GrabberActivity.this.noRecords, getItemCountReal() == 0 ? 0 : 8);
            notifyDataSetChanged();
        }

        public void update(int i2, RemoteFile remoteFile) {
            RemoteFile remoteFile2 = this.values.get(i2);
            this.values.set(i2, remoteFile);
            this.totalFileSize = (remoteFile.getLengthOrApproxLength() - remoteFile2.getLengthOrApproxLength()) + this.totalFileSize;
            if (remoteFile.isM3u8() || remoteFile.getLength() <= 0) {
                this.approxSize = true;
            }
            setSelectedCount();
            notifyItemChanged(i2);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public final class ProviderRequest implements Runnable {
        final int id;
        final int requestId;
        final String sourceUrl;
        final va3 type;
        final AtomicReference<xm> call = new AtomicReference<>();
        final AtomicBoolean stopped = new AtomicBoolean();

        public ProviderRequest(int i2, int i3, String str, va3 va3Var) {
            this.id = i2;
            this.requestId = i3;
            this.sourceUrl = str;
            this.type = va3Var;
        }

        private void finish() {
            GrabberActivity.this.providerRequests.remove(Integer.valueOf(this.id), this);
            GrabberActivity.this.responseCount.incrementAndGet();
            GrabberActivity.this.updateProgress();
            GrabberActivity.this.finishGrabIfIdle();
        }

        public void lambda$run$0(Exception exc, List list) {
            int i2;
            if (GrabberActivity.this.providerRequests.get(Integer.valueOf(this.id)) != this || this.stopped.get() || GrabberActivity.this.destroyed()) {
                return;
            }
            if (exc == null && list != null) {
                lambda$publishFiles$1(list, 0);
                return;
            }
            GrabberActivity.this.mCapturedUrl.removeResource(this.sourceUrl);
            if (GrabberActivity.this.useProxy && (exc instanceof q80) && ((i2 = ((q80) exc).f12082) == 124 || i2 == 125 || i2 == 126)) {
                GrabberActivity.this.proxyError = exc.getMessage();
            }
            finish();
        }

        /* renamed from: publishFiles */
        public void lambda$publishFiles$1(final List<ck1> list, int i2) {
            if (GrabberActivity.this.providerRequests.get(Integer.valueOf(this.id)) != this || this.stopped.get() || GrabberActivity.this.destroyed()) {
                return;
            }
            final int min = Math.min(i2 + 32, list.size());
            while (i2 < min) {
                GrabberActivity.this.addProviderFile(list.get(i2), this.requestId, this.sourceUrl);
                i2++;
            }
            if (min < list.size()) {
                GrabberActivity.this.mMainHandler.post(new Runnable() { // from class: acr.browser.lightning.activity.d0
                    @Override // java.lang.Runnable
                    public final void run() {
                        GrabberActivity.ProviderRequest.this.lambda$publishFiles$1(list, min);
                    }
                });
            } else {
                finish();
            }
        }

        public void cancel() {
            this.stopped.set(true);
            d43.m4364(this.call);
        }

        @Override // java.lang.Runnable
        public void run() {
            Exception exc;
            List list;
            w52 m4707;
            if (this.stopped.get()) {
                return;
            }
            List list2 = Collections.EMPTY_LIST;
            try {
                va3 va3Var = this.type;
                if (va3Var == va3.GOOGLE_DRIVE_FILE) {
                    va3Var = d43.m4301(GrabberActivity.this.getApplicationContext(), this.sourceUrl, GrabberActivity.this.useProxy, this.call);
                }
                w52 w52Var = null;
                exc = null;
                if (va3Var == va3.GOOGLE_DRIVE_FOLDER) {
                    list = d43.m4530(GrabberActivity.this.getApplicationContext(), this.sourceUrl, GrabberActivity.this.useProxy, this.call);
                } else {
                    va3 va3Var2 = this.type;
                    if (va3Var2 == va3.MEGA_FOLDER) {
                        list = d43.m4571(GrabberActivity.this.getApplicationContext(), this.sourceUrl, GrabberActivity.this.useProxy, this.call);
                    } else if (va3Var2 == va3.MEGA_FILE) {
                        ck1 m4579 = d43.m4579(GrabberActivity.this.getApplicationContext(), this.sourceUrl, GrabberActivity.this.useProxy, this.call);
                        if (m4579 == null) {
                            throw new IOException("No Mega file metadata");
                        }
                        m4579.f3768 = m4579.f3767;
                        list = Collections.singletonList(m4579);
                    } else {
                        try {
                            m4707 = d43.m4707(false, null, new StringBuilder(), new StringBuilder(), new StringBuilder(), GrabberActivity.this.useProxy, GrabberActivity.this.mUserAgent, this.call, this.sourceUrl);
                        } catch (Throwable th) {
                            th = th;
                        }
                        try {
                            if (m4707 == null) {
                                throw new IOException("No Google Drive file response");
                            }
                            if (!m4707.mo8329()) {
                                m4707.mo8318(GrabberActivity.this.getApplicationContext());
                                throw null;
                            }
                            long m4484 = d43.m4484(m4707, m4707.mo8313() == 206);
                            String m4471 = d43.m4471(m4707.mo8325(), m4707, m4484, 0);
                            if (m4471.contains("text/html")) {
                                throw new IOException("Google Drive returned a page instead of a file");
                            }
                            String m4536 = d43.m4536(m4707.mo8325(), m4707.header("Content-Disposition"), m4471, null);
                            String str = this.sourceUrl;
                            ck1 ck1Var = new ck1();
                            ck1Var.f3768 = str;
                            ck1Var.f3767 = str;
                            ck1Var.f3769 = null;
                            ck1Var.f3762 = m4536;
                            ck1Var.f3760 = m4484;
                            List singletonList = Collections.singletonList(ck1Var);
                            d43.m4387(m4707);
                            list = singletonList;
                        } catch (Throwable th2) {
                            th = th2;
                            w52Var = m4707;
                            d43.m4387(w52Var);
                            throw th;
                        }
                    }
                }
                d43.m4364(this.call);
            } catch (Exception e) {
                d43.m4364(this.call);
                exc = e;
                list = list2;
            } catch (Throwable th3) {
                d43.m4364(this.call);
                throw th3;
            }
            GrabberActivity.this.mMainHandler.post(new v(this, exc, list, 2));
        }
    }

    public void addProviderFile(ck1 ck1Var, int i2, String str) {
        if (ck1Var == null || ck1Var.f3763 || TextUtils.isEmpty(ck1Var.f3768)) {
            return;
        }
        String m4354 = d43.m4354(ck1Var.f3762);
        String m4429 = d43.m4429(d43.m4572(getApplicationContext(), Uri.parse(ck1Var.f3768), m4354, 0), "application/octet-stream");
        int m4533 = d43.m4533(m4354, m4429);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        RemoteFile addDownloadLink2 = this.mCapturedUrl.addDownloadLink2(ck1Var.f3768, null, this.mUserAgent, m4354, null, m4429, ck1Var.m4010(false), false, d43.m4429(ck1Var.f3767, ck1Var.f3768), str, null, false, null, false, false, -1, 0, 0, false, null, false, false, 0.0d, 0L, 0L, false, atomicBoolean, false, false, false, null, null, null, null, false, ck1Var.f3768, null, false);
        if (addDownloadLink2 != null) {
            addDownloadLink2.setFileType(m4533);
            addDownloadLink2.setExtension(d43.m4542(m4354, true));
            addDownloadLink2.setRequestId(i2);
            if (isValidContentType(m4533, addDownloadLink2.getExtension()) && isFilterOk(ck1Var.m4010(false), 0.0d)) {
                int existingIndex = atomicBoolean.get() ? this.adapter.getExistingIndex(addDownloadLink2) : -1;
                LinkAdapter linkAdapter = this.adapter;
                if (existingIndex != -1) {
                    linkAdapter.update(existingIndex, addDownloadLink2);
                } else {
                    linkAdapter.add(addDownloadLink2);
                }
            }
        }
    }

    private void cancelAllRequests() {
        synchronized (this.requestLock) {
            GrabberTask grabberTask = this.grabberTask;
            if (grabberTask != null) {
                d43.m4364(grabberTask.callAtomicReference);
            }
            Iterator<ProviderRequest> it = this.providerRequests.values().iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
            this.providerRequests.clear();
            try {
                Iterator<pu> it2 = this.mQueue.values().iterator();
                while (it2.hasNext()) {
                    try {
                        it2.next().m8258();
                    } catch (Throwable unused) {
                    }
                }
                this.mQueue.clear();
            } catch (Throwable unused2) {
            }
        }
    }

    public void finishGrabIfIdle() {
        this.mMainHandler.post(new zr0(this, 2));
    }

    private ExecutorService getExecutorService() {
        return getExecutorService(0);
    }

    private synchronized ExecutorService getExecutorService(int i2) {
        ExecutorService executorService = this.mExecutorService;
        if (executorService == null || executorService.isShutdown() || this.mExecutorService.isTerminated() || i2 > 0) {
            try {
                ExecutorService executorService2 = this.mExecutorService;
                if (executorService2 != null) {
                    executorService2.shutdownNow();
                }
            } catch (Throwable unused) {
            }
            this.mExecutorService = i2 > 0 ? Executors.newFixedThreadPool(i2) : Executors.newFixedThreadPool(20);
        }
        return this.mExecutorService;
    }

    public static va3 getProviderLinkType(String str) {
        ur0 m9531 = ur0.m9531(str);
        if (m9531 != null) {
            return m9531.f14828;
        }
        ok1 m7673 = ok1.m7673(str);
        return (m7673 == null || !m7673.m7676()) ? va3.NONE : m7673.f10767;
    }

    private u91 getSortIdFromMenuId(int i2) {
        switch (i2) {
            case R.id.detected_asc /* 2131362470 */:
                return u91.DETECTED_ASC;
            case R.id.detected_desc /* 2131362471 */:
                return u91.DETECTED_DESC;
            case R.id.file_type /* 2131362658 */:
                return u91.FILE_TYPE;
            case R.id.name_asc /* 2131363026 */:
                return u91.NAME_ASC;
            case R.id.name_desc /* 2131363027 */:
                return u91.NAME_DESC;
            case R.id.size_asc /* 2131363371 */:
                return u91.SIZE_ASC;
            default:
                return u91.SIZE_DESC;
        }
    }

    private int getSortMenuIdFromId(int i2) {
        u91 m9462 = u91.m9462(Integer.valueOf(i2));
        if (m9462 == u91.DETECTED_ASC) {
            return R.id.detected_asc;
        }
        if (m9462 == u91.DETECTED_DESC) {
            return R.id.detected_desc;
        }
        if (m9462 != u91.SIZE_DESC) {
            if (m9462 == u91.SIZE_ASC) {
                return R.id.size_asc;
            }
            if (m9462 == u91.NAME_DESC) {
                return R.id.name_desc;
            }
            if (m9462 == u91.NAME_ASC) {
                return R.id.name_asc;
            }
            if (m9462 == u91.FILE_TYPE) {
                return R.id.file_type;
            }
        }
        return R.id.size_desc;
    }

    private wx2 getUrlLevelBasedOnLevel(wx2 wx2Var, String str, int i2) {
        Iterator it = wx2Var.f15934.iterator();
        while (it.hasNext()) {
            wx2 wx2Var2 = (wx2) it.next();
            if (wx2Var2.f15936 == i2 && d43.m4273(str, wx2Var2.f15938)) {
                return wx2Var2;
            }
            wx2 urlLevelBasedOnLevel = getUrlLevelBasedOnLevel(wx2Var2, str, i2);
            if (urlLevelBasedOnLevel != null) {
                return urlLevelBasedOnLevel;
            }
        }
        return null;
    }

    private boolean hasPendingRequests() {
        GrabberTask grabberTask;
        return (this.mQueue.isEmpty() && this.providerRequests.isEmpty() && this.normalCallbacks.get() == 0 && ((grabberTask = this.grabberTask) == null || !grabberTask.discovering || this.grabberTask.isCancelled())) ? false : true;
    }

    private boolean isFilterOk(long j, double d) {
        GrabberFilterInfo grabberFilterInfo = this.grabberFilterInfo;
        if (grabberFilterInfo != null) {
            return d43.m4287(grabberFilterInfo.getMinTime(), this.grabberFilterInfo.getMinTimeUnit(), this.grabberFilterInfo.getMaxTime(), this.grabberFilterInfo.getMaxTimeUnit(), d) && d43.m4399(this.grabberFilterInfo.getMinSize(), this.grabberFilterInfo.getMinSizeUnit(), this.grabberFilterInfo.getMaxSize(), this.grabberFilterInfo.getMaxSizeUnit(), j);
        }
        return true;
    }

    public static boolean isOpen() {
        return open;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0035, code lost:
    
        if (r3 == 1) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0040, code lost:
    
        if (r3 == 2) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x004b, code lost:
    
        if (r3 == 3) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0056, code lost:
    
        if (r3 == 4) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0062, code lost:
    
        if (r3 == 9) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x006d, code lost:
    
        if (r3 == 5) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0078, code lost:
    
        if (r3 == 6) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x008a, code lost:
    
        if (r3 == 8) goto L103;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x008c -> B:9:0x008d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean isValidContentType(int i2, String str) {
        boolean z;
        try {
            z = true;
        } catch (Throwable unused) {
        }
        if (this.cbCustom.isChecked()) {
            if (!TextUtils.isEmpty(str) && this.customTypes.contains(str)) {
            }
            z = false;
        } else if (!this.cbAll.isChecked()) {
            if (this.cbCompressed.isChecked()) {
            }
            if (this.cbDocument.isChecked()) {
            }
            if (this.cbAudio.isChecked()) {
            }
            if (this.cbVideo.isChecked()) {
            }
            if (this.cbSubtitle.isChecked()) {
            }
            if (this.cbImage.isChecked()) {
            }
            if (this.cbProgram.isChecked()) {
            }
            if (d43.f4106.get()) {
                if (this.cbTorrent.isChecked()) {
                }
            }
            z = false;
        } else if (i2 == 8 && !d43.f4106.get()) {
            z = false;
        }
        return z;
    }

    public void lambda$finishGrabIfIdle$11() {
        if (destroyed() || hasPendingRequests()) {
            return;
        }
        this.btnGrab.setFlipped(false);
        this.btnGrab.setText(R.string.grab);
        if (!refreshList()) {
            this.adapter.sortList();
        }
        MyAppCompatActivity.setVisibility(this.loading, 4);
        MyAppCompatActivity.setVisibility(this.progress_text, 8);
        toggleOptions(this.cbAll.isChecked(), this.cbCustom.isChecked(), false);
        if (this.useProxy && this.mCapturedUrl.getDownloadLinkCount() == 0 && !TextUtils.isEmpty(this.proxyError)) {
            d43.m4315(this, this.proxyError, 1);
            this.proxyError = null;
        }
    }

    public static /* synthetic */ Thread lambda$new$0(Runnable runnable) {
        return new Thread(runnable, "Grabber-Drive");
    }

    public static /* synthetic */ Thread lambda$new$1(Runnable runnable) {
        return new Thread(runnable, "Grabber-Mega");
    }

    public /* synthetic */ void lambda$onBackPressed$40(mi1 mi1Var, m30 m30Var) {
        super.onBackPressed();
    }

    public boolean lambda$onBackPressed$41(DialogInterface dialogInterface) {
        if (this.btnGrab.f2285.get()) {
            return false;
        }
        super.onBackPressed();
        dialogInterface.dismiss();
        return true;
    }

    public void lambda$onCreate$10(View view) {
        List<RemoteFile> selectedItems = this.adapter.getSelectedItems();
        if (selectedItems.size() == 0) {
            d43.m4315(this, getString(R.string.no_link_selected), 1);
        } else {
            showDialog(true, selectedItems);
        }
    }

    public /* synthetic */ void lambda$onCreate$2(View view) {
        try {
            finish();
        } catch (Exception unused) {
        }
    }

    public static /* synthetic */ boolean lambda$onCreate$3(mi1 mi1Var, Integer[] numArr, CharSequence[] charSequenceArr) {
        return true;
    }

    public void lambda$onCreate$5(mi1 mi1Var, m30 m30Var) {
        Integer[] m7287 = mi1Var.m7287();
        if (m7287 == null || m7287.length <= 0) {
            he0.m5797(R.string.select_an_option, mi1Var.f9645).show();
            return;
        }
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, m7287);
        int i2 = -1;
        boolean z = false;
        for (Map.Entry<Integer, wx2> entry : this.capturedUrlList.entrySet()) {
            i2++;
            boolean contains = arrayList.contains(Integer.valueOf(i2));
            if (contains != entry.getValue().f15933) {
                z = true;
            }
            entry.getValue().f15933 = contains;
        }
        if (z) {
            refreshList();
        }
        mi1Var.dismiss();
    }

    public void lambda$onCreate$6(View view) {
        ei1 content;
        if (this.capturedUrlList.size() <= 1) {
            content = new ei1(this).title(R.string.page_url).canceledOnTouchOutside(false).positiveText(R.string.close).content(this.url.getText());
        } else {
            if (this.btnGrab.f2285.get()) {
                d43.m4315(this, getString(R.string.grabber_already_running_cancel_or_finish), 1);
                return;
            }
            ArrayList arrayList = new ArrayList(this.capturedUrlList.size());
            CharSequence[] charSequenceArr = new CharSequence[this.capturedUrlList.size()];
            int i2 = -1;
            for (Map.Entry<Integer, wx2> entry : this.capturedUrlList.entrySet()) {
                i2++;
                charSequenceArr[i2] = entry.getValue().f15938;
                if (entry.getValue().f15933) {
                    arrayList.add(Integer.valueOf(i2));
                }
            }
            content = new ei1(this).title(R.string.page_urls).autoDismiss(false).canceledOnTouchOutside(false).positiveText(R.string.action_ok).negativeText(R.string.action_cancel).items(charSequenceArr).itemsCallbackMultiChoice((Integer[]) arrayList.toArray(new Integer[0]), new vk0(17)).onNegative(new vk0(18)).onPositive(new as0(this, 6));
        }
        content.show();
    }

    public void lambda$onCreate$7(mi1 mi1Var, m30 m30Var) {
        if (this.btnGrab.f2285.get()) {
            this.canceled.set(true);
            GrabberTask grabberTask = this.grabberTask;
            if (grabberTask != null) {
                grabberTask.cancel();
            }
            cancelAllRequests();
            this.mCapturedUrl.removeResources();
            this.btnGrab.setFlipped(false);
            this.btnGrab.setText(R.string.grab);
            if (!refreshList()) {
                this.adapter.sortList();
            }
            MyAppCompatActivity.setVisibility(this.loading, 4);
            MyAppCompatActivity.setVisibility(this.progress_text, 8);
            toggleOptions(this.cbAll.isChecked(), this.cbCustom.isChecked(), false);
        }
    }

    public void lambda$onCreate$8(View view) {
        if (this.btnGrab.f2285.get()) {
            new ei1(this).title(R.string.confirm).canceledOnTouchOutside(false).content(R.string.q_cancel_current_task).positiveText(R.string.action_yes).negativeText(R.string.action_no).onPositive(new as0(this, 7)).show();
            return;
        }
        if (this.cbVideo != null) {
            if ((this.cbCustom.isChecked() || !(this.cbVideo.isChecked() || this.cbSubtitle.isChecked() || this.cbAudio.isChecked() || this.cbImage.isChecked() || this.cbDocument.isChecked() || this.cbCompressed.isChecked() || this.cbProgram.isChecked() || this.cbTorrent.isChecked() || this.cbAll.isChecked())) && (!this.cbCustom.isChecked() || this.customTypes.isEmpty())) {
                d43.m4315(this, getString(R.string.no_option_selected), 1);
                return;
            }
            this.canceled.set(false);
            GrabberTask grabberTask = new GrabberTask(this);
            this.grabberTask = grabberTask;
            grabberTask.execute();
        }
    }

    public void lambda$onCreate$9(View view) {
        List<RemoteFile> selectedItems = this.adapter.getSelectedItems();
        if (selectedItems.size() == 0) {
            d43.m4315(this, getString(R.string.no_link_selected), 1);
        } else {
            showDialog(false, selectedItems);
        }
    }

    public /* synthetic */ void lambda$onOptionsItemSelected$32(EditText editText, EditText editText2, MaterialBetterSpinner materialBetterSpinner, MaterialBetterSpinner materialBetterSpinner2, EditText editText3, EditText editText4, MaterialBetterSpinner materialBetterSpinner3, MaterialBetterSpinner materialBetterSpinner4, mi1 mi1Var, m30 m30Var) {
        if (this.grabberFilterInfo == null) {
            this.grabberFilterInfo = new GrabberFilterInfo();
        }
        this.dirty.set(true);
        this.grabberFilterInfo.setMinSize(d43.m4497(editText.getText()));
        this.grabberFilterInfo.setMaxSize(d43.m4497(editText2.getText()));
        this.grabberFilterInfo.setMinSizeUnit(materialBetterSpinner.getText().toString());
        this.grabberFilterInfo.setMaxSizeUnit(materialBetterSpinner2.getText().toString());
        this.grabberFilterInfo.setMinTime(d43.m4497(editText3.getText()));
        this.grabberFilterInfo.setMaxTime(d43.m4497(editText4.getText()));
        this.grabberFilterInfo.setMinTimeUnit(materialBetterSpinner3.getText().toString());
        this.grabberFilterInfo.setMaxTimeUnit(materialBetterSpinner4.getText().toString());
        refreshList();
    }

    public static /* synthetic */ void lambda$onOptionsItemSelected$33(mi1 mi1Var, CharSequence charSequence) {
    }

    public void lambda$onOptionsItemSelected$35(mi1 mi1Var, m30 m30Var) {
        try {
            int m4499 = d43.m4499(0, mi1Var.f9660.getText());
            if (m4499 <= 0) {
                throw new Exception(getString(R.string.please_enter_valid_x, getString(R.string.number).toLowerCase(getResources().getConfiguration().locale)));
            }
            if (m4499 != d43.m4567(getApplicationContext()).f11255) {
                ox0 m4567 = d43.m4567(getApplicationContext());
                m4567.f11255 = m4499;
                d43.m4566(d43.f4112).m7594(m4567.f11255, "gb_num_thread");
                getExecutorService(m4499);
            }
            mi1Var.dismiss();
        } catch (Throwable th) {
            d43.m4315(this, th.getMessage(), 1);
        }
    }

    public static /* synthetic */ boolean lambda$onOptionsItemSelected$36(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        return true;
    }

    public void lambda$onOptionsItemSelected$38(mi1 mi1Var, m30 m30Var) {
        int i2;
        String string;
        if (mi1Var.m7286() == 0) {
            StringBuilder sb = new StringBuilder();
            Iterator<wx2> it = this.capturedUrlList.values().iterator();
            int i3 = 0;
            while (it.hasNext()) {
                String str = it.next().f15938;
                if (!TextUtils.isEmpty(str)) {
                    if (sb.length() > 0) {
                        sb.append("\n");
                    }
                    sb.append(str);
                    i3++;
                }
            }
            if (i3 > 0) {
                if (d43.m4371(this, sb, false)) {
                    string = getString(R.string.x_links_copied, Integer.valueOf(i3));
                    d43.m4244(this, string, 1);
                }
                i2 = R.string.unable_to_copy_text;
                d43.m4315(this, getString(i2), 1);
            }
            i2 = R.string.no_link_found;
            d43.m4315(this, getString(i2), 1);
        } else if (mi1Var.m7286() == 3) {
            StringBuilder sb2 = new StringBuilder();
            int i4 = 0;
            for (String str2 : this.mCapturedUrl.getProcessedLinksForGrabber()) {
                if (!TextUtils.isEmpty(str2)) {
                    if (sb2.length() > 0) {
                        sb2.append("\n");
                    }
                    sb2.append(str2);
                    i4++;
                }
            }
            if (i4 > 0) {
                if (d43.m4371(this, sb2, false)) {
                    string = getString(R.string.x_links_copied, Integer.valueOf(i4));
                    d43.m4244(this, string, 1);
                }
                i2 = R.string.unable_to_copy_text;
                d43.m4315(this, getString(i2), 1);
            }
            i2 = R.string.no_link_found;
            d43.m4315(this, getString(i2), 1);
        } else {
            boolean z = mi1Var.m7286() != 2;
            if (this.adapter.hasLinksForExport(z)) {
                LinkAdapter linkAdapter = this.adapter;
                List<RemoteFile> realValues = z ? linkAdapter.getRealValues() : linkAdapter.getSelectedItems();
                StringBuilder sb3 = new StringBuilder();
                Iterator<RemoteFile> it2 = realValues.iterator();
                int i5 = 0;
                while (it2.hasNext()) {
                    String url = it2.next().getUrl(false);
                    if (!TextUtils.isEmpty(url)) {
                        if (sb3.length() > 0) {
                            sb3.append("\n");
                        }
                        sb3.append(url);
                        i5++;
                    }
                }
                if (i5 > 0) {
                    if (d43.m4371(this, sb3, false)) {
                        string = getString(R.string.x_download_links_copied, Integer.valueOf(i5));
                        d43.m4244(this, string, 1);
                    }
                    i2 = R.string.unable_to_copy_text;
                    d43.m4315(this, getString(i2), 1);
                }
            }
            i2 = R.string.no_download_link_export;
            d43.m4315(this, getString(i2), 1);
        }
        mi1Var.dismiss();
    }

    public void lambda$onOptionsItemSelected$39(mi1 mi1Var, m30 m30Var) {
        int i2;
        Intent intent;
        if (mi1Var.m7286() == 0) {
            if (this.capturedUrlList.size() > 0) {
                intent = new Intent(this, (Class<?>) FolderPicker.class);
                startActivityForResult(intent.putExtra("type", 140).putExtra("extra_data", String.valueOf(mi1Var.m7286())), 144);
            }
            i2 = R.string.no_link_found;
            d43.m4315(this, getString(i2), 1);
        } else {
            if (mi1Var.m7286() == 3) {
                if (this.mCapturedUrl.getProcessedLinkCountForGrabber() > 0) {
                    intent = new Intent(this, (Class<?>) FolderPicker.class);
                }
                i2 = R.string.no_link_found;
                d43.m4315(this, getString(i2), 1);
            } else {
                if (this.adapter.hasLinksForExport(mi1Var.m7286() != 2)) {
                    intent = new Intent(this, (Class<?>) FolderPicker.class);
                } else {
                    i2 = R.string.no_download_link_export;
                    d43.m4315(this, getString(i2), 1);
                }
            }
            startActivityForResult(intent.putExtra("type", 140).putExtra("extra_data", String.valueOf(mi1Var.m7286())), 144);
        }
        mi1Var.dismiss();
    }

    public /* synthetic */ void lambda$onResponse$28(GrabberTask grabberTask, AtomicBoolean atomicBoolean, RemoteFile remoteFile) {
        if (this.canceled.get() || destroyed() || this.grabberTask != grabberTask) {
            return;
        }
        int existingIndex = atomicBoolean.get() ? this.adapter.getExistingIndex(remoteFile) : -1;
        if (!atomicBoolean.get() || existingIndex == -1) {
            this.adapter.add(remoteFile);
        } else {
            this.adapter.update(existingIndex, remoteFile);
        }
    }

    public /* synthetic */ void lambda$onResponse$29(GrabberTask grabberTask, AtomicBoolean atomicBoolean, RemoteFile remoteFile) {
        if (this.canceled.get() || destroyed() || this.grabberTask != grabberTask) {
            return;
        }
        int existingIndex = atomicBoolean.get() ? this.adapter.getExistingIndex(remoteFile) : -1;
        if (!atomicBoolean.get() || existingIndex == -1) {
            this.adapter.add(remoteFile);
        } else {
            this.adapter.update(existingIndex, remoteFile);
        }
    }

    public /* synthetic */ void lambda$onResponse$30() {
        this.normalCallbacks.decrementAndGet();
        finishGrabIfIdle();
    }

    public void lambda$processUrls$31(pu puVar) {
        if (this.mQueue.get(Integer.valueOf(puVar.f11846)) == puVar) {
            puVar.run();
        }
    }

    public void lambda$setupHeaderView$12(CheckBox checkBox, CompoundButton compoundButton, boolean z) {
        if (checkBox.f1740) {
            return;
        }
        if (!this.btnGrab.f2285.get()) {
            this.useProxy = z;
        } else {
            d43.m4315(this, getString(R.string.grabber_already_running_cancel_or_finish), 1);
            checkBox.setCheckedProgrammatically(this.useProxy);
        }
    }

    public /* synthetic */ void lambda$setupHeaderView$14(int i2, CheckBox checkBox, mi1 mi1Var, mi1 mi1Var2, m30 m30Var) {
        this.grabLevel = i2;
        this.grabSubDomainOnly = checkBox.isChecked();
        setGrabberRecursionView();
        this.mCapturedUrl.clear();
        this.adapter.replace(null);
        mi1Var.dismiss();
    }

    public void lambda$setupHeaderView$15(EditText editText, CheckBox checkBox, mi1 mi1Var, m30 m30Var) {
        int i2;
        try {
            int max = Math.max(1, d43.m4499(1, editText.getText()));
            if (max != this.grabLevel || this.grabSubDomainOnly != checkBox.isChecked()) {
                if (this.mCapturedUrl.hasSomething() && ((i2 = this.grabLevel) > 1 || max != i2)) {
                    new ei1(this).title(R.string.confirm).canceledOnTouchOutside(false).content(R.string.q_reset_grabber_state).positiveText(R.string.action_yes).negativeText(R.string.action_no).onPositive(new t30(max, this, checkBox, mi1Var)).show();
                    return;
                } else {
                    this.grabLevel = max;
                    this.grabSubDomainOnly = checkBox.isChecked();
                    setGrabberRecursionView();
                }
            }
            mi1Var.dismiss();
        } catch (Throwable th) {
            d43.m4315(this, th.getMessage(), 1);
        }
    }

    public void lambda$setupHeaderView$16(View view) {
        if (this.btnGrab.f2285.get()) {
            d43.m4315(this, getString(R.string.grabber_already_running_cancel_or_finish), 1);
            return;
        }
        View inflate = getLayoutInflater().inflate(R.layout.dialog_grabber_level, (ViewGroup) null);
        CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.subdomainsOnly);
        EditText editText = (EditText) inflate.findViewById(R.id.levelCount);
        checkBox.setChecked(this.grabSubDomainOnly);
        editText.setText(String.valueOf(this.grabLevel));
        new ei1(this).title(R.string.grabber_recursion_level).canceledOnTouchOutside(false).autoDismiss(false).customView(inflate, false).negativeText(getString(R.string.action_cancel)).positiveText(getString(R.string.action_ok)).onNegative(new vk0(19)).onPositive(new i.m1(this, editText, checkBox, 22)).show();
    }

    public /* synthetic */ void lambda$setupHeaderView$17(CompoundButton compoundButton, boolean z) {
        this.adapter.selectAll(z);
    }

    public /* synthetic */ void lambda$setupHeaderView$18(CompoundButton compoundButton, boolean z) {
        this.dirty.set(true);
    }

    public static /* synthetic */ void lambda$setupHeaderView$19(mi1 mi1Var, CharSequence charSequence) {
    }

    public void lambda$setupHeaderView$20(mi1 mi1Var, m30 m30Var) {
        this.dirty.set(true);
        Set<String> set = this.customTypes;
        MaterialEditText materialEditText = mi1Var.f9660;
        d43.m4207(materialEditText != null ? vs1.m9734(materialEditText).toLowerCase(Locale.ROOT) : null, set);
        this.custom_files.setText(getBoldString(R.string.custom_file_types_x, d43.m4429(TextUtils.join(", ", this.customTypes), "N/A")));
    }

    public /* synthetic */ void lambda$setupHeaderView$21(View view) {
        new ei1(getActivity2()).canceledOnTouchOutside(false).title(R.string.file_extension).input((CharSequence) getString(R.string.sniffer_extension_note), (CharSequence) TextUtils.join(", ", this.customTypes), true, (hi1) new vk0(12)).inputMatchParent(true).positiveText(R.string.action_ok).negativeText(R.string.action_cancel).onPositive(new as0(this, 0)).show();
    }

    public /* synthetic */ void lambda$setupHeaderView$22(CompoundButton.OnCheckedChangeListener onCheckedChangeListener, CompoundButton compoundButton, boolean z) {
        onCheckedChangeListener.onCheckedChanged(compoundButton, z);
        toggleOptions(z, this.cbCustom.isChecked(), false);
    }

    public /* synthetic */ void lambda$setupHeaderView$23(CompoundButton.OnCheckedChangeListener onCheckedChangeListener, CompoundButton compoundButton, boolean z) {
        onCheckedChangeListener.onCheckedChanged(compoundButton, z);
        toggleOptions(this.cbAll.isChecked(), z, false);
        MyAppCompatActivity.setVisibility(this.custom_files, z ? 0 : 8);
    }

    public /* synthetic */ void lambda$setupHeaderView$24(CompoundButton compoundButton, boolean z) {
        this.adapter.setFullFileName(z);
        this.dirty.set(true);
    }

    public /* synthetic */ void lambda$showDialog$26(MaterialEditText materialEditText, View view) {
        try {
            ArrayList m7400 = t80.m9252().m9257().m7400();
            if (m7400.size() > 0) {
                new ce0(this, view, m7400, ContextCompat.getDrawable(this, isDarkTheme() ? R.drawable.ic_action_close_dark : R.drawable.ic_action_close_light), new AnonymousClass6(materialEditText)).m3956();
            }
        } catch (Throwable unused) {
        }
    }

    public /* synthetic */ void lambda$showDialog$27(MaterialEditText materialEditText, StringBuilder sb, View view) {
        startActivityForResult((d43.m4747(materialEditText.getText()) || !new lx0(materialEditText.getText().toString()).m7005()) ? new Intent(this, (Class<?>) FolderPicker.class).putExtra("type", 140).putExtra("path", sb.toString()) : new Intent(this, (Class<?>) FolderPicker.class).putExtra("type", 140).putExtra("path", materialEditText.getText().toString()), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedWidthMinor);
    }

    public /* synthetic */ void lambda$updateProgress$25() {
        this.progress_text.setText(TextUtils.concat(getString(R.string.progress), ": ", String.valueOf(Math.min(this.responseCount.get(), this.requestCount.get())), " / ", String.valueOf(this.requestCount.get())));
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0264, code lost:
    
        r4 = r3.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x026c, code lost:
    
        if (r4.hasNext() == false) goto L406;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x026e, code lost:
    
        r5 = ((org.jsoup.nodes.Element) r4.next()).absUrl("src");
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0280, code lost:
    
        if (r17.btnGrab.f2285.get() != false) goto L350;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0295, code lost:
    
        r8 = r5.toLowerCase(java.util.Locale.ROOT);
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x029f, code lost:
    
        if (i.d43.m4749(r5) != false) goto L408;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x02a5, code lost:
    
        if (r8.startsWith("javascript:") != false) goto L409;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x02a7, code lost:
    
        r19.m9861(r6, r20, r17.grabLevel, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x02b0, code lost:
    
        if (r8.endsWith("?a=view") == false) goto L410;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x02b2, code lost:
    
        r19.m9861(r6, r20, r17.grabLevel, r5.substring(0, r5.length() - 7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x028a, code lost:
    
        if (r17.btnGrab.f2285.get() != false) goto L434;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0292, code lost:
    
        if (r17.canceled.get() == false) goto L435;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x02c3, code lost:
    
        r3.clear();
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01cd, code lost:
    
        r8 = r4.select("a");
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01d3, code lost:
    
        if (r8 == null) goto L336;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01d9, code lost:
    
        if (r8.size() <= 0) goto L336;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01db, code lost:
    
        r9 = r8.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01e3, code lost:
    
        if (r9.hasNext() == false) goto L399;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01e5, code lost:
    
        r12 = (org.jsoup.nodes.Element) r9.next();
        r14 = r12.absUrl("href");
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01f3, code lost:
    
        if (i.d43.m4749(r14) == false) goto L320;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01f5, code lost:
    
        r12 = r12.attr("href");
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01fd, code lost:
    
        if (android.text.TextUtils.isEmpty(r12) != false) goto L320;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01ff, code lost:
    
        r14 = i.e10.m5035(r21, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0203, code lost:
    
        r12 = i.d43.m4426(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x020f, code lost:
    
        if (r17.btnGrab.f2285.get() != false) goto L327;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0225, code lost:
    
        r14 = r12.toLowerCase(java.util.Locale.ROOT);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x022f, code lost:
    
        if (i.d43.m4749(r12) != false) goto L402;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0235, code lost:
    
        if (r14.startsWith("javascript:") != false) goto L403;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0237, code lost:
    
        r19.m9861(r6, r20, r17.grabLevel, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0240, code lost:
    
        if (r14.endsWith("?a=view") == false) goto L404;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0242, code lost:
    
        r19.m9861(r6, r20, r17.grabLevel, r12.substring(0, r12.length() - 7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0219, code lost:
    
        if (r17.btnGrab.f2285.get() != false) goto L432;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0221, code lost:
    
        if (r17.canceled.get() == false) goto L433;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0253, code lost:
    
        r8.clear();
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0256, code lost:
    
        r3 = r4.select("img");
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x025c, code lost:
    
        if (r3 == null) goto L359;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0262, code lost:
    
        if (r3.size() <= 0) goto L359;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0144 A[Catch: all -> 0x02c6, TryCatch #3 {all -> 0x02c6, blocks: (B:129:0x0132, B:131:0x0138, B:27:0x0144, B:28:0x014e, B:31:0x0156, B:32:0x0166, B:34:0x016c, B:36:0x017c, B:38:0x019e, B:40:0x01aa, B:42:0x01b0, B:44:0x01bb, B:61:0x01cd, B:63:0x01d5, B:65:0x01db, B:66:0x01df, B:68:0x01e5, B:70:0x01f5, B:72:0x01ff, B:73:0x0203, B:75:0x0225, B:77:0x0231, B:79:0x0237, B:81:0x0242, B:95:0x0253, B:96:0x0256, B:98:0x025e, B:100:0x0264, B:101:0x0268, B:103:0x026e, B:105:0x0295, B:107:0x02a1, B:109:0x02a7, B:111:0x02b2, B:125:0x02c3), top: B:128:0x0132 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void processDocument(String str, wx2 wx2Var, int i2, String str2, String str3, Document document) {
        Matcher matcher;
        int i3;
        Document parse;
        if (wx2Var != null) {
            int i4 = wx2Var.f15937;
            HashSet hashSet = wx2Var.f15934;
            if (Thread.currentThread().isInterrupted()) {
                return;
            }
            try {
                try {
                    if (!d43.m4689(str2)) {
                        if (hashSet.size() == 0) {
                            if (!d43.m4749(str3)) {
                                try {
                                    matcher = Patterns.WEB_URL.matcher(str3);
                                    i3 = 0;
                                } catch (Throwable unused) {
                                }
                                while (true) {
                                    if (matcher.find(i3)) {
                                        int start = matcher.start();
                                        int end = matcher.end();
                                        String unescapeEntities = Parser.unescapeEntities(str3.substring(start, end).trim().replace("\\/", "/"), true);
                                        if (this.btnGrab.f2285.get()) {
                                            String lowerCase = unescapeEntities.toLowerCase(Locale.ROOT);
                                            if (!d43.m4749(unescapeEntities) && !lowerCase.startsWith("javascript:") && d43.m4402(lowerCase)) {
                                                wx2Var.m9861(i4, i2, this.grabLevel, unescapeEntities);
                                                if (lowerCase.endsWith("?a=view")) {
                                                    wx2Var.m9861(i4, i2, this.grabLevel, unescapeEntities.substring(0, unescapeEntities.length() - 7));
                                                }
                                            }
                                            i3 = end;
                                        } else if (this.btnGrab.f2285.get() || !this.canceled.get()) {
                                            return;
                                        }
                                    }
                                    try {
                                        Matcher matcher2 = JSInterface.mVideoExtensionsWithSubtitles.matcher(str3);
                                        int i5 = 0;
                                        while (matcher2.find(i5)) {
                                            int start2 = matcher2.start();
                                            AtomicInteger atomicInteger = new AtomicInteger(matcher2.end());
                                            String genericVideoLink = JSInterface.getGenericVideoLink(str2, str3, start2, atomicInteger);
                                            if (this.btnGrab.f2285.get()) {
                                                String lowerCase2 = genericVideoLink.toLowerCase(Locale.ROOT);
                                                if (!d43.m4749(genericVideoLink) && !lowerCase2.startsWith("javascript:")) {
                                                    wx2Var.m9861(i4, i2, this.grabLevel, genericVideoLink);
                                                    if (lowerCase2.endsWith("?a=view")) {
                                                        wx2Var.m9861(i4, i2, this.grabLevel, genericVideoLink.substring(0, genericVideoLink.length() - 7));
                                                    }
                                                }
                                                i5 = atomicInteger.get();
                                            } else if (this.btnGrab.f2285.get() || !this.canceled.get()) {
                                                return;
                                            }
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                }
                            }
                            if (document == null) {
                                try {
                                    if (!TextUtils.isEmpty(str3)) {
                                        parse = Jsoup.parse(str3);
                                        parse.setBaseUri(str2);
                                        if (parse != null) {
                                            Iterator<T> it = parse.select("video").iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    break;
                                                }
                                                Iterator<T> it2 = ((Element) it.next()).select(Constants.ScionAnalytics.PARAM_SOURCE).iterator();
                                                while (it2.hasNext()) {
                                                    String attr = ((Element) it2.next()).attr("src");
                                                    if (!d43.m4749(attr)) {
                                                        String m5035 = e10.m5035(str2, attr);
                                                        if (this.btnGrab.f2285.get()) {
                                                            String lowerCase3 = m5035.toLowerCase(Locale.ROOT);
                                                            if (!d43.m4749(m5035) && !lowerCase3.startsWith("javascript:")) {
                                                                wx2Var.m9861(i4, i2, this.grabLevel, m5035);
                                                                if (lowerCase3.endsWith("?a=view")) {
                                                                    wx2Var.m9861(i4, i2, this.grabLevel, m5035.substring(0, m5035.length() - 7));
                                                                }
                                                            }
                                                        } else if (this.btnGrab.f2285.get() || !this.canceled.get()) {
                                                            return;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } catch (Throwable unused3) {
                                }
                            }
                            parse = document;
                            if (parse != null) {
                            }
                        }
                        processUrls(str, wx2Var);
                        if (this.btnGrab.f2285.get() || !this.canceled.get()) {
                        }
                    }
                } catch (Throwable unused4) {
                }
            } finally {
                try {
                    if (!this.btnGrab.f2285.get() && this.canceled.get()) {
                        hashSet.clear();
                    }
                } catch (Throwable unused5) {
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x00e1, code lost:
    
        if (r2.endsWith(".".concat(r19)) == false) goto L132;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void processUrls(String str, wx2 wx2Var) {
        Object obj;
        GrabberActivity grabberActivity = this;
        Iterator it = wx2Var.f15934.iterator();
        while (it.hasNext()) {
            wx2 wx2Var2 = (wx2) it.next();
            Object obj2 = grabberActivity.requestLock;
            synchronized (obj2) {
                try {
                    if (!grabberActivity.canceled.get() && !Thread.currentThread().isInterrupted()) {
                        try {
                            if (!d43.m4689(wx2Var2.f15938)) {
                                if (grabberActivity.mCapturedUrl.addResource(wx2Var2.f15938)) {
                                    va3 providerLinkType = getProviderLinkType(wx2Var2.f15938);
                                    if (providerLinkType != va3.NONE) {
                                        GrabberActivity grabberActivity2 = grabberActivity;
                                        ProviderRequest providerRequest = new ProviderRequest(grabberActivity.tabId.incrementAndGet(), wx2Var.f15937, wx2Var2.f15938, providerLinkType);
                                        grabberActivity = grabberActivity2;
                                        grabberActivity.providerRequests.put(Integer.valueOf(providerRequest.id), providerRequest);
                                        grabberActivity.requestCount.incrementAndGet();
                                        grabberActivity.updateProgress();
                                        try {
                                            ((providerLinkType == va3.GOOGLE_DRIVE_FILE || providerLinkType == va3.GOOGLE_DRIVE_FOLDER) ? grabberActivity.driveExecutor : grabberActivity.megaExecutor).execute(providerRequest);
                                        } catch (RejectedExecutionException e) {
                                            providerRequest.cancel();
                                            grabberActivity.providerRequests.remove(Integer.valueOf(providerRequest.id), providerRequest);
                                            if (!grabberActivity.canceled.get()) {
                                                throw e;
                                            }
                                        }
                                    } else {
                                        try {
                                            obj = obj2;
                                            try {
                                                pu puVar = new pu(grabberActivity, wx2Var.f15937, grabberActivity.tabId.incrementAndGet(), 3, wx2Var2.f15938, this, grabberActivity.mUserAgent, wx2Var.f15938, null, grabberActivity.useProxy, null);
                                                int i2 = grabberActivity.grabLevel;
                                                if (i2 > 1 && wx2Var2.f15936 < i2) {
                                                    if (grabberActivity.grabSubDomainOnly) {
                                                        String m4508 = d43.m4508(wx2Var2.f15938);
                                                        if (!str.equals(m4508)) {
                                                        }
                                                    }
                                                    puVar.f11853 = true;
                                                }
                                                puVar.f11830 = wx2Var2.f15936;
                                                grabberActivity.mQueue.put(Integer.valueOf(puVar.f11846), puVar);
                                                grabberActivity.requestCount.incrementAndGet();
                                                grabberActivity.updateProgress();
                                                grabberActivity.getExecutorService().execute(new ja0(5, grabberActivity, puVar));
                                            } catch (Throwable th) {
                                                th = th;
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            obj = obj2;
                                        }
                                    }
                                } else {
                                    obj = obj2;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            throw th;
                        }
                        obj = obj2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    obj = obj2;
                    throw th;
                }
            }
            return;
        }
    }

    public synchronized boolean refreshList() {
        boolean z = false;
        if (!this.mCapturedUrl.hasDownloads()) {
            return false;
        }
        Collection<RemoteFile> downloads = this.mCapturedUrl.getDownloads();
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet(this.capturedUrlList.size());
        if (this.capturedUrlList.size() > 1) {
            for (Map.Entry<Integer, wx2> entry : this.capturedUrlList.entrySet()) {
                if (entry.getValue().f15933) {
                    hashSet.add(Integer.valueOf(entry.getValue().f15937));
                } else {
                    z = true;
                }
            }
        }
        for (RemoteFile remoteFile : downloads) {
            if (isValidContentType(remoteFile.getFileType(), remoteFile.getExtension()) && isFilterOk(remoteFile.getLengthOrApproxLength(), remoteFile.getRuntime()) && remoteFile.filterNameOrUrlOrLanguageOrResolution(this.searchText) && (!z || hashSet.contains(Integer.valueOf(remoteFile.getRequestId())))) {
                arrayList.add(remoteFile);
            }
        }
        u91 u91Var = this.sortId;
        try {
            if (u91Var == u91.DEFAULT) {
                Collections.sort(arrayList, new i6(5));
            } else {
                Collections.sort(arrayList, new t91(u91Var));
            }
        } catch (Throwable unused) {
        }
        this.adapter.replace(arrayList);
        return true;
    }

    public void saveTypeSelectionAndFilterInfo() {
        try {
            if (this.dirty.get()) {
                this.dirty.set(false);
                this.typeSelection.clear();
                if (this.cbVideo.isChecked()) {
                    this.typeSelection.add("0");
                }
                if (this.cbSubtitle.isChecked()) {
                    this.typeSelection.add(HomeTabInfo.ALL_FRAG_POS);
                }
                if (this.cbAudio.isChecked()) {
                    this.typeSelection.add(HomeTabInfo.DOWNLOADING_FRAG_POS);
                }
                if (this.cbImage.isChecked()) {
                    this.typeSelection.add(HomeTabInfo.ACTIVE_FRAG_POS);
                }
                if (this.cbDocument.isChecked()) {
                    this.typeSelection.add(HomeTabInfo.INACTIVE_FRAG_POS);
                }
                if (this.cbCompressed.isChecked()) {
                    this.typeSelection.add(HomeTabInfo.UNFINISHED_FRAG_POS);
                }
                if (this.cbProgram.isChecked()) {
                    this.typeSelection.add(HomeTabInfo.FINISHED_FRAG_POS);
                }
                if (this.cbTorrent.isChecked()) {
                    this.typeSelection.add(HomeTabInfo.ERROR_FRAG_POS);
                }
                if (this.cbAll.isChecked()) {
                    this.typeSelection.add(HomeTabInfo.MISSING_FILES_FRAG_POS);
                }
                if (this.cbCustom.isChecked()) {
                    this.typeSelection.add(HomeTabInfo.SCHEDULED_FILES_FRAG_POS);
                }
                if (this.cbFullFileName.isChecked()) {
                    this.typeSelection.add("999");
                }
                d43.m4567(getApplicationContext()).m7960(this.typeSelection, this.customTypes);
                ox0 m4567 = d43.m4567(getApplicationContext());
                GrabberFilterInfo grabberFilterInfo = this.grabberFilterInfo;
                m4567.f11324 = grabberFilterInfo;
                m4567.f11325 = grabberFilterInfo == null ? null : ((y92) p7.m8078().f11545).m10100(grabberFilterInfo);
                if (grabberFilterInfo == null) {
                    d43.m4566(d43.f4112).m7609("grabber_filter");
                } else {
                    d43.m4566(d43.f4112).m7590("grabber_filter", m4567.f11325);
                }
            }
        } catch (Throwable unused) {
        }
    }

    private void setGrabberRecursionView() {
        ETextView eTextView = this.grabber_level;
        if (eTextView != null) {
            eTextView.setText(this.grabLevel <= 1 ? TextUtils.concat(getString(R.string.grabber_recursion_level), ": ", d43.m4327(HomeTabInfo.ALL_FRAG_POS)) : this.grabSubDomainOnly ? TextUtils.concat(getString(R.string.grabber_recursion_level), " (", getString(R.string.same_domain_only), "): ", d43.m4327(String.valueOf(this.grabLevel))) : TextUtils.concat(getString(R.string.grabber_recursion_level), ": ", d43.m4327(String.valueOf(this.grabLevel))));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v62, types: [i.cs0, android.widget.CompoundButton$OnCheckedChangeListener] */
    public void setupHeaderView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i2;
        if (this.headerView == null) {
            final int i3 = 0;
            ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(R.layout.grabber_header, viewGroup, false);
            this.headerView = viewGroup2;
            this.noRecords = (ETextView) viewGroup2.findViewById(R.id.noRecords);
            this.noRecords.setTextColor(d43.m4483(getApplicationContext()));
            this.loading = (EMaterialProgressBar) this.headerView.findViewById(R.id.loading);
            this.progress_text = (ETextView) this.headerView.findViewById(R.id.progress_text);
            this.cbVideo = (CheckBox) this.headerView.findViewById(R.id.cbVideo);
            this.cbSubtitle = (CheckBox) this.headerView.findViewById(R.id.cbSubtitle);
            this.cbAudio = (CheckBox) this.headerView.findViewById(R.id.cbAudio);
            this.cbImage = (CheckBox) this.headerView.findViewById(R.id.cbImage);
            this.cbDocument = (CheckBox) this.headerView.findViewById(R.id.cbDocument);
            this.cbCompressed = (CheckBox) this.headerView.findViewById(R.id.cbCompressed);
            this.cbProgram = (CheckBox) this.headerView.findViewById(R.id.cbProgram);
            this.cbTorrent = (CheckBox) this.headerView.findViewById(R.id.cbTorrent);
            this.cbAll = (CheckBox) this.headerView.findViewById(R.id.cbAll);
            this.cbCustom = (CheckBox) this.headerView.findViewById(R.id.cbCustom);
            this.custom_files = (ETextView) this.headerView.findViewById(R.id.custom_files);
            this.cbFullFileName = (CheckBox) this.headerView.findViewById(R.id.cbFullFileName);
            CheckBox checkBox = (CheckBox) this.headerView.findViewById(R.id.cbSelectAll);
            this.total_selected = (ETextView) this.headerView.findViewById(R.id.total_selected);
            this.total_size = (ETextView) this.headerView.findViewById(R.id.total_size);
            if (!d43.f4106.get()) {
                this.cbTorrent.m2626(this, false);
            }
            final int i4 = 2;
            final int i5 = 1;
            if (this.useProxy || (i2 = d43.m4567(this).f11069) == 1 || i2 == 2 || i2 == 3) {
                CheckBox checkBox2 = (CheckBox) this.headerView.findViewById(R.id.cbProxy);
                checkBox2.setChecked(this.useProxy);
                checkBox2.setOnCheckedChangeListener(new a5(2, this, checkBox2));
                checkBox2.setVisibility(0);
            }
            this.grabber_level = (ETextView) this.headerView.findViewById(R.id.grabber_level);
            setGrabberRecursionView();
            this.grabber_level.setOnClickListener(new bs0(this, 0));
            checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: i.cs0

                /* renamed from: ۦۖۨ, reason: contains not printable characters */
                public final /* synthetic */ GrabberActivity f3834;

                {
                    this.f3834 = this;
                }

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    int i6 = i3;
                    GrabberActivity grabberActivity = this.f3834;
                    if (i6 == 0) {
                        grabberActivity.lambda$setupHeaderView$17(compoundButton, z);
                    } else if (i6 != 1) {
                        grabberActivity.lambda$setupHeaderView$24(compoundButton, z);
                    } else {
                        grabberActivity.lambda$setupHeaderView$18(compoundButton, z);
                    }
                }
            });
            this.cbVideo.setChecked(this.typeSelection.contains("0"));
            this.cbSubtitle.setChecked(this.typeSelection.contains(HomeTabInfo.ALL_FRAG_POS));
            this.cbAudio.setChecked(this.typeSelection.contains(HomeTabInfo.DOWNLOADING_FRAG_POS));
            this.cbImage.setChecked(this.typeSelection.contains(HomeTabInfo.ACTIVE_FRAG_POS));
            this.cbDocument.setChecked(this.typeSelection.contains(HomeTabInfo.INACTIVE_FRAG_POS));
            this.cbCompressed.setChecked(this.typeSelection.contains(HomeTabInfo.UNFINISHED_FRAG_POS));
            this.cbProgram.setChecked(this.typeSelection.contains(HomeTabInfo.FINISHED_FRAG_POS));
            this.cbTorrent.setChecked(this.typeSelection.contains(HomeTabInfo.ERROR_FRAG_POS));
            this.cbFullFileName.setChecked(this.typeSelection.contains("999"));
            this.custom_files.setText(getBoldString(R.string.custom_file_types_x, d43.m4429(TextUtils.join(", ", this.customTypes), "N/A")));
            final ?? r5 = new CompoundButton.OnCheckedChangeListener(this) { // from class: i.cs0

                /* renamed from: ۦۖۨ, reason: contains not printable characters */
                public final /* synthetic */ GrabberActivity f3834;

                {
                    this.f3834 = this;
                }

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    int i6 = i5;
                    GrabberActivity grabberActivity = this.f3834;
                    if (i6 == 0) {
                        grabberActivity.lambda$setupHeaderView$17(compoundButton, z);
                    } else if (i6 != 1) {
                        grabberActivity.lambda$setupHeaderView$24(compoundButton, z);
                    } else {
                        grabberActivity.lambda$setupHeaderView$18(compoundButton, z);
                    }
                }
            };
            this.cbVideo.setOnCheckedChangeListener(r5);
            this.cbSubtitle.setOnCheckedChangeListener(r5);
            this.cbAudio.setOnCheckedChangeListener(r5);
            this.cbImage.setOnCheckedChangeListener(r5);
            this.cbDocument.setOnCheckedChangeListener(r5);
            this.cbCompressed.setOnCheckedChangeListener(r5);
            this.cbProgram.setOnCheckedChangeListener(r5);
            this.cbTorrent.setOnCheckedChangeListener(r5);
            this.custom_files.setOnClickListener(new bs0(this, 1));
            this.cbAll.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: i.ds0

                /* renamed from: ۦۖۨ, reason: contains not printable characters */
                public final /* synthetic */ GrabberActivity f4586;

                {
                    this.f4586 = this;
                }

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    int i6 = i3;
                    cs0 cs0Var = r5;
                    GrabberActivity grabberActivity = this.f4586;
                    if (i6 != 0) {
                        grabberActivity.lambda$setupHeaderView$23(cs0Var, compoundButton, z);
                    } else {
                        grabberActivity.lambda$setupHeaderView$22(cs0Var, compoundButton, z);
                    }
                }
            });
            this.cbCustom.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: i.ds0

                /* renamed from: ۦۖۨ, reason: contains not printable characters */
                public final /* synthetic */ GrabberActivity f4586;

                {
                    this.f4586 = this;
                }

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    int i6 = i5;
                    cs0 cs0Var = r5;
                    GrabberActivity grabberActivity = this.f4586;
                    if (i6 != 0) {
                        grabberActivity.lambda$setupHeaderView$23(cs0Var, compoundButton, z);
                    } else {
                        grabberActivity.lambda$setupHeaderView$22(cs0Var, compoundButton, z);
                    }
                }
            });
            this.cbAll.setChecked(this.typeSelection.contains(HomeTabInfo.MISSING_FILES_FRAG_POS));
            this.cbCustom.setChecked(this.typeSelection.contains(HomeTabInfo.SCHEDULED_FILES_FRAG_POS));
            this.cbFullFileName.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: i.cs0

                /* renamed from: ۦۖۨ, reason: contains not printable characters */
                public final /* synthetic */ GrabberActivity f3834;

                {
                    this.f3834 = this;
                }

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    int i6 = i4;
                    GrabberActivity grabberActivity = this.f3834;
                    if (i6 == 0) {
                        grabberActivity.lambda$setupHeaderView$17(compoundButton, z);
                    } else if (i6 != 1) {
                        grabberActivity.lambda$setupHeaderView$24(compoundButton, z);
                    } else {
                        grabberActivity.lambda$setupHeaderView$18(compoundButton, z);
                    }
                }
            });
            this.adapter.setSelectedCount();
        }
    }

    private void showDialog(boolean z, List<RemoteFile> list) {
        int i2;
        boolean z2;
        SeekBar seekBar;
        SeekBar seekBar2;
        View inflate = getLayoutInflater().inflate(R.layout.change_settings_dialog, (ViewGroup) null, false);
        CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.cbWifi);
        CheckBox checkBox2 = (CheckBox) inflate.findViewById(R.id.cbRetry);
        CheckBox checkBox3 = (CheckBox) inflate.findViewById(R.id.cbAdvanceDownload);
        CheckBox checkBox4 = (CheckBox) inflate.findViewById(R.id.cbProxy);
        TextView textView = (TextView) inflate.findViewById(R.id.threadText);
        TextView textView2 = (TextView) inflate.findViewById(R.id.speedText);
        SeekBar seekBar3 = (SeekBar) inflate.findViewById(R.id.sliderSpeed);
        TextView textView3 = (TextView) inflate.findViewById(R.id.upSpeedText);
        SeekBar seekBar4 = (SeekBar) inflate.findViewById(R.id.sliderUpSpeed);
        SeekBar seekBar5 = (SeekBar) inflate.findViewById(R.id.sliderThreadNum);
        MaterialEditText materialEditText = (MaterialEditText) inflate.findViewById(R.id.location);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.fmDestBrowse);
        ImageView imageView2 = (ImageView) inflate.findViewById(R.id.fmDestRecent);
        View findViewById = inflate.findViewById(R.id.location_layout);
        TextView textView4 = (TextView) inflate.findViewById(R.id.download_location);
        CheckBox checkBox5 = (CheckBox) inflate.findViewById(R.id.cbDisableFileMove);
        CheckBox checkBox6 = (CheckBox) inflate.findViewById(R.id.cbSkipDuplicateUrl);
        CheckBox checkBox7 = (CheckBox) inflate.findViewById(R.id.cbSkipDuplicateFile);
        checkBox6.setVisibility(0);
        checkBox7.setVisibility(0);
        if (TextUtils.isEmpty(d43.m4567(getApplicationContext()).f11188)) {
            i2 = 0;
            z2 = true;
        } else {
            i2 = 0;
            checkBox5.setVisibility(0);
            z2 = true;
            checkBox5.setChecked(!d43.m4567(getApplicationContext()).m7948(false));
        }
        textView4.setVisibility(i2);
        findViewById.setVisibility(i2);
        inflate.findViewById(R.id.upLimitLL).setVisibility(i2);
        inflate.findViewById(R.id.threadLL).setVisibility(i2);
        int m4483 = d43.m4483(getApplicationContext());
        checkBox.m2624(m4483);
        checkBox.setTextColor(m4483);
        checkBox.setChecked(d43.m4567(getApplicationContext()).f11001);
        checkBox2.setChecked(d43.m4567(getApplicationContext()).f11024);
        checkBox3.setVisibility(0);
        checkBox3.setChecked(d43.m4567(getApplicationContext()).m7932());
        checkBox4.setChecked(this.useProxy);
        this.mLocation = materialEditText;
        StringBuilder sb = new StringBuilder(d43.m4567(getApplicationContext()).m7897());
        try {
            seekBar5.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: acr.browser.lightning.activity.GrabberActivity.2
                final /* synthetic */ TextView val$threadText;

                public AnonymousClass2(TextView textView5) {
                    r2 = textView5;
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onProgressChanged(SeekBar seekBar6, int i22, boolean z3) {
                    r2.setText(Html.fromHtml(GrabberActivity.this.getString(R.string.no_of_parts, "<b>" + (i22 + 1) + "</b>")));
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStartTrackingTouch(SeekBar seekBar6) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStopTrackingTouch(SeekBar seekBar6) {
                }
            });
        } catch (Throwable unused) {
        }
        try {
            seekBar = seekBar3;
            try {
                seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: acr.browser.lightning.activity.GrabberActivity.3
                    final /* synthetic */ TextView val$speedText;

                    public AnonymousClass3(TextView textView22) {
                        r2 = textView22;
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onProgressChanged(SeekBar seekBar6, int i22, boolean z3) {
                        String string;
                        int max = seekBar6.getMax();
                        TextView textView5 = r2;
                        GrabberActivity grabberActivity = GrabberActivity.this;
                        if (i22 == max) {
                            string = grabberActivity.getString(R.string.download_speed_limit, "<b>" + GrabberActivity.this.getString(R.string.max) + "</b>");
                        } else {
                            string = grabberActivity.getString(R.string.download_speed_limit, "<b>" + d43.m4618(GrabberActivity.this, i22, false) + "</b>");
                        }
                        textView5.setText(Html.fromHtml(string));
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStartTrackingTouch(SeekBar seekBar6) {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStopTrackingTouch(SeekBar seekBar6) {
                    }
                });
            } catch (Throwable unused2) {
            }
        } catch (Throwable unused3) {
            seekBar = seekBar3;
        }
        try {
            AnonymousClass4 anonymousClass4 = new SeekBar.OnSeekBarChangeListener() { // from class: acr.browser.lightning.activity.GrabberActivity.4
                final /* synthetic */ TextView val$upSpeedText;

                public AnonymousClass4(TextView textView32) {
                    r2 = textView32;
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onProgressChanged(SeekBar seekBar6, int i22, boolean z3) {
                    String string;
                    int max = seekBar6.getMax();
                    TextView textView5 = r2;
                    GrabberActivity grabberActivity = GrabberActivity.this;
                    if (i22 == max) {
                        string = grabberActivity.getString(R.string.upload_speed_limit, "<b>" + GrabberActivity.this.getString(R.string.max) + "</b>");
                    } else {
                        string = grabberActivity.getString(R.string.upload_speed_limit, "<b>" + d43.m4618(GrabberActivity.this, i22, true) + "</b>");
                    }
                    textView5.setText(Html.fromHtml(string));
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStartTrackingTouch(SeekBar seekBar6) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStopTrackingTouch(SeekBar seekBar6) {
                }
            };
            seekBar2 = seekBar4;
            try {
                seekBar2.setOnSeekBarChangeListener(anonymousClass4);
            } catch (Throwable unused4) {
            }
        } catch (Throwable unused5) {
            seekBar2 = seekBar4;
        }
        materialEditText.addTextChangedListener(new TextWatcher() { // from class: acr.browser.lightning.activity.GrabberActivity.5
            final /* synthetic */ TextView val$download_location;

            public AnonymousClass5(TextView textView42) {
                r2 = textView42;
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                rz0.m9079(GrabberActivity.this, r2, editable);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i22, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i22, int i3, int i4) {
            }
        });
        materialEditText.setText(sb);
        imageView2.setOnClickListener(new r60(9, this, materialEditText));
        imageView.setOnClickListener(new k4(this, materialEditText, sb, 9));
        seekBar5.setProgress(d43.m4567(getApplicationContext()).f11066 - 1);
        textView5.setText(Html.fromHtml(getString(R.string.no_of_parts, vs1.m9731(new StringBuilder("<b>"), d43.m4567(getApplicationContext()).f11066, "</b>"))));
        seekBar.setProgress(d43.m4602(d43.m4567(getApplicationContext()).f11086, false));
        seekBar2.setProgress(d43.m4602(d43.m4567(getApplicationContext()).f11083, z2));
        new ei1(this).title(getString(R.string.grabber) + "!").negativeText(getString(R.string.action_cancel)).positiveText(getString(z ? R.string.action_download : R.string.add)).customView(inflate, true).onPositive(new li1() { // from class: acr.browser.lightning.activity.GrabberActivity.8
            final /* synthetic */ CheckBox val$cbAdvanceDownload;
            final /* synthetic */ CheckBox val$cbDisableFileMove;
            final /* synthetic */ CheckBox val$cbProxy;
            final /* synthetic */ CheckBox val$cbRetry;
            final /* synthetic */ CheckBox val$cbSkipDuplicateFile;
            final /* synthetic */ CheckBox val$cbSkipDuplicateUrl;
            final /* synthetic */ CheckBox val$cbWifi;
            final /* synthetic */ boolean val$download;
            final /* synthetic */ StringBuilder val$downloadLocation;
            final /* synthetic */ List val$links;
            final /* synthetic */ MaterialEditText val$location;
            final /* synthetic */ SeekBar val$sliderSpeed;
            final /* synthetic */ SeekBar val$sliderUpSpeed;
            final /* synthetic */ SeekBar val$threadNum;

            /* compiled from: RBMods */
            /* renamed from: acr.browser.lightning.activity.GrabberActivity$8$1 */
            /* loaded from: classes.dex */
            public class AnonymousClass1 extends kr0 {
                int count = 0;

                public AnonymousClass1(Activity activity) {
                    super(activity);
                    this.count = 0;
                }

                @Override // i.xg0
                public Void doInBackground() {
                    boolean z;
                    ArrayList arrayList = new ArrayList();
                    String m9734 = vs1.m9734(r2);
                    if (m9734.length() == 0) {
                        m9734 = d43.m4567(GrabberActivity.this.getApplicationContext()).m7897();
                    }
                    boolean z2 = true;
                    boolean z3 = !d43.m4273(m9734, r3) && d43.m4567(GrabberActivity.this.getApplicationContext()).f11004;
                    boolean m2625 = r4.m2625();
                    Comparator comparator = String.CASE_INSENSITIVE_ORDER;
                    TreeSet treeSet = new TreeSet(comparator);
                    if (r5.isChecked()) {
                        treeSet.addAll(t80.m9252().m9257().m7379());
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    for (RemoteFile remoteFile : r6) {
                        String url = remoteFile.getUrl(z2);
                        if (treeSet.contains(url)) {
                            z = m2625;
                        } else {
                            z = m2625;
                            arrayList.add(new s80(new DownloadInfo(z2).setUri(url).setAudioUri(remoteFile.getAudioUri(z2)).setName(remoteFile.getFileName()).setLength(remoteFile.getFileType() != 8 ? remoteFile.getLength() : 0L).setStream(remoteFile.isStream()).setDir(z3 ? m9734 : d43.m4505(GrabberActivity.this.getApplicationContext(), m9734, remoteFile.getFileType(), false)).setType(remoteFile.getFileType()).setDefaultLimits(GrabberActivity.this.getApplicationContext()).setContentType(remoteFile.getContentType()).setReferer(remoteFile.getReferer1()).setRefererOriginal(remoteFile.getReferer2()).setDownLimit(d43.m4617(r7.getProgress(), false)).setUpLimit(d43.m4617(r8.getProgress(), true)).setThreadnum(r9.getProgress() + 1, true).setWifiOnly(r10.isChecked()).setRetry(r11.isChecked()).setAdvanceDownloadMethod(r12.isChecked()).setProxy(r13.isChecked()).setMoveFile(z).setUserAgent(remoteFile.getUserAgent()).setMaxRetries(d43.m4561(GrabberActivity.this.getApplicationContext(), false).f11026).setUseReferer(1).setAddedOn(currentTimeMillis).setLinkType(remoteFile.getLinkType()).setSpecialType(remoteFile.getSpecialType()).setConversionNeeded(remoteFile.isConversionNeeded()).setRuntime(remoteFile.getRuntime()).setM3u8(remoteFile.isM3u8()).setIdentifier(remoteFile.getIdentifier()).setAdditionalHeaders(remoteFile.getAdditionalHeaders()).setInitialUrl(remoteFile.getInitialUrl()).setM3u8DecryptionKeyRequired(remoteFile.isM3u8DecryptionKeyRequired()).setM3u8EncryptedStream(remoteFile.isEncryptedStream()).setSplitFileType(remoteFile.isHasSplitAudioVideo()).setTotalPartsCount(remoteFile.getPartCount()).setCookies(remoteFile.getCookies()).setResume(remoteFile.isResume()), remoteFile.isLazyEncryptionResolution() ? null : remoteFile.getThreadInfos()));
                            currentTimeMillis++;
                        }
                        m2625 = z;
                        z2 = true;
                    }
                    TreeMap treeMap = new TreeMap(comparator);
                    ArrayList<s80> arrayList2 = r14.isChecked() ? new ArrayList(arrayList.size()) : arrayList;
                    try {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            s80 s80Var = (s80) it.next();
                            Set set = (Set) treeMap.get(s80Var.f13383.getDir());
                            if (set == null) {
                                set = mz.m7342(GrabberActivity.this.getApplicationContext()).m7380(s80Var.f13383.getDir(), null);
                                set.addAll(new lx0(s80Var.f13383.getDir()).m7028());
                                treeMap.put(s80Var.f13383.getDir(), set);
                            }
                            if (r14.isChecked()) {
                                if (!set.contains(Integer.valueOf(d43.m4421(s80Var.f13383.getName())))) {
                                    arrayList2.add(s80Var);
                                }
                            }
                            DownloadInfo downloadInfo = s80Var.f13383;
                            GrabberActivity.this.getApplicationContext();
                            downloadInfo.setName(d43.m4507(s80Var.f13383, false, set));
                            set.add(Integer.valueOf(d43.m4421(s80Var.f13383.getName())));
                        }
                        treeMap.clear();
                        ArrayList arrayList3 = new ArrayList();
                        for (s80 s80Var2 : arrayList2) {
                            if (t80.m9252().m9257().m7415(s80Var2.f13383, s80Var2.f13385, false)) {
                                this.count++;
                                if (r15) {
                                    arrayList3.add(s80Var2.f13383);
                                }
                            }
                        }
                        arrayList.clear();
                        r6.clear();
                        if (!r15 || arrayList3.size() <= 0) {
                            return null;
                        }
                        DownloadService.m10554(GrabberActivity.this.getApplicationContext(), arrayList3, false, R.id.date_asc);
                        arrayList3.clear();
                        return null;
                    } catch (Throwable th) {
                        treeMap.clear();
                        throw th;
                    }
                }

                @Override // i.kr0, i.xg0
                public void onPostExecute(Void r4) {
                    super.onPostExecute(r4);
                    AnonymousClass8 anonymousClass8 = AnonymousClass8.this;
                    boolean z = r15;
                    Context applicationContext = GrabberActivity.this.getApplicationContext();
                    AnonymousClass8 anonymousClass82 = AnonymousClass8.this;
                    d43.m4244(applicationContext, z ? GrabberActivity.this.getString(R.string.n_links_downloaded, Integer.valueOf(this.count)) : GrabberActivity.this.getString(R.string.n_links_added, Integer.valueOf(this.count)), 1);
                    GrabberActivity.this.setResult(-1);
                }
            }

            public AnonymousClass8(MaterialEditText materialEditText2, StringBuilder sb2, CheckBox checkBox52, CheckBox checkBox62, List list2, SeekBar seekBar6, SeekBar seekBar22, SeekBar seekBar52, CheckBox checkBox8, CheckBox checkBox22, CheckBox checkBox32, CheckBox checkBox42, CheckBox checkBox72, boolean z3) {
                r2 = materialEditText2;
                r3 = sb2;
                r4 = checkBox52;
                r5 = checkBox62;
                r6 = list2;
                r7 = seekBar6;
                r8 = seekBar22;
                r9 = seekBar52;
                r10 = checkBox8;
                r11 = checkBox22;
                r12 = checkBox32;
                r13 = checkBox42;
                r14 = checkBox72;
                r15 = z3;
            }

            @Override // i.li1
            public void onClick(mi1 mi1Var, m30 m30Var) {
                new kr0(GrabberActivity.this) { // from class: acr.browser.lightning.activity.GrabberActivity.8.1
                    int count = 0;

                    public AnonymousClass1(Activity activity) {
                        super(activity);
                        this.count = 0;
                    }

                    @Override // i.xg0
                    public Void doInBackground() {
                        boolean z3;
                        ArrayList arrayList = new ArrayList();
                        String m9734 = vs1.m9734(r2);
                        if (m9734.length() == 0) {
                            m9734 = d43.m4567(GrabberActivity.this.getApplicationContext()).m7897();
                        }
                        boolean z22 = true;
                        boolean z32 = !d43.m4273(m9734, r3) && d43.m4567(GrabberActivity.this.getApplicationContext()).f11004;
                        boolean m2625 = r4.m2625();
                        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
                        TreeSet treeSet = new TreeSet(comparator);
                        if (r5.isChecked()) {
                            treeSet.addAll(t80.m9252().m9257().m7379());
                        }
                        long currentTimeMillis = System.currentTimeMillis();
                        for (RemoteFile remoteFile : r6) {
                            String url = remoteFile.getUrl(z22);
                            if (treeSet.contains(url)) {
                                z3 = m2625;
                            } else {
                                z3 = m2625;
                                arrayList.add(new s80(new DownloadInfo(z22).setUri(url).setAudioUri(remoteFile.getAudioUri(z22)).setName(remoteFile.getFileName()).setLength(remoteFile.getFileType() != 8 ? remoteFile.getLength() : 0L).setStream(remoteFile.isStream()).setDir(z32 ? m9734 : d43.m4505(GrabberActivity.this.getApplicationContext(), m9734, remoteFile.getFileType(), false)).setType(remoteFile.getFileType()).setDefaultLimits(GrabberActivity.this.getApplicationContext()).setContentType(remoteFile.getContentType()).setReferer(remoteFile.getReferer1()).setRefererOriginal(remoteFile.getReferer2()).setDownLimit(d43.m4617(r7.getProgress(), false)).setUpLimit(d43.m4617(r8.getProgress(), true)).setThreadnum(r9.getProgress() + 1, true).setWifiOnly(r10.isChecked()).setRetry(r11.isChecked()).setAdvanceDownloadMethod(r12.isChecked()).setProxy(r13.isChecked()).setMoveFile(z3).setUserAgent(remoteFile.getUserAgent()).setMaxRetries(d43.m4561(GrabberActivity.this.getApplicationContext(), false).f11026).setUseReferer(1).setAddedOn(currentTimeMillis).setLinkType(remoteFile.getLinkType()).setSpecialType(remoteFile.getSpecialType()).setConversionNeeded(remoteFile.isConversionNeeded()).setRuntime(remoteFile.getRuntime()).setM3u8(remoteFile.isM3u8()).setIdentifier(remoteFile.getIdentifier()).setAdditionalHeaders(remoteFile.getAdditionalHeaders()).setInitialUrl(remoteFile.getInitialUrl()).setM3u8DecryptionKeyRequired(remoteFile.isM3u8DecryptionKeyRequired()).setM3u8EncryptedStream(remoteFile.isEncryptedStream()).setSplitFileType(remoteFile.isHasSplitAudioVideo()).setTotalPartsCount(remoteFile.getPartCount()).setCookies(remoteFile.getCookies()).setResume(remoteFile.isResume()), remoteFile.isLazyEncryptionResolution() ? null : remoteFile.getThreadInfos()));
                                currentTimeMillis++;
                            }
                            m2625 = z3;
                            z22 = true;
                        }
                        TreeMap treeMap = new TreeMap(comparator);
                        ArrayList<s80> arrayList2 = r14.isChecked() ? new ArrayList(arrayList.size()) : arrayList;
                        try {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                s80 s80Var = (s80) it.next();
                                Set set = (Set) treeMap.get(s80Var.f13383.getDir());
                                if (set == null) {
                                    set = mz.m7342(GrabberActivity.this.getApplicationContext()).m7380(s80Var.f13383.getDir(), null);
                                    set.addAll(new lx0(s80Var.f13383.getDir()).m7028());
                                    treeMap.put(s80Var.f13383.getDir(), set);
                                }
                                if (r14.isChecked()) {
                                    if (!set.contains(Integer.valueOf(d43.m4421(s80Var.f13383.getName())))) {
                                        arrayList2.add(s80Var);
                                    }
                                }
                                DownloadInfo downloadInfo = s80Var.f13383;
                                GrabberActivity.this.getApplicationContext();
                                downloadInfo.setName(d43.m4507(s80Var.f13383, false, set));
                                set.add(Integer.valueOf(d43.m4421(s80Var.f13383.getName())));
                            }
                            treeMap.clear();
                            ArrayList arrayList3 = new ArrayList();
                            for (s80 s80Var2 : arrayList2) {
                                if (t80.m9252().m9257().m7415(s80Var2.f13383, s80Var2.f13385, false)) {
                                    this.count++;
                                    if (r15) {
                                        arrayList3.add(s80Var2.f13383);
                                    }
                                }
                            }
                            arrayList.clear();
                            r6.clear();
                            if (!r15 || arrayList3.size() <= 0) {
                                return null;
                            }
                            DownloadService.m10554(GrabberActivity.this.getApplicationContext(), arrayList3, false, R.id.date_asc);
                            arrayList3.clear();
                            return null;
                        } catch (Throwable th) {
                            treeMap.clear();
                            throw th;
                        }
                    }

                    @Override // i.kr0, i.xg0
                    public void onPostExecute(Void r4) {
                        super.onPostExecute(r4);
                        AnonymousClass8 anonymousClass8 = AnonymousClass8.this;
                        boolean z3 = r15;
                        Context applicationContext = GrabberActivity.this.getApplicationContext();
                        AnonymousClass8 anonymousClass82 = AnonymousClass8.this;
                        d43.m4244(applicationContext, z3 ? GrabberActivity.this.getString(R.string.n_links_downloaded, Integer.valueOf(this.count)) : GrabberActivity.this.getString(R.string.n_links_added, Integer.valueOf(this.count)), 1);
                        GrabberActivity.this.setResult(-1);
                    }
                }.execute();
            }
        }).dismissListener(new DismissListener() { // from class: acr.browser.lightning.activity.GrabberActivity.7
            public AnonymousClass7() {
            }

            @Override // acr.browser.lightning.view.DismissListener
            public void onDialogDismiss(DialogInterface dialogInterface) {
                GrabberActivity.this.mLocation = null;
            }
        }).show();
    }

    public void toggleOptions(boolean z, boolean z2, boolean z3) {
        boolean z4 = false;
        boolean z5 = (z || z2 || z3) ? false : true;
        this.cbVideo.m2626(this, z5);
        this.cbSubtitle.m2626(this, z5);
        this.cbAudio.m2626(this, z5);
        this.cbImage.m2626(this, z5);
        this.cbDocument.m2626(this, z5);
        this.cbCompressed.m2626(this, z5);
        this.cbProgram.m2626(this, z5);
        this.cbTorrent.m2626(this, d43.f4106.get() && z5);
        CheckBox checkBox = this.cbAll;
        if (!z2 && !z3) {
            z4 = true;
        }
        checkBox.m2626(this, z4);
        this.cbCustom.m2626(this, !z3);
    }

    public void updateProgress() {
        ETextView eTextView = this.progress_text;
        if (eTextView != null) {
            eTextView.post(new zr0(this, 0));
        }
    }

    @Override // i.lu
    public boolean isDataUsageExceededLimitInCurrentSession() {
        return false;
    }

    @Override // i.lu
    public boolean isLowBattery(Context context) {
        return false;
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, android.app.Activity
    public void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 != 123) {
            if (i2 == 144 && i3 == -1) {
                String stringExtra = intent == null ? null : intent.getStringExtra("result");
                if (TextUtils.isEmpty(stringExtra)) {
                    d43.m4315(getApplicationContext(), getString(R.string.invalid_path), 1);
                    return;
                } else {
                    new kr0(this) { // from class: acr.browser.lightning.activity.GrabberActivity.11
                        private c62 resultState;
                        final /* synthetic */ Intent val$data;
                        final /* synthetic */ String val$result;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass11(Activity this, Intent intent2, String stringExtra2) {
                            super(this);
                            r3 = intent2;
                            r4 = stringExtra2;
                        }

                        @Override // i.xg0
                        public Void doInBackground() {
                            BufferedOutputStream bufferedOutputStream;
                            c62 c62Var;
                            BufferedOutputStream bufferedOutputStream2 = null;
                            try {
                                int m4499 = d43.m4499(0, r3.getStringExtra("extra_data"));
                                StringBuilder sb = new StringBuilder();
                                sb.append(r4);
                                sb.append("/1DM_Grabber_export_");
                                sb.append(m4499 == 2 ? "processed-" : "download-");
                                sb.append(d43.f4175.format(new Date()));
                                sb.append(".txt");
                                lx0 lx0Var = new lx0(sb.toString());
                                File file = lx0Var.f9191;
                                bufferedOutputStream = new BufferedOutputStream(lx0Var.m7025(null));
                                try {
                                    try {
                                        byte[] bytes = "\n".getBytes();
                                        if (m4499 != 0) {
                                            GrabberActivity grabberActivity = GrabberActivity.this;
                                            if (m4499 != 3) {
                                                List<RemoteFile> selectedItems = m4499 == 2 ? grabberActivity.adapter.getSelectedItems() : grabberActivity.adapter.getRealValues();
                                                if (selectedItems.size() > 0) {
                                                    Iterator<RemoteFile> it = selectedItems.iterator();
                                                    int i22 = 0;
                                                    while (it.hasNext()) {
                                                        String url = it.next().getUrl(false);
                                                        if (!TextUtils.isEmpty(url)) {
                                                            if (i22 > 0) {
                                                                bufferedOutputStream.write(bytes);
                                                            }
                                                            bufferedOutputStream.write(url.getBytes());
                                                            i22++;
                                                        }
                                                    }
                                                    bufferedOutputStream.flush();
                                                    if (i22 > 0) {
                                                        c62Var = new c62(false, GrabberActivity.this.getString(R.string.download_exported, i22 + "", "\"" + file.getAbsolutePath() + "\""));
                                                    } else {
                                                        d43.m4387(bufferedOutputStream);
                                                        d43.m4408(lx0Var);
                                                        c62Var = new c62(true, GrabberActivity.this.getString(R.string.no_download_link_export));
                                                    }
                                                } else {
                                                    c62Var = new c62(true, GrabberActivity.this.getString(R.string.no_download_link_export));
                                                }
                                            } else if (grabberActivity.mCapturedUrl.getProcessedLinkCountForGrabber() > 0) {
                                                int i32 = 0;
                                                for (String str : GrabberActivity.this.mCapturedUrl.getProcessedLinksForGrabber()) {
                                                    if (!TextUtils.isEmpty(str)) {
                                                        if (i32 > 0) {
                                                            bufferedOutputStream.write(bytes);
                                                        }
                                                        bufferedOutputStream.write(str.getBytes());
                                                        i32++;
                                                    }
                                                }
                                                bufferedOutputStream.flush();
                                                if (i32 > 0) {
                                                    c62Var = new c62(false, GrabberActivity.this.getString(R.string.x_links_exported_at_y, i32 + "", "\"" + file.getAbsolutePath() + "\""));
                                                } else {
                                                    d43.m4387(bufferedOutputStream);
                                                    d43.m4408(lx0Var);
                                                    c62Var = new c62(true, GrabberActivity.this.getString(R.string.no_link_found));
                                                }
                                            } else {
                                                c62Var = new c62(true, GrabberActivity.this.getString(R.string.no_link_found));
                                            }
                                        } else if (GrabberActivity.this.capturedUrlList.size() > 0) {
                                            Iterator it2 = GrabberActivity.this.capturedUrlList.values().iterator();
                                            int i4 = 0;
                                            while (it2.hasNext()) {
                                                String str2 = ((wx2) it2.next()).f15938;
                                                if (!TextUtils.isEmpty(str2)) {
                                                    if (i4 > 0) {
                                                        bufferedOutputStream.write(bytes);
                                                    }
                                                    bufferedOutputStream.write(str2.getBytes());
                                                    i4++;
                                                }
                                            }
                                            bufferedOutputStream.flush();
                                            if (i4 > 0) {
                                                c62Var = new c62(false, GrabberActivity.this.getString(R.string.x_links_exported_at_y, i4 + "", "\"" + file.getAbsolutePath() + "\""));
                                            } else {
                                                d43.m4387(bufferedOutputStream);
                                                d43.m4408(lx0Var);
                                                c62Var = new c62(true, GrabberActivity.this.getString(R.string.no_link_found));
                                            }
                                        } else {
                                            c62Var = new c62(true, GrabberActivity.this.getString(R.string.no_link_found));
                                        }
                                        this.resultState = c62Var;
                                    } catch (Exception e) {
                                        e = e;
                                        this.resultState = new c62(true, e.getMessage());
                                        d43.m4387(bufferedOutputStream);
                                        return null;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    bufferedOutputStream2 = bufferedOutputStream;
                                    d43.m4387(bufferedOutputStream2);
                                    throw th;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                bufferedOutputStream = null;
                            } catch (Throwable th2) {
                                th = th2;
                                d43.m4387(bufferedOutputStream2);
                                throw th;
                            }
                            d43.m4387(bufferedOutputStream);
                            return null;
                        }

                        @Override // i.kr0, i.xg0
                        public void onPostExecute(Void r3) {
                            super.onPostExecute(r3);
                            c62 c62Var = this.resultState;
                            if (c62Var != null) {
                                boolean z = c62Var.f3580;
                                GrabberActivity grabberActivity = GrabberActivity.this;
                                if (z) {
                                    d43.m4315(grabberActivity.getApplicationContext(), this.resultState.f3579, 1);
                                } else {
                                    d43.m4244(grabberActivity.getApplicationContext(), this.resultState.f3579, 1);
                                }
                            }
                        }
                    }.execute();
                    return;
                }
            }
            return;
        }
        if (this.mLocation == null || i3 != -1) {
            return;
        }
        String stringExtra2 = intent2.getStringExtra("result");
        if (d43.m4749(stringExtra2)) {
            return;
        }
        this.mLocation.setEnabled(true);
        this.mLocation.setText(stringExtra2);
        MaterialEditText materialEditText = this.mLocation;
        materialEditText.setSelection(materialEditText.length());
        t80.m9252().m9257().m7348(stringExtra2);
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.tt, android.app.Activity
    public void onBackPressed() {
        if (this.mCapturedUrl.hasDownloads() || this.btnGrab.f2285.get()) {
            new ei1(this).title(R.string.confirm).canceledOnTouchOutside(false).content(getString(R.string.q_exit_x, getString(R.string.grabber))).positiveText(R.string.action_yes).negativeText(R.string.action_no).onPositive(new as0(this, 4)).setBackPressedListener(new as0(this, 5)).show();
        } else {
            super.onBackPressed();
        }
    }

    @Override // i.lu
    public void onConnectCanceled() {
    }

    @Override // i.lu
    public void onConnectFailed(q80 q80Var, int i2, long j) {
    }

    @Override // i.lu
    public void onConnectPaused() {
    }

    @Override // i.lu
    public void onConnectTorrent(String str) {
    }

    @Override // i.lu
    public void onConnected(String str, String str2, String str3, long j, long j2, boolean z, String str4, int i2, String str5, String str6, ArrayList<ThreadInfo> arrayList, boolean z2, String str7, int i3, String str8, int i4, int i5, String str9, boolean z3, double d, boolean z4, boolean z5, boolean z6, int i6, String str10, String str11, boolean z7, String str12, String str13) {
    }

    @Override // i.lu
    public void onConnecting() {
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public void onCreate(Bundle bundle) {
        u91 m9462;
        open = true;
        this.capturedUrlList.clear();
        d43.m4392(true, false);
        if (getIntent() != null) {
            List<StringPair> list = (List) DataHolder.getInstance().retrieve(getIntent().getStringExtra("extra_download_info_uuid"));
            if (list != null) {
                int i2 = -1;
                for (StringPair stringPair : list) {
                    if (!TextUtils.isEmpty(stringPair.getKey()) || !TextUtils.isEmpty(stringPair.getVal())) {
                        i2++;
                        this.capturedUrlList.put(Integer.valueOf(i2), new wx2(i2, 0, stringPair.getKey(), stringPair.getVal()));
                    }
                }
            }
            this.mUserAgent = getIntent().getStringExtra("ua");
            this.useProxy = getIntent().getBooleanExtra("proxy", this.useProxy);
        }
        super.onCreate(bundle);
        BrowserApp.getAppComponent().inject(this);
        setContentView(R.layout.activity_grabber);
        ox0 m4567 = d43.m4567(this);
        GrabberFilterInfo grabberFilterInfo = m4567.f11324;
        if (grabberFilterInfo == null) {
            grabberFilterInfo = TextUtils.isEmpty(m4567.f11325) ? null : (GrabberFilterInfo) ((y92) p7.m8078().f11545).m10087(GrabberFilterInfo.class, m4567.f11325);
            m4567.f11324 = grabberFilterInfo;
        }
        this.grabberFilterInfo = grabberFilterInfo;
        this.typeSelection.addAll(d43.m4567(this).f11292);
        this.customTypes.addAll(d43.m4567(this).f11283);
        GrabberFilterInfo grabberFilterInfo2 = this.grabberFilterInfo;
        if (grabberFilterInfo2 != null && (m9462 = u91.m9462(Integer.valueOf(grabberFilterInfo2.getSort()))) != u91.DEFAULT) {
            this.sortId = m9462;
        }
        this.adapter = new LinkAdapter(new ArrayList(), this.typeSelection.contains("999")) { // from class: acr.browser.lightning.activity.GrabberActivity.1
            public AnonymousClass1(List list2, boolean z) {
                super(list2, z);
            }

            @Override // acr.browser.lightning.activity.GrabberActivity.LinkAdapter
            public View getHeaderView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
                GrabberActivity.this.setupHeaderView(layoutInflater, viewGroup);
                GrabberActivity.this.adapter.setSelectedCount();
                return GrabberActivity.this.headerView;
            }
        };
        this.canceled.set(false);
        this.adapter.add(new RemoteFile());
        try {
            List list2 = (List) DataHolder.getInstance().retrieve("EXTRA_CAPTURED_LINKS_FOR_GRABBER_UUID");
            if (list2 != null && list2.size() > 0) {
                u91 u91Var = this.sortId;
                if (u91Var == u91.DEFAULT) {
                    Collections.sort(list2, new i6(5));
                } else {
                    Collections.sort(list2, new t91(u91Var));
                }
                this.adapter.addAll(list2);
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    this.mCapturedUrl.addDownloadLink((RemoteFile) it.next());
                }
            }
        } catch (Throwable unused) {
        }
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        this.url = (ETextView) findViewById(R.id.url);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.link_list);
        EButton eButton = (EButton) findViewById(R.id.btnAdd);
        EButton eButton2 = (EButton) findViewById(R.id.btnDownload);
        this.btnGrab = (EButton) findViewById(R.id.btnGrab);
        recyclerView.setFocusable(false);
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setAdapter(this.adapter);
        toolbar.setTitle(getString(R.string.grabber));
        try {
            setSupportActionBar(toolbar);
        } catch (Exception unused2) {
        }
        toolbar.setNavigationIcon(R.drawable.ic_action_back_arrow);
        toolbar.setNavigationOnClickListener(new bs0(this, 2));
        if (this.capturedUrlList.size() == 0) {
            d43.m4315(getApplicationContext(), getString(R.string.nothing_to_grab), 1);
            finish();
            return;
        }
        getExecutorService(d43.m4567(getApplicationContext()).f11255);
        if (TextUtils.isEmpty(this.mUserAgent)) {
            this.mUserAgent = d43.m4525(this);
        }
        if (this.capturedUrlList.size() == 1) {
            this.url.setEndDrawable(isDarkTheme() ? R.drawable.ic_action_preview_dark : R.drawable.ic_action_preview_light);
        }
        this.url.setVisibility(0);
        this.url.setText(TextUtils.join("\n", this.capturedUrlList.values()));
        this.url.setOnClickListener(new bs0(this, 3));
        this.btnGrab.setOnClickListener(new bs0(this, 4));
        eButton.setOnClickListener(new bs0(this, 5));
        eButton2.setOnClickListener(new bs0(this, 6));
    }

    @Override // i.lu
    public void onCreateFile(long j, long j2) {
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        SearchView searchView;
        MenuItem findItem;
        getMenuInflater().inflate(R.menu.menu_grabber, menu);
        Integer m7873 = d43.m4567(getApplicationContext()).m7873(null);
        MenuItem findItem2 = menu.findItem(R.id.search);
        GrabberFilterInfo grabberFilterInfo = this.grabberFilterInfo;
        if (grabberFilterInfo != null && (findItem = menu.findItem(getSortMenuIdFromId(grabberFilterInfo.getSort()))) != null) {
            findItem.setChecked(true);
        }
        if (m7873 != null) {
            rz0.m9062(vs1.m9741(m7873, vs1.m9741(m7873, findItem2, menu, R.id.action_sort), menu, R.id.action_filter), m7873.intValue());
        }
        if (findItem2 != null && (searchView = (SearchView) findItem2.getActionView()) != null) {
            findItem2.setOnActionExpandListener(new MenuItem.OnActionExpandListener() { // from class: acr.browser.lightning.activity.GrabberActivity.9
                public AnonymousClass9() {
                }

                @Override // android.view.MenuItem.OnActionExpandListener
                public boolean onMenuItemActionCollapse(MenuItem menuItem) {
                    GrabberActivity.this.searchText = "";
                    GrabberActivity.this.refreshList();
                    return true;
                }

                @Override // android.view.MenuItem.OnActionExpandListener
                public boolean onMenuItemActionExpand(MenuItem menuItem) {
                    GrabberActivity.this.searchText = "";
                    GrabberActivity.this.refreshList();
                    return true;
                }
            });
            searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: acr.browser.lightning.activity.GrabberActivity.10
                public AnonymousClass10() {
                }

                @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
                public boolean onQueryTextChange(String str) {
                    GrabberActivity grabberActivity = GrabberActivity.this;
                    if (TextUtils.isEmpty(str)) {
                        str = "";
                    }
                    grabberActivity.searchText = str;
                    GrabberActivity.this.refreshList();
                    return true;
                }

                @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
                public boolean onQueryTextSubmit(String str) {
                    GrabberActivity grabberActivity = GrabberActivity.this;
                    if (TextUtils.isEmpty(str)) {
                        str = "";
                    }
                    grabberActivity.searchText = str;
                    GrabberActivity.this.refreshList();
                    return true;
                }
            });
            EditText editText = (EditText) searchView.findViewById(R.id.search_src_text);
            Integer m7844 = d43.m4567(getApplicationContext()).m7844(null);
            if (m7844 != null) {
                d43.m4226(editText, m7844.intValue());
            }
            if (m7873 != null) {
                try {
                    ImageView imageView = (ImageView) searchView.findViewById(R.id.search_close_btn);
                    if (imageView != null) {
                        imageView.setColorFilter(m7873.intValue());
                    }
                    if (editText != null) {
                        editText.setHint(getString(R.string.search_file_names));
                        editText.setTextColor(m7873.intValue());
                        editText.setHintTextColor(m7873.intValue() & (-2130706433));
                    }
                } catch (Throwable unused) {
                }
            }
            if (editText == null) {
                searchView.setQueryHint(getString(R.string.search_file_names));
            }
        }
        return true;
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.v7, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        open = false;
        this.canceled.set(true);
        GrabberTask grabberTask = this.grabberTask;
        if (grabberTask != null) {
            grabberTask.cancel();
        }
        saveTypeSelectionAndFilterInfo();
        cancelAllRequests();
        this.driveExecutor.shutdownNow();
        this.megaExecutor.shutdownNow();
        this.mMainHandler.removeCallbacksAndMessages(null);
        super.onDestroy();
        this.capturedUrlList.clear();
        try {
            this.mCapturedUrl.clear();
            ExecutorService executorService = this.mExecutorService;
            if (executorService != null) {
                executorService.shutdownNow();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // i.lu
    public void onM3u8Connected(List<vb1> list, long j, int i2, String str, int i3, int i4) {
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        ei1 onNeutral;
        as0 as0Var;
        ei1 onPositive;
        if (menuItem.getGroupId() == R.id.action_sort_group) {
            menuItem.setChecked(true);
            u91 sortIdFromMenuId = getSortIdFromMenuId(menuItem.getItemId());
            if (this.sortId == sortIdFromMenuId) {
                return true;
            }
            if (this.grabberFilterInfo == null) {
                this.grabberFilterInfo = new GrabberFilterInfo();
            }
            this.dirty.set(true);
            this.grabberFilterInfo.setSort(sortIdFromMenuId.f14526);
            this.sortId = sortIdFromMenuId;
            this.adapter.sortList();
            return true;
        }
        if (menuItem.getItemId() != R.id.action_filter) {
            if (menuItem.getItemId() == R.id.action_number_thread) {
                if (!this.btnGrab.f2285.get()) {
                    onNeutral = new ei1(this).title(menuItem.getTitle()).canceledOnTouchOutside(false).autoDismiss(false).negativeText(getString(R.string.action_cancel)).positiveText(getString(R.string.action_ok)).inputType(2).input((CharSequence) null, (CharSequence) String.valueOf(d43.m4567(getApplicationContext()).f11255), false, (hi1) new vk0(13)).onNegative(new vk0(14));
                    as0Var = new as0(this, 1);
                    onPositive = onNeutral.onPositive(as0Var);
                }
                d43.m4315(this, getString(R.string.grabber_already_running_cancel_or_finish), 1);
                return true;
            }
            if (menuItem.getItemId() != R.id.action_export_links) {
                return true;
            }
            if (!this.btnGrab.f2285.get()) {
                onNeutral = new ei1(this).canceledOnTouchOutside(false).autoDismiss(false).title(menuItem.getTitle()).items(TextUtils.concat(getString(R.string.export_all_page_links), " (", String.valueOf(this.capturedUrlList.size()), ")"), TextUtils.concat(getString(R.string.export_all_download_links), " (", String.valueOf(this.adapter.getItemCountReal()), ")"), TextUtils.concat(getString(R.string.export_only_selected_download_links), " (", String.valueOf(this.adapter.getSelectedItemCount()), ")"), TextUtils.concat(getString(R.string.export_all_processed_links), " (", String.valueOf(this.mCapturedUrl.getProcessedLinkCountForGrabber()), ")")).itemsCallbackSingleChoice(1, new vk0(15)).negativeText(R.string.action_cancel).positiveText(R.string.export).neutralText(R.string.copy).onNegative(new vk0(16)).onNeutral(new as0(this, 2));
                as0Var = new as0(this, 3);
                onPositive = onNeutral.onPositive(as0Var);
            }
            d43.m4315(this, getString(R.string.grabber_already_running_cancel_or_finish), 1);
            return true;
        }
        View inflate = getLayoutInflater().inflate(R.layout.grabber_filter_dialog, (ViewGroup) null, false);
        EditText editText = (EditText) inflate.findViewById(R.id.min_size);
        EditText editText2 = (EditText) inflate.findViewById(R.id.max_size);
        MaterialBetterSpinner materialBetterSpinner = (MaterialBetterSpinner) inflate.findViewById(R.id.min_size_unit);
        MaterialBetterSpinner materialBetterSpinner2 = (MaterialBetterSpinner) inflate.findViewById(R.id.max_size_unit);
        EditText editText3 = (EditText) inflate.findViewById(R.id.min_time);
        EditText editText4 = (EditText) inflate.findViewById(R.id.max_time);
        MaterialBetterSpinner materialBetterSpinner3 = (MaterialBetterSpinner) inflate.findViewById(R.id.min_time_unit);
        MaterialBetterSpinner materialBetterSpinner4 = (MaterialBetterSpinner) inflate.findViewById(R.id.max_time_unit);
        Integer m7854 = d43.m4567(getApplicationContext()).m7854(null);
        rh1 rh1Var = new rh1(this, m7854, new ArrayList(), 1);
        rh1Var.add("MB");
        rh1Var.add("KB");
        materialBetterSpinner.setAdapter(rh1Var);
        rh1 rh1Var2 = new rh1(this, m7854, new ArrayList(), 1);
        rh1Var2.add("MB");
        rh1Var2.add("KB");
        materialBetterSpinner2.setAdapter(rh1Var2);
        rh1 rh1Var3 = new rh1(this, m7854, new ArrayList(), 1);
        String str = "SEC";
        rh1Var3.add("SEC");
        rh1Var3.add("MIN");
        materialBetterSpinner3.setAdapter(rh1Var3);
        rh1 rh1Var4 = new rh1(this, m7854, new ArrayList(), 1);
        rh1Var4.add("SEC");
        rh1Var4.add("MIN");
        materialBetterSpinner4.setAdapter(rh1Var4);
        GrabberFilterInfo grabberFilterInfo = this.grabberFilterInfo;
        if (grabberFilterInfo != null) {
            if (grabberFilterInfo.getMinSize() > 0.0d) {
                editText.setText(d43.m4443(this.grabberFilterInfo.getMinSize()));
            }
            if (this.grabberFilterInfo.getMaxSize() > 0.0d) {
                editText2.setText(d43.m4443(this.grabberFilterInfo.getMaxSize()));
            }
            if (this.grabberFilterInfo.getMinTime() > 0.0d) {
                editText3.setText(d43.m4443(this.grabberFilterInfo.getMinTime()));
            }
            if (this.grabberFilterInfo.getMaxTime() > 0.0d) {
                editText4.setText(d43.m4443(this.grabberFilterInfo.getMaxTime()));
            }
            materialBetterSpinner.setText(d43.m4273(this.grabberFilterInfo.getMinSizeUnit(), "KB") ? "KB" : "MB");
            materialBetterSpinner2.setText(d43.m4273(this.grabberFilterInfo.getMaxSizeUnit(), "KB") ? "KB" : "MB");
            materialBetterSpinner3.setText(d43.m4273(this.grabberFilterInfo.getMinTimeUnit(), "MIN") ? "MIN" : "SEC");
            if (d43.m4273(this.grabberFilterInfo.getMaxTimeUnit(), "MIN")) {
                str = "MIN";
            }
        } else {
            materialBetterSpinner.setText("MB");
            materialBetterSpinner2.setText("MB");
            materialBetterSpinner3.setText("SEC");
        }
        materialBetterSpinner4.setText(str);
        onPositive = new ei1(this).title(getString(R.string.filter) + "!").canceledOnTouchOutside(false).negativeText(getString(R.string.action_cancel)).positiveText(getString(R.string.action_ok)).customView(inflate, true).onPositive(new vk(this, editText, editText2, materialBetterSpinner, materialBetterSpinner2, editText3, editText4, materialBetterSpinner3, materialBetterSpinner4));
        onPositive.show();
        return true;
    }

    @Override // i.lu
    public void onPotentialM3u8AesKey(int i2, String str, String str2, String str3, String str4) {
    }

    @Override // i.lu
    public void onResourcesNotFetched(int i2, Set<String> set, boolean z) {
        if (set != null) {
            try {
                if (set.size() > 0) {
                    if (z) {
                        this.mCapturedUrl.setHasSplitAudioVideo(true);
                    }
                    Iterator<String> it = set.iterator();
                    while (it.hasNext()) {
                        this.mCapturedUrl.addResourceRaw(it.next());
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0287 A[Catch: all -> 0x02e8, TryCatch #2 {all -> 0x02e8, blocks: (B:84:0x01bc, B:85:0x01cc, B:87:0x01d2, B:89:0x01f4, B:94:0x0207, B:96:0x0213, B:108:0x0231, B:110:0x0287, B:112:0x029e, B:114:0x02a8, B:119:0x02be, B:132:0x02db), top: B:21:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010c A[Catch: all -> 0x02e7, TryCatch #1 {all -> 0x02e7, blocks: (B:3:0x0014, B:5:0x001c, B:7:0x0028, B:13:0x0039, B:15:0x003f, B:17:0x0049, B:19:0x0057, B:20:0x006b, B:22:0x006d, B:30:0x0084, B:38:0x0097, B:39:0x009b, B:41:0x00a2, B:43:0x00aa, B:45:0x00c2, B:47:0x00ca, B:49:0x00d2, B:53:0x00df, B:55:0x00e5, B:57:0x00ed, B:59:0x00f5, B:61:0x00fd, B:67:0x010c, B:70:0x0115, B:72:0x011b, B:74:0x0121, B:75:0x0125, B:77:0x012b), top: B:2:0x0014 }] */
    /* JADX WARN: Type inference failed for: r1v0, types: [acr.browser.lightning.activity.GrabberActivity, android.app.Activity] */
    /* JADX WARN: Type inference failed for: r1v1, types: [acr.browser.lightning.activity.GrabberActivity] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [int] */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // i.lu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onResponse(String str, int i2, int i3, int i4, String str2, String str3, String str4, String str5, String str6, String str7, long j, boolean z, String str8, String str9, List<vb1> list, String str10, boolean z2, String str11, int i5, int i6, int i7, String str12, boolean z3, String str13, String str14) {
        ?? r6;
        Handler handler;
        zr0 zr0Var;
        boolean z4;
        ?? r62;
        final RemoteFile addDownloadLink2;
        final GrabberTask grabberTask;
        boolean z5;
        wx2 wx2Var;
        ?? r1 = this;
        r1.normalCallbacks.incrementAndGet();
        boolean z6 = true;
        try {
        } catch (Throwable unused) {
            r6 = z6;
        }
        if (r1.canceled.get() || !r1.mQueue.containsKey(Integer.valueOf(i3))) {
            handler = r1.mMainHandler;
            zr0Var = new zr0(r1, 1);
        } else {
            final GrabberTask grabberTask2 = r1.grabberTask;
            if (r1.isDestroyed()) {
                handler = r1.mMainHandler;
                zr0Var = new zr0(r1, 1);
            } else {
                if (!TextUtils.isEmpty(str) && r1.btnGrab.f2285.get() && (wx2Var = r1.capturedUrlList.get(Integer.valueOf(i2))) != null) {
                    r6 = str;
                    r1.processDocument(d43.m4508(wx2Var.f15938), r1.getUrlLevelBasedOnLevel(wx2Var, str3, i5), i5 + 1, str3, r6, null);
                }
                try {
                    synchronized (r1.requestLock) {
                        try {
                            if (r1.mQueue.remove(Integer.valueOf(i3)) == null || i4 == 107) {
                                handler = r1.mMainHandler;
                                zr0Var = new zr0(r1, 1);
                            } else {
                                r1.responseCount.incrementAndGet();
                                r1.updateProgress();
                                if (r1.useProxy && (i4 == 124 || i4 == 125 || i4 == 126)) {
                                    r1.proxyError = str2;
                                }
                                boolean z7 = false;
                                if (!d43.m4749(str6) && str6.contains(".")) {
                                    String lowerCase = str6.substring(str6.lastIndexOf(46)).toLowerCase(Locale.ROOT);
                                    if (d43.f4064.contains(lowerCase) || lowerCase.equals(".js") || lowerCase.equals(".css") || lowerCase.equals(".mjs")) {
                                        z4 = false;
                                        if (z4 && !d43.m4749(str7)) {
                                            z4 = (!str7.contains("text/html") || str7.contains("application/javascript") || str7.contains("text/javascript") || str7.contains("text/css")) ? false : true;
                                        }
                                        if (i4 != 103) {
                                            r1.mCapturedUrl.removeResource(str3);
                                        }
                                        if (z4 && i4 == 103) {
                                            int m4533 = d43.m4533(str6, str7);
                                            if (list != null || list.size() <= 0) {
                                                r6 = 1;
                                                final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                                                addDownloadLink2 = r1.mCapturedUrl.addDownloadLink2(str3, str4, str5, str6, null, str7, j, z, str8, str9, null, false, str10, false, false, -1, i6, i7, false, str12, false, false, 0.0d, 0L, 0L, z3, atomicBoolean, false, false, false, null, null, null, str13, false, str14, null, false);
                                                r62 = r6;
                                                if (addDownloadLink2 != null) {
                                                    addDownloadLink2.setFileType(m4533);
                                                    addDownloadLink2.setExtension(d43.m4542(str6, true));
                                                    addDownloadLink2.setRequestId(i2);
                                                    r62 = r6;
                                                    if (r1.isValidContentType(m4533, addDownloadLink2.getExtension())) {
                                                        r62 = r6;
                                                        if (r1.isFilterOk(j, 0.0d)) {
                                                            final int i8 = 1;
                                                            try {
                                                                r1.mMainHandler.post(new Runnable(r1) { // from class: acr.browser.lightning.activity.c0

                                                                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                                                                    public final /* synthetic */ GrabberActivity f22;

                                                                    {
                                                                        this.f22 = r1;
                                                                    }

                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        int i9 = i8;
                                                                        RemoteFile remoteFile = addDownloadLink2;
                                                                        AtomicBoolean atomicBoolean2 = atomicBoolean;
                                                                        GrabberActivity.GrabberTask grabberTask3 = grabberTask2;
                                                                        GrabberActivity grabberActivity = this.f22;
                                                                        if (i9 != 0) {
                                                                            grabberActivity.lambda$onResponse$29(grabberTask3, atomicBoolean2, remoteFile);
                                                                        } else {
                                                                            grabberActivity.lambda$onResponse$28(grabberTask3, atomicBoolean2, remoteFile);
                                                                        }
                                                                    }
                                                                });
                                                                r62 = r6;
                                                            } catch (Throwable unused2) {
                                                                r1 = r1;
                                                            }
                                                        }
                                                    }
                                                }
                                                handler = r1.mMainHandler;
                                                zr0Var = new zr0(r1, r62);
                                            } else {
                                                for (vb1 vb1Var : list) {
                                                    final AtomicBoolean atomicBoolean2 = new AtomicBoolean(z7);
                                                    GrabberTask grabberTask3 = grabberTask2;
                                                    try {
                                                        final RemoteFile addDownloadLink22 = r1.mCapturedUrl.addDownloadLink2(vb1Var.f15131, vb1Var.f15132, str5, vb1Var.f15133, "", vb1Var.f15138, vb1Var.f15136, true, str8, str9, vb1Var.f15139, vb1Var.f15137, str10, vb1Var.f15135, vb1Var.f15127, -1, i6, i7, vb1Var.f15125, str12, vb1Var.m9635(), vb1Var.m9627(), vb1Var.f15122, vb1Var.f15123, vb1Var.f15124, z3, atomicBoolean2, vb1Var.f15129, vb1Var.m9628(), vb1Var.f15144, vb1Var.f15150, vb1Var.f15149, vb1Var.f15142, vb1Var.f15147, vb1Var.f15148, str14, null, false);
                                                        if (addDownloadLink22 != null) {
                                                            addDownloadLink22.setFileType(m4533);
                                                            z5 = true;
                                                            addDownloadLink22.setExtension(d43.m4542(vb1Var.f15133, true));
                                                            addDownloadLink22.setRequestId(i2);
                                                            Iterator it = vb1Var.f15139.iterator();
                                                            while (it.hasNext()) {
                                                                ThreadInfo threadInfo = (ThreadInfo) it.next();
                                                                r1.mCapturedUrl.addResourceRaw(threadInfo.m2646());
                                                                r1.mCapturedUrl.removeDownloadLink(threadInfo.m2646());
                                                                if (!TextUtils.isEmpty(threadInfo.m2650())) {
                                                                    r1.mCapturedUrl.addResourceRaw(threadInfo.m2650());
                                                                    r1.mCapturedUrl.removeDownloadLink(threadInfo.m2650());
                                                                }
                                                            }
                                                            if (r1.isFilterOk(vb1Var.m9640(), vb1Var.f15122)) {
                                                                final int i9 = 0;
                                                                grabberTask = grabberTask3;
                                                                r1.mMainHandler.post(new Runnable(r1) { // from class: acr.browser.lightning.activity.c0

                                                                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                                                                    public final /* synthetic */ GrabberActivity f22;

                                                                    {
                                                                        this.f22 = r1;
                                                                    }

                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        int i92 = i9;
                                                                        RemoteFile remoteFile = addDownloadLink22;
                                                                        AtomicBoolean atomicBoolean22 = atomicBoolean2;
                                                                        GrabberActivity.GrabberTask grabberTask32 = grabberTask;
                                                                        GrabberActivity grabberActivity = this.f22;
                                                                        if (i92 != 0) {
                                                                            grabberActivity.lambda$onResponse$29(grabberTask32, atomicBoolean22, remoteFile);
                                                                        } else {
                                                                            grabberActivity.lambda$onResponse$28(grabberTask32, atomicBoolean22, remoteFile);
                                                                        }
                                                                    }
                                                                });
                                                            } else {
                                                                grabberTask = grabberTask3;
                                                            }
                                                        } else {
                                                            grabberTask = grabberTask3;
                                                            z5 = true;
                                                        }
                                                        grabberTask2 = grabberTask;
                                                        z6 = z5;
                                                        z7 = false;
                                                    } catch (Throwable unused3) {
                                                        r6 = 1;
                                                    }
                                                }
                                            }
                                            handler = r1.mMainHandler;
                                            zr0Var = new zr0(r1, r6);
                                        }
                                        r62 = z6;
                                        handler = r1.mMainHandler;
                                        zr0Var = new zr0(r1, r62);
                                    }
                                }
                                z4 = true;
                                if (z4) {
                                    if (!str7.contains("text/html")) {
                                    }
                                }
                                if (i4 != 103) {
                                }
                                if (z4) {
                                    int m45332 = d43.m4533(str6, str7);
                                    if (list != null) {
                                    }
                                    r6 = 1;
                                    final AtomicBoolean atomicBoolean3 = new AtomicBoolean(false);
                                    addDownloadLink2 = r1.mCapturedUrl.addDownloadLink2(str3, str4, str5, str6, null, str7, j, z, str8, str9, null, false, str10, false, false, -1, i6, i7, false, str12, false, false, 0.0d, 0L, 0L, z3, atomicBoolean3, false, false, false, null, null, null, str13, false, str14, null, false);
                                    r62 = r6;
                                    if (addDownloadLink2 != null) {
                                    }
                                    handler = r1.mMainHandler;
                                    zr0Var = new zr0(r1, r62);
                                }
                                r62 = z6;
                                handler = r1.mMainHandler;
                                zr0Var = new zr0(r1, r62);
                            }
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
        handler.post(zr0Var);
    }
}
