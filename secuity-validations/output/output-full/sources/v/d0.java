package v;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d0 extends f0.e0 {

    /* renamed from: h, reason: collision with root package name */
    public static final Object f3172h = new Object();

    /* renamed from: c, reason: collision with root package name */
    public long f3173c;

    /* renamed from: d, reason: collision with root package name */
    public int f3174d;

    /* renamed from: e, reason: collision with root package name */
    public i.a0 f3175e;

    /* renamed from: f, reason: collision with root package name */
    public Object f3176f;

    /* renamed from: g, reason: collision with root package name */
    public int f3177g;

    public d0(long j4) {
        super(j4);
        i.a0 a0Var = i.j0.f1541a;
        p3.g.c(a0Var, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
        this.f3175e = a0Var;
        this.f3176f = f3172h;
    }

    @Override // f0.e0
    public final void a(f0.e0 e0Var) {
        p3.g.c(e0Var, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>");
        d0 d0Var = (d0) e0Var;
        this.f3175e = d0Var.f3175e;
        this.f3176f = d0Var.f3176f;
        this.f3177g = d0Var.f3177g;
    }

    @Override // f0.e0
    public final f0.e0 b(long j4) {
        return new d0(j4);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean c(v.e0 r7, f0.h r8) {
        /*
            r6 = this;
            java.lang.Object r0 = f0.p.f1209c
            monitor-enter(r0)
            long r1 = r6.f3173c     // Catch: java.lang.Throwable -> L1a
            long r3 = r8.g()     // Catch: java.lang.Throwable -> L1a
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L1c
            int r1 = r6.f3174d     // Catch: java.lang.Throwable -> L1a
            int r4 = r8.h()     // Catch: java.lang.Throwable -> L1a
            if (r1 == r4) goto L18
            goto L1c
        L18:
            r1 = r3
            goto L1d
        L1a:
            r7 = move-exception
            goto L47
        L1c:
            r1 = r2
        L1d:
            monitor-exit(r0)
            java.lang.Object r4 = r6.f3176f
            java.lang.Object r5 = v.d0.f3172h
            if (r4 == r5) goto L2f
            if (r1 == 0) goto L30
            int r4 = r6.f3177g
            int r7 = r6.d(r7, r8)
            if (r4 != r7) goto L2f
            goto L30
        L2f:
            r2 = r3
        L30:
            if (r2 == 0) goto L46
            if (r1 == 0) goto L46
            monitor-enter(r0)
            long r3 = r8.g()     // Catch: java.lang.Throwable -> L43
            r6.f3173c = r3     // Catch: java.lang.Throwable -> L43
            int r7 = r8.h()     // Catch: java.lang.Throwable -> L43
            r6.f3174d = r7     // Catch: java.lang.Throwable -> L43
            monitor-exit(r0)
            return r2
        L43:
            r7 = move-exception
            monitor-exit(r0)
            throw r7
        L46:
            return r2
        L47:
            monitor-exit(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: v.d0.c(v.e0, f0.h):boolean");
    }

    public final int d(e0 e0Var, f0.h hVar) throws Throwable {
        i.a0 a0Var;
        int iIdentityHashCode;
        long[] jArr;
        int i4;
        long[] jArr2;
        int i5;
        int i6;
        f0.e0 e0VarG;
        synchronized (f0.p.f1209c) {
            a0Var = this.f3175e;
        }
        int i7 = 7;
        if (a0Var.f1463e == 0) {
            return 7;
        }
        x.e eVarH = y.h();
        Object[] objArr = eVarH.f3741d;
        int i8 = eVarH.f3743f;
        for (int i9 = 0; i9 < i8; i9++) {
            ((f0.x) objArr[i9]).b();
        }
        try {
            Object[] objArr2 = a0Var.f1460b;
            int[] iArr = a0Var.f1461c;
            long[] jArr3 = a0Var.f1459a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                iIdentityHashCode = 7;
                int i10 = 0;
                while (true) {
                    long j4 = jArr3[i10];
                    if ((((~j4) << i7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8;
                        int i12 = 8 - ((~(i10 - length)) >>> 31);
                        int i13 = 0;
                        while (i13 < i12) {
                            if ((j4 & 255) < 128) {
                                int i14 = (i10 << 3) + i13;
                                Object obj = objArr2[i14];
                                i5 = i7;
                                int i15 = iArr[i14];
                                i6 = i11;
                                f0.c0 c0Var = (f0.c0) obj;
                                if (i15 != 1) {
                                    jArr2 = jArr3;
                                } else {
                                    if (c0Var instanceof e0) {
                                        try {
                                            e0 e0Var2 = (e0) c0Var;
                                            e0VarG = e0Var2.g((d0) f0.p.j(e0Var2.f3186f, hVar), hVar, false, e0Var2.f3185e);
                                        } catch (Throwable th) {
                                            th = th;
                                            Object[] objArr3 = eVarH.f3741d;
                                            int i16 = eVarH.f3743f;
                                            for (int i17 = 0; i17 < i16; i17++) {
                                                ((f0.x) objArr3[i17]).a();
                                            }
                                            throw th;
                                        }
                                    } else {
                                        e0VarG = f0.p.j(c0Var.a(), hVar);
                                    }
                                    jArr2 = jArr3;
                                    iIdentityHashCode = (((iIdentityHashCode * 31) + System.identityHashCode(e0VarG)) * 31) + Long.hashCode(e0VarG.f1160a);
                                }
                            } else {
                                jArr2 = jArr3;
                                i5 = i7;
                                i6 = i11;
                            }
                            j4 >>= i6;
                            i13++;
                            i7 = i5;
                            jArr3 = jArr2;
                            i11 = i6;
                        }
                        jArr = jArr3;
                        i4 = i7;
                        if (i12 != i11) {
                            break;
                        }
                    } else {
                        jArr = jArr3;
                        i4 = i7;
                    }
                    if (i10 == length) {
                        i7 = iIdentityHashCode;
                        break;
                    }
                    i10++;
                    i7 = i4;
                    jArr3 = jArr;
                }
            }
            iIdentityHashCode = i7;
            Object[] objArr4 = eVarH.f3741d;
            int i18 = eVarH.f3743f;
            for (int i19 = 0; i19 < i18; i19++) {
                ((f0.x) objArr4[i19]).a();
            }
            return iIdentityHashCode;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
