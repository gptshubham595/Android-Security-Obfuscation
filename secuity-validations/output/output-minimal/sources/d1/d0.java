package d1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class d0 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final int b(p0 p0Var, b1.a aVar) {
        p0 p0VarC1 = p0Var.c1();
        if (!(p0VarC1 != null)) {
            a1.a.b("Child of " + p0Var + " cannot be null when calculating alignment line");
        }
        if (p0Var.f1().z().containsKey(aVar)) {
            Integer num = (Integer) p0Var.f1().z().get(aVar);
            if (num != null) {
                return num.intValue();
            }
            return Integer.MIN_VALUE;
        }
        int iB1 = p0VarC1.b1(aVar);
        if (iB1 == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        p0VarC1.u1(true);
        p0Var.t1(true);
        p0Var.r1();
        p0VarC1.u1(false);
        p0Var.t1(false);
        return iB1 + (aVar instanceof b1.f ? y1.m.h(p0VarC1.i1()) : y1.m.g(p0VarC1.i1()));
    }
}
