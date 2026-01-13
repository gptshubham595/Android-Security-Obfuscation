package d0;

import java.util.ArrayList;
import v.q;
import v.r1;
import v.y;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class f implements b {

    /* renamed from: d, reason: collision with root package name */
    public final int f1019d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f1020e;

    /* renamed from: f, reason: collision with root package name */
    public Object f1021f;

    /* renamed from: g, reason: collision with root package name */
    public r1 f1022g;

    /* renamed from: h, reason: collision with root package name */
    public ArrayList f1023h;

    public f(int i4, boolean z4, Object obj) {
        this.f1019d = i4;
        this.f1020e = z4;
        this.f1021f = obj;
    }

    public final Object b(final Object obj, final Object obj2, q qVar, final int i4) {
        qVar.U(this.f1019d);
        j(qVar);
        int iA = qVar.d(this) ? k.a(2, 2) : k.a(1, 2);
        Object obj3 = this.f1021f;
        p3.g.c(obj3, "null cannot be cast to non-null type kotlin.Function4<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        p3.q.b(4, obj3);
        Object objD = ((o3.g) obj3).d(obj, obj2, qVar, Integer.valueOf(iA | i4));
        r1 r1VarQ = qVar.q();
        if (r1VarQ != null) {
            r1VarQ.f3339d = new o3.e() { // from class: d0.d
                @Override // o3.e
                public final Object g(Object obj4, Object obj5) {
                    ((Integer) obj5).intValue();
                    int iP = y.p(i4) | 1;
                    this.f1008d.b(obj, obj2, (q) obj4, iP);
                    return d3.n.f1059a;
                }
            };
        }
        return objD;
    }

    @Override // o3.g
    public final /* bridge */ /* synthetic */ Object d(Object obj, Object obj2, Object obj3, Object obj4) {
        return b(obj, obj2, (q) obj3, ((Number) obj4).intValue());
    }

    public final Object e(Object obj, q qVar, int i4) {
        qVar.U(this.f1019d);
        j(qVar);
        int iA = qVar.d(this) ? k.a(2, 1) : k.a(1, 1);
        Object obj2 = this.f1021f;
        p3.g.c(obj2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        p3.q.b(3, obj2);
        Object objF = ((o3.f) obj2).f(obj, qVar, Integer.valueOf(iA | i4));
        r1 r1VarQ = qVar.q();
        if (r1VarQ != null) {
            r1VarQ.f3339d = new c(i4, 0, this, obj);
        }
        return objF;
    }

    @Override // o3.f
    public final /* bridge */ /* synthetic */ Object f(Object obj, Object obj2, Object obj3) {
        return e(obj, (q) obj2, ((Number) obj3).intValue());
    }

    @Override // o3.e
    public final /* bridge */ /* synthetic */ Object g(Object obj, Object obj2) {
        return i((q) obj, ((Number) obj2).intValue());
    }

    public final Object i(q qVar, int i4) {
        qVar.U(this.f1019d);
        j(qVar);
        int iA = i4 | (qVar.d(this) ? k.a(2, 0) : k.a(1, 0));
        Object obj = this.f1021f;
        p3.g.c(obj, "null cannot be cast to non-null type kotlin.Function2<@[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        p3.q.b(2, obj);
        Object objG = ((o3.e) obj).g(qVar, Integer.valueOf(iA));
        r1 r1VarQ = qVar.q();
        if (r1VarQ != null) {
            r1VarQ.f3339d = new e(2, this, f.class, "invoke", "invoke(Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;");
        }
        return objG;
    }

    public final void j(q qVar) {
        r1 r1VarV;
        if (!this.f1020e || (r1VarV = qVar.v()) == null) {
            return;
        }
        r1VarV.f3337b |= 1;
        if (k.e(this.f1022g, r1VarV)) {
            this.f1022g = r1VarV;
            return;
        }
        ArrayList arrayList = this.f1023h;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.f1023h = arrayList2;
            arrayList2.add(r1VarV);
            return;
        }
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (k.e((r1) arrayList.get(i4), r1VarV)) {
                arrayList.set(i4, r1VarV);
                return;
            }
        }
        arrayList.add(r1VarV);
    }
}
