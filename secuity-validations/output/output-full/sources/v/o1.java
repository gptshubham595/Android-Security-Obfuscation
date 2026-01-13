package v;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class o1 {

    /* renamed from: a, reason: collision with root package name */
    public final t0 f3286a;

    public o1(o3.a aVar) {
        this.f3286a = new t0(aVar);
    }

    public abstract p1 a(Object obj);

    /* JADX WARN: Multi-variable type inference failed */
    public final q2 b(p1 p1Var, q2 q2Var) {
        j0 j0Var = null;
        if (q2Var instanceof j0) {
            if (p1Var.f3293d) {
                j0Var = (j0) q2Var;
                j0Var.f3236a.setValue(p1Var.a());
            }
        } else if (q2Var instanceof p2) {
            if ((p1Var.f3291b || p1Var.f3294e != null) && !p1Var.f3293d) {
                p2 p2Var = (p2) q2Var;
                if (p3.g.a(p1Var.a(), p2Var.f3296a)) {
                    j0Var = p2Var;
                }
            }
        } else if (q2Var instanceof b0) {
            p1Var.getClass();
            throw null;
        }
        if (j0Var != null) {
            return j0Var;
        }
        if (!p1Var.f3293d) {
            return new p2(p1Var.a());
        }
        Object obj = p1Var.f3294e;
        k2 k2Var = p1Var.f3292c;
        if (k2Var == null) {
            k2Var = u0.f3368i;
        }
        return new j0(new h1(obj, k2Var));
    }
}
