package a0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class q extends o {

    /* renamed from: g, reason: collision with root package name */
    public final g f34g;

    public q(g gVar) {
        this.f34g = gVar;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i4 = this.f32f;
        this.f32f = i4 + 2;
        Object[] objArr = this.f30d;
        return new b(this.f34g, objArr[i4], objArr[i4 + 1]);
    }
}
