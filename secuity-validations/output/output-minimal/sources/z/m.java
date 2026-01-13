package z;

import java.util.NoSuchElementException;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class m extends a {

    /* renamed from: o, reason: collision with root package name */
    private int f6243o;

    /* renamed from: p, reason: collision with root package name */
    private Object[] f6244p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f6245q;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public m(Object[] objArr, int i5, int i6, int i7) {
        super(i5, i6);
        this.f6243o = i7;
        Object[] objArr2 = new Object[i7];
        this.f6244p = objArr2;
        ?? r5 = i5 == i6 ? 1 : 0;
        this.f6245q = r5;
        objArr2[0] = objArr;
        l(i5 - r5, 1);
    }

    private final Object k() {
        int iD = d() & 31;
        Object obj = this.f6244p[this.f6243o - 1];
        v3.n.c(obj, "null cannot be cast to non-null type kotlin.Array<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator>");
        return ((Object[]) obj)[iD];
    }

    private final void l(int i5, int i6) {
        int i7 = (this.f6243o - i6) * 5;
        while (i6 < this.f6243o) {
            Object[] objArr = this.f6244p;
            Object obj = objArr[i6 - 1];
            v3.n.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr[i6] = ((Object[]) obj)[n.a(i5, i7)];
            i7 -= 5;
            i6++;
        }
    }

    private final void m(int i5) {
        int i6 = 0;
        while (n.a(d(), i6) == i5) {
            i6 += 5;
        }
        if (i6 > 0) {
            l(d(), ((this.f6243o - 1) - (i6 / 5)) + 1);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    public final void n(Object[] objArr, int i5, int i6, int i7) {
        i(i5);
        j(i6);
        this.f6243o = i7;
        if (this.f6244p.length < i7) {
            this.f6244p = new Object[i7];
        }
        this.f6244p[0] = objArr;
        ?? r02 = i5 == i6 ? 1 : 0;
        this.f6245q = r02;
        l(i5 - r02, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objK = k();
        i(d() + 1);
        if (d() == h()) {
            this.f6245q = true;
            return objK;
        }
        m(0);
        return objK;
    }

    @Override // java.util.ListIterator
    public Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        i(d() - 1);
        if (this.f6245q) {
            this.f6245q = false;
            return k();
        }
        m(31);
        return k();
    }
}
