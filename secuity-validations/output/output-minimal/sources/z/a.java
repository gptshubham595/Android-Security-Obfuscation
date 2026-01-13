package z;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a implements ListIterator, w3.a {

    /* renamed from: m, reason: collision with root package name */
    private int f6214m;

    /* renamed from: n, reason: collision with root package name */
    private int f6215n;

    public a(int i5, int i6) {
        this.f6214m = i5;
        this.f6215n = i6;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void b() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
    }

    public final void c() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
    }

    public final int d() {
        return this.f6214m;
    }

    public final int h() {
        return this.f6215n;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.f6214m < this.f6215n;
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.f6214m > 0;
    }

    public final void i(int i5) {
        this.f6214m = i5;
    }

    public final void j(int i5) {
        this.f6215n = i5;
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.f6214m;
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.f6214m - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
