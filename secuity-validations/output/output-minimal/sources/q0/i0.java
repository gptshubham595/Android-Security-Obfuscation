package q0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class i0 {

    /* renamed from: a, reason: collision with root package name */
    private final float f4194a;

    /* renamed from: b, reason: collision with root package name */
    private final float f4195b;

    public i0(float f5, float f6) {
        this.f4194a = f5;
        this.f4195b = f6;
    }

    public final float a() {
        return this.f4194a;
    }

    public final float b() {
        return this.f4195b;
    }

    public final float[] c() {
        float f5 = this.f4194a;
        float f6 = this.f4195b;
        return new float[]{f5 / f6, 1.0f, ((1.0f - f5) - f6) / f6};
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return Float.compare(this.f4194a, i0Var.f4194a) == 0 && Float.compare(this.f4195b, i0Var.f4195b) == 0;
    }

    public int hashCode() {
        return (Float.hashCode(this.f4194a) * 31) + Float.hashCode(this.f4195b);
    }

    public String toString() {
        return "WhitePoint(x=" + this.f4194a + ", y=" + this.f4195b + ')';
    }
}
