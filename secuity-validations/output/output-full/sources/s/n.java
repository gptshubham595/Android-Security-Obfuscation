package s;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f2773a;

    /* renamed from: b, reason: collision with root package name */
    public final long f2774b;

    public n(long j4, boolean z4) {
        this.f2773a = z4;
        this.f2774b = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (this.f2773a == nVar.f2773a && w1.f.a(Float.NaN, Float.NaN)) {
            return n0.l.c(this.f2774b, nVar.f2774b);
        }
        return false;
    }

    public final int hashCode() {
        int iA = b1.c.a(Float.NaN, Boolean.hashCode(this.f2773a) * 31, 961);
        int i4 = n0.l.f2271g;
        return Long.hashCode(this.f2774b) + iA;
    }
}
