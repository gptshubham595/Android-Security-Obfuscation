package h0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final float f1344a;

    public c(float f4) {
        this.f1344a = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Float.compare(this.f1344a, ((c) obj).f1344a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f1344a);
    }

    public final String toString() {
        return "Horizontal(bias=" + this.f1344a + ')';
    }
}
