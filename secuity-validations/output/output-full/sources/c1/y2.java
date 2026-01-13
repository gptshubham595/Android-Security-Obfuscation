package c1;

import android.view.View;
import com.example.sample.R;
import java.util.Set;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class y2 extends p3.h implements o3.e {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f961e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z2 f962f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o3.e f963g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y2(z2 z2Var, o3.e eVar, int i4) {
        super(2);
        this.f961e = i4;
        this.f962f = z2Var;
        this.f963g = eVar;
    }

    @Override // o3.e
    public final Object g(Object obj, Object obj2) {
        switch (this.f961e) {
            case 0:
                v.q qVar = (v.q) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (qVar.M(iIntValue & 1, (iIntValue & 3) != 2)) {
                    s0.a(this.f962f.f967d, this.f963g, qVar, 0);
                } else {
                    qVar.P();
                }
                break;
            default:
                v.q qVar2 = (v.q) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                if (qVar2.M(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    z2 z2Var = this.f962f;
                    w wVar = z2Var.f967d;
                    Object tag = wVar.getTag(R.id.inspection_slot_table_set);
                    h3.d dVar = null;
                    Set set = (!(tag instanceof Set) || ((tag instanceof q3.a) && !(tag instanceof q3.d))) ? null : (Set) tag;
                    if (set == null) {
                        Object parent = wVar.getParent();
                        View view = parent instanceof View ? (View) parent : null;
                        Object tag2 = view != null ? view.getTag(R.id.inspection_slot_table_set) : null;
                        set = (!(tag2 instanceof Set) || ((tag2 instanceof q3.a) && !(tag2 instanceof q3.d))) ? null : (Set) tag2;
                    }
                    if (set != null) {
                        v.w wVar2 = qVar2.U;
                        if (wVar2 == null) {
                            wVar2 = new v.w(qVar2.f3304h);
                            qVar2.U = wVar2;
                        }
                        set.add(wVar2);
                        qVar2.f3313q = true;
                        qVar2.C = true;
                        qVar2.f3299c.b();
                        qVar2.H.b();
                        v.f2 f2Var = qVar2.I;
                        v.c2 c2Var = f2Var.f3197a;
                        f2Var.f3201e = c2Var.f3168m;
                        f2Var.f3202f = c2Var.f3169n;
                    }
                    boolean zF = qVar2.f(z2Var);
                    Object objJ = qVar2.J();
                    v.u0 u0Var = v.k.f3242a;
                    if (zF || objJ == u0Var) {
                        objJ = new x2(z2Var, dVar, 0);
                        qVar2.b0(objJ);
                    }
                    v.y.d(wVar, (o3.e) objJ, qVar2);
                    boolean zF2 = qVar2.f(z2Var);
                    Object objJ2 = qVar2.J();
                    if (zF2 || objJ2 == u0Var) {
                        objJ2 = new x2(z2Var, dVar, 1);
                        qVar2.b0(objJ2);
                    }
                    v.y.d(wVar, (o3.e) objJ2, qVar2);
                    v.y.a(g0.f.f1310a.a(set), d0.k.d(-280240369, new y2(z2Var, this.f963g, 0), qVar2), qVar2, 56);
                } else {
                    qVar2.P();
                }
                break;
        }
        return d3.n.f1059a;
    }
}
