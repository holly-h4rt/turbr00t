package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class h61 extends c41 {
    private static final long serialVersionUID = 123;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final z51 f6490;

    public h61(String str, z51 z51Var, Exception exc) {
        super(str, exc);
        this.f6490 = z51Var;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        if (message == null) {
            message = "N/A";
        }
        z51 z51Var = this.f6490;
        if (z51Var == null) {
            return message;
        }
        StringBuilder sb = new StringBuilder(100);
        sb.append(message);
        sb.append("\n at ");
        sb.append(z51Var.toString());
        return sb.toString();
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return getClass().getName() + ": " + getMessage();
    }
}
