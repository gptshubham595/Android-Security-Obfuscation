package i;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class h implements Iterator, w3.a {

    /* renamed from: m, reason: collision with root package name */
    private int f2567m;

    /* renamed from: n, reason: collision with root package name */
    private int f2568n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f2569o;

    public h(int i5) {
        this.f2567m = i5;
    }

    protected abstract Object b(int i5);

    protected abstract void c(int i5);

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f2568n < this.f2567m;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objB = b(this.f2568n);
        this.f2568n++;
        this.f2569o = true;
        return objB;
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.f2569o) {
            j.d.b("Call next() before removing an element.");
        }
        int i5 = this.f2568n - 1;
        this.f2568n = i5;
        c(i5);
        this.f2567m--;
        this.f2569o = false;
    }
}
