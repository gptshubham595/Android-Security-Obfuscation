package v1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b implements o {

    /* renamed from: a, reason: collision with root package name */
    public final float f3525a;

    public b(n0.i iVar, float f4) {
        this.f3525a = f4;
    }

    @Override // v1.o
    public final float a() {
        return this.f3525a;
    }

    @Override // v1.o
    public final long b() {
        int i4 = n0.l.f2271g;
        return n0.l.f2270f;
    }

    @Override // v1.o
    public final n0.i c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return p3.g.a(null, null) && Float.compare(this.f3525a, ((b) obj).f3525a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        return "BrushStyle(value=" + ((Object) null) + ", alpha=" + this.f3525a + ')';
    }
}
