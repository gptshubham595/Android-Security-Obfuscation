package v;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f3139a;

    public b1(String str) {
        this.f3139a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b1) && p3.g.a(this.f3139a, ((b1) obj).f3139a);
    }

    public final int hashCode() {
        return this.f3139a.hashCode();
    }

    public final String toString() {
        return "OpaqueKey(key=" + this.f3139a + ')';
    }
}
