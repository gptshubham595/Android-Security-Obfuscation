package n;

import o0.k;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class e implements b {

    /* renamed from: a, reason: collision with root package name */
    private final float f3547a;

    public e(float f5) {
        this.f3547a = f5;
        if (f5 < 0.0f || f5 > 100.0f) {
            throw new IllegalArgumentException("The percent should be in the range of [0, 100]");
        }
    }

    @Override // n.b
    public float a(long j5, y1.d dVar) {
        return k.g(j5) * (this.f3547a / 100.0f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Float.compare(this.f3547a, ((e) obj).f3547a) == 0;
    }

    public int hashCode() {
        return Float.hashCode(this.f3547a);
    }

    public String toString() {
        return "CornerSize(size = " + this.f3547a + "%)";
    }
}
