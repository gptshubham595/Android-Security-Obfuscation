package s;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final long f2770a = n0.l.f2270f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l) {
            return n0.l.c(this.f2770a, ((l) obj).f2770a);
        }
        return false;
    }

    public final int hashCode() {
        int i4 = n0.l.f2271g;
        return Long.hashCode(this.f2770a) * 31;
    }

    public final String toString() {
        return "RippleConfiguration(color=" + ((Object) n0.l.i(this.f2770a)) + ", rippleAlpha=null)";
    }
}
