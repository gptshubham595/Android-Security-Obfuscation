package f0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class f extends h {

    /* renamed from: e, reason: collision with root package name */
    public final o3.c f1162e;

    /* renamed from: f, reason: collision with root package name */
    public final h f1163f;

    public f(long j4, m mVar, o3.c cVar, h hVar) {
        super(j4, mVar);
        this.f1162e = cVar;
        this.f1163f = hVar;
        hVar.k();
    }

    @Override // f0.h
    public final void c() {
        h hVar = this.f1163f;
        if (this.f1178c) {
            return;
        }
        if (this.f1177b != hVar.g()) {
            a();
        }
        hVar.l();
        this.f1178c = true;
        synchronized (p.f1209c) {
            o();
        }
    }

    @Override // f0.h
    public final o3.c e() {
        return this.f1162e;
    }

    @Override // f0.h
    public final boolean f() {
        return true;
    }

    @Override // f0.h
    public final o3.c i() {
        return null;
    }

    @Override // f0.h
    public final void k() {
        v.j();
        throw null;
    }

    @Override // f0.h
    public final void l() {
        v.j();
        throw null;
    }

    @Override // f0.h
    public final void n(c0 c0Var) {
        b.w wVar = p.f1207a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // f0.h
    public final h u(o3.c cVar) {
        return new f(this.f1177b, this.f1176a, p.l(cVar, this.f1162e, true), this.f1163f);
    }

    @Override // f0.h
    public final void m() {
    }
}
