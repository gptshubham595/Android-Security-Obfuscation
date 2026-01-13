package i;

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class n0 extends y0 {

    /* renamed from: e, reason: collision with root package name */
    private int f2601e;

    public n0(int i5) {
        super(null);
        if (!(i5 >= 0)) {
            j.d.a("Capacity must be a positive value.");
        }
        s(x0.e(i5));
    }

    private final int o(Object obj) {
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 >>> 7;
        int i7 = i5 & 127;
        int i8 = this.f2694c;
        int i9 = i6 & i8;
        int i10 = 0;
        while (true) {
            long[] jArr = this.f2692a;
            int i11 = i9 >> 3;
            int i12 = (i9 & 7) << 3;
            long j5 = ((jArr[i11 + 1] << (64 - i12)) & ((-i12) >> 63)) | (jArr[i11] >>> i12);
            long j6 = i7;
            int i13 = i7;
            long j7 = j5 ^ (j6 * 72340172838076673L);
            for (long j8 = (~j7) & (j7 - 72340172838076673L) & (-9187201950435737472L); j8 != 0; j8 &= j8 - 1) {
                int iNumberOfTrailingZeros = (i9 + (Long.numberOfTrailingZeros(j8) >> 3)) & i8;
                if (v3.n.a(this.f2693b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j5) << 6) & j5 & (-9187201950435737472L)) != 0) {
                int iP = p(i6);
                if (this.f2601e == 0 && ((this.f2692a[iP >> 3] >> ((iP & 7) << 3)) & 255) != 254) {
                    k();
                    iP = p(i6);
                }
                this.f2695d++;
                int i14 = this.f2601e;
                long[] jArr2 = this.f2692a;
                int i15 = iP >> 3;
                long j9 = jArr2[i15];
                int i16 = (iP & 7) << 3;
                this.f2601e = i14 - (((j9 >> i16) & 255) == 128 ? 1 : 0);
                int i17 = this.f2694c;
                long j10 = ((~(255 << i16)) & j9) | (j6 << i16);
                jArr2[i15] = j10;
                jArr2[(((iP - 7) & i17) + (i17 & 7)) >> 3] = j10;
                return iP;
            }
            i10 += 8;
            i9 = (i9 + i10) & i8;
            i7 = i13;
        }
    }

    private final int p(int i5) {
        int i6 = this.f2694c;
        int i7 = i5 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr = this.f2692a;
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

    private final void q() {
        this.f2601e = x0.a(b()) - this.f2695d;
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
        this.f2692a = jArr;
        int i6 = i5 >> 3;
        long j5 = 255 << ((i5 & 7) << 3);
        jArr[i6] = (jArr[i6] & (~j5)) | j5;
        q();
    }

    private final void s(int i5) {
        int iMax = i5 > 0 ? Math.max(7, x0.d(i5)) : 0;
        this.f2694c = iMax;
        r(iMax);
        this.f2693b = iMax == 0 ? j.a.f2835c : new Object[iMax];
    }

    public final void A(int i5) {
        this.f2695d--;
        long[] jArr = this.f2692a;
        int i6 = this.f2694c;
        int i7 = i5 >> 3;
        int i8 = (i5 & 7) << 3;
        long j5 = (jArr[i7] & (~(255 << i8))) | (254 << i8);
        jArr[i7] = j5;
        jArr[(((i5 - 7) & i6) + (i6 & 7)) >> 3] = j5;
        this.f2693b[i5] = null;
    }

    public final void B(int i5) {
        long[] jArr = this.f2692a;
        Object[] objArr = this.f2693b;
        int i6 = this.f2694c;
        s(i5);
        long[] jArr2 = this.f2692a;
        Object[] objArr2 = this.f2693b;
        int i7 = this.f2694c;
        for (int i8 = 0; i8 < i6; i8++) {
            if (((jArr[i8 >> 3] >> ((i8 & 7) << 3)) & 255) < 128) {
                Object obj = objArr[i8];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                int i9 = iHashCode ^ (iHashCode << 16);
                int iP = p(i9 >>> 7);
                long j5 = i9 & 127;
                int i10 = iP >> 3;
                int i11 = (iP & 7) << 3;
                long j6 = (jArr2[i10] & (~(255 << i11))) | (j5 << i11);
                jArr2[i10] = j6;
                jArr2[(((iP - 7) & i7) + (i7 & 7)) >> 3] = j6;
                objArr2[iP] = obj;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean C(java.util.Collection r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            java.lang.String r2 = "elements"
            v3.n.e(r1, r2)
            java.lang.Object[] r2 = r0.f2693b
            int r3 = r0.f2695d
            long[] r4 = r0.f2692a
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
            r0.A(r13)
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
            int r1 = r0.f2695d
            if (r3 == r1) goto L5d
            r1 = 1
            return r1
        L5d:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: i.n0.C(java.util.Collection):boolean");
    }

    public final boolean h(Object obj) {
        int iC = c();
        this.f2693b[o(obj)] = obj;
        return c() != iC;
    }

    public final boolean i(y0 y0Var) {
        v3.n.e(y0Var, "elements");
        int iC = c();
        v(y0Var);
        return iC != c();
    }

    public final boolean j(Iterable iterable) {
        v3.n.e(iterable, "elements");
        int iC = c();
        w(iterable);
        return iC != c();
    }

    public final void k() {
        if (this.f2694c <= 8 || Long.compare(i3.u.a(i3.u.a(this.f2695d) * 32) ^ Long.MIN_VALUE, i3.u.a(i3.u.a(this.f2694c) * 25) ^ Long.MIN_VALUE) > 0) {
            B(x0.c(this.f2694c));
        } else {
            n();
        }
    }

    public final Set l() {
        return new o0(this);
    }

    public final void m() {
        this.f2695d = 0;
        long[] jArr = this.f2692a;
        if (jArr != x0.f2688a) {
            j3.k.q(jArr, -9187201950435737472L, 0, 0, 6, null);
            long[] jArr2 = this.f2692a;
            int i5 = this.f2694c;
            int i6 = i5 >> 3;
            long j5 = 255 << ((i5 & 7) << 3);
            jArr2[i6] = (jArr2[i6] & (~j5)) | j5;
        }
        j3.k.o(this.f2693b, null, 0, this.f2694c);
        q();
    }

    public final void n() {
        long j5;
        long[] jArr = this.f2692a;
        int i5 = this.f2694c;
        Object[] objArr = this.f2693b;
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
                int iP = p(i13);
                int i14 = i13 & i5;
                int i15 = i7;
                if (((iP - i14) & i5) / 8 == ((i10 - i14) & i5) / 8) {
                    jArr[i11] = ((r7 & 127) << i12) | ((~(255 << i12)) & jArr[i11]);
                    jArr[j3.k.A(jArr)] = (jArr[i15] & j7) | Long.MIN_VALUE;
                    i10++;
                    i7 = i15;
                } else {
                    int i16 = iP >> 3;
                    long j9 = jArr[i16];
                    int i17 = (iP & 7) << 3;
                    if (((j9 >> i17) & 255) == 128) {
                        j5 = j7;
                        jArr[i16] = ((r7 & 127) << i17) | (j9 & (~(255 << i17)));
                        jArr[i11] = (jArr[i11] & (~(255 << i12))) | (128 << i12);
                        objArr[iP] = objArr[i10];
                        objArr[i10] = null;
                    } else {
                        j5 = j7;
                        jArr[i16] = ((r7 & 127) << i17) | (j9 & (~(255 << i17)));
                        Object obj2 = objArr[iP];
                        objArr[iP] = objArr[i10];
                        objArr[i10] = obj2;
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
        q();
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
            int r3 = r13.f2694c
            int r1 = r1 >>> 7
        L16:
            r1 = r1 & r3
            long[] r4 = r13.f2692a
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
            java.lang.Object[] r11 = r13.f2693b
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
            r13.A(r10)
        L71:
            return
        L72:
            int r0 = r0 + 8
            int r1 = r1 + r0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: i.n0.u(java.lang.Object):void");
    }

    public final void v(y0 y0Var) {
        v3.n.e(y0Var, "elements");
        Object[] objArr = y0Var.f2693b;
        long[] jArr = y0Var.f2692a;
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
                        x(objArr[(i5 << 3) + i7]);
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

    public final void w(Iterable iterable) {
        v3.n.e(iterable, "elements");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            x(it.next());
        }
    }

    public final void x(Object obj) {
        this.f2693b[o(obj)] = obj;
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
    public final boolean y(java.lang.Object r18) {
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
            int r5 = r0.f2694c
            int r3 = r3 >>> 7
            r3 = r3 & r5
            r6 = r2
        L1c:
            long[] r7 = r0.f2692a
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
            java.lang.Object[] r15 = r0.f2693b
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
            r0.A(r11)
        L79:
            return r2
        L7a:
            int r6 = r6 + 8
            int r3 = r3 + r6
            r3 = r3 & r5
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: i.n0.y(java.lang.Object):boolean");
    }

    public final boolean z(Iterable iterable) {
        v3.n.e(iterable, "elements");
        int iC = c();
        t(iterable);
        return iC != c();
    }

    public /* synthetic */ n0(int i5, int i6, v3.h hVar) {
        this((i6 & 1) != 0 ? 6 : i5);
    }
}
