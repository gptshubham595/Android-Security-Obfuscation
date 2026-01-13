package i;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class e0 extends o {

    /* renamed from: e, reason: collision with root package name */
    private int f2542e;

    public e0(int i5) {
        super(null);
        if (!(i5 >= 0)) {
            j.d.a("Capacity must be a positive value.");
        }
        o(x0.e(i5));
    }

    private final int k(int i5) {
        int iHashCode = Integer.hashCode(i5) * (-862048943);
        int i6 = iHashCode ^ (iHashCode << 16);
        int i7 = i6 >>> 7;
        int i8 = i6 & 127;
        int i9 = this.f2604c;
        int i10 = i7 & i9;
        int i11 = 0;
        while (true) {
            long[] jArr = this.f2602a;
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
                if (this.f2603b[iNumberOfTrailingZeros] == i5) {
                    return iNumberOfTrailingZeros;
                }
                j8 &= j8 - 1;
                i14 = i16;
            }
            int i17 = i14;
            if ((((~j5) << 6) & j5 & (-9187201950435737472L)) != 0) {
                int iL = l(i7);
                if (this.f2542e == 0 && ((this.f2602a[iL >> 3] >> ((iL & 7) << 3)) & 255) != 254) {
                    h();
                    iL = l(i7);
                }
                this.f2605d++;
                int i18 = this.f2542e;
                long[] jArr2 = this.f2602a;
                int i19 = iL >> 3;
                long j9 = jArr2[i19];
                int i20 = (iL & 7) << 3;
                this.f2542e = i18 - (((j9 >> i20) & 255) == 128 ? i17 : 0);
                int i21 = this.f2604c;
                long j10 = ((~(255 << i20)) & j9) | (j6 << i20);
                jArr2[i19] = j10;
                jArr2[(((iL - 7) & i21) + (i21 & 7)) >> 3] = j10;
                return iL;
            }
            i11 = i15 + 8;
            i10 = (i10 + i11) & i9;
        }
    }

    private final int l(int i5) {
        int i6 = this.f2604c;
        int i7 = i5 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr = this.f2602a;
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

    private final void m() {
        this.f2542e = x0.a(b()) - this.f2605d;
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
        this.f2602a = jArr;
        int i6 = i5 >> 3;
        long j5 = 255 << ((i5 & 7) << 3);
        jArr[i6] = (jArr[i6] & (~j5)) | j5;
        m();
    }

    private final void o(int i5) {
        int iMax = i5 > 0 ? Math.max(7, x0.d(i5)) : 0;
        this.f2604c = iMax;
        n(iMax);
        this.f2603b = new int[iMax];
    }

    private final void t(int i5) {
        this.f2605d--;
        long[] jArr = this.f2602a;
        int i6 = this.f2604c;
        int i7 = i5 >> 3;
        int i8 = (i5 & 7) << 3;
        long j5 = (jArr[i7] & (~(255 << i8))) | (254 << i8);
        jArr[i7] = j5;
        jArr[(((i5 - 7) & i6) + (i6 & 7)) >> 3] = j5;
    }

    public final boolean g(int i5) {
        int i6 = this.f2605d;
        this.f2603b[k(i5)] = i5;
        return this.f2605d != i6;
    }

    public final void h() {
        if (this.f2604c <= 8 || Long.compare(i3.u.a(i3.u.a(this.f2605d) * 32) ^ Long.MIN_VALUE, i3.u.a(i3.u.a(this.f2604c) * 25) ^ Long.MIN_VALUE) > 0) {
            u(x0.c(this.f2604c));
        } else {
            j();
        }
    }

    public final void i() {
        this.f2605d = 0;
        long[] jArr = this.f2602a;
        if (jArr != x0.f2688a) {
            j3.k.q(jArr, -9187201950435737472L, 0, 0, 6, null);
            long[] jArr2 = this.f2602a;
            int i5 = this.f2604c;
            int i6 = i5 >> 3;
            long j5 = 255 << ((i5 & 7) << 3);
            jArr2[i6] = (jArr2[i6] & (~j5)) | j5;
        }
        m();
    }

    public final void j() {
        long j5;
        long[] jArr = this.f2602a;
        int i5 = this.f2604c;
        int[] iArr = this.f2603b;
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
                int iL = l(i13);
                int i14 = i13 & i5;
                int i15 = i7;
                if (((iL - i14) & i5) / 8 == ((i10 - i14) & i5) / 8) {
                    jArr[i11] = ((r7 & 127) << i12) | ((~(255 << i12)) & jArr[i11]);
                    jArr[j3.k.A(jArr)] = (jArr[i15] & j7) | Long.MIN_VALUE;
                    i10++;
                    i7 = i15;
                } else {
                    int i16 = iL >> 3;
                    long j9 = jArr[i16];
                    int i17 = (iL & 7) << 3;
                    if (((j9 >> i17) & 255) == 128) {
                        j5 = j7;
                        jArr[i16] = ((r7 & 127) << i17) | (j9 & (~(255 << i17)));
                        jArr[i11] = (jArr[i11] & (~(255 << i12))) | (128 << i12);
                        iArr[iL] = iArr[i10];
                        iArr[i10] = i15;
                    } else {
                        j5 = j7;
                        jArr[i16] = ((r7 & 127) << i17) | (j9 & (~(255 << i17)));
                        int i18 = iArr[iL];
                        iArr[iL] = iArr[i10];
                        iArr[i10] = i18;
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

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0061, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0063, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p(int r14) {
        /*
            r13 = this;
            int r0 = java.lang.Integer.hashCode(r14)
            r1 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r0 = r0 * r1
            int r1 = r0 << 16
            r0 = r0 ^ r1
            r1 = r0 & 127(0x7f, float:1.78E-43)
            int r2 = r13.f2604c
            int r0 = r0 >>> 7
            r0 = r0 & r2
            r3 = 0
        L13:
            long[] r4 = r13.f2602a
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
            int[] r11 = r13.f2603b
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
            if (r4 == 0) goto L6a
            r10 = -1
        L64:
            if (r10 < 0) goto L69
            r13.t(r10)
        L69:
            return
        L6a:
            int r3 = r3 + 8
            int r0 = r0 + r3
            r0 = r0 & r2
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: i.e0.p(int):void");
    }

    public final void q(o oVar) {
        v3.n.e(oVar, "elements");
        int[] iArr = oVar.f2603b;
        long[] jArr = oVar.f2602a;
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
                        p(iArr[(i5 << 3) + i7]);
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

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0067, code lost:
    
        if (((r6 & ((~r6) << 6)) & (-9187201950435737472L)) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0069, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean r(int r19) {
        /*
            r18 = this;
            r0 = r18
            int r1 = java.lang.Integer.hashCode(r19)
            r2 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r1 = r1 * r2
            int r2 = r1 << 16
            r1 = r1 ^ r2
            r2 = r1 & 127(0x7f, float:1.78E-43)
            int r3 = r0.f2604c
            int r1 = r1 >>> 7
            r1 = r1 & r3
            r4 = 0
            r5 = r4
        L16:
            long[] r6 = r0.f2602a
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
            if (r10 == 0) goto L60
            int r10 = java.lang.Long.numberOfTrailingZeros(r8)
            int r10 = r10 >> 3
            int r10 = r10 + r1
            r10 = r10 & r3
            int[] r14 = r0.f2603b
            r14 = r14[r10]
            r15 = r19
            if (r14 != r15) goto L59
            goto L6a
        L59:
            r16 = 1
            long r16 = r8 - r16
            long r8 = r8 & r16
            goto L42
        L60:
            long r8 = ~r6
            r10 = 6
            long r8 = r8 << r10
            long r6 = r6 & r8
            long r6 = r6 & r12
            int r6 = (r6 > r14 ? 1 : (r6 == r14 ? 0 : -1))
            if (r6 == 0) goto L73
            r10 = -1
        L6a:
            if (r10 < 0) goto L6d
            r4 = r11
        L6d:
            if (r4 == 0) goto L72
            r0.t(r10)
        L72:
            return r4
        L73:
            int r5 = r5 + 8
            int r1 = r1 + r5
            r1 = r1 & r3
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: i.e0.r(int):boolean");
    }

    public final boolean s(o oVar) {
        v3.n.e(oVar, "elements");
        int i5 = this.f2605d;
        q(oVar);
        return i5 != this.f2605d;
    }

    public final void u(int i5) {
        long[] jArr = this.f2602a;
        int[] iArr = this.f2603b;
        int i6 = this.f2604c;
        o(i5);
        long[] jArr2 = this.f2602a;
        int[] iArr2 = this.f2603b;
        int i7 = this.f2604c;
        for (int i8 = 0; i8 < i6; i8++) {
            if (((jArr[i8 >> 3] >> ((i8 & 7) << 3)) & 255) < 128) {
                int i9 = iArr[i8];
                int iHashCode = Integer.hashCode(i9) * (-862048943);
                int i10 = iHashCode ^ (iHashCode << 16);
                int iL = l(i10 >>> 7);
                long j5 = i10 & 127;
                int i11 = iL >> 3;
                int i12 = (iL & 7) << 3;
                long j6 = (jArr2[i11] & (~(255 << i12))) | (j5 << i12);
                jArr2[i11] = j6;
                jArr2[(((iL - 7) & i7) + (i7 & 7)) >> 3] = j6;
                iArr2[iL] = i9;
            }
        }
    }

    public /* synthetic */ e0(int i5, int i6, v3.h hVar) {
        this((i6 & 1) != 0 ? 6 : i5);
    }
}
