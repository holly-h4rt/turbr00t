package i;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.rengwuxian.materialedittext.EButton;
import com.rengwuxian.materialedittext.EImageView;
import com.rengwuxian.materialedittext.ETextView;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.rengwuxian.materialedittext.NonCustomColorImageView;
import com.turbr00t.idm.R;
import idm.internet.download.manager.backup.BackupRestoreActivity;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class df extends r {
    public final /* synthetic */ BackupRestoreActivity O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public NonCustomColorImageView f4414;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public NonCustomColorImageView f4415;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public View f4416;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final cr f4417;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final boolean f4418;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public NonCustomColorImageView f4419;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public ETextView f4420;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public ETextView f4421;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public RecyclerView f4422;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public View f4423;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public kf f4424;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public EButton f4425;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public EButton f4426;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public MaterialEditText f4427;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public EImageView f4428;

    public df(BackupRestoreActivity backupRestoreActivity, cr crVar, boolean z) {
        this.O = backupRestoreActivity;
        this.f4417 = crVar;
        this.f4418 = z;
    }

    @Override // i.r
    public final void configureSheet(p pVar) {
        pVar.f11427 = false;
    }

    @Override // i.r
    public final View onCreateSheetView(q qVar, LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return layoutInflater.inflate(R.layout.bottom_sheet_backup_files, (ViewGroup) null, false);
    }

    @Override // i.r
    public final void onSheetShown(q qVar, BottomSheetDialog bottomSheetDialog) {
        bottomSheetDialog.setCanceledOnTouchOutside(true);
        FrameLayout frameLayout = (FrameLayout) bottomSheetDialog.findViewById(R.id.design_bottom_sheet);
        BackupRestoreActivity backupRestoreActivity = this.O;
        if (frameLayout != null) {
            int i2 = BackupRestoreActivity.f18095;
            Rect rect = new Rect();
            backupRestoreActivity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
            int i3 = rect.bottom;
            if (i3 <= 0) {
                i3 = backupRestoreActivity.getResources().getDisplayMetrics().heightPixels;
            }
            int i4 = rect.top;
            View findViewById = backupRestoreActivity.findViewById(R.id.toolbar);
            if (findViewById != null && findViewById.getHeight() > 0) {
                int[] iArr = new int[2];
                findViewById.getLocationOnScreen(iArr);
                i4 = Math.max(i4, findViewById.getHeight() + iArr[1]);
            }
            int i5 = i3 - i4;
            if (i5 <= 0) {
                i5 = backupRestoreActivity.getResources().getDisplayMetrics().heightPixels;
            }
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            layoutParams.height = i5;
            frameLayout.setLayoutParams(layoutParams);
            BottomSheetBehavior from = BottomSheetBehavior.from(frameLayout);
            from.setSkipCollapsed(true);
            from.setPeekHeight(i5);
            from.setState(3);
        }
        int i6 = BackupRestoreActivity.f18095;
        String m10923 = backupRestoreActivity.m10923(this.f4417);
        if (TextUtils.isEmpty(m10923)) {
            m4821();
            return;
        }
        this.f4424 = null;
        this.f4422.setAdapter(null);
        this.f4423.setVisibility(8);
        this.f4420.setText(R.string.unable_to_load_backups);
        this.f4416.setVisibility(8);
        this.f4422.setVisibility(8);
        this.f4421.setText(m10923);
        this.f4421.setVisibility(0);
        BackupRestoreActivity.m10919(backupRestoreActivity, false, new View[]{this.f4419, this.f4414, this.f4415});
        BackupRestoreActivity.m10918(backupRestoreActivity, this.f4425, this.f4418, null);
    }

    @Override // i.r
    public final void onSheetViewCreated(q qVar, View view) {
        View findViewById = view.findViewById(R.id.header);
        View findViewById2 = view.findViewById(R.id.backupFileSheetToolbar);
        View findViewById3 = view.findViewById(R.id.backup_file_sheet_body);
        ETextView eTextView = (ETextView) view.findViewById(R.id.tvTitle);
        this.f4420 = (ETextView) view.findViewById(R.id.tvSubtitle);
        this.f4419 = (NonCustomColorImageView) view.findViewById(R.id.btnSearch);
        this.f4414 = (NonCustomColorImageView) view.findViewById(R.id.btnFilter);
        this.f4415 = (NonCustomColorImageView) view.findViewById(R.id.btnSort);
        NonCustomColorImageView nonCustomColorImageView = (NonCustomColorImageView) view.findViewById(R.id.btnClose);
        this.f4416 = view.findViewById(R.id.searchContainer);
        this.f4427 = (MaterialEditText) view.findViewById(R.id.searchBox);
        this.f4428 = (EImageView) view.findViewById(R.id.btnClearSearch);
        this.f4423 = view.findViewById(R.id.progressOverlay);
        this.f4421 = (ETextView) view.findViewById(R.id.tvEmpty);
        this.f4422 = (RecyclerView) view.findViewById(R.id.list);
        this.f4425 = (EButton) view.findViewById(R.id.btnLocalFile);
        this.f4426 = (EButton) view.findViewById(R.id.btnRetryBackups);
        final int i2 = 4;
        final int i3 = 0;
        final int i4 = 1;
        final int i5 = 2;
        final int i6 = 3;
        applyStandardSheetChrome(findViewById, findViewById2, eTextView, new View[]{this.f4419, this.f4414, this.f4415, nonCustomColorImageView}, findViewById3, null, new View[0]);
        this.f4420.setTextColor(getSheetColors().f9279);
        boolean z = this.f4418;
        int i7 = R.string.action_delete;
        eTextView.setText(TextUtils.concat(getString(z ? R.string.action_delete : R.string.restore_backup), " - ", this.f4417.mo4053()));
        EButton eButton = this.f4425;
        if (!z) {
            i7 = R.string.local_file;
        }
        eButton.setText(i7);
        this.f4422.setLayoutManager(new LinearLayoutManager());
        this.f4422.setItemAnimator(null);
        this.f4420.setText(R.string.loading_backups);
        this.f4423.setVisibility(0);
        this.f4422.setVisibility(8);
        this.f4421.setVisibility(8);
        this.f4416.setVisibility(8);
        View[] viewArr = {this.f4419, this.f4414, this.f4415};
        BackupRestoreActivity backupRestoreActivity = this.O;
        BackupRestoreActivity.m10919(backupRestoreActivity, false, viewArr);
        BackupRestoreActivity.m10918(backupRestoreActivity, this.f4425, z, null);
        nonCustomColorImageView.setOnClickListener(new View.OnClickListener(this) { // from class: i.ze

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ df f17299;

            {
                this.f17299 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ei1 onPositive;
                ei1 negativeText;
                li1 li1Var;
                int i8 = i3;
                df dfVar = this.f17299;
                if (i8 == 0) {
                    dfVar.dismiss();
                    return;
                }
                int i9 = 2;
                if (i8 == 1) {
                    BackupRestoreActivity backupRestoreActivity2 = dfVar.O;
                    if (!dfVar.f4418) {
                        backupRestoreActivity2.f18144 = new af(dfVar, r0);
                        x2 x2Var = backupRestoreActivity2.f18141;
                        Intent m8945 = rz0.m8945("*/*");
                        if (rz0.m9023(backupRestoreActivity2, m8945)) {
                            try {
                                x2Var.mo4195(Intent.createChooser(m8945, backupRestoreActivity2.getString(R.string.title_file_chooser)));
                                return;
                            } catch (Exception e) {
                                rz0.m8990(backupRestoreActivity2, m8945, e);
                            }
                        }
                        backupRestoreActivity2.f18144 = null;
                        return;
                    }
                    kf kfVar = dfVar.f4424;
                    if (kfVar != null) {
                        HashSet hashSet = kfVar.f8393;
                        if (hashSet.size() != 0) {
                            MaterialEditText materialEditText = dfVar.f4427;
                            int i10 = BackupRestoreActivity.f18095;
                            if (materialEditText != null) {
                                materialEditText.clearFocus();
                                rz0.m9020(materialEditText);
                            }
                            ArrayList arrayList = new ArrayList(hashSet);
                            cr crVar = dfVar.f4417;
                            Iterator it = kfVar.f8391.iterator();
                            while (it.hasNext()) {
                                if (hashSet.contains(((mc) it.next()).f9548)) {
                                    r2++;
                                }
                            }
                            int size = hashSet.size() - r2;
                            af afVar = new af(dfVar, i9);
                            String string = backupRestoreActivity2.getString(R.string.confirm_delete_x_backups, Integer.valueOf(arrayList.size()));
                            if (size > 0) {
                                StringBuilder m5294 = f30.m5294(string, "\n\n");
                                m5294.append(backupRestoreActivity2.getString(R.string.backup_delete_hidden_count, Integer.valueOf(size)));
                                string = m5294.toString();
                            }
                            onPositive = new ei1(backupRestoreActivity2).title(R.string.confirm).content(string).positiveText(R.string.action_delete).negativeText(R.string.action_cancel).onPositive(new g4(backupRestoreActivity2, crVar, arrayList, afVar, 5));
                        }
                    }
                    d43.m4315(backupRestoreActivity2, dfVar.getString(R.string.no_file_selected), 1);
                    return;
                }
                if (i8 == 2) {
                    dfVar.m4821();
                    return;
                }
                if (i8 == 3) {
                    if (dfVar.f4424 != null) {
                        r0 = dfVar.f4416.getVisibility() == 0 ? 0 : 1;
                        dfVar.f4416.setVisibility(r0 == 0 ? 8 : 0);
                        MaterialEditText materialEditText2 = dfVar.f4427;
                        if (r0 != 0) {
                            materialEditText2.requestFocus();
                            rz0.m9066(dfVar.O, 150L);
                            return;
                        } else {
                            materialEditText2.setText("");
                            rz0.m9020(dfVar.f4427);
                            return;
                        }
                    }
                    return;
                }
                if (i8 == 4) {
                    dfVar.f4427.setText("");
                    return;
                }
                int i11 = 11;
                if (i8 != 5) {
                    BackupRestoreActivity backupRestoreActivity3 = dfVar.O;
                    if (dfVar.f4424 == null) {
                        return;
                    }
                    MaterialEditText materialEditText3 = dfVar.f4427;
                    int i12 = BackupRestoreActivity.f18095;
                    if (materialEditText3 != null) {
                        materialEditText3.clearFocus();
                        rz0.m9020(materialEditText3);
                    }
                    final kf kfVar2 = dfVar.f4424;
                    negativeText = new ei1(backupRestoreActivity3).title(R.string.sort).items(backupRestoreActivity3.getString(R.string.date_desc), backupRestoreActivity3.getString(R.string.date_asc), backupRestoreActivity3.getString(R.string.name_asc), backupRestoreActivity3.getString(R.string.name_desc), backupRestoreActivity3.getString(R.string.size_desc), backupRestoreActivity3.getString(R.string.size_asc)).itemsCallbackSingleChoice(kfVar2.f8396, new c5(i11)).positiveText(R.string.action_ok).negativeText(R.string.action_cancel);
                    li1Var = new li1() { // from class: i.ie
                        @Override // i.li1
                        public final void onClick(mi1 mi1Var, m30 m30Var) {
                            int i13 = r2;
                            kf kfVar3 = kfVar2;
                            if (i13 != 0) {
                                int i14 = BackupRestoreActivity.f18095;
                                if (mi1Var.m7286() < 0) {
                                    return;
                                } else {
                                    kfVar3.f8396 = mi1Var.m7286();
                                }
                            } else {
                                int i15 = BackupRestoreActivity.f18095;
                                if (mi1Var.m7286() < 0) {
                                    return;
                                } else {
                                    kfVar3.f8398 = mi1Var.m7286();
                                }
                            }
                            kfVar3.m6527();
                        }
                    };
                } else {
                    BackupRestoreActivity backupRestoreActivity4 = dfVar.O;
                    if (dfVar.f4424 == null) {
                        return;
                    }
                    MaterialEditText materialEditText4 = dfVar.f4427;
                    int i13 = BackupRestoreActivity.f18095;
                    if (materialEditText4 != null) {
                        materialEditText4.clearFocus();
                        rz0.m9020(materialEditText4);
                    }
                    final kf kfVar3 = dfVar.f4424;
                    negativeText = new ei1(backupRestoreActivity4).title(R.string.filter).items(backupRestoreActivity4.getString(R.string.backup_filter_all), backupRestoreActivity4.getString(R.string.backup_filter_password_protected), backupRestoreActivity4.getString(R.string.backup_filter_without_password)).itemsCallbackSingleChoice(kfVar3.f8398, new c5(i11)).positiveText(R.string.action_ok).negativeText(R.string.action_cancel);
                    li1Var = new li1() { // from class: i.ie
                        @Override // i.li1
                        public final void onClick(mi1 mi1Var, m30 m30Var) {
                            int i132 = r2;
                            kf kfVar32 = kfVar3;
                            if (i132 != 0) {
                                int i14 = BackupRestoreActivity.f18095;
                                if (mi1Var.m7286() < 0) {
                                    return;
                                } else {
                                    kfVar32.f8396 = mi1Var.m7286();
                                }
                            } else {
                                int i15 = BackupRestoreActivity.f18095;
                                if (mi1Var.m7286() < 0) {
                                    return;
                                } else {
                                    kfVar32.f8398 = mi1Var.m7286();
                                }
                            }
                            kfVar32.m6527();
                        }
                    };
                }
                onPositive = negativeText.onPositive(li1Var);
                onPositive.show();
            }
        });
        this.f4425.setOnClickListener(new View.OnClickListener(this) { // from class: i.ze

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ df f17299;

            {
                this.f17299 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ei1 onPositive;
                ei1 negativeText;
                li1 li1Var;
                int i8 = i4;
                df dfVar = this.f17299;
                if (i8 == 0) {
                    dfVar.dismiss();
                    return;
                }
                int i9 = 2;
                if (i8 == 1) {
                    BackupRestoreActivity backupRestoreActivity2 = dfVar.O;
                    if (!dfVar.f4418) {
                        backupRestoreActivity2.f18144 = new af(dfVar, r0);
                        x2 x2Var = backupRestoreActivity2.f18141;
                        Intent m8945 = rz0.m8945("*/*");
                        if (rz0.m9023(backupRestoreActivity2, m8945)) {
                            try {
                                x2Var.mo4195(Intent.createChooser(m8945, backupRestoreActivity2.getString(R.string.title_file_chooser)));
                                return;
                            } catch (Exception e) {
                                rz0.m8990(backupRestoreActivity2, m8945, e);
                            }
                        }
                        backupRestoreActivity2.f18144 = null;
                        return;
                    }
                    kf kfVar = dfVar.f4424;
                    if (kfVar != null) {
                        HashSet hashSet = kfVar.f8393;
                        if (hashSet.size() != 0) {
                            MaterialEditText materialEditText = dfVar.f4427;
                            int i10 = BackupRestoreActivity.f18095;
                            if (materialEditText != null) {
                                materialEditText.clearFocus();
                                rz0.m9020(materialEditText);
                            }
                            ArrayList arrayList = new ArrayList(hashSet);
                            cr crVar = dfVar.f4417;
                            Iterator it = kfVar.f8391.iterator();
                            while (it.hasNext()) {
                                if (hashSet.contains(((mc) it.next()).f9548)) {
                                    r2++;
                                }
                            }
                            int size = hashSet.size() - r2;
                            af afVar = new af(dfVar, i9);
                            String string = backupRestoreActivity2.getString(R.string.confirm_delete_x_backups, Integer.valueOf(arrayList.size()));
                            if (size > 0) {
                                StringBuilder m5294 = f30.m5294(string, "\n\n");
                                m5294.append(backupRestoreActivity2.getString(R.string.backup_delete_hidden_count, Integer.valueOf(size)));
                                string = m5294.toString();
                            }
                            onPositive = new ei1(backupRestoreActivity2).title(R.string.confirm).content(string).positiveText(R.string.action_delete).negativeText(R.string.action_cancel).onPositive(new g4(backupRestoreActivity2, crVar, arrayList, afVar, 5));
                        }
                    }
                    d43.m4315(backupRestoreActivity2, dfVar.getString(R.string.no_file_selected), 1);
                    return;
                }
                if (i8 == 2) {
                    dfVar.m4821();
                    return;
                }
                if (i8 == 3) {
                    if (dfVar.f4424 != null) {
                        r0 = dfVar.f4416.getVisibility() == 0 ? 0 : 1;
                        dfVar.f4416.setVisibility(r0 == 0 ? 8 : 0);
                        MaterialEditText materialEditText2 = dfVar.f4427;
                        if (r0 != 0) {
                            materialEditText2.requestFocus();
                            rz0.m9066(dfVar.O, 150L);
                            return;
                        } else {
                            materialEditText2.setText("");
                            rz0.m9020(dfVar.f4427);
                            return;
                        }
                    }
                    return;
                }
                if (i8 == 4) {
                    dfVar.f4427.setText("");
                    return;
                }
                int i11 = 11;
                if (i8 != 5) {
                    BackupRestoreActivity backupRestoreActivity3 = dfVar.O;
                    if (dfVar.f4424 == null) {
                        return;
                    }
                    MaterialEditText materialEditText3 = dfVar.f4427;
                    int i12 = BackupRestoreActivity.f18095;
                    if (materialEditText3 != null) {
                        materialEditText3.clearFocus();
                        rz0.m9020(materialEditText3);
                    }
                    final kf kfVar2 = dfVar.f4424;
                    negativeText = new ei1(backupRestoreActivity3).title(R.string.sort).items(backupRestoreActivity3.getString(R.string.date_desc), backupRestoreActivity3.getString(R.string.date_asc), backupRestoreActivity3.getString(R.string.name_asc), backupRestoreActivity3.getString(R.string.name_desc), backupRestoreActivity3.getString(R.string.size_desc), backupRestoreActivity3.getString(R.string.size_asc)).itemsCallbackSingleChoice(kfVar2.f8396, new c5(i11)).positiveText(R.string.action_ok).negativeText(R.string.action_cancel);
                    li1Var = new li1() { // from class: i.ie
                        @Override // i.li1
                        public final void onClick(mi1 mi1Var, m30 m30Var) {
                            int i132 = r2;
                            kf kfVar32 = kfVar2;
                            if (i132 != 0) {
                                int i14 = BackupRestoreActivity.f18095;
                                if (mi1Var.m7286() < 0) {
                                    return;
                                } else {
                                    kfVar32.f8396 = mi1Var.m7286();
                                }
                            } else {
                                int i15 = BackupRestoreActivity.f18095;
                                if (mi1Var.m7286() < 0) {
                                    return;
                                } else {
                                    kfVar32.f8398 = mi1Var.m7286();
                                }
                            }
                            kfVar32.m6527();
                        }
                    };
                } else {
                    BackupRestoreActivity backupRestoreActivity4 = dfVar.O;
                    if (dfVar.f4424 == null) {
                        return;
                    }
                    MaterialEditText materialEditText4 = dfVar.f4427;
                    int i13 = BackupRestoreActivity.f18095;
                    if (materialEditText4 != null) {
                        materialEditText4.clearFocus();
                        rz0.m9020(materialEditText4);
                    }
                    final kf kfVar3 = dfVar.f4424;
                    negativeText = new ei1(backupRestoreActivity4).title(R.string.filter).items(backupRestoreActivity4.getString(R.string.backup_filter_all), backupRestoreActivity4.getString(R.string.backup_filter_password_protected), backupRestoreActivity4.getString(R.string.backup_filter_without_password)).itemsCallbackSingleChoice(kfVar3.f8398, new c5(i11)).positiveText(R.string.action_ok).negativeText(R.string.action_cancel);
                    li1Var = new li1() { // from class: i.ie
                        @Override // i.li1
                        public final void onClick(mi1 mi1Var, m30 m30Var) {
                            int i132 = r2;
                            kf kfVar32 = kfVar3;
                            if (i132 != 0) {
                                int i14 = BackupRestoreActivity.f18095;
                                if (mi1Var.m7286() < 0) {
                                    return;
                                } else {
                                    kfVar32.f8396 = mi1Var.m7286();
                                }
                            } else {
                                int i15 = BackupRestoreActivity.f18095;
                                if (mi1Var.m7286() < 0) {
                                    return;
                                } else {
                                    kfVar32.f8398 = mi1Var.m7286();
                                }
                            }
                            kfVar32.m6527();
                        }
                    };
                }
                onPositive = negativeText.onPositive(li1Var);
                onPositive.show();
            }
        });
        this.f4426.setOnClickListener(new View.OnClickListener(this) { // from class: i.ze

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ df f17299;

            {
                this.f17299 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ei1 onPositive;
                ei1 negativeText;
                li1 li1Var;
                int i8 = i5;
                df dfVar = this.f17299;
                if (i8 == 0) {
                    dfVar.dismiss();
                    return;
                }
                int i9 = 2;
                if (i8 == 1) {
                    BackupRestoreActivity backupRestoreActivity2 = dfVar.O;
                    if (!dfVar.f4418) {
                        backupRestoreActivity2.f18144 = new af(dfVar, r0);
                        x2 x2Var = backupRestoreActivity2.f18141;
                        Intent m8945 = rz0.m8945("*/*");
                        if (rz0.m9023(backupRestoreActivity2, m8945)) {
                            try {
                                x2Var.mo4195(Intent.createChooser(m8945, backupRestoreActivity2.getString(R.string.title_file_chooser)));
                                return;
                            } catch (Exception e) {
                                rz0.m8990(backupRestoreActivity2, m8945, e);
                            }
                        }
                        backupRestoreActivity2.f18144 = null;
                        return;
                    }
                    kf kfVar = dfVar.f4424;
                    if (kfVar != null) {
                        HashSet hashSet = kfVar.f8393;
                        if (hashSet.size() != 0) {
                            MaterialEditText materialEditText = dfVar.f4427;
                            int i10 = BackupRestoreActivity.f18095;
                            if (materialEditText != null) {
                                materialEditText.clearFocus();
                                rz0.m9020(materialEditText);
                            }
                            ArrayList arrayList = new ArrayList(hashSet);
                            cr crVar = dfVar.f4417;
                            Iterator it = kfVar.f8391.iterator();
                            while (it.hasNext()) {
                                if (hashSet.contains(((mc) it.next()).f9548)) {
                                    r2++;
                                }
                            }
                            int size = hashSet.size() - r2;
                            af afVar = new af(dfVar, i9);
                            String string = backupRestoreActivity2.getString(R.string.confirm_delete_x_backups, Integer.valueOf(arrayList.size()));
                            if (size > 0) {
                                StringBuilder m5294 = f30.m5294(string, "\n\n");
                                m5294.append(backupRestoreActivity2.getString(R.string.backup_delete_hidden_count, Integer.valueOf(size)));
                                string = m5294.toString();
                            }
                            onPositive = new ei1(backupRestoreActivity2).title(R.string.confirm).content(string).positiveText(R.string.action_delete).negativeText(R.string.action_cancel).onPositive(new g4(backupRestoreActivity2, crVar, arrayList, afVar, 5));
                        }
                    }
                    d43.m4315(backupRestoreActivity2, dfVar.getString(R.string.no_file_selected), 1);
                    return;
                }
                if (i8 == 2) {
                    dfVar.m4821();
                    return;
                }
                if (i8 == 3) {
                    if (dfVar.f4424 != null) {
                        r0 = dfVar.f4416.getVisibility() == 0 ? 0 : 1;
                        dfVar.f4416.setVisibility(r0 == 0 ? 8 : 0);
                        MaterialEditText materialEditText2 = dfVar.f4427;
                        if (r0 != 0) {
                            materialEditText2.requestFocus();
                            rz0.m9066(dfVar.O, 150L);
                            return;
                        } else {
                            materialEditText2.setText("");
                            rz0.m9020(dfVar.f4427);
                            return;
                        }
                    }
                    return;
                }
                if (i8 == 4) {
                    dfVar.f4427.setText("");
                    return;
                }
                int i11 = 11;
                if (i8 != 5) {
                    BackupRestoreActivity backupRestoreActivity3 = dfVar.O;
                    if (dfVar.f4424 == null) {
                        return;
                    }
                    MaterialEditText materialEditText3 = dfVar.f4427;
                    int i12 = BackupRestoreActivity.f18095;
                    if (materialEditText3 != null) {
                        materialEditText3.clearFocus();
                        rz0.m9020(materialEditText3);
                    }
                    final kf kfVar2 = dfVar.f4424;
                    negativeText = new ei1(backupRestoreActivity3).title(R.string.sort).items(backupRestoreActivity3.getString(R.string.date_desc), backupRestoreActivity3.getString(R.string.date_asc), backupRestoreActivity3.getString(R.string.name_asc), backupRestoreActivity3.getString(R.string.name_desc), backupRestoreActivity3.getString(R.string.size_desc), backupRestoreActivity3.getString(R.string.size_asc)).itemsCallbackSingleChoice(kfVar2.f8396, new c5(i11)).positiveText(R.string.action_ok).negativeText(R.string.action_cancel);
                    li1Var = new li1() { // from class: i.ie
                        @Override // i.li1
                        public final void onClick(mi1 mi1Var, m30 m30Var) {
                            int i132 = r2;
                            kf kfVar32 = kfVar2;
                            if (i132 != 0) {
                                int i14 = BackupRestoreActivity.f18095;
                                if (mi1Var.m7286() < 0) {
                                    return;
                                } else {
                                    kfVar32.f8396 = mi1Var.m7286();
                                }
                            } else {
                                int i15 = BackupRestoreActivity.f18095;
                                if (mi1Var.m7286() < 0) {
                                    return;
                                } else {
                                    kfVar32.f8398 = mi1Var.m7286();
                                }
                            }
                            kfVar32.m6527();
                        }
                    };
                } else {
                    BackupRestoreActivity backupRestoreActivity4 = dfVar.O;
                    if (dfVar.f4424 == null) {
                        return;
                    }
                    MaterialEditText materialEditText4 = dfVar.f4427;
                    int i13 = BackupRestoreActivity.f18095;
                    if (materialEditText4 != null) {
                        materialEditText4.clearFocus();
                        rz0.m9020(materialEditText4);
                    }
                    final kf kfVar3 = dfVar.f4424;
                    negativeText = new ei1(backupRestoreActivity4).title(R.string.filter).items(backupRestoreActivity4.getString(R.string.backup_filter_all), backupRestoreActivity4.getString(R.string.backup_filter_password_protected), backupRestoreActivity4.getString(R.string.backup_filter_without_password)).itemsCallbackSingleChoice(kfVar3.f8398, new c5(i11)).positiveText(R.string.action_ok).negativeText(R.string.action_cancel);
                    li1Var = new li1() { // from class: i.ie
                        @Override // i.li1
                        public final void onClick(mi1 mi1Var, m30 m30Var) {
                            int i132 = r2;
                            kf kfVar32 = kfVar3;
                            if (i132 != 0) {
                                int i14 = BackupRestoreActivity.f18095;
                                if (mi1Var.m7286() < 0) {
                                    return;
                                } else {
                                    kfVar32.f8396 = mi1Var.m7286();
                                }
                            } else {
                                int i15 = BackupRestoreActivity.f18095;
                                if (mi1Var.m7286() < 0) {
                                    return;
                                } else {
                                    kfVar32.f8398 = mi1Var.m7286();
                                }
                            }
                            kfVar32.m6527();
                        }
                    };
                }
                onPositive = negativeText.onPositive(li1Var);
                onPositive.show();
            }
        });
        this.f4419.setOnClickListener(new View.OnClickListener(this) { // from class: i.ze

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ df f17299;

            {
                this.f17299 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ei1 onPositive;
                ei1 negativeText;
                li1 li1Var;
                int i8 = i6;
                df dfVar = this.f17299;
                if (i8 == 0) {
                    dfVar.dismiss();
                    return;
                }
                int i9 = 2;
                if (i8 == 1) {
                    BackupRestoreActivity backupRestoreActivity2 = dfVar.O;
                    if (!dfVar.f4418) {
                        backupRestoreActivity2.f18144 = new af(dfVar, r0);
                        x2 x2Var = backupRestoreActivity2.f18141;
                        Intent m8945 = rz0.m8945("*/*");
                        if (rz0.m9023(backupRestoreActivity2, m8945)) {
                            try {
                                x2Var.mo4195(Intent.createChooser(m8945, backupRestoreActivity2.getString(R.string.title_file_chooser)));
                                return;
                            } catch (Exception e) {
                                rz0.m8990(backupRestoreActivity2, m8945, e);
                            }
                        }
                        backupRestoreActivity2.f18144 = null;
                        return;
                    }
                    kf kfVar = dfVar.f4424;
                    if (kfVar != null) {
                        HashSet hashSet = kfVar.f8393;
                        if (hashSet.size() != 0) {
                            MaterialEditText materialEditText = dfVar.f4427;
                            int i10 = BackupRestoreActivity.f18095;
                            if (materialEditText != null) {
                                materialEditText.clearFocus();
                                rz0.m9020(materialEditText);
                            }
                            ArrayList arrayList = new ArrayList(hashSet);
                            cr crVar = dfVar.f4417;
                            Iterator it = kfVar.f8391.iterator();
                            while (it.hasNext()) {
                                if (hashSet.contains(((mc) it.next()).f9548)) {
                                    r2++;
                                }
                            }
                            int size = hashSet.size() - r2;
                            af afVar = new af(dfVar, i9);
                            String string = backupRestoreActivity2.getString(R.string.confirm_delete_x_backups, Integer.valueOf(arrayList.size()));
                            if (size > 0) {
                                StringBuilder m5294 = f30.m5294(string, "\n\n");
                                m5294.append(backupRestoreActivity2.getString(R.string.backup_delete_hidden_count, Integer.valueOf(size)));
                                string = m5294.toString();
                            }
                            onPositive = new ei1(backupRestoreActivity2).title(R.string.confirm).content(string).positiveText(R.string.action_delete).negativeText(R.string.action_cancel).onPositive(new g4(backupRestoreActivity2, crVar, arrayList, afVar, 5));
                        }
                    }
                    d43.m4315(backupRestoreActivity2, dfVar.getString(R.string.no_file_selected), 1);
                    return;
                }
                if (i8 == 2) {
                    dfVar.m4821();
                    return;
                }
                if (i8 == 3) {
                    if (dfVar.f4424 != null) {
                        r0 = dfVar.f4416.getVisibility() == 0 ? 0 : 1;
                        dfVar.f4416.setVisibility(r0 == 0 ? 8 : 0);
                        MaterialEditText materialEditText2 = dfVar.f4427;
                        if (r0 != 0) {
                            materialEditText2.requestFocus();
                            rz0.m9066(dfVar.O, 150L);
                            return;
                        } else {
                            materialEditText2.setText("");
                            rz0.m9020(dfVar.f4427);
                            return;
                        }
                    }
                    return;
                }
                if (i8 == 4) {
                    dfVar.f4427.setText("");
                    return;
                }
                int i11 = 11;
                if (i8 != 5) {
                    BackupRestoreActivity backupRestoreActivity3 = dfVar.O;
                    if (dfVar.f4424 == null) {
                        return;
                    }
                    MaterialEditText materialEditText3 = dfVar.f4427;
                    int i12 = BackupRestoreActivity.f18095;
                    if (materialEditText3 != null) {
                        materialEditText3.clearFocus();
                        rz0.m9020(materialEditText3);
                    }
                    final kf kfVar2 = dfVar.f4424;
                    negativeText = new ei1(backupRestoreActivity3).title(R.string.sort).items(backupRestoreActivity3.getString(R.string.date_desc), backupRestoreActivity3.getString(R.string.date_asc), backupRestoreActivity3.getString(R.string.name_asc), backupRestoreActivity3.getString(R.string.name_desc), backupRestoreActivity3.getString(R.string.size_desc), backupRestoreActivity3.getString(R.string.size_asc)).itemsCallbackSingleChoice(kfVar2.f8396, new c5(i11)).positiveText(R.string.action_ok).negativeText(R.string.action_cancel);
                    li1Var = new li1() { // from class: i.ie
                        @Override // i.li1
                        public final void onClick(mi1 mi1Var, m30 m30Var) {
                            int i132 = r2;
                            kf kfVar32 = kfVar2;
                            if (i132 != 0) {
                                int i14 = BackupRestoreActivity.f18095;
                                if (mi1Var.m7286() < 0) {
                                    return;
                                } else {
                                    kfVar32.f8396 = mi1Var.m7286();
                                }
                            } else {
                                int i15 = BackupRestoreActivity.f18095;
                                if (mi1Var.m7286() < 0) {
                                    return;
                                } else {
                                    kfVar32.f8398 = mi1Var.m7286();
                                }
                            }
                            kfVar32.m6527();
                        }
                    };
                } else {
                    BackupRestoreActivity backupRestoreActivity4 = dfVar.O;
                    if (dfVar.f4424 == null) {
                        return;
                    }
                    MaterialEditText materialEditText4 = dfVar.f4427;
                    int i13 = BackupRestoreActivity.f18095;
                    if (materialEditText4 != null) {
                        materialEditText4.clearFocus();
                        rz0.m9020(materialEditText4);
                    }
                    final kf kfVar3 = dfVar.f4424;
                    negativeText = new ei1(backupRestoreActivity4).title(R.string.filter).items(backupRestoreActivity4.getString(R.string.backup_filter_all), backupRestoreActivity4.getString(R.string.backup_filter_password_protected), backupRestoreActivity4.getString(R.string.backup_filter_without_password)).itemsCallbackSingleChoice(kfVar3.f8398, new c5(i11)).positiveText(R.string.action_ok).negativeText(R.string.action_cancel);
                    li1Var = new li1() { // from class: i.ie
                        @Override // i.li1
                        public final void onClick(mi1 mi1Var, m30 m30Var) {
                            int i132 = r2;
                            kf kfVar32 = kfVar3;
                            if (i132 != 0) {
                                int i14 = BackupRestoreActivity.f18095;
                                if (mi1Var.m7286() < 0) {
                                    return;
                                } else {
                                    kfVar32.f8396 = mi1Var.m7286();
                                }
                            } else {
                                int i15 = BackupRestoreActivity.f18095;
                                if (mi1Var.m7286() < 0) {
                                    return;
                                } else {
                                    kfVar32.f8398 = mi1Var.m7286();
                                }
                            }
                            kfVar32.m6527();
                        }
                    };
                }
                onPositive = negativeText.onPositive(li1Var);
                onPositive.show();
            }
        });
        this.f4427.addTextChangedListener(new ai1(this, i4));
        this.f4428.setOnClickListener(new View.OnClickListener(this) { // from class: i.ze

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ df f17299;

            {
                this.f17299 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ei1 onPositive;
                ei1 negativeText;
                li1 li1Var;
                int i8 = i2;
                df dfVar = this.f17299;
                if (i8 == 0) {
                    dfVar.dismiss();
                    return;
                }
                int i9 = 2;
                if (i8 == 1) {
                    BackupRestoreActivity backupRestoreActivity2 = dfVar.O;
                    if (!dfVar.f4418) {
                        backupRestoreActivity2.f18144 = new af(dfVar, r0);
                        x2 x2Var = backupRestoreActivity2.f18141;
                        Intent m8945 = rz0.m8945("*/*");
                        if (rz0.m9023(backupRestoreActivity2, m8945)) {
                            try {
                                x2Var.mo4195(Intent.createChooser(m8945, backupRestoreActivity2.getString(R.string.title_file_chooser)));
                                return;
                            } catch (Exception e) {
                                rz0.m8990(backupRestoreActivity2, m8945, e);
                            }
                        }
                        backupRestoreActivity2.f18144 = null;
                        return;
                    }
                    kf kfVar = dfVar.f4424;
                    if (kfVar != null) {
                        HashSet hashSet = kfVar.f8393;
                        if (hashSet.size() != 0) {
                            MaterialEditText materialEditText = dfVar.f4427;
                            int i10 = BackupRestoreActivity.f18095;
                            if (materialEditText != null) {
                                materialEditText.clearFocus();
                                rz0.m9020(materialEditText);
                            }
                            ArrayList arrayList = new ArrayList(hashSet);
                            cr crVar = dfVar.f4417;
                            Iterator it = kfVar.f8391.iterator();
                            while (it.hasNext()) {
                                if (hashSet.contains(((mc) it.next()).f9548)) {
                                    r2++;
                                }
                            }
                            int size = hashSet.size() - r2;
                            af afVar = new af(dfVar, i9);
                            String string = backupRestoreActivity2.getString(R.string.confirm_delete_x_backups, Integer.valueOf(arrayList.size()));
                            if (size > 0) {
                                StringBuilder m5294 = f30.m5294(string, "\n\n");
                                m5294.append(backupRestoreActivity2.getString(R.string.backup_delete_hidden_count, Integer.valueOf(size)));
                                string = m5294.toString();
                            }
                            onPositive = new ei1(backupRestoreActivity2).title(R.string.confirm).content(string).positiveText(R.string.action_delete).negativeText(R.string.action_cancel).onPositive(new g4(backupRestoreActivity2, crVar, arrayList, afVar, 5));
                        }
                    }
                    d43.m4315(backupRestoreActivity2, dfVar.getString(R.string.no_file_selected), 1);
                    return;
                }
                if (i8 == 2) {
                    dfVar.m4821();
                    return;
                }
                if (i8 == 3) {
                    if (dfVar.f4424 != null) {
                        r0 = dfVar.f4416.getVisibility() == 0 ? 0 : 1;
                        dfVar.f4416.setVisibility(r0 == 0 ? 8 : 0);
                        MaterialEditText materialEditText2 = dfVar.f4427;
                        if (r0 != 0) {
                            materialEditText2.requestFocus();
                            rz0.m9066(dfVar.O, 150L);
                            return;
                        } else {
                            materialEditText2.setText("");
                            rz0.m9020(dfVar.f4427);
                            return;
                        }
                    }
                    return;
                }
                if (i8 == 4) {
                    dfVar.f4427.setText("");
                    return;
                }
                int i11 = 11;
                if (i8 != 5) {
                    BackupRestoreActivity backupRestoreActivity3 = dfVar.O;
                    if (dfVar.f4424 == null) {
                        return;
                    }
                    MaterialEditText materialEditText3 = dfVar.f4427;
                    int i12 = BackupRestoreActivity.f18095;
                    if (materialEditText3 != null) {
                        materialEditText3.clearFocus();
                        rz0.m9020(materialEditText3);
                    }
                    final kf kfVar2 = dfVar.f4424;
                    negativeText = new ei1(backupRestoreActivity3).title(R.string.sort).items(backupRestoreActivity3.getString(R.string.date_desc), backupRestoreActivity3.getString(R.string.date_asc), backupRestoreActivity3.getString(R.string.name_asc), backupRestoreActivity3.getString(R.string.name_desc), backupRestoreActivity3.getString(R.string.size_desc), backupRestoreActivity3.getString(R.string.size_asc)).itemsCallbackSingleChoice(kfVar2.f8396, new c5(i11)).positiveText(R.string.action_ok).negativeText(R.string.action_cancel);
                    li1Var = new li1() { // from class: i.ie
                        @Override // i.li1
                        public final void onClick(mi1 mi1Var, m30 m30Var) {
                            int i132 = r2;
                            kf kfVar32 = kfVar2;
                            if (i132 != 0) {
                                int i14 = BackupRestoreActivity.f18095;
                                if (mi1Var.m7286() < 0) {
                                    return;
                                } else {
                                    kfVar32.f8396 = mi1Var.m7286();
                                }
                            } else {
                                int i15 = BackupRestoreActivity.f18095;
                                if (mi1Var.m7286() < 0) {
                                    return;
                                } else {
                                    kfVar32.f8398 = mi1Var.m7286();
                                }
                            }
                            kfVar32.m6527();
                        }
                    };
                } else {
                    BackupRestoreActivity backupRestoreActivity4 = dfVar.O;
                    if (dfVar.f4424 == null) {
                        return;
                    }
                    MaterialEditText materialEditText4 = dfVar.f4427;
                    int i13 = BackupRestoreActivity.f18095;
                    if (materialEditText4 != null) {
                        materialEditText4.clearFocus();
                        rz0.m9020(materialEditText4);
                    }
                    final kf kfVar3 = dfVar.f4424;
                    negativeText = new ei1(backupRestoreActivity4).title(R.string.filter).items(backupRestoreActivity4.getString(R.string.backup_filter_all), backupRestoreActivity4.getString(R.string.backup_filter_password_protected), backupRestoreActivity4.getString(R.string.backup_filter_without_password)).itemsCallbackSingleChoice(kfVar3.f8398, new c5(i11)).positiveText(R.string.action_ok).negativeText(R.string.action_cancel);
                    li1Var = new li1() { // from class: i.ie
                        @Override // i.li1
                        public final void onClick(mi1 mi1Var, m30 m30Var) {
                            int i132 = r2;
                            kf kfVar32 = kfVar3;
                            if (i132 != 0) {
                                int i14 = BackupRestoreActivity.f18095;
                                if (mi1Var.m7286() < 0) {
                                    return;
                                } else {
                                    kfVar32.f8396 = mi1Var.m7286();
                                }
                            } else {
                                int i15 = BackupRestoreActivity.f18095;
                                if (mi1Var.m7286() < 0) {
                                    return;
                                } else {
                                    kfVar32.f8398 = mi1Var.m7286();
                                }
                            }
                            kfVar32.m6527();
                        }
                    };
                }
                onPositive = negativeText.onPositive(li1Var);
                onPositive.show();
            }
        });
        final int i8 = 5;
        this.f4414.setOnClickListener(new View.OnClickListener(this) { // from class: i.ze

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ df f17299;

            {
                this.f17299 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ei1 onPositive;
                ei1 negativeText;
                li1 li1Var;
                int i82 = i8;
                df dfVar = this.f17299;
                if (i82 == 0) {
                    dfVar.dismiss();
                    return;
                }
                int i9 = 2;
                if (i82 == 1) {
                    BackupRestoreActivity backupRestoreActivity2 = dfVar.O;
                    if (!dfVar.f4418) {
                        backupRestoreActivity2.f18144 = new af(dfVar, r0);
                        x2 x2Var = backupRestoreActivity2.f18141;
                        Intent m8945 = rz0.m8945("*/*");
                        if (rz0.m9023(backupRestoreActivity2, m8945)) {
                            try {
                                x2Var.mo4195(Intent.createChooser(m8945, backupRestoreActivity2.getString(R.string.title_file_chooser)));
                                return;
                            } catch (Exception e) {
                                rz0.m8990(backupRestoreActivity2, m8945, e);
                            }
                        }
                        backupRestoreActivity2.f18144 = null;
                        return;
                    }
                    kf kfVar = dfVar.f4424;
                    if (kfVar != null) {
                        HashSet hashSet = kfVar.f8393;
                        if (hashSet.size() != 0) {
                            MaterialEditText materialEditText = dfVar.f4427;
                            int i10 = BackupRestoreActivity.f18095;
                            if (materialEditText != null) {
                                materialEditText.clearFocus();
                                rz0.m9020(materialEditText);
                            }
                            ArrayList arrayList = new ArrayList(hashSet);
                            cr crVar = dfVar.f4417;
                            Iterator it = kfVar.f8391.iterator();
                            while (it.hasNext()) {
                                if (hashSet.contains(((mc) it.next()).f9548)) {
                                    r2++;
                                }
                            }
                            int size = hashSet.size() - r2;
                            af afVar = new af(dfVar, i9);
                            String string = backupRestoreActivity2.getString(R.string.confirm_delete_x_backups, Integer.valueOf(arrayList.size()));
                            if (size > 0) {
                                StringBuilder m5294 = f30.m5294(string, "\n\n");
                                m5294.append(backupRestoreActivity2.getString(R.string.backup_delete_hidden_count, Integer.valueOf(size)));
                                string = m5294.toString();
                            }
                            onPositive = new ei1(backupRestoreActivity2).title(R.string.confirm).content(string).positiveText(R.string.action_delete).negativeText(R.string.action_cancel).onPositive(new g4(backupRestoreActivity2, crVar, arrayList, afVar, 5));
                        }
                    }
                    d43.m4315(backupRestoreActivity2, dfVar.getString(R.string.no_file_selected), 1);
                    return;
                }
                if (i82 == 2) {
                    dfVar.m4821();
                    return;
                }
                if (i82 == 3) {
                    if (dfVar.f4424 != null) {
                        r0 = dfVar.f4416.getVisibility() == 0 ? 0 : 1;
                        dfVar.f4416.setVisibility(r0 == 0 ? 8 : 0);
                        MaterialEditText materialEditText2 = dfVar.f4427;
                        if (r0 != 0) {
                            materialEditText2.requestFocus();
                            rz0.m9066(dfVar.O, 150L);
                            return;
                        } else {
                            materialEditText2.setText("");
                            rz0.m9020(dfVar.f4427);
                            return;
                        }
                    }
                    return;
                }
                if (i82 == 4) {
                    dfVar.f4427.setText("");
                    return;
                }
                int i11 = 11;
                if (i82 != 5) {
                    BackupRestoreActivity backupRestoreActivity3 = dfVar.O;
                    if (dfVar.f4424 == null) {
                        return;
                    }
                    MaterialEditText materialEditText3 = dfVar.f4427;
                    int i12 = BackupRestoreActivity.f18095;
                    if (materialEditText3 != null) {
                        materialEditText3.clearFocus();
                        rz0.m9020(materialEditText3);
                    }
                    final kf kfVar2 = dfVar.f4424;
                    negativeText = new ei1(backupRestoreActivity3).title(R.string.sort).items(backupRestoreActivity3.getString(R.string.date_desc), backupRestoreActivity3.getString(R.string.date_asc), backupRestoreActivity3.getString(R.string.name_asc), backupRestoreActivity3.getString(R.string.name_desc), backupRestoreActivity3.getString(R.string.size_desc), backupRestoreActivity3.getString(R.string.size_asc)).itemsCallbackSingleChoice(kfVar2.f8396, new c5(i11)).positiveText(R.string.action_ok).negativeText(R.string.action_cancel);
                    li1Var = new li1() { // from class: i.ie
                        @Override // i.li1
                        public final void onClick(mi1 mi1Var, m30 m30Var) {
                            int i132 = r2;
                            kf kfVar32 = kfVar2;
                            if (i132 != 0) {
                                int i14 = BackupRestoreActivity.f18095;
                                if (mi1Var.m7286() < 0) {
                                    return;
                                } else {
                                    kfVar32.f8396 = mi1Var.m7286();
                                }
                            } else {
                                int i15 = BackupRestoreActivity.f18095;
                                if (mi1Var.m7286() < 0) {
                                    return;
                                } else {
                                    kfVar32.f8398 = mi1Var.m7286();
                                }
                            }
                            kfVar32.m6527();
                        }
                    };
                } else {
                    BackupRestoreActivity backupRestoreActivity4 = dfVar.O;
                    if (dfVar.f4424 == null) {
                        return;
                    }
                    MaterialEditText materialEditText4 = dfVar.f4427;
                    int i13 = BackupRestoreActivity.f18095;
                    if (materialEditText4 != null) {
                        materialEditText4.clearFocus();
                        rz0.m9020(materialEditText4);
                    }
                    final kf kfVar3 = dfVar.f4424;
                    negativeText = new ei1(backupRestoreActivity4).title(R.string.filter).items(backupRestoreActivity4.getString(R.string.backup_filter_all), backupRestoreActivity4.getString(R.string.backup_filter_password_protected), backupRestoreActivity4.getString(R.string.backup_filter_without_password)).itemsCallbackSingleChoice(kfVar3.f8398, new c5(i11)).positiveText(R.string.action_ok).negativeText(R.string.action_cancel);
                    li1Var = new li1() { // from class: i.ie
                        @Override // i.li1
                        public final void onClick(mi1 mi1Var, m30 m30Var) {
                            int i132 = r2;
                            kf kfVar32 = kfVar3;
                            if (i132 != 0) {
                                int i14 = BackupRestoreActivity.f18095;
                                if (mi1Var.m7286() < 0) {
                                    return;
                                } else {
                                    kfVar32.f8396 = mi1Var.m7286();
                                }
                            } else {
                                int i15 = BackupRestoreActivity.f18095;
                                if (mi1Var.m7286() < 0) {
                                    return;
                                } else {
                                    kfVar32.f8398 = mi1Var.m7286();
                                }
                            }
                            kfVar32.m6527();
                        }
                    };
                }
                onPositive = negativeText.onPositive(li1Var);
                onPositive.show();
            }
        });
        final int i9 = 6;
        this.f4415.setOnClickListener(new View.OnClickListener(this) { // from class: i.ze

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ df f17299;

            {
                this.f17299 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ei1 onPositive;
                ei1 negativeText;
                li1 li1Var;
                int i82 = i9;
                df dfVar = this.f17299;
                if (i82 == 0) {
                    dfVar.dismiss();
                    return;
                }
                int i92 = 2;
                if (i82 == 1) {
                    BackupRestoreActivity backupRestoreActivity2 = dfVar.O;
                    if (!dfVar.f4418) {
                        backupRestoreActivity2.f18144 = new af(dfVar, r0);
                        x2 x2Var = backupRestoreActivity2.f18141;
                        Intent m8945 = rz0.m8945("*/*");
                        if (rz0.m9023(backupRestoreActivity2, m8945)) {
                            try {
                                x2Var.mo4195(Intent.createChooser(m8945, backupRestoreActivity2.getString(R.string.title_file_chooser)));
                                return;
                            } catch (Exception e) {
                                rz0.m8990(backupRestoreActivity2, m8945, e);
                            }
                        }
                        backupRestoreActivity2.f18144 = null;
                        return;
                    }
                    kf kfVar = dfVar.f4424;
                    if (kfVar != null) {
                        HashSet hashSet = kfVar.f8393;
                        if (hashSet.size() != 0) {
                            MaterialEditText materialEditText = dfVar.f4427;
                            int i10 = BackupRestoreActivity.f18095;
                            if (materialEditText != null) {
                                materialEditText.clearFocus();
                                rz0.m9020(materialEditText);
                            }
                            ArrayList arrayList = new ArrayList(hashSet);
                            cr crVar = dfVar.f4417;
                            Iterator it = kfVar.f8391.iterator();
                            while (it.hasNext()) {
                                if (hashSet.contains(((mc) it.next()).f9548)) {
                                    r2++;
                                }
                            }
                            int size = hashSet.size() - r2;
                            af afVar = new af(dfVar, i92);
                            String string = backupRestoreActivity2.getString(R.string.confirm_delete_x_backups, Integer.valueOf(arrayList.size()));
                            if (size > 0) {
                                StringBuilder m5294 = f30.m5294(string, "\n\n");
                                m5294.append(backupRestoreActivity2.getString(R.string.backup_delete_hidden_count, Integer.valueOf(size)));
                                string = m5294.toString();
                            }
                            onPositive = new ei1(backupRestoreActivity2).title(R.string.confirm).content(string).positiveText(R.string.action_delete).negativeText(R.string.action_cancel).onPositive(new g4(backupRestoreActivity2, crVar, arrayList, afVar, 5));
                        }
                    }
                    d43.m4315(backupRestoreActivity2, dfVar.getString(R.string.no_file_selected), 1);
                    return;
                }
                if (i82 == 2) {
                    dfVar.m4821();
                    return;
                }
                if (i82 == 3) {
                    if (dfVar.f4424 != null) {
                        r0 = dfVar.f4416.getVisibility() == 0 ? 0 : 1;
                        dfVar.f4416.setVisibility(r0 == 0 ? 8 : 0);
                        MaterialEditText materialEditText2 = dfVar.f4427;
                        if (r0 != 0) {
                            materialEditText2.requestFocus();
                            rz0.m9066(dfVar.O, 150L);
                            return;
                        } else {
                            materialEditText2.setText("");
                            rz0.m9020(dfVar.f4427);
                            return;
                        }
                    }
                    return;
                }
                if (i82 == 4) {
                    dfVar.f4427.setText("");
                    return;
                }
                int i11 = 11;
                if (i82 != 5) {
                    BackupRestoreActivity backupRestoreActivity3 = dfVar.O;
                    if (dfVar.f4424 == null) {
                        return;
                    }
                    MaterialEditText materialEditText3 = dfVar.f4427;
                    int i12 = BackupRestoreActivity.f18095;
                    if (materialEditText3 != null) {
                        materialEditText3.clearFocus();
                        rz0.m9020(materialEditText3);
                    }
                    final kf kfVar2 = dfVar.f4424;
                    negativeText = new ei1(backupRestoreActivity3).title(R.string.sort).items(backupRestoreActivity3.getString(R.string.date_desc), backupRestoreActivity3.getString(R.string.date_asc), backupRestoreActivity3.getString(R.string.name_asc), backupRestoreActivity3.getString(R.string.name_desc), backupRestoreActivity3.getString(R.string.size_desc), backupRestoreActivity3.getString(R.string.size_asc)).itemsCallbackSingleChoice(kfVar2.f8396, new c5(i11)).positiveText(R.string.action_ok).negativeText(R.string.action_cancel);
                    li1Var = new li1() { // from class: i.ie
                        @Override // i.li1
                        public final void onClick(mi1 mi1Var, m30 m30Var) {
                            int i132 = r2;
                            kf kfVar32 = kfVar2;
                            if (i132 != 0) {
                                int i14 = BackupRestoreActivity.f18095;
                                if (mi1Var.m7286() < 0) {
                                    return;
                                } else {
                                    kfVar32.f8396 = mi1Var.m7286();
                                }
                            } else {
                                int i15 = BackupRestoreActivity.f18095;
                                if (mi1Var.m7286() < 0) {
                                    return;
                                } else {
                                    kfVar32.f8398 = mi1Var.m7286();
                                }
                            }
                            kfVar32.m6527();
                        }
                    };
                } else {
                    BackupRestoreActivity backupRestoreActivity4 = dfVar.O;
                    if (dfVar.f4424 == null) {
                        return;
                    }
                    MaterialEditText materialEditText4 = dfVar.f4427;
                    int i13 = BackupRestoreActivity.f18095;
                    if (materialEditText4 != null) {
                        materialEditText4.clearFocus();
                        rz0.m9020(materialEditText4);
                    }
                    final kf kfVar3 = dfVar.f4424;
                    negativeText = new ei1(backupRestoreActivity4).title(R.string.filter).items(backupRestoreActivity4.getString(R.string.backup_filter_all), backupRestoreActivity4.getString(R.string.backup_filter_password_protected), backupRestoreActivity4.getString(R.string.backup_filter_without_password)).itemsCallbackSingleChoice(kfVar3.f8398, new c5(i11)).positiveText(R.string.action_ok).negativeText(R.string.action_cancel);
                    li1Var = new li1() { // from class: i.ie
                        @Override // i.li1
                        public final void onClick(mi1 mi1Var, m30 m30Var) {
                            int i132 = r2;
                            kf kfVar32 = kfVar3;
                            if (i132 != 0) {
                                int i14 = BackupRestoreActivity.f18095;
                                if (mi1Var.m7286() < 0) {
                                    return;
                                } else {
                                    kfVar32.f8396 = mi1Var.m7286();
                                }
                            } else {
                                int i15 = BackupRestoreActivity.f18095;
                                if (mi1Var.m7286() < 0) {
                                    return;
                                } else {
                                    kfVar32.f8398 = mi1Var.m7286();
                                }
                            }
                            kfVar32.m6527();
                        }
                    };
                }
                onPositive = negativeText.onPositive(li1Var);
                onPositive.show();
            }
        });
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final boolean m4820() {
        Dialog dialog = getDialog();
        return dialog != null && dialog.isShowing();
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final void m4821() {
        BackupRestoreActivity backupRestoreActivity = this.O;
        if (backupRestoreActivity.isFinishing() || !m4820()) {
            return;
        }
        this.f4424 = null;
        this.f4422.setAdapter(null);
        this.f4420.setText(R.string.loading_backups);
        this.f4423.setVisibility(0);
        this.f4422.setVisibility(8);
        this.f4421.setVisibility(8);
        this.f4426.setVisibility(8);
        this.f4427.setText("");
        this.f4416.setVisibility(8);
        BackupRestoreActivity.m10919(backupRestoreActivity, false, new View[]{this.f4419, this.f4414, this.f4415});
        BackupRestoreActivity.m10918(backupRestoreActivity, this.f4425, this.f4418, null);
        p7.m8078().m8122(new af(this, 0));
    }
}
