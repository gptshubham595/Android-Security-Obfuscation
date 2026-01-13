package s0;

import p0.f1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private c f4741a;

    /* renamed from: b, reason: collision with root package name */
    private c f4742b;

    /* renamed from: c, reason: collision with root package name */
    private i.n0 f4743c;

    /* renamed from: d, reason: collision with root package name */
    private i.n0 f4744d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f4745e;

    public final boolean i(c cVar) {
        if (!this.f4745e) {
            f1.a("Only add dependencies during a tracking");
        }
        i.n0 n0Var = this.f4743c;
        if (n0Var != null) {
            v3.n.b(n0Var);
            n0Var.h(cVar);
        } else if (this.f4741a != null) {
            i.n0 n0VarB = i.z0.b();
            c cVar2 = this.f4741a;
            v3.n.b(cVar2);
            n0VarB.h(cVar2);
            n0VarB.h(cVar);
            this.f4743c = n0VarB;
            this.f4741a = null;
        } else {
            this.f4741a = cVar;
        }
        i.n0 n0Var2 = this.f4744d;
        if (n0Var2 != null) {
            v3.n.b(n0Var2);
            return !n0Var2.y(cVar);
        }
        if (this.f4742b != cVar) {
            return true;
        }
        this.f4742b = null;
        return false;
    }
}
