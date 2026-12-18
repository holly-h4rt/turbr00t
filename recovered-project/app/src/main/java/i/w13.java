package i;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import carbon.widget.CheckBox;
import com.rengwuxian.materialedittext.ESwitch;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import idm.internet.download.manager.userscript.activities.UserScriptPermissionActivity;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class w13 extends et0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean f15524;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public View f15525;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ UserScriptPermissionActivity f15526;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w13(UserScriptPermissionActivity userScriptPermissionActivity, ArrayList arrayList, boolean z) {
        super(z ? dt0.f4602 : dt0.f4603, arrayList, true);
        this.f15526 = userScriptPermissionActivity;
        this.f15524 = true;
    }

    @Override // i.et0
    public final View getFooterView(et0 et0Var, LayoutInflater layoutInflater, ViewGroup viewGroup) {
        UserScriptPermissionActivity userScriptPermissionActivity = this.f15526;
        if (userScriptPermissionActivity.f18320 == null) {
            View inflate = layoutInflater.inflate(R.layout.footer_userscript_hosts, viewGroup, false);
            userScriptPermissionActivity.f18320 = inflate;
            final MaterialEditText materialEditText = (MaterialEditText) inflate.findViewById(R.id.etHost);
            userScriptPermissionActivity.f18320.findViewById(R.id.btnAddHost).setOnClickListener(new ck2(3, this, materialEditText));
            materialEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: i.t13
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                    if (i2 != 6) {
                        return false;
                    }
                    UserScriptPermissionActivity.m10993(w13.this.f15526, materialEditText);
                    return true;
                }
            });
            userScriptPermissionActivity.m10996();
        }
        return userScriptPermissionActivity.f18320;
    }

    @Override // i.et0
    public final View getHeaderView(et0 et0Var, LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (this.f15525 == null) {
            View inflate = layoutInflater.inflate(R.layout.header_userscript_permission, viewGroup, false);
            this.f15525 = inflate;
            TextView textView = (TextView) inflate.findViewById(R.id.tvScriptName);
            TextView textView2 = (TextView) this.f15525.findViewById(R.id.tvScriptDescription);
            View findViewById = this.f15525.findViewById(R.id.llDownloadOptions);
            ESwitch eSwitch = (ESwitch) this.f15525.findViewById(R.id.switchAllowDownload);
            ESwitch eSwitch2 = (ESwitch) this.f15525.findViewById(R.id.switchShowToast);
            CheckBox checkBox = (CheckBox) this.f15525.findViewById(R.id.checkboxSelectAll);
            ESwitch eSwitch3 = (ESwitch) this.f15525.findViewById(R.id.switchGrantAll);
            UserScriptPermissionActivity userScriptPermissionActivity = this.f15526;
            textView.setText(userScriptPermissionActivity.f18318.getName());
            textView2.setText(userScriptPermissionActivity.f18318.getDescription());
            if (userScriptPermissionActivity.f18318.isDownloadUsed()) {
                findViewById.setVisibility(0);
                eSwitch.setChecked(userScriptPermissionActivity.f18318.isAllowDownloadWithoutConfirmation());
                eSwitch2.setChecked(userScriptPermissionActivity.f18318.isShowToastWhenDownloading());
            }
            if (userScriptPermissionActivity.f18318.getGrantedPermissions().contains("*")) {
                eSwitch3.setChecked(true);
                this.f15524 = false;
                checkBox.setEnabled(false);
            }
            eSwitch3.setOnCheckedChangeListener(new a5(6, this, checkBox));
            checkBox.setOnCheckedChangeListener(new xh1(this, 17));
        }
        return this.f15525;
    }

    @Override // i.et0
    public final Object getItemInstance() {
        return new x13("", "", false);
    }

    @Override // i.et0
    public final void onBindViewHolder(et0 et0Var, gt0 gt0Var, int i2) {
        if (gt0Var instanceof v13) {
            x13 x13Var = (x13) et0Var.getItem(i2);
            v13 v13Var = (v13) gt0Var;
            w13 w13Var = v13Var.f14954;
            TextView textView = v13Var.f14957;
            textView.setText(x13Var.f16026);
            CheckBox checkBox = v13Var.f14956;
            checkBox.setChecked(x13Var.f16027);
            boolean isEmpty = TextUtils.isEmpty(x13Var.f16025);
            ImageView imageView = v13Var.f14958;
            imageView.setVisibility(!isEmpty ? 0 : 8);
            textView.setEnabled(w13Var.f15524);
            checkBox.m2626(w13Var.f15526, w13Var.f15524);
            imageView.setEnabled(w13Var.f15524);
            v13Var.f14955.setEnabled(w13Var.f15524);
        }
    }

    @Override // i.et0
    public final gt0 onCreateViewHolder(et0 et0Var, ViewGroup viewGroup, int i2) {
        return new v13(this, zw1.m10442(viewGroup, R.layout.item_userscript_permission, viewGroup, false));
    }
}
