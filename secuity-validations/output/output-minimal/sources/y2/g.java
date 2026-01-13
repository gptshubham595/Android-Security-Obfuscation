package y2;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    private c f6175a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f6176b;

    protected final void a() {
        c cVar = this.f6175a;
        if (cVar == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (!this.f6176b) {
            cVar.g(this, -1, null);
        }
        cVar.d(this, -1);
        this.f6176b = false;
    }

    protected final void b() {
        c cVar = this.f6175a;
        if (cVar == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (!this.f6176b) {
            cVar.g(this, -1, null);
        }
        cVar.e(this, -1);
        this.f6176b = false;
    }

    protected final void c(b bVar) {
        v3.n.e(bVar, "event");
        c cVar = this.f6175a;
        if (cVar == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (this.f6176b) {
            cVar.f(this, -1, bVar);
        }
    }

    protected final void d(b bVar) {
        v3.n.e(bVar, "event");
        c cVar = this.f6175a;
        if (cVar == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (this.f6176b) {
            return;
        }
        cVar.g(this, -1, bVar);
        this.f6176b = true;
    }

    public final void e(c cVar) {
        v3.n.e(cVar, "dispatcher");
        i(cVar);
    }

    public final void f(boolean z4) {
        j(z4);
    }

    public final void g(f fVar) {
        v3.n.e(fVar, "history");
        k(fVar);
    }

    public final c h() {
        return this.f6175a;
    }

    protected void i(c cVar) {
        v3.n.e(cVar, "dispatcher");
    }

    protected void k(f fVar) {
        v3.n.e(fVar, "history");
    }

    public final void l(c cVar) {
        this.f6175a = cVar;
    }

    protected void j(boolean z4) {
    }
}
