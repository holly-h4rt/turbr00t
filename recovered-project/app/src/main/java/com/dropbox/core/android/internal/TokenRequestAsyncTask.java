package com.dropbox.core.android.internal;

import android.os.AsyncTask;
import com.dropbox.core.DbxAuthFinish;
import com.dropbox.core.DbxException;
import com.dropbox.core.DbxHost;
import com.dropbox.core.DbxPKCEManager;
import com.dropbox.core.DbxRequestConfig;
import kotlin.Metadata;

/* compiled from: RBMods */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00122\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0012B-\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ'\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0016\u0010\u000f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00020\u0010\"\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0002\u0010\u0011R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/dropbox/core/android/internal/TokenRequestAsyncTask;", "Landroid/os/AsyncTask;", "Ljava/lang/Void;", "Lcom/dropbox/core/DbxAuthFinish;", "code", "", "mPKCEManager", "Lcom/dropbox/core/DbxPKCEManager;", "requestConfig", "Lcom/dropbox/core/DbxRequestConfig;", "appKey", "host", "Lcom/dropbox/core/DbxHost;", "(Ljava/lang/String;Lcom/dropbox/core/DbxPKCEManager;Lcom/dropbox/core/DbxRequestConfig;Ljava/lang/String;Lcom/dropbox/core/DbxHost;)V", "doInBackground", "params", "", "([Ljava/lang/Void;)Lcom/dropbox/core/DbxAuthFinish;", "Companion", "android_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes.dex */
public final class TokenRequestAsyncTask extends AsyncTask<Void, Void, DbxAuthFinish> {
    private static final String TAG = "TokenRequestAsyncTask";
    private final String appKey;
    private final String code;
    private final DbxHost host;
    private final DbxPKCEManager mPKCEManager;
    private final DbxRequestConfig requestConfig;

    public TokenRequestAsyncTask(String str, DbxPKCEManager dbxPKCEManager, DbxRequestConfig dbxRequestConfig, String str2, DbxHost dbxHost) {
        str.getClass();
        dbxPKCEManager.getClass();
        dbxRequestConfig.getClass();
        str2.getClass();
        dbxHost.getClass();
        this.code = str;
        this.mPKCEManager = dbxPKCEManager;
        this.requestConfig = dbxRequestConfig;
        this.appKey = str2;
        this.host = dbxHost;
    }

    @Override // android.os.AsyncTask
    public DbxAuthFinish doInBackground(Void... params) {
        params.getClass();
        try {
            return this.mPKCEManager.makeTokenRequest(this.requestConfig, this.code, this.appKey, null, this.host);
        } catch (DbxException e) {
            e.getMessage();
            return null;
        }
    }
}
