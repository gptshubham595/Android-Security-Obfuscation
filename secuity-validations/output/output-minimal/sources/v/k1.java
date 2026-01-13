package v;

import c4.e0;
import m3.g;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class k1 implements m3, c4.e0 {

    /* renamed from: m, reason: collision with root package name */
    private final m3.g f5348m;

    /* renamed from: n, reason: collision with root package name */
    private final u3.p f5349n;

    /* renamed from: o, reason: collision with root package name */
    private final c4.g0 f5350o;

    /* renamed from: p, reason: collision with root package name */
    private c4.k1 f5351p;

    public k1(m3.g gVar, u3.p pVar) {
        this.f5348m = gVar;
        this.f5349n = pVar;
        this.f5350o = c4.h0.a(gVar.t(gVar.a(h0.h.f2390n) != null ? this : m3.h.f3540m));
    }

    @Override // m3.g.b, m3.g
    public g.b a(g.c cVar) {
        return e0.a.b(this, cVar);
    }

    @Override // v.m3
    public void d() {
        c4.k1 k1Var = this.f5351p;
        if (k1Var != null) {
            c4.o1.e(k1Var, "Old job was still running!", null, 2, null);
        }
        this.f5351p = c4.i.b(this.f5350o, null, null, this.f5349n, 3, null);
    }

    @Override // v.m3
    public void g() {
        c4.k1 k1Var = this.f5351p;
        if (k1Var != null) {
            k1Var.c(new m1());
        }
        this.f5351p = null;
    }

    @Override // m3.g.b
    public g.c getKey() {
        return c4.e0.f1423b;
    }

    @Override // m3.g
    public m3.g h(g.c cVar) {
        return e0.a.c(this, cVar);
    }

    @Override // v.m3
    public void i() {
        c4.k1 k1Var = this.f5351p;
        if (k1Var != null) {
            k1Var.c(new m1());
        }
        this.f5351p = null;
    }

    @Override // c4.e0
    public void n(m3.g gVar, Throwable th) throws Throwable {
        h0.h hVar = (h0.h) gVar.a(h0.h.f2390n);
        if (hVar != null) {
            hVar.d(th, this);
        }
        c4.e0 e0Var = (c4.e0) this.f5348m.a(c4.e0.f1423b);
        if (e0Var == null) {
            throw th;
        }
        e0Var.n(gVar, th);
    }

    @Override // m3.g
    public m3.g t(m3.g gVar) {
        return e0.a.d(this, gVar);
    }

    @Override // m3.g
    public Object z(Object obj, u3.p pVar) {
        return e0.a.a(this, obj, pVar);
    }
}
