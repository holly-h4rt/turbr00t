package i;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ut extends Dialog implements k81, es1, ob2 {
    private n81 _lifecycleRegistry;
    private final ds1 onBackPressedDispatcher;
    private final mb2 savedStateRegistryController;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ut(Context context, int i2) {
        super(context, i2);
        context.getClass();
        this.savedStateRegistryController = new mb2(new nb2(this, new ga(this, 10)));
        this.onBackPressedDispatcher = new ds1(new n1(this, 9));
    }

    public static /* synthetic */ void getOnBackPressedDispatcher$annotations() {
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m9546(ut utVar) {
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        initializeViewTreeOwners();
        super.addContentView(view, layoutParams);
    }

    @Override // i.k81
    public e81 getLifecycle() {
        n81 n81Var = this._lifecycleRegistry;
        if (n81Var != null) {
            return n81Var;
        }
        n81 n81Var2 = new n81(this);
        this._lifecycleRegistry = n81Var2;
        return n81Var2;
    }

    @Override // i.es1
    public final ds1 getOnBackPressedDispatcher() {
        return this.onBackPressedDispatcher;
    }

    @Override // i.ob2
    public lb2 getSavedStateRegistry() {
        return this.savedStateRegistryController.f9543;
    }

    public void initializeViewTreeOwners() {
        Window window = getWindow();
        window.getClass();
        View decorView = window.getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        Window window2 = getWindow();
        window2.getClass();
        View decorView2 = window2.getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        Window window3 = getWindow();
        window3.getClass();
        View decorView3 = window3.getDecorView();
        decorView3.getClass();
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        this.onBackPressedDispatcher.m4914();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            ds1 ds1Var = this.onBackPressedDispatcher;
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.getClass();
            ds1Var.getClass();
            ds1Var.f4589 = onBackInvokedDispatcher;
            ds1Var.m4911(ds1Var.f4592);
        }
        this.savedStateRegistryController.m7208(bundle);
        n81 n81Var = this._lifecycleRegistry;
        if (n81Var == null) {
            n81Var = new n81(this);
            this._lifecycleRegistry = n81Var;
        }
        n81Var.m7516(c81.ON_CREATE);
    }

    @Override // android.app.Dialog
    public Bundle onSaveInstanceState() {
        Bundle onSaveInstanceState = super.onSaveInstanceState();
        onSaveInstanceState.getClass();
        this.savedStateRegistryController.m7207(onSaveInstanceState);
        return onSaveInstanceState;
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        n81 n81Var = this._lifecycleRegistry;
        if (n81Var == null) {
            n81Var = new n81(this);
            this._lifecycleRegistry = n81Var;
        }
        n81Var.m7516(c81.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        n81 n81Var = this._lifecycleRegistry;
        if (n81Var == null) {
            n81Var = new n81(this);
            this._lifecycleRegistry = n81Var;
        }
        n81Var.m7516(c81.ON_DESTROY);
        this._lifecycleRegistry = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i2) {
        initializeViewTreeOwners();
        super.setContentView(i2);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        view.getClass();
        initializeViewTreeOwners();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        initializeViewTreeOwners();
        super.setContentView(view, layoutParams);
    }
}
