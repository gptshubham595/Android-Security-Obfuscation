package v;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class q {
    public int A;
    public int B;
    public boolean C;
    public final f0.x D;
    public final ArrayList E;
    public boolean F;
    public b2 G;
    public c2 H;
    public f2 I;
    public boolean J;
    public m1 K;
    public w.a L;
    public final w.b M;
    public a N;
    public w.c O;
    public c1.q1 P;
    public final g0.c Q;
    public final h3.i R;
    public boolean S;
    public long T;
    public w U;

    /* renamed from: a, reason: collision with root package name */
    public final b1.m f3297a;

    /* renamed from: b, reason: collision with root package name */
    public final u f3298b;

    /* renamed from: c, reason: collision with root package name */
    public final c2 f3299c;

    /* renamed from: d, reason: collision with root package name */
    public final i.i0 f3300d;

    /* renamed from: e, reason: collision with root package name */
    public final w.a f3301e;

    /* renamed from: f, reason: collision with root package name */
    public final w.a f3302f;

    /* renamed from: g, reason: collision with root package name */
    public final a1.d f3303g;

    /* renamed from: h, reason: collision with root package name */
    public final x f3304h;

    /* renamed from: j, reason: collision with root package name */
    public l1 f3306j;

    /* renamed from: k, reason: collision with root package name */
    public int f3307k;

    /* renamed from: l, reason: collision with root package name */
    public int f3308l;

    /* renamed from: m, reason: collision with root package name */
    public int f3309m;

    /* renamed from: o, reason: collision with root package name */
    public int[] f3311o;

    /* renamed from: p, reason: collision with root package name */
    public i.t f3312p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f3313q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f3314r;

    /* renamed from: v, reason: collision with root package name */
    public i.v f3318v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f3319w;

    /* renamed from: y, reason: collision with root package name */
    public boolean f3321y;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f3305i = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    public final b1.t f3310n = new b1.t();

    /* renamed from: s, reason: collision with root package name */
    public final ArrayList f3315s = new ArrayList();

    /* renamed from: t, reason: collision with root package name */
    public final b1.t f3316t = new b1.t();

    /* renamed from: u, reason: collision with root package name */
    public m1 f3317u = d0.j.f1031g;

    /* renamed from: x, reason: collision with root package name */
    public final b1.t f3320x = new b1.t();

    /* renamed from: z, reason: collision with root package name */
    public int f3322z = -1;

    public q(b1.m mVar, u uVar, c2 c2Var, i.i0 i0Var, w.a aVar, w.a aVar2, a1.d dVar, x xVar) {
        this.f3297a = mVar;
        this.f3298b = uVar;
        this.f3299c = c2Var;
        this.f3300d = i0Var;
        this.f3301e = aVar;
        this.f3302f = aVar2;
        this.f3303g = dVar;
        this.f3304h = xVar;
        this.C = uVar.e() || uVar.c();
        this.D = new f0.x(1, this);
        this.E = new ArrayList();
        b2 b2VarC = c2Var.c();
        b2VarC.c();
        this.G = b2VarC;
        c2 c2Var2 = new c2();
        if (uVar.e()) {
            c2Var2.b();
        }
        if (uVar.c()) {
            c2Var2.f3169n = new i.v();
        }
        this.H = c2Var2;
        f2 f2VarD = c2Var2.d();
        f2VarD.e(true);
        this.I = f2VarD;
        this.M = new w.b(this, aVar);
        b2 b2VarC2 = this.H.c();
        try {
            a aVarA = b2VarC2.a(0);
            b2VarC2.c();
            this.N = aVarA;
            this.O = new w.c();
            this.Q = new g0.c(this);
            h3.i iVarI = uVar.i();
            h3.i iVarX = x();
            this.R = iVarI.t(iVarX == null ? h3.j.f1457d : iVarX);
        } catch (Throwable th) {
            b2VarC2.c();
            throw th;
        }
    }

    public static final int L(q qVar, int i4, boolean z4, int i5) {
        b2 b2Var = qVar.G;
        if (b2Var.j(i4)) {
            int i6 = b2Var.i(i4);
            Object objP = b2Var.p(b2Var.f3141b, i4);
            if (i6 == 206 && p3.g.a(objP, s.f3347e)) {
                Object objH = b2Var.h(i4, 0);
                n nVar = objH instanceof n ? (n) objH : null;
                if (nVar != null) {
                    for (q qVar2 : nVar.f3270d.f3278e) {
                        c2 c2Var = qVar2.f3299c;
                        if (c2Var.f3160e > 0 && (c2Var.f3159d[1] & 67108864) != 0) {
                            x xVar = qVar2.f3304h;
                            synchronized (xVar.f3392g) {
                                xVar.o();
                                i.f0 f0Var = xVar.f3402q;
                                xVar.f3402q = o1.b.g();
                                try {
                                    xVar.f3408w.X(f0Var);
                                } finally {
                                }
                            }
                            w.a aVar = new w.a();
                            qVar2.L = aVar;
                            b2 b2VarC = qVar2.f3299c.c();
                            try {
                                qVar2.G = b2VarC;
                                w.b bVar = qVar2.M;
                                w.a aVar2 = bVar.f3569b;
                                try {
                                    bVar.f3569b = aVar;
                                    qVar2.K(0);
                                    w.b bVar2 = qVar2.M;
                                    bVar2.b();
                                    if (bVar2.f3570c) {
                                        bVar2.f3569b.f3566a.F(w.b0.f3580c);
                                        if (bVar2.f3570c) {
                                            bVar2.d(false);
                                            bVar2.d(false);
                                            bVar2.f3569b.f3566a.F(w.m.f3610c);
                                            bVar2.f3570c = false;
                                        }
                                    }
                                } finally {
                                }
                            } finally {
                                b2VarC.c();
                            }
                        }
                        qVar.f3298b.n(qVar2.f3304h);
                    }
                }
                return b2Var.o(i4);
            }
            if (!b2Var.l(i4)) {
                return b2Var.o(i4);
            }
        } else if (b2Var.d(i4)) {
            int i7 = b2Var.f3141b[(i4 * 5) + 3] + i4;
            int iL = 0;
            for (int i8 = i4 + 1; i8 < i7; i8 += b2Var.f3141b[(i8 * 5) + 3]) {
                boolean zL = b2Var.l(i8);
                if (zL) {
                    qVar.M.c();
                    w.b bVar3 = qVar.M;
                    Object objN = b2Var.n(i8);
                    bVar3.c();
                    bVar3.f3575h.add(objN);
                }
                iL += L(qVar, i8, zL || z4, zL ? 0 : i5 + iL);
                if (zL) {
                    qVar.M.c();
                    qVar.M.a();
                }
            }
            if (!b2Var.l(i4)) {
                return iL;
            }
        } else if (!b2Var.l(i4)) {
            return b2Var.o(i4);
        }
        return 1;
    }

    public final void A(m1 m1Var, Object obj) {
        Q(126665345, null, 0, null);
        B();
        c0(obj);
        long j4 = this.T;
        try {
            this.T = 126665345;
            if (this.S) {
                f2.y(this.I);
            }
            boolean z4 = (this.S || p3.g.a(this.G.f(), m1Var)) ? false : true;
            if (z4) {
                H(m1Var);
            }
            Q(202, s.f3345c, 0, m1Var);
            this.K = null;
            boolean z5 = this.f3319w;
            this.f3319w = z4;
            d0.k.c(this, new d0.f(316014703, true, new p(obj)));
            this.f3319w = z5;
        } finally {
        }
    }

    public final Object B() {
        boolean z4 = this.S;
        u0 u0Var = k.f3242a;
        if (!z4) {
            Object objM = this.G.m();
            if (!this.f3321y || (objM instanceof n)) {
                return objM;
            }
        } else if (this.f3314r) {
            s.c("A call to createNode(), emitNode() or useNode() expected");
            return u0Var;
        }
        return u0Var;
    }

    public final List C() {
        u uVar = this.f3298b;
        t tVarG = uVar.g();
        x xVar = tVarG != null ? (x) tVarG : null;
        if (xVar != null) {
            c2 c2Var = xVar.f3394i;
            b2 b2VarC = c2Var.c();
            try {
                Integer numU = r3.a.u(b2VarC, uVar, 0, b2VarC.f3142c);
                if (numU != null) {
                    try {
                        return r3.a.P(c2Var.c(), numU.intValue(), 0);
                    } finally {
                    }
                }
            } finally {
            }
        }
        return e3.u.f1130d;
    }

    public final int D(int i4) {
        int iQ = this.G.q(i4) + 1;
        int i5 = 0;
        while (iQ < i4) {
            if (!this.G.k(iQ)) {
                i5++;
            }
            iQ += e2.a(this.G.f3141b, iQ);
        }
        return i5;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0059 A[Catch: all -> 0x0024, TRY_LEAVE, TryCatch #0 {all -> 0x0024, blocks: (B:3:0x0005, B:6:0x0012, B:8:0x0020, B:12:0x0029, B:11:0x0026, B:15:0x0030, B:18:0x0038, B:21:0x0040, B:23:0x0048, B:25:0x004e, B:26:0x0052, B:27:0x0053, B:29:0x0059, B:22:0x0044), top: B:34:0x0005, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object E(v.x r9, v.x r10, java.lang.Integer r11, java.util.List r12, o3.a r13) {
        /*
            r8 = this;
            boolean r0 = r8.F
            int r1 = r8.f3307k
            r2 = 1
            r8.F = r2     // Catch: java.lang.Throwable -> L24
            r2 = 0
            r8.f3307k = r2     // Catch: java.lang.Throwable -> L24
            int r3 = r12.size()     // Catch: java.lang.Throwable -> L24
            r4 = r2
        Lf:
            r5 = 0
            if (r4 >= r3) goto L2c
            java.lang.Object r6 = r12.get(r4)     // Catch: java.lang.Throwable -> L24
            d3.h r6 = (d3.h) r6     // Catch: java.lang.Throwable -> L24
            java.lang.Object r7 = r6.f1052d     // Catch: java.lang.Throwable -> L24
            v.r1 r7 = (v.r1) r7     // Catch: java.lang.Throwable -> L24
            java.lang.Object r6 = r6.f1053e     // Catch: java.lang.Throwable -> L24
            if (r6 == 0) goto L26
            r8.W(r7, r6)     // Catch: java.lang.Throwable -> L24
            goto L29
        L24:
            r9 = move-exception
            goto L62
        L26:
            r8.W(r7, r5)     // Catch: java.lang.Throwable -> L24
        L29:
            int r4 = r4 + 1
            goto Lf
        L2c:
            if (r9 == 0) goto L59
            if (r11 == 0) goto L35
            int r11 = r11.intValue()     // Catch: java.lang.Throwable -> L24
            goto L36
        L35:
            r11 = -1
        L36:
            if (r10 == 0) goto L53
            boolean r12 = r10.equals(r9)     // Catch: java.lang.Throwable -> L24
            if (r12 != 0) goto L53
            if (r11 < 0) goto L53
            r9.f3404s = r10     // Catch: java.lang.Throwable -> L24
            r9.f3405t = r11     // Catch: java.lang.Throwable -> L24
            java.lang.Object r10 = r13.a()     // Catch: java.lang.Throwable -> L4d
            r9.f3404s = r5     // Catch: java.lang.Throwable -> L24
            r9.f3405t = r2     // Catch: java.lang.Throwable -> L24
            goto L57
        L4d:
            r10 = move-exception
            r9.f3404s = r5     // Catch: java.lang.Throwable -> L24
            r9.f3405t = r2     // Catch: java.lang.Throwable -> L24
            throw r10     // Catch: java.lang.Throwable -> L24
        L53:
            java.lang.Object r10 = r13.a()     // Catch: java.lang.Throwable -> L24
        L57:
            if (r10 != 0) goto L5d
        L59:
            java.lang.Object r10 = r13.a()     // Catch: java.lang.Throwable -> L24
        L5d:
            r8.F = r0
            r8.f3307k = r1
            return r10
        L62:
            r8.F = r0
            r8.f3307k = r1
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: v.q.E(v.x, v.x, java.lang.Integer, java.util.List, o3.a):java.lang.Object");
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F() {
        /*
            Method dump skipped, instructions count: 882
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.q.F():void");
    }

    public final void G() {
        int i4;
        K(this.G.f3146g);
        w.b bVar = this.M;
        bVar.d(false);
        b1.t tVar = bVar.f3571d;
        q qVar = bVar.f3568a;
        b2 b2Var = qVar.G;
        if (b2Var.f3142c > 0 && tVar.a(-2) != (i4 = b2Var.f3148i)) {
            if (!bVar.f3570c && bVar.f3572e) {
                bVar.d(false);
                bVar.f3569b.f3566a.F(w.q.f3614c);
                bVar.f3570c = true;
            }
            if (i4 > 0) {
                a aVarA = b2Var.a(i4);
                tVar.c(i4);
                bVar.d(false);
                w.l0 l0Var = bVar.f3569b.f3566a;
                l0Var.F(w.p.f3613c);
                o1.b.x(l0Var, 0, aVarA);
                bVar.f3570c = true;
            }
        }
        bVar.f3569b.f3566a.F(w.x.f3625c);
        int i5 = bVar.f3573f;
        b2 b2Var2 = qVar.G;
        bVar.f3573f = b2Var2.f3141b[(b2Var2.f3146g * 5) + 3] + i5;
    }

    public final void H(m1 m1Var) {
        i.v vVar = this.f3318v;
        if (vVar == null) {
            vVar = new i.v();
            this.f3318v = vVar;
        }
        vVar.g(this.G.f3146g, m1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I(int r7, int r8, int r9) {
        /*
            r6 = this;
            v.b2 r0 = r6.G
            if (r7 != r8) goto L5
            goto L1a
        L5:
            if (r7 == r9) goto L6b
            if (r8 != r9) goto Lb
            goto L6b
        Lb:
            int r1 = r0.q(r7)
            if (r1 != r8) goto L14
            r9 = r8
            goto L6b
        L14:
            int r1 = r0.q(r8)
            if (r1 != r7) goto L1c
        L1a:
            r9 = r7
            goto L6b
        L1c:
            int r1 = r0.q(r7)
            int r2 = r0.q(r8)
            if (r1 != r2) goto L2b
            int r9 = r0.q(r7)
            goto L6b
        L2b:
            r1 = 0
            r2 = r7
            r3 = r1
        L2e:
            if (r2 <= 0) goto L39
            if (r2 == r9) goto L39
            int r2 = r0.q(r2)
            int r3 = r3 + 1
            goto L2e
        L39:
            r2 = r8
            r4 = r1
        L3b:
            if (r2 <= 0) goto L46
            if (r2 == r9) goto L46
            int r2 = r0.q(r2)
            int r4 = r4 + 1
            goto L3b
        L46:
            int r9 = r3 - r4
            r5 = r7
            r2 = r1
        L4a:
            if (r2 >= r9) goto L53
            int r5 = r0.q(r5)
            int r2 = r2 + 1
            goto L4a
        L53:
            int r4 = r4 - r3
            r9 = r8
        L55:
            if (r1 >= r4) goto L5e
            int r9 = r0.q(r9)
            int r1 = r1 + 1
            goto L55
        L5e:
            r1 = r9
            r9 = r5
        L60:
            if (r9 == r1) goto L6b
            int r9 = r0.q(r9)
            int r1 = r0.q(r1)
            goto L60
        L6b:
            if (r7 <= 0) goto L7f
            if (r7 == r9) goto L7f
            boolean r1 = r0.l(r7)
            if (r1 == 0) goto L7a
            w.b r1 = r6.M
            r1.a()
        L7a:
            int r7 = r0.q(r7)
            goto L6b
        L7f:
            r6.m(r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v.q.I(int, int, int):void");
    }

    public final Object J() {
        boolean z4 = this.S;
        u0 u0Var = k.f3242a;
        if (!z4) {
            Object objM = this.G.m();
            if (!this.f3321y || (objM instanceof n)) {
                return objM instanceof a2 ? ((a2) objM).f3137a : objM;
            }
        } else if (this.f3314r) {
            s.c("A call to createNode(), emitNode() or useNode() expected");
            return u0Var;
        }
        return u0Var;
    }

    public final void K(int i4) {
        boolean zL = this.G.l(i4);
        w.b bVar = this.M;
        if (zL) {
            bVar.c();
            Object objN = this.G.n(i4);
            bVar.c();
            bVar.f3575h.add(objN);
        }
        L(this, i4, zL, 0);
        bVar.c();
        if (zL) {
            bVar.a();
        }
    }

    public final boolean M(int i4, boolean z4) {
        if ((i4 & 1) == 0 && (this.S || this.f3321y)) {
            if (this.P != null) {
                v();
                return true;
            }
        } else if (!z4 && y()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void N() {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.q.N():void");
    }

    public final void O() {
        b2 b2Var = this.G;
        int i4 = b2Var.f3148i;
        this.f3308l = i4 >= 0 ? b2Var.f3141b[(i4 * 5) + 1] & 67108863 : 0;
        b2Var.t();
    }

    public final void P() {
        if (this.f3308l != 0) {
            s.c("No nodes can be emitted before calling skipAndEndGroup");
        }
        if (this.S) {
            return;
        }
        r1 r1VarV = v();
        if (r1VarV != null) {
            int i4 = r1VarV.f3337b;
            if ((i4 & 128) == 0) {
                r1VarV.f3337b = i4 | 16;
            }
        }
        if (this.f3315s.isEmpty()) {
            O();
        } else {
            F();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bc  */
    /* JADX WARN: Type inference failed for: r2v7, types: [v.f2] */
    /* JADX WARN: Type inference failed for: r30v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v46, types: [v.f2] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, v.u0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Q(int r27, v.b1 r28, int r29, java.lang.Object r30) {
        /*
            Method dump skipped, instructions count: 929
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.q.Q(int, v.b1, int, java.lang.Object):void");
    }

    public final void R(int i4, b1 b1Var) {
        Q(i4, b1Var, 0, null);
    }

    public final void S(Object obj, boolean z4) {
        if (z4) {
            b2 b2Var = this.G;
            if (b2Var.f3150k <= 0) {
                if ((b2Var.f3141b[(b2Var.f3146g * 5) + 1] & 1073741824) == 0) {
                    n1.a("Expected a node group");
                }
                b2Var.u();
                return;
            }
            return;
        }
        if (obj != null && this.G.f() != obj) {
            w.b bVar = this.M;
            bVar.getClass();
            bVar.d(false);
            w.l0 l0Var = bVar.f3569b.f3566a;
            l0Var.F(w.e0.f3587c);
            o1.b.x(l0Var, 0, obj);
        }
        this.G.u();
    }

    public final void T(int i4) {
        int i5;
        int i6;
        if (this.f3306j != null) {
            Q(i4, null, 0, null);
            return;
        }
        if (this.f3314r) {
            s.c("A call to createNode(), emitNode() or useNode() expected");
        }
        this.T = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ i4, 3) ^ this.f3309m;
        this.f3309m++;
        b2 b2Var = this.G;
        boolean z4 = this.S;
        u0 u0Var = k.f3242a;
        if (z4) {
            b2Var.f3150k++;
            this.I.P(i4, u0Var, false, u0Var);
            t(false, null);
            return;
        }
        if (b2Var.g() == i4 && ((i6 = b2Var.f3146g) >= b2Var.f3147h || (b2Var.f3141b[(i6 * 5) + 1] & 536870912) == 0)) {
            b2Var.u();
            t(false, null);
            return;
        }
        if (b2Var.f3150k <= 0 && (i5 = b2Var.f3146g) != b2Var.f3147h) {
            int i7 = this.f3307k;
            G();
            this.M.e(i7, b2Var.s());
            s.a(this.f3315s, i5, b2Var.f3146g);
        }
        b2Var.f3150k++;
        this.S = true;
        this.K = null;
        if (this.I.f3219w) {
            f2 f2VarD = this.H.d();
            this.I = f2VarD;
            f2VarD.L();
            this.J = false;
            this.K = null;
        }
        f2 f2Var = this.I;
        f2Var.d();
        int i8 = f2Var.f3216t;
        f2Var.P(i4, u0Var, false, u0Var);
        this.N = f2Var.b(i8);
        t(false, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final v.q U(int r7) {
        /*
            r6 = this;
            r6.T(r7)
            boolean r7 = r6.S
            a1.d r0 = r6.f3303g
            java.util.ArrayList r1 = r6.E
            v.x r2 = r6.f3304h
            if (r7 == 0) goto L26
            v.r1 r7 = new v.r1
            r7.<init>(r2)
            r1.add(r7)
            r6.c0(r7)
            int r1 = r6.B
            r7.f3340e = r1
            int r1 = r7.f3337b
            r1 = r1 & (-17)
            r7.f3337b = r1
            r0.g()
            return r6
        L26:
            v.b2 r7 = r6.G
            int r7 = r7.f3148i
            java.util.ArrayList r3 = r6.f3315s
            int r7 = v.s.e(r7, r3)
            if (r7 < 0) goto L39
            java.lang.Object r7 = r3.remove(r7)
            v.n0 r7 = (v.n0) r7
            goto L3a
        L39:
            r7 = 0
        L3a:
            v.b2 r3 = r6.G
            java.lang.Object r3 = r3.m()
            v.u0 r4 = v.k.f3242a
            boolean r4 = p3.g.a(r3, r4)
            if (r4 == 0) goto L51
            v.r1 r3 = new v.r1
            r3.<init>(r2)
            r6.c0(r3)
            goto L58
        L51:
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl"
            p3.g.c(r3, r2)
            v.r1 r3 = (v.r1) r3
        L58:
            r2 = 0
            r4 = 1
            if (r7 != 0) goto L70
            int r7 = r3.f3337b
            r5 = r7 & 64
            if (r5 == 0) goto L64
            r5 = r4
            goto L65
        L64:
            r5 = r2
        L65:
            if (r5 == 0) goto L6b
            r7 = r7 & (-65)
            r3.f3337b = r7
        L6b:
            if (r5 == 0) goto L6e
            goto L70
        L6e:
            r7 = r2
            goto L71
        L70:
            r7 = r4
        L71:
            int r5 = r3.f3337b
            if (r7 == 0) goto L78
            r7 = r5 | 8
            goto L7a
        L78:
            r7 = r5 & (-9)
        L7a:
            r3.f3337b = r7
            r1.add(r3)
            int r7 = r6.B
            r3.f3340e = r7
            int r7 = r3.f3337b
            r7 = r7 & (-17)
            r3.f3337b = r7
            r0.g()
            int r7 = r3.f3337b
            r0 = r7 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto Lb6
            r7 = r7 & (-257(0xfffffffffffffeff, float:NaN))
            r7 = r7 | 512(0x200, float:7.17E-43)
            r3.f3337b = r7
            w.b r7 = r6.M
            w.a r7 = r7.f3569b
            w.l0 r7 = r7.f3566a
            w.c0 r0 = w.c0.f3583c
            r7.F(r0)
            o1.b.x(r7, r2, r3)
            boolean r7 = r6.f3321y
            if (r7 != 0) goto Lb6
            int r7 = r3.f3337b
            r0 = r7 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto Lb6
            r6.f3321y = r4
            r7 = r7 | 1024(0x400, float:1.435E-42)
            r3.f3337b = r7
        Lb6:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: v.q.U(int):v.q");
    }

    public final void V() {
        this.f3309m = 0;
        this.G = this.f3299c.c();
        Q(100, null, 0, null);
        u uVar = this.f3298b;
        uVar.o();
        m1 m1VarH = uVar.h();
        this.f3320x.c(this.f3319w ? 1 : 0);
        this.f3319w = d(m1VarH);
        this.K = null;
        if (!this.f3313q) {
            this.f3313q = uVar.d();
        }
        if (!this.C) {
            this.C = uVar.e();
        }
        if (this.C) {
            o2 o2Var = g0.d.f1308a;
            p3.g.c(o2Var, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
            m1VarH = ((d0.j) m1VarH).b(o2Var, new p2(x()));
        }
        this.f3317u = m1VarH;
        Set set = (Set) y.l(m1VarH, g0.f.f1310a);
        if (set != null) {
            w wVar = this.U;
            if (wVar == null) {
                wVar = new w(this.f3304h);
                this.U = wVar;
            }
            set.add(wVar);
            uVar.l(set);
        }
        Q(Long.hashCode(uVar.f()), null, 0, null);
    }

    public final boolean W(r1 r1Var, Object obj) {
        a aVar = r1Var.f3338c;
        if (aVar == null) {
            return false;
        }
        int iA = this.G.f3140a.a(aVar);
        if (!this.F || iA < this.G.f3146g) {
            return false;
        }
        ArrayList arrayList = this.f3315s;
        int iE = s.e(iA, arrayList);
        if (iE < 0) {
            int i4 = -(iE + 1);
            if (!(obj instanceof e0)) {
                obj = null;
            }
            arrayList.add(i4, new n0(r1Var, iA, obj));
            return true;
        }
        n0 n0Var = (n0) arrayList.get(iE);
        if (!(obj instanceof e0)) {
            n0Var.f3273c = null;
            return true;
        }
        Object obj2 = n0Var.f3273c;
        if (obj2 == null) {
            n0Var.f3273c = obj;
            return true;
        }
        if (obj2 instanceof i.g0) {
            ((i.g0) obj2).a(obj);
            return true;
        }
        int i5 = i.n0.f1554a;
        i.g0 g0Var = new i.g0(2);
        g0Var.j(obj2);
        g0Var.j(obj);
        n0Var.f3273c = g0Var;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X(i.f0 r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            java.util.ArrayList r2 = r0.f3315s
            int r3 = e3.n.S(r2)
        La:
            r4 = -1
            if (r4 >= r3) goto L2e
            java.lang.Object r4 = r2.get(r3)
            v.n0 r4 = (v.n0) r4
            v.r1 r5 = r4.f3271a
            v.a r5 = r5.f3338c
            if (r5 == 0) goto L28
            boolean r6 = r5.a()
            if (r6 == 0) goto L28
            int r6 = r4.f3272b
            int r5 = r5.f3132a
            if (r6 == r5) goto L2b
            r4.f3272b = r5
            goto L2b
        L28:
            r2.remove(r3)
        L2b:
            int r3 = r3 + (-1)
            goto La
        L2e:
            java.lang.Object[] r3 = r1.f1500b
            java.lang.Object[] r4 = r1.f1501c
            long[] r1 = r1.f1499a
            int r5 = r1.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L8b
            r7 = 0
        L3a:
            r8 = r1[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L86
            int r10 = r7 - r5
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = 0
        L54:
            if (r12 >= r10) goto L84
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L80
            int r13 = r7 << 3
            int r13 = r13 + r12
            r14 = r3[r13]
            r13 = r4[r13]
            java.lang.String r15 = "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl"
            p3.g.c(r14, r15)
            v.r1 r14 = (v.r1) r14
            v.a r15 = r14.f3338c
            if (r15 == 0) goto L80
            int r15 = r15.f3132a
            v.u0 r6 = v.u0.f3367h
            if (r13 != r6) goto L78
            r13 = 0
        L78:
            v.n0 r6 = new v.n0
            r6.<init>(r14, r15, r13)
            r2.add(r6)
        L80:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L54
        L84:
            if (r10 != r11) goto L8b
        L86:
            if (r7 == r5) goto L8b
            int r7 = r7 + 1
            goto L3a
        L8b:
            b1.a0 r1 = v.s.f3348f
            e3.r.W(r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v.q.X(i.f0):void");
    }

    public final void Y(int i4, int i5) {
        if (d0(i4) != i5) {
            if (i4 < 0) {
                i.t tVar = this.f3312p;
                if (tVar == null) {
                    tVar = new i.t();
                    this.f3312p = tVar;
                }
                tVar.f(i4, i5);
                return;
            }
            int[] iArr = this.f3311o;
            if (iArr == null) {
                int i6 = this.G.f3142c;
                int[] iArr2 = new int[i6];
                Arrays.fill(iArr2, 0, i6, -1);
                this.f3311o = iArr2;
                iArr = iArr2;
            }
            iArr[i4] = i5;
        }
    }

    public final void Z(int i4, int i5) {
        int iD0 = d0(i4);
        if (iD0 != i5) {
            int i6 = i5 - iD0;
            ArrayList arrayList = this.f3305i;
            int size = arrayList.size() - 1;
            while (i4 != -1) {
                int iD02 = d0(i4) + i6;
                Y(i4, iD02);
                int i7 = size;
                while (true) {
                    if (-1 < i7) {
                        l1 l1Var = (l1) arrayList.get(i7);
                        if (l1Var != null && l1Var.a(i4, iD02)) {
                            size = i7 - 1;
                            break;
                        }
                        i7--;
                    } else {
                        break;
                    }
                }
                if (i4 < 0) {
                    i4 = this.G.f3148i;
                } else if (this.G.l(i4)) {
                    return;
                } else {
                    i4 = this.G.q(i4);
                }
            }
        }
    }

    public final void a() {
        g();
        this.f3305i.clear();
        this.f3310n.f514b = 0;
        this.f3316t.f514b = 0;
        this.f3320x.f514b = 0;
        this.f3318v = null;
        w.c cVar = this.O;
        cVar.f3582b.B();
        cVar.f3581a.B();
        this.T = 0;
        this.A = 0;
        this.f3314r = false;
        this.S = false;
        this.f3321y = false;
        this.F = false;
        this.f3322z = -1;
        b2 b2Var = this.G;
        if (!b2Var.f3145f) {
            b2Var.c();
        }
        if (this.I.f3219w) {
            return;
        }
        u();
    }

    public final d0.j a0(m1 m1Var, d0.j jVar) {
        d0.j jVar2 = (d0.j) m1Var;
        jVar2.getClass();
        d0.i iVar = new d0.i(jVar2);
        iVar.putAll(jVar);
        d0.j jVarA = iVar.a();
        R(204, s.f3346d);
        B();
        c0(jVarA);
        B();
        c0(jVar);
        n(false);
        return jVarA;
    }

    public final void b(Object obj, o3.e eVar) {
        if (this.S) {
            w.l0 l0Var = this.O.f3581a;
            l0Var.F(w.f0.f3589c);
            o1.b.x(l0Var, 0, obj);
            p3.g.c(eVar, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
            p3.q.b(2, eVar);
            o1.b.x(l0Var, 1, eVar);
            return;
        }
        w.b bVar = this.M;
        bVar.b();
        w.l0 l0Var2 = bVar.f3569b.f3566a;
        l0Var2.F(w.f0.f3589c);
        p3.g.c(eVar, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        p3.q.b(2, eVar);
        o1.b.y(l0Var2, 0, obj, 1, eVar);
    }

    public final void b0(Object obj) {
        int i4;
        b2 b2Var;
        int i5;
        f2 f2Var;
        if (obj instanceof z1) {
            z1 z1Var = (z1) obj;
            a aVarA = null;
            if (this.S) {
                f2 f2Var2 = this.I;
                int i6 = f2Var2.f3216t;
                if (i6 > f2Var2.f3218v + 1) {
                    int i7 = i6 - 1;
                    int iD = f2Var2.D(f2Var2.f3198b, i7);
                    while (true) {
                        i5 = i7;
                        i7 = iD;
                        f2Var = this.I;
                        if (i7 == f2Var.f3218v || i7 < 0) {
                            break;
                        } else {
                            iD = f2Var.D(f2Var.f3198b, i7);
                        }
                    }
                    aVarA = f2Var.b(i5);
                }
            } else {
                b2 b2Var2 = this.G;
                int i8 = b2Var2.f3146g;
                if (i8 > b2Var2.f3148i + 1) {
                    int i9 = i8 - 1;
                    int iQ = b2Var2.q(i9);
                    while (true) {
                        i4 = i9;
                        i9 = iQ;
                        b2Var = this.G;
                        if (i9 == b2Var.f3148i || i9 < 0) {
                            break;
                        } else {
                            iQ = b2Var.q(i9);
                        }
                    }
                    aVarA = b2Var.a(i4);
                }
            }
            a2 a2Var = new a2(z1Var, aVarA);
            if (this.S) {
                w.l0 l0Var = this.M.f3569b.f3566a;
                l0Var.F(w.w.f3624c);
                o1.b.x(l0Var, 0, a2Var);
            }
            this.f3300d.add(obj);
            obj = a2Var;
        }
        c0(obj);
    }

    public final boolean c(int i4) {
        Object objB = B();
        if ((objB instanceof Integer) && i4 == ((Number) objB).intValue()) {
            return false;
        }
        c0(Integer.valueOf(i4));
        return true;
    }

    public final void c0(Object obj) {
        if (this.S) {
            f2 f2Var = this.I;
            if (f2Var.f3210n <= 0 || f2Var.f3205i == f2Var.f3207k) {
                f2Var.E(obj);
                return;
            }
            i.v vVar = f2Var.f3215s;
            if (vVar == null) {
                vVar = new i.v();
            }
            f2Var.f3215s = vVar;
            int i4 = f2Var.f3218v;
            Object objB = vVar.b(i4);
            if (objB == null) {
                objB = new i.b0();
                vVar.g(i4, objB);
            }
            ((i.b0) objB).a(obj);
            return;
        }
        b2 b2Var = this.G;
        boolean z4 = b2Var.f3153n;
        w.b bVar = this.M;
        if (!z4) {
            a aVarA = b2Var.a(b2Var.f3148i);
            w.l0 l0Var = bVar.f3569b.f3566a;
            l0Var.F(w.e.f3586c);
            o1.b.y(l0Var, 0, aVarA, 1, obj);
            return;
        }
        int iC = (b2Var.f3151l - e2.c(b2Var.f3141b, b2Var.f3148i)) - 1;
        if (bVar.f3568a.G.f3148i - bVar.f3573f >= 0) {
            bVar.d(true);
            w.l0 l0Var2 = bVar.f3569b.f3566a;
            l0Var2.F(w.r.f3618g);
            o1.b.x(l0Var2, 0, obj);
            l0Var2.f3606c[l0Var2.f3607d - l0Var2.f3604a[l0Var2.f3605b - 1].f3595a] = iC;
            return;
        }
        b2 b2Var2 = this.G;
        a aVarA2 = b2Var2.a(b2Var2.f3148i);
        w.l0 l0Var3 = bVar.f3569b.f3566a;
        l0Var3.F(w.r.f3617f);
        o1.b.y(l0Var3, 0, obj, 1, aVarA2);
        l0Var3.f3606c[l0Var3.f3607d - l0Var3.f3604a[l0Var3.f3605b - 1].f3595a] = iC;
    }

    public final boolean d(Object obj) {
        if (p3.g.a(B(), obj)) {
            return false;
        }
        c0(obj);
        return true;
    }

    public final int d0(int i4) {
        int i5;
        if (i4 >= 0) {
            int[] iArr = this.f3311o;
            return (iArr == null || (i5 = iArr[i4]) < 0) ? this.G.o(i4) : i5;
        }
        i.t tVar = this.f3312p;
        if (tVar == null || tVar.c(i4) < 0) {
            return 0;
        }
        int iC = tVar.c(i4);
        if (iC >= 0) {
            return tVar.f1583c[iC];
        }
        j.a.e("Cannot find value for key " + i4);
        throw null;
    }

    public final boolean e(boolean z4) {
        Object objB = B();
        if ((objB instanceof Boolean) && z4 == ((Boolean) objB).booleanValue()) {
            return false;
        }
        c0(Boolean.valueOf(z4));
        return true;
    }

    public final void e0() {
        if (!this.f3314r) {
            s.c("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.f3314r = false;
        if (this.S) {
            s.c("useNode() called while inserting");
        }
        b2 b2Var = this.G;
        Object objN = b2Var.n(b2Var.f3148i);
        w.b bVar = this.M;
        bVar.c();
        bVar.f3575h.add(objN);
        if (this.f3321y && (objN instanceof i)) {
            bVar.b();
            bVar.f3569b.f3566a.F(w.h0.f3593c);
        }
    }

    public final boolean f(Object obj) {
        if (B() == obj) {
            return false;
        }
        c0(obj);
        return true;
    }

    public final void g() {
        this.f3306j = null;
        this.f3307k = 0;
        this.f3308l = 0;
        this.T = 0L;
        this.f3314r = false;
        w.b bVar = this.M;
        bVar.f3570c = false;
        bVar.f3571d.f514b = 0;
        bVar.f3573f = 0;
        bVar.f3572e = true;
        bVar.f3574g = 0;
        bVar.f3575h.clear();
        bVar.f3576i = -1;
        bVar.f3577j = -1;
        bVar.f3578k = -1;
        bVar.f3579l = 0;
        this.E.clear();
        this.f3311o = null;
        this.f3312p = null;
    }

    public final Object h(o1 o1Var) {
        return y.l(j(), o1Var);
    }

    public final void i(o3.a aVar) {
        if (!this.f3314r) {
            s.c("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.f3314r = false;
        if (!this.S) {
            s.c("createNode() can only be called when inserting");
        }
        b1.t tVar = this.f3310n;
        int i4 = tVar.f513a[tVar.f514b - 1];
        f2 f2Var = this.I;
        a aVarB = f2Var.b(f2Var.f3218v);
        this.f3308l++;
        w.c cVar = this.O;
        w.l0 l0Var = cVar.f3581a;
        l0Var.F(w.r.f3615d);
        o1.b.x(l0Var, 0, aVar);
        l0Var.f3606c[l0Var.f3607d - l0Var.f3604a[l0Var.f3605b - 1].f3595a] = i4;
        o1.b.x(l0Var, 1, aVarB);
        w.l0 l0Var2 = cVar.f3582b;
        l0Var2.F(w.r.f3616e);
        l0Var2.f3606c[l0Var2.f3607d - l0Var2.f3604a[l0Var2.f3605b - 1].f3595a] = i4;
        o1.b.x(l0Var2, 0, aVarB);
    }

    public final m1 j() {
        m1 m1Var;
        m1 m1Var2 = this.K;
        if (m1Var2 != null) {
            return m1Var2;
        }
        int iQ = this.G.f3148i;
        boolean z4 = this.S;
        b1 b1Var = s.f3345c;
        if (z4 && this.J) {
            int iD = this.I.f3218v;
            while (iD > 0) {
                f2 f2Var = this.I;
                if (f2Var.f3198b[f2Var.r(iD) * 5] == 202 && p3.g.a(this.I.s(iD), b1Var)) {
                    Object objQ = this.I.q(iD);
                    p3.g.c(objQ, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                    m1 m1Var3 = (m1) objQ;
                    this.K = m1Var3;
                    return m1Var3;
                }
                f2 f2Var2 = this.I;
                iD = f2Var2.D(f2Var2.f3198b, iD);
            }
        }
        if (this.G.f3142c > 0) {
            while (iQ > 0) {
                if (this.G.i(iQ) == 202) {
                    b2 b2Var = this.G;
                    if (p3.g.a(b2Var.p(b2Var.f3141b, iQ), b1Var)) {
                        i.v vVar = this.f3318v;
                        if (vVar == null || (m1Var = (m1) vVar.b(iQ)) == null) {
                            b2 b2Var2 = this.G;
                            Object objB = b2Var2.b(b2Var2.f3141b, iQ);
                            p3.g.c(objB, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                            m1Var = (m1) objB;
                        }
                        this.K = m1Var;
                        return m1Var;
                    }
                }
                iQ = this.G.q(iQ);
            }
        }
        m1 m1Var4 = this.f3317u;
        this.K = m1Var4;
        return m1Var4;
    }

    public final List k() {
        boolean z4 = this.C;
        List list = e3.u.f1130d;
        if (!z4) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        f2 f2Var = this.I;
        arrayList.addAll(r3.a.i(f2Var, null, f2Var.f3216t, null));
        b2 b2Var = this.G;
        if (!b2Var.f3145f && b2Var.f3142c != 0) {
            g0.i iVar = new g0.i(b2Var);
            int iQ = b2Var.f3148i;
            Object objValueOf = Integer.valueOf(b2Var.f3151l - e2.c(b2Var.f3141b, iQ));
            while (iQ >= 0) {
                iVar.b(b2Var.f3140a.f(iQ), objValueOf);
                objValueOf = b2Var.a(iQ);
                iQ = b2Var.q(iQ);
            }
            list = iVar.f1313a;
        }
        arrayList.addAll(list);
        arrayList.addAll(C());
        return arrayList;
    }

    public final void l(i.f0 f0Var, o3.e eVar) {
        ArrayList arrayList = this.f3315s;
        if (this.F) {
            s.c("Reentrant composition is not supported");
        }
        this.f3303g.g();
        Trace.beginSection("Compose:recompose");
        try {
            this.B = Long.hashCode(f0.p.k().g());
            this.f3318v = null;
            X(f0Var);
            this.f3307k = 0;
            this.F = true;
            try {
                V();
                Object objB = B();
                if (objB != eVar && eVar != null) {
                    c0(eVar);
                }
                f0.x xVar = this.D;
                x.e eVarH = y.h();
                try {
                    eVarH.b(xVar);
                    b1 b1Var = s.f3343a;
                    if (eVar != null) {
                        R(200, b1Var);
                        d0.k.c(this, eVar);
                        n(false);
                    } else if (!this.f3319w || objB == null || objB.equals(k.f3242a)) {
                        N();
                    } else {
                        R(200, b1Var);
                        p3.q.b(2, objB);
                        d0.k.c(this, (o3.e) objB);
                        n(false);
                    }
                    eVarH.k(eVarH.f3743f - 1);
                    s();
                    this.F = false;
                    arrayList.clear();
                    if (!this.I.f3219w) {
                        s.c("Check failed");
                    }
                    u();
                } catch (Throwable th) {
                    eVarH.k(eVarH.f3743f - 1);
                    throw th;
                }
            } finally {
            }
        } finally {
            Trace.endSection();
        }
    }

    public final void m(int i4, int i5) {
        if (i4 <= 0 || i4 == i5) {
            return;
        }
        m(this.G.q(i4), i5);
        if (this.G.l(i4)) {
            Object objN = this.G.n(i4);
            w.b bVar = this.M;
            bVar.c();
            bVar.f3575h.add(objN);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x051c  */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v32 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n(boolean r43) {
        /*
            Method dump skipped, instructions count: 1622
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.q.n(boolean):void");
    }

    public final void o() {
        n(false);
        r1 r1VarV = v();
        if (r1VarV != null) {
            int i4 = r1VarV.f3337b;
            if ((i4 & 1) != 0) {
                r1VarV.f3337b = i4 | 2;
            }
        }
    }

    public final void p() {
        n(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0082 A[EDGE_INSN: B:59:0x0082->B:28:0x0082 BREAK  A[LOOP:0: B:15:0x003e->B:27:0x007f], EDGE_INSN: B:60:0x0082->B:28:0x0082 BREAK  A[LOOP:0: B:15:0x003e->B:27:0x007f]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final v.r1 q() {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.q.q():v.r1");
    }

    public final void r() {
        if (this.F || this.f3322z != 100) {
            n1.a("Cannot disable reuse from root if it was caused by other groups");
        }
        this.f3322z = -1;
        this.f3321y = false;
    }

    public final void s() {
        n(false);
        this.f3298b.b();
        n(false);
        w.b bVar = this.M;
        if (bVar.f3570c) {
            bVar.d(false);
            bVar.d(false);
            bVar.f3569b.f3566a.F(w.m.f3610c);
            bVar.f3570c = false;
        }
        bVar.b();
        if (bVar.f3571d.f514b != 0) {
            s.c("Missed recording an endGroup()");
        }
        if (!this.f3305i.isEmpty()) {
            s.c("Start/end imbalance");
        }
        g();
        this.G.c();
        this.f3319w = this.f3320x.b() != 0;
    }

    public final void t(boolean z4, l1 l1Var) {
        this.f3305i.add(this.f3306j);
        this.f3306j = l1Var;
        int i4 = this.f3308l;
        b1.t tVar = this.f3310n;
        tVar.c(i4);
        tVar.c(this.f3309m);
        tVar.c(this.f3307k);
        if (z4) {
            this.f3307k = 0;
        }
        this.f3308l = 0;
        this.f3309m = 0;
    }

    public final void u() {
        c2 c2Var = new c2();
        if (this.C) {
            c2Var.b();
        }
        if (this.f3298b.c()) {
            c2Var.f3169n = new i.v();
        }
        this.H = c2Var;
        f2 f2VarD = c2Var.d();
        f2VarD.e(true);
        this.I = f2VarD;
    }

    public final r1 v() {
        if (this.A != 0) {
            return null;
        }
        ArrayList arrayList = this.E;
        if (arrayList.isEmpty()) {
            return null;
        }
        return (r1) arrayList.get(arrayList.size() - 1);
    }

    public final boolean w() {
        if (!y() || this.f3319w) {
            return true;
        }
        r1 r1VarV = v();
        return (r1VarV == null || (r1VarV.f3337b & 4) == 0) ? false : true;
    }

    public final g0.c x() {
        if (this.C) {
            return this.Q;
        }
        return null;
    }

    public final boolean y() {
        r1 r1VarV;
        return (this.S || this.f3321y || this.f3319w || (r1VarV = v()) == null || (r1VarV.f3337b & 8) != 0) ? false : true;
    }

    public final void z(ArrayList arrayList) {
        w.a aVar = this.f3302f;
        w.b bVar = this.M;
        w.a aVar2 = bVar.f3569b;
        try {
            bVar.f3569b = aVar;
            aVar.f3566a.F(w.z.f3627c);
            if (arrayList.size() <= 0) {
                bVar.f3569b.f3566a.F(w.n.f3611c);
                bVar.f3573f = 0;
            } else {
                d3.h hVar = (d3.h) arrayList.get(0);
                x0 x0Var = (x0) hVar.f1052d;
                x0Var.getClass();
                throw null;
            }
        } finally {
            bVar.f3569b = aVar2;
        }
    }
}
