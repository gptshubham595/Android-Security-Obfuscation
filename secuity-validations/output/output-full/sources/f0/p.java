package f0;

import java.util.HashMap;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    public static final b.w f1207a = new b.w(2);

    /* renamed from: b, reason: collision with root package name */
    public static final b1.m f1208b = new b1.m(2);

    /* renamed from: c, reason: collision with root package name */
    public static final Object f1209c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static m f1210d;

    /* renamed from: e, reason: collision with root package name */
    public static long f1211e;

    /* renamed from: f, reason: collision with root package name */
    public static final k f1212f;

    /* renamed from: g, reason: collision with root package name */
    public static final a0 f1213g;

    /* renamed from: h, reason: collision with root package name */
    public static Object f1214h;

    /* renamed from: i, reason: collision with root package name */
    public static Object f1215i;

    /* renamed from: j, reason: collision with root package name */
    public static final c f1216j;

    /* renamed from: k, reason: collision with root package name */
    public static final d0.a f1217k;

    static {
        m mVar = m.f1197h;
        f1210d = mVar;
        long j4 = 1;
        f1211e = j4 + j4;
        k kVar = new k();
        kVar.f1188c = new long[16];
        kVar.f1189d = new int[16];
        int[] iArr = new int[16];
        int i4 = 0;
        while (i4 < 16) {
            int i5 = i4 + 1;
            iArr[i4] = i5;
            i4 = i5;
        }
        kVar.f1190e = iArr;
        f1212f = kVar;
        a0 a0Var = new a0();
        a0Var.f1141b = new int[16];
        a0Var.f1142c = new d0.o[16];
        f1213g = a0Var;
        e3.u uVar = e3.u.f1130d;
        f1214h = uVar;
        f1215i = uVar;
        long j5 = f1211e;
        f1211e = j4 + j5;
        c cVar = new c(j5, mVar, null, new b.w(1));
        f1210d = f1210d.e(cVar.f1177b);
        f1216j = cVar;
        f1217k = new d0.a(0);
    }

    public static final void a() {
        f(f1207a);
    }

    public static final o3.c b(o3.c cVar, o3.c cVar2) {
        return (cVar == null || cVar2 == null || cVar == cVar2) ? cVar == null ? cVar2 : cVar : new n(cVar, cVar2, 1);
    }

    public static final HashMap c(long j4, d dVar, m mVar) {
        long[] jArr;
        m mVar2;
        long[] jArr2;
        m mVar3;
        int i4;
        e0 e0VarS;
        long j5 = j4;
        i.g0 g0VarX = dVar.x();
        if (g0VarX != null) {
            m mVarD = dVar.d().e(dVar.g()).d(dVar.f1153j);
            Object[] objArr = g0VarX.f1509b;
            long[] jArr3 = g0VarX.f1508a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i5 = 0;
                HashMap map = null;
                while (true) {
                    long j6 = jArr3[i5];
                    if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i6 = 8;
                        int i7 = 8 - ((~(i5 - length)) >>> 31);
                        int i8 = 0;
                        while (i8 < i7) {
                            if ((j6 & 255) < 128) {
                                c0 c0Var = (c0) objArr[(i5 << 3) + i8];
                                e0 e0VarA = c0Var.a();
                                jArr2 = jArr3;
                                i4 = i6;
                                e0 e0VarS2 = s(e0VarA, j5, mVar);
                                if (e0VarS2 == null || (e0VarS = s(e0VarA, j5, mVarD)) == null || e0VarS2.equals(e0VarS)) {
                                    mVar3 = mVarD;
                                } else {
                                    mVar3 = mVarD;
                                    e0 e0VarS3 = s(e0VarA, dVar.g(), dVar.d());
                                    if (e0VarS3 == null) {
                                        r();
                                        throw null;
                                    }
                                    e0 e0VarB = c0Var.b(e0VarS, e0VarS2, e0VarS3);
                                    if (e0VarB == null) {
                                        return null;
                                    }
                                    if (map == null) {
                                        map = new HashMap();
                                    }
                                    map.put(e0VarS2, e0VarB);
                                    map = map;
                                }
                            } else {
                                jArr2 = jArr3;
                                mVar3 = mVarD;
                                i4 = i6;
                            }
                            j6 >>= i4;
                            i8++;
                            j5 = j4;
                            i6 = i4;
                            jArr3 = jArr2;
                            mVarD = mVar3;
                        }
                        jArr = jArr3;
                        mVar2 = mVarD;
                        if (i7 != i6) {
                            return map;
                        }
                    } else {
                        jArr = jArr3;
                        mVar2 = mVarD;
                    }
                    if (i5 == length) {
                        return map;
                    }
                    i5++;
                    j5 = j4;
                    jArr3 = jArr;
                    mVarD = mVar2;
                }
            }
        }
        return null;
    }

    public static final void d(h hVar) {
        long j4;
        if (f1210d.c(hVar.g())) {
            return;
        }
        StringBuilder sb = new StringBuilder("Snapshot is not open: snapshotId=");
        sb.append(hVar.g());
        sb.append(", disposed=");
        sb.append(hVar.f1178c);
        sb.append(", applied=");
        d dVar = hVar instanceof d ? (d) hVar : null;
        sb.append(dVar != null ? Boolean.valueOf(dVar.f1156m) : "read-only");
        sb.append(", lowestPin=");
        synchronized (f1209c) {
            k kVar = f1212f;
            j4 = kVar.f1186a > 0 ? ((long[]) kVar.f1188c)[0] : -1L;
        }
        sb.append(j4);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static final m e(m mVar, long j4, long j5) {
        while (p3.g.g(j4, j5) < 0) {
            mVar = mVar.e(j4);
            j4++;
        }
        return mVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x008e  */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, java.util.Collection, java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object f(o3.c r15) {
        /*
            f0.c r0 = f0.p.f1216j
            java.lang.Object r1 = f0.p.f1209c
            monitor-enter(r1)
            i.g0 r2 = r0.f1151h     // Catch: java.lang.Throwable -> L10
            if (r2 == 0) goto L13
            d0.a r3 = f0.p.f1217k     // Catch: java.lang.Throwable -> L10
            r4 = 1
            r3.addAndGet(r4)     // Catch: java.lang.Throwable -> L10
            goto L13
        L10:
            r15 = move-exception
            goto L97
        L13:
            java.lang.Object r15 = v(r0, r15)     // Catch: java.lang.Throwable -> L10
            monitor-exit(r1)
            r1 = 0
            if (r2 == 0) goto L44
            r3 = -1
            java.lang.Object r4 = f0.p.f1214h     // Catch: java.lang.Throwable -> L36
            int r5 = r4.size()     // Catch: java.lang.Throwable -> L36
            r6 = r1
        L23:
            if (r6 >= r5) goto L38
            java.lang.Object r7 = r4.get(r6)     // Catch: java.lang.Throwable -> L36
            o3.e r7 = (o3.e) r7     // Catch: java.lang.Throwable -> L36
            x.g r8 = new x.g     // Catch: java.lang.Throwable -> L36
            r8.<init>(r2)     // Catch: java.lang.Throwable -> L36
            r7.g(r8, r0)     // Catch: java.lang.Throwable -> L36
            int r6 = r6 + 1
            goto L23
        L36:
            r15 = move-exception
            goto L3e
        L38:
            d0.a r0 = f0.p.f1217k
            r0.addAndGet(r3)
            goto L44
        L3e:
            d0.a r0 = f0.p.f1217k
            r0.addAndGet(r3)
            throw r15
        L44:
            java.lang.Object r0 = f0.p.f1209c
            monitor-enter(r0)
            g()     // Catch: java.lang.Throwable -> L86
            if (r2 == 0) goto L93
            java.lang.Object[] r3 = r2.f1509b     // Catch: java.lang.Throwable -> L86
            long[] r2 = r2.f1508a     // Catch: java.lang.Throwable -> L86
            int r4 = r2.length     // Catch: java.lang.Throwable -> L86
            int r4 = r4 + (-2)
            if (r4 < 0) goto L93
            r5 = r1
        L56:
            r6 = r2[r5]     // Catch: java.lang.Throwable -> L86
            long r8 = ~r6     // Catch: java.lang.Throwable -> L86
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L8e
            int r8 = r5 - r4
            int r8 = ~r8     // Catch: java.lang.Throwable -> L86
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r1
        L70:
            if (r10 >= r8) goto L8c
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L88
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r3[r11]     // Catch: java.lang.Throwable -> L86
            f0.c0 r11 = (f0.c0) r11     // Catch: java.lang.Throwable -> L86
            q(r11)     // Catch: java.lang.Throwable -> L86
            goto L88
        L86:
            r15 = move-exception
            goto L95
        L88:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L70
        L8c:
            if (r8 != r9) goto L93
        L8e:
            if (r5 == r4) goto L93
            int r5 = r5 + 1
            goto L56
        L93:
            monitor-exit(r0)
            return r15
        L95:
            monitor-exit(r0)
            throw r15
        L97:
            monitor-exit(r1)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.p.f(o3.c):java.lang.Object");
    }

    public static final void g() {
        a0 a0Var = f1213g;
        int i4 = a0Var.f1140a;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (i5 >= i4) {
                break;
            }
            d0.o oVar = ((d0.o[]) a0Var.f1142c)[i5];
            Object obj = oVar != null ? oVar.get() : null;
            if (obj != null && p((c0) obj)) {
                if (i6 != i5) {
                    ((d0.o[]) a0Var.f1142c)[i6] = oVar;
                    int[] iArr = (int[]) a0Var.f1141b;
                    iArr[i6] = iArr[i5];
                }
                i6++;
            }
            i5++;
        }
        for (int i7 = i6; i7 < i4; i7++) {
            ((d0.o[]) a0Var.f1142c)[i7] = null;
            ((int[]) a0Var.f1141b)[i7] = 0;
        }
        if (i6 != i4) {
            a0Var.f1140a = i6;
        }
    }

    public static final h h(h hVar, o3.c cVar, boolean z4) {
        boolean z5 = hVar instanceof d;
        if (z5 || hVar == null) {
            return new g0(z5 ? (d) hVar : null, cVar, null, false, z4);
        }
        return new h0(hVar, cVar, false, z4);
    }

    public static final e0 i(e0 e0Var) {
        e0 e0VarS;
        h hVarK = k();
        e0 e0VarS2 = s(e0Var, hVarK.g(), hVarK.d());
        if (e0VarS2 != null) {
            return e0VarS2;
        }
        synchronized (f1209c) {
            h hVarK2 = k();
            e0VarS = s(e0Var, hVarK2.g(), hVarK2.d());
        }
        if (e0VarS != null) {
            return e0VarS;
        }
        r();
        throw null;
    }

    public static final e0 j(e0 e0Var, h hVar) {
        e0 e0VarS;
        e0 e0VarS2 = s(e0Var, hVar.g(), hVar.d());
        if (e0VarS2 != null) {
            return e0VarS2;
        }
        synchronized (f1209c) {
            e0VarS = s(e0Var, hVar.g(), hVar.d());
        }
        if (e0VarS != null) {
            return e0VarS;
        }
        r();
        throw null;
    }

    public static final h k() {
        h hVar = (h) f1208b.o();
        return hVar == null ? f1216j : hVar;
    }

    public static final o3.c l(o3.c cVar, o3.c cVar2, boolean z4) {
        if (!z4) {
            cVar2 = null;
        }
        return (cVar == null || cVar2 == null || cVar == cVar2) ? cVar == null ? cVar2 : cVar : new n(cVar, cVar2, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0044, code lost:
    
        r3 = r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final f0.e0 m(f0.e0 r10, f0.c0 r11) {
        /*
            f0.e0 r0 = r11.a()
            long r1 = f0.p.f1211e
            f0.k r3 = f0.p.f1212f
            int r4 = r3.f1186a
            if (r4 <= 0) goto L14
            java.lang.Object r1 = r3.f1188c
            long[] r1 = (long[]) r1
            r2 = 0
            r2 = r1[r2]
            r1 = r2
        L14:
            r3 = 1
            long r3 = (long) r3
            long r1 = r1 - r3
            r3 = 0
            r4 = r3
        L19:
            if (r0 == 0) goto L4b
            long r5 = r0.f1160a
            r7 = 0
            int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r9 != 0) goto L24
            goto L44
        L24:
            int r7 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r7 == 0) goto L48
            int r7 = p3.g.g(r5, r1)
            if (r7 > 0) goto L48
            f0.m r7 = f0.m.f1197h
            boolean r5 = r7.c(r5)
            if (r5 != 0) goto L48
            if (r4 != 0) goto L3a
            r4 = r0
            goto L48
        L3a:
            long r1 = r0.f1160a
            long r5 = r4.f1160a
            int r1 = p3.g.g(r1, r5)
            if (r1 >= 0) goto L46
        L44:
            r3 = r0
            goto L4b
        L46:
            r3 = r4
            goto L4b
        L48:
            f0.e0 r0 = r0.f1161b
            goto L19
        L4b:
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r3 == 0) goto L55
            r3.f1160a = r0
            return r3
        L55:
            f0.e0 r10 = r10.b(r0)
            f0.e0 r0 = r11.a()
            r10.f1161b = r0
            r11.c(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.p.m(f0.e0, f0.c0):f0.e0");
    }

    public static final void n(h hVar, c0 c0Var) {
        hVar.t(hVar.h() + 1);
        o3.c cVarI = hVar.i();
        if (cVarI != null) {
            cVarI.h(c0Var);
        }
    }

    public static final e0 o(e0 e0Var, d0 d0Var, h hVar, e0 e0Var2) {
        e0 e0VarM;
        if (hVar.f()) {
            hVar.n(d0Var);
        }
        long jG = hVar.g();
        if (e0Var2.f1160a == jG) {
            return e0Var2;
        }
        synchronized (f1209c) {
            e0VarM = m(e0Var, d0Var);
        }
        e0VarM.f1160a = jG;
        if (e0Var2.f1160a != 1) {
            hVar.n(d0Var);
        }
        return e0VarM;
    }

    public static final boolean p(c0 c0Var) {
        e0 e0Var;
        long j4 = f1211e;
        k kVar = f1212f;
        if (kVar.f1186a > 0) {
            j4 = ((long[]) kVar.f1188c)[0];
        }
        e0 e0Var2 = null;
        e0 e0VarA = null;
        int i4 = 0;
        for (e0 e0VarA2 = c0Var.a(); e0VarA2 != null; e0VarA2 = e0VarA2.f1161b) {
            long j5 = e0VarA2.f1160a;
            if (j5 != 0) {
                if (p3.g.g(j5, j4) >= 0) {
                    i4++;
                } else if (e0Var2 == null) {
                    i4++;
                    e0Var2 = e0VarA2;
                } else {
                    if (p3.g.g(e0VarA2.f1160a, e0Var2.f1160a) < 0) {
                        e0Var = e0Var2;
                        e0Var2 = e0VarA2;
                    } else {
                        e0Var = e0VarA2;
                    }
                    if (e0VarA == null) {
                        e0VarA = c0Var.a();
                        e0 e0Var3 = e0VarA;
                        while (true) {
                            if (e0VarA == null) {
                                e0VarA = e0Var3;
                                break;
                            }
                            if (p3.g.g(e0VarA.f1160a, j4) >= 0) {
                                break;
                            }
                            if (p3.g.g(e0Var3.f1160a, e0VarA.f1160a) < 0) {
                                e0Var3 = e0VarA;
                            }
                            e0VarA = e0VarA.f1161b;
                        }
                    }
                    e0Var2.f1160a = 0L;
                    e0Var2.a(e0VarA);
                    e0Var2 = e0Var;
                }
            }
        }
        return i4 > 1;
    }

    public static final void q(c0 c0Var) {
        if (p(c0Var)) {
            a0 a0Var = f1213g;
            int i4 = a0Var.f1140a;
            int iIdentityHashCode = System.identityHashCode(c0Var);
            int i5 = -1;
            if (i4 > 0) {
                int i6 = a0Var.f1140a - 1;
                int i7 = 0;
                while (true) {
                    if (i7 > i6) {
                        i5 = -(i7 + 1);
                        break;
                    }
                    int i8 = (i7 + i6) >>> 1;
                    int i9 = ((int[]) a0Var.f1141b)[i8];
                    if (i9 < iIdentityHashCode) {
                        i7 = i8 + 1;
                    } else if (i9 > iIdentityHashCode) {
                        i6 = i8 - 1;
                    } else {
                        d0.o oVar = ((d0.o[]) a0Var.f1142c)[i8];
                        if (c0Var == (oVar != null ? oVar.get() : null)) {
                            i5 = i8;
                        } else {
                            for (int i10 = i8 - 1; -1 < i10 && ((int[]) a0Var.f1141b)[i10] == iIdentityHashCode; i10--) {
                                d0.o oVar2 = ((d0.o[]) a0Var.f1142c)[i10];
                                if ((oVar2 != null ? oVar2.get() : null) == c0Var) {
                                    i5 = i10;
                                    break;
                                }
                            }
                            i8++;
                            int i11 = a0Var.f1140a;
                            while (true) {
                                if (i8 >= i11) {
                                    i5 = -(a0Var.f1140a + 1);
                                    break;
                                } else {
                                    if (((int[]) a0Var.f1141b)[i8] != iIdentityHashCode) {
                                        i5 = -(i8 + 1);
                                        break;
                                    }
                                    d0.o oVar3 = ((d0.o[]) a0Var.f1142c)[i8];
                                    if ((oVar3 != null ? oVar3.get() : null) == c0Var) {
                                        break;
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                            i5 = i8;
                        }
                    }
                }
                if (i5 >= 0) {
                    return;
                }
            }
            int i12 = -(i5 + 1);
            d0.o[] oVarArr = (d0.o[]) a0Var.f1142c;
            int length = oVarArr.length;
            if (i4 == length) {
                int i13 = length * 2;
                d0.o[] oVarArr2 = new d0.o[i13];
                int[] iArr = new int[i13];
                int i14 = i12 + 1;
                System.arraycopy(oVarArr, i12, oVarArr2, i14, i4 - i12);
                System.arraycopy((d0.o[]) a0Var.f1142c, 0, oVarArr2, 0, i12);
                e3.l.N((int[]) a0Var.f1141b, iArr, i14, i12, i4);
                e3.l.Q((int[]) a0Var.f1141b, iArr, 0, i12, 6);
                a0Var.f1142c = oVarArr2;
                a0Var.f1141b = iArr;
            } else {
                int i15 = i12 + 1;
                System.arraycopy(oVarArr, i12, oVarArr, i15, i4 - i12);
                int[] iArr2 = (int[]) a0Var.f1141b;
                e3.l.N(iArr2, iArr2, i15, i12, i4);
            }
            ((d0.o[]) a0Var.f1142c)[i12] = new d0.o(c0Var);
            ((int[]) a0Var.f1141b)[i12] = iIdentityHashCode;
            a0Var.f1140a++;
        }
    }

    public static final void r() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    public static final e0 s(e0 e0Var, long j4, m mVar) {
        e0 e0Var2 = null;
        while (e0Var != null) {
            long j5 = e0Var.f1160a;
            if (j5 != 0 && p3.g.g(j5, j4) <= 0 && !mVar.c(j5) && (e0Var2 == null || p3.g.g(e0Var2.f1160a, e0Var.f1160a) < 0)) {
                e0Var2 = e0Var;
            }
            e0Var = e0Var.f1161b;
        }
        if (e0Var2 != null) {
            return e0Var2;
        }
        return null;
    }

    public static final e0 t(e0 e0Var, c0 c0Var) {
        e0 e0VarS;
        h hVarK = k();
        o3.c cVarE = hVarK.e();
        if (cVarE != null) {
            cVarE.h(c0Var);
        }
        e0 e0VarS2 = s(e0Var, hVarK.g(), hVarK.d());
        if (e0VarS2 != null) {
            return e0VarS2;
        }
        synchronized (f1209c) {
            h hVarK2 = k();
            e0 e0VarA = c0Var.a();
            p3.g.c(e0VarA, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable");
            e0VarS = s(e0VarA, hVarK2.g(), hVarK2.d());
            if (e0VarS == null) {
                r();
                throw null;
            }
        }
        return e0VarS;
    }

    public static final void u(int i4) {
        k kVar = f1212f;
        int i5 = ((int[]) kVar.f1190e)[i4];
        kVar.c(i5, kVar.f1186a - 1);
        kVar.f1186a--;
        long[] jArr = (long[]) kVar.f1188c;
        long j4 = jArr[i5];
        int i6 = i5;
        while (i6 > 0) {
            int i7 = ((i6 + 1) >> 1) - 1;
            if (p3.g.g(jArr[i7], j4) <= 0) {
                break;
            }
            kVar.c(i7, i6);
            i6 = i7;
        }
        long[] jArr2 = (long[]) kVar.f1188c;
        int i8 = kVar.f1186a >> 1;
        while (i5 < i8) {
            int i9 = (i5 + 1) << 1;
            int i10 = i9 - 1;
            if (i9 < kVar.f1186a && p3.g.g(jArr2[i9], jArr2[i10]) < 0) {
                if (p3.g.g(jArr2[i9], jArr2[i5]) >= 0) {
                    break;
                }
                kVar.c(i9, i5);
                i5 = i9;
            } else {
                if (p3.g.g(jArr2[i10], jArr2[i5]) >= 0) {
                    break;
                }
                kVar.c(i10, i5);
                i5 = i10;
            }
        }
        ((int[]) kVar.f1190e)[i4] = kVar.f1187b;
        kVar.f1187b = i4;
    }

    public static final Object v(c cVar, o3.c cVar2) {
        long j4 = cVar.f1177b;
        Object objH = cVar2.h(f1210d.b(j4));
        long j5 = f1211e;
        f1211e = 1 + j5;
        m mVarB = f1210d.b(j4);
        f1210d = mVarB;
        cVar.f1177b = j5;
        cVar.f1176a = mVarB;
        cVar.f1150g = 0;
        cVar.f1151h = null;
        cVar.o();
        f1210d = f1210d.e(j5);
        return objH;
    }

    public static final e0 w(e0 e0Var, c0 c0Var, h hVar) {
        e0 e0VarS;
        if (hVar.f()) {
            hVar.n(c0Var);
        }
        long jG = hVar.g();
        e0 e0VarS2 = s(e0Var, jG, hVar.d());
        if (e0VarS2 == null) {
            r();
            throw null;
        }
        if (e0VarS2.f1160a == hVar.g()) {
            return e0VarS2;
        }
        synchronized (f1209c) {
            e0VarS = s(c0Var.a(), jG, hVar.d());
            if (e0VarS == null) {
                r();
                throw null;
            }
            if (e0VarS.f1160a != jG) {
                e0 e0VarM = m(e0VarS, c0Var);
                e0VarM.a(e0VarS);
                e0VarM.f1160a = hVar.g();
                e0VarS = e0VarM;
            }
        }
        if (e0VarS2.f1160a != 1) {
            hVar.n(c0Var);
        }
        return e0VarS;
    }
}
