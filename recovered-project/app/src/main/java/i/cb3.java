package i;

import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class cb3 {
    public static final int DISPATCH_MODE_CONTINUE_ON_SUBTREE = 1;
    public static final int DISPATCH_MODE_STOP = 0;
    ac3 mDispachedInsets;
    private final int mDispatchMode = 0;

    public final int getDispatchMode() {
        return this.mDispatchMode;
    }

    public abstract void onEnd(kb3 kb3Var);

    public abstract void onPrepare(kb3 kb3Var);

    public abstract ac3 onProgress(ac3 ac3Var, List list);

    public abstract bb3 onStart(kb3 kb3Var, bb3 bb3Var);
}
