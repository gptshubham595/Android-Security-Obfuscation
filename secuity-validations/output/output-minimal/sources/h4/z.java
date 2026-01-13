package h4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class z extends c4.a implements o3.e {

    /* renamed from: p, reason: collision with root package name */
    public final m3.d f2513p;

    public z(m3.g gVar, m3.d dVar) {
        super(gVar, true, true);
        this.f2513p = dVar;
    }

    @Override // c4.q1
    protected void H(Object obj) {
        i.b(n3.b.c(this.f2513p), c4.x.a(obj, this.f2513p));
    }

    @Override // c4.a
    protected void L0(Object obj) {
        m3.d dVar = this.f2513p;
        dVar.v(c4.x.a(obj, dVar));
    }

    @Override // o3.e
    public final o3.e g() {
        m3.d dVar = this.f2513p;
        if (dVar instanceof o3.e) {
            return (o3.e) dVar;
        }
        return null;
    }

    @Override // c4.q1
    protected final boolean l0() {
        return true;
    }
}
