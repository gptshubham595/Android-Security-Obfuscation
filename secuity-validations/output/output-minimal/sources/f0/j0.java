package f0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class j0 extends m0 {

    /* renamed from: c, reason: collision with root package name */
    private y.e f2059c;

    /* renamed from: d, reason: collision with root package name */
    private int f2060d;

    /* renamed from: e, reason: collision with root package name */
    private int f2061e;

    public j0(long j5, y.e eVar) {
        super(j5);
        this.f2059c = eVar;
    }

    @Override // f0.m0
    public void c(m0 m0Var) {
        synchronized (b0.f2002a) {
            v3.n.c(m0Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.StateListStateRecord>");
            this.f2059c = ((j0) m0Var).f2059c;
            this.f2060d = ((j0) m0Var).f2060d;
            this.f2061e = ((j0) m0Var).f2061e;
            i3.x xVar = i3.x.f2830a;
        }
    }

    @Override // f0.m0
    public m0 d(long j5) {
        return new j0(j5, this.f2059c);
    }

    public final y.e i() {
        return this.f2059c;
    }

    public final int j() {
        return this.f2060d;
    }

    public final int k() {
        return this.f2061e;
    }

    public final void l(y.e eVar) {
        this.f2059c = eVar;
    }

    public final void m(int i5) {
        this.f2060d = i5;
    }

    public final void n(int i5) {
        this.f2061e = i5;
    }
}
