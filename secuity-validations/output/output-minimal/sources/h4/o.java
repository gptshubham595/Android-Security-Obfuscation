package h4;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class o {

    /* renamed from: m, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f2490m = AtomicReferenceFieldUpdater.newUpdater(o.class, Object.class, "_next$volatile");

    /* renamed from: n, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f2491n = AtomicReferenceFieldUpdater.newUpdater(o.class, Object.class, "_prev$volatile");

    /* renamed from: o, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f2492o = AtomicReferenceFieldUpdater.newUpdater(o.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        if (androidx.concurrent.futures.b.a(h4.o.f2490m, r3, r2, ((h4.x) r4).f2512a) != false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final h4.o i() {
        /*
            r7 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = p()
            java.lang.Object r0 = r0.get(r7)
            h4.o r0 = (h4.o) r0
            r1 = 0
            r2 = r0
        Lc:
            r3 = r1
        Ld:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = o()
            java.lang.Object r4 = r4.get(r2)
            if (r4 != r7) goto L26
            if (r0 != r2) goto L1a
            goto L25
        L1a:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = p()
            boolean r0 = androidx.concurrent.futures.b.a(r1, r7, r0, r2)
            if (r0 != 0) goto L25
            goto L0
        L25:
            return r2
        L26:
            boolean r5 = r7.r()
            if (r5 == 0) goto L2d
            return r1
        L2d:
            boolean r5 = r4 instanceof h4.x
            if (r5 == 0) goto L4f
            if (r3 == 0) goto L44
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = o()
            h4.x r4 = (h4.x) r4
            h4.o r4 = r4.f2512a
            boolean r2 = androidx.concurrent.futures.b.a(r5, r3, r2, r4)
            if (r2 != 0) goto L42
            goto L0
        L42:
            r2 = r3
            goto Lc
        L44:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = p()
            java.lang.Object r2 = r4.get(r2)
            h4.o r2 = (h4.o) r2
            goto Ld
        L4f:
            java.lang.String r3 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode"
            v3.n.c(r4, r3)
            r3 = r4
            h4.o r3 = (h4.o) r3
            r6 = r3
            r3 = r2
            r2 = r6
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: h4.o.i():h4.o");
    }

    private final o j(o oVar) {
        while (oVar.r()) {
            oVar = (o) f2491n.get(oVar);
        }
        return oVar;
    }

    private final void k(o oVar) {
        o oVar2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2491n;
        do {
            oVar2 = (o) atomicReferenceFieldUpdater.get(oVar);
            if (l() != oVar) {
                return;
            }
        } while (!androidx.concurrent.futures.b.a(f2491n, oVar, oVar2, this));
        if (r()) {
            oVar.i();
        }
    }

    private final x u() {
        x xVar = (x) f2492o.get(this);
        if (xVar != null) {
            return xVar;
        }
        x xVar2 = new x(this);
        f2492o.set(this, xVar2);
        return xVar2;
    }

    public final boolean e(o oVar, int i5) {
        o oVarN;
        do {
            oVarN = n();
            if (oVarN instanceof m) {
                return (((m) oVarN).f2487p & i5) == 0 && oVarN.e(oVar, i5);
            }
        } while (!oVarN.f(oVar, this));
        return true;
    }

    public final boolean f(o oVar, o oVar2) {
        f2491n.set(oVar, this);
        f2490m.set(oVar, oVar2);
        if (!androidx.concurrent.futures.b.a(f2490m, this, oVar2, oVar)) {
            return false;
        }
        oVar.k(oVar2);
        return true;
    }

    public final boolean g(o oVar) {
        f2491n.set(oVar, this);
        f2490m.set(oVar, this);
        while (l() == this) {
            if (androidx.concurrent.futures.b.a(f2490m, this, this, oVar)) {
                oVar.k(this);
                return true;
            }
        }
        return false;
    }

    public final void h(int i5) {
        e(new m(i5), i5);
    }

    public final Object l() {
        return f2490m.get(this);
    }

    public final o m() {
        o oVar;
        Object objL = l();
        x xVar = objL instanceof x ? (x) objL : null;
        if (xVar != null && (oVar = xVar.f2512a) != null) {
            return oVar;
        }
        v3.n.c(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (o) objL;
    }

    public final o n() {
        o oVarI = i();
        return oVarI == null ? j((o) f2491n.get(this)) : oVarI;
    }

    public boolean r() {
        return l() instanceof x;
    }

    public boolean s() {
        return t() == null;
    }

    public final o t() {
        Object objL;
        o oVar;
        do {
            objL = l();
            if (objL instanceof x) {
                return ((x) objL).f2512a;
            }
            if (objL == this) {
                return (o) objL;
            }
            v3.n.c(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            oVar = (o) objL;
        } while (!androidx.concurrent.futures.b.a(f2490m, this, objL, oVar.u()));
        oVar.i();
        return null;
    }

    public String toString() {
        return new v3.u(this) { // from class: h4.o.a
            @Override // z3.f
            public Object get() {
                return c4.k0.a(this.f5604n);
            }
        } + '@' + c4.k0.b(this);
    }
}
