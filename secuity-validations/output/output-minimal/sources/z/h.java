package z;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import v.o2;
import y.e;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class h extends j3.e implements e.a {

    /* renamed from: m, reason: collision with root package name */
    private y.e f6224m;

    /* renamed from: n, reason: collision with root package name */
    private Object[] f6225n;

    /* renamed from: o, reason: collision with root package name */
    private Object[] f6226o;

    /* renamed from: p, reason: collision with root package name */
    private int f6227p;

    /* renamed from: q, reason: collision with root package name */
    private c0.e f6228q = new c0.e();

    /* renamed from: r, reason: collision with root package name */
    private Object[] f6229r;

    /* renamed from: s, reason: collision with root package name */
    private Object[] f6230s;

    /* renamed from: t, reason: collision with root package name */
    private int f6231t;

    public h(y.e eVar, Object[] objArr, Object[] objArr2, int i5) {
        this.f6224m = eVar;
        this.f6225n = objArr;
        this.f6226o = objArr2;
        this.f6227p = i5;
        this.f6229r = this.f6225n;
        this.f6230s = this.f6226o;
        this.f6231t = this.f6224m.size();
    }

    private final Object[] A(Object[] objArr, int i5, Object[][] objArr2) {
        Iterator itA = v3.c.a(objArr2);
        int i6 = i5 >> 5;
        int i7 = this.f6227p;
        Object[] objArrZ = i6 < (1 << i7) ? z(objArr, i5, i7, itA) : s(objArr);
        while (itA.hasNext()) {
            this.f6227p += 5;
            objArrZ = v(objArrZ);
            int i8 = this.f6227p;
            z(objArrZ, 1 << i8, i8, itA);
        }
        return objArrZ;
    }

    private final void B(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int size = size() >> 5;
        int i5 = this.f6227p;
        if (size > (1 << i5)) {
            this.f6229r = C(v(objArr), objArr2, this.f6227p + 5);
            this.f6230s = objArr3;
            this.f6227p += 5;
            this.f6231t = size() + 1;
            return;
        }
        if (objArr == null) {
            this.f6229r = objArr2;
            this.f6230s = objArr3;
            this.f6231t = size() + 1;
        } else {
            this.f6229r = C(objArr, objArr2, i5);
            this.f6230s = objArr3;
            this.f6231t = size() + 1;
        }
    }

    private final Object[] C(Object[] objArr, Object[] objArr2, int i5) {
        int iA = n.a(size() - 1, i5);
        Object[] objArrS = s(objArr);
        if (i5 == 5) {
            objArrS[iA] = objArr2;
            return objArrS;
        }
        objArrS[iA] = C((Object[]) objArrS[iA], objArr2, i5 - 5);
        return objArrS;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int D(u3.l lVar, Object[] objArr, int i5, int i6, e eVar, List list, List list2) {
        if (q(objArr)) {
            list.add(objArr);
        }
        Object objA = eVar.a();
        v3.n.c(objA, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) objA;
        Object[] objArrU = objArr2;
        for (int i7 = 0; i7 < i5; i7++) {
            Object obj = objArr[i7];
            if (!((Boolean) lVar.i(obj)).booleanValue()) {
                if (i6 == 32) {
                    objArrU = !list.isEmpty() ? (Object[]) list.remove(list.size() - 1) : u();
                    i6 = 0;
                }
                objArrU[i6] = obj;
                i6++;
            }
        }
        eVar.b(objArrU);
        if (objArr2 != eVar.a()) {
            list2.add(objArr2);
        }
        return i6;
    }

    private final int E(u3.l lVar, Object[] objArr, int i5, e eVar) {
        Object[] objArrS = objArr;
        int i6 = i5;
        boolean z4 = false;
        for (int i7 = 0; i7 < i5; i7++) {
            Object obj = objArr[i7];
            if (((Boolean) lVar.i(obj)).booleanValue()) {
                if (!z4) {
                    objArrS = s(objArr);
                    z4 = true;
                    i6 = i7;
                }
            } else if (z4) {
                objArrS[i6] = obj;
                i6++;
            }
        }
        eVar.b(objArrS);
        return i6;
    }

    private final boolean F(u3.l lVar) {
        Object[] objArrZ;
        int iQ = Q();
        e eVar = new e(null);
        if (this.f6229r == null) {
            return H(lVar, iQ, eVar) != iQ;
        }
        ListIterator listIteratorR = r(0);
        int iE = 32;
        while (iE == 32 && listIteratorR.hasNext()) {
            iE = E(lVar, (Object[]) listIteratorR.next(), 32, eVar);
        }
        if (iE == 32) {
            c0.a.a(!listIteratorR.hasNext());
            int iH = H(lVar, iQ, eVar);
            if (iH == 0) {
                y(this.f6229r, size(), this.f6227p);
            }
            return iH != iQ;
        }
        int iPreviousIndex = listIteratorR.previousIndex() << 5;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int iD = iE;
        while (listIteratorR.hasNext()) {
            iD = D(lVar, (Object[]) listIteratorR.next(), 32, iD, eVar, arrayList2, arrayList);
        }
        int iD2 = D(lVar, this.f6230s, iQ, iD, eVar, arrayList2, arrayList);
        Object objA = eVar.a();
        v3.n.c(objA, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) objA;
        j3.k.o(objArr, null, iD2, 32);
        if (arrayList.isEmpty()) {
            objArrZ = this.f6229r;
            v3.n.b(objArrZ);
        } else {
            objArrZ = z(this.f6229r, iPreviousIndex, this.f6227p, arrayList.iterator());
        }
        int size = iPreviousIndex + (arrayList.size() << 5);
        this.f6229r = L(objArrZ, size);
        this.f6230s = objArr;
        this.f6231t = size + iD2;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean G(Collection collection, Object obj) {
        return collection.contains(obj);
    }

    private final int H(u3.l lVar, int i5, e eVar) {
        int iE = E(lVar, this.f6230s, i5, eVar);
        if (iE == i5) {
            c0.a.a(eVar.a() == this.f6230s);
            return i5;
        }
        Object objA = eVar.a();
        v3.n.c(objA, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) objA;
        j3.k.o(objArr, null, iE, i5);
        this.f6230s = objArr;
        this.f6231t = size() - (i5 - iE);
        return iE;
    }

    private final Object[] J(Object[] objArr, int i5, int i6, e eVar) {
        int iA = n.a(i6, i5);
        if (i5 == 0) {
            Object obj = objArr[iA];
            Object[] objArrG = j3.k.g(objArr, s(objArr), iA, iA + 1, 32);
            objArrG[31] = eVar.a();
            eVar.b(obj);
            return objArrG;
        }
        int iA2 = objArr[31] == null ? n.a(M() - 1, i5) : 31;
        Object[] objArrS = s(objArr);
        int i7 = i5 - 5;
        int i8 = iA + 1;
        if (i8 <= iA2) {
            while (true) {
                Object obj2 = objArrS[iA2];
                v3.n.c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrS[iA2] = J((Object[]) obj2, i7, 0, eVar);
                if (iA2 == i8) {
                    break;
                }
                iA2--;
            }
        }
        Object obj3 = objArrS[iA];
        v3.n.c(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrS[iA] = J((Object[]) obj3, i7, i6, eVar);
        return objArrS;
    }

    private final Object K(Object[] objArr, int i5, int i6, int i7) {
        int size = size() - i5;
        c0.a.a(i7 < size);
        if (size == 1) {
            Object obj = this.f6230s[0];
            y(objArr, i5, i6);
            return obj;
        }
        Object[] objArr2 = this.f6230s;
        Object obj2 = objArr2[i7];
        Object[] objArrG = j3.k.g(objArr2, s(objArr2), i7, i7 + 1, size);
        objArrG[size - 1] = null;
        this.f6229r = objArr;
        this.f6230s = objArrG;
        this.f6231t = (i5 + size) - 1;
        this.f6227p = i6;
        return obj2;
    }

    private final Object[] L(Object[] objArr, int i5) {
        if (!((i5 & 31) == 0)) {
            o2.a("invalid size");
        }
        if (i5 == 0) {
            this.f6227p = 0;
            return null;
        }
        int i6 = i5 - 1;
        while (true) {
            int i7 = this.f6227p;
            if ((i6 >> i7) != 0) {
                return w(objArr, i6, i7);
            }
            this.f6227p = i7 - 5;
            Object[] objArr2 = objArr[0];
            v3.n.c(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr = objArr2;
        }
    }

    private final int M() {
        if (size() <= 32) {
            return 0;
        }
        return n.d(size());
    }

    private final Object[] N(Object[] objArr, int i5, int i6, Object obj, e eVar) {
        int iA = n.a(i6, i5);
        Object[] objArrS = s(objArr);
        if (i5 != 0) {
            Object obj2 = objArrS[iA];
            v3.n.c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrS[iA] = N((Object[]) obj2, i5 - 5, i6, obj, eVar);
            return objArrS;
        }
        if (objArrS != objArr) {
            ((AbstractList) this).modCount++;
        }
        eVar.b(objArrS[iA]);
        objArrS[iA] = obj;
        return objArrS;
    }

    private final Object[] O(int i5, int i6, Object[][] objArr, int i7, Object[] objArr2) {
        if (this.f6229r == null) {
            throw new IllegalStateException("root is null");
        }
        ListIterator listIteratorR = r(M() >> 5);
        while (listIteratorR.previousIndex() != i5) {
            Object[] objArr3 = (Object[]) listIteratorR.previous();
            j3.k.g(objArr3, objArr2, 0, 32 - i6, 32);
            objArr2 = t(objArr3, i6);
            i7--;
            objArr[i7] = objArr2;
        }
        return (Object[]) listIteratorR.previous();
    }

    private final void P(Collection collection, int i5, Object[] objArr, int i6, Object[][] objArr2, int i7, Object[] objArr3) {
        Object[] objArrU;
        if (!(i7 >= 1)) {
            o2.a("requires at least one nullBuffer");
        }
        Object[] objArrS = s(objArr);
        objArr2[0] = objArrS;
        int i8 = i5 & 31;
        int size = ((i5 + collection.size()) - 1) & 31;
        int i9 = (i6 - i8) + size;
        if (i9 < 32) {
            j3.k.g(objArrS, objArr3, size + 1, i8, i6);
        } else {
            int i10 = i9 - 31;
            if (i7 == 1) {
                objArrU = objArrS;
            } else {
                objArrU = u();
                i7--;
                objArr2[i7] = objArrU;
            }
            int i11 = i6 - i10;
            j3.k.g(objArrS, objArr3, 0, i11, i6);
            j3.k.g(objArrS, objArrU, size + 1, i8, i11);
            objArr3 = objArrU;
        }
        Iterator it = collection.iterator();
        i(objArrS, i8, it);
        for (int i12 = 1; i12 < i7; i12++) {
            objArr2[i12] = i(u(), 0, it);
        }
        i(objArr3, 0, it);
    }

    private final int Q() {
        return R(size());
    }

    private final int R(int i5) {
        return i5 <= 32 ? i5 : i5 - n.d(i5);
    }

    private final Object[] h(int i5) {
        if (M() <= i5) {
            return this.f6230s;
        }
        Object[] objArr = this.f6229r;
        v3.n.b(objArr);
        for (int i6 = this.f6227p; i6 > 0; i6 -= 5) {
            Object[] objArr2 = objArr[n.a(i5, i6)];
            v3.n.c(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr = objArr2;
        }
        return objArr;
    }

    private final Object[] i(Object[] objArr, int i5, Iterator it) {
        while (i5 < 32 && it.hasNext()) {
            objArr[i5] = it.next();
            i5++;
        }
        return objArr;
    }

    private final void n(Collection collection, int i5, int i6, Object[][] objArr, int i7, Object[] objArr2) {
        Object[] objArr3;
        if (this.f6229r == null) {
            throw new IllegalStateException("root is null");
        }
        int i8 = i5 >> 5;
        Object[] objArrO = O(i8, i6, objArr, i7, objArr2);
        int iM = i7 - (((M() >> 5) - 1) - i8);
        if (iM < i7) {
            Object[] objArr4 = objArr[iM];
            v3.n.b(objArr4);
            objArr3 = objArr4;
        } else {
            objArr3 = objArr2;
        }
        P(collection, i5, objArrO, 32, objArr, iM, objArr3);
    }

    private final Object[] o(Object[] objArr, int i5, int i6, Object obj, e eVar) {
        Object obj2;
        int iA = n.a(i6, i5);
        if (i5 == 0) {
            eVar.b(objArr[31]);
            Object[] objArrG = j3.k.g(objArr, s(objArr), iA + 1, iA, 31);
            objArrG[iA] = obj;
            return objArrG;
        }
        Object[] objArrS = s(objArr);
        int i7 = i5 - 5;
        Object obj3 = objArrS[iA];
        v3.n.c(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrS[iA] = o((Object[]) obj3, i7, i6, obj, eVar);
        while (true) {
            iA++;
            if (iA >= 32 || (obj2 = objArrS[iA]) == null) {
                break;
            }
            v3.n.c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrS[iA] = o((Object[]) obj2, i7, 0, eVar.a(), eVar);
        }
        return objArrS;
    }

    private final void p(Object[] objArr, int i5, Object obj) {
        int iQ = Q();
        Object[] objArrS = s(this.f6230s);
        if (iQ < 32) {
            j3.k.g(this.f6230s, objArrS, i5 + 1, i5, iQ);
            objArrS[i5] = obj;
            this.f6229r = objArr;
            this.f6230s = objArrS;
            this.f6231t = size() + 1;
            return;
        }
        Object[] objArr2 = this.f6230s;
        Object obj2 = objArr2[31];
        j3.k.g(objArr2, objArrS, i5 + 1, i5, 31);
        objArrS[i5] = obj;
        B(objArr, objArrS, v(obj2));
    }

    private final boolean q(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.f6228q;
    }

    private final ListIterator r(int i5) {
        Object[] objArr = this.f6229r;
        if (objArr == null) {
            throw new IllegalStateException("Invalid root");
        }
        int iM = M() >> 5;
        c0.d.b(i5, iM);
        int i6 = this.f6227p;
        return i6 == 0 ? new k(objArr, i5) : new m(objArr, i5, iM, i6 / 5);
    }

    private final Object[] s(Object[] objArr) {
        return objArr == null ? u() : q(objArr) ? objArr : j3.k.k(objArr, u(), 0, 0, y3.g.h(objArr.length, 32), 6, null);
    }

    private final Object[] t(Object[] objArr, int i5) {
        return q(objArr) ? j3.k.g(objArr, objArr, i5, 0, 32 - i5) : j3.k.g(objArr, u(), i5, 0, 32 - i5);
    }

    private final Object[] u() {
        Object[] objArr = new Object[33];
        objArr[32] = this.f6228q;
        return objArr;
    }

    private final Object[] v(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.f6228q;
        return objArr;
    }

    private final Object[] w(Object[] objArr, int i5, int i6) {
        if (!(i6 >= 0)) {
            o2.a("shift should be positive");
        }
        if (i6 == 0) {
            return objArr;
        }
        int iA = n.a(i5, i6);
        Object obj = objArr[iA];
        v3.n.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object objW = w((Object[]) obj, i5, i6 - 5);
        if (iA < 31) {
            int i7 = iA + 1;
            if (objArr[i7] != null) {
                if (q(objArr)) {
                    j3.k.o(objArr, null, i7, 32);
                }
                objArr = j3.k.g(objArr, u(), 0, 0, i7);
            }
        }
        if (objW == objArr[iA]) {
            return objArr;
        }
        Object[] objArrS = s(objArr);
        objArrS[iA] = objW;
        return objArrS;
    }

    private final Object[] x(Object[] objArr, int i5, int i6, e eVar) {
        Object[] objArrX;
        int iA = n.a(i6 - 1, i5);
        if (i5 == 5) {
            eVar.b(objArr[iA]);
            objArrX = null;
        } else {
            Object obj = objArr[iA];
            v3.n.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrX = x((Object[]) obj, i5 - 5, i6, eVar);
        }
        if (objArrX == null && iA == 0) {
            return null;
        }
        Object[] objArrS = s(objArr);
        objArrS[iA] = objArrX;
        return objArrS;
    }

    private final void y(Object[] objArr, int i5, int i6) {
        if (i6 == 0) {
            this.f6229r = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.f6230s = objArr;
            this.f6231t = i5;
            this.f6227p = i6;
            return;
        }
        e eVar = new e(null);
        v3.n.b(objArr);
        Object[] objArrX = x(objArr, i6, i5, eVar);
        v3.n.b(objArrX);
        Object objA = eVar.a();
        v3.n.c(objA, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        this.f6230s = (Object[]) objA;
        this.f6231t = i5;
        if (objArrX[1] == null) {
            this.f6229r = (Object[]) objArrX[0];
            this.f6227p = i6 - 5;
        } else {
            this.f6229r = objArrX;
            this.f6227p = i6;
        }
    }

    private final Object[] z(Object[] objArr, int i5, int i6, Iterator it) {
        if (!it.hasNext()) {
            o2.a("invalid buffersIterator");
        }
        if (!(i6 >= 0)) {
            o2.a("negative shift");
        }
        if (i6 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrS = s(objArr);
        int iA = n.a(i5, i6);
        int i7 = i6 - 5;
        objArrS[iA] = z((Object[]) objArrS[iA], i5, i7, it);
        while (true) {
            iA++;
            if (iA >= 32 || !it.hasNext()) {
                break;
            }
            objArrS[iA] = z((Object[]) objArrS[iA], 0, i7, it);
        }
        return objArrS;
    }

    public final boolean I(u3.l lVar) {
        boolean zF = F(lVar);
        if (zF) {
            ((AbstractList) this).modCount++;
        }
        return zF;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int iQ = Q();
        if (iQ < 32) {
            Object[] objArrS = s(this.f6230s);
            objArrS[iQ] = obj;
            this.f6230s = objArrS;
            this.f6231t = size() + 1;
        } else {
            B(this.f6229r, this.f6230s, v(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iQ = Q();
        Iterator it = collection.iterator();
        if (32 - iQ >= collection.size()) {
            this.f6230s = i(s(this.f6230s), iQ, it);
            this.f6231t = size() + collection.size();
        } else {
            int size = ((collection.size() + iQ) - 1) / 32;
            Object[][] objArr = new Object[size][];
            objArr[0] = i(s(this.f6230s), iQ, it);
            for (int i5 = 1; i5 < size; i5++) {
                objArr[i5] = i(u(), 0, it);
            }
            this.f6229r = A(this.f6229r, M(), objArr);
            this.f6230s = i(u(), 0, it);
            this.f6231t = size() + collection.size();
        }
        return true;
    }

    @Override // j3.e
    public int b() {
        return this.f6231t;
    }

    @Override // y.e.a
    public y.e build() {
        y.e fVar;
        if (this.f6229r == this.f6225n && this.f6230s == this.f6226o) {
            fVar = this.f6224m;
        } else {
            this.f6228q = new c0.e();
            Object[] objArr = this.f6229r;
            this.f6225n = objArr;
            Object[] objArr2 = this.f6230s;
            this.f6226o = objArr2;
            if (objArr != null) {
                Object[] objArr3 = this.f6229r;
                v3.n.b(objArr3);
                fVar = new f(objArr3, this.f6230s, size(), this.f6227p);
            } else if (objArr2.length == 0) {
                fVar = n.b();
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(this.f6230s, size());
                v3.n.d(objArrCopyOf, "copyOf(...)");
                fVar = new l(objArrCopyOf);
            }
        }
        this.f6224m = fVar;
        return fVar;
    }

    @Override // j3.e
    public Object c(int i5) {
        c0.d.a(i5, size());
        ((AbstractList) this).modCount++;
        int iM = M();
        if (i5 >= iM) {
            return K(this.f6229r, iM, this.f6227p, i5 - iM);
        }
        e eVar = new e(this.f6230s[0]);
        Object[] objArr = this.f6229r;
        v3.n.b(objArr);
        K(J(objArr, this.f6227p, i5, eVar), iM, this.f6227p, 0);
        return eVar.a();
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i5) {
        c0.d.a(i5, size());
        return h(i5)[i5 & 31];
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator();
    }

    public final int j() {
        return ((AbstractList) this).modCount;
    }

    public final Object[] k() {
        return this.f6229r;
    }

    public final int l() {
        return this.f6227p;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    public final Object[] m() {
        return this.f6230s;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(final Collection collection) {
        return I(new u3.l() { // from class: z.g
            @Override // u3.l
            public final Object i(Object obj) {
                return Boolean.valueOf(h.G(collection, obj));
            }
        });
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i5, Object obj) {
        c0.d.a(i5, size());
        if (M() > i5) {
            e eVar = new e(null);
            Object[] objArr = this.f6229r;
            v3.n.b(objArr);
            this.f6229r = N(objArr, this.f6227p, i5, obj, eVar);
            return eVar.a();
        }
        Object[] objArrS = s(this.f6230s);
        if (objArrS != this.f6230s) {
            ((AbstractList) this).modCount++;
        }
        int i6 = i5 & 31;
        Object obj2 = objArrS[i6];
        objArrS[i6] = obj;
        this.f6230s = objArrS;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i5) {
        c0.d.b(i5, size());
        return new j(this, i5);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i5, Object obj) {
        c0.d.b(i5, size());
        if (i5 == size()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int iM = M();
        if (i5 >= iM) {
            p(this.f6229r, i5 - iM, obj);
            return;
        }
        e eVar = new e(null);
        Object[] objArr = this.f6229r;
        v3.n.b(objArr);
        p(o(objArr, this.f6227p, i5, obj, eVar), 0, eVar.a());
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i5, Collection collection) {
        h hVar;
        Collection collection2;
        Object[] objArrG;
        Object[][] objArr;
        c0.d.b(i5, size());
        if (i5 == size()) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i6 = (i5 >> 5) << 5;
        int size = (((size() - i6) + collection.size()) - 1) / 32;
        if (size == 0) {
            c0.a.a(i5 >= M());
            int i7 = i5 & 31;
            int size2 = ((i5 + collection.size()) - 1) & 31;
            Object[] objArr2 = this.f6230s;
            Object[] objArrG2 = j3.k.g(objArr2, s(objArr2), size2 + 1, i7, Q());
            i(objArrG2, i7, collection.iterator());
            this.f6230s = objArrG2;
            this.f6231t = size() + collection.size();
            return true;
        }
        Object[][] objArr3 = new Object[size][];
        int iQ = Q();
        int iR = R(size() + collection.size());
        if (i5 >= M()) {
            objArrG = u();
            objArr = objArr3;
            hVar = this;
            collection2 = collection;
            hVar.P(collection2, i5, this.f6230s, iQ, objArr, size, objArrG);
        } else {
            hVar = this;
            collection2 = collection;
            if (iR > iQ) {
                int i8 = iR - iQ;
                Object[] objArrT = t(hVar.f6230s, i8);
                hVar.n(collection2, i5, i8, objArr3, size, objArrT);
                objArr = objArr3;
                objArrG = objArrT;
            } else {
                int i9 = iQ - iR;
                objArrG = j3.k.g(hVar.f6230s, u(), 0, i9, iQ);
                int i10 = 32 - i9;
                Object[] objArrT2 = t(hVar.f6230s, i10);
                int i11 = size - 1;
                objArr3[i11] = objArrT2;
                hVar.n(collection2, i5, i10, objArr3, i11, objArrT2);
                collection2 = collection2;
                objArr = objArr3;
                hVar = hVar;
            }
        }
        hVar.f6229r = A(hVar.f6229r, i6, objArr);
        hVar.f6230s = objArrG;
        hVar.f6231t = size() + collection2.size();
        return true;
    }
}
