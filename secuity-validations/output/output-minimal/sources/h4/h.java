package h4;

import c4.e2;
import c4.q0;
import c4.w0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class h extends q0 implements o3.e, m3.d {

    /* renamed from: t, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f2467t = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* renamed from: p, reason: collision with root package name */
    public final c4.d0 f2468p;

    /* renamed from: q, reason: collision with root package name */
    public final m3.d f2469q;

    /* renamed from: r, reason: collision with root package name */
    public Object f2470r;

    /* renamed from: s, reason: collision with root package name */
    public final Object f2471s;

    public h(c4.d0 d0Var, m3.d dVar) {
        super(-1);
        this.f2468p = d0Var;
        this.f2469q = dVar;
        this.f2470r = i.f2472a;
        this.f2471s = k0.g(d());
    }

    private final c4.l l() {
        Object obj = f2467t.get(this);
        if (obj instanceof c4.l) {
            return (c4.l) obj;
        }
        return null;
    }

    @Override // m3.d
    public m3.g d() {
        return this.f2469q.d();
    }

    @Override // o3.e
    public o3.e g() {
        m3.d dVar = this.f2469q;
        if (dVar instanceof o3.e) {
            return (o3.e) dVar;
        }
        return null;
    }

    @Override // c4.q0
    public Object i() {
        Object obj = this.f2470r;
        this.f2470r = i.f2472a;
        return obj;
    }

    public final void j() {
        while (f2467t.get(this) == i.f2473b) {
        }
    }

    public final c4.l k() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2467t;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                f2467t.set(this, i.f2473b);
                return null;
            }
            if (obj instanceof c4.l) {
                if (androidx.concurrent.futures.b.a(f2467t, this, obj, i.f2473b)) {
                    return (c4.l) obj;
                }
            } else if (obj != i.f2473b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    public final boolean n() {
        return f2467t.get(this) != null;
    }

    public final boolean o(Throwable th) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2467t;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            d0 d0Var = i.f2473b;
            if (v3.n.a(obj, d0Var)) {
                if (androidx.concurrent.futures.b.a(f2467t, this, d0Var, th)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (androidx.concurrent.futures.b.a(f2467t, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    public final void p() {
        j();
        c4.l lVarL = l();
        if (lVarL != null) {
            lVarL.o();
        }
    }

    public final Throwable q(c4.k kVar) {
        d0 d0Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2467t;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            d0Var = i.f2473b;
            if (obj != d0Var) {
                if (obj instanceof Throwable) {
                    if (androidx.concurrent.futures.b.a(f2467t, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!androidx.concurrent.futures.b.a(f2467t, this, d0Var, kVar));
        return null;
    }

    public String toString() {
        return "DispatchedContinuation[" + this.f2468p + ", " + c4.k0.c(this.f2469q) + ']';
    }

    @Override // m3.d
    public void v(Object obj) {
        Object objB = c4.x.b(obj);
        if (this.f2468p.u(d())) {
            this.f2470r = objB;
            this.f1465o = 0;
            this.f2468p.l(d(), this);
            return;
        }
        w0 w0VarB = e2.f1426a.b();
        if (w0VarB.J()) {
            this.f2470r = objB;
            this.f1465o = 0;
            w0VarB.F(this);
            return;
        }
        w0VarB.H(true);
        try {
            m3.g gVarD = d();
            Object objI = k0.i(gVarD, this.f2471s);
            try {
                this.f2469q.v(obj);
                i3.x xVar = i3.x.f2830a;
                while (w0VarB.M()) {
                }
            } finally {
                k0.f(gVarD, objI);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // c4.q0
    public m3.d c() {
        return this;
    }
}
