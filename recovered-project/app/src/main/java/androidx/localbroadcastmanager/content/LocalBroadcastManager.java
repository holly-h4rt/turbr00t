package androidx.localbroadcastmanager.content;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import i.cb1;
import i.k5;
import i.yy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class LocalBroadcastManager {
    private static final boolean DEBUG = false;
    static final int MSG_EXEC_PENDING_BROADCASTS = 1;
    private static final String TAG = "LocalBroadcastManager";
    private static LocalBroadcastManager mInstance;
    private static final Object mLock = new Object();
    private final Context mAppContext;
    private final Handler mHandler;
    private final HashMap<BroadcastReceiver, ArrayList<cb1>> mReceivers = new HashMap<>();
    private final HashMap<String, ArrayList<cb1>> mActions = new HashMap<>();
    private final ArrayList<yy> mPendingBroadcasts = new ArrayList<>();

    private LocalBroadcastManager(Context context) {
        this.mAppContext = context;
        this.mHandler = new k5(this, context.getMainLooper());
    }

    public static LocalBroadcastManager getInstance(Context context) {
        LocalBroadcastManager localBroadcastManager;
        synchronized (mLock) {
            localBroadcastManager = mInstance;
            if (localBroadcastManager == null) {
                localBroadcastManager = new LocalBroadcastManager(context.getApplicationContext());
                mInstance = localBroadcastManager;
            }
        }
        return localBroadcastManager;
    }

    public void executePendingBroadcasts() {
        int size;
        yy[] yyVarArr;
        while (true) {
            synchronized (this.mReceivers) {
                size = this.mPendingBroadcasts.size();
                if (size <= 0) {
                    return;
                }
                yyVarArr = new yy[size];
                this.mPendingBroadcasts.toArray(yyVarArr);
                this.mPendingBroadcasts.clear();
            }
            for (int i2 = 0; i2 < size; i2++) {
                yy yyVar = yyVarArr[i2];
                int size2 = ((ArrayList) yyVar.f17018).size();
                for (int i3 = 0; i3 < size2; i3++) {
                    cb1 cb1Var = (cb1) ((ArrayList) yyVar.f17018).get(i3);
                    if (!cb1Var.f3635) {
                        cb1Var.f3636.onReceive(this.mAppContext, (Intent) yyVar.f17017);
                    }
                }
            }
        }
    }

    public void registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.mReceivers) {
            cb1 cb1Var = new cb1(broadcastReceiver, intentFilter);
            ArrayList<cb1> arrayList = this.mReceivers.get(broadcastReceiver);
            if (arrayList == null) {
                arrayList = new ArrayList<>(1);
                this.mReceivers.put(broadcastReceiver, arrayList);
            }
            arrayList.add(cb1Var);
            for (int i2 = 0; i2 < intentFilter.countActions(); i2++) {
                String action = intentFilter.getAction(i2);
                ArrayList<cb1> arrayList2 = this.mActions.get(action);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>(1);
                    this.mActions.put(action, arrayList2);
                }
                arrayList2.add(cb1Var);
            }
        }
    }

    public boolean sendBroadcast(Intent intent) {
        synchronized (this.mReceivers) {
            String action = intent.getAction();
            String resolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.mAppContext.getContentResolver());
            Uri data = intent.getData();
            String scheme = intent.getScheme();
            Set<String> categories = intent.getCategories();
            boolean z = (intent.getFlags() & 8) != 0;
            if (z) {
                intent.toString();
            }
            ArrayList<cb1> arrayList = this.mActions.get(intent.getAction());
            if (arrayList != null) {
                if (z) {
                    arrayList.toString();
                }
                ArrayList arrayList2 = null;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    cb1 cb1Var = arrayList.get(i2);
                    if (z) {
                        Objects.toString(cb1Var.f3637);
                    }
                    if (!cb1Var.f3638 && cb1Var.f3637.match(action, resolveTypeIfNeeded, scheme, data, categories, TAG) >= 0) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(cb1Var);
                        cb1Var.f3638 = true;
                    }
                }
                if (arrayList2 != null) {
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        ((cb1) arrayList2.get(i3)).f3638 = false;
                    }
                    this.mPendingBroadcasts.add(new yy(intent, arrayList2, false));
                    if (!this.mHandler.hasMessages(1)) {
                        this.mHandler.sendEmptyMessage(1);
                    }
                    return true;
                }
            }
            return false;
        }
    }

    public void sendBroadcastSync(Intent intent) {
        if (sendBroadcast(intent)) {
            executePendingBroadcasts();
        }
    }

    public void unregisterReceiver(BroadcastReceiver broadcastReceiver) {
        synchronized (this.mReceivers) {
            ArrayList<cb1> remove = this.mReceivers.remove(broadcastReceiver);
            if (remove != null) {
                for (int size = remove.size() - 1; size >= 0; size--) {
                    cb1 cb1Var = remove.get(size);
                    cb1Var.f3635 = true;
                    for (int i2 = 0; i2 < cb1Var.f3637.countActions(); i2++) {
                        String action = cb1Var.f3637.getAction(i2);
                        ArrayList<cb1> arrayList = this.mActions.get(action);
                        if (arrayList != null) {
                            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                                cb1 cb1Var2 = arrayList.get(size2);
                                if (cb1Var2.f3636 == broadcastReceiver) {
                                    cb1Var2.f3635 = true;
                                    arrayList.remove(size2);
                                }
                            }
                            if (arrayList.size() <= 0) {
                                this.mActions.remove(action);
                            }
                        }
                    }
                }
            }
        }
    }
}
