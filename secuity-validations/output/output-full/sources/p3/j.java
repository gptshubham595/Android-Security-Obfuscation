package p3;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class j implements c {

    /* renamed from: a, reason: collision with root package name */
    public final Class f2526a;

    public j(Class cls) {
        this.f2526a = cls;
    }

    @Override // p3.c
    public final Class a() {
        return this.f2526a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            return g.a(this.f2526a, ((j) obj).f2526a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2526a.hashCode();
    }

    public final String toString() {
        return this.f2526a.toString() + " (Kotlin reflection is not available)";
    }
}
