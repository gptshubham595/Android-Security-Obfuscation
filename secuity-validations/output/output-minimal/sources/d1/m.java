package d1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f1717a;

    /* renamed from: b, reason: collision with root package name */
    private i.i0 f1718b;

    /* renamed from: c, reason: collision with root package name */
    private final x1 f1719c = new x1(n.f1737a);

    public m(boolean z4) {
        this.f1717a = z4;
    }

    private final i.i0 f() {
        if (this.f1718b == null) {
            this.f1718b = i.q0.b();
        }
        i.i0 i0Var = this.f1718b;
        v3.n.b(i0Var);
        return i0Var;
    }

    public final void a(g0 g0Var) {
        if (!g0Var.w()) {
            a1.a.b("DepthSortedSet.add called on an unattached node");
        }
        if (this.f1717a) {
            i.i0 i0VarF = f();
            int iE = i0VarF.e(g0Var, Integer.MAX_VALUE);
            if (iE == Integer.MAX_VALUE) {
                i0VarF.u(g0Var, g0Var.R());
            } else {
                if (!(iE == g0Var.R())) {
                    a1.a.b("invalid node depth");
                }
            }
        }
        this.f1719c.add(g0Var);
    }

    public final boolean b(g0 g0Var) {
        boolean zContains = this.f1719c.contains(g0Var);
        if (this.f1717a) {
            if (!(zContains == f().a(g0Var))) {
                a1.a.b("inconsistency in TreeSet");
            }
        }
        return zContains;
    }

    public final boolean c() {
        return this.f1719c.isEmpty();
    }

    public final g0 d() {
        g0 g0Var = (g0) this.f1719c.first();
        e(g0Var);
        return g0Var;
    }

    public final boolean e(g0 g0Var) {
        if (!g0Var.w()) {
            a1.a.b("DepthSortedSet.remove called on an unattached node");
        }
        boolean zRemove = this.f1719c.remove(g0Var);
        if (this.f1717a) {
            i.i0 i0VarF = f();
            if (i0VarF.a(g0Var)) {
                int iC = i0VarF.c(g0Var);
                i0VarF.r(g0Var);
                if (!(iC == (zRemove ? g0Var.R() : Integer.MAX_VALUE))) {
                    a1.a.b("invalid node depth");
                }
            }
        }
        return zRemove;
    }

    public String toString() {
        return this.f1719c.toString();
    }
}
