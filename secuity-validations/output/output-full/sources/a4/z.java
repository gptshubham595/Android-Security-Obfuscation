package a4;

import android.view.View;
import c1.r2;
import c1.w2;
import c1.z1;
import com.example.sample.R;
import v.u1;
import v.y1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class z extends j3.i implements o3.e {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f119h;

    /* renamed from: i, reason: collision with root package name */
    public int f120i;

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f121j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f122k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z(Object obj, Object obj2, h3.d dVar, int i4) {
        super(2, dVar);
        this.f119h = i4;
        this.f121j = obj;
        this.f122k = obj2;
    }

    @Override // o3.e
    public final Object g(Object obj, Object obj2) throws Throwable {
        switch (this.f119h) {
            case 0:
                return ((z) i((h3.d) obj2, obj)).l(d3.n.f1059a);
            case 1:
                return ((z) i((h3.d) obj2, (w3.s) obj)).l(d3.n.f1059a);
            default:
                ((z) i((h3.d) obj2, (w3.s) obj)).l(d3.n.f1059a);
                return i3.a.f1753d;
        }
    }

    @Override // j3.a
    public final h3.d i(h3.d dVar, Object obj) {
        switch (this.f119h) {
            case 0:
                z zVar = new z((z3.f) this.f122k, dVar);
                zVar.f121j = obj;
                return zVar;
            case 1:
                return new z((y1) this.f121j, (View) this.f122k, dVar, 1);
            default:
                return new z((z3.z) this.f121j, (z1) this.f122k, dVar, 2);
        }
    }

    @Override // j3.a
    public final Object l(Object obj) throws Throwable {
        switch (this.f119h) {
            case 0:
                int i4 = this.f120i;
                if (i4 == 0) {
                    r3.a.M(obj);
                    Object obj2 = this.f121j;
                    z3.f fVar = (z3.f) this.f122k;
                    this.f120i = 1;
                    Object objB = fVar.b(obj2, this);
                    i3.a aVar = i3.a.f1753d;
                    if (objB == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r3.a.M(obj);
                }
                return d3.n.f1059a;
            case 1:
                y1 y1Var = (y1) this.f121j;
                View view = (View) this.f122k;
                int i5 = this.f120i;
                d3.n nVar = d3.n.f1059a;
                h3.d dVar = null;
                try {
                    if (i5 == 0) {
                        r3.a.M(obj);
                        this.f120i = 1;
                        Object objE = z3.s.e(y1Var.f3444t, new u1(2, dVar, 0), this);
                        i3.a aVar2 = i3.a.f1753d;
                        if (objE != aVar2) {
                            objE = nVar;
                        }
                        if (objE == aVar2) {
                            return aVar2;
                        }
                    } else {
                        if (i5 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        r3.a.M(obj);
                    }
                    if (w2.b(view) != y1Var) {
                        return nVar;
                    }
                    view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
                    return nVar;
                } finally {
                    if (w2.b(view) == y1Var) {
                        view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
                    }
                }
            default:
                int i6 = this.f120i;
                if (i6 == 0) {
                    r3.a.M(obj);
                    z3.z zVar = (z3.z) this.f121j;
                    r2 r2Var = new r2((z1) this.f122k);
                    this.f120i = 1;
                    Object objC = zVar.c(r2Var, this);
                    i3.a aVar3 = i3.a.f1753d;
                    if (objC == aVar3) {
                        return aVar3;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r3.a.M(obj);
                }
                throw new d3.d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(z3.f fVar, h3.d dVar) {
        super(2, dVar);
        this.f119h = 0;
        this.f122k = fVar;
    }
}
