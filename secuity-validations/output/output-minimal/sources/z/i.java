package z;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class i extends a {

    /* renamed from: o, reason: collision with root package name */
    private final Object[] f6232o;

    /* renamed from: p, reason: collision with root package name */
    private final m f6233p;

    public i(Object[] objArr, Object[] objArr2, int i5, int i6, int i7) {
        super(i5, i6);
        this.f6232o = objArr2;
        int iD = n.d(i6);
        this.f6233p = new m(objArr, y3.g.h(i5, iD), iD, i7);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        b();
        if (this.f6233p.hasNext()) {
            i(d() + 1);
            return this.f6233p.next();
        }
        Object[] objArr = this.f6232o;
        int iD = d();
        i(iD + 1);
        return objArr[iD - this.f6233p.h()];
    }

    @Override // java.util.ListIterator
    public Object previous() {
        c();
        if (d() <= this.f6233p.h()) {
            i(d() - 1);
            return this.f6233p.previous();
        }
        Object[] objArr = this.f6232o;
        i(d() - 1);
        return objArr[d() - this.f6233p.h()];
    }
}
