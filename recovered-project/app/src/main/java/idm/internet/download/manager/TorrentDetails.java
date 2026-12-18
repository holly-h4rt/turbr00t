package idm.internet.download.manager;

import acr.browser.lightning.activity.MyAppCompatActivity;
import acr.browser.lightning.utils.Refresh1DMSettingsEvent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.viewpager.widget.ViewPager;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.frostwire.jlibtorrent.TorrentInfo;
import com.google.android.material.tabs.TabLayout;
import com.turbr00t.idm.R;
import i.a01;
import i.d43;
import i.ed1;
import i.ei1;
import i.fc2;
import i.fg;
import i.ie0;
import i.j8;
import i.n2;
import i.ox0;
import i.p7;
import i.rq2;
import i.rz0;
import i.sq2;
import i.st0;
import i.t80;
import i.tq2;
import i.u73;
import i.vq2;
import i.yy;
import java.io.File;
import java.io.FileReader;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Timer;
import java.util.concurrent.atomic.AtomicInteger;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class TorrentDetails extends MyAppCompatActivity {

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public static final /* synthetic */ int f18018 = 0;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public DownloadInfo f18019;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public String f18020;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public yy f18021;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public u73 f18022;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public ViewPager f18023;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public TabLayout f18024;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Toolbar f18025;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public ie0 f18026;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public a01 f18028;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public MenuItem f18029;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public MenuItem f18030;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public boolean f18031;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public MenuItem f18034;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public MaterialProgressBar f18035;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public IntentFilter f18036;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public volatile boolean f18037 = false;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public boolean f18032 = false;
    public boolean O = false;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public int f18033 = R.id.default_sort;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final j8 f18027 = new j8(this, 10);

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, android.app.Activity
    public final void finish() {
        if (this.O) {
            rz0.m9086(this, new Refresh1DMSettingsEvent());
        }
        super.finish();
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, android.app.Activity
    public final void finishAffinity() {
        if (this.O) {
            rz0.m9086(this, new Refresh1DMSettingsEvent());
        }
        super.finishAffinity();
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == 123 && i3 == -1) {
            String stringExtra = intent.getStringExtra("result");
            if (d43.m4749(stringExtra)) {
                return;
            }
            try {
                new st0(this, this, new File(this.f18019.getTorrent().getTorrentFile()), new File(stringExtra, this.f18019.getName() + ".torrent")).execute();
            } catch (Exception e) {
                d43.m4315(getApplicationContext(), e.getMessage(), 1);
            }
        }
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int color;
        int intValue;
        super.onCreate(bundle);
        this.f18032 = false;
        this.f18037 = false;
        Context applicationContext = getApplicationContext();
        int i2 = this.f18033;
        LinkedHashMap linkedHashMap = rz0.O;
        switch (d43.m4567(applicationContext).f11074) {
            case 1:
                i2 = R.id.name_desc;
                break;
            case 2:
                i2 = R.id.name_asc;
                break;
            case 3:
                i2 = R.id.size_desc;
                break;
            case 4:
                i2 = R.id.size_asc;
                break;
            case 5:
                i2 = R.id.progress_desc;
                break;
            case 6:
                i2 = R.id.progress_asc;
                break;
        }
        this.f18033 = i2;
        d43.f4082 = this;
        AtomicInteger atomicInteger = rz0.f13213;
        if (atomicInteger.get() <= 0) {
            rz0.m9082(getApplicationContext(), new Intent(getApplicationContext(), (Class<?>) DownloadService.class));
            d43.m4752(getApplicationContext());
        }
        setContentView(R.layout.activity_torrent_details);
        this.f18035 = (MaterialProgressBar) findViewById(R.id.progressWheel);
        this.f18020 = getIntent() != null ? getIntent().getStringExtra("extra_download_info_uuid") : null;
        this.f18023 = (ViewPager) findViewById(R.id.container);
        this.f18025 = (Toolbar) findViewById(R.id.toolbar);
        this.f18024 = (TabLayout) findViewById(R.id.tabs);
        if (TextUtils.isEmpty(this.f18020)) {
            d43.m4315(getApplicationContext(), getString(R.string.some_error_occurred), 1);
            finish();
            return;
        }
        String stringExtra = getIntent() != null ? getIntent().getStringExtra("extra_title") : null;
        if (!TextUtils.isEmpty(stringExtra)) {
            this.f18025.setTitle(stringExtra);
        }
        Integer m7872 = d43.m4567(getApplicationContext()).m7872(null);
        Integer m7878 = d43.m4567(getApplicationContext()).m7878(null);
        Integer m7874 = d43.m4567(getApplicationContext()).m7874(null);
        Integer m7875 = d43.m4567(getApplicationContext()).m7875(null);
        if (m7872 != null) {
            this.f18024.setBackgroundColor(m7872.intValue());
        }
        if (m7874 != null || m7875 != null) {
            TabLayout tabLayout = this.f18024;
            if (m7874 == null) {
                color = m7875.intValue();
                intValue = getResources().getColor(R.color.white);
            } else {
                color = m7875 == null ? getResources().getColor(R.color.tabNotSelected) : m7875.intValue();
                intValue = m7874.intValue();
            }
            tabLayout.setTabTextColors(color, intValue);
        }
        if (m7878 != null) {
            this.f18024.setSelectedTabIndicatorColor(m7878.intValue());
        }
        IntentFilter intentFilter = new IntentFilter("com.turbr00t.idm:action_torrent_announce_recheck_status");
        this.f18036 = intentFilter;
        intentFilter.addAction("com.turbr00t.idm:action_download_finished");
        this.f18036.addAction("com.turbr00t.idm:action_download_broad_cast");
        this.f18036.addAction("com.turbr00t.idm:action_download_broad_cast_multi");
        this.f18036.addAction("com.turbr00t.idm:action_download_finished_minimal");
        this.f18036.addAction("com.turbr00t.idm:action_download_state_broad_cast_minimal");
        this.f18036.addAction("com.turbr00t.idm:action_torrent_apply_rejected");
        if (atomicInteger.get() <= 0) {
            this.f18036.addAction("com.turbr00t.idm:action_check_app_running_state");
            this.f18036.addAction("com.turbr00t.idm:ACTION_APP_IN_FOREGROUND");
            this.f18036.addAction("android.intent.action.MEDIA_MOUNTED");
            this.f18036.addAction("android.intent.action.MEDIA_REMOVED");
            this.f18036.addAction("android.intent.action.MEDIA_EJECT");
            this.f18036.addAction("intent.action.ACTION_DOWNLOAD_LOCATION_SELECTED");
            this.f18036.addAction("com.turbr00t.idm:ACTION_SAF_PERMISSION_CHANGED");
            this.f18036.addAction("android.intent.action.MEDIA_BAD_REMOVAL");
            this.f18036.addAction("android.intent.action.MEDIA_UNMOUNTED");
            this.f18036.addAction("com.turbr00t.idm:action_service_stopped");
            this.f18036.addAction("com.turbr00t.idm:action_exit_app_ui");
        }
        try {
            setSupportActionBar(this.f18025);
        } catch (Exception unused) {
        }
        this.f18025.setNavigationIcon(R.drawable.ic_action_back_arrow);
        this.f18025.setNavigationOnClickListener(new n2(this, 28));
        new vq2(this).execute();
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        if (!this.f18032) {
            return true;
        }
        m10839(menu);
        return true;
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.v7, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        Timer timer;
        int i2 = 1;
        this.f18037 = true;
        d43.f4082 = null;
        super.onDestroy();
        try {
            yy yyVar = this.f18021;
            if (yyVar != null && (timer = (Timer) yyVar.f17018) != null) {
                timer.cancel();
            }
        } catch (Throwable unused) {
        }
        try {
            ie0 ie0Var = this.f18026;
            if (ie0Var != null) {
                unbindService(ie0Var);
                this.f18026 = null;
            }
        } catch (Throwable unused2) {
        }
        try {
            unregisterReceiver(this.f18027);
            DownloadInfo downloadInfo = this.f18019;
            if (downloadInfo != null) {
                downloadInfo.getTorrent().resetFolderView();
            }
        } catch (Throwable unused3) {
        }
        if (rz0.f13213.get() > 0) {
            p7.m8078().m8122(new rq2(this, i2));
            return;
        }
        try {
            if (rz0.m9012(getApplicationContext())) {
                rz0.m9082(getApplicationContext(), new Intent(getApplicationContext(), (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_main_app_stopped"));
            }
        } catch (Exception unused4) {
        }
        DownloadInfo downloadInfo2 = this.f18019;
        if (downloadInfo2 != null) {
            d43.m4406(downloadInfo2.getJsonPathRaw());
        }
        if (!this.f18031) {
            if (rz0.f13208 > 0) {
                rz0.f13207.set(false);
                rz0.m9061(true);
                return;
            }
            rz0.m9061(false);
        }
        rz0.m9011();
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x0260, code lost:
    
        if (r13.f18019.getState() == 113) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0069, code lost:
    
        if (r13.f18019.getState() == 113) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0262, code lost:
    
        r2 = com.turbr00t.idm.R.string.torrent_is_deleting_please_wait;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008a, code lost:
    
        if (r13.f18019.getState() == 113) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a8, code lost:
    
        if (r13.f18019.getState() == 113) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00cb, code lost:
    
        if (r13.f18019.getState() == 113) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01ee, code lost:
    
        if (r13.f18019.getState() == 113) goto L103;
     */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        ei1 dismissListener;
        int i2;
        Context applicationContext;
        String str;
        int itemId = menuItem.getItemId();
        int i3 = 6;
        int i4 = 0;
        int i5 = 1;
        if (menuItem.getGroupId() == R.id.action_sort_group) {
            menuItem.setChecked(true);
            this.f18033 = itemId;
            Context applicationContext2 = getApplicationContext();
            int i6 = this.f18033;
            LinkedHashMap linkedHashMap = rz0.O;
            switch (i6) {
                case R.id.name_asc /* 2131363026 */:
                    i3 = 2;
                    break;
                case R.id.name_desc /* 2131363027 */:
                    i3 = 1;
                    break;
                case R.id.progress_asc /* 2131363191 */:
                    break;
                case R.id.progress_desc /* 2131363194 */:
                    i3 = 5;
                    break;
                case R.id.size_asc /* 2131363371 */:
                    i3 = 4;
                    break;
                case R.id.size_desc /* 2131363372 */:
                    i3 = 3;
                    break;
                default:
                    i3 = 0;
                    break;
            }
            ox0 m4567 = d43.m4567(applicationContext2);
            m4567.f11074 = i3;
            d43.m4566(d43.f4112).m7594(m4567.f11074, "torrent_files_sort_id");
            m10838();
            return true;
        }
        int i7 = R.string.torrent_is_pausing_please_wait;
        if (itemId == R.id.action_torrent_resume) {
            if (!this.f18019.isPausingOrCanceling()) {
                DownloadService.m10560(getApplicationContext(), this.f18019, false);
                return true;
            }
        } else if (itemId == R.id.action_torrent_pause) {
            if (!this.f18019.isPausingOrCanceling()) {
                DownloadService.m10556(getApplicationContext(), this.f18019);
                return true;
            }
        } else if (itemId == R.id.action_torrent_recheck) {
            if (!this.f18019.isPausingOrCanceling()) {
                applicationContext = getApplicationContext();
                str = "com.turbr00t.idm:action_torrent_force_recheck";
                DownloadService.m10559(applicationContext, this.f18019, str);
                return true;
            }
        } else {
            if (itemId != R.id.action_torrent_reannounce) {
                if (itemId == R.id.action_torrent_copy_hash) {
                    if (d43.m4749(this.f18019.getHash()) || !d43.m4371(getApplicationContext(), this.f18019.getHash(), false)) {
                        d43.m4315(getApplicationContext(), getString(R.string.copy_hash_clipboard_failure), 1);
                        return true;
                    }
                    d43.m4244(getApplicationContext(), getString(R.string.copy_hash_clipboard_success), 1);
                    return true;
                }
                if (itemId == R.id.action_torrent_copy_magnet) {
                    i2 = R.string.magnet_link_not_copied;
                    try {
                        String makeMagnetUri = new TorrentInfo(new File(this.f18019.getTorrent().getTorrentFile())).makeMagnetUri();
                        if (d43.m4749(makeMagnetUri)) {
                            if (!this.f18019.getUri().toLowerCase(Locale.ROOT).startsWith("magnet:?")) {
                                d43.m4315(getApplicationContext(), getString(R.string.magnet_link_not_copied), 1);
                                return true;
                            }
                            makeMagnetUri = this.f18019.getUri();
                        }
                        m10841(makeMagnetUri);
                        return true;
                    } catch (Exception unused) {
                        if (this.f18019.getUri().toLowerCase(Locale.ROOT).startsWith("magnet:?")) {
                            m10841(this.f18019.getUri());
                            return true;
                        }
                    }
                } else if (itemId == R.id.action_torrent_remove) {
                    if (!this.f18019.isPausingOrCanceling()) {
                        dismissListener = new ei1(this).title(getString(R.string.confirm)).items(getString(R.string.delete_file_from_storage)).itemsCallbackMultiChoice(null, new fc2(6)).content(getString(R.string.delete_download, getString(R.string.my_app_name))).positiveText(getString(R.string.action_delete)).negativeText(getString(R.string.action_no)).onPositive(new ed1(this, 26));
                        dismissListener.show();
                        return true;
                    }
                } else if (itemId == R.id.action_torrent_save_torrent) {
                    i2 = R.string.torrent_file_invalid;
                    try {
                        if (new TorrentInfo(new File(this.f18019.getTorrent().getTorrentFile())).isValid()) {
                            startActivityForResult(new Intent(this, (Class<?>) FolderPicker.class), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedWidthMinor);
                            return true;
                        }
                        d43.m4315(getApplicationContext(), getString(R.string.torrent_file_invalid), 1);
                        return true;
                    } catch (Exception unused2) {
                    }
                } else {
                    if (itemId != R.id.action_torrent_edit_trackers) {
                        if (itemId == R.id.action_torrent_speed_limit) {
                            if (this.f18019.isPausingOrCanceling()) {
                                if (this.f18019.getState() == 113) {
                                    i7 = R.string.torrent_is_deleting_please_wait;
                                }
                                d43.m4315(this, getString(i7), 1);
                            } else {
                                View inflate = getLayoutInflater().inflate(R.layout.change_settings_dialog, (ViewGroup) null, false);
                                TextView textView = (TextView) inflate.findViewById(R.id.speedText);
                                SeekBar seekBar = (SeekBar) inflate.findViewById(R.id.sliderSpeed);
                                LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R.id.upLimitLL);
                                TextView textView2 = (TextView) inflate.findViewById(R.id.upSpeedText);
                                SeekBar seekBar2 = (SeekBar) inflate.findViewById(R.id.sliderUpSpeed);
                                linearLayout.setVisibility(0);
                                inflate.findViewById(R.id.cbWifi).setVisibility(8);
                                inflate.findViewById(R.id.cbRetry).setVisibility(8);
                                inflate.findViewById(R.id.cbProxy).setVisibility(8);
                                inflate.findViewById(R.id.cbDisableFileMove).setVisibility(8);
                                try {
                                    seekBar.setOnSeekBarChangeListener(new tq2(this, textView, i4));
                                } catch (Throwable unused3) {
                                }
                                try {
                                    seekBar2.setOnSeekBarChangeListener(new tq2(this, textView2, i5));
                                } catch (Throwable unused4) {
                                }
                                seekBar.setProgress(d43.m4602(this.f18019.getDownLimit(), false));
                                seekBar2.setProgress(d43.m4602(this.f18019.getUpLimit(), true));
                                dismissListener = new ei1(this).title(getString(R.string.speed_limit_torrent) + "!").negativeText(getString(R.string.action_cancel)).positiveText(getString(R.string.action_ok)).customView(inflate, true).onPositive(new t80(this, seekBar, seekBar2, 26, false)).dismissListener(new sq2(this, 1));
                                dismissListener.show();
                            }
                        }
                        return true;
                    }
                    if (!this.f18019.isPausingOrCanceling()) {
                        a.m10890(getActivity2(), this.f18019, new rq2(this, i4), new sq2(this, 0));
                        return true;
                    }
                }
                d43.m4315(getApplicationContext(), getString(i2), 1);
                return true;
            }
            if (!this.f18019.isPausingOrCanceling()) {
                applicationContext = getApplicationContext();
                str = "com.turbr00t.idm:action_torrent_force_announce";
                DownloadService.m10559(applicationContext, this.f18019, str);
                return true;
            }
        }
        d43.m4315(this, getString(i7), 1);
        return true;
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        Timer timer;
        yy yyVar = this.f18021;
        if (yyVar != null && (timer = (Timer) yyVar.f17018) != null) {
            timer.cancel();
        }
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        yy yyVar = this.f18021;
        if (yyVar != null) {
            Timer timer = (Timer) yyVar.f17018;
            if (timer != null) {
                timer.cancel();
            }
            Timer timer2 = new Timer();
            yyVar.f17018 = timer2;
            timer2.schedule(new fg(yyVar, 1), 0L, 1000L);
        }
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void m10836() {
        ViewPager viewPager = this.f18023;
        if (viewPager != null) {
            viewPager.post(new rq2(this, 2));
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m10837() {
        try {
            if (this.f18026 == null) {
                this.f18026 = new ie0(this, 2);
            }
            Intent intent = new Intent();
            intent.setClassName(getPackageName(), DownloadService.class.getName());
            bindService(intent, this.f18026, 0);
        } catch (Throwable th) {
            d43.m4315(getApplicationContext(), th.getMessage(), 1);
        }
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m10838() {
        ViewPager viewPager = this.f18023;
        if (viewPager != null) {
            viewPager.post(new rq2(this, 3));
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m10839(Menu menu) {
        this.f18032 = true;
        getMenuInflater().inflate(R.menu.menu_torrent_details, menu);
        this.f18029 = menu.findItem(R.id.action_torrent_resume);
        this.f18030 = menu.findItem(R.id.action_torrent_pause);
        this.f18034 = menu.findItem(R.id.action_sort);
        MenuItem findItem = menu.findItem(this.f18033);
        if (findItem != null) {
            findItem.setChecked(true);
        }
        Integer m7873 = d43.m4567(getApplicationContext()).m7873(null);
        if (m7873 != null) {
            rz0.m9062(this.f18029, m7873.intValue());
            rz0.m9062(this.f18030, m7873.intValue());
            rz0.m9062(this.f18034, m7873.intValue());
        }
        m10836();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0046 A[Catch: all -> 0x0087, TRY_LEAVE, TryCatch #4 {, blocks: (B:3:0x0001, B:10:0x0006, B:16:0x0013, B:18:0x0017, B:20:0x0023, B:24:0x0042, B:26:0x0046, B:32:0x006d, B:35:0x0072, B:36:0x0075, B:12:0x0076, B:14:0x0080), top: B:2:0x0001, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[Catch: all -> 0x0087, SYNTHETIC, TryCatch #4 {, blocks: (B:3:0x0001, B:10:0x0006, B:16:0x0013, B:18:0x0017, B:20:0x0023, B:24:0x0042, B:26:0x0046, B:32:0x006d, B:35:0x0072, B:36:0x0075, B:12:0x0076, B:14:0x0080), top: B:2:0x0001, inners: #6 }] */
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized DownloadInfo m10840() {
        DownloadInfo downloadInfo;
        a01 a01Var;
        a01 a01Var2 = this.f18028;
        downloadInfo = null;
        FileReader fileReader = null;
        downloadInfo = null;
        downloadInfo = null;
        downloadInfo = null;
        if (a01Var2 != null) {
            try {
                downloadInfo = a01Var2.mo3311(this.f18019.getUUID());
            } catch (DeadObjectException unused) {
                if (rz0.m9012(getApplicationContext())) {
                    m10837();
                }
            } catch (RemoteException e) {
                if (this.f18028 != null) {
                    boolean z = this.f18019.getTorrent().getFiles() != null && this.f18019.getTorrent().getFiles().length > 0;
                    if (z) {
                        try {
                            downloadInfo = this.f18028.mo3313(this.f18019.getUUID());
                        } catch (Throwable unused2) {
                            a01Var = this.f18028;
                            if (a01Var != null) {
                                throw e;
                            }
                            if (!a01Var.mo3314(this.f18019.getUUID(), this.f18019.getJsonPath(), z)) {
                                throw e;
                            }
                            try {
                                FileReader fileReader2 = new FileReader(this.f18019.getJsonPathRaw());
                                try {
                                    downloadInfo = (DownloadInfo) d43.f4186.m10085(fileReader2, DownloadInfo.class);
                                    d43.m4387(fileReader2);
                                    return downloadInfo;
                                } catch (Throwable unused3) {
                                    fileReader = fileReader2;
                                    d43.m4387(fileReader);
                                    throw e;
                                }
                            } catch (Throwable unused4) {
                            }
                        }
                    }
                    a01Var = this.f18028;
                    if (a01Var != null) {
                    }
                }
            }
        }
        return downloadInfo;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m10841(String str) {
        if (d43.m4371(getApplicationContext(), str, false)) {
            d43.m4244(getApplicationContext(), getString(R.string.magnet_link_copied), 1);
        } else {
            d43.m4315(getApplicationContext(), getString(R.string.magnet_link_not_copied), 1);
        }
    }
}
