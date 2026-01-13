package x0;

import d1.c1;
import d1.q1;
import i0.k;
import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class j extends k {

    /* renamed from: c, reason: collision with root package name */
    private final k.c f5914c;

    /* renamed from: f, reason: collision with root package name */
    private b1.i f5917f;

    /* renamed from: g, reason: collision with root package name */
    private n f5918g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f5919h;

    /* renamed from: d, reason: collision with root package name */
    private final y0.a f5915d = new y0.a();

    /* renamed from: e, reason: collision with root package name */
    private final i.v f5916e = new i.v(2);

    /* renamed from: i, reason: collision with root package name */
    private boolean f5920i = true;

    /* renamed from: j, reason: collision with root package name */
    private boolean f5921j = true;

    public j(k.c cVar) {
        this.f5914c = cVar;
    }

    private final void j() {
        this.f5916e.a();
        this.f5917f = null;
    }

    private final boolean m(n nVar, n nVar2) {
        if (nVar == null || nVar.b().size() != nVar2.b().size()) {
            return true;
        }
        int size = nVar2.b().size();
        for (int i5 = 0; i5 < size; i5++) {
            if (!o0.f.i(((w) nVar.b().get(i5)).f(), ((w) nVar2.b().get(i5)).f())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0259  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10, types: [x.c] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [x.c] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r5v2, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r5v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v3, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object] */
    @Override // x0.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(i.v r46, b1.i r47, x0.d r48, boolean r49) {
        /*
            Method dump skipped, instructions count: 700
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.j.a(i.v, b1.i, x0.d, boolean):boolean");
    }

    @Override // x0.k
    public void b(d dVar) {
        super.b(dVar);
        n nVar = this.f5918g;
        if (nVar == null) {
            return;
        }
        this.f5919h = this.f5920i;
        List listB = nVar.b();
        int size = listB.size();
        for (int i5 = 0; i5 < size; i5++) {
            w wVar = (w) listB.get(i5);
            boolean zG = wVar.g();
            boolean zA = dVar.a(wVar.e());
            boolean z4 = this.f5920i;
            if ((!zG && !zA) || (!zG && !z4)) {
                this.f5915d.g(wVar.e());
            }
        }
        this.f5920i = false;
        this.f5921j = q.i(nVar.d(), q.f5938a.b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r0v3, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [x.c] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [x.c] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // x0.k
    public void d() {
        x.c cVarG = g();
        Object[] objArr = cVarG.f5856m;
        int iK = cVarG.k();
        for (int i5 = 0; i5 < iK; i5++) {
            ((j) objArr[i5]).d();
        }
        d1.l lVarH = this.f5914c;
        int iA = c1.a(16);
        ?? cVar = 0;
        while (lVarH != 0) {
            if (lVarH instanceof q1) {
                ((q1) lVarH).B0();
            } else if ((lVarH.X0() & iA) != 0 && (lVarH instanceof d1.l)) {
                k.c cVarX1 = lVarH.x1();
                int i6 = 0;
                lVarH = lVarH;
                cVar = cVar;
                while (cVarX1 != null) {
                    if ((cVarX1.X0() & iA) != 0) {
                        i6++;
                        cVar = cVar;
                        if (i6 == 1) {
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
                if (i6 == 1) {
                }
            }
            lVarH = d1.k.h(cVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r4v1, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [x.c] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [x.c] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // x0.k
    public boolean e(d dVar) {
        boolean z4 = false;
        z4 = false;
        if (!this.f5916e.f() && this.f5914c.c1()) {
            n nVar = this.f5918g;
            v3.n.b(nVar);
            b1.i iVar = this.f5917f;
            v3.n.b(iVar);
            long jD0 = iVar.d0();
            d1.l lVarH = this.f5914c;
            int iA = c1.a(16);
            ?? cVar = 0;
            while (lVarH != 0) {
                if (lVarH instanceof q1) {
                    ((q1) lVarH).I(nVar, p.f5935o, jD0);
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
            if (this.f5914c.c1()) {
                x.c cVarG = g();
                Object[] objArr = cVarG.f5856m;
                int iK = cVarG.k();
                for (int i6 = 0; i6 < iK; i6++) {
                    ((j) objArr[i6]).e(dVar);
                }
            }
            z4 = true;
        }
        b(dVar);
        j();
        return z4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v3, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r14v4, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r14v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r2v1, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r2v10, types: [x.c] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [x.c] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10, types: [x.c] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [x.c] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // x0.k
    public boolean f(i.v vVar, b1.i iVar, d dVar, boolean z4) {
        if (this.f5916e.f() || !this.f5914c.c1()) {
            return false;
        }
        n nVar = this.f5918g;
        v3.n.b(nVar);
        b1.i iVar2 = this.f5917f;
        v3.n.b(iVar2);
        long jD0 = iVar2.d0();
        d1.l lVarH = this.f5914c;
        int iA = c1.a(16);
        ?? cVar = 0;
        while (lVarH != 0) {
            if (lVarH instanceof q1) {
                ((q1) lVarH).I(nVar, p.f5933m, jD0);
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
        if (this.f5914c.c1()) {
            x.c cVarG = g();
            Object[] objArr = cVarG.f5856m;
            int iK = cVarG.k();
            for (int i6 = 0; i6 < iK; i6++) {
                j jVar = (j) objArr[i6];
                i.v vVar2 = this.f5916e;
                b1.i iVar3 = this.f5917f;
                v3.n.b(iVar3);
                jVar.f(vVar2, iVar3, dVar, z4);
            }
        }
        if (this.f5914c.c1()) {
            d1.l lVarH2 = this.f5914c;
            int iA2 = c1.a(16);
            ?? cVar2 = 0;
            while (lVarH2 != 0) {
                if (lVarH2 instanceof q1) {
                    ((q1) lVarH2).I(nVar, p.f5934n, jD0);
                } else if ((lVarH2.X0() & iA2) != 0 && (lVarH2 instanceof d1.l)) {
                    k.c cVarX12 = lVarH2.x1();
                    int i7 = 0;
                    cVar2 = cVar2;
                    lVarH2 = lVarH2;
                    while (cVarX12 != null) {
                        if ((cVarX12.X0() & iA2) != 0) {
                            i7++;
                            cVar2 = cVar2;
                            if (i7 == 1) {
                                lVarH2 = cVarX12;
                            } else {
                                if (cVar2 == 0) {
                                    cVar2 = new x.c(new k.c[16], 0);
                                }
                                if (lVarH2 != 0) {
                                    cVar2.b(lVarH2);
                                    lVarH2 = 0;
                                }
                                cVar2.b(cVarX12);
                            }
                        }
                        cVarX12 = cVarX12.T0();
                        cVar2 = cVar2;
                        lVarH2 = lVarH2;
                    }
                    if (i7 == 1) {
                    }
                }
                lVarH2 = d1.k.h(cVar2);
            }
        }
        return true;
    }

    @Override // x0.k
    public void h(long j5, i.j0 j0Var) {
        if (this.f5915d.c(j5) && !j0Var.a(this)) {
            this.f5915d.g(j5);
            this.f5916e.i(j5);
        }
        x.c cVarG = g();
        Object[] objArr = cVarG.f5856m;
        int iK = cVarG.k();
        for (int i5 = 0; i5 < iK; i5++) {
            ((j) objArr[i5]).h(j5, j0Var);
        }
    }

    public final k.c k() {
        return this.f5914c;
    }

    public final y0.a l() {
        return this.f5915d;
    }

    public final void n() {
        this.f5920i = true;
    }

    public String toString() {
        return "Node(modifierNode=" + this.f5914c + ", children=" + g() + ", pointerIds=" + this.f5915d + ')';
    }
}
