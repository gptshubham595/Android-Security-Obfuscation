package d0;

import i3.x;
import java.util.ArrayList;
import java.util.List;
import v.r3;
import v.u2;
import v.x2;
import v3.d0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class e implements b {

    /* renamed from: m, reason: collision with root package name */
    private final int f1527m;

    /* renamed from: n, reason: collision with root package name */
    private final boolean f1528n;

    /* renamed from: o, reason: collision with root package name */
    private Object f1529o;

    /* renamed from: p, reason: collision with root package name */
    private u2 f1530p;

    /* renamed from: q, reason: collision with root package name */
    private List f1531q;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* synthetic */ class a extends v3.a implements u3.p {
        a(Object obj) {
            super(2, obj, e.class, "invoke", "invoke(Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", 8);
        }

        public final void c(v.l lVar, int i5) {
            ((e) this.f5590m).k(lVar, i5);
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            c((v.l) obj, ((Number) obj2).intValue());
            return x.f2830a;
        }
    }

    public e(int i5, boolean z4, Object obj) {
        this.f1527m = i5;
        this.f1528n = z4;
        this.f1529o = obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x l(e eVar, Object obj, int i5, v.l lVar, int i6) {
        eVar.j(obj, lVar, x2.a(i5) | 1);
        return x.f2830a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x n(e eVar, Object obj, Object obj2, int i5, v.l lVar, int i6) {
        eVar.g(obj, obj2, lVar, x2.a(i5) | 1);
        return x.f2830a;
    }

    private final void o(v.l lVar) {
        u2 u2VarB;
        if (!this.f1528n || (u2VarB = lVar.b()) == null) {
            return;
        }
        lVar.e(u2VarB);
        if (f.e(this.f1530p, u2VarB)) {
            this.f1530p = u2VarB;
            return;
        }
        List list = this.f1531q;
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            this.f1531q = arrayList;
            arrayList.add(u2VarB);
            return;
        }
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (f.e((u2) list.get(i5), u2VarB)) {
                list.set(i5, u2VarB);
                return;
            }
        }
        list.add(u2VarB);
    }

    private final void p() {
        if (this.f1528n) {
            u2 u2Var = this.f1530p;
            if (u2Var != null) {
                u2Var.invalidate();
                this.f1530p = null;
            }
            List list = this.f1531q;
            if (list != null) {
                int size = list.size();
                for (int i5 = 0; i5 < size; i5++) {
                    ((u2) list.get(i5)).invalidate();
                }
                list.clear();
            }
        }
    }

    @Override // u3.q
    public /* bridge */ /* synthetic */ Object e(Object obj, Object obj2, Object obj3) {
        return j(obj, (v.l) obj2, ((Number) obj3).intValue());
    }

    @Override // u3.p
    public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
        return k((v.l) obj, ((Number) obj2).intValue());
    }

    public Object g(final Object obj, final Object obj2, v.l lVar, final int i5) {
        v.l lVarY = lVar.y(this.f1527m);
        o(lVarY);
        int iC = lVarY.L(this) ? f.c(2) : f.f(2);
        Object obj3 = this.f1529o;
        v3.n.c(obj3, "null cannot be cast to non-null type kotlin.Function4<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        Object objM = ((u3.r) d0.c(obj3, 4)).m(obj, obj2, lVarY, Integer.valueOf(iC | i5));
        r3 r3VarO = lVarY.O();
        if (r3VarO != null) {
            r3VarO.a(new u3.p() { // from class: d0.d
                @Override // u3.p
                public final Object f(Object obj4, Object obj5) {
                    return e.n(this.f1523m, obj, obj2, i5, (v.l) obj4, ((Integer) obj5).intValue());
                }
            });
        }
        return objM;
    }

    public Object j(final Object obj, v.l lVar, final int i5) {
        v.l lVarY = lVar.y(this.f1527m);
        o(lVarY);
        int iC = lVarY.L(this) ? f.c(1) : f.f(1);
        Object obj2 = this.f1529o;
        v3.n.c(obj2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        Object objE = ((u3.q) d0.c(obj2, 3)).e(obj, lVarY, Integer.valueOf(iC | i5));
        r3 r3VarO = lVarY.O();
        if (r3VarO != null) {
            r3VarO.a(new u3.p() { // from class: d0.c
                @Override // u3.p
                public final Object f(Object obj3, Object obj4) {
                    return e.l(this.f1520m, obj, i5, (v.l) obj3, ((Integer) obj4).intValue());
                }
            });
        }
        return objE;
    }

    public Object k(v.l lVar, int i5) {
        v.l lVarY = lVar.y(this.f1527m);
        o(lVarY);
        int iC = i5 | (lVarY.L(this) ? f.c(0) : f.f(0));
        Object obj = this.f1529o;
        v3.n.c(obj, "null cannot be cast to non-null type kotlin.Function2<@[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        Object objF = ((u3.p) d0.c(obj, 2)).f(lVarY, Integer.valueOf(iC));
        r3 r3VarO = lVarY.O();
        if (r3VarO != null) {
            r3VarO.a(new a(this));
        }
        return objF;
    }

    @Override // u3.r
    public /* bridge */ /* synthetic */ Object m(Object obj, Object obj2, Object obj3, Object obj4) {
        return g(obj, obj2, (v.l) obj3, ((Number) obj4).intValue());
    }

    public final void q(Object obj) {
        if (v3.n.a(this.f1529o, obj)) {
            return;
        }
        boolean z4 = this.f1529o == null;
        this.f1529o = obj;
        if (z4) {
            return;
        }
        p();
    }
}
