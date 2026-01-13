package f0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class g extends h {

    /* renamed from: e, reason: collision with root package name */
    public final o3.c f1168e;

    /* renamed from: f, reason: collision with root package name */
    public int f1169f;

    public g(long j4, m mVar, o3.c cVar) {
        super(j4, mVar);
        this.f1168e = cVar;
        this.f1169f = 1;
    }

    @Override // f0.h
    public final void c() {
        if (this.f1178c) {
            return;
        }
        l();
        this.f1178c = true;
        synchronized (p.f1209c) {
            o();
        }
    }

    @Override // f0.h
    public final o3.c e() {
        return this.f1168e;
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
        this.f1169f++;
    }

    @Override // f0.h
    public final void l() {
        int i4 = this.f1169f - 1;
        this.f1169f = i4;
        if (i4 == 0) {
            a();
        }
    }

    @Override // f0.h
    public final void n(c0 c0Var) {
        b.w wVar = p.f1207a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // f0.h
    public final h u(o3.c cVar) {
        p.d(this);
        return new f(this.f1177b, this.f1176a, p.l(cVar, this.f1168e, true), this);
    }

    @Override // f0.h
    public final void m() {
    }
}
