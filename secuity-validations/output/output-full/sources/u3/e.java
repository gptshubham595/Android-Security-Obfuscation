package u3;

import d3.n;
import h3.j;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e implements Iterator, h3.d, q3.a {

    /* renamed from: d, reason: collision with root package name */
    public int f3124d;

    /* renamed from: e, reason: collision with root package name */
    public Object f3125e;

    /* renamed from: f, reason: collision with root package name */
    public h3.d f3126f;

    public final RuntimeException a() {
        int i4 = this.f3124d;
        if (i4 == 4) {
            return new NoSuchElementException();
        }
        if (i4 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f3124d);
    }

    public final void b(Object obj, j3.h hVar) {
        this.f3125e = obj;
        this.f3124d = 3;
        this.f3126f = hVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i4;
        while (true) {
            i4 = this.f3124d;
            if (i4 != 0) {
                break;
            }
            this.f3124d = 5;
            h3.d dVar = this.f3126f;
            p3.g.b(dVar);
            this.f3126f = null;
            dVar.n(n.f1059a);
        }
        if (i4 == 1) {
            p3.g.b(null);
            throw null;
        }
        if (i4 == 2 || i4 == 3) {
            return true;
        }
        if (i4 == 4) {
            return false;
        }
        throw a();
    }

    @Override // h3.d
    public final h3.i j() {
        return j.f1457d;
    }

    @Override // h3.d
    public final void n(Object obj) throws Throwable {
        r3.a.M(obj);
        this.f3124d = 4;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i4 = this.f3124d;
        if (i4 == 0 || i4 == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i4 == 2) {
            this.f3124d = 1;
            p3.g.b(null);
            throw null;
        }
        if (i4 != 3) {
            throw a();
        }
        this.f3124d = 0;
        Object obj = this.f3125e;
        this.f3125e = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
