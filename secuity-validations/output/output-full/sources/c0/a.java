package c0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public int f642a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f642a == ((a) obj).f642a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f642a);
    }

    public final String toString() {
        return "DeltaCounter(count=" + this.f642a + ')';
    }
}
