package i;

import android.os.AsyncTask;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class xt1 extends AsyncTask {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ mf0 f16385;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ yt1 f16386;

    public xt1(mf0 mf0Var, yt1 yt1Var) {
        this.f16385 = mf0Var;
        this.f16386 = yt1Var;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        try {
            return this.f16385.m7216();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        this.f16386.onGenerated((au1) obj);
    }
}
