package l1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b0 implements b {

    /* renamed from: a, reason: collision with root package name */
    public final String f1934a;

    public final boolean equals(Object obj) {
        if (obj instanceof b0) {
            return p3.g.a(this.f1934a, ((b0) obj).f1934a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1934a.hashCode();
    }

    public final String toString() {
        return "StringAnnotation(value=" + this.f1934a + ')';
    }
}
