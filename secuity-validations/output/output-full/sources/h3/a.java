package h3;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class a implements g {

    /* renamed from: d, reason: collision with root package name */
    public final h f1450d;

    public a(h hVar) {
        this.f1450d = hVar;
    }

    @Override // h3.i
    public g c(h hVar) {
        return r3.a.w(this, hVar);
    }

    @Override // h3.g
    public final h getKey() {
        return this.f1450d;
    }

    @Override // h3.i
    public i q(h hVar) {
        return r3.a.F(this, hVar);
    }

    @Override // h3.i
    public final Object s(Object obj, o3.e eVar) {
        return eVar.g(obj, this);
    }

    @Override // h3.i
    public final i t(i iVar) {
        return r3.a.G(this, iVar);
    }
}
