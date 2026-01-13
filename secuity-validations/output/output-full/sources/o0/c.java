package o0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f2359a;

    /* renamed from: b, reason: collision with root package name */
    public final long f2360b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2361c;

    public c(String str, long j4, int i4) {
        this.f2359a = str;
        this.f2360b = j4;
        this.f2361c = i4;
        if (str.length() == 0) {
            throw new IllegalArgumentException("The name of a color space cannot be null and must contain at least 1 character");
        }
        if (i4 < -1 || i4 > 63) {
            throw new IllegalArgumentException("The id must be between -1 and 63");
        }
    }

    public abstract float a(int i4);

    public abstract float b(int i4);

    public boolean c() {
        return false;
    }

    public abstract long d(float f4, float f5, float f6);

    public abstract float e(float f4, float f5, float f6);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f2361c == cVar.f2361c && p3.g.a(this.f2359a, cVar.f2359a)) {
            return b.a(this.f2360b, cVar.f2360b);
        }
        return false;
    }

    public abstract long f(float f4, float f5, float f6, float f7, c cVar);

    public int hashCode() {
        int iHashCode = this.f2359a.hashCode() * 31;
        int i4 = b.f2358e;
        return b1.c.c(iHashCode, 31, this.f2360b) + this.f2361c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f2359a);
        sb.append(" (id=");
        sb.append(this.f2361c);
        sb.append(", model=");
        long j4 = b.f2354a;
        long j5 = this.f2360b;
        sb.append((Object) (b.a(j5, j4) ? "Rgb" : b.a(j5, b.f2355b) ? "Xyz" : b.a(j5, b.f2356c) ? "Lab" : b.a(j5, b.f2357d) ? "Cmyk" : "Unknown"));
        sb.append(')');
        return sb.toString();
    }
}
