package i;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d0 extends j3.h implements o3.e {

    /* renamed from: f, reason: collision with root package name */
    public b0.c f1485f;

    /* renamed from: g, reason: collision with root package name */
    public e0 f1486g;

    /* renamed from: h, reason: collision with root package name */
    public long[] f1487h;

    /* renamed from: i, reason: collision with root package name */
    public int f1488i;

    /* renamed from: j, reason: collision with root package name */
    public int f1489j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f1490k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ e0 f1491l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ b0.c f1492m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(e0 e0Var, b0.c cVar, h3.d dVar) {
        super(dVar);
        this.f1491l = e0Var;
        this.f1492m = cVar;
    }

    @Override // o3.e
    public final Object g(Object obj, Object obj2) {
        return ((d0) i((h3.d) obj2, (u3.e) obj)).l(d3.n.f1059a);
    }

    @Override // j3.a
    public final h3.d i(h3.d dVar, Object obj) {
        d0 d0Var = new d0(this.f1491l, this.f1492m, dVar);
        d0Var.f1490k = obj;
        return d0Var;
    }

    @Override // j3.a
    public final Object l(Object obj) throws Throwable {
        u3.e eVar;
        e0 e0Var;
        long[] jArr;
        int i4;
        b0.c cVar;
        int i5 = this.f1489j;
        if (i5 == 0) {
            r3.a.M(obj);
            eVar = (u3.e) this.f1490k;
            e0Var = this.f1491l;
            c0 c0Var = e0Var.f1495e;
            jArr = c0Var.f1475c;
            i4 = c0Var.f1477e;
            cVar = this.f1492m;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i4 = this.f1488i;
            jArr = this.f1487h;
            e0Var = this.f1486g;
            cVar = this.f1485f;
            eVar = (u3.e) this.f1490k;
            r3.a.M(obj);
        }
        if (i4 == Integer.MAX_VALUE) {
            return d3.n.f1059a;
        }
        int i6 = (int) ((jArr[i4] >> 31) & 2147483647L);
        cVar.f303e = i4;
        Object obj2 = e0Var.f1495e.f1474b[i4];
        this.f1490k = eVar;
        this.f1485f = cVar;
        this.f1486g = e0Var;
        this.f1487h = jArr;
        this.f1488i = i6;
        this.f1489j = 1;
        eVar.b(obj2, this);
        return i3.a.f1753d;
    }
}
