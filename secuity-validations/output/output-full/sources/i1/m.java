package i1;

import b1.k0;
import b1.k1;
import b1.z1;
import i.f0;
import java.util.ArrayList;
import java.util.List;
import z0.i0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final h0.l f1671a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f1672b;

    /* renamed from: c, reason: collision with root package name */
    public final k0 f1673c;

    /* renamed from: d, reason: collision with root package name */
    public final i f1674d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f1675e;

    /* renamed from: f, reason: collision with root package name */
    public m f1676f;

    /* renamed from: g, reason: collision with root package name */
    public final int f1677g;

    public m(h0.l lVar, boolean z4, k0 k0Var, i iVar) {
        this.f1671a = lVar;
        this.f1672b = z4;
        this.f1673c = k0Var;
        this.f1674d = iVar;
        this.f1677g = k0Var.f406e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [x.e] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [x.e] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public final m0.c a(k1 k1Var) {
        z1 z1VarE;
        m mVarL = l();
        if (mVarL == null) {
            return m0.c.f2136e;
        }
        h0.l lVar = mVarL.f1673c.F.f381f;
        if ((lVar.f1357g & 8) != 0) {
            loop0: while (lVar != null) {
                if ((lVar.f1356f & 8) != 0) {
                    z1VarE = lVar;
                    ?? eVar = 0;
                    while (z1VarE != 0) {
                        if (z1VarE instanceof z1) {
                            if (z1VarE.a()) {
                                break loop0;
                            }
                        } else if ((z1VarE.f1356f & 8) != 0 && (z1VarE instanceof b1.k)) {
                            int i4 = 0;
                            h0.l lVar2 = null;
                            z1VarE = z1VarE;
                            eVar = eVar;
                            while (lVar2 != null) {
                                if ((lVar2.f1356f & 8) != 0) {
                                    i4++;
                                    eVar = eVar;
                                    if (i4 == 1) {
                                        z1VarE = lVar2;
                                    } else {
                                        if (eVar == 0) {
                                            eVar = new x.e(new h0.l[16]);
                                        }
                                        if (z1VarE != 0) {
                                            eVar.b(z1VarE);
                                            z1VarE = 0;
                                        }
                                        eVar.b(lVar2);
                                    }
                                }
                                lVar2 = lVar2.f1359i;
                                z1VarE = z1VarE;
                                eVar = eVar;
                            }
                            if (i4 == 1) {
                            }
                        }
                        z1VarE = b1.l.e(eVar);
                    }
                }
                if ((lVar.f1357g & 8) == 0) {
                    break;
                }
                lVar = lVar.f1359i;
            }
            z1VarE = 0;
        } else {
            z1VarE = 0;
        }
        z1 z1Var = (z1) z1VarE;
        k1 k1VarO = z1Var != null ? b1.l.o(z1Var, 8) : null;
        return k1VarO == null ? mVarL.a(k1Var) : k1VarO.B(k1Var, true);
    }

    public final m b(g gVar, o3.c cVar) {
        i iVar = new i();
        iVar.f1667f = false;
        iVar.f1668g = false;
        cVar.h(iVar);
        m mVar = new m(new l(cVar), false, new k0(this.f1677g + 2000000000, true), iVar);
        mVar.f1675e = true;
        mVar.f1676f = this;
        return mVar;
    }

    public final void c(k0 k0Var, ArrayList arrayList) {
        x.e eVarU = k0Var.u();
        Object[] objArr = eVarU.f3741d;
        int i4 = eVarU.f3743f;
        for (int i5 = 0; i5 < i4; i5++) {
            k0 k0Var2 = (k0) objArr[i5];
            if (k0Var2.F() && !k0Var2.O) {
                if (k0Var2.F.d(8)) {
                    arrayList.add(p.a(k0Var2, this.f1672b));
                } else {
                    c(k0Var2, arrayList);
                }
            }
        }
    }

    public final k1 d() {
        if (!this.f1675e) {
            z1 z1VarF = f();
            return z1VarF != null ? b1.l.o(z1VarF, 8) : this.f1673c.F.f378c;
        }
        m mVarL = l();
        if (mVarL != null) {
            return mVarL.d();
        }
        return null;
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2) {
        p(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            m mVar = (m) arrayList.get(size2);
            if (mVar.n()) {
                arrayList2.add(mVar);
            } else if (!mVar.f1674d.f1668g) {
                mVar.e(arrayList, arrayList2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r6v14, types: [b1.z1] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r6v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15, types: [x.e] */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18, types: [x.e] */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    public final z1 f() {
        h0.l lVarE;
        boolean z4 = this.f1674d.f1667f;
        k0 k0Var = this.f1673c;
        Object obj = null;
        if (z4) {
            h0.l lVar = k0Var.F.f381f;
            if ((lVar.f1357g & 8) != 0) {
                lVarE = null;
                while (lVar != null) {
                    if ((lVar.f1356f & 8) != 0) {
                        ?? E = lVar;
                        ?? eVar = 0;
                        while (E != 0) {
                            if (E instanceof z1) {
                                ?? r6 = (z1) E;
                                if (r6.a()) {
                                    if (r6.y()) {
                                        return r6;
                                    }
                                    if (lVarE == null) {
                                        lVarE = r6;
                                    }
                                }
                            } else if ((E.f1356f & 8) != 0 && (E instanceof b1.k)) {
                                h0.l lVar2 = null;
                                int i4 = 0;
                                E = E;
                                eVar = eVar;
                                while (lVar2 != null) {
                                    if ((lVar2.f1356f & 8) != 0) {
                                        i4++;
                                        eVar = eVar;
                                        if (i4 == 1) {
                                            E = lVar2;
                                        } else {
                                            if (eVar == 0) {
                                                eVar = new x.e(new h0.l[16]);
                                            }
                                            if (E != 0) {
                                                eVar.b(E);
                                                E = 0;
                                            }
                                            eVar.b(lVar2);
                                        }
                                    }
                                    lVar2 = lVar2.f1359i;
                                    E = E;
                                    eVar = eVar;
                                }
                                if (i4 == 1) {
                                }
                            }
                            E = b1.l.e(eVar);
                        }
                    }
                    if ((lVar.f1357g & 8) == 0) {
                        break;
                    }
                    lVar = lVar.f1359i;
                }
                obj = lVarE;
            }
        } else {
            h0.l lVar3 = k0Var.F.f381f;
            if ((lVar3.f1357g & 8) != 0) {
                loop3: while (lVar3 != null) {
                    if ((lVar3.f1356f & 8) != 0) {
                        lVarE = lVar3;
                        x.e eVar2 = null;
                        while (lVarE != null) {
                            if (lVarE instanceof z1) {
                                if (((z1) lVarE).a()) {
                                    obj = lVarE;
                                }
                            } else if ((lVarE.f1356f & 8) != 0 && (lVarE instanceof b1.k)) {
                                int i5 = 0;
                                for (h0.l lVar4 = null; lVar4 != null; lVar4 = lVar4.f1359i) {
                                    if ((lVar4.f1356f & 8) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            lVarE = lVar4;
                                        } else {
                                            if (eVar2 == null) {
                                                eVar2 = new x.e(new h0.l[16]);
                                            }
                                            if (lVarE != null) {
                                                eVar2.b(lVarE);
                                                lVarE = null;
                                            }
                                            eVar2.b(lVar4);
                                        }
                                    }
                                }
                                if (i5 == 1) {
                                }
                            }
                            lVarE = b1.l.e(eVar2);
                        }
                    }
                    if ((lVar3.f1357g & 8) == 0) {
                        break;
                    }
                    lVar3 = lVar3.f1359i;
                }
            }
        }
        return (z1) obj;
    }

    public final m0.c g() {
        k1 k1VarD = d();
        if (k1VarD != null) {
            if (!k1VarD.s0().f1367q) {
                k1VarD = null;
            }
            if (k1VarD != null) {
                return i0.g(k1VarD).B(k1VarD, true);
            }
        }
        return m0.c.f2136e;
    }

    public final m0.c h() {
        k1 k1VarD = d();
        if (k1VarD != null) {
            if (!k1VarD.s0().f1367q) {
                k1VarD = null;
            }
            if (k1VarD != null) {
                return i0.e(k1VarD);
            }
        }
        return m0.c.f2136e;
    }

    public final List i(boolean z4, boolean z5) {
        if (!z4 && this.f1674d.f1668g) {
            return e3.u.f1130d;
        }
        ArrayList arrayList = new ArrayList();
        if (!n()) {
            return p(arrayList, z5);
        }
        ArrayList arrayList2 = new ArrayList();
        e(arrayList, arrayList2);
        return arrayList2;
    }

    public final i k() {
        boolean zN = n();
        i iVar = this.f1674d;
        if (!zN) {
            return iVar;
        }
        i iVarA = iVar.a();
        o(new ArrayList(), iVarA);
        return iVarA;
    }

    public final m l() {
        k0 k0VarR;
        m mVar = this.f1676f;
        if (mVar != null) {
            return mVar;
        }
        k0 k0Var = this.f1673c;
        boolean z4 = this.f1672b;
        if (z4) {
            k0VarR = k0Var.r();
            while (k0VarR != null) {
                i iVarT = k0VarR.t();
                if (iVarT != null && iVarT.f1667f) {
                    break;
                }
                k0VarR = k0VarR.r();
            }
            k0VarR = null;
        } else {
            k0VarR = null;
        }
        if (k0VarR == null) {
            k0 k0VarR2 = k0Var.r();
            while (true) {
                if (k0VarR2 == null) {
                    k0VarR = null;
                    break;
                }
                if (k0VarR2.F.d(8)) {
                    k0VarR = k0VarR2;
                    break;
                }
                k0VarR2 = k0VarR2.r();
            }
        }
        if (k0VarR == null) {
            return null;
        }
        return p.a(k0VarR, z4);
    }

    public final i m() {
        return this.f1674d;
    }

    public final boolean n() {
        return this.f1672b && this.f1674d.f1667f;
    }

    public final void o(ArrayList arrayList, i iVar) {
        if (this.f1674d.f1668g) {
            return;
        }
        p(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            m mVar = (m) arrayList.get(size2);
            if (!mVar.n()) {
                iVar.c(mVar.f1674d);
                mVar.o(arrayList, iVar);
            }
        }
    }

    public final List p(ArrayList arrayList, boolean z4) {
        if (this.f1675e) {
            return e3.u.f1130d;
        }
        c(this.f1673c, arrayList);
        if (z4) {
            i iVar = this.f1674d;
            f0 f0Var = iVar.f1665d;
            Object objG = f0Var.g(r.f1724v);
            if (objG == null) {
                objG = null;
            }
            u uVar = r.f1703a;
            if (f0Var.c(uVar) && !arrayList.isEmpty() && iVar.f1667f) {
                Object objG2 = f0Var.g(uVar);
                if (objG2 == null) {
                    objG2 = null;
                }
                List list = (List) objG2;
                String str = list != null ? (String) e3.m.a0(list) : null;
                if (str != null) {
                    arrayList.add(0, b(null, new b1.a(11, str)));
                }
            }
        }
        return arrayList;
    }
}
