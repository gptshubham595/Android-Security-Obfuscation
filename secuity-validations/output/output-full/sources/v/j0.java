package v;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class j0 implements q2 {

    /* renamed from: a, reason: collision with root package name */
    public final h1 f3236a;

    public j0(h1 h1Var) {
        this.f3236a = h1Var;
    }

    @Override // v.q2
    public final Object a(m1 m1Var) {
        return this.f3236a.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j0) && this.f3236a.equals(((j0) obj).f3236a);
    }

    public final int hashCode() {
        return this.f3236a.hashCode();
    }

    public final String toString() {
        return "DynamicValueHolder(state=" + this.f3236a + ')';
    }
}
