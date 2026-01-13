package d1;

import i0.k;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class i0 implements r0.f, r0.c {

    /* renamed from: m, reason: collision with root package name */
    private final r0.a f1694m;

    /* renamed from: n, reason: collision with root package name */
    private r f1695n;

    public i0(r0.a aVar) {
        this.f1694m = aVar;
    }

    @Override // r0.f
    public void D0(long j5, long j6, long j7, long j8, r0.g gVar, float f5, p0.y0 y0Var, int i5) {
        this.f1694m.D0(j5, j6, j7, j8, gVar, f5, y0Var, i5);
    }

    @Override // r0.f
    public void E(long j5, long j6, long j7, float f5, r0.g gVar, p0.y0 y0Var, int i5) {
        this.f1694m.E(j5, j6, j7, f5, gVar, y0Var, i5);
    }

    @Override // y1.d
    public long F0(float f5) {
        return this.f1694m.F0(f5);
    }

    @Override // r0.f
    public void H(p0.m1 m1Var, p0.o0 o0Var, float f5, r0.g gVar, p0.y0 y0Var, int i5) {
        this.f1694m.H(m1Var, o0Var, f5, gVar, y0Var, i5);
    }

    @Override // r0.f
    public void H0(p0.o0 o0Var, long j5, long j6, long j7, float f5, r0.g gVar, p0.y0 y0Var, int i5) {
        this.f1694m.H0(o0Var, j5, j6, j7, f5, gVar, y0Var, i5);
    }

    @Override // y1.k
    public float J() {
        return this.f1694m.J();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v5, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [x.c] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [x.c] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // r0.c
    public void J0() {
        p0.q0 q0VarN = a0().n();
        r rVar = this.f1695n;
        if (rVar == null) {
            a1.a.c("Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer.");
            throw new i3.f();
        }
        l lVarB = j0.b(rVar);
        if (lVarB == 0) {
            a1 a1VarI = k.i(rVar, c1.a(4));
            if (a1VarI.g2() == rVar.X()) {
                a1VarI = a1VarI.h2();
                v3.n.b(a1VarI);
            }
            a1VarI.F2(q0VarN, a0().r());
            return;
        }
        int iA = c1.a(4);
        ?? cVar = 0;
        while (lVarB != 0) {
            if (lVarB instanceof r) {
                w((r) lVarB, q0VarN, a0().r());
            } else if ((lVarB.X0() & iA) != 0 && (lVarB instanceof l)) {
                k.c cVarX1 = lVarB.x1();
                int i5 = 0;
                lVarB = lVarB;
                cVar = cVar;
                while (cVarX1 != null) {
                    if ((cVarX1.X0() & iA) != 0) {
                        i5++;
                        cVar = cVar;
                        if (i5 == 1) {
                            lVarB = cVarX1;
                        } else {
                            if (cVar == 0) {
                                cVar = new x.c(new k.c[16], 0);
                            }
                            if (lVarB != 0) {
                                cVar.b(lVarB);
                                lVarB = 0;
                            }
                            cVar.b(cVarX1);
                        }
                    }
                    cVarX1 = cVarX1.T0();
                    lVarB = lVarB;
                    cVar = cVar;
                }
                if (i5 == 1) {
                }
            }
            lVarB = k.h(cVar);
        }
    }

    @Override // y1.d
    public float K0(int i5) {
        return this.f1694m.K0(i5);
    }

    @Override // y1.d
    public float M0(float f5) {
        return this.f1694m.M0(f5);
    }

    @Override // y1.k
    public long R(float f5) {
        return this.f1694m.R(f5);
    }

    @Override // r0.f
    public void R0(p0.m1 m1Var, long j5, float f5, r0.g gVar, p0.y0 y0Var, int i5) {
        this.f1694m.R0(m1Var, j5, f5, gVar, y0Var, i5);
    }

    @Override // y1.d
    public float S(float f5) {
        return this.f1694m.S(f5);
    }

    @Override // r0.f
    public r0.d a0() {
        return this.f1694m.a0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [x.c] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [x.c] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public final void d(p0.q0 q0Var, long j5, a1 a1Var, k.c cVar, s0.c cVar2) {
        int iA = c1.a(4);
        l lVarH = cVar;
        ?? cVar3 = 0;
        while (lVarH != 0) {
            if (lVarH instanceof r) {
                v(q0Var, j5, a1Var, lVarH, cVar2);
            } else if ((lVarH.X0() & iA) != 0 && (lVarH instanceof l)) {
                k.c cVarX1 = lVarH.x1();
                int i5 = 0;
                lVarH = lVarH;
                cVar3 = cVar3;
                while (cVarX1 != null) {
                    if ((cVarX1.X0() & iA) != 0) {
                        i5++;
                        cVar3 = cVar3;
                        if (i5 == 1) {
                            lVarH = cVarX1;
                        } else {
                            if (cVar3 == 0) {
                                cVar3 = new x.c(new k.c[16], 0);
                            }
                            if (lVarH != 0) {
                                cVar3.b(lVarH);
                                lVarH = 0;
                            }
                            cVar3.b(cVarX1);
                        }
                    }
                    cVarX1 = cVarX1.T0();
                    lVarH = lVarH;
                    cVar3 = cVar3;
                }
                if (i5 == 1) {
                }
            }
            lVarH = k.h(cVar3);
        }
    }

    @Override // r0.f
    public void e0(p0.o0 o0Var, long j5, long j6, float f5, r0.g gVar, p0.y0 y0Var, int i5) {
        this.f1694m.e0(o0Var, j5, j6, f5, gVar, y0Var, i5);
    }

    @Override // y1.k
    public float g0(long j5) {
        return this.f1694m.g0(j5);
    }

    @Override // y1.d
    public float getDensity() {
        return this.f1694m.getDensity();
    }

    @Override // r0.f
    public y1.s getLayoutDirection() {
        return this.f1694m.getLayoutDirection();
    }

    @Override // r0.f
    public long m() {
        return this.f1694m.m();
    }

    @Override // y1.d
    public int o0(float f5) {
        return this.f1694m.o0(f5);
    }

    @Override // y1.d
    public long t0(long j5) {
        return this.f1694m.t0(j5);
    }

    public final void v(p0.q0 q0Var, long j5, a1 a1Var, r rVar, s0.c cVar) {
        r rVar2 = this.f1695n;
        this.f1695n = rVar;
        r0.a aVar = this.f1694m;
        y1.s layoutDirection = a1Var.getLayoutDirection();
        y1.d density = aVar.a0().getDensity();
        y1.s layoutDirection2 = aVar.a0().getLayoutDirection();
        p0.q0 q0VarN = aVar.a0().n();
        long jM = aVar.a0().m();
        s0.c cVarR = aVar.a0().r();
        r0.d dVarA0 = aVar.a0();
        dVarA0.b(a1Var);
        dVarA0.a(layoutDirection);
        dVarA0.o(q0Var);
        dVarA0.q(j5);
        dVarA0.s(cVar);
        q0Var.i();
        try {
            rVar.F(this);
            q0Var.h();
            r0.d dVarA02 = aVar.a0();
            dVarA02.b(density);
            dVarA02.a(layoutDirection2);
            dVarA02.o(q0VarN);
            dVarA02.q(jM);
            dVarA02.s(cVarR);
            this.f1695n = rVar2;
        } catch (Throwable th) {
            q0Var.h();
            r0.d dVarA03 = aVar.a0();
            dVarA03.b(density);
            dVarA03.a(layoutDirection2);
            dVarA03.o(q0VarN);
            dVarA03.q(jM);
            dVarA03.s(cVarR);
            throw th;
        }
    }

    public final void w(r rVar, p0.q0 q0Var, s0.c cVar) {
        a1 a1VarI = k.i(rVar, c1.a(4));
        a1VarI.e1().j0().v(q0Var, y1.r.c(a1VarI.d0()), a1VarI, rVar, cVar);
    }

    @Override // y1.d
    public float x0(long j5) {
        return this.f1694m.x0(j5);
    }

    public /* synthetic */ i0(r0.a aVar, int i5, v3.h hVar) {
        this((i5 & 1) != 0 ? new r0.a() : aVar);
    }
}
