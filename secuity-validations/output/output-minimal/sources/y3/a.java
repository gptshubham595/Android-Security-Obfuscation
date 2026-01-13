package y3;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class a implements b {

    /* renamed from: m, reason: collision with root package name */
    private final float f6202m;

    /* renamed from: n, reason: collision with root package name */
    private final float f6203n;

    public a(float f5, float f6) {
        this.f6202m = f5;
        this.f6203n = f6;
    }

    @Override // y3.c
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Float c() {
        return Float.valueOf(this.f6203n);
    }

    @Override // y3.c
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Float b() {
        return Float.valueOf(this.f6202m);
    }

    public boolean e() {
        return this.f6202m > this.f6203n;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        if (e() && ((a) obj).e()) {
            return true;
        }
        a aVar = (a) obj;
        return this.f6202m == aVar.f6202m && this.f6203n == aVar.f6203n;
    }

    public int hashCode() {
        if (e()) {
            return -1;
        }
        return (Float.hashCode(this.f6202m) * 31) + Float.hashCode(this.f6203n);
    }

    public String toString() {
        return this.f6202m + ".." + this.f6203n;
    }
}
