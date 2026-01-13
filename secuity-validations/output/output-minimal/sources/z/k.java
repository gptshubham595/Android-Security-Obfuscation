package z;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class k extends a {

    /* renamed from: o, reason: collision with root package name */
    private final Object f6238o;

    public k(Object obj, int i5) {
        super(i5, 1);
        this.f6238o = obj;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        b();
        i(d() + 1);
        return this.f6238o;
    }

    @Override // java.util.ListIterator
    public Object previous() {
        c();
        i(d() - 1);
        return this.f6238o;
    }
}
