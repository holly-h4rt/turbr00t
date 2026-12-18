package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.GrabberActivity;
import acr.browser.lightning.activity.PageResourceListActivity;
import acr.browser.lightning.bottomsheets.PopupBottomSheet;
import acr.browser.lightning.bottomsheets.PreviewBottomSheet;
import acr.browser.lightning.dialog.DataUsageDialog;
import acr.browser.lightning.dialog.MultiPostSocialMediaDownloadDialog;
import acr.browser.lightning.view.BannerView;
import acr.browser.lightning.view.ReorderableSelectableAdapter;
import acr.browser.lightning.view.ReorderableSelectableMenuAdapter;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.PopupMenu;
import androidx.transition.AutoTransition;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.HostSource;
import com.aspsine.multithreaddownload.core.BannerInfo;
import com.aspsine.multithreaddownload.core.ToolbarMenuInfo;
import com.aspsine.multithreaddownload.util.DomainPartLimit;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.timepicker.MaterialTimePicker;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DomainPartLimitActivity;
import idm.internet.download.manager.MainActivity;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class r60 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f12760;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f12761;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f12762;

    public /* synthetic */ r60(int i2, Object obj, Object obj2) {
        this.f12760 = i2;
        this.f12761 = obj;
        this.f12762 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PopupMenu popupMenu;
        PopupMenu.OnMenuItemClickListener i80Var;
        int i2 = this.f12760;
        Object obj = this.f12762;
        Object obj2 = this.f12761;
        final int i3 = 0;
        final int i4 = 1;
        switch (i2) {
            case 0:
                ((ei1) obj2).titleRightIconClickListener.mo2112((mi1) obj, view);
                return;
            case 1:
                kf kfVar = (kf) obj2;
                mc mcVar = (mc) obj;
                boolean z = kfVar.f8388;
                bi1 bi1Var = kfVar.f8389;
                if (!z) {
                    if (bi1Var != null) {
                        bi1Var.m3791(mcVar);
                        return;
                    }
                    return;
                }
                if (bi1Var != null) {
                    bi1Var.m3791(mcVar);
                }
                HashSet hashSet = kfVar.f8393;
                String m4429 = d43.m4429(mcVar.f9548);
                if (TextUtils.isEmpty(m4429)) {
                    return;
                }
                if (!hashSet.add(m4429)) {
                    hashSet.remove(m4429);
                }
                kfVar.notifyDataSetChanged();
                z4 z4Var = kfVar.f8394;
                if (z4Var != null) {
                    z4Var.run();
                    return;
                }
                return;
            case 2:
                BannerView.m1774((BannerView) obj2, (BannerInfo) obj, view);
                return;
            case 3:
                ((BrowserActivity) obj2).lambda$setupToolbarShortcuts$28((ToolbarMenuInfo) obj, view);
                return;
            case 4:
                ((di1) obj2).mo2112((mi1) obj, view);
                return;
            case 5:
                ((DataUsageDialog) obj2).lambda$show$2((AtomicReference) obj, view);
                return;
            case 6:
                Activity activity = (Activity) obj2;
                ak0 ak0Var = (ak0) obj;
                if (idm.internet.download.manager.a.m10879(activity) || !idm.internet.download.manager.a.f18045.add(activity)) {
                    return;
                }
                new d60(i3, activity, activity.getApplicationContext(), ak0Var).execute();
                return;
            case 7:
                ur2 ur2Var = (ur2) obj2;
                CheckBox checkBox = (CheckBox) obj;
                if (ur2Var.m9539(view.getContext(), checkBox.isChecked())) {
                    return;
                }
                checkBox.setChecked(ur2Var.f14834);
                return;
            case 8:
                j80 j80Var = (j80) obj2;
                DomainPartLimitActivity domainPartLimitActivity = j80Var.f7635;
                popupMenu = new PopupMenu(domainPartLimitActivity, view);
                domainPartLimitActivity.getMenuInflater().inflate(R.menu.menu_password_row, popupMenu.getMenu());
                i80Var = new i80(j80Var, (DomainPartLimit) obj);
                break;
            case 9:
                ((GrabberActivity) obj2).lambda$showDialog$26((MaterialEditText) obj, view);
                return;
            case 10:
                fu0 fu0Var = (fu0) obj2;
                eu0 eu0Var = (eu0) obj;
                int adapterPosition = eu0Var.getAdapterPosition();
                if (adapterPosition != -1) {
                    ((HostSource) fu0Var.f5778.get(adapterPosition)).setSelection(eu0Var.f5208.isChecked());
                    p7.m8078().m8122(new h3(adapterPosition, 3, fu0Var));
                    fu0Var.notifyItemChanged(adapterPosition);
                    return;
                }
                return;
            case 11:
                final Activity activity2 = (Activity) obj2;
                final DialogInterface dialogInterface = (DialogInterface) obj;
                new ei1(activity2).canceledOnTouchOutside(false).title(R.string.set_token_manually).titleRightIcon(d43.m4716(activity2) ? R.drawable.ic_action_help_dark : R.drawable.ic_action_help, new b40(activity2, 4)).input((CharSequence) activity2.getString(R.string.enter_x_session_id, "Mega"), (CharSequence) null, false, (hi1) new jw0(13)).positiveText(R.string.action_save).negativeText(R.string.action_cancel).neutralText(R.string.reset).onNeutral(new li1() { // from class: i.ty0
                    @Override // i.li1
                    public final void onClick(mi1 mi1Var, m30 m30Var) {
                        int i5 = i3;
                        DialogInterface dialogInterface2 = dialogInterface;
                        d43.m4567(activity2).m7966(i5 != 0 ? mi1Var.f9660.getText().toString().trim() : "");
                        dialogInterface2.dismiss();
                    }
                }).onPositive(new li1() { // from class: i.ty0
                    @Override // i.li1
                    public final void onClick(mi1 mi1Var, m30 m30Var) {
                        int i5 = i4;
                        DialogInterface dialogInterface2 = dialogInterface;
                        d43.m4567(activity2).m7966(i5 != 0 ? mi1Var.f9660.getText().toString().trim() : "");
                        dialogInterface2.dismiss();
                    }
                }).show();
                return;
            case 12:
                Context context = (Context) ((fu0) obj2).f5779;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + ((qz0) obj).f12614));
                    if (!(context instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    context.startActivity(intent);
                    return;
                } catch (Exception e) {
                    d43.m4243(context, e);
                    return;
                }
            case 13:
                o11 o11Var = (o11) obj2;
                boolean isChecked = ((CheckBox) obj).isChecked();
                while (i3 < o11Var.getCount()) {
                    try {
                        ((p11) o11Var.getItem(i3)).f11446 = isChecked;
                        i3++;
                    } catch (Exception unused) {
                    }
                }
                o11Var.notifyDataSetChanged();
                return;
            case 14:
                p11 p11Var = (p11) obj2;
                boolean z2 = !p11Var.f11446;
                p11Var.f11446 = z2;
                ((q11) obj).f11933.setChecked(z2);
                return;
            case 15:
                MainActivity mainActivity = (MainActivity) obj2;
                View.OnClickListener onClickListener = (View.OnClickListener) obj;
                if (mainActivity.f17899.f10668) {
                    onClickListener.onClick(view);
                    return;
                } else {
                    mainActivity.m10780();
                    return;
                }
            case 16:
                MainActivity mainActivity2 = (MainActivity) obj2;
                int i5 = MainActivity.f17890;
                mainActivity2.startActivityForResult(new Intent(mainActivity2.getApplicationContext(), (Class<?>) rz0.m8960(mainActivity2.getApplicationContext(), true)).setAction("android.intent.action.WEB_SEARCH").putExtra("reordered", true).putExtra("extra_called_from_within_app", true).putExtra(SearchIntents.EXTRA_QUERY, mainActivity2.f17909).addFlags(131072), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedHeightMajor);
                view.postDelayed(new ym0((MenuItem) obj, 9), 200L);
                return;
            case 17:
                int i6 = MainActivity.f17890;
                ((MainActivity) obj2).m10794(true, false, (AutoTransition) obj);
                return;
            case 18:
                MainActivity.a aVar = (MainActivity.a) obj2;
                Map<CharSequence, CharSequence> additionalFileDetails = ((DownloadInfo) obj).getAdditionalFileDetails();
                if (additionalFileDetails != null && additionalFileDetails.size() != 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    for (Map.Entry<CharSequence, CharSequence> entry : additionalFileDetails.entrySet()) {
                        if (spannableStringBuilder.length() > 0) {
                            spannableStringBuilder.append((CharSequence) "\n");
                        }
                        spannableStringBuilder.append(entry.getKey()).append((CharSequence) ": ").append(entry.getValue());
                    }
                    popupMenu = new PopupMenu(aVar.getActivity(), view);
                    popupMenu.getMenu().add(1, 1, 1, d43.m4451(aVar.getActivity(), R.string.copy_x_clipboard, aVar.getString(R.string.additional_information)));
                    i80Var = new hu0(17, aVar, spannableStringBuilder);
                    break;
                } else {
                    return;
                }
                break;
            case 19:
                MaterialTimePicker.m3101((MaterialTimePicker) obj2, (ViewGroup) obj, view);
                return;
            case 20:
                jk1 jk1Var = (jk1) obj2;
                int adapterPosition2 = ((ik1) obj).getAdapterPosition();
                ck1 ck1Var = (ck1) jk1Var.getItem(adapterPosition2);
                boolean z3 = !ck1Var.f3766;
                for (int i7 = adapterPosition2; i7 < ck1Var.f3759; i7++) {
                    ((ck1) jk1Var.getItem(i7)).f3766 = z3;
                }
                jk1Var.m6324();
                jk1Var.notifyItemRangeChanged(adapterPosition2, ck1Var.f3759 - adapterPosition2);
                return;
            case 21:
                jk1 jk1Var2 = (jk1) obj2;
                int adapterPosition3 = ((gk1) obj).getAdapterPosition();
                ((ck1) jk1Var2.getItem(adapterPosition3)).f3766 = !r0.f3766;
                jk1Var2.m6324();
                jk1Var2.notifyItemChanged(adapterPosition3);
                return;
            case 22:
                MultiPostSocialMediaDownloadDialog.lambda$showDialog$3((MaterialEditText) obj2, (Activity) obj, view);
                return;
            case 23:
                ((PageResourceListActivity) obj2).lambda$onCreate$1((TextView) obj, view);
                return;
            case 24:
                PopupBottomSheet.m1203((PopupBottomSheet) obj2, (q) obj, view);
                return;
            case 25:
                ((PreviewBottomSheet) obj2).lambda$enableDownloadOption$36((String) obj, view);
                return;
            case 26:
                ReorderableSelectableAdapter.m2048((ReorderableSelectableAdapter) obj2, (androidx.recyclerview.widget.y) obj, view);
                return;
            case 27:
                ReorderableSelectableMenuAdapter.m2056((ReorderableSelectableMenuAdapter) obj2, (ReorderableSelectableMenuAdapter.ViewHolder) obj, view);
                return;
            case 28:
                ((Snackbar) obj2).lambda$setAction$0((View.OnClickListener) obj, view);
                return;
            default:
                ((Runnable) obj).run();
                ((rh2) obj2).dismiss();
                return;
        }
        popupMenu.setOnMenuItemClickListener(i80Var);
        popupMenu.show();
    }
}
