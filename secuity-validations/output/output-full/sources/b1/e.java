package b1;

import java.util.HashSet;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e extends h0.l implements x, n, z1, v1, a1.c, w, s1, j {

    /* renamed from: r, reason: collision with root package name */
    public h0.k f340r;

    /* renamed from: s, reason: collision with root package name */
    public HashSet f341s;

    @Override // b1.n
    public final void B() {
        l.i(this);
    }

    @Override // b1.v1
    public final boolean E() {
        p3.g.c(this.f340r, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        throw new ClassCastException();
    }

    @Override // b1.v1
    public final void L(a0.m mVar, v0.f fVar, long j4) {
        p3.g.c(this.f340r, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        throw new ClassCastException();
    }

    @Override // h0.l
    public final void R() {
        Y(true);
    }

    @Override // h0.l
    public final void S() {
        a0();
    }

    public final void Y(boolean z4) {
        if (!this.f1367q) {
            y0.a.b("initializeModifier called on unattached node");
        }
        h0.k kVar = this.f340r;
        if ((this.f1356f & 32) != 0 && (kVar instanceof m.g)) {
            d dVar = new d(this, 0);
            i.b0 b0Var = ((c1.w) l.q(this)).w0;
            if (b0Var.f(dVar) < 0) {
                b0Var.a(dVar);
            }
        }
        if ((this.f1356f & 4) != 0 && !z4) {
            l.o(this, 2).z0();
        }
        if ((this.f1356f & 2) != 0) {
            b2 b2Var = l.p(this).F.f380e;
            p3.g.c(b2Var, "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode");
            if (b2Var.f328r) {
                k1 k1Var = this.f1361k;
                p3.g.b(k1Var);
                ((z) k1Var).S0(this);
                q1 q1Var = k1Var.K;
                if (q1Var != null) {
                    ((c1.w1) q1Var).invalidate();
                }
            }
            if (!z4) {
                l.o(this, 2).z0();
                l.p(this).B();
            }
        }
        if ((this.f1356f & 8) != 0) {
            ((c1.w) l.q(this)).y();
        }
    }

    public final void Z() {
        h0.k kVar = this.f340r;
        y0.a.b("onFocusEvent called on wrong node");
        kVar.getClass();
        throw new ClassCastException();
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [o3.a, p3.h] */
    public final void a0() {
        if (!this.f1367q) {
            y0.a.b("unInitializeModifier called on unattached node");
        }
        h0.k kVar = this.f340r;
        if ((this.f1356f & 32) != 0 && (kVar instanceof m.g)) {
            m.g gVar = (m.g) kVar;
            m.s sVar = (m.s) ((p3.h) m.w.f2130a.f37e).a();
            if (!p3.g.a(sVar, gVar.f2083b)) {
                gVar.f2083b = sVar;
                gVar.f2082a.h(sVar);
            }
        }
        if ((this.f1356f & 8) != 0) {
            ((c1.w) l.q(this)).y();
        }
    }

    @Override // a1.c
    public final a1.a b() {
        return a1.a.f35a;
    }

    public final void b0() {
        if (this.f1367q) {
            this.f341s.clear();
            ((c1.w) l.q(this)).getSnapshotObserver().a(this, f.f354f, new d(this, 1));
        }
    }

    @Override // b1.n
    public final void e(m0 m0Var) {
        p3.g.c(this.f340r, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier");
        throw new ClassCastException();
    }

    @Override // b1.v1
    public final boolean j() {
        p3.g.c(this.f340r, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        throw new ClassCastException();
    }

    @Override // b1.x
    public final z0.a0 n(r0 r0Var, z0.y yVar, long j4) {
        p3.g.c(this.f340r, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        throw new ClassCastException();
    }

    @Override // b1.v1
    public final void p() {
        p3.g.c(this.f340r, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        throw new ClassCastException();
    }

    public final String toString() {
        return this.f340r.toString();
    }

    @Override // b1.s1
    public final boolean w() {
        return this.f1367q;
    }

    @Override // b1.z1
    public final void x(i1.i iVar) {
        int i4;
        h0.k kVar = this.f340r;
        p3.g.c(kVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier");
        i1.i iVar2 = new i1.i();
        int i5 = 0;
        iVar2.f1667f = false;
        t3.c[] cVarArr = i1.t.f1731a;
        i1.u uVar = i1.r.f1714l;
        t3.c cVar = i1.t.f1731a[5];
        Boolean bool = Boolean.TRUE;
        uVar.getClass();
        iVar2.d(uVar, bool);
        p3.g.c(iVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration");
        i.f0 f0Var = iVar.f1665d;
        if (iVar2.f1667f) {
            iVar.f1667f = true;
        }
        if (iVar2.f1668g) {
            iVar.f1668g = true;
        }
        i.f0 f0Var2 = iVar2.f1665d;
        Object[] objArr = f0Var2.f1500b;
        Object[] objArr2 = f0Var2.f1501c;
        long[] jArr = f0Var2.f1499a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i6 = 0;
        while (true) {
            long j4 = jArr[i6];
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i7 = 8;
                int i8 = 8 - ((~(i6 - length)) >>> 31);
                int i9 = i5;
                while (i9 < i8) {
                    if ((255 & j4) < 128) {
                        int i10 = (i6 << 3) + i9;
                        Object obj = objArr[i10];
                        Object obj2 = objArr2[i10];
                        i1.u uVar2 = (i1.u) obj;
                        if (!f0Var.b(uVar2)) {
                            f0Var.l(uVar2, obj2);
                        } else if (obj2 instanceof i1.a) {
                            Object objG = f0Var.g(uVar2);
                            p3.g.c(objG, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                            i1.a aVar = (i1.a) objG;
                            i4 = i7;
                            String str = aVar.f1630a;
                            if (str == null) {
                                str = ((i1.a) obj2).f1630a;
                            }
                            d3.c cVar2 = aVar.f1631b;
                            if (cVar2 == null) {
                                cVar2 = ((i1.a) obj2).f1631b;
                            }
                            f0Var.l(uVar2, new i1.a(str, cVar2));
                        }
                        i4 = i7;
                    } else {
                        i4 = i7;
                    }
                    j4 >>= i4;
                    i9++;
                    i7 = i4;
                }
                if (i8 != i7) {
                    return;
                }
            }
            if (i6 == length) {
                return;
            }
            i6++;
            i5 = 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [o3.a, p3.h] */
    /* JADX WARN: Type inference failed for: r2v10, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [x.e] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [x.e] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // a1.c
    public final Object z(a1.d dVar) {
        g1 g1Var;
        this.f341s.add(dVar);
        if (!this.f1354d.f1367q) {
            y0.a.b("visitAncestors called on an unattached node");
        }
        h0.l lVar = this.f1354d.f1358h;
        k0 k0VarP = l.p(this);
        while (k0VarP != null) {
            if ((k0VarP.F.f381f.f1357g & 32) != 0) {
                while (lVar != null) {
                    if ((lVar.f1356f & 32) != 0) {
                        ?? E = lVar;
                        ?? eVar = 0;
                        while (E != 0) {
                            if (E instanceof a1.c) {
                                a1.c cVar = (a1.c) E;
                                if (cVar.b().a()) {
                                    cVar.b().b();
                                    throw null;
                                }
                            } else if ((E.f1356f & 32) != 0 && (E instanceof k)) {
                                int i4 = 0;
                                h0.l lVar2 = null;
                                E = E;
                                eVar = eVar;
                                while (lVar2 != null) {
                                    if ((lVar2.f1356f & 32) != 0) {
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
                            E = l.e(eVar);
                        }
                    }
                    lVar = lVar.f1358h;
                }
            }
            k0VarP = k0VarP.r();
            lVar = (k0VarP == null || (g1Var = k0VarP.F) == null) ? null : g1Var.f380e;
        }
        return ((p3.h) dVar.f37e).a();
    }

    @Override // b1.j
    public final void c() {
    }

    @Override // b1.w
    public final void K(z0.m mVar) {
    }

    @Override // b1.w
    public final void k(long j4) {
    }
}
