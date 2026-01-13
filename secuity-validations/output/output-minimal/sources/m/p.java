package m;

import v.n4;
import v.v1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class p implements q {

    /* renamed from: b, reason: collision with root package name */
    private final String f3487b;

    /* renamed from: c, reason: collision with root package name */
    private final v1 f3488c;

    public p(l lVar, String str) {
        this.f3487b = str;
        this.f3488c = n4.c(lVar, null, 2, null);
    }

    @Override // m.q
    public int a(y1.d dVar, y1.s sVar) {
        return e().b();
    }

    @Override // m.q
    public int b(y1.d dVar) {
        return e().a();
    }

    @Override // m.q
    public int c(y1.d dVar) {
        return e().d();
    }

    @Override // m.q
    public int d(y1.d dVar, y1.s sVar) {
        return e().c();
    }

    public final l e() {
        return (l) this.f3488c.getValue();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p) {
            return v3.n.a(e(), ((p) obj).e());
        }
        return false;
    }

    public final void f(l lVar) {
        this.f3488c.setValue(lVar);
    }

    public int hashCode() {
        return this.f3487b.hashCode();
    }

    public String toString() {
        return this.f3487b + "(left=" + e().b() + ", top=" + e().d() + ", right=" + e().c() + ", bottom=" + e().a() + ')';
    }
}
