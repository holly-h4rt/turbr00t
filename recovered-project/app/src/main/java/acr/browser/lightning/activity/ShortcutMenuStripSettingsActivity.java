package acr.browser.lightning.activity;

import acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity;
import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.database.BookmarkManager;
import acr.browser.lightning.dialog.ReorderableSelectableDialog;
import acr.browser.lightning.utils.ShortcutMenuStrip;
import acr.browser.lightning.utils.Utils;
import acr.browser.lightning.view.DismissListener;
import acr.browser.lightning.view.ItemTouchHelperAdapter;
import acr.browser.lightning.view.SimpleItemTouchHelperCallback;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.core.MenuStripInfo;
import com.rengwuxian.materialedittext.ESwitch;
import com.rengwuxian.materialedittext.ETextView;
import com.rengwuxian.materialedittext.HeaderFooterRecyclerView;
import com.turbr00t.idm.R;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import i.ab2;
import i.as;
import i.bb1;
import i.bs;
import i.c01;
import i.cs;
import i.d43;
import i.dk;
import i.dt0;
import i.ei1;
import i.et0;
import i.gt0;
import i.he0;
import i.i9;
import i.li1;
import i.lx0;
import i.m30;
import i.mi1;
import i.mx0;
import i.mz;
import i.n2;
import i.nk;
import i.ox0;
import i.p7;
import i.q31;
import i.re2;
import i.rh1;
import i.se2;
import i.si;
import i.ve2;
import i.vf1;
import i.vk0;
import i.vs1;
import i.y92;
import i.ym0;
import i.zw1;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Inject;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ShortcutMenuStripSettingsActivity extends MyAppCompatActivity {
    private boolean dirty = false;
    private String[] horizontalGravity;
    private ShortcutAdapter mAdapter;

    @Inject
    BookmarkManager mBookmarkManager;
    private ShortcutMenuStrip mShortcutMenuStrip;
    private String[] verticalGravity;

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity$1 */
    /* loaded from: classes.dex */
    public class AnonymousClass1 extends bb1 {
        public AnonymousClass1(c01 c01Var, boolean z) {
            super(c01Var, z);
        }

        @Override // i.xg0
        public ShortcutMenuStrip doInBackground() {
            ShortcutMenuStrip newInstance = ShortcutMenuStrip.newInstance(d43.m4566(ShortcutMenuStripSettingsActivity.this.getApplicationContext()).m7603("sc_menu_strip", ""));
            newInstance.loadMenuItems(ShortcutMenuStripSettingsActivity.this.getApplicationContext(), ShortcutMenuStripSettingsActivity.this.mBookmarkManager);
            newInstance.addMenuStripSettingIfEmpty();
            return newInstance;
        }

        @Override // i.bb1
        public void onSuccess2(ShortcutMenuStrip shortcutMenuStrip) {
            ShortcutMenuStripSettingsActivity.this.init(shortcutMenuStrip);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity$2 */
    /* loaded from: classes.dex */
    public class AnonymousClass2 extends bb1 {
        public AnonymousClass2(c01 c01Var) {
            super(c01Var);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v12, types: [acr.browser.lightning.utils.ShortcutMenuStrip] */
        /* JADX WARN: Type inference failed for: r2v0, types: [android.content.Context] */
        /* JADX WARN: Type inference failed for: r3v0, types: [android.content.Context] */
        @Override // i.xg0
        public Void doInBackground() {
            Activity activity2 = ShortcutMenuStripSettingsActivity.this.getActivity2();
            ?? r2 = d43.f4112;
            if (activity2 == null) {
                activity2 = r2;
            }
            String absolutePath = new File(activity2.getFilesDir(), "icons").getAbsolutePath();
            Activity activity22 = ShortcutMenuStripSettingsActivity.this.getActivity2();
            ?? r3 = d43.f4112;
            if (activity22 == null) {
                activity22 = r3;
            }
            String absolutePath2 = new File(activity22.getFilesDir(), "icons/.tmp").getAbsolutePath();
            Iterator<Object> it = ShortcutMenuStripSettingsActivity.this.mAdapter.getValues().iterator();
            while (it.hasNext()) {
                ShortcutMenuStripSettingsActivity.saveShortcutIcon((MenuStripInfo) it.next(), new File(absolutePath), new File(absolutePath2));
            }
            ox0 m4567 = d43.m4567(ShortcutMenuStripSettingsActivity.this.getApplicationContext());
            p7 m8078 = p7.m8078();
            String m10100 = ((y92) m8078.f11545).m10100(ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip);
            m4567.f11353 = m10100;
            if (TextUtils.isEmpty(m10100)) {
                d43.m4566(d43.f4112).m7609("sc_menu_strip");
            } else {
                d43.m4566(d43.f4112).m7590("sc_menu_strip", m10100);
            }
            mz.m7342(ShortcutMenuStripSettingsActivity.this.getApplicationContext()).m7445(ShortcutMenuStripSettingsActivity.this.mAdapter.getValues());
            ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.replace(ShortcutMenuStripSettingsActivity.this.mAdapter.getValues());
            return null;
        }

        @Override // i.bb1
        public void onSuccess2(Void r3) {
            Utils.setShortcutMenuStrip(ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.setRefresh(null, true));
            ShortcutMenuStripSettingsActivity.this.finish();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class ShortcutAdapter extends et0 implements ItemTouchHelperAdapter {
        private final Integer customIconColor;
        private View footerView;
        private View headerView;

        /* compiled from: RBMods */
        /* renamed from: acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity$ShortcutAdapter$1 */
        /* loaded from: classes.dex */
        public class AnonymousClass1 implements TextWatcher {
            public AnonymousClass1() {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                ShortcutMenuStripSettingsActivity.this.dirty = true;
                ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.setThickness(d43.m4499(0, editable.toString().trim()));
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }
        }

        /* compiled from: RBMods */
        /* renamed from: acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity$ShortcutAdapter$2 */
        /* loaded from: classes.dex */
        public class AnonymousClass2 implements TextWatcher {
            public AnonymousClass2() {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                ShortcutMenuStripSettingsActivity.this.dirty = true;
                ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.setMinItemHeightOrWidth(d43.m4499(0, editable.toString().trim()));
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }
        }

        /* compiled from: RBMods */
        /* renamed from: acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity$ShortcutAdapter$3 */
        /* loaded from: classes.dex */
        public class AnonymousClass3 implements cs {
            final /* synthetic */ ETextView val$background_color;

            public AnonymousClass3(ETextView eTextView) {
                r2 = eTextView;
            }

            @Override // i.cs
            public void onColorSelected(int i2, int i3) {
                ShortcutMenuStripSettingsActivity shortcutMenuStripSettingsActivity = ShortcutMenuStripSettingsActivity.this;
                if (i3 == 0) {
                    shortcutMenuStripSettingsActivity.mShortcutMenuStrip.setBackGroundColor(null);
                    ShortcutAdapter shortcutAdapter = ShortcutAdapter.this;
                    ETextView eTextView = r2;
                    shortcutAdapter.setTextViewStuff(eTextView, "-", eTextView.getInitialColor(), true);
                    return;
                }
                shortcutMenuStripSettingsActivity.dirty = true;
                ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.setBackGroundColor(ShortcutAdapter.this.getHexColor(i3));
                ShortcutAdapter shortcutAdapter2 = ShortcutAdapter.this;
                shortcutAdapter2.setTextViewStuff(r2, ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getBackGroundColor(), Integer.valueOf(i3), false);
            }

            @Override // i.cs
            public void onDialogCancelClicked(int i2) {
                ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.setBackGroundColor(null);
                ShortcutAdapter shortcutAdapter = ShortcutAdapter.this;
                ETextView eTextView = r2;
                shortcutAdapter.setTextViewStuff(eTextView, "-", eTextView.getInitialColor(), true);
            }

            @Override // i.cs
            public void onDialogDismissed(int i2) {
            }
        }

        /* compiled from: RBMods */
        /* renamed from: acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity$ShortcutAdapter$4 */
        /* loaded from: classes.dex */
        public class AnonymousClass4 implements cs {
            final /* synthetic */ ETextView val$icon_color;

            public AnonymousClass4(ETextView eTextView) {
                r2 = eTextView;
            }

            @Override // i.cs
            public void onColorSelected(int i2, int i3) {
                ShortcutMenuStripSettingsActivity shortcutMenuStripSettingsActivity = ShortcutMenuStripSettingsActivity.this;
                if (i3 == 0) {
                    shortcutMenuStripSettingsActivity.mShortcutMenuStrip.setIconColor(null);
                    ShortcutAdapter shortcutAdapter = ShortcutAdapter.this;
                    ETextView eTextView = r2;
                    shortcutAdapter.setTextViewStuff(eTextView, "-", eTextView.getInitialColor(), true);
                    return;
                }
                shortcutMenuStripSettingsActivity.dirty = true;
                ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.setIconColor(ShortcutAdapter.this.getHexColor(i3));
                ShortcutAdapter shortcutAdapter2 = ShortcutAdapter.this;
                shortcutAdapter2.setTextViewStuff(r2, ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getIconColor(), Integer.valueOf(i3), false);
            }

            @Override // i.cs
            public void onDialogCancelClicked(int i2) {
                ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.setIconColor(null);
                ShortcutAdapter shortcutAdapter = ShortcutAdapter.this;
                ETextView eTextView = r2;
                shortcutAdapter.setTextViewStuff(eTextView, "-", eTextView.getInitialColor(), true);
            }

            @Override // i.cs
            public void onDialogDismissed(int i2) {
            }
        }

        /* compiled from: RBMods */
        /* renamed from: acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity$ShortcutAdapter$5 */
        /* loaded from: classes.dex */
        public class AnonymousClass5 implements cs {
            final /* synthetic */ ETextView val$text_color;

            public AnonymousClass5(ETextView eTextView) {
                r2 = eTextView;
            }

            @Override // i.cs
            public void onColorSelected(int i2, int i3) {
                ShortcutMenuStripSettingsActivity shortcutMenuStripSettingsActivity = ShortcutMenuStripSettingsActivity.this;
                if (i3 == 0) {
                    shortcutMenuStripSettingsActivity.mShortcutMenuStrip.setTextColor(null);
                    ShortcutAdapter shortcutAdapter = ShortcutAdapter.this;
                    ETextView eTextView = r2;
                    shortcutAdapter.setTextViewStuff(eTextView, "-", eTextView.getInitialColor(), true);
                    return;
                }
                shortcutMenuStripSettingsActivity.dirty = true;
                ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.setTextColor(ShortcutAdapter.this.getHexColor(i3));
                ShortcutAdapter shortcutAdapter2 = ShortcutAdapter.this;
                shortcutAdapter2.setTextViewStuff(r2, ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getTextColor(), Integer.valueOf(i3), false);
            }

            @Override // i.cs
            public void onDialogCancelClicked(int i2) {
                ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.setTextColor(null);
                ShortcutAdapter shortcutAdapter = ShortcutAdapter.this;
                ETextView eTextView = r2;
                shortcutAdapter.setTextViewStuff(eTextView, "-", eTextView.getInitialColor(), true);
            }

            @Override // i.cs
            public void onDialogDismissed(int i2) {
            }
        }

        /* compiled from: RBMods */
        /* renamed from: acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity$ShortcutAdapter$6 */
        /* loaded from: classes.dex */
        public class AnonymousClass6 implements ReorderableSelectableDialog.Callback<MenuStripInfo> {
            final /* synthetic */ et0 val$adapter;

            public AnonymousClass6(et0 et0Var) {
                r2 = et0Var;
            }

            @Override // acr.browser.lightning.dialog.ReorderableSelectableDialog.Callback
            public void onCancel() {
            }

            @Override // acr.browser.lightning.dialog.ReorderableSelectableDialog.Callback
            public void onSave(List<MenuStripInfo> list) {
                ArrayList arrayList = new ArrayList(list.size());
                for (MenuStripInfo menuStripInfo : list) {
                    if (menuStripInfo.isSelected() && !ShortcutMenuStripSettingsActivity.this.mAdapter.hasItem(menuStripInfo)) {
                        arrayList.add(menuStripInfo);
                    }
                }
                if (arrayList.size() > 0) {
                    ShortcutMenuStripSettingsActivity.this.dirty = true;
                    r2.addAll(arrayList, true);
                }
            }
        }

        /* compiled from: RBMods */
        /* renamed from: acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity$ShortcutAdapter$7 */
        /* loaded from: classes.dex */
        public class AnonymousClass7 extends DismissListener {
            public AnonymousClass7() {
            }

            @Override // acr.browser.lightning.view.DismissListener
            public void onDialogDismiss(DialogInterface dialogInterface) {
                ShortcutMenuStripSettingsActivity.this.setActivityResultListener(null);
            }
        }

        /* compiled from: RBMods */
        /* renamed from: acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity$ShortcutAdapter$8 */
        /* loaded from: classes.dex */
        public class AnonymousClass8 extends bb1 {
            lx0 file = null;
            final /* synthetic */ mi1 val$dialog;
            final /* synthetic */ AtomicReference val$iconBitmap;
            final /* synthetic */ MenuStripInfo val$record;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass8(c01 c01Var, MenuStripInfo menuStripInfo, AtomicReference atomicReference, mi1 mi1Var) {
                super(c01Var);
                r3 = menuStripInfo;
                r4 = atomicReference;
                r5 = mi1Var;
                this.file = null;
            }

            @Override // i.xg0
            public Void doInBackground() {
                FileOutputStream fileOutputStream = null;
                try {
                    lx0 lx0Var = new lx0(ShortcutMenuStripSettingsActivity.this.getFilesDir(), "icons/.tmp");
                    lx0Var.m7027();
                    lx0 lx0Var2 = new lx0(r3.getIconKey() + ".png", lx0Var);
                    this.file = lx0Var2;
                    FileOutputStream m7025 = lx0Var2.m7025(null);
                    try {
                        ((Bitmap) r4.get()).compress(Bitmap.CompressFormat.PNG, 100, m7025);
                        d43.m4387(m7025);
                        return null;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = m7025;
                        try {
                            d43.m4387(fileOutputStream);
                            d43.m4408(this.file);
                            throw th;
                        } catch (Throwable th2) {
                            d43.m4387(fileOutputStream);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }

            @Override // i.xg0
            public void onCancelled(Void r1, Throwable th) {
                d43.m4408(this.file);
            }

            @Override // i.bb1
            public void onSuccess2(Void r1) {
                r5.dismiss();
            }
        }

        /* compiled from: RBMods */
        /* renamed from: acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity$ShortcutAdapter$9 */
        /* loaded from: classes.dex */
        public class AnonymousClass9 extends bb1 {
            lx0 file = null;
            final /* synthetic */ Intent val$data;
            final /* synthetic */ ImageView val$icon;
            final /* synthetic */ AtomicReference val$iconBitmap;
            final /* synthetic */ int val$index;
            final /* synthetic */ MenuStripInfo val$record;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass9(c01 c01Var, Intent intent, int i2, MenuStripInfo menuStripInfo, AtomicReference atomicReference, ImageView imageView) {
                super(c01Var);
                r3 = intent;
                r4 = i2;
                r5 = menuStripInfo;
                r6 = atomicReference;
                r7 = imageView;
                this.file = null;
            }

            @Override // i.xg0
            public Void doInBackground() {
                FileOutputStream fileOutputStream;
                FileOutputStream fileOutputStream2 = null;
                try {
                    int m4435 = d43.m4435(24.0f);
                    Bitmap m4436 = d43.m4436(MediaStore.Images.Media.getBitmap(ShortcutMenuStripSettingsActivity.this.getActivity2().getContentResolver(), r3.getData()), m4435, m4435);
                    if (r4 >= 0) {
                        lx0 lx0Var = new lx0(ShortcutMenuStripSettingsActivity.this.getFilesDir(), "icons/.tmp");
                        lx0Var.m7027();
                        lx0 lx0Var2 = new lx0(r5.getIconKey() + ".png", lx0Var);
                        this.file = lx0Var2;
                        fileOutputStream = lx0Var2.m7025(null);
                        try {
                            m4436.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        } catch (Throwable th) {
                            th = th;
                            fileOutputStream2 = fileOutputStream;
                            try {
                                d43.m4387(fileOutputStream2);
                                d43.m4408(this.file);
                                throw th;
                            } finally {
                                d43.m4387(fileOutputStream2);
                            }
                        }
                    } else {
                        fileOutputStream = null;
                    }
                    r6.set(m4436);
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                }
            }

            @Override // i.xg0
            public void onCancelled(Void r1, Throwable th) {
                d43.m4408(this.file);
            }

            @Override // i.bb1
            public void onSuccess2(Void r2) {
                Object obj = r6.get();
                ShortcutAdapter shortcutAdapter = ShortcutAdapter.this;
                if (obj != null) {
                    if (shortcutAdapter.customIconColor != null) {
                        r7.clearColorFilter();
                    }
                    r7.setImageBitmap((Bitmap) r6.get());
                } else {
                    if (shortcutAdapter.customIconColor != null) {
                        r7.setColorFilter(ShortcutAdapter.this.customIconColor.intValue());
                    }
                    ImageView imageView = r7;
                    boolean isDarkTheme = ShortcutMenuStripSettingsActivity.this.isDarkTheme();
                    MenuStripInfo menuStripInfo = r5;
                    imageView.setImageResource(isDarkTheme ? menuStripInfo.getIconResDark() : menuStripInfo.getIconResLight());
                }
            }
        }

        public ShortcutAdapter(List<MenuStripInfo> list) {
            super(dt0.f4602, list, true);
            this.customIconColor = d43.m4567(ShortcutMenuStripSettingsActivity.this.getApplicationContext()).m7856(null);
        }

        private void addWebpageShortcut(et0 et0Var) {
            showSelectionDialog(et0Var, -1, ShortcutMenuStrip.getWebpageShortcut());
        }

        private void editShortcut(et0 et0Var, int i2, MenuStripInfo menuStripInfo) {
            showSelectionDialog(et0Var, i2, menuStripInfo);
        }

        public String getHexColor(int i2) {
            return d43.m4568(i2);
        }

        public boolean hasItem(MenuStripInfo menuStripInfo) {
            Iterator<Object> it = getValues().iterator();
            while (it.hasNext()) {
                MenuStripInfo menuStripInfo2 = (MenuStripInfo) it.next();
                if (menuStripInfo.getActionId() == menuStripInfo2.getActionId() && ((TextUtils.isEmpty(menuStripInfo2.getData()) && TextUtils.isEmpty(menuStripInfo.getData())) || d43.m4273(menuStripInfo.getData(), menuStripInfo2.getData()))) {
                    return true;
                }
            }
            return false;
        }

        public /* synthetic */ void lambda$getFooterView$8(et0 et0Var, View view) {
            ShortcutMenuStripSettingsActivity shortcutMenuStripSettingsActivity = ShortcutMenuStripSettingsActivity.this;
            List<MenuStripInfo> itemsForSelection = ShortcutMenuStrip.getItemsForSelection(shortcutMenuStripSettingsActivity, shortcutMenuStripSettingsActivity.mBookmarkManager);
            Iterator<Object> it = ShortcutMenuStripSettingsActivity.this.mAdapter.getValues().iterator();
            while (it.hasNext()) {
                MenuStripInfo menuStripInfo = (MenuStripInfo) it.next();
                for (MenuStripInfo menuStripInfo2 : itemsForSelection) {
                    if (menuStripInfo2.getActionId() == menuStripInfo.getActionId() && ((TextUtils.isEmpty(menuStripInfo2.getData()) && TextUtils.isEmpty(menuStripInfo.getData())) || d43.m4273(menuStripInfo2.getData(), menuStripInfo.getData()))) {
                        menuStripInfo2.setSelected(true);
                        break;
                    }
                }
            }
            ShortcutMenuStripSettingsActivity shortcutMenuStripSettingsActivity2 = ShortcutMenuStripSettingsActivity.this;
            new ReorderableSelectableDialog(shortcutMenuStripSettingsActivity2, itemsForSelection, shortcutMenuStripSettingsActivity2.isDarkTheme(), true, true, true, ShortcutMenuStripSettingsActivity.this.getString(R.string.select_shortcuts), new ReorderableSelectableDialog.Callback<MenuStripInfo>() { // from class: acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity.ShortcutAdapter.6
                final /* synthetic */ et0 val$adapter;

                public AnonymousClass6(et0 et0Var2) {
                    r2 = et0Var2;
                }

                @Override // acr.browser.lightning.dialog.ReorderableSelectableDialog.Callback
                public void onCancel() {
                }

                @Override // acr.browser.lightning.dialog.ReorderableSelectableDialog.Callback
                public void onSave(List<MenuStripInfo> list) {
                    ArrayList arrayList = new ArrayList(list.size());
                    for (MenuStripInfo menuStripInfo3 : list) {
                        if (menuStripInfo3.isSelected() && !ShortcutMenuStripSettingsActivity.this.mAdapter.hasItem(menuStripInfo3)) {
                            arrayList.add(menuStripInfo3);
                        }
                    }
                    if (arrayList.size() > 0) {
                        ShortcutMenuStripSettingsActivity.this.dirty = true;
                        r2.addAll(arrayList, true);
                    }
                }
            }).show(ShortcutMenuStripSettingsActivity.this.getString(R.string.select));
        }

        public /* synthetic */ void lambda$getFooterView$9(et0 et0Var, View view) {
            addWebpageShortcut(et0Var);
        }

        public /* synthetic */ void lambda$getHeaderView$0(CompoundButton compoundButton, boolean z) {
            ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.setEnabled(z);
        }

        public /* synthetic */ void lambda$getHeaderView$1(EditText editText, EditText editText2, CompoundButton compoundButton, boolean z) {
            ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.setEnableLabel(z);
            CharSequence concat = TextUtils.concat(ShortcutMenuStripSettingsActivity.this.getString(R.string.agent_default), " (", String.valueOf(ShortcutMenuStripSettingsActivity.this.getResources().getInteger(ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.isEnableLabel() ? R.integer.menustrip_label_min_width : R.integer.menustrip_no_label_min_width)), ")");
            editText.setHint(concat);
            editText2.setHint(concat);
        }

        public /* synthetic */ void lambda$getHeaderView$2(CompoundButton compoundButton, boolean z) {
            ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.setHideOnScroll(z);
        }

        public /* synthetic */ void lambda$getHeaderView$3(TextView textView, TextView textView2, AdapterView adapterView, View view, int i2, long j) {
            ShortcutMenuStripSettingsActivity.this.dirty = true;
            ShortcutMenuStrip shortcutMenuStrip = ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip;
            if (i2 == 1) {
                shortcutMenuStrip.setPosition(2);
            } else if (i2 == 2) {
                shortcutMenuStrip.setPosition(1);
            } else if (i2 == 3) {
                shortcutMenuStrip.setPosition(3);
            } else {
                shortcutMenuStrip.setPosition(0);
            }
            ShortcutMenuStripSettingsActivity shortcutMenuStripSettingsActivity = ShortcutMenuStripSettingsActivity.this;
            textView.setText(TextUtils.concat(shortcutMenuStripSettingsActivity.getString(shortcutMenuStripSettingsActivity.mShortcutMenuStrip.isHorizontal() ? R.string.strip_height : R.string.strip_width), " (dp)"));
            ShortcutMenuStripSettingsActivity shortcutMenuStripSettingsActivity2 = ShortcutMenuStripSettingsActivity.this;
            textView2.setText(TextUtils.concat(shortcutMenuStripSettingsActivity2.getString(shortcutMenuStripSettingsActivity2.mShortcutMenuStrip.isHorizontal() ? R.string.item_minimum_width : R.string.item_minimum_height), " (dp)"));
        }

        public /* synthetic */ void lambda$getHeaderView$4(AdapterView adapterView, View view, int i2, long j) {
            ShortcutMenuStrip shortcutMenuStrip;
            int i3;
            ShortcutMenuStripSettingsActivity.this.dirty = true;
            boolean isHorizontal = ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.isHorizontal();
            ShortcutMenuStripSettingsActivity shortcutMenuStripSettingsActivity = ShortcutMenuStripSettingsActivity.this;
            if (isHorizontal) {
                if (i2 == 1) {
                    shortcutMenuStripSettingsActivity.mShortcutMenuStrip.setGravity(2);
                    return;
                }
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            shortcutMenuStrip = shortcutMenuStripSettingsActivity.mShortcutMenuStrip;
                            i3 = 0;
                        }
                        shortcutMenuStrip = shortcutMenuStripSettingsActivity.mShortcutMenuStrip;
                        i3 = 6;
                    }
                    shortcutMenuStrip = shortcutMenuStripSettingsActivity.mShortcutMenuStrip;
                    i3 = 5;
                }
                shortcutMenuStripSettingsActivity.mShortcutMenuStrip.setGravity(4);
                return;
            }
            if (i2 == 1) {
                shortcutMenuStripSettingsActivity.mShortcutMenuStrip.setGravity(3);
                return;
            }
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        shortcutMenuStripSettingsActivity.mShortcutMenuStrip.setGravity(1);
                        return;
                    }
                    shortcutMenuStrip = shortcutMenuStripSettingsActivity.mShortcutMenuStrip;
                    i3 = 6;
                }
                shortcutMenuStrip = shortcutMenuStripSettingsActivity.mShortcutMenuStrip;
                i3 = 5;
            }
            shortcutMenuStripSettingsActivity.mShortcutMenuStrip.setGravity(4);
            return;
            shortcutMenuStrip.setGravity(i3);
        }

        public void lambda$getHeaderView$5(ETextView eTextView, View view) {
            as m3822 = bs.m3822();
            m3822.f2822 = 1;
            m3822.f2823 = true;
            m3822.f2826 = ShortcutMenuStripSettingsActivity.this.getString(R.string.reset);
            m3822.f2824 = TextUtils.isEmpty(ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getBackGroundColor()) ? 0 : Color.parseColor(ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getBackGroundColor());
            bs m3546 = m3822.m3546();
            m3546.f3389 = new cs() { // from class: acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity.ShortcutAdapter.3
                final /* synthetic */ ETextView val$background_color;

                public AnonymousClass3(ETextView eTextView2) {
                    r2 = eTextView2;
                }

                @Override // i.cs
                public void onColorSelected(int i2, int i3) {
                    ShortcutMenuStripSettingsActivity shortcutMenuStripSettingsActivity = ShortcutMenuStripSettingsActivity.this;
                    if (i3 == 0) {
                        shortcutMenuStripSettingsActivity.mShortcutMenuStrip.setBackGroundColor(null);
                        ShortcutAdapter shortcutAdapter = ShortcutAdapter.this;
                        ETextView eTextView2 = r2;
                        shortcutAdapter.setTextViewStuff(eTextView2, "-", eTextView2.getInitialColor(), true);
                        return;
                    }
                    shortcutMenuStripSettingsActivity.dirty = true;
                    ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.setBackGroundColor(ShortcutAdapter.this.getHexColor(i3));
                    ShortcutAdapter shortcutAdapter2 = ShortcutAdapter.this;
                    shortcutAdapter2.setTextViewStuff(r2, ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getBackGroundColor(), Integer.valueOf(i3), false);
                }

                @Override // i.cs
                public void onDialogCancelClicked(int i2) {
                    ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.setBackGroundColor(null);
                    ShortcutAdapter shortcutAdapter = ShortcutAdapter.this;
                    ETextView eTextView2 = r2;
                    shortcutAdapter.setTextViewStuff(eTextView2, "-", eTextView2.getInitialColor(), true);
                }

                @Override // i.cs
                public void onDialogDismissed(int i2) {
                }
            };
            m3546.show(ShortcutMenuStripSettingsActivity.this.getFragmentManager(), UUID.randomUUID().toString());
        }

        public void lambda$getHeaderView$6(ETextView eTextView, View view) {
            as m3822 = bs.m3822();
            m3822.f2822 = 2;
            m3822.f2823 = true;
            m3822.f2826 = ShortcutMenuStripSettingsActivity.this.getString(R.string.reset);
            m3822.f2824 = TextUtils.isEmpty(ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getIconColor()) ? 0 : Color.parseColor(ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getIconColor());
            bs m3546 = m3822.m3546();
            m3546.f3389 = new cs() { // from class: acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity.ShortcutAdapter.4
                final /* synthetic */ ETextView val$icon_color;

                public AnonymousClass4(ETextView eTextView2) {
                    r2 = eTextView2;
                }

                @Override // i.cs
                public void onColorSelected(int i2, int i3) {
                    ShortcutMenuStripSettingsActivity shortcutMenuStripSettingsActivity = ShortcutMenuStripSettingsActivity.this;
                    if (i3 == 0) {
                        shortcutMenuStripSettingsActivity.mShortcutMenuStrip.setIconColor(null);
                        ShortcutAdapter shortcutAdapter = ShortcutAdapter.this;
                        ETextView eTextView2 = r2;
                        shortcutAdapter.setTextViewStuff(eTextView2, "-", eTextView2.getInitialColor(), true);
                        return;
                    }
                    shortcutMenuStripSettingsActivity.dirty = true;
                    ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.setIconColor(ShortcutAdapter.this.getHexColor(i3));
                    ShortcutAdapter shortcutAdapter2 = ShortcutAdapter.this;
                    shortcutAdapter2.setTextViewStuff(r2, ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getIconColor(), Integer.valueOf(i3), false);
                }

                @Override // i.cs
                public void onDialogCancelClicked(int i2) {
                    ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.setIconColor(null);
                    ShortcutAdapter shortcutAdapter = ShortcutAdapter.this;
                    ETextView eTextView2 = r2;
                    shortcutAdapter.setTextViewStuff(eTextView2, "-", eTextView2.getInitialColor(), true);
                }

                @Override // i.cs
                public void onDialogDismissed(int i2) {
                }
            };
            m3546.show(ShortcutMenuStripSettingsActivity.this.getFragmentManager(), UUID.randomUUID().toString());
        }

        public void lambda$getHeaderView$7(ETextView eTextView, View view) {
            as m3822 = bs.m3822();
            m3822.f2822 = 3;
            m3822.f2823 = true;
            m3822.f2826 = ShortcutMenuStripSettingsActivity.this.getString(R.string.reset);
            m3822.f2824 = TextUtils.isEmpty(ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getTextColor()) ? 0 : Color.parseColor(ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getTextColor());
            bs m3546 = m3822.m3546();
            m3546.f3389 = new cs() { // from class: acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity.ShortcutAdapter.5
                final /* synthetic */ ETextView val$text_color;

                public AnonymousClass5(ETextView eTextView2) {
                    r2 = eTextView2;
                }

                @Override // i.cs
                public void onColorSelected(int i2, int i3) {
                    ShortcutMenuStripSettingsActivity shortcutMenuStripSettingsActivity = ShortcutMenuStripSettingsActivity.this;
                    if (i3 == 0) {
                        shortcutMenuStripSettingsActivity.mShortcutMenuStrip.setTextColor(null);
                        ShortcutAdapter shortcutAdapter = ShortcutAdapter.this;
                        ETextView eTextView2 = r2;
                        shortcutAdapter.setTextViewStuff(eTextView2, "-", eTextView2.getInitialColor(), true);
                        return;
                    }
                    shortcutMenuStripSettingsActivity.dirty = true;
                    ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.setTextColor(ShortcutAdapter.this.getHexColor(i3));
                    ShortcutAdapter shortcutAdapter2 = ShortcutAdapter.this;
                    shortcutAdapter2.setTextViewStuff(r2, ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getTextColor(), Integer.valueOf(i3), false);
                }

                @Override // i.cs
                public void onDialogCancelClicked(int i2) {
                    ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.setTextColor(null);
                    ShortcutAdapter shortcutAdapter = ShortcutAdapter.this;
                    ETextView eTextView2 = r2;
                    shortcutAdapter.setTextViewStuff(eTextView2, "-", eTextView2.getInitialColor(), true);
                }

                @Override // i.cs
                public void onDialogDismissed(int i2) {
                }
            };
            m3546.show(ShortcutMenuStripSettingsActivity.this.getFragmentManager(), UUID.randomUUID().toString());
        }

        public /* synthetic */ void lambda$onCreateViewHolder$10(ViewHolder viewHolder, et0 et0Var, View view) {
            int adapterPosition = viewHolder.getAdapterPosition();
            editShortcut(et0Var, adapterPosition, (MenuStripInfo) et0Var.getItem(adapterPosition));
        }

        public /* synthetic */ void lambda$onCreateViewHolder$11(et0 et0Var, int i2, mi1 mi1Var, m30 m30Var) {
            ShortcutMenuStripSettingsActivity.this.dirty = true;
            et0Var.remove(i2, true);
        }

        public /* synthetic */ void lambda$onCreateViewHolder$12(ViewHolder viewHolder, et0 et0Var, View view) {
            int adapterPosition = viewHolder.getAdapterPosition();
            MenuStripInfo menuStripInfo = (MenuStripInfo) et0Var.getItem(adapterPosition);
            if (!TextUtils.isEmpty(menuStripInfo.getLabel()) || menuStripInfo.getIconBitmap() != null) {
                new ei1(ShortcutMenuStripSettingsActivity.this).title(R.string.confirm).canceledOnTouchOutside(false).content(R.string.q_delete_this_record).positiveText(ShortcutMenuStripSettingsActivity.this.getString(R.string.action_yes)).negativeText(ShortcutMenuStripSettingsActivity.this.getString(R.string.action_no)).onPositive(new i9(this, et0Var, adapterPosition, 7)).show();
            } else {
                ShortcutMenuStripSettingsActivity.this.dirty = true;
                et0Var.remove(adapterPosition, true);
            }
        }

        public /* synthetic */ void lambda$showSelectionDialog$13(View view) {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ShortcutMenuStripSettingsActivity shortcutMenuStripSettingsActivity = ShortcutMenuStripSettingsActivity.this;
            shortcutMenuStripSettingsActivity.startActivityForResult(Intent.createChooser(intent, shortcutMenuStripSettingsActivity.getString(R.string.select_image)), 147);
        }

        public /* synthetic */ void lambda$showSelectionDialog$14(AtomicReference atomicReference, ImageView imageView, MenuStripInfo menuStripInfo, View view) {
            atomicReference.set(null);
            Integer num = this.customIconColor;
            if (num != null) {
                imageView.setColorFilter(num.intValue());
            }
            imageView.setImageResource(ShortcutMenuStripSettingsActivity.this.isDarkTheme() ? menuStripInfo.getIconResDark() : menuStripInfo.getIconResLight());
        }

        public void lambda$showSelectionDialog$16(MenuStripInfo menuStripInfo, EditText editText, int i2, CheckBox checkBox, EditText editText2, AtomicReference atomicReference, CheckBox checkBox2, et0 et0Var, mi1 mi1Var, m30 m30Var) {
            String string;
            if (menuStripInfo.getActionId() == 73) {
                String m4519 = d43.m4519(MyAppCompatActivity.getTrimmedText(editText), "/");
                if (TextUtils.isEmpty(m4519) || !d43.m4277(m4519)) {
                    ShortcutMenuStripSettingsActivity shortcutMenuStripSettingsActivity = ShortcutMenuStripSettingsActivity.this;
                    string = shortcutMenuStripSettingsActivity.getString(R.string.enter_valid_x, shortcutMenuStripSettingsActivity.getString(R.string.hint_url));
                } else {
                    String m4687 = d43.m4687(m4519, false, true);
                    if (ShortcutMenuStripSettingsActivity.this.mAdapter.doesUrlExist(i2, m4687)) {
                        string = ShortcutMenuStripSettingsActivity.this.getString(R.string.url_exists);
                    } else {
                        menuStripInfo.setData(m4687);
                        menuStripInfo.setData2(checkBox.isChecked());
                    }
                }
                editText.setError(string);
                return;
            }
            ShortcutMenuStripSettingsActivity.this.dirty = true;
            menuStripInfo.setLabel(editText2.getText().toString().trim());
            menuStripInfo.setIconBitmap((Bitmap) atomicReference.get());
            menuStripInfo.setApplyIconColor(checkBox2.isChecked());
            if (i2 >= 0) {
                et0Var.notifyItemChanged(i2);
                mi1Var.dismiss();
            } else {
                et0Var.add(menuStripInfo, true);
                if (atomicReference.get() != null) {
                    new bb1(mi1Var) { // from class: acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity.ShortcutAdapter.8
                        lx0 file = null;
                        final /* synthetic */ mi1 val$dialog;
                        final /* synthetic */ AtomicReference val$iconBitmap;
                        final /* synthetic */ MenuStripInfo val$record;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass8(mi1 mi1Var2, MenuStripInfo menuStripInfo2, AtomicReference atomicReference2, mi1 mi1Var22) {
                            super(mi1Var22);
                            r3 = menuStripInfo2;
                            r4 = atomicReference2;
                            r5 = mi1Var22;
                            this.file = null;
                        }

                        @Override // i.xg0
                        public Void doInBackground() {
                            FileOutputStream fileOutputStream = null;
                            try {
                                lx0 lx0Var = new lx0(ShortcutMenuStripSettingsActivity.this.getFilesDir(), "icons/.tmp");
                                lx0Var.m7027();
                                lx0 lx0Var2 = new lx0(r3.getIconKey() + ".png", lx0Var);
                                this.file = lx0Var2;
                                FileOutputStream m7025 = lx0Var2.m7025(null);
                                try {
                                    ((Bitmap) r4.get()).compress(Bitmap.CompressFormat.PNG, 100, m7025);
                                    d43.m4387(m7025);
                                    return null;
                                } catch (Throwable th) {
                                    th = th;
                                    fileOutputStream = m7025;
                                    try {
                                        d43.m4387(fileOutputStream);
                                        d43.m4408(this.file);
                                        throw th;
                                    } catch (Throwable th2) {
                                        d43.m4387(fileOutputStream);
                                        throw th2;
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }

                        @Override // i.xg0
                        public void onCancelled(Void r1, Throwable th) {
                            d43.m4408(this.file);
                        }

                        @Override // i.bb1
                        public void onSuccess2(Void r1) {
                            r5.dismiss();
                        }
                    }.execute();
                }
            }
        }

        public /* synthetic */ boolean lambda$showSelectionDialog$17(DialogInterface dialogInterface, int i2, MenuStripInfo menuStripInfo, AtomicReference atomicReference, ImageView imageView, int i3, int i4, Intent intent) {
            if (i3 != 147) {
                return false;
            }
            if (i4 == -1) {
                new bb1((mi1) dialogInterface) { // from class: acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity.ShortcutAdapter.9
                    lx0 file = null;
                    final /* synthetic */ Intent val$data;
                    final /* synthetic */ ImageView val$icon;
                    final /* synthetic */ AtomicReference val$iconBitmap;
                    final /* synthetic */ int val$index;
                    final /* synthetic */ MenuStripInfo val$record;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass9(c01 c01Var, Intent intent2, int i22, MenuStripInfo menuStripInfo2, AtomicReference atomicReference2, ImageView imageView2) {
                        super(c01Var);
                        r3 = intent2;
                        r4 = i22;
                        r5 = menuStripInfo2;
                        r6 = atomicReference2;
                        r7 = imageView2;
                        this.file = null;
                    }

                    @Override // i.xg0
                    public Void doInBackground() {
                        FileOutputStream fileOutputStream;
                        FileOutputStream fileOutputStream2 = null;
                        try {
                            int m4435 = d43.m4435(24.0f);
                            Bitmap m4436 = d43.m4436(MediaStore.Images.Media.getBitmap(ShortcutMenuStripSettingsActivity.this.getActivity2().getContentResolver(), r3.getData()), m4435, m4435);
                            if (r4 >= 0) {
                                lx0 lx0Var = new lx0(ShortcutMenuStripSettingsActivity.this.getFilesDir(), "icons/.tmp");
                                lx0Var.m7027();
                                lx0 lx0Var2 = new lx0(r5.getIconKey() + ".png", lx0Var);
                                this.file = lx0Var2;
                                fileOutputStream = lx0Var2.m7025(null);
                                try {
                                    m4436.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                                } catch (Throwable th) {
                                    th = th;
                                    fileOutputStream2 = fileOutputStream;
                                    try {
                                        d43.m4387(fileOutputStream2);
                                        d43.m4408(this.file);
                                        throw th;
                                    } finally {
                                        d43.m4387(fileOutputStream2);
                                    }
                                }
                            } else {
                                fileOutputStream = null;
                            }
                            r6.set(m4436);
                            return null;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }

                    @Override // i.xg0
                    public void onCancelled(Void r1, Throwable th) {
                        d43.m4408(this.file);
                    }

                    @Override // i.bb1
                    public void onSuccess2(Void r2) {
                        Object obj = r6.get();
                        ShortcutAdapter shortcutAdapter = ShortcutAdapter.this;
                        if (obj != null) {
                            if (shortcutAdapter.customIconColor != null) {
                                r7.clearColorFilter();
                            }
                            r7.setImageBitmap((Bitmap) r6.get());
                        } else {
                            if (shortcutAdapter.customIconColor != null) {
                                r7.setColorFilter(ShortcutAdapter.this.customIconColor.intValue());
                            }
                            ImageView imageView2 = r7;
                            boolean isDarkTheme = ShortcutMenuStripSettingsActivity.this.isDarkTheme();
                            MenuStripInfo menuStripInfo2 = r5;
                            imageView2.setImageResource(isDarkTheme ? menuStripInfo2.getIconResDark() : menuStripInfo2.getIconResLight());
                        }
                    }
                }.execute();
            }
            return true;
        }

        public /* synthetic */ void lambda$showSelectionDialog$18(int i2, MenuStripInfo menuStripInfo, AtomicReference atomicReference, ImageView imageView, DialogInterface dialogInterface) {
            ShortcutMenuStripSettingsActivity.this.setActivityResultListener(new si(i2, this, dialogInterface, imageView, menuStripInfo, atomicReference));
        }

        public void setTextViewStuff(TextView textView, String str, Integer num, boolean z) {
            textView.setText(str);
            textView.setTextColor(num != null ? num.intValue() : 0);
            textView.setBackgroundResource(z ? 0 : ShortcutMenuStripSettingsActivity.this.isDarkTheme() ? R.color.selection_overlay_dark : R.color.selection_overlay_light);
        }

        private void showSelectionDialog(final et0 et0Var, final int i2, final MenuStripInfo menuStripInfo) {
            View inflate = ShortcutMenuStripSettingsActivity.this.getLayoutInflater().inflate(R.layout.dialog_edit_menu_shortcut, (ViewGroup) null);
            ImageView imageView = (ImageView) inflate.findViewById(R.id.icon);
            final EditText editText = (EditText) inflate.findViewById(R.id.label);
            final EditText editText2 = (EditText) inflate.findViewById(R.id.url);
            final CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.open_url_new_tab);
            if (menuStripInfo.getActionId() == 73) {
                inflate.findViewById(R.id.urlLL).setVisibility(0);
                checkBox.setVisibility(0);
                checkBox.setChecked(menuStripInfo.getData2());
                editText2.setText(menuStripInfo.getData());
            }
            final CheckBox checkBox2 = (CheckBox) inflate.findViewById(R.id.applyColor);
            Integer num = this.customIconColor;
            if (num != null) {
                imageView.setColorFilter(num.intValue());
            }
            if (menuStripInfo.getIconBitmap() != null) {
                imageView.setImageBitmap(menuStripInfo.getIconBitmap());
            } else {
                imageView.setImageResource(ShortcutMenuStripSettingsActivity.this.isDarkTheme() ? menuStripInfo.getIconResDark() : menuStripInfo.getIconResLight());
            }
            editText.setText(menuStripInfo.getLabel());
            checkBox2.setChecked(menuStripInfo.isApplyIconColor());
            final AtomicReference atomicReference = new AtomicReference(menuStripInfo.getIconBitmap());
            inflate.findViewById(R.id.action_edit).setOnClickListener(new n2(this, 25));
            inflate.findViewById(R.id.action_reset).setOnClickListener(new nk(this, atomicReference, imageView, menuStripInfo, 8));
            new ei1(ShortcutMenuStripSettingsActivity.this).title(menuStripInfo.getName(ShortcutMenuStripSettingsActivity.this)).autoDismiss(false).canceledOnTouchOutside(false).customView(inflate, false).positiveText(i2 < 0 ? R.string.add : R.string.action_set).negativeText(R.string.action_cancel).onNegative(new ab2(6)).onPositive(new li1() { // from class: i.te2
                @Override // i.li1
                public final void onClick(mi1 mi1Var, m30 m30Var) {
                    ShortcutMenuStripSettingsActivity.ShortcutAdapter.this.lambda$showSelectionDialog$16(menuStripInfo, editText2, i2, checkBox, editText, atomicReference, checkBox2, et0Var, mi1Var, m30Var);
                }
            }).showListener(new dk(this, i2, menuStripInfo, atomicReference, imageView)).dismissListener(new DismissListener() { // from class: acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity.ShortcutAdapter.7
                public AnonymousClass7() {
                }

                @Override // acr.browser.lightning.view.DismissListener
                public void onDialogDismiss(DialogInterface dialogInterface) {
                    ShortcutMenuStripSettingsActivity.this.setActivityResultListener(null);
                }
            }).show();
        }

        public boolean doesUrlExist(int i2, String str) {
            String m4275 = d43.m4275(str);
            for (int i3 = 0; i3 < getItemCount(); i3++) {
                MenuStripInfo menuStripInfo = (MenuStripInfo) getItem(i3);
                if (menuStripInfo.getActionId() == 73 && m4275.equals(d43.m4275(menuStripInfo.getData())) && (i2 < 0 || i2 != i3)) {
                    return true;
                }
            }
            return false;
        }

        public <T extends View> T findViewById(int i2) {
            View view = this.headerView;
            if (view != null) {
                return (T) view.findViewById(i2);
            }
            return null;
        }

        @Override // i.et0
        public View getFooterView(final et0 et0Var, LayoutInflater layoutInflater, ViewGroup viewGroup) {
            if (this.footerView == null) {
                final int i2 = 0;
                View inflate = layoutInflater.inflate(R.layout.row_shortcut_menu_strip_footer, viewGroup, false);
                this.footerView = inflate;
                inflate.findViewById(R.id.add_menu_item).setOnClickListener(new View.OnClickListener(this) { // from class: i.xe2

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ ShortcutMenuStripSettingsActivity.ShortcutAdapter f16257;

                    {
                        this.f16257 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i3 = i2;
                        et0 et0Var2 = et0Var;
                        ShortcutMenuStripSettingsActivity.ShortcutAdapter shortcutAdapter = this.f16257;
                        if (i3 != 0) {
                            shortcutAdapter.lambda$getFooterView$9(et0Var2, view);
                        } else {
                            shortcutAdapter.lambda$getFooterView$8(et0Var2, view);
                        }
                    }
                });
                final int i3 = 1;
                this.footerView.findViewById(R.id.add_webpage_shortcut).setOnClickListener(new View.OnClickListener(this) { // from class: i.xe2

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ ShortcutMenuStripSettingsActivity.ShortcutAdapter f16257;

                    {
                        this.f16257 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i32 = i3;
                        et0 et0Var2 = et0Var;
                        ShortcutMenuStripSettingsActivity.ShortcutAdapter shortcutAdapter = this.f16257;
                        if (i32 != 0) {
                            shortcutAdapter.lambda$getFooterView$9(et0Var2, view);
                        } else {
                            shortcutAdapter.lambda$getFooterView$8(et0Var2, view);
                        }
                    }
                });
            }
            return this.footerView;
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x0227, code lost:
        
            if (acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getGravity() == 6) goto L123;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0262, code lost:
        
            r11 = 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x0260, code lost:
        
            r11 = 4;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x025e, code lost:
        
            if (acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getGravity() == 6) goto L123;
         */
        @Override // i.et0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public View getHeaderView(et0 et0Var, LayoutInflater layoutInflater, ViewGroup viewGroup) {
            final ETextView eTextView;
            int i2;
            if (this.headerView == null) {
                View inflate = layoutInflater.inflate(R.layout.row_shortcut_menu_strip_header, viewGroup, false);
                this.headerView = inflate;
                ESwitch eSwitch = (ESwitch) inflate.findViewById(R.id.enable);
                ESwitch eSwitch2 = (ESwitch) this.headerView.findViewById(R.id.enable_label);
                ESwitch eSwitch3 = (ESwitch) this.headerView.findViewById(R.id.hide_strip_on_scroll);
                final ETextView eTextView2 = (ETextView) this.headerView.findViewById(R.id.background_color);
                final ETextView eTextView3 = (ETextView) this.headerView.findViewById(R.id.icon_color);
                ETextView eTextView4 = (ETextView) this.headerView.findViewById(R.id.text_color);
                MaterialBetterSpinner materialBetterSpinner = (MaterialBetterSpinner) this.headerView.findViewById(R.id.position);
                MaterialBetterSpinner materialBetterSpinner2 = (MaterialBetterSpinner) this.headerView.findViewById(R.id.gravity);
                TextView textView = (TextView) this.headerView.findViewById(R.id.thickness_label);
                TextView textView2 = (TextView) this.headerView.findViewById(R.id.item_width_or_height_label);
                EditText editText = (EditText) this.headerView.findViewById(R.id.thickness);
                EditText editText2 = (EditText) this.headerView.findViewById(R.id.item_width_or_height);
                Integer m7854 = d43.m4567(ShortcutMenuStripSettingsActivity.this.getApplicationContext()).m7854(null);
                ShortcutMenuStripSettingsActivity shortcutMenuStripSettingsActivity = ShortcutMenuStripSettingsActivity.this;
                materialBetterSpinner.setAdapter(new rh1(shortcutMenuStripSettingsActivity, m7854, new String[]{shortcutMenuStripSettingsActivity.getString(R.string.left), ShortcutMenuStripSettingsActivity.this.getString(R.string.right), ShortcutMenuStripSettingsActivity.this.getString(R.string.top), ShortcutMenuStripSettingsActivity.this.getString(R.string.bottom)}));
                ShortcutMenuStripSettingsActivity shortcutMenuStripSettingsActivity2 = ShortcutMenuStripSettingsActivity.this;
                boolean isHorizontal = shortcutMenuStripSettingsActivity2.mShortcutMenuStrip.isHorizontal();
                ShortcutMenuStripSettingsActivity shortcutMenuStripSettingsActivity3 = ShortcutMenuStripSettingsActivity.this;
                materialBetterSpinner2.setAdapter(new rh1(shortcutMenuStripSettingsActivity2, m7854, isHorizontal ? shortcutMenuStripSettingsActivity3.horizontalGravity : shortcutMenuStripSettingsActivity3.verticalGravity));
                eSwitch.setChecked(ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.isEnabled());
                eSwitch2.setChecked(ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.isEnableLabel());
                eSwitch3.setChecked(ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.isHideOnScroll());
                if (!TextUtils.isEmpty(ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getBackGroundColor())) {
                    setTextViewStuff(eTextView2, ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getBackGroundColor(), Integer.valueOf(Color.parseColor(ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getBackGroundColor())), false);
                }
                if (!TextUtils.isEmpty(ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getIconColor())) {
                    setTextViewStuff(eTextView3, ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getIconColor(), Integer.valueOf(Color.parseColor(ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getIconColor())), false);
                }
                if (TextUtils.isEmpty(ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getTextColor())) {
                    eTextView = eTextView4;
                } else {
                    eTextView = eTextView4;
                    setTextViewStuff(eTextView, ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getTextColor(), Integer.valueOf(Color.parseColor(ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getTextColor())), false);
                }
                final int i3 = 2;
                final int i4 = 1;
                int i5 = ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getPosition() == 1 ? 2 : ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getPosition() == 2 ? 1 : ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getPosition() == 3 ? 3 : 0;
                boolean isHorizontal2 = ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.isHorizontal();
                ShortcutMenuStripSettingsActivity shortcutMenuStripSettingsActivity4 = ShortcutMenuStripSettingsActivity.this;
                if (isHorizontal2) {
                    if (shortcutMenuStripSettingsActivity4.mShortcutMenuStrip.getGravity() != 2) {
                        if (ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getGravity() != 4) {
                            if (ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getGravity() != 5) {
                            }
                            i2 = 3;
                        }
                        i2 = 2;
                    }
                    i2 = 1;
                } else {
                    if (shortcutMenuStripSettingsActivity4.mShortcutMenuStrip.getGravity() != 3) {
                        if (ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getGravity() != 4) {
                            if (ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getGravity() != 5) {
                            }
                            i2 = 3;
                        }
                        i2 = 2;
                    }
                    i2 = 1;
                }
                materialBetterSpinner.setSelectedText(materialBetterSpinner.getAdapter().getItem(i5).toString());
                materialBetterSpinner2.setSelectedText(materialBetterSpinner2.getAdapter().getItem(i2).toString());
                ShortcutMenuStripSettingsActivity shortcutMenuStripSettingsActivity5 = ShortcutMenuStripSettingsActivity.this;
                textView.setText(TextUtils.concat(shortcutMenuStripSettingsActivity5.getString(shortcutMenuStripSettingsActivity5.mShortcutMenuStrip.isHorizontal() ? R.string.strip_height : R.string.strip_width), " (dp)"));
                ShortcutMenuStripSettingsActivity shortcutMenuStripSettingsActivity6 = ShortcutMenuStripSettingsActivity.this;
                textView2.setText(TextUtils.concat(shortcutMenuStripSettingsActivity6.getString(shortcutMenuStripSettingsActivity6.mShortcutMenuStrip.isHorizontal() ? R.string.item_minimum_width : R.string.item_minimum_height), " (dp)"));
                CharSequence concat = TextUtils.concat(ShortcutMenuStripSettingsActivity.this.getString(R.string.agent_default), " (", String.valueOf(ShortcutMenuStripSettingsActivity.this.getResources().getInteger(ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.isEnableLabel() ? R.integer.menustrip_label_min_width : R.integer.menustrip_no_label_min_width)), ")");
                editText.setHint(concat);
                editText2.setHint(concat);
                if (ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getThickness() > 0) {
                    editText.setText(String.valueOf(ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getThickness()));
                }
                if (ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getMinItemHeightOrWidth() > 0) {
                    editText2.setText(String.valueOf(ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.getMinItemHeightOrWidth()));
                }
                final int i6 = 0;
                eSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: i.ue2

                    /* renamed from: ۦۖۨ, reason: contains not printable characters */
                    public final /* synthetic */ ShortcutMenuStripSettingsActivity.ShortcutAdapter f14631;

                    {
                        this.f14631 = this;
                    }

                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        int i7 = i6;
                        ShortcutMenuStripSettingsActivity.ShortcutAdapter shortcutAdapter = this.f14631;
                        if (i7 != 0) {
                            shortcutAdapter.lambda$getHeaderView$2(compoundButton, z);
                        } else {
                            shortcutAdapter.lambda$getHeaderView$0(compoundButton, z);
                        }
                    }
                });
                eSwitch2.setOnCheckedChangeListener(new vf1(this, editText, editText2, 2));
                eSwitch3.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: i.ue2

                    /* renamed from: ۦۖۨ, reason: contains not printable characters */
                    public final /* synthetic */ ShortcutMenuStripSettingsActivity.ShortcutAdapter f14631;

                    {
                        this.f14631 = this;
                    }

                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        int i7 = i4;
                        ShortcutMenuStripSettingsActivity.ShortcutAdapter shortcutAdapter = this.f14631;
                        if (i7 != 0) {
                            shortcutAdapter.lambda$getHeaderView$2(compoundButton, z);
                        } else {
                            shortcutAdapter.lambda$getHeaderView$0(compoundButton, z);
                        }
                    }
                });
                editText.addTextChangedListener(new TextWatcher() { // from class: acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity.ShortcutAdapter.1
                    public AnonymousClass1() {
                    }

                    @Override // android.text.TextWatcher
                    public void afterTextChanged(Editable editable) {
                        ShortcutMenuStripSettingsActivity.this.dirty = true;
                        ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.setThickness(d43.m4499(0, editable.toString().trim()));
                    }

                    @Override // android.text.TextWatcher
                    public void beforeTextChanged(CharSequence charSequence, int i22, int i32, int i42) {
                    }

                    @Override // android.text.TextWatcher
                    public void onTextChanged(CharSequence charSequence, int i22, int i32, int i42) {
                    }
                });
                editText2.addTextChangedListener(new TextWatcher() { // from class: acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity.ShortcutAdapter.2
                    public AnonymousClass2() {
                    }

                    @Override // android.text.TextWatcher
                    public void afterTextChanged(Editable editable) {
                        ShortcutMenuStripSettingsActivity.this.dirty = true;
                        ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.setMinItemHeightOrWidth(d43.m4499(0, editable.toString().trim()));
                    }

                    @Override // android.text.TextWatcher
                    public void beforeTextChanged(CharSequence charSequence, int i22, int i32, int i42) {
                    }

                    @Override // android.text.TextWatcher
                    public void onTextChanged(CharSequence charSequence, int i22, int i32, int i42) {
                    }
                });
                final int i7 = 0;
                materialBetterSpinner.setOnItemClickListener(new ve2(this, textView, textView2, i7));
                materialBetterSpinner2.setOnItemClickListener(new mx0(this, i3));
                this.headerView.findViewById(R.id.background_color_select).setOnClickListener(new View.OnClickListener(this) { // from class: i.we2

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ ShortcutMenuStripSettingsActivity.ShortcutAdapter f15739;

                    {
                        this.f15739 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i8 = i7;
                        ETextView eTextView5 = eTextView2;
                        ShortcutMenuStripSettingsActivity.ShortcutAdapter shortcutAdapter = this.f15739;
                        if (i8 == 0) {
                            shortcutAdapter.lambda$getHeaderView$5(eTextView5, view);
                        } else if (i8 != 1) {
                            shortcutAdapter.lambda$getHeaderView$7(eTextView5, view);
                        } else {
                            shortcutAdapter.lambda$getHeaderView$6(eTextView5, view);
                        }
                    }
                });
                final int i8 = 1;
                this.headerView.findViewById(R.id.icon_color_select).setOnClickListener(new View.OnClickListener(this) { // from class: i.we2

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ ShortcutMenuStripSettingsActivity.ShortcutAdapter f15739;

                    {
                        this.f15739 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i82 = i8;
                        ETextView eTextView5 = eTextView3;
                        ShortcutMenuStripSettingsActivity.ShortcutAdapter shortcutAdapter = this.f15739;
                        if (i82 == 0) {
                            shortcutAdapter.lambda$getHeaderView$5(eTextView5, view);
                        } else if (i82 != 1) {
                            shortcutAdapter.lambda$getHeaderView$7(eTextView5, view);
                        } else {
                            shortcutAdapter.lambda$getHeaderView$6(eTextView5, view);
                        }
                    }
                });
                this.headerView.findViewById(R.id.text_color_select).setOnClickListener(new View.OnClickListener(this) { // from class: i.we2

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ ShortcutMenuStripSettingsActivity.ShortcutAdapter f15739;

                    {
                        this.f15739 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i82 = i3;
                        ETextView eTextView5 = eTextView;
                        ShortcutMenuStripSettingsActivity.ShortcutAdapter shortcutAdapter = this.f15739;
                        if (i82 == 0) {
                            shortcutAdapter.lambda$getHeaderView$5(eTextView5, view);
                        } else if (i82 != 1) {
                            shortcutAdapter.lambda$getHeaderView$7(eTextView5, view);
                        } else {
                            shortcutAdapter.lambda$getHeaderView$6(eTextView5, view);
                        }
                    }
                });
            }
            return this.headerView;
        }

        @Override // i.et0
        public MenuStripInfo getItemInstance() {
            return new MenuStripInfo();
        }

        @Override // acr.browser.lightning.view.ItemTouchHelperAdapter
        public boolean isItemViewSwipeEnabled() {
            return false;
        }

        @Override // acr.browser.lightning.view.ItemTouchHelperAdapter
        public boolean isLongPressDragEnabled() {
            return true;
        }

        @Override // acr.browser.lightning.view.ItemTouchHelperAdapter
        public boolean isMovable(int i2) {
            return (i2 == 0 || i2 == getValues().size() + 1) ? false : true;
        }

        @Override // i.et0
        public void onBindViewHolder(et0 et0Var, gt0 gt0Var, int i2) {
            if (gt0Var instanceof ViewHolder) {
                MenuStripInfo menuStripInfo = (MenuStripInfo) et0Var.getItem(i2);
                ViewHolder viewHolder = (ViewHolder) gt0Var;
                Context context = viewHolder.icon.getContext();
                Bitmap iconBitmap = menuStripInfo.getIconBitmap();
                Integer num = this.customIconColor;
                if (iconBitmap != null) {
                    if (num != null) {
                        viewHolder.icon.clearColorFilter();
                    }
                    viewHolder.icon.setImageBitmap(menuStripInfo.getIconBitmap());
                } else {
                    if (num != null) {
                        viewHolder.icon.setColorFilter(num.intValue());
                    }
                    viewHolder.icon.setImageResource(ShortcutMenuStripSettingsActivity.this.isDarkTheme() ? menuStripInfo.getIconResDark() : menuStripInfo.getIconResLight());
                }
                viewHolder.name.setText(menuStripInfo.getName(context));
                if (menuStripInfo.getActionId() != 73) {
                    viewHolder.label.setTextWithVisibility(menuStripInfo.getLabel());
                } else {
                    viewHolder.label.setTextWithVisibility(TextUtils.isEmpty(menuStripInfo.getLabel()) ? menuStripInfo.getData() : TextUtils.concat(menuStripInfo.getLabel(), " - ", menuStripInfo.getData()));
                }
            }
        }

        @Override // i.et0
        public gt0 onCreateViewHolder(final et0 et0Var, ViewGroup viewGroup, int i2) {
            final int i3 = 0;
            final ViewHolder viewHolder = new ViewHolder(zw1.m10442(viewGroup, R.layout.row_shortcut_menu_strip_item, viewGroup, false));
            viewHolder.action_edit.setOnClickListener(new View.OnClickListener(this) { // from class: i.ye2

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ ShortcutMenuStripSettingsActivity.ShortcutAdapter f16739;

                {
                    this.f16739 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = i3;
                    et0 et0Var2 = et0Var;
                    ShortcutMenuStripSettingsActivity.ViewHolder viewHolder2 = viewHolder;
                    ShortcutMenuStripSettingsActivity.ShortcutAdapter shortcutAdapter = this.f16739;
                    if (i4 != 0) {
                        shortcutAdapter.lambda$onCreateViewHolder$12(viewHolder2, et0Var2, view);
                    } else {
                        shortcutAdapter.lambda$onCreateViewHolder$10(viewHolder2, et0Var2, view);
                    }
                }
            });
            final int i4 = 1;
            viewHolder.action_reset.setOnClickListener(new View.OnClickListener(this) { // from class: i.ye2

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ ShortcutMenuStripSettingsActivity.ShortcutAdapter f16739;

                {
                    this.f16739 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i42 = i4;
                    et0 et0Var2 = et0Var;
                    ShortcutMenuStripSettingsActivity.ViewHolder viewHolder2 = viewHolder;
                    ShortcutMenuStripSettingsActivity.ShortcutAdapter shortcutAdapter = this.f16739;
                    if (i42 != 0) {
                        shortcutAdapter.lambda$onCreateViewHolder$12(viewHolder2, et0Var2, view);
                    } else {
                        shortcutAdapter.lambda$onCreateViewHolder$10(viewHolder2, et0Var2, view);
                    }
                }
            });
            return viewHolder;
        }

        @Override // acr.browser.lightning.view.ItemTouchHelperAdapter
        public void onItemDismiss(int i2) {
        }

        @Override // acr.browser.lightning.view.ItemTouchHelperAdapter
        public void onItemIdle() {
        }

        @Override // acr.browser.lightning.view.ItemTouchHelperAdapter
        public boolean onItemMove(int i2, int i3) {
            ShortcutMenuStripSettingsActivity.this.dirty = true;
            Collections.swap(getValues(), i2 - 1, i3 - 1);
            notifyItemMoved(i2, i3);
            return true;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class ViewHolder extends gt0 {
        public ImageView action_edit;
        public ImageView action_reset;
        public ImageView icon;
        public ETextView label;
        public ETextView name;

        public ViewHolder(View view) {
            super(view);
            this.icon = (ImageView) view.findViewById(R.id.icon);
            this.name = (ETextView) view.findViewById(R.id.name);
            this.label = (ETextView) view.findViewById(R.id.label);
            this.action_edit = (ImageView) view.findViewById(R.id.action_edit);
            this.action_reset = (ImageView) view.findViewById(R.id.action_reset);
        }
    }

    public void init(ShortcutMenuStrip shortcutMenuStrip) {
        this.mShortcutMenuStrip = shortcutMenuStrip;
        HeaderFooterRecyclerView headerFooterRecyclerView = (HeaderFooterRecyclerView) findViewById(R.id.list);
        this.mAdapter = new ShortcutAdapter(this.mShortcutMenuStrip.getMenuItems());
        headerFooterRecyclerView.setItemAnimator(null);
        headerFooterRecyclerView.setLayoutManager(new LinearLayoutManager());
        headerFooterRecyclerView.setAdapter(this.mAdapter.getAdapter());
        new q31(new SimpleItemTouchHelperCallback(this.mAdapter)).m8345(headerFooterRecyclerView);
        View findViewById = findViewById(R.id.fab);
        findViewById.setOnClickListener(new re2(this, 1));
        findViewById.setVisibility(0);
    }

    public void lambda$init$1(View view) {
        EditText editText;
        String string;
        try {
            if (this.mShortcutMenuStrip.isEnabled() && this.mAdapter.getItemCount() == 0) {
                string = getString(R.string.add_menu_item);
            } else {
                int integer = getResources().getInteger(this.mShortcutMenuStrip.isEnableLabel() ? R.integer.menustrip_label_min_width : R.integer.menustrip_no_label_min_width);
                if (this.mShortcutMenuStrip.getThickness() <= 0 || this.mShortcutMenuStrip.getThickness() >= integer) {
                    editText = null;
                } else {
                    editText = (EditText) this.mAdapter.findViewById(R.id.thickness);
                    editText.setError(getString(R.string.value_cant_be_less_than_x, Integer.valueOf(integer)));
                }
                if (this.mShortcutMenuStrip.getMinItemHeightOrWidth() > 0 && this.mShortcutMenuStrip.getMinItemHeightOrWidth() < integer) {
                    EditText editText2 = (EditText) this.mAdapter.findViewById(R.id.item_width_or_height);
                    editText2.setError(getString(R.string.value_cant_be_less_than_x, Integer.valueOf(integer)));
                    if (editText == null) {
                        editText = editText2;
                    }
                }
                if (editText == null) {
                    new bb1(this) { // from class: acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity.2
                        public AnonymousClass2(c01 this) {
                            super(this);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r0v12, types: [acr.browser.lightning.utils.ShortcutMenuStrip] */
                        /* JADX WARN: Type inference failed for: r2v0, types: [android.content.Context] */
                        /* JADX WARN: Type inference failed for: r3v0, types: [android.content.Context] */
                        @Override // i.xg0
                        public Void doInBackground() {
                            Activity activity2 = ShortcutMenuStripSettingsActivity.this.getActivity2();
                            ?? r2 = d43.f4112;
                            if (activity2 == null) {
                                activity2 = r2;
                            }
                            String absolutePath = new File(activity2.getFilesDir(), "icons").getAbsolutePath();
                            Activity activity22 = ShortcutMenuStripSettingsActivity.this.getActivity2();
                            ?? r3 = d43.f4112;
                            if (activity22 == null) {
                                activity22 = r3;
                            }
                            String absolutePath2 = new File(activity22.getFilesDir(), "icons/.tmp").getAbsolutePath();
                            Iterator<Object> it = ShortcutMenuStripSettingsActivity.this.mAdapter.getValues().iterator();
                            while (it.hasNext()) {
                                ShortcutMenuStripSettingsActivity.saveShortcutIcon((MenuStripInfo) it.next(), new File(absolutePath), new File(absolutePath2));
                            }
                            ox0 m4567 = d43.m4567(ShortcutMenuStripSettingsActivity.this.getApplicationContext());
                            p7 m8078 = p7.m8078();
                            String m10100 = ((y92) m8078.f11545).m10100(ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip);
                            m4567.f11353 = m10100;
                            if (TextUtils.isEmpty(m10100)) {
                                d43.m4566(d43.f4112).m7609("sc_menu_strip");
                            } else {
                                d43.m4566(d43.f4112).m7590("sc_menu_strip", m10100);
                            }
                            mz.m7342(ShortcutMenuStripSettingsActivity.this.getApplicationContext()).m7445(ShortcutMenuStripSettingsActivity.this.mAdapter.getValues());
                            ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.replace(ShortcutMenuStripSettingsActivity.this.mAdapter.getValues());
                            return null;
                        }

                        @Override // i.bb1
                        public void onSuccess2(Void r3) {
                            Utils.setShortcutMenuStrip(ShortcutMenuStripSettingsActivity.this.mShortcutMenuStrip.setRefresh(null, true));
                            ShortcutMenuStripSettingsActivity.this.finish();
                        }
                    }.execute();
                    return;
                } else {
                    d43.m4486(editText);
                    string = getString(R.string.fix_all_errors);
                }
            }
            he0.m5796(view, string, 5000).show();
        } catch (Throwable th) {
            d43.m4315(this, th.getMessage(), 1);
        }
    }

    public /* synthetic */ void lambda$onBackPressed$3(mi1 mi1Var, m30 m30Var) {
        super.onBackPressed();
    }

    public /* synthetic */ boolean lambda$onBackPressed$4(DialogInterface dialogInterface) {
        super.onBackPressed();
        dialogInterface.dismiss();
        return true;
    }

    public /* synthetic */ void lambda$onCreate$0(View view) {
        try {
            onBackPressed();
        } catch (Exception unused) {
        }
    }

    public /* synthetic */ void lambda$onDestroy$2() {
        try {
            d43.m4408(new lx0(getFilesDir(), "icons/.tmp"));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void saveShortcutIcon(MenuStripInfo menuStripInfo, File file, File file2) {
        boolean z;
        String iconKey = menuStripInfo.getIconKey();
        File file3 = new File(file, vs1.m9737(iconKey, ".png"));
        Bitmap iconBitmap = menuStripInfo.getIconBitmap();
        if (iconBitmap == null) {
            d43.m4409(file3);
            String legacyIconKey = menuStripInfo.getLegacyIconKey();
            if (iconKey.equals(legacyIconKey)) {
                return;
            }
            d43.m4409(new File(file, vs1.m9737(legacyIconKey, ".png")));
            return;
        }
        File file4 = new File(file2, vs1.m9737(iconKey, ".png"));
        if (!file4.exists() && !file3.exists()) {
            if (!file2.isDirectory() && !file2.mkdirs()) {
                vk0.m9708("Unable to create shortcut icon directory");
                return;
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file4);
                try {
                    if (!iconBitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream)) {
                        throw new IOException("Unable to encode shortcut icon");
                    }
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th) {
                        th = th;
                        z = true;
                        if (!z) {
                            d43.m4409(file4);
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                th = th4;
                z = false;
            }
        }
        if (file4.exists()) {
            d43.m4375(file4, file3);
            d43.m4409(file4);
        }
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.tt, android.app.Activity
    public void onBackPressed() {
        if (this.dirty) {
            new ei1(this).title(R.string.confirm).canceledOnTouchOutside(false).content(R.string.q_exit_without_saving_data).positiveText(R.string.action_yes).negativeText(R.string.action_no).onPositive(new se2(this)).setBackPressedListener(new se2(this)).show();
        } else {
            super.onBackPressed();
        }
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BrowserApp.getAppComponent().inject(this);
        setContentView(R.layout.activity_shortcut_menu_strip);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        toolbar.setTitle(getString(R.string.shortcut_menu_strip));
        try {
            setSupportActionBar(toolbar);
        } catch (Exception unused) {
        }
        toolbar.setNavigationIcon(R.drawable.ic_action_back_arrow);
        toolbar.setNavigationOnClickListener(new re2(this, 0));
        this.horizontalGravity = new String[]{getString(R.string.left), getString(R.string.right), getString(R.string.center), getString(R.string.fill), getString(R.string.fit)};
        this.verticalGravity = new String[]{getString(R.string.top), getString(R.string.bottom), getString(R.string.center), getString(R.string.fill), getString(R.string.fit)};
        new bb1(this, true) { // from class: acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity.1
            public AnonymousClass1(c01 this, boolean z) {
                super(this, z);
            }

            @Override // i.xg0
            public ShortcutMenuStrip doInBackground() {
                ShortcutMenuStrip newInstance = ShortcutMenuStrip.newInstance(d43.m4566(ShortcutMenuStripSettingsActivity.this.getApplicationContext()).m7603("sc_menu_strip", ""));
                newInstance.loadMenuItems(ShortcutMenuStripSettingsActivity.this.getApplicationContext(), ShortcutMenuStripSettingsActivity.this.mBookmarkManager);
                newInstance.addMenuStripSettingIfEmpty();
                return newInstance;
            }

            @Override // i.bb1
            public void onSuccess2(ShortcutMenuStrip shortcutMenuStrip) {
                ShortcutMenuStripSettingsActivity.this.init(shortcutMenuStrip);
            }
        }.execute();
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.v7, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        p7.m8078().m8122(new ym0(this, 23));
        super.onDestroy();
    }
}
