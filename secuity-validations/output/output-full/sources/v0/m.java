package v0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final int f3512a;

    public final boolean equals(Object obj) {
        if (obj instanceof m) {
            return this.f3512a == ((m) obj).f3512a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f3512a);
    }

    public final String toString() {
        return "PointerKeyboardModifiers(packedValue=" + this.f3512a + ')';
    }
}
