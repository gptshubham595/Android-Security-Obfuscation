package p0;

import n0.j;
import w1.i;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public w1.c f2492a;

    /* renamed from: b, reason: collision with root package name */
    public i f2493b;

    /* renamed from: c, reason: collision with root package name */
    public j f2494c;

    /* renamed from: d, reason: collision with root package name */
    public long f2495d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            return p3.g.a(this.f2492a, aVar.f2492a) && this.f2493b == aVar.f2493b && p3.g.a(this.f2494c, aVar.f2494c) && this.f2495d == aVar.f2495d;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f2495d) + ((this.f2494c.hashCode() + ((this.f2493b.hashCode() + (this.f2492a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "DrawParams(density=" + this.f2492a + ", layoutDirection=" + this.f2493b + ", canvas=" + this.f2494c + ", size=" + ((Object) m0.e.a(this.f2495d)) + ')';
    }
}
