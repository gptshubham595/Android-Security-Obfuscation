package z;

import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class i extends a {

    /* renamed from: f, reason: collision with root package name */
    public int f3845f;

    /* renamed from: g, reason: collision with root package name */
    public Object[] f3846g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f3847h;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public i(Object[] objArr, int i4, int i5, int i6) {
        super(i4, i5);
        this.f3845f = i6;
        Object[] objArr2 = new Object[i6];
        this.f3846g = objArr2;
        ?? r5 = i4 == i5 ? 1 : 0;
        this.f3847h = r5;
        objArr2[0] = objArr;
        b(i4 - r5, 1);
    }

    public final Object a() {
        int i4 = this.f3821d & 31;
        Object obj = this.f3846g[this.f3845f - 1];
        p3.g.c(obj, "null cannot be cast to non-null type kotlin.Array<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator>");
        return ((Object[]) obj)[i4];
    }

    public final void b(int i4, int i5) {
        int i6 = (this.f3845f - i5) * 5;
        while (i5 < this.f3845f) {
            Object[] objArr = this.f3846g;
            Object obj = objArr[i5 - 1];
            p3.g.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr[i5] = ((Object[]) obj)[o1.b.m(i4, i6)];
            i6 -= 5;
            i5++;
        }
    }

    public final void c(int i4) {
        int i5 = 0;
        while (o1.b.m(this.f3821d, i5) == i4) {
            i5 += 5;
        }
        if (i5 > 0) {
            b(this.f3821d, ((this.f3845f - 1) - (i5 / 5)) + 1);
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objA = a();
        int i4 = this.f3821d + 1;
        this.f3821d = i4;
        if (i4 == this.f3822e) {
            this.f3847h = true;
            return objA;
        }
        c(0);
        return objA;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.f3821d--;
        if (this.f3847h) {
            this.f3847h = false;
            return a();
        }
        c(31);
        return a();
    }
}
