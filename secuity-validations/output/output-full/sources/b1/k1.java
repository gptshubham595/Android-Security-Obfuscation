package b1;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.view.ViewParent;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.Map;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class k1 extends r0 implements z0.y, z0.m, s1 {
    public static final n0.w L;
    public static final v M;
    public static final h1 N;
    public static final h1 O;
    public i.a0 A;
    public float C;
    public m0.a D;
    public v E;
    public q0.b F;
    public n0.j G;
    public i1 H;
    public boolean J;
    public q1 K;

    /* renamed from: q, reason: collision with root package name */
    public final k0 f428q;

    /* renamed from: r, reason: collision with root package name */
    public k1 f429r;

    /* renamed from: s, reason: collision with root package name */
    public k1 f430s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f431t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f432u;

    /* renamed from: v, reason: collision with root package name */
    public o3.c f433v;

    /* renamed from: w, reason: collision with root package name */
    public w1.c f434w;

    /* renamed from: x, reason: collision with root package name */
    public w1.i f435x;

    /* renamed from: z, reason: collision with root package name */
    public z0.a0 f437z;

    /* renamed from: y, reason: collision with root package name */
    public float f436y = 0.8f;
    public long B = 0;
    public final j1 I = new j1(this, 1);

    static {
        n0.w wVar = new n0.w();
        wVar.f2284e = 1.0f;
        wVar.f2285f = 1.0f;
        wVar.f2286g = 1.0f;
        long j4 = n0.o.f2274a;
        wVar.f2288i = j4;
        wVar.f2289j = j4;
        wVar.f2290k = 8.0f;
        wVar.f2291l = n0.a0.f2250a;
        wVar.f2292m = n0.v.f2279a;
        wVar.f2294o = 9205357640488583168L;
        wVar.f2295p = new w1.d(1.0f, 1.0f);
        wVar.f2296q = w1.i.f3639d;
        wVar.f2297r = 3;
        L = wVar;
        M = new v();
        N = new h1(0);
        O = new h1(1);
    }

    public k1(k0 k0Var) {
        this.f428q = k0Var;
        this.f434w = k0Var.f426y;
        this.f435x = k0Var.f427z;
    }

    public final boolean A0() {
        if (this.K != null && this.f436y <= 0.0f) {
            return true;
        }
        k1 k1Var = this.f430s;
        if (k1Var != null) {
            return k1Var.A0();
        }
        return false;
    }

    @Override // z0.m
    public final m0.c B(z0.m mVar, boolean z4) {
        k1 k1Var;
        if (!s0().f1367q) {
            y0.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        if (!mVar.m()) {
            y0.a.b("LayoutCoordinates " + mVar + " is not attached!");
        }
        z0.x xVar = mVar instanceof z0.x ? (z0.x) mVar : null;
        if (xVar == null || (k1Var = xVar.f3966d.f507q) == null) {
            k1Var = (k1) mVar;
        }
        k1Var.D0();
        k1 k1VarO0 = o0(k1Var);
        m0.a aVar = this.D;
        if (aVar == null) {
            aVar = new m0.a();
            this.D = aVar;
        }
        aVar.f2131a = 0.0f;
        aVar.f2132b = 0.0f;
        aVar.f2133c = (int) (mVar.x() >> 32);
        aVar.f2134d = (int) (mVar.x() & 4294967295L);
        while (k1Var != k1VarO0) {
            k1Var.K0(aVar, z4, false);
            if (aVar.b()) {
                return m0.c.f2136e;
            }
            k1Var = k1Var.f430s;
            p3.g.b(k1Var);
        }
        h0(k1VarO0, aVar, z4);
        return new m0.c(aVar.f2131a, aVar.f2132b, aVar.f2133c, aVar.f2134d);
    }

    public final long B0(z0.m mVar, long j4) {
        k1 k1Var;
        boolean z4 = mVar instanceof z0.x;
        if (z4) {
            z0.x xVar = (z0.x) mVar;
            xVar.f3966d.f507q.D0();
            return xVar.c(this, j4 ^ (-9223372034707292160L)) ^ (-9223372034707292160L);
        }
        z0.x xVar2 = z4 ? (z0.x) mVar : null;
        if (xVar2 == null || (k1Var = xVar2.f3966d.f507q) == null) {
            p3.g.c(mVar, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
            k1Var = (k1) mVar;
        }
        k1Var.D0();
        k1 k1VarO0 = o0(k1Var);
        while (k1Var != k1VarO0) {
            j4 = k1Var.N0(j4);
            k1Var = k1Var.f430s;
            p3.g.b(k1Var);
        }
        return i0(k1VarO0, j4);
    }

    public final long C0(long j4) {
        if (!s0().f1367q) {
            y0.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        D0();
        for (k1 k1Var = this; k1Var != null; k1Var = k1Var.f430s) {
            j4 = k1Var.N0(j4);
        }
        return j4;
    }

    public final void D0() {
        this.f428q.G.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r7v7, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [x.e] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [x.e] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void E0() {
        h0.l lVarS0;
        boolean zF = l1.f(128);
        h0.l lVarU0 = u0(zF);
        if (lVarU0 == null || (lVarU0.f1354d.f1357g & 128) == 0) {
            return;
        }
        f0.h hVar = (f0.h) f0.p.f1208b.o();
        o3.c cVarE = hVar != null ? hVar.e() : null;
        f0.h hVarF = f0.v.f(hVar);
        try {
            if (!zF) {
                lVarS0 = s0().f1358h;
                if (lVarS0 == null) {
                }
            }
            lVarS0 = s0();
            for (h0.l lVarU02 = u0(zF); lVarU02 != null; lVarU02 = lVarU02.f1359i) {
                if ((lVarU02.f1357g & 128) == 0) {
                    break;
                }
                if ((lVarU02.f1356f & 128) != 0) {
                    k kVarE = lVarU02;
                    ?? eVar = 0;
                    while (kVarE != 0) {
                        if (kVarE instanceof w) {
                            ((w) kVarE).k(this.f3855f);
                        } else if ((kVarE.f1356f & 128) != 0 && (kVarE instanceof k)) {
                            k kVar = kVarE;
                            int i4 = 0;
                            h0.l lVar = null;
                            kVarE = kVarE;
                            eVar = eVar;
                            while (lVar != null) {
                                if ((lVar.f1356f & 128) != 0) {
                                    i4++;
                                    eVar = eVar;
                                    if (i4 == 1) {
                                        kVarE = lVar;
                                    } else {
                                        if (eVar == 0) {
                                            eVar = new x.e(new h0.l[16]);
                                        }
                                        if (kVarE != 0) {
                                            eVar.b(kVarE);
                                            kVarE = 0;
                                        }
                                        eVar.b(lVar);
                                    }
                                }
                                lVar = lVar.f1359i;
                                kVarE = kVarE;
                                eVar = eVar;
                            }
                            if (i4 == 1) {
                            }
                        }
                        kVarE = l.e(eVar);
                    }
                }
                if (lVarU02 == lVarS0) {
                    break;
                }
            }
        } finally {
            f0.v.i(hVar, hVarF, cVarE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [x.e] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [x.e] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final void F0() {
        boolean zF = l1.f(128);
        h0.l lVarS0 = s0();
        if (!zF && (lVarS0 = lVarS0.f1358h) == null) {
            return;
        }
        for (h0.l lVarU0 = u0(zF); lVarU0 != null && (lVarU0.f1357g & 128) != 0; lVarU0 = lVarU0.f1359i) {
            if ((lVarU0.f1356f & 128) != 0) {
                ?? E = lVarU0;
                ?? eVar = 0;
                while (E != 0) {
                    if (E instanceof w) {
                        ((w) E).K(this);
                    } else if ((E.f1356f & 128) != 0 && (E instanceof k)) {
                        int i4 = 0;
                        h0.l lVar = null;
                        E = E;
                        eVar = eVar;
                        while (lVar != null) {
                            if ((lVar.f1356f & 128) != 0) {
                                i4++;
                                eVar = eVar;
                                if (i4 == 1) {
                                    E = lVar;
                                } else {
                                    if (eVar == 0) {
                                        eVar = new x.e(new h0.l[16]);
                                    }
                                    if (E != 0) {
                                        eVar.b(E);
                                        E = 0;
                                    }
                                    eVar.b(lVar);
                                }
                            }
                            lVar = lVar.f1359i;
                            E = E;
                            eVar = eVar;
                        }
                        if (i4 == 1) {
                        }
                    }
                    E = l.e(eVar);
                }
            }
            if (lVarU0 == lVarS0) {
                return;
            }
        }
    }

    public final void G0() {
        this.f431t = true;
        this.I.a();
        L0();
        if (o1.b.j(this.B, 0L)) {
            return;
        }
        this.f428q.K();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ca A[PHI: r8
      0x01ca: PHI (r8v6 x.e) = (r8v1 x.e), (r8v1 x.e), (r8v8 x.e) binds: [B:53:0x018f, B:55:0x0193, B:69:0x01c3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r4v29, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17, types: [x.e] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20, types: [x.e] */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19, types: [h0.l, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v25 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void H0(h0.l r22, b1.h1 r23, long r24, b1.q r26, int r27, boolean r28, float r29, boolean r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 830
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.k1.H0(h0.l, b1.h1, long, b1.q, int, boolean, float, boolean):void");
    }

    public abstract void I0(n0.j jVar, q0.b bVar);

    public final void J0(long j4, float f4, o3.c cVar) {
        P0(cVar, false);
        boolean zJ = o1.b.j(this.B, j4);
        k0 k0Var = this.f428q;
        if (!zJ) {
            ((c1.w) l.r(k0Var)).H(-4.0f);
            this.B = j4;
            k0Var.G.f469p.U();
            q1 q1Var = this.K;
            if (q1Var != null) {
                ((c1.w1) q1Var).d(j4);
            } else {
                k1 k1Var = this.f430s;
                if (k1Var != null) {
                    k1Var.z0();
                }
            }
            k0Var.K();
            r0.e0(this);
            r1 r1Var = k0Var.f417p;
            if (r1Var != null) {
                ((c1.w) r1Var).v(k0Var);
            }
        }
        this.C = f4;
        if (!this.f503m) {
            U(a0());
        }
        if (this == k0Var.F.f379d) {
            ((c1.w) l.r(k0Var)).getRectManager().g(k0Var, !k0Var.G.f469p.f314n);
        }
    }

    public final void K0(m0.a aVar, boolean z4, boolean z5) {
        q1 q1Var = this.K;
        if (q1Var != null) {
            if (this.f432u) {
                if (z5) {
                    long jR0 = r0();
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jR0 >> 32)) / 2.0f;
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jR0 & 4294967295L)) / 2.0f;
                    long j4 = this.f3855f;
                    aVar.a(-fIntBitsToFloat, -fIntBitsToFloat2, ((int) (j4 >> 32)) + fIntBitsToFloat, ((int) (j4 & 4294967295L)) + fIntBitsToFloat2);
                } else if (z4) {
                    long j5 = this.f3855f;
                    aVar.a(0.0f, 0.0f, (int) (j5 >> 32), (int) (j5 & 4294967295L));
                }
                if (aVar.b()) {
                    return;
                }
            }
            c1.w1 w1Var = (c1.w1) q1Var;
            float[] fArrB = w1Var.b();
            if (!w1Var.f946v) {
                if (fArrB == null) {
                    aVar.f2131a = 0.0f;
                    aVar.f2132b = 0.0f;
                    aVar.f2133c = 0.0f;
                    aVar.f2134d = 0.0f;
                } else {
                    n0.v.j(fArrB, aVar);
                }
            }
        }
        long j6 = this.B;
        float f4 = (int) (j6 >> 32);
        aVar.f2131a += f4;
        aVar.f2133c += f4;
        float f5 = (int) (j6 & 4294967295L);
        aVar.f2132b += f5;
        aVar.f2134d += f5;
    }

    public final void L0() {
        if (this.K != null) {
            P0(null, false);
            this.f428q.R(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [x.e] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [x.e] */
    public final void M0(z0.a0 a0Var) {
        k1 k1Var;
        z0.a0 a0Var2 = this.f437z;
        if (a0Var != a0Var2) {
            this.f437z = a0Var;
            k0 k0Var = this.f428q;
            int i4 = 0;
            if (a0Var2 == null || a0Var.c() != a0Var2.c() || a0Var.d() != a0Var2.d()) {
                int iC = a0Var.c();
                int iD = a0Var.d();
                q1 q1Var = this.K;
                if (q1Var != null) {
                    ((c1.w1) q1Var).e((iC << 32) | (iD & 4294967295L));
                } else if (k0Var.G() && (k1Var = this.f430s) != null) {
                    k1Var.z0();
                }
                P((iD & 4294967295L) | (iC << 32));
                if (this.f433v != null) {
                    Q0(false);
                }
                boolean zF = l1.f(4);
                h0.l lVarS0 = s0();
                if (zF || (lVarS0 = lVarS0.f1358h) != null) {
                    for (h0.l lVarU0 = u0(zF); lVarU0 != null && (lVarU0.f1357g & 4) != 0; lVarU0 = lVarU0.f1359i) {
                        if ((lVarU0.f1356f & 4) != 0) {
                            ?? E = lVarU0;
                            ?? eVar = 0;
                            while (E != 0) {
                                if (E instanceof n) {
                                    ((n) E).B();
                                } else if ((E.f1356f & 4) != 0 && (E instanceof k)) {
                                    int i5 = 0;
                                    h0.l lVar = null;
                                    E = E;
                                    eVar = eVar;
                                    while (lVar != null) {
                                        if ((lVar.f1356f & 4) != 0) {
                                            i5++;
                                            eVar = eVar;
                                            if (i5 == 1) {
                                                E = lVar;
                                            } else {
                                                if (eVar == 0) {
                                                    eVar = new x.e(new h0.l[16]);
                                                }
                                                if (E != 0) {
                                                    eVar.b(E);
                                                    E = 0;
                                                }
                                                eVar.b(lVar);
                                            }
                                        }
                                        lVar = lVar.f1359i;
                                        E = E;
                                        eVar = eVar;
                                    }
                                    if (i5 == 1) {
                                    }
                                }
                                E = l.e(eVar);
                            }
                        }
                        if (lVarU0 == lVarS0) {
                            break;
                        }
                    }
                }
                r1 r1Var = k0Var.f417p;
                if (r1Var != null) {
                    ((c1.w) r1Var).v(k0Var);
                }
            }
            i.a0 a0Var3 = this.A;
            if ((a0Var3 == null || a0Var3.f1463e == 0) && a0Var.a().isEmpty()) {
                return;
            }
            i.a0 a0Var4 = this.A;
            Map mapA = a0Var.a();
            if (a0Var4 != null && a0Var4.f1463e == mapA.size()) {
                Object[] objArr = a0Var4.f1460b;
                int[] iArr = a0Var4.f1461c;
                long[] jArr = a0Var4.f1459a;
                int length = jArr.length - 2;
                if (length < 0) {
                    return;
                }
                int i6 = 0;
                loop0: while (true) {
                    long j4 = jArr[i6];
                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        for (int i8 = i4; i8 < i7; i8++) {
                            if ((255 & j4) < 128) {
                                int i9 = (i6 << 3) + i8;
                                Object obj = objArr[i9];
                                int i10 = iArr[i9];
                                Integer num = (Integer) mapA.get((z0.h) obj);
                                if (num == null || num.intValue() != i10) {
                                    break loop0;
                                }
                            }
                            j4 >>= 8;
                        }
                        if (i7 != 8) {
                            return;
                        }
                    }
                    if (i6 == length) {
                        return;
                    }
                    i6++;
                    i4 = 0;
                }
            }
            k0Var.G.f469p.f323w.f();
            i.a0 a0Var5 = this.A;
            if (a0Var5 == null) {
                i.a0 a0Var6 = i.j0.f1541a;
                a0Var5 = new i.a0();
                this.A = a0Var5;
            }
            a0Var5.a();
            for (Map.Entry entry : a0Var.a().entrySet()) {
                a0Var5.h(((Number) entry.getValue()).intValue(), entry.getKey());
            }
        }
    }

    public final long N0(long j4) {
        q1 q1Var = this.K;
        if (q1Var != null) {
            j4 = ((c1.w1) q1Var).c(j4, false);
        }
        long j5 = this.B;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j4 >> 32)) + ((int) (j5 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j4 & 4294967295L)) + ((int) (j5 & 4294967295L));
        return (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    public final m0.c O0() {
        if (s0().f1367q) {
            z0.m mVarG = z0.i0.g(this);
            m0.a aVar = this.D;
            if (aVar == null) {
                aVar = new m0.a();
                this.D = aVar;
            }
            long jJ0 = j0(r0());
            int i4 = (int) (jJ0 >> 32);
            aVar.f2131a = -Float.intBitsToFloat(i4);
            int i5 = (int) (jJ0 & 4294967295L);
            aVar.f2132b = -Float.intBitsToFloat(i5);
            aVar.f2133c = Float.intBitsToFloat(i4) + L();
            aVar.f2134d = Float.intBitsToFloat(i5) + K();
            k1 k1Var = this;
            while (k1Var != mVarG) {
                k1Var.K0(aVar, false, true);
                if (!aVar.b()) {
                    k1Var = k1Var.f430s;
                    p3.g.b(k1Var);
                }
            }
            return new m0.c(aVar.f2131a, aVar.f2132b, aVar.f2133c, aVar.f2134d);
        }
        return m0.c.f2136e;
    }

    public final void P0(o3.c cVar, boolean z4) {
        r1 r1Var;
        x.e eVar;
        Reference referencePoll;
        i1 i1Var;
        x.e eVar2;
        Reference referencePoll2;
        Object obj;
        k0 k0Var = this.f428q;
        boolean z5 = (!z4 && this.f433v == cVar && p3.g.a(this.f434w, k0Var.f426y) && this.f435x == k0Var.f427z) ? false : true;
        this.f434w = k0Var.f426y;
        this.f435x = k0Var.f427z;
        boolean zF = k0Var.F();
        j1 j1Var = this.I;
        if (!zF || cVar == null) {
            this.f433v = null;
            q1 q1Var = this.K;
            if (q1Var != null) {
                c1.w1 w1Var = (c1.w1) q1Var;
                c1.w wVar = w1Var.f930f;
                if (!n0.v.h(w1Var.b())) {
                    k0Var.K();
                }
                w1Var.f931g = null;
                w1Var.f932h = null;
                w1Var.f934j = true;
                if (w1Var.f937m) {
                    w1Var.f937m = false;
                    wVar.t(w1Var, false);
                }
                n0.n nVar = w1Var.f929e;
                if (nVar != null) {
                    nVar.b(w1Var.f928d);
                    d1 d1Var = wVar.f908v0;
                    do {
                        ReferenceQueue referenceQueue = (ReferenceQueue) d1Var.f335f;
                        eVar = (x.e) d1Var.f334e;
                        referencePoll = referenceQueue.poll();
                        if (referencePoll != null) {
                            eVar.j(referencePoll);
                        }
                    } while (referencePoll != null);
                    eVar.b(new WeakReference(w1Var, (ReferenceQueue) d1Var.f335f));
                    wVar.A.remove(w1Var);
                }
                k0Var.J = true;
                j1Var.a();
                if (s0().f1367q && k0Var.G() && (r1Var = k0Var.f417p) != null) {
                    ((c1.w) r1Var).v(k0Var);
                }
            }
            this.K = null;
            this.J = false;
            return;
        }
        this.f433v = cVar;
        if (this.K != null) {
            if (z5 && Q0(true)) {
                k0Var.K();
                ((c1.w) l.r(k0Var)).getRectManager().f(k0Var);
                return;
            }
            return;
        }
        r1 r1VarR = l.r(k0Var);
        i1 i1Var2 = this.H;
        if (i1Var2 == null) {
            i1 i1Var3 = new i1(0, this, new j1(this, 0));
            this.H = i1Var3;
            i1Var = i1Var3;
        } else {
            i1Var = i1Var2;
        }
        c1.w wVar2 = (c1.w) r1VarR;
        d1 d1Var2 = wVar2.f908v0;
        do {
            ReferenceQueue referenceQueue2 = (ReferenceQueue) d1Var2.f335f;
            eVar2 = (x.e) d1Var2.f334e;
            referencePoll2 = referenceQueue2.poll();
            if (referencePoll2 != null) {
                eVar2.j(referencePoll2);
            }
        } while (referencePoll2 != null);
        while (true) {
            int i4 = eVar2.f3743f;
            if (i4 == 0) {
                obj = null;
                break;
            } else {
                obj = ((Reference) eVar2.k(i4 - 1)).get();
                if (obj != null) {
                    break;
                }
            }
        }
        q1 w1Var2 = (q1) obj;
        if (w1Var2 != null) {
            c1.w1 w1Var3 = (c1.w1) w1Var2;
            n0.n nVar2 = w1Var3.f929e;
            if (nVar2 == null) {
                throw c.d("currently reuse is only supported when we manage the layer lifecycle");
            }
            if (!w1Var3.f928d.f2561s) {
                y0.a.a("layer should have been released before reuse");
            }
            w1Var3.f928d = nVar2.a();
            w1Var3.f934j = false;
            w1Var3.f931g = i1Var;
            w1Var3.f932h = j1Var;
            w1Var3.f944t = false;
            w1Var3.f945u = false;
            w1Var3.f946v = true;
            n0.v.k(w1Var3.f935k);
            float[] fArr = w1Var3.f936l;
            if (fArr != null) {
                n0.v.k(fArr);
            }
            w1Var3.f942r = n0.a0.f2250a;
            w1Var3.f947w = false;
            long j4 = Integer.MAX_VALUE;
            w1Var3.f933i = (j4 & 4294967295L) | (j4 << 32);
            w1Var3.f943s = null;
            w1Var3.f941q = 0;
        } else {
            w1Var2 = new c1.w1(wVar2.getGraphicsContext().a(), wVar2.getGraphicsContext(), wVar2, i1Var, j1Var);
        }
        c1.w1 w1Var4 = (c1.w1) w1Var2;
        w1Var4.e(this.f3855f);
        w1Var4.d(this.B);
        this.K = w1Var2;
        Q0(true);
        k0Var.J = true;
        j1Var.a();
    }

    public final boolean Q0(boolean z4) {
        int i4;
        v vVar;
        v vVar2;
        long j4;
        boolean z5;
        r1 r1Var;
        o3.a aVar;
        o3.a aVar2;
        q1 q1Var = this.K;
        if (q1Var == null) {
            if (this.f433v == null) {
                return false;
            }
            y0.a.b("null layer with a non-null layerBlock");
            return false;
        }
        o3.c cVar = this.f433v;
        if (cVar == null) {
            throw c.d("updateLayerParameters requires a non-null layerBlock");
        }
        n0.w wVar = L;
        if (wVar.f2284e != 1.0f) {
            wVar.f2283d |= 1;
            wVar.f2284e = 1.0f;
        }
        if (wVar.f2285f != 1.0f) {
            wVar.f2283d |= 2;
            wVar.f2285f = 1.0f;
        }
        if (wVar.f2286g != 1.0f) {
            wVar.f2283d |= 4;
            wVar.f2286g = 1.0f;
        }
        if (wVar.f2287h != 0.0f) {
            wVar.f2283d |= 32;
            wVar.f2287h = 0.0f;
        }
        long j5 = n0.o.f2274a;
        if (!n0.l.c(wVar.f2288i, j5)) {
            wVar.f2283d |= 64;
            wVar.f2288i = j5;
        }
        if (!n0.l.c(wVar.f2289j, j5)) {
            wVar.f2283d |= 128;
            wVar.f2289j = j5;
        }
        if (wVar.f2290k != 8.0f) {
            wVar.f2283d |= 2048;
            wVar.f2290k = 8.0f;
        }
        long j6 = n0.a0.f2250a;
        if (wVar.f2291l != j6) {
            wVar.f2283d |= 4096;
            wVar.f2291l = j6;
        }
        n0.y yVar = wVar.f2292m;
        n0.u uVar = n0.v.f2279a;
        if (!p3.g.a(yVar, uVar)) {
            wVar.f2283d |= 8192;
            wVar.f2292m = uVar;
        }
        if (wVar.f2293n) {
            wVar.f2283d |= 16384;
            wVar.f2293n = false;
        }
        if (wVar.f2297r != 3) {
            wVar.f2283d |= 524288;
            wVar.f2297r = 3;
        }
        wVar.f2294o = 9205357640488583168L;
        wVar.f2298s = null;
        wVar.f2283d = 0;
        k0 k0Var = this.f428q;
        wVar.f2295p = k0Var.f426y;
        wVar.f2296q = k0Var.f427z;
        wVar.f2294o = o1.b.z(this.f3855f);
        ((c1.w) l.r(k0Var)).getSnapshotObserver().a(this, f.f357i, new i0(1, cVar));
        v vVar3 = this.E;
        if (vVar3 == null) {
            vVar3 = new v();
            this.E = vVar3;
        }
        v vVar4 = M;
        vVar4.getClass();
        vVar4.f536a = vVar3.f536a;
        vVar4.f537b = vVar3.f537b;
        vVar4.f538c = vVar3.f538c;
        vVar4.f539d = vVar3.f539d;
        float f4 = wVar.f2284e;
        vVar3.f536a = f4;
        vVar3.f537b = wVar.f2285f;
        vVar3.f538c = wVar.f2290k;
        long j7 = wVar.f2291l;
        vVar3.f539d = j7;
        c1.w1 w1Var = (c1.w1) q1Var;
        c1.w wVar2 = w1Var.f930f;
        int i5 = w1Var.f941q | wVar.f2283d;
        w1Var.f939o = wVar.f2296q;
        w1Var.f938n = wVar.f2295p;
        int i6 = i5 & 4096;
        if (i6 != 0) {
            w1Var.f942r = j7;
        }
        if ((i5 & 1) != 0) {
            q0.d dVar = w1Var.f928d.f2543a;
            if (dVar.h() != f4) {
                dVar.A(f4);
            }
        }
        if ((i5 & 2) != 0) {
            q0.b bVar = w1Var.f928d;
            float f5 = wVar.f2285f;
            q0.d dVar2 = bVar.f2543a;
            if (dVar2.y() != f5) {
                dVar2.i(f5);
            }
        }
        if ((i5 & 4) != 0) {
            q0.b bVar2 = w1Var.f928d;
            float f6 = wVar.f2286g;
            q0.d dVar3 = bVar2.f2543a;
            if (dVar3.a() != f6) {
                dVar3.g(f6);
            }
        }
        if ((i5 & 8) != 0) {
            q0.d dVar4 = w1Var.f928d.f2543a;
            if (dVar4.I() != 0.0f) {
                dVar4.J();
            }
        }
        if ((i5 & 16) != 0) {
            q0.d dVar5 = w1Var.f928d.f2543a;
            if (dVar5.n() != 0.0f) {
                dVar5.o();
            }
        }
        if ((i5 & 32) != 0) {
            q0.b bVar3 = w1Var.f928d;
            float f7 = wVar.f2287h;
            q0.d dVar6 = bVar3.f2543a;
            if (dVar6.v() != f7) {
                dVar6.m(f7);
                bVar3.f2549g = true;
                bVar3.a();
            }
            if (wVar.f2287h > 0.0f && !w1Var.f947w && (aVar2 = w1Var.f932h) != null) {
                aVar2.a();
            }
        }
        if ((i5 & 64) != 0) {
            q0.b bVar4 = w1Var.f928d;
            long j8 = wVar.f2288i;
            q0.d dVar7 = bVar4.f2543a;
            i4 = i6;
            if (!n0.l.c(j8, dVar7.G())) {
                dVar7.t(j8);
            }
        } else {
            i4 = i6;
        }
        if ((i5 & 128) != 0) {
            q0.b bVar5 = w1Var.f928d;
            long j9 = wVar.f2289j;
            q0.d dVar8 = bVar5.f2543a;
            vVar = vVar4;
            if (!n0.l.c(j9, dVar8.s())) {
                dVar8.f(j9);
            }
        } else {
            vVar = vVar4;
        }
        if ((i5 & 1024) != 0) {
            q0.d dVar9 = w1Var.f928d.f2543a;
            if (dVar9.D() != 0.0f) {
                dVar9.e();
            }
        }
        if ((i5 & 256) != 0) {
            q0.d dVar10 = w1Var.f928d.f2543a;
            if (dVar10.M() != 0.0f) {
                dVar10.b();
            }
        }
        if ((i5 & 512) != 0) {
            q0.d dVar11 = w1Var.f928d.f2543a;
            if (dVar11.q() != 0.0f) {
                dVar11.r();
            }
        }
        if ((i5 & 2048) != 0) {
            q0.b bVar6 = w1Var.f928d;
            float f8 = wVar.f2290k;
            q0.d dVar12 = bVar6.f2543a;
            if (dVar12.C() != f8) {
                dVar12.u(f8);
            }
        }
        if (i4 != 0) {
            long j10 = w1Var.f942r;
            if (j10 == j6) {
                q0.b bVar7 = w1Var.f928d;
                if (!m0.b.a(bVar7.f2564v, 9205357640488583168L)) {
                    bVar7.f2564v = 9205357640488583168L;
                    bVar7.f2543a.F(9205357640488583168L);
                }
                vVar2 = vVar;
                j4 = 4294967295L;
            } else {
                q0.b bVar8 = w1Var.f928d;
                j4 = 4294967295L;
                float fA = n0.a0.a(j10) * ((int) (w1Var.f933i >> 32));
                float fB = n0.a0.b(w1Var.f942r) * ((int) (w1Var.f933i & 4294967295L));
                long jFloatToRawIntBits = Float.floatToRawIntBits(fA);
                vVar2 = vVar;
                long jFloatToRawIntBits2 = (jFloatToRawIntBits << 32) | (Float.floatToRawIntBits(fB) & 4294967295L);
                if (!m0.b.a(bVar8.f2564v, jFloatToRawIntBits2)) {
                    bVar8.f2564v = jFloatToRawIntBits2;
                    bVar8.f2543a.F(jFloatToRawIntBits2);
                }
            }
        } else {
            vVar2 = vVar;
            j4 = 4294967295L;
        }
        if ((i5 & 16384) != 0) {
            q0.b bVar9 = w1Var.f928d;
            boolean z6 = wVar.f2293n;
            if (bVar9.f2565w != z6) {
                bVar9.f2565w = z6;
                bVar9.f2549g = true;
                bVar9.a();
            }
        }
        if ((131072 & i5) != 0) {
            q0.d dVar13 = w1Var.f928d.f2543a;
        }
        if ((262144 & i5) != 0) {
            q0.d dVar14 = w1Var.f928d.f2543a;
            if (!p3.g.a(dVar14.c(), null)) {
                dVar14.z();
            }
        }
        if ((i5 & 524288) != 0) {
            q0.b bVar10 = w1Var.f928d;
            int i7 = wVar.f2297r;
            q0.d dVar15 = bVar10.f2543a;
            if (dVar15.E() != i7) {
                dVar15.B(i7);
            }
        }
        if ((32768 & i5) != 0) {
            q0.d dVar16 = w1Var.f928d.f2543a;
            if (dVar16.L() != 0) {
                dVar16.d(0);
            }
        }
        if ((i5 & 7963) != 0) {
            w1Var.f944t = true;
            w1Var.f945u = true;
        }
        if (p3.g.a(w1Var.f943s, wVar.f2298s)) {
            z5 = false;
        } else {
            n0.t tVar = wVar.f2298s;
            w1Var.f943s = tVar;
            if (tVar != null) {
                q0.b bVar11 = w1Var.f928d;
                if (tVar instanceof n0.r) {
                    m0.c cVar2 = ((n0.r) tVar).f2276a;
                    float f9 = cVar2.f2137a;
                    float f10 = cVar2.f2138b;
                    bVar11.e((Float.floatToRawIntBits(f9) << 32) | (Float.floatToRawIntBits(f10) & j4), (Float.floatToRawIntBits(cVar2.f2139c - f9) << 32) | (Float.floatToRawIntBits(cVar2.f2140d - f10) & j4), 0.0f);
                } else if (tVar instanceof n0.q) {
                    n0.g gVar = ((n0.q) tVar).f2275a;
                    bVar11.f2553k = null;
                    bVar11.f2551i = 9205357640488583168L;
                    bVar11.f2550h = 0L;
                    bVar11.f2552j = 0.0f;
                    bVar11.f2549g = true;
                    bVar11.f2556n = false;
                    bVar11.f2554l = gVar;
                    bVar11.a();
                } else {
                    if (!(tVar instanceof n0.s)) {
                        throw new d3.d();
                    }
                    n0.s sVar = (n0.s) tVar;
                    n0.g gVar2 = sVar.f2278b;
                    if (gVar2 != null) {
                        bVar11.f2553k = null;
                        bVar11.f2551i = 9205357640488583168L;
                        bVar11.f2550h = 0L;
                        bVar11.f2552j = 0.0f;
                        bVar11.f2549g = true;
                        bVar11.f2556n = false;
                        bVar11.f2554l = gVar2;
                        bVar11.a();
                    } else {
                        bVar11.e((Float.floatToRawIntBits(r6.f2141a) << 32) | (Float.floatToRawIntBits(r6.f2142b) & j4), (Float.floatToRawIntBits(r6.b()) << 32) | (Float.floatToRawIntBits(r6.a()) & j4), Float.intBitsToFloat((int) (sVar.f2277a.f2148h >> 32)));
                    }
                }
                if ((tVar instanceof n0.q) && Build.VERSION.SDK_INT < 33 && (aVar = w1Var.f932h) != null) {
                    aVar.a();
                }
            }
            z5 = true;
        }
        w1Var.f941q = wVar.f2283d;
        if (i5 != 0 || z5) {
            if (Build.VERSION.SDK_INT >= 26) {
                ViewParent parent = wVar2.getParent();
                if (parent != null) {
                    parent.onDescendantInvalidated(wVar2, wVar2);
                }
            } else {
                wVar2.invalidate();
            }
            if (wVar2.f881i) {
                wVar2.H(0.0f);
            }
        }
        boolean z7 = this.f432u;
        boolean z8 = wVar.f2293n;
        this.f432u = z8;
        this.f436y = wVar.f2286g;
        boolean z9 = vVar2.f536a == vVar3.f536a && vVar2.f537b == vVar3.f537b && vVar2.f538c == vVar3.f538c && vVar2.f539d == vVar3.f539d;
        boolean z10 = !z9;
        if (z4 && ((!z9 || z7 != z8) && (r1Var = k0Var.f417p) != null)) {
            ((c1.w) r1Var).v(k0Var);
        }
        return z10;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0180  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean R0(long r26) {
        /*
            Method dump skipped, instructions count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.k1.R0(long):boolean");
    }

    @Override // b1.r0
    public final r0 W() {
        return this.f429r;
    }

    @Override // b1.r0
    public final boolean Y() {
        return this.f437z != null;
    }

    @Override // b1.r0
    public final k0 Z() {
        return this.f428q;
    }

    @Override // b1.r0
    public final z0.a0 a0() {
        z0.a0 a0Var = this.f437z;
        if (a0Var != null) {
            return a0Var;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier");
    }

    @Override // z0.m
    public final long b(long j4) {
        if (!s0().f1367q) {
            y0.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return ((c1.w) l.r(this.f428q)).r(C0(j4));
    }

    @Override // b1.r0
    public final r0 b0() {
        return this.f430s;
    }

    @Override // b1.r0
    public final long c0() {
        return this.B;
    }

    @Override // b1.r0
    public final void g0() {
        O(this.B, this.C, this.f433v);
    }

    @Override // z0.b0
    public final w1.i getLayoutDirection() {
        return this.f428q.f427z;
    }

    public final void h0(k1 k1Var, m0.a aVar, boolean z4) {
        if (k1Var == this) {
            return;
        }
        k1 k1Var2 = this.f430s;
        if (k1Var2 != null) {
            k1Var2.h0(k1Var, aVar, z4);
        }
        long j4 = this.B;
        float f4 = (int) (j4 >> 32);
        aVar.f2131a -= f4;
        aVar.f2133c -= f4;
        float f5 = (int) (j4 & 4294967295L);
        aVar.f2132b -= f5;
        aVar.f2134d -= f5;
        q1 q1Var = this.K;
        if (q1Var != null) {
            c1.w1 w1Var = (c1.w1) q1Var;
            float[] fArrA = w1Var.a();
            if (!w1Var.f946v) {
                if (fArrA == null) {
                    aVar.f2131a = 0.0f;
                    aVar.f2132b = 0.0f;
                    aVar.f2133c = 0.0f;
                    aVar.f2134d = 0.0f;
                } else {
                    n0.v.j(fArrA, aVar);
                }
            }
            if (this.f432u && z4) {
                long j5 = this.f3855f;
                aVar.a(0.0f, 0.0f, (int) (j5 >> 32), (int) (j5 & 4294967295L));
            }
        }
    }

    @Override // w1.c
    public final float i() {
        return this.f428q.f426y.i();
    }

    public final long i0(k1 k1Var, long j4) {
        if (k1Var == this) {
            return j4;
        }
        k1 k1Var2 = this.f430s;
        return (k1Var2 == null || p3.g.a(k1Var, k1Var2)) ? p0(j4) : p0(k1Var2.i0(k1Var, j4));
    }

    public final long j0(long j4) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j4 >> 32)) - L();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j4 & 4294967295L)) - K();
        float fMax = Math.max(0.0f, fIntBitsToFloat / 2.0f);
        float fMax2 = Math.max(0.0f, fIntBitsToFloat2 / 2.0f);
        return (Float.floatToRawIntBits(fMax2) & 4294967295L) | (Float.floatToRawIntBits(fMax) << 32);
    }

    @Override // z0.m
    public final long k(long j4) {
        long jC0 = C0(j4);
        c1.w wVar = (c1.w) l.r(this.f428q);
        wVar.z();
        return n0.v.i(wVar.T, jC0);
    }

    public final float k0(long j4, long j5) {
        if (L() >= Float.intBitsToFloat((int) (j5 >> 32)) && K() >= Float.intBitsToFloat((int) (j5 & 4294967295L))) {
            return Float.POSITIVE_INFINITY;
        }
        long jJ0 = j0(j5);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jJ0 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jJ0 & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j4 >> 32));
        float fMax = Math.max(0.0f, fIntBitsToFloat3 < 0.0f ? -fIntBitsToFloat3 : fIntBitsToFloat3 - L());
        long jFloatToRawIntBits = (Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (j4 & 4294967295L)) < 0.0f ? -r9 : r9 - K())) & 4294967295L) | (Float.floatToRawIntBits(fMax) << 32);
        if (fIntBitsToFloat > 0.0f || fIntBitsToFloat2 > 0.0f) {
            int i4 = (int) (jFloatToRawIntBits >> 32);
            if (Float.intBitsToFloat(i4) <= fIntBitsToFloat) {
                int i5 = (int) (jFloatToRawIntBits & 4294967295L);
                if (Float.intBitsToFloat(i5) <= fIntBitsToFloat2) {
                    float fIntBitsToFloat4 = Float.intBitsToFloat(i4);
                    float fIntBitsToFloat5 = Float.intBitsToFloat(i5);
                    return (fIntBitsToFloat5 * fIntBitsToFloat5) + (fIntBitsToFloat4 * fIntBitsToFloat4);
                }
            }
        }
        return Float.POSITIVE_INFINITY;
    }

    @Override // w1.c
    public final float l() {
        return this.f428q.f426y.l();
    }

    public final void l0(n0.j jVar, q0.b bVar) {
        q0.d dVar;
        Canvas canvas;
        Canvas canvas2;
        boolean z4;
        boolean z5;
        boolean z6;
        float f4;
        q1 q1Var = this.K;
        if (q1Var == null) {
            long j4 = this.B;
            float f5 = (int) (j4 >> 32);
            float f6 = (int) (j4 & 4294967295L);
            jVar.i(f5, f6);
            m0(jVar, bVar);
            jVar.i(-f5, -f6);
            return;
        }
        c1.w1 w1Var = (c1.w1) q1Var;
        p0.b bVar2 = w1Var.f940p;
        w1Var.f();
        w1Var.f947w = w1Var.f928d.f2543a.v() > 0.0f;
        m mVar = bVar2.f2497e;
        m mVar2 = bVar2.f2497e;
        mVar.w(jVar);
        mVar.f450b = bVar;
        q0.b bVar3 = w1Var.f928d;
        n0.j jVarP = mVar2.p();
        q0.b bVar4 = (q0.b) mVar2.f450b;
        q0.d dVar2 = bVar3.f2543a;
        if (bVar3.f2561s) {
            return;
        }
        bVar3.a();
        if (!dVar2.w()) {
            try {
                bVar3.f2543a.j(bVar3.f2544b, bVar3.f2545c, bVar3, bVar3.f2547e);
            } catch (Throwable unused) {
            }
        }
        boolean z7 = dVar2.v() > 0.0f;
        if (z7) {
            jVarP.f();
        }
        Canvas canvasA = n0.b.a(jVarP);
        boolean zIsHardwareAccelerated = canvasA.isHardwareAccelerated();
        if (zIsHardwareAccelerated) {
            dVar = dVar2;
            canvas = canvasA;
        } else {
            long j5 = bVar3.f2562t;
            float f7 = (int) (j5 >> 32);
            float f8 = (int) (j5 & 4294967295L);
            dVar = dVar2;
            long j6 = bVar3.f2563u;
            float f9 = ((int) (j6 >> 32)) + f7;
            float f10 = f8 + ((int) (j6 & 4294967295L));
            float fA = dVar.a();
            n0.v vVarC = dVar.c();
            int iE = dVar.E();
            if (fA < 1.0f || iE != 3 || dVar.L() == 1) {
                f0.a0 a0VarE = bVar3.f2558p;
                if (a0VarE == null) {
                    a0VarE = n0.v.e();
                    bVar3.f2558p = a0VarE;
                }
                ((Paint) a0VarE.f1141b).setAlpha((int) Math.rint(fA * 255.0f));
                a0VarE.b(iE);
                a0VarE.c(vVarC);
                f4 = f7;
                canvasA.saveLayer(f4, f8, f9, f10, (Paint) a0VarE.f1141b);
            } else {
                canvasA.save();
                f4 = f7;
            }
            canvas = canvasA;
            canvas.translate(f4, f8);
            canvas.concat(dVar.k());
        }
        boolean z8 = !zIsHardwareAccelerated && bVar3.f2565w;
        if (z8) {
            jVarP.b();
            n0.t tVarD = bVar3.d();
            if (tVarD instanceof n0.r) {
                m0.c cVar = ((n0.r) tVarD).f2276a;
                jVarP.h(cVar.f2137a, cVar.f2138b, cVar.f2139c, cVar.f2140d, 1);
            } else if (tVarD instanceof n0.s) {
                n0.g gVarA = bVar3.f2555m;
                if (gVarA != null) {
                    gVarA.f2262a.rewind();
                } else {
                    gVarA = n0.h.a();
                    bVar3.f2555m = gVarA;
                }
                n0.g.a(gVarA, ((n0.s) tVarD).f2277a);
                jVarP.g(gVarA);
            } else {
                if (!(tVarD instanceof n0.q)) {
                    throw new d3.d();
                }
                jVarP.g(((n0.q) tVarD).f2275a);
            }
        }
        if (bVar4 != null) {
            n0.e eVar = bVar4.f2560r;
            if (!eVar.f2255a) {
                n0.p.a("Only add dependencies during a tracking");
            }
            i.g0 g0Var = (i.g0) eVar.f2258d;
            if (g0Var != null) {
                g0Var.a(bVar3);
            } else if (((q0.b) eVar.f2256b) != null) {
                int i4 = i.n0.f1554a;
                i.g0 g0Var2 = new i.g0();
                q0.b bVar5 = (q0.b) eVar.f2256b;
                p3.g.b(bVar5);
                g0Var2.a(bVar5);
                g0Var2.a(bVar3);
                eVar.f2258d = g0Var2;
                eVar.f2256b = null;
            } else {
                eVar.f2256b = bVar3;
            }
            i.g0 g0Var3 = (i.g0) eVar.f2259e;
            if (g0Var3 != null) {
                z6 = !g0Var3.k(bVar3);
            } else if (((q0.b) eVar.f2257c) != bVar3) {
                z6 = true;
            } else {
                eVar.f2257c = null;
                z6 = false;
            }
            if (z6) {
                bVar3.f2559q++;
            }
        }
        if (n0.b.a(jVarP).isHardwareAccelerated()) {
            q0.d dVar3 = dVar;
            canvas2 = canvas;
            z4 = z8;
            z5 = z7;
            dVar3.l(jVarP);
        } else {
            p0.b bVar6 = bVar3.f2557o;
            if (bVar6 == null) {
                bVar6 = new p0.b();
                bVar3.f2557o = bVar6;
            }
            m mVar3 = bVar6.f2497e;
            w1.c cVar2 = bVar3.f2544b;
            w1.i iVar = bVar3.f2545c;
            long jZ = o1.b.z(bVar3.f2563u);
            p0.a aVar = ((p0.b) mVar3.f451c).f2496d;
            w1.c cVar3 = aVar.f2492a;
            w1.i iVar2 = aVar.f2493b;
            n0.j jVarP2 = mVar3.p();
            canvas2 = canvas;
            z4 = z8;
            long jQ = mVar3.q();
            z5 = z7;
            q0.b bVar7 = (q0.b) mVar3.f450b;
            mVar3.x(cVar2);
            mVar3.y(iVar);
            mVar3.w(jVarP);
            mVar3.z(jZ);
            mVar3.f450b = bVar3;
            jVarP.b();
            try {
                bVar3.c(bVar6);
            } finally {
                jVarP.a();
                mVar3.x(cVar3);
                mVar3.y(iVar2);
                mVar3.w(jVarP2);
                mVar3.z(jQ);
                mVar3.f450b = bVar7;
            }
        }
        if (z4) {
            jVarP.a();
        }
        if (z5) {
            jVarP.c();
        }
        if (zIsHardwareAccelerated) {
            return;
        }
        canvas2.restore();
    }

    @Override // z0.m
    public final boolean m() {
        return s0().f1367q;
    }

    public final void m0(n0.j jVar, q0.b bVar) {
        n0.j jVar2;
        q0.b bVar2;
        h0.l lVarT0 = t0(4);
        if (lVarT0 == null) {
            I0(jVar, bVar);
            return;
        }
        k0 k0Var = this.f428q;
        k0Var.getClass();
        m0 sharedDrawScope = ((c1.w) l.r(k0Var)).getSharedDrawScope();
        long jZ = o1.b.z(this.f3855f);
        sharedDrawScope.getClass();
        x.e eVar = null;
        while (lVarT0 != null) {
            if (lVarT0 instanceof n) {
                jVar2 = jVar;
                bVar2 = bVar;
                sharedDrawScope.a(jVar2, jZ, this, (n) lVarT0, bVar2);
            } else {
                jVar2 = jVar;
                bVar2 = bVar;
                if ((lVarT0.f1356f & 4) != 0 && (lVarT0 instanceof k)) {
                    int i4 = 0;
                    for (h0.l lVar = null; lVar != null; lVar = lVar.f1359i) {
                        if ((lVar.f1356f & 4) != 0) {
                            i4++;
                            if (i4 == 1) {
                                lVarT0 = lVar;
                            } else {
                                if (eVar == null) {
                                    eVar = new x.e(new h0.l[16]);
                                }
                                if (lVarT0 != null) {
                                    eVar.b(lVarT0);
                                    lVarT0 = null;
                                }
                                eVar.b(lVar);
                            }
                        }
                    }
                    if (i4 == 1) {
                    }
                }
                jVar = jVar2;
                bVar = bVar2;
            }
            lVarT0 = l.e(eVar);
            jVar = jVar2;
            bVar = bVar2;
        }
    }

    @Override // z0.y
    public final Object n() {
        k0 k0Var = this.f428q;
        if (k0Var.F.d(64)) {
            s0();
            for (h0.l lVar = k0Var.F.f380e; lVar != null; lVar = lVar.f1358h) {
                if ((lVar.f1356f & 64) != 0) {
                    h0.l lVarE = lVar;
                    x.e eVar = null;
                    while (lVarE != null) {
                        if (lVarE instanceof e) {
                            p3.g.c(((e) lVarE).f340r, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier");
                            throw new ClassCastException();
                        }
                        if ((lVarE.f1356f & 64) != 0 && (lVarE instanceof k)) {
                            int i4 = 0;
                            for (h0.l lVar2 = null; lVar2 != null; lVar2 = lVar2.f1359i) {
                                if ((lVar2.f1356f & 64) != 0) {
                                    i4++;
                                    if (i4 == 1) {
                                        lVarE = lVar2;
                                    } else {
                                        if (eVar == null) {
                                            eVar = new x.e(new h0.l[16]);
                                        }
                                        if (lVarE != null) {
                                            eVar.b(lVarE);
                                            lVarE = null;
                                        }
                                        eVar.b(lVar2);
                                    }
                                }
                            }
                            if (i4 == 1) {
                            }
                        }
                        lVarE = l.e(eVar);
                    }
                }
            }
        }
        return null;
    }

    public abstract void n0();

    public final k1 o0(k1 k1Var) {
        k0 k0VarR = k1Var.f428q;
        k0 k0Var = this.f428q;
        if (k0VarR == k0Var) {
            h0.l lVarS0 = k1Var.s0();
            h0.l lVarS02 = s0();
            if (!lVarS02.f1354d.f1367q) {
                y0.a.b("visitLocalAncestors called on an unattached node");
            }
            for (h0.l lVar = lVarS02.f1354d.f1358h; lVar != null; lVar = lVar.f1358h) {
                if ((lVar.f1356f & 2) != 0 && lVar == lVarS0) {
                    return k1Var;
                }
            }
            return this;
        }
        while (k0VarR.f418q > k0Var.f418q) {
            k0VarR = k0VarR.r();
            p3.g.b(k0VarR);
        }
        k0 k0VarR2 = k0Var;
        while (k0VarR2.f418q > k0VarR.f418q) {
            k0VarR2 = k0VarR2.r();
            p3.g.b(k0VarR2);
        }
        while (k0VarR != k0VarR2) {
            k0VarR = k0VarR.r();
            k0VarR2 = k0VarR2.r();
            if (k0VarR == null || k0VarR2 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        if (k0VarR2 != k0Var) {
            if (k0VarR != k1Var.f428q) {
                return k0VarR.F.f378c;
            }
            return k1Var;
        }
        return this;
    }

    public final long p0(long j4) {
        long j5 = this.B;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j4 >> 32)) - ((int) (j5 >> 32));
        long jFloatToRawIntBits = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j4 & 4294967295L)) - ((int) (j5 & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
        q1 q1Var = this.K;
        return q1Var != null ? ((c1.w1) q1Var).c(jFloatToRawIntBits, true) : jFloatToRawIntBits;
    }

    @Override // z0.m
    public final z0.m q() {
        if (!s0().f1367q) {
            y0.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        D0();
        return this.f428q.F.f379d.f430s;
    }

    public abstract s0 q0();

    public final long r0() {
        return this.f434w.r(this.f428q.A.a());
    }

    public abstract h0.l s0();

    public final h0.l t0(int i4) {
        boolean zF = l1.f(i4);
        h0.l lVarS0 = s0();
        if (!zF && (lVarS0 = lVarS0.f1358h) == null) {
            return null;
        }
        for (h0.l lVarU0 = u0(zF); lVarU0 != null && (lVarU0.f1357g & i4) != 0; lVarU0 = lVarU0.f1359i) {
            if ((lVarU0.f1356f & i4) != 0) {
                return lVarU0;
            }
            if (lVarU0 == lVarS0) {
                return null;
            }
        }
        return null;
    }

    public final h0.l u0(boolean z4) {
        h0.l lVarS0;
        g1 g1Var = this.f428q.F;
        if (g1Var.f379d == this) {
            return g1Var.f381f;
        }
        if (!z4) {
            k1 k1Var = this.f430s;
            if (k1Var != null) {
                return k1Var.s0();
            }
            return null;
        }
        k1 k1Var2 = this.f430s;
        if (k1Var2 == null || (lVarS0 = k1Var2.s0()) == null) {
            return null;
        }
        return lVarS0.f1359i;
    }

    public final void v0(h0.l lVar, h1 h1Var, long j4, q qVar, int i4, boolean z4) {
        if (lVar == null) {
            y0(h1Var, j4, qVar, i4, z4);
            return;
        }
        int i5 = qVar.f492f;
        i.b0 b0Var = qVar.f490d;
        qVar.b(i5 + 1, b0Var.f1471b);
        qVar.f492f++;
        b0Var.a(lVar);
        qVar.f491e.a(l.a(-1.0f, z4, false));
        v0(l.d(lVar, h1Var.b()), h1Var, j4, qVar, i4, z4);
        qVar.f492f = i5;
    }

    @Override // b1.s1
    public final boolean w() {
        return (this.K == null || this.f431t || !this.f428q.F()) ? false : true;
    }

    public final void w0(h0.l lVar, h1 h1Var, long j4, q qVar, int i4, boolean z4, float f4) {
        if (lVar == null) {
            y0(h1Var, j4, qVar, i4, z4);
            return;
        }
        int i5 = qVar.f492f;
        i.b0 b0Var = qVar.f490d;
        qVar.b(i5 + 1, b0Var.f1471b);
        qVar.f492f++;
        b0Var.a(lVar);
        qVar.f491e.a(l.a(f4, z4, false));
        H0(l.d(lVar, h1Var.b()), h1Var, j4, qVar, i4, z4, f4, true);
        qVar.f492f = i5;
    }

    @Override // z0.m
    public final long x() {
        return this.f3855f;
    }

    public final void x0(h1 h1Var, long j4, q qVar, int i4, boolean z4) {
        boolean z5;
        boolean z6;
        h0.l lVarT0 = t0(h1Var.b());
        if (!R0(j4)) {
            if (i4 == 1) {
                float fK0 = k0(j4, r0());
                if ((Float.floatToRawIntBits(fK0) & Integer.MAX_VALUE) < 2139095040) {
                    if (qVar.f492f != e3.n.S(qVar)) {
                        if (l.g(qVar.a(), l.a(fK0, false, false)) <= 0) {
                            return;
                        }
                    }
                    w0(lVarT0, h1Var, j4, qVar, i4, false, fK0);
                    return;
                }
                return;
            }
            return;
        }
        if (lVarT0 == null) {
            y0(h1Var, j4, qVar, i4, z4);
            return;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j4 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j4 & 4294967295L));
        if (fIntBitsToFloat >= 0.0f && fIntBitsToFloat2 >= 0.0f && fIntBitsToFloat < L() && fIntBitsToFloat2 < K()) {
            v0(lVarT0, h1Var, j4, qVar, i4, z4);
            return;
        }
        float fK02 = i4 == 1 ? k0(j4, r0()) : Float.POSITIVE_INFINITY;
        if ((Float.floatToRawIntBits(fK02) & Integer.MAX_VALUE) < 2139095040) {
            if (qVar.f492f != e3.n.S(qVar)) {
                z5 = z4;
                if (l.g(qVar.a(), l.a(fK02, z5, false)) > 0) {
                }
                H0(lVarT0, h1Var, j4, qVar, i4, z5, fK02, z6);
            }
            z5 = z4;
            z6 = true;
            H0(lVarT0, h1Var, j4, qVar, i4, z5, fK02, z6);
        }
        z5 = z4;
        z6 = false;
        H0(lVarT0, h1Var, j4, qVar, i4, z5, fK02, z6);
    }

    public void y0(h1 h1Var, long j4, q qVar, int i4, boolean z4) {
        k1 k1Var = this.f429r;
        if (k1Var != null) {
            k1Var.x0(h1Var, k1Var.p0(j4), qVar, i4, z4);
        }
    }

    @Override // z0.m
    public final long z(z0.m mVar, long j4) {
        return B0(mVar, j4);
    }

    public final void z0() {
        q1 q1Var = this.K;
        if (q1Var != null) {
            q1Var.invalidate();
            return;
        }
        k1 k1Var = this.f430s;
        if (k1Var != null) {
            k1Var.z0();
        }
    }

    @Override // b1.r0
    public final z0.m X() {
        return this;
    }
}
