package androidx.compose.ui.layout;

import d1.v0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class l {

    /* renamed from: m, reason: collision with root package name */
    private int f397m;

    /* renamed from: n, reason: collision with root package name */
    private int f398n;

    /* renamed from: o, reason: collision with root package name */
    private long f399o;

    /* renamed from: p, reason: collision with root package name */
    private long f400p = m.f404b;

    /* renamed from: q, reason: collision with root package name */
    private long f401q = y1.m.f6131b.b();

    public l() {
        long j5 = 0;
        this.f399o = y1.q.c((j5 & 4294967295L) | (j5 << 32));
    }

    private final void E0() {
        this.f397m = y3.g.l((int) (this.f399o >> 32), y1.b.n(this.f400p), y1.b.l(this.f400p));
        this.f398n = y3.g.l((int) (this.f399o & 4294967295L), y1.b.m(this.f400p), y1.b.k(this.f400p));
        int i5 = this.f397m;
        long j5 = this.f399o;
        this.f401q = y1.m.d((((i5 - ((int) (j5 >> 32))) / 2) << 32) | (4294967295L & ((r0 - ((int) (j5 & 4294967295L))) / 2)));
    }

    public int A0() {
        return (int) (this.f399o >> 32);
    }

    protected final long B0() {
        return this.f400p;
    }

    public final int C0() {
        return this.f397m;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void G0(long j5, float f5, s0.c cVar) {
        I0(j5, f5, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void I0(long j5, float f5, u3.l lVar);

    protected final void L0(long j5) {
        if (y1.q.e(this.f399o, j5)) {
            return;
        }
        this.f399o = j5;
        E0();
    }

    protected final void N0(long j5) {
        if (y1.b.f(this.f400p, j5)) {
            return;
        }
        this.f400p = j5;
        E0();
    }

    protected final long r0() {
        return this.f401q;
    }

    public final int s0() {
        return this.f398n;
    }

    public int u0() {
        return (int) (this.f399o & 4294967295L);
    }

    protected final long w0() {
        return this.f399o;
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static abstract class a implements y1.d {

        /* renamed from: m, reason: collision with root package name */
        private boolean f402m;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public final void I(l lVar) {
            if (lVar instanceof v0) {
                ((v0) lVar).N(this.f402m);
            }
        }

        public static /* synthetic */ void L(a aVar, l lVar, int i5, int i6, float f5, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: place");
            }
            if ((i7 & 4) != 0) {
                f5 = 0.0f;
            }
            aVar.K(lVar, i5, i6, f5);
        }

        public static /* synthetic */ void N(a aVar, l lVar, long j5, float f5, int i5, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: place-70tqf50");
            }
            if ((i5 & 2) != 0) {
                f5 = 0.0f;
            }
            aVar.M(lVar, j5, f5);
        }

        public static /* synthetic */ void T(a aVar, l lVar, int i5, int i6, float f5, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelative");
            }
            if ((i7 & 4) != 0) {
                f5 = 0.0f;
            }
            aVar.Q(lVar, i5, i6, f5);
        }

        public static /* synthetic */ void W(a aVar, l lVar, int i5, int i6, float f5, u3.l lVar2, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer");
            }
            if ((i7 & 4) != 0) {
                f5 = 0.0f;
            }
            float f6 = f5;
            if ((i7 & 8) != 0) {
                lVar2 = m.f403a;
            }
            aVar.U(lVar, i5, i6, f6, lVar2);
        }

        public static /* synthetic */ void b0(a aVar, l lVar, int i5, int i6, float f5, u3.l lVar2, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer");
            }
            if ((i7 & 4) != 0) {
                f5 = 0.0f;
            }
            float f6 = f5;
            if ((i7 & 8) != 0) {
                lVar2 = m.f403a;
            }
            aVar.X(lVar, i5, i6, f6, lVar2);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public abstract y1.s F();

        /* JADX INFO: Access modifiers changed from: protected */
        public abstract int G();

        public final void K(l lVar, int i5, int i6, float f5) {
            long jD = y1.m.d((i6 & 4294967295L) | (i5 << 32));
            I(lVar);
            lVar.I0(y1.m.k(jD, lVar.f401q), f5, null);
        }

        public final void M(l lVar, long j5, float f5) {
            I(lVar);
            lVar.I0(y1.m.k(j5, lVar.f401q), f5, null);
        }

        public final void Q(l lVar, int i5, int i6, float f5) {
            long jD = y1.m.d((i5 << 32) | (i6 & 4294967295L));
            if (F() == y1.s.f6144m || G() == 0) {
                I(lVar);
                lVar.I0(y1.m.k(jD, lVar.f401q), f5, null);
            } else {
                long jD2 = y1.m.d((((G() - lVar.C0()) - y1.m.g(jD)) << 32) | (y1.m.h(jD) & 4294967295L));
                I(lVar);
                lVar.I0(y1.m.k(jD2, lVar.f401q), f5, null);
            }
        }

        public final void U(l lVar, int i5, int i6, float f5, u3.l lVar2) {
            long jD = y1.m.d((i5 << 32) | (i6 & 4294967295L));
            if (F() == y1.s.f6144m || G() == 0) {
                I(lVar);
                lVar.I0(y1.m.k(jD, lVar.f401q), f5, lVar2);
            } else {
                long jD2 = y1.m.d((((G() - lVar.C0()) - y1.m.g(jD)) << 32) | (y1.m.h(jD) & 4294967295L));
                I(lVar);
                lVar.I0(y1.m.k(jD2, lVar.f401q), f5, lVar2);
            }
        }

        public final void X(l lVar, int i5, int i6, float f5, u3.l lVar2) {
            long jD = y1.m.d((i6 & 4294967295L) | (i5 << 32));
            I(lVar);
            lVar.I0(y1.m.k(jD, lVar.f401q), f5, lVar2);
        }

        public final void c0(l lVar, long j5, float f5, u3.l lVar2) {
            I(lVar);
            lVar.I0(y1.m.k(j5, lVar.f401q), f5, lVar2);
        }

        public final void d0(l lVar, long j5, s0.c cVar, float f5) {
            I(lVar);
            lVar.G0(y1.m.k(j5, lVar.f401q), f5, cVar);
        }

        public float z(r rVar, float f5) {
            return f5;
        }
    }
}
