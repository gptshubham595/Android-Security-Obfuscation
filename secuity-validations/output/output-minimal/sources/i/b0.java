package i;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b0 extends i {

    /* renamed from: f, reason: collision with root package name */
    private int f2531f;

    public b0(int i5) {
        super(null);
        if (!(i5 >= 0)) {
            j.d.a("Capacity must be a positive value.");
        }
        o(x0.e(i5));
    }

    private final int k(int i5) {
        int i6 = this.f2574d;
        int i7 = i5 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr = this.f2571a;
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

    private final int l(int i5) {
        int iHashCode = Integer.hashCode(i5) * (-862048943);
        int i6 = iHashCode ^ (iHashCode << 16);
        int i7 = i6 >>> 7;
        int i8 = i6 & 127;
        int i9 = this.f2574d;
        int i10 = i7 & i9;
        int i11 = 0;
        while (true) {
            long[] jArr = this.f2571a;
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
                if (this.f2572b[iNumberOfTrailingZeros] == i5) {
                    return iNumberOfTrailingZeros;
                }
                j8 &= j8 - 1;
                i14 = i16;
            }
            int i17 = i14;
            if ((((~j5) << 6) & j5 & (-9187201950435737472L)) != 0) {
                int iK = k(i7);
                if (this.f2531f == 0 && ((this.f2571a[iK >> 3] >> ((iK & 7) << 3)) & 255) != 254) {
                    h();
                    iK = k(i7);
                }
                this.f2575e++;
                int i18 = this.f2531f;
                long[] jArr2 = this.f2571a;
                int i19 = iK >> 3;
                long j9 = jArr2[i19];
                int i20 = (iK & 7) << 3;
                this.f2531f = i18 - (((j9 >> i20) & 255) == 128 ? i17 : 0);
                int i21 = this.f2574d;
                long j10 = ((~(255 << i20)) & j9) | (j6 << i20);
                jArr2[i19] = j10;
                jArr2[(((iK - 7) & i21) + (i21 & 7)) >> 3] = j10;
                return ~iK;
            }
            i11 = i15 + 8;
            i10 = (i10 + i11) & i9;
        }
    }

    private final void m() {
        this.f2531f = x0.a(d()) - this.f2575e;
    }

    private final void n(int i5) {
        long[] jArr;
        if (i5 == 0) {
            jArr = x0.f2688a;
        } else {
            long[] jArr2 = new long[((i5 + 15) & (-8)) >> 3];
            j3.k.q(jArr2, -9187201950435737472L, 0, 0, 6, null);
            jArr = jArr2;
        }
        this.f2571a = jArr;
        int i6 = i5 >> 3;
        long j5 = 255 << ((i5 & 7) << 3);
        jArr[i6] = (jArr[i6] & (~j5)) | j5;
        m();
    }

    private final void o(int i5) {
        int iMax = i5 > 0 ? Math.max(7, x0.d(i5)) : 0;
        this.f2574d = iMax;
        n(iMax);
        this.f2572b = new int[iMax];
        this.f2573c = new int[iMax];
    }

    public final void h() {
        if (this.f2574d <= 8 || Long.compare(i3.u.a(i3.u.a(this.f2575e) * 32) ^ Long.MIN_VALUE, i3.u.a(i3.u.a(this.f2574d) * 25) ^ Long.MIN_VALUE) > 0) {
            q(x0.c(this.f2574d));
        } else {
            j();
        }
    }

    public final void i() {
        this.f2575e = 0;
        long[] jArr = this.f2571a;
        if (jArr != x0.f2688a) {
            j3.k.q(jArr, -9187201950435737472L, 0, 0, 6, null);
            long[] jArr2 = this.f2571a;
            int i5 = this.f2574d;
            int i6 = i5 >> 3;
            long j5 = 255 << ((i5 & 7) << 3);
            jArr2[i6] = (jArr2[i6] & (~j5)) | j5;
        }
        m();
    }

    public final void j() {
        long j5;
        long[] jArr = this.f2571a;
        int i5 = this.f2574d;
        int[] iArr = this.f2572b;
        int[] iArr2 = this.f2573c;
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
                int iK = k(i13);
                int i14 = i13 & i5;
                int i15 = i7;
                if (((iK - i14) & i5) / 8 == ((i10 - i14) & i5) / 8) {
                    jArr[i11] = ((r8 & 127) << i12) | ((~(255 << i12)) & jArr[i11]);
                    jArr[j3.k.A(jArr)] = (jArr[i15] & j7) | Long.MIN_VALUE;
                    i10++;
                    i7 = i15;
                } else {
                    int i16 = iK >> 3;
                    long j9 = jArr[i16];
                    int i17 = (iK & 7) << 3;
                    if (((j9 >> i17) & 255) == 128) {
                        j5 = j7;
                        jArr[i16] = ((r8 & 127) << i17) | (j9 & (~(255 << i17)));
                        jArr[i11] = (jArr[i11] & (~(255 << i12))) | (128 << i12);
                        iArr[iK] = iArr[i10];
                        iArr[i10] = i15;
                        iArr2[iK] = iArr2[i10];
                        iArr2[i10] = i15;
                    } else {
                        j5 = j7;
                        jArr[i16] = ((r8 & 127) << i17) | (j9 & (~(255 << i17)));
                        int i18 = iArr[iK];
                        iArr[iK] = iArr[i10];
                        iArr[i10] = i18;
                        int i19 = iArr2[iK];
                        iArr2[iK] = iArr2[i10];
                        iArr2[i10] = i19;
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
        m();
    }

    public final void p(int i5, int i6) {
        r(i5, i6);
    }

    public final void q(int i5) {
        long[] jArr;
        b0 b0Var = this;
        long[] jArr2 = b0Var.f2571a;
        int[] iArr = b0Var.f2572b;
        int[] iArr2 = b0Var.f2573c;
        int i6 = b0Var.f2574d;
        o(i5);
        long[] jArr3 = b0Var.f2571a;
        int[] iArr3 = b0Var.f2572b;
        int[] iArr4 = b0Var.f2573c;
        int i7 = b0Var.f2574d;
        int i8 = 0;
        while (i8 < i6) {
            if (((jArr2[i8 >> 3] >> ((i8 & 7) << 3)) & 255) < 128) {
                int i9 = iArr[i8];
                int iHashCode = Integer.hashCode(i9) * (-862048943);
                int i10 = iHashCode ^ (iHashCode << 16);
                int iK = b0Var.k(i10 >>> 7);
                long j5 = i10 & 127;
                int i11 = iK >> 3;
                int i12 = (iK & 7) << 3;
                jArr = jArr2;
                long j6 = (jArr3[i11] & (~(255 << i12))) | (j5 << i12);
                jArr3[i11] = j6;
                jArr3[(((iK - 7) & i7) + (i7 & 7)) >> 3] = j6;
                iArr3[iK] = i9;
                iArr4[iK] = iArr2[i8];
            } else {
                jArr = jArr2;
            }
            i8++;
            b0Var = this;
            jArr2 = jArr;
        }
    }

    public final void r(int i5, int i6) {
        int iL = l(i5);
        if (iL < 0) {
            iL = ~iL;
        }
        this.f2572b[iL] = i5;
        this.f2573c[iL] = i6;
    }

    public /* synthetic */ b0(int i5, int i6, v3.h hVar) {
        this((i6 & 1) != 0 ? 6 : i5);
    }
}
