package i;

import acr.browser.lightning.bottomsheets.PreviewBottomSheet;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import carbon.widget.CheckBox;
import com.turbr00t.idm.R;
import idm.internet.download.manager.userscript.activities.UserScriptPermissionActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class v13 extends gt0 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ w13 f14954;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final View f14955;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final CheckBox f14956;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final TextView f14957;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final ImageView f14958;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v13(w13 w13Var, View view) {
        super(view);
        this.f14954 = w13Var;
        this.f14955 = view;
        this.f14957 = (TextView) view.findViewById(R.id.tvPermissionName);
        this.f14956 = (CheckBox) view.findViewById(R.id.checkBoxGrant);
        ImageView imageView = (ImageView) view.findViewById(R.id.ivHelpIcon);
        this.f14958 = imageView;
        final int i2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: i.u13

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ v13 f14388;

            {
                this.f14388 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i3 = i2;
                v13 v13Var = this.f14388;
                if (i3 != 0) {
                    w13 w13Var2 = v13Var.f14954;
                    int adapterPosition = v13Var.getAdapterPosition();
                    if (adapterPosition >= 0) {
                        ((x13) w13Var2.getItem(adapterPosition)).f16027 = !r0.f16027;
                        w13Var2.notifyItemChanged(adapterPosition);
                        return;
                    }
                    return;
                }
                w13 w13Var3 = v13Var.f14954;
                int adapterPosition2 = v13Var.getAdapterPosition();
                if (adapterPosition2 >= 0) {
                    Object item = w13Var3.getItem(adapterPosition2);
                    UserScriptPermissionActivity userScriptPermissionActivity = w13Var3.f15526;
                    x13 x13Var = (x13) item;
                    if (TextUtils.isEmpty(x13Var.f16025)) {
                        return;
                    }
                    PreviewBottomSheet.newInstance(userScriptPermissionActivity, x13Var.f16025, userScriptPermissionActivity.f18317).show(userScriptPermissionActivity);
                }
            }
        });
        final int i3 = 1;
        view.setOnClickListener(new View.OnClickListener(this) { // from class: i.u13

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ v13 f14388;

            {
                this.f14388 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i32 = i3;
                v13 v13Var = this.f14388;
                if (i32 != 0) {
                    w13 w13Var2 = v13Var.f14954;
                    int adapterPosition = v13Var.getAdapterPosition();
                    if (adapterPosition >= 0) {
                        ((x13) w13Var2.getItem(adapterPosition)).f16027 = !r0.f16027;
                        w13Var2.notifyItemChanged(adapterPosition);
                        return;
                    }
                    return;
                }
                w13 w13Var3 = v13Var.f14954;
                int adapterPosition2 = v13Var.getAdapterPosition();
                if (adapterPosition2 >= 0) {
                    Object item = w13Var3.getItem(adapterPosition2);
                    UserScriptPermissionActivity userScriptPermissionActivity = w13Var3.f15526;
                    x13 x13Var = (x13) item;
                    if (TextUtils.isEmpty(x13Var.f16025)) {
                        return;
                    }
                    PreviewBottomSheet.newInstance(userScriptPermissionActivity, x13Var.f16025, userScriptPermissionActivity.f18317).show(userScriptPermissionActivity);
                }
            }
        });
    }
}
