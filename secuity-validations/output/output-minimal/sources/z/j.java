package z;

import java.util.ConcurrentModificationException;
import java.util.ListIterator;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class j extends a implements ListIterator, w3.a {

    /* renamed from: o, reason: collision with root package name */
    private final h f6234o;

    /* renamed from: p, reason: collision with root package name */
    private int f6235p;

    /* renamed from: q, reason: collision with root package name */
    private m f6236q;

    /* renamed from: r, reason: collision with root package name */
    private int f6237r;

    public j(h hVar, int i5) {
        super(i5, hVar.size());
        this.f6234o = hVar;
        this.f6235p = hVar.j();
        this.f6237r = -1;
        n();
    }

    private final void k() {
        if (this.f6235p != this.f6234o.j()) {
            throw new ConcurrentModificationException();
        }
    }

    private final void l() {
        if (this.f6237r == -1) {
            throw new IllegalStateException();
        }
    }

    private final void m() {
        j(this.f6234o.size());
        this.f6235p = this.f6234o.j();
        this.f6237r = -1;
        n();
    }

    private final void n() {
        Object[] objArrK = this.f6234o.k();
        if (objArrK == null) {
            this.f6236q = null;
            return;
        }
        int iD = n.d(this.f6234o.size());
        int iH = y3.g.h(d(), iD);
        int iL = (this.f6234o.l() / 5) + 1;
        m mVar = this.f6236q;
        if (mVar == null) {
            this.f6236q = new m(objArrK, iH, iD, iL);
        } else {
            v3.n.b(mVar);
            mVar.n(objArrK, iH, iD, iL);
        }
    }

    @Override // z.a, java.util.ListIterator
    public void add(Object obj) {
        k();
        this.f6234o.add(d(), obj);
        i(d() + 1);
        m();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        k();
        b();
        this.f6237r = d();
        m mVar = this.f6236q;
        if (mVar == null) {
            Object[] objArrM = this.f6234o.m();
            int iD = d();
            i(iD + 1);
            return objArrM[iD];
        }
        if (mVar.hasNext()) {
            i(d() + 1);
            return mVar.next();
        }
        Object[] objArrM2 = this.f6234o.m();
        int iD2 = d();
        i(iD2 + 1);
        return objArrM2[iD2 - mVar.h()];
    }

    @Override // java.util.ListIterator
    public Object previous() {
        k();
        c();
        this.f6237r = d() - 1;
        m mVar = this.f6236q;
        if (mVar == null) {
            Object[] objArrM = this.f6234o.m();
            i(d() - 1);
            return objArrM[d()];
        }
        if (d() <= mVar.h()) {
            i(d() - 1);
            return mVar.previous();
        }
        Object[] objArrM2 = this.f6234o.m();
        i(d() - 1);
        return objArrM2[d() - mVar.h()];
    }

    @Override // z.a, java.util.ListIterator, java.util.Iterator
    public void remove() {
        k();
        l();
        this.f6234o.remove(this.f6237r);
        if (this.f6237r < d()) {
            i(this.f6237r);
        }
        m();
    }

    @Override // z.a, java.util.ListIterator
    public void set(Object obj) {
        k();
        l();
        this.f6234o.set(this.f6237r, obj);
        this.f6235p = this.f6234o.j();
        n();
    }
}
