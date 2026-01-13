package k1;

import d1.a1;
import d1.c1;
import d1.u1;
import d1.v1;
import d1.y0;
import i0.k;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    private final k.c f3142a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f3143b;

    /* renamed from: c, reason: collision with root package name */
    private final d1.g0 f3144c;

    /* renamed from: d, reason: collision with root package name */
    private final k f3145d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f3146e;

    /* renamed from: f, reason: collision with root package name */
    private r f3147f;

    /* renamed from: g, reason: collision with root package name */
    private final int f3148g;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ f f3149n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(f fVar) {
            super(1);
            this.f3149n = fVar;
        }

        public final void c(b0 b0Var) {
            z.g(b0Var, this.f3149n.p());
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((b0) obj);
            return i3.x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ String f3150n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(1);
            this.f3150n = str;
        }

        public final void c(b0 b0Var) {
            z.f(b0Var, this.f3150n);
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((b0) obj);
            return i3.x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class c extends k.c implements u1 {
        final /* synthetic */ u3.l A;

        c(u3.l lVar) {
            this.A = lVar;
        }

        @Override // d1.u1
        public void q0(b0 b0Var) {
            this.A.i(b0Var);
        }
    }

    public r(k.c cVar, boolean z4, d1.g0 g0Var, k kVar) {
        this.f3142a = cVar;
        this.f3143b = z4;
        this.f3144c = g0Var;
        this.f3145d = kVar;
        this.f3148g = g0Var.y();
    }

    private final boolean A() {
        return this.f3143b && this.f3145d.p();
    }

    private final void D(List list, k kVar) {
        if (this.f3145d.o()) {
            return;
        }
        F(this, list, false, false, 6, null);
        int size = list.size();
        for (int size2 = list.size(); size2 < size; size2++) {
            r rVar = (r) list.get(size2);
            if (!rVar.A()) {
                kVar.q(rVar.f3145d);
                rVar.D(list, kVar);
            }
        }
    }

    public static /* synthetic */ List F(r rVar, List list, boolean z4, boolean z5, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            list = new ArrayList();
        }
        if ((i5 & 2) != 0) {
            z4 = false;
        }
        if ((i5 & 4) != 0) {
            z5 = false;
        }
        return rVar.E(list, z4, z5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [x.c] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [x.c] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    private final o0.g a(b1.i iVar) {
        d1.l lVarH;
        r rVarT = t();
        if (rVarT == null) {
            return o0.g.f3821e.a();
        }
        y0 y0VarR0 = rVarT.f3144c.r0();
        int iA = c1.a(8);
        if ((y0VarR0.i() & iA) != 0) {
            loop0: for (k.c cVarK = y0VarR0.k(); cVarK != null; cVarK = cVarK.T0()) {
                if ((cVarK.X0() & iA) != 0) {
                    lVarH = cVarK;
                    ?? cVar = 0;
                    while (lVarH != 0) {
                        if (lVarH instanceof u1) {
                            if (lVarH.v()) {
                                break loop0;
                            }
                        } else if ((lVarH.X0() & iA) != 0 && (lVarH instanceof d1.l)) {
                            k.c cVarX1 = lVarH.x1();
                            int i5 = 0;
                            lVarH = lVarH;
                            cVar = cVar;
                            while (cVarX1 != null) {
                                if ((cVarX1.X0() & iA) != 0) {
                                    i5++;
                                    cVar = cVar;
                                    if (i5 == 1) {
                                        lVarH = cVarX1;
                                    } else {
                                        if (cVar == 0) {
                                            cVar = new x.c(new k.c[16], 0);
                                        }
                                        if (lVarH != 0) {
                                            cVar.b(lVarH);
                                            lVarH = 0;
                                        }
                                        cVar.b(cVarX1);
                                    }
                                }
                                cVarX1 = cVarX1.T0();
                                lVarH = lVarH;
                                cVar = cVar;
                            }
                            if (i5 == 1) {
                            }
                        }
                        lVarH = d1.k.h(cVar);
                    }
                }
                if ((cVarK.S0() & iA) == 0) {
                    break;
                }
            }
            lVarH = 0;
        } else {
            lVarH = 0;
        }
        u1 u1Var = (u1) lVarH;
        a1 a1VarI = u1Var != null ? d1.k.i(u1Var, c1.a(8)) : null;
        return a1VarI == null ? rVarT.a(iVar) : b1.i.c0(a1VarI, iVar, false, 2, null);
    }

    private final void c(List list) {
        f fVarF = s.f(this);
        if (fVarF != null && this.f3145d.p() && !list.isEmpty()) {
            list.add(d(fVarF, new a(fVarF)));
        }
        k kVar = this.f3145d;
        w wVar = w.f3158a;
        if (kVar.d(wVar.d()) && !list.isEmpty() && this.f3145d.p()) {
            List list2 = (List) l.a(this.f3145d, wVar.d());
            String str = list2 != null ? (String) j3.q.H(list2) : null;
            if (str != null) {
                list.add(0, d(null, new b(str)));
            }
        }
    }

    private final r d(f fVar, u3.l lVar) {
        k kVar = new k();
        kVar.s(false);
        kVar.r(false);
        lVar.i(kVar);
        r rVar = new r(new c(lVar), false, new d1.g0(true, fVar != null ? s.g(this) : s.e(this)), kVar);
        rVar.f3146e = true;
        rVar.f3147f = this;
        return rVar;
    }

    private final void e(d1.g0 g0Var, List list, boolean z4) {
        x.c cVarE0 = g0Var.E0();
        Object[] objArr = cVarE0.f5856m;
        int iK = cVarE0.k();
        for (int i5 = 0; i5 < iK; i5++) {
            d1.g0 g0Var2 = (d1.g0) objArr[i5];
            if (g0Var2.w() && (z4 || !g0Var2.x())) {
                if (g0Var2.r0().p(c1.a(8))) {
                    list.add(s.a(g0Var2, this.f3143b));
                } else {
                    e(g0Var2, list, z4);
                }
            }
        }
    }

    private final List g(List list, List list2) {
        F(this, list, false, false, 6, null);
        int size = list.size();
        for (int size2 = list.size(); size2 < size; size2++) {
            r rVar = (r) list.get(size2);
            if (rVar.A()) {
                list2.add(rVar);
            } else if (!rVar.f3145d.o()) {
                rVar.g(list, list2);
            }
        }
        return list2;
    }

    static /* synthetic */ List h(r rVar, List list, List list2, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            list2 = new ArrayList();
        }
        return rVar.g(list, list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r7v14, types: [d1.u1] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r7v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15, types: [x.c] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18, types: [x.c] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    private final u1 i() {
        k.c cVarH;
        Object obj = null;
        if (this.f3145d.p()) {
            y0 y0VarR0 = this.f3144c.r0();
            int iA = c1.a(8);
            if ((y0VarR0.i() & iA) != 0) {
                cVarH = null;
                for (k.c cVarK = y0VarR0.k(); cVarK != null; cVarK = cVarK.T0()) {
                    if ((cVarK.X0() & iA) != 0) {
                        d1.l lVarH = cVarK;
                        ?? cVar = 0;
                        while (lVarH != 0) {
                            if (lVarH instanceof u1) {
                                ?? r7 = (u1) lVarH;
                                if (r7.v()) {
                                    if (r7.E0()) {
                                        return r7;
                                    }
                                    if (cVarH == null) {
                                        cVarH = r7;
                                    }
                                }
                            } else if ((lVarH.X0() & iA) != 0 && (lVarH instanceof d1.l)) {
                                k.c cVarX1 = lVarH.x1();
                                int i5 = 0;
                                lVarH = lVarH;
                                cVar = cVar;
                                while (cVarX1 != null) {
                                    if ((cVarX1.X0() & iA) != 0) {
                                        i5++;
                                        cVar = cVar;
                                        if (i5 == 1) {
                                            lVarH = cVarX1;
                                        } else {
                                            if (cVar == 0) {
                                                cVar = new x.c(new k.c[16], 0);
                                            }
                                            if (lVarH != 0) {
                                                cVar.b(lVarH);
                                                lVarH = 0;
                                            }
                                            cVar.b(cVarX1);
                                        }
                                    }
                                    cVarX1 = cVarX1.T0();
                                    lVarH = lVarH;
                                    cVar = cVar;
                                }
                                if (i5 == 1) {
                                }
                            }
                            lVarH = d1.k.h(cVar);
                        }
                    }
                    if ((cVarK.S0() & iA) == 0) {
                        break;
                    }
                }
                obj = cVarH;
            }
        } else {
            y0 y0VarR02 = this.f3144c.r0();
            int iA2 = c1.a(8);
            if ((y0VarR02.i() & iA2) != 0) {
                loop3: for (k.c cVarK2 = y0VarR02.k(); cVarK2 != null; cVarK2 = cVarK2.T0()) {
                    if ((cVarK2.X0() & iA2) != 0) {
                        cVarH = cVarK2;
                        x.c cVar2 = null;
                        while (cVarH != null) {
                            if (cVarH instanceof u1) {
                                if (((u1) cVarH).v()) {
                                    obj = cVarH;
                                }
                            } else if ((cVarH.X0() & iA2) != 0 && (cVarH instanceof d1.l)) {
                                int i6 = 0;
                                for (k.c cVarX12 = ((d1.l) cVarH).x1(); cVarX12 != null; cVarX12 = cVarX12.T0()) {
                                    if ((cVarX12.X0() & iA2) != 0) {
                                        i6++;
                                        if (i6 == 1) {
                                            cVarH = cVarX12;
                                        } else {
                                            if (cVar2 == null) {
                                                cVar2 = new x.c(new k.c[16], 0);
                                            }
                                            if (cVarH != null) {
                                                cVar2.b(cVarH);
                                                cVarH = null;
                                            }
                                            cVar2.b(cVarX12);
                                        }
                                    }
                                }
                                if (i6 == 1) {
                                }
                            }
                            cVarH = d1.k.h(cVar2);
                        }
                    }
                    if ((cVarK2.S0() & iA2) == 0) {
                        break;
                    }
                }
            }
        }
        return (u1) obj;
    }

    public static /* synthetic */ List o(r rVar, boolean z4, boolean z5, boolean z6, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z4 = !rVar.f3143b;
        }
        if ((i5 & 2) != 0) {
            z5 = false;
        }
        if ((i5 & 4) != 0) {
            z6 = false;
        }
        return rVar.n(z4, z5, z6);
    }

    public final boolean B() {
        a1 a1VarF = f();
        if (a1VarF != null) {
            return a1VarF.u2();
        }
        return false;
    }

    public final boolean C() {
        if (this.f3146e || !v().isEmpty()) {
            return false;
        }
        d1.g0 g0VarX0 = this.f3144c.x0();
        while (true) {
            if (g0VarX0 == null) {
                g0VarX0 = null;
                break;
            }
            k kVarC = g0VarX0.c();
            if (kVarC != null && kVarC.p()) {
                break;
            }
            g0VarX0 = g0VarX0.x0();
        }
        return g0VarX0 == null;
    }

    public final List E(List list, boolean z4, boolean z5) {
        if (this.f3146e) {
            return j3.q.k();
        }
        e(this.f3144c, list, z5);
        if (z4) {
            c(list);
        }
        return list;
    }

    public final r b() {
        return new r(this.f3142a, true, this.f3144c, this.f3145d);
    }

    public final a1 f() {
        a1 a1VarI;
        if (!this.f3146e) {
            u1 u1VarI = i();
            return (u1VarI == null || (a1VarI = d1.k.i(u1VarI, c1.a(8))) == null) ? this.f3144c.X() : a1VarI;
        }
        r rVarT = t();
        if (rVarT != null) {
            return rVarT.f();
        }
        return null;
    }

    public final o0.g j() {
        b1.i iVarS;
        a1 a1VarF = f();
        if (a1VarF != null) {
            if (!a1VarF.w()) {
                a1VarF = null;
            }
            if (a1VarF != null && (iVarS = a1VarF.s()) != null) {
                return a(iVarS);
            }
        }
        return o0.g.f3821e.a();
    }

    public final o0.g k() {
        o0.g gVarB;
        a1 a1VarF = f();
        if (a1VarF != null) {
            if (!a1VarF.w()) {
                a1VarF = null;
            }
            if (a1VarF != null && (gVarB = b1.j.b(a1VarF)) != null) {
                return gVarB;
            }
        }
        return o0.g.f3821e.a();
    }

    public final o0.g l() {
        o0.g gVarC;
        a1 a1VarF = f();
        if (a1VarF != null) {
            if (!a1VarF.w()) {
                a1VarF = null;
            }
            if (a1VarF != null && (gVarC = b1.j.c(a1VarF)) != null) {
                return gVarC;
            }
        }
        return o0.g.f3821e.a();
    }

    public final List m() {
        return o(this, false, false, false, 7, null);
    }

    public final List n(boolean z4, boolean z5, boolean z6) {
        if (!z4 && this.f3145d.o()) {
            return j3.q.k();
        }
        ArrayList arrayList = new ArrayList();
        return A() ? h(this, arrayList, null, 2, null) : E(arrayList, z5, z6);
    }

    public final k p() {
        if (!A()) {
            return this.f3145d;
        }
        k kVarI = this.f3145d.i();
        D(new ArrayList(), kVarI);
        return kVarI;
    }

    public final int q() {
        return this.f3148g;
    }

    public final b1.k r() {
        return this.f3144c;
    }

    public final d1.g0 s() {
        return this.f3144c;
    }

    public final r t() {
        d1.g0 g0VarX0;
        r rVar = this.f3147f;
        if (rVar != null) {
            return rVar;
        }
        if (this.f3143b) {
            g0VarX0 = this.f3144c.x0();
            while (g0VarX0 != null) {
                k kVarC = g0VarX0.c();
                if (kVarC != null && kVarC.p()) {
                    break;
                }
                g0VarX0 = g0VarX0.x0();
            }
            g0VarX0 = null;
        } else {
            g0VarX0 = null;
        }
        if (g0VarX0 == null) {
            g0VarX0 = this.f3144c.x0();
            while (true) {
                if (g0VarX0 == null) {
                    g0VarX0 = null;
                    break;
                }
                if (g0VarX0.r0().p(c1.a(8))) {
                    break;
                }
                g0VarX0 = g0VarX0.x0();
            }
        }
        if (g0VarX0 == null) {
            return null;
        }
        return s.a(g0VarX0, this.f3143b);
    }

    public final long u() {
        a1 a1VarF = f();
        if (a1VarF != null) {
            if (!a1VarF.w()) {
                a1VarF = null;
            }
            if (a1VarF != null) {
                return b1.j.e(a1VarF);
            }
        }
        return o0.f.f3816b.c();
    }

    public final List v() {
        return o(this, false, true, false, 4, null);
    }

    public final long w() {
        a1 a1VarF = f();
        return a1VarF != null ? a1VarF.d0() : y1.q.f6141b.a();
    }

    public final o0.g x() {
        u1 u1VarI = i();
        return u1VarI == null ? this.f3144c.X().V2() : v1.c(u1VarI.X(), v1.a(this.f3145d));
    }

    public final k y() {
        return this.f3145d;
    }

    public final boolean z() {
        return this.f3146e;
    }
}
