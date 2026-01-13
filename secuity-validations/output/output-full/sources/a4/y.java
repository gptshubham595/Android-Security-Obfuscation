package a4;

import java.util.Arrays;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class y extends b implements z3.z, z3.e, z3.f, o {

    /* renamed from: h, reason: collision with root package name */
    public final int f111h = 1;

    /* renamed from: i, reason: collision with root package name */
    public final int f112i = Integer.MAX_VALUE;

    /* renamed from: j, reason: collision with root package name */
    public final y3.a f113j = y3.a.f3775e;

    /* renamed from: k, reason: collision with root package name */
    public Object[] f114k;

    /* renamed from: l, reason: collision with root package name */
    public long f115l;

    /* renamed from: m, reason: collision with root package name */
    public long f116m;

    /* renamed from: n, reason: collision with root package name */
    public int f117n;

    /* renamed from: o, reason: collision with root package name */
    public int f118o;

    public y(int i4) {
        r(Integer.valueOf(i4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0082 A[Catch: all -> 0x0036, TRY_ENTER, TryCatch #1 {all -> 0x0036, blocks: (B:15:0x002f, B:32:0x0078, B:35:0x0082, B:39:0x0095, B:42:0x009c, B:43:0x00a0, B:44:0x00a1, B:22:0x0049), top: B:53:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v1, types: [a4.b] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4, types: [a4.y] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [z3.f] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v2, types: [a4.d] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [z3.t] */
    /* JADX WARN: Type inference failed for: r9v8, types: [z3.t] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00af -> B:16:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void k(a4.y r8, z3.f r9, h3.d r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof z3.r
            if (r0 == 0) goto L13
            r0 = r10
            z3.r r0 = (z3.r) r0
            int r1 = r0.f4053m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4053m = r1
            goto L18
        L13:
            z3.r r0 = new z3.r
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f4051k
            int r1 = r0.f4053m
            r2 = 3
            r3 = 2
            if (r1 == 0) goto L5c
            r8 = 1
            if (r1 == r8) goto L4d
            if (r1 == r3) goto L41
            if (r1 != r2) goto L39
            w3.n0 r8 = r0.f4050j
            z3.t r9 = r0.f4049i
            z3.f r1 = r0.f4048h
            a4.y r4 = r0.f4047g
            r3.a.M(r10)     // Catch: java.lang.Throwable -> L36
        L32:
            r10 = r1
            r1 = r8
            r8 = r4
            goto L75
        L36:
            r8 = move-exception
            goto Lb5
        L39:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L41:
            w3.n0 r8 = r0.f4050j
            z3.t r9 = r0.f4049i
            z3.f r1 = r0.f4048h
            a4.y r4 = r0.f4047g
            r3.a.M(r10)     // Catch: java.lang.Throwable -> L36
            goto L78
        L4d:
            z3.t r9 = r0.f4049i
            z3.f r8 = r0.f4048h
            a4.y r1 = r0.f4047g
            r3.a.M(r10)     // Catch: java.lang.Throwable -> L59
            r10 = r8
            r8 = r1
            goto L68
        L59:
            r8 = move-exception
            r4 = r1
            goto Lb5
        L5c:
            r3.a.M(r10)
            a4.d r10 = r8.d()
            z3.t r10 = (z3.t) r10
            r7 = r10
            r10 = r9
            r9 = r7
        L68:
            h3.i r1 = r0.f1845e     // Catch: java.lang.Throwable -> Lb2
            p3.g.b(r1)     // Catch: java.lang.Throwable -> Lb2
            w3.q r4 = w3.q.f3700e     // Catch: java.lang.Throwable -> Lb2
            h3.g r1 = r1.c(r4)     // Catch: java.lang.Throwable -> Lb2
            w3.n0 r1 = (w3.n0) r1     // Catch: java.lang.Throwable -> Lb2
        L75:
            r4 = r8
            r8 = r1
            r1 = r10
        L78:
            java.lang.Object r10 = r4.u(r9)     // Catch: java.lang.Throwable -> L36
            b4.u r5 = z3.s.f4054a     // Catch: java.lang.Throwable -> L36
            i3.a r6 = i3.a.f1753d
            if (r10 != r5) goto L93
            r0.f4047g = r4     // Catch: java.lang.Throwable -> L36
            r0.f4048h = r1     // Catch: java.lang.Throwable -> L36
            r0.f4049i = r9     // Catch: java.lang.Throwable -> L36
            r0.f4050j = r8     // Catch: java.lang.Throwable -> L36
            r0.f4053m = r3     // Catch: java.lang.Throwable -> L36
            java.lang.Object r10 = r4.i(r9, r0)     // Catch: java.lang.Throwable -> L36
            if (r10 != r6) goto L78
            goto Lb1
        L93:
            if (r8 == 0) goto La1
            boolean r5 = r8.b()     // Catch: java.lang.Throwable -> L36
            if (r5 == 0) goto L9c
            goto La1
        L9c:
            java.util.concurrent.CancellationException r8 = r8.g()     // Catch: java.lang.Throwable -> L36
            throw r8     // Catch: java.lang.Throwable -> L36
        La1:
            r0.f4047g = r4     // Catch: java.lang.Throwable -> L36
            r0.f4048h = r1     // Catch: java.lang.Throwable -> L36
            r0.f4049i = r9     // Catch: java.lang.Throwable -> L36
            r0.f4050j = r8     // Catch: java.lang.Throwable -> L36
            r0.f4053m = r2     // Catch: java.lang.Throwable -> L36
            java.lang.Object r10 = r1.b(r10, r0)     // Catch: java.lang.Throwable -> L36
            if (r10 != r6) goto L32
        Lb1:
            return
        Lb2:
            r10 = move-exception
            r4 = r8
            r8 = r10
        Lb5:
            r4.g(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: a4.y.k(a4.y, z3.f, h3.d):void");
    }

    @Override // a4.o
    public final z3.e a(h3.i iVar, int i4, y3.a aVar) {
        return ((i4 == 0 || i4 == -3) && aVar == y3.a.f3774d) ? this : new h(this, iVar, i4, aVar);
    }

    @Override // z3.f
    public final Object b(Object obj, h3.d dVar) throws Throwable {
        Throwable th;
        h3.d[] dVarArrN;
        z3.q qVar;
        if (r(obj)) {
            return d3.n.f1059a;
        }
        w3.g gVar = new w3.g(1, r3.a.D(dVar));
        gVar.r();
        h3.d[] dVarArrN2 = c.f63a;
        synchronized (this) {
            try {
                if (s(obj)) {
                    try {
                        gVar.n(d3.n.f1059a);
                        dVarArrN = n(dVarArrN2);
                        qVar = null;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } else {
                    try {
                        z3.q qVar2 = new z3.q(this, o() + this.f117n + this.f118o, obj, gVar);
                        m(qVar2);
                        this.f118o++;
                        if (this.f112i == 0) {
                            dVarArrN2 = n(dVarArrN2);
                        }
                        dVarArrN = dVarArrN2;
                        qVar = qVar2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        throw th;
                    }
                }
                if (qVar != null) {
                    gVar.u(new w3.e(1, qVar));
                }
                for (h3.d dVar2 : dVarArrN) {
                    if (dVar2 != null) {
                        dVar2.n(d3.n.f1059a);
                    }
                }
                Object objQ = gVar.q();
                i3.a aVar = i3.a.f1753d;
                if (objQ != aVar) {
                    objQ = d3.n.f1059a;
                }
                return objQ == aVar ? objQ : d3.n.f1059a;
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    @Override // z3.e
    public final Object c(z3.f fVar, h3.d dVar) throws Throwable {
        k(this, fVar, dVar);
        return i3.a.f1753d;
    }

    @Override // a4.b
    public final d e() {
        z3.t tVar = new z3.t();
        tVar.f4057a = -1L;
        return tVar;
    }

    @Override // a4.b
    public final d[] f() {
        return new z3.t[2];
    }

    @Override // z3.z
    public final Object getValue() {
        Integer numValueOf;
        synchronized (this) {
            Object[] objArr = this.f114k;
            p3.g.b(objArr);
            numValueOf = Integer.valueOf(((Number) objArr[((int) ((this.f115l + ((int) ((o() + this.f117n) - this.f115l))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return numValueOf;
    }

    public final Object i(z3.t tVar, z3.r rVar) {
        w3.g gVar = new w3.g(1, r3.a.D(rVar));
        gVar.r();
        synchronized (this) {
            try {
                if (t(tVar) < 0) {
                    tVar.f4058b = gVar;
                } else {
                    gVar.n(d3.n.f1059a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Object objQ = gVar.q();
        return objQ == i3.a.f1753d ? objQ : d3.n.f1059a;
    }

    public final void j() {
        if (this.f112i != 0 || this.f118o > 1) {
            Object[] objArr = this.f114k;
            p3.g.b(objArr);
            while (this.f118o > 0) {
                long jO = o();
                int i4 = this.f117n;
                int i5 = this.f118o;
                if (objArr[((int) ((jO + (i4 + i5)) - 1)) & (objArr.length - 1)] != z3.s.f4054a) {
                    return;
                }
                this.f118o = i5 - 1;
                z3.s.b(objArr, o() + this.f117n + this.f118o, null);
            }
        }
    }

    public final void l() {
        d[] dVarArr;
        Object[] objArr = this.f114k;
        p3.g.b(objArr);
        z3.s.b(objArr, o(), null);
        this.f117n--;
        long jO = o() + 1;
        if (this.f115l < jO) {
            this.f115l = jO;
        }
        if (this.f116m < jO) {
            if (this.f60e != 0 && (dVarArr = this.f59d) != null) {
                for (d dVar : dVarArr) {
                    if (dVar != null) {
                        z3.t tVar = (z3.t) dVar;
                        long j4 = tVar.f4057a;
                        if (j4 >= 0 && j4 < jO) {
                            tVar.f4057a = jO;
                        }
                    }
                }
            }
            this.f116m = jO;
        }
    }

    public final void m(Object obj) {
        int i4 = this.f117n + this.f118o;
        Object[] objArrP = this.f114k;
        if (objArrP == null) {
            objArrP = p(null, 0, 2);
        } else if (i4 >= objArrP.length) {
            objArrP = p(objArrP, i4, objArrP.length * 2);
        }
        z3.s.b(objArrP, o() + i4, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object, java.lang.Object[]] */
    public final h3.d[] n(h3.d[] dVarArr) {
        d[] dVarArr2;
        z3.t tVar;
        w3.g gVar;
        int length = dVarArr.length;
        if (this.f60e != 0 && (dVarArr2 = this.f59d) != null) {
            int length2 = dVarArr2.length;
            int i4 = 0;
            dVarArr = dVarArr;
            while (i4 < length2) {
                d dVar = dVarArr2[i4];
                if (dVar != null && (gVar = (tVar = (z3.t) dVar).f4058b) != null && t(tVar) >= 0) {
                    int length3 = dVarArr.length;
                    dVarArr = dVarArr;
                    if (length >= length3) {
                        ?? CopyOf = Arrays.copyOf(dVarArr, Math.max(2, dVarArr.length * 2));
                        p3.g.d(CopyOf, "copyOf(...)");
                        dVarArr = CopyOf;
                    }
                    dVarArr[length] = gVar;
                    tVar.f4058b = null;
                    length++;
                }
                i4++;
                dVarArr = dVarArr;
            }
        }
        return dVarArr;
    }

    public final long o() {
        return Math.min(this.f116m, this.f115l);
    }

    public final Object[] p(Object[] objArr, int i4, int i5) {
        if (i5 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i5];
        this.f114k = objArr2;
        if (objArr != null) {
            long jO = o();
            for (int i6 = 0; i6 < i4; i6++) {
                long j4 = i6 + jO;
                z3.s.b(objArr2, j4, objArr[((int) j4) & (objArr.length - 1)]);
            }
        }
        return objArr2;
    }

    public final void q(int i4) {
        synchronized (this) {
            Object[] objArr = this.f114k;
            p3.g.b(objArr);
            r(Integer.valueOf(((Number) objArr[((int) ((this.f115l + ((int) ((o() + this.f117n) - this.f115l))) - 1)) & (objArr.length - 1)]).intValue() + i4));
        }
    }

    public final boolean r(Object obj) {
        int i4;
        boolean z4;
        h3.d[] dVarArrN = c.f63a;
        synchronized (this) {
            if (s(obj)) {
                dVarArrN = n(dVarArrN);
                z4 = true;
            } else {
                z4 = false;
            }
        }
        for (h3.d dVar : dVarArrN) {
            if (dVar != null) {
                dVar.n(d3.n.f1059a);
            }
        }
        return z4;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean s(java.lang.Object r13) {
        /*
            r12 = this;
            int r1 = r12.f60e
            int r2 = r12.f111h
            r9 = 1
            if (r1 != 0) goto L23
            if (r2 != 0) goto Lb
            goto L7f
        Lb:
            r12.m(r13)
            int r1 = r12.f117n
            int r1 = r1 + r9
            r12.f117n = r1
            if (r1 <= r2) goto L18
            r12.l()
        L18:
            long r1 = r12.o()
            int r3 = r12.f117n
            long r3 = (long) r3
            long r1 = r1 + r3
            r12.f116m = r1
            return r9
        L23:
            int r1 = r12.f117n
            int r3 = r12.f112i
            if (r1 < r3) goto L47
            long r4 = r12.f116m
            long r6 = r12.f115l
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 > 0) goto L47
            y3.a r1 = r12.f113j
            int r1 = r1.ordinal()
            if (r1 == 0) goto L45
            if (r1 == r9) goto L47
            r2 = 2
            if (r1 != r2) goto L3f
            goto L7f
        L3f:
            d3.d r1 = new d3.d
            r1.<init>()
            throw r1
        L45:
            r1 = 0
            return r1
        L47:
            r12.m(r13)
            int r1 = r12.f117n
            int r1 = r1 + r9
            r12.f117n = r1
            if (r1 <= r3) goto L54
            r12.l()
        L54:
            long r3 = r12.o()
            int r1 = r12.f117n
            long r5 = (long) r1
            long r3 = r3 + r5
            long r5 = r12.f115l
            long r3 = r3 - r5
            int r1 = (int) r3
            if (r1 <= r2) goto L7f
            r1 = 1
            long r1 = r1 + r5
            long r3 = r12.f116m
            long r5 = r12.o()
            int r7 = r12.f117n
            long r7 = (long) r7
            long r5 = r5 + r7
            long r7 = r12.o()
            int r10 = r12.f117n
            long r10 = (long) r10
            long r7 = r7 + r10
            int r10 = r12.f118o
            long r10 = (long) r10
            long r7 = r7 + r10
            r0 = r12
            r0.v(r1, r3, r5, r7)
        L7f:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: a4.y.s(java.lang.Object):boolean");
    }

    public final long t(z3.t tVar) {
        long j4 = tVar.f4057a;
        if (j4 < o() + this.f117n) {
            return j4;
        }
        if (this.f112i <= 0 && j4 <= o() && this.f118o != 0) {
            return j4;
        }
        return -1L;
    }

    public final Object u(z3.t tVar) {
        Object obj;
        h3.d[] dVarArrW = c.f63a;
        synchronized (this) {
            try {
                long jT = t(tVar);
                if (jT < 0) {
                    obj = z3.s.f4054a;
                } else {
                    long j4 = tVar.f4057a;
                    Object[] objArr = this.f114k;
                    p3.g.b(objArr);
                    Object obj2 = objArr[((int) jT) & (objArr.length - 1)];
                    if (obj2 instanceof z3.q) {
                        obj2 = ((z3.q) obj2).f4045f;
                    }
                    tVar.f4057a = jT + 1;
                    Object obj3 = obj2;
                    dVarArrW = w(j4);
                    obj = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (h3.d dVar : dVarArrW) {
            if (dVar != null) {
                dVar.n(d3.n.f1059a);
            }
        }
        return obj;
    }

    public final void v(long j4, long j5, long j6, long j7) {
        long jMin = Math.min(j5, j4);
        for (long jO = o(); jO < jMin; jO++) {
            Object[] objArr = this.f114k;
            p3.g.b(objArr);
            z3.s.b(objArr, jO, null);
        }
        this.f115l = j4;
        this.f116m = j5;
        this.f117n = (int) (j6 - jMin);
        this.f118o = (int) (j7 - j6);
    }

    public final h3.d[] w(long j4) {
        long j5;
        long j6;
        long j7;
        h3.d[] dVarArr;
        h3.d[] dVarArr2;
        d[] dVarArr3;
        b4.u uVar = z3.s.f4054a;
        h3.d[] dVarArr4 = c.f63a;
        if (j4 <= this.f116m) {
            long jO = o();
            long j8 = this.f117n + jO;
            int i4 = this.f112i;
            if (i4 == 0 && this.f118o > 0) {
                j8++;
            }
            int i5 = 0;
            if (this.f60e != 0 && (dVarArr3 = this.f59d) != null) {
                for (d dVar : dVarArr3) {
                    if (dVar != null) {
                        long j9 = ((z3.t) dVar).f4057a;
                        if (j9 >= 0 && j9 < j8) {
                            j8 = j9;
                        }
                    }
                }
            }
            if (j8 > this.f116m) {
                long jO2 = o() + this.f117n;
                int iMin = this.f60e > 0 ? Math.min(this.f118o, i4 - ((int) (jO2 - j8))) : this.f118o;
                long j10 = this.f118o + jO2;
                if (iMin > 0) {
                    j7 = 1;
                    Object[] objArr = this.f114k;
                    p3.g.b(objArr);
                    j5 = jO;
                    h3.d[] dVarArr5 = new h3.d[iMin];
                    long j11 = jO2;
                    while (true) {
                        if (jO2 >= j10) {
                            dVarArr2 = dVarArr5;
                            j6 = j8;
                            break;
                        }
                        dVarArr2 = dVarArr5;
                        Object obj = objArr[(objArr.length - 1) & ((int) jO2)];
                        if (obj != uVar) {
                            p3.g.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                            z3.q qVar = (z3.q) obj;
                            int i6 = i5 + 1;
                            j6 = j8;
                            dVarArr2[i5] = qVar.f4046g;
                            z3.s.b(objArr, jO2, uVar);
                            z3.s.b(objArr, j11, qVar.f4045f);
                            j11++;
                            if (i6 >= iMin) {
                                break;
                            }
                            i5 = i6;
                        } else {
                            j6 = j8;
                        }
                        jO2++;
                        dVarArr5 = dVarArr2;
                        j8 = j6;
                    }
                    jO2 = j11;
                    dVarArr = dVarArr2;
                } else {
                    j5 = jO;
                    j6 = j8;
                    j7 = 1;
                    dVarArr = dVarArr4;
                }
                int i7 = (int) (jO2 - j5);
                long j12 = this.f60e == 0 ? jO2 : j6;
                long jMax = Math.max(this.f115l, jO2 - Math.min(this.f111h, i7));
                if (i4 == 0 && jMax < j10) {
                    Object[] objArr2 = this.f114k;
                    p3.g.b(objArr2);
                    if (p3.g.a(objArr2[((int) jMax) & (objArr2.length - 1)], uVar)) {
                        jO2 += j7;
                        jMax += j7;
                    }
                }
                v(jMax, j12, jO2, j10);
                j();
                return dVarArr.length == 0 ? dVarArr : n(dVarArr);
            }
        }
        return dVarArr4;
    }
}
