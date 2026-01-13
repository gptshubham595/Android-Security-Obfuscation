package e3;

import f0.f0;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class x implements ListIterator, q3.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1133d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final Object f1134e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f1135f;

    public x(y yVar, int i4) {
        this.f1135f = yVar;
        List list = yVar.f1136d;
        if (i4 >= 0 && i4 <= yVar.a()) {
            this.f1134e = list.listIterator(yVar.a() - i4);
            return;
        }
        throw new IndexOutOfBoundsException("Position index " + i4 + " must be in range [" + new s3.d(0, yVar.a(), 1) + "].");
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.f1133d) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f1133d) {
            case 0:
                return ((ListIterator) this.f1134e).hasPrevious();
            default:
                return ((p3.m) this.f1134e).f2529d < ((f0) this.f1135f).f1167g - 1;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f1133d) {
            case 0:
                return ((ListIterator) this.f1134e).hasNext();
            default:
                return ((p3.m) this.f1134e).f2529d >= 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f1133d) {
            case 0:
                return ((ListIterator) this.f1134e).previous();
            default:
                p3.m mVar = (p3.m) this.f1134e;
                int i4 = mVar.f2529d + 1;
                f0 f0Var = (f0) this.f1135f;
                f0.v.a(i4, f0Var.f1167g);
                mVar.f2529d = i4;
                return f0Var.get(i4);
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f1133d) {
            case 0:
                y yVar = (y) this.f1135f;
                return n.S(yVar) - ((ListIterator) this.f1134e).previousIndex();
            default:
                return ((p3.m) this.f1134e).f2529d + 1;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f1133d) {
            case 0:
                return ((ListIterator) this.f1134e).next();
            default:
                p3.m mVar = (p3.m) this.f1134e;
                int i4 = mVar.f2529d;
                f0 f0Var = (f0) this.f1135f;
                f0.v.a(i4, f0Var.f1167g);
                mVar.f2529d = i4 - 1;
                return f0Var.get(i4);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.f1133d) {
            case 0:
                y yVar = (y) this.f1135f;
                return n.S(yVar) - ((ListIterator) this.f1134e).nextIndex();
            default:
                return ((p3.m) this.f1134e).f2529d;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.f1133d) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f1133d) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    public x(p3.m mVar, f0 f0Var) {
        this.f1134e = mVar;
        this.f1135f = f0Var;
    }
}
