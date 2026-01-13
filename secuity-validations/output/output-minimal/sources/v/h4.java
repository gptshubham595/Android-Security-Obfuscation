package v;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class h4 extends f0.l0 implements u1, f0.w {

    /* renamed from: n, reason: collision with root package name */
    private a f5301n;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static final class a extends f0.m0 {

        /* renamed from: c, reason: collision with root package name */
        private long f5302c;

        public a(long j5, long j6) {
            super(j5);
            this.f5302c = j6;
        }

        @Override // f0.m0
        public void c(f0.m0 m0Var) {
            v3.n.c(m0Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
            this.f5302c = ((a) m0Var).f5302c;
        }

        @Override // f0.m0
        public f0.m0 d(long j5) {
            return new a(j5, this.f5302c);
        }

        public final long i() {
            return this.f5302c;
        }

        public final void j(long j5) {
            this.f5302c = j5;
        }
    }

    public h4(long j5) {
        f0.l lVarM = f0.v.M();
        a aVar = new a(lVarM.i(), j5);
        if (!(lVarM instanceof f0.b)) {
            aVar.g(new a(f0.q.c(1), j5));
        }
        this.f5301n = aVar;
    }

    @Override // f0.w
    public j4 a() {
        return k4.i();
    }

    @Override // v.u1
    public long b() {
        return ((a) f0.v.e0(this.f5301n, this)).i();
    }

    @Override // f0.k0
    public f0.m0 c() {
        return this.f5301n;
    }

    @Override // v.u1
    public void h(long j5) {
        f0.l lVarC;
        a aVar = (a) f0.v.K(this.f5301n);
        if (aVar.i() != j5) {
            a aVar2 = this.f5301n;
            synchronized (f0.v.O()) {
                lVarC = f0.l.f2063e.c();
                ((a) f0.v.Z(aVar2, this, lVarC, aVar)).j(j5);
                i3.x xVar = i3.x.f2830a;
            }
            f0.v.X(lVarC, this);
        }
    }

    @Override // f0.k0
    public f0.m0 i(f0.m0 m0Var, f0.m0 m0Var2, f0.m0 m0Var3) {
        v3.n.c(m0Var2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        v3.n.c(m0Var3, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        if (((a) m0Var2).i() == ((a) m0Var3).i()) {
            return m0Var2;
        }
        return null;
    }

    @Override // f0.k0
    public void o(f0.m0 m0Var) {
        v3.n.c(m0Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        this.f5301n = (a) m0Var;
    }

    public String toString() {
        return "MutableLongState(value=" + ((a) f0.v.K(this.f5301n)).i() + ")@" + hashCode();
    }
}
