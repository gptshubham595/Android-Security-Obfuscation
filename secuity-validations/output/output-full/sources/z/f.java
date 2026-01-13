package z;

import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class f extends a {

    /* renamed from: f, reason: collision with root package name */
    public final Object[] f3837f;

    /* renamed from: g, reason: collision with root package name */
    public final i f3838g;

    public f(Object[] objArr, Object[] objArr2, int i4, int i5, int i6) {
        super(i4, i5);
        this.f3837f = objArr2;
        int i7 = (i5 - 1) & (-32);
        this.f3838g = new i(objArr, i4 > i7 ? i7 : i4, i7, i6);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        i iVar = this.f3838g;
        if (iVar.hasNext()) {
            this.f3821d++;
            return iVar.next();
        }
        int i4 = this.f3821d;
        this.f3821d = i4 + 1;
        return this.f3837f[i4 - iVar.f3822e];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f3821d;
        i iVar = this.f3838g;
        int i5 = iVar.f3822e;
        if (i4 <= i5) {
            this.f3821d = i4 - 1;
            return iVar.previous();
        }
        int i6 = i4 - 1;
        this.f3821d = i6;
        return this.f3837f[i6 - i5];
    }
}
