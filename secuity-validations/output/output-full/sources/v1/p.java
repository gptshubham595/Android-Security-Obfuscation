package v1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: c, reason: collision with root package name */
    public static final p f3547c = new p(1.0f, 0.0f);

    /* renamed from: a, reason: collision with root package name */
    public final float f3548a;

    /* renamed from: b, reason: collision with root package name */
    public final float f3549b;

    public p(float f4, float f5) {
        this.f3548a = f4;
        this.f3549b = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f3548a == pVar.f3548a && this.f3549b == pVar.f3549b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f3549b) + (Float.hashCode(this.f3548a) * 31);
    }

    public final String toString() {
        return "TextGeometricTransform(scaleX=" + this.f3548a + ", skewX=" + this.f3549b + ')';
    }
}
