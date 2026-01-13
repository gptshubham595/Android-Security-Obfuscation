package a0;

import java.util.Iterator;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class u implements Iterator, w3.a {

    /* renamed from: m, reason: collision with root package name */
    private Object[] f39m = t.f30e.a().p();

    /* renamed from: n, reason: collision with root package name */
    private int f40n;

    /* renamed from: o, reason: collision with root package name */
    private int f41o;

    public final Object b() {
        c0.a.a(i());
        return this.f39m[this.f41o];
    }

    public final t c() {
        c0.a.a(j());
        Object obj = this.f39m[this.f41o];
        v3.n.c(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
        return (t) obj;
    }

    protected final Object[] d() {
        return this.f39m;
    }

    protected final int h() {
        return this.f41o;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return i();
    }

    public final boolean i() {
        return this.f41o < this.f40n;
    }

    public final boolean j() {
        c0.a.a(this.f41o >= this.f40n);
        return this.f41o < this.f39m.length;
    }

    public final void k() {
        c0.a.a(i());
        this.f41o += 2;
    }

    public final void l() {
        c0.a.a(j());
        this.f41o++;
    }

    public final void m(Object[] objArr, int i5) {
        n(objArr, i5, 0);
    }

    public final void n(Object[] objArr, int i5, int i6) {
        this.f39m = objArr;
        this.f40n = i5;
        this.f41o = i6;
    }

    protected final void o(int i5) {
        this.f41o = i5;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
