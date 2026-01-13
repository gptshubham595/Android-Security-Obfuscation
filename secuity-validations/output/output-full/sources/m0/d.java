package m0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final float f2141a;

    /* renamed from: b, reason: collision with root package name */
    public final float f2142b;

    /* renamed from: c, reason: collision with root package name */
    public final float f2143c;

    /* renamed from: d, reason: collision with root package name */
    public final float f2144d;

    /* renamed from: e, reason: collision with root package name */
    public final long f2145e;

    /* renamed from: f, reason: collision with root package name */
    public final long f2146f;

    /* renamed from: g, reason: collision with root package name */
    public final long f2147g;

    /* renamed from: h, reason: collision with root package name */
    public final long f2148h;

    static {
        r3.a.c(0.0f, 0.0f, 0.0f, 0.0f, 0L);
    }

    public d(float f4, float f5, float f6, float f7, long j4, long j5, long j6, long j7) {
        this.f2141a = f4;
        this.f2142b = f5;
        this.f2143c = f6;
        this.f2144d = f7;
        this.f2145e = j4;
        this.f2146f = j5;
        this.f2147g = j6;
        this.f2148h = j7;
    }

    public final float a() {
        return this.f2144d - this.f2142b;
    }

    public final float b() {
        return this.f2143c - this.f2141a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Float.compare(this.f2141a, dVar.f2141a) == 0 && Float.compare(this.f2142b, dVar.f2142b) == 0 && Float.compare(this.f2143c, dVar.f2143c) == 0 && Float.compare(this.f2144d, dVar.f2144d) == 0 && r3.a.s(this.f2145e, dVar.f2145e) && r3.a.s(this.f2146f, dVar.f2146f) && r3.a.s(this.f2147g, dVar.f2147g) && r3.a.s(this.f2148h, dVar.f2148h);
    }

    public final int hashCode() {
        return Long.hashCode(this.f2148h) + b1.c.c(b1.c.c(b1.c.c(b1.c.a(this.f2144d, b1.c.a(this.f2143c, b1.c.a(this.f2142b, Float.hashCode(this.f2141a) * 31, 31), 31), 31), 31, this.f2145e), 31, this.f2146f), 31, this.f2147g);
    }

    public final String toString() {
        String str = r3.a.O(this.f2141a) + ", " + r3.a.O(this.f2142b) + ", " + r3.a.O(this.f2143c) + ", " + r3.a.O(this.f2144d);
        long j4 = this.f2145e;
        long j5 = this.f2146f;
        boolean zS = r3.a.s(j4, j5);
        long j6 = this.f2147g;
        long j7 = this.f2148h;
        if (!zS || !r3.a.s(j5, j6) || !r3.a.s(j6, j7)) {
            return "RoundRect(rect=" + str + ", topLeft=" + ((Object) r3.a.N(j4)) + ", topRight=" + ((Object) r3.a.N(j5)) + ", bottomRight=" + ((Object) r3.a.N(j6)) + ", bottomLeft=" + ((Object) r3.a.N(j7)) + ')';
        }
        int i4 = (int) (j4 >> 32);
        int i5 = (int) (j4 & 4294967295L);
        if (Float.intBitsToFloat(i4) == Float.intBitsToFloat(i5)) {
            return "RoundRect(rect=" + str + ", radius=" + r3.a.O(Float.intBitsToFloat(i4)) + ')';
        }
        return "RoundRect(rect=" + str + ", x=" + r3.a.O(Float.intBitsToFloat(i4)) + ", y=" + r3.a.O(Float.intBitsToFloat(i5)) + ')';
    }
}
