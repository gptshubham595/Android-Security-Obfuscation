package h0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final float f1346a;

    /* renamed from: b, reason: collision with root package name */
    public final float f1347b;

    public e(float f4, float f5) {
        this.f1346a = f4;
        this.f1347b = f5;
    }

    public final long a(long j4, long j5, w1.i iVar) {
        float f4 = (((int) (j5 >> 32)) - ((int) (j4 >> 32))) / 2.0f;
        float f5 = (((int) (j5 & 4294967295L)) - ((int) (j4 & 4294967295L))) / 2.0f;
        w1.i iVar2 = w1.i.f3639d;
        float f6 = this.f1346a;
        if (iVar != iVar2) {
            f6 *= -1;
        }
        float f7 = 1;
        float f8 = (f6 + f7) * f4;
        float f9 = (f7 + this.f1347b) * f5;
        return (Math.round(f9) & 4294967295L) | (Math.round(f8) << 32);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Float.compare(this.f1346a, eVar.f1346a) == 0 && Float.compare(this.f1347b, eVar.f1347b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f1347b) + (Float.hashCode(this.f1346a) * 31);
    }

    public final String toString() {
        return "BiasAlignment(horizontalBias=" + this.f1346a + ", verticalBias=" + this.f1347b + ')';
    }
}
