package u3;

import java.util.Iterator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class h implements Iterator, q3.a {

    /* renamed from: d, reason: collision with root package name */
    public final Iterator f3127d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f3128e;

    public h(i iVar) {
        this.f3128e = iVar;
        this.f3127d = new v3.a((i) iVar.f3130b);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3127d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return ((b1.a) this.f3128e.f3131c).h(this.f3127d.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
