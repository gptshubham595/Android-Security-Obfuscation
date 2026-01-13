package e1;

import e.b;
import j3.q;
import java.util.ArrayList;
import java.util.List;
import k1.k;
import k1.l;
import k1.r;
import k1.w;
import l2.v;
import o0.f;
import v3.o;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: e1.a$a, reason: collision with other inner class name */
    static final class C0032a extends o implements u3.a {

        /* renamed from: n, reason: collision with root package name */
        public static final C0032a f1915n = new C0032a();

        C0032a() {
            super(0);
        }

        @Override // u3.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Boolean a() {
            return Boolean.FALSE;
        }
    }

    private static final boolean a(List list) {
        List listK;
        long jO;
        if (list.size() < 2) {
            return true;
        }
        if (list.size() <= 1) {
            listK = q.k();
        } else {
            ArrayList arrayList = new ArrayList();
            Object obj = list.get(0);
            int iM = q.m(list);
            int i5 = 0;
            while (i5 < iM) {
                i5++;
                Object obj2 = list.get(i5);
                r rVar = (r) obj2;
                r rVar2 = (r) obj;
                arrayList.add(f.d(f.e((Float.floatToRawIntBits(Math.abs(Float.intBitsToFloat((int) (rVar2.k().d() >> 32)) - Float.intBitsToFloat((int) (rVar.k().d() >> 32)))) << 32) | (Float.floatToRawIntBits(Math.abs(Float.intBitsToFloat((int) (rVar2.k().d() & 4294967295L)) - Float.intBitsToFloat((int) (rVar.k().d() & 4294967295L)))) & 4294967295L))));
                obj = obj2;
            }
            listK = arrayList;
        }
        if (listK.size() == 1) {
            jO = ((f) q.F(listK)).o();
        } else {
            if (listK.isEmpty()) {
                a2.a.e("Empty collection can't be reduced.");
            }
            Object objF = q.F(listK);
            int iM2 = q.m(listK);
            if (1 <= iM2) {
                int i6 = 1;
                while (true) {
                    objF = f.d(f.m(((f) objF).o(), ((f) listK.get(i6)).o()));
                    if (i6 == iM2) {
                        break;
                    }
                    i6++;
                }
            }
            jO = ((f) objF).o();
        }
        return Float.intBitsToFloat((int) (4294967295L & jO)) < Float.intBitsToFloat((int) (jO >> 32));
    }

    public static final void b(r rVar, v vVar) {
        k kVarP = rVar.p();
        w wVar = w.f3158a;
        b.a(l.a(kVarP, wVar.a()));
        ArrayList arrayList = new ArrayList();
        if (l.a(rVar.p(), wVar.B()) != null) {
            List listV = rVar.v();
            int size = listV.size();
            for (int i5 = 0; i5 < size; i5++) {
                r rVar2 = (r) listV.get(i5);
                if (rVar2.p().d(w.f3158a.C())) {
                    arrayList.add(rVar2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        boolean zA = a(arrayList);
        vVar.m0(v.f.a(zA ? 1 : arrayList.size(), zA ? arrayList.size() : 1, false, 0));
    }

    public static final void c(r rVar, v vVar) {
        k kVarP = rVar.p();
        w wVar = w.f3158a;
        b.a(l.a(kVarP, wVar.b()));
        r rVarT = rVar.t();
        if (rVarT == null || l.a(rVarT.p(), wVar.B()) == null) {
            return;
        }
        b.a(l.a(rVarT.p(), wVar.a()));
        if (rVar.p().d(wVar.C())) {
            ArrayList arrayList = new ArrayList();
            List listV = rVarT.v();
            int size = listV.size();
            int i5 = 0;
            for (int i6 = 0; i6 < size; i6++) {
                r rVar2 = (r) listV.get(i6);
                if (rVar2.p().d(w.f3158a.C())) {
                    arrayList.add(rVar2);
                    if (rVar2.s().y0() < rVar.s().y0()) {
                        i5++;
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            boolean zA = a(arrayList);
            v.g gVarA = v.g.a(zA ? 0 : i5, 1, zA ? i5 : 0, 1, false, ((Boolean) rVar.p().l(w.f3158a.C(), C0032a.f1915n)).booleanValue());
            if (gVarA != null) {
                vVar.n0(gVarA);
            }
        }
    }
}
