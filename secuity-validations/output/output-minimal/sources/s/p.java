package s;

import androidx.compose.ui.layout.l;
import java.util.ArrayList;
import java.util.List;
import s.i;
import v.r3;
import v.x2;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    private static final float f4567a = y1.h.e(16);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ t.b f4568n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ m.q f4569o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(t.b bVar, m.q qVar) {
            super(1);
            this.f4568n = bVar;
            this.f4569o = qVar;
        }

        public final void c(m.q qVar) {
            this.f4568n.f(m.s.c(this.f4569o, qVar));
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((m.q) obj);
            return i3.x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.p {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ int f4570n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ u3.p f4571o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ u3.q f4572p;

        /* renamed from: q, reason: collision with root package name */
        final /* synthetic */ u3.p f4573q;

        /* renamed from: r, reason: collision with root package name */
        final /* synthetic */ u3.p f4574r;

        /* renamed from: s, reason: collision with root package name */
        final /* synthetic */ t.b f4575s;

        /* renamed from: t, reason: collision with root package name */
        final /* synthetic */ u3.p f4576t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i5, u3.p pVar, u3.q qVar, u3.p pVar2, u3.p pVar3, t.b bVar, u3.p pVar4) {
            super(2);
            this.f4570n = i5;
            this.f4571o = pVar;
            this.f4572p = qVar;
            this.f4573q = pVar2;
            this.f4574r = pVar3;
            this.f4575s = bVar;
            this.f4576t = pVar4;
        }

        public final void c(v.l lVar, int i5) {
            if ((i5 & 3) == 2 && lVar.C()) {
                lVar.f();
                return;
            }
            if (v.v.L()) {
                v.v.U(-1979205334, i5, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
            }
            p.b(this.f4570n, this.f4571o, this.f4572p, this.f4573q, this.f4574r, this.f4575s, this.f4576t, lVar, 0);
            if (v.v.L()) {
                v.v.T();
            }
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            c((v.l) obj, ((Number) obj2).intValue());
            return i3.x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class c extends v3.o implements u3.p {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ i0.k f4577n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ u3.p f4578o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ u3.p f4579p;

        /* renamed from: q, reason: collision with root package name */
        final /* synthetic */ u3.p f4580q;

        /* renamed from: r, reason: collision with root package name */
        final /* synthetic */ u3.p f4581r;

        /* renamed from: s, reason: collision with root package name */
        final /* synthetic */ int f4582s;

        /* renamed from: t, reason: collision with root package name */
        final /* synthetic */ long f4583t;

        /* renamed from: u, reason: collision with root package name */
        final /* synthetic */ long f4584u;

        /* renamed from: v, reason: collision with root package name */
        final /* synthetic */ m.q f4585v;

        /* renamed from: w, reason: collision with root package name */
        final /* synthetic */ u3.q f4586w;

        /* renamed from: x, reason: collision with root package name */
        final /* synthetic */ int f4587x;

        /* renamed from: y, reason: collision with root package name */
        final /* synthetic */ int f4588y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(i0.k kVar, u3.p pVar, u3.p pVar2, u3.p pVar3, u3.p pVar4, int i5, long j5, long j6, m.q qVar, u3.q qVar2, int i6, int i7) {
            super(2);
            this.f4577n = kVar;
            this.f4578o = pVar;
            this.f4579p = pVar2;
            this.f4580q = pVar3;
            this.f4581r = pVar4;
            this.f4582s = i5;
            this.f4583t = j5;
            this.f4584u = j6;
            this.f4585v = qVar;
            this.f4586w = qVar2;
            this.f4587x = i6;
            this.f4588y = i7;
        }

        public final void c(v.l lVar, int i5) {
            p.a(this.f4577n, this.f4578o, this.f4579p, this.f4580q, this.f4581r, this.f4582s, this.f4583t, this.f4584u, this.f4585v, this.f4586w, lVar, x2.a(this.f4587x | 1), this.f4588y);
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            c((v.l) obj, ((Number) obj2).intValue());
            return i3.x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class d extends v3.o implements u3.p {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ u3.p f4589n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ u3.p f4590o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ u3.p f4591p;

        /* renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f4592q;

        /* renamed from: r, reason: collision with root package name */
        final /* synthetic */ m.q f4593r;

        /* renamed from: s, reason: collision with root package name */
        final /* synthetic */ u3.p f4594s;

        /* renamed from: t, reason: collision with root package name */
        final /* synthetic */ u3.q f4595t;

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        static final class a extends v3.o implements u3.l {
            final /* synthetic */ Integer A;

            /* renamed from: n, reason: collision with root package name */
            final /* synthetic */ List f4596n;

            /* renamed from: o, reason: collision with root package name */
            final /* synthetic */ List f4597o;

            /* renamed from: p, reason: collision with root package name */
            final /* synthetic */ List f4598p;

            /* renamed from: q, reason: collision with root package name */
            final /* synthetic */ List f4599q;

            /* renamed from: r, reason: collision with root package name */
            final /* synthetic */ h f4600r;

            /* renamed from: s, reason: collision with root package name */
            final /* synthetic */ int f4601s;

            /* renamed from: t, reason: collision with root package name */
            final /* synthetic */ int f4602t;

            /* renamed from: u, reason: collision with root package name */
            final /* synthetic */ m.q f4603u;

            /* renamed from: v, reason: collision with root package name */
            final /* synthetic */ b1.s f4604v;

            /* renamed from: w, reason: collision with root package name */
            final /* synthetic */ int f4605w;

            /* renamed from: x, reason: collision with root package name */
            final /* synthetic */ int f4606x;

            /* renamed from: y, reason: collision with root package name */
            final /* synthetic */ Integer f4607y;

            /* renamed from: z, reason: collision with root package name */
            final /* synthetic */ List f4608z;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(List list, List list2, List list3, List list4, h hVar, int i5, int i6, m.q qVar, b1.s sVar, int i7, int i8, Integer num, List list5, Integer num2) {
                super(1);
                this.f4596n = list;
                this.f4597o = list2;
                this.f4598p = list3;
                this.f4599q = list4;
                this.f4600r = hVar;
                this.f4601s = i5;
                this.f4602t = i6;
                this.f4603u = qVar;
                this.f4604v = sVar;
                this.f4605w = i7;
                this.f4606x = i8;
                this.f4607y = num;
                this.f4608z = list5;
                this.A = num2;
            }

            public final void c(l.a aVar) {
                List list = this.f4596n;
                int size = list.size();
                for (int i5 = 0; i5 < size; i5++) {
                    l.a.L(aVar, (androidx.compose.ui.layout.l) list.get(i5), 0, 0, 0.0f, 4, null);
                }
                List list2 = this.f4597o;
                int size2 = list2.size();
                for (int i6 = 0; i6 < size2; i6++) {
                    l.a.L(aVar, (androidx.compose.ui.layout.l) list2.get(i6), 0, 0, 0.0f, 4, null);
                }
                List list3 = this.f4598p;
                int i7 = this.f4601s;
                int i8 = this.f4602t;
                m.q qVar = this.f4603u;
                b1.s sVar = this.f4604v;
                int i9 = this.f4605w;
                int i10 = this.f4606x;
                int size3 = list3.size();
                for (int i11 = 0; i11 < size3; i11++) {
                    l.a.L(aVar, (androidx.compose.ui.layout.l) list3.get(i11), ((i7 - i8) / 2) + qVar.a(sVar, sVar.getLayoutDirection()), i9 - i10, 0.0f, 4, null);
                }
                List list4 = this.f4599q;
                int i12 = this.f4605w;
                Integer num = this.f4607y;
                int size4 = list4.size();
                for (int i13 = 0; i13 < size4; i13++) {
                    l.a.L(aVar, (androidx.compose.ui.layout.l) list4.get(i13), 0, i12 - (num != null ? num.intValue() : 0), 0.0f, 4, null);
                }
                h hVar = this.f4600r;
                if (hVar != null) {
                    List list5 = this.f4608z;
                    int i14 = this.f4605w;
                    Integer num2 = this.A;
                    int size5 = list5.size();
                    for (int i15 = 0; i15 < size5; i15++) {
                        androidx.compose.ui.layout.l lVar = (androidx.compose.ui.layout.l) list5.get(i15);
                        int iB = hVar.b();
                        v3.n.b(num2);
                        l.a.L(aVar, lVar, iB, i14 - num2.intValue(), 0.0f, 4, null);
                    }
                }
            }

            @Override // u3.l
            public /* bridge */ /* synthetic */ Object i(Object obj) {
                c((l.a) obj);
                return i3.x.f2830a;
            }
        }

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        static final class b extends v3.o implements u3.p {

            /* renamed from: n, reason: collision with root package name */
            final /* synthetic */ m.q f4609n;

            /* renamed from: o, reason: collision with root package name */
            final /* synthetic */ b1.s f4610o;

            /* renamed from: p, reason: collision with root package name */
            final /* synthetic */ List f4611p;

            /* renamed from: q, reason: collision with root package name */
            final /* synthetic */ int f4612q;

            /* renamed from: r, reason: collision with root package name */
            final /* synthetic */ List f4613r;

            /* renamed from: s, reason: collision with root package name */
            final /* synthetic */ Integer f4614s;

            /* renamed from: t, reason: collision with root package name */
            final /* synthetic */ u3.q f4615t;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(m.q qVar, b1.s sVar, List list, int i5, List list2, Integer num, u3.q qVar2) {
                super(2);
                this.f4609n = qVar;
                this.f4610o = sVar;
                this.f4611p = list;
                this.f4612q = i5;
                this.f4613r = list2;
                this.f4614s = num;
                this.f4615t = qVar2;
            }

            public final void c(v.l lVar, int i5) {
                Integer num;
                if ((i5 & 3) == 2 && lVar.C()) {
                    lVar.f();
                    return;
                }
                if (v.v.L()) {
                    v.v.U(-1213360416, i5, -1, "androidx.compose.material3.ScaffoldLayout.<anonymous>.<anonymous>.<anonymous> (Scaffold.kt:238)");
                }
                m.m mVarB = m.s.b(this.f4609n, this.f4610o);
                this.f4615t.e(androidx.compose.foundation.layout.b.a(androidx.compose.foundation.layout.b.c(mVarB, this.f4610o.getLayoutDirection()), this.f4611p.isEmpty() ? mVarB.c() : this.f4610o.K0(this.f4612q), androidx.compose.foundation.layout.b.b(mVarB, this.f4610o.getLayoutDirection()), (this.f4613r.isEmpty() || (num = this.f4614s) == null) ? mVarB.b() : this.f4610o.K0(num.intValue())), lVar, 0);
                if (v.v.L()) {
                    v.v.T();
                }
            }

            @Override // u3.p
            public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
                c((v.l) obj, ((Number) obj2).intValue());
                return i3.x.f2830a;
            }
        }

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        static final class c extends v3.o implements u3.p {

            /* renamed from: n, reason: collision with root package name */
            final /* synthetic */ u3.p f4616n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(u3.p pVar) {
                super(2);
                this.f4616n = pVar;
            }

            public final void c(v.l lVar, int i5) {
                if ((i5 & 3) == 2 && lVar.C()) {
                    lVar.f();
                    return;
                }
                if (v.v.L()) {
                    v.v.U(-2146438447, i5, -1, "androidx.compose.material3.ScaffoldLayout.<anonymous>.<anonymous>.<anonymous> (Scaffold.kt:209)");
                }
                this.f4616n.f(lVar, 0);
                if (v.v.L()) {
                    v.v.T();
                }
            }

            @Override // u3.p
            public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
                c((v.l) obj, ((Number) obj2).intValue());
                return i3.x.f2830a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(u3.p pVar, u3.p pVar2, u3.p pVar3, int i5, m.q qVar, u3.p pVar4, u3.q qVar2) {
            super(2);
            this.f4589n = pVar;
            this.f4590o = pVar2;
            this.f4591p = pVar3;
            this.f4592q = i5;
            this.f4593r = qVar;
            this.f4594s = pVar4;
            this.f4595t = qVar2;
        }

        public final b1.q c(b1.s sVar, long j5) {
            Object obj;
            Object obj2;
            Object obj3;
            int i5;
            h hVar;
            Object obj4;
            Integer numValueOf;
            int iA;
            int iB;
            Object obj5;
            Object obj6;
            int iO0;
            int iO02;
            int iL = y1.b.l(j5);
            int iK = y1.b.k(j5);
            long jD = y1.b.d(j5, 0, 0, 0, 0, 10, null);
            List listV = sVar.V(q.TopBar, this.f4589n);
            ArrayList arrayList = new ArrayList(listV.size());
            int size = listV.size();
            for (int i6 = 0; i6 < size; i6++) {
                arrayList.add(((b1.o) listV.get(i6)).F(jD));
            }
            if (arrayList.isEmpty()) {
                obj = null;
            } else {
                obj = arrayList.get(0);
                int iS0 = ((androidx.compose.ui.layout.l) obj).s0();
                int iM = j3.q.m(arrayList);
                if (1 <= iM) {
                    int i7 = 1;
                    while (true) {
                        Object obj7 = arrayList.get(i7);
                        int iS02 = ((androidx.compose.ui.layout.l) obj7).s0();
                        if (iS0 < iS02) {
                            obj = obj7;
                            iS0 = iS02;
                        }
                        if (i7 == iM) {
                            break;
                        }
                        i7++;
                    }
                }
            }
            androidx.compose.ui.layout.l lVar = (androidx.compose.ui.layout.l) obj;
            int iS03 = lVar != null ? lVar.s0() : 0;
            List listV2 = sVar.V(q.Snackbar, this.f4590o);
            m.q qVar = this.f4593r;
            ArrayList arrayList2 = new ArrayList(listV2.size());
            int size2 = listV2.size();
            int i8 = 0;
            while (i8 < size2) {
                arrayList2.add(((b1.o) listV2.get(i8)).F(y1.c.h(jD, (-qVar.a(sVar, sVar.getLayoutDirection())) - qVar.d(sVar, sVar.getLayoutDirection()), -qVar.b(sVar))));
                i8++;
                arrayList = arrayList;
                listV2 = listV2;
            }
            ArrayList arrayList3 = arrayList;
            if (arrayList2.isEmpty()) {
                obj2 = null;
            } else {
                obj2 = arrayList2.get(0);
                int iS04 = ((androidx.compose.ui.layout.l) obj2).s0();
                int iM2 = j3.q.m(arrayList2);
                if (1 <= iM2) {
                    Object obj8 = obj2;
                    int i9 = iS04;
                    int i10 = 1;
                    while (true) {
                        Object obj9 = arrayList2.get(i10);
                        int iS05 = ((androidx.compose.ui.layout.l) obj9).s0();
                        if (i9 < iS05) {
                            obj8 = obj9;
                            i9 = iS05;
                        }
                        if (i10 == iM2) {
                            break;
                        }
                        i10++;
                    }
                    obj2 = obj8;
                }
            }
            androidx.compose.ui.layout.l lVar2 = (androidx.compose.ui.layout.l) obj2;
            int iS06 = lVar2 != null ? lVar2.s0() : 0;
            if (arrayList2.isEmpty()) {
                obj3 = null;
            } else {
                obj3 = arrayList2.get(0);
                int iC0 = ((androidx.compose.ui.layout.l) obj3).C0();
                int iM3 = j3.q.m(arrayList2);
                if (1 <= iM3) {
                    Object obj10 = obj3;
                    int i11 = iC0;
                    int i12 = 1;
                    while (true) {
                        Object obj11 = arrayList2.get(i12);
                        int iC02 = ((androidx.compose.ui.layout.l) obj11).C0();
                        if (i11 < iC02) {
                            obj10 = obj11;
                            i11 = iC02;
                        }
                        if (i12 == iM3) {
                            break;
                        }
                        i12++;
                    }
                    obj3 = obj10;
                }
            }
            androidx.compose.ui.layout.l lVar3 = (androidx.compose.ui.layout.l) obj3;
            int iC03 = lVar3 != null ? lVar3.C0() : 0;
            List listV3 = sVar.V(q.Fab, this.f4591p);
            m.q qVar2 = this.f4593r;
            int i13 = iC03;
            ArrayList arrayList4 = new ArrayList(listV3.size());
            int size3 = listV3.size();
            int i14 = 0;
            while (i14 < size3) {
                int i15 = iS06;
                List list = listV3;
                androidx.compose.ui.layout.l lVarF = ((b1.o) listV3.get(i14)).F(y1.c.h(jD, (-qVar2.a(sVar, sVar.getLayoutDirection())) - qVar2.d(sVar, sVar.getLayoutDirection()), -qVar2.b(sVar)));
                if (lVarF.s0() == 0 || lVarF.C0() == 0) {
                    lVarF = null;
                }
                if (lVarF != null) {
                    arrayList4.add(lVarF);
                }
                i14++;
                iS06 = i15;
                listV3 = list;
            }
            int i16 = iS06;
            if (arrayList4.isEmpty()) {
                i5 = iS03;
                hVar = null;
            } else {
                if (arrayList4.isEmpty()) {
                    obj5 = null;
                } else {
                    obj5 = arrayList4.get(0);
                    int iC04 = ((androidx.compose.ui.layout.l) obj5).C0();
                    int iM4 = j3.q.m(arrayList4);
                    if (1 <= iM4) {
                        Object obj12 = obj5;
                        int i17 = iC04;
                        int i18 = 1;
                        while (true) {
                            Object obj13 = arrayList4.get(i18);
                            int iC05 = ((androidx.compose.ui.layout.l) obj13).C0();
                            if (i17 < iC05) {
                                obj12 = obj13;
                                i17 = iC05;
                            }
                            if (i18 == iM4) {
                                break;
                            }
                            i18++;
                        }
                        obj5 = obj12;
                    }
                }
                v3.n.b(obj5);
                int iC06 = ((androidx.compose.ui.layout.l) obj5).C0();
                if (arrayList4.isEmpty()) {
                    i5 = iS03;
                    obj6 = null;
                } else {
                    obj6 = arrayList4.get(0);
                    int iS07 = ((androidx.compose.ui.layout.l) obj6).s0();
                    int iM5 = j3.q.m(arrayList4);
                    if (1 <= iM5) {
                        Object obj14 = obj6;
                        int i19 = iS07;
                        int i20 = 1;
                        while (true) {
                            Object obj15 = arrayList4.get(i20);
                            i5 = iS03;
                            int iS08 = ((androidx.compose.ui.layout.l) obj15).s0();
                            if (i19 < iS08) {
                                i19 = iS08;
                                obj14 = obj15;
                            }
                            if (i20 == iM5) {
                                break;
                            }
                            i20++;
                            iS03 = i5;
                        }
                        obj6 = obj14;
                    } else {
                        i5 = iS03;
                    }
                }
                v3.n.b(obj6);
                int iS09 = ((androidx.compose.ui.layout.l) obj6).s0();
                int i21 = this.f4592q;
                i.a aVar = i.f4539a;
                if (!i.e(i21, aVar.c())) {
                    if (!(i.e(i21, aVar.a()) ? true : i.e(i21, aVar.b()))) {
                        iO0 = (iL - iC06) / 2;
                    } else if (sVar.getLayoutDirection() == y1.s.f6144m) {
                        iO02 = sVar.o0(p.f4567a);
                        iO0 = (iL - iO02) - iC06;
                    } else {
                        iO0 = sVar.o0(p.f4567a);
                    }
                    hVar = new h(iO0, iC06, iS09);
                } else if (sVar.getLayoutDirection() == y1.s.f6144m) {
                    iO0 = sVar.o0(p.f4567a);
                    hVar = new h(iO0, iC06, iS09);
                } else {
                    iO02 = sVar.o0(p.f4567a);
                    iO0 = (iL - iO02) - iC06;
                    hVar = new h(iO0, iC06, iS09);
                }
            }
            List listV4 = sVar.V(q.BottomBar, d0.f.b(-2146438447, true, new c(this.f4594s)));
            ArrayList arrayList5 = new ArrayList(listV4.size());
            int size4 = listV4.size();
            for (int i22 = 0; i22 < size4; i22++) {
                arrayList5.add(((b1.o) listV4.get(i22)).F(jD));
            }
            if (arrayList5.isEmpty()) {
                obj4 = null;
            } else {
                obj4 = arrayList5.get(0);
                int iS010 = ((androidx.compose.ui.layout.l) obj4).s0();
                int iM6 = j3.q.m(arrayList5);
                if (1 <= iM6) {
                    int i23 = 1;
                    while (true) {
                        Object obj16 = arrayList5.get(i23);
                        int iS011 = ((androidx.compose.ui.layout.l) obj16).s0();
                        if (iS010 < iS011) {
                            iS010 = iS011;
                            obj4 = obj16;
                        }
                        if (i23 == iM6) {
                            break;
                        }
                        i23++;
                    }
                }
            }
            androidx.compose.ui.layout.l lVar4 = (androidx.compose.ui.layout.l) obj4;
            Integer numValueOf2 = lVar4 != null ? Integer.valueOf(lVar4.s0()) : null;
            if (hVar != null) {
                int i24 = this.f4592q;
                m.q qVar3 = this.f4593r;
                if (numValueOf2 == null || i.e(i24, i.f4539a.b())) {
                    iA = hVar.a() + sVar.o0(p.f4567a);
                    iB = qVar3.b(sVar);
                } else {
                    iA = numValueOf2.intValue() + hVar.a();
                    iB = sVar.o0(p.f4567a);
                }
                numValueOf = Integer.valueOf(iA + iB);
            } else {
                numValueOf = null;
            }
            int iIntValue = i16 != 0 ? i16 + (numValueOf != null ? numValueOf.intValue() : numValueOf2 != null ? numValueOf2.intValue() : this.f4593r.b(sVar)) : 0;
            List listV5 = sVar.V(q.MainContent, d0.f.b(-1213360416, true, new b(this.f4593r, sVar, arrayList3, i5, arrayList5, numValueOf2, this.f4595t)));
            ArrayList arrayList6 = new ArrayList(listV5.size());
            int size5 = listV5.size();
            for (int i25 = 0; i25 < size5; i25++) {
                arrayList6.add(((b1.o) listV5.get(i25)).F(jD));
            }
            return androidx.compose.ui.layout.i.Z(sVar, iL, iK, null, new a(arrayList6, arrayList3, arrayList2, arrayList5, hVar, iL, i13, this.f4593r, sVar, iK, iIntValue, numValueOf2, arrayList4, numValueOf), 4, null);
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            return c((b1.s) obj, ((y1.b) obj2).q());
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class e extends v3.o implements u3.p {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ int f4617n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ u3.p f4618o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ u3.q f4619p;

        /* renamed from: q, reason: collision with root package name */
        final /* synthetic */ u3.p f4620q;

        /* renamed from: r, reason: collision with root package name */
        final /* synthetic */ u3.p f4621r;

        /* renamed from: s, reason: collision with root package name */
        final /* synthetic */ m.q f4622s;

        /* renamed from: t, reason: collision with root package name */
        final /* synthetic */ u3.p f4623t;

        /* renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f4624u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(int i5, u3.p pVar, u3.q qVar, u3.p pVar2, u3.p pVar3, m.q qVar2, u3.p pVar4, int i6) {
            super(2);
            this.f4617n = i5;
            this.f4618o = pVar;
            this.f4619p = qVar;
            this.f4620q = pVar2;
            this.f4621r = pVar3;
            this.f4622s = qVar2;
            this.f4623t = pVar4;
            this.f4624u = i6;
        }

        public final void c(v.l lVar, int i5) {
            p.b(this.f4617n, this.f4618o, this.f4619p, this.f4620q, this.f4621r, this.f4622s, this.f4623t, lVar, x2.a(this.f4624u | 1));
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            c((v.l) obj, ((Number) obj2).intValue());
            return i3.x.f2830a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(i0.k r28, u3.p r29, u3.p r30, u3.p r31, u3.p r32, int r33, long r34, long r36, m.q r38, u3.q r39, v.l r40, int r41, int r42) {
        /*
            Method dump skipped, instructions count: 738
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s.p.a(i0.k, u3.p, u3.p, u3.p, u3.p, int, long, long, m.q, u3.q, v.l, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(int i5, u3.p pVar, u3.q qVar, u3.p pVar2, u3.p pVar3, m.q qVar2, u3.p pVar4, v.l lVar, int i6) {
        int i7;
        u3.q qVar3;
        u3.p pVar5;
        m.q qVar4;
        int i8;
        v.l lVarY = lVar.y(-975511942);
        if ((i6 & 6) == 0) {
            i7 = (lVarY.l(i5) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= lVarY.o(pVar) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            qVar3 = qVar;
            i7 |= lVarY.o(qVar3) ? 256 : 128;
        } else {
            qVar3 = qVar;
        }
        if ((i6 & 3072) == 0) {
            i7 |= lVarY.o(pVar2) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            pVar5 = pVar3;
            i7 |= lVarY.o(pVar5) ? 16384 : 8192;
        } else {
            pVar5 = pVar3;
        }
        if ((196608 & i6) == 0) {
            qVar4 = qVar2;
            i7 |= lVarY.L(qVar4) ? 131072 : 65536;
        } else {
            qVar4 = qVar2;
        }
        if ((i6 & 1572864) == 0) {
            i7 |= lVarY.o(pVar4) ? 1048576 : 524288;
        }
        if ((i7 & 599187) == 599186 && lVarY.C()) {
            lVarY.f();
        } else {
            if (v.v.L()) {
                v.v.U(-975511942, i7, -1, "androidx.compose.material3.ScaffoldLayout (Scaffold.kt:138)");
            }
            boolean z4 = ((i7 & 112) == 32) | ((i7 & 7168) == 2048) | ((458752 & i7) == 131072) | ((57344 & i7) == 16384) | ((i7 & 14) == 4) | ((3670016 & i7) == 1048576) | ((i7 & 896) == 256);
            Object objJ = lVarY.j();
            if (z4 || objJ == v.l.f5366a.a()) {
                i8 = 1;
                d dVar = new d(pVar, pVar2, pVar5, i5, qVar4, pVar4, qVar3);
                lVarY.A(dVar);
                objJ = dVar;
            } else {
                i8 = 1;
            }
            androidx.compose.ui.layout.u.b(null, (u3.p) objJ, lVarY, 0, i8);
            if (v.v.L()) {
                v.v.T();
            }
        }
        r3 r3VarO = lVarY.O();
        if (r3VarO != null) {
            r3VarO.a(new e(i5, pVar, qVar, pVar2, pVar3, qVar2, pVar4, i6));
        }
    }
}
