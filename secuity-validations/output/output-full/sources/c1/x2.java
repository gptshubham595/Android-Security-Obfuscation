package c1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class x2 extends j3.i implements o3.e {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f953h;

    /* renamed from: i, reason: collision with root package name */
    public int f954i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f955j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x2(Object obj, h3.d dVar, int i4) {
        super(2, dVar);
        this.f953h = i4;
        this.f955j = obj;
    }

    @Override // o3.e
    public final Object g(Object obj, Object obj2) {
        w3.s sVar = (w3.s) obj;
        h3.d dVar = (h3.d) obj2;
        switch (this.f953h) {
        }
        return ((x2) i(dVar, sVar)).l(d3.n.f1059a);
    }

    @Override // j3.a
    public final h3.d i(h3.d dVar, Object obj) {
        switch (this.f953h) {
            case 0:
                return new x2((z2) this.f955j, dVar, 0);
            case 1:
                return new x2((z2) this.f955j, dVar, 1);
            default:
                return new x2((v0.q) this.f955j, dVar, 2);
        }
    }

    /* JADX WARN: Type inference failed for: r4v18, types: [j3.i, o3.e] */
    @Override // j3.a
    public final Object l(Object obj) throws Throwable {
        switch (this.f953h) {
            case 0:
                int i4 = this.f954i;
                d3.n nVar = d3.n.f1059a;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r3.a.M(obj);
                    return nVar;
                }
                r3.a.M(obj);
                w wVar = ((z2) this.f955j).f967d;
                this.f954i = 1;
                Object objC = wVar.f907v.c(this);
                i3.a aVar = i3.a.f1753d;
                if (objC != aVar) {
                    objC = nVar;
                }
                return objC == aVar ? aVar : nVar;
            case 1:
                int i5 = this.f954i;
                d3.n nVar2 = d3.n.f1059a;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r3.a.M(obj);
                    return nVar2;
                }
                r3.a.M(obj);
                w wVar2 = ((z2) this.f955j).f967d;
                this.f954i = 1;
                Object objE = wVar2.f909w.e(this);
                i3.a aVar2 = i3.a.f1753d;
                if (objE != aVar2) {
                    objE = nVar2;
                }
                return objE == aVar2 ? aVar2 : nVar2;
            default:
                v0.q qVar = (v0.q) this.f955j;
                int i6 = this.f954i;
                if (i6 == 0) {
                    r3.a.M(obj);
                    v0.n nVar3 = qVar.f3518t;
                    this.f954i = 2;
                    Object objG = nVar3.f3513a.g(qVar, this);
                    i3.a aVar3 = i3.a.f1753d;
                    if (objG == aVar3) {
                        return aVar3;
                    }
                } else {
                    if (i6 != 1 && i6 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r3.a.M(obj);
                }
                return d3.n.f1059a;
        }
    }
}
