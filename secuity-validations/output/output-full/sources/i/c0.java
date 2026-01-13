package i;

import java.util.Arrays;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public long[] f1473a = m0.f1552a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f1474b = j.a.f1763c;

    /* renamed from: c, reason: collision with root package name */
    public long[] f1475c = q.f1567b;

    /* renamed from: d, reason: collision with root package name */
    public int f1476d = Integer.MAX_VALUE;

    /* renamed from: e, reason: collision with root package name */
    public int f1477e = Integer.MAX_VALUE;

    /* renamed from: f, reason: collision with root package name */
    public int f1478f;

    /* renamed from: g, reason: collision with root package name */
    public int f1479g;

    /* renamed from: h, reason: collision with root package name */
    public int f1480h;

    public c0(int i4) {
        if (i4 >= 0) {
            f(m0.d(i4));
        } else {
            j.a.c("Capacity must be a positive value.");
            throw null;
        }
    }

    public final boolean a(Object obj) {
        int i4 = this.f1479g;
        int iD = d(obj);
        this.f1474b[iD] = obj;
        long[] jArr = this.f1475c;
        int i5 = this.f1476d;
        jArr[iD] = (i5 & 2147483647L) | 4611686016279904256L;
        if (i5 != Integer.MAX_VALUE) {
            jArr[i5] = ((iD & 2147483647L) << 31) | (jArr[i5] & (-4611686016279904257L));
        }
        this.f1476d = iD;
        if (this.f1477e == Integer.MAX_VALUE) {
            this.f1477e = iD;
        }
        return this.f1479g != i4;
    }

    public final void b() {
        this.f1479g = 0;
        long[] jArr = this.f1473a;
        if (jArr != m0.f1552a) {
            e3.l.U(jArr, -9187201950435737472L);
            long[] jArr2 = this.f1473a;
            int i4 = this.f1478f;
            int i5 = i4 >> 3;
            long j4 = 255 << ((i4 & 7) << 3);
            jArr2[i5] = (jArr2[i5] & (~j4)) | j4;
        }
        e3.l.T(this.f1474b, 0, this.f1478f);
        e3.l.U(this.f1475c, 4611686018427387903L);
        this.f1476d = Integer.MAX_VALUE;
        this.f1477e = Integer.MAX_VALUE;
        this.f1480h = m0.a(this.f1478f) - this.f1479g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x006e, code lost:
    
        if (((r7 & ((~r7) << 6)) & (-9187201950435737472L)) == 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0070, code lost:
    
        r11 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean c(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = 0
            if (r1 == 0) goto Lc
            int r3 = r1.hashCode()
            goto Ld
        Lc:
            r3 = r2
        Ld:
            r4 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r3 = r3 * r4
            int r4 = r3 << 16
            r3 = r3 ^ r4
            r4 = r3 & 127(0x7f, float:1.78E-43)
            int r5 = r0.f1478f
            int r3 = r3 >>> 7
            r3 = r3 & r5
            r6 = r2
        L1c:
            long[] r7 = r0.f1473a
            int r8 = r3 >> 3
            r9 = r3 & 7
            int r9 = r9 << 3
            r10 = r7[r8]
            long r10 = r10 >>> r9
            r12 = 1
            int r8 = r8 + r12
            r13 = r7[r8]
            int r7 = 64 - r9
            long r7 = r13 << r7
            long r13 = (long) r9
            long r13 = -r13
            r9 = 63
            long r13 = r13 >> r9
            long r7 = r7 & r13
            long r7 = r7 | r10
            long r9 = (long) r4
            r13 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r9 = r9 * r13
            long r9 = r9 ^ r7
            long r13 = r9 - r13
            long r9 = ~r9
            long r9 = r9 & r13
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r13
        L48:
            r15 = 0
            int r11 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r11 == 0) goto L67
            int r11 = java.lang.Long.numberOfTrailingZeros(r9)
            int r11 = r11 >> 3
            int r11 = r11 + r3
            r11 = r11 & r5
            java.lang.Object[] r15 = r0.f1474b
            r15 = r15[r11]
            boolean r15 = p3.g.a(r15, r1)
            if (r15 == 0) goto L61
            goto L71
        L61:
            r15 = 1
            long r15 = r9 - r15
            long r9 = r9 & r15
            goto L48
        L67:
            long r9 = ~r7
            r11 = 6
            long r9 = r9 << r11
            long r7 = r7 & r9
            long r7 = r7 & r13
            int r7 = (r7 > r15 ? 1 : (r7 == r15 ? 0 : -1))
            if (r7 == 0) goto L75
            r11 = -1
        L71:
            if (r11 < 0) goto L74
            return r12
        L74:
            return r2
        L75:
            int r6 = r6 + 8
            int r3 = r3 + r6
            r3 = r3 & r5
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: i.c0.c(java.lang.Object):boolean");
    }

    public final int d(Object obj) {
        int i4;
        long j4;
        long j5;
        long j6;
        char c4;
        long[] jArr;
        long[] jArr2;
        long j7;
        int i5 = -862048943;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i6 = iHashCode ^ (iHashCode << 16);
        int i7 = i6 >>> 7;
        int i8 = i6 & 127;
        int i9 = this.f1478f;
        int i10 = i7 & i9;
        int i11 = 0;
        while (true) {
            long[] jArr3 = this.f1473a;
            int i12 = i10 >> 3;
            int i13 = (i10 & 7) << 3;
            long j8 = ((jArr3[i12 + 1] << (64 - i13)) & ((-i13) >> 63)) | (jArr3[i12] >>> i13);
            long j9 = i8;
            long j10 = j8 ^ (j9 * 72340172838076673L);
            long j11 = (j10 - 72340172838076673L) & (~j10) & (-9187201950435737472L);
            while (j11 != 0) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j11) >> 3) + i10) & i9;
                int i14 = i5;
                if (p3.g.a(this.f1474b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
                j11 &= j11 - 1;
                i5 = i14;
            }
            int i15 = i5;
            if ((j8 & ((~j8) << 6) & (-9187201950435737472L)) != 0) {
                int iE = e(i7);
                long j12 = 255;
                if (this.f1480h != 0 || ((this.f1473a[iE >> 3] >> ((iE & 7) << 3)) & 255) == 254) {
                    i4 = 0;
                    j4 = j9;
                    j5 = 255;
                    j6 = 128;
                } else {
                    int i16 = this.f1478f;
                    if (i16 > 8) {
                        c4 = 31;
                        j6 = 128;
                        if (Long.compare((this.f1479g * 32) ^ Long.MIN_VALUE, (i16 * 25) ^ Long.MIN_VALUE) <= 0) {
                            long[] jArr4 = this.f1473a;
                            if (jArr4 == null) {
                                i4 = 0;
                                j4 = j9;
                                j5 = 255;
                            } else {
                                int i17 = this.f1478f;
                                Object[] objArr = this.f1474b;
                                long[] jArr5 = this.f1475c;
                                long[] jArr6 = new long[i17];
                                Arrays.fill(jArr6, 0, i17, 9223372034707292159L);
                                i4 = 0;
                                int i18 = (i17 + 7) >> 3;
                                int i19 = 0;
                                while (i19 < i18) {
                                    long j13 = j12;
                                    long j14 = jArr4[i19] & (-9187201950435737472L);
                                    int i20 = i19;
                                    jArr4[i20] = ((~j14) + (j14 >>> 7)) & (-72340172838076674L);
                                    i19 = i20 + 1;
                                    j12 = j13;
                                }
                                j5 = j12;
                                int length = jArr4.length;
                                int i21 = length - 1;
                                int i22 = length - 2;
                                jArr4[i22] = (jArr4[i22] & 72057594037927935L) | (-72057594037927936L);
                                jArr4[i21] = jArr4[0];
                                int i23 = 0;
                                while (i23 != i17) {
                                    int i24 = i23 >> 3;
                                    int i25 = (i23 & 7) << 3;
                                    long j15 = (jArr4[i24] >> i25) & j5;
                                    if (j15 != 128 && j15 == 254) {
                                        Object obj2 = objArr[i23];
                                        int iHashCode2 = (obj2 != null ? obj2.hashCode() : 0) * i15;
                                        int i26 = (iHashCode2 ^ (iHashCode2 << 16)) >>> 7;
                                        int iE2 = e(i26);
                                        int i27 = i26 & i17;
                                        if (((iE2 - i27) & i17) / 8 == ((i23 - i27) & i17) / 8) {
                                            int i28 = i17;
                                            Object[] objArr2 = objArr;
                                            jArr4[i24] = (jArr4[i24] & (~(j5 << i25))) | ((r17 & 127) << i25);
                                            if (jArr6[i23] == 9223372034707292159L) {
                                                long j16 = i23;
                                                jArr6[i23] = j16 | (j16 << 32);
                                            }
                                            jArr4[jArr4.length - 1] = jArr4[0];
                                            i23++;
                                            i17 = i28;
                                            objArr = objArr2;
                                        } else {
                                            int i29 = i17;
                                            Object[] objArr3 = objArr;
                                            int i30 = iE2 >> 3;
                                            long j17 = jArr4[i30];
                                            int i31 = (iE2 & 7) << 3;
                                            if (((j17 >> i31) & j5) == 128) {
                                                jArr4[i30] = (j17 & (~(j5 << i31))) | ((r17 & 127) << i31);
                                                jArr4[i24] = (jArr4[i24] & (~(j5 << i25))) | (128 << i25);
                                                objArr3[iE2] = objArr3[i23];
                                                objArr3[i23] = null;
                                                jArr5[iE2] = jArr5[i23];
                                                jArr5[i23] = 4611686018427387903L;
                                                int i32 = (int) ((jArr6[i23] >> 32) & 4294967295L);
                                                int i33 = Integer.MAX_VALUE;
                                                if (i32 != Integer.MAX_VALUE) {
                                                    j7 = j9;
                                                    jArr6[i32] = iE2 | (jArr6[i32] & (-4294967296L));
                                                    jArr6[i23] = (jArr6[i23] & 4294967295L) | (-4294967296L);
                                                    i33 = Integer.MAX_VALUE;
                                                } else {
                                                    j7 = j9;
                                                    jArr6[i23] = (Integer.MAX_VALUE << 32) | iE2;
                                                }
                                                jArr6[iE2] = (i23 << 32) | i33;
                                            } else {
                                                j7 = j9;
                                                jArr4[i30] = ((r17 & 127) << i31) | (j17 & (~(j5 << i31)));
                                                Object obj3 = objArr3[iE2];
                                                objArr3[iE2] = objArr3[i23];
                                                objArr3[i23] = obj3;
                                                long j18 = jArr5[iE2];
                                                jArr5[iE2] = jArr5[i23];
                                                jArr5[i23] = j18;
                                                int i34 = (int) ((jArr6[i23] >> 32) & 4294967295L);
                                                if (i34 != Integer.MAX_VALUE) {
                                                    long j19 = iE2;
                                                    jArr6[i34] = (jArr6[i34] & (-4294967296L)) | j19;
                                                    jArr6[i23] = (jArr6[i23] & 4294967295L) | (j19 << 32);
                                                } else {
                                                    long j20 = iE2;
                                                    jArr6[i23] = j20 | (j20 << 32);
                                                    i34 = i23;
                                                }
                                                jArr6[iE2] = (i34 << 32) | i23;
                                                i23--;
                                            }
                                            jArr4[jArr4.length - 1] = jArr4[0];
                                            i23++;
                                            i17 = i29;
                                            objArr = objArr3;
                                            j9 = j7;
                                        }
                                    } else {
                                        i23++;
                                    }
                                }
                                j4 = j9;
                                this.f1480h = m0.a(this.f1478f) - this.f1479g;
                                long[] jArr7 = this.f1475c;
                                int length2 = jArr7.length;
                                for (int i35 = 0; i35 < length2; i35++) {
                                    long j21 = jArr7[i35];
                                    jArr7[i35] = (((j21 & (-4611686018427387904L)) | (((int) ((j21 >> 31) & 2147483647L)) == Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) (jArr6[r4] & 4294967295L))) << 31) | (((int) (j21 & 2147483647L)) == Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) (jArr6[r6] & 4294967295L));
                                }
                                int i36 = this.f1476d;
                                if (i36 != Integer.MAX_VALUE) {
                                    this.f1476d = (int) (jArr6[i36] & 4294967295L);
                                }
                                int i37 = this.f1477e;
                                if (i37 != Integer.MAX_VALUE) {
                                    this.f1477e = (int) (jArr6[i37] & 4294967295L);
                                }
                            }
                        }
                        iE = e(i7);
                    } else {
                        c4 = 31;
                        j6 = 128;
                    }
                    i4 = 0;
                    j4 = j9;
                    j5 = 255;
                    int iB = m0.b(this.f1478f);
                    long[] jArr8 = this.f1473a;
                    Object[] objArr4 = this.f1474b;
                    long[] jArr9 = this.f1475c;
                    int i38 = this.f1478f;
                    int[] iArr = new int[i38];
                    f(iB);
                    long[] jArr10 = this.f1473a;
                    Object[] objArr5 = this.f1474b;
                    long[] jArr11 = this.f1475c;
                    int i39 = this.f1478f;
                    int i40 = 0;
                    while (i40 < i38) {
                        if (((jArr8[i40 >> 3] >> ((i40 & 7) << 3)) & 255) < j6) {
                            Object obj4 = objArr4[i40];
                            int iHashCode3 = (obj4 != null ? obj4.hashCode() : 0) * i15;
                            int i41 = iHashCode3 ^ (iHashCode3 << 16);
                            int iE3 = e(i41 >>> 7);
                            jArr = jArr10;
                            jArr2 = jArr8;
                            long j22 = i41 & 127;
                            int i42 = iE3 >> 3;
                            int i43 = (iE3 & 7) << 3;
                            long j23 = (jArr[i42] & (~(255 << i43))) | (j22 << i43);
                            jArr[i42] = j23;
                            jArr[(((iE3 - 7) & i39) + (i39 & 7)) >> 3] = j23;
                            objArr5[iE3] = obj4;
                            jArr11[iE3] = jArr9[i40];
                            iArr[i40] = iE3;
                        } else {
                            jArr = jArr10;
                            jArr2 = jArr8;
                        }
                        i40++;
                        jArr8 = jArr2;
                        jArr10 = jArr;
                    }
                    long[] jArr12 = this.f1475c;
                    int length3 = jArr12.length;
                    for (int i44 = 0; i44 < length3; i44++) {
                        long j24 = jArr12[i44];
                        jArr12[i44] = (((j24 & (-4611686018427387904L)) | (((int) ((j24 >> c4) & 2147483647L)) == Integer.MAX_VALUE ? Integer.MAX_VALUE : iArr[r4])) << c4) | (((int) (j24 & 2147483647L)) == Integer.MAX_VALUE ? Integer.MAX_VALUE : iArr[r6]);
                    }
                    int i45 = this.f1476d;
                    if (i45 != Integer.MAX_VALUE) {
                        this.f1476d = iArr[i45];
                    }
                    int i46 = this.f1477e;
                    if (i46 != Integer.MAX_VALUE) {
                        this.f1477e = iArr[i46];
                    }
                    iE = e(i7);
                }
                this.f1479g++;
                int i47 = this.f1480h;
                long[] jArr13 = this.f1473a;
                int i48 = iE >> 3;
                long j25 = jArr13[i48];
                int i49 = (iE & 7) << 3;
                if (((j25 >> i49) & j5) == j6) {
                    i4 = 1;
                }
                this.f1480h = i47 - i4;
                int i50 = this.f1478f;
                long j26 = (j25 & (~(j5 << i49))) | (j4 << i49);
                jArr13[i48] = j26;
                jArr13[(((iE - 7) & i50) + (i50 & 7)) >> 3] = j26;
                return iE;
            }
            i11 += 8;
            i10 = (i10 + i11) & i9;
            i5 = i15;
        }
    }

    public final int e(int i4) {
        int i5 = this.f1478f;
        int i6 = i4 & i5;
        int i7 = 0;
        while (true) {
            long[] jArr = this.f1473a;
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

    /* JADX WARN: Removed duplicated region for block: B:25:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = 1
            if (r1 != r0) goto L8
            return r2
        L8:
            boolean r3 = r1 instanceof i.c0
            r4 = 0
            if (r3 != 0) goto Le
            return r4
        Le:
            i.c0 r1 = (i.c0) r1
            int r3 = r1.f1479g
            int r5 = r0.f1479g
            if (r3 == r5) goto L17
            return r4
        L17:
            java.lang.Object[] r3 = r0.f1474b
            long[] r5 = r0.f1473a
            int r6 = r5.length
            int r6 = r6 + (-2)
            if (r6 < 0) goto L5d
            r7 = r4
        L21:
            r8 = r5[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L58
            int r10 = r7 - r6
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r4
        L3b:
            if (r12 >= r10) goto L56
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L52
            int r13 = r7 << 3
            int r13 = r13 + r12
            r13 = r3[r13]
            boolean r13 = r1.c(r13)
            if (r13 != 0) goto L52
            return r4
        L52:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L3b
        L56:
            if (r10 != r11) goto L5d
        L58:
            if (r7 == r6) goto L5d
            int r7 = r7 + 1
            goto L21
        L5d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: i.c0.equals(java.lang.Object):boolean");
    }

    public final void f(int i4) {
        long[] jArr;
        long[] jArr2;
        int iMax = i4 > 0 ? Math.max(7, m0.c(i4)) : 0;
        this.f1478f = iMax;
        if (iMax == 0) {
            jArr = m0.f1552a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            e3.l.U(jArr, -9187201950435737472L);
        }
        this.f1473a = jArr;
        int i5 = iMax >> 3;
        long j4 = 255 << ((iMax & 7) << 3);
        jArr[i5] = (jArr[i5] & (~j4)) | j4;
        this.f1480h = m0.a(this.f1478f) - this.f1479g;
        this.f1474b = iMax == 0 ? j.a.f1763c : new Object[iMax];
        if (iMax == 0) {
            jArr2 = q.f1567b;
        } else {
            jArr2 = new long[iMax];
            e3.l.U(jArr2, 4611686018427387903L);
        }
        this.f1475c = jArr2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x006e, code lost:
    
        if (((r7 & ((~r7) << 6)) & (-9187201950435737472L)) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0070, code lost:
    
        r11 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean g(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = 0
            if (r1 == 0) goto Lc
            int r3 = r1.hashCode()
            goto Ld
        Lc:
            r3 = r2
        Ld:
            r4 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r3 = r3 * r4
            int r4 = r3 << 16
            r3 = r3 ^ r4
            r4 = r3 & 127(0x7f, float:1.78E-43)
            int r5 = r0.f1478f
            int r3 = r3 >>> 7
            r3 = r3 & r5
            r6 = r2
        L1c:
            long[] r7 = r0.f1473a
            int r8 = r3 >> 3
            r9 = r3 & 7
            int r9 = r9 << 3
            r10 = r7[r8]
            long r10 = r10 >>> r9
            r12 = 1
            int r8 = r8 + r12
            r13 = r7[r8]
            int r7 = 64 - r9
            long r7 = r13 << r7
            long r13 = (long) r9
            long r13 = -r13
            r9 = 63
            long r13 = r13 >> r9
            long r7 = r7 & r13
            long r7 = r7 | r10
            long r9 = (long) r4
            r13 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r9 = r9 * r13
            long r9 = r9 ^ r7
            long r13 = r9 - r13
            long r9 = ~r9
            long r9 = r9 & r13
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r13
        L48:
            r15 = 0
            int r11 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r11 == 0) goto L67
            int r11 = java.lang.Long.numberOfTrailingZeros(r9)
            int r11 = r11 >> 3
            int r11 = r11 + r3
            r11 = r11 & r5
            java.lang.Object[] r15 = r0.f1474b
            r15 = r15[r11]
            boolean r15 = p3.g.a(r15, r1)
            if (r15 == 0) goto L61
            goto L71
        L61:
            r15 = 1
            long r15 = r9 - r15
            long r9 = r9 & r15
            goto L48
        L67:
            long r9 = ~r7
            r11 = 6
            long r9 = r9 << r11
            long r7 = r7 & r9
            long r7 = r7 & r13
            int r7 = (r7 > r15 ? 1 : (r7 == r15 ? 0 : -1))
            if (r7 == 0) goto L7a
            r11 = -1
        L71:
            if (r11 < 0) goto L74
            r2 = r12
        L74:
            if (r2 == 0) goto L79
            r0.h(r11)
        L79:
            return r2
        L7a:
            int r6 = r6 + 8
            int r3 = r3 + r6
            r3 = r3 & r5
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: i.c0.g(java.lang.Object):boolean");
    }

    public final void h(int i4) {
        this.f1479g--;
        long[] jArr = this.f1473a;
        int i5 = this.f1478f;
        int i6 = i4 >> 3;
        int i7 = (i4 & 7) << 3;
        long j4 = (jArr[i6] & (~(255 << i7))) | (254 << i7);
        jArr[i6] = j4;
        jArr[(((i4 - 7) & i5) + (i5 & 7)) >> 3] = j4;
        this.f1474b[i4] = null;
        long[] jArr2 = this.f1475c;
        long j5 = jArr2[i4];
        int i8 = (int) ((j5 >> 31) & 2147483647L);
        int i9 = (int) (j5 & 2147483647L);
        if (i8 != Integer.MAX_VALUE) {
            jArr2[i8] = (jArr2[i8] & (-2147483648L)) | (i9 & 2147483647L);
        } else {
            this.f1476d = i9;
        }
        if (i9 != Integer.MAX_VALUE) {
            jArr2[i9] = ((i8 & 2147483647L) << 31) | (jArr2[i9] & (-4611686016279904257L));
        } else {
            this.f1477e = i8;
        }
        jArr2[i4] = 4611686018427387903L;
    }

    public final int hashCode() {
        int iHashCode = (this.f1478f * 31) + this.f1479g;
        Object[] objArr = this.f1474b;
        long[] jArr = this.f1473a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i4 = 0;
            while (true) {
                long j4 = jArr[i4];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((255 & j4) < 128) {
                            Object obj = objArr[(i4 << 3) + i6];
                            if (!p3.g.a(obj, this)) {
                                iHashCode += obj != null ? obj.hashCode() : 0;
                            }
                        }
                        j4 >>= 8;
                    }
                    if (i5 != 8) {
                        return iHashCode;
                    }
                }
                if (i4 == length) {
                    break;
                }
                i4++;
            }
        }
        return iHashCode;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean i(java.util.Collection r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            java.lang.String r2 = "elements"
            p3.g.e(r1, r2)
            java.lang.Object[] r2 = r0.f1474b
            int r3 = r0.f1479g
            long[] r4 = r0.f1473a
            int r5 = r4.length
            int r5 = r5 + (-2)
            r6 = 0
            if (r5 < 0) goto L57
            r7 = r6
        L16:
            r8 = r4[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L52
            int r10 = r7 - r5
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r6
        L30:
            if (r12 >= r10) goto L50
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L4c
            int r13 = r7 << 3
            int r13 = r13 + r12
            r14 = r1
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            r15 = r2[r13]
            boolean r14 = e3.m.Y(r14, r15)
            if (r14 != 0) goto L4c
            r0.h(r13)
        L4c:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L30
        L50:
            if (r10 != r11) goto L57
        L52:
            if (r7 == r5) goto L57
            int r7 = r7 + 1
            goto L16
        L57:
            int r1 = r0.f1479g
            if (r3 == r1) goto L5d
            r1 = 1
            return r1
        L5d:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: i.c0.i(java.util.Collection):boolean");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        Object[] objArr = this.f1474b;
        long[] jArr = this.f1475c;
        int i4 = this.f1477e;
        int i5 = 0;
        while (true) {
            if (i4 == Integer.MAX_VALUE) {
                sb.append((CharSequence) "]");
                break;
            }
            int i6 = (int) ((jArr[i4] >> 31) & 2147483647L);
            Object obj = objArr[i4];
            if (i5 == -1) {
                sb.append((CharSequence) "...");
                break;
            }
            if (i5 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append((CharSequence) (obj == this ? "(this)" : String.valueOf(obj)));
            i5++;
            i4 = i6;
        }
        String string = sb.toString();
        p3.g.d(string, "toString(...)");
        return string;
    }
}
