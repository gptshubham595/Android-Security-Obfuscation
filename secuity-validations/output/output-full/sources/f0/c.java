package f0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c extends d {
    @Override // f0.d
    public final d C(o3.c cVar, o3.c cVar2) {
        return (d) ((h) p.f(new o(0, new a(0, cVar, cVar2))));
    }

    @Override // f0.d, f0.h
    public final void c() {
        synchronized (p.f1209c) {
            o();
        }
    }

    @Override // f0.d, f0.h
    public final void k() {
        v.j();
        throw null;
    }

    @Override // f0.d, f0.h
    public final void l() {
        v.j();
        throw null;
    }

    @Override // f0.d, f0.h
    public final void m() {
        p.a();
    }

    @Override // f0.d, f0.h
    public final h u(o3.c cVar) {
        return (g) ((h) p.f(new o(0, new b(cVar))));
    }

    @Override // f0.d
    public final v w() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }
}
