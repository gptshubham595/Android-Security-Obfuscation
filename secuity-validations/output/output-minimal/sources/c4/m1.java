package c4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class m1 extends q1 implements t {

    /* renamed from: o, reason: collision with root package name */
    private final boolean f1460o;

    public m1(k1 k1Var) {
        super(true);
        h0(k1Var);
        this.f1460o = L0();
    }

    private final boolean L0() {
        q1 q1VarV;
        q qVarB0 = b0();
        r rVar = qVarB0 instanceof r ? (r) qVarB0 : null;
        if (rVar != null && (q1VarV = rVar.v()) != null) {
            while (!q1VarV.X()) {
                q qVarB02 = q1VarV.b0();
                r rVar2 = qVarB02 instanceof r ? (r) qVarB02 : null;
                if (rVar2 == null || (q1VarV = rVar2.v()) == null) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // c4.q1
    public boolean X() {
        return this.f1460o;
    }

    @Override // c4.q1
    public boolean Y() {
        return true;
    }
}
