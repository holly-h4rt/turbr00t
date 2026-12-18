package i;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class p8 extends ut implements x7 {
    private b8 mDelegate;
    private final d71 mKeyDispatcher;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public p8(Context context, int i2) {
        super(context, r2);
        int i3;
        if (i2 == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i3 = typedValue.resourceId;
        } else {
            i3 = i2;
        }
        this.mKeyDispatcher = new d71() { // from class: i.o8
            @Override // i.d71
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return p8.this.superDispatchKeyEvent(keyEvent);
            }
        };
        b8 delegate = getDelegate();
        if (i2 == 0) {
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            i2 = typedValue2.resourceId;
        }
        ((n8) delegate).f10094 = i2;
        delegate.mo3700();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p8(Context context, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        super(context, 0);
        context.getClass();
        this.mKeyDispatcher = new d71() { // from class: i.o8
            @Override // i.d71
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return p8.this.superDispatchKeyEvent(keyEvent);
            }
        };
        setCancelable(z);
        setOnCancelListener(onCancelListener);
    }

    @Override // i.ut, android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        getDelegate().mo3705(view, layoutParams);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        getDelegate().mo3703();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return e10.m5026(this.mKeyDispatcher, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i2) {
        n8 n8Var = (n8) getDelegate();
        n8Var.m7512();
        return (T) n8Var.f10058.findViewById(i2);
    }

    public b8 getDelegate() {
        b8 b8Var = this.mDelegate;
        if (b8Var != null) {
            return b8Var;
        }
        Boolean bool = b8.f3054;
        n8 n8Var = new n8(getContext(), getWindow(), this, this);
        this.mDelegate = n8Var;
        return n8Var;
    }

    public b2 getSupportActionBar() {
        n8 n8Var = (n8) getDelegate();
        n8Var.m7504();
        return n8Var.f10060;
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        getDelegate().mo3706();
    }

    @Override // i.ut, android.app.Dialog
    public void onCreate(Bundle bundle) {
        getDelegate().mo3704();
        super.onCreate(bundle);
        getDelegate().mo3700();
    }

    @Override // i.ut, android.app.Dialog
    public void onStop() {
        super.onStop();
        n8 n8Var = (n8) getDelegate();
        n8Var.m7504();
        b2 b2Var = n8Var.f10060;
        if (b2Var != null) {
            b2Var.mo3429(false);
        }
    }

    @Override // i.x7
    public void onSupportActionModeFinished(j2 j2Var) {
    }

    @Override // i.x7
    public void onSupportActionModeStarted(j2 j2Var) {
    }

    @Override // i.x7
    public j2 onWindowStartingSupportActionMode(i2 i2Var) {
        return null;
    }

    @Override // i.ut, android.app.Dialog
    public void setContentView(int i2) {
        initializeViewTreeOwners();
        getDelegate().mo3702(i2);
    }

    @Override // i.ut, android.app.Dialog
    public void setContentView(View view) {
        initializeViewTreeOwners();
        getDelegate().mo3696(view);
    }

    @Override // i.ut, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        getDelegate().mo3697(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(int i2) {
        super.setTitle(i2);
        getDelegate().mo3695(getContext().getString(i2));
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        getDelegate().mo3695(charSequence);
    }

    public boolean superDispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean supportRequestWindowFeature(int i2) {
        return getDelegate().mo3701(i2);
    }
}
