package v;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class x implements t {

    /* renamed from: d, reason: collision with root package name */
    public final u f3389d;

    /* renamed from: e, reason: collision with root package name */
    public final b1.m f3390e;

    /* renamed from: f, reason: collision with root package name */
    public final AtomicReference f3391f = new AtomicReference(null);

    /* renamed from: g, reason: collision with root package name */
    public final Object f3392g = new Object();

    /* renamed from: h, reason: collision with root package name */
    public final i.i0 f3393h;

    /* renamed from: i, reason: collision with root package name */
    public final c2 f3394i;

    /* renamed from: j, reason: collision with root package name */
    public final i.f0 f3395j;

    /* renamed from: k, reason: collision with root package name */
    public final i.g0 f3396k;

    /* renamed from: l, reason: collision with root package name */
    public final i.g0 f3397l;

    /* renamed from: m, reason: collision with root package name */
    public final i.f0 f3398m;

    /* renamed from: n, reason: collision with root package name */
    public final w.a f3399n;

    /* renamed from: o, reason: collision with root package name */
    public final w.a f3400o;

    /* renamed from: p, reason: collision with root package name */
    public final i.f0 f3401p;

    /* renamed from: q, reason: collision with root package name */
    public i.f0 f3402q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f3403r;

    /* renamed from: s, reason: collision with root package name */
    public x f3404s;

    /* renamed from: t, reason: collision with root package name */
    public int f3405t;

    /* renamed from: u, reason: collision with root package name */
    public final a1.d f3406u;

    /* renamed from: v, reason: collision with root package name */
    public final d0.l f3407v;

    /* renamed from: w, reason: collision with root package name */
    public final q f3408w;

    /* renamed from: x, reason: collision with root package name */
    public int f3409x;

    public x(u uVar, b1.m mVar) {
        this.f3389d = uVar;
        this.f3390e = mVar;
        i.i0 i0Var = new i.i0(new i.g0());
        this.f3393h = i0Var;
        c2 c2Var = new c2();
        if (uVar.c()) {
            c2Var.f3169n = new i.v();
        }
        if (uVar.e()) {
            c2Var.b();
        }
        this.f3394i = c2Var;
        this.f3395j = o1.b.g();
        this.f3396k = new i.g0();
        this.f3397l = new i.g0();
        this.f3398m = o1.b.g();
        w.a aVar = new w.a();
        this.f3399n = aVar;
        w.a aVar2 = new w.a();
        this.f3400o = aVar2;
        this.f3401p = o1.b.g();
        this.f3402q = o1.b.g();
        a1.d dVar = new a1.d(15, uVar);
        this.f3406u = dVar;
        this.f3407v = new d0.l();
        q qVar = new q(mVar, uVar, c2Var, i0Var, aVar, aVar2, dVar, this);
        uVar.m(qVar);
        this.f3408w = qVar;
        int i4 = h.f3225a;
    }

    public final void A(o3.e eVar) {
        boolean zI = i();
        p();
        u uVar = this.f3389d;
        if (!zI) {
            uVar.a(this, eVar);
            return;
        }
        q qVar = this.f3408w;
        qVar.f3322z = 100;
        qVar.f3321y = true;
        uVar.a(this, eVar);
        qVar.r();
    }

    public final void a() {
        this.f3391f.set(null);
        this.f3399n.f3566a.B();
        this.f3400o.f3566a.B();
        i.i0 i0Var = this.f3393h;
        if (i0Var.f1538d.g()) {
            return;
        }
        d0.l lVar = this.f3407v;
        try {
            lVar.e(i0Var, this.f3408w.x());
            lVar.b();
        } finally {
            lVar.a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(java.lang.Object r21, boolean r22) {
        /*
            r20 = this;
            r0 = r20
            r1 = r21
            i.f0 r2 = r0.f3395j
            java.lang.Object r2 = r2.g(r1)
            if (r2 == 0) goto L9c
            boolean r3 = r2 instanceof i.g0
            v.o0 r4 = v.o0.f3281d
            i.g0 r5 = r0.f3396k
            i.g0 r6 = r0.f3397l
            i.f0 r7 = r0.f3401p
            if (r3 == 0) goto L81
            i.g0 r2 = (i.g0) r2
            java.lang.Object[] r3 = r2.f1509b
            long[] r2 = r2.f1508a
            int r8 = r2.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto L9c
            r10 = 0
        L24:
            r11 = r2[r10]
            long r13 = ~r11
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 == 0) goto L7c
            int r13 = r10 - r8
            int r13 = ~r13
            int r13 = r13 >>> 31
            r14 = 8
            int r13 = 8 - r13
            r15 = 0
        L3e:
            if (r15 >= r13) goto L79
            r16 = 255(0xff, double:1.26E-321)
            long r16 = r11 & r16
            r18 = 128(0x80, double:6.3E-322)
            int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r16 >= 0) goto L70
            int r16 = r10 << 3
            int r16 = r16 + r15
            r16 = r3[r16]
            r9 = r16
            v.r1 r9 = (v.r1) r9
            boolean r16 = o1.b.r(r7, r1, r9)
            if (r16 != 0) goto L70
            r16 = r14
            v.o0 r14 = r9.c(r1)
            if (r14 == r4) goto L72
            i.f0 r14 = r9.f3342g
            if (r14 == 0) goto L6c
            if (r22 != 0) goto L6c
            r6.a(r9)
            goto L72
        L6c:
            r5.a(r9)
            goto L72
        L70:
            r16 = r14
        L72:
            long r11 = r11 >> r16
            int r15 = r15 + 1
            r14 = r16
            goto L3e
        L79:
            r9 = r14
            if (r13 != r9) goto L9c
        L7c:
            if (r10 == r8) goto L9c
            int r10 = r10 + 1
            goto L24
        L81:
            v.r1 r2 = (v.r1) r2
            boolean r3 = o1.b.r(r7, r1, r2)
            if (r3 != 0) goto L9c
            v.o0 r1 = r2.c(r1)
            if (r1 == r4) goto L9c
            i.f0 r1 = r2.f3342g
            if (r1 == 0) goto L99
            if (r22 != 0) goto L99
            r6.a(r2)
            return
        L99:
            r5.a(r2)
        L9c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v.x.b(java.lang.Object, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0183 A[EDGE_INSN: B:73:0x0183->B:224:0x0122 BREAK  A[LOOP:13: B:63:0x0151->B:74:0x0185]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(java.util.Set r34, boolean r35) {
        /*
            Method dump skipped, instructions count: 918
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.x.c(java.util.Set, boolean):void");
    }

    public final void d() {
        synchronized (this.f3392g) {
            try {
                e(this.f3399n);
                n();
            } catch (Throwable th) {
                try {
                    if (!this.f3393h.f1538d.g()) {
                        d0.l lVar = this.f3407v;
                        try {
                            lVar.e(this.f3393h, this.f3408w.x());
                            lVar.b();
                            lVar.a();
                        } catch (Throwable th2) {
                            lVar.a();
                            throw th2;
                        }
                    }
                    throw th;
                } catch (Throwable th3) {
                    a();
                    throw th3;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(w.a r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.x.e(w.a):void");
    }

    public final void f() {
        synchronized (this.f3392g) {
            try {
                if (this.f3400o.f3566a.E()) {
                    e(this.f3400o);
                }
            } catch (Throwable th) {
                try {
                    if (!this.f3393h.f1538d.g()) {
                        d0.l lVar = this.f3407v;
                        try {
                            lVar.e(this.f3393h, this.f3408w.x());
                            lVar.b();
                            lVar.a();
                        } catch (Throwable th2) {
                            lVar.a();
                            throw th2;
                        }
                    }
                    throw th;
                } finally {
                }
            }
        }
    }

    public final void g() {
        d0.l lVar;
        synchronized (this.f3392g) {
            try {
                this.f3408w.f3318v = null;
                if (!this.f3393h.f1538d.g()) {
                    lVar = this.f3407v;
                    try {
                        lVar.e(this.f3393h, this.f3408w.x());
                        lVar.b();
                        lVar.a();
                    } finally {
                    }
                }
            } catch (Throwable th) {
                try {
                    if (!this.f3393h.f1538d.g()) {
                        lVar = this.f3407v;
                        try {
                            lVar.e(this.f3393h, this.f3408w.x());
                            lVar.b();
                            lVar.a();
                        } finally {
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    a();
                    throw th2;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h() {
        /*
            Method dump skipped, instructions count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.x.h():void");
    }

    public final boolean i() {
        boolean z4;
        synchronized (this.f3392g) {
            z4 = true;
            if (this.f3409x != 1) {
                z4 = false;
            }
            if (z4) {
                this.f3409x = 0;
            }
        }
        return z4;
    }

    public final void j(o3.e eVar) {
        try {
            synchronized (this.f3392g) {
                m();
                i.f0 f0Var = this.f3402q;
                this.f3402q = o1.b.g();
                try {
                    q qVar = this.f3408w;
                    if (!qVar.f3301e.f3566a.D()) {
                        s.c("Expected applyChanges() to have been called");
                    }
                    qVar.P = null;
                    try {
                        qVar.l(f0Var, eVar);
                    } finally {
                        qVar.P = null;
                    }
                } catch (Throwable th) {
                    this.f3402q = f0Var;
                    throw th;
                }
            }
        } catch (Throwable th2) {
            try {
                if (!this.f3393h.f1538d.g()) {
                    d0.l lVar = this.f3407v;
                    try {
                        lVar.e(this.f3393h, this.f3408w.x());
                        lVar.b();
                        lVar.a();
                    } catch (Throwable th3) {
                        lVar.a();
                        throw th3;
                    }
                }
                throw th2;
            } catch (Throwable th4) {
                a();
                throw th4;
            }
        }
    }

    public final void k() {
        synchronized (this.f3392g) {
            try {
                boolean z4 = this.f3394i.f3160e > 0;
                if (z4 || !this.f3393h.f1538d.g()) {
                    Trace.beginSection("Compose:deactivate");
                    try {
                        d0.l lVar = this.f3407v;
                        try {
                            lVar.e(this.f3393h, this.f3408w.x());
                            if (z4) {
                                f2 f2VarD = this.f3394i.d();
                                try {
                                    f2VarD.n(f2VarD.f3216t, new r(this.f3407v, f2VarD));
                                    f2VarD.e(true);
                                    this.f3390e.g();
                                    lVar.c();
                                } catch (Throwable th) {
                                    f2VarD.e(false);
                                    throw th;
                                }
                            }
                            lVar.b();
                            lVar.a();
                        } catch (Throwable th2) {
                            lVar.a();
                            throw th2;
                        }
                    } finally {
                        Trace.endSection();
                    }
                }
                this.f3395j.a();
                this.f3398m.a();
                this.f3402q.a();
                this.f3399n.f3566a.B();
                this.f3400o.f3566a.B();
                q qVar = this.f3408w;
                qVar.E.clear();
                qVar.f3315s.clear();
                qVar.f3301e.f3566a.B();
                qVar.f3318v = null;
                this.f3409x = 1;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void l() {
        synchronized (this.f3392g) {
            try {
                if (this.f3408w.F) {
                    n1.b("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                }
                if (this.f3409x != 3) {
                    this.f3409x = 3;
                    int i4 = h.f3225a;
                    w.a aVar = this.f3408w.L;
                    if (aVar != null) {
                        e(aVar);
                    }
                    boolean z4 = this.f3394i.f3160e > 0;
                    if (z4 || !this.f3393h.f1538d.g()) {
                        d0.l lVar = this.f3407v;
                        try {
                            lVar.e(this.f3393h, this.f3408w.x());
                            if (z4) {
                                f2 f2VarD = this.f3394i.d();
                                try {
                                    f2VarD.n(f2VarD.f3216t, new a4.v(2, this.f3407v));
                                    f2VarD.G();
                                    f2VarD.e(true);
                                    this.f3390e.m();
                                    this.f3390e.g();
                                    lVar.c();
                                } catch (Throwable th) {
                                    f2VarD.e(false);
                                    throw th;
                                }
                            }
                            lVar.b();
                            lVar.a();
                        } catch (Throwable th2) {
                            lVar.a();
                            throw th2;
                        }
                    }
                    q qVar = this.f3408w;
                    qVar.getClass();
                    Trace.beginSection("Compose:Composer.dispose");
                    try {
                        qVar.f3298b.p(qVar);
                        qVar.E.clear();
                        qVar.f3315s.clear();
                        qVar.f3301e.f3566a.B();
                        qVar.f3318v = null;
                        qVar.f3297a.m();
                        Trace.endSection();
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        this.f3389d.q(this);
    }

    public final void m() {
        Object obj = y.f3421a;
        AtomicReference atomicReference = this.f3391f;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                s.d("pending composition has not been applied");
                throw new d3.d();
            }
            if (andSet instanceof Set) {
                c((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                s.d("corrupt pendingModifications drain: " + atomicReference);
                throw new d3.d();
            }
            for (Set set : (Set[]) andSet) {
                c(set, true);
            }
        }
    }

    public final void n() {
        AtomicReference atomicReference = this.f3391f;
        Object andSet = atomicReference.getAndSet(null);
        if (p3.g.a(andSet, y.f3421a)) {
            return;
        }
        if (andSet instanceof Set) {
            c((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                c(set, false);
            }
            return;
        }
        if (andSet == null) {
            s.d("calling recordModificationsOf and applyChanges concurrently is not supported");
            throw new d3.d();
        }
        s.d("corrupt pendingModifications drain: " + atomicReference);
        throw new d3.d();
    }

    public final void o() {
        e3.w wVar = e3.w.f1132d;
        AtomicReference atomicReference = this.f3391f;
        Object andSet = atomicReference.getAndSet(wVar);
        if (p3.g.a(andSet, y.f3421a) || andSet == null) {
            return;
        }
        if (andSet instanceof Set) {
            c((Set) andSet, false);
            return;
        }
        if (!(andSet instanceof Object[])) {
            s.d("corrupt pendingModifications drain: " + atomicReference);
            throw new d3.d();
        }
        for (Set set : (Set[]) andSet) {
            c(set, false);
        }
    }

    public final void p() {
        int i4 = this.f3409x;
        if (i4 == 0) {
            return;
        }
        n1.b(i4 != 1 ? i4 != 2 ? i4 != 3 ? "" : "The composition is disposed" : "A previous pausable composition for this composition was cancelled. This composition must be disposed." : "The composition should be activated before setting content.");
    }

    public final void q(ArrayList arrayList) {
        i.i0 i0Var = this.f3393h;
        q qVar = this.f3408w;
        if (arrayList.size() > 0) {
            ((x0) ((d3.h) arrayList.get(0)).f1052d).getClass();
            throw null;
        }
        try {
            qVar.getClass();
            try {
                qVar.z(arrayList);
                qVar.g();
            } catch (Throwable th) {
                qVar.a();
                throw th;
            }
        } catch (Throwable th2) {
            try {
                if (!i0Var.f1538d.g()) {
                    d0.l lVar = this.f3407v;
                    try {
                        lVar.e(i0Var, qVar.x());
                        lVar.b();
                        lVar.a();
                    } catch (Throwable th3) {
                        lVar.a();
                        throw th3;
                    }
                }
                throw th2;
            } catch (Throwable th4) {
                a();
                throw th4;
            }
        }
    }

    public final o0 r(r1 r1Var, Object obj) {
        x xVar;
        int i4 = r1Var.f3337b;
        if ((i4 & 2) != 0) {
            r1Var.f3337b = i4 | 4;
        }
        a aVar = r1Var.f3338c;
        if (aVar == null || !aVar.a()) {
            return o0.f3281d;
        }
        if (this.f3394i.e(aVar)) {
            if (r1Var.f3339d == null) {
                return o0.f3281d;
            }
            o0 o0VarT = t(r1Var, aVar, obj);
            if (o0VarT != o0.f3281d) {
                this.f3406u.g();
            }
            return o0VarT;
        }
        synchronized (this.f3392g) {
            xVar = this.f3404s;
        }
        if (xVar != null) {
            q qVar = xVar.f3408w;
            if (qVar.F && qVar.W(r1Var, obj)) {
                return o0.f3284g;
            }
        }
        return o0.f3281d;
    }

    public final void s() {
        x xVar;
        synchronized (this.f3392g) {
            try {
                for (Object obj : this.f3394i.f3161f) {
                    r1 r1Var = obj instanceof r1 ? (r1) obj : null;
                    if (r1Var != null && (xVar = r1Var.f3336a) != null) {
                        xVar.r(r1Var, null);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d5 A[Catch: all -> 0x0042, EDGE_INSN: B:80:0x00d5->B:65:0x00d5 BREAK  A[LOOP:0: B:47:0x008c->B:61:0x00cd], EDGE_INSN: B:81:0x00d5->B:65:0x00d5 BREAK  A[LOOP:0: B:47:0x008c->B:61:0x00cd], TRY_LEAVE, TryCatch #0 {all -> 0x0042, blocks: (B:4:0x000b, B:6:0x0010, B:8:0x0018, B:10:0x001f, B:14:0x0029, B:16:0x002f, B:13:0x0024, B:25:0x0047, B:27:0x004d, B:32:0x0058, B:36:0x005e, B:37:0x0067, B:39:0x006b, B:40:0x0074, B:42:0x007c, B:44:0x0080, B:47:0x008c, B:49:0x009c, B:51:0x00a8, B:53:0x00b2, B:57:0x00c1, B:61:0x00cd, B:62:0x00d0, B:65:0x00d5), top: B:78:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final v.o0 t(v.r1 r21, v.a r22, java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.x.t(v.r1, v.a, java.lang.Object):v.o0");
    }

    public final void u(Object obj) {
        Object objG = this.f3395j.g(obj);
        if (objG == null) {
            return;
        }
        boolean z4 = objG instanceof i.g0;
        i.f0 f0Var = this.f3401p;
        if (!z4) {
            r1 r1Var = (r1) objG;
            if (r1Var.c(obj) == o0.f3284g) {
                o1.b.d(f0Var, obj, r1Var);
                return;
            }
            return;
        }
        i.g0 g0Var = (i.g0) objG;
        Object[] objArr = g0Var.f1509b;
        long[] jArr = g0Var.f1508a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i4 = 0;
        while (true) {
            long j4 = jArr[i4];
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i5 = 8 - ((~(i4 - length)) >>> 31);
                for (int i6 = 0; i6 < i5; i6++) {
                    if ((255 & j4) < 128) {
                        r1 r1Var2 = (r1) objArr[(i4 << 3) + i6];
                        if (r1Var2.c(obj) == o0.f3284g) {
                            o1.b.d(f0Var, obj, r1Var2);
                        }
                    }
                    j4 >>= 8;
                }
                if (i5 != 8) {
                    return;
                }
            }
            if (i4 == length) {
                return;
            } else {
                i4++;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
    
        return true;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean v(java.util.Set r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            boolean r2 = r1 instanceof x.g
            i.f0 r3 = r0.f3398m
            i.f0 r4 = r0.f3395j
            r5 = 0
            r6 = 1
            if (r2 == 0) goto L5e
            x.g r1 = (x.g) r1
            i.g0 r1 = r1.f3744d
            java.lang.Object[] r2 = r1.f1509b
            long[] r1 = r1.f1508a
            int r7 = r1.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto L7b
            r8 = r5
        L1c:
            r9 = r1[r8]
            long r11 = ~r9
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L59
            int r11 = r8 - r7
            int r11 = ~r11
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = r5
        L36:
            if (r13 >= r11) goto L57
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L53
            int r14 = r8 << 3
            int r14 = r14 + r13
            r14 = r2[r14]
            boolean r15 = r4.c(r14)
            if (r15 != 0) goto L52
            boolean r14 = r3.c(r14)
            if (r14 == 0) goto L53
        L52:
            return r6
        L53:
            long r9 = r9 >> r12
            int r13 = r13 + 1
            goto L36
        L57:
            if (r11 != r12) goto L7b
        L59:
            if (r8 == r7) goto L7b
            int r8 = r8 + 1
            goto L1c
        L5e:
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L64:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L7b
            java.lang.Object r2 = r1.next()
            boolean r7 = r4.c(r2)
            if (r7 != 0) goto L7a
            boolean r2 = r3.c(r2)
            if (r2 == 0) goto L64
        L7a:
            return r6
        L7b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: v.x.v(java.util.Set):boolean");
    }

    public final boolean w() {
        boolean zE;
        synchronized (this.f3392g) {
            m();
            try {
                i.f0 f0Var = this.f3402q;
                this.f3402q = o1.b.g();
                try {
                    q qVar = this.f3408w;
                    w.l0 l0Var = qVar.f3301e.f3566a;
                    if (!l0Var.D()) {
                        s.c("Expected applyChanges() to have been called");
                    }
                    if (f0Var.f1503e > 0 || !qVar.f3315s.isEmpty()) {
                        qVar.P = null;
                        try {
                            qVar.l(f0Var, null);
                            qVar.P = null;
                            zE = l0Var.E();
                        } catch (Throwable th) {
                            qVar.P = null;
                            throw th;
                        }
                    } else {
                        zE = false;
                    }
                    if (!zE) {
                        n();
                    }
                } catch (Throwable th2) {
                    this.f3402q = f0Var;
                    throw th2;
                }
            } catch (Throwable th3) {
                try {
                    if (!this.f3393h.f1538d.g()) {
                        d0.l lVar = this.f3407v;
                        try {
                            lVar.e(this.f3393h, this.f3408w.x());
                            lVar.b();
                            lVar.a();
                        } catch (Throwable th4) {
                            lVar.a();
                            throw th4;
                        }
                    }
                    throw th3;
                } catch (Throwable th5) {
                    a();
                    throw th5;
                }
            }
        }
        return zE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.util.Set[]] */
    public final void x(x.g gVar) {
        x.g gVar2;
        while (true) {
            Object obj = this.f3391f.get();
            if (obj == null || obj.equals(y.f3421a)) {
                gVar2 = gVar;
            } else if (obj instanceof Set) {
                gVar2 = new Set[]{obj, gVar};
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.f3391f).toString());
                }
                Set[] setArr = (Set[]) obj;
                int length = setArr.length;
                ?? CopyOf = Arrays.copyOf(setArr, length + 1);
                CopyOf[length] = gVar;
                gVar2 = CopyOf;
            }
            AtomicReference atomicReference = this.f3391f;
            while (!atomicReference.compareAndSet(obj, gVar2)) {
                if (atomicReference.get() != obj) {
                    break;
                }
            }
            if (obj == null) {
                synchronized (this.f3392g) {
                    n();
                }
                return;
            }
            return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void y(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.x.y(java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void z(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = r14.f3392g
            monitor-enter(r0)
            r14.u(r15)     // Catch: java.lang.Throwable -> L4f
            i.f0 r1 = r14.f3398m     // Catch: java.lang.Throwable -> L4f
            java.lang.Object r15 = r1.g(r15)     // Catch: java.lang.Throwable -> L4f
            if (r15 == 0) goto L61
            boolean r1 = r15 instanceof i.g0     // Catch: java.lang.Throwable -> L4f
            if (r1 == 0) goto L5c
            i.g0 r15 = (i.g0) r15     // Catch: java.lang.Throwable -> L4f
            java.lang.Object[] r1 = r15.f1509b     // Catch: java.lang.Throwable -> L4f
            long[] r15 = r15.f1508a     // Catch: java.lang.Throwable -> L4f
            int r2 = r15.length     // Catch: java.lang.Throwable -> L4f
            int r2 = r2 + (-2)
            if (r2 < 0) goto L61
            r3 = 0
            r4 = r3
        L1f:
            r5 = r15[r4]     // Catch: java.lang.Throwable -> L4f
            long r7 = ~r5     // Catch: java.lang.Throwable -> L4f
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L57
            int r7 = r4 - r2
            int r7 = ~r7     // Catch: java.lang.Throwable -> L4f
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L39:
            if (r9 >= r7) goto L55
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L51
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]     // Catch: java.lang.Throwable -> L4f
            v.e0 r10 = (v.e0) r10     // Catch: java.lang.Throwable -> L4f
            r14.u(r10)     // Catch: java.lang.Throwable -> L4f
            goto L51
        L4f:
            r15 = move-exception
            goto L63
        L51:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L39
        L55:
            if (r7 != r8) goto L61
        L57:
            if (r4 == r2) goto L61
            int r4 = r4 + 1
            goto L1f
        L5c:
            v.e0 r15 = (v.e0) r15     // Catch: java.lang.Throwable -> L4f
            r14.u(r15)     // Catch: java.lang.Throwable -> L4f
        L61:
            monitor-exit(r0)
            return
        L63:
            monitor-exit(r0)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: v.x.z(java.lang.Object):void");
    }
}
