package i;

import java.util.Map;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class m0 extends w0 {

    /* renamed from: f, reason: collision with root package name */
    private int f2599f;

    public /* synthetic */ m0(int i5, int i6, v3.h hVar) {
        this((i6 & 1) != 0 ? 6 : i5);
    }

    private final int m(int i5) {
        int i6 = this.f2677d;
        int i7 = i5 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr = this.f2674a;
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

    private final void o() {
        this.f2599f = x0.a(f()) - this.f2678e;
    }

    private final void p(int i5) {
        long[] jArr;
        if (i5 == 0) {
            jArr = x0.f2688a;
        } else {
            long[] jArr2 = new long[((i5 + 15) & (-8)) >> 3];
            j3.k.q(jArr2, -9187201950435737472L, 0, 0, 6, null);
            int i6 = i5 >> 3;
            long j5 = 255 << ((i5 & 7) << 3);
            jArr2[i6] = (jArr2[i6] & (~j5)) | j5;
            jArr = jArr2;
        }
        this.f2674a = jArr;
        o();
    }

    private final void q(int i5) {
        int iMax = i5 > 0 ? Math.max(7, x0.d(i5)) : 0;
        this.f2677d = iMax;
        p(iMax);
        this.f2675b = iMax == 0 ? j.a.f2835c : new Object[iMax];
        this.f2676c = iMax == 0 ? j.a.f2835c : new Object[iMax];
    }

    public final void j() {
        if (this.f2677d <= 8 || Long.compare(i3.u.a(i3.u.a(this.f2678e) * 32) ^ Long.MIN_VALUE, i3.u.a(i3.u.a(this.f2677d) * 25) ^ Long.MIN_VALUE) > 0) {
            v(x0.c(this.f2677d));
        } else {
            l();
        }
    }

    public final void k() {
        this.f2678e = 0;
        long[] jArr = this.f2674a;
        if (jArr != x0.f2688a) {
            j3.k.q(jArr, -9187201950435737472L, 0, 0, 6, null);
            long[] jArr2 = this.f2674a;
            int i5 = this.f2677d;
            int i6 = i5 >> 3;
            long j5 = 255 << ((i5 & 7) << 3);
            jArr2[i6] = (jArr2[i6] & (~j5)) | j5;
        }
        j3.k.o(this.f2676c, null, 0, this.f2677d);
        j3.k.o(this.f2675b, null, 0, this.f2677d);
        o();
    }

    public final void l() {
        long[] jArr = this.f2674a;
        int i5 = this.f2677d;
        Object[] objArr = this.f2675b;
        Object[] objArr2 = this.f2676c;
        int i6 = (i5 + 7) >> 3;
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            long j5 = jArr[i8] & (-9187201950435737472L);
            jArr[i8] = (-72340172838076674L) & ((~j5) + (j5 >>> 7));
        }
        int iA = j3.k.A(jArr);
        int i9 = iA - 1;
        jArr[i9] = (jArr[i9] & 72057594037927935L) | (-72057594037927936L);
        jArr[iA] = jArr[0];
        int i10 = 0;
        while (i10 != i5) {
            int i11 = i10 >> 3;
            int i12 = (i10 & 7) << 3;
            long j6 = (jArr[i11] >> i12) & 255;
            if (j6 != 128 && j6 == 254) {
                Object obj = objArr[i10];
                int iHashCode = (obj != null ? obj.hashCode() : i7) * (-862048943);
                int i13 = (iHashCode ^ (iHashCode << 16)) >>> 7;
                int iM = m(i13);
                int i14 = i13 & i5;
                int i15 = i7;
                if (((iM - i14) & i5) / 8 == ((i10 - i14) & i5) / 8) {
                    jArr[i11] = ((r8 & 127) << i12) | ((~(255 << i12)) & jArr[i11]);
                    jArr[j3.k.A(jArr)] = jArr[i15];
                } else {
                    int i16 = iM >> 3;
                    long j7 = jArr[i16];
                    int i17 = (iM & 7) << 3;
                    if (((j7 >> i17) & 255) == 128) {
                        jArr[i16] = ((r8 & 127) << i17) | (j7 & (~(255 << i17)));
                        jArr[i11] = (jArr[i11] & (~(255 << i12))) | (128 << i12);
                        objArr[iM] = objArr[i10];
                        objArr[i10] = null;
                        objArr2[iM] = objArr2[i10];
                        objArr2[i10] = null;
                    } else {
                        jArr[i16] = ((r8 & 127) << i17) | (j7 & (~(255 << i17)));
                        Object obj2 = objArr[iM];
                        objArr[iM] = objArr[i10];
                        objArr[i10] = obj2;
                        Object obj3 = objArr2[iM];
                        objArr2[iM] = objArr2[i10];
                        objArr2[i10] = obj3;
                        i10--;
                    }
                    jArr[j3.k.A(jArr)] = jArr[i15];
                }
                i10++;
                i7 = i15;
            } else {
                i10++;
            }
        }
        o();
    }

    public final int n(Object obj) {
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 >>> 7;
        int i7 = i5 & 127;
        int i8 = this.f2677d;
        int i9 = i6 & i8;
        int i10 = 0;
        while (true) {
            long[] jArr = this.f2674a;
            int i11 = i9 >> 3;
            int i12 = (i9 & 7) << 3;
            long j5 = ((jArr[i11 + 1] << (64 - i12)) & ((-i12) >> 63)) | (jArr[i11] >>> i12);
            long j6 = i7;
            int i13 = i7;
            long j7 = j5 ^ (j6 * 72340172838076673L);
            for (long j8 = (~j7) & (j7 - 72340172838076673L) & (-9187201950435737472L); j8 != 0; j8 &= j8 - 1) {
                int iNumberOfTrailingZeros = (i9 + (Long.numberOfTrailingZeros(j8) >> 3)) & i8;
                if (v3.n.a(this.f2675b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j5) << 6) & j5 & (-9187201950435737472L)) != 0) {
                int iM = m(i6);
                if (this.f2599f == 0 && ((this.f2674a[iM >> 3] >> ((iM & 7) << 3)) & 255) != 254) {
                    j();
                    iM = m(i6);
                }
                this.f2678e++;
                int i14 = this.f2599f;
                long[] jArr2 = this.f2674a;
                int i15 = iM >> 3;
                long j9 = jArr2[i15];
                int i16 = (iM & 7) << 3;
                this.f2599f = i14 - (((j9 >> i16) & 255) == 128 ? 1 : 0);
                int i17 = this.f2677d;
                long j10 = ((~(255 << i16)) & j9) | (j6 << i16);
                jArr2[i15] = j10;
                jArr2[(((iM - 7) & i17) + (i17 & 7)) >> 3] = j10;
                return ~iM;
            }
            i10 += 8;
            i9 = (i9 + i10) & i8;
            i7 = i13;
        }
    }

    public final void r(w0 w0Var) {
        v3.n.e(w0Var, "from");
        Object[] objArr = w0Var.f2675b;
        Object[] objArr2 = w0Var.f2676c;
        long[] jArr = w0Var.f2674a;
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
                        w(objArr[i8], objArr2[i8]);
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

    public final void s(Map map) {
        v3.n.e(map, "from");
        for (Map.Entry entry : map.entrySet()) {
            w(entry.getKey(), entry.getValue());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0069, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x006b, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r14) {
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
            int r3 = r13.f2677d
            int r1 = r1 >>> 7
        L16:
            r1 = r1 & r3
            long[] r4 = r13.f2674a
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
            java.lang.Object[] r11 = r13.f2675b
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
            if (r4 == 0) goto L75
            r10 = -1
        L6c:
            if (r10 < 0) goto L73
            java.lang.Object r14 = r13.u(r10)
            return r14
        L73:
            r14 = 0
            return r14
        L75:
            int r0 = r0 + 8
            int r1 = r1 + r0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: i.m0.t(java.lang.Object):java.lang.Object");
    }

    public final Object u(int i5) {
        this.f2678e--;
        long[] jArr = this.f2674a;
        int i6 = this.f2677d;
        int i7 = i5 >> 3;
        int i8 = (i5 & 7) << 3;
        long j5 = (jArr[i7] & (~(255 << i8))) | (254 << i8);
        jArr[i7] = j5;
        jArr[(((i5 - 7) & i6) + (i6 & 7)) >> 3] = j5;
        this.f2675b[i5] = null;
        Object[] objArr = this.f2676c;
        Object obj = objArr[i5];
        objArr[i5] = null;
        return obj;
    }

    public final void v(int i5) {
        int i6;
        long[] jArr = this.f2674a;
        Object[] objArr = this.f2675b;
        Object[] objArr2 = this.f2676c;
        int i7 = this.f2677d;
        q(i5);
        long[] jArr2 = this.f2674a;
        Object[] objArr3 = this.f2675b;
        Object[] objArr4 = this.f2676c;
        int i8 = this.f2677d;
        int i9 = 0;
        while (i9 < i7) {
            if (((jArr[i9 >> 3] >> ((i9 & 7) << 3)) & 255) < 128) {
                Object obj = objArr[i9];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                int i10 = iHashCode ^ (iHashCode << 16);
                int iM = m(i10 >>> 7);
                i6 = i9;
                long j5 = i10 & 127;
                int i11 = iM >> 3;
                int i12 = (iM & 7) << 3;
                long j6 = (j5 << i12) | (jArr2[i11] & (~(255 << i12)));
                jArr2[i11] = j6;
                jArr2[(((iM - 7) & i8) + (i8 & 7)) >> 3] = j6;
                objArr3[iM] = obj;
                objArr4[iM] = objArr2[i6];
            } else {
                i6 = i9;
            }
            i9 = i6 + 1;
        }
    }

    public final void w(Object obj, Object obj2) {
        int iN = n(obj);
        if (iN < 0) {
            iN = ~iN;
        }
        this.f2675b[iN] = obj;
        this.f2676c[iN] = obj2;
    }

    public m0(int i5) {
        super(null);
        if (!(i5 >= 0)) {
            j.d.a("Capacity must be a positive value.");
        }
        q(x0.e(i5));
    }
}
