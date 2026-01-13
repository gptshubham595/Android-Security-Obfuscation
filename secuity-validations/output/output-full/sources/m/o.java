package m;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final float f2098a;

    /* renamed from: b, reason: collision with root package name */
    public final float f2099b;

    /* renamed from: c, reason: collision with root package name */
    public final float f2100c;

    /* renamed from: d, reason: collision with root package name */
    public final float f2101d;

    public o(float f4, float f5, float f6, float f7) {
        this.f2098a = f4;
        this.f2099b = f5;
        this.f2100c = f6;
        this.f2101d = f7;
        if (f4 < 0.0f) {
            throw new IllegalArgumentException("Start padding must be non-negative");
        }
        if (f5 < 0.0f) {
            throw new IllegalArgumentException("Top padding must be non-negative");
        }
        if (f6 < 0.0f) {
            throw new IllegalArgumentException("End padding must be non-negative");
        }
        if (f7 < 0.0f) {
            throw new IllegalArgumentException("Bottom padding must be non-negative");
        }
    }

    public final float a() {
        return this.f2101d;
    }

    public final float b(w1.i iVar) {
        return iVar == w1.i.f3639d ? this.f2098a : this.f2100c;
    }

    public final float c(w1.i iVar) {
        return iVar == w1.i.f3639d ? this.f2100c : this.f2098a;
    }

    public final float d() {
        return this.f2099b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return w1.f.a(this.f2098a, oVar.f2098a) && w1.f.a(this.f2099b, oVar.f2099b) && w1.f.a(this.f2100c, oVar.f2100c) && w1.f.a(this.f2101d, oVar.f2101d);
    }

    public final int hashCode() {
        return Float.hashCode(this.f2101d) + b1.c.a(this.f2100c, b1.c.a(this.f2099b, Float.hashCode(this.f2098a) * 31, 31), 31);
    }

    public final String toString() {
        return "PaddingValues(start=" + ((Object) w1.f.b(this.f2098a)) + ", top=" + ((Object) w1.f.b(this.f2099b)) + ", end=" + ((Object) w1.f.b(this.f2100c)) + ", bottom=" + ((Object) w1.f.b(this.f2101d)) + ')';
    }
}
