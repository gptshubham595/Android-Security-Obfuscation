package c1;

import android.view.Choreographer;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class t0 extends j3.i implements o3.e {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f839h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t0(int i4, h3.d dVar, int i5) {
        super(i4, dVar);
        this.f839h = i5;
    }

    @Override // o3.e
    public final Object g(Object obj, Object obj2) throws Throwable {
        switch (this.f839h) {
            case 0:
                return ((t0) i((h3.d) obj2, (w3.s) obj)).l(d3.n.f1059a);
            default:
                t0 t0Var = (t0) i((h3.d) obj2, (v0.q) obj);
                d3.n nVar = d3.n.f1059a;
                t0Var.l(nVar);
                return nVar;
        }
    }

    @Override // j3.a
    public final h3.d i(h3.d dVar, Object obj) {
        switch (this.f839h) {
            case 0:
                return new t0(2, dVar, 0);
            default:
                return new t0(2, dVar, 1);
        }
    }

    @Override // j3.a
    public final Object l(Object obj) throws Throwable {
        switch (this.f839h) {
            case 0:
                r3.a.M(obj);
                return Choreographer.getInstance();
            default:
                r3.a.M(obj);
                return d3.n.f1059a;
        }
    }
}
