package v;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final t f3379a;

    public w(t tVar) {
        this.f3379a = tVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof w) {
            return p3.g.a(this.f3379a, ((w) obj).f3379a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3379a.hashCode() * 31;
    }
}
