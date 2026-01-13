package f0;

import f0.m;
import i.z0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import v.o2;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class d extends l {

    /* renamed from: p, reason: collision with root package name */
    private static final a f2004p = new a(null);

    /* renamed from: q, reason: collision with root package name */
    public static final int f2005q = 8;

    /* renamed from: r, reason: collision with root package name */
    private static final int[] f2006r = new int[0];

    /* renamed from: g, reason: collision with root package name */
    private final u3.l f2007g;

    /* renamed from: h, reason: collision with root package name */
    private final u3.l f2008h;

    /* renamed from: i, reason: collision with root package name */
    private int f2009i;

    /* renamed from: j, reason: collision with root package name */
    private i.n0 f2010j;

    /* renamed from: k, reason: collision with root package name */
    private List f2011k;

    /* renamed from: l, reason: collision with root package name */
    private p f2012l;

    /* renamed from: m, reason: collision with root package name */
    private int[] f2013m;

    /* renamed from: n, reason: collision with root package name */
    private int f2014n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f2015o;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        private a() {
        }
    }

    public d(long j5, p pVar, u3.l lVar, u3.l lVar2) {
        super(j5, pVar, null);
        this.f2007g = lVar;
        this.f2008h = lVar2;
        this.f2012l = p.f2092q.a();
        this.f2013m = f2006r;
        this.f2014n = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void A() {
        /*
            r17 = this;
            r0 = r17
            i.n0 r1 = r0.E()
            if (r1 == 0) goto L7f
            r0.S()
            r2 = 0
            r0.Q(r2)
            long r2 = r0.i()
            java.lang.Object[] r4 = r1.f2693b
            long[] r1 = r1.f2692a
            int r5 = r1.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L7f
            r6 = 0
            r7 = r6
        L1e:
            r8 = r1[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L7a
            int r10 = r7 - r5
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r6
        L38:
            if (r12 >= r10) goto L78
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L74
            int r13 = r7 << 3
            int r13 = r13 + r12
            r13 = r4[r13]
            f0.k0 r13 = (f0.k0) r13
            f0.m0 r13 = r13.c()
        L4e:
            if (r13 == 0) goto L74
            long r14 = r13.f()
            int r14 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r14 == 0) goto L68
            f0.p r14 = r0.f2012l
            long r15 = r13.f()
            java.lang.Long r15 = java.lang.Long.valueOf(r15)
            boolean r14 = j3.q.D(r14, r15)
            if (r14 == 0) goto L6f
        L68:
            long r14 = f0.v.m()
            r13.h(r14)
        L6f:
            f0.m0 r13 = r13.e()
            goto L4e
        L74:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L38
        L78:
            if (r10 != r11) goto L7f
        L7a:
            if (r7 == r5) goto L7f
            int r7 = r7 + 1
            goto L1e
        L7f:
            r0.b()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.d.A():void");
    }

    private final void O() {
        int length = this.f2013m.length;
        for (int i5 = 0; i5 < length; i5++) {
            v.f0(this.f2013m[i5]);
        }
    }

    private final void S() {
        if (this.f2015o) {
            o2.b("Unsupported operation on a snapshot that has been applied");
        }
    }

    private final void T() {
        if (!this.f2015o || ((l) this).f2068d >= 0) {
            return;
        }
        o2.b("Unsupported operation on a disposed or applied snapshot");
    }

    public final void B() {
        long j5;
        K(i());
        i3.x xVar = i3.x.f2830a;
        if (D() || e()) {
            return;
        }
        long jI = i();
        synchronized (v.O()) {
            long j6 = v.f2121f;
            j5 = 1;
            v.f2121f += j5;
            v(j6);
            v.f2120e = v.f2120e.o(i());
        }
        u(v.E(f(), jI + j5, i()));
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0175  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public f0.m C() {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.d.C():f0.m");
    }

    public final boolean D() {
        return this.f2015o;
    }

    public i.n0 E() {
        return this.f2010j;
    }

    public final p F() {
        return this.f2012l;
    }

    public final int[] G() {
        return this.f2013m;
    }

    @Override // f0.l
    /* renamed from: H */
    public u3.l g() {
        return this.f2007g;
    }

    public boolean I() {
        i.n0 n0VarE = E();
        return n0VarE != null && n0VarE.e();
    }

    public final m J(long j5, i.n0 n0Var, Map map, p pVar) {
        p pVar2;
        Object[] objArr;
        long[] jArr;
        p pVar3;
        Object[] objArr2;
        long[] jArr2;
        int i5;
        long j6;
        int i6;
        m0 m0VarI;
        p pVarN = f().o(i()).n(this.f2012l);
        Object[] objArr3 = n0Var.f2693b;
        long[] jArr3 = n0Var.f2692a;
        int length = jArr3.length - 2;
        ArrayList arrayList = null;
        List listT = null;
        if (length >= 0) {
            int i7 = 0;
            while (true) {
                long j7 = jArr3[i7];
                List arrayList2 = listT;
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i8 = 8;
                    int i9 = 8 - ((~(i7 - length)) >>> 31);
                    int i10 = 0;
                    while (i10 < i9) {
                        if ((j7 & 255) < 128) {
                            i5 = i8;
                            k0 k0Var = (k0) objArr3[(i7 << 3) + i10];
                            objArr2 = objArr3;
                            m0 m0VarC = k0Var.c();
                            jArr2 = jArr3;
                            ArrayList arrayList3 = arrayList;
                            m0 m0VarD0 = v.d0(m0VarC, j5, pVar);
                            if (m0VarD0 == null) {
                                j6 = j7;
                            } else {
                                j6 = j7;
                                m0 m0VarD02 = v.d0(m0VarC, i(), pVarN);
                                if (m0VarD02 != null && m0VarD02.f() != q.c(1) && !v3.n.a(m0VarD0, m0VarD02)) {
                                    i6 = i10;
                                    pVar3 = pVarN;
                                    m0 m0VarD03 = v.d0(m0VarC, i(), f());
                                    if (m0VarD03 == null) {
                                        v.c0();
                                        throw new i3.f();
                                    }
                                    if (map == null || (m0VarI = (m0) map.get(m0VarD0)) == null) {
                                        m0VarI = k0Var.i(m0VarD02, m0VarD0, m0VarD03);
                                    }
                                    if (m0VarI == null) {
                                        return new m.a(this);
                                    }
                                    if (!v3.n.a(m0VarI, m0VarD03)) {
                                        if (v3.n.a(m0VarI, m0VarD0)) {
                                            ArrayList arrayList4 = arrayList3 == null ? new ArrayList() : arrayList3;
                                            arrayList4.add(i3.t.a(k0Var, m0VarD0.d(i())));
                                            if (arrayList2 == null) {
                                                arrayList2 = new ArrayList();
                                            }
                                            List list = arrayList2;
                                            list.add(k0Var);
                                            arrayList = arrayList4;
                                            arrayList2 = list;
                                        } else {
                                            arrayList = arrayList3 == null ? new ArrayList() : arrayList3;
                                            arrayList.add(!v3.n.a(m0VarI, m0VarD02) ? i3.t.a(k0Var, m0VarI) : i3.t.a(k0Var, m0VarD02.d(i())));
                                        }
                                    }
                                }
                                arrayList = arrayList3;
                            }
                            pVar3 = pVarN;
                            i6 = i10;
                            arrayList = arrayList3;
                        } else {
                            pVar3 = pVarN;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i5 = i8;
                            j6 = j7;
                            i6 = i10;
                        }
                        j7 = j6 >> i5;
                        i10 = i6 + 1;
                        objArr3 = objArr2;
                        i8 = i5;
                        jArr3 = jArr2;
                        pVarN = pVar3;
                    }
                    pVar2 = pVarN;
                    objArr = objArr3;
                    jArr = jArr3;
                    ArrayList arrayList5 = arrayList;
                    if (i9 != i8) {
                        listT = arrayList2;
                        arrayList = arrayList5;
                        break;
                    }
                    arrayList = arrayList5;
                } else {
                    pVar2 = pVarN;
                    objArr = objArr3;
                    jArr = jArr3;
                }
                listT = arrayList2;
                if (i7 == length) {
                    break;
                }
                i7++;
                objArr3 = objArr;
                jArr3 = jArr;
                pVarN = pVar2;
            }
        }
        if (arrayList != null) {
            B();
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                i3.n nVar = (i3.n) arrayList.get(i11);
                k0 k0Var2 = (k0) nVar.a();
                m0 m0Var = (m0) nVar.b();
                m0Var.h(j5);
                synchronized (v.O()) {
                    m0Var.g(k0Var2.c());
                    k0Var2.o(m0Var);
                    i3.x xVar = i3.x.f2830a;
                }
            }
        }
        if (listT != null) {
            int size2 = listT.size();
            for (int i12 = 0; i12 < size2; i12++) {
                n0Var.y((k0) listT.get(i12));
            }
            List list2 = this.f2011k;
            if (list2 != null) {
                listT = j3.q.T(list2, listT);
            }
            this.f2011k = listT;
        }
        return m.b.f2071a;
    }

    public final void K(long j5) {
        synchronized (v.O()) {
            this.f2012l = this.f2012l.o(j5);
            i3.x xVar = i3.x.f2830a;
        }
    }

    public final void L(p pVar) {
        synchronized (v.O()) {
            this.f2012l = this.f2012l.n(pVar);
            i3.x xVar = i3.x.f2830a;
        }
    }

    public final void M(int i5) {
        if (i5 >= 0) {
            this.f2013m = j3.k.r(this.f2013m, i5);
        }
    }

    public final void N(int[] iArr) {
        if (iArr.length == 0) {
            return;
        }
        int[] iArr2 = this.f2013m;
        if (iArr2.length != 0) {
            iArr = j3.k.s(iArr2, iArr);
        }
        this.f2013m = iArr;
    }

    public final void P(boolean z4) {
        this.f2015o = z4;
    }

    public void Q(i.n0 n0Var) {
        this.f2010j = n0Var;
    }

    public d R(u3.l lVar, u3.l lVar2) {
        Map map;
        long j5;
        e eVar;
        z();
        T();
        y.e eVar2 = g0.b.f2283a;
        u3.l lVar3 = lVar;
        u3.l lVarB = lVar2;
        if (eVar2 != null) {
            i3.n nVarE = g0.b.e(eVar2, this, false, lVar3, lVarB);
            g0.a aVar = (g0.a) nVarE.c();
            u3.l lVarA = aVar.a();
            lVarB = aVar.b();
            map = (Map) nVarE.d();
            lVar3 = lVarA;
        } else {
            map = null;
        }
        K(i());
        synchronized (v.O()) {
            long j6 = v.f2121f;
            j5 = 1;
            v.f2121f += j5;
            v.f2120e = v.f2120e.o(j6);
            p pVarF = f();
            u(pVarF.o(j6));
            eVar = new e(j6, v.E(pVarF, i() + j5, j6), v.Q(lVar3, g(), false, 4, null), v.S(lVarB, k()), this);
        }
        if (!D() && !e()) {
            long jI = i();
            synchronized (v.O()) {
                long j7 = v.f2121f;
                v.f2121f += j5;
                v(j7);
                v.f2120e = v.f2120e.o(i());
                i3.x xVar = i3.x.f2830a;
            }
            u(v.E(f(), jI + j5, i()));
        }
        if (eVar2 != null) {
            g0.b.b(eVar2, this, eVar, map);
        }
        return eVar;
    }

    @Override // f0.l
    public void c() {
        v.f2120e = v.f2120e.k(i()).j(this.f2012l);
    }

    @Override // f0.l
    public void d() {
        if (e()) {
            return;
        }
        super.d();
        n(this);
        g0.b.d(this);
    }

    @Override // f0.l
    public boolean h() {
        return false;
    }

    @Override // f0.l
    public int j() {
        return this.f2009i;
    }

    @Override // f0.l
    public u3.l k() {
        return this.f2008h;
    }

    @Override // f0.l
    public void m(l lVar) {
        this.f2014n++;
    }

    @Override // f0.l
    public void n(l lVar) {
        if (!(this.f2014n > 0)) {
            o2.a("no pending nested snapshots");
        }
        int i5 = this.f2014n - 1;
        this.f2014n = i5;
        if (i5 != 0 || this.f2015o) {
            return;
        }
        A();
    }

    @Override // f0.l
    public void o() {
        if (this.f2015o || e()) {
            return;
        }
        B();
    }

    @Override // f0.l
    public void p(k0 k0Var) {
        i.n0 n0VarE = E();
        if (n0VarE == null) {
            n0VarE = z0.b();
            Q(n0VarE);
        }
        n0VarE.h(k0Var);
    }

    @Override // f0.l
    public void r() {
        O();
        super.r();
    }

    @Override // f0.l
    public void w(int i5) {
        this.f2009i = i5;
    }

    @Override // f0.l
    public l x(u3.l lVar) {
        Map map;
        long j5;
        f fVar;
        z();
        T();
        long jI = i();
        d dVar = this instanceof b ? null : this;
        y.e eVar = g0.b.f2283a;
        u3.l lVar2 = lVar;
        if (eVar != null) {
            i3.n nVarE = g0.b.e(eVar, dVar, true, lVar2, null);
            g0.a aVar = (g0.a) nVarE.c();
            u3.l lVarA = aVar.a();
            aVar.b();
            map = (Map) nVarE.d();
            lVar2 = lVarA;
        } else {
            map = null;
        }
        K(i());
        synchronized (v.O()) {
            long j6 = v.f2121f;
            j5 = 1;
            v.f2121f += j5;
            v.f2120e = v.f2120e.o(j6);
            fVar = new f(j6, v.E(f(), jI + j5, j6), v.Q(lVar2, g(), false, 4, null), this);
        }
        if (!D() && !e()) {
            long jI2 = i();
            synchronized (v.O()) {
                long j7 = v.f2121f;
                v.f2121f += j5;
                v(j7);
                v.f2120e = v.f2120e.o(i());
                i3.x xVar = i3.x.f2830a;
            }
            u(v.E(f(), jI2 + j5, i()));
        }
        if (eVar != null) {
            g0.b.b(eVar, dVar, fVar, map);
        }
        return fVar;
    }
}
