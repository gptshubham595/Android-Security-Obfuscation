package b0;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class c implements Iterator, w3.a {

    /* renamed from: m, reason: collision with root package name */
    private Object f1318m;

    /* renamed from: n, reason: collision with root package name */
    private final Map f1319n;

    /* renamed from: o, reason: collision with root package name */
    private int f1320o;

    public c(Object obj, Map map) {
        this.f1318m = obj;
        this.f1319n = map;
    }

    private final void b() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f1320o < this.f1319n.size();
    }

    @Override // java.util.Iterator
    public Object next() {
        b();
        Object obj = this.f1318m;
        this.f1320o++;
        Object obj2 = this.f1319n.get(obj);
        if (obj2 != null) {
            this.f1318m = ((a) obj2).c();
            return obj;
        }
        throw new ConcurrentModificationException("Hash code of an element (" + obj + ") has changed after it was added to the persistent set.");
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
