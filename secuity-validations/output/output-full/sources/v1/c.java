package v1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c implements o {

    /* renamed from: a, reason: collision with root package name */
    public final long f3526a;

    public c(long j4) {
        this.f3526a = j4;
        if (j4 != 16) {
            return;
        }
        q1.a.a("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
    }

    @Override // v1.o
    public final float a() {
        return n0.l.d(this.f3526a);
    }

    @Override // v1.o
    public final long b() {
        return this.f3526a;
    }

    @Override // v1.o
    public final n0.i c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && n0.l.c(this.f3526a, ((c) obj).f3526a);
    }

    public final int hashCode() {
        int i4 = n0.l.f2271g;
        return Long.hashCode(this.f3526a);
    }

    public final String toString() {
        return "ColorStyle(value=" + ((Object) n0.l.i(this.f3526a)) + ')';
    }
}
