package k1;

import i.m0;
import i.n0;
import i.x0;
import i.y0;
import i.z0;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class k implements b0, Iterable, w3.a {

    /* renamed from: m, reason: collision with root package name */
    private final m0 f3135m = x0.b();

    /* renamed from: n, reason: collision with root package name */
    private Map f3136n;

    /* renamed from: o, reason: collision with root package name */
    private n0 f3137o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f3138p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f3139q;

    @Override // k1.b0
    public void b(a0 a0Var, Object obj) {
        if ((obj instanceof a) && d(a0Var)) {
            Object objE = this.f3135m.e(a0Var);
            v3.n.c(objE, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
            a aVar = (a) objE;
            m0 m0Var = this.f3135m;
            a aVar2 = (a) obj;
            String strB = aVar2.b();
            if (strB == null) {
                strB = aVar.b();
            }
            i3.e eVarA = aVar2.a();
            if (eVarA == null) {
                eVarA = aVar.a();
            }
            m0Var.w(a0Var, new a(strB, eVarA));
        } else {
            this.f3135m.w(a0Var, obj);
        }
        if (a0Var.a() != null) {
            if (this.f3137o == null) {
                this.f3137o = z0.b();
            }
            n0 n0Var = this.f3137o;
            if (n0Var != null) {
                n0Var.h(a0Var);
            }
        }
    }

    public final void c(k kVar) {
        int i5;
        if (kVar.f3138p) {
            this.f3138p = true;
        }
        if (kVar.f3139q) {
            this.f3139q = true;
        }
        m0 m0Var = kVar.f3135m;
        Object[] objArr = m0Var.f2675b;
        Object[] objArr2 = m0Var.f2676c;
        long[] jArr = m0Var.f2674a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i6 = 0;
        while (true) {
            long j5 = jArr[i6];
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i7 = 8;
                int i8 = 8 - ((~(i6 - length)) >>> 31);
                int i9 = 0;
                while (i9 < i8) {
                    if ((255 & j5) < 128) {
                        int i10 = (i6 << 3) + i9;
                        Object obj = objArr[i10];
                        Object obj2 = objArr2[i10];
                        a0 a0Var = (a0) obj;
                        if (!this.f3135m.b(a0Var)) {
                            this.f3135m.w(a0Var, obj2);
                        } else if (obj2 instanceof a) {
                            Object objE = this.f3135m.e(a0Var);
                            v3.n.c(objE, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                            a aVar = (a) objE;
                            m0 m0Var2 = this.f3135m;
                            String strB = aVar.b();
                            if (strB == null) {
                                strB = ((a) obj2).b();
                            }
                            i5 = i7;
                            String str = strB;
                            i3.e eVarA = aVar.a();
                            if (eVarA == null) {
                                eVarA = ((a) obj2).a();
                            }
                            m0Var2.w(a0Var, new a(str, eVarA));
                        }
                        i5 = i7;
                    } else {
                        i5 = i7;
                    }
                    j5 >>= i5;
                    i9++;
                    i7 = i5;
                }
                if (i8 != i7) {
                    return;
                }
            }
            if (i6 == length) {
                return;
            } else {
                i6++;
            }
        }
    }

    public final boolean d(a0 a0Var) {
        return this.f3135m.c(a0Var);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return v3.n.a(this.f3135m, kVar.f3135m) && this.f3138p == kVar.f3138p && this.f3139q == kVar.f3139q;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean h() {
        /*
            r15 = this;
            i.m0 r0 = r15.f3135m
            java.lang.Object[] r1 = r0.f2675b
            java.lang.Object[] r2 = r0.f2676c
            long[] r0 = r0.f2674a
            int r3 = r0.length
            int r3 = r3 + (-2)
            r4 = 0
            if (r3 < 0) goto L50
            r5 = r4
        Lf:
            r6 = r0[r5]
            long r8 = ~r6
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L4b
            int r8 = r5 - r3
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r4
        L29:
            if (r10 >= r8) goto L49
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L45
            int r11 = r5 << 3
            int r11 = r11 + r10
            r12 = r1[r11]
            r11 = r2[r11]
            k1.a0 r12 = (k1.a0) r12
            boolean r11 = r12.c()
            if (r11 == 0) goto L45
            r0 = 1
            return r0
        L45:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L29
        L49:
            if (r8 != r9) goto L50
        L4b:
            if (r5 == r3) goto L50
            int r5 = r5 + 1
            goto Lf
        L50:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: k1.k.h():boolean");
    }

    public int hashCode() {
        return (((this.f3135m.hashCode() * 31) + Boolean.hashCode(this.f3138p)) * 31) + Boolean.hashCode(this.f3139q);
    }

    public final k i() {
        k kVar = new k();
        kVar.f3138p = this.f3138p;
        kVar.f3139q = this.f3139q;
        kVar.f3135m.r(this.f3135m);
        return kVar;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        Map mapA = this.f3136n;
        if (mapA == null) {
            mapA = this.f3135m.a();
            this.f3136n = mapA;
        }
        return mapA.entrySet().iterator();
    }

    public final Object j(a0 a0Var) {
        Object objE = this.f3135m.e(a0Var);
        if (objE != null) {
            return objE;
        }
        throw new IllegalStateException("Key not present: " + a0Var + " - consider getOrElse or getOrNull");
    }

    public final y0 k() {
        return this.f3137o;
    }

    public final Object l(a0 a0Var, u3.a aVar) {
        Object objE = this.f3135m.e(a0Var);
        return objE == null ? aVar.a() : objE;
    }

    public final Object m(a0 a0Var, u3.a aVar) {
        Object objE = this.f3135m.e(a0Var);
        return objE == null ? aVar.a() : objE;
    }

    public final m0 n() {
        return this.f3135m;
    }

    public final boolean o() {
        return this.f3139q;
    }

    public final boolean p() {
        return this.f3138p;
    }

    public final void q(k kVar) {
        m0 m0Var = kVar.f3135m;
        Object[] objArr = m0Var.f2675b;
        Object[] objArr2 = m0Var.f2676c;
        long[] jArr = m0Var.f2674a;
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
                        int i8 = (i5 << 3) + i7;
                        Object obj = objArr[i8];
                        Object obj2 = objArr2[i8];
                        a0 a0Var = (a0) obj;
                        Object objE = this.f3135m.e(a0Var);
                        v3.n.c(a0Var, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>");
                        Object objD = a0Var.d(objE, obj2);
                        if (objD != null) {
                            this.f3135m.w(a0Var, objD);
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

    public final void r(boolean z4) {
        this.f3139q = z4;
    }

    public final void s(boolean z4) {
        this.f3138p = z4;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x007b A[PHI: r4
      0x007b: PHI (r4v4 java.lang.String) = (r4v3 java.lang.String), (r4v5 java.lang.String) binds: [B:12:0x0042, B:19:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            r19 = this;
            r0 = r19
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            boolean r2 = r0.f3138p
            java.lang.String r3 = ", "
            java.lang.String r4 = ""
            if (r2 == 0) goto L18
            r1.append(r4)
            java.lang.String r2 = "mergeDescendants=true"
            r1.append(r2)
            r4 = r3
        L18:
            boolean r2 = r0.f3139q
            if (r2 == 0) goto L25
            r1.append(r4)
            java.lang.String r2 = "isClearingSemantics=true"
            r1.append(r2)
            r4 = r3
        L25:
            i.m0 r2 = r0.f3135m
            java.lang.Object[] r5 = r2.f2675b
            java.lang.Object[] r6 = r2.f2676c
            long[] r2 = r2.f2674a
            int r7 = r2.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto L80
            r8 = 0
            r9 = r8
        L34:
            r10 = r2[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L7b
            int r12 = r9 - r7
            int r12 = ~r12
            int r12 = r12 >>> 31
            r13 = 8
            int r12 = 8 - r12
            r14 = r8
        L4e:
            if (r14 >= r12) goto L79
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r10
            r17 = 128(0x80, double:6.3E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L75
            int r15 = r9 << 3
            int r15 = r15 + r14
            r16 = r5[r15]
            r15 = r6[r15]
            k1.a0 r16 = (k1.a0) r16
            r1.append(r4)
            java.lang.String r4 = r16.b()
            r1.append(r4)
            java.lang.String r4 = " : "
            r1.append(r4)
            r1.append(r15)
            r4 = r3
        L75:
            long r10 = r10 >> r13
            int r14 = r14 + 1
            goto L4e
        L79:
            if (r12 != r13) goto L80
        L7b:
            if (r9 == r7) goto L80
            int r9 = r9 + 1
            goto L34
        L80:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r3 = 0
            java.lang.String r3 = androidx.compose.ui.platform.k2.a(r0, r3)
            r2.append(r3)
            java.lang.String r3 = "{ "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = " }"
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: k1.k.toString():java.lang.String");
    }
}
