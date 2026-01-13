package i;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class h0 extends t {

    /* renamed from: e, reason: collision with root package name */
    private int f2570e;

    public h0(int i5) {
        super(null);
        if (!(i5 >= 0)) {
            j.d.a("Capacity must be a positive value.");
        }
        k(x0.e(i5));
    }

    private final int g(long j5) {
        int iHashCode = Long.hashCode(j5) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 >>> 7;
        int i7 = i5 & 127;
        int i8 = this.f2655c;
        int i9 = i6 & i8;
        int i10 = 0;
        while (true) {
            long[] jArr = this.f2653a;
            int i11 = i9 >> 3;
            int i12 = (i9 & 7) << 3;
            long j6 = ((jArr[i11 + 1] << (64 - i12)) & ((-i12) >> 63)) | (jArr[i11] >>> i12);
            long j7 = i7;
            int i13 = i10;
            long j8 = j6 ^ (j7 * 72340172838076673L);
            for (long j9 = (~j8) & (j8 - 72340172838076673L) & (-9187201950435737472L); j9 != 0; j9 &= j9 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j9) >> 3) + i9) & i8;
                if (this.f2654b[iNumberOfTrailingZeros] == j5) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j6) << 6) & j6 & (-9187201950435737472L)) != 0) {
                int iH = h(i6);
                if (this.f2570e == 0 && ((this.f2653a[iH >> 3] >> ((iH & 7) << 3)) & 255) != 254) {
                    e();
                    iH = h(i6);
                }
                this.f2656d++;
                int i14 = this.f2570e;
                long[] jArr2 = this.f2653a;
                int i15 = iH >> 3;
                long j10 = jArr2[i15];
                int i16 = (iH & 7) << 3;
                this.f2570e = i14 - (((j10 >> i16) & 255) == 128 ? 1 : 0);
                int i17 = this.f2655c;
                long j11 = ((~(255 << i16)) & j10) | (j7 << i16);
                jArr2[i15] = j11;
                jArr2[(((iH - 7) & i17) + (i17 & 7)) >> 3] = j11;
                return iH;
            }
            i10 = i13 + 8;
            i9 = (i9 + i10) & i8;
        }
    }

    private final int h(int i5) {
        int i6 = this.f2655c;
        int i7 = i5 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr = this.f2653a;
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

    private final void i() {
        this.f2570e = x0.a(b()) - this.f2656d;
    }

    private final void j(int i5) {
        long[] jArr;
        if (i5 == 0) {
            jArr = x0.f2688a;
        } else {
            long[] jArr2 = new long[((i5 + 15) & (-8)) >> 3];
            j3.k.q(jArr2, -9187201950435737472L, 0, 0, 6, null);
            jArr = jArr2;
        }
        this.f2653a = jArr;
        int i6 = i5 >> 3;
        long j5 = 255 << ((i5 & 7) << 3);
        jArr[i6] = (jArr[i6] & (~j5)) | j5;
        i();
    }

    private final void k(int i5) {
        int iMax = i5 > 0 ? Math.max(7, x0.d(i5)) : 0;
        this.f2655c = iMax;
        j(iMax);
        this.f2654b = new long[iMax];
    }

    private final void n(int i5) {
        this.f2656d--;
        long[] jArr = this.f2653a;
        int i6 = this.f2655c;
        int i7 = i5 >> 3;
        int i8 = (i5 & 7) << 3;
        long j5 = (jArr[i7] & (~(255 << i8))) | (254 << i8);
        jArr[i7] = j5;
        jArr[(((i5 - 7) & i6) + (i6 & 7)) >> 3] = j5;
    }

    public final void e() {
        if (this.f2655c <= 8 || Long.compare(i3.u.a(i3.u.a(this.f2656d) * 32) ^ Long.MIN_VALUE, i3.u.a(i3.u.a(this.f2655c) * 25) ^ Long.MIN_VALUE) > 0) {
            o(x0.c(this.f2655c));
        } else {
            f();
        }
    }

    public final void f() {
        long j5;
        long[] jArr = this.f2653a;
        int i5 = this.f2655c;
        long[] jArr2 = this.f2654b;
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
                int iH = h(i12);
                int i13 = i12 & i5;
                boolean z5 = z4;
                if (((iH - i13) & i5) / 8 == ((i9 - i13) & i5) / 8) {
                    jArr[i10] = ((r7 & 127) << i11) | ((~(255 << i11)) & jArr[i10]);
                    jArr[j3.k.A(jArr)] = (jArr[z5 ? 1 : 0] & j7) | Long.MIN_VALUE;
                    i9++;
                    z4 = z5 ? 1 : 0;
                } else {
                    int i14 = iH >> 3;
                    long j9 = jArr[i14];
                    int i15 = (iH & 7) << 3;
                    if (((j9 >> i15) & 255) == 128) {
                        j5 = j7;
                        jArr[i14] = ((r7 & 127) << i15) | (j9 & (~(255 << i15)));
                        jArr[i10] = (jArr[i10] & (~(255 << i11))) | (128 << i11);
                        jArr2[iH] = jArr2[i9];
                        jArr2[i9] = 0;
                    } else {
                        j5 = j7;
                        jArr[i14] = ((r7 & 127) << i15) | (j9 & (~(255 << i15)));
                        long j10 = jArr2[iH];
                        jArr2[iH] = jArr2[i9];
                        jArr2[i9] = j10;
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
        i();
    }

    public final void l(long j5) {
        this.f2654b[g(j5)] = j5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0066, code lost:
    
        if (((r6 & ((~r6) << 6)) & (-9187201950435737472L)) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0068, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m(long r18) {
        /*
            r17 = this;
            r0 = r17
            int r1 = java.lang.Long.hashCode(r18)
            r2 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r1 = r1 * r2
            int r2 = r1 << 16
            r1 = r1 ^ r2
            r2 = r1 & 127(0x7f, float:1.78E-43)
            int r3 = r0.f2655c
            int r1 = r1 >>> 7
            r1 = r1 & r3
            r4 = 0
            r5 = r4
        L16:
            long[] r6 = r0.f2653a
            int r7 = r1 >> 3
            r8 = r1 & 7
            int r8 = r8 << 3
            r9 = r6[r7]
            long r9 = r9 >>> r8
            r11 = 1
            int r7 = r7 + r11
            r12 = r6[r7]
            int r6 = 64 - r8
            long r6 = r12 << r6
            long r12 = (long) r8
            long r12 = -r12
            r8 = 63
            long r12 = r12 >> r8
            long r6 = r6 & r12
            long r6 = r6 | r9
            long r8 = (long) r2
            r12 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r8 = r8 * r12
            long r8 = r8 ^ r6
            long r12 = r8 - r12
            long r8 = ~r8
            long r8 = r8 & r12
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r12
        L42:
            r14 = 0
            int r10 = (r8 > r14 ? 1 : (r8 == r14 ? 0 : -1))
            if (r10 == 0) goto L5f
            int r10 = java.lang.Long.numberOfTrailingZeros(r8)
            int r10 = r10 >> 3
            int r10 = r10 + r1
            r10 = r10 & r3
            long[] r14 = r0.f2654b
            r15 = r14[r10]
            int r14 = (r15 > r18 ? 1 : (r15 == r18 ? 0 : -1))
            if (r14 != 0) goto L59
            goto L69
        L59:
            r14 = 1
            long r14 = r8 - r14
            long r8 = r8 & r14
            goto L42
        L5f:
            long r8 = ~r6
            r10 = 6
            long r8 = r8 << r10
            long r6 = r6 & r8
            long r6 = r6 & r12
            int r6 = (r6 > r14 ? 1 : (r6 == r14 ? 0 : -1))
            if (r6 == 0) goto L72
            r10 = -1
        L69:
            if (r10 < 0) goto L6c
            r4 = r11
        L6c:
            if (r4 == 0) goto L71
            r0.n(r10)
        L71:
            return r4
        L72:
            int r5 = r5 + 8
            int r1 = r1 + r5
            r1 = r1 & r3
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: i.h0.m(long):boolean");
    }

    public final void o(int i5) {
        long[] jArr = this.f2653a;
        long[] jArr2 = this.f2654b;
        int i6 = this.f2655c;
        k(i5);
        long[] jArr3 = this.f2653a;
        long[] jArr4 = this.f2654b;
        int i7 = this.f2655c;
        for (int i8 = 0; i8 < i6; i8++) {
            if (((jArr[i8 >> 3] >> ((i8 & 7) << 3)) & 255) < 128) {
                long j5 = jArr2[i8];
                int iHashCode = Long.hashCode(j5) * (-862048943);
                int i9 = iHashCode ^ (iHashCode << 16);
                int iH = h(i9 >>> 7);
                long j6 = i9 & 127;
                int i10 = iH >> 3;
                int i11 = (iH & 7) << 3;
                long j7 = (jArr3[i10] & (~(255 << i11))) | (j6 << i11);
                jArr3[i10] = j7;
                jArr3[(((iH - 7) & i7) + (i7 & 7)) >> 3] = j7;
                jArr4[iH] = j5;
            }
        }
    }
}
