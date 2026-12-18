package i;

import acr.browser.lightning.activity.HideElementFilterSourceActivity;
import acr.browser.lightning.activity.ManualFilterSourceActivity;
import acr.browser.lightning.activity.MyAppCompatActivity;
import acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity;
import acr.browser.lightning.database.HistoryDatabase;
import acr.browser.lightning.view.LightningView;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.os.Trace;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.collection.LruCache;
import androidx.fragment.app.Fragment;
import androidx.media3.ui.PlayerControlView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.motion.MaterialBackOrchestrator;
import com.google.android.material.search.SearchBar;
import com.google.android.material.textfield.TextInputLayout;
import com.google.android.material.timepicker.MaterialTimePicker;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.FolderPicker;
import idm.internet.download.manager.MainActivity;
import idm.internet.download.manager.MediaScannerService;
import idm.internet.download.manager.SavedPasswords;
import idm.internet.download.manager.TempFilesDeletionService;
import java.nio.MappedByteBuffer;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ym0 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16887;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f16888;

    public /* synthetic */ ym0(Object obj, int i2) {
        this.f16887 = i2;
        this.f16888 = obj;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    private final void m10155() {
        nn0 nn0Var = (nn0) this.f16888;
        synchronized (nn0Var.f10315) {
            if (nn0Var.f10317 == null) {
                return;
            }
            try {
                xn0 m7555 = nn0Var.m7555();
                int i2 = m7555.f16342;
                if (i2 == 2) {
                    synchronized (nn0Var.f10315) {
                    }
                }
                if (i2 != 0) {
                    throw new RuntimeException("fetchFonts result is not OK. (" + i2 + ")");
                }
                try {
                    Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                    hq hqVar = nn0Var.f10316;
                    Context context = nn0Var.f10313;
                    hqVar.getClass();
                    xn0[] xn0VarArr = {m7555};
                    LruCache lruCache = zv2.f17498;
                    Trace.beginSection(ji.m6280("TypefaceCompat.createFromFontInfo"));
                    try {
                        Typeface mo3555 = zv2.f17499.mo3555(context, xn0VarArr, 0);
                        Trace.endSection();
                        MappedByteBuffer m8534 = qe3.m8534(nn0Var.f10313, m7555.f16345);
                        if (m8534 == null || mo3555 == null) {
                            throw new RuntimeException("Unable to open file.");
                        }
                        try {
                            Trace.beginSection("EmojiCompat.MetadataRepo.create");
                            p7 p7Var = new p7(mo3555, b23.m3636(m8534));
                            Trace.endSection();
                            synchronized (nn0Var.f10315) {
                                qe3 qe3Var = nn0Var.f10317;
                                if (qe3Var != null) {
                                    qe3Var.mo3959(p7Var);
                                }
                            }
                            nn0Var.m7553();
                        } finally {
                        }
                    } finally {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } catch (Throwable th2) {
                synchronized (nn0Var.f10315) {
                    qe3 qe3Var2 = nn0Var.f10317;
                    if (qe3Var2 != null) {
                        qe3Var2.mo3960(th2);
                    }
                    nn0Var.m7553();
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        androidx.recyclerview.widget.m mVar;
        switch (this.f16887) {
            case 0:
                FolderPicker folderPicker = (FolderPicker) this.f16888;
                View findViewById = folderPicker.f17795.findViewById(R.id.action_file_chooser);
                if (findViewById != null) {
                    vl2 vl2Var = new vl2(folderPicker);
                    LinkedList linkedList = vl2Var.f15317;
                    Collections.addAll(linkedList, folderPicker.setColorsForDarkTheme(new p83(findViewById, folderPicker.getString(R.string.file_picker_help_note))));
                    vl2Var.f15314 = true;
                    vl2Var.f15313 = true;
                    vl2Var.f15315 = new mz(folderPicker, 20);
                    if (linkedList.isEmpty() || vl2Var.f15319) {
                        return;
                    }
                    vl2Var.f15319 = true;
                    vl2Var.m9720();
                    return;
                }
                return;
            case 1:
                m10155();
                return;
            case 2:
                ((Fragment) this.f16888).lambda$performCreateView$0();
                return;
            case 3:
                mVar = (HideElementFilterSourceActivity.FilterListAdapter) this.f16888;
                break;
            case 4:
                ((HistoryDatabase) this.f16888).lambda$initialize$0();
                return;
            case 5:
                rz0.O.remove(this.f16888);
                return;
            case 6:
                ((InputMethodManager) this.f16888).toggleSoftInput(2, 0);
                return;
            case 7:
                ((LightningView.HideElementLongPressAction) this.f16888).requestMenu();
                return;
            case 8:
                a51 a51Var = (a51) this.f16888;
                if (a51Var != null) {
                    a51Var.mo3328(null);
                    return;
                }
                return;
            case 9:
                ((MenuItem) this.f16888).collapseActionView();
                return;
            case 10:
                MainActivity.a aVar = (MainActivity.a) this.f16888;
                try {
                    rz0.m9084(aVar.getActivity(), R.id.custom);
                    t80.m9252().m9257().m7451(aVar.f17957.f18152);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 11:
                kg1 kg1Var = (kg1) this.f16888;
                mi1 mi1Var = kg1Var.f8419;
                StringBuilder sb = new StringBuilder();
                sb.append(kg1Var.f8423.getString(kg1Var.f8421 ? R.string.moving : R.string.copying));
                sb.append("!");
                mi1Var.setTitle(sb.toString());
                return;
            case 12:
                mVar = (ManualFilterSourceActivity.FilterListAdapter) this.f16888;
                break;
            case 13:
                ((MaterialButton) this.f16888).lambda$setOpticalCenterEnabled$5();
                return;
            case 14:
                MaterialTimePicker.m3099((MaterialTimePicker) this.f16888);
                return;
            case 15:
                ((MediaScannerService) this.f16888).m10822();
                return;
            case 16:
                ((MyAppCompatActivity) this.f16888).setNavigationTitle();
                return;
            case 17:
                ((MaterialBackOrchestrator) this.f16888).startListeningForBackCallbacksWithPriorityOverlay();
                return;
            case 18:
                PlayerControlView playerControlView = (PlayerControlView) this.f16888;
                float[] fArr = PlayerControlView.f1304;
                zm2 zm2Var = playerControlView.f1312;
                if (playerControlView.m2369() && playerControlView.f1333) {
                    TextView textView = playerControlView.f1314;
                    if (textView != null && !playerControlView.f1330) {
                        textView.setText(q23.m8334(playerControlView.f1347, playerControlView.f1346, 0L));
                    }
                    if (zm2Var != null) {
                        zm2Var.setPosition(0L);
                        zm2Var.setBufferedPosition(0L);
                    }
                    playerControlView.removeCallbacks(playerControlView.f1341);
                    return;
                }
                return;
            case 19:
                jy1 jy1Var = (jy1) this.f16888;
                n81 n81Var = jy1Var.f8043;
                if (jy1Var.f8046 == 0) {
                    jy1Var.f8048 = true;
                    n81Var.m7516(c81.ON_PAUSE);
                }
                if (jy1Var.f8045 == 0 && jy1Var.f8048) {
                    n81Var.m7516(c81.ON_STOP);
                    jy1Var.f8047 = true;
                    return;
                }
                return;
            case 20:
                SavedPasswords savedPasswords = (SavedPasswords) this.f16888;
                int i2 = SavedPasswords.f17984;
                d43.m4479(true);
                Context applicationContext = savedPasswords.getApplicationContext();
                kr2 kr2Var = DownloadService.f17625;
                if (rz0.m9012(applicationContext)) {
                    Intent intent = new Intent(applicationContext, (Class<?>) DownloadService.class);
                    intent.setAction("com.turbr00t.idm:action_refresh_credentials");
                    rz0.m9082(applicationContext, intent);
                    return;
                }
                return;
            case 21:
                SearchBar.m3039((SearchBar) this.f16888);
                return;
            case 22:
                ((EditText) this.f16888).requestFocus();
                return;
            case 23:
                ((ShortcutMenuStripSettingsActivity) this.f16888).lambda$onDestroy$2();
                return;
            case 24:
                SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) this.f16888;
                int[] iArr = SwipeRefreshLayout.f1561;
                swipeRefreshLayout.m2557();
                return;
            case 25:
                bl2 bl2Var = ((dl2) this.f16888).f4521;
                ViewParent parent = bl2Var.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(bl2Var);
                    return;
                }
                return;
            case 26:
                ((TempFilesDeletionService) this.f16888).m10833();
                return;
            case 27:
                ((TextInputLayout) this.f16888).lambda$onGlobalLayout$1();
                return;
            case 28:
                p7.m8078().m8121((fr2) this.f16888);
                return;
            default:
                jr2 jr2Var = (jr2) this.f16888;
                synchronized (jr2Var) {
                    if (!jr2Var.f7960 && jr2Var.f7966.f8545.m6134(jr2Var.f7962) == jr2Var) {
                        jr2Var.f7966.f8540.add(jr2Var.f7962.toUpperCase(Locale.ROOT));
                    }
                    if (!jr2Var.f7966.f8545.m6132(jr2Var, jr2Var.f7962) || jr2Var.f7960) {
                        return;
                    }
                    DownloadInfo downloadInfo = jr2Var.f7964;
                    long j = jr2Var.f7959;
                    downloadInfo.getUUID();
                    SystemClock.elapsedRealtime();
                    jr2Var.f7966.m6600(downloadInfo, j);
                    return;
                }
        }
        mVar.notifyDataSetChanged();
    }
}
