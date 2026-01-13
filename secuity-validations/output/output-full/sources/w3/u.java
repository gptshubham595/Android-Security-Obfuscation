package w3;

import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class u {

    /* renamed from: a, reason: collision with root package name */
    public static final b4.u f3715a = new b4.u("RESUME_TOKEN", 0);

    /* renamed from: b, reason: collision with root package name */
    public static final b4.u f3716b = new b4.u("REMOVED_TASK", 0);

    /* renamed from: c, reason: collision with root package name */
    public static final b4.u f3717c = new b4.u("CLOSED_EMPTY", 0);

    /* renamed from: d, reason: collision with root package name */
    public static final b4.u f3718d = new b4.u("COMPLETING_ALREADY", 0);

    /* renamed from: e, reason: collision with root package name */
    public static final b4.u f3719e = new b4.u("COMPLETING_WAITING_CHILDREN", 0);

    /* renamed from: f, reason: collision with root package name */
    public static final b4.u f3720f = new b4.u("COMPLETING_RETRY", 0);

    /* renamed from: g, reason: collision with root package name */
    public static final b4.u f3721g = new b4.u("TOO_LATE_TO_CANCEL", 0);

    /* renamed from: h, reason: collision with root package name */
    public static final b4.u f3722h = new b4.u("SEALED", 0);

    /* renamed from: i, reason: collision with root package name */
    public static final c0 f3723i = new c0(false);

    /* renamed from: j, reason: collision with root package name */
    public static final c0 f3724j = new c0(true);

    public static final b4.c a(h3.i iVar) {
        if (iVar.c(q.f3700e) == null) {
            iVar = iVar.t(new p0(null));
        }
        return new b4.c(iVar);
    }

    public static final Object b(long j4, j3.c cVar) {
        if (j4 > 0) {
            g gVar = new g(1, r3.a.D(cVar));
            gVar.r();
            if (j4 < Long.MAX_VALUE) {
                h3.g gVarC = gVar.f3668h.c(h3.e.f1456d);
                x xVar = gVarC instanceof x ? (x) gVarC : null;
                if (xVar == null) {
                    xVar = w.f3730a;
                }
                xVar.e(j4, gVar);
            }
            Object objQ = gVar.q();
            if (objQ == i3.a.f1753d) {
                return objQ;
            }
        }
        return d3.n.f1059a;
    }

    public static final void c(h3.i iVar) {
        n0 n0Var = (n0) iVar.c(q.f3700e);
        if (n0Var != null && !n0Var.b()) {
            throw n0Var.g();
        }
    }

    public static final h3.i d(h3.i iVar, h3.i iVar2, boolean z4) {
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) iVar.s(bool, new n(1))).booleanValue();
        boolean zBooleanValue2 = ((Boolean) iVar2.s(bool, new n(1))).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return iVar.t(iVar2);
        }
        a4.r rVar = new a4.r(29);
        h3.j jVar = h3.j.f1457d;
        h3.i iVar3 = (h3.i) iVar.s(jVar, rVar);
        Object objS = iVar2;
        if (zBooleanValue2) {
            objS = iVar2.s(jVar, new n(0));
        }
        return iVar3.t((h3.i) objS);
    }

    public static final String e(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final g f(h3.d dVar) {
        g gVar;
        g gVar2;
        if (!(dVar instanceof b4.f)) {
            return new g(1, dVar);
        }
        b4.f fVar = (b4.f) dVar;
        b4.u uVar = b4.a.f591c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b4.f.f601k;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(fVar);
            gVar = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(fVar, uVar);
                gVar2 = null;
                break;
            }
            if (obj instanceof g) {
                while (!atomicReferenceFieldUpdater.compareAndSet(fVar, obj, uVar)) {
                    if (atomicReferenceFieldUpdater.get(fVar) != obj) {
                        break;
                    }
                }
                gVar2 = (g) obj;
                break loop0;
            }
            if (obj != uVar && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (gVar2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = g.f3665j;
            Object obj2 = atomicReferenceFieldUpdater2.get(gVar2);
            if (!(obj2 instanceof l) || ((l) obj2).f3686d == null) {
                g.f3664i.set(gVar2, 536870911);
                atomicReferenceFieldUpdater2.set(gVar2, b.f3650a);
                gVar = gVar2;
            } else {
                gVar2.o();
            }
            if (gVar != null) {
                return gVar;
            }
        }
        return new g(2, dVar);
    }

    public static final void g(h3.i iVar, Throwable th) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            r rVar = (r) iVar.c(q.f3699d);
            if (rVar != null) {
                rVar.f(iVar, th);
            } else {
                b4.a.d(iVar, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                r3.a.g(runtimeException, th);
                th = runtimeException;
            }
            b4.a.d(iVar, th);
        }
    }

    public static final b0 h(n0 n0Var, boolean z4, r0 r0Var) {
        return n0Var instanceof u0 ? ((u0) n0Var).L(z4, r0Var) : n0Var.d(r0Var.k(), z4, new q0(1, r0Var, r0.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0, 0));
    }

    public static a1 i(s sVar, h3.i iVar, o3.e eVar, int i4) {
        if ((i4 & 1) != 0) {
            iVar = h3.j.f1457d;
        }
        t tVar = (i4 & 2) != 0 ? t.f3706d : t.f3709g;
        h3.i iVarD = d(sVar.m(), iVar, true);
        d4.e eVar2 = a0.f3649a;
        if (iVarD != eVar2 && iVarD.c(h3.e.f1456d) == null) {
            iVarD = iVarD.t(eVar2);
        }
        a1 v0Var = tVar == t.f3707e ? new v0(iVarD, eVar) : new a1(iVarD, true);
        v0Var.a0(tVar, v0Var, eVar);
        return v0Var;
    }

    public static final Object j(Object obj) {
        return obj instanceof m ? r3.a.o(((m) obj).f3690a) : obj;
    }

    public static final void k(g gVar, h3.d dVar, boolean z4) {
        Object obj = g.f3665j.get(gVar);
        Throwable thD = gVar.d(obj);
        Object objO = thD != null ? r3.a.o(thD) : gVar.f(obj);
        if (!z4) {
            dVar.n(objO);
            return;
        }
        p3.g.c(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        b4.f fVar = (b4.f) dVar;
        j3.c cVar = fVar.f603h;
        Object obj2 = fVar.f605j;
        h3.i iVarJ = cVar.j();
        Object objL = b4.a.l(iVarJ, obj2);
        g1 g1VarN = objL != b4.a.f592d ? n(cVar, iVarJ, objL) : null;
        try {
            cVar.n(objO);
            if (g1VarN == null || g1VarN.b0()) {
                b4.a.g(iVarJ, objL);
            }
        } catch (Throwable th) {
            if (g1VarN == null || g1VarN.b0()) {
                b4.a.g(iVarJ, objL);
            }
            throw th;
        }
    }

    public static final String l(h3.d dVar) {
        Object objO;
        if (dVar instanceof b4.f) {
            return ((b4.f) dVar).toString();
        }
        try {
            objO = dVar + '@' + e(dVar);
        } catch (Throwable th) {
            objO = r3.a.o(th);
        }
        if (d3.k.a(objO) != null) {
            objO = dVar.getClass().getName() + '@' + e(dVar);
        }
        return (String) objO;
    }

    public static final Object m(Object obj) {
        k0 k0Var;
        l0 l0Var = obj instanceof l0 ? (l0) obj : null;
        return (l0Var == null || (k0Var = l0Var.f3688a) == null) ? obj : k0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [j3.c] */
    /* JADX WARN: Type inference failed for: r2v1, types: [j3.d] */
    /* JADX WARN: Type inference failed for: r2v2, types: [j3.d] */
    public static final g1 n(j3.c cVar, h3.i iVar, Object obj) {
        g1 g1Var = null;
        if (cVar != 0 && iVar.c(h1.f3678d) != null) {
            while (true) {
                if ((cVar instanceof y) || (cVar = cVar.e()) == 0) {
                    break;
                }
                if (cVar instanceof g1) {
                    g1Var = (g1) cVar;
                    break;
                }
            }
            if (g1Var != null) {
                g1Var.c0(iVar, obj);
            }
        }
        return g1Var;
    }
}
