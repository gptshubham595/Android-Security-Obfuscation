package i;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class i0 extends p0 {

    /* renamed from: f, reason: collision with root package name */
    private int f2576f;

    public /* synthetic */ i0(int i5, int i6, v3.h hVar) {
        this((i6 & 1) != 0 ? 6 : i5);
    }

    private final int l(int i5) {
        int i6 = this.f2627d;
        int i7 = i5 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr = this.f2624a;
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

    private final int m(Object obj) {
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 >>> 7;
        int i7 = i5 & 127;
        int i8 = this.f2627d;
        int i9 = i6 & i8;
        int i10 = 0;
        while (true) {
            long[] jArr = this.f2624a;
            int i11 = i9 >> 3;
            int i12 = (i9 & 7) << 3;
            long j5 = ((jArr[i11 + 1] << (64 - i12)) & ((-i12) >> 63)) | (jArr[i11] >>> i12);
            long j6 = i7;
            int i13 = i7;
            long j7 = j5 ^ (j6 * 72340172838076673L);
            for (long j8 = (~j7) & (j7 - 72340172838076673L) & (-9187201950435737472L); j8 != 0; j8 &= j8 - 1) {
                int iNumberOfTrailingZeros = (i9 + (Long.numberOfTrailingZeros(j8) >> 3)) & i8;
                if (v3.n.a(this.f2625b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j5) << 6) & j5 & (-9187201950435737472L)) != 0) {
                int iL = l(i6);
                if (this.f2576f == 0 && ((this.f2624a[iL >> 3] >> ((iL & 7) << 3)) & 255) != 254) {
                    i();
                    iL = l(i6);
                }
                this.f2628e++;
                int i14 = this.f2576f;
                long[] jArr2 = this.f2624a;
                int i15 = iL >> 3;
                long j9 = jArr2[i15];
                int i16 = (iL & 7) << 3;
                this.f2576f = i14 - (((j9 >> i16) & 255) == 128 ? 1 : 0);
                int i17 = this.f2627d;
                long j10 = ((~(255 << i16)) & j9) | (j6 << i16);
                jArr2[i15] = j10;
                jArr2[(((iL - 7) & i17) + (i17 & 7)) >> 3] = j10;
                return ~iL;
            }
            i10 += 8;
            i9 = (i9 + i10) & i8;
            i7 = i13;
        }
    }

    private final void n() {
        this.f2576f = x0.a(d()) - this.f2628e;
    }

    private final void o(int i5) {
        long[] jArr;
        if (i5 == 0) {
            jArr = x0.f2688a;
        } else {
            long[] jArr2 = new long[((i5 + 15) & (-8)) >> 3];
            j3.k.q(jArr2, -9187201950435737472L, 0, 0, 6, null);
            jArr = jArr2;
        }
        this.f2624a = jArr;
        int i6 = i5 >> 3;
        long j5 = 255 << ((i5 & 7) << 3);
        jArr[i6] = (jArr[i6] & (~j5)) | j5;
        n();
    }

    private final void p(int i5) {
        int iMax = i5 > 0 ? Math.max(7, x0.d(i5)) : 0;
        this.f2627d = iMax;
        o(iMax);
        this.f2625b = new Object[iMax];
        this.f2626c = new int[iMax];
    }

    public final void i() {
        if (this.f2627d <= 8 || Long.compare(i3.u.a(i3.u.a(this.f2628e) * 32) ^ Long.MIN_VALUE, i3.u.a(i3.u.a(this.f2627d) * 25) ^ Long.MIN_VALUE) > 0) {
            t(x0.c(this.f2627d));
        } else {
            k();
        }
    }

    public final void j() {
        this.f2628e = 0;
        long[] jArr = this.f2624a;
        if (jArr != x0.f2688a) {
            j3.k.q(jArr, -9187201950435737472L, 0, 0, 6, null);
            long[] jArr2 = this.f2624a;
            int i5 = this.f2627d;
            int i6 = i5 >> 3;
            long j5 = 255 << ((i5 & 7) << 3);
            jArr2[i6] = (jArr2[i6] & (~j5)) | j5;
        }
        j3.k.o(this.f2625b, null, 0, this.f2627d);
        n();
    }

    public final void k() {
        long j5;
        long[] jArr = this.f2624a;
        int i5 = this.f2627d;
        Object[] objArr = this.f2625b;
        int[] iArr = this.f2626c;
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
                Object obj = objArr[i10];
                int iHashCode = (obj != null ? obj.hashCode() : i7) * (-862048943);
                int i13 = (iHashCode ^ (iHashCode << 16)) >>> 7;
                int iL = l(i13);
                int i14 = i13 & i5;
                int i15 = i7;
                if (((iL - i14) & i5) / 8 == ((i10 - i14) & i5) / 8) {
                    jArr[i11] = ((r8 & 127) << i12) | ((~(255 << i12)) & jArr[i11]);
                    jArr[j3.k.A(jArr)] = (jArr[i15] & j7) | Long.MIN_VALUE;
                    i10++;
                    i7 = i15;
                } else {
                    int i16 = iL >> 3;
                    long j9 = jArr[i16];
                    int i17 = (iL & 7) << 3;
                    if (((j9 >> i17) & 255) == 128) {
                        j5 = j7;
                        jArr[i16] = ((r8 & 127) << i17) | (j9 & (~(255 << i17)));
                        jArr[i11] = (jArr[i11] & (~(255 << i12))) | (128 << i12);
                        objArr[iL] = objArr[i10];
                        objArr[i10] = null;
                        iArr[iL] = iArr[i10];
                        iArr[i10] = i15;
                    } else {
                        j5 = j7;
                        jArr[i16] = ((r8 & 127) << i17) | (j9 & (~(255 << i17)));
                        Object obj2 = objArr[iL];
                        objArr[iL] = objArr[i10];
                        objArr[i10] = obj2;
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
        n();
    }

    public final int q(Object obj, int i5, int i6) {
        int iM = m(obj);
        if (iM < 0) {
            iM = ~iM;
        } else {
            i6 = this.f2626c[iM];
        }
        this.f2625b[iM] = obj;
        this.f2626c[iM] = i5;
        return i6;
    }

    public final void r(Object obj) {
        int iB = b(obj);
        if (iB >= 0) {
            s(iB);
        }
    }

    public final void s(int i5) {
        this.f2628e--;
        long[] jArr = this.f2624a;
        int i6 = this.f2627d;
        int i7 = i5 >> 3;
        int i8 = (i5 & 7) << 3;
        long j5 = (jArr[i7] & (~(255 << i8))) | (254 << i8);
        jArr[i7] = j5;
        jArr[(((i5 - 7) & i6) + (i6 & 7)) >> 3] = j5;
        this.f2625b[i5] = null;
    }

    public final void t(int i5) {
        int i6;
        long[] jArr = this.f2624a;
        Object[] objArr = this.f2625b;
        int[] iArr = this.f2626c;
        int i7 = this.f2627d;
        p(i5);
        long[] jArr2 = this.f2624a;
        Object[] objArr2 = this.f2625b;
        int[] iArr2 = this.f2626c;
        int i8 = this.f2627d;
        int i9 = 0;
        while (i9 < i7) {
            if (((jArr[i9 >> 3] >> ((i9 & 7) << 3)) & 255) < 128) {
                Object obj = objArr[i9];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                int i10 = iHashCode ^ (iHashCode << 16);
                int iL = l(i10 >>> 7);
                i6 = i9;
                long j5 = i10 & 127;
                int i11 = iL >> 3;
                int i12 = (iL & 7) << 3;
                long j6 = (j5 << i12) | (jArr2[i11] & (~(255 << i12)));
                jArr2[i11] = j6;
                jArr2[(((iL - 7) & i8) + (i8 & 7)) >> 3] = j6;
                objArr2[iL] = obj;
                iArr2[iL] = iArr[i6];
            } else {
                i6 = i9;
            }
            i9 = i6 + 1;
        }
    }

    public final void u(Object obj, int i5) {
        int iM = m(obj);
        if (iM < 0) {
            iM = ~iM;
        }
        this.f2625b[iM] = obj;
        this.f2626c[iM] = i5;
    }

    public i0(int i5) {
        super(null);
        if (!(i5 >= 0)) {
            j.d.a("Capacity must be a positive value.");
        }
        p(x0.e(i5));
    }
}
