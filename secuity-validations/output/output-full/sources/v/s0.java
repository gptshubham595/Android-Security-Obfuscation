package v;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class s0 implements z1, w3.r {

    /* renamed from: d, reason: collision with root package name */
    public final h3.i f3349d;

    /* renamed from: e, reason: collision with root package name */
    public final o3.e f3350e;

    /* renamed from: f, reason: collision with root package name */
    public final b4.c f3351f;

    /* renamed from: g, reason: collision with root package name */
    public w3.a1 f3352g;

    public s0(h3.i iVar, o3.e eVar) {
        this.f3349d = iVar;
        this.f3350e = eVar;
        this.f3351f = w3.u.a(iVar.t(iVar.c(g0.c.f1306e) != null ? this : h3.j.f1457d));
    }

    @Override // h3.i
    public final h3.g c(h3.h hVar) {
        return r3.a.w(this, hVar);
    }

    @Override // v.z1
    public final void e() {
        w3.a1 a1Var = this.f3352g;
        if (a1Var != null) {
            a1Var.x(new a4.m());
        }
        this.f3352g = null;
    }

    @Override // w3.r
    public final void f(h3.i iVar, Throwable th) throws Throwable {
        g0.c cVar = (g0.c) iVar.c(g0.c.f1306e);
        if (cVar != null) {
            a.a.K(th, new g0.b(0, cVar, this));
        }
        w3.r rVar = (w3.r) this.f3349d.c(w3.q.f3699d);
        if (rVar == null) {
            throw th;
        }
        rVar.f(iVar, th);
    }

    @Override // h3.g
    public final h3.h getKey() {
        return w3.q.f3699d;
    }

    @Override // v.z1
    public final void i() {
        w3.a1 a1Var = this.f3352g;
        if (a1Var != null) {
            CancellationException cancellationException = new CancellationException("Old job was still running!");
            cancellationException.initCause(null);
            a1Var.x(cancellationException);
        }
        this.f3352g = w3.u.i(this.f3351f, null, this.f3350e, 3);
    }

    @Override // v.z1
    public final void j() {
        w3.a1 a1Var = this.f3352g;
        if (a1Var != null) {
            a1Var.x(new a4.m());
        }
        this.f3352g = null;
    }

    @Override // h3.i
    public final h3.i q(h3.h hVar) {
        return r3.a.F(this, hVar);
    }

    @Override // h3.i
    public final Object s(Object obj, o3.e eVar) {
        return eVar.g(obj, this);
    }

    @Override // h3.i
    public final h3.i t(h3.i iVar) {
        return r3.a.G(this, iVar);
    }
}
