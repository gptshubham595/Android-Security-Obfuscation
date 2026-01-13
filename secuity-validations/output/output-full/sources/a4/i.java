package a4;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class i extends j3.i implements o3.e {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f78h = 1;

    /* renamed from: i, reason: collision with root package name */
    public int f79i;

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f80j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ l f81k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ z3.f f82l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar, z3.f fVar, h3.d dVar) {
        super(2, dVar);
        this.f81k = lVar;
        this.f82l = fVar;
    }

    @Override // o3.e
    public final Object g(Object obj, Object obj2) {
        w3.s sVar = (w3.s) obj;
        h3.d dVar = (h3.d) obj2;
        switch (this.f78h) {
        }
        return ((i) i(dVar, sVar)).l(d3.n.f1059a);
    }

    @Override // j3.a
    public final h3.d i(h3.d dVar, Object obj) {
        switch (this.f78h) {
            case 0:
                return new i(this.f81k, this.f82l, this.f80j, dVar);
            default:
                i iVar = new i(this.f81k, this.f82l, dVar);
                iVar.f80j = obj;
                return iVar;
        }
    }

    /* JADX WARN: Type inference failed for: r7v2, types: [j3.i, o3.f] */
    @Override // j3.a
    public final Object l(Object obj) throws Throwable {
        switch (this.f78h) {
            case 0:
                int i4 = this.f79i;
                if (i4 == 0) {
                    r3.a.M(obj);
                    ?? r7 = this.f81k.f92h;
                    Object obj2 = this.f80j;
                    this.f79i = 1;
                    Object objF = r7.f(this.f82l, obj2, this);
                    i3.a aVar = i3.a.f1753d;
                    if (objF == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r3.a.M(obj);
                }
                return d3.n.f1059a;
            default:
                int i5 = this.f79i;
                if (i5 == 0) {
                    r3.a.M(obj);
                    w3.s sVar = (w3.s) this.f80j;
                    p3.n nVar = new p3.n();
                    l lVar = this.f81k;
                    z3.e eVar = lVar.f77g;
                    k kVar = new k(nVar, sVar, lVar, this.f82l);
                    this.f79i = 1;
                    Object objC = eVar.c(kVar, this);
                    i3.a aVar2 = i3.a.f1753d;
                    if (objC == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r3.a.M(obj);
                }
                return d3.n.f1059a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar, z3.f fVar, Object obj, h3.d dVar) {
        super(2, dVar);
        this.f81k = lVar;
        this.f82l = fVar;
        this.f80j = obj;
    }
}
