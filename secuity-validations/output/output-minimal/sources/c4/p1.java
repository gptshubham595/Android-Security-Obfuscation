package c4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class p1 extends h4.o implements t0, g1 {

    /* renamed from: p, reason: collision with root package name */
    public q1 f1464p;

    @Override // c4.t0
    public void a() {
        v().z0(this);
    }

    @Override // c4.g1
    public boolean b() {
        return true;
    }

    @Override // c4.g1
    public u1 d() {
        return null;
    }

    @Override // h4.o
    public String toString() {
        return k0.a(this) + '@' + k0.b(this) + "[job@" + k0.b(v()) + ']';
    }

    public final q1 v() {
        q1 q1Var = this.f1464p;
        if (q1Var != null) {
            return q1Var;
        }
        v3.n.o("job");
        return null;
    }

    public abstract boolean w();

    public abstract void x(Throwable th);

    public final void y(q1 q1Var) {
        this.f1464p = q1Var;
    }
}
