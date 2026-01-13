package b1;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class o implements ListIterator, q3.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f472d;

    /* renamed from: e, reason: collision with root package name */
    public int f473e;

    /* renamed from: f, reason: collision with root package name */
    public int f474f;

    /* renamed from: g, reason: collision with root package name */
    public int f475g;

    /* renamed from: h, reason: collision with root package name */
    public final Object f476h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o(q qVar, int i4, int i5) {
        this(qVar, (i5 & 1) != 0 ? 0 : i4, 0, qVar.f490d.f1471b);
        this.f472d = 0;
    }

    public void a() {
        if (((AbstractList) ((f3.a) this.f476h).f1271h).modCount != this.f475g) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.f472d) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                c();
                f0.u uVar = (f0.u) this.f476h;
                uVar.add(this.f473e + 1, obj);
                this.f474f = -1;
                this.f473e++;
                this.f475g = f0.v.e(uVar);
                return;
            case 2:
                a();
                f3.a aVar = (f3.a) this.f476h;
                int i4 = this.f473e;
                this.f473e = i4 + 1;
                aVar.add(i4, obj);
                this.f474f = -1;
                this.f475g = ((AbstractList) aVar).modCount;
                return;
            default:
                b();
                f3.b bVar = (f3.b) this.f476h;
                int i5 = this.f473e;
                this.f473e = i5 + 1;
                bVar.add(i5, obj);
                this.f474f = -1;
                this.f475g = ((AbstractList) bVar).modCount;
                return;
        }
    }

    public void b() {
        if (((AbstractList) ((f3.b) this.f476h)).modCount != this.f475g) {
            throw new ConcurrentModificationException();
        }
    }

    public void c() {
        if (f0.v.e((f0.u) this.f476h) != this.f475g) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f472d) {
            case 0:
                return this.f473e < this.f475g;
            case 1:
                return this.f473e < ((f0.u) this.f476h).size() - 1;
            case 2:
                return this.f473e < ((f3.a) this.f476h).f1269f;
            default:
                return this.f473e < ((f3.b) this.f476h).f1274e;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f472d) {
            case 0:
                if (this.f473e > this.f474f) {
                }
                break;
            case 1:
                if (this.f473e >= 0) {
                }
                break;
            case 2:
                if (this.f473e > 0) {
                }
                break;
            default:
                if (this.f473e > 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f472d) {
            case 0:
                i.b0 b0Var = ((q) this.f476h).f490d;
                int i4 = this.f473e;
                this.f473e = i4 + 1;
                Object objE = b0Var.e(i4);
                p3.g.c(objE, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
                return (h0.l) objE;
            case 1:
                c();
                int i5 = this.f473e + 1;
                this.f474f = i5;
                f0.u uVar = (f0.u) this.f476h;
                f0.v.a(i5, uVar.size());
                Object obj = uVar.get(i5);
                this.f473e = i5;
                return obj;
            case 2:
                a();
                int i6 = this.f473e;
                f3.a aVar = (f3.a) this.f476h;
                if (i6 >= aVar.f1269f) {
                    throw new NoSuchElementException();
                }
                this.f473e = i6 + 1;
                this.f474f = i6;
                return aVar.f1267d[aVar.f1268e + i6];
            default:
                b();
                int i7 = this.f473e;
                f3.b bVar = (f3.b) this.f476h;
                if (i7 >= bVar.f1274e) {
                    throw new NoSuchElementException();
                }
                this.f473e = i7 + 1;
                this.f474f = i7;
                return bVar.f1273d[i7];
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f472d) {
        }
        return this.f473e;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f472d) {
            case 0:
                i.b0 b0Var = ((q) this.f476h).f490d;
                int i4 = this.f473e - 1;
                this.f473e = i4;
                Object objE = b0Var.e(i4);
                p3.g.c(objE, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
                return (h0.l) objE;
            case 1:
                c();
                int i5 = this.f473e;
                f0.u uVar = (f0.u) this.f476h;
                f0.v.a(i5, uVar.size());
                int i6 = this.f473e;
                this.f474f = i6;
                this.f473e--;
                return uVar.get(i6);
            case 2:
                a();
                int i7 = this.f473e;
                if (i7 <= 0) {
                    throw new NoSuchElementException();
                }
                int i8 = i7 - 1;
                this.f473e = i8;
                this.f474f = i8;
                f3.a aVar = (f3.a) this.f476h;
                return aVar.f1267d[aVar.f1268e + i8];
            default:
                b();
                int i9 = this.f473e;
                if (i9 <= 0) {
                    throw new NoSuchElementException();
                }
                int i10 = i9 - 1;
                this.f473e = i10;
                this.f474f = i10;
                return ((f3.b) this.f476h).f1273d[i10];
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int i4;
        switch (this.f472d) {
            case 0:
                i4 = this.f473e - this.f474f;
                break;
            case 1:
                return this.f473e;
            case 2:
                i4 = this.f473e;
                break;
            default:
                i4 = this.f473e;
                break;
        }
        return i4 - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.f472d) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                c();
                f0.u uVar = (f0.u) this.f476h;
                uVar.remove(this.f474f);
                this.f473e--;
                this.f474f = -1;
                this.f475g = f0.v.e(uVar);
                return;
            case 2:
                f3.a aVar = (f3.a) this.f476h;
                a();
                int i4 = this.f474f;
                if (i4 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                aVar.b(i4);
                this.f473e = this.f474f;
                this.f474f = -1;
                this.f475g = ((AbstractList) aVar).modCount;
                return;
            default:
                f3.b bVar = (f3.b) this.f476h;
                b();
                int i5 = this.f474f;
                if (i5 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                bVar.b(i5);
                this.f473e = this.f474f;
                this.f474f = -1;
                this.f475g = ((AbstractList) bVar).modCount;
                return;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f472d) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                f0.u uVar = (f0.u) this.f476h;
                c();
                int i4 = this.f474f;
                if (i4 < 0) {
                    throw new IllegalStateException("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
                }
                uVar.set(i4, obj);
                this.f475g = f0.v.e(uVar);
                return;
            case 2:
                a();
                int i5 = this.f474f;
                if (i5 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                ((f3.a) this.f476h).set(i5, obj);
                return;
            default:
                b();
                int i6 = this.f474f;
                if (i6 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                ((f3.b) this.f476h).set(i6, obj);
                return;
        }
    }

    public o(f3.b bVar, int i4) {
        this.f472d = 3;
        this.f476h = bVar;
        this.f473e = i4;
        this.f474f = -1;
        this.f475g = ((AbstractList) bVar).modCount;
    }

    public o(f0.u uVar, int i4) {
        this.f472d = 1;
        this.f476h = uVar;
        this.f473e = i4 - 1;
        this.f474f = -1;
        this.f475g = f0.v.e(uVar);
    }

    public o(q qVar, int i4, int i5, int i6) {
        this.f472d = 0;
        this.f476h = qVar;
        this.f473e = i4;
        this.f474f = i5;
        this.f475g = i6;
    }

    public o(f3.a aVar, int i4) {
        this.f472d = 2;
        this.f476h = aVar;
        this.f473e = i4;
        this.f474f = -1;
        this.f475g = ((AbstractList) aVar).modCount;
    }
}
