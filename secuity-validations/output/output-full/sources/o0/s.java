package o0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final float f2417a;

    /* renamed from: b, reason: collision with root package name */
    public final float f2418b;

    public s(float f4, float f5) {
        this.f2417a = f4;
        this.f2418b = f5;
    }

    public final float[] a() {
        float f4 = this.f2417a;
        float f5 = this.f2418b;
        return new float[]{f4 / f5, 1.0f, ((1.0f - f4) - f5) / f5};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Float.compare(this.f2417a, sVar.f2417a) == 0 && Float.compare(this.f2418b, sVar.f2418b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2418b) + (Float.hashCode(this.f2417a) * 31);
    }

    public final String toString() {
        return "WhitePoint(x=" + this.f2417a + ", y=" + this.f2418b + ')';
    }
}
