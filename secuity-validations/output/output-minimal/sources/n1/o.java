package n1;

import java.util.ArrayList;
import java.util.List;
import n1.d;
import q1.h;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class o implements w {

    /* renamed from: a, reason: collision with root package name */
    private final d f3676a;

    /* renamed from: b, reason: collision with root package name */
    private final List f3677b;

    /* renamed from: c, reason: collision with root package name */
    private final i3.g f3678c;

    /* renamed from: d, reason: collision with root package name */
    private final i3.g f3679d;

    /* renamed from: e, reason: collision with root package name */
    private final List f3680e;

    public o(d dVar, o2 o2Var, List list, y1.d dVar2, h.b bVar) {
        this.f3676a = dVar;
        this.f3677b = list;
        i3.k kVar = i3.k.f2813o;
        this.f3678c = i3.h.a(kVar, new u3.a() { // from class: n1.m
            @Override // u3.a
            public final Object a() {
                return Float.valueOf(o.k(this.f3671m));
            }
        });
        this.f3679d = i3.h.a(kVar, new u3.a() { // from class: n1.n
            @Override // u3.a
            public final Object a() {
                return Float.valueOf(o.j(this.f3675m));
            }
        });
        z zVarL = o2Var.L();
        List listI = f.i(dVar, zVarL);
        ArrayList arrayList = new ArrayList(listI.size());
        int size = listI.size();
        for (int i5 = 0; i5 < size; i5++) {
            d.c cVar = (d.c) listI.get(i5);
            d dVarJ = f.j(dVar, cVar.h(), cVar.f());
            z zVarL2 = l((z) cVar.g(), zVarL);
            String strI = dVarJ.i();
            o2 o2VarH = o2Var.H(zVarL2);
            List listB = dVarJ.b();
            if (listB == null) {
                listB = j3.q.k();
            }
            arrayList.add(new v(x.b(strI, o2VarH, listB, dVar2, bVar, p.b(i(), cVar.h(), cVar.f())), cVar.h(), cVar.f()));
        }
        this.f3680e = arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float j(o oVar) {
        Object obj;
        w wVarB;
        List list = oVar.f3680e;
        if (list.isEmpty()) {
            obj = null;
        } else {
            Object obj2 = list.get(0);
            float fC = ((v) obj2).b().c();
            int iM = j3.q.m(list);
            int i5 = 1;
            if (1 <= iM) {
                while (true) {
                    Object obj3 = list.get(i5);
                    float fC2 = ((v) obj3).b().c();
                    if (Float.compare(fC, fC2) < 0) {
                        obj2 = obj3;
                        fC = fC2;
                    }
                    if (i5 == iM) {
                        break;
                    }
                    i5++;
                }
            }
            obj = obj2;
        }
        v vVar = (v) obj;
        if (vVar == null || (wVarB = vVar.b()) == null) {
            return 0.0f;
        }
        return wVarB.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float k(o oVar) {
        Object obj;
        w wVarB;
        List list = oVar.f3680e;
        if (list.isEmpty()) {
            obj = null;
        } else {
            Object obj2 = list.get(0);
            float fA = ((v) obj2).b().a();
            int iM = j3.q.m(list);
            int i5 = 1;
            if (1 <= iM) {
                while (true) {
                    Object obj3 = list.get(i5);
                    float fA2 = ((v) obj3).b().a();
                    if (Float.compare(fA, fA2) < 0) {
                        obj2 = obj3;
                        fA = fA2;
                    }
                    if (i5 == iM) {
                        break;
                    }
                    i5++;
                }
            }
            obj = obj2;
        }
        v vVar = (v) obj;
        if (vVar == null || (wVarB = vVar.b()) == null) {
            return 0.0f;
        }
        return wVarB.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final z l(z zVar, z zVar2) {
        return !x1.k.j(zVar.i(), x1.k.f6062b.f()) ? zVar : z.b(zVar, 0, zVar2.i(), 0L, null, null, null, 0, 0, null, 509, null);
    }

    @Override // n1.w
    public float a() {
        return ((Number) this.f3678c.getValue()).floatValue();
    }

    @Override // n1.w
    public boolean b() {
        List list = this.f3680e;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (((v) list.get(i5)).b().b()) {
                return true;
            }
        }
        return false;
    }

    @Override // n1.w
    public float c() {
        return ((Number) this.f3679d.getValue()).floatValue();
    }

    public final d g() {
        return this.f3676a;
    }

    public final List h() {
        return this.f3680e;
    }

    public final List i() {
        return this.f3677b;
    }
}
