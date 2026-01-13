package v;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class g4 extends f0.l0 implements t1, f0.w {

    /* renamed from: n, reason: collision with root package name */
    private a f5288n;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static final class a extends f0.m0 {

        /* renamed from: c, reason: collision with root package name */
        private int f5289c;

        public a(long j5, int i5) {
            super(j5);
            this.f5289c = i5;
        }

        @Override // f0.m0
        public void c(f0.m0 m0Var) {
            v3.n.c(m0Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
            this.f5289c = ((a) m0Var).f5289c;
        }

        @Override // f0.m0
        public f0.m0 d(long j5) {
            return new a(j5, this.f5289c);
        }

        public final int i() {
            return this.f5289c;
        }

        public final void j(int i5) {
            this.f5289c = i5;
        }
    }

    public g4(int i5) {
        f0.l lVarM = f0.v.M();
        a aVar = new a(lVarM.i(), i5);
        if (!(lVarM instanceof f0.b)) {
            aVar.g(new a(f0.q.c(1), i5));
        }
        this.f5288n = aVar;
    }

    @Override // f0.w
    public j4 a() {
        return k4.i();
    }

    @Override // f0.k0
    public f0.m0 c() {
        return this.f5288n;
    }

    @Override // v.t1
    public int d() {
        return ((a) f0.v.e0(this.f5288n, this)).i();
    }

    @Override // f0.k0
    public f0.m0 i(f0.m0 m0Var, f0.m0 m0Var2, f0.m0 m0Var3) {
        v3.n.c(m0Var2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        v3.n.c(m0Var3, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        if (((a) m0Var2).i() == ((a) m0Var3).i()) {
            return m0Var2;
        }
        return null;
    }

    @Override // v.t1
    public void k(int i5) {
        f0.l lVarC;
        a aVar = (a) f0.v.K(this.f5288n);
        if (aVar.i() != i5) {
            a aVar2 = this.f5288n;
            synchronized (f0.v.O()) {
                lVarC = f0.l.f2063e.c();
                ((a) f0.v.Z(aVar2, this, lVarC, aVar)).j(i5);
                i3.x xVar = i3.x.f2830a;
            }
            f0.v.X(lVarC, this);
        }
    }

    @Override // f0.k0
    public void o(f0.m0 m0Var) {
        v3.n.c(m0Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.f5288n = (a) m0Var;
    }

    public String toString() {
        return "MutableIntState(value=" + ((a) f0.v.K(this.f5288n)).i() + ")@" + hashCode();
    }
}
