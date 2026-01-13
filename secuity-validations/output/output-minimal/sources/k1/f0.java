package k1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class f0 {

    /* renamed from: a, reason: collision with root package name */
    private static final Comparator[] f3097a;

    /* renamed from: b, reason: collision with root package name */
    private static final u3.p f3098b;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.p {

        /* renamed from: n, reason: collision with root package name */
        public static final a f3099n = new a();

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        /* renamed from: k1.f0$a$a, reason: collision with other inner class name */
        static final class C0055a extends v3.o implements u3.a {

            /* renamed from: n, reason: collision with root package name */
            public static final C0055a f3100n = new C0055a();

            C0055a() {
                super(0);
            }

            @Override // u3.a
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Float a() {
                return Float.valueOf(0.0f);
            }
        }

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        static final class b extends v3.o implements u3.a {

            /* renamed from: n, reason: collision with root package name */
            public static final b f3101n = new b();

            b() {
                super(0);
            }

            @Override // u3.a
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Float a() {
                return Float.valueOf(0.0f);
            }
        }

        a() {
            super(2);
        }

        @Override // u3.p
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Integer f(r rVar, r rVar2) {
            k kVarY = rVar.y();
            w wVar = w.f3158a;
            return Integer.valueOf(Float.compare(((Number) kVarY.l(wVar.K(), C0055a.f3100n)).floatValue(), ((Number) rVar2.y().l(wVar.K(), b.f3101n)).floatValue()));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.a {

        /* renamed from: n, reason: collision with root package name */
        public static final b f3102n = new b();

        b() {
            super(0);
        }

        @Override // u3.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Boolean a() {
            return Boolean.FALSE;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class c implements Comparator {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Comparator f3103a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Comparator f3104b;

        public c(Comparator comparator, Comparator comparator2) {
            this.f3103a = comparator;
            this.f3104b = comparator2;
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int iCompare = this.f3103a.compare(obj, obj2);
            return iCompare != 0 ? iCompare : this.f3104b.compare(((r) obj).s(), ((r) obj2).s());
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class d implements Comparator {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Comparator f3105a;

        public d(Comparator comparator) {
            this.f3105a = comparator;
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int iCompare = this.f3105a.compare(obj, obj2);
            return iCompare != 0 ? iCompare : l3.a.d(Integer.valueOf(((r) obj).q()), Integer.valueOf(((r) obj2).q()));
        }
    }

    static {
        Comparator[] comparatorArr = new Comparator[2];
        int i5 = 0;
        while (i5 < 2) {
            comparatorArr[i5] = new d(new c(i5 == 0 ? g.f3106a : k1.d.f3079a, d1.g0.f1644c0.b()));
            i5++;
        }
        f3097a = comparatorArr;
        f3098b = a.f3099n;
    }

    private static final void b(r rVar, ArrayList arrayList, u3.l lVar, u3.l lVar2, i.d0 d0Var) {
        boolean zBooleanValue = ((Boolean) rVar.y().l(w.f3158a.t(), b.f3102n)).booleanValue();
        if ((zBooleanValue || ((Boolean) lVar2.i(rVar)).booleanValue()) && ((Boolean) lVar.i(rVar)).booleanValue()) {
            arrayList.add(rVar);
        }
        if (zBooleanValue) {
            d0Var.q(rVar.q(), f(rVar, lVar, lVar2, rVar.m()));
            return;
        }
        List listM = rVar.m();
        int size = listM.size();
        for (int i5 = 0; i5 < size; i5++) {
            b((r) listM.get(i5), arrayList, lVar, lVar2, d0Var);
        }
    }

    private static final boolean c(ArrayList arrayList, r rVar) {
        float fH = rVar.l().h();
        float fC = rVar.l().c();
        boolean z4 = fH >= fC;
        int iM = j3.q.m(arrayList);
        if (iM >= 0) {
            int i5 = 0;
            while (true) {
                o0.g gVar = (o0.g) ((i3.n) arrayList.get(i5)).c();
                boolean z5 = gVar.h() >= gVar.c();
                if (!z4 && !z5 && Math.max(fH, gVar.h()) < Math.min(fC, gVar.c())) {
                    arrayList.set(i5, new i3.n(gVar.i(0.0f, fH, Float.POSITIVE_INFINITY, fC), ((i3.n) arrayList.get(i5)).d()));
                    ((List) ((i3.n) arrayList.get(i5)).d()).add(rVar);
                    return true;
                }
                if (i5 == iM) {
                    break;
                }
                i5++;
            }
        }
        return false;
    }

    public static final List d(r rVar, List list, u3.l lVar, i.m mVar) {
        int size = 0;
        char c5 = rVar.r().getLayoutDirection() == y1.s.f6145n ? (char) 1 : (char) 0;
        ArrayList arrayList = new ArrayList(list.size() / 2);
        int iM = j3.q.m(list);
        if (iM >= 0) {
            int i5 = 0;
            while (true) {
                r rVar2 = (r) list.get(i5);
                if (i5 == 0 || !c(arrayList, rVar2)) {
                    arrayList.add(new i3.n(rVar2.l(), j3.q.o(rVar2)));
                }
                if (i5 == iM) {
                    break;
                }
                i5++;
            }
        }
        j3.q.t(arrayList, g0.f3107a);
        ArrayList arrayList2 = new ArrayList();
        Comparator comparator = f3097a[c5 ^ 1];
        int size2 = arrayList.size();
        for (int i6 = 0; i6 < size2; i6++) {
            i3.n nVar = (i3.n) arrayList.get(i6);
            j3.q.t((List) nVar.d(), comparator);
            arrayList2.addAll((Collection) nVar.d());
        }
        final u3.p pVar = f3098b;
        j3.q.t(arrayList2, new Comparator() { // from class: k1.e0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return f0.e(pVar, obj, obj2);
            }
        });
        while (size <= j3.q.m(arrayList2)) {
            List list2 = (List) mVar.b(((r) arrayList2.get(size)).q());
            if (list2 != null) {
                if (((Boolean) lVar.i(arrayList2.get(size))).booleanValue()) {
                    size++;
                } else {
                    arrayList2.remove(size);
                }
                arrayList2.addAll(size, list2);
                size += list2.size();
            } else {
                size++;
            }
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(u3.p pVar, Object obj, Object obj2) {
        return ((Number) pVar.f(obj, obj2)).intValue();
    }

    public static final List f(r rVar, u3.l lVar, u3.l lVar2, List list) {
        i.d0 d0VarC = i.n.c();
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            b((r) list.get(i5), arrayList, lVar, lVar2, d0VarC);
        }
        return d(rVar, arrayList, lVar2, d0VarC);
    }
}
