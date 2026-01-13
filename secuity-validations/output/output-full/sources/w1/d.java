package w1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d implements c {

    /* renamed from: d, reason: collision with root package name */
    public final float f3629d;

    /* renamed from: e, reason: collision with root package name */
    public final float f3630e;

    public d(float f4, float f5) {
        this.f3629d = f4;
        this.f3630e = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Float.compare(this.f3629d, dVar.f3629d) == 0 && Float.compare(this.f3630e, dVar.f3630e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f3630e) + (Float.hashCode(this.f3629d) * 31);
    }

    @Override // w1.c
    public final float i() {
        return this.f3630e;
    }

    @Override // w1.c
    public final float l() {
        return this.f3629d;
    }

    public final String toString() {
        return "DensityImpl(density=" + this.f3629d + ", fontScale=" + this.f3630e + ')';
    }
}
