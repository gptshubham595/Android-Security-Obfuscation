package v;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class f implements v0 {

    /* renamed from: d, reason: collision with root package name */
    public final f0.w f3188d;

    /* renamed from: f, reason: collision with root package name */
    public Throwable f3190f;

    /* renamed from: e, reason: collision with root package name */
    public final Object f3189e = new Object();

    /* renamed from: g, reason: collision with root package name */
    public final d0.a f3191g = new d0.a(0);

    /* renamed from: h, reason: collision with root package name */
    public i.b0 f3192h = new i.b0();

    /* renamed from: i, reason: collision with root package name */
    public i.b0 f3193i = new i.b0();

    public f(f0.w wVar) {
        this.f3188d = wVar;
    }

    @Override // h3.i
    public final h3.g c(h3.h hVar) {
        return r3.a.w(this, hVar);
    }

    public final void e(long j4) {
        int i4;
        w3.g gVar;
        Object objO;
        synchronized (this.f3189e) {
            try {
                i.b0 b0Var = this.f3192h;
                this.f3192h = this.f3193i;
                this.f3193i = b0Var;
                d0.a aVar = this.f3191g;
                do {
                    i4 = aVar.get();
                } while (!aVar.compareAndSet(i4, ((((i4 >>> 27) & 15) + 1) & 15) << 27));
                int i5 = b0Var.f1471b;
                for (int i6 = 0; i6 < i5; i6++) {
                    d dVar = (d) b0Var.e(i6);
                    o3.c cVar = dVar.f3170a;
                    if (cVar != null && (gVar = dVar.f3171b) != null) {
                        try {
                            objO = cVar.h(Long.valueOf(j4));
                        } catch (Throwable th) {
                            objO = r3.a.o(th);
                        }
                        gVar.n(objO);
                    }
                }
                b0Var.c();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // h3.i
    public final h3.i q(h3.h hVar) {
        return r3.a.F(this, hVar);
    }

    @Override // v.v0
    public final Object r(o3.c cVar, j3.c cVar2) {
        int i4;
        int i5;
        int i6;
        w3.g gVar = new w3.g(1, r3.a.D(cVar2));
        gVar.r();
        d dVar = new d();
        dVar.f3170a = cVar;
        dVar.f3171b = gVar;
        p3.m mVar = new p3.m();
        mVar.f2529d = -1;
        synchronized (this.f3189e) {
            Throwable th = this.f3190f;
            if (th != null) {
                gVar.n(r3.a.o(th));
            } else {
                d0.a aVar = this.f3191g;
                do {
                    i4 = aVar.get();
                    i5 = i4 + 1;
                } while (!aVar.compareAndSet(i4, i5));
                boolean z4 = (134217727 & i5) == 1;
                mVar.f2529d = (i5 >>> 27) & 15;
                this.f3192h.a(dVar);
                gVar.t(new e(dVar, this, mVar));
                if (z4) {
                    try {
                        this.f3188d.a();
                    } catch (Throwable th2) {
                        synchronized (this.f3189e) {
                            try {
                                if (this.f3190f == null) {
                                    this.f3190f = th2;
                                    i.b0 b0Var = this.f3192h;
                                    Object[] objArr = b0Var.f1470a;
                                    int i7 = b0Var.f1471b;
                                    for (int i8 = 0; i8 < i7; i8++) {
                                        w3.g gVar2 = ((d) objArr[i8]).f3171b;
                                        if (gVar2 != null) {
                                            gVar2.n(r3.a.o(th2));
                                        }
                                    }
                                    this.f3192h.c();
                                    d0.a aVar2 = this.f3191g;
                                    do {
                                        i6 = aVar2.get();
                                    } while (!aVar2.compareAndSet(i6, ((((i6 >>> 27) & 15) + 1) & 15) << 27));
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    }
                }
            }
        }
        return gVar.q();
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
