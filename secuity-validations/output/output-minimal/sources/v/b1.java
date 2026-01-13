package v;

import java.util.Iterator;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class b1 implements Iterator, w3.a {

    /* renamed from: m, reason: collision with root package name */
    private final u3 f5168m;

    /* renamed from: n, reason: collision with root package name */
    private final int f5169n;

    /* renamed from: o, reason: collision with root package name */
    private int f5170o;

    /* renamed from: p, reason: collision with root package name */
    private final int f5171p;

    public b1(u3 u3Var, int i5, int i6) {
        this.f5168m = u3Var;
        this.f5169n = i6;
        this.f5170o = i5;
        this.f5171p = u3Var.s();
        if (u3Var.t()) {
            w3.u();
        }
    }

    private final void c() {
        if (this.f5168m.s() != this.f5171p) {
            w3.u();
        }
    }

    @Override // java.util.Iterator
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public h0.k next() {
        c();
        int i5 = this.f5170o;
        this.f5170o = w3.o(this.f5168m.n(), i5) + i5;
        return new v3(this.f5168m, i5, this.f5171p);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f5170o < this.f5169n;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
