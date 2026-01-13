package n0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class x {

    /* renamed from: d, reason: collision with root package name */
    public static final x f2299d = new x(v.c(4278190080L), 0, 0.0f);

    /* renamed from: a, reason: collision with root package name */
    public final long f2300a;

    /* renamed from: b, reason: collision with root package name */
    public final long f2301b;

    /* renamed from: c, reason: collision with root package name */
    public final float f2302c;

    public x(long j4, long j5, float f4) {
        this.f2300a = j4;
        this.f2301b = j5;
        this.f2302c = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return l.c(this.f2300a, xVar.f2300a) && m0.b.a(this.f2301b, xVar.f2301b) && this.f2302c == xVar.f2302c;
    }

    public final int hashCode() {
        int i4 = l.f2271g;
        return Float.hashCode(this.f2302c) + b1.c.c(Long.hashCode(this.f2300a) * 31, 31, this.f2301b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shadow(color=");
        b1.c.g(this.f2300a, sb, ", offset=");
        sb.append((Object) m0.b.d(this.f2301b));
        sb.append(", blurRadius=");
        sb.append(this.f2302c);
        sb.append(')');
        return sb.toString();
    }
}
