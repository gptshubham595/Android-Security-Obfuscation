package f3;

import e3.h;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class g extends h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1297d;

    /* renamed from: e, reason: collision with root package name */
    public final f f1298e;

    public /* synthetic */ g(f fVar, int i4) {
        this.f1297d = i4;
        this.f1298e = fVar;
    }

    @Override // e3.h
    public final int a() {
        switch (this.f1297d) {
        }
        return this.f1298e.f1292l;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f1297d) {
            case 0:
                p3.g.e((Map.Entry) obj, "element");
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        switch (this.f1297d) {
            case 0:
                p3.g.e(collection, "elements");
                throw new UnsupportedOperationException();
            default:
                p3.g.e(collection, "elements");
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f1297d) {
            case 0:
                this.f1298e.clear();
                break;
            default:
                this.f1298e.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f1297d) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                return this.f1298e.e((Map.Entry) obj);
            default:
                return this.f1298e.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.f1297d) {
            case 0:
                p3.g.e(collection, "elements");
                return this.f1298e.d(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.f1297d) {
        }
        return this.f1298e.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f1297d) {
            case 0:
                f fVar = this.f1298e;
                fVar.getClass();
                return new c(fVar, 0);
            default:
                f fVar2 = this.f1298e;
                fVar2.getClass();
                return new c(fVar2, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f1297d) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    f fVar = this.f1298e;
                    fVar.getClass();
                    fVar.b();
                    int iG = fVar.g(entry.getKey());
                    if (iG >= 0) {
                        Object[] objArr = fVar.f1285e;
                        p3.g.b(objArr);
                        if (p3.g.a(objArr[iG], entry.getValue())) {
                            fVar.k(iG);
                            break;
                        }
                    }
                }
                break;
            default:
                f fVar2 = this.f1298e;
                fVar2.b();
                int iG2 = fVar2.g(obj);
                if (iG2 >= 0) {
                    fVar2.k(iG2);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        switch (this.f1297d) {
            case 0:
                p3.g.e(collection, "elements");
                this.f1298e.b();
                break;
            default:
                p3.g.e(collection, "elements");
                this.f1298e.b();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        switch (this.f1297d) {
            case 0:
                p3.g.e(collection, "elements");
                this.f1298e.b();
                break;
            default:
                p3.g.e(collection, "elements");
                this.f1298e.b();
                break;
        }
        return super.retainAll(collection);
    }
}
