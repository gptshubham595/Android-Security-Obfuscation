package f0;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import v.n1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class f0 implements List, q3.b {

    /* renamed from: d, reason: collision with root package name */
    public final u f1164d;

    /* renamed from: e, reason: collision with root package name */
    public final int f1165e;

    /* renamed from: f, reason: collision with root package name */
    public int f1166f;

    /* renamed from: g, reason: collision with root package name */
    public int f1167g;

    public f0(u uVar, int i4, int i5) {
        this.f1164d = uVar;
        this.f1165e = i4;
        this.f1166f = v.e(uVar);
        this.f1167g = i5 - i4;
    }

    public final void a() {
        if (v.e(this.f1164d) != this.f1166f) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        a();
        int i4 = this.f1165e + this.f1167g;
        u uVar = this.f1164d;
        uVar.add(i4, obj);
        this.f1167g++;
        this.f1166f = v.e(uVar);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.f1167g, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        if (this.f1167g > 0) {
            a();
            int i4 = this.f1167g;
            int i5 = this.f1165e;
            u uVar = this.f1164d;
            uVar.d(i5, i4 + i5);
            this.f1167g = 0;
            this.f1166f = v.e(uVar);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        a();
        v.a(i4, this.f1167g);
        return this.f1164d.get(this.f1165e + i4);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        int i4;
        a();
        int i5 = this.f1167g;
        int i6 = this.f1165e;
        Iterator it = o.d.A(i6, i5 + i6).iterator();
        do {
            s3.c cVar = (s3.c) it;
            boolean z4 = cVar.f2876f;
            if (!z4) {
                return -1;
            }
            i4 = cVar.f2877g;
            if (i4 != cVar.f2875e) {
                cVar.f2877g = cVar.f2874d + i4;
            } else {
                if (!z4) {
                    throw new NoSuchElementException();
                }
                cVar.f2876f = false;
            }
        } while (!p3.g.a(obj, this.f1164d.get(i4)));
        return i4 - i6;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f1167g == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        a();
        int i4 = this.f1167g;
        int i5 = this.f1165e;
        for (int i6 = (i4 + i5) - 1; i6 >= i5; i6--) {
            if (p3.g.a(obj, this.f1164d.get(i6))) {
                return i6 - i5;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z4 = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z4) {
                    z4 = true;
                }
            }
            return z4;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i4;
        z.b bVar;
        h hVarK;
        boolean zB;
        a();
        u uVar = this.f1164d;
        int i5 = this.f1165e;
        int i6 = this.f1167g + i5;
        int size = uVar.size();
        do {
            synchronized (v.f1223a) {
                b0 b0Var = uVar.f1222d;
                p3.g.c(b0Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                b0 b0Var2 = (b0) p.i(b0Var);
                i4 = b0Var2.f1145d;
                bVar = b0Var2.f1144c;
            }
            p3.g.b(bVar);
            z.e eVarE = bVar.e();
            eVarE.subList(i5, i6).retainAll(collection);
            z.b bVarC = eVarE.c();
            if (p3.g.a(bVarC, bVar)) {
                break;
            }
            b0 b0Var3 = uVar.f1222d;
            p3.g.c(b0Var3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (p.f1209c) {
                hVarK = p.k();
                zB = v.b((b0) p.w(b0Var3, uVar, hVarK), i4, bVarC, true);
            }
            p.n(hVarK, uVar);
        } while (!zB);
        int size2 = size - uVar.size();
        if (size2 > 0) {
            this.f1166f = v.e(this.f1164d);
            this.f1167g -= size2;
        }
        return size2 > 0;
    }

    @Override // java.util.List
    public final Object set(int i4, Object obj) {
        v.a(i4, this.f1167g);
        a();
        int i5 = i4 + this.f1165e;
        u uVar = this.f1164d;
        Object obj2 = uVar.set(i5, obj);
        this.f1166f = v.e(uVar);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f1167g;
    }

    @Override // java.util.List
    public final List subList(int i4, int i5) {
        if (!(i4 >= 0 && i4 <= i5 && i5 <= this.f1167g)) {
            n1.a("fromIndex or toIndex are out of bounds");
        }
        a();
        int i6 = this.f1165e;
        return new f0(this.f1164d, i4 + i6, i5 + i6);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return p3.g.j(this);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i4) {
        a();
        p3.m mVar = new p3.m();
        mVar.f2529d = i4 - 1;
        return new e3.x(mVar, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return p3.g.k(this, objArr);
    }

    @Override // java.util.List
    public final boolean addAll(int i4, Collection collection) {
        a();
        int i5 = i4 + this.f1165e;
        u uVar = this.f1164d;
        boolean zAddAll = uVar.addAll(i5, collection);
        if (zAddAll) {
            this.f1167g = collection.size() + this.f1167g;
            this.f1166f = v.e(uVar);
        }
        return zAddAll;
    }

    @Override // java.util.List
    public final Object remove(int i4) {
        a();
        int i5 = this.f1165e + i4;
        u uVar = this.f1164d;
        Object objRemove = uVar.remove(i5);
        this.f1167g--;
        this.f1166f = v.e(uVar);
        return objRemove;
    }

    @Override // java.util.List
    public final void add(int i4, Object obj) {
        a();
        int i5 = this.f1165e + i4;
        u uVar = this.f1164d;
        uVar.add(i5, obj);
        this.f1167g++;
        this.f1166f = v.e(uVar);
    }
}
