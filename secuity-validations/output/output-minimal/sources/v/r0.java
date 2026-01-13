package v;

import f0.l;
import v.s0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class r0 extends f0.l0 implements s0 {

    /* renamed from: n, reason: collision with root package name */
    private final u3.a f5450n;

    /* renamed from: o, reason: collision with root package name */
    private final j4 f5451o;

    /* renamed from: p, reason: collision with root package name */
    private a f5452p = new a(f0.v.M().i());

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a extends f0.m0 implements s0.a {

        /* renamed from: h, reason: collision with root package name */
        public static final C0090a f5453h = new C0090a(null);

        /* renamed from: i, reason: collision with root package name */
        public static final int f5454i = 8;

        /* renamed from: j, reason: collision with root package name */
        private static final Object f5455j = new Object();

        /* renamed from: c, reason: collision with root package name */
        private long f5456c;

        /* renamed from: d, reason: collision with root package name */
        private int f5457d;

        /* renamed from: e, reason: collision with root package name */
        private i.p0 f5458e;

        /* renamed from: f, reason: collision with root package name */
        private Object f5459f;

        /* renamed from: g, reason: collision with root package name */
        private int f5460g;

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        /* renamed from: v.r0$a$a, reason: collision with other inner class name */
        public static final class C0090a {
            public /* synthetic */ C0090a(v3.h hVar) {
                this();
            }

            public final Object a() {
                return a.f5455j;
            }

            private C0090a() {
            }
        }

        public a(long j5) {
            super(j5);
            this.f5458e = i.q0.a();
            this.f5459f = f5455j;
        }

        @Override // v.s0.a
        public Object a() {
            return this.f5459f;
        }

        @Override // v.s0.a
        public i.p0 b() {
            return this.f5458e;
        }

        @Override // f0.m0
        public void c(f0.m0 m0Var) {
            v3.n.c(m0Var, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>");
            a aVar = (a) m0Var;
            m(aVar.b());
            this.f5459f = aVar.f5459f;
            this.f5460g = aVar.f5460g;
        }

        @Override // f0.m0
        public f0.m0 d(long j5) {
            return new a(j5);
        }

        public final Object j() {
            return this.f5459f;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean k(v.s0 r6, f0.l r7) {
            /*
                r5 = this;
                java.lang.Object r0 = f0.v.O()
                monitor-enter(r0)
                long r1 = r5.f5456c     // Catch: java.lang.Throwable -> L1c
                long r3 = r7.i()     // Catch: java.lang.Throwable -> L1c
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                r2 = 1
                r3 = 0
                if (r1 != 0) goto L1e
                int r1 = r5.f5457d     // Catch: java.lang.Throwable -> L1c
                int r4 = r7.j()     // Catch: java.lang.Throwable -> L1c
                if (r1 == r4) goto L1a
                goto L1e
            L1a:
                r1 = r3
                goto L1f
            L1c:
                r6 = move-exception
                goto L4f
            L1e:
                r1 = r2
            L1f:
                monitor-exit(r0)
                java.lang.Object r0 = r5.f5459f
                java.lang.Object r4 = v.r0.a.f5455j
                if (r0 == r4) goto L31
                if (r1 == 0) goto L32
                int r0 = r5.f5460g
                int r6 = r5.l(r6, r7)
                if (r0 != r6) goto L31
                goto L32
            L31:
                r2 = r3
            L32:
                if (r2 == 0) goto L4e
                if (r1 == 0) goto L4e
                java.lang.Object r6 = f0.v.O()
                monitor-enter(r6)
                long r0 = r7.i()     // Catch: java.lang.Throwable -> L4b
                r5.f5456c = r0     // Catch: java.lang.Throwable -> L4b
                int r7 = r7.j()     // Catch: java.lang.Throwable -> L4b
                r5.f5457d = r7     // Catch: java.lang.Throwable -> L4b
                i3.x r7 = i3.x.f2830a     // Catch: java.lang.Throwable -> L4b
                monitor-exit(r6)
                return r2
            L4b:
                r7 = move-exception
                monitor-exit(r6)
                throw r7
            L4e:
                return r2
            L4f:
                monitor-exit(r0)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: v.r0.a.k(v.s0, f0.l):boolean");
        }

        public final int l(s0 s0Var, f0.l lVar) {
            i.p0 p0VarB;
            int iA;
            int i5;
            int i6;
            int i7;
            synchronized (f0.v.O()) {
                p0VarB = b();
            }
            int i8 = 7;
            if (!p0VarB.h()) {
                return 7;
            }
            x.c cVarA = k4.a();
            Object[] objArr = cVarA.f5856m;
            int iK = cVarA.k();
            for (int i9 = 0; i9 < iK; i9++) {
                ((t0) objArr[i9]).b(s0Var);
            }
            try {
                Object[] objArr2 = p0VarB.f2625b;
                int[] iArr = p0VarB.f2626c;
                long[] jArr = p0VarB.f2624a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    iA = 7;
                    int i10 = 0;
                    while (true) {
                        long j5 = jArr[i10];
                        if ((((~j5) << i8) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i11 = 8;
                            int i12 = 8 - ((~(i10 - length)) >>> 31);
                            int i13 = 0;
                            while (i13 < i12) {
                                if ((j5 & 255) < 128) {
                                    int i14 = (i10 << 3) + i13;
                                    i6 = i8;
                                    f0.k0 k0Var = (f0.k0) objArr2[i14];
                                    i7 = i11;
                                    if (iArr[i14] == 1) {
                                        f0.m0 m0VarS = k0Var instanceof r0 ? ((r0) k0Var).s(lVar) : f0.v.L(k0Var.c(), lVar);
                                        iA = (((iA * 31) + d0.q.a(m0VarS)) * 31) + Long.hashCode(m0VarS.f());
                                    }
                                } else {
                                    i6 = i8;
                                    i7 = i11;
                                }
                                j5 >>= i7;
                                i13++;
                                i11 = i7;
                                i8 = i6;
                            }
                            i5 = i8;
                            if (i12 != i11) {
                                break;
                            }
                        } else {
                            i5 = i8;
                        }
                        if (i10 == length) {
                            i8 = iA;
                            break;
                        }
                        i10++;
                        i8 = i5;
                    }
                }
                iA = i8;
                i3.x xVar = i3.x.f2830a;
                Object[] objArr3 = cVarA.f5856m;
                int iK2 = cVarA.k();
                for (int i15 = 0; i15 < iK2; i15++) {
                    ((t0) objArr3[i15]).a(s0Var);
                }
                return iA;
            } catch (Throwable th) {
                Object[] objArr4 = cVarA.f5856m;
                int iK3 = cVarA.k();
                for (int i16 = 0; i16 < iK3; i16++) {
                    ((t0) objArr4[i16]).a(s0Var);
                }
                throw th;
            }
        }

        public void m(i.p0 p0Var) {
            this.f5458e = p0Var;
        }

        public final void n(Object obj) {
            this.f5459f = obj;
        }

        public final void o(int i5) {
            this.f5460g = i5;
        }

        public final void p(long j5) {
            this.f5456c = j5;
        }

        public final void q(int i5) {
            this.f5457d = i5;
        }
    }

    public r0(u3.a aVar, j4 j4Var) {
        this.f5450n = aVar;
        this.f5451o = j4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final v.r0.a t(v.r0.a r22, f0.l r23, boolean r24, u3.a r25) {
        /*
            Method dump skipped, instructions count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.r0.t(v.r0$a, f0.l, boolean, u3.a):v.r0$a");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i3.x u(r0 r0Var, d0.h hVar, i.i0 i0Var, int i5, Object obj) {
        if (obj == r0Var) {
            throw new IllegalStateException("A derived state calculation cannot read itself");
        }
        if (obj instanceof f0.k0) {
            i0Var.u(obj, Math.min(hVar.a() - i5, i0Var.e(obj, Integer.MAX_VALUE)));
        }
        return i3.x.f2830a;
    }

    private final String v() {
        a aVar = (a) f0.v.K(this.f5452p);
        return aVar.k(this, f0.l.f2063e.c()) ? String.valueOf(aVar.j()) : "<Not calculated>";
    }

    @Override // v.s0
    public j4 a() {
        return this.f5451o;
    }

    @Override // f0.k0
    public f0.m0 c() {
        return this.f5452p;
    }

    @Override // v.t4
    public Object getValue() {
        l.a aVar = f0.l.f2063e;
        u3.l lVarG = aVar.c().g();
        if (lVarG != null) {
            lVarG.i(this);
        }
        f0.l lVarC = aVar.c();
        return t((a) f0.v.L(this.f5452p, lVarC), lVarC, true, this.f5450n).j();
    }

    @Override // v.s0
    public s0.a n() {
        f0.l lVarC = f0.l.f2063e.c();
        return t((a) f0.v.L(this.f5452p, lVarC), lVarC, false, this.f5450n);
    }

    @Override // f0.k0
    public void o(f0.m0 m0Var) {
        v3.n.c(m0Var, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>");
        this.f5452p = (a) m0Var;
    }

    public final f0.m0 s(f0.l lVar) {
        return t((a) f0.v.L(this.f5452p, lVar), lVar, false, this.f5450n);
    }

    public String toString() {
        return "DerivedState(value=" + v() + ")@" + hashCode();
    }
}
