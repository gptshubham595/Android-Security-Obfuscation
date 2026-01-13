package z3;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class n extends j3.i implements o3.e {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f4036h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f4037i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ e f4038j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ b0 f4039k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Float f4040l;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f4041m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(e eVar, b0 b0Var, Float f4, h3.d dVar) {
        super(2, dVar);
        this.f4038j = eVar;
        this.f4039k = b0Var;
        this.f4040l = f4;
    }

    @Override // o3.e
    public final Object g(Object obj, Object obj2) {
        switch (this.f4036h) {
            case 0:
                return ((n) i((h3.d) obj2, (u) obj)).l(d3.n.f1059a);
            default:
                return ((n) i((h3.d) obj2, (w3.s) obj)).l(d3.n.f1059a);
        }
    }

    @Override // j3.a
    public final h3.d i(h3.d dVar, Object obj) {
        switch (this.f4036h) {
            case 0:
                n nVar = new n(this.f4038j, this.f4039k, this.f4040l, dVar);
                nVar.f4041m = obj;
                return nVar;
            default:
                return new n((y) this.f4041m, this.f4038j, this.f4039k, this.f4040l, dVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    @Override // j3.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(java.lang.Object r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z3.n.l(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(y yVar, e eVar, b0 b0Var, Float f4, h3.d dVar) {
        super(2, dVar);
        this.f4041m = yVar;
        this.f4038j = eVar;
        this.f4039k = b0Var;
        this.f4040l = f4;
    }
}
