package c4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class w0 extends d0 {

    /* renamed from: o, reason: collision with root package name */
    private long f1503o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f1504p;

    /* renamed from: q, reason: collision with root package name */
    private j3.j f1505q;

    public static /* synthetic */ void D(w0 w0Var, boolean z4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i5 & 1) != 0) {
            z4 = false;
        }
        w0Var.C(z4);
    }

    private final long E(boolean z4) {
        return z4 ? 4294967296L : 1L;
    }

    public static /* synthetic */ void I(w0 w0Var, boolean z4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i5 & 1) != 0) {
            z4 = false;
        }
        w0Var.H(z4);
    }

    public final void C(boolean z4) {
        long jE = this.f1503o - E(z4);
        this.f1503o = jE;
        if (jE <= 0 && this.f1504p) {
            shutdown();
        }
    }

    public final void F(q0 q0Var) {
        j3.j jVar = this.f1505q;
        if (jVar == null) {
            jVar = new j3.j();
            this.f1505q = jVar;
        }
        jVar.addLast(q0Var);
    }

    protected long G() {
        j3.j jVar = this.f1505q;
        return (jVar == null || jVar.isEmpty()) ? Long.MAX_VALUE : 0L;
    }

    public final void H(boolean z4) {
        this.f1503o += E(z4);
        if (z4) {
            return;
        }
        this.f1504p = true;
    }

    public final boolean J() {
        return this.f1503o >= E(true);
    }

    public final boolean K() {
        j3.j jVar = this.f1505q;
        if (jVar != null) {
            return jVar.isEmpty();
        }
        return true;
    }

    public abstract long L();

    public final boolean M() {
        q0 q0Var;
        j3.j jVar = this.f1505q;
        if (jVar == null || (q0Var = (q0) jVar.q()) == null) {
            return false;
        }
        q0Var.run();
        return true;
    }

    public boolean N() {
        return false;
    }

    public abstract void shutdown();

    @Override // c4.d0
    public final d0 v(int i5, String str) {
        h4.l.a(i5);
        return h4.l.b(this, str);
    }
}
