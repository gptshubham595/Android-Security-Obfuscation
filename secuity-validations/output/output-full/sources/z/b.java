package z;

import f0.r;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class b extends e3.e implements List, Collection, q3.a {
    public abstract b b(int i4, Object obj);

    public abstract b c(Object obj);

    @Override // e3.a, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // e3.a, java.util.Collection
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

    public b d(Collection collection) {
        e eVarE = e();
        eVarE.addAll(collection);
        return eVarE.c();
    }

    public abstract e e();

    public abstract b f(r rVar);

    public abstract b g(int i4);

    public abstract b h(int i4, Object obj);

    @Override // e3.e, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // e3.e, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // e3.e, java.util.List
    public final List subList(int i4, int i5) {
        return new y.a(this, i4, i5);
    }
}
