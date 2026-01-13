package h4;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class k extends c4.d0 implements c4.n0 {

    /* renamed from: u, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f2474u = AtomicIntegerFieldUpdater.newUpdater(k.class, "runningWorkers$volatile");

    /* renamed from: o, reason: collision with root package name */
    private final /* synthetic */ c4.n0 f2475o;

    /* renamed from: p, reason: collision with root package name */
    private final c4.d0 f2476p;

    /* renamed from: q, reason: collision with root package name */
    private final int f2477q;

    /* renamed from: r, reason: collision with root package name */
    private final String f2478r;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* renamed from: s, reason: collision with root package name */
    private final p f2479s;

    /* renamed from: t, reason: collision with root package name */
    private final Object f2480t;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private final class a implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        private Runnable f2481m;

        public a(Runnable runnable) {
            this.f2481m = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i5 = 0;
            while (true) {
                try {
                    this.f2481m.run();
                } catch (Throwable th) {
                    c4.f0.a(m3.h.f3540m, th);
                }
                Runnable runnableF = k.this.F();
                if (runnableF == null) {
                    return;
                }
                this.f2481m = runnableF;
                i5++;
                if (i5 >= 16 && k.this.f2476p.u(k.this)) {
                    k.this.f2476p.l(k.this, this);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k(c4.d0 d0Var, int i5, String str) {
        c4.n0 n0Var = d0Var instanceof c4.n0 ? (c4.n0) d0Var : null;
        this.f2475o = n0Var == null ? c4.m0.a() : n0Var;
        this.f2476p = d0Var;
        this.f2477q = i5;
        this.f2478r = str;
        this.f2479s = new p(false);
        this.f2480t = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Runnable F() {
        while (true) {
            Runnable runnable = (Runnable) this.f2479s.e();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f2480t) {
                f2474u.decrementAndGet(this);
                if (this.f2479s.c() == 0) {
                    return null;
                }
                f2474u.incrementAndGet(this);
            }
        }
    }

    private final boolean G() {
        synchronized (this.f2480t) {
            if (f2474u.get(this) >= this.f2477q) {
                return false;
            }
            f2474u.incrementAndGet(this);
            return true;
        }
    }

    @Override // c4.n0
    public void i(long j5, c4.k kVar) {
        this.f2475o.i(j5, kVar);
    }

    @Override // c4.d0
    public void l(m3.g gVar, Runnable runnable) {
        Runnable runnableF;
        this.f2479s.a(runnable);
        if (f2474u.get(this) >= this.f2477q || !G() || (runnableF = F()) == null) {
            return;
        }
        this.f2476p.l(this, new a(runnableF));
    }

    @Override // c4.d0
    public String toString() {
        String str = this.f2478r;
        if (str != null) {
            return str;
        }
        return this.f2476p + ".limitedParallelism(" + this.f2477q + ')';
    }

    @Override // c4.d0
    public c4.d0 v(int i5, String str) {
        l.a(i5);
        return i5 >= this.f2477q ? l.b(this, str) : super.v(i5, str);
    }
}
