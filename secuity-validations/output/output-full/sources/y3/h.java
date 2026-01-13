package y3;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class h extends i {

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f3814a;

    public h(Throwable th) {
        this.f3814a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return p3.g.a(this.f3814a, ((h) obj).f3814a);
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.f3814a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // y3.i
    public final String toString() {
        return "Closed(" + this.f3814a + ')';
    }
}
