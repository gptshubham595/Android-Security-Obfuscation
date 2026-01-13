package m;

import h2.q0;
import v.h1;
import v.y;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a implements s {

    /* renamed from: a, reason: collision with root package name */
    public final int f2062a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2063b;

    /* renamed from: c, reason: collision with root package name */
    public final h1 f2064c = y.k(c2.b.f972e);

    /* renamed from: d, reason: collision with root package name */
    public final h1 f2065d = y.k(Boolean.TRUE);

    public a(String str, int i4) {
        this.f2062a = i4;
        this.f2063b = str;
    }

    @Override // m.s
    public final int a(w1.c cVar, w1.i iVar) {
        return e().f975c;
    }

    @Override // m.s
    public final int b(w1.c cVar) {
        return e().f974b;
    }

    @Override // m.s
    public final int c(w1.c cVar) {
        return e().f976d;
    }

    @Override // m.s
    public final int d(w1.c cVar, w1.i iVar) {
        return e().f973a;
    }

    public final c2.b e() {
        return (c2.b) this.f2064c.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return this.f2062a == ((a) obj).f2062a;
        }
        return false;
    }

    public final void f(q0 q0Var, int i4) {
        int i5 = this.f2062a;
        if (i4 == 0 || (i4 & i5) != 0) {
            this.f2064c.setValue(q0Var.f1419a.f(i5));
            this.f2065d.setValue(Boolean.valueOf(q0Var.f1419a.o(i5)));
        }
    }

    public final int hashCode() {
        return this.f2062a;
    }

    public final String toString() {
        return this.f2063b + '(' + e().f973a + ", " + e().f974b + ", " + e().f975c + ", " + e().f976d + ')';
    }
}
