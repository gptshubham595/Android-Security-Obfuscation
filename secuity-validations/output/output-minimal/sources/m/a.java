package m;

import k2.c0;
import v.n4;
import v.v1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class a implements q {

    /* renamed from: b, reason: collision with root package name */
    private final int f3433b;

    /* renamed from: c, reason: collision with root package name */
    private final String f3434c;

    /* renamed from: d, reason: collision with root package name */
    private final v1 f3435d = n4.c(e2.e.f1916e, null, 2, null);

    /* renamed from: e, reason: collision with root package name */
    private final v1 f3436e = n4.c(Boolean.TRUE, null, 2, null);

    public a(int i5, String str) {
        this.f3433b = i5;
        this.f3434c = str;
    }

    private final void g(boolean z4) {
        this.f3436e.setValue(Boolean.valueOf(z4));
    }

    @Override // m.q
    public int a(y1.d dVar, y1.s sVar) {
        return e().f1917a;
    }

    @Override // m.q
    public int b(y1.d dVar) {
        return e().f1920d;
    }

    @Override // m.q
    public int c(y1.d dVar) {
        return e().f1918b;
    }

    @Override // m.q
    public int d(y1.d dVar, y1.s sVar) {
        return e().f1919c;
    }

    public final e2.e e() {
        return (e2.e) this.f3435d.getValue();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f3433b == ((a) obj).f3433b;
    }

    public final void f(e2.e eVar) {
        this.f3435d.setValue(eVar);
    }

    public final void h(c0 c0Var, int i5) {
        if (i5 == 0 || (i5 & this.f3433b) != 0) {
            f(c0Var.f(this.f3433b));
            g(c0Var.j(this.f3433b));
        }
    }

    public int hashCode() {
        return this.f3433b;
    }

    public String toString() {
        return this.f3434c + '(' + e().f1917a + ", " + e().f1918b + ", " + e().f1919c + ", " + e().f1920d + ')';
    }
}
