package n;

import v3.h;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class d implements b {

    /* renamed from: a, reason: collision with root package name */
    private final float f3546a;

    public /* synthetic */ d(float f5, h hVar) {
        this(f5);
    }

    @Override // n.b
    public float a(long j5, y1.d dVar) {
        return dVar.S(this.f3546a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && y1.h.g(this.f3546a, ((d) obj).f3546a);
    }

    public int hashCode() {
        return y1.h.h(this.f3546a);
    }

    public String toString() {
        return "CornerSize(size = " + this.f3546a + ".dp)";
    }

    private d(float f5) {
        this.f3546a = f5;
    }
}
