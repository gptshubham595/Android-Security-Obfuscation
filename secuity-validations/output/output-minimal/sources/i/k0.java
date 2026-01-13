package i;

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class k0 extends t0 {

    /* renamed from: h, reason: collision with root package name */
    private int f2580h;

    public /* synthetic */ k0(int i5, int i6, v3.h hVar) {
        this((i6 & 1) != 0 ? 6 : i5);
    }

    private final int m(Object obj) {
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 >>> 7;
        int i7 = i5 & 127;
        int i8 = this.f2662f;
        int i9 = i6 & i8;
        int i10 = 0;
        while (true) {
            long[] jArr = this.f2657a;
            int i11 = i9 >> 3;
            int i12 = (i9 & 7) << 3;
            long j5 = ((jArr[i11 + 1] << (64 - i12)) & ((-i12) >> 63)) | (jArr[i11] >>> i12);
            long j6 = i7;
            int i13 = i7;
            long j7 = j5 ^ (j6 * 72340172838076673L);
            for (long j8 = (~j7) & (j7 - 72340172838076673L) & (-9187201950435737472L); j8 != 0; j8 &= j8 - 1) {
                int iNumberOfTrailingZeros = (i9 + (Long.numberOfTrailingZeros(j8) >> 3)) & i8;
                if (v3.n.a(this.f2658b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j5) << 6) & j5 & (-9187201950435737472L)) != 0) {
                int iN = n(i6);
                if (this.f2580h == 0 && ((this.f2657a[iN >> 3] >> ((iN & 7) << 3)) & 255) != 254) {
                    i();
                    iN = n(i6);
                }
                this.f2663g++;
                int i14 = this.f2580h;
                long[] jArr2 = this.f2657a;
                int i15 = iN >> 3;
                long j9 = jArr2[i15];
                int i16 = (iN & 7) << 3;
                this.f2580h = i14 - (((j9 >> i16) & 255) == 128 ? 1 : 0);
                int i17 = this.f2662f;
                long j10 = ((~(255 << i16)) & j9) | (j6 << i16);
                jArr2[i15] = j10;
                jArr2[(((iN - 7) & i17) + (i17 & 7)) >> 3] = j10;
                return iN;
            }
            i10 += 8;
            i9 = (i9 + i10) & i8;
            i7 = i13;
        }
    }

    private final int n(int i5) {
        int i6 = this.f2662f;
        int i7 = i5 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr = this.f2657a;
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

    private final void o(int[] iArr) {
        long[] jArr = this.f2659c;
        int length = jArr.length;
        int i5 = 0;
        while (true) {
            int i6 = Integer.MAX_VALUE;
            if (i5 >= length) {
                break;
            }
            long j5 = jArr[i5];
            int i7 = (int) (j5 & 2147483647L);
            long j6 = ((j5 & (-4611686018427387904L)) | (((int) ((j5 >> 31) & 2147483647L)) == Integer.MAX_VALUE ? Integer.MAX_VALUE : iArr[r7])) << 31;
            if (i7 != Integer.MAX_VALUE) {
                i6 = iArr[i7];
            }
            jArr[i5] = j6 | i6;
            i5++;
        }
        int i8 = this.f2660d;
        if (i8 != Integer.MAX_VALUE) {
            this.f2660d = iArr[i8];
        }
        int i9 = this.f2661e;
        if (i9 != Integer.MAX_VALUE) {
            this.f2661e = iArr[i9];
        }
    }

    private final void p(long[] jArr) {
        long[] jArr2 = this.f2659c;
        int length = jArr2.length;
        int i5 = 0;
        while (true) {
            int i6 = Integer.MAX_VALUE;
            if (i5 >= length) {
                break;
            }
            long j5 = jArr2[i5];
            int i7 = (int) (j5 & 2147483647L);
            long j6 = ((j5 & (-4611686018427387904L)) | (((int) ((j5 >> 31) & 2147483647L)) == Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) (jArr[r9] & 4294967295L))) << 31;
            if (i7 != Integer.MAX_VALUE) {
                i6 = (int) (4294967295L & jArr[i7]);
            }
            jArr2[i5] = i6 | j6;
            i5++;
        }
        int i8 = this.f2660d;
        if (i8 != Integer.MAX_VALUE) {
            this.f2660d = (int) (jArr[i8] & 4294967295L);
        }
        int i9 = this.f2661e;
        if (i9 != Integer.MAX_VALUE) {
            this.f2661e = (int) (jArr[i9] & 4294967295L);
        }
    }

    private final void q() {
        this.f2580h = x0.a(b()) - this.f2663g;
    }

    private final void r(int i5) {
        long[] jArr;
        if (i5 == 0) {
            jArr = x0.f2688a;
        } else {
            long[] jArr2 = new long[((i5 + 15) & (-8)) >> 3];
            j3.k.q(jArr2, -9187201950435737472L, 0, 0, 6, null);
            jArr = jArr2;
        }
        this.f2657a = jArr;
        int i6 = i5 >> 3;
        long j5 = 255 << ((i5 & 7) << 3);
        jArr[i6] = (jArr[i6] & (~j5)) | j5;
        q();
    }

    private final void s(int i5) {
        long[] jArrA;
        int iMax = i5 > 0 ? Math.max(7, x0.d(i5)) : 0;
        this.f2662f = iMax;
        r(iMax);
        this.f2658b = iMax == 0 ? j.a.f2835c : new Object[iMax];
        if (iMax == 0) {
            jArrA = b1.a();
        } else {
            long[] jArr = new long[iMax];
            j3.k.q(jArr, 4611686018427387903L, 0, 0, 6, null);
            jArrA = jArr;
        }
        this.f2659c = jArrA;
    }

    public final void A(int i5) {
        long[] jArr;
        Object[] objArr;
        long[] jArr2 = this.f2657a;
        Object[] objArr2 = this.f2658b;
        long[] jArr3 = this.f2659c;
        int i6 = this.f2662f;
        int[] iArr = new int[i6];
        s(i5);
        long[] jArr4 = this.f2657a;
        Object[] objArr3 = this.f2658b;
        long[] jArr5 = this.f2659c;
        int i7 = this.f2662f;
        int i8 = 0;
        while (i8 < i6) {
            if (((jArr2[i8 >> 3] >> ((i8 & 7) << 3)) & 255) < 128) {
                Object obj = objArr2[i8];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                int i9 = iHashCode ^ (iHashCode << 16);
                int iN = n(i9 >>> 7);
                long j5 = i9 & 127;
                int i10 = iN >> 3;
                int i11 = (iN & 7) << 3;
                jArr = jArr2;
                objArr = objArr2;
                long j6 = (jArr4[i10] & (~(255 << i11))) | (j5 << i11);
                jArr4[i10] = j6;
                jArr4[(((iN - 7) & i7) + (i7 & 7)) >> 3] = j6;
                objArr3[iN] = obj;
                jArr5[iN] = jArr3[i8];
                iArr[i8] = iN;
            } else {
                jArr = jArr2;
                objArr = objArr2;
            }
            i8++;
            jArr2 = jArr;
            objArr2 = objArr;
        }
        o(iArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean B(java.util.Collection r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            java.lang.String r2 = "elements"
            v3.n.e(r1, r2)
            java.lang.Object[] r2 = r0.f2658b
            int r3 = r0.f2663g
            long[] r4 = r0.f2657a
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
            boolean r14 = j3.q.D(r14, r15)
            if (r14 != 0) goto L4c
            r0.z(r13)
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
            int r1 = r0.f2663g
            if (r3 == r1) goto L5d
            r1 = 1
            return r1
        L5d:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: i.k0.B(java.util.Collection):boolean");
    }

    public final boolean g(Object obj) {
        int iC = c();
        int iM = m(obj);
        this.f2658b[iM] = obj;
        long[] jArr = this.f2659c;
        int i5 = this.f2660d;
        jArr[iM] = (i5 & 2147483647L) | 4611686016279904256L;
        if (i5 != Integer.MAX_VALUE) {
            jArr[i5] = ((iM & 2147483647L) << 31) | (jArr[i5] & (-4611686016279904257L));
        }
        this.f2660d = iM;
        if (this.f2661e == Integer.MAX_VALUE) {
            this.f2661e = iM;
        }
        return c() != iC;
    }

    public final boolean h(Iterable iterable) {
        v3.n.e(iterable, "elements");
        int iC = c();
        v(iterable);
        return iC != c();
    }

    public final void i() {
        if (this.f2662f <= 8 || Long.compare(i3.u.a(i3.u.a(this.f2663g) * 32) ^ Long.MIN_VALUE, i3.u.a(i3.u.a(this.f2662f) * 25) ^ Long.MIN_VALUE) > 0) {
            A(x0.c(this.f2662f));
        } else {
            l();
        }
    }

    public final Set j() {
        return new l0(this);
    }

    public final void k() {
        this.f2663g = 0;
        long[] jArr = this.f2657a;
        if (jArr != x0.f2688a) {
            j3.k.q(jArr, -9187201950435737472L, 0, 0, 6, null);
            long[] jArr2 = this.f2657a;
            int i5 = this.f2662f;
            int i6 = i5 >> 3;
            long j5 = 255 << ((i5 & 7) << 3);
            jArr2[i6] = (jArr2[i6] & (~j5)) | j5;
        }
        j3.k.o(this.f2658b, null, 0, this.f2662f);
        j3.k.q(this.f2659c, 4611686018427387903L, 0, 0, 6, null);
        this.f2660d = Integer.MAX_VALUE;
        this.f2661e = Integer.MAX_VALUE;
        q();
    }

    public final void l() {
        int i5;
        long[] jArr = this.f2657a;
        if (jArr == null) {
            return;
        }
        int i6 = this.f2662f;
        Object[] objArr = this.f2658b;
        long[] jArr2 = this.f2659c;
        long[] jArr3 = new long[i6];
        long j5 = 9223372034707292159L;
        int i7 = 0;
        j3.k.n(jArr3, 9223372034707292159L, 0, i6);
        int i8 = (i6 + 7) >> 3;
        for (int i9 = 0; i9 < i8; i9++) {
            long j6 = jArr[i9] & (-9187201950435737472L);
            jArr[i9] = (-72340172838076674L) & ((~j6) + (j6 >>> 7));
        }
        int iA = j3.k.A(jArr);
        int i10 = iA - 1;
        jArr[i10] = (jArr[i10] & 72057594037927935L) | (-72057594037927936L);
        jArr[iA] = jArr[0];
        int i11 = 0;
        while (i11 != i6) {
            int i12 = i11 >> 3;
            int i13 = (i11 & 7) << 3;
            long j7 = (jArr[i12] >> i13) & 255;
            if (j7 != 128 && j7 == 254) {
                Object obj = objArr[i11];
                int iHashCode = (obj != null ? obj.hashCode() : i7) * (-862048943);
                int i14 = (iHashCode ^ (iHashCode << 16)) >>> 7;
                long j8 = j5;
                int iN = n(i14);
                int i15 = i14 & i6;
                if (((iN - i15) & i6) / 8 == ((i11 - i15) & i6) / 8) {
                    jArr[i12] = ((r11 & 127) << i13) | (jArr[i12] & (~(255 << i13)));
                    if (jArr3[i11] == j8) {
                        long j9 = i11;
                        jArr3[i11] = j9 | (j9 << 32);
                    }
                    jArr[jArr.length - 1] = jArr[i7];
                    i11++;
                    j5 = j8;
                } else {
                    int i16 = iN >> 3;
                    long j10 = jArr[i16];
                    int i17 = (iN & 7) << 3;
                    int i18 = i7;
                    if (((j10 >> i17) & 255) == 128) {
                        int i19 = i11;
                        jArr[i16] = (j10 & (~(255 << i17))) | ((r11 & 127) << i17);
                        jArr[i12] = (jArr[i12] & (~(255 << i13))) | (128 << i13);
                        objArr[iN] = objArr[i19];
                        objArr[i19] = null;
                        jArr2[iN] = jArr2[i19];
                        jArr2[i19] = 4611686018427387903L;
                        int i20 = (int) ((jArr3[i19] >> 32) & 4294967295L);
                        if (i20 != Integer.MAX_VALUE) {
                            jArr3[i20] = (jArr3[i20] & (-4294967296L)) | iN;
                            jArr3[i19] = (jArr3[i19] & 4294967295L) | (-4294967296L);
                        } else {
                            jArr3[i19] = (Integer.MAX_VALUE << 32) | iN;
                        }
                        i5 = i19;
                        jArr3[iN] = Integer.MAX_VALUE | (i5 << 32);
                    } else {
                        jArr[i16] = ((r11 & 127) << i17) | (j10 & (~(255 << i17)));
                        Object obj2 = objArr[iN];
                        objArr[iN] = objArr[i11];
                        objArr[i11] = obj2;
                        long j11 = jArr2[iN];
                        jArr2[iN] = jArr2[i11];
                        jArr2[i11] = j11;
                        int i21 = (int) ((jArr3[i11] >> 32) & 4294967295L);
                        if (i21 != Integer.MAX_VALUE) {
                            long j12 = iN;
                            jArr3[i21] = (jArr3[i21] & (-4294967296L)) | j12;
                            jArr3[i11] = (jArr3[i11] & 4294967295L) | (j12 << 32);
                        } else {
                            long j13 = iN;
                            jArr3[i11] = j13 | (j13 << 32);
                            i21 = i11;
                        }
                        jArr3[iN] = (i21 << 32) | i11;
                        i5 = i11 - 1;
                    }
                    jArr[jArr.length - 1] = jArr[i18];
                    i11 = i5 + 1;
                    j5 = j8;
                    i7 = i18;
                }
            } else {
                i11++;
            }
        }
        q();
        p(jArr3);
    }

    public final void t(Iterable iterable) {
        v3.n.e(iterable, "elements");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            u(it.next());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0069, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x006b, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u(java.lang.Object r14) {
        /*
            r13 = this;
            r0 = 0
            if (r14 == 0) goto L8
            int r1 = r14.hashCode()
            goto L9
        L8:
            r1 = r0
        L9:
            r2 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r1 = r1 * r2
            int r2 = r1 << 16
            r1 = r1 ^ r2
            r2 = r1 & 127(0x7f, float:1.78E-43)
            int r3 = r13.f2662f
            int r1 = r1 >>> 7
        L16:
            r1 = r1 & r3
            long[] r4 = r13.f2657a
            int r5 = r1 >> 3
            r6 = r1 & 7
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
            long r6 = (long) r2
            r8 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r6 = r6 * r8
            long r6 = r6 ^ r4
            long r8 = r6 - r8
            long r6 = ~r6
            long r6 = r6 & r8
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
        L43:
            r10 = 0
            int r12 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r12 == 0) goto L62
            int r10 = java.lang.Long.numberOfTrailingZeros(r6)
            int r10 = r10 >> 3
            int r10 = r10 + r1
            r10 = r10 & r3
            java.lang.Object[] r11 = r13.f2658b
            r11 = r11[r10]
            boolean r11 = v3.n.a(r11, r14)
            if (r11 == 0) goto L5c
            goto L6c
        L5c:
            r10 = 1
            long r10 = r6 - r10
            long r6 = r6 & r10
            goto L43
        L62:
            long r6 = ~r4
            r12 = 6
            long r6 = r6 << r12
            long r4 = r4 & r6
            long r4 = r4 & r8
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 == 0) goto L72
            r10 = -1
        L6c:
            if (r10 < 0) goto L71
            r13.z(r10)
        L71:
            return
        L72:
            int r0 = r0 + 8
            int r1 = r1 + r0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: i.k0.u(java.lang.Object):void");
    }

    public final void v(Iterable iterable) {
        v3.n.e(iterable, "elements");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            w(it.next());
        }
    }

    public final void w(Object obj) {
        int iM = m(obj);
        this.f2658b[iM] = obj;
        long[] jArr = this.f2659c;
        int i5 = this.f2660d;
        jArr[iM] = (i5 & 2147483647L) | 4611686016279904256L;
        if (i5 != Integer.MAX_VALUE) {
            jArr[i5] = ((iM & 2147483647L) << 31) | (jArr[i5] & (-4611686016279904257L));
        }
        this.f2660d = iM;
        if (this.f2661e == Integer.MAX_VALUE) {
            this.f2661e = iM;
        }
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
    public final boolean x(java.lang.Object r18) {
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
            int r5 = r0.f2662f
            int r3 = r3 >>> 7
            r3 = r3 & r5
            r6 = r2
        L1c:
            long[] r7 = r0.f2657a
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
            java.lang.Object[] r15 = r0.f2658b
            r15 = r15[r11]
            boolean r15 = v3.n.a(r15, r1)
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
            r0.z(r11)
        L79:
            return r2
        L7a:
            int r6 = r6 + 8
            int r3 = r3 + r6
            r3 = r3 & r5
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: i.k0.x(java.lang.Object):boolean");
    }

    public final boolean y(Iterable iterable) {
        v3.n.e(iterable, "elements");
        int iC = c();
        t(iterable);
        return iC != c();
    }

    public final void z(int i5) {
        this.f2663g--;
        long[] jArr = this.f2657a;
        int i6 = this.f2662f;
        int i7 = i5 >> 3;
        int i8 = (i5 & 7) << 3;
        long j5 = (jArr[i7] & (~(255 << i8))) | (254 << i8);
        jArr[i7] = j5;
        jArr[(((i5 - 7) & i6) + (i6 & 7)) >> 3] = j5;
        this.f2658b[i5] = null;
        long[] jArr2 = this.f2659c;
        long j6 = jArr2[i5];
        int i9 = (int) ((j6 >> 31) & 2147483647L);
        int i10 = (int) (j6 & 2147483647L);
        if (i9 != Integer.MAX_VALUE) {
            jArr2[i9] = (jArr2[i9] & (-2147483648L)) | (i10 & 2147483647L);
        } else {
            this.f2660d = i10;
        }
        if (i10 != Integer.MAX_VALUE) {
            jArr2[i10] = ((i9 & 2147483647L) << 31) | (jArr2[i10] & (-4611686016279904257L));
        } else {
            this.f2661e = i9;
        }
        jArr2[i5] = 4611686018427387903L;
    }

    public k0(int i5) {
        super(null);
        if (!(i5 >= 0)) {
            j.d.a("Capacity must be a positive value.");
        }
        s(x0.e(i5));
    }
}
