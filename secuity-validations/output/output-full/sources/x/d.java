package x;

import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d implements ListIterator, q3.a {

    /* renamed from: d, reason: collision with root package name */
    public final Object f3739d;

    /* renamed from: e, reason: collision with root package name */
    public int f3740e;

    public d(int i4, List list) {
        this.f3739d = list;
        this.f3740e = i4;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final void add(Object obj) {
        this.f3739d.add(this.f3740e, obj);
        this.f3740e++;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f3740e < this.f3739d.size();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f3740e > 0;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i4 = this.f3740e;
        this.f3740e = i4 + 1;
        return this.f3739d.get(i4);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f3740e;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final Object previous() {
        int i4 = this.f3740e - 1;
        this.f3740e = i4;
        return this.f3739d.get(i4);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f3740e - 1;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i4 = this.f3740e - 1;
        this.f3740e = i4;
        this.f3739d.remove(i4);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final void set(Object obj) {
        this.f3739d.set(this.f3740e, obj);
    }
}
