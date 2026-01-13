package n;

import w1.c;
import w1.f;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final float f2244a;

    public a(float f4) {
        this.f2244a = f4;
    }

    public final float a(long j4, c cVar) {
        return cVar.u(this.f2244a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && f.a(this.f2244a, ((a) obj).f2244a);
    }

    public final int hashCode() {
        return Float.hashCode(this.f2244a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f2244a + ".dp)";
    }
}
