package z;

import e3.l;
import f0.r;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import p3.q;
import v.n1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e extends e3.g implements Collection, q3.b {

    /* renamed from: d, reason: collision with root package name */
    public b f3829d;

    /* renamed from: e, reason: collision with root package name */
    public Object[] f3830e;

    /* renamed from: f, reason: collision with root package name */
    public Object[] f3831f;

    /* renamed from: g, reason: collision with root package name */
    public int f3832g;

    /* renamed from: h, reason: collision with root package name */
    public c0.b f3833h = new c0.b();

    /* renamed from: i, reason: collision with root package name */
    public Object[] f3834i;

    /* renamed from: j, reason: collision with root package name */
    public Object[] f3835j;

    /* renamed from: k, reason: collision with root package name */
    public int f3836k;

    public e(b bVar, Object[] objArr, Object[] objArr2, int i4) {
        this.f3829d = bVar;
        this.f3830e = objArr;
        this.f3831f = objArr2;
        this.f3832g = i4;
        this.f3834i = objArr;
        this.f3835j = objArr2;
        this.f3836k = bVar.a();
    }

    public static void d(Object[] objArr, int i4, Iterator it) {
        while (i4 < 32 && it.hasNext()) {
            objArr[i4] = it.next();
            i4++;
        }
    }

    public final Object A(Object[] objArr, int i4, int i5, int i6) {
        int i7 = this.f3836k - i4;
        if (i7 == 1) {
            Object obj = this.f3835j[0];
            q(objArr, i4, i5);
            return obj;
        }
        Object[] objArr2 = this.f3835j;
        Object obj2 = objArr2[i6];
        Object[] objArrK = k(objArr2);
        l.P(objArr2, objArrK, i6, i6 + 1, i7);
        objArrK[i7 - 1] = null;
        this.f3834i = objArr;
        this.f3835j = objArrK;
        this.f3836k = (i4 + i7) - 1;
        this.f3832g = i5;
        return obj2;
    }

    public final int B() {
        int i4 = this.f3836k;
        if (i4 <= 32) {
            return 0;
        }
        return (i4 - 1) & (-32);
    }

    public final Object[] C(Object[] objArr, int i4, int i5, Object obj, e1.a aVar) {
        int iM = o1.b.m(i5, i4);
        Object[] objArrK = k(objArr);
        if (i4 != 0) {
            Object obj2 = objArrK[iM];
            p3.g.c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrK[iM] = C((Object[]) obj2, i4 - 5, i5, obj, aVar);
            return objArrK;
        }
        if (objArrK != objArr) {
            ((AbstractList) this).modCount++;
        }
        aVar.f1112a = objArrK[iM];
        objArrK[iM] = obj;
        return objArrK;
    }

    public final void D(Collection collection, int i4, Object[] objArr, int i5, Object[][] objArr2, int i6, Object[] objArr3) {
        Object[] objArrM;
        if (i6 < 1) {
            n1.a("requires at least one nullBuffer");
        }
        Object[] objArrK = k(objArr);
        objArr2[0] = objArrK;
        int i7 = i4 & 31;
        int size = ((collection.size() + i4) - 1) & 31;
        int i8 = (i5 - i7) + size;
        if (i8 < 32) {
            l.P(objArrK, objArr3, size + 1, i7, i5);
        } else {
            int i9 = i8 - 31;
            if (i6 == 1) {
                objArrM = objArrK;
            } else {
                objArrM = m();
                i6--;
                objArr2[i6] = objArrM;
            }
            int i10 = i5 - i9;
            l.P(objArrK, objArr3, 0, i10, i5);
            l.P(objArrK, objArrM, size + 1, i7, i10);
            objArr3 = objArrM;
        }
        Iterator it = collection.iterator();
        d(objArrK, i7, it);
        for (int i11 = 1; i11 < i6; i11++) {
            Object[] objArrM2 = m();
            d(objArrM2, 0, it);
            objArr2[i11] = objArrM2;
        }
        d(objArr3, 0, it);
    }

    public final int E() {
        int i4 = this.f3836k;
        return i4 <= 32 ? i4 : i4 - ((i4 - 1) & (-32));
    }

    @Override // e3.g
    public final int a() {
        return this.f3836k;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        a.a.k(i4, a());
        if (i4 == a()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int iB = B();
        if (i4 >= iB) {
            h(this.f3834i, i4 - iB, obj);
            return;
        }
        e1.a aVar = new e1.a(null);
        Object[] objArr = this.f3834i;
        p3.g.b(objArr);
        h(g(objArr, this.f3832g, i4, obj, aVar), 0, aVar.f1112a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i4, Collection collection) {
        Collection collection2;
        e eVar;
        Object[] objArrM;
        a.a.k(i4, this.f3836k);
        if (i4 == this.f3836k) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i5 = (i4 >> 5) << 5;
        int size = ((collection.size() + (this.f3836k - i5)) - 1) / 32;
        if (size == 0) {
            int i6 = i4 & 31;
            int size2 = ((collection.size() + i4) - 1) & 31;
            Object[] objArr = this.f3835j;
            Object[] objArrK = k(objArr);
            l.P(objArr, objArrK, size2 + 1, i6, E());
            d(objArrK, i6, collection.iterator());
            this.f3835j = objArrK;
            this.f3836k = collection.size() + this.f3836k;
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int iE = E();
        int size3 = collection.size() + this.f3836k;
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i4 >= B()) {
            objArrM = m();
            collection2 = collection;
            D(collection2, i4, this.f3835j, iE, objArr2, size, objArrM);
            eVar = this;
            objArr2 = objArr2;
        } else {
            collection2 = collection;
            eVar = this;
            if (size3 > iE) {
                int i7 = size3 - iE;
                Object[] objArrL = l(i7, eVar.f3835j);
                eVar.f(collection2, i4, i7, objArr2, size, objArrL);
                objArr2 = objArr2;
                objArrM = objArrL;
            } else {
                Object[] objArr3 = eVar.f3835j;
                objArrM = m();
                int i8 = iE - size3;
                l.P(objArr3, objArrM, 0, i8, iE);
                int i9 = 32 - i8;
                Object[] objArrL2 = l(i9, eVar.f3835j);
                int i10 = size - 1;
                objArr2[i10] = objArrL2;
                eVar.f(collection2, i4, i9, objArr2, i10, objArrL2);
                collection2 = collection2;
            }
        }
        eVar.f3834i = s(eVar.f3834i, i5, objArr2);
        eVar.f3835j = objArrM;
        eVar.f3836k = collection2.size() + eVar.f3836k;
        return true;
    }

    @Override // e3.g
    public final Object b(int i4) {
        a.a.i(i4, a());
        ((AbstractList) this).modCount++;
        int iB = B();
        if (i4 >= iB) {
            return A(this.f3834i, iB, this.f3832g, i4 - iB);
        }
        e1.a aVar = new e1.a(this.f3835j[0]);
        Object[] objArr = this.f3834i;
        p3.g.b(objArr);
        A(z(objArr, this.f3832g, i4, aVar), iB, this.f3832g, 0);
        return aVar.f1112a;
    }

    public final b c() {
        b dVar;
        Object[] objArr = this.f3834i;
        if (objArr == this.f3830e && this.f3835j == this.f3831f) {
            dVar = this.f3829d;
        } else {
            this.f3833h = new c0.b();
            this.f3830e = objArr;
            Object[] objArr2 = this.f3835j;
            this.f3831f = objArr2;
            if (objArr != null) {
                dVar = new d(objArr, objArr2, this.f3836k, this.f3832g);
            } else if (objArr2.length == 0) {
                dVar = h.f3843e;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(objArr2, this.f3836k);
                p3.g.d(objArrCopyOf, "copyOf(...)");
                dVar = new h(objArrCopyOf);
            }
        }
        this.f3829d = dVar;
        return dVar;
    }

    public final int e() {
        return ((AbstractList) this).modCount;
    }

    public final void f(Collection collection, int i4, int i5, Object[][] objArr, int i6, Object[] objArr2) {
        if (this.f3834i == null) {
            throw new IllegalStateException("root is null");
        }
        int i7 = i4 >> 5;
        a aVarJ = j(B() >> 5);
        int i8 = i6;
        Object[] objArrL = objArr2;
        while (aVarJ.f3821d - 1 != i7) {
            Object[] objArr3 = (Object[]) aVarJ.previous();
            l.P(objArr3, objArrL, 0, 32 - i5, 32);
            objArrL = l(i5, objArr3);
            i8--;
            objArr[i8] = objArrL;
        }
        Object[] objArr4 = (Object[]) aVarJ.previous();
        int iB = i6 - (((B() >> 5) - 1) - i7);
        if (iB < i6) {
            objArr2 = objArr[iB];
            p3.g.b(objArr2);
        }
        D(collection, i4, objArr4, 32, objArr, iB, objArr2);
    }

    public final Object[] g(Object[] objArr, int i4, int i5, Object obj, e1.a aVar) {
        Object obj2;
        int iM = o1.b.m(i5, i4);
        if (i4 == 0) {
            aVar.f1112a = objArr[31];
            Object[] objArrK = k(objArr);
            l.P(objArr, objArrK, iM + 1, iM, 31);
            objArrK[iM] = obj;
            return objArrK;
        }
        Object[] objArrK2 = k(objArr);
        int i6 = i4 - 5;
        Object obj3 = objArrK2[iM];
        p3.g.c(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrK2[iM] = g((Object[]) obj3, i6, i5, obj, aVar);
        while (true) {
            iM++;
            if (iM >= 32 || (obj2 = objArrK2[iM]) == null) {
                break;
            }
            objArrK2[iM] = g((Object[]) obj2, i6, 0, aVar.f1112a, aVar);
        }
        return objArrK2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        Object[] objArr;
        a.a.i(i4, a());
        if (B() <= i4) {
            objArr = this.f3835j;
        } else {
            objArr = this.f3834i;
            p3.g.b(objArr);
            for (int i5 = this.f3832g; i5 > 0; i5 -= 5) {
                Object obj = objArr[o1.b.m(i4, i5)];
                p3.g.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr = (Object[]) obj;
            }
        }
        return objArr[i4 & 31];
    }

    public final void h(Object[] objArr, int i4, Object obj) {
        int iE = E();
        Object[] objArrK = k(this.f3835j);
        if (iE < 32) {
            l.P(this.f3835j, objArrK, i4 + 1, i4, iE);
            objArrK[i4] = obj;
            this.f3834i = objArr;
            this.f3835j = objArrK;
            this.f3836k++;
            return;
        }
        Object[] objArr2 = this.f3835j;
        Object obj2 = objArr2[31];
        l.P(objArr2, objArrK, i4 + 1, i4, 31);
        objArrK[i4] = obj;
        t(objArr, objArrK, n(obj2));
    }

    public final boolean i(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.f3833h;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final a j(int i4) {
        Object[] objArr = this.f3834i;
        if (objArr == null) {
            throw new IllegalStateException("Invalid root");
        }
        int iB = B() >> 5;
        a.a.k(i4, iB);
        int i5 = this.f3832g;
        return i5 == 0 ? new c(i4, objArr) : new i(objArr, i4, iB, i5 / 5);
    }

    public final Object[] k(Object[] objArr) {
        if (objArr == null) {
            return m();
        }
        if (i(objArr)) {
            return objArr;
        }
        Object[] objArrM = m();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        l.R(objArr, objArrM, 0, length, 6);
        return objArrM;
    }

    public final Object[] l(int i4, Object[] objArr) {
        if (i(objArr)) {
            l.P(objArr, objArr, i4, 0, 32 - i4);
            return objArr;
        }
        Object[] objArrM = m();
        l.P(objArr, objArrM, i4, 0, 32 - i4);
        return objArrM;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i4) {
        a.a.k(i4, this.f3836k);
        return new g(this, i4);
    }

    public final Object[] m() {
        Object[] objArr = new Object[33];
        objArr[32] = this.f3833h;
        return objArr;
    }

    public final Object[] n(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.f3833h;
        return objArr;
    }

    public final Object[] o(Object[] objArr, int i4, int i5) {
        if (i5 < 0) {
            n1.a("shift should be positive");
        }
        if (i5 == 0) {
            return objArr;
        }
        int iM = o1.b.m(i4, i5);
        Object obj = objArr[iM];
        p3.g.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object objO = o((Object[]) obj, i4, i5 - 5);
        if (iM < 31) {
            int i6 = iM + 1;
            if (objArr[i6] != null) {
                if (i(objArr)) {
                    Arrays.fill(objArr, i6, 32, (Object) null);
                }
                Object[] objArrM = m();
                l.P(objArr, objArrM, 0, 0, i6);
                objArr = objArrM;
            }
        }
        if (objO == objArr[iM]) {
            return objArr;
        }
        Object[] objArrK = k(objArr);
        objArrK[iM] = objO;
        return objArrK;
    }

    public final Object[] p(Object[] objArr, int i4, int i5, e1.a aVar) {
        Object[] objArrP;
        int iM = o1.b.m(i5 - 1, i4);
        if (i4 == 5) {
            aVar.f1112a = objArr[iM];
            objArrP = null;
        } else {
            Object obj = objArr[iM];
            p3.g.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrP = p((Object[]) obj, i4 - 5, i5, aVar);
        }
        if (objArrP == null && iM == 0) {
            return null;
        }
        Object[] objArrK = k(objArr);
        objArrK[iM] = objArrP;
        return objArrK;
    }

    public final void q(Object[] objArr, int i4, int i5) {
        if (i5 == 0) {
            this.f3834i = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.f3835j = objArr;
            this.f3836k = i4;
            this.f3832g = i5;
            return;
        }
        e1.a aVar = new e1.a(null);
        p3.g.b(objArr);
        Object[] objArrP = p(objArr, i5, i4, aVar);
        p3.g.b(objArrP);
        Object obj = aVar.f1112a;
        p3.g.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        this.f3835j = (Object[]) obj;
        this.f3836k = i4;
        if (objArrP[1] == null) {
            this.f3834i = (Object[]) objArrP[0];
            this.f3832g = i5 - 5;
        } else {
            this.f3834i = objArrP;
            this.f3832g = i5;
        }
    }

    public final Object[] r(Object[] objArr, int i4, int i5, Iterator it) {
        if (!it.hasNext()) {
            n1.a("invalid buffersIterator");
        }
        if (!(i5 >= 0)) {
            n1.a("negative shift");
        }
        if (i5 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrK = k(objArr);
        int iM = o1.b.m(i4, i5);
        int i6 = i5 - 5;
        objArrK[iM] = r((Object[]) objArrK[iM], i4, i6, it);
        while (true) {
            iM++;
            if (iM >= 32 || !it.hasNext()) {
                break;
            }
            objArrK[iM] = r((Object[]) objArrK[iM], 0, i6, it);
        }
        return objArrK;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        return y(new r(2, collection));
    }

    public final Object[] s(Object[] objArr, int i4, Object[][] objArr2) {
        e3.b bVarD = q.d(objArr2);
        int i5 = i4 >> 5;
        int i6 = this.f3832g;
        Object[] objArrR = i5 < (1 << i6) ? r(objArr, i4, i6, bVarD) : k(objArr);
        while (bVarD.hasNext()) {
            this.f3832g += 5;
            objArrR = n(objArrR);
            int i7 = this.f3832g;
            r(objArrR, 1 << i7, i7, bVarD);
        }
        return objArrR;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        a.a.i(i4, a());
        if (B() > i4) {
            e1.a aVar = new e1.a(null);
            Object[] objArr = this.f3834i;
            p3.g.b(objArr);
            this.f3834i = C(objArr, this.f3832g, i4, obj, aVar);
            return aVar.f1112a;
        }
        Object[] objArrK = k(this.f3835j);
        if (objArrK != this.f3835j) {
            ((AbstractList) this).modCount++;
        }
        int i5 = i4 & 31;
        Object obj2 = objArrK[i5];
        objArrK[i5] = obj;
        this.f3835j = objArrK;
        return obj2;
    }

    public final void t(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i4 = this.f3836k;
        int i5 = i4 >> 5;
        int i6 = this.f3832g;
        if (i5 > (1 << i6)) {
            this.f3834i = u(this.f3832g + 5, n(objArr), objArr2);
            this.f3835j = objArr3;
            this.f3832g += 5;
            this.f3836k++;
            return;
        }
        if (objArr == null) {
            this.f3834i = objArr2;
            this.f3835j = objArr3;
            this.f3836k = i4 + 1;
        } else {
            this.f3834i = u(i6, objArr, objArr2);
            this.f3835j = objArr3;
            this.f3836k++;
        }
    }

    public final Object[] u(int i4, Object[] objArr, Object[] objArr2) {
        int iM = o1.b.m(a() - 1, i4);
        Object[] objArrK = k(objArr);
        if (i4 == 5) {
            objArrK[iM] = objArr2;
            return objArrK;
        }
        objArrK[iM] = u(i4 - 5, (Object[]) objArrK[iM], objArr2);
        return objArrK;
    }

    public final int v(o3.c cVar, Object[] objArr, int i4, int i5, e1.a aVar, ArrayList arrayList, ArrayList arrayList2) {
        if (i(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = aVar.f1112a;
        p3.g.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) obj;
        Object[] objArrM = objArr2;
        for (int i6 = 0; i6 < i4; i6++) {
            Object obj2 = objArr[i6];
            if (!((Boolean) cVar.h(obj2)).booleanValue()) {
                if (i5 == 32) {
                    objArrM = !arrayList.isEmpty() ? (Object[]) arrayList.remove(arrayList.size() - 1) : m();
                    i5 = 0;
                }
                objArrM[i5] = obj2;
                i5++;
            }
        }
        aVar.f1112a = objArrM;
        if (objArr2 != objArrM) {
            arrayList2.add(objArr2);
        }
        return i5;
    }

    public final int w(o3.c cVar, Object[] objArr, int i4, e1.a aVar) {
        Object[] objArrK = objArr;
        int i5 = i4;
        boolean z4 = false;
        for (int i6 = 0; i6 < i4; i6++) {
            Object obj = objArr[i6];
            if (((Boolean) cVar.h(obj)).booleanValue()) {
                if (!z4) {
                    objArrK = k(objArr);
                    z4 = true;
                    i5 = i6;
                }
            } else if (z4) {
                objArrK[i5] = obj;
                i5++;
            }
        }
        aVar.f1112a = objArrK;
        return i5;
    }

    public final int x(o3.c cVar, int i4, e1.a aVar) {
        int iW = w(cVar, this.f3835j, i4, aVar);
        if (iW == i4) {
            return i4;
        }
        Object obj = aVar.f1112a;
        p3.g.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, iW, i4, (Object) null);
        this.f3835j = objArr;
        this.f3836k -= i4 - iW;
        return iW;
    }

    public final boolean y(o3.c cVar) {
        Object[] objArrR;
        int i4;
        o3.c cVar2 = cVar;
        int iE = E();
        Object[] objArrO = null;
        e1.a aVar = new e1.a(null);
        boolean z4 = false;
        if (this.f3834i != null) {
            a aVarJ = j(0);
            int iW = 32;
            while (iW == 32 && aVarJ.hasNext()) {
                iW = w(cVar2, (Object[]) aVarJ.next(), 32, aVar);
            }
            if (iW == 32) {
                int iX = x(cVar2, iE, aVar);
                if (iX == 0) {
                    q(this.f3834i, this.f3836k, this.f3832g);
                }
                if (iX != iE) {
                }
            } else {
                int i5 = (aVarJ.f3821d - 1) << 5;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int iV = iW;
                while (aVarJ.hasNext()) {
                    iV = v(cVar2, (Object[]) aVarJ.next(), 32, iV, aVar, arrayList2, arrayList);
                    cVar2 = cVar;
                }
                int iV2 = v(cVar, this.f3835j, iE, iV, aVar, arrayList2, arrayList);
                Object obj = aVar.f1112a;
                p3.g.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                Object[] objArr = (Object[]) obj;
                Arrays.fill(objArr, iV2, 32, (Object) null);
                if (arrayList.isEmpty()) {
                    objArrR = this.f3834i;
                    p3.g.b(objArrR);
                } else {
                    objArrR = r(this.f3834i, i5, this.f3832g, arrayList.iterator());
                }
                int size = i5 + (arrayList.size() << 5);
                if ((size & 31) != 0) {
                    n1.a("invalid size");
                }
                if (size == 0) {
                    this.f3832g = 0;
                } else {
                    int i6 = size - 1;
                    while (true) {
                        i4 = this.f3832g;
                        if ((i6 >> i4) != 0) {
                            break;
                        }
                        this.f3832g = i4 - 5;
                        Object[] objArr2 = objArrR[0];
                        p3.g.c(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                        objArrR = objArr2;
                    }
                    objArrO = o(objArrR, i6, i4);
                }
                this.f3834i = objArrO;
                this.f3835j = objArr;
                this.f3836k = size + iV2;
            }
            z4 = true;
        } else if (x(cVar2, iE, aVar) != iE) {
            z4 = true;
        }
        if (z4) {
            ((AbstractList) this).modCount++;
        }
        return z4;
    }

    public final Object[] z(Object[] objArr, int i4, int i5, e1.a aVar) {
        int iM = o1.b.m(i5, i4);
        if (i4 == 0) {
            Object obj = objArr[iM];
            Object[] objArrK = k(objArr);
            l.P(objArr, objArrK, iM, iM + 1, 32);
            objArrK[31] = aVar.f1112a;
            aVar.f1112a = obj;
            return objArrK;
        }
        int iM2 = objArr[31] == null ? o1.b.m(B() - 1, i4) : 31;
        Object[] objArrK2 = k(objArr);
        int i6 = i4 - 5;
        int i7 = iM + 1;
        if (i7 <= iM2) {
            while (true) {
                Object obj2 = objArrK2[iM2];
                p3.g.c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrK2[iM2] = z((Object[]) obj2, i6, 0, aVar);
                if (iM2 == i7) {
                    break;
                }
                iM2--;
            }
        }
        Object obj3 = objArrK2[iM];
        p3.g.c(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrK2[iM] = z((Object[]) obj3, i6, i5, aVar);
        return objArrK2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int iE = E();
        if (iE < 32) {
            Object[] objArrK = k(this.f3835j);
            objArrK[iE] = obj;
            this.f3835j = objArrK;
            this.f3836k = a() + 1;
        } else {
            t(this.f3834i, this.f3835j, n(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iE = E();
        Iterator it = collection.iterator();
        if (32 - iE >= collection.size()) {
            Object[] objArrK = k(this.f3835j);
            d(objArrK, iE, it);
            this.f3835j = objArrK;
            this.f3836k = collection.size() + this.f3836k;
            return true;
        }
        int size = ((collection.size() + iE) - 1) / 32;
        Object[][] objArr = new Object[size][];
        Object[] objArrK2 = k(this.f3835j);
        d(objArrK2, iE, it);
        objArr[0] = objArrK2;
        for (int i4 = 1; i4 < size; i4++) {
            Object[] objArrM = m();
            d(objArrM, 0, it);
            objArr[i4] = objArrM;
        }
        this.f3834i = s(this.f3834i, B(), objArr);
        Object[] objArrM2 = m();
        d(objArrM2, 0, it);
        this.f3835j = objArrM2;
        this.f3836k = collection.size() + this.f3836k;
        return true;
    }
}
