package acr.browser.lightning.dialog;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import i.bi1;
import i.d43;
import i.di1;
import i.ei1;
import i.ek;
import i.gk;
import i.jk;
import i.m30;
import i.mi1;
import i.rk;
import i.s4;
import i.z4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class BrowserDialog {

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public interface EditorListener {
        void onClick(String str);
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static abstract class Item {
        private boolean confirm;
        private boolean mCondition;
        private String mId;
        private int mOrderId;
        private final int mTitle;
        private CharSequence mTitleText;

        public Item(int i2) {
            this.mCondition = true;
            this.confirm = false;
            this.mTitle = i2;
        }

        public Item(int i2, boolean z) {
            this(i2);
            this.mCondition = z;
        }

        public Item(String str, int i2) {
            this(i2);
            this.mId = str;
        }

        public Item(String str, int i2, CharSequence charSequence) {
            this(i2);
            this.mId = str;
            this.mTitleText = charSequence;
        }

        public Item(String str, int i2, boolean z) {
            this(i2);
            this.mId = str;
            this.mCondition = z;
        }

        public CharSequence getTitle(Context context) {
            return TextUtils.isEmpty(this.mTitleText) ? context.getString(this.mTitle) : this.mTitleText;
        }

        public String getId() {
            return this.mId;
        }

        public int getOrderId() {
            return this.mOrderId;
        }

        public CharSequence getTitleText() {
            return this.mTitleText;
        }

        public boolean isConditionMet() {
            return this.mCondition;
        }

        public boolean isConfirm() {
            return this.confirm;
        }

        public abstract void onClick();

        public void setConditionMet(boolean z) {
            this.mCondition = z;
        }

        public Item setConfirm(boolean z) {
            this.confirm = z;
            return this;
        }

        public void setOrderId(int i2) {
            this.mOrderId = i2;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public interface Listener {
        void onClick();
    }

    public static /* synthetic */ void lambda$showEditText$2(mi1 mi1Var, CharSequence charSequence) {
    }

    public static void lambda$showEditText$3(DialogInterface dialogInterface) {
        MaterialEditText materialEditText;
        try {
            if (!(dialogInterface instanceof mi1) || (materialEditText = ((mi1) dialogInterface).f9660) == null) {
                return;
            }
            materialEditText.setImeOptions(materialEditText.getImeOptions() | 16777216);
        } catch (Throwable unused) {
        }
    }

    public static void lambda$showEditText$5(AtomicBoolean atomicBoolean, EditorListener editorListener, DialogInterface dialogInterface) {
        if (atomicBoolean.get() && (dialogInterface instanceof mi1)) {
            editorListener.onClick(((mi1) dialogInterface).f9660.getText().toString());
        }
    }

    public static void lambda$showEditText$6(EditorListener editorListener, mi1 mi1Var, m30 m30Var) {
        editorListener.onClick(mi1Var.f9660.getText().toString());
    }

    public static /* synthetic */ void lambda$showWithDismissListener$0(Item item, mi1 mi1Var) {
        item.onClick();
        mi1Var.dismiss();
    }

    public static void lambda$showWithDismissListener$1(List list, Activity activity, mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        Item item = (Item) list.get(i2);
        z4 z4Var = new z4(14, item, mi1Var);
        if (item.isConfirm()) {
            idm.internet.download.manager.a.m10846(activity, item.getTitle(activity), z4Var, false);
        } else {
            z4Var.run();
        }
    }

    public static void show(Activity activity, int i2, Item... itemArr) {
        show(activity, activity.getString(i2), itemArr);
    }

    public static void show(Activity activity, String str, int i2, di1 di1Var, Item... itemArr) {
        showWithDismissListener(activity, str, i2, di1Var, null, itemArr);
    }

    public static void show(Activity activity, String str, Item... itemArr) {
        show(activity, str, 0, null, itemArr);
    }

    public static void show(Activity activity, Item... itemArr) {
        show(activity, (String) null, itemArr);
    }

    public static void showEditText(Activity activity, int i2, int i3, int i4, EditorListener editorListener, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        showEditText(activity, i2, i3, str, i4, editorListener, z, z2, z3, z4);
    }

    public static void showEditText(Activity activity, int i2, int i3, String str, int i4, EditorListener editorListener, boolean z, boolean z2, boolean z3, boolean z4) {
        ei1 ei1Var = new ei1(activity);
        ei1Var.title(i2).showKeyboard(z4);
        ei1Var.input(activity.getString(i3), str, new jk(1)).positiveText(i4);
        if (z) {
            ei1Var.showListener(new gk(1));
        }
        if (z2) {
            ei1Var.negativeText(R.string.action_cancel);
        }
        if (z3) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            ei1Var.onPositive(new rk(atomicBoolean));
            ei1Var.dismissListener(new ek(2, atomicBoolean, editorListener));
        } else {
            ei1Var.onPositive(new bi1(editorListener, 18));
        }
        ei1Var.show();
    }

    public static mi1 showWithDismissListener(Activity activity, String str, int i2, di1 di1Var, DialogInterface.OnDismissListener onDismissListener, Item... itemArr) {
        ei1 autoDismiss = new ei1(activity).autoDismiss(false);
        if (onDismissListener != null) {
            autoDismiss.dismissListener(onDismissListener);
        }
        autoDismiss.title(d43.m4429(str)).titleMaxLineCount(2);
        if (di1Var != null) {
            autoDismiss.titleRightIcon(i2, di1Var);
        }
        ArrayList arrayList = new ArrayList(1);
        if (itemArr != null) {
            for (Item item : itemArr) {
                if (item != null && item.isConditionMet()) {
                    arrayList.add(item);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Item) it.next()).getTitle(activity));
        }
        return autoDismiss.items(arrayList2).itemsCallback(new s4(8, arrayList, activity)).show();
    }
}
