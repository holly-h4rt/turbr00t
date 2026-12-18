package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.MyAppCompatActivity;
import acr.browser.lightning.database.BookMarkItem;
import acr.browser.lightning.dialog.IActionableDialogStringResProvider;
import acr.browser.lightning.dialog.LightningDialogBuilder;
import acr.browser.lightning.view.FileNameView;
import acr.browser.lightning.view.IBookMarkListener;
import acr.browser.lightning.view.LightningView;
import acr.browser.lightning.view.LightningWebClient;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.webkit.HttpAuthHandler;
import android.widget.EditText;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.util.WebsiteLimit;
import com.rengwuxian.materialedittext.ESwitch;
import com.rengwuxian.materialedittext.MaterialAutoCompleteTextView;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import idm.internet.download.manager.ColorSelection;
import idm.internet.download.manager.Downloader;
import idm.internet.download.manager.MainActivity;
import idm.internet.download.manager.WebsiteDownloadLimit;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ti implements li1, l72, FileNameView.OnFileNameChangeListener {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f14085;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Object f14086;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f14087;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f14088;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f14089;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f14090;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f14091;

    public /* synthetic */ ti(BrowserActivity browserActivity, EditText editText, CheckBox checkBox, LightningView lightningView, String str, CheckBox checkBox2) {
        this.f14088 = 0;
        this.f14089 = browserActivity;
        this.f14085 = editText;
        this.f14086 = checkBox;
        this.f14091 = lightningView;
        this.f14090 = str;
        this.f14087 = checkBox2;
    }

    public /* synthetic */ ti(MyAppCompatActivity myAppCompatActivity, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i2) {
        this.f14088 = i2;
        this.f14089 = myAppCompatActivity;
        this.f14085 = obj;
        this.f14091 = obj2;
        this.f14090 = obj3;
        this.f14086 = obj4;
        this.f14087 = obj5;
    }

    public /* synthetic */ ti(LightningDialogBuilder lightningDialogBuilder, BookMarkItem bookMarkItem, EditText editText, EditText editText2, MaterialAutoCompleteTextView materialAutoCompleteTextView, Object obj, int i2) {
        this.f14088 = i2;
        this.f14089 = lightningDialogBuilder;
        this.f14086 = bookMarkItem;
        this.f14085 = editText;
        this.f14087 = editText2;
        this.f14091 = materialAutoCompleteTextView;
        this.f14090 = obj;
    }

    public /* synthetic */ ti(MaterialEditText materialEditText, MaterialEditText materialEditText2, CheckBox checkBox, String str, CheckBox checkBox2, HttpAuthHandler httpAuthHandler) {
        this.f14088 = 10;
        this.f14089 = materialEditText;
        this.f14085 = materialEditText2;
        this.f14086 = checkBox;
        this.f14090 = str;
        this.f14087 = checkBox2;
        this.f14091 = httpAuthHandler;
    }

    public /* synthetic */ ti(Object obj, Object obj2, KeyEvent.Callback callback, Object obj3, Object obj4, Object obj5, int i2) {
        this.f14088 = i2;
        this.f14089 = obj;
        this.f14085 = obj2;
        this.f14086 = callback;
        this.f14087 = obj3;
        this.f14091 = obj4;
        this.f14090 = obj5;
    }

    public /* synthetic */ ti(Object obj, Object obj2, String str, Object obj3, Object obj4, Object obj5, int i2) {
        this.f14088 = i2;
        this.f14089 = obj;
        this.f14085 = obj2;
        this.f14090 = str;
        this.f14086 = obj3;
        this.f14087 = obj4;
        this.f14091 = obj5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x008b, code lost:
    
        if (i.d43.f4106.get() != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0110, code lost:
    
        r9 = r9.getString(com.turbr00t.idm.R.string.torrent);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x010e, code lost:
    
        if (i.d43.f4106.get() != false) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0100 A[Catch: Exception -> 0x0152, PHI: r4 r9
      0x0100: PHI (r4v8 com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner) = 
      (r4v1 com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner)
      (r4v12 com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner)
     binds: [B:47:0x00fc, B:18:0x0080] A[DONT_GENERATE, DONT_INLINE]
      0x0100: PHI (r9v15 ??) = (r9v2 ??), (r9v22 ??) binds: [B:47:0x00fc, B:18:0x0080] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0152, blocks: (B:5:0x0021, B:7:0x0027, B:11:0x002f, B:13:0x0046, B:15:0x0054, B:17:0x0079, B:18:0x0080, B:20:0x0118, B:21:0x014f, B:24:0x0085, B:26:0x0110, B:27:0x0100, B:28:0x0120, B:29:0x0128, B:30:0x0130, B:31:0x0138, B:32:0x0140, B:33:0x0148, B:35:0x009d, B:37:0x00a3, B:40:0x00ab, B:42:0x00c2, B:44:0x00d0, B:46:0x00f5, B:47:0x00fc, B:49:0x0108), top: B:2:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0120 A[Catch: Exception -> 0x0152, PHI: r4 r9
      0x0120: PHI (r4v7 com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner) = 
      (r4v1 com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner)
      (r4v12 com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner)
     binds: [B:47:0x00fc, B:18:0x0080] A[DONT_GENERATE, DONT_INLINE]
      0x0120: PHI (r9v13 ??) = (r9v2 ??), (r9v22 ??) binds: [B:47:0x00fc, B:18:0x0080] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0152, blocks: (B:5:0x0021, B:7:0x0027, B:11:0x002f, B:13:0x0046, B:15:0x0054, B:17:0x0079, B:18:0x0080, B:20:0x0118, B:21:0x014f, B:24:0x0085, B:26:0x0110, B:27:0x0100, B:28:0x0120, B:29:0x0128, B:30:0x0130, B:31:0x0138, B:32:0x0140, B:33:0x0148, B:35:0x009d, B:37:0x00a3, B:40:0x00ab, B:42:0x00c2, B:44:0x00d0, B:46:0x00f5, B:47:0x00fc, B:49:0x0108), top: B:2:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0128 A[Catch: Exception -> 0x0152, PHI: r4 r9
      0x0128: PHI (r4v6 com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner) = 
      (r4v1 com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner)
      (r4v12 com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner)
     binds: [B:47:0x00fc, B:18:0x0080] A[DONT_GENERATE, DONT_INLINE]
      0x0128: PHI (r9v11 ??) = (r9v2 ??), (r9v22 ??) binds: [B:47:0x00fc, B:18:0x0080] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0152, blocks: (B:5:0x0021, B:7:0x0027, B:11:0x002f, B:13:0x0046, B:15:0x0054, B:17:0x0079, B:18:0x0080, B:20:0x0118, B:21:0x014f, B:24:0x0085, B:26:0x0110, B:27:0x0100, B:28:0x0120, B:29:0x0128, B:30:0x0130, B:31:0x0138, B:32:0x0140, B:33:0x0148, B:35:0x009d, B:37:0x00a3, B:40:0x00ab, B:42:0x00c2, B:44:0x00d0, B:46:0x00f5, B:47:0x00fc, B:49:0x0108), top: B:2:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0130 A[Catch: Exception -> 0x0152, PHI: r4 r9
      0x0130: PHI (r4v5 com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner) = 
      (r4v1 com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner)
      (r4v12 com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner)
     binds: [B:47:0x00fc, B:18:0x0080] A[DONT_GENERATE, DONT_INLINE]
      0x0130: PHI (r9v9 ??) = (r9v2 ??), (r9v22 ??) binds: [B:47:0x00fc, B:18:0x0080] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0152, blocks: (B:5:0x0021, B:7:0x0027, B:11:0x002f, B:13:0x0046, B:15:0x0054, B:17:0x0079, B:18:0x0080, B:20:0x0118, B:21:0x014f, B:24:0x0085, B:26:0x0110, B:27:0x0100, B:28:0x0120, B:29:0x0128, B:30:0x0130, B:31:0x0138, B:32:0x0140, B:33:0x0148, B:35:0x009d, B:37:0x00a3, B:40:0x00ab, B:42:0x00c2, B:44:0x00d0, B:46:0x00f5, B:47:0x00fc, B:49:0x0108), top: B:2:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0138 A[Catch: Exception -> 0x0152, PHI: r4 r9
      0x0138: PHI (r4v4 com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner) = 
      (r4v1 com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner)
      (r4v12 com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner)
     binds: [B:47:0x00fc, B:18:0x0080] A[DONT_GENERATE, DONT_INLINE]
      0x0138: PHI (r9v7 ??) = (r9v2 ??), (r9v22 ??) binds: [B:47:0x00fc, B:18:0x0080] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0152, blocks: (B:5:0x0021, B:7:0x0027, B:11:0x002f, B:13:0x0046, B:15:0x0054, B:17:0x0079, B:18:0x0080, B:20:0x0118, B:21:0x014f, B:24:0x0085, B:26:0x0110, B:27:0x0100, B:28:0x0120, B:29:0x0128, B:30:0x0130, B:31:0x0138, B:32:0x0140, B:33:0x0148, B:35:0x009d, B:37:0x00a3, B:40:0x00ab, B:42:0x00c2, B:44:0x00d0, B:46:0x00f5, B:47:0x00fc, B:49:0x0108), top: B:2:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0140 A[Catch: Exception -> 0x0152, PHI: r4 r9
      0x0140: PHI (r4v3 com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner) = 
      (r4v1 com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner)
      (r4v12 com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner)
     binds: [B:47:0x00fc, B:18:0x0080] A[DONT_GENERATE, DONT_INLINE]
      0x0140: PHI (r9v5 ??) = (r9v2 ??), (r9v22 ??) binds: [B:47:0x00fc, B:18:0x0080] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0152, blocks: (B:5:0x0021, B:7:0x0027, B:11:0x002f, B:13:0x0046, B:15:0x0054, B:17:0x0079, B:18:0x0080, B:20:0x0118, B:21:0x014f, B:24:0x0085, B:26:0x0110, B:27:0x0100, B:28:0x0120, B:29:0x0128, B:30:0x0130, B:31:0x0138, B:32:0x0140, B:33:0x0148, B:35:0x009d, B:37:0x00a3, B:40:0x00ab, B:42:0x00c2, B:44:0x00d0, B:46:0x00f5, B:47:0x00fc, B:49:0x0108), top: B:2:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0148 A[Catch: Exception -> 0x0152, PHI: r4 r9
      0x0148: PHI (r4v2 com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner) = 
      (r4v1 com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner)
      (r4v12 com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner)
     binds: [B:47:0x00fc, B:18:0x0080] A[DONT_GENERATE, DONT_INLINE]
      0x0148: PHI (r9v3 ??) = (r9v2 ??), (r9v22 ??) binds: [B:47:0x00fc, B:18:0x0080] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0152, blocks: (B:5:0x0021, B:7:0x0027, B:11:0x002f, B:13:0x0046, B:15:0x0054, B:17:0x0079, B:18:0x0080, B:20:0x0118, B:21:0x014f, B:24:0x0085, B:26:0x0110, B:27:0x0100, B:28:0x0120, B:29:0x0128, B:30:0x0130, B:31:0x0138, B:32:0x0140, B:33:0x0148, B:35:0x009d, B:37:0x00a3, B:40:0x00ab, B:42:0x00c2, B:44:0x00d0, B:46:0x00f5, B:47:0x00fc, B:49:0x0108), top: B:2:0x0011 }] */
    /* JADX WARN: Type inference failed for: r9v11, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r9v13, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r9v15, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r9v2, types: [android.content.Context, idm.internet.download.manager.Downloader] */
    /* JADX WARN: Type inference failed for: r9v22, types: [android.content.Context, idm.internet.download.manager.MainActivity] */
    /* JADX WARN: Type inference failed for: r9v3, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r9v5, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r9v7, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r9v9, types: [android.content.Context] */
    @Override // acr.browser.lightning.view.FileNameView.OnFileNameChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void afterFileNameChangeChanged(String str) {
        ?? r9;
        MaterialBetterSpinner materialBetterSpinner;
        String string;
        Context context;
        Context context2;
        int i2 = this.f14088;
        Object obj = this.f14090;
        Object obj2 = this.f14091;
        Object obj3 = this.f14087;
        Object obj4 = this.f14086;
        Object obj5 = this.f14085;
        Object obj6 = this.f14089;
        try {
            if (i2 != 6) {
                r9 = (MainActivity) obj6;
                DownloadInfo downloadInfo = (DownloadInfo) obj5;
                materialBetterSpinner = (MaterialBetterSpinner) obj4;
                StringBuilder sb = (StringBuilder) obj3;
                StringBuilder sb2 = (StringBuilder) obj2;
                MaterialEditText materialEditText = (MaterialEditText) obj;
                int i3 = MainActivity.f17890;
                if (!downloadInfo.isTorrent() || !d43.f4106.get()) {
                    int m4533 = d43.m4533(str, downloadInfo.getContentType());
                    materialBetterSpinner.setTag(Integer.valueOf(m4533));
                    if (!r9.O.get() && sb.toString().equals(sb2.toString())) {
                        downloadInfo.setDir(d43.m4505(r9.getApplicationContext(), sb2.toString(), m4533, downloadInfo.isHidden()));
                        if (!d43.m4273(downloadInfo.getDir(), materialEditText.getText())) {
                            materialEditText.setTextProgrammatically(downloadInfo.getDir());
                        }
                    }
                    switch (m4533) {
                        case 1:
                            string = r9.getString(R.string.compressed);
                            break;
                        case 2:
                            string = r9.getString(R.string.document);
                            break;
                        case 3:
                            string = r9.getString(R.string.music);
                            break;
                        case 4:
                            string = r9.getString(R.string.video);
                            break;
                        case 5:
                            string = r9.getString(R.string.photo);
                            break;
                        case 6:
                            string = r9.getString(R.string.program);
                            break;
                        case 7:
                        default:
                            context2 = r9;
                            string = context2.getString(R.string.other);
                            break;
                        case 8:
                            context2 = r9;
                            context = r9;
                            break;
                        case 9:
                            string = r9.getString(R.string.subtitle);
                            break;
                    }
                } else {
                    return;
                }
            } else {
                r9 = (Downloader) obj6;
                DownloadInfo downloadInfo2 = (DownloadInfo) obj5;
                materialBetterSpinner = (MaterialBetterSpinner) obj4;
                StringBuilder sb3 = (StringBuilder) obj3;
                StringBuilder sb4 = (StringBuilder) obj2;
                MaterialEditText materialEditText2 = (MaterialEditText) obj;
                int i4 = Downloader.f17708;
                if (!downloadInfo2.isTorrent() || !d43.f4106.get()) {
                    int m45332 = d43.m4533(str, downloadInfo2.getContentType());
                    materialBetterSpinner.setTag(Integer.valueOf(m45332));
                    if (!r9.f17713.get() && sb3.toString().equals(sb4.toString())) {
                        downloadInfo2.setDir(d43.m4505(r9.getApplicationContext(), sb4.toString(), m45332, downloadInfo2.isHidden()));
                        if (!d43.m4273(downloadInfo2.getDir(), materialEditText2.getText())) {
                            materialEditText2.setTextProgrammatically(downloadInfo2.getDir());
                        }
                    }
                    switch (m45332) {
                        case 1:
                            break;
                        case 2:
                            break;
                        case 3:
                            break;
                        case 4:
                            break;
                        case 5:
                            break;
                        case 6:
                            break;
                        case 7:
                        default:
                            context2 = r9;
                            string = context2.getString(R.string.other);
                            break;
                        case 8:
                            context2 = r9;
                            context = r9;
                            break;
                        case 9:
                            break;
                    }
                } else {
                    return;
                }
            }
            materialBetterSpinner.setText(string);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0013. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0278  */
    @Override // i.li1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(final mi1 mi1Var, m30 m30Var) {
        String string;
        String string2;
        String string3;
        ei1 onNeutral;
        ei1 title;
        int i2;
        int i3 = this.f14088;
        Object obj = this.f14087;
        Object obj2 = this.f14086;
        Object obj3 = this.f14090;
        Object obj4 = this.f14091;
        Object obj5 = this.f14085;
        Object obj6 = this.f14089;
        int i4 = 2;
        boolean z = true;
        boolean z2 = false;
        switch (i3) {
            case 0:
                ((BrowserActivity) obj6).lambda$openCloneTab$139((EditText) obj5, (CheckBox) obj2, (LightningView) obj4, (String) obj3, (CheckBox) obj, mi1Var, m30Var);
                return;
            case 1:
            case 6:
            default:
                WebsiteDownloadLimit websiteDownloadLimit = (WebsiteDownloadLimit) obj6;
                WebsiteLimit websiteLimit = (WebsiteLimit) obj3;
                CheckBox checkBox = (CheckBox) obj2;
                CheckBox checkBox2 = (CheckBox) obj;
                int i5 = WebsiteDownloadLimit.f18038;
                String m9734 = vs1.m9734((MaterialEditText) obj5);
                String obj7 = ((MaterialEditText) obj4).getText().toString();
                if (m9734.length() <= 0 || obj7.length() <= 0) {
                    title = new ei1(websiteDownloadLimit).title(websiteDownloadLimit.getString(R.string.title_error) + "!");
                    i2 = R.string.err_fill_all_fields;
                } else {
                    String m4514 = d43.m4514(m9734);
                    if (!d43.m4749(m4514)) {
                        mi1Var.dismiss();
                        new d60(websiteDownloadLimit, new ck(websiteLimit, m4514, obj7, checkBox, checkBox2)).execute();
                        return;
                    }
                    title = new ei1(websiteDownloadLimit).title(websiteDownloadLimit.getString(R.string.title_error) + "!");
                    i2 = R.string.invalid_url;
                }
                onNeutral = title.content(websiteDownloadLimit.getString(i2)).positiveText(websiteDownloadLimit.getString(R.string.action_ok));
                onNeutral.show();
                return;
            case 2:
                ColorSelection colorSelection = (ColorSelection) obj6;
                MaterialEditText materialEditText = (MaterialEditText) obj5;
                MaterialEditText materialEditText2 = (MaterialEditText) obj2;
                MaterialEditText materialEditText3 = (MaterialEditText) obj;
                MaterialEditText materialEditText4 = (MaterialEditText) obj4;
                String str = (String) obj3;
                int i6 = ColorSelection.f17589;
                if (materialEditText.getText().toString().trim().length() == 0) {
                    string = colorSelection.getString(R.string.err_title_missing);
                } else {
                    if (materialEditText.length() > materialEditText.getMaxCharacters()) {
                        string = colorSelection.getString(R.string.err_length_more_than_x, Integer.valueOf(materialEditText.getMaxCharacters()));
                    }
                    if (materialEditText2.getText().toString().trim().length() != 0) {
                        string2 = colorSelection.getString(R.string.err_desc_missing);
                    } else {
                        if (materialEditText2.length() > materialEditText2.getMaxCharacters()) {
                            string2 = colorSelection.getString(R.string.err_length_more_than_x, Integer.valueOf(materialEditText2.getMaxCharacters()));
                        }
                        if (materialEditText3.getText().toString().trim().length() != 0) {
                            if (materialEditText3.length() > materialEditText3.getMaxCharacters()) {
                                string3 = colorSelection.getString(R.string.err_length_more_than_x, Integer.valueOf(materialEditText3.getMaxCharacters()));
                            }
                            if (materialEditText4.length() <= materialEditText4.getMaxCharacters()) {
                                materialEditText4.setError(colorSelection.getString(R.string.err_length_more_than_x, Integer.valueOf(materialEditText4.getMaxCharacters())));
                            } else {
                                z2 = z;
                            }
                            if (z2) {
                                return;
                            }
                            new ls(colorSelection, mi1Var, str, vs1.m9734(materialEditText), vs1.m9734(materialEditText2), vs1.m9734(materialEditText3), vs1.m9734(materialEditText4), colorSelection.f17594).execute();
                            return;
                        }
                        string3 = colorSelection.getString(R.string.err_author_missing);
                        materialEditText3.setError(string3);
                        z = false;
                        if (materialEditText4.length() <= materialEditText4.getMaxCharacters()) {
                        }
                        if (z2) {
                        }
                    }
                    materialEditText2.setError(string2);
                    z = false;
                    if (materialEditText3.getText().toString().trim().length() != 0) {
                    }
                    materialEditText3.setError(string3);
                    z = false;
                    if (materialEditText4.length() <= materialEditText4.getMaxCharacters()) {
                    }
                    if (z2) {
                    }
                }
                materialEditText.setError(string);
                z = false;
                if (materialEditText2.getText().toString().trim().length() != 0) {
                }
                materialEditText2.setError(string2);
                z = false;
                if (materialEditText3.getText().toString().trim().length() != 0) {
                }
                materialEditText3.setError(string3);
                z = false;
                if (materialEditText4.length() <= materialEditText4.getMaxCharacters()) {
                }
                if (z2) {
                }
            case 3:
                d43.m4567((Activity) obj6).m7940(d43.m4499(0, ((MaterialEditText) obj2).getText().toString().trim()), d43.m4499(0, ((MaterialEditText) obj4).getText().toString().trim()), ((ESwitch) obj5).isChecked(), ((ESwitch) obj).isChecked());
                ((z4) obj3).run();
                return;
            case 4:
                idm.internet.download.manager.a.m10869((c01) obj6, TextUtils.concat((CharSequence) obj5, " - ", (String) obj3), (IActionableDialogStringResProvider) obj2, (List) obj, (n9) obj4, null, null, true);
                mi1Var.dismiss();
                return;
            case 5:
                final o50 o50Var = (o50) obj6;
                List list = (List) obj5;
                final Activity activity = (Activity) obj2;
                final DownloadInfo downloadInfo = (DownloadInfo) obj;
                final List list2 = (List) obj4;
                final mi1 mi1Var2 = (mi1) obj3;
                if (mi1Var.m7286() == -1) {
                    he0.m5797(R.string.select_an_option, mi1Var.f9645).show();
                    return;
                }
                final DownloadInfo downloadInfo2 = ((oc2) list.get(mi1Var.m7286())).f10657;
                final int i7 = 0;
                ei1 onPositive = new ei1(activity).cancelable(false).title(R.string.confirm).content(d43.m4451(activity, R.string.q_confirm_x, activity.getString(R.string.update_existing_link))).negativeText(R.string.action_cancel).neutralText(R.string.update).positiveText(R.string.update_download).onNegative(new l50(i4)).onPositive(new li1(o50Var, activity, downloadInfo2, downloadInfo, list2, mi1Var, mi1Var2, i7) { // from class: i.m50

                    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
                    public final /* synthetic */ List f9398;

                    /* renamed from: ۦۖۖ, reason: contains not printable characters */
                    public final /* synthetic */ mi1 f9399;

                    /* renamed from: ۦۖۗ, reason: contains not printable characters */
                    public final /* synthetic */ mi1 f9400;

                    /* renamed from: ۦۖۘ, reason: contains not printable characters */
                    public final /* synthetic */ int f9401;

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ Activity f9402;

                    /* renamed from: ۦۖۜ, reason: contains not printable characters */
                    public final /* synthetic */ DownloadInfo f9403;

                    /* renamed from: ۦۖ۟, reason: contains not printable characters */
                    public final /* synthetic */ DownloadInfo f9404;

                    {
                        this.f9401 = i7;
                        this.f9402 = activity;
                        this.f9404 = downloadInfo2;
                        this.f9403 = downloadInfo;
                        this.f9398 = list2;
                        this.f9399 = mi1Var;
                        this.f9400 = mi1Var2;
                    }

                    @Override // i.li1
                    public final void onClick(mi1 mi1Var3, m30 m30Var2) {
                        int i8 = this.f9401;
                        Activity activity2 = this.f9402;
                        DownloadInfo downloadInfo3 = this.f9404;
                        DownloadInfo downloadInfo4 = this.f9403;
                        (i8 != 0 ? new n50(activity2, downloadInfo3, downloadInfo4, this.f9398, activity2, mi1Var3, this.f9399, this.f9400, 1) : new n50(activity2, downloadInfo3, downloadInfo4, this.f9398, activity2, mi1Var3, this.f9399, this.f9400, 0)).execute();
                    }
                });
                final int i8 = 1;
                onNeutral = onPositive.onNeutral(new li1(o50Var, activity, downloadInfo2, downloadInfo, list2, mi1Var, mi1Var2, i8) { // from class: i.m50

                    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
                    public final /* synthetic */ List f9398;

                    /* renamed from: ۦۖۖ, reason: contains not printable characters */
                    public final /* synthetic */ mi1 f9399;

                    /* renamed from: ۦۖۗ, reason: contains not printable characters */
                    public final /* synthetic */ mi1 f9400;

                    /* renamed from: ۦۖۘ, reason: contains not printable characters */
                    public final /* synthetic */ int f9401;

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ Activity f9402;

                    /* renamed from: ۦۖۜ, reason: contains not printable characters */
                    public final /* synthetic */ DownloadInfo f9403;

                    /* renamed from: ۦۖ۟, reason: contains not printable characters */
                    public final /* synthetic */ DownloadInfo f9404;

                    {
                        this.f9401 = i8;
                        this.f9402 = activity;
                        this.f9404 = downloadInfo2;
                        this.f9403 = downloadInfo;
                        this.f9398 = list2;
                        this.f9399 = mi1Var;
                        this.f9400 = mi1Var2;
                    }

                    @Override // i.li1
                    public final void onClick(mi1 mi1Var3, m30 m30Var2) {
                        int i82 = this.f9401;
                        Activity activity2 = this.f9402;
                        DownloadInfo downloadInfo3 = this.f9404;
                        DownloadInfo downloadInfo4 = this.f9403;
                        (i82 != 0 ? new n50(activity2, downloadInfo3, downloadInfo4, this.f9398, activity2, mi1Var3, this.f9399, this.f9400, 1) : new n50(activity2, downloadInfo3, downloadInfo4, this.f9398, activity2, mi1Var3, this.f9399, this.f9400, 0)).execute();
                    }
                });
                onNeutral.show();
                return;
            case 7:
                ((LightningDialogBuilder) obj6).lambda$showEditBookmarkDialog$0((BookMarkItem) obj2, (EditText) obj5, (EditText) obj, (MaterialAutoCompleteTextView) obj4, (Activity) obj3, mi1Var, m30Var);
                return;
            case 8:
                ((LightningDialogBuilder) obj6).lambda$showAddBookmarkDialog$6((BookMarkItem) obj2, (EditText) obj5, (EditText) obj, (MaterialAutoCompleteTextView) obj4, (IBookMarkListener) obj3, mi1Var, m30Var);
                return;
            case 9:
                LightningDialogBuilder.lambda$showLongPressImageDialog$17((p81) obj6, (MaterialEditText) obj5, (String) obj3, (FileNameView) obj2, (String) obj, (String) obj4, mi1Var, m30Var);
                return;
            case 10:
                LightningWebClient.lambda$onReceivedHttpAuthRequest$6((MaterialEditText) obj6, (MaterialEditText) obj5, (CheckBox) obj2, (String) obj3, (CheckBox) obj, (HttpAuthHandler) obj4, mi1Var, m30Var);
                return;
        }
    }

    @Override // i.l72
    /* renamed from: ۦۖ۫ */
    public void mo1160(l72 l72Var) {
        ((BrowserActivity) this.f14089).lambda$openSavePage$127((ArrayList) this.f14085, (LightningView) this.f14091, (String) this.f14090, (String) this.f14086, (String) this.f14087, l72Var);
    }
}
