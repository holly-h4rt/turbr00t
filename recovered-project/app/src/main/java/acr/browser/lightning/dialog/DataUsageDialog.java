package acr.browser.lightning.dialog;

import acr.browser.lightning.activity.MyAppCompatActivity;
import acr.browser.lightning.dialog.DataUsageDialog;
import acr.browser.lightning.view.DismissListener;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.SystemClock;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import com.aspsine.multithreaddownload.core.DataUsageInfo;
import com.rengwuxian.materialedittext.ESwitch;
import com.turbr00t.idm.R;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import i.d43;
import i.di1;
import i.ei1;
import i.gk;
import i.he0;
import i.kr0;
import i.li1;
import i.m30;
import i.mi1;
import i.mw;
import i.ox0;
import i.p7;
import i.r00;
import i.rh1;
import i.s00;
import i.s4;
import i.v00;
import i.xg0;
import i.y92;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class DataUsageDialog {
    private static final String EXTRA_DATA = "ext_data";
    private static final String EXTRA_ERROR = "ext_error";
    private static final String EXTRA_ERROR_CODE = "ext_error_code";
    private static final String EXTRA_PERMISSION_MESSAGE = "ext_msg";
    private static final String EXTRA_PERMISSION_NEGATIVE = "ext_neg";
    private static final String EXTRA_PERMISSION_POSITIVE = "ext_pos";
    private static final String EXTRA_PERMISSION_TITLE = "ext_title";
    private static final int PERMISSION_DENIED = 1;
    private final MyAppCompatActivity activity;

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.DataUsageDialog$1 */
    /* loaded from: classes.dex */
    public class AnonymousClass1 extends kr0 {
        final /* synthetic */ DataUsageInfo val$mobileDataUsageInfo;
        final /* synthetic */ TextView val$mobile_data_current_session_data_usage;
        final /* synthetic */ TextView val$mobile_data_current_session_end_time;
        final /* synthetic */ TextView val$mobile_data_current_session_start_time;

        /* compiled from: RBMods */
        /* renamed from: acr.browser.lightning.dialog.DataUsageDialog$1$1 */
        /* loaded from: classes.dex */
        public class C00101 extends BroadcastReceiver {
            final /* synthetic */ CountDownLatch val$countDownLatch;

            public C00101(CountDownLatch countDownLatch) {
                r2 = countDownLatch;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                try {
                    int resultCode = getResultCode();
                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                    if (resultCode == 0) {
                        r4.resetSession();
                        ox0 m4567 = d43.m4567(DataUsageDialog.this.activity);
                        DataUsageInfo dataUsageInfo = r4;
                        v00 v00Var = v00.f14938;
                        m4567.getClass();
                        ox0.m7832(dataUsageInfo, v00Var);
                    } else {
                        r4.resetSession();
                    }
                } catch (Exception unused) {
                } catch (Throwable th) {
                    r2.countDown();
                    throw th;
                }
                r2.countDown();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Activity activity, boolean z, DataUsageInfo dataUsageInfo, TextView textView, TextView textView2, TextView textView3) {
            super(activity, z, -1);
            r4 = dataUsageInfo;
            r5 = textView;
            r6 = textView2;
            r7 = textView3;
        }

        @Override // i.xg0
        public Void doInBackground() {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            DataUsageDialog.this.activity.sendOrderedBroadcast(new Intent("com.turbr00t.idm:ACTION_DATA_USAGE_LIMIT_RESET").putExtra("ext_mobile", true), null, new BroadcastReceiver() { // from class: acr.browser.lightning.dialog.DataUsageDialog.1.1
                final /* synthetic */ CountDownLatch val$countDownLatch;

                public C00101(CountDownLatch countDownLatch2) {
                    r2 = countDownLatch2;
                }

                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    try {
                        int resultCode = getResultCode();
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        if (resultCode == 0) {
                            r4.resetSession();
                            ox0 m4567 = d43.m4567(DataUsageDialog.this.activity);
                            DataUsageInfo dataUsageInfo = r4;
                            v00 v00Var = v00.f14938;
                            m4567.getClass();
                            ox0.m7832(dataUsageInfo, v00Var);
                        } else {
                            r4.resetSession();
                        }
                    } catch (Exception unused) {
                    } catch (Throwable th) {
                        r2.countDown();
                        throw th;
                    }
                    r2.countDown();
                }
            }, null, 0, null, null);
            countDownLatch2.await();
            SystemClock.sleep(500L);
            DataUsageInfo dataUsageInfo = r4;
            d43.m4567(DataUsageDialog.this.activity).getClass();
            dataUsageInfo.copySessionDetails(ox0.m7826());
            return null;
        }

        @Override // i.kr0, i.xg0
        public void onPostExecute(Void r4) {
            super.onPostExecute(r4);
            DataUsageDialog.this.setCurrentSessionDetails(r4, r5, r6, r7);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.DataUsageDialog$2 */
    /* loaded from: classes.dex */
    public class AnonymousClass2 extends kr0 {
        final /* synthetic */ DataUsageInfo val$wifiDataUsageInfo;
        final /* synthetic */ TextView val$wifi_data_current_session_data_usage;
        final /* synthetic */ TextView val$wifi_data_current_session_end_time;
        final /* synthetic */ TextView val$wifi_data_current_session_start_time;

        /* compiled from: RBMods */
        /* renamed from: acr.browser.lightning.dialog.DataUsageDialog$2$1 */
        /* loaded from: classes.dex */
        public class AnonymousClass1 extends BroadcastReceiver {
            final /* synthetic */ CountDownLatch val$countDownLatch;

            public AnonymousClass1(CountDownLatch countDownLatch) {
                r2 = countDownLatch;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                try {
                    int resultCode = getResultCode();
                    AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                    if (resultCode == 0) {
                        r4.resetSession();
                        ox0 m4567 = d43.m4567(DataUsageDialog.this.activity);
                        DataUsageInfo dataUsageInfo = r4;
                        v00 v00Var = v00.f14938;
                        m4567.getClass();
                        ox0.m7833(dataUsageInfo, v00Var);
                    } else {
                        r4.resetSession();
                    }
                } catch (Exception unused) {
                } catch (Throwable th) {
                    r2.countDown();
                    throw th;
                }
                r2.countDown();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Activity activity, boolean z, DataUsageInfo dataUsageInfo, TextView textView, TextView textView2, TextView textView3) {
            super(activity, z, -1);
            r4 = dataUsageInfo;
            r5 = textView;
            r6 = textView2;
            r7 = textView3;
        }

        @Override // i.xg0
        public Void doInBackground() {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            DataUsageDialog.this.activity.sendOrderedBroadcast(new Intent("com.turbr00t.idm:ACTION_DATA_USAGE_LIMIT_RESET").putExtra("ext_wifi", true), null, new BroadcastReceiver() { // from class: acr.browser.lightning.dialog.DataUsageDialog.2.1
                final /* synthetic */ CountDownLatch val$countDownLatch;

                public AnonymousClass1(CountDownLatch countDownLatch2) {
                    r2 = countDownLatch2;
                }

                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    try {
                        int resultCode = getResultCode();
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        if (resultCode == 0) {
                            r4.resetSession();
                            ox0 m4567 = d43.m4567(DataUsageDialog.this.activity);
                            DataUsageInfo dataUsageInfo = r4;
                            v00 v00Var = v00.f14938;
                            m4567.getClass();
                            ox0.m7833(dataUsageInfo, v00Var);
                        } else {
                            r4.resetSession();
                        }
                    } catch (Exception unused) {
                    } catch (Throwable th) {
                        r2.countDown();
                        throw th;
                    }
                    r2.countDown();
                }
            }, null, 0, null, null);
            countDownLatch2.await();
            SystemClock.sleep(500L);
            DataUsageInfo dataUsageInfo = r4;
            d43.m4567(DataUsageDialog.this.activity).getClass();
            dataUsageInfo.copySessionDetails(ox0.m7829());
            return null;
        }

        @Override // i.kr0, i.xg0
        public void onPostExecute(Void r4) {
            super.onPostExecute(r4);
            DataUsageDialog.this.setCurrentSessionDetails(r4, r5, r6, r7);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.DataUsageDialog$3 */
    /* loaded from: classes.dex */
    public class AnonymousClass3 extends kr0 {
        final /* synthetic */ DataUsageInfo val$wifiMobileDataUsageInfo;
        final /* synthetic */ TextView val$wifi_mobile_data_current_session_data_usage;
        final /* synthetic */ TextView val$wifi_mobile_data_current_session_end_time;
        final /* synthetic */ TextView val$wifi_mobile_data_current_session_start_time;

        /* compiled from: RBMods */
        /* renamed from: acr.browser.lightning.dialog.DataUsageDialog$3$1 */
        /* loaded from: classes.dex */
        public class AnonymousClass1 extends BroadcastReceiver {
            final /* synthetic */ CountDownLatch val$countDownLatch;

            public AnonymousClass1(CountDownLatch countDownLatch) {
                r2 = countDownLatch;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                try {
                    int resultCode = getResultCode();
                    AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                    if (resultCode == 0) {
                        r4.resetSession();
                        ox0 m4567 = d43.m4567(DataUsageDialog.this.activity);
                        DataUsageInfo dataUsageInfo = r4;
                        v00 v00Var = v00.f14938;
                        m4567.getClass();
                        ox0.m7834(dataUsageInfo, v00Var);
                    } else {
                        r4.resetSession();
                    }
                } catch (Exception unused) {
                } catch (Throwable th) {
                    r2.countDown();
                    throw th;
                }
                r2.countDown();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Activity activity, boolean z, DataUsageInfo dataUsageInfo, TextView textView, TextView textView2, TextView textView3) {
            super(activity, z, -1);
            r4 = dataUsageInfo;
            r5 = textView;
            r6 = textView2;
            r7 = textView3;
        }

        @Override // i.xg0
        public Void doInBackground() {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            DataUsageDialog.this.activity.sendOrderedBroadcast(new Intent("com.turbr00t.idm:ACTION_DATA_USAGE_LIMIT_RESET").putExtra("ext_wifi_mobile", true), null, new BroadcastReceiver() { // from class: acr.browser.lightning.dialog.DataUsageDialog.3.1
                final /* synthetic */ CountDownLatch val$countDownLatch;

                public AnonymousClass1(CountDownLatch countDownLatch2) {
                    r2 = countDownLatch2;
                }

                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    try {
                        int resultCode = getResultCode();
                        AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                        if (resultCode == 0) {
                            r4.resetSession();
                            ox0 m4567 = d43.m4567(DataUsageDialog.this.activity);
                            DataUsageInfo dataUsageInfo = r4;
                            v00 v00Var = v00.f14938;
                            m4567.getClass();
                            ox0.m7834(dataUsageInfo, v00Var);
                        } else {
                            r4.resetSession();
                        }
                    } catch (Exception unused) {
                    } catch (Throwable th) {
                        r2.countDown();
                        throw th;
                    }
                    r2.countDown();
                }
            }, null, 0, null, null);
            countDownLatch2.await();
            SystemClock.sleep(500L);
            DataUsageInfo dataUsageInfo = r4;
            d43.m4567(DataUsageDialog.this.activity).getClass();
            dataUsageInfo.copySessionDetails(ox0.m7830());
            return null;
        }

        @Override // i.kr0, i.xg0
        public void onPostExecute(Void r4) {
            super.onPostExecute(r4);
            DataUsageDialog.this.setCurrentSessionDetails(r4, r5, r6, r7);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.DataUsageDialog$4 */
    /* loaded from: classes3.dex */
    public class AnonymousClass4 extends kr0 {
        final /* synthetic */ mi1 val$dialog;

        /* compiled from: RBMods */
        /* renamed from: acr.browser.lightning.dialog.DataUsageDialog$4$1 */
        /* loaded from: classes3.dex */
        public class AnonymousClass1 extends BroadcastReceiver {
            final /* synthetic */ CountDownLatch val$countDownLatch;

            public AnonymousClass1(CountDownLatch countDownLatch) {
                r2 = countDownLatch;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                try {
                    if (getResultCode() == 0) {
                        d43.m4567(DataUsageDialog.this.activity).getClass();
                        ox0.m7823();
                    }
                } catch (Exception unused) {
                } catch (Throwable th) {
                    r2.countDown();
                    throw th;
                }
                r2.countDown();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Activity activity, boolean z, mi1 mi1Var) {
            super(activity, z, -1);
            r4 = mi1Var;
        }

        @Override // i.xg0
        public Void doInBackground() {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            DataUsageDialog.this.activity.sendOrderedBroadcast(new Intent("com.turbr00t.idm:ACTION_DATA_USAGE_LIMIT_CHANGE").putExtra("extra_delete_file", true).putExtra("sid", "").putExtra("ediv", false), null, new BroadcastReceiver() { // from class: acr.browser.lightning.dialog.DataUsageDialog.4.1
                final /* synthetic */ CountDownLatch val$countDownLatch;

                public AnonymousClass1(CountDownLatch countDownLatch2) {
                    r2 = countDownLatch2;
                }

                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    try {
                        if (getResultCode() == 0) {
                            d43.m4567(DataUsageDialog.this.activity).getClass();
                            ox0.m7823();
                        }
                    } catch (Exception unused) {
                    } catch (Throwable th) {
                        r2.countDown();
                        throw th;
                    }
                    r2.countDown();
                }
            }, null, 0, null, null);
            countDownLatch2.await();
            d43.m4567(DataUsageDialog.this.activity).m7958(null);
            d43.m4567(DataUsageDialog.this.activity).f11321 = false;
            d43.m4566(d43.f4112).m7591("data_usage_for_entire_device", false);
            return null;
        }

        @Override // i.kr0, i.xg0
        public void onPostExecute(Void r1) {
            super.onPostExecute(r1);
            r4.dismiss();
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.DataUsageDialog$5 */
    /* loaded from: classes.dex */
    public class AnonymousClass5 extends kr0 {
        final /* synthetic */ mi1 val$dialog;
        final /* synthetic */ Intent val$intent;
        final /* synthetic */ DataUsageInfo val$mobileDataInfo1;
        final /* synthetic */ v00 val$mobileDataSave;
        final /* synthetic */ DataUsageInfo val$wifiDataInfo1;
        final /* synthetic */ v00 val$wifiDataSave;
        final /* synthetic */ DataUsageInfo val$wifiMobileDataInfo1;
        final /* synthetic */ v00 val$wifiMobileDataSave;

        /* compiled from: RBMods */
        /* renamed from: acr.browser.lightning.dialog.DataUsageDialog$5$1 */
        /* loaded from: classes.dex */
        public class AnonymousClass1 extends BroadcastReceiver {
            final /* synthetic */ CountDownLatch val$countDownLatch;

            public AnonymousClass1(CountDownLatch countDownLatch) {
                r2 = countDownLatch;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                try {
                    if (getResultCode() == 0) {
                        AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                        if (r5 != null) {
                            ox0 m4567 = d43.m4567(DataUsageDialog.this.activity);
                            AnonymousClass5 anonymousClass52 = AnonymousClass5.this;
                            DataUsageInfo dataUsageInfo = r5;
                            v00 v00Var = r6;
                            m4567.getClass();
                            ox0.m7832(dataUsageInfo, v00Var);
                        }
                        AnonymousClass5 anonymousClass53 = AnonymousClass5.this;
                        if (r7 != null) {
                            ox0 m45672 = d43.m4567(DataUsageDialog.this.activity);
                            AnonymousClass5 anonymousClass54 = AnonymousClass5.this;
                            DataUsageInfo dataUsageInfo2 = r7;
                            v00 v00Var2 = r8;
                            m45672.getClass();
                            ox0.m7833(dataUsageInfo2, v00Var2);
                        }
                        AnonymousClass5 anonymousClass55 = AnonymousClass5.this;
                        if (r9 != null) {
                            ox0 m45673 = d43.m4567(DataUsageDialog.this.activity);
                            AnonymousClass5 anonymousClass56 = AnonymousClass5.this;
                            DataUsageInfo dataUsageInfo3 = r9;
                            v00 v00Var3 = r10;
                            m45673.getClass();
                            ox0.m7834(dataUsageInfo3, v00Var3);
                        }
                    }
                } catch (Exception unused) {
                } catch (Throwable th) {
                    r2.countDown();
                    throw th;
                }
                r2.countDown();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(Activity activity, boolean z, Intent intent, DataUsageInfo dataUsageInfo, v00 v00Var, DataUsageInfo dataUsageInfo2, v00 v00Var2, DataUsageInfo dataUsageInfo3, v00 v00Var3, mi1 mi1Var) {
            super(activity, z, -1);
            r4 = intent;
            r5 = dataUsageInfo;
            r6 = v00Var;
            r7 = dataUsageInfo2;
            r8 = v00Var2;
            r9 = dataUsageInfo3;
            r10 = v00Var3;
            r11 = mi1Var;
        }

        @Override // i.xg0
        public Void doInBackground() {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            DataUsageDialog.this.activity.sendOrderedBroadcast(r4, null, new BroadcastReceiver() { // from class: acr.browser.lightning.dialog.DataUsageDialog.5.1
                final /* synthetic */ CountDownLatch val$countDownLatch;

                public AnonymousClass1(CountDownLatch countDownLatch2) {
                    r2 = countDownLatch2;
                }

                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    try {
                        if (getResultCode() == 0) {
                            AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                            if (r5 != null) {
                                ox0 m4567 = d43.m4567(DataUsageDialog.this.activity);
                                AnonymousClass5 anonymousClass52 = AnonymousClass5.this;
                                DataUsageInfo dataUsageInfo = r5;
                                v00 v00Var = r6;
                                m4567.getClass();
                                ox0.m7832(dataUsageInfo, v00Var);
                            }
                            AnonymousClass5 anonymousClass53 = AnonymousClass5.this;
                            if (r7 != null) {
                                ox0 m45672 = d43.m4567(DataUsageDialog.this.activity);
                                AnonymousClass5 anonymousClass54 = AnonymousClass5.this;
                                DataUsageInfo dataUsageInfo2 = r7;
                                v00 v00Var2 = r8;
                                m45672.getClass();
                                ox0.m7833(dataUsageInfo2, v00Var2);
                            }
                            AnonymousClass5 anonymousClass55 = AnonymousClass5.this;
                            if (r9 != null) {
                                ox0 m45673 = d43.m4567(DataUsageDialog.this.activity);
                                AnonymousClass5 anonymousClass56 = AnonymousClass5.this;
                                DataUsageInfo dataUsageInfo3 = r9;
                                v00 v00Var3 = r10;
                                m45673.getClass();
                                ox0.m7834(dataUsageInfo3, v00Var3);
                            }
                        }
                    } catch (Exception unused) {
                    } catch (Throwable th) {
                        r2.countDown();
                        throw th;
                    }
                    r2.countDown();
                }
            }, null, 0, null, null);
            countDownLatch2.await();
            return null;
        }

        @Override // i.kr0, i.xg0
        public void onPostExecute(Void r1) {
            super.onPostExecute(r1);
            r11.dismiss();
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.DataUsageDialog$6 */
    /* loaded from: classes.dex */
    public class AnonymousClass6 extends kr0 {
        final /* synthetic */ mi1 val$dialog;
        final /* synthetic */ Intent val$intent;
        final /* synthetic */ DataUsageInfo val$mobileDataInfo1;
        final /* synthetic */ v00 val$mobileDataSave;
        final /* synthetic */ DataUsageInfo val$wifiDataInfo1;
        final /* synthetic */ v00 val$wifiDataSave;
        final /* synthetic */ DataUsageInfo val$wifiMobileDataInfo1;
        final /* synthetic */ v00 val$wifiMobileDataSave;

        /* compiled from: RBMods */
        /* renamed from: acr.browser.lightning.dialog.DataUsageDialog$6$1 */
        /* loaded from: classes.dex */
        public class AnonymousClass1 extends BroadcastReceiver {
            final /* synthetic */ CountDownLatch val$countDownLatch;

            public AnonymousClass1(CountDownLatch countDownLatch) {
                r2 = countDownLatch;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                try {
                    if (getResultCode() == 0) {
                        AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                        if (r5 != null) {
                            ox0 m4567 = d43.m4567(DataUsageDialog.this.activity);
                            AnonymousClass6 anonymousClass62 = AnonymousClass6.this;
                            DataUsageInfo dataUsageInfo = r5;
                            v00 v00Var = r6;
                            m4567.getClass();
                            ox0.m7832(dataUsageInfo, v00Var);
                        }
                        AnonymousClass6 anonymousClass63 = AnonymousClass6.this;
                        if (r7 != null) {
                            ox0 m45672 = d43.m4567(DataUsageDialog.this.activity);
                            AnonymousClass6 anonymousClass64 = AnonymousClass6.this;
                            DataUsageInfo dataUsageInfo2 = r7;
                            v00 v00Var2 = r8;
                            m45672.getClass();
                            ox0.m7833(dataUsageInfo2, v00Var2);
                        }
                        AnonymousClass6 anonymousClass65 = AnonymousClass6.this;
                        if (r9 != null) {
                            ox0 m45673 = d43.m4567(DataUsageDialog.this.activity);
                            AnonymousClass6 anonymousClass66 = AnonymousClass6.this;
                            DataUsageInfo dataUsageInfo3 = r9;
                            v00 v00Var3 = r10;
                            m45673.getClass();
                            ox0.m7834(dataUsageInfo3, v00Var3);
                        }
                    }
                } catch (Exception unused) {
                } catch (Throwable th) {
                    r2.countDown();
                    throw th;
                }
                r2.countDown();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(Activity activity, boolean z, Intent intent, DataUsageInfo dataUsageInfo, v00 v00Var, DataUsageInfo dataUsageInfo2, v00 v00Var2, DataUsageInfo dataUsageInfo3, v00 v00Var3, mi1 mi1Var) {
            super(activity, z, -1);
            r4 = intent;
            r5 = dataUsageInfo;
            r6 = v00Var;
            r7 = dataUsageInfo2;
            r8 = v00Var2;
            r9 = dataUsageInfo3;
            r10 = v00Var3;
            r11 = mi1Var;
        }

        @Override // i.xg0
        public Void doInBackground() {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            DataUsageDialog.this.activity.sendOrderedBroadcast(r4, null, new BroadcastReceiver() { // from class: acr.browser.lightning.dialog.DataUsageDialog.6.1
                final /* synthetic */ CountDownLatch val$countDownLatch;

                public AnonymousClass1(CountDownLatch countDownLatch2) {
                    r2 = countDownLatch2;
                }

                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    try {
                        if (getResultCode() == 0) {
                            AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                            if (r5 != null) {
                                ox0 m4567 = d43.m4567(DataUsageDialog.this.activity);
                                AnonymousClass6 anonymousClass62 = AnonymousClass6.this;
                                DataUsageInfo dataUsageInfo = r5;
                                v00 v00Var = r6;
                                m4567.getClass();
                                ox0.m7832(dataUsageInfo, v00Var);
                            }
                            AnonymousClass6 anonymousClass63 = AnonymousClass6.this;
                            if (r7 != null) {
                                ox0 m45672 = d43.m4567(DataUsageDialog.this.activity);
                                AnonymousClass6 anonymousClass64 = AnonymousClass6.this;
                                DataUsageInfo dataUsageInfo2 = r7;
                                v00 v00Var2 = r8;
                                m45672.getClass();
                                ox0.m7833(dataUsageInfo2, v00Var2);
                            }
                            AnonymousClass6 anonymousClass65 = AnonymousClass6.this;
                            if (r9 != null) {
                                ox0 m45673 = d43.m4567(DataUsageDialog.this.activity);
                                AnonymousClass6 anonymousClass66 = AnonymousClass6.this;
                                DataUsageInfo dataUsageInfo3 = r9;
                                v00 v00Var3 = r10;
                                m45673.getClass();
                                ox0.m7834(dataUsageInfo3, v00Var3);
                            }
                        }
                    } catch (Exception unused) {
                    } catch (Throwable th) {
                        r2.countDown();
                        throw th;
                    }
                    r2.countDown();
                }
            }, null, 0, null, null);
            countDownLatch2.await();
            return null;
        }

        @Override // i.kr0, i.xg0
        public void onPostExecute(Void r1) {
            super.onPostExecute(r1);
            r11.dismiss();
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.DataUsageDialog$7 */
    /* loaded from: classes3.dex */
    public class AnonymousClass7 extends DismissListener {
        final /* synthetic */ AtomicReference val$dialogAtomicReference;

        public AnonymousClass7(AtomicReference atomicReference) {
            r2 = atomicReference;
        }

        @Override // acr.browser.lightning.view.DismissListener
        public void onDialogDismiss(DialogInterface dialogInterface) {
            r2.set(null);
            DataUsageDialog.this.activity.setActivityResultListener(null);
        }
    }

    public DataUsageDialog(MyAppCompatActivity myAppCompatActivity) {
        this.activity = myAppCompatActivity;
    }

    private void enableEditMode(View view, AtomicBoolean atomicBoolean, View... viewArr) {
        if (view.getVisibility() != 0) {
            view.setVisibility(0);
        }
        if (atomicBoolean != null) {
            atomicBoolean.set(true);
        }
        for (View view2 : viewArr) {
            if (view2 != null && view2.getVisibility() != 0) {
                view2.setVisibility(0);
            }
        }
    }

    private void hideViews(View... viewArr) {
        for (View view : viewArr) {
            if (view != null && view.getVisibility() != 8) {
                view.setVisibility(8);
            }
        }
    }

    public boolean lambda$show$0(AtomicReference atomicReference, EditText editText, AtomicBoolean atomicBoolean, StringBuilder sb, int i2, int i3, Intent intent) {
        mi1 mi1Var;
        String string;
        int i4;
        if (i2 != 146) {
            return false;
        }
        if (intent != null) {
            if (intent.getIntExtra(EXTRA_ERROR_CODE, 0) == 1) {
                mi1Var = (mi1) atomicReference.get();
                i4 = R.string.permission_denied;
            } else {
                String stringExtra = intent.getStringExtra(EXTRA_ERROR);
                if (!TextUtils.isEmpty(stringExtra)) {
                    showMessage((mi1) atomicReference.get(), stringExtra);
                    return true;
                }
                String stringExtra2 = intent.getStringExtra(EXTRA_DATA);
                if (!TextUtils.isEmpty(stringExtra2)) {
                    editText.setText(stringExtra2);
                    atomicBoolean.set(!d43.m4681(d43.m4567(this.activity).f11320, stringExtra2));
                    sb.setLength(0);
                    sb.append(stringExtra2);
                    mi1Var = (mi1) atomicReference.get();
                    i4 = R.string.success_action;
                }
            }
            string = this.activity.getString(i4);
            showMessage(mi1Var, string);
            return true;
        }
        mi1Var = (mi1) atomicReference.get();
        string = this.activity.getString(R.string.some_error_occurred_try_again);
        showMessage(mi1Var, string);
        return true;
    }

    public /* synthetic */ void lambda$show$1(String str, mi1 mi1Var, m30 m30Var) {
        d43.m4289(this.activity, str, "referrer=utm_source%3D1DM%26utm_medium%3DApp%26utm_campaign%3D1DMMenu");
    }

    public /* synthetic */ void lambda$show$10(DataUsageInfo dataUsageInfo, TextView textView, TextView textView2, TextView textView3, mi1 mi1Var, m30 m30Var) {
        new kr0(this.activity, true) { // from class: acr.browser.lightning.dialog.DataUsageDialog.2
            final /* synthetic */ DataUsageInfo val$wifiDataUsageInfo;
            final /* synthetic */ TextView val$wifi_data_current_session_data_usage;
            final /* synthetic */ TextView val$wifi_data_current_session_end_time;
            final /* synthetic */ TextView val$wifi_data_current_session_start_time;

            /* compiled from: RBMods */
            /* renamed from: acr.browser.lightning.dialog.DataUsageDialog$2$1 */
            /* loaded from: classes.dex */
            public class AnonymousClass1 extends BroadcastReceiver {
                final /* synthetic */ CountDownLatch val$countDownLatch;

                public AnonymousClass1(CountDownLatch countDownLatch2) {
                    r2 = countDownLatch2;
                }

                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    try {
                        int resultCode = getResultCode();
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        if (resultCode == 0) {
                            r4.resetSession();
                            ox0 m4567 = d43.m4567(DataUsageDialog.this.activity);
                            DataUsageInfo dataUsageInfo = r4;
                            v00 v00Var = v00.f14938;
                            m4567.getClass();
                            ox0.m7833(dataUsageInfo, v00Var);
                        } else {
                            r4.resetSession();
                        }
                    } catch (Exception unused) {
                    } catch (Throwable th) {
                        r2.countDown();
                        throw th;
                    }
                    r2.countDown();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(Activity activity, boolean z, DataUsageInfo dataUsageInfo2, TextView textView4, TextView textView22, TextView textView32) {
                super(activity, z, -1);
                r4 = dataUsageInfo2;
                r5 = textView4;
                r6 = textView22;
                r7 = textView32;
            }

            @Override // i.xg0
            public Void doInBackground() {
                CountDownLatch countDownLatch2 = new CountDownLatch(1);
                DataUsageDialog.this.activity.sendOrderedBroadcast(new Intent("com.turbr00t.idm:ACTION_DATA_USAGE_LIMIT_RESET").putExtra("ext_wifi", true), null, new BroadcastReceiver() { // from class: acr.browser.lightning.dialog.DataUsageDialog.2.1
                    final /* synthetic */ CountDownLatch val$countDownLatch;

                    public AnonymousClass1(CountDownLatch countDownLatch22) {
                        r2 = countDownLatch22;
                    }

                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        try {
                            int resultCode = getResultCode();
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            if (resultCode == 0) {
                                r4.resetSession();
                                ox0 m4567 = d43.m4567(DataUsageDialog.this.activity);
                                DataUsageInfo dataUsageInfo2 = r4;
                                v00 v00Var = v00.f14938;
                                m4567.getClass();
                                ox0.m7833(dataUsageInfo2, v00Var);
                            } else {
                                r4.resetSession();
                            }
                        } catch (Exception unused) {
                        } catch (Throwable th) {
                            r2.countDown();
                            throw th;
                        }
                        r2.countDown();
                    }
                }, null, 0, null, null);
                countDownLatch22.await();
                SystemClock.sleep(500L);
                DataUsageInfo dataUsageInfo2 = r4;
                d43.m4567(DataUsageDialog.this.activity).getClass();
                dataUsageInfo2.copySessionDetails(ox0.m7829());
                return null;
            }

            @Override // i.kr0, i.xg0
            public void onPostExecute(Void r4) {
                super.onPostExecute(r4);
                DataUsageDialog.this.setCurrentSessionDetails(r4, r5, r6, r7);
            }
        }.execute();
    }

    public /* synthetic */ void lambda$show$11(DataUsageInfo dataUsageInfo, TextView textView, TextView textView2, TextView textView3, View view) {
        ei1 title = new ei1(this.activity).title(R.string.confirm);
        MyAppCompatActivity myAppCompatActivity = this.activity;
        title.content(d43.m4451(myAppCompatActivity, R.string.q_reset_data_usage, myAppCompatActivity.getString(R.string.wifi_data))).positiveText(R.string.action_yes).negativeText(R.string.action_no).onPositive(new r00(this, dataUsageInfo, textView, textView2, textView3, 2)).show();
    }

    public /* synthetic */ void lambda$show$13(DataUsageInfo dataUsageInfo, TextView textView, TextView textView2, TextView textView3, mi1 mi1Var, m30 m30Var) {
        new kr0(this.activity, true) { // from class: acr.browser.lightning.dialog.DataUsageDialog.3
            final /* synthetic */ DataUsageInfo val$wifiMobileDataUsageInfo;
            final /* synthetic */ TextView val$wifi_mobile_data_current_session_data_usage;
            final /* synthetic */ TextView val$wifi_mobile_data_current_session_end_time;
            final /* synthetic */ TextView val$wifi_mobile_data_current_session_start_time;

            /* compiled from: RBMods */
            /* renamed from: acr.browser.lightning.dialog.DataUsageDialog$3$1 */
            /* loaded from: classes.dex */
            public class AnonymousClass1 extends BroadcastReceiver {
                final /* synthetic */ CountDownLatch val$countDownLatch;

                public AnonymousClass1(CountDownLatch countDownLatch2) {
                    r2 = countDownLatch2;
                }

                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    try {
                        int resultCode = getResultCode();
                        AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                        if (resultCode == 0) {
                            r4.resetSession();
                            ox0 m4567 = d43.m4567(DataUsageDialog.this.activity);
                            DataUsageInfo dataUsageInfo = r4;
                            v00 v00Var = v00.f14938;
                            m4567.getClass();
                            ox0.m7834(dataUsageInfo, v00Var);
                        } else {
                            r4.resetSession();
                        }
                    } catch (Exception unused) {
                    } catch (Throwable th) {
                        r2.countDown();
                        throw th;
                    }
                    r2.countDown();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(Activity activity, boolean z, DataUsageInfo dataUsageInfo2, TextView textView4, TextView textView22, TextView textView32) {
                super(activity, z, -1);
                r4 = dataUsageInfo2;
                r5 = textView4;
                r6 = textView22;
                r7 = textView32;
            }

            @Override // i.xg0
            public Void doInBackground() {
                CountDownLatch countDownLatch2 = new CountDownLatch(1);
                DataUsageDialog.this.activity.sendOrderedBroadcast(new Intent("com.turbr00t.idm:ACTION_DATA_USAGE_LIMIT_RESET").putExtra("ext_wifi_mobile", true), null, new BroadcastReceiver() { // from class: acr.browser.lightning.dialog.DataUsageDialog.3.1
                    final /* synthetic */ CountDownLatch val$countDownLatch;

                    public AnonymousClass1(CountDownLatch countDownLatch22) {
                        r2 = countDownLatch22;
                    }

                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        try {
                            int resultCode = getResultCode();
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            if (resultCode == 0) {
                                r4.resetSession();
                                ox0 m4567 = d43.m4567(DataUsageDialog.this.activity);
                                DataUsageInfo dataUsageInfo2 = r4;
                                v00 v00Var = v00.f14938;
                                m4567.getClass();
                                ox0.m7834(dataUsageInfo2, v00Var);
                            } else {
                                r4.resetSession();
                            }
                        } catch (Exception unused) {
                        } catch (Throwable th) {
                            r2.countDown();
                            throw th;
                        }
                        r2.countDown();
                    }
                }, null, 0, null, null);
                countDownLatch22.await();
                SystemClock.sleep(500L);
                DataUsageInfo dataUsageInfo2 = r4;
                d43.m4567(DataUsageDialog.this.activity).getClass();
                dataUsageInfo2.copySessionDetails(ox0.m7830());
                return null;
            }

            @Override // i.kr0, i.xg0
            public void onPostExecute(Void r4) {
                super.onPostExecute(r4);
                DataUsageDialog.this.setCurrentSessionDetails(r4, r5, r6, r7);
            }
        }.execute();
    }

    public /* synthetic */ void lambda$show$14(DataUsageInfo dataUsageInfo, TextView textView, TextView textView2, TextView textView3, View view) {
        ei1 title = new ei1(this.activity).title(R.string.confirm);
        MyAppCompatActivity myAppCompatActivity = this.activity;
        title.content(d43.m4451(myAppCompatActivity, R.string.q_reset_data_usage, myAppCompatActivity.getString(R.string.wifi_and_mobile_data))).positiveText(R.string.action_yes).negativeText(R.string.action_no).onPositive(new r00(this, dataUsageInfo, textView, textView2, textView3, 1)).show();
    }

    public /* synthetic */ void lambda$show$16(mi1 mi1Var, mi1 mi1Var2, m30 m30Var) {
        new kr0(this.activity, true) { // from class: acr.browser.lightning.dialog.DataUsageDialog.4
            final /* synthetic */ mi1 val$dialog;

            /* compiled from: RBMods */
            /* renamed from: acr.browser.lightning.dialog.DataUsageDialog$4$1 */
            /* loaded from: classes3.dex */
            public class AnonymousClass1 extends BroadcastReceiver {
                final /* synthetic */ CountDownLatch val$countDownLatch;

                public AnonymousClass1(CountDownLatch countDownLatch2) {
                    r2 = countDownLatch2;
                }

                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    try {
                        if (getResultCode() == 0) {
                            d43.m4567(DataUsageDialog.this.activity).getClass();
                            ox0.m7823();
                        }
                    } catch (Exception unused) {
                    } catch (Throwable th) {
                        r2.countDown();
                        throw th;
                    }
                    r2.countDown();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(Activity activity, boolean z, mi1 mi1Var3) {
                super(activity, z, -1);
                r4 = mi1Var3;
            }

            @Override // i.xg0
            public Void doInBackground() {
                CountDownLatch countDownLatch2 = new CountDownLatch(1);
                DataUsageDialog.this.activity.sendOrderedBroadcast(new Intent("com.turbr00t.idm:ACTION_DATA_USAGE_LIMIT_CHANGE").putExtra("extra_delete_file", true).putExtra("sid", "").putExtra("ediv", false), null, new BroadcastReceiver() { // from class: acr.browser.lightning.dialog.DataUsageDialog.4.1
                    final /* synthetic */ CountDownLatch val$countDownLatch;

                    public AnonymousClass1(CountDownLatch countDownLatch22) {
                        r2 = countDownLatch22;
                    }

                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        try {
                            if (getResultCode() == 0) {
                                d43.m4567(DataUsageDialog.this.activity).getClass();
                                ox0.m7823();
                            }
                        } catch (Exception unused) {
                        } catch (Throwable th) {
                            r2.countDown();
                            throw th;
                        }
                        r2.countDown();
                    }
                }, null, 0, null, null);
                countDownLatch22.await();
                d43.m4567(DataUsageDialog.this.activity).m7958(null);
                d43.m4567(DataUsageDialog.this.activity).f11321 = false;
                d43.m4566(d43.f4112).m7591("data_usage_for_entire_device", false);
                return null;
            }

            @Override // i.kr0, i.xg0
            public void onPostExecute(Void r1) {
                super.onPostExecute(r1);
                r4.dismiss();
            }
        }.execute();
    }

    public /* synthetic */ void lambda$show$17(mi1 mi1Var, m30 m30Var) {
        new ei1(this.activity).title(R.string.confirm).content(R.string.delete_all_limits).positiveText(R.string.action_yes).negativeText(R.string.action_no).onPositive(new s4(11, this, mi1Var)).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:175:0x05bf A[Catch: all -> 0x05c3, TRY_LEAVE, TryCatch #0 {all -> 0x05c3, blocks: (B:8:0x001c, B:15:0x0056, B:20:0x008a, B:21:0x00b2, B:23:0x00b8, B:25:0x00c2, B:27:0x00ca, B:29:0x00d0, B:33:0x014e, B:40:0x018b, B:45:0x01c2, B:46:0x01ea, B:48:0x01f0, B:50:0x01fa, B:52:0x0202, B:54:0x0208, B:58:0x028a, B:65:0x02ca, B:70:0x0307, B:71:0x032f, B:73:0x0335, B:75:0x033f, B:77:0x0347, B:79:0x034d, B:84:0x03d5, B:86:0x03db, B:92:0x0429, B:96:0x045c, B:100:0x0487, B:112:0x04c9, B:114:0x04d8, B:115:0x04e5, B:117:0x04f4, B:119:0x0505, B:121:0x0516, B:122:0x0525, B:125:0x05b3, B:128:0x04dd, B:136:0x0559, B:139:0x0564, B:142:0x0575, B:145:0x0586, B:146:0x0593, B:153:0x05bb, B:164:0x03e7, B:166:0x03ed, B:167:0x03fa, B:169:0x0400, B:170:0x0417, B:175:0x05bf, B:186:0x036a, B:193:0x03a9, B:198:0x02b5, B:209:0x0221, B:216:0x025a, B:219:0x0179, B:229:0x00e6, B:235:0x011d, B:241:0x0044), top: B:7:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02b5 A[Catch: all -> 0x05c3, TryCatch #0 {all -> 0x05c3, blocks: (B:8:0x001c, B:15:0x0056, B:20:0x008a, B:21:0x00b2, B:23:0x00b8, B:25:0x00c2, B:27:0x00ca, B:29:0x00d0, B:33:0x014e, B:40:0x018b, B:45:0x01c2, B:46:0x01ea, B:48:0x01f0, B:50:0x01fa, B:52:0x0202, B:54:0x0208, B:58:0x028a, B:65:0x02ca, B:70:0x0307, B:71:0x032f, B:73:0x0335, B:75:0x033f, B:77:0x0347, B:79:0x034d, B:84:0x03d5, B:86:0x03db, B:92:0x0429, B:96:0x045c, B:100:0x0487, B:112:0x04c9, B:114:0x04d8, B:115:0x04e5, B:117:0x04f4, B:119:0x0505, B:121:0x0516, B:122:0x0525, B:125:0x05b3, B:128:0x04dd, B:136:0x0559, B:139:0x0564, B:142:0x0575, B:145:0x0586, B:146:0x0593, B:153:0x05bb, B:164:0x03e7, B:166:0x03ed, B:167:0x03fa, B:169:0x0400, B:170:0x0417, B:175:0x05bf, B:186:0x036a, B:193:0x03a9, B:198:0x02b5, B:209:0x0221, B:216:0x025a, B:219:0x0179, B:229:0x00e6, B:235:0x011d, B:241:0x0044), top: B:7:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0179 A[Catch: all -> 0x05c3, TryCatch #0 {all -> 0x05c3, blocks: (B:8:0x001c, B:15:0x0056, B:20:0x008a, B:21:0x00b2, B:23:0x00b8, B:25:0x00c2, B:27:0x00ca, B:29:0x00d0, B:33:0x014e, B:40:0x018b, B:45:0x01c2, B:46:0x01ea, B:48:0x01f0, B:50:0x01fa, B:52:0x0202, B:54:0x0208, B:58:0x028a, B:65:0x02ca, B:70:0x0307, B:71:0x032f, B:73:0x0335, B:75:0x033f, B:77:0x0347, B:79:0x034d, B:84:0x03d5, B:86:0x03db, B:92:0x0429, B:96:0x045c, B:100:0x0487, B:112:0x04c9, B:114:0x04d8, B:115:0x04e5, B:117:0x04f4, B:119:0x0505, B:121:0x0516, B:122:0x0525, B:125:0x05b3, B:128:0x04dd, B:136:0x0559, B:139:0x0564, B:142:0x0575, B:145:0x0586, B:146:0x0593, B:153:0x05bb, B:164:0x03e7, B:166:0x03ed, B:167:0x03fa, B:169:0x0400, B:170:0x0417, B:175:0x05bf, B:186:0x036a, B:193:0x03a9, B:198:0x02b5, B:209:0x0221, B:216:0x025a, B:219:0x0179, B:229:0x00e6, B:235:0x011d, B:241:0x0044), top: B:7:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x03d5 A[Catch: all -> 0x05c3, TryCatch #0 {all -> 0x05c3, blocks: (B:8:0x001c, B:15:0x0056, B:20:0x008a, B:21:0x00b2, B:23:0x00b8, B:25:0x00c2, B:27:0x00ca, B:29:0x00d0, B:33:0x014e, B:40:0x018b, B:45:0x01c2, B:46:0x01ea, B:48:0x01f0, B:50:0x01fa, B:52:0x0202, B:54:0x0208, B:58:0x028a, B:65:0x02ca, B:70:0x0307, B:71:0x032f, B:73:0x0335, B:75:0x033f, B:77:0x0347, B:79:0x034d, B:84:0x03d5, B:86:0x03db, B:92:0x0429, B:96:0x045c, B:100:0x0487, B:112:0x04c9, B:114:0x04d8, B:115:0x04e5, B:117:0x04f4, B:119:0x0505, B:121:0x0516, B:122:0x0525, B:125:0x05b3, B:128:0x04dd, B:136:0x0559, B:139:0x0564, B:142:0x0575, B:145:0x0586, B:146:0x0593, B:153:0x05bb, B:164:0x03e7, B:166:0x03ed, B:167:0x03fa, B:169:0x0400, B:170:0x0417, B:175:0x05bf, B:186:0x036a, B:193:0x03a9, B:198:0x02b5, B:209:0x0221, B:216:0x025a, B:219:0x0179, B:229:0x00e6, B:235:0x011d, B:241:0x0044), top: B:7:0x001c }] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void lambda$show$19(AtomicBoolean atomicBoolean, boolean z, ESwitch eSwitch, ESwitch eSwitch2, StringBuilder sb, AtomicReference atomicReference, EditText editText, EditText editText2, EditText editText3, AtomicInteger atomicInteger, DataUsageInfo dataUsageInfo, ESwitch eSwitch3, ESwitch eSwitch4, EditText editText4, EditText editText5, AtomicInteger atomicInteger2, DataUsageInfo dataUsageInfo2, ESwitch eSwitch5, EditText editText6, EditText editText7, AtomicInteger atomicInteger3, DataUsageInfo dataUsageInfo3, ESwitch eSwitch6, AtomicBoolean atomicBoolean2, boolean z2, ESwitch eSwitch7, mi1 mi1Var, m30 m30Var) {
        String str;
        boolean z3;
        boolean z4;
        EditText editText8;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        EditText editText9;
        ?? r3;
        boolean z9;
        boolean z10;
        boolean z11;
        EditText editText10;
        boolean z12;
        EditText editText11;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        DataUsageDialog dataUsageDialog;
        boolean z17;
        DataUsageDialog dataUsageDialog2;
        DataUsageInfo dataUsageInfo4;
        boolean z18;
        DataUsageInfo dataUsageInfo5;
        DataUsageInfo dataUsageInfo6;
        xg0 anonymousClass6;
        DataUsageDialog dataUsageDialog3 = this;
        EditText editText12 = editText2;
        if (!atomicBoolean.get() && !z) {
            mi1Var.dismiss();
            return;
        }
        try {
            boolean isChecked = eSwitch.isChecked();
            int m4499 = d43.m4499(0, editText12.getText());
            long m4247 = d43.m4247(editText3.getText(), 0L);
            String str2 = atomicInteger.get() == 2 ? "W" : atomicInteger.get() == 0 ? DataUsageInfo.HOUR : DataUsageInfo.DAY;
            if (dataUsageInfo != null) {
                if (m4499 <= 0) {
                    MyAppCompatActivity myAppCompatActivity = dataUsageDialog3.activity;
                    str = "W";
                    editText12.setError(myAppCompatActivity.getString(R.string.please_enter_valid_x, myAppCompatActivity.getString(R.string.number).toLowerCase(dataUsageDialog3.activity.getResources().getConfiguration().locale)));
                    editText8 = editText12;
                    z5 = true;
                } else {
                    str = "W";
                    z5 = false;
                    editText8 = null;
                }
                if (m4247 <= 0) {
                    if (editText8 == null) {
                        editText8 = editText3;
                    }
                    MyAppCompatActivity myAppCompatActivity2 = dataUsageDialog3.activity;
                    editText3.setError(myAppCompatActivity2.getString(R.string.please_enter_valid_x, myAppCompatActivity2.getString(R.string.number).toLowerCase(dataUsageDialog3.activity.getResources().getConfiguration().locale)));
                    z5 = true;
                }
                if (m4499 == dataUsageInfo.getInterval() && str2.equals(dataUsageInfo.getIntervalType()) && m4247 == dataUsageInfo.getLimitMB()) {
                    z6 = (dataUsageInfo.isEnabled() == isChecked && dataUsageInfo.isIncludeUpload() == eSwitch3.isChecked()) ? false : true;
                    z7 = false;
                    boolean isChecked2 = eSwitch4.isChecked();
                    boolean z19 = z5;
                    boolean z20 = z6;
                    int m44992 = d43.m4499(0, editText4.getText());
                    boolean z21 = z7;
                    String str3 = str2;
                    long m42472 = d43.m4247(editText5.getText(), 0L);
                    String str4 = atomicInteger2.get() != 2 ? str : atomicInteger2.get() == 0 ? DataUsageInfo.HOUR : DataUsageInfo.DAY;
                    if (dataUsageInfo2 == null) {
                        if (m44992 <= 0) {
                            if (editText8 == null) {
                                editText8 = editText4;
                            }
                            MyAppCompatActivity myAppCompatActivity3 = dataUsageDialog3.activity;
                            editText4.setError(myAppCompatActivity3.getString(R.string.please_enter_valid_x, myAppCompatActivity3.getString(R.string.number).toLowerCase(dataUsageDialog3.activity.getResources().getConfiguration().locale)));
                            editText8 = editText8;
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (m42472 <= 0) {
                            if (editText8 == null) {
                                editText8 = editText5;
                            }
                            MyAppCompatActivity myAppCompatActivity4 = dataUsageDialog3.activity;
                            editText5.setError(myAppCompatActivity4.getString(R.string.please_enter_valid_x, myAppCompatActivity4.getString(R.string.number).toLowerCase(dataUsageDialog3.activity.getResources().getConfiguration().locale)));
                            z8 = true;
                        }
                        if (m44992 == dataUsageInfo2.getInterval() && str4.equals(dataUsageInfo2.getIntervalType()) && m42472 == dataUsageInfo2.getLimitMB()) {
                            z9 = (dataUsageInfo2.isEnabled() == isChecked2 && dataUsageInfo2.isIncludeUpload() == eSwitch5.isChecked()) ? false : true;
                            editText9 = editText8;
                            z10 = z8;
                            r3 = false;
                        }
                        editText9 = editText8;
                        z9 = false;
                        z10 = z8;
                        r3 = true;
                    } else {
                        if (m44992 <= 0) {
                            if (isChecked2) {
                                if (editText8 == null) {
                                    editText8 = editText4;
                                }
                                MyAppCompatActivity myAppCompatActivity5 = dataUsageDialog3.activity;
                                editText4.setError(myAppCompatActivity5.getString(R.string.please_enter_valid_x, myAppCompatActivity5.getString(R.string.number).toLowerCase(dataUsageDialog3.activity.getResources().getConfiguration().locale)));
                                editText8 = editText8;
                            }
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (m42472 <= 0) {
                            if (isChecked2) {
                                if (editText8 == null) {
                                    editText8 = editText5;
                                }
                                MyAppCompatActivity myAppCompatActivity6 = dataUsageDialog3.activity;
                                editText5.setError(myAppCompatActivity6.getString(R.string.please_enter_valid_x, myAppCompatActivity6.getString(R.string.number).toLowerCase(dataUsageDialog3.activity.getResources().getConfiguration().locale)));
                            }
                            editText9 = editText8;
                            r3 = true;
                            z9 = false;
                            z10 = true;
                        }
                        editText9 = editText8;
                        z9 = false;
                        z10 = z8;
                        r3 = true;
                    }
                    boolean isChecked3 = eSwitch2.isChecked();
                    DataUsageDialog dataUsageDialog4 = r3;
                    boolean z22 = z9;
                    int m44993 = d43.m4499(0, editText6.getText());
                    EditText editText13 = editText9;
                    long m42473 = d43.m4247(editText7.getText(), 0L);
                    String str5 = atomicInteger3.get() != 2 ? str : atomicInteger3.get() == 0 ? DataUsageInfo.HOUR : DataUsageInfo.DAY;
                    if (dataUsageInfo3 == null) {
                        if (m44993 <= 0) {
                            EditText editText14 = editText13 == null ? editText6 : editText13;
                            MyAppCompatActivity myAppCompatActivity7 = dataUsageDialog3.activity;
                            z11 = z10;
                            editText6.setError(myAppCompatActivity7.getString(R.string.please_enter_valid_x, myAppCompatActivity7.getString(R.string.number).toLowerCase(dataUsageDialog3.activity.getResources().getConfiguration().locale)));
                            editText10 = editText14;
                            z12 = true;
                        } else {
                            z11 = z10;
                            editText10 = editText13;
                            z12 = false;
                        }
                        if (m42473 <= 0) {
                            if (editText10 == null) {
                                editText10 = editText7;
                            }
                            MyAppCompatActivity myAppCompatActivity8 = dataUsageDialog3.activity;
                            editText7.setError(myAppCompatActivity8.getString(R.string.please_enter_valid_x, myAppCompatActivity8.getString(R.string.number).toLowerCase(dataUsageDialog3.activity.getResources().getConfiguration().locale)));
                            z12 = true;
                        }
                        if (m44993 == dataUsageInfo3.getInterval() && str5.equals(dataUsageInfo3.getIntervalType()) && m42473 == dataUsageInfo3.getLimitMB()) {
                            z14 = (dataUsageInfo3.isEnabled() == isChecked3 && dataUsageInfo3.isIncludeUpload() == eSwitch6.isChecked()) ? false : true;
                            z13 = false;
                            if (editText10 != null) {
                                d43.m4486(editText10);
                                return;
                            }
                            if (atomicBoolean2.get() || z2 != eSwitch7.isChecked()) {
                                if (atomicBoolean2.get()) {
                                    d43.m4567(dataUsageDialog3.activity).m7958(sb.toString());
                                }
                                if (z2 != eSwitch7.isChecked()) {
                                    ox0 m4567 = d43.m4567(dataUsageDialog3.activity);
                                    boolean isChecked4 = eSwitch7.isChecked();
                                    m4567.f11321 = isChecked4;
                                    d43.m4566(d43.f4112).m7591("data_usage_for_entire_device", isChecked4);
                                }
                                z15 = true;
                                z16 = true;
                                dataUsageDialog = z2 != eSwitch7.isChecked() ? 1 : dataUsageDialog4;
                            } else {
                                z16 = z21;
                                z15 = z13;
                                dataUsageDialog = dataUsageDialog4;
                            }
                            if (z19 || !(z16 || z20)) {
                                z17 = z12;
                                dataUsageDialog2 = dataUsageDialog;
                                dataUsageInfo4 = null;
                            } else {
                                dataUsageInfo4 = new DataUsageInfo();
                                z17 = z12;
                                dataUsageInfo4.setType(DataUsageInfo.MOBILE);
                                dataUsageInfo4.setEnabled(isChecked);
                                dataUsageInfo4.setIncludeUpload(eSwitch3.isChecked());
                                dataUsageInfo4.setInterval(m4499);
                                dataUsageInfo4.setIntervalType(str3);
                                dataUsageDialog2 = dataUsageDialog;
                                dataUsageInfo4.setLimitMB(m4247);
                            }
                            if (z11 || (dataUsageDialog2 == null && !z22)) {
                                z18 = z15;
                                dataUsageInfo5 = null;
                            } else {
                                dataUsageInfo5 = new DataUsageInfo();
                                dataUsageInfo5.setType(str);
                                dataUsageInfo5.setEnabled(isChecked2);
                                dataUsageInfo5.setIncludeUpload(eSwitch5.isChecked());
                                dataUsageInfo5.setInterval(m44992);
                                dataUsageInfo5.setIntervalType(str4);
                                z18 = z15;
                                dataUsageInfo5.setLimitMB(m42472);
                            }
                            if (z17 || !(z18 || z14)) {
                                dataUsageInfo6 = null;
                            } else {
                                dataUsageInfo6 = new DataUsageInfo();
                                dataUsageInfo6.setType(DataUsageInfo.BOTH);
                                dataUsageInfo6.setEnabled(isChecked3);
                                dataUsageInfo6.setIncludeUpload(eSwitch6.isChecked());
                                dataUsageInfo6.setInterval(m44993);
                                dataUsageInfo6.setIntervalType(str5);
                                dataUsageInfo6.setLimitMB(m42473);
                            }
                            v00 v00Var = v00.f14937;
                            v00 v00Var2 = v00.f14940;
                            v00 v00Var3 = z16 ? v00Var2 : v00Var;
                            v00 v00Var4 = dataUsageDialog2 != null ? v00Var2 : v00Var;
                            if (z18) {
                                v00Var = v00Var2;
                            }
                            try {
                                if ((!z16 || z19) && ((dataUsageDialog2 == null || z11) && (!z18 || z17))) {
                                    v00 v00Var5 = v00Var4;
                                    v00 v00Var6 = v00Var;
                                    v00 v00Var7 = v00Var3;
                                    if ((!z20 || z19) && ((!z22 || z11) && (!z14 || z17))) {
                                        mi1Var.dismiss();
                                        return;
                                    }
                                    Intent intent = new Intent("com.turbr00t.idm:ACTION_DATA_USAGE_LIMIT_TOGGLE");
                                    if (z20 && !z19) {
                                        intent.putExtra("ext_mobile", isChecked).putExtra("ext_mobile2", eSwitch3.isChecked());
                                    }
                                    if (z22 && !z11) {
                                        intent.putExtra("ext_wifi", isChecked2).putExtra("ext_wifi2", eSwitch5.isChecked());
                                    }
                                    if (z14 && !z17) {
                                        intent.putExtra("ext_wifi_mobile", isChecked3).putExtra("ext_wifi_mobile2", eSwitch6.isChecked());
                                    }
                                    dataUsageDialog2 = dataUsageDialog3;
                                    anonymousClass6 = new kr0(dataUsageDialog3.activity, true) { // from class: acr.browser.lightning.dialog.DataUsageDialog.6
                                        final /* synthetic */ mi1 val$dialog;
                                        final /* synthetic */ Intent val$intent;
                                        final /* synthetic */ DataUsageInfo val$mobileDataInfo1;
                                        final /* synthetic */ v00 val$mobileDataSave;
                                        final /* synthetic */ DataUsageInfo val$wifiDataInfo1;
                                        final /* synthetic */ v00 val$wifiDataSave;
                                        final /* synthetic */ DataUsageInfo val$wifiMobileDataInfo1;
                                        final /* synthetic */ v00 val$wifiMobileDataSave;

                                        /* compiled from: RBMods */
                                        /* renamed from: acr.browser.lightning.dialog.DataUsageDialog$6$1 */
                                        /* loaded from: classes.dex */
                                        public class AnonymousClass1 extends BroadcastReceiver {
                                            final /* synthetic */ CountDownLatch val$countDownLatch;

                                            public AnonymousClass1(CountDownLatch countDownLatch2) {
                                                r2 = countDownLatch2;
                                            }

                                            @Override // android.content.BroadcastReceiver
                                            public void onReceive(Context context, Intent intent) {
                                                try {
                                                    if (getResultCode() == 0) {
                                                        AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                                                        if (r5 != null) {
                                                            ox0 m4567 = d43.m4567(DataUsageDialog.this.activity);
                                                            AnonymousClass6 anonymousClass62 = AnonymousClass6.this;
                                                            DataUsageInfo dataUsageInfo = r5;
                                                            v00 v00Var = r6;
                                                            m4567.getClass();
                                                            ox0.m7832(dataUsageInfo, v00Var);
                                                        }
                                                        AnonymousClass6 anonymousClass63 = AnonymousClass6.this;
                                                        if (r7 != null) {
                                                            ox0 m45672 = d43.m4567(DataUsageDialog.this.activity);
                                                            AnonymousClass6 anonymousClass64 = AnonymousClass6.this;
                                                            DataUsageInfo dataUsageInfo2 = r7;
                                                            v00 v00Var2 = r8;
                                                            m45672.getClass();
                                                            ox0.m7833(dataUsageInfo2, v00Var2);
                                                        }
                                                        AnonymousClass6 anonymousClass65 = AnonymousClass6.this;
                                                        if (r9 != null) {
                                                            ox0 m45673 = d43.m4567(DataUsageDialog.this.activity);
                                                            AnonymousClass6 anonymousClass66 = AnonymousClass6.this;
                                                            DataUsageInfo dataUsageInfo3 = r9;
                                                            v00 v00Var3 = r10;
                                                            m45673.getClass();
                                                            ox0.m7834(dataUsageInfo3, v00Var3);
                                                        }
                                                    }
                                                } catch (Exception unused) {
                                                } catch (Throwable th) {
                                                    r2.countDown();
                                                    throw th;
                                                }
                                                r2.countDown();
                                            }
                                        }

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        public AnonymousClass6(Activity activity, boolean z23, Intent intent2, DataUsageInfo dataUsageInfo42, v00 v00Var72, DataUsageInfo dataUsageInfo52, v00 v00Var52, DataUsageInfo dataUsageInfo62, v00 v00Var62, mi1 mi1Var2) {
                                            super(activity, z23, -1);
                                            r4 = intent2;
                                            r5 = dataUsageInfo42;
                                            r6 = v00Var72;
                                            r7 = dataUsageInfo52;
                                            r8 = v00Var52;
                                            r9 = dataUsageInfo62;
                                            r10 = v00Var62;
                                            r11 = mi1Var2;
                                        }

                                        @Override // i.xg0
                                        public Void doInBackground() {
                                            CountDownLatch countDownLatch2 = new CountDownLatch(1);
                                            DataUsageDialog.this.activity.sendOrderedBroadcast(r4, null, new BroadcastReceiver() { // from class: acr.browser.lightning.dialog.DataUsageDialog.6.1
                                                final /* synthetic */ CountDownLatch val$countDownLatch;

                                                public AnonymousClass1(CountDownLatch countDownLatch22) {
                                                    r2 = countDownLatch22;
                                                }

                                                @Override // android.content.BroadcastReceiver
                                                public void onReceive(Context context, Intent intent2) {
                                                    try {
                                                        if (getResultCode() == 0) {
                                                            AnonymousClass6 anonymousClass62 = AnonymousClass6.this;
                                                            if (r5 != null) {
                                                                ox0 m45672 = d43.m4567(DataUsageDialog.this.activity);
                                                                AnonymousClass6 anonymousClass622 = AnonymousClass6.this;
                                                                DataUsageInfo dataUsageInfo7 = r5;
                                                                v00 v00Var8 = r6;
                                                                m45672.getClass();
                                                                ox0.m7832(dataUsageInfo7, v00Var8);
                                                            }
                                                            AnonymousClass6 anonymousClass63 = AnonymousClass6.this;
                                                            if (r7 != null) {
                                                                ox0 m456722 = d43.m4567(DataUsageDialog.this.activity);
                                                                AnonymousClass6 anonymousClass64 = AnonymousClass6.this;
                                                                DataUsageInfo dataUsageInfo22 = r7;
                                                                v00 v00Var22 = r8;
                                                                m456722.getClass();
                                                                ox0.m7833(dataUsageInfo22, v00Var22);
                                                            }
                                                            AnonymousClass6 anonymousClass65 = AnonymousClass6.this;
                                                            if (r9 != null) {
                                                                ox0 m45673 = d43.m4567(DataUsageDialog.this.activity);
                                                                AnonymousClass6 anonymousClass66 = AnonymousClass6.this;
                                                                DataUsageInfo dataUsageInfo32 = r9;
                                                                v00 v00Var32 = r10;
                                                                m45673.getClass();
                                                                ox0.m7834(dataUsageInfo32, v00Var32);
                                                            }
                                                        }
                                                    } catch (Exception unused) {
                                                    } catch (Throwable th) {
                                                        r2.countDown();
                                                        throw th;
                                                    }
                                                    r2.countDown();
                                                }
                                            }, null, 0, null, null);
                                            countDownLatch22.await();
                                            return null;
                                        }

                                        @Override // i.kr0, i.xg0
                                        public void onPostExecute(Void r1) {
                                            super.onPostExecute(r1);
                                            r11.dismiss();
                                        }
                                    };
                                } else {
                                    Intent intent2 = new Intent("com.turbr00t.idm:ACTION_DATA_USAGE_LIMIT_CHANGE");
                                    intent2.putExtra("sid", atomicBoolean2.get() ? sb.toString() : d43.m4567(dataUsageDialog3.activity).f11320).putExtra("ediv", eSwitch7.isChecked());
                                    if (dataUsageInfo42 != null) {
                                        intent2.putExtra("ext_mobile", ((y92) p7.m8078().f11545).m10100(dataUsageInfo42));
                                    }
                                    if (dataUsageInfo52 != null) {
                                        intent2.putExtra("ext_wifi", ((y92) p7.m8078().f11545).m10100(dataUsageInfo52));
                                    }
                                    if (dataUsageInfo62 != null) {
                                        intent2.putExtra("ext_wifi_mobile", ((y92) p7.m8078().f11545).m10100(dataUsageInfo62));
                                    }
                                    dataUsageDialog2 = dataUsageDialog3;
                                    anonymousClass6 = new kr0(dataUsageDialog3.activity, true) { // from class: acr.browser.lightning.dialog.DataUsageDialog.5
                                        final /* synthetic */ mi1 val$dialog;
                                        final /* synthetic */ Intent val$intent;
                                        final /* synthetic */ DataUsageInfo val$mobileDataInfo1;
                                        final /* synthetic */ v00 val$mobileDataSave;
                                        final /* synthetic */ DataUsageInfo val$wifiDataInfo1;
                                        final /* synthetic */ v00 val$wifiDataSave;
                                        final /* synthetic */ DataUsageInfo val$wifiMobileDataInfo1;
                                        final /* synthetic */ v00 val$wifiMobileDataSave;

                                        /* compiled from: RBMods */
                                        /* renamed from: acr.browser.lightning.dialog.DataUsageDialog$5$1 */
                                        /* loaded from: classes.dex */
                                        public class AnonymousClass1 extends BroadcastReceiver {
                                            final /* synthetic */ CountDownLatch val$countDownLatch;

                                            public AnonymousClass1(CountDownLatch countDownLatch2) {
                                                r2 = countDownLatch2;
                                            }

                                            @Override // android.content.BroadcastReceiver
                                            public void onReceive(Context context, Intent intent) {
                                                try {
                                                    if (getResultCode() == 0) {
                                                        AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                                                        if (r5 != null) {
                                                            ox0 m4567 = d43.m4567(DataUsageDialog.this.activity);
                                                            AnonymousClass5 anonymousClass52 = AnonymousClass5.this;
                                                            DataUsageInfo dataUsageInfo = r5;
                                                            v00 v00Var = r6;
                                                            m4567.getClass();
                                                            ox0.m7832(dataUsageInfo, v00Var);
                                                        }
                                                        AnonymousClass5 anonymousClass53 = AnonymousClass5.this;
                                                        if (r7 != null) {
                                                            ox0 m45672 = d43.m4567(DataUsageDialog.this.activity);
                                                            AnonymousClass5 anonymousClass54 = AnonymousClass5.this;
                                                            DataUsageInfo dataUsageInfo2 = r7;
                                                            v00 v00Var2 = r8;
                                                            m45672.getClass();
                                                            ox0.m7833(dataUsageInfo2, v00Var2);
                                                        }
                                                        AnonymousClass5 anonymousClass55 = AnonymousClass5.this;
                                                        if (r9 != null) {
                                                            ox0 m45673 = d43.m4567(DataUsageDialog.this.activity);
                                                            AnonymousClass5 anonymousClass56 = AnonymousClass5.this;
                                                            DataUsageInfo dataUsageInfo3 = r9;
                                                            v00 v00Var3 = r10;
                                                            m45673.getClass();
                                                            ox0.m7834(dataUsageInfo3, v00Var3);
                                                        }
                                                    }
                                                } catch (Exception unused) {
                                                } catch (Throwable th) {
                                                    r2.countDown();
                                                    throw th;
                                                }
                                                r2.countDown();
                                            }
                                        }

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        public AnonymousClass5(Activity activity, boolean z23, Intent intent22, DataUsageInfo dataUsageInfo42, v00 v00Var32, DataUsageInfo dataUsageInfo52, v00 v00Var42, DataUsageInfo dataUsageInfo62, v00 v00Var8, mi1 mi1Var2) {
                                            super(activity, z23, -1);
                                            r4 = intent22;
                                            r5 = dataUsageInfo42;
                                            r6 = v00Var32;
                                            r7 = dataUsageInfo52;
                                            r8 = v00Var42;
                                            r9 = dataUsageInfo62;
                                            r10 = v00Var8;
                                            r11 = mi1Var2;
                                        }

                                        @Override // i.xg0
                                        public Void doInBackground() {
                                            CountDownLatch countDownLatch2 = new CountDownLatch(1);
                                            DataUsageDialog.this.activity.sendOrderedBroadcast(r4, null, new BroadcastReceiver() { // from class: acr.browser.lightning.dialog.DataUsageDialog.5.1
                                                final /* synthetic */ CountDownLatch val$countDownLatch;

                                                public AnonymousClass1(CountDownLatch countDownLatch22) {
                                                    r2 = countDownLatch22;
                                                }

                                                @Override // android.content.BroadcastReceiver
                                                public void onReceive(Context context, Intent intent3) {
                                                    try {
                                                        if (getResultCode() == 0) {
                                                            AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                                                            if (r5 != null) {
                                                                ox0 m45672 = d43.m4567(DataUsageDialog.this.activity);
                                                                AnonymousClass5 anonymousClass52 = AnonymousClass5.this;
                                                                DataUsageInfo dataUsageInfo7 = r5;
                                                                v00 v00Var8 = r6;
                                                                m45672.getClass();
                                                                ox0.m7832(dataUsageInfo7, v00Var8);
                                                            }
                                                            AnonymousClass5 anonymousClass53 = AnonymousClass5.this;
                                                            if (r7 != null) {
                                                                ox0 m456722 = d43.m4567(DataUsageDialog.this.activity);
                                                                AnonymousClass5 anonymousClass54 = AnonymousClass5.this;
                                                                DataUsageInfo dataUsageInfo22 = r7;
                                                                v00 v00Var22 = r8;
                                                                m456722.getClass();
                                                                ox0.m7833(dataUsageInfo22, v00Var22);
                                                            }
                                                            AnonymousClass5 anonymousClass55 = AnonymousClass5.this;
                                                            if (r9 != null) {
                                                                ox0 m45673 = d43.m4567(DataUsageDialog.this.activity);
                                                                AnonymousClass5 anonymousClass56 = AnonymousClass5.this;
                                                                DataUsageInfo dataUsageInfo32 = r9;
                                                                v00 v00Var32 = r10;
                                                                m45673.getClass();
                                                                ox0.m7834(dataUsageInfo32, v00Var32);
                                                            }
                                                        }
                                                    } catch (Exception unused) {
                                                    } catch (Throwable th) {
                                                        r2.countDown();
                                                        throw th;
                                                    }
                                                    r2.countDown();
                                                }
                                            }, null, 0, null, null);
                                            countDownLatch22.await();
                                            return null;
                                        }

                                        @Override // i.kr0, i.xg0
                                        public void onPostExecute(Void r1) {
                                            super.onPostExecute(r1);
                                            r11.dismiss();
                                        }
                                    };
                                }
                                anonymousClass6.execute();
                                return;
                            } catch (Throwable th) {
                                th = th;
                                dataUsageDialog3 = dataUsageDialog2;
                                d43.m4315(dataUsageDialog3.activity, th.getMessage(), 1);
                                return;
                            }
                        }
                    } else {
                        z11 = z10;
                        if (m44993 <= 0) {
                            if (isChecked3) {
                                EditText editText15 = editText13 == null ? editText6 : editText13;
                                MyAppCompatActivity myAppCompatActivity9 = dataUsageDialog3.activity;
                                editText6.setError(myAppCompatActivity9.getString(R.string.please_enter_valid_x, myAppCompatActivity9.getString(R.string.number).toLowerCase(dataUsageDialog3.activity.getResources().getConfiguration().locale)));
                                editText11 = editText15;
                            } else {
                                editText11 = editText13;
                            }
                            editText10 = editText11;
                            z12 = true;
                        } else {
                            editText10 = editText13;
                            z12 = false;
                        }
                        if (m42473 <= 0) {
                            if (isChecked3) {
                                if (editText10 == null) {
                                    editText10 = editText7;
                                }
                                MyAppCompatActivity myAppCompatActivity10 = dataUsageDialog3.activity;
                                editText7.setError(myAppCompatActivity10.getString(R.string.please_enter_valid_x, myAppCompatActivity10.getString(R.string.number).toLowerCase(dataUsageDialog3.activity.getResources().getConfiguration().locale)));
                            }
                            z12 = true;
                        }
                    }
                    z13 = true;
                    z14 = false;
                    if (editText10 != null) {
                    }
                }
            } else {
                str = "W";
                if (m4499 > 0) {
                    z3 = false;
                } else if (isChecked) {
                    MyAppCompatActivity myAppCompatActivity11 = dataUsageDialog3.activity;
                    editText12.setError(myAppCompatActivity11.getString(R.string.please_enter_valid_x, myAppCompatActivity11.getString(R.string.number).toLowerCase(dataUsageDialog3.activity.getResources().getConfiguration().locale)));
                    z4 = true;
                    if (m4247 > 0) {
                        if (isChecked) {
                            if (editText12 == null) {
                                editText12 = editText3;
                            }
                            MyAppCompatActivity myAppCompatActivity12 = dataUsageDialog3.activity;
                            editText3.setError(myAppCompatActivity12.getString(R.string.please_enter_valid_x, myAppCompatActivity12.getString(R.string.number).toLowerCase(dataUsageDialog3.activity.getResources().getConfiguration().locale)));
                        }
                        editText8 = editText12;
                        z5 = true;
                    } else {
                        boolean z23 = z4;
                        editText8 = editText12;
                        z5 = z23;
                    }
                } else {
                    z3 = true;
                }
                z4 = z3;
                editText12 = null;
                if (m4247 > 0) {
                }
            }
            z6 = false;
            z7 = true;
            boolean isChecked22 = eSwitch4.isChecked();
            boolean z192 = z5;
            boolean z202 = z6;
            int m449922 = d43.m4499(0, editText4.getText());
            boolean z212 = z7;
            String str32 = str2;
            long m424722 = d43.m4247(editText5.getText(), 0L);
            if (atomicInteger2.get() != 2) {
            }
            if (dataUsageInfo2 == null) {
            }
            boolean isChecked32 = eSwitch2.isChecked();
            DataUsageDialog dataUsageDialog42 = r3;
            boolean z222 = z9;
            int m449932 = d43.m4499(0, editText6.getText());
            EditText editText132 = editText9;
            long m424732 = d43.m4247(editText7.getText(), 0L);
            if (atomicInteger3.get() != 2) {
            }
            if (dataUsageInfo3 == null) {
            }
            z13 = true;
            z14 = false;
            if (editText10 != null) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public /* synthetic */ void lambda$show$2(AtomicReference atomicReference, View view) {
        try {
            if (d43.m4655(this.activity, "idm.app.mobiledatausageplugin")) {
                Intent intent = new Intent();
                intent.setComponent(new ComponentName("idm.app.mobiledatausageplugin", "idm.app.mobiledatausageplugin.MainActivity"));
                intent.putExtra(EXTRA_PERMISSION_TITLE, this.activity.getString(R.string.information));
                intent.putExtra(EXTRA_PERMISSION_MESSAGE, this.activity.getString(R.string.read_phone_state_permission_required));
                intent.putExtra(EXTRA_PERMISSION_POSITIVE, this.activity.getString(R.string.action_yes));
                intent.putExtra(EXTRA_PERMISSION_NEGATIVE, this.activity.getString(R.string.action_no));
                this.activity.startActivityForResult(intent, 146);
            } else {
                ei1 title = new ei1(this.activity).canceledOnTouchOutside(false).title(R.string.information);
                MyAppCompatActivity myAppCompatActivity = this.activity;
                title.content(myAppCompatActivity.getBoldString(R.string.x_app_not_installed_install_from_play_store, myAppCompatActivity.getString(R.string.mobile_data_usage_plugin))).negativeText(R.string.action_no).positiveText(R.string.action_yes).onPositive(new s00(this, 0)).show();
            }
        } catch (Throwable th) {
            showMessage((mi1) atomicReference.get(), th.getMessage());
        }
    }

    public static /* synthetic */ void lambda$show$20(DialogInterface dialogInterface) {
        ((mi1) dialogInterface).m7293(m30.f9339).setVisibility(8);
    }

    public /* synthetic */ void lambda$show$21(TextView textView, AtomicBoolean atomicBoolean, TextView textView2, View view, TextView textView3, EditText editText, TextView textView4, View view2, TextView textView5, EditText editText2, TextView textView6, View view3, TextView textView7, EditText editText3, AtomicReference atomicReference, boolean z, mi1 mi1Var, View view4) {
        enableEditMode(textView, atomicBoolean, textView2, view, textView3, editText, textView4, view2, textView5, editText2, textView6, view3, textView7, editText3);
        if (atomicReference.get() != null) {
            if (!z) {
                ((mi1) atomicReference.get()).m7293(m30.f9336).setText(R.string.action_save);
                ((mi1) atomicReference.get()).m7293(m30.f9339).setVisibility(0);
            }
            ((mi1) atomicReference.get()).m7291();
        }
    }

    public /* synthetic */ void lambda$show$3(TextView textView, TextView textView2, View view, TextView textView3, EditText editText, AtomicBoolean atomicBoolean, CompoundButton compoundButton, boolean z) {
        if (z) {
            enableEditMode(textView, null, textView2, view, textView3, editText);
        } else {
            if (atomicBoolean.get()) {
                return;
            }
            hideViews(textView2, view, textView3, editText);
        }
    }

    public /* synthetic */ void lambda$show$4(TextView textView, TextView textView2, View view, TextView textView3, EditText editText, AtomicBoolean atomicBoolean, CompoundButton compoundButton, boolean z) {
        if (z) {
            enableEditMode(textView, null, textView2, view, textView3, editText);
        } else {
            if (atomicBoolean.get()) {
                return;
            }
            hideViews(textView2, view, textView3, editText);
        }
    }

    public /* synthetic */ void lambda$show$5(TextView textView, TextView textView2, View view, TextView textView3, EditText editText, AtomicBoolean atomicBoolean, CompoundButton compoundButton, boolean z) {
        if (z) {
            enableEditMode(textView, null, textView2, view, textView3, editText);
        } else {
            if (atomicBoolean.get()) {
                return;
            }
            hideViews(textView2, view, textView3, editText);
        }
    }

    public /* synthetic */ void lambda$show$6(TextView textView, AtomicBoolean atomicBoolean, TextView textView2, View view, TextView textView3, EditText editText, TextView textView4, View view2, TextView textView5, EditText editText2, TextView textView6, View view3, TextView textView7, EditText editText3, CompoundButton compoundButton, boolean z) {
        enableEditMode(textView, atomicBoolean, textView2, view, textView3, editText, textView4, view2, textView5, editText2, textView6, view3, textView7, editText3);
    }

    public /* synthetic */ void lambda$show$7(DataUsageInfo dataUsageInfo, TextView textView, TextView textView2, TextView textView3, mi1 mi1Var, m30 m30Var) {
        new kr0(this.activity, true) { // from class: acr.browser.lightning.dialog.DataUsageDialog.1
            final /* synthetic */ DataUsageInfo val$mobileDataUsageInfo;
            final /* synthetic */ TextView val$mobile_data_current_session_data_usage;
            final /* synthetic */ TextView val$mobile_data_current_session_end_time;
            final /* synthetic */ TextView val$mobile_data_current_session_start_time;

            /* compiled from: RBMods */
            /* renamed from: acr.browser.lightning.dialog.DataUsageDialog$1$1 */
            /* loaded from: classes.dex */
            public class C00101 extends BroadcastReceiver {
                final /* synthetic */ CountDownLatch val$countDownLatch;

                public C00101(CountDownLatch countDownLatch2) {
                    r2 = countDownLatch2;
                }

                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    try {
                        int resultCode = getResultCode();
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        if (resultCode == 0) {
                            r4.resetSession();
                            ox0 m4567 = d43.m4567(DataUsageDialog.this.activity);
                            DataUsageInfo dataUsageInfo = r4;
                            v00 v00Var = v00.f14938;
                            m4567.getClass();
                            ox0.m7832(dataUsageInfo, v00Var);
                        } else {
                            r4.resetSession();
                        }
                    } catch (Exception unused) {
                    } catch (Throwable th) {
                        r2.countDown();
                        throw th;
                    }
                    r2.countDown();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Activity activity, boolean z, DataUsageInfo dataUsageInfo2, TextView textView4, TextView textView22, TextView textView32) {
                super(activity, z, -1);
                r4 = dataUsageInfo2;
                r5 = textView4;
                r6 = textView22;
                r7 = textView32;
            }

            @Override // i.xg0
            public Void doInBackground() {
                CountDownLatch countDownLatch2 = new CountDownLatch(1);
                DataUsageDialog.this.activity.sendOrderedBroadcast(new Intent("com.turbr00t.idm:ACTION_DATA_USAGE_LIMIT_RESET").putExtra("ext_mobile", true), null, new BroadcastReceiver() { // from class: acr.browser.lightning.dialog.DataUsageDialog.1.1
                    final /* synthetic */ CountDownLatch val$countDownLatch;

                    public C00101(CountDownLatch countDownLatch22) {
                        r2 = countDownLatch22;
                    }

                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        try {
                            int resultCode = getResultCode();
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            if (resultCode == 0) {
                                r4.resetSession();
                                ox0 m4567 = d43.m4567(DataUsageDialog.this.activity);
                                DataUsageInfo dataUsageInfo2 = r4;
                                v00 v00Var = v00.f14938;
                                m4567.getClass();
                                ox0.m7832(dataUsageInfo2, v00Var);
                            } else {
                                r4.resetSession();
                            }
                        } catch (Exception unused) {
                        } catch (Throwable th) {
                            r2.countDown();
                            throw th;
                        }
                        r2.countDown();
                    }
                }, null, 0, null, null);
                countDownLatch22.await();
                SystemClock.sleep(500L);
                DataUsageInfo dataUsageInfo2 = r4;
                d43.m4567(DataUsageDialog.this.activity).getClass();
                dataUsageInfo2.copySessionDetails(ox0.m7826());
                return null;
            }

            @Override // i.kr0, i.xg0
            public void onPostExecute(Void r4) {
                super.onPostExecute(r4);
                DataUsageDialog.this.setCurrentSessionDetails(r4, r5, r6, r7);
            }
        }.execute();
    }

    public /* synthetic */ void lambda$show$8(DataUsageInfo dataUsageInfo, TextView textView, TextView textView2, TextView textView3, View view) {
        ei1 title = new ei1(this.activity).title(R.string.confirm);
        MyAppCompatActivity myAppCompatActivity = this.activity;
        title.content(d43.m4451(myAppCompatActivity, R.string.q_reset_data_usage, myAppCompatActivity.getString(R.string.mobile_data))).positiveText(R.string.action_yes).negativeText(R.string.action_no).onPositive(new r00(this, dataUsageInfo, textView, textView2, textView3, 0)).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.content.Context] */
    public void setCurrentSessionDetails(DataUsageInfo dataUsageInfo, TextView textView, TextView textView2, TextView textView3) {
        String str;
        if (dataUsageInfo.getSessionStartTime() > 0) {
            MyAppCompatActivity myAppCompatActivity = this.activity;
            ?? r4 = d43.f4112;
            if (myAppCompatActivity == null) {
                myAppCompatActivity = r4;
            }
            textView.setText((DateFormat.is24HourFormat(myAppCompatActivity) ? d43.f4218 : d43.f4209).format(d43.m4493(dataUsageInfo.getSessionStartTime()).getTime()));
        } else {
            textView.setText("-");
        }
        if (dataUsageInfo.getSessionEndTime() > 0) {
            MyAppCompatActivity myAppCompatActivity2 = this.activity;
            ?? r8 = d43.f4112;
            if (myAppCompatActivity2 == null) {
                myAppCompatActivity2 = r8;
            }
            textView2.setText((DateFormat.is24HourFormat(myAppCompatActivity2) ? d43.f4218 : d43.f4209).format(d43.m4493(dataUsageInfo.getSessionEndTime()).getTime()));
        } else {
            textView2.setText("-");
        }
        if (dataUsageInfo.getLimitMB() > 0) {
            long limitMB = dataUsageInfo.getLimitMB() << 20;
            ?? sb = new StringBuilder();
            sb.append(d43.m4674(dataUsageInfo.getSessionDataUsage(), false));
            sb.append(" / ");
            sb.append(d43.m4674(limitMB, false));
            sb.append(" (");
            sb.append((dataUsageInfo.getSessionDataUsage() * 100) / limitMB);
            sb.append("%)");
            str = sb;
        } else {
            str = d43.m4674(dataUsageInfo.getSessionDataUsage(), false);
        }
        textView3.setText(str);
    }

    private void showMessage(mi1 mi1Var, CharSequence charSequence) {
        if (mi1Var != null) {
            try {
                he0.m5796(mi1Var.f9645, charSequence, 5000).show();
                return;
            } catch (Throwable unused) {
            }
        }
        d43.m4315(this.activity, charSequence, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x05d2 A[Catch: all -> 0x0887, TryCatch #1 {all -> 0x0887, blocks: (B:3:0x0003, B:8:0x003b, B:24:0x04e6, B:25:0x05b3, B:27:0x05d2, B:28:0x0686, B:30:0x06a6, B:31:0x0735, B:33:0x0772, B:36:0x077f, B:39:0x0791, B:42:0x0802, B:43:0x080b, B:46:0x0852, B:47:0x0873, B:55:0x06b6, B:57:0x06dd, B:58:0x06fb, B:60:0x070d, B:62:0x0728, B:63:0x06e4, B:65:0x06ee, B:66:0x06f5, B:67:0x05ee, B:69:0x0619, B:70:0x0647, B:72:0x0658, B:74:0x0678, B:75:0x0626, B:77:0x0632, B:78:0x063d, B:79:0x0506, B:81:0x0531, B:82:0x055b, B:84:0x056c, B:86:0x059c, B:87:0x053d, B:89:0x0549, B:90:0x0552, B:97:0x0454), top: B:2:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x06a6 A[Catch: all -> 0x0887, TryCatch #1 {all -> 0x0887, blocks: (B:3:0x0003, B:8:0x003b, B:24:0x04e6, B:25:0x05b3, B:27:0x05d2, B:28:0x0686, B:30:0x06a6, B:31:0x0735, B:33:0x0772, B:36:0x077f, B:39:0x0791, B:42:0x0802, B:43:0x080b, B:46:0x0852, B:47:0x0873, B:55:0x06b6, B:57:0x06dd, B:58:0x06fb, B:60:0x070d, B:62:0x0728, B:63:0x06e4, B:65:0x06ee, B:66:0x06f5, B:67:0x05ee, B:69:0x0619, B:70:0x0647, B:72:0x0658, B:74:0x0678, B:75:0x0626, B:77:0x0632, B:78:0x063d, B:79:0x0506, B:81:0x0531, B:82:0x055b, B:84:0x056c, B:86:0x059c, B:87:0x053d, B:89:0x0549, B:90:0x0552, B:97:0x0454), top: B:2:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x078c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0800  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0870  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0790  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x06b6 A[Catch: all -> 0x0887, TryCatch #1 {all -> 0x0887, blocks: (B:3:0x0003, B:8:0x003b, B:24:0x04e6, B:25:0x05b3, B:27:0x05d2, B:28:0x0686, B:30:0x06a6, B:31:0x0735, B:33:0x0772, B:36:0x077f, B:39:0x0791, B:42:0x0802, B:43:0x080b, B:46:0x0852, B:47:0x0873, B:55:0x06b6, B:57:0x06dd, B:58:0x06fb, B:60:0x070d, B:62:0x0728, B:63:0x06e4, B:65:0x06ee, B:66:0x06f5, B:67:0x05ee, B:69:0x0619, B:70:0x0647, B:72:0x0658, B:74:0x0678, B:75:0x0626, B:77:0x0632, B:78:0x063d, B:79:0x0506, B:81:0x0531, B:82:0x055b, B:84:0x056c, B:86:0x059c, B:87:0x053d, B:89:0x0549, B:90:0x0552, B:97:0x0454), top: B:2:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x05ee A[Catch: all -> 0x0887, TryCatch #1 {all -> 0x0887, blocks: (B:3:0x0003, B:8:0x003b, B:24:0x04e6, B:25:0x05b3, B:27:0x05d2, B:28:0x0686, B:30:0x06a6, B:31:0x0735, B:33:0x0772, B:36:0x077f, B:39:0x0791, B:42:0x0802, B:43:0x080b, B:46:0x0852, B:47:0x0873, B:55:0x06b6, B:57:0x06dd, B:58:0x06fb, B:60:0x070d, B:62:0x0728, B:63:0x06e4, B:65:0x06ee, B:66:0x06f5, B:67:0x05ee, B:69:0x0619, B:70:0x0647, B:72:0x0658, B:74:0x0678, B:75:0x0626, B:77:0x0632, B:78:0x063d, B:79:0x0506, B:81:0x0531, B:82:0x055b, B:84:0x056c, B:86:0x059c, B:87:0x053d, B:89:0x0549, B:90:0x0552, B:97:0x0454), top: B:2:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0506 A[Catch: all -> 0x0887, TryCatch #1 {all -> 0x0887, blocks: (B:3:0x0003, B:8:0x003b, B:24:0x04e6, B:25:0x05b3, B:27:0x05d2, B:28:0x0686, B:30:0x06a6, B:31:0x0735, B:33:0x0772, B:36:0x077f, B:39:0x0791, B:42:0x0802, B:43:0x080b, B:46:0x0852, B:47:0x0873, B:55:0x06b6, B:57:0x06dd, B:58:0x06fb, B:60:0x070d, B:62:0x0728, B:63:0x06e4, B:65:0x06ee, B:66:0x06f5, B:67:0x05ee, B:69:0x0619, B:70:0x0647, B:72:0x0658, B:74:0x0678, B:75:0x0626, B:77:0x0632, B:78:0x063d, B:79:0x0506, B:81:0x0531, B:82:0x055b, B:84:0x056c, B:86:0x059c, B:87:0x053d, B:89:0x0549, B:90:0x0552, B:97:0x0454), top: B:2:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void show() {
        MaterialBetterSpinner materialBetterSpinner;
        MaterialBetterSpinner materialBetterSpinner2;
        MaterialBetterSpinner materialBetterSpinner3;
        rh1 rh1Var;
        rh1 rh1Var2;
        rh1 rh1Var3;
        View view;
        final EditText editText;
        View view2;
        Button button;
        TextView textView;
        TextView textView2;
        TextView textView3;
        ESwitch eSwitch;
        ESwitch eSwitch2;
        final TextView textView4;
        final View view3;
        EditText editText2;
        TextView textView5;
        final EditText editText3;
        View view4;
        Button button2;
        TextView textView6;
        TextView textView7;
        TextView textView8;
        ESwitch eSwitch3;
        ESwitch eSwitch4;
        EditText editText4;
        View view5;
        Button button3;
        TextView textView9;
        TextView textView10;
        TextView textView11;
        ESwitch eSwitch5;
        final AtomicBoolean atomicBoolean;
        DataUsageInfo dataUsageInfo;
        DataUsageInfo dataUsageInfo2;
        DataUsageInfo dataUsageInfo3;
        final TextView textView12;
        EditText editText5;
        TextView textView13;
        final AtomicBoolean atomicBoolean2;
        final boolean z;
        StringBuilder sb;
        final View view6;
        ESwitch eSwitch6;
        final TextView textView14;
        final EditText editText6;
        DataUsageInfo dataUsageInfo4;
        final AtomicBoolean atomicBoolean3;
        TextView textView15;
        ESwitch eSwitch7;
        ESwitch eSwitch8;
        String str;
        int i2;
        AtomicInteger atomicInteger;
        final DataUsageInfo dataUsageInfo5;
        String str2;
        EditText editText7;
        TextView textView16;
        String str3;
        final ESwitch eSwitch9;
        final int i3;
        AtomicInteger atomicInteger2;
        ESwitch eSwitch10;
        final AtomicInteger atomicInteger3;
        final DataUsageInfo dataUsageInfo6;
        EditText editText8;
        String str4;
        AtomicInteger atomicInteger4;
        AtomicInteger atomicInteger5;
        DataUsageInfo dataUsageInfo7;
        ESwitch eSwitch11;
        View view7;
        String str5;
        final AtomicInteger atomicInteger6;
        final DataUsageInfo dataUsageInfo8;
        AtomicInteger atomicInteger7;
        ESwitch eSwitch12;
        final AtomicInteger atomicInteger8;
        ei1 ei1Var;
        AtomicReference atomicReference;
        rh1 rh1Var4;
        rh1 rh1Var5;
        ESwitch eSwitch13;
        ESwitch eSwitch14;
        EditText editText9;
        View view8;
        ESwitch eSwitch15;
        TextView textView17;
        EditText editText10;
        DataUsageDialog dataUsageDialog = this;
        try {
            final AtomicReference atomicReference2 = new AtomicReference();
            d43.m4567(dataUsageDialog.activity).getClass();
            DataUsageInfo m7826 = ox0.m7826();
            d43.m4567(dataUsageDialog.activity).getClass();
            DataUsageInfo m7829 = ox0.m7829();
            d43.m4567(dataUsageDialog.activity).getClass();
            DataUsageInfo m7830 = ox0.m7830();
            boolean z2 = (m7826 == null && m7829 == null && m7830 == null) ? false : true;
            final AtomicBoolean atomicBoolean4 = new AtomicBoolean(!z2);
            View inflate = dataUsageDialog.activity.getLayoutInflater().inflate(R.layout.dialog_data_usage_limit, (ViewGroup) null);
            final TextView textView18 = (TextView) inflate.findViewById(R.id.note_data_usage_limit);
            AtomicBoolean atomicBoolean5 = new AtomicBoolean(false);
            boolean z3 = d43.m4567(dataUsageDialog.activity).f11321;
            StringBuilder sb2 = new StringBuilder(d43.m4429(d43.m4567(dataUsageDialog.activity).f11320));
            final ESwitch eSwitch16 = (ESwitch) inflate.findViewById(R.id.use_data_entire_device);
            MyAppCompatActivity myAppCompatActivity = dataUsageDialog.activity;
            eSwitch16.setText(myAppCompatActivity.getString(R.string.count_data_all_apps, myAppCompatActivity.getString(R.string.my_app_name)));
            eSwitch16.setChecked(z3);
            final EditText editText11 = (EditText) inflate.findViewById(R.id.subscriber_id);
            inflate.findViewById(R.id.subscriber_id_layout).setVisibility(8);
            textView18.setText(R.string.note_data_usage_limit);
            ESwitch eSwitch17 = (ESwitch) inflate.findViewById(R.id.mobile_data);
            ESwitch eSwitch18 = (ESwitch) inflate.findViewById(R.id.mobile_data_include_upload);
            TextView textView19 = (TextView) inflate.findViewById(R.id.mobile_data_interval_label);
            View findViewById = inflate.findViewById(R.id.mobile_data_interval_layout);
            EditText editText12 = (EditText) inflate.findViewById(R.id.mobile_data_interval);
            MaterialBetterSpinner materialBetterSpinner4 = (MaterialBetterSpinner) inflate.findViewById(R.id.mobile_data_interval_type);
            TextView textView20 = (TextView) inflate.findViewById(R.id.mobile_data_limit_label);
            final EditText editText13 = (EditText) inflate.findViewById(R.id.mobile_data_limit);
            View findViewById2 = inflate.findViewById(R.id.mobile_data_current_session);
            Button button4 = (Button) inflate.findViewById(R.id.mobile_data_current_session_reset);
            TextView textView21 = (TextView) inflate.findViewById(R.id.mobile_data_current_session_start_time);
            TextView textView22 = (TextView) inflate.findViewById(R.id.mobile_data_current_session_end_time);
            TextView textView23 = (TextView) inflate.findViewById(R.id.mobile_data_current_session_data_usage);
            ESwitch eSwitch19 = (ESwitch) inflate.findViewById(R.id.wifi_data);
            ESwitch eSwitch20 = (ESwitch) inflate.findViewById(R.id.wifi_data_include_upload);
            final TextView textView24 = (TextView) inflate.findViewById(R.id.wifi_data_interval_label);
            final View findViewById3 = inflate.findViewById(R.id.wifi_data_interval_layout);
            EditText editText14 = (EditText) inflate.findViewById(R.id.wifi_data_interval);
            MaterialBetterSpinner materialBetterSpinner5 = (MaterialBetterSpinner) inflate.findViewById(R.id.wifi_data_interval_type);
            final TextView textView25 = textView20;
            final TextView textView26 = (TextView) inflate.findViewById(R.id.wifi_data_limit_label);
            final EditText editText15 = (EditText) inflate.findViewById(R.id.wifi_data_limit);
            View findViewById4 = inflate.findViewById(R.id.wifi_data_current_session);
            Button button5 = (Button) inflate.findViewById(R.id.wifi_data_current_session_reset);
            TextView textView27 = (TextView) inflate.findViewById(R.id.wifi_data_current_session_start_time);
            TextView textView28 = (TextView) inflate.findViewById(R.id.wifi_data_current_session_end_time);
            TextView textView29 = (TextView) inflate.findViewById(R.id.wifi_data_current_session_data_usage);
            ESwitch eSwitch21 = (ESwitch) inflate.findViewById(R.id.wifi_mobile_data);
            ESwitch eSwitch22 = (ESwitch) inflate.findViewById(R.id.wifi_mobile_data_include_upload);
            final TextView textView30 = (TextView) inflate.findViewById(R.id.wifi_mobile_data_interval_label);
            final View findViewById5 = inflate.findViewById(R.id.wifi_mobile_data_interval_layout);
            EditText editText16 = (EditText) inflate.findViewById(R.id.wifi_mobile_data_interval);
            MaterialBetterSpinner materialBetterSpinner6 = (MaterialBetterSpinner) inflate.findViewById(R.id.wifi_mobile_data_interval_type);
            ESwitch eSwitch23 = eSwitch17;
            final TextView textView31 = (TextView) inflate.findViewById(R.id.wifi_mobile_data_limit_label);
            final EditText editText17 = (EditText) inflate.findViewById(R.id.wifi_mobile_data_limit);
            View findViewById6 = inflate.findViewById(R.id.wifi_mobile_data_current_session);
            Button button6 = (Button) inflate.findViewById(R.id.wifi_mobile_data_current_session_reset);
            TextView textView32 = (TextView) inflate.findViewById(R.id.wifi_mobile_data_current_session_start_time);
            TextView textView33 = (TextView) inflate.findViewById(R.id.wifi_mobile_data_current_session_end_time);
            TextView textView34 = (TextView) inflate.findViewById(R.id.wifi_mobile_data_current_session_data_usage);
            final TextView textView35 = textView19;
            String[] strArr = {dataUsageDialog.activity.getString(R.string.hour), dataUsageDialog.activity.getString(R.string.day), dataUsageDialog.activity.getString(R.string.week)};
            MyAppCompatActivity myAppCompatActivity2 = dataUsageDialog.activity;
            final View view9 = findViewById;
            rh1 rh1Var6 = new rh1(myAppCompatActivity2, d43.m4567(myAppCompatActivity2.getApplicationContext()).m7854(null), strArr);
            MyAppCompatActivity myAppCompatActivity3 = dataUsageDialog.activity;
            rh1 rh1Var7 = new rh1(myAppCompatActivity3, d43.m4567(myAppCompatActivity3.getApplicationContext()).m7854(null), strArr);
            MyAppCompatActivity myAppCompatActivity4 = dataUsageDialog.activity;
            try {
                rh1 rh1Var8 = new rh1(myAppCompatActivity4, d43.m4567(myAppCompatActivity4.getApplicationContext()).m7854(null), strArr);
                materialBetterSpinner4.setAdapter(rh1Var6);
                materialBetterSpinner5.setAdapter(rh1Var7);
                materialBetterSpinner6.setAdapter(rh1Var8);
                if (!atomicBoolean4.get()) {
                    textView18.setVisibility(8);
                    if (z2) {
                        if (m7826 == null) {
                            final int i4 = 2;
                            materialBetterSpinner2 = materialBetterSpinner6;
                            materialBetterSpinner = materialBetterSpinner5;
                            materialBetterSpinner3 = materialBetterSpinner4;
                            rh1Var = rh1Var6;
                            rh1Var4 = rh1Var7;
                            rh1Var5 = rh1Var8;
                            view2 = findViewById2;
                            button = button4;
                            textView = textView21;
                            textView2 = textView22;
                            textView3 = textView23;
                            eSwitch13 = eSwitch19;
                            eSwitch2 = eSwitch20;
                            editText2 = editText14;
                            view4 = findViewById4;
                            button2 = button5;
                            textView6 = textView27;
                            textView7 = textView28;
                            textView8 = textView29;
                            eSwitch4 = eSwitch22;
                            editText4 = editText16;
                            eSwitch14 = eSwitch23;
                            view5 = findViewById6;
                            button3 = button6;
                            textView9 = textView32;
                            textView10 = textView33;
                            textView11 = textView34;
                            eSwitch5 = eSwitch18;
                            atomicBoolean = atomicBoolean4;
                            view8 = inflate;
                            eSwitch15 = eSwitch21;
                            editText9 = editText13;
                            eSwitch14.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: i.n00

                                /* renamed from: ۦۖۨ, reason: contains not printable characters */
                                public final /* synthetic */ DataUsageDialog f9955;

                                {
                                    this.f9955 = this;
                                }

                                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                                public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
                                    int i5 = i4;
                                    EditText editText18 = editText13;
                                    AtomicBoolean atomicBoolean6 = atomicBoolean;
                                    if (i5 == 0) {
                                        this.f9955.lambda$show$4(textView18, textView35, view9, textView25, editText18, atomicBoolean6, compoundButton, z4);
                                        return;
                                    }
                                    DataUsageDialog dataUsageDialog2 = this.f9955;
                                    if (i5 != 1) {
                                        dataUsageDialog2.lambda$show$3(textView18, textView35, view9, textView25, editText18, atomicBoolean6, compoundButton, z4);
                                    } else {
                                        dataUsageDialog2.lambda$show$5(textView18, textView35, view9, textView25, editText18, atomicBoolean6, compoundButton, z4);
                                    }
                                }
                            });
                        } else {
                            materialBetterSpinner = materialBetterSpinner5;
                            materialBetterSpinner2 = materialBetterSpinner6;
                            materialBetterSpinner3 = materialBetterSpinner4;
                            rh1Var = rh1Var6;
                            rh1Var4 = rh1Var7;
                            rh1Var5 = rh1Var8;
                            view2 = findViewById2;
                            button = button4;
                            textView = textView21;
                            textView2 = textView22;
                            textView3 = textView23;
                            eSwitch13 = eSwitch19;
                            eSwitch2 = eSwitch20;
                            editText2 = editText14;
                            view4 = findViewById4;
                            button2 = button5;
                            textView6 = textView27;
                            textView7 = textView28;
                            textView8 = textView29;
                            eSwitch4 = eSwitch22;
                            editText4 = editText16;
                            eSwitch14 = eSwitch23;
                            view5 = findViewById6;
                            button3 = button6;
                            textView9 = textView32;
                            textView10 = textView33;
                            textView11 = textView34;
                            eSwitch5 = eSwitch18;
                            atomicBoolean = atomicBoolean4;
                            editText9 = editText13;
                            view8 = inflate;
                            eSwitch15 = eSwitch21;
                        }
                        if (m7829 == null) {
                            final int i5 = 0;
                            textView17 = textView24;
                            textView5 = textView26;
                            editText10 = editText15;
                            eSwitch23 = eSwitch14;
                            view3 = findViewById3;
                            eSwitch13.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: i.n00

                                /* renamed from: ۦۖۨ, reason: contains not printable characters */
                                public final /* synthetic */ DataUsageDialog f9955;

                                {
                                    this.f9955 = this;
                                }

                                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                                public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
                                    int i52 = i5;
                                    EditText editText18 = editText15;
                                    AtomicBoolean atomicBoolean6 = atomicBoolean;
                                    if (i52 == 0) {
                                        this.f9955.lambda$show$4(textView18, textView24, findViewById3, textView26, editText18, atomicBoolean6, compoundButton, z4);
                                        return;
                                    }
                                    DataUsageDialog dataUsageDialog2 = this.f9955;
                                    if (i52 != 1) {
                                        dataUsageDialog2.lambda$show$3(textView18, textView24, findViewById3, textView26, editText18, atomicBoolean6, compoundButton, z4);
                                    } else {
                                        dataUsageDialog2.lambda$show$5(textView18, textView24, findViewById3, textView26, editText18, atomicBoolean6, compoundButton, z4);
                                    }
                                }
                            });
                        } else {
                            eSwitch23 = eSwitch14;
                            textView17 = textView24;
                            view3 = findViewById3;
                            textView5 = textView26;
                            editText10 = editText15;
                        }
                        if (m7830 == null) {
                            final int i6 = 1;
                            eSwitch15.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: i.n00

                                /* renamed from: ۦۖۨ, reason: contains not printable characters */
                                public final /* synthetic */ DataUsageDialog f9955;

                                {
                                    this.f9955 = this;
                                }

                                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                                public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
                                    int i52 = i6;
                                    EditText editText18 = editText17;
                                    AtomicBoolean atomicBoolean6 = atomicBoolean;
                                    if (i52 == 0) {
                                        this.f9955.lambda$show$4(textView18, textView30, findViewById5, textView31, editText18, atomicBoolean6, compoundButton, z4);
                                        return;
                                    }
                                    DataUsageDialog dataUsageDialog2 = this.f9955;
                                    if (i52 != 1) {
                                        dataUsageDialog2.lambda$show$3(textView18, textView30, findViewById5, textView31, editText18, atomicBoolean6, compoundButton, z4);
                                    } else {
                                        dataUsageDialog2.lambda$show$5(textView18, textView30, findViewById5, textView31, editText18, atomicBoolean6, compoundButton, z4);
                                    }
                                }
                            });
                            dataUsageDialog = this;
                            dataUsageInfo = m7826;
                            dataUsageInfo2 = m7829;
                            rh1Var2 = rh1Var4;
                            dataUsageInfo3 = m7830;
                            rh1Var3 = rh1Var5;
                            view = view8;
                            textView4 = textView17;
                            editText5 = editText12;
                            textView13 = textView18;
                            textView12 = textView30;
                            eSwitch = eSwitch13;
                            atomicBoolean2 = atomicBoolean5;
                            sb = sb2;
                            editText = editText9;
                            eSwitch6 = eSwitch23;
                            view6 = findViewById5;
                            editText6 = editText17;
                            eSwitch3 = eSwitch15;
                            z = z3;
                            editText3 = editText10;
                            textView14 = textView31;
                        } else {
                            eSwitch = eSwitch13;
                            eSwitch3 = eSwitch15;
                            rh1Var2 = rh1Var4;
                            rh1Var3 = rh1Var5;
                            view = view8;
                            editText = editText9;
                            textView4 = textView17;
                            editText3 = editText10;
                        }
                    } else {
                        materialBetterSpinner = materialBetterSpinner5;
                        materialBetterSpinner2 = materialBetterSpinner6;
                        materialBetterSpinner3 = materialBetterSpinner4;
                        rh1Var = rh1Var6;
                        view2 = findViewById2;
                        button = button4;
                        textView = textView21;
                        textView2 = textView22;
                        textView3 = textView23;
                        eSwitch2 = eSwitch20;
                        view3 = findViewById3;
                        editText2 = editText14;
                        view4 = findViewById4;
                        button2 = button5;
                        textView6 = textView27;
                        textView7 = textView28;
                        textView8 = textView29;
                        eSwitch4 = eSwitch22;
                        editText4 = editText16;
                        view5 = findViewById6;
                        button3 = button6;
                        textView9 = textView32;
                        textView10 = textView33;
                        textView11 = textView34;
                        eSwitch5 = eSwitch18;
                        dataUsageDialog = this;
                        dataUsageInfo = m7826;
                        dataUsageInfo2 = m7829;
                        rh1Var2 = rh1Var7;
                        dataUsageInfo3 = m7830;
                        rh1Var3 = rh1Var8;
                        view = inflate;
                        textView4 = textView24;
                        editText3 = editText15;
                        editText5 = editText12;
                        textView12 = textView30;
                        atomicBoolean2 = atomicBoolean5;
                        sb = sb2;
                        view6 = findViewById5;
                        editText6 = editText17;
                        z = z3;
                        textView14 = textView31;
                        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: i.o00
                            @Override // android.widget.CompoundButton.OnCheckedChangeListener
                            public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
                                DataUsageDialog.this.lambda$show$6(textView18, atomicBoolean4, textView35, view9, textView25, editText13, textView4, view3, textView26, editText3, textView12, view6, textView14, editText6, compoundButton, z4);
                            }
                        };
                        textView13 = textView18;
                        textView35 = textView35;
                        view9 = view9;
                        textView25 = textView25;
                        textView5 = textView26;
                        editText = editText13;
                        atomicBoolean = atomicBoolean4;
                        eSwitch6 = eSwitch23;
                        eSwitch6.setOnCheckedChangeListener(onCheckedChangeListener);
                        eSwitch = eSwitch19;
                        eSwitch.setOnCheckedChangeListener(onCheckedChangeListener);
                        eSwitch3 = eSwitch21;
                        eSwitch3.setOnCheckedChangeListener(onCheckedChangeListener);
                    }
                    dataUsageInfo4 = dataUsageInfo;
                    ESwitch eSwitch24 = eSwitch;
                    atomicBoolean3 = atomicBoolean;
                    View view10 = view2;
                    if (dataUsageInfo4 != null) {
                        view10.setVisibility(8);
                        dataUsageInfo5 = dataUsageInfo4;
                        eSwitch8 = eSwitch6;
                        atomicInteger3 = new AtomicInteger(1);
                        eSwitch10 = eSwitch3;
                        str2 = DataUsageInfo.HOUR;
                        str3 = "W";
                        textView15 = textView4;
                        textView16 = textView14;
                        eSwitch9 = eSwitch24;
                        eSwitch7 = eSwitch5;
                        editText7 = editText5;
                        i3 = 0;
                    } else {
                        eSwitch6.setChecked(dataUsageInfo4.isEnabled());
                        textView15 = textView4;
                        ESwitch eSwitch25 = eSwitch5;
                        eSwitch25.setChecked(dataUsageInfo4.isIncludeUpload());
                        eSwitch7 = eSwitch25;
                        EditText editText18 = editText5;
                        editText18.setText(String.valueOf(dataUsageInfo4.getInterval()));
                        if ("W".equals(dataUsageInfo4.getIntervalType())) {
                            eSwitch8 = eSwitch6;
                            atomicInteger = new AtomicInteger(2);
                            str = "W";
                            i2 = 0;
                        } else {
                            eSwitch8 = eSwitch6;
                            if (DataUsageInfo.HOUR.equals(dataUsageInfo4.getIntervalType())) {
                                str = "W";
                                i2 = 0;
                                atomicInteger = new AtomicInteger(0);
                            } else {
                                str = "W";
                                i2 = 0;
                                atomicInteger = new AtomicInteger(1);
                            }
                        }
                        editText.setText(String.valueOf(dataUsageInfo4.getLimitMB()));
                        if (dataUsageInfo4.isEnabled()) {
                            ESwitch eSwitch26 = eSwitch3;
                            final TextView textView36 = textView;
                            final TextView textView37 = textView2;
                            final TextView textView38 = textView3;
                            dataUsageDialog.setCurrentSessionDetails(dataUsageInfo4, textView36, textView37, textView38);
                            dataUsageInfo5 = dataUsageInfo4;
                            int i7 = i2;
                            final int i8 = 0;
                            editText7 = editText18;
                            textView16 = textView14;
                            str3 = str;
                            str2 = DataUsageInfo.HOUR;
                            eSwitch9 = eSwitch24;
                            i3 = i7;
                            atomicInteger2 = atomicInteger;
                            eSwitch10 = eSwitch26;
                            button.setOnClickListener(new View.OnClickListener(dataUsageDialog) { // from class: i.p00

                                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                                public final /* synthetic */ DataUsageDialog f11434;

                                {
                                    this.f11434 = dataUsageDialog;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view11) {
                                    int i9 = i8;
                                    TextView textView39 = textView37;
                                    TextView textView40 = textView38;
                                    if (i9 == 0) {
                                        this.f11434.lambda$show$8(dataUsageInfo5, textView36, textView39, textView40, view11);
                                        return;
                                    }
                                    DataUsageDialog dataUsageDialog2 = this.f11434;
                                    if (i9 != 1) {
                                        dataUsageDialog2.lambda$show$14(dataUsageInfo5, textView36, textView39, textView40, view11);
                                    } else {
                                        dataUsageDialog2.lambda$show$11(dataUsageInfo5, textView36, textView39, textView40, view11);
                                    }
                                }
                            });
                        } else {
                            dataUsageInfo5 = dataUsageInfo4;
                            str2 = DataUsageInfo.HOUR;
                            editText7 = editText18;
                            textView16 = textView14;
                            str3 = str;
                            eSwitch9 = eSwitch24;
                            i3 = i2;
                            atomicInteger2 = atomicInteger;
                            eSwitch10 = eSwitch3;
                            view10.setVisibility(8);
                        }
                        atomicInteger3 = atomicInteger2;
                    }
                    MaterialBetterSpinner materialBetterSpinner7 = materialBetterSpinner3;
                    materialBetterSpinner7.setText((CharSequence) rh1Var.getItem(atomicInteger3.get()));
                    materialBetterSpinner7.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: i.q00
                        @Override // android.widget.AdapterView.OnItemClickListener
                        public final void onItemClick(AdapterView adapterView, View view11, int i9, long j) {
                            int i10 = i3;
                            AtomicInteger atomicInteger9 = atomicInteger3;
                            if (i10 == 0) {
                                atomicInteger9.set(i9);
                            } else if (i10 != 1) {
                                atomicInteger9.set(i9);
                            } else {
                                atomicInteger9.set(i9);
                            }
                        }
                    });
                    dataUsageInfo6 = dataUsageInfo2;
                    View view11 = view4;
                    if (dataUsageInfo6 != null) {
                        view11.setVisibility(8);
                        atomicInteger4 = atomicInteger3;
                        dataUsageInfo7 = dataUsageInfo6;
                        atomicInteger6 = new AtomicInteger(1);
                        view7 = view3;
                        eSwitch11 = eSwitch2;
                        editText8 = editText2;
                        str4 = str2;
                        str5 = str3;
                    } else {
                        eSwitch9.setChecked(dataUsageInfo6.isEnabled());
                        ESwitch eSwitch27 = eSwitch2;
                        eSwitch27.setChecked(dataUsageInfo6.isIncludeUpload());
                        EditText editText19 = editText2;
                        editText19.setText(String.valueOf(dataUsageInfo6.getInterval()));
                        editText8 = editText19;
                        String str6 = str3;
                        if (str6.equals(dataUsageInfo6.getIntervalType())) {
                            atomicInteger4 = atomicInteger3;
                            atomicInteger5 = new AtomicInteger(2);
                            str4 = str2;
                        } else {
                            str4 = str2;
                            if (str4.equals(dataUsageInfo6.getIntervalType())) {
                                atomicInteger4 = atomicInteger3;
                                atomicInteger5 = new AtomicInteger(0);
                            } else {
                                atomicInteger4 = atomicInteger3;
                                atomicInteger5 = new AtomicInteger(1);
                            }
                        }
                        editText3.setText(String.valueOf(dataUsageInfo6.getLimitMB()));
                        if (dataUsageInfo6.isEnabled()) {
                            eSwitch11 = eSwitch27;
                            final TextView textView39 = textView6;
                            final TextView textView40 = textView7;
                            final TextView textView41 = textView8;
                            dataUsageDialog.setCurrentSessionDetails(dataUsageInfo6, textView39, textView40, textView41);
                            final int i9 = 1;
                            view7 = view3;
                            str5 = str6;
                            dataUsageInfo7 = dataUsageInfo6;
                            button2.setOnClickListener(new View.OnClickListener(dataUsageDialog) { // from class: i.p00

                                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                                public final /* synthetic */ DataUsageDialog f11434;

                                {
                                    this.f11434 = dataUsageDialog;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view112) {
                                    int i92 = i9;
                                    TextView textView392 = textView40;
                                    TextView textView402 = textView41;
                                    if (i92 == 0) {
                                        this.f11434.lambda$show$8(dataUsageInfo6, textView39, textView392, textView402, view112);
                                        return;
                                    }
                                    DataUsageDialog dataUsageDialog2 = this.f11434;
                                    if (i92 != 1) {
                                        dataUsageDialog2.lambda$show$14(dataUsageInfo6, textView39, textView392, textView402, view112);
                                    } else {
                                        dataUsageDialog2.lambda$show$11(dataUsageInfo6, textView39, textView392, textView402, view112);
                                    }
                                }
                            });
                        } else {
                            dataUsageInfo7 = dataUsageInfo6;
                            eSwitch11 = eSwitch27;
                            view7 = view3;
                            str5 = str6;
                            view11.setVisibility(8);
                        }
                        atomicInteger6 = atomicInteger5;
                    }
                    MaterialBetterSpinner materialBetterSpinner8 = materialBetterSpinner;
                    materialBetterSpinner8.setText((CharSequence) rh1Var2.getItem(atomicInteger6.get()));
                    final int i10 = 1;
                    materialBetterSpinner8.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: i.q00
                        @Override // android.widget.AdapterView.OnItemClickListener
                        public final void onItemClick(AdapterView adapterView, View view112, int i92, long j) {
                            int i102 = i10;
                            AtomicInteger atomicInteger9 = atomicInteger6;
                            if (i102 == 0) {
                                atomicInteger9.set(i92);
                            } else if (i102 != 1) {
                                atomicInteger9.set(i92);
                            } else {
                                atomicInteger9.set(i92);
                            }
                        }
                    });
                    dataUsageInfo8 = dataUsageInfo3;
                    View view12 = view5;
                    if (dataUsageInfo8 != null) {
                        view12.setVisibility(8);
                        atomicInteger8 = new AtomicInteger(1);
                        atomicInteger7 = atomicInteger6;
                        eSwitch12 = eSwitch4;
                    } else {
                        eSwitch10.setChecked(dataUsageInfo8.isEnabled());
                        ESwitch eSwitch28 = eSwitch4;
                        eSwitch28.setChecked(dataUsageInfo8.isIncludeUpload());
                        EditText editText20 = editText4;
                        editText20.setText(String.valueOf(dataUsageInfo8.getInterval()));
                        AtomicInteger atomicInteger9 = str5.equals(dataUsageInfo8.getIntervalType()) ? new AtomicInteger(2) : str4.equals(dataUsageInfo8.getIntervalType()) ? new AtomicInteger(0) : new AtomicInteger(1);
                        editText6.setText(String.valueOf(dataUsageInfo8.getLimitMB()));
                        if (dataUsageInfo8.isEnabled()) {
                            eSwitch12 = eSwitch28;
                            final TextView textView42 = textView9;
                            final TextView textView43 = textView10;
                            final TextView textView44 = textView11;
                            dataUsageDialog.setCurrentSessionDetails(dataUsageInfo8, textView42, textView43, textView44);
                            atomicInteger7 = atomicInteger6;
                            editText4 = editText20;
                            final int i11 = 2;
                            button3.setOnClickListener(new View.OnClickListener(dataUsageDialog) { // from class: i.p00

                                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                                public final /* synthetic */ DataUsageDialog f11434;

                                {
                                    this.f11434 = dataUsageDialog;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view112) {
                                    int i92 = i11;
                                    TextView textView392 = textView43;
                                    TextView textView402 = textView44;
                                    if (i92 == 0) {
                                        this.f11434.lambda$show$8(dataUsageInfo8, textView42, textView392, textView402, view112);
                                        return;
                                    }
                                    DataUsageDialog dataUsageDialog2 = this.f11434;
                                    if (i92 != 1) {
                                        dataUsageDialog2.lambda$show$14(dataUsageInfo8, textView42, textView392, textView402, view112);
                                    } else {
                                        dataUsageDialog2.lambda$show$11(dataUsageInfo8, textView42, textView392, textView402, view112);
                                    }
                                }
                            });
                        } else {
                            atomicInteger7 = atomicInteger6;
                            eSwitch12 = eSwitch28;
                            editText4 = editText20;
                            view12.setVisibility(8);
                        }
                        atomicInteger8 = atomicInteger9;
                    }
                    MaterialBetterSpinner materialBetterSpinner9 = materialBetterSpinner2;
                    materialBetterSpinner9.setText((CharSequence) rh1Var3.getItem(atomicInteger8.get()));
                    final int i12 = 2;
                    materialBetterSpinner9.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: i.q00
                        @Override // android.widget.AdapterView.OnItemClickListener
                        public final void onItemClick(AdapterView adapterView, View view112, int i92, long j) {
                            int i102 = i12;
                            AtomicInteger atomicInteger92 = atomicInteger8;
                            if (i102 == 0) {
                                atomicInteger92.set(i92);
                            } else if (i102 != 1) {
                                atomicInteger92.set(i92);
                            } else {
                                atomicInteger92.set(i92);
                            }
                        }
                    });
                    ei1 onNegative = new ei1(dataUsageDialog.activity).canceledOnTouchOutside(false).autoDismiss(false).showKeyboard(false).title(R.string.data_usage_limit).customView(view, false).positiveText((!z2 || atomicBoolean3.get()) ? R.string.action_save : R.string.close).negativeText(R.string.action_cancel).neutralText(!z2 ? R.string.action_delete : 0).onNeutral(new s00(dataUsageDialog, 1)).onNegative(new mw(7));
                    final AtomicInteger atomicInteger10 = atomicInteger8;
                    final ESwitch eSwitch29 = eSwitch10;
                    final TextView textView45 = textView12;
                    final View view13 = view6;
                    final boolean z4 = z2;
                    final StringBuilder sb3 = sb;
                    final TextView textView46 = textView15;
                    final TextView textView47 = textView16;
                    final TextView textView48 = textView5;
                    final AtomicInteger atomicInteger11 = atomicInteger7;
                    final View view14 = view7;
                    final ESwitch eSwitch30 = eSwitch11;
                    final TextView textView49 = textView25;
                    final ESwitch eSwitch31 = eSwitch12;
                    final ESwitch eSwitch32 = eSwitch8;
                    final ESwitch eSwitch33 = eSwitch7;
                    final TextView textView50 = textView35;
                    final View view15 = view9;
                    final EditText editText21 = editText7;
                    final DataUsageInfo dataUsageInfo9 = dataUsageInfo5;
                    final DataUsageInfo dataUsageInfo10 = dataUsageInfo7;
                    final EditText editText22 = editText3;
                    final EditText editText23 = editText6;
                    final AtomicInteger atomicInteger12 = atomicInteger4;
                    final EditText editText24 = editText8;
                    final EditText editText25 = editText4;
                    ei1 onPositive = onNegative.onPositive(new li1() { // from class: i.t00
                        @Override // i.li1
                        public final void onClick(mi1 mi1Var, m30 m30Var) {
                            DataUsageDialog.this.lambda$show$19(atomicBoolean3, z4, eSwitch32, eSwitch29, sb3, atomicReference2, editText11, editText21, editText, atomicInteger12, dataUsageInfo9, eSwitch33, eSwitch9, editText24, editText22, atomicInteger11, dataUsageInfo10, eSwitch30, editText25, editText23, atomicInteger10, dataUsageInfo8, eSwitch31, atomicBoolean2, z, eSwitch16, mi1Var, m30Var);
                        }
                    });
                    if (atomicBoolean3.get()) {
                        if (!z4) {
                            onPositive.showListener(new gk(2));
                        }
                        textView50.setVisibility(8);
                        view15.setVisibility(8);
                        textView49.setVisibility(8);
                        editText.setVisibility(8);
                        textView46.setVisibility(8);
                        view14.setVisibility(8);
                        textView48.setVisibility(8);
                        editText22.setVisibility(8);
                        textView45.setVisibility(8);
                        view13.setVisibility(8);
                        textView47.setVisibility(8);
                        editText23.setVisibility(8);
                        int i13 = d43.m4716(dataUsageDialog.activity) ? R.drawable.ic_action_edit_dark : R.drawable.ic_action_edit_light;
                        final EditText editText26 = editText;
                        final TextView textView51 = textView13;
                        di1 di1Var = new di1() { // from class: i.u00
                            @Override // i.di1
                            /* renamed from: ۦۖۧ */
                            public final void mo2112(mi1 mi1Var, View view16) {
                                DataUsageDialog.this.lambda$show$21(textView51, atomicBoolean3, textView50, view15, textView49, editText26, textView46, view14, textView48, editText22, textView45, view13, textView47, editText23, atomicReference2, z4, mi1Var, view16);
                            }
                        };
                        atomicReference = atomicReference2;
                        ei1Var = onPositive;
                        ei1Var.titleRightIcon(i13, di1Var);
                    } else {
                        ei1Var = onPositive;
                        atomicReference = atomicReference2;
                    }
                    ei1Var.dismissListener(new DismissListener() { // from class: acr.browser.lightning.dialog.DataUsageDialog.7
                        final /* synthetic */ AtomicReference val$dialogAtomicReference;

                        public AnonymousClass7(AtomicReference atomicReference3) {
                            r2 = atomicReference3;
                        }

                        @Override // acr.browser.lightning.view.DismissListener
                        public void onDialogDismiss(DialogInterface dialogInterface) {
                            r2.set(null);
                            DataUsageDialog.this.activity.setActivityResultListener(null);
                        }
                    });
                    atomicReference3.set(ei1Var.show());
                }
                materialBetterSpinner = materialBetterSpinner5;
                materialBetterSpinner2 = materialBetterSpinner6;
                materialBetterSpinner3 = materialBetterSpinner4;
                rh1Var = rh1Var6;
                rh1Var2 = rh1Var7;
                rh1Var3 = rh1Var8;
                view = inflate;
                editText = editText13;
                view2 = findViewById2;
                button = button4;
                textView = textView21;
                textView2 = textView22;
                textView3 = textView23;
                eSwitch = eSwitch19;
                eSwitch2 = eSwitch20;
                textView4 = textView24;
                view3 = findViewById3;
                editText2 = editText14;
                textView5 = textView26;
                editText3 = editText15;
                view4 = findViewById4;
                button2 = button5;
                textView6 = textView27;
                textView7 = textView28;
                textView8 = textView29;
                eSwitch3 = eSwitch21;
                eSwitch4 = eSwitch22;
                editText4 = editText16;
                view5 = findViewById6;
                button3 = button6;
                textView9 = textView32;
                textView10 = textView33;
                textView11 = textView34;
                eSwitch5 = eSwitch18;
                atomicBoolean = atomicBoolean4;
                dataUsageDialog = this;
                dataUsageInfo = m7826;
                dataUsageInfo2 = m7829;
                dataUsageInfo3 = m7830;
                textView12 = textView30;
                editText5 = editText12;
                textView13 = textView18;
                atomicBoolean2 = atomicBoolean5;
                z = z3;
                sb = sb2;
                view6 = findViewById5;
                eSwitch6 = eSwitch23;
                textView14 = textView31;
                editText6 = editText17;
                dataUsageInfo4 = dataUsageInfo;
                ESwitch eSwitch242 = eSwitch;
                atomicBoolean3 = atomicBoolean;
                View view102 = view2;
                if (dataUsageInfo4 != null) {
                }
                MaterialBetterSpinner materialBetterSpinner72 = materialBetterSpinner3;
                materialBetterSpinner72.setText((CharSequence) rh1Var.getItem(atomicInteger3.get()));
                materialBetterSpinner72.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: i.q00
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public final void onItemClick(AdapterView adapterView, View view112, int i92, long j) {
                        int i102 = i3;
                        AtomicInteger atomicInteger92 = atomicInteger3;
                        if (i102 == 0) {
                            atomicInteger92.set(i92);
                        } else if (i102 != 1) {
                            atomicInteger92.set(i92);
                        } else {
                            atomicInteger92.set(i92);
                        }
                    }
                });
                dataUsageInfo6 = dataUsageInfo2;
                View view112 = view4;
                if (dataUsageInfo6 != null) {
                }
                MaterialBetterSpinner materialBetterSpinner82 = materialBetterSpinner;
                materialBetterSpinner82.setText((CharSequence) rh1Var2.getItem(atomicInteger6.get()));
                final int i102 = 1;
                materialBetterSpinner82.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: i.q00
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public final void onItemClick(AdapterView adapterView, View view1122, int i92, long j) {
                        int i1022 = i102;
                        AtomicInteger atomicInteger92 = atomicInteger6;
                        if (i1022 == 0) {
                            atomicInteger92.set(i92);
                        } else if (i1022 != 1) {
                            atomicInteger92.set(i92);
                        } else {
                            atomicInteger92.set(i92);
                        }
                    }
                });
                dataUsageInfo8 = dataUsageInfo3;
                View view122 = view5;
                if (dataUsageInfo8 != null) {
                }
                MaterialBetterSpinner materialBetterSpinner92 = materialBetterSpinner2;
                materialBetterSpinner92.setText((CharSequence) rh1Var3.getItem(atomicInteger8.get()));
                final int i122 = 2;
                materialBetterSpinner92.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: i.q00
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public final void onItemClick(AdapterView adapterView, View view1122, int i92, long j) {
                        int i1022 = i122;
                        AtomicInteger atomicInteger92 = atomicInteger8;
                        if (i1022 == 0) {
                            atomicInteger92.set(i92);
                        } else if (i1022 != 1) {
                            atomicInteger92.set(i92);
                        } else {
                            atomicInteger92.set(i92);
                        }
                    }
                });
                ei1 onNegative2 = new ei1(dataUsageDialog.activity).canceledOnTouchOutside(false).autoDismiss(false).showKeyboard(false).title(R.string.data_usage_limit).customView(view, false).positiveText((!z2 || atomicBoolean3.get()) ? R.string.action_save : R.string.close).negativeText(R.string.action_cancel).neutralText(!z2 ? R.string.action_delete : 0).onNeutral(new s00(dataUsageDialog, 1)).onNegative(new mw(7));
                final AtomicInteger atomicInteger102 = atomicInteger8;
                final ESwitch eSwitch292 = eSwitch10;
                final TextView textView452 = textView12;
                final View view132 = view6;
                final boolean z42 = z2;
                final StringBuilder sb32 = sb;
                final TextView textView462 = textView15;
                final TextView textView472 = textView16;
                final TextView textView482 = textView5;
                final AtomicInteger atomicInteger112 = atomicInteger7;
                final View view142 = view7;
                final ESwitch eSwitch302 = eSwitch11;
                final TextView textView492 = textView25;
                final ESwitch eSwitch312 = eSwitch12;
                final ESwitch eSwitch322 = eSwitch8;
                final ESwitch eSwitch332 = eSwitch7;
                final TextView textView502 = textView35;
                final View view152 = view9;
                final EditText editText212 = editText7;
                final DataUsageInfo dataUsageInfo92 = dataUsageInfo5;
                final DataUsageInfo dataUsageInfo102 = dataUsageInfo7;
                final EditText editText222 = editText3;
                final EditText editText232 = editText6;
                final AtomicInteger atomicInteger122 = atomicInteger4;
                final EditText editText242 = editText8;
                final EditText editText252 = editText4;
                ei1 onPositive2 = onNegative2.onPositive(new li1() { // from class: i.t00
                    @Override // i.li1
                    public final void onClick(mi1 mi1Var, m30 m30Var) {
                        DataUsageDialog.this.lambda$show$19(atomicBoolean3, z42, eSwitch322, eSwitch292, sb32, atomicReference2, editText11, editText212, editText, atomicInteger122, dataUsageInfo92, eSwitch332, eSwitch9, editText242, editText222, atomicInteger112, dataUsageInfo102, eSwitch302, editText252, editText232, atomicInteger102, dataUsageInfo8, eSwitch312, atomicBoolean2, z, eSwitch16, mi1Var, m30Var);
                    }
                });
                if (atomicBoolean3.get()) {
                }
                ei1Var.dismissListener(new DismissListener() { // from class: acr.browser.lightning.dialog.DataUsageDialog.7
                    final /* synthetic */ AtomicReference val$dialogAtomicReference;

                    public AnonymousClass7(AtomicReference atomicReference3) {
                        r2 = atomicReference3;
                    }

                    @Override // acr.browser.lightning.view.DismissListener
                    public void onDialogDismiss(DialogInterface dialogInterface) {
                        r2.set(null);
                        DataUsageDialog.this.activity.setActivityResultListener(null);
                    }
                });
                atomicReference3.set(ei1Var.show());
            } catch (Throwable th) {
                th = th;
                dataUsageDialog = this;
                d43.m4315(dataUsageDialog.activity, th.getMessage(), 1);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
