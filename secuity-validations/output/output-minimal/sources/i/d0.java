package i;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class d0 extends m {

    /* renamed from: f, reason: collision with root package name */
    private int f2536f;

    public /* synthetic */ d0(int i5, int i6, v3.h hVar) {
        this((i6 & 1) != 0 ? 6 : i5);
    }

    private final int i(int i5) {
        int iHashCode = Integer.hashCode(i5) * (-862048943);
        int i6 = iHashCode ^ (iHashCode << 16);
        int i7 = i6 >>> 7;
        int i8 = i6 & 127;
        int i9 = this.f2597d;
        int i10 = i7 & i9;
        int i11 = 0;
        while (true) {
            long[] jArr = this.f2594a;
            int i12 = i10 >> 3;
            int i13 = (i10 & 7) << 3;
            int i14 = 1;
            long j5 = ((jArr[i12 + 1] << (64 - i13)) & ((-i13) >> 63)) | (jArr[i12] >>> i13);
            long j6 = i8;
            int i15 = i11;
            long j7 = j5 ^ (j6 * 72340172838076673L);
            long j8 = (~j7) & (j7 - 72340172838076673L) & (-9187201950435737472L);
            while (j8 != 0) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j8) >> 3) + i10) & i9;
                int i16 = i14;
                if (this.f2595b[iNumberOfTrailingZeros] == i5) {
                    return iNumberOfTrailingZeros;
                }
                j8 &= j8 - 1;
                i14 = i16;
            }
            int i17 = i14;
            if ((((~j5) << 6) & j5 & (-9187201950435737472L)) != 0) {
                int iJ = j(i7);
                if (this.f2536f == 0 && ((this.f2594a[iJ >> 3] >> ((iJ & 7) << 3)) & 255) != 254) {
                    f();
                    iJ = j(i7);
                }
                this.f2598e++;
                int i18 = this.f2536f;
                long[] jArr2 = this.f2594a;
                int i19 = iJ >> 3;
                long j9 = jArr2[i19];
                int i20 = (iJ & 7) << 3;
                this.f2536f = i18 - (((j9 >> i20) & 255) == 128 ? i17 : 0);
                int i21 = this.f2597d;
                long j10 = ((~(255 << i20)) & j9) | (j6 << i20);
                jArr2[i19] = j10;
                jArr2[(((iJ - 7) & i21) + (i21 & 7)) >> 3] = j10;
                return iJ;
            }
            i11 = i15 + 8;
            i10 = (i10 + i11) & i9;
        }
    }

    private final int j(int i5) {
        int i6 = this.f2597d;
        int i7 = i5 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr = this.f2594a;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j5 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j6 = j5 & ((~j5) << 7) & (-9187201950435737472L);
            if (j6 != 0) {
                return (i7 + (Long.numberOfTrailingZeros(j6) >> 3)) & i6;
            }
            i8 += 8;
            i7 = (i7 + i8) & i6;
        }
    }

    private final void k() {
        this.f2536f = x0.a(c()) - this.f2598e;
    }

    private final void l(int i5) {
        long[] jArr;
        if (i5 == 0) {
            jArr = x0.f2688a;
        } else {
            long[] jArr2 = new long[((i5 + 15) & (-8)) >> 3];
            j3.k.q(jArr2, -9187201950435737472L, 0, 0, 6, null);
            jArr = jArr2;
        }
        this.f2594a = jArr;
        int i6 = i5 >> 3;
        long j5 = 255 << ((i5 & 7) << 3);
        jArr[i6] = (jArr[i6] & (~j5)) | j5;
        k();
    }

    private final void m(int i5) {
        int iMax = i5 > 0 ? Math.max(7, x0.d(i5)) : 0;
        this.f2597d = iMax;
        l(iMax);
        this.f2595b = new int[iMax];
        this.f2596c = new Object[iMax];
    }

    public final void f() {
        if (this.f2597d <= 8 || Long.compare(i3.u.a(i3.u.a(this.f2598e) * 32) ^ Long.MIN_VALUE, i3.u.a(i3.u.a(this.f2597d) * 25) ^ Long.MIN_VALUE) > 0) {
            p(x0.c(this.f2597d));
        } else {
            h();
        }
    }

    public final void g() {
        this.f2598e = 0;
        long[] jArr = this.f2594a;
        if (jArr != x0.f2688a) {
            j3.k.q(jArr, -9187201950435737472L, 0, 0, 6, null);
            long[] jArr2 = this.f2594a;
            int i5 = this.f2597d;
            int i6 = i5 >> 3;
            long j5 = 255 << ((i5 & 7) << 3);
            jArr2[i6] = (jArr2[i6] & (~j5)) | j5;
        }
        j3.k.o(this.f2596c, null, 0, this.f2597d);
        k();
    }

    public final void h() {
        long j5;
        long[] jArr = this.f2594a;
        int i5 = this.f2597d;
        int[] iArr = this.f2595b;
        Object[] objArr = this.f2596c;
        int i6 = (i5 + 7) >> 3;
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            long j6 = jArr[i8] & (-9187201950435737472L);
            jArr[i8] = (-72340172838076674L) & ((~j6) + (j6 >>> 7));
        }
        int iA = j3.k.A(jArr);
        int i9 = iA - 1;
        long j7 = 72057594037927935L;
        jArr[i9] = (jArr[i9] & 72057594037927935L) | (-72057594037927936L);
        jArr[iA] = jArr[0];
        int i10 = 0;
        while (i10 != i5) {
            int i11 = i10 >> 3;
            int i12 = (i10 & 7) << 3;
            long j8 = (jArr[i11] >> i12) & 255;
            if (j8 != 128 && j8 == 254) {
                int iHashCode = Integer.hashCode(iArr[i10]) * (-862048943);
                int i13 = (iHashCode ^ (iHashCode << 16)) >>> 7;
                int iJ = j(i13);
                int i14 = i13 & i5;
                int i15 = i7;
                if (((iJ - i14) & i5) / 8 == ((i10 - i14) & i5) / 8) {
                    jArr[i11] = ((r8 & 127) << i12) | ((~(255 << i12)) & jArr[i11]);
                    jArr[j3.k.A(jArr)] = (jArr[i15] & j7) | Long.MIN_VALUE;
                    i10++;
                    i7 = i15;
                } else {
                    int i16 = iJ >> 3;
                    long j9 = jArr[i16];
                    int i17 = (iJ & 7) << 3;
                    if (((j9 >> i17) & 255) == 128) {
                        j5 = j7;
                        jArr[i16] = ((r8 & 127) << i17) | (j9 & (~(255 << i17)));
                        jArr[i11] = (jArr[i11] & (~(255 << i12))) | (128 << i12);
                        iArr[iJ] = iArr[i10];
                        iArr[i10] = i15;
                        objArr[iJ] = objArr[i10];
                        objArr[i10] = null;
                    } else {
                        j5 = j7;
                        jArr[i16] = ((r8 & 127) << i17) | (j9 & (~(255 << i17)));
                        int i18 = iArr[iJ];
                        iArr[iJ] = iArr[i10];
                        iArr[i10] = i18;
                        Object obj = objArr[iJ];
                        objArr[iJ] = objArr[i10];
                        objArr[i10] = obj;
                        i10--;
                    }
                    jArr[j3.k.A(jArr)] = (jArr[i15] & j5) | Long.MIN_VALUE;
                    i10++;
                    i7 = i15;
                    j7 = j5;
                }
            } else {
                i10++;
            }
        }
        k();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0061, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0063, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object n(int r14) {
        /*
            r13 = this;
            int r0 = java.lang.Integer.hashCode(r14)
            r1 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r0 = r0 * r1
            int r1 = r0 << 16
            r0 = r0 ^ r1
            r1 = r0 & 127(0x7f, float:1.78E-43)
            int r2 = r13.f2597d
            int r0 = r0 >>> 7
            r0 = r0 & r2
            r3 = 0
        L13:
            long[] r4 = r13.f2594a
            int r5 = r0 >> 3
            r6 = r0 & 7
            int r6 = r6 << 3
            r7 = r4[r5]
            long r7 = r7 >>> r6
            int r5 = r5 + 1
            r9 = r4[r5]
            int r4 = 64 - r6
            long r4 = r9 << r4
            long r9 = (long) r6
            long r9 = -r9
            r6 = 63
            long r9 = r9 >> r6
            long r4 = r4 & r9
            long r4 = r4 | r7
            long r6 = (long) r1
            r8 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r6 = r6 * r8
            long r6 = r6 ^ r4
            long r8 = r6 - r8
            long r6 = ~r6
            long r6 = r6 & r8
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
        L3f:
            r10 = 0
            int r12 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r12 == 0) goto L5a
            int r10 = java.lang.Long.numberOfTrailingZeros(r6)
            int r10 = r10 >> 3
            int r10 = r10 + r0
            r10 = r10 & r2
            int[] r11 = r13.f2595b
            r11 = r11[r10]
            if (r11 != r14) goto L54
            goto L64
        L54:
            r10 = 1
            long r10 = r6 - r10
            long r6 = r6 & r10
            goto L3f
        L5a:
            long r6 = ~r4
            r12 = 6
            long r6 = r6 << r12
            long r4 = r4 & r6
            long r4 = r4 & r8
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 == 0) goto L6d
            r10 = -1
        L64:
            if (r10 < 0) goto L6b
            java.lang.Object r14 = r13.o(r10)
            return r14
        L6b:
            r14 = 0
            return r14
        L6d:
            int r3 = r3 + 8
            int r0 = r0 + r3
            r0 = r0 & r2
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: i.d0.n(int):java.lang.Object");
    }

    public final Object o(int i5) {
        this.f2598e--;
        long[] jArr = this.f2594a;
        int i6 = this.f2597d;
        int i7 = i5 >> 3;
        int i8 = (i5 & 7) << 3;
        long j5 = (jArr[i7] & (~(255 << i8))) | (254 << i8);
        jArr[i7] = j5;
        jArr[(((i5 - 7) & i6) + (i6 & 7)) >> 3] = j5;
        Object[] objArr = this.f2596c;
        Object obj = objArr[i5];
        objArr[i5] = null;
        return obj;
    }

    public final void p(int i5) {
        long[] jArr;
        d0 d0Var = this;
        long[] jArr2 = d0Var.f2594a;
        int[] iArr = d0Var.f2595b;
        Object[] objArr = d0Var.f2596c;
        int i6 = d0Var.f2597d;
        m(i5);
        long[] jArr3 = d0Var.f2594a;
        int[] iArr2 = d0Var.f2595b;
        Object[] objArr2 = d0Var.f2596c;
        int i7 = d0Var.f2597d;
        int i8 = 0;
        while (i8 < i6) {
            if (((jArr2[i8 >> 3] >> ((i8 & 7) << 3)) & 255) < 128) {
                int i9 = iArr[i8];
                int iHashCode = Integer.hashCode(i9) * (-862048943);
                int i10 = iHashCode ^ (iHashCode << 16);
                int iJ = d0Var.j(i10 >>> 7);
                long j5 = i10 & 127;
                int i11 = iJ >> 3;
                int i12 = (iJ & 7) << 3;
                jArr = jArr2;
                long j6 = (jArr3[i11] & (~(255 << i12))) | (j5 << i12);
                jArr3[i11] = j6;
                jArr3[(((iJ - 7) & i7) + (i7 & 7)) >> 3] = j6;
                iArr2[iJ] = i9;
                objArr2[iJ] = objArr[i8];
            } else {
                jArr = jArr2;
            }
            i8++;
            d0Var = this;
            jArr2 = jArr;
        }
    }

    public final void q(int i5, Object obj) {
        int i6 = i(i5);
        this.f2595b[i6] = i5;
        this.f2596c[i6] = obj;
    }

    public d0(int i5) {
        super(null);
        if (!(i5 >= 0)) {
            j.d.a("Capacity must be a positive value.");
        }
        m(x0.e(i5));
    }
}
