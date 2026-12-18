package acr.browser.lightning.dialog;

import acr.browser.lightning.dialog.AdblockerHelper;
import acr.browser.lightning.utils.AdBlock;
import acr.browser.lightning.utils.ManualAdBlockRefreshEvent;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.TextView;
import com.turbr00t.idm.R;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import i.a52;
import i.ai;
import i.bb1;
import i.bk0;
import i.c01;
import i.cp1;
import i.cy;
import i.d43;
import i.e;
import i.ei1;
import i.g4;
import i.ge0;
import i.he0;
import i.m30;
import i.mi1;
import i.mw;
import i.rh1;
import i.rz0;
import i.z0;
import i.zj0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class AdblockerHelper {

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.AdblockerHelper$1 */
    /* loaded from: classes.dex */
    public class AnonymousClass1 extends bb1 {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ AdBlock val$adBlock;
        final /* synthetic */ boolean val$disableWhitelistingFilter;
        final /* synthetic */ String val$filterDef;
        final /* synthetic */ int val$filterIdDef;
        final /* synthetic */ ge0 val$onSuccess;
        final /* synthetic */ ai val$value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(c01 c01Var, Activity activity, int i2, String str, ai aiVar, boolean z, AdBlock adBlock, ge0 ge0Var) {
            super(c01Var);
            r2 = activity;
            r3 = i2;
            r4 = str;
            r5 = aiVar;
            r6 = z;
            r7 = adBlock;
            r8 = ge0Var;
        }

        @Override // i.xg0
        public Void doInBackground() {
            cp1 cp1Var;
            zj0 m8972 = rz0.m8972(r2);
            if (m8972 != null) {
                int i2 = r3;
                String str = r4;
                ai aiVar = r5;
                if (aiVar != null) {
                    aiVar.m3486(r2);
                    ai aiVar2 = r5;
                    if (aiVar2.f2732 == bk0.HOSTS) {
                        i2 = d43.m4432(aiVar2.f2731.f2532);
                        str = r5.f2731.f2532;
                        if (r6) {
                            r7.removeDomainFromManualEngineHosts(r2, m8972, i2, str);
                        }
                    } else {
                        if (r6) {
                            i2 = aiVar2.f2737.m4042();
                            cp1Var = r5.f2737;
                        } else {
                            i2 = aiVar2.f2739.m4042();
                            cp1Var = r5.f2739;
                        }
                        str = cp1Var.f3814;
                    }
                }
                m8972.getWritableDatabase().execSQL("insert or ignore into bad_filters(_id, filter) values(?, ?)", new Object[]{Integer.valueOf(i2), str});
                r7.addBadFilterToManualEngine(i2);
            } else {
                mw.m7326("Unable to open database");
            }
            return null;
        }

        @Override // i.bb1
        public void onSuccess2(Void r1) {
            ge0 ge0Var = r8;
            if (ge0Var != null) {
                ge0Var.mo7149run();
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.AdblockerHelper$2 */
    /* loaded from: classes.dex */
    public class AnonymousClass2 extends bb1 {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ AdBlock val$adBlock;
        final /* synthetic */ mi1 val$dialog;
        final /* synthetic */ String val$filterText;
        final /* synthetic */ bk0 val$filterType;
        final /* synthetic */ List val$hosts;
        final /* synthetic */ ge0 val$onSuccess;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(c01 c01Var, Activity activity, String str, bk0 bk0Var, AdBlock adBlock, List list, mi1 mi1Var, ge0 ge0Var) {
            super(c01Var);
            r2 = activity;
            r3 = str;
            r4 = bk0Var;
            r5 = adBlock;
            r6 = list;
            r7 = mi1Var;
            r8 = ge0Var;
        }

        @Override // i.xg0
        public Void doInBackground() {
            String str;
            zj0 m8972 = rz0.m8972(r2);
            if (m8972 == null) {
                str = "Unable to open database";
            } else {
                if (m8972.m10375(r3)) {
                    throw new Exception(r2.getString(R.string.filter_exists));
                }
                bk0 bk0Var = r4;
                String str2 = r3;
                if (bk0Var != bk0.NETWORK) {
                    if (bk0Var == bk0.COSMETIC) {
                        if (cy.m4140(d43.m4671(r2), str2, true) != null) {
                            m8972.m10386(Collections.singletonList(r3), false);
                            rz0.m9086(r2.getApplicationContext(), new ManualAdBlockRefreshEvent());
                        }
                        str = "Invalid filter rule";
                    } else {
                        m8972.m10386(Collections.singletonList(str2), false);
                        Iterator it = r6.iterator();
                        while (it.hasNext()) {
                            r5.addDomainToManualEngineHosts((String) it.next());
                        }
                    }
                    return null;
                }
                cp1 m4034 = cp1.m4034(str2);
                if (m4034 != null) {
                    m8972.m10386(Collections.singletonList(r3), false);
                    AdBlock adBlock = r5;
                    m4034.f3814 = r3;
                    adBlock.addFilterToTempEngine(m4034);
                    return null;
                }
                str = "Invalid filter rule";
            }
            mw.m7326(str);
            return null;
        }

        @Override // i.bb1
        public void onSuccess2(Void r1) {
            r7.dismiss();
            ge0 ge0Var = r8;
            if (ge0Var != null) {
                ge0Var.mo7149run();
            }
        }
    }

    public static void disableMatchingFilter(c01 c01Var, AdBlock adBlock, int i2, String str, ge0 ge0Var) {
        disableMatchingFilter(c01Var, adBlock, null, false, i2, str, ge0Var);
    }

    private static void disableMatchingFilter(c01 c01Var, AdBlock adBlock, ai aiVar, boolean z, int i2, String str, ge0 ge0Var) {
        Activity activity2 = c01Var.getActivity2();
        try {
            new bb1(c01Var) { // from class: acr.browser.lightning.dialog.AdblockerHelper.1
                final /* synthetic */ Activity val$activity;
                final /* synthetic */ AdBlock val$adBlock;
                final /* synthetic */ boolean val$disableWhitelistingFilter;
                final /* synthetic */ String val$filterDef;
                final /* synthetic */ int val$filterIdDef;
                final /* synthetic */ ge0 val$onSuccess;
                final /* synthetic */ ai val$value;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(c01 c01Var2, Activity activity22, int i22, String str2, ai aiVar2, boolean z2, AdBlock adBlock2, ge0 ge0Var2) {
                    super(c01Var2);
                    r2 = activity22;
                    r3 = i22;
                    r4 = str2;
                    r5 = aiVar2;
                    r6 = z2;
                    r7 = adBlock2;
                    r8 = ge0Var2;
                }

                @Override // i.xg0
                public Void doInBackground() {
                    cp1 cp1Var;
                    zj0 m8972 = rz0.m8972(r2);
                    if (m8972 != null) {
                        int i22 = r3;
                        String str2 = r4;
                        ai aiVar2 = r5;
                        if (aiVar2 != null) {
                            aiVar2.m3486(r2);
                            ai aiVar22 = r5;
                            if (aiVar22.f2732 == bk0.HOSTS) {
                                i22 = d43.m4432(aiVar22.f2731.f2532);
                                str2 = r5.f2731.f2532;
                                if (r6) {
                                    r7.removeDomainFromManualEngineHosts(r2, m8972, i22, str2);
                                }
                            } else {
                                if (r6) {
                                    i22 = aiVar22.f2737.m4042();
                                    cp1Var = r5.f2737;
                                } else {
                                    i22 = aiVar22.f2739.m4042();
                                    cp1Var = r5.f2739;
                                }
                                str2 = cp1Var.f3814;
                            }
                        }
                        m8972.getWritableDatabase().execSQL("insert or ignore into bad_filters(_id, filter) values(?, ?)", new Object[]{Integer.valueOf(i22), str2});
                        r7.addBadFilterToManualEngine(i22);
                    } else {
                        mw.m7326("Unable to open database");
                    }
                    return null;
                }

                @Override // i.bb1
                public void onSuccess2(Void r1) {
                    ge0 ge0Var2 = r8;
                    if (ge0Var2 != null) {
                        ge0Var2.mo7149run();
                    }
                }
            }.execute();
        } catch (Throwable th) {
            d43.m4315(activity22, th.getMessage(), 1);
        }
    }

    public static void disableMatchingFilter(c01 c01Var, AdBlock adBlock, ai aiVar, boolean z, ge0 ge0Var) {
        disableMatchingFilter(c01Var, adBlock, aiVar, z, 0, null, ge0Var);
    }

    public static String getTrimmedText(TextView textView) {
        return textView != null ? textView.getText().toString().trim() : "";
    }

    public static /* synthetic */ void lambda$showFilterConfiguration$0(MaterialBetterSpinner materialBetterSpinner, EditText editText, String str, String str2, String str3, MaterialBetterSpinner materialBetterSpinner2, MaterialBetterSpinner materialBetterSpinner3, MaterialBetterSpinner materialBetterSpinner4, MaterialBetterSpinner materialBetterSpinner5, AdapterView adapterView, View view, int i2, long j) {
        EditText editText2;
        String str4;
        String str5;
        String str6;
        boolean z;
        materialBetterSpinner.setSelectedIndex(i2);
        if (materialBetterSpinner.getSelectedIndex() != 1) {
            editText2 = editText;
            str4 = str;
            str5 = str2;
            str6 = str3;
            z = true;
        } else {
            editText2 = editText;
            str4 = str;
            str5 = str2;
            str6 = str3;
            z = false;
        }
        updateFilter(editText2, str4, str5, str6, z, materialBetterSpinner2.getSelectedIndex() == 1, getTrimmedText(materialBetterSpinner3), getTrimmedText(materialBetterSpinner4), materialBetterSpinner5.getSelectedIndex() == 1);
    }

    public static /* synthetic */ void lambda$showFilterConfiguration$1(MaterialBetterSpinner materialBetterSpinner, EditText editText, String str, String str2, String str3, MaterialBetterSpinner materialBetterSpinner2, MaterialBetterSpinner materialBetterSpinner3, MaterialBetterSpinner materialBetterSpinner4, MaterialBetterSpinner materialBetterSpinner5, AdapterView adapterView, View view, int i2, long j) {
        MaterialBetterSpinner materialBetterSpinner6;
        EditText editText2;
        String str4;
        String str5;
        String str6;
        boolean z;
        materialBetterSpinner.setSelectedIndex(i2);
        if (materialBetterSpinner2.getSelectedIndex() != 1) {
            materialBetterSpinner6 = materialBetterSpinner;
            editText2 = editText;
            str4 = str;
            str5 = str2;
            str6 = str3;
            z = true;
        } else {
            materialBetterSpinner6 = materialBetterSpinner;
            editText2 = editText;
            str4 = str;
            str5 = str2;
            str6 = str3;
            z = false;
        }
        updateFilter(editText2, str4, str5, str6, z, materialBetterSpinner6.getSelectedIndex() == 1, getTrimmedText(materialBetterSpinner3), getTrimmedText(materialBetterSpinner4), materialBetterSpinner5.getSelectedIndex() == 1);
    }

    public static /* synthetic */ void lambda$showFilterConfiguration$2(MaterialBetterSpinner materialBetterSpinner, EditText editText, String str, String str2, String str3, MaterialBetterSpinner materialBetterSpinner2, MaterialBetterSpinner materialBetterSpinner3, MaterialBetterSpinner materialBetterSpinner4, MaterialBetterSpinner materialBetterSpinner5, AdapterView adapterView, View view, int i2, long j) {
        MaterialBetterSpinner materialBetterSpinner6;
        EditText editText2;
        String str4;
        String str5;
        String str6;
        boolean z;
        MaterialBetterSpinner materialBetterSpinner7;
        boolean z2;
        materialBetterSpinner.setSelectedIndex(i2);
        if (materialBetterSpinner2.getSelectedIndex() != 1) {
            materialBetterSpinner6 = materialBetterSpinner;
            editText2 = editText;
            str4 = str;
            str5 = str2;
            str6 = str3;
            z = true;
        } else {
            materialBetterSpinner6 = materialBetterSpinner;
            editText2 = editText;
            str4 = str;
            str5 = str2;
            str6 = str3;
            z = false;
        }
        if (materialBetterSpinner3.getSelectedIndex() == 1) {
            materialBetterSpinner7 = materialBetterSpinner6;
            z2 = true;
        } else {
            materialBetterSpinner7 = materialBetterSpinner6;
            z2 = false;
        }
        updateFilter(editText2, str4, str5, str6, z, z2, getTrimmedText(materialBetterSpinner7), getTrimmedText(materialBetterSpinner4), materialBetterSpinner5.getSelectedIndex() == 1);
    }

    public static /* synthetic */ void lambda$showFilterConfiguration$3(MaterialBetterSpinner materialBetterSpinner, EditText editText, String str, String str2, String str3, MaterialBetterSpinner materialBetterSpinner2, MaterialBetterSpinner materialBetterSpinner3, MaterialBetterSpinner materialBetterSpinner4, MaterialBetterSpinner materialBetterSpinner5, AdapterView adapterView, View view, int i2, long j) {
        MaterialBetterSpinner materialBetterSpinner6;
        EditText editText2;
        String str4;
        String str5;
        String str6;
        boolean z;
        MaterialBetterSpinner materialBetterSpinner7;
        boolean z2;
        String str7;
        String str8;
        boolean z3;
        materialBetterSpinner.setSelectedIndex(i2);
        if (materialBetterSpinner2.getSelectedIndex() != 1) {
            materialBetterSpinner6 = materialBetterSpinner;
            editText2 = editText;
            str4 = str;
            str5 = str2;
            str6 = str3;
            z = true;
        } else {
            materialBetterSpinner6 = materialBetterSpinner;
            editText2 = editText;
            str4 = str;
            str5 = str2;
            str6 = str3;
            z = false;
        }
        if (materialBetterSpinner3.getSelectedIndex() == 1) {
            materialBetterSpinner7 = materialBetterSpinner6;
            z2 = true;
        } else {
            materialBetterSpinner7 = materialBetterSpinner6;
            z2 = false;
        }
        String trimmedText = getTrimmedText(materialBetterSpinner4);
        String trimmedText2 = getTrimmedText(materialBetterSpinner7);
        if (materialBetterSpinner5.getSelectedIndex() == 1) {
            str7 = trimmedText2;
            str8 = trimmedText;
            z3 = true;
        } else {
            str7 = trimmedText2;
            str8 = trimmedText;
            z3 = false;
        }
        updateFilter(editText2, str4, str5, str6, z, z2, str8, str7, z3);
    }

    public static /* synthetic */ void lambda$showFilterConfiguration$4(MaterialBetterSpinner materialBetterSpinner, EditText editText, String str, String str2, String str3, MaterialBetterSpinner materialBetterSpinner2, MaterialBetterSpinner materialBetterSpinner3, MaterialBetterSpinner materialBetterSpinner4, MaterialBetterSpinner materialBetterSpinner5, AdapterView adapterView, View view, int i2, long j) {
        MaterialBetterSpinner materialBetterSpinner6;
        EditText editText2;
        String str4;
        String str5;
        String str6;
        boolean z;
        MaterialBetterSpinner materialBetterSpinner7;
        boolean z2;
        String str7;
        String str8;
        boolean z3;
        materialBetterSpinner.setSelectedIndex(i2);
        if (materialBetterSpinner2.getSelectedIndex() != 1) {
            materialBetterSpinner6 = materialBetterSpinner;
            editText2 = editText;
            str4 = str;
            str5 = str2;
            str6 = str3;
            z = true;
        } else {
            materialBetterSpinner6 = materialBetterSpinner;
            editText2 = editText;
            str4 = str;
            str5 = str2;
            str6 = str3;
            z = false;
        }
        if (materialBetterSpinner3.getSelectedIndex() == 1) {
            materialBetterSpinner7 = materialBetterSpinner6;
            z2 = true;
        } else {
            materialBetterSpinner7 = materialBetterSpinner6;
            z2 = false;
        }
        String trimmedText = getTrimmedText(materialBetterSpinner4);
        String trimmedText2 = getTrimmedText(materialBetterSpinner5);
        if (materialBetterSpinner7.getSelectedIndex() == 1) {
            str7 = trimmedText;
            str8 = trimmedText2;
            z3 = true;
        } else {
            str7 = trimmedText;
            str8 = trimmedText2;
            z3 = false;
        }
        updateFilter(editText2, str4, str5, str6, z, z2, str7, str8, z3);
    }

    public static void lambda$showFilterConfiguration$6(EditText editText, Activity activity, AdBlock adBlock, ge0 ge0Var, mi1 mi1Var, m30 m30Var) {
        mi1 mi1Var2;
        Throwable th;
        try {
            String trimmedText = getTrimmedText(editText);
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList = new ArrayList(4);
            bk0 m4999 = e.m4999(trimmedText, sb, arrayList);
            if (m4999 == bk0.NOT_SUPPORTED) {
                try {
                    editText.setError(activity.getString(R.string.err_provide_valid_filter));
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    mi1Var2 = mi1Var;
                    he0.m5796(mi1Var2.f9645, th.getMessage(), 5000).show();
                }
            }
            mi1Var2 = mi1Var;
            try {
                new bb1(mi1Var2) { // from class: acr.browser.lightning.dialog.AdblockerHelper.2
                    final /* synthetic */ Activity val$activity;
                    final /* synthetic */ AdBlock val$adBlock;
                    final /* synthetic */ mi1 val$dialog;
                    final /* synthetic */ String val$filterText;
                    final /* synthetic */ bk0 val$filterType;
                    final /* synthetic */ List val$hosts;
                    final /* synthetic */ ge0 val$onSuccess;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass2(c01 mi1Var22, Activity activity2, String trimmedText2, bk0 m49992, AdBlock adBlock2, List arrayList2, mi1 mi1Var3, ge0 ge0Var2) {
                        super(mi1Var22);
                        r2 = activity2;
                        r3 = trimmedText2;
                        r4 = m49992;
                        r5 = adBlock2;
                        r6 = arrayList2;
                        r7 = mi1Var3;
                        r8 = ge0Var2;
                    }

                    @Override // i.xg0
                    public Void doInBackground() {
                        String str;
                        zj0 m8972 = rz0.m8972(r2);
                        if (m8972 == null) {
                            str = "Unable to open database";
                        } else {
                            if (m8972.m10375(r3)) {
                                throw new Exception(r2.getString(R.string.filter_exists));
                            }
                            bk0 bk0Var = r4;
                            String str2 = r3;
                            if (bk0Var != bk0.NETWORK) {
                                if (bk0Var == bk0.COSMETIC) {
                                    if (cy.m4140(d43.m4671(r2), str2, true) != null) {
                                        m8972.m10386(Collections.singletonList(r3), false);
                                        rz0.m9086(r2.getApplicationContext(), new ManualAdBlockRefreshEvent());
                                    }
                                    str = "Invalid filter rule";
                                } else {
                                    m8972.m10386(Collections.singletonList(str2), false);
                                    Iterator it = r6.iterator();
                                    while (it.hasNext()) {
                                        r5.addDomainToManualEngineHosts((String) it.next());
                                    }
                                }
                                return null;
                            }
                            cp1 m4034 = cp1.m4034(str2);
                            if (m4034 != null) {
                                m8972.m10386(Collections.singletonList(r3), false);
                                AdBlock adBlock2 = r5;
                                m4034.f3814 = r3;
                                adBlock2.addFilterToTempEngine(m4034);
                                return null;
                            }
                            str = "Invalid filter rule";
                        }
                        mw.m7326(str);
                        return null;
                    }

                    @Override // i.bb1
                    public void onSuccess2(Void r1) {
                        r7.dismiss();
                        ge0 ge0Var2 = r8;
                        if (ge0Var2 != null) {
                            ge0Var2.mo7149run();
                        }
                    }
                }.execute();
            } catch (Throwable th3) {
                th = th3;
                th = th;
                he0.m5796(mi1Var22.f9645, th.getMessage(), 5000).show();
            }
        } catch (Throwable th4) {
            th = th4;
            mi1Var22 = mi1Var3;
        }
    }

    public static void showFilterConfiguration(Activity activity, AdBlock adBlock, ai aiVar, boolean z, ge0 ge0Var) {
        String m3336 = aiVar.f2731.m3336();
        String m3335 = aiVar.f2731.m3335(activity);
        a52 a52Var = aiVar.f2731;
        showFilterConfiguration(activity, adBlock, m3336, m3335, a52Var.f2529, a52Var.f2536, z, ge0Var);
    }

    public static void showFilterConfiguration(Activity activity, AdBlock adBlock, final String str, String str2, String str3, String str4, boolean z, ge0 ge0Var) {
        View view;
        MaterialBetterSpinner materialBetterSpinner;
        String m4519;
        Integer m7854 = d43.m4567(activity).m7854(null);
        View inflate = activity.getLayoutInflater().inflate(R.layout.dialog_create_filter, (ViewGroup) null);
        final MaterialBetterSpinner materialBetterSpinner2 = (MaterialBetterSpinner) inflate.findViewById(R.id.action);
        final MaterialBetterSpinner materialBetterSpinner3 = (MaterialBetterSpinner) inflate.findViewById(R.id.type);
        final MaterialBetterSpinner materialBetterSpinner4 = (MaterialBetterSpinner) inflate.findViewById(R.id.url);
        final MaterialBetterSpinner materialBetterSpinner5 = (MaterialBetterSpinner) inflate.findViewById(R.id.origin);
        MaterialBetterSpinner materialBetterSpinner6 = (MaterialBetterSpinner) inflate.findViewById(R.id.except);
        final EditText editText = (EditText) inflate.findViewById(R.id.filter);
        final String string = activity.getString(R.string.filter_label_anywhere);
        final String string2 = activity.getString(R.string.all_urls);
        rh1 rh1Var = new rh1(activity, m7854, new String[]{activity.getString(R.string.action_block), activity.getString(R.string.action_allow)});
        rh1 rh1Var2 = new rh1(activity, m7854, new String[]{str2, activity.getString(R.string.filter_label_any_type)});
        Pattern pattern = e.f4761;
        ArrayList arrayList = new ArrayList();
        try {
            if (e.f4761.matcher(str4).find()) {
                m4519 = d43.m4519(str4, "/");
                view = inflate;
                materialBetterSpinner = materialBetterSpinner6;
            } else {
                view = inflate;
                materialBetterSpinner = materialBetterSpinner6;
                try {
                    m4519 = d43.m4519(str4.replaceFirst("^(?i)(http://|https://)?", "").replaceAll("//+", "/"), "/");
                } catch (Throwable unused) {
                }
            }
            arrayList.add(m4519);
            int indexOf = m4519.indexOf(63);
            if (indexOf != -1) {
                m4519 = m4519.substring(0, indexOf);
                arrayList.add(m4519);
            }
            int lastIndexOf = m4519.lastIndexOf(47);
            while (lastIndexOf != -1) {
                m4519 = m4519.substring(0, lastIndexOf);
                if (TextUtils.isEmpty(m4519)) {
                    break;
                }
                lastIndexOf = m4519.lastIndexOf(47);
                if (lastIndexOf != -1) {
                    arrayList.add(m4519 + "/");
                } else {
                    arrayList.add(m4519);
                }
            }
            while (true) {
                int indexOf2 = m4519.indexOf(46);
                if (indexOf2 == -1) {
                    break;
                }
                m4519 = m4519.substring(indexOf2 + 1);
                if (!d43.m4343(m4519)) {
                    break;
                } else {
                    arrayList.add(m4519);
                }
            }
        } catch (Throwable unused2) {
            view = inflate;
            materialBetterSpinner = materialBetterSpinner6;
        }
        arrayList.add(string2);
        rh1 rh1Var3 = new rh1(activity, m7854, (String[]) arrayList.toArray(new String[0]));
        ArrayList arrayList2 = new ArrayList();
        try {
            String host = Uri.parse(str3).getHost();
            arrayList2.add(host);
            int indexOf3 = host.indexOf(46);
            while (indexOf3 != -1) {
                host = host.substring(indexOf3 + 1);
                if (!d43.m4343(host)) {
                    break;
                }
                arrayList2.add(host);
                indexOf3 = host.indexOf(46);
            }
        } catch (Throwable unused3) {
        }
        arrayList2.add(string);
        rh1 rh1Var4 = new rh1(activity, m7854, (String[]) arrayList2.toArray(new String[0]));
        rh1 rh1Var5 = new rh1(activity, m7854, new String[]{activity.getString(R.string.filter_label_except_when), activity.getString(R.string.filter_label_except_if)});
        materialBetterSpinner2.setAdapter(rh1Var);
        materialBetterSpinner3.setAdapter(rh1Var2);
        materialBetterSpinner4.setAdapter(rh1Var3);
        materialBetterSpinner5.setAdapter(rh1Var4);
        final MaterialBetterSpinner materialBetterSpinner7 = materialBetterSpinner;
        materialBetterSpinner7.setAdapter(rh1Var5);
        materialBetterSpinner2.setSelectedIndexAndText(z ? 1 : 0);
        materialBetterSpinner3.setSelectedIndexAndText(0);
        materialBetterSpinner4.setSelectedIndexAndText(0);
        materialBetterSpinner5.setSelectedIndexAndText(0);
        materialBetterSpinner7.setSelectedIndexAndText(0);
        final int i2 = 0;
        materialBetterSpinner2.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: i.f4
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view2, int i3, long j) {
                int i4 = i2;
                if (i4 == 0) {
                    AdblockerHelper.lambda$showFilterConfiguration$0(materialBetterSpinner2, editText, string2, string, str, materialBetterSpinner3, materialBetterSpinner4, materialBetterSpinner5, materialBetterSpinner7, adapterView, view2, i3, j);
                    return;
                }
                MaterialBetterSpinner materialBetterSpinner8 = materialBetterSpinner5;
                MaterialBetterSpinner materialBetterSpinner9 = materialBetterSpinner7;
                if (i4 == 1) {
                    AdblockerHelper.lambda$showFilterConfiguration$1(materialBetterSpinner2, editText, string2, string, str, materialBetterSpinner3, materialBetterSpinner4, materialBetterSpinner8, materialBetterSpinner9, adapterView, view2, i3, j);
                    return;
                }
                MaterialBetterSpinner materialBetterSpinner10 = materialBetterSpinner2;
                if (i4 == 2) {
                    AdblockerHelper.lambda$showFilterConfiguration$2(materialBetterSpinner10, editText, string2, string, str, materialBetterSpinner3, materialBetterSpinner4, materialBetterSpinner8, materialBetterSpinner9, adapterView, view2, i3, j);
                    return;
                }
                EditText editText2 = editText;
                if (i4 != 3) {
                    AdblockerHelper.lambda$showFilterConfiguration$4(materialBetterSpinner10, editText2, string2, string, str, materialBetterSpinner3, materialBetterSpinner4, materialBetterSpinner8, materialBetterSpinner9, adapterView, view2, i3, j);
                } else {
                    AdblockerHelper.lambda$showFilterConfiguration$3(materialBetterSpinner10, editText2, string2, string, str, materialBetterSpinner3, materialBetterSpinner4, materialBetterSpinner8, materialBetterSpinner9, adapterView, view2, i3, j);
                }
            }
        });
        final int i3 = 1;
        materialBetterSpinner3.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: i.f4
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view2, int i32, long j) {
                int i4 = i3;
                if (i4 == 0) {
                    AdblockerHelper.lambda$showFilterConfiguration$0(materialBetterSpinner3, editText, string2, string, str, materialBetterSpinner2, materialBetterSpinner4, materialBetterSpinner5, materialBetterSpinner7, adapterView, view2, i32, j);
                    return;
                }
                MaterialBetterSpinner materialBetterSpinner8 = materialBetterSpinner5;
                MaterialBetterSpinner materialBetterSpinner9 = materialBetterSpinner7;
                if (i4 == 1) {
                    AdblockerHelper.lambda$showFilterConfiguration$1(materialBetterSpinner3, editText, string2, string, str, materialBetterSpinner2, materialBetterSpinner4, materialBetterSpinner8, materialBetterSpinner9, adapterView, view2, i32, j);
                    return;
                }
                MaterialBetterSpinner materialBetterSpinner10 = materialBetterSpinner3;
                if (i4 == 2) {
                    AdblockerHelper.lambda$showFilterConfiguration$2(materialBetterSpinner10, editText, string2, string, str, materialBetterSpinner2, materialBetterSpinner4, materialBetterSpinner8, materialBetterSpinner9, adapterView, view2, i32, j);
                    return;
                }
                EditText editText2 = editText;
                if (i4 != 3) {
                    AdblockerHelper.lambda$showFilterConfiguration$4(materialBetterSpinner10, editText2, string2, string, str, materialBetterSpinner2, materialBetterSpinner4, materialBetterSpinner8, materialBetterSpinner9, adapterView, view2, i32, j);
                } else {
                    AdblockerHelper.lambda$showFilterConfiguration$3(materialBetterSpinner10, editText2, string2, string, str, materialBetterSpinner2, materialBetterSpinner4, materialBetterSpinner8, materialBetterSpinner9, adapterView, view2, i32, j);
                }
            }
        });
        final int i4 = 2;
        materialBetterSpinner4.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: i.f4
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view2, int i32, long j) {
                int i42 = i4;
                if (i42 == 0) {
                    AdblockerHelper.lambda$showFilterConfiguration$0(materialBetterSpinner4, editText, string2, string, str, materialBetterSpinner2, materialBetterSpinner3, materialBetterSpinner5, materialBetterSpinner7, adapterView, view2, i32, j);
                    return;
                }
                MaterialBetterSpinner materialBetterSpinner8 = materialBetterSpinner5;
                MaterialBetterSpinner materialBetterSpinner9 = materialBetterSpinner7;
                if (i42 == 1) {
                    AdblockerHelper.lambda$showFilterConfiguration$1(materialBetterSpinner4, editText, string2, string, str, materialBetterSpinner2, materialBetterSpinner3, materialBetterSpinner8, materialBetterSpinner9, adapterView, view2, i32, j);
                    return;
                }
                MaterialBetterSpinner materialBetterSpinner10 = materialBetterSpinner4;
                if (i42 == 2) {
                    AdblockerHelper.lambda$showFilterConfiguration$2(materialBetterSpinner10, editText, string2, string, str, materialBetterSpinner2, materialBetterSpinner3, materialBetterSpinner8, materialBetterSpinner9, adapterView, view2, i32, j);
                    return;
                }
                EditText editText2 = editText;
                if (i42 != 3) {
                    AdblockerHelper.lambda$showFilterConfiguration$4(materialBetterSpinner10, editText2, string2, string, str, materialBetterSpinner2, materialBetterSpinner3, materialBetterSpinner8, materialBetterSpinner9, adapterView, view2, i32, j);
                } else {
                    AdblockerHelper.lambda$showFilterConfiguration$3(materialBetterSpinner10, editText2, string2, string, str, materialBetterSpinner2, materialBetterSpinner3, materialBetterSpinner8, materialBetterSpinner9, adapterView, view2, i32, j);
                }
            }
        });
        final int i5 = 3;
        materialBetterSpinner5.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: i.f4
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view2, int i32, long j) {
                int i42 = i5;
                if (i42 == 0) {
                    AdblockerHelper.lambda$showFilterConfiguration$0(materialBetterSpinner5, editText, string2, string, str, materialBetterSpinner2, materialBetterSpinner3, materialBetterSpinner4, materialBetterSpinner7, adapterView, view2, i32, j);
                    return;
                }
                MaterialBetterSpinner materialBetterSpinner8 = materialBetterSpinner4;
                MaterialBetterSpinner materialBetterSpinner9 = materialBetterSpinner7;
                if (i42 == 1) {
                    AdblockerHelper.lambda$showFilterConfiguration$1(materialBetterSpinner5, editText, string2, string, str, materialBetterSpinner2, materialBetterSpinner3, materialBetterSpinner8, materialBetterSpinner9, adapterView, view2, i32, j);
                    return;
                }
                MaterialBetterSpinner materialBetterSpinner10 = materialBetterSpinner5;
                if (i42 == 2) {
                    AdblockerHelper.lambda$showFilterConfiguration$2(materialBetterSpinner10, editText, string2, string, str, materialBetterSpinner2, materialBetterSpinner3, materialBetterSpinner8, materialBetterSpinner9, adapterView, view2, i32, j);
                    return;
                }
                EditText editText2 = editText;
                if (i42 != 3) {
                    AdblockerHelper.lambda$showFilterConfiguration$4(materialBetterSpinner10, editText2, string2, string, str, materialBetterSpinner2, materialBetterSpinner3, materialBetterSpinner8, materialBetterSpinner9, adapterView, view2, i32, j);
                } else {
                    AdblockerHelper.lambda$showFilterConfiguration$3(materialBetterSpinner10, editText2, string2, string, str, materialBetterSpinner2, materialBetterSpinner3, materialBetterSpinner8, materialBetterSpinner9, adapterView, view2, i32, j);
                }
            }
        });
        final int i6 = 4;
        materialBetterSpinner7.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: i.f4
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view2, int i32, long j) {
                int i42 = i6;
                if (i42 == 0) {
                    AdblockerHelper.lambda$showFilterConfiguration$0(materialBetterSpinner7, editText, string2, string, str, materialBetterSpinner2, materialBetterSpinner3, materialBetterSpinner4, materialBetterSpinner5, adapterView, view2, i32, j);
                    return;
                }
                MaterialBetterSpinner materialBetterSpinner8 = materialBetterSpinner4;
                MaterialBetterSpinner materialBetterSpinner9 = materialBetterSpinner5;
                if (i42 == 1) {
                    AdblockerHelper.lambda$showFilterConfiguration$1(materialBetterSpinner7, editText, string2, string, str, materialBetterSpinner2, materialBetterSpinner3, materialBetterSpinner8, materialBetterSpinner9, adapterView, view2, i32, j);
                    return;
                }
                MaterialBetterSpinner materialBetterSpinner10 = materialBetterSpinner7;
                if (i42 == 2) {
                    AdblockerHelper.lambda$showFilterConfiguration$2(materialBetterSpinner10, editText, string2, string, str, materialBetterSpinner2, materialBetterSpinner3, materialBetterSpinner8, materialBetterSpinner9, adapterView, view2, i32, j);
                    return;
                }
                EditText editText2 = editText;
                if (i42 != 3) {
                    AdblockerHelper.lambda$showFilterConfiguration$4(materialBetterSpinner10, editText2, string2, string, str, materialBetterSpinner2, materialBetterSpinner3, materialBetterSpinner8, materialBetterSpinner9, adapterView, view2, i32, j);
                } else {
                    AdblockerHelper.lambda$showFilterConfiguration$3(materialBetterSpinner10, editText2, string2, string, str, materialBetterSpinner2, materialBetterSpinner3, materialBetterSpinner8, materialBetterSpinner9, adapterView, view2, i32, j);
                }
            }
        });
        updateFilter(editText, string2, string, str, materialBetterSpinner2.getSelectedIndex() != 1, materialBetterSpinner3.getSelectedIndex() == 1, getTrimmedText(materialBetterSpinner4), getTrimmedText(materialBetterSpinner5), materialBetterSpinner7.getSelectedIndex() == 1);
        new ei1(activity).title(R.string.create_filter).autoDismiss(false).canceledOnTouchOutside(false).customView(view, false).negativeText(R.string.action_cancel).positiveText(R.string.create).onNegative(new z0(19)).onPositive(new g4(editText, activity, adBlock, ge0Var, 0)).show();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void updateFilter(EditText editText, String str, String str2, String str3, boolean z, boolean z2, String str4, String str5, boolean z3) {
        String str6;
        boolean z4;
        StringBuilder sb = new StringBuilder();
        sb.append(z ? "||" : "@@||");
        if (!str.equals(str4)) {
            if (!str4.endsWith("/")) {
                boolean contains = str4.contains("/");
                sb.append(str4);
                if (!contains) {
                    str6 = "^";
                    sb.append(str6);
                }
                boolean z5 = true;
                if (z2) {
                    sb.append("$");
                    sb.append(str3);
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (!str2.equals(str5)) {
                    if (!z4) {
                        sb.append("$domain=");
                        sb.append(str5);
                        if (z3 && z) {
                            sb.append(!z5 ? ",important" : "$important");
                        }
                        editText.setText(sb);
                        editText.setSelection(editText.length());
                    }
                    sb.append(",domain=");
                    sb.append(str5);
                }
                z5 = z4;
                if (z3) {
                    sb.append(!z5 ? ",important" : "$important");
                }
                editText.setText(sb);
                editText.setSelection(editText.length());
            }
            sb.append(str4);
        }
        str6 = "*";
        sb.append(str6);
        boolean z52 = true;
        if (z2) {
        }
        if (!str2.equals(str5)) {
        }
        z52 = z4;
        if (z3) {
        }
        editText.setText(sb);
        editText.setSelection(editText.length());
    }
}
