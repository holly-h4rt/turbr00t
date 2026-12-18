package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.HideElementFilterSourceActivity;
import acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity;
import acr.browser.lightning.view.ESearchView;
import acr.browser.lightning.view.IDMDownloadListener;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.PopupMenu;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.StringPair;
import com.aspsine.multithreaddownload.core.MenuStripInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import idm.internet.download.manager.Downloader;
import idm.internet.download.manager.MainActivity;
import idm.internet.download.manager.userscript.UserScriptWebsiteSource;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class nk implements View.OnClickListener {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f10280;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f10281;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f10282;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f10283;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f10284;

    public /* synthetic */ nk(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f10281 = i2;
        this.f10282 = obj;
        this.f10284 = obj2;
        this.f10283 = obj3;
        this.f10280 = obj4;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Activity activity;
        DialogInterface dialogInterface;
        DownloadInfo downloadInfo;
        TextView textView;
        int i2 = this.f10281;
        Object obj = this.f10280;
        Object obj2 = this.f10283;
        Object obj3 = this.f10284;
        Object obj4 = this.f10282;
        switch (i2) {
            case 0:
                BrowserActivity.lambda$showHideElementFiltersOverlay$104((ArrayList) obj4, (HashSet) obj3, (androidx.recyclerview.widget.m) obj2, (Runnable[]) obj, view);
                return;
            case 1:
                ((ur2) obj4).m9540((Activity) obj3, (DialogInterface) obj2, ((CheckBox) obj).isChecked());
                return;
            case 2:
                activity = (Downloader) obj4;
                dialogInterface = (DialogInterface) obj3;
                downloadInfo = (DownloadInfo) obj2;
                textView = (TextView) obj;
                int i3 = Downloader.f17708;
                break;
            case 3:
                Downloader downloader = (Downloader) obj4;
                DownloadInfo downloadInfo2 = (DownloadInfo) obj3;
                AtomicReference atomicReference = (AtomicReference) obj2;
                List list = (List) obj;
                int i4 = Downloader.f17708;
                if (!downloadInfo2.isConnectOk()) {
                    new ei1(downloader).canceledOnTouchOutside(false).title(R.string.fetching_file_details).content(R.string.please_wait).negativeText(R.string.force_update).positiveText(R.string.action_ok).onNegative(new g4(downloader, atomicReference, downloadInfo2, list, 12)).show();
                    return;
                }
                mi1 mi1Var = (mi1) atomicReference.get();
                Set set = idm.internet.download.manager.a.f18045;
                if (mi1Var != null) {
                    new o50(mi1Var, downloader, downloadInfo2, true, list, mi1Var).execute();
                    return;
                }
                return;
            case 4:
                ((HideElementFilterSourceActivity) obj4).lambda$setupSearchModeToggle$10((ESearchView) obj3, (EditText) obj2, (Integer) obj, view);
                return;
            case 5:
                ((IDMDownloadListener) obj4).lambda$showAddDialog$19((DialogInterface) obj3, (DownloadInfo) obj2, (TextView) obj, view);
                return;
            case 6:
                Context context = (Context) obj4;
                String str = (String) obj2;
                PopupMenu popupMenu = new PopupMenu(context, (TextView) obj3);
                popupMenu.getMenu().add(1, 1, 1, context.getString(R.string.copy_x_clipboard, str));
                popupMenu.getMenu().add(1, 2, 1, context.getString(R.string.compare_with_hash_in_clipboard));
                popupMenu.setOnMenuItemClickListener(new m1(context, (StringPair) obj, str, 26));
                popupMenu.show();
                return;
            case 7:
                activity = (MainActivity) obj4;
                dialogInterface = (DialogInterface) obj3;
                downloadInfo = (DownloadInfo) obj2;
                textView = (TextView) obj;
                int i5 = MainActivity.f17890;
                break;
            case 8:
                ((ShortcutMenuStripSettingsActivity.ShortcutAdapter) obj4).lambda$showSelectionDialog$14((AtomicReference) obj3, (ImageView) obj2, (MenuStripInfo) obj, view);
                return;
            case 9:
                MaterialEditText materialEditText = (MaterialEditText) obj2;
                ((ImageView) obj4).setVisibility(0);
                ((TextView) obj3).setVisibility(0);
                materialEditText.setVisibility(8);
                ((ImageView) obj).setVisibility(8);
                materialEditText.setText((CharSequence) null);
                rz0.m9020(materialEditText);
                return;
            default:
                sz2 sz2Var = (sz2) obj4;
                mi1 mi1Var2 = (mi1) obj;
                UserScriptWebsiteSource m9217 = sz2Var.m9217((EditText) obj3, (EditText) obj2, false, -1L);
                if (m9217 != null) {
                    String url = m9217.getUrl();
                    rz0.m9019(mi1Var2.getWindow());
                    sz2Var.m9214(url);
                    sz2Var.f13690.postDelayed(new re(mi1Var2, 7), 2000L);
                    return;
                }
                return;
        }
        idm.internet.download.manager.a.m10882(activity, dialogInterface, downloadInfo, textView);
    }
}
