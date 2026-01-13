package c4;

import c4.k1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import m3.g;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class q1 implements k1, s, y1 {

    /* renamed from: m, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f1466m = AtomicReferenceFieldUpdater.newUpdater(q1.class, Object.class, "_state$volatile");

    /* renamed from: n, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f1467n = AtomicReferenceFieldUpdater.newUpdater(q1.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static final class a extends p1 {

        /* renamed from: q, reason: collision with root package name */
        private final q1 f1468q;

        /* renamed from: r, reason: collision with root package name */
        private final b f1469r;

        /* renamed from: s, reason: collision with root package name */
        private final r f1470s;

        /* renamed from: t, reason: collision with root package name */
        private final Object f1471t;

        public a(q1 q1Var, b bVar, r rVar, Object obj) {
            this.f1468q = q1Var;
            this.f1469r = bVar;
            this.f1470s = rVar;
            this.f1471t = obj;
        }

        @Override // c4.p1
        public boolean w() {
            return false;
        }

        @Override // c4.p1
        public void x(Throwable th) {
            this.f1468q.S(this.f1469r, this.f1470s, this.f1471t);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static final class b implements g1 {

        /* renamed from: n, reason: collision with root package name */
        private static final /* synthetic */ AtomicIntegerFieldUpdater f1472n = AtomicIntegerFieldUpdater.newUpdater(b.class, "_isCompleting$volatile");

        /* renamed from: o, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f1473o = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_rootCause$volatile");

        /* renamed from: p, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f1474p = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_exceptionsHolder$volatile");
        private volatile /* synthetic */ Object _exceptionsHolder$volatile;
        private volatile /* synthetic */ int _isCompleting$volatile;
        private volatile /* synthetic */ Object _rootCause$volatile;

        /* renamed from: m, reason: collision with root package name */
        private final u1 f1475m;

        public b(u1 u1Var, boolean z4, Throwable th) {
            this.f1475m = u1Var;
            this._isCompleting$volatile = z4 ? 1 : 0;
            this._rootCause$volatile = th;
        }

        private final ArrayList c() {
            return new ArrayList(4);
        }

        private final Object e() {
            return f1474p.get(this);
        }

        private final void o(Object obj) {
            f1474p.set(this, obj);
        }

        public final void a(Throwable th) {
            Throwable thF = f();
            if (thF == null) {
                p(th);
                return;
            }
            if (th == thF) {
                return;
            }
            Object objE = e();
            if (objE == null) {
                o(th);
                return;
            }
            if (objE instanceof Throwable) {
                if (th == objE) {
                    return;
                }
                ArrayList arrayListC = c();
                arrayListC.add(objE);
                arrayListC.add(th);
                o(arrayListC);
                return;
            }
            if (objE instanceof ArrayList) {
                ((ArrayList) objE).add(th);
                return;
            }
            throw new IllegalStateException(("State is " + objE).toString());
        }

        @Override // c4.g1
        public boolean b() {
            return f() == null;
        }

        @Override // c4.g1
        public u1 d() {
            return this.f1475m;
        }

        public final Throwable f() {
            return (Throwable) f1473o.get(this);
        }

        public final boolean j() {
            return f() != null;
        }

        public final boolean k() {
            return f1472n.get(this) != 0;
        }

        public final boolean l() {
            return e() == r1.f1486e;
        }

        public final List m(Throwable th) {
            ArrayList arrayListC;
            Object objE = e();
            if (objE == null) {
                arrayListC = c();
            } else if (objE instanceof Throwable) {
                ArrayList arrayListC2 = c();
                arrayListC2.add(objE);
                arrayListC = arrayListC2;
            } else {
                if (!(objE instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + objE).toString());
                }
                arrayListC = (ArrayList) objE;
            }
            Throwable thF = f();
            if (thF != null) {
                arrayListC.add(0, thF);
            }
            if (th != null && !v3.n.a(th, thF)) {
                arrayListC.add(th);
            }
            o(r1.f1486e);
            return arrayListC;
        }

        public final void n(boolean z4) {
            f1472n.set(this, z4 ? 1 : 0);
        }

        public final void p(Throwable th) {
            f1473o.set(this, th);
        }

        public String toString() {
            return "Finishing[cancelling=" + j() + ", completing=" + k() + ", rootCause=" + f() + ", exceptions=" + e() + ", list=" + d() + ']';
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class c extends o3.k implements u3.p {

        /* renamed from: o, reason: collision with root package name */
        Object f1476o;

        /* renamed from: p, reason: collision with root package name */
        Object f1477p;

        /* renamed from: q, reason: collision with root package name */
        int f1478q;

        /* renamed from: r, reason: collision with root package name */
        private /* synthetic */ Object f1479r;

        c(m3.d dVar) {
            super(2, dVar);
        }

        @Override // o3.a
        public final m3.d o(Object obj, m3.d dVar) {
            c cVar = q1.this.new c(dVar);
            cVar.f1479r = obj;
            return cVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0045, code lost:
        
            if (r6.b(r1, r5) == r0) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x007e, code lost:
        
            if (r4.b(r6, r5) == r0) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0080, code lost:
        
            return r0;
         */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x006b -> B:27:0x0081). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007e -> B:27:0x0081). Please report as a decompilation issue!!! */
        @Override // o3.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object r(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = n3.b.e()
                int r1 = r5.f1478q
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2a
                if (r1 == r3) goto L26
                if (r1 != r2) goto L1e
                java.lang.Object r1 = r5.f1477p
                h4.o r1 = (h4.o) r1
                java.lang.Object r3 = r5.f1476o
                h4.n r3 = (h4.n) r3
                java.lang.Object r4 = r5.f1479r
                a4.f r4 = (a4.f) r4
                i3.q.b(r6)
                goto L81
            L1e:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L26:
                i3.q.b(r6)
                goto L86
            L2a:
                i3.q.b(r6)
                java.lang.Object r6 = r5.f1479r
                a4.f r6 = (a4.f) r6
                c4.q1 r1 = c4.q1.this
                java.lang.Object r1 = r1.c0()
                boolean r4 = r1 instanceof c4.r
                if (r4 == 0) goto L48
                c4.r r1 = (c4.r) r1
                c4.s r1 = r1.f1481q
                r5.f1478q = r3
                java.lang.Object r6 = r6.b(r1, r5)
                if (r6 != r0) goto L86
                goto L80
            L48:
                boolean r3 = r1 instanceof c4.g1
                if (r3 == 0) goto L86
                c4.g1 r1 = (c4.g1) r1
                c4.u1 r1 = r1.d()
                if (r1 == 0) goto L86
                java.lang.Object r3 = r1.l()
                java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode"
                v3.n.c(r3, r4)
                h4.o r3 = (h4.o) r3
                r4 = r3
                r3 = r1
                r1 = r4
                r4 = r6
            L63:
                boolean r6 = v3.n.a(r1, r3)
                if (r6 != 0) goto L86
                boolean r6 = r1 instanceof c4.r
                if (r6 == 0) goto L81
                r6 = r1
                c4.r r6 = (c4.r) r6
                c4.s r6 = r6.f1481q
                r5.f1479r = r4
                r5.f1476o = r3
                r5.f1477p = r1
                r5.f1478q = r2
                java.lang.Object r6 = r4.b(r6, r5)
                if (r6 != r0) goto L81
            L80:
                return r0
            L81:
                h4.o r1 = r1.m()
                goto L63
            L86:
                i3.x r6 = i3.x.f2830a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: c4.q1.c.r(java.lang.Object):java.lang.Object");
        }

        @Override // u3.p
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public final Object f(a4.f fVar, m3.d dVar) {
            return ((c) o(fVar, dVar)).r(i3.x.f2830a);
        }
    }

    public q1(boolean z4) {
        this._state$volatile = z4 ? r1.f1488g : r1.f1487f;
    }

    private final int B0(Object obj) {
        if (obj instanceof v0) {
            if (((v0) obj).b()) {
                return 0;
            }
            if (!androidx.concurrent.futures.b.a(f1466m, this, obj, r1.f1488g)) {
                return -1;
            }
            w0();
            return 1;
        }
        if (!(obj instanceof f1)) {
            return 0;
        }
        if (!androidx.concurrent.futures.b.a(f1466m, this, obj, ((f1) obj).d())) {
            return -1;
        }
        w0();
        return 1;
    }

    private final String C0(Object obj) {
        if (!(obj instanceof b)) {
            return obj instanceof g1 ? ((g1) obj).b() ? "Active" : "New" : obj instanceof v ? "Cancelled" : "Completed";
        }
        b bVar = (b) obj;
        return bVar.j() ? "Cancelling" : bVar.k() ? "Completing" : "Active";
    }

    private final void E(Throwable th, List list) {
        if (list.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Throwable th2 = (Throwable) it.next();
            if (th2 != th && th2 != th && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                i3.c.a(th, th2);
            }
        }
    }

    public static /* synthetic */ CancellationException E0(q1 q1Var, Throwable th, String str, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i5 & 1) != 0) {
            str = null;
        }
        return q1Var.D0(th, str);
    }

    private final boolean G0(g1 g1Var, Object obj) throws Throwable {
        if (!androidx.concurrent.futures.b.a(f1466m, this, g1Var, r1.g(obj))) {
            return false;
        }
        u0(null);
        v0(obj);
        R(g1Var, obj);
        return true;
    }

    private final boolean H0(g1 g1Var, Throwable th) throws Throwable {
        u1 u1VarZ = Z(g1Var);
        if (u1VarZ == null) {
            return false;
        }
        if (!androidx.concurrent.futures.b.a(f1466m, this, g1Var, new b(u1VarZ, false, th))) {
            return false;
        }
        s0(u1VarZ, th);
        return true;
    }

    private final Object I0(Object obj, Object obj2) {
        return !(obj instanceof g1) ? r1.f1482a : ((!(obj instanceof v0) && !(obj instanceof p1)) || (obj instanceof r) || (obj2 instanceof v)) ? J0((g1) obj, obj2) : G0((g1) obj, obj2) ? obj2 : r1.f1484c;
    }

    private final Object J0(g1 g1Var, Object obj) throws Throwable {
        u1 u1VarZ = Z(g1Var);
        if (u1VarZ == null) {
            return r1.f1484c;
        }
        b bVar = g1Var instanceof b ? (b) g1Var : null;
        if (bVar == null) {
            bVar = new b(u1VarZ, false, null);
        }
        v3.z zVar = new v3.z();
        synchronized (bVar) {
            if (bVar.k()) {
                return r1.f1482a;
            }
            bVar.n(true);
            if (bVar != g1Var && !androidx.concurrent.futures.b.a(f1466m, this, g1Var, bVar)) {
                return r1.f1484c;
            }
            boolean zJ = bVar.j();
            v vVar = obj instanceof v ? (v) obj : null;
            if (vVar != null) {
                bVar.a(vVar.f1500a);
            }
            Throwable thF = zJ ? null : bVar.f();
            zVar.f5627m = thF;
            i3.x xVar = i3.x.f2830a;
            if (thF != null) {
                s0(u1VarZ, thF);
            }
            r rVarR0 = r0(u1VarZ);
            if (rVarR0 != null && K0(bVar, rVarR0, obj)) {
                return r1.f1483b;
            }
            u1VarZ.h(2);
            r rVarR02 = r0(u1VarZ);
            return (rVarR02 == null || !K0(bVar, rVarR02, obj)) ? U(bVar, obj) : r1.f1483b;
        }
    }

    private final boolean K0(b bVar, r rVar, Object obj) {
        while (n1.i(rVar.f1481q, false, new a(this, bVar, rVar, obj)) == w1.f1506m) {
            rVar = r0(rVar);
            if (rVar == null) {
                return false;
            }
        }
        return true;
    }

    private final Object N(Object obj) {
        Object objI0;
        do {
            Object objC0 = c0();
            if (!(objC0 instanceof g1) || ((objC0 instanceof b) && ((b) objC0).k())) {
                return r1.f1482a;
            }
            objI0 = I0(objC0, new v(T(obj), false, 2, null));
        } while (objI0 == r1.f1484c);
        return objI0;
    }

    private final boolean O(Throwable th) {
        if (l0()) {
            return true;
        }
        boolean z4 = th instanceof CancellationException;
        q qVarB0 = b0();
        return (qVarB0 == null || qVarB0 == w1.f1506m) ? z4 : qVarB0.c(th) || z4;
    }

    private final void R(g1 g1Var, Object obj) throws Throwable {
        q qVarB0 = b0();
        if (qVarB0 != null) {
            qVarB0.a();
            A0(w1.f1506m);
        }
        v vVar = obj instanceof v ? (v) obj : null;
        Throwable th = vVar != null ? vVar.f1500a : null;
        if (!(g1Var instanceof p1)) {
            u1 u1VarD = g1Var.d();
            if (u1VarD != null) {
                t0(u1VarD, th);
                return;
            }
            return;
        }
        try {
            ((p1) g1Var).x(th);
        } catch (Throwable th2) {
            g0(new w("Exception in completion handler " + g1Var + " for " + this, th2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S(b bVar, r rVar, Object obj) {
        r rVarR0 = r0(rVar);
        if (rVarR0 == null || !K0(bVar, rVarR0, obj)) {
            bVar.d().h(2);
            r rVarR02 = r0(rVar);
            if (rVarR02 == null || !K0(bVar, rVarR02, obj)) {
                H(U(bVar, obj));
            }
        }
    }

    private final Throwable T(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new l1(P(), null, this) : th;
        }
        v3.n.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((y1) obj).q();
    }

    private final Object U(b bVar, Object obj) throws Throwable {
        boolean zJ;
        Throwable thW;
        v vVar = obj instanceof v ? (v) obj : null;
        Throwable th = vVar != null ? vVar.f1500a : null;
        synchronized (bVar) {
            zJ = bVar.j();
            List listM = bVar.m(th);
            thW = W(bVar, listM);
            if (thW != null) {
                E(thW, listM);
            }
        }
        if (thW != null && thW != th) {
            obj = new v(thW, false, 2, null);
        }
        if (thW != null && (O(thW) || f0(thW))) {
            v3.n.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            ((v) obj).c();
        }
        if (!zJ) {
            u0(thW);
        }
        v0(obj);
        androidx.concurrent.futures.b.a(f1466m, this, bVar, r1.g(obj));
        R(bVar, obj);
        return obj;
    }

    private final Throwable V(Object obj) {
        v vVar = obj instanceof v ? (v) obj : null;
        if (vVar != null) {
            return vVar.f1500a;
        }
        return null;
    }

    private final Throwable W(b bVar, List list) {
        Object next;
        Object obj = null;
        if (list.isEmpty()) {
            if (bVar.j()) {
                return new l1(P(), null, this);
            }
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!(((Throwable) next) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) list.get(0);
        if (th2 instanceof f2) {
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                Throwable th3 = (Throwable) next2;
                if (th3 != th2 && (th3 instanceof f2)) {
                    obj = next2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    private final u1 Z(g1 g1Var) {
        u1 u1VarD = g1Var.d();
        if (u1VarD != null) {
            return u1VarD;
        }
        if (g1Var instanceof v0) {
            return new u1();
        }
        if (g1Var instanceof p1) {
            y0((p1) g1Var);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + g1Var).toString());
    }

    private final boolean m0() {
        Object objC0;
        do {
            objC0 = c0();
            if (!(objC0 instanceof g1)) {
                return false;
            }
        } while (B0(objC0) < 0);
        return true;
    }

    private final Object n0(m3.d dVar) {
        l lVar = new l(n3.b.c(dVar), 1);
        lVar.B();
        n.a(lVar, o1.j(this, false, new z1(lVar), 1, null));
        Object objT = lVar.t();
        if (objT == n3.b.e()) {
            o3.h.c(dVar);
        }
        return objT == n3.b.e() ? objT : i3.x.f2830a;
    }

    private final Object o0(Object obj) throws Throwable {
        Throwable thT = null;
        while (true) {
            Object objC0 = c0();
            if (objC0 instanceof b) {
                synchronized (objC0) {
                    if (((b) objC0).l()) {
                        return r1.f1485d;
                    }
                    boolean zJ = ((b) objC0).j();
                    if (obj != null || !zJ) {
                        if (thT == null) {
                            thT = T(obj);
                        }
                        ((b) objC0).a(thT);
                    }
                    Throwable thF = zJ ? null : ((b) objC0).f();
                    if (thF != null) {
                        s0(((b) objC0).d(), thF);
                    }
                    return r1.f1482a;
                }
            }
            if (!(objC0 instanceof g1)) {
                return r1.f1485d;
            }
            if (thT == null) {
                thT = T(obj);
            }
            g1 g1Var = (g1) objC0;
            if (!g1Var.b()) {
                Object objI0 = I0(objC0, new v(thT, false, 2, null));
                if (objI0 == r1.f1482a) {
                    throw new IllegalStateException(("Cannot happen in " + objC0).toString());
                }
                if (objI0 != r1.f1484c) {
                    return objI0;
                }
            } else if (H0(g1Var, thT)) {
                return r1.f1482a;
            }
        }
    }

    private final r r0(h4.o oVar) {
        while (oVar.r()) {
            oVar = oVar.n();
        }
        while (true) {
            oVar = oVar.m();
            if (!oVar.r()) {
                if (oVar instanceof r) {
                    return (r) oVar;
                }
                if (oVar instanceof u1) {
                    return null;
                }
            }
        }
    }

    private final void s0(u1 u1Var, Throwable th) throws Throwable {
        u0(th);
        u1Var.h(4);
        Object objL = u1Var.l();
        v3.n.c(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        w wVar = null;
        for (h4.o oVarM = (h4.o) objL; !v3.n.a(oVarM, u1Var); oVarM = oVarM.m()) {
            if ((oVarM instanceof p1) && ((p1) oVarM).w()) {
                try {
                    ((p1) oVarM).x(th);
                } catch (Throwable th2) {
                    if (wVar != null) {
                        i3.c.a(wVar, th2);
                    } else {
                        wVar = new w("Exception in completion handler " + oVarM + " for " + this, th2);
                        i3.x xVar = i3.x.f2830a;
                    }
                }
            }
        }
        if (wVar != null) {
            g0(wVar);
        }
        O(th);
    }

    private final void t0(u1 u1Var, Throwable th) throws Throwable {
        u1Var.h(1);
        Object objL = u1Var.l();
        v3.n.c(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        w wVar = null;
        for (h4.o oVarM = (h4.o) objL; !v3.n.a(oVarM, u1Var); oVarM = oVarM.m()) {
            if (oVarM instanceof p1) {
                try {
                    ((p1) oVarM).x(th);
                } catch (Throwable th2) {
                    if (wVar != null) {
                        i3.c.a(wVar, th2);
                    } else {
                        wVar = new w("Exception in completion handler " + oVarM + " for " + this, th2);
                        i3.x xVar = i3.x.f2830a;
                    }
                }
            }
        }
        if (wVar != null) {
            g0(wVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [c4.f1] */
    private final void x0(v0 v0Var) {
        u1 u1Var = new u1();
        if (!v0Var.b()) {
            u1Var = new f1(u1Var);
        }
        androidx.concurrent.futures.b.a(f1466m, this, v0Var, u1Var);
    }

    private final void y0(p1 p1Var) {
        p1Var.g(new u1());
        androidx.concurrent.futures.b.a(f1466m, this, p1Var, p1Var.m());
    }

    public final void A0(q qVar) {
        f1467n.set(this, qVar);
    }

    protected final CancellationException D0(Throwable th, String str) {
        CancellationException l1Var = th instanceof CancellationException ? (CancellationException) th : null;
        if (l1Var == null) {
            if (str == null) {
                str = P();
            }
            l1Var = new l1(str, th, this);
        }
        return l1Var;
    }

    public final String F0() {
        return q0() + '{' + C0(c0()) + '}';
    }

    public final boolean J(Throwable th) {
        return L(th);
    }

    public final boolean L(Object obj) throws Throwable {
        Object objO0 = r1.f1482a;
        if (Y() && (objO0 = N(obj)) == r1.f1483b) {
            return true;
        }
        if (objO0 == r1.f1482a) {
            objO0 = o0(obj);
        }
        if (objO0 == r1.f1482a || objO0 == r1.f1483b) {
            return true;
        }
        if (objO0 == r1.f1485d) {
            return false;
        }
        H(objO0);
        return true;
    }

    public void M(Throwable th) throws Throwable {
        L(th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String P() {
        return "Job was cancelled";
    }

    public boolean Q(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return L(th) && X();
    }

    public boolean X() {
        return true;
    }

    public boolean Y() {
        return false;
    }

    @Override // m3.g.b, m3.g
    public g.b a(g.c cVar) {
        return k1.a.c(this, cVar);
    }

    public k1 a0() {
        q qVarB0 = b0();
        if (qVarB0 != null) {
            return qVarB0.getParent();
        }
        return null;
    }

    @Override // c4.k1
    public boolean b() {
        Object objC0 = c0();
        return (objC0 instanceof g1) && ((g1) objC0).b();
    }

    public final q b0() {
        return (q) f1467n.get(this);
    }

    @Override // c4.k1
    public void c(CancellationException cancellationException) throws Throwable {
        if (cancellationException == null) {
            cancellationException = new l1(P(), null, this);
        }
        M(cancellationException);
    }

    public final Object c0() {
        return f1466m.get(this);
    }

    @Override // c4.k1
    public final boolean e() {
        int iB0;
        do {
            iB0 = B0(c0());
            if (iB0 == 0) {
                return false;
            }
        } while (iB0 != 1);
        return true;
    }

    @Override // c4.k1
    public final t0 f(u3.l lVar) {
        return i0(true, new j1(lVar));
    }

    protected boolean f0(Throwable th) {
        return false;
    }

    @Override // m3.g.b
    public final g.c getKey() {
        return k1.f1445c;
    }

    @Override // m3.g
    public m3.g h(g.c cVar) {
        return k1.a.d(this, cVar);
    }

    protected final void h0(k1 k1Var) {
        if (k1Var == null) {
            A0(w1.f1506m);
            return;
        }
        k1Var.e();
        q qVarS = k1Var.s(this);
        A0(qVarS);
        if (k0()) {
            qVarS.a();
            A0(w1.f1506m);
        }
    }

    public final t0 i0(boolean z4, p1 p1Var) {
        boolean z5;
        boolean zE;
        p1Var.y(this);
        while (true) {
            Object objC0 = c0();
            z5 = true;
            if (!(objC0 instanceof v0)) {
                if (!(objC0 instanceof g1)) {
                    z5 = false;
                    break;
                }
                g1 g1Var = (g1) objC0;
                u1 u1VarD = g1Var.d();
                if (u1VarD == null) {
                    v3.n.c(objC0, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    y0((p1) objC0);
                } else {
                    if (p1Var.w()) {
                        b bVar = g1Var instanceof b ? (b) g1Var : null;
                        Throwable thF = bVar != null ? bVar.f() : null;
                        if (thF != null) {
                            if (z4) {
                                p1Var.x(thF);
                            }
                            return w1.f1506m;
                        }
                        zE = u1VarD.e(p1Var, 5);
                    } else {
                        zE = u1VarD.e(p1Var, 1);
                    }
                    if (zE) {
                        break;
                    }
                }
            } else {
                v0 v0Var = (v0) objC0;
                if (!v0Var.b()) {
                    x0(v0Var);
                } else if (androidx.concurrent.futures.b.a(f1466m, this, objC0, p1Var)) {
                    break;
                }
            }
        }
        if (z5) {
            return p1Var;
        }
        if (z4) {
            Object objC02 = c0();
            v vVar = objC02 instanceof v ? (v) objC02 : null;
            p1Var.x(vVar != null ? vVar.f1500a : null);
        }
        return w1.f1506m;
    }

    @Override // c4.s
    public final void j(y1 y1Var) throws Throwable {
        L(y1Var);
    }

    public final boolean j0() {
        Object objC0 = c0();
        if (objC0 instanceof v) {
            return true;
        }
        return (objC0 instanceof b) && ((b) objC0).j();
    }

    @Override // c4.k1
    public final a4.d k() {
        return a4.g.b(new c(null));
    }

    public final boolean k0() {
        return !(c0() instanceof g1);
    }

    protected boolean l0() {
        return false;
    }

    @Override // c4.k1
    public final Object o(m3.d dVar) {
        if (m0()) {
            Object objN0 = n0(dVar);
            return objN0 == n3.b.e() ? objN0 : i3.x.f2830a;
        }
        n1.g(dVar.d());
        return i3.x.f2830a;
    }

    @Override // c4.k1
    public final t0 p(boolean z4, boolean z5, u3.l lVar) {
        return i0(z5, z4 ? new i1(lVar) : new j1(lVar));
    }

    public final Object p0(Object obj) {
        Object objI0;
        do {
            objI0 = I0(c0(), obj);
            if (objI0 == r1.f1482a) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, V(obj));
            }
        } while (objI0 == r1.f1484c);
        return objI0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    @Override // c4.y1
    public CancellationException q() {
        CancellationException cancellationExceptionF;
        Object objC0 = c0();
        if (objC0 instanceof b) {
            cancellationExceptionF = ((b) objC0).f();
        } else if (objC0 instanceof v) {
            cancellationExceptionF = ((v) objC0).f1500a;
        } else {
            if (objC0 instanceof g1) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objC0).toString());
            }
            cancellationExceptionF = null;
        }
        CancellationException cancellationException = cancellationExceptionF instanceof CancellationException ? cancellationExceptionF : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        return new l1("Parent job is " + C0(objC0), cancellationExceptionF, this);
    }

    public String q0() {
        return k0.a(this);
    }

    @Override // c4.k1
    public final CancellationException r() {
        Object objC0 = c0();
        if (!(objC0 instanceof b)) {
            if (objC0 instanceof g1) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (objC0 instanceof v) {
                return E0(this, ((v) objC0).f1500a, null, 1, null);
            }
            return new l1(k0.a(this) + " has completed normally", null, this);
        }
        Throwable thF = ((b) objC0).f();
        if (thF != null) {
            CancellationException cancellationExceptionD0 = D0(thF, k0.a(this) + " is cancelling");
            if (cancellationExceptionD0 != null) {
                return cancellationExceptionD0;
            }
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    @Override // c4.k1
    public final q s(s sVar) {
        r rVar = new r(sVar);
        rVar.y(this);
        while (true) {
            Object objC0 = c0();
            if (objC0 instanceof v0) {
                v0 v0Var = (v0) objC0;
                if (!v0Var.b()) {
                    x0(v0Var);
                } else if (androidx.concurrent.futures.b.a(f1466m, this, objC0, rVar)) {
                    return rVar;
                }
            } else {
                if (!(objC0 instanceof g1)) {
                    Object objC02 = c0();
                    v vVar = objC02 instanceof v ? (v) objC02 : null;
                    rVar.x(vVar != null ? vVar.f1500a : null);
                    return w1.f1506m;
                }
                u1 u1VarD = ((g1) objC0).d();
                if (u1VarD != null) {
                    if (!u1VarD.e(rVar, 7)) {
                        boolean zE = u1VarD.e(rVar, 3);
                        Object objC03 = c0();
                        if (objC03 instanceof b) {
                            thF = ((b) objC03).f();
                        } else {
                            v vVar2 = objC03 instanceof v ? (v) objC03 : null;
                            if (vVar2 != null) {
                                thF = vVar2.f1500a;
                            }
                        }
                        rVar.x(thF);
                        if (!zE) {
                            return w1.f1506m;
                        }
                    }
                    return rVar;
                }
                v3.n.c(objC0, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                y0((p1) objC0);
            }
        }
    }

    @Override // m3.g
    public m3.g t(m3.g gVar) {
        return k1.a.e(this, gVar);
    }

    public String toString() {
        return F0() + '@' + k0.b(this);
    }

    @Override // m3.g
    public Object z(Object obj, u3.p pVar) {
        return k1.a.b(this, obj, pVar);
    }

    public final void z0(p1 p1Var) {
        Object objC0;
        do {
            objC0 = c0();
            if (!(objC0 instanceof p1)) {
                if (!(objC0 instanceof g1) || ((g1) objC0).d() == null) {
                    return;
                }
                p1Var.s();
                return;
            }
            if (objC0 != p1Var) {
                return;
            }
        } while (!androidx.concurrent.futures.b.a(f1466m, this, objC0, r1.f1488g));
    }

    protected void w0() {
    }

    protected void H(Object obj) {
    }

    public void g0(Throwable th) throws Throwable {
        throw th;
    }

    protected void u0(Throwable th) {
    }

    protected void v0(Object obj) {
    }
}
