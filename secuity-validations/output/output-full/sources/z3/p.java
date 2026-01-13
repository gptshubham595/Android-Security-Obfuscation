package z3;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class p implements z, e, a4.o {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f4042d;

    public p(b0 b0Var) {
        this.f4042d = b0Var;
    }

    @Override // a4.o
    public final e a(h3.i iVar, int i4, y3.a aVar) {
        return ((((i4 < 0 || i4 >= 2) && i4 != -2) || aVar != y3.a.f3775e) && !((i4 == 0 || i4 == -3) && aVar == y3.a.f3774d)) ? new a4.h(this, iVar, i4, aVar) : this;
    }

    @Override // z3.e
    public final Object c(f fVar, h3.d dVar) throws Throwable {
        this.f4042d.c(fVar, dVar);
        return i3.a.f1753d;
    }

    @Override // z3.z
    public final Object getValue() {
        return this.f4042d.getValue();
    }
}
