package i;

import acr.browser.lightning.activity.BrowserHistoryActivity;
import acr.browser.lightning.activity.ObjectCrudActivity;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FcmBroadcastProcessor;
import idm.internet.download.manager.AdblockWhitelistActivity;
import idm.internet.download.manager.MainActivity;
import java.util.ArrayList;
import java.util.Collection;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class s3 implements li1, j62, Continuation {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f13304;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f13305;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f13306;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ boolean f13307;

    public /* synthetic */ s3(ObjectCrudActivity objectCrudActivity, boolean z, Collection collection) {
        this.f13304 = 5;
        this.f13306 = objectCrudActivity;
        this.f13307 = z;
        this.f13305 = collection;
    }

    public /* synthetic */ s3(Context context, Object obj, boolean z, int i2) {
        this.f13304 = i2;
        this.f13306 = context;
        this.f13305 = obj;
        this.f13307 = z;
    }

    public /* synthetic */ s3(boolean z, rr rrVar, ArrayList arrayList) {
        this.f13304 = 2;
        this.f13307 = z;
        this.f13306 = rrVar;
        this.f13305 = arrayList;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f13304;
        boolean z = this.f13307;
        Object obj = this.f13305;
        Object obj2 = this.f13306;
        if (i2 == 0) {
            int i3 = AdblockWhitelistActivity.f17534;
            new x3((AdblockWhitelistActivity) obj2, mi1Var, (Collection) obj, z, mi1Var).execute();
        } else {
            if (i2 == 1) {
                ((BrowserHistoryActivity) obj2).lambda$deleteHistory$14((Collection) obj, z, mi1Var, m30Var);
                return;
            }
            if (i2 != 4) {
                ((ObjectCrudActivity) obj2).lambda$deleteRecords$5(z, (Collection) obj, mi1Var, m30Var);
                return;
            }
            MainActivity mainActivity = (MainActivity) obj2;
            int i4 = MainActivity.f17890;
            mi1Var.dismiss();
            rz0.m9039(mainActivity, new lx0((String) obj), z ? 151 : 150);
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        Task lambda$startMessagingService$2;
        lambda$startMessagingService$2 = FcmBroadcastProcessor.lambda$startMessagingService$2((Context) this.f13306, (Intent) this.f13305, this.f13307, task);
        return lambda$startMessagingService$2;
    }

    @Override // i.j62
    /* renamed from: ۦۖۨ */
    public boolean mo4981(b01 b01Var) {
        rr rrVar = (rr) this.f13306;
        ArrayList arrayList = (ArrayList) this.f13305;
        cy cyVar = (cy) b01Var;
        if ((!this.f13307 && (!cyVar.m4144() || cyVar.m4143())) || !cyVar.m4147(rrVar)) {
            return true;
        }
        arrayList.add(cyVar);
        return true;
    }
}
