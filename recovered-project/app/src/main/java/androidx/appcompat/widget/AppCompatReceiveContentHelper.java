package androidx.appcompat.widget;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
import i.i63;
import i.qw;
import i.rw;
import i.sw;
import java.util.Objects;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class AppCompatReceiveContentHelper {
    private static final String LOG_TAG = "ReceiveContent";

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class OnDropApi24Impl {
        private OnDropApi24Impl() {
        }

        public static boolean onDropForTextView(DragEvent dragEvent, TextView textView, Activity activity) {
            rw rwVar;
            activity.requestDragAndDropPermissions(dragEvent);
            int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
            textView.beginBatchEdit();
            try {
                Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
                ClipData clipData = dragEvent.getClipData();
                if (Build.VERSION.SDK_INT >= 31) {
                    rwVar = new qw(clipData, 3);
                } else {
                    sw swVar = new sw();
                    swVar.f13635 = clipData;
                    swVar.f13637 = 3;
                    rwVar = swVar;
                }
                i63.m6027(textView, rwVar.build());
                textView.endBatchEdit();
                return true;
            } catch (Throwable th) {
                textView.endBatchEdit();
                throw th;
            }
        }

        public static boolean onDropForView(DragEvent dragEvent, View view, Activity activity) {
            rw rwVar;
            activity.requestDragAndDropPermissions(dragEvent);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                rwVar = new qw(clipData, 3);
            } else {
                sw swVar = new sw();
                swVar.f13635 = clipData;
                swVar.f13637 = 3;
                rwVar = swVar;
            }
            i63.m6027(view, rwVar.build());
            return true;
        }
    }

    private AppCompatReceiveContentHelper() {
    }

    public static boolean maybeHandleDragEventViaPerformReceiveContent(View view, DragEvent dragEvent) {
        if (Build.VERSION.SDK_INT >= 31 || dragEvent.getLocalState() != null || i63.m6036(view) == null) {
            return false;
        }
        Activity tryGetActivity = tryGetActivity(view);
        if (tryGetActivity == null) {
            Objects.toString(view);
            return false;
        }
        if (dragEvent.getAction() == 1) {
            return !(view instanceof TextView);
        }
        if (dragEvent.getAction() == 3) {
            return view instanceof TextView ? OnDropApi24Impl.onDropForTextView(dragEvent, (TextView) view, tryGetActivity) : OnDropApi24Impl.onDropForView(dragEvent, view, tryGetActivity);
        }
        return false;
    }

    public static boolean maybeHandleMenuActionViaPerformReceiveContent(TextView textView, int i2) {
        rw rwVar;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 31 || i63.m6036(textView) == null) {
            return false;
        }
        if (i2 != 16908322 && i2 != 16908337) {
            return false;
        }
        ClipboardManager clipboardManager = (ClipboardManager) textView.getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            if (i3 >= 31) {
                rwVar = new qw(primaryClip, 1);
            } else {
                sw swVar = new sw();
                swVar.f13635 = primaryClip;
                swVar.f13637 = 1;
                rwVar = swVar;
            }
            rwVar.setFlags(i2 != 16908322 ? 1 : 0);
            i63.m6027(textView, rwVar.build());
        }
        return true;
    }

    public static Activity tryGetActivity(View view) {
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }
}
