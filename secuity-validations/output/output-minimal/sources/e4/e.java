package e4;

import c4.j2;
import h4.a0;
import h4.b0;
import h4.c0;
import h4.p0;
import i3.p;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class e implements g {

    /* renamed from: p, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f1950p = AtomicLongFieldUpdater.newUpdater(e.class, "sendersAndCloseStatus$volatile");

    /* renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f1951q = AtomicLongFieldUpdater.newUpdater(e.class, "receivers$volatile");

    /* renamed from: r, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f1952r = AtomicLongFieldUpdater.newUpdater(e.class, "bufferEnd$volatile");

    /* renamed from: s, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f1953s = AtomicLongFieldUpdater.newUpdater(e.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* renamed from: t, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f1954t = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "sendSegment$volatile");

    /* renamed from: u, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f1955u = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "receiveSegment$volatile");

    /* renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f1956v = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "bufferEndSegment$volatile");

    /* renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f1957w = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_closeCause$volatile");

    /* renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f1958x = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;

    /* renamed from: m, reason: collision with root package name */
    private final int f1959m;

    /* renamed from: n, reason: collision with root package name */
    public final u3.l f1960n;

    /* renamed from: o, reason: collision with root package name */
    private final u3.q f1961o;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private final class a implements i, j2 {

        /* renamed from: m, reason: collision with root package name */
        private Object f1962m = f.f1980p;

        /* renamed from: n, reason: collision with root package name */
        private c4.l f1963n;

        public a() {
        }

        private final Object f(m mVar, int i5, long j5, m3.d dVar) throws Throwable {
            Boolean boolA;
            u3.l lVar;
            m mVarK;
            e eVar = e.this;
            c4.l lVarB = c4.n.b(n3.b.c(dVar));
            try {
                this.f1963n = lVarB;
                try {
                    Object objO0 = eVar.O0(mVar, i5, j5, this);
                    if (objO0 == f.f1977m) {
                        eVar.A0(this, mVar, i5);
                    } else {
                        u3.q qVarW = null;
                        if (objO0 == f.f1979o) {
                            if (j5 < eVar.Z()) {
                                mVar.c();
                            }
                            m mVar2 = (m) e.T().get(eVar);
                            while (true) {
                                if (eVar.h0()) {
                                    h();
                                    break;
                                }
                                long andIncrement = e.U().getAndIncrement(eVar);
                                int i6 = f.f1966b;
                                long j6 = andIncrement / i6;
                                int i7 = (int) (andIncrement % i6);
                                if (mVar2.f2456c != j6) {
                                    mVarK = eVar.K(j6, mVar2);
                                    if (mVarK == null) {
                                    }
                                } else {
                                    mVarK = mVar2;
                                }
                                objO0 = eVar.O0(mVarK, i7, andIncrement, this);
                                if (objO0 == f.f1977m) {
                                    eVar.A0(this, mVarK, i7);
                                    break;
                                }
                                if (objO0 == f.f1979o) {
                                    if (andIncrement < eVar.Z()) {
                                        mVarK.c();
                                    }
                                    mVar2 = mVarK;
                                } else {
                                    if (objO0 == f.f1978n) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    mVarK.c();
                                    this.f1962m = objO0;
                                    this.f1963n = null;
                                    boolA = o3.b.a(true);
                                    lVar = eVar.f1960n;
                                    if (lVar != null) {
                                    }
                                }
                            }
                            lVarB.Q(boolA, qVarW);
                        } else {
                            mVar.c();
                            this.f1962m = objO0;
                            this.f1963n = null;
                            boolA = o3.b.a(true);
                            lVar = eVar.f1960n;
                            if (lVar != null) {
                                qVarW = eVar.w(lVar, objO0);
                            }
                            lVarB.Q(boolA, qVarW);
                        }
                    }
                    Object objT = lVarB.t();
                    if (objT == n3.b.e()) {
                        o3.h.c(dVar);
                    }
                    return objT;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    lVarB.O();
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }

        private final boolean g() throws Throwable {
            this.f1962m = f.z();
            Throwable thP = e.this.P();
            if (thP == null) {
                return false;
            }
            throw c0.a(thP);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void h() {
            c4.l lVar = this.f1963n;
            v3.n.b(lVar);
            this.f1963n = null;
            this.f1962m = f.z();
            Throwable thP = e.this.P();
            if (thP == null) {
                p.a aVar = i3.p.f2818m;
                lVar.v(i3.p.a(Boolean.FALSE));
            } else {
                p.a aVar2 = i3.p.f2818m;
                lVar.v(i3.p.a(i3.q.a(thP)));
            }
        }

        @Override // e4.i
        public Object a(m3.d dVar) throws Throwable {
            m mVarK;
            boolean zG = true;
            if (this.f1962m == f.f1980p || this.f1962m == f.z()) {
                e eVar = e.this;
                m mVar = (m) e.T().get(eVar);
                while (!eVar.h0()) {
                    long andIncrement = e.U().getAndIncrement(eVar);
                    int i5 = f.f1966b;
                    long j5 = andIncrement / i5;
                    int i6 = (int) (andIncrement % i5);
                    if (mVar.f2456c != j5) {
                        mVarK = eVar.K(j5, mVar);
                        if (mVarK == null) {
                            continue;
                        }
                    } else {
                        mVarK = mVar;
                    }
                    Object objO0 = eVar.O0(mVarK, i6, andIncrement, null);
                    if (objO0 == f.f1977m) {
                        throw new IllegalStateException("unreachable");
                    }
                    if (objO0 == f.f1979o) {
                        if (andIncrement < eVar.Z()) {
                            mVarK.c();
                        }
                        mVar = mVarK;
                    } else {
                        if (objO0 == f.f1978n) {
                            return f(mVarK, i6, andIncrement, dVar);
                        }
                        mVarK.c();
                        this.f1962m = objO0;
                    }
                }
                zG = g();
            }
            return o3.b.a(zG);
        }

        @Override // c4.j2
        public void b(a0 a0Var, int i5) {
            c4.l lVar = this.f1963n;
            if (lVar != null) {
                lVar.b(a0Var, i5);
            }
        }

        public final boolean i(Object obj) {
            c4.l lVar = this.f1963n;
            v3.n.b(lVar);
            this.f1963n = null;
            this.f1962m = obj;
            Boolean bool = Boolean.TRUE;
            e eVar = e.this;
            u3.l lVar2 = eVar.f1960n;
            return f.B(lVar, bool, lVar2 != null ? eVar.w(lVar2, obj) : null);
        }

        public final void j() {
            c4.l lVar = this.f1963n;
            v3.n.b(lVar);
            this.f1963n = null;
            this.f1962m = f.z();
            Throwable thP = e.this.P();
            if (thP == null) {
                p.a aVar = i3.p.f2818m;
                lVar.v(i3.p.a(Boolean.FALSE));
            } else {
                p.a aVar2 = i3.p.f2818m;
                lVar.v(i3.p.a(i3.q.a(thP)));
            }
        }

        @Override // e4.i
        public Object next() throws Throwable {
            Object obj = this.f1962m;
            if (obj == f.f1980p) {
                throw new IllegalStateException("`hasNext()` has not been invoked");
            }
            this.f1962m = f.f1980p;
            if (obj != f.z()) {
                return obj;
            }
            throw c0.a(e.this.S());
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* synthetic */ class b extends v3.l implements u3.q {
        b(Object obj) {
            super(3, obj, e.class, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        }

        @Override // u3.q
        public /* bridge */ /* synthetic */ Object e(Object obj, Object obj2, Object obj3) {
            o((Throwable) obj, obj2, (m3.g) obj3);
            return i3.x.f2830a;
        }

        public final void o(Throwable th, Object obj, m3.g gVar) {
            ((e) this.f5604n).s0(th, obj, gVar);
        }
    }

    public e(int i5, u3.l lVar) {
        this.f1959m = i5;
        this.f1960n = lVar;
        if (i5 < 0) {
            throw new IllegalArgumentException(("Invalid channel capacity: " + i5 + ", should be >=0").toString());
        }
        this.bufferEnd$volatile = f.A(i5);
        this.completedExpandBuffersAndPauseFlag$volatile = N();
        m mVar = new m(0L, null, this, 3);
        this.sendSegment$volatile = mVar;
        this.receiveSegment$volatile = mVar;
        if (m0()) {
            mVar = f.f1965a;
            v3.n.c(mVar, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = mVar;
        this.f1961o = lVar != null ? new u3.q() { // from class: e4.b
            @Override // u3.q
            public final Object e(Object obj, Object obj2, Object obj3) {
                e eVar = this.f1945m;
                e.b.a(obj);
                return e.y0(eVar, null, obj2, obj3);
            }
        } : null;
        this._closeCause$volatile = f.f1983s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A0(j2 j2Var, m mVar, int i5) {
        x0();
        j2Var.b(mVar, i5);
    }

    private final void B(m mVar, long j5) {
        Object objB = h4.j.b(null, 1, null);
        loop0: while (mVar != null) {
            for (int i5 = f.f1966b - 1; -1 < i5; i5--) {
                if ((mVar.f2456c * f.f1966b) + i5 < j5) {
                    break loop0;
                }
                while (true) {
                    Object objB2 = mVar.B(i5);
                    if (objB2 != null && objB2 != f.f1969e) {
                        if (!(objB2 instanceof x)) {
                            if (!(objB2 instanceof j2)) {
                                break;
                            }
                            if (mVar.v(i5, objB2, f.z())) {
                                objB = h4.j.c(objB, objB2);
                                mVar.C(i5, true);
                                break;
                            }
                        } else {
                            if (mVar.v(i5, objB2, f.z())) {
                                objB = h4.j.c(objB, ((x) objB2).f1996a);
                                mVar.C(i5, true);
                                break;
                            }
                        }
                    } else {
                        if (mVar.v(i5, objB2, f.z())) {
                            mVar.t();
                            break;
                        }
                    }
                }
            }
            mVar = (m) mVar.h();
        }
        if (objB != null) {
            if (!(objB instanceof ArrayList)) {
                D0((j2) objB);
                return;
            }
            v3.n.c(objB, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
            ArrayList arrayList = (ArrayList) objB;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                D0((j2) arrayList.get(size));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B0(j2 j2Var, m mVar, int i5) {
        j2Var.b(mVar, i5 + f.f1966b);
    }

    private final m C() {
        Object obj = f1956v.get(this);
        m mVar = (m) f1954t.get(this);
        if (mVar.f2456c > ((m) obj).f2456c) {
            obj = mVar;
        }
        m mVar2 = (m) f1955u.get(this);
        if (mVar2.f2456c > ((m) obj).f2456c) {
            obj = mVar2;
        }
        return (m) h4.a.b((h4.b) obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b3, code lost:
    
        r12 = (e4.m) r12.h();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void C0(e4.m r12) {
        /*
            r11 = this;
            u3.l r0 = r11.f1960n
            r1 = 0
            r2 = 1
            java.lang.Object r3 = h4.j.b(r1, r2, r1)
        L8:
            int r4 = e4.f.f1966b
            int r4 = r4 - r2
        Lb:
            r5 = -1
            if (r5 >= r4) goto Lb3
            long r6 = r12.f2456c
            int r8 = e4.f.f1966b
            long r8 = (long) r8
            long r6 = r6 * r8
            long r8 = (long) r4
            long r6 = r6 + r8
        L16:
            java.lang.Object r8 = r12.B(r4)
            h4.d0 r9 = e4.f.f()
            if (r8 == r9) goto Lbb
            h4.d0 r9 = e4.f.f1968d
            if (r8 != r9) goto L48
            long r9 = r11.V()
            int r9 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r9 < 0) goto Lbb
            h4.d0 r9 = e4.f.z()
            boolean r8 = r12.v(r4, r8, r9)
            if (r8 == 0) goto L16
            if (r0 == 0) goto L40
            java.lang.Object r5 = r12.A(r4)
            h4.p0 r1 = h4.w.b(r0, r5, r1)
        L40:
            r12.w(r4)
            r12.t()
            goto Laf
        L48:
            h4.d0 r9 = e4.f.k()
            if (r8 == r9) goto La2
            if (r8 != 0) goto L51
            goto La2
        L51:
            boolean r9 = r8 instanceof c4.j2
            if (r9 != 0) goto L6e
            boolean r9 = r8 instanceof e4.x
            if (r9 == 0) goto L5a
            goto L6e
        L5a:
            h4.d0 r9 = e4.f.p()
            if (r8 == r9) goto Lbb
            h4.d0 r9 = e4.f.q()
            if (r8 != r9) goto L67
            goto Lbb
        L67:
            h4.d0 r9 = e4.f.p()
            if (r8 == r9) goto L16
            goto Laf
        L6e:
            long r9 = r11.V()
            int r9 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r9 < 0) goto Lbb
            boolean r9 = r8 instanceof e4.x
            if (r9 == 0) goto L80
            r9 = r8
            e4.x r9 = (e4.x) r9
            c4.j2 r9 = r9.f1996a
            goto L83
        L80:
            r9 = r8
            c4.j2 r9 = (c4.j2) r9
        L83:
            h4.d0 r10 = e4.f.z()
            boolean r8 = r12.v(r4, r8, r10)
            if (r8 == 0) goto L16
            if (r0 == 0) goto L97
            java.lang.Object r5 = r12.A(r4)
            h4.p0 r1 = h4.w.b(r0, r5, r1)
        L97:
            java.lang.Object r3 = h4.j.c(r3, r9)
            r12.w(r4)
            r12.t()
            goto Laf
        La2:
            h4.d0 r9 = e4.f.z()
            boolean r8 = r12.v(r4, r8, r9)
            if (r8 == 0) goto L16
            r12.t()
        Laf:
            int r4 = r4 + (-1)
            goto Lb
        Lb3:
            h4.b r12 = r12.h()
            e4.m r12 = (e4.m) r12
            if (r12 != 0) goto L8
        Lbb:
            if (r3 == 0) goto Le1
            boolean r12 = r3 instanceof java.util.ArrayList
            if (r12 != 0) goto Lc7
            c4.j2 r3 = (c4.j2) r3
            r11.E0(r3)
            goto Le1
        Lc7:
            java.lang.String r12 = "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>"
            v3.n.c(r3, r12)
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r12 = r3.size()
            int r12 = r12 - r2
        Ld3:
            if (r5 >= r12) goto Le1
            java.lang.Object r0 = r3.get(r12)
            c4.j2 r0 = (c4.j2) r0
            r11.E0(r0)
            int r12 = r12 + (-1)
            goto Ld3
        Le1:
            if (r1 != 0) goto Le4
            return
        Le4:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: e4.e.C0(e4.m):void");
    }

    private final void D0(j2 j2Var) {
        F0(j2Var, true);
    }

    private final void E(long j5) {
        C0(F(j5));
    }

    private final void E0(j2 j2Var) {
        F0(j2Var, false);
    }

    private final m F(long j5) {
        m mVarC = C();
        if (l0()) {
            long jN0 = n0(mVarC);
            if (jN0 != -1) {
                H(jN0);
            }
        }
        B(mVarC, j5);
        return mVarC;
    }

    private final void F0(j2 j2Var, boolean z4) {
        if (j2Var instanceof c4.k) {
            m3.d dVar = (m3.d) j2Var;
            p.a aVar = i3.p.f2818m;
            dVar.v(i3.p.a(i3.q.a(z4 ? S() : W())));
        } else {
            if (j2Var instanceof a) {
                ((a) j2Var).j();
                return;
            }
            throw new IllegalStateException(("Unexpected waiter: " + j2Var).toString());
        }
    }

    private final void G() {
        j0();
    }

    static /* synthetic */ Object G0(e eVar, Object obj, m3.d dVar) {
        m mVar;
        m mVar2 = (m) X().get(eVar);
        while (true) {
            long andIncrement = Y().getAndIncrement(eVar);
            long j5 = andIncrement & 1152921504606846975L;
            boolean zK0 = eVar.k0(andIncrement);
            int i5 = f.f1966b;
            long j6 = j5 / i5;
            int i6 = (int) (j5 % i5);
            if (mVar2.f2456c != j6) {
                m mVarL = eVar.L(j6, mVar2);
                if (mVarL != null) {
                    mVar = mVarL;
                } else if (zK0) {
                    Object objU0 = eVar.u0(obj, dVar);
                    if (objU0 == n3.b.e()) {
                        return objU0;
                    }
                }
            } else {
                mVar = mVar2;
            }
            e eVar2 = eVar;
            Object obj2 = obj;
            int iQ0 = eVar2.Q0(mVar, i6, obj2, j5, null, zK0);
            if (iQ0 == 0) {
                mVar.c();
                break;
            }
            if (iQ0 == 1) {
                break;
            }
            if (iQ0 != 2) {
                if (iQ0 == 3) {
                    Object objH0 = eVar2.H0(mVar, i6, obj2, j5, dVar);
                    if (objH0 == n3.b.e()) {
                        return objH0;
                    }
                } else if (iQ0 != 4) {
                    if (iQ0 == 5) {
                        mVar.c();
                    }
                    eVar = eVar2;
                    mVar2 = mVar;
                    obj = obj2;
                } else {
                    if (j5 < eVar2.V()) {
                        mVar.c();
                    }
                    Object objU02 = eVar2.u0(obj2, dVar);
                    if (objU02 == n3.b.e()) {
                        return objU02;
                    }
                }
            } else if (zK0) {
                mVar.t();
                Object objU03 = eVar2.u0(obj2, dVar);
                if (objU03 == n3.b.e()) {
                    return objU03;
                }
            }
        }
        return i3.x.f2830a;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00fd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object H0(e4.m r17, int r18, java.lang.Object r19, long r20, m3.d r22) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e4.e.H0(e4.m, int, java.lang.Object, long, m3.d):java.lang.Object");
    }

    private final void I() {
        if (m0()) {
            return;
        }
        m mVar = (m) f1956v.get(this);
        while (true) {
            long andIncrement = f1952r.getAndIncrement(this);
            int i5 = f.f1966b;
            long j5 = andIncrement / i5;
            if (Z() <= andIncrement) {
                if (mVar.f2456c < j5 && mVar.f() != null) {
                    r0(j5, mVar);
                }
                d0(this, 0L, 1, null);
                return;
            }
            if (mVar.f2456c != j5) {
                m mVarJ = J(j5, mVar, andIncrement);
                if (mVarJ == null) {
                    continue;
                } else {
                    mVar = mVarJ;
                }
            }
            if (M0(mVar, (int) (andIncrement % i5), andIncrement)) {
                d0(this, 0L, 1, null);
                return;
            }
            d0(this, 0L, 1, null);
        }
    }

    private final boolean I0(long j5) {
        if (k0(j5)) {
            return false;
        }
        return !z(j5 & 1152921504606846975L);
    }

    private final m J(long j5, m mVar, long j6) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1956v;
        u3.p pVar = (u3.p) f.y();
        loop0: while (true) {
            objC = h4.a.c(mVar, j5, pVar);
            if (!b0.c(objC)) {
                a0 a0VarB = b0.b(objC);
                while (true) {
                    a0 a0Var = (a0) atomicReferenceFieldUpdater.get(this);
                    if (a0Var.f2456c >= a0VarB.f2456c) {
                        break loop0;
                    }
                    if (!a0VarB.u()) {
                        break;
                    }
                    if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, a0Var, a0VarB)) {
                        if (a0Var.p()) {
                            a0Var.n();
                        }
                    } else if (a0VarB.p()) {
                        a0VarB.n();
                    }
                }
            } else {
                break;
            }
        }
        if (b0.c(objC)) {
            G();
            r0(j5, mVar);
            d0(this, 0L, 1, null);
            return null;
        }
        m mVar2 = (m) b0.b(objC);
        if (mVar2.f2456c <= j5) {
            return mVar2;
        }
        long j7 = mVar2.f2456c;
        int i5 = f.f1966b;
        if (f1952r.compareAndSet(this, j6 + 1, j7 * i5)) {
            c0((mVar2.f2456c * i5) - j6);
        } else {
            d0(this, 0L, 1, null);
        }
        return null;
    }

    private final boolean J0(Object obj, Object obj2) {
        if (obj instanceof a) {
            v3.n.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            return ((a) obj).i(obj2);
        }
        if (obj instanceof c4.k) {
            v3.n.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            c4.k kVar = (c4.k) obj;
            u3.l lVar = this.f1960n;
            return f.B(kVar, obj2, (u3.q) (lVar != null ? x(lVar) : null));
        }
        throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final m K(long j5, m mVar) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1955u;
        u3.p pVar = (u3.p) f.y();
        loop0: while (true) {
            objC = h4.a.c(mVar, j5, pVar);
            if (!b0.c(objC)) {
                a0 a0VarB = b0.b(objC);
                while (true) {
                    a0 a0Var = (a0) atomicReferenceFieldUpdater.get(this);
                    if (a0Var.f2456c >= a0VarB.f2456c) {
                        break loop0;
                    }
                    if (!a0VarB.u()) {
                        break;
                    }
                    if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, a0Var, a0VarB)) {
                        if (a0Var.p()) {
                            a0Var.n();
                        }
                    } else if (a0VarB.p()) {
                        a0VarB.n();
                    }
                }
            } else {
                break;
            }
        }
        if (b0.c(objC)) {
            G();
            if (mVar.f2456c * f.f1966b < Z()) {
                mVar.c();
            }
            return null;
        }
        m mVar2 = (m) b0.b(objC);
        if (!m0() && j5 <= N() / f.f1966b) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f1956v;
            while (true) {
                a0 a0Var2 = (a0) atomicReferenceFieldUpdater2.get(this);
                if (a0Var2.f2456c >= mVar2.f2456c || !mVar2.u()) {
                    break;
                }
                if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater2, this, a0Var2, mVar2)) {
                    if (a0Var2.p()) {
                        a0Var2.n();
                    }
                } else if (mVar2.p()) {
                    mVar2.n();
                }
            }
        }
        long j6 = mVar2.f2456c;
        if (j6 <= j5) {
            return mVar2;
        }
        int i5 = f.f1966b;
        S0(j6 * i5);
        if (mVar2.f2456c * i5 < Z()) {
            mVar2.c();
        }
        return null;
    }

    private final boolean K0(Object obj, m mVar, int i5) {
        if (obj instanceof c4.k) {
            v3.n.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return f.C((c4.k) obj, i3.x.f2830a, null, 2, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final m L(long j5, m mVar) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1954t;
        u3.p pVar = (u3.p) f.y();
        loop0: while (true) {
            objC = h4.a.c(mVar, j5, pVar);
            if (!b0.c(objC)) {
                a0 a0VarB = b0.b(objC);
                while (true) {
                    a0 a0Var = (a0) atomicReferenceFieldUpdater.get(this);
                    if (a0Var.f2456c >= a0VarB.f2456c) {
                        break loop0;
                    }
                    if (!a0VarB.u()) {
                        break;
                    }
                    if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, a0Var, a0VarB)) {
                        if (a0Var.p()) {
                            a0Var.n();
                        }
                    } else if (a0VarB.p()) {
                        a0VarB.n();
                    }
                }
            } else {
                break;
            }
        }
        if (b0.c(objC)) {
            G();
            if (mVar.f2456c * f.f1966b < V()) {
                mVar.c();
            }
            return null;
        }
        m mVar2 = (m) b0.b(objC);
        long j6 = mVar2.f2456c;
        if (j6 <= j5) {
            return mVar2;
        }
        int i5 = f.f1966b;
        T0(j6 * i5);
        if (mVar2.f2456c * i5 < V()) {
            mVar2.c();
        }
        return null;
    }

    private final boolean M0(m mVar, int i5, long j5) {
        Object objB = mVar.B(i5);
        if (!(objB instanceof j2) || j5 < f1951q.get(this) || !mVar.v(i5, objB, f.f1971g)) {
            return N0(mVar, i5, j5);
        }
        if (K0(objB, mVar, i5)) {
            mVar.F(i5, f.f1968d);
            return true;
        }
        mVar.F(i5, f.f1974j);
        mVar.C(i5, false);
        return false;
    }

    private final long N() {
        return f1952r.get(this);
    }

    private final boolean N0(m mVar, int i5, long j5) {
        while (true) {
            Object objB = mVar.B(i5);
            if (objB instanceof j2) {
                if (j5 < f1951q.get(this)) {
                    if (mVar.v(i5, objB, new x((j2) objB))) {
                        return true;
                    }
                } else if (mVar.v(i5, objB, f.f1971g)) {
                    if (K0(objB, mVar, i5)) {
                        mVar.F(i5, f.f1968d);
                        return true;
                    }
                    mVar.F(i5, f.f1974j);
                    mVar.C(i5, false);
                    return false;
                }
            } else {
                if (objB == f.f1974j) {
                    return false;
                }
                if (objB == null) {
                    if (mVar.v(i5, objB, f.f1969e)) {
                        return true;
                    }
                } else {
                    if (objB == f.f1968d || objB == f.f1972h || objB == f.f1973i || objB == f.f1975k || objB == f.z()) {
                        return true;
                    }
                    if (objB != f.f1970f) {
                        throw new IllegalStateException(("Unexpected cell state: " + objB).toString());
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object O0(m mVar, int i5, long j5, Object obj) {
        Object objB = mVar.B(i5);
        if (objB == null) {
            if (j5 >= (f1950p.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return f.f1978n;
                }
                if (mVar.v(i5, objB, obj)) {
                    I();
                    return f.f1977m;
                }
            }
        } else if (objB == f.f1968d && mVar.v(i5, objB, f.f1973i)) {
            I();
            return mVar.D(i5);
        }
        return P0(mVar, i5, j5, obj);
    }

    private final Object P0(m mVar, int i5, long j5, Object obj) {
        while (true) {
            Object objB = mVar.B(i5);
            if (objB == null || objB == f.f1969e) {
                if (j5 < (f1950p.get(this) & 1152921504606846975L)) {
                    if (mVar.v(i5, objB, f.f1972h)) {
                        I();
                        return f.f1979o;
                    }
                } else {
                    if (obj == null) {
                        return f.f1978n;
                    }
                    if (mVar.v(i5, objB, obj)) {
                        I();
                        return f.f1977m;
                    }
                }
            } else {
                if (objB != f.f1968d) {
                    if (objB != f.f1974j && objB != f.f1972h) {
                        if (objB == f.z()) {
                            I();
                            return f.f1979o;
                        }
                        if (objB != f.f1971g && mVar.v(i5, objB, f.f1970f)) {
                            boolean z4 = objB instanceof x;
                            if (z4) {
                                objB = ((x) objB).f1996a;
                            }
                            if (K0(objB, mVar, i5)) {
                                mVar.F(i5, f.f1973i);
                                I();
                                return mVar.D(i5);
                            }
                            mVar.F(i5, f.f1974j);
                            mVar.C(i5, false);
                            if (z4) {
                                I();
                            }
                            return f.f1979o;
                        }
                    }
                    return f.f1979o;
                }
                if (mVar.v(i5, objB, f.f1973i)) {
                    I();
                    return mVar.D(i5);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int Q0(m mVar, int i5, Object obj, long j5, Object obj2, boolean z4) {
        mVar.G(i5, obj);
        if (z4) {
            return R0(mVar, i5, obj, j5, obj2, z4);
        }
        Object objB = mVar.B(i5);
        if (objB == null) {
            if (z(j5)) {
                if (mVar.v(i5, null, f.f1968d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (mVar.v(i5, null, obj2)) {
                    return 2;
                }
            }
        } else if (objB instanceof j2) {
            mVar.w(i5);
            if (J0(objB, obj)) {
                mVar.F(i5, f.f1973i);
                w0();
                return 0;
            }
            if (mVar.x(i5, f.f1975k) == f.f1975k) {
                return 5;
            }
            mVar.C(i5, true);
            return 5;
        }
        return R0(mVar, i5, obj, j5, obj2, z4);
    }

    private final int R0(m mVar, int i5, Object obj, long j5, Object obj2, boolean z4) {
        while (true) {
            Object objB = mVar.B(i5);
            if (objB == null) {
                if (!z(j5) || z4) {
                    if (z4) {
                        if (mVar.v(i5, null, f.f1974j)) {
                            mVar.C(i5, false);
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (mVar.v(i5, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (mVar.v(i5, null, f.f1968d)) {
                    return 1;
                }
            } else {
                if (objB != f.f1969e) {
                    if (objB == f.f1975k) {
                        mVar.w(i5);
                        return 5;
                    }
                    if (objB == f.f1972h) {
                        mVar.w(i5);
                        return 5;
                    }
                    if (objB == f.z()) {
                        mVar.w(i5);
                        G();
                        return 4;
                    }
                    mVar.w(i5);
                    if (objB instanceof x) {
                        objB = ((x) objB).f1996a;
                    }
                    if (J0(objB, obj)) {
                        mVar.F(i5, f.f1973i);
                        w0();
                        return 0;
                    }
                    if (mVar.x(i5, f.f1975k) != f.f1975k) {
                        mVar.C(i5, true);
                    }
                    return 5;
                }
                if (mVar.v(i5, objB, f.f1968d)) {
                    return 1;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Throwable S() {
        Throwable thP = P();
        return thP == null ? new p("Channel was closed") : thP;
    }

    private final void S0(long j5) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f1951q;
        while (true) {
            long j6 = atomicLongFieldUpdater.get(this);
            if (j6 >= j5) {
                return;
            }
            long j7 = j5;
            if (f1951q.compareAndSet(this, j6, j7)) {
                return;
            } else {
                j5 = j7;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater T() {
        return f1955u;
    }

    private final void T0(long j5) {
        long j6;
        long j7;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f1950p;
        do {
            j6 = atomicLongFieldUpdater.get(this);
            j7 = 1152921504606846975L & j6;
            if (j7 >= j5) {
                return;
            }
        } while (!f1950p.compareAndSet(this, j6, f.w(j7, (int) (j6 >> 60))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicLongFieldUpdater U() {
        return f1951q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater X() {
        return f1954t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicLongFieldUpdater Y() {
        return f1950p;
    }

    private final void c0(long j5) {
        if ((f1953s.addAndGet(this, j5) & 4611686018427387904L) != 0) {
            while ((f1953s.get(this) & 4611686018427387904L) != 0) {
            }
        }
    }

    static /* synthetic */ void d0(e eVar, long j5, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
        }
        if ((i5 & 1) != 0) {
            j5 = 1;
        }
        eVar.c0(j5);
    }

    private final void e0() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1958x;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
        } while (!androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, obj, obj == null ? f.f1981q : f.f1982r));
        if (obj == null) {
            return;
        }
        ((u3.l) obj).i(P());
    }

    private final boolean f0(m mVar, int i5, long j5) {
        Object objB;
        do {
            objB = mVar.B(i5);
            if (objB != null && objB != f.f1969e) {
                if (objB == f.f1968d) {
                    return true;
                }
                if (objB == f.f1974j || objB == f.z() || objB == f.f1973i || objB == f.f1972h) {
                    return false;
                }
                if (objB == f.f1971g) {
                    return true;
                }
                return objB != f.f1970f && j5 == V();
            }
        } while (!mVar.v(i5, objB, f.f1972h));
        I();
        return false;
    }

    private final boolean g0(long j5, boolean z4) {
        int i5 = (int) (j5 >> 60);
        if (i5 == 0 || i5 == 1) {
            return false;
        }
        if (i5 == 2) {
            F(j5 & 1152921504606846975L);
            return (z4 && b0()) ? false : true;
        }
        if (i5 == 3) {
            E(j5 & 1152921504606846975L);
            return true;
        }
        throw new IllegalStateException(("unexpected close status: " + i5).toString());
    }

    private final boolean i0(long j5) {
        return g0(j5, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean k0(long j5) {
        return g0(j5, false);
    }

    private final boolean m0() {
        long jN = N();
        return jN == 0 || jN == Long.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003c, code lost:
    
        r8 = (e4.m) r8.h();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final long n0(e4.m r8) {
        /*
            r7 = this;
        L0:
            int r0 = e4.f.f1966b
            int r0 = r0 + (-1)
        L4:
            r1 = -1
            r3 = -1
            if (r3 >= r0) goto L3c
            long r3 = r8.f2456c
            int r5 = e4.f.f1966b
            long r5 = (long) r5
            long r3 = r3 * r5
            long r5 = (long) r0
            long r3 = r3 + r5
            long r5 = r7.V()
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 >= 0) goto L1a
            return r1
        L1a:
            java.lang.Object r1 = r8.B(r0)
            if (r1 == 0) goto L2c
            h4.d0 r2 = e4.f.k()
            if (r1 != r2) goto L27
            goto L2c
        L27:
            h4.d0 r2 = e4.f.f1968d
            if (r1 != r2) goto L39
            return r3
        L2c:
            h4.d0 r2 = e4.f.z()
            boolean r1 = r8.v(r0, r1, r2)
            if (r1 == 0) goto L1a
            r8.t()
        L39:
            int r0 = r0 + (-1)
            goto L4
        L3c:
            h4.b r8 = r8.h()
            e4.m r8 = (e4.m) r8
            if (r8 != 0) goto L0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: e4.e.n0(e4.m):long");
    }

    private final void o0() {
        long j5;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f1950p;
        do {
            j5 = atomicLongFieldUpdater.get(this);
            if (((int) (j5 >> 60)) != 0) {
                return;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j5, f.w(1152921504606846975L & j5, 1)));
    }

    private final void p0() {
        long j5;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f1950p;
        do {
            j5 = atomicLongFieldUpdater.get(this);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j5, f.w(1152921504606846975L & j5, 3)));
    }

    private final void q0() {
        long j5;
        long jW;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f1950p;
        do {
            j5 = atomicLongFieldUpdater.get(this);
            int i5 = (int) (j5 >> 60);
            if (i5 == 0) {
                jW = f.w(1152921504606846975L & j5, 2);
            } else if (i5 != 1) {
                return;
            } else {
                jW = f.w(1152921504606846975L & j5, 3);
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j5, jW));
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0011, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void r0(long r5, e4.m r7) {
        /*
            r4 = this;
        L0:
            long r0 = r7.f2456c
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L11
            h4.b r0 = r7.f()
            e4.m r0 = (e4.m) r0
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r7 = r0
            goto L0
        L11:
            boolean r5 = r7.k()
            if (r5 == 0) goto L22
            h4.b r5 = r7.f()
            e4.m r5 = (e4.m) r5
            if (r5 != 0) goto L20
            goto L22
        L20:
            r7 = r5
            goto L11
        L22:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = O()
        L26:
            java.lang.Object r6 = r5.get(r4)
            h4.a0 r6 = (h4.a0) r6
            long r0 = r6.f2456c
            long r2 = r7.f2456c
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L35
            return
        L35:
            boolean r0 = r7.u()
            if (r0 != 0) goto L3c
            goto L11
        L3c:
            boolean r0 = androidx.concurrent.futures.b.a(r5, r4, r6, r7)
            if (r0 == 0) goto L4c
            boolean r5 = r6.p()
            if (r5 == 0) goto L4b
            r6.n()
        L4b:
            return
        L4c:
            boolean r6 = r7.p()
            if (r6 == 0) goto L26
            r7.n()
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: e4.e.r0(long, e4.m):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s0(Throwable th, Object obj, m3.g gVar) {
        u3.l lVar = this.f1960n;
        v3.n.b(lVar);
        h4.w.a(lVar, obj, gVar);
    }

    private final Object u0(Object obj, m3.d dVar) {
        p0 p0VarC;
        c4.l lVar = new c4.l(n3.b.c(dVar), 1);
        lVar.B();
        u3.l lVar2 = this.f1960n;
        if (lVar2 == null || (p0VarC = h4.w.c(lVar2, obj, null, 2, null)) == null) {
            Throwable thW = W();
            p.a aVar = i3.p.f2818m;
            lVar.v(i3.p.a(i3.q.a(thW)));
        } else {
            i3.c.a(p0VarC, W());
            p.a aVar2 = i3.p.f2818m;
            lVar.v(i3.p.a(i3.q.a(p0VarC)));
        }
        Object objT = lVar.t();
        if (objT == n3.b.e()) {
            o3.h.c(dVar);
        }
        return objT == n3.b.e() ? objT : i3.x.f2830a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v0(Object obj, c4.k kVar) {
        u3.l lVar = this.f1960n;
        if (lVar != null) {
            h4.w.a(lVar, obj, kVar.d());
        }
        Throwable thW = W();
        p.a aVar = i3.p.f2818m;
        kVar.v(i3.p.a(i3.q.a(thW)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final u3.q w(final u3.l lVar, final Object obj) {
        return new u3.q() { // from class: e4.c
            @Override // u3.q
            public final Object e(Object obj2, Object obj3, Object obj4) {
                return e.y(lVar, obj, (Throwable) obj2, obj3, (m3.g) obj4);
            }
        };
    }

    private final z3.d x(u3.l lVar) {
        return new b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i3.x y(u3.l lVar, Object obj, Throwable th, Object obj2, m3.g gVar) {
        h4.w.a(lVar, obj, gVar);
        return i3.x.f2830a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u3.q y0(final e eVar, final k4.a aVar, Object obj, final Object obj2) {
        return new u3.q(obj2, eVar, aVar) { // from class: e4.d

            /* renamed from: m, reason: collision with root package name */
            public final /* synthetic */ Object f1948m;

            /* renamed from: n, reason: collision with root package name */
            public final /* synthetic */ e f1949n;

            @Override // u3.q
            public final Object e(Object obj3, Object obj4, Object obj5) {
                return e.z0(this.f1948m, this.f1949n, null, (Throwable) obj3, obj4, (m3.g) obj5);
            }
        };
    }

    private final boolean z(long j5) {
        return j5 < N() || j5 < V() + ((long) this.f1959m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i3.x z0(Object obj, e eVar, k4.a aVar, Throwable th, Object obj2, m3.g gVar) {
        if (obj != f.z()) {
            h4.w.a(eVar.f1960n, obj, aVar.d());
        }
        return i3.x.f2830a;
    }

    public boolean A(Throwable th) {
        if (th == null) {
            th = new CancellationException("Channel was cancelled");
        }
        return D(th, true);
    }

    protected boolean D(Throwable th, boolean z4) {
        if (z4) {
            o0();
        }
        boolean zA = androidx.concurrent.futures.b.a(f1957w, this, f.f1983s, th);
        if (z4) {
            p0();
        } else {
            q0();
        }
        G();
        t0();
        if (zA) {
            e0();
        }
        return zA;
    }

    protected final void H(long j5) {
        m mVarK;
        p0 p0VarC;
        m mVar = (m) f1955u.get(this);
        while (true) {
            long j6 = f1951q.get(this);
            if (j5 < Math.max(this.f1959m + j6, N())) {
                return;
            }
            if (f1951q.compareAndSet(this, j6, 1 + j6)) {
                int i5 = f.f1966b;
                long j7 = j6 / i5;
                int i6 = (int) (j6 % i5);
                if (mVar.f2456c != j7) {
                    mVarK = K(j7, mVar);
                    if (mVarK == null) {
                        continue;
                    }
                } else {
                    mVarK = mVar;
                }
                Object objO0 = O0(mVarK, i6, j6, null);
                if (objO0 != f.f1979o) {
                    mVarK.c();
                    u3.l lVar = this.f1960n;
                    if (lVar != null && (p0VarC = h4.w.c(lVar, objO0, null, 2, null)) != null) {
                        throw p0VarC;
                    }
                } else if (j6 < Z()) {
                    mVarK.c();
                }
                mVar = mVarK;
            }
        }
    }

    protected final Object L0(Object obj) {
        m mVarL;
        int i5;
        e eVar;
        Object obj2 = f.f1968d;
        m mVar = (m) X().get(this);
        while (true) {
            long andIncrement = Y().getAndIncrement(this);
            long j5 = andIncrement & 1152921504606846975L;
            boolean zK0 = k0(andIncrement);
            int i6 = f.f1966b;
            long j6 = j5 / i6;
            int i7 = (int) (j5 % i6);
            if (mVar.f2456c != j6) {
                mVarL = L(j6, mVar);
                if (mVarL != null) {
                    eVar = this;
                    i5 = i7;
                } else if (zK0) {
                    return k.f1989a.a(W());
                }
            } else {
                mVarL = mVar;
                i5 = i7;
                eVar = this;
            }
            Object obj3 = obj;
            int iQ0 = eVar.Q0(mVarL, i5, obj3, j5, obj2, zK0);
            mVar = mVarL;
            if (iQ0 == 0) {
                mVar.c();
                return k.f1989a.c(i3.x.f2830a);
            }
            if (iQ0 == 1) {
                return k.f1989a.c(i3.x.f2830a);
            }
            if (iQ0 == 2) {
                if (zK0) {
                    mVar.t();
                    return k.f1989a.a(W());
                }
                j2 j2Var = obj2 instanceof j2 ? (j2) obj2 : null;
                if (j2Var != null) {
                    B0(j2Var, mVar, i5);
                }
                H((mVar.f2456c * i6) + i5);
                return k.f1989a.c(i3.x.f2830a);
            }
            if (iQ0 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iQ0 == 4) {
                if (j5 < V()) {
                    mVar.c();
                }
                return k.f1989a.a(W());
            }
            if (iQ0 == 5) {
                mVar.c();
            }
            obj = obj3;
        }
    }

    protected final Throwable P() {
        return (Throwable) f1957w.get(this);
    }

    public final void U0(long j5) {
        e eVar = this;
        if (eVar.m0()) {
            return;
        }
        while (eVar.N() <= j5) {
            eVar = this;
        }
        int i5 = f.f1967c;
        for (int i6 = 0; i6 < i5; i6++) {
            long jN = eVar.N();
            if (jN == (4611686018427387903L & f1953s.get(eVar)) && jN == eVar.N()) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f1953s;
        while (true) {
            long j6 = atomicLongFieldUpdater.get(eVar);
            if (atomicLongFieldUpdater.compareAndSet(eVar, j6, f.v(j6 & 4611686018427387903L, true))) {
                break;
            } else {
                eVar = this;
            }
        }
        while (true) {
            long jN2 = eVar.N();
            long j7 = f1953s.get(eVar);
            long j8 = j7 & 4611686018427387903L;
            boolean z4 = (4611686018427387904L & j7) != 0;
            if (jN2 == j8 && jN2 == eVar.N()) {
                break;
            }
            if (z4) {
                eVar = this;
            } else {
                eVar = this;
                f1953s.compareAndSet(eVar, j7, f.v(j8, true));
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f1953s;
        while (true) {
            long j9 = atomicLongFieldUpdater2.get(eVar);
            boolean zCompareAndSet = atomicLongFieldUpdater2.compareAndSet(eVar, j9, f.v(j9 & 4611686018427387903L, false));
            AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
            if (zCompareAndSet) {
                return;
            }
            atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
            eVar = this;
        }
    }

    public final long V() {
        return f1951q.get(this);
    }

    protected final Throwable W() {
        Throwable thP = P();
        return thP == null ? new q("Channel was closed") : thP;
    }

    public final long Z() {
        return f1950p.get(this) & 1152921504606846975L;
    }

    public final boolean b0() {
        while (true) {
            m mVarK = (m) f1955u.get(this);
            long jV = V();
            if (Z() <= jV) {
                return false;
            }
            int i5 = f.f1966b;
            long j5 = jV / i5;
            if (mVarK.f2456c == j5 || (mVarK = K(j5, mVarK)) != null) {
                mVarK.c();
                if (f0(mVarK, (int) (jV % i5), jV)) {
                    return true;
                }
                f1951q.compareAndSet(this, jV, 1 + jV);
            } else if (((m) f1955u.get(this)).f2456c < j5) {
                return false;
            }
        }
    }

    @Override // e4.v
    public final void c(CancellationException cancellationException) {
        A(cancellationException);
    }

    public boolean h0() {
        return i0(f1950p.get(this));
    }

    @Override // e4.w
    public boolean i(Throwable th) {
        return D(th, false);
    }

    @Override // e4.v
    public i iterator() {
        return new a();
    }

    public boolean j0() {
        return k0(f1950p.get(this));
    }

    @Override // e4.w
    public Object l(Object obj, m3.d dVar) {
        return G0(this, obj, dVar);
    }

    protected boolean l0() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x01b3, code lost:
    
        r16 = r7;
        r3 = (e4.m) r3.f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01bc, code lost:
    
        if (r3 != null) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e4.e.toString():java.lang.String");
    }

    @Override // e4.w
    public Object u(Object obj) {
        Object obj2;
        int i5;
        m mVar;
        e eVar;
        if (I0(f1950p.get(this))) {
            return k.f1989a.b();
        }
        Object obj3 = f.f1974j;
        m mVar2 = (m) X().get(this);
        while (true) {
            long andIncrement = Y().getAndIncrement(this);
            long j5 = andIncrement & 1152921504606846975L;
            boolean zK0 = k0(andIncrement);
            int i6 = f.f1966b;
            long j6 = j5 / i6;
            int i7 = (int) (j5 % i6);
            if (mVar2.f2456c != j6) {
                m mVarL = L(j6, mVar2);
                if (mVarL != null) {
                    i5 = i7;
                    mVar = mVarL;
                    eVar = this;
                    obj2 = obj;
                } else if (zK0) {
                    return k.f1989a.a(W());
                }
            } else {
                obj2 = obj;
                i5 = i7;
                mVar = mVar2;
                eVar = this;
            }
            int iQ0 = eVar.Q0(mVar, i5, obj2, j5, obj3, zK0);
            mVar2 = mVar;
            if (iQ0 == 0) {
                mVar2.c();
                return k.f1989a.c(i3.x.f2830a);
            }
            if (iQ0 == 1) {
                return k.f1989a.c(i3.x.f2830a);
            }
            if (iQ0 == 2) {
                if (zK0) {
                    mVar2.t();
                    return k.f1989a.a(W());
                }
                j2 j2Var = obj3 instanceof j2 ? (j2) obj3 : null;
                if (j2Var != null) {
                    B0(j2Var, mVar2, i5);
                }
                mVar2.t();
                return k.f1989a.b();
            }
            if (iQ0 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iQ0 == 4) {
                if (j5 < V()) {
                    mVar2.c();
                }
                return k.f1989a.a(W());
            }
            if (iQ0 == 5) {
                mVar2.c();
            }
            obj = obj2;
        }
    }

    protected void t0() {
    }

    protected void w0() {
    }

    protected void x0() {
    }
}
