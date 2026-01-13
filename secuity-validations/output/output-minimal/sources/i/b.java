package i;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b implements Collection, Set, w3.b, w3.e {

    /* renamed from: m, reason: collision with root package name */
    private int[] f2527m;

    /* renamed from: n, reason: collision with root package name */
    private Object[] f2528n;

    /* renamed from: o, reason: collision with root package name */
    private int f2529o;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private final class a extends h {
        public a() {
            super(b.this.i());
        }

        @Override // i.h
        protected Object b(int i5) {
            return b.this.n(i5);
        }

        @Override // i.h
        protected void c(int i5) {
            b.this.j(i5);
        }
    }

    public b() {
        this(0, 1, null);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        int i5;
        int iC;
        int i6 = i();
        if (obj == null) {
            iC = d.d(this);
            i5 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i5 = iHashCode;
            iC = d.c(this, obj, iHashCode);
        }
        if (iC >= 0) {
            return false;
        }
        int i7 = ~iC;
        if (i6 >= d().length) {
            int i8 = 8;
            if (i6 >= 8) {
                i8 = (i6 >> 1) + i6;
            } else if (i6 < 4) {
                i8 = 4;
            }
            int[] iArrD = d();
            Object[] objArrC = c();
            d.a(this, i8);
            if (i6 != i()) {
                throw new ConcurrentModificationException();
            }
            if (!(d().length == 0)) {
                j3.k.i(iArrD, d(), 0, 0, iArrD.length, 6, null);
                j3.k.k(objArrC, c(), 0, 0, objArrC.length, 6, null);
            }
        }
        if (i7 < i6) {
            int i9 = i7 + 1;
            j3.k.e(d(), d(), i9, i7, i6);
            j3.k.g(c(), c(), i9, i7, i6);
        }
        if (i6 != i() || i7 >= d().length) {
            throw new ConcurrentModificationException();
        }
        d()[i7] = i5;
        c()[i7] = obj;
        m(i() + 1);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection collection) {
        v3.n.e(collection, "elements");
        b(i() + collection.size());
        Iterator it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    public final void b(int i5) {
        int i6 = i();
        if (d().length < i5) {
            int[] iArrD = d();
            Object[] objArrC = c();
            d.a(this, i5);
            if (i() > 0) {
                j3.k.i(iArrD, d(), 0, 0, i(), 6, null);
                j3.k.k(objArrC, c(), 0, 0, i(), 6, null);
            }
        }
        if (i() != i6) {
            throw new ConcurrentModificationException();
        }
    }

    public final Object[] c() {
        return this.f2528n;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        if (i() != 0) {
            l(j.a.f2833a);
            k(j.a.f2835c);
            m(0);
        }
        if (i() != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        v3.n.e(collection, "elements");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final int[] d() {
        return this.f2527m;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || size() != ((Set) obj).size()) {
            return false;
        }
        try {
            int i5 = i();
            for (int i6 = 0; i6 < i5; i6++) {
                if (!((Set) obj).contains(n(i6))) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public int h() {
        return this.f2529o;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArrD = d();
        int i5 = i();
        int i6 = 0;
        for (int i7 = 0; i7 < i5; i7++) {
            i6 += iArrD[i7];
        }
        return i6;
    }

    public final int i() {
        return this.f2529o;
    }

    public final int indexOf(Object obj) {
        return obj == null ? d.d(this) : d.c(this, obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return i() <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new a();
    }

    public final Object j(int i5) {
        int i6;
        Object[] objArr;
        int i7 = i();
        Object obj = c()[i5];
        if (i7 <= 1) {
            clear();
            return obj;
        }
        int i8 = i7 - 1;
        if (d().length <= 8 || i() >= d().length / 3) {
            if (i5 < i8) {
                int i9 = i5 + 1;
                j3.k.e(d(), d(), i5, i9, i7);
                j3.k.g(c(), c(), i5, i9, i7);
            }
            c()[i8] = null;
        } else {
            int i10 = i() > 8 ? i() + (i() >> 1) : 8;
            int[] iArrD = d();
            Object[] objArrC = c();
            d.a(this, i10);
            if (i5 > 0) {
                j3.k.i(iArrD, d(), 0, 0, i5, 6, null);
                objArr = objArrC;
                j3.k.k(objArr, c(), 0, 0, i5, 6, null);
                i6 = i5;
            } else {
                i6 = i5;
                objArr = objArrC;
            }
            if (i6 < i8) {
                int i11 = i6 + 1;
                j3.k.e(iArrD, d(), i6, i11, i7);
                j3.k.g(objArr, c(), i6, i11, i7);
            }
        }
        if (i7 != i()) {
            throw new ConcurrentModificationException();
        }
        m(i8);
        return obj;
    }

    public final void k(Object[] objArr) {
        v3.n.e(objArr, "<set-?>");
        this.f2528n = objArr;
    }

    public final void l(int[] iArr) {
        v3.n.e(iArr, "<set-?>");
        this.f2527m = iArr;
    }

    public final void m(int i5) {
        this.f2529o = i5;
    }

    public final Object n(int i5) {
        return c()[i5];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        j(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        v3.n.e(collection, "elements");
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        v3.n.e(collection, "elements");
        boolean z4 = false;
        for (int i5 = i() - 1; -1 < i5; i5--) {
            if (!j3.q.D(collection, c()[i5])) {
                j(i5);
                z4 = true;
            }
        }
        return z4;
    }

    @Override // java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return h();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return j3.k.l(this.f2528n, 0, this.f2529o);
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i() * 14);
        sb.append('{');
        int i5 = i();
        for (int i6 = 0; i6 < i5; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            Object objN = n(i6);
            if (objN != this) {
                sb.append(objN);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        v3.n.d(string, "toString(...)");
        return string;
    }

    public b(int i5) {
        this.f2527m = j.a.f2833a;
        this.f2528n = j.a.f2835c;
        if (i5 > 0) {
            d.a(this, i5);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        v3.n.e(objArr, "array");
        Object[] objArrA = c.a(objArr, this.f2529o);
        j3.k.g(this.f2528n, objArrA, 0, 0, this.f2529o);
        v3.n.b(objArrA);
        return objArrA;
    }

    public /* synthetic */ b(int i5, int i6, v3.h hVar) {
        this((i6 & 1) != 0 ? 0 : i5);
    }
}
