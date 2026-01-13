package a0;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import v3.d0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class g extends e implements Iterator, w3.a {

    /* renamed from: p, reason: collision with root package name */
    private final f f19p;

    /* renamed from: q, reason: collision with root package name */
    private Object f20q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f21r;

    /* renamed from: s, reason: collision with root package name */
    private int f22s;

    public g(f fVar, u[] uVarArr) {
        super(fVar.k(), uVarArr);
        this.f19p = fVar;
        this.f22s = fVar.j();
    }

    private final void k() {
        if (this.f19p.j() != this.f22s) {
            throw new ConcurrentModificationException();
        }
    }

    private final void l() {
        if (!this.f21r) {
            throw new IllegalStateException();
        }
    }

    private final void m(int i5, t tVar, Object obj, int i6) {
        int i7 = i6 * 5;
        if (i7 > 30) {
            h()[i6].n(tVar.p(), tVar.p().length, 0);
            while (!v3.n.a(h()[i6].b(), obj)) {
                h()[i6].k();
            }
            j(i6);
            return;
        }
        int iF = 1 << x.f(i5, i7);
        if (tVar.q(iF)) {
            h()[i6].n(tVar.p(), tVar.m() * 2, tVar.n(iF));
            j(i6);
        } else {
            int iO = tVar.O(iF);
            t tVarN = tVar.N(iO);
            h()[i6].n(tVar.p(), tVar.m() * 2, iO);
            m(i5, tVarN, obj, i6 + 1);
        }
    }

    public final void n(Object obj, Object obj2) {
        if (this.f19p.containsKey(obj)) {
            if (hasNext()) {
                Object objC = c();
                this.f19p.put(obj, obj2);
                m(objC != null ? objC.hashCode() : 0, this.f19p.k(), objC, 0);
            } else {
                this.f19p.put(obj, obj2);
            }
            this.f22s = this.f19p.j();
        }
    }

    @Override // a0.e, java.util.Iterator
    public Object next() {
        k();
        this.f20q = c();
        this.f21r = true;
        return super.next();
    }

    @Override // a0.e, java.util.Iterator
    public void remove() {
        l();
        if (hasNext()) {
            Object objC = c();
            d0.b(this.f19p).remove(this.f20q);
            m(objC != null ? objC.hashCode() : 0, this.f19p.k(), objC, 0);
        } else {
            d0.b(this.f19p).remove(this.f20q);
        }
        this.f20q = null;
        this.f21r = false;
        this.f22s = this.f19p.j();
    }
}
