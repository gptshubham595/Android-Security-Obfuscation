package c4;

import c4.j;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class l extends q0 implements k, o3.e, j2 {

    /* renamed from: r, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f1449r = AtomicIntegerFieldUpdater.newUpdater(l.class, "_decisionAndIndex$volatile");

    /* renamed from: s, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f1450s = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_state$volatile");

    /* renamed from: t, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f1451t = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* renamed from: p, reason: collision with root package name */
    private final m3.d f1452p;

    /* renamed from: q, reason: collision with root package name */
    private final m3.g f1453q;

    public l(m3.d dVar, int i5) {
        super(i5);
        this.f1452p = dVar;
        this.f1453q = dVar.d();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = d.f1418a;
    }

    private final t0 C() {
        k1 k1Var = (k1) d().a(k1.f1445c);
        if (k1Var == null) {
            return null;
        }
        t0 t0VarJ = o1.j(k1Var, false, new p(this), 1, null);
        androidx.concurrent.futures.b.a(f1451t, this, null, t0VarJ);
        return t0VarJ;
    }

    private final void D(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1450s;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof d) {
                if (androidx.concurrent.futures.b.a(f1450s, this, obj2, obj)) {
                    return;
                }
            } else if ((obj2 instanceof j) || (obj2 instanceof h4.a0)) {
                L(obj, obj2);
            } else {
                if (obj2 instanceof v) {
                    v vVar = (v) obj2;
                    if (!vVar.c()) {
                        L(obj, obj2);
                    }
                    if (obj2 instanceof o) {
                        Throwable th = vVar.f1500a;
                        if (obj instanceof j) {
                            k((j) obj, th);
                            return;
                        } else {
                            v3.n.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                            m((h4.a0) obj, th);
                            return;
                        }
                    }
                    return;
                }
                if (obj2 instanceof u) {
                    u uVar = (u) obj2;
                    if (uVar.f1494b != null) {
                        L(obj, obj2);
                    }
                    if (obj instanceof h4.a0) {
                        return;
                    }
                    v3.n.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    j jVar = (j) obj;
                    if (uVar.c()) {
                        k(jVar, uVar.f1497e);
                        return;
                    } else {
                        if (androidx.concurrent.futures.b.a(f1450s, this, obj2, u.b(uVar, null, jVar, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (obj instanceof h4.a0) {
                        return;
                    }
                    v3.n.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    if (androidx.concurrent.futures.b.a(f1450s, this, obj2, new u(obj2, (j) obj, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    private final boolean J() {
        if (!r0.c(this.f1465o)) {
            return false;
        }
        m3.d dVar = this.f1452p;
        v3.n.c(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((h4.h) dVar).n();
    }

    private final void L(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    public static /* synthetic */ void S(l lVar, Object obj, int i5, u3.q qVar, int i6, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i6 & 4) != 0) {
            qVar = null;
        }
        lVar.R(obj, i5, qVar);
    }

    private final Object T(x1 x1Var, Object obj, int i5, u3.q qVar, Object obj2) {
        if (obj instanceof v) {
            return obj;
        }
        if ((r0.b(i5) || obj2 != null) && !(qVar == null && !(x1Var instanceof j) && obj2 == null)) {
            return new u(obj, x1Var instanceof j ? (j) x1Var : null, qVar, obj2, null, 16, null);
        }
        return obj;
    }

    private final boolean U() {
        int i5;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f1449r;
        do {
            i5 = atomicIntegerFieldUpdater.get(this);
            int i6 = i5 >> 29;
            if (i6 != 0) {
                if (i6 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f1449r.compareAndSet(this, i5, 1073741824 + (536870911 & i5)));
        return true;
    }

    private final h4.d0 V(Object obj, Object obj2, u3.q qVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1450s;
        while (true) {
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (!(obj3 instanceof x1)) {
                Object obj4 = obj2;
                if ((obj3 instanceof u) && obj4 != null && ((u) obj3).f1496d == obj4) {
                    return m.f1457a;
                }
                return null;
            }
            Object obj5 = obj;
            Object obj6 = obj2;
            u3.q qVar2 = qVar;
            if (androidx.concurrent.futures.b.a(f1450s, this, obj3, T((x1) obj3, obj5, this.f1465o, qVar2, obj6))) {
                p();
                return m.f1457a;
            }
            obj = obj5;
            qVar = qVar2;
            obj2 = obj6;
        }
    }

    private final boolean W() {
        int i5;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f1449r;
        do {
            i5 = atomicIntegerFieldUpdater.get(this);
            int i6 = i5 >> 29;
            if (i6 != 0) {
                if (i6 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f1449r.compareAndSet(this, i5, 536870912 + (536870911 & i5)));
        return true;
    }

    private final Void j(Object obj) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
    }

    private final void m(h4.a0 a0Var, Throwable th) {
        int i5 = f1449r.get(this) & 536870911;
        if (i5 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            a0Var.s(i5, th, d());
        } catch (Throwable th2) {
            f0.a(d(), new w("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    private final boolean n(Throwable th) {
        if (!J()) {
            return false;
        }
        m3.d dVar = this.f1452p;
        v3.n.c(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((h4.h) dVar).o(th);
    }

    private final void p() {
        if (J()) {
            return;
        }
        o();
    }

    private final void q(int i5) {
        if (U()) {
            return;
        }
        r0.a(this, i5);
    }

    private final t0 s() {
        return (t0) f1451t.get(this);
    }

    private final String x() {
        Object objU = u();
        return objU instanceof x1 ? "Active" : objU instanceof o ? "Cancelled" : "Completed";
    }

    public void B() {
        t0 t0VarC = C();
        if (t0VarC != null && H()) {
            t0VarC.a();
            f1451t.set(this, w1.f1506m);
        }
    }

    public final void E(j jVar) {
        D(jVar);
    }

    @Override // c4.k
    public void F(d0 d0Var, Object obj) {
        m3.d dVar = this.f1452p;
        h4.h hVar = dVar instanceof h4.h ? (h4.h) dVar : null;
        S(this, obj, (hVar != null ? hVar.f2468p : null) == d0Var ? 4 : this.f1465o, null, 4, null);
    }

    @Override // c4.k
    public void G(u3.l lVar) {
        n.c(this, new j.a(lVar));
    }

    public boolean H() {
        return !(u() instanceof x1);
    }

    @Override // c4.k
    public Object I(Object obj, Object obj2, u3.q qVar) {
        return V(obj, obj2, qVar);
    }

    @Override // c4.k
    public void K(Object obj) {
        q(this.f1465o);
    }

    protected String M() {
        return "CancellableContinuation";
    }

    public final void N(Throwable th) {
        if (n(th)) {
            return;
        }
        w(th);
        p();
    }

    public final void O() {
        Throwable thQ;
        m3.d dVar = this.f1452p;
        h4.h hVar = dVar instanceof h4.h ? (h4.h) dVar : null;
        if (hVar == null || (thQ = hVar.q(this)) == null) {
            return;
        }
        o();
        w(thQ);
    }

    public final boolean P() {
        Object obj = f1450s.get(this);
        if ((obj instanceof u) && ((u) obj).f1496d != null) {
            o();
            return false;
        }
        f1449r.set(this, 536870911);
        f1450s.set(this, d.f1418a);
        return true;
    }

    public void Q(Object obj, u3.q qVar) {
        R(obj, this.f1465o, qVar);
    }

    public final void R(Object obj, int i5, u3.q qVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1450s;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof x1)) {
                Object obj3 = obj;
                u3.q qVar2 = qVar;
                if (obj2 instanceof o) {
                    o oVar = (o) obj2;
                    if (oVar.e()) {
                        if (qVar2 != null) {
                            l(qVar2, oVar.f1500a, obj3);
                            return;
                        }
                        return;
                    }
                }
                j(obj3);
                throw new i3.f();
            }
            Object obj4 = obj;
            int i6 = i5;
            u3.q qVar3 = qVar;
            if (androidx.concurrent.futures.b.a(f1450s, this, obj2, T((x1) obj2, obj4, i6, qVar3, null))) {
                p();
                q(i6);
                return;
            } else {
                obj = obj4;
                i5 = i6;
                qVar = qVar3;
            }
        }
    }

    @Override // c4.q0
    public void a(Object obj, Throwable th) {
        Throwable th2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1450s;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof x1) {
                throw new IllegalStateException("Not completed");
            }
            if (obj2 instanceof v) {
                return;
            }
            if (obj2 instanceof u) {
                u uVar = (u) obj2;
                if (uVar.c()) {
                    throw new IllegalStateException("Must be called at most once");
                }
                Throwable th3 = th;
                th2 = th3;
                if (androidx.concurrent.futures.b.a(f1450s, this, obj2, u.b(uVar, null, null, null, null, th3, 15, null))) {
                    uVar.d(this, th2);
                    return;
                }
            } else {
                th2 = th;
                if (androidx.concurrent.futures.b.a(f1450s, this, obj2, new u(obj2, null, null, null, th2, 14, null))) {
                    return;
                }
            }
            th = th2;
        }
    }

    @Override // c4.j2
    public void b(h4.a0 a0Var, int i5) {
        int i6;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f1449r;
        do {
            i6 = atomicIntegerFieldUpdater.get(this);
            if ((i6 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i6, ((i6 >> 29) << 29) + i5));
        D(a0Var);
    }

    @Override // c4.q0
    public final m3.d c() {
        return this.f1452p;
    }

    @Override // m3.d
    public m3.g d() {
        return this.f1453q;
    }

    @Override // c4.q0
    public Throwable e(Object obj) {
        Throwable thE = super.e(obj);
        if (thE != null) {
            return thE;
        }
        return null;
    }

    @Override // c4.q0
    public Object f(Object obj) {
        return obj instanceof u ? ((u) obj).f1493a : obj;
    }

    @Override // o3.e
    public o3.e g() {
        m3.d dVar = this.f1452p;
        if (dVar instanceof o3.e) {
            return (o3.e) dVar;
        }
        return null;
    }

    @Override // c4.q0
    public Object i() {
        return u();
    }

    public final void k(j jVar, Throwable th) {
        try {
            jVar.a(th);
        } catch (Throwable th2) {
            f0.a(d(), new w("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void l(u3.q qVar, Throwable th, Object obj) {
        try {
            qVar.e(th, obj, d());
        } catch (Throwable th2) {
            f0.a(d(), new w("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void o() {
        t0 t0VarS = s();
        if (t0VarS == null) {
            return;
        }
        t0VarS.a();
        f1451t.set(this, w1.f1506m);
    }

    public Throwable r(k1 k1Var) {
        return k1Var.r();
    }

    public final Object t() {
        k1 k1Var;
        boolean zJ = J();
        if (W()) {
            if (s() == null) {
                C();
            }
            if (zJ) {
                O();
            }
            return n3.b.e();
        }
        if (zJ) {
            O();
        }
        Object objU = u();
        if (objU instanceof v) {
            throw ((v) objU).f1500a;
        }
        if (!r0.b(this.f1465o) || (k1Var = (k1) d().a(k1.f1445c)) == null || k1Var.b()) {
            return f(objU);
        }
        CancellationException cancellationExceptionR = k1Var.r();
        a(objU, cancellationExceptionR);
        throw cancellationExceptionR;
    }

    public String toString() {
        return M() + '(' + k0.c(this.f1452p) + "){" + x() + "}@" + k0.b(this);
    }

    public final Object u() {
        return f1450s.get(this);
    }

    @Override // m3.d
    public void v(Object obj) {
        S(this, x.c(obj, this), this.f1465o, null, 4, null);
    }

    @Override // c4.k
    public boolean w(Throwable th) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1450s;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof x1)) {
                return false;
            }
        } while (!androidx.concurrent.futures.b.a(f1450s, this, obj, new o(this, th, (obj instanceof j) || (obj instanceof h4.a0))));
        x1 x1Var = (x1) obj;
        if (x1Var instanceof j) {
            k((j) obj, th);
        } else if (x1Var instanceof h4.a0) {
            m((h4.a0) obj, th);
        }
        p();
        q(this.f1465o);
        return true;
    }
}
