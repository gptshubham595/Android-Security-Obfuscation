package w1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e implements c {

    /* renamed from: d, reason: collision with root package name */
    public final float f3631d;

    /* renamed from: e, reason: collision with root package name */
    public final float f3632e;

    /* renamed from: f, reason: collision with root package name */
    public final x1.a f3633f;

    public e(float f4, float f5, x1.a aVar) {
        this.f3631d = f4;
        this.f3632e = f5;
        this.f3633f = aVar;
    }

    @Override // w1.c
    public final float I(long j4) {
        if (l.a(k.b(j4), 4294967296L)) {
            return this.f3633f.b(k.c(j4));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Float.compare(this.f3631d, eVar.f3631d) == 0 && Float.compare(this.f3632e, eVar.f3632e) == 0 && p3.g.a(this.f3633f, eVar.f3633f);
    }

    public final int hashCode() {
        return this.f3633f.hashCode() + b1.c.a(this.f3632e, Float.hashCode(this.f3631d) * 31, 31);
    }

    @Override // w1.c
    public final float i() {
        return this.f3632e;
    }

    @Override // w1.c
    public final float l() {
        return this.f3631d;
    }

    @Override // w1.c
    public final long s(float f4) {
        return o.d.t(4294967296L, this.f3633f.a(f4));
    }

    public final String toString() {
        return "DensityWithConverter(density=" + this.f3631d + ", fontScale=" + this.f3632e + ", converter=" + this.f3633f + ')';
    }
}
