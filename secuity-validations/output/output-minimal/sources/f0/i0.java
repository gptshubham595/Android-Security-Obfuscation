package f0;

import java.util.ConcurrentModificationException;
import java.util.ListIterator;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class i0 implements ListIterator, w3.a {

    /* renamed from: m, reason: collision with root package name */
    private final a0 f2054m;

    /* renamed from: n, reason: collision with root package name */
    private int f2055n;

    /* renamed from: o, reason: collision with root package name */
    private int f2056o = -1;

    /* renamed from: p, reason: collision with root package name */
    private int f2057p;

    public i0(a0 a0Var, int i5) {
        this.f2054m = a0Var;
        this.f2055n = i5 - 1;
        this.f2057p = b0.h(a0Var);
    }

    private final void b() {
        if (b0.h(this.f2054m) != this.f2057p) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        b();
        this.f2054m.add(this.f2055n + 1, obj);
        this.f2056o = -1;
        this.f2055n++;
        this.f2057p = b0.h(this.f2054m);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.f2055n < this.f2054m.size() - 1;
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.f2055n >= 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        b();
        int i5 = this.f2055n + 1;
        this.f2056o = i5;
        b0.m(i5, this.f2054m.size());
        Object obj = this.f2054m.get(i5);
        this.f2055n = i5;
        return obj;
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.f2055n + 1;
    }

    @Override // java.util.ListIterator
    public Object previous() {
        b();
        b0.m(this.f2055n, this.f2054m.size());
        int i5 = this.f2055n;
        this.f2056o = i5;
        this.f2055n--;
        return this.f2054m.get(i5);
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.f2055n;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        b();
        this.f2054m.remove(this.f2056o);
        this.f2055n--;
        this.f2056o = -1;
        this.f2057p = b0.h(this.f2054m);
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        b();
        int i5 = this.f2056o;
        if (i5 < 0) {
            b0.i();
            throw new i3.f();
        }
        this.f2054m.set(i5, obj);
        this.f2057p = b0.h(this.f2054m);
    }
}
