package m0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: e, reason: collision with root package name */
    public static final c f2136e = new c(0.0f, 0.0f, 0.0f, 0.0f);

    /* renamed from: a, reason: collision with root package name */
    public final float f2137a;

    /* renamed from: b, reason: collision with root package name */
    public final float f2138b;

    /* renamed from: c, reason: collision with root package name */
    public final float f2139c;

    /* renamed from: d, reason: collision with root package name */
    public final float f2140d;

    public c(float f4, float f5, float f6, float f7) {
        this.f2137a = f4;
        this.f2138b = f5;
        this.f2139c = f6;
        this.f2140d = f7;
    }

    public final long a() {
        float f4 = this.f2139c;
        float f5 = this.f2137a;
        float f6 = ((f4 - f5) / 2.0f) + f5;
        float f7 = this.f2140d;
        float f8 = this.f2138b;
        return (Float.floatToRawIntBits(((f7 - f8) / 2.0f) + f8) & 4294967295L) | (Float.floatToRawIntBits(f6) << 32);
    }

    public final c b(float f4, float f5) {
        return new c(this.f2137a + f4, this.f2138b + f5, this.f2139c + f4, this.f2140d + f5);
    }

    public final c c(long j4) {
        int i4 = (int) (j4 >> 32);
        int i5 = (int) (j4 & 4294967295L);
        return new c(Float.intBitsToFloat(i4) + this.f2137a, Float.intBitsToFloat(i5) + this.f2138b, Float.intBitsToFloat(i4) + this.f2139c, Float.intBitsToFloat(i5) + this.f2140d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Float.compare(this.f2137a, cVar.f2137a) == 0 && Float.compare(this.f2138b, cVar.f2138b) == 0 && Float.compare(this.f2139c, cVar.f2139c) == 0 && Float.compare(this.f2140d, cVar.f2140d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2140d) + b1.c.a(this.f2139c, b1.c.a(this.f2138b, Float.hashCode(this.f2137a) * 31, 31), 31);
    }

    public final String toString() {
        return "Rect.fromLTRB(" + r3.a.O(this.f2137a) + ", " + r3.a.O(this.f2138b) + ", " + r3.a.O(this.f2139c) + ", " + r3.a.O(this.f2140d) + ')';
    }
}
