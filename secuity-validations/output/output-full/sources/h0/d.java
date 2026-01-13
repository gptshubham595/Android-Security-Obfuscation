package h0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final float f1345a;

    public d(float f4) {
        this.f1345a = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Float.compare(this.f1345a, ((d) obj).f1345a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f1345a);
    }

    public final String toString() {
        return "Vertical(bias=" + this.f1345a + ')';
    }
}
