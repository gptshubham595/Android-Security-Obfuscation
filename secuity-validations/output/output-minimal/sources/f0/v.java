package f0;

import f0.l;
import f0.p;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class v {

    /* renamed from: b, reason: collision with root package name */
    private static final long f2117b = 0;

    /* renamed from: e, reason: collision with root package name */
    private static p f2120e;

    /* renamed from: f, reason: collision with root package name */
    private static long f2121f;

    /* renamed from: g, reason: collision with root package name */
    private static final n f2122g;

    /* renamed from: h, reason: collision with root package name */
    private static final h0 f2123h;

    /* renamed from: i, reason: collision with root package name */
    private static List f2124i;

    /* renamed from: j, reason: collision with root package name */
    private static List f2125j;

    /* renamed from: k, reason: collision with root package name */
    private static final b f2126k;

    /* renamed from: l, reason: collision with root package name */
    private static final l f2127l;

    /* renamed from: m, reason: collision with root package name */
    private static d0.a f2128m;

    /* renamed from: a, reason: collision with root package name */
    private static final u3.l f2116a = new u3.l() { // from class: f0.s
        @Override // u3.l
        public final Object i(Object obj) {
            return v.N((p) obj);
        }
    };

    /* renamed from: c, reason: collision with root package name */
    private static final d0.o f2118c = new d0.o();

    /* renamed from: d, reason: collision with root package name */
    private static final Object f2119d = new Object();

    static {
        p.a aVar = p.f2092q;
        f2120e = aVar.a();
        long j5 = 1;
        f2121f = q.c(1) + j5;
        f2122g = new n();
        f2123h = new h0();
        f2124i = j3.q.k();
        f2125j = j3.q.k();
        long j6 = f2121f;
        f2121f = j5 + j6;
        b bVar = new b(j6, aVar.a());
        f2120e = f2120e.o(bVar.i());
        f2126k = bVar;
        f2127l = bVar;
        f2128m = new d0.a(0);
    }

    public static final p E(p pVar, long j5, long j6) {
        while (v3.n.g(j5, j6) < 0) {
            pVar = pVar.o(j5);
            j5++;
        }
        return pVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object F(u3.l r15) {
        /*
            f0.b r0 = f0.v.f2126k
            java.lang.Object r1 = O()
            monitor-enter(r1)
            i.n0 r2 = r0.E()     // Catch: java.lang.Throwable -> L14
            if (r2 == 0) goto L17
            d0.a r3 = f0.v.f2128m     // Catch: java.lang.Throwable -> L14
            r4 = 1
            r3.a(r4)     // Catch: java.lang.Throwable -> L14
            goto L17
        L14:
            r15 = move-exception
            goto L9e
        L17:
            java.lang.Object r15 = h0(r0, r15)     // Catch: java.lang.Throwable -> L14
            monitor-exit(r1)
            r1 = 0
            if (r2 == 0) goto L47
            r3 = -1
            java.util.List r4 = f0.v.f2124i     // Catch: java.lang.Throwable -> L39
            int r5 = r4.size()     // Catch: java.lang.Throwable -> L39
            r6 = r1
        L27:
            if (r6 >= r5) goto L3b
            java.lang.Object r7 = r4.get(r6)     // Catch: java.lang.Throwable -> L39
            u3.p r7 = (u3.p) r7     // Catch: java.lang.Throwable -> L39
            java.util.Set r8 = x.f.a(r2)     // Catch: java.lang.Throwable -> L39
            r7.f(r8, r0)     // Catch: java.lang.Throwable -> L39
            int r6 = r6 + 1
            goto L27
        L39:
            r15 = move-exception
            goto L41
        L3b:
            d0.a r0 = f0.v.f2128m
            r0.a(r3)
            goto L47
        L41:
            d0.a r0 = f0.v.f2128m
            r0.a(r3)
            throw r15
        L47:
            java.lang.Object r0 = O()
            monitor-enter(r0)
            H()     // Catch: java.lang.Throwable -> L8b
            if (r2 == 0) goto L9a
            java.lang.Object[] r3 = r2.f2693b     // Catch: java.lang.Throwable -> L8b
            long[] r2 = r2.f2692a     // Catch: java.lang.Throwable -> L8b
            int r4 = r2.length     // Catch: java.lang.Throwable -> L8b
            int r4 = r4 + (-2)
            if (r4 < 0) goto L98
            r5 = r1
        L5b:
            r6 = r2[r5]     // Catch: java.lang.Throwable -> L8b
            long r8 = ~r6     // Catch: java.lang.Throwable -> L8b
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L93
            int r8 = r5 - r4
            int r8 = ~r8     // Catch: java.lang.Throwable -> L8b
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r1
        L75:
            if (r10 >= r8) goto L91
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L8d
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r3[r11]     // Catch: java.lang.Throwable -> L8b
            f0.k0 r11 = (f0.k0) r11     // Catch: java.lang.Throwable -> L8b
            b0(r11)     // Catch: java.lang.Throwable -> L8b
            goto L8d
        L8b:
            r15 = move-exception
            goto L9c
        L8d:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L75
        L91:
            if (r8 != r9) goto L98
        L93:
            if (r5 == r4) goto L98
            int r5 = r5 + 1
            goto L5b
        L98:
            i3.x r1 = i3.x.f2830a     // Catch: java.lang.Throwable -> L8b
        L9a:
            monitor-exit(r0)
            return r15
        L9c:
            monitor-exit(r0)
            throw r15
        L9e:
            monitor-exit(r1)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.v.F(u3.l):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G() {
        F(f2116a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H() {
        h0 h0Var = f2123h;
        int iE = h0Var.e();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (i5 >= iE) {
                break;
            }
            d0.w wVar = h0Var.f()[i5];
            Object obj = wVar != null ? wVar.get() : null;
            if (obj != null && a0((k0) obj)) {
                if (i6 != i5) {
                    h0Var.f()[i6] = wVar;
                    h0Var.d()[i6] = h0Var.d()[i5];
                }
                i6++;
            }
            i5++;
        }
        for (int i7 = i6; i7 < iE; i7++) {
            h0Var.f()[i7] = null;
            h0Var.d()[i7] = 0;
        }
        if (i6 != iE) {
            h0Var.g(i6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l I(l lVar, u3.l lVar2, boolean z4) {
        boolean z5 = lVar instanceof d;
        if (z5 || lVar == null) {
            return new o0(z5 ? (d) lVar : null, lVar2, null, false, z4);
        }
        return new p0(lVar, lVar2, false, z4);
    }

    static /* synthetic */ l J(l lVar, u3.l lVar2, boolean z4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            lVar2 = null;
        }
        if ((i5 & 4) != 0) {
            z4 = false;
        }
        return I(lVar, lVar2, z4);
    }

    public static final m0 K(m0 m0Var) {
        m0 m0VarD0;
        l.a aVar = l.f2063e;
        l lVarC = aVar.c();
        m0 m0VarD02 = d0(m0Var, lVarC.i(), lVarC.f());
        if (m0VarD02 != null) {
            return m0VarD02;
        }
        synchronized (O()) {
            l lVarC2 = aVar.c();
            m0VarD0 = d0(m0Var, lVarC2.i(), lVarC2.f());
        }
        if (m0VarD0 != null) {
            return m0VarD0;
        }
        c0();
        throw new i3.f();
    }

    public static final m0 L(m0 m0Var, l lVar) {
        m0 m0VarD0;
        m0 m0VarD02 = d0(m0Var, lVar.i(), lVar.f());
        if (m0VarD02 != null) {
            return m0VarD02;
        }
        synchronized (O()) {
            m0VarD0 = d0(m0Var, lVar.i(), lVar.f());
        }
        if (m0VarD0 != null) {
            return m0VarD0;
        }
        c0();
        throw new i3.f();
    }

    public static final l M() {
        l lVar = (l) f2118c.a();
        return lVar == null ? f2126k : lVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i3.x N(p pVar) {
        return i3.x.f2830a;
    }

    public static final Object O() {
        return f2119d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u3.l P(final u3.l lVar, final u3.l lVar2, boolean z4) {
        if (!z4) {
            lVar2 = null;
        }
        return (lVar == null || lVar2 == null || lVar == lVar2) ? lVar == null ? lVar2 : lVar : new u3.l() { // from class: f0.r
            @Override // u3.l
            public final Object i(Object obj) {
                return v.R(lVar, lVar2, obj);
            }
        };
    }

    static /* synthetic */ u3.l Q(u3.l lVar, u3.l lVar2, boolean z4, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            z4 = true;
        }
        return P(lVar, lVar2, z4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i3.x R(u3.l lVar, u3.l lVar2, Object obj) {
        lVar.i(obj);
        lVar2.i(obj);
        return i3.x.f2830a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u3.l S(final u3.l lVar, final u3.l lVar2) {
        return (lVar == null || lVar2 == null || lVar == lVar2) ? lVar == null ? lVar2 : lVar : new u3.l() { // from class: f0.t
            @Override // u3.l
            public final Object i(Object obj) {
                return v.T(lVar, lVar2, obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i3.x T(u3.l lVar, u3.l lVar2, Object obj) {
        lVar.i(obj);
        lVar2.i(obj);
        return i3.x.f2830a;
    }

    public static final m0 U(m0 m0Var, k0 k0Var) {
        m0 m0VarL0 = l0(k0Var);
        if (m0VarL0 != null) {
            m0VarL0.h(Long.MAX_VALUE);
            return m0VarL0;
        }
        m0 m0VarD = m0Var.d(Long.MAX_VALUE);
        m0VarD.g(k0Var.c());
        v3.n.c(m0VarD, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.newOverwritableRecordLocked");
        k0Var.o(m0VarD);
        v3.n.c(m0VarD, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.newOverwritableRecordLocked");
        return m0VarD;
    }

    public static final m0 V(m0 m0Var, k0 k0Var, l lVar) {
        m0 m0VarW;
        synchronized (O()) {
            m0VarW = W(m0Var, k0Var, lVar);
        }
        return m0VarW;
    }

    private static final m0 W(m0 m0Var, k0 k0Var, l lVar) {
        m0 m0VarU = U(m0Var, k0Var);
        m0VarU.c(m0Var);
        m0VarU.h(lVar.i());
        return m0VarU;
    }

    public static final void X(l lVar, k0 k0Var) {
        lVar.w(lVar.j() + 1);
        u3.l lVarK = lVar.k();
        if (lVarK != null) {
            lVarK.i(k0Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map Y(long j5, d dVar, p pVar) {
        long[] jArr;
        Map map;
        p pVar2;
        long[] jArr2;
        Map map2;
        p pVar3;
        int i5;
        long j6 = j5;
        i.n0 n0VarE = dVar.E();
        Map map3 = null;
        if (n0VarE == null) {
            return null;
        }
        p pVarN = dVar.f().o(dVar.i()).n(dVar.F());
        Object[] objArr = n0VarE.f2693b;
        long[] jArr3 = n0VarE.f2692a;
        int length = jArr3.length - 2;
        if (length < 0) {
            return null;
        }
        HashMap map4 = null;
        int i6 = 0;
        while (true) {
            long j7 = jArr3[i6];
            if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i7 = 8;
                int i8 = 8 - ((~(i6 - length)) >>> 31);
                int i9 = 0;
                while (i9 < i8) {
                    if ((255 & j7) < 128) {
                        k0 k0Var = (k0) objArr[(i6 << 3) + i9];
                        map2 = map3;
                        m0 m0VarC = k0Var.c();
                        i5 = i7;
                        m0 m0VarD0 = d0(m0VarC, j6, pVar);
                        if (m0VarD0 == null) {
                            jArr2 = jArr3;
                        } else {
                            jArr2 = jArr3;
                            m0 m0VarD02 = d0(m0VarC, j6, pVarN);
                            if (m0VarD02 != null && !v3.n.a(m0VarD0, m0VarD02)) {
                                pVar3 = pVarN;
                                m0 m0VarD03 = d0(m0VarC, dVar.i(), dVar.f());
                                if (m0VarD03 == null) {
                                    c0();
                                    throw new i3.f();
                                }
                                m0 m0VarI = k0Var.i(m0VarD02, m0VarD0, m0VarD03);
                                if (m0VarI == null) {
                                    return map2;
                                }
                                if (map4 == null) {
                                    map4 = new HashMap();
                                }
                                map4.put(m0VarD0, m0VarI);
                                map4 = map4;
                            }
                        }
                        pVar3 = pVarN;
                    } else {
                        jArr2 = jArr3;
                        map2 = map3;
                        pVar3 = pVarN;
                        i5 = i7;
                    }
                    j7 >>= i5;
                    i9++;
                    j6 = j5;
                    map3 = map2;
                    i7 = i5;
                    jArr3 = jArr2;
                    pVarN = pVar3;
                }
                jArr = jArr3;
                map = map3;
                pVar2 = pVarN;
                if (i8 != i7) {
                    return map4;
                }
            } else {
                jArr = jArr3;
                map = map3;
                pVar2 = pVarN;
            }
            if (i6 == length) {
                return map4;
            }
            i6++;
            j6 = j5;
            map3 = map;
            jArr3 = jArr;
            pVarN = pVar2;
        }
    }

    public static final m0 Z(m0 m0Var, k0 k0Var, l lVar, m0 m0Var2) {
        m0 m0VarU;
        if (lVar.h()) {
            lVar.p(k0Var);
        }
        long jI = lVar.i();
        if (m0Var2.f() == jI) {
            return m0Var2;
        }
        synchronized (O()) {
            m0VarU = U(m0Var, k0Var);
        }
        m0VarU.h(jI);
        if (m0Var2.f() != q.c(1)) {
            lVar.p(k0Var);
        }
        return m0VarU;
    }

    private static final boolean a0(k0 k0Var) {
        m0 m0Var;
        long jE = f2122g.e(f2121f);
        m0 m0Var2 = null;
        m0 m0VarC = null;
        int i5 = 0;
        for (m0 m0VarC2 = k0Var.c(); m0VarC2 != null; m0VarC2 = m0VarC2.e()) {
            long jF = m0VarC2.f();
            if (jF != f2117b) {
                if (v3.n.g(jF, jE) >= 0) {
                    i5++;
                } else if (m0Var2 == null) {
                    i5++;
                    m0Var2 = m0VarC2;
                } else {
                    if (v3.n.g(m0VarC2.f(), m0Var2.f()) < 0) {
                        m0Var = m0Var2;
                        m0Var2 = m0VarC2;
                    } else {
                        m0Var = m0VarC2;
                    }
                    if (m0VarC == null) {
                        m0VarC = k0Var.c();
                        m0 m0Var3 = m0VarC;
                        while (true) {
                            if (m0VarC == null) {
                                m0VarC = m0Var3;
                                break;
                            }
                            if (v3.n.g(m0VarC.f(), jE) >= 0) {
                                break;
                            }
                            if (v3.n.g(m0Var3.f(), m0VarC.f()) < 0) {
                                m0Var3 = m0VarC;
                            }
                            m0VarC = m0VarC.e();
                        }
                    }
                    m0Var2.h(f2117b);
                    m0Var2.c(m0VarC);
                    m0Var2 = m0Var;
                }
            }
        }
        return i5 > 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(k0 k0Var) {
        if (a0(k0Var)) {
            f2123h.a(k0Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void c0() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 d0(m0 m0Var, long j5, p pVar) {
        m0 m0Var2 = null;
        while (m0Var != null) {
            if (n0(m0Var, j5, pVar) && (m0Var2 == null || v3.n.g(m0Var2.f(), m0Var.f()) < 0)) {
                m0Var2 = m0Var;
            }
            m0Var = m0Var.e();
        }
        if (m0Var2 != null) {
            return m0Var2;
        }
        return null;
    }

    public static final m0 e0(m0 m0Var, k0 k0Var) {
        m0 m0VarD0;
        l.a aVar = l.f2063e;
        l lVarC = aVar.c();
        u3.l lVarG = lVarC.g();
        if (lVarG != null) {
            lVarG.i(k0Var);
        }
        m0 m0VarD02 = d0(m0Var, lVarC.i(), lVarC.f());
        if (m0VarD02 != null) {
            return m0VarD02;
        }
        synchronized (O()) {
            l lVarC2 = aVar.c();
            m0 m0VarC = k0Var.c();
            v3.n.c(m0VarC, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable");
            m0VarD0 = d0(m0VarC, lVarC2.i(), lVarC2.f());
            if (m0VarD0 == null) {
                c0();
                throw new i3.f();
            }
        }
        return m0VarD0;
    }

    public static final void f0(int i5) {
        f2122g.f(i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void g0() {
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object h0(b bVar, u3.l lVar) {
        long jI = bVar.i();
        Object objI = lVar.i(f2120e.k(jI));
        long j5 = f2121f;
        f2121f = 1 + j5;
        f2120e = f2120e.k(jI);
        bVar.v(j5);
        bVar.u(f2120e);
        bVar.w(0);
        bVar.Q(null);
        bVar.q();
        f2120e = f2120e.o(j5);
        return objI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l i0(final u3.l lVar) {
        return (l) F(new u3.l() { // from class: f0.u
            @Override // u3.l
            public final Object i(Object obj) {
                return v.j0(lVar, (p) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l j0(u3.l lVar, p pVar) {
        l lVar2 = (l) lVar.i(pVar);
        synchronized (O()) {
            f2120e = f2120e.o(lVar2.i());
            i3.x xVar = i3.x.f2830a;
        }
        return lVar2;
    }

    public static final int k0(long j5, p pVar) {
        int iA;
        long jM = pVar.m(j5);
        synchronized (O()) {
            iA = f2122g.a(jM);
        }
        return iA;
    }

    private static final m0 l0(k0 k0Var) {
        long jE = f2122g.e(f2121f) - 1;
        p pVarA = p.f2092q.a();
        m0 m0Var = null;
        for (m0 m0VarC = k0Var.c(); m0VarC != null; m0VarC = m0VarC.e()) {
            if (m0VarC.f() != f2117b) {
                if (n0(m0VarC, jE, pVarA)) {
                    if (m0Var == null) {
                        m0Var = m0VarC;
                    } else if (v3.n.g(m0VarC.f(), m0Var.f()) >= 0) {
                        return m0Var;
                    }
                }
            }
            return m0VarC;
        }
        return null;
    }

    private static final boolean m0(long j5, long j6, p pVar) {
        return (j6 == f2117b || v3.n.g(j6, j5) > 0 || pVar.l(j6)) ? false : true;
    }

    private static final boolean n0(m0 m0Var, long j5, p pVar) {
        return m0(j5, m0Var.f(), pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o0(l lVar) {
        long jE;
        if (f2120e.l(lVar.i())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Snapshot is not open: snapshotId=");
        sb.append(lVar.i());
        sb.append(", disposed=");
        sb.append(lVar.e());
        sb.append(", applied=");
        d dVar = lVar instanceof d ? (d) lVar : null;
        sb.append(dVar != null ? Boolean.valueOf(dVar.D()) : "read-only");
        sb.append(", lowestPin=");
        synchronized (O()) {
            jE = f2122g.e(-1L);
        }
        sb.append(jE);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static final m0 p0(m0 m0Var, k0 k0Var, l lVar) {
        m0 m0VarD0;
        if (lVar.h()) {
            lVar.p(k0Var);
        }
        long jI = lVar.i();
        m0 m0VarD02 = d0(m0Var, jI, lVar.f());
        if (m0VarD02 == null) {
            c0();
            throw new i3.f();
        }
        if (m0VarD02.f() == lVar.i()) {
            return m0VarD02;
        }
        synchronized (O()) {
            m0VarD0 = d0(k0Var.c(), jI, lVar.f());
            if (m0VarD0 == null) {
                c0();
                throw new i3.f();
            }
            if (m0VarD0.f() != jI) {
                m0VarD0 = W(m0VarD0, k0Var, lVar);
            }
        }
        v3.n.c(m0VarD0, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.writableRecord");
        if (m0VarD02.f() != q.c(1)) {
            lVar.p(k0Var);
        }
        return m0VarD0;
    }
}
