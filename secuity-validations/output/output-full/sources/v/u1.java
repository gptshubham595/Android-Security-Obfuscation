package v;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class u1 extends j3.i implements o3.e {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3370h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f3371i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u1(int i4, h3.d dVar, int i5) {
        super(i4, dVar);
        this.f3370h = i5;
    }

    @Override // o3.e
    public final Object g(Object obj, Object obj2) {
        switch (this.f3370h) {
            case 0:
                return ((u1) i((h3.d) obj2, (t1) obj)).l(d3.n.f1059a);
            default:
                return ((u1) i((h3.d) obj2, (z3.u) obj)).l(d3.n.f1059a);
        }
    }

    @Override // j3.a
    public final h3.d i(h3.d dVar, Object obj) {
        switch (this.f3370h) {
            case 0:
                u1 u1Var = new u1(2, dVar, 0);
                u1Var.f3371i = obj;
                return u1Var;
            default:
                u1 u1Var2 = new u1(2, dVar, 1);
                u1Var2.f3371i = obj;
                return u1Var2;
        }
    }

    @Override // j3.a
    public final Object l(Object obj) throws Throwable {
        switch (this.f3370h) {
            case 0:
                r3.a.M(obj);
                return Boolean.valueOf(((t1) this.f3371i) == t1.f3357d);
            default:
                r3.a.M(obj);
                return Boolean.valueOf(((z3.u) this.f3371i) != z3.u.f4059d);
        }
    }
}
