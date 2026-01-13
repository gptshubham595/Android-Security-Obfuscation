package z;

import java.util.ListIterator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class a implements ListIterator, q3.a {

    /* renamed from: d, reason: collision with root package name */
    public int f3821d;

    /* renamed from: e, reason: collision with root package name */
    public int f3822e;

    public a(int i4, int i5) {
        this.f3821d = i4;
        this.f3822e = i5;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f3821d < this.f3822e;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f3821d > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f3821d;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f3821d - 1;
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
