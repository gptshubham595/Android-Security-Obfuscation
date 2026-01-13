package a4;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class x implements h3.d, j3.d {

    /* renamed from: d, reason: collision with root package name */
    public final h3.d f109d;

    /* renamed from: e, reason: collision with root package name */
    public final h3.i f110e;

    public x(h3.d dVar, h3.i iVar) {
        this.f109d = dVar;
        this.f110e = iVar;
    }

    @Override // j3.d
    public final j3.d e() {
        h3.d dVar = this.f109d;
        if (dVar instanceof j3.d) {
            return (j3.d) dVar;
        }
        return null;
    }

    @Override // h3.d
    public final h3.i j() {
        return this.f110e;
    }

    @Override // h3.d
    public final void n(Object obj) {
        this.f109d.n(obj);
    }
}
