package v3;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class b implements Iterator, w3.a {

    /* renamed from: m, reason: collision with root package name */
    private final Object[] f5599m;

    /* renamed from: n, reason: collision with root package name */
    private int f5600n;

    public b(Object[] objArr) {
        n.e(objArr, "array");
        this.f5599m = objArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f5600n < this.f5599m.length;
    }

    @Override // java.util.Iterator
    public Object next() {
        try {
            Object[] objArr = this.f5599m;
            int i5 = this.f5600n;
            this.f5600n = i5 + 1;
            return objArr[i5];
        } catch (ArrayIndexOutOfBoundsException e5) {
            this.f5600n--;
            throw new NoSuchElementException(e5.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
