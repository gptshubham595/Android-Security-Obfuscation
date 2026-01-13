package v;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class u0 implements h3.h, k2 {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ u0 f3364e = new u0(0);

    /* renamed from: f, reason: collision with root package name */
    public static final u0 f3365f = new u0(1);

    /* renamed from: g, reason: collision with root package name */
    public static final u0 f3366g = new u0(2);

    /* renamed from: h, reason: collision with root package name */
    public static final u0 f3367h = new u0(3);

    /* renamed from: i, reason: collision with root package name */
    public static final u0 f3368i = new u0(4);

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3369d;

    public /* synthetic */ u0(int i4) {
        this.f3369d = i4;
    }

    public static final void b(u0 u0Var) {
        z3.b0 b0Var;
        Object obj;
        b0.b bVar;
        z3.b0 b0Var2 = y1.f3423x;
        do {
            b0Var = y1.f3423x;
            obj = (y.b) b0Var.getValue();
            bVar = (b0.b) obj;
            a0.c cVarA = bVar.f301f;
            b0.a aVar = (b0.a) cVarA.get(u0Var);
            if (aVar != null) {
                Object obj2 = aVar.f296a;
                Object obj3 = aVar.f297b;
                a0.n nVar = cVarA.f6d;
                a0.n nVarV = nVar.v(u0Var != null ? u0Var.hashCode() : 0, 0, u0Var);
                if (nVar != nVarV) {
                    cVarA = nVarV == null ? a0.c.f5f : new a0.c(nVarV, cVarA.f7e - 1);
                }
                c0.b bVar2 = c0.b.f643a;
                if (obj2 != bVar2) {
                    Object obj4 = cVarA.get(obj2);
                    p3.g.b(obj4);
                    cVarA = cVarA.a(obj2, new b0.a(((b0.a) obj4).f296a, obj3));
                }
                if (obj3 != bVar2) {
                    Object obj5 = cVarA.get(obj3);
                    p3.g.b(obj5);
                    cVarA = cVarA.a(obj3, new b0.a(obj2, ((b0.a) obj5).f297b));
                }
                Object obj6 = obj2 != bVar2 ? bVar.f299d : obj3;
                if (obj3 != bVar2) {
                    obj2 = bVar.f300e;
                }
                bVar = new b0.b(obj6, obj2, cVarA);
            }
            if (obj == bVar) {
                return;
            }
            Object obj7 = a4.c.f64b;
            if (obj == null) {
                obj = obj7;
            }
        } while (!b0Var.i(obj, bVar));
    }

    @Override // v.k2
    public boolean a(Object obj, Object obj2) {
        switch (this.f3369d) {
            case 1:
                return false;
            case 2:
                return obj == obj2;
            default:
                return p3.g.a(obj, obj2);
        }
    }

    public String toString() {
        switch (this.f3369d) {
            case 1:
                return "NeverEqualPolicy";
            case 2:
                return "ReferentialEqualityPolicy";
            case 3:
            default:
                return super.toString();
            case 4:
                return "StructuralEqualityPolicy";
            case 5:
                return "Empty";
        }
    }
}
