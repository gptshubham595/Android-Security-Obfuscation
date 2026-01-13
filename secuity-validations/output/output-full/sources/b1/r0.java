package b1;

import java.util.Map;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class r0 extends z0.d0 implements z0.b0, c1 {

    /* renamed from: i, reason: collision with root package name */
    public o0 f499i;

    /* renamed from: j, reason: collision with root package name */
    public o3.c f500j;

    /* renamed from: k, reason: collision with root package name */
    public u1 f501k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f502l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f503m;

    /* renamed from: n, reason: collision with root package name */
    public final z0.w f504n = new z0.w(0, this);

    /* renamed from: o, reason: collision with root package name */
    public y1 f505o;

    /* renamed from: p, reason: collision with root package name */
    public i.f0 f506p;

    public static void e0(k1 k1Var) {
        l0 l0Var;
        k1 k1Var2 = k1Var.f429r;
        k0 k0Var = k1Var.f428q;
        if (!p3.g.a(k1Var2 != null ? k1Var2.f428q : null, k0Var)) {
            k0Var.G.f469p.f323w.f();
            return;
        }
        b bVarE = k0Var.G.f469p.e();
        if (bVarE == null || (l0Var = ((a1) bVarE).f323w) == null) {
            return;
        }
        l0Var.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void R(b1.k0 r32, z0.j r33) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.r0.R(b1.k0, z0.j):void");
    }

    public abstract int S(z0.h hVar);

    /* JADX WARN: Multi-variable type inference failed */
    public final void T(u1 u1Var, long j4, long j5) {
        char c4;
        long j6;
        long j7;
        long j8;
        k0 k0Var;
        int i4;
        char c5;
        long j9;
        r0 r0VarB0;
        t1 snapshotObserver;
        i.f0 f0Var = this.f506p;
        y1 y1Var = this.f505o;
        if (y1Var == null) {
            y1Var = new y1();
            this.f505o = y1Var;
        }
        y1 y1Var2 = y1Var;
        r1 r1Var = Z().f417p;
        if (r1Var != null && (snapshotObserver = ((c1.w) r1Var).getSnapshotObserver()) != null) {
            snapshotObserver.a(u1Var, f.f355g, new p0(this, j4, j5, u1Var));
        }
        boolean zO = o();
        i.g0 g0Var = y1Var2.f576e;
        i.g0 g0Var2 = y1Var2.f577f;
        int i5 = y1Var2.f572a;
        for (int i6 = 0; i6 < i5; i6++) {
            byte b2 = y1Var2.f575d[i6];
            if (b2 == 3) {
                z0.j jVar = y1Var2.f573b[i6];
                p3.g.b(jVar);
                g0Var2.j(jVar);
            } else if (b2 != 0 && f0Var != null) {
                z0.j jVar2 = y1Var2.f573b[i6];
                p3.g.b(jVar2);
                i.g0 g0Var3 = (i.g0) f0Var.j(jVar2);
                if (g0Var3 != null) {
                    g0Var.i(g0Var3);
                }
            }
        }
        int i7 = y1Var2.f572a;
        int i8 = 0;
        for (int i9 = 0; i9 < i7; i9++) {
            byte[] bArr = y1Var2.f575d;
            if (bArr[i9] == 2) {
                i8++;
            } else if (i8 > 0) {
                z0.j[] jVarArr = y1Var2.f573b;
                jVarArr[i9 - i8] = jVarArr[i9];
            }
            bArr[i9] = 2;
        }
        int i10 = y1Var2.f572a;
        for (int i11 = i10 - i8; i11 < i10; i11++) {
            y1Var2.f573b[i11] = null;
        }
        y1Var2.f572a -= i8;
        r0 r0VarB02 = b0();
        Object[] objArr = g0Var2.f1509b;
        long[] jArr = g0Var2.f1508a;
        int length = jArr.length - 2;
        char c6 = 7;
        long j10 = -9187201950435737472L;
        int i12 = 8;
        if (length >= 0) {
            j7 = 128;
            int i13 = 0;
            while (true) {
                long j11 = jArr[i13];
                j8 = 255;
                if ((((~j11) << c6) & j11 & j10) != j10) {
                    int i14 = 8 - ((~(i13 - length)) >>> 31);
                    int i15 = 0;
                    while (i15 < i14) {
                        if ((j11 & 255) < 128) {
                            c5 = c6;
                            z0.j jVar3 = (z0.j) objArr[(i13 << 3) + i15];
                            j9 = j10;
                            r0 r0Var = r0VarB02 == null ? this : r0VarB02;
                            i4 = i12;
                            r0 r0Var2 = r0Var;
                            while (true) {
                                y1 y1Var3 = r0Var2.f505o;
                                if ((y1Var3 != null && e3.l.W(y1Var3.f573b, jVar3) >= 0) || (r0VarB0 = r0Var2.b0()) == null) {
                                    break;
                                } else {
                                    r0Var2 = r0VarB0;
                                }
                            }
                            i.f0 f0Var2 = r0Var2.f506p;
                            i.g0 g0Var4 = f0Var2 != null ? (i.g0) f0Var2.j(jVar3) : null;
                            if (g0Var4 != null) {
                                r0Var.f0(g0Var4);
                            }
                        } else {
                            i4 = i12;
                            c5 = c6;
                            j9 = j10;
                        }
                        j11 >>= i4;
                        i15++;
                        c6 = c5;
                        j10 = j9;
                        i12 = i4;
                    }
                    c4 = c6;
                    j6 = j10;
                    if (i14 != i12) {
                        break;
                    }
                } else {
                    c4 = c6;
                    j6 = j10;
                }
                if (i13 == length) {
                    break;
                }
                i13++;
                c6 = c4;
                j10 = j6;
                i12 = 8;
            }
        } else {
            c4 = 7;
            j6 = -9187201950435737472L;
            j7 = 128;
            j8 = 255;
        }
        g0Var2.b();
        Object[] objArr2 = g0Var.f1509b;
        long[] jArr2 = g0Var.f1508a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i16 = 0;
            while (true) {
                long j12 = jArr2[i16];
                if ((((~j12) << c4) & j12 & j6) != j6) {
                    int i17 = 8 - ((~(i16 - length2)) >>> 31);
                    for (int i18 = 0; i18 < i17; i18++) {
                        if ((j12 & j8) < j7 && (k0Var = (k0) ((f2) objArr2[(i16 << 3) + i18]).get()) != null) {
                            if (zO) {
                                k0Var.P(false);
                            } else {
                                k0Var.R(false);
                            }
                        }
                        j12 >>= 8;
                    }
                    if (i17 != 8) {
                        break;
                    }
                }
                if (i16 == length2) {
                    break;
                } else {
                    i16++;
                }
            }
        }
        g0Var.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U(z0.a0 r15) {
        /*
            r14 = this;
            i.f0 r0 = r14.f506p
            boolean r1 = r14.f503m
            if (r1 == 0) goto L9
        L6:
            r1 = r14
            goto Lbe
        L9:
            o3.c r1 = r15.e()
            r2 = 0
            if (r1 != 0) goto L5a
            if (r0 == 0) goto L6
            java.lang.Object[] r15 = r0.f1501c
            long[] r1 = r0.f1499a
            int r3 = r1.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L56
            r4 = r2
        L1c:
            r5 = r1[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L51
            int r7 = r4 - r3
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r2
        L36:
            if (r9 >= r7) goto L4f
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L4b
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r15[r10]
            i.g0 r10 = (i.g0) r10
            r14.f0(r10)
        L4b:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L36
        L4f:
            if (r7 != r8) goto L56
        L51:
            if (r4 == r3) goto L56
            int r4 = r4 + 1
            goto L1c
        L56:
            r0.a()
            return
        L5a:
            o3.c r0 = r14.f500j
            r3 = 1
            if (r0 == r1) goto L61
            r0 = r3
            goto L62
        L61:
            r0 = r2
        L62:
            r4 = 0
            if (r0 != 0) goto L9b
            b1.o0 r1 = r14.d0()
            boolean r1 = r1.f477d
            if (r1 == 0) goto L9b
            z0.m r0 = r14.X()
            long r4 = r0.b(r4)
            long r4 = o.d.x(r4)
            long r0 = r0.x()
            b1.o0 r6 = r14.d0()
            long r6 = r6.f478e
            boolean r6 = o1.b.j(r4, r6)
            if (r6 == 0) goto L96
            b1.o0 r6 = r14.d0()
            long r6 = r6.f479f
            boolean r6 = o.d.m(r0, r6)
            if (r6 != 0) goto L97
        L96:
            r2 = r3
        L97:
            r3 = r4
            r5 = r0
            r0 = r2
            goto La2
        L9b:
            r1 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            r5 = r4
            r3 = r1
        La2:
            if (r0 == 0) goto L6
            b1.u1 r0 = r14.f501k
            if (r0 == 0) goto Lad
            r0.f534d = r15
        Laa:
            r1 = r14
            r2 = r0
            goto Lb5
        Lad:
            b1.u1 r0 = new b1.u1
            r0.<init>(r15, r14)
            r14.f501k = r0
            goto Laa
        Lb5:
            r1.T(r2, r3, r5)
            o3.c r15 = r15.e()
            r1.f500j = r15
        Lbe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.r0.U(z0.a0):void");
    }

    public final int V(z0.h hVar) {
        int iS;
        if (Y() && (iS = S(hVar)) != Integer.MIN_VALUE) {
            return iS + ((int) (this.f3857h & 4294967295L));
        }
        return Integer.MIN_VALUE;
    }

    public abstract r0 W();

    public abstract z0.m X();

    public abstract boolean Y();

    public abstract k0 Z();

    public abstract z0.a0 a0();

    public abstract r0 b0();

    public abstract long c0();

    public final o0 d0() {
        o0 o0Var = this.f499i;
        if (o0Var != null) {
            return o0Var;
        }
        o0 o0Var2 = new o0(this);
        this.f499i = o0Var2;
        return o0Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f0(i.g0 g0Var) {
        k0 k0Var;
        Object[] objArr = g0Var.f1509b;
        long[] jArr = g0Var.f1508a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i4 = 0;
        while (true) {
            long j4 = jArr[i4];
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i5 = 8 - ((~(i4 - length)) >>> 31);
                for (int i6 = 0; i6 < i5; i6++) {
                    if ((255 & j4) < 128 && (k0Var = (k0) ((f2) objArr[(i4 << 3) + i6]).get()) != null) {
                        if (o()) {
                            k0Var.P(false);
                        } else {
                            k0Var.R(false);
                        }
                    }
                    j4 >>= 8;
                }
                if (i5 != 8) {
                    return;
                }
            }
            if (i4 == length) {
                return;
            } else {
                i4++;
            }
        }
    }

    @Override // z0.b0
    public final z0.a0 g(int i4, int i5, Map map, o3.c cVar, o3.c cVar2) {
        if ((i4 & (-16777216)) != 0 || ((-16777216) & i5) != 0) {
            y0.a.b("Size(" + i4 + " x " + i5 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new q0(i4, i5, map, cVar, cVar2, this);
    }

    public abstract void g0();

    @Override // z0.b0
    public boolean o() {
        return false;
    }

    @Override // b1.c1
    public final void y() {
        r0 r0VarB0 = b0();
        k0 k0VarZ = r0VarB0 != null ? r0VarB0.Z() : null;
        if (p3.g.a(k0VarZ, Z())) {
            return;
        }
        if ((k0VarZ != null ? k0VarZ.G.f457d : null) == e0.f344f || k0VarZ == null) {
            return;
        }
        e0 e0Var = k0VarZ.G.f457d;
    }
}
