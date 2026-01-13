package i;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public long[] f1459a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f1460b;

    /* renamed from: c, reason: collision with root package name */
    public int[] f1461c;

    /* renamed from: d, reason: collision with root package name */
    public int f1462d;

    /* renamed from: e, reason: collision with root package name */
    public int f1463e;

    /* renamed from: f, reason: collision with root package name */
    public int f1464f;

    public a0(int i4) {
        this.f1459a = m0.f1552a;
        this.f1460b = j.a.f1763c;
        this.f1461c = n.f1553a;
        if (i4 >= 0) {
            f(m0.d(i4));
        } else {
            j.a.c("Capacity must be a positive value.");
            throw null;
        }
    }

    public final void a() {
        this.f1463e = 0;
        long[] jArr = this.f1459a;
        if (jArr != m0.f1552a) {
            e3.l.U(jArr, -9187201950435737472L);
            long[] jArr2 = this.f1459a;
            int i4 = this.f1462d;
            int i5 = i4 >> 3;
            long j4 = 255 << ((i4 & 7) << 3);
            jArr2[i5] = (jArr2[i5] & (~j4)) | j4;
        }
        e3.l.T(this.f1460b, 0, this.f1462d);
        this.f1464f = m0.a(this.f1462d) - this.f1463e;
    }

    public final int b(int i4) {
        int i5 = this.f1462d;
        int i6 = i4 & i5;
        int i7 = 0;
        while (true) {
            long[] jArr = this.f1459a;
            int i8 = i6 >> 3;
            int i9 = (i6 & 7) << 3;
            long j4 = ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63)) | (jArr[i8] >>> i9);
            long j5 = j4 & ((~j4) << 7) & (-9187201950435737472L);
            if (j5 != 0) {
                return (i6 + (Long.numberOfTrailingZeros(j5) >> 3)) & i5;
            }
            i7 += 8;
            i6 = (i6 + i7) & i5;
        }
    }

    public final int c(Object obj) {
        long j4;
        long j5;
        long j6;
        long[] jArr;
        long[] jArr2;
        int i4;
        Object[] objArr;
        int i5 = -862048943;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i6 = iHashCode ^ (iHashCode << 16);
        int i7 = i6 >>> 7;
        int i8 = i6 & 127;
        int i9 = this.f1462d;
        int i10 = i7 & i9;
        int i11 = 0;
        while (true) {
            long[] jArr3 = this.f1459a;
            int i12 = i10 >> 3;
            int i13 = (i10 & 7) << 3;
            long j7 = ((jArr3[i12 + 1] << (64 - i13)) & ((-i13) >> 63)) | (jArr3[i12] >>> i13);
            long j8 = i8;
            int i14 = i8;
            long j9 = j7 ^ (j8 * 72340172838076673L);
            long j10 = (~j9) & (j9 - 72340172838076673L) & (-9187201950435737472L);
            while (j10 != 0) {
                int iNumberOfTrailingZeros = (i10 + (Long.numberOfTrailingZeros(j10) >> 3)) & i9;
                int i15 = i5;
                if (p3.g.a(this.f1460b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
                j10 &= j10 - 1;
                i5 = i15;
            }
            int i16 = i5;
            if ((((~j7) << 6) & j7 & (-9187201950435737472L)) != 0) {
                int iB = b(i7);
                long j11 = 255;
                if (this.f1464f != 0 || ((this.f1459a[iB >> 3] >> ((iB & 7) << 3)) & 255) == 254) {
                    j4 = 255;
                    j5 = j8;
                    j6 = 128;
                } else {
                    int i17 = this.f1462d;
                    if (i17 > 8) {
                        int i18 = 8;
                        if (Long.compare((this.f1463e * 32) ^ Long.MIN_VALUE, (i17 * 25) ^ Long.MIN_VALUE) <= 0) {
                            long[] jArr4 = this.f1459a;
                            int i19 = this.f1462d;
                            Object[] objArr2 = this.f1460b;
                            int[] iArr = this.f1461c;
                            j6 = 128;
                            int i20 = (i19 + 7) >> 3;
                            int i21 = 0;
                            while (i21 < i20) {
                                long j12 = j11;
                                long j13 = jArr4[i21] & (-9187201950435737472L);
                                jArr4[i21] = (-72340172838076674L) & ((~j13) + (j13 >>> 7));
                                i21++;
                                i18 = i18;
                                j8 = j8;
                                j11 = j12;
                            }
                            j4 = j11;
                            j5 = j8;
                            int i22 = i18;
                            int iV = e3.l.V(jArr4);
                            int i23 = iV - 1;
                            long j14 = 72057594037927935L;
                            jArr4[i23] = (jArr4[i23] & 72057594037927935L) | (-72057594037927936L);
                            jArr4[iV] = jArr4[0];
                            int i24 = 0;
                            while (i24 != i19) {
                                int i25 = i24 >> 3;
                                int i26 = (i24 & 7) << 3;
                                long j15 = (jArr4[i25] >> i26) & j4;
                                if (j15 != 128 && j15 == 254) {
                                    Object obj2 = objArr2[i24];
                                    int iHashCode2 = (obj2 != null ? obj2.hashCode() : 0) * i16;
                                    int i27 = (iHashCode2 ^ (iHashCode2 << 16)) >>> 7;
                                    int iB2 = b(i27);
                                    int i28 = i27 & i19;
                                    long j16 = j14;
                                    if (((iB2 - i28) & i19) / 8 == ((i24 - i28) & i19) / i22) {
                                        jArr4[i25] = ((r8 & 127) << i26) | (jArr4[i25] & (~(j4 << i26)));
                                        jArr4[jArr4.length - 1] = (jArr4[0] & j16) | Long.MIN_VALUE;
                                        i24++;
                                        j14 = j16;
                                        i22 = i22;
                                    } else {
                                        int i29 = i22;
                                        int i30 = iB2 >> 3;
                                        long j17 = jArr4[i30];
                                        int i31 = (iB2 & 7) << 3;
                                        if (((j17 >> i31) & j4) == 128) {
                                            i4 = i19;
                                            objArr = objArr2;
                                            jArr4[i30] = ((~(j4 << i31)) & j17) | ((r8 & 127) << i31);
                                            jArr4[i25] = (jArr4[i25] & (~(j4 << i26))) | (128 << i26);
                                            objArr[iB2] = objArr[i24];
                                            objArr[i24] = null;
                                            iArr[iB2] = iArr[i24];
                                            iArr[i24] = 0;
                                        } else {
                                            i4 = i19;
                                            objArr = objArr2;
                                            jArr4[i30] = ((r8 & 127) << i31) | ((~(j4 << i31)) & j17);
                                            Object obj3 = objArr[iB2];
                                            objArr[iB2] = objArr[i24];
                                            objArr[i24] = obj3;
                                            int i32 = iArr[iB2];
                                            iArr[iB2] = iArr[i24];
                                            iArr[i24] = i32;
                                            i24--;
                                        }
                                        jArr4[jArr4.length - 1] = (jArr4[0] & j16) | Long.MIN_VALUE;
                                        i24++;
                                        i19 = i4;
                                        j14 = j16;
                                        i22 = i29;
                                        objArr2 = objArr;
                                    }
                                } else {
                                    i24++;
                                }
                            }
                            this.f1464f = m0.a(this.f1462d) - this.f1463e;
                        }
                        iB = b(i7);
                    }
                    j4 = 255;
                    j5 = j8;
                    j6 = 128;
                    int iB3 = m0.b(this.f1462d);
                    long[] jArr5 = this.f1459a;
                    Object[] objArr3 = this.f1460b;
                    int[] iArr2 = this.f1461c;
                    int i33 = this.f1462d;
                    f(iB3);
                    long[] jArr6 = this.f1459a;
                    Object[] objArr4 = this.f1460b;
                    int[] iArr3 = this.f1461c;
                    int i34 = this.f1462d;
                    int i35 = 0;
                    while (i35 < i33) {
                        if (((jArr5[i35 >> 3] >> ((i35 & 7) << 3)) & 255) < 128) {
                            Object obj4 = objArr3[i35];
                            int iHashCode3 = (obj4 != null ? obj4.hashCode() : 0) * i16;
                            int i36 = iHashCode3 ^ (iHashCode3 << 16);
                            int iB4 = b(i36 >>> 7);
                            jArr = jArr6;
                            jArr2 = jArr5;
                            long j18 = i36 & 127;
                            int i37 = iB4 >> 3;
                            int i38 = (iB4 & 7) << 3;
                            long j19 = (jArr[i37] & (~(255 << i38))) | (j18 << i38);
                            jArr[i37] = j19;
                            jArr[(((iB4 - 7) & i34) + (i34 & 7)) >> 3] = j19;
                            objArr4[iB4] = obj4;
                            iArr3[iB4] = iArr2[i35];
                        } else {
                            jArr = jArr6;
                            jArr2 = jArr5;
                        }
                        i35++;
                        jArr5 = jArr2;
                        jArr6 = jArr;
                    }
                    iB = b(i7);
                }
                this.f1463e++;
                int i39 = this.f1464f;
                long[] jArr7 = this.f1459a;
                int i40 = iB >> 3;
                long j20 = jArr7[i40];
                int i41 = (iB & 7) << 3;
                this.f1464f = i39 - (((j20 >> i41) & j4) == j6 ? 1 : 0);
                int i42 = this.f1462d;
                long j21 = (j20 & (~(j4 << i41))) | (j5 << i41);
                jArr7[i40] = j21;
                jArr7[(((iB - 7) & i42) + (i42 & 7)) >> 3] = j21;
                return ~iB;
            }
            i11 += 8;
            i10 = (i10 + i11) & i9;
            i8 = i14;
            i5 = i16;
        }
    }

    public final int d(Object obj) {
        int i4 = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 & 127;
        int i7 = this.f1462d;
        int i8 = i5 >>> 7;
        while (true) {
            int i9 = i8 & i7;
            long[] jArr = this.f1459a;
            int i10 = i9 >> 3;
            int i11 = (i9 & 7) << 3;
            long j4 = ((jArr[i10 + 1] << (64 - i11)) & ((-i11) >> 63)) | (jArr[i10] >>> i11);
            long j5 = (i6 * 72340172838076673L) ^ j4;
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i9) & i7;
                if (p3.g.a(this.f1460b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i4 += 8;
            i8 = i9 + i4;
        }
    }

    public final int e(Object obj) {
        int iD = d(obj);
        if (iD >= 0) {
            return this.f1461c[iD];
        }
        j.a.e("There is no key " + obj + " in the map");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = 1
            if (r1 != r0) goto L8
            return r2
        L8:
            boolean r3 = r1 instanceof i.a0
            r4 = 0
            if (r3 != 0) goto Le
            return r4
        Le:
            i.a0 r1 = (i.a0) r1
            int r3 = r1.f1463e
            int r5 = r0.f1463e
            if (r3 == r5) goto L17
            return r4
        L17:
            java.lang.Object[] r3 = r0.f1460b
            int[] r5 = r0.f1461c
            long[] r6 = r0.f1459a
            int r7 = r6.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto L74
            r8 = r4
        L23:
            r9 = r6[r8]
            long r11 = ~r9
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L6b
            int r11 = r8 - r7
            int r11 = ~r11
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = r4
        L3d:
            if (r13 >= r11) goto L66
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L5e
            int r14 = r8 << 3
            int r14 = r14 + r13
            r15 = r3[r14]
            r14 = r5[r14]
            int r15 = r1.d(r15)
            if (r15 < 0) goto L5d
            r16 = r2
            int[] r2 = r1.f1461c
            r2 = r2[r15]
            if (r14 == r2) goto L60
        L5d:
            return r4
        L5e:
            r16 = r2
        L60:
            long r9 = r9 >> r12
            int r13 = r13 + 1
            r2 = r16
            goto L3d
        L66:
            r16 = r2
            if (r11 != r12) goto L76
            goto L6d
        L6b:
            r16 = r2
        L6d:
            if (r8 == r7) goto L76
            int r8 = r8 + 1
            r2 = r16
            goto L23
        L74:
            r16 = r2
        L76:
            return r16
        */
        throw new UnsupportedOperationException("Method not decompiled: i.a0.equals(java.lang.Object):boolean");
    }

    public final void f(int i4) {
        long[] jArr;
        int iMax = i4 > 0 ? Math.max(7, m0.c(i4)) : 0;
        this.f1462d = iMax;
        if (iMax == 0) {
            jArr = m0.f1552a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            e3.l.U(jArr, -9187201950435737472L);
        }
        this.f1459a = jArr;
        int i5 = iMax >> 3;
        long j4 = 255 << ((iMax & 7) << 3);
        jArr[i5] = (jArr[i5] & (~j4)) | j4;
        this.f1464f = m0.a(this.f1462d) - this.f1463e;
        this.f1460b = new Object[iMax];
        this.f1461c = new int[iMax];
    }

    public final void g(int i4) {
        this.f1463e--;
        long[] jArr = this.f1459a;
        int i5 = this.f1462d;
        int i6 = i4 >> 3;
        int i7 = (i4 & 7) << 3;
        long j4 = (jArr[i6] & (~(255 << i7))) | (254 << i7);
        jArr[i6] = j4;
        jArr[(((i4 - 7) & i5) + (i5 & 7)) >> 3] = j4;
        this.f1460b[i4] = null;
    }

    public final void h(int i4, Object obj) {
        int iC = c(obj);
        if (iC < 0) {
            iC = ~iC;
        }
        this.f1460b[iC] = obj;
        this.f1461c[iC] = i4;
    }

    public final int hashCode() {
        Object[] objArr = this.f1460b;
        int[] iArr = this.f1461c;
        long[] jArr = this.f1459a;
        int length = jArr.length - 2;
        if (length < 0) {
            return 0;
        }
        int i4 = 0;
        int iHashCode = 0;
        while (true) {
            long j4 = jArr[i4];
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i5 = 8 - ((~(i4 - length)) >>> 31);
                for (int i6 = 0; i6 < i5; i6++) {
                    if ((255 & j4) < 128) {
                        int i7 = (i4 << 3) + i6;
                        Object obj = objArr[i7];
                        iHashCode += Integer.hashCode(iArr[i7]) ^ (obj != null ? obj.hashCode() : 0);
                    }
                    j4 >>= 8;
                }
                if (i5 != 8) {
                    return iHashCode;
                }
            }
            if (i4 == length) {
                return iHashCode;
            }
            i4++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006a A[PHI: r8
      0x006a: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002c, B:22:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            r18 = this;
            r0 = r18
            int r1 = r0.f1463e
            if (r1 != 0) goto L9
            java.lang.String r1 = "{}"
            return r1
        L9:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "{"
            r1.<init>(r2)
            java.lang.Object[] r2 = r0.f1460b
            int[] r3 = r0.f1461c
            long[] r4 = r0.f1459a
            int r5 = r4.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L6f
            r6 = 0
            r7 = r6
            r8 = r7
        L1e:
            r9 = r4[r7]
            long r11 = ~r9
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L6a
            int r11 = r7 - r5
            int r11 = ~r11
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = r6
        L38:
            if (r13 >= r11) goto L68
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L64
            int r14 = r7 << 3
            int r14 = r14 + r13
            r15 = r2[r14]
            r14 = r3[r14]
            if (r15 != r0) goto L4e
            java.lang.String r15 = "(this)"
        L4e:
            r1.append(r15)
            java.lang.String r15 = "="
            r1.append(r15)
            r1.append(r14)
            int r8 = r8 + 1
            int r14 = r0.f1463e
            if (r8 >= r14) goto L64
            java.lang.String r14 = ", "
            r1.append(r14)
        L64:
            long r9 = r9 >> r12
            int r13 = r13 + 1
            goto L38
        L68:
            if (r11 != r12) goto L6f
        L6a:
            if (r7 == r5) goto L6f
            int r7 = r7 + 1
            goto L1e
        L6f:
            r2 = 125(0x7d, float:1.75E-43)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "toString(...)"
            p3.g.d(r1, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: i.a0.toString():java.lang.String");
    }

    public /* synthetic */ a0() {
        this(6);
    }
}
