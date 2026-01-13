package v;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class i4 extends f0.l0 implements f0.w {

    /* renamed from: n, reason: collision with root package name */
    private final j4 f5332n;

    /* renamed from: o, reason: collision with root package name */
    private a f5333o;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static final class a extends f0.m0 {

        /* renamed from: c, reason: collision with root package name */
        private Object f5334c;

        public a(long j5, Object obj) {
            super(j5);
            this.f5334c = obj;
        }

        @Override // f0.m0
        public void c(f0.m0 m0Var) {
            v3.n.c(m0Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>");
            this.f5334c = ((a) m0Var).f5334c;
        }

        @Override // f0.m0
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public a d(long j5) {
            return new a(f0.v.M().i(), this.f5334c);
        }

        public final Object j() {
            return this.f5334c;
        }

        public final void k(Object obj) {
            this.f5334c = obj;
        }
    }

    public i4(Object obj, j4 j4Var) {
        this.f5332n = j4Var;
        f0.l lVarM = f0.v.M();
        a aVar = new a(lVarM.i(), obj);
        if (!(lVarM instanceof f0.b)) {
            aVar.g(new a(f0.q.c(1), obj));
        }
        this.f5333o = aVar;
    }

    @Override // f0.w
    public j4 a() {
        return this.f5332n;
    }

    @Override // f0.k0
    public f0.m0 c() {
        return this.f5333o;
    }

    @Override // v.v1, v.t4
    public Object getValue() {
        return ((a) f0.v.e0(this.f5333o, this)).j();
    }

    @Override // f0.k0
    public f0.m0 i(f0.m0 m0Var, f0.m0 m0Var2, f0.m0 m0Var3) {
        v3.n.c(m0Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        a aVar = (a) m0Var;
        v3.n.c(m0Var2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        a aVar2 = (a) m0Var2;
        v3.n.c(m0Var3, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        a aVar3 = (a) m0Var3;
        if (a().a(aVar2.j(), aVar3.j())) {
            return m0Var2;
        }
        Object objB = a().b(aVar.j(), aVar2.j(), aVar3.j());
        if (objB == null) {
            return null;
        }
        a aVarD = aVar3.d(aVar3.f());
        aVarD.k(objB);
        return aVarD;
    }

    @Override // f0.k0
    public void o(f0.m0 m0Var) {
        v3.n.c(m0Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        this.f5333o = (a) m0Var;
    }

    @Override // v.v1
    public void setValue(Object obj) {
        f0.l lVarC;
        a aVar = (a) f0.v.K(this.f5333o);
        if (a().a(aVar.j(), obj)) {
            return;
        }
        a aVar2 = this.f5333o;
        synchronized (f0.v.O()) {
            lVarC = f0.l.f2063e.c();
            ((a) f0.v.Z(aVar2, this, lVarC, aVar)).k(obj);
            i3.x xVar = i3.x.f2830a;
        }
        f0.v.X(lVarC, this);
    }

    public String toString() {
        return "MutableState(value=" + ((a) f0.v.K(this.f5333o)).j() + ")@" + hashCode();
    }
}
