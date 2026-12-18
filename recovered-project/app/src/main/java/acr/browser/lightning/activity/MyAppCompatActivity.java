package acr.browser.lightning.activity;

import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.app.IDMContextWrapper;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.fragment.app.Fragment;
import com.turbr00t.idm.R;
import i.c01;
import i.d43;
import i.l72;
import i.o01;
import i.ox0;
import i.p7;
import i.rz0;
import i.t8;
import i.tl2;
import i.v7;
import i.vj1;
import i.vw0;
import i.y2;
import i.ym0;
import i.zf;
import idm.internet.download.manager.AppIconRestartActivity;
import idm.internet.download.manager.DownloadService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class MyAppCompatActivity extends v7 implements c01, vw0, o01 {
    private static byte[] a;
    protected static final AtomicBoolean animating;
    private static byte[] b;
    private static byte[] c;
    static final Class<?>[] constructorSignature;
    private static byte[] d;
    private y2 activityResultListener;
    protected View contentRootView;
    private Boolean darkTheme;
    private Context originalContext;
    protected final AtomicBoolean disableBackPress = new AtomicBoolean(false);
    private boolean destroyed = false;
    private final AtomicBoolean disableFinishAnimation = new AtomicBoolean(false);
    private final BroadcastReceiver maintenanceReceiver = new AnonymousClass1();

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.MyAppCompatActivity$1 */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 extends BroadcastReceiver {
        public AnonymousClass1() {
        }

        public void lambda$onReceive$0(String str, Intent intent, Context context) {
            try {
                if (str.compareTo("com.turbr00t.idm:ACTION_REMOVE_FILENAME_FROM_CACHE") == 0) {
                    String stringExtra = intent.getStringExtra("extra_data");
                    String stringExtra2 = intent.getStringExtra("extra_title");
                    if (!TextUtils.isEmpty(stringExtra) && !TextUtils.isEmpty(stringExtra2)) {
                        d43.m4220(stringExtra, stringExtra2, false);
                    }
                } else if (str.compareTo("com.turbr00t.idm:ACTION_SET_MEGA_SID") == 0 && intent.hasExtra("extra_data")) {
                    d43.m4567(context).f11390 = intent.getStringExtra("extra_data");
                } else if (str.equals("com.turbr00t.idm:action_refresh_settings")) {
                    try {
                        HashMap hashMap = (HashMap) intent.getSerializableExtra("items");
                        MyAppCompatActivity myAppCompatActivity = MyAppCompatActivity.this;
                        if (hashMap != null) {
                            ox0 m4567 = d43.m4567(myAppCompatActivity.getApplicationContext());
                            Context applicationContext = MyAppCompatActivity.this.getApplicationContext();
                            m4567.getClass();
                            m4567.m7976(applicationContext, new zf(hashMap));
                        } else {
                            d43.m4561(myAppCompatActivity.getApplicationContext(), true);
                        }
                        d43.f4198 = null;
                    } catch (Throwable unused) {
                    }
                    p7.m8078().m8117(new ym0(MyAppCompatActivity.this, 16));
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                String action = intent.getAction();
                if (d43.m4749(action)) {
                    return;
                }
                p7.m8078().m8122(new p0(this, action, intent, context));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class PopupMenuFix implements LayoutInflater.Factory {
        private final Integer aColor;
        private final Integer iColor;
        private Drawable pDrawable;
        private final Integer tColor;

        public PopupMenuFix(Context context) {
            this.tColor = d43.m4567(context).m7854(null);
            this.aColor = d43.m4567(context).m7844(null);
            this.iColor = d43.m4567(context).m7861(null);
            Integer m7860 = d43.m4567(context).m7860(null);
            if (m7860 != null) {
                this.pDrawable = new ColorDrawable(m7860.intValue());
            }
        }

        public /* synthetic */ void lambda$onCreateView$0(ActionMenuItemView actionMenuItemView, Integer num) {
            try {
                if (MyAppCompatActivity.this.isMenuMultiLine()) {
                    actionMenuItemView.setSingleLine(false);
                }
                if (num != null) {
                    actionMenuItemView.setTextColor(num.intValue());
                }
            } catch (Exception unused) {
            }
        }

        public static /* synthetic */ void lambda$onCreateView$1(AtomicInteger atomicInteger, ActionMenuItemView actionMenuItemView, Runnable runnable, l72 l72Var) {
            if (atomicInteger.incrementAndGet() >= 10 || actionMenuItemView.getMeasuredWidth() > 0) {
                runnable.run();
            } else {
                l72Var.mo1160(l72Var);
            }
        }

        public static /* synthetic */ void lambda$onCreateView$2(AtomicInteger atomicInteger, ActionMenuItemView actionMenuItemView, Runnable runnable, l72 l72Var) {
            p7.m8078().m8118(new p0(atomicInteger, actionMenuItemView, runnable, l72Var, 2), 10L);
        }

        public /* synthetic */ void lambda$onCreateView$3(ViewGroup viewGroup) {
            Integer num;
            TextView textView;
            try {
                if (this.pDrawable != null && (viewGroup.getParent() instanceof View)) {
                    Object parent = viewGroup.getParent().getParent();
                    if ((parent instanceof View) && parent.getClass().getSimpleName().equals("PopupBackgroundView")) {
                        ((View) parent).setBackgroundDrawable(this.pDrawable);
                    }
                }
                Integer num2 = this.aColor;
                ColorStateList valueOf = num2 != null ? ColorStateList.valueOf(num2.intValue()) : null;
                List<View> allChildren = MyAppCompatActivity.this.getAllChildren(viewGroup);
                for (int i2 = 0; i2 < allChildren.size(); i2++) {
                    View view = allChildren.get(i2);
                    if (view instanceof ImageView) {
                        ImageView imageView = (ImageView) view;
                        Integer num3 = this.iColor;
                        if (num3 != null) {
                            imageView.setColorFilter(num3.intValue());
                        }
                    } else if (view instanceof RadioButton) {
                        RadioButton radioButton = (RadioButton) view;
                        if (MyAppCompatActivity.this.isMenuMultiLine()) {
                            radioButton.setSingleLine(false);
                        }
                        if (valueOf != null) {
                            radioButton.setButtonTintList(valueOf);
                        }
                        num = this.tColor;
                        if (num != null) {
                            textView = radioButton;
                            textView.setTextColor(num.intValue());
                        }
                    } else if (view instanceof CheckBox) {
                        CheckBox checkBox = (CheckBox) view;
                        if (MyAppCompatActivity.this.isMenuMultiLine()) {
                            checkBox.setSingleLine(false);
                        }
                        if (valueOf != null) {
                            checkBox.setButtonTintList(valueOf);
                        }
                        num = this.tColor;
                        if (num != null) {
                            textView = checkBox;
                            textView.setTextColor(num.intValue());
                        }
                    } else if (view instanceof TextView) {
                        TextView textView2 = (TextView) view;
                        if (MyAppCompatActivity.this.isMenuMultiLine()) {
                            textView2.setSingleLine(false);
                        }
                        num = this.tColor;
                        textView = textView2;
                        if (num == null) {
                        }
                        textView.setTextColor(num.intValue());
                    }
                }
            } catch (Exception unused) {
            }
        }

        public static /* synthetic */ void lambda$onCreateView$4(AtomicInteger atomicInteger, ViewGroup viewGroup, Runnable runnable, l72 l72Var) {
            if (atomicInteger.incrementAndGet() >= 20 || viewGroup.getMeasuredWidth() > 0) {
                runnable.run();
            } else {
                l72Var.mo1160(l72Var);
            }
        }

        public static /* synthetic */ void lambda$onCreateView$5(AtomicInteger atomicInteger, ViewGroup viewGroup, Runnable runnable, l72 l72Var) {
            p7.m8078().m8118(new p0(atomicInteger, viewGroup, runnable, l72Var, 3), 10L);
        }

        @Override // android.view.LayoutInflater.Factory
        public View onCreateView(String str, Context context, AttributeSet attributeSet) {
            int i2;
            View view;
            l72 s0Var;
            View view2 = null;
            try {
                i2 = 0;
            } catch (Throwable unused) {
            }
            if (!str.equalsIgnoreCase("androidx.appcompat.view.menu.ActionMenuItemView")) {
                if (str.equalsIgnoreCase("androidx.appcompat.view.menu.ListMenuItemView")) {
                    view = (ViewGroup) context.getClassLoader().loadClass(str).asSubclass(ViewGroup.class).getConstructor(MyAppCompatActivity.constructorSignature).newInstance(context, attributeSet);
                    s0Var = new s0(new AtomicInteger(0), view, new t(4, this, view), 1);
                    s0Var.mo1160(s0Var);
                    view2 = view;
                }
                return view2;
            }
            Integer m7873 = d43.m4567(MyAppCompatActivity.this.getApplicationContext()).m7873(null);
            if (m7873 != null || MyAppCompatActivity.this.isMenuMultiLine()) {
                view = (ActionMenuItemView) context.getClassLoader().loadClass(str).asSubclass(ActionMenuItemView.class).getConstructor(MyAppCompatActivity.constructorSignature).newInstance(context, attributeSet);
                s0Var = new s0(new AtomicInteger(0), view, new v(this, view, m7873, 6), i2);
                s0Var.mo1160(s0Var);
                view2 = view;
            }
            return view2;
        }
    }

    static {
        try {
            System.loadLibrary("archSupport");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        a = new byte[]{81, 49, 122, 118, 89, 106, 119, 76, 53, 56, 49, 57, 53, 56, 68, 74, 89, 98, 57, 52, 89, 106, 105, 118, 89, 115, 68, 76, 53, 56, 68, 74, 89, 98, 57, 69, 67, 98, 57, 57, 67, 76, 57, 52, 78, 87, 115, 118, 89, 106, 119, 52, 53, 56, 49, 57, 53, 56, 68, 74, 81, 50, 57, 69, 67, 98, 57, 52, 78, 87, 53, 118, 67, 78, 54, 118, 89, 106, 119, 76, 53, 56, 68, 74, 78, 98, 57, 52, 78, 87, 84, 118, 89, 106, 119, 74, 53, 54, 61, 61};
        b = new byte[]{89, 106, 119, 55, 53, 56, 68, 52, 75, 98, 57, 52, 89, 106, 122, 118, 89, 115, 68, 50, 53, 49, 55, 75, 53, 56, 106, 67, 53, 56, 106, 67, 53, 56, 68, 52, 67, 76, 57, 52, 89, 115, 56, 118, 89, 115, 68, 57, 53, 56, 106, 99, 53, 56, 49, 67, 53, 56, 68, 52, 67, 98, 57, 52, 89, 115, 53, 118, 89, 115, 68, 76, 53, 49, 55, 74, 53, 56, 68, 52, 81, 98, 57, 52, 78, 70, 105, 118, 76, 78, 122, 118, 89, 106, 119, 76, 53, 56, 68, 52, 78, 107, 57, 52, 78, 87, 53, 118, 89, 115, 68, 52, 53, 56, 106, 67, 53, 56, 68, 74, 81, 98, 57, 52, 78, 70, 105, 118, 89, 106, 119, 57, 53, 56, 68, 52, 67, 98, 57, 55, 81, 50, 57, 52, 78, 87, 53, 118, 67, 78, 54, 118, 89, 115, 68, 69, 53, 49, 120, 69, 53, 56, 68, 74, 81, 98, 57, 52, 78, 70, 105, 118, 75, 115, 84, 118, 81, 106, 105, 118, 76, 78, 84, 118};
        c = new byte[]{81, 56, 56, 118, 81, 49, 53, 61};
        d = new byte[]{81, 56, 53, 118, 75, 115, 56, 118, 81, 49, 122, 118, 78, 106, 105, 118};
        animating = new AtomicBoolean(false);
        constructorSignature = new Class[]{Context.class, AttributeSet.class};
    }

    public static native byte[] a();

    public static byte[] a1() {
        return a;
    }

    public static native byte[] b();

    public static byte[] b1() {
        return b;
    }

    public static native byte[] c();

    public static byte[] c1() {
        return c;
    }

    public static native byte[] d();

    public static byte[] d1() {
        return d;
    }

    private Bitmap getAlternateTaskIcon(int i2) {
        int m9242;
        if ((this instanceof BrowserLauncher) || (this instanceof BrowserLauncherAppDrawer) || (this instanceof NormalBrowserNewTabLauncherInternal) || (this instanceof IncognitoBrowserNewTabLauncherInternal)) {
            return null;
        }
        boolean z = this instanceof BrowserActivity;
        if (!z && !isTaskRoot()) {
            return null;
        }
        ComponentName taskIdentity = getTaskIdentity();
        if (taskIdentity == null) {
            int[] iArr = t8.f13848;
        } else if (t8.f13855[t8.m9240(i2) ? i2 : 0].equals(taskIdentity.getClassName())) {
            return null;
        }
        if (z) {
            if (taskIdentity != null) {
                String className = taskIdentity.getClassName();
                if (!idm.internet.download.manager.MainActivity.class.getName().equals(className) && !AppIconRestartActivity.class.getName().equals(className)) {
                    String[] strArr = t8.f13855;
                    for (int i3 = 0; i3 < 5; i3++) {
                        if (!strArr[i3].equals(className)) {
                        }
                    }
                }
            }
            int[] iArr2 = t8.f13848;
            if (!t8.m9240(i2)) {
                i2 = 0;
            }
            m9242 = iArr2[i2];
            return rz0.m9001(this, m9242);
        }
        m9242 = t8.m9242(i2);
        return rz0.m9001(this, m9242);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        r3 = r1.baseIntent;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
    
        if (r3 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:?, code lost:
    
        return r3.getComponent();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private ComponentName getTaskIdentity() {
        int i2;
        try {
            int taskId = getTaskId();
            Iterator<ActivityManager.AppTask> it = ((ActivityManager) getSystemService("activity")).getAppTasks().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                try {
                    ActivityManager.RecentTaskInfo taskInfo = it.next().getTaskInfo();
                    if (taskInfo != null) {
                        i2 = taskInfo.taskId;
                        if (i2 == taskId) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } catch (IllegalArgumentException unused) {
                }
            }
        } catch (Throwable unused2) {
        }
        return null;
    }

    public static String getTrimmedText(TextView textView) {
        return textView != null ? textView.getText().toString().trim() : "";
    }

    public static void setText(TextView textView, int i2) {
        if (textView != null) {
            setText(textView, textView.getContext().getText(i2));
        }
    }

    public static void setText(TextView textView, CharSequence charSequence) {
        if (textView == null || d43.m4681(textView.getText(), charSequence)) {
            return;
        }
        textView.setText(charSequence);
        if (textView instanceof EditText) {
            ((EditText) textView).setSelection(textView.length());
        }
    }

    public static void setTextWithVisibility(TextView textView, CharSequence charSequence) {
        if (textView != null) {
            textView.setText(charSequence);
            textView.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
        }
    }

    public static boolean setVisibility(View view, int i2) {
        if (view == null || view.getVisibility() == i2) {
            return false;
        }
        view.setVisibility(i2);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean setVisibilityParent(ViewParent viewParent, int i2) {
        if (viewParent instanceof View) {
            View view = (View) viewParent;
            if (view.getVisibility() != i2) {
                view.setVisibility(i2);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean setVisibilityParentSafe(ViewParent viewParent, int i2) {
        if (viewParent instanceof View) {
            View view = (View) viewParent;
            r1 = view.getVisibility() != i2;
            view.setVisibility(i2);
        }
        return r1;
    }

    public static boolean setVisibilitySafe(View view, int i2) {
        if (view != null) {
            r0 = view.getVisibility() != i2;
            view.setVisibility(i2);
        }
        return r0;
    }

    @Override // i.v7, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        this.originalContext = context;
        super.attachBaseContext(IDMContextWrapper.wrap(context, d43.m4567(context).f11010));
    }

    @Override // i.st, i.c01
    public void close() {
        finish();
    }

    public boolean destroyed() {
        return this.destroyed;
    }

    @Override // android.app.Activity
    public void finish() {
        try {
            EditText editTextForHidingKeyBoard = getEditTextForHidingKeyBoard();
            if (editTextForHidingKeyBoard != null) {
                rz0.m9020(editTextForHidingKeyBoard);
            } else {
                rz0.m9019(getWindow());
            }
        } catch (Throwable unused) {
        }
        super.finish();
    }

    @Override // android.app.Activity
    public void finishAffinity() {
        try {
            EditText editTextForHidingKeyBoard = getEditTextForHidingKeyBoard();
            if (editTextForHidingKeyBoard != null) {
                rz0.m9020(editTextForHidingKeyBoard);
            } else {
                rz0.m9019(getWindow());
            }
        } catch (Throwable unused) {
        }
        super.finishAffinity();
    }

    public Activity getActivity2() {
        return this;
    }

    public y2 getActivityResultListener() {
        return this.activityResultListener;
    }

    public int getActivityTheme(Context context) {
        return isDarkTheme() ? R.style.AppThemeDark : R.style.AppTheme;
    }

    public List<View> getAllChildren(ViewGroup viewGroup) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt instanceof ViewGroup) {
                arrayList.addAll(getAllChildren((ViewGroup) childAt));
            } else {
                arrayList.add(childAt);
            }
        }
        return arrayList;
    }

    @Override // i.c01
    public View getAnchorView() {
        return findViewById(android.R.id.content);
    }

    public CharSequence getBoldString(int i2, int... iArr) {
        String string;
        int length;
        HashMap hashMap = d43.O;
        if (iArr == null || (length = iArr.length) == 0) {
            string = getString(i2);
        } else {
            Object[] objArr = new Object[length];
            for (int i3 = 0; i3 < length; i3++) {
                objArr[i3] = "<b>" + getString(iArr[i3]) + "</b>";
            }
            string = getString(i2, objArr);
        }
        return Html.fromHtml(string);
    }

    public CharSequence getBoldString(int i2, CharSequence... charSequenceArr) {
        return d43.m4451(this, i2, charSequenceArr);
    }

    public CharSequence getBoldStringNewLineSupport(int i2, int... iArr) {
        return d43.m4453(this, i2, iArr);
    }

    public CharSequence getBoldStringNewLineSupport(int i2, CharSequence... charSequenceArr) {
        String string;
        int length;
        HashMap hashMap = d43.O;
        if (charSequenceArr == null || (length = charSequenceArr.length) == 0) {
            string = getString(i2);
        } else {
            Object[] objArr = new Object[length];
            for (int i3 = 0; i3 < length; i3++) {
                objArr[i3] = "<b>" + ((Object) charSequenceArr[i3]) + "</b>";
            }
            string = getString(i2, objArr);
        }
        return Html.fromHtml(string.replace("\n", "<br />"));
    }

    public Integer getColorFromAttr(int i2) {
        try {
            TypedValue typedValue = new TypedValue();
            getTheme().resolveAttribute(i2, typedValue, true);
            return Integer.valueOf(typedValue.data);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // i.c01
    public View getDecorView() {
        return getWindow().getDecorView();
    }

    public EditText getEditTextForHidingKeyBoard() {
        return null;
    }

    @Override // i.c01
    public View getElevatedAnchorView() {
        return null;
    }

    @Override // i.c01
    public Fragment getFragment() {
        return null;
    }

    public Context getOriginalContext() {
        return this.originalContext;
    }

    public Integer getPrimaryColorDark() {
        try {
            return getColorFromAttr(android.R.attr.colorPrimaryDark);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public Integer getStatusBarColor(Context context) {
        return null;
    }

    @Override // i.c01
    public boolean isActivityDestroyed() {
        return this.destroyed;
    }

    public boolean isBackButtonLongPressRequired() {
        return false;
    }

    public boolean isDarkTheme() {
        Boolean bool = this.darkTheme;
        if (bool == null) {
            bool = Boolean.valueOf(d43.m4567(this).m7921());
            this.darkTheme = bool;
        }
        return bool.booleanValue();
    }

    public boolean isDisableBackPress() {
        return this.disableBackPress.get();
    }

    public boolean isMenuMultiLine() {
        return false;
    }

    public boolean isTablet() {
        return d43.m4372(this);
    }

    public void loadBannerAd() {
    }

    @Override // androidx.fragment.app.FragmentActivity, i.tt, android.app.Activity
    public void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        y2 y2Var = this.activityResultListener;
        if (y2Var != null) {
            y2Var.onActivityResult(i2, i3, intent);
        }
    }

    public void onBackLongPressed() {
    }

    @Override // i.tt, android.app.Activity
    public void onBackPressed() {
        if (this.disableBackPress.get()) {
            return;
        }
        super.onBackPressed();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004b, code lost:
    
        if (i.d43.m4567(r2).m7854(null) == null) goto L107;
     */
    @Override // androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        int intValue;
        rz0.m9050();
        this.destroyed = false;
        BrowserApp.initApp(getApplication(), getApplicationContext());
        int activityTheme = getActivityTheme(this);
        if (activityTheme != 0) {
            setTheme(activityTheme);
        }
        try {
            if (!isMenuMultiLine()) {
                Context applicationContext = getApplicationContext();
                if (d43.m4567(applicationContext).m7844(null) == null) {
                    if (d43.m4567(applicationContext).m7861(null) == null) {
                        if (d43.m4567(applicationContext).m7860(null) == null) {
                        }
                    }
                }
            }
            getLayoutInflater().setFactory(new PopupMenuFix(getApplicationContext()));
        } catch (Exception unused) {
        }
        super.onCreate(bundle);
        this.contentRootView = findViewById(android.R.id.content);
        try {
            AtomicBoolean atomicBoolean = rz0.f13207;
            if (!atomicBoolean.get() && (rz0.m9012(getApplicationContext()) || (this instanceof idm.internet.download.manager.MainActivity))) {
                atomicBoolean.set(true);
                rz0.m9082(getApplicationContext(), new Intent(getApplicationContext(), (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_main_app_started"));
            }
            this.disableFinishAnimation.set(getIntent() != null && getIntent().getBooleanExtra("ext_disable_finish_anim", false));
            Integer m7838 = d43.m4567(getApplicationContext()).m7838(null);
            if (m7838 != null) {
                getWindow().getDecorView().setBackgroundColor(m7838.intValue());
            }
        } catch (Throwable unused2) {
        }
        try {
            if (d43.m4567(getApplicationContext()).f11000) {
                getWindow().addFlags(128);
            }
        } catch (Throwable unused3) {
        }
        try {
            Integer m7872 = d43.m4567(getApplicationContext()).m7872(null);
            Integer m7883 = d43.m4567(getApplicationContext()).m7883(null);
            Integer m7857 = d43.m4567(getApplicationContext()).m7857(null);
            Integer statusBarColor = getStatusBarColor(this);
            if ((m7883 == null || m7883.intValue() == 0) && m7872 == null && statusBarColor == null) {
                Integer primaryColorDark = getPrimaryColorDark();
                int statusBarColor2 = getWindow().getStatusBarColor();
                if (statusBarColor2 == 0 && primaryColorDark != null && primaryColorDark.intValue() != 0) {
                    statusBarColor2 = primaryColorDark.intValue();
                }
                rz0.m9078(this, this.contentRootView, Integer.valueOf(statusBarColor2), m7857, true);
                onInitialStatusBarColorChange(statusBarColor2);
            } else {
                if (statusBarColor != null) {
                    rz0.m9078(this, this.contentRootView, statusBarColor, m7857, true);
                    intValue = statusBarColor.intValue();
                } else if (m7883 == null || m7883.intValue() == 0) {
                    rz0.m9078(this, this.contentRootView, m7872, m7857, true);
                    intValue = m7872.intValue();
                } else {
                    rz0.m9078(this, this.contentRootView, m7883, m7857, true);
                    intValue = m7883.intValue();
                }
                onInitialStatusBarColorChange(intValue);
            }
        } catch (Throwable unused4) {
        }
        try {
            Integer m78722 = d43.m4567(getApplicationContext()).m7872(null);
            int m9241 = t8.m9241(getApplicationContext());
            if (m78722 != null || m9241 != 0) {
                String string = getString(R.string.my_app_name);
                int intValue2 = m78722 != null ? (-16777216) | m78722.intValue() : 0;
                setTaskDescription(m9241 != 0 ? new ActivityManager.TaskDescription(string, getAlternateTaskIcon(m9241), intValue2) : vj1.m9705(t8.m9242(m9241), intValue2, string));
            }
        } catch (Throwable unused5) {
        }
        try {
            if (isTaskRoot()) {
                IntentFilter intentFilter = new IntentFilter("com.turbr00t.idm:ACTION_REMOVE_FILENAME_FROM_CACHE");
                intentFilter.addAction("com.turbr00t.idm:ACTION_SET_MEGA_SID");
                intentFilter.addAction("com.turbr00t.idm:action_refresh_settings");
                registerReceiverSafe(this.maintenanceReceiver, intentFilter);
            }
        } catch (Throwable unused6) {
        }
        d43.m4474(System.currentTimeMillis());
    }

    @Override // i.v7, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.destroyed = true;
        super.onDestroy();
        if (isTaskRoot()) {
            try {
                unregisterReceiver(this.maintenanceReceiver);
            } catch (Throwable unused) {
            }
        }
        this.originalContext = null;
    }

    public void onInitialStatusBarColorChange(int i2) {
    }

    @Override // i.v7, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if (i2 != 4 || !isBackButtonLongPressRequired()) {
            return super.onKeyDown(i2, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    public boolean onKeyDownSuper(int i2, KeyEvent keyEvent) {
        return super.onKeyDown(i2, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyLongPress(int i2, KeyEvent keyEvent) {
        if (i2 != 4 || !isBackButtonLongPressRequired()) {
            return super.onKeyLongPress(i2, keyEvent);
        }
        onBackLongPressed();
        return true;
    }

    public boolean onKeyLongPressSuper(int i2, KeyEvent keyEvent) {
        return super.onKeyLongPress(i2, keyEvent);
    }

    public boolean onKeyUpSuper(int i2, KeyEvent keyEvent) {
        return super.onKeyUp(i2, keyEvent);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (!isFinishing() || this.disableFinishAnimation.get()) {
            return;
        }
        AtomicBoolean atomicBoolean = animating;
        if (atomicBoolean.get()) {
            atomicBoolean.set(false);
        } else {
            if (d43.m4567(getApplicationContext()).f11145 || isTaskRoot()) {
                return;
            }
            overridePendingTransition(R.anim.push_right_in, R.anim.push_right_out);
        }
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        try {
            super.onRestoreInstanceState(bundle);
        } catch (Throwable unused) {
        }
    }

    @Override // i.tt, i.st, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        try {
            super.onSaveInstanceState(bundle);
        } catch (Throwable unused) {
        }
    }

    @Override // i.v7, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        animating.set(false);
    }

    public void registerBus() {
        try {
            BrowserApp.getBus(this).m7682(this);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public Intent registerReceiverSafe(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        return d43.m4734(this, broadcastReceiver, intentFilter);
    }

    @Override // i.vw0
    public void setActivityResultListener(y2 y2Var) {
        this.activityResultListener = y2Var;
    }

    public tl2 setColorsForDarkTheme(tl2 tl2Var) {
        if (isDarkTheme()) {
            tl2Var.f14171 = R.color.white;
            tl2Var.f14169 = R.color.black;
            tl2Var.f14170 = R.color.black;
        }
        return tl2Var;
    }

    @Override // i.c01
    public void setDisableBackPress(boolean z) {
        this.disableBackPress.set(z);
    }

    public void setDisableFinishAnimation(boolean z) {
        this.disableFinishAnimation.set(z);
    }

    public void setNavigationTitle() {
    }

    public void showBannerAd() {
    }

    public void showBannerAdIfNecessary() {
    }

    @Override // i.tt, android.app.Activity
    public void startActivityForResult(Intent intent, int i2, Bundle bundle) {
        if ((this instanceof BrowserActivity) && intent.getComponent() != null && getPackageName().equals(intent.getComponent().getPackageName())) {
            intent.addFlags(262144);
        }
        super.startActivityForResult(intent, i2, bundle);
        if (d43.m4567(getApplicationContext()).f11145) {
            return;
        }
        animating.set(true);
        overridePendingTransition(R.anim.push_left_in, R.anim.push_left_out);
    }

    public void startActivityForResultSuper(Intent intent, int i2) {
        super.startActivityForResult(intent, i2, null);
    }

    public void startActivitySuper(Intent intent) {
        super.startActivityForResult(intent, -1, null);
    }

    public void unregisterBus() {
        try {
            BrowserApp.getBus(this).m7681(this);
        } catch (Throwable unused) {
        }
    }
}
