package e3;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class y extends e {

    /* renamed from: d, reason: collision with root package name */
    public final List f1136d;

    public y(List list) {
        p3.g.e(list, "delegate");
        this.f1136d = list;
    }

    @Override // e3.a
    public final int a() {
        return this.f1136d.size();
    }

    @Override // java.util.List
    public final Object get(int i4) {
        if (i4 >= 0 && i4 <= n.S(this)) {
            return this.f1136d.get(n.S(this) - i4);
        }
        throw new IndexOutOfBoundsException("Element index " + i4 + " must be in range [" + new s3.d(0, n.S(this), 1) + "].");
    }

    @Override // e3.e, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new x(this, 0);
    }

    @Override // e3.e, java.util.List
    public final ListIterator listIterator() {
        return new x(this, 0);
    }

    @Override // e3.e, java.util.List
    public final ListIterator listIterator(int i4) {
        return new x(this, i4);
    }
}
