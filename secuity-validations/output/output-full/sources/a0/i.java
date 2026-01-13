package a0;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class i extends AbstractCollection implements Collection, q3.b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f18d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f19e;

    public /* synthetic */ i(int i4, Object obj) {
        this.f18d = i4;
        this.f19e = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f18d) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection collection) {
        switch (this.f18d) {
            case 1:
                p3.g.e(collection, "elements");
                throw new UnsupportedOperationException();
            default:
                return super.addAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.f18d) {
            case 0:
                ((d0.i) this.f19e).clear();
                break;
            default:
                ((f3.f) this.f19e).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.f18d) {
            case 0:
                return ((d0.i) this.f19e).containsValue(obj);
            default:
                return ((f3.f) this.f19e).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.f18d) {
            case 1:
                return ((f3.f) this.f19e).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f18d) {
            case 0:
                d0.i iVar = (d0.i) this.f19e;
                o[] oVarArr = new o[8];
                for (int i4 = 0; i4 < 8; i4++) {
                    oVarArr[i4] = new p(2);
                }
                return new h(iVar, oVarArr);
            default:
                f3.f fVar = (f3.f) this.f19e;
                fVar.getClass();
                return new f3.c(fVar, 2);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.f18d) {
            case 1:
                f3.f fVar = (f3.f) this.f19e;
                fVar.b();
                int iH = fVar.h(obj);
                if (iH < 0) {
                    return false;
                }
                fVar.k(iH);
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.f18d) {
            case 1:
                p3.g.e(collection, "elements");
                ((f3.f) this.f19e).b();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.f18d) {
            case 1:
                p3.g.e(collection, "elements");
                ((f3.f) this.f19e).b();
                break;
        }
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        switch (this.f18d) {
            case 0:
                d0.i iVar = (d0.i) this.f19e;
                iVar.getClass();
                return iVar.f1029h;
            default:
                return ((f3.f) this.f19e).f1292l;
        }
    }
}
