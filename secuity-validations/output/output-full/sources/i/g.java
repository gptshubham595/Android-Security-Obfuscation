package i;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class g implements Collection, Set, q3.b, q3.d {

    /* renamed from: d, reason: collision with root package name */
    public int[] f1505d = j.a.f1761a;

    /* renamed from: e, reason: collision with root package name */
    public Object[] f1506e = j.a.f1763c;

    /* renamed from: f, reason: collision with root package name */
    public int f1507f;

    public final Object a(int i4) {
        int i5 = this.f1507f;
        Object[] objArr = this.f1506e;
        Object obj = objArr[i4];
        if (i5 <= 1) {
            clear();
            return obj;
        }
        int i6 = i5 - 1;
        int[] iArr = this.f1505d;
        if (iArr.length <= 8 || i5 >= iArr.length / 3) {
            if (i4 < i6) {
                int i7 = i4 + 1;
                e3.l.N(iArr, iArr, i4, i7, i5);
                Object[] objArr2 = this.f1506e;
                e3.l.P(objArr2, objArr2, i4, i7, i5);
            }
            this.f1506e[i6] = null;
        } else {
            int i8 = i5 > 8 ? i5 + (i5 >> 1) : 8;
            int[] iArr2 = new int[i8];
            this.f1505d = iArr2;
            this.f1506e = new Object[i8];
            if (i4 > 0) {
                e3.l.Q(iArr, iArr2, 0, i4, 6);
                e3.l.R(objArr, this.f1506e, 0, i4, 6);
            }
            if (i4 < i6) {
                int i9 = i4 + 1;
                e3.l.N(iArr, this.f1505d, i4, i9, i5);
                e3.l.P(objArr, this.f1506e, i4, i9, i5);
            }
        }
        if (i5 != this.f1507f) {
            throw new ConcurrentModificationException();
        }
        this.f1507f = i6;
        return obj;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i4;
        int iA;
        int i5 = this.f1507f;
        if (obj == null) {
            iA = q.a(this, null, 0);
            i4 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i4 = iHashCode;
            iA = q.a(this, obj, iHashCode);
        }
        if (iA >= 0) {
            return false;
        }
        int i6 = ~iA;
        int[] iArr = this.f1505d;
        if (i5 >= iArr.length) {
            int i7 = 8;
            if (i5 >= 8) {
                i7 = (i5 >> 1) + i5;
            } else if (i5 < 4) {
                i7 = 4;
            }
            Object[] objArr = this.f1506e;
            int[] iArr2 = new int[i7];
            this.f1505d = iArr2;
            this.f1506e = new Object[i7];
            if (i5 != this.f1507f) {
                throw new ConcurrentModificationException();
            }
            if (iArr2.length != 0) {
                e3.l.Q(iArr, iArr2, 0, iArr.length, 6);
                e3.l.R(objArr, this.f1506e, 0, objArr.length, 6);
            }
        }
        if (i6 < i5) {
            int[] iArr3 = this.f1505d;
            int i8 = i6 + 1;
            e3.l.N(iArr3, iArr3, i8, i6, i5);
            Object[] objArr2 = this.f1506e;
            e3.l.P(objArr2, objArr2, i8, i6, i5);
        }
        int i9 = this.f1507f;
        if (i5 == i9) {
            int[] iArr4 = this.f1505d;
            if (i6 < iArr4.length) {
                iArr4[i6] = i4;
                this.f1506e[i6] = obj;
                this.f1507f = i9 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        p3.g.e(collection, "elements");
        int size = collection.size() + this.f1507f;
        int i4 = this.f1507f;
        int[] iArr = this.f1505d;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.f1506e;
            int[] iArr2 = new int[size];
            this.f1505d = iArr2;
            this.f1506e = new Object[size];
            if (i4 > 0) {
                e3.l.Q(iArr, iArr2, 0, i4, 6);
                e3.l.R(objArr, this.f1506e, 0, this.f1507f, 6);
            }
        }
        if (this.f1507f != i4) {
            throw new ConcurrentModificationException();
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.f1507f != 0) {
            this.f1505d = j.a.f1761a;
            this.f1506e = j.a.f1763c;
            this.f1507f = 0;
        }
        if (this.f1507f != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? q.a(this, null, 0) : q.a(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        p3.g.e(collection, "elements");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || this.f1507f != ((Set) obj).size()) {
            return false;
        }
        try {
            int i4 = this.f1507f;
            for (int i5 = 0; i5 < i4; i5++) {
                if (!((Set) obj).contains(this.f1506e[i5])) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f1505d;
        int i4 = this.f1507f;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            i5 += iArr[i6];
        }
        return i5;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f1507f <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new b(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iA = obj == null ? q.a(this, null, 0) : q.a(this, obj, obj.hashCode());
        if (iA < 0) {
            return false;
        }
        a(iA);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        p3.g.e(collection, "elements");
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        p3.g.e(collection, "elements");
        boolean z4 = false;
        for (int i4 = this.f1507f - 1; -1 < i4; i4--) {
            if (!e3.m.Y(collection, this.f1506e[i4])) {
                a(i4);
                z4 = true;
            }
        }
        return z4;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f1507f;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return e3.l.S(this.f1506e, 0, this.f1507f);
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f1507f * 14);
        sb.append('{');
        int i4 = this.f1507f;
        for (int i5 = 0; i5 < i4; i5++) {
            if (i5 > 0) {
                sb.append(", ");
            }
            Object obj = this.f1506e[i5];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        p3.g.d(string, "toString(...)");
        return string;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        p3.g.e(objArr, "array");
        int i4 = this.f1507f;
        if (objArr.length < i4) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i4);
        } else if (objArr.length > i4) {
            objArr[i4] = null;
        }
        e3.l.P(this.f1506e, objArr, 0, 0, this.f1507f);
        return objArr;
    }
}
