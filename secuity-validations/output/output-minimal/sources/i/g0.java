package i;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class g0 extends s {

    /* renamed from: f, reason: collision with root package name */
    private int f2566f;

    public g0(int i5) {
        super(null);
        if (!(i5 >= 0)) {
            j.d.a("Capacity must be a positive value.");
        }
        m(x0.e(i5));
    }

    private final int i(long j5) {
        int iHashCode = Long.hashCode(j5) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 >>> 7;
        int i7 = i5 & 127;
        int i8 = this.f2649d;
        int i9 = i6 & i8;
        int i10 = 0;
        while (true) {
            long[] jArr = this.f2646a;
            int i11 = i9 >> 3;
            int i12 = (i9 & 7) << 3;
            long j6 = ((jArr[i11 + 1] << (64 - i12)) & ((-i12) >> 63)) | (jArr[i11] >>> i12);
            long j7 = i7;
            int i13 = i10;
            long j8 = j6 ^ (j7 * 72340172838076673L);
            for (long j9 = (~j8) & (j8 - 72340172838076673L) & (-9187201950435737472L); j9 != 0; j9 &= j9 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j9) >> 3) + i9) & i8;
                if (this.f2647b[iNumberOfTrailingZeros] == j5) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j6) << 6) & j6 & (-9187201950435737472L)) != 0) {
                int iJ = j(i6);
                if (this.f2566f == 0 && ((this.f2646a[iJ >> 3] >> ((iJ & 7) << 3)) & 255) != 254) {
                    f();
                    iJ = j(i6);
                }
                this.f2650e++;
                int i14 = this.f2566f;
                long[] jArr2 = this.f2646a;
                int i15 = iJ >> 3;
                long j10 = jArr2[i15];
                int i16 = (iJ & 7) << 3;
                this.f2566f = i14 - (((j10 >> i16) & 255) == 128 ? 1 : 0);
                int i17 = this.f2649d;
                long j11 = ((~(255 << i16)) & j10) | (j7 << i16);
                jArr2[i15] = j11;
                jArr2[(((iJ - 7) & i17) + (i17 & 7)) >> 3] = j11;
                return iJ;
            }
            i10 = i13 + 8;
            i9 = (i9 + i10) & i8;
        }
    }

    private final int j(int i5) {
        int i6 = this.f2649d;
        int i7 = i5 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr = this.f2646a;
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
        this.f2566f = x0.a(c()) - this.f2650e;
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
        this.f2646a = jArr;
        int i6 = i5 >> 3;
        long j5 = 255 << ((i5 & 7) << 3);
        jArr[i6] = (jArr[i6] & (~j5)) | j5;
        k();
    }

    private final void m(int i5) {
        int iMax = i5 > 0 ? Math.max(7, x0.d(i5)) : 0;
        this.f2649d = iMax;
        l(iMax);
        this.f2647b = new long[iMax];
        this.f2648c = new Object[iMax];
    }

    public final void f() {
        if (this.f2649d <= 8 || Long.compare(i3.u.a(i3.u.a(this.f2650e) * 32) ^ Long.MIN_VALUE, i3.u.a(i3.u.a(this.f2649d) * 25) ^ Long.MIN_VALUE) > 0) {
            n(x0.c(this.f2649d));
        } else {
            h();
        }
    }

    public final void g() {
        this.f2650e = 0;
        long[] jArr = this.f2646a;
        if (jArr != x0.f2688a) {
            j3.k.q(jArr, -9187201950435737472L, 0, 0, 6, null);
            long[] jArr2 = this.f2646a;
            int i5 = this.f2649d;
            int i6 = i5 >> 3;
            long j5 = 255 << ((i5 & 7) << 3);
            jArr2[i6] = (jArr2[i6] & (~j5)) | j5;
        }
        j3.k.o(this.f2648c, null, 0, this.f2649d);
        k();
    }

    public final void h() {
        long j5;
        long[] jArr = this.f2646a;
        int i5 = this.f2649d;
        long[] jArr2 = this.f2647b;
        Object[] objArr = this.f2648c;
        int i6 = (i5 + 7) >> 3;
        boolean z4 = false;
        for (int i7 = 0; i7 < i6; i7++) {
            long j6 = jArr[i7] & (-9187201950435737472L);
            jArr[i7] = (-72340172838076674L) & ((~j6) + (j6 >>> 7));
        }
        int iA = j3.k.A(jArr);
        int i8 = iA - 1;
        long j7 = 72057594037927935L;
        jArr[i8] = (jArr[i8] & 72057594037927935L) | (-72057594037927936L);
        jArr[iA] = jArr[0];
        int i9 = 0;
        while (i9 != i5) {
            int i10 = i9 >> 3;
            int i11 = (i9 & 7) << 3;
            long j8 = (jArr[i10] >> i11) & 255;
            if (j8 != 128 && j8 == 254) {
                int iHashCode = Long.hashCode(jArr2[i9]) * (-862048943);
                int i12 = (iHashCode ^ (iHashCode << 16)) >>> 7;
                int iJ = j(i12);
                int i13 = i12 & i5;
                boolean z5 = z4;
                if (((iJ - i13) & i5) / 8 == ((i9 - i13) & i5) / 8) {
                    jArr[i10] = ((r8 & 127) << i11) | ((~(255 << i11)) & jArr[i10]);
                    jArr[j3.k.A(jArr)] = (jArr[z5 ? 1 : 0] & j7) | Long.MIN_VALUE;
                    i9++;
                    z4 = z5 ? 1 : 0;
                } else {
                    int i14 = iJ >> 3;
                    long j9 = jArr[i14];
                    int i15 = (iJ & 7) << 3;
                    if (((j9 >> i15) & 255) == 128) {
                        j5 = j7;
                        jArr[i14] = ((r8 & 127) << i15) | (j9 & (~(255 << i15)));
                        jArr[i10] = (jArr[i10] & (~(255 << i11))) | (128 << i11);
                        jArr2[iJ] = jArr2[i9];
                        jArr2[i9] = 0;
                        objArr[iJ] = objArr[i9];
                        objArr[i9] = null;
                    } else {
                        j5 = j7;
                        jArr[i14] = ((r8 & 127) << i15) | (j9 & (~(255 << i15)));
                        long j10 = jArr2[iJ];
                        jArr2[iJ] = jArr2[i9];
                        jArr2[i9] = j10;
                        Object obj = objArr[iJ];
                        objArr[iJ] = objArr[i9];
                        objArr[i9] = obj;
                        i9--;
                    }
                    jArr[j3.k.A(jArr)] = (jArr[z5 ? 1 : 0] & j5) | Long.MIN_VALUE;
                    i9++;
                    z4 = z5 ? 1 : 0;
                    j7 = j5;
                }
            } else {
                i9++;
            }
        }
        k();
    }

    public final void n(int i5) {
        long[] jArr;
        g0 g0Var = this;
        long[] jArr2 = g0Var.f2646a;
        long[] jArr3 = g0Var.f2647b;
        Object[] objArr = g0Var.f2648c;
        int i6 = g0Var.f2649d;
        m(i5);
        long[] jArr4 = g0Var.f2646a;
        long[] jArr5 = g0Var.f2647b;
        Object[] objArr2 = g0Var.f2648c;
        int i7 = g0Var.f2649d;
        int i8 = 0;
        while (i8 < i6) {
            if (((jArr2[i8 >> 3] >> ((i8 & 7) << 3)) & 255) < 128) {
                long j5 = jArr3[i8];
                int iHashCode = Long.hashCode(j5) * (-862048943);
                int i9 = iHashCode ^ (iHashCode << 16);
                int iJ = g0Var.j(i9 >>> 7);
                long j6 = i9 & 127;
                int i10 = iJ >> 3;
                int i11 = (iJ & 7) << 3;
                jArr = jArr2;
                long j7 = (jArr4[i10] & (~(255 << i11))) | (j6 << i11);
                jArr4[i10] = j7;
                jArr4[(((iJ - 7) & i7) + (i7 & 7)) >> 3] = j7;
                jArr5[iJ] = j5;
                objArr2[iJ] = objArr[i8];
            } else {
                jArr = jArr2;
            }
            i8++;
            g0Var = this;
            jArr2 = jArr;
        }
    }

    public final void o(long j5, Object obj) {
        int i5 = i(j5);
        this.f2647b[i5] = j5;
        this.f2648c[i5] = obj;
    }
}
