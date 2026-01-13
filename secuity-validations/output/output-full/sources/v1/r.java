package v1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final int f3553a;

    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            return this.f3553a == ((r) obj).f3553a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f3553a);
    }

    public final String toString() {
        int i4 = this.f3553a;
        return i4 == 1 ? "Linearity.Linear" : i4 == 2 ? "Linearity.FontHinting" : i4 == 3 ? "Linearity.None" : "Invalid";
    }
}
