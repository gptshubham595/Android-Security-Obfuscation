package g4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class w implements m3.d, o3.e {

    /* renamed from: m, reason: collision with root package name */
    private final m3.d f2363m;

    /* renamed from: n, reason: collision with root package name */
    private final m3.g f2364n;

    public w(m3.d dVar, m3.g gVar) {
        this.f2363m = dVar;
        this.f2364n = gVar;
    }

    @Override // m3.d
    public m3.g d() {
        return this.f2364n;
    }

    @Override // o3.e
    public o3.e g() {
        m3.d dVar = this.f2363m;
        if (dVar instanceof o3.e) {
            return (o3.e) dVar;
        }
        return null;
    }

    @Override // m3.d
    public void v(Object obj) {
        this.f2363m.v(obj);
    }
}
