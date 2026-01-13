package c4;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class x0 extends y0 implements n0 {

    /* renamed from: r, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f1507r = AtomicReferenceFieldUpdater.newUpdater(x0.class, Object.class, "_queue$volatile");

    /* renamed from: s, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f1508s = AtomicReferenceFieldUpdater.newUpdater(x0.class, Object.class, "_delayed$volatile");

    /* renamed from: t, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f1509t = AtomicIntegerFieldUpdater.newUpdater(x0.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private final class a extends b {

        /* renamed from: o, reason: collision with root package name */
        private final k f1510o;

        public a(long j5, k kVar) {
            super(j5);
            this.f1510o = kVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1510o.F(x0.this, i3.x.f2830a);
        }

        @Override // c4.x0.b
        public String toString() {
            return super.toString() + this.f1510o;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static abstract class b implements Runnable, Comparable, t0, h4.n0 {
        private volatile Object _heap;

        /* renamed from: m, reason: collision with root package name */
        public long f1512m;

        /* renamed from: n, reason: collision with root package name */
        private int f1513n = -1;

        public b(long j5) {
            this.f1512m = j5;
        }

        @Override // c4.t0
        public final void a() {
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    if (obj == a1.f1416a) {
                        return;
                    }
                    c cVar = obj instanceof c ? (c) obj : null;
                    if (cVar != null) {
                        cVar.h(this);
                    }
                    this._heap = a1.f1416a;
                    i3.x xVar = i3.x.f2830a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // h4.n0
        public h4.m0 b() {
            Object obj = this._heap;
            if (obj instanceof h4.m0) {
                return (h4.m0) obj;
            }
            return null;
        }

        @Override // h4.n0
        public void d(h4.m0 m0Var) {
            if (this._heap == a1.f1416a) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            this._heap = m0Var;
        }

        @Override // java.lang.Comparable
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            long j5 = this.f1512m - bVar.f1512m;
            if (j5 > 0) {
                return 1;
            }
            return j5 < 0 ? -1 : 0;
        }

        public final int f(long j5, c cVar, x0 x0Var) {
            synchronized (this) {
                if (this._heap == a1.f1416a) {
                    return 2;
                }
                synchronized (cVar) {
                    try {
                        b bVar = (b) cVar.b();
                        if (x0Var.a0()) {
                            return 1;
                        }
                        if (bVar == null) {
                            cVar.f1514c = j5;
                        } else {
                            long j6 = bVar.f1512m;
                            if (j6 - j5 < 0) {
                                j5 = j6;
                            }
                            if (j5 - cVar.f1514c > 0) {
                                cVar.f1514c = j5;
                            }
                        }
                        long j7 = this.f1512m;
                        long j8 = cVar.f1514c;
                        if (j7 - j8 < 0) {
                            this.f1512m = j8;
                        }
                        cVar.a(this);
                        return 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public final boolean g(long j5) {
            return j5 - this.f1512m >= 0;
        }

        @Override // h4.n0
        public int getIndex() {
            return this.f1513n;
        }

        @Override // h4.n0
        public void setIndex(int i5) {
            this.f1513n = i5;
        }

        public String toString() {
            return "Delayed[nanos=" + this.f1512m + ']';
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class c extends h4.m0 {

        /* renamed from: c, reason: collision with root package name */
        public long f1514c;

        public c(long j5) {
            this.f1514c = j5;
        }
    }

    private final void S() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1507r;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                if (androidx.concurrent.futures.b.a(f1507r, this, null, a1.f1417b)) {
                    return;
                }
            } else if (obj instanceof h4.q) {
                ((h4.q) obj).d();
                return;
            } else {
                if (obj == a1.f1417b) {
                    return;
                }
                h4.q qVar = new h4.q(8, true);
                v3.n.c(obj, "null cannot be cast to non-null type java.lang.Runnable");
                qVar.a((Runnable) obj);
                if (androidx.concurrent.futures.b.a(f1507r, this, obj, qVar)) {
                    return;
                }
            }
        }
    }

    private final Runnable T() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1507r;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                return null;
            }
            if (obj instanceof h4.q) {
                v3.n.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                h4.q qVar = (h4.q) obj;
                Object objM = qVar.m();
                if (objM != h4.q.f2501h) {
                    return (Runnable) objM;
                }
                androidx.concurrent.futures.b.a(f1507r, this, obj, qVar.l());
            } else {
                if (obj == a1.f1417b) {
                    return null;
                }
                if (androidx.concurrent.futures.b.a(f1507r, this, obj, null)) {
                    v3.n.c(obj, "null cannot be cast to non-null type java.lang.Runnable");
                    return (Runnable) obj;
                }
            }
        }
    }

    private final void V() {
        h4.n0 n0VarI;
        c cVar = (c) f1508s.get(this);
        if (cVar == null || cVar.e()) {
            return;
        }
        c4.c.a();
        long jNanoTime = System.nanoTime();
        do {
            synchronized (cVar) {
                try {
                    h4.n0 n0VarB = cVar.b();
                    if (n0VarB != null) {
                        b bVar = (b) n0VarB;
                        n0VarI = bVar.g(jNanoTime) ? W(bVar) : false ? cVar.i(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (((b) n0VarI) != null);
    }

    private final boolean W(Runnable runnable) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1507r;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (a0()) {
                return false;
            }
            if (obj == null) {
                if (androidx.concurrent.futures.b.a(f1507r, this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof h4.q) {
                v3.n.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                h4.q qVar = (h4.q) obj;
                int iA = qVar.a(runnable);
                if (iA == 0) {
                    return true;
                }
                if (iA == 1) {
                    androidx.concurrent.futures.b.a(f1507r, this, obj, qVar.l());
                } else if (iA == 2) {
                    return false;
                }
            } else {
                if (obj == a1.f1417b) {
                    return false;
                }
                h4.q qVar2 = new h4.q(8, true);
                v3.n.c(obj, "null cannot be cast to non-null type java.lang.Runnable");
                qVar2.a((Runnable) obj);
                qVar2.a(runnable);
                if (androidx.concurrent.futures.b.a(f1507r, this, obj, qVar2)) {
                    return true;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a0() {
        return f1509t.get(this) != 0;
    }

    private final void c0() {
        b bVar;
        c4.c.a();
        long jNanoTime = System.nanoTime();
        while (true) {
            c cVar = (c) f1508s.get(this);
            if (cVar == null || (bVar = (b) cVar.j()) == null) {
                return;
            } else {
                P(jNanoTime, bVar);
            }
        }
    }

    private final int f0(long j5, b bVar) {
        if (a0()) {
            return 1;
        }
        c cVar = (c) f1508s.get(this);
        if (cVar == null) {
            androidx.concurrent.futures.b.a(f1508s, this, null, new c(j5));
            Object obj = f1508s.get(this);
            v3.n.b(obj);
            cVar = (c) obj;
        }
        return bVar.f(j5, cVar, this);
    }

    private final void g0(boolean z4) {
        f1509t.set(this, z4 ? 1 : 0);
    }

    private final boolean h0(b bVar) {
        c cVar = (c) f1508s.get(this);
        return (cVar != null ? (b) cVar.f() : null) == bVar;
    }

    @Override // c4.w0
    protected long G() {
        b bVar;
        if (super.G() == 0) {
            return 0L;
        }
        Object obj = f1507r.get(this);
        if (obj != null) {
            if (!(obj instanceof h4.q)) {
                return obj == a1.f1417b ? Long.MAX_VALUE : 0L;
            }
            if (!((h4.q) obj).j()) {
                return 0L;
            }
        }
        c cVar = (c) f1508s.get(this);
        if (cVar == null || (bVar = (b) cVar.f()) == null) {
            return Long.MAX_VALUE;
        }
        long j5 = bVar.f1512m;
        c4.c.a();
        return y3.g.f(j5 - System.nanoTime(), 0L);
    }

    @Override // c4.w0
    public long L() {
        if (M()) {
            return 0L;
        }
        V();
        Runnable runnableT = T();
        if (runnableT == null) {
            return G();
        }
        runnableT.run();
        return 0L;
    }

    public void U(Runnable runnable) {
        V();
        if (W(runnable)) {
            Q();
        } else {
            l0.f1454u.U(runnable);
        }
    }

    protected boolean b0() {
        if (!K()) {
            return false;
        }
        c cVar = (c) f1508s.get(this);
        if (cVar != null && !cVar.e()) {
            return false;
        }
        Object obj = f1507r.get(this);
        if (obj == null) {
            return true;
        }
        return obj instanceof h4.q ? ((h4.q) obj).j() : obj == a1.f1417b;
    }

    protected final void d0() {
        f1507r.set(this, null);
        f1508s.set(this, null);
    }

    public final void e0(long j5, b bVar) {
        int iF0 = f0(j5, bVar);
        if (iF0 == 0) {
            if (h0(bVar)) {
                Q();
            }
        } else if (iF0 == 1) {
            P(j5, bVar);
        } else if (iF0 != 2) {
            throw new IllegalStateException("unexpected result");
        }
    }

    @Override // c4.n0
    public void i(long j5, k kVar) {
        long jC = a1.c(j5);
        if (jC < 4611686018427387903L) {
            c4.c.a();
            long jNanoTime = System.nanoTime();
            a aVar = new a(jC + jNanoTime, kVar);
            e0(jNanoTime, aVar);
            n.a(kVar, aVar);
        }
    }

    @Override // c4.d0
    public final void l(m3.g gVar, Runnable runnable) {
        U(runnable);
    }

    @Override // c4.w0
    public void shutdown() {
        e2.f1426a.c();
        g0(true);
        S();
        while (L() <= 0) {
        }
        c0();
    }
}
