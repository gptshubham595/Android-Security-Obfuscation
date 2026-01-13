package y1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class g implements d {

    /* renamed from: m, reason: collision with root package name */
    private final float f6120m;

    /* renamed from: n, reason: collision with root package name */
    private final float f6121n;

    /* renamed from: o, reason: collision with root package name */
    private final z1.a f6122o;

    public g(float f5, float f6, z1.a aVar) {
        this.f6120m = f5;
        this.f6121n = f6;
        this.f6122o = aVar;
    }

    @Override // y1.k
    public float J() {
        return this.f6121n;
    }

    @Override // y1.k
    public long R(float f5) {
        return v.d(this.f6122o.a(f5));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Float.compare(this.f6120m, gVar.f6120m) == 0 && Float.compare(this.f6121n, gVar.f6121n) == 0 && v3.n.a(this.f6122o, gVar.f6122o);
    }

    @Override // y1.k
    public float g0(long j5) {
        if (w.g(u.g(j5), w.f6153b.b())) {
            return h.e(this.f6122o.b(u.h(j5)));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    @Override // y1.d
    public float getDensity() {
        return this.f6120m;
    }

    public int hashCode() {
        return (((Float.hashCode(this.f6120m) * 31) + Float.hashCode(this.f6121n)) * 31) + this.f6122o.hashCode();
    }

    public String toString() {
        return "DensityWithConverter(density=" + this.f6120m + ", fontScale=" + this.f6121n + ", converter=" + this.f6122o + ')';
    }
}
