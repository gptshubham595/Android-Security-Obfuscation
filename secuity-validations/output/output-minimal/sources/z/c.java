package z;

import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import y.e;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class c extends j3.b implements y.e {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(Collection collection, Object obj) {
        return collection.contains(obj);
    }

    @Override // java.util.Collection, java.util.List, y.e
    public y.e addAll(Collection collection) {
        e.a aVarBuilder = builder();
        aVarBuilder.addAll(collection);
        return aVarBuilder.build();
    }

    @Override // j3.a, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // j3.a, java.util.Collection
    public boolean containsAll(Collection collection) {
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

    @Override // j3.b, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator();
    }

    @Override // j3.b, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.Collection, java.util.List, y.e
    public y.e remove(Object obj) {
        int iIndexOf = indexOf(obj);
        return iIndexOf != -1 ? e(iIndexOf) : this;
    }

    @Override // java.util.Collection, java.util.List, y.e
    public y.e removeAll(final Collection collection) {
        return f(new u3.l() { // from class: z.b
            @Override // u3.l
            public final Object i(Object obj) {
                return Boolean.valueOf(c.d(collection, obj));
            }
        });
    }

    @Override // j3.b, java.util.List
    public y.c subList(int i5, int i6) {
        return super.subList(i5, i6);
    }
}
