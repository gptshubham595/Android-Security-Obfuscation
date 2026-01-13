package r;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private final float f4350a;

    /* renamed from: b, reason: collision with root package name */
    private final float f4351b;

    /* renamed from: c, reason: collision with root package name */
    private final float f4352c;

    /* renamed from: d, reason: collision with root package name */
    private final float f4353d;

    public d(float f5, float f6, float f7, float f8) {
        this.f4350a = f5;
        this.f4351b = f6;
        this.f4352c = f7;
        this.f4353d = f8;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f4350a == dVar.f4350a && this.f4351b == dVar.f4351b && this.f4352c == dVar.f4352c && this.f4353d == dVar.f4353d;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f4350a) * 31) + Float.hashCode(this.f4351b)) * 31) + Float.hashCode(this.f4352c)) * 31) + Float.hashCode(this.f4353d);
    }

    public String toString() {
        return "RippleAlpha(draggedAlpha=" + this.f4350a + ", focusedAlpha=" + this.f4351b + ", hoveredAlpha=" + this.f4352c + ", pressedAlpha=" + this.f4353d + ')';
    }
}
