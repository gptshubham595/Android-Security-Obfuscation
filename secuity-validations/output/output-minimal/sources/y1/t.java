package y1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class t implements z1.a {

    /* renamed from: a, reason: collision with root package name */
    private final float f6148a;

    public t(float f5) {
        this.f6148a = f5;
    }

    @Override // z1.a
    public float a(float f5) {
        return f5 / this.f6148a;
    }

    @Override // z1.a
    public float b(float f5) {
        return f5 * this.f6148a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t) && Float.compare(this.f6148a, ((t) obj).f6148a) == 0;
    }

    public int hashCode() {
        return Float.hashCode(this.f6148a);
    }

    public String toString() {
        return "LinearFontScaleConverter(fontScale=" + this.f6148a + ')';
    }
}
