package w3;

import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class g extends z implements f, j3.d, i1 {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f3664i = AtomicIntegerFieldUpdater.newUpdater(g.class, "_decisionAndIndex$volatile");

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3665j = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "_state$volatile");

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3666k = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* renamed from: g, reason: collision with root package name */
    public final h3.d f3667g;

    /* renamed from: h, reason: collision with root package name */
    public final h3.i f3668h;

    public g(int i4, h3.d dVar) {
        super(i4);
        this.f3667g = dVar;
        this.f3668h = dVar.j();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = b.f3650a;
    }

    public static Object A(y0 y0Var, Object obj, int i4, o3.f fVar) {
        if (obj instanceof m) {
            return obj;
        }
        if (i4 != 1 && i4 != 2) {
            return obj;
        }
        if (fVar != null || (y0Var instanceof e)) {
            return new l(obj, y0Var instanceof e ? (e) y0Var : null, fVar, (Throwable) null, 16);
        }
        return obj;
    }

    public static void w(y0 y0Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + y0Var + ", already has " + obj).toString());
    }

    @Override // w3.i1
    public final void a(y3.k kVar, int i4) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i5;
        do {
            atomicIntegerFieldUpdater = f3664i;
            i5 = atomicIntegerFieldUpdater.get(this);
            if ((i5 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i5, ((i5 >> 29) << 29) + i4));
        u(kVar);
    }

    @Override // w3.z
    public final void b(CancellationException cancellationException) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        CancellationException cancellationException2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3665j;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof y0) {
                throw new IllegalStateException("Not completed");
            }
            if (obj instanceof m) {
                return;
            }
            if (!(obj instanceof l)) {
                cancellationException2 = cancellationException;
                l lVar = new l(obj, (e) null, (o3.f) null, cancellationException2, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, lVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            l lVar2 = (l) obj;
            if (lVar2.f3687e != null) {
                throw new IllegalStateException("Must be called at most once");
            }
            l lVarA = l.a(lVar2, null, cancellationException, 15);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, lVarA)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    cancellationException2 = cancellationException;
                }
            }
            e eVar = lVar2.f3684b;
            if (eVar != null) {
                i(eVar, cancellationException);
            }
            o3.f fVar = lVar2.f3685c;
            if (fVar != null) {
                k(fVar, cancellationException, lVar2.f3683a);
                return;
            }
            return;
            cancellationException = cancellationException2;
        }
    }

    @Override // w3.z
    public final h3.d c() {
        return this.f3667g;
    }

    @Override // w3.z
    public final Throwable d(Object obj) {
        Throwable thD = super.d(obj);
        if (thD != null) {
            return thD;
        }
        return null;
    }

    @Override // j3.d
    public final j3.d e() {
        h3.d dVar = this.f3667g;
        if (dVar instanceof j3.d) {
            return (j3.d) dVar;
        }
        return null;
    }

    @Override // w3.z
    public final Object f(Object obj) {
        return obj instanceof l ? ((l) obj).f3683a : obj;
    }

    @Override // w3.z
    public final Object h() {
        return f3665j.get(this);
    }

    public final void i(e eVar, Throwable th) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            switch (eVar.f3658a) {
                case 0:
                    ((o3.c) eVar.f3659b).h(th);
                    break;
                default:
                    ((b0) eVar.f3659b).a();
                    break;
            }
        } catch (Throwable th2) {
            u.g(this.f3668h, new d3.d("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    @Override // h3.d
    public final h3.i j() {
        return this.f3668h;
    }

    public final void k(o3.f fVar, Throwable th, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        h3.i iVar = this.f3668h;
        try {
            fVar.f(th, obj, iVar);
        } catch (Throwable th2) {
            u.g(iVar, new d3.d("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(b4.s sVar, Throwable th) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        h3.i iVar = this.f3668h;
        int i4 = f3664i.get(this) & 536870911;
        if (i4 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            sVar.g(i4, iVar);
        } catch (Throwable th2) {
            u.g(iVar, new d3.d("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final boolean m(Throwable th) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3665j;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof y0)) {
                return false;
            }
            h hVar = new h(this, th, (obj instanceof e) || (obj instanceof b4.s));
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, hVar)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            y0 y0Var = (y0) obj;
            if (y0Var instanceof e) {
                i((e) obj, th);
            } else if (y0Var instanceof b4.s) {
                l((b4.s) obj, th);
            }
            if (!v()) {
                o();
            }
            p(this.f3733f);
            return true;
        }
    }

    @Override // h3.d
    public final void n(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Throwable thA = d3.k.a(obj);
        if (thA != null) {
            obj = new m(thA, false);
        }
        y(obj, this.f3733f, null);
    }

    public final void o() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3666k;
        b0 b0Var = (b0) atomicReferenceFieldUpdater.get(this);
        if (b0Var == null) {
            return;
        }
        b0Var.a();
        atomicReferenceFieldUpdater.set(this, x0.f3731d);
    }

    public final void p(int i4) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i5;
        do {
            atomicIntegerFieldUpdater = f3664i;
            i5 = atomicIntegerFieldUpdater.get(this);
            int i6 = i5 >> 29;
            if (i6 != 0) {
                if (i6 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                boolean z4 = i4 == 4;
                h3.d dVar = this.f3667g;
                if (!z4 && (dVar instanceof b4.f)) {
                    boolean z5 = i4 == 1 || i4 == 2;
                    int i7 = this.f3733f;
                    if (z5 == (i7 == 1 || i7 == 2)) {
                        b4.f fVar = (b4.f) dVar;
                        p pVar = fVar.f602g;
                        h3.i iVarJ = fVar.f603h.j();
                        if (pVar.j(iVarJ)) {
                            pVar.i(iVarJ, this);
                            return;
                        }
                        h0 h0VarA = d1.a();
                        if (h0VarA.f3675f >= 4294967296L) {
                            h0VarA.n(this);
                            return;
                        }
                        h0VarA.v(true);
                        try {
                            u.k(this, dVar, true);
                            do {
                            } while (h0VarA.x());
                        } finally {
                            try {
                                return;
                            } finally {
                            }
                        }
                        return;
                    }
                }
                u.k(this, dVar, z4);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i5, 1073741824 + (536870911 & i5)));
    }

    public final Object q() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i4;
        n0 n0Var;
        boolean zV = v();
        do {
            atomicIntegerFieldUpdater = f3664i;
            i4 = atomicIntegerFieldUpdater.get(this);
            int i5 = i4 >> 29;
            if (i5 != 0) {
                if (i5 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (zV) {
                    x();
                }
                Object obj = f3665j.get(this);
                if (obj instanceof m) {
                    throw ((m) obj).f3690a;
                }
                int i6 = this.f3733f;
                if ((i6 != 1 && i6 != 2) || (n0Var = (n0) this.f3668h.c(q.f3700e)) == null || n0Var.b()) {
                    return f(obj);
                }
                CancellationException cancellationExceptionG = n0Var.g();
                b(cancellationExceptionG);
                throw cancellationExceptionG;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i4, 536870912 + (536870911 & i4)));
        if (((b0) f3666k.get(this)) == null) {
            s();
        }
        if (zV) {
            x();
        }
        return i3.a.f1753d;
    }

    public final void r() {
        b0 b0VarS = s();
        if (b0VarS == null || (f3665j.get(this) instanceof y0)) {
            return;
        }
        b0VarS.a();
        f3666k.set(this, x0.f3731d);
    }

    public final b0 s() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        n0 n0Var = (n0) this.f3668h.c(q.f3700e);
        if (n0Var == null) {
            return null;
        }
        b0 b0VarH = u.h(n0Var, true, new i(0, this));
        do {
            atomicReferenceFieldUpdater = f3666k;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, b0VarH)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return b0VarH;
    }

    public final void t(o3.c cVar) {
        u(new e(0, cVar));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CancellableContinuation(");
        sb.append(u.l(this.f3667g));
        sb.append("){");
        Object obj = f3665j.get(this);
        sb.append(obj instanceof y0 ? "Active" : obj instanceof h ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(u.e(this));
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00a0, code lost:
    
        w(r8, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00a3, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u(w3.y0 r8) {
        /*
            r7 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = w3.g.f3665j
            java.lang.Object r2 = r0.get(r7)
            boolean r1 = r2 instanceof w3.b
            if (r1 == 0) goto L19
        La:
            boolean r1 = r0.compareAndSet(r7, r2, r8)
            if (r1 == 0) goto L12
            goto L97
        L12:
            java.lang.Object r1 = r0.get(r7)
            if (r1 == r2) goto La
            goto L0
        L19:
            boolean r1 = r2 instanceof w3.e
            r3 = 0
            if (r1 != 0) goto La0
            boolean r1 = r2 instanceof b4.s
            if (r1 != 0) goto La0
            boolean r1 = r2 instanceof w3.m
            if (r1 == 0) goto L4d
            r0 = r2
            w3.m r0 = (w3.m) r0
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = w3.m.f3689b
            r4 = 0
            r5 = 1
            boolean r1 = r1.compareAndSet(r0, r4, r5)
            if (r1 == 0) goto L49
            boolean r1 = r2 instanceof w3.h
            if (r1 == 0) goto L97
            java.lang.Throwable r0 = r0.f3690a
            boolean r1 = r8 instanceof w3.e
            if (r1 == 0) goto L43
            w3.e r8 = (w3.e) r8
            r7.i(r8, r0)
            return
        L43:
            b4.s r8 = (b4.s) r8
            r7.l(r8, r0)
            return
        L49:
            w(r8, r2)
            throw r3
        L4d:
            boolean r1 = r2 instanceof w3.l
            if (r1 == 0) goto L80
            r1 = r2
            w3.l r1 = (w3.l) r1
            w3.e r4 = r1.f3684b
            if (r4 != 0) goto L7c
            boolean r4 = r8 instanceof b4.s
            if (r4 == 0) goto L5d
            goto L97
        L5d:
            r4 = r8
            w3.e r4 = (w3.e) r4
            java.lang.Throwable r5 = r1.f3687e
            if (r5 == 0) goto L68
            r7.i(r4, r5)
            return
        L68:
            r5 = 29
            w3.l r1 = w3.l.a(r1, r4, r3, r5)
        L6e:
            boolean r3 = r0.compareAndSet(r7, r2, r1)
            if (r3 == 0) goto L75
            goto L97
        L75:
            java.lang.Object r3 = r0.get(r7)
            if (r3 == r2) goto L6e
            goto L0
        L7c:
            w(r8, r2)
            throw r3
        L80:
            boolean r1 = r8 instanceof b4.s
            if (r1 == 0) goto L85
            goto L97
        L85:
            r3 = r8
            w3.e r3 = (w3.e) r3
            w3.l r1 = new w3.l
            r5 = 0
            r6 = 28
            r4 = 0
            r1.<init>(r2, r3, r4, r5, r6)
        L91:
            boolean r3 = r0.compareAndSet(r7, r2, r1)
            if (r3 == 0) goto L98
        L97:
            return
        L98:
            java.lang.Object r3 = r0.get(r7)
            if (r3 == r2) goto L91
            goto L0
        La0:
            w(r8, r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: w3.g.u(w3.y0):void");
    }

    public final boolean v() {
        if (this.f3733f != 2) {
            return false;
        }
        h3.d dVar = this.f3667g;
        p3.g.c(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return b4.f.f601k.get((b4.f) dVar) != null;
    }

    public final void x() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        h3.d dVar = this.f3667g;
        Throwable th = null;
        b4.f fVar = dVar instanceof b4.f ? (b4.f) dVar : null;
        if (fVar != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b4.f.f601k;
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(fVar);
                b4.u uVar = b4.a.f591c;
                if (obj == uVar) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(fVar, uVar, this)) {
                        if (atomicReferenceFieldUpdater.get(fVar) != uVar) {
                            break;
                        }
                    }
                    break loop0;
                } else {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(fVar, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(fVar) != obj) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    th = (Throwable) obj;
                }
            }
            if (th == null) {
                return;
            }
            o();
            m(th);
        }
    }

    public final void y(Object obj, int i4, o3.f fVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3665j;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof y0) {
                Object objA = A((y0) obj2, obj, i4, fVar);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, objA)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                if (!v()) {
                    o();
                }
                p(i4);
                return;
            }
            if (obj2 instanceof h) {
                h hVar = (h) obj2;
                if (h.f3673c.compareAndSet(hVar, 0, 1)) {
                    if (fVar != null) {
                        k(fVar, hVar.f3690a, obj);
                        return;
                    }
                    return;
                }
            }
            throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
        }
    }

    public final void z(p pVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        h3.d dVar = this.f3667g;
        b4.f fVar = dVar instanceof b4.f ? (b4.f) dVar : null;
        y(d3.n.f1059a, (fVar != null ? fVar.f602g : null) == pVar ? 4 : this.f3733f, null);
    }
}
