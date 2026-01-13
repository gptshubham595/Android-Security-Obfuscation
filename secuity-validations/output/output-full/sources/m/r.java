package m;

import v.h1;
import v.y;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class r implements s {

    /* renamed from: a, reason: collision with root package name */
    public final String f2105a;

    /* renamed from: b, reason: collision with root package name */
    public final h1 f2106b;

    public r(n nVar, String str) {
        this.f2105a = str;
        this.f2106b = y.k(nVar);
    }

    @Override // m.s
    public final int a(w1.c cVar, w1.i iVar) {
        return e().f2096c;
    }

    @Override // m.s
    public final int b(w1.c cVar) {
        return e().f2095b;
    }

    @Override // m.s
    public final int c(w1.c cVar) {
        return e().f2097d;
    }

    @Override // m.s
    public final int d(w1.c cVar, w1.i iVar) {
        return e().f2094a;
    }

    public final n e() {
        return (n) this.f2106b.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r) {
            return p3.g.a(e(), ((r) obj).e());
        }
        return false;
    }

    public final void f(n nVar) {
        this.f2106b.setValue(nVar);
    }

    public final int hashCode() {
        return this.f2105a.hashCode();
    }

    public final String toString() {
        return this.f2105a + "(left=" + e().f2094a + ", top=" + e().f2095b + ", right=" + e().f2096c + ", bottom=" + e().f2097d + ')';
    }
}
