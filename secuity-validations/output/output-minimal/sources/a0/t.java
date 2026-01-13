package a0;

import java.util.Arrays;
import v.o2;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class t {

    /* renamed from: e, reason: collision with root package name */
    public static final a f30e = new a(null);

    /* renamed from: f, reason: collision with root package name */
    public static final int f31f = 8;

    /* renamed from: g, reason: collision with root package name */
    private static final t f32g = new t(0, 0, new Object[0]);

    /* renamed from: a, reason: collision with root package name */
    private int f33a;

    /* renamed from: b, reason: collision with root package name */
    private int f34b;

    /* renamed from: c, reason: collision with root package name */
    private final c0.e f35c;

    /* renamed from: d, reason: collision with root package name */
    private Object[] f36d;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final t a() {
            return t.f32g;
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private t f37a;

        /* renamed from: b, reason: collision with root package name */
        private final int f38b;

        public b(t tVar, int i5) {
            this.f37a = tVar;
            this.f38b = i5;
        }

        public final t a() {
            return this.f37a;
        }

        public final int b() {
            return this.f38b;
        }

        public final void c(t tVar) {
            this.f37a = tVar;
        }
    }

    public t(int i5, int i6, Object[] objArr, c0.e eVar) {
        this.f33a = i5;
        this.f34b = i6;
        this.f35c = eVar;
        this.f36d = objArr;
    }

    private final t A(int i5, f fVar) {
        fVar.p(fVar.size() - 1);
        fVar.n(W(i5));
        if (this.f36d.length == 2) {
            return null;
        }
        if (this.f35c != fVar.l()) {
            return new t(0, 0, x.h(this.f36d, i5), fVar.l());
        }
        this.f36d = x.h(this.f36d, i5);
        return this;
    }

    private final t B(int i5, Object obj, Object obj2, c0.e eVar) {
        int iN = n(i5);
        if (this.f35c != eVar) {
            return new t(i5 | this.f33a, this.f34b, x.g(this.f36d, iN, obj, obj2), eVar);
        }
        this.f36d = x.g(this.f36d, iN, obj, obj2);
        this.f33a = i5 | this.f33a;
        return this;
    }

    private final t C(int i5, int i6, int i7, Object obj, Object obj2, int i8, c0.e eVar) {
        if (this.f35c != eVar) {
            return new t(this.f33a ^ i6, i6 | this.f34b, d(i5, i6, i7, obj, obj2, i8, eVar), eVar);
        }
        this.f36d = d(i5, i6, i7, obj, obj2, i8, eVar);
        this.f33a ^= i6;
        this.f34b |= i6;
        return this;
    }

    private final t F(t tVar, int i5, int i6, c0.b bVar, f fVar) {
        if (r(i5)) {
            t tVarN = N(O(i5));
            if (tVar.r(i5)) {
                return tVarN.E(tVar.N(tVar.O(i5)), i6 + 5, bVar, fVar);
            }
            if (!tVar.q(i5)) {
                return tVarN;
            }
            int iN = tVar.n(i5);
            Object objT = tVar.t(iN);
            Object objW = tVar.W(iN);
            int size = fVar.size();
            t tVarD = tVarN.D(objT != null ? objT.hashCode() : 0, objT, objW, i6 + 5, fVar);
            if (fVar.size() == size) {
                bVar.c(bVar.a() + 1);
            }
            return tVarD;
        }
        if (!tVar.r(i5)) {
            int iN2 = n(i5);
            Object objT2 = t(iN2);
            Object objW2 = W(iN2);
            int iN3 = tVar.n(i5);
            Object objT3 = tVar.t(iN3);
            return u(objT2 != null ? objT2.hashCode() : 0, objT2, objW2, objT3 != null ? objT3.hashCode() : 0, objT3, tVar.W(iN3), i6 + 5, fVar.l());
        }
        t tVarN2 = tVar.N(tVar.O(i5));
        if (!q(i5)) {
            return tVarN2;
        }
        int iN4 = n(i5);
        Object objT4 = t(iN4);
        int i7 = i6 + 5;
        if (!tVarN2.k(objT4 != null ? objT4.hashCode() : 0, objT4, i7)) {
            return tVarN2.D(objT4 != null ? objT4.hashCode() : 0, objT4, W(iN4), i7, fVar);
        }
        bVar.c(bVar.a() + 1);
        return tVarN2;
    }

    private final t I(int i5, int i6, f fVar) {
        fVar.p(fVar.size() - 1);
        fVar.n(W(i5));
        if (this.f36d.length == 2) {
            return null;
        }
        if (this.f35c != fVar.l()) {
            return new t(i6 ^ this.f33a, this.f34b, x.h(this.f36d, i5), fVar.l());
        }
        this.f36d = x.h(this.f36d, i5);
        this.f33a ^= i6;
        return this;
    }

    private final t J(int i5, int i6, c0.e eVar) {
        Object[] objArr = this.f36d;
        if (objArr.length == 1) {
            return null;
        }
        if (this.f35c != eVar) {
            return new t(this.f33a, i6 ^ this.f34b, x.i(objArr, i5), eVar);
        }
        this.f36d = x.i(objArr, i5);
        this.f34b ^= i6;
        return this;
    }

    private final t K(t tVar, t tVar2, int i5, int i6, c0.e eVar) {
        return tVar2 == null ? J(i5, i6, eVar) : (this.f35c == eVar || tVar != tVar2) ? L(i5, tVar2, eVar) : this;
    }

    private final t L(int i5, t tVar, c0.e eVar) {
        Object[] objArr = this.f36d;
        if (objArr.length == 1 && tVar.f36d.length == 2 && tVar.f34b == 0) {
            tVar.f33a = this.f34b;
            return tVar;
        }
        if (this.f35c == eVar) {
            objArr[i5] = tVar;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        v3.n.d(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i5] = tVar;
        return new t(this.f33a, this.f34b, objArrCopyOf, eVar);
    }

    private final t M(int i5, Object obj, f fVar) {
        if (this.f35c == fVar.l()) {
            this.f36d[i5 + 1] = obj;
            return this;
        }
        fVar.m(fVar.j() + 1);
        Object[] objArr = this.f36d;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        v3.n.d(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i5 + 1] = obj;
        return new t(this.f33a, this.f34b, objArrCopyOf, fVar.l());
    }

    private final t R(int i5, int i6) {
        Object[] objArr = this.f36d;
        if (objArr.length == 2) {
            return null;
        }
        return new t(i6 ^ this.f33a, this.f34b, x.h(objArr, i5));
    }

    private final t S(int i5, int i6) {
        Object[] objArr = this.f36d;
        if (objArr.length == 1) {
            return null;
        }
        return new t(this.f33a, i6 ^ this.f34b, x.i(objArr, i5));
    }

    private final t T(t tVar, t tVar2, int i5, int i6) {
        return tVar2 == null ? S(i5, i6) : tVar != tVar2 ? U(i5, i6, tVar2) : this;
    }

    private final t U(int i5, int i6, t tVar) {
        Object[] objArr = tVar.f36d;
        if (objArr.length != 2 || tVar.f34b != 0) {
            Object[] objArr2 = this.f36d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            v3.n.d(objArrCopyOf, "copyOf(...)");
            objArrCopyOf[i5] = tVar;
            return new t(this.f33a, this.f34b, objArrCopyOf);
        }
        if (this.f36d.length == 1) {
            tVar.f33a = this.f34b;
            return tVar;
        }
        return new t(this.f33a ^ i6, i6 ^ this.f34b, x.k(this.f36d, i5, n(i6), objArr[0], objArr[1]));
    }

    private final t V(int i5, Object obj) {
        Object[] objArr = this.f36d;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        v3.n.d(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i5 + 1] = obj;
        return new t(this.f33a, this.f34b, objArrCopyOf);
    }

    private final Object W(int i5) {
        return this.f36d[i5 + 1];
    }

    private final b b() {
        return new b(this, 1);
    }

    private final b c() {
        return new b(this, 0);
    }

    private final Object[] d(int i5, int i6, int i7, Object obj, Object obj2, int i8, c0.e eVar) {
        Object objT = t(i5);
        return x.j(this.f36d, i5, O(i6) + 1, u(objT != null ? objT.hashCode() : 0, objT, W(i5), i7, obj, obj2, i8 + 5, eVar));
    }

    private final int e() {
        if (this.f34b == 0) {
            return this.f36d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.f33a);
        int length = this.f36d.length;
        for (int i5 = iBitCount * 2; i5 < length; i5++) {
            iBitCount += N(i5).e();
        }
        return iBitCount;
    }

    private final boolean f(Object obj) {
        y3.d dVarN = y3.g.n(y3.g.o(0, this.f36d.length), 2);
        int iD = dVarN.d();
        int iH = dVarN.h();
        int i5 = dVarN.i();
        if ((i5 > 0 && iD <= iH) || (i5 < 0 && iH <= iD)) {
            while (!v3.n.a(obj, this.f36d[iD])) {
                if (iD != iH) {
                    iD += i5;
                }
            }
            return true;
        }
        return false;
    }

    private final Object g(Object obj) {
        y3.d dVarN = y3.g.n(y3.g.o(0, this.f36d.length), 2);
        int iD = dVarN.d();
        int iH = dVarN.h();
        int i5 = dVarN.i();
        if ((i5 <= 0 || iD > iH) && (i5 >= 0 || iH > iD)) {
            return null;
        }
        while (!v3.n.a(obj, t(iD))) {
            if (iD == iH) {
                return null;
            }
            iD += i5;
        }
        return W(iD);
    }

    private final b h(Object obj, Object obj2) {
        y3.d dVarN = y3.g.n(y3.g.o(0, this.f36d.length), 2);
        int iD = dVarN.d();
        int iH = dVarN.h();
        int i5 = dVarN.i();
        if ((i5 > 0 && iD <= iH) || (i5 < 0 && iH <= iD)) {
            while (!v3.n.a(obj, t(iD))) {
                if (iD != iH) {
                    iD += i5;
                }
            }
            if (obj2 == W(iD)) {
                return null;
            }
            Object[] objArr = this.f36d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            v3.n.d(objArrCopyOf, "copyOf(...)");
            objArrCopyOf[iD + 1] = obj2;
            return new t(0, 0, objArrCopyOf).c();
        }
        return new t(0, 0, x.g(this.f36d, 0, obj, obj2)).b();
    }

    private final t i(Object obj) {
        y3.d dVarN = y3.g.n(y3.g.o(0, this.f36d.length), 2);
        int iD = dVarN.d();
        int iH = dVarN.h();
        int i5 = dVarN.i();
        if ((i5 > 0 && iD <= iH) || (i5 < 0 && iH <= iD)) {
            while (!v3.n.a(obj, t(iD))) {
                if (iD != iH) {
                    iD += i5;
                }
            }
            return j(iD);
        }
        return this;
    }

    private final t j(int i5) {
        Object[] objArr = this.f36d;
        if (objArr.length == 2) {
            return null;
        }
        return new t(0, 0, x.h(objArr, i5));
    }

    private final boolean l(t tVar) {
        if (this == tVar) {
            return true;
        }
        if (this.f34b != tVar.f34b || this.f33a != tVar.f33a) {
            return false;
        }
        int length = this.f36d.length;
        for (int i5 = 0; i5 < length; i5++) {
            if (this.f36d[i5] != tVar.f36d[i5]) {
                return false;
            }
        }
        return true;
    }

    private final boolean r(int i5) {
        return (i5 & this.f34b) != 0;
    }

    private final t s(int i5, Object obj, Object obj2) {
        return new t(i5 | this.f33a, this.f34b, x.g(this.f36d, n(i5), obj, obj2));
    }

    private final Object t(int i5) {
        return this.f36d[i5];
    }

    private final t u(int i5, Object obj, Object obj2, int i6, Object obj3, Object obj4, int i7, c0.e eVar) {
        if (i7 > 30) {
            return new t(0, 0, new Object[]{obj, obj2, obj3, obj4}, eVar);
        }
        int iF = x.f(i5, i7);
        int iF2 = x.f(i6, i7);
        if (iF != iF2) {
            return new t((1 << iF) | (1 << iF2), 0, iF < iF2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, eVar);
        }
        return new t(0, 1 << iF, new Object[]{u(i5, obj, obj2, i6, obj3, obj4, i7 + 5, eVar)}, eVar);
    }

    private final t v(int i5, int i6, int i7, Object obj, Object obj2, int i8) {
        return new t(this.f33a ^ i6, this.f34b | i6, d(i5, i6, i7, obj, obj2, i8, null));
    }

    private final t w(Object obj, Object obj2, f fVar) {
        y3.d dVarN = y3.g.n(y3.g.o(0, this.f36d.length), 2);
        int iD = dVarN.d();
        int iH = dVarN.h();
        int i5 = dVarN.i();
        if ((i5 > 0 && iD <= iH) || (i5 < 0 && iH <= iD)) {
            while (!v3.n.a(obj, t(iD))) {
                if (iD != iH) {
                    iD += i5;
                }
            }
            fVar.n(W(iD));
            if (this.f35c == fVar.l()) {
                this.f36d[iD + 1] = obj2;
                return this;
            }
            fVar.m(fVar.j() + 1);
            Object[] objArr = this.f36d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            v3.n.d(objArrCopyOf, "copyOf(...)");
            objArrCopyOf[iD + 1] = obj2;
            return new t(0, 0, objArrCopyOf, fVar.l());
        }
        fVar.p(fVar.size() + 1);
        return new t(0, 0, x.g(this.f36d, 0, obj, obj2), fVar.l());
    }

    private final t x(t tVar, c0.b bVar, c0.e eVar) {
        c0.a.a(this.f34b == 0);
        c0.a.a(this.f33a == 0);
        c0.a.a(tVar.f34b == 0);
        c0.a.a(tVar.f33a == 0);
        Object[] objArr = this.f36d;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + tVar.f36d.length);
        v3.n.d(objArrCopyOf, "copyOf(...)");
        int length = this.f36d.length;
        y3.d dVarN = y3.g.n(y3.g.o(0, tVar.f36d.length), 2);
        int iD = dVarN.d();
        int iH = dVarN.h();
        int i5 = dVarN.i();
        if ((i5 > 0 && iD <= iH) || (i5 < 0 && iH <= iD)) {
            while (true) {
                if (f(tVar.f36d[iD])) {
                    bVar.c(bVar.a() + 1);
                } else {
                    Object[] objArr2 = tVar.f36d;
                    objArrCopyOf[length] = objArr2[iD];
                    objArrCopyOf[length + 1] = objArr2[iD + 1];
                    length += 2;
                }
                if (iD == iH) {
                    break;
                }
                iD += i5;
            }
        }
        if (length == this.f36d.length) {
            return this;
        }
        if (length == tVar.f36d.length) {
            return tVar;
        }
        if (length == objArrCopyOf.length) {
            return new t(0, 0, objArrCopyOf, eVar);
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, length);
        v3.n.d(objArrCopyOf2, "copyOf(...)");
        return new t(0, 0, objArrCopyOf2, eVar);
    }

    private final t y(Object obj, f fVar) {
        y3.d dVarN = y3.g.n(y3.g.o(0, this.f36d.length), 2);
        int iD = dVarN.d();
        int iH = dVarN.h();
        int i5 = dVarN.i();
        if ((i5 > 0 && iD <= iH) || (i5 < 0 && iH <= iD)) {
            while (!v3.n.a(obj, t(iD))) {
                if (iD != iH) {
                    iD += i5;
                }
            }
            return A(iD, fVar);
        }
        return this;
    }

    private final t z(Object obj, Object obj2, f fVar) {
        y3.d dVarN = y3.g.n(y3.g.o(0, this.f36d.length), 2);
        int iD = dVarN.d();
        int iH = dVarN.h();
        int i5 = dVarN.i();
        if ((i5 > 0 && iD <= iH) || (i5 < 0 && iH <= iD)) {
            while (true) {
                if (!v3.n.a(obj, t(iD)) || !v3.n.a(obj2, W(iD))) {
                    if (iD == iH) {
                        break;
                    }
                    iD += i5;
                } else {
                    return A(iD, fVar);
                }
            }
        }
        return this;
    }

    public final t D(int i5, Object obj, Object obj2, int i6, f fVar) {
        f fVar2;
        t tVarD;
        int iF = 1 << x.f(i5, i6);
        if (q(iF)) {
            int iN = n(iF);
            if (v3.n.a(obj, t(iN))) {
                fVar.n(W(iN));
                return W(iN) == obj2 ? this : M(iN, obj2, fVar);
            }
            fVar.p(fVar.size() + 1);
            return C(iN, iF, i5, obj, obj2, i6, fVar.l());
        }
        if (!r(iF)) {
            fVar.p(fVar.size() + 1);
            return B(iF, obj, obj2, fVar.l());
        }
        int iO = O(iF);
        t tVarN = N(iO);
        if (i6 == 30) {
            tVarD = tVarN.w(obj, obj2, fVar);
            fVar2 = fVar;
        } else {
            fVar2 = fVar;
            tVarD = tVarN.D(i5, obj, obj2, i6 + 5, fVar2);
        }
        return tVarN == tVarD ? this : L(iO, tVarD, fVar2.l());
    }

    public final t E(t tVar, int i5, c0.b bVar, f fVar) {
        if (this == tVar) {
            bVar.b(e());
            return this;
        }
        int i6 = i5;
        if (i6 > 30) {
            return x(tVar, bVar, fVar.l());
        }
        int i7 = this.f34b | tVar.f34b;
        int i8 = this.f33a;
        int i9 = tVar.f33a;
        int i10 = (i8 ^ i9) & (~i7);
        int i11 = i8 & i9;
        while (i11 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i11);
            if (v3.n.a(t(n(iLowestOneBit)), tVar.t(tVar.n(iLowestOneBit)))) {
                i10 |= iLowestOneBit;
            } else {
                i7 |= iLowestOneBit;
            }
            i11 ^= iLowestOneBit;
        }
        int i12 = 0;
        if (!((i7 & i10) == 0)) {
            o2.b("Check failed.");
        }
        t tVar2 = (v3.n.a(this.f35c, fVar.l()) && this.f33a == i10 && this.f34b == i7) ? this : new t(i10, i7, new Object[(Integer.bitCount(i10) * 2) + Integer.bitCount(i7)]);
        int i13 = i7;
        int i14 = 0;
        while (i13 != 0) {
            int iLowestOneBit2 = Integer.lowestOneBit(i13);
            Object[] objArr = tVar2.f36d;
            objArr[(objArr.length - 1) - i14] = F(tVar, iLowestOneBit2, i6, bVar, fVar);
            i14++;
            i13 ^= iLowestOneBit2;
            i6 = i5;
        }
        while (i10 != 0) {
            int iLowestOneBit3 = Integer.lowestOneBit(i10);
            int i15 = i12 * 2;
            if (tVar.q(iLowestOneBit3)) {
                int iN = tVar.n(iLowestOneBit3);
                tVar2.f36d[i15] = tVar.t(iN);
                tVar2.f36d[i15 + 1] = tVar.W(iN);
                if (q(iLowestOneBit3)) {
                    bVar.c(bVar.a() + 1);
                }
            } else {
                int iN2 = n(iLowestOneBit3);
                tVar2.f36d[i15] = t(iN2);
                tVar2.f36d[i15 + 1] = W(iN2);
            }
            i12++;
            i10 ^= iLowestOneBit3;
        }
        return l(tVar2) ? this : tVar.l(tVar2) ? tVar : tVar2;
    }

    public final t G(int i5, Object obj, int i6, f fVar) {
        int iF = 1 << x.f(i5, i6);
        if (q(iF)) {
            int iN = n(iF);
            if (v3.n.a(obj, t(iN))) {
                return I(iN, iF, fVar);
            }
        } else if (r(iF)) {
            int iO = O(iF);
            t tVarN = N(iO);
            return K(tVarN, i6 == 30 ? tVarN.y(obj, fVar) : tVarN.G(i5, obj, i6 + 5, fVar), iO, iF, fVar.l());
        }
        return this;
    }

    public final t H(int i5, Object obj, Object obj2, int i6, f fVar) {
        int iF = 1 << x.f(i5, i6);
        if (q(iF)) {
            int iN = n(iF);
            if (v3.n.a(obj, t(iN)) && v3.n.a(obj2, W(iN))) {
                return I(iN, iF, fVar);
            }
        } else if (r(iF)) {
            int iO = O(iF);
            t tVarN = N(iO);
            return K(tVarN, i6 == 30 ? tVarN.z(obj, obj2, fVar) : tVarN.H(i5, obj, obj2, i6 + 5, fVar), iO, iF, fVar.l());
        }
        return this;
    }

    public final t N(int i5) {
        Object obj = this.f36d[i5];
        v3.n.c(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (t) obj;
    }

    public final int O(int i5) {
        return (this.f36d.length - 1) - Integer.bitCount((i5 - 1) & this.f34b);
    }

    public final b P(int i5, Object obj, Object obj2, int i6) {
        b bVarP;
        int iF = 1 << x.f(i5, i6);
        if (q(iF)) {
            int iN = n(iF);
            if (!v3.n.a(obj, t(iN))) {
                return v(iN, iF, i5, obj, obj2, i6).b();
            }
            if (W(iN) == obj2) {
                return null;
            }
            return V(iN, obj2).c();
        }
        if (!r(iF)) {
            return s(iF, obj, obj2).b();
        }
        int iO = O(iF);
        t tVarN = N(iO);
        if (i6 == 30) {
            bVarP = tVarN.h(obj, obj2);
            if (bVarP == null) {
                return null;
            }
        } else {
            bVarP = tVarN.P(i5, obj, obj2, i6 + 5);
            if (bVarP == null) {
                return null;
            }
        }
        bVarP.c(U(iO, iF, bVarP.a()));
        return bVarP;
    }

    public final t Q(int i5, Object obj, int i6) {
        int iF = 1 << x.f(i5, i6);
        if (q(iF)) {
            int iN = n(iF);
            if (v3.n.a(obj, t(iN))) {
                return R(iN, iF);
            }
        } else if (r(iF)) {
            int iO = O(iF);
            t tVarN = N(iO);
            return T(tVarN, i6 == 30 ? tVarN.i(obj) : tVarN.Q(i5, obj, i6 + 5), iO, iF);
        }
        return this;
    }

    public final boolean k(int i5, Object obj, int i6) {
        int iF = 1 << x.f(i5, i6);
        if (q(iF)) {
            return v3.n.a(obj, t(n(iF)));
        }
        if (!r(iF)) {
            return false;
        }
        t tVarN = N(O(iF));
        return i6 == 30 ? tVarN.f(obj) : tVarN.k(i5, obj, i6 + 5);
    }

    public final int m() {
        return Integer.bitCount(this.f33a);
    }

    public final int n(int i5) {
        return Integer.bitCount((i5 - 1) & this.f33a) * 2;
    }

    public final Object o(int i5, Object obj, int i6) {
        int iF = 1 << x.f(i5, i6);
        if (q(iF)) {
            int iN = n(iF);
            if (v3.n.a(obj, t(iN))) {
                return W(iN);
            }
            return null;
        }
        if (!r(iF)) {
            return null;
        }
        t tVarN = N(O(iF));
        return i6 == 30 ? tVarN.g(obj) : tVarN.o(i5, obj, i6 + 5);
    }

    public final Object[] p() {
        return this.f36d;
    }

    public final boolean q(int i5) {
        return (i5 & this.f33a) != 0;
    }

    public t(int i5, int i6, Object[] objArr) {
        this(i5, i6, objArr, null);
    }
}
