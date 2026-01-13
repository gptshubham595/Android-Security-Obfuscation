package x1;

import p0.o0;
import p0.t1;
import p0.x0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class b implements o {

    /* renamed from: b, reason: collision with root package name */
    private final t1 f5994b;

    /* renamed from: c, reason: collision with root package name */
    private final float f5995c;

    public b(t1 t1Var, float f5) {
        this.f5994b = t1Var;
        this.f5995c = f5;
    }

    @Override // x1.o
    public float d() {
        return this.f5995c;
    }

    @Override // x1.o
    public long e() {
        return x0.f4075b.e();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return v3.n.a(this.f5994b, bVar.f5994b) && Float.compare(this.f5995c, bVar.f5995c) == 0;
    }

    @Override // x1.o
    public o0 f() {
        return this.f5994b;
    }

    public int hashCode() {
        return (this.f5994b.hashCode() * 31) + Float.hashCode(this.f5995c);
    }

    public final t1 j() {
        return this.f5994b;
    }

    public String toString() {
        return "BrushStyle(value=" + this.f5994b + ", alpha=" + this.f5995c + ')';
    }
}
