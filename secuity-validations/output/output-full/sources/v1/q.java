package v1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: c, reason: collision with root package name */
    public static final q f3550c = new q(o.d.r(0), o.d.r(0));

    /* renamed from: a, reason: collision with root package name */
    public final long f3551a;

    /* renamed from: b, reason: collision with root package name */
    public final long f3552b;

    public q(long j4, long j5) {
        this.f3551a = j4;
        this.f3552b = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return w1.k.a(this.f3551a, qVar.f3551a) && w1.k.a(this.f3552b, qVar.f3552b);
    }

    public final int hashCode() {
        w1.l[] lVarArr = w1.k.f3643b;
        return Long.hashCode(this.f3552b) + (Long.hashCode(this.f3551a) * 31);
    }

    public final String toString() {
        return "TextIndent(firstLine=" + ((Object) w1.k.d(this.f3551a)) + ", restLine=" + ((Object) w1.k.d(this.f3552b)) + ')';
    }
}
