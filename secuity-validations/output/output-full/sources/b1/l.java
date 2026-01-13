package b1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static final o1 f438a = new o1(1);

    /* renamed from: b, reason: collision with root package name */
    public static final w1.d f439b = new w1.d(1.0f, 1.0f);

    public static final long a(float f4, boolean z4, boolean z5) {
        return (((z4 ? 1L : 0L) | (z5 ? 2L : 0L)) & 4294967295L) | (Float.floatToRawIntBits(f4) << 32);
    }

    public static final void b(x.e eVar, h0.l lVar) {
        x.e eVarV = p(lVar).v();
        int i4 = eVarV.f3743f - 1;
        Object[] objArr = eVarV.f3741d;
        if (i4 < objArr.length) {
            while (i4 >= 0) {
                eVar.b(((k0) objArr[i4]).F.f381f);
                i4--;
            }
        }
    }

    public static final int c(r0 r0Var, z0.h hVar) {
        r0 r0VarW = r0Var.W();
        if (r0VarW == null) {
            y0.a.b("Child of " + r0Var + " cannot be null when calculating alignment line");
        }
        if (r0Var.a0().a().containsKey(hVar)) {
            Integer num = (Integer) r0Var.a0().a().get(hVar);
            if (num != null) {
                return num.intValue();
            }
        } else {
            int iV = r0VarW.V(hVar);
            if (iV != Integer.MIN_VALUE) {
                r0VarW.f502l = true;
                r0Var.f503m = true;
                r0Var.g0();
                r0VarW.f502l = false;
                r0Var.f503m = false;
                return iV + ((int) (hVar instanceof z0.h ? r0VarW.c0() & 4294967295L : r0VarW.c0() >> 32));
            }
        }
        return Integer.MIN_VALUE;
    }

    public static final h0.l d(j jVar, int i4) {
        h0.l lVar = ((h0.l) jVar).f1354d.f1359i;
        if (lVar == null || (lVar.f1357g & i4) == 0) {
            return null;
        }
        while (lVar != null) {
            int i5 = lVar.f1356f;
            if ((i5 & 2) != 0) {
                return null;
            }
            if ((i5 & i4) != 0) {
                return lVar;
            }
            lVar = lVar.f1359i;
        }
        return null;
    }

    public static final h0.l e(x.e eVar) {
        int i4;
        if (eVar == null || (i4 = eVar.f3743f) == 0) {
            return null;
        }
        return (h0.l) eVar.k(i4 - 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [h0.l] */
    public static final x f(h0.l lVar) {
        ?? r22;
        if ((lVar.f1356f & 2) != 0) {
            if (lVar instanceof x) {
                return (x) lVar;
            }
            boolean z4 = lVar instanceof k;
            k kVar = lVar;
            if (z4) {
                loop0: while (true) {
                    while (r22 != 0) {
                        if (r22 instanceof x) {
                            return (x) r22;
                        }
                        r22 = (!(r22 instanceof k) || (r22.f1356f & 2) == 0) ? r22.f1359i : 0;
                    }
                    kVar = r22;
                }
            }
        }
        return null;
    }

    public static final int g(long j4, long j5) {
        boolean zL = l(j4);
        if (zL != l(j5)) {
            return zL ? -1 : 1;
        }
        return (Math.min(h(j4), h(j5)) >= 0.0f && k(j4) != k(j5)) ? k(j4) ? -1 : 1 : (int) Math.signum(h(j4) - h(j5));
    }

    public static final float h(long j4) {
        return Float.intBitsToFloat((int) (j4 >> 32));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void i(n nVar) {
        if (((h0.l) nVar).f1354d.f1367q) {
            o(nVar, 1).z0();
        }
    }

    public static final void j(x xVar) {
        p(xVar).B();
    }

    public static final boolean k(long j4) {
        return (j4 & 2) != 0;
    }

    public static final boolean l(long j4) {
        return (j4 & 1) != 0;
    }

    public static final boolean m(k0 k0Var) {
        if (k0Var.f411j == null) {
            return false;
        }
        k0 k0VarR = k0Var.r();
        return (k0VarR != null ? k0VarR.f411j : null) == null || k0Var.G.f455b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void n(h0.l lVar, o3.a aVar) {
        n1 n1Var = lVar.f1360j;
        if (n1Var == null) {
            n1Var = new n1((m1) lVar);
            lVar.f1360j = n1Var;
        }
        ((c1.w) q(lVar)).getSnapshotObserver().a(n1Var, f.f358j, aVar);
    }

    public static final k1 o(j jVar, int i4) {
        k1 k1Var = ((h0.l) jVar).f1354d.f1361k;
        p3.g.b(k1Var);
        if (k1Var.s0() != jVar || !l1.f(i4)) {
            return k1Var;
        }
        k1 k1Var2 = k1Var.f429r;
        p3.g.b(k1Var2);
        return k1Var2;
    }

    public static final k0 p(j jVar) {
        k1 k1Var = ((h0.l) jVar).f1354d.f1361k;
        if (k1Var != null) {
            return k1Var.f428q;
        }
        throw c.d("Cannot obtain node coordinator. Is the Modifier.Node attached?");
    }

    public static final r1 q(j jVar) {
        r1 r1Var = p(jVar).f417p;
        if (r1Var != null) {
            return r1Var;
        }
        throw c.d("This node does not have an owner.");
    }

    public static final r1 r(k0 k0Var) {
        r1 r1Var = k0Var.f417p;
        if (r1Var != null) {
            return r1Var;
        }
        throw c.d("LayoutNode should be attached to an owner");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [b1.e2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v0, types: [o3.c] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [x.e] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [x.e] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public static final void s(e2 e2Var, o3.c cVar) {
        h0.l lVar = (h0.l) e2Var;
        if (!lVar.f1354d.f1367q) {
            y0.a.b("visitSubtreeIf called on an unattached node");
        }
        x.e eVar = new x.e(new h0.l[16]);
        h0.l lVar2 = lVar.f1354d;
        h0.l lVar3 = lVar2.f1359i;
        if (lVar3 == null) {
            b(eVar, lVar2);
        } else {
            eVar.b(lVar3);
        }
        while (true) {
            int i4 = eVar.f3743f;
            if (i4 == 0) {
                return;
            }
            h0.l lVar4 = (h0.l) eVar.k(i4 - 1);
            if ((lVar4.f1357g & 262144) != 0) {
                for (h0.l lVar5 = lVar4; lVar5 != null; lVar5 = lVar5.f1359i) {
                    if ((lVar5.f1356f & 262144) != 0) {
                        ?? E = lVar5;
                        ?? eVar2 = 0;
                        while (E != 0) {
                            if (E instanceof e2) {
                                e2 e2Var2 = (e2) E;
                                d2 d2Var = (p3.g.a(e2Var.h(), e2Var2.h()) && e2Var.getClass() == e2Var2.getClass()) ? (d2) cVar.h(e2Var2) : d2.f336d;
                                if (d2Var == d2.f338f) {
                                    return;
                                }
                                if (d2Var == d2.f337e) {
                                    break;
                                }
                            } else if ((E.f1356f & 262144) != 0 && (E instanceof k)) {
                                int i5 = 0;
                                h0.l lVar6 = null;
                                E = E;
                                eVar2 = eVar2;
                                while (lVar6 != null) {
                                    if ((lVar6.f1356f & 262144) != 0) {
                                        i5++;
                                        eVar2 = eVar2;
                                        if (i5 == 1) {
                                            E = lVar6;
                                        } else {
                                            if (eVar2 == 0) {
                                                eVar2 = new x.e(new h0.l[16]);
                                            }
                                            if (E != 0) {
                                                eVar2.b(E);
                                                E = 0;
                                            }
                                            eVar2.b(lVar6);
                                        }
                                    }
                                    lVar6 = lVar6.f1359i;
                                    E = E;
                                    eVar2 = eVar2;
                                }
                                if (i5 == 1) {
                                }
                            }
                            E = e(eVar2);
                        }
                    }
                }
            }
            b(eVar, lVar4);
        }
    }
}
