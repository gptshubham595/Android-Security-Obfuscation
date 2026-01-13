package v1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final float f3524a;

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return Float.compare(this.f3524a, ((a) obj).f3524a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f3524a);
    }

    public final String toString() {
        return "BaselineShift(multiplier=" + this.f3524a + ')';
    }
}
