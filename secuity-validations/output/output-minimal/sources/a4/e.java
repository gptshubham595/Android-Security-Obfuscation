package a4;

import i3.p;
import i3.q;
import i3.x;
import java.util.Iterator;
import java.util.NoSuchElementException;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class e extends f implements Iterator, m3.d, w3.a {

    /* renamed from: m, reason: collision with root package name */
    private int f61m;

    /* renamed from: n, reason: collision with root package name */
    private Object f62n;

    /* renamed from: o, reason: collision with root package name */
    private Iterator f63o;

    /* renamed from: p, reason: collision with root package name */
    private m3.d f64p;

    private final Throwable c() {
        int i5 = this.f61m;
        if (i5 == 4) {
            return new NoSuchElementException();
        }
        if (i5 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f61m);
    }

    private final Object h() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    @Override // a4.f
    public Object b(Object obj, m3.d dVar) {
        this.f62n = obj;
        this.f61m = 3;
        this.f64p = dVar;
        Object objE = n3.b.e();
        if (objE == n3.b.e()) {
            o3.h.c(dVar);
        }
        return objE == n3.b.e() ? objE : x.f2830a;
    }

    @Override // m3.d
    public m3.g d() {
        return m3.h.f3540m;
    }

    @Override // java.util.Iterator
    public boolean hasNext() throws Throwable {
        while (true) {
            int i5 = this.f61m;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 == 2 || i5 == 3) {
                        return true;
                    }
                    if (i5 == 4) {
                        return false;
                    }
                    throw c();
                }
                Iterator it = this.f63o;
                n.b(it);
                if (it.hasNext()) {
                    this.f61m = 2;
                    return true;
                }
                this.f63o = null;
            }
            this.f61m = 5;
            m3.d dVar = this.f64p;
            n.b(dVar);
            this.f64p = null;
            p.a aVar = p.f2818m;
            dVar.v(p.a(x.f2830a));
        }
    }

    public final void i(m3.d dVar) {
        this.f64p = dVar;
    }

    @Override // java.util.Iterator
    public Object next() throws Throwable {
        int i5 = this.f61m;
        if (i5 == 0 || i5 == 1) {
            return h();
        }
        if (i5 == 2) {
            this.f61m = 1;
            Iterator it = this.f63o;
            n.b(it);
            return it.next();
        }
        if (i5 != 3) {
            throw c();
        }
        this.f61m = 0;
        Object obj = this.f62n;
        this.f62n = null;
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // m3.d
    public void v(Object obj) {
        q.b(obj);
        this.f61m = 4;
    }
}
