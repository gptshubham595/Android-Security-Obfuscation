package t0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f2881a;

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f2881a == ((a) obj).f2881a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2881a);
    }

    public final String toString() {
        int i4 = this.f2881a;
        return i4 == 1 ? "Touch" : i4 == 2 ? "Keyboard" : "Error";
    }
}
