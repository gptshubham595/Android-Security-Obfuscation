package a0;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class e implements Iterator, w3.a {

    /* renamed from: m, reason: collision with root package name */
    private final u[] f10m;

    /* renamed from: n, reason: collision with root package name */
    private int f11n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f12o = true;

    public e(t tVar, u[] uVarArr) {
        this.f10m = uVarArr;
        uVarArr[0].m(tVar.p(), tVar.m() * 2);
        this.f11n = 0;
        d();
    }

    private final void b() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
    }

    private final void d() {
        if (this.f10m[this.f11n].i()) {
            return;
        }
        for (int i5 = this.f11n; -1 < i5; i5--) {
            int i6 = i(i5);
            if (i6 == -1 && this.f10m[i5].j()) {
                this.f10m[i5].l();
                i6 = i(i5);
            }
            if (i6 != -1) {
                this.f11n = i6;
                return;
            }
            if (i5 > 0) {
                this.f10m[i5 - 1].l();
            }
            this.f10m[i5].m(t.f30e.a().p(), 0);
        }
        this.f12o = false;
    }

    private final int i(int i5) {
        if (this.f10m[i5].i()) {
            return i5;
        }
        if (!this.f10m[i5].j()) {
            return -1;
        }
        t tVarC = this.f10m[i5].c();
        if (i5 == 6) {
            this.f10m[i5 + 1].m(tVarC.p(), tVarC.p().length);
        } else {
            this.f10m[i5 + 1].m(tVarC.p(), tVarC.m() * 2);
        }
        return i(i5 + 1);
    }

    protected final Object c() {
        b();
        return this.f10m[this.f11n].b();
    }

    protected final u[] h() {
        return this.f10m;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f12o;
    }

    protected final void j(int i5) {
        this.f11n = i5;
    }

    @Override // java.util.Iterator
    public Object next() {
        b();
        Object next = this.f10m[this.f11n].next();
        d();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
