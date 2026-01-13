package y1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class e implements d {

    /* renamed from: m, reason: collision with root package name */
    private final float f6118m;

    /* renamed from: n, reason: collision with root package name */
    private final float f6119n;

    public e(float f5, float f6) {
        this.f6118m = f5;
        this.f6119n = f6;
    }

    @Override // y1.k
    public float J() {
        return this.f6119n;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Float.compare(this.f6118m, eVar.f6118m) == 0 && Float.compare(this.f6119n, eVar.f6119n) == 0;
    }

    @Override // y1.d
    public float getDensity() {
        return this.f6118m;
    }

    public int hashCode() {
        return (Float.hashCode(this.f6118m) * 31) + Float.hashCode(this.f6119n);
    }

    public String toString() {
        return "DensityImpl(density=" + this.f6118m + ", fontScale=" + this.f6119n + ')';
    }
}
