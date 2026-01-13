package a4;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class f extends j3.i implements o3.e {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f70h;

    /* renamed from: i, reason: collision with root package name */
    public int f71i;

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f72j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ g f73k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(g gVar, h3.d dVar, int i4) {
        super(2, dVar);
        this.f70h = i4;
        this.f73k = gVar;
    }

    @Override // o3.e
    public final Object g(Object obj, Object obj2) {
        switch (this.f70h) {
            case 0:
                return ((f) i((h3.d) obj2, (y3.p) obj)).l(d3.n.f1059a);
            default:
                return ((f) i((h3.d) obj2, (z3.f) obj)).l(d3.n.f1059a);
        }
    }

    @Override // j3.a
    public final h3.d i(h3.d dVar, Object obj) {
        switch (this.f70h) {
            case 0:
                f fVar = new f(this.f73k, dVar, 0);
                fVar.f72j = obj;
                return fVar;
            default:
                f fVar2 = new f(this.f73k, dVar, 1);
                fVar2.f72j = obj;
                return fVar2;
        }
    }

    @Override // j3.a
    public final Object l(Object obj) throws Throwable {
        switch (this.f70h) {
            case 0:
                int i4 = this.f71i;
                d3.n nVar = d3.n.f1059a;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r3.a.M(obj);
                    return nVar;
                }
                r3.a.M(obj);
                y3.p pVar = (y3.p) this.f72j;
                this.f71i = 1;
                Object objE = this.f73k.e(new w(pVar), this);
                i3.a aVar = i3.a.f1753d;
                if (objE != aVar) {
                    objE = nVar;
                }
                return objE == aVar ? aVar : nVar;
            default:
                int i5 = this.f71i;
                if (i5 == 0) {
                    r3.a.M(obj);
                    z3.f fVar = (z3.f) this.f72j;
                    this.f71i = 1;
                    Object objE2 = this.f73k.e(fVar, this);
                    i3.a aVar2 = i3.a.f1753d;
                    if (objE2 == aVar2) {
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
}
