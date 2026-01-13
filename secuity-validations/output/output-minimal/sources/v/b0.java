package v;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import v.s0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b0 implements p0, o3, y2, g2, h0.r {
    private boolean A;
    private s3 B;
    private k2 C;
    private b0 D;
    private int E;
    private final k0 F;
    private final d0.n G;
    private final r H;
    private final m3.g I;
    private final boolean J;
    private int K;
    private u3.p L;

    /* renamed from: m, reason: collision with root package name */
    private final x f5154m;

    /* renamed from: n, reason: collision with root package name */
    private final d f5155n;

    /* renamed from: o, reason: collision with root package name */
    private final AtomicReference f5156o;

    /* renamed from: p, reason: collision with root package name */
    private final Object f5157p;

    /* renamed from: q, reason: collision with root package name */
    private final Set f5158q;

    /* renamed from: r, reason: collision with root package name */
    private final u3 f5159r;

    /* renamed from: s, reason: collision with root package name */
    private final i.m0 f5160s;

    /* renamed from: t, reason: collision with root package name */
    private final i.n0 f5161t;

    /* renamed from: u, reason: collision with root package name */
    private final i.n0 f5162u;

    /* renamed from: v, reason: collision with root package name */
    private final i.m0 f5163v;

    /* renamed from: w, reason: collision with root package name */
    private final w.a f5164w;

    /* renamed from: x, reason: collision with root package name */
    private final w.a f5165x;

    /* renamed from: y, reason: collision with root package name */
    private final i.m0 f5166y;

    /* renamed from: z, reason: collision with root package name */
    private i.m0 f5167z;

    public b0(x xVar, d dVar, m3.g gVar) {
        this.f5154m = xVar;
        this.f5155n = dVar;
        v3.h hVar = null;
        this.f5156o = new AtomicReference(null);
        this.f5157p = new Object();
        int i5 = 0;
        int i6 = 1;
        Set setL = new i.n0(i5, i6, hVar).l();
        this.f5158q = setL;
        u3 u3Var = new u3();
        if (xVar.d()) {
            u3Var.i();
        }
        if (xVar.f()) {
            u3Var.j();
        }
        this.f5159r = u3Var;
        this.f5160s = x.g.d(null, 1, null);
        this.f5161t = new i.n0(i5, i6, hVar);
        this.f5162u = new i.n0(i5, i6, hVar);
        this.f5163v = x.g.d(null, 1, null);
        w.a aVar = new w.a();
        this.f5164w = aVar;
        w.a aVar2 = new w.a();
        this.f5165x = aVar2;
        this.f5166y = x.g.d(null, 1, null);
        this.f5167z = x.g.d(null, 1, null);
        k0 k0Var = new k0(null, false, xVar, 3, null);
        this.F = k0Var;
        this.G = new d0.n();
        r rVar = new r(dVar, xVar, u3Var, setL, aVar, aVar2, k0Var, this);
        xVar.q(rVar);
        this.H = rVar;
        this.I = gVar;
        this.J = xVar instanceof f3;
        this.L = f.f5205a.b();
    }

    private final boolean F() {
        boolean z4;
        synchronized (this.f5157p) {
            z4 = true;
            if (this.K != 1) {
                z4 = false;
            }
            if (z4) {
                this.K = 0;
            }
        }
        return z4;
    }

    private final void G(u3.p pVar) {
        this.L = pVar;
        this.f5154m.a(this, pVar);
    }

    private final j2 H(boolean z4, u3.p pVar) {
        if (!(this.C == null)) {
            o2.b("A pausable composition is in progress");
        }
        k2 k2Var = new k2(this, this.f5154m, this.H, this.f5158q, pVar, z4, this.f5155n, this.f5157p);
        this.C = k2Var;
        return k2Var;
    }

    private final void I(u3.p pVar) {
        this.H.y1();
        G(pVar);
        this.H.v0();
    }

    private final void J() {
        Object andSet = this.f5156o.getAndSet(c0.f5175a);
        if (andSet != null) {
            if (v3.n.a(andSet, c0.f5175a)) {
                v.u("pending composition has not been applied");
                throw new i3.f();
            }
            if (andSet instanceof Set) {
                n((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                v.u("corrupt pendingModifications drain: " + this.f5156o);
                throw new i3.f();
            }
            for (Set set : (Set[]) andSet) {
                n(set, true);
            }
        }
    }

    private final void K() {
        Object andSet = this.f5156o.getAndSet(null);
        if (v3.n.a(andSet, c0.f5175a)) {
            return;
        }
        if (andSet instanceof Set) {
            n((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                n(set, false);
            }
            return;
        }
        if (andSet == null) {
            v.u("calling recordModificationsOf and applyChanges concurrently is not supported");
            throw new i3.f();
        }
        v.u("corrupt pendingModifications drain: " + this.f5156o);
        throw new i3.f();
    }

    private final void L() {
        Object andSet = this.f5156o.getAndSet(j3.n0.b());
        if (v3.n.a(andSet, c0.f5175a) || andSet == null) {
            return;
        }
        if (andSet instanceof Set) {
            n((Set) andSet, false);
            return;
        }
        if (!(andSet instanceof Object[])) {
            v.u("corrupt pendingModifications drain: " + this.f5156o);
            throw new i3.f();
        }
        for (Set set : (Set[]) andSet) {
            n(set, false);
        }
    }

    private final void M() {
        int i5 = this.K;
        if (!(i5 == 0)) {
            o2.b(i5 != 1 ? i5 != 2 ? i5 != 3 ? "" : "The composition is disposed" : "A previous pausable composition for this composition was cancelled. This composition must be disposed." : "The composition should be activated before setting content.");
        }
        if (this.C == null) {
            return;
        }
        o2.b("A pausable composition is in progress");
    }

    private final boolean O() {
        return this.H.E0();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a6 A[Catch: all -> 0x001e, EDGE_INSN: B:64:0x00a6->B:49:0x00a6 BREAK  A[LOOP:0: B:31:0x005d->B:45:0x009e], EDGE_INSN: B:65:0x00a6->B:49:0x00a6 BREAK  A[LOOP:0: B:31:0x005d->B:45:0x009e], TRY_LEAVE, TryCatch #0 {all -> 0x001e, blocks: (B:4:0x000b, B:6:0x0010, B:14:0x0023, B:16:0x0029, B:20:0x002f, B:21:0x0038, B:23:0x003c, B:24:0x0045, B:26:0x004d, B:28:0x0051, B:31:0x005d, B:33:0x006d, B:35:0x0079, B:37:0x0083, B:41:0x0092, B:45:0x009e, B:46:0x00a1, B:49:0x00a6), top: B:62:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final v.g1 R(v.w2 r21, v.b r22, java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 198
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.b0.R(v.w2, v.b, java.lang.Object):v.g1");
    }

    private final void S(Object obj) {
        Object objE = this.f5160s.e(obj);
        if (objE == null) {
            return;
        }
        if (!(objE instanceof i.n0)) {
            w2 w2Var = (w2) objE;
            if (w2Var.v(obj) == g1.f5284p) {
                x.g.a(this.f5166y, obj, w2Var);
                return;
            }
            return;
        }
        i.n0 n0Var = (i.n0) objE;
        Object[] objArr = n0Var.f2693b;
        long[] jArr = n0Var.f2692a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i5 = 0;
        while (true) {
            long j5 = jArr[i5];
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i6 = 8 - ((~(i5 - length)) >>> 31);
                for (int i7 = 0; i7 < i6; i7++) {
                    if ((255 & j5) < 128) {
                        w2 w2Var2 = (w2) objArr[(i5 << 3) + i7];
                        if (w2Var2.v(obj) == g1.f5284p) {
                            x.g.a(this.f5166y, obj, w2Var2);
                        }
                    }
                    j5 >>= 8;
                }
                if (i6 != 8) {
                    return;
                }
            }
            if (i5 == length) {
                return;
            } else {
                i5++;
            }
        }
    }

    private final h0.l T() {
        this.F.a();
        return null;
    }

    private final i.m0 X() {
        i.m0 m0Var = this.f5167z;
        this.f5167z = x.g.d(null, 1, null);
        return m0Var;
    }

    private final boolean Y(w2 w2Var, Object obj) {
        return k() && this.H.A1(w2Var, obj);
    }

    private final void i(Object obj, boolean z4) {
        Object objE = this.f5160s.e(obj);
        if (objE == null) {
            return;
        }
        if (!(objE instanceof i.n0)) {
            w2 w2Var = (w2) objE;
            if (x.g.g(this.f5166y, obj, w2Var) || w2Var.v(obj) == g1.f5281m) {
                return;
            }
            if (!w2Var.w() || z4) {
                this.f5161t.h(w2Var);
                return;
            } else {
                this.f5162u.h(w2Var);
                return;
            }
        }
        i.n0 n0Var = (i.n0) objE;
        Object[] objArr = n0Var.f2693b;
        long[] jArr = n0Var.f2692a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i5 = 0;
        while (true) {
            long j5 = jArr[i5];
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i6 = 8 - ((~(i5 - length)) >>> 31);
                for (int i7 = 0; i7 < i6; i7++) {
                    if ((255 & j5) < 128) {
                        w2 w2Var2 = (w2) objArr[(i5 << 3) + i7];
                        if (!x.g.g(this.f5166y, obj, w2Var2) && w2Var2.v(obj) != g1.f5281m) {
                            if (!w2Var2.w() || z4) {
                                this.f5161t.h(w2Var2);
                            } else {
                                this.f5162u.h(w2Var2);
                            }
                        }
                    }
                    j5 >>= 8;
                }
                if (i6 != 8) {
                    return;
                }
            }
            if (i5 == length) {
                return;
            } else {
                i5++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void n(java.util.Set r36, boolean r37) {
        /*
            Method dump skipped, instructions count: 934
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.b0.n(java.util.Set, boolean):void");
    }

    /* JADX WARN: Finally extract failed */
    private final void q(w.a aVar) {
        d dVarE;
        d0.n nVarF;
        long[] jArr;
        long[] jArr2;
        long j5;
        char c5;
        long j6;
        int i5;
        boolean zD;
        long[] jArr3;
        this.G.r(this.f5158q, this.H.I0());
        try {
            if (aVar.c()) {
                try {
                    if (this.f5165x.c() && this.C == null) {
                        this.G.j();
                    }
                } finally {
                }
            } else {
                d0.u uVar = d0.u.f1560a;
                Object objA = uVar.a("Compose:applyChanges");
                try {
                    k2 k2Var = this.C;
                    if (k2Var == null || (dVarE = k2Var.e()) == null) {
                        dVarE = this.f5155n;
                    }
                    k2 k2Var2 = this.C;
                    if (k2Var2 == null || (nVarF = k2Var2.f()) == null) {
                        nVarF = this.G;
                    }
                    dVarE.f();
                    x3 x3VarX = this.f5159r.x();
                    int i6 = 0;
                    try {
                        aVar.b(dVarE, x3VarX, nVarF, this.H.I0());
                        i3.x xVar = i3.x.f2830a;
                        x3VarX.J(true);
                        dVarE.h();
                        uVar.b(objA);
                        this.G.m();
                        this.G.n();
                        if (this.A) {
                            objA = uVar.a("Compose:unobserve");
                            try {
                                this.A = false;
                                i.m0 m0Var = this.f5160s;
                                long[] jArr4 = m0Var.f2674a;
                                int length = jArr4.length - 2;
                                if (length >= 0) {
                                    int i7 = 0;
                                    while (true) {
                                        long j7 = jArr4[i7];
                                        char c6 = 7;
                                        long j8 = -9187201950435737472L;
                                        if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i8 = 8;
                                            int i9 = 8 - ((~(i7 - length)) >>> 31);
                                            int i10 = i6;
                                            while (i10 < i9) {
                                                if ((j7 & 255) < 128) {
                                                    int i11 = (i7 << 3) + i10;
                                                    c5 = c6;
                                                    Object obj = m0Var.f2675b[i11];
                                                    Object obj2 = m0Var.f2676c[i11];
                                                    j6 = j8;
                                                    if (obj2 instanceof i.n0) {
                                                        v3.n.c(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                                        i.n0 n0Var = (i.n0) obj2;
                                                        Object[] objArr = n0Var.f2693b;
                                                        long[] jArr5 = n0Var.f2692a;
                                                        int length2 = jArr5.length - 2;
                                                        if (length2 >= 0) {
                                                            j5 = j7;
                                                            int i12 = i8;
                                                            int i13 = 0;
                                                            while (true) {
                                                                long j9 = jArr5[i13];
                                                                Object[] objArr2 = objArr;
                                                                long[] jArr6 = jArr5;
                                                                if ((((~j9) << c5) & j9 & j6) != j6) {
                                                                    int i14 = 8 - ((~(i13 - length2)) >>> 31);
                                                                    int i15 = 0;
                                                                    while (i15 < i14) {
                                                                        if ((j9 & 255) < 128) {
                                                                            jArr3 = jArr4;
                                                                            int i16 = (i13 << 3) + i15;
                                                                            if (!((w2) objArr2[i16]).u()) {
                                                                                n0Var.A(i16);
                                                                            }
                                                                        } else {
                                                                            jArr3 = jArr4;
                                                                        }
                                                                        j9 >>= i12;
                                                                        i15++;
                                                                        jArr4 = jArr3;
                                                                    }
                                                                    jArr2 = jArr4;
                                                                    if (i14 != i12) {
                                                                        break;
                                                                    }
                                                                } else {
                                                                    jArr2 = jArr4;
                                                                }
                                                                if (i13 == length2) {
                                                                    break;
                                                                }
                                                                i13++;
                                                                objArr = objArr2;
                                                                jArr5 = jArr6;
                                                                jArr4 = jArr2;
                                                                i12 = 8;
                                                            }
                                                        } else {
                                                            jArr2 = jArr4;
                                                            j5 = j7;
                                                        }
                                                        zD = n0Var.d();
                                                    } else {
                                                        jArr2 = jArr4;
                                                        j5 = j7;
                                                        v3.n.c(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                                        zD = !((w2) obj2).u();
                                                    }
                                                    if (zD) {
                                                        m0Var.u(i11);
                                                    }
                                                    i5 = 8;
                                                } else {
                                                    jArr2 = jArr4;
                                                    j5 = j7;
                                                    c5 = c6;
                                                    j6 = j8;
                                                    i5 = i8;
                                                }
                                                j7 = j5 >> i5;
                                                i10++;
                                                i8 = i5;
                                                c6 = c5;
                                                j8 = j6;
                                                jArr4 = jArr2;
                                            }
                                            jArr = jArr4;
                                            if (i9 != i8) {
                                                break;
                                            }
                                        } else {
                                            jArr = jArr4;
                                        }
                                        if (i7 == length) {
                                            break;
                                        }
                                        i7++;
                                        jArr4 = jArr;
                                        i6 = 0;
                                    }
                                }
                                u();
                                i3.x xVar2 = i3.x.f2830a;
                                d0.u.f1560a.b(objA);
                            } finally {
                                d0.u.f1560a.b(objA);
                            }
                        }
                        try {
                            if (this.f5165x.c() && this.C == null) {
                                this.G.j();
                            }
                        } finally {
                        }
                    } catch (Throwable th) {
                        x3VarX.J(false);
                        throw th;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                if (this.f5165x.c() && this.C == null) {
                    this.G.j();
                }
                throw th3;
            } finally {
            }
        }
    }

    private final void u() {
        char c5;
        long j5;
        long j6;
        long j7;
        long[] jArr;
        long[] jArr2;
        long j8;
        int i5;
        char c6;
        long j9;
        long j10;
        int i6;
        boolean zD;
        long[] jArr3;
        int i7;
        int i8;
        i.m0 m0Var = this.f5163v;
        long[] jArr4 = m0Var.f2674a;
        int length = jArr4.length - 2;
        char c7 = 7;
        long j11 = -9187201950435737472L;
        int i9 = 8;
        if (length >= 0) {
            int i10 = 0;
            long j12 = 128;
            while (true) {
                long j13 = jArr4[i10];
                j6 = 255;
                if ((((~j13) << c7) & j13 & j11) != j11) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j13 & 255) < j12) {
                            c6 = c7;
                            int i13 = (i10 << 3) + i12;
                            j9 = j11;
                            Object obj = m0Var.f2675b[i13];
                            Object obj2 = m0Var.f2676c[i13];
                            if (obj2 instanceof i.n0) {
                                v3.n.c(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                i.n0 n0Var = (i.n0) obj2;
                                Object[] objArr = n0Var.f2693b;
                                long[] jArr5 = n0Var.f2692a;
                                int length2 = jArr5.length - 2;
                                if (length2 >= 0) {
                                    j10 = j12;
                                    int i14 = 0;
                                    int i15 = i9;
                                    while (true) {
                                        int i16 = length2;
                                        long j14 = jArr5[i14];
                                        j8 = j13;
                                        if ((((~j14) << c6) & j14 & j9) != j9) {
                                            int i17 = 8 - ((~(i14 - i16)) >>> 31);
                                            int i18 = 0;
                                            while (i18 < i17) {
                                                if ((j14 & 255) < j10) {
                                                    jArr3 = jArr4;
                                                    int i19 = (i14 << 3) + i18;
                                                    i7 = i18;
                                                    i8 = i12;
                                                    if (!x.g.e(this.f5160s, (s0) objArr[i19])) {
                                                        n0Var.A(i19);
                                                    }
                                                } else {
                                                    jArr3 = jArr4;
                                                    i7 = i18;
                                                    i8 = i12;
                                                }
                                                j14 >>= i15;
                                                i18 = i7 + 1;
                                                i12 = i8;
                                                jArr4 = jArr3;
                                            }
                                            jArr2 = jArr4;
                                            i5 = i12;
                                            if (i17 != i15) {
                                                break;
                                            }
                                        } else {
                                            jArr2 = jArr4;
                                            i5 = i12;
                                        }
                                        length2 = i16;
                                        if (i14 == length2) {
                                            break;
                                        }
                                        i14++;
                                        j13 = j8;
                                        i12 = i5;
                                        jArr4 = jArr2;
                                        i15 = 8;
                                    }
                                } else {
                                    jArr2 = jArr4;
                                    j8 = j13;
                                    i5 = i12;
                                    j10 = j12;
                                }
                                zD = n0Var.d();
                            } else {
                                jArr2 = jArr4;
                                j8 = j13;
                                i5 = i12;
                                j10 = j12;
                                v3.n.c(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                zD = !x.g.e(this.f5160s, (s0) obj2);
                            }
                            if (zD) {
                                m0Var.u(i13);
                            }
                            i6 = 8;
                        } else {
                            jArr2 = jArr4;
                            j8 = j13;
                            i5 = i12;
                            c6 = c7;
                            j9 = j11;
                            j10 = j12;
                            i6 = i9;
                        }
                        j13 = j8 >> i6;
                        i12 = i5 + 1;
                        i9 = i6;
                        c7 = c6;
                        j11 = j9;
                        j12 = j10;
                        jArr4 = jArr2;
                    }
                    jArr = jArr4;
                    c5 = c7;
                    j5 = j11;
                    j7 = j12;
                    if (i11 != i9) {
                        break;
                    }
                } else {
                    jArr = jArr4;
                    c5 = c7;
                    j5 = j11;
                    j7 = j12;
                }
                if (i10 == length) {
                    break;
                }
                i10++;
                c7 = c5;
                j11 = j5;
                j12 = j7;
                jArr4 = jArr;
                i9 = 8;
            }
        } else {
            c5 = 7;
            j5 = -9187201950435737472L;
            j6 = 255;
            j7 = 128;
        }
        if (!this.f5162u.e()) {
            return;
        }
        i.n0 n0Var2 = this.f5162u;
        Object[] objArr2 = n0Var2.f2693b;
        long[] jArr6 = n0Var2.f2692a;
        int length3 = jArr6.length - 2;
        if (length3 < 0) {
            return;
        }
        int i20 = 0;
        while (true) {
            long j15 = jArr6[i20];
            if ((((~j15) << c5) & j15 & j5) != j5) {
                int i21 = 8 - ((~(i20 - length3)) >>> 31);
                for (int i22 = 0; i22 < i21; i22++) {
                    if ((j15 & j6) < j7) {
                        int i23 = (i20 << 3) + i22;
                        if (!((w2) objArr2[i23]).w()) {
                            n0Var2.A(i23);
                        }
                    }
                    j15 >>= 8;
                }
                if (i21 != 8) {
                    return;
                }
            }
            if (i20 == length3) {
                return;
            } else {
                i20++;
            }
        }
    }

    @Override // v.w
    public boolean A() {
        return this.K == 3;
    }

    @Override // v.p0
    public void B(u3.a aVar) {
        this.H.Z0(aVar);
    }

    @Override // v.p0
    public boolean C() {
        synchronized (this.f5157p) {
            k2 k2Var = this.C;
            if (k2Var != null && !k2Var.g()) {
                k2Var.i();
                return false;
            }
            J();
            try {
                i.m0 m0VarX = X();
                try {
                    boolean zB1 = this.H.b1(m0VarX, this.B);
                    if (!zB1) {
                        K();
                    }
                    return zB1;
                } catch (Throwable th) {
                    this.f5167z = m0VarX;
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    if (!this.f5158q.isEmpty()) {
                        d0.n nVar = this.G;
                        try {
                            nVar.r(this.f5158q, this.H.I0());
                            nVar.j();
                            nVar.i();
                        } catch (Throwable th3) {
                            nVar.i();
                            throw th3;
                        }
                    }
                    throw th2;
                } catch (Throwable th4) {
                    w();
                    throw th4;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.util.Set[]] */
    @Override // v.p0
    public void D(Set set) {
        Object obj;
        Set setT;
        do {
            obj = this.f5156o.get();
            if (obj == null || v3.n.a(obj, c0.f5175a)) {
                setT = set;
            } else if (obj instanceof Set) {
                setT = new Set[]{obj, set};
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.f5156o).toString());
                }
                v3.n.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.collections.Set<kotlin.Any>>");
                setT = j3.k.t((Set[]) obj, set);
            }
        } while (!a0.a(this.f5156o, obj, setT));
        if (obj == null) {
            synchronized (this.f5157p) {
                K();
                i3.x xVar = i3.x.f2830a;
            }
        }
    }

    @Override // v.p0
    public void E() {
        synchronized (this.f5157p) {
            try {
                for (Object obj : this.f5159r.p()) {
                    w2 w2Var = obj instanceof w2 ? (w2) obj : null;
                    if (w2Var != null) {
                        w2Var.invalidate();
                    }
                }
                i3.x xVar = i3.x.f2830a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final List N(b bVar) {
        long[] jArr;
        long[] jArr2;
        int i5;
        int i6;
        long j5;
        char c5;
        long j6;
        int i7;
        boolean zD;
        Object[] objArr;
        int i8;
        long j7;
        Object[] objArr2;
        if (x.g.f(this.f5167z) <= 0) {
            return j3.q.k();
        }
        ArrayList arrayList = new ArrayList();
        u3 u3Var = this.f5159r;
        i.m0 m0Var = this.f5167z;
        long[] jArr3 = m0Var.f2674a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i9 = 0;
            while (true) {
                long j8 = jArr3[i9];
                char c6 = 7;
                long j9 = -9187201950435737472L;
                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i10 = 8;
                    int i11 = 8 - ((~(i9 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j8 & 255) < 128) {
                            c5 = c6;
                            int i13 = (i9 << 3) + i12;
                            j6 = j9;
                            Object obj = m0Var.f2675b[i13];
                            Object obj2 = m0Var.f2676c[i13];
                            int i14 = i10;
                            v3.n.c(obj, "null cannot be cast to non-null type Key of androidx.compose.runtime.collection.ScopeMap");
                            if (obj2 instanceof i.n0) {
                                v3.n.c(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                i.n0 n0Var = (i.n0) obj2;
                                Object[] objArr3 = n0Var.f2693b;
                                long[] jArr4 = n0Var.f2692a;
                                jArr2 = jArr3;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    j5 = j8;
                                    int i15 = 0;
                                    while (true) {
                                        long j10 = jArr4[i15];
                                        i5 = length;
                                        i6 = i12;
                                        if ((((~j10) << c5) & j10 & j6) != j6) {
                                            int i16 = 8 - ((~(i15 - length2)) >>> 31);
                                            int i17 = 0;
                                            while (i17 < i16) {
                                                if ((j10 & 255) < 128) {
                                                    i8 = i17;
                                                    int i18 = (i15 << 3) + i8;
                                                    j7 = j10;
                                                    Object obj3 = objArr3[i18];
                                                    w2 w2Var = (w2) obj;
                                                    objArr2 = objArr3;
                                                    b bVarH = w2Var.h();
                                                    if (bVarH != null && u3Var.v(bVar, bVarH)) {
                                                        arrayList.add(i3.t.a(w2Var, obj3));
                                                        n0Var.A(i18);
                                                    }
                                                } else {
                                                    i8 = i17;
                                                    j7 = j10;
                                                    objArr2 = objArr3;
                                                }
                                                j10 = j7 >> i14;
                                                i17 = i8 + 1;
                                                objArr3 = objArr2;
                                            }
                                            objArr = objArr3;
                                            if (i16 != i14) {
                                                break;
                                            }
                                        } else {
                                            objArr = objArr3;
                                        }
                                        if (i15 == length2) {
                                            break;
                                        }
                                        i15++;
                                        length = i5;
                                        i12 = i6;
                                        objArr3 = objArr;
                                        i14 = 8;
                                    }
                                } else {
                                    i5 = length;
                                    i6 = i12;
                                    j5 = j8;
                                }
                                zD = n0Var.d();
                            } else {
                                jArr2 = jArr3;
                                i5 = length;
                                i6 = i12;
                                j5 = j8;
                                v3.n.c(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                w2 w2Var2 = (w2) obj;
                                b bVarH2 = w2Var2.h();
                                if (bVarH2 == null || !u3Var.v(bVar, bVarH2)) {
                                    zD = false;
                                } else {
                                    arrayList.add(i3.t.a(w2Var2, obj2));
                                    zD = true;
                                }
                            }
                            if (zD) {
                                m0Var.u(i13);
                            }
                            i7 = 8;
                        } else {
                            jArr2 = jArr3;
                            i5 = length;
                            i6 = i12;
                            j5 = j8;
                            c5 = c6;
                            j6 = j9;
                            i7 = i10;
                        }
                        j8 = j5 >> i7;
                        i10 = i7;
                        c6 = c5;
                        j9 = j6;
                        jArr3 = jArr2;
                        length = i5;
                        i12 = i6 + 1;
                    }
                    jArr = jArr3;
                    int i19 = length;
                    if (i11 != i10) {
                        break;
                    }
                    length = i19;
                } else {
                    jArr = jArr3;
                }
                if (i9 == length) {
                    break;
                }
                i9++;
                jArr3 = jArr;
            }
        }
        return arrayList;
    }

    public final k0 P() {
        return this.F;
    }

    public final u3 Q() {
        return this.f5159r;
    }

    public final void U(i.y0 y0Var) {
        this.C = null;
        if (y0Var != null) {
            this.G.q(y0Var);
            this.K = 2;
        }
    }

    public final void V(s0 s0Var) {
        if (x.g.e(this.f5160s, s0Var)) {
            return;
        }
        x.g.h(this.f5163v, s0Var);
    }

    public final void W(Object obj, w2 w2Var) {
        x.g.g(this.f5160s, obj, w2Var);
    }

    public final void Z() {
        synchronized (this.f5157p) {
            L();
            i.m0 m0VarX = X();
            try {
                this.H.C1(m0VarX);
                i3.x xVar = i3.x.f2830a;
            } finally {
            }
        }
    }

    @Override // v.w
    public void a() {
        synchronized (this.f5157p) {
            try {
                if (this.H.T0()) {
                    o2.b("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                }
                if (this.K != 3) {
                    this.K = 3;
                    this.L = f.f5205a.a();
                    w.a aVarH0 = this.H.H0();
                    if (aVarH0 != null) {
                        q(aVarH0);
                    }
                    boolean z4 = this.f5159r.o() > 0;
                    if (z4 || !this.f5158q.isEmpty()) {
                        d0.n nVar = this.G;
                        try {
                            nVar.r(this.f5158q, this.H.I0());
                            if (z4) {
                                this.f5155n.f();
                                x3 x3VarX = this.f5159r.x();
                                try {
                                    v.O(x3VarX, this.G);
                                    i3.x xVar = i3.x.f2830a;
                                    x3VarX.J(true);
                                    this.f5155n.clear();
                                    this.f5155n.h();
                                    nVar.m();
                                } catch (Throwable th) {
                                    x3VarX.J(false);
                                    throw th;
                                }
                            }
                            nVar.j();
                            nVar.i();
                        } catch (Throwable th2) {
                            nVar.i();
                            throw th2;
                        }
                    }
                    this.H.o0();
                }
                i3.x xVar2 = i3.x.f2830a;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        this.f5154m.v(this);
    }

    @Override // v.p0, v.y2
    public void b(Object obj) {
        w2 w2VarG0;
        int i5;
        int i6;
        int i7;
        if (O() || (w2VarG0 = this.H.G0()) == null) {
            return;
        }
        int i8 = 1;
        w2VarG0.O(true);
        boolean z4 = w2VarG0.z(obj);
        T();
        if (z4) {
            return;
        }
        if (obj instanceof f0.l0) {
            ((f0.l0) obj).q(f0.h.a(1));
        }
        x.g.a(this.f5160s, obj, w2VarG0);
        if (obj instanceof s0) {
            s0 s0Var = (s0) obj;
            s0.a aVarN = s0Var.n();
            x.g.h(this.f5163v, obj);
            i.p0 p0VarB = aVarN.b();
            Object[] objArr = p0VarB.f2625b;
            long[] jArr = p0VarB.f2624a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i9 = 0;
                while (true) {
                    long j5 = jArr[i9];
                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i10 = 8;
                        int i11 = 8 - ((~(i9 - length)) >>> 31);
                        int i12 = 0;
                        while (i12 < i11) {
                            if ((j5 & 255) < 128) {
                                i6 = i8;
                                f0.k0 k0Var = (f0.k0) objArr[(i9 << 3) + i12];
                                if (k0Var instanceof f0.l0) {
                                    i7 = i10;
                                    ((f0.l0) k0Var).q(f0.h.a(i6));
                                } else {
                                    i7 = i10;
                                }
                                x.g.a(this.f5163v, k0Var, obj);
                            } else {
                                i6 = i8;
                                i7 = i10;
                            }
                            j5 >>= i7;
                            i12++;
                            i8 = i6;
                            i10 = i7;
                        }
                        i5 = i8;
                        if (i11 != i10) {
                            break;
                        }
                    } else {
                        i5 = i8;
                    }
                    if (i9 == length) {
                        break;
                    }
                    i9++;
                    i8 = i5;
                }
            }
            w2VarG0.y(s0Var, aVarN.a());
        }
    }

    @Override // v.p0
    public void c(u3.p pVar) {
        try {
            synchronized (this.f5157p) {
                J();
                try {
                    this.H.h0(X(), pVar, this.B);
                    i3.x xVar = i3.x.f2830a;
                } finally {
                }
            }
        } catch (Throwable th) {
            try {
                if (!this.f5158q.isEmpty()) {
                    d0.n nVar = this.G;
                    try {
                        nVar.r(this.f5158q, this.H.I0());
                        nVar.j();
                        nVar.i();
                    } catch (Throwable th2) {
                        nVar.i();
                        throw th2;
                    }
                }
                throw th;
            } catch (Throwable th3) {
                w();
                throw th3;
            }
        }
    }

    @Override // v.o3
    public void d(u3.p pVar) {
        F();
        M();
        I(pVar);
    }

    @Override // v.o3
    public void deactivate() {
        synchronized (this.f5157p) {
            try {
                if (!(this.C == null)) {
                    o2.b("Deactivate is not supported while pausable composition is in progress");
                }
                boolean z4 = this.f5159r.o() > 0;
                if (z4 || !this.f5158q.isEmpty()) {
                    d0.u uVar = d0.u.f1560a;
                    Object objA = uVar.a("Compose:deactivate");
                    try {
                        d0.n nVar = this.G;
                        try {
                            nVar.r(this.f5158q, this.H.I0());
                            if (z4) {
                                this.f5155n.f();
                                x3 x3VarX = this.f5159r.x();
                                try {
                                    v.v(x3VarX, this.G);
                                    i3.x xVar = i3.x.f2830a;
                                    x3VarX.J(true);
                                    this.f5155n.h();
                                    nVar.m();
                                } catch (Throwable th) {
                                    x3VarX.J(false);
                                    throw th;
                                }
                            }
                            nVar.j();
                            nVar.i();
                            i3.x xVar2 = i3.x.f2830a;
                            uVar.b(objA);
                        } catch (Throwable th2) {
                            nVar.i();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        d0.u.f1560a.b(objA);
                        throw th3;
                    }
                }
                x.g.b(this.f5160s);
                x.g.b(this.f5163v);
                x.g.b(this.f5167z);
                this.f5164w.a();
                this.f5165x.a();
                this.H.n0();
                this.K = 1;
                i3.x xVar3 = i3.x.f2830a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // v.y2
    public void e(w2 w2Var) {
        this.A = true;
        T();
    }

    @Override // v.y2
    public g1 f(w2 w2Var, Object obj) {
        b0 b0Var;
        if (w2Var.j()) {
            w2Var.F(true);
        }
        b bVarH = w2Var.h();
        if (bVarH == null || !bVarH.b()) {
            return g1.f5281m;
        }
        if (!this.f5159r.y(bVarH)) {
            synchronized (this.f5157p) {
                b0Var = this.D;
            }
            return (b0Var == null || !b0Var.Y(w2Var, obj)) ? g1.f5281m : g1.f5284p;
        }
        if (!w2Var.i()) {
            return g1.f5281m;
        }
        g1 g1VarR = R(w2Var, bVarH, obj);
        if (g1VarR != g1.f5281m) {
            T();
        }
        return g1VarR;
    }

    @Override // v.p0
    public void h() {
        synchronized (this.f5157p) {
            try {
                q(this.f5164w);
                K();
                i3.x xVar = i3.x.f2830a;
            } catch (Throwable th) {
                try {
                    if (!this.f5158q.isEmpty()) {
                        d0.n nVar = this.G;
                        try {
                            nVar.r(this.f5158q, this.H.I0());
                            nVar.j();
                            nVar.i();
                        } catch (Throwable th2) {
                            nVar.i();
                            throw th2;
                        }
                    }
                    throw th;
                } catch (Throwable th3) {
                    w();
                    throw th3;
                }
            }
        }
    }

    @Override // v.w
    public void j(u3.p pVar) {
        boolean zF = F();
        M();
        if (zF) {
            I(pVar);
        } else {
            G(pVar);
        }
    }

    @Override // v.p0
    public boolean k() {
        return this.H.T0();
    }

    @Override // v.p0
    public void l(List list) {
        int size = list.size();
        boolean z4 = false;
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                z4 = true;
                break;
            } else if (!v3.n.a(((r1) ((i3.n) list.get(i5)).c()).b(), this)) {
                break;
            } else {
                i5++;
            }
        }
        if (!z4) {
            v.t("Check failed");
        }
        try {
            this.H.P0(list);
            i3.x xVar = i3.x.f2830a;
        } catch (Throwable th) {
            try {
                if (!this.f5158q.isEmpty()) {
                    d0.n nVar = this.G;
                    try {
                        nVar.r(this.f5158q, this.H.I0());
                        nVar.j();
                        nVar.i();
                    } catch (Throwable th2) {
                        nVar.i();
                        throw th2;
                    }
                }
                throw th;
            } catch (Throwable th3) {
                w();
                throw th3;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    @Override // v.p0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = r14.f5157p
            monitor-enter(r0)
            r14.S(r15)     // Catch: java.lang.Throwable -> L4f
            i.m0 r1 = r14.f5163v     // Catch: java.lang.Throwable -> L4f
            java.lang.Object r15 = r1.e(r15)     // Catch: java.lang.Throwable -> L4f
            if (r15 == 0) goto L61
            boolean r1 = r15 instanceof i.n0     // Catch: java.lang.Throwable -> L4f
            if (r1 == 0) goto L5c
            i.n0 r15 = (i.n0) r15     // Catch: java.lang.Throwable -> L4f
            java.lang.Object[] r1 = r15.f2693b     // Catch: java.lang.Throwable -> L4f
            long[] r15 = r15.f2692a     // Catch: java.lang.Throwable -> L4f
            int r2 = r15.length     // Catch: java.lang.Throwable -> L4f
            int r2 = r2 + (-2)
            if (r2 < 0) goto L61
            r3 = 0
            r4 = r3
        L1f:
            r5 = r15[r4]     // Catch: java.lang.Throwable -> L4f
            long r7 = ~r5     // Catch: java.lang.Throwable -> L4f
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L57
            int r7 = r4 - r2
            int r7 = ~r7     // Catch: java.lang.Throwable -> L4f
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L39:
            if (r9 >= r7) goto L55
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L51
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]     // Catch: java.lang.Throwable -> L4f
            v.s0 r10 = (v.s0) r10     // Catch: java.lang.Throwable -> L4f
            r14.S(r10)     // Catch: java.lang.Throwable -> L4f
            goto L51
        L4f:
            r15 = move-exception
            goto L65
        L51:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L39
        L55:
            if (r7 != r8) goto L61
        L57:
            if (r4 == r2) goto L61
            int r4 = r4 + 1
            goto L1f
        L5c:
            v.s0 r15 = (v.s0) r15     // Catch: java.lang.Throwable -> L4f
            r14.S(r15)     // Catch: java.lang.Throwable -> L4f
        L61:
            i3.x r15 = i3.x.f2830a     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r0)
            return
        L65:
            monitor-exit(r0)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: v.b0.m(java.lang.Object):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0050, code lost:
    
        return true;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    @Override // v.p0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean o(java.util.Set r15) {
        /*
            r14 = this;
            boolean r0 = r15 instanceof x.e
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L5c
            x.e r15 = (x.e) r15
            i.y0 r15 = r15.b()
            java.lang.Object[] r0 = r15.f2693b
            long[] r15 = r15.f2692a
            int r3 = r15.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L7d
            r4 = r1
        L16:
            r5 = r15[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L57
            int r7 = r4 - r3
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r1
        L30:
            if (r9 >= r7) goto L55
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L51
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r0[r10]
            i.m0 r11 = r14.f5160s
            boolean r11 = x.g.e(r11, r10)
            if (r11 != 0) goto L50
            i.m0 r11 = r14.f5163v
            boolean r10 = x.g.e(r11, r10)
            if (r10 == 0) goto L51
        L50:
            return r2
        L51:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L30
        L55:
            if (r7 != r8) goto L7d
        L57:
            if (r4 == r3) goto L7d
            int r4 = r4 + 1
            goto L16
        L5c:
            java.lang.Iterable r15 = (java.lang.Iterable) r15
            java.util.Iterator r15 = r15.iterator()
        L62:
            boolean r0 = r15.hasNext()
            if (r0 == 0) goto L7d
            java.lang.Object r0 = r15.next()
            i.m0 r3 = r14.f5160s
            boolean r3 = x.g.e(r3, r0)
            if (r3 != 0) goto L7c
            i.m0 r3 = r14.f5163v
            boolean r0 = x.g.e(r3, r0)
            if (r0 == 0) goto L62
        L7c:
            return r2
        L7d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: v.b0.o(java.util.Set):boolean");
    }

    @Override // v.p0
    public s3 p(s3 s3Var) {
        s3 s3Var2 = this.B;
        this.B = s3Var;
        return s3Var2;
    }

    @Override // v.w
    public boolean r() {
        boolean z4;
        synchronized (this.f5157p) {
            z4 = x.g.f(this.f5167z) > 0;
        }
        return z4;
    }

    @Override // v.p0
    public void s(q1 q1Var) {
        d0.n nVar = this.G;
        try {
            nVar.r(this.f5158q, this.H.I0());
            x3 x3VarX = q1Var.a().x();
            try {
                v.O(x3VarX, this.G);
                i3.x xVar = i3.x.f2830a;
                x3VarX.J(true);
                nVar.m();
            } catch (Throwable th) {
                x3VarX.J(false);
                throw th;
            }
        } finally {
            nVar.i();
        }
    }

    @Override // v.g2
    public j2 t(u3.p pVar) {
        F();
        M();
        return H(true, pVar);
    }

    @Override // v.p0
    public void v() {
        synchronized (this.f5157p) {
            try {
                if (this.f5165x.d()) {
                    q(this.f5165x);
                }
                i3.x xVar = i3.x.f2830a;
            } catch (Throwable th) {
                try {
                    if (!this.f5158q.isEmpty()) {
                        d0.n nVar = this.G;
                        try {
                            nVar.r(this.f5158q, this.H.I0());
                            nVar.j();
                            nVar.i();
                        } catch (Throwable th2) {
                            nVar.i();
                            throw th2;
                        }
                    }
                    throw th;
                } catch (Throwable th3) {
                    w();
                    throw th3;
                }
            }
        }
    }

    @Override // v.p0
    public void w() {
        this.f5156o.set(null);
        this.f5164w.a();
        this.f5165x.a();
        if (this.f5158q.isEmpty()) {
            return;
        }
        d0.n nVar = this.G;
        try {
            nVar.r(this.f5158q, this.H.I0());
            nVar.j();
        } finally {
            nVar.i();
        }
    }

    @Override // v.p0
    public void x() {
        d0.n nVar;
        synchronized (this.f5157p) {
            try {
                this.H.e0();
                if (!this.f5158q.isEmpty()) {
                    nVar = this.G;
                    try {
                        nVar.r(this.f5158q, this.H.I0());
                        nVar.j();
                        nVar.i();
                    } finally {
                    }
                }
                i3.x xVar = i3.x.f2830a;
            } catch (Throwable th) {
                try {
                    if (!this.f5158q.isEmpty()) {
                        nVar = this.G;
                        try {
                            nVar.r(this.f5158q, this.H.I0());
                            nVar.j();
                            nVar.i();
                        } finally {
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    w();
                    throw th2;
                }
            }
        }
    }

    @Override // v.p0
    public Object y(p0 p0Var, int i5, u3.a aVar) {
        if (p0Var == null || v3.n.a(p0Var, this) || i5 < 0) {
            return aVar.a();
        }
        this.D = (b0) p0Var;
        this.E = i5;
        try {
            return aVar.a();
        } finally {
            this.D = null;
            this.E = 0;
        }
    }

    @Override // v.g2
    public j2 z(u3.p pVar) {
        return H(F(), pVar);
    }

    public /* synthetic */ b0(x xVar, d dVar, m3.g gVar, int i5, v3.h hVar) {
        this(xVar, dVar, (i5 & 4) != 0 ? null : gVar);
    }
}
