package w1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class j implements x1.a {

    /* renamed from: a, reason: collision with root package name */
    public final float f3642a;

    public j(float f4) {
        this.f3642a = f4;
    }

    @Override // x1.a
    public final float a(float f4) {
        return f4 / this.f3642a;
    }

    @Override // x1.a
    public final float b(float f4) {
        return f4 * this.f3642a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && Float.compare(this.f3642a, ((j) obj).f3642a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f3642a);
    }

    public final String toString() {
        return "LinearFontScaleConverter(fontScale=" + this.f3642a + ')';
    }
}
