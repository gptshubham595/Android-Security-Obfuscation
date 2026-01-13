package e3;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c extends b implements ListIterator {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e f1119g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, int i4) {
        super(eVar);
        this.f1119g = eVar;
        int iA = eVar.a();
        if (i4 < 0 || i4 > iA) {
            throw new IndexOutOfBoundsException(b1.c.e("index: ", i4, ", size: ", iA));
        }
        this.f1117e = i4;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f1117e > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f1117e;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f1117e - 1;
        this.f1117e = i4;
        return this.f1119g.get(i4);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f1117e - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
