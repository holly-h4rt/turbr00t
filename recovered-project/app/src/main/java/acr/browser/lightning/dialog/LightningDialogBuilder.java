package acr.browser.lightning.dialog;

import acr.browser.lightning.activity.MainActivity;
import acr.browser.lightning.activity.SettingsActivity;
import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.bus.BookmarkEvents;
import acr.browser.lightning.bus.BrowserEvents;
import acr.browser.lightning.constant.BookmarkPage;
import acr.browser.lightning.database.BookMarkItem;
import acr.browser.lightning.database.BookmarkManager;
import acr.browser.lightning.database.HistoryDatabase;
import acr.browser.lightning.dialog.BrowserDialog;
import acr.browser.lightning.dialog.LightningDialogBuilder;
import acr.browser.lightning.view.DismissListener;
import acr.browser.lightning.view.FileNameView;
import acr.browser.lightning.view.IBookMarkListener;
import acr.browser.lightning.view.IDMDownloadListener;
import acr.browser.lightning.view.LightningView;
import android.app.Activity;
import android.app.Dialog;
import android.content.ComponentCallbacks2;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import com.aspsine.multithreaddownload.core.Pair;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.aspsine.multithreaddownload.util.BrowserElementLongPressMenuOptionInfo;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import com.aspsine.multithreaddownload.util.Resume;
import com.rengwuxian.materialedittext.MaterialAutoCompleteTextView;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import i.ae0;
import i.b40;
import i.bb1;
import i.c01;
import i.ce0;
import i.d;
import i.d43;
import i.du2;
import i.ei1;
import i.f30;
import i.k4;
import i.li1;
import i.lx0;
import i.m30;
import i.mi1;
import i.n9;
import i.oi;
import i.ol;
import i.ox0;
import i.p7;
import i.q81;
import i.r81;
import i.rh1;
import i.rz0;
import i.s81;
import i.t80;
import i.t81;
import i.ti;
import i.u02;
import i.u81;
import i.v81;
import i.vw0;
import i.w81;
import idm.internet.download.manager.AppSettingInfo;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.FolderPicker;
import idm.internet.download.manager.MediaScannerService;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import javax.inject.Inject;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class LightningDialogBuilder {
    final AtomicInteger googleLensAppAvailable = new AtomicInteger(-1);

    @Inject
    BookmarkManager mBookmarkManager;

    @Inject
    ol mEventBus;

    @Inject
    HistoryDatabase mHistoryDatabase;

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$1 */
    /* loaded from: classes.dex */
    public class AnonymousClass1 extends BrowserDialog.Item {
        final /* synthetic */ BookMarkItem val$item;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i2, BookMarkItem bookMarkItem) {
            super(i2);
            r3 = bookMarkItem;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            LightningDialogBuilder.this.mEventBus.m7683(new BrowserEvents.OpenUrlInNewTab(r3.getUrl(), BrowserEvents.OpenUrlInNewTab.Location.NEW_TAB).setCloseDrawer(false));
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$10 */
    /* loaded from: classes.dex */
    public class AnonymousClass10 extends BrowserDialog.Item {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ BookMarkItem val$item;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass10(int i2, Activity activity, BookMarkItem bookMarkItem) {
            super(i2);
            this.val$activity = activity;
            this.val$item = bookMarkItem;
        }

        public /* synthetic */ void lambda$onClick$0(BookMarkItem bookMarkItem, mi1 mi1Var, m30 m30Var) {
            LightningDialogBuilder.this.mBookmarkManager.deleteFolder(bookMarkItem.getTitle(), false);
            LightningDialogBuilder.this.mEventBus.m7683(new BookmarkEvents.Deleted(bookMarkItem));
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            ei1 title = new ei1(this.val$activity).canceledOnTouchOutside(false).title(R.string.confirm);
            Activity activity = this.val$activity;
            title.content(activity.getString(R.string.q_confirm_x, activity.getString(R.string.dialog_remove_folder))).positiveText(R.string.yes).negativeText(R.string.no).onPositive(new a(this, this.val$item, 0)).show();
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$11 */
    /* loaded from: classes.dex */
    public class AnonymousClass11 extends BrowserDialog.Item {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ BookMarkItem val$item;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass11(int i2, Activity activity, BookMarkItem bookMarkItem) {
            super(i2);
            this.val$activity = activity;
            this.val$item = bookMarkItem;
        }

        public /* synthetic */ void lambda$onClick$0(BookMarkItem bookMarkItem, mi1 mi1Var, m30 m30Var) {
            LightningDialogBuilder.this.mBookmarkManager.deleteFolder(bookMarkItem.getTitle(), true);
            LightningDialogBuilder.this.mEventBus.m7683(new BookmarkEvents.Deleted(bookMarkItem));
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            ei1 title = new ei1(this.val$activity).canceledOnTouchOutside(false).title(R.string.confirm);
            Activity activity = this.val$activity;
            title.content(activity.getString(R.string.q_confirm_x, activity.getString(R.string.dialog_remove_folder_and_bookmarks))).positiveText(R.string.yes).negativeText(R.string.no).onPositive(new a(this, this.val$item, 1)).show();
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$12 */
    /* loaded from: classes.dex */
    public class AnonymousClass12 implements BrowserDialog.EditorListener {
        final /* synthetic */ BookMarkItem val$item;

        public AnonymousClass12(BookMarkItem bookMarkItem) {
            r2 = bookMarkItem;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.EditorListener
        public void onClick(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            String title = r2.getTitle();
            BookMarkItem bookMarkItem = new BookMarkItem();
            bookMarkItem.setUuid(d43.m4429(r2.getUuid(), UUID.randomUUID().toString()));
            bookMarkItem.setOrder(r2.getOrder());
            bookMarkItem.setFolderOrder(r2.getFolderOrder());
            bookMarkItem.setTitle(str);
            bookMarkItem.setUrl("folder://" + str);
            bookMarkItem.setFolder(r2.getFolder());
            bookMarkItem.setIsFolder(true);
            bookMarkItem.setModifiedDate(System.currentTimeMillis());
            LightningDialogBuilder.this.mBookmarkManager.renameFolder(title, str);
            LightningDialogBuilder.this.mEventBus.m7683(new BookmarkEvents.BookmarkChanged(r2, bookMarkItem));
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$13 */
    /* loaded from: classes.dex */
    public class AnonymousClass13 extends BrowserDialog.Item {
        final /* synthetic */ LightningView.HideElementLongPressAction val$hideElementAction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass13(String str, int i2, boolean z, LightningView.HideElementLongPressAction hideElementLongPressAction) {
            super(str, i2, z);
            r4 = hideElementLongPressAction;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            LightningView.HideElementLongPressAction hideElementLongPressAction = r4;
            if (hideElementLongPressAction != null) {
                hideElementLongPressAction.block();
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$14 */
    /* loaded from: classes.dex */
    public class AnonymousClass14 extends BrowserDialog.Item {
        final /* synthetic */ LightningView.HideElementLongPressAction val$hideElementAction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass14(String str, int i2, boolean z, LightningView.HideElementLongPressAction hideElementLongPressAction) {
            super(str, i2, z);
            r4 = hideElementLongPressAction;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            LightningView.HideElementLongPressAction hideElementLongPressAction = r4;
            if (hideElementLongPressAction != null) {
                hideElementLongPressAction.run();
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$15 */
    /* loaded from: classes.dex */
    public class AnonymousClass15 extends bb1 {
        private DownloadInfo downloadInfo;
        private lx0 idmFile;
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ String val$currentPageUrl;
        final /* synthetic */ du2 val$downloadDirectoryAndFileName;
        final /* synthetic */ String val$ext;
        final /* synthetic */ String val$imageUrl;
        final /* synthetic */ String val$userAgent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass15(c01 c01Var, String str, du2 du2Var, String str2, Activity activity, String str3, String str4) {
            super(c01Var);
            r3 = str;
            r4 = du2Var;
            r5 = str2;
            r6 = activity;
            r7 = str3;
            r8 = str4;
        }

        @Override // i.xg0
        public Void doInBackground() {
            lx0 lx0Var;
            int indexOf = r3.indexOf(",");
            String str = r3;
            if (indexOf != -1) {
                str = str.substring(indexOf + 1);
            }
            byte[] decode = Base64.decode(str, 0);
            if (TextUtils.isEmpty((CharSequence) r4.f4619)) {
                lx0Var = new lx0((String) r4.f4618, ((String) r4.f4617) + "." + r5);
            } else {
                lx0Var = new lx0((String) r4.f4618, ((String) r4.f4617) + "." + ((String) r4.f4619));
            }
            this.idmFile = lx0Var;
            try {
                if (lx0Var.m7014()) {
                    this.idmFile = new lx0(this.idmFile.f9191.getParentFile().getAbsolutePath(), d43.m4545(this.idmFile.f9191.getParentFile().getAbsolutePath(), this.idmFile.f9191.getName()));
                }
                if (!this.idmFile.m7041(decode)) {
                    throw new Exception(r6.getString(R.string.some_error_occurred));
                }
                DownloadInfo defaultLimits = new DownloadInfo(true).setDir(this.idmFile.f9191.getParentFile().getAbsolutePath()).setUri("blob:" + this.idmFile.f9191.getName()).setName(this.idmFile.f9191.getName()).setReferer(r7).setUseReferer(1).setType(5).setResume(Resume.NO).setUserAgent(r8).setProxy(d43.m4567(r6.getApplicationContext()).f11258).setMaxRetries(d43.m4561(r6.getApplicationContext(), false).f11026).setRetry(d43.m4561(r6.getApplicationContext(), false).f11024).setWifiOnly(false).setCompletedOn(System.currentTimeMillis()).setLength(this.idmFile.m7021(false)).setThreadnum(1, true).setDefaultLimits(r6.getApplicationContext());
                this.downloadInfo = defaultLimits;
                d43.m4227(defaultLimits);
                this.downloadInfo.finished();
                ArrayList arrayList = new ArrayList();
                arrayList.add(new ThreadInfo(this.downloadInfo.getLength(), this.downloadInfo.getLength(), this.downloadInfo.getUUID(), 0));
                t80.m9252().m9257().m7422(this.downloadInfo, arrayList);
                return null;
            } catch (Throwable th) {
                lx0 lx0Var2 = new lx0(this.idmFile.f9191.getParentFile());
                if (!lx0Var2.m7014()) {
                    throw new Exception(r6.getString(R.string.dir_not_found));
                }
                if (lx0Var2.m7005()) {
                    throw th;
                }
                throw new Exception(r6.getString(R.string.permission_denied));
            }
        }

        @Override // i.bb1
        public void onSuccess2(Void r4) {
            rz0.m9082(r6.getApplicationContext(), new Intent(r6.getApplicationContext(), (Class<?>) MediaScannerService.class).setAction("com.turbr00t.idm:action_media_scanner").putExtra("path", this.idmFile.f9191.getAbsolutePath()));
            if (d43.m4567(r6.getApplicationContext()).f11043 && !d43.m4567(r6.getApplicationContext()).f11031 && !d43.m4567(r6.getApplicationContext()).f11039) {
                rz0.m9060(r6, this.downloadInfo);
            }
            if (d43.m4567(r6.getApplicationContext()).f11030) {
                return;
            }
            d43.m4244(r6.getApplicationContext(), r6.getString(R.string.downloading_image), 1);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$16 */
    /* loaded from: classes.dex */
    public class AnonymousClass16 implements ae0 {
        final /* synthetic */ MaterialEditText val$location;

        public AnonymousClass16(MaterialEditText materialEditText) {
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
            p7.m8078().m8122(new b(0, charSequence));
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
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$17 */
    /* loaded from: classes.dex */
    public class AnonymousClass17 extends DismissListener {
        final /* synthetic */ Activity val$activity;

        public AnonymousClass17(Activity activity) {
            r2 = activity;
        }

        @Override // acr.browser.lightning.view.DismissListener
        public void onDialogDismiss(DialogInterface dialogInterface) {
            ComponentCallbacks2 componentCallbacks2 = r2;
            if (componentCallbacks2 instanceof vw0) {
                ((vw0) componentCallbacks2).setActivityResultListener(null);
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$18 */
    /* loaded from: classes.dex */
    public class AnonymousClass18 extends BrowserDialog.Item {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ String val$currentPageUrl;
        final /* synthetic */ String val$title;
        final /* synthetic */ String val$url;
        final /* synthetic */ boolean val$useProxy;
        final /* synthetic */ String val$userAgent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass18(String str, int i2, Activity activity, String str2, String str3, String str4, boolean z, String str5) {
            super(str, i2);
            r4 = activity;
            r5 = str2;
            r6 = str3;
            r7 = str4;
            r8 = z;
            r9 = str5;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            rz0.m9029(r4, r5, r6, r7, r8, true, r9, false, null, null, null, null);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$19 */
    /* loaded from: classes.dex */
    public class AnonymousClass19 extends BrowserDialog.Item {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ String val$currentPageUrl;
        final /* synthetic */ boolean val$incognito;
        final /* synthetic */ LightningView val$lightningView;
        final /* synthetic */ String val$title;
        final /* synthetic */ String val$url;
        final /* synthetic */ boolean val$useProxy;
        final /* synthetic */ String val$userAgent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass19(String str, int i2, Activity activity, boolean z, String str2, String str3, String str4, String str5, LightningView lightningView, boolean z2) {
            super(str, i2);
            this.val$activity = activity;
            this.val$incognito = z;
            this.val$url = str2;
            this.val$currentPageUrl = str3;
            this.val$userAgent = str4;
            this.val$title = str5;
            this.val$lightningView = lightningView;
            this.val$useProxy = z2;
        }

        public /* synthetic */ void lambda$onClick$0(String str, LightningView lightningView, Pair pair) {
            LightningDialogBuilder.this.mEventBus.m7683(new BrowserEvents.OpenUrlInNewTab(d43.m4429(pair != null ? (CharSequence) pair.getValue() : null, str)).setCallerTabId(lightningView != null ? lightningView.getId() : -1));
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            Activity activity = this.val$activity;
            boolean z = this.val$incognito;
            String str = this.val$url;
            String str2 = this.val$currentPageUrl;
            String str3 = this.val$userAgent;
            u02 u02Var = u02.other;
            String str4 = this.val$title;
            LightningView lightningView = this.val$lightningView;
            c cVar = new c(this, str, lightningView, 0);
            IDMDownloadListener downloadListener = lightningView != null ? lightningView.getDownloadListener() : null;
            LightningView lightningView2 = this.val$lightningView;
            idm.internet.download.manager.a.m10877(lightningView2 != null ? lightningView2.getAdblock() : null, downloadListener, activity, null, cVar, u02Var, str, str2, null, str3, null, str4, null, z, false, true, false, this.val$useProxy, false);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$2 */
    /* loaded from: classes.dex */
    public class AnonymousClass2 extends BrowserDialog.Item {
        final /* synthetic */ BookMarkItem val$item;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i2, BookMarkItem bookMarkItem) {
            super(i2);
            r3 = bookMarkItem;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            LightningDialogBuilder.this.mEventBus.m7683(new BrowserEvents.OpenUrlInNewTab(r3.getUrl(), BrowserEvents.OpenUrlInNewTab.Location.BACKGROUND).setCloseDrawer(false));
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$20 */
    /* loaded from: classes.dex */
    public class AnonymousClass20 extends BrowserDialog.Item {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ String val$currentPageUrl;
        final /* synthetic */ boolean val$incognito;
        final /* synthetic */ LightningView val$lightningView;
        final /* synthetic */ String val$title;
        final /* synthetic */ String val$url;
        final /* synthetic */ boolean val$useProxy;
        final /* synthetic */ String val$userAgent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass20(String str, int i2, CharSequence charSequence, Activity activity, boolean z, String str2, String str3, String str4, String str5, LightningView lightningView, boolean z2) {
            super(str, i2, charSequence);
            this.val$activity = activity;
            this.val$incognito = z;
            this.val$url = str2;
            this.val$currentPageUrl = str3;
            this.val$userAgent = str4;
            this.val$title = str5;
            this.val$lightningView = lightningView;
            this.val$useProxy = z2;
        }

        public /* synthetic */ void lambda$onClick$0(String str, LightningView lightningView, Pair pair) {
            LightningDialogBuilder.this.mEventBus.m7683(new BrowserEvents.OpenUrlInNewTab(d43.m4429(pair != null ? (CharSequence) pair.getValue() : null, str)).setCallerTabId(lightningView != null ? lightningView.getId() : -1));
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            Activity activity = this.val$activity;
            boolean z = this.val$incognito;
            String str = this.val$url;
            String str2 = this.val$currentPageUrl;
            String str3 = this.val$userAgent;
            u02 u02Var = u02.other;
            String str4 = this.val$title;
            LightningView lightningView = this.val$lightningView;
            c cVar = new c(this, str, lightningView, 1);
            IDMDownloadListener downloadListener = lightningView != null ? lightningView.getDownloadListener() : null;
            LightningView lightningView2 = this.val$lightningView;
            idm.internet.download.manager.a.m10877(lightningView2 != null ? lightningView2.getAdblock() : null, downloadListener, activity, null, cVar, u02Var, str, str2, null, str3, null, str4, null, z, false, true, false, this.val$useProxy, true);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$21 */
    /* loaded from: classes.dex */
    public class AnonymousClass21 extends BrowserDialog.Item {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ String val$url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass21(String str, int i2, Activity activity, String str2) {
            super(str, i2);
            r4 = activity;
            r5 = str2;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            try {
                rz0.m9030((c01) r4, Intent.parseUri(r5, 1), true, null);
            } catch (Throwable th) {
                d43.m4243(r4, th);
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$22 */
    /* loaded from: classes.dex */
    public class AnonymousClass22 extends BrowserDialog.Item {
        final /* synthetic */ LightningView val$lightningView;
        final /* synthetic */ String val$url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass22(String str, int i2, String str2, LightningView lightningView) {
            super(str, i2);
            r4 = str2;
            r5 = lightningView;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            ol olVar = LightningDialogBuilder.this.mEventBus;
            BrowserEvents.OpenUrlInNewTab openUrlInNewTab = new BrowserEvents.OpenUrlInNewTab(r4);
            LightningView lightningView = r5;
            olVar.m7683(openUrlInNewTab.setCallerTabId(lightningView != null ? lightningView.getId() : -1));
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$23 */
    /* loaded from: classes.dex */
    public class AnonymousClass23 extends BrowserDialog.Item {
        final /* synthetic */ LightningView val$lightningView;
        final /* synthetic */ String val$url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass23(String str, int i2, String str2, LightningView lightningView) {
            super(str, i2);
            r4 = str2;
            r5 = lightningView;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            ol olVar = LightningDialogBuilder.this.mEventBus;
            BrowserEvents.OpenUrlInNewTab openUrlInNewTab = new BrowserEvents.OpenUrlInNewTab(r4, BrowserEvents.OpenUrlInNewTab.Location.BACKGROUND);
            LightningView lightningView = r5;
            olVar.m7683(openUrlInNewTab.setCallerTabId(lightningView != null ? lightningView.getId() : -1));
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$24 */
    /* loaded from: classes.dex */
    public class AnonymousClass24 extends BrowserDialog.Item {
        final /* synthetic */ LightningView val$lightningView;
        final /* synthetic */ String val$url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass24(String str, int i2, boolean z, String str2, LightningView lightningView) {
            super(str, i2, z);
            r5 = str2;
            r6 = lightningView;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            ol olVar = LightningDialogBuilder.this.mEventBus;
            BrowserEvents.OpenUrlInNewTab openUrlInNewTab = new BrowserEvents.OpenUrlInNewTab(r5, BrowserEvents.OpenUrlInNewTab.Location.INCOGNITO);
            LightningView lightningView = r6;
            olVar.m7683(openUrlInNewTab.setCallerTabId(lightningView != null ? lightningView.getId() : -1));
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$25 */
    /* loaded from: classes.dex */
    public class AnonymousClass25 extends BrowserDialog.Item {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ String val$title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass25(String str, int i2, boolean z, Activity activity, String str2) {
            super(str, i2, z);
            r5 = activity;
            r6 = str2;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            boolean m4371 = d43.m4371(r5, r6, false);
            Activity activity = r5;
            d43.m4244(activity, activity.getString(m4371 ? R.string.message_text_copied : R.string.unable_to_copy_text), 1);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$26 */
    /* loaded from: classes.dex */
    public class AnonymousClass26 extends BrowserDialog.Item {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ String val$url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass26(String str, int i2, boolean z, Activity activity, String str2) {
            super(str, i2, z);
            r5 = activity;
            r6 = str2;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            boolean m4371 = d43.m4371(r5, r6, false);
            Activity activity = r5;
            d43.m4244(activity, activity.getString(m4371 ? R.string.message_link_copied : R.string.unable_to_copy_text), 1);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$27 */
    /* loaded from: classes.dex */
    public class AnonymousClass27 extends BrowserDialog.Item {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ String val$title;
        final /* synthetic */ String val$url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass27(String str, int i2, boolean z, Activity activity, String str2, String str3) {
            super(str, i2, z);
            r5 = activity;
            r6 = str2;
            r7 = str3;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            d43.m4235(r5, r6, r7, false);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$28 */
    /* loaded from: classes.dex */
    public class AnonymousClass28 extends BrowserDialog.Item {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ String val$currentPageUrl;
        final /* synthetic */ n9 val$dataImageDownloadRunner;
        final /* synthetic */ String val$imageUrl;
        final /* synthetic */ boolean val$incognito;
        final /* synthetic */ LightningView val$lightningView;
        final /* synthetic */ String val$title;
        final /* synthetic */ boolean val$useProxy;
        final /* synthetic */ String val$userAgent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass28(String str, int i2, Activity activity, boolean z, String str2, String str3, String str4, String str5, n9 n9Var, LightningView lightningView, boolean z2) {
            super(str, i2);
            this.val$activity = activity;
            this.val$incognito = z;
            this.val$imageUrl = str2;
            this.val$currentPageUrl = str3;
            this.val$userAgent = str4;
            this.val$title = str5;
            this.val$dataImageDownloadRunner = n9Var;
            this.val$lightningView = lightningView;
            this.val$useProxy = z2;
        }

        public /* synthetic */ void lambda$onClick$0(String str, LightningView lightningView, Pair pair) {
            LightningDialogBuilder.this.mEventBus.m7683(new BrowserEvents.OpenUrlInNewTab(d43.m4429(pair != null ? (CharSequence) pair.getValue() : null, str)).setCallerTabId(lightningView != null ? lightningView.getId() : -1));
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            Activity activity = this.val$activity;
            boolean z = this.val$incognito;
            String str = this.val$imageUrl;
            String str2 = this.val$currentPageUrl;
            String str3 = this.val$userAgent;
            u02 u02Var = u02.image;
            String str4 = this.val$title;
            n9 n9Var = this.val$dataImageDownloadRunner;
            LightningView lightningView = this.val$lightningView;
            idm.internet.download.manager.a.m10877(null, lightningView != null ? lightningView.getDownloadListener() : null, activity, n9Var, new c(this, str, lightningView, 2), u02Var, str, str2, null, str3, null, str4, null, z, false, true, false, this.val$useProxy, false);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$29 */
    /* loaded from: classes.dex */
    public class AnonymousClass29 extends BrowserDialog.Item {
        final /* synthetic */ String val$imageUrl;
        final /* synthetic */ LightningView val$lightningView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass29(String str, int i2, String str2, LightningView lightningView) {
            super(str, i2);
            r4 = str2;
            r5 = lightningView;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            ol olVar = LightningDialogBuilder.this.mEventBus;
            BrowserEvents.OpenUrlInNewTab openUrlInNewTab = new BrowserEvents.OpenUrlInNewTab(r4);
            LightningView lightningView = r5;
            olVar.m7683(openUrlInNewTab.setCallerTabId(lightningView != null ? lightningView.getId() : -1));
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$3 */
    /* loaded from: classes.dex */
    public class AnonymousClass3 extends BrowserDialog.Item {
        final /* synthetic */ BookMarkItem val$item;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(int i2, boolean z, BookMarkItem bookMarkItem) {
            super(i2, z);
            r4 = bookMarkItem;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            LightningDialogBuilder.this.mEventBus.m7683(new BrowserEvents.OpenUrlInNewTab(r4.getUrl(), BrowserEvents.OpenUrlInNewTab.Location.INCOGNITO).setCloseDrawer(false));
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$30 */
    /* loaded from: classes.dex */
    public class AnonymousClass30 extends BrowserDialog.Item {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ n9 val$dataImageDownloadRunner;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass30(String str, int i2, n9 n9Var, Activity activity) {
            super(str, i2);
            r4 = n9Var;
            r5 = activity;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            try {
                r4.mo1159(null);
            } catch (Throwable th) {
                d43.m4315(r5.getApplicationContext(), th.getMessage(), 1);
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$31 */
    /* loaded from: classes.dex */
    public class AnonymousClass31 extends BrowserDialog.Item {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ String val$imageUrl;
        final /* synthetic */ boolean val$incognito;
        final /* synthetic */ LightningView val$lightningView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass31(String str, int i2, boolean z, Activity activity, boolean z2, String str2, LightningView lightningView) {
            super(str, i2, z);
            r5 = activity;
            r6 = z2;
            r7 = str2;
            r8 = lightningView;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            ol olVar = LightningDialogBuilder.this.mEventBus;
            BrowserEvents.OpenUrlInNewTab openUrlInNewTab = new BrowserEvents.OpenUrlInNewTab(d43.m4567(r5).m7894(r6) + URLEncoder.encode(r7), BrowserEvents.OpenUrlInNewTab.Location.NEW_TAB);
            LightningView lightningView = r8;
            olVar.m7683(openUrlInNewTab.setCallerTabId(lightningView != null ? lightningView.getId() : -1));
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$32 */
    /* loaded from: classes.dex */
    public class AnonymousClass32 extends BrowserDialog.Item {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ String val$imageUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass32(String str, int i2, Activity activity, String str2) {
            super(str, i2);
            r4 = activity;
            r5 = str2;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            boolean m4371 = d43.m4371(r4, r5, false);
            Activity activity = r4;
            d43.m4244(activity, activity.getString(m4371 ? R.string.message_link_copied : R.string.unable_to_copy_text), 1);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$33 */
    /* loaded from: classes.dex */
    public class AnonymousClass33 extends BrowserDialog.Item {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ String val$imageUrl;
        final /* synthetic */ String val$title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass33(String str, int i2, Activity activity, String str2, String str3) {
            super(str, i2);
            r4 = activity;
            r5 = str2;
            r6 = str3;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            d43.m4235(r4, r5, r6, false);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$34 */
    /* loaded from: classes.dex */
    public class AnonymousClass34 extends BrowserDialog.Item {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ String val$imageUrl;
        final /* synthetic */ String val$userAgent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass34(String str, int i2, Activity activity, String str2, String str3) {
            super(str, i2);
            r4 = activity;
            r5 = str2;
            r6 = str3;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            rz0.m9075(r4, r5, r6, null);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$35 */
    /* loaded from: classes.dex */
    public class AnonymousClass35 extends BrowserDialog.Item {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ String val$imageUrl;
        final /* synthetic */ String val$userAgent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass35(String str, int i2, boolean z, Activity activity, String str2, String str3) {
            super(str, i2, z);
            r5 = activity;
            r6 = str2;
            r7 = str3;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            rz0.m9075(r5, r6, r7, "com.google.android.googlequicksearchbox");
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$36 */
    /* loaded from: classes.dex */
    public class AnonymousClass36 extends BrowserDialog.Item {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ String val$referer;
        final /* synthetic */ String val$title;
        final /* synthetic */ String val$url;
        final /* synthetic */ boolean val$useProxy;
        final /* synthetic */ String val$userAgent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass36(String str, int i2, Activity activity, String str2, String str3, String str4, boolean z, String str5) {
            super(str, i2);
            r4 = activity;
            r5 = str2;
            r6 = str3;
            r7 = str4;
            r8 = z;
            r9 = str5;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            rz0.m9029(r4, r5, r6, r7, r8, true, r9, false, null, null, null, null);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$37 */
    /* loaded from: classes.dex */
    public class AnonymousClass37 extends BrowserDialog.Item {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ boolean val$incognito;
        final /* synthetic */ LightningView val$lightningView;
        final /* synthetic */ String val$referer;
        final /* synthetic */ String val$title;
        final /* synthetic */ String val$url;
        final /* synthetic */ boolean val$useProxy;
        final /* synthetic */ String val$userAgent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass37(String str, int i2, Activity activity, boolean z, String str2, String str3, String str4, String str5, LightningView lightningView, boolean z2) {
            super(str, i2);
            this.val$activity = activity;
            this.val$incognito = z;
            this.val$url = str2;
            this.val$referer = str3;
            this.val$userAgent = str4;
            this.val$title = str5;
            this.val$lightningView = lightningView;
            this.val$useProxy = z2;
        }

        public /* synthetic */ void lambda$onClick$0(String str, LightningView lightningView, Pair pair) {
            LightningDialogBuilder.this.mEventBus.m7683(new BrowserEvents.OpenUrlInNewTab(d43.m4429(pair != null ? (CharSequence) pair.getValue() : null, str)).setCallerTabId(lightningView != null ? lightningView.getId() : -1));
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            Activity activity = this.val$activity;
            boolean z = this.val$incognito;
            String str = this.val$url;
            String str2 = this.val$referer;
            String str3 = this.val$userAgent;
            u02 u02Var = u02.other;
            String str4 = this.val$title;
            LightningView lightningView = this.val$lightningView;
            c cVar = new c(this, str, lightningView, 3);
            IDMDownloadListener downloadListener = lightningView != null ? lightningView.getDownloadListener() : null;
            LightningView lightningView2 = this.val$lightningView;
            idm.internet.download.manager.a.m10877(lightningView2 != null ? lightningView2.getAdblock() : null, downloadListener, activity, null, cVar, u02Var, str, str2, null, str3, null, str4, null, z, false, true, false, this.val$useProxy, false);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$38 */
    /* loaded from: classes.dex */
    public class AnonymousClass38 extends BrowserDialog.Item {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ boolean val$incognito;
        final /* synthetic */ LightningView val$lightningView;
        final /* synthetic */ String val$referer;
        final /* synthetic */ String val$title;
        final /* synthetic */ String val$url;
        final /* synthetic */ boolean val$useProxy;
        final /* synthetic */ String val$userAgent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass38(String str, int i2, CharSequence charSequence, Activity activity, boolean z, String str2, String str3, String str4, String str5, LightningView lightningView, boolean z2) {
            super(str, i2, charSequence);
            this.val$activity = activity;
            this.val$incognito = z;
            this.val$url = str2;
            this.val$referer = str3;
            this.val$userAgent = str4;
            this.val$title = str5;
            this.val$lightningView = lightningView;
            this.val$useProxy = z2;
        }

        public /* synthetic */ void lambda$onClick$0(String str, LightningView lightningView, Pair pair) {
            LightningDialogBuilder.this.mEventBus.m7683(new BrowserEvents.OpenUrlInNewTab(d43.m4429(pair != null ? (CharSequence) pair.getValue() : null, str)).setCallerTabId(lightningView != null ? lightningView.getId() : -1));
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            Activity activity = this.val$activity;
            boolean z = this.val$incognito;
            String str = this.val$url;
            String str2 = this.val$referer;
            String str3 = this.val$userAgent;
            u02 u02Var = u02.other;
            String str4 = this.val$title;
            LightningView lightningView = this.val$lightningView;
            c cVar = new c(this, str, lightningView, 4);
            IDMDownloadListener downloadListener = lightningView != null ? lightningView.getDownloadListener() : null;
            LightningView lightningView2 = this.val$lightningView;
            idm.internet.download.manager.a.m10877(lightningView2 != null ? lightningView2.getAdblock() : null, downloadListener, activity, null, cVar, u02Var, str, str2, null, str3, null, str4, null, z, false, true, false, this.val$useProxy, true);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$39 */
    /* loaded from: classes.dex */
    public class AnonymousClass39 extends BrowserDialog.Item {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ String val$url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass39(String str, int i2, Activity activity, String str2) {
            super(str, i2);
            r4 = activity;
            r5 = str2;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            try {
                rz0.m9030((c01) r4, Intent.parseUri(r5, 1), true, null);
            } catch (Throwable th) {
                d43.m4243(r4, th);
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$4 */
    /* loaded from: classes.dex */
    public class AnonymousClass4 extends BrowserDialog.Item {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ BookMarkItem val$item;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(int i2, Activity activity, BookMarkItem bookMarkItem) {
            super(i2);
            r3 = activity;
            r4 = bookMarkItem;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            boolean m4371 = d43.m4371(r3, r4.getUrl(), false);
            Activity activity = r3;
            d43.m4244(activity, activity.getString(m4371 ? R.string.message_link_copied : R.string.unable_to_copy_text), 1);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$40 */
    /* loaded from: classes.dex */
    public class AnonymousClass40 extends BrowserDialog.Item {
        final /* synthetic */ LightningView val$lightningView;
        final /* synthetic */ String val$url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass40(String str, int i2, String str2, LightningView lightningView) {
            super(str, i2);
            r4 = str2;
            r5 = lightningView;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            ol olVar = LightningDialogBuilder.this.mEventBus;
            BrowserEvents.OpenUrlInNewTab openUrlInNewTab = new BrowserEvents.OpenUrlInNewTab(r4);
            LightningView lightningView = r5;
            olVar.m7683(openUrlInNewTab.setCallerTabId(lightningView != null ? lightningView.getId() : -1));
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$41 */
    /* loaded from: classes.dex */
    public class AnonymousClass41 extends BrowserDialog.Item {
        final /* synthetic */ LightningView val$lightningView;
        final /* synthetic */ String val$url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass41(String str, int i2, String str2, LightningView lightningView) {
            super(str, i2);
            r4 = str2;
            r5 = lightningView;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            ol olVar = LightningDialogBuilder.this.mEventBus;
            BrowserEvents.OpenUrlInNewTab openUrlInNewTab = new BrowserEvents.OpenUrlInNewTab(r4, BrowserEvents.OpenUrlInNewTab.Location.BACKGROUND);
            LightningView lightningView = r5;
            olVar.m7683(openUrlInNewTab.setCallerTabId(lightningView != null ? lightningView.getId() : -1));
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$42 */
    /* loaded from: classes.dex */
    public class AnonymousClass42 extends BrowserDialog.Item {
        final /* synthetic */ LightningView val$lightningView;
        final /* synthetic */ String val$url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass42(String str, int i2, boolean z, String str2, LightningView lightningView) {
            super(str, i2, z);
            r5 = str2;
            r6 = lightningView;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            ol olVar = LightningDialogBuilder.this.mEventBus;
            BrowserEvents.OpenUrlInNewTab openUrlInNewTab = new BrowserEvents.OpenUrlInNewTab(r5, BrowserEvents.OpenUrlInNewTab.Location.INCOGNITO);
            LightningView lightningView = r6;
            olVar.m7683(openUrlInNewTab.setCallerTabId(lightningView != null ? lightningView.getId() : -1));
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$43 */
    /* loaded from: classes.dex */
    public class AnonymousClass43 extends BrowserDialog.Item {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ String val$title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass43(String str, int i2, boolean z, Activity activity, String str2) {
            super(str, i2, z);
            r5 = activity;
            r6 = str2;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            boolean m4371 = d43.m4371(r5, r6, false);
            Activity activity = r5;
            d43.m4244(activity, activity.getString(m4371 ? R.string.message_text_copied : R.string.unable_to_copy_text), 1);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$44 */
    /* loaded from: classes.dex */
    public class AnonymousClass44 extends BrowserDialog.Item {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ String val$url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass44(String str, int i2, Activity activity, String str2) {
            super(str, i2);
            r4 = activity;
            r5 = str2;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            boolean m4371 = d43.m4371(r4, r5, false);
            Activity activity = r4;
            d43.m4244(activity, activity.getString(m4371 ? R.string.message_link_copied : R.string.unable_to_copy_text), 1);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$45 */
    /* loaded from: classes.dex */
    public class AnonymousClass45 extends BrowserDialog.Item {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ String val$title;
        final /* synthetic */ String val$url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass45(String str, int i2, Activity activity, String str2, String str3) {
            super(str, i2);
            r4 = activity;
            r5 = str2;
            r6 = str3;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            d43.m4235(r4, r5, r6, false);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$5 */
    /* loaded from: classes.dex */
    public class AnonymousClass5 extends BrowserDialog.Item {
        final /* synthetic */ BookMarkItem val$item;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(int i2, BookMarkItem bookMarkItem) {
            super(i2);
            r3 = bookMarkItem;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            if (LightningDialogBuilder.this.mBookmarkManager.deleteBookmark(r3)) {
                LightningDialogBuilder.this.mEventBus.m7683(new BookmarkEvents.Deleted(r3));
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$6 */
    /* loaded from: classes.dex */
    public class AnonymousClass6 extends BrowserDialog.Item {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ BookMarkItem val$item;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(int i2, Activity activity, BookMarkItem bookMarkItem) {
            super(i2);
            r3 = activity;
            r4 = bookMarkItem;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            LightningDialogBuilder.this.showViewBookmarkDialog(r3, r4);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$7 */
    /* loaded from: classes.dex */
    public class AnonymousClass7 extends BrowserDialog.Item {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ BookMarkItem val$item;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(int i2, Activity activity, BookMarkItem bookMarkItem) {
            super(i2);
            r3 = activity;
            r4 = bookMarkItem;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            LightningDialogBuilder.this.showEditBookmarkDialog(r3, r4, null);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$8 */
    /* loaded from: classes.dex */
    public class AnonymousClass8 implements li1 {
        final /* synthetic */ BookMarkItem val$item;

        public AnonymousClass8(BookMarkItem bookMarkItem) {
            r2 = bookMarkItem;
        }

        @Override // i.li1
        public void onClick(mi1 mi1Var, m30 m30Var) {
            LightningDialogBuilder.this.mEventBus.m7683(new BrowserEvents.OpenUrlInNewTab(r2.getUrl(), BrowserEvents.OpenUrlInNewTab.Location.NEW_TAB));
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.LightningDialogBuilder$9 */
    /* loaded from: classes.dex */
    public class AnonymousClass9 extends BrowserDialog.Item {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ BookMarkItem val$item;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass9(int i2, Activity activity, BookMarkItem bookMarkItem) {
            super(i2);
            r3 = activity;
            r4 = bookMarkItem;
        }

        @Override // acr.browser.lightning.dialog.BrowserDialog.Item
        public void onClick() {
            LightningDialogBuilder.this.showRenameFolderDialog(r3, r4);
        }
    }

    @Inject
    public LightningDialogBuilder() {
        BrowserApp.getAppComponent().inject(this);
    }

    private static void addHideElementItems(List<BrowserDialog.Item> list, LightningView.HideElementLongPressAction hideElementLongPressAction) {
        list.add(new BrowserDialog.Item("19", R.string.hide_element, hideElementLongPressAction != null) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.13
            final /* synthetic */ LightningView.HideElementLongPressAction val$hideElementAction;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass13(String str, int i2, boolean z, LightningView.HideElementLongPressAction hideElementLongPressAction2) {
                super(str, i2, z);
                r4 = hideElementLongPressAction2;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.Item
            public void onClick() {
                LightningView.HideElementLongPressAction hideElementLongPressAction2 = r4;
                if (hideElementLongPressAction2 != null) {
                    hideElementLongPressAction2.block();
                }
            }
        });
        list.add(new BrowserDialog.Item("20", R.string.hide_element_open_panel, hideElementLongPressAction2 != null) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.14
            final /* synthetic */ LightningView.HideElementLongPressAction val$hideElementAction;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass14(String str, int i2, boolean z, LightningView.HideElementLongPressAction hideElementLongPressAction2) {
                super(str, i2, z);
                r4 = hideElementLongPressAction2;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.Item
            public void onClick() {
                LightningView.HideElementLongPressAction hideElementLongPressAction2 = r4;
                if (hideElementLongPressAction2 != null) {
                    hideElementLongPressAction2.run();
                }
            }
        });
    }

    public static boolean lambda$openDrmProtectionHandlePicker$27(Activity activity, mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        ox0 m4567 = d43.m4567(activity);
        m4567.f11240 = i2;
        d43.m4566(d43.f4112).m7594(m4567.f11240, "drm_protected_video_handling");
        return false;
    }

    public static /* synthetic */ void lambda$showAddBookmarkDialog$10(MaterialAutoCompleteTextView materialAutoCompleteTextView, ArrayAdapter arrayAdapter, View view) {
        p7.m8078().m8118(new s81(materialAutoCompleteTextView, arrayAdapter, 1), 200L);
    }

    public static /* synthetic */ void lambda$showAddBookmarkDialog$11(MaterialAutoCompleteTextView materialAutoCompleteTextView, ArrayAdapter arrayAdapter, DialogInterface dialogInterface) {
        materialAutoCompleteTextView.setOnFocusChangeListener(new t81(materialAutoCompleteTextView, arrayAdapter, 1));
        materialAutoCompleteTextView.setOnClickListener(new u81(materialAutoCompleteTextView, arrayAdapter, 1));
    }

    public /* synthetic */ void lambda$showAddBookmarkDialog$6(BookMarkItem bookMarkItem, EditText editText, EditText editText2, MaterialAutoCompleteTextView materialAutoCompleteTextView, IBookMarkListener iBookMarkListener, mi1 mi1Var, m30 m30Var) {
        BookMarkItem bookMarkItem2 = new BookMarkItem();
        bookMarkItem2.setUuid(d43.m4429(bookMarkItem.getUuid(), UUID.randomUUID().toString()));
        bookMarkItem2.setOrder(bookMarkItem.getOrder());
        bookMarkItem2.setFolderOrder(bookMarkItem.getFolderOrder());
        bookMarkItem2.setTitle(editText.getText().toString());
        bookMarkItem2.setUrl(editText2.getText().toString());
        bookMarkItem2.setFolder(materialAutoCompleteTextView.getText().toString());
        bookMarkItem2.setModifiedDate(System.currentTimeMillis());
        iBookMarkListener.saveBookMark(bookMarkItem2);
        this.mEventBus.m7683(new BookmarkEvents.BookmarkChanged(bookMarkItem, bookMarkItem2));
    }

    public static /* synthetic */ void lambda$showAddBookmarkDialog$7(MaterialAutoCompleteTextView materialAutoCompleteTextView, ArrayAdapter arrayAdapter) {
        if (materialAutoCompleteTextView.length() != 0 || arrayAdapter.isEmpty() || materialAutoCompleteTextView.isPopupShowing()) {
            return;
        }
        materialAutoCompleteTextView.showDropDown();
    }

    public static /* synthetic */ void lambda$showAddBookmarkDialog$8(MaterialAutoCompleteTextView materialAutoCompleteTextView, ArrayAdapter arrayAdapter, View view, boolean z) {
        if (z) {
            p7.m8078().m8118(new s81(materialAutoCompleteTextView, arrayAdapter, 3), 200L);
        }
    }

    public static /* synthetic */ void lambda$showAddBookmarkDialog$9(MaterialAutoCompleteTextView materialAutoCompleteTextView, ArrayAdapter arrayAdapter) {
        if (materialAutoCompleteTextView.length() != 0 || arrayAdapter.isEmpty() || materialAutoCompleteTextView.isPopupShowing()) {
            return;
        }
        materialAutoCompleteTextView.showDropDown();
    }

    public /* synthetic */ void lambda$showEditBookmarkDialog$0(BookMarkItem bookMarkItem, EditText editText, EditText editText2, MaterialAutoCompleteTextView materialAutoCompleteTextView, Activity activity, mi1 mi1Var, m30 m30Var) {
        BookMarkItem bookMarkItem2 = new BookMarkItem();
        bookMarkItem2.setUuid(d43.m4429(bookMarkItem.getUuid(), UUID.randomUUID().toString()));
        bookMarkItem2.setOrder(bookMarkItem.getOrder());
        bookMarkItem2.setFolderOrder(bookMarkItem.getFolderOrder());
        bookMarkItem2.setTitle(editText.getText().toString());
        bookMarkItem2.setUrl(editText2.getText().toString());
        bookMarkItem2.setFolder(materialAutoCompleteTextView.getText().toString());
        bookMarkItem2.setModifiedDate(System.currentTimeMillis());
        this.mBookmarkManager.editBookmark(bookMarkItem, bookMarkItem2, activity);
        this.mEventBus.m7683(new BookmarkEvents.BookmarkChanged(bookMarkItem, bookMarkItem2));
    }

    public static /* synthetic */ void lambda$showEditBookmarkDialog$1(MaterialAutoCompleteTextView materialAutoCompleteTextView, ArrayAdapter arrayAdapter) {
        if (materialAutoCompleteTextView.length() != 0 || arrayAdapter.isEmpty() || materialAutoCompleteTextView.isPopupShowing()) {
            return;
        }
        materialAutoCompleteTextView.showDropDown();
    }

    public static /* synthetic */ void lambda$showEditBookmarkDialog$2(MaterialAutoCompleteTextView materialAutoCompleteTextView, ArrayAdapter arrayAdapter, View view, boolean z) {
        if (z) {
            p7.m8078().m8118(new s81(materialAutoCompleteTextView, arrayAdapter, 2), 200L);
        }
    }

    public static /* synthetic */ void lambda$showEditBookmarkDialog$3(MaterialAutoCompleteTextView materialAutoCompleteTextView, ArrayAdapter arrayAdapter) {
        if (materialAutoCompleteTextView.length() != 0 || arrayAdapter.isEmpty() || materialAutoCompleteTextView.isPopupShowing()) {
            return;
        }
        materialAutoCompleteTextView.showDropDown();
    }

    public static /* synthetic */ void lambda$showEditBookmarkDialog$4(MaterialAutoCompleteTextView materialAutoCompleteTextView, ArrayAdapter arrayAdapter, View view) {
        p7.m8078().m8118(new s81(materialAutoCompleteTextView, arrayAdapter, 0), 200L);
    }

    public static /* synthetic */ void lambda$showEditBookmarkDialog$5(MaterialAutoCompleteTextView materialAutoCompleteTextView, ArrayAdapter arrayAdapter, DialogInterface dialogInterface) {
        materialAutoCompleteTextView.setOnFocusChangeListener(new t81(materialAutoCompleteTextView, arrayAdapter, 0));
        materialAutoCompleteTextView.setOnClickListener(new u81(materialAutoCompleteTextView, arrayAdapter, 0));
    }

    public void lambda$showLongPressImageDialog$13(boolean z, c01 c01Var, String str, String str2, Activity activity, String str3, String str4, String str5, LightningView lightningView, du2 du2Var) {
        if (du2Var != null) {
            Object obj = du2Var.f4619;
            Object obj2 = du2Var.f4617;
            if (z) {
                new bb1(c01Var) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.15
                    private DownloadInfo downloadInfo;
                    private lx0 idmFile;
                    final /* synthetic */ Activity val$activity;
                    final /* synthetic */ String val$currentPageUrl;
                    final /* synthetic */ du2 val$downloadDirectoryAndFileName;
                    final /* synthetic */ String val$ext;
                    final /* synthetic */ String val$imageUrl;
                    final /* synthetic */ String val$userAgent;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass15(c01 c01Var2, String str6, du2 du2Var2, String str22, Activity activity2, String str32, String str42) {
                        super(c01Var2);
                        r3 = str6;
                        r4 = du2Var2;
                        r5 = str22;
                        r6 = activity2;
                        r7 = str32;
                        r8 = str42;
                    }

                    @Override // i.xg0
                    public Void doInBackground() {
                        lx0 lx0Var;
                        int indexOf = r3.indexOf(",");
                        String str6 = r3;
                        if (indexOf != -1) {
                            str6 = str6.substring(indexOf + 1);
                        }
                        byte[] decode = Base64.decode(str6, 0);
                        if (TextUtils.isEmpty((CharSequence) r4.f4619)) {
                            lx0Var = new lx0((String) r4.f4618, ((String) r4.f4617) + "." + r5);
                        } else {
                            lx0Var = new lx0((String) r4.f4618, ((String) r4.f4617) + "." + ((String) r4.f4619));
                        }
                        this.idmFile = lx0Var;
                        try {
                            if (lx0Var.m7014()) {
                                this.idmFile = new lx0(this.idmFile.f9191.getParentFile().getAbsolutePath(), d43.m4545(this.idmFile.f9191.getParentFile().getAbsolutePath(), this.idmFile.f9191.getName()));
                            }
                            if (!this.idmFile.m7041(decode)) {
                                throw new Exception(r6.getString(R.string.some_error_occurred));
                            }
                            DownloadInfo defaultLimits = new DownloadInfo(true).setDir(this.idmFile.f9191.getParentFile().getAbsolutePath()).setUri("blob:" + this.idmFile.f9191.getName()).setName(this.idmFile.f9191.getName()).setReferer(r7).setUseReferer(1).setType(5).setResume(Resume.NO).setUserAgent(r8).setProxy(d43.m4567(r6.getApplicationContext()).f11258).setMaxRetries(d43.m4561(r6.getApplicationContext(), false).f11026).setRetry(d43.m4561(r6.getApplicationContext(), false).f11024).setWifiOnly(false).setCompletedOn(System.currentTimeMillis()).setLength(this.idmFile.m7021(false)).setThreadnum(1, true).setDefaultLimits(r6.getApplicationContext());
                            this.downloadInfo = defaultLimits;
                            d43.m4227(defaultLimits);
                            this.downloadInfo.finished();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(new ThreadInfo(this.downloadInfo.getLength(), this.downloadInfo.getLength(), this.downloadInfo.getUUID(), 0));
                            t80.m9252().m9257().m7422(this.downloadInfo, arrayList);
                            return null;
                        } catch (Throwable th) {
                            lx0 lx0Var2 = new lx0(this.idmFile.f9191.getParentFile());
                            if (!lx0Var2.m7014()) {
                                throw new Exception(r6.getString(R.string.dir_not_found));
                            }
                            if (lx0Var2.m7005()) {
                                throw th;
                            }
                            throw new Exception(r6.getString(R.string.permission_denied));
                        }
                    }

                    @Override // i.bb1
                    public void onSuccess2(Void r4) {
                        rz0.m9082(r6.getApplicationContext(), new Intent(r6.getApplicationContext(), (Class<?>) MediaScannerService.class).setAction("com.turbr00t.idm:action_media_scanner").putExtra("path", this.idmFile.f9191.getAbsolutePath()));
                        if (d43.m4567(r6.getApplicationContext()).f11043 && !d43.m4567(r6.getApplicationContext()).f11031 && !d43.m4567(r6.getApplicationContext()).f11039) {
                            rz0.m9060(r6, this.downloadInfo);
                        }
                        if (d43.m4567(r6.getApplicationContext()).f11030) {
                            return;
                        }
                        d43.m4244(r6.getApplicationContext(), r6.getString(R.string.downloading_image), 1);
                    }
                }.execute();
                return;
            }
            DownloadInfo defaultLimits = new DownloadInfo(true).setDir((String) du2Var2.f4618).setUri(str6).setReferer(str32).setUseReferer(1).setType(5).setUserAgent(str42).setProxy(d43.m4567(activity2.getApplicationContext()).f11258).setMaxRetries(d43.m4561(activity2.getApplicationContext(), false).f11026).setRetry(d43.m4561(activity2.getApplicationContext(), false).f11024).setWifiOnly(false).setThreadnum(1, true).setDefaultLimits(activity2.getApplicationContext());
            if (obj2 != null) {
                String str6 = (String) obj2;
                if (str6.length() > 0) {
                    if (TextUtils.isEmpty((CharSequence) obj)) {
                        defaultLimits.setNameOrig(str6);
                    } else {
                        StringBuilder m5294 = f30.m5294(str6, ".");
                        m5294.append((String) obj);
                        defaultLimits.setName(m5294.toString());
                    }
                }
            } else {
                defaultLimits.setNameOrig(d43.m4354(d43.m4429(str5, (lightningView == null || !d43.m4567(activity2).m7945(str32)) ? null : lightningView.getTitle())));
            }
            d43.m4227(defaultLimits);
            DownloadService.m10560(activity2.getApplicationContext(), defaultLimits, true);
            if (d43.m4567(activity2.getApplicationContext()).f11030) {
                return;
            }
            d43.m4244(activity2.getApplicationContext(), activity2.getString(R.string.downloading_image), 1);
        }
    }

    public /* synthetic */ void lambda$showLongPressImageDialog$14(Activity activity, MaterialEditText materialEditText, View view) {
        try {
            ArrayList m7400 = t80.m9252().m9257().m7400();
            if (m7400.size() > 0) {
                new ce0(activity, view, m7400, ContextCompat.getDrawable(activity, d43.m4716(activity) ? R.drawable.ic_action_close_dark : R.drawable.ic_action_close_light), new AnonymousClass16(materialEditText)).m3956();
            }
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ void lambda$showLongPressImageDialog$15(MaterialEditText materialEditText, Activity activity, String str, View view) {
        String m4649 = d43.m4649(materialEditText);
        activity.startActivityForResult((d43.m4749(m4649) || !new lx0(m4649).m7005()) ? new Intent(activity, (Class<?>) FolderPicker.class).putExtra("type", 140).putExtra("path", str) : new Intent(activity, (Class<?>) FolderPicker.class).putExtra("type", 140).putExtra("path", m4649), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedWidthMinor);
    }

    public static void lambda$showLongPressImageDialog$16(Activity activity, mi1 mi1Var, View view) {
        Bundle bundle = new Bundle();
        AppSettingInfo appSettingInfo = new AppSettingInfo();
        appSettingInfo.f17542 = 9;
        bundle.putParcelable("ext_app_setting", appSettingInfo);
        activity.startActivityForResult(new Intent(activity, (Class<?>) SettingsActivity.class).putExtra(":android:show_fragment", SettingsActivity.TAB_GENERAL_FRAGMENT_NAME).putExtra(":android:show_fragment_args", bundle), 148);
    }

    public static /* synthetic */ void lambda$showLongPressImageDialog$17(n9 n9Var, MaterialEditText materialEditText, String str, FileNameView fileNameView, String str2, String str3, mi1 mi1Var, m30 m30Var) {
        n9Var.mo1159(new du2(d43.m4429(d43.m4649(materialEditText), str), d43.m4354(d43.m4429(fileNameView.getFileName(), str2)), d43.m4429(fileNameView.getFileExtension(), str3)));
    }

    public static /* synthetic */ boolean lambda$showLongPressImageDialog$18(MaterialEditText materialEditText, int i2, int i3, Intent intent) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void lambda$showLongPressImageDialog$19(Activity activity, MaterialEditText materialEditText, DialogInterface dialogInterface) {
        if (activity instanceof vw0) {
            ((vw0) activity).setActivityResultListener(new oi(materialEditText, 4));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00eb  */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void lambda$showLongPressImageDialog$20(final String str, final LightningView lightningView, final Activity activity, final String str2, final boolean z, final c01 c01Var, final String str3, final String str4, final String str5, boolean z2, DownloadInfo downloadInfo) {
        boolean z3;
        du2 du2Var;
        String str6;
        boolean z4 = true;
        String m4354 = d43.m4354(d43.m4429(str, (lightningView == null || !d43.m4567(activity).m7945(str2)) ? null : lightningView.getTitle(), "image_" + System.currentTimeMillis()));
        n9 n9Var = new n9() { // from class: i.p81
            @Override // i.n9
            /* renamed from: ۦۖ۫ */
            public final void mo1159(Object obj) {
                LightningDialogBuilder.this.lambda$showLongPressImageDialog$13(z, c01Var, str3, str4, activity, str2, str5, str, lightningView, (du2) obj);
            }
        };
        ox0 m4567 = d43.m4567(activity);
        m4567.getClass();
        WebsiteSettingsInfo m4679 = d43.m4679(str2, true);
        if (m4679 != null) {
            if (m4679.getSkipDownloadEditorOnBrowserDownloadImageOption() == 1) {
                z3 = true;
            } else if (m4679.getSkipDownloadEditorOnBrowserDownloadImageOption() == 0) {
                z3 = false;
            }
            if (!z3) {
                ox0 m45672 = d43.m4567(activity);
                m45672.getClass();
                WebsiteSettingsInfo m46792 = d43.m4679(str2, true);
                if (m46792 != null) {
                    if (m46792.getUseFileNameReturnedFromServerForImageDownload() != 1) {
                        if (m46792.getUseFileNameReturnedFromServerForImageDownload() == 0) {
                            z4 = false;
                        }
                    }
                    String m4505 = d43.m4505(activity.getApplicationContext(), d43.m4567(activity.getApplicationContext()).m7897(), 5, false);
                    if (z4) {
                        du2Var = new du2(m4505, m4354, str4);
                    } else {
                        if (z) {
                            str6 = "image_" + System.currentTimeMillis();
                        } else {
                            str6 = "";
                        }
                        du2Var = new du2(m4505, str6, str4);
                    }
                    n9Var.mo1159(du2Var);
                    return;
                }
                z4 = m45672.f11339;
                String m45052 = d43.m4505(activity.getApplicationContext(), d43.m4567(activity.getApplicationContext()).m7897(), 5, false);
                if (z4) {
                }
                n9Var.mo1159(du2Var);
                return;
            }
            if (!z) {
                ox0 m45673 = d43.m4567(activity);
                m45673.getClass();
                WebsiteSettingsInfo m46793 = d43.m4679(str2, true);
                if (m46793 != null) {
                    if (m46793.getUseFileNameReturnedFromServerForImageDownload() != 1) {
                        if (m46793.getUseFileNameReturnedFromServerForImageDownload() == 0) {
                            z4 = false;
                        }
                    }
                    if (z4) {
                        rz0.m9024(activity, str3, str2, str5, z2, null, false);
                        return;
                    }
                }
                z4 = m45673.f11339;
                if (z4) {
                }
            }
            View inflate = activity.getLayoutInflater().inflate(R.layout.dialog_folder_file_name, (ViewGroup) null);
            MaterialEditText materialEditText = (MaterialEditText) inflate.findViewById(R.id.location);
            ImageView imageView = (ImageView) inflate.findViewById(R.id.fmDestBrowse);
            ImageView imageView2 = (ImageView) inflate.findViewById(R.id.fmDestRecent);
            ((FileNameView) inflate.findViewById(R.id.file_name_layout)).setFileNameRaw(m4354, str4);
            String m45053 = d43.m4505(activity.getApplicationContext(), d43.m4567(activity.getApplicationContext()).m7897(), 5, false);
            materialEditText.setTextProgrammatically(m45053);
            imageView2.setOnClickListener(new k4(this, activity, materialEditText, 13));
            if (activity instanceof vw0) {
                imageView.setOnClickListener(new k4(materialEditText, activity, m45053, 14));
            } else {
                imageView.setVisibility(8);
            }
            new ei1(activity).title(R.string.dialog_download_image).titleRightIcon(d43.m4716(activity) ? R.drawable.ic_action_settings_small_dark : R.drawable.ic_action_settings_small_light, new b40(activity, 6)).cancelable(false).customView(inflate, false).positiveText(R.string.action_download).negativeText(R.string.action_cancel).onPositive(new ti(n9Var, materialEditText, m45053, (Object) 9, m4354, str4, '\t')).showListener(new w81(activity, materialEditText, 0)).dismissListener(new DismissListener() { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.17
                final /* synthetic */ Activity val$activity;

                public AnonymousClass17(final Activity activity2) {
                    r2 = activity2;
                }

                @Override // acr.browser.lightning.view.DismissListener
                public void onDialogDismiss(DialogInterface dialogInterface) {
                    ComponentCallbacks2 componentCallbacks2 = r2;
                    if (componentCallbacks2 instanceof vw0) {
                        ((vw0) componentCallbacks2).setActivityResultListener(null);
                    }
                }
            }).show();
            return;
        }
        z3 = m4567.f11302;
        if (!z3) {
        }
    }

    public static /* synthetic */ int lambda$sortAndGet$12(BrowserDialog.Item item) {
        if (item == null) {
            return 0;
        }
        return item.getOrderId();
    }

    public static void openDrmProtectionHandlePicker(Activity activity) {
        ei1 ei1Var = new ei1(activity);
        ei1Var.title(activity.getString(R.string.drm_protected_video_handling));
        ei1Var.items(R.array.drm_protected_video_handle_array).itemsCallbackSingleChoice(d43.m4567(activity).f11240, new b40(activity, 5));
        ei1Var.positiveText(activity.getString(R.string.action_ok));
        ei1Var.show();
    }

    public void showRenameFolderDialog(Activity activity, BookMarkItem bookMarkItem) {
        BrowserDialog.showEditText(activity, R.string.title_rename_folder, R.string.hint_title, bookMarkItem.getTitle(), R.string.action_ok, (BrowserDialog.EditorListener) new BrowserDialog.EditorListener() { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.12
            final /* synthetic */ BookMarkItem val$item;

            public AnonymousClass12(BookMarkItem bookMarkItem2) {
                r2 = bookMarkItem2;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.EditorListener
            public void onClick(String str) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                String title = r2.getTitle();
                BookMarkItem bookMarkItem2 = new BookMarkItem();
                bookMarkItem2.setUuid(d43.m4429(r2.getUuid(), UUID.randomUUID().toString()));
                bookMarkItem2.setOrder(r2.getOrder());
                bookMarkItem2.setFolderOrder(r2.getFolderOrder());
                bookMarkItem2.setTitle(str);
                bookMarkItem2.setUrl("folder://" + str);
                bookMarkItem2.setFolder(r2.getFolder());
                bookMarkItem2.setIsFolder(true);
                bookMarkItem2.setModifiedDate(System.currentTimeMillis());
                LightningDialogBuilder.this.mBookmarkManager.renameFolder(title, str);
                LightningDialogBuilder.this.mEventBus.m7683(new BookmarkEvents.BookmarkChanged(r2, bookMarkItem2));
            }
        }, false, true, false, false);
    }

    private static BrowserDialog.Item[] sortAndGet(List<BrowserDialog.Item> list, Map<String, BrowserElementLongPressMenuOptionInfo> map) {
        if (map.size() > 0) {
            int i2 = 0;
            for (BrowserDialog.Item item : list) {
                if (item != null && !TextUtils.isEmpty(item.getId())) {
                    i2++;
                    BrowserElementLongPressMenuOptionInfo browserElementLongPressMenuOptionInfo = map.get(item.getId());
                    if (browserElementLongPressMenuOptionInfo != null) {
                        item.setOrderId(browserElementLongPressMenuOptionInfo.getOrderId());
                        if (item.isConditionMet()) {
                            item.setConditionMet(browserElementLongPressMenuOptionInfo.isSelected());
                        }
                    } else {
                        item.setOrderId(i2);
                    }
                }
            }
            Collections.sort(list, Comparator.comparingInt(new d(3)));
        }
        return (BrowserDialog.Item[]) list.toArray(new BrowserDialog.Item[0]);
    }

    public void showAddBookmarkDialog(Activity activity, BookMarkItem bookMarkItem, IBookMarkListener iBookMarkListener) {
        ei1 canceledOnTouchOutside = new ei1(activity).canceledOnTouchOutside(false);
        canceledOnTouchOutside.title(R.string.action_add_bookmark);
        View inflate = View.inflate(activity, R.layout.dialog_edit_bookmark, null);
        EditText editText = (EditText) inflate.findViewById(R.id.bookmark_title);
        editText.setText(bookMarkItem.getTitle());
        EditText editText2 = (EditText) inflate.findViewById(R.id.bookmark_url);
        editText2.setText(bookMarkItem.getUrl());
        MaterialAutoCompleteTextView materialAutoCompleteTextView = (MaterialAutoCompleteTextView) inflate.findViewById(R.id.bookmark_folder);
        materialAutoCompleteTextView.setHint(R.string.folder);
        materialAutoCompleteTextView.setText(bookMarkItem.getFolder());
        rh1 rh1Var = new rh1(activity, d43.m4567(activity.getApplicationContext()).m7854(null), this.mBookmarkManager.getFolderTitles(), 1);
        materialAutoCompleteTextView.setThreshold(0);
        materialAutoCompleteTextView.setAdapter(rh1Var);
        canceledOnTouchOutside.customView(inflate, false).positiveText(activity.getString(R.string.action_ok)).negativeText(activity.getString(R.string.action_cancel));
        canceledOnTouchOutside.onPositive(new ti(this, bookMarkItem, editText, editText2, materialAutoCompleteTextView, (Object) iBookMarkListener, 8));
        canceledOnTouchOutside.showListener(new v81(materialAutoCompleteTextView, rh1Var, 1));
        canceledOnTouchOutside.show();
    }

    public void showBookmarkFolderLongPressedDialog(Activity activity, BookMarkItem bookMarkItem) {
        BrowserDialog.show(activity, R.string.action_folder, new BrowserDialog.Item(R.string.dialog_rename_folder) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.9
            final /* synthetic */ Activity val$activity;
            final /* synthetic */ BookMarkItem val$item;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass9(int i2, Activity activity2, BookMarkItem bookMarkItem2) {
                super(i2);
                r3 = activity2;
                r4 = bookMarkItem2;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.Item
            public void onClick() {
                LightningDialogBuilder.this.showRenameFolderDialog(r3, r4);
            }
        }, new AnonymousClass10(R.string.dialog_remove_folder, activity2, bookMarkItem2), new AnonymousClass11(R.string.dialog_remove_folder_and_bookmarks, activity2, bookMarkItem2));
    }

    public void showEditBookmarkDialog(Activity activity, BookMarkItem bookMarkItem, String str) {
        ei1 canceledOnTouchOutside = new ei1(activity).canceledOnTouchOutside(false);
        canceledOnTouchOutside.title(R.string.title_edit_bookmark);
        View inflate = View.inflate(activity, R.layout.dialog_edit_bookmark, null);
        EditText editText = (EditText) inflate.findViewById(R.id.bookmark_title);
        editText.setText(d43.m4429(str, bookMarkItem.getTitle()));
        EditText editText2 = (EditText) inflate.findViewById(R.id.bookmark_url);
        editText2.setText(bookMarkItem.getUrl());
        MaterialAutoCompleteTextView materialAutoCompleteTextView = (MaterialAutoCompleteTextView) inflate.findViewById(R.id.bookmark_folder);
        materialAutoCompleteTextView.setHint(R.string.folder);
        materialAutoCompleteTextView.setText(bookMarkItem.getFolder());
        rh1 rh1Var = new rh1(activity, d43.m4567(activity.getApplicationContext()).m7854(null), this.mBookmarkManager.getFolderTitles(), 1);
        materialAutoCompleteTextView.setThreshold(0);
        materialAutoCompleteTextView.setAdapter(rh1Var);
        canceledOnTouchOutside.customView(inflate, false).positiveText(activity.getString(R.string.action_ok)).negativeText(activity.getString(R.string.action_cancel));
        canceledOnTouchOutside.onPositive(new ti(this, bookMarkItem, editText, editText2, materialAutoCompleteTextView, (Object) activity, 7));
        canceledOnTouchOutside.showListener(new v81(materialAutoCompleteTextView, rh1Var, 0));
        canceledOnTouchOutside.show();
    }

    public Dialog showLongPressHideElementDialog(Activity activity, String str, boolean z, LightningView.HideElementLongPressAction hideElementLongPressAction) {
        HashMap hashMap = new HashMap(rz0.m8975(activity));
        ArrayList arrayList = new ArrayList(2);
        addHideElementItems(arrayList, hideElementLongPressAction);
        BrowserDialog.Item[] sortAndGet = sortAndGet(arrayList, hashMap);
        if (sortAndGet[0].isConditionMet() || sortAndGet[1].isConditionMet()) {
            return BrowserDialog.showWithDismissListener(activity, str.replace("http://", ""), z ? R.drawable.ic_action_settings_dark : R.drawable.ic_action_settings_light, new r81(activity, z, 0), new q81(hideElementLongPressAction, 1), sortAndGet);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void showLongPressImageDialog(final c01 c01Var, boolean z, final LightningView lightningView, String str, final String str2, final String str3, String str4, final String str5, boolean z2, LightningView.HideElementLongPressAction hideElementLongPressAction) {
        String str6;
        boolean z3;
        ArrayList arrayList;
        AnonymousClass18 anonymousClass18;
        boolean m4348;
        final Activity activity2 = c01Var.getActivity2();
        HashMap hashMap = new HashMap(rz0.m8975(activity2));
        if (TextUtils.isEmpty(str4)) {
            str6 = str4;
        } else {
            str6 = str4;
            if (!d43.m4273(str6, str)) {
                z3 = true;
                String str7 = d43.m4749(str6) ? str6 : str;
                arrayList = new ArrayList();
                int indexOf = str7.indexOf(44);
                String lowerCase = (indexOf != -1 ? str7 : str7.substring(0, indexOf)).toLowerCase(Locale.ROOT);
                final boolean z4 = d43.m4567(activity2).f11258;
                if (this.googleLensAppAvailable.get() == -1) {
                    this.googleLensAppAvailable.set(d43.m4655(activity2, "com.google.android.googlequicksearchbox") ? 1 : 0);
                }
                final boolean startsWith = lowerCase.startsWith("data:");
                final String str8 = !startsWith ? lowerCase.contains("image/png") ? "png" : lowerCase.contains("image/bmp") ? "bmp" : lowerCase.contains("image/gif") ? "gif" : lowerCase.contains("image/x-icon") ? "ico" : lowerCase.contains("image/tiff") ? "tiff" : lowerCase.contains("image/webp") ? "webp" : lowerCase.contains("image/avif") ? "avif" : lowerCase.contains("image/heic") ? "heic" : lowerCase.contains("image/heif") ? "heif" : lowerCase.contains("image/jxl") ? "jxl" : "jpg" : "";
                final String str9 = str7;
                n9 n9Var = new n9() { // from class: i.x81
                    @Override // i.n9
                    /* renamed from: ۦۖ۫ */
                    public final void mo1159(Object obj) {
                        LightningDialogBuilder.this.lambda$showLongPressImageDialog$20(str5, lightningView, activity2, str3, startsWith, c01Var, str9, str8, str2, z4, (DownloadInfo) obj);
                    }
                };
                anonymousClass18 = new BrowserDialog.Item(HomeTabInfo.ALL_FRAG_POS, R.string.open_link_download_editor) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.18
                    final /* synthetic */ Activity val$activity;
                    final /* synthetic */ String val$currentPageUrl;
                    final /* synthetic */ String val$title;
                    final /* synthetic */ String val$url;
                    final /* synthetic */ boolean val$useProxy;
                    final /* synthetic */ String val$userAgent;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass18(String str10, int i2, final Activity activity22, String str11, final String str32, final String str22, final boolean z42, final String str52) {
                        super(str10, i2);
                        r4 = activity22;
                        r5 = str11;
                        r6 = str32;
                        r7 = str22;
                        r8 = z42;
                        r9 = str52;
                    }

                    @Override // acr.browser.lightning.dialog.BrowserDialog.Item
                    public void onClick() {
                        rz0.m9029(r4, r5, r6, r7, r8, true, r9, false, null, null, null, null);
                    }
                };
                m4348 = d43.m4348(str11, new StringBuilder());
                if (m4348 && !d43.m4238("data:", str11)) {
                    arrayList.add(anonymousClass18);
                }
                arrayList.add(new AnonymousClass19("14", R.string.preview, activity22, z, str11, str32, str22, str52, lightningView, z42));
                if (!d43.m4749(str4)) {
                    AnonymousClass20 anonymousClass20 = new AnonymousClass20("18", R.string.preview, TextUtils.concat(activity22.getString(R.string.preview), " (", activity22.getString(R.string.block), ")"), activity22, z, str11, str32, str22, str52, lightningView, z42);
                    activity22 = activity22;
                    z42 = z42;
                    arrayList.add(anonymousClass20);
                }
                addHideElementItems(arrayList, hideElementLongPressAction);
                Activity activity = activity22;
                arrayList.add(new BrowserDialog.Item("17", R.string.open_in_app) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.21
                    final /* synthetic */ Activity val$activity;
                    final /* synthetic */ String val$url;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass21(String str10, int i2, final Activity activity22, String str11) {
                        super(str10, i2);
                        r4 = activity22;
                        r5 = str11;
                    }

                    @Override // acr.browser.lightning.dialog.BrowserDialog.Item
                    public void onClick() {
                        try {
                            rz0.m9030((c01) r4, Intent.parseUri(r5, 1), true, null);
                        } catch (Throwable th) {
                            d43.m4243(r4, th);
                        }
                    }
                });
                arrayList.add(new BrowserDialog.Item(HomeTabInfo.DOWNLOADING_FRAG_POS, R.string.dialog_open_new_tab) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.22
                    final /* synthetic */ LightningView val$lightningView;
                    final /* synthetic */ String val$url;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass22(String str10, int i2, String str11, final LightningView lightningView2) {
                        super(str10, i2);
                        r4 = str11;
                        r5 = lightningView2;
                    }

                    @Override // acr.browser.lightning.dialog.BrowserDialog.Item
                    public void onClick() {
                        ol olVar = LightningDialogBuilder.this.mEventBus;
                        BrowserEvents.OpenUrlInNewTab openUrlInNewTab = new BrowserEvents.OpenUrlInNewTab(r4);
                        LightningView lightningView2 = r5;
                        olVar.m7683(openUrlInNewTab.setCallerTabId(lightningView2 != null ? lightningView2.getId() : -1));
                    }
                });
                arrayList.add(new BrowserDialog.Item(HomeTabInfo.ACTIVE_FRAG_POS, R.string.dialog_open_background_tab) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.23
                    final /* synthetic */ LightningView val$lightningView;
                    final /* synthetic */ String val$url;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass23(String str10, int i2, String str11, final LightningView lightningView2) {
                        super(str10, i2);
                        r4 = str11;
                        r5 = lightningView2;
                    }

                    @Override // acr.browser.lightning.dialog.BrowserDialog.Item
                    public void onClick() {
                        ol olVar = LightningDialogBuilder.this.mEventBus;
                        BrowserEvents.OpenUrlInNewTab openUrlInNewTab = new BrowserEvents.OpenUrlInNewTab(r4, BrowserEvents.OpenUrlInNewTab.Location.BACKGROUND);
                        LightningView lightningView2 = r5;
                        olVar.m7683(openUrlInNewTab.setCallerTabId(lightningView2 != null ? lightningView2.getId() : -1));
                    }
                });
                arrayList.add(new BrowserDialog.Item(HomeTabInfo.INACTIVE_FRAG_POS, R.string.dialog_open_incognito_tab, activity instanceof MainActivity) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.24
                    final /* synthetic */ LightningView val$lightningView;
                    final /* synthetic */ String val$url;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass24(String str10, int i2, boolean z5, String str11, final LightningView lightningView2) {
                        super(str10, i2, z5);
                        r5 = str11;
                        r6 = lightningView2;
                    }

                    @Override // acr.browser.lightning.dialog.BrowserDialog.Item
                    public void onClick() {
                        ol olVar = LightningDialogBuilder.this.mEventBus;
                        BrowserEvents.OpenUrlInNewTab openUrlInNewTab = new BrowserEvents.OpenUrlInNewTab(r5, BrowserEvents.OpenUrlInNewTab.Location.INCOGNITO);
                        LightningView lightningView2 = r6;
                        olVar.m7683(openUrlInNewTab.setCallerTabId(lightningView2 != null ? lightningView2.getId() : -1));
                    }
                });
                if (!m4348 && !d43.m4238("data:", str11)) {
                    arrayList.add(anonymousClass18);
                }
                arrayList.add(new BrowserDialog.Item(HomeTabInfo.UNFINISHED_FRAG_POS, R.string.copy_link_text, !TextUtils.isEmpty(str52)) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.25
                    final /* synthetic */ Activity val$activity;
                    final /* synthetic */ String val$title;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass25(String str10, int i2, boolean z5, Activity activity3, final String str52) {
                        super(str10, i2, z5);
                        r5 = activity3;
                        r6 = str52;
                    }

                    @Override // acr.browser.lightning.dialog.BrowserDialog.Item
                    public void onClick() {
                        boolean m4371 = d43.m4371(r5, r6, false);
                        Activity activity3 = r5;
                        d43.m4244(activity3, activity3.getString(m4371 ? R.string.message_text_copied : R.string.unable_to_copy_text), 1);
                    }
                });
                boolean z5 = z3;
                arrayList.add(new BrowserDialog.Item(HomeTabInfo.FINISHED_FRAG_POS, R.string.dialog_copy_link, z5) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.26
                    final /* synthetic */ Activity val$activity;
                    final /* synthetic */ String val$url;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass26(String str10, int i2, boolean z52, Activity activity3, String str11) {
                        super(str10, i2, z52);
                        r5 = activity3;
                        r6 = str11;
                    }

                    @Override // acr.browser.lightning.dialog.BrowserDialog.Item
                    public void onClick() {
                        boolean m4371 = d43.m4371(r5, r6, false);
                        Activity activity3 = r5;
                        d43.m4244(activity3, activity3.getString(m4371 ? R.string.message_link_copied : R.string.unable_to_copy_text), 1);
                    }
                });
                arrayList.add(new BrowserDialog.Item(HomeTabInfo.ERROR_FRAG_POS, R.string.share_link, z52) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.27
                    final /* synthetic */ Activity val$activity;
                    final /* synthetic */ String val$title;
                    final /* synthetic */ String val$url;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass27(String str10, int i2, boolean z52, Activity activity3, String str11, final String str52) {
                        super(str10, i2, z52);
                        r5 = activity3;
                        r6 = str11;
                        r7 = str52;
                    }

                    @Override // acr.browser.lightning.dialog.BrowserDialog.Item
                    public void onClick() {
                        d43.m4235(r5, r6, r7, false);
                    }
                });
                arrayList.add(new AnonymousClass28("15", R.string.preview_image, activity3, z, str9, str32, str22, str52, n9Var, lightningView2, z42));
                arrayList.add(new BrowserDialog.Item(HomeTabInfo.MISSING_FILES_FRAG_POS, R.string.view_image) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.29
                    final /* synthetic */ String val$imageUrl;
                    final /* synthetic */ LightningView val$lightningView;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass29(String str10, int i2, final String str92, final LightningView lightningView2) {
                        super(str10, i2);
                        r4 = str92;
                        r5 = lightningView2;
                    }

                    @Override // acr.browser.lightning.dialog.BrowserDialog.Item
                    public void onClick() {
                        ol olVar = LightningDialogBuilder.this.mEventBus;
                        BrowserEvents.OpenUrlInNewTab openUrlInNewTab = new BrowserEvents.OpenUrlInNewTab(r4);
                        LightningView lightningView2 = r5;
                        olVar.m7683(openUrlInNewTab.setCallerTabId(lightningView2 != null ? lightningView2.getId() : -1));
                    }
                });
                arrayList.add(new BrowserDialog.Item(HomeTabInfo.SCHEDULED_FILES_FRAG_POS, R.string.dialog_download_image) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.30
                    final /* synthetic */ Activity val$activity;
                    final /* synthetic */ n9 val$dataImageDownloadRunner;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass30(String str10, int i2, n9 n9Var2, Activity activity3) {
                        super(str10, i2);
                        r4 = n9Var2;
                        r5 = activity3;
                    }

                    @Override // acr.browser.lightning.dialog.BrowserDialog.Item
                    public void onClick() {
                        try {
                            r4.mo1159(null);
                        } catch (Throwable th) {
                            d43.m4315(r5.getApplicationContext(), th.getMessage(), 1);
                        }
                    }
                });
                arrayList.add(new BrowserDialog.Item(HomeTabInfo.SCHEDULER_FRAG_POS, R.string.search_by_image, !startsWith) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.31
                    final /* synthetic */ Activity val$activity;
                    final /* synthetic */ String val$imageUrl;
                    final /* synthetic */ boolean val$incognito;
                    final /* synthetic */ LightningView val$lightningView;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass31(String str10, int i2, boolean z6, Activity activity3, boolean z7, final String str92, final LightningView lightningView2) {
                        super(str10, i2, z6);
                        r5 = activity3;
                        r6 = z7;
                        r7 = str92;
                        r8 = lightningView2;
                    }

                    @Override // acr.browser.lightning.dialog.BrowserDialog.Item
                    public void onClick() {
                        ol olVar = LightningDialogBuilder.this.mEventBus;
                        BrowserEvents.OpenUrlInNewTab openUrlInNewTab = new BrowserEvents.OpenUrlInNewTab(d43.m4567(r5).m7894(r6) + URLEncoder.encode(r7), BrowserEvents.OpenUrlInNewTab.Location.NEW_TAB);
                        LightningView lightningView2 = r8;
                        olVar.m7683(openUrlInNewTab.setCallerTabId(lightningView2 != null ? lightningView2.getId() : -1));
                    }
                });
                arrayList.add(new BrowserDialog.Item(HomeTabInfo.STARTED_FRAG_POS, R.string.copy_image_link) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.32
                    final /* synthetic */ Activity val$activity;
                    final /* synthetic */ String val$imageUrl;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass32(String str10, int i2, Activity activity3, final String str92) {
                        super(str10, i2);
                        r4 = activity3;
                        r5 = str92;
                    }

                    @Override // acr.browser.lightning.dialog.BrowserDialog.Item
                    public void onClick() {
                        boolean m4371 = d43.m4371(r4, r5, false);
                        Activity activity3 = r4;
                        d43.m4244(activity3, activity3.getString(m4371 ? R.string.message_link_copied : R.string.unable_to_copy_text), 1);
                    }
                });
                arrayList.add(new BrowserDialog.Item("12", R.string.share_image_link) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.33
                    final /* synthetic */ Activity val$activity;
                    final /* synthetic */ String val$imageUrl;
                    final /* synthetic */ String val$title;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass33(String str10, int i2, Activity activity3, final String str92, final String str52) {
                        super(str10, i2);
                        r4 = activity3;
                        r5 = str92;
                        r6 = str52;
                    }

                    @Override // acr.browser.lightning.dialog.BrowserDialog.Item
                    public void onClick() {
                        d43.m4235(r4, r5, r6, false);
                    }
                });
                arrayList.add(new BrowserDialog.Item("13", R.string.share_image) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.34
                    final /* synthetic */ Activity val$activity;
                    final /* synthetic */ String val$imageUrl;
                    final /* synthetic */ String val$userAgent;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass34(String str10, int i2, Activity activity3, final String str92, final String str22) {
                        super(str10, i2);
                        r4 = activity3;
                        r5 = str92;
                        r6 = str22;
                    }

                    @Override // acr.browser.lightning.dialog.BrowserDialog.Item
                    public void onClick() {
                        rz0.m9075(r4, r5, r6, null);
                    }
                });
                arrayList.add(new BrowserDialog.Item("16", R.string.open_image_in_google_lens, this.googleLensAppAvailable.get() != 1) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.35
                    final /* synthetic */ Activity val$activity;
                    final /* synthetic */ String val$imageUrl;
                    final /* synthetic */ String val$userAgent;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass35(String str10, int i2, boolean z6, Activity activity3, final String str92, final String str22) {
                        super(str10, i2, z6);
                        r5 = activity3;
                        r6 = str92;
                        r7 = str22;
                    }

                    @Override // acr.browser.lightning.dialog.BrowserDialog.Item
                    public void onClick() {
                        rz0.m9075(r5, r6, r7, "com.google.android.googlequicksearchbox");
                    }
                });
                BrowserDialog.showWithDismissListener(activity3, str11.replace("http://", ""), !z2 ? R.drawable.ic_action_settings_dark : R.drawable.ic_action_settings_light, new r81(activity3, z2, 2), hideElementLongPressAction != null ? null : new q81(hideElementLongPressAction, 0), sortAndGet(arrayList, hashMap));
            }
        }
        z3 = false;
        if (d43.m4749(str6)) {
        }
        arrayList = new ArrayList();
        int indexOf2 = str7.indexOf(44);
        String lowerCase2 = (indexOf2 != -1 ? str7 : str7.substring(0, indexOf2)).toLowerCase(Locale.ROOT);
        final boolean z42 = d43.m4567(activity22).f11258;
        if (this.googleLensAppAvailable.get() == -1) {
        }
        final boolean startsWith2 = lowerCase2.startsWith("data:");
        final String str82 = !startsWith2 ? lowerCase2.contains("image/png") ? "png" : lowerCase2.contains("image/bmp") ? "bmp" : lowerCase2.contains("image/gif") ? "gif" : lowerCase2.contains("image/x-icon") ? "ico" : lowerCase2.contains("image/tiff") ? "tiff" : lowerCase2.contains("image/webp") ? "webp" : lowerCase2.contains("image/avif") ? "avif" : lowerCase2.contains("image/heic") ? "heic" : lowerCase2.contains("image/heif") ? "heif" : lowerCase2.contains("image/jxl") ? "jxl" : "jpg" : "";
        final String str92 = str7;
        n9 n9Var2 = new n9() { // from class: i.x81
            @Override // i.n9
            /* renamed from: ۦۖ۫ */
            public final void mo1159(Object obj) {
                LightningDialogBuilder.this.lambda$showLongPressImageDialog$20(str52, lightningView2, activity22, str32, startsWith2, c01Var, str92, str82, str22, z42, (DownloadInfo) obj);
            }
        };
        anonymousClass18 = new BrowserDialog.Item(HomeTabInfo.ALL_FRAG_POS, R.string.open_link_download_editor) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.18
            final /* synthetic */ Activity val$activity;
            final /* synthetic */ String val$currentPageUrl;
            final /* synthetic */ String val$title;
            final /* synthetic */ String val$url;
            final /* synthetic */ boolean val$useProxy;
            final /* synthetic */ String val$userAgent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass18(String str10, int i2, final Activity activity22, String str11, final String str32, final String str22, final boolean z422, final String str52) {
                super(str10, i2);
                r4 = activity22;
                r5 = str11;
                r6 = str32;
                r7 = str22;
                r8 = z422;
                r9 = str52;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.Item
            public void onClick() {
                rz0.m9029(r4, r5, r6, r7, r8, true, r9, false, null, null, null, null);
            }
        };
        m4348 = d43.m4348(str11, new StringBuilder());
        if (m4348) {
            arrayList.add(anonymousClass18);
        }
        arrayList.add(new AnonymousClass19("14", R.string.preview, activity22, z7, str11, str32, str22, str52, lightningView2, z422));
        if (!d43.m4749(str4)) {
        }
        addHideElementItems(arrayList, hideElementLongPressAction);
        Activity activity3 = activity22;
        arrayList.add(new BrowserDialog.Item("17", R.string.open_in_app) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.21
            final /* synthetic */ Activity val$activity;
            final /* synthetic */ String val$url;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass21(String str10, int i2, final Activity activity22, String str11) {
                super(str10, i2);
                r4 = activity22;
                r5 = str11;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.Item
            public void onClick() {
                try {
                    rz0.m9030((c01) r4, Intent.parseUri(r5, 1), true, null);
                } catch (Throwable th) {
                    d43.m4243(r4, th);
                }
            }
        });
        arrayList.add(new BrowserDialog.Item(HomeTabInfo.DOWNLOADING_FRAG_POS, R.string.dialog_open_new_tab) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.22
            final /* synthetic */ LightningView val$lightningView;
            final /* synthetic */ String val$url;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass22(String str10, int i2, String str11, final LightningView lightningView2) {
                super(str10, i2);
                r4 = str11;
                r5 = lightningView2;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.Item
            public void onClick() {
                ol olVar = LightningDialogBuilder.this.mEventBus;
                BrowserEvents.OpenUrlInNewTab openUrlInNewTab = new BrowserEvents.OpenUrlInNewTab(r4);
                LightningView lightningView2 = r5;
                olVar.m7683(openUrlInNewTab.setCallerTabId(lightningView2 != null ? lightningView2.getId() : -1));
            }
        });
        arrayList.add(new BrowserDialog.Item(HomeTabInfo.ACTIVE_FRAG_POS, R.string.dialog_open_background_tab) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.23
            final /* synthetic */ LightningView val$lightningView;
            final /* synthetic */ String val$url;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass23(String str10, int i2, String str11, final LightningView lightningView2) {
                super(str10, i2);
                r4 = str11;
                r5 = lightningView2;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.Item
            public void onClick() {
                ol olVar = LightningDialogBuilder.this.mEventBus;
                BrowserEvents.OpenUrlInNewTab openUrlInNewTab = new BrowserEvents.OpenUrlInNewTab(r4, BrowserEvents.OpenUrlInNewTab.Location.BACKGROUND);
                LightningView lightningView2 = r5;
                olVar.m7683(openUrlInNewTab.setCallerTabId(lightningView2 != null ? lightningView2.getId() : -1));
            }
        });
        arrayList.add(new BrowserDialog.Item(HomeTabInfo.INACTIVE_FRAG_POS, R.string.dialog_open_incognito_tab, activity3 instanceof MainActivity) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.24
            final /* synthetic */ LightningView val$lightningView;
            final /* synthetic */ String val$url;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass24(String str10, int i2, boolean z52, String str11, final LightningView lightningView2) {
                super(str10, i2, z52);
                r5 = str11;
                r6 = lightningView2;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.Item
            public void onClick() {
                ol olVar = LightningDialogBuilder.this.mEventBus;
                BrowserEvents.OpenUrlInNewTab openUrlInNewTab = new BrowserEvents.OpenUrlInNewTab(r5, BrowserEvents.OpenUrlInNewTab.Location.INCOGNITO);
                LightningView lightningView2 = r6;
                olVar.m7683(openUrlInNewTab.setCallerTabId(lightningView2 != null ? lightningView2.getId() : -1));
            }
        });
        if (!m4348) {
            arrayList.add(anonymousClass18);
        }
        arrayList.add(new BrowserDialog.Item(HomeTabInfo.UNFINISHED_FRAG_POS, R.string.copy_link_text, !TextUtils.isEmpty(str52)) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.25
            final /* synthetic */ Activity val$activity;
            final /* synthetic */ String val$title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass25(String str10, int i2, boolean z52, Activity activity32, final String str52) {
                super(str10, i2, z52);
                r5 = activity32;
                r6 = str52;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.Item
            public void onClick() {
                boolean m4371 = d43.m4371(r5, r6, false);
                Activity activity32 = r5;
                d43.m4244(activity32, activity32.getString(m4371 ? R.string.message_text_copied : R.string.unable_to_copy_text), 1);
            }
        });
        boolean z52 = z3;
        arrayList.add(new BrowserDialog.Item(HomeTabInfo.FINISHED_FRAG_POS, R.string.dialog_copy_link, z52) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.26
            final /* synthetic */ Activity val$activity;
            final /* synthetic */ String val$url;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass26(String str10, int i2, boolean z522, Activity activity32, String str11) {
                super(str10, i2, z522);
                r5 = activity32;
                r6 = str11;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.Item
            public void onClick() {
                boolean m4371 = d43.m4371(r5, r6, false);
                Activity activity32 = r5;
                d43.m4244(activity32, activity32.getString(m4371 ? R.string.message_link_copied : R.string.unable_to_copy_text), 1);
            }
        });
        arrayList.add(new BrowserDialog.Item(HomeTabInfo.ERROR_FRAG_POS, R.string.share_link, z522) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.27
            final /* synthetic */ Activity val$activity;
            final /* synthetic */ String val$title;
            final /* synthetic */ String val$url;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass27(String str10, int i2, boolean z522, Activity activity32, String str11, final String str52) {
                super(str10, i2, z522);
                r5 = activity32;
                r6 = str11;
                r7 = str52;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.Item
            public void onClick() {
                d43.m4235(r5, r6, r7, false);
            }
        });
        arrayList.add(new AnonymousClass28("15", R.string.preview_image, activity32, z7, str92, str32, str22, str52, n9Var2, lightningView2, z422));
        arrayList.add(new BrowserDialog.Item(HomeTabInfo.MISSING_FILES_FRAG_POS, R.string.view_image) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.29
            final /* synthetic */ String val$imageUrl;
            final /* synthetic */ LightningView val$lightningView;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass29(String str10, int i2, final String str922, final LightningView lightningView2) {
                super(str10, i2);
                r4 = str922;
                r5 = lightningView2;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.Item
            public void onClick() {
                ol olVar = LightningDialogBuilder.this.mEventBus;
                BrowserEvents.OpenUrlInNewTab openUrlInNewTab = new BrowserEvents.OpenUrlInNewTab(r4);
                LightningView lightningView2 = r5;
                olVar.m7683(openUrlInNewTab.setCallerTabId(lightningView2 != null ? lightningView2.getId() : -1));
            }
        });
        arrayList.add(new BrowserDialog.Item(HomeTabInfo.SCHEDULED_FILES_FRAG_POS, R.string.dialog_download_image) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.30
            final /* synthetic */ Activity val$activity;
            final /* synthetic */ n9 val$dataImageDownloadRunner;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass30(String str10, int i2, n9 n9Var22, Activity activity32) {
                super(str10, i2);
                r4 = n9Var22;
                r5 = activity32;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.Item
            public void onClick() {
                try {
                    r4.mo1159(null);
                } catch (Throwable th) {
                    d43.m4315(r5.getApplicationContext(), th.getMessage(), 1);
                }
            }
        });
        arrayList.add(new BrowserDialog.Item(HomeTabInfo.SCHEDULER_FRAG_POS, R.string.search_by_image, !startsWith2) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.31
            final /* synthetic */ Activity val$activity;
            final /* synthetic */ String val$imageUrl;
            final /* synthetic */ boolean val$incognito;
            final /* synthetic */ LightningView val$lightningView;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass31(String str10, int i2, boolean z6, Activity activity32, boolean z7, final String str922, final LightningView lightningView2) {
                super(str10, i2, z6);
                r5 = activity32;
                r6 = z7;
                r7 = str922;
                r8 = lightningView2;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.Item
            public void onClick() {
                ol olVar = LightningDialogBuilder.this.mEventBus;
                BrowserEvents.OpenUrlInNewTab openUrlInNewTab = new BrowserEvents.OpenUrlInNewTab(d43.m4567(r5).m7894(r6) + URLEncoder.encode(r7), BrowserEvents.OpenUrlInNewTab.Location.NEW_TAB);
                LightningView lightningView2 = r8;
                olVar.m7683(openUrlInNewTab.setCallerTabId(lightningView2 != null ? lightningView2.getId() : -1));
            }
        });
        arrayList.add(new BrowserDialog.Item(HomeTabInfo.STARTED_FRAG_POS, R.string.copy_image_link) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.32
            final /* synthetic */ Activity val$activity;
            final /* synthetic */ String val$imageUrl;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass32(String str10, int i2, Activity activity32, final String str922) {
                super(str10, i2);
                r4 = activity32;
                r5 = str922;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.Item
            public void onClick() {
                boolean m4371 = d43.m4371(r4, r5, false);
                Activity activity32 = r4;
                d43.m4244(activity32, activity32.getString(m4371 ? R.string.message_link_copied : R.string.unable_to_copy_text), 1);
            }
        });
        arrayList.add(new BrowserDialog.Item("12", R.string.share_image_link) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.33
            final /* synthetic */ Activity val$activity;
            final /* synthetic */ String val$imageUrl;
            final /* synthetic */ String val$title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass33(String str10, int i2, Activity activity32, final String str922, final String str52) {
                super(str10, i2);
                r4 = activity32;
                r5 = str922;
                r6 = str52;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.Item
            public void onClick() {
                d43.m4235(r4, r5, r6, false);
            }
        });
        arrayList.add(new BrowserDialog.Item("13", R.string.share_image) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.34
            final /* synthetic */ Activity val$activity;
            final /* synthetic */ String val$imageUrl;
            final /* synthetic */ String val$userAgent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass34(String str10, int i2, Activity activity32, final String str922, final String str22) {
                super(str10, i2);
                r4 = activity32;
                r5 = str922;
                r6 = str22;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.Item
            public void onClick() {
                rz0.m9075(r4, r5, r6, null);
            }
        });
        arrayList.add(new BrowserDialog.Item("16", R.string.open_image_in_google_lens, this.googleLensAppAvailable.get() != 1) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.35
            final /* synthetic */ Activity val$activity;
            final /* synthetic */ String val$imageUrl;
            final /* synthetic */ String val$userAgent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass35(String str10, int i2, boolean z6, Activity activity32, final String str922, final String str22) {
                super(str10, i2, z6);
                r5 = activity32;
                r6 = str922;
                r7 = str22;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.Item
            public void onClick() {
                rz0.m9075(r5, r6, r7, "com.google.android.googlequicksearchbox");
            }
        });
        BrowserDialog.showWithDismissListener(activity32, str11.replace("http://", ""), !z2 ? R.drawable.ic_action_settings_dark : R.drawable.ic_action_settings_light, new r81(activity32, z2, 2), hideElementLongPressAction != null ? null : new q81(hideElementLongPressAction, 0), sortAndGet(arrayList, hashMap));
    }

    public void showLongPressLinkDialog(Activity activity, boolean z, LightningView lightningView, String str, String str2, String str3, String str4, boolean z2, LightningView.HideElementLongPressAction hideElementLongPressAction) {
        HashMap hashMap = new HashMap(rz0.m8975(activity));
        ArrayList arrayList = new ArrayList();
        boolean z3 = d43.m4567(activity).f11258;
        AnonymousClass36 anonymousClass36 = new BrowserDialog.Item(HomeTabInfo.ALL_FRAG_POS, R.string.open_link_download_editor) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.36
            final /* synthetic */ Activity val$activity;
            final /* synthetic */ String val$referer;
            final /* synthetic */ String val$title;
            final /* synthetic */ String val$url;
            final /* synthetic */ boolean val$useProxy;
            final /* synthetic */ String val$userAgent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass36(String str5, int i2, Activity activity2, String str6, String str32, String str22, boolean z32, String str42) {
                super(str5, i2);
                r4 = activity2;
                r5 = str6;
                r6 = str32;
                r7 = str22;
                r8 = z32;
                r9 = str42;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.Item
            public void onClick() {
                rz0.m9029(r4, r5, r6, r7, r8, true, r9, false, null, null, null, null);
            }
        };
        boolean m4348 = d43.m4348(str6, new StringBuilder());
        if (m4348) {
            arrayList.add(anonymousClass36);
        }
        arrayList.add(new AnonymousClass37("14", R.string.preview, activity2, z, str6, str32, str22, str42, lightningView, z32));
        arrayList.add(new AnonymousClass38("18", R.string.preview, TextUtils.concat(activity2.getString(R.string.preview), " (", activity2.getString(R.string.block), ")"), activity2, z, str6, str32, str22, str42, lightningView, z32));
        addHideElementItems(arrayList, hideElementLongPressAction);
        arrayList.add(new BrowserDialog.Item("17", R.string.open_in_app) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.39
            final /* synthetic */ Activity val$activity;
            final /* synthetic */ String val$url;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass39(String str5, int i2, Activity activity2, String str6) {
                super(str5, i2);
                r4 = activity2;
                r5 = str6;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.Item
            public void onClick() {
                try {
                    rz0.m9030((c01) r4, Intent.parseUri(r5, 1), true, null);
                } catch (Throwable th) {
                    d43.m4243(r4, th);
                }
            }
        });
        arrayList.add(new BrowserDialog.Item(HomeTabInfo.DOWNLOADING_FRAG_POS, R.string.dialog_open_new_tab) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.40
            final /* synthetic */ LightningView val$lightningView;
            final /* synthetic */ String val$url;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass40(String str5, int i2, String str6, LightningView lightningView2) {
                super(str5, i2);
                r4 = str6;
                r5 = lightningView2;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.Item
            public void onClick() {
                ol olVar = LightningDialogBuilder.this.mEventBus;
                BrowserEvents.OpenUrlInNewTab openUrlInNewTab = new BrowserEvents.OpenUrlInNewTab(r4);
                LightningView lightningView2 = r5;
                olVar.m7683(openUrlInNewTab.setCallerTabId(lightningView2 != null ? lightningView2.getId() : -1));
            }
        });
        arrayList.add(new BrowserDialog.Item(HomeTabInfo.ACTIVE_FRAG_POS, R.string.dialog_open_background_tab) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.41
            final /* synthetic */ LightningView val$lightningView;
            final /* synthetic */ String val$url;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass41(String str5, int i2, String str6, LightningView lightningView2) {
                super(str5, i2);
                r4 = str6;
                r5 = lightningView2;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.Item
            public void onClick() {
                ol olVar = LightningDialogBuilder.this.mEventBus;
                BrowserEvents.OpenUrlInNewTab openUrlInNewTab = new BrowserEvents.OpenUrlInNewTab(r4, BrowserEvents.OpenUrlInNewTab.Location.BACKGROUND);
                LightningView lightningView2 = r5;
                olVar.m7683(openUrlInNewTab.setCallerTabId(lightningView2 != null ? lightningView2.getId() : -1));
            }
        });
        arrayList.add(new BrowserDialog.Item(HomeTabInfo.INACTIVE_FRAG_POS, R.string.dialog_open_incognito_tab, activity2 instanceof MainActivity) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.42
            final /* synthetic */ LightningView val$lightningView;
            final /* synthetic */ String val$url;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass42(String str5, int i2, boolean z4, String str6, LightningView lightningView2) {
                super(str5, i2, z4);
                r5 = str6;
                r6 = lightningView2;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.Item
            public void onClick() {
                ol olVar = LightningDialogBuilder.this.mEventBus;
                BrowserEvents.OpenUrlInNewTab openUrlInNewTab = new BrowserEvents.OpenUrlInNewTab(r5, BrowserEvents.OpenUrlInNewTab.Location.INCOGNITO);
                LightningView lightningView2 = r6;
                olVar.m7683(openUrlInNewTab.setCallerTabId(lightningView2 != null ? lightningView2.getId() : -1));
            }
        });
        if (!m4348) {
            arrayList.add(anonymousClass36);
        }
        arrayList.add(new BrowserDialog.Item(HomeTabInfo.UNFINISHED_FRAG_POS, R.string.copy_link_text, !TextUtils.isEmpty(str42)) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.43
            final /* synthetic */ Activity val$activity;
            final /* synthetic */ String val$title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass43(String str5, int i2, boolean z4, Activity activity2, String str42) {
                super(str5, i2, z4);
                r5 = activity2;
                r6 = str42;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.Item
            public void onClick() {
                boolean m4371 = d43.m4371(r5, r6, false);
                Activity activity2 = r5;
                d43.m4244(activity2, activity2.getString(m4371 ? R.string.message_text_copied : R.string.unable_to_copy_text), 1);
            }
        });
        arrayList.add(new BrowserDialog.Item(HomeTabInfo.FINISHED_FRAG_POS, R.string.dialog_copy_link) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.44
            final /* synthetic */ Activity val$activity;
            final /* synthetic */ String val$url;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass44(String str5, int i2, Activity activity2, String str6) {
                super(str5, i2);
                r4 = activity2;
                r5 = str6;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.Item
            public void onClick() {
                boolean m4371 = d43.m4371(r4, r5, false);
                Activity activity2 = r4;
                d43.m4244(activity2, activity2.getString(m4371 ? R.string.message_link_copied : R.string.unable_to_copy_text), 1);
            }
        });
        arrayList.add(new BrowserDialog.Item(HomeTabInfo.ERROR_FRAG_POS, R.string.share_link) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.45
            final /* synthetic */ Activity val$activity;
            final /* synthetic */ String val$title;
            final /* synthetic */ String val$url;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass45(String str5, int i2, Activity activity2, String str6, String str42) {
                super(str5, i2);
                r4 = activity2;
                r5 = str6;
                r6 = str42;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.Item
            public void onClick() {
                d43.m4235(r4, r5, r6, false);
            }
        });
        BrowserDialog.showWithDismissListener(activity2, str6, z2 ? R.drawable.ic_action_settings_dark : R.drawable.ic_action_settings_light, new r81(activity2, z2, 1), hideElementLongPressAction == null ? null : new q81(hideElementLongPressAction, 2), sortAndGet(arrayList, hashMap));
    }

    public void showLongPressedDialogForBookmarkUrl(Activity activity, BookMarkItem bookMarkItem) {
        BrowserDialog.show(activity, R.string.action_bookmarks, new BrowserDialog.Item(R.string.dialog_open_new_tab) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.1
            final /* synthetic */ BookMarkItem val$item;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(int i2, BookMarkItem bookMarkItem2) {
                super(i2);
                r3 = bookMarkItem2;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.Item
            public void onClick() {
                LightningDialogBuilder.this.mEventBus.m7683(new BrowserEvents.OpenUrlInNewTab(r3.getUrl(), BrowserEvents.OpenUrlInNewTab.Location.NEW_TAB).setCloseDrawer(false));
            }
        }, new BrowserDialog.Item(R.string.dialog_open_background_tab) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.2
            final /* synthetic */ BookMarkItem val$item;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(int i2, BookMarkItem bookMarkItem2) {
                super(i2);
                r3 = bookMarkItem2;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.Item
            public void onClick() {
                LightningDialogBuilder.this.mEventBus.m7683(new BrowserEvents.OpenUrlInNewTab(r3.getUrl(), BrowserEvents.OpenUrlInNewTab.Location.BACKGROUND).setCloseDrawer(false));
            }
        }, new BrowserDialog.Item(R.string.dialog_open_incognito_tab, activity instanceof MainActivity) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.3
            final /* synthetic */ BookMarkItem val$item;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(int i2, boolean z, BookMarkItem bookMarkItem2) {
                super(i2, z);
                r4 = bookMarkItem2;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.Item
            public void onClick() {
                LightningDialogBuilder.this.mEventBus.m7683(new BrowserEvents.OpenUrlInNewTab(r4.getUrl(), BrowserEvents.OpenUrlInNewTab.Location.INCOGNITO).setCloseDrawer(false));
            }
        }, new BrowserDialog.Item(R.string.dialog_copy_link) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.4
            final /* synthetic */ Activity val$activity;
            final /* synthetic */ BookMarkItem val$item;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(int i2, Activity activity2, BookMarkItem bookMarkItem2) {
                super(i2);
                r3 = activity2;
                r4 = bookMarkItem2;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.Item
            public void onClick() {
                boolean m4371 = d43.m4371(r3, r4.getUrl(), false);
                Activity activity2 = r3;
                d43.m4244(activity2, activity2.getString(m4371 ? R.string.message_link_copied : R.string.unable_to_copy_text), 1);
            }
        }, new BrowserDialog.Item(R.string.dialog_remove_bookmark) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.5
            final /* synthetic */ BookMarkItem val$item;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(int i2, BookMarkItem bookMarkItem2) {
                super(i2);
                r3 = bookMarkItem2;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.Item
            public void onClick() {
                if (LightningDialogBuilder.this.mBookmarkManager.deleteBookmark(r3)) {
                    LightningDialogBuilder.this.mEventBus.m7683(new BookmarkEvents.Deleted(r3));
                }
            }
        }, new BrowserDialog.Item(R.string.dialog_view_bookmark) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.6
            final /* synthetic */ Activity val$activity;
            final /* synthetic */ BookMarkItem val$item;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass6(int i2, Activity activity2, BookMarkItem bookMarkItem2) {
                super(i2);
                r3 = activity2;
                r4 = bookMarkItem2;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.Item
            public void onClick() {
                LightningDialogBuilder.this.showViewBookmarkDialog(r3, r4);
            }
        }, new BrowserDialog.Item(R.string.dialog_edit_bookmark) { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.7
            final /* synthetic */ Activity val$activity;
            final /* synthetic */ BookMarkItem val$item;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass7(int i2, Activity activity2, BookMarkItem bookMarkItem2) {
                super(i2);
                r3 = activity2;
                r4 = bookMarkItem2;
            }

            @Override // acr.browser.lightning.dialog.BrowserDialog.Item
            public void onClick() {
                LightningDialogBuilder.this.showEditBookmarkDialog(r3, r4, null);
            }
        });
    }

    public void showLongPressedDialogForBookmarkUrl(Activity activity, String str) {
        BookMarkItem findBookmarkForUrl;
        if (str.startsWith("file://") && str.endsWith(BookmarkPage.FILENAME)) {
            String str2 = new String(Base64.decode(Uri.parse(str).getLastPathSegment().substring(0, r5.length() - 15).replace("@", "/"), 2));
            findBookmarkForUrl = new BookMarkItem();
            findBookmarkForUrl.setIsFolder(true);
            findBookmarkForUrl.setTitle(str2);
            findBookmarkForUrl.setImageId(R.drawable.ic_folder);
            findBookmarkForUrl.setUrl("folder://".concat(str2));
        } else {
            findBookmarkForUrl = this.mBookmarkManager.findBookmarkForUrl(str);
        }
        if (findBookmarkForUrl != null) {
            if (findBookmarkForUrl.isFolder()) {
                showBookmarkFolderLongPressedDialog(activity, findBookmarkForUrl);
            } else {
                showLongPressedDialogForBookmarkUrl(activity, findBookmarkForUrl);
            }
        }
    }

    public void showViewBookmarkDialog(Activity activity, BookMarkItem bookMarkItem) {
        View inflate = View.inflate(activity, R.layout.dialog_view_bookmark, null);
        TextView textView = (TextView) inflate.findViewById(R.id.bookmark_title);
        TextView textView2 = (TextView) inflate.findViewById(R.id.bookmark_url);
        TextView textView3 = (TextView) inflate.findViewById(R.id.bookmark_folder);
        StringBuilder sb = new StringBuilder("<b>");
        sb.append(activity.getString(R.string.hint_title));
        sb.append(":</b> ");
        sb.append(bookMarkItem.getTitle() == null ? "" : bookMarkItem.getTitle());
        textView.setText(Html.fromHtml(sb.toString()));
        StringBuilder sb2 = new StringBuilder("<b>");
        sb2.append(activity.getString(R.string.hint_url));
        sb2.append(":</b> ");
        sb2.append(bookMarkItem.getUrl() != null ? bookMarkItem.getUrl() : "");
        textView2.setText(Html.fromHtml(sb2.toString()));
        if (!d43.m4749(bookMarkItem.getFolder())) {
            textView3.setText(Html.fromHtml("<b>" + activity.getString(R.string.action_folder) + ":</b> " + bookMarkItem.getFolder()));
        }
        new ei1(activity).title(R.string.bookmark).canceledOnTouchOutside(false).positiveText(R.string.dialog_open_new_tab).negativeText(R.string.close).customView(inflate, true).onPositive(new li1() { // from class: acr.browser.lightning.dialog.LightningDialogBuilder.8
            final /* synthetic */ BookMarkItem val$item;

            public AnonymousClass8(BookMarkItem bookMarkItem2) {
                r2 = bookMarkItem2;
            }

            @Override // i.li1
            public void onClick(mi1 mi1Var, m30 m30Var) {
                LightningDialogBuilder.this.mEventBus.m7683(new BrowserEvents.OpenUrlInNewTab(r2.getUrl(), BrowserEvents.OpenUrlInNewTab.Location.NEW_TAB));
            }
        }).show();
    }
}
