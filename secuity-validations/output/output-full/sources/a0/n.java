package a0;

import java.util.Arrays;
import v.n1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: e, reason: collision with root package name */
    public static final n f25e = new n(0, 0, new Object[0], null);

    /* renamed from: a, reason: collision with root package name */
    public int f26a;

    /* renamed from: b, reason: collision with root package name */
    public int f27b;

    /* renamed from: c, reason: collision with root package name */
    public final c0.b f28c;

    /* renamed from: d, reason: collision with root package name */
    public Object[] f29d;

    public n(int i4, int i5, Object[] objArr, c0.b bVar) {
        this.f26a = i4;
        this.f27b = i5;
        this.f28c = bVar;
        this.f29d = objArr;
    }

    public static n j(int i4, Object obj, Object obj2, int i5, Object obj3, Object obj4, int i6, c0.b bVar) {
        if (i6 > 30) {
            return new n(0, 0, new Object[]{obj, obj2, obj3, obj4}, bVar);
        }
        int iV = a.a.v(i4, i6);
        int iV2 = a.a.v(i5, i6);
        if (iV != iV2) {
            return new n((1 << iV) | (1 << iV2), 0, iV < iV2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, bVar);
        }
        return new n(0, 1 << iV, new Object[]{j(i4, obj, obj2, i5, obj3, obj4, i6 + 5, bVar)}, bVar);
    }

    public final Object[] a(int i4, int i5, int i6, Object obj, Object obj2, int i7, c0.b bVar) {
        Object obj3 = this.f29d[i4];
        n nVarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, x(i4), i6, obj, obj2, i7 + 5, bVar);
        int iT = t(i5);
        int i8 = iT + 1;
        Object[] objArr = this.f29d;
        Object[] objArr2 = new Object[objArr.length - 1];
        e3.l.R(objArr, objArr2, 0, i4, 6);
        e3.l.P(objArr, objArr2, i4, i4 + 2, i8);
        objArr2[iT - 1] = nVarJ;
        e3.l.P(objArr, objArr2, iT, i8, objArr.length);
        return objArr2;
    }

    public final int b() {
        if (this.f27b == 0) {
            return this.f29d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.f26a);
        int length = this.f29d.length;
        for (int i4 = iBitCount * 2; i4 < length; i4++) {
            iBitCount += s(i4).b();
        }
        return iBitCount;
    }

    public final boolean c(Object obj) {
        s3.b bVarZ = o.d.z(o.d.A(0, this.f29d.length));
        int i4 = bVarZ.f2871d;
        int i5 = bVarZ.f2872e;
        int i6 = bVarZ.f2873f;
        if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
            while (!p3.g.a(obj, this.f29d[i4])) {
                if (i4 != i5) {
                    i4 += i6;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean d(int i4, int i5, Object obj) {
        int iV = 1 << a.a.v(i4, i5);
        if (h(iV)) {
            return p3.g.a(obj, this.f29d[f(iV)]);
        }
        if (!i(iV)) {
            return false;
        }
        n nVarS = s(t(iV));
        return i5 == 30 ? nVarS.c(obj) : nVarS.d(i4, i5 + 5, obj);
    }

    public final boolean e(n nVar) {
        if (this == nVar) {
            return true;
        }
        if (this.f27b == nVar.f27b && this.f26a == nVar.f26a) {
            int length = this.f29d.length;
            for (int i4 = 0; i4 < length; i4++) {
                if (this.f29d[i4] == nVar.f29d[i4]) {
                }
            }
            return true;
        }
        return false;
    }

    public final int f(int i4) {
        return Integer.bitCount((i4 - 1) & this.f26a) * 2;
    }

    public final Object g(int i4, int i5, Object obj) {
        int iV = 1 << a.a.v(i4, i5);
        if (h(iV)) {
            int iF = f(iV);
            if (p3.g.a(obj, this.f29d[iF])) {
                return x(iF);
            }
            return null;
        }
        if (!i(iV)) {
            return null;
        }
        n nVarS = s(t(iV));
        if (i5 != 30) {
            return nVarS.g(i4, i5 + 5, obj);
        }
        s3.b bVarZ = o.d.z(o.d.A(0, nVarS.f29d.length));
        int i6 = bVarZ.f2871d;
        int i7 = bVarZ.f2872e;
        int i8 = bVarZ.f2873f;
        if ((i8 <= 0 || i6 > i7) && (i8 >= 0 || i7 > i6)) {
            return null;
        }
        while (!p3.g.a(obj, nVarS.f29d[i6])) {
            if (i6 == i7) {
                return null;
            }
            i6 += i8;
        }
        return nVarS.x(i6);
    }

    public final boolean h(int i4) {
        return (i4 & this.f26a) != 0;
    }

    public final boolean i(int i4) {
        return (i4 & this.f27b) != 0;
    }

    public final n k(int i4, d0.i iVar) {
        iVar.e(iVar.f1029h - 1);
        iVar.f1027f = x(i4);
        Object[] objArr = this.f29d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f28c != iVar.f1025d) {
            return new n(0, 0, a.a.f(i4, objArr), iVar.f1025d);
        }
        this.f29d = a.a.f(i4, objArr);
        return this;
    }

    public final n l(int i4, Object obj, Object obj2, int i5, d0.i iVar) {
        d0.i iVar2;
        n nVarL;
        int iV = 1 << a.a.v(i4, i5);
        boolean zH = h(iV);
        c0.b bVar = this.f28c;
        if (zH) {
            int iF = f(iV);
            if (!p3.g.a(obj, this.f29d[iF])) {
                iVar.e(iVar.f1029h + 1);
                c0.b bVar2 = iVar.f1025d;
                if (bVar != bVar2) {
                    return new n(this.f26a ^ iV, this.f27b | iV, a(iF, iV, i4, obj, obj2, i5, bVar2), bVar2);
                }
                this.f29d = a(iF, iV, i4, obj, obj2, i5, bVar2);
                this.f26a ^= iV;
                this.f27b |= iV;
                return this;
            }
            iVar.f1027f = x(iF);
            if (x(iF) == obj2) {
                return this;
            }
            if (bVar == iVar.f1025d) {
                this.f29d[iF + 1] = obj2;
                return this;
            }
            iVar.f1028g++;
            Object[] objArr = this.f29d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            p3.g.d(objArrCopyOf, "copyOf(...)");
            objArrCopyOf[iF + 1] = obj2;
            return new n(this.f26a, this.f27b, objArrCopyOf, iVar.f1025d);
        }
        if (!i(iV)) {
            iVar.e(iVar.f1029h + 1);
            c0.b bVar3 = iVar.f1025d;
            int iF2 = f(iV);
            if (bVar != bVar3) {
                return new n(this.f26a | iV, this.f27b, a.a.e(this.f29d, iF2, obj, obj2), bVar3);
            }
            this.f29d = a.a.e(this.f29d, iF2, obj, obj2);
            this.f26a |= iV;
            return this;
        }
        int iT = t(iV);
        n nVarS = s(iT);
        if (i5 == 30) {
            s3.b bVarZ = o.d.z(o.d.A(0, nVarS.f29d.length));
            int i6 = bVarZ.f2871d;
            int i7 = bVarZ.f2872e;
            int i8 = bVarZ.f2873f;
            if ((i8 <= 0 || i6 > i7) && (i8 >= 0 || i7 > i6)) {
                iVar.e(iVar.f1029h + 1);
                nVarL = new n(0, 0, a.a.e(nVarS.f29d, 0, obj, obj2), iVar.f1025d);
                iVar2 = iVar;
            } else {
                while (!p3.g.a(obj, nVarS.f29d[i6])) {
                    if (i6 == i7) {
                        iVar.e(iVar.f1029h + 1);
                        nVarL = new n(0, 0, a.a.e(nVarS.f29d, 0, obj, obj2), iVar.f1025d);
                        break;
                    }
                    i6 += i8;
                }
                iVar.f1027f = nVarS.x(i6);
                if (nVarS.f28c == iVar.f1025d) {
                    nVarS.f29d[i6 + 1] = obj2;
                    nVarL = nVarS;
                } else {
                    iVar.f1028g++;
                    Object[] objArr2 = nVarS.f29d;
                    Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                    p3.g.d(objArrCopyOf2, "copyOf(...)");
                    objArrCopyOf2[i6 + 1] = obj2;
                    nVarL = new n(0, 0, objArrCopyOf2, iVar.f1025d);
                }
                iVar2 = iVar;
            }
        } else {
            iVar2 = iVar;
            nVarL = nVarS.l(i4, obj, obj2, i5 + 5, iVar2);
        }
        return nVarS == nVarL ? this : r(iT, nVarL, iVar2.f1025d);
    }

    public final n m(n nVar, int i4, c0.a aVar, d0.i iVar) {
        Object[] objArr;
        n nVarJ;
        if (this == nVar) {
            aVar.f642a += b();
            return this;
        }
        int i5 = 0;
        if (i4 > 30) {
            c0.b bVar = iVar.f1025d;
            int i6 = nVar.f27b;
            Object[] objArr2 = this.f29d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length + nVar.f29d.length);
            p3.g.d(objArrCopyOf, "copyOf(...)");
            int length = this.f29d.length;
            s3.b bVarZ = o.d.z(o.d.A(0, nVar.f29d.length));
            int i7 = bVarZ.f2871d;
            int i8 = bVarZ.f2872e;
            int i9 = bVarZ.f2873f;
            if ((i9 > 0 && i7 <= i8) || (i9 < 0 && i8 <= i7)) {
                while (true) {
                    if (c(nVar.f29d[i7])) {
                        aVar.f642a++;
                    } else {
                        Object[] objArr3 = nVar.f29d;
                        objArrCopyOf[length] = objArr3[i7];
                        objArrCopyOf[length + 1] = objArr3[i7 + 1];
                        length += 2;
                    }
                    if (i7 == i8) {
                        break;
                    }
                    i7 += i9;
                }
            }
            if (length != this.f29d.length) {
                if (length == nVar.f29d.length) {
                    return nVar;
                }
                if (length == objArrCopyOf.length) {
                    return new n(0, 0, objArrCopyOf, bVar);
                }
                Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, length);
                p3.g.d(objArrCopyOf2, "copyOf(...)");
                return new n(0, 0, objArrCopyOf2, bVar);
            }
        } else {
            int i10 = this.f27b | nVar.f27b;
            int i11 = this.f26a;
            int i12 = nVar.f26a;
            int i13 = (i11 ^ i12) & (~i10);
            int i14 = i11 & i12;
            int i15 = i13;
            while (i14 != 0) {
                int iLowestOneBit = Integer.lowestOneBit(i14);
                if (p3.g.a(this.f29d[f(iLowestOneBit)], nVar.f29d[nVar.f(iLowestOneBit)])) {
                    i15 |= iLowestOneBit;
                } else {
                    i10 |= iLowestOneBit;
                }
                i14 ^= iLowestOneBit;
            }
            if ((i10 & i15) != 0) {
                n1.b("Check failed.");
            }
            n nVar2 = (p3.g.a(this.f28c, iVar.f1025d) && this.f26a == i15 && this.f27b == i10) ? this : new n(i15, i10, new Object[Integer.bitCount(i10) + (Integer.bitCount(i15) * 2)], null);
            int i16 = i10;
            int i17 = 0;
            while (i16 != 0) {
                int iLowestOneBit2 = Integer.lowestOneBit(i16);
                Object[] objArr4 = nVar2.f29d;
                int length2 = (objArr4.length - 1) - i17;
                if (i(iLowestOneBit2)) {
                    nVarJ = s(t(iLowestOneBit2));
                    if (nVar.i(iLowestOneBit2)) {
                        nVarJ = nVarJ.m(nVar.s(nVar.t(iLowestOneBit2)), i4 + 5, aVar, iVar);
                        objArr = objArr4;
                    } else if (nVar.h(iLowestOneBit2)) {
                        int iF = nVar.f(iLowestOneBit2);
                        Object obj = nVar.f29d[iF];
                        Object objX = nVar.x(iF);
                        int i18 = iVar.f1029h;
                        objArr = objArr4;
                        nVarJ = nVarJ.l(obj != null ? obj.hashCode() : i5, obj, objX, i4 + 5, iVar);
                        if (iVar.f1029h == i18) {
                            aVar.f642a++;
                        }
                    } else {
                        objArr = objArr4;
                    }
                } else {
                    objArr = objArr4;
                    if (nVar.i(iLowestOneBit2)) {
                        n nVarS = nVar.s(nVar.t(iLowestOneBit2));
                        if (h(iLowestOneBit2)) {
                            int iF2 = f(iLowestOneBit2);
                            Object obj2 = this.f29d[iF2];
                            int i19 = i4 + 5;
                            if (nVarS.d(obj2 != null ? obj2.hashCode() : 0, i19, obj2)) {
                                aVar.f642a++;
                                nVarJ = nVarS;
                            } else {
                                nVarJ = nVarS.l(obj2 != null ? obj2.hashCode() : 0, obj2, x(iF2), i19, iVar);
                            }
                        } else {
                            nVarJ = nVarS;
                        }
                    } else {
                        int iF3 = f(iLowestOneBit2);
                        Object obj3 = this.f29d[iF3];
                        Object objX2 = x(iF3);
                        int iF4 = nVar.f(iLowestOneBit2);
                        Object obj4 = nVar.f29d[iF4];
                        nVarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, objX2, obj4 != null ? obj4.hashCode() : 0, obj4, nVar.x(iF4), i4 + 5, iVar.f1025d);
                    }
                }
                objArr[length2] = nVarJ;
                i17++;
                i16 ^= iLowestOneBit2;
                i5 = 0;
            }
            int i20 = 0;
            while (i15 != 0) {
                int iLowestOneBit3 = Integer.lowestOneBit(i15);
                int i21 = i20 * 2;
                if (nVar.h(iLowestOneBit3)) {
                    int iF5 = nVar.f(iLowestOneBit3);
                    Object[] objArr5 = nVar2.f29d;
                    objArr5[i21] = nVar.f29d[iF5];
                    objArr5[i21 + 1] = nVar.x(iF5);
                    if (h(iLowestOneBit3)) {
                        aVar.f642a++;
                    }
                } else {
                    int iF6 = f(iLowestOneBit3);
                    Object[] objArr6 = nVar2.f29d;
                    objArr6[i21] = this.f29d[iF6];
                    objArr6[i21 + 1] = x(iF6);
                }
                i20++;
                i15 ^= iLowestOneBit3;
            }
            if (!e(nVar2)) {
                return nVar.e(nVar2) ? nVar : nVar2;
            }
        }
        return this;
    }

    public final n n(int i4, Object obj, int i5, d0.i iVar) {
        n nVarN;
        int iV = 1 << a.a.v(i4, i5);
        if (h(iV)) {
            int iF = f(iV);
            if (p3.g.a(obj, this.f29d[iF])) {
                return p(iF, iV, iVar);
            }
        } else if (i(iV)) {
            int iT = t(iV);
            n nVarS = s(iT);
            if (i5 == 30) {
                s3.b bVarZ = o.d.z(o.d.A(0, nVarS.f29d.length));
                int i6 = bVarZ.f2871d;
                int i7 = bVarZ.f2872e;
                int i8 = bVarZ.f2873f;
                if ((i8 <= 0 || i6 > i7) && (i8 >= 0 || i7 > i6)) {
                    nVarN = nVarS;
                    break;
                }
                while (!p3.g.a(obj, nVarS.f29d[i6])) {
                    if (i6 == i7) {
                        nVarN = nVarS;
                        break;
                    }
                    i6 += i8;
                }
                nVarN = nVarS.k(i6, iVar);
            } else {
                nVarN = nVarS.n(i4, obj, i5 + 5, iVar);
            }
            return q(nVarS, nVarN, iT, iV, iVar.f1025d);
        }
        return this;
    }

    public final n o(int i4, Object obj, Object obj2, int i5, d0.i iVar) {
        n nVar;
        n nVarO;
        int iV = 1 << a.a.v(i4, i5);
        if (h(iV)) {
            int iF = f(iV);
            if (p3.g.a(obj, this.f29d[iF]) && p3.g.a(obj2, x(iF))) {
                return p(iF, iV, iVar);
            }
        } else if (i(iV)) {
            int iT = t(iV);
            n nVarS = s(iT);
            if (i5 == 30) {
                s3.b bVarZ = o.d.z(o.d.A(0, nVarS.f29d.length));
                int i6 = bVarZ.f2871d;
                int i7 = bVarZ.f2872e;
                int i8 = bVarZ.f2873f;
                if ((i8 <= 0 || i6 > i7) && (i8 >= 0 || i7 > i6)) {
                    nVarO = nVarS;
                    nVar = nVarS;
                } else {
                    while (true) {
                        if (!p3.g.a(obj, nVarS.f29d[i6]) || !p3.g.a(obj2, nVarS.x(i6))) {
                            if (i6 == i7) {
                                break;
                            }
                            i6 += i8;
                        } else {
                            nVarO = nVarS.k(i6, iVar);
                            break;
                        }
                    }
                    nVarO = nVarS;
                    nVar = nVarS;
                }
            } else {
                nVar = nVarS;
                nVarO = nVar.o(i4, obj, obj2, i5 + 5, iVar);
            }
            return q(nVar, nVarO, iT, iV, iVar.f1025d);
        }
        return this;
    }

    public final n p(int i4, int i5, d0.i iVar) {
        iVar.e(iVar.f1029h - 1);
        iVar.f1027f = x(i4);
        Object[] objArr = this.f29d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f28c != iVar.f1025d) {
            return new n(i5 ^ this.f26a, this.f27b, a.a.f(i4, objArr), iVar.f1025d);
        }
        this.f29d = a.a.f(i4, objArr);
        this.f26a ^= i5;
        return this;
    }

    public final n q(n nVar, n nVar2, int i4, int i5, c0.b bVar) {
        c0.b bVar2 = this.f28c;
        if (nVar2 != null) {
            return (bVar2 == bVar || nVar != nVar2) ? r(i4, nVar2, bVar) : this;
        }
        Object[] objArr = this.f29d;
        if (objArr.length == 1) {
            return null;
        }
        if (bVar2 != bVar) {
            return new n(this.f26a, i5 ^ this.f27b, a.a.g(i4, objArr), bVar);
        }
        this.f29d = a.a.g(i4, objArr);
        this.f27b ^= i5;
        return this;
    }

    public final n r(int i4, n nVar, c0.b bVar) {
        Object[] objArr = this.f29d;
        if (objArr.length == 1 && nVar.f29d.length == 2 && nVar.f27b == 0) {
            nVar.f26a = this.f27b;
            return nVar;
        }
        if (this.f28c == bVar) {
            objArr[i4] = nVar;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        p3.g.d(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i4] = nVar;
        return new n(this.f26a, this.f27b, objArrCopyOf, bVar);
    }

    public final n s(int i4) {
        Object obj = this.f29d[i4];
        p3.g.c(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (n) obj;
    }

    public final int t(int i4) {
        return (this.f29d.length - 1) - Integer.bitCount((i4 - 1) & this.f27b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d0, code lost:
    
        if (r14 != null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d9, code lost:
    
        if (r14 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00dc, code lost:
    
        r14.f24b = w(r12, r4, (a0.n) r14.f24b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e6, code lost:
    
        return r14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final a0.m u(int r12, int r13, java.lang.Object r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a0.n.u(int, int, java.lang.Object, java.lang.Object):a0.m");
    }

    public final n v(int i4, int i5, Object obj) {
        n nVarV;
        int iV = 1 << a.a.v(i4, i5);
        if (h(iV)) {
            int iF = f(iV);
            if (p3.g.a(obj, this.f29d[iF])) {
                Object[] objArr = this.f29d;
                if (objArr.length != 2) {
                    return new n(this.f26a ^ iV, this.f27b, a.a.f(iF, objArr), null);
                }
                return null;
            }
            return this;
        }
        if (i(iV)) {
            int iT = t(iV);
            n nVarS = s(iT);
            if (i5 == 30) {
                s3.b bVarZ = o.d.z(o.d.A(0, nVarS.f29d.length));
                int i6 = bVarZ.f2871d;
                int i7 = bVarZ.f2872e;
                int i8 = bVarZ.f2873f;
                if ((i8 > 0 && i6 <= i7) || (i8 < 0 && i7 <= i6)) {
                    while (!p3.g.a(obj, nVarS.f29d[i6])) {
                        if (i6 != i7) {
                            i6 += i8;
                        }
                    }
                    Object[] objArr2 = nVarS.f29d;
                    nVarV = objArr2.length == 2 ? null : new n(0, 0, a.a.f(i6, objArr2), null);
                }
                nVarV = nVarS;
                break;
            }
            nVarV = nVarS.v(i4, i5 + 5, obj);
            if (nVarV == null) {
                Object[] objArr3 = this.f29d;
                if (objArr3.length != 1) {
                    return new n(this.f26a, iV ^ this.f27b, a.a.g(iT, objArr3), null);
                }
                return null;
            }
            if (nVarS != nVarV) {
                return w(iT, iV, nVarV);
            }
        }
        return this;
    }

    public final n w(int i4, int i5, n nVar) {
        Object[] objArr = nVar.f29d;
        if (objArr.length != 2 || nVar.f27b != 0) {
            Object[] objArr2 = this.f29d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            p3.g.d(objArrCopyOf, "copyOf(...)");
            objArrCopyOf[i4] = nVar;
            return new n(this.f26a, this.f27b, objArrCopyOf, null);
        }
        if (this.f29d.length == 1) {
            nVar.f26a = this.f27b;
            return nVar;
        }
        int iF = f(i5);
        Object[] objArr3 = this.f29d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        p3.g.d(objArrCopyOf2, "copyOf(...)");
        e3.l.P(objArrCopyOf2, objArrCopyOf2, i4 + 2, i4 + 1, objArr3.length);
        e3.l.P(objArrCopyOf2, objArrCopyOf2, iF + 2, iF, i4);
        objArrCopyOf2[iF] = obj;
        objArrCopyOf2[iF + 1] = obj2;
        return new n(this.f26a ^ i5, i5 ^ this.f27b, objArrCopyOf2, null);
    }

    public final Object x(int i4) {
        return this.f29d[i4 + 1];
    }
}
