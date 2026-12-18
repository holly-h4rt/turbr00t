package i;

import android.content.DialogInterface;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import idm.internet.download.manager.backup.BackupImporter$ImportResult;
import idm.internet.download.manager.backup.BackupRestoreActivity;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class we extends aj0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ List f15727;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ boolean f15728;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ String f15729;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f15730;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ lx0 f15731;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ mi1 f15732;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ Runnable f15733;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ BackupRestoreActivity f15734;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we(lx0 lx0Var, mi1 mi1Var, mi1 mi1Var2, BackupRestoreActivity backupRestoreActivity, Runnable runnable, String str, List list, boolean z) {
        super(1);
        this.f15734 = backupRestoreActivity;
        this.f15730 = mi1Var;
        this.f15732 = mi1Var2;
        this.f15731 = lx0Var;
        this.f15727 = list;
        this.f15728 = z;
        this.f15729 = str;
        this.f15733 = runnable;
    }

    @Override // i.xw0
    public final boolean isCancelled() {
        mi1 mi1Var;
        mi1 mi1Var2;
        return this.f15734.isFinishing() || ((mi1Var = this.f15730) != null && mi1Var.m7289()) || ((mi1Var2 = this.f15732) != null && mi1Var2.m7289());
    }

    @Override // i.aj0
    /* renamed from: ۦۖۢ */
    public final void mo3505(Object obj) {
        final BackupImporter$ImportResult backupImporter$ImportResult = (BackupImporter$ImportResult) obj;
        final mi1 mi1Var = this.f15730;
        final mi1 mi1Var2 = this.f15732;
        final lx0 lx0Var = this.f15731;
        final List list = this.f15727;
        final boolean z = this.f15728;
        final String str = this.f15729;
        final Runnable runnable = this.f15733;
        this.f15734.runOnUiThread(new Runnable() { // from class: i.ve
            @Override // java.lang.Runnable
            public final void run() {
                ei1 showListener;
                View m7288;
                MaterialEditText materialEditText;
                we weVar = we.this;
                final BackupRestoreActivity backupRestoreActivity = weVar.f15734;
                mi1 mi1Var3 = mi1Var;
                if (mi1Var3 != null) {
                    mi1Var3.dismiss();
                }
                if (backupRestoreActivity.isFinishing()) {
                    return;
                }
                BackupImporter$ImportResult backupImporter$ImportResult2 = backupImporter$ImportResult;
                boolean z2 = backupImporter$ImportResult2.f18087;
                mi1 mi1Var4 = mi1Var2;
                final lx0 lx0Var2 = lx0Var;
                final boolean z3 = z;
                final Runnable runnable2 = runnable;
                if (z2 || backupImporter$ImportResult2.f18093) {
                    final boolean z4 = backupImporter$ImportResult2.f18093;
                    if (mi1Var4 != null) {
                        if (!z4 || (m7288 = mi1Var4.m7288()) == null || (materialEditText = (MaterialEditText) m7288.findViewById(R.id.inputToken)) == null) {
                            return;
                        }
                        materialEditText.setError(backupRestoreActivity.getString(R.string.wrong_password));
                        return;
                    }
                    int i2 = BackupRestoreActivity.f18095;
                    View inflate = backupRestoreActivity.getLayoutInflater().inflate(R.layout.dialog_dropbox_token, (ViewGroup) null);
                    final MaterialEditText materialEditText2 = (MaterialEditText) inflate.findViewById(R.id.inputToken);
                    materialEditText2.setHint(R.string.hint_password);
                    materialEditText2.setInputType(129);
                    backupRestoreActivity.m10933(materialEditText2);
                    String str2 = str;
                    if (!TextUtils.isEmpty(str2)) {
                        materialEditText2.setText(str2);
                    }
                    ei1 negativeText = new ei1(backupRestoreActivity).cancelable(false).autoDismiss(false).title(R.string.password_required_for_backup).customView(inflate, true).positiveText(R.string.action_ok).negativeText(R.string.action_cancel);
                    final List list2 = list;
                    showListener = negativeText.onPositive(new li1() { // from class: i.le
                        @Override // i.li1
                        public final void onClick(mi1 mi1Var5, m30 m30Var) {
                            int i3 = BackupRestoreActivity.f18095;
                            MaterialEditText materialEditText3 = materialEditText2;
                            String obj2 = materialEditText3.getText() == null ? "" : materialEditText3.getText().toString();
                            boolean isEmpty = TextUtils.isEmpty(obj2);
                            BackupRestoreActivity backupRestoreActivity2 = BackupRestoreActivity.this;
                            if (isEmpty) {
                                materialEditText3.setError(backupRestoreActivity2.getString(R.string.field_required));
                            } else {
                                materialEditText3.clearFocus();
                                backupRestoreActivity2.m10937(lx0Var2, list2, obj2, z3, new ei1(backupRestoreActivity2).title(R.string.restore_in_progress).content(R.string.backup_restoring).progress(false, 100).positiveText(R.string.action_cancel).cancelable(false).show(), mi1Var5, runnable2);
                            }
                        }
                    }).onNegative(new me(lx0Var2, z3)).showListener(new DialogInterface.OnShowListener() { // from class: i.ne
                        @Override // android.content.DialogInterface.OnShowListener
                        public final void onShow(DialogInterface dialogInterface) {
                            int i3 = BackupRestoreActivity.f18095;
                            if (z4) {
                                materialEditText2.setError(BackupRestoreActivity.this.getString(R.string.wrong_password));
                            }
                        }
                    });
                } else if (backupImporter$ImportResult2.f18094) {
                    if (z3) {
                        lx0Var2.m7000();
                    }
                    if (mi1Var4 != null) {
                        mi1Var4.dismiss();
                    }
                    showListener = new ei1(backupRestoreActivity).title(R.string.title_error).content(backupImporter$ImportResult2.f18089).positiveText(R.string.pm_open_password_manager).negativeText(R.string.action_cancel).onPositive(new bi1(weVar, 5));
                } else {
                    if (backupImporter$ImportResult2.f18088) {
                        if (z3) {
                            lx0Var2.m7000();
                        }
                        if (mi1Var4 != null) {
                            mi1Var4.dismiss();
                        }
                        if (!TextUtils.isEmpty(backupImporter$ImportResult2.f18089)) {
                            int i3 = BackupRestoreActivity.f18095;
                            backupRestoreActivity.m10958(backupImporter$ImportResult2, runnable2);
                            return;
                        }
                        int i4 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.f18145 = null;
                        if (runnable2 != null) {
                            runnable2.run();
                        }
                        Intent intent = new Intent();
                        intent.putExtra("com.turbr00t.idm.backup.EXTRA_IMPORT_RESULT", backupImporter$ImportResult2);
                        backupRestoreActivity.setResult(-1, intent);
                        backupRestoreActivity.finish();
                        return;
                    }
                    if (z3) {
                        lx0Var2.m7000();
                    }
                    if (mi1Var4 != null) {
                        mi1Var4.dismiss();
                    }
                    showListener = new ei1(backupRestoreActivity).title(R.string.title_error).content(backupRestoreActivity.getString(R.string.restore_failed_partial_with_error, backupImporter$ImportResult2.f18089)).positiveText(R.string.close);
                }
                showListener.show();
            }
        });
    }

    @Override // i.aj0
    /* renamed from: ۦۖۨ */
    public final void mo3508(String str) {
        if (this.f15728) {
            this.f15731.m7000();
        }
        this.f15734.runOnUiThread(new xd(this, this.f15730, this.f15732, str, 2));
    }

    @Override // i.aj0
    /* renamed from: ۦۖ۫ */
    public final void mo3509() {
        if (this.f15728) {
            this.f15731.m7000();
        }
        this.f15734.runOnUiThread(new o7(this, this.f15730, this.f15732, 10));
    }
}
