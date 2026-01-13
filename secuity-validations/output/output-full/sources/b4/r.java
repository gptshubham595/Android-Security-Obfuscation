package b4;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public class r extends w3.a implements j3.d {

    /* renamed from: g, reason: collision with root package name */
    public final j3.c f630g;

    public r(h3.i iVar, j3.c cVar) {
        super(iVar, true);
        this.f630g = cVar;
    }

    @Override // w3.u0
    public final boolean M() {
        return true;
    }

    @Override // j3.d
    public final j3.d e() {
        j3.c cVar = this.f630g;
        if (cVar != null) {
            return cVar;
        }
        return null;
    }

    @Override // w3.u0
    public void u(Object obj) {
        a.h(r3.a.D(this.f630g), w3.u.j(obj));
    }

    @Override // w3.u0
    public void v(Object obj) {
        this.f630g.n(w3.u.j(obj));
    }
}
