package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class uk2 extends cx implements tq0 {
    private final int arity;

    public uk2(int i2, bx bxVar) {
        super(bxVar);
        this.arity = i2;
    }

    @Override // i.tq0
    public int getArity() {
        return this.arity;
    }

    @Override // i.mg
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String renderLambdaToString = a42.f2510.renderLambdaToString(this);
        renderLambdaToString.getClass();
        return renderLambdaToString;
    }
}
